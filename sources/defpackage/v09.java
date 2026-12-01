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
public final class v09 implements bx6, m94, qd6, ud6, rx9 {
    public static final Map l0;
    public static final jq4 m0;
    public final u07 E;
    public final rs2 F;
    public final p09 G;
    public final p09 H;
    public final Handler I;
    public ax6 J;
    public ro5 K;
    public r09[] L;
    public sx9[] M;
    public u09[] N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public sda S;
    public u3a T;
    public long U;
    public boolean V;
    public byte W;
    public final long X = Long.MIN_VALUE;
    public boolean Y;
    public boolean Z;
    public final Uri a;
    public boolean a0;
    public final n83 b;
    public boolean b0;
    public final ws3 c;
    public int c0;
    public final rcf d;
    public final ArrayList d0;
    public final jp e;
    public boolean e0;
    public final ts3 f;
    public long f0;
    public long g0;
    public final x09 h;
    public boolean h0;
    public int i0;
    public boolean j0;
    public boolean k0;
    public final u07 n;
    public final String r;
    public final long s;
    public final jq4 w;
    public final long x;
    public final u07 y;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        l0 = DesugarCollections.unmodifiableMap(hashMap);
        iq4 iq4Var = new iq4();
        iq4Var.a = "icy";
        iq4Var.s = pj7.n("application/x-icy");
        m0 = new jq4(iq4Var);
    }

    public v09(Uri uri, n83 n83Var, u07 u07Var, ws3 ws3Var, ts3 ts3Var, rcf rcfVar, jp jpVar, x09 x09Var, u07 u07Var2, String str, int i, jq4 jq4Var, long j, le9 le9Var) {
        u07 u07Var3;
        this.a = uri;
        this.b = n83Var;
        this.c = ws3Var;
        this.f = ts3Var;
        this.d = rcfVar;
        this.e = jpVar;
        this.h = x09Var;
        this.n = u07Var2;
        this.r = str;
        this.s = i;
        this.w = jq4Var;
        if (le9Var != null) {
            u07Var3 = new u07(le9Var, (byte) 5);
        } else {
            u07Var3 = new u07("ProgressiveMediaPeriod");
        }
        this.y = u07Var3;
        this.E = u07Var;
        this.x = j;
        this.F = new rs2();
        this.G = new p09(this, (byte) 1);
        this.H = new p09(this, (byte) 2);
        this.I = mhc.q(null);
        this.N = new u09[0];
        this.M = new sx9[0];
        this.L = new r09[0];
        this.d0 = new ArrayList();
        this.g0 = -9223372036854775807L;
        this.W = (byte) 1;
    }

    public final void A() {
        s09 s09Var = new s09(this, this.a, this.b, this.E, this, this.F);
        if (this.P) {
            y1f.p(p());
            long j = this.X;
            if (j == Long.MIN_VALUE) {
                j = this.U;
            }
            if (j != -9223372036854775807L && this.g0 > j) {
                this.j0 = true;
                this.g0 = -9223372036854775807L;
                return;
            }
            u3a u3aVar = this.T;
            u3aVar.getClass();
            long j2 = u3aVar.e(this.g0).a.b;
            long j3 = this.g0;
            s09Var.h.a = j2;
            s09Var.s = j3;
            s09Var.r = true;
            s09Var.y = false;
            for (sx9 sx9Var : this.M) {
                sx9Var.t = this.g0;
            }
            this.g0 = -9223372036854775807L;
        }
        this.i0 = i();
        this.y.x0(s09Var, this, this.d.v3(this.W));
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
    public final void W0(td6 td6Var, long j, long j2, int i) {
        s09 s09Var = (s09) td6Var;
        b7b b7bVar = s09Var.c;
        nd6 nd6Var = new nd6(s09Var.a, s09Var.w, j);
        if (i != 0) {
            nd6Var.d = b7bVar.c;
            nd6Var.e = b7bVar.d;
            nd6Var.f = j2;
            nd6Var.g = b7bVar.b;
        }
        this.e.u(new od6(nd6Var), 1, -1, null, 0, null, s09Var.s, this.U, i);
    }

    @Override
    public final void a() {
        this.I.post(this.G);
    }

    @Override
    public final void b() {
        sx9[] sx9VarArr;
        for (sx9 sx9Var : this.M) {
            sx9Var.G(true);
            qs3 qs3Var = sx9Var.h;
            if (qs3Var != null) {
                qs3Var.c(sx9Var.e);
                sx9Var.h = null;
                sx9Var.g = null;
            }
        }
        u07 u07Var = this.E;
        k94 k94Var = (k94) u07Var.c;
        if (k94Var != null) {
            k94Var.release();
            u07Var.c = null;
        }
        u07Var.d = null;
    }

    @Override
    public final long c(k84[] k84VarArr, boolean[] zArr, ux9[] ux9VarArr, boolean[] zArr2, long j) {
        boolean z;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        boolean[] zArr3;
        z6c z6cVar;
        k84 k84Var;
        boolean z4;
        boolean z5;
        boolean z6;
        k84[] k84VarArr2 = k84VarArr;
        long j2 = j;
        g();
        sda sdaVar = this.S;
        z6c z6cVar2 = (z6c) sdaVar.a;
        boolean[] zArr4 = (boolean[]) sdaVar.c;
        int i = this.c0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            z = true;
            if (i3 < k84VarArr2.length) {
                k84 k84Var2 = k84VarArr2[i3];
                if (k84Var2 != null && Objects.equals(z6cVar2.a(z6cVar2.b(k84Var2.c())).d[0].t, "application/x-itut-t35")) {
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
            int length = k84VarArr2.length;
            arrayList = this.d0;
            if (i4 >= length) {
                break;
            }
            ux9 ux9Var = ux9VarArr[i4];
            if (ux9Var != null && (k84VarArr2[i4] == null || !zArr[i4] || (z2 && (ux9Var instanceof n67)))) {
                if (ux9Var instanceof n67) {
                    n67 n67Var = (n67) ux9Var;
                    arrayList.remove(n67Var);
                    int i5 = n67Var.a.a;
                    y1f.p(zArr4[i5]);
                    this.c0--;
                    zArr4[i5] = false;
                    int i6 = n67Var.b.a;
                    y1f.p(zArr4[i6]);
                    this.c0--;
                    zArr4[i6] = false;
                } else {
                    int i7 = ((t09) ux9Var).a;
                    y1f.p(zArr4[i7]);
                    this.c0--;
                    zArr4[i7] = false;
                }
                ux9VarArr[i4] = null;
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
        while (i8 < k84VarArr2.length) {
            if (ux9VarArr[i8] == null && (k84Var = k84VarArr2[i8]) != null) {
                if (k84Var.length() == z) {
                    z4 = z;
                } else {
                    z4 = i2;
                }
                y1f.p(z4);
                if (k84Var.j(i2) == 0) {
                    z5 = z;
                } else {
                    z5 = i2;
                }
                y1f.p(z5);
                int b = z6cVar2.b(k84Var.c());
                y1f.p(!zArr4[b]);
                boolean z8 = z;
                this.c0++;
                zArr4[b] = z8;
                z7 |= k84Var.n().z;
                int i9 = i2;
                t09 t09Var = new t09(this, b, k84Var.n().z);
                if (Build.VERSION.SDK_INT >= 37 && !z2 && pj7.m(k84Var.n().t)) {
                    int i10 = i9;
                    while (i10 < z6cVar2.a) {
                        if (ul2.e(z6cVar2.a(i10).d[i9])) {
                            y1f.p(!zArr4[i10]);
                            this.c0++;
                            zArr4[i10] = z8;
                            zArr3 = zArr4;
                            z6cVar = z6cVar2;
                            ?? n67Var2 = new n67(t09Var, new t09(this, i10, i9), k84Var.n());
                            arrayList.add(n67Var2);
                            t09Var = n67Var2;
                            break;
                        }
                        i10++;
                        i9 = 0;
                    }
                }
                zArr3 = zArr4;
                z6cVar = z6cVar2;
                ux9VarArr[i8] = t09Var;
                zArr2[i8] = z8;
                if (!z3) {
                    sx9 sx9Var = this.M[b];
                    if (sx9Var.v() != 0 && !sx9Var.J(j2, z8)) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z3 = z6;
                }
            } else {
                zArr3 = zArr4;
                z6cVar = z6cVar2;
            }
            i8++;
            k84VarArr2 = k84VarArr;
            zArr4 = zArr3;
            z6cVar2 = z6cVar;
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
            u07 u07Var = this.y;
            if (u07Var.Z()) {
                for (sx9 sx9Var2 : this.M) {
                    sx9Var2.l();
                }
                u07Var.w();
            } else {
                boolean z9 = false;
                this.j0 = false;
                sx9[] sx9VarArr = this.M;
                int length2 = sx9VarArr.length;
                int i11 = 0;
                while (i11 < length2) {
                    sx9VarArr[i11].G(z9);
                    i11++;
                    z9 = false;
                }
            }
        } else if (z3) {
            j2 = k(j2);
            for (int i12 = 0; i12 < ux9VarArr.length; i12++) {
                ux9 ux9Var2 = ux9VarArr[i12];
                if (ux9Var2 != null) {
                    zArr2[i12] = true;
                    if (ux9Var2 instanceof n67) {
                        n67 n67Var3 = (n67) ux9Var2;
                        n67Var3.e.clear();
                        n67Var3.h = null;
                        n67Var3.n = -9223372036854775807L;
                        n67Var3.r = false;
                        n67Var3.s = false;
                        n67Var3.d.clear();
                    }
                }
            }
        }
        this.Y = true;
        return j2;
    }

    @Override
    public final c7c c0(int i, int i2) {
        return y(new u09(i, false));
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
    public final boolean f() {
        boolean z;
        if (!this.j0 && this.y.Z()) {
            rs2 rs2Var = this.F;
            synchronized (rs2Var) {
                z = rs2Var.b;
            }
            if (z) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void f0(u3a u3aVar) {
        this.I.post(new yr8(this, u3aVar, (byte) 24));
    }

    @Override
    public final rd6 f2(td6 td6Var, long j, long j2, IOException iOException, int i) {
        long min;
        int i2;
        rd6 rd6Var;
        u3a u3aVar;
        s09 s09Var = (s09) td6Var;
        b7b b7bVar = s09Var.c;
        nd6 nd6Var = new nd6(s09Var.a, s09Var.w, j);
        nd6Var.d = b7bVar.c;
        nd6Var.e = b7bVar.d;
        nd6Var.f = j2;
        nd6Var.g = b7bVar.b;
        od6 od6Var = new od6(nd6Var);
        String str = mhc.a;
        this.d.getClass();
        for (Throwable th = iOException; th != null; th = th.getCause()) {
            if ((th instanceof q28) || (th instanceof FileNotFoundException) || (th instanceof kl5) || (th instanceof vd6) || ((th instanceof q83) && ((q83) th).a == 2008)) {
                min = -9223372036854775807L;
                break;
            }
        }
        min = Math.min((i - 1) * 1000, 5000);
        if (min == -9223372036854775807L) {
            rd6Var = u07.E;
        } else {
            int i3 = i();
            if (i3 > this.i0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            if (!this.e0 && ((u3aVar = this.T) == null || u3aVar.h() == -9223372036854775807L)) {
                if (this.P && !C()) {
                    this.h0 = true;
                    rd6Var = u07.y;
                } else {
                    this.Z = this.P;
                    this.f0 = 0L;
                    this.i0 = 0;
                    for (sx9 sx9Var : this.M) {
                        sx9Var.G(false);
                    }
                    s09Var.h.a = 0L;
                    s09Var.s = 0L;
                    s09Var.r = true;
                    s09Var.y = false;
                }
            } else {
                this.i0 = i3;
            }
            rd6Var = new rd6(i2, min);
        }
        this.e.r(od6Var, 1, -1, null, 0, null, s09Var.s, this.U, iOException, !rd6Var.a());
        return rd6Var;
    }

    public final void g() {
        y1f.p(this.P);
        this.S.getClass();
        this.T.getClass();
    }

    @Override
    public final void g0(td6 td6Var, long j, long j2) {
        long j3;
        s09 s09Var = (s09) td6Var;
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
        b7b b7bVar = s09Var.c;
        nd6 nd6Var = new nd6(s09Var.a, s09Var.w, j);
        nd6Var.d = b7bVar.c;
        nd6Var.e = b7bVar.d;
        nd6Var.f = j2;
        nd6Var.g = b7bVar.b;
        od6 od6Var = new od6(nd6Var);
        this.d.getClass();
        this.e.q(od6Var, 1, -1, null, 0, null, s09Var.s, this.U);
        this.j0 = true;
        ax6 ax6Var = this.J;
        ax6Var.getClass();
        ax6Var.z(this);
    }

    @Override
    public final long h(long j, v3a v3aVar) {
        g();
        if (!this.T.c()) {
            return 0L;
        }
        t3a e = this.T.e(j);
        return v3aVar.a(j, e.a.a, e.b.a);
    }

    public final int i() {
        int i = 0;
        for (sx9 sx9Var : this.M) {
            i += sx9Var.z();
        }
        return i;
    }

    @Override
    public final void j() {
        int v3 = this.d.v3(this.W);
        u07 u07Var = this.y;
        IOException iOException = (IOException) u07Var.d;
        if (iOException == null) {
            sd6 sd6Var = (sd6) u07Var.c;
            if (sd6Var != null) {
                if (v3 == Integer.MIN_VALUE) {
                    v3 = sd6Var.a;
                }
                IOException iOException2 = sd6Var.e;
                if (iOException2 != null && sd6Var.f > v3) {
                    throw iOException2;
                }
            }
            if (this.j0 && !this.P) {
                throw q28.a("Loading finished before preparation is complete.", null);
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
            n67 n67Var = (n67) obj;
            n67Var.e.clear();
            n67Var.h = null;
            n67Var.n = -9223372036854775807L;
            n67Var.r = false;
            n67Var.s = false;
            n67Var.d.clear();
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
        u07 u07Var = this.y;
        if (b != 7 && (this.j0 || u07Var.Z())) {
            int length = this.M.length;
            for (int i3 = 0; i3 < length; i3++) {
                sx9 sx9Var = this.M[i3];
                if (!this.L[i3].d.get()) {
                    if (this.R) {
                        sx9Var.I(sx9Var.q);
                    } else {
                        long r = sx9Var.r();
                        if (r != Long.MIN_VALUE && j <= r && (i = sx9Var.q) == 0 && z) {
                            sx9Var.I(i);
                        } else if (sx9Var.J(j, this.j0)) {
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
        if (u07Var.Z()) {
            for (sx9 sx9Var2 : this.M) {
                sx9Var2.l();
            }
            u07Var.w();
            return j;
        }
        u07Var.d = null;
        for (sx9 sx9Var3 : this.M) {
            sx9Var3.G(false);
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
                sda sdaVar = this.S;
                sdaVar.getClass();
                if (!((boolean[]) sdaVar.c)[i]) {
                }
            }
            j = Math.max(j, this.M[i].s());
        }
        return j;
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
    public final void o(ax6 ax6Var, long j) {
        this.J = ax6Var;
        jq4 jq4Var = this.w;
        if (jq4Var != null) {
            c0(0, 3).g(jq4Var);
            z(new ks5(-9223372036854775807L, new long[]{0}, new long[]{0}));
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
    public final z6c q() {
        g();
        return (z6c) this.S.a;
    }

    @Override
    public final boolean r(ce6 ce6Var) {
        if (!this.j0) {
            u07 u07Var = this.y;
            if (!u07Var.V() && !this.h0) {
                if ((!this.P && this.w == null) || this.c0 != 0) {
                    boolean e = this.F.e();
                    if (!u07Var.Z()) {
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
                sda sdaVar = this.S;
                if (((boolean[]) sdaVar.b)[i] && ((boolean[]) sdaVar.c)[i]) {
                    sx9 sx9Var = this.M[i];
                    synchronized (sx9Var) {
                        z = sx9Var.z;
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
    public final void t(long j) {
        boolean z;
        if (this.c0 > 0 && !p()) {
            boolean z2 = false;
            if (this.X != Long.MIN_VALUE) {
                g();
                boolean z3 = true;
                int i = 0;
                while (true) {
                    sx9[] sx9VarArr = this.M;
                    if (i >= sx9VarArr.length) {
                        break;
                    }
                    sda sdaVar = this.S;
                    if (((boolean[]) sdaVar.c)[i] && (((boolean[]) sdaVar.b)[i] || !this.Q)) {
                        sx9 sx9Var = sx9VarArr[i];
                        synchronized (sx9Var) {
                            if (sx9Var.x != -1) {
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
        gj7 a;
        char c;
        long j = this.x;
        if (!this.k0 && !this.P && this.O && this.T != null) {
            boolean z3 = false;
            for (sx9 sx9Var : this.M) {
                if (sx9Var.y() == null) {
                    return;
                }
            }
            rs2 rs2Var = this.F;
            synchronized (rs2Var) {
                rs2Var.b = false;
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
                jq4 y = this.M[i2].y();
                y.getClass();
                int h = pj7.h(y.t);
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
            y6c[] y6cVarArr = new y6c[length];
            boolean[] zArr = new boolean[length];
            int i4 = 0;
            while (i4 < length) {
                jq4 y2 = this.M[i4].y();
                y2.getClass();
                String str = y2.t;
                boolean i5 = pj7.i(str);
                if (!i5 && !pj7.m(str)) {
                    z = z3;
                } else {
                    z = true;
                }
                zArr[i4] = z;
                boolean z4 = z3;
                this.Q |= z;
                boolean k = pj7.k(str);
                if (j != -9223372036854775807L && length == 1 && k) {
                    z2 = true;
                } else {
                    z2 = z4 ? 1 : 0;
                }
                this.R = z2;
                ro5 ro5Var = this.K;
                if (ro5Var != null) {
                    int i6 = ro5Var.a;
                    if (i5 || this.N[i4].b) {
                        gj7 gj7Var = y2.m;
                        if (gj7Var == null) {
                            ej7[] ej7VarArr = new ej7[1];
                            ej7VarArr[z4 ? 1 : 0] = ro5Var;
                            a = new gj7(ej7VarArr);
                        } else {
                            ej7[] ej7VarArr2 = new ej7[1];
                            ej7VarArr2[z4 ? 1 : 0] = ro5Var;
                            a = gj7Var.a(ej7VarArr2);
                        }
                        iq4 a2 = y2.a();
                        a2.l = a;
                        y2 = new jq4(a2);
                    }
                    if (i5 && y2.i == -1 && y2.j == -1 && i6 != -1) {
                        iq4 a3 = y2.a();
                        a3.i = i6;
                        y2 = new jq4(a3);
                    }
                }
                int x = this.c.x(y2);
                iq4 a4 = y2.a();
                a4.W = x;
                jq4 jq4Var = new jq4(a4);
                if (i4 != i3) {
                    iq4 a5 = jq4Var.a();
                    a5.m = Integer.toString(i3);
                    jq4Var = new jq4(a5);
                }
                String num = Integer.toString(i4);
                jq4[] jq4VarArr = new jq4[1];
                jq4VarArr[z4 ? 1 : 0] = jq4Var;
                y6cVarArr[i4] = new y6c(num, jq4VarArr);
                this.M[i4].K(this.X);
                i4++;
                z3 = z4 ? 1 : 0;
            }
            z6c z6cVar = new z6c(y6cVarArr);
            ?? obj = new Object();
            obj.a = z6cVar;
            obj.b = zArr;
            int i7 = z6cVar.a;
            obj.c = new boolean[i7];
            obj.d = new boolean[i7];
            this.S = obj;
            if (this.R && this.U == -9223372036854775807L) {
                this.U = j;
                this.T = new q09(this, this.T);
            }
            this.h.v(this.U, this.T, this.V);
            this.P = true;
            ax6 ax6Var = this.J;
            ax6Var.getClass();
            ax6Var.a(this);
        }
    }

    public final void v(int i) {
        g();
        sda sdaVar = this.S;
        boolean[] zArr = (boolean[]) sdaVar.d;
        if (!zArr[i]) {
            jq4 jq4Var = ((z6c) sdaVar.a).a(i).d[0];
            this.e.i(pj7.h(jq4Var.t), jq4Var, 0, null, this.f0);
            zArr[i] = true;
        }
    }

    @Override
    public final void w(td6 td6Var, long j, long j2, boolean z) {
        s09 s09Var = (s09) td6Var;
        b7b b7bVar = s09Var.c;
        nd6 nd6Var = new nd6(s09Var.a, s09Var.w, j);
        nd6Var.d = b7bVar.c;
        nd6Var.e = b7bVar.d;
        nd6Var.f = j2;
        nd6Var.g = b7bVar.b;
        od6 od6Var = new od6(nd6Var);
        this.d.getClass();
        this.e.o(od6Var, 1, -1, null, 0, null, s09Var.s, this.U);
        if (!z) {
            for (sx9 sx9Var : this.M) {
                sx9Var.G(false);
            }
            if (this.c0 > 0) {
                ax6 ax6Var = this.J;
                ax6Var.getClass();
                ax6Var.z(this);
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
                for (sx9 sx9Var : this.M) {
                    sx9Var.G(false);
                }
                ax6 ax6Var = this.J;
                ax6Var.getClass();
                ax6Var.z(this);
            }
        }
    }

    public final c7c y(u09 u09Var) {
        int length = this.M.length;
        for (int i = 0; i < length; i++) {
            if (u09Var.equals(this.N[i])) {
                return this.M[i];
            }
        }
        if (this.O) {
            bld.f("ProgressiveMediaPeriod", "Extractor added new track (id=" + u09Var.a + ") after finishing tracks.");
            return new vp3();
        }
        sx9 sx9Var = new sx9(this.n, this.c, this.f);
        r09 r09Var = new r09(sx9Var);
        sx9Var.f = this;
        int i2 = length + 1;
        u09[] u09VarArr = (u09[]) Arrays.copyOf(this.N, i2);
        u09VarArr[length] = u09Var;
        String str = mhc.a;
        this.N = u09VarArr;
        sx9[] sx9VarArr = (sx9[]) Arrays.copyOf(this.M, i2);
        sx9VarArr[length] = sx9Var;
        this.M = sx9VarArr;
        r09[] r09VarArr = (r09[]) Arrays.copyOf(this.L, i2);
        r09VarArr[length] = r09Var;
        this.L = r09VarArr;
        return r09Var;
    }

    public final void z(u3a u3aVar) {
        u3a ad0Var;
        boolean z;
        if (this.K == null) {
            ad0Var = u3aVar;
        } else {
            ad0Var = new ad0(-9223372036854775807L);
        }
        this.T = ad0Var;
        this.U = u3aVar.h();
        byte b = 1;
        if (!this.e0 && u3aVar.h() == -9223372036854775807L) {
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
            this.h.v(this.U, u3aVar, z);
        } else {
            u();
        }
    }
}
