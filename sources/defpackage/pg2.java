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
public final class pg2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public pg2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        au3 au3Var;
        Object[] objArr;
        int i;
        byte b = this.a;
        float f = 0.0f;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ex7 f2 = ex7.f(((tg2) obj2).currentAccount);
                Boolean bool = Boolean.FALSE;
                f2.k(33, (dxb) obj, 0, bool, bool);
                return;
            case 1:
                jx2 jx2Var = (jx2) obj2;
                jx2Var.H = false;
                SharedPreferences.Editor edit = mk7.w1(jx2Var.currentAccount).d4.edit();
                String str = ((sbd) obj).message;
                jx2Var.y = str;
                edit.putString("invitelink", str);
                edit.putInt("invitelinktime", (int) (System.currentTimeMillis() / 1000));
                edit.commit();
                return;
            case 2:
                bu3 bu3Var = (bu3) obj2;
                TLObject tLObject = (TLObject) obj;
                au3 au3Var2 = bu3Var.S;
                au3 au3Var3 = bu3Var.R;
                au3 au3Var4 = bu3Var.Q;
                au3 au3Var5 = bu3Var.P;
                au3 au3Var6 = bu3Var.O;
                au3 au3Var7 = bu3Var.N;
                bu3Var.I = false;
                bu3Var.getUserConfig().e0 = System.currentTimeMillis();
                bu3Var.getUserConfig().u(false);
                if (tLObject != null) {
                    t5d t5dVar = (t5d) tLObject;
                    au3Var7.d(t5dVar.low);
                    au3Var7.e = false;
                    au3Var6.d(t5dVar.medium);
                    au3Var5.d(t5dVar.high);
                    for (int i2 = 0; i2 < 3; i2++) {
                        if (i2 == 0) {
                            au3Var = au3Var4;
                        } else if (i2 == 1) {
                            au3Var = au3Var3;
                        } else {
                            au3Var = au3Var2;
                        }
                        if (au3Var.a(au3Var7)) {
                            au3Var.d(t5dVar.low);
                            au3Var.e = false;
                        } else if (au3Var.a(au3Var6)) {
                            au3Var.d(t5dVar.medium);
                        } else if (au3Var.a(au3Var5)) {
                            au3Var.d(t5dVar.high);
                        }
                    }
                    SharedPreferences.Editor edit2 = mk7.w1(bu3Var.currentAccount).d4.edit();
                    edit2.putString("mobilePreset", au3Var4.toString());
                    edit2.putString("wifiPreset", au3Var3.toString());
                    edit2.putString("roamingPreset", au3Var2.toString());
                    edit2.putString("preset0", au3Var7.toString());
                    edit2.putString("preset1", au3Var6.toString());
                    edit2.putString("preset2", au3Var5.toString());
                    edit2.commit();
                    au3Var7.toString();
                    au3Var6.toString();
                    au3Var5.toString();
                    bu3Var.g();
                    return;
                }
                return;
            case 3:
                bu3 bu3Var2 = (bu3) obj2;
                ArrayList arrayList = (ArrayList) obj;
                try {
                    SQLitePreparedStatement executeFast = bu3Var2.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE hash = ? AND id = ?");
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        executeFast.requery();
                        executeFast.bindInteger(1, ((dc7) arrayList.get(i3)).I0().dc_id);
                        executeFast.bindLong(2, ((dc7) arrayList.get(i3)).I0().id);
                        executeFast.step();
                        try {
                            pg4.I(bu3Var2.currentAccount);
                            pg4.P(((dc7) arrayList.get(i3)).k, false, true).delete();
                        } catch (Exception e) {
                            ug4.g(e, true);
                        }
                    }
                    executeFast.dispose();
                    return;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
            case 4:
                mk7.w1(((h15) obj2).currentAccount).d4(((aid) obj).updates, false);
                return;
            case 5:
                mk7 mk7Var = (mk7) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                oha sendMessagesHelper = mk7Var.getSendMessagesHelper();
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
                    aec aecVar = message.action;
                    if (aecVar instanceof thc) {
                        thc thcVar = (thc) aecVar;
                        if (thcVar.accepted || thcVar.declined) {
                            c.F(mk7Var.currentAccount).g.o(message.id, thcVar.session_id);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 6:
                fj6 D0 = fj6.D0();
                edc edcVar = ((iyc) obj).difference;
                int i4 = ((mk7) obj2).currentAccount;
                if (D0.B != null) {
                    String lowerCase = edcVar.lang_code.replace('-', '_').toLowerCase();
                    if (lowerCase.equals(D0.B.c) || lowerCase.equals(D0.B.e)) {
                        D0.b1(D0.B, edcVar, i4, false, null);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                fj6.D0().Z0(((mk7) obj2).currentAccount, ((jyc) obj).lang_code, false, null);
                return;
            case 8:
                mk7 mk7Var2 = (mk7) obj2;
                efd efdVar = (efd) obj;
                mk7Var2.o4(efdVar.updates.users, false);
                mk7Var2.h4(efdVar.updates.chats, false);
                ArrayList<bxb> arrayList2 = efdVar.updates.chats;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    mk7Var2.getNotificationCenter().k(31, Long.valueOf(efdVar.updates.chats.get(0).id));
                    qk.f(mk7Var2.currentAccount, efdVar.updates.chats.get(0), efdVar);
                    return;
                }
                mk7Var2.getNotificationCenter().k(32, new Object[0]);
                return;
            case 9:
                mk7 mk7Var3 = (mk7) obj2;
                wzb wzbVar = (wzb) obj;
                mk7Var3.getDownloadController().s(false);
                mk7Var3.c3(true);
                mk7Var3.K(true);
                mk7Var3.I3 = true;
                mk7Var3.V2 = wzbVar.megagroup_size_max;
                mk7Var3.T2 = wzbVar.chat_size_max;
                mk7Var3.W2 = wzbVar.edit_time_limit;
                mk7Var3.X2 = wzbVar.rating_e_decay;
                mk7Var3.b3 = wzbVar.stickers_recent_limit;
                mk7Var3.Y2 = wzbVar.revoke_time_limit;
                mk7Var3.Z2 = wzbVar.revoke_pm_time_limit;
                mk7Var3.a3 = wzbVar.revoke_pm_inbox;
                mk7Var3.J3 = wzbVar.fpnv_allowed;
                String str3 = wzbVar.me_url_prefix;
                mk7Var3.S2 = str3;
                boolean z = wzbVar.force_try_ipv6;
                if (str3.endsWith("/")) {
                    mk7Var3.S2 = eu2.n(1, 0, mk7Var3.S2);
                }
                boolean startsWith = mk7Var3.S2.startsWith("https://");
                String str4 = mk7Var3.S2;
                if (startsWith) {
                    mk7Var3.S2 = str4.substring(8);
                } else if (str4.startsWith("http://")) {
                    mk7Var3.S2 = mk7Var3.S2.substring(7);
                }
                mk7Var3.e3 = wzbVar.call_receive_timeout_ms;
                mk7Var3.f3 = wzbVar.call_ring_timeout_ms;
                mk7Var3.g3 = wzbVar.call_connect_timeout_ms;
                mk7Var3.h3 = wzbVar.call_packet_timeout_ms;
                mk7Var3.o3 = wzbVar.message_length_max;
                mk7Var3.p3 = wzbVar.caption_length_max;
                mk7Var3.r3 = wzbVar.preload_featured_stickers;
                String str5 = wzbVar.gif_search_username;
                if (str5 != null) {
                    mk7Var3.u3 = str5;
                }
                if (mk7Var3.v3 != null) {
                    mk7Var3.v3 = wzbVar.img_search_username;
                }
                mk7Var3.q3 = wzbVar.blocked_mode;
                mk7Var3.w3 = wzbVar.dc_txt_domain_name;
                mk7Var3.x3 = wzbVar.webfile_dc_id;
                String str6 = wzbVar.suggested_lang_code;
                if (str6 != null) {
                    String str7 = mk7Var3.y3;
                    if (str7 != null && str7.equals(str6)) {
                        objArr = null;
                    } else {
                        objArr = 1;
                    }
                    mk7Var3.y3 = wzbVar.suggested_lang_code;
                    if (objArr != null) {
                        fj6.D0().V0(mk7Var3.currentAccount, true);
                    }
                }
                yle.l1(mk7Var3.currentAccount, false);
                yle.C(false);
                if (wzbVar.static_maps_provider == null) {
                    wzbVar.static_maps_provider = "telegram";
                }
                mk7Var3.n3 = null;
                mk7Var3.k3 = 2;
                mk7Var3.l3 = 0;
                y69.r(wzbVar.static_maps_provider, new StringBuilder("map providers = "));
                String[] split = wzbVar.static_maps_provider.split(",");
                for (int i5 = 0; i5 < split.length; i5++) {
                    String[] split2 = split[i5].split("\\+");
                    if (split2.length > 0) {
                        String[] split3 = split2[0].split(":");
                        if (split3.length > 0) {
                            if ("yandex".equals(split3[0])) {
                                if (i5 == 0) {
                                    if (split2.length > 1) {
                                        mk7Var3.k3 = 3;
                                    } else {
                                        mk7Var3.k3 = 1;
                                    }
                                }
                                mk7Var3.l3 |= 4;
                            } else if ("google".equals(split3[0])) {
                                if (i5 == 0 && split2.length > 1) {
                                    mk7Var3.k3 = 4;
                                }
                                mk7Var3.l3 |= 1;
                            } else if ("telegram".equals(split3[0])) {
                                if (i5 == 0) {
                                    mk7Var3.k3 = 2;
                                }
                                mk7Var3.l3 |= 2;
                            }
                            if (split3.length > 1) {
                                mk7Var3.n3 = split3[1];
                            }
                        }
                    }
                }
                SharedPreferences.Editor edit3 = mk7Var3.d4.edit();
                edit3.putBoolean("remoteConfigLoaded", mk7Var3.I3);
                edit3.putInt("maxGroupCount", mk7Var3.T2);
                edit3.putInt("maxMegagroupCount", mk7Var3.V2);
                edit3.putInt("maxEditTime", mk7Var3.W2);
                edit3.putInt("ratingDecay", mk7Var3.X2);
                edit3.putInt("maxRecentGifsCount", mk7Var3.d3);
                edit3.putInt("maxRecentStickersCount", mk7Var3.b3);
                edit3.putInt("maxFaveStickersCount", mk7Var3.c3);
                edit3.putInt("callReceiveTimeout", mk7Var3.e3);
                edit3.putInt("callRingTimeout", mk7Var3.f3);
                edit3.putInt("callConnectTimeout", mk7Var3.g3);
                edit3.putInt("callPacketTimeout", mk7Var3.h3);
                edit3.putString("linkPrefix", mk7Var3.S2);
                edit3.putInt("maxFolderPinnedDialogsCountDefault", mk7Var3.i3);
                edit3.putInt("maxFolderPinnedDialogsCountPremium", mk7Var3.j3);
                edit3.putInt("maxMessageLength", mk7Var3.o3);
                edit3.putInt("maxCaptionLength", mk7Var3.p3);
                edit3.putBoolean("preloadFeaturedStickers", mk7Var3.r3);
                edit3.putInt("revokeTimeLimit", mk7Var3.Y2);
                edit3.putInt("revokeTimePmLimit", mk7Var3.Z2);
                edit3.putInt("mapProvider", mk7Var3.k3);
                String str8 = mk7Var3.n3;
                if (str8 != null) {
                    edit3.putString("pk", str8);
                } else {
                    edit3.remove("pk");
                }
                edit3.putBoolean("canRevokePmInbox", mk7Var3.a3);
                edit3.putBoolean("fpnvAllowed", mk7Var3.J3);
                edit3.putBoolean("blockedCountry", mk7Var3.q3);
                edit3.putString("gifSearchBot", mk7Var3.u3);
                edit3.putString("imageSearchBot", mk7Var3.v3);
                edit3.putString("dcDomainName2", mk7Var3.w3);
                edit3.putInt("webFileDatacenterId", mk7Var3.x3);
                edit3.putString("suggestedLangCode", mk7Var3.y3);
                edit3.putBoolean("forceTryIpV6", z);
                String str9 = wzbVar.autologin_token;
                mk7Var3.F3 = str9;
                edit3.putString("autologinToken", str9);
                edit3.commit();
                mk7Var3.getConnectionsManager().setForceTryIpV6(z);
                fj6 D02 = fj6.D0();
                int i6 = mk7Var3.currentAccount;
                int i7 = wzbVar.lang_pack_version;
                int i8 = wzbVar.base_lang_pack_version;
                cj6 cj6Var = D02.B;
                if (cj6Var != null && (cj6Var.i() || D02.B.j())) {
                    if (D02.B.g()) {
                        int i9 = D02.B.i;
                        if (i9 < i8) {
                            ug4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is out of date, applying (local is " + i9 + ", remote is " + i8 + ")");
                            D02.P = true;
                            cj6 cj6Var2 = D02.B;
                            D02.f(cj6Var2, cj6Var2.e, false, i6, new ui6(D02, i6, (byte) 0));
                        } else {
                            ug4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is up to date (local is " + i9 + ", remote is " + i8 + ")");
                        }
                    }
                    int i10 = D02.B.h;
                    if (i10 < i7) {
                        ug4.b("LocaleController checkUpdateForCurrentRemoteLocale version is out of date, applying (local is " + i10 + ", remote is " + i7 + ")");
                        D02.P = true;
                        cj6 cj6Var3 = D02.B;
                        D02.f(cj6Var3, cj6Var3.c, false, i6, new ui6(D02, i6, (byte) 1));
                    } else {
                        ug4.b("LocaleController checkUpdateForCurrentRemoteLocale version is up to date (local is " + i10 + ", remote is " + i7 + ")");
                    }
                }
                mk7Var3.getNotificationCenter().k(181, new Object[0]);
                return;
            case 10:
                cn7 cn7Var = (cn7) obj2;
                dc7 dc7Var = (dc7) obj;
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(dc7Var.k.getObjectSize());
                    dc7Var.k.serializeToStream(nativeByteBuffer);
                    if (dc7Var.a == 2) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    if (dc7Var.f) {
                        i |= 2;
                    }
                    SQLitePreparedStatement executeFast2 = cn7Var.b.executeFast("REPLACE INTO unread_push_messages VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                    executeFast2.requery();
                    executeFast2.bindLong(1, dc7.E0(dc7Var.k));
                    executeFast2.bindInteger(2, dc7Var.j1());
                    executeFast2.bindLong(3, dc7Var.k.random_id);
                    executeFast2.bindInteger(4, dc7Var.k.date);
                    executeFast2.bindByteBuffer(5, nativeByteBuffer);
                    CharSequence charSequence = dc7Var.v;
                    if (charSequence == null) {
                        executeFast2.bindNull(6);
                    } else {
                        executeFast2.bindString(6, charSequence.toString());
                    }
                    String str10 = dc7Var.b;
                    if (str10 == null) {
                        executeFast2.bindNull(7);
                    } else {
                        executeFast2.bindString(7, str10);
                    }
                    String str11 = dc7Var.c;
                    if (str11 == null) {
                        executeFast2.bindNull(8);
                    } else {
                        executeFast2.bindString(8, str11);
                    }
                    executeFast2.bindInteger(9, i);
                    executeFast2.bindLong(10, dc7.j2(cn7Var.currentAccount, dc7Var.k, false, false));
                    executeFast2.bindInteger(11, (dc7Var.I ? 1 : 0) + (dc7Var.J ? 1 : 0));
                    executeFast2.step();
                    nativeByteBuffer.reuse();
                    executeFast2.dispose();
                    return;
                } catch (Exception e3) {
                    cn7Var.p(e3, true);
                    return;
                }
            case 11:
                h7b.v(((oha) obj2).currentAccount, false).e0((ArrayList) obj);
                return;
            case 12:
                wwe wweVar = (wwe) obj2;
                HashMap hashMap = (HashMap) obj;
                HashSet hashSet = new HashSet();
                for (bn7 bn7Var : hashMap.keySet()) {
                    int intValue = ((Integer) hashMap.get(bn7Var)).intValue();
                    TLRPC.TL_forumTopic g = wweVar.g(-bn7Var.a, bn7Var.b);
                    if (g != null) {
                        g.read_outbox_max_id = Math.max(g.read_outbox_max_id, intValue);
                        hashSet.add(Long.valueOf(-bn7Var.a));
                        TLRPC.Message message2 = g.topMessage;
                        if (message2 != null && g.read_outbox_max_id >= message2.id) {
                            message2.unread = false;
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ex7.f(wweVar.currentAccount).k(329, (Long) it.next(), Boolean.TRUE);
                }
                return;
            case 13:
                wwe wweVar2 = (wwe) obj2;
                List list2 = (List) obj;
                sp6 sp6Var = wweVar2.e;
                HashSet hashSet2 = new HashSet();
                sp6 sp6Var2 = null;
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    twe tweVar = (twe) list2.get(i11);
                    if (tweVar.i) {
                        if (sp6Var2 == null) {
                            sp6Var2 = new sp6();
                        }
                        ArrayList arrayList3 = (ArrayList) sp6Var2.f(tweVar.b);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            sp6Var2.k(tweVar.b, arrayList3);
                        }
                        TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                        if (qe2.o0(wweVar2.currentAccount, tweVar.b)) {
                            ?? tLObject2 = new TLObject();
                            tL_forumTopic.from_id = tLObject2;
                            tLObject2.user_id = tweVar.c;
                        } else {
                            tL_forumTopic.id = (int) tweVar.c;
                        }
                        arrayList3.add(tL_forumTopic);
                    } else {
                        TLRPC.TL_forumTopic g2 = wweVar2.g(-tweVar.b, tweVar.c);
                        if (g2 != null) {
                            if (tweVar.j) {
                                int i12 = tweVar.e;
                                if (i12 >= 0) {
                                    g2.unread_count = i12;
                                }
                                int i13 = tweVar.d;
                                if (i13 >= 0) {
                                    g2.unread_mentions_count = i13;
                                }
                            } else {
                                sp6Var.l(wwe.q(g2.top_message, -tweVar.b));
                                g2.topMessage = tweVar.g;
                                g2.groupedMessages = tweVar.h;
                                int i14 = tweVar.f;
                                g2.top_message = i14;
                                g2.unread_count = tweVar.e;
                                g2.unread_mentions_count = tweVar.d;
                                sp6Var.k(wwe.q(i14, -tweVar.b), g2);
                            }
                            int i15 = tweVar.a;
                            if (i15 > 0) {
                                g2.totalMessagesCount = i15;
                            }
                            hashSet2.add(Long.valueOf(-tweVar.b));
                        }
                        if (g2 != null && tweVar.k) {
                            g2.totalMessagesCount = 0;
                            wweVar2.l(tweVar.b, tweVar.c);
                        }
                    }
                }
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    wweVar2.z(((Long) it2.next()).longValue(), true);
                }
                if (sp6Var2 != null) {
                    for (int i16 = 0; i16 < sp6Var2.m(); i16++) {
                        wweVar2.w(-sp6Var2.j(i16), (ArrayList) sp6Var2.n(i16), null);
                    }
                    return;
                }
                return;
            case 14:
                wwe wweVar3 = (wwe) obj2;
                e eVar = (e) obj;
                wweVar3.getClass();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
                String M0 = fj6.M0(2131748614, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = fj6.a0(null, null, 2131748584, Integer.valueOf(mk7.w1(wweVar3.currentAccount).r4.H1.f()));
                alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                eVar.showDialog(zeVar);
                return;
            case 15:
                urb urbVar = (urb) obj;
                rd rdVar = ((a1) obj2).q2;
                rdVar.b.remove(urbVar);
                rdVar.d();
                rdVar.c();
                ?? tLMethod = new TLMethod();
                tLMethod.tone = e3i.b(urbVar);
                tLMethod.unsave = true;
                ConnectionsManager.getInstance(rdVar.a).sendRequest(tLMethod, null);
                return;
            case 16:
                e0 e0Var = (e0) obj2;
                urb urbVar2 = (urb) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(ProfileActivity.m3(urbVar2.author_id));
                    e0Var.dismiss();
                    return;
                }
                return;
            case 17:
                ((View.OnClickListener) obj).onClick((n5) obj2);
                return;
            case 18:
                a aVar = (a) obj2;
                boolean canScrollVertically = ((m8a) obj).canScrollVertically(-1);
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
                    aVar.K1.setInterpolator(i63.h);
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
                    aVar2.K1.setInterpolator(i63.h);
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
                l2d l2dVar = (l2d) obj;
                if (l2dVar != null) {
                    dcVar.c0 = false;
                    ctc ctcVar = l2dVar.starref_program;
                    dcVar.e0 = ctcVar;
                    if (ctcVar == null) {
                        dcVar.c0 = true;
                        dcVar.e0 = dcVar.M0();
                        dcVar.d0 = null;
                    } else {
                        ctc ctcVar2 = new ctc();
                        dcVar.d0 = ctcVar2;
                        ctc ctcVar3 = dcVar.e0;
                        ctcVar2.commission_permille = ctcVar3.commission_permille;
                        ctcVar2.duration_months = ctcVar3.duration_months;
                    }
                }
                dcVar.S0(true);
                return;
            case 23:
                f21.u(((kc) obj2).getContext(), (String) obj);
                return;
            case 24:
                ((View) obj2).postOnAnimation((xe) obj);
                return;
            case 25:
                gz8 gz8Var = (gz8) obj;
                if (((boolean[]) obj2)[0]) {
                    gz8Var.run();
                    return;
                }
                return;
            case 26:
                ((st) obj2).k0((vcd) obj);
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
