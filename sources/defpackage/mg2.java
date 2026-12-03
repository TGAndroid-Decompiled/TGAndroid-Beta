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
public final class mg2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public mg2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        ms3 ms3Var;
        Object[] objArr;
        int i;
        Exception runtimeException;
        byte b = this.a;
        float f = 0.0f;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                es7 f2 = es7.f(((rg2) obj2).currentAccount);
                Boolean bool = Boolean.FALSE;
                f2.k(31, (TLRPC.ChatFull) obj, 0, bool, bool);
                return;
            case 1:
                jx2 jx2Var = (jx2) obj2;
                jx2Var.E = false;
                SharedPreferences.Editor edit = ah7.s1(jx2Var.currentAccount).a4.edit();
                String str = ((TLRPC.TL_help_inviteText) obj).message;
                jx2Var.y = str;
                edit.putString("invitelink", str);
                edit.putInt("invitelinktime", (int) (System.currentTimeMillis() / 1000));
                edit.commit();
                return;
            case 2:
                ns3 ns3Var = (ns3) obj2;
                TLObject tLObject = (TLObject) obj;
                ms3 ms3Var2 = ns3Var.P;
                ms3 ms3Var3 = ns3Var.O;
                ms3 ms3Var4 = ns3Var.N;
                ms3 ms3Var5 = ns3Var.M;
                ms3 ms3Var6 = ns3Var.L;
                ms3 ms3Var7 = ns3Var.K;
                ns3Var.F = false;
                ns3Var.getUserConfig().b0 = System.currentTimeMillis();
                ns3Var.getUserConfig().u(false);
                if (tLObject != null) {
                    TL_account.autoDownloadSettings autodownloadsettings = (TL_account.autoDownloadSettings) tLObject;
                    ms3Var7.d(autodownloadsettings.low);
                    ms3Var7.e = false;
                    ms3Var6.d(autodownloadsettings.medium);
                    ms3Var5.d(autodownloadsettings.high);
                    for (int i2 = 0; i2 < 3; i2++) {
                        if (i2 == 0) {
                            ms3Var = ms3Var4;
                        } else if (i2 == 1) {
                            ms3Var = ms3Var3;
                        } else {
                            ms3Var = ms3Var2;
                        }
                        if (ms3Var.a(ms3Var7)) {
                            ms3Var.d(autodownloadsettings.low);
                            ms3Var.e = false;
                        } else if (ms3Var.a(ms3Var6)) {
                            ms3Var.d(autodownloadsettings.medium);
                        } else if (ms3Var.a(ms3Var5)) {
                            ms3Var.d(autodownloadsettings.high);
                        }
                    }
                    SharedPreferences.Editor edit2 = ah7.s1(ns3Var.currentAccount).a4.edit();
                    edit2.putString("mobilePreset", ms3Var4.toString());
                    edit2.putString("wifiPreset", ms3Var3.toString());
                    edit2.putString("roamingPreset", ms3Var2.toString());
                    edit2.putString("preset0", ms3Var7.toString());
                    edit2.putString("preset1", ms3Var6.toString());
                    edit2.putString("preset2", ms3Var5.toString());
                    edit2.commit();
                    ms3Var7.toString();
                    ms3Var6.toString();
                    ms3Var5.toString();
                    ns3Var.g();
                    return;
                }
                return;
            case 3:
                ns3 ns3Var2 = (ns3) obj2;
                ArrayList arrayList = (ArrayList) obj;
                try {
                    SQLitePreparedStatement executeFast = ns3Var2.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE hash = ? AND id = ?");
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        executeFast.requery();
                        executeFast.bindInteger(1, ((u87) arrayList.get(i3)).F0().dc_id);
                        executeFast.bindLong(2, ((u87) arrayList.get(i3)).F0().id);
                        executeFast.step();
                        try {
                            qe4.H(ns3Var2.currentAccount);
                            qe4.O(((u87) arrayList.get(i3)).k, false, true).delete();
                        } catch (Exception e) {
                            ve4.g(e, true);
                        }
                    }
                    executeFast.dispose();
                    return;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
            case 4:
                ah7.s1(((yy4) obj2).currentAccount).Z3(((TLRPC.TL_payments_paymentResult) obj).updates, false);
                return;
            case 5:
                ah7 ah7Var = (ah7) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                dda sendMessagesHelper = ah7Var.getSendMessagesHelper();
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
                            c.D(ah7Var.currentAccount).g.o(message.id, tL_messageActionWalletTonConnectRequest.session_id);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 6:
                qf6 D0 = qf6.D0();
                TLRPC.TL_langPackDifference tL_langPackDifference = ((TL_update.TL_updateLangPack) obj).difference;
                int i4 = ((ah7) obj2).currentAccount;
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
                qf6.D0().Z0(((ah7) obj2).currentAccount, ((TL_update.TL_updateLangPackTooLong) obj).lang_code, false, null);
                return;
            case 8:
                ah7 ah7Var2 = (ah7) obj2;
                TLRPC.TL_config tL_config = (TLRPC.TL_config) obj;
                ah7Var2.getDownloadController().s(false);
                ah7Var2.a3(true);
                ah7Var2.K(true);
                ah7Var2.F3 = true;
                ah7Var2.S2 = tL_config.megagroup_size_max;
                ah7Var2.Q2 = tL_config.chat_size_max;
                ah7Var2.T2 = tL_config.edit_time_limit;
                ah7Var2.U2 = tL_config.rating_e_decay;
                ah7Var2.Y2 = tL_config.stickers_recent_limit;
                ah7Var2.V2 = tL_config.revoke_time_limit;
                ah7Var2.W2 = tL_config.revoke_pm_time_limit;
                ah7Var2.X2 = tL_config.revoke_pm_inbox;
                ah7Var2.G3 = tL_config.fpnv_allowed;
                String str3 = tL_config.me_url_prefix;
                ah7Var2.P2 = str3;
                boolean z = tL_config.force_try_ipv6;
                if (str3.endsWith("/")) {
                    ah7Var2.P2 = zt2.m(1, 0, ah7Var2.P2);
                }
                boolean startsWith = ah7Var2.P2.startsWith("https://");
                String str4 = ah7Var2.P2;
                if (startsWith) {
                    ah7Var2.P2 = str4.substring(8);
                } else if (str4.startsWith("http://")) {
                    ah7Var2.P2 = ah7Var2.P2.substring(7);
                }
                ah7Var2.b3 = tL_config.call_receive_timeout_ms;
                ah7Var2.c3 = tL_config.call_ring_timeout_ms;
                ah7Var2.d3 = tL_config.call_connect_timeout_ms;
                ah7Var2.e3 = tL_config.call_packet_timeout_ms;
                ah7Var2.l3 = tL_config.message_length_max;
                ah7Var2.m3 = tL_config.caption_length_max;
                ah7Var2.o3 = tL_config.preload_featured_stickers;
                String str5 = tL_config.gif_search_username;
                if (str5 != null) {
                    ah7Var2.r3 = str5;
                }
                if (ah7Var2.s3 != null) {
                    ah7Var2.s3 = tL_config.img_search_username;
                }
                ah7Var2.n3 = tL_config.blocked_mode;
                ah7Var2.t3 = tL_config.dc_txt_domain_name;
                ah7Var2.u3 = tL_config.webfile_dc_id;
                String str6 = tL_config.suggested_lang_code;
                if (str6 != null) {
                    String str7 = ah7Var2.v3;
                    if (str7 != null && str7.equals(str6)) {
                        objArr = null;
                    } else {
                        objArr = 1;
                    }
                    ah7Var2.v3 = tL_config.suggested_lang_code;
                    if (objArr != null) {
                        qf6.D0().V0(ah7Var2.currentAccount, true);
                    }
                }
                wtb.k1(ah7Var2.currentAccount, false);
                wtb.F(false);
                if (tL_config.static_maps_provider == null) {
                    tL_config.static_maps_provider = "telegram";
                }
                ah7Var2.k3 = null;
                ah7Var2.h3 = 2;
                ah7Var2.i3 = 0;
                ep9.r(tL_config.static_maps_provider, new StringBuilder("map providers = "));
                String[] split = tL_config.static_maps_provider.split(",");
                for (int i5 = 0; i5 < split.length; i5++) {
                    String[] split2 = split[i5].split("\\+");
                    if (split2.length > 0) {
                        String[] split3 = split2[0].split(":");
                        if (split3.length > 0) {
                            if ("yandex".equals(split3[0])) {
                                if (i5 == 0) {
                                    if (split2.length > 1) {
                                        ah7Var2.h3 = 3;
                                    } else {
                                        ah7Var2.h3 = 1;
                                    }
                                }
                                ah7Var2.i3 |= 4;
                            } else if ("google".equals(split3[0])) {
                                if (i5 == 0 && split2.length > 1) {
                                    ah7Var2.h3 = 4;
                                }
                                ah7Var2.i3 |= 1;
                            } else if ("telegram".equals(split3[0])) {
                                if (i5 == 0) {
                                    ah7Var2.h3 = 2;
                                }
                                ah7Var2.i3 |= 2;
                            }
                            if (split3.length > 1) {
                                ah7Var2.k3 = split3[1];
                            }
                        }
                    }
                }
                SharedPreferences.Editor edit3 = ah7Var2.a4.edit();
                edit3.putBoolean("remoteConfigLoaded", ah7Var2.F3);
                edit3.putInt("maxGroupCount", ah7Var2.Q2);
                edit3.putInt("maxMegagroupCount", ah7Var2.S2);
                edit3.putInt("maxEditTime", ah7Var2.T2);
                edit3.putInt("ratingDecay", ah7Var2.U2);
                edit3.putInt("maxRecentGifsCount", ah7Var2.a3);
                edit3.putInt("maxRecentStickersCount", ah7Var2.Y2);
                edit3.putInt("maxFaveStickersCount", ah7Var2.Z2);
                edit3.putInt("callReceiveTimeout", ah7Var2.b3);
                edit3.putInt("callRingTimeout", ah7Var2.c3);
                edit3.putInt("callConnectTimeout", ah7Var2.d3);
                edit3.putInt("callPacketTimeout", ah7Var2.e3);
                edit3.putString("linkPrefix", ah7Var2.P2);
                edit3.putInt("maxFolderPinnedDialogsCountDefault", ah7Var2.f3);
                edit3.putInt("maxFolderPinnedDialogsCountPremium", ah7Var2.g3);
                edit3.putInt("maxMessageLength", ah7Var2.l3);
                edit3.putInt("maxCaptionLength", ah7Var2.m3);
                edit3.putBoolean("preloadFeaturedStickers", ah7Var2.o3);
                edit3.putInt("revokeTimeLimit", ah7Var2.V2);
                edit3.putInt("revokeTimePmLimit", ah7Var2.W2);
                edit3.putInt("mapProvider", ah7Var2.h3);
                String str8 = ah7Var2.k3;
                if (str8 != null) {
                    edit3.putString("pk", str8);
                } else {
                    edit3.remove("pk");
                }
                edit3.putBoolean("canRevokePmInbox", ah7Var2.X2);
                edit3.putBoolean("fpnvAllowed", ah7Var2.G3);
                edit3.putBoolean("blockedCountry", ah7Var2.n3);
                edit3.putString("gifSearchBot", ah7Var2.r3);
                edit3.putString("imageSearchBot", ah7Var2.s3);
                edit3.putString("dcDomainName2", ah7Var2.t3);
                edit3.putInt("webFileDatacenterId", ah7Var2.u3);
                edit3.putString("suggestedLangCode", ah7Var2.v3);
                edit3.putBoolean("forceTryIpV6", z);
                String str9 = tL_config.autologin_token;
                ah7Var2.C3 = str9;
                edit3.putString("autologinToken", str9);
                edit3.commit();
                ah7Var2.getConnectionsManager().setForceTryIpV6(z);
                qf6 D02 = qf6.D0();
                int i6 = ah7Var2.currentAccount;
                int i7 = tL_config.lang_pack_version;
                int i8 = tL_config.base_lang_pack_version;
                nf6 nf6Var = D02.B;
                if (nf6Var != null && (nf6Var.i() || D02.B.j())) {
                    if (D02.B.g()) {
                        int i9 = D02.B.i;
                        if (i9 < i8) {
                            ve4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is out of date, applying (local is " + i9 + ", remote is " + i8 + ")");
                            D02.P = true;
                            nf6 nf6Var2 = D02.B;
                            D02.f(nf6Var2, nf6Var2.e, false, i6, new ff6(D02, i6, (byte) 0));
                        } else {
                            ve4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is up to date (local is " + i9 + ", remote is " + i8 + ")");
                        }
                    }
                    int i10 = D02.B.h;
                    if (i10 < i7) {
                        ve4.b("LocaleController checkUpdateForCurrentRemoteLocale version is out of date, applying (local is " + i10 + ", remote is " + i7 + ")");
                        D02.P = true;
                        nf6 nf6Var3 = D02.B;
                        D02.f(nf6Var3, nf6Var3.c, false, i6, new ff6(D02, i6, (byte) 1));
                    } else {
                        ve4.b("LocaleController checkUpdateForCurrentRemoteLocale version is up to date (local is " + i10 + ", remote is " + i7 + ")");
                    }
                }
                ah7Var2.getNotificationCenter().k(179, new Object[0]);
                return;
            case 9:
                ah7 ah7Var3 = (ah7) obj2;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) obj;
                ah7Var3.k4(tL_messages_invitedUsers.updates.users, false);
                ah7Var3.d4(tL_messages_invitedUsers.updates.chats, false);
                ArrayList<TLRPC.Chat> arrayList2 = tL_messages_invitedUsers.updates.chats;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    ah7Var3.getNotificationCenter().k(29, Long.valueOf(tL_messages_invitedUsers.updates.chats.get(0).id));
                    rj.f(ah7Var3.currentAccount, tL_messages_invitedUsers.updates.chats.get(0), tL_messages_invitedUsers);
                    return;
                }
                ah7Var3.getNotificationCenter().k(30, new Object[0]);
                return;
            case 10:
                pj7 pj7Var = (pj7) obj2;
                u87 u87Var = (u87) obj;
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(u87Var.k.getObjectSize());
                    u87Var.k.serializeToStream(nativeByteBuffer);
                    if (u87Var.a == 2) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    if (u87Var.f) {
                        i |= 2;
                    }
                    SQLitePreparedStatement executeFast2 = pj7Var.b.executeFast("REPLACE INTO unread_push_messages VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                    executeFast2.requery();
                    executeFast2.bindLong(1, u87.B0(u87Var.k));
                    executeFast2.bindInteger(2, u87Var.f1());
                    executeFast2.bindLong(3, u87Var.k.random_id);
                    executeFast2.bindInteger(4, u87Var.k.date);
                    executeFast2.bindByteBuffer(5, nativeByteBuffer);
                    CharSequence charSequence = u87Var.v;
                    if (charSequence == null) {
                        executeFast2.bindNull(6);
                    } else {
                        executeFast2.bindString(6, charSequence.toString());
                    }
                    String str10 = u87Var.b;
                    if (str10 == null) {
                        executeFast2.bindNull(7);
                    } else {
                        executeFast2.bindString(7, str10);
                    }
                    String str11 = u87Var.c;
                    if (str11 == null) {
                        executeFast2.bindNull(8);
                    } else {
                        executeFast2.bindString(8, str11);
                    }
                    executeFast2.bindInteger(9, i);
                    executeFast2.bindLong(10, u87.c2(pj7Var.currentAccount, u87Var.k, false, false));
                    executeFast2.bindInteger(11, (u87Var.I ? 1 : 0) + (u87Var.J ? 1 : 0));
                    executeFast2.step();
                    nativeByteBuffer.reuse();
                    executeFast2.dispose();
                    return;
                } catch (Exception e3) {
                    pj7Var.p(e3, true);
                    return;
                }
            case 11:
                c3b.v(((dda) obj2).currentAccount, false).e0((ArrayList) obj);
                return;
            case 12:
                q4c q4cVar = (q4c) obj2;
                HashMap hashMap = (HashMap) obj;
                HashSet hashSet = new HashSet();
                for (oj7 oj7Var : hashMap.keySet()) {
                    int intValue = ((Integer) hashMap.get(oj7Var)).intValue();
                    TLRPC.TL_forumTopic f3 = q4cVar.f(-oj7Var.a, oj7Var.b);
                    if (f3 != null) {
                        f3.read_outbox_max_id = Math.max(f3.read_outbox_max_id, intValue);
                        hashSet.add(Long.valueOf(-oj7Var.a));
                        TLRPC.Message message2 = f3.topMessage;
                        if (message2 != null && f3.read_outbox_max_id >= message2.id) {
                            message2.unread = false;
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    es7.f(q4cVar.currentAccount).k(323, (Long) it.next(), Boolean.TRUE);
                }
                return;
            case 13:
                q4c q4cVar2 = (q4c) obj2;
                List list2 = (List) obj;
                bm6 bm6Var = q4cVar2.e;
                HashSet hashSet2 = new HashSet();
                bm6 bm6Var2 = null;
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    n4c n4cVar = (n4c) list2.get(i11);
                    if (n4cVar.i) {
                        if (bm6Var2 == null) {
                            bm6Var2 = new bm6();
                        }
                        ArrayList arrayList3 = (ArrayList) bm6Var2.f(n4cVar.b);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            bm6Var2.k(n4cVar.b, arrayList3);
                        }
                        TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                        if (oe2.o0(q4cVar2.currentAccount, n4cVar.b)) {
                            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                            tL_forumTopic.from_id = tL_peerUser;
                            tL_peerUser.user_id = n4cVar.c;
                        } else {
                            tL_forumTopic.id = (int) n4cVar.c;
                        }
                        arrayList3.add(tL_forumTopic);
                    } else {
                        TLRPC.TL_forumTopic f4 = q4cVar2.f(-n4cVar.b, n4cVar.c);
                        if (f4 != null) {
                            if (n4cVar.j) {
                                int i12 = n4cVar.e;
                                if (i12 >= 0) {
                                    f4.unread_count = i12;
                                }
                                int i13 = n4cVar.d;
                                if (i13 >= 0) {
                                    f4.unread_mentions_count = i13;
                                }
                            } else {
                                bm6Var.l(q4c.p(f4.top_message, -n4cVar.b));
                                f4.topMessage = n4cVar.g;
                                f4.groupedMessages = n4cVar.h;
                                int i14 = n4cVar.f;
                                f4.top_message = i14;
                                f4.unread_count = n4cVar.e;
                                f4.unread_mentions_count = n4cVar.d;
                                bm6Var.k(q4c.p(i14, -n4cVar.b), f4);
                            }
                            int i15 = n4cVar.a;
                            if (i15 > 0) {
                                f4.totalMessagesCount = i15;
                            }
                            hashSet2.add(Long.valueOf(-n4cVar.b));
                        }
                        if (f4 != null && n4cVar.k) {
                            f4.totalMessagesCount = 0;
                            q4cVar2.k(n4cVar.b, n4cVar.c);
                        }
                    }
                }
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    q4cVar2.y(((Long) it2.next()).longValue(), true);
                }
                if (bm6Var2 != null) {
                    for (int i16 = 0; i16 < bm6Var2.m(); i16++) {
                        q4cVar2.v(-bm6Var2.j(i16), (ArrayList) bm6Var2.n(i16), null);
                    }
                    return;
                }
                return;
            case 14:
                q4c q4cVar3 = (q4c) obj2;
                e eVar = (e) obj;
                q4cVar3.getClass();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
                String M0 = qf6.M0(2131748721, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = qf6.a0(null, null, 2131748691, Integer.valueOf(ah7.s1(q4cVar3.currentAccount).n4.z1.f()));
                alertDialog$Builder.j(qf6.M0(2131747545, null), null);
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
                boolean canScrollVertically = ((y3a) obj).canScrollVertically(-1);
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
                    aVar.H1.setInterpolator(k63.h);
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
                    aVar2.H1.setInterpolator(k63.h);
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
                rj8 rj8Var = (rj8) obj;
                if (((boolean[]) obj2)[0]) {
                    rj8Var.run();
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
