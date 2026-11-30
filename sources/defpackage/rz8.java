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
public final class rz8 implements ew6, r84, tc6, xc6, ow9 {
    public static final Map l0;
    public static final np4 m0;
    public final wz6 E;
    public final yr2 F;
    public final lz8 G;
    public final lz8 H;
    public final Handler I;
    public dw6 J;
    public un5 K;
    public nz8[] L;
    public pw9[] M;
    public qz8[] N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public nca S;
    public r2a T;
    public long U;
    public boolean V;
    public byte W;
    public final long X = Long.MIN_VALUE;
    public boolean Y;
    public boolean Z;
    public final Uri a;
    public boolean a0;
    public final t73 b;
    public boolean b0;
    public final cs3 c;
    public int c0;
    public final obf d;
    public final ArrayList d0;
    public final kp e;
    public boolean e0;
    public final zr3 f;
    public long f0;
    public long g0;
    public final tz8 h;
    public boolean h0;
    public int i0;
    public boolean j0;
    public boolean k0;
    public final wz6 n;
    public final String r;
    public final long s;
    public final np4 w;
    public final long x;
    public final wz6 y;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        l0 = DesugarCollections.unmodifiableMap(hashMap);
        mp4 mp4Var = new mp4();
        mp4Var.a = "icy";
        mp4Var.s = oi7.n("application/x-icy");
        m0 = new np4(mp4Var);
    }

    public rz8(Uri uri, t73 t73Var, wz6 wz6Var, cs3 cs3Var, zr3 zr3Var, obf obfVar, kp kpVar, tz8 tz8Var, wz6 wz6Var2, String str, int i, np4 np4Var, long j, gd9 gd9Var) {
        wz6 wz6Var3;
        this.a = uri;
        this.b = t73Var;
        this.c = cs3Var;
        this.f = zr3Var;
        this.d = obfVar;
        this.e = kpVar;
        this.h = tz8Var;
        this.n = wz6Var2;
        this.r = str;
        this.s = i;
        this.w = np4Var;
        if (gd9Var != null) {
            wz6Var3 = new wz6(gd9Var, (byte) 5);
        } else {
            wz6Var3 = new wz6("ProgressiveMediaPeriod");
        }
        this.y = wz6Var3;
        this.E = wz6Var;
        this.x = j;
        this.F = new yr2();
        this.G = new lz8(this, (byte) 1);
        this.H = new lz8(this, (byte) 2);
        this.I = egc.q(null);
        this.N = new qz8[0];
        this.M = new pw9[0];
        this.L = new nz8[0];
        this.d0 = new ArrayList();
        this.g0 = -9223372036854775807L;
        this.W = (byte) 1;
    }

    public final void A() {
        oz8 oz8Var = new oz8(this, this.a, this.b, this.E, this, this.F);
        if (this.P) {
            u0f.p(n());
            long j = this.X;
            if (j == Long.MIN_VALUE) {
                j = this.U;
            }
            if (j != -9223372036854775807L && this.g0 > j) {
                this.j0 = true;
                this.g0 = -9223372036854775807L;
                return;
            }
            r2a r2aVar = this.T;
            r2aVar.getClass();
            long j2 = r2aVar.e(this.g0).a.b;
            long j3 = this.g0;
            oz8Var.h.a = j2;
            oz8Var.s = j3;
            oz8Var.r = true;
            oz8Var.y = false;
            for (pw9 pw9Var : this.M) {
                pw9Var.t = this.g0;
            }
            this.g0 = -9223372036854775807L;
        }
        this.i0 = h();
        this.y.t0(oz8Var, this, this.d.v3(this.W));
    }

    public final boolean B() {
        if (!this.Z && !n()) {
            return false;
        }
        return true;
    }

    @Override
    public final void C() {
        this.O = true;
        this.I.post(this.G);
    }

    @Override
    public final void R0(wc6 wc6Var, long j, long j2, int i) {
        oz8 oz8Var = (oz8) wc6Var;
        v5b v5bVar = oz8Var.c;
        qc6 qc6Var = new qc6(oz8Var.a, oz8Var.w, j);
        if (i != 0) {
            qc6Var.d = v5bVar.c;
            qc6Var.e = v5bVar.d;
            qc6Var.f = j2;
            qc6Var.g = v5bVar.b;
        }
        this.e.v(new rc6(qc6Var), 1, -1, null, 0, null, oz8Var.s, this.U, i);
    }

    @Override
    public final void a() {
        this.I.post(this.G);
    }

    @Override
    public final void b() {
        pw9[] pw9VarArr;
        for (pw9 pw9Var : this.M) {
            pw9Var.G(true);
            wr3 wr3Var = pw9Var.h;
            if (wr3Var != null) {
                wr3Var.c(pw9Var.e);
                pw9Var.h = null;
                pw9Var.g = null;
            }
        }
        wz6 wz6Var = this.E;
        p84 p84Var = (p84) wz6Var.c;
        if (p84Var != null) {
            p84Var.release();
            wz6Var.c = null;
        }
        wz6Var.d = null;
    }

    @Override
    public final long c(p74[] p74VarArr, boolean[] zArr, rw9[] rw9VarArr, boolean[] zArr2, long j) {
        boolean z;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        boolean[] zArr3;
        s5c s5cVar;
        p74 p74Var;
        boolean z4;
        boolean z5;
        boolean z6;
        p74[] p74VarArr2 = p74VarArr;
        long j2 = j;
        g();
        nca ncaVar = this.S;
        s5c s5cVar2 = (s5c) ncaVar.a;
        boolean[] zArr4 = (boolean[]) ncaVar.c;
        int i = this.c0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            z = true;
            if (i3 < p74VarArr2.length) {
                p74 p74Var2 = p74VarArr2[i3];
                if (p74Var2 != null && Objects.equals(s5cVar2.a(s5cVar2.b(p74Var2.c())).d[0].t, "application/x-itut-t35")) {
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
            int length = p74VarArr2.length;
            arrayList = this.d0;
            if (i4 >= length) {
                break;
            }
            rw9 rw9Var = rw9VarArr[i4];
            if (rw9Var != null && (p74VarArr2[i4] == null || !zArr[i4] || (z2 && (rw9Var instanceof p57)))) {
                if (rw9Var instanceof p57) {
                    p57 p57Var = (p57) rw9Var;
                    arrayList.remove(p57Var);
                    int i5 = p57Var.a.a;
                    u0f.p(zArr4[i5]);
                    this.c0--;
                    zArr4[i5] = false;
                    int i6 = p57Var.b.a;
                    u0f.p(zArr4[i6]);
                    this.c0--;
                    zArr4[i6] = false;
                } else {
                    int i7 = ((pz8) rw9Var).a;
                    u0f.p(zArr4[i7]);
                    this.c0--;
                    zArr4[i7] = false;
                }
                rw9VarArr[i4] = null;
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
        while (i8 < p74VarArr2.length) {
            if (rw9VarArr[i8] == null && (p74Var = p74VarArr2[i8]) != null) {
                if (p74Var.length() == z) {
                    z4 = z;
                } else {
                    z4 = i2;
                }
                u0f.p(z4);
                if (p74Var.j(i2) == 0) {
                    z5 = z;
                } else {
                    z5 = i2;
                }
                u0f.p(z5);
                int b = s5cVar2.b(p74Var.c());
                u0f.p(!zArr4[b]);
                boolean z8 = z;
                this.c0++;
                zArr4[b] = z8;
                z7 |= p74Var.n().z;
                int i9 = i2;
                pz8 pz8Var = new pz8(this, b, p74Var.n().z);
                if (Build.VERSION.SDK_INT >= 37 && !z2 && oi7.m(p74Var.n().t)) {
                    int i10 = i9;
                    while (i10 < s5cVar2.a) {
                        if (bl2.e(s5cVar2.a(i10).d[i9])) {
                            u0f.p(!zArr4[i10]);
                            this.c0++;
                            zArr4[i10] = z8;
                            zArr3 = zArr4;
                            s5cVar = s5cVar2;
                            ?? p57Var2 = new p57(pz8Var, new pz8(this, i10, i9), p74Var.n());
                            arrayList.add(p57Var2);
                            pz8Var = p57Var2;
                            break;
                        }
                        i10++;
                        i9 = 0;
                    }
                }
                zArr3 = zArr4;
                s5cVar = s5cVar2;
                rw9VarArr[i8] = pz8Var;
                zArr2[i8] = z8;
                if (!z3) {
                    pw9 pw9Var = this.M[b];
                    if (pw9Var.v() != 0 && !pw9Var.J(j2, z8)) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z3 = z6;
                }
            } else {
                zArr3 = zArr4;
                s5cVar = s5cVar2;
            }
            i8++;
            p74VarArr2 = p74VarArr;
            zArr4 = zArr3;
            s5cVar2 = s5cVar;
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
            wz6 wz6Var = this.y;
            if (wz6Var.X()) {
                for (pw9 pw9Var2 : this.M) {
                    pw9Var2.l();
                }
                wz6Var.v();
            } else {
                boolean z9 = false;
                this.j0 = false;
                pw9[] pw9VarArr = this.M;
                int length2 = pw9VarArr.length;
                int i11 = 0;
                while (i11 < length2) {
                    pw9VarArr[i11].G(z9);
                    i11++;
                    z9 = false;
                }
            }
        } else if (z3) {
            j2 = l(j2);
            for (int i12 = 0; i12 < rw9VarArr.length; i12++) {
                rw9 rw9Var2 = rw9VarArr[i12];
                if (rw9Var2 != null) {
                    zArr2[i12] = true;
                    if (rw9Var2 instanceof p57) {
                        p57 p57Var3 = (p57) rw9Var2;
                        p57Var3.e.clear();
                        p57Var3.h = null;
                        p57Var3.n = -9223372036854775807L;
                        p57Var3.r = false;
                        p57Var3.s = false;
                        p57Var3.d.clear();
                    }
                }
            }
        }
        this.Y = true;
        return j2;
    }

    @Override
    public final uc6 c2(wc6 wc6Var, long j, long j2, IOException iOException, int i) {
        long min;
        int i2;
        uc6 uc6Var;
        r2a r2aVar;
        oz8 oz8Var = (oz8) wc6Var;
        v5b v5bVar = oz8Var.c;
        qc6 qc6Var = new qc6(oz8Var.a, oz8Var.w, j);
        qc6Var.d = v5bVar.c;
        qc6Var.e = v5bVar.d;
        qc6Var.f = j2;
        qc6Var.g = v5bVar.b;
        rc6 rc6Var = new rc6(qc6Var);
        String str = egc.a;
        this.d.getClass();
        for (Throwable th = iOException; th != null; th = th.getCause()) {
            if ((th instanceof l18) || (th instanceof FileNotFoundException) || (th instanceof nk5) || (th instanceof yc6) || ((th instanceof w73) && ((w73) th).a == 2008)) {
                min = -9223372036854775807L;
                break;
            }
        }
        min = Math.min((i - 1) * 1000, 5000);
        if (min == -9223372036854775807L) {
            uc6Var = wz6.E;
        } else {
            int h = h();
            if (h > this.i0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            if (!this.e0 && ((r2aVar = this.T) == null || r2aVar.h() == -9223372036854775807L)) {
                if (this.P && !B()) {
                    this.h0 = true;
                    uc6Var = wz6.y;
                } else {
                    this.Z = this.P;
                    this.f0 = 0L;
                    this.i0 = 0;
                    for (pw9 pw9Var : this.M) {
                        pw9Var.G(false);
                    }
                    oz8Var.h.a = 0L;
                    oz8Var.s = 0L;
                    oz8Var.r = true;
                    oz8Var.y = false;
                }
            } else {
                this.i0 = h;
            }
            uc6Var = new uc6(i2, min);
        }
        this.e.r(rc6Var, 1, -1, null, 0, null, oz8Var.s, this.U, iOException, !uc6Var.a());
        return uc6Var;
    }

    @Override
    public final void d() {
        this.b0 = true;
    }

    @Override
    public final boolean e() {
        boolean z;
        if (!this.j0 && this.y.X()) {
            yr2 yr2Var = this.F;
            synchronized (yr2Var) {
                z = yr2Var.b;
            }
            if (z) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final v5c e0(int i, int i2) {
        return y(new qz8(i, false));
    }

    @Override
    public final long f() {
        return s();
    }

    @Override
    public final void f0(wc6 wc6Var, long j, long j2) {
        long j3;
        oz8 oz8Var = (oz8) wc6Var;
        if (this.U == -9223372036854775807L && this.T != null) {
            long j4 = j(true);
            if (j4 == Long.MIN_VALUE) {
                j3 = 0;
            } else {
                j3 = j4 + 10000;
            }
            this.U = j3;
            this.h.v(j3, this.T, this.V);
        }
        v5b v5bVar = oz8Var.c;
        qc6 qc6Var = new qc6(oz8Var.a, oz8Var.w, j);
        qc6Var.d = v5bVar.c;
        qc6Var.e = v5bVar.d;
        qc6Var.f = j2;
        qc6Var.g = v5bVar.b;
        rc6 rc6Var = new rc6(qc6Var);
        this.d.getClass();
        this.e.q(rc6Var, 1, -1, null, 0, null, oz8Var.s, this.U);
        this.j0 = true;
        dw6 dw6Var = this.J;
        dw6Var.getClass();
        dw6Var.h(this);
    }

    public final void g() {
        u0f.p(this.P);
        this.S.getClass();
        this.T.getClass();
    }

    public final int h() {
        int i = 0;
        for (pw9 pw9Var : this.M) {
            i += pw9Var.z();
        }
        return i;
    }

    @Override
    public final long i(long j, s2a s2aVar) {
        g();
        if (!this.T.c()) {
            return 0L;
        }
        q2a e = this.T.e(j);
        return s2aVar.a(j, e.a.a, e.b.a);
    }

    public final long j(boolean z) {
        long j = Long.MIN_VALUE;
        for (int i = 0; i < this.M.length; i++) {
            if (!z) {
                nca ncaVar = this.S;
                ncaVar.getClass();
                if (!((boolean[]) ncaVar.c)[i]) {
                }
            }
            j = Math.max(j, this.M[i].s());
        }
        return j;
    }

    @Override
    public final void k() {
        int v3 = this.d.v3(this.W);
        wz6 wz6Var = this.y;
        IOException iOException = (IOException) wz6Var.d;
        if (iOException == null) {
            vc6 vc6Var = (vc6) wz6Var.c;
            if (vc6Var != null) {
                if (v3 == Integer.MIN_VALUE) {
                    v3 = vc6Var.a;
                }
                IOException iOException2 = vc6Var.e;
                if (iOException2 != null && vc6Var.f > v3) {
                    throw iOException2;
                }
            }
            if (this.j0 && !this.P) {
                throw l18.a("Loading finished before preparation is complete.", null);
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
            p57 p57Var = (p57) obj;
            p57Var.e.clear();
            p57Var.h = null;
            p57Var.n = -9223372036854775807L;
            p57Var.r = false;
            p57Var.s = false;
            p57Var.d.clear();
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
        if (n()) {
            this.g0 = j;
            return j;
        }
        byte b = this.W;
        wz6 wz6Var = this.y;
        if (b != 7 && (this.j0 || wz6Var.X())) {
            int length = this.M.length;
            for (int i3 = 0; i3 < length; i3++) {
                pw9 pw9Var = this.M[i3];
                if (!this.L[i3].d.get()) {
                    if (this.R) {
                        pw9Var.I(pw9Var.q);
                    } else {
                        long r = pw9Var.r();
                        if (r != Long.MIN_VALUE && j <= r && (i = pw9Var.q) == 0 && z) {
                            pw9Var.I(i);
                        } else if (pw9Var.J(j, this.j0)) {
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
        if (wz6Var.X()) {
            for (pw9 pw9Var2 : this.M) {
                pw9Var2.l();
            }
            wz6Var.v();
            return j;
        }
        wz6Var.d = null;
        for (pw9 pw9Var3 : this.M) {
            pw9Var3.G(false);
        }
        return j;
    }

    @Override
    public final void m(long j) {
        if (!this.R) {
            g();
            if (!n()) {
                boolean[] zArr = (boolean[]) this.S.c;
                int length = this.M.length;
                for (int i = 0; i < length; i++) {
                    this.M[i].k(j, zArr[i]);
                }
            }
        }
    }

    @Override
    public final void m0(r2a r2aVar) {
        this.I.post(new er8(this, r2aVar, (byte) 23));
    }

    public final boolean n() {
        if (this.g0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    @Override
    public final long o() {
        if (!this.b0 && this.a0) {
            this.a0 = false;
            return this.f0;
        } else if (this.Z) {
            if (this.j0 || h() > this.i0) {
                this.Z = false;
                return this.f0;
            }
            return -9223372036854775807L;
        } else {
            return -9223372036854775807L;
        }
    }

    @Override
    public final void p(dw6 dw6Var, long j) {
        this.J = dw6Var;
        np4 np4Var = this.w;
        if (np4Var != null) {
            e0(0, 3).g(np4Var);
            z(new or5(-9223372036854775807L, new long[]{0}, new long[]{0}));
            C();
            this.g0 = j;
            return;
        }
        this.F.e();
        A();
    }

    @Override
    public final s5c q() {
        g();
        return (s5c) this.S.a;
    }

    @Override
    public final boolean r(fd6 fd6Var) {
        if (!this.j0) {
            wz6 wz6Var = this.y;
            if (!wz6Var.T() && !this.h0) {
                if ((!this.P && this.w == null) || this.c0 != 0) {
                    boolean e = this.F.e();
                    if (!wz6Var.X()) {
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
        if (n()) {
            return this.g0;
        }
        if (this.Q) {
            int length = this.M.length;
            j = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                nca ncaVar = this.S;
                if (((boolean[]) ncaVar.b)[i] && ((boolean[]) ncaVar.c)[i]) {
                    pw9 pw9Var = this.M[i];
                    synchronized (pw9Var) {
                        z = pw9Var.z;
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
            j = j(false);
        }
        if (j == Long.MIN_VALUE) {
            return this.f0;
        }
        return j;
    }

    @Override
    public final void t(long j) {
        boolean z;
        if (this.c0 > 0 && !n()) {
            boolean z2 = false;
            if (this.X != Long.MIN_VALUE) {
                g();
                boolean z3 = true;
                int i = 0;
                while (true) {
                    pw9[] pw9VarArr = this.M;
                    if (i >= pw9VarArr.length) {
                        break;
                    }
                    nca ncaVar = this.S;
                    if (((boolean[]) ncaVar.c)[i] && (((boolean[]) ncaVar.b)[i] || !this.Q)) {
                        pw9 pw9Var = pw9VarArr[i];
                        synchronized (pw9Var) {
                            if (pw9Var.x != -1) {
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

    public final void u() {
        boolean z;
        boolean z2;
        fi7 a;
        char c;
        long j = this.x;
        if (!this.k0 && !this.P && this.O && this.T != null) {
            boolean z3 = false;
            for (pw9 pw9Var : this.M) {
                if (pw9Var.y() == null) {
                    return;
                }
            }
            yr2 yr2Var = this.F;
            synchronized (yr2Var) {
                yr2Var.b = false;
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
                np4 y = this.M[i2].y();
                y.getClass();
                int h = oi7.h(y.t);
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
            r5c[] r5cVarArr = new r5c[length];
            boolean[] zArr = new boolean[length];
            int i4 = 0;
            while (i4 < length) {
                np4 y2 = this.M[i4].y();
                y2.getClass();
                String str = y2.t;
                boolean i5 = oi7.i(str);
                if (!i5 && !oi7.m(str)) {
                    z = z3;
                } else {
                    z = true;
                }
                zArr[i4] = z;
                boolean z4 = z3;
                this.Q |= z;
                boolean k = oi7.k(str);
                if (j != -9223372036854775807L && length == 1 && k) {
                    z2 = true;
                } else {
                    z2 = z4 ? 1 : 0;
                }
                this.R = z2;
                un5 un5Var = this.K;
                if (un5Var != null) {
                    int i6 = un5Var.a;
                    if (i5 || this.N[i4].b) {
                        fi7 fi7Var = y2.m;
                        if (fi7Var == null) {
                            di7[] di7VarArr = new di7[1];
                            di7VarArr[z4 ? 1 : 0] = un5Var;
                            a = new fi7(di7VarArr);
                        } else {
                            di7[] di7VarArr2 = new di7[1];
                            di7VarArr2[z4 ? 1 : 0] = un5Var;
                            a = fi7Var.a(di7VarArr2);
                        }
                        mp4 a2 = y2.a();
                        a2.l = a;
                        y2 = new np4(a2);
                    }
                    if (i5 && y2.i == -1 && y2.j == -1 && i6 != -1) {
                        mp4 a3 = y2.a();
                        a3.i = i6;
                        y2 = new np4(a3);
                    }
                }
                int x = this.c.x(y2);
                mp4 a4 = y2.a();
                a4.W = x;
                np4 np4Var = new np4(a4);
                if (i4 != i3) {
                    mp4 a5 = np4Var.a();
                    a5.m = Integer.toString(i3);
                    np4Var = new np4(a5);
                }
                String num = Integer.toString(i4);
                np4[] np4VarArr = new np4[1];
                np4VarArr[z4 ? 1 : 0] = np4Var;
                r5cVarArr[i4] = new r5c(num, np4VarArr);
                this.M[i4].K(this.X);
                i4++;
                z3 = z4 ? 1 : 0;
            }
            s5c s5cVar = new s5c(r5cVarArr);
            ?? obj = new Object();
            obj.a = s5cVar;
            obj.b = zArr;
            int i7 = s5cVar.a;
            obj.c = new boolean[i7];
            obj.d = new boolean[i7];
            this.S = obj;
            if (this.R && this.U == -9223372036854775807L) {
                this.U = j;
                this.T = new mz8(this, this.T);
            }
            this.h.v(this.U, this.T, this.V);
            this.P = true;
            dw6 dw6Var = this.J;
            dw6Var.getClass();
            dw6Var.a(this);
        }
    }

    public final void v(int i) {
        g();
        nca ncaVar = this.S;
        boolean[] zArr = (boolean[]) ncaVar.d;
        if (!zArr[i]) {
            np4 np4Var = ((s5c) ncaVar.a).a(i).d[0];
            this.e.i(oi7.h(np4Var.t), np4Var, 0, null, this.f0);
            zArr[i] = true;
        }
    }

    @Override
    public final void w(wc6 wc6Var, long j, long j2, boolean z) {
        oz8 oz8Var = (oz8) wc6Var;
        v5b v5bVar = oz8Var.c;
        qc6 qc6Var = new qc6(oz8Var.a, oz8Var.w, j);
        qc6Var.d = v5bVar.c;
        qc6Var.e = v5bVar.d;
        qc6Var.f = j2;
        qc6Var.g = v5bVar.b;
        rc6 rc6Var = new rc6(qc6Var);
        this.d.getClass();
        this.e.o(rc6Var, 1, -1, null, 0, null, oz8Var.s, this.U);
        if (!z) {
            for (pw9 pw9Var : this.M) {
                pw9Var.G(false);
            }
            if (this.c0 > 0) {
                dw6 dw6Var = this.J;
                dw6Var.getClass();
                dw6Var.h(this);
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
                for (pw9 pw9Var : this.M) {
                    pw9Var.G(false);
                }
                dw6 dw6Var = this.J;
                dw6Var.getClass();
                dw6Var.h(this);
            }
        }
    }

    public final v5c y(qz8 qz8Var) {
        int length = this.M.length;
        for (int i = 0; i < length; i++) {
            if (qz8Var.equals(this.N[i])) {
                return this.M[i];
            }
        }
        if (this.O) {
            xjd.f("ProgressiveMediaPeriod", "Extractor added new track (id=" + qz8Var.a + ") after finishing tracks.");
            return new cp3();
        }
        pw9 pw9Var = new pw9(this.n, this.c, this.f);
        nz8 nz8Var = new nz8(pw9Var);
        pw9Var.f = this;
        int i2 = length + 1;
        qz8[] qz8VarArr = (qz8[]) Arrays.copyOf(this.N, i2);
        qz8VarArr[length] = qz8Var;
        String str = egc.a;
        this.N = qz8VarArr;
        pw9[] pw9VarArr = (pw9[]) Arrays.copyOf(this.M, i2);
        pw9VarArr[length] = pw9Var;
        this.M = pw9VarArr;
        nz8[] nz8VarArr = (nz8[]) Arrays.copyOf(this.L, i2);
        nz8VarArr[length] = nz8Var;
        this.L = nz8VarArr;
        return nz8Var;
    }

    public final void z(r2a r2aVar) {
        r2a qc0Var;
        boolean z;
        if (this.K == null) {
            qc0Var = r2aVar;
        } else {
            qc0Var = new qc0(-9223372036854775807L);
        }
        this.T = qc0Var;
        this.U = r2aVar.h();
        byte b = 1;
        if (!this.e0 && r2aVar.h() == -9223372036854775807L) {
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
            this.h.v(this.U, r2aVar, z);
        } else {
            u();
        }
    }
}
