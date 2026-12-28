package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
public final class qj2 implements f1a, oga, gh6, kh6 {
    public final d1a[] H;
    public final v37 I;
    public lj2 J;
    public dt4 K;
    public d83 L;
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
    public final dt4[] c;
    public final boolean[] d;
    public final yc3 e;
    public final d83 f;
    public final wq h;
    public final k4i n;
    public final w37 r;
    public final e51 s;
    public final ArrayList w;
    public final List x;
    public final d1a y;

    public qj2(int i, int[] iArr, dt4[] dt4VarArr, yc3 yc3Var, d83 d83Var, bl2 bl2Var, long j, ev3 ev3Var, bv3 bv3Var, k4i k4iVar, wq wqVar, boolean z, long j2, wh9 wh9Var) {
        w37 w37Var;
        this.a = i;
        this.b = iArr;
        this.c = dt4VarArr;
        this.e = yc3Var;
        this.f = d83Var;
        this.h = wqVar;
        this.n = k4iVar;
        if (wh9Var != null) {
            w37Var = new w37(wh9Var, (byte) 5);
        } else {
            w37Var = new w37("ChunkSampleStream");
        }
        this.r = w37Var;
        this.s = new e51((byte) 3);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.H = new d1a[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        d1a[] d1aVarArr = new d1a[i2];
        ev3Var.getClass();
        d1a d1aVar = new d1a(bl2Var, ev3Var, bv3Var);
        this.y = d1aVar;
        iArr2[0] = i;
        d1aVarArr[0] = d1aVar;
        int i3 = 0;
        while (i3 < length) {
            d1a d1aVar2 = new d1a(bl2Var, null, null);
            this.H[i3] = d1aVar2;
            int i4 = i3 + 1;
            d1aVarArr[i4] = d1aVar2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.I = new v37(iArr2, d1aVarArr, (byte) 7);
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
                dt4 dt4Var = pi0Var.d;
                if (!dt4Var.equals(this.K)) {
                    this.h.i(this.a, dt4Var, pi0Var.e, pi0Var.f, pi0Var.h);
                }
                this.K = dt4Var;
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

    public final void D(d83 d83Var) {
        d1a[] d1aVarArr;
        this.L = d83Var;
        d1a d1aVar = this.y;
        d1aVar.l();
        yu3 yu3Var = d1aVar.h;
        if (yu3Var != null) {
            yu3Var.c(d1aVar.e);
            d1aVar.h = null;
            d1aVar.g = null;
        }
        for (d1a d1aVar2 : this.H) {
            d1aVar2.l();
            yu3 yu3Var2 = d1aVar2.h;
            if (yu3Var2 != null) {
                yu3Var2.c(d1aVar2.e);
                d1aVar2.h = null;
                d1aVar2.g = null;
            }
        }
        this.r.Y(this);
    }

    @Override
    public final void E(jh6 jh6Var, long j, long j2) {
        lj2 lj2Var = (lj2) jh6Var;
        this.J = null;
        yc3 yc3Var = this.e;
        wc3[] wc3VarArr = yc3Var.h;
        if (lj2Var instanceof hw5) {
            int e = yc3Var.i.e(((hw5) lj2Var).d);
            wc3 wc3Var = wc3VarArr[e];
            if (wc3Var.d == null) {
                f51 f51Var = wc3Var.a;
                f51Var.getClass();
                mj2 a = f51Var.a();
                if (a != null) {
                    bk9 bk9Var = wc3Var.b;
                    wc3VarArr[e] = new wc3(wc3Var.e, bk9Var, wc3Var.c, wc3Var.a, wc3Var.f, new ti2(a, bk9Var.c, (byte) 1));
                }
            }
        }
        ro8 ro8Var = yc3Var.g;
        if (ro8Var != null) {
            long j3 = ro8Var.d;
            if (j3 == -9223372036854775807L || lj2Var.n > j3) {
                ro8Var.d = lj2Var.n;
            }
            ro8Var.e.h = true;
        }
        dh6 dh6Var = new dh6(lj2Var.a, lj2Var.b, j);
        cab cabVar = lj2Var.r;
        dh6Var.d = cabVar.c;
        dh6Var.e = cabVar.d;
        dh6Var.f = j2;
        dh6Var.g = cabVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        this.n.getClass();
        this.h.r(eh6Var, lj2Var.c, this.a, lj2Var.d, lj2Var.e, lj2Var.f, lj2Var.h, lj2Var.n);
        this.f.p(this);
    }

    public final void F(long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qj2.F(long):void");
    }

    @Override
    public final void R(jh6 jh6Var, long j, long j2, int i) {
        lj2 lj2Var = (lj2) jh6Var;
        dh6 dh6Var = new dh6(lj2Var.a, lj2Var.b, j);
        if (i != 0) {
            cab cabVar = lj2Var.r;
            dh6Var.d = cabVar.c;
            dh6Var.e = cabVar.d;
            dh6Var.f = j2;
            dh6Var.g = cabVar.b;
        }
        this.h.v(new eh6(dh6Var), lj2Var.c, this.a, lj2Var.d, lj2Var.e, lj2Var.f, lj2Var.h, lj2Var.n, i);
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
        d1a[] d1aVarArr;
        d1a d1aVar = this.y;
        d1aVar.G(true);
        yu3 yu3Var = d1aVar.h;
        if (yu3Var != null) {
            yu3Var.c(d1aVar.e);
            d1aVar.h = null;
            d1aVar.g = null;
        }
        for (d1a d1aVar2 : this.H) {
            d1aVar2.G(true);
            yu3 yu3Var2 = d1aVar2.h;
            if (yu3Var2 != null) {
                yu3Var2.c(d1aVar2.e);
                d1aVar2.h = null;
                d1aVar2.g = null;
            }
        }
        for (wc3 wc3Var : this.e.h) {
            f51 f51Var = wc3Var.a;
            if (f51Var != null) {
                f51Var.a.release();
            }
        }
        d83 d83Var = this.L;
        if (d83Var != null) {
            synchronized (d83Var) {
                ro8 ro8Var = (ro8) d83Var.H.remove(this);
                if (ro8Var != null) {
                    d1a d1aVar3 = ro8Var.a;
                    d1aVar3.G(true);
                    yu3 yu3Var3 = d1aVar3.h;
                    if (yu3Var3 != null) {
                        yu3Var3.c(null);
                        d1aVar3.h = null;
                        d1aVar3.g = null;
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
        w37 w37Var = this.r;
        w37Var.e();
        this.y.C();
        if (!w37Var.T()) {
            yc3 yc3Var = this.e;
            jj0 jj0Var = yc3Var.l;
            if (jj0Var == null) {
                yc3Var.a.e();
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
    public final void i(jh6 jh6Var, long j, long j2, boolean z) {
        lj2 lj2Var = (lj2) jh6Var;
        this.J = null;
        this.P = null;
        dh6 dh6Var = new dh6(lj2Var.a, lj2Var.b, j);
        cab cabVar = lj2Var.r;
        dh6Var.d = cabVar.c;
        dh6Var.e = cabVar.d;
        dh6Var.f = j2;
        dh6Var.g = cabVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        this.n.getClass();
        this.h.o(eh6Var, lj2Var.c, this.a, lj2Var.d, lj2Var.e, lj2Var.f, lj2Var.h, lj2Var.n);
        if (!z) {
            if (z()) {
                this.y.G(false);
                for (d1a d1aVar : this.H) {
                    d1aVar.G(false);
                }
            } else if (lj2Var instanceof pi0) {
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
        d1a d1aVar = this.y;
        int x = d1aVar.x(j, z2);
        pi0 pi0Var = this.P;
        if (pi0Var != null) {
            x = Math.min(x, pi0Var.d(0) - d1aVar.v());
        }
        d1aVar.L(x);
        B();
        return x;
    }

    @Override
    public final int p(dy3 dy3Var, wb3 wb3Var, int i) {
        boolean z;
        if (!this.S && A()) {
            z = true;
        } else {
            z = false;
        }
        if (!z() && !z && !this.T) {
            pi0 pi0Var = this.P;
            d1a d1aVar = this.y;
            if (pi0Var == null || pi0Var.d(0) > d1aVar.v()) {
                B();
                return d1aVar.F(dy3Var, wb3Var, i, this.V);
            }
            return -3;
        }
        return -3;
    }

    @Override
    public final defpackage.hh6 p0(defpackage.jh6 r28, long r29, long r31, java.io.IOException r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qj2.p0(jh6, long, long, java.io.IOException, int):hh6");
    }

    @Override
    public final boolean t(defpackage.sh6 r60) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qj2.t(sh6):boolean");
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
        w37 w37Var = this.r;
        if (!w37Var.Q() && !z()) {
            boolean T = w37Var.T();
            List list = this.x;
            yc3 yc3Var = this.e;
            boolean z2 = false;
            ArrayList arrayList = this.w;
            if (T) {
                lj2 lj2Var = this.J;
                lj2Var.getClass();
                boolean z3 = lj2Var instanceof pi0;
                if (!z3 || !y(arrayList.size() - 1)) {
                    long j2 = this.U;
                    if (j2 == Long.MIN_VALUE || lj2Var.h < j2) {
                        if (yc3Var.l == null) {
                            z2 = yc3Var.i.g(j, lj2Var, list);
                        }
                        if (!z2) {
                            return;
                        }
                    }
                    w37Var.v();
                    if (z3) {
                        this.P = (pi0) lj2Var;
                        return;
                    }
                    return;
                }
                return;
            }
            int size2 = arrayList.size();
            if (yc3Var.l == null && yc3Var.i.length() >= 2) {
                size = yc3Var.i.k(j, list);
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
                evh.q(!w37Var.T());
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
        t7f.d0(i, arrayList.size(), arrayList);
        this.O = Math.max(this.O, arrayList.size());
        int i2 = 0;
        this.y.o(pi0Var.d(0));
        while (true) {
            d1a[] d1aVarArr = this.H;
            if (i2 < d1aVarArr.length) {
                d1a d1aVar = d1aVarArr[i2];
                i2++;
                d1aVar.o(pi0Var.d(i2));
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
                d1a[] d1aVarArr = this.H;
                if (i2 >= d1aVarArr.length) {
                    return false;
                }
                v = d1aVarArr[i2].v();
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
