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
        kt3 kt3Var;
        Object[] objArr;
        int i;
        byte b = this.a;
        float f = 0.0f;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                uv7 f2 = uv7.f(((hh2) obj2).currentAccount);
                Boolean bool = Boolean.FALSE;
                f2.k(33, (TLRPC.ChatFull) obj, 0, bool, bool);
                return;
            case 1:
                by2 by2Var = (by2) obj2;
                by2Var.E = false;
                SharedPreferences.Editor edit = oj7.s1(by2Var.currentAccount).a4.edit();
                String str = ((TLRPC.TL_help_inviteText) obj).message;
                by2Var.y = str;
                edit.putString("invitelink", str);
                edit.putInt("invitelinktime", (int) (System.currentTimeMillis() / 1000));
                edit.commit();
                return;
            case 2:
                lt3 lt3Var = (lt3) obj2;
                TLObject tLObject = (TLObject) obj;
                kt3 kt3Var2 = lt3Var.P;
                kt3 kt3Var3 = lt3Var.O;
                kt3 kt3Var4 = lt3Var.N;
                kt3 kt3Var5 = lt3Var.M;
                kt3 kt3Var6 = lt3Var.L;
                kt3 kt3Var7 = lt3Var.K;
                lt3Var.F = false;
                lt3Var.getUserConfig().b0 = System.currentTimeMillis();
                lt3Var.getUserConfig().u(false);
                if (tLObject != null) {
                    TL_account.autoDownloadSettings autodownloadsettings = (TL_account.autoDownloadSettings) tLObject;
                    kt3Var7.d(autodownloadsettings.low);
                    kt3Var7.e = false;
                    kt3Var6.d(autodownloadsettings.medium);
                    kt3Var5.d(autodownloadsettings.high);
                    for (int i2 = 0; i2 < 3; i2++) {
                        if (i2 == 0) {
                            kt3Var = kt3Var4;
                        } else if (i2 == 1) {
                            kt3Var = kt3Var3;
                        } else {
                            kt3Var = kt3Var2;
                        }
                        if (kt3Var.a(kt3Var7)) {
                            kt3Var.d(autodownloadsettings.low);
                            kt3Var.e = false;
                        } else if (kt3Var.a(kt3Var6)) {
                            kt3Var.d(autodownloadsettings.medium);
                        } else if (kt3Var.a(kt3Var5)) {
                            kt3Var.d(autodownloadsettings.high);
                        }
                    }
                    SharedPreferences.Editor edit2 = oj7.s1(lt3Var.currentAccount).a4.edit();
                    edit2.putString("mobilePreset", kt3Var4.toString());
                    edit2.putString("wifiPreset", kt3Var3.toString());
                    edit2.putString("roamingPreset", kt3Var2.toString());
                    edit2.putString("preset0", kt3Var7.toString());
                    edit2.putString("preset1", kt3Var6.toString());
                    edit2.putString("preset2", kt3Var5.toString());
                    edit2.commit();
                    kt3Var7.toString();
                    kt3Var6.toString();
                    kt3Var5.toString();
                    lt3Var.g();
                    return;
                }
                return;
            case 3:
                lt3 lt3Var2 = (lt3) obj2;
                ArrayList arrayList = (ArrayList) obj;
                try {
                    SQLitePreparedStatement executeFast = lt3Var2.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE hash = ? AND id = ?");
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        executeFast.requery();
                        executeFast.bindInteger(1, ((db7) arrayList.get(i3)).F0().dc_id);
                        executeFast.bindLong(2, ((db7) arrayList.get(i3)).F0().id);
                        executeFast.step();
                        try {
                            xf4.H(lt3Var2.currentAccount);
                            xf4.O(((db7) arrayList.get(i3)).k, false, true).delete();
                        } catch (Exception e) {
                            cg4.g(e, true);
                        }
                    }
                    executeFast.dispose();
                    return;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    return;
                }
            case 4:
                oj7.s1(((h05) obj2).currentAccount).Z3(((TLRPC.TL_payments_paymentResult) obj).updates, false);
                return;
            case 5:
                oj7 oj7Var = (oj7) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                tga sendMessagesHelper = oj7Var.getSendMessagesHelper();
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
                            c.D(oj7Var.currentAccount).g.o(message.id, tL_messageActionWalletTonConnectRequest.session_id);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 6:
                ki6 D0 = ki6.D0();
                TLRPC.TL_langPackDifference tL_langPackDifference = ((TL_update.TL_updateLangPack) obj).difference;
                int i4 = ((oj7) obj2).currentAccount;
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
                ki6.D0().Z0(((oj7) obj2).currentAccount, ((TL_update.TL_updateLangPackTooLong) obj).lang_code, false, null);
                return;
            case 8:
                oj7 oj7Var2 = (oj7) obj2;
                TLRPC.TL_config tL_config = (TLRPC.TL_config) obj;
                oj7Var2.getDownloadController().s(false);
                oj7Var2.a3(true);
                oj7Var2.K(true);
                oj7Var2.F3 = true;
                oj7Var2.S2 = tL_config.megagroup_size_max;
                oj7Var2.Q2 = tL_config.chat_size_max;
                oj7Var2.T2 = tL_config.edit_time_limit;
                oj7Var2.U2 = tL_config.rating_e_decay;
                oj7Var2.Y2 = tL_config.stickers_recent_limit;
                oj7Var2.V2 = tL_config.revoke_time_limit;
                oj7Var2.W2 = tL_config.revoke_pm_time_limit;
                oj7Var2.X2 = tL_config.revoke_pm_inbox;
                oj7Var2.G3 = tL_config.fpnv_allowed;
                String str3 = tL_config.me_url_prefix;
                oj7Var2.P2 = str3;
                boolean z = tL_config.force_try_ipv6;
                if (str3.endsWith("/")) {
                    oj7Var2.P2 = zu2.l(1, 0, oj7Var2.P2);
                }
                boolean startsWith = oj7Var2.P2.startsWith("https://");
                String str4 = oj7Var2.P2;
                if (startsWith) {
                    oj7Var2.P2 = str4.substring(8);
                } else if (str4.startsWith("http://")) {
                    oj7Var2.P2 = oj7Var2.P2.substring(7);
                }
                oj7Var2.b3 = tL_config.call_receive_timeout_ms;
                oj7Var2.c3 = tL_config.call_ring_timeout_ms;
                oj7Var2.d3 = tL_config.call_connect_timeout_ms;
                oj7Var2.e3 = tL_config.call_packet_timeout_ms;
                oj7Var2.l3 = tL_config.message_length_max;
                oj7Var2.m3 = tL_config.caption_length_max;
                oj7Var2.o3 = tL_config.preload_featured_stickers;
                String str5 = tL_config.gif_search_username;
                if (str5 != null) {
                    oj7Var2.r3 = str5;
                }
                if (oj7Var2.s3 != null) {
                    oj7Var2.s3 = tL_config.img_search_username;
                }
                oj7Var2.n3 = tL_config.blocked_mode;
                oj7Var2.t3 = tL_config.dc_txt_domain_name;
                oj7Var2.u3 = tL_config.webfile_dc_id;
                String str6 = tL_config.suggested_lang_code;
                if (str6 != null) {
                    String str7 = oj7Var2.v3;
                    if (str7 != null && str7.equals(str6)) {
                        objArr = null;
                    } else {
                        objArr = 1;
                    }
                    oj7Var2.v3 = tL_config.suggested_lang_code;
                    if (objArr != null) {
                        ki6.D0().V0(oj7Var2.currentAccount, true);
                    }
                }
                gyb.k1(oj7Var2.currentAccount, false);
                gyb.C(false);
                if (tL_config.static_maps_provider == null) {
                    tL_config.static_maps_provider = "telegram";
                }
                oj7Var2.k3 = null;
                oj7Var2.h3 = 2;
                oj7Var2.i3 = 0;
                ss9.r(tL_config.static_maps_provider, new StringBuilder("map providers = "));
                String[] split = tL_config.static_maps_provider.split(",");
                for (int i5 = 0; i5 < split.length; i5++) {
                    String[] split2 = split[i5].split("\\+");
                    if (split2.length > 0) {
                        String[] split3 = split2[0].split(":");
                        if (split3.length > 0) {
                            if ("yandex".equals(split3[0])) {
                                if (i5 == 0) {
                                    if (split2.length > 1) {
                                        oj7Var2.h3 = 3;
                                    } else {
                                        oj7Var2.h3 = 1;
                                    }
                                }
                                oj7Var2.i3 |= 4;
                            } else if ("google".equals(split3[0])) {
                                if (i5 == 0 && split2.length > 1) {
                                    oj7Var2.h3 = 4;
                                }
                                oj7Var2.i3 |= 1;
                            } else if ("telegram".equals(split3[0])) {
                                if (i5 == 0) {
                                    oj7Var2.h3 = 2;
                                }
                                oj7Var2.i3 |= 2;
                            }
                            if (split3.length > 1) {
                                oj7Var2.k3 = split3[1];
                            }
                        }
                    }
                }
                SharedPreferences.Editor edit3 = oj7Var2.a4.edit();
                edit3.putBoolean("remoteConfigLoaded", oj7Var2.F3);
                edit3.putInt("maxGroupCount", oj7Var2.Q2);
                edit3.putInt("maxMegagroupCount", oj7Var2.S2);
                edit3.putInt("maxEditTime", oj7Var2.T2);
                edit3.putInt("ratingDecay", oj7Var2.U2);
                edit3.putInt("maxRecentGifsCount", oj7Var2.a3);
                edit3.putInt("maxRecentStickersCount", oj7Var2.Y2);
                edit3.putInt("maxFaveStickersCount", oj7Var2.Z2);
                edit3.putInt("callReceiveTimeout", oj7Var2.b3);
                edit3.putInt("callRingTimeout", oj7Var2.c3);
                edit3.putInt("callConnectTimeout", oj7Var2.d3);
                edit3.putInt("callPacketTimeout", oj7Var2.e3);
                edit3.putString("linkPrefix", oj7Var2.P2);
                edit3.putInt("maxFolderPinnedDialogsCountDefault", oj7Var2.f3);
                edit3.putInt("maxFolderPinnedDialogsCountPremium", oj7Var2.g3);
                edit3.putInt("maxMessageLength", oj7Var2.l3);
                edit3.putInt("maxCaptionLength", oj7Var2.m3);
                edit3.putBoolean("preloadFeaturedStickers", oj7Var2.o3);
                edit3.putInt("revokeTimeLimit", oj7Var2.V2);
                edit3.putInt("revokeTimePmLimit", oj7Var2.W2);
                edit3.putInt("mapProvider", oj7Var2.h3);
                String str8 = oj7Var2.k3;
                if (str8 != null) {
                    edit3.putString("pk", str8);
                } else {
                    edit3.remove("pk");
                }
                edit3.putBoolean("canRevokePmInbox", oj7Var2.X2);
                edit3.putBoolean("fpnvAllowed", oj7Var2.G3);
                edit3.putBoolean("blockedCountry", oj7Var2.n3);
                edit3.putString("gifSearchBot", oj7Var2.r3);
                edit3.putString("imageSearchBot", oj7Var2.s3);
                edit3.putString("dcDomainName2", oj7Var2.t3);
                edit3.putInt("webFileDatacenterId", oj7Var2.u3);
                edit3.putString("suggestedLangCode", oj7Var2.v3);
                edit3.putBoolean("forceTryIpV6", z);
                String str9 = tL_config.autologin_token;
                oj7Var2.C3 = str9;
                edit3.putString("autologinToken", str9);
                edit3.commit();
                oj7Var2.getConnectionsManager().setForceTryIpV6(z);
                ki6 D02 = ki6.D0();
                int i6 = oj7Var2.currentAccount;
                int i7 = tL_config.lang_pack_version;
                int i8 = tL_config.base_lang_pack_version;
                hi6 hi6Var = D02.B;
                if (hi6Var != null && (hi6Var.i() || D02.B.j())) {
                    if (D02.B.g()) {
                        int i9 = D02.B.i;
                        if (i9 < i8) {
                            cg4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is out of date, applying (local is " + i9 + ", remote is " + i8 + ")");
                            D02.P = true;
                            hi6 hi6Var2 = D02.B;
                            D02.f(hi6Var2, hi6Var2.e, false, i6, new zh6(D02, i6, (byte) 0));
                        } else {
                            cg4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is up to date (local is " + i9 + ", remote is " + i8 + ")");
                        }
                    }
                    int i10 = D02.B.h;
                    if (i10 < i7) {
                        cg4.b("LocaleController checkUpdateForCurrentRemoteLocale version is out of date, applying (local is " + i10 + ", remote is " + i7 + ")");
                        D02.P = true;
                        hi6 hi6Var3 = D02.B;
                        D02.f(hi6Var3, hi6Var3.c, false, i6, new zh6(D02, i6, (byte) 1));
                    } else {
                        cg4.b("LocaleController checkUpdateForCurrentRemoteLocale version is up to date (local is " + i10 + ", remote is " + i7 + ")");
                    }
                }
                oj7Var2.getNotificationCenter().k(181, new Object[0]);
                return;
            case 9:
                oj7 oj7Var3 = (oj7) obj2;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) obj;
                oj7Var3.k4(tL_messages_invitedUsers.updates.users, false);
                oj7Var3.d4(tL_messages_invitedUsers.updates.chats, false);
                ArrayList<TLRPC.Chat> arrayList2 = tL_messages_invitedUsers.updates.chats;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    oj7Var3.getNotificationCenter().k(31, Long.valueOf(tL_messages_invitedUsers.updates.chats.get(0).id));
                    dk.f(oj7Var3.currentAccount, tL_messages_invitedUsers.updates.chats.get(0), tL_messages_invitedUsers);
                    return;
                }
                oj7Var3.getNotificationCenter().k(32, new Object[0]);
                return;
            case 10:
                cm7 cm7Var = (cm7) obj2;
                db7 db7Var = (db7) obj;
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(db7Var.k.getObjectSize());
                    db7Var.k.serializeToStream(nativeByteBuffer);
                    if (db7Var.a == 2) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    if (db7Var.f) {
                        i |= 2;
                    }
                    SQLitePreparedStatement executeFast2 = cm7Var.b.executeFast("REPLACE INTO unread_push_messages VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                    executeFast2.requery();
                    executeFast2.bindLong(1, db7.B0(db7Var.k));
                    executeFast2.bindInteger(2, db7Var.f1());
                    executeFast2.bindLong(3, db7Var.k.random_id);
                    executeFast2.bindInteger(4, db7Var.k.date);
                    executeFast2.bindByteBuffer(5, nativeByteBuffer);
                    CharSequence charSequence = db7Var.v;
                    if (charSequence == null) {
                        executeFast2.bindNull(6);
                    } else {
                        executeFast2.bindString(6, charSequence.toString());
                    }
                    String str10 = db7Var.b;
                    if (str10 == null) {
                        executeFast2.bindNull(7);
                    } else {
                        executeFast2.bindString(7, str10);
                    }
                    String str11 = db7Var.c;
                    if (str11 == null) {
                        executeFast2.bindNull(8);
                    } else {
                        executeFast2.bindString(8, str11);
                    }
                    executeFast2.bindInteger(9, i);
                    executeFast2.bindLong(10, db7.c2(cm7Var.currentAccount, db7Var.k, false, false));
                    executeFast2.bindInteger(11, (db7Var.I ? 1 : 0) + (db7Var.J ? 1 : 0));
                    executeFast2.step();
                    nativeByteBuffer.reuse();
                    executeFast2.dispose();
                    return;
                } catch (Exception e3) {
                    cm7Var.p(e3, true);
                    return;
                }
            case 11:
                g7b.v(((tga) obj2).currentAccount, false).e0((ArrayList) obj);
                return;
            case 12:
                d9c d9cVar = (d9c) obj2;
                HashMap hashMap = (HashMap) obj;
                HashSet hashSet = new HashSet();
                for (bm7 bm7Var : hashMap.keySet()) {
                    int intValue = ((Integer) hashMap.get(bm7Var)).intValue();
                    TLRPC.TL_forumTopic f3 = d9cVar.f(-bm7Var.a, bm7Var.b);
                    if (f3 != null) {
                        f3.read_outbox_max_id = Math.max(f3.read_outbox_max_id, intValue);
                        hashSet.add(Long.valueOf(-bm7Var.a));
                        TLRPC.Message message2 = f3.topMessage;
                        if (message2 != null && f3.read_outbox_max_id >= message2.id) {
                            message2.unread = false;
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    uv7.f(d9cVar.currentAccount).k(325, (Long) it.next(), Boolean.TRUE);
                }
                return;
            case 13:
                d9c d9cVar2 = (d9c) obj2;
                List list2 = (List) obj;
                wo6 wo6Var = d9cVar2.e;
                HashSet hashSet2 = new HashSet();
                wo6 wo6Var2 = null;
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    a9c a9cVar = (a9c) list2.get(i11);
                    if (a9cVar.i) {
                        if (wo6Var2 == null) {
                            wo6Var2 = new wo6();
                        }
                        ArrayList arrayList3 = (ArrayList) wo6Var2.f(a9cVar.b);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            wo6Var2.k(a9cVar.b, arrayList3);
                        }
                        TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                        if (bf2.o0(d9cVar2.currentAccount, a9cVar.b)) {
                            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                            tL_forumTopic.from_id = tL_peerUser;
                            tL_peerUser.user_id = a9cVar.c;
                        } else {
                            tL_forumTopic.id = (int) a9cVar.c;
                        }
                        arrayList3.add(tL_forumTopic);
                    } else {
                        TLRPC.TL_forumTopic f4 = d9cVar2.f(-a9cVar.b, a9cVar.c);
                        if (f4 != null) {
                            if (a9cVar.j) {
                                int i12 = a9cVar.e;
                                if (i12 >= 0) {
                                    f4.unread_count = i12;
                                }
                                int i13 = a9cVar.d;
                                if (i13 >= 0) {
                                    f4.unread_mentions_count = i13;
                                }
                            } else {
                                wo6Var.l(d9c.p(f4.top_message, -a9cVar.b));
                                f4.topMessage = a9cVar.g;
                                f4.groupedMessages = a9cVar.h;
                                int i14 = a9cVar.f;
                                f4.top_message = i14;
                                f4.unread_count = a9cVar.e;
                                f4.unread_mentions_count = a9cVar.d;
                                wo6Var.k(d9c.p(i14, -a9cVar.b), f4);
                            }
                            int i15 = a9cVar.a;
                            if (i15 > 0) {
                                f4.totalMessagesCount = i15;
                            }
                            hashSet2.add(Long.valueOf(-a9cVar.b));
                        }
                        if (f4 != null && a9cVar.k) {
                            f4.totalMessagesCount = 0;
                            d9cVar2.k(a9cVar.b, a9cVar.c);
                        }
                    }
                }
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    d9cVar2.y(((Long) it2.next()).longValue(), true);
                }
                if (wo6Var2 != null) {
                    for (int i16 = 0; i16 < wo6Var2.m(); i16++) {
                        d9cVar2.v(-wo6Var2.j(i16), (ArrayList) wo6Var2.n(i16), null);
                    }
                    return;
                }
                return;
            case 14:
                d9c d9cVar3 = (d9c) obj2;
                e eVar = (e) obj;
                d9cVar3.getClass();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
                String M0 = ki6.M0(2131748696, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = ki6.a0(null, null, 2131748666, Integer.valueOf(oj7.s1(d9cVar3.currentAccount).n4.y1.f()));
                alertDialog$Builder.j(ki6.M0(2131747473, null), null);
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
                boolean canScrollVertically = ((m7a) obj).canScrollVertically(-1);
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
                il8 il8Var = (il8) obj;
                if (((boolean[]) obj2)[0]) {
                    il8Var.run();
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
