package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class ex6 {
    public final kb3 c;
    public final wlb d;
    public final ov3 e;
    public long f;
    public int g;
    public boolean h;
    public cx6 i;
    public final cx6[] j;
    public final cx6[] k;
    public cx6 l;
    public cx6 m;
    public int n;
    public Object o;
    public long p;
    public final wwb a = new wwb();
    public final ywb b = new ywb();
    public ArrayList q = new ArrayList();

    public ex6(kb3 kb3Var, wlb wlbVar, ov3 ov3Var, int i) {
        this.c = kb3Var;
        this.d = wlbVar;
        this.e = ov3Var;
        this.j = new cx6[i];
        this.k = new cx6[i];
    }

    public static boolean m(cx6[] cx6VarArr, long[] jArr, cx6 cx6Var, long j) {
        for (int i = 0; i < cx6VarArr.length; i++) {
            cx6 cx6Var2 = cx6VarArr[i];
            if (cx6Var2 != null) {
                cx6 cx6Var3 = cx6Var;
                while (true) {
                    cx6Var3 = cx6Var3.m;
                    if (cx6Var3 != null) {
                        if (cx6Var3 == cx6Var2) {
                            return true;
                        }
                    } else if (cx6Var2 == cx6Var) {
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

    public static y27 t(zwb zwbVar, Object obj, long j, long j2, ywb ywbVar, wwb wwbVar) {
        zwbVar.g(obj, wwbVar);
        zwbVar.n(wwbVar.c, ywbVar);
        zwbVar.b(obj);
        int i = da.c.a;
        if (i != 0) {
            if (i == 1) {
                wwbVar.f(0);
            }
            wwbVar.g(0);
        }
        zwbVar.g(obj, wwbVar);
        int c = wwbVar.c(j);
        if (c == -1) {
            return new y27(obj, j2, wwbVar.b(j));
        }
        return new y27(obj, c, wwbVar.e(c), j2, -1);
    }

    public final cx6 a() {
        cx6 cx6Var;
        if (this.i == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            cx6[] cx6VarArr = this.j;
            if (i2 >= cx6VarArr.length) {
                break;
            }
            if (this.i.equals(cx6VarArr[i2])) {
                cx6VarArr[i2] = this.i.m;
            }
            i2++;
        }
        this.i.getClass();
        while (true) {
            cx6[] cx6VarArr2 = this.k;
            int length = cx6VarArr2.length;
            cx6Var = this.i;
            if (i >= length) {
                break;
            }
            if (cx6Var.equals(cx6VarArr2[i])) {
                cx6VarArr2[i] = this.i.m;
            }
            i++;
        }
        cx6Var.getClass();
        this.i.i();
        int i3 = this.n - 1;
        this.n = i3;
        if (i3 == 0) {
            this.l = null;
            cx6 cx6Var2 = this.i;
            this.o = cx6Var2.b;
            this.p = cx6Var2.g.a.d;
        }
        this.i = this.i.m;
        q();
        return this.i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        cx6 cx6Var = this.i;
        cx6Var.getClass();
        this.o = cx6Var.b;
        this.p = cx6Var.g.a.d;
        while (cx6Var != null) {
            cx6Var.i();
            cx6Var = cx6Var.m;
        }
        this.i = null;
        this.l = null;
        Arrays.fill(this.j, (Object) null);
        Arrays.fill(this.k, (Object) null);
        this.n = 0;
        q();
    }

    public final cx6 c() {
        cx6 cx6Var = this.i;
        while (cx6Var != null) {
            for (cx6 cx6Var2 : this.k) {
                if (cx6Var == cx6Var2) {
                    return cx6Var;
                }
            }
            cx6Var = cx6Var.m;
        }
        return cx6Var;
    }

    public final cx6 d() {
        cx6 cx6Var = this.i;
        while (cx6Var != null) {
            for (cx6 cx6Var2 : this.j) {
                if (cx6Var == cx6Var2) {
                    return cx6Var;
                }
            }
            cx6Var = cx6Var.m;
        }
        return cx6Var;
    }

    public final defpackage.dx6 e(defpackage.zwb r22, defpackage.cx6 r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ex6.e(zwb, cx6, long):dx6");
    }

    public final cx6 f() {
        cx6[] cx6VarArr = this.j;
        if (cx6VarArr.length == 0) {
            return null;
        }
        cx6 cx6Var = cx6VarArr[0];
        for (cx6 cx6Var2 = this.i; cx6Var2 != null; cx6Var2 = cx6Var2.m) {
            int length = cx6VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                } else if (cx6Var2 != cx6VarArr[i]) {
                    i++;
                } else {
                    cx6Var = cx6Var2;
                    break;
                }
            }
        }
        return cx6Var;
    }

    public final long g(zwb zwbVar, y27 y27Var) {
        Object obj = y27Var.a;
        wwb wwbVar = this.a;
        zwbVar.g(obj, wwbVar);
        if (y27Var.c()) {
            return wwbVar.a(y27Var.b, y27Var.c);
        }
        int i = y27Var.e;
        if (i != -1) {
            wwbVar.d(i);
            return 0L;
        }
        return wwbVar.d;
    }

    public final dx6 h(zwb zwbVar, y27 y27Var, long j, long j2, long j3) {
        zwbVar.g(y27Var.a, this.a);
        boolean c = y27Var.c();
        Object obj = y27Var.a;
        if (c) {
            return i(zwbVar, obj, y27Var.b, y27Var.c, j, y27Var.d);
        }
        return j(zwbVar, obj, j2, j3, j, y27Var.d);
    }

    public final dx6 i(zwb zwbVar, Object obj, int i, int i2, long j, long j2) {
        y27 y27Var = new y27(obj, i, i2, j2, -1);
        wwb wwbVar = this.a;
        long a = zwbVar.g(obj, wwbVar).a(i, i2);
        if (i2 == wwbVar.e(i)) {
            da daVar = da.c;
        }
        wwbVar.g(i);
        long j3 = 0;
        if (a != -9223372036854775807L && 0 >= a) {
            j3 = Math.max(0L, a - 1);
        }
        return new dx6(y27Var, j3, -9223372036854775807L, j, a, false, false, false, false);
    }

    public final dx6 j(zwb zwbVar, Object obj, long j, long j2, long j3, long j4) {
        boolean z;
        long j5;
        wwb wwbVar = this.a;
        zwbVar.g(obj, wwbVar);
        int b = wwbVar.b(j);
        if (b != -1) {
            wwbVar.g(b);
            wwbVar.g(b);
        }
        y27 y27Var = new y27(obj, j4, b);
        if (!y27Var.c() && b == -1) {
            z = true;
        } else {
            z = false;
        }
        boolean o = o(zwbVar, y27Var);
        boolean n = n(zwbVar, y27Var, z);
        long g = g(zwbVar, y27Var);
        if (g != -9223372036854775807L && j >= g) {
            j5 = Math.max(0L, g - 1);
        } else {
            j5 = j;
        }
        return new dx6(y27Var, j5, j2, j3, g, false, z, o, n);
    }

    public final cx6 k(int i) {
        return this.k[i];
    }

    public final dx6 l(zwb zwbVar, dx6 dx6Var) {
        boolean z;
        y27 y27Var = dx6Var.a;
        int i = y27Var.e;
        if (!y27Var.c() && i == -1) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = z;
        boolean o = o(zwbVar, y27Var);
        boolean n = n(zwbVar, y27Var, z2);
        long g = g(zwbVar, y27Var);
        Object obj = y27Var.a;
        wwb wwbVar = this.a;
        zwbVar.g(obj, wwbVar);
        if (y27Var.c()) {
            wwbVar.g(y27Var.b);
        } else if (i != -1) {
            wwbVar.g(i);
        }
        return new dx6(y27Var, dx6Var.b, dx6Var.c, dx6Var.d, g, false, z2, o, n);
    }

    public final boolean n(zwb zwbVar, y27 y27Var, boolean z) {
        int b = zwbVar.b(y27Var.a);
        wwb wwbVar = this.a;
        int i = zwbVar.f(b, wwbVar, false).c;
        ywb ywbVar = this.b;
        if (zwbVar.m(i, ywbVar, 0L).h || zwbVar.d(b, wwbVar, ywbVar, this.g, this.h) != -1 || !z) {
            return false;
        }
        return true;
    }

    public final boolean o(zwb zwbVar, y27 y27Var) {
        boolean z;
        if (!y27Var.c() && y27Var.e == -1) {
            z = true;
        } else {
            z = false;
        }
        Object obj = y27Var.a;
        if (z) {
            if (zwbVar.m(zwbVar.g(obj, this.a).c, this.b, 0L).n == zwbVar.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        cx6 cx6Var = this.m;
        if (cx6Var == null || cx6Var.h()) {
            this.m = null;
            for (int i = 0; i < this.q.size(); i++) {
                cx6 cx6Var2 = (cx6) this.q.get(i);
                if (!cx6Var2.h()) {
                    this.m = cx6Var2;
                    return;
                }
            }
        }
    }

    public final void q() {
        y27 y27Var;
        cx6 cx6Var;
        lr5 p = or5.p();
        for (cx6 cx6Var2 = this.i; cx6Var2 != null; cx6Var2 = cx6Var2.m) {
            p.c(cx6Var2.g.a);
        }
        cx6[] cx6VarArr = this.j;
        if (cx6VarArr.length != 0 && (cx6Var = cx6VarArr[0]) != null) {
            y27Var = cx6Var.g.a;
        } else {
            y27Var = null;
        }
        this.d.e(new ok6(this, p, y27Var, (byte) 8));
    }

    public final void r(long j) {
        boolean z;
        cx6 cx6Var = this.l;
        if (cx6Var != null) {
            if (cx6Var.m == null) {
                z = true;
            } else {
                z = false;
            }
            u1f.p(z);
            if (cx6Var.e) {
                cx6Var.a.t(j - cx6Var.p);
            }
        }
    }

    public final int s(cx6 cx6Var) {
        cx6[] cx6VarArr;
        cx6[] cx6VarArr2;
        cx6Var.getClass();
        if (cx6Var == this.l) {
            return 0;
        }
        this.l = cx6Var;
        int i = 0;
        while (true) {
            cx6Var = cx6Var.m;
            if (cx6Var == null) {
                break;
            }
            int i2 = 0;
            while (true) {
                cx6VarArr = this.j;
                int length = cx6VarArr.length;
                cx6VarArr2 = this.k;
                if (i2 >= length) {
                    break;
                }
                if (cx6Var == cx6VarArr[i2]) {
                    cx6 cx6Var2 = this.i;
                    cx6VarArr[i2] = cx6Var2;
                    cx6VarArr2[i2] = cx6Var2;
                    i = 3;
                }
                i2++;
            }
            for (int i3 = 0; i3 < cx6VarArr2.length; i3++) {
                if (cx6Var == cx6VarArr2[i3]) {
                    cx6VarArr2[i3] = cx6VarArr[i3];
                    i |= 2;
                }
            }
            cx6Var.i();
            this.n--;
        }
        cx6 cx6Var3 = this.l;
        cx6Var3.getClass();
        if (cx6Var3.m != null) {
            cx6Var3.b();
            cx6Var3.m = null;
            cx6Var3.c();
        }
        q();
        return i;
    }

    public final y27 u(zj8 zj8Var, zwb zwbVar, Object obj, long j, boolean z, boolean z2) {
        long v;
        int b;
        wwb wwbVar = this.a;
        int i = zwbVar.g(obj, wwbVar).c;
        Object obj2 = this.o;
        boolean z3 = false;
        if (obj2 != null && (b = zwbVar.b(obj2)) != -1 && zwbVar.f(b, wwbVar, false).c == i) {
            v = this.p;
        } else {
            cx6 cx6Var = this.i;
            while (true) {
                if (cx6Var != null) {
                    if (cx6Var.b.equals(obj)) {
                        v = cx6Var.g.a.d;
                        break;
                    }
                    cx6Var = cx6Var.m;
                } else {
                    cx6 cx6Var2 = this.i;
                    while (true) {
                        if (cx6Var2 != null) {
                            int b2 = zwbVar.b(cx6Var2.b);
                            if (b2 != -1 && zwbVar.f(b2, wwbVar, false).c == i) {
                                v = cx6Var2.g.a.d;
                                break;
                            }
                            cx6Var2 = cx6Var2.m;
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
        ywb ywbVar = this.b;
        if (!z && !z2) {
            y27 y27Var = zj8Var.b;
            long j2 = v;
            y27 t = t(zwbVar, obj, j, j2, ywbVar, wwbVar);
            if (y27Var.c() && y27Var.equals(t)) {
                return y27Var;
            }
            zwbVar.g(obj, wwbVar);
            return new y27(obj, j2, wwbVar.b(j));
        }
        Object obj3 = obj;
        long j3 = v;
        zwbVar.g(obj3, wwbVar);
        zwbVar.n(wwbVar.c, ywbVar);
        int b3 = zwbVar.b(obj);
        boolean z4 = false;
        while (b3 >= ywbVar.m) {
            boolean z5 = true;
            zwbVar.f(b3, wwbVar, true);
            if (da.c.a <= 0) {
                z5 = z3;
            }
            z4 |= z5;
            ywb ywbVar2 = ywbVar;
            if (wwbVar.c(wwbVar.d) != -1) {
                obj3 = wwbVar.b;
                obj3.getClass();
            }
            if (z4 && (!z5 || wwbVar.d != 0)) {
                ywbVar = ywbVar2;
                break;
            }
            b3--;
            z3 = false;
            ywbVar = ywbVar2;
        }
        y27 t2 = t(zwbVar, obj3, j, j3, ywbVar, wwbVar);
        Object obj4 = t2.a;
        int i2 = t2.b;
        if (i2 != -1 && !z) {
            zwbVar.g(obj4, wwbVar);
            da.c.a(i2).getClass();
            if (0 != j) {
                return new y27(obj4, t2.d, wwbVar.b(j));
            }
        }
        return t2;
    }

    public final long v(Object obj) {
        for (int i = 0; i < this.q.size(); i++) {
            cx6 cx6Var = (cx6) this.q.get(i);
            if (cx6Var.b.equals(obj)) {
                return cx6Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int w(zwb zwbVar) {
        zwb zwbVar2;
        cx6 cx6Var;
        cx6 cx6Var2 = this.i;
        if (cx6Var2 == null) {
            return 0;
        }
        int b = zwbVar.b(cx6Var2.b);
        while (true) {
            zwbVar2 = zwbVar;
            b = zwbVar2.d(b, this.a, this.b, this.g, this.h);
            while (true) {
                cx6Var = cx6Var2.m;
                if (cx6Var == null || cx6Var2.g.g) {
                    break;
                }
                cx6Var2 = cx6Var;
            }
            if (b == -1 || cx6Var == null || zwbVar2.b(cx6Var.b) != b) {
                break;
            }
            cx6Var2 = cx6Var;
            zwbVar = zwbVar2;
        }
        int s = s(cx6Var2);
        cx6Var2.g = l(zwbVar2, cx6Var2.g);
        return s;
    }

    public final int x(zwb zwbVar, long j, long[] jArr, long[] jArr2) {
        long j2;
        int i;
        dx6 b;
        long j3;
        int i2;
        int i3;
        cx6 cx6Var = null;
        for (cx6 cx6Var2 = this.i; cx6Var2 != null; cx6Var2 = cx6Var2.m) {
            dx6 dx6Var = cx6Var2.g;
            y27 y27Var = dx6Var.a;
            if (cx6Var == null) {
                b = l(zwbVar, dx6Var);
                j2 = -9223372036854775807L;
                i = 0;
            } else {
                dx6 e = e(zwbVar, cx6Var, j);
                if (e != null) {
                    long j4 = e.b;
                    long j5 = dx6Var.c;
                    j2 = -9223372036854775807L;
                    long j6 = dx6Var.b;
                    i = 0;
                    if (y27Var.equals(e.a)) {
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
                return s(cx6Var);
            }
            long j8 = dx6Var.d;
            long j9 = dx6Var.e;
            dx6 a = b.a(j8);
            cx6Var2.g = a;
            long j10 = b.e;
            if (j9 != j10) {
                if (j10 == j2) {
                    j3 = Long.MAX_VALUE;
                } else {
                    j3 = j10 + cx6Var2.p;
                }
                if (!a.f && m(this.j, jArr, cx6Var2, j3)) {
                    i2 = 1;
                } else {
                    i2 = i;
                }
                boolean m = m(this.k, jArr2, cx6Var2, j3);
                int s = s(cx6Var2);
                if (s != 0) {
                    return s;
                }
                if (i2 != 0 && (j9 != j2 || y27Var.e != -1)) {
                    i3 = 1;
                } else {
                    i3 = i;
                }
                if (m) {
                    return i3 | 2;
                }
                return i3;
            }
            cx6Var = cx6Var2;
        }
        return 0;
    }
}
