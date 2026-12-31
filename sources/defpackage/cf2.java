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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.l;
public final class cf2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public cf2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        ks3 ks3Var;
        Object[] objArr;
        int i;
        byte b = this.a;
        float f = 0.0f;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ws7 f2 = ws7.f(((gf2) obj2).currentAccount);
                Boolean bool = Boolean.FALSE;
                f2.k(33, (lqb) obj, 0, bool, bool);
                return;
            case 1:
                uv2 uv2Var = (uv2) obj2;
                uv2Var.H = false;
                SharedPreferences.Editor edit = gg7.w1(uv2Var.currentAccount).d4.edit();
                String str = ((vjd) obj).message;
                uv2Var.y = str;
                edit.putString("invitelink", str);
                edit.putInt("invitelinktime", (int) (System.currentTimeMillis() / 1000));
                edit.commit();
                return;
            case 2:
                ls3 ls3Var = (ls3) obj2;
                TLObject tLObject = (TLObject) obj;
                ks3 ks3Var2 = ls3Var.S;
                ks3 ks3Var3 = ls3Var.R;
                ks3 ks3Var4 = ls3Var.Q;
                ks3 ks3Var5 = ls3Var.P;
                ks3 ks3Var6 = ls3Var.O;
                ks3 ks3Var7 = ls3Var.N;
                ls3Var.I = false;
                ls3Var.getUserConfig().e0 = System.currentTimeMillis();
                ls3Var.getUserConfig().u(false);
                if (tLObject != null) {
                    vdd vddVar = (vdd) tLObject;
                    ks3Var7.d(vddVar.low);
                    ks3Var7.e = false;
                    ks3Var6.d(vddVar.medium);
                    ks3Var5.d(vddVar.high);
                    for (int i2 = 0; i2 < 3; i2++) {
                        if (i2 == 0) {
                            ks3Var = ks3Var4;
                        } else if (i2 == 1) {
                            ks3Var = ks3Var3;
                        } else {
                            ks3Var = ks3Var2;
                        }
                        if (ks3Var.a(ks3Var7)) {
                            ks3Var.d(vddVar.low);
                            ks3Var.e = false;
                        } else if (ks3Var.a(ks3Var6)) {
                            ks3Var.d(vddVar.medium);
                        } else if (ks3Var.a(ks3Var5)) {
                            ks3Var.d(vddVar.high);
                        }
                    }
                    SharedPreferences.Editor edit2 = gg7.w1(ls3Var.currentAccount).d4.edit();
                    edit2.putString("mobilePreset", ks3Var4.toString());
                    edit2.putString("wifiPreset", ks3Var3.toString());
                    edit2.putString("roamingPreset", ks3Var2.toString());
                    edit2.putString("preset0", ks3Var7.toString());
                    edit2.putString("preset1", ks3Var6.toString());
                    edit2.putString("preset2", ks3Var5.toString());
                    edit2.commit();
                    ks3Var7.toString();
                    ks3Var6.toString();
                    ks3Var5.toString();
                    ls3Var.g();
                    return;
                }
                return;
            case 3:
                ls3 ls3Var2 = (ls3) obj2;
                ArrayList arrayList = (ArrayList) obj;
                try {
                    SQLitePreparedStatement executeFast = ls3Var2.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE hash = ? AND id = ?");
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        executeFast.requery();
                        executeFast.bindInteger(1, ((z77) arrayList.get(i3)).I0().dc_id);
                        executeFast.bindLong(2, ((z77) arrayList.get(i3)).I0().id);
                        executeFast.step();
                        try {
                            le4.I(ls3Var2.currentAccount);
                            le4.P(((z77) arrayList.get(i3)).k, false, true).delete();
                        } catch (Exception e) {
                            qe4.g(e, true);
                        }
                    }
                    executeFast.dispose();
                    return;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
            case 4:
                gg7.w1(((ry4) obj2).currentAccount).d4(((pqd) obj).updates, false);
                return;
            case 5:
                gg7 gg7Var = (gg7) obj2;
                fac facVar = (fac) obj;
                hba sendMessagesHelper = gg7Var.getSendMessagesHelper();
                sendMessagesHelper.getClass();
                if (facVar.reply_markup != null) {
                    List<String> list = (List) sendMessagesHelper.s.remove(facVar.dialog_id + "_" + facVar.id);
                    if (list != null) {
                        for (String str2 : list) {
                            sendMessagesHelper.r.remove(str2);
                        }
                    }
                }
                if (!facVar.out && facVar.dialog_id == 777000) {
                    gac gacVar = facVar.action;
                    if (gacVar instanceof cec) {
                        cec cecVar = (cec) gacVar;
                        if (cecVar.accepted || cecVar.declined) {
                            c.F(gg7Var.currentAccount).g.o(facVar.id, cecVar.session_id);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 6:
                rf6 D0 = rf6.D0();
                j9c j9cVar = ((q4d) obj).difference;
                int i4 = ((gg7) obj2).currentAccount;
                if (D0.B != null) {
                    String lowerCase = j9cVar.lang_code.replace('-', '_').toLowerCase();
                    if (lowerCase.equals(D0.B.c) || lowerCase.equals(D0.B.e)) {
                        D0.b1(D0.B, j9cVar, i4, false, null);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                rf6.D0().Z0(((gg7) obj2).currentAccount, ((r4d) obj).lang_code, false, null);
                return;
            case 8:
                gg7 gg7Var2 = (gg7) obj2;
                lnd lndVar = (lnd) obj;
                gg7Var2.o4(lndVar.updates.users, false);
                gg7Var2.h4(lndVar.updates.chats, false);
                ArrayList<iqb> arrayList2 = lndVar.updates.chats;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    gg7Var2.getNotificationCenter().k(31, Long.valueOf(lndVar.updates.chats.get(0).id));
                    sk.f(gg7Var2.currentAccount, lndVar.updates.chats.get(0), lndVar);
                    return;
                }
                gg7Var2.getNotificationCenter().k(32, new Object[0]);
                return;
            case 9:
                gg7 gg7Var3 = (gg7) obj2;
                gub gubVar = (gub) obj;
                gg7Var3.getDownloadController().s(false);
                gg7Var3.c3(true);
                gg7Var3.K(true);
                gg7Var3.I3 = true;
                gg7Var3.V2 = gubVar.megagroup_size_max;
                gg7Var3.T2 = gubVar.chat_size_max;
                gg7Var3.W2 = gubVar.edit_time_limit;
                gg7Var3.X2 = gubVar.rating_e_decay;
                gg7Var3.b3 = gubVar.stickers_recent_limit;
                gg7Var3.Y2 = gubVar.revoke_time_limit;
                gg7Var3.Z2 = gubVar.revoke_pm_time_limit;
                gg7Var3.a3 = gubVar.revoke_pm_inbox;
                gg7Var3.J3 = gubVar.fpnv_allowed;
                String str3 = gubVar.me_url_prefix;
                gg7Var3.S2 = str3;
                boolean z = gubVar.force_try_ipv6;
                if (str3.endsWith("/")) {
                    gg7Var3.S2 = os2.n(1, 0, gg7Var3.S2);
                }
                boolean startsWith = gg7Var3.S2.startsWith("https://");
                String str4 = gg7Var3.S2;
                if (startsWith) {
                    gg7Var3.S2 = str4.substring(8);
                } else if (str4.startsWith("http://")) {
                    gg7Var3.S2 = gg7Var3.S2.substring(7);
                }
                gg7Var3.e3 = gubVar.call_receive_timeout_ms;
                gg7Var3.f3 = gubVar.call_ring_timeout_ms;
                gg7Var3.g3 = gubVar.call_connect_timeout_ms;
                gg7Var3.h3 = gubVar.call_packet_timeout_ms;
                gg7Var3.o3 = gubVar.message_length_max;
                gg7Var3.p3 = gubVar.caption_length_max;
                gg7Var3.r3 = gubVar.preload_featured_stickers;
                String str5 = gubVar.gif_search_username;
                if (str5 != null) {
                    gg7Var3.u3 = str5;
                }
                if (gg7Var3.v3 != null) {
                    gg7Var3.v3 = gubVar.img_search_username;
                }
                gg7Var3.q3 = gubVar.blocked_mode;
                gg7Var3.w3 = gubVar.dc_txt_domain_name;
                gg7Var3.x3 = gubVar.webfile_dc_id;
                String str6 = gubVar.suggested_lang_code;
                if (str6 != null) {
                    String str7 = gg7Var3.y3;
                    if (str7 != null && str7.equals(str6)) {
                        objArr = null;
                    } else {
                        objArr = 1;
                    }
                    gg7Var3.y3 = gubVar.suggested_lang_code;
                    if (objArr != null) {
                        rf6.D0().V0(gg7Var3.currentAccount, true);
                    }
                }
                ave.l1(gg7Var3.currentAccount, false);
                ave.C(false);
                if (gubVar.static_maps_provider == null) {
                    gubVar.static_maps_provider = "telegram";
                }
                gg7Var3.n3 = null;
                gg7Var3.k3 = 2;
                gg7Var3.l3 = 0;
                dd8.q(gubVar.static_maps_provider, new StringBuilder("map providers = "));
                String[] split = gubVar.static_maps_provider.split(",");
                for (int i5 = 0; i5 < split.length; i5++) {
                    String[] split2 = split[i5].split("\\+");
                    if (split2.length > 0) {
                        String[] split3 = split2[0].split(":");
                        if (split3.length > 0) {
                            if ("yandex".equals(split3[0])) {
                                if (i5 == 0) {
                                    if (split2.length > 1) {
                                        gg7Var3.k3 = 3;
                                    } else {
                                        gg7Var3.k3 = 1;
                                    }
                                }
                                gg7Var3.l3 |= 4;
                            } else if ("google".equals(split3[0])) {
                                if (i5 == 0 && split2.length > 1) {
                                    gg7Var3.k3 = 4;
                                }
                                gg7Var3.l3 |= 1;
                            } else if ("telegram".equals(split3[0])) {
                                if (i5 == 0) {
                                    gg7Var3.k3 = 2;
                                }
                                gg7Var3.l3 |= 2;
                            }
                            if (split3.length > 1) {
                                gg7Var3.n3 = split3[1];
                            }
                        }
                    }
                }
                SharedPreferences.Editor edit3 = gg7Var3.d4.edit();
                edit3.putBoolean("remoteConfigLoaded", gg7Var3.I3);
                edit3.putInt("maxGroupCount", gg7Var3.T2);
                edit3.putInt("maxMegagroupCount", gg7Var3.V2);
                edit3.putInt("maxEditTime", gg7Var3.W2);
                edit3.putInt("ratingDecay", gg7Var3.X2);
                edit3.putInt("maxRecentGifsCount", gg7Var3.d3);
                edit3.putInt("maxRecentStickersCount", gg7Var3.b3);
                edit3.putInt("maxFaveStickersCount", gg7Var3.c3);
                edit3.putInt("callReceiveTimeout", gg7Var3.e3);
                edit3.putInt("callRingTimeout", gg7Var3.f3);
                edit3.putInt("callConnectTimeout", gg7Var3.g3);
                edit3.putInt("callPacketTimeout", gg7Var3.h3);
                edit3.putString("linkPrefix", gg7Var3.S2);
                edit3.putInt("maxFolderPinnedDialogsCountDefault", gg7Var3.i3);
                edit3.putInt("maxFolderPinnedDialogsCountPremium", gg7Var3.j3);
                edit3.putInt("maxMessageLength", gg7Var3.o3);
                edit3.putInt("maxCaptionLength", gg7Var3.p3);
                edit3.putBoolean("preloadFeaturedStickers", gg7Var3.r3);
                edit3.putInt("revokeTimeLimit", gg7Var3.Y2);
                edit3.putInt("revokeTimePmLimit", gg7Var3.Z2);
                edit3.putInt("mapProvider", gg7Var3.k3);
                String str8 = gg7Var3.n3;
                if (str8 != null) {
                    edit3.putString("pk", str8);
                } else {
                    edit3.remove("pk");
                }
                edit3.putBoolean("canRevokePmInbox", gg7Var3.a3);
                edit3.putBoolean("fpnvAllowed", gg7Var3.J3);
                edit3.putBoolean("blockedCountry", gg7Var3.q3);
                edit3.putString("gifSearchBot", gg7Var3.u3);
                edit3.putString("imageSearchBot", gg7Var3.v3);
                edit3.putString("dcDomainName2", gg7Var3.w3);
                edit3.putInt("webFileDatacenterId", gg7Var3.x3);
                edit3.putString("suggestedLangCode", gg7Var3.y3);
                edit3.putBoolean("forceTryIpV6", z);
                String str9 = gubVar.autologin_token;
                gg7Var3.F3 = str9;
                edit3.putString("autologinToken", str9);
                edit3.commit();
                gg7Var3.getConnectionsManager().setForceTryIpV6(z);
                rf6 D02 = rf6.D0();
                int i6 = gg7Var3.currentAccount;
                int i7 = gubVar.lang_pack_version;
                int i8 = gubVar.base_lang_pack_version;
                of6 of6Var = D02.B;
                if (of6Var != null && (of6Var.i() || D02.B.j())) {
                    if (D02.B.g()) {
                        int i9 = D02.B.i;
                        if (i9 < i8) {
                            qe4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is out of date, applying (local is " + i9 + ", remote is " + i8 + ")");
                            D02.P = true;
                            of6 of6Var2 = D02.B;
                            D02.f(of6Var2, of6Var2.e, false, i6, new gf6(D02, i6, (byte) 0));
                        } else {
                            qe4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is up to date (local is " + i9 + ", remote is " + i8 + ")");
                        }
                    }
                    int i10 = D02.B.h;
                    if (i10 < i7) {
                        qe4.b("LocaleController checkUpdateForCurrentRemoteLocale version is out of date, applying (local is " + i10 + ", remote is " + i7 + ")");
                        D02.P = true;
                        of6 of6Var3 = D02.B;
                        D02.f(of6Var3, of6Var3.c, false, i6, new gf6(D02, i6, (byte) 1));
                    } else {
                        qe4.b("LocaleController checkUpdateForCurrentRemoteLocale version is up to date (local is " + i10 + ", remote is " + i7 + ")");
                    }
                }
                gg7Var3.getNotificationCenter().k(181, new Object[0]);
                return;
            case 10:
                wi7 wi7Var = (wi7) obj2;
                z77 z77Var = (z77) obj;
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(z77Var.k.getObjectSize());
                    z77Var.k.serializeToStream(nativeByteBuffer);
                    if (z77Var.a == 2) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    if (z77Var.f) {
                        i |= 2;
                    }
                    SQLitePreparedStatement executeFast2 = wi7Var.b.executeFast("REPLACE INTO unread_push_messages VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                    executeFast2.requery();
                    executeFast2.bindLong(1, z77.E0(z77Var.k));
                    executeFast2.bindInteger(2, z77Var.j1());
                    executeFast2.bindLong(3, z77Var.k.random_id);
                    executeFast2.bindInteger(4, z77Var.k.date);
                    executeFast2.bindByteBuffer(5, nativeByteBuffer);
                    CharSequence charSequence = z77Var.v;
                    if (charSequence == null) {
                        executeFast2.bindNull(6);
                    } else {
                        executeFast2.bindString(6, charSequence.toString());
                    }
                    String str10 = z77Var.b;
                    if (str10 == null) {
                        executeFast2.bindNull(7);
                    } else {
                        executeFast2.bindString(7, str10);
                    }
                    String str11 = z77Var.c;
                    if (str11 == null) {
                        executeFast2.bindNull(8);
                    } else {
                        executeFast2.bindString(8, str11);
                    }
                    executeFast2.bindInteger(9, i);
                    executeFast2.bindLong(10, z77.j2(wi7Var.currentAccount, z77Var.k, false, false));
                    executeFast2.bindInteger(11, (z77Var.I ? 1 : 0) + (z77Var.J ? 1 : 0));
                    executeFast2.step();
                    nativeByteBuffer.reuse();
                    executeFast2.dispose();
                    return;
                } catch (Exception e3) {
                    wi7Var.p(e3, true);
                    return;
                }
            case 11:
                l0b.v(((hba) obj2).currentAccount, false).e0((ArrayList) obj);
                return;
            case 12:
                r5f r5fVar = (r5f) obj2;
                HashMap hashMap = (HashMap) obj;
                HashSet hashSet = new HashSet();
                for (vi7 vi7Var : hashMap.keySet()) {
                    int intValue = ((Integer) hashMap.get(vi7Var)).intValue();
                    fyb g = r5fVar.g(-vi7Var.a, vi7Var.b);
                    if (g != null) {
                        g.read_outbox_max_id = Math.max(g.read_outbox_max_id, intValue);
                        hashSet.add(Long.valueOf(-vi7Var.a));
                        fac facVar2 = g.topMessage;
                        if (facVar2 != null && g.read_outbox_max_id >= facVar2.id) {
                            facVar2.unread = false;
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ws7.f(r5fVar.currentAccount).k(329, (Long) it.next(), Boolean.TRUE);
                }
                return;
            case 13:
                r5f r5fVar2 = (r5f) obj2;
                List list2 = (List) obj;
                bm6 bm6Var = r5fVar2.e;
                HashSet hashSet2 = new HashSet();
                bm6 bm6Var2 = null;
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    o5f o5fVar = (o5f) list2.get(i11);
                    if (o5fVar.i) {
                        if (bm6Var2 == null) {
                            bm6Var2 = new bm6();
                        }
                        ArrayList arrayList3 = (ArrayList) bm6Var2.f(o5fVar.b);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            bm6Var2.k(o5fVar.b, arrayList3);
                        }
                        ?? tLObject2 = new TLObject();
                        if (gd2.o0(r5fVar2.currentAccount, o5fVar.b)) {
                            ?? tLObject3 = new TLObject();
                            tLObject2.from_id = tLObject3;
                            tLObject3.user_id = o5fVar.c;
                        } else {
                            tLObject2.id = (int) o5fVar.c;
                        }
                        arrayList3.add(tLObject2);
                    } else {
                        fyb g2 = r5fVar2.g(-o5fVar.b, o5fVar.c);
                        if (g2 != null) {
                            if (o5fVar.j) {
                                int i12 = o5fVar.e;
                                if (i12 >= 0) {
                                    g2.unread_count = i12;
                                }
                                int i13 = o5fVar.d;
                                if (i13 >= 0) {
                                    g2.unread_mentions_count = i13;
                                }
                            } else {
                                bm6Var.l(r5f.q(g2.top_message, -o5fVar.b));
                                g2.topMessage = o5fVar.g;
                                g2.groupedMessages = o5fVar.h;
                                int i14 = o5fVar.f;
                                g2.top_message = i14;
                                g2.unread_count = o5fVar.e;
                                g2.unread_mentions_count = o5fVar.d;
                                bm6Var.k(r5f.q(i14, -o5fVar.b), g2);
                            }
                            int i15 = o5fVar.a;
                            if (i15 > 0) {
                                g2.totalMessagesCount = i15;
                            }
                            hashSet2.add(Long.valueOf(-o5fVar.b));
                        }
                        if (g2 != null && o5fVar.k) {
                            g2.totalMessagesCount = 0;
                            r5fVar2.l(o5fVar.b, o5fVar.c);
                        }
                    }
                }
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    r5fVar2.z(((Long) it2.next()).longValue(), true);
                }
                if (bm6Var2 != null) {
                    for (int i16 = 0; i16 < bm6Var2.m(); i16++) {
                        r5fVar2.w(-bm6Var2.j(i16), (ArrayList) bm6Var2.n(i16), null);
                    }
                    return;
                }
                return;
            case 14:
                r5f r5fVar3 = (r5f) obj2;
                e eVar = (e) obj;
                r5fVar3.getClass();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
                String M0 = rf6.M0(2131748614, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = rf6.a0(null, null, 2131748584, Integer.valueOf(gg7.w1(r5fVar3.currentAccount).r4.H1.f()));
                alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                eVar.showDialog(bfVar);
                return;
            case 15:
                kkb kkbVar = (kkb) obj;
                td tdVar = ((a1) obj2).q2;
                tdVar.b.remove(kkbVar);
                tdVar.d();
                tdVar.c();
                ?? tLMethod = new TLMethod();
                tLMethod.tone = kbi.b(kkbVar);
                tLMethod.unsave = true;
                ConnectionsManager.getInstance(tdVar.a).sendRequest(tLMethod, null);
                return;
            case 16:
                e0 e0Var = (e0) obj2;
                kkb kkbVar2 = (kkb) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(ProfileActivity.m3(kkbVar2.author_id));
                    e0Var.dismiss();
                    return;
                }
                return;
            case 17:
                ((View.OnClickListener) obj).onClick((p5) obj2);
                return;
            case 18:
                a aVar = (a) obj2;
                boolean canScrollVertically = ((l2a) obj).canScrollVertically(-1);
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
                    ofFloat.addUpdateListener(new s5(aVar, (byte) 4));
                    aVar.K1.addListener(new u5(aVar, z2, (byte) 1));
                    aVar.K1.setDuration(320L);
                    aVar.K1.setInterpolator(t43.h);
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
                    ofFloat2.addUpdateListener(new s5(aVar2, (byte) 3));
                    aVar2.K1.addListener(new u5(aVar2, z3, (byte) 0));
                    aVar2.K1.setDuration(320L);
                    aVar2.K1.setInterpolator(t43.h);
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
                t8d t8dVar = (t8d) obj;
                if (t8dVar != null) {
                    fcVar.c0 = false;
                    wxc wxcVar = t8dVar.starref_program;
                    fcVar.e0 = wxcVar;
                    if (wxcVar == null) {
                        fcVar.c0 = true;
                        fcVar.e0 = fcVar.M0();
                        fcVar.d0 = null;
                    } else {
                        wxc wxcVar2 = new wxc();
                        fcVar.d0 = wxcVar2;
                        wxc wxcVar3 = fcVar.e0;
                        wxcVar2.commission_permille = wxcVar3.commission_permille;
                        wxcVar2.duration_months = wxcVar3.duration_months;
                    }
                }
                fcVar.S0(true);
                return;
            case 23:
                j4h.u(((lc) obj2).getContext(), (String) obj);
                return;
            case 24:
                ((View) obj2).postOnAnimation((ze) obj);
                return;
            case 25:
                nv8 nv8Var = (nv8) obj;
                if (((boolean[]) obj2)[0]) {
                    nv8Var.run();
                    return;
                }
                return;
            case 26:
                ((tt) obj2).j0((bld) obj);
                return;
            case 27:
                l lVar = (l) obj2;
                fv fvVar = (fv) obj;
                wx wxVar = lVar.O;
                if (wxVar != null) {
                    wxVar.a(true);
                }
                if (lVar.R0 == fvVar) {
                    lVar.R0 = null;
                    return;
                }
                return;
            case 28:
                ((l) obj2).W0.d();
                ((AnimatorSet) obj).start();
                return;
            default:
                ((nw) obj2).b((SpannableString) obj);
                return;
        }
    }
}
