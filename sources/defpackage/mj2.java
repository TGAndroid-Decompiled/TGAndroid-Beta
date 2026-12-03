package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
public final class mj2 implements ky9, vda, me6, qe6 {
    public final iy9[] E;
    public final bj2 F;
    public hj2 G;
    public er4 H;
    public d83 I;
    public long J;
    public long K;
    public int L;
    public oh0 M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public long R;
    public boolean S;
    public final int a;
    public final int[] b;
    public final er4[] c;
    public final boolean[] d;
    public final pc3 e;
    public final d83 f;
    public final xp h;
    public final qdf n;
    public final p17 r;
    public final m41 s;
    public final ArrayList w;
    public final List x;
    public final iy9 y;

    public mj2(int i, int[] iArr, er4[] er4VarArr, pc3 pc3Var, d83 d83Var, p17 p17Var, long j, rt3 rt3Var, ot3 ot3Var, qdf qdfVar, xp xpVar, boolean z, long j2, bf9 bf9Var) {
        p17 p17Var2;
        this.a = i;
        this.b = iArr;
        this.c = er4VarArr;
        this.e = pc3Var;
        this.f = d83Var;
        this.h = xpVar;
        this.n = qdfVar;
        if (bf9Var != null) {
            p17Var2 = new p17(bf9Var, (byte) 5);
        } else {
            p17Var2 = new p17("ChunkSampleStream");
        }
        this.r = p17Var2;
        this.s = new m41((byte) 2);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.E = new iy9[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        iy9[] iy9VarArr = new iy9[i2];
        rt3Var.getClass();
        iy9 iy9Var = new iy9(p17Var, rt3Var, ot3Var);
        this.y = iy9Var;
        iArr2[0] = i;
        iy9VarArr[0] = iy9Var;
        int i3 = 0;
        while (i3 < length) {
            iy9 iy9Var2 = new iy9(p17Var, null, null);
            this.E[i3] = iy9Var2;
            int i4 = i3 + 1;
            iy9VarArr[i4] = iy9Var2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.F = new bj2(iArr2, iy9VarArr, (byte) 8);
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
                oh0 oh0Var = (oh0) this.w.get(i);
                er4 er4Var = oh0Var.d;
                if (!er4Var.equals(this.H)) {
                    this.h.i(this.a, er4Var, oh0Var.e, oh0Var.f, oh0Var.h);
                }
                this.H = er4Var;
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
        } while (((oh0) arrayList.get(i2)).d(0) <= i);
        return i2 - 1;
    }

    public final void C(d83 d83Var) {
        iy9[] iy9VarArr;
        this.I = d83Var;
        iy9 iy9Var = this.y;
        iy9Var.l();
        lt3 lt3Var = iy9Var.h;
        if (lt3Var != null) {
            lt3Var.c(iy9Var.e);
            iy9Var.h = null;
            iy9Var.g = null;
        }
        for (iy9 iy9Var2 : this.E) {
            iy9Var2.l();
            lt3 lt3Var2 = iy9Var2.h;
            if (lt3Var2 != null) {
                lt3Var2.c(iy9Var2.e);
                iy9Var2.h = null;
                iy9Var2.g = null;
            }
        }
        this.r.h0(this);
    }

    @Override
    public final void R0(pe6 pe6Var, long j, long j2, int i) {
        hj2 hj2Var = (hj2) pe6Var;
        je6 je6Var = new je6(hj2Var.a, hj2Var.b, j);
        if (i != 0) {
            u7b u7bVar = hj2Var.r;
            je6Var.d = u7bVar.c;
            je6Var.e = u7bVar.d;
            je6Var.f = j2;
            je6Var.g = u7bVar.b;
        }
        this.h.v(new ke6(je6Var), hj2Var.c, this.a, hj2Var.d, hj2Var.e, hj2Var.f, hj2Var.h, hj2Var.n, i);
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
        iy9[] iy9VarArr;
        iy9 iy9Var = this.y;
        iy9Var.G(true);
        lt3 lt3Var = iy9Var.h;
        if (lt3Var != null) {
            lt3Var.c(iy9Var.e);
            iy9Var.h = null;
            iy9Var.g = null;
        }
        for (iy9 iy9Var2 : this.E) {
            iy9Var2.G(true);
            lt3 lt3Var2 = iy9Var2.h;
            if (lt3Var2 != null) {
                lt3Var2.c(iy9Var2.e);
                iy9Var2.h = null;
                iy9Var2.g = null;
            }
        }
        for (nc3 nc3Var : this.e.h) {
            n41 n41Var = nc3Var.a;
            if (n41Var != null) {
                n41Var.a.release();
            }
        }
        d83 d83Var = this.I;
        if (d83Var != null) {
            synchronized (d83Var) {
                ll8 ll8Var = (ll8) d83Var.E.remove(this);
                if (ll8Var != null) {
                    iy9 iy9Var3 = ll8Var.a;
                    iy9Var3.G(true);
                    lt3 lt3Var3 = iy9Var3.h;
                    if (lt3Var3 != null) {
                        lt3Var3.c(null);
                        iy9Var3.h = null;
                        iy9Var3.g = null;
                    }
                }
            }
        }
    }

    @Override
    public final defpackage.ne6 c2(defpackage.pe6 r28, long r29, long r31, java.io.IOException r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj2.c2(pe6, long, long, java.io.IOException, int):ne6");
    }

    @Override
    public final long e() {
        if (y()) {
            return this.J;
        }
        if (this.S) {
            return Long.MIN_VALUE;
        }
        return v().n;
    }

    @Override
    public final boolean f() {
        return this.r.Z();
    }

    @Override
    public final void f0(pe6 pe6Var, long j, long j2) {
        hj2 hj2Var = (hj2) pe6Var;
        this.G = null;
        pc3 pc3Var = this.e;
        nc3[] nc3VarArr = pc3Var.h;
        if (hj2Var instanceof mt5) {
            int e = pc3Var.i.e(((mt5) hj2Var).d);
            nc3 nc3Var = nc3VarArr[e];
            if (nc3Var.d == null) {
                n41 n41Var = nc3Var.a;
                n41Var.getClass();
                ij2 a = n41Var.a();
                if (a != null) {
                    fh9 fh9Var = nc3Var.b;
                    nc3VarArr[e] = new nc3(nc3Var.e, fh9Var, nc3Var.c, nc3Var.a, nc3Var.f, new pi2(a, fh9Var.c, (byte) 1));
                }
            }
        }
        ll8 ll8Var = pc3Var.g;
        if (ll8Var != null) {
            long j3 = ll8Var.d;
            if (j3 == -9223372036854775807L || hj2Var.n > j3) {
                ll8Var.d = hj2Var.n;
            }
            ll8Var.e.h = true;
        }
        je6 je6Var = new je6(hj2Var.a, hj2Var.b, j);
        u7b u7bVar = hj2Var.r;
        je6Var.d = u7bVar.c;
        je6Var.e = u7bVar.d;
        je6Var.f = j2;
        je6Var.g = u7bVar.b;
        ke6 ke6Var = new ke6(je6Var);
        this.n.getClass();
        this.h.q(ke6Var, hj2Var.c, this.a, hj2Var.d, hj2Var.e, hj2Var.f, hj2Var.h, hj2Var.n);
        this.f.t(this);
    }

    @Override
    public final void g() {
        p17 p17Var = this.r;
        p17Var.g();
        this.y.C();
        if (!p17Var.Z()) {
            pc3 pc3Var = this.e;
            ii0 ii0Var = pc3Var.l;
            if (ii0Var == null) {
                pc3Var.a.g();
                return;
            }
            throw ii0Var;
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
        iy9 iy9Var = this.y;
        int x = iy9Var.x(j, z2);
        oh0 oh0Var = this.M;
        if (oh0Var != null) {
            x = Math.min(x, oh0Var.d(0) - iy9Var.v());
        }
        iy9Var.L(x);
        A();
        return x;
    }

    @Override
    public final int p(em4 em4Var, sb3 sb3Var, int i) {
        boolean z;
        if (!this.P && z()) {
            z = true;
        } else {
            z = false;
        }
        if (!y() && !z && !this.Q) {
            oh0 oh0Var = this.M;
            iy9 iy9Var = this.y;
            if (oh0Var == null || oh0Var.d(0) > iy9Var.v()) {
                A();
                return iy9Var.F(em4Var, sb3Var, i, this.S);
            }
            return -3;
        }
        return -3;
    }

    @Override
    public final boolean r(defpackage.ye6 r60) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj2.r(ye6):boolean");
    }

    @Override
    public final long s() {
        if (this.S) {
            return Long.MIN_VALUE;
        }
        if (y()) {
            return this.J;
        }
        long j = this.K;
        oh0 v = v();
        if (!v.c()) {
            ArrayList arrayList = this.w;
            if (arrayList.size() > 1) {
                v = (oh0) a10.g(2, arrayList);
            } else {
                v = null;
            }
        }
        if (v != null) {
            j = Math.max(j, v.n);
        }
        return Math.max(j, this.y.s());
    }

    public final oh0 t(int i) {
        ArrayList arrayList = this.w;
        oh0 oh0Var = (oh0) arrayList.get(i);
        hic.Y(i, arrayList.size(), arrayList);
        this.L = Math.max(this.L, arrayList.size());
        int i2 = 0;
        this.y.o(oh0Var.d(0));
        while (true) {
            iy9[] iy9VarArr = this.E;
            if (i2 < iy9VarArr.length) {
                iy9 iy9Var = iy9VarArr[i2];
                i2++;
                iy9Var.o(oh0Var.d(i2));
            } else {
                return oh0Var;
            }
        }
    }

    @Override
    public final void u(long j) {
        int size;
        boolean z;
        p17 p17Var = this.r;
        if (!p17Var.V() && !y()) {
            boolean Z = p17Var.Z();
            List list = this.x;
            pc3 pc3Var = this.e;
            boolean z2 = false;
            ArrayList arrayList = this.w;
            if (Z) {
                hj2 hj2Var = this.G;
                hj2Var.getClass();
                boolean z3 = hj2Var instanceof oh0;
                if (!z3 || !x(arrayList.size() - 1)) {
                    long j2 = this.R;
                    if (j2 == Long.MIN_VALUE || hj2Var.h < j2) {
                        if (pc3Var.l == null) {
                            z2 = pc3Var.i.g(j, hj2Var, list);
                        }
                        if (!z2) {
                            return;
                        }
                    }
                    p17Var.w();
                    if (z3) {
                        this.M = (oh0) hj2Var;
                        return;
                    }
                    return;
                }
                return;
            }
            int size2 = arrayList.size();
            if (pc3Var.l == null && pc3Var.i.length() >= 2) {
                size = pc3Var.i.k(j, list);
            } else {
                size = list.size();
            }
            int min = Math.min(size2, size);
            if (this.R != Long.MIN_VALUE) {
                z = false;
                while (min > 0 && ((oh0) arrayList.get(min - 1)).h >= this.R) {
                    min--;
                    z = true;
                }
            } else {
                z = false;
            }
            if (min < arrayList.size()) {
                v2f.p(!p17Var.Z());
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
                    oh0 t = t(min);
                    if (arrayList.isEmpty()) {
                        this.J = this.K;
                    }
                    this.S = false;
                    this.h.B(t.h, this.a, j3);
                }
            }
            if (z) {
                this.J = -9223372036854775807L;
                this.S = true;
            }
        }
    }

