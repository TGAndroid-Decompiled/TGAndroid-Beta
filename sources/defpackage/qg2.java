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
public final class qg2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public qg2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        rs3 rs3Var;
        Object[] objArr;
        int i;
        Exception runtimeException;
        byte b = this.a;
        float f = 0.0f;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                yt7 f2 = yt7.f(((vg2) obj2).currentAccount);
                Boolean bool = Boolean.FALSE;
                f2.k(33, (TLRPC.ChatFull) obj, 0, bool, bool);
                return;
            case 1:
                nx2 nx2Var = (nx2) obj2;
                nx2Var.E = false;
                SharedPreferences.Editor edit = qh7.s1(nx2Var.currentAccount).a4.edit();
                String str = ((TLRPC.TL_help_inviteText) obj).message;
                nx2Var.y = str;
                edit.putString("invitelink", str);
                edit.putInt("invitelinktime", (int) (System.currentTimeMillis() / 1000));
                edit.commit();
                return;
            case 2:
                ss3 ss3Var = (ss3) obj2;
                TLObject tLObject = (TLObject) obj;
                rs3 rs3Var2 = ss3Var.P;
                rs3 rs3Var3 = ss3Var.O;
                rs3 rs3Var4 = ss3Var.N;
                rs3 rs3Var5 = ss3Var.M;
                rs3 rs3Var6 = ss3Var.L;
                rs3 rs3Var7 = ss3Var.K;
                ss3Var.F = false;
                ss3Var.getUserConfig().b0 = System.currentTimeMillis();
                ss3Var.getUserConfig().u(false);
                if (tLObject != null) {
                    TL_account.autoDownloadSettings autodownloadsettings = (TL_account.autoDownloadSettings) tLObject;
                    rs3Var7.d(autodownloadsettings.low);
                    rs3Var7.e = false;
                    rs3Var6.d(autodownloadsettings.medium);
                    rs3Var5.d(autodownloadsettings.high);
                    for (int i2 = 0; i2 < 3; i2++) {
                        if (i2 == 0) {
                            rs3Var = rs3Var4;
                        } else if (i2 == 1) {
                            rs3Var = rs3Var3;
                        } else {
                            rs3Var = rs3Var2;
                        }
                        if (rs3Var.a(rs3Var7)) {
                            rs3Var.d(autodownloadsettings.low);
                            rs3Var.e = false;
                        } else if (rs3Var.a(rs3Var6)) {
                            rs3Var.d(autodownloadsettings.medium);
                        } else if (rs3Var.a(rs3Var5)) {
                            rs3Var.d(autodownloadsettings.high);
                        }
                    }
                    SharedPreferences.Editor edit2 = qh7.s1(ss3Var.currentAccount).a4.edit();
                    edit2.putString("mobilePreset", rs3Var4.toString());
                    edit2.putString("wifiPreset", rs3Var3.toString());
                    edit2.putString("roamingPreset", rs3Var2.toString());
                    edit2.putString("preset0", rs3Var7.toString());
                    edit2.putString("preset1", rs3Var6.toString());
                    edit2.putString("preset2", rs3Var5.toString());
                    edit2.commit();
                    rs3Var7.toString();
                    rs3Var6.toString();
                    rs3Var5.toString();
                    ss3Var.g();
                    return;
                }
                return;
            case 3:
                ss3 ss3Var2 = (ss3) obj2;
                ArrayList arrayList = (ArrayList) obj;
                try {
                    SQLitePreparedStatement executeFast = ss3Var2.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE hash = ? AND id = ?");
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        executeFast.requery();
                        executeFast.bindInteger(1, ((k97) arrayList.get(i3)).F0().dc_id);
                        executeFast.bindLong(2, ((k97) arrayList.get(i3)).F0().id);
                        executeFast.step();
                        try {
                            df4.H(ss3Var2.currentAccount);
                            df4.O(((k97) arrayList.get(i3)).k, false, true).delete();
                        } catch (Exception e) {
                            if4.g(e, true);
                        }
                    }
                    executeFast.dispose();
                    return;
                } catch (Exception e2) {
                    if4.g(e2, true);
                    return;
                }
            case 4:
                qh7.s1(((mz4) obj2).currentAccount).Z3(((TLRPC.TL_payments_paymentResult) obj).updates, false);
                return;
            case 5:
                qh7 qh7Var = (qh7) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                vea sendMessagesHelper = qh7Var.getSendMessagesHelper();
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
                            c.D(qh7Var.currentAccount).g.o(message.id, tL_messageActionWalletTonConnectRequest.session_id);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 6:
                fg6 D0 = fg6.D0();
                TLRPC.TL_langPackDifference tL_langPackDifference = ((TL_update.TL_updateLangPack) obj).difference;
                int i4 = ((qh7) obj2).currentAccount;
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
                fg6.D0().Z0(((qh7) obj2).currentAccount, ((TL_update.TL_updateLangPackTooLong) obj).lang_code, false, null);
                return;
            case 8:
                qh7 qh7Var2 = (qh7) obj2;
                TLRPC.TL_config tL_config = (TLRPC.TL_config) obj;
                qh7Var2.getDownloadController().s(false);
                qh7Var2.a3(true);
                qh7Var2.K(true);
                qh7Var2.F3 = true;
                qh7Var2.S2 = tL_config.megagroup_size_max;
                qh7Var2.Q2 = tL_config.chat_size_max;
                qh7Var2.T2 = tL_config.edit_time_limit;
                qh7Var2.U2 = tL_config.rating_e_decay;
                qh7Var2.Y2 = tL_config.stickers_recent_limit;
                qh7Var2.V2 = tL_config.revoke_time_limit;
                qh7Var2.W2 = tL_config.revoke_pm_time_limit;
                qh7Var2.X2 = tL_config.revoke_pm_inbox;
                qh7Var2.G3 = tL_config.fpnv_allowed;
                String str3 = tL_config.me_url_prefix;
                qh7Var2.P2 = str3;
                boolean z = tL_config.force_try_ipv6;
                if (str3.endsWith("/")) {
                    qh7Var2.P2 = gu2.m(1, 0, qh7Var2.P2);
                }
                boolean startsWith = qh7Var2.P2.startsWith("https://");
                String str4 = qh7Var2.P2;
                if (startsWith) {
                    qh7Var2.P2 = str4.substring(8);
                } else if (str4.startsWith("http://")) {
                    qh7Var2.P2 = qh7Var2.P2.substring(7);
                }
                qh7Var2.b3 = tL_config.call_receive_timeout_ms;
                qh7Var2.c3 = tL_config.call_ring_timeout_ms;
                qh7Var2.d3 = tL_config.call_connect_timeout_ms;
                qh7Var2.e3 = tL_config.call_packet_timeout_ms;
                qh7Var2.l3 = tL_config.message_length_max;
                qh7Var2.m3 = tL_config.caption_length_max;
                qh7Var2.o3 = tL_config.preload_featured_stickers;
                String str5 = tL_config.gif_search_username;
                if (str5 != null) {
                    qh7Var2.r3 = str5;
                }
                if (qh7Var2.s3 != null) {
                    qh7Var2.s3 = tL_config.img_search_username;
                }
                qh7Var2.n3 = tL_config.blocked_mode;
                qh7Var2.t3 = tL_config.dc_txt_domain_name;
                qh7Var2.u3 = tL_config.webfile_dc_id;
                String str6 = tL_config.suggested_lang_code;
                if (str6 != null) {
                    String str7 = qh7Var2.v3;
                    if (str7 != null && str7.equals(str6)) {
                        objArr = null;
                    } else {
                        objArr = 1;
                    }
                    qh7Var2.v3 = tL_config.suggested_lang_code;
                    if (objArr != null) {
                        fg6.D0().V0(qh7Var2.currentAccount, true);
                    }
                }
                svb.m1(qh7Var2.currentAccount, false);
                svb.F(false);
                if (tL_config.static_maps_provider == null) {
                    tL_config.static_maps_provider = "telegram";
                }
                qh7Var2.k3 = null;
                qh7Var2.h3 = 2;
                qh7Var2.i3 = 0;
                to9.s(tL_config.static_maps_provider, new StringBuilder("map providers = "));
                String[] split = tL_config.static_maps_provider.split(",");
                for (int i5 = 0; i5 < split.length; i5++) {
                    String[] split2 = split[i5].split("\\+");
                    if (split2.length > 0) {
                        String[] split3 = split2[0].split(":");
                        if (split3.length > 0) {
                            if ("yandex".equals(split3[0])) {
                                if (i5 == 0) {
                                    if (split2.length > 1) {
                                        qh7Var2.h3 = 3;
                                    } else {
                                        qh7Var2.h3 = 1;
                                    }
                                }
                                qh7Var2.i3 |= 4;
                            } else if ("google".equals(split3[0])) {
                                if (i5 == 0 && split2.length > 1) {
                                    qh7Var2.h3 = 4;
                                }
                                qh7Var2.i3 |= 1;
                            } else if ("telegram".equals(split3[0])) {
                                if (i5 == 0) {
                                    qh7Var2.h3 = 2;
                                }
                                qh7Var2.i3 |= 2;
                            }
                            if (split3.length > 1) {
                                qh7Var2.k3 = split3[1];
                            }
                        }
                    }
                }
                SharedPreferences.Editor edit3 = qh7Var2.a4.edit();
                edit3.putBoolean("remoteConfigLoaded", qh7Var2.F3);
                edit3.putInt("maxGroupCount", qh7Var2.Q2);
                edit3.putInt("maxMegagroupCount", qh7Var2.S2);
                edit3.putInt("maxEditTime", qh7Var2.T2);
                edit3.putInt("ratingDecay", qh7Var2.U2);
                edit3.putInt("maxRecentGifsCount", qh7Var2.a3);
                edit3.putInt("maxRecentStickersCount", qh7Var2.Y2);
                edit3.putInt("maxFaveStickersCount", qh7Var2.Z2);
                edit3.putInt("callReceiveTimeout", qh7Var2.b3);
                edit3.putInt("callRingTimeout", qh7Var2.c3);
                edit3.putInt("callConnectTimeout", qh7Var2.d3);
                edit3.putInt("callPacketTimeout", qh7Var2.e3);
                edit3.putString("linkPrefix", qh7Var2.P2);
                edit3.putInt("maxFolderPinnedDialogsCountDefault", qh7Var2.f3);
                edit3.putInt("maxFolderPinnedDialogsCountPremium", qh7Var2.g3);
                edit3.putInt("maxMessageLength", qh7Var2.l3);
                edit3.putInt("maxCaptionLength", qh7Var2.m3);
                edit3.putBoolean("preloadFeaturedStickers", qh7Var2.o3);
                edit3.putInt("revokeTimeLimit", qh7Var2.V2);
                edit3.putInt("revokeTimePmLimit", qh7Var2.W2);
                edit3.putInt("mapProvider", qh7Var2.h3);
                String str8 = qh7Var2.k3;
                if (str8 != null) {
                    edit3.putString("pk", str8);
                } else {
                    edit3.remove("pk");
                }
                edit3.putBoolean("canRevokePmInbox", qh7Var2.X2);
                edit3.putBoolean("fpnvAllowed", qh7Var2.G3);
                edit3.putBoolean("blockedCountry", qh7Var2.n3);
                edit3.putString("gifSearchBot", qh7Var2.r3);
                edit3.putString("imageSearchBot", qh7Var2.s3);
                edit3.putString("dcDomainName2", qh7Var2.t3);
                edit3.putInt("webFileDatacenterId", qh7Var2.u3);
                edit3.putString("suggestedLangCode", qh7Var2.v3);
                edit3.putBoolean("forceTryIpV6", z);
                String str9 = tL_config.autologin_token;
                qh7Var2.C3 = str9;
                edit3.putString("autologinToken", str9);
                edit3.commit();
                qh7Var2.getConnectionsManager().setForceTryIpV6(z);
                fg6 D02 = fg6.D0();
                int i6 = qh7Var2.currentAccount;
                int i7 = tL_config.lang_pack_version;
                int i8 = tL_config.base_lang_pack_version;
                cg6 cg6Var = D02.B;
                if (cg6Var != null && (cg6Var.i() || D02.B.j())) {
                    if (D02.B.g()) {
                        int i9 = D02.B.i;
                        if (i9 < i8) {
                            if4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is out of date, applying (local is " + i9 + ", remote is " + i8 + ")");
                            D02.P = true;
                            cg6 cg6Var2 = D02.B;
                            D02.f(cg6Var2, cg6Var2.e, false, i6, new uf6(D02, i6, (byte) 0));
                        } else {
                            if4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is up to date (local is " + i9 + ", remote is " + i8 + ")");
                        }
                    }
                    int i10 = D02.B.h;
                    if (i10 < i7) {
                        if4.b("LocaleController checkUpdateForCurrentRemoteLocale version is out of date, applying (local is " + i10 + ", remote is " + i7 + ")");
                        D02.P = true;
                        cg6 cg6Var3 = D02.B;
                        D02.f(cg6Var3, cg6Var3.c, false, i6, new uf6(D02, i6, (byte) 1));
                    } else {
                        if4.b("LocaleController checkUpdateForCurrentRemoteLocale version is up to date (local is " + i10 + ", remote is " + i7 + ")");
                    }
                }
                qh7Var2.getNotificationCenter().k(181, new Object[0]);
                return;
            case 9:
                qh7 qh7Var3 = (qh7) obj2;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) obj;
                qh7Var3.k4(tL_messages_invitedUsers.updates.users, false);
                qh7Var3.d4(tL_messages_invitedUsers.updates.chats, false);
                ArrayList<TLRPC.Chat> arrayList2 = tL_messages_invitedUsers.updates.chats;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    qh7Var3.getNotificationCenter().k(31, Long.valueOf(tL_messages_invitedUsers.updates.chats.get(0).id));
                    xj.f(qh7Var3.currentAccount, tL_messages_invitedUsers.updates.chats.get(0), tL_messages_invitedUsers);
                    return;
                }
                qh7Var3.getNotificationCenter().k(32, new Object[0]);
                return;
            case 10:
                gk7 gk7Var = (gk7) obj2;
                k97 k97Var = (k97) obj;
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(k97Var.k.getObjectSize());
                    k97Var.k.serializeToStream(nativeByteBuffer);
                    if (k97Var.a == 2) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    if (k97Var.f) {
                        i |= 2;
                    }
                    SQLitePreparedStatement executeFast2 = gk7Var.b.executeFast("REPLACE INTO unread_push_messages VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                    executeFast2.requery();
                    executeFast2.bindLong(1, k97.B0(k97Var.k));
                    executeFast2.bindInteger(2, k97Var.f1());
                    executeFast2.bindLong(3, k97Var.k.random_id);
                    executeFast2.bindInteger(4, k97Var.k.date);
                    executeFast2.bindByteBuffer(5, nativeByteBuffer);
                    CharSequence charSequence = k97Var.v;
                    if (charSequence == null) {
                        executeFast2.bindNull(6);
                    } else {
                        executeFast2.bindString(6, charSequence.toString());
                    }
                    String str10 = k97Var.b;
                    if (str10 == null) {
                        executeFast2.bindNull(7);
                    } else {
                        executeFast2.bindString(7, str10);
                    }
                    String str11 = k97Var.c;
                    if (str11 == null) {
                        executeFast2.bindNull(8);
                    } else {
                        executeFast2.bindString(8, str11);
                    }
                    executeFast2.bindInteger(9, i);
                    executeFast2.bindLong(10, k97.c2(gk7Var.currentAccount, k97Var.k, false, false));
                    executeFast2.bindInteger(11, (k97Var.I ? 1 : 0) + (k97Var.J ? 1 : 0));
                    executeFast2.step();
                    nativeByteBuffer.reuse();
                    executeFast2.dispose();
                    return;
                } catch (Exception e3) {
                    gk7Var.p(e3, true);
                    return;
                }
            case 11:
                x4b.v(((vea) obj2).currentAccount, false).e0((ArrayList) obj);
                return;
            case 12:
                l6c l6cVar = (l6c) obj2;
                HashMap hashMap = (HashMap) obj;
                HashSet hashSet = new HashSet();
                for (fk7 fk7Var : hashMap.keySet()) {
                    int intValue = ((Integer) hashMap.get(fk7Var)).intValue();
                    TLRPC.TL_forumTopic f3 = l6cVar.f(-fk7Var.a, fk7Var.b);
                    if (f3 != null) {
                        f3.read_outbox_max_id = Math.max(f3.read_outbox_max_id, intValue);
                        hashSet.add(Long.valueOf(-fk7Var.a));
                        TLRPC.Message message2 = f3.topMessage;
                        if (message2 != null && f3.read_outbox_max_id >= message2.id) {
                            message2.unread = false;
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    yt7.f(l6cVar.currentAccount).k(325, (Long) it.next(), Boolean.TRUE);
                }
                return;
            case 13:
                l6c l6cVar2 = (l6c) obj2;
                List list2 = (List) obj;
                qm6 qm6Var = l6cVar2.e;
                HashSet hashSet2 = new HashSet();
                qm6 qm6Var2 = null;
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    i6c i6cVar = (i6c) list2.get(i11);
                    if (i6cVar.i) {
                        if (qm6Var2 == null) {
                            qm6Var2 = new qm6();
                        }
                        ArrayList arrayList3 = (ArrayList) qm6Var2.f(i6cVar.b);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            qm6Var2.k(i6cVar.b, arrayList3);
                        }
                        TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                        if (se2.o0(l6cVar2.currentAccount, i6cVar.b)) {
                            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                            tL_forumTopic.from_id = tL_peerUser;
                            tL_peerUser.user_id = i6cVar.c;
                        } else {
                            tL_forumTopic.id = (int) i6cVar.c;
                        }
                        arrayList3.add(tL_forumTopic);
                    } else {
                        TLRPC.TL_forumTopic f4 = l6cVar2.f(-i6cVar.b, i6cVar.c);
                        if (f4 != null) {
                            if (i6cVar.j) {
                                int i12 = i6cVar.e;
                                if (i12 >= 0) {
                                    f4.unread_count = i12;
                                }
                                int i13 = i6cVar.d;
                                if (i13 >= 0) {
                                    f4.unread_mentions_count = i13;
                                }
                            } else {
                                qm6Var.l(l6c.p(f4.top_message, -i6cVar.b));
                                f4.topMessage = i6cVar.g;
                                f4.groupedMessages = i6cVar.h;
                                int i14 = i6cVar.f;
                                f4.top_message = i14;
                                f4.unread_count = i6cVar.e;
                                f4.unread_mentions_count = i6cVar.d;
                                qm6Var.k(l6c.p(i14, -i6cVar.b), f4);
                            }
                            int i15 = i6cVar.a;
                            if (i15 > 0) {
                                f4.totalMessagesCount = i15;
                            }
                            hashSet2.add(Long.valueOf(-i6cVar.b));
                        }
                        if (f4 != null && i6cVar.k) {
                            f4.totalMessagesCount = 0;
                            l6cVar2.k(i6cVar.b, i6cVar.c);
                        }
                    }
                }
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    l6cVar2.y(((Long) it2.next()).longValue(), true);
                }
                if (qm6Var2 != null) {
                    for (int i16 = 0; i16 < qm6Var2.m(); i16++) {
                        l6cVar2.v(-qm6Var2.j(i16), (ArrayList) qm6Var2.n(i16), null);
                    }
                    return;
                }
                return;
            case 14:
                l6c l6cVar3 = (l6c) obj2;
                e eVar = (e) obj;
                l6cVar3.getClass();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
                String M0 = fg6.M0(2131748722, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M0;
                wdVar.U = fg6.a0(null, null, 2131748692, Integer.valueOf(qh7.s1(l6cVar3.currentAccount).n4.A1.f()));
                alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                eVar.showDialog(wdVar);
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
                    S.presentFragment(ProfileActivity.a3(tL_aiComposeTone2.author_id));
                    f0Var.dismiss();
                    return;
                }
                return;
            case 17:
                ((View.OnClickListener) obj).onClick((o5) obj2);
                return;
            case 18:
                a aVar = (a) obj2;
                boolean canScrollVertically = ((q5a) obj).canScrollVertically(-1);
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
                    aVar.H1.setInterpolator(n63.h);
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
                    aVar2.H1.setInterpolator(n63.h);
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
                ec ecVar = (ec) obj2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                if (userFull != null) {
                    ecVar.Z = false;
                    TL_payments.starRefProgram starrefprogram = userFull.starref_program;
                    ecVar.b0 = starrefprogram;
                    if (starrefprogram == null) {
                        ecVar.Z = true;
                        ecVar.b0 = ecVar.E0();
                        ecVar.a0 = null;
                    } else {
                        TL_payments.starRefProgram starrefprogram2 = new TL_payments.starRefProgram();
                        ecVar.a0 = starrefprogram2;
                        TL_payments.starRefProgram starrefprogram3 = ecVar.b0;
                        starrefprogram2.commission_permille = starrefprogram3.commission_permille;
                        starrefprogram2.duration_months = starrefprogram3.duration_months;
                    }
                }
                ecVar.K0(true);
                return;
            case 23:
                dk8 dk8Var = (dk8) obj;
                if (((boolean[]) obj2)[0]) {
                    dk8Var.run();
                    return;
                }
                return;
            case 24:
                ((zs) obj2).c0((TLRPC.TL_messages_archivedStickers) obj);
                return;
            case 25:
                o oVar = (o) obj2;
                nu nuVar = (nu) obj;
                kx kxVar = oVar.L;
                if (kxVar != null) {
                    kxVar.a(true);
                }
                if (oVar.O0 == nuVar) {
                    oVar.O0 = null;
                    return;
                }
                return;
            case 26:
                ((o) obj2).T0.d();
                ((AnimatorSet) obj).start();
                return;
            case 27:
                ((yv) obj2).b((SpannableString) obj);
                return;
            case 28:
                m10.a = (AudioManager) ((Context) obj2).getSystemService("audio");
                ((ot2) obj).e();
                return;
            default:
                k40 k40Var = (k40) obj2;
                Throwable th = (Throwable) obj;
                k40Var.getClass();
                if (th instanceof Exception) {
                    runtimeException = (Exception) th;
                } else {
                    runtimeException = new RuntimeException(th);
                }
                k40Var.g(runtimeException);
                return;
        }
    }
}
