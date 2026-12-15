package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class i07 {
    public final zc3 c;
    public final erb d;
    public final hx3 e;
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
    public final i2c a = new i2c();
    public final k2c b = new k2c();
    public ArrayList q = new ArrayList();

    public i07(zc3 zc3Var, erb erbVar, hx3 hx3Var, int i) {
        this.c = zc3Var;
        this.d = erbVar;
        this.e = hx3Var;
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

    public static c67 t(l2c l2cVar, Object obj, long j, long j2, k2c k2cVar, i2c i2cVar) {
        l2cVar.g(obj, i2cVar);
        l2cVar.n(i2cVar.c, k2cVar);
        l2cVar.b(obj);
        int i = ha.c.a;
        if (i != 0) {
            if (i == 1) {
                i2cVar.f(0);
            }
            i2cVar.g(0);
        }
        l2cVar.g(obj, i2cVar);
        int c = i2cVar.c(j);
        if (c == -1) {
            return new c67(obj, j2, i2cVar.b(j));
        }
        return new c67(obj, c, i2cVar.e(c), j2, -1);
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

    public final defpackage.h07 e(defpackage.l2c r22, defpackage.g07 r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i07.e(l2c, g07, long):h07");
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

    public final long g(l2c l2cVar, c67 c67Var) {
        Object obj = c67Var.a;
        i2c i2cVar = this.a;
        l2cVar.g(obj, i2cVar);
        if (c67Var.c()) {
            return i2cVar.a(c67Var.b, c67Var.c);
        }
        int i = c67Var.e;
        if (i != -1) {
            i2cVar.d(i);
            return 0L;
        }
        return i2cVar.d;
    }

    public final h07 h(l2c l2cVar, c67 c67Var, long j, long j2, long j3) {
        l2cVar.g(c67Var.a, this.a);
        boolean c = c67Var.c();
        Object obj = c67Var.a;
        if (c) {
            return i(l2cVar, obj, c67Var.b, c67Var.c, j, c67Var.d);
        }
        return j(l2cVar, obj, j2, j3, j, c67Var.d);
    }

    public final h07 i(l2c l2cVar, Object obj, int i, int i2, long j, long j2) {
        c67 c67Var = new c67(obj, i, i2, j2, -1);
        i2c i2cVar = this.a;
        long a = l2cVar.g(obj, i2cVar).a(i, i2);
        if (i2 == i2cVar.e(i)) {
            ha haVar = ha.c;
        }
        i2cVar.g(i);
        long j3 = 0;
        if (a != -9223372036854775807L && 0 >= a) {
            j3 = Math.max(0L, a - 1);
        }
        return new h07(c67Var, j3, -9223372036854775807L, j, a, false, false, false, false);
    }

    public final h07 j(l2c l2cVar, Object obj, long j, long j2, long j3, long j4) {
        boolean z;
        long j5;
        i2c i2cVar = this.a;
        l2cVar.g(obj, i2cVar);
        int b = i2cVar.b(j);
        if (b != -1) {
            i2cVar.g(b);
            i2cVar.g(b);
        }
        c67 c67Var = new c67(obj, j4, b);
        if (!c67Var.c() && b == -1) {
            z = true;
        } else {
            z = false;
        }
        boolean o = o(l2cVar, c67Var);
        boolean n = n(l2cVar, c67Var, z);
        long g = g(l2cVar, c67Var);
        if (g != -9223372036854775807L && j >= g) {
            j5 = Math.max(0L, g - 1);
        } else {
            j5 = j;
        }
        return new h07(c67Var, j5, j2, j3, g, false, z, o, n);
    }

    public final g07 k(int i) {
        return this.k[i];
    }

    public final h07 l(l2c l2cVar, h07 h07Var) {
        boolean z;
        c67 c67Var = h07Var.a;
        int i = c67Var.e;
        if (!c67Var.c() && i == -1) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = z;
        boolean o = o(l2cVar, c67Var);
        boolean n = n(l2cVar, c67Var, z2);
        long g = g(l2cVar, c67Var);
        Object obj = c67Var.a;
        i2c i2cVar = this.a;
        l2cVar.g(obj, i2cVar);
        if (c67Var.c()) {
            i2cVar.g(c67Var.b);
        } else if (i != -1) {
            i2cVar.g(i);
        }
        return new h07(c67Var, h07Var.b, h07Var.c, h07Var.d, g, false, z2, o, n);
    }

    public final boolean n(l2c l2cVar, c67 c67Var, boolean z) {
        int b = l2cVar.b(c67Var.a);
        i2c i2cVar = this.a;
        int i = l2cVar.f(b, i2cVar, false).c;
        k2c k2cVar = this.b;
        if (l2cVar.m(i, k2cVar, 0L).h || l2cVar.d(b, i2cVar, k2cVar, this.g, this.h) != -1 || !z) {
            return false;
        }
        return true;
    }

    public final boolean o(l2c l2cVar, c67 c67Var) {
        boolean z;
        if (!c67Var.c() && c67Var.e == -1) {
            z = true;
        } else {
            z = false;
        }
        Object obj = c67Var.a;
        if (z) {
            if (l2cVar.m(l2cVar.g(obj, this.a).c, this.b, 0L).n == l2cVar.b(obj)) {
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
        c67 c67Var;
        g07 g07Var;
        yu5 p = bv5.p();
        for (g07 g07Var2 = this.i; g07Var2 != null; g07Var2 = g07Var2.m) {
            p.c(g07Var2.g.a);
        }
        g07[] g07VarArr = this.j;
        if (g07VarArr.length != 0 && (g07Var = g07VarArr[0]) != null) {
            c67Var = g07Var.g.a;
        } else {
            c67Var = null;
        }
        this.d.e(new wn6(this, p, c67Var, (byte) 10));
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
            o7f.p(z);
            if (g07Var.e) {
                g07Var.a.w(j - g07Var.p);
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

    public final c67 u(ko8 ko8Var, l2c l2cVar, Object obj, long j, boolean z, boolean z2) {
        long v;
        int b;
        i2c i2cVar = this.a;
        int i = l2cVar.g(obj, i2cVar).c;
        Object obj2 = this.o;
        boolean z3 = false;
        if (obj2 != null && (b = l2cVar.b(obj2)) != -1 && l2cVar.f(b, i2cVar, false).c == i) {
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
                            int b2 = l2cVar.b(g07Var2.b);
                            if (b2 != -1 && l2cVar.f(b2, i2cVar, false).c == i) {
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
        k2c k2cVar = this.b;
        if (!z && !z2) {
            c67 c67Var = ko8Var.b;
            long j2 = v;
            c67 t = t(l2cVar, obj, j, j2, k2cVar, i2cVar);
            if (c67Var.c() && c67Var.equals(t)) {
                return c67Var;
            }
            l2cVar.g(obj, i2cVar);
            return new c67(obj, j2, i2cVar.b(j));
        }
        Object obj3 = obj;
        long j3 = v;
        l2cVar.g(obj3, i2cVar);
        l2cVar.n(i2cVar.c, k2cVar);
        int b3 = l2cVar.b(obj);
        boolean z4 = false;
        while (b3 >= k2cVar.m) {
            boolean z5 = true;
            l2cVar.f(b3, i2cVar, true);
            if (ha.c.a <= 0) {
                z5 = z3;
            }
            z4 |= z5;
            k2c k2cVar2 = k2cVar;
            if (i2cVar.c(i2cVar.d) != -1) {
                obj3 = i2cVar.b;
                obj3.getClass();
            }
            if (z4 && (!z5 || i2cVar.d != 0)) {
                k2cVar = k2cVar2;
                break;
            }
            b3--;
            z3 = false;
            k2cVar = k2cVar2;
        }
        c67 t2 = t(l2cVar, obj3, j, j3, k2cVar, i2cVar);
        Object obj4 = t2.a;
        int i2 = t2.b;
        if (i2 != -1 && !z) {
            l2cVar.g(obj4, i2cVar);
            ha.c.a(i2).getClass();
            if (0 != j) {
                return new c67(obj4, t2.d, i2cVar.b(j));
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

    public final int w(l2c l2cVar) {
        l2c l2cVar2;
        g07 g07Var;
        g07 g07Var2 = this.i;
        if (g07Var2 == null) {
            return 0;
        }
        int b = l2cVar.b(g07Var2.b);
        while (true) {
            l2cVar2 = l2cVar;
            b = l2cVar2.d(b, this.a, this.b, this.g, this.h);
            while (true) {
                g07Var = g07Var2.m;
                if (g07Var == null || g07Var2.g.g) {
                    break;
                }
                g07Var2 = g07Var;
            }
            if (b == -1 || g07Var == null || l2cVar2.b(g07Var.b) != b) {
                break;
            }
            g07Var2 = g07Var;
            l2cVar = l2cVar2;
        }
        int s = s(g07Var2);
        g07Var2.g = l(l2cVar2, g07Var2.g);
        return s;
    }

    public final int x(l2c l2cVar, long j, long[] jArr, long[] jArr2) {
        long j2;
        int i;
        h07 b;
        long j3;
        int i2;
        int i3;
        g07 g07Var = null;
        for (g07 g07Var2 = this.i; g07Var2 != null; g07Var2 = g07Var2.m) {
            h07 h07Var = g07Var2.g;
            c67 c67Var = h07Var.a;
            if (g07Var == null) {
                b = l(l2cVar, h07Var);
                j2 = -9223372036854775807L;
                i = 0;
            } else {
                h07 e = e(l2cVar, g07Var, j);
                if (e != null) {
                    long j4 = e.b;
                    long j5 = h07Var.c;
                    j2 = -9223372036854775807L;
                    long j6 = h07Var.b;
                    i = 0;
                    if (c67Var.equals(e.a)) {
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
                if (i2 != 0 && (j9 != j2 || c67Var.e != -1)) {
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
