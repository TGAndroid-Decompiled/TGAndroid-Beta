package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class sx6 {
    public final ua3 c;
    public final zjb d;
    public final et3 e;
    public long f;
    public int g;
    public boolean h;
    public qx6 i;
    public final qx6[] j;
    public final qx6[] k;
    public qx6 l;
    public qx6 m;
    public int n;
    public Object o;
    public long p;
    public final wye a = new wye();
    public final yye b = new yye();
    public ArrayList q = new ArrayList();

    public sx6(ua3 ua3Var, zjb zjbVar, et3 et3Var, int i) {
        this.c = ua3Var;
        this.d = zjbVar;
        this.e = et3Var;
        this.j = new qx6[i];
        this.k = new qx6[i];
    }

    public static boolean m(qx6[] qx6VarArr, long[] jArr, qx6 qx6Var, long j) {
        for (int i = 0; i < qx6VarArr.length; i++) {
            qx6 qx6Var2 = qx6VarArr[i];
            if (qx6Var2 != null) {
                qx6 qx6Var3 = qx6Var;
                while (true) {
                    qx6Var3 = qx6Var3.m;
                    if (qx6Var3 != null) {
                        if (qx6Var3 == qx6Var2) {
                            return true;
                        }
                    } else if (qx6Var2 == qx6Var) {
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

    public static k37 t(zye zyeVar, Object obj, long j, long j2, yye yyeVar, wye wyeVar) {
        zyeVar.g(obj, wyeVar);
        zyeVar.n(wyeVar.c, yyeVar);
        zyeVar.b(obj);
        int i = ha.c.a;
        if (i != 0) {
            if (i == 1) {
                wyeVar.f(0);
            }
            wyeVar.g(0);
        }
        zyeVar.g(obj, wyeVar);
        int c = wyeVar.c(j);
        if (c == -1) {
            return new k37(obj, j2, wyeVar.b(j));
        }
        return new k37(obj, c, wyeVar.e(c), j2, -1);
    }

    public final qx6 a() {
        qx6 qx6Var;
        if (this.i == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            qx6[] qx6VarArr = this.j;
            if (i2 >= qx6VarArr.length) {
                break;
            }
            if (this.i.equals(qx6VarArr[i2])) {
                qx6VarArr[i2] = this.i.m;
            }
            i2++;
        }
        this.i.getClass();
        while (true) {
            qx6[] qx6VarArr2 = this.k;
            int length = qx6VarArr2.length;
            qx6Var = this.i;
            if (i >= length) {
                break;
            }
            if (qx6Var.equals(qx6VarArr2[i])) {
                qx6VarArr2[i] = this.i.m;
            }
            i++;
        }
        qx6Var.getClass();
        this.i.i();
        int i3 = this.n - 1;
        this.n = i3;
        if (i3 == 0) {
            this.l = null;
            qx6 qx6Var2 = this.i;
            this.o = qx6Var2.b;
            this.p = qx6Var2.g.a.d;
        }
        this.i = this.i.m;
        q();
        return this.i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        qx6 qx6Var = this.i;
        qx6Var.getClass();
        this.o = qx6Var.b;
        this.p = qx6Var.g.a.d;
        while (qx6Var != null) {
            qx6Var.i();
            qx6Var = qx6Var.m;
        }
        this.i = null;
        this.l = null;
        Arrays.fill(this.j, (Object) null);
        Arrays.fill(this.k, (Object) null);
        this.n = 0;
        q();
    }

    public final qx6 c() {
        qx6 qx6Var = this.i;
        while (qx6Var != null) {
            for (qx6 qx6Var2 : this.k) {
                if (qx6Var == qx6Var2) {
                    return qx6Var;
                }
            }
            qx6Var = qx6Var.m;
        }
        return qx6Var;
    }

    public final qx6 d() {
        qx6 qx6Var = this.i;
        while (qx6Var != null) {
            for (qx6 qx6Var2 : this.j) {
                if (qx6Var == qx6Var2) {
                    return qx6Var;
                }
            }
            qx6Var = qx6Var.m;
        }
        return qx6Var;
    }

    public final defpackage.rx6 e(defpackage.zye r22, defpackage.qx6 r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sx6.e(zye, qx6, long):rx6");
    }

    public final qx6 f() {
        qx6[] qx6VarArr = this.j;
        if (qx6VarArr.length == 0) {
            return null;
        }
        qx6 qx6Var = qx6VarArr[0];
        for (qx6 qx6Var2 = this.i; qx6Var2 != null; qx6Var2 = qx6Var2.m) {
            int length = qx6VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                } else if (qx6Var2 != qx6VarArr[i]) {
                    i++;
                } else {
                    qx6Var = qx6Var2;
                    break;
                }
            }
        }
        return qx6Var;
    }

    public final long g(zye zyeVar, k37 k37Var) {
        Object obj = k37Var.a;
        wye wyeVar = this.a;
        zyeVar.g(obj, wyeVar);
        if (k37Var.c()) {
            return wyeVar.a(k37Var.b, k37Var.c);
        }
        int i = k37Var.e;
        if (i != -1) {
            wyeVar.d(i);
            return 0L;
        }
        return wyeVar.d;
    }

    public final rx6 h(zye zyeVar, k37 k37Var, long j, long j2, long j3) {
        zyeVar.g(k37Var.a, this.a);
        boolean c = k37Var.c();
        Object obj = k37Var.a;
        if (c) {
            return i(zyeVar, obj, k37Var.b, k37Var.c, j, k37Var.d);
        }
        return j(zyeVar, obj, j2, j3, j, k37Var.d);
    }

    public final rx6 i(zye zyeVar, Object obj, int i, int i2, long j, long j2) {
        k37 k37Var = new k37(obj, i, i2, j2, -1);
        wye wyeVar = this.a;
        long a = zyeVar.g(obj, wyeVar).a(i, i2);
        if (i2 == wyeVar.e(i)) {
            ha haVar = ha.c;
        }
        wyeVar.g(i);
        long j3 = 0;
        if (a != -9223372036854775807L && 0 >= a) {
            j3 = Math.max(0L, a - 1);
        }
        return new rx6(k37Var, j3, -9223372036854775807L, j, a, false, false, false, false);
    }

    public final rx6 j(zye zyeVar, Object obj, long j, long j2, long j3, long j4) {
        boolean z;
        long j5;
        wye wyeVar = this.a;
        zyeVar.g(obj, wyeVar);
        int b = wyeVar.b(j);
        if (b != -1) {
            wyeVar.g(b);
            wyeVar.g(b);
        }
        k37 k37Var = new k37(obj, j4, b);
        if (!k37Var.c() && b == -1) {
            z = true;
        } else {
            z = false;
        }
        boolean o = o(zyeVar, k37Var);
        boolean n = n(zyeVar, k37Var, z);
        long g = g(zyeVar, k37Var);
        if (g != -9223372036854775807L && j >= g) {
            j5 = Math.max(0L, g - 1);
        } else {
            j5 = j;
        }
        return new rx6(k37Var, j5, j2, j3, g, false, z, o, n);
    }

    public final qx6 k(int i) {
        return this.k[i];
    }

    public final rx6 l(zye zyeVar, rx6 rx6Var) {
        boolean z;
        k37 k37Var = rx6Var.a;
        int i = k37Var.e;
        if (!k37Var.c() && i == -1) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = z;
        boolean o = o(zyeVar, k37Var);
        boolean n = n(zyeVar, k37Var, z2);
        long g = g(zyeVar, k37Var);
        Object obj = k37Var.a;
        wye wyeVar = this.a;
        zyeVar.g(obj, wyeVar);
        if (k37Var.c()) {
            wyeVar.g(k37Var.b);
        } else if (i != -1) {
            wyeVar.g(i);
        }
        return new rx6(k37Var, rx6Var.b, rx6Var.c, rx6Var.d, g, false, z2, o, n);
    }

    public final boolean n(zye zyeVar, k37 k37Var, boolean z) {
        int b = zyeVar.b(k37Var.a);
        wye wyeVar = this.a;
        int i = zyeVar.f(b, wyeVar, false).c;
        yye yyeVar = this.b;
        if (zyeVar.m(i, yyeVar, 0L).h || zyeVar.d(b, wyeVar, yyeVar, this.g, this.h) != -1 || !z) {
            return false;
        }
        return true;
    }

    public final boolean o(zye zyeVar, k37 k37Var) {
        boolean z;
        if (!k37Var.c() && k37Var.e == -1) {
            z = true;
        } else {
            z = false;
        }
        Object obj = k37Var.a;
        if (z) {
            if (zyeVar.m(zyeVar.g(obj, this.a).c, this.b, 0L).n == zyeVar.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        qx6 qx6Var = this.m;
        if (qx6Var == null || qx6Var.h()) {
            this.m = null;
            for (int i = 0; i < this.q.size(); i++) {
                qx6 qx6Var2 = (qx6) this.q.get(i);
                if (!qx6Var2.h()) {
                    this.m = qx6Var2;
                    return;
                }
            }
        }
    }

    public final void q() {
        k37 k37Var;
        qx6 qx6Var;
        tr5 p = vr5.p();
        for (qx6 qx6Var2 = this.i; qx6Var2 != null; qx6Var2 = qx6Var2.m) {
            p.c(qx6Var2.g.a);
        }
        qx6[] qx6VarArr = this.j;
        if (qx6VarArr.length != 0 && (qx6Var = qx6VarArr[0]) != null) {
            k37Var = qx6Var.g.a;
        } else {
            k37Var = null;
        }
        this.d.f(new dk6(this, p, k37Var, (byte) 15));
    }

    public final void r(long j) {
        boolean z;
        qx6 qx6Var = this.l;
        if (qx6Var != null) {
            if (qx6Var.m == null) {
                z = true;
            } else {
                z = false;
            }
            a7i.q(z);
            if (qx6Var.e) {
                qx6Var.a.w(j - qx6Var.p);
            }
        }
    }

    public final int s(qx6 qx6Var) {
        qx6[] qx6VarArr;
        qx6[] qx6VarArr2;
        qx6Var.getClass();
        if (qx6Var == this.l) {
            return 0;
        }
        this.l = qx6Var;
        int i = 0;
        while (true) {
            qx6Var = qx6Var.m;
            if (qx6Var == null) {
                break;
            }
            int i2 = 0;
            while (true) {
                qx6VarArr = this.j;
                int length = qx6VarArr.length;
                qx6VarArr2 = this.k;
                if (i2 >= length) {
                    break;
                }
                if (qx6Var == qx6VarArr[i2]) {
                    qx6 qx6Var2 = this.i;
                    qx6VarArr[i2] = qx6Var2;
                    qx6VarArr2[i2] = qx6Var2;
                    i = 3;
                }
                i2++;
            }
            for (int i3 = 0; i3 < qx6VarArr2.length; i3++) {
                if (qx6Var == qx6VarArr2[i3]) {
                    qx6VarArr2[i3] = qx6VarArr[i3];
                    i |= 2;
                }
            }
            qx6Var.i();
            this.n--;
        }
        qx6 qx6Var3 = this.l;
        qx6Var3.getClass();
        if (qx6Var3.m != null) {
            qx6Var3.b();
            qx6Var3.m = null;
            qx6Var3.c();
        }
        q();
        return i;
    }

    public final k37 u(wk8 wk8Var, zye zyeVar, Object obj, long j, boolean z, boolean z2) {
        long v;
        int b;
        wye wyeVar = this.a;
        int i = zyeVar.g(obj, wyeVar).c;
        Object obj2 = this.o;
        boolean z3 = false;
        if (obj2 != null && (b = zyeVar.b(obj2)) != -1 && zyeVar.f(b, wyeVar, false).c == i) {
            v = this.p;
        } else {
            qx6 qx6Var = this.i;
            while (true) {
                if (qx6Var != null) {
                    if (qx6Var.b.equals(obj)) {
                        v = qx6Var.g.a.d;
                        break;
                    }
                    qx6Var = qx6Var.m;
                } else {
                    qx6 qx6Var2 = this.i;
                    while (true) {
                        if (qx6Var2 != null) {
                            int b2 = zyeVar.b(qx6Var2.b);
                            if (b2 != -1 && zyeVar.f(b2, wyeVar, false).c == i) {
                                v = qx6Var2.g.a.d;
                                break;
                            }
                            qx6Var2 = qx6Var2.m;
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
        yye yyeVar = this.b;
        if (!z && !z2) {
            k37 k37Var = wk8Var.b;
            long j2 = v;
            k37 t = t(zyeVar, obj, j, j2, yyeVar, wyeVar);
            if (k37Var.c() && k37Var.equals(t)) {
                return k37Var;
            }
            zyeVar.g(obj, wyeVar);
            return new k37(obj, j2, wyeVar.b(j));
        }
        Object obj3 = obj;
        long j3 = v;
        zyeVar.g(obj3, wyeVar);
        zyeVar.n(wyeVar.c, yyeVar);
        int b3 = zyeVar.b(obj);
        boolean z4 = false;
        while (b3 >= yyeVar.m) {
            boolean z5 = true;
            zyeVar.f(b3, wyeVar, true);
            if (ha.c.a <= 0) {
                z5 = z3;
            }
            z4 |= z5;
            yye yyeVar2 = yyeVar;
            if (wyeVar.c(wyeVar.d) != -1) {
                obj3 = wyeVar.b;
                obj3.getClass();
            }
            if (z4 && (!z5 || wyeVar.d != 0)) {
                yyeVar = yyeVar2;
                break;
            }
            b3--;
            z3 = false;
            yyeVar = yyeVar2;
        }
        k37 t2 = t(zyeVar, obj3, j, j3, yyeVar, wyeVar);
        Object obj4 = t2.a;
        int i2 = t2.b;
        if (i2 != -1 && !z) {
            zyeVar.g(obj4, wyeVar);
            ha.c.a(i2).getClass();
            if (0 != j) {
                return new k37(obj4, t2.d, wyeVar.b(j));
            }
        }
        return t2;
    }

    public final long v(Object obj) {
        for (int i = 0; i < this.q.size(); i++) {
            qx6 qx6Var = (qx6) this.q.get(i);
            if (qx6Var.b.equals(obj)) {
                return qx6Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int w(zye zyeVar) {
        zye zyeVar2;
        qx6 qx6Var;
        qx6 qx6Var2 = this.i;
        if (qx6Var2 == null) {
            return 0;
        }
        int b = zyeVar.b(qx6Var2.b);
        while (true) {
            zyeVar2 = zyeVar;
            b = zyeVar2.d(b, this.a, this.b, this.g, this.h);
            while (true) {
                qx6Var = qx6Var2.m;
                if (qx6Var == null || qx6Var2.g.g) {
                    break;
                }
                qx6Var2 = qx6Var;
            }
            if (b == -1 || qx6Var == null || zyeVar2.b(qx6Var.b) != b) {
                break;
            }
            qx6Var2 = qx6Var;
            zyeVar = zyeVar2;
        }
        int s = s(qx6Var2);
        qx6Var2.g = l(zyeVar2, qx6Var2.g);
        return s;
    }

    public final int x(zye zyeVar, long j, long[] jArr, long[] jArr2) {
        long j2;
        int i;
        rx6 b;
        long j3;
        int i2;
        int i3;
        qx6 qx6Var = null;
        for (qx6 qx6Var2 = this.i; qx6Var2 != null; qx6Var2 = qx6Var2.m) {
            rx6 rx6Var = qx6Var2.g;
            k37 k37Var = rx6Var.a;
            if (qx6Var == null) {
                b = l(zyeVar, rx6Var);
                j2 = -9223372036854775807L;
                i = 0;
            } else {
                rx6 e = e(zyeVar, qx6Var, j);
                if (e != null) {
                    long j4 = e.b;
                    long j5 = rx6Var.c;
                    j2 = -9223372036854775807L;
                    long j6 = rx6Var.b;
                    i = 0;
                    if (k37Var.equals(e.a)) {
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
                return s(qx6Var);
            }
            long j8 = rx6Var.d;
            long j9 = rx6Var.e;
            rx6 a = b.a(j8);
            qx6Var2.g = a;
            long j10 = b.e;
            if (j9 != j10) {
                if (j10 == j2) {
                    j3 = Long.MAX_VALUE;
                } else {
                    j3 = j10 + qx6Var2.p;
                }
                if (!a.f && m(this.j, jArr, qx6Var2, j3)) {
                    i2 = 1;
                } else {
                    i2 = i;
                }
                boolean m = m(this.k, jArr2, qx6Var2, j3);
                int s = s(qx6Var2);
                if (s != 0) {
                    return s;
                }
                if (i2 != 0 && (j9 != j2 || k37Var.e != -1)) {
                    i3 = 1;
                } else {
                    i3 = i;
                }
                if (m) {
                    return i3 | 2;
                }
                return i3;
            }
            qx6Var = qx6Var2;
        }
        return 0;
    }
}
