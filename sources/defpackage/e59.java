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
public final class e59 implements zz6, bb4, bh6, fh6, r1a {
    public static final Map l0;
    public static final fs4 m0;
    public final s37 E;
    public final eu2 F;
    public final y49 G;
    public final y49 H;
    public final Handler I;
    public yz6 J;
    public zr5 K;
    public a59[] L;
    public s1a[] M;
    public d59[] N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public f9d S;
    public u7a T;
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
    public final mu3 c;
    public int c0;
    public final ohf d;
    public final ArrayList d0;
    public final kq e;
    public boolean e0;
    public final ju3 f;
    public long f0;
    public long g0;
    public final g59 h;
    public boolean h0;
    public int i0;
    public boolean j0;
    public boolean k0;
    public final s37 n;
    public final String r;
    public final long s;
    public final fs4 w;
    public final long x;
    public final s37 y;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        l0 = DesugarCollections.unmodifiableMap(hashMap);
        es4 es4Var = new es4();
        es4Var.a = "icy";
        es4Var.s = qm7.n("application/x-icy");
        m0 = new fs4(es4Var);
    }

    public e59(Uri uri, ca3 ca3Var, s37 s37Var, mu3 mu3Var, ju3 ju3Var, ohf ohfVar, kq kqVar, g59 g59Var, s37 s37Var2, String str, int i, fs4 fs4Var, long j, ni9 ni9Var) {
        s37 s37Var3;
        this.a = uri;
        this.b = ca3Var;
        this.c = mu3Var;
        this.f = ju3Var;
        this.d = ohfVar;
        this.e = kqVar;
        this.h = g59Var;
        this.n = s37Var2;
        this.r = str;
        this.s = i;
        this.w = fs4Var;
        if (ni9Var != null) {
            s37Var3 = new s37(ni9Var, (byte) 5);
        } else {
            s37Var3 = new s37("ProgressiveMediaPeriod");
        }
        this.y = s37Var3;
        this.E = s37Var;
        this.x = j;
        this.F = new eu2();
        this.G = new y49(this, (byte) 1);
        this.H = new y49(this, (byte) 2);
        this.I = gmc.q(null);
        this.N = new d59[0];
        this.M = new s1a[0];
        this.L = new a59[0];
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
                for (s1a s1aVar : this.M) {
                    s1aVar.G(false);
                }
                yz6 yz6Var = this.J;
                yz6Var.getClass();
                yz6Var.c(this);
            }
        }
    }

    public final wbc B(d59 d59Var) {
        int length = this.M.length;
        for (int i = 0; i < length; i++) {
            if (d59Var.equals(this.N[i])) {
                return this.M[i];
            }
        }
        if (this.O) {
            zpd.f("ProgressiveMediaPeriod", "Extractor added new track (id=" + d59Var.a + ") after finishing tracks.");
            return new mr3();
        }
        s1a s1aVar = new s1a(this.n, this.c, this.f);
        a59 a59Var = new a59(s1aVar);
        s1aVar.f = this;
        int i2 = length + 1;
        d59[] d59VarArr = (d59[]) Arrays.copyOf(this.N, i2);
        d59VarArr[length] = d59Var;
        String str = gmc.a;
        this.N = d59VarArr;
        s1a[] s1aVarArr = (s1a[]) Arrays.copyOf(this.M, i2);
        s1aVarArr[length] = s1aVar;
        this.M = s1aVarArr;
        a59[] a59VarArr = (a59[]) Arrays.copyOf(this.L, i2);
        a59VarArr[length] = a59Var;
        this.L = a59VarArr;
        return a59Var;
    }

    @Override
    public final void C() {
        this.O = true;
        this.I.post(this.G);
    }

    public final void D(u7a u7aVar) {
        u7a zd0Var;
        boolean z;
        if (this.K == null) {
            zd0Var = u7aVar;
        } else {
            zd0Var = new zd0(-9223372036854775807L);
        }
        this.T = zd0Var;
        this.U = u7aVar.h();
        byte b = 1;
        if (!this.e0 && u7aVar.h() == -9223372036854775807L) {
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
            this.h.v(this.U, u7aVar, z);
        } else {
            x();
        }
    }

    public final void E() {
        b59 b59Var = new b59(this, this.a, this.b, this.E, this, this.F);
        if (this.P) {
            a7f.p(t());
            long j = this.X;
            if (j == Long.MIN_VALUE) {
                j = this.U;
            }
            if (j != -9223372036854775807L && this.g0 > j) {
                this.j0 = true;
                this.g0 = -9223372036854775807L;
                return;
            }
            u7a u7aVar = this.T;
            u7aVar.getClass();
            long j2 = u7aVar.f(this.g0).a.b;
            long j3 = this.g0;
            b59Var.h.a = j2;
            b59Var.s = j3;
            b59Var.r = true;
            b59Var.y = false;
            for (s1a s1aVar : this.M) {
                s1aVar.t = this.g0;
            }
            this.g0 = -9223372036854775807L;
        }
        this.i0 = j();
        this.y.s0(b59Var, this, this.d.v3(this.W));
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
        a7f.p(this.P);
        this.S.getClass();
        this.T.getClass();
    }

    @Override
    public final void c() {
        s1a[] s1aVarArr;
        for (s1a s1aVar : this.M) {
            s1aVar.G(true);
            gu3 gu3Var = s1aVar.h;
            if (gu3Var != null) {
                gu3Var.c(s1aVar.e);
                s1aVar.h = null;
                s1aVar.g = null;
            }
        }
        s37 s37Var = this.E;
        za4 za4Var = (za4) s37Var.c;
        if (za4Var != null) {
            za4Var.release();
            s37Var.c = null;
        }
        s37Var.d = null;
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
    public final long e(aa4[] aa4VarArr, boolean[] zArr, u1a[] u1aVarArr, boolean[] zArr2, long j) {
        boolean z;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        boolean[] zArr3;
        tbc tbcVar;
        aa4 aa4Var;
        boolean z4;
        boolean z5;
        boolean z6;
        aa4[] aa4VarArr2 = aa4VarArr;
        long j2 = j;
        b();
        f9d f9dVar = this.S;
        tbc tbcVar2 = (tbc) f9dVar.a;
        boolean[] zArr4 = (boolean[]) f9dVar.c;
        int i = this.c0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            z = true;
            if (i3 < aa4VarArr2.length) {
                aa4 aa4Var2 = aa4VarArr2[i3];
                if (aa4Var2 != null && Objects.equals(tbcVar2.a(tbcVar2.b(aa4Var2.c())).d[0].t, "application/x-itut-t35")) {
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
            int length = aa4VarArr2.length;
            arrayList = this.d0;
            if (i4 >= length) {
                break;
            }
            u1a u1aVar = u1aVarArr[i4];
            if (u1aVar != null && (aa4VarArr2[i4] == null || !zArr[i4] || (z2 && (u1aVar instanceof l97)))) {
                if (u1aVar instanceof l97) {
                    l97 l97Var = (l97) u1aVar;
                    arrayList.remove(l97Var);
                    int i5 = l97Var.a.a;
                    a7f.p(zArr4[i5]);
                    this.c0--;
                    zArr4[i5] = false;
                    int i6 = l97Var.b.a;
                    a7f.p(zArr4[i6]);
                    this.c0--;
                    zArr4[i6] = false;
                } else {
                    int i7 = ((c59) u1aVar).a;
                    a7f.p(zArr4[i7]);
                    this.c0--;
                    zArr4[i7] = false;
                }
                u1aVarArr[i4] = null;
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
        while (i8 < aa4VarArr2.length) {
            if (u1aVarArr[i8] == null && (aa4Var = aa4VarArr2[i8]) != null) {
                if (aa4Var.length() == z) {
                    z4 = z;
                } else {
                    z4 = i2;
                }
                a7f.p(z4);
                if (aa4Var.j(i2) == 0) {
                    z5 = z;
                } else {
                    z5 = i2;
                }
                a7f.p(z5);
                int b = tbcVar2.b(aa4Var.c());
                a7f.p(!zArr4[b]);
                boolean z8 = z;
                this.c0++;
                zArr4[b] = z8;
                z7 |= aa4Var.n().z;
                int i9 = i2;
                c59 c59Var = new c59(this, b, aa4Var.n().z);
                if (Build.VERSION.SDK_INT >= 37 && !z2 && qm7.m(aa4Var.n().t)) {
                    int i10 = i9;
                    while (i10 < tbcVar2.a) {
                        if (dn2.e(tbcVar2.a(i10).d[i9])) {
                            a7f.p(!zArr4[i10]);
                            this.c0++;
                            zArr4[i10] = z8;
                            zArr3 = zArr4;
                            tbcVar = tbcVar2;
                            ?? l97Var2 = new l97(c59Var, new c59(this, i10, i9), aa4Var.n());
                            arrayList.add(l97Var2);
                            c59Var = l97Var2;
                            break;
                        }
                        i10++;
                        i9 = 0;
                    }
                }
                zArr3 = zArr4;
                tbcVar = tbcVar2;
                u1aVarArr[i8] = c59Var;
                zArr2[i8] = z8;
                if (!z3) {
                    s1a s1aVar = this.M[b];
                    if (s1aVar.v() != 0 && !s1aVar.J(j2, z8)) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z3 = z6;
                }
            } else {
                zArr3 = zArr4;
                tbcVar = tbcVar2;
            }
            i8++;
            aa4VarArr2 = aa4VarArr;
            zArr4 = zArr3;
            tbcVar2 = tbcVar;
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
            s37 s37Var = this.y;
            if (s37Var.Y()) {
                for (s1a s1aVar2 : this.M) {
                    s1aVar2.l();
                }
                s37Var.s();
            } else {
                boolean z9 = false;
                this.j0 = false;
                s1a[] s1aVarArr = this.M;
                int length2 = s1aVarArr.length;
                int i11 = 0;
                while (i11 < length2) {
                    s1aVarArr[i11].G(z9);
                    i11++;
                    z9 = false;
                }
            }
        } else if (z3) {
            j2 = m(j2);
            for (int i12 = 0; i12 < u1aVarArr.length; i12++) {
                u1a u1aVar2 = u1aVarArr[i12];
                if (u1aVar2 != null) {
                    zArr2[i12] = true;
                    if (u1aVar2 instanceof l97) {
                        l97 l97Var3 = (l97) u1aVar2;
                        l97Var3.e.clear();
                        l97Var3.h = null;
                        l97Var3.n = -9223372036854775807L;
                        l97Var3.r = false;
                        l97Var3.s = false;
                        l97Var3.d.clear();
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
    public final long h(long j, v7a v7aVar) {
        b();
        if (!this.T.d()) {
            return 0L;
        }
        t7a f = this.T.f(j);
        return v7aVar.a(j, f.a.a, f.b.a);
    }

    @Override
    public final void i(eh6 eh6Var, long j, long j2, boolean z) {
        b59 b59Var = (b59) eh6Var;
        ubb ubbVar = b59Var.c;
        yg6 yg6Var = new yg6(b59Var.a, b59Var.w, j);
        yg6Var.d = ubbVar.c;
        yg6Var.e = ubbVar.d;
        yg6Var.f = j2;
        yg6Var.g = ubbVar.b;
        zg6 zg6Var = new zg6(yg6Var);
        this.d.getClass();
        this.e.o(zg6Var, 1, -1, null, 0, null, b59Var.s, this.U);
        if (!z) {
            for (s1a s1aVar : this.M) {
                s1aVar.G(false);
            }
            if (this.c0 > 0) {
                yz6 yz6Var = this.J;
                yz6Var.getClass();
                yz6Var.c(this);
            }
        }
    }

    public final int j() {
        int i = 0;
        for (s1a s1aVar : this.M) {
            i += s1aVar.z();
        }
        return i;
    }

    @Override
    public final void k() {
        int v3 = this.d.v3(this.W);
        s37 s37Var = this.y;
        IOException iOException = (IOException) s37Var.d;
        if (iOException == null) {
            dh6 dh6Var = (dh6) s37Var.c;
            if (dh6Var != null) {
                if (v3 == Integer.MIN_VALUE) {
                    v3 = dh6Var.a;
                }
                IOException iOException2 = dh6Var.e;
                if (iOException2 != null && dh6Var.f > v3) {
                    throw iOException2;
                }
            }
            if (this.j0 && !this.P) {
                throw s68.a("Loading finished before preparation is complete.", null);
            }
            return;
        }
        throw iOException;
    }

    @Override
    public final void l(eh6 eh6Var, long j, long j2) {
        long j3;
        b59 b59Var = (b59) eh6Var;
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
        ubb ubbVar = b59Var.c;
        yg6 yg6Var = new yg6(b59Var.a, b59Var.w, j);
        yg6Var.d = ubbVar.c;
        yg6Var.e = ubbVar.d;
        yg6Var.f = j2;
        yg6Var.g = ubbVar.b;
        zg6 zg6Var = new zg6(yg6Var);
        this.d.getClass();
        this.e.q(zg6Var, 1, -1, null, 0, null, b59Var.s, this.U);
        this.j0 = true;
        yz6 yz6Var = this.J;
        yz6Var.getClass();
        yz6Var.c(this);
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
            l97 l97Var = (l97) obj;
            l97Var.e.clear();
            l97Var.h = null;
            l97Var.n = -9223372036854775807L;
            l97Var.r = false;
            l97Var.s = false;
            l97Var.d.clear();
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
        s37 s37Var = this.y;
        if (b != 7 && (this.j0 || s37Var.Y())) {
            int length = this.M.length;
            for (int i3 = 0; i3 < length; i3++) {
                s1a s1aVar = this.M[i3];
                if (!this.L[i3].d.get()) {
                    if (this.R) {
                        s1aVar.I(s1aVar.q);
                    } else {
                        long r = s1aVar.r();
                        if (r != Long.MIN_VALUE && j <= r && (i = s1aVar.q) == 0 && z) {
                            s1aVar.I(i);
                        } else if (s1aVar.J(j, this.j0)) {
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
        if (s37Var.Y()) {
            for (s1a s1aVar2 : this.M) {
                s1aVar2.l();
            }
            s37Var.s();
            return j;
        }
        s37Var.d = null;
        for (s1a s1aVar3 : this.M) {
            s1aVar3.G(false);
        }
        return j;
    }

    @Override
    public final wbc m0(int i, int i2) {
        return B(new d59(i, false));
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
                f9d f9dVar = this.S;
                f9dVar.getClass();
                if (!((boolean[]) f9dVar.c)[i]) {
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
    public final void q(yz6 yz6Var, long j) {
        this.J = yz6Var;
        fs4 fs4Var = this.w;
        if (fs4Var != null) {
            m0(0, 3).g(fs4Var);
            D(new sv5(-9223372036854775807L, new long[]{0}, new long[]{0}));
            C();
            this.g0 = j;
            return;
        }
        this.F.e();
        E();
    }

    @Override
    public final void r(eh6 eh6Var, long j, long j2, int i) {
        b59 b59Var = (b59) eh6Var;
        ubb ubbVar = b59Var.c;
        yg6 yg6Var = new yg6(b59Var.a, b59Var.w, j);
        if (i != 0) {
            yg6Var.d = ubbVar.c;
            yg6Var.e = ubbVar.d;
            yg6Var.f = j2;
            yg6Var.g = ubbVar.b;
        }
        this.e.u(new zg6(yg6Var), 1, -1, null, 0, null, b59Var.s, this.U, i);
    }

    @Override
    public final tbc s() {
        b();
        return (tbc) this.S.a;
    }

    public final boolean t() {
        if (this.g0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean u(nh6 nh6Var) {
        if (!this.j0) {
            s37 s37Var = this.y;
            if (!s37Var.T() && !this.h0) {
                if ((!this.P && this.w == null) || this.c0 != 0) {
                    boolean e = this.F.e();
                    if (!s37Var.Y()) {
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
                f9d f9dVar = this.S;
                if (((boolean[]) f9dVar.b)[i] && ((boolean[]) f9dVar.c)[i]) {
                    s1a s1aVar = this.M[i];
                    synchronized (s1aVar) {
                        z = s1aVar.z;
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
                    s1a[] s1aVarArr = this.M;
                    if (i >= s1aVarArr.length) {
                        break;
                    }
                    f9d f9dVar = this.S;
                    if (((boolean[]) f9dVar.c)[i] && (((boolean[]) f9dVar.b)[i] || !this.Q)) {
                        s1a s1aVar = s1aVarArr[i];
                        synchronized (s1aVar) {
                            if (s1aVar.x != -1) {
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
    public final void w0(u7a u7aVar) {
        this.I.post(new j09(this, u7aVar, (byte) 7));
    }

    public final void x() {
        boolean z;
        boolean z2;
        hm7 a;
        char c;
        long j = this.x;
        if (!this.k0 && !this.P && this.O && this.T != null) {
            boolean z3 = false;
            for (s1a s1aVar : this.M) {
                if (s1aVar.y() == null) {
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
                fs4 y = this.M[i2].y();
                y.getClass();
                int h = qm7.h(y.t);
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
            sbc[] sbcVarArr = new sbc[length];
            boolean[] zArr = new boolean[length];
            int i4 = 0;
            while (i4 < length) {
                fs4 y2 = this.M[i4].y();
                y2.getClass();
                String str = y2.t;
                boolean i5 = qm7.i(str);
                if (!i5 && !qm7.m(str)) {
                    z = z3;
                } else {
                    z = true;
                }
                zArr[i4] = z;
                boolean z4 = z3;
                this.Q |= z;
                boolean k = qm7.k(str);
                if (j != -9223372036854775807L && length == 1 && k) {
                    z2 = true;
                } else {
                    z2 = z4 ? 1 : 0;
                }
                this.R = z2;
                zr5 zr5Var = this.K;
                if (zr5Var != null) {
                    int i6 = zr5Var.a;
                    if (i5 || this.N[i4].b) {
                        hm7 hm7Var = y2.m;
                        if (hm7Var == null) {
                            fm7[] fm7VarArr = new fm7[1];
                            fm7VarArr[z4 ? 1 : 0] = zr5Var;
                            a = new hm7(fm7VarArr);
                        } else {
                            fm7[] fm7VarArr2 = new fm7[1];
                            fm7VarArr2[z4 ? 1 : 0] = zr5Var;
                            a = hm7Var.a(fm7VarArr2);
                        }
                        es4 a2 = y2.a();
                        a2.l = a;
                        y2 = new fs4(a2);
                    }
                    if (i5 && y2.i == -1 && y2.j == -1 && i6 != -1) {
                        es4 a3 = y2.a();
                        a3.i = i6;
                        y2 = new fs4(a3);
                    }
                }
                int o = this.c.o(y2);
                es4 a4 = y2.a();
                a4.W = o;
                fs4 fs4Var = new fs4(a4);
                if (i4 != i3) {
                    es4 a5 = fs4Var.a();
                    a5.m = Integer.toString(i3);
                    fs4Var = new fs4(a5);
                }
                String num = Integer.toString(i4);
                fs4[] fs4VarArr = new fs4[1];
                fs4VarArr[z4 ? 1 : 0] = fs4Var;
                sbcVarArr[i4] = new sbc(num, fs4VarArr);
                this.M[i4].K(this.X);
                i4++;
                z3 = z4 ? 1 : 0;
            }
            tbc tbcVar = new tbc(sbcVarArr);
            ?? obj = new Object();
            obj.a = tbcVar;
            obj.b = zArr;
            int i7 = tbcVar.a;
            obj.c = new boolean[i7];
            obj.d = new boolean[i7];
            this.S = obj;
            if (this.R && this.U == -9223372036854775807L) {
                this.U = j;
                this.T = new z49(this, this.T);
            }
            this.h.v(this.U, this.T, this.V);
            this.P = true;
            yz6 yz6Var = this.J;
            yz6Var.getClass();
            yz6Var.a(this);
        }
    }

    public final void y(int i) {
        b();
        f9d f9dVar = this.S;
        boolean[] zArr = (boolean[]) f9dVar.d;
        if (!zArr[i]) {
            fs4 fs4Var = ((tbc) f9dVar.a).a(i).d[0];
            this.e.i(qm7.h(fs4Var.t), fs4Var, 0, null, this.f0);
            zArr[i] = true;
        }
    }

    @Override
    public final ch6 z(eh6 eh6Var, long j, long j2, IOException iOException, int i) {
        long min;
        int i2;
        ch6 ch6Var;
        u7a u7aVar;
        b59 b59Var = (b59) eh6Var;
        ubb ubbVar = b59Var.c;
        yg6 yg6Var = new yg6(b59Var.a, b59Var.w, j);
        yg6Var.d = ubbVar.c;
        yg6Var.e = ubbVar.d;
        yg6Var.f = j2;
        yg6Var.g = ubbVar.b;
        zg6 zg6Var = new zg6(yg6Var);
        String str = gmc.a;
        this.d.getClass();
        for (Throwable th = iOException; th != null; th = th.getCause()) {
            if ((th instanceof s68) || (th instanceof FileNotFoundException) || (th instanceof ro5) || (th instanceof gh6) || ((th instanceof fa3) && ((fa3) th).a == 2008)) {
                min = -9223372036854775807L;
                break;
            }
        }
        min = Math.min((i - 1) * 1000, 5000);
        if (min == -9223372036854775807L) {
            ch6Var = s37.E;
        } else {
            int j3 = j();
            if (j3 > this.i0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            if (!this.e0 && ((u7aVar = this.T) == null || u7aVar.h() == -9223372036854775807L)) {
                if (this.P && !F()) {
                    this.h0 = true;
                    ch6Var = s37.y;
                } else {
                    this.Z = this.P;
                    this.f0 = 0L;
                    this.i0 = 0;
                    for (s1a s1aVar : this.M) {
                        s1aVar.G(false);
                    }
                    b59Var.h.a = 0L;
                    b59Var.s = 0L;
                    b59Var.r = true;
                    b59Var.y = false;
                }
            } else {
                this.i0 = j3;
            }
            ch6Var = new ch6(i2, min);
        }
        this.e.r(zg6Var, 1, -1, null, 0, null, b59Var.s, this.U, iOException, !ch6Var.a());
        return ch6Var;
    }
}
