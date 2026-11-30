package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
public final class ei2 implements jv9, vaa, pb6, tb6 {
    public final hv9[] E;
    public final th2 F;
    public zh2 G;
    public ip4 H;
    public m63 I;
    public long J;
    public long K;
    public int L;
    public pg0 M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public long R;
    public boolean S;
    public final int a;
    public final int[] b;
    public final ip4[] c;
    public final boolean[] d;
    public final ya3 e;
    public final m63 f;
    public final kp h;
    public final w9f n;
    public final vy6 r;
    public final o31 s;
    public final ArrayList w;
    public final List x;
    public final hv9 y;

    public ei2(int i, int[] iArr, ip4[] ip4VarArr, ya3 ya3Var, m63 m63Var, vy6 vy6Var, long j, zr3 zr3Var, wr3 wr3Var, w9f w9fVar, kp kpVar, boolean z, long j2, zb9 zb9Var) {
        vy6 vy6Var2;
        this.a = i;
        this.b = iArr;
        this.c = ip4VarArr;
        this.e = ya3Var;
        this.f = m63Var;
        this.h = kpVar;
        this.n = w9fVar;
        if (zb9Var != null) {
            vy6Var2 = new vy6(zb9Var, (byte) 5);
        } else {
            vy6Var2 = new vy6("ChunkSampleStream");
        }
        this.r = vy6Var2;
        this.s = new o31((byte) 2);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.E = new hv9[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        hv9[] hv9VarArr = new hv9[i2];
        zr3Var.getClass();
        hv9 hv9Var = new hv9(vy6Var, zr3Var, wr3Var);
        this.y = hv9Var;
        iArr2[0] = i;
        hv9VarArr[0] = hv9Var;
        int i3 = 0;
        while (i3 < length) {
            hv9 hv9Var2 = new hv9(vy6Var, null, null);
            this.E[i3] = hv9Var2;
            int i4 = i3 + 1;
            hv9VarArr[i4] = hv9Var2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.F = new th2(iArr2, hv9VarArr, (byte) 8);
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
                pg0 pg0Var = (pg0) this.w.get(i);
                ip4 ip4Var = pg0Var.d;
                if (!ip4Var.equals(this.H)) {
                    this.h.i(this.a, ip4Var, pg0Var.e, pg0Var.f, pg0Var.h);
                }
                this.H = ip4Var;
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
        } while (((pg0) arrayList.get(i2)).e(0) <= i);
        return i2 - 1;
    }

    public final void C(m63 m63Var) {
        hv9[] hv9VarArr;
        this.I = m63Var;
        hv9 hv9Var = this.y;
        hv9Var.l();
        tr3 tr3Var = hv9Var.h;
        if (tr3Var != null) {
            tr3Var.c(hv9Var.e);
            hv9Var.h = null;
            hv9Var.g = null;
        }
        for (hv9 hv9Var2 : this.E) {
            hv9Var2.l();
            tr3 tr3Var2 = hv9Var2.h;
            if (tr3Var2 != null) {
                tr3Var2.c(hv9Var2.e);
                hv9Var2.h = null;
                hv9Var2.g = null;
            }
        }
        this.r.g0(this);
    }

    @Override
    public final void R0(sb6 sb6Var, long j, long j2, int i) {
        zh2 zh2Var = (zh2) sb6Var;
        mb6 mb6Var = new mb6(zh2Var.a, zh2Var.b, j);
        if (i != 0) {
            p4b p4bVar = zh2Var.r;
            mb6Var.d = p4bVar.c;
            mb6Var.e = p4bVar.d;
            mb6Var.f = j2;
            mb6Var.g = p4bVar.b;
        }
        this.h.v(new nb6(mb6Var), zh2Var.c, this.a, zh2Var.d, zh2Var.e, zh2Var.f, zh2Var.h, zh2Var.n, i);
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
        hv9[] hv9VarArr;
        hv9 hv9Var = this.y;
        hv9Var.G(true);
        tr3 tr3Var = hv9Var.h;
        if (tr3Var != null) {
            tr3Var.c(hv9Var.e);
            hv9Var.h = null;
            hv9Var.g = null;
        }
        for (hv9 hv9Var2 : this.E) {
            hv9Var2.G(true);
            tr3 tr3Var2 = hv9Var2.h;
            if (tr3Var2 != null) {
                tr3Var2.c(hv9Var2.e);
                hv9Var2.h = null;
                hv9Var2.g = null;
            }
        }
        for (wa3 wa3Var : this.e.h) {
            p31 p31Var = wa3Var.a;
            if (p31Var != null) {
                p31Var.a.release();
            }
        }
        m63 m63Var = this.I;
        if (m63Var != null) {
            synchronized (m63Var) {
                hi8 hi8Var = (hi8) m63Var.E.remove(this);
                if (hi8Var != null) {
                    hv9 hv9Var3 = hi8Var.a;
                    hv9Var3.G(true);
                    tr3 tr3Var3 = hv9Var3.h;
                    if (tr3Var3 != null) {
                        tr3Var3.c(null);
                        hv9Var3.h = null;
                        hv9Var3.g = null;
                    }
                }
            }
        }
    }

    @Override
    public final defpackage.qb6 c2(defpackage.sb6 r28, long r29, long r31, java.io.IOException r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ei2.c2(sb6, long, long, java.io.IOException, int):qb6");
    }

    @Override
    public final boolean e() {
        return this.r.Z();
    }

    @Override
    public final void f(sb6 sb6Var, long j, long j2, boolean z) {
        zh2 zh2Var = (zh2) sb6Var;
        this.G = null;
        this.M = null;
        mb6 mb6Var = new mb6(zh2Var.a, zh2Var.b, j);
        p4b p4bVar = zh2Var.r;
        mb6Var.d = p4bVar.c;
        mb6Var.e = p4bVar.d;
        mb6Var.f = j2;
        mb6Var.g = p4bVar.b;
        nb6 nb6Var = new nb6(mb6Var);
        this.n.getClass();
        this.h.o(nb6Var, zh2Var.c, this.a, zh2Var.d, zh2Var.e, zh2Var.f, zh2Var.h, zh2Var.n);
        if (!z) {
            if (y()) {
                this.y.G(false);
                for (hv9 hv9Var : this.E) {
                    hv9Var.G(false);
                }
            } else if (zh2Var instanceof pg0) {
                ArrayList arrayList = this.w;
                v(arrayList.size() - 1);
                if (arrayList.isEmpty()) {
                    this.J = this.K;
                }
            }
            this.f.f(this);
        }
    }

    @Override
    public final void f0(sb6 sb6Var, long j, long j2) {
        zh2 zh2Var = (zh2) sb6Var;
        this.G = null;
        ya3 ya3Var = this.e;
        wa3[] wa3VarArr = ya3Var.h;
        if (zh2Var instanceof qq5) {
            int e = ya3Var.i.e(((qq5) zh2Var).d);
            wa3 wa3Var = wa3VarArr[e];
            if (wa3Var.d == null) {
                p31 p31Var = wa3Var.a;
                p31Var.getClass();
                ai2 a = p31Var.a();
                if (a != null) {
                    ee9 ee9Var = wa3Var.b;
                    wa3VarArr[e] = new wa3(wa3Var.e, ee9Var, wa3Var.c, wa3Var.a, wa3Var.f, new hh2(a, ee9Var.c, (byte) 1));
                }
            }
        }
        hi8 hi8Var = ya3Var.g;
        if (hi8Var != null) {
            long j3 = hi8Var.d;
            if (j3 == -9223372036854775807L || zh2Var.n > j3) {
                hi8Var.d = zh2Var.n;
            }
            hi8Var.e.h = true;
        }
        mb6 mb6Var = new mb6(zh2Var.a, zh2Var.b, j);
        p4b p4bVar = zh2Var.r;
        mb6Var.d = p4bVar.c;
        mb6Var.e = p4bVar.d;
        mb6Var.f = j2;
        mb6Var.g = p4bVar.b;
        nb6 nb6Var = new nb6(mb6Var);
        this.n.getClass();
        this.h.q(nb6Var, zh2Var.c, this.a, zh2Var.d, zh2Var.e, zh2Var.f, zh2Var.h, zh2Var.n);
        this.f.f(this);
    }

    @Override
    public final void g() {
        vy6 vy6Var = this.r;
        vy6Var.g();
        this.y.C();
        if (!vy6Var.Z()) {
            ya3 ya3Var = this.e;
            kh0 kh0Var = ya3Var.l;
            if (kh0Var == null) {
                ya3Var.a.g();
                return;
            }
            throw kh0Var;
        }
    }

    @Override
    public final long h() {
        if (y()) {
            return this.J;
        }
        if (this.S) {
            return Long.MIN_VALUE;
        }
        return w().n;
    }

    @Override
    public final int i(vn4 vn4Var, ba3 ba3Var, int i) {
        boolean z;
        if (!this.P && z()) {
            z = true;
        } else {
            z = false;
        }
        if (!y() && !z && !this.Q) {
            pg0 pg0Var = this.M;
            hv9 hv9Var = this.y;
            if (pg0Var == null || pg0Var.e(0) > hv9Var.v()) {
                A();
                return hv9Var.F(vn4Var, ba3Var, i, this.S);
            }
            return -3;
        }
        return -3;
    }

    @Override
    public final boolean k() {
        if (!y() && this.y.A(this.S)) {
            return true;
        }
        return false;
    }

    @Override
    public final int o(long j) {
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
        hv9 hv9Var = this.y;
        int x = hv9Var.x(j, z2);
        pg0 pg0Var = this.M;
        if (pg0Var != null) {
            x = Math.min(x, pg0Var.e(0) - hv9Var.v());
        }
        hv9Var.L(x);
        A();
        return x;
    }

    @Override
    public final boolean s(defpackage.bc6 r60) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ei2.s(bc6):boolean");
    }

