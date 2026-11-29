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
public final class bg2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public bg2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        rr3 rr3Var;
        Object[] objArr;
        int i;
        byte b = this.a;
        float f = 0.0f;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                op7 f2 = op7.f(((gg2) obj2).currentAccount);
                Boolean bool = Boolean.FALSE;
                f2.k(31, (TLRPC.ChatFull) obj, 0, bool, bool);
                return;
            case 1:
                rw2 rw2Var = (rw2) obj2;
                rw2Var.E = false;
                SharedPreferences.Editor edit = ye7.t1(rw2Var.currentAccount).Y3.edit();
                String str = ((TLRPC.TL_help_inviteText) obj).message;
                rw2Var.y = str;
                edit.putString("invitelink", str);
                edit.putInt("invitelinktime", (int) (System.currentTimeMillis() / 1000));
                edit.commit();
                return;
            case 2:
                sr3 sr3Var = (sr3) obj2;
                TLObject tLObject = (TLObject) obj;
                rr3 rr3Var2 = sr3Var.P;
                rr3 rr3Var3 = sr3Var.O;
                rr3 rr3Var4 = sr3Var.N;
                rr3 rr3Var5 = sr3Var.M;
                rr3 rr3Var6 = sr3Var.L;
                rr3 rr3Var7 = sr3Var.K;
                sr3Var.F = false;
                sr3Var.getUserConfig().b0 = System.currentTimeMillis();
                sr3Var.getUserConfig().u(false);
                if (tLObject != null) {
                    TL_account.autoDownloadSettings autodownloadsettings = (TL_account.autoDownloadSettings) tLObject;
                    rr3Var7.d(autodownloadsettings.low);
                    rr3Var7.e = false;
                    rr3Var6.d(autodownloadsettings.medium);
                    rr3Var5.d(autodownloadsettings.high);
                    for (int i2 = 0; i2 < 3; i2++) {
                        if (i2 == 0) {
                            rr3Var = rr3Var4;
                        } else if (i2 == 1) {
                            rr3Var = rr3Var3;
                        } else {
                            rr3Var = rr3Var2;
                        }
                        if (rr3Var.a(rr3Var7)) {
                            rr3Var.d(autodownloadsettings.low);
                            rr3Var.e = false;
                        } else if (rr3Var.a(rr3Var6)) {
                            rr3Var.d(autodownloadsettings.medium);
                        } else if (rr3Var.a(rr3Var5)) {
                            rr3Var.d(autodownloadsettings.high);
                        }
                    }
                    SharedPreferences.Editor edit2 = ye7.t1(sr3Var.currentAccount).Y3.edit();
                    edit2.putString("mobilePreset", rr3Var4.toString());
                    edit2.putString("wifiPreset", rr3Var3.toString());
                    edit2.putString("roamingPreset", rr3Var2.toString());
                    edit2.putString("preset0", rr3Var7.toString());
                    edit2.putString("preset1", rr3Var6.toString());
                    edit2.putString("preset2", rr3Var5.toString());
                    edit2.commit();
                    rr3Var7.toString();
                    rr3Var6.toString();
                    rr3Var5.toString();
                    sr3Var.g();
                    return;
                }
                return;
            case 3:
                sr3 sr3Var2 = (sr3) obj2;
                ArrayList arrayList = (ArrayList) obj;
                try {
                    SQLitePreparedStatement executeFast = sr3Var2.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE hash = ? AND id = ?");
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        executeFast.requery();
                        executeFast.bindInteger(1, ((s67) arrayList.get(i3)).F0().dc_id);
                        executeFast.bindLong(2, ((s67) arrayList.get(i3)).F0().id);
                        executeFast.step();
                        try {
                            ad4.G(sr3Var2.currentAccount);
                            ad4.M(((s67) arrayList.get(i3)).k, false, true).delete();
                        } catch (Exception e) {
                            fd4.g(e, true);
                        }
                    }
                    executeFast.dispose();
                    return;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    return;
                }
            case 4:
                ye7.t1(((gx4) obj2).currentAccount).Z3(((TLRPC.TL_payments_paymentResult) obj).updates, false);
                return;
            case 5:
                ye7 ye7Var = (ye7) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                jaa sendMessagesHelper = ye7Var.getSendMessagesHelper();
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
                            c.C(ye7Var.currentAccount).g.o(message.id, tL_messageActionWalletTonConnectRequest.session_id);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 6:
                nd6 D0 = nd6.D0();
                TLRPC.TL_langPackDifference tL_langPackDifference = ((TL_update.TL_updateLangPack) obj).difference;
                int i4 = ((ye7) obj2).currentAccount;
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
                nd6.D0().Z0(((ye7) obj2).currentAccount, ((TL_update.TL_updateLangPackTooLong) obj).lang_code, false, null);
                return;
            case 8:
                ye7 ye7Var2 = (ye7) obj2;
                TLRPC.TL_config tL_config = (TLRPC.TL_config) obj;
                ye7Var2.getDownloadController().s(false);
                ye7Var2.b3(true);
                ye7Var2.K(true);
                ye7Var2.D3 = true;
                ye7Var2.Q2 = tL_config.megagroup_size_max;
                ye7Var2.O2 = tL_config.chat_size_max;
                ye7Var2.R2 = tL_config.edit_time_limit;
                ye7Var2.S2 = tL_config.rating_e_decay;
                ye7Var2.W2 = tL_config.stickers_recent_limit;
                ye7Var2.T2 = tL_config.revoke_time_limit;
                ye7Var2.U2 = tL_config.revoke_pm_time_limit;
                ye7Var2.V2 = tL_config.revoke_pm_inbox;
                ye7Var2.E3 = tL_config.fpnv_allowed;
                String str3 = tL_config.me_url_prefix;
                ye7Var2.N2 = str3;
                boolean z = tL_config.force_try_ipv6;
                if (str3.endsWith("/")) {
                    ye7Var2.N2 = ht2.n(1, 0, ye7Var2.N2);
                }
                boolean startsWith = ye7Var2.N2.startsWith("https://");
                String str4 = ye7Var2.N2;
                if (startsWith) {
                    ye7Var2.N2 = str4.substring(8);
                } else if (str4.startsWith("http://")) {
                    ye7Var2.N2 = ye7Var2.N2.substring(7);
                }
                ye7Var2.Z2 = tL_config.call_receive_timeout_ms;
                ye7Var2.a3 = tL_config.call_ring_timeout_ms;
                ye7Var2.b3 = tL_config.call_connect_timeout_ms;
                ye7Var2.c3 = tL_config.call_packet_timeout_ms;
                ye7Var2.j3 = tL_config.message_length_max;
                ye7Var2.k3 = tL_config.caption_length_max;
                ye7Var2.m3 = tL_config.preload_featured_stickers;
                String str5 = tL_config.gif_search_username;
                if (str5 != null) {
                    ye7Var2.p3 = str5;
                }
                if (ye7Var2.q3 != null) {
                    ye7Var2.q3 = tL_config.img_search_username;
                }
                ye7Var2.l3 = tL_config.blocked_mode;
                ye7Var2.r3 = tL_config.dc_txt_domain_name;
                ye7Var2.s3 = tL_config.webfile_dc_id;
                String str6 = tL_config.suggested_lang_code;
                if (str6 != null) {
                    String str7 = ye7Var2.t3;
                    if (str7 != null && str7.equals(str6)) {
                        objArr = null;
                    } else {
                        objArr = 1;
                    }
                    ye7Var2.t3 = tL_config.suggested_lang_code;
                    if (objArr != null) {
                        nd6.D0().V0(ye7Var2.currentAccount, true);
                    }
                }
                brb.k1(ye7Var2.currentAccount, false);
                brb.F(false);
                if (tL_config.static_maps_provider == null) {
                    tL_config.static_maps_provider = "telegram";
                }
                ye7Var2.i3 = null;
                ye7Var2.f3 = 2;
                ye7Var2.g3 = 0;
                mk9.s(tL_config.static_maps_provider, new StringBuilder("map providers = "));
                String[] split = tL_config.static_maps_provider.split(",");
                for (int i5 = 0; i5 < split.length; i5++) {
                    String[] split2 = split[i5].split("\\+");
                    if (split2.length > 0) {
                        String[] split3 = split2[0].split(":");
                        if (split3.length > 0) {
                            if ("yandex".equals(split3[0])) {
                                if (i5 == 0) {
                                    if (split2.length > 1) {
                                        ye7Var2.f3 = 3;
                                    } else {
                                        ye7Var2.f3 = 1;
                                    }
                                }
                                ye7Var2.g3 |= 4;
                            } else if ("google".equals(split3[0])) {
                                if (i5 == 0 && split2.length > 1) {
                                    ye7Var2.f3 = 4;
                                }
                                ye7Var2.g3 |= 1;
                            } else if ("telegram".equals(split3[0])) {
                                if (i5 == 0) {
                                    ye7Var2.f3 = 2;
                                }
                                ye7Var2.g3 |= 2;
                            }
                            if (split3.length > 1) {
                                ye7Var2.i3 = split3[1];
                            }
                        }
                    }
                }
                SharedPreferences.Editor edit3 = ye7Var2.Y3.edit();
                edit3.putBoolean("remoteConfigLoaded", ye7Var2.D3);
                edit3.putInt("maxGroupCount", ye7Var2.O2);
                edit3.putInt("maxMegagroupCount", ye7Var2.Q2);
                edit3.putInt("maxEditTime", ye7Var2.R2);
                edit3.putInt("ratingDecay", ye7Var2.S2);
                edit3.putInt("maxRecentGifsCount", ye7Var2.Y2);
                edit3.putInt("maxRecentStickersCount", ye7Var2.W2);
                edit3.putInt("maxFaveStickersCount", ye7Var2.X2);
                edit3.putInt("callReceiveTimeout", ye7Var2.Z2);
                edit3.putInt("callRingTimeout", ye7Var2.a3);
                edit3.putInt("callConnectTimeout", ye7Var2.b3);
                edit3.putInt("callPacketTimeout", ye7Var2.c3);
                edit3.putString("linkPrefix", ye7Var2.N2);
                edit3.putInt("maxFolderPinnedDialogsCountDefault", ye7Var2.d3);
                edit3.putInt("maxFolderPinnedDialogsCountPremium", ye7Var2.e3);
                edit3.putInt("maxMessageLength", ye7Var2.j3);
                edit3.putInt("maxCaptionLength", ye7Var2.k3);
                edit3.putBoolean("preloadFeaturedStickers", ye7Var2.m3);
                edit3.putInt("revokeTimeLimit", ye7Var2.T2);
                edit3.putInt("revokeTimePmLimit", ye7Var2.U2);
                edit3.putInt("mapProvider", ye7Var2.f3);
                String str8 = ye7Var2.i3;
                if (str8 != null) {
                    edit3.putString("pk", str8);
                } else {
                    edit3.remove("pk");
                }
                edit3.putBoolean("canRevokePmInbox", ye7Var2.V2);
                edit3.putBoolean("fpnvAllowed", ye7Var2.E3);
                edit3.putBoolean("blockedCountry", ye7Var2.l3);
                edit3.putString("gifSearchBot", ye7Var2.p3);
                edit3.putString("imageSearchBot", ye7Var2.q3);
                edit3.putString("dcDomainName2", ye7Var2.r3);
                edit3.putInt("webFileDatacenterId", ye7Var2.s3);
                edit3.putString("suggestedLangCode", ye7Var2.t3);
                edit3.putBoolean("forceTryIpV6", z);
                String str9 = tL_config.autologin_token;
                ye7Var2.A3 = str9;
                edit3.putString("autologinToken", str9);
                edit3.commit();
                ye7Var2.getConnectionsManager().setForceTryIpV6(z);
                nd6 D02 = nd6.D0();
                int i6 = ye7Var2.currentAccount;
                int i7 = tL_config.lang_pack_version;
                int i8 = tL_config.base_lang_pack_version;
                ld6 ld6Var = D02.B;
                if (ld6Var != null && (ld6Var.i() || D02.B.j())) {
                    if (D02.B.g()) {
                        int i9 = D02.B.i;
                        if (i9 < i8) {
                            fd4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is out of date, applying (local is " + i9 + ", remote is " + i8 + ")");
                            D02.P = true;
                            ld6 ld6Var2 = D02.B;
                            D02.f(ld6Var2, ld6Var2.e, false, i6, new dd6(D02, i6, (byte) 0));
                        } else {
                            fd4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is up to date (local is " + i9 + ", remote is " + i8 + ")");
                        }
                    }
                    int i10 = D02.B.h;
                    if (i10 < i7) {
                        fd4.b("LocaleController checkUpdateForCurrentRemoteLocale version is out of date, applying (local is " + i10 + ", remote is " + i7 + ")");
                        D02.P = true;
                        ld6 ld6Var3 = D02.B;
                        D02.f(ld6Var3, ld6Var3.c, false, i6, new dd6(D02, i6, (byte) 1));
                    } else {
                        fd4.b("LocaleController checkUpdateForCurrentRemoteLocale version is up to date (local is " + i10 + ", remote is " + i7 + ")");
                    }
                }
                ye7Var2.getNotificationCenter().k(179, new Object[0]);
                return;
            case 9:
                ye7 ye7Var3 = (ye7) obj2;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) obj;
                ye7Var3.k4(tL_messages_invitedUsers.updates.users, false);
                ye7Var3.d4(tL_messages_invitedUsers.updates.chats, false);
                ArrayList<TLRPC.Chat> arrayList2 = tL_messages_invitedUsers.updates.chats;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    ye7Var3.getNotificationCenter().k(29, Long.valueOf(tL_messages_invitedUsers.updates.chats.get(0).id));
                    jk.f(ye7Var3.currentAccount, tL_messages_invitedUsers.updates.chats.get(0), tL_messages_invitedUsers);
                    return;
                }
                ye7Var3.getNotificationCenter().k(30, new Object[0]);
                return;
            case 10:
                nh7 nh7Var = (nh7) obj2;
                s67 s67Var = (s67) obj;
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(s67Var.k.getObjectSize());
                    s67Var.k.serializeToStream(nativeByteBuffer);
                    if (s67Var.a == 2) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    if (s67Var.f) {
                        i |= 2;
                    }
                    SQLitePreparedStatement executeFast2 = nh7Var.b.executeFast("REPLACE INTO unread_push_messages VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                    executeFast2.requery();
                    executeFast2.bindLong(1, s67.B0(s67Var.k));
                    executeFast2.bindInteger(2, s67Var.e1());
                    executeFast2.bindLong(3, s67Var.k.random_id);
                    executeFast2.bindInteger(4, s67Var.k.date);
                    executeFast2.bindByteBuffer(5, nativeByteBuffer);
                    CharSequence charSequence = s67Var.v;
                    if (charSequence == null) {
                        executeFast2.bindNull(6);
                    } else {
                        executeFast2.bindString(6, charSequence.toString());
                    }
                    String str10 = s67Var.b;
                    if (str10 == null) {
                        executeFast2.bindNull(7);
                    } else {
                        executeFast2.bindString(7, str10);
                    }
                    String str11 = s67Var.c;
                    if (str11 == null) {
                        executeFast2.bindNull(8);
                    } else {
                        executeFast2.bindString(8, str11);
                    }
                    executeFast2.bindInteger(9, i);
                    executeFast2.bindLong(10, s67.b2(nh7Var.currentAccount, s67Var.k, false, false));
                    executeFast2.bindInteger(11, (s67Var.I ? 1 : 0) + (s67Var.J ? 1 : 0));
                    executeFast2.step();
                    nativeByteBuffer.reuse();
                    executeFast2.dispose();
                    return;
                } catch (Exception e3) {
                    nh7Var.p(e3, true);
                    return;
                }
            case 11:
                e0b.v(((jaa) obj2).currentAccount, false).e0((ArrayList) obj);
                return;
            case 12:
                s1c s1cVar = (s1c) obj2;
                HashMap hashMap = (HashMap) obj;
                HashSet hashSet = new HashSet();
                for (mh7 mh7Var : hashMap.keySet()) {
                    int intValue = ((Integer) hashMap.get(mh7Var)).intValue();
                    TLRPC.TL_forumTopic f3 = s1cVar.f(-mh7Var.a, mh7Var.b);
                    if (f3 != null) {
                        f3.read_outbox_max_id = Math.max(f3.read_outbox_max_id, intValue);
                        hashSet.add(Long.valueOf(-mh7Var.a));
                        TLRPC.Message message2 = f3.topMessage;
                        if (message2 != null && f3.read_outbox_max_id >= message2.id) {
                            message2.unread = false;
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    op7.f(s1cVar.currentAccount).k(323, (Long) it.next(), Boolean.TRUE);
                }
                return;
            case 13:
                s1c s1cVar2 = (s1c) obj2;
                List list2 = (List) obj;
                zj6 zj6Var = s1cVar2.e;
                HashSet hashSet2 = new HashSet();
                zj6 zj6Var2 = null;
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    p1c p1cVar = (p1c) list2.get(i11);
                    if (p1cVar.i) {
                        if (zj6Var2 == null) {
                            zj6Var2 = new zj6();
                        }
                        ArrayList arrayList3 = (ArrayList) zj6Var2.f(p1cVar.b);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            zj6Var2.k(p1cVar.b, arrayList3);
                        }
                        TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                        if (de2.o0(s1cVar2.currentAccount, p1cVar.b)) {
                            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                            tL_forumTopic.from_id = tL_peerUser;
                            tL_peerUser.user_id = p1cVar.c;
                        } else {
                            tL_forumTopic.id = (int) p1cVar.c;
                        }
                        arrayList3.add(tL_forumTopic);
                    } else {
                        TLRPC.TL_forumTopic f4 = s1cVar2.f(-p1cVar.b, p1cVar.c);
                        if (f4 != null) {
                            if (p1cVar.j) {
                                int i12 = p1cVar.e;
                                if (i12 >= 0) {
                                    f4.unread_count = i12;
                                }
                                int i13 = p1cVar.d;
                                if (i13 >= 0) {
                                    f4.unread_mentions_count = i13;
                                }
                            } else {
                                zj6Var.l(s1c.p(f4.top_message, -p1cVar.b));
                                f4.topMessage = p1cVar.g;
                                f4.groupedMessages = p1cVar.h;
                                int i14 = p1cVar.f;
                                f4.top_message = i14;
                                f4.unread_count = p1cVar.e;
                                f4.unread_mentions_count = p1cVar.d;
                                zj6Var.k(s1c.p(i14, -p1cVar.b), f4);
                            }
                            int i15 = p1cVar.a;
                            if (i15 > 0) {
                                f4.totalMessagesCount = i15;
                            }
                            hashSet2.add(Long.valueOf(-p1cVar.b));
                        }
                        if (f4 != null && p1cVar.k) {
                            f4.totalMessagesCount = 0;
                            s1cVar2.k(p1cVar.b, p1cVar.c);
                        }
                    }
                }
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    s1cVar2.y(((Long) it2.next()).longValue(), true);
                }
                if (zj6Var2 != null) {
                    for (int i16 = 0; i16 < zj6Var2.m(); i16++) {
                        s1cVar2.v(-zj6Var2.j(i16), (ArrayList) zj6Var2.n(i16), null);
                    }
                    return;
                }
                return;
            case 14:
                s1c s1cVar3 = (s1c) obj2;
                e eVar = (e) obj;
                s1cVar3.getClass();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
                String M0 = nd6.M0(2131748700, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                ieVar.U = nd6.a0(null, null, 2131748670, Integer.valueOf(ye7.t1(s1cVar3.currentAccount).m4.x1.f()));
                alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                eVar.showDialog(ieVar);
                return;
            case 15:
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) obj;
                jd jdVar = ((b1) obj2).r2;
                jdVar.b.remove(tL_aiComposeTone);
                jdVar.d();
                jdVar.c();
                TL_aicompose.saveTone savetone = new TL_aicompose.saveTone();
                savetone.tone = TL_aicompose.InputAiComposeTone.from(tL_aiComposeTone);
                savetone.unsave = true;
                ConnectionsManager.getInstance(jdVar.a).sendRequest(savetone, null);
                return;
            case 16:
                f0 f0Var = (f0) obj2;
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = (TL_aicompose.TL_aiComposeTone) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(ProfileActivity.S2(tL_aiComposeTone2.author_id));
                    f0Var.dismiss();
                    return;
                }
                return;
            case 17:
                ((View.OnClickListener) obj).onClick((o5) obj2);
                return;
            case 18:
                a aVar = (a) obj2;
                boolean canScrollVertically = ((g1a) obj).canScrollVertically(-1);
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
                    aVar.G1.setInterpolator(r53.h);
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
                    aVar2.G1.setInterpolator(r53.h);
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
                m11.u(((kc) obj2).getContext(), (String) obj);
                return;
            case 24:
                aj8 aj8Var = (aj8) obj;
                if (((boolean[]) obj2)[0]) {
                    aj8Var.run();
                    return;
                }
                return;
            case 25:
                ((ht) obj2).c0((TLRPC.TL_messages_archivedStickers) obj);
                return;
            case 26:
                o oVar = (o) obj2;
                vu vuVar = (vu) obj;
                sx sxVar = oVar.L;
                if (sxVar != null) {
                    sxVar.a(true);
                }
                if (oVar.O0 == vuVar) {
                    oVar.O0 = null;
                    return;
                }
                return;
            case 27:
                ((o) obj2).T0.d();
                ((AnimatorSet) obj).start();
                return;
            case 28:
                ((gw) obj2).b((SpannableString) obj);
                return;
            default:
                i10.a = (AudioManager) ((Context) obj2).getSystemService("audio");
                ((us2) obj).e();
                return;
        }
    }
}
