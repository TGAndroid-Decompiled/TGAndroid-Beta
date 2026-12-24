package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
public final class gk2 implements t3a, hja, sh6, wh6 {
    public final r3a[] E;
    public final vj2 F;
    public bk2 G;
    public is4 H;
    public t83 I;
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
    public final is4[] c;
    public final boolean[] d;
    public final fd3 e;
    public final t83 f;
    public final kq h;
    public final klf n;
    public final b57 r;
    public final t41 s;
    public final ArrayList w;
    public final List x;
    public final r3a y;

    public gk2(int i, int[] iArr, is4[] is4VarArr, fd3 fd3Var, t83 t83Var, ue3 ue3Var, long j, qu3 qu3Var, nu3 nu3Var, klf klfVar, kq kqVar, boolean z, long j2, ok9 ok9Var) {
        b57 b57Var;
        this.a = i;
        this.b = iArr;
        this.c = is4VarArr;
        this.e = fd3Var;
        this.f = t83Var;
        this.h = kqVar;
        this.n = klfVar;
        if (ok9Var != null) {
            b57Var = new b57(ok9Var, (byte) 5);
        } else {
            b57Var = new b57("ChunkSampleStream");
        }
        this.r = b57Var;
        this.s = new t41((byte) 2);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.E = new r3a[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        r3a[] r3aVarArr = new r3a[i2];
        qu3Var.getClass();
        r3a r3aVar = new r3a(ue3Var, qu3Var, nu3Var);
        this.y = r3aVar;
        iArr2[0] = i;
        r3aVarArr[0] = r3aVar;
        int i3 = 0;
        while (i3 < length) {
            r3a r3aVar2 = new r3a(ue3Var, null, null);
            this.E[i3] = r3aVar2;
            int i4 = i3 + 1;
            r3aVarArr[i4] = r3aVar2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.F = new vj2(iArr2, r3aVarArr, (byte) 8);
        this.J = j;
        this.K = j;
        this.R = Long.MIN_VALUE;
        this.N = z;
        if (z && j2 != -9223372036854775807L) {
            this.N = false;
            this.O = j2 < j;
        }
    }

    public final boolean A() {
        if (this.J != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    public final boolean B() {
        if ((this.N || this.O) && !this.S && !this.r.W()) {
            return true;
        }
        return false;
    }

    public final void C() {
        int D = D(this.y.v(), this.L - 1);
        while (true) {
            int i = this.L;
            if (i <= D) {
                this.L = i + 1;
                zh0 zh0Var = (zh0) this.w.get(i);
                is4 is4Var = zh0Var.d;
                if (!is4Var.equals(this.H)) {
                    this.h.i(this.a, is4Var, zh0Var.e, zh0Var.f, zh0Var.h);
                }
                this.H = is4Var;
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
        } while (((zh0) arrayList.get(i2)).e(0) <= i);
        return i2 - 1;
    }

    public final void E(t83 t83Var) {
        r3a[] r3aVarArr;
        this.I = t83Var;
        r3a r3aVar = this.y;
        r3aVar.l();
        ku3 ku3Var = r3aVar.h;
        if (ku3Var != null) {
            ku3Var.c(r3aVar.e);
            r3aVar.h = null;
            r3aVar.g = null;
        }
        for (r3a r3aVar2 : this.E) {
            r3aVar2.l();
            ku3 ku3Var2 = r3aVar2.h;
            if (ku3Var2 != null) {
                ku3Var2.c(r3aVar2.e);
                r3aVar2.h = null;
                r3aVar2.g = null;
            }
        }
        this.r.g0(this);
    }

    @Override
    public final defpackage.th6 K(defpackage.vh6 r28, long r29, long r31, java.io.IOException r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gk2.K(vh6, long, long, java.io.IOException, int):th6");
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
        r3a[] r3aVarArr;
        r3a r3aVar = this.y;
        r3aVar.G(true);
        ku3 ku3Var = r3aVar.h;
        if (ku3Var != null) {
            ku3Var.c(r3aVar.e);
            r3aVar.h = null;
            r3aVar.g = null;
        }
        for (r3a r3aVar2 : this.E) {
            r3aVar2.G(true);
            ku3 ku3Var2 = r3aVar2.h;
            if (ku3Var2 != null) {
                ku3Var2.c(r3aVar2.e);
                r3aVar2.h = null;
                r3aVar2.g = null;
            }
        }
        for (dd3 dd3Var : this.e.h) {
            u41 u41Var = dd3Var.a;
            if (u41Var != null) {
                u41Var.a.release();
            }
        }
        t83 t83Var = this.I;
        if (t83Var != null) {
            synchronized (t83Var) {
                sq8 sq8Var = (sq8) t83Var.E.remove(this);
                if (sq8Var != null) {
                    r3a r3aVar3 = sq8Var.a;
                    r3aVar3.G(true);
                    ku3 ku3Var3 = r3aVar3.h;
                    if (ku3Var3 != null) {
                        ku3Var3.c(null);
                        r3aVar3.h = null;
                        r3aVar3.g = null;
                    }
                }
            }
        }
    }

    @Override
    public final void d(vh6 vh6Var, long j, long j2, boolean z) {
        bk2 bk2Var = (bk2) vh6Var;
        this.G = null;
        this.M = null;
        ph6 ph6Var = new ph6(bk2Var.a, bk2Var.b, j);
        udb udbVar = bk2Var.r;
        ph6Var.d = udbVar.c;
        ph6Var.e = udbVar.d;
        ph6Var.f = j2;
        ph6Var.g = udbVar.b;
        qh6 qh6Var = new qh6(ph6Var);
        this.n.getClass();
        this.h.p(qh6Var, bk2Var.c, this.a, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n);
        if (!z) {
            if (A()) {
                this.y.G(false);
                for (r3a r3aVar : this.E) {
                    r3aVar.G(false);
                }
            } else if (bk2Var instanceof zh0) {
                ArrayList arrayList = this.w;
                x(arrayList.size() - 1);
                if (arrayList.isEmpty()) {
                    this.J = this.K;
                }
            }
            this.f.f(this);
        }
    }

    @Override
    public final void f() {
        b57 b57Var = this.r;
        b57Var.f();
        this.y.C();
        if (!b57Var.a0()) {
            fd3 fd3Var = this.e;
            ti0 ti0Var = fd3Var.l;
            if (ti0Var == null) {
                fd3Var.a.f();
                return;
            }
            throw ti0Var;
        }
    }

    @Override
    public final boolean g() {
        return this.r.a0();
    }

    @Override
    public final long h() {
        if (A()) {
            return this.J;
        }
        if (this.S) {
            return Long.MIN_VALUE;
        }
        return y().n;
    }

    @Override
    public final boolean j() {
        if (!A() && this.y.A(this.S)) {
            return true;
        }
        return false;
    }

    @Override
    public final void m(vh6 vh6Var, long j, long j2) {
        bk2 bk2Var = (bk2) vh6Var;
        this.G = null;
        fd3 fd3Var = this.e;
        dd3[] dd3VarArr = fd3Var.h;
        if (bk2Var instanceof nw5) {
            int e = fd3Var.i.e(((nw5) bk2Var).d);
            dd3 dd3Var = dd3VarArr[e];
            if (dd3Var.d == null) {
                u41 u41Var = dd3Var.a;
                u41Var.getClass();
                ck2 a = u41Var.a();
                if (a != null) {
                    tm9 tm9Var = dd3Var.b;
                    dd3VarArr[e] = new dd3(dd3Var.e, tm9Var, dd3Var.c, dd3Var.a, dd3Var.f, new jj2(a, tm9Var.c, (byte) 1));
                }
            }
        }
        sq8 sq8Var = fd3Var.g;
        if (sq8Var != null) {
            long j3 = sq8Var.d;
            if (j3 == -9223372036854775807L || bk2Var.n > j3) {
                sq8Var.d = bk2Var.n;
            }
            sq8Var.e.h = true;
        }
        ph6 ph6Var = new ph6(bk2Var.a, bk2Var.b, j);
        udb udbVar = bk2Var.r;
        ph6Var.d = udbVar.c;
        ph6Var.e = udbVar.d;
        ph6Var.f = j2;
        ph6Var.g = udbVar.b;
        qh6 qh6Var = new qh6(ph6Var);
        this.n.getClass();
        this.h.r(qh6Var, bk2Var.c, this.a, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n);
        this.f.f(this);
    }

    @Override
    public final int o(long j) {
        boolean z;
        if (!this.P && B()) {
            z = true;
        } else {
            z = false;
        }
        if (A() || z || this.Q) {
            return 0;
        }
        boolean z2 = this.S;
        r3a r3aVar = this.y;
        int x = r3aVar.x(j, z2);
        zh0 zh0Var = this.M;
        if (zh0Var != null) {
            x = Math.min(x, zh0Var.e(0) - r3aVar.v());
        }
        r3aVar.L(x);
        C();
        return x;
    }

    @Override
    public final int r(fn4 fn4Var, ic3 ic3Var, int i) {
        boolean z;
        if (!this.P && B()) {
            z = true;
        } else {
            z = false;
        }
        if (!A() && !z && !this.Q) {
            zh0 zh0Var = this.M;
            r3a r3aVar = this.y;
            if (zh0Var == null || zh0Var.e(0) > r3aVar.v()) {
                C();
                return r3aVar.F(fn4Var, ic3Var, i, this.S);
            }
            return -3;
        }
        return -3;
    }

    @Override
    public final boolean t(defpackage.ei6 r60) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gk2.t(ei6):boolean");
    }

    @Override
    public final void u(vh6 vh6Var, long j, long j2, int i) {
        bk2 bk2Var = (bk2) vh6Var;
        ph6 ph6Var = new ph6(bk2Var.a, bk2Var.b, j);
        if (i != 0) {
            udb udbVar = bk2Var.r;
            ph6Var.d = udbVar.c;
            ph6Var.e = udbVar.d;
            ph6Var.f = j2;
            ph6Var.g = udbVar.b;
        }
        this.h.v(new qh6(ph6Var), bk2Var.c, this.a, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n, i);
    }

    @Override
    public final long v() {
        if (this.S) {
            return Long.MIN_VALUE;
        }
        if (A()) {
            return this.J;
        }
        long j = this.K;
        zh0 y = y();
        if (!y.d()) {
            ArrayList arrayList = this.w;
            if (arrayList.size() > 1) {
                y = (zh0) o40.h(2, arrayList);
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
        b57 b57Var = this.r;
        if (!b57Var.W() && !A()) {
            boolean a0 = b57Var.a0();
            List list = this.x;
            fd3 fd3Var = this.e;
            boolean z2 = false;
            ArrayList arrayList = this.w;
            if (a0) {
                bk2 bk2Var = this.G;
                bk2Var.getClass();
                boolean z3 = bk2Var instanceof zh0;
                if (!z3 || !z(arrayList.size() - 1)) {
                    long j2 = this.R;
                    if (j2 == Long.MIN_VALUE || bk2Var.h < j2) {
                        if (fd3Var.l == null) {
                            z2 = fd3Var.i.g(j, bk2Var, list);
                        }
                        if (!z2) {
                            return;
                        }
                    }
                    b57Var.n();
                    if (z3) {
                        this.M = (zh0) bk2Var;
                        return;
                    }
                    return;
                }
                return;
            }
            int size2 = arrayList.size();
            if (fd3Var.l == null && fd3Var.i.length() >= 2) {
                size = fd3Var.i.k(j, list);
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
                uaf.p(!b57Var.a0());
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
                    zh0 x = x(min);
                    if (arrayList.isEmpty()) {
                        this.J = this.K;
                    }
                    this.S = false;
                    this.h.B(x.h, this.a, j3);
                }
            }
            if (z) {
                this.J = -9223372036854775807L;
                this.S = true;
            }
        }
    }

    public final zh0 x(int i) {
        ArrayList arrayList = this.w;
        zh0 zh0Var = (zh0) arrayList.get(i);
        spc.Y(i, arrayList.size(), arrayList);
        this.L = Math.max(this.L, arrayList.size());
        int i2 = 0;
        this.y.o(zh0Var.e(0));
        while (true) {
            r3a[] r3aVarArr = this.E;
            if (i2 < r3aVarArr.length) {
                r3a r3aVar = r3aVarArr[i2];
                i2++;
                r3aVar.o(zh0Var.e(i2));
            } else {
                return zh0Var;
            }
        }
    }

    public final zh0 y() {
        return (zh0) o40.h(1, this.w);
    }

    public final boolean z(int i) {
        int v;
        zh0 zh0Var = (zh0) this.w.get(i);
        if (this.y.v() <= zh0Var.e(0)) {
            int i2 = 0;
            do {
                r3a[] r3aVarArr = this.E;
                if (i2 >= r3aVarArr.length) {
                    return false;
                }
                v = r3aVarArr[i2].v();
                i2++;
            } while (v <= zh0Var.e(i2));
            return true;
        }
        return true;
    }
}
