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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.l;
public final class og2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public og2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        zt3 zt3Var;
        Object[] objArr;
        int i;
        byte b = this.a;
        float f = 0.0f;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                yv7 f2 = yv7.f(((sg2) obj2).currentAccount);
                Boolean bool = Boolean.FALSE;
                f2.k(33, (vub) obj, 0, bool, bool);
                return;
            case 1:
                hx2 hx2Var = (hx2) obj2;
                hx2Var.H = false;
                SharedPreferences.Editor edit = gj7.w1(hx2Var.currentAccount).d4.edit();
                String str = ((y8d) obj).message;
                hx2Var.y = str;
                edit.putString("invitelink", str);
                edit.putInt("invitelinktime", (int) (System.currentTimeMillis() / 1000));
                edit.commit();
                return;
            case 2:
                au3 au3Var = (au3) obj2;
                TLObject tLObject = (TLObject) obj;
                zt3 zt3Var2 = au3Var.S;
                zt3 zt3Var3 = au3Var.R;
                zt3 zt3Var4 = au3Var.Q;
                zt3 zt3Var5 = au3Var.P;
                zt3 zt3Var6 = au3Var.O;
                zt3 zt3Var7 = au3Var.N;
                au3Var.I = false;
                au3Var.getUserConfig().e0 = System.currentTimeMillis();
                au3Var.getUserConfig().u(false);
                if (tLObject != null) {
                    z2d z2dVar = (z2d) tLObject;
                    zt3Var7.d(z2dVar.low);
                    zt3Var7.e = false;
                    zt3Var6.d(z2dVar.medium);
                    zt3Var5.d(z2dVar.high);
                    for (int i2 = 0; i2 < 3; i2++) {
                        if (i2 == 0) {
                            zt3Var = zt3Var4;
                        } else if (i2 == 1) {
                            zt3Var = zt3Var3;
                        } else {
                            zt3Var = zt3Var2;
                        }
                        if (zt3Var.a(zt3Var7)) {
                            zt3Var.d(z2dVar.low);
                            zt3Var.e = false;
                        } else if (zt3Var.a(zt3Var6)) {
                            zt3Var.d(z2dVar.medium);
                        } else if (zt3Var.a(zt3Var5)) {
                            zt3Var.d(z2dVar.high);
                        }
                    }
                    SharedPreferences.Editor edit2 = gj7.w1(au3Var.currentAccount).d4.edit();
                    edit2.putString("mobilePreset", zt3Var4.toString());
                    edit2.putString("wifiPreset", zt3Var3.toString());
                    edit2.putString("roamingPreset", zt3Var2.toString());
                    edit2.putString("preset0", zt3Var7.toString());
                    edit2.putString("preset1", zt3Var6.toString());
                    edit2.putString("preset2", zt3Var5.toString());
                    edit2.commit();
                    zt3Var7.toString();
                    zt3Var6.toString();
                    zt3Var5.toString();
                    au3Var.g();
                    return;
                }
                return;
            case 3:
                au3 au3Var2 = (au3) obj2;
                ArrayList arrayList = (ArrayList) obj;
                try {
                    SQLitePreparedStatement executeFast = au3Var2.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE hash = ? AND id = ?");
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        executeFast.requery();
                        executeFast.bindInteger(1, ((xa7) arrayList.get(i3)).I0().dc_id);
                        executeFast.bindLong(2, ((xa7) arrayList.get(i3)).I0().id);
                        executeFast.step();
                        try {
                            og4.I(au3Var2.currentAccount);
                            og4.P(((xa7) arrayList.get(i3)).k, false, true).delete();
                        } catch (Exception e) {
                            tg4.g(e, true);
                        }
                    }
                    executeFast.dispose();
                    return;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return;
                }
            case 4:
                gj7.w1(((g15) obj2).currentAccount).f4(((gfd) obj).updates, false);
                return;
            case 5:
                gj7 gj7Var = (gj7) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                vfa sendMessagesHelper = gj7Var.getSendMessagesHelper();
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
                    ibc ibcVar = message.action;
                    if (ibcVar instanceof bfc) {
                        bfc bfcVar = (bfc) ibcVar;
                        if (bfcVar.accepted || bfcVar.declined) {
                            c.F(gj7Var.currentAccount).g.o(message.id, bfcVar.session_id);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 6:
                ki6 D0 = ki6.D0();
                nac nacVar = ((pvc) obj).difference;
                int i4 = ((gj7) obj2).currentAccount;
                if (D0.B != null) {
                    String lowerCase = nacVar.lang_code.replace('-', '_').toLowerCase();
                    if (lowerCase.equals(D0.B.c) || lowerCase.equals(D0.B.e)) {
                        D0.b1(D0.B, nacVar, i4, false, null);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                ki6.D0().Z0(((gj7) obj2).currentAccount, ((qvc) obj).lang_code, false, null);
                return;
            case 8:
                gj7 gj7Var2 = (gj7) obj2;
                kcd kcdVar = (kcd) obj;
                gj7Var2.q4(kcdVar.updates.users, false);
                gj7Var2.j4(kcdVar.updates.chats, false);
                ArrayList<tub> arrayList2 = kcdVar.updates.chats;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    gj7Var2.getNotificationCenter().k(31, Long.valueOf(kcdVar.updates.chats.get(0).id));
                    qk.f(gj7Var2.currentAccount, kcdVar.updates.chats.get(0), kcdVar);
                    return;
                }
                gj7Var2.getNotificationCenter().k(32, new Object[0]);
                return;
            case 9:
                gj7 gj7Var3 = (gj7) obj2;
                oxb oxbVar = (oxb) obj;
                gj7Var3.getDownloadController().s(false);
                gj7Var3.e3(true);
                gj7Var3.K(true);
                gj7Var3.I3 = true;
                gj7Var3.V2 = oxbVar.megagroup_size_max;
                gj7Var3.T2 = oxbVar.chat_size_max;
                gj7Var3.W2 = oxbVar.edit_time_limit;
                gj7Var3.X2 = oxbVar.rating_e_decay;
                gj7Var3.b3 = oxbVar.stickers_recent_limit;
                gj7Var3.Y2 = oxbVar.revoke_time_limit;
                gj7Var3.Z2 = oxbVar.revoke_pm_time_limit;
                gj7Var3.a3 = oxbVar.revoke_pm_inbox;
                gj7Var3.J3 = oxbVar.fpnv_allowed;
                String str3 = oxbVar.me_url_prefix;
                gj7Var3.S2 = str3;
                boolean z = oxbVar.force_try_ipv6;
                if (str3.endsWith("/")) {
                    gj7Var3.S2 = du2.n(1, 0, gj7Var3.S2);
                }
                boolean startsWith = gj7Var3.S2.startsWith("https://");
                String str4 = gj7Var3.S2;
                if (startsWith) {
                    gj7Var3.S2 = str4.substring(8);
                } else if (str4.startsWith("http://")) {
                    gj7Var3.S2 = gj7Var3.S2.substring(7);
                }
                gj7Var3.e3 = oxbVar.call_receive_timeout_ms;
                gj7Var3.f3 = oxbVar.call_ring_timeout_ms;
                gj7Var3.g3 = oxbVar.call_connect_timeout_ms;
                gj7Var3.h3 = oxbVar.call_packet_timeout_ms;
                gj7Var3.o3 = oxbVar.message_length_max;
                gj7Var3.p3 = oxbVar.caption_length_max;
                gj7Var3.r3 = oxbVar.preload_featured_stickers;
                String str5 = oxbVar.gif_search_username;
                if (str5 != null) {
                    gj7Var3.u3 = str5;
                }
                if (gj7Var3.v3 != null) {
                    gj7Var3.v3 = oxbVar.img_search_username;
                }
                gj7Var3.q3 = oxbVar.blocked_mode;
                gj7Var3.w3 = oxbVar.dc_txt_domain_name;
                gj7Var3.x3 = oxbVar.webfile_dc_id;
                String str6 = oxbVar.suggested_lang_code;
                if (str6 != null) {
                    String str7 = gj7Var3.y3;
                    if (str7 != null && str7.equals(str6)) {
                        objArr = null;
                    } else {
                        objArr = 1;
                    }
                    gj7Var3.y3 = oxbVar.suggested_lang_code;
                    if (objArr != null) {
                        ki6.D0().V0(gj7Var3.currentAccount, true);
                    }
                }
                aje.l1(gj7Var3.currentAccount, false);
                aje.C(false);
                if (oxbVar.static_maps_provider == null) {
                    oxbVar.static_maps_provider = "telegram";
                }
                gj7Var3.n3 = null;
                gj7Var3.k3 = 2;
                gj7Var3.l3 = 0;
                g59.r(oxbVar.static_maps_provider, new StringBuilder("map providers = "));
                String[] split = oxbVar.static_maps_provider.split(",");
                for (int i5 = 0; i5 < split.length; i5++) {
                    String[] split2 = split[i5].split("\\+");
                    if (split2.length > 0) {
                        String[] split3 = split2[0].split(":");
                        if (split3.length > 0) {
                            if ("yandex".equals(split3[0])) {
                                if (i5 == 0) {
                                    if (split2.length > 1) {
                                        gj7Var3.k3 = 3;
                                    } else {
                                        gj7Var3.k3 = 1;
                                    }
                                }
                                gj7Var3.l3 |= 4;
                            } else if ("google".equals(split3[0])) {
                                if (i5 == 0 && split2.length > 1) {
                                    gj7Var3.k3 = 4;
                                }
                                gj7Var3.l3 |= 1;
                            } else if ("telegram".equals(split3[0])) {
                                if (i5 == 0) {
                                    gj7Var3.k3 = 2;
                                }
                                gj7Var3.l3 |= 2;
                            }
                            if (split3.length > 1) {
                                gj7Var3.n3 = split3[1];
                            }
                        }
                    }
                }
                SharedPreferences.Editor edit3 = gj7Var3.d4.edit();
                edit3.putBoolean("remoteConfigLoaded", gj7Var3.I3);
                edit3.putInt("maxGroupCount", gj7Var3.T2);
                edit3.putInt("maxMegagroupCount", gj7Var3.V2);
                edit3.putInt("maxEditTime", gj7Var3.W2);
                edit3.putInt("ratingDecay", gj7Var3.X2);
                edit3.putInt("maxRecentGifsCount", gj7Var3.d3);
                edit3.putInt("maxRecentStickersCount", gj7Var3.b3);
                edit3.putInt("maxFaveStickersCount", gj7Var3.c3);
                edit3.putInt("callReceiveTimeout", gj7Var3.e3);
                edit3.putInt("callRingTimeout", gj7Var3.f3);
                edit3.putInt("callConnectTimeout", gj7Var3.g3);
                edit3.putInt("callPacketTimeout", gj7Var3.h3);
                edit3.putString("linkPrefix", gj7Var3.S2);
                edit3.putInt("maxFolderPinnedDialogsCountDefault", gj7Var3.i3);
                edit3.putInt("maxFolderPinnedDialogsCountPremium", gj7Var3.j3);
                edit3.putInt("maxMessageLength", gj7Var3.o3);
                edit3.putInt("maxCaptionLength", gj7Var3.p3);
                edit3.putBoolean("preloadFeaturedStickers", gj7Var3.r3);
                edit3.putInt("revokeTimeLimit", gj7Var3.Y2);
                edit3.putInt("revokeTimePmLimit", gj7Var3.Z2);
                edit3.putInt("mapProvider", gj7Var3.k3);
                String str8 = gj7Var3.n3;
                if (str8 != null) {
                    edit3.putString("pk", str8);
                } else {
                    edit3.remove("pk");
                }
                edit3.putBoolean("canRevokePmInbox", gj7Var3.a3);
                edit3.putBoolean("fpnvAllowed", gj7Var3.J3);
                edit3.putBoolean("blockedCountry", gj7Var3.q3);
                edit3.putString("gifSearchBot", gj7Var3.u3);
                edit3.putString("imageSearchBot", gj7Var3.v3);
                edit3.putString("dcDomainName2", gj7Var3.w3);
                edit3.putInt("webFileDatacenterId", gj7Var3.x3);
                edit3.putString("suggestedLangCode", gj7Var3.y3);
                edit3.putBoolean("forceTryIpV6", z);
                String str9 = oxbVar.autologin_token;
                gj7Var3.F3 = str9;
                edit3.putString("autologinToken", str9);
                edit3.commit();
                gj7Var3.getConnectionsManager().setForceTryIpV6(z);
                ki6 D02 = ki6.D0();
                int i6 = gj7Var3.currentAccount;
                int i7 = oxbVar.lang_pack_version;
                int i8 = oxbVar.base_lang_pack_version;
                hi6 hi6Var = D02.B;
                if (hi6Var != null && (hi6Var.i() || D02.B.j())) {
                    if (D02.B.g()) {
                        int i9 = D02.B.i;
                        if (i9 < i8) {
                            tg4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is out of date, applying (local is " + i9 + ", remote is " + i8 + ")");
                            D02.P = true;
                            hi6 hi6Var2 = D02.B;
                            D02.f(hi6Var2, hi6Var2.e, false, i6, new zh6(D02, i6, (byte) 0));
                        } else {
                            tg4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is up to date (local is " + i9 + ", remote is " + i8 + ")");
                        }
                    }
                    int i10 = D02.B.h;
                    if (i10 < i7) {
                        tg4.b("LocaleController checkUpdateForCurrentRemoteLocale version is out of date, applying (local is " + i10 + ", remote is " + i7 + ")");
                        D02.P = true;
                        hi6 hi6Var3 = D02.B;
                        D02.f(hi6Var3, hi6Var3.c, false, i6, new zh6(D02, i6, (byte) 1));
                    } else {
                        tg4.b("LocaleController checkUpdateForCurrentRemoteLocale version is up to date (local is " + i10 + ", remote is " + i7 + ")");
                    }
                }
                gj7Var3.getNotificationCenter().k(181, new Object[0]);
                return;
            case 10:
                xl7 xl7Var = (xl7) obj2;
                xa7 xa7Var = (xa7) obj;
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(xa7Var.k.getObjectSize());
                    xa7Var.k.serializeToStream(nativeByteBuffer);
                    if (xa7Var.a == 2) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    if (xa7Var.f) {
                        i |= 2;
                    }
                    SQLitePreparedStatement executeFast2 = xl7Var.b.executeFast("REPLACE INTO unread_push_messages VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                    executeFast2.requery();
                    executeFast2.bindLong(1, xa7.E0(xa7Var.k));
                    executeFast2.bindInteger(2, xa7Var.j1());
                    executeFast2.bindLong(3, xa7Var.k.random_id);
                    executeFast2.bindInteger(4, xa7Var.k.date);
                    executeFast2.bindByteBuffer(5, nativeByteBuffer);
                    CharSequence charSequence = xa7Var.v;
                    if (charSequence == null) {
                        executeFast2.bindNull(6);
                    } else {
                        executeFast2.bindString(6, charSequence.toString());
                    }
                    String str10 = xa7Var.b;
                    if (str10 == null) {
                        executeFast2.bindNull(7);
                    } else {
                        executeFast2.bindString(7, str10);
                    }
                    String str11 = xa7Var.c;
                    if (str11 == null) {
                        executeFast2.bindNull(8);
                    } else {
                        executeFast2.bindString(8, str11);
                    }
                    executeFast2.bindInteger(9, i);
                    executeFast2.bindLong(10, xa7.j2(xl7Var.currentAccount, xa7Var.k, false, false));
                    executeFast2.bindInteger(11, (xa7Var.I ? 1 : 0) + (xa7Var.J ? 1 : 0));
                    executeFast2.step();
                    nativeByteBuffer.reuse();
                    executeFast2.dispose();
                    return;
                } catch (Exception e3) {
                    xl7Var.p(e3, true);
                    return;
                }
            case 11:
                o5b.v(((vfa) obj2).currentAccount, false).e0((ArrayList) obj);
                return;
            case 12:
                tte tteVar = (tte) obj2;
                HashMap hashMap = (HashMap) obj;
                HashSet hashSet = new HashSet();
                for (wl7 wl7Var : hashMap.keySet()) {
                    int intValue = ((Integer) hashMap.get(wl7Var)).intValue();
                    TLRPC.TL_forumTopic g = tteVar.g(-wl7Var.a, wl7Var.b);
                    if (g != null) {
                        g.read_outbox_max_id = Math.max(g.read_outbox_max_id, intValue);
                        hashSet.add(Long.valueOf(-wl7Var.a));
                        TLRPC.Message message2 = g.topMessage;
                        if (message2 != null && g.read_outbox_max_id >= message2.id) {
                            message2.unread = false;
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    yv7.f(tteVar.currentAccount).k(329, (Long) it.next(), Boolean.TRUE);
                }
                return;
            case 13:
                tte tteVar2 = (tte) obj2;
                List list2 = (List) obj;
                xo6 xo6Var = tteVar2.e;
                HashSet hashSet2 = new HashSet();
                xo6 xo6Var2 = null;
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    qte qteVar = (qte) list2.get(i11);
                    if (qteVar.i) {
                        if (xo6Var2 == null) {
                            xo6Var2 = new xo6();
                        }
                        ArrayList arrayList3 = (ArrayList) xo6Var2.f(qteVar.b);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            xo6Var2.k(qteVar.b, arrayList3);
                        }
                        TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                        if (pe2.o0(tteVar2.currentAccount, qteVar.b)) {
                            ?? tLObject2 = new TLObject();
                            tL_forumTopic.from_id = tLObject2;
                            tLObject2.user_id = qteVar.c;
                        } else {
                            tL_forumTopic.id = (int) qteVar.c;
                        }
                        arrayList3.add(tL_forumTopic);
                    } else {
                        TLRPC.TL_forumTopic g2 = tteVar2.g(-qteVar.b, qteVar.c);
                        if (g2 != null) {
                            if (qteVar.j) {
                                int i12 = qteVar.e;
                                if (i12 >= 0) {
                                    g2.unread_count = i12;
                                }
                                int i13 = qteVar.d;
                                if (i13 >= 0) {
                                    g2.unread_mentions_count = i13;
                                }
                            } else {
                                xo6Var.l(tte.q(g2.top_message, -qteVar.b));
                                g2.topMessage = qteVar.g;
                                g2.groupedMessages = qteVar.h;
                                int i14 = qteVar.f;
                                g2.top_message = i14;
                                g2.unread_count = qteVar.e;
                                g2.unread_mentions_count = qteVar.d;
                                xo6Var.k(tte.q(i14, -qteVar.b), g2);
                            }
                            int i15 = qteVar.a;
                            if (i15 > 0) {
                                g2.totalMessagesCount = i15;
                            }
                            hashSet2.add(Long.valueOf(-qteVar.b));
                        }
                        if (g2 != null && qteVar.k) {
                            g2.totalMessagesCount = 0;
                            tteVar2.l(qteVar.b, qteVar.c);
                        }
                    }
                }
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    tteVar2.z(((Long) it2.next()).longValue(), true);
                }
                if (xo6Var2 != null) {
                    for (int i16 = 0; i16 < xo6Var2.m(); i16++) {
                        tteVar2.w(-xo6Var2.j(i16), (ArrayList) xo6Var2.n(i16), null);
                    }
                    return;
                }
                return;
            case 14:
                tte tteVar3 = (tte) obj2;
                e eVar = (e) obj;
                tteVar3.getClass();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
                String M0 = ki6.M0(2131748617, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = ki6.a0(null, null, 2131748587, Integer.valueOf(gj7.w1(tteVar3.currentAccount).r4.F1.f()));
                alertDialog$Builder.j(ki6.M0(2131747396, null), null);
                eVar.showDialog(zeVar);
                return;
            case 15:
                npb npbVar = (npb) obj;
                rd rdVar = ((a1) obj2).q2;
                rdVar.b.remove(npbVar);
                rdVar.d();
                rdVar.c();
                ?? tLMethod = new TLMethod();
                tLMethod.tone = ozh.b(npbVar);
                tLMethod.unsave = true;
                ConnectionsManager.getInstance(rdVar.a).sendRequest(tLMethod, null);
                return;
            case 16:
                e0 e0Var = (e0) obj2;
                npb npbVar2 = (npb) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(ProfileActivity.m3(npbVar2.author_id));
                    e0Var.dismiss();
                    return;
                }
                return;
            case 17:
                ((View.OnClickListener) obj).onClick((n5) obj2);
                return;
            case 18:
                a aVar = (a) obj2;
                boolean canScrollVertically = ((q6a) obj).canScrollVertically(-1);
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
                    ofFloat.addUpdateListener(new q5(aVar, (byte) 4));
                    aVar.K1.addListener(new s5(aVar, z2, (byte) 1));
                    aVar.K1.setDuration(320L);
                    aVar.K1.setInterpolator(h63.h);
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
                    ofFloat2.addUpdateListener(new q5(aVar2, (byte) 3));
                    aVar2.K1.addListener(new s5(aVar2, z3, (byte) 0));
                    aVar2.K1.setDuration(320L);
                    aVar2.K1.setInterpolator(h63.h);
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
                dc dcVar = (dc) obj2;
                rzc rzcVar = (rzc) obj;
                if (rzcVar != null) {
                    dcVar.c0 = false;
                    kqc kqcVar = rzcVar.starref_program;
                    dcVar.e0 = kqcVar;
                    if (kqcVar == null) {
                        dcVar.c0 = true;
                        dcVar.e0 = dcVar.M0();
                        dcVar.d0 = null;
                    } else {
                        kqc kqcVar2 = new kqc();
                        dcVar.d0 = kqcVar2;
                        kqc kqcVar3 = dcVar.e0;
                        kqcVar2.commission_permille = kqcVar3.commission_permille;
                        kqcVar2.duration_months = kqcVar3.duration_months;
                    }
                }
                dcVar.S0(true);
                return;
            case 23:
                e21.u(((kc) obj2).getContext(), (String) obj);
                return;
            case 24:
                ((View) obj2).postOnAnimation((xe) obj);
                return;
            case 25:
                qy8 qy8Var = (qy8) obj;
                if (((boolean[]) obj2)[0]) {
                    qy8Var.run();
                    return;
                }
                return;
            case 26:
                ((st) obj2).k0((bad) obj);
                return;
            case 27:
                l lVar = (l) obj2;
                ev evVar = (ev) obj;
                ay ayVar = lVar.O;
                if (ayVar != null) {
                    ayVar.a(true);
                }
                if (lVar.R0 == evVar) {
                    lVar.R0 = null;
                    return;
                }
                return;
            case 28:
                ((l) obj2).W0.d();
                ((AnimatorSet) obj).start();
                return;
            default:
                ((pw) obj2).b((SpannableString) obj);
                return;
        }
    }
}
