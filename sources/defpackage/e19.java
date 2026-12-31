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
public final class e19 implements px6, y94, wd6, ae6, xw9 {
    public static final Map o0;
    public static final qq4 p0;
    public final f17 H;
    public final bs2 I;
    public final y09 J;
    public final y09 K;
    public final Handler L;
    public ox6 M;
    public ap5 N;
    public a19[] O;
    public yw9[] P;
    public d19[] Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public r7g V;
    public a3a W;
    public long X;
    public boolean Y;
    public byte Z;
    public final Uri a;
    public long a0 = Long.MIN_VALUE;
    public final t73 b;
    public boolean b0;
    public final pt3 c;
    public boolean c0;
    public final rfi d;
    public boolean d0;
    public final yq e;
    public boolean e0;
    public final mt3 f;
    public int f0;
    public final ArrayList g0;
    public final g19 h;
    public boolean h0;
    public long i0;
    public long j0;
    public boolean k0;
    public int l0;
    public boolean m0;
    public final oh2 n;
    public boolean n0;
    public final String r;
    public final long s;
    public final qq4 w;
    public final long x;
    public final f17 y;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        o0 = DesugarCollections.unmodifiableMap(hashMap);
        pq4 pq4Var = new pq4();
        pq4Var.a = "icy";
        pq4Var.s = rj7.n("application/x-icy");
        p0 = new qq4(pq4Var);
    }

    public e19(Uri uri, t73 t73Var, f17 f17Var, pt3 pt3Var, mt3 mt3Var, rfi rfiVar, yq yqVar, g19 g19Var, oh2 oh2Var, String str, int i, qq4 qq4Var, long j, ee9 ee9Var) {
        f17 f17Var2;
        this.a = uri;
        this.b = t73Var;
        this.c = pt3Var;
        this.f = mt3Var;
        this.d = rfiVar;
        this.e = yqVar;
        this.h = g19Var;
        this.n = oh2Var;
        this.r = str;
        this.s = i;
        this.w = qq4Var;
        if (ee9Var != null) {
            f17Var2 = new f17(ee9Var, (byte) 5);
        } else {
            f17Var2 = new f17("ProgressiveMediaPeriod");
        }
        this.y = f17Var2;
        this.H = f17Var;
        this.x = j;
        this.I = new bs2();
        this.J = new y09(this, (byte) 1);
        this.K = new y09(this, (byte) 2);
        this.L = pjf.r(null);
        this.Q = new d19[0];
        this.P = new yw9[0];
        this.O = new a19[0];
        this.g0 = new ArrayList();
        this.j0 = -9223372036854775807L;
        this.Z = (byte) 1;
    }

    @Override
    public final void A(zd6 zd6Var, long j, long j2) {
        long j3;
        b19 b19Var = (b19) zd6Var;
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
        w4b w4bVar = b19Var.c;
        td6 td6Var = new td6(b19Var.a, b19Var.w, j);
        td6Var.d = w4bVar.c;
        td6Var.e = w4bVar.d;
        td6Var.f = j2;
        td6Var.g = w4bVar.b;
        ud6 ud6Var = new ud6(td6Var);
        this.d.getClass();
        this.e.s(ud6Var, 1, -1, null, 0, null, b19Var.s, this.X);
        this.m0 = true;
        ox6 ox6Var = this.M;
        ox6Var.getClass();
        ox6Var.r(this);
    }

    public final void B(a3a a3aVar) {
        a3a ke0Var;
        boolean z;
        if (this.N == null) {
            ke0Var = a3aVar;
        } else {
            ke0Var = new ke0(-9223372036854775807L);
        }
        this.W = ke0Var;
        this.X = a3aVar.h();
        byte b = 1;
        if (!this.h0 && a3aVar.h() == -9223372036854775807L) {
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
            this.h.v(this.X, a3aVar, z);
        } else {
            r();
        }
    }

    public final void C() {
        b19 b19Var = new b19(this, this.a, this.b, this.H, this, this.I);
        if (this.S) {
            a7i.q(p());
            long j = this.a0;
            if (j == Long.MIN_VALUE) {
                j = this.X;
            }
            if (j != -9223372036854775807L && this.j0 > j) {
                this.m0 = true;
                this.j0 = -9223372036854775807L;
                return;
            }
            a3a a3aVar = this.W;
            a3aVar.getClass();
            long j2 = a3aVar.f(this.j0).a.b;
            long j3 = this.j0;
            b19Var.h.a = j2;
            b19Var.s = j3;
            b19Var.r = true;
            b19Var.y = false;
            for (yw9 yw9Var : this.P) {
                yw9Var.t = this.j0;
            }
            this.j0 = -9223372036854775807L;
        }
        this.l0 = j();
        this.y.w0(b19Var, this, this.d.e(this.Z));
    }

    public final boolean D() {
        if (!this.c0 && !p()) {
            return false;
        }
        return true;
    }

    @Override
    public final m8f D1(int i, int i2) {
        return z(new d19(i, false));
    }

    @Override
    public final void O0() {
        this.R = true;
        this.L.post(this.J);
    }

    @Override
    public final void Q(zd6 zd6Var, long j, long j2, int i) {
        b19 b19Var = (b19) zd6Var;
        w4b w4bVar = b19Var.c;
        td6 td6Var = new td6(b19Var.a, b19Var.w, j);
        if (i != 0) {
            td6Var.d = w4bVar.c;
            td6Var.e = w4bVar.d;
            td6Var.f = j2;
            td6Var.g = w4bVar.b;
        }
        this.e.w(new ud6(td6Var), 1, -1, null, 0, null, b19Var.s, this.X, i);
    }

    @Override
    public final void S1(a3a a3aVar) {
        this.L.post(new as8(this, a3aVar, (byte) 27));
    }

    @Override
    public final void a() {
        this.L.post(this.J);
    }

    @Override
    public final long b(long j) {
        this.a0 = j;
        for (yw9 yw9Var : this.P) {
            yw9Var.K(j);
        }
        return j;
    }

    public final void c() {
        a7i.q(this.S);
        this.V.getClass();
        this.W.getClass();
    }

    @Override
    public final boolean d() {
        boolean z;
        if (!this.m0 && this.y.R()) {
            bs2 bs2Var = this.I;
            synchronized (bs2Var) {
                z = bs2Var.b;
            }
            if (z) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e() {
        yw9[] yw9VarArr;
        for (yw9 yw9Var : this.P) {
            yw9Var.G(true);
            jt3 jt3Var = yw9Var.h;
            if (jt3Var != null) {
                jt3Var.c(yw9Var.e);
                yw9Var.h = null;
                yw9Var.g = null;
            }
        }
        f17 f17Var = this.H;
        w94 w94Var = (w94) f17Var.c;
        if (w94Var != null) {
            w94Var.release();
            f17Var.c = null;
        }
        f17Var.d = null;
    }

    @Override
    public final long f(r84[] r84VarArr, boolean[] zArr, ax9[] ax9VarArr, boolean[] zArr2, long j) {
        boolean z;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        boolean[] zArr3;
        j8f j8fVar;
        r84 r84Var;
        boolean z4;
        boolean z5;
        boolean z6;
        r84[] r84VarArr2 = r84VarArr;
        long j2 = j;
        c();
        r7g r7gVar = this.V;
        j8f j8fVar2 = (j8f) r7gVar.a;
        boolean[] zArr4 = (boolean[]) r7gVar.c;
        int i = this.f0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            z = true;
            if (i3 < r84VarArr2.length) {
                r84 r84Var2 = r84VarArr2[i3];
                if (r84Var2 != null && Objects.equals(j8fVar2.a(j8fVar2.b(r84Var2.c())).d[0].t, "application/x-itut-t35")) {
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
            int length = r84VarArr2.length;
            arrayList = this.g0;
            if (i4 >= length) {
                break;
            }
            ax9 ax9Var = ax9VarArr[i4];
            if (ax9Var != null && (r84VarArr2[i4] == null || !zArr[i4] || (z2 && (ax9Var instanceof t67)))) {
                if (ax9Var instanceof t67) {
                    t67 t67Var = (t67) ax9Var;
                    arrayList.remove(t67Var);
                    int i5 = t67Var.a.a;
                    a7i.q(zArr4[i5]);
                    this.f0--;
                    zArr4[i5] = false;
                    int i6 = t67Var.b.a;
                    a7i.q(zArr4[i6]);
                    this.f0--;
                    zArr4[i6] = false;
                } else {
                    int i7 = ((c19) ax9Var).a;
                    a7i.q(zArr4[i7]);
                    this.f0--;
                    zArr4[i7] = false;
                }
                ax9VarArr[i4] = null;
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
        while (i8 < r84VarArr2.length) {
            if (ax9VarArr[i8] == null && (r84Var = r84VarArr2[i8]) != null) {
                if (r84Var.length() == z) {
                    z4 = z;
                } else {
                    z4 = i2;
                }
                a7i.q(z4);
                if (r84Var.j(i2) == 0) {
                    z5 = z;
                } else {
                    z5 = i2;
                }
                a7i.q(z5);
                int b = j8fVar2.b(r84Var.c());
                a7i.q(!zArr4[b]);
                boolean z8 = z;
                this.f0++;
                zArr4[b] = z8;
                z7 |= r84Var.n().z;
                int i9 = i2;
                c19 c19Var = new c19(this, b, r84Var.n().z);
                if (Build.VERSION.SDK_INT >= 37 && !z2 && rj7.m(r84Var.n().t)) {
                    int i10 = i9;
                    while (i10 < j8fVar2.a) {
                        if (zk2.f(j8fVar2.a(i10).d[i9])) {
                            a7i.q(!zArr4[i10]);
                            this.f0++;
                            zArr4[i10] = z8;
                            zArr3 = zArr4;
                            j8fVar = j8fVar2;
                            ?? t67Var2 = new t67(c19Var, new c19(this, i10, i9), r84Var.n());
                            arrayList.add(t67Var2);
                            c19Var = t67Var2;
                            break;
                        }
                        i10++;
                        i9 = 0;
                    }
                }
                zArr3 = zArr4;
                j8fVar = j8fVar2;
                ax9VarArr[i8] = c19Var;
                zArr2[i8] = z8;
                if (!z3) {
                    yw9 yw9Var = this.P[b];
                    if (yw9Var.v() != 0 && !yw9Var.J(j2, z8)) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z3 = z6;
                }
            } else {
                zArr3 = zArr4;
                j8fVar = j8fVar2;
            }
            i8++;
            r84VarArr2 = r84VarArr;
            zArr4 = zArr3;
            j8fVar2 = j8fVar;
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
            f17 f17Var = this.y;
            if (f17Var.R()) {
                for (yw9 yw9Var2 : this.P) {
                    yw9Var2.l();
                }
                f17Var.o();
            } else {
                boolean z9 = false;
                this.m0 = false;
                yw9[] yw9VarArr = this.P;
                int length2 = yw9VarArr.length;
                int i11 = 0;
                while (i11 < length2) {
                    yw9VarArr[i11].G(z9);
                    i11++;
                    z9 = false;
                }
            }
        } else if (z3) {
            j2 = l(j2);
            for (int i12 = 0; i12 < ax9VarArr.length; i12++) {
                ax9 ax9Var2 = ax9VarArr[i12];
                if (ax9Var2 != null) {
                    zArr2[i12] = true;
                    if (ax9Var2 instanceof t67) {
                        t67 t67Var3 = (t67) ax9Var2;
                        t67Var3.e.clear();
                        t67Var3.h = null;
                        t67Var3.n = -9223372036854775807L;
                        t67Var3.r = false;
                        t67Var3.s = false;
                        t67Var3.d.clear();
                    }
                }
            }
        }
        this.b0 = true;
        return j2;
    }

    @Override
    public final void g() {
        this.e0 = true;
    }

    @Override
    public final xd6 g0(zd6 zd6Var, long j, long j2, IOException iOException, int i) {
        long min;
        int i2;
        xd6 xd6Var;
        a3a a3aVar;
        b19 b19Var = (b19) zd6Var;
        w4b w4bVar = b19Var.c;
        td6 td6Var = new td6(b19Var.a, b19Var.w, j);
        td6Var.d = w4bVar.c;
        td6Var.e = w4bVar.d;
        td6Var.f = j2;
        td6Var.g = w4bVar.b;
        ud6 ud6Var = new ud6(td6Var);
        String str = pjf.a;
        this.d.getClass();
        for (Throwable th = iOException; th != null; th = th.getCause()) {
            if ((th instanceof k48) || (th instanceof FileNotFoundException) || (th instanceof vl5) || (th instanceof be6) || ((th instanceof w73) && ((w73) th).a == 2008)) {
                min = -9223372036854775807L;
                break;
            }
        }
        min = Math.min((i - 1) * 1000, 5000);
        if (min == -9223372036854775807L) {
            xd6Var = f17.H;
        } else {
            int j3 = j();
            if (j3 > this.l0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            if (!this.h0 && ((a3aVar = this.W) == null || a3aVar.h() == -9223372036854775807L)) {
                if (this.S && !D()) {
                    this.k0 = true;
                    xd6Var = f17.y;
                } else {
                    this.c0 = this.S;
                    this.i0 = 0L;
                    this.l0 = 0;
                    for (yw9 yw9Var : this.P) {
                        yw9Var.G(false);
                    }
                    b19Var.h.a = 0L;
                    b19Var.s = 0L;
                    b19Var.r = true;
                    b19Var.y = false;
                }
            } else {
                this.l0 = j3;
            }
            xd6Var = new xd6(i2, min);
        }
        this.e.t(ud6Var, 1, -1, null, 0, null, b19Var.s, this.X, iOException, !xd6Var.a());
        return xd6Var;
    }

    @Override
    public final long h() {
        return v();
    }

    @Override
    public final long i(long j, b3a b3aVar) {
        c();
        if (!this.W.d()) {
            return 0L;
        }
        z2a f = this.W.f(j);
        return b3aVar.a(j, f.a.a, f.b.a);
    }

    public final int j() {
        int i = 0;
        for (yw9 yw9Var : this.P) {
            i += yw9Var.z();
        }
        return i;
    }

    @Override
    public final void k() {
        int e = this.d.e(this.Z);
        f17 f17Var = this.y;
        IOException iOException = (IOException) f17Var.d;
        if (iOException == null) {
            yd6 yd6Var = (yd6) f17Var.c;
            if (yd6Var != null) {
                if (e == Integer.MIN_VALUE) {
                    e = yd6Var.a;
                }
                IOException iOException2 = yd6Var.e;
                if (iOException2 != null && yd6Var.f > e) {
                    throw iOException2;
                }
            }
            if (this.m0 && !this.S) {
                throw k48.a("Loading finished before preparation is complete.", null);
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
            t67 t67Var = (t67) obj;
            t67Var.e.clear();
            t67Var.h = null;
            t67Var.n = -9223372036854775807L;
            t67Var.r = false;
            t67Var.s = false;
            t67Var.d.clear();
        }
        c();
        boolean[] zArr = (boolean[]) this.V.b;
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
        f17 f17Var = this.y;
        if (b != 7 && (this.m0 || f17Var.R())) {
            int length = this.P.length;
            for (int i3 = 0; i3 < length; i3++) {
                yw9 yw9Var = this.P[i3];
                if (!this.O[i3].d.get()) {
                    if (this.U) {
                        yw9Var.I(yw9Var.q);
                    } else {
                        long r = yw9Var.r();
                        if (r != Long.MIN_VALUE && j <= r && (i = yw9Var.q) == 0 && z) {
                            yw9Var.I(i);
                        } else if (yw9Var.J(j, this.m0)) {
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
        if (f17Var.R()) {
            for (yw9 yw9Var2 : this.P) {
                yw9Var2.l();
            }
            f17Var.o();
            return j;
        }
        f17Var.d = null;
        for (yw9 yw9Var3 : this.P) {
            yw9Var3.G(false);
        }
        return j;
    }

    @Override
    public final void m(long j) {
        if (!this.U) {
            c();
            if (!p()) {
                boolean[] zArr = (boolean[]) this.V.c;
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
                r7g r7gVar = this.V;
                r7gVar.getClass();
                if (!((boolean[]) r7gVar.c)[i]) {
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

    public final boolean p() {
        if (this.j0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    @Override
    public final void q(ox6 ox6Var, long j) {
        this.M = ox6Var;
        qq4 qq4Var = this.w;
        if (qq4Var != null) {
            D1(0, 3).g(qq4Var);
            B(new ts5(-9223372036854775807L, new long[]{0}, new long[]{0}));
            O0();
            this.j0 = j;
            return;
        }
        this.I.e();
        C();
    }

    public final void r() {
        long j;
        boolean z;
        boolean z2;
        ij7 a;
        char c;
        if (!this.n0 && !this.S && this.R && this.W != null) {
            for (yw9 yw9Var : this.P) {
                if (yw9Var.y() == null) {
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
                qq4 y = this.P[i2].y();
                y.getClass();
                int h = rj7.h(y.t);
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
            i8f[] i8fVarArr = new i8f[length];
            boolean[] zArr = new boolean[length];
            int i4 = 0;
            while (true) {
                j = this.x;
                if (i4 >= length) {
                    break;
                }
                qq4 y2 = this.P[i4].y();
                y2.getClass();
                String str = y2.t;
                boolean i5 = rj7.i(str);
                if (!i5 && !rj7.m(str)) {
                    z = false;
                } else {
                    z = true;
                }
                zArr[i4] = z;
                this.T |= z;
                boolean k = rj7.k(str);
                if (j != -9223372036854775807L && length == 1 && k) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.U = z2;
                ap5 ap5Var = this.N;
                if (ap5Var != null) {
                    int i6 = ap5Var.a;
                    if (i5 || this.Q[i4].b) {
                        ij7 ij7Var = y2.m;
                        if (ij7Var == null) {
                            a = new ij7(ap5Var);
                        } else {
                            a = ij7Var.a(ap5Var);
                        }
                        pq4 a2 = y2.a();
                        a2.l = a;
                        y2 = new qq4(a2);
                    }
                    if (i5 && y2.i == -1 && y2.j == -1 && i6 != -1) {
                        pq4 a3 = y2.a();
                        a3.i = i6;
                        y2 = new qq4(a3);
                    }
                }
                int z3 = this.c.z(y2);
                pq4 a4 = y2.a();
                a4.W = z3;
                qq4 qq4Var = new qq4(a4);
                if (i4 != i3) {
                    pq4 a5 = qq4Var.a();
                    a5.m = Integer.toString(i3);
                    qq4Var = new qq4(a5);
                }
                i8fVarArr[i4] = new i8f(Integer.toString(i4), qq4Var);
                this.P[i4].K(this.a0);
                i4++;
            }
            j8f j8fVar = new j8f(i8fVarArr);
            ?? obj = new Object();
            obj.a = j8fVar;
            obj.b = zArr;
            int i7 = j8fVar.a;
            obj.c = new boolean[i7];
            obj.d = new boolean[i7];
            this.V = obj;
            if (this.U && this.X == -9223372036854775807L) {
                this.X = j;
                this.W = new z09(this, this.W);
            }
            this.h.v(this.X, this.W, this.Y);
            this.S = true;
            ox6 ox6Var = this.M;
            ox6Var.getClass();
            ox6Var.p(this);
        }
    }

    @Override
    public final j8f s() {
        c();
        return (j8f) this.V.a;
    }

    @Override
    public final void t(zd6 zd6Var, long j, long j2, boolean z) {
        b19 b19Var = (b19) zd6Var;
        w4b w4bVar = b19Var.c;
        td6 td6Var = new td6(b19Var.a, b19Var.w, j);
        td6Var.d = w4bVar.c;
        td6Var.e = w4bVar.d;
        td6Var.f = j2;
        td6Var.g = w4bVar.b;
        ud6 ud6Var = new ud6(td6Var);
        this.d.getClass();
        this.e.q(ud6Var, 1, -1, null, 0, null, b19Var.s, this.X);
        if (!z) {
            for (yw9 yw9Var : this.P) {
                yw9Var.G(false);
            }
            if (this.f0 > 0) {
                ox6 ox6Var = this.M;
                ox6Var.getClass();
                ox6Var.r(this);
            }
        }
    }

    @Override
    public final boolean u(ie6 ie6Var) {
        if (!this.m0) {
            f17 f17Var = this.y;
            if (!f17Var.O() && !this.k0) {
                if ((!this.S && this.w == null) || this.f0 != 0) {
                    boolean e = this.I.e();
                    if (!f17Var.R()) {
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
    public final long v() {
        long j;
        boolean z;
        c();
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
                r7g r7gVar = this.V;
                if (((boolean[]) r7gVar.b)[i] && ((boolean[]) r7gVar.c)[i]) {
                    yw9 yw9Var = this.P[i];
                    synchronized (yw9Var) {
                        z = yw9Var.z;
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

    @Override
    public final void w(long j) {
        boolean z;
        if (this.f0 > 0 && !p()) {
            boolean z2 = false;
            if (this.a0 != Long.MIN_VALUE) {
                c();
                boolean z3 = true;
                int i = 0;
                while (true) {
                    yw9[] yw9VarArr = this.P;
                    if (i >= yw9VarArr.length) {
                        break;
                    }
                    r7g r7gVar = this.V;
                    if (((boolean[]) r7gVar.c)[i] && (((boolean[]) r7gVar.b)[i] || !this.T)) {
                        yw9 yw9Var = yw9VarArr[i];
                        synchronized (yw9Var) {
                            if (yw9Var.x != -1) {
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

    public final void x(int i) {
        c();
        r7g r7gVar = this.V;
        boolean[] zArr = (boolean[]) r7gVar.d;
        if (!zArr[i]) {
            qq4 qq4Var = ((j8f) r7gVar.a).a(i).d[0];
            this.e.j(rj7.h(qq4Var.t), qq4Var, 0, null, this.i0);
            zArr[i] = true;
        }
    }

    public final void y(int i) {
        c();
        if (this.k0) {
            if ((!this.T || ((boolean[]) this.V.b)[i]) && !this.P[i].A(false)) {
                this.j0 = 0L;
                this.k0 = false;
                this.c0 = true;
                this.i0 = 0L;
                this.l0 = 0;
                for (yw9 yw9Var : this.P) {
                    yw9Var.G(false);
                }
                ox6 ox6Var = this.M;
                ox6Var.getClass();
                ox6Var.r(this);
            }
        }
    }

    public final m8f z(d19 d19Var) {
        int length = this.P.length;
        for (int i = 0; i < length; i++) {
            if (d19Var.equals(this.Q[i])) {
                return this.P[i];
            }
        }
        if (this.R) {
            log.g("ProgressiveMediaPeriod", "Extractor added new track (id=" + d19Var.a + ") after finishing tracks.");
            return new pq3();
        }
        yw9 yw9Var = new yw9(this.n, this.c, this.f);
        a19 a19Var = new a19(yw9Var);
        yw9Var.f = this;
        int i2 = length + 1;
        d19[] d19VarArr = (d19[]) Arrays.copyOf(this.Q, i2);
        d19VarArr[length] = d19Var;
        String str = pjf.a;
        this.Q = d19VarArr;
        yw9[] yw9VarArr = (yw9[]) Arrays.copyOf(this.P, i2);
        yw9VarArr[length] = yw9Var;
        this.P = yw9VarArr;
        a19[] a19VarArr = (a19[]) Arrays.copyOf(this.O, i2);
        a19VarArr[length] = a19Var;
        this.O = a19VarArr;
        return a19Var;
    }
}
