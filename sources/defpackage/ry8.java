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
public final class ry8 implements vv6, j94, kc6, oc6, qv9 {
    public static final Map l0;
    public static final np4 m0;
    public final oz6 E;
    public final us2 F;
    public final ly8 G;
    public final ly8 H;
    public final Handler I;
    public uv6 J;
    public ln5 K;
    public ny8[] L;
    public rv9[] M;
    public qy8[] N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public nba S;
    public s1a T;
    public long U;
    public boolean V;
    public byte W;
    public final long X = Long.MIN_VALUE;
    public boolean Y;
    public boolean Z;
    public final Uri a;
    public boolean a0;
    public final p83 b;
    public boolean b0;
    public final xs3 c;
    public int c0;
    public final iaf d;
    public final ArrayList d0;
    public final kq e;
    public boolean e0;
    public final us3 f;
    public long f0;
    public long g0;
    public final ty8 h;
    public boolean h0;
    public int i0;
    public boolean j0;
    public boolean k0;
    public final oz6 n;
    public final String r;
    public final long s;
    public final np4 w;
    public final long x;
    public final oz6 y;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        l0 = DesugarCollections.unmodifiableMap(hashMap);
        mp4 mp4Var = new mp4();
        mp4Var.a = "icy";
        mp4Var.s = hi7.n("application/x-icy");
        m0 = new np4(mp4Var);
    }

    public ry8(Uri uri, p83 p83Var, oz6 oz6Var, xs3 xs3Var, us3 us3Var, iaf iafVar, kq kqVar, ty8 ty8Var, oz6 oz6Var2, String str, int i, np4 np4Var, long j, jc9 jc9Var) {
        oz6 oz6Var3;
        this.a = uri;
        this.b = p83Var;
        this.c = xs3Var;
        this.f = us3Var;
        this.d = iafVar;
        this.e = kqVar;
        this.h = ty8Var;
        this.n = oz6Var2;
        this.r = str;
        this.s = i;
        this.w = np4Var;
        if (jc9Var != null) {
            oz6Var3 = new oz6(jc9Var, (byte) 5);
        } else {
            oz6Var3 = new oz6("ProgressiveMediaPeriod");
        }
        this.y = oz6Var3;
        this.E = oz6Var;
        this.x = j;
        this.F = new us2();
        this.G = new ly8(this, (byte) 1);
        this.H = new ly8(this, (byte) 2);
        this.I = ifc.q(null);
        this.N = new qy8[0];
        this.M = new rv9[0];
        this.L = new ny8[0];
        this.d0 = new ArrayList();
        this.g0 = -9223372036854775807L;
        this.W = (byte) 1;
    }

    public final void A() {
        oy8 oy8Var = new oy8(this, this.a, this.b, this.E, this, this.F);
        if (this.P) {
            kze.p(p());
            long j = this.X;
            if (j == Long.MIN_VALUE) {
                j = this.U;
            }
            if (j != -9223372036854775807L && this.g0 > j) {
                this.j0 = true;
                this.g0 = -9223372036854775807L;
                return;
            }
            s1a s1aVar = this.T;
            s1aVar.getClass();
            long j2 = s1aVar.e(this.g0).a.b;
            long j3 = this.g0;
            oy8Var.h.a = j2;
            oy8Var.s = j3;
            oy8Var.r = true;
            oy8Var.y = false;
            for (rv9 rv9Var : this.M) {
                rv9Var.t = this.g0;
            }
            this.g0 = -9223372036854775807L;
        }
        this.i0 = i();
        this.y.t0(oy8Var, this, this.d.v3(this.W));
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
    public final void R0(nc6 nc6Var, long j, long j2, int i) {
        oy8 oy8Var = (oy8) nc6Var;
        v4b v4bVar = oy8Var.c;
        hc6 hc6Var = new hc6(oy8Var.a, oy8Var.w, j);
        if (i != 0) {
            hc6Var.d = v4bVar.c;
            hc6Var.e = v4bVar.d;
            hc6Var.f = j2;
            hc6Var.g = v4bVar.b;
        }
        this.e.v(new ic6(hc6Var), 1, -1, null, 0, null, oy8Var.s, this.U, i);
    }

    @Override
    public final void a() {
        this.I.post(this.G);
    }

    @Override
    public final void b() {
        rv9[] rv9VarArr;
        for (rv9 rv9Var : this.M) {
            rv9Var.G(true);
            rs3 rs3Var = rv9Var.h;
            if (rs3Var != null) {
                rs3Var.c(rv9Var.e);
                rv9Var.h = null;
                rv9Var.g = null;
            }
        }
        oz6 oz6Var = this.E;
        h94 h94Var = (h94) oz6Var.c;
        if (h94Var != null) {
            h94Var.release();
            oz6Var.c = null;
        }
        oz6Var.d = null;
    }

    @Override
    public final long c(h84[] h84VarArr, boolean[] zArr, tv9[] tv9VarArr, boolean[] zArr2, long j) {
        boolean z;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        boolean[] zArr3;
        v4c v4cVar;
        h84 h84Var;
        boolean z4;
        boolean z5;
        boolean z6;
        h84[] h84VarArr2 = h84VarArr;
        long j2 = j;
        g();
        nba nbaVar = this.S;
        v4c v4cVar2 = (v4c) nbaVar.a;
        boolean[] zArr4 = (boolean[]) nbaVar.c;
        int i = this.c0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            z = true;
            if (i3 < h84VarArr2.length) {
                h84 h84Var2 = h84VarArr2[i3];
                if (h84Var2 != null && Objects.equals(v4cVar2.a(v4cVar2.b(h84Var2.c())).d[0].t, "application/x-itut-t35")) {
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
            int length = h84VarArr2.length;
            arrayList = this.d0;
            if (i4 >= length) {
                break;
            }
            tv9 tv9Var = tv9VarArr[i4];
            if (tv9Var != null && (h84VarArr2[i4] == null || !zArr[i4] || (z2 && (tv9Var instanceof h57)))) {
                if (tv9Var instanceof h57) {
                    h57 h57Var = (h57) tv9Var;
                    arrayList.remove(h57Var);
                    int i5 = h57Var.a.a;
                    kze.p(zArr4[i5]);
                    this.c0--;
                    zArr4[i5] = false;
                    int i6 = h57Var.b.a;
                    kze.p(zArr4[i6]);
                    this.c0--;
                    zArr4[i6] = false;
                } else {
                    int i7 = ((py8) tv9Var).a;
                    kze.p(zArr4[i7]);
                    this.c0--;
                    zArr4[i7] = false;
                }
                tv9VarArr[i4] = null;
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
        while (i8 < h84VarArr2.length) {
            if (tv9VarArr[i8] == null && (h84Var = h84VarArr2[i8]) != null) {
                if (h84Var.length() == z) {
                    z4 = z;
                } else {
                    z4 = i2;
                }
                kze.p(z4);
                if (h84Var.j(i2) == 0) {
                    z5 = z;
                } else {
                    z5 = i2;
                }
                kze.p(z5);
                int b = v4cVar2.b(h84Var.c());
                kze.p(!zArr4[b]);
                boolean z8 = z;
                this.c0++;
                zArr4[b] = z8;
                z7 |= h84Var.n().z;
                int i9 = i2;
                py8 py8Var = new py8(this, b, h84Var.n().z);
                if (Build.VERSION.SDK_INT >= 37 && !z2 && hi7.m(h84Var.n().t)) {
                    int i10 = i9;
                    while (i10 < v4cVar2.a) {
                        if (yl2.e(v4cVar2.a(i10).d[i9])) {
                            kze.p(!zArr4[i10]);
                            this.c0++;
                            zArr4[i10] = z8;
                            zArr3 = zArr4;
                            v4cVar = v4cVar2;
                            ?? h57Var2 = new h57(py8Var, new py8(this, i10, i9), h84Var.n());
                            arrayList.add(h57Var2);
                            py8Var = h57Var2;
                            break;
                        }
                        i10++;
                        i9 = 0;
                    }
                }
                zArr3 = zArr4;
                v4cVar = v4cVar2;
                tv9VarArr[i8] = py8Var;
                zArr2[i8] = z8;
                if (!z3) {
                    rv9 rv9Var = this.M[b];
                    if (rv9Var.v() != 0 && !rv9Var.J(j2, z8)) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z3 = z6;
                }
            } else {
                zArr3 = zArr4;
                v4cVar = v4cVar2;
            }
            i8++;
            h84VarArr2 = h84VarArr;
            zArr4 = zArr3;
            v4cVar2 = v4cVar;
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
            oz6 oz6Var = this.y;
            if (oz6Var.X()) {
                for (rv9 rv9Var2 : this.M) {
                    rv9Var2.l();
                }
                oz6Var.v();
            } else {
                boolean z9 = false;
                this.j0 = false;
                rv9[] rv9VarArr = this.M;
                int length2 = rv9VarArr.length;
                int i11 = 0;
                while (i11 < length2) {
                    rv9VarArr[i11].G(z9);
                    i11++;
                    z9 = false;
                }
            }
        } else if (z3) {
            j2 = k(j2);
            for (int i12 = 0; i12 < tv9VarArr.length; i12++) {
                tv9 tv9Var2 = tv9VarArr[i12];
                if (tv9Var2 != null) {
                    zArr2[i12] = true;
                    if (tv9Var2 instanceof h57) {
                        h57 h57Var3 = (h57) tv9Var2;
                        h57Var3.e.clear();
                        h57Var3.h = null;
                        h57Var3.n = -9223372036854775807L;
                        h57Var3.r = false;
                        h57Var3.s = false;
                        h57Var3.d.clear();
                    }
                }
            }
        }
        this.Y = true;
        return j2;
    }

    @Override
    public final lc6 c2(nc6 nc6Var, long j, long j2, IOException iOException, int i) {
        long min;
        int i2;
        lc6 lc6Var;
        s1a s1aVar;
        oy8 oy8Var = (oy8) nc6Var;
        v4b v4bVar = oy8Var.c;
        hc6 hc6Var = new hc6(oy8Var.a, oy8Var.w, j);
        hc6Var.d = v4bVar.c;
        hc6Var.e = v4bVar.d;
        hc6Var.f = j2;
        hc6Var.g = v4bVar.b;
        ic6 ic6Var = new ic6(hc6Var);
        String str = ifc.a;
        this.d.getClass();
        for (Throwable th = iOException; th != null; th = th.getCause()) {
            if ((th instanceof q08) || (th instanceof FileNotFoundException) || (th instanceof ek5) || (th instanceof pc6) || ((th instanceof s83) && ((s83) th).a == 2008)) {
                min = -9223372036854775807L;
                break;
            }
        }
        min = Math.min((i - 1) * 1000, 5000);
        if (min == -9223372036854775807L) {
            lc6Var = oz6.E;
        } else {
            int i3 = i();
            if (i3 > this.i0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            if (!this.e0 && ((s1aVar = this.T) == null || s1aVar.h() == -9223372036854775807L)) {
                if (this.P && !C()) {
                    this.h0 = true;
                    lc6Var = oz6.y;
                } else {
                    this.Z = this.P;
                    this.f0 = 0L;
                    this.i0 = 0;
                    for (rv9 rv9Var : this.M) {
                        rv9Var.G(false);
                    }
                    oy8Var.h.a = 0L;
                    oy8Var.s = 0L;
                    oy8Var.r = true;
                    oy8Var.y = false;
                }
            } else {
                this.i0 = i3;
            }
            lc6Var = new lc6(i2, min);
        }
        this.e.r(ic6Var, 1, -1, null, 0, null, oy8Var.s, this.U, iOException, !lc6Var.a());
        return lc6Var;
    }

    @Override
    public final void d() {
        this.b0 = true;
    }

    @Override
    public final boolean e() {
        boolean z;
        if (!this.j0 && this.y.X()) {
            us2 us2Var = this.F;
            synchronized (us2Var) {
                z = us2Var.b;
            }
            if (z) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final y4c e0(int i, int i2) {
        return y(new qy8(i, false));
    }

    @Override
    public final long f() {
        return t();
    }

    @Override
    public final void f0(nc6 nc6Var, long j, long j2) {
        long j3;
        oy8 oy8Var = (oy8) nc6Var;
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
        v4b v4bVar = oy8Var.c;
        hc6 hc6Var = new hc6(oy8Var.a, oy8Var.w, j);
        hc6Var.d = v4bVar.c;
        hc6Var.e = v4bVar.d;
        hc6Var.f = j2;
        hc6Var.g = v4bVar.b;
        ic6 ic6Var = new ic6(hc6Var);
        this.d.getClass();
        this.e.q(ic6Var, 1, -1, null, 0, null, oy8Var.s, this.U);
        this.j0 = true;
        uv6 uv6Var = this.J;
        uv6Var.getClass();
        uv6Var.r(this);
    }

    public final void g() {
        kze.p(this.P);
        this.S.getClass();
        this.T.getClass();
    }

    @Override
    public final long h(long j, t1a t1aVar) {
        g();
        if (!this.T.c()) {
            return 0L;
        }
        r1a e = this.T.e(j);
        return t1aVar.a(j, e.a.a, e.b.a);
    }

    public final int i() {
        int i = 0;
        for (rv9 rv9Var : this.M) {
            i += rv9Var.z();
        }
        return i;
    }

    @Override
    public final void j() {
        int v3 = this.d.v3(this.W);
        oz6 oz6Var = this.y;
        IOException iOException = (IOException) oz6Var.d;
        if (iOException == null) {
            mc6 mc6Var = (mc6) oz6Var.c;
            if (mc6Var != null) {
                if (v3 == Integer.MIN_VALUE) {
                    v3 = mc6Var.a;
                }
                IOException iOException2 = mc6Var.e;
                if (iOException2 != null && mc6Var.f > v3) {
                    throw iOException2;
                }
            }
            if (this.j0 && !this.P) {
                throw q08.a("Loading finished before preparation is complete.", null);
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
            h57 h57Var = (h57) obj;
            h57Var.e.clear();
            h57Var.h = null;
            h57Var.n = -9223372036854775807L;
            h57Var.r = false;
            h57Var.s = false;
            h57Var.d.clear();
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
        oz6 oz6Var = this.y;
        if (b != 7 && (this.j0 || oz6Var.X())) {
            int length = this.M.length;
            for (int i3 = 0; i3 < length; i3++) {
                rv9 rv9Var = this.M[i3];
                if (!this.L[i3].d.get()) {
                    if (this.R) {
                        rv9Var.I(rv9Var.q);
                    } else {
                        long r = rv9Var.r();
                        if (r != Long.MIN_VALUE && j <= r && (i = rv9Var.q) == 0 && z) {
                            rv9Var.I(i);
                        } else if (rv9Var.J(j, this.j0)) {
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
        if (oz6Var.X()) {
            for (rv9 rv9Var2 : this.M) {
                rv9Var2.l();
            }
            oz6Var.v();
            return j;
        }
        oz6Var.d = null;
        for (rv9 rv9Var3 : this.M) {
            rv9Var3.G(false);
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
                nba nbaVar = this.S;
                nbaVar.getClass();
                if (!((boolean[]) nbaVar.c)[i]) {
                }
            }
            j = Math.max(j, this.M[i].s());
        }
        return j;
    }

    @Override
    public final void m0(s1a s1aVar) {
        this.I.post(new lr8(this, s1aVar, (byte) 20));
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
    public final void o(uv6 uv6Var, long j) {
        this.J = uv6Var;
        np4 np4Var = this.w;
        if (np4Var != null) {
            e0(0, 3).g(np4Var);
            z(new gr5(-9223372036854775807L, new long[]{0}, new long[]{0}));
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
    public final v4c q() {
        g();
        return (v4c) this.S.a;
    }

    public final void r() {
        boolean z;
        boolean z2;
        yh7 a;
        char c;
        long j = this.x;
        if (!this.k0 && !this.P && this.O && this.T != null) {
            boolean z3 = false;
            for (rv9 rv9Var : this.M) {
                if (rv9Var.y() == null) {
                    return;
                }
            }
            us2 us2Var = this.F;
            synchronized (us2Var) {
                us2Var.b = false;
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
                int h = hi7.h(y.t);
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
            u4c[] u4cVarArr = new u4c[length];
            boolean[] zArr = new boolean[length];
            int i4 = 0;
            while (i4 < length) {
                np4 y2 = this.M[i4].y();
                y2.getClass();
                String str = y2.t;
                boolean i5 = hi7.i(str);
                if (!i5 && !hi7.m(str)) {
                    z = z3;
                } else {
                    z = true;
                }
                zArr[i4] = z;
                boolean z4 = z3;
                this.Q |= z;
                boolean k = hi7.k(str);
                if (j != -9223372036854775807L && length == 1 && k) {
                    z2 = true;
                } else {
                    z2 = z4 ? 1 : 0;
                }
                this.R = z2;
                ln5 ln5Var = this.K;
                if (ln5Var != null) {
                    int i6 = ln5Var.a;
                    if (i5 || this.N[i4].b) {
                        yh7 yh7Var = y2.m;
                        if (yh7Var == null) {
                            wh7[] wh7VarArr = new wh7[1];
                            wh7VarArr[z4 ? 1 : 0] = ln5Var;
                            a = new yh7(wh7VarArr);
                        } else {
                            wh7[] wh7VarArr2 = new wh7[1];
                            wh7VarArr2[z4 ? 1 : 0] = ln5Var;
                            a = yh7Var.a(wh7VarArr2);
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
                u4cVarArr[i4] = new u4c(num, np4VarArr);
                this.M[i4].K(this.X);
                i4++;
                z3 = z4 ? 1 : 0;
            }
            v4c v4cVar = new v4c(u4cVarArr);
            ?? obj = new Object();
            obj.a = v4cVar;
            obj.b = zArr;
            int i7 = v4cVar.a;
            obj.c = new boolean[i7];
            obj.d = new boolean[i7];
            this.S = obj;
            if (this.R && this.U == -9223372036854775807L) {
                this.U = j;
                this.T = new my8(this, this.T);
            }
            this.h.v(this.U, this.T, this.V);
            this.P = true;
            uv6 uv6Var = this.J;
            uv6Var.getClass();
            uv6Var.a(this);
        }
    }

    @Override
    public final boolean s(wc6 wc6Var) {
        if (!this.j0) {
            oz6 oz6Var = this.y;
            if (!oz6Var.T() && !this.h0) {
                if ((!this.P && this.w == null) || this.c0 != 0) {
                    boolean e = this.F.e();
                    if (!oz6Var.X()) {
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
        if (p()) {
            return this.g0;
        }
        if (this.Q) {
            int length = this.M.length;
            j = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                nba nbaVar = this.S;
                if (((boolean[]) nbaVar.b)[i] && ((boolean[]) nbaVar.c)[i]) {
                    rv9 rv9Var = this.M[i];
                    synchronized (rv9Var) {
                        z = rv9Var.z;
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
                    rv9[] rv9VarArr = this.M;
                    if (i >= rv9VarArr.length) {
                        break;
                    }
                    nba nbaVar = this.S;
                    if (((boolean[]) nbaVar.c)[i] && (((boolean[]) nbaVar.b)[i] || !this.Q)) {
                        rv9 rv9Var = rv9VarArr[i];
                        synchronized (rv9Var) {
                            if (rv9Var.x != -1) {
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
        nba nbaVar = this.S;
        boolean[] zArr = (boolean[]) nbaVar.d;
        if (!zArr[i]) {
            np4 np4Var = ((v4c) nbaVar.a).a(i).d[0];
            this.e.i(hi7.h(np4Var.t), np4Var, 0, null, this.f0);
            zArr[i] = true;
        }
    }

    @Override
    public final void w(nc6 nc6Var, long j, long j2, boolean z) {
        oy8 oy8Var = (oy8) nc6Var;
        v4b v4bVar = oy8Var.c;
        hc6 hc6Var = new hc6(oy8Var.a, oy8Var.w, j);
        hc6Var.d = v4bVar.c;
        hc6Var.e = v4bVar.d;
        hc6Var.f = j2;
        hc6Var.g = v4bVar.b;
        ic6 ic6Var = new ic6(hc6Var);
        this.d.getClass();
        this.e.o(ic6Var, 1, -1, null, 0, null, oy8Var.s, this.U);
        if (!z) {
            for (rv9 rv9Var : this.M) {
                rv9Var.G(false);
            }
            if (this.c0 > 0) {
                uv6 uv6Var = this.J;
                uv6Var.getClass();
                uv6Var.r(this);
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
                for (rv9 rv9Var : this.M) {
                    rv9Var.G(false);
                }
                uv6 uv6Var = this.J;
                uv6Var.getClass();
                uv6Var.r(this);
            }
        }
    }

    public final y4c y(qy8 qy8Var) {
        int length = this.M.length;
        for (int i = 0; i < length; i++) {
            if (qy8Var.equals(this.N[i])) {
                return this.M[i];
            }
        }
        if (this.O) {
            rid.f("ProgressiveMediaPeriod", "Extractor added new track (id=" + qy8Var.a + ") after finishing tracks.");
            return new wp3();
        }
        rv9 rv9Var = new rv9(this.n, this.c, this.f);
        ny8 ny8Var = new ny8(rv9Var);
        rv9Var.f = this;
        int i2 = length + 1;
        qy8[] qy8VarArr = (qy8[]) Arrays.copyOf(this.N, i2);
        qy8VarArr[length] = qy8Var;
        String str = ifc.a;
        this.N = qy8VarArr;
        rv9[] rv9VarArr = (rv9[]) Arrays.copyOf(this.M, i2);
        rv9VarArr[length] = rv9Var;
        this.M = rv9VarArr;
        ny8[] ny8VarArr = (ny8[]) Arrays.copyOf(this.L, i2);
        ny8VarArr[length] = ny8Var;
        this.L = ny8VarArr;
        return ny8Var;
    }

    public final void z(s1a s1aVar) {
        s1a qd0Var;
        boolean z;
        if (this.K == null) {
            qd0Var = s1aVar;
        } else {
            qd0Var = new qd0(-9223372036854775807L);
        }
        this.T = qd0Var;
        this.U = s1aVar.h();
        byte b = 1;
        if (!this.e0 && s1aVar.h() == -9223372036854775807L) {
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
            this.h.v(this.U, s1aVar, z);
        } else {
            r();
        }
    }
}
