package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class ev6 {
    public final na3 c;
    public final njb d;
    public final ou3 e;
    public long f;
    public int g;
    public boolean h;
    public cv6 i;
    public final cv6[] j;
    public final cv6[] k;
    public cv6 l;
    public cv6 m;
    public int n;
    public Object o;
    public long p;
    public final nub a = new nub();
    public final pub b = new pub();
    public ArrayList q = new ArrayList();

    public ev6(na3 na3Var, njb njbVar, ou3 ou3Var, int i) {
        this.c = na3Var;
        this.d = njbVar;
        this.e = ou3Var;
        this.j = new cv6[i];
        this.k = new cv6[i];
    }

    public static boolean m(cv6[] cv6VarArr, long[] jArr, cv6 cv6Var, long j) {
        for (int i = 0; i < cv6VarArr.length; i++) {
            cv6 cv6Var2 = cv6VarArr[i];
            if (cv6Var2 != null) {
                cv6 cv6Var3 = cv6Var;
                while (true) {
                    cv6Var3 = cv6Var3.m;
                    if (cv6Var3 != null) {
                        if (cv6Var3 == cv6Var2) {
                            return true;
                        }
                    } else if (cv6Var2 == cv6Var) {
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

    public static z07 t(qub qubVar, Object obj, long j, long j2, pub pubVar, nub nubVar) {
        qubVar.g(obj, nubVar);
        qubVar.n(nubVar.c, pubVar);
        qubVar.b(obj);
        int i = da.c.a;
        if (i != 0) {
            if (i == 1) {
                nubVar.f(0);
            }
            nubVar.g(0);
        }
        qubVar.g(obj, nubVar);
        int c = nubVar.c(j);
        if (c == -1) {
            return new z07(obj, j2, nubVar.b(j));
        }
        return new z07(obj, c, nubVar.e(c), j2, -1);
    }

    public final cv6 a() {
        cv6 cv6Var;
        if (this.i == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            cv6[] cv6VarArr = this.j;
            if (i2 >= cv6VarArr.length) {
                break;
            }
            if (this.i.equals(cv6VarArr[i2])) {
                cv6VarArr[i2] = this.i.m;
            }
            i2++;
        }
        this.i.getClass();
        while (true) {
            cv6[] cv6VarArr2 = this.k;
            int length = cv6VarArr2.length;
            cv6Var = this.i;
            if (i >= length) {
                break;
            }
            if (cv6Var.equals(cv6VarArr2[i])) {
                cv6VarArr2[i] = this.i.m;
            }
            i++;
        }
        cv6Var.getClass();
        this.i.i();
        int i3 = this.n - 1;
        this.n = i3;
        if (i3 == 0) {
            this.l = null;
            cv6 cv6Var2 = this.i;
            this.o = cv6Var2.b;
            this.p = cv6Var2.g.a.d;
        }
        this.i = this.i.m;
        q();
        return this.i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        cv6 cv6Var = this.i;
        cv6Var.getClass();
        this.o = cv6Var.b;
        this.p = cv6Var.g.a.d;
        while (cv6Var != null) {
            cv6Var.i();
            cv6Var = cv6Var.m;
        }
        this.i = null;
        this.l = null;
        Arrays.fill(this.j, (Object) null);
        Arrays.fill(this.k, (Object) null);
        this.n = 0;
        q();
    }

    public final cv6 c() {
        cv6 cv6Var = this.i;
        while (cv6Var != null) {
            for (cv6 cv6Var2 : this.k) {
                if (cv6Var == cv6Var2) {
                    return cv6Var;
                }
            }
            cv6Var = cv6Var.m;
        }
        return cv6Var;
    }

    public final cv6 d() {
        cv6 cv6Var = this.i;
        while (cv6Var != null) {
            for (cv6 cv6Var2 : this.j) {
                if (cv6Var == cv6Var2) {
                    return cv6Var;
                }
            }
            cv6Var = cv6Var.m;
        }
        return cv6Var;
    }

    public final defpackage.dv6 e(defpackage.qub r22, defpackage.cv6 r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ev6.e(qub, cv6, long):dv6");
    }

    public final cv6 f() {
        cv6[] cv6VarArr = this.j;
        if (cv6VarArr.length == 0) {
            return null;
        }
        cv6 cv6Var = cv6VarArr[0];
        for (cv6 cv6Var2 = this.i; cv6Var2 != null; cv6Var2 = cv6Var2.m) {
            int length = cv6VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                } else if (cv6Var2 != cv6VarArr[i]) {
                    i++;
                } else {
                    cv6Var = cv6Var2;
                    break;
                }
            }
        }
        return cv6Var;
    }

    public final long g(qub qubVar, z07 z07Var) {
        Object obj = z07Var.a;
        nub nubVar = this.a;
        qubVar.g(obj, nubVar);
        if (z07Var.c()) {
            return nubVar.a(z07Var.b, z07Var.c);
        }
        int i = z07Var.e;
        if (i != -1) {
            nubVar.d(i);
            return 0L;
        }
        return nubVar.d;
    }

    public final dv6 h(qub qubVar, z07 z07Var, long j, long j2, long j3) {
        qubVar.g(z07Var.a, this.a);
        boolean c = z07Var.c();
        Object obj = z07Var.a;
        if (c) {
            return i(qubVar, obj, z07Var.b, z07Var.c, j, z07Var.d);
        }
        return j(qubVar, obj, j2, j3, j, z07Var.d);
    }

    public final dv6 i(qub qubVar, Object obj, int i, int i2, long j, long j2) {
        z07 z07Var = new z07(obj, i, i2, j2, -1);
        nub nubVar = this.a;
        long a = qubVar.g(obj, nubVar).a(i, i2);
        if (i2 == nubVar.e(i)) {
            da daVar = da.c;
        }
        nubVar.g(i);
        long j3 = 0;
        if (a != -9223372036854775807L && 0 >= a) {
            j3 = Math.max(0L, a - 1);
        }
        return new dv6(z07Var, j3, -9223372036854775807L, j, a, false, false, false, false);
    }

    public final dv6 j(qub qubVar, Object obj, long j, long j2, long j3, long j4) {
        boolean z;
        long j5;
        nub nubVar = this.a;
        qubVar.g(obj, nubVar);
        int b = nubVar.b(j);
        if (b != -1) {
            nubVar.g(b);
            nubVar.g(b);
        }
        z07 z07Var = new z07(obj, j4, b);
        if (!z07Var.c() && b == -1) {
            z = true;
        } else {
            z = false;
        }
        boolean o = o(qubVar, z07Var);
        boolean n = n(qubVar, z07Var, z);
        long g = g(qubVar, z07Var);
        if (g != -9223372036854775807L && j >= g) {
            j5 = Math.max(0L, g - 1);
        } else {
            j5 = j;
        }
        return new dv6(z07Var, j5, j2, j3, g, false, z, o, n);
    }

    public final cv6 k(int i) {
        return this.k[i];
    }

    public final dv6 l(qub qubVar, dv6 dv6Var) {
        boolean z;
        z07 z07Var = dv6Var.a;
        int i = z07Var.e;
        if (!z07Var.c() && i == -1) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = z;
        boolean o = o(qubVar, z07Var);
        boolean n = n(qubVar, z07Var, z2);
        long g = g(qubVar, z07Var);
        Object obj = z07Var.a;
        nub nubVar = this.a;
        qubVar.g(obj, nubVar);
        if (z07Var.c()) {
            nubVar.g(z07Var.b);
        } else if (i != -1) {
            nubVar.g(i);
        }
        return new dv6(z07Var, dv6Var.b, dv6Var.c, dv6Var.d, g, false, z2, o, n);
    }

    public final boolean n(qub qubVar, z07 z07Var, boolean z) {
        int b = qubVar.b(z07Var.a);
        nub nubVar = this.a;
        int i = qubVar.f(b, nubVar, false).c;
        pub pubVar = this.b;
        if (qubVar.m(i, pubVar, 0L).h || qubVar.d(b, nubVar, pubVar, this.g, this.h) != -1 || !z) {
            return false;
        }
        return true;
    }

    public final boolean o(qub qubVar, z07 z07Var) {
        boolean z;
        if (!z07Var.c() && z07Var.e == -1) {
            z = true;
        } else {
            z = false;
        }
        Object obj = z07Var.a;
        if (z) {
            if (qubVar.m(qubVar.g(obj, this.a).c, this.b, 0L).n == qubVar.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        cv6 cv6Var = this.m;
        if (cv6Var == null || cv6Var.h()) {
            this.m = null;
            for (int i = 0; i < this.q.size(); i++) {
                cv6 cv6Var2 = (cv6) this.q.get(i);
                if (!cv6Var2.h()) {
                    this.m = cv6Var2;
                    return;
                }
            }
        }
    }

    public final void q() {
        z07 z07Var;
        cv6 cv6Var;
        lp5 p = op5.p();
        for (cv6 cv6Var2 = this.i; cv6Var2 != null; cv6Var2 = cv6Var2.m) {
            p.c(cv6Var2.g.a);
        }
        cv6[] cv6VarArr = this.j;
        if (cv6VarArr.length != 0 && (cv6Var = cv6VarArr[0]) != null) {
            z07Var = cv6Var.g.a;
        } else {
            z07Var = null;
        }
        this.d.e(new di6(this, p, z07Var, (byte) 9));
    }

    public final void r(long j) {
        boolean z;
        cv6 cv6Var = this.l;
        if (cv6Var != null) {
            if (cv6Var.m == null) {
                z = true;
            } else {
                z = false;
            }
            yye.p(z);
            if (cv6Var.e) {
                cv6Var.a.u(j - cv6Var.p);
            }
        }
    }

    public final int s(cv6 cv6Var) {
        cv6[] cv6VarArr;
        cv6[] cv6VarArr2;
        cv6Var.getClass();
        if (cv6Var == this.l) {
            return 0;
        }
        this.l = cv6Var;
        int i = 0;
        while (true) {
            cv6Var = cv6Var.m;
            if (cv6Var == null) {
                break;
            }
            int i2 = 0;
            while (true) {
                cv6VarArr = this.j;
                int length = cv6VarArr.length;
                cv6VarArr2 = this.k;
                if (i2 >= length) {
                    break;
                }
                if (cv6Var == cv6VarArr[i2]) {
                    cv6 cv6Var2 = this.i;
                    cv6VarArr[i2] = cv6Var2;
                    cv6VarArr2[i2] = cv6Var2;
                    i = 3;
                }
                i2++;
            }
            for (int i3 = 0; i3 < cv6VarArr2.length; i3++) {
                if (cv6Var == cv6VarArr2[i3]) {
                    cv6VarArr2[i3] = cv6VarArr[i3];
                    i |= 2;
                }
            }
            cv6Var.i();
            this.n--;
        }
        cv6 cv6Var3 = this.l;
        cv6Var3.getClass();
        if (cv6Var3.m != null) {
            cv6Var3.b();
            cv6Var3.m = null;
            cv6Var3.c();
        }
        q();
        return i;
    }

    public final z07 u(ph8 ph8Var, qub qubVar, Object obj, long j, boolean z, boolean z2) {
        long v;
        int b;
        nub nubVar = this.a;
        int i = qubVar.g(obj, nubVar).c;
        Object obj2 = this.o;
        boolean z3 = false;
        if (obj2 != null && (b = qubVar.b(obj2)) != -1 && qubVar.f(b, nubVar, false).c == i) {
            v = this.p;
        } else {
            cv6 cv6Var = this.i;
            while (true) {
                if (cv6Var != null) {
                    if (cv6Var.b.equals(obj)) {
                        v = cv6Var.g.a.d;
                        break;
                    }
                    cv6Var = cv6Var.m;
                } else {
                    cv6 cv6Var2 = this.i;
                    while (true) {
                        if (cv6Var2 != null) {
                            int b2 = qubVar.b(cv6Var2.b);
                            if (b2 != -1 && qubVar.f(b2, nubVar, false).c == i) {
                                v = cv6Var2.g.a.d;
                                break;
                            }
                            cv6Var2 = cv6Var2.m;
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
        pub pubVar = this.b;
        if (!z && !z2) {
            z07 z07Var = ph8Var.b;
            long j2 = v;
            z07 t = t(qubVar, obj, j, j2, pubVar, nubVar);
            if (z07Var.c() && z07Var.equals(t)) {
                return z07Var;
            }
            qubVar.g(obj, nubVar);
            return new z07(obj, j2, nubVar.b(j));
        }
        Object obj3 = obj;
        long j3 = v;
        qubVar.g(obj3, nubVar);
        qubVar.n(nubVar.c, pubVar);
        int b3 = qubVar.b(obj);
        boolean z4 = false;
        while (b3 >= pubVar.m) {
            boolean z5 = true;
            qubVar.f(b3, nubVar, true);
            if (da.c.a <= 0) {
                z5 = z3;
            }
            z4 |= z5;
            pub pubVar2 = pubVar;
            if (nubVar.c(nubVar.d) != -1) {
                obj3 = nubVar.b;
                obj3.getClass();
            }
            if (z4 && (!z5 || nubVar.d != 0)) {
                pubVar = pubVar2;
                break;
            }
            b3--;
            z3 = false;
            pubVar = pubVar2;
        }
        z07 t2 = t(qubVar, obj3, j, j3, pubVar, nubVar);
        Object obj4 = t2.a;
        int i2 = t2.b;
        if (i2 != -1 && !z) {
            qubVar.g(obj4, nubVar);
            da.c.a(i2).getClass();
            if (0 != j) {
                return new z07(obj4, t2.d, nubVar.b(j));
            }
        }
        return t2;
    }

    public final long v(Object obj) {
        for (int i = 0; i < this.q.size(); i++) {
            cv6 cv6Var = (cv6) this.q.get(i);
            if (cv6Var.b.equals(obj)) {
                return cv6Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int w(qub qubVar) {
        qub qubVar2;
        cv6 cv6Var;
        cv6 cv6Var2 = this.i;
        if (cv6Var2 == null) {
            return 0;
        }
        int b = qubVar.b(cv6Var2.b);
        while (true) {
            qubVar2 = qubVar;
            b = qubVar2.d(b, this.a, this.b, this.g, this.h);
            while (true) {
                cv6Var = cv6Var2.m;
                if (cv6Var == null || cv6Var2.g.g) {
                    break;
                }
                cv6Var2 = cv6Var;
            }
            if (b == -1 || cv6Var == null || qubVar2.b(cv6Var.b) != b) {
                break;
            }
            cv6Var2 = cv6Var;
            qubVar = qubVar2;
        }
        int s = s(cv6Var2);
        cv6Var2.g = l(qubVar2, cv6Var2.g);
        return s;
    }

    public final int x(qub qubVar, long j, long[] jArr, long[] jArr2) {
        long j2;
        int i;
        dv6 b;
        long j3;
        int i2;
        int i3;
        cv6 cv6Var = null;
        for (cv6 cv6Var2 = this.i; cv6Var2 != null; cv6Var2 = cv6Var2.m) {
            dv6 dv6Var = cv6Var2.g;
            z07 z07Var = dv6Var.a;
            if (cv6Var == null) {
                b = l(qubVar, dv6Var);
                j2 = -9223372036854775807L;
                i = 0;
            } else {
                dv6 e = e(qubVar, cv6Var, j);
                if (e != null) {
                    long j4 = e.b;
                    long j5 = dv6Var.c;
                    j2 = -9223372036854775807L;
                    long j6 = dv6Var.b;
                    i = 0;
                    if (z07Var.equals(e.a)) {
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
                return s(cv6Var);
            }
            long j8 = dv6Var.d;
            long j9 = dv6Var.e;
            dv6 a = b.a(j8);
            cv6Var2.g = a;
            long j10 = b.e;
            if (j9 != j10) {
                if (j10 == j2) {
                    j3 = Long.MAX_VALUE;
                } else {
                    j3 = j10 + cv6Var2.p;
                }
                if (!a.f && m(this.j, jArr, cv6Var2, j3)) {
                    i2 = 1;
                } else {
                    i2 = i;
                }
                boolean m = m(this.k, jArr2, cv6Var2, j3);
                int s = s(cv6Var2);
                if (s != 0) {
                    return s;
                }
                if (i2 != 0 && (j9 != j2 || z07Var.e != -1)) {
                    i3 = 1;
                } else {
                    i3 = i;
                }
                if (m) {
                    return i3 | 2;
                }
                return i3;
            }
            cv6Var = cv6Var2;
        }
        return 0;
    }
}
