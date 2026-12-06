package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class oy6 {
    public final ic3 c;
    public final oob d;
    public final ow3 e;
    public long f;
    public int g;
    public boolean h;
    public my6 i;
    public final my6[] j;
    public final my6[] k;
    public my6 l;
    public my6 m;
    public int n;
    public Object o;
    public long p;
    public final rzb a = new rzb();
    public final tzb b = new tzb();
    public ArrayList q = new ArrayList();

    public oy6(ic3 ic3Var, oob oobVar, ow3 ow3Var, int i) {
        this.c = ic3Var;
        this.d = oobVar;
        this.e = ow3Var;
        this.j = new my6[i];
        this.k = new my6[i];
    }

    public static boolean m(my6[] my6VarArr, long[] jArr, my6 my6Var, long j) {
        for (int i = 0; i < my6VarArr.length; i++) {
            my6 my6Var2 = my6VarArr[i];
            if (my6Var2 != null) {
                my6 my6Var3 = my6Var;
                while (true) {
                    my6Var3 = my6Var3.m;
                    if (my6Var3 != null) {
                        if (my6Var3 == my6Var2) {
                            return true;
                        }
                    } else if (my6Var2 == my6Var) {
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

    public static j47 t(uzb uzbVar, Object obj, long j, long j2, tzb tzbVar, rzb rzbVar) {
        uzbVar.g(obj, rzbVar);
        uzbVar.n(rzbVar.c, tzbVar);
        uzbVar.b(obj);
        int i = ga.c.a;
        if (i != 0) {
            if (i == 1) {
                rzbVar.f(0);
            }
            rzbVar.g(0);
        }
        uzbVar.g(obj, rzbVar);
        int c = rzbVar.c(j);
        if (c == -1) {
            return new j47(obj, j2, rzbVar.b(j));
        }
        return new j47(obj, c, rzbVar.e(c), j2, -1);
    }

    public final my6 a() {
        my6 my6Var;
        if (this.i == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            my6[] my6VarArr = this.j;
            if (i2 >= my6VarArr.length) {
                break;
            }
            if (this.i.equals(my6VarArr[i2])) {
                my6VarArr[i2] = this.i.m;
            }
            i2++;
        }
        this.i.getClass();
        while (true) {
            my6[] my6VarArr2 = this.k;
            int length = my6VarArr2.length;
            my6Var = this.i;
            if (i >= length) {
                break;
            }
            if (my6Var.equals(my6VarArr2[i])) {
                my6VarArr2[i] = this.i.m;
            }
            i++;
        }
        my6Var.getClass();
        this.i.i();
        int i3 = this.n - 1;
        this.n = i3;
        if (i3 == 0) {
            this.l = null;
            my6 my6Var2 = this.i;
            this.o = my6Var2.b;
            this.p = my6Var2.g.a.d;
        }
        this.i = this.i.m;
        q();
        return this.i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        my6 my6Var = this.i;
        my6Var.getClass();
        this.o = my6Var.b;
        this.p = my6Var.g.a.d;
        while (my6Var != null) {
            my6Var.i();
            my6Var = my6Var.m;
        }
        this.i = null;
        this.l = null;
        Arrays.fill(this.j, (Object) null);
        Arrays.fill(this.k, (Object) null);
        this.n = 0;
        q();
    }

    public final my6 c() {
        my6 my6Var = this.i;
        while (my6Var != null) {
            for (my6 my6Var2 : this.k) {
                if (my6Var == my6Var2) {
                    return my6Var;
                }
            }
            my6Var = my6Var.m;
        }
        return my6Var;
    }

    public final my6 d() {
        my6 my6Var = this.i;
        while (my6Var != null) {
            for (my6 my6Var2 : this.j) {
                if (my6Var == my6Var2) {
                    return my6Var;
                }
            }
            my6Var = my6Var.m;
        }
        return my6Var;
    }

    public final defpackage.ny6 e(defpackage.uzb r22, defpackage.my6 r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oy6.e(uzb, my6, long):ny6");
    }

    public final my6 f() {
        my6[] my6VarArr = this.j;
        if (my6VarArr.length == 0) {
            return null;
        }
        my6 my6Var = my6VarArr[0];
        for (my6 my6Var2 = this.i; my6Var2 != null; my6Var2 = my6Var2.m) {
            int length = my6VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                } else if (my6Var2 != my6VarArr[i]) {
                    i++;
                } else {
                    my6Var = my6Var2;
                    break;
                }
            }
        }
        return my6Var;
    }

    public final long g(uzb uzbVar, j47 j47Var) {
        Object obj = j47Var.a;
        rzb rzbVar = this.a;
        uzbVar.g(obj, rzbVar);
        if (j47Var.c()) {
            return rzbVar.a(j47Var.b, j47Var.c);
        }
        int i = j47Var.e;
        if (i != -1) {
            rzbVar.d(i);
            return 0L;
        }
        return rzbVar.d;
    }

    public final ny6 h(uzb uzbVar, j47 j47Var, long j, long j2, long j3) {
        uzbVar.g(j47Var.a, this.a);
        boolean c = j47Var.c();
        Object obj = j47Var.a;
        if (c) {
            return i(uzbVar, obj, j47Var.b, j47Var.c, j, j47Var.d);
        }
        return j(uzbVar, obj, j2, j3, j, j47Var.d);
    }

    public final ny6 i(uzb uzbVar, Object obj, int i, int i2, long j, long j2) {
        j47 j47Var = new j47(obj, i, i2, j2, -1);
        rzb rzbVar = this.a;
        long a = uzbVar.g(obj, rzbVar).a(i, i2);
        if (i2 == rzbVar.e(i)) {
            ga gaVar = ga.c;
        }
        rzbVar.g(i);
        long j3 = 0;
        if (a != -9223372036854775807L && 0 >= a) {
            j3 = Math.max(0L, a - 1);
        }
        return new ny6(j47Var, j3, -9223372036854775807L, j, a, false, false, false, false);
    }

    public final ny6 j(uzb uzbVar, Object obj, long j, long j2, long j3, long j4) {
        boolean z;
        long j5;
        rzb rzbVar = this.a;
        uzbVar.g(obj, rzbVar);
        int b = rzbVar.b(j);
        if (b != -1) {
            rzbVar.g(b);
            rzbVar.g(b);
        }
        j47 j47Var = new j47(obj, j4, b);
        if (!j47Var.c() && b == -1) {
            z = true;
        } else {
            z = false;
        }
        boolean o = o(uzbVar, j47Var);
        boolean n = n(uzbVar, j47Var, z);
        long g = g(uzbVar, j47Var);
        if (g != -9223372036854775807L && j >= g) {
            j5 = Math.max(0L, g - 1);
        } else {
            j5 = j;
        }
        return new ny6(j47Var, j5, j2, j3, g, false, z, o, n);
    }

    public final my6 k(int i) {
        return this.k[i];
    }

    public final ny6 l(uzb uzbVar, ny6 ny6Var) {
        boolean z;
        j47 j47Var = ny6Var.a;
        int i = j47Var.e;
        if (!j47Var.c() && i == -1) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = z;
        boolean o = o(uzbVar, j47Var);
        boolean n = n(uzbVar, j47Var, z2);
        long g = g(uzbVar, j47Var);
        Object obj = j47Var.a;
        rzb rzbVar = this.a;
        uzbVar.g(obj, rzbVar);
        if (j47Var.c()) {
            rzbVar.g(j47Var.b);
        } else if (i != -1) {
            rzbVar.g(i);
        }
        return new ny6(j47Var, ny6Var.b, ny6Var.c, ny6Var.d, g, false, z2, o, n);
    }

    public final boolean n(uzb uzbVar, j47 j47Var, boolean z) {
        int b = uzbVar.b(j47Var.a);
        rzb rzbVar = this.a;
        int i = uzbVar.f(b, rzbVar, false).c;
        tzb tzbVar = this.b;
        if (uzbVar.m(i, tzbVar, 0L).h || uzbVar.d(b, rzbVar, tzbVar, this.g, this.h) != -1 || !z) {
            return false;
        }
        return true;
    }

    public final boolean o(uzb uzbVar, j47 j47Var) {
        boolean z;
        if (!j47Var.c() && j47Var.e == -1) {
            z = true;
        } else {
            z = false;
        }
        Object obj = j47Var.a;
        if (z) {
            if (uzbVar.m(uzbVar.g(obj, this.a).c, this.b, 0L).n == uzbVar.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        my6 my6Var = this.m;
        if (my6Var == null || my6Var.h()) {
            this.m = null;
            for (int i = 0; i < this.q.size(); i++) {
                my6 my6Var2 = (my6) this.q.get(i);
                if (!my6Var2.h()) {
                    this.m = my6Var2;
                    return;
                }
            }
        }
    }

    public final void q() {
        j47 j47Var;
        my6 my6Var;
        vs5 p = ys5.p();
        for (my6 my6Var2 = this.i; my6Var2 != null; my6Var2 = my6Var2.m) {
            p.c(my6Var2.g.a);
        }
        my6[] my6VarArr = this.j;
        if (my6VarArr.length != 0 && (my6Var = my6VarArr[0]) != null) {
            j47Var = my6Var.g.a;
        } else {
            j47Var = null;
        }
        this.d.e(new ql6(this, p, j47Var, (byte) 9));
    }

    public final void r(long j) {
        boolean z;
        my6 my6Var = this.l;
        if (my6Var != null) {
            if (my6Var.m == null) {
                z = true;
            } else {
                z = false;
            }
            u4f.p(z);
            if (my6Var.e) {
                my6Var.a.t(j - my6Var.p);
            }
        }
    }

    public final int s(my6 my6Var) {
        my6[] my6VarArr;
        my6[] my6VarArr2;
        my6Var.getClass();
        if (my6Var == this.l) {
            return 0;
        }
        this.l = my6Var;
        int i = 0;
        while (true) {
            my6Var = my6Var.m;
            if (my6Var == null) {
                break;
            }
            int i2 = 0;
            while (true) {
                my6VarArr = this.j;
                int length = my6VarArr.length;
                my6VarArr2 = this.k;
                if (i2 >= length) {
                    break;
                }
                if (my6Var == my6VarArr[i2]) {
                    my6 my6Var2 = this.i;
                    my6VarArr[i2] = my6Var2;
                    my6VarArr2[i2] = my6Var2;
                    i = 3;
                }
                i2++;
            }
            for (int i3 = 0; i3 < my6VarArr2.length; i3++) {
                if (my6Var == my6VarArr2[i3]) {
                    my6VarArr2[i3] = my6VarArr[i3];
                    i |= 2;
                }
            }
            my6Var.i();
            this.n--;
        }
        my6 my6Var3 = this.l;
        my6Var3.getClass();
        if (my6Var3.m != null) {
            my6Var3.b();
            my6Var3.m = null;
            my6Var3.c();
        }
        q();
        return i;
    }

    public final j47 u(hm8 hm8Var, uzb uzbVar, Object obj, long j, boolean z, boolean z2) {
        long v;
        int b;
        rzb rzbVar = this.a;
        int i = uzbVar.g(obj, rzbVar).c;
        Object obj2 = this.o;
        boolean z3 = false;
        if (obj2 != null && (b = uzbVar.b(obj2)) != -1 && uzbVar.f(b, rzbVar, false).c == i) {
            v = this.p;
        } else {
            my6 my6Var = this.i;
            while (true) {
                if (my6Var != null) {
                    if (my6Var.b.equals(obj)) {
                        v = my6Var.g.a.d;
                        break;
                    }
                    my6Var = my6Var.m;
                } else {
                    my6 my6Var2 = this.i;
                    while (true) {
                        if (my6Var2 != null) {
                            int b2 = uzbVar.b(my6Var2.b);
                            if (b2 != -1 && uzbVar.f(b2, rzbVar, false).c == i) {
                                v = my6Var2.g.a.d;
                                break;
                            }
                            my6Var2 = my6Var2.m;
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
        tzb tzbVar = this.b;
        if (!z && !z2) {
            j47 j47Var = hm8Var.b;
            long j2 = v;
            j47 t = t(uzbVar, obj, j, j2, tzbVar, rzbVar);
            if (j47Var.c() && j47Var.equals(t)) {
                return j47Var;
            }
            uzbVar.g(obj, rzbVar);
            return new j47(obj, j2, rzbVar.b(j));
        }
        Object obj3 = obj;
        long j3 = v;
        uzbVar.g(obj3, rzbVar);
        uzbVar.n(rzbVar.c, tzbVar);
        int b3 = uzbVar.b(obj);
        boolean z4 = false;
        while (b3 >= tzbVar.m) {
            boolean z5 = true;
            uzbVar.f(b3, rzbVar, true);
            if (ga.c.a <= 0) {
                z5 = z3;
            }
            z4 |= z5;
            tzb tzbVar2 = tzbVar;
            if (rzbVar.c(rzbVar.d) != -1) {
                obj3 = rzbVar.b;
                obj3.getClass();
            }
            if (z4 && (!z5 || rzbVar.d != 0)) {
                tzbVar = tzbVar2;
                break;
            }
            b3--;
            z3 = false;
            tzbVar = tzbVar2;
        }
        j47 t2 = t(uzbVar, obj3, j, j3, tzbVar, rzbVar);
        Object obj4 = t2.a;
        int i2 = t2.b;
        if (i2 != -1 && !z) {
            uzbVar.g(obj4, rzbVar);
            ga.c.a(i2).getClass();
            if (0 != j) {
                return new j47(obj4, t2.d, rzbVar.b(j));
            }
        }
        return t2;
    }

    public final long v(Object obj) {
        for (int i = 0; i < this.q.size(); i++) {
            my6 my6Var = (my6) this.q.get(i);
            if (my6Var.b.equals(obj)) {
                return my6Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int w(uzb uzbVar) {
        uzb uzbVar2;
        my6 my6Var;
        my6 my6Var2 = this.i;
        if (my6Var2 == null) {
            return 0;
        }
        int b = uzbVar.b(my6Var2.b);
        while (true) {
            uzbVar2 = uzbVar;
            b = uzbVar2.d(b, this.a, this.b, this.g, this.h);
            while (true) {
                my6Var = my6Var2.m;
                if (my6Var == null || my6Var2.g.g) {
                    break;
                }
                my6Var2 = my6Var;
            }
            if (b == -1 || my6Var == null || uzbVar2.b(my6Var.b) != b) {
                break;
            }
            my6Var2 = my6Var;
            uzbVar = uzbVar2;
        }
        int s = s(my6Var2);
        my6Var2.g = l(uzbVar2, my6Var2.g);
        return s;
    }

    public final int x(uzb uzbVar, long j, long[] jArr, long[] jArr2) {
        long j2;
        int i;
        ny6 b;
        long j3;
        int i2;
        int i3;
        my6 my6Var = null;
        for (my6 my6Var2 = this.i; my6Var2 != null; my6Var2 = my6Var2.m) {
            ny6 ny6Var = my6Var2.g;
            j47 j47Var = ny6Var.a;
            if (my6Var == null) {
                b = l(uzbVar, ny6Var);
                j2 = -9223372036854775807L;
                i = 0;
            } else {
                ny6 e = e(uzbVar, my6Var, j);
                if (e != null) {
                    long j4 = e.b;
                    long j5 = ny6Var.c;
                    j2 = -9223372036854775807L;
                    long j6 = ny6Var.b;
                    i = 0;
                    if (j47Var.equals(e.a)) {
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
                return s(my6Var);
            }
            long j8 = ny6Var.d;
            long j9 = ny6Var.e;
            ny6 a = b.a(j8);
            my6Var2.g = a;
            long j10 = b.e;
            if (j9 != j10) {
                if (j10 == j2) {
                    j3 = Long.MAX_VALUE;
                } else {
                    j3 = j10 + my6Var2.p;
                }
                if (!a.f && m(this.j, jArr, my6Var2, j3)) {
                    i2 = 1;
                } else {
                    i2 = i;
                }
                boolean m = m(this.k, jArr2, my6Var2, j3);
                int s = s(my6Var2);
                if (s != 0) {
                    return s;
                }
                if (i2 != 0 && (j9 != j2 || j47Var.e != -1)) {
                    i3 = 1;
                } else {
                    i3 = i;
                }
                if (m) {
                    return i3 | 2;
                }
                return i3;
            }
            my6Var = my6Var2;
        }
        return 0;
    }
}
