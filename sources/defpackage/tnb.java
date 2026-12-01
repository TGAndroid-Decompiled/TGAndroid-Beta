package defpackage;

import android.util.Pair;
import android.view.View;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
public final class tnb {
    public final boolean a;
    public is9 d;
    public is9 f;
    public is9 h;
    public int[] j;
    public int[] l;
    public rnb[] n;
    public int[] p;
    public boolean r;
    public int[] t;
    public final dob x;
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
    public final znb v = new znb(0);
    public final znb w = new znb(-100000);

    public tnb(dob dobVar, boolean z) {
        this.x = dobVar;
        this.a = z;
    }

    public static void j(ArrayList arrayList, xnb xnbVar, znb znbVar, boolean z) {
        if (xnbVar.a() != 0) {
            if (z) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((rnb) obj).a.equals(xnbVar)) {
                        return;
                    }
                }
            }
            arrayList.add(new rnb(xnbVar, znbVar));
        }
    }

    public static boolean m(int[] iArr, rnb rnbVar) {
        if (rnbVar.c) {
            xnb xnbVar = rnbVar.a;
            int i = xnbVar.a;
            int i2 = xnbVar.b;
            int i3 = iArr[i] + rnbVar.b.a;
            if (i3 > iArr[i2]) {
                iArr[i2] = i3;
                return true;
            }
            return false;
        }
        return false;
    }

    public final void a(is9 is9Var, boolean z) {
        for (znb znbVar : (znb[]) ((Object[]) is9Var.d)) {
            znbVar.a = Integer.MIN_VALUE;
        }
        unb[] unbVarArr = (unb[]) ((Object[]) f().d);
        for (int i = 0; i < unbVarArr.length; i++) {
            int d = unbVarArr[i].d(z);
            znb znbVar2 = (znb) ((Object[]) is9Var.d)[((int[]) is9Var.b)[i]];
            int i2 = znbVar2.a;
            if (!z) {
                d = -d;
            }
            znbVar2.a = Math.max(i2, d);
        }
    }

    public final void b(boolean z) {
        int[] iArr;
        aob aobVar;
        int i;
        if (z) {
            iArr = this.j;
        } else {
            iArr = this.l;
        }
        dob dobVar = this.x;
        int childCount = dobVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            wnb e = dobVar.e(i2);
            ynb ynbVar = e.a;
            boolean z2 = this.a;
            if (z2) {
                aobVar = ynbVar.b;
            } else {
                aobVar = ynbVar.a;
            }
            xnb xnbVar = aobVar.b;
            if (z) {
                i = xnbVar.a;
            } else {
                i = xnbVar.b;
            }
            iArr[i] = Math.max(iArr[i], dobVar.g(e, z2, z));
        }
    }

    public final is9 c(boolean z) {
        xnb xnbVar;
        snb snbVar = new snb(xnb.class, znb.class);
        aob[] aobVarArr = (aob[]) ((Object[]) f().c);
        int length = aobVarArr.length;
        for (int i = 0; i < length; i++) {
            if (z) {
                xnbVar = aobVarArr[i].b;
            } else {
                xnb xnbVar2 = aobVarArr[i].b;
                xnbVar = new xnb(xnbVar2.b, xnbVar2.a);
            }
            ?? obj = new Object();
            obj.a = Integer.MIN_VALUE;
            snbVar.add(Pair.create(xnbVar, obj));
        }
        return snbVar.h();
    }

    public final rnb[] d() {
        if (this.n == null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            is9 is9Var = this.f;
            if (is9Var == null) {
                is9Var = c(true);
                this.f = is9Var;
            }
            if (!this.g) {
                a(is9Var, true);
                this.g = true;
            }
            is9 is9Var2 = this.f;
            int i = 0;
            while (true) {
                xnb[] xnbVarArr = (xnb[]) ((Object[]) is9Var2.c);
                if (i >= xnbVarArr.length) {
                    break;
                }
                j(arrayList, xnbVarArr[i], ((znb[]) ((Object[]) is9Var2.d))[i], false);
                i++;
            }
            is9 is9Var3 = this.h;
            if (is9Var3 == null) {
                is9Var3 = c(false);
                this.h = is9Var3;
            }
            if (!this.i) {
                a(is9Var3, false);
                this.i = true;
            }
            is9 is9Var4 = this.h;
            int i2 = 0;
            while (true) {
                xnb[] xnbVarArr2 = (xnb[]) ((Object[]) is9Var4.c);
                if (i2 >= xnbVarArr2.length) {
                    break;
                }
                j(arrayList2, xnbVarArr2[i2], ((znb[]) ((Object[]) is9Var4.d))[i2], false);
                i2++;
            }
            if (this.u) {
                int i3 = 0;
                while (i3 < e()) {
                    int i4 = i3 + 1;
                    j(arrayList, new xnb(i3, i4), new znb(0), true);
                    i3 = i4;
                }
            }
            int e = e();
            j(arrayList, new xnb(0, e), this.v, false);
            j(arrayList2, new xnb(e, 0), this.w, false);
            rnb[] q = q(arrayList);
            rnb[] q2 = q(arrayList2);
            Object[] objArr = (Object[]) Array.newInstance(rnb[].class.getComponentType(), q.length + q2.length);
            System.arraycopy(q, 0, objArr, 0, q.length);
            System.arraycopy(q2, 0, objArr, q.length, q2.length);
            this.n = (rnb[]) objArr;
        }
        if (!this.o) {
            is9 is9Var5 = this.f;
            if (is9Var5 == null) {
                is9Var5 = c(true);
                this.f = is9Var5;
            }
            if (!this.g) {
                a(is9Var5, true);
                this.g = true;
            }
            is9 is9Var6 = this.h;
            if (is9Var6 == null) {
                is9Var6 = c(false);
                this.h = is9Var6;
            }
            if (!this.i) {
                a(is9Var6, false);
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
        dob.h("Table grid count out of bounds");
        throw null;
    }

    public final is9 f() {
        aob aobVar;
        int i;
        int i2;
        int i3;
        aob aobVar2;
        unb unbVar;
        is9 is9Var = this.d;
        boolean z = this.a;
        dob dobVar = this.x;
        if (is9Var == null) {
            snb snbVar = new snb(aob.class, unb.class);
            int childCount = dobVar.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                ynb ynbVar = dobVar.e(i4).a;
                if (z) {
                    aobVar2 = ynbVar.b;
                } else {
                    aobVar2 = ynbVar.a;
                }
                aob aobVar3 = aob.e;
                switch (aobVar2.a(z).a) {
                    case 3:
                        unbVar = new unb();
                        break;
                    default:
                        unbVar = new unb();
                        break;
                }
                snbVar.add(Pair.create(aobVar2, unbVar));
            }
            is9Var = snbVar.h();
            this.d = is9Var;
        }
        if (!this.e) {
            for (unb unbVar2 : (unb[]) ((Object[]) is9Var.d)) {
                unbVar2.c();
            }
            int childCount2 = dobVar.getChildCount();
            for (int i5 = 0; i5 < childCount2; i5++) {
                wnb e = dobVar.e(i5);
                ynb ynbVar2 = e.a;
                if (z) {
                    aobVar = ynbVar2.b;
                    i = e.k;
                } else {
                    aobVar = ynbVar2.a;
                    i = e.l;
                }
                int f = dobVar.f(e, z, false) + dobVar.f(e, z, true) + i;
                float f2 = aobVar.d;
                if (f2 == 0.0f) {
                    i2 = 0;
                } else {
                    i2 = this.t[i5];
                }
                int i6 = f + i2;
                is9 is9Var2 = this.d;
                unb unbVar3 = (unb) ((Object[]) is9Var2.d)[((int[]) is9Var2.b)[i5]];
                int i7 = unbVar3.c;
                if (aobVar.c == dob.U && f2 == 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                unbVar3.c = i7 & i3;
                int a = aobVar.a(z).a(e, i6);
                unbVar3.b(a, i6 - a);
            }
            this.e = true;
        }
        return this.d;
    }

    public final int[] g() {
        aob aobVar;
        boolean z;
        aob aobVar2;
        int[] iArr = this.p;
        if (iArr == null) {
            iArr = new int[e() + 1];
            this.p = iArr;
        }
        if (!this.q) {
            boolean z2 = this.s;
            float f = 0.0f;
            boolean z3 = this.a;
            dob dobVar = this.x;
            if (!z2) {
                int childCount = dobVar.getChildCount();
                int i = 0;
                while (true) {
                    if (i < childCount) {
                        ynb ynbVar = dobVar.e(i).a;
                        if (z3) {
                            aobVar2 = ynbVar.b;
                        } else {
                            aobVar2 = ynbVar.a;
                        }
                        if (aobVar2.d != 0.0f) {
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
                    iArr2 = new int[dobVar.getChildCount()];
                    this.t = iArr2;
                }
                Arrays.fill(iArr2, 0);
                p(d(), iArr, true);
                int childCount2 = (dobVar.getChildCount() * this.v.a) + 1;
                if (childCount2 >= 2) {
                    int childCount3 = dobVar.getChildCount();
                    for (int i2 = 0; i2 < childCount3; i2++) {
                        ynb ynbVar2 = dobVar.e(i2).a;
                        if (z3) {
                            aobVar = ynbVar2.b;
                        } else {
                            aobVar = ynbVar2.a;
                        }
                        f += aobVar.d;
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
        aob aobVar;
        int i = this.c;
        int i2 = Integer.MIN_VALUE;
        if (i == Integer.MIN_VALUE) {
            dob dobVar = this.x;
            int childCount = dobVar.getChildCount();
            int i3 = -1;
            for (int i4 = 0; i4 < childCount; i4++) {
                ynb ynbVar = dobVar.e(i4).a;
                if (this.a) {
                    aobVar = ynbVar.b;
                } else {
                    aobVar = ynbVar.a;
                }
                xnb xnbVar = aobVar.b;
                i3 = Math.max(Math.max(Math.max(i3, xnbVar.a), xnbVar.b), xnbVar.a());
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
        znb znbVar = this.w;
        znb znbVar2 = this.v;
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode != 1073741824) {
                    return 0;
                }
                znbVar2.a = size;
                znbVar.a = -size;
                this.q = false;
                return g()[e()];
            }
            znbVar2.a = 0;
            znbVar.a = -100000;
            this.q = false;
            return g()[e()];
        }
        znbVar2.a = 0;
        znbVar.a = -size;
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
            dob.h(str.concat("Count must be greater than or equal to the maximum of all grid indices (and spans) defined in the LayoutParams of each child"));
            throw null;
        }
        this.b = i;
    }

    public final void o(float f, int i) {
        aob aobVar;
        Arrays.fill(this.t, 0);
        dob dobVar = this.x;
        int childCount = dobVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            ynb ynbVar = dobVar.e(i2).a;
            if (this.a) {
                aobVar = ynbVar.b;
            } else {
                aobVar = ynbVar.a;
            }
            float f2 = aobVar.d;
            if (f2 != 0.0f) {
                int round = Math.round((i * f2) / f);
                this.t[i2] = round;
                i -= round;
                f -= f2;
            }
        }
    }

    public final boolean p(rnb[] rnbVarArr, int[] iArr, boolean z) {
        int e = e() + 1;
        loop0: for (int i = 0; i < rnbVarArr.length; i++) {
            Arrays.fill(iArr, 0);
            for (int i2 = 0; i2 < e; i2++) {
                boolean z2 = false;
                for (rnb rnbVar : rnbVarArr) {
                    z2 |= m(iArr, rnbVar);
                }
                if (!z2) {
                    break loop0;
                }
            }
            if (!z) {
                return false;
            }
            boolean[] zArr = new boolean[rnbVarArr.length];
            for (int i3 = 0; i3 < e; i3++) {
                int length = rnbVarArr.length;
                for (int i4 = 0; i4 < length; i4++) {
                    zArr[i4] = zArr[i4] | m(iArr, rnbVarArr[i4]);
                }
            }
            int i5 = 0;
            while (true) {
                if (i5 >= rnbVarArr.length) {
                    break;
                }
                if (zArr[i5]) {
                    rnb rnbVar2 = rnbVarArr[i5];
                    xnb xnbVar = rnbVar2.a;
                    if (xnbVar.a >= xnbVar.b) {
                        rnbVar2.c = false;
                        break;
                    }
                }
                i5++;
            }
        }
        return true;
    }

    public final rnb[] q(ArrayList arrayList) {
        i7c i7cVar = new i7c(this, (rnb[]) arrayList.toArray(new rnb[0]));
        int length = ((rnb[][]) i7cVar.d).length;
        for (int i = 0; i < length; i++) {
            i7cVar.w(i);
        }
        return (rnb[]) i7cVar.c;
    }
}
