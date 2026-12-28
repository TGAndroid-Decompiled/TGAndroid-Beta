package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.m;
public final class joe implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public joe(nwe nweVar, ArrayList arrayList, sd sdVar) {
        this.a = (byte) 6;
        this.b = nweVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        long j;
        TLObject f2;
        TLObject f22;
        y6f y6fVar;
        byte b = this.a;
        int i = 2;
        qzc qzcVar = null;
        int i2 = 0;
        int i3 = 0;
        boolean z = false;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                nm.g((String) obj);
                ((ooe) obj2).b(true);
                return;
            case 1:
                nm.g(xa7.i0(((nsc) obj).title, false));
                ((ooe) obj2).b(true);
                return;
            case 2:
                tte tteVar = (tte) obj2;
                ArrayList arrayList = (ArrayList) obj;
                HashSet hashSet = new HashSet();
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    wl7 wl7Var = (wl7) arrayList.get(i4);
                    long j2 = -wl7Var.a;
                    xo6 xo6Var = (xo6) tteVar.b.f(j2);
                    if (xo6Var != null) {
                        xo6Var.l(wl7Var.b);
                    }
                    ArrayList arrayList2 = (ArrayList) tteVar.a.f(j2);
                    if (arrayList2 != null) {
                        int i5 = 0;
                        while (true) {
                            if (i5 >= arrayList2.size()) {
                                break;
                            }
                            if (tteVar.getMessagesController().F2(wl7Var.a)) {
                                j = fj3.n(((TLRPC.TL_forumTopic) arrayList2.get(i5)).from_id);
                            } else {
                                j = ((TLRPC.TL_forumTopic) arrayList2.get(i5)).id;
                            }
                            if (j == wl7Var.b) {
                                arrayList2.remove(i5);
                                tteVar.getNotificationCenter().k(116, Long.valueOf(-j2), Long.valueOf(wl7Var.b));
                                hashSet.add(Long.valueOf(j2));
                            } else {
                                i5++;
                            }
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    tteVar.z(((Long) it.next()).longValue(), true);
                }
                return;
            case 3:
                Bundle bundle = new Bundle();
                uue uueVar = ((cue) obj2).b;
                bundle.putLong("dialog_id", -uueVar.a);
                bundle.putLong("topic_id", ((TLRPC.TL_forumTopic) obj).id);
                uueVar.presentFragment(new r39(bundle, null));
                return;
            case 4:
                que queVar = (que) obj2;
                String str = (String) obj;
                ArrayList arrayList3 = queVar.i0;
                uue uueVar2 = queVar.z0;
                String lowerCase = str.trim().toLowerCase();
                ArrayList arrayList4 = new ArrayList();
                int i6 = 0;
                while (true) {
                    ArrayList arrayList5 = uueVar2.b;
                    if (i6 < arrayList5.size()) {
                        if (((nue) arrayList5.get(i6)).c != null && ((nue) arrayList5.get(i6)).c.title.toLowerCase().contains(lowerCase)) {
                            arrayList4.add(((nue) arrayList5.get(i6)).c);
                            ((nue) arrayList5.get(i6)).c.searchQuery = lowerCase;
                        }
                        i6++;
                    } else {
                        arrayList3.clear();
                        arrayList3.addAll(arrayList4);
                        queVar.N();
                        if (!arrayList3.isEmpty()) {
                            queVar.r0 = false;
                            queVar.u0.b(0);
                        }
                        queVar.L(str);
                        return;
                    }
                }
                break;
            case 5:
                ave aveVar = ((wue) obj2).b.a;
                aveVar.e.remove(Integer.valueOf(((TLRPC.TL_forumTopic) obj).id));
                aveVar.i0();
                return;
            case 6:
                nwe nweVar = (nwe) obj2;
                gj7.w1(nweVar.e).m4.e((ArrayList) obj, -nweVar.f);
                return;
            case 7:
                gj7.w1(((nwe) obj2).e).j3(0, ((ezc) obj).chats.get(0).id, true);
                return;
            case 8:
                hd2 hd2Var = (hd2) obj2;
                ged gedVar = (ged) obj;
                if (hd2Var != null) {
                    if (gedVar.trial_remains_num > 0) {
                        i = 1;
                    }
                    hd2Var.X(i);
                    return;
                }
                return;
            case 9:
                yv7 yv7Var = (yv7) obj2;
                uxe uxeVar = (uxe) obj;
                yv7Var.n(uxeVar, 145);
                yv7Var.n(uxeVar, 146);
                return;
            case 10:
                iye iyeVar = (iye) obj2;
                yu9 yu9Var = iyeVar.e;
                oh9 g = ((bv5) obj).g();
                w37 w37Var = iyeVar.d;
                rd3 rd3Var = (rd3) yu9Var.b;
                cb4 cb4Var = rd3Var.o;
                kkh.a(cb4Var, g, (String) w37Var.c, (String) w37Var.d);
                ph8 ph8Var = rd3Var.h;
                eb4 a = cb4Var.a();
                eye eyeVar = (eye) ph8Var.b;
                eyeVar.c();
                eyeVar.f.e(-1, new uce(ph8Var, a));
                if (eyeVar.a()) {
                    ny3 ny3Var = eyeVar.s;
                    ny3Var.getClass();
                    ny3Var.g(a);
                }
                eyeVar.o = null;
                return;
            case 11:
                yye yyeVar = (yye) obj2;
                TLObject tLObject = (TLObject) obj;
                xr9 xr9Var = yyeVar.r1;
                yyeVar.k1 = null;
                if (tLObject instanceof hed) {
                    hed hedVar = (hed) tLObject;
                    if (!hedVar.result.isEmpty() && hedVar.result.get(0) != null) {
                        yyeVar.N1 = false;
                        ylc ylcVar = hedVar.result.get(0);
                        if (xr9Var != null) {
                            xr9Var.set(ylcVar);
                            yyeVar.G1.D(xr9Var);
                            return;
                        }
                        return;
                    }
                }
                if (yyeVar.N1) {
                    yyeVar.dismiss();
                    yv7.e().k(302, 1, ki6.M0(2131743395, null));
                    return;
                }
                emb.w(null, 2131743395, new u41((FrameLayout) yyeVar.b, yyeVar.K0), null);
                uye uyeVar = yyeVar.v1.e;
                String str2 = yyeVar.u1;
                yyeVar.t1 = str2;
                uyeVar.setText(yye.G0(str2, null, null));
                return;
            case 12:
                ct1 ct1Var = (ct1) obj2;
                ((m8) obj).d(true);
                mze.a(ct1Var.getContext(), ct1Var.d);
                return;
            case 13:
                ((i0f) obj).L(((ct1) obj2).b, false, false);
                return;
            case 14:
                ((TwoStepVerificationActivity) obj2).r0((ind) obj);
                return;
            case 15:
                ((TwoStepVerificationActivity) obj2).y0((TLRPC.TL_error) obj);
                return;
            case 16:
                ((TwoStepVerificationActivity) obj2).z0((byte[]) obj);
                return;
            case 17:
                ((q2f) obj2).v0((String) obj);
                return;
            case 18:
                Runnable runnable = (Runnable) obj;
                for (hm2 hm2Var : ((q2f) obj2).s.f) {
                    hm2Var.E(0.0f);
                }
                runnable.run();
                return;
            case 19:
                UndoView undoView = (UndoView) obj2;
                TLObject tLObject2 = (TLObject) obj;
                int i7 = UndoView.m0;
                if (tLObject2 instanceof cfd) {
                    undoView.s.presentFragment(new m((cfd) tLObject2));
                    return;
                }
                return;
            case 20:
                ((d3f) obj2).E.onClick((wfe) obj);
                return;
            case 21:
                z4f z4fVar = (z4f) obj2;
                TLObject tLObject3 = (TLObject) obj;
                a5f a5fVar = z4fVar.g;
                z4fVar.f = -1;
                z4fVar.d = false;
                if (tLObject3 instanceof lgd) {
                    lgd lgdVar = (lgd) tLObject3;
                    gj7.w1(a5fVar.a).q4(lgdVar.users, false);
                    gj7.w1(a5fVar.a).j4(lgdVar.chats, false);
                    ArrayList<TL_stars.StarGift> arrayList6 = lgdVar.gifts;
                    int size = arrayList6.size();
                    int i8 = 0;
                    while (i8 < size) {
                        TL_stars.StarGift starGift = arrayList6.get(i8);
                        i8++;
                        TL_stars.StarGift starGift2 = starGift;
                        if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                            dmc dmcVar = new dmc();
                            dmcVar.gift = starGift2;
                            dmcVar.name_hidden = true;
                            z4fVar.b.add(dmcVar);
                        }
                    }
                    String str3 = lgdVar.next_offset;
                    z4fVar.c = str3;
                    z4fVar.e = (TextUtils.isEmpty(str3) || lgdVar.gifts.isEmpty()) ? true : true;
                } else {
                    z4fVar.e = true;
                }
                a5fVar.V1.O(true);
                nm.i3(new dwe(a5fVar, (byte) 10), 150L);
                return;
            case 22:
                b6f b6fVar = (b6f) obj2;
                TLObject tLObject4 = (TLObject) obj;
                b6fVar.getClass();
                if (tLObject4 != null) {
                    b6fVar.t0 = ((xxb) tLObject4).period / 60;
                    b6fVar.getNotificationCenter().k(331, new Object[0]);
                    b6fVar.u0 = false;
                    b6fVar.v0 = System.currentTimeMillis();
                    return;
                }
                return;
            case 23:
                f6f f6fVar = (f6f) obj2;
                TLObject tLObject5 = (TLObject) obj;
                ArrayList arrayList7 = f6fVar.e;
                ArrayList arrayList8 = f6fVar.d;
                if (tLObject5 instanceof uad) {
                    arrayList8.clear();
                    arrayList8.addAll(((uad) tLObject5).chats);
                }
                gj7.w1(f6fVar.a).j4(arrayList8, false);
                f6fVar.c = false;
                f6fVar.b = true;
                int size2 = arrayList7.size();
                while (i3 < size2) {
                    Object obj3 = arrayList7.get(i3);
                    i3++;
                    ((Runnable) obj3).run();
                }
                arrayList7.clear();
                return;
            case 24:
                u6f u6fVar = (u6f) obj2;
                TLObject tLObject6 = (TLObject) obj;
                ArrayList arrayList9 = u6fVar.d2;
                arrayList9.clear();
                u6fVar.p2 = -1;
                if (tLObject6 instanceof j7d) {
                    j7d j7dVar = (j7d) tLObject6;
                    gj7 w1 = gj7.w1(u6fVar.a);
                    w1.q4(j7dVar.users, false);
                    w1.j4(j7dVar.chats, false);
                    HashSet hashSet2 = new HashSet();
                    ArrayList<cic> arrayList10 = j7dVar.my_results;
                    int size3 = arrayList10.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        cic cicVar = arrayList10.get(i9);
                        i9++;
                        long n = fj3.n(cicVar);
                        if (!hashSet2.contains(Long.valueOf(n)) && (f22 = w1.f2(n)) != null) {
                            arrayList9.add(f22);
                            hashSet2.add(Long.valueOf(n));
                        }
                    }
                    ArrayList<cic> arrayList11 = j7dVar.results;
                    int size4 = arrayList11.size();
                    while (i2 < size4) {
                        cic cicVar2 = arrayList11.get(i2);
                        i2++;
                        long n2 = fj3.n(cicVar2);
                        if (!hashSet2.contains(Long.valueOf(n2)) && (f2 = w1.f2(n2)) != null) {
                            arrayList9.add(f2);
                            hashSet2.add(Long.valueOf(n2));
                        }
                    }
                }
                u6fVar.c1(true, true);
                return;
            case 25:
                d7f d7fVar = (d7f) obj2;
                d7fVar.a((ewf) obj);
                if (d7fVar.l && (y6fVar = d7fVar.m) != null) {
                    y6fVar.run();
                    return;
                }
                return;
            case 26:
                ((d7f) obj2).l = false;
                ((e7f) obj).dismiss();
                return;
            case 27:
                d7f d7fVar2 = (d7f) obj2;
                TLObject tLObject7 = (TLObject) obj;
                StringBuilder sb = new StringBuilder("@");
                String str4 = d7fVar2.d;
                sb.append(str4);
                String sb2 = sb.toString();
                if (tLObject7 instanceof qzc) {
                    qzcVar = (qzc) tLObject7;
                }
                boolean v = n6f.v(qzcVar);
                ze zeVar = new ze(3, d7fVar2.f, d7fVar2.a);
                boolean[] zArr = new boolean[1];
                int i10 = d7fVar2.b;
                jc5 jc5Var = new jc5(zArr, zeVar, v, d7fVar2, tLObject7, sb2);
                ?? tLMethod = new TLMethod();
                tLMethod.username = str4;
                tLMethod.peer = gj7.r1(tLObject7);
                zeVar.setOnCancelListener(new wg(zArr, d7fVar2, ConnectionsManager.getInstance(i10).sendRequest(tLMethod, new b95(jc5Var, (byte) 1), 1024)));
                zeVar.r(300L);
                return;
            case 28:
                d7f d7fVar3 = (d7f) obj2;
                i8d i8dVar = (i8d) obj;
                c F = c.F(d7fVar3.b);
                String str5 = "@" + d7fVar3.d;
                long C = F.C();
                long j3 = i8dVar.amount;
                if (C < j3) {
                    f7f.k().t(ki6.a0(null, null, 2131749476, c.t(i8dVar.amount, false)), null).j();
                    return;
                }
                ma5 ma5Var = new ma5(i8dVar.nft_address, j3, i8dVar.payload, null, 3);
                ze zeVar2 = new ze(3, d7fVar3.f, d7fVar3.a);
                F.w0(ma5Var, new ee(zeVar2, (byte) 2), new bw0(zeVar2, d7fVar3, ma5Var, str5, false, (byte) 24), new joe(zeVar2, str5, (byte) 29));
                return;
            default:
                ((ze) obj2).dismiss();
                h50.w(ki6.a0(null, null, 2131750406, (String) obj), f7f.k(), 2131623990, 36);
                return;
        }
    }

    public joe(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
