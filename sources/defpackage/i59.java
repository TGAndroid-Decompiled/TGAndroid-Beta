package defpackage;

import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
public final class i59 implements d07, eb4, eh6, ih6, v1a {
    public static final Map l0;
    public static final is4 m0;
    public final w37 E;
    public final eu2 F;
    public final c59 G;
    public final c59 H;
    public final Handler I;
    public c07 J;
    public cs5 K;
    public e59[] L;
    public w1a[] M;
    public h59[] N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public q9d S;
    public y7a T;
    public long U;
    public boolean V;
    public byte W;
    public final long X = Long.MIN_VALUE;
    public boolean Y;
    public boolean Z;
    public final Uri a;
    public boolean a0;
    public final ca3 b;
    public boolean b0;
    public final pu3 c;
    public int c0;
    public final aif d;
    public final ArrayList d0;
    public final kq e;
    public boolean e0;
    public final mu3 f;
    public long f0;
    public long g0;
    public final k59 h;
    public boolean h0;
    public int i0;
    public boolean j0;
    public boolean k0;
    public final w37 n;
    public final String r;
    public final long s;
    public final is4 w;
    public final long x;
    public final w37 y;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        l0 = DesugarCollections.unmodifiableMap(hashMap);
        hs4 hs4Var = new hs4();
        hs4Var.a = "icy";
        hs4Var.s = um7.n("application/x-icy");
        m0 = new is4(hs4Var);
    }

    public i59(Uri uri, ca3 ca3Var, w37 w37Var, pu3 pu3Var, mu3 mu3Var, aif aifVar, kq kqVar, k59 k59Var, w37 w37Var2, String str, int i, is4 is4Var, long j, ri9 ri9Var) {
        w37 w37Var3;
        this.a = uri;
        this.b = ca3Var;
        this.c = pu3Var;
        this.f = mu3Var;
        this.d = aifVar;
        this.e = kqVar;
        this.h = k59Var;
        this.n = w37Var2;
        this.r = str;
        this.s = i;
        this.w = is4Var;
        if (ri9Var != null) {
            w37Var3 = new w37(ri9Var, (byte) 5);
        } else {
            w37Var3 = new w37("ProgressiveMediaPeriod");
        }
        this.y = w37Var3;
        this.E = w37Var;
        this.x = j;
        this.F = new eu2();
        this.G = new c59(this, (byte) 1);
        this.H = new c59(this, (byte) 2);
        this.I = pmc.q(null);
        this.N = new h59[0];
        this.M = new w1a[0];
        this.L = new e59[0];
        this.d0 = new ArrayList();
        this.g0 = -9223372036854775807L;
        this.W = (byte) 1;
    }

    public final void A(int i) {
        b();
        if (this.h0) {
            if ((!this.Q || ((boolean[]) this.S.b)[i]) && !this.M[i].A(false)) {
                this.g0 = 0L;
                this.h0 = false;
                this.Z = true;
                this.f0 = 0L;
                this.i0 = 0;
                for (w1a w1aVar : this.M) {
                    w1aVar.G(false);
                }
                c07 c07Var = this.J;
                c07Var.getClass();
                c07Var.c(this);
            }
        }
    }

    public final fcc B(h59 h59Var) {
        int length = this.M.length;
        for (int i = 0; i < length; i++) {
            if (h59Var.equals(this.N[i])) {
                return this.M[i];
            }
        }
        if (this.O) {
            lqd.f("ProgressiveMediaPeriod", "Extractor added new track (id=" + h59Var.a + ") after finishing tracks.");
            return new pr3();
        }
        w1a w1aVar = new w1a(this.n, this.c, this.f);
        e59 e59Var = new e59(w1aVar);
        w1aVar.f = this;
        int i2 = length + 1;
        h59[] h59VarArr = (h59[]) Arrays.copyOf(this.N, i2);
        h59VarArr[length] = h59Var;
        String str = pmc.a;
        this.N = h59VarArr;
        w1a[] w1aVarArr = (w1a[]) Arrays.copyOf(this.M, i2);
        w1aVarArr[length] = w1aVar;
        this.M = w1aVarArr;
        e59[] e59VarArr = (e59[]) Arrays.copyOf(this.L, i2);
        e59VarArr[length] = e59Var;
        this.L = e59VarArr;
        return e59Var;
    }

    @Override
    public final void C() {
        this.O = true;
        this.I.post(this.G);
    }

    public final void D(y7a y7aVar) {
        y7a zd0Var;
        boolean z;
        if (this.K == null) {
            zd0Var = y7aVar;
        } else {
            zd0Var = new zd0(-9223372036854775807L);
        }
        this.T = zd0Var;
        this.U = y7aVar.h();
        byte b = 1;
        if (!this.e0 && y7aVar.h() == -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        this.V = z;
        if (z) {
            b = 7;
        }
        this.W = b;
        if (this.P) {
            this.h.v(this.U, y7aVar, z);
        } else {
            x();
        }
    }

    public final void E() {
        f59 f59Var = new f59(this, this.a, this.b, this.E, this, this.F);
        if (this.P) {
            m7f.p(t());
            long j = this.X;
            if (j == Long.MIN_VALUE) {
                j = this.U;
            }
            if (j != -9223372036854775807L && this.g0 > j) {
                this.j0 = true;
                this.g0 = -9223372036854775807L;
                return;
            }
            y7a y7aVar = this.T;
            y7aVar.getClass();
            long j2 = y7aVar.f(this.g0).a.b;
            long j3 = this.g0;
            f59Var.h.a = j2;
            f59Var.s = j3;
            f59Var.r = true;
            f59Var.y = false;
            for (w1a w1aVar : this.M) {
                w1aVar.t = this.g0;
            }
            this.g0 = -9223372036854775807L;
        }
        this.i0 = j();
        this.y.s0(f59Var, this, this.d.v3(this.W));
    }

    public final boolean F() {
        if (!this.Z && !t()) {
            return false;
        }
        return true;
    }

    @Override
    public final void a() {
        this.I.post(this.G);
    }

    public final void b() {
        m7f.p(this.P);
        this.S.getClass();
        this.T.getClass();
    }

    @Override
    public final void c() {
        w1a[] w1aVarArr;
        for (w1a w1aVar : this.M) {
            w1aVar.G(true);
            ju3 ju3Var = w1aVar.h;
            if (ju3Var != null) {
                ju3Var.c(w1aVar.e);
                w1aVar.h = null;
                w1aVar.g = null;
            }
        }
        w37 w37Var = this.E;
        cb4 cb4Var = (cb4) w37Var.c;
        if (cb4Var != null) {
            cb4Var.release();
            w37Var.c = null;
        }
        w37Var.d = null;
    }

    @Override
    public final boolean d() {
        boolean z;
        if (!this.j0 && this.y.Y()) {
            eu2 eu2Var = this.F;
            synchronized (eu2Var) {
                z = eu2Var.b;
            }
            if (z) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final long e(da4[] da4VarArr, boolean[] zArr, y1a[] y1aVarArr, boolean[] zArr2, long j) {
        boolean z;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        boolean[] zArr3;
        ccc cccVar;
        da4 da4Var;
        boolean z4;
        boolean z5;
        boolean z6;
        da4[] da4VarArr2 = da4VarArr;
        long j2 = j;
        b();
        q9d q9dVar = this.S;
        ccc cccVar2 = (ccc) q9dVar.a;
        boolean[] zArr4 = (boolean[]) q9dVar.c;
        int i = this.c0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            z = true;
            if (i3 < da4VarArr2.length) {
                da4 da4Var2 = da4VarArr2[i3];
                if (da4Var2 != null && Objects.equals(cccVar2.a(cccVar2.b(da4Var2.c())).d[0].t, "application/x-itut-t35")) {
                    z2 = true;
                    break;
                }
                i3++;
            } else {
                z2 = false;
                break;
            }
        }
        int i4 = 0;
        while (true) {
            int length = da4VarArr2.length;
            arrayList = this.d0;
            if (i4 >= length) {
                break;
            }
            y1a y1aVar = y1aVarArr[i4];
            if (y1aVar != null && (da4VarArr2[i4] == null || !zArr[i4] || (z2 && (y1aVar instanceof p97)))) {
                if (y1aVar instanceof p97) {
                    p97 p97Var = (p97) y1aVar;
                    arrayList.remove(p97Var);
                    int i5 = p97Var.a.a;
                    m7f.p(zArr4[i5]);
                    this.c0--;
                    zArr4[i5] = false;
                    int i6 = p97Var.b.a;
                    m7f.p(zArr4[i6]);
                    this.c0--;
                    zArr4[i6] = false;
                } else {
                    int i7 = ((g59) y1aVar).a;
                    m7f.p(zArr4[i7]);
                    this.c0--;
                    zArr4[i7] = false;
                }
                y1aVarArr[i4] = null;
            }
            i4++;
        }
        if (!this.Y ? !(j2 == 0 || this.R) : i == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        int i8 = 0;
        boolean z7 = false;
        while (i8 < da4VarArr2.length) {
            if (y1aVarArr[i8] == null && (da4Var = da4VarArr2[i8]) != null) {
                if (da4Var.length() == z) {
                    z4 = z;
                } else {
                    z4 = i2;
                }
                m7f.p(z4);
                if (da4Var.j(i2) == 0) {
                    z5 = z;
                } else {
                    z5 = i2;
                }
                m7f.p(z5);
                int b = cccVar2.b(da4Var.c());
                m7f.p(!zArr4[b]);
                boolean z8 = z;
                this.c0++;
                zArr4[b] = z8;
                z7 |= da4Var.n().z;
                int i9 = i2;
                g59 g59Var = new g59(this, b, da4Var.n().z);
                if (Build.VERSION.SDK_INT >= 37 && !z2 && um7.m(da4Var.n().t)) {
                    int i10 = i9;
                    while (i10 < cccVar2.a) {
                        if (dn2.e(cccVar2.a(i10).d[i9])) {
                            m7f.p(!zArr4[i10]);
                            this.c0++;
                            zArr4[i10] = z8;
                            zArr3 = zArr4;
                            cccVar = cccVar2;
                            ?? p97Var2 = new p97(g59Var, new g59(this, i10, i9), da4Var.n());
                            arrayList.add(p97Var2);
                            g59Var = p97Var2;
                            break;
                        }
                        i10++;
                        i9 = 0;
                    }
                }
                zArr3 = zArr4;
                cccVar = cccVar2;
                y1aVarArr[i8] = g59Var;
                zArr2[i8] = z8;
                if (!z3) {
                    w1a w1aVar = this.M[b];
                    if (w1aVar.v() != 0 && !w1aVar.J(j2, z8)) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z3 = z6;
                }
            } else {
                zArr3 = zArr4;
                cccVar = cccVar2;
            }
            i8++;
            da4VarArr2 = da4VarArr;
            zArr4 = zArr3;
            cccVar2 = cccVar;
            i2 = 0;
            z = true;
        }
        if (this.a0 || !this.Y) {
            this.a0 = z7;
        }
        if (this.c0 == 0) {
            this.h0 = false;
            this.Z = false;
            this.a0 = false;
            w37 w37Var = this.y;
            if (w37Var.Y()) {
                for (w1a w1aVar2 : this.M) {
                    w1aVar2.l();
                }
                w37Var.s();
            } else {
                boolean z9 = false;
                this.j0 = false;
                w1a[] w1aVarArr = this.M;
                int length2 = w1aVarArr.length;
                int i11 = 0;
                while (i11 < length2) {
                    w1aVarArr[i11].G(z9);
                    i11++;
                    z9 = false;
                }
            }
        } else if (z3) {
            j2 = m(j2);
            for (int i12 = 0; i12 < y1aVarArr.length; i12++) {
                y1a y1aVar2 = y1aVarArr[i12];
                if (y1aVar2 != null) {
                    zArr2[i12] = true;
                    if (y1aVar2 instanceof p97) {
                        p97 p97Var3 = (p97) y1aVar2;
                        p97Var3.e.clear();
                        p97Var3.h = null;
                        p97Var3.n = -9223372036854775807L;
                        p97Var3.r = false;
                        p97Var3.s = false;
                        p97Var3.d.clear();
                    }
                }
            }
        }
        this.Y = true;
        return j2;
    }

    @Override
    public final void f() {
        this.b0 = true;
    }

    @Override
    public final long g() {
        return v();
    }

    @Override
    public final long h(long j, z7a z7aVar) {
        b();
        if (!this.T.d()) {
            return 0L;
        }
        x7a f = this.T.f(j);
        return z7aVar.a(j, f.a.a, f.b.a);
    }

    @Override
    public final void i(hh6 hh6Var, long j, long j2, boolean z) {
        f59 f59Var = (f59) hh6Var;
        ybb ybbVar = f59Var.c;
        bh6 bh6Var = new bh6(f59Var.a, f59Var.w, j);
        bh6Var.d = ybbVar.c;
        bh6Var.e = ybbVar.d;
        bh6Var.f = j2;
        bh6Var.g = ybbVar.b;
        ch6 ch6Var = new ch6(bh6Var);
        this.d.getClass();
        this.e.o(ch6Var, 1, -1, null, 0, null, f59Var.s, this.U);
        if (!z) {
            for (w1a w1aVar : this.M) {
                w1aVar.G(false);
            }
            if (this.c0 > 0) {
                c07 c07Var = this.J;
                c07Var.getClass();
                c07Var.c(this);
            }
        }
    }

    public final int j() {
        int i = 0;
        for (w1a w1aVar : this.M) {
            i += w1aVar.z();
        }
        return i;
    }

    @Override
    public final void k() {
        int v3 = this.d.v3(this.W);
        w37 w37Var = this.y;
        IOException iOException = (IOException) w37Var.d;
        if (iOException == null) {
            gh6 gh6Var = (gh6) w37Var.c;
            if (gh6Var != null) {
                if (v3 == Integer.MIN_VALUE) {
                    v3 = gh6Var.a;
                }
                IOException iOException2 = gh6Var.e;
                if (iOException2 != null && gh6Var.f > v3) {
                    throw iOException2;
                }
            }
            if (this.j0 && !this.P) {
                throw w68.a("Loading finished before preparation is complete.", null);
            }
            return;
        }
        throw iOException;
    }

    @Override
    public final void l(hh6 hh6Var, long j, long j2) {
        long j3;
        f59 f59Var = (f59) hh6Var;
        if (this.U == -9223372036854775807L && this.T != null) {
            long o = o(true);
            if (o == Long.MIN_VALUE) {
                j3 = 0;
            } else {
                j3 = o + 10000;
            }
            this.U = j3;
            this.h.v(j3, this.T, this.V);
        }
        ybb ybbVar = f59Var.c;
        bh6 bh6Var = new bh6(f59Var.a, f59Var.w, j);
        bh6Var.d = ybbVar.c;
        bh6Var.e = ybbVar.d;
        bh6Var.f = j2;
        bh6Var.g = ybbVar.b;
        ch6 ch6Var = new ch6(bh6Var);
        this.d.getClass();
        this.e.q(ch6Var, 1, -1, null, 0, null, f59Var.s, this.U);
        this.j0 = true;
        c07 c07Var = this.J;
        c07Var.getClass();
        c07Var.c(this);
    }

    @Override
    public final long m(long j) {
        boolean z;
        int i;
        ArrayList arrayList = this.d0;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            p97 p97Var = (p97) obj;
            p97Var.e.clear();
            p97Var.h = null;
            p97Var.n = -9223372036854775807L;
            p97Var.r = false;
            p97Var.s = false;
            p97Var.d.clear();
        }
        b();
        boolean[] zArr = (boolean[]) this.S.b;
        if (!this.T.d()) {
            j = 0;
        }
        this.Z = false;
        if (this.f0 == j) {
            z = true;
        } else {
            z = false;
        }
        this.f0 = j;
        if (t()) {
            this.g0 = j;
            return j;
        }
        byte b = this.W;
        w37 w37Var = this.y;
        if (b != 7 && (this.j0 || w37Var.Y())) {
            int length = this.M.length;
            for (int i3 = 0; i3 < length; i3++) {
                w1a w1aVar = this.M[i3];
                if (!this.L[i3].d.get()) {
                    if (this.R) {
                        w1aVar.I(w1aVar.q);
                    } else {
                        long r = w1aVar.r();
                        if (r != Long.MIN_VALUE && j <= r && (i = w1aVar.q) == 0 && z) {
                            w1aVar.I(i);
                        } else if (w1aVar.J(j, this.j0)) {
                            continue;
                        } else if (!zArr[i3] && this.Q) {
                        }
                    }
                }
            }
            return j;
        }
        this.h0 = false;
        this.g0 = j;
        this.j0 = false;
        this.a0 = false;
        if (w37Var.Y()) {
            for (w1a w1aVar2 : this.M) {
                w1aVar2.l();
            }
            w37Var.s();
            return j;
        }
        w37Var.d = null;
        for (w1a w1aVar3 : this.M) {
            w1aVar3.G(false);
        }
        return j;
    }

    @Override
    public final fcc m0(int i, int i2) {
        return B(new h59(i, false));
    }

    @Override
    public final void n(long j) {
        if (!this.R) {
            b();
            if (!t()) {
                boolean[] zArr = (boolean[]) this.S.c;
                int length = this.M.length;
                for (int i = 0; i < length; i++) {
                    this.M[i].k(j, zArr[i]);
                }
            }
        }
    }

    public final long o(boolean z) {
        long j = Long.MIN_VALUE;
        for (int i = 0; i < this.M.length; i++) {
            if (!z) {
                q9d q9dVar = this.S;
                q9dVar.getClass();
                if (!((boolean[]) q9dVar.c)[i]) {
                }
            }
            j = Math.max(j, this.M[i].s());
        }
        return j;
    }

    @Override
    public final long p() {
        if (!this.b0 && this.a0) {
            this.a0 = false;
            return this.f0;
        } else if (this.Z) {
            if (this.j0 || j() > this.i0) {
                this.Z = false;
                return this.f0;
            }
            return -9223372036854775807L;
        } else {
            return -9223372036854775807L;
        }
    }

    @Override
    public final void q(c07 c07Var, long j) {
        this.J = c07Var;
        is4 is4Var = this.w;
        if (is4Var != null) {
            m0(0, 3).g(is4Var);
            D(new vv5(-9223372036854775807L, new long[]{0}, new long[]{0}));
            C();
            this.g0 = j;
            return;
        }
        this.F.e();
        E();
    }

    @Override
    public final void r(hh6 hh6Var, long j, long j2, int i) {
        f59 f59Var = (f59) hh6Var;
        ybb ybbVar = f59Var.c;
        bh6 bh6Var = new bh6(f59Var.a, f59Var.w, j);
        if (i != 0) {
            bh6Var.d = ybbVar.c;
            bh6Var.e = ybbVar.d;
            bh6Var.f = j2;
            bh6Var.g = ybbVar.b;
        }
        this.e.u(new ch6(bh6Var), 1, -1, null, 0, null, f59Var.s, this.U, i);
    }

    @Override
    public final ccc s() {
        b();
        return (ccc) this.S.a;
    }

    public final boolean t() {
        if (this.g0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean u(qh6 qh6Var) {
        if (!this.j0) {
            w37 w37Var = this.y;
            if (!w37Var.T() && !this.h0) {
                if ((!this.P && this.w == null) || this.c0 != 0) {
                    boolean e = this.F.e();
                    if (!w37Var.Y()) {
                        E();
                        return true;
                    }
                    return e;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override
    public final long v() {
        long j;
        boolean z;
        b();
        if (this.j0 || this.c0 == 0) {
            return Long.MIN_VALUE;
        }
        if (t()) {
            return this.g0;
        }
        if (this.Q) {
            int length = this.M.length;
            j = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                q9d q9dVar = this.S;
                if (((boolean[]) q9dVar.b)[i] && ((boolean[]) q9dVar.c)[i]) {
                    w1a w1aVar = this.M[i];
                    synchronized (w1aVar) {
                        z = w1aVar.z;
                    }
                    if (!z) {
                        j = Math.min(j, this.M[i].s());
                    }
                }
            }
        } else {
            j = Long.MAX_VALUE;
        }
        if (j == Long.MAX_VALUE) {
            j = o(false);
        }
        if (j == Long.MIN_VALUE) {
            return this.f0;
        }
        return j;
    }

    @Override
    public final void w(long j) {
        boolean z;
        if (this.c0 > 0 && !t()) {
            boolean z2 = false;
            if (this.X != Long.MIN_VALUE) {
                b();
                boolean z3 = true;
                int i = 0;
                while (true) {
                    w1a[] w1aVarArr = this.M;
                    if (i >= w1aVarArr.length) {
                        break;
                    }
                    q9d q9dVar = this.S;
                    if (((boolean[]) q9dVar.c)[i] && (((boolean[]) q9dVar.b)[i] || !this.Q)) {
                        w1a w1aVar = w1aVarArr[i];
                        synchronized (w1aVar) {
                            if (w1aVar.x != -1) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        z3 &= z;
                    }
                    i++;
                }
                z2 = z3;
            }
            if (z2) {
                this.j0 = true;
            }
        }
    }

    @Override
    public final void w0(y7a y7aVar) {
        this.I.post(new xz8(this, y7aVar, (byte) 8));
    }

    public final void x() {
        boolean z;
        boolean z2;
        lm7 a;
        char c;
        long j = this.x;
        if (!this.k0 && !this.P && this.O && this.T != null) {
            boolean z3 = false;
            for (w1a w1aVar : this.M) {
                if (w1aVar.y() == null) {
                    return;
                }
            }
            eu2 eu2Var = this.F;
            synchronized (eu2Var) {
                eu2Var.b = false;
            }
            int length = this.M.length;
            int i = -1;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                char c2 = 1;
                if (i2 >= length) {
                    break;
                }
                is4 y = this.M[i2].y();
                y.getClass();
                int h = um7.h(y.t);
                if (h != 1) {
                    if (h != 2) {
                        if (h != 3) {
                            if (h != 4) {
                                c = 0;
                            } else {
                                c = 2;
                            }
                        } else {
                            c = 1;
                        }
                    } else {
                        c = 4;
                    }
                } else {
                    c = 3;
                }
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                c2 = 0;
                            } else {
                                c2 = 2;
                            }
                        }
                    } else {
                        c2 = 4;
                    }
                } else {
                    c2 = 3;
                }
                if (c > c2) {
                    i3 = i2;
                    i = h;
                }
                i2++;
            }
            bcc[] bccVarArr = new bcc[length];
            boolean[] zArr = new boolean[length];
            int i4 = 0;
            while (i4 < length) {
                is4 y2 = this.M[i4].y();
                y2.getClass();
                String str = y2.t;
                boolean i5 = um7.i(str);
                if (!i5 && !um7.m(str)) {
                    z = z3;
                } else {
                    z = true;
                }
                zArr[i4] = z;
                boolean z4 = z3;
                this.Q |= z;
                boolean k = um7.k(str);
                if (j != -9223372036854775807L && length == 1 && k) {
                    z2 = true;
                } else {
                    z2 = z4 ? 1 : 0;
                }
                this.R = z2;
                cs5 cs5Var = this.K;
                if (cs5Var != null) {
                    int i6 = cs5Var.a;
                    if (i5 || this.N[i4].b) {
                        lm7 lm7Var = y2.m;
                        if (lm7Var == null) {
                            jm7[] jm7VarArr = new jm7[1];
                            jm7VarArr[z4 ? 1 : 0] = cs5Var;
                            a = new lm7(jm7VarArr);
                        } else {
                            jm7[] jm7VarArr2 = new jm7[1];
                            jm7VarArr2[z4 ? 1 : 0] = cs5Var;
                            a = lm7Var.a(jm7VarArr2);
                        }
                        hs4 a2 = y2.a();
                        a2.l = a;
                        y2 = new is4(a2);
                    }
                    if (i5 && y2.i == -1 && y2.j == -1 && i6 != -1) {
                        hs4 a3 = y2.a();
                        a3.i = i6;
                        y2 = new is4(a3);
                    }
                }
                int o = this.c.o(y2);
                hs4 a4 = y2.a();
                a4.W = o;
                is4 is4Var = new is4(a4);
                if (i4 != i3) {
                    hs4 a5 = is4Var.a();
                    a5.m = Integer.toString(i3);
                    is4Var = new is4(a5);
                }
                String num = Integer.toString(i4);
                is4[] is4VarArr = new is4[1];
                is4VarArr[z4 ? 1 : 0] = is4Var;
                bccVarArr[i4] = new bcc(num, is4VarArr);
                this.M[i4].K(this.X);
                i4++;
                z3 = z4 ? 1 : 0;
            }
            ccc cccVar = new ccc(bccVarArr);
            ?? obj = new Object();
            obj.a = cccVar;
            obj.b = zArr;
            int i7 = cccVar.a;
            obj.c = new boolean[i7];
            obj.d = new boolean[i7];
            this.S = obj;
            if (this.R && this.U == -9223372036854775807L) {
                this.U = j;
                this.T = new d59(this, this.T);
            }
            this.h.v(this.U, this.T, this.V);
            this.P = true;
            c07 c07Var = this.J;
            c07Var.getClass();
            c07Var.a(this);
        }
    }

    public final void y(int i) {
        b();
        q9d q9dVar = this.S;
        boolean[] zArr = (boolean[]) q9dVar.d;
        if (!zArr[i]) {
            is4 is4Var = ((ccc) q9dVar.a).a(i).d[0];
            this.e.i(um7.h(is4Var.t), is4Var, 0, null, this.f0);
            zArr[i] = true;
        }
    }

    @Override
    public final fh6 z(hh6 hh6Var, long j, long j2, IOException iOException, int i) {
        long min;
        int i2;
        fh6 fh6Var;
        y7a y7aVar;
        f59 f59Var = (f59) hh6Var;
        ybb ybbVar = f59Var.c;
        bh6 bh6Var = new bh6(f59Var.a, f59Var.w, j);
        bh6Var.d = ybbVar.c;
        bh6Var.e = ybbVar.d;
        bh6Var.f = j2;
        bh6Var.g = ybbVar.b;
        ch6 ch6Var = new ch6(bh6Var);
        String str = pmc.a;
        this.d.getClass();
        for (Throwable th = iOException; th != null; th = th.getCause()) {
            if ((th instanceof w68) || (th instanceof FileNotFoundException) || (th instanceof uo5) || (th instanceof jh6) || ((th instanceof fa3) && ((fa3) th).a == 2008)) {
                min = -9223372036854775807L;
                break;
            }
        }
        min = Math.min((i - 1) * 1000, 5000);
        if (min == -9223372036854775807L) {
            fh6Var = w37.E;
        } else {
            int j3 = j();
            if (j3 > this.i0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            if (!this.e0 && ((y7aVar = this.T) == null || y7aVar.h() == -9223372036854775807L)) {
                if (this.P && !F()) {
                    this.h0 = true;
                    fh6Var = w37.y;
                } else {
                    this.Z = this.P;
                    this.f0 = 0L;
                    this.i0 = 0;
                    for (w1a w1aVar : this.M) {
                        w1aVar.G(false);
                    }
                    f59Var.h.a = 0L;
                    f59Var.s = 0L;
                    f59Var.r = true;
                    f59Var.y = false;
                }
            } else {
                this.i0 = j3;
            }
            fh6Var = new fh6(i2, min);
        }
        this.e.r(ch6Var, 1, -1, null, 0, null, f59Var.s, this.U, iOException, !fh6Var.a());
        return fh6Var;
    }
}
