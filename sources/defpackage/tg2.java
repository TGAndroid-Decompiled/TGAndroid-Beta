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
public final class tg2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public tg2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        ts3 ts3Var;
        Object[] objArr;
        int i;
        byte b = this.a;
        float f = 0.0f;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ru7 f2 = ru7.f(((yg2) obj2).currentAccount);
                Boolean bool = Boolean.FALSE;
                f2.k(33, (TLRPC.ChatFull) obj, 0, bool, bool);
                return;
            case 1:
                px2 px2Var = (px2) obj2;
                px2Var.E = false;
                SharedPreferences.Editor edit = li7.s1(px2Var.currentAccount).a4.edit();
                String str = ((TLRPC.TL_help_inviteText) obj).message;
                px2Var.y = str;
                edit.putString("invitelink", str);
                edit.putInt("invitelinktime", (int) (System.currentTimeMillis() / 1000));
                edit.commit();
                return;
            case 2:
                us3 us3Var = (us3) obj2;
                TLObject tLObject = (TLObject) obj;
                ts3 ts3Var2 = us3Var.P;
                ts3 ts3Var3 = us3Var.O;
                ts3 ts3Var4 = us3Var.N;
                ts3 ts3Var5 = us3Var.M;
                ts3 ts3Var6 = us3Var.L;
                ts3 ts3Var7 = us3Var.K;
                us3Var.F = false;
                us3Var.getUserConfig().b0 = System.currentTimeMillis();
                us3Var.getUserConfig().u(false);
                if (tLObject != null) {
                    TL_account.autoDownloadSettings autodownloadsettings = (TL_account.autoDownloadSettings) tLObject;
                    ts3Var7.d(autodownloadsettings.low);
                    ts3Var7.e = false;
                    ts3Var6.d(autodownloadsettings.medium);
                    ts3Var5.d(autodownloadsettings.high);
                    for (int i2 = 0; i2 < 3; i2++) {
                        if (i2 == 0) {
                            ts3Var = ts3Var4;
                        } else if (i2 == 1) {
                            ts3Var = ts3Var3;
                        } else {
                            ts3Var = ts3Var2;
                        }
                        if (ts3Var.a(ts3Var7)) {
                            ts3Var.d(autodownloadsettings.low);
                            ts3Var.e = false;
                        } else if (ts3Var.a(ts3Var6)) {
                            ts3Var.d(autodownloadsettings.medium);
                        } else if (ts3Var.a(ts3Var5)) {
                            ts3Var.d(autodownloadsettings.high);
                        }
                    }
                    SharedPreferences.Editor edit2 = li7.s1(us3Var.currentAccount).a4.edit();
                    edit2.putString("mobilePreset", ts3Var4.toString());
                    edit2.putString("wifiPreset", ts3Var3.toString());
                    edit2.putString("roamingPreset", ts3Var2.toString());
                    edit2.putString("preset0", ts3Var7.toString());
                    edit2.putString("preset1", ts3Var6.toString());
                    edit2.putString("preset2", ts3Var5.toString());
                    edit2.commit();
                    ts3Var7.toString();
                    ts3Var6.toString();
                    ts3Var5.toString();
                    us3Var.g();
                    return;
                }
                return;
            case 3:
                us3 us3Var2 = (us3) obj2;
                ArrayList arrayList = (ArrayList) obj;
                try {
                    SQLitePreparedStatement executeFast = us3Var2.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE hash = ? AND id = ?");
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        executeFast.requery();
                        executeFast.bindInteger(1, ((ca7) arrayList.get(i3)).F0().dc_id);
                        executeFast.bindLong(2, ((ca7) arrayList.get(i3)).F0().id);
                        executeFast.step();
                        try {
                            gf4.H(us3Var2.currentAccount);
                            gf4.O(((ca7) arrayList.get(i3)).k, false, true).delete();
                        } catch (Exception e) {
                            lf4.g(e, true);
                        }
                    }
                    executeFast.dispose();
                    return;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return;
                }
            case 4:
                li7.s1(((oz4) obj2).currentAccount).Z3(((TLRPC.TL_payments_paymentResult) obj).updates, false);
                return;
            case 5:
                li7 li7Var = (li7) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                ifa sendMessagesHelper = li7Var.getSendMessagesHelper();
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
                            c.D(li7Var.currentAccount).g.o(message.id, tL_messageActionWalletTonConnectRequest.session_id);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 6:
                jh6 D0 = jh6.D0();
                TLRPC.TL_langPackDifference tL_langPackDifference = ((TL_update.TL_updateLangPack) obj).difference;
                int i4 = ((li7) obj2).currentAccount;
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
                jh6.D0().Z0(((li7) obj2).currentAccount, ((TL_update.TL_updateLangPackTooLong) obj).lang_code, false, null);
                return;
            case 8:
                li7 li7Var2 = (li7) obj2;
                TLRPC.TL_config tL_config = (TLRPC.TL_config) obj;
                li7Var2.getDownloadController().s(false);
                li7Var2.a3(true);
                li7Var2.K(true);
                li7Var2.F3 = true;
                li7Var2.S2 = tL_config.megagroup_size_max;
                li7Var2.Q2 = tL_config.chat_size_max;
                li7Var2.T2 = tL_config.edit_time_limit;
                li7Var2.U2 = tL_config.rating_e_decay;
                li7Var2.Y2 = tL_config.stickers_recent_limit;
                li7Var2.V2 = tL_config.revoke_time_limit;
                li7Var2.W2 = tL_config.revoke_pm_time_limit;
                li7Var2.X2 = tL_config.revoke_pm_inbox;
                li7Var2.G3 = tL_config.fpnv_allowed;
                String str3 = tL_config.me_url_prefix;
                li7Var2.P2 = str3;
                boolean z = tL_config.force_try_ipv6;
                if (str3.endsWith("/")) {
                    li7Var2.P2 = ku2.m(1, 0, li7Var2.P2);
                }
                boolean startsWith = li7Var2.P2.startsWith("https://");
                String str4 = li7Var2.P2;
                if (startsWith) {
                    li7Var2.P2 = str4.substring(8);
                } else if (str4.startsWith("http://")) {
                    li7Var2.P2 = li7Var2.P2.substring(7);
                }
                li7Var2.b3 = tL_config.call_receive_timeout_ms;
                li7Var2.c3 = tL_config.call_ring_timeout_ms;
                li7Var2.d3 = tL_config.call_connect_timeout_ms;
                li7Var2.e3 = tL_config.call_packet_timeout_ms;
                li7Var2.l3 = tL_config.message_length_max;
                li7Var2.m3 = tL_config.caption_length_max;
                li7Var2.o3 = tL_config.preload_featured_stickers;
                String str5 = tL_config.gif_search_username;
                if (str5 != null) {
                    li7Var2.r3 = str5;
                }
                if (li7Var2.s3 != null) {
                    li7Var2.s3 = tL_config.img_search_username;
                }
                li7Var2.n3 = tL_config.blocked_mode;
                li7Var2.t3 = tL_config.dc_txt_domain_name;
                li7Var2.u3 = tL_config.webfile_dc_id;
                String str6 = tL_config.suggested_lang_code;
                if (str6 != null) {
                    String str7 = li7Var2.v3;
                    if (str7 != null && str7.equals(str6)) {
                        objArr = null;
                    } else {
                        objArr = 1;
                    }
                    li7Var2.v3 = tL_config.suggested_lang_code;
                    if (objArr != null) {
                        jh6.D0().V0(li7Var2.currentAccount, true);
                    }
                }
                jwb.m1(li7Var2.currentAccount, false);
                jwb.F(false);
                if (tL_config.static_maps_provider == null) {
                    tL_config.static_maps_provider = "telegram";
                }
                li7Var2.k3 = null;
                li7Var2.h3 = 2;
                li7Var2.i3 = 0;
                gp9.s(tL_config.static_maps_provider, new StringBuilder("map providers = "));
                String[] split = tL_config.static_maps_provider.split(",");
                for (int i5 = 0; i5 < split.length; i5++) {
                    String[] split2 = split[i5].split("\\+");
                    if (split2.length > 0) {
                        String[] split3 = split2[0].split(":");
                        if (split3.length > 0) {
                            if ("yandex".equals(split3[0])) {
                                if (i5 == 0) {
                                    if (split2.length > 1) {
                                        li7Var2.h3 = 3;
                                    } else {
                                        li7Var2.h3 = 1;
                                    }
                                }
                                li7Var2.i3 |= 4;
                            } else if ("google".equals(split3[0])) {
                                if (i5 == 0 && split2.length > 1) {
                                    li7Var2.h3 = 4;
                                }
                                li7Var2.i3 |= 1;
                            } else if ("telegram".equals(split3[0])) {
                                if (i5 == 0) {
                                    li7Var2.h3 = 2;
                                }
                                li7Var2.i3 |= 2;
                            }
                            if (split3.length > 1) {
                                li7Var2.k3 = split3[1];
                            }
                        }
                    }
                }
                SharedPreferences.Editor edit3 = li7Var2.a4.edit();
                edit3.putBoolean("remoteConfigLoaded", li7Var2.F3);
                edit3.putInt("maxGroupCount", li7Var2.Q2);
                edit3.putInt("maxMegagroupCount", li7Var2.S2);
                edit3.putInt("maxEditTime", li7Var2.T2);
                edit3.putInt("ratingDecay", li7Var2.U2);
                edit3.putInt("maxRecentGifsCount", li7Var2.a3);
                edit3.putInt("maxRecentStickersCount", li7Var2.Y2);
                edit3.putInt("maxFaveStickersCount", li7Var2.Z2);
                edit3.putInt("callReceiveTimeout", li7Var2.b3);
                edit3.putInt("callRingTimeout", li7Var2.c3);
                edit3.putInt("callConnectTimeout", li7Var2.d3);
                edit3.putInt("callPacketTimeout", li7Var2.e3);
                edit3.putString("linkPrefix", li7Var2.P2);
                edit3.putInt("maxFolderPinnedDialogsCountDefault", li7Var2.f3);
                edit3.putInt("maxFolderPinnedDialogsCountPremium", li7Var2.g3);
                edit3.putInt("maxMessageLength", li7Var2.l3);
                edit3.putInt("maxCaptionLength", li7Var2.m3);
                edit3.putBoolean("preloadFeaturedStickers", li7Var2.o3);
                edit3.putInt("revokeTimeLimit", li7Var2.V2);
                edit3.putInt("revokeTimePmLimit", li7Var2.W2);
                edit3.putInt("mapProvider", li7Var2.h3);
                String str8 = li7Var2.k3;
                if (str8 != null) {
                    edit3.putString("pk", str8);
                } else {
                    edit3.remove("pk");
                }
                edit3.putBoolean("canRevokePmInbox", li7Var2.X2);
                edit3.putBoolean("fpnvAllowed", li7Var2.G3);
                edit3.putBoolean("blockedCountry", li7Var2.n3);
                edit3.putString("gifSearchBot", li7Var2.r3);
                edit3.putString("imageSearchBot", li7Var2.s3);
                edit3.putString("dcDomainName2", li7Var2.t3);
                edit3.putInt("webFileDatacenterId", li7Var2.u3);
                edit3.putString("suggestedLangCode", li7Var2.v3);
                edit3.putBoolean("forceTryIpV6", z);
                String str9 = tL_config.autologin_token;
                li7Var2.C3 = str9;
                edit3.putString("autologinToken", str9);
                edit3.commit();
                li7Var2.getConnectionsManager().setForceTryIpV6(z);
                jh6 D02 = jh6.D0();
                int i6 = li7Var2.currentAccount;
                int i7 = tL_config.lang_pack_version;
                int i8 = tL_config.base_lang_pack_version;
                gh6 gh6Var = D02.B;
                if (gh6Var != null && (gh6Var.i() || D02.B.j())) {
                    if (D02.B.g()) {
                        int i9 = D02.B.i;
                        if (i9 < i8) {
                            lf4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is out of date, applying (local is " + i9 + ", remote is " + i8 + ")");
                            D02.P = true;
                            gh6 gh6Var2 = D02.B;
                            D02.f(gh6Var2, gh6Var2.e, false, i6, new yg6(D02, i6, (byte) 0));
                        } else {
                            lf4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is up to date (local is " + i9 + ", remote is " + i8 + ")");
                        }
                    }
                    int i10 = D02.B.h;
                    if (i10 < i7) {
                        lf4.b("LocaleController checkUpdateForCurrentRemoteLocale version is out of date, applying (local is " + i10 + ", remote is " + i7 + ")");
                        D02.P = true;
                        gh6 gh6Var3 = D02.B;
                        D02.f(gh6Var3, gh6Var3.c, false, i6, new yg6(D02, i6, (byte) 1));
                    } else {
                        lf4.b("LocaleController checkUpdateForCurrentRemoteLocale version is up to date (local is " + i10 + ", remote is " + i7 + ")");
                    }
                }
                li7Var2.getNotificationCenter().k(181, new Object[0]);
                return;
            case 9:
                li7 li7Var3 = (li7) obj2;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) obj;
                li7Var3.k4(tL_messages_invitedUsers.updates.users, false);
                li7Var3.d4(tL_messages_invitedUsers.updates.chats, false);
                ArrayList<TLRPC.Chat> arrayList2 = tL_messages_invitedUsers.updates.chats;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    li7Var3.getNotificationCenter().k(31, Long.valueOf(tL_messages_invitedUsers.updates.chats.get(0).id));
                    ck.f(li7Var3.currentAccount, tL_messages_invitedUsers.updates.chats.get(0), tL_messages_invitedUsers);
                    return;
                }
                li7Var3.getNotificationCenter().k(32, new Object[0]);
                return;
            case 10:
                zk7 zk7Var = (zk7) obj2;
                ca7 ca7Var = (ca7) obj;
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(ca7Var.k.getObjectSize());
                    ca7Var.k.serializeToStream(nativeByteBuffer);
                    if (ca7Var.a == 2) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    if (ca7Var.f) {
                        i |= 2;
                    }
                    SQLitePreparedStatement executeFast2 = zk7Var.b.executeFast("REPLACE INTO unread_push_messages VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                    executeFast2.requery();
                    executeFast2.bindLong(1, ca7.B0(ca7Var.k));
                    executeFast2.bindInteger(2, ca7Var.f1());
                    executeFast2.bindLong(3, ca7Var.k.random_id);
                    executeFast2.bindInteger(4, ca7Var.k.date);
                    executeFast2.bindByteBuffer(5, nativeByteBuffer);
                    CharSequence charSequence = ca7Var.v;
                    if (charSequence == null) {
                        executeFast2.bindNull(6);
                    } else {
                        executeFast2.bindString(6, charSequence.toString());
                    }
                    String str10 = ca7Var.b;
                    if (str10 == null) {
                        executeFast2.bindNull(7);
                    } else {
                        executeFast2.bindString(7, str10);
                    }
                    String str11 = ca7Var.c;
                    if (str11 == null) {
                        executeFast2.bindNull(8);
                    } else {
                        executeFast2.bindString(8, str11);
                    }
                    executeFast2.bindInteger(9, i);
                    executeFast2.bindLong(10, ca7.c2(zk7Var.currentAccount, ca7Var.k, false, false));
                    executeFast2.bindInteger(11, (ca7Var.I ? 1 : 0) + (ca7Var.J ? 1 : 0));
                    executeFast2.step();
                    nativeByteBuffer.reuse();
                    executeFast2.dispose();
                    return;
                } catch (Exception e3) {
                    zk7Var.p(e3, true);
                    return;
                }
            case 11:
                o5b.v(((ifa) obj2).currentAccount, false).e0((ArrayList) obj);
                return;
            case 12:
                z6c z6cVar = (z6c) obj2;
                HashMap hashMap = (HashMap) obj;
                HashSet hashSet = new HashSet();
                for (yk7 yk7Var : hashMap.keySet()) {
                    int intValue = ((Integer) hashMap.get(yk7Var)).intValue();
                    TLRPC.TL_forumTopic f3 = z6cVar.f(-yk7Var.a, yk7Var.b);
                    if (f3 != null) {
                        f3.read_outbox_max_id = Math.max(f3.read_outbox_max_id, intValue);
                        hashSet.add(Long.valueOf(-yk7Var.a));
                        TLRPC.Message message2 = f3.topMessage;
                        if (message2 != null && f3.read_outbox_max_id >= message2.id) {
                            message2.unread = false;
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ru7.f(z6cVar.currentAccount).k(325, (Long) it.next(), Boolean.TRUE);
                }
                return;
            case 13:
                z6c z6cVar2 = (z6c) obj2;
                List list2 = (List) obj;
                vn6 vn6Var = z6cVar2.e;
                HashSet hashSet2 = new HashSet();
                vn6 vn6Var2 = null;
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    w6c w6cVar = (w6c) list2.get(i11);
                    if (w6cVar.i) {
                        if (vn6Var2 == null) {
                            vn6Var2 = new vn6();
                        }
                        ArrayList arrayList3 = (ArrayList) vn6Var2.f(w6cVar.b);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            vn6Var2.k(w6cVar.b, arrayList3);
                        }
                        TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                        if (ve2.o0(z6cVar2.currentAccount, w6cVar.b)) {
                            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                            tL_forumTopic.from_id = tL_peerUser;
                            tL_peerUser.user_id = w6cVar.c;
                        } else {
                            tL_forumTopic.id = (int) w6cVar.c;
                        }
                        arrayList3.add(tL_forumTopic);
                    } else {
                        TLRPC.TL_forumTopic f4 = z6cVar2.f(-w6cVar.b, w6cVar.c);
                        if (f4 != null) {
                            if (w6cVar.j) {
                                int i12 = w6cVar.e;
                                if (i12 >= 0) {
                                    f4.unread_count = i12;
                                }
                                int i13 = w6cVar.d;
                                if (i13 >= 0) {
                                    f4.unread_mentions_count = i13;
                                }
                            } else {
                                vn6Var.l(z6c.p(f4.top_message, -w6cVar.b));
                                f4.topMessage = w6cVar.g;
                                f4.groupedMessages = w6cVar.h;
                                int i14 = w6cVar.f;
                                f4.top_message = i14;
                                f4.unread_count = w6cVar.e;
                                f4.unread_mentions_count = w6cVar.d;
                                vn6Var.k(z6c.p(i14, -w6cVar.b), f4);
                            }
                            int i15 = w6cVar.a;
                            if (i15 > 0) {
                                f4.totalMessagesCount = i15;
                            }
                            hashSet2.add(Long.valueOf(-w6cVar.b));
                        }
                        if (f4 != null && w6cVar.k) {
                            f4.totalMessagesCount = 0;
                            z6cVar2.k(w6cVar.b, w6cVar.c);
                        }
                    }
                }
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    z6cVar2.y(((Long) it2.next()).longValue(), true);
                }
                if (vn6Var2 != null) {
                    for (int i16 = 0; i16 < vn6Var2.m(); i16++) {
                        z6cVar2.v(-vn6Var2.j(i16), (ArrayList) vn6Var2.n(i16), null);
                    }
                    return;
                }
                return;
            case 14:
                z6c z6cVar3 = (z6c) obj2;
                e eVar = (e) obj;
                z6cVar3.getClass();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
                String M0 = jh6.M0(2131748705, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M0;
                ceVar.U = jh6.a0(null, null, 2131748675, Integer.valueOf(li7.s1(z6cVar3.currentAccount).n4.z1.f()));
                alertDialog$Builder.j(jh6.M0(2131747489, null), null);
                eVar.showDialog(ceVar);
                return;
            case 15:
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) obj;
                tc tcVar = ((b1) obj2).n2;
                tcVar.b.remove(tL_aiComposeTone);
                tcVar.d();
                tcVar.c();
                TL_aicompose.saveTone savetone = new TL_aicompose.saveTone();
                savetone.tone = TL_aicompose.InputAiComposeTone.from(tL_aiComposeTone);
                savetone.unsave = true;
                ConnectionsManager.getInstance(tcVar.a).sendRequest(savetone, null);
                return;
            case 16:
                f0 f0Var = (f0) obj2;
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = (TL_aicompose.TL_aiComposeTone) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(ProfileActivity.b3(tL_aiComposeTone2.author_id));
                    f0Var.dismiss();
                    return;
                }
                return;
            case 17:
                ((View.OnClickListener) obj).onClick((o5) obj2);
                return;
            case 18:
                a aVar = (a) obj2;
                boolean canScrollVertically = ((c6a) obj).canScrollVertically(-1);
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
                    aVar.H1.setInterpolator(r63.h);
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
                    aVar2.H1.setInterpolator(r63.h);
                    aVar2.H1.start();
                    return;
                }
                return;
            case 20:
                ActionBarLayout actionBarLayout = (ActionBarLayout) obj2;
                Drawable drawable = ActionBarLayout.w1;
                actionBarLayout.c0((e) obj, false);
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
                ec ecVar = (ec) obj2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                if (userFull != null) {
                    ecVar.Z = false;
                    TL_payments.starRefProgram starrefprogram = userFull.starref_program;
                    ecVar.b0 = starrefprogram;
                    if (starrefprogram == null) {
                        ecVar.Z = true;
                        ecVar.b0 = ecVar.F0();
                        ecVar.a0 = null;
                    } else {
                        TL_payments.starRefProgram starrefprogram2 = new TL_payments.starRefProgram();
                        ecVar.a0 = starrefprogram2;
                        TL_payments.starRefProgram starrefprogram3 = ecVar.b0;
                        starrefprogram2.commission_permille = starrefprogram3.commission_permille;
                        starrefprogram2.duration_months = starrefprogram3.duration_months;
                    }
                }
                ecVar.L0(true);
                return;
            case 23:
                ((View) obj2).postOnAnimation((ae) obj);
                return;
            case 24:
                ok8 ok8Var = (ok8) obj;
                if (((boolean[]) obj2)[0]) {
                    ok8Var.run();
                    return;
                }
                return;
            case 25:
                ((ft) obj2).d0((TLRPC.TL_messages_archivedStickers) obj);
                return;
            case 26:
                o oVar = (o) obj2;
                ru ruVar = (ru) obj;
                ox oxVar = oVar.L;
                if (oxVar != null) {
                    oxVar.a(true);
                }
                if (oVar.O0 == ruVar) {
                    oVar.O0 = null;
                    return;
                }
                return;
            case 27:
                ((o) obj2).T0.d();
                ((AnimatorSet) obj).start();
                return;
            case 28:
                ((cw) obj2).b((SpannableString) obj);
                return;
            default:
                q10.a = (AudioManager) ((Context) obj2).getSystemService("audio");
                ((st2) obj).e();
                return;
        }
    }
}
