package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
public final class jl2 implements o9a, ipa, km6, om6 {
    public final m9a[] H;
    public final yk2 I;
    public el2 J;
    public ew4 K;
    public ea3 L;
    public long M;
    public long N;
    public int O;
    public li0 P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public long U;
    public boolean V;
    public final int a;
    public final int[] b;
    public final ew4[] c;
    public final boolean[] d;
    public final af3 e;
    public final ea3 f;
    public final lq h;
    public final ewe n;
    public final p97 r;
    public final n51 s;
    public final ArrayList w;
    public final List x;
    public final m9a y;

    public jl2(int i, int[] iArr, ew4[] ew4VarArr, af3 af3Var, ea3 ea3Var, re3 re3Var, long j, dx3 dx3Var, ax3 ax3Var, ewe eweVar, lq lqVar, boolean z, long j2, pp9 pp9Var) {
        p97 p97Var;
        this.a = i;
        this.b = iArr;
        this.c = ew4VarArr;
        this.e = af3Var;
        this.f = ea3Var;
        this.h = lqVar;
        this.n = eweVar;
        if (pp9Var != null) {
            p97Var = new p97(pp9Var, (byte) 5);
        } else {
            p97Var = new p97("ChunkSampleStream");
        }
        this.r = p97Var;
        this.s = new n51((byte) 2);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.H = new m9a[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        m9a[] m9aVarArr = new m9a[i2];
        dx3Var.getClass();
        m9a m9aVar = new m9a(re3Var, dx3Var, ax3Var);
        this.y = m9aVar;
        iArr2[0] = i;
        m9aVarArr[0] = m9aVar;
        int i3 = 0;
        while (i3 < length) {
            m9a m9aVar2 = new m9a(re3Var, null, null);
            this.H[i3] = m9aVar2;
            int i4 = i3 + 1;
            m9aVarArr[i4] = m9aVar2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.I = new yk2(iArr2, m9aVarArr, (byte) 8);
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
                li0 li0Var = (li0) this.w.get(i);
                ew4 ew4Var = li0Var.d;
                if (!ew4Var.equals(this.K)) {
                    this.h.j(this.a, ew4Var, li0Var.e, li0Var.f, li0Var.h);
                }
                this.K = ew4Var;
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
        } while (((li0) arrayList.get(i2)).d(0) <= i);
        return i2 - 1;
    }

    public final void E(ea3 ea3Var) {
        m9a[] m9aVarArr;
        this.L = ea3Var;
        m9a m9aVar = this.y;
        m9aVar.l();
        xw3 xw3Var = m9aVar.h;
        if (xw3Var != null) {
            xw3Var.c(m9aVar.e);
            m9aVar.h = null;
            m9aVar.g = null;
        }
        for (m9a m9aVar2 : this.H) {
            m9aVar2.l();
            xw3 xw3Var2 = m9aVar2.h;
            if (xw3Var2 != null) {
                xw3Var2.c(m9aVar2.e);
                m9aVar2.h = null;
                m9aVar2.g = null;
            }
        }
        this.r.i0(this);
    }

    public final void F(long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl2.F(long):void");
    }

    @Override
    public final void G(nm6 nm6Var, long j, long j2, int i) {
        el2 el2Var = (el2) nm6Var;
        hm6 hm6Var = new hm6(el2Var.a, el2Var.b, j);
        if (i != 0) {
            sjb sjbVar = el2Var.r;
            hm6Var.d = sjbVar.c;
            hm6Var.e = sjbVar.d;
            hm6Var.f = j2;
            hm6Var.g = sjbVar.b;
        }
        this.h.v(new im6(hm6Var), el2Var.c, this.a, el2Var.d, el2Var.e, el2Var.f, el2Var.h, el2Var.n, i);
    }

    @Override
    public final defpackage.lm6 V(defpackage.nm6 r28, long r29, long r31, java.io.IOException r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl2.V(nm6, long, long, java.io.IOException, int):lm6");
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
    public final int b(bb4 bb4Var, xd3 xd3Var, int i) {
        boolean z;
        if (!this.S && B()) {
            z = true;
        } else {
            z = false;
        }
        if (!A() && !z && !this.T) {
            li0 li0Var = this.P;
            m9a m9aVar = this.y;
            if (li0Var == null || li0Var.d(0) > m9aVar.v()) {
                C();
                return m9aVar.F(bb4Var, xd3Var, i, this.V);
            }
            return -3;
        }
        return -3;
    }

    @Override
    public final void d() {
        m9a[] m9aVarArr;
        m9a m9aVar = this.y;
        m9aVar.G(true);
        xw3 xw3Var = m9aVar.h;
        if (xw3Var != null) {
            xw3Var.c(m9aVar.e);
            m9aVar.h = null;
            m9aVar.g = null;
        }
        for (m9a m9aVar2 : this.H) {
            m9aVar2.G(true);
            xw3 xw3Var2 = m9aVar2.h;
            if (xw3Var2 != null) {
                xw3Var2.c(m9aVar2.e);
                m9aVar2.h = null;
                m9aVar2.g = null;
            }
        }
        for (ye3 ye3Var : this.e.h) {
            o51 o51Var = ye3Var.a;
            if (o51Var != null) {
                o51Var.a.release();
            }
        }
        ea3 ea3Var = this.L;
        if (ea3Var != null) {
            synchronized (ea3Var) {
                tv8 tv8Var = (tv8) ea3Var.H.remove(this);
                if (tv8Var != null) {
                    m9a m9aVar3 = tv8Var.a;
                    m9aVar3.G(true);
                    xw3 xw3Var3 = m9aVar3.h;
                    if (xw3Var3 != null) {
                        xw3Var3.c(null);
                        m9aVar3.h = null;
                        m9aVar3.g = null;
                    }
                }
            }
        }
    }

    @Override
    public final boolean f() {
        return this.r.c0();
    }

    @Override
    public final void g() {
        p97 p97Var = this.r;
        p97Var.g();
        this.y.C();
        if (!p97Var.c0()) {
            af3 af3Var = this.e;
            fj0 fj0Var = af3Var.l;
            if (fj0Var == null) {
                af3Var.a.g();
                return;
            }
            throw fj0Var;
        }
    }

    @Override
    public final long i() {
        if (A()) {
            return this.M;
        }
        if (this.V) {
            return Long.MIN_VALUE;
        }
        return y().n;
    }

    @Override
    public final boolean k() {
        if (!A() && this.y.A(this.V)) {
            return true;
        }
        return false;
    }

    @Override
    public final void o(nm6 nm6Var, long j, long j2, boolean z) {
        el2 el2Var = (el2) nm6Var;
        this.J = null;
        this.P = null;
        hm6 hm6Var = new hm6(el2Var.a, el2Var.b, j);
        sjb sjbVar = el2Var.r;
        hm6Var.d = sjbVar.c;
        hm6Var.e = sjbVar.d;
        hm6Var.f = j2;
        hm6Var.g = sjbVar.b;
        im6 im6Var = new im6(hm6Var);
        this.n.getClass();
        this.h.p(im6Var, el2Var.c, this.a, el2Var.d, el2Var.e, el2Var.f, el2Var.h, el2Var.n);
        if (!z) {
            if (A()) {
                this.y.G(false);
                for (m9a m9aVar : this.H) {
                    m9aVar.G(false);
                }
            } else if (el2Var instanceof li0) {
                ArrayList arrayList = this.w;
                r(arrayList.size() - 1);
                if (arrayList.isEmpty()) {
                    this.M = this.N;
                }
            }
            this.f.V(this);
        }
    }

    @Override
    public final int p(long j) {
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
        m9a m9aVar = this.y;
        int x = m9aVar.x(j, z2);
        li0 li0Var = this.P;
        if (li0Var != null) {
            x = Math.min(x, li0Var.d(0) - m9aVar.v());
        }
        m9aVar.L(x);
        C();
        return x;
    }

    public final li0 r(int i) {
        ArrayList arrayList = this.w;
        li0 li0Var = (li0) arrayList.get(i);
        ovc.d0(i, arrayList.size(), arrayList);
        this.O = Math.max(this.O, arrayList.size());
        int i2 = 0;
        this.y.o(li0Var.d(0));
        while (true) {
            m9a[] m9aVarArr = this.H;
            if (i2 < m9aVarArr.length) {
                m9a m9aVar = m9aVarArr[i2];
                i2++;
                m9aVar.o(li0Var.d(i2));
            } else {
                return li0Var;
            }
        }
    }

    @Override
    public final boolean u(defpackage.wm6 r60) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl2.u(wm6):boolean");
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
        li0 y = y();
        if (!y.c()) {
            ArrayList arrayList = this.w;
            if (arrayList.size() > 1) {
                y = (li0) y40.g(2, arrayList);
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
        p97 p97Var = this.r;
        if (!p97Var.Y() && !A()) {
            boolean c0 = p97Var.c0();
            List list = this.x;
            af3 af3Var = this.e;
            boolean z2 = false;
            ArrayList arrayList = this.w;
            if (c0) {
                el2 el2Var = this.J;
                el2Var.getClass();
                boolean z3 = el2Var instanceof li0;
                if (!z3 || !z(arrayList.size() - 1)) {
                    long j2 = this.U;
                    if (j2 == Long.MIN_VALUE || el2Var.h < j2) {
                        if (af3Var.l == null) {
                            z2 = af3Var.i.g(j, el2Var, list);
                        }
                        if (!z2) {
                            return;
                        }
                    }
                    p97Var.o();
                    if (z3) {
                        this.P = (li0) el2Var;
                        return;
                    }
                    return;
                }
                return;
            }
            int size2 = arrayList.size();
            if (af3Var.l == null && af3Var.i.length() >= 2) {
                size = af3Var.i.k(j, list);
            } else {
                size = list.size();
            }
            int min = Math.min(size2, size);
            if (this.U != Long.MIN_VALUE) {
                z = false;
                while (min > 0 && ((li0) arrayList.get(min - 1)).h >= this.U) {
                    min--;
                    z = true;
                }
            } else {
                z = false;
            }
            if (min < arrayList.size()) {
                nif.q(!p97Var.c0());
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
                    li0 r = r(min);
                    if (arrayList.isEmpty()) {
                        this.M = this.N;
                    }
                    this.V = false;
                    this.h.B(r.h, this.a, j3);
                }
            }
            if (z) {
                this.M = -9223372036854775807L;
                this.V = true;
            }
        }
    }

    @Override
    public final void x(nm6 nm6Var, long j, long j2) {
        el2 el2Var = (el2) nm6Var;
        this.J = null;
        af3 af3Var = this.e;
        ye3[] ye3VarArr = af3Var.h;
        if (el2Var instanceof y06) {
            int e = af3Var.i.e(((y06) el2Var).d);
            ye3 ye3Var = ye3VarArr[e];
            if (ye3Var.d == null) {
                o51 o51Var = ye3Var.a;
                o51Var.getClass();
                fl2 a = o51Var.a();
                if (a != null) {
                    vr9 vr9Var = ye3Var.b;
                    ye3VarArr[e] = new ye3(ye3Var.e, vr9Var, ye3Var.c, ye3Var.a, ye3Var.f, new mk2(a, vr9Var.c, (byte) 1));
                }
            }
        }
        tv8 tv8Var = af3Var.g;
        if (tv8Var != null) {
            long j3 = tv8Var.d;
            if (j3 == -9223372036854775807L || el2Var.n > j3) {
                tv8Var.d = el2Var.n;
            }
            tv8Var.e.h = true;
        }
        hm6 hm6Var = new hm6(el2Var.a, el2Var.b, j);
        sjb sjbVar = el2Var.r;
        hm6Var.d = sjbVar.c;
        hm6Var.e = sjbVar.d;
        hm6Var.f = j2;
        hm6Var.g = sjbVar.b;
        im6 im6Var = new im6(hm6Var);
        this.n.getClass();
        this.h.r(im6Var, el2Var.c, this.a, el2Var.d, el2Var.e, el2Var.f, el2Var.h, el2Var.n);
        this.f.V(this);
    }

    public final li0 y() {
        return (li0) y40.g(1, this.w);
    }

    public final boolean z(int i) {
        int v;
        li0 li0Var = (li0) this.w.get(i);
        if (this.y.v() <= li0Var.d(0)) {
            int i2 = 0;
            do {
                m9a[] m9aVarArr = this.H;
                if (i2 >= m9aVarArr.length) {
                    return false;
                }
                v = m9aVarArr[i2].v();
                i2++;
            } while (v <= li0Var.d(i2));
            return true;
        }
        return true;
    }
}
