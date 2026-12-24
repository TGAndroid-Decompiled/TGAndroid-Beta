package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class k17 {
    public final uc3 c;
    public final ktb d;
    public final dx3 e;
    public long f;
    public int g;
    public boolean h;
    public i17 i;
    public final i17[] j;
    public final i17[] k;
    public i17 l;
    public i17 m;
    public int n;
    public Object o;
    public long p;
    public final v4c a = new v4c();
    public final x4c b = new x4c();
    public ArrayList q = new ArrayList();

    public k17(uc3 uc3Var, ktb ktbVar, dx3 dx3Var, int i) {
        this.c = uc3Var;
        this.d = ktbVar;
        this.e = dx3Var;
        this.j = new i17[i];
        this.k = new i17[i];
    }

    public static boolean m(i17[] i17VarArr, long[] jArr, i17 i17Var, long j) {
        for (int i = 0; i < i17VarArr.length; i++) {
            i17 i17Var2 = i17VarArr[i];
            if (i17Var2 != null) {
                i17 i17Var3 = i17Var;
                while (true) {
                    i17Var3 = i17Var3.m;
                    if (i17Var3 != null) {
                        if (i17Var3 == i17Var2) {
                            return true;
                        }
                    } else if (i17Var2 == i17Var) {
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

    public static f77 t(y4c y4cVar, Object obj, long j, long j2, x4c x4cVar, v4c v4cVar) {
        y4cVar.g(obj, v4cVar);
        y4cVar.n(v4cVar.c, x4cVar);
        y4cVar.b(obj);
        int i = ha.c.a;
        if (i != 0) {
            if (i == 1) {
                v4cVar.f(0);
            }
            v4cVar.g(0);
        }
        y4cVar.g(obj, v4cVar);
        int c = v4cVar.c(j);
        if (c == -1) {
            return new f77(obj, j2, v4cVar.b(j));
        }
        return new f77(obj, c, v4cVar.e(c), j2, -1);
    }

    public final i17 a() {
        i17 i17Var;
        if (this.i == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            i17[] i17VarArr = this.j;
            if (i2 >= i17VarArr.length) {
                break;
            }
            if (this.i.equals(i17VarArr[i2])) {
                i17VarArr[i2] = this.i.m;
            }
            i2++;
        }
        this.i.getClass();
        while (true) {
            i17[] i17VarArr2 = this.k;
            int length = i17VarArr2.length;
            i17Var = this.i;
            if (i >= length) {
                break;
            }
            if (i17Var.equals(i17VarArr2[i])) {
                i17VarArr2[i] = this.i.m;
            }
            i++;
        }
        i17Var.getClass();
        this.i.i();
        int i3 = this.n - 1;
        this.n = i3;
        if (i3 == 0) {
            this.l = null;
            i17 i17Var2 = this.i;
            this.o = i17Var2.b;
            this.p = i17Var2.g.a.d;
        }
        this.i = this.i.m;
        q();
        return this.i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        i17 i17Var = this.i;
        i17Var.getClass();
        this.o = i17Var.b;
        this.p = i17Var.g.a.d;
        while (i17Var != null) {
            i17Var.i();
            i17Var = i17Var.m;
        }
        this.i = null;
        this.l = null;
        Arrays.fill(this.j, (Object) null);
        Arrays.fill(this.k, (Object) null);
        this.n = 0;
        q();
    }

    public final i17 c() {
        i17 i17Var = this.i;
        while (i17Var != null) {
            for (i17 i17Var2 : this.k) {
                if (i17Var == i17Var2) {
                    return i17Var;
                }
            }
            i17Var = i17Var.m;
        }
        return i17Var;
    }

    public final i17 d() {
        i17 i17Var = this.i;
        while (i17Var != null) {
            for (i17 i17Var2 : this.j) {
                if (i17Var == i17Var2) {
                    return i17Var;
                }
            }
            i17Var = i17Var.m;
        }
        return i17Var;
    }

    public final defpackage.j17 e(defpackage.y4c r22, defpackage.i17 r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k17.e(y4c, i17, long):j17");
    }

    public final i17 f() {
        i17[] i17VarArr = this.j;
        if (i17VarArr.length == 0) {
            return null;
        }
        i17 i17Var = i17VarArr[0];
        for (i17 i17Var2 = this.i; i17Var2 != null; i17Var2 = i17Var2.m) {
            int length = i17VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                } else if (i17Var2 != i17VarArr[i]) {
                    i++;
                } else {
                    i17Var = i17Var2;
                    break;
                }
            }
        }
        return i17Var;
    }

    public final long g(y4c y4cVar, f77 f77Var) {
        Object obj = f77Var.a;
        v4c v4cVar = this.a;
        y4cVar.g(obj, v4cVar);
        if (f77Var.c()) {
            return v4cVar.a(f77Var.b, f77Var.c);
        }
        int i = f77Var.e;
        if (i != -1) {
            v4cVar.d(i);
            return 0L;
        }
        return v4cVar.d;
    }

    public final j17 h(y4c y4cVar, f77 f77Var, long j, long j2, long j3) {
        y4cVar.g(f77Var.a, this.a);
        boolean c = f77Var.c();
        Object obj = f77Var.a;
        if (c) {
            return i(y4cVar, obj, f77Var.b, f77Var.c, j, f77Var.d);
        }
        return j(y4cVar, obj, j2, j3, j, f77Var.d);
    }

    public final j17 i(y4c y4cVar, Object obj, int i, int i2, long j, long j2) {
        f77 f77Var = new f77(obj, i, i2, j2, -1);
        v4c v4cVar = this.a;
        long a = y4cVar.g(obj, v4cVar).a(i, i2);
        if (i2 == v4cVar.e(i)) {
            ha haVar = ha.c;
        }
        v4cVar.g(i);
        long j3 = 0;
        if (a != -9223372036854775807L && 0 >= a) {
            j3 = Math.max(0L, a - 1);
        }
        return new j17(f77Var, j3, -9223372036854775807L, j, a, false, false, false, false);
    }

    public final j17 j(y4c y4cVar, Object obj, long j, long j2, long j3, long j4) {
        boolean z;
        long j5;
        v4c v4cVar = this.a;
        y4cVar.g(obj, v4cVar);
        int b = v4cVar.b(j);
        if (b != -1) {
            v4cVar.g(b);
            v4cVar.g(b);
        }
        f77 f77Var = new f77(obj, j4, b);
        if (!f77Var.c() && b == -1) {
            z = true;
        } else {
            z = false;
        }
        boolean o = o(y4cVar, f77Var);
        boolean n = n(y4cVar, f77Var, z);
        long g = g(y4cVar, f77Var);
        if (g != -9223372036854775807L && j >= g) {
            j5 = Math.max(0L, g - 1);
        } else {
            j5 = j;
        }
        return new j17(f77Var, j5, j2, j3, g, false, z, o, n);
    }

    public final i17 k(int i) {
        return this.k[i];
    }

    public final j17 l(y4c y4cVar, j17 j17Var) {
        boolean z;
        f77 f77Var = j17Var.a;
        int i = f77Var.e;
        if (!f77Var.c() && i == -1) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = z;
        boolean o = o(y4cVar, f77Var);
        boolean n = n(y4cVar, f77Var, z2);
        long g = g(y4cVar, f77Var);
        Object obj = f77Var.a;
        v4c v4cVar = this.a;
        y4cVar.g(obj, v4cVar);
        if (f77Var.c()) {
            v4cVar.g(f77Var.b);
        } else if (i != -1) {
            v4cVar.g(i);
        }
        return new j17(f77Var, j17Var.b, j17Var.c, j17Var.d, g, false, z2, o, n);
    }

    public final boolean n(y4c y4cVar, f77 f77Var, boolean z) {
        int b = y4cVar.b(f77Var.a);
        v4c v4cVar = this.a;
        int i = y4cVar.f(b, v4cVar, false).c;
        x4c x4cVar = this.b;
        if (y4cVar.m(i, x4cVar, 0L).h || y4cVar.d(b, v4cVar, x4cVar, this.g, this.h) != -1 || !z) {
            return false;
        }
        return true;
    }

    public final boolean o(y4c y4cVar, f77 f77Var) {
        boolean z;
        if (!f77Var.c() && f77Var.e == -1) {
            z = true;
        } else {
            z = false;
        }
        Object obj = f77Var.a;
        if (z) {
            if (y4cVar.m(y4cVar.g(obj, this.a).c, this.b, 0L).n == y4cVar.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        i17 i17Var = this.m;
        if (i17Var == null || i17Var.h()) {
            this.m = null;
            for (int i = 0; i < this.q.size(); i++) {
                i17 i17Var2 = (i17) this.q.get(i);
                if (!i17Var2.h()) {
                    this.m = i17Var2;
                    return;
                }
            }
        }
    }

    public final void q() {
        f77 f77Var;
        i17 i17Var;
        iv5 p = lv5.p();
        for (i17 i17Var2 = this.i; i17Var2 != null; i17Var2 = i17Var2.m) {
            p.c(i17Var2.g.a);
        }
        i17[] i17VarArr = this.j;
        if (i17VarArr.length != 0 && (i17Var = i17VarArr[0]) != null) {
            f77Var = i17Var.g.a;
        } else {
            f77Var = null;
        }
        this.d.e(new vn6(this, p, f77Var, (byte) 13));
    }

    public final void r(long j) {
        boolean z;
        i17 i17Var = this.l;
        if (i17Var != null) {
            if (i17Var.m == null) {
                z = true;
            } else {
                z = false;
            }
            uaf.p(z);
            if (i17Var.e) {
                i17Var.a.w(j - i17Var.p);
            }
        }
    }

    public final int s(i17 i17Var) {
        i17[] i17VarArr;
        i17[] i17VarArr2;
        i17Var.getClass();
        if (i17Var == this.l) {
            return 0;
        }
        this.l = i17Var;
        int i = 0;
        while (true) {
            i17Var = i17Var.m;
            if (i17Var == null) {
                break;
            }
            int i2 = 0;
            while (true) {
                i17VarArr = this.j;
                int length = i17VarArr.length;
                i17VarArr2 = this.k;
                if (i2 >= length) {
                    break;
                }
                if (i17Var == i17VarArr[i2]) {
                    i17 i17Var2 = this.i;
                    i17VarArr[i2] = i17Var2;
                    i17VarArr2[i2] = i17Var2;
                    i = 3;
                }
                i2++;
            }
            for (int i3 = 0; i3 < i17VarArr2.length; i3++) {
                if (i17Var == i17VarArr2[i3]) {
                    i17VarArr2[i3] = i17VarArr[i3];
                    i |= 2;
                }
            }
            i17Var.i();
            this.n--;
        }
        i17 i17Var3 = this.l;
        i17Var3.getClass();
        if (i17Var3.m != null) {
            i17Var3.b();
            i17Var3.m = null;
            i17Var3.c();
        }
        q();
        return i;
    }

    public final f77 u(aq8 aq8Var, y4c y4cVar, Object obj, long j, boolean z, boolean z2) {
        long v;
        int b;
        v4c v4cVar = this.a;
        int i = y4cVar.g(obj, v4cVar).c;
        Object obj2 = this.o;
        boolean z3 = false;
        if (obj2 != null && (b = y4cVar.b(obj2)) != -1 && y4cVar.f(b, v4cVar, false).c == i) {
            v = this.p;
        } else {
            i17 i17Var = this.i;
            while (true) {
                if (i17Var != null) {
                    if (i17Var.b.equals(obj)) {
                        v = i17Var.g.a.d;
                        break;
                    }
                    i17Var = i17Var.m;
                } else {
                    i17 i17Var2 = this.i;
                    while (true) {
                        if (i17Var2 != null) {
                            int b2 = y4cVar.b(i17Var2.b);
                            if (b2 != -1 && y4cVar.f(b2, v4cVar, false).c == i) {
                                v = i17Var2.g.a.d;
                                break;
                            }
                            i17Var2 = i17Var2.m;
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
        x4c x4cVar = this.b;
        if (!z && !z2) {
            f77 f77Var = aq8Var.b;
            long j2 = v;
            f77 t = t(y4cVar, obj, j, j2, x4cVar, v4cVar);
            if (f77Var.c() && f77Var.equals(t)) {
                return f77Var;
            }
            y4cVar.g(obj, v4cVar);
            return new f77(obj, j2, v4cVar.b(j));
        }
        Object obj3 = obj;
        long j3 = v;
        y4cVar.g(obj3, v4cVar);
        y4cVar.n(v4cVar.c, x4cVar);
        int b3 = y4cVar.b(obj);
        boolean z4 = false;
        while (b3 >= x4cVar.m) {
            boolean z5 = true;
            y4cVar.f(b3, v4cVar, true);
            if (ha.c.a <= 0) {
                z5 = z3;
            }
            z4 |= z5;
            x4c x4cVar2 = x4cVar;
            if (v4cVar.c(v4cVar.d) != -1) {
                obj3 = v4cVar.b;
                obj3.getClass();
            }
            if (z4 && (!z5 || v4cVar.d != 0)) {
                x4cVar = x4cVar2;
                break;
            }
            b3--;
            z3 = false;
            x4cVar = x4cVar2;
        }
        f77 t2 = t(y4cVar, obj3, j, j3, x4cVar, v4cVar);
        Object obj4 = t2.a;
        int i2 = t2.b;
        if (i2 != -1 && !z) {
            y4cVar.g(obj4, v4cVar);
            ha.c.a(i2).getClass();
            if (0 != j) {
                return new f77(obj4, t2.d, v4cVar.b(j));
            }
        }
        return t2;
    }

    public final long v(Object obj) {
        for (int i = 0; i < this.q.size(); i++) {
            i17 i17Var = (i17) this.q.get(i);
            if (i17Var.b.equals(obj)) {
                return i17Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int w(y4c y4cVar) {
        y4c y4cVar2;
        i17 i17Var;
        i17 i17Var2 = this.i;
        if (i17Var2 == null) {
            return 0;
        }
        int b = y4cVar.b(i17Var2.b);
        while (true) {
            y4cVar2 = y4cVar;
            b = y4cVar2.d(b, this.a, this.b, this.g, this.h);
            while (true) {
                i17Var = i17Var2.m;
                if (i17Var == null || i17Var2.g.g) {
                    break;
                }
                i17Var2 = i17Var;
            }
            if (b == -1 || i17Var == null || y4cVar2.b(i17Var.b) != b) {
                break;
            }
            i17Var2 = i17Var;
            y4cVar = y4cVar2;
        }
        int s = s(i17Var2);
        i17Var2.g = l(y4cVar2, i17Var2.g);
        return s;
    }

    public final int x(y4c y4cVar, long j, long[] jArr, long[] jArr2) {
        long j2;
        int i;
        j17 b;
        long j3;
        int i2;
        int i3;
        i17 i17Var = null;
        for (i17 i17Var2 = this.i; i17Var2 != null; i17Var2 = i17Var2.m) {
            j17 j17Var = i17Var2.g;
            f77 f77Var = j17Var.a;
            if (i17Var == null) {
                b = l(y4cVar, j17Var);
                j2 = -9223372036854775807L;
                i = 0;
            } else {
                j17 e = e(y4cVar, i17Var, j);
                if (e != null) {
                    long j4 = e.b;
                    long j5 = j17Var.c;
                    j2 = -9223372036854775807L;
                    long j6 = j17Var.b;
                    i = 0;
                    if (f77Var.equals(e.a)) {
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
                return s(i17Var);
            }
            long j8 = j17Var.d;
            long j9 = j17Var.e;
            j17 a = b.a(j8);
            i17Var2.g = a;
            long j10 = b.e;
            if (j9 != j10) {
                if (j10 == j2) {
                    j3 = Long.MAX_VALUE;
                } else {
                    j3 = j10 + i17Var2.p;
                }
                if (!a.f && m(this.j, jArr, i17Var2, j3)) {
                    i2 = 1;
                } else {
                    i2 = i;
                }
                boolean m = m(this.k, jArr2, i17Var2, j3);
                int s = s(i17Var2);
                if (s != 0) {
                    return s;
                }
                if (i2 != 0 && (j9 != j2 || f77Var.e != -1)) {
                    i3 = 1;
                } else {
                    i3 = i;
                }
                if (m) {
                    return i3 | 2;
                }
                return i3;
            }
            i17Var = i17Var2;
        }
        return 0;
    }
}
