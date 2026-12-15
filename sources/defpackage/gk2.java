package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
public final class gk2 implements y1a, jha, eh6, ih6 {
    public final w1a[] E;
    public final vj2 F;
    public bk2 G;
    public is4 H;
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
    public final is4[] c;
    public final boolean[] d;
    public final kd3 e;
    public final y83 f;
    public final kq h;
    public final aif n;
    public final w37 r;
    public final w41 s;
    public final ArrayList w;
    public final List x;
    public final w1a y;

    public gk2(int i, int[] iArr, is4[] is4VarArr, kd3 kd3Var, y83 y83Var, w37 w37Var, long j, pu3 pu3Var, mu3 mu3Var, aif aifVar, kq kqVar, boolean z, long j2, ri9 ri9Var) {
        w37 w37Var2;
        this.a = i;
        this.b = iArr;
        this.c = is4VarArr;
        this.e = kd3Var;
        this.f = y83Var;
        this.h = kqVar;
        this.n = aifVar;
        if (ri9Var != null) {
            w37Var2 = new w37(ri9Var, (byte) 5);
        } else {
            w37Var2 = new w37("ChunkSampleStream");
        }
        this.r = w37Var2;
        this.s = new w41((byte) 2);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.E = new w1a[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        w1a[] w1aVarArr = new w1a[i2];
        pu3Var.getClass();
        w1a w1aVar = new w1a(w37Var, pu3Var, mu3Var);
        this.y = w1aVar;
        iArr2[0] = i;
        w1aVarArr[0] = w1aVar;
        int i3 = 0;
        while (i3 < length) {
            w1a w1aVar2 = new w1a(w37Var, null, null);
            this.E[i3] = w1aVar2;
            int i4 = i3 + 1;
            w1aVarArr[i4] = w1aVar2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.F = new vj2(iArr2, w1aVarArr, (byte) 8);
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
                w1a[] w1aVarArr = this.E;
                if (i2 >= w1aVarArr.length) {
                    return false;
                }
                v = w1aVarArr[i2].v();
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
                is4 is4Var = zh0Var.d;
                if (!is4Var.equals(this.H)) {
                    this.h.i(this.a, is4Var, zh0Var.e, zh0Var.f, zh0Var.h);
                }
                this.H = is4Var;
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
        w1a[] w1aVarArr;
        this.I = y83Var;
        w1a w1aVar = this.y;
        w1aVar.l();
        ju3 ju3Var = w1aVar.h;
        if (ju3Var != null) {
            ju3Var.c(w1aVar.e);
            w1aVar.h = null;
            w1aVar.g = null;
        }
        for (w1a w1aVar2 : this.E) {
            w1aVar2.l();
            ju3 ju3Var2 = w1aVar2.h;
            if (ju3Var2 != null) {
                ju3Var2.c(w1aVar2.e);
                w1aVar2.h = null;
                w1aVar2.g = null;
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
        w37 w37Var = this.r;
        w37Var.b();
        this.y.C();
        if (!w37Var.Y()) {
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
        w1a[] w1aVarArr;
        w1a w1aVar = this.y;
        w1aVar.G(true);
        ju3 ju3Var = w1aVar.h;
        if (ju3Var != null) {
            ju3Var.c(w1aVar.e);
            w1aVar.h = null;
            w1aVar.g = null;
        }
        for (w1a w1aVar2 : this.E) {
            w1aVar2.G(true);
            ju3 ju3Var2 = w1aVar2.h;
            if (ju3Var2 != null) {
                ju3Var2.c(w1aVar2.e);
                w1aVar2.h = null;
                w1aVar2.g = null;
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
                ap8 ap8Var = (ap8) y83Var.E.remove(this);
                if (ap8Var != null) {
                    w1a w1aVar3 = ap8Var.a;
                    w1aVar3.G(true);
                    ju3 ju3Var3 = w1aVar3.h;
                    if (ju3Var3 != null) {
                        ju3Var3.c(null);
                        w1aVar3.h = null;
                        w1aVar3.g = null;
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
    public final void i(hh6 hh6Var, long j, long j2, boolean z) {
        bk2 bk2Var = (bk2) hh6Var;
        this.G = null;
        this.M = null;
        bh6 bh6Var = new bh6(bk2Var.a, bk2Var.b, j);
        ybb ybbVar = bk2Var.r;
        bh6Var.d = ybbVar.c;
        bh6Var.e = ybbVar.d;
        bh6Var.f = j2;
        bh6Var.g = ybbVar.b;
        ch6 ch6Var = new ch6(bh6Var);
        this.n.getClass();
        this.h.o(ch6Var, bk2Var.c, this.a, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n);
        if (!z) {
            if (B()) {
                this.y.G(false);
                for (w1a w1aVar : this.E) {
                    w1aVar.G(false);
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
    public final void l(hh6 hh6Var, long j, long j2) {
        bk2 bk2Var = (bk2) hh6Var;
        this.G = null;
        kd3 kd3Var = this.e;
        id3[] id3VarArr = kd3Var.h;
        if (bk2Var instanceof bw5) {
            int e = kd3Var.i.e(((bw5) bk2Var).d);
            id3 id3Var = id3VarArr[e];
            if (id3Var.d == null) {
                x41 x41Var = id3Var.a;
                x41Var.getClass();
                ck2 a = x41Var.a();
                if (a != null) {
                    wk9 wk9Var = id3Var.b;
                    id3VarArr[e] = new id3(id3Var.e, wk9Var, id3Var.c, id3Var.a, id3Var.f, new jj2(a, wk9Var.c, (byte) 1));
                }
            }
        }
        ap8 ap8Var = kd3Var.g;
        if (ap8Var != null) {
            long j3 = ap8Var.d;
            if (j3 == -9223372036854775807L || bk2Var.n > j3) {
                ap8Var.d = bk2Var.n;
            }
            ap8Var.e.h = true;
        }
        bh6 bh6Var = new bh6(bk2Var.a, bk2Var.b, j);
        ybb ybbVar = bk2Var.r;
        bh6Var.d = ybbVar.c;
        bh6Var.e = ybbVar.d;
        bh6Var.f = j2;
        bh6Var.g = ybbVar.b;
        ch6 ch6Var = new ch6(bh6Var);
        this.n.getClass();
        this.h.q(ch6Var, bk2Var.c, this.a, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n);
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
        w1a w1aVar = this.y;
        int x = w1aVar.x(j, z2);
        zh0 zh0Var = this.M;
        if (zh0Var != null) {
            x = Math.min(x, zh0Var.e(0) - w1aVar.v());
        }
        w1aVar.L(x);
        D();
        return x;
    }

    @Override
    public final void r(hh6 hh6Var, long j, long j2, int i) {
        bk2 bk2Var = (bk2) hh6Var;
        bh6 bh6Var = new bh6(bk2Var.a, bk2Var.b, j);
        if (i != 0) {
            ybb ybbVar = bk2Var.r;
            bh6Var.d = ybbVar.c;
            bh6Var.e = ybbVar.d;
            bh6Var.f = j2;
            bh6Var.g = ybbVar.b;
        }
        this.h.u(new ch6(bh6Var), bk2Var.c, this.a, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n, i);
    }

    @Override
    public final int t(rq4 rq4Var, nc3 nc3Var, int i) {
        boolean z;
        if (!this.P && C()) {
            z = true;
        } else {
            z = false;
        }
        if (!B() && !z && !this.Q) {
            zh0 zh0Var = this.M;
            w1a w1aVar = this.y;
            if (zh0Var == null || zh0Var.e(0) > w1aVar.v()) {
                D();
                return w1aVar.F(rq4Var, nc3Var, i, this.S);
            }
            return -3;
        }
        return -3;
    }

    @Override
    public final boolean u(defpackage.qh6 r60) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gk2.u(qh6):boolean");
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
        w37 w37Var = this.r;
        if (!w37Var.T() && !B()) {
            boolean Y = w37Var.Y();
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
                    w37Var.s();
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
                m7f.p(!w37Var.Y());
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
        pmc.Y(i, arrayList.size(), arrayList);
        this.L = Math.max(this.L, arrayList.size());
        int i2 = 0;
        this.y.o(zh0Var.e(0));
        while (true) {
            w1a[] w1aVarArr = this.E;
            if (i2 < w1aVarArr.length) {
                w1a w1aVar = w1aVarArr[i2];
                i2++;
                w1aVar.o(zh0Var.e(i2));
            } else {
                return zh0Var;
            }
        }
    }

    public final zh0 y() {
        return (zh0) o40.h(1, this.w);
    }

    @Override
    public final defpackage.fh6 z(defpackage.hh6 r28, long r29, long r31, java.io.IOException r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gk2.z(hh6, long, long, java.io.IOException, int):fh6");
    }
}
