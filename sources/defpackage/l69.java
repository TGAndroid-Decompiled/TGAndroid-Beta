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
public final class l69 implements m17, zb4, kh6, oh6, v2a {
    public static final Map o0;
    public static final et4 p0;
    public final d57 H;
    public final rt2 I;
    public final f69 J;
    public final f69 K;
    public final Handler L;
    public l17 M;
    public hs5 N;
    public h69[] O;
    public w2a[] P;
    public k69[] Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public zia V;
    public b9a W;
    public long X;
    public boolean Y;
    public byte Z;
    public final Uri a;
    public long a0 = Long.MIN_VALUE;
    public final i93 b;
    public boolean b0;
    public final fv3 c;
    public boolean c0;
    public final d8i d;
    public boolean d0;
    public final wq e;
    public boolean e0;
    public final cv3 f;
    public int f0;
    public final ArrayList g0;
    public final n69 h;
    public boolean h0;
    public long i0;
    public long j0;
    public boolean k0;
    public int l0;
    public boolean m0;
    public final cl2 n;
    public boolean n0;
    public final String r;
    public final long s;
    public final et4 w;
    public final long x;
    public final d57 y;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        o0 = DesugarCollections.unmodifiableMap(hashMap);
        dt4 dt4Var = new dt4();
        dt4Var.a = "icy";
        dt4Var.s = xn7.n("application/x-icy");
        p0 = new et4(dt4Var);
    }

    public l69(Uri uri, i93 i93Var, d57 d57Var, fv3 fv3Var, cv3 cv3Var, d8i d8iVar, wq wqVar, n69 n69Var, cl2 cl2Var, String str, int i, et4 et4Var, long j, oj9 oj9Var) {
        d57 d57Var2;
        this.a = uri;
        this.b = i93Var;
        this.c = fv3Var;
        this.f = cv3Var;
        this.d = d8iVar;
        this.e = wqVar;
        this.h = n69Var;
        this.n = cl2Var;
        this.r = str;
        this.s = i;
        this.w = et4Var;
        if (oj9Var != null) {
            d57Var2 = new d57(oj9Var, (byte) 5);
        } else {
            d57Var2 = new d57("ProgressiveMediaPeriod");
        }
        this.y = d57Var2;
        this.H = d57Var;
        this.x = j;
        this.I = new rt2();
        this.J = new f69(this, (byte) 1);
        this.K = new f69(this, (byte) 2);
        this.L = lbf.r(null);
        this.Q = new k69[0];
        this.P = new w2a[0];
        this.O = new h69[0];
        this.g0 = new ArrayList();
        this.j0 = -9223372036854775807L;
        this.Z = (byte) 1;
    }

    public final void A(b9a b9aVar) {
        b9a pe0Var;
        boolean z;
        if (this.N == null) {
            pe0Var = b9aVar;
        } else {
            pe0Var = new pe0(-9223372036854775807L);
        }
        this.W = pe0Var;
        this.X = b9aVar.h();
        byte b = 1;
        if (!this.h0 && b9aVar.h() == -9223372036854775807L) {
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
            this.h.v(this.X, b9aVar, z);
        } else {
            w();
        }
    }

    public final void B() {
        i69 i69Var = new i69(this, this.a, this.b, this.H, this, this.I);
        if (this.S) {
            wyh.q(p());
            long j = this.a0;
            if (j == Long.MIN_VALUE) {
                j = this.X;
            }
            if (j != -9223372036854775807L && this.j0 > j) {
                this.m0 = true;
                this.j0 = -9223372036854775807L;
                return;
            }
            b9a b9aVar = this.W;
            b9aVar.getClass();
            long j2 = b9aVar.f(this.j0).a.b;
            long j3 = this.j0;
            i69Var.h.a = j2;
            i69Var.s = j3;
            i69Var.r = true;
            i69Var.y = false;
            for (w2a w2aVar : this.P) {
                w2aVar.t = this.j0;
            }
            this.j0 = -9223372036854775807L;
        }
        this.l0 = e();
        this.y.q0(i69Var, this, this.d.f(this.Z));
    }

    public final boolean C() {
        if (!this.c0 && !p()) {
            return false;
        }
        return true;
    }

    @Override
    public final void E(nh6 nh6Var, long j, long j2) {
        long j3;
        i69 i69Var = (i69) nh6Var;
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
        vbb vbbVar = i69Var.c;
        hh6 hh6Var = new hh6(i69Var.a, i69Var.w, j);
        hh6Var.d = vbbVar.c;
        hh6Var.e = vbbVar.d;
        hh6Var.f = j2;
        hh6Var.g = vbbVar.b;
        ih6 ih6Var = new ih6(hh6Var);
        this.d.getClass();
        this.e.r(ih6Var, 1, -1, null, 0, null, i69Var.s, this.X);
        this.m0 = true;
        l17 l17Var = this.M;
        l17Var.getClass();
        l17Var.p(this);
    }

    @Override
    public final void R(nh6 nh6Var, long j, long j2, int i) {
        i69 i69Var = (i69) nh6Var;
        vbb vbbVar = i69Var.c;
        hh6 hh6Var = new hh6(i69Var.a, i69Var.w, j);
        if (i != 0) {
            hh6Var.d = vbbVar.c;
            hh6Var.e = vbbVar.d;
            hh6Var.f = j2;
            hh6Var.g = vbbVar.b;
        }
        this.e.v(new ih6(hh6Var), 1, -1, null, 0, null, i69Var.s, this.X, i);
    }

    @Override
    public final e0f Z0(int i, int i2) {
        return z(new k69(i, false));
    }

    @Override
    public final void a() {
        this.L.post(this.J);
    }

    @Override
    public final long b(long j) {
        this.a0 = j;
        for (w2a w2aVar : this.P) {
            w2aVar.K(j);
        }
        return j;
    }

    @Override
    public final void c() {
        w2a[] w2aVarArr;
        for (w2a w2aVar : this.P) {
            w2aVar.G(true);
            zu3 zu3Var = w2aVar.h;
            if (zu3Var != null) {
                zu3Var.c(w2aVar.e);
                w2aVar.h = null;
                w2aVar.g = null;
            }
        }
        d57 d57Var = this.H;
        xb4 xb4Var = (xb4) d57Var.c;
        if (xb4Var != null) {
            xb4Var.release();
            d57Var.c = null;
        }
        d57Var.d = null;
    }

    public final void d() {
        wyh.q(this.S);
        this.V.getClass();
        this.W.getClass();
    }

    public final int e() {
        int i = 0;
        for (w2a w2aVar : this.P) {
            i += w2aVar.z();
        }
        return i;
    }

    @Override
    public final boolean f() {
        boolean z;
        if (!this.m0 && this.y.T()) {
            rt2 rt2Var = this.I;
            synchronized (rt2Var) {
                z = rt2Var.b;
            }
            if (z) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final long g(sa4[] sa4VarArr, boolean[] zArr, y2a[] y2aVarArr, boolean[] zArr2, long j) {
        boolean z;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        boolean[] zArr3;
        b0f b0fVar;
        sa4 sa4Var;
        boolean z4;
        boolean z5;
        boolean z6;
        sa4[] sa4VarArr2 = sa4VarArr;
        long j2 = j;
        d();
        zia ziaVar = this.V;
        b0f b0fVar2 = (b0f) ziaVar.b;
        boolean[] zArr4 = (boolean[]) ziaVar.d;
        int i = this.f0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            z = true;
            if (i3 < sa4VarArr2.length) {
                sa4 sa4Var2 = sa4VarArr2[i3];
                if (sa4Var2 != null && Objects.equals(b0fVar2.a(b0fVar2.b(sa4Var2.c())).d[0].t, "application/x-itut-t35")) {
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
            int length = sa4VarArr2.length;
            arrayList = this.g0;
            if (i4 >= length) {
                break;
            }
            y2a y2aVar = y2aVarArr[i4];
            if (y2aVar != null && (sa4VarArr2[i4] == null || !zArr[i4] || (z2 && (y2aVar instanceof ta7)))) {
                if (y2aVar instanceof ta7) {
                    ta7 ta7Var = (ta7) y2aVar;
                    arrayList.remove(ta7Var);
                    int i5 = ta7Var.a.a;
                    wyh.q(zArr4[i5]);
                    this.f0--;
                    zArr4[i5] = false;
                    int i6 = ta7Var.b.a;
                    wyh.q(zArr4[i6]);
                    this.f0--;
                    zArr4[i6] = false;
                } else {
                    int i7 = ((j69) y2aVar).a;
                    wyh.q(zArr4[i7]);
                    this.f0--;
                    zArr4[i7] = false;
                }
                y2aVarArr[i4] = null;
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
        while (i8 < sa4VarArr2.length) {
            if (y2aVarArr[i8] == null && (sa4Var = sa4VarArr2[i8]) != null) {
                if (sa4Var.length() == z) {
                    z4 = z;
                } else {
                    z4 = i2;
                }
                wyh.q(z4);
                if (sa4Var.j(i2) == 0) {
                    z5 = z;
                } else {
                    z5 = i2;
                }
                wyh.q(z5);
                int b = b0fVar2.b(sa4Var.c());
                wyh.q(!zArr4[b]);
                boolean z8 = z;
                this.f0++;
                zArr4[b] = z8;
                z7 |= sa4Var.n().z;
                int i9 = i2;
                j69 j69Var = new j69(this, b, sa4Var.n().z);
                if (Build.VERSION.SDK_INT >= 37 && !z2 && xn7.m(sa4Var.n().t)) {
                    int i10 = i9;
                    while (i10 < b0fVar2.a) {
                        if (mm2.f(b0fVar2.a(i10).d[i9])) {
                            wyh.q(!zArr4[i10]);
                            this.f0++;
                            zArr4[i10] = z8;
                            zArr3 = zArr4;
                            b0fVar = b0fVar2;
                            ?? ta7Var2 = new ta7(j69Var, new j69(this, i10, i9), sa4Var.n());
                            arrayList.add(ta7Var2);
                            j69Var = ta7Var2;
                            break;
                        }
                        i10++;
                        i9 = 0;
                    }
                }
                zArr3 = zArr4;
                b0fVar = b0fVar2;
                y2aVarArr[i8] = j69Var;
                zArr2[i8] = z8;
                if (!z3) {
                    w2a w2aVar = this.P[b];
                    if (w2aVar.v() != 0 && !w2aVar.J(j2, z8)) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z3 = z6;
                }
            } else {
                zArr3 = zArr4;
                b0fVar = b0fVar2;
            }
            i8++;
            sa4VarArr2 = sa4VarArr;
            zArr4 = zArr3;
            b0fVar2 = b0fVar;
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
            d57 d57Var = this.y;
            if (d57Var.T()) {
                for (w2a w2aVar2 : this.P) {
                    w2aVar2.l();
                }
                d57Var.v();
            } else {
                boolean z9 = false;
                this.m0 = false;
                w2a[] w2aVarArr = this.P;
                int length2 = w2aVarArr.length;
                int i11 = 0;
                while (i11 < length2) {
                    w2aVarArr[i11].G(z9);
                    i11++;
                    z9 = false;
                }
            }
        } else if (z3) {
            j2 = m(j2);
            for (int i12 = 0; i12 < y2aVarArr.length; i12++) {
                y2a y2aVar2 = y2aVarArr[i12];
                if (y2aVar2 != null) {
                    zArr2[i12] = true;
                    if (y2aVar2 instanceof ta7) {
                        ta7 ta7Var3 = (ta7) y2aVar2;
                        ta7Var3.e.clear();
                        ta7Var3.h = null;
                        ta7Var3.n = -9223372036854775807L;
                        ta7Var3.r = false;
                        ta7Var3.s = false;
                        ta7Var3.d.clear();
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
    public final void h1(b9a b9aVar) {
        this.L.post(new zw8(this, b9aVar, (byte) 27));
    }

    @Override
    public final void i(nh6 nh6Var, long j, long j2, boolean z) {
        i69 i69Var = (i69) nh6Var;
        vbb vbbVar = i69Var.c;
        hh6 hh6Var = new hh6(i69Var.a, i69Var.w, j);
        hh6Var.d = vbbVar.c;
        hh6Var.e = vbbVar.d;
        hh6Var.f = j2;
        hh6Var.g = vbbVar.b;
        ih6 ih6Var = new ih6(hh6Var);
        this.d.getClass();
        this.e.o(ih6Var, 1, -1, null, 0, null, i69Var.s, this.X);
        if (!z) {
            for (w2a w2aVar : this.P) {
                w2aVar.G(false);
            }
            if (this.f0 > 0) {
                l17 l17Var = this.M;
                l17Var.getClass();
                l17Var.p(this);
            }
        }
    }

    @Override
    public final long j() {
        return u();
    }

    @Override
    public final long k(long j, c9a c9aVar) {
        d();
        if (!this.W.d()) {
            return 0L;
        }
        a9a f = this.W.f(j);
        return c9aVar.a(j, f.a.a, f.b.a);
    }

    @Override
    public final void l() {
        int f = this.d.f(this.Z);
        d57 d57Var = this.y;
        IOException iOException = (IOException) d57Var.d;
        if (iOException == null) {
            mh6 mh6Var = (mh6) d57Var.c;
            if (mh6Var != null) {
                if (f == Integer.MIN_VALUE) {
                    f = mh6Var.a;
                }
                IOException iOException2 = mh6Var.e;
                if (iOException2 != null && mh6Var.f > f) {
                    throw iOException2;
                }
            }
            if (this.m0 && !this.S) {
                throw u88.a("Loading finished before preparation is complete.", null);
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
            ta7 ta7Var = (ta7) obj;
            ta7Var.e.clear();
            ta7Var.h = null;
            ta7Var.n = -9223372036854775807L;
            ta7Var.r = false;
            ta7Var.s = false;
            ta7Var.d.clear();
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
        d57 d57Var = this.y;
        if (b != 7 && (this.m0 || d57Var.T())) {
            int length = this.P.length;
            for (int i3 = 0; i3 < length; i3++) {
                w2a w2aVar = this.P[i3];
                if (!this.O[i3].d.get()) {
                    if (this.U) {
                        w2aVar.I(w2aVar.q);
                    } else {
                        long r = w2aVar.r();
                        if (r != Long.MIN_VALUE && j <= r && (i = w2aVar.q) == 0 && z) {
                            w2aVar.I(i);
                        } else if (w2aVar.J(j, this.m0)) {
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
        if (d57Var.T()) {
            for (w2a w2aVar2 : this.P) {
                w2aVar2.l();
            }
            d57Var.v();
            return j;
        }
        d57Var.d = null;
        for (w2a w2aVar3 : this.P) {
            w2aVar3.G(false);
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

    public final long o(boolean z) {
        long j = Long.MIN_VALUE;
        for (int i = 0; i < this.P.length; i++) {
            if (!z) {
                zia ziaVar = this.V;
                ziaVar.getClass();
                if (!((boolean[]) ziaVar.d)[i]) {
                }
            }
            j = Math.max(j, this.P[i].s());
        }
        return j;
    }

    @Override
    public final lh6 o0(nh6 nh6Var, long j, long j2, IOException iOException, int i) {
        long min;
        int i2;
        lh6 lh6Var;
        b9a b9aVar;
        i69 i69Var = (i69) nh6Var;
        vbb vbbVar = i69Var.c;
        hh6 hh6Var = new hh6(i69Var.a, i69Var.w, j);
        hh6Var.d = vbbVar.c;
        hh6Var.e = vbbVar.d;
        hh6Var.f = j2;
        hh6Var.g = vbbVar.b;
        ih6 ih6Var = new ih6(hh6Var);
        String str = lbf.a;
        this.d.getClass();
        for (Throwable th = iOException; th != null; th = th.getCause()) {
            if ((th instanceof u88) || (th instanceof FileNotFoundException) || (th instanceof zo5) || (th instanceof ph6) || ((th instanceof l93) && ((l93) th).a == 2008)) {
                min = -9223372036854775807L;
                break;
            }
        }
        min = Math.min((i - 1) * 1000, 5000);
        if (min == -9223372036854775807L) {
            lh6Var = d57.H;
        } else {
            int e = e();
            if (e > this.l0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            if (!this.h0 && ((b9aVar = this.W) == null || b9aVar.h() == -9223372036854775807L)) {
                if (this.S && !C()) {
                    this.k0 = true;
                    lh6Var = d57.y;
                } else {
                    this.c0 = this.S;
                    this.i0 = 0L;
                    this.l0 = 0;
                    for (w2a w2aVar : this.P) {
                        w2aVar.G(false);
                    }
                    i69Var.h.a = 0L;
                    i69Var.s = 0L;
                    i69Var.r = true;
                    i69Var.y = false;
                }
            } else {
                this.l0 = e;
            }
            lh6Var = new lh6(i2, min);
        }
        this.e.s(ih6Var, 1, -1, null, 0, null, i69Var.s, this.X, iOException, !lh6Var.a());
        return lh6Var;
    }

    public final boolean p() {
        if (this.j0 != -9223372036854775807L) {
            return true;
        }
        return false;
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
    public final void r(l17 l17Var, long j) {
        this.M = l17Var;
        et4 et4Var = this.w;
        if (et4Var != null) {
            Z0(0, 3).g(et4Var);
            A(new dw5(-9223372036854775807L, new long[]{0}, new long[]{0}));
            z0();
            this.j0 = j;
            return;
        }
        this.I.e();
        B();
    }

    @Override
    public final b0f s() {
        d();
        return (b0f) this.V.b;
    }

    @Override
    public final boolean t(wh6 wh6Var) {
        if (!this.m0) {
            d57 d57Var = this.y;
            if (!d57Var.Q() && !this.k0) {
                if ((!this.S && this.w == null) || this.f0 != 0) {
                    boolean e = this.I.e();
                    if (!d57Var.T()) {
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
                zia ziaVar = this.V;
                if (((boolean[]) ziaVar.c)[i] && ((boolean[]) ziaVar.d)[i]) {
                    w2a w2aVar = this.P[i];
                    synchronized (w2aVar) {
                        z = w2aVar.z;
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
                    w2a[] w2aVarArr = this.P;
                    if (i >= w2aVarArr.length) {
                        break;
                    }
                    zia ziaVar = this.V;
                    if (((boolean[]) ziaVar.d)[i] && (((boolean[]) ziaVar.c)[i] || !this.T)) {
                        w2a w2aVar = w2aVarArr[i];
                        synchronized (w2aVar) {
                            if (w2aVar.x != -1) {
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
        on7 a;
        char c;
        if (!this.n0 && !this.S && this.R && this.W != null) {
            for (w2a w2aVar : this.P) {
                if (w2aVar.y() == null) {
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
                et4 y = this.P[i2].y();
                y.getClass();
                int h = xn7.h(y.t);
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
            a0f[] a0fVarArr = new a0f[length];
            boolean[] zArr = new boolean[length];
            int i4 = 0;
            while (true) {
                j = this.x;
                if (i4 >= length) {
                    break;
                }
                et4 y2 = this.P[i4].y();
                y2.getClass();
                String str = y2.t;
                boolean i5 = xn7.i(str);
                if (!i5 && !xn7.m(str)) {
                    z = false;
                } else {
                    z = true;
                }
                zArr[i4] = z;
                this.T |= z;
                boolean k = xn7.k(str);
                if (j != -9223372036854775807L && length == 1 && k) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.U = z2;
                hs5 hs5Var = this.N;
                if (hs5Var != null) {
                    int i6 = hs5Var.a;
                    if (i5 || this.Q[i4].b) {
                        on7 on7Var = y2.m;
                        if (on7Var == null) {
                            a = new on7(hs5Var);
                        } else {
                            a = on7Var.a(hs5Var);
                        }
                        dt4 a2 = y2.a();
                        a2.l = a;
                        y2 = new et4(a2);
                    }
                    if (i5 && y2.i == -1 && y2.j == -1 && i6 != -1) {
                        dt4 a3 = y2.a();
                        a3.i = i6;
                        y2 = new et4(a3);
                    }
                }
                int v = this.c.v(y2);
                dt4 a4 = y2.a();
                a4.W = v;
                et4 et4Var = new et4(a4);
                if (i4 != i3) {
                    dt4 a5 = et4Var.a();
                    a5.m = Integer.toString(i3);
                    et4Var = new et4(a5);
                }
                a0fVarArr[i4] = new a0f(Integer.toString(i4), et4Var);
                this.P[i4].K(this.a0);
                i4++;
            }
            this.V = new zia(new b0f(a0fVarArr), zArr);
            if (this.U && this.X == -9223372036854775807L) {
                this.X = j;
                this.W = new g69(this, this.W);
            }
            this.h.v(this.X, this.W, this.Y);
            this.S = true;
            l17 l17Var = this.M;
            l17Var.getClass();
            l17Var.d(this);
        }
    }

    public final void x(int i) {
        d();
        zia ziaVar = this.V;
        boolean[] zArr = (boolean[]) ziaVar.e;
        if (!zArr[i]) {
            et4 et4Var = ((b0f) ziaVar.b).a(i).d[0];
            this.e.i(xn7.h(et4Var.t), et4Var, 0, null, this.i0);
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
                for (w2a w2aVar : this.P) {
                    w2aVar.G(false);
                }
                l17 l17Var = this.M;
                l17Var.getClass();
                l17Var.p(this);
            }
        }
    }

    public final e0f z(k69 k69Var) {
        int length = this.P.length;
        for (int i = 0; i < length; i++) {
            if (k69Var.equals(this.Q[i])) {
                return this.P[i];
            }
        }
        if (this.R) {
            tgg.g("ProgressiveMediaPeriod", "Extractor added new track (id=" + k69Var.a + ") after finishing tracks.");
            return new fs3();
        }
        w2a w2aVar = new w2a(this.n, this.c, this.f);
        h69 h69Var = new h69(w2aVar);
        w2aVar.f = this;
        int i2 = length + 1;
        k69[] k69VarArr = (k69[]) Arrays.copyOf(this.Q, i2);
        k69VarArr[length] = k69Var;
        String str = lbf.a;
        this.Q = k69VarArr;
        w2a[] w2aVarArr = (w2a[]) Arrays.copyOf(this.P, i2);
        w2aVarArr[length] = w2aVar;
        this.P = w2aVarArr;
        h69[] h69VarArr = (h69[]) Arrays.copyOf(this.O, i2);
        h69VarArr[length] = h69Var;
        this.O = h69VarArr;
        return h69Var;
    }

    @Override
    public final void z0() {
        this.R = true;
        this.L.post(this.J);
    }
}
