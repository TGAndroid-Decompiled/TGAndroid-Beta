package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class f77 {
    public final ff3 c;
    public final a1c d;
    public final ux3 e;
    public long f;
    public int g;
    public boolean h;
    public d77 i;
    public final d77[] j;
    public final d77[] k;
    public d77 l;
    public d77 m;
    public int n;
    public Object o;
    public long p;
    public final xvd a = new xvd();
    public final zvd b = new zvd();
    public ArrayList q = new ArrayList();

    public f77(ff3 ff3Var, a1c a1cVar, ux3 ux3Var, int i) {
        this.c = ff3Var;
        this.d = a1cVar;
        this.e = ux3Var;
        this.j = new d77[i];
        this.k = new d77[i];
    }

    public static boolean m(d77[] d77VarArr, long[] jArr, d77 d77Var, long j) {
        for (int i = 0; i < d77VarArr.length; i++) {
            d77 d77Var2 = d77VarArr[i];
            if (d77Var2 != null) {
                d77 d77Var3 = d77Var;
                while (true) {
                    d77Var3 = d77Var3.m;
                    if (d77Var3 != null) {
                        if (d77Var3 == d77Var2) {
                            return true;
                        }
                    } else if (d77Var2 == d77Var) {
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

    public static xc7 t(awd awdVar, Object obj, long j, long j2, zvd zvdVar, xvd xvdVar) {
        awdVar.g(obj, xvdVar);
        awdVar.n(xvdVar.c, zvdVar);
        awdVar.b(obj);
        int i = ha.c.a;
        if (i != 0) {
            if (i == 1) {
                xvdVar.f(0);
            }
            xvdVar.g(0);
        }
        awdVar.g(obj, xvdVar);
        int c = xvdVar.c(j);
        if (c == -1) {
            return new xc7(obj, j2, xvdVar.b(j));
        }
        return new xc7(obj, c, xvdVar.e(c), j2, -1);
    }

    public final d77 a() {
        d77 d77Var;
        if (this.i == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            d77[] d77VarArr = this.j;
            if (i2 >= d77VarArr.length) {
                break;
            }
            if (this.i.equals(d77VarArr[i2])) {
                d77VarArr[i2] = this.i.m;
            }
            i2++;
        }
        this.i.getClass();
        while (true) {
            d77[] d77VarArr2 = this.k;
            int length = d77VarArr2.length;
            d77Var = this.i;
            if (i >= length) {
                break;
            }
            if (d77Var.equals(d77VarArr2[i])) {
                d77VarArr2[i] = this.i.m;
            }
            i++;
        }
        d77Var.getClass();
        this.i.i();
        int i3 = this.n - 1;
        this.n = i3;
        if (i3 == 0) {
            this.l = null;
            d77 d77Var2 = this.i;
            this.o = d77Var2.b;
            this.p = d77Var2.g.a.d;
        }
        this.i = this.i.m;
        q();
        return this.i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        d77 d77Var = this.i;
        d77Var.getClass();
        this.o = d77Var.b;
        this.p = d77Var.g.a.d;
        while (d77Var != null) {
            d77Var.i();
            d77Var = d77Var.m;
        }
        this.i = null;
        this.l = null;
        Arrays.fill(this.j, (Object) null);
        Arrays.fill(this.k, (Object) null);
        this.n = 0;
        q();
    }

    public final d77 c() {
        d77 d77Var = this.i;
        while (d77Var != null) {
            for (d77 d77Var2 : this.k) {
                if (d77Var == d77Var2) {
                    return d77Var;
                }
            }
            d77Var = d77Var.m;
        }
        return d77Var;
    }

    public final d77 d() {
        d77 d77Var = this.i;
        while (d77Var != null) {
            for (d77 d77Var2 : this.j) {
                if (d77Var == d77Var2) {
                    return d77Var;
                }
            }
            d77Var = d77Var.m;
        }
        return d77Var;
    }

    public final defpackage.e77 e(defpackage.awd r22, defpackage.d77 r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f77.e(awd, d77, long):e77");
    }

    public final d77 f() {
        d77[] d77VarArr = this.j;
        if (d77VarArr.length == 0) {
            return null;
        }
        d77 d77Var = d77VarArr[0];
        for (d77 d77Var2 = this.i; d77Var2 != null; d77Var2 = d77Var2.m) {
            int length = d77VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                } else if (d77Var2 != d77VarArr[i]) {
                    i++;
                } else {
                    d77Var = d77Var2;
                    break;
                }
            }
        }
        return d77Var;
    }

    public final long g(awd awdVar, xc7 xc7Var) {
        Object obj = xc7Var.a;
        xvd xvdVar = this.a;
        awdVar.g(obj, xvdVar);
        if (xc7Var.c()) {
            return xvdVar.a(xc7Var.b, xc7Var.c);
        }
        int i = xc7Var.e;
        if (i != -1) {
            xvdVar.d(i);
            return 0L;
        }
        return xvdVar.d;
    }

    public final e77 h(awd awdVar, xc7 xc7Var, long j, long j2, long j3) {
        awdVar.g(xc7Var.a, this.a);
        boolean c = xc7Var.c();
        Object obj = xc7Var.a;
        if (c) {
            return i(awdVar, obj, xc7Var.b, xc7Var.c, j, xc7Var.d);
        }
        return j(awdVar, obj, j2, j3, j, xc7Var.d);
    }

    public final e77 i(awd awdVar, Object obj, int i, int i2, long j, long j2) {
        xc7 xc7Var = new xc7(obj, i, i2, j2, -1);
        xvd xvdVar = this.a;
        long a = awdVar.g(obj, xvdVar).a(i, i2);
        if (i2 == xvdVar.e(i)) {
            ha haVar = ha.c;
        }
        xvdVar.g(i);
        long j3 = 0;
        if (a != -9223372036854775807L && 0 >= a) {
            j3 = Math.max(0L, a - 1);
        }
        return new e77(xc7Var, j3, -9223372036854775807L, j, a, false, false, false, false);
    }

    public final e77 j(awd awdVar, Object obj, long j, long j2, long j3, long j4) {
        boolean z;
        long j5;
        xvd xvdVar = this.a;
        awdVar.g(obj, xvdVar);
        int b = xvdVar.b(j);
        if (b != -1) {
            xvdVar.g(b);
            xvdVar.g(b);
        }
        xc7 xc7Var = new xc7(obj, j4, b);
        if (!xc7Var.c() && b == -1) {
            z = true;
        } else {
            z = false;
        }
        boolean o = o(awdVar, xc7Var);
        boolean n = n(awdVar, xc7Var, z);
        long g = g(awdVar, xc7Var);
        if (g != -9223372036854775807L && j >= g) {
            j5 = Math.max(0L, g - 1);
        } else {
            j5 = j;
        }
        return new e77(xc7Var, j5, j2, j3, g, false, z, o, n);
    }

    public final d77 k(int i) {
        return this.k[i];
    }

    public final e77 l(awd awdVar, e77 e77Var) {
        boolean z;
        xc7 xc7Var = e77Var.a;
        int i = xc7Var.e;
        if (!xc7Var.c() && i == -1) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = z;
        boolean o = o(awdVar, xc7Var);
        boolean n = n(awdVar, xc7Var, z2);
        long g = g(awdVar, xc7Var);
        Object obj = xc7Var.a;
        xvd xvdVar = this.a;
        awdVar.g(obj, xvdVar);
        if (xc7Var.c()) {
            xvdVar.g(xc7Var.b);
        } else if (i != -1) {
            xvdVar.g(i);
        }
        return new e77(xc7Var, e77Var.b, e77Var.c, e77Var.d, g, false, z2, o, n);
    }

    public final boolean n(awd awdVar, xc7 xc7Var, boolean z) {
        int b = awdVar.b(xc7Var.a);
        xvd xvdVar = this.a;
        int i = awdVar.f(b, xvdVar, false).c;
        zvd zvdVar = this.b;
        if (awdVar.m(i, zvdVar, 0L).h || awdVar.d(b, xvdVar, zvdVar, this.g, this.h) != -1 || !z) {
            return false;
        }
        return true;
    }

    public final boolean o(awd awdVar, xc7 xc7Var) {
        boolean z;
        if (!xc7Var.c() && xc7Var.e == -1) {
            z = true;
        } else {
            z = false;
        }
        Object obj = xc7Var.a;
        if (z) {
            if (awdVar.m(awdVar.g(obj, this.a).c, this.b, 0L).n == awdVar.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        d77 d77Var = this.m;
        if (d77Var == null || d77Var.h()) {
            this.m = null;
            for (int i = 0; i < this.q.size(); i++) {
                d77 d77Var2 = (d77) this.q.get(i);
                if (!d77Var2.h()) {
                    this.m = d77Var2;
                    return;
                }
            }
        }
    }

    public final void q() {
        xc7 xc7Var;
        d77 d77Var;
        r06 p = t06.p();
        for (d77 d77Var2 = this.i; d77Var2 != null; d77Var2 = d77Var2.m) {
            p.c(d77Var2.g.a);
        }
        d77[] d77VarArr = this.j;
        if (d77VarArr.length != 0 && (d77Var = d77VarArr[0]) != null) {
            xc7Var = d77Var.g.a;
        } else {
            xc7Var = null;
        }
        this.d.f(new rt6(this, p, xc7Var, (byte) 14));
    }

    public final void r(long j) {
        boolean z;
        d77 d77Var = this.l;
        if (d77Var != null) {
            if (d77Var.m == null) {
                z = true;
            } else {
                z = false;
            }
            i4h.q(z);
            if (d77Var.e) {
                d77Var.a.v(j - d77Var.p);
            }
        }
    }

    public final int s(d77 d77Var) {
        d77[] d77VarArr;
        d77[] d77VarArr2;
        d77Var.getClass();
        if (d77Var == this.l) {
            return 0;
        }
        this.l = d77Var;
        int i = 0;
        while (true) {
            d77Var = d77Var.m;
            if (d77Var == null) {
                break;
            }
            int i2 = 0;
            while (true) {
                d77VarArr = this.j;
                int length = d77VarArr.length;
                d77VarArr2 = this.k;
                if (i2 >= length) {
                    break;
                }
                if (d77Var == d77VarArr[i2]) {
                    d77 d77Var2 = this.i;
                    d77VarArr[i2] = d77Var2;
                    d77VarArr2[i2] = d77Var2;
                    i = 3;
                }
                i2++;
            }
            for (int i3 = 0; i3 < d77VarArr2.length; i3++) {
                if (d77Var == d77VarArr2[i3]) {
                    d77VarArr2[i3] = d77VarArr[i3];
                    i |= 2;
                }
            }
            d77Var.i();
            this.n--;
        }
        d77 d77Var3 = this.l;
        d77Var3.getClass();
        if (d77Var3.m != null) {
            d77Var3.b();
            d77Var3.m = null;
            d77Var3.c();
        }
        q();
        return i;
    }

    public final xc7 u(iw8 iw8Var, awd awdVar, Object obj, long j, boolean z, boolean z2) {
        long v;
        int b;
        xvd xvdVar = this.a;
        int i = awdVar.g(obj, xvdVar).c;
        Object obj2 = this.o;
        boolean z3 = false;
        if (obj2 != null && (b = awdVar.b(obj2)) != -1 && awdVar.f(b, xvdVar, false).c == i) {
            v = this.p;
        } else {
            d77 d77Var = this.i;
            while (true) {
                if (d77Var != null) {
                    if (d77Var.b.equals(obj)) {
                        v = d77Var.g.a.d;
                        break;
                    }
                    d77Var = d77Var.m;
                } else {
                    d77 d77Var2 = this.i;
                    while (true) {
                        if (d77Var2 != null) {
                            int b2 = awdVar.b(d77Var2.b);
                            if (b2 != -1 && awdVar.f(b2, xvdVar, false).c == i) {
                                v = d77Var2.g.a.d;
                                break;
                            }
                            d77Var2 = d77Var2.m;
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
        zvd zvdVar = this.b;
        if (!z && !z2) {
            xc7 xc7Var = iw8Var.b;
            long j2 = v;
            xc7 t = t(awdVar, obj, j, j2, zvdVar, xvdVar);
            if (xc7Var.c() && xc7Var.equals(t)) {
                return xc7Var;
            }
            awdVar.g(obj, xvdVar);
            return new xc7(obj, j2, xvdVar.b(j));
        }
        Object obj3 = obj;
        long j3 = v;
        awdVar.g(obj3, xvdVar);
        awdVar.n(xvdVar.c, zvdVar);
        int b3 = awdVar.b(obj);
        boolean z4 = false;
        while (b3 >= zvdVar.m) {
            boolean z5 = true;
            awdVar.f(b3, xvdVar, true);
            if (ha.c.a <= 0) {
                z5 = z3;
            }
            z4 |= z5;
            zvd zvdVar2 = zvdVar;
            if (xvdVar.c(xvdVar.d) != -1) {
                obj3 = xvdVar.b;
                obj3.getClass();
            }
            if (z4 && (!z5 || xvdVar.d != 0)) {
                zvdVar = zvdVar2;
                break;
            }
            b3--;
            z3 = false;
            zvdVar = zvdVar2;
        }
        xc7 t2 = t(awdVar, obj3, j, j3, zvdVar, xvdVar);
        Object obj4 = t2.a;
        int i2 = t2.b;
        if (i2 != -1 && !z) {
            awdVar.g(obj4, xvdVar);
            ha.c.a(i2).getClass();
            if (0 != j) {
                return new xc7(obj4, t2.d, xvdVar.b(j));
            }
        }
        return t2;
    }

    public final long v(Object obj) {
        for (int i = 0; i < this.q.size(); i++) {
            d77 d77Var = (d77) this.q.get(i);
            if (d77Var.b.equals(obj)) {
                return d77Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int w(awd awdVar) {
        awd awdVar2;
        d77 d77Var;
        d77 d77Var2 = this.i;
        if (d77Var2 == null) {
            return 0;
        }
        int b = awdVar.b(d77Var2.b);
        while (true) {
            awdVar2 = awdVar;
            b = awdVar2.d(b, this.a, this.b, this.g, this.h);
            while (true) {
                d77Var = d77Var2.m;
                if (d77Var == null || d77Var2.g.g) {
                    break;
                }
                d77Var2 = d77Var;
            }
            if (b == -1 || d77Var == null || awdVar2.b(d77Var.b) != b) {
                break;
            }
            d77Var2 = d77Var;
            awdVar = awdVar2;
        }
        int s = s(d77Var2);
        d77Var2.g = l(awdVar2, d77Var2.g);
        return s;
    }

    public final int x(awd awdVar, long j, long[] jArr, long[] jArr2) {
        long j2;
        int i;
        e77 b;
        long j3;
        int i2;
        int i3;
        d77 d77Var = null;
        for (d77 d77Var2 = this.i; d77Var2 != null; d77Var2 = d77Var2.m) {
            e77 e77Var = d77Var2.g;
            xc7 xc7Var = e77Var.a;
            if (d77Var == null) {
                b = l(awdVar, e77Var);
                j2 = -9223372036854775807L;
                i = 0;
            } else {
                e77 e = e(awdVar, d77Var, j);
                if (e != null) {
                    long j4 = e.b;
                    long j5 = e77Var.c;
                    j2 = -9223372036854775807L;
                    long j6 = e77Var.b;
                    i = 0;
                    if (xc7Var.equals(e.a)) {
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
                return s(d77Var);
            }
            long j8 = e77Var.d;
            long j9 = e77Var.e;
            e77 a = b.a(j8);
            d77Var2.g = a;
            long j10 = b.e;
            if (j9 != j10) {
                if (j10 == j2) {
                    j3 = Long.MAX_VALUE;
                } else {
                    j3 = j10 + d77Var2.p;
                }
                if (!a.f && m(this.j, jArr, d77Var2, j3)) {
                    i2 = 1;
                } else {
                    i2 = i;
                }
                boolean m = m(this.k, jArr2, d77Var2, j3);
                int s = s(d77Var2);
                if (s != 0) {
                    return s;
                }
                if (i2 != 0 && (j9 != j2 || xc7Var.e != -1)) {
                    i3 = 1;
                } else {
                    i3 = i;
                }
                if (m) {
                    return i3 | 2;
                }
                return i3;
            }
            d77Var = d77Var2;
        }
        return 0;
    }
}
