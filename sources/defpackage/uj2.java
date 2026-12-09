package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
public final class uj2 implements x0a, iga, gg6, kg6 {
    public final v0a[] E;
    public final jj2 F;
    public pj2 G;
    public ur4 H;
    public m83 I;
    public long J;
    public long K;
    public int L;
    public yh0 M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public long R;
    public boolean S;
    public final int a;
    public final int[] b;
    public final ur4[] c;
    public final boolean[] d;
    public final yc3 e;
    public final m83 f;
    public final jq h;
    public final egf n;
    public final j37 r;
    public final w41 s;
    public final ArrayList w;
    public final List x;
    public final v0a y;

    public uj2(int i, int[] iArr, ur4[] ur4VarArr, yc3 yc3Var, m83 m83Var, j37 j37Var, long j, au3 au3Var, xt3 xt3Var, egf egfVar, jq jqVar, boolean z, long j2, uh9 uh9Var) {
        j37 j37Var2;
        this.a = i;
        this.b = iArr;
        this.c = ur4VarArr;
        this.e = yc3Var;
        this.f = m83Var;
        this.h = jqVar;
        this.n = egfVar;
        if (uh9Var != null) {
            j37Var2 = new j37(uh9Var, (byte) 5);
        } else {
            j37Var2 = new j37("ChunkSampleStream");
        }
        this.r = j37Var2;
        this.s = new w41((byte) 2);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.E = new v0a[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        v0a[] v0aVarArr = new v0a[i2];
        au3Var.getClass();
        v0a v0aVar = new v0a(j37Var, au3Var, xt3Var);
        this.y = v0aVar;
        iArr2[0] = i;
        v0aVarArr[0] = v0aVar;
        int i3 = 0;
        while (i3 < length) {
            v0a v0aVar2 = new v0a(j37Var, null, null);
            this.E[i3] = v0aVar2;
            int i4 = i3 + 1;
            v0aVarArr[i4] = v0aVar2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.F = new jj2(iArr2, v0aVarArr, (byte) 8);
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
                yh0 yh0Var = (yh0) this.w.get(i);
                ur4 ur4Var = yh0Var.d;
                if (!ur4Var.equals(this.H)) {
                    this.h.i(this.a, ur4Var, yh0Var.e, yh0Var.f, yh0Var.h);
                }
                this.H = ur4Var;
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
        } while (((yh0) arrayList.get(i2)).e(0) <= i);
        return i2 - 1;
    }

    public final void C(m83 m83Var) {
        v0a[] v0aVarArr;
        this.I = m83Var;
        v0a v0aVar = this.y;
        v0aVar.l();
        ut3 ut3Var = v0aVar.h;
        if (ut3Var != null) {
            ut3Var.c(v0aVar.e);
            v0aVar.h = null;
            v0aVar.g = null;
        }
        for (v0a v0aVar2 : this.E) {
            v0aVar2.l();
            ut3 ut3Var2 = v0aVar2.h;
            if (ut3Var2 != null) {
                ut3Var2.c(v0aVar2.e);
                v0aVar2.h = null;
                v0aVar2.g = null;
            }
        }
        this.r.h0(this);
    }

    @Override
    public final void Q0(jg6 jg6Var, long j, long j2, int i) {
        pj2 pj2Var = (pj2) jg6Var;
        dg6 dg6Var = new dg6(pj2Var.a, pj2Var.b, j);
        if (i != 0) {
            mab mabVar = pj2Var.r;
            dg6Var.d = mabVar.c;
            dg6Var.e = mabVar.d;
            dg6Var.f = j2;
            dg6Var.g = mabVar.b;
        }
        this.h.v(new eg6(dg6Var), pj2Var.c, this.a, pj2Var.d, pj2Var.e, pj2Var.f, pj2Var.h, pj2Var.n, i);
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
        v0a[] v0aVarArr;
        v0a v0aVar = this.y;
        v0aVar.G(true);
        ut3 ut3Var = v0aVar.h;
        if (ut3Var != null) {
            ut3Var.c(v0aVar.e);
            v0aVar.h = null;
            v0aVar.g = null;
        }
        for (v0a v0aVar2 : this.E) {
            v0aVar2.G(true);
            ut3 ut3Var2 = v0aVar2.h;
            if (ut3Var2 != null) {
                ut3Var2.c(v0aVar2.e);
                v0aVar2.h = null;
                v0aVar2.g = null;
            }
        }
        for (wc3 wc3Var : this.e.h) {
            x41 x41Var = wc3Var.a;
            if (x41Var != null) {
                x41Var.a.release();
            }
        }
        m83 m83Var = this.I;
        if (m83Var != null) {
            synchronized (m83Var) {
                go8 go8Var = (go8) m83Var.E.remove(this);
                if (go8Var != null) {
                    v0a v0aVar3 = go8Var.a;
                    v0aVar3.G(true);
                    ut3 ut3Var3 = v0aVar3.h;
                    if (ut3Var3 != null) {
                        ut3Var3.c(null);
                        v0aVar3.h = null;
                        v0aVar3.g = null;
                    }
                }
            }
        }
    }

    @Override
    public final defpackage.hg6 d2(defpackage.jg6 r28, long r29, long r31, java.io.IOException r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uj2.d2(jg6, long, long, java.io.IOException, int):hg6");
    }

    @Override
    public final boolean e() {
        return this.r.c0();
    }

    @Override
    public final void f() {
        j37 j37Var = this.r;
        j37Var.f();
        this.y.C();
        if (!j37Var.c0()) {
            yc3 yc3Var = this.e;
            si0 si0Var = yc3Var.l;
            if (si0Var == null) {
                yc3Var.a.f();
                return;
            }
            throw si0Var;
        }
    }

    @Override
    public final void f0(jg6 jg6Var, long j, long j2) {
        pj2 pj2Var = (pj2) jg6Var;
        this.G = null;
        yc3 yc3Var = this.e;
        wc3[] wc3VarArr = yc3Var.h;
        if (pj2Var instanceof ev5) {
            int e = yc3Var.i.e(((ev5) pj2Var).d);
            wc3 wc3Var = wc3VarArr[e];
            if (wc3Var.d == null) {
                x41 x41Var = wc3Var.a;
                x41Var.getClass();
                qj2 a = x41Var.a();
                if (a != null) {
                    ak9 ak9Var = wc3Var.b;
                    wc3VarArr[e] = new wc3(wc3Var.e, ak9Var, wc3Var.c, wc3Var.a, wc3Var.f, new xi2(a, ak9Var.c, (byte) 1));
                }
            }
        }
        go8 go8Var = yc3Var.g;
        if (go8Var != null) {
            long j3 = go8Var.d;
            if (j3 == -9223372036854775807L || pj2Var.n > j3) {
                go8Var.d = pj2Var.n;
            }
            go8Var.e.h = true;
        }
        dg6 dg6Var = new dg6(pj2Var.a, pj2Var.b, j);
        mab mabVar = pj2Var.r;
        dg6Var.d = mabVar.c;
        dg6Var.e = mabVar.d;
        dg6Var.f = j2;
        dg6Var.g = mabVar.b;
        eg6 eg6Var = new eg6(dg6Var);
        this.n.getClass();
        this.h.q(eg6Var, pj2Var.c, this.a, pj2Var.d, pj2Var.e, pj2Var.f, pj2Var.h, pj2Var.n);
        this.f.o(this);
    }

    @Override
    public final long g() {
        if (y()) {
            return this.J;
        }
        if (this.S) {
            return Long.MIN_VALUE;
        }
        return w().n;
    }

    @Override
    public final void h(jg6 jg6Var, long j, long j2, boolean z) {
        pj2 pj2Var = (pj2) jg6Var;
        this.G = null;
        this.M = null;
        dg6 dg6Var = new dg6(pj2Var.a, pj2Var.b, j);
        mab mabVar = pj2Var.r;
        dg6Var.d = mabVar.c;
        dg6Var.e = mabVar.d;
        dg6Var.f = j2;
        dg6Var.g = mabVar.b;
        eg6 eg6Var = new eg6(dg6Var);
        this.n.getClass();
        this.h.o(eg6Var, pj2Var.c, this.a, pj2Var.d, pj2Var.e, pj2Var.f, pj2Var.h, pj2Var.n);
        if (!z) {
            if (y()) {
                this.y.G(false);
                for (v0a v0aVar : this.E) {
                    v0aVar.G(false);
                }
            } else if (pj2Var instanceof yh0) {
                ArrayList arrayList = this.w;
                v(arrayList.size() - 1);
                if (arrayList.isEmpty()) {
                    this.J = this.K;
                }
            }
            this.f.o(this);
        }
    }

    @Override
    public final boolean j() {
        if (!y() && this.y.A(this.S)) {
            return true;
        }
        return false;
    }

    @Override
    public final int n(long j) {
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
        v0a v0aVar = this.y;
        int x = v0aVar.x(j, z2);
        yh0 yh0Var = this.M;
        if (yh0Var != null) {
            x = Math.min(x, yh0Var.e(0) - v0aVar.v());
        }
        v0aVar.L(x);
        A();
        return x;
    }

    @Override
    public final int o(dq4 dq4Var, bc3 bc3Var, int i) {
        boolean z;
        if (!this.P && z()) {
            z = true;
        } else {
            z = false;
        }
        if (!y() && !z && !this.Q) {
            yh0 yh0Var = this.M;
            v0a v0aVar = this.y;
            if (yh0Var == null || yh0Var.e(0) > v0aVar.v()) {
                A();
                return v0aVar.F(dq4Var, bc3Var, i, this.S);
            }
            return -3;
        }
        return -3;
    }

    @Override
    public final boolean s(defpackage.sg6 r60) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uj2.s(sg6):boolean");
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
        yh0 w = w();
        if (!w.d()) {
            ArrayList arrayList = this.w;
            if (arrayList.size() > 1) {
                w = (yh0) k10.g(2, arrayList);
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
        j37 j37Var = this.r;
        if (!j37Var.X() && !y()) {
            boolean c0 = j37Var.c0();
            List list = this.x;
            yc3 yc3Var = this.e;
            boolean z2 = false;
            ArrayList arrayList = this.w;
            if (c0) {
                pj2 pj2Var = this.G;
                pj2Var.getClass();
                boolean z3 = pj2Var instanceof yh0;
                if (!z3 || !x(arrayList.size() - 1)) {
                    long j2 = this.R;
                    if (j2 == Long.MIN_VALUE || pj2Var.h < j2) {
                        if (yc3Var.l == null) {
                            z2 = yc3Var.i.g(j, pj2Var, list);
                        }
                        if (!z2) {
                            return;
                        }
                    }
                    j37Var.u();
                    if (z3) {
                        this.M = (yh0) pj2Var;
                        return;
                    }
                    return;
                }
                return;
            }
            int size2 = arrayList.size();
            if (yc3Var.l == null && yc3Var.i.length() >= 2) {
                size = yc3Var.i.k(j, list);
            } else {
                size = list.size();
            }
            int min = Math.min(size2, size);
            if (this.R != Long.MIN_VALUE) {
                z = false;
                while (min > 0 && ((yh0) arrayList.get(min - 1)).h >= this.R) {
                    min--;
                    z = true;
                }
            } else {
                z = false;
            }
            if (min < arrayList.size()) {
                p5f.p(!j37Var.c0());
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
                    yh0 v = v(min);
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

    public final yh0 v(int i) {
        ArrayList arrayList = this.w;
        yh0 yh0Var = (yh0) arrayList.get(i);
        wkc.Y(i, arrayList.size(), arrayList);
        this.L = Math.max(this.L, arrayList.size());
        int i2 = 0;
        this.y.o(yh0Var.e(0));
        while (true) {
            v0a[] v0aVarArr = this.E;
            if (i2 < v0aVarArr.length) {
                v0a v0aVar = v0aVarArr[i2];
                i2++;
                v0aVar.o(yh0Var.e(i2));
            } else {
                return yh0Var;
            }
        }
    }

    public final yh0 w() {
        return (yh0) k10.g(1, this.w);
    }

    public final boolean x(int i) {
        int v;
        yh0 yh0Var = (yh0) this.w.get(i);
        if (this.y.v() <= yh0Var.e(0)) {
            int i2 = 0;
            do {
                v0a[] v0aVarArr = this.E;
                if (i2 >= v0aVarArr.length) {
                    return false;
                }
                v = v0aVarArr[i2].v();
                i2++;
            } while (v <= yh0Var.e(i2));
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
        if ((this.N || this.O) && !this.S && !this.r.X()) {
            return true;
        }
        return false;
    }
}
