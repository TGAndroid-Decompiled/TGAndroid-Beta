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
public final class ch2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public ch2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        jt3 jt3Var;
        Object[] objArr;
        int i;
        byte b = this.a;
        float f = 0.0f;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                rv7 f2 = rv7.f(((hh2) obj2).currentAccount);
                Boolean bool = Boolean.FALSE;
                f2.k(33, (TLRPC.ChatFull) obj, 0, bool, bool);
                return;
            case 1:
                by2 by2Var = (by2) obj2;
                by2Var.E = false;
                SharedPreferences.Editor edit = lj7.s1(by2Var.currentAccount).a4.edit();
                String str = ((TLRPC.TL_help_inviteText) obj).message;
                by2Var.y = str;
                edit.putString("invitelink", str);
                edit.putInt("invitelinktime", (int) (System.currentTimeMillis() / 1000));
                edit.commit();
                return;
            case 2:
                kt3 kt3Var = (kt3) obj2;
                TLObject tLObject = (TLObject) obj;
                jt3 jt3Var2 = kt3Var.P;
                jt3 jt3Var3 = kt3Var.O;
                jt3 jt3Var4 = kt3Var.N;
                jt3 jt3Var5 = kt3Var.M;
                jt3 jt3Var6 = kt3Var.L;
                jt3 jt3Var7 = kt3Var.K;
                kt3Var.F = false;
                kt3Var.getUserConfig().b0 = System.currentTimeMillis();
                kt3Var.getUserConfig().u(false);
                if (tLObject != null) {
                    TL_account.autoDownloadSettings autodownloadsettings = (TL_account.autoDownloadSettings) tLObject;
                    jt3Var7.d(autodownloadsettings.low);
                    jt3Var7.e = false;
                    jt3Var6.d(autodownloadsettings.medium);
                    jt3Var5.d(autodownloadsettings.high);
                    for (int i2 = 0; i2 < 3; i2++) {
                        if (i2 == 0) {
                            jt3Var = jt3Var4;
                        } else if (i2 == 1) {
                            jt3Var = jt3Var3;
                        } else {
                            jt3Var = jt3Var2;
                        }
                        if (jt3Var.a(jt3Var7)) {
                            jt3Var.d(autodownloadsettings.low);
                            jt3Var.e = false;
                        } else if (jt3Var.a(jt3Var6)) {
                            jt3Var.d(autodownloadsettings.medium);
                        } else if (jt3Var.a(jt3Var5)) {
                            jt3Var.d(autodownloadsettings.high);
                        }
                    }
                    SharedPreferences.Editor edit2 = lj7.s1(kt3Var.currentAccount).a4.edit();
                    edit2.putString("mobilePreset", jt3Var4.toString());
                    edit2.putString("wifiPreset", jt3Var3.toString());
                    edit2.putString("roamingPreset", jt3Var2.toString());
                    edit2.putString("preset0", jt3Var7.toString());
                    edit2.putString("preset1", jt3Var6.toString());
                    edit2.putString("preset2", jt3Var5.toString());
                    edit2.commit();
                    jt3Var7.toString();
                    jt3Var6.toString();
                    jt3Var5.toString();
                    kt3Var.g();
                    return;
                }
                return;
            case 3:
                kt3 kt3Var2 = (kt3) obj2;
                ArrayList arrayList = (ArrayList) obj;
                try {
                    SQLitePreparedStatement executeFast = kt3Var2.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE hash = ? AND id = ?");
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        executeFast.requery();
                        executeFast.bindInteger(1, ((ab7) arrayList.get(i3)).F0().dc_id);
                        executeFast.bindLong(2, ((ab7) arrayList.get(i3)).F0().id);
                        executeFast.step();
                        try {
                            wf4.H(kt3Var2.currentAccount);
                            wf4.O(((ab7) arrayList.get(i3)).k, false, true).delete();
                        } catch (Exception e) {
                            bg4.g(e, true);
                        }
                    }
                    executeFast.dispose();
                    return;
                } catch (Exception e2) {
                    bg4.g(e2, true);
                    return;
                }
            case 4:
                lj7.s1(((e05) obj2).currentAccount).Z3(((TLRPC.TL_payments_paymentResult) obj).updates, false);
                return;
            case 5:
                lj7 lj7Var = (lj7) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                qga sendMessagesHelper = lj7Var.getSendMessagesHelper();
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
                            c.D(lj7Var.currentAccount).g.o(message.id, tL_messageActionWalletTonConnectRequest.session_id);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 6:
                hi6 D0 = hi6.D0();
                TLRPC.TL_langPackDifference tL_langPackDifference = ((TL_update.TL_updateLangPack) obj).difference;
                int i4 = ((lj7) obj2).currentAccount;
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
                hi6.D0().Z0(((lj7) obj2).currentAccount, ((TL_update.TL_updateLangPackTooLong) obj).lang_code, false, null);
                return;
            case 8:
                lj7 lj7Var2 = (lj7) obj2;
                TLRPC.TL_config tL_config = (TLRPC.TL_config) obj;
                lj7Var2.getDownloadController().s(false);
                lj7Var2.a3(true);
                lj7Var2.K(true);
                lj7Var2.F3 = true;
                lj7Var2.S2 = tL_config.megagroup_size_max;
                lj7Var2.Q2 = tL_config.chat_size_max;
                lj7Var2.T2 = tL_config.edit_time_limit;
                lj7Var2.U2 = tL_config.rating_e_decay;
                lj7Var2.Y2 = tL_config.stickers_recent_limit;
                lj7Var2.V2 = tL_config.revoke_time_limit;
                lj7Var2.W2 = tL_config.revoke_pm_time_limit;
                lj7Var2.X2 = tL_config.revoke_pm_inbox;
                lj7Var2.G3 = tL_config.fpnv_allowed;
                String str3 = tL_config.me_url_prefix;
                lj7Var2.P2 = str3;
                boolean z = tL_config.force_try_ipv6;
                if (str3.endsWith("/")) {
                    lj7Var2.P2 = zu2.l(1, 0, lj7Var2.P2);
                }
                boolean startsWith = lj7Var2.P2.startsWith("https://");
                String str4 = lj7Var2.P2;
                if (startsWith) {
                    lj7Var2.P2 = str4.substring(8);
                } else if (str4.startsWith("http://")) {
                    lj7Var2.P2 = lj7Var2.P2.substring(7);
                }
                lj7Var2.b3 = tL_config.call_receive_timeout_ms;
                lj7Var2.c3 = tL_config.call_ring_timeout_ms;
                lj7Var2.d3 = tL_config.call_connect_timeout_ms;
                lj7Var2.e3 = tL_config.call_packet_timeout_ms;
                lj7Var2.l3 = tL_config.message_length_max;
                lj7Var2.m3 = tL_config.caption_length_max;
                lj7Var2.o3 = tL_config.preload_featured_stickers;
                String str5 = tL_config.gif_search_username;
                if (str5 != null) {
                    lj7Var2.r3 = str5;
                }
                if (lj7Var2.s3 != null) {
                    lj7Var2.s3 = tL_config.img_search_username;
                }
                lj7Var2.n3 = tL_config.blocked_mode;
                lj7Var2.t3 = tL_config.dc_txt_domain_name;
                lj7Var2.u3 = tL_config.webfile_dc_id;
                String str6 = tL_config.suggested_lang_code;
                if (str6 != null) {
                    String str7 = lj7Var2.v3;
                    if (str7 != null && str7.equals(str6)) {
                        objArr = null;
                    } else {
                        objArr = 1;
                    }
                    lj7Var2.v3 = tL_config.suggested_lang_code;
                    if (objArr != null) {
                        hi6.D0().V0(lj7Var2.currentAccount, true);
                    }
                }
                cyb.k1(lj7Var2.currentAccount, false);
                cyb.C(false);
                if (tL_config.static_maps_provider == null) {
                    tL_config.static_maps_provider = "telegram";
                }
                lj7Var2.k3 = null;
                lj7Var2.h3 = 2;
                lj7Var2.i3 = 0;
                ps9.r(tL_config.static_maps_provider, new StringBuilder("map providers = "));
                String[] split = tL_config.static_maps_provider.split(",");
                for (int i5 = 0; i5 < split.length; i5++) {
                    String[] split2 = split[i5].split("\\+");
                    if (split2.length > 0) {
                        String[] split3 = split2[0].split(":");
                        if (split3.length > 0) {
                            if ("yandex".equals(split3[0])) {
                                if (i5 == 0) {
                                    if (split2.length > 1) {
                                        lj7Var2.h3 = 3;
                                    } else {
                                        lj7Var2.h3 = 1;
                                    }
                                }
                                lj7Var2.i3 |= 4;
                            } else if ("google".equals(split3[0])) {
                                if (i5 == 0 && split2.length > 1) {
                                    lj7Var2.h3 = 4;
                                }
                                lj7Var2.i3 |= 1;
                            } else if ("telegram".equals(split3[0])) {
                                if (i5 == 0) {
                                    lj7Var2.h3 = 2;
                                }
                                lj7Var2.i3 |= 2;
                            }
                            if (split3.length > 1) {
                                lj7Var2.k3 = split3[1];
                            }
                        }
                    }
                }
                SharedPreferences.Editor edit3 = lj7Var2.a4.edit();
                edit3.putBoolean("remoteConfigLoaded", lj7Var2.F3);
                edit3.putInt("maxGroupCount", lj7Var2.Q2);
                edit3.putInt("maxMegagroupCount", lj7Var2.S2);
                edit3.putInt("maxEditTime", lj7Var2.T2);
                edit3.putInt("ratingDecay", lj7Var2.U2);
                edit3.putInt("maxRecentGifsCount", lj7Var2.a3);
                edit3.putInt("maxRecentStickersCount", lj7Var2.Y2);
                edit3.putInt("maxFaveStickersCount", lj7Var2.Z2);
                edit3.putInt("callReceiveTimeout", lj7Var2.b3);
                edit3.putInt("callRingTimeout", lj7Var2.c3);
                edit3.putInt("callConnectTimeout", lj7Var2.d3);
                edit3.putInt("callPacketTimeout", lj7Var2.e3);
                edit3.putString("linkPrefix", lj7Var2.P2);
                edit3.putInt("maxFolderPinnedDialogsCountDefault", lj7Var2.f3);
                edit3.putInt("maxFolderPinnedDialogsCountPremium", lj7Var2.g3);
                edit3.putInt("maxMessageLength", lj7Var2.l3);
                edit3.putInt("maxCaptionLength", lj7Var2.m3);
                edit3.putBoolean("preloadFeaturedStickers", lj7Var2.o3);
                edit3.putInt("revokeTimeLimit", lj7Var2.V2);
                edit3.putInt("revokeTimePmLimit", lj7Var2.W2);
                edit3.putInt("mapProvider", lj7Var2.h3);
                String str8 = lj7Var2.k3;
                if (str8 != null) {
                    edit3.putString("pk", str8);
                } else {
                    edit3.remove("pk");
                }
                edit3.putBoolean("canRevokePmInbox", lj7Var2.X2);
                edit3.putBoolean("fpnvAllowed", lj7Var2.G3);
                edit3.putBoolean("blockedCountry", lj7Var2.n3);
                edit3.putString("gifSearchBot", lj7Var2.r3);
                edit3.putString("imageSearchBot", lj7Var2.s3);
                edit3.putString("dcDomainName2", lj7Var2.t3);
                edit3.putInt("webFileDatacenterId", lj7Var2.u3);
                edit3.putString("suggestedLangCode", lj7Var2.v3);
                edit3.putBoolean("forceTryIpV6", z);
                String str9 = tL_config.autologin_token;
                lj7Var2.C3 = str9;
                edit3.putString("autologinToken", str9);
                edit3.commit();
                lj7Var2.getConnectionsManager().setForceTryIpV6(z);
                hi6 D02 = hi6.D0();
                int i6 = lj7Var2.currentAccount;
                int i7 = tL_config.lang_pack_version;
                int i8 = tL_config.base_lang_pack_version;
                ei6 ei6Var = D02.B;
                if (ei6Var != null && (ei6Var.i() || D02.B.j())) {
                    if (D02.B.g()) {
                        int i9 = D02.B.i;
                        if (i9 < i8) {
                            bg4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is out of date, applying (local is " + i9 + ", remote is " + i8 + ")");
                            D02.P = true;
                            ei6 ei6Var2 = D02.B;
                            D02.f(ei6Var2, ei6Var2.e, false, i6, new wh6(D02, i6, (byte) 0));
                        } else {
                            bg4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is up to date (local is " + i9 + ", remote is " + i8 + ")");
                        }
                    }
                    int i10 = D02.B.h;
                    if (i10 < i7) {
                        bg4.b("LocaleController checkUpdateForCurrentRemoteLocale version is out of date, applying (local is " + i10 + ", remote is " + i7 + ")");
                        D02.P = true;
                        ei6 ei6Var3 = D02.B;
                        D02.f(ei6Var3, ei6Var3.c, false, i6, new wh6(D02, i6, (byte) 1));
                    } else {
                        bg4.b("LocaleController checkUpdateForCurrentRemoteLocale version is up to date (local is " + i10 + ", remote is " + i7 + ")");
                    }
                }
                lj7Var2.getNotificationCenter().k(181, new Object[0]);
                return;
            case 9:
                lj7 lj7Var3 = (lj7) obj2;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) obj;
                lj7Var3.k4(tL_messages_invitedUsers.updates.users, false);
                lj7Var3.d4(tL_messages_invitedUsers.updates.chats, false);
                ArrayList<TLRPC.Chat> arrayList2 = tL_messages_invitedUsers.updates.chats;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    lj7Var3.getNotificationCenter().k(31, Long.valueOf(tL_messages_invitedUsers.updates.chats.get(0).id));
                    dk.f(lj7Var3.currentAccount, tL_messages_invitedUsers.updates.chats.get(0), tL_messages_invitedUsers);
                    return;
                }
                lj7Var3.getNotificationCenter().k(32, new Object[0]);
                return;
            case 10:
                zl7 zl7Var = (zl7) obj2;
                ab7 ab7Var = (ab7) obj;
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(ab7Var.k.getObjectSize());
                    ab7Var.k.serializeToStream(nativeByteBuffer);
                    if (ab7Var.a == 2) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    if (ab7Var.f) {
                        i |= 2;
                    }
                    SQLitePreparedStatement executeFast2 = zl7Var.b.executeFast("REPLACE INTO unread_push_messages VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                    executeFast2.requery();
                    executeFast2.bindLong(1, ab7.B0(ab7Var.k));
                    executeFast2.bindInteger(2, ab7Var.f1());
                    executeFast2.bindLong(3, ab7Var.k.random_id);
                    executeFast2.bindInteger(4, ab7Var.k.date);
                    executeFast2.bindByteBuffer(5, nativeByteBuffer);
                    CharSequence charSequence = ab7Var.v;
                    if (charSequence == null) {
                        executeFast2.bindNull(6);
                    } else {
                        executeFast2.bindString(6, charSequence.toString());
                    }
                    String str10 = ab7Var.b;
                    if (str10 == null) {
                        executeFast2.bindNull(7);
                    } else {
                        executeFast2.bindString(7, str10);
                    }
                    String str11 = ab7Var.c;
                    if (str11 == null) {
                        executeFast2.bindNull(8);
                    } else {
                        executeFast2.bindString(8, str11);
                    }
                    executeFast2.bindInteger(9, i);
                    executeFast2.bindLong(10, ab7.c2(zl7Var.currentAccount, ab7Var.k, false, false));
                    executeFast2.bindInteger(11, (ab7Var.I ? 1 : 0) + (ab7Var.J ? 1 : 0));
                    executeFast2.step();
                    nativeByteBuffer.reuse();
                    executeFast2.dispose();
                    return;
                } catch (Exception e3) {
                    zl7Var.p(e3, true);
                    return;
                }
            case 11:
                d7b.v(((qga) obj2).currentAccount, false).e0((ArrayList) obj);
                return;
            case 12:
                z8c z8cVar = (z8c) obj2;
                HashMap hashMap = (HashMap) obj;
                HashSet hashSet = new HashSet();
                for (yl7 yl7Var : hashMap.keySet()) {
                    int intValue = ((Integer) hashMap.get(yl7Var)).intValue();
                    TLRPC.TL_forumTopic f3 = z8cVar.f(-yl7Var.a, yl7Var.b);
                    if (f3 != null) {
                        f3.read_outbox_max_id = Math.max(f3.read_outbox_max_id, intValue);
                        hashSet.add(Long.valueOf(-yl7Var.a));
                        TLRPC.Message message2 = f3.topMessage;
                        if (message2 != null && f3.read_outbox_max_id >= message2.id) {
                            message2.unread = false;
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    rv7.f(z8cVar.currentAccount).k(325, (Long) it.next(), Boolean.TRUE);
                }
                return;
            case 13:
                z8c z8cVar2 = (z8c) obj2;
                List list2 = (List) obj;
                to6 to6Var = z8cVar2.e;
                HashSet hashSet2 = new HashSet();
                to6 to6Var2 = null;
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    w8c w8cVar = (w8c) list2.get(i11);
                    if (w8cVar.i) {
                        if (to6Var2 == null) {
                            to6Var2 = new to6();
                        }
                        ArrayList arrayList3 = (ArrayList) to6Var2.f(w8cVar.b);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            to6Var2.k(w8cVar.b, arrayList3);
                        }
                        TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                        if (bf2.o0(z8cVar2.currentAccount, w8cVar.b)) {
                            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                            tL_forumTopic.from_id = tL_peerUser;
                            tL_peerUser.user_id = w8cVar.c;
                        } else {
                            tL_forumTopic.id = (int) w8cVar.c;
                        }
                        arrayList3.add(tL_forumTopic);
                    } else {
                        TLRPC.TL_forumTopic f4 = z8cVar2.f(-w8cVar.b, w8cVar.c);
                        if (f4 != null) {
                            if (w8cVar.j) {
                                int i12 = w8cVar.e;
                                if (i12 >= 0) {
                                    f4.unread_count = i12;
                                }
                                int i13 = w8cVar.d;
                                if (i13 >= 0) {
                                    f4.unread_mentions_count = i13;
                                }
                            } else {
                                to6Var.l(z8c.p(f4.top_message, -w8cVar.b));
                                f4.topMessage = w8cVar.g;
                                f4.groupedMessages = w8cVar.h;
                                int i14 = w8cVar.f;
                                f4.top_message = i14;
                                f4.unread_count = w8cVar.e;
                                f4.unread_mentions_count = w8cVar.d;
                                to6Var.k(z8c.p(i14, -w8cVar.b), f4);
                            }
                            int i15 = w8cVar.a;
                            if (i15 > 0) {
                                f4.totalMessagesCount = i15;
                            }
                            hashSet2.add(Long.valueOf(-w8cVar.b));
                        }
                        if (f4 != null && w8cVar.k) {
                            f4.totalMessagesCount = 0;
                            z8cVar2.k(w8cVar.b, w8cVar.c);
                        }
                    }
                }
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    z8cVar2.y(((Long) it2.next()).longValue(), true);
                }
                if (to6Var2 != null) {
                    for (int i16 = 0; i16 < to6Var2.m(); i16++) {
                        z8cVar2.v(-to6Var2.j(i16), (ArrayList) to6Var2.n(i16), null);
                    }
                    return;
                }
                return;
            case 14:
                z8c z8cVar3 = (z8c) obj2;
                e eVar = (e) obj;
                z8cVar3.getClass();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
                String M0 = hi6.M0(2131748696, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = hi6.a0(null, null, 2131748666, Integer.valueOf(lj7.s1(z8cVar3.currentAccount).n4.y1.f()));
                alertDialog$Builder.j(hi6.M0(2131747473, null), null);
                eVar.showDialog(deVar);
                return;
            case 15:
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) obj;
                uc ucVar = ((b1) obj2).n2;
                ucVar.b.remove(tL_aiComposeTone);
                ucVar.d();
                ucVar.c();
                TL_aicompose.saveTone savetone = new TL_aicompose.saveTone();
                savetone.tone = TL_aicompose.InputAiComposeTone.from(tL_aiComposeTone);
                savetone.unsave = true;
                ConnectionsManager.getInstance(ucVar.a).sendRequest(savetone, null);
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
                boolean canScrollVertically = ((j7a) obj).canScrollVertically(-1);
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
                    aVar.H1.setInterpolator(f73.h);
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
                    aVar2.H1.setInterpolator(f73.h);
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
                fc fcVar = (fc) obj2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                if (userFull != null) {
                    fcVar.Z = false;
                    TL_payments.starRefProgram starrefprogram = userFull.starref_program;
                    fcVar.b0 = starrefprogram;
                    if (starrefprogram == null) {
                        fcVar.Z = true;
                        fcVar.b0 = fcVar.F0();
                        fcVar.a0 = null;
                    } else {
                        TL_payments.starRefProgram starrefprogram2 = new TL_payments.starRefProgram();
                        fcVar.a0 = starrefprogram2;
                        TL_payments.starRefProgram starrefprogram3 = fcVar.b0;
                        starrefprogram2.commission_permille = starrefprogram3.commission_permille;
                        starrefprogram2.duration_months = starrefprogram3.duration_months;
                    }
                }
                fcVar.L0(true);
                return;
            case 23:
                ((View) obj2).postOnAnimation((be) obj);
                return;
            case 24:
                gl8 gl8Var = (gl8) obj;
                if (((boolean[]) obj2)[0]) {
                    gl8Var.run();
                    return;
                }
                return;
            case 25:
                ((gt) obj2).d0((TLRPC.TL_messages_archivedStickers) obj);
                return;
            case 26:
                o oVar = (o) obj2;
                su suVar = (su) obj;
                px pxVar = oVar.L;
                if (pxVar != null) {
                    pxVar.a(true);
                }
                if (oVar.O0 == suVar) {
                    oVar.O0 = null;
                    return;
                }
                return;
            case 27:
                ((o) obj2).T0.d();
                ((AnimatorSet) obj).start();
                return;
            case 28:
                ((dw) obj2).b((SpannableString) obj);
                return;
            default:
                q10.a = (AudioManager) ((Context) obj2).getSystemService("audio");
                ((eu2) obj).e();
                return;
        }
    }
}
