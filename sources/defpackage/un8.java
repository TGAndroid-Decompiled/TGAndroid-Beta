package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class un8 implements rjf {
    public final byte a;
    public final Object b;

    public un8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        ny9 ny9Var = (ny9) this.b;
        ny9Var.c = (Bitmap) obj;
        Paint paint = new Paint(1);
        ny9Var.e = paint;
        Bitmap bitmap = ny9Var.c;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        ny9Var.d = bitmapShader;
        paint.setShader(bitmapShader);
        ny9Var.f = new Matrix();
        f45 f45Var = ny9Var.h;
        f45Var.b((Bitmap) obj2);
        pm0.d(f45Var, ny9Var.s);
        ViewGroup viewGroup = ny9Var.H;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }

    private final void c(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        int i2;
        boolean z4;
        boolean z5;
        int i3;
        int i4;
        boolean z6;
        boolean z7;
        y5a y5aVar = (y5a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        kgf kgfVar = (kgf) obj2;
        x5a x5aVar = y5aVar.a2;
        x5a x5aVar2 = y5aVar.Z1;
        s8d s8dVar = y5aVar.S1;
        x5a x5aVar3 = y5aVar.Y1;
        if (x5aVar3 != null) {
            ArrayList arrayList2 = x5aVar3.d;
            if (x5aVar2 != null) {
                ArrayList arrayList3 = x5aVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(zhf.h(y5aVar.a).e()));
                arrayList.add(aff.G(3, pm.M(64.0f)));
                int i5 = 29;
                if (x5aVar != null && !TextUtils.isEmpty(x5aVar.c.q)) {
                    ArrayList arrayList4 = x5aVar.d;
                    int size = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj3 = arrayList4.get(i6);
                        i6++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(nth.d(tLObject)))) {
                            hashSet.add(Long.valueOf(nth.d(tLObject)));
                            aff x = aff.x(tLObject);
                            if (nth.d(tLObject) == nth.d(y5aVar.U1)) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            x.N(z7);
                            arrayList.add(x);
                        }
                    }
                    if (x5aVar.f) {
                        arrayList.add(aff.p(29));
                        arrayList.add(aff.p(29));
                        arrayList.add(aff.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(aff.k(y5aVar.X1));
                        return;
                    }
                    return;
                }
                if (s8dVar != null) {
                    int size2 = arrayList2.size();
                    int i7 = 0;
                    while (true) {
                        if (i7 >= size2) {
                            break;
                        }
                        Object obj4 = arrayList2.get(i7);
                        i7++;
                        if (nth.d((TLObject) obj4) == nth.d(s8dVar)) {
                            if (!hashSet.contains(Long.valueOf(nth.d(s8dVar)))) {
                                if (gd2.V(y5aVar.R1)) {
                                    i4 = 2131752453;
                                } else {
                                    i4 = 2131749141;
                                }
                                arrayList.add(aff.s(rf6.M0(i4, null)));
                                hashSet.add(Long.valueOf(nth.d(s8dVar)));
                                aff x2 = aff.x(s8dVar);
                                if (nth.d(s8dVar) == nth.d(y5aVar.U1)) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                x2.N(z6);
                                arrayList.add(x2);
                                z = false;
                            }
                        }
                    }
                }
                z = true;
                int size3 = arrayList2.size();
                int i8 = 0;
                while (i8 < size3) {
                    Object obj5 = arrayList2.get(i8);
                    i8++;
                    TLObject tLObject2 = (TLObject) obj5;
                    int i9 = i5;
                    if (!hashSet.contains(Long.valueOf(nth.d(tLObject2)))) {
                        if (z) {
                            if (gd2.V(y5aVar.R1)) {
                                i3 = 2131752453;
                            } else {
                                i3 = 2131749141;
                            }
                            arrayList.add(aff.s(rf6.M0(i3, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(nth.d(tLObject2)));
                        aff x3 = aff.x(tLObject2);
                        if (nth.d(tLObject2) == nth.d(y5aVar.U1)) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        x3.N(z5);
                        arrayList.add(x3);
                    }
                    i5 = i9;
                }
                int i10 = i5;
                if (x5aVar3.f) {
                    arrayList.add(aff.p(i10));
                    arrayList.add(aff.p(i10));
                    arrayList.add(aff.p(i10));
                }
                if (s8dVar != null && !hashSet.contains(Long.valueOf(nth.d(s8dVar)))) {
                    if (gd2.V(y5aVar.R1)) {
                        i2 = 2131752213;
                    } else {
                        i2 = 2131749070;
                    }
                    arrayList.add(aff.s(rf6.M0(i2, null)));
                    hashSet.add(Long.valueOf(nth.d(s8dVar)));
                    aff x4 = aff.x(s8dVar);
                    if (nth.d(s8dVar) == nth.d(y5aVar.U1)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    x4.N(z4);
                    arrayList.add(x4);
                    z2 = false;
                } else {
                    z2 = true;
                }
                int size4 = arrayList3.size();
                int i11 = 0;
                while (i11 < size4) {
                    Object obj6 = arrayList3.get(i11);
                    i11++;
                    TLObject tLObject3 = (TLObject) obj6;
                    if (!hashSet.contains(Long.valueOf(nth.d(tLObject3)))) {
                        if (z2) {
                            if (gd2.V(y5aVar.R1)) {
                                i = 2131752213;
                            } else {
                                i = 2131749070;
                            }
                            arrayList.add(aff.s(rf6.M0(i, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(nth.d(tLObject3)));
                        aff x5 = aff.x(tLObject3);
                        if (nth.d(tLObject3) == nth.d(y5aVar.U1)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        x5.N(z3);
                        arrayList.add(x5);
                    }
                }
                if (!arrayList3.isEmpty() && x5aVar2.f) {
                    arrayList.add(aff.p(i10));
                    arrayList.add(aff.p(i10));
                    arrayList.add(aff.p(i10));
                }
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        x5a x5aVar = (x5a) this.b;
        ArrayList arrayList = x5aVar.e;
        hhd hhdVar = (hhd) obj;
        jxb jxbVar = (jxb) obj2;
        int i = x5aVar.a;
        ArrayList arrayList2 = x5aVar.d;
        int i2 = 0;
        if (jxbVar != null) {
            if (x5aVar.r) {
                arrayList2.clear();
                x5aVar.r = false;
            }
            x5aVar.h = true;
            x5aVar.f = false;
            int size = arrayList.size();
            while (i2 < size) {
                Object obj3 = arrayList.get(i2);
                i2++;
                ((Runnable) obj3).run();
            }
            return;
        }
        gg7.w1(i).o4(hhdVar.users, false);
        gg7.w1(i).h4(hhdVar.chats, false);
        if (x5aVar.r) {
            arrayList2.clear();
            x5aVar.r = false;
        }
        ArrayList<TLRPC.ChannelParticipant> arrayList3 = hhdVar.participants;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            TLRPC.ChannelParticipant channelParticipant = arrayList3.get(i3);
            i3++;
            TLObject f2 = gg7.w1(i).f2(nth.n(channelParticipant.peer));
            if (f2 != null) {
                arrayList2.add(f2);
            }
        }
        if (hhdVar.participants.size() < 30) {
            x5aVar.h = true;
        }
        x5aVar.f = false;
        int size3 = arrayList.size();
        while (i2 < size3) {
            Object obj4 = arrayList.get(i2);
            i2++;
            ((Runnable) obj4).run();
        }
    }

    private final void e(Object obj, Object obj2) {
        int i;
        long j;
        d6a d6aVar = (d6a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        kgf kgfVar = (kgf) obj2;
        c0b c0bVar = d6aVar.S1;
        if (c0bVar == null) {
            return;
        }
        ArrayList arrayList2 = c0bVar.l;
        arrayList.add(aff.F(pm.M(16.0f)));
        if (c0bVar.i && arrayList2.isEmpty()) {
            aff q = aff.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            aff q2 = aff.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            aff q3 = aff.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            aff q4 = aff.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            aff q5 = aff.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            aff q6 = aff.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            aff q7 = aff.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            aff q8 = aff.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            aff q9 = aff.q(9, 34);
            q9.v = 1;
            arrayList.add(q9);
        } else {
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 3;
            int i4 = 0;
            while (i4 < size) {
                Object obj3 = arrayList2.get(i4);
                i4++;
                etc etcVar = (etc) obj3;
                if (!etcVar.collection_id.contains(Integer.valueOf(d6aVar.R1))) {
                    aff j2 = w15.j(etcVar, true, false);
                    HashSet hashSet = d6aVar.T1;
                    int i5 = etcVar.msg_id;
                    if (i5 == 0) {
                        j = etcVar.saved_id;
                    } else {
                        j = i5;
                    }
                    j2.N(hashSet.contains(Long.valueOf(j)));
                    j2.v = 1;
                    arrayList.add(j2);
                    i3--;
                    if (i3 == 0) {
                        i3 = 3;
                    }
                }
            }
            if (c0bVar.i || !c0bVar.j) {
                while (true) {
                    if (i3 <= 0) {
                        i = 3;
                    } else {
                        i = i3;
                    }
                    if (i2 >= i) {
                        break;
                    }
                    i2++;
                    aff q10 = aff.q(i2, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(aff.F(pm.M(68.0f)));
    }

    private final void f(Object obj, Object obj2) {
        int i;
        long j;
        e0d e0dVar;
        g6a g6aVar = (g6a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        kgf kgfVar = (kgf) obj2;
        int i2 = g6aVar.V1;
        l8b l8bVar = g6aVar.T1;
        if (l8bVar == null) {
            return;
        }
        arrayList.add(aff.F(pm.M(16.0f)));
        ArrayList arrayList2 = l8bVar.i;
        int size = arrayList2.size();
        int i3 = 0;
        int i4 = i2;
        int i5 = 0;
        while (i5 < size) {
            Object obj3 = arrayList2.get(i5);
            i5++;
            z77 z77Var = (z77) obj3;
            int i6 = rab.c;
            aff M = aff.M(rab.class);
            M.v = 1;
            M.A = 0;
            M.H = z77Var;
            if (z77Var != null && (e0dVar = z77Var.l) != null) {
                j = e0dVar.id;
            } else {
                j = -1;
            }
            M.C = j;
            M.f = true;
            M.w = i2;
            M.N(g6aVar.U1.containsKey(Integer.valueOf(z77Var.j1())));
            M.v = 1;
            arrayList.add(M);
            i4--;
            if (i4 == 0) {
                i4 = i2;
            }
        }
        if (l8bVar.k() || !l8bVar.r) {
            while (true) {
                if (i4 <= 0) {
                    i = i2;
                } else {
                    i = i4;
                }
                if (i3 >= i) {
                    break;
                }
                i3++;
                aff q = aff.q(i3, 34);
                q.v = 1;
                arrayList.add(q);
            }
        }
        arrayList.add(aff.F(pm.M(68.0f)));
    }

    private final void g(Object obj, Object obj2) {
        hba hbaVar = (hba) this.b;
        g8d g8dVar = (g8d) obj;
        jxb jxbVar = (jxb) obj2;
        if (g8dVar != null) {
            hbaVar.getMessagesController().d4(g8dVar, false);
        }
    }

    private final void h(Object obj, Object obj2) {
        vta vtaVar = (vta) this.b;
        ArrayList arrayList = (ArrayList) obj;
        kgf kgfVar = (kgf) obj2;
        LinearLayout linearLayout = vtaVar.S1;
        if (linearLayout != null) {
            arrayList.add(aff.k(linearLayout));
        }
        LinearLayout linearLayout2 = vtaVar.T1;
        if (linearLayout2 != null) {
            arrayList.add(aff.k(linearLayout2));
        }
    }

    private final void i(Object obj, Object obj2) {
        String str;
        iua iuaVar = (iua) this.b;
        ArrayList arrayList = (ArrayList) obj;
        kgf kgfVar = (kgf) obj2;
        ArrayList arrayList2 = iuaVar.X1;
        boolean z = iuaVar.o2;
        zf0 zf0Var = iuaVar.a2;
        ArrayList arrayList3 = iuaVar.V1;
        ArrayList arrayList4 = iuaVar.U1;
        zf0 zf0Var2 = iuaVar.Z1;
        zf0 zf0Var3 = iuaVar.Y1;
        ArrayList arrayList5 = iuaVar.W1;
        if (arrayList5 != null && arrayList4 != null && arrayList3 != null) {
            arrayList.add(aff.F(pm.M(315.0f)));
            int i = 0;
            zf0Var3.a = 0;
            zf0Var3.e();
            zf0Var2.a = 0;
            zf0Var2.e();
            zf0Var.a = 0;
            zf0Var.e();
            int i2 = iuaVar.d2.s;
            if (i2 == 0) {
                String str2 = "GiftPreviewCountModels";
                if (!z) {
                    str = "GiftPreviewCountModels";
                } else {
                    str = "GiftPreviewCountModelsCrafting";
                }
                arrayList.add(aff.g(pm.X2(rf6.H(',', str, arrayList5.size()))));
                int size = arrayList5.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj3 = arrayList5.get(i3);
                    i3++;
                    arrayList.add(fua.i(i2, new eua((twc) zf0Var3.e(), (zwc) zf0Var2.e(), (vwc) obj3)));
                }
                if (!arrayList2.isEmpty()) {
                    if (z) {
                        str2 = "GiftPreviewCountModelsCrafting2";
                    }
                    arrayList.add(aff.g(pm.X2(rf6.H(',', str2, arrayList5.size()))));
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj4 = arrayList2.get(i);
                        i++;
                        arrayList.add(fua.i(i2, new eua((twc) zf0Var3.e(), (zwc) zf0Var2.e(), (vwc) obj4)));
                    }
                }
            } else if (i2 == 1) {
                arrayList.add(aff.g(pm.X2(rf6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
                int size3 = arrayList4.size();
                while (i < size3) {
                    Object obj5 = arrayList4.get(i);
                    i++;
                    arrayList.add(fua.i(i2, new eua((twc) obj5, (zwc) zf0Var2.e(), (vwc) zf0Var.e())));
                }
            } else if (i2 == 2) {
                arrayList.add(aff.g(pm.X2(rf6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
                int size4 = arrayList3.size();
                while (i < size4) {
                    Object obj6 = arrayList3.get(i);
                    i++;
                    arrayList.add(fua.i(i2, new eua((twc) zf0Var3.e(), (zwc) obj6, (vwc) zf0Var.e())));
                }
            }
        }
    }

    private final void j(Object obj, Object obj2) {
        ((n2b) this.b).N0((ArrayList) obj, (kgf) obj2);
    }

    private final void k(Object obj, Object obj2) {
        int i;
        String e;
        y1b y1bVar = (y1b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        kgf kgfVar = (kgf) obj2;
        arrayList.add(aff.k(y1bVar.R1));
        arrayList.add(aff.v(rf6.M0(2131743627, null)));
        ArrayList r = l0b.v(y1bVar.a, false).r();
        if (r != null && !r.isEmpty()) {
            int i2 = 0;
            int i3 = 1;
            for (int i4 = 0; i4 < r.size(); i4++) {
                ayc aycVar = (ayc) r.get(i4);
                if (!y1bVar.W1 && aycVar.extended) {
                    i2++;
                } else {
                    int i5 = i3 + 1;
                    int i6 = z1b.b;
                    aff M = aff.M(z1b.class);
                    M.d = i4;
                    M.A = i3;
                    long j = aycVar.stars;
                    M.C = j;
                    M.m = rf6.H(' ', "StarsCount", (int) j);
                    if (aycVar.loadingStorePrice) {
                        e = null;
                    } else {
                        e = wj0.h().e(aycVar.amount, aycVar.currency);
                    }
                    M.n = e;
                    M.H = aycVar;
                    arrayList.add(M);
                    i3 = i5;
                }
            }
            boolean z = y1bVar.W1;
            if (!z && i2 > 0) {
                if (z) {
                    i = 2131747377;
                } else {
                    i = 2131747368;
                }
                String M0 = rf6.M0(i, null);
                int i7 = v1b.b;
                aff M2 = aff.M(v1b.class);
                M2.d = -1;
                M2.m = M0;
                M2.f = !y1bVar.W1;
                M2.r = true;
                arrayList.add(M2);
            }
        } else {
            arrayList.add(aff.p(31));
            arrayList.add(aff.p(31));
            arrayList.add(aff.p(31));
        }
        arrayList.add(aff.k(y1bVar.S1));
    }

    private final void l(Object obj, Object obj2) {
        c2b c2bVar = (c2b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        kgf kgfVar = (kgf) obj2;
        long j = c2bVar.R1;
        os0 os0Var = c2bVar.S1;
        arrayList.add(aff.m(os0Var));
        boolean z = c2bVar.X1;
        if (z) {
            arrayList.add(aff.v(rf6.M0(2131743627, null)));
        }
        ArrayList w = l0b.v(c2bVar.a, false).w();
        if (z) {
            if (w != null && !w.isEmpty()) {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    jyc jycVar = (jyc) w.get(i4);
                    if (jycVar.stars >= j) {
                        if (jycVar.extended && !c2bVar.Z1 && z2) {
                            i2++;
                        } else {
                            arrayList.add(z1b.i(i4, i3, jycVar));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                int i5 = 2131747368;
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(aff.k(os0Var));
                    arrayList.add(aff.v(rf6.M0(2131743627, null)));
                    int i6 = 0;
                    for (int i7 = 0; i7 < w.size(); i7++) {
                        jyc jycVar2 = (jyc) w.get(i7);
                        if (jycVar2.stars >= j) {
                            arrayList.add(z1b.i(i7, i3, jycVar2));
                            i6++;
                            i3++;
                        }
                    }
                    if (i6 == 0) {
                        int i8 = 0;
                        while (i8 < w.size()) {
                            arrayList.add(z1b.i(i8, i3, (jyc) w.get(i8)));
                            i8++;
                            i3++;
                        }
                        boolean z3 = c2bVar.Z1;
                        if (!z3 && i2 > 0) {
                            if (z3) {
                                i5 = 2131747377;
                            }
                            String M0 = rf6.M0(i5, null);
                            int i9 = v1b.b;
                            aff M = aff.M(v1b.class);
                            M.d = -1;
                            M.m = M0;
                            M.f = !c2bVar.Z1;
                            M.r = true;
                            arrayList.add(M);
                        }
                    } else {
                        c2bVar.Z1 = true;
                    }
                } else if (i > 0) {
                    boolean z4 = c2bVar.Z1;
                    if (!z4 && i2 > 0) {
                        if (z4) {
                            i5 = 2131747377;
                        }
                        String M02 = rf6.M0(i5, null);
                        int i10 = v1b.b;
                        aff M2 = aff.M(v1b.class);
                        M2.d = -1;
                        M2.m = M02;
                        M2.f = !c2bVar.Z1;
                        M2.r = true;
                        arrayList.add(M2);
                    }
                } else {
                    int i11 = 0;
                    while (i11 < w.size()) {
                        arrayList.add(z1b.i(i11, i3, (jyc) w.get(i11)));
                        i11++;
                        i3++;
                    }
                }
            } else {
                arrayList.add(aff.p(31));
                arrayList.add(aff.p(31));
                arrayList.add(aff.p(31));
            }
        }
        arrayList.add(aff.k(c2bVar.T1));
    }

    @Override
    public final void a(java.lang.Object r30, java.lang.Object r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.un8.a(java.lang.Object, java.lang.Object):void");
    }
}
