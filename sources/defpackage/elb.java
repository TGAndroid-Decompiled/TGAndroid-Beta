package defpackage;

import android.util.Pair;
import android.view.View;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
public final class elb {
    public final boolean a;
    public uq9 d;
    public uq9 f;
    public uq9 h;
    public int[] j;
    public int[] l;
    public clb[] n;
    public int[] p;
    public boolean r;
    public int[] t;
    public final olb x;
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
    public final klb v = new klb(0);
    public final klb w = new klb(-100000);

    public elb(olb olbVar, boolean z) {
        this.x = olbVar;
        this.a = z;
    }

    public static void j(ArrayList arrayList, ilb ilbVar, klb klbVar, boolean z) {
        if (ilbVar.a() != 0) {
            if (z) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((clb) obj).a.equals(ilbVar)) {
                        return;
                    }
                }
            }
            arrayList.add(new clb(ilbVar, klbVar));
        }
    }

    public static boolean m(int[] iArr, clb clbVar) {
        if (clbVar.c) {
            ilb ilbVar = clbVar.a;
            int i = ilbVar.a;
            int i2 = ilbVar.b;
            int i3 = iArr[i] + clbVar.b.a;
            if (i3 > iArr[i2]) {
                iArr[i2] = i3;
                return true;
            }
            return false;
        }
        return false;
    }

    public final void a(uq9 uq9Var, boolean z) {
        for (klb klbVar : (klb[]) ((Object[]) uq9Var.d)) {
            klbVar.a = Integer.MIN_VALUE;
        }
        flb[] flbVarArr = (flb[]) ((Object[]) f().d);
        for (int i = 0; i < flbVarArr.length; i++) {
            int d = flbVarArr[i].d(z);
            klb klbVar2 = (klb) ((Object[]) uq9Var.d)[((int[]) uq9Var.b)[i]];
            int i2 = klbVar2.a;
            if (!z) {
                d = -d;
            }
            klbVar2.a = Math.max(i2, d);
        }
    }

    public final void b(boolean z) {
        int[] iArr;
        llb llbVar;
        int i;
        if (z) {
            iArr = this.j;
        } else {
            iArr = this.l;
        }
        olb olbVar = this.x;
        int childCount = olbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            hlb e = olbVar.e(i2);
            jlb jlbVar = e.a;
            boolean z2 = this.a;
            if (z2) {
                llbVar = jlbVar.b;
            } else {
                llbVar = jlbVar.a;
            }
            ilb ilbVar = llbVar.b;
            if (z) {
                i = ilbVar.a;
            } else {
                i = ilbVar.b;
            }
            iArr[i] = Math.max(iArr[i], olbVar.g(e, z2, z));
        }
    }

    public final uq9 c(boolean z) {
        ilb ilbVar;
        dlb dlbVar = new dlb(ilb.class, klb.class);
        llb[] llbVarArr = (llb[]) ((Object[]) f().c);
        int length = llbVarArr.length;
        for (int i = 0; i < length; i++) {
            if (z) {
                ilbVar = llbVarArr[i].b;
            } else {
                ilb ilbVar2 = llbVarArr[i].b;
                ilbVar = new ilb(ilbVar2.b, ilbVar2.a);
            }
            ?? obj = new Object();
            obj.a = Integer.MIN_VALUE;
            dlbVar.add(Pair.create(ilbVar, obj));
        }
        return dlbVar.h();
    }

    public final clb[] d() {
        if (this.n == null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            uq9 uq9Var = this.f;
            if (uq9Var == null) {
                uq9Var = c(true);
                this.f = uq9Var;
            }
            if (!this.g) {
                a(uq9Var, true);
                this.g = true;
            }
            uq9 uq9Var2 = this.f;
            int i = 0;
            while (true) {
                ilb[] ilbVarArr = (ilb[]) ((Object[]) uq9Var2.c);
                if (i >= ilbVarArr.length) {
                    break;
                }
                j(arrayList, ilbVarArr[i], ((klb[]) ((Object[]) uq9Var2.d))[i], false);
                i++;
            }
            uq9 uq9Var3 = this.h;
            if (uq9Var3 == null) {
                uq9Var3 = c(false);
                this.h = uq9Var3;
            }
            if (!this.i) {
                a(uq9Var3, false);
                this.i = true;
            }
            uq9 uq9Var4 = this.h;
            int i2 = 0;
            while (true) {
                ilb[] ilbVarArr2 = (ilb[]) ((Object[]) uq9Var4.c);
                if (i2 >= ilbVarArr2.length) {
                    break;
                }
                j(arrayList2, ilbVarArr2[i2], ((klb[]) ((Object[]) uq9Var4.d))[i2], false);
                i2++;
            }
            if (this.u) {
                int i3 = 0;
                while (i3 < e()) {
                    int i4 = i3 + 1;
                    j(arrayList, new ilb(i3, i4), new klb(0), true);
                    i3 = i4;
                }
            }
            int e = e();
            j(arrayList, new ilb(0, e), this.v, false);
            j(arrayList2, new ilb(e, 0), this.w, false);
            clb[] q = q(arrayList);
            clb[] q2 = q(arrayList2);
            Object[] objArr = (Object[]) Array.newInstance(clb[].class.getComponentType(), q.length + q2.length);
            System.arraycopy(q, 0, objArr, 0, q.length);
            System.arraycopy(q2, 0, objArr, q.length, q2.length);
            this.n = (clb[]) objArr;
        }
        if (!this.o) {
            uq9 uq9Var5 = this.f;
            if (uq9Var5 == null) {
                uq9Var5 = c(true);
                this.f = uq9Var5;
            }
            if (!this.g) {
                a(uq9Var5, true);
                this.g = true;
            }
            uq9 uq9Var6 = this.h;
            if (uq9Var6 == null) {
                uq9Var6 = c(false);
                this.h = uq9Var6;
            }
            if (!this.i) {
                a(uq9Var6, false);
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
        olb.h("Table grid count out of bounds");
        throw null;
    }

    public final uq9 f() {
        llb llbVar;
        int i;
        int i2;
        int i3;
        llb llbVar2;
        flb flbVar;
        uq9 uq9Var = this.d;
        boolean z = this.a;
        olb olbVar = this.x;
        if (uq9Var == null) {
            dlb dlbVar = new dlb(llb.class, flb.class);
            int childCount = olbVar.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                jlb jlbVar = olbVar.e(i4).a;
                if (z) {
                    llbVar2 = jlbVar.b;
                } else {
                    llbVar2 = jlbVar.a;
                }
                llb llbVar3 = llb.e;
                switch (llbVar2.a(z).a) {
                    case 3:
                        flbVar = new flb();
                        break;
                    default:
                        flbVar = new flb();
                        break;
                }
                dlbVar.add(Pair.create(llbVar2, flbVar));
            }
            uq9Var = dlbVar.h();
            this.d = uq9Var;
        }
        if (!this.e) {
            for (flb flbVar2 : (flb[]) ((Object[]) uq9Var.d)) {
                flbVar2.c();
            }
            int childCount2 = olbVar.getChildCount();
            for (int i5 = 0; i5 < childCount2; i5++) {
                hlb e = olbVar.e(i5);
                jlb jlbVar2 = e.a;
                if (z) {
                    llbVar = jlbVar2.b;
                    i = e.k;
                } else {
                    llbVar = jlbVar2.a;
                    i = e.l;
                }
                int f = olbVar.f(e, z, false) + olbVar.f(e, z, true) + i;
                float f2 = llbVar.d;
                if (f2 == 0.0f) {
                    i2 = 0;
                } else {
                    i2 = this.t[i5];
                }
                int i6 = f + i2;
                uq9 uq9Var2 = this.d;
                flb flbVar3 = (flb) ((Object[]) uq9Var2.d)[((int[]) uq9Var2.b)[i5]];
                int i7 = flbVar3.c;
                if (llbVar.c == olb.U && f2 == 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                flbVar3.c = i7 & i3;
                int a = llbVar.a(z).a(e, i6);
                flbVar3.b(a, i6 - a);
            }
            this.e = true;
        }
        return this.d;
    }

    public final int[] g() {
        llb llbVar;
        boolean z;
        llb llbVar2;
        int[] iArr = this.p;
        if (iArr == null) {
            iArr = new int[e() + 1];
            this.p = iArr;
        }
        if (!this.q) {
            boolean z2 = this.s;
            float f = 0.0f;
            boolean z3 = this.a;
            olb olbVar = this.x;
            if (!z2) {
                int childCount = olbVar.getChildCount();
                int i = 0;
                while (true) {
                    if (i < childCount) {
                        jlb jlbVar = olbVar.e(i).a;
                        if (z3) {
                            llbVar2 = jlbVar.b;
                        } else {
                            llbVar2 = jlbVar.a;
                        }
                        if (llbVar2.d != 0.0f) {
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
                    iArr2 = new int[olbVar.getChildCount()];
                    this.t = iArr2;
                }
                Arrays.fill(iArr2, 0);
                p(d(), iArr, true);
                int childCount2 = (olbVar.getChildCount() * this.v.a) + 1;
                if (childCount2 >= 2) {
                    int childCount3 = olbVar.getChildCount();
                    for (int i2 = 0; i2 < childCount3; i2++) {
                        jlb jlbVar2 = olbVar.e(i2).a;
                        if (z3) {
                            llbVar = jlbVar2.b;
                        } else {
                            llbVar = jlbVar2.a;
                        }
                        f += llbVar.d;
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
        llb llbVar;
        int i = this.c;
        int i2 = Integer.MIN_VALUE;
        if (i == Integer.MIN_VALUE) {
            olb olbVar = this.x;
            int childCount = olbVar.getChildCount();
            int i3 = -1;
            for (int i4 = 0; i4 < childCount; i4++) {
                jlb jlbVar = olbVar.e(i4).a;
                if (this.a) {
                    llbVar = jlbVar.b;
                } else {
                    llbVar = jlbVar.a;
                }
                ilb ilbVar = llbVar.b;
                i3 = Math.max(Math.max(Math.max(i3, ilbVar.a), ilbVar.b), ilbVar.a());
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
        klb klbVar = this.w;
        klb klbVar2 = this.v;
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode != 1073741824) {
                    return 0;
                }
                klbVar2.a = size;
                klbVar.a = -size;
                this.q = false;
                return g()[e()];
            }
            klbVar2.a = 0;
            klbVar.a = -100000;
            this.q = false;
            return g()[e()];
        }
        klbVar2.a = 0;
        klbVar.a = -size;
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
            olb.h(str.concat("Count must be greater than or equal to the maximum of all grid indices (and spans) defined in the LayoutParams of each child"));
            throw null;
        }
        this.b = i;
    }

    public final void o(float f, int i) {
        llb llbVar;
        Arrays.fill(this.t, 0);
        olb olbVar = this.x;
        int childCount = olbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            jlb jlbVar = olbVar.e(i2).a;
            if (this.a) {
                llbVar = jlbVar.b;
            } else {
                llbVar = jlbVar.a;
            }
            float f2 = llbVar.d;
            if (f2 != 0.0f) {
                int round = Math.round((i * f2) / f);
                this.t[i2] = round;
                i -= round;
                f -= f2;
            }
        }
    }

    public final boolean p(clb[] clbVarArr, int[] iArr, boolean z) {
        int e = e() + 1;
        loop0: for (int i = 0; i < clbVarArr.length; i++) {
            Arrays.fill(iArr, 0);
            for (int i2 = 0; i2 < e; i2++) {
                boolean z2 = false;
                for (clb clbVar : clbVarArr) {
                    z2 |= m(iArr, clbVar);
                }
                if (!z2) {
                    break loop0;
                }
            }
            if (!z) {
                return false;
            }
            boolean[] zArr = new boolean[clbVarArr.length];
            for (int i3 = 0; i3 < e; i3++) {
                int length = clbVarArr.length;
                for (int i4 = 0; i4 < length; i4++) {
                    zArr[i4] = zArr[i4] | m(iArr, clbVarArr[i4]);
                }
            }
            int i5 = 0;
            while (true) {
                if (i5 >= clbVarArr.length) {
                    break;
                }
                if (zArr[i5]) {
                    clb clbVar2 = clbVarArr[i5];
                    ilb ilbVar = clbVar2.a;
                    if (ilbVar.a >= ilbVar.b) {
                        clbVar2.c = false;
                        break;
                    }
                }
                i5++;
            }
        }
        return true;
    }

    public final clb[] q(ArrayList arrayList) {
        u4c u4cVar = new u4c(this, (clb[]) arrayList.toArray(new clb[0]));
        int length = ((clb[][]) u4cVar.d).length;
        for (int i = 0; i < length; i++) {
            u4cVar.w(i);
        }
        return (clb[]) u4cVar.c;
    }
}
