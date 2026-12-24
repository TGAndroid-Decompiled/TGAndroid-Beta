package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
public final class mm2 implements cba, zqa, tn6, xn6 {
    public final aba[] H;
    public final ab7 I;
    public hm2 J;
    public ix4 K;
    public ib3 L;
    public long M;
    public long N;
    public int O;
    public lj0 P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public long U;
    public boolean V;
    public final int a;
    public final int[] b;
    public final ix4[] c;
    public final boolean[] d;
    public final dg3 e;
    public final ib3 f;
    public final lr h;
    public final sye n;
    public final bb7 r;
    public final n61 s;
    public final ArrayList w;
    public final List x;
    public final aba y;

    public mm2(int i, int[] iArr, ix4[] ix4VarArr, dg3 dg3Var, ib3 ib3Var, b73 b73Var, long j, ly3 ly3Var, iy3 iy3Var, sye syeVar, lr lrVar, boolean z, long j2, hr9 hr9Var) {
        bb7 bb7Var;
        this.a = i;
        this.b = iArr;
        this.c = ix4VarArr;
        this.e = dg3Var;
        this.f = ib3Var;
        this.h = lrVar;
        this.n = syeVar;
        if (hr9Var != null) {
            bb7Var = new bb7(hr9Var, (byte) 5);
        } else {
            bb7Var = new bb7("ChunkSampleStream");
        }
        this.r = bb7Var;
        this.s = new n61((byte) 2);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.H = new aba[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        aba[] abaVarArr = new aba[i2];
        ly3Var.getClass();
        aba abaVar = new aba(b73Var, ly3Var, iy3Var);
        this.y = abaVar;
        iArr2[0] = i;
        abaVarArr[0] = abaVar;
        int i3 = 0;
        while (i3 < length) {
            aba abaVar2 = new aba(b73Var, null, null);
            this.H[i3] = abaVar2;
            int i4 = i3 + 1;
            abaVarArr[i4] = abaVar2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.I = new ab7(iArr2, abaVarArr, (byte) 7);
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
        if (this.M != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    public final boolean B() {
        if ((this.Q || this.R) && !this.V && !this.r.Y()) {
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
                lj0 lj0Var = (lj0) this.w.get(i);
                ix4 ix4Var = lj0Var.d;
                if (!ix4Var.equals(this.K)) {
                    this.h.j(this.a, ix4Var, lj0Var.e, lj0Var.f, lj0Var.h);
                }
                this.K = ix4Var;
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
        } while (((lj0) arrayList.get(i2)).d(0) <= i);
        return i2 - 1;
    }

    public final void E(ib3 ib3Var) {
        aba[] abaVarArr;
        this.L = ib3Var;
        aba abaVar = this.y;
        abaVar.l();
        fy3 fy3Var = abaVar.h;
        if (fy3Var != null) {
            fy3Var.c(abaVar.e);
            abaVar.h = null;
            abaVar.g = null;
        }
        for (aba abaVar2 : this.H) {
            abaVar2.l();
            fy3 fy3Var2 = abaVar2.h;
            if (fy3Var2 != null) {
                fy3Var2.c(abaVar2.e);
                abaVar2.h = null;
                abaVar2.g = null;
            }
        }
        this.r.l0(this);
    }

    @Override
    public final void F(wn6 wn6Var, long j, long j2, int i) {
        hm2 hm2Var = (hm2) wn6Var;
        qn6 qn6Var = new qn6(hm2Var.a, hm2Var.b, j);
        if (i != 0) {
            qlb qlbVar = hm2Var.r;
            qn6Var.d = qlbVar.c;
            qn6Var.e = qlbVar.d;
            qn6Var.f = j2;
            qn6Var.g = qlbVar.b;
        }
        this.h.v(new rn6(qn6Var), hm2Var.c, this.a, hm2Var.d, hm2Var.e, hm2Var.f, hm2Var.h, hm2Var.n, i);
    }

    public final void G(long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mm2.G(long):void");
    }

    @Override
    public final defpackage.un6 V(defpackage.wn6 r28, long r29, long r31, java.io.IOException r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mm2.V(wn6, long, long, java.io.IOException, int):un6");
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
        aba[] abaVarArr;
        aba abaVar = this.y;
        abaVar.G(true);
        fy3 fy3Var = abaVar.h;
        if (fy3Var != null) {
            fy3Var.c(abaVar.e);
            abaVar.h = null;
            abaVar.g = null;
        }
        for (aba abaVar2 : this.H) {
            abaVar2.G(true);
            fy3 fy3Var2 = abaVar2.h;
            if (fy3Var2 != null) {
                fy3Var2.c(abaVar2.e);
                abaVar2.h = null;
                abaVar2.g = null;
            }
        }
        for (bg3 bg3Var : this.e.h) {
            o61 o61Var = bg3Var.a;
            if (o61Var != null) {
                o61Var.a.release();
            }
        }
        ib3 ib3Var = this.L;
        if (ib3Var != null) {
            synchronized (ib3Var) {
                gx8 gx8Var = (gx8) ib3Var.H.remove(this);
                if (gx8Var != null) {
                    aba abaVar3 = gx8Var.a;
                    abaVar3.G(true);
                    fy3 fy3Var3 = abaVar3.h;
                    if (fy3Var3 != null) {
                        fy3Var3.c(null);
                        abaVar3.h = null;
                        abaVar3.g = null;
                    }
                }
            }
        }
    }

    @Override
    public final boolean f() {
        return this.r.d0();
    }

    @Override
    public final void g() {
        bb7 bb7Var = this.r;
        bb7Var.g();
        this.y.C();
        if (!bb7Var.d0()) {
            dg3 dg3Var = this.e;
            fk0 fk0Var = dg3Var.l;
            if (fk0Var == null) {
                dg3Var.a.g();
                return;
            }
            throw fk0Var;
        }
    }

    @Override
    public final long h() {
        if (A()) {
            return this.M;
        }
        if (this.V) {
            return Long.MIN_VALUE;
        }
        return y().n;
    }

    @Override
    public final boolean j() {
        if (!A() && this.y.A(this.V)) {
            return true;
        }
        return false;
    }

    @Override
    public final void l(wn6 wn6Var, long j, long j2, boolean z) {
        hm2 hm2Var = (hm2) wn6Var;
        this.J = null;
        this.P = null;
        qn6 qn6Var = new qn6(hm2Var.a, hm2Var.b, j);
        qlb qlbVar = hm2Var.r;
        qn6Var.d = qlbVar.c;
        qn6Var.e = qlbVar.d;
        qn6Var.f = j2;
        qn6Var.g = qlbVar.b;
        rn6 rn6Var = new rn6(qn6Var);
        this.n.getClass();
        this.h.p(rn6Var, hm2Var.c, this.a, hm2Var.d, hm2Var.e, hm2Var.f, hm2Var.h, hm2Var.n);
        if (!z) {
            if (A()) {
                this.y.G(false);
                for (aba abaVar : this.H) {
                    abaVar.G(false);
                }
            } else if (hm2Var instanceof lj0) {
                ArrayList arrayList = this.w;
                x(arrayList.size() - 1);
                if (arrayList.isEmpty()) {
                    this.M = this.N;
                }
            }
            this.f.R(this);
        }
    }

    @Override
    public final int o(long j) {
        boolean z;
        if (!this.S && B()) {
            z = true;
        } else {
            z = false;
        }
        if (A() || z || this.T) {
            return 0;
        }
        boolean z2 = this.V;
        aba abaVar = this.y;
        int x = abaVar.x(j, z2);
        lj0 lj0Var = this.P;
        if (lj0Var != null) {
            x = Math.min(x, lj0Var.d(0) - abaVar.v());
        }
        abaVar.L(x);
        C();
        return x;
    }

    @Override
    public final int r(aj4 aj4Var, bf3 bf3Var, int i) {
        boolean z;
        if (!this.S && B()) {
            z = true;
        } else {
            z = false;
        }
        if (!A() && !z && !this.T) {
            lj0 lj0Var = this.P;
            aba abaVar = this.y;
            if (lj0Var == null || lj0Var.d(0) > abaVar.v()) {
                C();
                return abaVar.F(aj4Var, bf3Var, i, this.V);
            }
            return -3;
        }
        return -3;
    }

    @Override
    public final boolean t(defpackage.fo6 r60) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mm2.t(fo6):boolean");
    }

    @Override
    public final void u(wn6 wn6Var, long j, long j2) {
        hm2 hm2Var = (hm2) wn6Var;
        this.J = null;
        dg3 dg3Var = this.e;
        bg3[] bg3VarArr = dg3Var.h;
        if (hm2Var instanceof f26) {
            int e = dg3Var.i.e(((f26) hm2Var).d);
            bg3 bg3Var = bg3VarArr[e];
            if (bg3Var.d == null) {
                o61 o61Var = bg3Var.a;
                o61Var.getClass();
                im2 a = o61Var.a();
                if (a != null) {
                    nt9 nt9Var = bg3Var.b;
                    bg3VarArr[e] = new bg3(bg3Var.e, nt9Var, bg3Var.c, bg3Var.a, bg3Var.f, new pl2(a, nt9Var.c, (byte) 1));
                }
            }
        }
        gx8 gx8Var = dg3Var.g;
        if (gx8Var != null) {
            long j3 = gx8Var.d;
            if (j3 == -9223372036854775807L || hm2Var.n > j3) {
                gx8Var.d = hm2Var.n;
            }
            gx8Var.e.h = true;
        }
        qn6 qn6Var = new qn6(hm2Var.a, hm2Var.b, j);
        qlb qlbVar = hm2Var.r;
        qn6Var.d = qlbVar.c;
        qn6Var.e = qlbVar.d;
        qn6Var.f = j2;
        qn6Var.g = qlbVar.b;
        rn6 rn6Var = new rn6(qn6Var);
        this.n.getClass();
        this.h.r(rn6Var, hm2Var.c, this.a, hm2Var.d, hm2Var.e, hm2Var.f, hm2Var.h, hm2Var.n);
        this.f.R(this);
    }

    @Override
    public final long v() {
        if (this.V) {
            return Long.MIN_VALUE;
        }
        if (A()) {
            return this.M;
        }
        long j = this.N;
        lj0 y = y();
        if (!y.c()) {
            ArrayList arrayList = this.w;
            if (arrayList.size() > 1) {
                y = (lj0) y50.g(2, arrayList);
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
        bb7 bb7Var = this.r;
        if (!bb7Var.Y() && !A()) {
            boolean d0 = bb7Var.d0();
            List list = this.x;
            dg3 dg3Var = this.e;
            boolean z2 = false;
            ArrayList arrayList = this.w;
            if (d0) {
                hm2 hm2Var = this.J;
                hm2Var.getClass();
                boolean z3 = hm2Var instanceof lj0;
                if (!z3 || !z(arrayList.size() - 1)) {
                    long j2 = this.U;
                    if (j2 == Long.MIN_VALUE || hm2Var.h < j2) {
                        if (dg3Var.l == null) {
                            z2 = dg3Var.i.g(j, hm2Var, list);
                        }
                        if (!z2) {
                            return;
                        }
                    }
                    bb7Var.p();
                    if (z3) {
                        this.P = (lj0) hm2Var;
                        return;
                    }
                    return;
                }
                return;
            }
            int size2 = arrayList.size();
            if (dg3Var.l == null && dg3Var.i.length() >= 2) {
                size = dg3Var.i.k(j, list);
            } else {
                size = list.size();
            }
            int min = Math.min(size2, size);
            if (this.U != Long.MIN_VALUE) {
                z = false;
                while (min > 0 && ((lj0) arrayList.get(min - 1)).h >= this.U) {
                    min--;
                    z = true;
                }
            } else {
                z = false;
            }
            if (min < arrayList.size()) {
                alf.q(!bb7Var.d0());
                int size3 = arrayList.size();
                while (true) {
                    if (min < size3) {
                        if (!z(min)) {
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
                    lj0 x = x(min);
                    if (arrayList.isEmpty()) {
                        this.M = this.N;
                    }
                    this.V = false;
                    this.h.B(x.h, this.a, j3);
                }
            }
            if (z) {
                this.M = -9223372036854775807L;
                this.V = true;
            }
        }
    }

    public final lj0 x(int i) {
        ArrayList arrayList = this.w;
        lj0 lj0Var = (lj0) arrayList.get(i);
        ayc.d0(i, arrayList.size(), arrayList);
        this.O = Math.max(this.O, arrayList.size());
        int i2 = 0;
        this.y.o(lj0Var.d(0));
        while (true) {
            aba[] abaVarArr = this.H;
            if (i2 < abaVarArr.length) {
                aba abaVar = abaVarArr[i2];
                i2++;
                abaVar.o(lj0Var.d(i2));
            } else {
                return lj0Var;
            }
        }
    }

    public final lj0 y() {
        return (lj0) y50.g(1, this.w);
    }

    public final boolean z(int i) {
        int v;
        lj0 lj0Var = (lj0) this.w.get(i);
        if (this.y.v() <= lj0Var.d(0)) {
            int i2 = 0;
            do {
                aba[] abaVarArr = this.H;
                if (i2 >= abaVarArr.length) {
                    return false;
                }
                v = abaVarArr[i2].v();
                i2++;
            } while (v <= lj0Var.d(i2));
            return true;
        }
        return true;
    }
}
