package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
public final class lj2 implements rz9, cfa, we6, af6 {
    public final pz9[] E;
    public final aj2 F;
    public gj2 G;
    public mr4 H;
    public c83 I;
    public long J;
    public long K;
    public int L;
    public oh0 M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public long R;
    public boolean S;
    public final int a;
    public final int[] b;
    public final mr4[] c;
    public final boolean[] d;
    public final oc3 e;
    public final c83 f;
    public final xp h;
    public final fff n;
    public final z17 r;
    public final m41 s;
    public final ArrayList w;
    public final List x;
    public final pz9 y;

    public lj2(int i, int[] iArr, mr4[] mr4VarArr, oc3 oc3Var, c83 c83Var, z17 z17Var, long j, st3 st3Var, pt3 pt3Var, fff fffVar, xp xpVar, boolean z, long j2, gg9 gg9Var) {
        z17 z17Var2;
        this.a = i;
        this.b = iArr;
        this.c = mr4VarArr;
        this.e = oc3Var;
        this.f = c83Var;
        this.h = xpVar;
        this.n = fffVar;
        if (gg9Var != null) {
            z17Var2 = new z17(gg9Var, (byte) 5);
        } else {
            z17Var2 = new z17("ChunkSampleStream");
        }
        this.r = z17Var2;
        this.s = new m41((byte) 2);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.E = new pz9[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        pz9[] pz9VarArr = new pz9[i2];
        st3Var.getClass();
        pz9 pz9Var = new pz9(z17Var, st3Var, pt3Var);
        this.y = pz9Var;
        iArr2[0] = i;
        pz9VarArr[0] = pz9Var;
        int i3 = 0;
        while (i3 < length) {
            pz9 pz9Var2 = new pz9(z17Var, null, null);
            this.E[i3] = pz9Var2;
            int i4 = i3 + 1;
            pz9VarArr[i4] = pz9Var2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.F = new aj2(iArr2, pz9VarArr, (byte) 8);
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
                oh0 oh0Var = (oh0) this.w.get(i);
                mr4 mr4Var = oh0Var.d;
                if (!mr4Var.equals(this.H)) {
                    this.h.i(this.a, mr4Var, oh0Var.e, oh0Var.f, oh0Var.h);
                }
                this.H = mr4Var;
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
        } while (((oh0) arrayList.get(i2)).d(0) <= i);
        return i2 - 1;
    }

    public final void C(c83 c83Var) {
        pz9[] pz9VarArr;
        this.I = c83Var;
        pz9 pz9Var = this.y;
        pz9Var.l();
        mt3 mt3Var = pz9Var.h;
        if (mt3Var != null) {
            mt3Var.c(pz9Var.e);
            pz9Var.h = null;
            pz9Var.g = null;
        }
        for (pz9 pz9Var2 : this.E) {
            pz9Var2.l();
            mt3 mt3Var2 = pz9Var2.h;
            if (mt3Var2 != null) {
                mt3Var2.c(pz9Var2.e);
                pz9Var2.h = null;
                pz9Var2.g = null;
            }
        }
        this.r.h0(this);
    }

    @Override
    public final void S0(ze6 ze6Var, long j, long j2, int i) {
        gj2 gj2Var = (gj2) ze6Var;
        te6 te6Var = new te6(gj2Var.a, gj2Var.b, j);
        if (i != 0) {
            h9b h9bVar = gj2Var.r;
            te6Var.d = h9bVar.c;
            te6Var.e = h9bVar.d;
            te6Var.f = j2;
            te6Var.g = h9bVar.b;
        }
        this.h.v(new ue6(te6Var), gj2Var.c, this.a, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n, i);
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
        pz9[] pz9VarArr;
        pz9 pz9Var = this.y;
        pz9Var.G(true);
        mt3 mt3Var = pz9Var.h;
        if (mt3Var != null) {
            mt3Var.c(pz9Var.e);
            pz9Var.h = null;
            pz9Var.g = null;
        }
        for (pz9 pz9Var2 : this.E) {
            pz9Var2.G(true);
            mt3 mt3Var2 = pz9Var2.h;
            if (mt3Var2 != null) {
                mt3Var2.c(pz9Var2.e);
                pz9Var2.h = null;
                pz9Var2.g = null;
            }
        }
        for (mc3 mc3Var : this.e.h) {
            n41 n41Var = mc3Var.a;
            if (n41Var != null) {
                n41Var.a.release();
            }
        }
        c83 c83Var = this.I;
        if (c83Var != null) {
            synchronized (c83Var) {
                sm8 sm8Var = (sm8) c83Var.E.remove(this);
                if (sm8Var != null) {
                    pz9 pz9Var3 = sm8Var.a;
                    pz9Var3.G(true);
                    mt3 mt3Var3 = pz9Var3.h;
                    if (mt3Var3 != null) {
                        mt3Var3.c(null);
                        pz9Var3.h = null;
                        pz9Var3.g = null;
                    }
                }
            }
        }
    }

    @Override
    public final defpackage.xe6 d2(defpackage.ze6 r28, long r29, long r31, java.io.IOException r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lj2.d2(ze6, long, long, java.io.IOException, int):xe6");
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
    public final boolean f() {
        return this.r.Z();
    }

    @Override
    public final void f0(ze6 ze6Var, long j, long j2) {
        gj2 gj2Var = (gj2) ze6Var;
        this.G = null;
        oc3 oc3Var = this.e;
        mc3[] mc3VarArr = oc3Var.h;
        if (gj2Var instanceof tt5) {
            int e = oc3Var.i.e(((tt5) gj2Var).d);
            mc3 mc3Var = mc3VarArr[e];
            if (mc3Var.d == null) {
                n41 n41Var = mc3Var.a;
                n41Var.getClass();
                hj2 a = n41Var.a();
                if (a != null) {
                    li9 li9Var = mc3Var.b;
                    mc3VarArr[e] = new mc3(mc3Var.e, li9Var, mc3Var.c, mc3Var.a, mc3Var.f, new oi2(a, li9Var.c, (byte) 1));
                }
            }
        }
        sm8 sm8Var = oc3Var.g;
        if (sm8Var != null) {
            long j3 = sm8Var.d;
            if (j3 == -9223372036854775807L || gj2Var.n > j3) {
                sm8Var.d = gj2Var.n;
            }
            sm8Var.e.h = true;
        }
        te6 te6Var = new te6(gj2Var.a, gj2Var.b, j);
        h9b h9bVar = gj2Var.r;
        te6Var.d = h9bVar.c;
        te6Var.e = h9bVar.d;
        te6Var.f = j2;
        te6Var.g = h9bVar.b;
        ue6 ue6Var = new ue6(te6Var);
        this.n.getClass();
        this.h.r(ue6Var, gj2Var.c, this.a, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n);
        this.f.g(this);
    }

    @Override
    public final void g() {
        z17 z17Var = this.r;
        z17Var.g();
        this.y.C();
        if (!z17Var.Z()) {
            oc3 oc3Var = this.e;
            ii0 ii0Var = oc3Var.l;
            if (ii0Var == null) {
                oc3Var.a.g();
                return;
            }
            throw ii0Var;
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
        pz9 pz9Var = this.y;
        int x = pz9Var.x(j, z2);
        oh0 oh0Var = this.M;
        if (oh0Var != null) {
            x = Math.min(x, oh0Var.d(0) - pz9Var.v());
        }
        pz9Var.L(x);
        A();
        return x;
    }

    @Override
    public final int p(nm4 nm4Var, rb3 rb3Var, int i) {
        boolean z;
        if (!this.P && z()) {
            z = true;
        } else {
            z = false;
        }
        if (!y() && !z && !this.Q) {
            oh0 oh0Var = this.M;
            pz9 pz9Var = this.y;
            if (oh0Var == null || oh0Var.d(0) > pz9Var.v()) {
                A();
                return pz9Var.F(nm4Var, rb3Var, i, this.S);
            }
            return -3;
        }
        return -3;
    }

    @Override
    public final boolean r(defpackage.if6 r60) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lj2.r(if6):boolean");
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
        oh0 w = w();
        if (!w.c()) {
            ArrayList arrayList = this.w;
            if (arrayList.size() > 1) {
                w = (oh0) a10.g(2, arrayList);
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
    public final void t(long j) {
        int size;
        boolean z;
        z17 z17Var = this.r;
        if (!z17Var.V() && !y()) {
            boolean Z = z17Var.Z();
            List list = this.x;
            oc3 oc3Var = this.e;
            boolean z2 = false;
            ArrayList arrayList = this.w;
            if (Z) {
                gj2 gj2Var = this.G;
                gj2Var.getClass();
                boolean z3 = gj2Var instanceof oh0;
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
                    z17Var.w();
                    if (z3) {
                        this.M = (oh0) gj2Var;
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
                while (min > 0 && ((oh0) arrayList.get(min - 1)).h >= this.R) {
                    min--;
                    z = true;
                }
            } else {
                z = false;
            }
            if (min < arrayList.size()) {
                q4f.p(!z17Var.Z());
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
                    oh0 u = u(min);
                    if (arrayList.isEmpty()) {
                        this.J = this.K;
                    }
                    this.S = false;
                    this.h.B(u.h, this.a, j3);
                }
            }
            if (z) {
                this.J = -9223372036854775807L;
                this.S = true;
            }
        }
    }

    public final oh0 u(int i) {
        ArrayList arrayList = this.w;
        oh0 oh0Var = (oh0) arrayList.get(i);
        wjc.Y(i, arrayList.size(), arrayList);
        this.L = Math.max(this.L, arrayList.size());
        int i2 = 0;
        this.y.o(oh0Var.d(0));
        while (true) {
            pz9[] pz9VarArr = this.E;
            if (i2 < pz9VarArr.length) {
                pz9 pz9Var = pz9VarArr[i2];
                i2++;
                pz9Var.o(oh0Var.d(i2));
            } else {
                return oh0Var;
            }
        }
    }

    @Override
    public final void v(ze6 ze6Var, long j, long j2, boolean z) {
        gj2 gj2Var = (gj2) ze6Var;
        this.G = null;
        this.M = null;
        te6 te6Var = new te6(gj2Var.a, gj2Var.b, j);
        h9b h9bVar = gj2Var.r;
        te6Var.d = h9bVar.c;
        te6Var.e = h9bVar.d;
        te6Var.f = j2;
        te6Var.g = h9bVar.b;
        ue6 ue6Var = new ue6(te6Var);
        this.n.getClass();
        this.h.p(ue6Var, gj2Var.c, this.a, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n);
        if (!z) {
            if (y()) {
                this.y.G(false);
                for (pz9 pz9Var : this.E) {
                    pz9Var.G(false);
                }
            } else if (gj2Var instanceof oh0) {
                ArrayList arrayList = this.w;
                u(arrayList.size() - 1);
                if (arrayList.isEmpty()) {
                    this.J = this.K;
                }
            }
            this.f.g(this);
        }
    }

    public final oh0 w() {
        return (oh0) a10.g(1, this.w);
    }

    public final boolean x(int i) {
        int v;
        oh0 oh0Var = (oh0) this.w.get(i);
        if (this.y.v() <= oh0Var.d(0)) {
            int i2 = 0;
            do {
                pz9[] pz9VarArr = this.E;
                if (i2 >= pz9VarArr.length) {
                    return false;
                }
                v = pz9VarArr[i2].v();
                i2++;
            } while (v <= oh0Var.d(i2));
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
