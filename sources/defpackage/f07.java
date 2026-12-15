package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class f07 {
    public final zc3 c;
    public final yqb d;
    public final gx3 e;
    public long f;
    public int g;
    public boolean h;
    public d07 i;
    public final d07[] j;
    public final d07[] k;
    public d07 l;
    public d07 m;
    public int n;
    public Object o;
    public long p;
    public final e2c a = new e2c();
    public final g2c b = new g2c();
    public ArrayList q = new ArrayList();

    public f07(zc3 zc3Var, yqb yqbVar, gx3 gx3Var, int i) {
        this.c = zc3Var;
        this.d = yqbVar;
        this.e = gx3Var;
        this.j = new d07[i];
        this.k = new d07[i];
    }

    public static boolean m(d07[] d07VarArr, long[] jArr, d07 d07Var, long j) {
        for (int i = 0; i < d07VarArr.length; i++) {
            d07 d07Var2 = d07VarArr[i];
            if (d07Var2 != null) {
                d07 d07Var3 = d07Var;
                while (true) {
                    d07Var3 = d07Var3.m;
                    if (d07Var3 != null) {
                        if (d07Var3 == d07Var2) {
                            return true;
                        }
                    } else if (d07Var2 == d07Var) {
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

    public static z57 t(h2c h2cVar, Object obj, long j, long j2, g2c g2cVar, e2c e2cVar) {
        h2cVar.g(obj, e2cVar);
        h2cVar.n(e2cVar.c, g2cVar);
        h2cVar.b(obj);
        int i = ha.c.a;
        if (i != 0) {
            if (i == 1) {
                e2cVar.f(0);
            }
            e2cVar.g(0);
        }
        h2cVar.g(obj, e2cVar);
        int c = e2cVar.c(j);
        if (c == -1) {
            return new z57(obj, j2, e2cVar.b(j));
        }
        return new z57(obj, c, e2cVar.e(c), j2, -1);
    }

    public final d07 a() {
        d07 d07Var;
        if (this.i == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            d07[] d07VarArr = this.j;
            if (i2 >= d07VarArr.length) {
                break;
            }
            if (this.i.equals(d07VarArr[i2])) {
                d07VarArr[i2] = this.i.m;
            }
            i2++;
        }
        this.i.getClass();
        while (true) {
            d07[] d07VarArr2 = this.k;
            int length = d07VarArr2.length;
            d07Var = this.i;
            if (i >= length) {
                break;
            }
            if (d07Var.equals(d07VarArr2[i])) {
                d07VarArr2[i] = this.i.m;
            }
            i++;
        }
        d07Var.getClass();
        this.i.i();
        int i3 = this.n - 1;
        this.n = i3;
        if (i3 == 0) {
            this.l = null;
            d07 d07Var2 = this.i;
            this.o = d07Var2.b;
            this.p = d07Var2.g.a.d;
        }
        this.i = this.i.m;
        q();
        return this.i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        d07 d07Var = this.i;
        d07Var.getClass();
        this.o = d07Var.b;
        this.p = d07Var.g.a.d;
        while (d07Var != null) {
            d07Var.i();
            d07Var = d07Var.m;
        }
        this.i = null;
        this.l = null;
        Arrays.fill(this.j, (Object) null);
        Arrays.fill(this.k, (Object) null);
        this.n = 0;
        q();
    }

    public final d07 c() {
        d07 d07Var = this.i;
        while (d07Var != null) {
            for (d07 d07Var2 : this.k) {
                if (d07Var == d07Var2) {
                    return d07Var;
                }
            }
            d07Var = d07Var.m;
        }
        return d07Var;
    }

    public final d07 d() {
        d07 d07Var = this.i;
        while (d07Var != null) {
            for (d07 d07Var2 : this.j) {
                if (d07Var == d07Var2) {
                    return d07Var;
                }
            }
            d07Var = d07Var.m;
        }
        return d07Var;
    }

    public final defpackage.e07 e(defpackage.h2c r22, defpackage.d07 r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f07.e(h2c, d07, long):e07");
    }

    public final d07 f() {
        d07[] d07VarArr = this.j;
        if (d07VarArr.length == 0) {
            return null;
        }
        d07 d07Var = d07VarArr[0];
        for (d07 d07Var2 = this.i; d07Var2 != null; d07Var2 = d07Var2.m) {
            int length = d07VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                } else if (d07Var2 != d07VarArr[i]) {
                    i++;
                } else {
                    d07Var = d07Var2;
                    break;
                }
            }
        }
        return d07Var;
    }

    public final long g(h2c h2cVar, z57 z57Var) {
        Object obj = z57Var.a;
        e2c e2cVar = this.a;
        h2cVar.g(obj, e2cVar);
        if (z57Var.c()) {
            return e2cVar.a(z57Var.b, z57Var.c);
        }
        int i = z57Var.e;
        if (i != -1) {
            e2cVar.d(i);
            return 0L;
        }
        return e2cVar.d;
    }

    public final e07 h(h2c h2cVar, z57 z57Var, long j, long j2, long j3) {
        h2cVar.g(z57Var.a, this.a);
        boolean c = z57Var.c();
        Object obj = z57Var.a;
        if (c) {
            return i(h2cVar, obj, z57Var.b, z57Var.c, j, z57Var.d);
        }
        return j(h2cVar, obj, j2, j3, j, z57Var.d);
    }

    public final e07 i(h2c h2cVar, Object obj, int i, int i2, long j, long j2) {
        z57 z57Var = new z57(obj, i, i2, j2, -1);
        e2c e2cVar = this.a;
        long a = h2cVar.g(obj, e2cVar).a(i, i2);
        if (i2 == e2cVar.e(i)) {
            ha haVar = ha.c;
        }
        e2cVar.g(i);
        long j3 = 0;
        if (a != -9223372036854775807L && 0 >= a) {
            j3 = Math.max(0L, a - 1);
        }
        return new e07(z57Var, j3, -9223372036854775807L, j, a, false, false, false, false);
    }

    public final e07 j(h2c h2cVar, Object obj, long j, long j2, long j3, long j4) {
        boolean z;
        long j5;
        e2c e2cVar = this.a;
        h2cVar.g(obj, e2cVar);
        int b = e2cVar.b(j);
        if (b != -1) {
            e2cVar.g(b);
            e2cVar.g(b);
        }
        z57 z57Var = new z57(obj, j4, b);
        if (!z57Var.c() && b == -1) {
            z = true;
        } else {
            z = false;
        }
        boolean o = o(h2cVar, z57Var);
        boolean n = n(h2cVar, z57Var, z);
        long g = g(h2cVar, z57Var);
        if (g != -9223372036854775807L && j >= g) {
            j5 = Math.max(0L, g - 1);
        } else {
            j5 = j;
        }
        return new e07(z57Var, j5, j2, j3, g, false, z, o, n);
    }

    public final d07 k(int i) {
        return this.k[i];
    }

    public final e07 l(h2c h2cVar, e07 e07Var) {
        boolean z;
        z57 z57Var = e07Var.a;
        int i = z57Var.e;
        if (!z57Var.c() && i == -1) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = z;
        boolean o = o(h2cVar, z57Var);
        boolean n = n(h2cVar, z57Var, z2);
        long g = g(h2cVar, z57Var);
        Object obj = z57Var.a;
        e2c e2cVar = this.a;
        h2cVar.g(obj, e2cVar);
        if (z57Var.c()) {
            e2cVar.g(z57Var.b);
        } else if (i != -1) {
            e2cVar.g(i);
        }
        return new e07(z57Var, e07Var.b, e07Var.c, e07Var.d, g, false, z2, o, n);
    }

    public final boolean n(h2c h2cVar, z57 z57Var, boolean z) {
        int b = h2cVar.b(z57Var.a);
        e2c e2cVar = this.a;
        int i = h2cVar.f(b, e2cVar, false).c;
        g2c g2cVar = this.b;
        if (h2cVar.m(i, g2cVar, 0L).h || h2cVar.d(b, e2cVar, g2cVar, this.g, this.h) != -1 || !z) {
            return false;
        }
        return true;
    }

    public final boolean o(h2c h2cVar, z57 z57Var) {
        boolean z;
        if (!z57Var.c() && z57Var.e == -1) {
            z = true;
        } else {
            z = false;
        }
        Object obj = z57Var.a;
        if (z) {
            if (h2cVar.m(h2cVar.g(obj, this.a).c, this.b, 0L).n == h2cVar.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        d07 d07Var = this.m;
        if (d07Var == null || d07Var.h()) {
            this.m = null;
            for (int i = 0; i < this.q.size(); i++) {
                d07 d07Var2 = (d07) this.q.get(i);
                if (!d07Var2.h()) {
                    this.m = d07Var2;
                    return;
                }
            }
        }
    }

    public final void q() {
        z57 z57Var;
        d07 d07Var;
        vu5 p = yu5.p();
        for (d07 d07Var2 = this.i; d07Var2 != null; d07Var2 = d07Var2.m) {
            p.c(d07Var2.g.a);
        }
        d07[] d07VarArr = this.j;
        if (d07VarArr.length != 0 && (d07Var = d07VarArr[0]) != null) {
            z57Var = d07Var.g.a;
        } else {
            z57Var = null;
        }
        this.d.e(new tn6(this, p, z57Var, (byte) 10));
    }

    public final void r(long j) {
        boolean z;
        d07 d07Var = this.l;
        if (d07Var != null) {
            if (d07Var.m == null) {
                z = true;
            } else {
                z = false;
            }
            k7f.p(z);
            if (d07Var.e) {
                d07Var.a.w(j - d07Var.p);
            }
        }
    }

    public final int s(d07 d07Var) {
        d07[] d07VarArr;
        d07[] d07VarArr2;
        d07Var.getClass();
        if (d07Var == this.l) {
            return 0;
        }
        this.l = d07Var;
        int i = 0;
        while (true) {
            d07Var = d07Var.m;
            if (d07Var == null) {
                break;
            }
            int i2 = 0;
            while (true) {
                d07VarArr = this.j;
                int length = d07VarArr.length;
                d07VarArr2 = this.k;
                if (i2 >= length) {
                    break;
                }
                if (d07Var == d07VarArr[i2]) {
                    d07 d07Var2 = this.i;
                    d07VarArr[i2] = d07Var2;
                    d07VarArr2[i2] = d07Var2;
                    i = 3;
                }
                i2++;
            }
            for (int i3 = 0; i3 < d07VarArr2.length; i3++) {
                if (d07Var == d07VarArr2[i3]) {
                    d07VarArr2[i3] = d07VarArr[i3];
                    i |= 2;
                }
            }
            d07Var.i();
            this.n--;
        }
        d07 d07Var3 = this.l;
        d07Var3.getClass();
        if (d07Var3.m != null) {
            d07Var3.b();
            d07Var3.m = null;
            d07Var3.c();
        }
        q();
        return i;
    }

    public final z57 u(ho8 ho8Var, h2c h2cVar, Object obj, long j, boolean z, boolean z2) {
        long v;
        int b;
        e2c e2cVar = this.a;
        int i = h2cVar.g(obj, e2cVar).c;
        Object obj2 = this.o;
        boolean z3 = false;
        if (obj2 != null && (b = h2cVar.b(obj2)) != -1 && h2cVar.f(b, e2cVar, false).c == i) {
            v = this.p;
        } else {
            d07 d07Var = this.i;
            while (true) {
                if (d07Var != null) {
                    if (d07Var.b.equals(obj)) {
                        v = d07Var.g.a.d;
                        break;
                    }
                    d07Var = d07Var.m;
                } else {
                    d07 d07Var2 = this.i;
                    while (true) {
                        if (d07Var2 != null) {
                            int b2 = h2cVar.b(d07Var2.b);
                            if (b2 != -1 && h2cVar.f(b2, e2cVar, false).c == i) {
                                v = d07Var2.g.a.d;
                                break;
                            }
                            d07Var2 = d07Var2.m;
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
        g2c g2cVar = this.b;
        if (!z && !z2) {
            z57 z57Var = ho8Var.b;
            long j2 = v;
            z57 t = t(h2cVar, obj, j, j2, g2cVar, e2cVar);
            if (z57Var.c() && z57Var.equals(t)) {
                return z57Var;
            }
            h2cVar.g(obj, e2cVar);
            return new z57(obj, j2, e2cVar.b(j));
        }
        Object obj3 = obj;
        long j3 = v;
        h2cVar.g(obj3, e2cVar);
        h2cVar.n(e2cVar.c, g2cVar);
        int b3 = h2cVar.b(obj);
        boolean z4 = false;
        while (b3 >= g2cVar.m) {
            boolean z5 = true;
            h2cVar.f(b3, e2cVar, true);
            if (ha.c.a <= 0) {
                z5 = z3;
            }
            z4 |= z5;
            g2c g2cVar2 = g2cVar;
            if (e2cVar.c(e2cVar.d) != -1) {
                obj3 = e2cVar.b;
                obj3.getClass();
            }
            if (z4 && (!z5 || e2cVar.d != 0)) {
                g2cVar = g2cVar2;
                break;
            }
            b3--;
            z3 = false;
            g2cVar = g2cVar2;
        }
        z57 t2 = t(h2cVar, obj3, j, j3, g2cVar, e2cVar);
        Object obj4 = t2.a;
        int i2 = t2.b;
        if (i2 != -1 && !z) {
            h2cVar.g(obj4, e2cVar);
            ha.c.a(i2).getClass();
            if (0 != j) {
                return new z57(obj4, t2.d, e2cVar.b(j));
            }
        }
        return t2;
    }

    public final long v(Object obj) {
        for (int i = 0; i < this.q.size(); i++) {
            d07 d07Var = (d07) this.q.get(i);
            if (d07Var.b.equals(obj)) {
                return d07Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int w(h2c h2cVar) {
        h2c h2cVar2;
        d07 d07Var;
        d07 d07Var2 = this.i;
        if (d07Var2 == null) {
            return 0;
        }
        int b = h2cVar.b(d07Var2.b);
        while (true) {
            h2cVar2 = h2cVar;
            b = h2cVar2.d(b, this.a, this.b, this.g, this.h);
            while (true) {
                d07Var = d07Var2.m;
                if (d07Var == null || d07Var2.g.g) {
                    break;
                }
                d07Var2 = d07Var;
            }
            if (b == -1 || d07Var == null || h2cVar2.b(d07Var.b) != b) {
                break;
            }
            d07Var2 = d07Var;
            h2cVar = h2cVar2;
        }
        int s = s(d07Var2);
        d07Var2.g = l(h2cVar2, d07Var2.g);
        return s;
    }

    public final int x(h2c h2cVar, long j, long[] jArr, long[] jArr2) {
        long j2;
        int i;
        e07 b;
        long j3;
        int i2;
        int i3;
        d07 d07Var = null;
        for (d07 d07Var2 = this.i; d07Var2 != null; d07Var2 = d07Var2.m) {
            e07 e07Var = d07Var2.g;
            z57 z57Var = e07Var.a;
            if (d07Var == null) {
                b = l(h2cVar, e07Var);
                j2 = -9223372036854775807L;
                i = 0;
            } else {
                e07 e = e(h2cVar, d07Var, j);
                if (e != null) {
                    long j4 = e.b;
                    long j5 = e07Var.c;
                    j2 = -9223372036854775807L;
                    long j6 = e07Var.b;
                    i = 0;
                    if (z57Var.equals(e.a)) {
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
                return s(d07Var);
            }
            long j8 = e07Var.d;
            long j9 = e07Var.e;
            e07 a = b.a(j8);
            d07Var2.g = a;
            long j10 = b.e;
            if (j9 != j10) {
                if (j10 == j2) {
                    j3 = Long.MAX_VALUE;
                } else {
                    j3 = j10 + d07Var2.p;
                }
                if (!a.f && m(this.j, jArr, d07Var2, j3)) {
                    i2 = 1;
                } else {
                    i2 = i;
                }
                boolean m = m(this.k, jArr2, d07Var2, j3);
                int s = s(d07Var2);
                if (s != 0) {
                    return s;
                }
                if (i2 != 0 && (j9 != j2 || z57Var.e != -1)) {
                    i3 = 1;
                } else {
                    i3 = i;
                }
                if (m) {
                    return i3 | 2;
                }
                return i3;
            }
            d07Var = d07Var2;
        }
        return 0;
    }
}
