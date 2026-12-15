package defpackage;

import android.util.Pair;
import android.view.View;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
public final class lsb {
    public final boolean a;
    public ym9 d;
    public ym9 f;
    public ym9 h;
    public int[] j;
    public int[] l;
    public jsb[] n;
    public int[] p;
    public boolean r;
    public int[] t;
    public final vsb x;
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
    public final rsb v = new rsb(0);
    public final rsb w = new rsb(-100000);

    public lsb(vsb vsbVar, boolean z) {
        this.x = vsbVar;
        this.a = z;
    }

    public static void j(ArrayList arrayList, psb psbVar, rsb rsbVar, boolean z) {
        if (psbVar.a() != 0) {
            if (z) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((jsb) obj).a.equals(psbVar)) {
                        return;
                    }
                }
            }
            arrayList.add(new jsb(psbVar, rsbVar));
        }
    }

    public static boolean m(int[] iArr, jsb jsbVar) {
        if (jsbVar.c) {
            psb psbVar = jsbVar.a;
            int i = psbVar.a;
            int i2 = psbVar.b;
            int i3 = iArr[i] + jsbVar.b.a;
            if (i3 > iArr[i2]) {
                iArr[i2] = i3;
                return true;
            }
            return false;
        }
        return false;
    }

    public final void a(ym9 ym9Var, boolean z) {
        for (rsb rsbVar : (rsb[]) ((Object[]) ym9Var.d)) {
            rsbVar.a = Integer.MIN_VALUE;
        }
        msb[] msbVarArr = (msb[]) ((Object[]) f().d);
        for (int i = 0; i < msbVarArr.length; i++) {
            int d = msbVarArr[i].d(z);
            rsb rsbVar2 = (rsb) ((Object[]) ym9Var.d)[((int[]) ym9Var.b)[i]];
            int i2 = rsbVar2.a;
            if (!z) {
                d = -d;
            }
            rsbVar2.a = Math.max(i2, d);
        }
    }

    public final void b(boolean z) {
        int[] iArr;
        ssb ssbVar;
        int i;
        if (z) {
            iArr = this.j;
        } else {
            iArr = this.l;
        }
        vsb vsbVar = this.x;
        int childCount = vsbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            osb e = vsbVar.e(i2);
            qsb qsbVar = e.a;
            boolean z2 = this.a;
            if (z2) {
                ssbVar = qsbVar.b;
            } else {
                ssbVar = qsbVar.a;
            }
            psb psbVar = ssbVar.b;
            if (z) {
                i = psbVar.a;
            } else {
                i = psbVar.b;
            }
            iArr[i] = Math.max(iArr[i], vsbVar.g(e, z2, z));
        }
    }

    public final ym9 c(boolean z) {
        psb psbVar;
        ksb ksbVar = new ksb(psb.class, rsb.class);
        ssb[] ssbVarArr = (ssb[]) ((Object[]) f().c);
        int length = ssbVarArr.length;
        for (int i = 0; i < length; i++) {
            if (z) {
                psbVar = ssbVarArr[i].b;
            } else {
                psb psbVar2 = ssbVarArr[i].b;
                psbVar = new psb(psbVar2.b, psbVar2.a);
            }
            ?? obj = new Object();
            obj.a = Integer.MIN_VALUE;
            ksbVar.add(Pair.create(psbVar, obj));
        }
        return ksbVar.h();
    }

    public final jsb[] d() {
        if (this.n == null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ym9 ym9Var = this.f;
            if (ym9Var == null) {
                ym9Var = c(true);
                this.f = ym9Var;
            }
            if (!this.g) {
                a(ym9Var, true);
                this.g = true;
            }
            ym9 ym9Var2 = this.f;
            int i = 0;
            while (true) {
                psb[] psbVarArr = (psb[]) ((Object[]) ym9Var2.c);
                if (i >= psbVarArr.length) {
                    break;
                }
                j(arrayList, psbVarArr[i], ((rsb[]) ((Object[]) ym9Var2.d))[i], false);
                i++;
            }
            ym9 ym9Var3 = this.h;
            if (ym9Var3 == null) {
                ym9Var3 = c(false);
                this.h = ym9Var3;
            }
            if (!this.i) {
                a(ym9Var3, false);
                this.i = true;
            }
            ym9 ym9Var4 = this.h;
            int i2 = 0;
            while (true) {
                psb[] psbVarArr2 = (psb[]) ((Object[]) ym9Var4.c);
                if (i2 >= psbVarArr2.length) {
                    break;
                }
                j(arrayList2, psbVarArr2[i2], ((rsb[]) ((Object[]) ym9Var4.d))[i2], false);
                i2++;
            }
            if (this.u) {
                int i3 = 0;
                while (i3 < e()) {
                    int i4 = i3 + 1;
                    j(arrayList, new psb(i3, i4), new rsb(0), true);
                    i3 = i4;
                }
            }
            int e = e();
            j(arrayList, new psb(0, e), this.v, false);
            j(arrayList2, new psb(e, 0), this.w, false);
            jsb[] q = q(arrayList);
            jsb[] q2 = q(arrayList2);
            Object[] objArr = (Object[]) Array.newInstance(jsb[].class.getComponentType(), q.length + q2.length);
            System.arraycopy(q, 0, objArr, 0, q.length);
            System.arraycopy(q2, 0, objArr, q.length, q2.length);
            this.n = (jsb[]) objArr;
        }
        if (!this.o) {
            ym9 ym9Var5 = this.f;
            if (ym9Var5 == null) {
                ym9Var5 = c(true);
                this.f = ym9Var5;
            }
            if (!this.g) {
                a(ym9Var5, true);
                this.g = true;
            }
            ym9 ym9Var6 = this.h;
            if (ym9Var6 == null) {
                ym9Var6 = c(false);
                this.h = ym9Var6;
            }
            if (!this.i) {
                a(ym9Var6, false);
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
        vsb.h("Table grid count out of bounds");
        throw null;
    }

    public final ym9 f() {
        ssb ssbVar;
        int i;
        int i2;
        int i3;
        ssb ssbVar2;
        msb msbVar;
        ym9 ym9Var = this.d;
        boolean z = this.a;
        vsb vsbVar = this.x;
        if (ym9Var == null) {
            ksb ksbVar = new ksb(ssb.class, msb.class);
            int childCount = vsbVar.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                qsb qsbVar = vsbVar.e(i4).a;
                if (z) {
                    ssbVar2 = qsbVar.b;
                } else {
                    ssbVar2 = qsbVar.a;
                }
                ssb ssbVar3 = ssb.e;
                switch (ssbVar2.a(z).a) {
                    case 3:
                        msbVar = new msb();
                        break;
                    default:
                        msbVar = new msb();
                        break;
                }
                ksbVar.add(Pair.create(ssbVar2, msbVar));
            }
            ym9Var = ksbVar.h();
            this.d = ym9Var;
        }
        if (!this.e) {
            for (msb msbVar2 : (msb[]) ((Object[]) ym9Var.d)) {
                msbVar2.c();
            }
            int childCount2 = vsbVar.getChildCount();
            for (int i5 = 0; i5 < childCount2; i5++) {
                osb e = vsbVar.e(i5);
                qsb qsbVar2 = e.a;
                if (z) {
                    ssbVar = qsbVar2.b;
                    i = e.k;
                } else {
                    ssbVar = qsbVar2.a;
                    i = e.l;
                }
                int f = vsbVar.f(e, z, false) + vsbVar.f(e, z, true) + i;
                float f2 = ssbVar.d;
                if (f2 == 0.0f) {
                    i2 = 0;
                } else {
                    i2 = this.t[i5];
                }
                int i6 = f + i2;
                ym9 ym9Var2 = this.d;
                msb msbVar3 = (msb) ((Object[]) ym9Var2.d)[((int[]) ym9Var2.b)[i5]];
                int i7 = msbVar3.c;
                if (ssbVar.c == vsb.U && f2 == 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                msbVar3.c = i7 & i3;
                int a = ssbVar.a(z).a(e, i6);
                msbVar3.b(a, i6 - a);
            }
            this.e = true;
        }
        return this.d;
    }

    public final int[] g() {
        ssb ssbVar;
        boolean z;
        ssb ssbVar2;
        int[] iArr = this.p;
        if (iArr == null) {
            iArr = new int[e() + 1];
            this.p = iArr;
        }
        if (!this.q) {
            boolean z2 = this.s;
            float f = 0.0f;
            boolean z3 = this.a;
            vsb vsbVar = this.x;
            if (!z2) {
                int childCount = vsbVar.getChildCount();
                int i = 0;
                while (true) {
                    if (i < childCount) {
                        qsb qsbVar = vsbVar.e(i).a;
                        if (z3) {
                            ssbVar2 = qsbVar.b;
                        } else {
                            ssbVar2 = qsbVar.a;
                        }
                        if (ssbVar2.d != 0.0f) {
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
                    iArr2 = new int[vsbVar.getChildCount()];
                    this.t = iArr2;
                }
                Arrays.fill(iArr2, 0);
                p(d(), iArr, true);
                int childCount2 = (vsbVar.getChildCount() * this.v.a) + 1;
                if (childCount2 >= 2) {
                    int childCount3 = vsbVar.getChildCount();
                    for (int i2 = 0; i2 < childCount3; i2++) {
                        qsb qsbVar2 = vsbVar.e(i2).a;
                        if (z3) {
                            ssbVar = qsbVar2.b;
                        } else {
                            ssbVar = qsbVar2.a;
                        }
                        f += ssbVar.d;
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
        ssb ssbVar;
        int i = this.c;
        int i2 = Integer.MIN_VALUE;
        if (i == Integer.MIN_VALUE) {
            vsb vsbVar = this.x;
            int childCount = vsbVar.getChildCount();
            int i3 = -1;
            for (int i4 = 0; i4 < childCount; i4++) {
                qsb qsbVar = vsbVar.e(i4).a;
                if (this.a) {
                    ssbVar = qsbVar.b;
                } else {
                    ssbVar = qsbVar.a;
                }
                psb psbVar = ssbVar.b;
                i3 = Math.max(Math.max(Math.max(i3, psbVar.a), psbVar.b), psbVar.a());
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
        rsb rsbVar = this.w;
        rsb rsbVar2 = this.v;
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode != 1073741824) {
                    return 0;
                }
                rsbVar2.a = size;
                rsbVar.a = -size;
                this.q = false;
                return g()[e()];
            }
            rsbVar2.a = 0;
            rsbVar.a = -100000;
            this.q = false;
            return g()[e()];
        }
        rsbVar2.a = 0;
        rsbVar.a = -size;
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
            vsb.h(str.concat("Count must be greater than or equal to the maximum of all grid indices (and spans) defined in the LayoutParams of each child"));
            throw null;
        }
        this.b = i;
    }

    public final void o(float f, int i) {
        ssb ssbVar;
        Arrays.fill(this.t, 0);
        vsb vsbVar = this.x;
        int childCount = vsbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            qsb qsbVar = vsbVar.e(i2).a;
            if (this.a) {
                ssbVar = qsbVar.b;
            } else {
                ssbVar = qsbVar.a;
            }
            float f2 = ssbVar.d;
            if (f2 != 0.0f) {
                int round = Math.round((i * f2) / f);
                this.t[i2] = round;
                i -= round;
                f -= f2;
            }
        }
    }

    public final boolean p(jsb[] jsbVarArr, int[] iArr, boolean z) {
        int e = e() + 1;
        loop0: for (int i = 0; i < jsbVarArr.length; i++) {
            Arrays.fill(iArr, 0);
            for (int i2 = 0; i2 < e; i2++) {
                boolean z2 = false;
                for (jsb jsbVar : jsbVarArr) {
                    z2 |= m(iArr, jsbVar);
                }
                if (!z2) {
                    break loop0;
                }
            }
            if (!z) {
                return false;
            }
            boolean[] zArr = new boolean[jsbVarArr.length];
            for (int i3 = 0; i3 < e; i3++) {
                int length = jsbVarArr.length;
                for (int i4 = 0; i4 < length; i4++) {
                    zArr[i4] = zArr[i4] | m(iArr, jsbVarArr[i4]);
                }
            }
            int i5 = 0;
            while (true) {
                if (i5 >= jsbVarArr.length) {
                    break;
                }
                if (zArr[i5]) {
                    jsb jsbVar2 = jsbVarArr[i5];
                    psb psbVar = jsbVar2.a;
                    if (psbVar.a >= psbVar.b) {
                        jsbVar2.c = false;
                        break;
                    }
                }
                i5++;
            }
        }
        return true;
    }

    public final jsb[] q(ArrayList arrayList) {
        ccc cccVar = new ccc(this, (jsb[]) arrayList.toArray(new jsb[0]));
        int length = ((jsb[][]) cccVar.d).length;
        for (int i = 0; i < length; i++) {
            cccVar.w(i);
        }
        return (jsb[]) cccVar.c;
    }
}
