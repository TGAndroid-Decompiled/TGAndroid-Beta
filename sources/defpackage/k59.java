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
public final class k59 implements f07, eb4, gh6, kh6, x1a {
    public static final Map l0;
    public static final is4 m0;
    public final y37 E;
    public final eu2 F;
    public final e59 G;
    public final e59 H;
    public final Handler I;
    public e07 J;
    public es5 K;
    public g59[] L;
    public y1a[] M;
    public j59[] N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public s9d S;
    public a8a T;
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
    public final cif d;
    public final ArrayList d0;
    public final kq e;
    public boolean e0;
    public final mu3 f;
    public long f0;
    public long g0;
    public final m59 h;
    public boolean h0;
    public int i0;
    public boolean j0;
    public boolean k0;
    public final y37 n;
    public final String r;
    public final long s;
    public final is4 w;
    public final long x;
    public final y37 y;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        l0 = DesugarCollections.unmodifiableMap(hashMap);
        hs4 hs4Var = new hs4();
        hs4Var.a = "icy";
        hs4Var.s = wm7.n("application/x-icy");
        m0 = new is4(hs4Var);
    }

    public k59(Uri uri, ca3 ca3Var, y37 y37Var, pu3 pu3Var, mu3 mu3Var, cif cifVar, kq kqVar, m59 m59Var, y37 y37Var2, String str, int i, is4 is4Var, long j, ti9 ti9Var) {
        y37 y37Var3;
        this.a = uri;
        this.b = ca3Var;
        this.c = pu3Var;
        this.f = mu3Var;
        this.d = cifVar;
        this.e = kqVar;
        this.h = m59Var;
        this.n = y37Var2;
        this.r = str;
        this.s = i;
        this.w = is4Var;
        if (ti9Var != null) {
            y37Var3 = new y37(ti9Var, (byte) 5);
        } else {
            y37Var3 = new y37("ProgressiveMediaPeriod");
        }
        this.y = y37Var3;
        this.E = y37Var;
        this.x = j;
        this.F = new eu2();
        this.G = new e59(this, (byte) 1);
        this.H = new e59(this, (byte) 2);
        this.I = smc.q(null);
        this.N = new j59[0];
        this.M = new y1a[0];
        this.L = new g59[0];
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
                for (y1a y1aVar : this.M) {
                    y1aVar.G(false);
                }
                e07 e07Var = this.J;
                e07Var.getClass();
                e07Var.c(this);
            }
        }
    }

    public final hcc B(j59 j59Var) {
        int length = this.M.length;
        for (int i = 0; i < length; i++) {
            if (j59Var.equals(this.N[i])) {
                return this.M[i];
            }
        }
        if (this.O) {
            nqd.f("ProgressiveMediaPeriod", "Extractor added new track (id=" + j59Var.a + ") after finishing tracks.");
            return new pr3();
        }
        y1a y1aVar = new y1a(this.n, this.c, this.f);
        g59 g59Var = new g59(y1aVar);
        y1aVar.f = this;
        int i2 = length + 1;
        j59[] j59VarArr = (j59[]) Arrays.copyOf(this.N, i2);
        j59VarArr[length] = j59Var;
        String str = smc.a;
        this.N = j59VarArr;
        y1a[] y1aVarArr = (y1a[]) Arrays.copyOf(this.M, i2);
        y1aVarArr[length] = y1aVar;
        this.M = y1aVarArr;
        g59[] g59VarArr = (g59[]) Arrays.copyOf(this.L, i2);
        g59VarArr[length] = g59Var;
        this.L = g59VarArr;
        return g59Var;
    }

    @Override
    public final void C() {
        this.O = true;
        this.I.post(this.G);
    }

    public final void D(a8a a8aVar) {
        a8a zd0Var;
        boolean z;
        if (this.K == null) {
            zd0Var = a8aVar;
        } else {
            zd0Var = new zd0(-9223372036854775807L);
        }
        this.T = zd0Var;
        this.U = a8aVar.h();
        byte b = 1;
        if (!this.e0 && a8aVar.h() == -9223372036854775807L) {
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
            this.h.v(this.U, a8aVar, z);
        } else {
            x();
        }
    }

    public final void E() {
        h59 h59Var = new h59(this, this.a, this.b, this.E, this, this.F);
        if (this.P) {
            o7f.p(t());
            long j = this.X;
            if (j == Long.MIN_VALUE) {
                j = this.U;
            }
            if (j != -9223372036854775807L && this.g0 > j) {
                this.j0 = true;
                this.g0 = -9223372036854775807L;
                return;
            }
            a8a a8aVar = this.T;
            a8aVar.getClass();
            long j2 = a8aVar.f(this.g0).a.b;
            long j3 = this.g0;
            h59Var.h.a = j2;
            h59Var.s = j3;
            h59Var.r = true;
            h59Var.y = false;
            for (y1a y1aVar : this.M) {
                y1aVar.t = this.g0;
            }
            this.g0 = -9223372036854775807L;
        }
        this.i0 = j();
        this.y.s0(h59Var, this, this.d.v3(this.W));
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
        o7f.p(this.P);
        this.S.getClass();
        this.T.getClass();
    }

    @Override
    public final void c() {
        y1a[] y1aVarArr;
        for (y1a y1aVar : this.M) {
            y1aVar.G(true);
            ju3 ju3Var = y1aVar.h;
            if (ju3Var != null) {
                ju3Var.c(y1aVar.e);
                y1aVar.h = null;
                y1aVar.g = null;
            }
        }
        y37 y37Var = this.E;
        cb4 cb4Var = (cb4) y37Var.c;
        if (cb4Var != null) {
            cb4Var.release();
            y37Var.c = null;
        }
        y37Var.d = null;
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
    public final long e(da4[] da4VarArr, boolean[] zArr, a2a[] a2aVarArr, boolean[] zArr2, long j) {
        boolean z;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        boolean[] zArr3;
        ecc eccVar;
        da4 da4Var;
        boolean z4;
        boolean z5;
        boolean z6;
        da4[] da4VarArr2 = da4VarArr;
        long j2 = j;
        b();
        s9d s9dVar = this.S;
        ecc eccVar2 = (ecc) s9dVar.a;
        boolean[] zArr4 = (boolean[]) s9dVar.c;
        int i = this.c0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            z = true;
            if (i3 < da4VarArr2.length) {
                da4 da4Var2 = da4VarArr2[i3];
                if (da4Var2 != null && Objects.equals(eccVar2.a(eccVar2.b(da4Var2.c())).d[0].t, "application/x-itut-t35")) {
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
            a2a a2aVar = a2aVarArr[i4];
            if (a2aVar != null && (da4VarArr2[i4] == null || !zArr[i4] || (z2 && (a2aVar instanceof r97)))) {
                if (a2aVar instanceof r97) {
                    r97 r97Var = (r97) a2aVar;
                    arrayList.remove(r97Var);
                    int i5 = r97Var.a.a;
                    o7f.p(zArr4[i5]);
                    this.c0--;
                    zArr4[i5] = false;
                    int i6 = r97Var.b.a;
                    o7f.p(zArr4[i6]);
                    this.c0--;
                    zArr4[i6] = false;
                } else {
                    int i7 = ((i59) a2aVar).a;
                    o7f.p(zArr4[i7]);
                    this.c0--;
                    zArr4[i7] = false;
                }
                a2aVarArr[i4] = null;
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
            if (a2aVarArr[i8] == null && (da4Var = da4VarArr2[i8]) != null) {
                if (da4Var.length() == z) {
                    z4 = z;
                } else {
                    z4 = i2;
                }
                o7f.p(z4);
                if (da4Var.j(i2) == 0) {
                    z5 = z;
                } else {
                    z5 = i2;
                }
                o7f.p(z5);
                int b = eccVar2.b(da4Var.c());
                o7f.p(!zArr4[b]);
                boolean z8 = z;
                this.c0++;
                zArr4[b] = z8;
                z7 |= da4Var.n().z;
                int i9 = i2;
                i59 i59Var = new i59(this, b, da4Var.n().z);
                if (Build.VERSION.SDK_INT >= 37 && !z2 && wm7.m(da4Var.n().t)) {
                    int i10 = i9;
                    while (i10 < eccVar2.a) {
                        if (dn2.e(eccVar2.a(i10).d[i9])) {
                            o7f.p(!zArr4[i10]);
                            this.c0++;
                            zArr4[i10] = z8;
                            zArr3 = zArr4;
                            eccVar = eccVar2;
                            ?? r97Var2 = new r97(i59Var, new i59(this, i10, i9), da4Var.n());
                            arrayList.add(r97Var2);
                            i59Var = r97Var2;
                            break;
                        }
                        i10++;
                        i9 = 0;
                    }
                }
                zArr3 = zArr4;
                eccVar = eccVar2;
                a2aVarArr[i8] = i59Var;
                zArr2[i8] = z8;
                if (!z3) {
                    y1a y1aVar = this.M[b];
                    if (y1aVar.v() != 0 && !y1aVar.J(j2, z8)) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z3 = z6;
                }
            } else {
                zArr3 = zArr4;
                eccVar = eccVar2;
            }
            i8++;
            da4VarArr2 = da4VarArr;
            zArr4 = zArr3;
            eccVar2 = eccVar;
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
            y37 y37Var = this.y;
            if (y37Var.Y()) {
                for (y1a y1aVar2 : this.M) {
                    y1aVar2.l();
                }
                y37Var.s();
            } else {
                boolean z9 = false;
                this.j0 = false;
                y1a[] y1aVarArr = this.M;
                int length2 = y1aVarArr.length;
                int i11 = 0;
                while (i11 < length2) {
                    y1aVarArr[i11].G(z9);
                    i11++;
                    z9 = false;
                }
            }
        } else if (z3) {
            j2 = m(j2);
            for (int i12 = 0; i12 < a2aVarArr.length; i12++) {
                a2a a2aVar2 = a2aVarArr[i12];
                if (a2aVar2 != null) {
                    zArr2[i12] = true;
                    if (a2aVar2 instanceof r97) {
                        r97 r97Var3 = (r97) a2aVar2;
                        r97Var3.e.clear();
                        r97Var3.h = null;
                        r97Var3.n = -9223372036854775807L;
                        r97Var3.r = false;
                        r97Var3.s = false;
                        r97Var3.d.clear();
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
    public final long h(long j, b8a b8aVar) {
        b();
        if (!this.T.d()) {
            return 0L;
        }
        z7a f = this.T.f(j);
        return b8aVar.a(j, f.a.a, f.b.a);
    }

    @Override
    public final void i(jh6 jh6Var, long j, long j2, boolean z) {
        h59 h59Var = (h59) jh6Var;
        acb acbVar = h59Var.c;
        dh6 dh6Var = new dh6(h59Var.a, h59Var.w, j);
        dh6Var.d = acbVar.c;
        dh6Var.e = acbVar.d;
        dh6Var.f = j2;
        dh6Var.g = acbVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        this.d.getClass();
        this.e.o(eh6Var, 1, -1, null, 0, null, h59Var.s, this.U);
        if (!z) {
            for (y1a y1aVar : this.M) {
                y1aVar.G(false);
            }
            if (this.c0 > 0) {
                e07 e07Var = this.J;
                e07Var.getClass();
                e07Var.c(this);
            }
        }
    }

    public final int j() {
        int i = 0;
        for (y1a y1aVar : this.M) {
            i += y1aVar.z();
        }
        return i;
    }

    @Override
    public final void k() {
        int v3 = this.d.v3(this.W);
        y37 y37Var = this.y;
        IOException iOException = (IOException) y37Var.d;
        if (iOException == null) {
            ih6 ih6Var = (ih6) y37Var.c;
            if (ih6Var != null) {
                if (v3 == Integer.MIN_VALUE) {
                    v3 = ih6Var.a;
                }
                IOException iOException2 = ih6Var.e;
                if (iOException2 != null && ih6Var.f > v3) {
                    throw iOException2;
                }
            }
            if (this.j0 && !this.P) {
                throw y68.a("Loading finished before preparation is complete.", null);
            }
            return;
        }
        throw iOException;
    }

    @Override
    public final void l(jh6 jh6Var, long j, long j2) {
        long j3;
        h59 h59Var = (h59) jh6Var;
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
        acb acbVar = h59Var.c;
        dh6 dh6Var = new dh6(h59Var.a, h59Var.w, j);
        dh6Var.d = acbVar.c;
        dh6Var.e = acbVar.d;
        dh6Var.f = j2;
        dh6Var.g = acbVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        this.d.getClass();
        this.e.q(eh6Var, 1, -1, null, 0, null, h59Var.s, this.U);
        this.j0 = true;
        e07 e07Var = this.J;
        e07Var.getClass();
        e07Var.c(this);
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
            r97 r97Var = (r97) obj;
            r97Var.e.clear();
            r97Var.h = null;
            r97Var.n = -9223372036854775807L;
            r97Var.r = false;
            r97Var.s = false;
            r97Var.d.clear();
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
        y37 y37Var = this.y;
        if (b != 7 && (this.j0 || y37Var.Y())) {
            int length = this.M.length;
            for (int i3 = 0; i3 < length; i3++) {
                y1a y1aVar = this.M[i3];
                if (!this.L[i3].d.get()) {
                    if (this.R) {
                        y1aVar.I(y1aVar.q);
                    } else {
                        long r = y1aVar.r();
                        if (r != Long.MIN_VALUE && j <= r && (i = y1aVar.q) == 0 && z) {
                            y1aVar.I(i);
                        } else if (y1aVar.J(j, this.j0)) {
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
        if (y37Var.Y()) {
            for (y1a y1aVar2 : this.M) {
                y1aVar2.l();
            }
            y37Var.s();
            return j;
        }
        y37Var.d = null;
        for (y1a y1aVar3 : this.M) {
            y1aVar3.G(false);
        }
        return j;
    }

    @Override
    public final hcc m0(int i, int i2) {
        return B(new j59(i, false));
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
                s9d s9dVar = this.S;
                s9dVar.getClass();
                if (!((boolean[]) s9dVar.c)[i]) {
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
    public final void q(e07 e07Var, long j) {
        this.J = e07Var;
        is4 is4Var = this.w;
        if (is4Var != null) {
            m0(0, 3).g(is4Var);
            D(new xv5(-9223372036854775807L, new long[]{0}, new long[]{0}));
            C();
            this.g0 = j;
            return;
        }
        this.F.e();
        E();
    }

    @Override
    public final void r(jh6 jh6Var, long j, long j2, int i) {
        h59 h59Var = (h59) jh6Var;
        acb acbVar = h59Var.c;
        dh6 dh6Var = new dh6(h59Var.a, h59Var.w, j);
        if (i != 0) {
            dh6Var.d = acbVar.c;
            dh6Var.e = acbVar.d;
            dh6Var.f = j2;
            dh6Var.g = acbVar.b;
        }
        this.e.u(new eh6(dh6Var), 1, -1, null, 0, null, h59Var.s, this.U, i);
    }

    @Override
    public final ecc s() {
        b();
        return (ecc) this.S.a;
    }

    public final boolean t() {
        if (this.g0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean u(sh6 sh6Var) {
        if (!this.j0) {
            y37 y37Var = this.y;
            if (!y37Var.T() && !this.h0) {
                if ((!this.P && this.w == null) || this.c0 != 0) {
                    boolean e = this.F.e();
                    if (!y37Var.Y()) {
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
                s9d s9dVar = this.S;
                if (((boolean[]) s9dVar.b)[i] && ((boolean[]) s9dVar.c)[i]) {
                    y1a y1aVar = this.M[i];
                    synchronized (y1aVar) {
                        z = y1aVar.z;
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
                    y1a[] y1aVarArr = this.M;
                    if (i >= y1aVarArr.length) {
                        break;
                    }
                    s9d s9dVar = this.S;
                    if (((boolean[]) s9dVar.c)[i] && (((boolean[]) s9dVar.b)[i] || !this.Q)) {
                        y1a y1aVar = y1aVarArr[i];
                        synchronized (y1aVar) {
                            if (y1aVar.x != -1) {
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
    public final void w0(a8a a8aVar) {
        this.I.post(new zz8(this, a8aVar, (byte) 8));
    }

    public final void x() {
        boolean z;
        boolean z2;
        nm7 a;
        char c;
        long j = this.x;
        if (!this.k0 && !this.P && this.O && this.T != null) {
            boolean z3 = false;
            for (y1a y1aVar : this.M) {
                if (y1aVar.y() == null) {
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
                int h = wm7.h(y.t);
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
            dcc[] dccVarArr = new dcc[length];
            boolean[] zArr = new boolean[length];
            int i4 = 0;
            while (i4 < length) {
                is4 y2 = this.M[i4].y();
                y2.getClass();
                String str = y2.t;
                boolean i5 = wm7.i(str);
                if (!i5 && !wm7.m(str)) {
                    z = z3;
                } else {
                    z = true;
                }
                zArr[i4] = z;
                boolean z4 = z3;
                this.Q |= z;
                boolean k = wm7.k(str);
                if (j != -9223372036854775807L && length == 1 && k) {
                    z2 = true;
                } else {
                    z2 = z4 ? 1 : 0;
                }
                this.R = z2;
                es5 es5Var = this.K;
                if (es5Var != null) {
                    int i6 = es5Var.a;
                    if (i5 || this.N[i4].b) {
                        nm7 nm7Var = y2.m;
                        if (nm7Var == null) {
                            lm7[] lm7VarArr = new lm7[1];
                            lm7VarArr[z4 ? 1 : 0] = es5Var;
                            a = new nm7(lm7VarArr);
                        } else {
                            lm7[] lm7VarArr2 = new lm7[1];
                            lm7VarArr2[z4 ? 1 : 0] = es5Var;
                            a = nm7Var.a(lm7VarArr2);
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
                dccVarArr[i4] = new dcc(num, is4VarArr);
                this.M[i4].K(this.X);
                i4++;
                z3 = z4 ? 1 : 0;
            }
            ecc eccVar = new ecc(dccVarArr);
            ?? obj = new Object();
            obj.a = eccVar;
            obj.b = zArr;
            int i7 = eccVar.a;
            obj.c = new boolean[i7];
            obj.d = new boolean[i7];
            this.S = obj;
            if (this.R && this.U == -9223372036854775807L) {
                this.U = j;
                this.T = new f59(this, this.T);
            }
            this.h.v(this.U, this.T, this.V);
            this.P = true;
            e07 e07Var = this.J;
            e07Var.getClass();
            e07Var.a(this);
        }
    }

    public final void y(int i) {
        b();
        s9d s9dVar = this.S;
        boolean[] zArr = (boolean[]) s9dVar.d;
        if (!zArr[i]) {
            is4 is4Var = ((ecc) s9dVar.a).a(i).d[0];
            this.e.i(wm7.h(is4Var.t), is4Var, 0, null, this.f0);
            zArr[i] = true;
        }
    }

    @Override
    public final hh6 z(jh6 jh6Var, long j, long j2, IOException iOException, int i) {
        long min;
        int i2;
        hh6 hh6Var;
        a8a a8aVar;
        h59 h59Var = (h59) jh6Var;
        acb acbVar = h59Var.c;
        dh6 dh6Var = new dh6(h59Var.a, h59Var.w, j);
        dh6Var.d = acbVar.c;
        dh6Var.e = acbVar.d;
        dh6Var.f = j2;
        dh6Var.g = acbVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        String str = smc.a;
        this.d.getClass();
        for (Throwable th = iOException; th != null; th = th.getCause()) {
            if ((th instanceof y68) || (th instanceof FileNotFoundException) || (th instanceof wo5) || (th instanceof lh6) || ((th instanceof fa3) && ((fa3) th).a == 2008)) {
                min = -9223372036854775807L;
                break;
            }
        }
        min = Math.min((i - 1) * 1000, 5000);
        if (min == -9223372036854775807L) {
            hh6Var = y37.E;
        } else {
            int j3 = j();
            if (j3 > this.i0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            if (!this.e0 && ((a8aVar = this.T) == null || a8aVar.h() == -9223372036854775807L)) {
                if (this.P && !F()) {
                    this.h0 = true;
                    hh6Var = y37.y;
                } else {
                    this.Z = this.P;
                    this.f0 = 0L;
                    this.i0 = 0;
                    for (y1a y1aVar : this.M) {
                        y1aVar.G(false);
                    }
                    h59Var.h.a = 0L;
                    h59Var.s = 0L;
                    h59Var.r = true;
                    h59Var.y = false;
                }
            } else {
                this.i0 = j3;
            }
            hh6Var = new hh6(i2, min);
        }
        this.e.r(eh6Var, 1, -1, null, 0, null, h59Var.s, this.U, iOException, !hh6Var.a());
        return hh6Var;
    }
}
