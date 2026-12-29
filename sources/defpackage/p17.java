package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class p17 {
    public final jc3 c;
    public final krb d;
    public final uu3 e;
    public long f;
    public int g;
    public boolean h;
    public n17 i;
    public final n17[] j;
    public final n17[] k;
    public n17 l;
    public n17 m;
    public int n;
    public Object o;
    public long p;
    public final aqe a = new aqe();
    public final cqe b = new cqe();
    public ArrayList q = new ArrayList();

    public p17(jc3 jc3Var, krb krbVar, uu3 uu3Var, int i) {
        this.c = jc3Var;
        this.d = krbVar;
        this.e = uu3Var;
        this.j = new n17[i];
        this.k = new n17[i];
    }

    public static boolean m(n17[] n17VarArr, long[] jArr, n17 n17Var, long j) {
        for (int i = 0; i < n17VarArr.length; i++) {
            n17 n17Var2 = n17VarArr[i];
            if (n17Var2 != null) {
                n17 n17Var3 = n17Var;
                while (true) {
                    n17Var3 = n17Var3.m;
                    if (n17Var3 != null) {
                        if (n17Var3 == n17Var2) {
                            return true;
                        }
                    } else if (n17Var2 == n17Var) {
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

    public static h77 t(dqe dqeVar, Object obj, long j, long j2, cqe cqeVar, aqe aqeVar) {
        dqeVar.g(obj, aqeVar);
        dqeVar.n(aqeVar.c, cqeVar);
        dqeVar.b(obj);
        int i = fa.c.a;
        if (i != 0) {
            if (i == 1) {
                aqeVar.f(0);
            }
            aqeVar.g(0);
        }
        dqeVar.g(obj, aqeVar);
        int c = aqeVar.c(j);
        if (c == -1) {
            return new h77(obj, j2, aqeVar.b(j));
        }
        return new h77(obj, c, aqeVar.e(c), j2, -1);
    }

    public final n17 a() {
        n17 n17Var;
        if (this.i == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            n17[] n17VarArr = this.j;
            if (i2 >= n17VarArr.length) {
                break;
            }
            if (this.i.equals(n17VarArr[i2])) {
                n17VarArr[i2] = this.i.m;
            }
            i2++;
        }
        this.i.getClass();
        while (true) {
            n17[] n17VarArr2 = this.k;
            int length = n17VarArr2.length;
            n17Var = this.i;
            if (i >= length) {
                break;
            }
            if (n17Var.equals(n17VarArr2[i])) {
                n17VarArr2[i] = this.i.m;
            }
            i++;
        }
        n17Var.getClass();
        this.i.i();
        int i3 = this.n - 1;
        this.n = i3;
        if (i3 == 0) {
            this.l = null;
            n17 n17Var2 = this.i;
            this.o = n17Var2.b;
            this.p = n17Var2.g.a.d;
        }
        this.i = this.i.m;
        q();
        return this.i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        n17 n17Var = this.i;
        n17Var.getClass();
        this.o = n17Var.b;
        this.p = n17Var.g.a.d;
        while (n17Var != null) {
            n17Var.i();
            n17Var = n17Var.m;
        }
        this.i = null;
        this.l = null;
        Arrays.fill(this.j, (Object) null);
        Arrays.fill(this.k, (Object) null);
        this.n = 0;
        q();
    }

    public final n17 c() {
        n17 n17Var = this.i;
        while (n17Var != null) {
            for (n17 n17Var2 : this.k) {
                if (n17Var == n17Var2) {
                    return n17Var;
                }
            }
            n17Var = n17Var.m;
        }
        return n17Var;
    }

    public final n17 d() {
        n17 n17Var = this.i;
        while (n17Var != null) {
            for (n17 n17Var2 : this.j) {
                if (n17Var == n17Var2) {
                    return n17Var;
                }
            }
            n17Var = n17Var.m;
        }
        return n17Var;
    }

    public final defpackage.o17 e(defpackage.dqe r22, defpackage.n17 r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p17.e(dqe, n17, long):o17");
    }

    public final n17 f() {
        n17[] n17VarArr = this.j;
        if (n17VarArr.length == 0) {
            return null;
        }
        n17 n17Var = n17VarArr[0];
        for (n17 n17Var2 = this.i; n17Var2 != null; n17Var2 = n17Var2.m) {
            int length = n17VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                } else if (n17Var2 != n17VarArr[i]) {
                    i++;
                } else {
                    n17Var = n17Var2;
                    break;
                }
            }
        }
        return n17Var;
    }

    public final long g(dqe dqeVar, h77 h77Var) {
        Object obj = h77Var.a;
        aqe aqeVar = this.a;
        dqeVar.g(obj, aqeVar);
        if (h77Var.c()) {
            return aqeVar.a(h77Var.b, h77Var.c);
        }
        int i = h77Var.e;
        if (i != -1) {
            aqeVar.d(i);
            return 0L;
        }
        return aqeVar.d;
    }

    public final o17 h(dqe dqeVar, h77 h77Var, long j, long j2, long j3) {
        dqeVar.g(h77Var.a, this.a);
        boolean c = h77Var.c();
        Object obj = h77Var.a;
        if (c) {
            return i(dqeVar, obj, h77Var.b, h77Var.c, j, h77Var.d);
        }
        return j(dqeVar, obj, j2, j3, j, h77Var.d);
    }

    public final o17 i(dqe dqeVar, Object obj, int i, int i2, long j, long j2) {
        h77 h77Var = new h77(obj, i, i2, j2, -1);
        aqe aqeVar = this.a;
        long a = dqeVar.g(obj, aqeVar).a(i, i2);
        if (i2 == aqeVar.e(i)) {
            fa faVar = fa.c;
        }
        aqeVar.g(i);
        long j3 = 0;
        if (a != -9223372036854775807L && 0 >= a) {
            j3 = Math.max(0L, a - 1);
        }
        return new o17(h77Var, j3, -9223372036854775807L, j, a, false, false, false, false);
    }

    public final o17 j(dqe dqeVar, Object obj, long j, long j2, long j3, long j4) {
        boolean z;
        long j5;
        aqe aqeVar = this.a;
        dqeVar.g(obj, aqeVar);
        int b = aqeVar.b(j);
        if (b != -1) {
            aqeVar.g(b);
            aqeVar.g(b);
        }
        h77 h77Var = new h77(obj, j4, b);
        if (!h77Var.c() && b == -1) {
            z = true;
        } else {
            z = false;
        }
        boolean o = o(dqeVar, h77Var);
        boolean n = n(dqeVar, h77Var, z);
        long g = g(dqeVar, h77Var);
        if (g != -9223372036854775807L && j >= g) {
            j5 = Math.max(0L, g - 1);
        } else {
            j5 = j;
        }
        return new o17(h77Var, j5, j2, j3, g, false, z, o, n);
    }

    public final n17 k(int i) {
        return this.k[i];
    }

    public final o17 l(dqe dqeVar, o17 o17Var) {
        boolean z;
        h77 h77Var = o17Var.a;
        int i = h77Var.e;
        if (!h77Var.c() && i == -1) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = z;
        boolean o = o(dqeVar, h77Var);
        boolean n = n(dqeVar, h77Var, z2);
        long g = g(dqeVar, h77Var);
        Object obj = h77Var.a;
        aqe aqeVar = this.a;
        dqeVar.g(obj, aqeVar);
        if (h77Var.c()) {
            aqeVar.g(h77Var.b);
        } else if (i != -1) {
            aqeVar.g(i);
        }
        return new o17(h77Var, o17Var.b, o17Var.c, o17Var.d, g, false, z2, o, n);
    }

    public final boolean n(dqe dqeVar, h77 h77Var, boolean z) {
        int b = dqeVar.b(h77Var.a);
        aqe aqeVar = this.a;
        int i = dqeVar.f(b, aqeVar, false).c;
        cqe cqeVar = this.b;
        if (dqeVar.m(i, cqeVar, 0L).h || dqeVar.d(b, aqeVar, cqeVar, this.g, this.h) != -1 || !z) {
            return false;
        }
        return true;
    }

    public final boolean o(dqe dqeVar, h77 h77Var) {
        boolean z;
        if (!h77Var.c() && h77Var.e == -1) {
            z = true;
        } else {
            z = false;
        }
        Object obj = h77Var.a;
        if (z) {
            if (dqeVar.m(dqeVar.g(obj, this.a).c, this.b, 0L).n == dqeVar.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        n17 n17Var = this.m;
        if (n17Var == null || n17Var.h()) {
            this.m = null;
            for (int i = 0; i < this.q.size(); i++) {
                n17 n17Var2 = (n17) this.q.get(i);
                if (!n17Var2.h()) {
                    this.m = n17Var2;
                    return;
                }
            }
        }
    }

    public final void q() {
        h77 h77Var;
        n17 n17Var;
        dv5 p = fv5.p();
        for (n17 n17Var2 = this.i; n17Var2 != null; n17Var2 = n17Var2.m) {
            p.c(n17Var2.g.a);
        }
        n17[] n17VarArr = this.j;
        if (n17VarArr.length != 0 && (n17Var = n17VarArr[0]) != null) {
            h77Var = n17Var.g.a;
        } else {
            h77Var = null;
        }
        this.d.f(new un6(this, p, h77Var, (byte) 15));
    }

    public final void r(long j) {
        boolean z;
        n17 n17Var = this.l;
        if (n17Var != null) {
            if (n17Var.m == null) {
                z = true;
            } else {
                z = false;
            }
            wyh.q(z);
            if (n17Var.e) {
                n17Var.a.v(j - n17Var.p);
            }
        }
    }

    public final int s(n17 n17Var) {
        n17[] n17VarArr;
        n17[] n17VarArr2;
        n17Var.getClass();
        if (n17Var == this.l) {
            return 0;
        }
        this.l = n17Var;
        int i = 0;
        while (true) {
            n17Var = n17Var.m;
            if (n17Var == null) {
                break;
            }
            int i2 = 0;
            while (true) {
                n17VarArr = this.j;
                int length = n17VarArr.length;
                n17VarArr2 = this.k;
                if (i2 >= length) {
                    break;
                }
                if (n17Var == n17VarArr[i2]) {
                    n17 n17Var2 = this.i;
                    n17VarArr[i2] = n17Var2;
                    n17VarArr2[i2] = n17Var2;
                    i = 3;
                }
                i2++;
            }
            for (int i3 = 0; i3 < n17VarArr2.length; i3++) {
                if (n17Var == n17VarArr2[i3]) {
                    n17VarArr2[i3] = n17VarArr[i3];
                    i |= 2;
                }
            }
            n17Var.i();
            this.n--;
        }
        n17 n17Var3 = this.l;
        n17Var3.getClass();
        if (n17Var3.m != null) {
            n17Var3.b();
            n17Var3.m = null;
            n17Var3.c();
        }
        q();
        return i;
    }

    public final h77 u(qp8 qp8Var, dqe dqeVar, Object obj, long j, boolean z, boolean z2) {
        long v;
        int b;
        aqe aqeVar = this.a;
        int i = dqeVar.g(obj, aqeVar).c;
        Object obj2 = this.o;
        boolean z3 = false;
        if (obj2 != null && (b = dqeVar.b(obj2)) != -1 && dqeVar.f(b, aqeVar, false).c == i) {
            v = this.p;
        } else {
            n17 n17Var = this.i;
            while (true) {
                if (n17Var != null) {
                    if (n17Var.b.equals(obj)) {
                        v = n17Var.g.a.d;
                        break;
                    }
                    n17Var = n17Var.m;
                } else {
                    n17 n17Var2 = this.i;
                    while (true) {
                        if (n17Var2 != null) {
                            int b2 = dqeVar.b(n17Var2.b);
                            if (b2 != -1 && dqeVar.f(b2, aqeVar, false).c == i) {
                                v = n17Var2.g.a.d;
                                break;
                            }
                            n17Var2 = n17Var2.m;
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
        cqe cqeVar = this.b;
        if (!z && !z2) {
            h77 h77Var = qp8Var.b;
            long j2 = v;
            h77 t = t(dqeVar, obj, j, j2, cqeVar, aqeVar);
            if (h77Var.c() && h77Var.equals(t)) {
                return h77Var;
            }
            dqeVar.g(obj, aqeVar);
            return new h77(obj, j2, aqeVar.b(j));
        }
        Object obj3 = obj;
        long j3 = v;
        dqeVar.g(obj3, aqeVar);
        dqeVar.n(aqeVar.c, cqeVar);
        int b3 = dqeVar.b(obj);
        boolean z4 = false;
        while (b3 >= cqeVar.m) {
            boolean z5 = true;
            dqeVar.f(b3, aqeVar, true);
            if (fa.c.a <= 0) {
                z5 = z3;
            }
            z4 |= z5;
            cqe cqeVar2 = cqeVar;
            if (aqeVar.c(aqeVar.d) != -1) {
                obj3 = aqeVar.b;
                obj3.getClass();
            }
            if (z4 && (!z5 || aqeVar.d != 0)) {
                cqeVar = cqeVar2;
                break;
            }
            b3--;
            z3 = false;
            cqeVar = cqeVar2;
        }
        h77 t2 = t(dqeVar, obj3, j, j3, cqeVar, aqeVar);
        Object obj4 = t2.a;
        int i2 = t2.b;
        if (i2 != -1 && !z) {
            dqeVar.g(obj4, aqeVar);
            fa.c.a(i2).getClass();
            if (0 != j) {
                return new h77(obj4, t2.d, aqeVar.b(j));
            }
        }
        return t2;
    }

    public final long v(Object obj) {
        for (int i = 0; i < this.q.size(); i++) {
            n17 n17Var = (n17) this.q.get(i);
            if (n17Var.b.equals(obj)) {
                return n17Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int w(dqe dqeVar) {
        dqe dqeVar2;
        n17 n17Var;
        n17 n17Var2 = this.i;
        if (n17Var2 == null) {
            return 0;
        }
        int b = dqeVar.b(n17Var2.b);
        while (true) {
            dqeVar2 = dqeVar;
            b = dqeVar2.d(b, this.a, this.b, this.g, this.h);
            while (true) {
                n17Var = n17Var2.m;
                if (n17Var == null || n17Var2.g.g) {
                    break;
                }
                n17Var2 = n17Var;
            }
            if (b == -1 || n17Var == null || dqeVar2.b(n17Var.b) != b) {
                break;
            }
            n17Var2 = n17Var;
            dqeVar = dqeVar2;
        }
        int s = s(n17Var2);
        n17Var2.g = l(dqeVar2, n17Var2.g);
        return s;
    }

    public final int x(dqe dqeVar, long j, long[] jArr, long[] jArr2) {
        long j2;
        int i;
        o17 b;
        long j3;
        int i2;
        int i3;
        n17 n17Var = null;
        for (n17 n17Var2 = this.i; n17Var2 != null; n17Var2 = n17Var2.m) {
            o17 o17Var = n17Var2.g;
            h77 h77Var = o17Var.a;
            if (n17Var == null) {
                b = l(dqeVar, o17Var);
                j2 = -9223372036854775807L;
                i = 0;
            } else {
                o17 e = e(dqeVar, n17Var, j);
                if (e != null) {
                    long j4 = e.b;
                    long j5 = o17Var.c;
                    j2 = -9223372036854775807L;
                    long j6 = o17Var.b;
                    i = 0;
                    if (h77Var.equals(e.a)) {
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
                return s(n17Var);
            }
            long j8 = o17Var.d;
            long j9 = o17Var.e;
            o17 a = b.a(j8);
            n17Var2.g = a;
            long j10 = b.e;
            if (j9 != j10) {
                if (j10 == j2) {
                    j3 = Long.MAX_VALUE;
                } else {
                    j3 = j10 + n17Var2.p;
                }
                if (!a.f && m(this.j, jArr, n17Var2, j3)) {
                    i2 = 1;
                } else {
                    i2 = i;
                }
                boolean m = m(this.k, jArr2, n17Var2, j3);
                int s = s(n17Var2);
                if (s != 0) {
                    return s;
                }
                if (i2 != 0 && (j9 != j2 || h77Var.e != -1)) {
                    i3 = 1;
                } else {
                    i3 = i;
                }
                if (m) {
                    return i3 | 2;
                }
                return i3;
            }
            n17Var = n17Var2;
        }
        return 0;
    }
}
