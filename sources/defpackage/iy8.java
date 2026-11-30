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
public final class iy8 implements bv6, p84, pb6, tb6, gv9 {
    public static final Map l0;
    public static final ip4 m0;
    public final vy6 E;
    public final xr2 F;
    public final cy8 G;
    public final cy8 H;
    public final Handler I;
    public av6 J;
    public qm5 K;
    public ey8[] L;
    public hv9[] M;
    public hy8[] N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public hba S;
    public k1a T;
    public long U;
    public boolean V;
    public byte W;
    public final long X = Long.MIN_VALUE;
    public boolean Y;
    public boolean Z;
    public final Uri a;
    public boolean a0;
    public final q73 b;
    public boolean b0;
    public final zr3 c;
    public int c0;
    public final w9f d;
    public final ArrayList d0;
    public final kp e;
    public boolean e0;
    public final wr3 f;
    public long f0;
    public long g0;
    public final ky8 h;
    public boolean h0;
    public int i0;
    public boolean j0;
    public boolean k0;
    public final vy6 n;
    public final String r;
    public final long s;
    public final ip4 w;
    public final long x;
    public final vy6 y;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        l0 = DesugarCollections.unmodifiableMap(hashMap);
        hp4 hp4Var = new hp4();
        hp4Var.a = "icy";
        hp4Var.s = lh7.n("application/x-icy");
        m0 = new ip4(hp4Var);
    }

    public iy8(Uri uri, q73 q73Var, vy6 vy6Var, zr3 zr3Var, wr3 wr3Var, w9f w9fVar, kp kpVar, ky8 ky8Var, vy6 vy6Var2, String str, int i, ip4 ip4Var, long j, zb9 zb9Var) {
        vy6 vy6Var3;
        this.a = uri;
        this.b = q73Var;
        this.c = zr3Var;
        this.f = wr3Var;
        this.d = w9fVar;
        this.e = kpVar;
        this.h = ky8Var;
        this.n = vy6Var2;
        this.r = str;
        this.s = i;
        this.w = ip4Var;
        if (zb9Var != null) {
            vy6Var3 = new vy6(zb9Var, (byte) 5);
        } else {
            vy6Var3 = new vy6("ProgressiveMediaPeriod");
        }
        this.y = vy6Var3;
        this.E = vy6Var;
        this.x = j;
        this.F = new xr2();
        this.G = new cy8(this, (byte) 1);
        this.H = new cy8(this, (byte) 2);
        this.I = xec.q(null);
        this.N = new hy8[0];
        this.M = new hv9[0];
        this.L = new ey8[0];
        this.d0 = new ArrayList();
        this.g0 = -9223372036854775807L;
        this.W = (byte) 1;
    }

    public final void A() {
        fy8 fy8Var = new fy8(this, this.a, this.b, this.E, this, this.F);
        if (this.P) {
            yye.p(o());
            long j = this.X;
            if (j == Long.MIN_VALUE) {
                j = this.U;
            }
            if (j != -9223372036854775807L && this.g0 > j) {
                this.j0 = true;
                this.g0 = -9223372036854775807L;
                return;
            }
            k1a k1aVar = this.T;
            k1aVar.getClass();
            long j2 = k1aVar.e(this.g0).a.b;
            long j3 = this.g0;
            fy8Var.h.a = j2;
            fy8Var.s = j3;
            fy8Var.r = true;
            fy8Var.y = false;
            for (hv9 hv9Var : this.M) {
                hv9Var.t = this.g0;
            }
            this.g0 = -9223372036854775807L;
        }
        this.i0 = i();
        this.y.w0(fy8Var, this, this.d.v3(this.W));
    }

    public final boolean B() {
        if (!this.Z && !o()) {
            return false;
        }
        return true;
    }

    @Override
    public final void D() {
        this.O = true;
        this.I.post(this.G);
    }

    @Override
    public final void R0(sb6 sb6Var, long j, long j2, int i) {
        fy8 fy8Var = (fy8) sb6Var;
        p4b p4bVar = fy8Var.c;
        mb6 mb6Var = new mb6(fy8Var.a, fy8Var.w, j);
        if (i != 0) {
            mb6Var.d = p4bVar.c;
            mb6Var.e = p4bVar.d;
            mb6Var.f = j2;
            mb6Var.g = p4bVar.b;
        }
        this.e.v(new nb6(mb6Var), 1, -1, null, 0, null, fy8Var.s, this.U, i);
    }

    @Override
    public final void a() {
        this.I.post(this.G);
    }

    @Override
    public final void b() {
        hv9[] hv9VarArr;
        for (hv9 hv9Var : this.M) {
            hv9Var.G(true);
            tr3 tr3Var = hv9Var.h;
            if (tr3Var != null) {
                tr3Var.c(hv9Var.e);
                hv9Var.h = null;
                hv9Var.g = null;
            }
        }
        vy6 vy6Var = this.E;
        n84 n84Var = (n84) vy6Var.c;
        if (n84Var != null) {
            n84Var.release();
            vy6Var.c = null;
        }
        vy6Var.d = null;
    }

    @Override
    public final long c(n74[] n74VarArr, boolean[] zArr, jv9[] jv9VarArr, boolean[] zArr2, long j) {
        boolean z;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        boolean[] zArr3;
        l4c l4cVar;
        n74 n74Var;
        boolean z4;
        boolean z5;
        boolean z6;
        n74[] n74VarArr2 = n74VarArr;
        long j2 = j;
        g();
        hba hbaVar = this.S;
        l4c l4cVar2 = (l4c) hbaVar.a;
        boolean[] zArr4 = (boolean[]) hbaVar.c;
        int i = this.c0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            z = true;
            if (i3 < n74VarArr2.length) {
                n74 n74Var2 = n74VarArr2[i3];
                if (n74Var2 != null && Objects.equals(l4cVar2.a(l4cVar2.b(n74Var2.c())).d[0].t, "application/x-itut-t35")) {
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
            int length = n74VarArr2.length;
            arrayList = this.d0;
            if (i4 >= length) {
                break;
            }
            jv9 jv9Var = jv9VarArr[i4];
            if (jv9Var != null && (n74VarArr2[i4] == null || !zArr[i4] || (z2 && (jv9Var instanceof n47)))) {
                if (jv9Var instanceof n47) {
                    n47 n47Var = (n47) jv9Var;
                    arrayList.remove(n47Var);
                    int i5 = n47Var.a.a;
                    yye.p(zArr4[i5]);
                    this.c0--;
                    zArr4[i5] = false;
                    int i6 = n47Var.b.a;
                    yye.p(zArr4[i6]);
                    this.c0--;
                    zArr4[i6] = false;
                } else {
                    int i7 = ((gy8) jv9Var).a;
                    yye.p(zArr4[i7]);
                    this.c0--;
                    zArr4[i7] = false;
                }
                jv9VarArr[i4] = null;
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
        while (i8 < n74VarArr2.length) {
            if (jv9VarArr[i8] == null && (n74Var = n74VarArr2[i8]) != null) {
                if (n74Var.length() == z) {
                    z4 = z;
                } else {
                    z4 = i2;
                }
                yye.p(z4);
                if (n74Var.j(i2) == 0) {
                    z5 = z;
                } else {
                    z5 = i2;
                }
                yye.p(z5);
                int b = l4cVar2.b(n74Var.c());
                yye.p(!zArr4[b]);
                boolean z8 = z;
                this.c0++;
                zArr4[b] = z8;
                z7 |= n74Var.n().z;
                int i9 = i2;
                gy8 gy8Var = new gy8(this, b, n74Var.n().z);
                if (Build.VERSION.SDK_INT >= 37 && !z2 && lh7.m(n74Var.n().t)) {
                    int i10 = i9;
                    while (i10 < l4cVar2.a) {
                        if (al2.e(l4cVar2.a(i10).d[i9])) {
                            yye.p(!zArr4[i10]);
                            this.c0++;
                            zArr4[i10] = z8;
                            zArr3 = zArr4;
                            l4cVar = l4cVar2;
                            ?? n47Var2 = new n47(gy8Var, new gy8(this, i10, i9), n74Var.n());
                            arrayList.add(n47Var2);
                            gy8Var = n47Var2;
                            break;
                        }
                        i10++;
                        i9 = 0;
                    }
                }
                zArr3 = zArr4;
                l4cVar = l4cVar2;
                jv9VarArr[i8] = gy8Var;
                zArr2[i8] = z8;
                if (!z3) {
                    hv9 hv9Var = this.M[b];
                    if (hv9Var.v() != 0 && !hv9Var.J(j2, z8)) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z3 = z6;
                }
            } else {
                zArr3 = zArr4;
                l4cVar = l4cVar2;
            }
            i8++;
            n74VarArr2 = n74VarArr;
            zArr4 = zArr3;
            l4cVar2 = l4cVar;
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
            vy6 vy6Var = this.y;
            if (vy6Var.Z()) {
                for (hv9 hv9Var2 : this.M) {
                    hv9Var2.l();
                }
                vy6Var.u();
            } else {
                boolean z9 = false;
                this.j0 = false;
                hv9[] hv9VarArr = this.M;
                int length2 = hv9VarArr.length;
                int i11 = 0;
                while (i11 < length2) {
                    hv9VarArr[i11].G(z9);
                    i11++;
                    z9 = false;
                }
            }
        } else if (z3) {
            j2 = m(j2);
            for (int i12 = 0; i12 < jv9VarArr.length; i12++) {
                jv9 jv9Var2 = jv9VarArr[i12];
                if (jv9Var2 != null) {
                    zArr2[i12] = true;
                    if (jv9Var2 instanceof n47) {
                        n47 n47Var3 = (n47) jv9Var2;
                        n47Var3.e.clear();
                        n47Var3.h = null;
                        n47Var3.n = -9223372036854775807L;
                        n47Var3.r = false;
                        n47Var3.s = false;
                        n47Var3.d.clear();
                    }
                }
            }
        }
        this.Y = true;
        return j2;
    }

    @Override
    public final qb6 c2(sb6 sb6Var, long j, long j2, IOException iOException, int i) {
        long min;
        int i2;
        qb6 qb6Var;
        k1a k1aVar;
        fy8 fy8Var = (fy8) sb6Var;
        p4b p4bVar = fy8Var.c;
        mb6 mb6Var = new mb6(fy8Var.a, fy8Var.w, j);
        mb6Var.d = p4bVar.c;
        mb6Var.e = p4bVar.d;
        mb6Var.f = j2;
        mb6Var.g = p4bVar.b;
        nb6 nb6Var = new nb6(mb6Var);
        String str = xec.a;
        this.d.getClass();
        for (Throwable th = iOException; th != null; th = th.getCause()) {
            if ((th instanceof e08) || (th instanceof FileNotFoundException) || (th instanceof jj5) || (th instanceof ub6) || ((th instanceof t73) && ((t73) th).a == 2008)) {
                min = -9223372036854775807L;
                break;
            }
        }
        min = Math.min((i - 1) * 1000, 5000);
        if (min == -9223372036854775807L) {
            qb6Var = vy6.E;
        } else {
            int i3 = i();
            if (i3 > this.i0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            if (!this.e0 && ((k1aVar = this.T) == null || k1aVar.h() == -9223372036854775807L)) {
                if (this.P && !B()) {
                    this.h0 = true;
                    qb6Var = vy6.y;
                } else {
                    this.Z = this.P;
                    this.f0 = 0L;
                    this.i0 = 0;
                    for (hv9 hv9Var : this.M) {
                        hv9Var.G(false);
                    }
                    fy8Var.h.a = 0L;
                    fy8Var.s = 0L;
                    fy8Var.r = true;
                    fy8Var.y = false;
                }
            } else {
                this.i0 = i3;
            }
            qb6Var = new qb6(i2, min);
        }
        this.e.r(nb6Var, 1, -1, null, 0, null, fy8Var.s, this.U, iOException, !qb6Var.a());
        return qb6Var;
    }

    @Override
    public final void d() {
        this.b0 = true;
    }

    @Override
    public final boolean e() {
        boolean z;
        if (!this.j0 && this.y.Z()) {
            xr2 xr2Var = this.F;
            synchronized (xr2Var) {
                z = xr2Var.b;
            }
            if (z) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final o4c e0(int i, int i2) {
        return y(new hy8(i, false));
    }

    @Override
    public final void f(sb6 sb6Var, long j, long j2, boolean z) {
        fy8 fy8Var = (fy8) sb6Var;
        p4b p4bVar = fy8Var.c;
        mb6 mb6Var = new mb6(fy8Var.a, fy8Var.w, j);
        mb6Var.d = p4bVar.c;
        mb6Var.e = p4bVar.d;
        mb6Var.f = j2;
        mb6Var.g = p4bVar.b;
        nb6 nb6Var = new nb6(mb6Var);
        this.d.getClass();
        this.e.o(nb6Var, 1, -1, null, 0, null, fy8Var.s, this.U);
        if (!z) {
            for (hv9 hv9Var : this.M) {
                hv9Var.G(false);
            }
            if (this.c0 > 0) {
                av6 av6Var = this.J;
                av6Var.getClass();
                av6Var.f(this);
            }
        }
    }

    @Override
    public final void f0(sb6 sb6Var, long j, long j2) {
        long j3;
        fy8 fy8Var = (fy8) sb6Var;
        if (this.U == -9223372036854775807L && this.T != null) {
            long k = k(true);
            if (k == Long.MIN_VALUE) {
                j3 = 0;
            } else {
                j3 = k + 10000;
            }
            this.U = j3;
            this.h.v(j3, this.T, this.V);
        }
        p4b p4bVar = fy8Var.c;
        mb6 mb6Var = new mb6(fy8Var.a, fy8Var.w, j);
        mb6Var.d = p4bVar.c;
        mb6Var.e = p4bVar.d;
        mb6Var.f = j2;
        mb6Var.g = p4bVar.b;
        nb6 nb6Var = new nb6(mb6Var);
        this.d.getClass();
        this.e.q(nb6Var, 1, -1, null, 0, null, fy8Var.s, this.U);
        this.j0 = true;
        av6 av6Var = this.J;
        av6Var.getClass();
        av6Var.f(this);
    }

    public final void g() {
        yye.p(this.P);
        this.S.getClass();
        this.T.getClass();
    }

    @Override
    public final long h() {
        return t();
    }

    public final int i() {
        int i = 0;
        for (hv9 hv9Var : this.M) {
            i += hv9Var.z();
        }
        return i;
    }

    @Override
    public final long j(long j, l1a l1aVar) {
        g();
        if (!this.T.c()) {
            return 0L;
        }
        j1a e = this.T.e(j);
        return l1aVar.a(j, e.a.a, e.b.a);
    }

    public final long k(boolean z) {
        long j = Long.MIN_VALUE;
        for (int i = 0; i < this.M.length; i++) {
            if (!z) {
                hba hbaVar = this.S;
                hbaVar.getClass();
                if (!((boolean[]) hbaVar.c)[i]) {
                }
            }
            j = Math.max(j, this.M[i].s());
        }
        return j;
    }

    @Override
    public final void l() {
        int v3 = this.d.v3(this.W);
        vy6 vy6Var = this.y;
        IOException iOException = (IOException) vy6Var.d;
        if (iOException == null) {
            rb6 rb6Var = (rb6) vy6Var.c;
            if (rb6Var != null) {
                if (v3 == Integer.MIN_VALUE) {
                    v3 = rb6Var.a;
                }
                IOException iOException2 = rb6Var.e;
                if (iOException2 != null && rb6Var.f > v3) {
                    throw iOException2;
                }
            }
            if (this.j0 && !this.P) {
                throw e08.a("Loading finished before preparation is complete.", null);
            }
            return;
        }
        throw iOException;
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
            n47 n47Var = (n47) obj;
            n47Var.e.clear();
            n47Var.h = null;
            n47Var.n = -9223372036854775807L;
            n47Var.r = false;
            n47Var.s = false;
            n47Var.d.clear();
        }
        g();
        boolean[] zArr = (boolean[]) this.S.b;
        if (!this.T.c()) {
            j = 0;
        }
        this.Z = false;
        if (this.f0 == j) {
            z = true;
        } else {
            z = false;
        }
        this.f0 = j;
        if (o()) {
            this.g0 = j;
            return j;
        }
        byte b = this.W;
        vy6 vy6Var = this.y;
        if (b != 7 && (this.j0 || vy6Var.Z())) {
            int length = this.M.length;
            for (int i3 = 0; i3 < length; i3++) {
                hv9 hv9Var = this.M[i3];
                if (!this.L[i3].d.get()) {
                    if (this.R) {
                        hv9Var.I(hv9Var.q);
                    } else {
                        long r = hv9Var.r();
                        if (r != Long.MIN_VALUE && j <= r && (i = hv9Var.q) == 0 && z) {
                            hv9Var.I(i);
                        } else if (hv9Var.J(j, this.j0)) {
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
        if (vy6Var.Z()) {
            for (hv9 hv9Var2 : this.M) {
                hv9Var2.l();
            }
            vy6Var.u();
            return j;
        }
        vy6Var.d = null;
        for (hv9 hv9Var3 : this.M) {
            hv9Var3.G(false);
        }
        return j;
    }

    @Override
    public final void m0(k1a k1aVar) {
        this.I.post(new wp8(this, k1aVar, (byte) 22));
    }

    @Override
    public final void n(long j) {
        if (!this.R) {
            g();
            if (!o()) {
                boolean[] zArr = (boolean[]) this.S.c;
                int length = this.M.length;
                for (int i = 0; i < length; i++) {
                    this.M[i].k(j, zArr[i]);
                }
            }
        }
    }

    public final boolean o() {
        if (this.g0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    @Override
    public final long p() {
        if (!this.b0 && this.a0) {
            this.a0 = false;
            return this.f0;
        } else if (this.Z) {
            if (this.j0 || i() > this.i0) {
                this.Z = false;
                return this.f0;
            }
            return -9223372036854775807L;
        } else {
            return -9223372036854775807L;
        }
    }

    @Override
    public final void q(av6 av6Var, long j) {
        this.J = av6Var;
        ip4 ip4Var = this.w;
        if (ip4Var != null) {
            e0(0, 3).g(ip4Var);
            z(new kq5(-9223372036854775807L, new long[]{0}, new long[]{0}));
            D();
            this.g0 = j;
            return;
        }
        this.F.e();
        A();
    }

    @Override
    public final l4c r() {
        g();
        return (l4c) this.S.a;
    }

    @Override
    public final boolean s(bc6 bc6Var) {
        if (!this.j0) {
            vy6 vy6Var = this.y;
            if (!vy6Var.U() && !this.h0) {
                if ((!this.P && this.w == null) || this.c0 != 0) {
                    boolean e = this.F.e();
                    if (!vy6Var.Z()) {
                        A();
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
        g();
        if (this.j0 || this.c0 == 0) {
            return Long.MIN_VALUE;
        }
        if (o()) {
            return this.g0;
        }
        if (this.Q) {
            int length = this.M.length;
            j = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                hba hbaVar = this.S;
                if (((boolean[]) hbaVar.b)[i] && ((boolean[]) hbaVar.c)[i]) {
                    hv9 hv9Var = this.M[i];
                    synchronized (hv9Var) {
                        z = hv9Var.z;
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
            j = k(false);
        }
        if (j == Long.MIN_VALUE) {
            return this.f0;
        }
        return j;
    }

    @Override
    public final void u(long j) {
        boolean z;
        if (this.c0 > 0 && !o()) {
            boolean z2 = false;
            if (this.X != Long.MIN_VALUE) {
                g();
                boolean z3 = true;
                int i = 0;
                while (true) {
                    hv9[] hv9VarArr = this.M;
                    if (i >= hv9VarArr.length) {
                        break;
                    }
                    hba hbaVar = this.S;
                    if (((boolean[]) hbaVar.c)[i] && (((boolean[]) hbaVar.b)[i] || !this.Q)) {
                        hv9 hv9Var = hv9VarArr[i];
                        synchronized (hv9Var) {
                            if (hv9Var.x != -1) {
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

    public final void v() {
        boolean z;
        boolean z2;
        ch7 a;
        char c;
        long j = this.x;
        if (!this.k0 && !this.P && this.O && this.T != null) {
            boolean z3 = false;
            for (hv9 hv9Var : this.M) {
                if (hv9Var.y() == null) {
                    return;
                }
            }
            xr2 xr2Var = this.F;
            synchronized (xr2Var) {
                xr2Var.b = false;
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
                ip4 y = this.M[i2].y();
                y.getClass();
                int h = lh7.h(y.t);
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
            k4c[] k4cVarArr = new k4c[length];
            boolean[] zArr = new boolean[length];
            int i4 = 0;
            while (i4 < length) {
                ip4 y2 = this.M[i4].y();
                y2.getClass();
                String str = y2.t;
                boolean i5 = lh7.i(str);
                if (!i5 && !lh7.m(str)) {
                    z = z3;
                } else {
                    z = true;
                }
                zArr[i4] = z;
                boolean z4 = z3;
                this.Q |= z;
                boolean k = lh7.k(str);
                if (j != -9223372036854775807L && length == 1 && k) {
                    z2 = true;
                } else {
                    z2 = z4 ? 1 : 0;
                }
                this.R = z2;
                qm5 qm5Var = this.K;
                if (qm5Var != null) {
                    int i6 = qm5Var.a;
                    if (i5 || this.N[i4].b) {
                        ch7 ch7Var = y2.m;
                        if (ch7Var == null) {
                            ah7[] ah7VarArr = new ah7[1];
                            ah7VarArr[z4 ? 1 : 0] = qm5Var;
                            a = new ch7(ah7VarArr);
                        } else {
                            ah7[] ah7VarArr2 = new ah7[1];
                            ah7VarArr2[z4 ? 1 : 0] = qm5Var;
                            a = ch7Var.a(ah7VarArr2);
                        }
                        hp4 a2 = y2.a();
                        a2.l = a;
                        y2 = new ip4(a2);
                    }
                    if (i5 && y2.i == -1 && y2.j == -1 && i6 != -1) {
                        hp4 a3 = y2.a();
                        a3.i = i6;
                        y2 = new ip4(a3);
                    }
                }
                int x = this.c.x(y2);
                hp4 a4 = y2.a();
                a4.W = x;
                ip4 ip4Var = new ip4(a4);
                if (i4 != i3) {
                    hp4 a5 = ip4Var.a();
                    a5.m = Integer.toString(i3);
                    ip4Var = new ip4(a5);
                }
                String num = Integer.toString(i4);
                ip4[] ip4VarArr = new ip4[1];
                ip4VarArr[z4 ? 1 : 0] = ip4Var;
                k4cVarArr[i4] = new k4c(num, ip4VarArr);
                this.M[i4].K(this.X);
                i4++;
                z3 = z4 ? 1 : 0;
            }
            l4c l4cVar = new l4c(k4cVarArr);
            ?? obj = new Object();
            obj.a = l4cVar;
            obj.b = zArr;
            int i7 = l4cVar.a;
            obj.c = new boolean[i7];
            obj.d = new boolean[i7];
            this.S = obj;
            if (this.R && this.U == -9223372036854775807L) {
                this.U = j;
                this.T = new dy8(this, this.T);
            }
            this.h.v(this.U, this.T, this.V);
            this.P = true;
            av6 av6Var = this.J;
            av6Var.getClass();
            av6Var.a(this);
        }
    }

    public final void w(int i) {
        g();
        hba hbaVar = this.S;
        boolean[] zArr = (boolean[]) hbaVar.d;
        if (!zArr[i]) {
            ip4 ip4Var = ((l4c) hbaVar.a).a(i).d[0];
            this.e.i(lh7.h(ip4Var.t), ip4Var, 0, null, this.f0);
            zArr[i] = true;
        }
    }

    public final void x(int i) {
        g();
        if (this.h0) {
            if ((!this.Q || ((boolean[]) this.S.b)[i]) && !this.M[i].A(false)) {
                this.g0 = 0L;
                this.h0 = false;
                this.Z = true;
                this.f0 = 0L;
                this.i0 = 0;
                for (hv9 hv9Var : this.M) {
                    hv9Var.G(false);
                }
                av6 av6Var = this.J;
                av6Var.getClass();
                av6Var.f(this);
            }
        }
    }

    public final o4c y(hy8 hy8Var) {
        int length = this.M.length;
        for (int i = 0; i < length; i++) {
            if (hy8Var.equals(this.N[i])) {
                return this.M[i];
            }
        }
        if (this.O) {
            bid.f("ProgressiveMediaPeriod", "Extractor added new track (id=" + hy8Var.a + ") after finishing tracks.");
            return new zo3();
        }
        hv9 hv9Var = new hv9(this.n, this.c, this.f);
        ey8 ey8Var = new ey8(hv9Var);
        hv9Var.f = this;
        int i2 = length + 1;
        hy8[] hy8VarArr = (hy8[]) Arrays.copyOf(this.N, i2);
        hy8VarArr[length] = hy8Var;
        String str = xec.a;
        this.N = hy8VarArr;
        hv9[] hv9VarArr = (hv9[]) Arrays.copyOf(this.M, i2);
        hv9VarArr[length] = hv9Var;
        this.M = hv9VarArr;
        ey8[] ey8VarArr = (ey8[]) Arrays.copyOf(this.L, i2);
        ey8VarArr[length] = ey8Var;
        this.L = ey8VarArr;
        return ey8Var;
    }

    public final void z(k1a k1aVar) {
        k1a qc0Var;
        boolean z;
        if (this.K == null) {
            qc0Var = k1aVar;
        } else {
            qc0Var = new qc0(-9223372036854775807L);
        }
        this.T = qc0Var;
        this.U = k1aVar.h();
        byte b = 1;
        if (!this.e0 && k1aVar.h() == -9223372036854775807L) {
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
            this.h.v(this.U, k1aVar, z);
        } else {
            v();
        }
    }
}
