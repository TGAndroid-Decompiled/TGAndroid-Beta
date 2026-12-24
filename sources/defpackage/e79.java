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
public final class e79 implements h17, bb4, sh6, wh6, q3a {
    public static final Map l0;
    public static final is4 m0;
    public final b57 E;
    public final cu2 F;
    public final y69 G;
    public final y69 H;
    public final Handler I;
    public g17 J;
    public ps5 K;
    public a79[] L;
    public r3a[] M;
    public d79[] N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public xcd S;
    public v9a T;
    public long U;
    public boolean V;
    public byte W;
    public final long X = Long.MIN_VALUE;
    public boolean Y;
    public boolean Z;
    public final Uri a;
    public boolean a0;
    public final x93 b;
    public boolean b0;
    public final qu3 c;
    public int c0;
    public final klf d;
    public final ArrayList d0;
    public final kq e;
    public boolean e0;
    public final nu3 f;
    public long f0;
    public long g0;
    public final g79 h;
    public boolean h0;
    public int i0;
    public boolean j0;
    public boolean k0;
    public final ue3 n;
    public final String r;
    public final long s;
    public final is4 w;
    public final long x;
    public final b57 y;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        l0 = DesugarCollections.unmodifiableMap(hashMap);
        hs4 hs4Var = new hs4();
        hs4Var.a = "icy";
        hs4Var.s = yn7.n("application/x-icy");
        m0 = new is4(hs4Var);
    }

    public e79(Uri uri, x93 x93Var, b57 b57Var, qu3 qu3Var, nu3 nu3Var, klf klfVar, kq kqVar, g79 g79Var, ue3 ue3Var, String str, int i, is4 is4Var, long j, ok9 ok9Var) {
        b57 b57Var2;
        this.a = uri;
        this.b = x93Var;
        this.c = qu3Var;
        this.f = nu3Var;
        this.d = klfVar;
        this.e = kqVar;
        this.h = g79Var;
        this.n = ue3Var;
        this.r = str;
        this.s = i;
        this.w = is4Var;
        if (ok9Var != null) {
            b57Var2 = new b57(ok9Var, (byte) 5);
        } else {
            b57Var2 = new b57("ProgressiveMediaPeriod");
        }
        this.y = b57Var2;
        this.E = b57Var;
        this.x = j;
        this.F = new cu2();
        this.G = new y69(this, (byte) 1);
        this.H = new y69(this, (byte) 2);
        this.I = spc.q(null);
        this.N = new d79[0];
        this.M = new r3a[0];
        this.L = new a79[0];
        this.d0 = new ArrayList();
        this.g0 = -9223372036854775807L;
        this.W = (byte) 1;
    }

    public final wec A(d79 d79Var) {
        int length = this.M.length;
        for (int i = 0; i < length; i++) {
            if (d79Var.equals(this.N[i])) {
                return this.M[i];
            }
        }
        if (this.O) {
            rtd.f("ProgressiveMediaPeriod", "Extractor added new track (id=" + d79Var.a + ") after finishing tracks.");
            return new sr3();
        }
        r3a r3aVar = new r3a(this.n, this.c, this.f);
        a79 a79Var = new a79(r3aVar);
        r3aVar.f = this;
        int i2 = length + 1;
        d79[] d79VarArr = (d79[]) Arrays.copyOf(this.N, i2);
        d79VarArr[length] = d79Var;
        String str = spc.a;
        this.N = d79VarArr;
        r3a[] r3aVarArr = (r3a[]) Arrays.copyOf(this.M, i2);
        r3aVarArr[length] = r3aVar;
        this.M = r3aVarArr;
        a79[] a79VarArr = (a79[]) Arrays.copyOf(this.L, i2);
        a79VarArr[length] = a79Var;
        this.L = a79VarArr;
        return a79Var;
    }

    public final void B(v9a v9aVar) {
        v9a zd0Var;
        boolean z;
        if (this.K == null) {
            zd0Var = v9aVar;
        } else {
            zd0Var = new zd0(-9223372036854775807L);
        }
        this.T = zd0Var;
        this.U = v9aVar.h();
        byte b = 1;
        if (!this.e0 && v9aVar.h() == -9223372036854775807L) {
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
            this.h.v(this.U, v9aVar, z);
        } else {
            x();
        }
    }

    public final void C() {
        b79 b79Var = new b79(this, this.a, this.b, this.E, this, this.F);
        if (this.P) {
            uaf.p(r());
            long j = this.X;
            if (j == Long.MIN_VALUE) {
                j = this.U;
            }
            if (j != -9223372036854775807L && this.g0 > j) {
                this.j0 = true;
                this.g0 = -9223372036854775807L;
                return;
            }
            v9a v9aVar = this.T;
            v9aVar.getClass();
            long j2 = v9aVar.f(this.g0).a.b;
            long j3 = this.g0;
            b79Var.h.a = j2;
            b79Var.s = j3;
            b79Var.r = true;
            b79Var.y = false;
            for (r3a r3aVar : this.M) {
                r3aVar.t = this.g0;
            }
            this.g0 = -9223372036854775807L;
        }
        this.i0 = j();
        this.y.x0(b79Var, this, this.d.v3(this.W));
    }

    public final boolean D() {
        if (!this.Z && !r()) {
            return false;
        }
        return true;
    }

    @Override
    public final th6 K(vh6 vh6Var, long j, long j2, IOException iOException, int i) {
        long min;
        int i2;
        th6 th6Var;
        v9a v9aVar;
        b79 b79Var = (b79) vh6Var;
        udb udbVar = b79Var.c;
        ph6 ph6Var = new ph6(b79Var.a, b79Var.w, j);
        ph6Var.d = udbVar.c;
        ph6Var.e = udbVar.d;
        ph6Var.f = j2;
        ph6Var.g = udbVar.b;
        qh6 qh6Var = new qh6(ph6Var);
        String str = spc.a;
        this.d.getClass();
        for (Throwable th = iOException; th != null; th = th.getCause()) {
            if ((th instanceof p88) || (th instanceof FileNotFoundException) || (th instanceof hp5) || (th instanceof xh6) || ((th instanceof aa3) && ((aa3) th).a == 2008)) {
                min = -9223372036854775807L;
                break;
            }
        }
        min = Math.min((i - 1) * 1000, 5000);
        if (min == -9223372036854775807L) {
            th6Var = b57.E;
        } else {
            int j3 = j();
            if (j3 > this.i0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            if (!this.e0 && ((v9aVar = this.T) == null || v9aVar.h() == -9223372036854775807L)) {
                if (this.P && !D()) {
                    this.h0 = true;
                    th6Var = b57.y;
                } else {
                    this.Z = this.P;
                    this.f0 = 0L;
                    this.i0 = 0;
                    for (r3a r3aVar : this.M) {
                        r3aVar.G(false);
                    }
                    b79Var.h.a = 0L;
                    b79Var.s = 0L;
                    b79Var.r = true;
                    b79Var.y = false;
                }
            } else {
                this.i0 = j3;
            }
            th6Var = new th6(i2, min);
        }
        this.e.s(qh6Var, 1, -1, null, 0, null, b79Var.s, this.U, iOException, !th6Var.a());
        return th6Var;
    }

    @Override
    public final void a() {
        this.I.post(this.G);
    }

    @Override
    public final void b() {
        r3a[] r3aVarArr;
        for (r3a r3aVar : this.M) {
            r3aVar.G(true);
            ku3 ku3Var = r3aVar.h;
            if (ku3Var != null) {
                ku3Var.c(r3aVar.e);
                r3aVar.h = null;
                r3aVar.g = null;
            }
        }
        b57 b57Var = this.E;
        za4 za4Var = (za4) b57Var.c;
        if (za4Var != null) {
            za4Var.release();
            b57Var.c = null;
        }
        b57Var.d = null;
    }

    @Override
    public final long c(aa4[] aa4VarArr, boolean[] zArr, t3a[] t3aVarArr, boolean[] zArr2, long j) {
        boolean z;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        boolean[] zArr3;
        tec tecVar;
        aa4 aa4Var;
        boolean z4;
        boolean z5;
        boolean z6;
        aa4[] aa4VarArr2 = aa4VarArr;
        long j2 = j;
        f();
        xcd xcdVar = this.S;
        tec tecVar2 = (tec) xcdVar.a;
        boolean[] zArr4 = (boolean[]) xcdVar.c;
        int i = this.c0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            z = true;
            if (i3 < aa4VarArr2.length) {
                aa4 aa4Var2 = aa4VarArr2[i3];
                if (aa4Var2 != null && Objects.equals(tecVar2.a(tecVar2.b(aa4Var2.c())).d[0].t, "application/x-itut-t35")) {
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
            t3a t3aVar = t3aVarArr[i4];
            if (t3aVar != null && (aa4VarArr2[i4] == null || !zArr[i4] || (z2 && (t3aVar instanceof ta7)))) {
                if (t3aVar instanceof ta7) {
                    ta7 ta7Var = (ta7) t3aVar;
                    arrayList.remove(ta7Var);
                    int i5 = ta7Var.a.a;
                    uaf.p(zArr4[i5]);
                    this.c0--;
                    zArr4[i5] = false;
                    int i6 = ta7Var.b.a;
                    uaf.p(zArr4[i6]);
                    this.c0--;
                    zArr4[i6] = false;
                } else {
                    int i7 = ((c79) t3aVar).a;
                    uaf.p(zArr4[i7]);
                    this.c0--;
                    zArr4[i7] = false;
                }
                t3aVarArr[i4] = null;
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
            if (t3aVarArr[i8] == null && (aa4Var = aa4VarArr2[i8]) != null) {
                if (aa4Var.length() == z) {
                    z4 = z;
                } else {
                    z4 = i2;
                }
                uaf.p(z4);
                if (aa4Var.j(i2) == 0) {
                    z5 = z;
                } else {
                    z5 = i2;
                }
                uaf.p(z5);
                int b = tecVar2.b(aa4Var.c());
                uaf.p(!zArr4[b]);
                boolean z8 = z;
                this.c0++;
                zArr4[b] = z8;
                z7 |= aa4Var.n().z;
                int i9 = i2;
                c79 c79Var = new c79(this, b, aa4Var.n().z);
                if (Build.VERSION.SDK_INT >= 37 && !z2 && yn7.m(aa4Var.n().t)) {
                    int i10 = i9;
                    while (i10 < tecVar2.a) {
                        if (bn2.e(tecVar2.a(i10).d[i9])) {
                            uaf.p(!zArr4[i10]);
                            this.c0++;
                            zArr4[i10] = z8;
                            zArr3 = zArr4;
                            tecVar = tecVar2;
                            ?? ta7Var2 = new ta7(c79Var, new c79(this, i10, i9), aa4Var.n());
                            arrayList.add(ta7Var2);
                            c79Var = ta7Var2;
                            break;
                        }
                        i10++;
                        i9 = 0;
                    }
                }
                zArr3 = zArr4;
                tecVar = tecVar2;
                t3aVarArr[i8] = c79Var;
                zArr2[i8] = z8;
                if (!z3) {
                    r3a r3aVar = this.M[b];
                    if (r3aVar.v() != 0 && !r3aVar.J(j2, z8)) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z3 = z6;
                }
            } else {
                zArr3 = zArr4;
                tecVar = tecVar2;
            }
            i8++;
            aa4VarArr2 = aa4VarArr;
            zArr4 = zArr3;
            tecVar2 = tecVar;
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
            b57 b57Var = this.y;
            if (b57Var.a0()) {
                for (r3a r3aVar2 : this.M) {
                    r3aVar2.l();
                }
                b57Var.n();
            } else {
                boolean z9 = false;
                this.j0 = false;
                r3a[] r3aVarArr = this.M;
                int length2 = r3aVarArr.length;
                int i11 = 0;
                while (i11 < length2) {
                    r3aVarArr[i11].G(z9);
                    i11++;
                    z9 = false;
                }
            }
        } else if (z3) {
            j2 = l(j2);
            for (int i12 = 0; i12 < t3aVarArr.length; i12++) {
                t3a t3aVar2 = t3aVarArr[i12];
                if (t3aVar2 != null) {
                    zArr2[i12] = true;
                    if (t3aVar2 instanceof ta7) {
                        ta7 ta7Var3 = (ta7) t3aVar2;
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
        this.Y = true;
        return j2;
    }

    @Override
    public final void d(vh6 vh6Var, long j, long j2, boolean z) {
        b79 b79Var = (b79) vh6Var;
        udb udbVar = b79Var.c;
        ph6 ph6Var = new ph6(b79Var.a, b79Var.w, j);
        ph6Var.d = udbVar.c;
        ph6Var.e = udbVar.d;
        ph6Var.f = j2;
        ph6Var.g = udbVar.b;
        qh6 qh6Var = new qh6(ph6Var);
        this.d.getClass();
        this.e.p(qh6Var, 1, -1, null, 0, null, b79Var.s, this.U);
        if (!z) {
            for (r3a r3aVar : this.M) {
                r3aVar.G(false);
            }
            if (this.c0 > 0) {
                g17 g17Var = this.J;
                g17Var.getClass();
                g17Var.f(this);
            }
        }
    }

    @Override
    public final void e() {
        this.b0 = true;
    }

    public final void f() {
        uaf.p(this.P);
        this.S.getClass();
        this.T.getClass();
    }

    @Override
    public final boolean g() {
        boolean z;
        if (!this.j0 && this.y.a0()) {
            cu2 cu2Var = this.F;
            synchronized (cu2Var) {
                z = cu2Var.b;
            }
            if (z) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final long h() {
        return v();
    }

    @Override
    public final long i(long j, w9a w9aVar) {
        f();
        if (!this.T.d()) {
            return 0L;
        }
        u9a f = this.T.f(j);
        return w9aVar.a(j, f.a.a, f.b.a);
    }

    public final int j() {
        int i = 0;
        for (r3a r3aVar : this.M) {
            i += r3aVar.z();
        }
        return i;
    }

    @Override
    public final void j0() {
        this.O = true;
        this.I.post(this.G);
    }

    @Override
    public final void k() {
        int v3 = this.d.v3(this.W);
        b57 b57Var = this.y;
        IOException iOException = (IOException) b57Var.d;
        if (iOException == null) {
            uh6 uh6Var = (uh6) b57Var.c;
            if (uh6Var != null) {
                if (v3 == Integer.MIN_VALUE) {
                    v3 = uh6Var.a;
                }
                IOException iOException2 = uh6Var.e;
                if (iOException2 != null && uh6Var.f > v3) {
                    throw iOException2;
                }
            }
            if (this.j0 && !this.P) {
                throw p88.a("Loading finished before preparation is complete.", null);
            }
            return;
        }
        throw iOException;
    }

    @Override
    public final long l(long j) {
        boolean z;
        int i;
        ArrayList arrayList = this.d0;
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
        f();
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
        if (r()) {
            this.g0 = j;
            return j;
        }
        byte b = this.W;
        b57 b57Var = this.y;
        if (b != 7 && (this.j0 || b57Var.a0())) {
            int length = this.M.length;
            for (int i3 = 0; i3 < length; i3++) {
                r3a r3aVar = this.M[i3];
                if (!this.L[i3].d.get()) {
                    if (this.R) {
                        r3aVar.I(r3aVar.q);
                    } else {
                        long r = r3aVar.r();
                        if (r != Long.MIN_VALUE && j <= r && (i = r3aVar.q) == 0 && z) {
                            r3aVar.I(i);
                        } else if (r3aVar.J(j, this.j0)) {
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
        if (b57Var.a0()) {
            for (r3a r3aVar2 : this.M) {
                r3aVar2.l();
            }
            b57Var.n();
            return j;
        }
        b57Var.d = null;
        for (r3a r3aVar3 : this.M) {
            r3aVar3.G(false);
        }
        return j;
    }

    @Override
    public final void m(vh6 vh6Var, long j, long j2) {
        long j3;
        b79 b79Var = (b79) vh6Var;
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
        udb udbVar = b79Var.c;
        ph6 ph6Var = new ph6(b79Var.a, b79Var.w, j);
        ph6Var.d = udbVar.c;
        ph6Var.e = udbVar.d;
        ph6Var.f = j2;
        ph6Var.g = udbVar.b;
        qh6 qh6Var = new qh6(ph6Var);
        this.d.getClass();
        this.e.r(qh6Var, 1, -1, null, 0, null, b79Var.s, this.U);
        this.j0 = true;
        g17 g17Var = this.J;
        g17Var.getClass();
        g17Var.f(this);
    }

    @Override
    public final void n(long j) {
        if (!this.R) {
            f();
            if (!r()) {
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
                xcd xcdVar = this.S;
                xcdVar.getClass();
                if (!((boolean[]) xcdVar.c)[i]) {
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
    public final void q(g17 g17Var, long j) {
        this.J = g17Var;
        is4 is4Var = this.w;
        if (is4Var != null) {
            r0(0, 3).g(is4Var);
            B(new hw5(-9223372036854775807L, new long[]{0}, new long[]{0}));
            j0();
            this.g0 = j;
            return;
        }
        this.F.e();
        C();
    }

    public final boolean r() {
        if (this.g0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    @Override
    public final wec r0(int i, int i2) {
        return A(new d79(i, false));
    }

    @Override
    public final tec s() {
        f();
        return (tec) this.S.a;
    }

    @Override
    public final boolean t(ei6 ei6Var) {
        if (!this.j0) {
            b57 b57Var = this.y;
            if (!b57Var.W() && !this.h0) {
                if ((!this.P && this.w == null) || this.c0 != 0) {
                    boolean e = this.F.e();
                    if (!b57Var.a0()) {
                        C();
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
    public final void u(vh6 vh6Var, long j, long j2, int i) {
        b79 b79Var = (b79) vh6Var;
        udb udbVar = b79Var.c;
        ph6 ph6Var = new ph6(b79Var.a, b79Var.w, j);
        if (i != 0) {
            ph6Var.d = udbVar.c;
            ph6Var.e = udbVar.d;
            ph6Var.f = j2;
            ph6Var.g = udbVar.b;
        }
        this.e.v(new qh6(ph6Var), 1, -1, null, 0, null, b79Var.s, this.U, i);
    }

    @Override
    public final void u0(v9a v9aVar) {
        this.I.post(new d09(this, v9aVar, (byte) 13));
    }

    @Override
    public final long v() {
        long j;
        boolean z;
        f();
        if (this.j0 || this.c0 == 0) {
            return Long.MIN_VALUE;
        }
        if (r()) {
            return this.g0;
        }
        if (this.Q) {
            int length = this.M.length;
            j = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                xcd xcdVar = this.S;
                if (((boolean[]) xcdVar.b)[i] && ((boolean[]) xcdVar.c)[i]) {
                    r3a r3aVar = this.M[i];
                    synchronized (r3aVar) {
                        z = r3aVar.z;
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
        if (this.c0 > 0 && !r()) {
            boolean z2 = false;
            if (this.X != Long.MIN_VALUE) {
                f();
                boolean z3 = true;
                int i = 0;
                while (true) {
                    r3a[] r3aVarArr = this.M;
                    if (i >= r3aVarArr.length) {
                        break;
                    }
                    xcd xcdVar = this.S;
                    if (((boolean[]) xcdVar.c)[i] && (((boolean[]) xcdVar.b)[i] || !this.Q)) {
                        r3a r3aVar = r3aVarArr[i];
                        synchronized (r3aVar) {
                            if (r3aVar.x != -1) {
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

    public final void x() {
        boolean z;
        boolean z2;
        pn7 a;
        char c;
        long j = this.x;
        if (!this.k0 && !this.P && this.O && this.T != null) {
            boolean z3 = false;
            for (r3a r3aVar : this.M) {
                if (r3aVar.y() == null) {
                    return;
                }
            }
            cu2 cu2Var = this.F;
            synchronized (cu2Var) {
                cu2Var.b = false;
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
                int h = yn7.h(y.t);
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
            sec[] secVarArr = new sec[length];
            boolean[] zArr = new boolean[length];
            int i4 = 0;
            while (i4 < length) {
                is4 y2 = this.M[i4].y();
                y2.getClass();
                String str = y2.t;
                boolean i5 = yn7.i(str);
                if (!i5 && !yn7.m(str)) {
                    z = z3;
                } else {
                    z = true;
                }
                zArr[i4] = z;
                boolean z4 = z3;
                this.Q |= z;
                boolean k = yn7.k(str);
                if (j != -9223372036854775807L && length == 1 && k) {
                    z2 = true;
                } else {
                    z2 = z4 ? 1 : 0;
                }
                this.R = z2;
                ps5 ps5Var = this.K;
                if (ps5Var != null) {
                    int i6 = ps5Var.a;
                    if (i5 || this.N[i4].b) {
                        pn7 pn7Var = y2.m;
                        if (pn7Var == null) {
                            nn7[] nn7VarArr = new nn7[1];
                            nn7VarArr[z4 ? 1 : 0] = ps5Var;
                            a = new pn7(nn7VarArr);
                        } else {
                            nn7[] nn7VarArr2 = new nn7[1];
                            nn7VarArr2[z4 ? 1 : 0] = ps5Var;
                            a = pn7Var.a(nn7VarArr2);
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
                int v = this.c.v(y2);
                hs4 a4 = y2.a();
                a4.W = v;
                is4 is4Var = new is4(a4);
                if (i4 != i3) {
                    hs4 a5 = is4Var.a();
                    a5.m = Integer.toString(i3);
                    is4Var = new is4(a5);
                }
                String num = Integer.toString(i4);
                is4[] is4VarArr = new is4[1];
                is4VarArr[z4 ? 1 : 0] = is4Var;
                secVarArr[i4] = new sec(num, is4VarArr);
                this.M[i4].K(this.X);
                i4++;
                z3 = z4 ? 1 : 0;
            }
            tec tecVar = new tec(secVarArr);
            ?? obj = new Object();
            obj.a = tecVar;
            obj.b = zArr;
            int i7 = tecVar.a;
            obj.c = new boolean[i7];
            obj.d = new boolean[i7];
            this.S = obj;
            if (this.R && this.U == -9223372036854775807L) {
                this.U = j;
                this.T = new z69(this, this.T);
            }
            this.h.v(this.U, this.T, this.V);
            this.P = true;
            g17 g17Var = this.J;
            g17Var.getClass();
            g17Var.a(this);
        }
    }

    public final void y(int i) {
        f();
        xcd xcdVar = this.S;
        boolean[] zArr = (boolean[]) xcdVar.d;
        if (!zArr[i]) {
            is4 is4Var = ((tec) xcdVar.a).a(i).d[0];
            this.e.i(yn7.h(is4Var.t), is4Var, 0, null, this.f0);
            zArr[i] = true;
        }
    }

    public final void z(int i) {
        f();
        if (this.h0) {
            if ((!this.Q || ((boolean[]) this.S.b)[i]) && !this.M[i].A(false)) {
                this.g0 = 0L;
                this.h0 = false;
                this.Z = true;
                this.f0 = 0L;
                this.i0 = 0;
                for (r3a r3aVar : this.M) {
                    r3aVar.G(false);
                }
                g17 g17Var = this.J;
                g17Var.getClass();
                g17Var.f(this);
            }
        }
    }
}
