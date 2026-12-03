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
public final class m19 implements vx6, ha4, me6, qe6, hy9 {
    public static final Map l0;
    public static final er4 m0;
    public final p17 E;
    public final kt2 F;
    public final g19 G;
    public final g19 H;
    public final Handler I;
    public ux6 J;
    public np5 K;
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
    public final h93 b;
    public boolean b0;
    public final rt3 c;
    public int c0;
    public final qdf d;
    public final ArrayList d0;
    public final xp e;
    public boolean e0;
    public final ot3 f;
    public long f0;
    public long g0;
    public final o19 h;
    public boolean h0;
    public int i0;
    public boolean j0;
    public boolean k0;
    public final p17 n;
    public final String r;
    public final long s;
    public final er4 w;
    public final long x;
    public final p17 y;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        l0 = DesugarCollections.unmodifiableMap(hashMap);
        dr4 dr4Var = new dr4();
        dr4Var.a = "icy";
        dr4Var.s = jk7.n("application/x-icy");
        m0 = new er4(dr4Var);
    }

    public m19(Uri uri, h93 h93Var, p17 p17Var, rt3 rt3Var, ot3 ot3Var, qdf qdfVar, xp xpVar, o19 o19Var, p17 p17Var2, String str, int i, er4 er4Var, long j, bf9 bf9Var) {
        p17 p17Var3;
        this.a = uri;
        this.b = h93Var;
        this.c = rt3Var;
        this.f = ot3Var;
        this.d = qdfVar;
        this.e = xpVar;
        this.h = o19Var;
        this.n = p17Var2;
        this.r = str;
        this.s = i;
        this.w = er4Var;
        if (bf9Var != null) {
            p17Var3 = new p17(bf9Var, (byte) 5);
        } else {
            p17Var3 = new p17("ProgressiveMediaPeriod");
        }
        this.y = p17Var3;
        this.E = p17Var;
        this.x = j;
        this.F = new kt2();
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
            v2f.p(p());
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
    public final void R0(pe6 pe6Var, long j, long j2, int i) {
        j19 j19Var = (j19) pe6Var;
        u7b u7bVar = j19Var.c;
        je6 je6Var = new je6(j19Var.a, j19Var.w, j);
        if (i != 0) {
            je6Var.d = u7bVar.c;
            je6Var.e = u7bVar.d;
            je6Var.f = j2;
            je6Var.g = u7bVar.b;
        }
        this.e.v(new ke6(je6Var), 1, -1, null, 0, null, j19Var.s, this.U, i);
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
            lt3 lt3Var = iy9Var.h;
            if (lt3Var != null) {
                lt3Var.c(iy9Var.e);
                iy9Var.h = null;
                iy9Var.g = null;
            }
        }
        p17 p17Var = this.E;
        fa4 fa4Var = (fa4) p17Var.c;
        if (fa4Var != null) {
            fa4Var.release();
            p17Var.c = null;
        }
        p17Var.d = null;
    }

    @Override
    public final long c(g94[] g94VarArr, boolean[] zArr, ky9[] ky9VarArr, boolean[] zArr2, long j) {
        boolean z;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        boolean[] zArr3;
        s7c s7cVar;
        g94 g94Var;
        boolean z4;
        boolean z5;
        boolean z6;
        g94[] g94VarArr2 = g94VarArr;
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
            if (i3 < g94VarArr2.length) {
                g94 g94Var2 = g94VarArr2[i3];
                if (g94Var2 != null && Objects.equals(s7cVar2.a(s7cVar2.b(g94Var2.c())).d[0].t, "application/x-itut-t35")) {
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
            int length = g94VarArr2.length;
            arrayList = this.d0;
            if (i4 >= length) {
                break;
            }
            ky9 ky9Var = ky9VarArr[i4];
            if (ky9Var != null && (g94VarArr2[i4] == null || !zArr[i4] || (z2 && (ky9Var instanceof i77)))) {
                if (ky9Var instanceof i77) {
                    i77 i77Var = (i77) ky9Var;
                    arrayList.remove(i77Var);
                    int i5 = i77Var.a.a;
                    v2f.p(zArr4[i5]);
                    this.c0--;
                    zArr4[i5] = false;
                    int i6 = i77Var.b.a;
                    v2f.p(zArr4[i6]);
                    this.c0--;
                    zArr4[i6] = false;
                } else {
                    int i7 = ((k19) ky9Var).a;
                    v2f.p(zArr4[i7]);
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
        while (i8 < g94VarArr2.length) {
            if (ky9VarArr[i8] == null && (g94Var = g94VarArr2[i8]) != null) {
                if (g94Var.length() == z) {
                    z4 = z;
                } else {
                    z4 = i2;
                }
                v2f.p(z4);
                if (g94Var.j(i2) == 0) {
                    z5 = z;
                } else {
                    z5 = i2;
                }
                v2f.p(z5);
                int b = s7cVar2.b(g94Var.c());
                v2f.p(!zArr4[b]);
                boolean z8 = z;
                this.c0++;
                zArr4[b] = z8;
                z7 |= g94Var.n().z;
                int i9 = i2;
                k19 k19Var = new k19(this, b, g94Var.n().z);
                if (Build.VERSION.SDK_INT >= 37 && !z2 && jk7.m(g94Var.n().t)) {
                    int i10 = i9;
                    while (i10 < s7cVar2.a) {
                        if (jm2.e(s7cVar2.a(i10).d[i9])) {
                            v2f.p(!zArr4[i10]);
                            this.c0++;
                            zArr4[i10] = z8;
                            zArr3 = zArr4;
                            s7cVar = s7cVar2;
                            ?? i77Var2 = new i77(k19Var, new k19(this, i10, i9), g94Var.n());
                            arrayList.add(i77Var2);
                            k19Var = i77Var2;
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
            g94VarArr2 = g94VarArr;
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
            p17 p17Var = this.y;
            if (p17Var.Z()) {
                for (iy9 iy9Var2 : this.M) {
                    iy9Var2.l();
                }
                p17Var.w();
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
                    if (ky9Var2 instanceof i77) {
                        i77 i77Var3 = (i77) ky9Var2;
                        i77Var3.e.clear();
                        i77Var3.h = null;
                        i77Var3.n = -9223372036854775807L;
                        i77Var3.r = false;
                        i77Var3.s = false;
                        i77Var3.d.clear();
                    }
                }
            }
        }
        this.Y = true;
        return j2;
    }

    @Override
    public final ne6 c2(pe6 pe6Var, long j, long j2, IOException iOException, int i) {
        long min;
        int i2;
        ne6 ne6Var;
        k4a k4aVar;
        j19 j19Var = (j19) pe6Var;
        u7b u7bVar = j19Var.c;
        je6 je6Var = new je6(j19Var.a, j19Var.w, j);
        je6Var.d = u7bVar.c;
        je6Var.e = u7bVar.d;
        je6Var.f = j2;
        je6Var.g = u7bVar.b;
        ke6 ke6Var = new ke6(je6Var);
        String str = hic.a;
        this.d.getClass();
        for (Throwable th = iOException; th != null; th = th.getCause()) {
            if ((th instanceof g38) || (th instanceof FileNotFoundException) || (th instanceof gm5) || (th instanceof re6) || ((th instanceof k93) && ((k93) th).a == 2008)) {
                min = -9223372036854775807L;
                break;
            }
        }
        min = Math.min((i - 1) * 1000, 5000);
        if (min == -9223372036854775807L) {
            ne6Var = p17.E;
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
                    ne6Var = p17.y;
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
            ne6Var = new ne6(i2, min);
        }
        this.e.r(ke6Var, 1, -1, null, 0, null, j19Var.s, this.U, iOException, !ne6Var.a());
        return ne6Var;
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
            kt2 kt2Var = this.F;
            synchronized (kt2Var) {
                z = kt2Var.b;
            }
            if (z) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void f0(pe6 pe6Var, long j, long j2) {
        long j3;
        j19 j19Var = (j19) pe6Var;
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
        je6 je6Var = new je6(j19Var.a, j19Var.w, j);
        je6Var.d = u7bVar.c;
        je6Var.e = u7bVar.d;
        je6Var.f = j2;
        je6Var.g = u7bVar.b;
        ke6 ke6Var = new ke6(je6Var);
        this.d.getClass();
        this.e.q(ke6Var, 1, -1, null, 0, null, j19Var.s, this.U);
        this.j0 = true;
        ux6 ux6Var = this.J;
        ux6Var.getClass();
        ux6Var.t(this);
    }

    public final void g() {
        v2f.p(this.P);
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
        p17 p17Var = this.y;
        IOException iOException = (IOException) p17Var.d;
        if (iOException == null) {
            oe6 oe6Var = (oe6) p17Var.c;
            if (oe6Var != null) {
                if (v3 == Integer.MIN_VALUE) {
                    v3 = oe6Var.a;
                }
                IOException iOException2 = oe6Var.e;
                if (iOException2 != null && oe6Var.f > v3) {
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
            i77 i77Var = (i77) obj;
            i77Var.e.clear();
            i77Var.h = null;
            i77Var.n = -9223372036854775807L;
            i77Var.r = false;
            i77Var.s = false;
            i77Var.d.clear();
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
        p17 p17Var = this.y;
        if (b != 7 && (this.j0 || p17Var.Z())) {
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
        if (p17Var.Z()) {
            for (iy9 iy9Var2 : this.M) {
                iy9Var2.l();
            }
            p17Var.w();
            return j;
        }
        p17Var.d = null;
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
    public final void o(ux6 ux6Var, long j) {
        this.J = ux6Var;
        er4 er4Var = this.w;
        if (er4Var != null) {
            e0(0, 3).g(er4Var);
            z(new gt5(-9223372036854775807L, new long[]{0}, new long[]{0}));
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
    public final boolean r(ye6 ye6Var) {
        if (!this.j0) {
            p17 p17Var = this.y;
            if (!p17Var.V() && !this.h0) {
                if ((!this.P && this.w == null) || this.c0 != 0) {
                    boolean e = this.F.e();
                    if (!p17Var.Z()) {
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
            kt2 kt2Var = this.F;
            synchronized (kt2Var) {
                kt2Var.b = false;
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
                er4 y = this.M[i2].y();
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
                er4 y2 = this.M[i4].y();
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
                np5 np5Var = this.K;
                if (np5Var != null) {
                    int i6 = np5Var.a;
                    if (i5 || this.N[i4].b) {
                        ak7 ak7Var = y2.m;
                        if (ak7Var == null) {
                            yj7[] yj7VarArr = new yj7[1];
                            yj7VarArr[z4 ? 1 : 0] = np5Var;
                            a = new ak7(yj7VarArr);
                        } else {
                            yj7[] yj7VarArr2 = new yj7[1];
                            yj7VarArr2[z4 ? 1 : 0] = np5Var;
                            a = ak7Var.a(yj7VarArr2);
                        }
                        dr4 a2 = y2.a();
                        a2.l = a;
                        y2 = new er4(a2);
                    }
                    if (i5 && y2.i == -1 && y2.j == -1 && i6 != -1) {
                        dr4 a3 = y2.a();
                        a3.i = i6;
                        y2 = new er4(a3);
                    }
                }
                int x = this.c.x(y2);
                dr4 a4 = y2.a();
                a4.W = x;
                er4 er4Var = new er4(a4);
                if (i4 != i3) {
                    dr4 a5 = er4Var.a();
                    a5.m = Integer.toString(i3);
                    er4Var = new er4(a5);
                }
                String num = Integer.toString(i4);
                er4[] er4VarArr = new er4[1];
                er4VarArr[z4 ? 1 : 0] = er4Var;
                r7cVarArr[i4] = new r7c(num, er4VarArr);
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
            ux6 ux6Var = this.J;
            ux6Var.getClass();
            ux6Var.a(this);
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
            er4 er4Var = ((s7c) heaVar.a).a(i).d[0];
            this.e.i(jk7.h(er4Var.t), er4Var, 0, null, this.f0);
            zArr[i] = true;
        }
    }

    @Override
    public final void w(pe6 pe6Var, long j, long j2, boolean z) {
        j19 j19Var = (j19) pe6Var;
        u7b u7bVar = j19Var.c;
        je6 je6Var = new je6(j19Var.a, j19Var.w, j);
        je6Var.d = u7bVar.c;
        je6Var.e = u7bVar.d;
        je6Var.f = j2;
        je6Var.g = u7bVar.b;
        ke6 ke6Var = new ke6(je6Var);
        this.d.getClass();
        this.e.o(ke6Var, 1, -1, null, 0, null, j19Var.s, this.U);
        if (!z) {
            for (iy9 iy9Var : this.M) {
                iy9Var.G(false);
            }
            if (this.c0 > 0) {
                ux6 ux6Var = this.J;
                ux6Var.getClass();
                ux6Var.t(this);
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
                ux6 ux6Var = this.J;
                ux6Var.getClass();
                ux6Var.t(this);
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
            amd.f("ProgressiveMediaPeriod", "Extractor added new track (id=" + l19Var.a + ") after finishing tracks.");
            return new rq3();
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
        k4a od0Var;
        boolean z;
        if (this.K == null) {
            od0Var = k4aVar;
        } else {
            od0Var = new od0(-9223372036854775807L);
        }
        this.T = od0Var;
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
