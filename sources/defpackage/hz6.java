package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class hz6 {
    public final lc3 c;
    public final gpb d;
    public final lw3 e;
    public long f;
    public int g;
    public boolean h;
    public fz6 i;
    public final fz6[] j;
    public final fz6[] k;
    public fz6 l;
    public fz6 m;
    public int n;
    public Object o;
    public long p;
    public final g0c a = new g0c();
    public final i0c b = new i0c();
    public ArrayList q = new ArrayList();

    public hz6(lc3 lc3Var, gpb gpbVar, lw3 lw3Var, int i) {
        this.c = lc3Var;
        this.d = gpbVar;
        this.e = lw3Var;
        this.j = new fz6[i];
        this.k = new fz6[i];
    }

    public static boolean m(fz6[] fz6VarArr, long[] jArr, fz6 fz6Var, long j) {
        for (int i = 0; i < fz6VarArr.length; i++) {
            fz6 fz6Var2 = fz6VarArr[i];
            if (fz6Var2 != null) {
                fz6 fz6Var3 = fz6Var;
                while (true) {
                    fz6Var3 = fz6Var3.m;
                    if (fz6Var3 != null) {
                        if (fz6Var3 == fz6Var2) {
                            return true;
                        }
                    } else if (fz6Var2 == fz6Var) {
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

    public static b57 t(j0c j0cVar, Object obj, long j, long j2, i0c i0cVar, g0c g0cVar) {
        j0cVar.g(obj, g0cVar);
        j0cVar.n(g0cVar.c, i0cVar);
        j0cVar.b(obj);
        int i = ga.c.a;
        if (i != 0) {
            if (i == 1) {
                g0cVar.f(0);
            }
            g0cVar.g(0);
        }
        j0cVar.g(obj, g0cVar);
        int c = g0cVar.c(j);
        if (c == -1) {
            return new b57(obj, j2, g0cVar.b(j));
        }
        return new b57(obj, c, g0cVar.e(c), j2, -1);
    }

    public final fz6 a() {
        fz6 fz6Var;
        if (this.i == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            fz6[] fz6VarArr = this.j;
            if (i2 >= fz6VarArr.length) {
                break;
            }
            if (this.i.equals(fz6VarArr[i2])) {
                fz6VarArr[i2] = this.i.m;
            }
            i2++;
        }
        this.i.getClass();
        while (true) {
            fz6[] fz6VarArr2 = this.k;
            int length = fz6VarArr2.length;
            fz6Var = this.i;
            if (i >= length) {
                break;
            }
            if (fz6Var.equals(fz6VarArr2[i])) {
                fz6VarArr2[i] = this.i.m;
            }
            i++;
        }
        fz6Var.getClass();
        this.i.i();
        int i3 = this.n - 1;
        this.n = i3;
        if (i3 == 0) {
            this.l = null;
            fz6 fz6Var2 = this.i;
            this.o = fz6Var2.b;
            this.p = fz6Var2.g.a.d;
        }
        this.i = this.i.m;
        q();
        return this.i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        fz6 fz6Var = this.i;
        fz6Var.getClass();
        this.o = fz6Var.b;
        this.p = fz6Var.g.a.d;
        while (fz6Var != null) {
            fz6Var.i();
            fz6Var = fz6Var.m;
        }
        this.i = null;
        this.l = null;
        Arrays.fill(this.j, (Object) null);
        Arrays.fill(this.k, (Object) null);
        this.n = 0;
        q();
    }

    public final fz6 c() {
        fz6 fz6Var = this.i;
        while (fz6Var != null) {
            for (fz6 fz6Var2 : this.k) {
                if (fz6Var == fz6Var2) {
                    return fz6Var;
                }
            }
            fz6Var = fz6Var.m;
        }
        return fz6Var;
    }

    public final fz6 d() {
        fz6 fz6Var = this.i;
        while (fz6Var != null) {
            for (fz6 fz6Var2 : this.j) {
                if (fz6Var == fz6Var2) {
                    return fz6Var;
                }
            }
            fz6Var = fz6Var.m;
        }
        return fz6Var;
    }

    public final defpackage.gz6 e(defpackage.j0c r22, defpackage.fz6 r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hz6.e(j0c, fz6, long):gz6");
    }

    public final fz6 f() {
        fz6[] fz6VarArr = this.j;
        if (fz6VarArr.length == 0) {
            return null;
        }
        fz6 fz6Var = fz6VarArr[0];
        for (fz6 fz6Var2 = this.i; fz6Var2 != null; fz6Var2 = fz6Var2.m) {
            int length = fz6VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                } else if (fz6Var2 != fz6VarArr[i]) {
                    i++;
                } else {
                    fz6Var = fz6Var2;
                    break;
                }
            }
        }
        return fz6Var;
    }

    public final long g(j0c j0cVar, b57 b57Var) {
        Object obj = b57Var.a;
        g0c g0cVar = this.a;
        j0cVar.g(obj, g0cVar);
        if (b57Var.c()) {
            return g0cVar.a(b57Var.b, b57Var.c);
        }
        int i = b57Var.e;
        if (i != -1) {
            g0cVar.d(i);
            return 0L;
        }
        return g0cVar.d;
    }

    public final gz6 h(j0c j0cVar, b57 b57Var, long j, long j2, long j3) {
        j0cVar.g(b57Var.a, this.a);
        boolean c = b57Var.c();
        Object obj = b57Var.a;
        if (c) {
            return i(j0cVar, obj, b57Var.b, b57Var.c, j, b57Var.d);
        }
        return j(j0cVar, obj, j2, j3, j, b57Var.d);
    }

    public final gz6 i(j0c j0cVar, Object obj, int i, int i2, long j, long j2) {
        b57 b57Var = new b57(obj, i, i2, j2, -1);
        g0c g0cVar = this.a;
        long a = j0cVar.g(obj, g0cVar).a(i, i2);
        if (i2 == g0cVar.e(i)) {
            ga gaVar = ga.c;
        }
        g0cVar.g(i);
        long j3 = 0;
        if (a != -9223372036854775807L && 0 >= a) {
            j3 = Math.max(0L, a - 1);
        }
        return new gz6(b57Var, j3, -9223372036854775807L, j, a, false, false, false, false);
    }

    public final gz6 j(j0c j0cVar, Object obj, long j, long j2, long j3, long j4) {
        boolean z;
        long j5;
        g0c g0cVar = this.a;
        j0cVar.g(obj, g0cVar);
        int b = g0cVar.b(j);
        if (b != -1) {
            g0cVar.g(b);
            g0cVar.g(b);
        }
        b57 b57Var = new b57(obj, j4, b);
        if (!b57Var.c() && b == -1) {
            z = true;
        } else {
            z = false;
        }
        boolean o = o(j0cVar, b57Var);
        boolean n = n(j0cVar, b57Var, z);
        long g = g(j0cVar, b57Var);
        if (g != -9223372036854775807L && j >= g) {
            j5 = Math.max(0L, g - 1);
        } else {
            j5 = j;
        }
        return new gz6(b57Var, j5, j2, j3, g, false, z, o, n);
    }

    public final fz6 k(int i) {
        return this.k[i];
    }

    public final gz6 l(j0c j0cVar, gz6 gz6Var) {
        boolean z;
        b57 b57Var = gz6Var.a;
        int i = b57Var.e;
        if (!b57Var.c() && i == -1) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = z;
        boolean o = o(j0cVar, b57Var);
        boolean n = n(j0cVar, b57Var, z2);
        long g = g(j0cVar, b57Var);
        Object obj = b57Var.a;
        g0c g0cVar = this.a;
        j0cVar.g(obj, g0cVar);
        if (b57Var.c()) {
            g0cVar.g(b57Var.b);
        } else if (i != -1) {
            g0cVar.g(i);
        }
        return new gz6(b57Var, gz6Var.b, gz6Var.c, gz6Var.d, g, false, z2, o, n);
    }

    public final boolean n(j0c j0cVar, b57 b57Var, boolean z) {
        int b = j0cVar.b(b57Var.a);
        g0c g0cVar = this.a;
        int i = j0cVar.f(b, g0cVar, false).c;
        i0c i0cVar = this.b;
        if (j0cVar.m(i, i0cVar, 0L).h || j0cVar.d(b, g0cVar, i0cVar, this.g, this.h) != -1 || !z) {
            return false;
        }
        return true;
    }

    public final boolean o(j0c j0cVar, b57 b57Var) {
        boolean z;
        if (!b57Var.c() && b57Var.e == -1) {
            z = true;
        } else {
            z = false;
        }
        Object obj = b57Var.a;
        if (z) {
            if (j0cVar.m(j0cVar.g(obj, this.a).c, this.b, 0L).n == j0cVar.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        fz6 fz6Var = this.m;
        if (fz6Var == null || fz6Var.h()) {
            this.m = null;
            for (int i = 0; i < this.q.size(); i++) {
                fz6 fz6Var2 = (fz6) this.q.get(i);
                if (!fz6Var2.h()) {
                    this.m = fz6Var2;
                    return;
                }
            }
        }
    }

    public final void q() {
        b57 b57Var;
        fz6 fz6Var;
        yt5 p = bu5.p();
        for (fz6 fz6Var2 = this.i; fz6Var2 != null; fz6Var2 = fz6Var2.m) {
            p.c(fz6Var2.g.a);
        }
        fz6[] fz6VarArr = this.j;
        if (fz6VarArr.length != 0 && (fz6Var = fz6VarArr[0]) != null) {
            b57Var = fz6Var.g.a;
        } else {
            b57Var = null;
        }
        this.d.e(new vm6(this, p, b57Var, (byte) 10));
    }

    public final void r(long j) {
        boolean z;
        fz6 fz6Var = this.l;
        if (fz6Var != null) {
            if (fz6Var.m == null) {
                z = true;
            } else {
                z = false;
            }
            g5f.p(z);
            if (fz6Var.e) {
                fz6Var.a.u(j - fz6Var.p);
            }
        }
    }

    public final int s(fz6 fz6Var) {
        fz6[] fz6VarArr;
        fz6[] fz6VarArr2;
        fz6Var.getClass();
        if (fz6Var == this.l) {
            return 0;
        }
        this.l = fz6Var;
        int i = 0;
        while (true) {
            fz6Var = fz6Var.m;
            if (fz6Var == null) {
                break;
            }
            int i2 = 0;
            while (true) {
                fz6VarArr = this.j;
                int length = fz6VarArr.length;
                fz6VarArr2 = this.k;
                if (i2 >= length) {
                    break;
                }
                if (fz6Var == fz6VarArr[i2]) {
                    fz6 fz6Var2 = this.i;
                    fz6VarArr[i2] = fz6Var2;
                    fz6VarArr2[i2] = fz6Var2;
                    i = 3;
                }
                i2++;
            }
            for (int i3 = 0; i3 < fz6VarArr2.length; i3++) {
                if (fz6Var == fz6VarArr2[i3]) {
                    fz6VarArr2[i3] = fz6VarArr[i3];
                    i |= 2;
                }
            }
            fz6Var.i();
            this.n--;
        }
        fz6 fz6Var3 = this.l;
        fz6Var3.getClass();
        if (fz6Var3.m != null) {
            fz6Var3.b();
            fz6Var3.m = null;
            fz6Var3.c();
        }
        q();
        return i;
    }

    public final b57 u(en8 en8Var, j0c j0cVar, Object obj, long j, boolean z, boolean z2) {
        long v;
        int b;
        g0c g0cVar = this.a;
        int i = j0cVar.g(obj, g0cVar).c;
        Object obj2 = this.o;
        boolean z3 = false;
        if (obj2 != null && (b = j0cVar.b(obj2)) != -1 && j0cVar.f(b, g0cVar, false).c == i) {
            v = this.p;
        } else {
            fz6 fz6Var = this.i;
            while (true) {
                if (fz6Var != null) {
                    if (fz6Var.b.equals(obj)) {
                        v = fz6Var.g.a.d;
                        break;
                    }
                    fz6Var = fz6Var.m;
                } else {
                    fz6 fz6Var2 = this.i;
                    while (true) {
                        if (fz6Var2 != null) {
                            int b2 = j0cVar.b(fz6Var2.b);
                            if (b2 != -1 && j0cVar.f(b2, g0cVar, false).c == i) {
                                v = fz6Var2.g.a.d;
                                break;
                            }
                            fz6Var2 = fz6Var2.m;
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
        i0c i0cVar = this.b;
        if (!z && !z2) {
            b57 b57Var = en8Var.b;
            long j2 = v;
            b57 t = t(j0cVar, obj, j, j2, i0cVar, g0cVar);
            if (b57Var.c() && b57Var.equals(t)) {
                return b57Var;
            }
            j0cVar.g(obj, g0cVar);
            return new b57(obj, j2, g0cVar.b(j));
        }
        Object obj3 = obj;
        long j3 = v;
        j0cVar.g(obj3, g0cVar);
        j0cVar.n(g0cVar.c, i0cVar);
        int b3 = j0cVar.b(obj);
        boolean z4 = false;
        while (b3 >= i0cVar.m) {
            boolean z5 = true;
            j0cVar.f(b3, g0cVar, true);
            if (ga.c.a <= 0) {
                z5 = z3;
            }
            z4 |= z5;
            i0c i0cVar2 = i0cVar;
            if (g0cVar.c(g0cVar.d) != -1) {
                obj3 = g0cVar.b;
                obj3.getClass();
            }
            if (z4 && (!z5 || g0cVar.d != 0)) {
                i0cVar = i0cVar2;
                break;
            }
            b3--;
            z3 = false;
            i0cVar = i0cVar2;
        }
        b57 t2 = t(j0cVar, obj3, j, j3, i0cVar, g0cVar);
        Object obj4 = t2.a;
        int i2 = t2.b;
        if (i2 != -1 && !z) {
            j0cVar.g(obj4, g0cVar);
            ga.c.a(i2).getClass();
            if (0 != j) {
                return new b57(obj4, t2.d, g0cVar.b(j));
            }
        }
        return t2;
    }

    public final long v(Object obj) {
        for (int i = 0; i < this.q.size(); i++) {
            fz6 fz6Var = (fz6) this.q.get(i);
            if (fz6Var.b.equals(obj)) {
                return fz6Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int w(j0c j0cVar) {
        j0c j0cVar2;
        fz6 fz6Var;
        fz6 fz6Var2 = this.i;
        if (fz6Var2 == null) {
            return 0;
        }
        int b = j0cVar.b(fz6Var2.b);
        while (true) {
            j0cVar2 = j0cVar;
            b = j0cVar2.d(b, this.a, this.b, this.g, this.h);
            while (true) {
                fz6Var = fz6Var2.m;
                if (fz6Var == null || fz6Var2.g.g) {
                    break;
                }
                fz6Var2 = fz6Var;
            }
            if (b == -1 || fz6Var == null || j0cVar2.b(fz6Var.b) != b) {
                break;
            }
            fz6Var2 = fz6Var;
            j0cVar = j0cVar2;
        }
        int s = s(fz6Var2);
        fz6Var2.g = l(j0cVar2, fz6Var2.g);
        return s;
    }

    public final int x(j0c j0cVar, long j, long[] jArr, long[] jArr2) {
        long j2;
        int i;
        gz6 b;
        long j3;
        int i2;
        int i3;
        fz6 fz6Var = null;
        for (fz6 fz6Var2 = this.i; fz6Var2 != null; fz6Var2 = fz6Var2.m) {
            gz6 gz6Var = fz6Var2.g;
            b57 b57Var = gz6Var.a;
            if (fz6Var == null) {
                b = l(j0cVar, gz6Var);
                j2 = -9223372036854775807L;
                i = 0;
            } else {
                gz6 e = e(j0cVar, fz6Var, j);
                if (e != null) {
                    long j4 = e.b;
                    long j5 = gz6Var.c;
                    j2 = -9223372036854775807L;
                    long j6 = gz6Var.b;
                    i = 0;
                    if (b57Var.equals(e.a)) {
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
                return s(fz6Var);
            }
            long j8 = gz6Var.d;
            long j9 = gz6Var.e;
            gz6 a = b.a(j8);
            fz6Var2.g = a;
            long j10 = b.e;
            if (j9 != j10) {
                if (j10 == j2) {
                    j3 = Long.MAX_VALUE;
                } else {
                    j3 = j10 + fz6Var2.p;
                }
                if (!a.f && m(this.j, jArr, fz6Var2, j3)) {
                    i2 = 1;
                } else {
                    i2 = i;
                }
                boolean m = m(this.k, jArr2, fz6Var2, j3);
                int s = s(fz6Var2);
                if (s != 0) {
                    return s;
                }
                if (i2 != 0 && (j9 != j2 || b57Var.e != -1)) {
                    i3 = 1;
                } else {
                    i3 = i;
                }
                if (m) {
                    return i3 | 2;
                }
                return i3;
            }
            fz6Var = fz6Var2;
        }
        return 0;
    }
}
