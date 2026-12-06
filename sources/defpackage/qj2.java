package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
public final class qj2 implements c0a, nfa, bf6, ff6 {
    public final a0a[] E;
    public final fj2 F;
    public lj2 G;
    public or4 H;
    public h83 I;
    public long J;
    public long K;
    public int L;
    public sh0 M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public long R;
    public boolean S;
    public final int a;
    public final int[] b;
    public final or4[] c;
    public final boolean[] d;
    public final tc3 e;
    public final h83 f;
    public final cq h;
    public final lff n;
    public final f27 r;
    public final r41 s;
    public final ArrayList w;
    public final List x;
    public final a0a y;

    public qj2(int i, int[] iArr, or4[] or4VarArr, tc3 tc3Var, h83 h83Var, f27 f27Var, long j, wt3 wt3Var, tt3 tt3Var, lff lffVar, cq cqVar, boolean z, long j2, qg9 qg9Var) {
        f27 f27Var2;
        this.a = i;
        this.b = iArr;
        this.c = or4VarArr;
        this.e = tc3Var;
        this.f = h83Var;
        this.h = cqVar;
        this.n = lffVar;
        if (qg9Var != null) {
            f27Var2 = new f27(qg9Var, (byte) 5);
        } else {
            f27Var2 = new f27("ChunkSampleStream");
        }
        this.r = f27Var2;
        this.s = new r41((byte) 2);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.E = new a0a[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        a0a[] a0aVarArr = new a0a[i2];
        wt3Var.getClass();
        a0a a0aVar = new a0a(f27Var, wt3Var, tt3Var);
        this.y = a0aVar;
        iArr2[0] = i;
        a0aVarArr[0] = a0aVar;
        int i3 = 0;
        while (i3 < length) {
            a0a a0aVar2 = new a0a(f27Var, null, null);
            this.E[i3] = a0aVar2;
            int i4 = i3 + 1;
            a0aVarArr[i4] = a0aVar2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.F = new fj2(iArr2, a0aVarArr, (byte) 8);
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
                sh0 sh0Var = (sh0) this.w.get(i);
                or4 or4Var = sh0Var.d;
                if (!or4Var.equals(this.H)) {
                    this.h.i(this.a, or4Var, sh0Var.e, sh0Var.f, sh0Var.h);
                }
                this.H = or4Var;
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
        } while (((sh0) arrayList.get(i2)).e(0) <= i);
        return i2 - 1;
    }

    public final void C(h83 h83Var) {
        a0a[] a0aVarArr;
        this.I = h83Var;
        a0a a0aVar = this.y;
        a0aVar.l();
        qt3 qt3Var = a0aVar.h;
        if (qt3Var != null) {
            qt3Var.c(a0aVar.e);
            a0aVar.h = null;
            a0aVar.g = null;
        }
        for (a0a a0aVar2 : this.E) {
            a0aVar2.l();
            qt3 qt3Var2 = a0aVar2.h;
            if (qt3Var2 != null) {
                qt3Var2.c(a0aVar2.e);
                a0aVar2.h = null;
                a0aVar2.g = null;
            }
        }
        this.r.f0(this);
    }

    @Override
    public final void K0(ef6 ef6Var, long j, long j2, int i) {
        lj2 lj2Var = (lj2) ef6Var;
        ye6 ye6Var = new ye6(lj2Var.a, lj2Var.b, j);
        if (i != 0) {
            q9b q9bVar = lj2Var.r;
            ye6Var.d = q9bVar.c;
            ye6Var.e = q9bVar.d;
            ye6Var.f = j2;
            ye6Var.g = q9bVar.b;
        }
        this.h.v(new ze6(ye6Var), lj2Var.c, this.a, lj2Var.d, lj2Var.e, lj2Var.f, lj2Var.h, lj2Var.n, i);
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
        a0a[] a0aVarArr;
        a0a a0aVar = this.y;
        a0aVar.G(true);
        qt3 qt3Var = a0aVar.h;
        if (qt3Var != null) {
            qt3Var.c(a0aVar.e);
            a0aVar.h = null;
            a0aVar.g = null;
        }
        for (a0a a0aVar2 : this.E) {
            a0aVar2.G(true);
            qt3 qt3Var2 = a0aVar2.h;
            if (qt3Var2 != null) {
                qt3Var2.c(a0aVar2.e);
                a0aVar2.h = null;
                a0aVar2.g = null;
            }
        }
        for (rc3 rc3Var : this.e.h) {
            s41 s41Var = rc3Var.a;
            if (s41Var != null) {
                s41Var.a.release();
            }
        }
        h83 h83Var = this.I;
        if (h83Var != null) {
            synchronized (h83Var) {
                zm8 zm8Var = (zm8) h83Var.E.remove(this);
                if (zm8Var != null) {
                    a0a a0aVar3 = zm8Var.a;
                    a0aVar3.G(true);
                    qt3 qt3Var3 = a0aVar3.h;
                    if (qt3Var3 != null) {
                        qt3Var3.c(null);
                        a0aVar3.h = null;
                        a0aVar3.g = null;
                    }
                }
            }
        }
    }

    @Override
    public final defpackage.cf6 b2(defpackage.ef6 r28, long r29, long r31, java.io.IOException r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qj2.b2(ef6, long, long, java.io.IOException, int):cf6");
    }

    @Override
    public final boolean e() {
        return this.r.Z();
    }

    @Override
    public final void e0(ef6 ef6Var, long j, long j2) {
        lj2 lj2Var = (lj2) ef6Var;
        this.G = null;
        tc3 tc3Var = this.e;
        rc3[] rc3VarArr = tc3Var.h;
        if (lj2Var instanceof au5) {
            int e = tc3Var.i.e(((au5) lj2Var).d);
            rc3 rc3Var = rc3VarArr[e];
            if (rc3Var.d == null) {
                s41 s41Var = rc3Var.a;
                s41Var.getClass();
                mj2 a = s41Var.a();
                if (a != null) {
                    wi9 wi9Var = rc3Var.b;
                    rc3VarArr[e] = new rc3(rc3Var.e, wi9Var, rc3Var.c, rc3Var.a, rc3Var.f, new ti2(a, wi9Var.c, (byte) 1));
                }
            }
        }
        zm8 zm8Var = tc3Var.g;
        if (zm8Var != null) {
            long j3 = zm8Var.d;
            if (j3 == -9223372036854775807L || lj2Var.n > j3) {
                zm8Var.d = lj2Var.n;
            }
            zm8Var.e.h = true;
        }
        ye6 ye6Var = new ye6(lj2Var.a, lj2Var.b, j);
        q9b q9bVar = lj2Var.r;
        ye6Var.d = q9bVar.c;
        ye6Var.e = q9bVar.d;
        ye6Var.f = j2;
        ye6Var.g = q9bVar.b;
        ze6 ze6Var = new ze6(ye6Var);
        this.n.getClass();
        this.h.q(ze6Var, lj2Var.c, this.a, lj2Var.d, lj2Var.e, lj2Var.f, lj2Var.h, lj2Var.n);
        this.f.q(this);
    }

    @Override
    public final void f() {
        f27 f27Var = this.r;
        f27Var.f();
        this.y.C();
        if (!f27Var.Z()) {
            tc3 tc3Var = this.e;
            ni0 ni0Var = tc3Var.l;
            if (ni0Var == null) {
                tc3Var.a.f();
                return;
            }
            throw ni0Var;
        }
    }

    @Override
    public final long g() {
        if (y()) {
            return this.J;
        }
        if (this.S) {
            return Long.MIN_VALUE;
        }
        return v().n;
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
        a0a a0aVar = this.y;
        int x = a0aVar.x(j, z2);
        sh0 sh0Var = this.M;
        if (sh0Var != null) {
            x = Math.min(x, sh0Var.e(0) - a0aVar.v());
        }
        a0aVar.L(x);
        A();
        return x;
    }

    @Override
    public final int q(xp4 xp4Var, wb3 wb3Var, int i) {
        boolean z;
        if (!this.P && z()) {
            z = true;
        } else {
            z = false;
        }
        if (!y() && !z && !this.Q) {
            sh0 sh0Var = this.M;
            a0a a0aVar = this.y;
            if (sh0Var == null || sh0Var.e(0) > a0aVar.v()) {
                A();
                return a0aVar.F(xp4Var, wb3Var, i, this.S);
            }
            return -3;
        }
        return -3;
    }

    @Override
    public final boolean r(defpackage.nf6 r60) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qj2.r(nf6):boolean");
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
        sh0 v = v();
        if (!v.d()) {
            ArrayList arrayList = this.w;
            if (arrayList.size() > 1) {
                v = (sh0) f10.g(2, arrayList);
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
        f27 f27Var = this.r;
        if (!f27Var.V() && !y()) {
            boolean Z = f27Var.Z();
            List list = this.x;
            tc3 tc3Var = this.e;
            boolean z2 = false;
            ArrayList arrayList = this.w;
            if (Z) {
                lj2 lj2Var = this.G;
                lj2Var.getClass();
                boolean z3 = lj2Var instanceof sh0;
                if (!z3 || !x(arrayList.size() - 1)) {
                    long j2 = this.R;
                    if (j2 == Long.MIN_VALUE || lj2Var.h < j2) {
                        if (tc3Var.l == null) {
                            z2 = tc3Var.i.g(j, lj2Var, list);
                        }
                        if (!z2) {
                            return;
                        }
                    }
                    f27Var.t();
                    if (z3) {
                        this.M = (sh0) lj2Var;
                        return;
                    }
                    return;
                }
                return;
            }
            int size2 = arrayList.size();
            if (tc3Var.l == null && tc3Var.i.length() >= 2) {
                size = tc3Var.i.k(j, list);
            } else {
                size = list.size();
            }
            int min = Math.min(size2, size);
            if (this.R != Long.MIN_VALUE) {
                z = false;
                while (min > 0 && ((sh0) arrayList.get(min - 1)).h >= this.R) {
                    min--;
                    z = true;
                }
            } else {
                z = false;
            }
            if (min < arrayList.size()) {
                u4f.p(!f27Var.Z());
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
                    sh0 u = u(min);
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

    public final sh0 u(int i) {
        ArrayList arrayList = this.w;
        sh0 sh0Var = (sh0) arrayList.get(i);
        dkc.Y(i, arrayList.size(), arrayList);
        this.L = Math.max(this.L, arrayList.size());
        int i2 = 0;
        this.y.o(sh0Var.e(0));
        while (true) {
            a0a[] a0aVarArr = this.E;
            if (i2 < a0aVarArr.length) {
                a0a a0aVar = a0aVarArr[i2];
                i2++;
                a0aVar.o(sh0Var.e(i2));
            } else {
                return sh0Var;
            }
        }
    }

    public final sh0 v() {
        return (sh0) f10.g(1, this.w);
    }

    @Override
    public final void w(ef6 ef6Var, long j, long j2, boolean z) {
        lj2 lj2Var = (lj2) ef6Var;
        this.G = null;
        this.M = null;
        ye6 ye6Var = new ye6(lj2Var.a, lj2Var.b, j);
        q9b q9bVar = lj2Var.r;
        ye6Var.d = q9bVar.c;
        ye6Var.e = q9bVar.d;
        ye6Var.f = j2;
        ye6Var.g = q9bVar.b;
        ze6 ze6Var = new ze6(ye6Var);
        this.n.getClass();
        this.h.o(ze6Var, lj2Var.c, this.a, lj2Var.d, lj2Var.e, lj2Var.f, lj2Var.h, lj2Var.n);
        if (!z) {
            if (y()) {
                this.y.G(false);
                for (a0a a0aVar : this.E) {
                    a0aVar.G(false);
                }
            } else if (lj2Var instanceof sh0) {
                ArrayList arrayList = this.w;
                u(arrayList.size() - 1);
                if (arrayList.isEmpty()) {
                    this.J = this.K;
                }
            }
            this.f.q(this);
        }
    }

    public final boolean x(int i) {
        int v;
        sh0 sh0Var = (sh0) this.w.get(i);
        if (this.y.v() <= sh0Var.e(0)) {
            int i2 = 0;
            do {
                a0a[] a0aVarArr = this.E;
                if (i2 >= a0aVarArr.length) {
                    return false;
                }
                v = a0aVarArr[i2].v();
                i2++;
            } while (v <= sh0Var.e(i2));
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
