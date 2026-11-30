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
public final class ef2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public ef2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        uq3 uq3Var;
        Object[] objArr;
        int i;
        Exception runtimeException;
        byte b = this.a;
        float f = 0.0f;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ep7 f2 = ep7.f(((jf2) obj2).currentAccount);
                Boolean bool = Boolean.FALSE;
                f2.k(31, (TLRPC.ChatFull) obj, 0, bool, bool);
                return;
            case 1:
                uv2 uv2Var = (uv2) obj2;
                uv2Var.E = false;
                SharedPreferences.Editor edit = ce7.s1(uv2Var.currentAccount).Y3.edit();
                String str = ((TLRPC.TL_help_inviteText) obj).message;
                uv2Var.y = str;
                edit.putString("invitelink", str);
                edit.putInt("invitelinktime", (int) (System.currentTimeMillis() / 1000));
                edit.commit();
                return;
            case 2:
                vq3 vq3Var = (vq3) obj2;
                TLObject tLObject = (TLObject) obj;
                uq3 uq3Var2 = vq3Var.P;
                uq3 uq3Var3 = vq3Var.O;
                uq3 uq3Var4 = vq3Var.N;
                uq3 uq3Var5 = vq3Var.M;
                uq3 uq3Var6 = vq3Var.L;
                uq3 uq3Var7 = vq3Var.K;
                vq3Var.F = false;
                vq3Var.getUserConfig().b0 = System.currentTimeMillis();
                vq3Var.getUserConfig().u(false);
                if (tLObject != null) {
                    TL_account.autoDownloadSettings autodownloadsettings = (TL_account.autoDownloadSettings) tLObject;
                    uq3Var7.d(autodownloadsettings.low);
                    uq3Var7.e = false;
                    uq3Var6.d(autodownloadsettings.medium);
                    uq3Var5.d(autodownloadsettings.high);
                    for (int i2 = 0; i2 < 3; i2++) {
                        if (i2 == 0) {
                            uq3Var = uq3Var4;
                        } else if (i2 == 1) {
                            uq3Var = uq3Var3;
                        } else {
                            uq3Var = uq3Var2;
                        }
                        if (uq3Var.a(uq3Var7)) {
                            uq3Var.d(autodownloadsettings.low);
                            uq3Var.e = false;
                        } else if (uq3Var.a(uq3Var6)) {
                            uq3Var.d(autodownloadsettings.medium);
                        } else if (uq3Var.a(uq3Var5)) {
                            uq3Var.d(autodownloadsettings.high);
                        }
                    }
                    SharedPreferences.Editor edit2 = ce7.s1(vq3Var.currentAccount).Y3.edit();
                    edit2.putString("mobilePreset", uq3Var4.toString());
                    edit2.putString("wifiPreset", uq3Var3.toString());
                    edit2.putString("roamingPreset", uq3Var2.toString());
                    edit2.putString("preset0", uq3Var7.toString());
                    edit2.putString("preset1", uq3Var6.toString());
                    edit2.putString("preset2", uq3Var5.toString());
                    edit2.commit();
                    uq3Var7.toString();
                    uq3Var6.toString();
                    uq3Var5.toString();
                    vq3Var.g();
                    return;
                }
                return;
            case 3:
                vq3 vq3Var2 = (vq3) obj2;
                ArrayList arrayList = (ArrayList) obj;
                try {
                    SQLitePreparedStatement executeFast = vq3Var2.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE hash = ? AND id = ?");
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        executeFast.requery();
                        executeFast.bindInteger(1, ((y57) arrayList.get(i3)).F0().dc_id);
                        executeFast.bindLong(2, ((y57) arrayList.get(i3)).F0().id);
                        executeFast.step();
                        try {
                            tc4.H(vq3Var2.currentAccount);
                            tc4.N(((y57) arrayList.get(i3)).k, false, true).delete();
                        } catch (Exception e) {
                            yc4.g(e, true);
                        }
                    }
                    executeFast.dispose();
                    return;
                } catch (Exception e2) {
                    yc4.g(e2, true);
                    return;
                }
            case 4:
                ce7.s1(((lw4) obj2).currentAccount).Y3(((TLRPC.TL_payments_paymentResult) obj).updates, false);
                return;
            case 5:
                ce7 ce7Var = (ce7) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                eaa sendMessagesHelper = ce7Var.getSendMessagesHelper();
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
                            c.C(ce7Var.currentAccount).g.o(message.id, tL_messageActionWalletTonConnectRequest.session_id);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 6:
                sc6 D0 = sc6.D0();
                TLRPC.TL_langPackDifference tL_langPackDifference = ((TL_update.TL_updateLangPack) obj).difference;
                int i4 = ((ce7) obj2).currentAccount;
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
                sc6.D0().Z0(((ce7) obj2).currentAccount, ((TL_update.TL_updateLangPackTooLong) obj).lang_code, false, null);
                return;
            case 8:
                ce7 ce7Var2 = (ce7) obj2;
                TLRPC.TL_config tL_config = (TLRPC.TL_config) obj;
                ce7Var2.getDownloadController().s(false);
                ce7Var2.a3(true);
                ce7Var2.K(true);
                ce7Var2.D3 = true;
                ce7Var2.Q2 = tL_config.megagroup_size_max;
                ce7Var2.O2 = tL_config.chat_size_max;
                ce7Var2.R2 = tL_config.edit_time_limit;
                ce7Var2.S2 = tL_config.rating_e_decay;
                ce7Var2.W2 = tL_config.stickers_recent_limit;
                ce7Var2.T2 = tL_config.revoke_time_limit;
                ce7Var2.U2 = tL_config.revoke_pm_time_limit;
                ce7Var2.V2 = tL_config.revoke_pm_inbox;
                ce7Var2.E3 = tL_config.fpnv_allowed;
                String str3 = tL_config.me_url_prefix;
                ce7Var2.N2 = str3;
                boolean z = tL_config.force_try_ipv6;
                if (str3.endsWith("/")) {
                    ce7Var2.N2 = ks2.n(1, 0, ce7Var2.N2);
                }
                boolean startsWith = ce7Var2.N2.startsWith("https://");
                String str4 = ce7Var2.N2;
                if (startsWith) {
                    ce7Var2.N2 = str4.substring(8);
                } else if (str4.startsWith("http://")) {
                    ce7Var2.N2 = ce7Var2.N2.substring(7);
                }
                ce7Var2.Z2 = tL_config.call_receive_timeout_ms;
                ce7Var2.a3 = tL_config.call_ring_timeout_ms;
                ce7Var2.b3 = tL_config.call_connect_timeout_ms;
                ce7Var2.c3 = tL_config.call_packet_timeout_ms;
                ce7Var2.j3 = tL_config.message_length_max;
                ce7Var2.k3 = tL_config.caption_length_max;
                ce7Var2.m3 = tL_config.preload_featured_stickers;
                String str5 = tL_config.gif_search_username;
                if (str5 != null) {
                    ce7Var2.p3 = str5;
                }
                if (ce7Var2.q3 != null) {
                    ce7Var2.q3 = tL_config.img_search_username;
                }
                ce7Var2.l3 = tL_config.blocked_mode;
                ce7Var2.r3 = tL_config.dc_txt_domain_name;
                ce7Var2.s3 = tL_config.webfile_dc_id;
                String str6 = tL_config.suggested_lang_code;
                if (str6 != null) {
                    String str7 = ce7Var2.t3;
                    if (str7 != null && str7.equals(str6)) {
                        objArr = null;
                    } else {
                        objArr = 1;
                    }
                    ce7Var2.t3 = tL_config.suggested_lang_code;
                    if (objArr != null) {
                        sc6.D0().V0(ce7Var2.currentAccount, true);
                    }
                }
                pqb.k1(ce7Var2.currentAccount, false);
                pqb.F(false);
                if (tL_config.static_maps_provider == null) {
                    tL_config.static_maps_provider = "telegram";
                }
                ce7Var2.i3 = null;
                ce7Var2.f3 = 2;
                ce7Var2.g3 = 0;
                ck9.s(tL_config.static_maps_provider, new StringBuilder("map providers = "));
                String[] split = tL_config.static_maps_provider.split(",");
                for (int i5 = 0; i5 < split.length; i5++) {
                    String[] split2 = split[i5].split("\\+");
                    if (split2.length > 0) {
                        String[] split3 = split2[0].split(":");
                        if (split3.length > 0) {
                            if ("yandex".equals(split3[0])) {
                                if (i5 == 0) {
                                    if (split2.length > 1) {
                                        ce7Var2.f3 = 3;
                                    } else {
                                        ce7Var2.f3 = 1;
                                    }
                                }
                                ce7Var2.g3 |= 4;
                            } else if ("google".equals(split3[0])) {
                                if (i5 == 0 && split2.length > 1) {
                                    ce7Var2.f3 = 4;
                                }
                                ce7Var2.g3 |= 1;
                            } else if ("telegram".equals(split3[0])) {
                                if (i5 == 0) {
                                    ce7Var2.f3 = 2;
                                }
                                ce7Var2.g3 |= 2;
                            }
                            if (split3.length > 1) {
                                ce7Var2.i3 = split3[1];
                            }
                        }
                    }
                }
                SharedPreferences.Editor edit3 = ce7Var2.Y3.edit();
                edit3.putBoolean("remoteConfigLoaded", ce7Var2.D3);
                edit3.putInt("maxGroupCount", ce7Var2.O2);
                edit3.putInt("maxMegagroupCount", ce7Var2.Q2);
                edit3.putInt("maxEditTime", ce7Var2.R2);
                edit3.putInt("ratingDecay", ce7Var2.S2);
                edit3.putInt("maxRecentGifsCount", ce7Var2.Y2);
                edit3.putInt("maxRecentStickersCount", ce7Var2.W2);
                edit3.putInt("maxFaveStickersCount", ce7Var2.X2);
                edit3.putInt("callReceiveTimeout", ce7Var2.Z2);
                edit3.putInt("callRingTimeout", ce7Var2.a3);
                edit3.putInt("callConnectTimeout", ce7Var2.b3);
                edit3.putInt("callPacketTimeout", ce7Var2.c3);
                edit3.putString("linkPrefix", ce7Var2.N2);
                edit3.putInt("maxFolderPinnedDialogsCountDefault", ce7Var2.d3);
                edit3.putInt("maxFolderPinnedDialogsCountPremium", ce7Var2.e3);
                edit3.putInt("maxMessageLength", ce7Var2.j3);
                edit3.putInt("maxCaptionLength", ce7Var2.k3);
                edit3.putBoolean("preloadFeaturedStickers", ce7Var2.m3);
                edit3.putInt("revokeTimeLimit", ce7Var2.T2);
                edit3.putInt("revokeTimePmLimit", ce7Var2.U2);
                edit3.putInt("mapProvider", ce7Var2.f3);
                String str8 = ce7Var2.i3;
                if (str8 != null) {
                    edit3.putString("pk", str8);
                } else {
                    edit3.remove("pk");
                }
                edit3.putBoolean("canRevokePmInbox", ce7Var2.V2);
                edit3.putBoolean("fpnvAllowed", ce7Var2.E3);
                edit3.putBoolean("blockedCountry", ce7Var2.l3);
                edit3.putString("gifSearchBot", ce7Var2.p3);
                edit3.putString("imageSearchBot", ce7Var2.q3);
                edit3.putString("dcDomainName2", ce7Var2.r3);
                edit3.putInt("webFileDatacenterId", ce7Var2.s3);
                edit3.putString("suggestedLangCode", ce7Var2.t3);
                edit3.putBoolean("forceTryIpV6", z);
                String str9 = tL_config.autologin_token;
                ce7Var2.A3 = str9;
                edit3.putString("autologinToken", str9);
                edit3.commit();
                ce7Var2.getConnectionsManager().setForceTryIpV6(z);
                sc6 D02 = sc6.D0();
                int i6 = ce7Var2.currentAccount;
                int i7 = tL_config.lang_pack_version;
                int i8 = tL_config.base_lang_pack_version;
                qc6 qc6Var = D02.B;
                if (qc6Var != null && (qc6Var.i() || D02.B.j())) {
                    if (D02.B.g()) {
                        int i9 = D02.B.i;
                        if (i9 < i8) {
                            yc4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is out of date, applying (local is " + i9 + ", remote is " + i8 + ")");
                            D02.P = true;
                            qc6 qc6Var2 = D02.B;
                            D02.f(qc6Var2, qc6Var2.e, false, i6, new ic6(D02, i6, (byte) 0));
                        } else {
                            yc4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is up to date (local is " + i9 + ", remote is " + i8 + ")");
                        }
                    }
                    int i10 = D02.B.h;
                    if (i10 < i7) {
                        yc4.b("LocaleController checkUpdateForCurrentRemoteLocale version is out of date, applying (local is " + i10 + ", remote is " + i7 + ")");
                        D02.P = true;
                        qc6 qc6Var3 = D02.B;
                        D02.f(qc6Var3, qc6Var3.c, false, i6, new ic6(D02, i6, (byte) 1));
                    } else {
                        yc4.b("LocaleController checkUpdateForCurrentRemoteLocale version is up to date (local is " + i10 + ", remote is " + i7 + ")");
                    }
                }
                ce7Var2.getNotificationCenter().k(180, new Object[0]);
                return;
            case 9:
                ce7 ce7Var3 = (ce7) obj2;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) obj;
                ce7Var3.j4(tL_messages_invitedUsers.updates.users, false);
                ce7Var3.c4(tL_messages_invitedUsers.updates.chats, false);
                ArrayList<TLRPC.Chat> arrayList2 = tL_messages_invitedUsers.updates.chats;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    ce7Var3.getNotificationCenter().k(29, Long.valueOf(tL_messages_invitedUsers.updates.chats.get(0).id));
                    ij.f(ce7Var3.currentAccount, tL_messages_invitedUsers.updates.chats.get(0), tL_messages_invitedUsers);
                    return;
                }
                ce7Var3.getNotificationCenter().k(30, new Object[0]);
                return;
            case 10:
                rg7 rg7Var = (rg7) obj2;
                y57 y57Var = (y57) obj;
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(y57Var.k.getObjectSize());
                    y57Var.k.serializeToStream(nativeByteBuffer);
                    if (y57Var.a == 2) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    if (y57Var.f) {
                        i |= 2;
                    }
                    SQLitePreparedStatement executeFast2 = rg7Var.b.executeFast("REPLACE INTO unread_push_messages VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                    executeFast2.requery();
                    executeFast2.bindLong(1, y57.B0(y57Var.k));
                    executeFast2.bindInteger(2, y57Var.e1());
                    executeFast2.bindLong(3, y57Var.k.random_id);
                    executeFast2.bindInteger(4, y57Var.k.date);
                    executeFast2.bindByteBuffer(5, nativeByteBuffer);
                    CharSequence charSequence = y57Var.v;
                    if (charSequence == null) {
                        executeFast2.bindNull(6);
                    } else {
                        executeFast2.bindString(6, charSequence.toString());
                    }
                    String str10 = y57Var.b;
                    if (str10 == null) {
                        executeFast2.bindNull(7);
                    } else {
                        executeFast2.bindString(7, str10);
                    }
                    String str11 = y57Var.c;
                    if (str11 == null) {
                        executeFast2.bindNull(8);
                    } else {
                        executeFast2.bindString(8, str11);
                    }
                    executeFast2.bindInteger(9, i);
                    executeFast2.bindLong(10, y57.b2(rg7Var.currentAccount, y57Var.k, false, false));
                    executeFast2.bindInteger(11, (y57Var.I ? 1 : 0) + (y57Var.J ? 1 : 0));
                    executeFast2.step();
                    nativeByteBuffer.reuse();
                    executeFast2.dispose();
                    return;
                } catch (Exception e3) {
                    rg7Var.p(e3, true);
                    return;
                }
            case 11:
                wza.v(((eaa) obj2).currentAccount, false).e0((ArrayList) obj);
                return;
            case 12:
                h1c h1cVar = (h1c) obj2;
                HashMap hashMap = (HashMap) obj;
                HashSet hashSet = new HashSet();
                for (qg7 qg7Var : hashMap.keySet()) {
                    int intValue = ((Integer) hashMap.get(qg7Var)).intValue();
                    TLRPC.TL_forumTopic f3 = h1cVar.f(-qg7Var.a, qg7Var.b);
                    if (f3 != null) {
                        f3.read_outbox_max_id = Math.max(f3.read_outbox_max_id, intValue);
                        hashSet.add(Long.valueOf(-qg7Var.a));
                        TLRPC.Message message2 = f3.topMessage;
                        if (message2 != null && f3.read_outbox_max_id >= message2.id) {
                            message2.unread = false;
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ep7.f(h1cVar.currentAccount).k(323, (Long) it.next(), Boolean.TRUE);
                }
                return;
            case 13:
                h1c h1cVar2 = (h1c) obj2;
                List list2 = (List) obj;
                ej6 ej6Var = h1cVar2.e;
                HashSet hashSet2 = new HashSet();
                ej6 ej6Var2 = null;
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    e1c e1cVar = (e1c) list2.get(i11);
                    if (e1cVar.i) {
                        if (ej6Var2 == null) {
                            ej6Var2 = new ej6();
                        }
                        ArrayList arrayList3 = (ArrayList) ej6Var2.f(e1cVar.b);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            ej6Var2.k(e1cVar.b, arrayList3);
                        }
                        TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                        if (fd2.o0(h1cVar2.currentAccount, e1cVar.b)) {
                            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                            tL_forumTopic.from_id = tL_peerUser;
                            tL_peerUser.user_id = e1cVar.c;
                        } else {
                            tL_forumTopic.id = (int) e1cVar.c;
                        }
                        arrayList3.add(tL_forumTopic);
                    } else {
                        TLRPC.TL_forumTopic f4 = h1cVar2.f(-e1cVar.b, e1cVar.c);
                        if (f4 != null) {
                            if (e1cVar.j) {
                                int i12 = e1cVar.e;
                                if (i12 >= 0) {
                                    f4.unread_count = i12;
                                }
                                int i13 = e1cVar.d;
                                if (i13 >= 0) {
                                    f4.unread_mentions_count = i13;
                                }
                            } else {
                                ej6Var.l(h1c.p(f4.top_message, -e1cVar.b));
                                f4.topMessage = e1cVar.g;
                                f4.groupedMessages = e1cVar.h;
                                int i14 = e1cVar.f;
                                f4.top_message = i14;
                                f4.unread_count = e1cVar.e;
                                f4.unread_mentions_count = e1cVar.d;
                                ej6Var.k(h1c.p(i14, -e1cVar.b), f4);
                            }
                            int i15 = e1cVar.a;
                            if (i15 > 0) {
                                f4.totalMessagesCount = i15;
                            }
                            hashSet2.add(Long.valueOf(-e1cVar.b));
                        }
                        if (f4 != null && e1cVar.k) {
                            f4.totalMessagesCount = 0;
                            h1cVar2.k(e1cVar.b, e1cVar.c);
                        }
                    }
                }
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    h1cVar2.y(((Long) it2.next()).longValue(), true);
                }
                if (ej6Var2 != null) {
                    for (int i16 = 0; i16 < ej6Var2.m(); i16++) {
                        h1cVar2.v(-ej6Var2.j(i16), (ArrayList) ej6Var2.n(i16), null);
                    }
                    return;
                }
                return;
            case 14:
                h1c h1cVar3 = (h1c) obj2;
                e eVar = (e) obj;
                h1cVar3.getClass();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
                String M0 = sc6.M0(2131748724, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = sc6.a0(null, null, 2131748694, Integer.valueOf(ce7.s1(h1cVar3.currentAccount).l4.x1.f()));
                alertDialog$Builder.j(sc6.M0(2131747550, null), null);
                eVar.showDialog(hdVar);
                return;
            case 15:
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) obj;
                ic icVar = ((b1) obj2).r2;
                icVar.b.remove(tL_aiComposeTone);
                icVar.d();
                icVar.c();
                TL_aicompose.saveTone savetone = new TL_aicompose.saveTone();
                savetone.tone = TL_aicompose.InputAiComposeTone.from(tL_aiComposeTone);
                savetone.unsave = true;
                ConnectionsManager.getInstance(icVar.a).sendRequest(savetone, null);
                return;
            case 16:
                f0 f0Var = (f0) obj2;
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = (TL_aicompose.TL_aiComposeTone) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(ProfileActivity.P2(tL_aiComposeTone2.author_id));
                    f0Var.dismiss();
                    return;
                }
                return;
            case 17:
                ((View.OnClickListener) obj).onClick((o5) obj2);
                return;
            case 18:
                a aVar = (a) obj2;
                boolean canScrollVertically = ((y0a) obj).canScrollVertically(-1);
                boolean z2 = !canScrollVertically;
                if (aVar.E1 != z2) {
                    ValueAnimator valueAnimator = aVar.G1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    float f5 = aVar.F1;
                    aVar.E1 = z2;
                    if (!canScrollVertically) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f5, f);
                    aVar.G1 = ofFloat;
                    ofFloat.addUpdateListener(new r5(aVar, (byte) 4));
                    aVar.G1.addListener(new t5(aVar, z2, (byte) 1));
                    aVar.G1.setDuration(320L);
                    aVar.G1.setInterpolator(t43.h);
                    aVar.G1.start();
                    return;
                }
                return;
            case 19:
                a aVar2 = (a) obj2;
                boolean canScrollVertically2 = ((RecyclerView) obj).canScrollVertically(-1);
                boolean z3 = !canScrollVertically2;
                if (aVar2.E1 != z3) {
                    ValueAnimator valueAnimator2 = aVar2.G1;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    float f6 = aVar2.F1;
                    aVar2.E1 = z3;
                    if (!canScrollVertically2) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f6, f);
                    aVar2.G1 = ofFloat2;
                    ofFloat2.addUpdateListener(new r5(aVar2, (byte) 3));
                    aVar2.G1.addListener(new t5(aVar2, z3, (byte) 0));
                    aVar2.G1.setDuration(320L);
                    aVar2.G1.setInterpolator(t43.h);
                    aVar2.G1.start();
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
                bc bcVar = (bc) obj2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                if (userFull != null) {
                    bcVar.Z = false;
                    TL_payments.starRefProgram starrefprogram = userFull.starref_program;
                    bcVar.b0 = starrefprogram;
                    if (starrefprogram == null) {
                        bcVar.Z = true;
                        bcVar.b0 = bcVar.D0();
                        bcVar.a0 = null;
                    } else {
                        TL_payments.starRefProgram starrefprogram2 = new TL_payments.starRefProgram();
                        bcVar.a0 = starrefprogram2;
                        TL_payments.starRefProgram starrefprogram3 = bcVar.b0;
                        starrefprogram2.commission_permille = starrefprogram3.commission_permille;
                        starrefprogram2.duration_months = starrefprogram3.duration_months;
                    }
                }
                bcVar.J0(true);
                return;
            case 23:
                om8 om8Var = (om8) obj;
                if (((boolean[]) obj2)[0]) {
                    om8Var.run();
                    return;
                }
                return;
            case 24:
                ((hs) obj2).a0((TLRPC.TL_messages_archivedStickers) obj);
                return;
            case 25:
                o oVar = (o) obj2;
                vt vtVar = (vt) obj;
                sw swVar = oVar.L;
                if (swVar != null) {
                    swVar.a(true);
                }
                if (oVar.O0 == vtVar) {
                    oVar.O0 = null;
                    return;
                }
                return;
            case 26:
                ((o) obj2).T0.d();
                ((AnimatorSet) obj).start();
                return;
            case 27:
                ((gv) obj2).b((SpannableString) obj);
                return;
            case 28:
                i00.a = (AudioManager) ((Context) obj2).getSystemService("audio");
                ((xr2) obj).e();
                return;
            default:
                h30 h30Var = (h30) obj2;
                Throwable th = (Throwable) obj;
                h30Var.getClass();
                if (th instanceof Exception) {
                    runtimeException = (Exception) th;
                } else {
                    runtimeException = new RuntimeException(th);
                }
                h30Var.g(runtimeException);
                return;
        }
    }
}
