package defpackage;

import android.util.Pair;
import android.view.View;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
public final class hqb {
    public final boolean a;
    public ou9 d;
    public ou9 f;
    public ou9 h;
    public int[] j;
    public int[] l;
    public fqb[] n;
    public int[] p;
    public boolean r;
    public int[] t;
    public final rqb x;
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
    public final nqb v = new nqb(0);
    public final nqb w = new nqb(-100000);

    public hqb(rqb rqbVar, boolean z) {
        this.x = rqbVar;
        this.a = z;
    }

    public static void j(ArrayList arrayList, lqb lqbVar, nqb nqbVar, boolean z) {
        if (lqbVar.a() != 0) {
            if (z) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((fqb) obj).a.equals(lqbVar)) {
                        return;
                    }
                }
            }
            arrayList.add(new fqb(lqbVar, nqbVar));
        }
    }

    public static boolean m(int[] iArr, fqb fqbVar) {
        if (fqbVar.c) {
            lqb lqbVar = fqbVar.a;
            int i = lqbVar.a;
            int i2 = lqbVar.b;
            int i3 = iArr[i] + fqbVar.b.a;
            if (i3 > iArr[i2]) {
                iArr[i2] = i3;
                return true;
            }
            return false;
        }
        return false;
    }

    public final void a(ou9 ou9Var, boolean z) {
        for (nqb nqbVar : (nqb[]) ((Object[]) ou9Var.d)) {
            nqbVar.a = Integer.MIN_VALUE;
        }
        iqb[] iqbVarArr = (iqb[]) ((Object[]) f().d);
        for (int i = 0; i < iqbVarArr.length; i++) {
            int d = iqbVarArr[i].d(z);
            nqb nqbVar2 = (nqb) ((Object[]) ou9Var.d)[((int[]) ou9Var.b)[i]];
            int i2 = nqbVar2.a;
            if (!z) {
                d = -d;
            }
            nqbVar2.a = Math.max(i2, d);
        }
    }

    public final void b(boolean z) {
        int[] iArr;
        oqb oqbVar;
        int i;
        if (z) {
            iArr = this.j;
        } else {
            iArr = this.l;
        }
        rqb rqbVar = this.x;
        int childCount = rqbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            kqb e = rqbVar.e(i2);
            mqb mqbVar = e.a;
            boolean z2 = this.a;
            if (z2) {
                oqbVar = mqbVar.b;
            } else {
                oqbVar = mqbVar.a;
            }
            lqb lqbVar = oqbVar.b;
            if (z) {
                i = lqbVar.a;
            } else {
                i = lqbVar.b;
            }
            iArr[i] = Math.max(iArr[i], rqbVar.g(e, z2, z));
        }
    }

    public final ou9 c(boolean z) {
        lqb lqbVar;
        gqb gqbVar = new gqb(lqb.class, nqb.class);
        oqb[] oqbVarArr = (oqb[]) ((Object[]) f().c);
        int length = oqbVarArr.length;
        for (int i = 0; i < length; i++) {
            if (z) {
                lqbVar = oqbVarArr[i].b;
            } else {
                lqb lqbVar2 = oqbVarArr[i].b;
                lqbVar = new lqb(lqbVar2.b, lqbVar2.a);
            }
            ?? obj = new Object();
            obj.a = Integer.MIN_VALUE;
            gqbVar.add(Pair.create(lqbVar, obj));
        }
        return gqbVar.h();
    }

    public final fqb[] d() {
        if (this.n == null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ou9 ou9Var = this.f;
            if (ou9Var == null) {
                ou9Var = c(true);
                this.f = ou9Var;
            }
            if (!this.g) {
                a(ou9Var, true);
                this.g = true;
            }
            ou9 ou9Var2 = this.f;
            int i = 0;
            while (true) {
                lqb[] lqbVarArr = (lqb[]) ((Object[]) ou9Var2.c);
                if (i >= lqbVarArr.length) {
                    break;
                }
                j(arrayList, lqbVarArr[i], ((nqb[]) ((Object[]) ou9Var2.d))[i], false);
                i++;
            }
            ou9 ou9Var3 = this.h;
            if (ou9Var3 == null) {
                ou9Var3 = c(false);
                this.h = ou9Var3;
            }
            if (!this.i) {
                a(ou9Var3, false);
                this.i = true;
            }
            ou9 ou9Var4 = this.h;
            int i2 = 0;
            while (true) {
                lqb[] lqbVarArr2 = (lqb[]) ((Object[]) ou9Var4.c);
                if (i2 >= lqbVarArr2.length) {
                    break;
                }
                j(arrayList2, lqbVarArr2[i2], ((nqb[]) ((Object[]) ou9Var4.d))[i2], false);
                i2++;
            }
            if (this.u) {
                int i3 = 0;
                while (i3 < e()) {
                    int i4 = i3 + 1;
                    j(arrayList, new lqb(i3, i4), new nqb(0), true);
                    i3 = i4;
                }
            }
            int e = e();
            j(arrayList, new lqb(0, e), this.v, false);
            j(arrayList2, new lqb(e, 0), this.w, false);
            fqb[] q = q(arrayList);
            fqb[] q2 = q(arrayList2);
            Object[] objArr = (Object[]) Array.newInstance(fqb[].class.getComponentType(), q.length + q2.length);
            System.arraycopy(q, 0, objArr, 0, q.length);
            System.arraycopy(q2, 0, objArr, q.length, q2.length);
            this.n = (fqb[]) objArr;
        }
        if (!this.o) {
            ou9 ou9Var5 = this.f;
            if (ou9Var5 == null) {
                ou9Var5 = c(true);
                this.f = ou9Var5;
            }
            if (!this.g) {
                a(ou9Var5, true);
                this.g = true;
            }
            ou9 ou9Var6 = this.h;
            if (ou9Var6 == null) {
                ou9Var6 = c(false);
                this.h = ou9Var6;
            }
            if (!this.i) {
                a(ou9Var6, false);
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
        rqb.h("Table grid count out of bounds");
        throw null;
    }

    public final ou9 f() {
        oqb oqbVar;
        int i;
        int i2;
        int i3;
        oqb oqbVar2;
        iqb iqbVar;
        ou9 ou9Var = this.d;
        boolean z = this.a;
        rqb rqbVar = this.x;
        if (ou9Var == null) {
            gqb gqbVar = new gqb(oqb.class, iqb.class);
            int childCount = rqbVar.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                mqb mqbVar = rqbVar.e(i4).a;
                if (z) {
                    oqbVar2 = mqbVar.b;
                } else {
                    oqbVar2 = mqbVar.a;
                }
                oqb oqbVar3 = oqb.e;
                switch (oqbVar2.a(z).a) {
                    case 3:
                        iqbVar = new iqb();
                        break;
                    default:
                        iqbVar = new iqb();
                        break;
                }
                gqbVar.add(Pair.create(oqbVar2, iqbVar));
            }
            ou9Var = gqbVar.h();
            this.d = ou9Var;
        }
        if (!this.e) {
            for (iqb iqbVar2 : (iqb[]) ((Object[]) ou9Var.d)) {
                iqbVar2.c();
            }
            int childCount2 = rqbVar.getChildCount();
            for (int i5 = 0; i5 < childCount2; i5++) {
                kqb e = rqbVar.e(i5);
                mqb mqbVar2 = e.a;
                if (z) {
                    oqbVar = mqbVar2.b;
                    i = e.k;
                } else {
                    oqbVar = mqbVar2.a;
                    i = e.l;
                }
                int f = rqbVar.f(e, z, false) + rqbVar.f(e, z, true) + i;
                float f2 = oqbVar.d;
                if (f2 == 0.0f) {
                    i2 = 0;
                } else {
                    i2 = this.t[i5];
                }
                int i6 = f + i2;
                ou9 ou9Var2 = this.d;
                iqb iqbVar3 = (iqb) ((Object[]) ou9Var2.d)[((int[]) ou9Var2.b)[i5]];
                int i7 = iqbVar3.c;
                if (oqbVar.c == rqb.U && f2 == 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                iqbVar3.c = i7 & i3;
                int a = oqbVar.a(z).a(e, i6);
                iqbVar3.b(a, i6 - a);
            }
            this.e = true;
        }
        return this.d;
    }

    public final int[] g() {
        oqb oqbVar;
        boolean z;
        oqb oqbVar2;
        int[] iArr = this.p;
        if (iArr == null) {
            iArr = new int[e() + 1];
            this.p = iArr;
        }
        if (!this.q) {
            boolean z2 = this.s;
            float f = 0.0f;
            boolean z3 = this.a;
            rqb rqbVar = this.x;
            if (!z2) {
                int childCount = rqbVar.getChildCount();
                int i = 0;
                while (true) {
                    if (i < childCount) {
                        mqb mqbVar = rqbVar.e(i).a;
                        if (z3) {
                            oqbVar2 = mqbVar.b;
                        } else {
                            oqbVar2 = mqbVar.a;
                        }
                        if (oqbVar2.d != 0.0f) {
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
                    iArr2 = new int[rqbVar.getChildCount()];
                    this.t = iArr2;
                }
                Arrays.fill(iArr2, 0);
                p(d(), iArr, true);
                int childCount2 = (rqbVar.getChildCount() * this.v.a) + 1;
                if (childCount2 >= 2) {
                    int childCount3 = rqbVar.getChildCount();
                    for (int i2 = 0; i2 < childCount3; i2++) {
                        mqb mqbVar2 = rqbVar.e(i2).a;
                        if (z3) {
                            oqbVar = mqbVar2.b;
                        } else {
                            oqbVar = mqbVar2.a;
                        }
                        f += oqbVar.d;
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
        oqb oqbVar;
        int i = this.c;
        int i2 = Integer.MIN_VALUE;
        if (i == Integer.MIN_VALUE) {
            rqb rqbVar = this.x;
            int childCount = rqbVar.getChildCount();
            int i3 = -1;
            for (int i4 = 0; i4 < childCount; i4++) {
                mqb mqbVar = rqbVar.e(i4).a;
                if (this.a) {
                    oqbVar = mqbVar.b;
                } else {
                    oqbVar = mqbVar.a;
                }
                lqb lqbVar = oqbVar.b;
                i3 = Math.max(Math.max(Math.max(i3, lqbVar.a), lqbVar.b), lqbVar.a());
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
        nqb nqbVar = this.w;
        nqb nqbVar2 = this.v;
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode != 1073741824) {
                    return 0;
                }
                nqbVar2.a = size;
                nqbVar.a = -size;
                this.q = false;
                return g()[e()];
            }
            nqbVar2.a = 0;
            nqbVar.a = -100000;
            this.q = false;
            return g()[e()];
        }
        nqbVar2.a = 0;
        nqbVar.a = -size;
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
            rqb.h(str.concat("Count must be greater than or equal to the maximum of all grid indices (and spans) defined in the LayoutParams of each child"));
            throw null;
        }
        this.b = i;
    }

    public final void o(float f, int i) {
        oqb oqbVar;
        Arrays.fill(this.t, 0);
        rqb rqbVar = this.x;
        int childCount = rqbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            mqb mqbVar = rqbVar.e(i2).a;
            if (this.a) {
                oqbVar = mqbVar.b;
            } else {
                oqbVar = mqbVar.a;
            }
            float f2 = oqbVar.d;
            if (f2 != 0.0f) {
                int round = Math.round((i * f2) / f);
                this.t[i2] = round;
                i -= round;
                f -= f2;
            }
        }
    }

    public final boolean p(fqb[] fqbVarArr, int[] iArr, boolean z) {
        int e = e() + 1;
        loop0: for (int i = 0; i < fqbVarArr.length; i++) {
            Arrays.fill(iArr, 0);
            for (int i2 = 0; i2 < e; i2++) {
                boolean z2 = false;
                for (fqb fqbVar : fqbVarArr) {
                    z2 |= m(iArr, fqbVar);
                }
                if (!z2) {
                    break loop0;
                }
            }
            if (!z) {
                return false;
            }
            boolean[] zArr = new boolean[fqbVarArr.length];
            for (int i3 = 0; i3 < e; i3++) {
                int length = fqbVarArr.length;
                for (int i4 = 0; i4 < length; i4++) {
                    zArr[i4] = zArr[i4] | m(iArr, fqbVarArr[i4]);
                }
            }
            int i5 = 0;
            while (true) {
                if (i5 >= fqbVarArr.length) {
                    break;
                }
                if (zArr[i5]) {
                    fqb fqbVar2 = fqbVarArr[i5];
                    lqb lqbVar = fqbVar2.a;
                    if (lqbVar.a >= lqbVar.b) {
                        fqbVar2.c = false;
                        break;
                    }
                }
                i5++;
            }
        }
        return true;
    }

    public final fqb[] q(ArrayList arrayList) {
        v9c v9cVar = new v9c(this, (fqb[]) arrayList.toArray(new fqb[0]));
        int length = ((fqb[][]) v9cVar.d).length;
        for (int i = 0; i < length; i++) {
            v9cVar.w(i);
        }
        return (fqb[]) v9cVar.c;
    }
}
