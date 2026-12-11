package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
public final class uj2 implements o0a, aga, fg6, jg6 {
    public final m0a[] E;
    public final jj2 F;
    public pj2 G;
    public sr4 H;
    public k83 I;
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
    public final sr4[] c;
    public final boolean[] d;
    public final wc3 e;
    public final k83 f;
    public final jq h;
    public final wff n;
    public final x27 r;
    public final w41 s;
    public final ArrayList w;
    public final List x;
    public final m0a y;

    public uj2(int i, int[] iArr, sr4[] sr4VarArr, wc3 wc3Var, k83 k83Var, x27 x27Var, long j, yt3 yt3Var, vt3 vt3Var, wff wffVar, jq jqVar, boolean z, long j2, lh9 lh9Var) {
        x27 x27Var2;
        this.a = i;
        this.b = iArr;
        this.c = sr4VarArr;
        this.e = wc3Var;
        this.f = k83Var;
        this.h = jqVar;
        this.n = wffVar;
        if (lh9Var != null) {
            x27Var2 = new x27(lh9Var, (byte) 5);
        } else {
            x27Var2 = new x27("ChunkSampleStream");
        }
        this.r = x27Var2;
        this.s = new w41((byte) 2);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.E = new m0a[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        m0a[] m0aVarArr = new m0a[i2];
        yt3Var.getClass();
        m0a m0aVar = new m0a(x27Var, yt3Var, vt3Var);
        this.y = m0aVar;
        iArr2[0] = i;
        m0aVarArr[0] = m0aVar;
        int i3 = 0;
        while (i3 < length) {
            m0a m0aVar2 = new m0a(x27Var, null, null);
            this.E[i3] = m0aVar2;
            int i4 = i3 + 1;
            m0aVarArr[i4] = m0aVar2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.F = new jj2(iArr2, m0aVarArr, (byte) 8);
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
                zh0 zh0Var = (zh0) this.w.get(i);
                sr4 sr4Var = zh0Var.d;
                if (!sr4Var.equals(this.H)) {
                    this.h.i(this.a, sr4Var, zh0Var.e, zh0Var.f, zh0Var.h);
                }
                this.H = sr4Var;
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
        } while (((zh0) arrayList.get(i2)).e(0) <= i);
        return i2 - 1;
    }

    public final void C(k83 k83Var) {
        m0a[] m0aVarArr;
        this.I = k83Var;
        m0a m0aVar = this.y;
        m0aVar.l();
        st3 st3Var = m0aVar.h;
        if (st3Var != null) {
            st3Var.c(m0aVar.e);
            m0aVar.h = null;
            m0aVar.g = null;
        }
        for (m0a m0aVar2 : this.E) {
            m0aVar2.l();
            st3 st3Var2 = m0aVar2.h;
            if (st3Var2 != null) {
                st3Var2.c(m0aVar2.e);
                m0aVar2.h = null;
                m0aVar2.g = null;
            }
        }
        this.r.e0(this);
    }

    @Override
    public final void J0(ig6 ig6Var, long j, long j2, int i) {
        pj2 pj2Var = (pj2) ig6Var;
        cg6 cg6Var = new cg6(pj2Var.a, pj2Var.b, j);
        if (i != 0) {
            hab habVar = pj2Var.r;
            cg6Var.d = habVar.c;
            cg6Var.e = habVar.d;
            cg6Var.f = j2;
            cg6Var.g = habVar.b;
        }
        this.h.u(new dg6(cg6Var), pj2Var.c, this.a, pj2Var.d, pj2Var.e, pj2Var.f, pj2Var.h, pj2Var.n, i);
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
        m0a[] m0aVarArr;
        m0a m0aVar = this.y;
        m0aVar.G(true);
        st3 st3Var = m0aVar.h;
        if (st3Var != null) {
            st3Var.c(m0aVar.e);
            m0aVar.h = null;
            m0aVar.g = null;
        }
        for (m0a m0aVar2 : this.E) {
            m0aVar2.G(true);
            st3 st3Var2 = m0aVar2.h;
            if (st3Var2 != null) {
                st3Var2.c(m0aVar2.e);
                m0aVar2.h = null;
                m0aVar2.g = null;
            }
        }
        for (uc3 uc3Var : this.e.h) {
            x41 x41Var = uc3Var.a;
            if (x41Var != null) {
                x41Var.a.release();
            }
        }
        k83 k83Var = this.I;
        if (k83Var != null) {
            synchronized (k83Var) {
                wn8 wn8Var = (wn8) k83Var.E.remove(this);
                if (wn8Var != null) {
                    m0a m0aVar3 = wn8Var.a;
                    m0aVar3.G(true);
                    st3 st3Var3 = m0aVar3.h;
                    if (st3Var3 != null) {
                        st3Var3.c(null);
                        m0aVar3.h = null;
                        m0aVar3.g = null;
                    }
                }
            }
        }
    }

    @Override
    public final defpackage.gg6 c2(defpackage.ig6 r28, long r29, long r31, java.io.IOException r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uj2.c2(ig6, long, long, java.io.IOException, int):gg6");
    }

    @Override
    public final long e() {
        if (y()) {
            return this.J;
        }
        if (this.S) {
            return Long.MIN_VALUE;
        }
        return w().n;
    }

    @Override
    public final void e0(ig6 ig6Var, long j, long j2) {
        pj2 pj2Var = (pj2) ig6Var;
        this.G = null;
        wc3 wc3Var = this.e;
        uc3[] uc3VarArr = wc3Var.h;
        if (pj2Var instanceof dv5) {
            int e = wc3Var.i.e(((dv5) pj2Var).d);
            uc3 uc3Var = uc3VarArr[e];
            if (uc3Var.d == null) {
                x41 x41Var = uc3Var.a;
                x41Var.getClass();
                qj2 a = x41Var.a();
                if (a != null) {
                    rj9 rj9Var = uc3Var.b;
                    uc3VarArr[e] = new uc3(uc3Var.e, rj9Var, uc3Var.c, uc3Var.a, uc3Var.f, new xi2(a, rj9Var.c, (byte) 1));
                }
            }
        }
        wn8 wn8Var = wc3Var.g;
        if (wn8Var != null) {
            long j3 = wn8Var.d;
            if (j3 == -9223372036854775807L || pj2Var.n > j3) {
                wn8Var.d = pj2Var.n;
            }
            wn8Var.e.h = true;
        }
        cg6 cg6Var = new cg6(pj2Var.a, pj2Var.b, j);
        hab habVar = pj2Var.r;
        cg6Var.d = habVar.c;
        cg6Var.e = habVar.d;
        cg6Var.f = j2;
        cg6Var.g = habVar.b;
        dg6 dg6Var = new dg6(cg6Var);
        this.n.getClass();
        this.h.q(dg6Var, pj2Var.c, this.a, pj2Var.d, pj2Var.e, pj2Var.f, pj2Var.h, pj2Var.n);
        this.f.f(this);
    }

    @Override
    public final void f() {
        x27 x27Var = this.r;
        x27Var.f();
        this.y.C();
        if (!x27Var.Y()) {
            wc3 wc3Var = this.e;
            ti0 ti0Var = wc3Var.l;
            if (ti0Var == null) {
                wc3Var.a.f();
                return;
            }
            throw ti0Var;
        }
    }

    @Override
    public final boolean g() {
        return this.r.Y();
    }

    @Override
    public final void h(ig6 ig6Var, long j, long j2, boolean z) {
        pj2 pj2Var = (pj2) ig6Var;
        this.G = null;
        this.M = null;
        cg6 cg6Var = new cg6(pj2Var.a, pj2Var.b, j);
        hab habVar = pj2Var.r;
        cg6Var.d = habVar.c;
        cg6Var.e = habVar.d;
        cg6Var.f = j2;
        cg6Var.g = habVar.b;
        dg6 dg6Var = new dg6(cg6Var);
        this.n.getClass();
        this.h.o(dg6Var, pj2Var.c, this.a, pj2Var.d, pj2Var.e, pj2Var.f, pj2Var.h, pj2Var.n);
        if (!z) {
            if (y()) {
                this.y.G(false);
                for (m0a m0aVar : this.E) {
                    m0aVar.G(false);
                }
            } else if (pj2Var instanceof zh0) {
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
        m0a m0aVar = this.y;
        int x = m0aVar.x(j, z2);
        zh0 zh0Var = this.M;
        if (zh0Var != null) {
            x = Math.min(x, zh0Var.e(0) - m0aVar.v());
        }
        m0aVar.L(x);
        A();
        return x;
    }

    @Override
    public final int r(bq4 bq4Var, zb3 zb3Var, int i) {
        boolean z;
        if (!this.P && z()) {
            z = true;
        } else {
            z = false;
        }
        if (!y() && !z && !this.Q) {
            zh0 zh0Var = this.M;
            m0a m0aVar = this.y;
            if (zh0Var == null || zh0Var.e(0) > m0aVar.v()) {
                A();
                return m0aVar.F(bq4Var, zb3Var, i, this.S);
            }
            return -3;
        }
        return -3;
    }

    @Override
    public final boolean s(defpackage.rg6 r60) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uj2.s(rg6):boolean");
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
        zh0 w = w();
        if (!w.d()) {
            ArrayList arrayList = this.w;
            if (arrayList.size() > 1) {
                w = (zh0) j10.g(2, arrayList);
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
        x27 x27Var = this.r;
        if (!x27Var.U() && !y()) {
            boolean Y = x27Var.Y();
            List list = this.x;
            wc3 wc3Var = this.e;
            boolean z2 = false;
            ArrayList arrayList = this.w;
            if (Y) {
                pj2 pj2Var = this.G;
                pj2Var.getClass();
                boolean z3 = pj2Var instanceof zh0;
                if (!z3 || !x(arrayList.size() - 1)) {
                    long j2 = this.R;
                    if (j2 == Long.MIN_VALUE || pj2Var.h < j2) {
                        if (wc3Var.l == null) {
                            z2 = wc3Var.i.g(j, pj2Var, list);
                        }
                        if (!z2) {
                            return;
                        }
                    }
                    x27Var.v();
                    if (z3) {
                        this.M = (zh0) pj2Var;
                        return;
                    }
                    return;
                }
                return;
            }
            int size2 = arrayList.size();
            if (wc3Var.l == null && wc3Var.i.length() >= 2) {
                size = wc3Var.i.k(j, list);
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
                g5f.p(!x27Var.Y());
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
                    zh0 v = v(min);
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

    public final zh0 v(int i) {
        ArrayList arrayList = this.w;
        zh0 zh0Var = (zh0) arrayList.get(i);
        nkc.Y(i, arrayList.size(), arrayList);
        this.L = Math.max(this.L, arrayList.size());
        int i2 = 0;
        this.y.o(zh0Var.e(0));
        while (true) {
            m0a[] m0aVarArr = this.E;
            if (i2 < m0aVarArr.length) {
                m0a m0aVar = m0aVarArr[i2];
                i2++;
                m0aVar.o(zh0Var.e(i2));
            } else {
                return zh0Var;
            }
        }
    }

    public final zh0 w() {
        return (zh0) j10.g(1, this.w);
    }

    public final boolean x(int i) {
        int v;
        zh0 zh0Var = (zh0) this.w.get(i);
        if (this.y.v() <= zh0Var.e(0)) {
            int i2 = 0;
            do {
                m0a[] m0aVarArr = this.E;
                if (i2 >= m0aVarArr.length) {
                    return false;
                }
                v = m0aVarArr[i2].v();
                i2++;
            } while (v <= zh0Var.e(i2));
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
