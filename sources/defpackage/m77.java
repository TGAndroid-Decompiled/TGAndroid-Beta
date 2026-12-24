package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class m77 {
    public final nf3 c;
    public final h1c d;
    public final ay3 e;
    public long f;
    public int g;
    public boolean h;
    public k77 i;
    public final k77[] j;
    public final k77[] k;
    public k77 l;
    public k77 m;
    public int n;
    public Object o;
    public long p;
    public final tcc a = new tcc();
    public final vcc b = new vcc();
    public ArrayList q = new ArrayList();

    public m77(nf3 nf3Var, h1c h1cVar, ay3 ay3Var, int i) {
        this.c = nf3Var;
        this.d = h1cVar;
        this.e = ay3Var;
        this.j = new k77[i];
        this.k = new k77[i];
    }

    public static boolean m(k77[] k77VarArr, long[] jArr, k77 k77Var, long j) {
        for (int i = 0; i < k77VarArr.length; i++) {
            k77 k77Var2 = k77VarArr[i];
            if (k77Var2 != null) {
                k77 k77Var3 = k77Var;
                while (true) {
                    k77Var3 = k77Var3.m;
                    if (k77Var3 != null) {
                        if (k77Var3 == k77Var2) {
                            return true;
                        }
                    } else if (k77Var2 == k77Var) {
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

    public static fd7 t(wcc wccVar, Object obj, long j, long j2, vcc vccVar, tcc tccVar) {
        wccVar.g(obj, tccVar);
        wccVar.n(tccVar.c, vccVar);
        wccVar.b(obj);
        int i = ha.c.a;
        if (i != 0) {
            if (i == 1) {
                tccVar.f(0);
            }
            tccVar.g(0);
        }
        wccVar.g(obj, tccVar);
        int c = tccVar.c(j);
        if (c == -1) {
            return new fd7(obj, j2, tccVar.b(j));
        }
        return new fd7(obj, c, tccVar.e(c), j2, -1);
    }

    public final k77 a() {
        k77 k77Var;
        if (this.i == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            k77[] k77VarArr = this.j;
            if (i2 >= k77VarArr.length) {
                break;
            }
            if (this.i.equals(k77VarArr[i2])) {
                k77VarArr[i2] = this.i.m;
            }
            i2++;
        }
        this.i.getClass();
        while (true) {
            k77[] k77VarArr2 = this.k;
            int length = k77VarArr2.length;
            k77Var = this.i;
            if (i >= length) {
                break;
            }
            if (k77Var.equals(k77VarArr2[i])) {
                k77VarArr2[i] = this.i.m;
            }
            i++;
        }
        k77Var.getClass();
        this.i.i();
        int i3 = this.n - 1;
        this.n = i3;
        if (i3 == 0) {
            this.l = null;
            k77 k77Var2 = this.i;
            this.o = k77Var2.b;
            this.p = k77Var2.g.a.d;
        }
        this.i = this.i.m;
        q();
        return this.i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        k77 k77Var = this.i;
        k77Var.getClass();
        this.o = k77Var.b;
        this.p = k77Var.g.a.d;
        while (k77Var != null) {
            k77Var.i();
            k77Var = k77Var.m;
        }
        this.i = null;
        this.l = null;
        Arrays.fill(this.j, (Object) null);
        Arrays.fill(this.k, (Object) null);
        this.n = 0;
        q();
    }

    public final k77 c() {
        k77 k77Var = this.i;
        while (k77Var != null) {
            for (k77 k77Var2 : this.k) {
                if (k77Var == k77Var2) {
                    return k77Var;
                }
            }
            k77Var = k77Var.m;
        }
        return k77Var;
    }

    public final k77 d() {
        k77 k77Var = this.i;
        while (k77Var != null) {
            for (k77 k77Var2 : this.j) {
                if (k77Var == k77Var2) {
                    return k77Var;
                }
            }
            k77Var = k77Var.m;
        }
        return k77Var;
    }

    public final defpackage.l77 e(defpackage.wcc r22, defpackage.k77 r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m77.e(wcc, k77, long):l77");
    }

    public final k77 f() {
        k77[] k77VarArr = this.j;
        if (k77VarArr.length == 0) {
            return null;
        }
        k77 k77Var = k77VarArr[0];
        for (k77 k77Var2 = this.i; k77Var2 != null; k77Var2 = k77Var2.m) {
            int length = k77VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                } else if (k77Var2 != k77VarArr[i]) {
                    i++;
                } else {
                    k77Var = k77Var2;
                    break;
                }
            }
        }
        return k77Var;
    }

    public final long g(wcc wccVar, fd7 fd7Var) {
        Object obj = fd7Var.a;
        tcc tccVar = this.a;
        wccVar.g(obj, tccVar);
        if (fd7Var.c()) {
            return tccVar.a(fd7Var.b, fd7Var.c);
        }
        int i = fd7Var.e;
        if (i != -1) {
            tccVar.d(i);
            return 0L;
        }
        return tccVar.d;
    }

    public final l77 h(wcc wccVar, fd7 fd7Var, long j, long j2, long j3) {
        wccVar.g(fd7Var.a, this.a);
        boolean c = fd7Var.c();
        Object obj = fd7Var.a;
        if (c) {
            return i(wccVar, obj, fd7Var.b, fd7Var.c, j, fd7Var.d);
        }
        return j(wccVar, obj, j2, j3, j, fd7Var.d);
    }

    public final l77 i(wcc wccVar, Object obj, int i, int i2, long j, long j2) {
        fd7 fd7Var = new fd7(obj, i, i2, j2, -1);
        tcc tccVar = this.a;
        long a = wccVar.g(obj, tccVar).a(i, i2);
        if (i2 == tccVar.e(i)) {
            ha haVar = ha.c;
        }
        tccVar.g(i);
        long j3 = 0;
        if (a != -9223372036854775807L && 0 >= a) {
            j3 = Math.max(0L, a - 1);
        }
        return new l77(fd7Var, j3, -9223372036854775807L, j, a, false, false, false, false);
    }

    public final l77 j(wcc wccVar, Object obj, long j, long j2, long j3, long j4) {
        boolean z;
        long j5;
        tcc tccVar = this.a;
        wccVar.g(obj, tccVar);
        int b = tccVar.b(j);
        if (b != -1) {
            tccVar.g(b);
            tccVar.g(b);
        }
        fd7 fd7Var = new fd7(obj, j4, b);
        if (!fd7Var.c() && b == -1) {
            z = true;
        } else {
            z = false;
        }
        boolean o = o(wccVar, fd7Var);
        boolean n = n(wccVar, fd7Var, z);
        long g = g(wccVar, fd7Var);
        if (g != -9223372036854775807L && j >= g) {
            j5 = Math.max(0L, g - 1);
        } else {
            j5 = j;
        }
        return new l77(fd7Var, j5, j2, j3, g, false, z, o, n);
    }

    public final k77 k(int i) {
        return this.k[i];
    }

    public final l77 l(wcc wccVar, l77 l77Var) {
        boolean z;
        fd7 fd7Var = l77Var.a;
        int i = fd7Var.e;
        if (!fd7Var.c() && i == -1) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = z;
        boolean o = o(wccVar, fd7Var);
        boolean n = n(wccVar, fd7Var, z2);
        long g = g(wccVar, fd7Var);
        Object obj = fd7Var.a;
        tcc tccVar = this.a;
        wccVar.g(obj, tccVar);
        if (fd7Var.c()) {
            tccVar.g(fd7Var.b);
        } else if (i != -1) {
            tccVar.g(i);
        }
        return new l77(fd7Var, l77Var.b, l77Var.c, l77Var.d, g, false, z2, o, n);
    }

    public final boolean n(wcc wccVar, fd7 fd7Var, boolean z) {
        int b = wccVar.b(fd7Var.a);
        tcc tccVar = this.a;
        int i = wccVar.f(b, tccVar, false).c;
        vcc vccVar = this.b;
        if (wccVar.m(i, vccVar, 0L).h || wccVar.d(b, tccVar, vccVar, this.g, this.h) != -1 || !z) {
            return false;
        }
        return true;
    }

    public final boolean o(wcc wccVar, fd7 fd7Var) {
        boolean z;
        if (!fd7Var.c() && fd7Var.e == -1) {
            z = true;
        } else {
            z = false;
        }
        Object obj = fd7Var.a;
        if (z) {
            if (wccVar.m(wccVar.g(obj, this.a).c, this.b, 0L).n == wccVar.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        k77 k77Var = this.m;
        if (k77Var == null || k77Var.h()) {
            this.m = null;
            for (int i = 0; i < this.q.size(); i++) {
                k77 k77Var2 = (k77) this.q.get(i);
                if (!k77Var2.h()) {
                    this.m = k77Var2;
                    return;
                }
            }
        }
    }

    public final void q() {
        fd7 fd7Var;
        k77 k77Var;
        z06 p = b16.p();
        for (k77 k77Var2 = this.i; k77Var2 != null; k77Var2 = k77Var2.m) {
            p.c(k77Var2.g.a);
        }
        k77[] k77VarArr = this.j;
        if (k77VarArr.length != 0 && (k77Var = k77VarArr[0]) != null) {
            fd7Var = k77Var.g.a;
        } else {
            fd7Var = null;
        }
        this.d.f(new yt6(this, p, fd7Var, (byte) 14));
    }

    public final void r(long j) {
        boolean z;
        k77 k77Var = this.l;
        if (k77Var != null) {
            if (k77Var.m == null) {
                z = true;
            } else {
                z = false;
            }
            alf.q(z);
            if (k77Var.e) {
                k77Var.a.w(j - k77Var.p);
            }
        }
    }

    public final int s(k77 k77Var) {
        k77[] k77VarArr;
        k77[] k77VarArr2;
        k77Var.getClass();
        if (k77Var == this.l) {
            return 0;
        }
        this.l = k77Var;
        int i = 0;
        while (true) {
            k77Var = k77Var.m;
            if (k77Var == null) {
                break;
            }
            int i2 = 0;
            while (true) {
                k77VarArr = this.j;
                int length = k77VarArr.length;
                k77VarArr2 = this.k;
                if (i2 >= length) {
                    break;
                }
                if (k77Var == k77VarArr[i2]) {
                    k77 k77Var2 = this.i;
                    k77VarArr[i2] = k77Var2;
                    k77VarArr2[i2] = k77Var2;
                    i = 3;
                }
                i2++;
            }
            for (int i3 = 0; i3 < k77VarArr2.length; i3++) {
                if (k77Var == k77VarArr2[i3]) {
                    k77VarArr2[i3] = k77VarArr[i3];
                    i |= 2;
                }
            }
            k77Var.i();
            this.n--;
        }
        k77 k77Var3 = this.l;
        k77Var3.getClass();
        if (k77Var3.m != null) {
            k77Var3.b();
            k77Var3.m = null;
            k77Var3.c();
        }
        q();
        return i;
    }

    public final fd7 u(nw8 nw8Var, wcc wccVar, Object obj, long j, boolean z, boolean z2) {
        long v;
        int b;
        tcc tccVar = this.a;
        int i = wccVar.g(obj, tccVar).c;
        Object obj2 = this.o;
        boolean z3 = false;
        if (obj2 != null && (b = wccVar.b(obj2)) != -1 && wccVar.f(b, tccVar, false).c == i) {
            v = this.p;
        } else {
            k77 k77Var = this.i;
            while (true) {
                if (k77Var != null) {
                    if (k77Var.b.equals(obj)) {
                        v = k77Var.g.a.d;
                        break;
                    }
                    k77Var = k77Var.m;
                } else {
                    k77 k77Var2 = this.i;
                    while (true) {
                        if (k77Var2 != null) {
                            int b2 = wccVar.b(k77Var2.b);
                            if (b2 != -1 && wccVar.f(b2, tccVar, false).c == i) {
                                v = k77Var2.g.a.d;
                                break;
                            }
                            k77Var2 = k77Var2.m;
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
        vcc vccVar = this.b;
        if (!z && !z2) {
            fd7 fd7Var = nw8Var.b;
            long j2 = v;
            fd7 t = t(wccVar, obj, j, j2, vccVar, tccVar);
            if (fd7Var.c() && fd7Var.equals(t)) {
                return fd7Var;
            }
            wccVar.g(obj, tccVar);
            return new fd7(obj, j2, tccVar.b(j));
        }
        Object obj3 = obj;
        long j3 = v;
        wccVar.g(obj3, tccVar);
        wccVar.n(tccVar.c, vccVar);
        int b3 = wccVar.b(obj);
        boolean z4 = false;
        while (b3 >= vccVar.m) {
            boolean z5 = true;
            wccVar.f(b3, tccVar, true);
            if (ha.c.a <= 0) {
                z5 = z3;
            }
            z4 |= z5;
            vcc vccVar2 = vccVar;
            if (tccVar.c(tccVar.d) != -1) {
                obj3 = tccVar.b;
                obj3.getClass();
            }
            if (z4 && (!z5 || tccVar.d != 0)) {
                vccVar = vccVar2;
                break;
            }
            b3--;
            z3 = false;
            vccVar = vccVar2;
        }
        fd7 t2 = t(wccVar, obj3, j, j3, vccVar, tccVar);
        Object obj4 = t2.a;
        int i2 = t2.b;
        if (i2 != -1 && !z) {
            wccVar.g(obj4, tccVar);
            ha.c.a(i2).getClass();
            if (0 != j) {
                return new fd7(obj4, t2.d, tccVar.b(j));
            }
        }
        return t2;
    }

    public final long v(Object obj) {
        for (int i = 0; i < this.q.size(); i++) {
            k77 k77Var = (k77) this.q.get(i);
            if (k77Var.b.equals(obj)) {
                return k77Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int w(wcc wccVar) {
        wcc wccVar2;
        k77 k77Var;
        k77 k77Var2 = this.i;
        if (k77Var2 == null) {
            return 0;
        }
        int b = wccVar.b(k77Var2.b);
        while (true) {
            wccVar2 = wccVar;
            b = wccVar2.d(b, this.a, this.b, this.g, this.h);
            while (true) {
                k77Var = k77Var2.m;
                if (k77Var == null || k77Var2.g.g) {
                    break;
                }
                k77Var2 = k77Var;
            }
            if (b == -1 || k77Var == null || wccVar2.b(k77Var.b) != b) {
                break;
            }
            k77Var2 = k77Var;
            wccVar = wccVar2;
        }
        int s = s(k77Var2);
        k77Var2.g = l(wccVar2, k77Var2.g);
        return s;
    }

    public final int x(wcc wccVar, long j, long[] jArr, long[] jArr2) {
        long j2;
        int i;
        l77 b;
        long j3;
        int i2;
        int i3;
        k77 k77Var = null;
        for (k77 k77Var2 = this.i; k77Var2 != null; k77Var2 = k77Var2.m) {
            l77 l77Var = k77Var2.g;
            fd7 fd7Var = l77Var.a;
            if (k77Var == null) {
                b = l(wccVar, l77Var);
                j2 = -9223372036854775807L;
                i = 0;
            } else {
                l77 e = e(wccVar, k77Var, j);
                if (e != null) {
                    long j4 = e.b;
                    long j5 = l77Var.c;
                    j2 = -9223372036854775807L;
                    long j6 = l77Var.b;
                    i = 0;
                    if (fd7Var.equals(e.a)) {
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
                return s(k77Var);
            }
            long j8 = l77Var.d;
            long j9 = l77Var.e;
            l77 a = b.a(j8);
            k77Var2.g = a;
            long j10 = b.e;
            if (j9 != j10) {
                if (j10 == j2) {
                    j3 = Long.MAX_VALUE;
                } else {
                    j3 = j10 + k77Var2.p;
                }
                if (!a.f && m(this.j, jArr, k77Var2, j3)) {
                    i2 = 1;
                } else {
                    i2 = i;
                }
                boolean m = m(this.k, jArr2, k77Var2, j3);
                int s = s(k77Var2);
                if (s != 0) {
                    return s;
                }
                if (i2 != 0 && (j9 != j2 || fd7Var.e != -1)) {
                    i3 = 1;
                } else {
                    i3 = i;
                }
                if (m) {
                    return i3 | 2;
                }
                return i3;
            }
            k77Var = k77Var2;
        }
        return 0;
    }
}
