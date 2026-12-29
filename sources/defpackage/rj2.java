package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
public final class rj2 implements y2a, iia, kh6, oh6 {
    public final w2a[] H;
    public final c57 I;
    public mj2 J;
    public et4 K;
    public e83 L;
    public long M;
    public long N;
    public int O;
    public pi0 P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public long U;
    public boolean V;
    public final int a;
    public final int[] b;
    public final et4[] c;
    public final boolean[] d;
    public final zc3 e;
    public final e83 f;
    public final wq h;
    public final d8i n;
    public final d57 r;
    public final f51 s;
    public final ArrayList w;
    public final List x;
    public final w2a y;

    public rj2(int i, int[] iArr, et4[] et4VarArr, zc3 zc3Var, e83 e83Var, cl2 cl2Var, long j, fv3 fv3Var, cv3 cv3Var, d8i d8iVar, wq wqVar, boolean z, long j2, oj9 oj9Var) {
        d57 d57Var;
        this.a = i;
        this.b = iArr;
        this.c = et4VarArr;
        this.e = zc3Var;
        this.f = e83Var;
        this.h = wqVar;
        this.n = d8iVar;
        if (oj9Var != null) {
            d57Var = new d57(oj9Var, (byte) 5);
        } else {
            d57Var = new d57("ChunkSampleStream");
        }
        this.r = d57Var;
        this.s = new f51((byte) 3);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.H = new w2a[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        w2a[] w2aVarArr = new w2a[i2];
        fv3Var.getClass();
        w2a w2aVar = new w2a(cl2Var, fv3Var, cv3Var);
        this.y = w2aVar;
        iArr2[0] = i;
        w2aVarArr[0] = w2aVar;
        int i3 = 0;
        while (i3 < length) {
            w2a w2aVar2 = new w2a(cl2Var, null, null);
            this.H[i3] = w2aVar2;
            int i4 = i3 + 1;
            w2aVarArr[i4] = w2aVar2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.I = new c57(iArr2, w2aVarArr, (byte) 7);
        this.M = j;
        this.N = j;
        this.U = Long.MIN_VALUE;
        this.Q = z;
        if (z && j2 != -9223372036854775807L) {
            this.Q = false;
            this.R = j2 < j;
        }
    }

    public final boolean A() {
        if ((this.Q || this.R) && !this.V && !this.r.Q()) {
            return true;
        }
        return false;
    }

    public final void B() {
        int C = C(this.y.v(), this.O - 1);
        while (true) {
            int i = this.O;
            if (i <= C) {
                this.O = i + 1;
                pi0 pi0Var = (pi0) this.w.get(i);
                et4 et4Var = pi0Var.d;
                if (!et4Var.equals(this.K)) {
                    this.h.i(this.a, et4Var, pi0Var.e, pi0Var.f, pi0Var.h);
                }
                this.K = et4Var;
            } else {
                return;
            }
        }
    }

    public final int C(int i, int i2) {
        ArrayList arrayList;
        do {
            i2++;
            arrayList = this.w;
            if (i2 >= arrayList.size()) {
                return arrayList.size() - 1;
            }
        } while (((pi0) arrayList.get(i2)).d(0) <= i);
        return i2 - 1;
    }

    public final void D(e83 e83Var) {
        w2a[] w2aVarArr;
        this.L = e83Var;
        w2a w2aVar = this.y;
        w2aVar.l();
        zu3 zu3Var = w2aVar.h;
        if (zu3Var != null) {
            zu3Var.c(w2aVar.e);
            w2aVar.h = null;
            w2aVar.g = null;
        }
        for (w2a w2aVar2 : this.H) {
            w2aVar2.l();
            zu3 zu3Var2 = w2aVar2.h;
            if (zu3Var2 != null) {
                zu3Var2.c(w2aVar2.e);
                w2aVar2.h = null;
                w2aVar2.g = null;
            }
        }
        this.r.Y(this);
    }

    @Override
    public final void E(nh6 nh6Var, long j, long j2) {
        mj2 mj2Var = (mj2) nh6Var;
        this.J = null;
        zc3 zc3Var = this.e;
        xc3[] xc3VarArr = zc3Var.h;
        if (mj2Var instanceof jw5) {
            int e = zc3Var.i.e(((jw5) mj2Var).d);
            xc3 xc3Var = xc3VarArr[e];
            if (xc3Var.d == null) {
                g51 g51Var = xc3Var.a;
                g51Var.getClass();
                nj2 a = g51Var.a();
                if (a != null) {
                    tl9 tl9Var = xc3Var.b;
                    xc3VarArr[e] = new xc3(xc3Var.e, tl9Var, xc3Var.c, xc3Var.a, xc3Var.f, new ui2(a, tl9Var.c, (byte) 1));
                }
            }
        }
        jq8 jq8Var = zc3Var.g;
        if (jq8Var != null) {
            long j3 = jq8Var.d;
            if (j3 == -9223372036854775807L || mj2Var.n > j3) {
                jq8Var.d = mj2Var.n;
            }
            jq8Var.e.h = true;
        }
        hh6 hh6Var = new hh6(mj2Var.a, mj2Var.b, j);
        vbb vbbVar = mj2Var.r;
        hh6Var.d = vbbVar.c;
        hh6Var.e = vbbVar.d;
        hh6Var.f = j2;
        hh6Var.g = vbbVar.b;
        ih6 ih6Var = new ih6(hh6Var);
        this.n.getClass();
        this.h.r(ih6Var, mj2Var.c, this.a, mj2Var.d, mj2Var.e, mj2Var.f, mj2Var.h, mj2Var.n);
        this.f.p(this);
    }

    public final void F(long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rj2.F(long):void");
    }

    @Override
    public final void R(nh6 nh6Var, long j, long j2, int i) {
        mj2 mj2Var = (mj2) nh6Var;
        hh6 hh6Var = new hh6(mj2Var.a, mj2Var.b, j);
        if (i != 0) {
            vbb vbbVar = mj2Var.r;
            hh6Var.d = vbbVar.c;
            hh6Var.e = vbbVar.d;
            hh6Var.f = j2;
            hh6Var.g = vbbVar.b;
        }
        this.h.v(new ih6(hh6Var), mj2Var.c, this.a, mj2Var.d, mj2Var.e, mj2Var.f, mj2Var.h, mj2Var.n, i);
    }

    @Override
    public final int a() {
        if (this.Q) {
            return 2;
        }
        if (this.R) {
            return 4;
        }
        return 0;
    }

    @Override
    public final void c() {
        w2a[] w2aVarArr;
        w2a w2aVar = this.y;
        w2aVar.G(true);
        zu3 zu3Var = w2aVar.h;
        if (zu3Var != null) {
            zu3Var.c(w2aVar.e);
            w2aVar.h = null;
            w2aVar.g = null;
        }
        for (w2a w2aVar2 : this.H) {
            w2aVar2.G(true);
            zu3 zu3Var2 = w2aVar2.h;
            if (zu3Var2 != null) {
                zu3Var2.c(w2aVar2.e);
                w2aVar2.h = null;
                w2aVar2.g = null;
            }
        }
        for (xc3 xc3Var : this.e.h) {
            g51 g51Var = xc3Var.a;
            if (g51Var != null) {
                g51Var.a.release();
            }
        }
        e83 e83Var = this.L;
        if (e83Var != null) {
            synchronized (e83Var) {
                jq8 jq8Var = (jq8) e83Var.H.remove(this);
                if (jq8Var != null) {
                    w2a w2aVar3 = jq8Var.a;
                    w2aVar3.G(true);
                    zu3 zu3Var3 = w2aVar3.h;
                    if (zu3Var3 != null) {
                        zu3Var3.c(null);
                        w2aVar3.h = null;
                        w2aVar3.g = null;
                    }
                }
            }
        }
    }

    @Override
    public final boolean d() {
        if (!z() && this.y.A(this.V)) {
            return true;
        }
        return false;
    }

    @Override
    public final void e() {
        d57 d57Var = this.r;
        d57Var.e();
        this.y.C();
        if (!d57Var.T()) {
            zc3 zc3Var = this.e;
            jj0 jj0Var = zc3Var.l;
            if (jj0Var == null) {
                zc3Var.a.e();
                return;
            }
            throw jj0Var;
        }
    }

    @Override
    public final boolean f() {
        return this.r.T();
    }

    @Override
    public final void i(nh6 nh6Var, long j, long j2, boolean z) {
        mj2 mj2Var = (mj2) nh6Var;
        this.J = null;
        this.P = null;
        hh6 hh6Var = new hh6(mj2Var.a, mj2Var.b, j);
        vbb vbbVar = mj2Var.r;
        hh6Var.d = vbbVar.c;
        hh6Var.e = vbbVar.d;
        hh6Var.f = j2;
        hh6Var.g = vbbVar.b;
        ih6 ih6Var = new ih6(hh6Var);
        this.n.getClass();
        this.h.o(ih6Var, mj2Var.c, this.a, mj2Var.d, mj2Var.e, mj2Var.f, mj2Var.h, mj2Var.n);
        if (!z) {
            if (z()) {
                this.y.G(false);
                for (w2a w2aVar : this.H) {
                    w2aVar.G(false);
                }
            } else if (mj2Var instanceof pi0) {
                ArrayList arrayList = this.w;
                w(arrayList.size() - 1);
                if (arrayList.isEmpty()) {
                    this.M = this.N;
                }
            }
            this.f.p(this);
        }
    }

    @Override
    public final long j() {
        if (z()) {
            return this.M;
        }
        if (this.V) {
            return Long.MIN_VALUE;
        }
        return x().n;
    }

    @Override
    public final int o(long j) {
        boolean z;
        if (!this.S && A()) {
            z = true;
        } else {
            z = false;
        }
        if (z() || z || this.T) {
            return 0;
        }
        boolean z2 = this.V;
        w2a w2aVar = this.y;
        int x = w2aVar.x(j, z2);
        pi0 pi0Var = this.P;
        if (pi0Var != null) {
            x = Math.min(x, pi0Var.d(0) - w2aVar.v());
        }
        w2aVar.L(x);
        B();
        return x;
    }

    @Override
    public final defpackage.lh6 o0(defpackage.nh6 r28, long r29, long r31, java.io.IOException r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rj2.o0(nh6, long, long, java.io.IOException, int):lh6");
    }

    @Override
    public final int p(ey3 ey3Var, xb3 xb3Var, int i) {
        boolean z;
        if (!this.S && A()) {
            z = true;
        } else {
            z = false;
        }
        if (!z() && !z && !this.T) {
            pi0 pi0Var = this.P;
            w2a w2aVar = this.y;
            if (pi0Var == null || pi0Var.d(0) > w2aVar.v()) {
                B();
                return w2aVar.F(ey3Var, xb3Var, i, this.V);
            }
            return -3;
        }
        return -3;
    }

    @Override
    public final boolean t(defpackage.wh6 r60) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rj2.t(wh6):boolean");
    }

    @Override
    public final long u() {
        if (this.V) {
            return Long.MIN_VALUE;
        }
        if (z()) {
            return this.M;
        }
        long j = this.N;
        pi0 x = x();
        if (!x.c()) {
            ArrayList arrayList = this.w;
            if (arrayList.size() > 1) {
                x = (pi0) h50.g(2, arrayList);
            } else {
                x = null;
            }
        }
        if (x != null) {
            j = Math.max(j, x.n);
        }
        return Math.max(j, this.y.s());
    }

    @Override
    public final void v(long j) {
        int size;
        boolean z;
        d57 d57Var = this.r;
        if (!d57Var.Q() && !z()) {
            boolean T = d57Var.T();
            List list = this.x;
            zc3 zc3Var = this.e;
            boolean z2 = false;
            ArrayList arrayList = this.w;
            if (T) {
                mj2 mj2Var = this.J;
                mj2Var.getClass();
                boolean z3 = mj2Var instanceof pi0;
                if (!z3 || !y(arrayList.size() - 1)) {
                    long j2 = this.U;
                    if (j2 == Long.MIN_VALUE || mj2Var.h < j2) {
                        if (zc3Var.l == null) {
                            z2 = zc3Var.i.g(j, mj2Var, list);
                        }
                        if (!z2) {
                            return;
                        }
                    }
                    d57Var.v();
                    if (z3) {
                        this.P = (pi0) mj2Var;
                        return;
                    }
                    return;
                }
                return;
            }
            int size2 = arrayList.size();
            if (zc3Var.l == null && zc3Var.i.length() >= 2) {
                size = zc3Var.i.k(j, list);
            } else {
                size = list.size();
            }
            int min = Math.min(size2, size);
            if (this.U != Long.MIN_VALUE) {
                z = false;
                while (min > 0 && ((pi0) arrayList.get(min - 1)).h >= this.U) {
                    min--;
                    z = true;
                }
            } else {
                z = false;
            }
            if (min < arrayList.size()) {
                wyh.q(!d57Var.T());
                int size3 = arrayList.size();
                while (true) {
                    if (min < size3) {
                        if (!y(min)) {
                            break;
                        }
                        min++;
                    } else {
                        min = -1;
                        break;
                    }
                }
                if (min != -1) {
                    long j3 = x().n;
                    pi0 w = w(min);
                    if (arrayList.isEmpty()) {
                        this.M = this.N;
                    }
                    this.V = false;
                    this.h.B(w.h, this.a, j3);
                }
            }
            if (z) {
                this.M = -9223372036854775807L;
                this.V = true;
            }
        }
    }

    public final pi0 w(int i) {
        ArrayList arrayList = this.w;
        pi0 pi0Var = (pi0) arrayList.get(i);
        lbf.d0(i, arrayList.size(), arrayList);
        this.O = Math.max(this.O, arrayList.size());
        int i2 = 0;
        this.y.o(pi0Var.d(0));
        while (true) {
            w2a[] w2aVarArr = this.H;
            if (i2 < w2aVarArr.length) {
                w2a w2aVar = w2aVarArr[i2];
                i2++;
                w2aVar.o(pi0Var.d(i2));
            } else {
                return pi0Var;
            }
        }
    }

    public final pi0 x() {
        return (pi0) h50.g(1, this.w);
    }

    public final boolean y(int i) {
        int v;
        pi0 pi0Var = (pi0) this.w.get(i);
        if (this.y.v() <= pi0Var.d(0)) {
            int i2 = 0;
            do {
                w2a[] w2aVarArr = this.H;
                if (i2 >= w2aVarArr.length) {
                    return false;
                }
                v = w2aVarArr[i2].v();
                i2++;
            } while (v <= pi0Var.d(i2));
            return true;
        }
        return true;
    }

    public final boolean z() {
        if (this.M != -9223372036854775807L) {
            return true;
        }
        return false;
    }
}
