package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
public final class km2 implements caa, zpa, qn6, un6 {
    public final aaa[] H;
    public final la7 I;
    public fm2 J;
    public gx4 K;
    public gb3 L;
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
    public final gx4[] c;
    public final boolean[] d;
    public final bg3 e;
    public final gb3 f;
    public final lr h;
    public final jxe n;
    public final ma7 r;
    public final l61 s;
    public final ArrayList w;
    public final List x;
    public final aaa y;

    public km2(int i, int[] iArr, gx4[] gx4VarArr, bg3 bg3Var, gb3 gb3Var, z63 z63Var, long j, jy3 jy3Var, gy3 gy3Var, jxe jxeVar, lr lrVar, boolean z, long j2, hq9 hq9Var) {
        ma7 ma7Var;
        this.a = i;
        this.b = iArr;
        this.c = gx4VarArr;
        this.e = bg3Var;
        this.f = gb3Var;
        this.h = lrVar;
        this.n = jxeVar;
        if (hq9Var != null) {
            ma7Var = new ma7(hq9Var, (byte) 5);
        } else {
            ma7Var = new ma7("ChunkSampleStream");
        }
        this.r = ma7Var;
        this.s = new l61((byte) 2);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.H = new aaa[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        aaa[] aaaVarArr = new aaa[i2];
        jy3Var.getClass();
        aaa aaaVar = new aaa(z63Var, jy3Var, gy3Var);
        this.y = aaaVar;
        iArr2[0] = i;
        aaaVarArr[0] = aaaVar;
        int i3 = 0;
        while (i3 < length) {
            aaa aaaVar2 = new aaa(z63Var, null, null);
            this.H[i3] = aaaVar2;
            int i4 = i3 + 1;
            aaaVarArr[i4] = aaaVar2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.I = new la7(iArr2, aaaVarArr, (byte) 7);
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
        if ((this.Q || this.R) && !this.V && !this.r.Z()) {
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
                gx4 gx4Var = lj0Var.d;
                if (!gx4Var.equals(this.K)) {
                    this.h.j(this.a, gx4Var, lj0Var.e, lj0Var.f, lj0Var.h);
                }
                this.K = gx4Var;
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

    public final void E(gb3 gb3Var) {
        aaa[] aaaVarArr;
        this.L = gb3Var;
        aaa aaaVar = this.y;
        aaaVar.l();
        dy3 dy3Var = aaaVar.h;
        if (dy3Var != null) {
            dy3Var.c(aaaVar.e);
            aaaVar.h = null;
            aaaVar.g = null;
        }
        for (aaa aaaVar2 : this.H) {
            aaaVar2.l();
            dy3 dy3Var2 = aaaVar2.h;
            if (dy3Var2 != null) {
                dy3Var2.c(aaaVar2.e);
                aaaVar2.h = null;
                aaaVar2.g = null;
            }
        }
        this.r.l0(this);
    }

    @Override
    public final void F(tn6 tn6Var, long j, long j2, int i) {
        fm2 fm2Var = (fm2) tn6Var;
        nn6 nn6Var = new nn6(fm2Var.a, fm2Var.b, j);
        if (i != 0) {
            rkb rkbVar = fm2Var.r;
            nn6Var.d = rkbVar.c;
            nn6Var.e = rkbVar.d;
            nn6Var.f = j2;
            nn6Var.g = rkbVar.b;
        }
        this.h.v(new on6(nn6Var), fm2Var.c, this.a, fm2Var.d, fm2Var.e, fm2Var.f, fm2Var.h, fm2Var.n, i);
    }

    public final void G(long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.km2.G(long):void");
    }

    @Override
    public final defpackage.rn6 V(defpackage.tn6 r28, long r29, long r31, java.io.IOException r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.km2.V(tn6, long, long, java.io.IOException, int):rn6");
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
        aaa[] aaaVarArr;
        aaa aaaVar = this.y;
        aaaVar.G(true);
        dy3 dy3Var = aaaVar.h;
        if (dy3Var != null) {
            dy3Var.c(aaaVar.e);
            aaaVar.h = null;
            aaaVar.g = null;
        }
        for (aaa aaaVar2 : this.H) {
            aaaVar2.G(true);
            dy3 dy3Var2 = aaaVar2.h;
            if (dy3Var2 != null) {
                dy3Var2.c(aaaVar2.e);
                aaaVar2.h = null;
                aaaVar2.g = null;
            }
        }
        for (zf3 zf3Var : this.e.h) {
            m61 m61Var = zf3Var.a;
            if (m61Var != null) {
                m61Var.a.release();
            }
        }
        gb3 gb3Var = this.L;
        if (gb3Var != null) {
            synchronized (gb3Var) {
                gw8 gw8Var = (gw8) gb3Var.H.remove(this);
                if (gw8Var != null) {
                    aaa aaaVar3 = gw8Var.a;
                    aaaVar3.G(true);
                    dy3 dy3Var3 = aaaVar3.h;
                    if (dy3Var3 != null) {
                        dy3Var3.c(null);
                        aaaVar3.h = null;
                        aaaVar3.g = null;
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
        ma7 ma7Var = this.r;
        ma7Var.g();
        this.y.C();
        if (!ma7Var.d0()) {
            bg3 bg3Var = this.e;
            fk0 fk0Var = bg3Var.l;
            if (fk0Var == null) {
                bg3Var.a.g();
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
    public final void l(tn6 tn6Var, long j, long j2, boolean z) {
        fm2 fm2Var = (fm2) tn6Var;
        this.J = null;
        this.P = null;
        nn6 nn6Var = new nn6(fm2Var.a, fm2Var.b, j);
        rkb rkbVar = fm2Var.r;
        nn6Var.d = rkbVar.c;
        nn6Var.e = rkbVar.d;
        nn6Var.f = j2;
        nn6Var.g = rkbVar.b;
        on6 on6Var = new on6(nn6Var);
        this.n.getClass();
        this.h.p(on6Var, fm2Var.c, this.a, fm2Var.d, fm2Var.e, fm2Var.f, fm2Var.h, fm2Var.n);
        if (!z) {
            if (A()) {
                this.y.G(false);
                for (aaa aaaVar : this.H) {
                    aaaVar.G(false);
                }
            } else if (fm2Var instanceof lj0) {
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
        aaa aaaVar = this.y;
        int x = aaaVar.x(j, z2);
        lj0 lj0Var = this.P;
        if (lj0Var != null) {
            x = Math.min(x, lj0Var.d(0) - aaaVar.v());
        }
        aaaVar.L(x);
        C();
        return x;
    }

    @Override
    public final int r(yi4 yi4Var, ze3 ze3Var, int i) {
        boolean z;
        if (!this.S && B()) {
            z = true;
        } else {
            z = false;
        }
        if (!A() && !z && !this.T) {
            lj0 lj0Var = this.P;
            aaa aaaVar = this.y;
            if (lj0Var == null || lj0Var.d(0) > aaaVar.v()) {
                C();
                return aaaVar.F(yi4Var, ze3Var, i, this.V);
            }
            return -3;
        }
        return -3;
    }

    @Override
    public final boolean t(defpackage.co6 r60) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.km2.t(co6):boolean");
    }

    @Override
    public final void u(tn6 tn6Var, long j, long j2) {
        fm2 fm2Var = (fm2) tn6Var;
        this.J = null;
        bg3 bg3Var = this.e;
        zf3[] zf3VarArr = bg3Var.h;
        if (fm2Var instanceof b26) {
            int e = bg3Var.i.e(((b26) fm2Var).d);
            zf3 zf3Var = zf3VarArr[e];
            if (zf3Var.d == null) {
                m61 m61Var = zf3Var.a;
                m61Var.getClass();
                gm2 a = m61Var.a();
                if (a != null) {
                    ns9 ns9Var = zf3Var.b;
                    zf3VarArr[e] = new zf3(zf3Var.e, ns9Var, zf3Var.c, zf3Var.a, zf3Var.f, new nl2(a, ns9Var.c, (byte) 1));
                }
            }
        }
        gw8 gw8Var = bg3Var.g;
        if (gw8Var != null) {
            long j3 = gw8Var.d;
            if (j3 == -9223372036854775807L || fm2Var.n > j3) {
                gw8Var.d = fm2Var.n;
            }
            gw8Var.e.h = true;
        }
        nn6 nn6Var = new nn6(fm2Var.a, fm2Var.b, j);
        rkb rkbVar = fm2Var.r;
        nn6Var.d = rkbVar.c;
        nn6Var.e = rkbVar.d;
        nn6Var.f = j2;
        nn6Var.g = rkbVar.b;
        on6 on6Var = new on6(nn6Var);
        this.n.getClass();
        this.h.r(on6Var, fm2Var.c, this.a, fm2Var.d, fm2Var.e, fm2Var.f, fm2Var.h, fm2Var.n);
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
        ma7 ma7Var = this.r;
        if (!ma7Var.Z() && !A()) {
            boolean d0 = ma7Var.d0();
            List list = this.x;
            bg3 bg3Var = this.e;
            boolean z2 = false;
            ArrayList arrayList = this.w;
            if (d0) {
                fm2 fm2Var = this.J;
                fm2Var.getClass();
                boolean z3 = fm2Var instanceof lj0;
                if (!z3 || !z(arrayList.size() - 1)) {
                    long j2 = this.U;
                    if (j2 == Long.MIN_VALUE || fm2Var.h < j2) {
                        if (bg3Var.l == null) {
                            z2 = bg3Var.i.g(j, fm2Var, list);
                        }
                        if (!z2) {
                            return;
                        }
                    }
                    ma7Var.p();
                    if (z3) {
                        this.P = (lj0) fm2Var;
                        return;
                    }
                    return;
                }
                return;
            }
            int size2 = arrayList.size();
            if (bg3Var.l == null && bg3Var.i.length() >= 2) {
                size = bg3Var.i.k(j, list);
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
                tjf.q(!ma7Var.d0());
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
        swc.d0(i, arrayList.size(), arrayList);
        this.O = Math.max(this.O, arrayList.size());
        int i2 = 0;
        this.y.o(lj0Var.d(0));
        while (true) {
            aaa[] aaaVarArr = this.H;
            if (i2 < aaaVarArr.length) {
                aaa aaaVar = aaaVarArr[i2];
                i2++;
                aaaVar.o(lj0Var.d(i2));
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
                aaa[] aaaVarArr = this.H;
                if (i2 >= aaaVarArr.length) {
                    return false;
                }
                v = aaaVarArr[i2].v();
                i2++;
            } while (v <= lj0Var.d(i2));
            return true;
        }
        return true;
    }
}
