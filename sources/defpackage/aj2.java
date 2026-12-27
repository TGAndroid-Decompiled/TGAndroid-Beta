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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.o;
public final class aj2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public aj2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        bx3 bx3Var;
        Object[] objArr;
        int i;
        byte b = this.a;
        float f = 0.0f;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                e38 f2 = e38.f(((fj2) obj2).currentAccount);
                Boolean bool = Boolean.FALSE;
                f2.k(33, (TLRPC.ChatFull) obj, 0, bool, bool);
                return;
            case 1:
                b03 b03Var = (b03) obj2;
                b03Var.H = false;
                SharedPreferences.Editor edit = kq7.w1(b03Var.currentAccount).d4.edit();
                String str = ((ekc) obj).message;
                b03Var.y = str;
                edit.putString("invitelink", str);
                edit.putInt("invitelinktime", (int) (System.currentTimeMillis() / 1000));
                edit.commit();
                return;
            case 2:
                cx3 cx3Var = (cx3) obj2;
                TLObject tLObject = (TLObject) obj;
                bx3 bx3Var2 = cx3Var.S;
                bx3 bx3Var3 = cx3Var.R;
                bx3 bx3Var4 = cx3Var.Q;
                bx3 bx3Var5 = cx3Var.P;
                bx3 bx3Var6 = cx3Var.O;
                bx3 bx3Var7 = cx3Var.N;
                cx3Var.I = false;
                cx3Var.getUserConfig().e0 = System.currentTimeMillis();
                cx3Var.getUserConfig().u(false);
                if (tLObject != null) {
                    ugc ugcVar = (ugc) tLObject;
                    bx3Var7.d(ugcVar.low);
                    bx3Var7.e = false;
                    bx3Var6.d(ugcVar.medium);
                    bx3Var5.d(ugcVar.high);
                    for (int i2 = 0; i2 < 3; i2++) {
                        if (i2 == 0) {
                            bx3Var = bx3Var4;
                        } else if (i2 == 1) {
                            bx3Var = bx3Var3;
                        } else {
                            bx3Var = bx3Var2;
                        }
                        if (bx3Var.a(bx3Var7)) {
                            bx3Var.d(ugcVar.low);
                            bx3Var.e = false;
                        } else if (bx3Var.a(bx3Var6)) {
                            bx3Var.d(ugcVar.medium);
                        } else if (bx3Var.a(bx3Var5)) {
                            bx3Var.d(ugcVar.high);
                        }
                    }
                    SharedPreferences.Editor edit2 = kq7.w1(cx3Var.currentAccount).d4.edit();
                    edit2.putString("mobilePreset", bx3Var4.toString());
                    edit2.putString("wifiPreset", bx3Var3.toString());
                    edit2.putString("roamingPreset", bx3Var2.toString());
                    edit2.putString("preset0", bx3Var7.toString());
                    edit2.putString("preset1", bx3Var6.toString());
                    edit2.putString("preset2", bx3Var5.toString());
                    edit2.commit();
                    bx3Var7.toString();
                    bx3Var6.toString();
                    bx3Var5.toString();
                    cx3Var.g();
                    return;
                }
                return;
            case 3:
                cx3 cx3Var2 = (cx3) obj2;
                ArrayList arrayList = (ArrayList) obj;
                try {
                    SQLitePreparedStatement executeFast = cx3Var2.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE hash = ? AND id = ?");
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        executeFast.requery();
                        executeFast.bindInteger(1, ((vh7) arrayList.get(i3)).I0().dc_id);
                        executeFast.bindLong(2, ((vh7) arrayList.get(i3)).I0().id);
                        executeFast.step();
                        try {
                            hk4.I(cx3Var2.currentAccount);
                            hk4.P(((vh7) arrayList.get(i3)).k, false, true).delete();
                        } catch (Exception e) {
                            mk4.g(e, true);
                        }
                    }
                    executeFast.dispose();
                    return;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    return;
                }
            case 4:
                kq7.w1(((h55) obj2).currentAccount).f4(((hoc) obj).updates, false);
                return;
            case 5:
                kq7 kq7Var = (kq7) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                wpa sendMessagesHelper = kq7Var.getSendMessagesHelper();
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
                            c.F(kq7Var.currentAccount).g.o(message.id, tL_messageActionWalletTonConnectRequest.session_id);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 6:
                qo6 D0 = qo6.D0();
                v5c v5cVar = ((ncc) obj).difference;
                int i4 = ((kq7) obj2).currentAccount;
                if (D0.B != null) {
                    String lowerCase = v5cVar.lang_code.replace('-', '_').toLowerCase();
                    if (lowerCase.equals(D0.B.c) || lowerCase.equals(D0.B.e)) {
                        D0.b1(D0.B, v5cVar, i4, false, null);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                qo6.D0().Z0(((kq7) obj2).currentAccount, ((occ) obj).lang_code, false, null);
                return;
            case 8:
                kq7 kq7Var2 = (kq7) obj2;
                TLRPC.TL_config tL_config = (TLRPC.TL_config) obj;
                kq7Var2.getDownloadController().s(false);
                kq7Var2.e3(true);
                kq7Var2.K(true);
                kq7Var2.I3 = true;
                kq7Var2.V2 = tL_config.megagroup_size_max;
                kq7Var2.T2 = tL_config.chat_size_max;
                kq7Var2.W2 = tL_config.edit_time_limit;
                kq7Var2.X2 = tL_config.rating_e_decay;
                kq7Var2.b3 = tL_config.stickers_recent_limit;
                kq7Var2.Y2 = tL_config.revoke_time_limit;
                kq7Var2.Z2 = tL_config.revoke_pm_time_limit;
                kq7Var2.a3 = tL_config.revoke_pm_inbox;
                kq7Var2.J3 = tL_config.fpnv_allowed;
                String str3 = tL_config.me_url_prefix;
                kq7Var2.S2 = str3;
                boolean z = tL_config.force_try_ipv6;
                if (str3.endsWith("/")) {
                    kq7Var2.S2 = sw2.n(1, 0, kq7Var2.S2);
                }
                boolean startsWith = kq7Var2.S2.startsWith("https://");
                String str4 = kq7Var2.S2;
                if (startsWith) {
                    kq7Var2.S2 = str4.substring(8);
                } else if (str4.startsWith("http://")) {
                    kq7Var2.S2 = kq7Var2.S2.substring(7);
                }
                kq7Var2.e3 = tL_config.call_receive_timeout_ms;
                kq7Var2.f3 = tL_config.call_ring_timeout_ms;
                kq7Var2.g3 = tL_config.call_connect_timeout_ms;
                kq7Var2.h3 = tL_config.call_packet_timeout_ms;
                kq7Var2.o3 = tL_config.message_length_max;
                kq7Var2.p3 = tL_config.caption_length_max;
                kq7Var2.r3 = tL_config.preload_featured_stickers;
                String str5 = tL_config.gif_search_username;
                if (str5 != null) {
                    kq7Var2.u3 = str5;
                }
                if (kq7Var2.v3 != null) {
                    kq7Var2.v3 = tL_config.img_search_username;
                }
                kq7Var2.q3 = tL_config.blocked_mode;
                kq7Var2.w3 = tL_config.dc_txt_domain_name;
                kq7Var2.x3 = tL_config.webfile_dc_id;
                String str6 = tL_config.suggested_lang_code;
                if (str6 != null) {
                    String str7 = kq7Var2.y3;
                    if (str7 != null && str7.equals(str6)) {
                        objArr = null;
                    } else {
                        objArr = 1;
                    }
                    kq7Var2.y3 = tL_config.suggested_lang_code;
                    if (objArr != null) {
                        qo6.D0().V0(kq7Var2.currentAccount, true);
                    }
                }
                ord.l1(kq7Var2.currentAccount, false);
                ord.C(false);
                if (tL_config.static_maps_provider == null) {
                    tL_config.static_maps_provider = "telegram";
                }
                kq7Var2.n3 = null;
                kq7Var2.k3 = 2;
                kq7Var2.l3 = 0;
                de9.r(tL_config.static_maps_provider, new StringBuilder("map providers = "));
                String[] split = tL_config.static_maps_provider.split(",");
                for (int i5 = 0; i5 < split.length; i5++) {
                    String[] split2 = split[i5].split("\\+");
                    if (split2.length > 0) {
                        String[] split3 = split2[0].split(":");
                        if (split3.length > 0) {
                            if ("yandex".equals(split3[0])) {
                                if (i5 == 0) {
                                    if (split2.length > 1) {
                                        kq7Var2.k3 = 3;
                                    } else {
                                        kq7Var2.k3 = 1;
                                    }
                                }
                                kq7Var2.l3 |= 4;
                            } else if ("google".equals(split3[0])) {
                                if (i5 == 0 && split2.length > 1) {
                                    kq7Var2.k3 = 4;
                                }
                                kq7Var2.l3 |= 1;
                            } else if ("telegram".equals(split3[0])) {
                                if (i5 == 0) {
                                    kq7Var2.k3 = 2;
                                }
                                kq7Var2.l3 |= 2;
                            }
                            if (split3.length > 1) {
                                kq7Var2.n3 = split3[1];
                            }
                        }
                    }
                }
                SharedPreferences.Editor edit3 = kq7Var2.d4.edit();
                edit3.putBoolean("remoteConfigLoaded", kq7Var2.I3);
                edit3.putInt("maxGroupCount", kq7Var2.T2);
                edit3.putInt("maxMegagroupCount", kq7Var2.V2);
                edit3.putInt("maxEditTime", kq7Var2.W2);
                edit3.putInt("ratingDecay", kq7Var2.X2);
                edit3.putInt("maxRecentGifsCount", kq7Var2.d3);
                edit3.putInt("maxRecentStickersCount", kq7Var2.b3);
                edit3.putInt("maxFaveStickersCount", kq7Var2.c3);
                edit3.putInt("callReceiveTimeout", kq7Var2.e3);
                edit3.putInt("callRingTimeout", kq7Var2.f3);
                edit3.putInt("callConnectTimeout", kq7Var2.g3);
                edit3.putInt("callPacketTimeout", kq7Var2.h3);
                edit3.putString("linkPrefix", kq7Var2.S2);
                edit3.putInt("maxFolderPinnedDialogsCountDefault", kq7Var2.i3);
                edit3.putInt("maxFolderPinnedDialogsCountPremium", kq7Var2.j3);
                edit3.putInt("maxMessageLength", kq7Var2.o3);
                edit3.putInt("maxCaptionLength", kq7Var2.p3);
                edit3.putBoolean("preloadFeaturedStickers", kq7Var2.r3);
                edit3.putInt("revokeTimeLimit", kq7Var2.Y2);
                edit3.putInt("revokeTimePmLimit", kq7Var2.Z2);
                edit3.putInt("mapProvider", kq7Var2.k3);
                String str8 = kq7Var2.n3;
                if (str8 != null) {
                    edit3.putString("pk", str8);
                } else {
                    edit3.remove("pk");
                }
                edit3.putBoolean("canRevokePmInbox", kq7Var2.a3);
                edit3.putBoolean("fpnvAllowed", kq7Var2.J3);
                edit3.putBoolean("blockedCountry", kq7Var2.q3);
                edit3.putString("gifSearchBot", kq7Var2.u3);
                edit3.putString("imageSearchBot", kq7Var2.v3);
                edit3.putString("dcDomainName2", kq7Var2.w3);
                edit3.putInt("webFileDatacenterId", kq7Var2.x3);
                edit3.putString("suggestedLangCode", kq7Var2.y3);
                edit3.putBoolean("forceTryIpV6", z);
                String str9 = tL_config.autologin_token;
                kq7Var2.F3 = str9;
                edit3.putString("autologinToken", str9);
                edit3.commit();
                kq7Var2.getConnectionsManager().setForceTryIpV6(z);
                qo6 D02 = qo6.D0();
                int i6 = kq7Var2.currentAccount;
                int i7 = tL_config.lang_pack_version;
                int i8 = tL_config.base_lang_pack_version;
                no6 no6Var = D02.B;
                if (no6Var != null && (no6Var.i() || D02.B.j())) {
                    if (D02.B.g()) {
                        int i9 = D02.B.i;
                        if (i9 < i8) {
                            mk4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is out of date, applying (local is " + i9 + ", remote is " + i8 + ")");
                            D02.P = true;
                            no6 no6Var2 = D02.B;
                            D02.f(no6Var2, no6Var2.e, false, i6, new fo6(D02, i6, (byte) 0));
                        } else {
                            mk4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is up to date (local is " + i9 + ", remote is " + i8 + ")");
                        }
                    }
                    int i10 = D02.B.h;
                    if (i10 < i7) {
                        mk4.b("LocaleController checkUpdateForCurrentRemoteLocale version is out of date, applying (local is " + i10 + ", remote is " + i7 + ")");
                        D02.P = true;
                        no6 no6Var3 = D02.B;
                        D02.f(no6Var3, no6Var3.c, false, i6, new fo6(D02, i6, (byte) 1));
                    } else {
                        mk4.b("LocaleController checkUpdateForCurrentRemoteLocale version is up to date (local is " + i10 + ", remote is " + i7 + ")");
                    }
                }
                kq7Var2.getNotificationCenter().k(181, new Object[0]);
                return;
            case 9:
                kq7 kq7Var3 = (kq7) obj2;
                kmc kmcVar = (kmc) obj;
                kq7Var3.q4(kmcVar.updates.users, false);
                kq7Var3.j4(kmcVar.updates.chats, false);
                ArrayList<TLRPC.Chat> arrayList2 = kmcVar.updates.chats;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    kq7Var3.getNotificationCenter().k(31, Long.valueOf(kmcVar.updates.chats.get(0).id));
                    dl.f(kq7Var3.currentAccount, kmcVar.updates.chats.get(0), kmcVar);
                    return;
                }
                kq7Var3.getNotificationCenter().k(32, new Object[0]);
                return;
            case 10:
                at7 at7Var = (at7) obj2;
                vh7 vh7Var = (vh7) obj;
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(vh7Var.k.getObjectSize());
                    vh7Var.k.serializeToStream(nativeByteBuffer);
                    if (vh7Var.a == 2) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    if (vh7Var.f) {
                        i |= 2;
                    }
                    SQLitePreparedStatement executeFast2 = at7Var.b.executeFast("REPLACE INTO unread_push_messages VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                    executeFast2.requery();
                    executeFast2.bindLong(1, vh7.E0(vh7Var.k));
                    executeFast2.bindInteger(2, vh7Var.i1());
                    executeFast2.bindLong(3, vh7Var.k.random_id);
                    executeFast2.bindInteger(4, vh7Var.k.date);
                    executeFast2.bindByteBuffer(5, nativeByteBuffer);
                    CharSequence charSequence = vh7Var.v;
                    if (charSequence == null) {
                        executeFast2.bindNull(6);
                    } else {
                        executeFast2.bindString(6, charSequence.toString());
                    }
                    String str10 = vh7Var.b;
                    if (str10 == null) {
                        executeFast2.bindNull(7);
                    } else {
                        executeFast2.bindString(7, str10);
                    }
                    String str11 = vh7Var.c;
                    if (str11 == null) {
                        executeFast2.bindNull(8);
                    } else {
                        executeFast2.bindString(8, str11);
                    }
                    executeFast2.bindInteger(9, i);
                    executeFast2.bindLong(10, vh7.i2(at7Var.currentAccount, vh7Var.k, false, false));
                    executeFast2.bindInteger(11, (vh7Var.I ? 1 : 0) + (vh7Var.J ? 1 : 0));
                    executeFast2.step();
                    nativeByteBuffer.reuse();
                    executeFast2.dispose();
                    return;
                } catch (Exception e3) {
                    at7Var.p(e3, true);
                    return;
                }
            case 11:
                sgb.v(((wpa) obj2).currentAccount, false).e0((ArrayList) obj);
                return;
            case 12:
                u2e u2eVar = (u2e) obj2;
                HashMap hashMap = (HashMap) obj;
                HashSet hashSet = new HashSet();
                for (zs7 zs7Var : hashMap.keySet()) {
                    int intValue = ((Integer) hashMap.get(zs7Var)).intValue();
                    TLRPC.TL_forumTopic g = u2eVar.g(-zs7Var.a, zs7Var.b);
                    if (g != null) {
                        g.read_outbox_max_id = Math.max(g.read_outbox_max_id, intValue);
                        hashSet.add(Long.valueOf(-zs7Var.a));
                        TLRPC.Message message2 = g.topMessage;
                        if (message2 != null && g.read_outbox_max_id >= message2.id) {
                            message2.unread = false;
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    e38.f(u2eVar.currentAccount).k(329, (Long) it.next(), Boolean.TRUE);
                }
                return;
            case 13:
                u2e u2eVar2 = (u2e) obj2;
                List list2 = (List) obj;
                fv6 fv6Var = u2eVar2.e;
                HashSet hashSet2 = new HashSet();
                fv6 fv6Var2 = null;
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    r2e r2eVar = (r2e) list2.get(i11);
                    if (r2eVar.i) {
                        if (fv6Var2 == null) {
                            fv6Var2 = new fv6();
                        }
                        ArrayList arrayList3 = (ArrayList) fv6Var2.f(r2eVar.b);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            fv6Var2.k(r2eVar.b, arrayList3);
                        }
                        TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                        if (yg2.o0(u2eVar2.currentAccount, r2eVar.b)) {
                            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                            tL_forumTopic.from_id = tL_peerUser;
                            tL_peerUser.user_id = r2eVar.c;
                        } else {
                            tL_forumTopic.id = (int) r2eVar.c;
                        }
                        arrayList3.add(tL_forumTopic);
                    } else {
                        TLRPC.TL_forumTopic g2 = u2eVar2.g(-r2eVar.b, r2eVar.c);
                        if (g2 != null) {
                            if (r2eVar.j) {
                                int i12 = r2eVar.e;
                                if (i12 >= 0) {
                                    g2.unread_count = i12;
                                }
                                int i13 = r2eVar.d;
                                if (i13 >= 0) {
                                    g2.unread_mentions_count = i13;
                                }
                            } else {
                                fv6Var.l(u2e.q(g2.top_message, -r2eVar.b));
                                g2.topMessage = r2eVar.g;
                                g2.groupedMessages = r2eVar.h;
                                int i14 = r2eVar.f;
                                g2.top_message = i14;
                                g2.unread_count = r2eVar.e;
                                g2.unread_mentions_count = r2eVar.d;
                                fv6Var.k(u2e.q(i14, -r2eVar.b), g2);
                            }
                            int i15 = r2eVar.a;
                            if (i15 > 0) {
                                g2.totalMessagesCount = i15;
                            }
                            hashSet2.add(Long.valueOf(-r2eVar.b));
                        }
                        if (g2 != null && r2eVar.k) {
                            g2.totalMessagesCount = 0;
                            u2eVar2.l(r2eVar.b, r2eVar.c);
                        }
                    }
                }
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    u2eVar2.z(((Long) it2.next()).longValue(), true);
                }
                if (fv6Var2 != null) {
                    for (int i16 = 0; i16 < fv6Var2.m(); i16++) {
                        u2eVar2.w(-fv6Var2.j(i16), (ArrayList) fv6Var2.n(i16), null);
                    }
                    return;
                }
                return;
            case 14:
                u2e u2eVar3 = (u2e) obj2;
                e eVar = (e) obj;
                u2eVar3.getClass();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
                String M0 = qo6.M0(2131748617, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = qo6.a0(null, null, 2131748587, Integer.valueOf(kq7.w1(u2eVar3.currentAccount).r4.G1.f()));
                alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                eVar.showDialog(dfVar);
                return;
            case 15:
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) obj;
                vd vdVar = ((a1) obj2).q2;
                vdVar.b.remove(tL_aiComposeTone);
                vdVar.d();
                vdVar.c();
                ?? tLMethod = new TLMethod();
                tLMethod.tone = TL_aicompose.InputAiComposeTone.from(tL_aiComposeTone);
                tLMethod.unsave = true;
                ConnectionsManager.getInstance(vdVar.a).sendRequest(tLMethod, null);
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
                boolean canScrollVertically = ((lga) obj).canScrollVertically(-1);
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
                    aVar.K1.setInterpolator(d93.h);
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
                    aVar2.K1.setInterpolator(d93.h);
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
                g31.u(((nc) obj2).getContext(), (String) obj);
                return;
            case 24:
                ((View) obj2).postOnAnimation((bf) obj);
                return;
            case 25:
                vp8 vp8Var = (vp8) obj;
                if (((boolean[]) obj2)[0]) {
                    vp8Var.run();
                    return;
                }
                return;
            case 26:
                ((gu) obj2).k0((vkc) obj);
                return;
            case 27:
                o oVar = (o) obj2;
                sv svVar = (sv) obj;
                qy qyVar = oVar.O;
                if (qyVar != null) {
                    qyVar.a(true);
                }
                if (oVar.R0 == svVar) {
                    oVar.R0 = null;
                    return;
                }
                return;
            case 28:
                ((o) obj2).W0.d();
                ((AnimatorSet) obj).start();
                return;
            default:
                ((dx) obj2).b((SpannableString) obj);
                return;
        }
    }
}
