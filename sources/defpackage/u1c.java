package defpackage;

import android.util.Pair;
import android.view.View;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
public final class u1c {
    public final boolean a;
    public xg8 d;
    public xg8 f;
    public xg8 h;
    public int[] j;
    public int[] l;
    public s1c[] n;
    public int[] p;
    public boolean r;
    public int[] t;
    public final e2c x;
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
    public final a2c v = new a2c(0);
    public final a2c w = new a2c(-100000);

    public u1c(e2c e2cVar, boolean z) {
        this.x = e2cVar;
        this.a = z;
    }

    public static void j(ArrayList arrayList, y1c y1cVar, a2c a2cVar, boolean z) {
        if (y1cVar.a() != 0) {
            if (z) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((s1c) obj).a.equals(y1cVar)) {
                        return;
                    }
                }
            }
            arrayList.add(new s1c(y1cVar, a2cVar));
        }
    }

    public static boolean m(int[] iArr, s1c s1cVar) {
        if (s1cVar.c) {
            y1c y1cVar = s1cVar.a;
            int i = y1cVar.a;
            int i2 = y1cVar.b;
            int i3 = iArr[i] + s1cVar.b.a;
            if (i3 > iArr[i2]) {
                iArr[i2] = i3;
                return true;
            }
            return false;
        }
        return false;
    }

    public final void a(xg8 xg8Var, boolean z) {
        for (a2c a2cVar : (a2c[]) ((Object[]) xg8Var.d)) {
            a2cVar.a = Integer.MIN_VALUE;
        }
        v1c[] v1cVarArr = (v1c[]) ((Object[]) f().d);
        for (int i = 0; i < v1cVarArr.length; i++) {
            int d = v1cVarArr[i].d(z);
            a2c a2cVar2 = (a2c) ((Object[]) xg8Var.d)[((int[]) xg8Var.b)[i]];
            int i2 = a2cVar2.a;
            if (!z) {
                d = -d;
            }
            a2cVar2.a = Math.max(i2, d);
        }
    }

    public final void b(boolean z) {
        int[] iArr;
        b2c b2cVar;
        int i;
        if (z) {
            iArr = this.j;
        } else {
            iArr = this.l;
        }
        e2c e2cVar = this.x;
        int childCount = e2cVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            x1c e = e2cVar.e(i2);
            z1c z1cVar = e.a;
            boolean z2 = this.a;
            if (z2) {
                b2cVar = z1cVar.b;
            } else {
                b2cVar = z1cVar.a;
            }
            y1c y1cVar = b2cVar.b;
            if (z) {
                i = y1cVar.a;
            } else {
                i = y1cVar.b;
            }
            iArr[i] = Math.max(iArr[i], e2cVar.g(e, z2, z));
        }
    }

    public final xg8 c(boolean z) {
        y1c y1cVar;
        t1c t1cVar = new t1c(y1c.class, a2c.class);
        b2c[] b2cVarArr = (b2c[]) ((Object[]) f().c);
        int length = b2cVarArr.length;
        for (int i = 0; i < length; i++) {
            if (z) {
                y1cVar = b2cVarArr[i].b;
            } else {
                y1c y1cVar2 = b2cVarArr[i].b;
                y1cVar = new y1c(y1cVar2.b, y1cVar2.a);
            }
            ?? obj = new Object();
            obj.a = Integer.MIN_VALUE;
            t1cVar.add(Pair.create(y1cVar, obj));
        }
        return t1cVar.c();
    }

    public final s1c[] d() {
        if (this.n == null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            xg8 xg8Var = this.f;
            if (xg8Var == null) {
                xg8Var = c(true);
                this.f = xg8Var;
            }
            if (!this.g) {
                a(xg8Var, true);
                this.g = true;
            }
            xg8 xg8Var2 = this.f;
            int i = 0;
            while (true) {
                y1c[] y1cVarArr = (y1c[]) ((Object[]) xg8Var2.c);
                if (i >= y1cVarArr.length) {
                    break;
                }
                j(arrayList, y1cVarArr[i], ((a2c[]) ((Object[]) xg8Var2.d))[i], false);
                i++;
            }
            xg8 xg8Var3 = this.h;
            if (xg8Var3 == null) {
                xg8Var3 = c(false);
                this.h = xg8Var3;
            }
            if (!this.i) {
                a(xg8Var3, false);
                this.i = true;
            }
            xg8 xg8Var4 = this.h;
            int i2 = 0;
            while (true) {
                y1c[] y1cVarArr2 = (y1c[]) ((Object[]) xg8Var4.c);
                if (i2 >= y1cVarArr2.length) {
                    break;
                }
                j(arrayList2, y1cVarArr2[i2], ((a2c[]) ((Object[]) xg8Var4.d))[i2], false);
                i2++;
            }
            if (this.u) {
                int i3 = 0;
                while (i3 < e()) {
                    int i4 = i3 + 1;
                    j(arrayList, new y1c(i3, i4), new a2c(0), true);
                    i3 = i4;
                }
            }
            int e = e();
            j(arrayList, new y1c(0, e), this.v, false);
            j(arrayList2, new y1c(e, 0), this.w, false);
            s1c[] q = q(arrayList);
            s1c[] q2 = q(arrayList2);
            Object[] objArr = (Object[]) Array.newInstance(s1c[].class.getComponentType(), q.length + q2.length);
            System.arraycopy(q, 0, objArr, 0, q.length);
            System.arraycopy(q2, 0, objArr, q.length, q2.length);
            this.n = (s1c[]) objArr;
        }
        if (!this.o) {
            xg8 xg8Var5 = this.f;
            if (xg8Var5 == null) {
                xg8Var5 = c(true);
                this.f = xg8Var5;
            }
            if (!this.g) {
                a(xg8Var5, true);
                this.g = true;
            }
            xg8 xg8Var6 = this.h;
            if (xg8Var6 == null) {
                xg8Var6 = c(false);
                this.h = xg8Var6;
            }
            if (!this.i) {
                a(xg8Var6, false);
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
        e2c.h("Table grid count out of bounds");
        throw null;
    }

    public final xg8 f() {
        b2c b2cVar;
        int i;
        int i2;
        int i3;
        b2c b2cVar2;
        v1c v1cVar;
        xg8 xg8Var = this.d;
        boolean z = this.a;
        e2c e2cVar = this.x;
        if (xg8Var == null) {
            t1c t1cVar = new t1c(b2c.class, v1c.class);
            int childCount = e2cVar.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                z1c z1cVar = e2cVar.e(i4).a;
                if (z) {
                    b2cVar2 = z1cVar.b;
                } else {
                    b2cVar2 = z1cVar.a;
                }
                b2c b2cVar3 = b2c.e;
                switch (b2cVar2.a(z).a) {
                    case 3:
                        v1cVar = new v1c();
                        break;
                    default:
                        v1cVar = new v1c();
                        break;
                }
                t1cVar.add(Pair.create(b2cVar2, v1cVar));
            }
            xg8Var = t1cVar.c();
            this.d = xg8Var;
        }
        if (!this.e) {
            for (v1c v1cVar2 : (v1c[]) ((Object[]) xg8Var.d)) {
                v1cVar2.c();
            }
            int childCount2 = e2cVar.getChildCount();
            for (int i5 = 0; i5 < childCount2; i5++) {
                x1c e = e2cVar.e(i5);
                z1c z1cVar2 = e.a;
                if (z) {
                    b2cVar = z1cVar2.b;
                    i = e.k;
                } else {
                    b2cVar = z1cVar2.a;
                    i = e.l;
                }
                int f = e2cVar.f(e, z, false) + e2cVar.f(e, z, true) + i;
                float f2 = b2cVar.d;
                if (f2 == 0.0f) {
                    i2 = 0;
                } else {
                    i2 = this.t[i5];
                }
                int i6 = f + i2;
                xg8 xg8Var2 = this.d;
                v1c v1cVar3 = (v1c) ((Object[]) xg8Var2.d)[((int[]) xg8Var2.b)[i5]];
                int i7 = v1cVar3.c;
                if (b2cVar.c == e2c.a0 && f2 == 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                v1cVar3.c = i7 & i3;
                int a = b2cVar.a(z).a(e, i6);
                v1cVar3.b(a, i6 - a);
            }
            this.e = true;
        }
        return this.d;
    }

    public final int[] g() {
        b2c b2cVar;
        boolean z;
        b2c b2cVar2;
        int[] iArr = this.p;
        if (iArr == null) {
            iArr = new int[e() + 1];
            this.p = iArr;
        }
        if (!this.q) {
            boolean z2 = this.s;
            float f = 0.0f;
            boolean z3 = this.a;
            e2c e2cVar = this.x;
            if (!z2) {
                int childCount = e2cVar.getChildCount();
                int i = 0;
                while (true) {
                    if (i < childCount) {
                        z1c z1cVar = e2cVar.e(i).a;
                        if (z3) {
                            b2cVar2 = z1cVar.b;
                        } else {
                            b2cVar2 = z1cVar.a;
                        }
                        if (b2cVar2.d != 0.0f) {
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
                    iArr2 = new int[e2cVar.getChildCount()];
                    this.t = iArr2;
                }
                Arrays.fill(iArr2, 0);
                p(d(), iArr, true);
                int childCount2 = (e2cVar.getChildCount() * this.v.a) + 1;
                if (childCount2 >= 2) {
                    int childCount3 = e2cVar.getChildCount();
                    for (int i2 = 0; i2 < childCount3; i2++) {
                        z1c z1cVar2 = e2cVar.e(i2).a;
                        if (z3) {
                            b2cVar = z1cVar2.b;
                        } else {
                            b2cVar = z1cVar2.a;
                        }
                        f += b2cVar.d;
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
        b2c b2cVar;
        int i = this.c;
        int i2 = Integer.MIN_VALUE;
        if (i == Integer.MIN_VALUE) {
            e2c e2cVar = this.x;
            int childCount = e2cVar.getChildCount();
            int i3 = -1;
            for (int i4 = 0; i4 < childCount; i4++) {
                z1c z1cVar = e2cVar.e(i4).a;
                if (this.a) {
                    b2cVar = z1cVar.b;
                } else {
                    b2cVar = z1cVar.a;
                }
                y1c y1cVar = b2cVar.b;
                i3 = Math.max(Math.max(Math.max(i3, y1cVar.a), y1cVar.b), y1cVar.a());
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
        a2c a2cVar = this.w;
        a2c a2cVar2 = this.v;
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode != 1073741824) {
                    return 0;
                }
                a2cVar2.a = size;
                a2cVar.a = -size;
                this.q = false;
                return g()[e()];
            }
            a2cVar2.a = 0;
            a2cVar.a = -100000;
            this.q = false;
            return g()[e()];
        }
        a2cVar2.a = 0;
        a2cVar.a = -size;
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
            e2c.h(str.concat("Count must be greater than or equal to the maximum of all grid indices (and spans) defined in the LayoutParams of each child"));
            throw null;
        }
        this.b = i;
    }

    public final void o(float f, int i) {
        b2c b2cVar;
        Arrays.fill(this.t, 0);
        e2c e2cVar = this.x;
        int childCount = e2cVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            z1c z1cVar = e2cVar.e(i2).a;
            if (this.a) {
                b2cVar = z1cVar.b;
            } else {
                b2cVar = z1cVar.a;
            }
            float f2 = b2cVar.d;
            if (f2 != 0.0f) {
                int round = Math.round((i * f2) / f);
                this.t[i2] = round;
                i -= round;
                f -= f2;
            }
        }
    }

    public final boolean p(s1c[] s1cVarArr, int[] iArr, boolean z) {
        int e = e() + 1;
        loop0: for (int i = 0; i < s1cVarArr.length; i++) {
            Arrays.fill(iArr, 0);
            for (int i2 = 0; i2 < e; i2++) {
                boolean z2 = false;
                for (s1c s1cVar : s1cVarArr) {
                    z2 |= m(iArr, s1cVar);
                }
                if (!z2) {
                    break loop0;
                }
            }
            if (!z) {
                return false;
            }
            boolean[] zArr = new boolean[s1cVarArr.length];
            for (int i3 = 0; i3 < e; i3++) {
                int length = s1cVarArr.length;
                for (int i4 = 0; i4 < length; i4++) {
                    zArr[i4] = zArr[i4] | m(iArr, s1cVarArr[i4]);
                }
            }
            int i5 = 0;
            while (true) {
                if (i5 >= s1cVarArr.length) {
                    break;
                }
                if (zArr[i5]) {
                    s1c s1cVar2 = s1cVarArr[i5];
                    y1c y1cVar = s1cVar2.a;
                    if (y1cVar.a >= y1cVar.b) {
                        s1cVar2.c = false;
                        break;
                    }
                }
                i5++;
            }
        }
        return true;
    }

    public final s1c[] q(ArrayList arrayList) {
        rlc rlcVar = new rlc(this, (s1c[]) arrayList.toArray(new s1c[0]));
        int length = ((s1c[][]) rlcVar.d).length;
        for (int i = 0; i < length; i++) {
            rlcVar.y(i);
        }
        return (s1c[]) rlcVar.c;
    }
}
