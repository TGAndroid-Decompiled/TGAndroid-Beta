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
import org.telegram.tlgen.TLMethod_aicompose_saveTone;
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
        nt3 nt3Var;
        Object[] objArr;
        int i;
        byte b = this.a;
        float f = 0.0f;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                xw7 f2 = xw7.f(((hh2) obj2).currentAccount);
                Boolean bool = Boolean.FALSE;
                f2.k(33, (TLRPC.ChatFull) obj, 0, bool, bool);
                return;
            case 1:
                yx2 yx2Var = (yx2) obj2;
                yx2Var.E = false;
                SharedPreferences.Editor edit = pk7.u1(yx2Var.currentAccount).a4.edit();
                String str = ((TLRPC.TL_help_inviteText) obj).message;
                yx2Var.y = str;
                edit.putString("invitelink", str);
                edit.putInt("invitelinktime", (int) (System.currentTimeMillis() / 1000));
                edit.commit();
                return;
            case 2:
                ot3 ot3Var = (ot3) obj2;
                TLObject tLObject = (TLObject) obj;
                nt3 nt3Var2 = ot3Var.P;
                nt3 nt3Var3 = ot3Var.O;
                nt3 nt3Var4 = ot3Var.N;
                nt3 nt3Var5 = ot3Var.M;
                nt3 nt3Var6 = ot3Var.L;
                nt3 nt3Var7 = ot3Var.K;
                ot3Var.F = false;
                ot3Var.getUserConfig().b0 = System.currentTimeMillis();
                ot3Var.getUserConfig().u(false);
                if (tLObject != null) {
                    TL_account.autoDownloadSettings autodownloadsettings = (TL_account.autoDownloadSettings) tLObject;
                    nt3Var7.d(autodownloadsettings.low);
                    nt3Var7.e = false;
                    nt3Var6.d(autodownloadsettings.medium);
                    nt3Var5.d(autodownloadsettings.high);
                    for (int i2 = 0; i2 < 3; i2++) {
                        if (i2 == 0) {
                            nt3Var = nt3Var4;
                        } else if (i2 == 1) {
                            nt3Var = nt3Var3;
                        } else {
                            nt3Var = nt3Var2;
                        }
                        if (nt3Var.a(nt3Var7)) {
                            nt3Var.d(autodownloadsettings.low);
                            nt3Var.e = false;
                        } else if (nt3Var.a(nt3Var6)) {
                            nt3Var.d(autodownloadsettings.medium);
                        } else if (nt3Var.a(nt3Var5)) {
                            nt3Var.d(autodownloadsettings.high);
                        }
                    }
                    SharedPreferences.Editor edit2 = pk7.u1(ot3Var.currentAccount).a4.edit();
                    edit2.putString("mobilePreset", nt3Var4.toString());
                    edit2.putString("wifiPreset", nt3Var3.toString());
                    edit2.putString("roamingPreset", nt3Var2.toString());
                    edit2.putString("preset0", nt3Var7.toString());
                    edit2.putString("preset1", nt3Var6.toString());
                    edit2.putString("preset2", nt3Var5.toString());
                    edit2.commit();
                    nt3Var7.toString();
                    nt3Var6.toString();
                    nt3Var5.toString();
                    ot3Var.g();
                    return;
                }
                return;
            case 3:
                ot3 ot3Var2 = (ot3) obj2;
                ArrayList arrayList = (ArrayList) obj;
                try {
                    SQLitePreparedStatement executeFast = ot3Var2.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE hash = ? AND id = ?");
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        executeFast.requery();
                        executeFast.bindInteger(1, ((fc7) arrayList.get(i3)).I0().dc_id);
                        executeFast.bindLong(2, ((fc7) arrayList.get(i3)).I0().id);
                        executeFast.step();
                        try {
                            uf4.I(ot3Var2.currentAccount);
                            uf4.P(((fc7) arrayList.get(i3)).k, false, true).delete();
                        } catch (Exception e) {
                            zf4.g(e, true);
                        }
                    }
                    executeFast.dispose();
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
            case 4:
                pk7.u1(((l05) obj2).currentAccount).b4(((TLRPC.TL_payments_paymentResult) obj).updates, false);
                return;
            case 5:
                pk7 pk7Var = (pk7) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                pia sendMessagesHelper = pk7Var.getSendMessagesHelper();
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
                            c.F(pk7Var.currentAccount).g.o(message.id, tL_messageActionWalletTonConnectRequest.session_id);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 6:
                wi6 D0 = wi6.D0();
                TLRPC.TL_langPackDifference tL_langPackDifference = ((TL_update.TL_updateLangPack) obj).difference;
                int i4 = ((pk7) obj2).currentAccount;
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
                wi6.D0().Z0(((pk7) obj2).currentAccount, ((TL_update.TL_updateLangPackTooLong) obj).lang_code, false, null);
                return;
            case 8:
                pk7 pk7Var2 = (pk7) obj2;
                TLRPC.TL_config tL_config = (TLRPC.TL_config) obj;
                pk7Var2.getDownloadController().s(false);
                pk7Var2.b3(true);
                pk7Var2.K(true);
                pk7Var2.F3 = true;
                pk7Var2.S2 = tL_config.megagroup_size_max;
                pk7Var2.Q2 = tL_config.chat_size_max;
                pk7Var2.T2 = tL_config.edit_time_limit;
                pk7Var2.U2 = tL_config.rating_e_decay;
                pk7Var2.Y2 = tL_config.stickers_recent_limit;
                pk7Var2.V2 = tL_config.revoke_time_limit;
                pk7Var2.W2 = tL_config.revoke_pm_time_limit;
                pk7Var2.X2 = tL_config.revoke_pm_inbox;
                pk7Var2.G3 = tL_config.fpnv_allowed;
                String str3 = tL_config.me_url_prefix;
                pk7Var2.P2 = str3;
                boolean z = tL_config.force_try_ipv6;
                if (str3.endsWith("/")) {
                    pk7Var2.P2 = xu2.l(1, 0, pk7Var2.P2);
                }
                boolean startsWith = pk7Var2.P2.startsWith("https://");
                String str4 = pk7Var2.P2;
                if (startsWith) {
                    pk7Var2.P2 = str4.substring(8);
                } else if (str4.startsWith("http://")) {
                    pk7Var2.P2 = pk7Var2.P2.substring(7);
                }
                pk7Var2.b3 = tL_config.call_receive_timeout_ms;
                pk7Var2.c3 = tL_config.call_ring_timeout_ms;
                pk7Var2.d3 = tL_config.call_connect_timeout_ms;
                pk7Var2.e3 = tL_config.call_packet_timeout_ms;
                pk7Var2.l3 = tL_config.message_length_max;
                pk7Var2.m3 = tL_config.caption_length_max;
                pk7Var2.o3 = tL_config.preload_featured_stickers;
                String str5 = tL_config.gif_search_username;
                if (str5 != null) {
                    pk7Var2.r3 = str5;
                }
                if (pk7Var2.s3 != null) {
                    pk7Var2.s3 = tL_config.img_search_username;
                }
                pk7Var2.n3 = tL_config.blocked_mode;
                pk7Var2.t3 = tL_config.dc_txt_domain_name;
                pk7Var2.u3 = tL_config.webfile_dc_id;
                String str6 = tL_config.suggested_lang_code;
                if (str6 != null) {
                    String str7 = pk7Var2.v3;
                    if (str7 != null && str7.equals(str6)) {
                        objArr = null;
                    } else {
                        objArr = 1;
                    }
                    pk7Var2.v3 = tL_config.suggested_lang_code;
                    if (objArr != null) {
                        wi6.D0().V0(pk7Var2.currentAccount, true);
                    }
                }
                p0c.k1(pk7Var2.currentAccount, false);
                p0c.C(false);
                if (tL_config.static_maps_provider == null) {
                    tL_config.static_maps_provider = "telegram";
                }
                pk7Var2.k3 = null;
                pk7Var2.h3 = 2;
                pk7Var2.i3 = 0;
                nu9.s(tL_config.static_maps_provider, new StringBuilder("map providers = "));
                String[] split = tL_config.static_maps_provider.split(",");
                for (int i5 = 0; i5 < split.length; i5++) {
                    String[] split2 = split[i5].split("\\+");
                    if (split2.length > 0) {
                        String[] split3 = split2[0].split(":");
                        if (split3.length > 0) {
                            if ("yandex".equals(split3[0])) {
                                if (i5 == 0) {
                                    if (split2.length > 1) {
                                        pk7Var2.h3 = 3;
                                    } else {
                                        pk7Var2.h3 = 1;
                                    }
                                }
                                pk7Var2.i3 |= 4;
                            } else if ("google".equals(split3[0])) {
                                if (i5 == 0 && split2.length > 1) {
                                    pk7Var2.h3 = 4;
                                }
                                pk7Var2.i3 |= 1;
                            } else if ("telegram".equals(split3[0])) {
                                if (i5 == 0) {
                                    pk7Var2.h3 = 2;
                                }
                                pk7Var2.i3 |= 2;
                            }
                            if (split3.length > 1) {
                                pk7Var2.k3 = split3[1];
                            }
                        }
                    }
                }
                SharedPreferences.Editor edit3 = pk7Var2.a4.edit();
                edit3.putBoolean("remoteConfigLoaded", pk7Var2.F3);
                edit3.putInt("maxGroupCount", pk7Var2.Q2);
                edit3.putInt("maxMegagroupCount", pk7Var2.S2);
                edit3.putInt("maxEditTime", pk7Var2.T2);
                edit3.putInt("ratingDecay", pk7Var2.U2);
                edit3.putInt("maxRecentGifsCount", pk7Var2.a3);
                edit3.putInt("maxRecentStickersCount", pk7Var2.Y2);
                edit3.putInt("maxFaveStickersCount", pk7Var2.Z2);
                edit3.putInt("callReceiveTimeout", pk7Var2.b3);
                edit3.putInt("callRingTimeout", pk7Var2.c3);
                edit3.putInt("callConnectTimeout", pk7Var2.d3);
                edit3.putInt("callPacketTimeout", pk7Var2.e3);
                edit3.putString("linkPrefix", pk7Var2.P2);
                edit3.putInt("maxFolderPinnedDialogsCountDefault", pk7Var2.f3);
                edit3.putInt("maxFolderPinnedDialogsCountPremium", pk7Var2.g3);
                edit3.putInt("maxMessageLength", pk7Var2.l3);
                edit3.putInt("maxCaptionLength", pk7Var2.m3);
                edit3.putBoolean("preloadFeaturedStickers", pk7Var2.o3);
                edit3.putInt("revokeTimeLimit", pk7Var2.V2);
                edit3.putInt("revokeTimePmLimit", pk7Var2.W2);
                edit3.putInt("mapProvider", pk7Var2.h3);
                String str8 = pk7Var2.k3;
                if (str8 != null) {
                    edit3.putString("pk", str8);
                } else {
                    edit3.remove("pk");
                }
                edit3.putBoolean("canRevokePmInbox", pk7Var2.X2);
                edit3.putBoolean("fpnvAllowed", pk7Var2.G3);
                edit3.putBoolean("blockedCountry", pk7Var2.n3);
                edit3.putString("gifSearchBot", pk7Var2.r3);
                edit3.putString("imageSearchBot", pk7Var2.s3);
                edit3.putString("dcDomainName2", pk7Var2.t3);
                edit3.putInt("webFileDatacenterId", pk7Var2.u3);
                edit3.putString("suggestedLangCode", pk7Var2.v3);
                edit3.putBoolean("forceTryIpV6", z);
                String str9 = tL_config.autologin_token;
                pk7Var2.C3 = str9;
                edit3.putString("autologinToken", str9);
                edit3.commit();
                pk7Var2.getConnectionsManager().setForceTryIpV6(z);
                wi6 D02 = wi6.D0();
                int i6 = pk7Var2.currentAccount;
                int i7 = tL_config.lang_pack_version;
                int i8 = tL_config.base_lang_pack_version;
                ti6 ti6Var = D02.B;
                if (ti6Var != null && (ti6Var.i() || D02.B.j())) {
                    if (D02.B.g()) {
                        int i9 = D02.B.i;
                        if (i9 < i8) {
                            zf4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is out of date, applying (local is " + i9 + ", remote is " + i8 + ")");
                            D02.P = true;
                            ti6 ti6Var2 = D02.B;
                            D02.f(ti6Var2, ti6Var2.e, false, i6, new li6(D02, i6, (byte) 0));
                        } else {
                            zf4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is up to date (local is " + i9 + ", remote is " + i8 + ")");
                        }
                    }
                    int i10 = D02.B.h;
                    if (i10 < i7) {
                        zf4.b("LocaleController checkUpdateForCurrentRemoteLocale version is out of date, applying (local is " + i10 + ", remote is " + i7 + ")");
                        D02.P = true;
                        ti6 ti6Var3 = D02.B;
                        D02.f(ti6Var3, ti6Var3.c, false, i6, new li6(D02, i6, (byte) 1));
                    } else {
                        zf4.b("LocaleController checkUpdateForCurrentRemoteLocale version is up to date (local is " + i10 + ", remote is " + i7 + ")");
                    }
                }
                pk7Var2.getNotificationCenter().k(181, new Object[0]);
                return;
            case 9:
                pk7 pk7Var3 = (pk7) obj2;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) obj;
                pk7Var3.m4(tL_messages_invitedUsers.updates.users, false);
                pk7Var3.f4(tL_messages_invitedUsers.updates.chats, false);
                ArrayList<TLRPC.Chat> arrayList2 = tL_messages_invitedUsers.updates.chats;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    pk7Var3.getNotificationCenter().k(31, Long.valueOf(tL_messages_invitedUsers.updates.chats.get(0).id));
                    dk.f(pk7Var3.currentAccount, tL_messages_invitedUsers.updates.chats.get(0), tL_messages_invitedUsers);
                    return;
                }
                pk7Var3.getNotificationCenter().k(32, new Object[0]);
                return;
            case 10:
                en7 en7Var = (en7) obj2;
                fc7 fc7Var = (fc7) obj;
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(fc7Var.k.getObjectSize());
                    fc7Var.k.serializeToStream(nativeByteBuffer);
                    if (fc7Var.a == 2) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    if (fc7Var.f) {
                        i |= 2;
                    }
                    SQLitePreparedStatement executeFast2 = en7Var.b.executeFast("REPLACE INTO unread_push_messages VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                    executeFast2.requery();
                    executeFast2.bindLong(1, fc7.E0(fc7Var.k));
                    executeFast2.bindInteger(2, fc7Var.i1());
                    executeFast2.bindLong(3, fc7Var.k.random_id);
                    executeFast2.bindInteger(4, fc7Var.k.date);
                    executeFast2.bindByteBuffer(5, nativeByteBuffer);
                    CharSequence charSequence = fc7Var.v;
                    if (charSequence == null) {
                        executeFast2.bindNull(6);
                    } else {
                        executeFast2.bindString(6, charSequence.toString());
                    }
                    String str10 = fc7Var.b;
                    if (str10 == null) {
                        executeFast2.bindNull(7);
                    } else {
                        executeFast2.bindString(7, str10);
                    }
                    String str11 = fc7Var.c;
                    if (str11 == null) {
                        executeFast2.bindNull(8);
                    } else {
                        executeFast2.bindString(8, str11);
                    }
                    executeFast2.bindInteger(9, i);
                    executeFast2.bindLong(10, fc7.f2(en7Var.currentAccount, fc7Var.k, false, false));
                    executeFast2.bindInteger(11, (fc7Var.I ? 1 : 0) + (fc7Var.J ? 1 : 0));
                    executeFast2.step();
                    nativeByteBuffer.reuse();
                    executeFast2.dispose();
                    return;
                } catch (Exception e3) {
                    en7Var.p(e3, true);
                    return;
                }
            case 11:
                a9b.v(((pia) obj2).currentAccount, false).e0((ArrayList) obj);
                return;
            case 12:
                sbc sbcVar = (sbc) obj2;
                HashMap hashMap = (HashMap) obj;
                HashSet hashSet = new HashSet();
                for (dn7 dn7Var : hashMap.keySet()) {
                    int intValue = ((Integer) hashMap.get(dn7Var)).intValue();
                    TLRPC.TL_forumTopic g = sbcVar.g(-dn7Var.a, dn7Var.b);
                    if (g != null) {
                        g.read_outbox_max_id = Math.max(g.read_outbox_max_id, intValue);
                        hashSet.add(Long.valueOf(-dn7Var.a));
                        TLRPC.Message message2 = g.topMessage;
                        if (message2 != null && g.read_outbox_max_id >= message2.id) {
                            message2.unread = false;
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    xw7.f(sbcVar.currentAccount).k(328, (Long) it.next(), Boolean.TRUE);
                }
                return;
            case 13:
                sbc sbcVar2 = (sbc) obj2;
                List list2 = (List) obj;
                kp6 kp6Var = sbcVar2.e;
                HashSet hashSet2 = new HashSet();
                kp6 kp6Var2 = null;
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    pbc pbcVar = (pbc) list2.get(i11);
                    if (pbcVar.i) {
                        if (kp6Var2 == null) {
                            kp6Var2 = new kp6();
                        }
                        ArrayList arrayList3 = (ArrayList) kp6Var2.f(pbcVar.b);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            kp6Var2.k(pbcVar.b, arrayList3);
                        }
                        TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                        if (bf2.o0(sbcVar2.currentAccount, pbcVar.b)) {
                            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                            tL_forumTopic.from_id = tL_peerUser;
                            tL_peerUser.user_id = pbcVar.c;
                        } else {
                            tL_forumTopic.id = (int) pbcVar.c;
                        }
                        arrayList3.add(tL_forumTopic);
                    } else {
                        TLRPC.TL_forumTopic g2 = sbcVar2.g(-pbcVar.b, pbcVar.c);
                        if (g2 != null) {
                            if (pbcVar.j) {
                                int i12 = pbcVar.e;
                                if (i12 >= 0) {
                                    g2.unread_count = i12;
                                }
                                int i13 = pbcVar.d;
                                if (i13 >= 0) {
                                    g2.unread_mentions_count = i13;
                                }
                            } else {
                                kp6Var.l(sbc.q(g2.top_message, -pbcVar.b));
                                g2.topMessage = pbcVar.g;
                                g2.groupedMessages = pbcVar.h;
                                int i14 = pbcVar.f;
                                g2.top_message = i14;
                                g2.unread_count = pbcVar.e;
                                g2.unread_mentions_count = pbcVar.d;
                                kp6Var.k(sbc.q(i14, -pbcVar.b), g2);
                            }
                            int i15 = pbcVar.a;
                            if (i15 > 0) {
                                g2.totalMessagesCount = i15;
                            }
                            hashSet2.add(Long.valueOf(-pbcVar.b));
                        }
                        if (g2 != null && pbcVar.k) {
                            g2.totalMessagesCount = 0;
                            sbcVar2.l(pbcVar.b, pbcVar.c);
                        }
                    }
                }
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    sbcVar2.z(((Long) it2.next()).longValue(), true);
                }
                if (kp6Var2 != null) {
                    for (int i16 = 0; i16 < kp6Var2.m(); i16++) {
                        sbcVar2.w(-kp6Var2.j(i16), (ArrayList) kp6Var2.n(i16), null);
                    }
                    return;
                }
                return;
            case 14:
                sbc sbcVar3 = (sbc) obj2;
                e eVar = (e) obj;
                sbcVar3.getClass();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
                String M0 = wi6.M0(2131748647, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = wi6.a0(null, null, 2131748617, Integer.valueOf(pk7.u1(sbcVar3.currentAccount).n4.E1.f()));
                alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                eVar.showDialog(deVar);
                return;
            case 15:
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) obj;
                uc ucVar = ((b1) obj2).n2;
                ucVar.b.remove(tL_aiComposeTone);
                ucVar.d();
                ucVar.c();
                TLMethod_aicompose_saveTone tLMethod_aicompose_saveTone = new TLMethod_aicompose_saveTone();
                tLMethod_aicompose_saveTone.tone = TL_aicompose.InputAiComposeTone.from(tL_aiComposeTone);
                tLMethod_aicompose_saveTone.unsave = true;
                ConnectionsManager.getInstance(ucVar.a).sendRequest(tLMethod_aicompose_saveTone, null);
                return;
            case 16:
                f0 f0Var = (f0) obj2;
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = (TL_aicompose.TL_aiComposeTone) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(ProfileActivity.d3(tL_aiComposeTone2.author_id));
                    f0Var.dismiss();
                    return;
                }
                return;
            case 17:
                ((View.OnClickListener) obj).onClick((o5) obj2);
                return;
            case 18:
                a aVar = (a) obj2;
                boolean canScrollVertically = ((h9a) obj).canScrollVertically(-1);
                boolean z2 = !canScrollVertically;
                if (aVar.F1 != z2) {
                    ValueAnimator valueAnimator = aVar.H1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    float f3 = aVar.G1;
                    aVar.F1 = z2;
                    if (!canScrollVertically) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f);
                    aVar.H1 = ofFloat;
                    ofFloat.addUpdateListener(new r5(aVar, (byte) 4));
                    aVar.H1.addListener(new t5(aVar, z2, (byte) 1));
                    aVar.H1.setDuration(320L);
                    aVar.H1.setInterpolator(a73.h);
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
                    float f4 = aVar2.G1;
                    aVar2.F1 = z3;
                    if (!canScrollVertically2) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f);
                    aVar2.H1 = ofFloat2;
                    ofFloat2.addUpdateListener(new r5(aVar2, (byte) 3));
                    aVar2.H1.addListener(new t5(aVar2, z3, (byte) 0));
                    aVar2.H1.setDuration(320L);
                    aVar2.H1.setInterpolator(a73.h);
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
                zm8 zm8Var = (zm8) obj;
                if (((boolean[]) obj2)[0]) {
                    zm8Var.run();
                    return;
                }
                return;
            case 25:
                ((gt) obj2).c0((TLRPC.TL_messages_archivedStickers) obj);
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
                ((cu2) obj).e();
                return;
        }
    }
}
