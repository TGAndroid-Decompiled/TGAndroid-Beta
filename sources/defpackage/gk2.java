package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
public final class gk2 implements x1a, iha, dh6, hh6 {
    public final v1a[] E;
    public final vj2 F;
    public bk2 G;
    public hs4 H;
    public y83 I;
    public long J;
    public long K;
    public int L;
    public zh0 M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public long R;
    public boolean S;
    public final int a;
    public final int[] b;
    public final hs4[] c;
    public final boolean[] d;
    public final kd3 e;
    public final y83 f;
    public final kq h;
    public final yhf n;
    public final v37 r;
    public final w41 s;
    public final ArrayList w;
    public final List x;
    public final v1a y;

    public gk2(int i, int[] iArr, hs4[] hs4VarArr, kd3 kd3Var, y83 y83Var, v37 v37Var, long j, ou3 ou3Var, lu3 lu3Var, yhf yhfVar, kq kqVar, boolean z, long j2, qi9 qi9Var) {
        v37 v37Var2;
        this.a = i;
        this.b = iArr;
        this.c = hs4VarArr;
        this.e = kd3Var;
        this.f = y83Var;
        this.h = kqVar;
        this.n = yhfVar;
        if (qi9Var != null) {
            v37Var2 = new v37(qi9Var, (byte) 5);
        } else {
            v37Var2 = new v37("ChunkSampleStream");
        }
        this.r = v37Var2;
        this.s = new w41((byte) 2);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.E = new v1a[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        v1a[] v1aVarArr = new v1a[i2];
        ou3Var.getClass();
        v1a v1aVar = new v1a(v37Var, ou3Var, lu3Var);
        this.y = v1aVar;
        iArr2[0] = i;
        v1aVarArr[0] = v1aVar;
        int i3 = 0;
        while (i3 < length) {
            v1a v1aVar2 = new v1a(v37Var, null, null);
            this.E[i3] = v1aVar2;
            int i4 = i3 + 1;
            v1aVarArr[i4] = v1aVar2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.F = new vj2(iArr2, v1aVarArr, (byte) 8);
        this.J = j;
        this.K = j;
        this.R = Long.MIN_VALUE;
        this.N = z;
        if (z && j2 != -9223372036854775807L) {
            this.N = false;
            this.O = j2 < j;
        }
    }

    public final boolean A(int i) {
        int v;
        zh0 zh0Var = (zh0) this.w.get(i);
        if (this.y.v() <= zh0Var.e(0)) {
            int i2 = 0;
            do {
                v1a[] v1aVarArr = this.E;
                if (i2 >= v1aVarArr.length) {
                    return false;
                }
                v = v1aVarArr[i2].v();
                i2++;
            } while (v <= zh0Var.e(i2));
            return true;
        }
        return true;
    }

    public final boolean B() {
        if (this.J != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    public final boolean C() {
        if ((this.N || this.O) && !this.S && !this.r.T()) {
            return true;
        }
        return false;
    }

    public final void D() {
        int E = E(this.y.v(), this.L - 1);
        while (true) {
            int i = this.L;
            if (i <= E) {
                this.L = i + 1;
                zh0 zh0Var = (zh0) this.w.get(i);
                hs4 hs4Var = zh0Var.d;
                if (!hs4Var.equals(this.H)) {
                    this.h.i(this.a, hs4Var, zh0Var.e, zh0Var.f, zh0Var.h);
                }
                this.H = hs4Var;
            } else {
                return;
            }
        }
    }

    public final int E(int i, int i2) {
        ArrayList arrayList;
        do {
            i2++;
            arrayList = this.w;
            if (i2 >= arrayList.size()) {
                return arrayList.size() - 1;
            }
        } while (((zh0) arrayList.get(i2)).e(0) <= i);
        return i2 - 1;
    }

    public final void F(y83 y83Var) {
        v1a[] v1aVarArr;
        this.I = y83Var;
        v1a v1aVar = this.y;
        v1aVar.l();
        iu3 iu3Var = v1aVar.h;
        if (iu3Var != null) {
            iu3Var.c(v1aVar.e);
            v1aVar.h = null;
            v1aVar.g = null;
        }
        for (v1a v1aVar2 : this.E) {
            v1aVar2.l();
            iu3 iu3Var2 = v1aVar2.h;
            if (iu3Var2 != null) {
                iu3Var2.c(v1aVar2.e);
                v1aVar2.h = null;
                v1aVar2.g = null;
            }
        }
        this.r.d0(this);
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
        v37 v37Var = this.r;
        v37Var.b();
        this.y.C();
        if (!v37Var.Y()) {
            kd3 kd3Var = this.e;
            ti0 ti0Var = kd3Var.l;
            if (ti0Var == null) {
                kd3Var.a.b();
                return;
            }
            throw ti0Var;
        }
    }

    @Override
    public final void c() {
        v1a[] v1aVarArr;
        v1a v1aVar = this.y;
        v1aVar.G(true);
        iu3 iu3Var = v1aVar.h;
        if (iu3Var != null) {
            iu3Var.c(v1aVar.e);
            v1aVar.h = null;
            v1aVar.g = null;
        }
        for (v1a v1aVar2 : this.E) {
            v1aVar2.G(true);
            iu3 iu3Var2 = v1aVar2.h;
            if (iu3Var2 != null) {
                iu3Var2.c(v1aVar2.e);
                v1aVar2.h = null;
                v1aVar2.g = null;
            }
        }
        for (id3 id3Var : this.e.h) {
            x41 x41Var = id3Var.a;
            if (x41Var != null) {
                x41Var.a.release();
            }
        }
        y83 y83Var = this.I;
        if (y83Var != null) {
            synchronized (y83Var) {
                zo8 zo8Var = (zo8) y83Var.E.remove(this);
                if (zo8Var != null) {
                    v1a v1aVar3 = zo8Var.a;
                    v1aVar3.G(true);
                    iu3 iu3Var3 = v1aVar3.h;
                    if (iu3Var3 != null) {
                        iu3Var3.c(null);
                        v1aVar3.h = null;
                        v1aVar3.g = null;
                    }
                }
            }
        }
    }

    @Override
    public final boolean d() {
        return this.r.Y();
    }

    @Override
    public final long g() {
        if (B()) {
            return this.J;
        }
        if (this.S) {
            return Long.MIN_VALUE;
        }
        return y().n;
    }

    @Override
    public final void i(gh6 gh6Var, long j, long j2, boolean z) {
        bk2 bk2Var = (bk2) gh6Var;
        this.G = null;
        this.M = null;
        ah6 ah6Var = new ah6(bk2Var.a, bk2Var.b, j);
        xbb xbbVar = bk2Var.r;
        ah6Var.d = xbbVar.c;
        ah6Var.e = xbbVar.d;
        ah6Var.f = j2;
        ah6Var.g = xbbVar.b;
        bh6 bh6Var = new bh6(ah6Var);
        this.n.getClass();
        this.h.o(bh6Var, bk2Var.c, this.a, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n);
        if (!z) {
            if (B()) {
                this.y.G(false);
                for (v1a v1aVar : this.E) {
                    v1aVar.G(false);
                }
            } else if (bk2Var instanceof zh0) {
                ArrayList arrayList = this.w;
                x(arrayList.size() - 1);
                if (arrayList.isEmpty()) {
                    this.J = this.K;
                }
            }
            this.f.c(this);
        }
    }

    @Override
    public final boolean j() {
        if (!B() && this.y.A(this.S)) {
            return true;
        }
        return false;
    }

    @Override
    public final void l(gh6 gh6Var, long j, long j2) {
        bk2 bk2Var = (bk2) gh6Var;
        this.G = null;
        kd3 kd3Var = this.e;
        id3[] id3VarArr = kd3Var.h;
        if (bk2Var instanceof aw5) {
            int e = kd3Var.i.e(((aw5) bk2Var).d);
            id3 id3Var = id3VarArr[e];
            if (id3Var.d == null) {
                x41 x41Var = id3Var.a;
                x41Var.getClass();
                ck2 a = x41Var.a();
                if (a != null) {
                    vk9 vk9Var = id3Var.b;
                    id3VarArr[e] = new id3(id3Var.e, vk9Var, id3Var.c, id3Var.a, id3Var.f, new jj2(a, vk9Var.c, (byte) 1));
                }
            }
        }
        zo8 zo8Var = kd3Var.g;
        if (zo8Var != null) {
            long j3 = zo8Var.d;
            if (j3 == -9223372036854775807L || bk2Var.n > j3) {
                zo8Var.d = bk2Var.n;
            }
            zo8Var.e.h = true;
        }
        ah6 ah6Var = new ah6(bk2Var.a, bk2Var.b, j);
        xbb xbbVar = bk2Var.r;
        ah6Var.d = xbbVar.c;
        ah6Var.e = xbbVar.d;
        ah6Var.f = j2;
        ah6Var.g = xbbVar.b;
        bh6 bh6Var = new bh6(ah6Var);
        this.n.getClass();
        this.h.q(bh6Var, bk2Var.c, this.a, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n);
        this.f.c(this);
    }

    @Override
    public final int o(long j) {
        boolean z;
        if (!this.P && C()) {
            z = true;
        } else {
            z = false;
        }
        if (B() || z || this.Q) {
            return 0;
        }
        boolean z2 = this.S;
        v1a v1aVar = this.y;
        int x = v1aVar.x(j, z2);
        zh0 zh0Var = this.M;
        if (zh0Var != null) {
            x = Math.min(x, zh0Var.e(0) - v1aVar.v());
        }
        v1aVar.L(x);
        D();
        return x;
    }

    @Override
    public final void r(gh6 gh6Var, long j, long j2, int i) {
        bk2 bk2Var = (bk2) gh6Var;
        ah6 ah6Var = new ah6(bk2Var.a, bk2Var.b, j);
        if (i != 0) {
            xbb xbbVar = bk2Var.r;
            ah6Var.d = xbbVar.c;
            ah6Var.e = xbbVar.d;
            ah6Var.f = j2;
            ah6Var.g = xbbVar.b;
        }
        this.h.u(new bh6(ah6Var), bk2Var.c, this.a, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n, i);
    }

    @Override
    public final int t(qq4 qq4Var, nc3 nc3Var, int i) {
        boolean z;
        if (!this.P && C()) {
            z = true;
        } else {
            z = false;
        }
        if (!B() && !z && !this.Q) {
            zh0 zh0Var = this.M;
            v1a v1aVar = this.y;
            if (zh0Var == null || zh0Var.e(0) > v1aVar.v()) {
                D();
                return v1aVar.F(qq4Var, nc3Var, i, this.S);
            }
            return -3;
        }
        return -3;
    }

    @Override
    public final boolean u(defpackage.ph6 r60) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gk2.u(ph6):boolean");
    }

    @Override
    public final long v() {
        if (this.S) {
            return Long.MIN_VALUE;
        }
        if (B()) {
            return this.J;
        }
        long j = this.K;
        zh0 y = y();
        if (!y.d()) {
            ArrayList arrayList = this.w;
            if (arrayList.size() > 1) {
                y = (zh0) o40.h(2, arrayList);
            } else {
                y = null;
            }
        }
        if (y != null) {
            j = Math.max(j, y.n);
        }
        return Math.max(j, this.y.s());
    }

    @Override
    public final void w(long j) {
        int size;
        boolean z;
        v37 v37Var = this.r;
        if (!v37Var.T() && !B()) {
            boolean Y = v37Var.Y();
            List list = this.x;
            kd3 kd3Var = this.e;
            boolean z2 = false;
            ArrayList arrayList = this.w;
            if (Y) {
                bk2 bk2Var = this.G;
                bk2Var.getClass();
                boolean z3 = bk2Var instanceof zh0;
                if (!z3 || !A(arrayList.size() - 1)) {
                    long j2 = this.R;
                    if (j2 == Long.MIN_VALUE || bk2Var.h < j2) {
                        if (kd3Var.l == null) {
                            z2 = kd3Var.i.g(j, bk2Var, list);
                        }
                        if (!z2) {
                            return;
                        }
                    }
                    v37Var.s();
                    if (z3) {
                        this.M = (zh0) bk2Var;
                        return;
                    }
                    return;
                }
                return;
            }
            int size2 = arrayList.size();
            if (kd3Var.l == null && kd3Var.i.length() >= 2) {
                size = kd3Var.i.k(j, list);
            } else {
                size = list.size();
            }
            int min = Math.min(size2, size);
            if (this.R != Long.MIN_VALUE) {
                z = false;
                while (min > 0 && ((zh0) arrayList.get(min - 1)).h >= this.R) {
                    min--;
                    z = true;
                }
            } else {
                z = false;
            }
            if (min < arrayList.size()) {
                k7f.p(!v37Var.Y());
                int size3 = arrayList.size();
                while (true) {
                    if (min < size3) {
                        if (!A(min)) {
                            break;
                        }
                        min++;
                    } else {
                        min = -1;
                        break;
                    }
                }
                if (min != -1) {
                    long j3 = y().n;
                    zh0 x = x(min);
                    if (arrayList.isEmpty()) {
                        this.J = this.K;
                    }
                    this.S = false;
                    this.h.A(x.h, this.a, j3);
                }
            }
            if (z) {
                this.J = -9223372036854775807L;
                this.S = true;
            }
        }
    }

    public final zh0 x(int i) {
        ArrayList arrayList = this.w;
        zh0 zh0Var = (zh0) arrayList.get(i);
        nmc.Y(i, arrayList.size(), arrayList);
        this.L = Math.max(this.L, arrayList.size());
        int i2 = 0;
        this.y.o(zh0Var.e(0));
        while (true) {
            v1a[] v1aVarArr = this.E;
            if (i2 < v1aVarArr.length) {
                v1a v1aVar = v1aVarArr[i2];
                i2++;
                v1aVar.o(zh0Var.e(i2));
            } else {
                return zh0Var;
            }
        }
    }

    public final zh0 y() {
        return (zh0) o40.h(1, this.w);
    }

    @Override
    public final defpackage.eh6 z(defpackage.gh6 r28, long r29, long r31, java.io.IOException r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gk2.z(gh6, long, long, java.io.IOException, int):eh6");
    }
}
