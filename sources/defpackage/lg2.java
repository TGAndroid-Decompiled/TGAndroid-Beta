package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.text.SpannableString;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.o;
public final class lg2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public lg2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        ns3 ns3Var;
        Object[] objArr;
        int i;
        Exception runtimeException;
        byte b = this.a;
        float f = 0.0f;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                rt7 f2 = rt7.f(((qg2) obj2).currentAccount);
                Boolean bool = Boolean.FALSE;
                f2.k(33, (TLRPC.ChatFull) obj, 0, bool, bool);
                return;
            case 1:
                ix2 ix2Var = (ix2) obj2;
                ix2Var.E = false;
                SharedPreferences.Editor edit = kh7.s1(ix2Var.currentAccount).a4.edit();
                String str = ((TLRPC.TL_help_inviteText) obj).message;
                ix2Var.y = str;
                edit.putString("invitelink", str);
                edit.putInt("invitelinktime", (int) (System.currentTimeMillis() / 1000));
                edit.commit();
                return;
            case 2:
                os3 os3Var = (os3) obj2;
                TLObject tLObject = (TLObject) obj;
                ns3 ns3Var2 = os3Var.P;
                ns3 ns3Var3 = os3Var.O;
                ns3 ns3Var4 = os3Var.N;
                ns3 ns3Var5 = os3Var.M;
                ns3 ns3Var6 = os3Var.L;
                ns3 ns3Var7 = os3Var.K;
                os3Var.F = false;
                os3Var.getUserConfig().b0 = System.currentTimeMillis();
                os3Var.getUserConfig().u(false);
                if (tLObject != null) {
                    TL_account.autoDownloadSettings autodownloadsettings = (TL_account.autoDownloadSettings) tLObject;
                    ns3Var7.d(autodownloadsettings.low);
                    ns3Var7.e = false;
                    ns3Var6.d(autodownloadsettings.medium);
                    ns3Var5.d(autodownloadsettings.high);
                    for (int i2 = 0; i2 < 3; i2++) {
                        if (i2 == 0) {
                            ns3Var = ns3Var4;
                        } else if (i2 == 1) {
                            ns3Var = ns3Var3;
                        } else {
                            ns3Var = ns3Var2;
                        }
                        if (ns3Var.a(ns3Var7)) {
                            ns3Var.d(autodownloadsettings.low);
                            ns3Var.e = false;
                        } else if (ns3Var.a(ns3Var6)) {
                            ns3Var.d(autodownloadsettings.medium);
                        } else if (ns3Var.a(ns3Var5)) {
                            ns3Var.d(autodownloadsettings.high);
                        }
                    }
                    SharedPreferences.Editor edit2 = kh7.s1(os3Var.currentAccount).a4.edit();
                    edit2.putString("mobilePreset", ns3Var4.toString());
                    edit2.putString("wifiPreset", ns3Var3.toString());
                    edit2.putString("roamingPreset", ns3Var2.toString());
                    edit2.putString("preset0", ns3Var7.toString());
                    edit2.putString("preset1", ns3Var6.toString());
                    edit2.putString("preset2", ns3Var5.toString());
                    edit2.commit();
                    ns3Var7.toString();
                    ns3Var6.toString();
                    ns3Var5.toString();
                    os3Var.g();
                    return;
                }
                return;
            case 3:
                os3 os3Var2 = (os3) obj2;
                ArrayList arrayList = (ArrayList) obj;
                try {
                    SQLitePreparedStatement executeFast = os3Var2.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE hash = ? AND id = ?");
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        executeFast.requery();
                        executeFast.bindInteger(1, ((e97) arrayList.get(i3)).F0().dc_id);
                        executeFast.bindLong(2, ((e97) arrayList.get(i3)).F0().id);
                        executeFast.step();
                        try {
                            ze4.H(os3Var2.currentAccount);
                            ze4.O(((e97) arrayList.get(i3)).k, false, true).delete();
                        } catch (Exception e) {
                            ef4.g(e, true);
                        }
                    }
                    executeFast.dispose();
                    return;
                } catch (Exception e2) {
                    ef4.g(e2, true);
                    return;
                }
            case 4:
                kh7.s1(((gz4) obj2).currentAccount).Z3(((TLRPC.TL_payments_paymentResult) obj).updates, false);
                return;
            case 5:
                kh7 kh7Var = (kh7) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                kea sendMessagesHelper = kh7Var.getSendMessagesHelper();
                sendMessagesHelper.getClass();
                if (message.reply_markup != null) {
                    List<String> list = (List) sendMessagesHelper.s.remove(message.dialog_id + "_" + message.id);
                    if (list != null) {
                        for (String str2 : list) {
                            sendMessagesHelper.r.remove(str2);
                        }
                    }
                }
                if (!message.out && message.dialog_id == 777000) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionWalletTonConnectRequest) {
                        TLRPC.TL_messageActionWalletTonConnectRequest tL_messageActionWalletTonConnectRequest = (TLRPC.TL_messageActionWalletTonConnectRequest) messageAction;
                        if (tL_messageActionWalletTonConnectRequest.accepted || tL_messageActionWalletTonConnectRequest.declined) {
                            c.D(kh7Var.currentAccount).g.o(message.id, tL_messageActionWalletTonConnectRequest.session_id);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 6:
                ag6 D0 = ag6.D0();
                TLRPC.TL_langPackDifference tL_langPackDifference = ((TL_update.TL_updateLangPack) obj).difference;
                int i4 = ((kh7) obj2).currentAccount;
                if (D0.B != null) {
                    String lowerCase = tL_langPackDifference.lang_code.replace('-', '_').toLowerCase();
                    if (lowerCase.equals(D0.B.c) || lowerCase.equals(D0.B.e)) {
                        D0.b1(D0.B, tL_langPackDifference, i4, false, null);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                ag6.D0().Z0(((kh7) obj2).currentAccount, ((TL_update.TL_updateLangPackTooLong) obj).lang_code, false, null);
                return;
            case 8:
                kh7 kh7Var2 = (kh7) obj2;
                TLRPC.TL_config tL_config = (TLRPC.TL_config) obj;
                kh7Var2.getDownloadController().s(false);
                kh7Var2.a3(true);
                kh7Var2.K(true);
                kh7Var2.F3 = true;
                kh7Var2.S2 = tL_config.megagroup_size_max;
                kh7Var2.Q2 = tL_config.chat_size_max;
                kh7Var2.T2 = tL_config.edit_time_limit;
                kh7Var2.U2 = tL_config.rating_e_decay;
                kh7Var2.Y2 = tL_config.stickers_recent_limit;
                kh7Var2.V2 = tL_config.revoke_time_limit;
                kh7Var2.W2 = tL_config.revoke_pm_time_limit;
                kh7Var2.X2 = tL_config.revoke_pm_inbox;
                kh7Var2.G3 = tL_config.fpnv_allowed;
                String str3 = tL_config.me_url_prefix;
                kh7Var2.P2 = str3;
                boolean z = tL_config.force_try_ipv6;
                if (str3.endsWith("/")) {
                    kh7Var2.P2 = zt2.m(1, 0, kh7Var2.P2);
                }
                boolean startsWith = kh7Var2.P2.startsWith("https://");
                String str4 = kh7Var2.P2;
                if (startsWith) {
                    kh7Var2.P2 = str4.substring(8);
                } else if (str4.startsWith("http://")) {
                    kh7Var2.P2 = kh7Var2.P2.substring(7);
                }
                kh7Var2.b3 = tL_config.call_receive_timeout_ms;
                kh7Var2.c3 = tL_config.call_ring_timeout_ms;
                kh7Var2.d3 = tL_config.call_connect_timeout_ms;
                kh7Var2.e3 = tL_config.call_packet_timeout_ms;
                kh7Var2.l3 = tL_config.message_length_max;
                kh7Var2.m3 = tL_config.caption_length_max;
                kh7Var2.o3 = tL_config.preload_featured_stickers;
                String str5 = tL_config.gif_search_username;
                if (str5 != null) {
                    kh7Var2.r3 = str5;
                }
                if (kh7Var2.s3 != null) {
                    kh7Var2.s3 = tL_config.img_search_username;
                }
                kh7Var2.n3 = tL_config.blocked_mode;
                kh7Var2.t3 = tL_config.dc_txt_domain_name;
                kh7Var2.u3 = tL_config.webfile_dc_id;
                String str6 = tL_config.suggested_lang_code;
                if (str6 != null) {
                    String str7 = kh7Var2.v3;
                    if (str7 != null && str7.equals(str6)) {
                        objArr = null;
                    } else {
                        objArr = 1;
                    }
                    kh7Var2.v3 = tL_config.suggested_lang_code;
                    if (objArr != null) {
                        ag6.D0().V0(kh7Var2.currentAccount, true);
                    }
                }
                lvb.k1(kh7Var2.currentAccount, false);
                lvb.F(false);
                if (tL_config.static_maps_provider == null) {
                    tL_config.static_maps_provider = "telegram";
                }
                kh7Var2.k3 = null;
                kh7Var2.h3 = 2;
                kh7Var2.i3 = 0;
                io9.r(tL_config.static_maps_provider, new StringBuilder("map providers = "));
                String[] split = tL_config.static_maps_provider.split(",");
                for (int i5 = 0; i5 < split.length; i5++) {
                    String[] split2 = split[i5].split("\\+");
                    if (split2.length > 0) {
                        String[] split3 = split2[0].split(":");
                        if (split3.length > 0) {
                            if ("yandex".equals(split3[0])) {
                                if (i5 == 0) {
                                    if (split2.length > 1) {
                                        kh7Var2.h3 = 3;
                                    } else {
                                        kh7Var2.h3 = 1;
                                    }
                                }
                                kh7Var2.i3 |= 4;
                            } else if ("google".equals(split3[0])) {
                                if (i5 == 0 && split2.length > 1) {
                                    kh7Var2.h3 = 4;
                                }
                                kh7Var2.i3 |= 1;
                            } else if ("telegram".equals(split3[0])) {
                                if (i5 == 0) {
                                    kh7Var2.h3 = 2;
                                }
                                kh7Var2.i3 |= 2;
                            }
                            if (split3.length > 1) {
                                kh7Var2.k3 = split3[1];
                            }
                        }
                    }
                }
                SharedPreferences.Editor edit3 = kh7Var2.a4.edit();
                edit3.putBoolean("remoteConfigLoaded", kh7Var2.F3);
                edit3.putInt("maxGroupCount", kh7Var2.Q2);
                edit3.putInt("maxMegagroupCount", kh7Var2.S2);
                edit3.putInt("maxEditTime", kh7Var2.T2);
                edit3.putInt("ratingDecay", kh7Var2.U2);
                edit3.putInt("maxRecentGifsCount", kh7Var2.a3);
                edit3.putInt("maxRecentStickersCount", kh7Var2.Y2);
                edit3.putInt("maxFaveStickersCount", kh7Var2.Z2);
                edit3.putInt("callReceiveTimeout", kh7Var2.b3);
                edit3.putInt("callRingTimeout", kh7Var2.c3);
                edit3.putInt("callConnectTimeout", kh7Var2.d3);
                edit3.putInt("callPacketTimeout", kh7Var2.e3);
                edit3.putString("linkPrefix", kh7Var2.P2);
                edit3.putInt("maxFolderPinnedDialogsCountDefault", kh7Var2.f3);
                edit3.putInt("maxFolderPinnedDialogsCountPremium", kh7Var2.g3);
                edit3.putInt("maxMessageLength", kh7Var2.l3);
                edit3.putInt("maxCaptionLength", kh7Var2.m3);
                edit3.putBoolean("preloadFeaturedStickers", kh7Var2.o3);
                edit3.putInt("revokeTimeLimit", kh7Var2.V2);
                edit3.putInt("revokeTimePmLimit", kh7Var2.W2);
                edit3.putInt("mapProvider", kh7Var2.h3);
                String str8 = kh7Var2.k3;
                if (str8 != null) {
                    edit3.putString("pk", str8);
                } else {
                    edit3.remove("pk");
                }
                edit3.putBoolean("canRevokePmInbox", kh7Var2.X2);
                edit3.putBoolean("fpnvAllowed", kh7Var2.G3);
                edit3.putBoolean("blockedCountry", kh7Var2.n3);
                edit3.putString("gifSearchBot", kh7Var2.r3);
                edit3.putString("imageSearchBot", kh7Var2.s3);
                edit3.putString("dcDomainName2", kh7Var2.t3);
                edit3.putInt("webFileDatacenterId", kh7Var2.u3);
                edit3.putString("suggestedLangCode", kh7Var2.v3);
                edit3.putBoolean("forceTryIpV6", z);
                String str9 = tL_config.autologin_token;
                kh7Var2.C3 = str9;
                edit3.putString("autologinToken", str9);
                edit3.commit();
                kh7Var2.getConnectionsManager().setForceTryIpV6(z);
                ag6 D02 = ag6.D0();
                int i6 = kh7Var2.currentAccount;
                int i7 = tL_config.lang_pack_version;
                int i8 = tL_config.base_lang_pack_version;
                xf6 xf6Var = D02.B;
                if (xf6Var != null && (xf6Var.i() || D02.B.j())) {
                    if (D02.B.g()) {
                        int i9 = D02.B.i;
                        if (i9 < i8) {
                            ef4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is out of date, applying (local is " + i9 + ", remote is " + i8 + ")");
                            D02.P = true;
                            xf6 xf6Var2 = D02.B;
                            D02.f(xf6Var2, xf6Var2.e, false, i6, new pf6(D02, i6, (byte) 0));
                        } else {
                            ef4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is up to date (local is " + i9 + ", remote is " + i8 + ")");
                        }
                    }
                    int i10 = D02.B.h;
                    if (i10 < i7) {
                        ef4.b("LocaleController checkUpdateForCurrentRemoteLocale version is out of date, applying (local is " + i10 + ", remote is " + i7 + ")");
                        D02.P = true;
                        xf6 xf6Var3 = D02.B;
                        D02.f(xf6Var3, xf6Var3.c, false, i6, new pf6(D02, i6, (byte) 1));
                    } else {
                        ef4.b("LocaleController checkUpdateForCurrentRemoteLocale version is up to date (local is " + i10 + ", remote is " + i7 + ")");
                    }
                }
                kh7Var2.getNotificationCenter().k(181, new Object[0]);
                return;
            case 9:
                kh7 kh7Var3 = (kh7) obj2;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) obj;
                kh7Var3.k4(tL_messages_invitedUsers.updates.users, false);
                kh7Var3.d4(tL_messages_invitedUsers.updates.chats, false);
                ArrayList<TLRPC.Chat> arrayList2 = tL_messages_invitedUsers.updates.chats;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    kh7Var3.getNotificationCenter().k(31, Long.valueOf(tL_messages_invitedUsers.updates.chats.get(0).id));
                    rj.f(kh7Var3.currentAccount, tL_messages_invitedUsers.updates.chats.get(0), tL_messages_invitedUsers);
                    return;
                }
                kh7Var3.getNotificationCenter().k(32, new Object[0]);
                return;
            case 10:
                ak7 ak7Var = (ak7) obj2;
                e97 e97Var = (e97) obj;
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(e97Var.k.getObjectSize());
                    e97Var.k.serializeToStream(nativeByteBuffer);
                    if (e97Var.a == 2) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    if (e97Var.f) {
                        i |= 2;
                    }
                    SQLitePreparedStatement executeFast2 = ak7Var.b.executeFast("REPLACE INTO unread_push_messages VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                    executeFast2.requery();
                    executeFast2.bindLong(1, e97.B0(e97Var.k));
                    executeFast2.bindInteger(2, e97Var.f1());
                    executeFast2.bindLong(3, e97Var.k.random_id);
                    executeFast2.bindInteger(4, e97Var.k.date);
                    executeFast2.bindByteBuffer(5, nativeByteBuffer);
                    CharSequence charSequence = e97Var.v;
                    if (charSequence == null) {
                        executeFast2.bindNull(6);
                    } else {
                        executeFast2.bindString(6, charSequence.toString());
                    }
                    String str10 = e97Var.b;
                    if (str10 == null) {
                        executeFast2.bindNull(7);
                    } else {
                        executeFast2.bindString(7, str10);
                    }
                    String str11 = e97Var.c;
                    if (str11 == null) {
                        executeFast2.bindNull(8);
                    } else {
                        executeFast2.bindString(8, str11);
                    }
                    executeFast2.bindInteger(9, i);
                    executeFast2.bindLong(10, e97.c2(ak7Var.currentAccount, e97Var.k, false, false));
                    executeFast2.bindInteger(11, (e97Var.I ? 1 : 0) + (e97Var.J ? 1 : 0));
                    executeFast2.step();
                    nativeByteBuffer.reuse();
                    executeFast2.dispose();
                    return;
                } catch (Exception e3) {
                    ak7Var.p(e3, true);
                    return;
                }
            case 11:
                o4b.v(((kea) obj2).currentAccount, false).e0((ArrayList) obj);
                return;
            case 12:
                e6c e6cVar = (e6c) obj2;
                HashMap hashMap = (HashMap) obj;
                HashSet hashSet = new HashSet();
                for (zj7 zj7Var : hashMap.keySet()) {
                    int intValue = ((Integer) hashMap.get(zj7Var)).intValue();
                    TLRPC.TL_forumTopic f3 = e6cVar.f(-zj7Var.a, zj7Var.b);
                    if (f3 != null) {
                        f3.read_outbox_max_id = Math.max(f3.read_outbox_max_id, intValue);
                        hashSet.add(Long.valueOf(-zj7Var.a));
                        TLRPC.Message message2 = f3.topMessage;
                        if (message2 != null && f3.read_outbox_max_id >= message2.id) {
                            message2.unread = false;
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    rt7.f(e6cVar.currentAccount).k(325, (Long) it.next(), Boolean.TRUE);
                }
                return;
            case 13:
                e6c e6cVar2 = (e6c) obj2;
                List list2 = (List) obj;
                lm6 lm6Var = e6cVar2.e;
                HashSet hashSet2 = new HashSet();
                lm6 lm6Var2 = null;
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    b6c b6cVar = (b6c) list2.get(i11);
                    if (b6cVar.i) {
                        if (lm6Var2 == null) {
                            lm6Var2 = new lm6();
                        }
                        ArrayList arrayList3 = (ArrayList) lm6Var2.f(b6cVar.b);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            lm6Var2.k(b6cVar.b, arrayList3);
                        }
                        TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                        if (ne2.o0(e6cVar2.currentAccount, b6cVar.b)) {
                            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                            tL_forumTopic.from_id = tL_peerUser;
                            tL_peerUser.user_id = b6cVar.c;
                        } else {
                            tL_forumTopic.id = (int) b6cVar.c;
                        }
                        arrayList3.add(tL_forumTopic);
                    } else {
                        TLRPC.TL_forumTopic f4 = e6cVar2.f(-b6cVar.b, b6cVar.c);
                        if (f4 != null) {
                            if (b6cVar.j) {
                                int i12 = b6cVar.e;
                                if (i12 >= 0) {
                                    f4.unread_count = i12;
                                }
                                int i13 = b6cVar.d;
                                if (i13 >= 0) {
                                    f4.unread_mentions_count = i13;
                                }
                            } else {
                                lm6Var.l(e6c.p(f4.top_message, -b6cVar.b));
                                f4.topMessage = b6cVar.g;
                                f4.groupedMessages = b6cVar.h;
                                int i14 = b6cVar.f;
                                f4.top_message = i14;
                                f4.unread_count = b6cVar.e;
                                f4.unread_mentions_count = b6cVar.d;
                                lm6Var.k(e6c.p(i14, -b6cVar.b), f4);
                            }
                            int i15 = b6cVar.a;
                            if (i15 > 0) {
                                f4.totalMessagesCount = i15;
                            }
                            hashSet2.add(Long.valueOf(-b6cVar.b));
                        }
                        if (f4 != null && b6cVar.k) {
                            f4.totalMessagesCount = 0;
                            e6cVar2.k(b6cVar.b, b6cVar.c);
                        }
                    }
                }
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    e6cVar2.y(((Long) it2.next()).longValue(), true);
                }
                if (lm6Var2 != null) {
                    for (int i16 = 0; i16 < lm6Var2.m(); i16++) {
                        e6cVar2.v(-lm6Var2.j(i16), (ArrayList) lm6Var2.n(i16), null);
                    }
                    return;
                }
                return;
            case 14:
                e6c e6cVar3 = (e6c) obj2;
                e eVar = (e) obj;
                e6cVar3.getClass();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
                String M0 = ag6.M0(2131748721, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = ag6.a0(null, null, 2131748691, Integer.valueOf(kh7.s1(e6cVar3.currentAccount).n4.A1.f()));
                alertDialog$Builder.j(ag6.M0(2131747505, null), null);
                eVar.showDialog(qdVar);
                return;
            case 15:
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) obj;
                rc rcVar = ((b1) obj2).n2;
                rcVar.b.remove(tL_aiComposeTone);
                rcVar.d();
                rcVar.c();
                TL_aicompose.saveTone savetone = new TL_aicompose.saveTone();
                savetone.tone = TL_aicompose.InputAiComposeTone.from(tL_aiComposeTone);
                savetone.unsave = true;
                ConnectionsManager.getInstance(rcVar.a).sendRequest(savetone, null);
                return;
            case 16:
                f0 f0Var = (f0) obj2;
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = (TL_aicompose.TL_aiComposeTone) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(ProfileActivity.Q2(tL_aiComposeTone2.author_id));
                    f0Var.dismiss();
                    return;
                }
                return;
            case 17:
                ((View.OnClickListener) obj).onClick((o5) obj2);
                return;
            case 18:
                a aVar = (a) obj2;
                boolean canScrollVertically = ((g5a) obj).canScrollVertically(-1);
                boolean z2 = !canScrollVertically;
                if (aVar.F1 != z2) {
                    ValueAnimator valueAnimator = aVar.H1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    float f5 = aVar.G1;
                    aVar.F1 = z2;
                    if (!canScrollVertically) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f5, f);
                    aVar.H1 = ofFloat;
                    ofFloat.addUpdateListener(new r5(aVar, (byte) 4));
                    aVar.H1.addListener(new t5(aVar, z2, (byte) 1));
                    aVar.H1.setDuration(320L);
                    aVar.H1.setInterpolator(j63.h);
                    aVar.H1.start();
                    return;
                }
                return;
            case 19:
                a aVar2 = (a) obj2;
                boolean canScrollVertically2 = ((RecyclerView) obj).canScrollVertically(-1);
                boolean z3 = !canScrollVertically2;
                if (aVar2.F1 != z3) {
                    ValueAnimator valueAnimator2 = aVar2.H1;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    float f6 = aVar2.G1;
                    aVar2.F1 = z3;
                    if (!canScrollVertically2) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f6, f);
                    aVar2.H1 = ofFloat2;
                    ofFloat2.addUpdateListener(new r5(aVar2, (byte) 3));
                    aVar2.H1.addListener(new t5(aVar2, z3, (byte) 0));
                    aVar2.H1.setDuration(320L);
                    aVar2.H1.setInterpolator(j63.h);
                    aVar2.H1.start();
                    return;
                }
                return;
            case 20:
                ActionBarLayout actionBarLayout = (ActionBarLayout) obj2;
                Drawable drawable = ActionBarLayout.w1;
                actionBarLayout.d0((e) obj, false);
                actionBarLayout.setVisibility(8);
                View view = actionBarLayout.I0;
                if (view != null) {
                    view.setVisibility(8);
                    return;
                }
                return;
            case 21:
                e eVar2 = (e) obj2;
                e eVar3 = (e) obj;
                Drawable drawable2 = ActionBarLayout.w1;
                if (eVar2 != null) {
                    eVar2.onTransitionAnimationEnd(false, false);
                }
                eVar3.onTransitionAnimationEnd(true, false);
                eVar3.onBecomeFullyVisible();
                return;
            case 22:
                cc ccVar = (cc) obj2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                if (userFull != null) {
                    ccVar.Z = false;
                    TL_payments.starRefProgram starrefprogram = userFull.starref_program;
                    ccVar.b0 = starrefprogram;
                    if (starrefprogram == null) {
                        ccVar.Z = true;
                        ccVar.b0 = ccVar.E0();
                        ccVar.a0 = null;
                    } else {
                        TL_payments.starRefProgram starrefprogram2 = new TL_payments.starRefProgram();
                        ccVar.a0 = starrefprogram2;
                        TL_payments.starRefProgram starrefprogram3 = ccVar.b0;
                        starrefprogram2.commission_permille = starrefprogram3.commission_permille;
                        starrefprogram2.duration_months = starrefprogram3.duration_months;
                    }
                }
                ccVar.K0(true);
                return;
            case 23:
                vj8 vj8Var = (vj8) obj;
                if (((boolean[]) obj2)[0]) {
                    vj8Var.run();
                    return;
                }
                return;
            case 24:
                ((us) obj2).c0((TLRPC.TL_messages_archivedStickers) obj);
                return;
            case 25:
                o oVar = (o) obj2;
                iu iuVar = (iu) obj;
                fx fxVar = oVar.L;
                if (fxVar != null) {
                    fxVar.a(true);
                }
                if (oVar.O0 == iuVar) {
                    oVar.O0 = null;
                    return;
                }
                return;
            case 26:
                ((o) obj2).T0.d();
                ((AnimatorSet) obj).start();
                return;
            case 27:
                ((tv) obj2).b((SpannableString) obj);
                return;
            case 28:
                h10.a = (AudioManager) ((Context) obj2).getSystemService("audio");
                ((kt2) obj).e();
                return;
            default:
                f40 f40Var = (f40) obj2;
                Throwable th = (Throwable) obj;
                f40Var.getClass();
                if (th instanceof Exception) {
                    runtimeException = (Exception) th;
                } else {
                    runtimeException = new RuntimeException(th);
                }
                f40Var.g(runtimeException);
                return;
        }
    }
}