    public final oh0 v() {
        return (oh0) a10.g(1, this.w);
    }

    @Override
    public final void w(pe6 pe6Var, long j, long j2, boolean z) {
        hj2 hj2Var = (hj2) pe6Var;
        this.G = null;
        this.M = null;
        je6 je6Var = new je6(hj2Var.a, hj2Var.b, j);
        u7b u7bVar = hj2Var.r;
        je6Var.d = u7bVar.c;
        je6Var.e = u7bVar.d;
        je6Var.f = j2;
        je6Var.g = u7bVar.b;
        ke6 ke6Var = new ke6(je6Var);
        this.n.getClass();
        this.h.o(ke6Var, hj2Var.c, this.a, hj2Var.d, hj2Var.e, hj2Var.f, hj2Var.h, hj2Var.n);
        if (!z) {
            if (y()) {
                this.y.G(false);
                for (iy9 iy9Var : this.E) {
                    iy9Var.G(false);
                }
            } else if (hj2Var instanceof oh0) {
                ArrayList arrayList = this.w;
                t(arrayList.size() - 1);
                if (arrayList.isEmpty()) {
                    this.J = this.K;
                }
            }
            this.f.t(this);
        }
    }

    public final boolean x(int i) {
        int v;
        oh0 oh0Var = (oh0) this.w.get(i);
        if (this.y.v() <= oh0Var.d(0)) {
            int i2 = 0;
            do {
                iy9[] iy9VarArr = this.E;
                if (i2 >= iy9VarArr.length) {
                    return false;
                }
                v = iy9VarArr[i2].v();
                i2++;
            } while (v <= oh0Var.d(i2));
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
        if ((this.N || this.O) && !this.S && !this.r.V()) {
            return true;
        }
        return false;
    }
}
