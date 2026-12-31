package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
public final class fi2 implements ax9, bca, wd6, ae6 {
    public final yw9[] H;
    public final e17 I;
    public ai2 J;
    public qq4 K;
    public p63 L;
    public long M;
    public long N;
    public int O;
    public ji0 P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public long U;
    public boolean V;
    public final int a;
    public final int[] b;
    public final qq4[] c;
    public final boolean[] d;
    public final kb3 e;
    public final p63 f;
    public final yq h;
    public final rfi n;
    public final f17 r;
    public final t41 s;
    public final ArrayList w;
    public final List x;
    public final yw9 y;

    public fi2(int i, int[] iArr, qq4[] qq4VarArr, kb3 kb3Var, p63 p63Var, oh2 oh2Var, long j, pt3 pt3Var, mt3 mt3Var, rfi rfiVar, yq yqVar, boolean z, long j2, ee9 ee9Var) {
        f17 f17Var;
        this.a = i;
        this.b = iArr;
        this.c = qq4VarArr;
        this.e = kb3Var;
        this.f = p63Var;
        this.h = yqVar;
        this.n = rfiVar;
        if (ee9Var != null) {
            f17Var = new f17(ee9Var, (byte) 5);
        } else {
            f17Var = new f17("ChunkSampleStream");
        }
        this.r = f17Var;
        this.s = new t41((byte) 3);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.H = new yw9[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        yw9[] yw9VarArr = new yw9[i2];
        pt3Var.getClass();
        yw9 yw9Var = new yw9(oh2Var, pt3Var, mt3Var);
        this.y = yw9Var;
        iArr2[0] = i;
        yw9VarArr[0] = yw9Var;
        int i3 = 0;
        while (i3 < length) {
            yw9 yw9Var2 = new yw9(oh2Var, null, null);
            this.H[i3] = yw9Var2;
            int i4 = i3 + 1;
            yw9VarArr[i4] = yw9Var2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.I = new e17(iArr2, yw9VarArr, (byte) 7);
        this.M = j;
        this.N = j;
        this.U = Long.MIN_VALUE;
        this.Q = z;
        if (z && j2 != -9223372036854775807L) {
            this.Q = false;
            this.R = j2 < j;
        }
    }

    @Override
    public final void A(zd6 zd6Var, long j, long j2) {
        ai2 ai2Var = (ai2) zd6Var;
        this.J = null;
        kb3 kb3Var = this.e;
        ib3[] ib3VarArr = kb3Var.h;
        if (ai2Var instanceof zs5) {
            int e = kb3Var.i.e(((zs5) ai2Var).d);
            ib3 ib3Var = ib3VarArr[e];
            if (ib3Var.d == null) {
                u41 u41Var = ib3Var.a;
                u41Var.getClass();
                bi2 a = u41Var.a();
                if (a != null) {
                    ig9 ig9Var = ib3Var.b;
                    ib3VarArr[e] = new ib3(ib3Var.e, ig9Var, ib3Var.c, ib3Var.a, ib3Var.f, new hh2(a, ig9Var.c, (byte) 1));
                }
            }
        }
        pl8 pl8Var = kb3Var.g;
        if (pl8Var != null) {
            long j3 = pl8Var.d;
            if (j3 == -9223372036854775807L || ai2Var.n > j3) {
                pl8Var.d = ai2Var.n;
            }
            pl8Var.e.h = true;
        }
        td6 td6Var = new td6(ai2Var.a, ai2Var.b, j);
        w4b w4bVar = ai2Var.r;
        td6Var.d = w4bVar.c;
        td6Var.e = w4bVar.d;
        td6Var.f = j2;
        td6Var.g = w4bVar.b;
        ud6 ud6Var = new ud6(td6Var);
        this.n.getClass();
        this.h.s(ud6Var, ai2Var.c, this.a, ai2Var.d, ai2Var.e, ai2Var.f, ai2Var.h, ai2Var.n);
        this.f.r(this);
    }

    public final boolean B() {
        if ((this.Q || this.R) && !this.V && !this.r.O()) {
            return true;
        }
        return false;
    }

    public final void C() {
        int D = D(this.y.v(), this.O - 1);
        while (true) {
            int i = this.O;
            if (i <= D) {
                this.O = i + 1;
                ji0 ji0Var = (ji0) this.w.get(i);
                qq4 qq4Var = ji0Var.d;
                if (!qq4Var.equals(this.K)) {
                    this.h.j(this.a, qq4Var, ji0Var.e, ji0Var.f, ji0Var.h);
                }
                this.K = qq4Var;
            } else {
                return;
            }
        }
    }

    public final int D(int i, int i2) {
        ArrayList arrayList;
        do {
            i2++;
            arrayList = this.w;
            if (i2 >= arrayList.size()) {
                return arrayList.size() - 1;
            }
        } while (((ji0) arrayList.get(i2)).e(0) <= i);
        return i2 - 1;
    }

    public final void E(p63 p63Var) {
        yw9[] yw9VarArr;
        this.L = p63Var;
        yw9 yw9Var = this.y;
        yw9Var.l();
        jt3 jt3Var = yw9Var.h;
        if (jt3Var != null) {
            jt3Var.c(yw9Var.e);
            yw9Var.h = null;
            yw9Var.g = null;
        }
        for (yw9 yw9Var2 : this.H) {
            yw9Var2.l();
            jt3 jt3Var2 = yw9Var2.h;
            if (jt3Var2 != null) {
                jt3Var2.c(yw9Var2.e);
                yw9Var2.h = null;
                yw9Var2.g = null;
            }
        }
        this.r.f0(this);
    }

    public final void F(long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fi2.F(long):void");
    }

    @Override
    public final void Q(zd6 zd6Var, long j, long j2, int i) {
        ai2 ai2Var = (ai2) zd6Var;
        td6 td6Var = new td6(ai2Var.a, ai2Var.b, j);
        if (i != 0) {
            w4b w4bVar = ai2Var.r;
            td6Var.d = w4bVar.c;
            td6Var.e = w4bVar.d;
            td6Var.f = j2;
            td6Var.g = w4bVar.b;
        }
        this.h.w(new ud6(td6Var), ai2Var.c, this.a, ai2Var.d, ai2Var.e, ai2Var.f, ai2Var.h, ai2Var.n, i);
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
        f17 f17Var = this.r;
        f17Var.c();
        this.y.C();
        if (!f17Var.R()) {
            kb3 kb3Var = this.e;
            dj0 dj0Var = kb3Var.l;
            if (dj0Var == null) {
                kb3Var.a.c();
                return;
            }
            throw dj0Var;
        }
    }

    @Override
    public final boolean d() {
        return this.r.R();
    }

    @Override
    public final void e() {
        yw9[] yw9VarArr;
        yw9 yw9Var = this.y;
        yw9Var.G(true);
        jt3 jt3Var = yw9Var.h;
        if (jt3Var != null) {
            jt3Var.c(yw9Var.e);
            yw9Var.h = null;
            yw9Var.g = null;
        }
        for (yw9 yw9Var2 : this.H) {
            yw9Var2.G(true);
            jt3 jt3Var2 = yw9Var2.h;
            if (jt3Var2 != null) {
                jt3Var2.c(yw9Var2.e);
                yw9Var2.h = null;
                yw9Var2.g = null;
            }
        }
        for (ib3 ib3Var : this.e.h) {
            u41 u41Var = ib3Var.a;
            if (u41Var != null) {
                u41Var.a.release();
            }
        }
        p63 p63Var = this.L;
        if (p63Var != null) {
            synchronized (p63Var) {
                pl8 pl8Var = (pl8) p63Var.H.remove(this);
                if (pl8Var != null) {
                    yw9 yw9Var3 = pl8Var.a;
                    yw9Var3.G(true);
                    jt3 jt3Var3 = yw9Var3.h;
                    if (jt3Var3 != null) {
                        jt3Var3.c(null);
                        yw9Var3.h = null;
                        yw9Var3.g = null;
                    }
                }
            }
        }
    }

    @Override
    public final defpackage.xd6 g0(defpackage.zd6 r28, long r29, long r31, java.io.IOException r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fi2.g0(zd6, long, long, java.io.IOException, int):xd6");
    }

    @Override
    public final long h() {
        if (z()) {
            return this.M;
        }
        if (this.V) {
            return Long.MIN_VALUE;
        }
        return x().n;
    }

    @Override
    public final boolean j() {
        if (!z() && this.y.A(this.V)) {
            return true;
        }
        return false;
    }

    @Override
    public final int n(long j) {
        boolean z;
        if (!this.S && B()) {
            z = true;
        } else {
            z = false;
        }
        if (z() || z || this.T) {
            return 0;
        }
        boolean z2 = this.V;
        yw9 yw9Var = this.y;
        int x = yw9Var.x(j, z2);
        ji0 ji0Var = this.P;
        if (ji0Var != null) {
            x = Math.min(x, ji0Var.e(0) - yw9Var.v());
        }
        yw9Var.L(x);
        C();
        return x;
    }

    @Override
    public final int p(oj3 oj3Var, ia3 ia3Var, int i) {
        boolean z;
        if (!this.S && B()) {
            z = true;
        } else {
            z = false;
        }
        if (!z() && !z && !this.T) {
            ji0 ji0Var = this.P;
            yw9 yw9Var = this.y;
            if (ji0Var == null || ji0Var.e(0) > yw9Var.v()) {
                C();
                return yw9Var.F(oj3Var, ia3Var, i, this.V);
            }
            return -3;
        }
        return -3;
    }

    public final ji0 r(int i) {
        ArrayList arrayList = this.w;
        ji0 ji0Var = (ji0) arrayList.get(i);
        pjf.d0(i, arrayList.size(), arrayList);
        this.O = Math.max(this.O, arrayList.size());
        int i2 = 0;
        this.y.o(ji0Var.e(0));
        while (true) {
            yw9[] yw9VarArr = this.H;
            if (i2 < yw9VarArr.length) {
                yw9 yw9Var = yw9VarArr[i2];
                i2++;
                yw9Var.o(ji0Var.e(i2));
            } else {
                return ji0Var;
            }
        }
    }

    @Override
    public final void t(zd6 zd6Var, long j, long j2, boolean z) {
        ai2 ai2Var = (ai2) zd6Var;
        this.J = null;
        this.P = null;
        td6 td6Var = new td6(ai2Var.a, ai2Var.b, j);
        w4b w4bVar = ai2Var.r;
        td6Var.d = w4bVar.c;
        td6Var.e = w4bVar.d;
        td6Var.f = j2;
        td6Var.g = w4bVar.b;
        ud6 ud6Var = new ud6(td6Var);
        this.n.getClass();
        this.h.q(ud6Var, ai2Var.c, this.a, ai2Var.d, ai2Var.e, ai2Var.f, ai2Var.h, ai2Var.n);
        if (!z) {
            if (z()) {
                this.y.G(false);
                for (yw9 yw9Var : this.H) {
                    yw9Var.G(false);
                }
            } else if (ai2Var instanceof ji0) {
                ArrayList arrayList = this.w;
                r(arrayList.size() - 1);
                if (arrayList.isEmpty()) {
                    this.M = this.N;
                }
            }
            this.f.r(this);
        }
    }

    @Override
    public final boolean u(defpackage.ie6 r60) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fi2.u(ie6):boolean");
    }

    @Override
    public final long v() {
        if (this.V) {
            return Long.MIN_VALUE;
        }
        if (z()) {
            return this.M;
        }
        long j = this.N;
        ji0 x = x();
        if (!x.d()) {
            ArrayList arrayList = this.w;
            if (arrayList.size() > 1) {
                x = (ji0) c50.g(2, arrayList);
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
    public final void w(long j) {
        int size;
        boolean z;
        f17 f17Var = this.r;
        if (!f17Var.O() && !z()) {
            boolean R = f17Var.R();
            List list = this.x;
            kb3 kb3Var = this.e;
            boolean z2 = false;
            ArrayList arrayList = this.w;
            if (R) {
                ai2 ai2Var = this.J;
                ai2Var.getClass();
                boolean z3 = ai2Var instanceof ji0;
                if (!z3 || !y(arrayList.size() - 1)) {
                    long j2 = this.U;
                    if (j2 == Long.MIN_VALUE || ai2Var.h < j2) {
                        if (kb3Var.l == null) {
                            z2 = kb3Var.i.g(j, ai2Var, list);
                        }
                        if (!z2) {
                            return;
                        }
                    }
                    f17Var.o();
                    if (z3) {
                        this.P = (ji0) ai2Var;
                        return;
                    }
                    return;
                }
                return;
            }
            int size2 = arrayList.size();
            if (kb3Var.l == null && kb3Var.i.length() >= 2) {
                size = kb3Var.i.k(j, list);
            } else {
                size = list.size();
            }
            int min = Math.min(size2, size);
            if (this.U != Long.MIN_VALUE) {
                z = false;
                while (min > 0 && ((ji0) arrayList.get(min - 1)).h >= this.U) {
                    min--;
                    z = true;
                }
            } else {
                z = false;
            }
            if (min < arrayList.size()) {
                a7i.q(!f17Var.R());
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
                    ji0 r = r(min);
                    if (arrayList.isEmpty()) {
                        this.M = this.N;
                    }
                    this.V = false;
                    this.h.E(r.h, this.a, j3);
                }
            }
            if (z) {
                this.M = -9223372036854775807L;
                this.V = true;
            }
        }
    }

    public final ji0 x() {
        return (ji0) c50.g(1, this.w);
    }

    public final boolean y(int i) {
        int v;
        ji0 ji0Var = (ji0) this.w.get(i);
        if (this.y.v() <= ji0Var.e(0)) {
            int i2 = 0;
            do {
                yw9[] yw9VarArr = this.H;
                if (i2 >= yw9VarArr.length) {
                    return false;
                }
                v = yw9VarArr[i2].v();
                i2++;
            } while (v <= ji0Var.e(i2));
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
