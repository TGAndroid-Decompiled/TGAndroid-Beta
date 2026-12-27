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
public final class qd9 implements c77, of4, mn6, qn6, raa {
    public static final Map o0;
    public static final cx4 p0;
    public final ta7 H;
    public final fw2 I;
    public final kd9 J;
    public final kd9 K;
    public final Handler L;
    public b77 M;
    public ux5 N;
    public md9[] O;
    public saa[] P;
    public pd9[] Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public t5f V;
    public aha W;
    public long X;
    public boolean Y;
    public byte Z;
    public final Uri a;
    public long a0 = Long.MIN_VALUE;
    public final ec3 b;
    public boolean b0;
    public final fy3 c;
    public boolean c0;
    public final yhg d;
    public boolean d0;
    public final jr e;
    public boolean e0;
    public final cy3 f;
    public int f0;
    public final ArrayList g0;
    public final sd9 h;
    public boolean h0;
    public long i0;
    public long j0;
    public boolean k0;
    public int l0;
    public boolean m0;
    public final t63 n;
    public boolean n0;
    public final String r;
    public final long s;
    public final cx4 w;
    public final long x;
    public final ta7 y;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        o0 = DesugarCollections.unmodifiableMap(hashMap);
        bx4 bx4Var = new bx4();
        bx4Var.a = "icy";
        bx4Var.s = vt7.n("application/x-icy");
        p0 = new cx4(bx4Var);
    }

    public qd9(Uri uri, ec3 ec3Var, ta7 ta7Var, fy3 fy3Var, cy3 cy3Var, yhg yhgVar, jr jrVar, sd9 sd9Var, t63 t63Var, String str, int i, cx4 cx4Var, long j, br9 br9Var) {
        ta7 ta7Var2;
        this.a = uri;
        this.b = ec3Var;
        this.c = fy3Var;
        this.f = cy3Var;
        this.d = yhgVar;
        this.e = jrVar;
        this.h = sd9Var;
        this.n = t63Var;
        this.r = str;
        this.s = i;
        this.w = cx4Var;
        if (br9Var != null) {
            ta7Var2 = new ta7(br9Var, (byte) 5);
        } else {
            ta7Var2 = new ta7("ProgressiveMediaPeriod");
        }
        this.y = ta7Var2;
        this.H = ta7Var;
        this.x = j;
        this.I = new fw2();
        this.J = new kd9(this, (byte) 1);
        this.K = new kd9(this, (byte) 2);
        this.L = ghe.r(null);
        this.Q = new pd9[0];
        this.P = new saa[0];
        this.O = new md9[0];
        this.g0 = new ArrayList();
        this.j0 = -9223372036854775807L;
        this.Z = (byte) 1;
    }

    public final void A(aha ahaVar) {
        aha if0Var;
        boolean z;
        if (this.N == null) {
            if0Var = ahaVar;
        } else {
            if0Var = new if0(-9223372036854775807L);
        }
        this.W = if0Var;
        this.X = ahaVar.h();
        byte b = 1;
        if (!this.h0 && ahaVar.h() == -9223372036854775807L) {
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
            this.h.v(this.X, ahaVar, z);
        } else {
            w();
        }
    }

    public final void B() {
        nd9 nd9Var = new nd9(this, this.a, this.b, this.H, this, this.I);
        if (this.S) {
            i4h.q(u());
            long j = this.a0;
            if (j == Long.MIN_VALUE) {
                j = this.X;
            }
            if (j != -9223372036854775807L && this.j0 > j) {
                this.m0 = true;
                this.j0 = -9223372036854775807L;
                return;
            }
            aha ahaVar = this.W;
            ahaVar.getClass();
            long j2 = ahaVar.e(this.j0).a.b;
            long j3 = this.j0;
            nd9Var.h.a = j2;
            nd9Var.s = j3;
            nd9Var.r = true;
            nd9Var.y = false;
            for (saa saaVar : this.P) {
                saaVar.t = this.j0;
            }
            this.j0 = -9223372036854775807L;
        }
        this.l0 = j();
        this.y.B0(nd9Var, this, this.d.e(this.Z));
    }

    public final boolean C() {
        if (!this.c0 && !u()) {
            return false;
        }
        return true;
    }

    @Override
    public final z5e E0(int i, int i2) {
        return z(new pd9(i, false));
    }

    @Override
    public final void F0(aha ahaVar) {
        this.L.post(new g49(this, ahaVar, (byte) 25));
    }

    @Override
    public final void G(pn6 pn6Var, long j, long j2) {
        long j3;
        nd9 nd9Var = (nd9) pn6Var;
        if (this.X == -9223372036854775807L && this.W != null) {
            long n = n(true);
            if (n == Long.MIN_VALUE) {
                j3 = 0;
            } else {
                j3 = n + 10000;
            }
            this.X = j3;
            this.h.v(j3, this.W, this.Y);
        }
        jlb jlbVar = nd9Var.c;
        jn6 jn6Var = new jn6(nd9Var.a, nd9Var.w, j);
        jn6Var.d = jlbVar.c;
        jn6Var.e = jlbVar.d;
        jn6Var.f = j2;
        jn6Var.g = jlbVar.b;
        kn6 kn6Var = new kn6(jn6Var);
        this.d.getClass();
        this.e.r(kn6Var, 1, -1, null, 0, null, nd9Var.s, this.X);
        this.m0 = true;
        b77 b77Var = this.M;
        b77Var.getClass();
        b77Var.b0(this);
    }

    @Override
    public final nn6 N0(pn6 pn6Var, long j, long j2, IOException iOException, int i) {
        long min;
        int i2;
        nn6 nn6Var;
        aha ahaVar;
        nd9 nd9Var = (nd9) pn6Var;
        jlb jlbVar = nd9Var.c;
        jn6 jn6Var = new jn6(nd9Var.a, nd9Var.w, j);
        jn6Var.d = jlbVar.c;
        jn6Var.e = jlbVar.d;
        jn6Var.f = j2;
        jn6Var.g = jlbVar.b;
        kn6 kn6Var = new kn6(jn6Var);
        String str = ghe.a;
        this.d.getClass();
        for (Throwable th = iOException; th != null; th = th.getCause()) {
            if ((th instanceof we8) || (th instanceof FileNotFoundException) || (th instanceof mu5) || (th instanceof rn6) || ((th instanceof hc3) && ((hc3) th).a == 2008)) {
                min = -9223372036854775807L;
                break;
            }
        }
        min = Math.min((i - 1) * 1000, 5000);
        if (min == -9223372036854775807L) {
            nn6Var = ta7.H;
        } else {
            int j3 = j();
            if (j3 > this.l0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            if (!this.h0 && ((ahaVar = this.W) == null || ahaVar.h() == -9223372036854775807L)) {
                if (this.S && !C()) {
                    this.k0 = true;
                    nn6Var = ta7.y;
                } else {
                    this.c0 = this.S;
                    this.i0 = 0L;
                    this.l0 = 0;
                    for (saa saaVar : this.P) {
                        saaVar.G(false);
                    }
                    nd9Var.h.a = 0L;
                    nd9Var.s = 0L;
                    nd9Var.r = true;
                    nd9Var.y = false;
                }
            } else {
                this.l0 = j3;
            }
            nn6Var = new nn6(i2, min);
        }
        this.e.s(kn6Var, 1, -1, null, 0, null, nd9Var.s, this.X, iOException, !nn6Var.a());
        return nn6Var;
    }

    @Override
    public final void S() {
        this.R = true;
        this.L.post(this.J);
    }

    @Override
    public final void a() {
        this.L.post(this.J);
    }

    public final void b() {
        i4h.q(this.S);
        this.V.getClass();
        this.W.getClass();
    }

    @Override
    public final long c(long j) {
        this.a0 = j;
        for (saa saaVar : this.P) {
            saaVar.K(j);
        }
        return j;
    }

    @Override
    public final void d() {
        saa[] saaVarArr;
        for (saa saaVar : this.P) {
            saaVar.G(true);
            zx3 zx3Var = saaVar.h;
            if (zx3Var != null) {
                zx3Var.c(saaVar.e);
                saaVar.h = null;
                saaVar.g = null;
            }
        }
        ta7 ta7Var = this.H;
        mf4 mf4Var = (mf4) ta7Var.c;
        if (mf4Var != null) {
            mf4Var.release();
            ta7Var.c = null;
        }
        ta7Var.d = null;
    }

    @Override
    public final long e(ge4[] ge4VarArr, boolean[] zArr, uaa[] uaaVarArr, boolean[] zArr2, long j) {
        boolean z;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        boolean[] zArr3;
        w5e w5eVar;
        ge4 ge4Var;
        boolean z4;
        boolean z5;
        boolean z6;
        ge4[] ge4VarArr2 = ge4VarArr;
        long j2 = j;
        b();
        t5f t5fVar = this.V;
        w5e w5eVar2 = (w5e) t5fVar.b;
        boolean[] zArr4 = (boolean[]) t5fVar.d;
        int i = this.f0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            z = true;
            if (i3 < ge4VarArr2.length) {
                ge4 ge4Var2 = ge4VarArr2[i3];
                if (ge4Var2 != null && Objects.equals(w5eVar2.a(w5eVar2.b(ge4Var2.c())).d[0].t, "application/x-itut-t35")) {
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
            int length = ge4VarArr2.length;
            arrayList = this.g0;
            if (i4 >= length) {
                break;
            }
            uaa uaaVar = uaaVarArr[i4];
            if (uaaVar != null && (ge4VarArr2[i4] == null || !zArr[i4] || (z2 && (uaaVar instanceof lg7)))) {
                if (uaaVar instanceof lg7) {
                    lg7 lg7Var = (lg7) uaaVar;
                    arrayList.remove(lg7Var);
                    int i5 = lg7Var.a.a;
                    i4h.q(zArr4[i5]);
                    this.f0--;
                    zArr4[i5] = false;
                    int i6 = lg7Var.b.a;
                    i4h.q(zArr4[i6]);
                    this.f0--;
                    zArr4[i6] = false;
                } else {
                    int i7 = ((od9) uaaVar).a;
                    i4h.q(zArr4[i7]);
                    this.f0--;
                    zArr4[i7] = false;
                }
                uaaVarArr[i4] = null;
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
        while (i8 < ge4VarArr2.length) {
            if (uaaVarArr[i8] == null && (ge4Var = ge4VarArr2[i8]) != null) {
                if (ge4Var.length() == z) {
                    z4 = z;
                } else {
                    z4 = i2;
                }
                i4h.q(z4);
                if (ge4Var.j(i2) == 0) {
                    z5 = z;
                } else {
                    z5 = i2;
                }
                i4h.q(z5);
                int b = w5eVar2.b(ge4Var.c());
                i4h.q(!zArr4[b]);
                boolean z8 = z;
                this.f0++;
                zArr4[b] = z8;
                z7 |= ge4Var.n().z;
                int i9 = i2;
                od9 od9Var = new od9(this, b, ge4Var.n().z);
                if (Build.VERSION.SDK_INT >= 37 && !z2 && vt7.m(ge4Var.n().t)) {
                    int i10 = i9;
                    while (i10 < w5eVar2.a) {
                        if (ap2.f(w5eVar2.a(i10).d[i9])) {
                            i4h.q(!zArr4[i10]);
                            this.f0++;
                            zArr4[i10] = z8;
                            zArr3 = zArr4;
                            w5eVar = w5eVar2;
                            ?? lg7Var2 = new lg7(od9Var, new od9(this, i10, i9), ge4Var.n());
                            arrayList.add(lg7Var2);
                            od9Var = lg7Var2;
                            break;
                        }
                        i10++;
                        i9 = 0;
                    }
                }
                zArr3 = zArr4;
                w5eVar = w5eVar2;
                uaaVarArr[i8] = od9Var;
                zArr2[i8] = z8;
                if (!z3) {
                    saa saaVar = this.P[b];
                    if (saaVar.v() != 0 && !saaVar.J(j2, z8)) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z3 = z6;
                }
            } else {
                zArr3 = zArr4;
                w5eVar = w5eVar2;
            }
            i8++;
            ge4VarArr2 = ge4VarArr;
            zArr4 = zArr3;
            w5eVar2 = w5eVar;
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
            ta7 ta7Var = this.y;
            if (ta7Var.b0()) {
                for (saa saaVar2 : this.P) {
                    saaVar2.l();
                }
                ta7Var.r();
            } else {
                boolean z9 = false;
                this.m0 = false;
                saa[] saaVarArr = this.P;
                int length2 = saaVarArr.length;
                int i11 = 0;
                while (i11 < length2) {
                    saaVarArr[i11].G(z9);
                    i11++;
                    z9 = false;
                }
            }
        } else if (z3) {
            j2 = l(j2);
            for (int i12 = 0; i12 < uaaVarArr.length; i12++) {
                uaa uaaVar2 = uaaVarArr[i12];
                if (uaaVar2 != null) {
                    zArr2[i12] = true;
                    if (uaaVar2 instanceof lg7) {
                        lg7 lg7Var3 = (lg7) uaaVar2;
                        lg7Var3.e.clear();
                        lg7Var3.h = null;
                        lg7Var3.n = -9223372036854775807L;
                        lg7Var3.r = false;
                        lg7Var3.s = false;
                        lg7Var3.d.clear();
                    }
                }
            }
        }
        this.b0 = true;
        return j2;
    }

    @Override
    public final boolean f() {
        boolean z;
        if (!this.m0 && this.y.b0()) {
            fw2 fw2Var = this.I;
            synchronized (fw2Var) {
                z = fw2Var.b;
            }
            if (z) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void g() {
        this.e0 = true;
    }

    @Override
    public final long h() {
        return t();
    }

    @Override
    public final long i(long j, bha bhaVar) {
        b();
        if (!this.W.c()) {
            return 0L;
        }
        zga e = this.W.e(j);
        return bhaVar.a(j, e.a.a, e.b.a);
    }

    public final int j() {
        int i = 0;
        for (saa saaVar : this.P) {
            i += saaVar.z();
        }
        return i;
    }

    @Override
    public final void k() {
        int e = this.d.e(this.Z);
        ta7 ta7Var = this.y;
        IOException iOException = (IOException) ta7Var.d;
        if (iOException == null) {
            on6 on6Var = (on6) ta7Var.c;
            if (on6Var != null) {
                if (e == Integer.MIN_VALUE) {
                    e = on6Var.a;
                }
                IOException iOException2 = on6Var.e;
                if (iOException2 != null && on6Var.f > e) {
                    throw iOException2;
                }
            }
            if (this.m0 && !this.S) {
                throw we8.a("Loading finished before preparation is complete.", null);
            }
            return;
        }
        throw iOException;
    }

    @Override
    public final long l(long j) {
        boolean z;
        int i;
        ArrayList arrayList = this.g0;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            lg7 lg7Var = (lg7) obj;
            lg7Var.e.clear();
            lg7Var.h = null;
            lg7Var.n = -9223372036854775807L;
            lg7Var.r = false;
            lg7Var.s = false;
            lg7Var.d.clear();
        }
        b();
        boolean[] zArr = (boolean[]) this.V.c;
        if (!this.W.c()) {
            j = 0;
        }
        this.c0 = false;
        if (this.i0 == j) {
            z = true;
        } else {
            z = false;
        }
        this.i0 = j;
        if (u()) {
            this.j0 = j;
            return j;
        }
        byte b = this.Z;
        ta7 ta7Var = this.y;
        if (b != 7 && (this.m0 || ta7Var.b0())) {
            int length = this.P.length;
            for (int i3 = 0; i3 < length; i3++) {
                saa saaVar = this.P[i3];
                if (!this.O[i3].d.get()) {
                    if (this.U) {
                        saaVar.I(saaVar.q);
                    } else {
                        long r = saaVar.r();
                        if (r != Long.MIN_VALUE && j <= r && (i = saaVar.q) == 0 && z) {
                            saaVar.I(i);
                        } else if (saaVar.J(j, this.m0)) {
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
        if (ta7Var.b0()) {
            for (saa saaVar2 : this.P) {
                saaVar2.l();
            }
            ta7Var.r();
            return j;
        }
        ta7Var.d = null;
        for (saa saaVar3 : this.P) {
            saaVar3.G(false);
        }
        return j;
    }

    @Override
    public final void m(long j) {
        if (!this.U) {
            b();
            if (!u()) {
                boolean[] zArr = (boolean[]) this.V.d;
                int length = this.P.length;
                for (int i = 0; i < length; i++) {
                    this.P[i].k(j, zArr[i]);
                }
            }
        }
    }

    public final long n(boolean z) {
        long j = Long.MIN_VALUE;
        for (int i = 0; i < this.P.length; i++) {
            if (!z) {
                t5f t5fVar = this.V;
                t5fVar.getClass();
                if (!((boolean[]) t5fVar.d)[i]) {
                }
            }
            j = Math.max(j, this.P[i].s());
        }
        return j;
    }

    @Override
    public final long o() {
        if (!this.e0 && this.d0) {
            this.d0 = false;
            return this.i0;
        } else if (this.c0) {
            if (this.m0 || j() > this.l0) {
                this.c0 = false;
                return this.i0;
            }
            return -9223372036854775807L;
        } else {
            return -9223372036854775807L;
        }
    }

    @Override
    public final void p(pn6 pn6Var, long j, long j2, boolean z) {
        nd9 nd9Var = (nd9) pn6Var;
        jlb jlbVar = nd9Var.c;
        jn6 jn6Var = new jn6(nd9Var.a, nd9Var.w, j);
        jn6Var.d = jlbVar.c;
        jn6Var.e = jlbVar.d;
        jn6Var.f = j2;
        jn6Var.g = jlbVar.b;
        kn6 kn6Var = new kn6(jn6Var);
        this.d.getClass();
        this.e.p(kn6Var, 1, -1, null, 0, null, nd9Var.s, this.X);
        if (!z) {
            for (saa saaVar : this.P) {
                saaVar.G(false);
            }
            if (this.f0 > 0) {
                b77 b77Var = this.M;
                b77Var.getClass();
                b77Var.b0(this);
            }
        }
    }

    @Override
    public final void q(b77 b77Var, long j) {
        this.M = b77Var;
        cx4 cx4Var = this.w;
        if (cx4Var != null) {
            E0(0, 3).g(cx4Var);
            A(new r16(-9223372036854775807L, new long[]{0}, new long[]{0}));
            S();
            this.j0 = j;
            return;
        }
        this.I.e();
        B();
    }

    @Override
    public final w5e r() {
        b();
        return (w5e) this.V.b;
    }

    @Override
    public final boolean s(yn6 yn6Var) {
        if (!this.m0) {
            ta7 ta7Var = this.y;
            if (!ta7Var.X() && !this.k0) {
                if ((!this.S && this.w == null) || this.f0 != 0) {
                    boolean e = this.I.e();
                    if (!ta7Var.b0()) {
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
    public final long t() {
        long j;
        boolean z;
        b();
        if (this.m0 || this.f0 == 0) {
            return Long.MIN_VALUE;
        }
        if (u()) {
            return this.j0;
        }
        if (this.T) {
            int length = this.P.length;
            j = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                t5f t5fVar = this.V;
                if (((boolean[]) t5fVar.c)[i] && ((boolean[]) t5fVar.d)[i]) {
                    saa saaVar = this.P[i];
                    synchronized (saaVar) {
                        z = saaVar.z;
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
            j = n(false);
        }
        if (j == Long.MIN_VALUE) {
            return this.i0;
        }
        return j;
    }

    public final boolean u() {
        if (this.j0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    @Override
    public final void v(long j) {
        boolean z;
        if (this.f0 > 0 && !u()) {
            boolean z2 = false;
            if (this.a0 != Long.MIN_VALUE) {
                b();
                boolean z3 = true;
                int i = 0;
                while (true) {
                    saa[] saaVarArr = this.P;
                    if (i >= saaVarArr.length) {
                        break;
                    }
                    t5f t5fVar = this.V;
                    if (((boolean[]) t5fVar.d)[i] && (((boolean[]) t5fVar.c)[i] || !this.T)) {
                        saa saaVar = saaVarArr[i];
                        synchronized (saaVar) {
                            if (saaVar.x != -1) {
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
        mt7 a;
        char c;
        if (!this.n0 && !this.S && this.R && this.W != null) {
            for (saa saaVar : this.P) {
                if (saaVar.y() == null) {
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
                cx4 y = this.P[i2].y();
                y.getClass();
                int h = vt7.h(y.t);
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
            v5e[] v5eVarArr = new v5e[length];
            boolean[] zArr = new boolean[length];
            int i4 = 0;
            while (true) {
                j = this.x;
                if (i4 >= length) {
                    break;
                }
                cx4 y2 = this.P[i4].y();
                y2.getClass();
                String str = y2.t;
                boolean i5 = vt7.i(str);
                if (!i5 && !vt7.m(str)) {
                    z = false;
                } else {
                    z = true;
                }
                zArr[i4] = z;
                this.T |= z;
                boolean k = vt7.k(str);
                if (j != -9223372036854775807L && length == 1 && k) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.U = z2;
                ux5 ux5Var = this.N;
                if (ux5Var != null) {
                    int i6 = ux5Var.a;
                    if (i5 || this.Q[i4].b) {
                        mt7 mt7Var = y2.m;
                        if (mt7Var == null) {
                            a = new mt7(ux5Var);
                        } else {
                            a = mt7Var.a(ux5Var);
                        }
                        bx4 a2 = y2.a();
                        a2.l = a;
                        y2 = new cx4(a2);
                    }
                    if (i5 && y2.i == -1 && y2.j == -1 && i6 != -1) {
                        bx4 a3 = y2.a();
                        a3.i = i6;
                        y2 = new cx4(a3);
                    }
                }
                int C0 = this.c.C0(y2);
                bx4 a4 = y2.a();
                a4.W = C0;
                cx4 cx4Var = new cx4(a4);
                if (i4 != i3) {
                    bx4 a5 = cx4Var.a();
                    a5.m = Integer.toString(i3);
                    cx4Var = new cx4(a5);
                }
                v5eVarArr[i4] = new v5e(Integer.toString(i4), cx4Var);
                this.P[i4].K(this.a0);
                i4++;
            }
            this.V = new t5f(new w5e(v5eVarArr), zArr);
            if (this.U && this.X == -9223372036854775807L) {
                this.X = j;
                this.W = new ld9(this, this.W);
            }
            this.h.v(this.X, this.W, this.Y);
            this.S = true;
            b77 b77Var = this.M;
            b77Var.getClass();
            b77Var.w(this);
        }
    }

    @Override
    public final void w0(pn6 pn6Var, long j, long j2, int i) {
        nd9 nd9Var = (nd9) pn6Var;
        jlb jlbVar = nd9Var.c;
        jn6 jn6Var = new jn6(nd9Var.a, nd9Var.w, j);
        if (i != 0) {
            jn6Var.d = jlbVar.c;
            jn6Var.e = jlbVar.d;
            jn6Var.f = j2;
            jn6Var.g = jlbVar.b;
        }
        this.e.v(new kn6(jn6Var), 1, -1, null, 0, null, nd9Var.s, this.X, i);
    }

    public final void x(int i) {
        b();
        t5f t5fVar = this.V;
        boolean[] zArr = (boolean[]) t5fVar.e;
        if (!zArr[i]) {
            cx4 cx4Var = ((w5e) t5fVar.b).a(i).d[0];
            this.e.j(vt7.h(cx4Var.t), cx4Var, 0, null, this.i0);
            zArr[i] = true;
        }
    }

    public final void y(int i) {
        b();
        if (this.k0) {
            if ((!this.T || ((boolean[]) this.V.c)[i]) && !this.P[i].A(false)) {
                this.j0 = 0L;
                this.k0 = false;
                this.c0 = true;
                this.i0 = 0L;
                this.l0 = 0;
                for (saa saaVar : this.P) {
                    saaVar.G(false);
                }
                b77 b77Var = this.M;
                b77Var.getClass();
                b77Var.b0(this);
            }
        }
    }

    public final z5e z(pd9 pd9Var) {
        int length = this.P.length;
        for (int i = 0; i < length; i++) {
            if (pd9Var.equals(this.Q[i])) {
                return this.P[i];
            }
        }
        if (this.R) {
            rmf.g("ProgressiveMediaPeriod", "Extractor added new track (id=" + pd9Var.a + ") after finishing tracks.");
            return new fv3();
        }
        saa saaVar = new saa(this.n, this.c, this.f);
        md9 md9Var = new md9(saaVar);
        saaVar.f = this;
        int i2 = length + 1;
        pd9[] pd9VarArr = (pd9[]) Arrays.copyOf(this.Q, i2);
        pd9VarArr[length] = pd9Var;
        String str = ghe.a;
        this.Q = pd9VarArr;
        saa[] saaVarArr = (saa[]) Arrays.copyOf(this.P, i2);
        saaVarArr[length] = saaVar;
        this.P = saaVarArr;
        md9[] md9VarArr = (md9[]) Arrays.copyOf(this.O, i2);
        md9VarArr[length] = md9Var;
        this.O = md9VarArr;
        return md9Var;
    }
}
