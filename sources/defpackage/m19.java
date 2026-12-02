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
public final class m19 implements ux6, ha4, le6, pe6, hy9 {
    public static final Map l0;
    public static final dr4 m0;
    public final o17 E;
    public final jt2 F;
    public final g19 G;
    public final g19 H;
    public final Handler I;
    public tx6 J;
    public mp5 K;
    public i19[] L;
    public iy9[] M;
    public l19[] N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public hea S;
    public k4a T;
    public long U;
    public boolean V;
    public byte W;
    public final long X = Long.MIN_VALUE;
    public boolean Y;
    public boolean Z;
    public final Uri a;
    public boolean a0;
    public final g93 b;
    public boolean b0;
    public final qt3 c;
    public int c0;
    public final rdf d;
    public final ArrayList d0;
    public final wp e;
    public boolean e0;
    public final nt3 f;
    public long f0;
    public long g0;
    public final o19 h;
    public boolean h0;
    public int i0;
    public boolean j0;
    public boolean k0;
    public final o17 n;
    public final String r;
    public final long s;
    public final dr4 w;
    public final long x;
    public final o17 y;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        l0 = DesugarCollections.unmodifiableMap(hashMap);
        cr4 cr4Var = new cr4();
        cr4Var.a = "icy";
        cr4Var.s = jk7.n("application/x-icy");
        m0 = new dr4(cr4Var);
    }

    public m19(Uri uri, g93 g93Var, o17 o17Var, qt3 qt3Var, nt3 nt3Var, rdf rdfVar, wp wpVar, o19 o19Var, o17 o17Var2, String str, int i, dr4 dr4Var, long j, bf9 bf9Var) {
        o17 o17Var3;
        this.a = uri;
        this.b = g93Var;
        this.c = qt3Var;
        this.f = nt3Var;
        this.d = rdfVar;
        this.e = wpVar;
        this.h = o19Var;
        this.n = o17Var2;
        this.r = str;
        this.s = i;
        this.w = dr4Var;
        if (bf9Var != null) {
            o17Var3 = new o17(bf9Var, (byte) 5);
        } else {
            o17Var3 = new o17("ProgressiveMediaPeriod");
        }
        this.y = o17Var3;
        this.E = o17Var;
        this.x = j;
        this.F = new jt2();
        this.G = new g19(this, (byte) 1);
        this.H = new g19(this, (byte) 2);
        this.I = hic.q(null);
        this.N = new l19[0];
        this.M = new iy9[0];
        this.L = new i19[0];
        this.d0 = new ArrayList();
        this.g0 = -9223372036854775807L;
        this.W = (byte) 1;
    }

    public final void A() {
        j19 j19Var = new j19(this, this.a, this.b, this.E, this, this.F);
        if (this.P) {
            w2f.p(p());
            long j = this.X;
            if (j == Long.MIN_VALUE) {
                j = this.U;
            }
            if (j != -9223372036854775807L && this.g0 > j) {
                this.j0 = true;
                this.g0 = -9223372036854775807L;
                return;
            }
            k4a k4aVar = this.T;
            k4aVar.getClass();
            long j2 = k4aVar.e(this.g0).a.b;
            long j3 = this.g0;
            j19Var.h.a = j2;
            j19Var.s = j3;
            j19Var.r = true;
            j19Var.y = false;
            for (iy9 iy9Var : this.M) {
                iy9Var.t = this.g0;
            }
            this.g0 = -9223372036854775807L;
        }
        this.i0 = i();
        this.y.y0(j19Var, this, this.d.v3(this.W));
    }

    @Override
    public final void B() {
        this.O = true;
        this.I.post(this.G);
    }

    public final boolean C() {
        if (!this.Z && !p()) {
            return false;
        }
        return true;
    }

    @Override
    public final void R0(oe6 oe6Var, long j, long j2, int i) {
        j19 j19Var = (j19) oe6Var;
        u7b u7bVar = j19Var.c;
        ie6 ie6Var = new ie6(j19Var.a, j19Var.w, j);
        if (i != 0) {
            ie6Var.d = u7bVar.c;
            ie6Var.e = u7bVar.d;
            ie6Var.f = j2;
            ie6Var.g = u7bVar.b;
        }
        this.e.v(new je6(ie6Var), 1, -1, null, 0, null, j19Var.s, this.U, i);
    }

    @Override
    public final void a() {
        this.I.post(this.G);
    }

    @Override
    public final void b() {
        iy9[] iy9VarArr;
        for (iy9 iy9Var : this.M) {
            iy9Var.G(true);
            kt3 kt3Var = iy9Var.h;
            if (kt3Var != null) {
                kt3Var.c(iy9Var.e);
                iy9Var.h = null;
                iy9Var.g = null;
            }
        }
        o17 o17Var = this.E;
        fa4 fa4Var = (fa4) o17Var.c;
        if (fa4Var != null) {
            fa4Var.release();
            o17Var.c = null;
        }
        o17Var.d = null;
    }

    @Override
    public final long c(f94[] f94VarArr, boolean[] zArr, ky9[] ky9VarArr, boolean[] zArr2, long j) {
        boolean z;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        boolean[] zArr3;
        s7c s7cVar;
        f94 f94Var;
        boolean z4;
        boolean z5;
        boolean z6;
        f94[] f94VarArr2 = f94VarArr;
        long j2 = j;
        g();
        hea heaVar = this.S;
        s7c s7cVar2 = (s7c) heaVar.a;
        boolean[] zArr4 = (boolean[]) heaVar.c;
        int i = this.c0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            z = true;
            if (i3 < f94VarArr2.length) {
                f94 f94Var2 = f94VarArr2[i3];
                if (f94Var2 != null && Objects.equals(s7cVar2.a(s7cVar2.b(f94Var2.c())).d[0].t, "application/x-itut-t35")) {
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
            int length = f94VarArr2.length;
            arrayList = this.d0;
            if (i4 >= length) {
                break;
            }
            ky9 ky9Var = ky9VarArr[i4];
            if (ky9Var != null && (f94VarArr2[i4] == null || !zArr[i4] || (z2 && (ky9Var instanceof h77)))) {
                if (ky9Var instanceof h77) {
                    h77 h77Var = (h77) ky9Var;
                    arrayList.remove(h77Var);
                    int i5 = h77Var.a.a;
                    w2f.p(zArr4[i5]);
                    this.c0--;
                    zArr4[i5] = false;
                    int i6 = h77Var.b.a;
                    w2f.p(zArr4[i6]);
                    this.c0--;
                    zArr4[i6] = false;
                } else {
                    int i7 = ((k19) ky9Var).a;
                    w2f.p(zArr4[i7]);
                    this.c0--;
                    zArr4[i7] = false;
                }
                ky9VarArr[i4] = null;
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
        while (i8 < f94VarArr2.length) {
            if (ky9VarArr[i8] == null && (f94Var = f94VarArr2[i8]) != null) {
                if (f94Var.length() == z) {
                    z4 = z;
                } else {
                    z4 = i2;
                }
                w2f.p(z4);
                if (f94Var.j(i2) == 0) {
                    z5 = z;
                } else {
                    z5 = i2;
                }
                w2f.p(z5);
                int b = s7cVar2.b(f94Var.c());
                w2f.p(!zArr4[b]);
                boolean z8 = z;
                this.c0++;
                zArr4[b] = z8;
                z7 |= f94Var.n().z;
                int i9 = i2;
                k19 k19Var = new k19(this, b, f94Var.n().z);
                if (Build.VERSION.SDK_INT >= 37 && !z2 && jk7.m(f94Var.n().t)) {
                    int i10 = i9;
                    while (i10 < s7cVar2.a) {
                        if (im2.e(s7cVar2.a(i10).d[i9])) {
                            w2f.p(!zArr4[i10]);
                            this.c0++;
                            zArr4[i10] = z8;
                            zArr3 = zArr4;
                            s7cVar = s7cVar2;
                            ?? h77Var2 = new h77(k19Var, new k19(this, i10, i9), f94Var.n());
                            arrayList.add(h77Var2);
                            k19Var = h77Var2;
                            break;
                        }
                        i10++;
                        i9 = 0;
                    }
                }
                zArr3 = zArr4;
                s7cVar = s7cVar2;
                ky9VarArr[i8] = k19Var;
                zArr2[i8] = z8;
                if (!z3) {
                    iy9 iy9Var = this.M[b];
                    if (iy9Var.v() != 0 && !iy9Var.J(j2, z8)) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z3 = z6;
                }
            } else {
                zArr3 = zArr4;
                s7cVar = s7cVar2;
            }
            i8++;
            f94VarArr2 = f94VarArr;
            zArr4 = zArr3;
            s7cVar2 = s7cVar;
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
            o17 o17Var = this.y;
            if (o17Var.Z()) {
                for (iy9 iy9Var2 : this.M) {
                    iy9Var2.l();
                }
                o17Var.w();
            } else {
                boolean z9 = false;
                this.j0 = false;
                iy9[] iy9VarArr = this.M;
                int length2 = iy9VarArr.length;
                int i11 = 0;
                while (i11 < length2) {
                    iy9VarArr[i11].G(z9);
                    i11++;
                    z9 = false;
                }
            }
        } else if (z3) {
            j2 = k(j2);
            for (int i12 = 0; i12 < ky9VarArr.length; i12++) {
                ky9 ky9Var2 = ky9VarArr[i12];
                if (ky9Var2 != null) {
                    zArr2[i12] = true;
                    if (ky9Var2 instanceof h77) {
                        h77 h77Var3 = (h77) ky9Var2;
                        h77Var3.e.clear();
                        h77Var3.h = null;
                        h77Var3.n = -9223372036854775807L;
                        h77Var3.r = false;
                        h77Var3.s = false;
                        h77Var3.d.clear();
                    }
                }
            }
        }
        this.Y = true;
        return j2;
    }

    @Override
    public final me6 c2(oe6 oe6Var, long j, long j2, IOException iOException, int i) {
        long min;
        int i2;
        me6 me6Var;
        k4a k4aVar;
        j19 j19Var = (j19) oe6Var;
        u7b u7bVar = j19Var.c;
        ie6 ie6Var = new ie6(j19Var.a, j19Var.w, j);
        ie6Var.d = u7bVar.c;
        ie6Var.e = u7bVar.d;
        ie6Var.f = j2;
        ie6Var.g = u7bVar.b;
        je6 je6Var = new je6(ie6Var);
        String str = hic.a;
        this.d.getClass();
        for (Throwable th = iOException; th != null; th = th.getCause()) {
            if ((th instanceof g38) || (th instanceof FileNotFoundException) || (th instanceof fm5) || (th instanceof qe6) || ((th instanceof j93) && ((j93) th).a == 2008)) {
                min = -9223372036854775807L;
                break;
            }
        }
        min = Math.min((i - 1) * 1000, 5000);
        if (min == -9223372036854775807L) {
            me6Var = o17.E;
        } else {
            int i3 = i();
            if (i3 > this.i0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            if (!this.e0 && ((k4aVar = this.T) == null || k4aVar.h() == -9223372036854775807L)) {
                if (this.P && !C()) {
                    this.h0 = true;
                    me6Var = o17.y;
                } else {
                    this.Z = this.P;
                    this.f0 = 0L;
                    this.i0 = 0;
                    for (iy9 iy9Var : this.M) {
                        iy9Var.G(false);
                    }
                    j19Var.h.a = 0L;
                    j19Var.s = 0L;
                    j19Var.r = true;
                    j19Var.y = false;
                }
            } else {
                this.i0 = i3;
            }
            me6Var = new me6(i2, min);
        }
        this.e.r(je6Var, 1, -1, null, 0, null, j19Var.s, this.U, iOException, !me6Var.a());
        return me6Var;
    }

    @Override
    public final void d() {
        this.b0 = true;
    }

    @Override
    public final long e() {
        return s();
    }

    @Override
    public final v7c e0(int i, int i2) {
        return y(new l19(i, false));
    }

    @Override
    public final boolean f() {
        boolean z;
        if (!this.j0 && this.y.Z()) {
            jt2 jt2Var = this.F;
            synchronized (jt2Var) {
                z = jt2Var.b;
            }
            if (z) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void f0(oe6 oe6Var, long j, long j2) {
        long j3;
        j19 j19Var = (j19) oe6Var;
        if (this.U == -9223372036854775807L && this.T != null) {
            long m = m(true);
            if (m == Long.MIN_VALUE) {
                j3 = 0;
            } else {
                j3 = m + 10000;
            }
            this.U = j3;
            this.h.v(j3, this.T, this.V);
        }
        u7b u7bVar = j19Var.c;
        ie6 ie6Var = new ie6(j19Var.a, j19Var.w, j);
        ie6Var.d = u7bVar.c;
        ie6Var.e = u7bVar.d;
        ie6Var.f = j2;
        ie6Var.g = u7bVar.b;
        je6 je6Var = new je6(ie6Var);
        this.d.getClass();
        this.e.q(je6Var, 1, -1, null, 0, null, j19Var.s, this.U);
        this.j0 = true;
        tx6 tx6Var = this.J;
        tx6Var.getClass();
        tx6Var.t(this);
    }

    public final void g() {
        w2f.p(this.P);
        this.S.getClass();
        this.T.getClass();
    }

    @Override
    public final long h(long j, l4a l4aVar) {
        g();
        if (!this.T.c()) {
            return 0L;
        }
        j4a e = this.T.e(j);
        return l4aVar.a(j, e.a.a, e.b.a);
    }

    public final int i() {
        int i = 0;
        for (iy9 iy9Var : this.M) {
            i += iy9Var.z();
        }
        return i;
    }

    @Override
    public final void j() {
        int v3 = this.d.v3(this.W);
        o17 o17Var = this.y;
        IOException iOException = (IOException) o17Var.d;
        if (iOException == null) {
            ne6 ne6Var = (ne6) o17Var.c;
            if (ne6Var != null) {
                if (v3 == Integer.MIN_VALUE) {
                    v3 = ne6Var.a;
                }
                IOException iOException2 = ne6Var.e;
                if (iOException2 != null && ne6Var.f > v3) {
                    throw iOException2;
                }
            }
            if (this.j0 && !this.P) {
                throw g38.a("Loading finished before preparation is complete.", null);
            }
            return;
        }
        throw iOException;
    }

    @Override
    public final long k(long j) {
        boolean z;
        int i;
        ArrayList arrayList = this.d0;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            h77 h77Var = (h77) obj;
            h77Var.e.clear();
            h77Var.h = null;
            h77Var.n = -9223372036854775807L;
            h77Var.r = false;
            h77Var.s = false;
            h77Var.d.clear();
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
        if (p()) {
            this.g0 = j;
            return j;
        }
        byte b = this.W;
        o17 o17Var = this.y;
        if (b != 7 && (this.j0 || o17Var.Z())) {
            int length = this.M.length;
            for (int i3 = 0; i3 < length; i3++) {
                iy9 iy9Var = this.M[i3];
                if (!this.L[i3].d.get()) {
                    if (this.R) {
                        iy9Var.I(iy9Var.q);
                    } else {
                        long r = iy9Var.r();
                        if (r != Long.MIN_VALUE && j <= r && (i = iy9Var.q) == 0 && z) {
                            iy9Var.I(i);
                        } else if (iy9Var.J(j, this.j0)) {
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
        if (o17Var.Z()) {
            for (iy9 iy9Var2 : this.M) {
                iy9Var2.l();
            }
            o17Var.w();
            return j;
        }
        o17Var.d = null;
        for (iy9 iy9Var3 : this.M) {
            iy9Var3.G(false);
        }
        return j;
    }

    @Override
    public final void l(long j) {
        if (!this.R) {
            g();
            if (!p()) {
                boolean[] zArr = (boolean[]) this.S.c;
                int length = this.M.length;
                for (int i = 0; i < length; i++) {
                    this.M[i].k(j, zArr[i]);
                }
            }
        }
    }

    public final long m(boolean z) {
        long j = Long.MIN_VALUE;
        for (int i = 0; i < this.M.length; i++) {
            if (!z) {
                hea heaVar = this.S;
                heaVar.getClass();
                if (!((boolean[]) heaVar.c)[i]) {
                }
            }
            j = Math.max(j, this.M[i].s());
        }
        return j;
    }

    @Override
    public final void m0(k4a k4aVar) {
        this.I.post(new ns8(this, k4aVar, (byte) 24));
    }

    @Override
    public final long n() {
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
    public final void o(tx6 tx6Var, long j) {
        this.J = tx6Var;
        dr4 dr4Var = this.w;
        if (dr4Var != null) {
            e0(0, 3).g(dr4Var);
            z(new ft5(-9223372036854775807L, new long[]{0}, new long[]{0}));
            B();
            this.g0 = j;
            return;
        }
        this.F.e();
        A();
    }

    public final boolean p() {
        if (this.g0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    @Override
    public final s7c q() {
        g();
        return (s7c) this.S.a;
    }

    @Override
    public final boolean r(xe6 xe6Var) {
        if (!this.j0) {
            o17 o17Var = this.y;
            if (!o17Var.V() && !this.h0) {
                if ((!this.P && this.w == null) || this.c0 != 0) {
                    boolean e = this.F.e();
                    if (!o17Var.Z()) {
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
    public final long s() {
        long j;
        boolean z;
        g();
        if (this.j0 || this.c0 == 0) {
            return Long.MIN_VALUE;
        }
        if (p()) {
            return this.g0;
        }
        if (this.Q) {
            int length = this.M.length;
            j = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                hea heaVar = this.S;
                if (((boolean[]) heaVar.b)[i] && ((boolean[]) heaVar.c)[i]) {
                    iy9 iy9Var = this.M[i];
                    synchronized (iy9Var) {
                        z = iy9Var.z;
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
            j = m(false);
        }
        if (j == Long.MIN_VALUE) {
            return this.f0;
        }
        return j;
    }

    public final void t() {
        boolean z;
        boolean z2;
        ak7 a;
        char c;
        long j = this.x;
        if (!this.k0 && !this.P && this.O && this.T != null) {
            boolean z3 = false;
            for (iy9 iy9Var : this.M) {
                if (iy9Var.y() == null) {
                    return;
                }
            }
            jt2 jt2Var = this.F;
            synchronized (jt2Var) {
                jt2Var.b = false;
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
                dr4 y = this.M[i2].y();
                y.getClass();
                int h = jk7.h(y.t);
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
            r7c[] r7cVarArr = new r7c[length];
            boolean[] zArr = new boolean[length];
            int i4 = 0;
            while (i4 < length) {
                dr4 y2 = this.M[i4].y();
                y2.getClass();
                String str = y2.t;
                boolean i5 = jk7.i(str);
                if (!i5 && !jk7.m(str)) {
                    z = z3;
                } else {
                    z = true;
                }
                zArr[i4] = z;
                boolean z4 = z3;
                this.Q |= z;
                boolean k = jk7.k(str);
                if (j != -9223372036854775807L && length == 1 && k) {
                    z2 = true;
                } else {
                    z2 = z4 ? 1 : 0;
                }
                this.R = z2;
                mp5 mp5Var = this.K;
                if (mp5Var != null) {
                    int i6 = mp5Var.a;
                    if (i5 || this.N[i4].b) {
                        ak7 ak7Var = y2.m;
                        if (ak7Var == null) {
                            yj7[] yj7VarArr = new yj7[1];
                            yj7VarArr[z4 ? 1 : 0] = mp5Var;
                            a = new ak7(yj7VarArr);
                        } else {
                            yj7[] yj7VarArr2 = new yj7[1];
                            yj7VarArr2[z4 ? 1 : 0] = mp5Var;
                            a = ak7Var.a(yj7VarArr2);
                        }
                        cr4 a2 = y2.a();
                        a2.l = a;
                        y2 = new dr4(a2);
                    }
                    if (i5 && y2.i == -1 && y2.j == -1 && i6 != -1) {
                        cr4 a3 = y2.a();
                        a3.i = i6;
                        y2 = new dr4(a3);
                    }
                }
                int x = this.c.x(y2);
                cr4 a4 = y2.a();
                a4.W = x;
                dr4 dr4Var = new dr4(a4);
                if (i4 != i3) {
                    cr4 a5 = dr4Var.a();
                    a5.m = Integer.toString(i3);
                    dr4Var = new dr4(a5);
                }
                String num = Integer.toString(i4);
                dr4[] dr4VarArr = new dr4[1];
                dr4VarArr[z4 ? 1 : 0] = dr4Var;
                r7cVarArr[i4] = new r7c(num, dr4VarArr);
                this.M[i4].K(this.X);
                i4++;
                z3 = z4 ? 1 : 0;
            }
            s7c s7cVar = new s7c(r7cVarArr);
            ?? obj = new Object();
            obj.a = s7cVar;
            obj.b = zArr;
            int i7 = s7cVar.a;
            obj.c = new boolean[i7];
            obj.d = new boolean[i7];
            this.S = obj;
            if (this.R && this.U == -9223372036854775807L) {
                this.U = j;
                this.T = new h19(this, this.T);
            }
            this.h.v(this.U, this.T, this.V);
            this.P = true;
            tx6 tx6Var = this.J;
            tx6Var.getClass();
            tx6Var.a(this);
        }
    }

    @Override
    public final void u(long j) {
        boolean z;
        if (this.c0 > 0 && !p()) {
            boolean z2 = false;
            if (this.X != Long.MIN_VALUE) {
                g();
                boolean z3 = true;
                int i = 0;
                while (true) {
                    iy9[] iy9VarArr = this.M;
                    if (i >= iy9VarArr.length) {
                        break;
                    }
                    hea heaVar = this.S;
                    if (((boolean[]) heaVar.c)[i] && (((boolean[]) heaVar.b)[i] || !this.Q)) {
                        iy9 iy9Var = iy9VarArr[i];
                        synchronized (iy9Var) {
                            if (iy9Var.x != -1) {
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

    public final void v(int i) {
        g();
        hea heaVar = this.S;
        boolean[] zArr = (boolean[]) heaVar.d;
        if (!zArr[i]) {
            dr4 dr4Var = ((s7c) heaVar.a).a(i).d[0];
            this.e.i(jk7.h(dr4Var.t), dr4Var, 0, null, this.f0);
            zArr[i] = true;
        }
    }

    @Override
    public final void w(oe6 oe6Var, long j, long j2, boolean z) {
        j19 j19Var = (j19) oe6Var;
        u7b u7bVar = j19Var.c;
        ie6 ie6Var = new ie6(j19Var.a, j19Var.w, j);
        ie6Var.d = u7bVar.c;
        ie6Var.e = u7bVar.d;
        ie6Var.f = j2;
        ie6Var.g = u7bVar.b;
        je6 je6Var = new je6(ie6Var);
        this.d.getClass();
        this.e.o(je6Var, 1, -1, null, 0, null, j19Var.s, this.U);
        if (!z) {
            for (iy9 iy9Var : this.M) {
                iy9Var.G(false);
            }
            if (this.c0 > 0) {
                tx6 tx6Var = this.J;
                tx6Var.getClass();
                tx6Var.t(this);
            }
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
                for (iy9 iy9Var : this.M) {
                    iy9Var.G(false);
                }
                tx6 tx6Var = this.J;
                tx6Var.getClass();
                tx6Var.t(this);
            }
        }
    }

    public final v7c y(l19 l19Var) {
        int length = this.M.length;
        for (int i = 0; i < length; i++) {
            if (l19Var.equals(this.N[i])) {
                return this.M[i];
            }
        }
        if (this.O) {
            bmd.f("ProgressiveMediaPeriod", "Extractor added new track (id=" + l19Var.a + ") after finishing tracks.");
            return new qq3();
        }
        iy9 iy9Var = new iy9(this.n, this.c, this.f);
        i19 i19Var = new i19(iy9Var);
        iy9Var.f = this;
        int i2 = length + 1;
        l19[] l19VarArr = (l19[]) Arrays.copyOf(this.N, i2);
        l19VarArr[length] = l19Var;
        String str = hic.a;
        this.N = l19VarArr;
        iy9[] iy9VarArr = (iy9[]) Arrays.copyOf(this.M, i2);
        iy9VarArr[length] = iy9Var;
        this.M = iy9VarArr;
        i19[] i19VarArr = (i19[]) Arrays.copyOf(this.L, i2);
        i19VarArr[length] = i19Var;
        this.L = i19VarArr;
        return i19Var;
    }

    public final void z(k4a k4aVar) {
        k4a nd0Var;
        boolean z;
        if (this.K == null) {
            nd0Var = k4aVar;
        } else {
            nd0Var = new nd0(-9223372036854775807L);
        }
        this.T = nd0Var;
        this.U = k4aVar.h();
        byte b = 1;
        if (!this.e0 && k4aVar.h() == -9223372036854775807L) {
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
            this.h.v(this.U, k4aVar, z);
        } else {
            t();
        }
    }
}
