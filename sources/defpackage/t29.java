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
public final class t29 implements gy6, ga4, we6, af6, oz9 {
    public static final Map l0;
    public static final mr4 m0;
    public final z17 E;
    public final kt2 F;
    public final n29 G;
    public final n29 H;
    public final Handler I;
    public fy6 J;
    public up5 K;
    public p29[] L;
    public pz9[] M;
    public s29[] N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public ofa S;
    public s5a T;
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
    public final st3 c;
    public int c0;
    public final fff d;
    public final ArrayList d0;
    public final xp e;
    public boolean e0;
    public final pt3 f;
    public long f0;
    public long g0;
    public final v29 h;
    public boolean h0;
    public int i0;
    public boolean j0;
    public boolean k0;
    public final z17 n;
    public final String r;
    public final long s;
    public final mr4 w;
    public final long x;
    public final z17 y;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        l0 = DesugarCollections.unmodifiableMap(hashMap);
        lr4 lr4Var = new lr4();
        lr4Var.a = "icy";
        lr4Var.s = uk7.n("application/x-icy");
        m0 = new mr4(lr4Var);
    }

    public t29(Uri uri, g93 g93Var, z17 z17Var, st3 st3Var, pt3 pt3Var, fff fffVar, xp xpVar, v29 v29Var, z17 z17Var2, String str, int i, mr4 mr4Var, long j, gg9 gg9Var) {
        z17 z17Var3;
        this.a = uri;
        this.b = g93Var;
        this.c = st3Var;
        this.f = pt3Var;
        this.d = fffVar;
        this.e = xpVar;
        this.h = v29Var;
        this.n = z17Var2;
        this.r = str;
        this.s = i;
        this.w = mr4Var;
        if (gg9Var != null) {
            z17Var3 = new z17(gg9Var, (byte) 5);
        } else {
            z17Var3 = new z17("ProgressiveMediaPeriod");
        }
        this.y = z17Var3;
        this.E = z17Var;
        this.x = j;
        this.F = new kt2();
        this.G = new n29(this, (byte) 1);
        this.H = new n29(this, (byte) 2);
        this.I = wjc.q(null);
        this.N = new s29[0];
        this.M = new pz9[0];
        this.L = new p29[0];
        this.d0 = new ArrayList();
        this.g0 = -9223372036854775807L;
        this.W = (byte) 1;
    }

    public final void A() {
        q29 q29Var = new q29(this, this.a, this.b, this.E, this, this.F);
        if (this.P) {
            q4f.p(p());
            long j = this.X;
            if (j == Long.MIN_VALUE) {
                j = this.U;
            }
            if (j != -9223372036854775807L && this.g0 > j) {
                this.j0 = true;
                this.g0 = -9223372036854775807L;
                return;
            }
            s5a s5aVar = this.T;
            s5aVar.getClass();
            long j2 = s5aVar.e(this.g0).a.b;
            long j3 = this.g0;
            q29Var.h.a = j2;
            q29Var.s = j3;
            q29Var.r = true;
            q29Var.y = false;
            for (pz9 pz9Var : this.M) {
                pz9Var.t = this.g0;
            }
            this.g0 = -9223372036854775807L;
        }
        this.i0 = i();
        this.y.y0(q29Var, this, this.d.v3(this.W));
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
    public final void S0(ze6 ze6Var, long j, long j2, int i) {
        q29 q29Var = (q29) ze6Var;
        h9b h9bVar = q29Var.c;
        te6 te6Var = new te6(q29Var.a, q29Var.w, j);
        if (i != 0) {
            te6Var.d = h9bVar.c;
            te6Var.e = h9bVar.d;
            te6Var.f = j2;
            te6Var.g = h9bVar.b;
        }
        this.e.v(new ue6(te6Var), 1, -1, null, 0, null, q29Var.s, this.U, i);
    }

    @Override
    public final void a() {
        this.I.post(this.G);
    }

    @Override
    public final void b() {
        pz9[] pz9VarArr;
        for (pz9 pz9Var : this.M) {
            pz9Var.G(true);
            mt3 mt3Var = pz9Var.h;
            if (mt3Var != null) {
                mt3Var.c(pz9Var.e);
                pz9Var.h = null;
                pz9Var.g = null;
            }
        }
        z17 z17Var = this.E;
        ea4 ea4Var = (ea4) z17Var.c;
        if (ea4Var != null) {
            ea4Var.release();
            z17Var.c = null;
        }
        z17Var.d = null;
    }

    @Override
    public final long c(f94[] f94VarArr, boolean[] zArr, rz9[] rz9VarArr, boolean[] zArr2, long j) {
        boolean z;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        boolean[] zArr3;
        g9c g9cVar;
        f94 f94Var;
        boolean z4;
        boolean z5;
        boolean z6;
        f94[] f94VarArr2 = f94VarArr;
        long j2 = j;
        g();
        ofa ofaVar = this.S;
        g9c g9cVar2 = (g9c) ofaVar.a;
        boolean[] zArr4 = (boolean[]) ofaVar.c;
        int i = this.c0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            z = true;
            if (i3 < f94VarArr2.length) {
                f94 f94Var2 = f94VarArr2[i3];
                if (f94Var2 != null && Objects.equals(g9cVar2.a(g9cVar2.b(f94Var2.c())).d[0].t, "application/x-itut-t35")) {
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
            rz9 rz9Var = rz9VarArr[i4];
            if (rz9Var != null && (f94VarArr2[i4] == null || !zArr[i4] || (z2 && (rz9Var instanceof s77)))) {
                if (rz9Var instanceof s77) {
                    s77 s77Var = (s77) rz9Var;
                    arrayList.remove(s77Var);
                    int i5 = s77Var.a.a;
                    q4f.p(zArr4[i5]);
                    this.c0--;
                    zArr4[i5] = false;
                    int i6 = s77Var.b.a;
                    q4f.p(zArr4[i6]);
                    this.c0--;
                    zArr4[i6] = false;
                } else {
                    int i7 = ((r29) rz9Var).a;
                    q4f.p(zArr4[i7]);
                    this.c0--;
                    zArr4[i7] = false;
                }
                rz9VarArr[i4] = null;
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
            if (rz9VarArr[i8] == null && (f94Var = f94VarArr2[i8]) != null) {
                if (f94Var.length() == z) {
                    z4 = z;
                } else {
                    z4 = i2;
                }
                q4f.p(z4);
                if (f94Var.j(i2) == 0) {
                    z5 = z;
                } else {
                    z5 = i2;
                }
                q4f.p(z5);
                int b = g9cVar2.b(f94Var.c());
                q4f.p(!zArr4[b]);
                boolean z8 = z;
                this.c0++;
                zArr4[b] = z8;
                z7 |= f94Var.n().z;
                int i9 = i2;
                r29 r29Var = new r29(this, b, f94Var.n().z);
                if (Build.VERSION.SDK_INT >= 37 && !z2 && uk7.m(f94Var.n().t)) {
                    int i10 = i9;
                    while (i10 < g9cVar2.a) {
                        if (im2.e(g9cVar2.a(i10).d[i9])) {
                            q4f.p(!zArr4[i10]);
                            this.c0++;
                            zArr4[i10] = z8;
                            zArr3 = zArr4;
                            g9cVar = g9cVar2;
                            ?? s77Var2 = new s77(r29Var, new r29(this, i10, i9), f94Var.n());
                            arrayList.add(s77Var2);
                            r29Var = s77Var2;
                            break;
                        }
                        i10++;
                        i9 = 0;
                    }
                }
                zArr3 = zArr4;
                g9cVar = g9cVar2;
                rz9VarArr[i8] = r29Var;
                zArr2[i8] = z8;
                if (!z3) {
                    pz9 pz9Var = this.M[b];
                    if (pz9Var.v() != 0 && !pz9Var.J(j2, z8)) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z3 = z6;
                }
            } else {
                zArr3 = zArr4;
                g9cVar = g9cVar2;
            }
            i8++;
            f94VarArr2 = f94VarArr;
            zArr4 = zArr3;
            g9cVar2 = g9cVar;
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
            z17 z17Var = this.y;
            if (z17Var.Z()) {
                for (pz9 pz9Var2 : this.M) {
                    pz9Var2.l();
                }
                z17Var.w();
            } else {
                boolean z9 = false;
                this.j0 = false;
                pz9[] pz9VarArr = this.M;
                int length2 = pz9VarArr.length;
                int i11 = 0;
                while (i11 < length2) {
                    pz9VarArr[i11].G(z9);
                    i11++;
                    z9 = false;
                }
            }
        } else if (z3) {
            j2 = k(j2);
            for (int i12 = 0; i12 < rz9VarArr.length; i12++) {
                rz9 rz9Var2 = rz9VarArr[i12];
                if (rz9Var2 != null) {
                    zArr2[i12] = true;
                    if (rz9Var2 instanceof s77) {
                        s77 s77Var3 = (s77) rz9Var2;
                        s77Var3.e.clear();
                        s77Var3.h = null;
                        s77Var3.n = -9223372036854775807L;
                        s77Var3.r = false;
                        s77Var3.s = false;
                        s77Var3.d.clear();
                    }
                }
            }
        }
        this.Y = true;
        return j2;
    }

    @Override
    public final void d() {
        this.b0 = true;
    }

    @Override
    public final xe6 d2(ze6 ze6Var, long j, long j2, IOException iOException, int i) {
        long min;
        int i2;
        xe6 xe6Var;
        s5a s5aVar;
        q29 q29Var = (q29) ze6Var;
        h9b h9bVar = q29Var.c;
        te6 te6Var = new te6(q29Var.a, q29Var.w, j);
        te6Var.d = h9bVar.c;
        te6Var.e = h9bVar.d;
        te6Var.f = j2;
        te6Var.g = h9bVar.b;
        ue6 ue6Var = new ue6(te6Var);
        String str = wjc.a;
        this.d.getClass();
        for (Throwable th = iOException; th != null; th = th.getCause()) {
            if ((th instanceof o48) || (th instanceof FileNotFoundException) || (th instanceof nm5) || (th instanceof bf6) || ((th instanceof j93) && ((j93) th).a == 2008)) {
                min = -9223372036854775807L;
                break;
            }
        }
        min = Math.min((i - 1) * 1000, 5000);
        if (min == -9223372036854775807L) {
            xe6Var = z17.E;
        } else {
            int i3 = i();
            if (i3 > this.i0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            if (!this.e0 && ((s5aVar = this.T) == null || s5aVar.h() == -9223372036854775807L)) {
                if (this.P && !C()) {
                    this.h0 = true;
                    xe6Var = z17.y;
                } else {
                    this.Z = this.P;
                    this.f0 = 0L;
                    this.i0 = 0;
                    for (pz9 pz9Var : this.M) {
                        pz9Var.G(false);
                    }
                    q29Var.h.a = 0L;
                    q29Var.s = 0L;
                    q29Var.r = true;
                    q29Var.y = false;
                }
            } else {
                this.i0 = i3;
            }
            xe6Var = new xe6(i2, min);
        }
        this.e.s(ue6Var, 1, -1, null, 0, null, q29Var.s, this.U, iOException, !xe6Var.a());
        return xe6Var;
    }

    @Override
    public final long e() {
        return s();
    }

    @Override
    public final j9c e0(int i, int i2) {
        return y(new s29(i, false));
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
    public final void f0(ze6 ze6Var, long j, long j2) {
        long j3;
        q29 q29Var = (q29) ze6Var;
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
        h9b h9bVar = q29Var.c;
        te6 te6Var = new te6(q29Var.a, q29Var.w, j);
        te6Var.d = h9bVar.c;
        te6Var.e = h9bVar.d;
        te6Var.f = j2;
        te6Var.g = h9bVar.b;
        ue6 ue6Var = new ue6(te6Var);
        this.d.getClass();
        this.e.r(ue6Var, 1, -1, null, 0, null, q29Var.s, this.U);
        this.j0 = true;
        fy6 fy6Var = this.J;
        fy6Var.getClass();
        fy6Var.g(this);
    }

    public final void g() {
        q4f.p(this.P);
        this.S.getClass();
        this.T.getClass();
    }

    @Override
    public final long h(long j, t5a t5aVar) {
        g();
        if (!this.T.c()) {
            return 0L;
        }
        r5a e = this.T.e(j);
        return t5aVar.a(j, e.a.a, e.b.a);
    }

    public final int i() {
        int i = 0;
        for (pz9 pz9Var : this.M) {
            i += pz9Var.z();
        }
        return i;
    }

    @Override
    public final void j() {
        int v3 = this.d.v3(this.W);
        z17 z17Var = this.y;
        IOException iOException = (IOException) z17Var.d;
        if (iOException == null) {
            ye6 ye6Var = (ye6) z17Var.c;
            if (ye6Var != null) {
                if (v3 == Integer.MIN_VALUE) {
                    v3 = ye6Var.a;
                }
                IOException iOException2 = ye6Var.e;
                if (iOException2 != null && ye6Var.f > v3) {
                    throw iOException2;
                }
            }
            if (this.j0 && !this.P) {
                throw o48.a("Loading finished before preparation is complete.", null);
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
            s77 s77Var = (s77) obj;
            s77Var.e.clear();
            s77Var.h = null;
            s77Var.n = -9223372036854775807L;
            s77Var.r = false;
            s77Var.s = false;
            s77Var.d.clear();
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
        z17 z17Var = this.y;
        if (b != 7 && (this.j0 || z17Var.Z())) {
            int length = this.M.length;
            for (int i3 = 0; i3 < length; i3++) {
                pz9 pz9Var = this.M[i3];
                if (!this.L[i3].d.get()) {
                    if (this.R) {
                        pz9Var.I(pz9Var.q);
                    } else {
                        long r = pz9Var.r();
                        if (r != Long.MIN_VALUE && j <= r && (i = pz9Var.q) == 0 && z) {
                            pz9Var.I(i);
                        } else if (pz9Var.J(j, this.j0)) {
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
        if (z17Var.Z()) {
            for (pz9 pz9Var2 : this.M) {
                pz9Var2.l();
            }
            z17Var.w();
            return j;
        }
        z17Var.d = null;
        for (pz9 pz9Var3 : this.M) {
            pz9Var3.G(false);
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
                ofa ofaVar = this.S;
                ofaVar.getClass();
                if (!((boolean[]) ofaVar.c)[i]) {
                }
            }
            j = Math.max(j, this.M[i].s());
        }
        return j;
    }

    @Override
    public final void m0(s5a s5aVar) {
        this.I.post(new qy8(this, s5aVar, (byte) 4));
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
    public final void o(fy6 fy6Var, long j) {
        this.J = fy6Var;
        mr4 mr4Var = this.w;
        if (mr4Var != null) {
            e0(0, 3).g(mr4Var);
            z(new nt5(-9223372036854775807L, new long[]{0}, new long[]{0}));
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
    public final g9c q() {
        g();
        return (g9c) this.S.a;
    }

    @Override
    public final boolean r(if6 if6Var) {
        if (!this.j0) {
            z17 z17Var = this.y;
            if (!z17Var.V() && !this.h0) {
                if ((!this.P && this.w == null) || this.c0 != 0) {
                    boolean e = this.F.e();
                    if (!z17Var.Z()) {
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
                ofa ofaVar = this.S;
                if (((boolean[]) ofaVar.b)[i] && ((boolean[]) ofaVar.c)[i]) {
                    pz9 pz9Var = this.M[i];
                    synchronized (pz9Var) {
                        z = pz9Var.z;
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
                    pz9[] pz9VarArr = this.M;
                    if (i >= pz9VarArr.length) {
                        break;
                    }
                    ofa ofaVar = this.S;
                    if (((boolean[]) ofaVar.c)[i] && (((boolean[]) ofaVar.b)[i] || !this.Q)) {
                        pz9 pz9Var = pz9VarArr[i];
                        synchronized (pz9Var) {
                            if (pz9Var.x != -1) {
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
        lk7 a;
        char c;
        long j = this.x;
        if (!this.k0 && !this.P && this.O && this.T != null) {
            boolean z3 = false;
            for (pz9 pz9Var : this.M) {
                if (pz9Var.y() == null) {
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
                mr4 y = this.M[i2].y();
                y.getClass();
                int h = uk7.h(y.t);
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
            f9c[] f9cVarArr = new f9c[length];
            boolean[] zArr = new boolean[length];
            int i4 = 0;
            while (i4 < length) {
                mr4 y2 = this.M[i4].y();
                y2.getClass();
                String str = y2.t;
                boolean i5 = uk7.i(str);
                if (!i5 && !uk7.m(str)) {
                    z = z3;
                } else {
                    z = true;
                }
                zArr[i4] = z;
                boolean z4 = z3;
                this.Q |= z;
                boolean k = uk7.k(str);
                if (j != -9223372036854775807L && length == 1 && k) {
                    z2 = true;
                } else {
                    z2 = z4 ? 1 : 0;
                }
                this.R = z2;
                up5 up5Var = this.K;
                if (up5Var != null) {
                    int i6 = up5Var.a;
                    if (i5 || this.N[i4].b) {
                        lk7 lk7Var = y2.m;
                        if (lk7Var == null) {
                            jk7[] jk7VarArr = new jk7[1];
                            jk7VarArr[z4 ? 1 : 0] = up5Var;
                            a = new lk7(jk7VarArr);
                        } else {
                            jk7[] jk7VarArr2 = new jk7[1];
                            jk7VarArr2[z4 ? 1 : 0] = up5Var;
                            a = lk7Var.a(jk7VarArr2);
                        }
                        lr4 a2 = y2.a();
                        a2.l = a;
                        y2 = new mr4(a2);
                    }
                    if (i5 && y2.i == -1 && y2.j == -1 && i6 != -1) {
                        lr4 a3 = y2.a();
                        a3.i = i6;
                        y2 = new mr4(a3);
                    }
                }
                int x = this.c.x(y2);
                lr4 a4 = y2.a();
                a4.W = x;
                mr4 mr4Var = new mr4(a4);
                if (i4 != i3) {
                    lr4 a5 = mr4Var.a();
                    a5.m = Integer.toString(i3);
                    mr4Var = new mr4(a5);
                }
                String num = Integer.toString(i4);
                mr4[] mr4VarArr = new mr4[1];
                mr4VarArr[z4 ? 1 : 0] = mr4Var;
                f9cVarArr[i4] = new f9c(num, mr4VarArr);
                this.M[i4].K(this.X);
                i4++;
                z3 = z4 ? 1 : 0;
            }
            g9c g9cVar = new g9c(f9cVarArr);
            ?? obj = new Object();
            obj.a = g9cVar;
            obj.b = zArr;
            int i7 = g9cVar.a;
            obj.c = new boolean[i7];
            obj.d = new boolean[i7];
            this.S = obj;
            if (this.R && this.U == -9223372036854775807L) {
                this.U = j;
                this.T = new o29(this, this.T);
            }
            this.h.v(this.U, this.T, this.V);
            this.P = true;
            fy6 fy6Var = this.J;
            fy6Var.getClass();
            fy6Var.a(this);
        }
    }

    @Override
    public final void v(ze6 ze6Var, long j, long j2, boolean z) {
        q29 q29Var = (q29) ze6Var;
        h9b h9bVar = q29Var.c;
        te6 te6Var = new te6(q29Var.a, q29Var.w, j);
        te6Var.d = h9bVar.c;
        te6Var.e = h9bVar.d;
        te6Var.f = j2;
        te6Var.g = h9bVar.b;
        ue6 ue6Var = new ue6(te6Var);
        this.d.getClass();
        this.e.p(ue6Var, 1, -1, null, 0, null, q29Var.s, this.U);
        if (!z) {
            for (pz9 pz9Var : this.M) {
                pz9Var.G(false);
            }
            if (this.c0 > 0) {
                fy6 fy6Var = this.J;
                fy6Var.getClass();
                fy6Var.g(this);
            }
        }
    }

    public final void w(int i) {
        g();
        ofa ofaVar = this.S;
        boolean[] zArr = (boolean[]) ofaVar.d;
        if (!zArr[i]) {
            mr4 mr4Var = ((g9c) ofaVar.a).a(i).d[0];
            this.e.i(uk7.h(mr4Var.t), mr4Var, 0, null, this.f0);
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
                for (pz9 pz9Var : this.M) {
                    pz9Var.G(false);
                }
                fy6 fy6Var = this.J;
                fy6Var.getClass();
                fy6Var.g(this);
            }
        }
    }

    public final j9c y(s29 s29Var) {
        int length = this.M.length;
        for (int i = 0; i < length; i++) {
            if (s29Var.equals(this.N[i])) {
                return this.M[i];
            }
        }
        if (this.O) {
            qnd.f("ProgressiveMediaPeriod", "Extractor added new track (id=" + s29Var.a + ") after finishing tracks.");
            return new rq3();
        }
        pz9 pz9Var = new pz9(this.n, this.c, this.f);
        p29 p29Var = new p29(pz9Var);
        pz9Var.f = this;
        int i2 = length + 1;
        s29[] s29VarArr = (s29[]) Arrays.copyOf(this.N, i2);
        s29VarArr[length] = s29Var;
        String str = wjc.a;
        this.N = s29VarArr;
        pz9[] pz9VarArr = (pz9[]) Arrays.copyOf(this.M, i2);
        pz9VarArr[length] = pz9Var;
        this.M = pz9VarArr;
        p29[] p29VarArr = (p29[]) Arrays.copyOf(this.L, i2);
        p29VarArr[length] = p29Var;
        this.L = p29VarArr;
        return p29Var;
    }

    public final void z(s5a s5aVar) {
        s5a od0Var;
        boolean z;
        if (this.K == null) {
            od0Var = s5aVar;
        } else {
            od0Var = new od0(-9223372036854775807L);
        }
        this.T = od0Var;
        this.U = s5aVar.h();
        byte b = 1;
        if (!this.e0 && s5aVar.h() == -9223372036854775807L) {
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
            this.h.v(this.U, s5aVar, z);
        } else {
            u();
        }
    }
}
