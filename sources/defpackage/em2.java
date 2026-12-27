package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
public final class em2 implements uaa, rqa, mn6, qn6 {
    public final saa[] H;
    public final sa7 I;
    public yl2 J;
    public cx4 K;
    public ab3 L;
    public long M;
    public long N;
    public int O;
    public ij0 P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public long U;
    public boolean V;
    public final int a;
    public final int[] b;
    public final cx4[] c;
    public final boolean[] d;
    public final vf3 e;
    public final ab3 f;
    public final jr h;
    public final yhg n;
    public final ta7 r;
    public final h61 s;
    public final ArrayList w;
    public final List x;
    public final saa y;

    public em2(int i, int[] iArr, cx4[] cx4VarArr, vf3 vf3Var, ab3 ab3Var, t63 t63Var, long j, fy3 fy3Var, cy3 cy3Var, yhg yhgVar, jr jrVar, boolean z, long j2, br9 br9Var) {
        ta7 ta7Var;
        this.a = i;
        this.b = iArr;
        this.c = cx4VarArr;
        this.e = vf3Var;
        this.f = ab3Var;
        this.h = jrVar;
        this.n = yhgVar;
        if (br9Var != null) {
            ta7Var = new ta7(br9Var, (byte) 5);
        } else {
            ta7Var = new ta7("ChunkSampleStream");
        }
        this.r = ta7Var;
        this.s = new h61((byte) 2);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.H = new saa[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        saa[] saaVarArr = new saa[i2];
        fy3Var.getClass();
        saa saaVar = new saa(t63Var, fy3Var, cy3Var);
        this.y = saaVar;
        iArr2[0] = i;
        saaVarArr[0] = saaVar;
        int i3 = 0;
        while (i3 < length) {
            saa saaVar2 = new saa(t63Var, null, null);
            this.H[i3] = saaVar2;
            int i4 = i3 + 1;
            saaVarArr[i4] = saaVar2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.I = new sa7(iArr2, saaVarArr, (byte) 7);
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
        if ((this.Q || this.R) && !this.V && !this.r.X()) {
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
                ij0 ij0Var = (ij0) this.w.get(i);
                cx4 cx4Var = ij0Var.d;
                if (!cx4Var.equals(this.K)) {
                    this.h.j(this.a, cx4Var, ij0Var.e, ij0Var.f, ij0Var.h);
                }
                this.K = cx4Var;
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
        } while (((ij0) arrayList.get(i2)).d(0) <= i);
        return i2 - 1;
    }

    public final void D(ab3 ab3Var) {
        saa[] saaVarArr;
        this.L = ab3Var;
        saa saaVar = this.y;
        saaVar.l();
        zx3 zx3Var = saaVar.h;
        if (zx3Var != null) {
            zx3Var.c(saaVar.e);
            saaVar.h = null;
            saaVar.g = null;
        }
        for (saa saaVar2 : this.H) {
            saaVar2.l();
            zx3 zx3Var2 = saaVar2.h;
            if (zx3Var2 != null) {
                zx3Var2.c(saaVar2.e);
                saaVar2.h = null;
                saaVar2.g = null;
            }
        }
        this.r.i0(this);
    }

    public final void E(long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.em2.E(long):void");
    }

    @Override
    public final void G(pn6 pn6Var, long j, long j2) {
        yl2 yl2Var = (yl2) pn6Var;
        this.J = null;
        vf3 vf3Var = this.e;
        tf3[] tf3VarArr = vf3Var.h;
        if (yl2Var instanceof x16) {
            int e = vf3Var.i.e(((x16) yl2Var).d);
            tf3 tf3Var = tf3VarArr[e];
            if (tf3Var.d == null) {
                i61 i61Var = tf3Var.a;
                i61Var.getClass();
                zl2 a = i61Var.a();
                if (a != null) {
                    gt9 gt9Var = tf3Var.b;
                    tf3VarArr[e] = new tf3(tf3Var.e, gt9Var, tf3Var.c, tf3Var.a, tf3Var.f, new gl2(a, gt9Var.c, (byte) 1));
                }
            }
        }
        bx8 bx8Var = vf3Var.g;
        if (bx8Var != null) {
            long j3 = bx8Var.d;
            if (j3 == -9223372036854775807L || yl2Var.n > j3) {
                bx8Var.d = yl2Var.n;
            }
            bx8Var.e.h = true;
        }
        jn6 jn6Var = new jn6(yl2Var.a, yl2Var.b, j);
        jlb jlbVar = yl2Var.r;
        jn6Var.d = jlbVar.c;
        jn6Var.e = jlbVar.d;
        jn6Var.f = j2;
        jn6Var.g = jlbVar.b;
        kn6 kn6Var = new kn6(jn6Var);
        this.n.getClass();
        this.h.r(kn6Var, yl2Var.c, this.a, yl2Var.d, yl2Var.e, yl2Var.f, yl2Var.h, yl2Var.n);
        this.f.b0(this);
    }

    @Override
    public final defpackage.nn6 N0(defpackage.pn6 r28, long r29, long r31, java.io.IOException r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.em2.N0(pn6, long, long, java.io.IOException, int):nn6");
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
    public final void b() {
        ta7 ta7Var = this.r;
        ta7Var.b();
        this.y.C();
        if (!ta7Var.b0()) {
            vf3 vf3Var = this.e;
            ck0 ck0Var = vf3Var.l;
            if (ck0Var == null) {
                vf3Var.a.b();
                return;
            }
            throw ck0Var;
        }
    }

    @Override
    public final void d() {
        saa[] saaVarArr;
        saa saaVar = this.y;
        saaVar.G(true);
        zx3 zx3Var = saaVar.h;
        if (zx3Var != null) {
            zx3Var.c(saaVar.e);
            saaVar.h = null;
            saaVar.g = null;
        }
        for (saa saaVar2 : this.H) {
            saaVar2.G(true);
            zx3 zx3Var2 = saaVar2.h;
            if (zx3Var2 != null) {
                zx3Var2.c(saaVar2.e);
                saaVar2.h = null;
                saaVar2.g = null;
            }
        }
        for (tf3 tf3Var : this.e.h) {
            i61 i61Var = tf3Var.a;
            if (i61Var != null) {
                i61Var.a.release();
            }
        }
        ab3 ab3Var = this.L;
        if (ab3Var != null) {
            synchronized (ab3Var) {
                bx8 bx8Var = (bx8) ab3Var.H.remove(this);
                if (bx8Var != null) {
                    saa saaVar3 = bx8Var.a;
                    saaVar3.G(true);
                    zx3 zx3Var3 = saaVar3.h;
                    if (zx3Var3 != null) {
                        zx3Var3.c(null);
                        saaVar3.h = null;
                        saaVar3.g = null;
                    }
                }
            }
        }
    }

    @Override
    public final boolean f() {
        return this.r.b0();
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
        if (!this.S && A()) {
            z = true;
        } else {
            z = false;
        }
        if (z() || z || this.T) {
            return 0;
        }
        boolean z2 = this.V;
        saa saaVar = this.y;
        int x = saaVar.x(j, z2);
        ij0 ij0Var = this.P;
        if (ij0Var != null) {
            x = Math.min(x, ij0Var.d(0) - saaVar.v());
        }
        saaVar.L(x);
        B();
        return x;
    }

    @Override
    public final void p(pn6 pn6Var, long j, long j2, boolean z) {
        yl2 yl2Var = (yl2) pn6Var;
        this.J = null;
        this.P = null;
        jn6 jn6Var = new jn6(yl2Var.a, yl2Var.b, j);
        jlb jlbVar = yl2Var.r;
        jn6Var.d = jlbVar.c;
        jn6Var.e = jlbVar.d;
        jn6Var.f = j2;
        jn6Var.g = jlbVar.b;
        kn6 kn6Var = new kn6(jn6Var);
        this.n.getClass();
        this.h.p(kn6Var, yl2Var.c, this.a, yl2Var.d, yl2Var.e, yl2Var.f, yl2Var.h, yl2Var.n);
        if (!z) {
            if (z()) {
                this.y.G(false);
                for (saa saaVar : this.H) {
                    saaVar.G(false);
                }
            } else if (yl2Var instanceof ij0) {
                ArrayList arrayList = this.w;
                w(arrayList.size() - 1);
                if (arrayList.isEmpty()) {
                    this.M = this.N;
                }
            }
            this.f.b0(this);
        }
    }

    @Override
    public final boolean s(defpackage.yn6 r60) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.em2.s(yn6):boolean");
    }

    @Override
    public final long t() {
        if (this.V) {
            return Long.MIN_VALUE;
        }
        if (z()) {
            return this.M;
        }
        long j = this.N;
        ij0 x = x();
        if (!x.c()) {
            ArrayList arrayList = this.w;
            if (arrayList.size() > 1) {
                x = (ij0) w50.g(2, arrayList);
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
    public final int u(ti4 ti4Var, te3 te3Var, int i) {
        boolean z;
        if (!this.S && A()) {
            z = true;
        } else {
            z = false;
        }
        if (!z() && !z && !this.T) {
            ij0 ij0Var = this.P;
            saa saaVar = this.y;
            if (ij0Var == null || ij0Var.d(0) > saaVar.v()) {
                B();
                return saaVar.F(ti4Var, te3Var, i, this.V);
            }
            return -3;
        }
        return -3;
    }

    @Override
    public final void v(long j) {
        int size;
        boolean z;
        ta7 ta7Var = this.r;
        if (!ta7Var.X() && !z()) {
            boolean b0 = ta7Var.b0();
            List list = this.x;
            vf3 vf3Var = this.e;
            boolean z2 = false;
            ArrayList arrayList = this.w;
            if (b0) {
                yl2 yl2Var = this.J;
                yl2Var.getClass();
                boolean z3 = yl2Var instanceof ij0;
                if (!z3 || !y(arrayList.size() - 1)) {
                    long j2 = this.U;
                    if (j2 == Long.MIN_VALUE || yl2Var.h < j2) {
                        if (vf3Var.l == null) {
                            z2 = vf3Var.i.g(j, yl2Var, list);
                        }
                        if (!z2) {
                            return;
                        }
                    }
                    ta7Var.r();
                    if (z3) {
                        this.P = (ij0) yl2Var;
                        return;
                    }
                    return;
                }
                return;
            }
            int size2 = arrayList.size();
            if (vf3Var.l == null && vf3Var.i.length() >= 2) {
                size = vf3Var.i.k(j, list);
            } else {
                size = list.size();
            }
            int min = Math.min(size2, size);
            if (this.U != Long.MIN_VALUE) {
                z = false;
                while (min > 0 && ((ij0) arrayList.get(min - 1)).h >= this.U) {
                    min--;
                    z = true;
                }
            } else {
                z = false;
            }
            if (min < arrayList.size()) {
                i4h.q(!ta7Var.b0());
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
                    ij0 w = w(min);
                    if (arrayList.isEmpty()) {
                        this.M = this.N;
                    }
                    this.V = false;
                    this.h.C(w.h, this.a, j3);
                }
            }
            if (z) {
                this.M = -9223372036854775807L;
                this.V = true;
            }
        }
    }

    public final ij0 w(int i) {
        ArrayList arrayList = this.w;
        ij0 ij0Var = (ij0) arrayList.get(i);
        ghe.d0(i, arrayList.size(), arrayList);
        this.O = Math.max(this.O, arrayList.size());
        int i2 = 0;
        this.y.o(ij0Var.d(0));
        while (true) {
            saa[] saaVarArr = this.H;
            if (i2 < saaVarArr.length) {
                saa saaVar = saaVarArr[i2];
                i2++;
                saaVar.o(ij0Var.d(i2));
            } else {
                return ij0Var;
            }
        }
    }

    @Override
    public final void w0(pn6 pn6Var, long j, long j2, int i) {
        yl2 yl2Var = (yl2) pn6Var;
        jn6 jn6Var = new jn6(yl2Var.a, yl2Var.b, j);
        if (i != 0) {
            jlb jlbVar = yl2Var.r;
            jn6Var.d = jlbVar.c;
            jn6Var.e = jlbVar.d;
            jn6Var.f = j2;
            jn6Var.g = jlbVar.b;
        }
        this.h.v(new kn6(jn6Var), yl2Var.c, this.a, yl2Var.d, yl2Var.e, yl2Var.f, yl2Var.h, yl2Var.n, i);
    }

    public final ij0 x() {
        return (ij0) w50.g(1, this.w);
    }

    public final boolean y(int i) {
        int v;
        ij0 ij0Var = (ij0) this.w.get(i);
        if (this.y.v() <= ij0Var.d(0)) {
            int i2 = 0;
            do {
                saa[] saaVarArr = this.H;
                if (i2 >= saaVarArr.length) {
                    return false;
                }
                v = saaVarArr[i2].v();
                i2++;
            } while (v <= ij0Var.d(i2));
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
