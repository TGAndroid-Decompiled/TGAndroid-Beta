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
public final class ff2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public ff2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        xq3 xq3Var;
        Object[] objArr;
        int i;
        Exception runtimeException;
        byte b = this.a;
        float f = 0.0f;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                lq7 f2 = lq7.f(((kf2) obj2).currentAccount);
                Boolean bool = Boolean.FALSE;
                f2.k(31, (TLRPC.ChatFull) obj, 0, bool, bool);
                return;
            case 1:
                wv2 wv2Var = (wv2) obj2;
                wv2Var.E = false;
                SharedPreferences.Editor edit = ef7.s1(wv2Var.currentAccount).Y3.edit();
                String str = ((TLRPC.TL_help_inviteText) obj).message;
                wv2Var.y = str;
                edit.putString("invitelink", str);
                edit.putInt("invitelinktime", (int) (System.currentTimeMillis() / 1000));
                edit.commit();
                return;
            case 2:
                yq3 yq3Var = (yq3) obj2;
                TLObject tLObject = (TLObject) obj;
                xq3 xq3Var2 = yq3Var.P;
                xq3 xq3Var3 = yq3Var.O;
                xq3 xq3Var4 = yq3Var.N;
                xq3 xq3Var5 = yq3Var.M;
                xq3 xq3Var6 = yq3Var.L;
                xq3 xq3Var7 = yq3Var.K;
                yq3Var.F = false;
                yq3Var.getUserConfig().b0 = System.currentTimeMillis();
                yq3Var.getUserConfig().u(false);
                if (tLObject != null) {
                    TL_account.autoDownloadSettings autodownloadsettings = (TL_account.autoDownloadSettings) tLObject;
                    xq3Var7.d(autodownloadsettings.low);
                    xq3Var7.e = false;
                    xq3Var6.d(autodownloadsettings.medium);
                    xq3Var5.d(autodownloadsettings.high);
                    for (int i2 = 0; i2 < 3; i2++) {
                        if (i2 == 0) {
                            xq3Var = xq3Var4;
                        } else if (i2 == 1) {
                            xq3Var = xq3Var3;
                        } else {
                            xq3Var = xq3Var2;
                        }
                        if (xq3Var.a(xq3Var7)) {
                            xq3Var.d(autodownloadsettings.low);
                            xq3Var.e = false;
                        } else if (xq3Var.a(xq3Var6)) {
                            xq3Var.d(autodownloadsettings.medium);
                        } else if (xq3Var.a(xq3Var5)) {
                            xq3Var.d(autodownloadsettings.high);
                        }
                    }
                    SharedPreferences.Editor edit2 = ef7.s1(yq3Var.currentAccount).Y3.edit();
                    edit2.putString("mobilePreset", xq3Var4.toString());
                    edit2.putString("wifiPreset", xq3Var3.toString());
                    edit2.putString("roamingPreset", xq3Var2.toString());
                    edit2.putString("preset0", xq3Var7.toString());
                    edit2.putString("preset1", xq3Var6.toString());
                    edit2.putString("preset2", xq3Var5.toString());
                    edit2.commit();
                    xq3Var7.toString();
                    xq3Var6.toString();
                    xq3Var5.toString();
                    yq3Var.g();
                    return;
                }
                return;
            case 3:
                yq3 yq3Var2 = (yq3) obj2;
                ArrayList arrayList = (ArrayList) obj;
                try {
                    SQLitePreparedStatement executeFast = yq3Var2.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE hash = ? AND id = ?");
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        executeFast.requery();
                        executeFast.bindInteger(1, ((a77) arrayList.get(i3)).F0().dc_id);
                        executeFast.bindLong(2, ((a77) arrayList.get(i3)).F0().id);
                        executeFast.step();
                        try {
                            zc4.H(yq3Var2.currentAccount);
                            zc4.N(((a77) arrayList.get(i3)).k, false, true).delete();
                        } catch (Exception e) {
                            ed4.g(e, true);
                        }
                    }
                    executeFast.dispose();
                    return;
                } catch (Exception e2) {
                    ed4.g(e2, true);
                    return;
                }
            case 4:
                ef7.s1(((gx4) obj2).currentAccount).Y3(((TLRPC.TL_payments_paymentResult) obj).updates, false);
                return;
            case 5:
                ef7 ef7Var = (ef7) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                kba sendMessagesHelper = ef7Var.getSendMessagesHelper();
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
                            c.D(ef7Var.currentAccount).g.o(message.id, tL_messageActionWalletTonConnectRequest.session_id);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 6:
                xd6 D0 = xd6.D0();
                TLRPC.TL_langPackDifference tL_langPackDifference = ((TL_update.TL_updateLangPack) obj).difference;
                int i4 = ((ef7) obj2).currentAccount;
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
                xd6.D0().Z0(((ef7) obj2).currentAccount, ((TL_update.TL_updateLangPackTooLong) obj).lang_code, false, null);
                return;
            case 8:
                ef7 ef7Var2 = (ef7) obj2;
                TLRPC.TL_config tL_config = (TLRPC.TL_config) obj;
                ef7Var2.getDownloadController().s(false);
                ef7Var2.a3(true);
                ef7Var2.K(true);
                ef7Var2.D3 = true;
                ef7Var2.Q2 = tL_config.megagroup_size_max;
                ef7Var2.O2 = tL_config.chat_size_max;
                ef7Var2.R2 = tL_config.edit_time_limit;
                ef7Var2.S2 = tL_config.rating_e_decay;
                ef7Var2.W2 = tL_config.stickers_recent_limit;
                ef7Var2.T2 = tL_config.revoke_time_limit;
                ef7Var2.U2 = tL_config.revoke_pm_time_limit;
                ef7Var2.V2 = tL_config.revoke_pm_inbox;
                ef7Var2.E3 = tL_config.fpnv_allowed;
                String str3 = tL_config.me_url_prefix;
                ef7Var2.N2 = str3;
                boolean z = tL_config.force_try_ipv6;
                if (str3.endsWith("/")) {
                    ef7Var2.N2 = ls2.m(1, 0, ef7Var2.N2);
                }
                boolean startsWith = ef7Var2.N2.startsWith("https://");
                String str4 = ef7Var2.N2;
                if (startsWith) {
                    ef7Var2.N2 = str4.substring(8);
                } else if (str4.startsWith("http://")) {
                    ef7Var2.N2 = ef7Var2.N2.substring(7);
                }
                ef7Var2.Z2 = tL_config.call_receive_timeout_ms;
                ef7Var2.a3 = tL_config.call_ring_timeout_ms;
                ef7Var2.b3 = tL_config.call_connect_timeout_ms;
                ef7Var2.c3 = tL_config.call_packet_timeout_ms;
                ef7Var2.j3 = tL_config.message_length_max;
                ef7Var2.k3 = tL_config.caption_length_max;
                ef7Var2.m3 = tL_config.preload_featured_stickers;
                String str5 = tL_config.gif_search_username;
                if (str5 != null) {
                    ef7Var2.p3 = str5;
                }
                if (ef7Var2.q3 != null) {
                    ef7Var2.q3 = tL_config.img_search_username;
                }
                ef7Var2.l3 = tL_config.blocked_mode;
                ef7Var2.r3 = tL_config.dc_txt_domain_name;
                ef7Var2.s3 = tL_config.webfile_dc_id;
                String str6 = tL_config.suggested_lang_code;
                if (str6 != null) {
                    String str7 = ef7Var2.t3;
                    if (str7 != null && str7.equals(str6)) {
                        objArr = null;
                    } else {
                        objArr = 1;
                    }
                    ef7Var2.t3 = tL_config.suggested_lang_code;
                    if (objArr != null) {
                        xd6.D0().V0(ef7Var2.currentAccount, true);
                    }
                }
                xrb.k1(ef7Var2.currentAccount, false);
                xrb.F(false);
                if (tL_config.static_maps_provider == null) {
                    tL_config.static_maps_provider = "telegram";
                }
                ef7Var2.i3 = null;
                ef7Var2.f3 = 2;
                ef7Var2.g3 = 0;
                jl9.r(tL_config.static_maps_provider, new StringBuilder("map providers = "));
                String[] split = tL_config.static_maps_provider.split(",");
                for (int i5 = 0; i5 < split.length; i5++) {
                    String[] split2 = split[i5].split("\\+");
                    if (split2.length > 0) {
                        String[] split3 = split2[0].split(":");
                        if (split3.length > 0) {
                            if ("yandex".equals(split3[0])) {
                                if (i5 == 0) {
                                    if (split2.length > 1) {
                                        ef7Var2.f3 = 3;
                                    } else {
                                        ef7Var2.f3 = 1;
                                    }
                                }
                                ef7Var2.g3 |= 4;
                            } else if ("google".equals(split3[0])) {
                                if (i5 == 0 && split2.length > 1) {
                                    ef7Var2.f3 = 4;
                                }
                                ef7Var2.g3 |= 1;
                            } else if ("telegram".equals(split3[0])) {
                                if (i5 == 0) {
                                    ef7Var2.f3 = 2;
                                }
                                ef7Var2.g3 |= 2;
                            }
                            if (split3.length > 1) {
                                ef7Var2.i3 = split3[1];
                            }
                        }
                    }
                }
                SharedPreferences.Editor edit3 = ef7Var2.Y3.edit();
                edit3.putBoolean("remoteConfigLoaded", ef7Var2.D3);
                edit3.putInt("maxGroupCount", ef7Var2.O2);
                edit3.putInt("maxMegagroupCount", ef7Var2.Q2);
                edit3.putInt("maxEditTime", ef7Var2.R2);
                edit3.putInt("ratingDecay", ef7Var2.S2);
                edit3.putInt("maxRecentGifsCount", ef7Var2.Y2);
                edit3.putInt("maxRecentStickersCount", ef7Var2.W2);
                edit3.putInt("maxFaveStickersCount", ef7Var2.X2);
                edit3.putInt("callReceiveTimeout", ef7Var2.Z2);
                edit3.putInt("callRingTimeout", ef7Var2.a3);
                edit3.putInt("callConnectTimeout", ef7Var2.b3);
                edit3.putInt("callPacketTimeout", ef7Var2.c3);
                edit3.putString("linkPrefix", ef7Var2.N2);
                edit3.putInt("maxFolderPinnedDialogsCountDefault", ef7Var2.d3);
                edit3.putInt("maxFolderPinnedDialogsCountPremium", ef7Var2.e3);
                edit3.putInt("maxMessageLength", ef7Var2.j3);
                edit3.putInt("maxCaptionLength", ef7Var2.k3);
                edit3.putBoolean("preloadFeaturedStickers", ef7Var2.m3);
                edit3.putInt("revokeTimeLimit", ef7Var2.T2);
                edit3.putInt("revokeTimePmLimit", ef7Var2.U2);
                edit3.putInt("mapProvider", ef7Var2.f3);
                String str8 = ef7Var2.i3;
                if (str8 != null) {
                    edit3.putString("pk", str8);
                } else {
                    edit3.remove("pk");
                }
                edit3.putBoolean("canRevokePmInbox", ef7Var2.V2);
                edit3.putBoolean("fpnvAllowed", ef7Var2.E3);
                edit3.putBoolean("blockedCountry", ef7Var2.l3);
                edit3.putString("gifSearchBot", ef7Var2.p3);
                edit3.putString("imageSearchBot", ef7Var2.q3);
                edit3.putString("dcDomainName2", ef7Var2.r3);
                edit3.putInt("webFileDatacenterId", ef7Var2.s3);
                edit3.putString("suggestedLangCode", ef7Var2.t3);
                edit3.putBoolean("forceTryIpV6", z);
                String str9 = tL_config.autologin_token;
                ef7Var2.A3 = str9;
                edit3.putString("autologinToken", str9);
                edit3.commit();
                ef7Var2.getConnectionsManager().setForceTryIpV6(z);
                xd6 D02 = xd6.D0();
                int i6 = ef7Var2.currentAccount;
                int i7 = tL_config.lang_pack_version;
                int i8 = tL_config.base_lang_pack_version;
                ud6 ud6Var = D02.B;
                if (ud6Var != null && (ud6Var.i() || D02.B.j())) {
                    if (D02.B.g()) {
                        int i9 = D02.B.i;
                        if (i9 < i8) {
                            ed4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is out of date, applying (local is " + i9 + ", remote is " + i8 + ")");
                            D02.P = true;
                            ud6 ud6Var2 = D02.B;
                            D02.f(ud6Var2, ud6Var2.e, false, i6, new md6(D02, i6, (byte) 0));
                        } else {
                            ed4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is up to date (local is " + i9 + ", remote is " + i8 + ")");
                        }
                    }
                    int i10 = D02.B.h;
                    if (i10 < i7) {
                        ed4.b("LocaleController checkUpdateForCurrentRemoteLocale version is out of date, applying (local is " + i10 + ", remote is " + i7 + ")");
                        D02.P = true;
                        ud6 ud6Var3 = D02.B;
                        D02.f(ud6Var3, ud6Var3.c, false, i6, new md6(D02, i6, (byte) 1));
                    } else {
                        ed4.b("LocaleController checkUpdateForCurrentRemoteLocale version is up to date (local is " + i10 + ", remote is " + i7 + ")");
                    }
                }
                ef7Var2.getNotificationCenter().k(179, new Object[0]);
                return;
            case 9:
                ef7 ef7Var3 = (ef7) obj2;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) obj;
                ef7Var3.j4(tL_messages_invitedUsers.updates.users, false);
                ef7Var3.c4(tL_messages_invitedUsers.updates.chats, false);
                ArrayList<TLRPC.Chat> arrayList2 = tL_messages_invitedUsers.updates.chats;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    ef7Var3.getNotificationCenter().k(29, Long.valueOf(tL_messages_invitedUsers.updates.chats.get(0).id));
                    jj.f(ef7Var3.currentAccount, tL_messages_invitedUsers.updates.chats.get(0), tL_messages_invitedUsers);
                    return;
                }
                ef7Var3.getNotificationCenter().k(30, new Object[0]);
                return;
            case 10:
                uh7 uh7Var = (uh7) obj2;
                a77 a77Var = (a77) obj;
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(a77Var.k.getObjectSize());
                    a77Var.k.serializeToStream(nativeByteBuffer);
                    if (a77Var.a == 2) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    if (a77Var.f) {
                        i |= 2;
                    }
                    SQLitePreparedStatement executeFast2 = uh7Var.b.executeFast("REPLACE INTO unread_push_messages VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                    executeFast2.requery();
                    executeFast2.bindLong(1, a77.B0(a77Var.k));
                    executeFast2.bindInteger(2, a77Var.e1());
                    executeFast2.bindLong(3, a77Var.k.random_id);
                    executeFast2.bindInteger(4, a77Var.k.date);
                    executeFast2.bindByteBuffer(5, nativeByteBuffer);
                    CharSequence charSequence = a77Var.v;
                    if (charSequence == null) {
                        executeFast2.bindNull(6);
                    } else {
                        executeFast2.bindString(6, charSequence.toString());
                    }
                    String str10 = a77Var.b;
                    if (str10 == null) {
                        executeFast2.bindNull(7);
                    } else {
                        executeFast2.bindString(7, str10);
                    }
                    String str11 = a77Var.c;
                    if (str11 == null) {
                        executeFast2.bindNull(8);
                    } else {
                        executeFast2.bindString(8, str11);
                    }
                    executeFast2.bindInteger(9, i);
                    executeFast2.bindLong(10, a77.b2(uh7Var.currentAccount, a77Var.k, false, false));
                    executeFast2.bindInteger(11, (a77Var.I ? 1 : 0) + (a77Var.J ? 1 : 0));
                    executeFast2.step();
                    nativeByteBuffer.reuse();
                    executeFast2.dispose();
                    return;
                } catch (Exception e3) {
                    uh7Var.p(e3, true);
                    return;
                }
            case 11:
                e1b.v(((kba) obj2).currentAccount, false).e0((ArrayList) obj);
                return;
            case 12:
                p2c p2cVar = (p2c) obj2;
                HashMap hashMap = (HashMap) obj;
                HashSet hashSet = new HashSet();
                for (th7 th7Var : hashMap.keySet()) {
                    int intValue = ((Integer) hashMap.get(th7Var)).intValue();
                    TLRPC.TL_forumTopic f3 = p2cVar.f(-th7Var.a, th7Var.b);
                    if (f3 != null) {
                        f3.read_outbox_max_id = Math.max(f3.read_outbox_max_id, intValue);
                        hashSet.add(Long.valueOf(-th7Var.a));
                        TLRPC.Message message2 = f3.topMessage;
                        if (message2 != null && f3.read_outbox_max_id >= message2.id) {
                            message2.unread = false;
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    lq7.f(p2cVar.currentAccount).k(323, (Long) it.next(), Boolean.TRUE);
                }
                return;
            case 13:
                p2c p2cVar2 = (p2c) obj2;
                List list2 = (List) obj;
                ik6 ik6Var = p2cVar2.e;
                HashSet hashSet2 = new HashSet();
                ik6 ik6Var2 = null;
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    m2c m2cVar = (m2c) list2.get(i11);
                    if (m2cVar.i) {
                        if (ik6Var2 == null) {
                            ik6Var2 = new ik6();
                        }
                        ArrayList arrayList3 = (ArrayList) ik6Var2.f(m2cVar.b);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            ik6Var2.k(m2cVar.b, arrayList3);
                        }
                        TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                        if (gd2.o0(p2cVar2.currentAccount, m2cVar.b)) {
                            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                            tL_forumTopic.from_id = tL_peerUser;
                            tL_peerUser.user_id = m2cVar.c;
                        } else {
                            tL_forumTopic.id = (int) m2cVar.c;
                        }
                        arrayList3.add(tL_forumTopic);
                    } else {
                        TLRPC.TL_forumTopic f4 = p2cVar2.f(-m2cVar.b, m2cVar.c);
                        if (f4 != null) {
                            if (m2cVar.j) {
                                int i12 = m2cVar.e;
                                if (i12 >= 0) {
                                    f4.unread_count = i12;
                                }
                                int i13 = m2cVar.d;
                                if (i13 >= 0) {
                                    f4.unread_mentions_count = i13;
                                }
                            } else {
                                ik6Var.l(p2c.p(f4.top_message, -m2cVar.b));
                                f4.topMessage = m2cVar.g;
                                f4.groupedMessages = m2cVar.h;
                                int i14 = m2cVar.f;
                                f4.top_message = i14;
                                f4.unread_count = m2cVar.e;
                                f4.unread_mentions_count = m2cVar.d;
                                ik6Var.k(p2c.p(i14, -m2cVar.b), f4);
                            }
                            int i15 = m2cVar.a;
                            if (i15 > 0) {
                                f4.totalMessagesCount = i15;
                            }
                            hashSet2.add(Long.valueOf(-m2cVar.b));
                        }
                        if (f4 != null && m2cVar.k) {
                            f4.totalMessagesCount = 0;
                            p2cVar2.k(m2cVar.b, m2cVar.c);
                        }
                    }
                }
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    p2cVar2.y(((Long) it2.next()).longValue(), true);
                }
                if (ik6Var2 != null) {
                    for (int i16 = 0; i16 < ik6Var2.m(); i16++) {
                        p2cVar2.v(-ik6Var2.j(i16), (ArrayList) ik6Var2.n(i16), null);
                    }
                    return;
                }
                return;
            case 14:
                p2c p2cVar3 = (p2c) obj2;
                e eVar = (e) obj;
                p2cVar3.getClass();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
                String M0 = xd6.M0(2131748724, null);
                id idVar = alertDialog$Builder.a;
                idVar.S = M0;
                idVar.U = xd6.a0(null, null, 2131748694, Integer.valueOf(ef7.s1(p2cVar3.currentAccount).l4.y1.f()));
                alertDialog$Builder.j(xd6.M0(2131747550, null), null);
                eVar.showDialog(idVar);
                return;
            case 15:
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) obj;
                jc jcVar = ((b1) obj2).r2;
                jcVar.b.remove(tL_aiComposeTone);
                jcVar.d();
                jcVar.c();
                TL_aicompose.saveTone savetone = new TL_aicompose.saveTone();
                savetone.tone = TL_aicompose.InputAiComposeTone.from(tL_aiComposeTone);
                savetone.unsave = true;
                ConnectionsManager.getInstance(jcVar.a).sendRequest(savetone, null);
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
                boolean canScrollVertically = ((f2a) obj).canScrollVertically(-1);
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
                    aVar.G1.setInterpolator(v43.h);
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
                    aVar2.G1.setInterpolator(v43.h);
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
                        ccVar.b0 = ccVar.D0();
                        ccVar.a0 = null;
                    } else {
                        TL_payments.starRefProgram starrefprogram2 = new TL_payments.starRefProgram();
                        ccVar.a0 = starrefprogram2;
                        TL_payments.starRefProgram starrefprogram3 = ccVar.b0;
                        starrefprogram2.commission_permille = starrefprogram3.commission_permille;
                        starrefprogram2.duration_months = starrefprogram3.duration_months;
                    }
                }
                ccVar.J0(true);
                return;
            case 23:
                hk8 hk8Var = (hk8) obj;
                if (((boolean[]) obj2)[0]) {
                    hk8Var.run();
                    return;
                }
                return;
            case 24:
                ((hs) obj2).b0((TLRPC.TL_messages_archivedStickers) obj);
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
                ((yr2) obj).e();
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
