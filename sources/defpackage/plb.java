package defpackage;

import android.util.Pair;
import android.view.View;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
public final class plb {
    public final boolean a;
    public gq9 d;
    public gq9 f;
    public gq9 h;
    public int[] j;
    public int[] l;
    public nlb[] n;
    public int[] p;
    public boolean r;
    public int[] t;
    public final zlb x;
    public int b = Integer.MIN_VALUE;
    public int c = Integer.MIN_VALUE;
    public boolean e = false;
    public boolean g = false;
    public boolean i = false;
    public boolean k = false;
    public boolean m = false;
    public boolean o = false;
    public boolean q = false;
    public boolean s = false;
    public boolean u = true;
    public final vlb v = new vlb(0);
    public final vlb w = new vlb(-100000);

    public plb(zlb zlbVar, boolean z) {
        this.x = zlbVar;
        this.a = z;
    }

    public static void j(ArrayList arrayList, tlb tlbVar, vlb vlbVar, boolean z) {
        if (tlbVar.a() != 0) {
            if (z) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((nlb) obj).a.equals(tlbVar)) {
                        return;
                    }
                }
            }
            arrayList.add(new nlb(tlbVar, vlbVar));
        }
    }

    public static boolean m(int[] iArr, nlb nlbVar) {
        if (nlbVar.c) {
            tlb tlbVar = nlbVar.a;
            int i = tlbVar.a;
            int i2 = tlbVar.b;
            int i3 = iArr[i] + nlbVar.b.a;
            if (i3 > iArr[i2]) {
                iArr[i2] = i3;
                return true;
            }
            return false;
        }
        return false;
    }

    public final void a(gq9 gq9Var, boolean z) {
        for (vlb vlbVar : (vlb[]) ((Object[]) gq9Var.d)) {
            vlbVar.a = Integer.MIN_VALUE;
        }
        qlb[] qlbVarArr = (qlb[]) ((Object[]) f().d);
        for (int i = 0; i < qlbVarArr.length; i++) {
            int d = qlbVarArr[i].d(z);
            vlb vlbVar2 = (vlb) ((Object[]) gq9Var.d)[((int[]) gq9Var.b)[i]];
            int i2 = vlbVar2.a;
            if (!z) {
                d = -d;
            }
            vlbVar2.a = Math.max(i2, d);
        }
    }

    public final void b(boolean z) {
        int[] iArr;
        wlb wlbVar;
        int i;
        if (z) {
            iArr = this.j;
        } else {
            iArr = this.l;
        }
        zlb zlbVar = this.x;
        int childCount = zlbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            slb e = zlbVar.e(i2);
            ulb ulbVar = e.a;
            boolean z2 = this.a;
            if (z2) {
                wlbVar = ulbVar.b;
            } else {
                wlbVar = ulbVar.a;
            }
            tlb tlbVar = wlbVar.b;
            if (z) {
                i = tlbVar.a;
            } else {
                i = tlbVar.b;
            }
            iArr[i] = Math.max(iArr[i], zlbVar.g(e, z2, z));
        }
    }

    public final gq9 c(boolean z) {
        tlb tlbVar;
        olb olbVar = new olb(tlb.class, vlb.class);
        wlb[] wlbVarArr = (wlb[]) ((Object[]) f().c);
        int length = wlbVarArr.length;
        for (int i = 0; i < length; i++) {
            if (z) {
                tlbVar = wlbVarArr[i].b;
            } else {
                tlb tlbVar2 = wlbVarArr[i].b;
                tlbVar = new tlb(tlbVar2.b, tlbVar2.a);
            }
            ?? obj = new Object();
            obj.a = Integer.MIN_VALUE;
            olbVar.add(Pair.create(tlbVar, obj));
        }
        return olbVar.h();
    }

    public final nlb[] d() {
        if (this.n == null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            gq9 gq9Var = this.f;
            if (gq9Var == null) {
                gq9Var = c(true);
                this.f = gq9Var;
            }
            if (!this.g) {
                a(gq9Var, true);
                this.g = true;
            }
            gq9 gq9Var2 = this.f;
            int i = 0;
            while (true) {
                tlb[] tlbVarArr = (tlb[]) ((Object[]) gq9Var2.c);
                if (i >= tlbVarArr.length) {
                    break;
                }
                j(arrayList, tlbVarArr[i], ((vlb[]) ((Object[]) gq9Var2.d))[i], false);
                i++;
            }
            gq9 gq9Var3 = this.h;
            if (gq9Var3 == null) {
                gq9Var3 = c(false);
                this.h = gq9Var3;
            }
            if (!this.i) {
                a(gq9Var3, false);
                this.i = true;
            }
            gq9 gq9Var4 = this.h;
            int i2 = 0;
            while (true) {
                tlb[] tlbVarArr2 = (tlb[]) ((Object[]) gq9Var4.c);
                if (i2 >= tlbVarArr2.length) {
                    break;
                }
                j(arrayList2, tlbVarArr2[i2], ((vlb[]) ((Object[]) gq9Var4.d))[i2], false);
                i2++;
            }
            if (this.u) {
                int i3 = 0;
                while (i3 < e()) {
                    int i4 = i3 + 1;
                    j(arrayList, new tlb(i3, i4), new vlb(0), true);
                    i3 = i4;
                }
            }
            int e = e();
            j(arrayList, new tlb(0, e), this.v, false);
            j(arrayList2, new tlb(e, 0), this.w, false);
            nlb[] q = q(arrayList);
            nlb[] q2 = q(arrayList2);
            Object[] objArr = (Object[]) Array.newInstance(nlb[].class.getComponentType(), q.length + q2.length);
            System.arraycopy(q, 0, objArr, 0, q.length);
            System.arraycopy(q2, 0, objArr, q.length, q2.length);
            this.n = (nlb[]) objArr;
        }
        if (!this.o) {
            gq9 gq9Var5 = this.f;
            if (gq9Var5 == null) {
                gq9Var5 = c(true);
                this.f = gq9Var5;
            }
            if (!this.g) {
                a(gq9Var5, true);
                this.g = true;
            }
            gq9 gq9Var6 = this.h;
            if (gq9Var6 == null) {
                gq9Var6 = c(false);
                this.h = gq9Var6;
            }
            if (!this.i) {
                a(gq9Var6, false);
                this.i = true;
            }
            this.o = true;
        }
        return this.n;
    }

    public final int e() {
        int max = Math.max(this.b, h());
        if (max <= 1024) {
            return max;
        }
        zlb.h("Table grid count out of bounds");
        throw null;
    }

    public final gq9 f() {
        wlb wlbVar;
        int i;
        int i2;
        int i3;
        wlb wlbVar2;
        qlb qlbVar;
        gq9 gq9Var = this.d;
        boolean z = this.a;
        zlb zlbVar = this.x;
        if (gq9Var == null) {
            olb olbVar = new olb(wlb.class, qlb.class);
            int childCount = zlbVar.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                ulb ulbVar = zlbVar.e(i4).a;
                if (z) {
                    wlbVar2 = ulbVar.b;
                } else {
                    wlbVar2 = ulbVar.a;
                }
                wlb wlbVar3 = wlb.e;
                switch (wlbVar2.a(z).a) {
                    case 3:
                        qlbVar = new qlb();
                        break;
                    default:
                        qlbVar = new qlb();
                        break;
                }
                olbVar.add(Pair.create(wlbVar2, qlbVar));
            }
            gq9Var = olbVar.h();
            this.d = gq9Var;
        }
        if (!this.e) {
            for (qlb qlbVar2 : (qlb[]) ((Object[]) gq9Var.d)) {
                qlbVar2.c();
            }
            int childCount2 = zlbVar.getChildCount();
            for (int i5 = 0; i5 < childCount2; i5++) {
                slb e = zlbVar.e(i5);
                ulb ulbVar2 = e.a;
                if (z) {
                    wlbVar = ulbVar2.b;
                    i = e.k;
                } else {
                    wlbVar = ulbVar2.a;
                    i = e.l;
                }
                int f = zlbVar.f(e, z, false) + zlbVar.f(e, z, true) + i;
                float f2 = wlbVar.d;
                if (f2 == 0.0f) {
                    i2 = 0;
                } else {
                    i2 = this.t[i5];
                }
                int i6 = f + i2;
                gq9 gq9Var2 = this.d;
                qlb qlbVar3 = (qlb) ((Object[]) gq9Var2.d)[((int[]) gq9Var2.b)[i5]];
                int i7 = qlbVar3.c;
                if (wlbVar.c == zlb.U && f2 == 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                qlbVar3.c = i7 & i3;
                int a = wlbVar.a(z).a(e, i6);
                qlbVar3.b(a, i6 - a);
            }
            this.e = true;
        }
        return this.d;
    }

    public final int[] g() {
        wlb wlbVar;
        boolean z;
        wlb wlbVar2;
        int[] iArr = this.p;
        if (iArr == null) {
            iArr = new int[e() + 1];
            this.p = iArr;
        }
        if (!this.q) {
            boolean z2 = this.s;
            float f = 0.0f;
            boolean z3 = this.a;
            zlb zlbVar = this.x;
            if (!z2) {
                int childCount = zlbVar.getChildCount();
                int i = 0;
                while (true) {
                    if (i < childCount) {
                        ulb ulbVar = zlbVar.e(i).a;
                        if (z3) {
                            wlbVar2 = ulbVar.b;
                        } else {
                            wlbVar2 = ulbVar.a;
                        }
                        if (wlbVar2.d != 0.0f) {
                            z = true;
                            break;
                        }
                        i++;
                    } else {
                        z = false;
                        break;
                    }
                }
                this.r = z;
                this.s = true;
            }
            if (!this.r) {
                p(d(), iArr, true);
            } else {
                int[] iArr2 = this.t;
                if (iArr2 == null) {
                    iArr2 = new int[zlbVar.getChildCount()];
                    this.t = iArr2;
                }
                Arrays.fill(iArr2, 0);
                p(d(), iArr, true);
                int childCount2 = (zlbVar.getChildCount() * this.v.a) + 1;
                if (childCount2 >= 2) {
                    int childCount3 = zlbVar.getChildCount();
                    for (int i2 = 0; i2 < childCount3; i2++) {
                        ulb ulbVar2 = zlbVar.e(i2).a;
                        if (z3) {
                            wlbVar = ulbVar2.b;
                        } else {
                            wlbVar = ulbVar2.a;
                        }
                        f += wlbVar.d;
                    }
                    int i3 = -1;
                    boolean z4 = true;
                    int i4 = 0;
                    while (i4 < childCount2) {
                        int i5 = (int) ((i4 + childCount2) / 2);
                        l();
                        o(f, i5);
                        boolean p = p(d(), iArr, false);
                        if (p) {
                            i4 = i5 + 1;
                            i3 = i5;
                        } else {
                            childCount2 = i5;
                        }
                        z4 = p;
                    }
                    if (i3 > 0 && !z4) {
                        l();
                        o(f, i3);
                        p(d(), iArr, true);
                    }
                }
            }
            if (!this.u) {
                int i6 = iArr[0];
                int length = iArr.length;
                for (int i7 = 0; i7 < length; i7++) {
                    iArr[i7] = iArr[i7] - i6;
                }
            }
            this.q = true;
        }
        return this.p;
    }

    public final int h() {
        wlb wlbVar;
        int i = this.c;
        int i2 = Integer.MIN_VALUE;
        if (i == Integer.MIN_VALUE) {
            zlb zlbVar = this.x;
            int childCount = zlbVar.getChildCount();
            int i3 = -1;
            for (int i4 = 0; i4 < childCount; i4++) {
                ulb ulbVar = zlbVar.e(i4).a;
                if (this.a) {
                    wlbVar = ulbVar.b;
                } else {
                    wlbVar = ulbVar.a;
                }
                tlb tlbVar = wlbVar.b;
                i3 = Math.max(Math.max(Math.max(i3, tlbVar.a), tlbVar.b), tlbVar.a());
            }
            if (i3 != -1) {
                i2 = i3;
            }
            int max = Math.max(0, i2);
            this.c = max;
            return max;
        }
        return i;
    }

    public final int i(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        vlb vlbVar = this.w;
        vlb vlbVar2 = this.v;
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode != 1073741824) {
                    return 0;
                }
                vlbVar2.a = size;
                vlbVar.a = -size;
                this.q = false;
                return g()[e()];
            }
            vlbVar2.a = 0;
            vlbVar.a = -100000;
            this.q = false;
            return g()[e()];
        }
        vlbVar2.a = 0;
        vlbVar.a = -size;
        this.q = false;
        return g()[e()];
    }

    public final void k() {
        this.c = Integer.MIN_VALUE;
        this.d = null;
        this.f = null;
        this.h = null;
        this.j = null;
        this.l = null;
        this.n = null;
        this.p = null;
        this.t = null;
        this.s = false;
        l();
    }

    public final void l() {
        this.e = false;
        this.g = false;
        this.i = false;
        this.k = false;
        this.m = false;
        this.o = false;
        this.q = false;
    }

    public final void n(int i) {
        String str;
        if (i != Integer.MIN_VALUE && i < h()) {
            if (this.a) {
                str = "column";
            } else {
                str = "row";
            }
            zlb.h(str.concat("Count must be greater than or equal to the maximum of all grid indices (and spans) defined in the LayoutParams of each child"));
            throw null;
        }
        this.b = i;
    }

    public final void o(float f, int i) {
        wlb wlbVar;
        Arrays.fill(this.t, 0);
        zlb zlbVar = this.x;
        int childCount = zlbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            ulb ulbVar = zlbVar.e(i2).a;
            if (this.a) {
                wlbVar = ulbVar.b;
            } else {
                wlbVar = ulbVar.a;
            }
            float f2 = wlbVar.d;
            if (f2 != 0.0f) {
                int round = Math.round((i * f2) / f);
                this.t[i2] = round;
                i -= round;
                f -= f2;
            }
        }
    }

    public final boolean p(nlb[] nlbVarArr, int[] iArr, boolean z) {
        int e = e() + 1;
        loop0: for (int i = 0; i < nlbVarArr.length; i++) {
            Arrays.fill(iArr, 0);
            for (int i2 = 0; i2 < e; i2++) {
                boolean z2 = false;
                for (nlb nlbVar : nlbVarArr) {
                    z2 |= m(iArr, nlbVar);
                }
                if (!z2) {
                    break loop0;
                }
            }
            if (!z) {
                return false;
            }
            boolean[] zArr = new boolean[nlbVarArr.length];
            for (int i3 = 0; i3 < e; i3++) {
                int length = nlbVarArr.length;
                for (int i4 = 0; i4 < length; i4++) {
                    zArr[i4] = zArr[i4] | m(iArr, nlbVarArr[i4]);
                }
            }
            int i5 = 0;
            while (true) {
                if (i5 >= nlbVarArr.length) {
                    break;
                }
                if (zArr[i5]) {
                    nlb nlbVar2 = nlbVarArr[i5];
                    tlb tlbVar = nlbVar2.a;
                    if (tlbVar.a >= tlbVar.b) {
                        nlbVar2.c = false;
                        break;
                    }
                }
                i5++;
            }
        }
        return true;
    }

    public final nlb[] q(ArrayList arrayList) {
        e5c e5cVar = new e5c(this, (nlb[]) arrayList.toArray(new nlb[0]));
        int length = ((nlb[][]) e5cVar.d).length;
        for (int i = 0; i < length; i++) {
            e5cVar.w(i);
        }
        return (nlb[]) e5cVar.c;
    }
}
