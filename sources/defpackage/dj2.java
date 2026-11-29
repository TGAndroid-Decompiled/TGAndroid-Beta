package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
public final class dj2 implements tv9, bba, kc6, oc6 {
    public final rv9[] E;
    public final nz6 F;
    public yi2 G;
    public np4 H;
    public l73 I;
    public long J;
    public long K;
    public int L;
    public qh0 M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public long R;
    public boolean S;
    public final int a;
    public final int[] b;
    public final np4[] c;
    public final boolean[] d;
    public final xb3 e;
    public final l73 f;
    public final kq h;
    public final iaf n;
    public final oz6 r;
    public final n41 s;
    public final ArrayList w;
    public final List x;
    public final rv9 y;

    public dj2(int i, int[] iArr, np4[] np4VarArr, xb3 xb3Var, l73 l73Var, oz6 oz6Var, long j, xs3 xs3Var, us3 us3Var, iaf iafVar, kq kqVar, boolean z, long j2, jc9 jc9Var) {
        oz6 oz6Var2;
        this.a = i;
        this.b = iArr;
        this.c = np4VarArr;
        this.e = xb3Var;
        this.f = l73Var;
        this.h = kqVar;
        this.n = iafVar;
        if (jc9Var != null) {
            oz6Var2 = new oz6(jc9Var, (byte) 5);
        } else {
            oz6Var2 = new oz6("ChunkSampleStream");
        }
        this.r = oz6Var2;
        this.s = new n41((byte) 2);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.E = new rv9[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        rv9[] rv9VarArr = new rv9[i2];
        xs3Var.getClass();
        rv9 rv9Var = new rv9(oz6Var, xs3Var, us3Var);
        this.y = rv9Var;
        iArr2[0] = i;
        rv9VarArr[0] = rv9Var;
        int i3 = 0;
        while (i3 < length) {
            rv9 rv9Var2 = new rv9(oz6Var, null, null);
            this.E[i3] = rv9Var2;
            int i4 = i3 + 1;
            rv9VarArr[i4] = rv9Var2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.F = new nz6(iArr2, rv9VarArr, (byte) 7);
        this.J = j;
        this.K = j;
        this.R = Long.MIN_VALUE;
        this.N = z;
        if (z && j2 != -9223372036854775807L) {
            this.N = false;
            this.O = j2 < j;
        }
    }

    public final void A() {
        int B = B(this.y.v(), this.L - 1);
        while (true) {
            int i = this.L;
            if (i <= B) {
                this.L = i + 1;
                qh0 qh0Var = (qh0) this.w.get(i);
                np4 np4Var = qh0Var.d;
                if (!np4Var.equals(this.H)) {
                    this.h.i(this.a, np4Var, qh0Var.e, qh0Var.f, qh0Var.h);
                }
                this.H = np4Var;
            } else {
                return;
            }
        }
    }

    public final int B(int i, int i2) {
        ArrayList arrayList;
        do {
            i2++;
            arrayList = this.w;
            if (i2 >= arrayList.size()) {
                return arrayList.size() - 1;
            }
        } while (((qh0) arrayList.get(i2)).e(0) <= i);
        return i2 - 1;
    }

    public final void C(l73 l73Var) {
        rv9[] rv9VarArr;
        this.I = l73Var;
        rv9 rv9Var = this.y;
        rv9Var.l();
        rs3 rs3Var = rv9Var.h;
        if (rs3Var != null) {
            rs3Var.c(rv9Var.e);
            rv9Var.h = null;
            rv9Var.g = null;
        }
        for (rv9 rv9Var2 : this.E) {
            rv9Var2.l();
            rs3 rs3Var2 = rv9Var2.h;
            if (rs3Var2 != null) {
                rs3Var2.c(rv9Var2.e);
                rv9Var2.h = null;
                rv9Var2.g = null;
            }
        }
        this.r.c0(this);
    }

    @Override
    public final void R0(nc6 nc6Var, long j, long j2, int i) {
        yi2 yi2Var = (yi2) nc6Var;
        hc6 hc6Var = new hc6(yi2Var.a, yi2Var.b, j);
        if (i != 0) {
            v4b v4bVar = yi2Var.r;
            hc6Var.d = v4bVar.c;
            hc6Var.e = v4bVar.d;
            hc6Var.f = j2;
            hc6Var.g = v4bVar.b;
        }
        this.h.v(new ic6(hc6Var), yi2Var.c, this.a, yi2Var.d, yi2Var.e, yi2Var.f, yi2Var.h, yi2Var.n, i);
    }

    @Override
    public final int a() {
        if (this.N) {
            return 2;
        }
        if (this.O) {
            return 4;
        }
        return 0;
    }

    @Override
    public final void b() {
        rv9[] rv9VarArr;
        rv9 rv9Var = this.y;
        rv9Var.G(true);
        rs3 rs3Var = rv9Var.h;
        if (rs3Var != null) {
            rs3Var.c(rv9Var.e);
            rv9Var.h = null;
            rv9Var.g = null;
        }
        for (rv9 rv9Var2 : this.E) {
            rv9Var2.G(true);
            rs3 rs3Var2 = rv9Var2.h;
            if (rs3Var2 != null) {
                rs3Var2.c(rv9Var2.e);
                rv9Var2.h = null;
                rv9Var2.g = null;
            }
        }
        for (vb3 vb3Var : this.e.h) {
            o41 o41Var = vb3Var.a;
            if (o41Var != null) {
                o41Var.a.release();
            }
        }
        l73 l73Var = this.I;
        if (l73Var != null) {
            synchronized (l73Var) {
                qi8 qi8Var = (qi8) l73Var.E.remove(this);
                if (qi8Var != null) {
                    rv9 rv9Var3 = qi8Var.a;
                    rv9Var3.G(true);
                    rs3 rs3Var3 = rv9Var3.h;
                    if (rs3Var3 != null) {
                        rs3Var3.c(null);
                        rv9Var3.h = null;
                        rv9Var3.g = null;
                    }
                }
            }
        }
    }

    @Override
    public final defpackage.lc6 c2(defpackage.nc6 r28, long r29, long r31, java.io.IOException r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dj2.c2(nc6, long, long, java.io.IOException, int):lc6");
    }

    @Override
    public final boolean e() {
        return this.r.X();
    }

    @Override
    public final long f() {
        if (y()) {
            return this.J;
        }
        if (this.S) {
            return Long.MIN_VALUE;
        }
        return v().n;
    }

    @Override
    public final void f0(nc6 nc6Var, long j, long j2) {
        yi2 yi2Var = (yi2) nc6Var;
        this.G = null;
        xb3 xb3Var = this.e;
        vb3[] vb3VarArr = xb3Var.h;
        if (yi2Var instanceof mr5) {
            int e = xb3Var.i.e(((mr5) yi2Var).d);
            vb3 vb3Var = vb3VarArr[e];
            if (vb3Var.d == null) {
                o41 o41Var = vb3Var.a;
                o41Var.getClass();
                zi2 a = o41Var.a();
                if (a != null) {
                    oe9 oe9Var = vb3Var.b;
                    vb3VarArr[e] = new vb3(vb3Var.e, oe9Var, vb3Var.c, vb3Var.a, vb3Var.f, new gi2(a, oe9Var.c, (byte) 1));
                }
            }
        }
        qi8 qi8Var = xb3Var.g;
        if (qi8Var != null) {
            long j3 = qi8Var.d;
            if (j3 == -9223372036854775807L || yi2Var.n > j3) {
                qi8Var.d = yi2Var.n;
            }
            qi8Var.e.h = true;
        }
        hc6 hc6Var = new hc6(yi2Var.a, yi2Var.b, j);
        v4b v4bVar = yi2Var.r;
        hc6Var.d = v4bVar.c;
        hc6Var.e = v4bVar.d;
        hc6Var.f = j2;
        hc6Var.g = v4bVar.b;
        ic6 ic6Var = new ic6(hc6Var);
        this.n.getClass();
        this.h.q(ic6Var, yi2Var.c, this.a, yi2Var.d, yi2Var.e, yi2Var.f, yi2Var.h, yi2Var.n);
        this.f.r(this);
    }

    @Override
    public final void g() {
        oz6 oz6Var = this.r;
        oz6Var.g();
        this.y.C();
        if (!oz6Var.X()) {
            xb3 xb3Var = this.e;
            ki0 ki0Var = xb3Var.l;
            if (ki0Var == null) {
                xb3Var.a.g();
                return;
            }
            throw ki0Var;
        }
    }

    @Override
    public final boolean i() {
        if (!y() && this.y.A(this.S)) {
            return true;
        }
        return false;
    }

    @Override
    public final int m(long j) {
        boolean z;
        if (!this.P && z()) {
            z = true;
        } else {
            z = false;
        }
        if (y() || z || this.Q) {
            return 0;
        }
        boolean z2 = this.S;
        rv9 rv9Var = this.y;
        int x = rv9Var.x(j, z2);
        qh0 qh0Var = this.M;
        if (qh0Var != null) {
            x = Math.min(x, qh0Var.e(0) - rv9Var.v());
        }
        rv9Var.L(x);
        A();
        return x;
    }

    @Override
    public final int p(pk4 pk4Var, ab3 ab3Var, int i) {
        boolean z;
        if (!this.P && z()) {
            z = true;
        } else {
            z = false;
        }
        if (!y() && !z && !this.Q) {
            qh0 qh0Var = this.M;
            rv9 rv9Var = this.y;
            if (qh0Var == null || qh0Var.e(0) > rv9Var.v()) {
                A();
                return rv9Var.F(pk4Var, ab3Var, i, this.S);
            }
            return -3;
        }
        return -3;
    }

    public final qh0 r(int i) {
        ArrayList arrayList = this.w;
        qh0 qh0Var = (qh0) arrayList.get(i);
        ifc.Y(i, arrayList.size(), arrayList);
        this.L = Math.max(this.L, arrayList.size());
        int i2 = 0;
        this.y.o(qh0Var.e(0));
        while (true) {
            rv9[] rv9VarArr = this.E;
            if (i2 < rv9VarArr.length) {
                rv9 rv9Var = rv9VarArr[i2];
                i2++;
                rv9Var.o(qh0Var.e(i2));
            } else {
                return qh0Var;
            }
        }
    }

    @Override
    public final boolean s(defpackage.wc6 r60) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dj2.s(wc6):boolean");
    }

    @Override
    public final long t() {
        if (this.S) {
            return Long.MIN_VALUE;
        }
        if (y()) {
            return this.J;
        }
        long j = this.K;
        qh0 v = v();
        if (!v.d()) {
            ArrayList arrayList = this.w;
            if (arrayList.size() > 1) {
                v = (qh0) b10.g(2, arrayList);
            } else {
                v = null;
            }
        }
        if (v != null) {
            j = Math.max(j, v.n);
        }
        return Math.max(j, this.y.s());
    }

    @Override
    public final void u(long j) {
        int size;
        boolean z;
        oz6 oz6Var = this.r;
        if (!oz6Var.T() && !y()) {
            boolean X = oz6Var.X();
            List list = this.x;
            xb3 xb3Var = this.e;
            boolean z2 = false;
            ArrayList arrayList = this.w;
            if (X) {
                yi2 yi2Var = this.G;
                yi2Var.getClass();
                boolean z3 = yi2Var instanceof qh0;
                if (!z3 || !x(arrayList.size() - 1)) {
                    long j2 = this.R;
                    if (j2 == Long.MIN_VALUE || yi2Var.h < j2) {
                        if (xb3Var.l == null) {
                            z2 = xb3Var.i.g(j, yi2Var, list);
                        }
                        if (!z2) {
                            return;
                        }
                    }
                    oz6Var.v();
                    if (z3) {
                        this.M = (qh0) yi2Var;
                        return;
                    }
                    return;
                }
                return;
            }
            int size2 = arrayList.size();
            if (xb3Var.l == null && xb3Var.i.length() >= 2) {
                size = xb3Var.i.k(j, list);
            } else {
                size = list.size();
            }
            int min = Math.min(size2, size);
            if (this.R != Long.MIN_VALUE) {
                z = false;
                while (min > 0 && ((qh0) arrayList.get(min - 1)).h >= this.R) {
                    min--;
                    z = true;
                }
            } else {
                z = false;
            }
            if (min < arrayList.size()) {
                kze.p(!oz6Var.X());
                int size3 = arrayList.size();
                while (true) {
                    if (min < size3) {
                        if (!x(min)) {
                            break;
                        }
                        min++;
                    } else {
                        min = -1;
                        break;
                    }
                }
                if (min != -1) {
                    long j3 = v().n;
                    qh0 r = r(min);
                    if (arrayList.isEmpty()) {
                        this.J = this.K;
                    }
                    this.S = false;
                    this.h.C(r.h, this.a, j3);
                }
            }
            if (z) {
                this.J = -9223372036854775807L;
                this.S = true;
            }
        }
    }

    public final qh0 v() {
        return (qh0) b10.g(1, this.w);
    }

    @Override
    public final void w(nc6 nc6Var, long j, long j2, boolean z) {
        yi2 yi2Var = (yi2) nc6Var;
        this.G = null;
        this.M = null;
        hc6 hc6Var = new hc6(yi2Var.a, yi2Var.b, j);
        v4b v4bVar = yi2Var.r;
        hc6Var.d = v4bVar.c;
        hc6Var.e = v4bVar.d;
        hc6Var.f = j2;
        hc6Var.g = v4bVar.b;
        ic6 ic6Var = new ic6(hc6Var);
        this.n.getClass();
        this.h.o(ic6Var, yi2Var.c, this.a, yi2Var.d, yi2Var.e, yi2Var.f, yi2Var.h, yi2Var.n);
        if (!z) {
            if (y()) {
                this.y.G(false);
                for (rv9 rv9Var : this.E) {
                    rv9Var.G(false);
                }
            } else if (yi2Var instanceof qh0) {
                ArrayList arrayList = this.w;
                r(arrayList.size() - 1);
                if (arrayList.isEmpty()) {
                    this.J = this.K;
                }
            }
            this.f.r(this);
        }
    }

    public final boolean x(int i) {
        int v;
        qh0 qh0Var = (qh0) this.w.get(i);
        if (this.y.v() <= qh0Var.e(0)) {
            int i2 = 0;
            do {
                rv9[] rv9VarArr = this.E;
                if (i2 >= rv9VarArr.length) {
                    return false;
                }
                v = rv9VarArr[i2].v();
                i2++;
            } while (v <= qh0Var.e(i2));
            return true;
        }
        return true;
    }

    public final boolean y() {
        if (this.J != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    public final boolean z() {
        if ((this.N || this.O) && !this.S && !this.r.T()) {
            return true;
        }
        return false;
    }
}
