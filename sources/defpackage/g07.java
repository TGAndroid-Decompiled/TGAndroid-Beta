package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class g07 {
    public final zc3 c;
    public final crb d;
    public final hx3 e;
    public long f;
    public int g;
    public boolean h;
    public e07 i;
    public final e07[] j;
    public final e07[] k;
    public e07 l;
    public e07 m;
    public int n;
    public Object o;
    public long p;
    public final g2c a = new g2c();
    public final i2c b = new i2c();
    public ArrayList q = new ArrayList();

    public g07(zc3 zc3Var, crb crbVar, hx3 hx3Var, int i) {
        this.c = zc3Var;
        this.d = crbVar;
        this.e = hx3Var;
        this.j = new e07[i];
        this.k = new e07[i];
    }

    public static boolean m(e07[] e07VarArr, long[] jArr, e07 e07Var, long j) {
        for (int i = 0; i < e07VarArr.length; i++) {
            e07 e07Var2 = e07VarArr[i];
            if (e07Var2 != null) {
                e07 e07Var3 = e07Var;
                while (true) {
                    e07Var3 = e07Var3.m;
                    if (e07Var3 != null) {
                        if (e07Var3 == e07Var2) {
                            return true;
                        }
                    } else if (e07Var2 == e07Var) {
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

    public static a67 t(j2c j2cVar, Object obj, long j, long j2, i2c i2cVar, g2c g2cVar) {
        j2cVar.g(obj, g2cVar);
        j2cVar.n(g2cVar.c, i2cVar);
        j2cVar.b(obj);
        int i = ha.c.a;
        if (i != 0) {
            if (i == 1) {
                g2cVar.f(0);
            }
            g2cVar.g(0);
        }
        j2cVar.g(obj, g2cVar);
        int c = g2cVar.c(j);
        if (c == -1) {
            return new a67(obj, j2, g2cVar.b(j));
        }
        return new a67(obj, c, g2cVar.e(c), j2, -1);
    }

    public final e07 a() {
        e07 e07Var;
        if (this.i == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            e07[] e07VarArr = this.j;
            if (i2 >= e07VarArr.length) {
                break;
            }
            if (this.i.equals(e07VarArr[i2])) {
                e07VarArr[i2] = this.i.m;
            }
            i2++;
        }
        this.i.getClass();
        while (true) {
            e07[] e07VarArr2 = this.k;
            int length = e07VarArr2.length;
            e07Var = this.i;
            if (i >= length) {
                break;
            }
            if (e07Var.equals(e07VarArr2[i])) {
                e07VarArr2[i] = this.i.m;
            }
            i++;
        }
        e07Var.getClass();
        this.i.i();
        int i3 = this.n - 1;
        this.n = i3;
        if (i3 == 0) {
            this.l = null;
            e07 e07Var2 = this.i;
            this.o = e07Var2.b;
            this.p = e07Var2.g.a.d;
        }
        this.i = this.i.m;
        q();
        return this.i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        e07 e07Var = this.i;
        e07Var.getClass();
        this.o = e07Var.b;
        this.p = e07Var.g.a.d;
        while (e07Var != null) {
            e07Var.i();
            e07Var = e07Var.m;
        }
        this.i = null;
        this.l = null;
        Arrays.fill(this.j, (Object) null);
        Arrays.fill(this.k, (Object) null);
        this.n = 0;
        q();
    }

    public final e07 c() {
        e07 e07Var = this.i;
        while (e07Var != null) {
            for (e07 e07Var2 : this.k) {
                if (e07Var == e07Var2) {
                    return e07Var;
                }
            }
            e07Var = e07Var.m;
        }
        return e07Var;
    }

    public final e07 d() {
        e07 e07Var = this.i;
        while (e07Var != null) {
            for (e07 e07Var2 : this.j) {
                if (e07Var == e07Var2) {
                    return e07Var;
                }
            }
            e07Var = e07Var.m;
        }
        return e07Var;
    }

    public final defpackage.f07 e(defpackage.j2c r22, defpackage.e07 r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g07.e(j2c, e07, long):f07");
    }

    public final e07 f() {
        e07[] e07VarArr = this.j;
        if (e07VarArr.length == 0) {
            return null;
        }
        e07 e07Var = e07VarArr[0];
        for (e07 e07Var2 = this.i; e07Var2 != null; e07Var2 = e07Var2.m) {
            int length = e07VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                } else if (e07Var2 != e07VarArr[i]) {
                    i++;
                } else {
                    e07Var = e07Var2;
                    break;
                }
            }
        }
        return e07Var;
    }

    public final long g(j2c j2cVar, a67 a67Var) {
        Object obj = a67Var.a;
        g2c g2cVar = this.a;
        j2cVar.g(obj, g2cVar);
        if (a67Var.c()) {
            return g2cVar.a(a67Var.b, a67Var.c);
        }
        int i = a67Var.e;
        if (i != -1) {
            g2cVar.d(i);
            return 0L;
        }
        return g2cVar.d;
    }

    public final f07 h(j2c j2cVar, a67 a67Var, long j, long j2, long j3) {
        j2cVar.g(a67Var.a, this.a);
        boolean c = a67Var.c();
        Object obj = a67Var.a;
        if (c) {
            return i(j2cVar, obj, a67Var.b, a67Var.c, j, a67Var.d);
        }
        return j(j2cVar, obj, j2, j3, j, a67Var.d);
    }

    public final f07 i(j2c j2cVar, Object obj, int i, int i2, long j, long j2) {
        a67 a67Var = new a67(obj, i, i2, j2, -1);
        g2c g2cVar = this.a;
        long a = j2cVar.g(obj, g2cVar).a(i, i2);
        if (i2 == g2cVar.e(i)) {
            ha haVar = ha.c;
        }
        g2cVar.g(i);
        long j3 = 0;
        if (a != -9223372036854775807L && 0 >= a) {
            j3 = Math.max(0L, a - 1);
        }
        return new f07(a67Var, j3, -9223372036854775807L, j, a, false, false, false, false);
    }

    public final f07 j(j2c j2cVar, Object obj, long j, long j2, long j3, long j4) {
        boolean z;
        long j5;
        g2c g2cVar = this.a;
        j2cVar.g(obj, g2cVar);
        int b = g2cVar.b(j);
        if (b != -1) {
            g2cVar.g(b);
            g2cVar.g(b);
        }
        a67 a67Var = new a67(obj, j4, b);
        if (!a67Var.c() && b == -1) {
            z = true;
        } else {
            z = false;
        }
        boolean o = o(j2cVar, a67Var);
        boolean n = n(j2cVar, a67Var, z);
        long g = g(j2cVar, a67Var);
        if (g != -9223372036854775807L && j >= g) {
            j5 = Math.max(0L, g - 1);
        } else {
            j5 = j;
        }
        return new f07(a67Var, j5, j2, j3, g, false, z, o, n);
    }

    public final e07 k(int i) {
        return this.k[i];
    }

    public final f07 l(j2c j2cVar, f07 f07Var) {
        boolean z;
        a67 a67Var = f07Var.a;
        int i = a67Var.e;
        if (!a67Var.c() && i == -1) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = z;
        boolean o = o(j2cVar, a67Var);
        boolean n = n(j2cVar, a67Var, z2);
        long g = g(j2cVar, a67Var);
        Object obj = a67Var.a;
        g2c g2cVar = this.a;
        j2cVar.g(obj, g2cVar);
        if (a67Var.c()) {
            g2cVar.g(a67Var.b);
        } else if (i != -1) {
            g2cVar.g(i);
        }
        return new f07(a67Var, f07Var.b, f07Var.c, f07Var.d, g, false, z2, o, n);
    }

    public final boolean n(j2c j2cVar, a67 a67Var, boolean z) {
        int b = j2cVar.b(a67Var.a);
        g2c g2cVar = this.a;
        int i = j2cVar.f(b, g2cVar, false).c;
        i2c i2cVar = this.b;
        if (j2cVar.m(i, i2cVar, 0L).h || j2cVar.d(b, g2cVar, i2cVar, this.g, this.h) != -1 || !z) {
            return false;
        }
        return true;
    }

    public final boolean o(j2c j2cVar, a67 a67Var) {
        boolean z;
        if (!a67Var.c() && a67Var.e == -1) {
            z = true;
        } else {
            z = false;
        }
        Object obj = a67Var.a;
        if (z) {
            if (j2cVar.m(j2cVar.g(obj, this.a).c, this.b, 0L).n == j2cVar.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        e07 e07Var = this.m;
        if (e07Var == null || e07Var.h()) {
            this.m = null;
            for (int i = 0; i < this.q.size(); i++) {
                e07 e07Var2 = (e07) this.q.get(i);
                if (!e07Var2.h()) {
                    this.m = e07Var2;
                    return;
                }
            }
        }
    }

    public final void q() {
        a67 a67Var;
        e07 e07Var;
        wu5 p = zu5.p();
        for (e07 e07Var2 = this.i; e07Var2 != null; e07Var2 = e07Var2.m) {
            p.c(e07Var2.g.a);
        }
        e07[] e07VarArr = this.j;
        if (e07VarArr.length != 0 && (e07Var = e07VarArr[0]) != null) {
            a67Var = e07Var.g.a;
        } else {
            a67Var = null;
        }
        this.d.e(new un6(this, p, a67Var, (byte) 10));
    }

    public final void r(long j) {
        boolean z;
        e07 e07Var = this.l;
        if (e07Var != null) {
            if (e07Var.m == null) {
                z = true;
            } else {
                z = false;
            }
            m7f.p(z);
            if (e07Var.e) {
                e07Var.a.w(j - e07Var.p);
            }
        }
    }

    public final int s(e07 e07Var) {
        e07[] e07VarArr;
        e07[] e07VarArr2;
        e07Var.getClass();
        if (e07Var == this.l) {
            return 0;
        }
        this.l = e07Var;
        int i = 0;
        while (true) {
            e07Var = e07Var.m;
            if (e07Var == null) {
                break;
            }
            int i2 = 0;
            while (true) {
                e07VarArr = this.j;
                int length = e07VarArr.length;
                e07VarArr2 = this.k;
                if (i2 >= length) {
                    break;
                }
                if (e07Var == e07VarArr[i2]) {
                    e07 e07Var2 = this.i;
                    e07VarArr[i2] = e07Var2;
                    e07VarArr2[i2] = e07Var2;
                    i = 3;
                }
                i2++;
            }
            for (int i3 = 0; i3 < e07VarArr2.length; i3++) {
                if (e07Var == e07VarArr2[i3]) {
                    e07VarArr2[i3] = e07VarArr[i3];
                    i |= 2;
                }
            }
            e07Var.i();
            this.n--;
        }
        e07 e07Var3 = this.l;
        e07Var3.getClass();
        if (e07Var3.m != null) {
            e07Var3.b();
            e07Var3.m = null;
            e07Var3.c();
        }
        q();
        return i;
    }

    public final a67 u(io8 io8Var, j2c j2cVar, Object obj, long j, boolean z, boolean z2) {
        long v;
        int b;
        g2c g2cVar = this.a;
        int i = j2cVar.g(obj, g2cVar).c;
        Object obj2 = this.o;
        boolean z3 = false;
        if (obj2 != null && (b = j2cVar.b(obj2)) != -1 && j2cVar.f(b, g2cVar, false).c == i) {
            v = this.p;
        } else {
            e07 e07Var = this.i;
            while (true) {
                if (e07Var != null) {
                    if (e07Var.b.equals(obj)) {
                        v = e07Var.g.a.d;
                        break;
                    }
                    e07Var = e07Var.m;
                } else {
                    e07 e07Var2 = this.i;
                    while (true) {
                        if (e07Var2 != null) {
                            int b2 = j2cVar.b(e07Var2.b);
                            if (b2 != -1 && j2cVar.f(b2, g2cVar, false).c == i) {
                                v = e07Var2.g.a.d;
                                break;
                            }
                            e07Var2 = e07Var2.m;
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
        i2c i2cVar = this.b;
        if (!z && !z2) {
            a67 a67Var = io8Var.b;
            long j2 = v;
            a67 t = t(j2cVar, obj, j, j2, i2cVar, g2cVar);
            if (a67Var.c() && a67Var.equals(t)) {
                return a67Var;
            }
            j2cVar.g(obj, g2cVar);
            return new a67(obj, j2, g2cVar.b(j));
        }
        Object obj3 = obj;
        long j3 = v;
        j2cVar.g(obj3, g2cVar);
        j2cVar.n(g2cVar.c, i2cVar);
        int b3 = j2cVar.b(obj);
        boolean z4 = false;
        while (b3 >= i2cVar.m) {
            boolean z5 = true;
            j2cVar.f(b3, g2cVar, true);
            if (ha.c.a <= 0) {
                z5 = z3;
            }
            z4 |= z5;
            i2c i2cVar2 = i2cVar;
            if (g2cVar.c(g2cVar.d) != -1) {
                obj3 = g2cVar.b;
                obj3.getClass();
            }
            if (z4 && (!z5 || g2cVar.d != 0)) {
                i2cVar = i2cVar2;
                break;
            }
            b3--;
            z3 = false;
            i2cVar = i2cVar2;
        }
        a67 t2 = t(j2cVar, obj3, j, j3, i2cVar, g2cVar);
        Object obj4 = t2.a;
        int i2 = t2.b;
        if (i2 != -1 && !z) {
            j2cVar.g(obj4, g2cVar);
            ha.c.a(i2).getClass();
            if (0 != j) {
                return new a67(obj4, t2.d, g2cVar.b(j));
            }
        }
        return t2;
    }

    public final long v(Object obj) {
        for (int i = 0; i < this.q.size(); i++) {
            e07 e07Var = (e07) this.q.get(i);
            if (e07Var.b.equals(obj)) {
                return e07Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int w(j2c j2cVar) {
        j2c j2cVar2;
        e07 e07Var;
        e07 e07Var2 = this.i;
        if (e07Var2 == null) {
            return 0;
        }
        int b = j2cVar.b(e07Var2.b);
        while (true) {
            j2cVar2 = j2cVar;
            b = j2cVar2.d(b, this.a, this.b, this.g, this.h);
            while (true) {
                e07Var = e07Var2.m;
                if (e07Var == null || e07Var2.g.g) {
                    break;
                }
                e07Var2 = e07Var;
            }
            if (b == -1 || e07Var == null || j2cVar2.b(e07Var.b) != b) {
                break;
            }
            e07Var2 = e07Var;
            j2cVar = j2cVar2;
        }
        int s = s(e07Var2);
        e07Var2.g = l(j2cVar2, e07Var2.g);
        return s;
    }

    public final int x(j2c j2cVar, long j, long[] jArr, long[] jArr2) {
        long j2;
        int i;
        f07 b;
        long j3;
        int i2;
        int i3;
        e07 e07Var = null;
        for (e07 e07Var2 = this.i; e07Var2 != null; e07Var2 = e07Var2.m) {
            f07 f07Var = e07Var2.g;
            a67 a67Var = f07Var.a;
            if (e07Var == null) {
                b = l(j2cVar, f07Var);
                j2 = -9223372036854775807L;
                i = 0;
            } else {
                f07 e = e(j2cVar, e07Var, j);
                if (e != null) {
                    long j4 = e.b;
                    long j5 = f07Var.c;
                    j2 = -9223372036854775807L;
                    long j6 = f07Var.b;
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
                return s(e07Var);
            }
            long j8 = f07Var.d;
            long j9 = f07Var.e;
            f07 a = b.a(j8);
            e07Var2.g = a;
            long j10 = b.e;
            if (j9 != j10) {
                if (j10 == j2) {
                    j3 = Long.MAX_VALUE;
                } else {
                    j3 = j10 + e07Var2.p;
                }
                if (!a.f && m(this.j, jArr, e07Var2, j3)) {
                    i2 = 1;
                } else {
                    i2 = i;
                }
                boolean m = m(this.k, jArr2, e07Var2, j3);
                int s = s(e07Var2);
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
            e07Var = e07Var2;
        }
        return 0;
    }
}