    @Override
    public final long t() {
        if (this.S) {
            return Long.MIN_VALUE;
        }
        if (y()) {
            return this.J;
        }
        long j = this.K;
        pg0 w = w();
        if (!w.d()) {
            ArrayList arrayList = this.w;
            if (arrayList.size() > 1) {
                w = (pg0) b00.g(2, arrayList);
            } else {
                w = null;
            }
        }
        if (w != null) {
            j = Math.max(j, w.n);
        }
        return Math.max(j, this.y.s());
    }

    @Override
    public final void u(long j) {
        int size;
        boolean z;
        vy6 vy6Var = this.r;
        if (!vy6Var.U() && !y()) {
            boolean Z = vy6Var.Z();
            List list = this.x;
            ya3 ya3Var = this.e;
            boolean z2 = false;
            ArrayList arrayList = this.w;
            if (Z) {
                zh2 zh2Var = this.G;
                zh2Var.getClass();
                boolean z3 = zh2Var instanceof pg0;
                if (!z3 || !x(arrayList.size() - 1)) {
                    long j2 = this.R;
                    if (j2 == Long.MIN_VALUE || zh2Var.h < j2) {
                        if (ya3Var.l == null) {
                            z2 = ya3Var.i.g(j, zh2Var, list);
                        }
                        if (!z2) {
                            return;
                        }
                    }
                    vy6Var.u();
                    if (z3) {
                        this.M = (pg0) zh2Var;
                        return;
                    }
                    return;
                }
                return;
            }
            int size2 = arrayList.size();
            if (ya3Var.l == null && ya3Var.i.length() >= 2) {
                size = ya3Var.i.k(j, list);
            } else {
                size = list.size();
            }
            int min = Math.min(size2, size);
            if (this.R != Long.MIN_VALUE) {
                z = false;
                while (min > 0 && ((pg0) arrayList.get(min - 1)).h >= this.R) {
                    min--;
                    z = true;
                }
            } else {
                z = false;
            }
            if (min < arrayList.size()) {
                yye.p(!vy6Var.Z());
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
                    long j3 = w().n;
                    pg0 v = v(min);
                    if (arrayList.isEmpty()) {
                        this.J = this.K;
                    }
                    this.S = false;
                    this.h.B(v.h, this.a, j3);
                }
            }
            if (z) {
                this.J = -9223372036854775807L;
                this.S = true;
            }
        }
    }

    public final pg0 v(int i) {
        ArrayList arrayList = this.w;
        pg0 pg0Var = (pg0) arrayList.get(i);
        xec.Y(i, arrayList.size(), arrayList);
        this.L = Math.max(this.L, arrayList.size());
        int i2 = 0;
        this.y.o(pg0Var.e(0));
        while (true) {
            hv9[] hv9VarArr = this.E;
            if (i2 < hv9VarArr.length) {
                hv9 hv9Var = hv9VarArr[i2];
                i2++;
                hv9Var.o(pg0Var.e(i2));
            } else {
                return pg0Var;
            }
        }
    }

    public final pg0 w() {
        return (pg0) b00.g(1, this.w);
    }

    public final boolean x(int i) {
        int v;
        pg0 pg0Var = (pg0) this.w.get(i);
        if (this.y.v() <= pg0Var.e(0)) {
            int i2 = 0;
            do {
                hv9[] hv9VarArr = this.E;
                if (i2 >= hv9VarArr.length) {
                    return false;
                }
                v = hv9VarArr[i2].v();
                i2++;
            } while (v <= pg0Var.e(i2));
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
        if ((this.N || this.O) && !this.S && !this.r.U()) {
            return true;
        }
        return false;
    }
}
