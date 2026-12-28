package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class i07 {
    public final ic3 c;
    public final cpb d;
    public final tu3 e;
    public long f;
    public int g;
    public boolean h;
    public g07 i;
    public final g07[] j;
    public final g07[] k;
    public g07 l;
    public g07 m;
    public int n;
    public Object o;
    public long p;
    public final zme a = new zme();
    public final bne b = new bne();
    public ArrayList q = new ArrayList();

    public i07(ic3 ic3Var, cpb cpbVar, tu3 tu3Var, int i) {
        this.c = ic3Var;
        this.d = cpbVar;
        this.e = tu3Var;
        this.j = new g07[i];
        this.k = new g07[i];
    }

    public static boolean m(g07[] g07VarArr, long[] jArr, g07 g07Var, long j) {
        for (int i = 0; i < g07VarArr.length; i++) {
            g07 g07Var2 = g07VarArr[i];
            if (g07Var2 != null) {
                g07 g07Var3 = g07Var;
                while (true) {
                    g07Var3 = g07Var3.m;
                    if (g07Var3 != null) {
                        if (g07Var3 == g07Var2) {
                            return true;
                        }
                    } else if (g07Var2 == g07Var) {
                        long j2 = jArr[i];
                        if (j2 == Long.MIN_VALUE || j2 >= j) {
                            return true;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return false;
    }

    public static a67 t(cne cneVar, Object obj, long j, long j2, bne bneVar, zme zmeVar) {
        cneVar.g(obj, zmeVar);
        cneVar.n(zmeVar.c, bneVar);
        cneVar.b(obj);
        int i = fa.c.a;
        if (i != 0) {
            if (i == 1) {
                zmeVar.f(0);
            }
            zmeVar.g(0);
        }
        cneVar.g(obj, zmeVar);
        int c = zmeVar.c(j);
        if (c == -1) {
            return new a67(obj, j2, zmeVar.b(j));
        }
        return new a67(obj, c, zmeVar.e(c), j2, -1);
    }

    public final g07 a() {
        g07 g07Var;
        if (this.i == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            g07[] g07VarArr = this.j;
            if (i2 >= g07VarArr.length) {
                break;
            }
            if (this.i.equals(g07VarArr[i2])) {
                g07VarArr[i2] = this.i.m;
            }
            i2++;
        }
        this.i.getClass();
        while (true) {
            g07[] g07VarArr2 = this.k;
            int length = g07VarArr2.length;
            g07Var = this.i;
            if (i >= length) {
                break;
            }
            if (g07Var.equals(g07VarArr2[i])) {
                g07VarArr2[i] = this.i.m;
            }
            i++;
        }
        g07Var.getClass();
        this.i.i();
        int i3 = this.n - 1;
        this.n = i3;
        if (i3 == 0) {
            this.l = null;
            g07 g07Var2 = this.i;
            this.o = g07Var2.b;
            this.p = g07Var2.g.a.d;
        }
        this.i = this.i.m;
        q();
        return this.i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        g07 g07Var = this.i;
        g07Var.getClass();
        this.o = g07Var.b;
        this.p = g07Var.g.a.d;
        while (g07Var != null) {
            g07Var.i();
            g07Var = g07Var.m;
        }
        this.i = null;
        this.l = null;
        Arrays.fill(this.j, (Object) null);
        Arrays.fill(this.k, (Object) null);
        this.n = 0;
        q();
    }

    public final g07 c() {
        g07 g07Var = this.i;
        while (g07Var != null) {
            for (g07 g07Var2 : this.k) {
                if (g07Var == g07Var2) {
                    return g07Var;
                }
            }
            g07Var = g07Var.m;
        }
        return g07Var;
    }

    public final g07 d() {
        g07 g07Var = this.i;
        while (g07Var != null) {
            for (g07 g07Var2 : this.j) {
                if (g07Var == g07Var2) {
                    return g07Var;
                }
            }
            g07Var = g07Var.m;
        }
        return g07Var;
    }

    public final defpackage.h07 e(defpackage.cne r22, defpackage.g07 r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i07.e(cne, g07, long):h07");
    }

    public final g07 f() {
        g07[] g07VarArr = this.j;
        if (g07VarArr.length == 0) {
            return null;
        }
        g07 g07Var = g07VarArr[0];
        for (g07 g07Var2 = this.i; g07Var2 != null; g07Var2 = g07Var2.m) {
            int length = g07VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                } else if (g07Var2 != g07VarArr[i]) {
                    i++;
                } else {
                    g07Var = g07Var2;
                    break;
                }
            }
        }
        return g07Var;
    }

    public final long g(cne cneVar, a67 a67Var) {
        Object obj = a67Var.a;
        zme zmeVar = this.a;
        cneVar.g(obj, zmeVar);
        if (a67Var.c()) {
            return zmeVar.a(a67Var.b, a67Var.c);
        }
        int i = a67Var.e;
        if (i != -1) {
            zmeVar.d(i);
            return 0L;
        }
        return zmeVar.d;
    }

    public final h07 h(cne cneVar, a67 a67Var, long j, long j2, long j3) {
        cneVar.g(a67Var.a, this.a);
        boolean c = a67Var.c();
        Object obj = a67Var.a;
        if (c) {
            return i(cneVar, obj, a67Var.b, a67Var.c, j, a67Var.d);
        }
        return j(cneVar, obj, j2, j3, j, a67Var.d);
    }

    public final h07 i(cne cneVar, Object obj, int i, int i2, long j, long j2) {
        a67 a67Var = new a67(obj, i, i2, j2, -1);
        zme zmeVar = this.a;
        long a = cneVar.g(obj, zmeVar).a(i, i2);
        if (i2 == zmeVar.e(i)) {
            fa faVar = fa.c;
        }
        zmeVar.g(i);
        long j3 = 0;
        if (a != -9223372036854775807L && 0 >= a) {
            j3 = Math.max(0L, a - 1);
        }
        return new h07(a67Var, j3, -9223372036854775807L, j, a, false, false, false, false);
    }

    public final h07 j(cne cneVar, Object obj, long j, long j2, long j3, long j4) {
        boolean z;
        long j5;
        zme zmeVar = this.a;
        cneVar.g(obj, zmeVar);
        int b = zmeVar.b(j);
        if (b != -1) {
            zmeVar.g(b);
            zmeVar.g(b);
        }
        a67 a67Var = new a67(obj, j4, b);
        if (!a67Var.c() && b == -1) {
            z = true;
        } else {
            z = false;
        }
        boolean o = o(cneVar, a67Var);
        boolean n = n(cneVar, a67Var, z);
        long g = g(cneVar, a67Var);
        if (g != -9223372036854775807L && j >= g) {
            j5 = Math.max(0L, g - 1);
        } else {
            j5 = j;
        }
        return new h07(a67Var, j5, j2, j3, g, false, z, o, n);
    }

    public final g07 k(int i) {
        return this.k[i];
    }

    public final h07 l(cne cneVar, h07 h07Var) {
        boolean z;
        a67 a67Var = h07Var.a;
        int i = a67Var.e;
        if (!a67Var.c() && i == -1) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = z;
        boolean o = o(cneVar, a67Var);
        boolean n = n(cneVar, a67Var, z2);
        long g = g(cneVar, a67Var);
        Object obj = a67Var.a;
        zme zmeVar = this.a;
        cneVar.g(obj, zmeVar);
        if (a67Var.c()) {
            zmeVar.g(a67Var.b);
        } else if (i != -1) {
            zmeVar.g(i);
        }
        return new h07(a67Var, h07Var.b, h07Var.c, h07Var.d, g, false, z2, o, n);
    }

    public final boolean n(cne cneVar, a67 a67Var, boolean z) {
        int b = cneVar.b(a67Var.a);
        zme zmeVar = this.a;
        int i = cneVar.f(b, zmeVar, false).c;
        bne bneVar = this.b;
        if (cneVar.m(i, bneVar, 0L).h || cneVar.d(b, zmeVar, bneVar, this.g, this.h) != -1 || !z) {
            return false;
        }
        return true;
    }

    public final boolean o(cne cneVar, a67 a67Var) {
        boolean z;
        if (!a67Var.c() && a67Var.e == -1) {
            z = true;
        } else {
            z = false;
        }
        Object obj = a67Var.a;
        if (z) {
            if (cneVar.m(cneVar.g(obj, this.a).c, this.b, 0L).n == cneVar.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        g07 g07Var = this.m;
        if (g07Var == null || g07Var.h()) {
            this.m = null;
            for (int i = 0; i < this.q.size(); i++) {
                g07 g07Var2 = (g07) this.q.get(i);
                if (!g07Var2.h()) {
                    this.m = g07Var2;
                    return;
                }
            }
        }
    }

    public final void q() {
        a67 a67Var;
        g07 g07Var;
        bv5 p = dv5.p();
        for (g07 g07Var2 = this.i; g07Var2 != null; g07Var2 = g07Var2.m) {
            p.c(g07Var2.g.a);
        }
        g07[] g07VarArr = this.j;
        if (g07VarArr.length != 0 && (g07Var = g07VarArr[0]) != null) {
            a67Var = g07Var.g.a;
        } else {
            a67Var = null;
        }
        this.d.f(new in6(this, p, a67Var, (byte) 14));
    }

    public final void r(long j) {
        boolean z;
        g07 g07Var = this.l;
        if (g07Var != null) {
            if (g07Var.m == null) {
                z = true;
            } else {
                z = false;
            }
            evh.q(z);
            if (g07Var.e) {
                g07Var.a.v(j - g07Var.p);
            }
        }
    }

    public final int s(g07 g07Var) {
        g07[] g07VarArr;
        g07[] g07VarArr2;
        g07Var.getClass();
        if (g07Var == this.l) {
            return 0;
        }
        this.l = g07Var;
        int i = 0;
        while (true) {
            g07Var = g07Var.m;
            if (g07Var == null) {
                break;
            }
            int i2 = 0;
            while (true) {
                g07VarArr = this.j;
                int length = g07VarArr.length;
                g07VarArr2 = this.k;
                if (i2 >= length) {
                    break;
                }
                if (g07Var == g07VarArr[i2]) {
                    g07 g07Var2 = this.i;
                    g07VarArr[i2] = g07Var2;
                    g07VarArr2[i2] = g07Var2;
                    i = 3;
                }
                i2++;
            }
            for (int i3 = 0; i3 < g07VarArr2.length; i3++) {
                if (g07Var == g07VarArr2[i3]) {
                    g07VarArr2[i3] = g07VarArr[i3];
                    i |= 2;
                }
            }
            g07Var.i();
            this.n--;
        }
        g07 g07Var3 = this.l;
        g07Var3.getClass();
        if (g07Var3.m != null) {
            g07Var3.b();
            g07Var3.m = null;
            g07Var3.c();
        }
        q();
        return i;
    }

    public final a67 u(yn8 yn8Var, cne cneVar, Object obj, long j, boolean z, boolean z2) {
        long v;
        int b;
        zme zmeVar = this.a;
        int i = cneVar.g(obj, zmeVar).c;
        Object obj2 = this.o;
        boolean z3 = false;
        if (obj2 != null && (b = cneVar.b(obj2)) != -1 && cneVar.f(b, zmeVar, false).c == i) {
            v = this.p;
        } else {
            g07 g07Var = this.i;
            while (true) {
                if (g07Var != null) {
                    if (g07Var.b.equals(obj)) {
                        v = g07Var.g.a.d;
                        break;
                    }
                    g07Var = g07Var.m;
                } else {
                    g07 g07Var2 = this.i;
                    while (true) {
                        if (g07Var2 != null) {
                            int b2 = cneVar.b(g07Var2.b);
                            if (b2 != -1 && cneVar.f(b2, zmeVar, false).c == i) {
                                v = g07Var2.g.a.d;
                                break;
                            }
                            g07Var2 = g07Var2.m;
                        } else {
                            v = v(obj);
                            if (v == -1) {
                                v = this.f;
                                this.f = 1 + v;
                                if (this.i == null) {
                                    this.o = obj;
                                    this.p = v;
                                }
                            }
                        }
                    }
                }
            }
        }
        bne bneVar = this.b;
        if (!z && !z2) {
            a67 a67Var = yn8Var.b;
            long j2 = v;
            a67 t = t(cneVar, obj, j, j2, bneVar, zmeVar);
            if (a67Var.c() && a67Var.equals(t)) {
                return a67Var;
            }
            cneVar.g(obj, zmeVar);
            return new a67(obj, j2, zmeVar.b(j));
        }
        Object obj3 = obj;
        long j3 = v;
        cneVar.g(obj3, zmeVar);
        cneVar.n(zmeVar.c, bneVar);
        int b3 = cneVar.b(obj);
        boolean z4 = false;
        while (b3 >= bneVar.m) {
            boolean z5 = true;
            cneVar.f(b3, zmeVar, true);
            if (fa.c.a <= 0) {
                z5 = z3;
            }
            z4 |= z5;
            bne bneVar2 = bneVar;
            if (zmeVar.c(zmeVar.d) != -1) {
                obj3 = zmeVar.b;
                obj3.getClass();
            }
            if (z4 && (!z5 || zmeVar.d != 0)) {
                bneVar = bneVar2;
                break;
            }
            b3--;
            z3 = false;
            bneVar = bneVar2;
        }
        a67 t2 = t(cneVar, obj3, j, j3, bneVar, zmeVar);
        Object obj4 = t2.a;
        int i2 = t2.b;
        if (i2 != -1 && !z) {
            cneVar.g(obj4, zmeVar);
            fa.c.a(i2).getClass();
            if (0 != j) {
                return new a67(obj4, t2.d, zmeVar.b(j));
            }
        }
        return t2;
    }

    public final long v(Object obj) {
        for (int i = 0; i < this.q.size(); i++) {
            g07 g07Var = (g07) this.q.get(i);
            if (g07Var.b.equals(obj)) {
                return g07Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int w(cne cneVar) {
        cne cneVar2;
        g07 g07Var;
        g07 g07Var2 = this.i;
        if (g07Var2 == null) {
            return 0;
        }
        int b = cneVar.b(g07Var2.b);
        while (true) {
            cneVar2 = cneVar;
            b = cneVar2.d(b, this.a, this.b, this.g, this.h);
            while (true) {
                g07Var = g07Var2.m;
                if (g07Var == null || g07Var2.g.g) {
                    break;
                }
                g07Var2 = g07Var;
            }
            if (b == -1 || g07Var == null || cneVar2.b(g07Var.b) != b) {
                break;
            }
            g07Var2 = g07Var;
            cneVar = cneVar2;
        }
        int s = s(g07Var2);
        g07Var2.g = l(cneVar2, g07Var2.g);
        return s;
    }

    public final int x(cne cneVar, long j, long[] jArr, long[] jArr2) {
        long j2;
        int i;
        h07 b;
        long j3;
        int i2;
        int i3;
        g07 g07Var = null;
        for (g07 g07Var2 = this.i; g07Var2 != null; g07Var2 = g07Var2.m) {
            h07 h07Var = g07Var2.g;
            a67 a67Var = h07Var.a;
            if (g07Var == null) {
                b = l(cneVar, h07Var);
                j2 = -9223372036854775807L;
                i = 0;
            } else {
                h07 e = e(cneVar, g07Var, j);
                if (e != null) {
                    long j4 = e.b;
                    long j5 = h07Var.c;
                    j2 = -9223372036854775807L;
                    long j6 = h07Var.b;
                    i = 0;
                    if (a67Var.equals(e.a)) {
                        if (j6 == j4) {
                            b = e;
                        } else if (j5 != -9223372036854775807L) {
                            long j7 = e.c;
                            if (j7 != -9223372036854775807L) {
                                if (Math.abs((j4 - j7) - (j6 - j5)) < 5000000) {
                                    b = e.b(j6, j5);
                                }
                            }
                        }
                    }
                }
                return s(g07Var);
            }
            long j8 = h07Var.d;
            long j9 = h07Var.e;
            h07 a = b.a(j8);
            g07Var2.g = a;
            long j10 = b.e;
            if (j9 != j10) {
                if (j10 == j2) {
                    j3 = Long.MAX_VALUE;
                } else {
                    j3 = j10 + g07Var2.p;
                }
                if (!a.f && m(this.j, jArr, g07Var2, j3)) {
                    i2 = 1;
                } else {
                    i2 = i;
                }
                boolean m = m(this.k, jArr2, g07Var2, j3);
                int s = s(g07Var2);
                if (s != 0) {
                    return s;
                }
                if (i2 != 0 && (j9 != j2 || a67Var.e != -1)) {
                    i3 = 1;
                } else {
                    i3 = i;
                }
                if (m) {
                    return i3 | 2;
                }
                return i3;
            }
            g07Var = g07Var2;
        }
        return 0;
    }
}
