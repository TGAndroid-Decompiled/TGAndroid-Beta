package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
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
import org.telegram.tlgen.TLMethod_aicompose_saveTone;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.o;
public final class hj2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public hj2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        fx3 fx3Var;
        Object[] objArr;
        int i;
        byte b = this.a;
        float f = 0.0f;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                v28 f2 = v28.f(((mj2) obj2).currentAccount);
                Boolean bool = Boolean.FALSE;
                f2.k(33, (TLRPC.ChatFull) obj, 0, bool, bool);
                return;
            case 1:
                h03 h03Var = (h03) obj2;
                h03Var.H = false;
                SharedPreferences.Editor edit = cq7.w1(h03Var.currentAccount).d4.edit();
                String str = ((TLRPC.TL_help_inviteText) obj).message;
                h03Var.y = str;
                edit.putString("invitelink", str);
                edit.putInt("invitelinktime", (int) (System.currentTimeMillis() / 1000));
                edit.commit();
                return;
            case 2:
                gx3 gx3Var = (gx3) obj2;
                TLObject tLObject = (TLObject) obj;
                fx3 fx3Var2 = gx3Var.S;
                fx3 fx3Var3 = gx3Var.R;
                fx3 fx3Var4 = gx3Var.Q;
                fx3 fx3Var5 = gx3Var.P;
                fx3 fx3Var6 = gx3Var.O;
                fx3 fx3Var7 = gx3Var.N;
                gx3Var.I = false;
                gx3Var.getUserConfig().e0 = System.currentTimeMillis();
                gx3Var.getUserConfig().u(false);
                if (tLObject != null) {
                    TL_account.autoDownloadSettings autodownloadsettings = (TL_account.autoDownloadSettings) tLObject;
                    fx3Var7.d(autodownloadsettings.low);
                    fx3Var7.e = false;
                    fx3Var6.d(autodownloadsettings.medium);
                    fx3Var5.d(autodownloadsettings.high);
                    for (int i2 = 0; i2 < 3; i2++) {
                        if (i2 == 0) {
                            fx3Var = fx3Var4;
                        } else if (i2 == 1) {
                            fx3Var = fx3Var3;
                        } else {
                            fx3Var = fx3Var2;
                        }
                        if (fx3Var.a(fx3Var7)) {
                            fx3Var.d(autodownloadsettings.low);
                            fx3Var.e = false;
                        } else if (fx3Var.a(fx3Var6)) {
                            fx3Var.d(autodownloadsettings.medium);
                        } else if (fx3Var.a(fx3Var5)) {
                            fx3Var.d(autodownloadsettings.high);
                        }
                    }
                    SharedPreferences.Editor edit2 = cq7.w1(gx3Var.currentAccount).d4.edit();
                    edit2.putString("mobilePreset", fx3Var4.toString());
                    edit2.putString("wifiPreset", fx3Var3.toString());
                    edit2.putString("roamingPreset", fx3Var2.toString());
                    edit2.putString("preset0", fx3Var7.toString());
                    edit2.putString("preset1", fx3Var6.toString());
                    edit2.putString("preset2", fx3Var5.toString());
                    edit2.commit();
                    fx3Var7.toString();
                    fx3Var6.toString();
                    fx3Var5.toString();
                    gx3Var.g();
                    return;
                }
                return;
            case 3:
                gx3 gx3Var2 = (gx3) obj2;
                ArrayList arrayList = (ArrayList) obj;
                try {
                    SQLitePreparedStatement executeFast = gx3Var2.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE hash = ? AND id = ?");
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        executeFast.requery();
                        executeFast.bindInteger(1, ((qh7) arrayList.get(i3)).I0().dc_id);
                        executeFast.bindLong(2, ((qh7) arrayList.get(i3)).I0().id);
                        executeFast.step();
                        try {
                            mk4.I(gx3Var2.currentAccount);
                            mk4.P(((qh7) arrayList.get(i3)).k, false, true).delete();
                        } catch (Exception e) {
                            rk4.g(e, true);
                        }
                    }
                    executeFast.dispose();
                    return;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    return;
                }
            case 4:
                cq7.w1(((k55) obj2).currentAccount).e4(((TLRPC.TL_payments_paymentResult) obj).updates, false);
                return;
            case 5:
                cq7 cq7Var = (cq7) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                epa sendMessagesHelper = cq7Var.getSendMessagesHelper();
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
                            c.F(cq7Var.currentAccount).g.o(message.id, tL_messageActionWalletTonConnectRequest.session_id);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 6:
                uo6 D0 = uo6.D0();
                TLRPC.TL_langPackDifference tL_langPackDifference = ((TL_update.TL_updateLangPack) obj).difference;
                int i4 = ((cq7) obj2).currentAccount;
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
                uo6.D0().Z0(((cq7) obj2).currentAccount, ((TL_update.TL_updateLangPackTooLong) obj).lang_code, false, null);
                return;
            case 8:
                cq7 cq7Var2 = (cq7) obj2;
                TLRPC.TL_config tL_config = (TLRPC.TL_config) obj;
                cq7Var2.getDownloadController().s(false);
                cq7Var2.e3(true);
                cq7Var2.K(true);
                cq7Var2.I3 = true;
                cq7Var2.V2 = tL_config.megagroup_size_max;
                cq7Var2.T2 = tL_config.chat_size_max;
                cq7Var2.W2 = tL_config.edit_time_limit;
                cq7Var2.X2 = tL_config.rating_e_decay;
                cq7Var2.b3 = tL_config.stickers_recent_limit;
                cq7Var2.Y2 = tL_config.revoke_time_limit;
                cq7Var2.Z2 = tL_config.revoke_pm_time_limit;
                cq7Var2.a3 = tL_config.revoke_pm_inbox;
                cq7Var2.J3 = tL_config.fpnv_allowed;
                String str3 = tL_config.me_url_prefix;
                cq7Var2.S2 = str3;
                boolean z = tL_config.force_try_ipv6;
                if (str3.endsWith("/")) {
                    cq7Var2.S2 = yw2.n(1, 0, cq7Var2.S2);
                }
                boolean startsWith = cq7Var2.S2.startsWith("https://");
                String str4 = cq7Var2.S2;
                if (startsWith) {
                    cq7Var2.S2 = str4.substring(8);
                } else if (str4.startsWith("http://")) {
                    cq7Var2.S2 = cq7Var2.S2.substring(7);
                }
                cq7Var2.e3 = tL_config.call_receive_timeout_ms;
                cq7Var2.f3 = tL_config.call_ring_timeout_ms;
                cq7Var2.g3 = tL_config.call_connect_timeout_ms;
                cq7Var2.h3 = tL_config.call_packet_timeout_ms;
                cq7Var2.o3 = tL_config.message_length_max;
                cq7Var2.p3 = tL_config.caption_length_max;
                cq7Var2.r3 = tL_config.preload_featured_stickers;
                String str5 = tL_config.gif_search_username;
                if (str5 != null) {
                    cq7Var2.u3 = str5;
                }
                if (cq7Var2.v3 != null) {
                    cq7Var2.v3 = tL_config.img_search_username;
                }
                cq7Var2.q3 = tL_config.blocked_mode;
                cq7Var2.w3 = tL_config.dc_txt_domain_name;
                cq7Var2.x3 = tL_config.webfile_dc_id;
                String str6 = tL_config.suggested_lang_code;
                if (str6 != null) {
                    String str7 = cq7Var2.y3;
                    if (str7 != null && str7.equals(str6)) {
                        objArr = null;
                    } else {
                        objArr = 1;
                    }
                    cq7Var2.y3 = tL_config.suggested_lang_code;
                    if (objArr != null) {
                        uo6.D0().V0(cq7Var2.currentAccount, true);
                    }
                }
                d7c.l1(cq7Var2.currentAccount, false);
                d7c.C(false);
                if (tL_config.static_maps_provider == null) {
                    tL_config.static_maps_provider = "telegram";
                }
                cq7Var2.n3 = null;
                cq7Var2.k3 = 2;
                cq7Var2.l3 = 0;
                hd9.r(tL_config.static_maps_provider, new StringBuilder("map providers = "));
                String[] split = tL_config.static_maps_provider.split(",");
                for (int i5 = 0; i5 < split.length; i5++) {
                    String[] split2 = split[i5].split("\\+");
                    if (split2.length > 0) {
                        String[] split3 = split2[0].split(":");
                        if (split3.length > 0) {
                            if ("yandex".equals(split3[0])) {
                                if (i5 == 0) {
                                    if (split2.length > 1) {
                                        cq7Var2.k3 = 3;
                                    } else {
                                        cq7Var2.k3 = 1;
                                    }
                                }
                                cq7Var2.l3 |= 4;
                            } else if ("google".equals(split3[0])) {
                                if (i5 == 0 && split2.length > 1) {
                                    cq7Var2.k3 = 4;
                                }
                                cq7Var2.l3 |= 1;
                            } else if ("telegram".equals(split3[0])) {
                                if (i5 == 0) {
                                    cq7Var2.k3 = 2;
                                }
                                cq7Var2.l3 |= 2;
                            }
                            if (split3.length > 1) {
                                cq7Var2.n3 = split3[1];
                            }
                        }
                    }
                }
                SharedPreferences.Editor edit3 = cq7Var2.d4.edit();
                edit3.putBoolean("remoteConfigLoaded", cq7Var2.I3);
                edit3.putInt("maxGroupCount", cq7Var2.T2);
                edit3.putInt("maxMegagroupCount", cq7Var2.V2);
                edit3.putInt("maxEditTime", cq7Var2.W2);
                edit3.putInt("ratingDecay", cq7Var2.X2);
                edit3.putInt("maxRecentGifsCount", cq7Var2.d3);
                edit3.putInt("maxRecentStickersCount", cq7Var2.b3);
                edit3.putInt("maxFaveStickersCount", cq7Var2.c3);
                edit3.putInt("callReceiveTimeout", cq7Var2.e3);
                edit3.putInt("callRingTimeout", cq7Var2.f3);
                edit3.putInt("callConnectTimeout", cq7Var2.g3);
                edit3.putInt("callPacketTimeout", cq7Var2.h3);
                edit3.putString("linkPrefix", cq7Var2.S2);
                edit3.putInt("maxFolderPinnedDialogsCountDefault", cq7Var2.i3);
                edit3.putInt("maxFolderPinnedDialogsCountPremium", cq7Var2.j3);
                edit3.putInt("maxMessageLength", cq7Var2.o3);
                edit3.putInt("maxCaptionLength", cq7Var2.p3);
                edit3.putBoolean("preloadFeaturedStickers", cq7Var2.r3);
                edit3.putInt("revokeTimeLimit", cq7Var2.Y2);
                edit3.putInt("revokeTimePmLimit", cq7Var2.Z2);
                edit3.putInt("mapProvider", cq7Var2.k3);
                String str8 = cq7Var2.n3;
                if (str8 != null) {
                    edit3.putString("pk", str8);
                } else {
                    edit3.remove("pk");
                }
                edit3.putBoolean("canRevokePmInbox", cq7Var2.a3);
                edit3.putBoolean("fpnvAllowed", cq7Var2.J3);
                edit3.putBoolean("blockedCountry", cq7Var2.q3);
                edit3.putString("gifSearchBot", cq7Var2.u3);
                edit3.putString("imageSearchBot", cq7Var2.v3);
                edit3.putString("dcDomainName2", cq7Var2.w3);
                edit3.putInt("webFileDatacenterId", cq7Var2.x3);
                edit3.putString("suggestedLangCode", cq7Var2.y3);
                edit3.putBoolean("forceTryIpV6", z);
                String str9 = tL_config.autologin_token;
                cq7Var2.F3 = str9;
                edit3.putString("autologinToken", str9);
                edit3.commit();
                cq7Var2.getConnectionsManager().setForceTryIpV6(z);
                uo6 D02 = uo6.D0();
                int i6 = cq7Var2.currentAccount;
                int i7 = tL_config.lang_pack_version;
                int i8 = tL_config.base_lang_pack_version;
                ro6 ro6Var = D02.B;
                if (ro6Var != null && (ro6Var.i() || D02.B.j())) {
                    if (D02.B.g()) {
                        int i9 = D02.B.i;
                        if (i9 < i8) {
                            rk4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is out of date, applying (local is " + i9 + ", remote is " + i8 + ")");
                            D02.P = true;
                            ro6 ro6Var2 = D02.B;
                            D02.f(ro6Var2, ro6Var2.e, false, i6, new jo6(D02, i6, (byte) 0));
                        } else {
                            rk4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is up to date (local is " + i9 + ", remote is " + i8 + ")");
                        }
                    }
                    int i10 = D02.B.h;
                    if (i10 < i7) {
                        rk4.b("LocaleController checkUpdateForCurrentRemoteLocale version is out of date, applying (local is " + i10 + ", remote is " + i7 + ")");
                        D02.P = true;
                        ro6 ro6Var3 = D02.B;
                        D02.f(ro6Var3, ro6Var3.c, false, i6, new jo6(D02, i6, (byte) 1));
                    } else {
                        rk4.b("LocaleController checkUpdateForCurrentRemoteLocale version is up to date (local is " + i10 + ", remote is " + i7 + ")");
                    }
                }
                cq7Var2.getNotificationCenter().k(181, new Object[0]);
                return;
            case 9:
                cq7 cq7Var3 = (cq7) obj2;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) obj;
                cq7Var3.p4(tL_messages_invitedUsers.updates.users, false);
                cq7Var3.i4(tL_messages_invitedUsers.updates.chats, false);
                ArrayList<TLRPC.Chat> arrayList2 = tL_messages_invitedUsers.updates.chats;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    cq7Var3.getNotificationCenter().k(31, Long.valueOf(tL_messages_invitedUsers.updates.chats.get(0).id));
                    el.f(cq7Var3.currentAccount, tL_messages_invitedUsers.updates.chats.get(0), tL_messages_invitedUsers);
                    return;
                }
                cq7Var3.getNotificationCenter().k(32, new Object[0]);
                return;
            case 10:
                qs7 qs7Var = (qs7) obj2;
                qh7 qh7Var = (qh7) obj;
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(qh7Var.k.getObjectSize());
                    qh7Var.k.serializeToStream(nativeByteBuffer);
                    if (qh7Var.a == 2) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    if (qh7Var.f) {
                        i |= 2;
                    }
                    SQLitePreparedStatement executeFast2 = qs7Var.b.executeFast("REPLACE INTO unread_push_messages VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                    executeFast2.requery();
                    executeFast2.bindLong(1, qh7.E0(qh7Var.k));
                    executeFast2.bindInteger(2, qh7Var.i1());
                    executeFast2.bindLong(3, qh7Var.k.random_id);
                    executeFast2.bindInteger(4, qh7Var.k.date);
                    executeFast2.bindByteBuffer(5, nativeByteBuffer);
                    CharSequence charSequence = qh7Var.v;
                    if (charSequence == null) {
                        executeFast2.bindNull(6);
                    } else {
                        executeFast2.bindString(6, charSequence.toString());
                    }
                    String str10 = qh7Var.b;
                    if (str10 == null) {
                        executeFast2.bindNull(7);
                    } else {
                        executeFast2.bindString(7, str10);
                    }
                    String str11 = qh7Var.c;
                    if (str11 == null) {
                        executeFast2.bindNull(8);
                    } else {
                        executeFast2.bindString(8, str11);
                    }
                    executeFast2.bindInteger(9, i);
                    executeFast2.bindLong(10, qh7.i2(qs7Var.currentAccount, qh7Var.k, false, false));
                    executeFast2.bindInteger(11, (qh7Var.I ? 1 : 0) + (qh7Var.J ? 1 : 0));
                    executeFast2.step();
                    nativeByteBuffer.reuse();
                    executeFast2.dispose();
                    return;
                } catch (Exception e3) {
                    qs7Var.p(e3, true);
                    return;
                }
            case 11:
                zfb.v(((epa) obj2).currentAccount, false).e0((ArrayList) obj);
                return;
            case 12:
                gic gicVar = (gic) obj2;
                HashMap hashMap = (HashMap) obj;
                HashSet hashSet = new HashSet();
                for (ps7 ps7Var : hashMap.keySet()) {
                    int intValue = ((Integer) hashMap.get(ps7Var)).intValue();
                    TLRPC.TL_forumTopic g = gicVar.g(-ps7Var.a, ps7Var.b);
                    if (g != null) {
                        g.read_outbox_max_id = Math.max(g.read_outbox_max_id, intValue);
                        hashSet.add(Long.valueOf(-ps7Var.a));
                        TLRPC.Message message2 = g.topMessage;
                        if (message2 != null && g.read_outbox_max_id >= message2.id) {
                            message2.unread = false;
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    v28.f(gicVar.currentAccount).k(329, (Long) it.next(), Boolean.TRUE);
                }
                return;
            case 13:
                gic gicVar2 = (gic) obj2;
                List list2 = (List) obj;
                jv6 jv6Var = gicVar2.e;
                HashSet hashSet2 = new HashSet();
                jv6 jv6Var2 = null;
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    dic dicVar = (dic) list2.get(i11);
                    if (dicVar.i) {
                        if (jv6Var2 == null) {
                            jv6Var2 = new jv6();
                        }
                        ArrayList arrayList3 = (ArrayList) jv6Var2.f(dicVar.b);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            jv6Var2.k(dicVar.b, arrayList3);
                        }
                        TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                        if (fh2.o0(gicVar2.currentAccount, dicVar.b)) {
                            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                            tL_forumTopic.from_id = tL_peerUser;
                            tL_peerUser.user_id = dicVar.c;
                        } else {
                            tL_forumTopic.id = (int) dicVar.c;
                        }
                        arrayList3.add(tL_forumTopic);
                    } else {
                        TLRPC.TL_forumTopic g2 = gicVar2.g(-dicVar.b, dicVar.c);
                        if (g2 != null) {
                            if (dicVar.j) {
                                int i12 = dicVar.e;
                                if (i12 >= 0) {
                                    g2.unread_count = i12;
                                }
                                int i13 = dicVar.d;
                                if (i13 >= 0) {
                                    g2.unread_mentions_count = i13;
                                }
                            } else {
                                jv6Var.l(gic.q(g2.top_message, -dicVar.b));
                                g2.topMessage = dicVar.g;
                                g2.groupedMessages = dicVar.h;
                                int i14 = dicVar.f;
                                g2.top_message = i14;
                                g2.unread_count = dicVar.e;
                                g2.unread_mentions_count = dicVar.d;
                                jv6Var.k(gic.q(i14, -dicVar.b), g2);
                            }
                            int i15 = dicVar.a;
                            if (i15 > 0) {
                                g2.totalMessagesCount = i15;
                            }
                            hashSet2.add(Long.valueOf(-dicVar.b));
                        }
                        if (g2 != null && dicVar.k) {
                            g2.totalMessagesCount = 0;
                            gicVar2.l(dicVar.b, dicVar.c);
                        }
                    }
                }
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    gicVar2.z(((Long) it2.next()).longValue(), true);
                }
                if (jv6Var2 != null) {
                    for (int i16 = 0; i16 < jv6Var2.m(); i16++) {
                        gicVar2.w(-jv6Var2.j(i16), (ArrayList) jv6Var2.n(i16), null);
                    }
                    return;
                }
                return;
            case 14:
                gic gicVar3 = (gic) obj2;
                e eVar = (e) obj;
                gicVar3.getClass();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
                String M0 = uo6.M0(2131748617, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = uo6.a0(null, null, 2131748587, Integer.valueOf(cq7.w1(gicVar3.currentAccount).r4.E1.f()));
                alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                eVar.showDialog(efVar);
                return;
            case 15:
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) obj;
                vd vdVar = ((a1) obj2).q2;
                vdVar.b.remove(tL_aiComposeTone);
                vdVar.d();
                vdVar.c();
                TLMethod_aicompose_saveTone tLMethod_aicompose_saveTone = new TLMethod_aicompose_saveTone();
                tLMethod_aicompose_saveTone.tone = TL_aicompose.InputAiComposeTone.from(tL_aiComposeTone);
                tLMethod_aicompose_saveTone.unsave = true;
                ConnectionsManager.getInstance(vdVar.a).sendRequest(tLMethod_aicompose_saveTone, null);
                return;
            case 16:
                e0 e0Var = (e0) obj2;
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = (TL_aicompose.TL_aiComposeTone) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(ProfileActivity.m3(tL_aiComposeTone2.author_id));
                    e0Var.dismiss();
                    return;
                }
                return;
            case 17:
                ((View.OnClickListener) obj).onClick((o5) obj2);
                return;
            case 18:
                a aVar = (a) obj2;
                boolean canScrollVertically = ((tfa) obj).canScrollVertically(-1);
                boolean z2 = !canScrollVertically;
                if (aVar.I1 != z2) {
                    ValueAnimator valueAnimator = aVar.K1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    float f3 = aVar.J1;
                    aVar.I1 = z2;
                    if (!canScrollVertically) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f);
                    aVar.K1 = ofFloat;
                    ofFloat.addUpdateListener(new r5(aVar, (byte) 4));
                    aVar.K1.addListener(new t5(aVar, z2, (byte) 1));
                    aVar.K1.setDuration(320L);
                    aVar.K1.setInterpolator(k93.h);
                    aVar.K1.start();
                    return;
                }
                return;
            case 19:
                a aVar2 = (a) obj2;
                boolean canScrollVertically2 = ((RecyclerView) obj).canScrollVertically(-1);
                boolean z3 = !canScrollVertically2;
                if (aVar2.I1 != z3) {
                    ValueAnimator valueAnimator2 = aVar2.K1;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    float f4 = aVar2.J1;
                    aVar2.I1 = z3;
                    if (!canScrollVertically2) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f);
                    aVar2.K1 = ofFloat2;
                    ofFloat2.addUpdateListener(new r5(aVar2, (byte) 3));
                    aVar2.K1.addListener(new t5(aVar2, z3, (byte) 0));
                    aVar2.K1.setDuration(320L);
                    aVar2.K1.setInterpolator(k93.h);
                    aVar2.K1.start();
                    return;
                }
                return;
            case 20:
                ActionBarLayout actionBarLayout = (ActionBarLayout) obj2;
                Drawable drawable = ActionBarLayout.z1;
                actionBarLayout.d0((e) obj, false);
                actionBarLayout.setVisibility(8);
                View view = actionBarLayout.L0;
                if (view != null) {
                    view.setVisibility(8);
                    return;
                }
                return;
            case 21:
                e eVar2 = (e) obj2;
                e eVar3 = (e) obj;
                Drawable drawable2 = ActionBarLayout.z1;
                if (eVar2 != null) {
                    eVar2.onTransitionAnimationEnd(false, false);
                }
                eVar3.onTransitionAnimationEnd(true, false);
                eVar3.onBecomeFullyVisible();
                return;
            case 22:
                fc fcVar = (fc) obj2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                if (userFull != null) {
                    fcVar.c0 = false;
                    TL_payments.starRefProgram starrefprogram = userFull.starref_program;
                    fcVar.e0 = starrefprogram;
                    if (starrefprogram == null) {
                        fcVar.c0 = true;
                        fcVar.e0 = fcVar.M0();
                        fcVar.d0 = null;
                    } else {
                        TL_payments.starRefProgram starrefprogram2 = new TL_payments.starRefProgram();
                        fcVar.d0 = starrefprogram2;
                        TL_payments.starRefProgram starrefprogram3 = fcVar.e0;
                        starrefprogram2.commission_permille = starrefprogram3.commission_permille;
                        starrefprogram2.duration_months = starrefprogram3.duration_months;
                    }
                }
                fcVar.S0(true);
                return;
            case 23:
                k31.u(((nc) obj2).getContext(), (String) obj);
                return;
            case 24:
                ((View) obj2).postOnAnimation((cf) obj);
                return;
            case 25:
                s69 s69Var = (s69) obj;
                if (((boolean[]) obj2)[0]) {
                    s69Var.run();
                    return;
                }
                return;
            case 26:
                ((iu) obj2).j0((TLRPC.TL_messages_archivedStickers) obj);
                return;
            case 27:
                o oVar = (o) obj2;
                uv uvVar = (uv) obj;
                sy syVar = oVar.O;
                if (syVar != null) {
                    syVar.a(true);
                }
                if (oVar.R0 == uvVar) {
                    oVar.R0 = null;
                    return;
                }
                return;
            case 28:
                ((o) obj2).W0.d();
                ((AnimatorSet) obj).start();
                return;
            default:
                ((fx) obj2).b((SpannableString) obj);
                return;
        }
    }
}
