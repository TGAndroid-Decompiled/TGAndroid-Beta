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
public final class fi2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public fi2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        aw3 aw3Var;
        Object[] objArr;
        int i;
        byte b = this.a;
        float f = 0.0f;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                v18 f2 = v18.f(((ki2) obj2).currentAccount);
                Boolean bool = Boolean.FALSE;
                f2.k(33, (TLRPC.ChatFull) obj, 0, bool, bool);
                return;
            case 1:
                gz2 gz2Var = (gz2) obj2;
                gz2Var.H = false;
                SharedPreferences.Editor edit = ep7.s1(gz2Var.currentAccount).d4.edit();
                String str = ((TLRPC.TL_help_inviteText) obj).message;
                gz2Var.y = str;
                edit.putString("invitelink", str);
                edit.putInt("invitelinktime", (int) (System.currentTimeMillis() / 1000));
                edit.commit();
                return;
            case 2:
                bw3 bw3Var = (bw3) obj2;
                TLObject tLObject = (TLObject) obj;
                aw3 aw3Var2 = bw3Var.S;
                aw3 aw3Var3 = bw3Var.R;
                aw3 aw3Var4 = bw3Var.Q;
                aw3 aw3Var5 = bw3Var.P;
                aw3 aw3Var6 = bw3Var.O;
                aw3 aw3Var7 = bw3Var.N;
                bw3Var.I = false;
                bw3Var.getUserConfig().e0 = System.currentTimeMillis();
                bw3Var.getUserConfig().u(false);
                if (tLObject != null) {
                    TL_account.autoDownloadSettings autodownloadsettings = (TL_account.autoDownloadSettings) tLObject;
                    aw3Var7.d(autodownloadsettings.low);
                    aw3Var7.e = false;
                    aw3Var6.d(autodownloadsettings.medium);
                    aw3Var5.d(autodownloadsettings.high);
                    for (int i2 = 0; i2 < 3; i2++) {
                        if (i2 == 0) {
                            aw3Var = aw3Var4;
                        } else if (i2 == 1) {
                            aw3Var = aw3Var3;
                        } else {
                            aw3Var = aw3Var2;
                        }
                        if (aw3Var.a(aw3Var7)) {
                            aw3Var.d(autodownloadsettings.low);
                            aw3Var.e = false;
                        } else if (aw3Var.a(aw3Var6)) {
                            aw3Var.d(autodownloadsettings.medium);
                        } else if (aw3Var.a(aw3Var5)) {
                            aw3Var.d(autodownloadsettings.high);
                        }
                    }
                    SharedPreferences.Editor edit2 = ep7.s1(bw3Var.currentAccount).d4.edit();
                    edit2.putString("mobilePreset", aw3Var4.toString());
                    edit2.putString("wifiPreset", aw3Var3.toString());
                    edit2.putString("roamingPreset", aw3Var2.toString());
                    edit2.putString("preset0", aw3Var7.toString());
                    edit2.putString("preset1", aw3Var6.toString());
                    edit2.putString("preset2", aw3Var5.toString());
                    edit2.commit();
                    aw3Var7.toString();
                    aw3Var6.toString();
                    aw3Var5.toString();
                    bw3Var.g();
                    return;
                }
                return;
            case 3:
                bw3 bw3Var2 = (bw3) obj2;
                ArrayList arrayList = (ArrayList) obj;
                try {
                    SQLitePreparedStatement executeFast = bw3Var2.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE hash = ? AND id = ?");
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        executeFast.requery();
                        executeFast.bindInteger(1, ((ug7) arrayList.get(i3)).F0().dc_id);
                        executeFast.bindLong(2, ((ug7) arrayList.get(i3)).F0().id);
                        executeFast.step();
                        try {
                            kj4.H(bw3Var2.currentAccount);
                            kj4.O(((ug7) arrayList.get(i3)).k, false, true).delete();
                        } catch (Exception e) {
                            pj4.g(e, true);
                        }
                    }
                    executeFast.dispose();
                    return;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
            case 4:
                ep7.s1(((i45) obj2).currentAccount).Z3(((TLRPC.TL_payments_paymentResult) obj).updates, false);
                return;
            case 5:
                ep7 ep7Var = (ep7) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                noa sendMessagesHelper = ep7Var.getSendMessagesHelper();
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
                            c.D(ep7Var.currentAccount).g.o(message.id, tL_messageActionWalletTonConnectRequest.session_id);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 6:
                on6 D0 = on6.D0();
                TLRPC.TL_langPackDifference tL_langPackDifference = ((TL_update.TL_updateLangPack) obj).difference;
                int i4 = ((ep7) obj2).currentAccount;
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
                on6.D0().Z0(((ep7) obj2).currentAccount, ((TL_update.TL_updateLangPackTooLong) obj).lang_code, false, null);
                return;
            case 8:
                ep7 ep7Var2 = (ep7) obj2;
                TLRPC.TL_config tL_config = (TLRPC.TL_config) obj;
                ep7Var2.getDownloadController().s(false);
                ep7Var2.a3(true);
                ep7Var2.K(true);
                ep7Var2.I3 = true;
                ep7Var2.V2 = tL_config.megagroup_size_max;
                ep7Var2.T2 = tL_config.chat_size_max;
                ep7Var2.W2 = tL_config.edit_time_limit;
                ep7Var2.X2 = tL_config.rating_e_decay;
                ep7Var2.b3 = tL_config.stickers_recent_limit;
                ep7Var2.Y2 = tL_config.revoke_time_limit;
                ep7Var2.Z2 = tL_config.revoke_pm_time_limit;
                ep7Var2.a3 = tL_config.revoke_pm_inbox;
                ep7Var2.J3 = tL_config.fpnv_allowed;
                String str3 = tL_config.me_url_prefix;
                ep7Var2.S2 = str3;
                boolean z = tL_config.force_try_ipv6;
                if (str3.endsWith("/")) {
                    ep7Var2.S2 = xv2.n(1, 0, ep7Var2.S2);
                }
                boolean startsWith = ep7Var2.S2.startsWith("https://");
                String str4 = ep7Var2.S2;
                if (startsWith) {
                    ep7Var2.S2 = str4.substring(8);
                } else if (str4.startsWith("http://")) {
                    ep7Var2.S2 = ep7Var2.S2.substring(7);
                }
                ep7Var2.e3 = tL_config.call_receive_timeout_ms;
                ep7Var2.f3 = tL_config.call_ring_timeout_ms;
                ep7Var2.g3 = tL_config.call_connect_timeout_ms;
                ep7Var2.h3 = tL_config.call_packet_timeout_ms;
                ep7Var2.o3 = tL_config.message_length_max;
                ep7Var2.p3 = tL_config.caption_length_max;
                ep7Var2.r3 = tL_config.preload_featured_stickers;
                String str5 = tL_config.gif_search_username;
                if (str5 != null) {
                    ep7Var2.u3 = str5;
                }
                if (ep7Var2.v3 != null) {
                    ep7Var2.v3 = tL_config.img_search_username;
                }
                ep7Var2.q3 = tL_config.blocked_mode;
                ep7Var2.w3 = tL_config.dc_txt_domain_name;
                ep7Var2.x3 = tL_config.webfile_dc_id;
                String str6 = tL_config.suggested_lang_code;
                if (str6 != null) {
                    String str7 = ep7Var2.y3;
                    if (str7 != null && str7.equals(str6)) {
                        objArr = null;
                    } else {
                        objArr = 1;
                    }
                    ep7Var2.y3 = tL_config.suggested_lang_code;
                    if (objArr != null) {
                        on6.D0().V0(ep7Var2.currentAccount, true);
                    }
                }
                j6c.k1(ep7Var2.currentAccount, false);
                j6c.C(false);
                if (tL_config.static_maps_provider == null) {
                    tL_config.static_maps_provider = "telegram";
                }
                ep7Var2.n3 = null;
                ep7Var2.k3 = 2;
                ep7Var2.l3 = 0;
                le9.s(tL_config.static_maps_provider, new StringBuilder("map providers = "));
                String[] split = tL_config.static_maps_provider.split(",");
                for (int i5 = 0; i5 < split.length; i5++) {
                    String[] split2 = split[i5].split("\\+");
                    if (split2.length > 0) {
                        String[] split3 = split2[0].split(":");
                        if (split3.length > 0) {
                            if ("yandex".equals(split3[0])) {
                                if (i5 == 0) {
                                    if (split2.length > 1) {
                                        ep7Var2.k3 = 3;
                                    } else {
                                        ep7Var2.k3 = 1;
                                    }
                                }
                                ep7Var2.l3 |= 4;
                            } else if ("google".equals(split3[0])) {
                                if (i5 == 0 && split2.length > 1) {
                                    ep7Var2.k3 = 4;
                                }
                                ep7Var2.l3 |= 1;
                            } else if ("telegram".equals(split3[0])) {
                                if (i5 == 0) {
                                    ep7Var2.k3 = 2;
                                }
                                ep7Var2.l3 |= 2;
                            }
                            if (split3.length > 1) {
                                ep7Var2.n3 = split3[1];
                            }
                        }
                    }
                }
                SharedPreferences.Editor edit3 = ep7Var2.d4.edit();
                edit3.putBoolean("remoteConfigLoaded", ep7Var2.I3);
                edit3.putInt("maxGroupCount", ep7Var2.T2);
                edit3.putInt("maxMegagroupCount", ep7Var2.V2);
                edit3.putInt("maxEditTime", ep7Var2.W2);
                edit3.putInt("ratingDecay", ep7Var2.X2);
                edit3.putInt("maxRecentGifsCount", ep7Var2.d3);
                edit3.putInt("maxRecentStickersCount", ep7Var2.b3);
                edit3.putInt("maxFaveStickersCount", ep7Var2.c3);
                edit3.putInt("callReceiveTimeout", ep7Var2.e3);
                edit3.putInt("callRingTimeout", ep7Var2.f3);
                edit3.putInt("callConnectTimeout", ep7Var2.g3);
                edit3.putInt("callPacketTimeout", ep7Var2.h3);
                edit3.putString("linkPrefix", ep7Var2.S2);
                edit3.putInt("maxFolderPinnedDialogsCountDefault", ep7Var2.i3);
                edit3.putInt("maxFolderPinnedDialogsCountPremium", ep7Var2.j3);
                edit3.putInt("maxMessageLength", ep7Var2.o3);
                edit3.putInt("maxCaptionLength", ep7Var2.p3);
                edit3.putBoolean("preloadFeaturedStickers", ep7Var2.r3);
                edit3.putInt("revokeTimeLimit", ep7Var2.Y2);
                edit3.putInt("revokeTimePmLimit", ep7Var2.Z2);
                edit3.putInt("mapProvider", ep7Var2.k3);
                String str8 = ep7Var2.n3;
                if (str8 != null) {
                    edit3.putString("pk", str8);
                } else {
                    edit3.remove("pk");
                }
                edit3.putBoolean("canRevokePmInbox", ep7Var2.a3);
                edit3.putBoolean("fpnvAllowed", ep7Var2.J3);
                edit3.putBoolean("blockedCountry", ep7Var2.q3);
                edit3.putString("gifSearchBot", ep7Var2.u3);
                edit3.putString("imageSearchBot", ep7Var2.v3);
                edit3.putString("dcDomainName2", ep7Var2.w3);
                edit3.putInt("webFileDatacenterId", ep7Var2.x3);
                edit3.putString("suggestedLangCode", ep7Var2.y3);
                edit3.putBoolean("forceTryIpV6", z);
                String str9 = tL_config.autologin_token;
                ep7Var2.F3 = str9;
                edit3.putString("autologinToken", str9);
                edit3.commit();
                ep7Var2.getConnectionsManager().setForceTryIpV6(z);
                on6 D02 = on6.D0();
                int i6 = ep7Var2.currentAccount;
                int i7 = tL_config.lang_pack_version;
                int i8 = tL_config.base_lang_pack_version;
                ln6 ln6Var = D02.B;
                if (ln6Var != null && (ln6Var.i() || D02.B.j())) {
                    if (D02.B.g()) {
                        int i9 = D02.B.i;
                        if (i9 < i8) {
                            pj4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is out of date, applying (local is " + i9 + ", remote is " + i8 + ")");
                            D02.P = true;
                            ln6 ln6Var2 = D02.B;
                            D02.f(ln6Var2, ln6Var2.e, false, i6, new dn6(D02, i6, (byte) 0));
                        } else {
                            pj4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is up to date (local is " + i9 + ", remote is " + i8 + ")");
                        }
                    }
                    int i10 = D02.B.h;
                    if (i10 < i7) {
                        pj4.b("LocaleController checkUpdateForCurrentRemoteLocale version is out of date, applying (local is " + i10 + ", remote is " + i7 + ")");
                        D02.P = true;
                        ln6 ln6Var3 = D02.B;
                        D02.f(ln6Var3, ln6Var3.c, false, i6, new dn6(D02, i6, (byte) 1));
                    } else {
                        pj4.b("LocaleController checkUpdateForCurrentRemoteLocale version is up to date (local is " + i10 + ", remote is " + i7 + ")");
                    }
                }
                ep7Var2.getNotificationCenter().k(181, new Object[0]);
                return;
            case 9:
                ep7 ep7Var3 = (ep7) obj2;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) obj;
                ep7Var3.k4(tL_messages_invitedUsers.updates.users, false);
                ep7Var3.d4(tL_messages_invitedUsers.updates.chats, false);
                ArrayList<TLRPC.Chat> arrayList2 = tL_messages_invitedUsers.updates.chats;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    ep7Var3.getNotificationCenter().k(31, Long.valueOf(tL_messages_invitedUsers.updates.chats.get(0).id));
                    ek.f(ep7Var3.currentAccount, tL_messages_invitedUsers.updates.chats.get(0), tL_messages_invitedUsers);
                    return;
                }
                ep7Var3.getNotificationCenter().k(32, new Object[0]);
                return;
            case 10:
                sr7 sr7Var = (sr7) obj2;
                ug7 ug7Var = (ug7) obj;
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(ug7Var.k.getObjectSize());
                    ug7Var.k.serializeToStream(nativeByteBuffer);
                    if (ug7Var.a == 2) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    if (ug7Var.f) {
                        i |= 2;
                    }
                    SQLitePreparedStatement executeFast2 = sr7Var.b.executeFast("REPLACE INTO unread_push_messages VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                    executeFast2.requery();
                    executeFast2.bindLong(1, ug7.B0(ug7Var.k));
                    executeFast2.bindInteger(2, ug7Var.f1());
                    executeFast2.bindLong(3, ug7Var.k.random_id);
                    executeFast2.bindInteger(4, ug7Var.k.date);
                    executeFast2.bindByteBuffer(5, nativeByteBuffer);
                    CharSequence charSequence = ug7Var.v;
                    if (charSequence == null) {
                        executeFast2.bindNull(6);
                    } else {
                        executeFast2.bindString(6, charSequence.toString());
                    }
                    String str10 = ug7Var.b;
                    if (str10 == null) {
                        executeFast2.bindNull(7);
                    } else {
                        executeFast2.bindString(7, str10);
                    }
                    String str11 = ug7Var.c;
                    if (str11 == null) {
                        executeFast2.bindNull(8);
                    } else {
                        executeFast2.bindString(8, str11);
                    }
                    executeFast2.bindInteger(9, i);
                    executeFast2.bindLong(10, ug7.e2(sr7Var.currentAccount, ug7Var.k, false, false));
                    executeFast2.bindInteger(11, (ug7Var.I ? 1 : 0) + (ug7Var.J ? 1 : 0));
                    executeFast2.step();
                    nativeByteBuffer.reuse();
                    executeFast2.dispose();
                    return;
                } catch (Exception e3) {
                    sr7Var.p(e3, true);
                    return;
                }
            case 11:
                afb.v(((noa) obj2).currentAccount, false).e0((ArrayList) obj);
                return;
            case 12:
                khc khcVar = (khc) obj2;
                HashMap hashMap = (HashMap) obj;
                HashSet hashSet = new HashSet();
                for (rr7 rr7Var : hashMap.keySet()) {
                    int intValue = ((Integer) hashMap.get(rr7Var)).intValue();
                    TLRPC.TL_forumTopic f3 = khcVar.f(-rr7Var.a, rr7Var.b);
                    if (f3 != null) {
                        f3.read_outbox_max_id = Math.max(f3.read_outbox_max_id, intValue);
                        hashSet.add(Long.valueOf(-rr7Var.a));
                        TLRPC.Message message2 = f3.topMessage;
                        if (message2 != null && f3.read_outbox_max_id >= message2.id) {
                            message2.unread = false;
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    v18.f(khcVar.currentAccount).k(325, (Long) it.next(), Boolean.TRUE);
                }
                return;
            case 13:
                khc khcVar2 = (khc) obj2;
                List list2 = (List) obj;
                cu6 cu6Var = khcVar2.e;
                HashSet hashSet2 = new HashSet();
                cu6 cu6Var2 = null;
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    hhc hhcVar = (hhc) list2.get(i11);
                    if (hhcVar.i) {
                        if (cu6Var2 == null) {
                            cu6Var2 = new cu6();
                        }
                        ArrayList arrayList3 = (ArrayList) cu6Var2.f(hhcVar.b);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            cu6Var2.k(hhcVar.b, arrayList3);
                        }
                        TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                        if (dg2.o0(khcVar2.currentAccount, hhcVar.b)) {
                            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                            tL_forumTopic.from_id = tL_peerUser;
                            tL_peerUser.user_id = hhcVar.c;
                        } else {
                            tL_forumTopic.id = (int) hhcVar.c;
                        }
                        arrayList3.add(tL_forumTopic);
                    } else {
                        TLRPC.TL_forumTopic f4 = khcVar2.f(-hhcVar.b, hhcVar.c);
                        if (f4 != null) {
                            if (hhcVar.j) {
                                int i12 = hhcVar.e;
                                if (i12 >= 0) {
                                    f4.unread_count = i12;
                                }
                                int i13 = hhcVar.d;
                                if (i13 >= 0) {
                                    f4.unread_mentions_count = i13;
                                }
                            } else {
                                cu6Var.l(khc.p(f4.top_message, -hhcVar.b));
                                f4.topMessage = hhcVar.g;
                                f4.groupedMessages = hhcVar.h;
                                int i14 = hhcVar.f;
                                f4.top_message = i14;
                                f4.unread_count = hhcVar.e;
                                f4.unread_mentions_count = hhcVar.d;
                                cu6Var.k(khc.p(i14, -hhcVar.b), f4);
                            }
                            int i15 = hhcVar.a;
                            if (i15 > 0) {
                                f4.totalMessagesCount = i15;
                            }
                            hashSet2.add(Long.valueOf(-hhcVar.b));
                        }
                        if (f4 != null && hhcVar.k) {
                            f4.totalMessagesCount = 0;
                            khcVar2.k(hhcVar.b, hhcVar.c);
                        }
                    }
                }
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    khcVar2.y(((Long) it2.next()).longValue(), true);
                }
                if (cu6Var2 != null) {
                    for (int i16 = 0; i16 < cu6Var2.m(); i16++) {
                        khcVar2.v(-cu6Var2.j(i16), (ArrayList) cu6Var2.n(i16), null);
                    }
                    return;
                }
                return;
            case 14:
                khc khcVar3 = (khc) obj2;
                e eVar = (e) obj;
                khcVar3.getClass();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
                String M0 = on6.M0(2131748660, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M0;
                eeVar.X = on6.a0(null, null, 2131748630, Integer.valueOf(ep7.s1(khcVar3.currentAccount).q4.z1.f()));
                alertDialog$Builder.j(on6.M0(2131747437, null), null);
                eVar.showDialog(eeVar);
                return;
            case 15:
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) obj;
                uc ucVar = ((a1) obj2).q2;
                ucVar.b.remove(tL_aiComposeTone);
                ucVar.d();
                ucVar.c();
                TL_aicompose.saveTone savetone = new TL_aicompose.saveTone();
                savetone.tone = TL_aicompose.InputAiComposeTone.from(tL_aiComposeTone);
                savetone.unsave = true;
                ConnectionsManager.getInstance(ucVar.a).sendRequest(savetone, null);
                return;
            case 16:
                e0 e0Var = (e0) obj2;
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = (TL_aicompose.TL_aiComposeTone) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(ProfileActivity.i3(tL_aiComposeTone2.author_id));
                    e0Var.dismiss();
                    return;
                }
                return;
            case 17:
                ((View.OnClickListener) obj).onClick((o5) obj2);
                return;
            case 18:
                a aVar = (a) obj2;
                boolean canScrollVertically = ((cfa) obj).canScrollVertically(-1);
                boolean z2 = !canScrollVertically;
                if (aVar.I1 != z2) {
                    ValueAnimator valueAnimator = aVar.K1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    float f5 = aVar.J1;
                    aVar.I1 = z2;
                    if (!canScrollVertically) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f5, f);
                    aVar.K1 = ofFloat;
                    ofFloat.addUpdateListener(new r5(aVar, (byte) 4));
                    aVar.K1.addListener(new t5(aVar, z2, (byte) 1));
                    aVar.K1.setDuration(320L);
                    aVar.K1.setInterpolator(i83.h);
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
                    float f6 = aVar2.J1;
                    aVar2.I1 = z3;
                    if (!canScrollVertically2) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f6, f);
                    aVar2.K1 = ofFloat2;
                    ofFloat2.addUpdateListener(new r5(aVar2, (byte) 3));
                    aVar2.K1.addListener(new t5(aVar2, z3, (byte) 0));
                    aVar2.K1.setDuration(320L);
                    aVar2.K1.setInterpolator(i83.h);
                    aVar2.K1.start();
                    return;
                }
                return;
            case 20:
                ActionBarLayout actionBarLayout = (ActionBarLayout) obj2;
                Drawable drawable = ActionBarLayout.z1;
                actionBarLayout.c0((e) obj, false);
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
                ((View) obj2).postOnAnimation((ce) obj);
                return;
            case 24:
                pr8 pr8Var = (pr8) obj;
                if (((boolean[]) obj2)[0]) {
                    pr8Var.run();
                    return;
                }
                return;
            case 25:
                ((ht) obj2).j0((TLRPC.TL_messages_archivedStickers) obj);
                return;
            case 26:
                o oVar = (o) obj2;
                uu uuVar = (uu) obj;
                rx rxVar = oVar.O;
                if (rxVar != null) {
                    rxVar.a(true);
                }
                if (oVar.R0 == uuVar) {
                    oVar.R0 = null;
                    return;
                }
                return;
            case 27:
                ((o) obj2).W0.d();
                ((AnimatorSet) obj).start();
                return;
            case 28:
                ((fw) obj2).b((SpannableString) obj);
                return;
            default:
                a20.a = (AudioManager) ((Context) obj2).getSystemService("audio");
                ((kv2) obj).e();
                return;
        }
    }
}
