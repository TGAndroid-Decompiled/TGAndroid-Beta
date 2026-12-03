package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
public final class lj2 implements jy9, uda, ke6, oe6 {
    public final hy9[] E;
    public final aj2 F;
    public gj2 G;
    public cr4 H;
    public c83 I;
    public long J;
    public long K;
    public int L;
    public nh0 M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public long R;
    public boolean S;
    public final int a;
    public final int[] b;
    public final cr4[] c;
    public final boolean[] d;
    public final oc3 e;
    public final c83 f;
    public final wp h;
    public final qdf n;
    public final n17 r;
    public final l41 s;
    public final ArrayList w;
    public final List x;
    public final hy9 y;

    public lj2(int i, int[] iArr, cr4[] cr4VarArr, oc3 oc3Var, c83 c83Var, n17 n17Var, long j, qt3 qt3Var, nt3 nt3Var, qdf qdfVar, wp wpVar, boolean z, long j2, af9 af9Var) {
        n17 n17Var2;
        this.a = i;
        this.b = iArr;
        this.c = cr4VarArr;
        this.e = oc3Var;
        this.f = c83Var;
        this.h = wpVar;
        this.n = qdfVar;
        if (af9Var != null) {
            n17Var2 = new n17(af9Var, (byte) 5);
        } else {
            n17Var2 = new n17("ChunkSampleStream");
        }
        this.r = n17Var2;
        this.s = new l41((byte) 2);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.E = new hy9[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        hy9[] hy9VarArr = new hy9[i2];
        qt3Var.getClass();
        hy9 hy9Var = new hy9(n17Var, qt3Var, nt3Var);
        this.y = hy9Var;
        iArr2[0] = i;
        hy9VarArr[0] = hy9Var;
        int i3 = 0;
        while (i3 < length) {
            hy9 hy9Var2 = new hy9(n17Var, null, null);
            this.E[i3] = hy9Var2;
            int i4 = i3 + 1;
            hy9VarArr[i4] = hy9Var2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.F = new aj2(iArr2, hy9VarArr, (byte) 8);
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
                nh0 nh0Var = (nh0) this.w.get(i);
                cr4 cr4Var = nh0Var.d;
                if (!cr4Var.equals(this.H)) {
                    this.h.i(this.a, cr4Var, nh0Var.e, nh0Var.f, nh0Var.h);
                }
                this.H = cr4Var;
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
        } while (((nh0) arrayList.get(i2)).d(0) <= i);
        return i2 - 1;
    }

    public final void C(c83 c83Var) {
        hy9[] hy9VarArr;
        this.I = c83Var;
        hy9 hy9Var = this.y;
        hy9Var.l();
        kt3 kt3Var = hy9Var.h;
        if (kt3Var != null) {
            kt3Var.c(hy9Var.e);
            hy9Var.h = null;
            hy9Var.g = null;
        }
        for (hy9 hy9Var2 : this.E) {
            hy9Var2.l();
            kt3 kt3Var2 = hy9Var2.h;
            if (kt3Var2 != null) {
                kt3Var2.c(hy9Var2.e);
                hy9Var2.h = null;
                hy9Var2.g = null;
            }
        }
        this.r.h0(this);
    }

    @Override
    public final void R0(ne6 ne6Var, long j, long j2, int i) {
        gj2 gj2Var = (gj2) ne6Var;
        he6 he6Var = new he6(gj2Var.a, gj2Var.b, j);
        if (i != 0) {
            t7b t7bVar = gj2Var.r;
            he6Var.d = t7bVar.c;
            he6Var.e = t7bVar.d;
            he6Var.f = j2;
            he6Var.g = t7bVar.b;
        }
        this.h.v(new ie6(he6Var), gj2Var.c, this.a, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n, i);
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
        hy9[] hy9VarArr;
        hy9 hy9Var = this.y;
        hy9Var.G(true);
        kt3 kt3Var = hy9Var.h;
        if (kt3Var != null) {
            kt3Var.c(hy9Var.e);
            hy9Var.h = null;
            hy9Var.g = null;
        }
        for (hy9 hy9Var2 : this.E) {
            hy9Var2.G(true);
            kt3 kt3Var2 = hy9Var2.h;
            if (kt3Var2 != null) {
                kt3Var2.c(hy9Var2.e);
                hy9Var2.h = null;
                hy9Var2.g = null;
            }
        }
        for (mc3 mc3Var : this.e.h) {
            m41 m41Var = mc3Var.a;
            if (m41Var != null) {
                m41Var.a.release();
            }
        }
        c83 c83Var = this.I;
        if (c83Var != null) {
            synchronized (c83Var) {
                kl8 kl8Var = (kl8) c83Var.E.remove(this);
                if (kl8Var != null) {
                    hy9 hy9Var3 = kl8Var.a;
                    hy9Var3.G(true);
                    kt3 kt3Var3 = hy9Var3.h;
                    if (kt3Var3 != null) {
                        kt3Var3.c(null);
                        hy9Var3.h = null;
                        hy9Var3.g = null;
                    }
                }
            }
        }
    }

    @Override
    public final defpackage.le6 c2(defpackage.ne6 r28, long r29, long r31, java.io.IOException r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lj2.c2(ne6, long, long, java.io.IOException, int):le6");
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
    public final void f0(ne6 ne6Var, long j, long j2) {
        gj2 gj2Var = (gj2) ne6Var;
        this.G = null;
        oc3 oc3Var = this.e;
        mc3[] mc3VarArr = oc3Var.h;
        if (gj2Var instanceof kt5) {
            int e = oc3Var.i.e(((kt5) gj2Var).d);
            mc3 mc3Var = mc3VarArr[e];
            if (mc3Var.d == null) {
                m41 m41Var = mc3Var.a;
                m41Var.getClass();
                hj2 a = m41Var.a();
                if (a != null) {
                    eh9 eh9Var = mc3Var.b;
                    mc3VarArr[e] = new mc3(mc3Var.e, eh9Var, mc3Var.c, mc3Var.a, mc3Var.f, new oi2(a, eh9Var.c, (byte) 1));
                }
            }
        }
        kl8 kl8Var = oc3Var.g;
        if (kl8Var != null) {
            long j3 = kl8Var.d;
            if (j3 == -9223372036854775807L || gj2Var.n > j3) {
                kl8Var.d = gj2Var.n;
            }
            kl8Var.e.h = true;
        }
        he6 he6Var = new he6(gj2Var.a, gj2Var.b, j);
        t7b t7bVar = gj2Var.r;
        he6Var.d = t7bVar.c;
        he6Var.e = t7bVar.d;
        he6Var.f = j2;
        he6Var.g = t7bVar.b;
        ie6 ie6Var = new ie6(he6Var);
        this.n.getClass();
        this.h.q(ie6Var, gj2Var.c, this.a, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n);
        this.f.t(this);
    }

    @Override
    public final void g() {
        n17 n17Var = this.r;
        n17Var.g();
        this.y.C();
        if (!n17Var.Z()) {
            oc3 oc3Var = this.e;
            hi0 hi0Var = oc3Var.l;
            if (hi0Var == null) {
                oc3Var.a.g();
                return;
            }
            throw hi0Var;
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
        hy9 hy9Var = this.y;
        int x = hy9Var.x(j, z2);
        nh0 nh0Var = this.M;
        if (nh0Var != null) {
            x = Math.min(x, nh0Var.d(0) - hy9Var.v());
        }
        hy9Var.L(x);
        A();
        return x;
    }

    @Override
    public final int p(dm4 dm4Var, rb3 rb3Var, int i) {
        boolean z;
        if (!this.P && z()) {
            z = true;
        } else {
            z = false;
        }
        if (!y() && !z && !this.Q) {
            nh0 nh0Var = this.M;
            hy9 hy9Var = this.y;
            if (nh0Var == null || nh0Var.d(0) > hy9Var.v()) {
                A();
                return hy9Var.F(dm4Var, rb3Var, i, this.S);
            }
            return -3;
        }
        return -3;
    }

    @Override
    public final boolean r(defpackage.we6 r60) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lj2.r(we6):boolean");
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
        nh0 v = v();
        if (!v.c()) {
            ArrayList arrayList = this.w;
            if (arrayList.size() > 1) {
                v = (nh0) z00.g(2, arrayList);
            } else {
                v = null;
            }
        }
        if (v != null) {
            j = Math.max(j, v.n);
        }
        return Math.max(j, this.y.s());
    }

    public final nh0 t(int i) {
        ArrayList arrayList = this.w;
        nh0 nh0Var = (nh0) arrayList.get(i);
        gic.Y(i, arrayList.size(), arrayList);
        this.L = Math.max(this.L, arrayList.size());
        int i2 = 0;
        this.y.o(nh0Var.d(0));
        while (true) {
            hy9[] hy9VarArr = this.E;
            if (i2 < hy9VarArr.length) {
                hy9 hy9Var = hy9VarArr[i2];
                i2++;
                hy9Var.o(nh0Var.d(i2));
            } else {
                return nh0Var;
            }
        }
    }

    @Override
    public final void u(long j) {
        int size;
        boolean z;
        n17 n17Var = this.r;
        if (!n17Var.V() && !y()) {
            boolean Z = n17Var.Z();
            List list = this.x;
            oc3 oc3Var = this.e;
            boolean z2 = false;
            ArrayList arrayList = this.w;
            if (Z) {
                gj2 gj2Var = this.G;
                gj2Var.getClass();
                boolean z3 = gj2Var instanceof nh0;
                if (!z3 || !x(arrayList.size() - 1)) {
                    long j2 = this.R;
                    if (j2 == Long.MIN_VALUE || gj2Var.h < j2) {
                        if (oc3Var.l == null) {
                            z2 = oc3Var.i.g(j, gj2Var, list);
                        }
                        if (!z2) {
                            return;
                        }
                    }
                    n17Var.w();
                    if (z3) {
                        this.M = (nh0) gj2Var;
                        return;
                    }
                    return;
                }
                return;
            }
            int size2 = arrayList.size();
            if (oc3Var.l == null && oc3Var.i.length() >= 2) {
                size = oc3Var.i.k(j, list);
            } else {
                size = list.size();
            }
            int min = Math.min(size2, size);
            if (this.R != Long.MIN_VALUE) {
                z = false;
                while (min > 0 && ((nh0) arrayList.get(min - 1)).h >= this.R) {
                    min--;
                    z = true;
                }
            } else {
                z = false;
            }
            if (min < arrayList.size()) {
                v2f.p(!n17Var.Z());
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
                    nh0 t = t(min);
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

    public final nh0 v() {
        return (nh0) z00.g(1, this.w);
    }

    @Override
    public final void w(ne6 ne6Var, long j, long j2, boolean z) {
        gj2 gj2Var = (gj2) ne6Var;
        this.G = null;
        this.M = null;
        he6 he6Var = new he6(gj2Var.a, gj2Var.b, j);
        t7b t7bVar = gj2Var.r;
        he6Var.d = t7bVar.c;
        he6Var.e = t7bVar.d;
        he6Var.f = j2;
        he6Var.g = t7bVar.b;
        ie6 ie6Var = new ie6(he6Var);
        this.n.getClass();
        this.h.o(ie6Var, gj2Var.c, this.a, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n);
        if (!z) {
            if (y()) {
                this.y.G(false);
                for (hy9 hy9Var : this.E) {
                    hy9Var.G(false);
                }
            } else if (gj2Var instanceof nh0) {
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
        nh0 nh0Var = (nh0) this.w.get(i);
        if (this.y.v() <= nh0Var.d(0)) {
            int i2 = 0;
            do {
                hy9[] hy9VarArr = this.E;
                if (i2 >= hy9VarArr.length) {
                    return false;
                }
                v = hy9VarArr[i2].v();
                i2++;
            } while (v <= nh0Var.d(i2));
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
