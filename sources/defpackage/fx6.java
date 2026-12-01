package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class fx6 {
    public final kb3 c;
    public final zlb d;
    public final pv3 e;
    public long f;
    public int g;
    public boolean h;
    public dx6 i;
    public final dx6[] j;
    public final dx6[] k;
    public dx6 l;
    public dx6 m;
    public int n;
    public Object o;
    public long p;
    public final zwb a = new zwb();
    public final bxb b = new bxb();
    public ArrayList q = new ArrayList();

    public fx6(kb3 kb3Var, zlb zlbVar, pv3 pv3Var, int i) {
        this.c = kb3Var;
        this.d = zlbVar;
        this.e = pv3Var;
        this.j = new dx6[i];
        this.k = new dx6[i];
    }

    public static boolean m(dx6[] dx6VarArr, long[] jArr, dx6 dx6Var, long j) {
        for (int i = 0; i < dx6VarArr.length; i++) {
            dx6 dx6Var2 = dx6VarArr[i];
            if (dx6Var2 != null) {
                dx6 dx6Var3 = dx6Var;
                while (true) {
                    dx6Var3 = dx6Var3.m;
                    if (dx6Var3 != null) {
                        if (dx6Var3 == dx6Var2) {
                            return true;
                        }
                    } else if (dx6Var2 == dx6Var) {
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

    public static z27 t(cxb cxbVar, Object obj, long j, long j2, bxb bxbVar, zwb zwbVar) {
        cxbVar.g(obj, zwbVar);
        cxbVar.n(zwbVar.c, bxbVar);
        cxbVar.b(obj);
        int i = da.c.a;
        if (i != 0) {
            if (i == 1) {
                zwbVar.f(0);
            }
            zwbVar.g(0);
        }
        cxbVar.g(obj, zwbVar);
        int c = zwbVar.c(j);
        if (c == -1) {
            return new z27(obj, j2, zwbVar.b(j));
        }
        return new z27(obj, c, zwbVar.e(c), j2, -1);
    }

    public final dx6 a() {
        dx6 dx6Var;
        if (this.i == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            dx6[] dx6VarArr = this.j;
            if (i2 >= dx6VarArr.length) {
                break;
            }
            if (this.i.equals(dx6VarArr[i2])) {
                dx6VarArr[i2] = this.i.m;
            }
            i2++;
        }
        this.i.getClass();
        while (true) {
            dx6[] dx6VarArr2 = this.k;
            int length = dx6VarArr2.length;
            dx6Var = this.i;
            if (i >= length) {
                break;
            }
            if (dx6Var.equals(dx6VarArr2[i])) {
                dx6VarArr2[i] = this.i.m;
            }
            i++;
        }
        dx6Var.getClass();
        this.i.i();
        int i3 = this.n - 1;
        this.n = i3;
        if (i3 == 0) {
            this.l = null;
            dx6 dx6Var2 = this.i;
            this.o = dx6Var2.b;
            this.p = dx6Var2.g.a.d;
        }
        this.i = this.i.m;
        q();
        return this.i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        dx6 dx6Var = this.i;
        dx6Var.getClass();
        this.o = dx6Var.b;
        this.p = dx6Var.g.a.d;
        while (dx6Var != null) {
            dx6Var.i();
            dx6Var = dx6Var.m;
        }
        this.i = null;
        this.l = null;
        Arrays.fill(this.j, (Object) null);
        Arrays.fill(this.k, (Object) null);
        this.n = 0;
        q();
    }

    public final dx6 c() {
        dx6 dx6Var = this.i;
        while (dx6Var != null) {
            for (dx6 dx6Var2 : this.k) {
                if (dx6Var == dx6Var2) {
                    return dx6Var;
                }
            }
            dx6Var = dx6Var.m;
        }
        return dx6Var;
    }

    public final dx6 d() {
        dx6 dx6Var = this.i;
        while (dx6Var != null) {
            for (dx6 dx6Var2 : this.j) {
                if (dx6Var == dx6Var2) {
                    return dx6Var;
                }
            }
            dx6Var = dx6Var.m;
        }
        return dx6Var;
    }

    public final defpackage.ex6 e(defpackage.cxb r22, defpackage.dx6 r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fx6.e(cxb, dx6, long):ex6");
    }

    public final dx6 f() {
        dx6[] dx6VarArr = this.j;
        if (dx6VarArr.length == 0) {
            return null;
        }
        dx6 dx6Var = dx6VarArr[0];
        for (dx6 dx6Var2 = this.i; dx6Var2 != null; dx6Var2 = dx6Var2.m) {
            int length = dx6VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                } else if (dx6Var2 != dx6VarArr[i]) {
                    i++;
                } else {
                    dx6Var = dx6Var2;
                    break;
                }
            }
        }
        return dx6Var;
    }

    public final long g(cxb cxbVar, z27 z27Var) {
        Object obj = z27Var.a;
        zwb zwbVar = this.a;
        cxbVar.g(obj, zwbVar);
        if (z27Var.c()) {
            return zwbVar.a(z27Var.b, z27Var.c);
        }
        int i = z27Var.e;
        if (i != -1) {
            zwbVar.d(i);
            return 0L;
        }
        return zwbVar.d;
    }

    public final ex6 h(cxb cxbVar, z27 z27Var, long j, long j2, long j3) {
        cxbVar.g(z27Var.a, this.a);
        boolean c = z27Var.c();
        Object obj = z27Var.a;
        if (c) {
            return i(cxbVar, obj, z27Var.b, z27Var.c, j, z27Var.d);
        }
        return j(cxbVar, obj, j2, j3, j, z27Var.d);
    }

    public final ex6 i(cxb cxbVar, Object obj, int i, int i2, long j, long j2) {
        z27 z27Var = new z27(obj, i, i2, j2, -1);
        zwb zwbVar = this.a;
        long a = cxbVar.g(obj, zwbVar).a(i, i2);
        if (i2 == zwbVar.e(i)) {
            da daVar = da.c;
        }
        zwbVar.g(i);
        long j3 = 0;
        if (a != -9223372036854775807L && 0 >= a) {
            j3 = Math.max(0L, a - 1);
        }
        return new ex6(z27Var, j3, -9223372036854775807L, j, a, false, false, false, false);
    }

    public final ex6 j(cxb cxbVar, Object obj, long j, long j2, long j3, long j4) {
        boolean z;
        long j5;
        zwb zwbVar = this.a;
        cxbVar.g(obj, zwbVar);
        int b = zwbVar.b(j);
        if (b != -1) {
            zwbVar.g(b);
            zwbVar.g(b);
        }
        z27 z27Var = new z27(obj, j4, b);
        if (!z27Var.c() && b == -1) {
            z = true;
        } else {
            z = false;
        }
        boolean o = o(cxbVar, z27Var);
        boolean n = n(cxbVar, z27Var, z);
        long g = g(cxbVar, z27Var);
        if (g != -9223372036854775807L && j >= g) {
            j5 = Math.max(0L, g - 1);
        } else {
            j5 = j;
        }
        return new ex6(z27Var, j5, j2, j3, g, false, z, o, n);
    }

    public final dx6 k(int i) {
        return this.k[i];
    }

    public final ex6 l(cxb cxbVar, ex6 ex6Var) {
        boolean z;
        z27 z27Var = ex6Var.a;
        int i = z27Var.e;
        if (!z27Var.c() && i == -1) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = z;
        boolean o = o(cxbVar, z27Var);
        boolean n = n(cxbVar, z27Var, z2);
        long g = g(cxbVar, z27Var);
        Object obj = z27Var.a;
        zwb zwbVar = this.a;
        cxbVar.g(obj, zwbVar);
        if (z27Var.c()) {
            zwbVar.g(z27Var.b);
        } else if (i != -1) {
            zwbVar.g(i);
        }
        return new ex6(z27Var, ex6Var.b, ex6Var.c, ex6Var.d, g, false, z2, o, n);
    }

    public final boolean n(cxb cxbVar, z27 z27Var, boolean z) {
        int b = cxbVar.b(z27Var.a);
        zwb zwbVar = this.a;
        int i = cxbVar.f(b, zwbVar, false).c;
        bxb bxbVar = this.b;
        if (cxbVar.m(i, bxbVar, 0L).h || cxbVar.d(b, zwbVar, bxbVar, this.g, this.h) != -1 || !z) {
            return false;
        }
        return true;
    }

    public final boolean o(cxb cxbVar, z27 z27Var) {
        boolean z;
        if (!z27Var.c() && z27Var.e == -1) {
            z = true;
        } else {
            z = false;
        }
        Object obj = z27Var.a;
        if (z) {
            if (cxbVar.m(cxbVar.g(obj, this.a).c, this.b, 0L).n == cxbVar.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        dx6 dx6Var = this.m;
        if (dx6Var == null || dx6Var.h()) {
            this.m = null;
            for (int i = 0; i < this.q.size(); i++) {
                dx6 dx6Var2 = (dx6) this.q.get(i);
                if (!dx6Var2.h()) {
                    this.m = dx6Var2;
                    return;
                }
            }
        }
    }

    public final void q() {
        z27 z27Var;
        dx6 dx6Var;
        mr5 p = pr5.p();
        for (dx6 dx6Var2 = this.i; dx6Var2 != null; dx6Var2 = dx6Var2.m) {
            p.c(dx6Var2.g.a);
        }
        dx6[] dx6VarArr = this.j;
        if (dx6VarArr.length != 0 && (dx6Var = dx6VarArr[0]) != null) {
            z27Var = dx6Var.g.a;
        } else {
            z27Var = null;
        }
        this.d.e(new pk6(this, p, z27Var, (byte) 8));
    }

    public final void r(long j) {
        boolean z;
        dx6 dx6Var = this.l;
        if (dx6Var != null) {
            if (dx6Var.m == null) {
                z = true;
            } else {
                z = false;
            }
            x1f.p(z);
            if (dx6Var.e) {
                dx6Var.a.t(j - dx6Var.p);
            }
        }
    }

    public final int s(dx6 dx6Var) {
        dx6[] dx6VarArr;
        dx6[] dx6VarArr2;
        dx6Var.getClass();
        if (dx6Var == this.l) {
            return 0;
        }
        this.l = dx6Var;
        int i = 0;
        while (true) {
            dx6Var = dx6Var.m;
            if (dx6Var == null) {
                break;
            }
            int i2 = 0;
            while (true) {
                dx6VarArr = this.j;
                int length = dx6VarArr.length;
                dx6VarArr2 = this.k;
                if (i2 >= length) {
                    break;
                }
                if (dx6Var == dx6VarArr[i2]) {
                    dx6 dx6Var2 = this.i;
                    dx6VarArr[i2] = dx6Var2;
                    dx6VarArr2[i2] = dx6Var2;
                    i = 3;
                }
                i2++;
            }
            for (int i3 = 0; i3 < dx6VarArr2.length; i3++) {
                if (dx6Var == dx6VarArr2[i3]) {
                    dx6VarArr2[i3] = dx6VarArr[i3];
                    i |= 2;
                }
            }
            dx6Var.i();
            this.n--;
        }
        dx6 dx6Var3 = this.l;
        dx6Var3.getClass();
        if (dx6Var3.m != null) {
            dx6Var3.b();
            dx6Var3.m = null;
            dx6Var3.c();
        }
        q();
        return i;
    }

    public final z27 u(bk8 bk8Var, cxb cxbVar, Object obj, long j, boolean z, boolean z2) {
        long v;
        int b;
        zwb zwbVar = this.a;
        int i = cxbVar.g(obj, zwbVar).c;
        Object obj2 = this.o;
        boolean z3 = false;
        if (obj2 != null && (b = cxbVar.b(obj2)) != -1 && cxbVar.f(b, zwbVar, false).c == i) {
            v = this.p;
        } else {
            dx6 dx6Var = this.i;
            while (true) {
                if (dx6Var != null) {
                    if (dx6Var.b.equals(obj)) {
                        v = dx6Var.g.a.d;
                        break;
                    }
                    dx6Var = dx6Var.m;
                } else {
                    dx6 dx6Var2 = this.i;
                    while (true) {
                        if (dx6Var2 != null) {
                            int b2 = cxbVar.b(dx6Var2.b);
                            if (b2 != -1 && cxbVar.f(b2, zwbVar, false).c == i) {
                                v = dx6Var2.g.a.d;
                                break;
                            }
                            dx6Var2 = dx6Var2.m;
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
        bxb bxbVar = this.b;
        if (!z && !z2) {
            z27 z27Var = bk8Var.b;
            long j2 = v;
            z27 t = t(cxbVar, obj, j, j2, bxbVar, zwbVar);
            if (z27Var.c() && z27Var.equals(t)) {
                return z27Var;
            }
            cxbVar.g(obj, zwbVar);
            return new z27(obj, j2, zwbVar.b(j));
        }
        Object obj3 = obj;
        long j3 = v;
        cxbVar.g(obj3, zwbVar);
        cxbVar.n(zwbVar.c, bxbVar);
        int b3 = cxbVar.b(obj);
        boolean z4 = false;
        while (b3 >= bxbVar.m) {
            boolean z5 = true;
            cxbVar.f(b3, zwbVar, true);
            if (da.c.a <= 0) {
                z5 = z3;
            }
            z4 |= z5;
            bxb bxbVar2 = bxbVar;
            if (zwbVar.c(zwbVar.d) != -1) {
                obj3 = zwbVar.b;
                obj3.getClass();
            }
            if (z4 && (!z5 || zwbVar.d != 0)) {
                bxbVar = bxbVar2;
                break;
            }
            b3--;
            z3 = false;
            bxbVar = bxbVar2;
        }
        z27 t2 = t(cxbVar, obj3, j, j3, bxbVar, zwbVar);
        Object obj4 = t2.a;
        int i2 = t2.b;
        if (i2 != -1 && !z) {
            cxbVar.g(obj4, zwbVar);
            da.c.a(i2).getClass();
            if (0 != j) {
                return new z27(obj4, t2.d, zwbVar.b(j));
            }
        }
        return t2;
    }

    public final long v(Object obj) {
        for (int i = 0; i < this.q.size(); i++) {
            dx6 dx6Var = (dx6) this.q.get(i);
            if (dx6Var.b.equals(obj)) {
                return dx6Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int w(cxb cxbVar) {
        cxb cxbVar2;
        dx6 dx6Var;
        dx6 dx6Var2 = this.i;
        if (dx6Var2 == null) {
            return 0;
        }
        int b = cxbVar.b(dx6Var2.b);
        while (true) {
            cxbVar2 = cxbVar;
            b = cxbVar2.d(b, this.a, this.b, this.g, this.h);
            while (true) {
                dx6Var = dx6Var2.m;
                if (dx6Var == null || dx6Var2.g.g) {
                    break;
                }
                dx6Var2 = dx6Var;
            }
            if (b == -1 || dx6Var == null || cxbVar2.b(dx6Var.b) != b) {
                break;
            }
            dx6Var2 = dx6Var;
            cxbVar = cxbVar2;
        }
        int s = s(dx6Var2);
        dx6Var2.g = l(cxbVar2, dx6Var2.g);
        return s;
    }

    public final int x(cxb cxbVar, long j, long[] jArr, long[] jArr2) {
        long j2;
        int i;
        ex6 b;
        long j3;
        int i2;
        int i3;
        dx6 dx6Var = null;
        for (dx6 dx6Var2 = this.i; dx6Var2 != null; dx6Var2 = dx6Var2.m) {
            ex6 ex6Var = dx6Var2.g;
            z27 z27Var = ex6Var.a;
            if (dx6Var == null) {
                b = l(cxbVar, ex6Var);
                j2 = -9223372036854775807L;
                i = 0;
            } else {
                ex6 e = e(cxbVar, dx6Var, j);
                if (e != null) {
                    long j4 = e.b;
                    long j5 = ex6Var.c;
                    j2 = -9223372036854775807L;
                    long j6 = ex6Var.b;
                    i = 0;
                    if (z27Var.equals(e.a)) {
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
                return s(dx6Var);
            }
            long j8 = ex6Var.d;
            long j9 = ex6Var.e;
            ex6 a = b.a(j8);
            dx6Var2.g = a;
            long j10 = b.e;
            if (j9 != j10) {
                if (j10 == j2) {
                    j3 = Long.MAX_VALUE;
                } else {
                    j3 = j10 + dx6Var2.p;
                }
                if (!a.f && m(this.j, jArr, dx6Var2, j3)) {
                    i2 = 1;
                } else {
                    i2 = i;
                }
                boolean m = m(this.k, jArr2, dx6Var2, j3);
                int s = s(dx6Var2);
                if (s != 0) {
                    return s;
                }
                if (i2 != 0 && (j9 != j2 || z27Var.e != -1)) {
                    i3 = 1;
                } else {
                    i3 = i;
                }
                if (m) {
                    return i3 | 2;
                }
                return i3;
            }
            dx6Var = dx6Var2;
        }
        return 0;
    }
}
