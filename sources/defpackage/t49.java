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
public final class t49 implements f07, yb4, gh6, kh6, c1a {
    public static final Map o0;
    public static final dt4 p0;
    public final w37 H;
    public final qt2 I;
    public final n49 J;
    public final n49 K;
    public final Handler L;
    public e07 M;
    public fs5 N;
    public p49[] O;
    public d1a[] P;
    public s49[] Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public fha V;
    public f7a W;
    public long X;
    public boolean Y;
    public byte Z;
    public final Uri a;
    public long a0 = Long.MIN_VALUE;
    public final h93 b;
    public boolean b0;
    public final ev3 c;
    public boolean c0;
    public final k4i d;
    public boolean d0;
    public final wq e;
    public boolean e0;
    public final bv3 f;
    public int f0;
    public final ArrayList g0;
    public final v49 h;
    public boolean h0;
    public long i0;
    public long j0;
    public boolean k0;
    public int l0;
    public boolean m0;
    public final bl2 n;
    public boolean n0;
    public final String r;
    public final long s;
    public final dt4 w;
    public final long x;
    public final w37 y;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        o0 = DesugarCollections.unmodifiableMap(hashMap);
        ct4 ct4Var = new ct4();
        ct4Var.a = "icy";
        ct4Var.s = sm7.n("application/x-icy");
        p0 = new dt4(ct4Var);
    }

    public t49(Uri uri, h93 h93Var, w37 w37Var, ev3 ev3Var, bv3 bv3Var, k4i k4iVar, wq wqVar, v49 v49Var, bl2 bl2Var, String str, int i, dt4 dt4Var, long j, wh9 wh9Var) {
        w37 w37Var2;
        this.a = uri;
        this.b = h93Var;
        this.c = ev3Var;
        this.f = bv3Var;
        this.d = k4iVar;
        this.e = wqVar;
        this.h = v49Var;
        this.n = bl2Var;
        this.r = str;
        this.s = i;
        this.w = dt4Var;
        if (wh9Var != null) {
            w37Var2 = new w37(wh9Var, (byte) 5);
        } else {
            w37Var2 = new w37("ProgressiveMediaPeriod");
        }
        this.y = w37Var2;
        this.H = w37Var;
        this.x = j;
        this.I = new qt2();
        this.J = new n49(this, (byte) 1);
        this.K = new n49(this, (byte) 2);
        this.L = t7f.r(null);
        this.Q = new s49[0];
        this.P = new d1a[0];
        this.O = new p49[0];
        this.g0 = new ArrayList();
        this.j0 = -9223372036854775807L;
        this.Z = (byte) 1;
    }

    public final void A(f7a f7aVar) {
        f7a pe0Var;
        boolean z;
        if (this.N == null) {
            pe0Var = f7aVar;
        } else {
            pe0Var = new pe0(-9223372036854775807L);
        }
        this.W = pe0Var;
        this.X = f7aVar.h();
        byte b = 1;
        if (!this.h0 && f7aVar.h() == -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        this.Y = z;
        if (z) {
            b = 7;
        }
        this.Z = b;
        if (this.S) {
            this.h.v(this.X, f7aVar, z);
        } else {
            w();
        }
    }

    public final void B() {
        q49 q49Var = new q49(this, this.a, this.b, this.H, this, this.I);
        if (this.S) {
            evh.q(p());
            long j = this.a0;
            if (j == Long.MIN_VALUE) {
                j = this.X;
            }
            if (j != -9223372036854775807L && this.j0 > j) {
                this.m0 = true;
                this.j0 = -9223372036854775807L;
                return;
            }
            f7a f7aVar = this.W;
            f7aVar.getClass();
            long j2 = f7aVar.f(this.j0).a.b;
            long j3 = this.j0;
            q49Var.h.a = j2;
            q49Var.s = j3;
            q49Var.r = true;
            q49Var.y = false;
            for (d1a d1aVar : this.P) {
                d1aVar.t = this.j0;
            }
            this.j0 = -9223372036854775807L;
        }
        this.l0 = e();
        this.y.q0(q49Var, this, this.d.f(this.Z));
    }

    public final boolean C() {
        if (!this.c0 && !p()) {
            return false;
        }
        return true;
    }

    @Override
    public final void E(jh6 jh6Var, long j, long j2) {
        long j3;
        q49 q49Var = (q49) jh6Var;
        if (this.X == -9223372036854775807L && this.W != null) {
            long o = o(true);
            if (o == Long.MIN_VALUE) {
                j3 = 0;
            } else {
                j3 = o + 10000;
            }
            this.X = j3;
            this.h.v(j3, this.W, this.Y);
        }
        cab cabVar = q49Var.c;
        dh6 dh6Var = new dh6(q49Var.a, q49Var.w, j);
        dh6Var.d = cabVar.c;
        dh6Var.e = cabVar.d;
        dh6Var.f = j2;
        dh6Var.g = cabVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        this.d.getClass();
        this.e.r(eh6Var, 1, -1, null, 0, null, q49Var.s, this.X);
        this.m0 = true;
        e07 e07Var = this.M;
        e07Var.getClass();
        e07Var.p(this);
    }

    @Override
    public final void R(jh6 jh6Var, long j, long j2, int i) {
        q49 q49Var = (q49) jh6Var;
        cab cabVar = q49Var.c;
        dh6 dh6Var = new dh6(q49Var.a, q49Var.w, j);
        if (i != 0) {
            dh6Var.d = cabVar.c;
            dh6Var.e = cabVar.d;
            dh6Var.f = j2;
            dh6Var.g = cabVar.b;
        }
        this.e.v(new eh6(dh6Var), 1, -1, null, 0, null, q49Var.s, this.X, i);
    }

    @Override
    public final axe X0(int i, int i2) {
        return z(new s49(i, false));
    }

    @Override
    public final void Z0(f7a f7aVar) {
        this.L.post(new fw8(this, f7aVar, (byte) 22));
    }

    @Override
    public final void a() {
        this.L.post(this.J);
    }

    @Override
    public final long b(long j) {
        this.a0 = j;
        for (d1a d1aVar : this.P) {
            d1aVar.K(j);
        }
        return j;
    }

    @Override
    public final void c() {
        d1a[] d1aVarArr;
        for (d1a d1aVar : this.P) {
            d1aVar.G(true);
            yu3 yu3Var = d1aVar.h;
            if (yu3Var != null) {
                yu3Var.c(d1aVar.e);
                d1aVar.h = null;
                d1aVar.g = null;
            }
        }
        w37 w37Var = this.H;
        wb4 wb4Var = (wb4) w37Var.c;
        if (wb4Var != null) {
            wb4Var.release();
            w37Var.c = null;
        }
        w37Var.d = null;
    }

    public final void d() {
        evh.q(this.S);
        this.V.getClass();
        this.W.getClass();
    }

    public final int e() {
        int i = 0;
        for (d1a d1aVar : this.P) {
            i += d1aVar.z();
        }
        return i;
    }

    @Override
    public final boolean f() {
        boolean z;
        if (!this.m0 && this.y.T()) {
            qt2 qt2Var = this.I;
            synchronized (qt2Var) {
                z = qt2Var.b;
            }
            if (z) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final long g(ra4[] ra4VarArr, boolean[] zArr, f1a[] f1aVarArr, boolean[] zArr2, long j) {
        boolean z;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        boolean[] zArr3;
        xwe xweVar;
        ra4 ra4Var;
        boolean z4;
        boolean z5;
        boolean z6;
        ra4[] ra4VarArr2 = ra4VarArr;
        long j2 = j;
        d();
        fha fhaVar = this.V;
        xwe xweVar2 = (xwe) fhaVar.b;
        boolean[] zArr4 = (boolean[]) fhaVar.d;
        int i = this.f0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            z = true;
            if (i3 < ra4VarArr2.length) {
                ra4 ra4Var2 = ra4VarArr2[i3];
                if (ra4Var2 != null && Objects.equals(xweVar2.a(xweVar2.b(ra4Var2.c())).d[0].t, "application/x-itut-t35")) {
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
            int length = ra4VarArr2.length;
            arrayList = this.g0;
            if (i4 >= length) {
                break;
            }
            f1a f1aVar = f1aVarArr[i4];
            if (f1aVar != null && (ra4VarArr2[i4] == null || !zArr[i4] || (z2 && (f1aVar instanceof n97)))) {
                if (f1aVar instanceof n97) {
                    n97 n97Var = (n97) f1aVar;
                    arrayList.remove(n97Var);
                    int i5 = n97Var.a.a;
                    evh.q(zArr4[i5]);
                    this.f0--;
                    zArr4[i5] = false;
                    int i6 = n97Var.b.a;
                    evh.q(zArr4[i6]);
                    this.f0--;
                    zArr4[i6] = false;
                } else {
                    int i7 = ((r49) f1aVar).a;
                    evh.q(zArr4[i7]);
                    this.f0--;
                    zArr4[i7] = false;
                }
                f1aVarArr[i4] = null;
            }
            i4++;
        }
        if (!this.b0 ? !(j2 == 0 || this.U) : i == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        int i8 = 0;
        boolean z7 = false;
        while (i8 < ra4VarArr2.length) {
            if (f1aVarArr[i8] == null && (ra4Var = ra4VarArr2[i8]) != null) {
                if (ra4Var.length() == z) {
                    z4 = z;
                } else {
                    z4 = i2;
                }
                evh.q(z4);
                if (ra4Var.j(i2) == 0) {
                    z5 = z;
                } else {
                    z5 = i2;
                }
                evh.q(z5);
                int b = xweVar2.b(ra4Var.c());
                evh.q(!zArr4[b]);
                boolean z8 = z;
                this.f0++;
                zArr4[b] = z8;
                z7 |= ra4Var.n().z;
                int i9 = i2;
                r49 r49Var = new r49(this, b, ra4Var.n().z);
                if (Build.VERSION.SDK_INT >= 37 && !z2 && sm7.m(ra4Var.n().t)) {
                    int i10 = i9;
                    while (i10 < xweVar2.a) {
                        if (lm2.f(xweVar2.a(i10).d[i9])) {
                            evh.q(!zArr4[i10]);
                            this.f0++;
                            zArr4[i10] = z8;
                            zArr3 = zArr4;
                            xweVar = xweVar2;
                            ?? n97Var2 = new n97(r49Var, new r49(this, i10, i9), ra4Var.n());
                            arrayList.add(n97Var2);
                            r49Var = n97Var2;
                            break;
                        }
                        i10++;
                        i9 = 0;
                    }
                }
                zArr3 = zArr4;
                xweVar = xweVar2;
                f1aVarArr[i8] = r49Var;
                zArr2[i8] = z8;
                if (!z3) {
                    d1a d1aVar = this.P[b];
                    if (d1aVar.v() != 0 && !d1aVar.J(j2, z8)) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z3 = z6;
                }
            } else {
                zArr3 = zArr4;
                xweVar = xweVar2;
            }
            i8++;
            ra4VarArr2 = ra4VarArr;
            zArr4 = zArr3;
            xweVar2 = xweVar;
            i2 = 0;
            z = true;
        }
        if (this.d0 || !this.b0) {
            this.d0 = z7;
        }
        if (this.f0 == 0) {
            this.k0 = false;
            this.c0 = false;
            this.d0 = false;
            w37 w37Var = this.y;
            if (w37Var.T()) {
                for (d1a d1aVar2 : this.P) {
                    d1aVar2.l();
                }
                w37Var.v();
            } else {
                boolean z9 = false;
                this.m0 = false;
                d1a[] d1aVarArr = this.P;
                int length2 = d1aVarArr.length;
                int i11 = 0;
                while (i11 < length2) {
                    d1aVarArr[i11].G(z9);
                    i11++;
                    z9 = false;
                }
            }
        } else if (z3) {
            j2 = m(j2);
            for (int i12 = 0; i12 < f1aVarArr.length; i12++) {
                f1a f1aVar2 = f1aVarArr[i12];
                if (f1aVar2 != null) {
                    zArr2[i12] = true;
                    if (f1aVar2 instanceof n97) {
                        n97 n97Var3 = (n97) f1aVar2;
                        n97Var3.e.clear();
                        n97Var3.h = null;
                        n97Var3.n = -9223372036854775807L;
                        n97Var3.r = false;
                        n97Var3.s = false;
                        n97Var3.d.clear();
                    }
                }
            }
        }
        this.b0 = true;
        return j2;
    }

    @Override
    public final void h() {
        this.e0 = true;
    }

    @Override
    public final void i(jh6 jh6Var, long j, long j2, boolean z) {
        q49 q49Var = (q49) jh6Var;
        cab cabVar = q49Var.c;
        dh6 dh6Var = new dh6(q49Var.a, q49Var.w, j);
        dh6Var.d = cabVar.c;
        dh6Var.e = cabVar.d;
        dh6Var.f = j2;
        dh6Var.g = cabVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        this.d.getClass();
        this.e.o(eh6Var, 1, -1, null, 0, null, q49Var.s, this.X);
        if (!z) {
            for (d1a d1aVar : this.P) {
                d1aVar.G(false);
            }
            if (this.f0 > 0) {
                e07 e07Var = this.M;
                e07Var.getClass();
                e07Var.p(this);
            }
        }
    }

    @Override
    public final long j() {
        return u();
    }

    @Override
    public final long k(long j, g7a g7aVar) {
        d();
        if (!this.W.d()) {
            return 0L;
        }
        e7a f = this.W.f(j);
        return g7aVar.a(j, f.a.a, f.b.a);
    }

    @Override
    public final void l() {
        int f = this.d.f(this.Z);
        w37 w37Var = this.y;
        IOException iOException = (IOException) w37Var.d;
        if (iOException == null) {
            ih6 ih6Var = (ih6) w37Var.c;
            if (ih6Var != null) {
                if (f == Integer.MIN_VALUE) {
                    f = ih6Var.a;
                }
                IOException iOException2 = ih6Var.e;
                if (iOException2 != null && ih6Var.f > f) {
                    throw iOException2;
                }
            }
            if (this.m0 && !this.S) {
                throw c78.a("Loading finished before preparation is complete.", null);
            }
            return;
        }
        throw iOException;
    }

    @Override
    public final long m(long j) {
        boolean z;
        int i;
        ArrayList arrayList = this.g0;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            n97 n97Var = (n97) obj;
            n97Var.e.clear();
            n97Var.h = null;
            n97Var.n = -9223372036854775807L;
            n97Var.r = false;
            n97Var.s = false;
            n97Var.d.clear();
        }
        d();
        boolean[] zArr = (boolean[]) this.V.c;
        if (!this.W.d()) {
            j = 0;
        }
        this.c0 = false;
        if (this.i0 == j) {
            z = true;
        } else {
            z = false;
        }
        this.i0 = j;
        if (p()) {
            this.j0 = j;
            return j;
        }
        byte b = this.Z;
        w37 w37Var = this.y;
        if (b != 7 && (this.m0 || w37Var.T())) {
            int length = this.P.length;
            for (int i3 = 0; i3 < length; i3++) {
                d1a d1aVar = this.P[i3];
                if (!this.O[i3].d.get()) {
                    if (this.U) {
                        d1aVar.I(d1aVar.q);
                    } else {
                        long r = d1aVar.r();
                        if (r != Long.MIN_VALUE && j <= r && (i = d1aVar.q) == 0 && z) {
                            d1aVar.I(i);
                        } else if (d1aVar.J(j, this.m0)) {
                            continue;
                        } else if (!zArr[i3] && this.T) {
                        }
                    }
                }
            }
            return j;
        }
        this.k0 = false;
        this.j0 = j;
        this.m0 = false;
        this.d0 = false;
        if (w37Var.T()) {
            for (d1a d1aVar2 : this.P) {
                d1aVar2.l();
            }
            w37Var.v();
            return j;
        }
        w37Var.d = null;
        for (d1a d1aVar3 : this.P) {
            d1aVar3.G(false);
        }
        return j;
    }

    @Override
    public final void n(long j) {
        if (!this.U) {
            d();
            if (!p()) {
                boolean[] zArr = (boolean[]) this.V.d;
                int length = this.P.length;
                for (int i = 0; i < length; i++) {
                    this.P[i].k(j, zArr[i]);
                }
            }
        }
    }

    @Override
    public final void n0() {
        this.R = true;
        this.L.post(this.J);
    }

    public final long o(boolean z) {
        long j = Long.MIN_VALUE;
        for (int i = 0; i < this.P.length; i++) {
            if (!z) {
                fha fhaVar = this.V;
                fhaVar.getClass();
                if (!((boolean[]) fhaVar.d)[i]) {
                }
            }
            j = Math.max(j, this.P[i].s());
        }
        return j;
    }

    public final boolean p() {
        if (this.j0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    @Override
    public final hh6 p0(jh6 jh6Var, long j, long j2, IOException iOException, int i) {
        long min;
        int i2;
        hh6 hh6Var;
        f7a f7aVar;
        q49 q49Var = (q49) jh6Var;
        cab cabVar = q49Var.c;
        dh6 dh6Var = new dh6(q49Var.a, q49Var.w, j);
        dh6Var.d = cabVar.c;
        dh6Var.e = cabVar.d;
        dh6Var.f = j2;
        dh6Var.g = cabVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        String str = t7f.a;
        this.d.getClass();
        for (Throwable th = iOException; th != null; th = th.getCause()) {
            if ((th instanceof c78) || (th instanceof FileNotFoundException) || (th instanceof xo5) || (th instanceof lh6) || ((th instanceof k93) && ((k93) th).a == 2008)) {
                min = -9223372036854775807L;
                break;
            }
        }
        min = Math.min((i - 1) * 1000, 5000);
        if (min == -9223372036854775807L) {
            hh6Var = w37.H;
        } else {
            int e = e();
            if (e > this.l0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            if (!this.h0 && ((f7aVar = this.W) == null || f7aVar.h() == -9223372036854775807L)) {
                if (this.S && !C()) {
                    this.k0 = true;
                    hh6Var = w37.y;
                } else {
                    this.c0 = this.S;
                    this.i0 = 0L;
                    this.l0 = 0;
                    for (d1a d1aVar : this.P) {
                        d1aVar.G(false);
                    }
                    q49Var.h.a = 0L;
                    q49Var.s = 0L;
                    q49Var.r = true;
                    q49Var.y = false;
                }
            } else {
                this.l0 = e;
            }
            hh6Var = new hh6(i2, min);
        }
        this.e.s(eh6Var, 1, -1, null, 0, null, q49Var.s, this.X, iOException, !hh6Var.a());
        return hh6Var;
    }

    @Override
    public final long q() {
        if (!this.e0 && this.d0) {
            this.d0 = false;
            return this.i0;
        } else if (this.c0) {
            if (this.m0 || e() > this.l0) {
                this.c0 = false;
                return this.i0;
            }
            return -9223372036854775807L;
        } else {
            return -9223372036854775807L;
        }
    }

    @Override
    public final void r(e07 e07Var, long j) {
        this.M = e07Var;
        dt4 dt4Var = this.w;
        if (dt4Var != null) {
            X0(0, 3).g(dt4Var);
            A(new bw5(-9223372036854775807L, new long[]{0}, new long[]{0}));
            n0();
            this.j0 = j;
            return;
        }
        this.I.e();
        B();
    }

    @Override
    public final xwe s() {
        d();
        return (xwe) this.V.b;
    }

    @Override
    public final boolean t(sh6 sh6Var) {
        if (!this.m0) {
            w37 w37Var = this.y;
            if (!w37Var.Q() && !this.k0) {
                if ((!this.S && this.w == null) || this.f0 != 0) {
                    boolean e = this.I.e();
                    if (!w37Var.T()) {
                        B();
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
    public final long u() {
        long j;
        boolean z;
        d();
        if (this.m0 || this.f0 == 0) {
            return Long.MIN_VALUE;
        }
        if (p()) {
            return this.j0;
        }
        if (this.T) {
            int length = this.P.length;
            j = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                fha fhaVar = this.V;
                if (((boolean[]) fhaVar.c)[i] && ((boolean[]) fhaVar.d)[i]) {
                    d1a d1aVar = this.P[i];
                    synchronized (d1aVar) {
                        z = d1aVar.z;
                    }
                    if (!z) {
                        j = Math.min(j, this.P[i].s());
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
            return this.i0;
        }
        return j;
    }

    @Override
    public final void v(long j) {
        boolean z;
        if (this.f0 > 0 && !p()) {
            boolean z2 = false;
            if (this.a0 != Long.MIN_VALUE) {
                d();
                boolean z3 = true;
                int i = 0;
                while (true) {
                    d1a[] d1aVarArr = this.P;
                    if (i >= d1aVarArr.length) {
                        break;
                    }
                    fha fhaVar = this.V;
                    if (((boolean[]) fhaVar.d)[i] && (((boolean[]) fhaVar.c)[i] || !this.T)) {
                        d1a d1aVar = d1aVarArr[i];
                        synchronized (d1aVar) {
                            if (d1aVar.x != -1) {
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
                this.m0 = true;
            }
        }
    }

    public final void w() {
        long j;
        boolean z;
        boolean z2;
        jm7 a;
        char c;
        if (!this.n0 && !this.S && this.R && this.W != null) {
            for (d1a d1aVar : this.P) {
                if (d1aVar.y() == null) {
                    return;
                }
            }
            this.I.d();
            int length = this.P.length;
            int i = -1;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                char c2 = 1;
                if (i2 >= length) {
                    break;
                }
                dt4 y = this.P[i2].y();
                y.getClass();
                int h = sm7.h(y.t);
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
            wwe[] wweVarArr = new wwe[length];
            boolean[] zArr = new boolean[length];
            int i4 = 0;
            while (true) {
                j = this.x;
                if (i4 >= length) {
                    break;
                }
                dt4 y2 = this.P[i4].y();
                y2.getClass();
                String str = y2.t;
                boolean i5 = sm7.i(str);
                if (!i5 && !sm7.m(str)) {
                    z = false;
                } else {
                    z = true;
                }
                zArr[i4] = z;
                this.T |= z;
                boolean k = sm7.k(str);
                if (j != -9223372036854775807L && length == 1 && k) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.U = z2;
                fs5 fs5Var = this.N;
                if (fs5Var != null) {
                    int i6 = fs5Var.a;
                    if (i5 || this.Q[i4].b) {
                        jm7 jm7Var = y2.m;
                        if (jm7Var == null) {
                            a = new jm7(fs5Var);
                        } else {
                            a = jm7Var.a(fs5Var);
                        }
                        ct4 a2 = y2.a();
                        a2.l = a;
                        y2 = new dt4(a2);
                    }
                    if (i5 && y2.i == -1 && y2.j == -1 && i6 != -1) {
                        ct4 a3 = y2.a();
                        a3.i = i6;
                        y2 = new dt4(a3);
                    }
                }
                int v = this.c.v(y2);
                ct4 a4 = y2.a();
                a4.W = v;
                dt4 dt4Var = new dt4(a4);
                if (i4 != i3) {
                    ct4 a5 = dt4Var.a();
                    a5.m = Integer.toString(i3);
                    dt4Var = new dt4(a5);
                }
                wweVarArr[i4] = new wwe(Integer.toString(i4), dt4Var);
                this.P[i4].K(this.a0);
                i4++;
            }
            this.V = new fha(new xwe(wweVarArr), zArr);
            if (this.U && this.X == -9223372036854775807L) {
                this.X = j;
                this.W = new o49(this, this.W);
            }
            this.h.v(this.X, this.W, this.Y);
            this.S = true;
            e07 e07Var = this.M;
            e07Var.getClass();
            e07Var.d(this);
        }
    }

    public final void x(int i) {
        d();
        fha fhaVar = this.V;
        boolean[] zArr = (boolean[]) fhaVar.e;
        if (!zArr[i]) {
            dt4 dt4Var = ((xwe) fhaVar.b).a(i).d[0];
            this.e.i(sm7.h(dt4Var.t), dt4Var, 0, null, this.i0);
            zArr[i] = true;
        }
    }

    public final void y(int i) {
        d();
        if (this.k0) {
            if ((!this.T || ((boolean[]) this.V.c)[i]) && !this.P[i].A(false)) {
                this.j0 = 0L;
                this.k0 = false;
                this.c0 = true;
                this.i0 = 0L;
                this.l0 = 0;
                for (d1a d1aVar : this.P) {
                    d1aVar.G(false);
                }
                e07 e07Var = this.M;
                e07Var.getClass();
                e07Var.p(this);
            }
        }
    }

    public final axe z(s49 s49Var) {
        int length = this.P.length;
        for (int i = 0; i < length; i++) {
            if (s49Var.equals(this.Q[i])) {
                return this.P[i];
            }
        }
        if (this.R) {
            cdg.g("ProgressiveMediaPeriod", "Extractor added new track (id=" + s49Var.a + ") after finishing tracks.");
            return new es3();
        }
        d1a d1aVar = new d1a(this.n, this.c, this.f);
        p49 p49Var = new p49(d1aVar);
        d1aVar.f = this;
        int i2 = length + 1;
        s49[] s49VarArr = (s49[]) Arrays.copyOf(this.Q, i2);
        s49VarArr[length] = s49Var;
        String str = t7f.a;
        this.Q = s49VarArr;
        d1a[] d1aVarArr = (d1a[]) Arrays.copyOf(this.P, i2);
        d1aVarArr[length] = d1aVar;
        this.P = d1aVarArr;
        p49[] p49VarArr = (p49[]) Arrays.copyOf(this.O, i2);
        p49VarArr[length] = p49Var;
        this.O = p49VarArr;
        return p49Var;
    }
}
