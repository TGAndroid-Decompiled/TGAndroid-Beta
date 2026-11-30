package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
public final class fi2 implements rw9, bca, tc6, xc6 {
    public final pw9[] E;
    public final uh2 F;
    public ai2 G;
    public np4 H;
    public p63 I;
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
    public final np4[] c;
    public final boolean[] d;
    public final bb3 e;
    public final p63 f;
    public final kp h;
    public final obf n;
    public final wz6 r;
    public final o31 s;
    public final ArrayList w;
    public final List x;
    public final pw9 y;

    public fi2(int i, int[] iArr, np4[] np4VarArr, bb3 bb3Var, p63 p63Var, wz6 wz6Var, long j, cs3 cs3Var, zr3 zr3Var, obf obfVar, kp kpVar, boolean z, long j2, gd9 gd9Var) {
        wz6 wz6Var2;
        this.a = i;
        this.b = iArr;
        this.c = np4VarArr;
        this.e = bb3Var;
        this.f = p63Var;
        this.h = kpVar;
        this.n = obfVar;
        if (gd9Var != null) {
            wz6Var2 = new wz6(gd9Var, (byte) 5);
        } else {
            wz6Var2 = new wz6("ChunkSampleStream");
        }
        this.r = wz6Var2;
        this.s = new o31((byte) 2);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.E = new pw9[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        pw9[] pw9VarArr = new pw9[i2];
        cs3Var.getClass();
        pw9 pw9Var = new pw9(wz6Var, cs3Var, zr3Var);
        this.y = pw9Var;
        iArr2[0] = i;
        pw9VarArr[0] = pw9Var;
        int i3 = 0;
        while (i3 < length) {
            pw9 pw9Var2 = new pw9(wz6Var, null, null);
            this.E[i3] = pw9Var2;
            int i4 = i3 + 1;
            pw9VarArr[i4] = pw9Var2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.F = new uh2(iArr2, pw9VarArr, (byte) 8);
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
                np4 np4Var = pg0Var.d;
                if (!np4Var.equals(this.H)) {
                    this.h.i(this.a, np4Var, pg0Var.e, pg0Var.f, pg0Var.h);
                }
                this.H = np4Var;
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

    public final void C(p63 p63Var) {
        pw9[] pw9VarArr;
        this.I = p63Var;
        pw9 pw9Var = this.y;
        pw9Var.l();
        wr3 wr3Var = pw9Var.h;
        if (wr3Var != null) {
            wr3Var.c(pw9Var.e);
            pw9Var.h = null;
            pw9Var.g = null;
        }
        for (pw9 pw9Var2 : this.E) {
            pw9Var2.l();
            wr3 wr3Var2 = pw9Var2.h;
            if (wr3Var2 != null) {
                wr3Var2.c(pw9Var2.e);
                pw9Var2.h = null;
                pw9Var2.g = null;
            }
        }
        this.r.c0(this);
    }

    @Override
    public final void R0(wc6 wc6Var, long j, long j2, int i) {
        ai2 ai2Var = (ai2) wc6Var;
        qc6 qc6Var = new qc6(ai2Var.a, ai2Var.b, j);
        if (i != 0) {
            v5b v5bVar = ai2Var.r;
            qc6Var.d = v5bVar.c;
            qc6Var.e = v5bVar.d;
            qc6Var.f = j2;
            qc6Var.g = v5bVar.b;
        }
        this.h.v(new rc6(qc6Var), ai2Var.c, this.a, ai2Var.d, ai2Var.e, ai2Var.f, ai2Var.h, ai2Var.n, i);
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
        pw9[] pw9VarArr;
        pw9 pw9Var = this.y;
        pw9Var.G(true);
        wr3 wr3Var = pw9Var.h;
        if (wr3Var != null) {
            wr3Var.c(pw9Var.e);
            pw9Var.h = null;
            pw9Var.g = null;
        }
        for (pw9 pw9Var2 : this.E) {
            pw9Var2.G(true);
            wr3 wr3Var2 = pw9Var2.h;
            if (wr3Var2 != null) {
                wr3Var2.c(pw9Var2.e);
                pw9Var2.h = null;
                pw9Var2.g = null;
            }
        }
        for (za3 za3Var : this.e.h) {
            p31 p31Var = za3Var.a;
            if (p31Var != null) {
                p31Var.a.release();
            }
        }
        p63 p63Var = this.I;
        if (p63Var != null) {
            synchronized (p63Var) {
                pj8 pj8Var = (pj8) p63Var.E.remove(this);
                if (pj8Var != null) {
                    pw9 pw9Var3 = pj8Var.a;
                    pw9Var3.G(true);
                    wr3 wr3Var3 = pw9Var3.h;
                    if (wr3Var3 != null) {
                        wr3Var3.c(null);
                        pw9Var3.h = null;
                        pw9Var3.g = null;
                    }
                }
            }
        }
    }

    @Override
    public final defpackage.uc6 c2(defpackage.wc6 r28, long r29, long r31, java.io.IOException r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fi2.c2(wc6, long, long, java.io.IOException, int):uc6");
    }

    @Override
    public final boolean e() {
        return this.r.X();
    }

    @Override
    public final long f() {
        if (y()) {
            return this.J;
        }
        if (this.S) {
            return Long.MIN_VALUE;
        }
        return v().n;
    }

    @Override
    public final void f0(wc6 wc6Var, long j, long j2) {
        ai2 ai2Var = (ai2) wc6Var;
        this.G = null;
        bb3 bb3Var = this.e;
        za3[] za3VarArr = bb3Var.h;
        if (ai2Var instanceof ur5) {
            int e = bb3Var.i.e(((ur5) ai2Var).d);
            za3 za3Var = za3VarArr[e];
            if (za3Var.d == null) {
                p31 p31Var = za3Var.a;
                p31Var.getClass();
                bi2 a = p31Var.a();
                if (a != null) {
                    lf9 lf9Var = za3Var.b;
                    za3VarArr[e] = new za3(za3Var.e, lf9Var, za3Var.c, za3Var.a, za3Var.f, new ih2(a, lf9Var.c, (byte) 1));
                }
            }
        }
        pj8 pj8Var = bb3Var.g;
        if (pj8Var != null) {
            long j3 = pj8Var.d;
            if (j3 == -9223372036854775807L || ai2Var.n > j3) {
                pj8Var.d = ai2Var.n;
            }
            pj8Var.e.h = true;
        }
        qc6 qc6Var = new qc6(ai2Var.a, ai2Var.b, j);
        v5b v5bVar = ai2Var.r;
        qc6Var.d = v5bVar.c;
        qc6Var.e = v5bVar.d;
        qc6Var.f = j2;
        qc6Var.g = v5bVar.b;
        rc6 rc6Var = new rc6(qc6Var);
        this.n.getClass();
        this.h.q(rc6Var, ai2Var.c, this.a, ai2Var.d, ai2Var.e, ai2Var.f, ai2Var.h, ai2Var.n);
        this.f.h(this);
    }

    @Override
    public final void g() {
        wz6 wz6Var = this.r;
        wz6Var.g();
        this.y.C();
        if (!wz6Var.X()) {
            bb3 bb3Var = this.e;
            kh0 kh0Var = bb3Var.l;
            if (kh0Var == null) {
                bb3Var.a.g();
                return;
            }
            throw kh0Var;
        }
    }

    @Override
    public final int h(ao4 ao4Var, ea3 ea3Var, int i) {
        boolean z;
        if (!this.P && z()) {
            z = true;
        } else {
            z = false;
        }
        if (!y() && !z && !this.Q) {
            pg0 pg0Var = this.M;
            pw9 pw9Var = this.y;
            if (pg0Var == null || pg0Var.e(0) > pw9Var.v()) {
                A();
                return pw9Var.F(ao4Var, ea3Var, i, this.S);
            }
            return -3;
        }
        return -3;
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
        pw9 pw9Var = this.y;
        int x = pw9Var.x(j, z2);
        pg0 pg0Var = this.M;
        if (pg0Var != null) {
            x = Math.min(x, pg0Var.e(0) - pw9Var.v());
        }
        pw9Var.L(x);
        A();
        return x;
    }

    @Override
    public final boolean r(defpackage.fd6 r60) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fi2.r(fd6):boolean");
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
        pg0 v = v();
        if (!v.d()) {
            ArrayList arrayList = this.w;
            if (arrayList.size() > 1) {
                v = (pg0) b00.g(2, arrayList);
            } else {
                v = null;
            }
        }
        if (v != null) {
            j = Math.max(j, v.n);
        }
        return Math.max(j, this.y.s());
    }

    @Override
    public final void t(long j) {
        int size;
        boolean z;
        wz6 wz6Var = this.r;
        if (!wz6Var.T() && !y()) {
            boolean X = wz6Var.X();
            List list = this.x;
            bb3 bb3Var = this.e;
            boolean z2 = false;
            ArrayList arrayList = this.w;
            if (X) {
                ai2 ai2Var = this.G;
                ai2Var.getClass();
                boolean z3 = ai2Var instanceof pg0;
                if (!z3 || !x(arrayList.size() - 1)) {
                    long j2 = this.R;
                    if (j2 == Long.MIN_VALUE || ai2Var.h < j2) {
                        if (bb3Var.l == null) {
                            z2 = bb3Var.i.g(j, ai2Var, list);
                        }
                        if (!z2) {
                            return;
                        }
                    }
                    wz6Var.v();
                    if (z3) {
                        this.M = (pg0) ai2Var;
                        return;
                    }
                    return;
                }
                return;
            }
            int size2 = arrayList.size();
            if (bb3Var.l == null && bb3Var.i.length() >= 2) {
                size = bb3Var.i.k(j, list);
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
                u0f.p(!wz6Var.X());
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
                    pg0 u = u(min);
                    if (arrayList.isEmpty()) {
                        this.J = this.K;
                    }
                    this.S = false;
                    this.h.C(u.h, this.a, j3);
                }
            }
            if (z) {
                this.J = -9223372036854775807L;
                this.S = true;
            }
        }
    }

    public final pg0 u(int i) {
        ArrayList arrayList = this.w;
        pg0 pg0Var = (pg0) arrayList.get(i);
        egc.Y(i, arrayList.size(), arrayList);
        this.L = Math.max(this.L, arrayList.size());
        int i2 = 0;
        this.y.o(pg0Var.e(0));
        while (true) {
            pw9[] pw9VarArr = this.E;
            if (i2 < pw9VarArr.length) {
                pw9 pw9Var = pw9VarArr[i2];
                i2++;
                pw9Var.o(pg0Var.e(i2));
            } else {
                return pg0Var;
            }
        }
    }

    public final pg0 v() {
        return (pg0) b00.g(1, this.w);
    }

    @Override
    public final void w(wc6 wc6Var, long j, long j2, boolean z) {
        ai2 ai2Var = (ai2) wc6Var;
        this.G = null;
        this.M = null;
        qc6 qc6Var = new qc6(ai2Var.a, ai2Var.b, j);
        v5b v5bVar = ai2Var.r;
        qc6Var.d = v5bVar.c;
        qc6Var.e = v5bVar.d;
        qc6Var.f = j2;
        qc6Var.g = v5bVar.b;
        rc6 rc6Var = new rc6(qc6Var);
        this.n.getClass();
        this.h.o(rc6Var, ai2Var.c, this.a, ai2Var.d, ai2Var.e, ai2Var.f, ai2Var.h, ai2Var.n);
        if (!z) {
            if (y()) {
                this.y.G(false);
                for (pw9 pw9Var : this.E) {
                    pw9Var.G(false);
                }
            } else if (ai2Var instanceof pg0) {
                ArrayList arrayList = this.w;
                u(arrayList.size() - 1);
                if (arrayList.isEmpty()) {
                    this.J = this.K;
                }
            }
            this.f.h(this);
        }
    }

    public final boolean x(int i) {
        int v;
        pg0 pg0Var = (pg0) this.w.get(i);
        if (this.y.v() <= pg0Var.e(0)) {
            int i2 = 0;
            do {
                pw9[] pw9VarArr = this.E;
                if (i2 >= pw9VarArr.length) {
                    return false;
                }
                v = pw9VarArr[i2].v();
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
        if ((this.N || this.O) && !this.S && !this.r.T()) {
            return true;
        }
        return false;
    }
}
