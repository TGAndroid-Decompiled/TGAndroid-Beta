package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
public final class gk2 implements a2a, lha, gh6, kh6 {
    public final y1a[] E;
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
    public final cif n;
    public final y37 r;
    public final w41 s;
    public final ArrayList w;
    public final List x;
    public final y1a y;

    public gk2(int i, int[] iArr, is4[] is4VarArr, kd3 kd3Var, y83 y83Var, y37 y37Var, long j, pu3 pu3Var, mu3 mu3Var, cif cifVar, kq kqVar, boolean z, long j2, ti9 ti9Var) {
        y37 y37Var2;
        this.a = i;
        this.b = iArr;
        this.c = is4VarArr;
        this.e = kd3Var;
        this.f = y83Var;
        this.h = kqVar;
        this.n = cifVar;
        if (ti9Var != null) {
            y37Var2 = new y37(ti9Var, (byte) 5);
        } else {
            y37Var2 = new y37("ChunkSampleStream");
        }
        this.r = y37Var2;
        this.s = new w41((byte) 2);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.E = new y1a[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        y1a[] y1aVarArr = new y1a[i2];
        pu3Var.getClass();
        y1a y1aVar = new y1a(y37Var, pu3Var, mu3Var);
        this.y = y1aVar;
        iArr2[0] = i;
        y1aVarArr[0] = y1aVar;
        int i3 = 0;
        while (i3 < length) {
            y1a y1aVar2 = new y1a(y37Var, null, null);
            this.E[i3] = y1aVar2;
            int i4 = i3 + 1;
            y1aVarArr[i4] = y1aVar2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.F = new vj2(iArr2, y1aVarArr, (byte) 8);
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
                y1a[] y1aVarArr = this.E;
                if (i2 >= y1aVarArr.length) {
                    return false;
                }
                v = y1aVarArr[i2].v();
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
        y1a[] y1aVarArr;
        this.I = y83Var;
        y1a y1aVar = this.y;
        y1aVar.l();
        ju3 ju3Var = y1aVar.h;
        if (ju3Var != null) {
            ju3Var.c(y1aVar.e);
            y1aVar.h = null;
            y1aVar.g = null;
        }
        for (y1a y1aVar2 : this.E) {
            y1aVar2.l();
            ju3 ju3Var2 = y1aVar2.h;
            if (ju3Var2 != null) {
                ju3Var2.c(y1aVar2.e);
                y1aVar2.h = null;
                y1aVar2.g = null;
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
        y37 y37Var = this.r;
        y37Var.b();
        this.y.C();
        if (!y37Var.Y()) {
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
        y1a[] y1aVarArr;
        y1a y1aVar = this.y;
        y1aVar.G(true);
        ju3 ju3Var = y1aVar.h;
        if (ju3Var != null) {
            ju3Var.c(y1aVar.e);
            y1aVar.h = null;
            y1aVar.g = null;
        }
        for (y1a y1aVar2 : this.E) {
            y1aVar2.G(true);
            ju3 ju3Var2 = y1aVar2.h;
            if (ju3Var2 != null) {
                ju3Var2.c(y1aVar2.e);
                y1aVar2.h = null;
                y1aVar2.g = null;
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
                cp8 cp8Var = (cp8) y83Var.E.remove(this);
                if (cp8Var != null) {
                    y1a y1aVar3 = cp8Var.a;
                    y1aVar3.G(true);
                    ju3 ju3Var3 = y1aVar3.h;
                    if (ju3Var3 != null) {
                        ju3Var3.c(null);
                        y1aVar3.h = null;
                        y1aVar3.g = null;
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
    public final void i(jh6 jh6Var, long j, long j2, boolean z) {
        bk2 bk2Var = (bk2) jh6Var;
        this.G = null;
        this.M = null;
        dh6 dh6Var = new dh6(bk2Var.a, bk2Var.b, j);
        acb acbVar = bk2Var.r;
        dh6Var.d = acbVar.c;
        dh6Var.e = acbVar.d;
        dh6Var.f = j2;
        dh6Var.g = acbVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        this.n.getClass();
        this.h.o(eh6Var, bk2Var.c, this.a, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n);
        if (!z) {
            if (B()) {
                this.y.G(false);
                for (y1a y1aVar : this.E) {
                    y1aVar.G(false);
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
    public final void l(jh6 jh6Var, long j, long j2) {
        bk2 bk2Var = (bk2) jh6Var;
        this.G = null;
        kd3 kd3Var = this.e;
        id3[] id3VarArr = kd3Var.h;
        if (bk2Var instanceof dw5) {
            int e = kd3Var.i.e(((dw5) bk2Var).d);
            id3 id3Var = id3VarArr[e];
            if (id3Var.d == null) {
                x41 x41Var = id3Var.a;
                x41Var.getClass();
                ck2 a = x41Var.a();
                if (a != null) {
                    yk9 yk9Var = id3Var.b;
                    id3VarArr[e] = new id3(id3Var.e, yk9Var, id3Var.c, id3Var.a, id3Var.f, new jj2(a, yk9Var.c, (byte) 1));
                }
            }
        }
        cp8 cp8Var = kd3Var.g;
        if (cp8Var != null) {
            long j3 = cp8Var.d;
            if (j3 == -9223372036854775807L || bk2Var.n > j3) {
                cp8Var.d = bk2Var.n;
            }
            cp8Var.e.h = true;
        }
        dh6 dh6Var = new dh6(bk2Var.a, bk2Var.b, j);
        acb acbVar = bk2Var.r;
        dh6Var.d = acbVar.c;
        dh6Var.e = acbVar.d;
        dh6Var.f = j2;
        dh6Var.g = acbVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        this.n.getClass();
        this.h.q(eh6Var, bk2Var.c, this.a, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n);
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
        y1a y1aVar = this.y;
        int x = y1aVar.x(j, z2);
        zh0 zh0Var = this.M;
        if (zh0Var != null) {
            x = Math.min(x, zh0Var.e(0) - y1aVar.v());
        }
        y1aVar.L(x);
        D();
        return x;
    }

    @Override
    public final void r(jh6 jh6Var, long j, long j2, int i) {
        bk2 bk2Var = (bk2) jh6Var;
        dh6 dh6Var = new dh6(bk2Var.a, bk2Var.b, j);
        if (i != 0) {
            acb acbVar = bk2Var.r;
            dh6Var.d = acbVar.c;
            dh6Var.e = acbVar.d;
            dh6Var.f = j2;
            dh6Var.g = acbVar.b;
        }
        this.h.u(new eh6(dh6Var), bk2Var.c, this.a, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n, i);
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
            y1a y1aVar = this.y;
            if (zh0Var == null || zh0Var.e(0) > y1aVar.v()) {
                D();
                return y1aVar.F(rq4Var, nc3Var, i, this.S);
            }
            return -3;
        }
        return -3;
    }

    @Override
    public final boolean u(defpackage.sh6 r60) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gk2.u(sh6):boolean");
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
        y37 y37Var = this.r;
        if (!y37Var.T() && !B()) {
            boolean Y = y37Var.Y();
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
                    y37Var.s();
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
                o7f.p(!y37Var.Y());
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
        smc.Y(i, arrayList.size(), arrayList);
        this.L = Math.max(this.L, arrayList.size());
        int i2 = 0;
        this.y.o(zh0Var.e(0));
        while (true) {
            y1a[] y1aVarArr = this.E;
            if (i2 < y1aVarArr.length) {
                y1a y1aVar = y1aVarArr[i2];
                i2++;
                y1aVar.o(zh0Var.e(i2));
            } else {
                return zh0Var;
            }
        }
    }

    public final zh0 y() {
        return (zh0) o40.h(1, this.w);
    }

    @Override
    public final defpackage.hh6 z(defpackage.jh6 r28, long r29, long r31, java.io.IOException r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gk2.z(jh6, long, long, java.io.IOException, int):hh6");
    }
}
