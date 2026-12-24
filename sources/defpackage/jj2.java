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
public final class jj2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public jj2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        hx3 hx3Var;
        Object[] objArr;
        int i;
        byte b = this.a;
        float f = 0.0f;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                j38 f2 = j38.f(((oj2) obj2).currentAccount);
                Boolean bool = Boolean.FALSE;
                f2.k(33, (TLRPC.ChatFull) obj, 0, bool, bool);
                return;
            case 1:
                j03 j03Var = (j03) obj2;
                j03Var.H = false;
                SharedPreferences.Editor edit = pq7.v1(j03Var.currentAccount).d4.edit();
                String str = ((TLRPC.TL_help_inviteText) obj).message;
                j03Var.y = str;
                edit.putString("invitelink", str);
                edit.putInt("invitelinktime", (int) (System.currentTimeMillis() / 1000));
                edit.commit();
                return;
            case 2:
                ix3 ix3Var = (ix3) obj2;
                TLObject tLObject = (TLObject) obj;
                hx3 hx3Var2 = ix3Var.S;
                hx3 hx3Var3 = ix3Var.R;
                hx3 hx3Var4 = ix3Var.Q;
                hx3 hx3Var5 = ix3Var.P;
                hx3 hx3Var6 = ix3Var.O;
                hx3 hx3Var7 = ix3Var.N;
                ix3Var.I = false;
                ix3Var.getUserConfig().e0 = System.currentTimeMillis();
                ix3Var.getUserConfig().u(false);
                if (tLObject != null) {
                    TL_account.autoDownloadSettings autodownloadsettings = (TL_account.autoDownloadSettings) tLObject;
                    hx3Var7.d(autodownloadsettings.low);
                    hx3Var7.e = false;
                    hx3Var6.d(autodownloadsettings.medium);
                    hx3Var5.d(autodownloadsettings.high);
                    for (int i2 = 0; i2 < 3; i2++) {
                        if (i2 == 0) {
                            hx3Var = hx3Var4;
                        } else if (i2 == 1) {
                            hx3Var = hx3Var3;
                        } else {
                            hx3Var = hx3Var2;
                        }
                        if (hx3Var.a(hx3Var7)) {
                            hx3Var.d(autodownloadsettings.low);
                            hx3Var.e = false;
                        } else if (hx3Var.a(hx3Var6)) {
                            hx3Var.d(autodownloadsettings.medium);
                        } else if (hx3Var.a(hx3Var5)) {
                            hx3Var.d(autodownloadsettings.high);
                        }
                    }
                    SharedPreferences.Editor edit2 = pq7.v1(ix3Var.currentAccount).d4.edit();
                    edit2.putString("mobilePreset", hx3Var4.toString());
                    edit2.putString("wifiPreset", hx3Var3.toString());
                    edit2.putString("roamingPreset", hx3Var2.toString());
                    edit2.putString("preset0", hx3Var7.toString());
                    edit2.putString("preset1", hx3Var6.toString());
                    edit2.putString("preset2", hx3Var5.toString());
                    edit2.commit();
                    hx3Var7.toString();
                    hx3Var6.toString();
                    hx3Var5.toString();
                    ix3Var.g();
                    return;
                }
                return;
            case 3:
                ix3 ix3Var2 = (ix3) obj2;
                ArrayList arrayList = (ArrayList) obj;
                try {
                    SQLitePreparedStatement executeFast = ix3Var2.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE hash = ? AND id = ?");
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        executeFast.requery();
                        executeFast.bindInteger(1, ((fi7) arrayList.get(i3)).I0().dc_id);
                        executeFast.bindLong(2, ((fi7) arrayList.get(i3)).I0().id);
                        executeFast.step();
                        try {
                            ok4.I(ix3Var2.currentAccount);
                            ok4.P(((fi7) arrayList.get(i3)).k, false, true).delete();
                        } catch (Exception e) {
                            tk4.g(e, true);
                        }
                    }
                    executeFast.dispose();
                    return;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    return;
                }
            case 4:
                pq7.v1(((m55) obj2).currentAccount).d4(((TLRPC.TL_payments_paymentResult) obj).updates, false);
                return;
            case 5:
                pq7 pq7Var = (pq7) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                eqa sendMessagesHelper = pq7Var.getSendMessagesHelper();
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
                            c.F(pq7Var.currentAccount).g.o(message.id, tL_messageActionWalletTonConnectRequest.session_id);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 6:
                xo6 D0 = xo6.D0();
                TLRPC.TL_langPackDifference tL_langPackDifference = ((TL_update.TL_updateLangPack) obj).difference;
                int i4 = ((pq7) obj2).currentAccount;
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
                xo6.D0().Z0(((pq7) obj2).currentAccount, ((TL_update.TL_updateLangPackTooLong) obj).lang_code, false, null);
                return;
            case 8:
                pq7 pq7Var2 = (pq7) obj2;
                TLRPC.TL_config tL_config = (TLRPC.TL_config) obj;
                pq7Var2.getDownloadController().s(false);
                pq7Var2.d3(true);
                pq7Var2.K(true);
                pq7Var2.I3 = true;
                pq7Var2.V2 = tL_config.megagroup_size_max;
                pq7Var2.T2 = tL_config.chat_size_max;
                pq7Var2.W2 = tL_config.edit_time_limit;
                pq7Var2.X2 = tL_config.rating_e_decay;
                pq7Var2.b3 = tL_config.stickers_recent_limit;
                pq7Var2.Y2 = tL_config.revoke_time_limit;
                pq7Var2.Z2 = tL_config.revoke_pm_time_limit;
                pq7Var2.a3 = tL_config.revoke_pm_inbox;
                pq7Var2.J3 = tL_config.fpnv_allowed;
                String str3 = tL_config.me_url_prefix;
                pq7Var2.S2 = str3;
                boolean z = tL_config.force_try_ipv6;
                if (str3.endsWith("/")) {
                    pq7Var2.S2 = ax2.n(1, 0, pq7Var2.S2);
                }
                boolean startsWith = pq7Var2.S2.startsWith("https://");
                String str4 = pq7Var2.S2;
                if (startsWith) {
                    pq7Var2.S2 = str4.substring(8);
                } else if (str4.startsWith("http://")) {
                    pq7Var2.S2 = pq7Var2.S2.substring(7);
                }
                pq7Var2.e3 = tL_config.call_receive_timeout_ms;
                pq7Var2.f3 = tL_config.call_ring_timeout_ms;
                pq7Var2.g3 = tL_config.call_connect_timeout_ms;
                pq7Var2.h3 = tL_config.call_packet_timeout_ms;
                pq7Var2.o3 = tL_config.message_length_max;
                pq7Var2.p3 = tL_config.caption_length_max;
                pq7Var2.r3 = tL_config.preload_featured_stickers;
                String str5 = tL_config.gif_search_username;
                if (str5 != null) {
                    pq7Var2.u3 = str5;
                }
                if (pq7Var2.v3 != null) {
                    pq7Var2.v3 = tL_config.img_search_username;
                }
                pq7Var2.q3 = tL_config.blocked_mode;
                pq7Var2.w3 = tL_config.dc_txt_domain_name;
                pq7Var2.x3 = tL_config.webfile_dc_id;
                String str6 = tL_config.suggested_lang_code;
                if (str6 != null) {
                    String str7 = pq7Var2.y3;
                    if (str7 != null && str7.equals(str6)) {
                        objArr = null;
                    } else {
                        objArr = 1;
                    }
                    pq7Var2.y3 = tL_config.suggested_lang_code;
                    if (objArr != null) {
                        xo6.D0().V0(pq7Var2.currentAccount, true);
                    }
                }
                l8c.l1(pq7Var2.currentAccount, false);
                l8c.C(false);
                if (tL_config.static_maps_provider == null) {
                    tL_config.static_maps_provider = "telegram";
                }
                pq7Var2.n3 = null;
                pq7Var2.k3 = 2;
                pq7Var2.l3 = 0;
                dg9.s(tL_config.static_maps_provider, new StringBuilder("map providers = "));
                String[] split = tL_config.static_maps_provider.split(",");
                for (int i5 = 0; i5 < split.length; i5++) {
                    String[] split2 = split[i5].split("\\+");
                    if (split2.length > 0) {
                        String[] split3 = split2[0].split(":");
                        if (split3.length > 0) {
                            if ("yandex".equals(split3[0])) {
                                if (i5 == 0) {
                                    if (split2.length > 1) {
                                        pq7Var2.k3 = 3;
                                    } else {
                                        pq7Var2.k3 = 1;
                                    }
                                }
                                pq7Var2.l3 |= 4;
                            } else if ("google".equals(split3[0])) {
                                if (i5 == 0 && split2.length > 1) {
                                    pq7Var2.k3 = 4;
                                }
                                pq7Var2.l3 |= 1;
                            } else if ("telegram".equals(split3[0])) {
                                if (i5 == 0) {
                                    pq7Var2.k3 = 2;
                                }
                                pq7Var2.l3 |= 2;
                            }
                            if (split3.length > 1) {
                                pq7Var2.n3 = split3[1];
                            }
                        }
                    }
                }
                SharedPreferences.Editor edit3 = pq7Var2.d4.edit();
                edit3.putBoolean("remoteConfigLoaded", pq7Var2.I3);
                edit3.putInt("maxGroupCount", pq7Var2.T2);
                edit3.putInt("maxMegagroupCount", pq7Var2.V2);
                edit3.putInt("maxEditTime", pq7Var2.W2);
                edit3.putInt("ratingDecay", pq7Var2.X2);
                edit3.putInt("maxRecentGifsCount", pq7Var2.d3);
                edit3.putInt("maxRecentStickersCount", pq7Var2.b3);
                edit3.putInt("maxFaveStickersCount", pq7Var2.c3);
                edit3.putInt("callReceiveTimeout", pq7Var2.e3);
                edit3.putInt("callRingTimeout", pq7Var2.f3);
                edit3.putInt("callConnectTimeout", pq7Var2.g3);
                edit3.putInt("callPacketTimeout", pq7Var2.h3);
                edit3.putString("linkPrefix", pq7Var2.S2);
                edit3.putInt("maxFolderPinnedDialogsCountDefault", pq7Var2.i3);
                edit3.putInt("maxFolderPinnedDialogsCountPremium", pq7Var2.j3);
                edit3.putInt("maxMessageLength", pq7Var2.o3);
                edit3.putInt("maxCaptionLength", pq7Var2.p3);
                edit3.putBoolean("preloadFeaturedStickers", pq7Var2.r3);
                edit3.putInt("revokeTimeLimit", pq7Var2.Y2);
                edit3.putInt("revokeTimePmLimit", pq7Var2.Z2);
                edit3.putInt("mapProvider", pq7Var2.k3);
                String str8 = pq7Var2.n3;
                if (str8 != null) {
                    edit3.putString("pk", str8);
                } else {
                    edit3.remove("pk");
                }
                edit3.putBoolean("canRevokePmInbox", pq7Var2.a3);
                edit3.putBoolean("fpnvAllowed", pq7Var2.J3);
                edit3.putBoolean("blockedCountry", pq7Var2.q3);
                edit3.putString("gifSearchBot", pq7Var2.u3);
                edit3.putString("imageSearchBot", pq7Var2.v3);
                edit3.putString("dcDomainName2", pq7Var2.w3);
                edit3.putInt("webFileDatacenterId", pq7Var2.x3);
                edit3.putString("suggestedLangCode", pq7Var2.y3);
                edit3.putBoolean("forceTryIpV6", z);
                String str9 = tL_config.autologin_token;
                pq7Var2.F3 = str9;
                edit3.putString("autologinToken", str9);
                edit3.commit();
                pq7Var2.getConnectionsManager().setForceTryIpV6(z);
                xo6 D02 = xo6.D0();
                int i6 = pq7Var2.currentAccount;
                int i7 = tL_config.lang_pack_version;
                int i8 = tL_config.base_lang_pack_version;
                uo6 uo6Var = D02.B;
                if (uo6Var != null && (uo6Var.i() || D02.B.j())) {
                    if (D02.B.g()) {
                        int i9 = D02.B.i;
                        if (i9 < i8) {
                            tk4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is out of date, applying (local is " + i9 + ", remote is " + i8 + ")");
                            D02.P = true;
                            uo6 uo6Var2 = D02.B;
                            D02.f(uo6Var2, uo6Var2.e, false, i6, new mo6(D02, i6, (byte) 0));
                        } else {
                            tk4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is up to date (local is " + i9 + ", remote is " + i8 + ")");
                        }
                    }
                    int i10 = D02.B.h;
                    if (i10 < i7) {
                        tk4.b("LocaleController checkUpdateForCurrentRemoteLocale version is out of date, applying (local is " + i10 + ", remote is " + i7 + ")");
                        D02.P = true;
                        uo6 uo6Var3 = D02.B;
                        D02.f(uo6Var3, uo6Var3.c, false, i6, new mo6(D02, i6, (byte) 1));
                    } else {
                        tk4.b("LocaleController checkUpdateForCurrentRemoteLocale version is up to date (local is " + i10 + ", remote is " + i7 + ")");
                    }
                }
                pq7Var2.getNotificationCenter().k(181, new Object[0]);
                return;
            case 9:
                pq7 pq7Var3 = (pq7) obj2;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) obj;
                pq7Var3.o4(tL_messages_invitedUsers.updates.users, false);
                pq7Var3.h4(tL_messages_invitedUsers.updates.chats, false);
                ArrayList<TLRPC.Chat> arrayList2 = tL_messages_invitedUsers.updates.chats;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    pq7Var3.getNotificationCenter().k(31, Long.valueOf(tL_messages_invitedUsers.updates.chats.get(0).id));
                    el.f(pq7Var3.currentAccount, tL_messages_invitedUsers.updates.chats.get(0), tL_messages_invitedUsers);
                    return;
                }
                pq7Var3.getNotificationCenter().k(32, new Object[0]);
                return;
            case 10:
                et7 et7Var = (et7) obj2;
                fi7 fi7Var = (fi7) obj;
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(fi7Var.k.getObjectSize());
                    fi7Var.k.serializeToStream(nativeByteBuffer);
                    if (fi7Var.a == 2) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    if (fi7Var.f) {
                        i |= 2;
                    }
                    SQLitePreparedStatement executeFast2 = et7Var.b.executeFast("REPLACE INTO unread_push_messages VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                    executeFast2.requery();
                    executeFast2.bindLong(1, fi7.E0(fi7Var.k));
                    executeFast2.bindInteger(2, fi7Var.i1());
                    executeFast2.bindLong(3, fi7Var.k.random_id);
                    executeFast2.bindInteger(4, fi7Var.k.date);
                    executeFast2.bindByteBuffer(5, nativeByteBuffer);
                    CharSequence charSequence = fi7Var.v;
                    if (charSequence == null) {
                        executeFast2.bindNull(6);
                    } else {
                        executeFast2.bindString(6, charSequence.toString());
                    }
                    String str10 = fi7Var.b;
                    if (str10 == null) {
                        executeFast2.bindNull(7);
                    } else {
                        executeFast2.bindString(7, str10);
                    }
                    String str11 = fi7Var.c;
                    if (str11 == null) {
                        executeFast2.bindNull(8);
                    } else {
                        executeFast2.bindString(8, str11);
                    }
                    executeFast2.bindInteger(9, i);
                    executeFast2.bindLong(10, fi7.i2(et7Var.currentAccount, fi7Var.k, false, false));
                    executeFast2.bindInteger(11, (fi7Var.I ? 1 : 0) + (fi7Var.J ? 1 : 0));
                    executeFast2.step();
                    nativeByteBuffer.reuse();
                    executeFast2.dispose();
                    return;
                } catch (Exception e3) {
                    et7Var.p(e3, true);
                    return;
                }
            case 11:
                ygb.v(((eqa) obj2).currentAccount, false).e0((ArrayList) obj);
                return;
            case 12:
                qjc qjcVar = (qjc) obj2;
                HashMap hashMap = (HashMap) obj;
                HashSet hashSet = new HashSet();
                for (dt7 dt7Var : hashMap.keySet()) {
                    int intValue = ((Integer) hashMap.get(dt7Var)).intValue();
                    TLRPC.TL_forumTopic g = qjcVar.g(-dt7Var.a, dt7Var.b);
                    if (g != null) {
                        g.read_outbox_max_id = Math.max(g.read_outbox_max_id, intValue);
                        hashSet.add(Long.valueOf(-dt7Var.a));
                        TLRPC.Message message2 = g.topMessage;
                        if (message2 != null && g.read_outbox_max_id >= message2.id) {
                            message2.unread = false;
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    j38.f(qjcVar.currentAccount).k(329, (Long) it.next(), Boolean.TRUE);
                }
                return;
            case 13:
                qjc qjcVar2 = (qjc) obj2;
                List list2 = (List) obj;
                mv6 mv6Var = qjcVar2.e;
                HashSet hashSet2 = new HashSet();
                mv6 mv6Var2 = null;
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    njc njcVar = (njc) list2.get(i11);
                    if (njcVar.i) {
                        if (mv6Var2 == null) {
                            mv6Var2 = new mv6();
                        }
                        ArrayList arrayList3 = (ArrayList) mv6Var2.f(njcVar.b);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            mv6Var2.k(njcVar.b, arrayList3);
                        }
                        TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                        if (hh2.o0(qjcVar2.currentAccount, njcVar.b)) {
                            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                            tL_forumTopic.from_id = tL_peerUser;
                            tL_peerUser.user_id = njcVar.c;
                        } else {
                            tL_forumTopic.id = (int) njcVar.c;
                        }
                        arrayList3.add(tL_forumTopic);
                    } else {
                        TLRPC.TL_forumTopic g2 = qjcVar2.g(-njcVar.b, njcVar.c);
                        if (g2 != null) {
                            if (njcVar.j) {
                                int i12 = njcVar.e;
                                if (i12 >= 0) {
                                    g2.unread_count = i12;
                                }
                                int i13 = njcVar.d;
                                if (i13 >= 0) {
                                    g2.unread_mentions_count = i13;
                                }
                            } else {
                                mv6Var.l(qjc.q(g2.top_message, -njcVar.b));
                                g2.topMessage = njcVar.g;
                                g2.groupedMessages = njcVar.h;
                                int i14 = njcVar.f;
                                g2.top_message = i14;
                                g2.unread_count = njcVar.e;
                                g2.unread_mentions_count = njcVar.d;
                                mv6Var.k(qjc.q(i14, -njcVar.b), g2);
                            }
                            int i15 = njcVar.a;
                            if (i15 > 0) {
                                g2.totalMessagesCount = i15;
                            }
                            hashSet2.add(Long.valueOf(-njcVar.b));
                        }
                        if (g2 != null && njcVar.k) {
                            g2.totalMessagesCount = 0;
                            qjcVar2.l(njcVar.b, njcVar.c);
                        }
                    }
                }
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    qjcVar2.z(((Long) it2.next()).longValue(), true);
                }
                if (mv6Var2 != null) {
                    for (int i16 = 0; i16 < mv6Var2.m(); i16++) {
                        qjcVar2.w(-mv6Var2.j(i16), (ArrayList) mv6Var2.n(i16), null);
                    }
                    return;
                }
                return;
            case 14:
                qjc qjcVar3 = (qjc) obj2;
                e eVar = (e) obj;
                qjcVar3.getClass();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
                String M0 = xo6.M0(2131748614, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = xo6.a0(null, null, 2131748584, Integer.valueOf(pq7.v1(qjcVar3.currentAccount).r4.E1.f()));
                alertDialog$Builder.j(xo6.M0(2131747393, null), null);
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
                boolean canScrollVertically = ((sga) obj).canScrollVertically(-1);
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
                    aVar.K1.setInterpolator(m93.h);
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
                    aVar2.K1.setInterpolator(m93.h);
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
                m31.u(((nc) obj2).getContext(), (String) obj);
                return;
            case 24:
                ((View) obj2).postOnAnimation((cf) obj);
                return;
            case 25:
                aq8 aq8Var = (aq8) obj;
                if (((boolean[]) obj2)[0]) {
                    aq8Var.run();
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
