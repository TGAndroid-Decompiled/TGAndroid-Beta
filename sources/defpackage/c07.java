package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class c07 {
    public final zc3 c;
    public final rqb d;
    public final ex3 e;
    public long f;
    public int g;
    public boolean h;
    public a07 i;
    public final a07[] j;
    public final a07[] k;
    public a07 l;
    public a07 m;
    public int n;
    public Object o;
    public long p;
    public final x1c a = new x1c();
    public final z1c b = new z1c();
    public ArrayList q = new ArrayList();

    public c07(zc3 zc3Var, rqb rqbVar, ex3 ex3Var, int i) {
        this.c = zc3Var;
        this.d = rqbVar;
        this.e = ex3Var;
        this.j = new a07[i];
        this.k = new a07[i];
    }

    public static boolean m(a07[] a07VarArr, long[] jArr, a07 a07Var, long j) {
        for (int i = 0; i < a07VarArr.length; i++) {
            a07 a07Var2 = a07VarArr[i];
            if (a07Var2 != null) {
                a07 a07Var3 = a07Var;
                while (true) {
                    a07Var3 = a07Var3.m;
                    if (a07Var3 != null) {
                        if (a07Var3 == a07Var2) {
                            return true;
                        }
                    } else if (a07Var2 == a07Var) {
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

    public static w57 t(a2c a2cVar, Object obj, long j, long j2, z1c z1cVar, x1c x1cVar) {
        a2cVar.g(obj, x1cVar);
        a2cVar.n(x1cVar.c, z1cVar);
        a2cVar.b(obj);
        int i = ha.c.a;
        if (i != 0) {
            if (i == 1) {
                x1cVar.f(0);
            }
            x1cVar.g(0);
        }
        a2cVar.g(obj, x1cVar);
        int c = x1cVar.c(j);
        if (c == -1) {
            return new w57(obj, j2, x1cVar.b(j));
        }
        return new w57(obj, c, x1cVar.e(c), j2, -1);
    }

    public final a07 a() {
        a07 a07Var;
        if (this.i == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            a07[] a07VarArr = this.j;
            if (i2 >= a07VarArr.length) {
                break;
            }
            if (this.i.equals(a07VarArr[i2])) {
                a07VarArr[i2] = this.i.m;
            }
            i2++;
        }
        this.i.getClass();
        while (true) {
            a07[] a07VarArr2 = this.k;
            int length = a07VarArr2.length;
            a07Var = this.i;
            if (i >= length) {
                break;
            }
            if (a07Var.equals(a07VarArr2[i])) {
                a07VarArr2[i] = this.i.m;
            }
            i++;
        }
        a07Var.getClass();
        this.i.i();
        int i3 = this.n - 1;
        this.n = i3;
        if (i3 == 0) {
            this.l = null;
            a07 a07Var2 = this.i;
            this.o = a07Var2.b;
            this.p = a07Var2.g.a.d;
        }
        this.i = this.i.m;
        q();
        return this.i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        a07 a07Var = this.i;
        a07Var.getClass();
        this.o = a07Var.b;
        this.p = a07Var.g.a.d;
        while (a07Var != null) {
            a07Var.i();
            a07Var = a07Var.m;
        }
        this.i = null;
        this.l = null;
        Arrays.fill(this.j, (Object) null);
        Arrays.fill(this.k, (Object) null);
        this.n = 0;
        q();
    }

    public final a07 c() {
        a07 a07Var = this.i;
        while (a07Var != null) {
            for (a07 a07Var2 : this.k) {
                if (a07Var == a07Var2) {
                    return a07Var;
                }
            }
            a07Var = a07Var.m;
        }
        return a07Var;
    }

    public final a07 d() {
        a07 a07Var = this.i;
        while (a07Var != null) {
            for (a07 a07Var2 : this.j) {
                if (a07Var == a07Var2) {
                    return a07Var;
                }
            }
            a07Var = a07Var.m;
        }
        return a07Var;
    }

    public final defpackage.b07 e(defpackage.a2c r22, defpackage.a07 r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c07.e(a2c, a07, long):b07");
    }

    public final a07 f() {
        a07[] a07VarArr = this.j;
        if (a07VarArr.length == 0) {
            return null;
        }
        a07 a07Var = a07VarArr[0];
        for (a07 a07Var2 = this.i; a07Var2 != null; a07Var2 = a07Var2.m) {
            int length = a07VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                } else if (a07Var2 != a07VarArr[i]) {
                    i++;
                } else {
                    a07Var = a07Var2;
                    break;
                }
            }
        }
        return a07Var;
    }

    public final long g(a2c a2cVar, w57 w57Var) {
        Object obj = w57Var.a;
        x1c x1cVar = this.a;
        a2cVar.g(obj, x1cVar);
        if (w57Var.c()) {
            return x1cVar.a(w57Var.b, w57Var.c);
        }
        int i = w57Var.e;
        if (i != -1) {
            x1cVar.d(i);
            return 0L;
        }
        return x1cVar.d;
    }

    public final b07 h(a2c a2cVar, w57 w57Var, long j, long j2, long j3) {
        a2cVar.g(w57Var.a, this.a);
        boolean c = w57Var.c();
        Object obj = w57Var.a;
        if (c) {
            return i(a2cVar, obj, w57Var.b, w57Var.c, j, w57Var.d);
        }
        return j(a2cVar, obj, j2, j3, j, w57Var.d);
    }

    public final b07 i(a2c a2cVar, Object obj, int i, int i2, long j, long j2) {
        w57 w57Var = new w57(obj, i, i2, j2, -1);
        x1c x1cVar = this.a;
        long a = a2cVar.g(obj, x1cVar).a(i, i2);
        if (i2 == x1cVar.e(i)) {
            ha haVar = ha.c;
        }
        x1cVar.g(i);
        long j3 = 0;
        if (a != -9223372036854775807L && 0 >= a) {
            j3 = Math.max(0L, a - 1);
        }
        return new b07(w57Var, j3, -9223372036854775807L, j, a, false, false, false, false);
    }

    public final b07 j(a2c a2cVar, Object obj, long j, long j2, long j3, long j4) {
        boolean z;
        long j5;
        x1c x1cVar = this.a;
        a2cVar.g(obj, x1cVar);
        int b = x1cVar.b(j);
        if (b != -1) {
            x1cVar.g(b);
            x1cVar.g(b);
        }
        w57 w57Var = new w57(obj, j4, b);
        if (!w57Var.c() && b == -1) {
            z = true;
        } else {
            z = false;
        }
        boolean o = o(a2cVar, w57Var);
        boolean n = n(a2cVar, w57Var, z);
        long g = g(a2cVar, w57Var);
        if (g != -9223372036854775807L && j >= g) {
            j5 = Math.max(0L, g - 1);
        } else {
            j5 = j;
        }
        return new b07(w57Var, j5, j2, j3, g, false, z, o, n);
    }

    public final a07 k(int i) {
        return this.k[i];
    }

    public final b07 l(a2c a2cVar, b07 b07Var) {
        boolean z;
        w57 w57Var = b07Var.a;
        int i = w57Var.e;
        if (!w57Var.c() && i == -1) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = z;
        boolean o = o(a2cVar, w57Var);
        boolean n = n(a2cVar, w57Var, z2);
        long g = g(a2cVar, w57Var);
        Object obj = w57Var.a;
        x1c x1cVar = this.a;
        a2cVar.g(obj, x1cVar);
        if (w57Var.c()) {
            x1cVar.g(w57Var.b);
        } else if (i != -1) {
            x1cVar.g(i);
        }
        return new b07(w57Var, b07Var.b, b07Var.c, b07Var.d, g, false, z2, o, n);
    }

    public final boolean n(a2c a2cVar, w57 w57Var, boolean z) {
        int b = a2cVar.b(w57Var.a);
        x1c x1cVar = this.a;
        int i = a2cVar.f(b, x1cVar, false).c;
        z1c z1cVar = this.b;
        if (a2cVar.m(i, z1cVar, 0L).h || a2cVar.d(b, x1cVar, z1cVar, this.g, this.h) != -1 || !z) {
            return false;
        }
        return true;
    }

    public final boolean o(a2c a2cVar, w57 w57Var) {
        boolean z;
        if (!w57Var.c() && w57Var.e == -1) {
            z = true;
        } else {
            z = false;
        }
        Object obj = w57Var.a;
        if (z) {
            if (a2cVar.m(a2cVar.g(obj, this.a).c, this.b, 0L).n == a2cVar.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        a07 a07Var = this.m;
        if (a07Var == null || a07Var.h()) {
            this.m = null;
            for (int i = 0; i < this.q.size(); i++) {
                a07 a07Var2 = (a07) this.q.get(i);
                if (!a07Var2.h()) {
                    this.m = a07Var2;
                    return;
                }
            }
        }
    }

    public final void q() {
        w57 w57Var;
        a07 a07Var;
        tu5 p = wu5.p();
        for (a07 a07Var2 = this.i; a07Var2 != null; a07Var2 = a07Var2.m) {
            p.c(a07Var2.g.a);
        }
        a07[] a07VarArr = this.j;
        if (a07VarArr.length != 0 && (a07Var = a07VarArr[0]) != null) {
            w57Var = a07Var.g.a;
        } else {
            w57Var = null;
        }
        this.d.e(new rn6(this, p, w57Var, (byte) 10));
    }

    public final void r(long j) {
        boolean z;
        a07 a07Var = this.l;
        if (a07Var != null) {
            if (a07Var.m == null) {
                z = true;
            } else {
                z = false;
            }
            a7f.p(z);
            if (a07Var.e) {
                a07Var.a.w(j - a07Var.p);
            }
        }
    }

    public final int s(a07 a07Var) {
        a07[] a07VarArr;
        a07[] a07VarArr2;
        a07Var.getClass();
        if (a07Var == this.l) {
            return 0;
        }
        this.l = a07Var;
        int i = 0;
        while (true) {
            a07Var = a07Var.m;
            if (a07Var == null) {
                break;
            }
            int i2 = 0;
            while (true) {
                a07VarArr = this.j;
                int length = a07VarArr.length;
                a07VarArr2 = this.k;
                if (i2 >= length) {
                    break;
                }
                if (a07Var == a07VarArr[i2]) {
                    a07 a07Var2 = this.i;
                    a07VarArr[i2] = a07Var2;
                    a07VarArr2[i2] = a07Var2;
                    i = 3;
                }
                i2++;
            }
            for (int i3 = 0; i3 < a07VarArr2.length; i3++) {
                if (a07Var == a07VarArr2[i3]) {
                    a07VarArr2[i3] = a07VarArr[i3];
                    i |= 2;
                }
            }
            a07Var.i();
            this.n--;
        }
        a07 a07Var3 = this.l;
        a07Var3.getClass();
        if (a07Var3.m != null) {
            a07Var3.b();
            a07Var3.m = null;
            a07Var3.c();
        }
        q();
        return i;
    }

    public final w57 u(eo8 eo8Var, a2c a2cVar, Object obj, long j, boolean z, boolean z2) {
        long v;
        int b;
        x1c x1cVar = this.a;
        int i = a2cVar.g(obj, x1cVar).c;
        Object obj2 = this.o;
        boolean z3 = false;
        if (obj2 != null && (b = a2cVar.b(obj2)) != -1 && a2cVar.f(b, x1cVar, false).c == i) {
            v = this.p;
        } else {
            a07 a07Var = this.i;
            while (true) {
                if (a07Var != null) {
                    if (a07Var.b.equals(obj)) {
                        v = a07Var.g.a.d;
                        break;
                    }
                    a07Var = a07Var.m;
                } else {
                    a07 a07Var2 = this.i;
                    while (true) {
                        if (a07Var2 != null) {
                            int b2 = a2cVar.b(a07Var2.b);
                            if (b2 != -1 && a2cVar.f(b2, x1cVar, false).c == i) {
                                v = a07Var2.g.a.d;
                                break;
                            }
                            a07Var2 = a07Var2.m;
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
        z1c z1cVar = this.b;
        if (!z && !z2) {
            w57 w57Var = eo8Var.b;
            long j2 = v;
            w57 t = t(a2cVar, obj, j, j2, z1cVar, x1cVar);
            if (w57Var.c() && w57Var.equals(t)) {
                return w57Var;
            }
            a2cVar.g(obj, x1cVar);
            return new w57(obj, j2, x1cVar.b(j));
        }
        Object obj3 = obj;
        long j3 = v;
        a2cVar.g(obj3, x1cVar);
        a2cVar.n(x1cVar.c, z1cVar);
        int b3 = a2cVar.b(obj);
        boolean z4 = false;
        while (b3 >= z1cVar.m) {
            boolean z5 = true;
            a2cVar.f(b3, x1cVar, true);
            if (ha.c.a <= 0) {
                z5 = z3;
            }
            z4 |= z5;
            z1c z1cVar2 = z1cVar;
            if (x1cVar.c(x1cVar.d) != -1) {
                obj3 = x1cVar.b;
                obj3.getClass();
            }
            if (z4 && (!z5 || x1cVar.d != 0)) {
                z1cVar = z1cVar2;
                break;
            }
            b3--;
            z3 = false;
            z1cVar = z1cVar2;
        }
        w57 t2 = t(a2cVar, obj3, j, j3, z1cVar, x1cVar);
        Object obj4 = t2.a;
        int i2 = t2.b;
        if (i2 != -1 && !z) {
            a2cVar.g(obj4, x1cVar);
            ha.c.a(i2).getClass();
            if (0 != j) {
                return new w57(obj4, t2.d, x1cVar.b(j));
            }
        }
        return t2;
    }

    public final long v(Object obj) {
        for (int i = 0; i < this.q.size(); i++) {
            a07 a07Var = (a07) this.q.get(i);
            if (a07Var.b.equals(obj)) {
                return a07Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int w(a2c a2cVar) {
        a2c a2cVar2;
        a07 a07Var;
        a07 a07Var2 = this.i;
        if (a07Var2 == null) {
            return 0;
        }
        int b = a2cVar.b(a07Var2.b);
        while (true) {
            a2cVar2 = a2cVar;
            b = a2cVar2.d(b, this.a, this.b, this.g, this.h);
            while (true) {
                a07Var = a07Var2.m;
                if (a07Var == null || a07Var2.g.g) {
                    break;
                }
                a07Var2 = a07Var;
            }
            if (b == -1 || a07Var == null || a2cVar2.b(a07Var.b) != b) {
                break;
            }
            a07Var2 = a07Var;
            a2cVar = a2cVar2;
        }
        int s = s(a07Var2);
        a07Var2.g = l(a2cVar2, a07Var2.g);
        return s;
    }

    public final int x(a2c a2cVar, long j, long[] jArr, long[] jArr2) {
        long j2;
        int i;
        b07 b;
        long j3;
        int i2;
        int i3;
        a07 a07Var = null;
        for (a07 a07Var2 = this.i; a07Var2 != null; a07Var2 = a07Var2.m) {
            b07 b07Var = a07Var2.g;
            w57 w57Var = b07Var.a;
            if (a07Var == null) {
                b = l(a2cVar, b07Var);
                j2 = -9223372036854775807L;
                i = 0;
            } else {
                b07 e = e(a2cVar, a07Var, j);
                if (e != null) {
                    long j4 = e.b;
                    long j5 = b07Var.c;
                    j2 = -9223372036854775807L;
                    long j6 = b07Var.b;
                    i = 0;
                    if (w57Var.equals(e.a)) {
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
                return s(a07Var);
            }
            long j8 = b07Var.d;
            long j9 = b07Var.e;
            b07 a = b.a(j8);
            a07Var2.g = a;
            long j10 = b.e;
            if (j9 != j10) {
                if (j10 == j2) {
                    j3 = Long.MAX_VALUE;
                } else {
                    j3 = j10 + a07Var2.p;
                }
                if (!a.f && m(this.j, jArr, a07Var2, j3)) {
                    i2 = 1;
                } else {
                    i2 = i;
                }
                boolean m = m(this.k, jArr2, a07Var2, j3);
                int s = s(a07Var2);
                if (s != 0) {
                    return s;
                }
                if (i2 != 0 && (j9 != j2 || w57Var.e != -1)) {
                    i3 = 1;
                } else {
                    i3 = i;
                }
                if (m) {
                    return i3 | 2;
                }
                return i3;
            }
            a07Var = a07Var2;
        }
        return 0;
    }
}
