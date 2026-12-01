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
public final class u09 implements cx6, n94, rd6, vd6, qx9 {
    public static final Map l0;
    public static final kq4 m0;
    public final v07 E;
    public final rs2 F;
    public final o09 G;
    public final o09 H;
    public final Handler I;
    public bx6 J;
    public so5 K;
    public q09[] L;
    public rx9[] M;
    public t09[] N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public rda S;
    public t3a T;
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
    public final xs3 c;
    public int c0;
    public final qcf d;
    public final ArrayList d0;
    public final jp e;
    public boolean e0;
    public final us3 f;
    public long f0;
    public long g0;
    public final w09 h;
    public boolean h0;
    public int i0;
    public boolean j0;
    public boolean k0;
    public final v07 n;
    public final String r;
    public final long s;
    public final kq4 w;
    public final long x;
    public final v07 y;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        l0 = DesugarCollections.unmodifiableMap(hashMap);
        jq4 jq4Var = new jq4();
        jq4Var.a = "icy";
        jq4Var.s = pj7.n("application/x-icy");
        m0 = new kq4(jq4Var);
    }

    public u09(Uri uri, n83 n83Var, v07 v07Var, xs3 xs3Var, us3 us3Var, qcf qcfVar, jp jpVar, w09 w09Var, v07 v07Var2, String str, int i, kq4 kq4Var, long j, ke9 ke9Var) {
        v07 v07Var3;
        this.a = uri;
        this.b = n83Var;
        this.c = xs3Var;
        this.f = us3Var;
        this.d = qcfVar;
        this.e = jpVar;
        this.h = w09Var;
        this.n = v07Var2;
        this.r = str;
        this.s = i;
        this.w = kq4Var;
        if (ke9Var != null) {
            v07Var3 = new v07(ke9Var, (byte) 5);
        } else {
            v07Var3 = new v07("ProgressiveMediaPeriod");
        }
        this.y = v07Var3;
        this.E = v07Var;
        this.x = j;
        this.F = new rs2();
        this.G = new o09(this, (byte) 1);
        this.H = new o09(this, (byte) 2);
        this.I = jhc.q(null);
        this.N = new t09[0];
        this.M = new rx9[0];
        this.L = new q09[0];
        this.d0 = new ArrayList();
        this.g0 = -9223372036854775807L;
        this.W = (byte) 1;
    }

    public final void A() {
        r09 r09Var = new r09(this, this.a, this.b, this.E, this, this.F);
        if (this.P) {
            x1f.p(p());
            long j = this.X;
            if (j == Long.MIN_VALUE) {
                j = this.U;
            }
            if (j != -9223372036854775807L && this.g0 > j) {
                this.j0 = true;
                this.g0 = -9223372036854775807L;
                return;
            }
            t3a t3aVar = this.T;
            t3aVar.getClass();
            long j2 = t3aVar.e(this.g0).a.b;
            long j3 = this.g0;
            r09Var.h.a = j2;
            r09Var.s = j3;
            r09Var.r = true;
            r09Var.y = false;
            for (rx9 rx9Var : this.M) {
                rx9Var.t = this.g0;
            }
            this.g0 = -9223372036854775807L;
        }
        this.i0 = i();
        this.y.x0(r09Var, this, this.d.v3(this.W));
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
    public final void W0(ud6 ud6Var, long j, long j2, int i) {
        r09 r09Var = (r09) ud6Var;
        a7b a7bVar = r09Var.c;
        od6 od6Var = new od6(r09Var.a, r09Var.w, j);
        if (i != 0) {
            od6Var.d = a7bVar.c;
            od6Var.e = a7bVar.d;
            od6Var.f = j2;
            od6Var.g = a7bVar.b;
        }
        this.e.u(new pd6(od6Var), 1, -1, null, 0, null, r09Var.s, this.U, i);
    }

    @Override
    public final void a() {
        this.I.post(this.G);
    }

    @Override
    public final void b() {
        rx9[] rx9VarArr;
        for (rx9 rx9Var : this.M) {
            rx9Var.G(true);
            rs3 rs3Var = rx9Var.h;
            if (rs3Var != null) {
                rs3Var.c(rx9Var.e);
                rx9Var.h = null;
                rx9Var.g = null;
            }
        }
        v07 v07Var = this.E;
        l94 l94Var = (l94) v07Var.c;
        if (l94Var != null) {
            l94Var.release();
            v07Var.c = null;
        }
        v07Var.d = null;
    }

    @Override
    public final long c(l84[] l84VarArr, boolean[] zArr, tx9[] tx9VarArr, boolean[] zArr2, long j) {
        boolean z;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        boolean[] zArr3;
        x6c x6cVar;
        l84 l84Var;
        boolean z4;
        boolean z5;
        boolean z6;
        l84[] l84VarArr2 = l84VarArr;
        long j2 = j;
        g();
        rda rdaVar = this.S;
        x6c x6cVar2 = (x6c) rdaVar.a;
        boolean[] zArr4 = (boolean[]) rdaVar.c;
        int i = this.c0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            z = true;
            if (i3 < l84VarArr2.length) {
                l84 l84Var2 = l84VarArr2[i3];
                if (l84Var2 != null && Objects.equals(x6cVar2.a(x6cVar2.b(l84Var2.c())).d[0].t, "application/x-itut-t35")) {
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
            int length = l84VarArr2.length;
            arrayList = this.d0;
            if (i4 >= length) {
                break;
            }
            tx9 tx9Var = tx9VarArr[i4];
            if (tx9Var != null && (l84VarArr2[i4] == null || !zArr[i4] || (z2 && (tx9Var instanceof o67)))) {
                if (tx9Var instanceof o67) {
                    o67 o67Var = (o67) tx9Var;
                    arrayList.remove(o67Var);
                    int i5 = o67Var.a.a;
                    x1f.p(zArr4[i5]);
                    this.c0--;
                    zArr4[i5] = false;
                    int i6 = o67Var.b.a;
                    x1f.p(zArr4[i6]);
                    this.c0--;
                    zArr4[i6] = false;
                } else {
                    int i7 = ((s09) tx9Var).a;
                    x1f.p(zArr4[i7]);
                    this.c0--;
                    zArr4[i7] = false;
                }
                tx9VarArr[i4] = null;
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
        while (i8 < l84VarArr2.length) {
            if (tx9VarArr[i8] == null && (l84Var = l84VarArr2[i8]) != null) {
                if (l84Var.length() == z) {
                    z4 = z;
                } else {
                    z4 = i2;
                }
                x1f.p(z4);
                if (l84Var.j(i2) == 0) {
                    z5 = z;
                } else {
                    z5 = i2;
                }
                x1f.p(z5);
                int b = x6cVar2.b(l84Var.c());
                x1f.p(!zArr4[b]);
                boolean z8 = z;
                this.c0++;
                zArr4[b] = z8;
                z7 |= l84Var.n().z;
                int i9 = i2;
                s09 s09Var = new s09(this, b, l84Var.n().z);
                if (Build.VERSION.SDK_INT >= 37 && !z2 && pj7.m(l84Var.n().t)) {
                    int i10 = i9;
                    while (i10 < x6cVar2.a) {
                        if (ul2.e(x6cVar2.a(i10).d[i9])) {
                            x1f.p(!zArr4[i10]);
                            this.c0++;
                            zArr4[i10] = z8;
                            zArr3 = zArr4;
                            x6cVar = x6cVar2;
                            ?? o67Var2 = new o67(s09Var, new s09(this, i10, i9), l84Var.n());
                            arrayList.add(o67Var2);
                            s09Var = o67Var2;
                            break;
                        }
                        i10++;
                        i9 = 0;
                    }
                }
                zArr3 = zArr4;
                x6cVar = x6cVar2;
                tx9VarArr[i8] = s09Var;
                zArr2[i8] = z8;
                if (!z3) {
                    rx9 rx9Var = this.M[b];
                    if (rx9Var.v() != 0 && !rx9Var.J(j2, z8)) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z3 = z6;
                }
            } else {
                zArr3 = zArr4;
                x6cVar = x6cVar2;
            }
            i8++;
            l84VarArr2 = l84VarArr;
            zArr4 = zArr3;
            x6cVar2 = x6cVar;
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
            v07 v07Var = this.y;
            if (v07Var.Z()) {
                for (rx9 rx9Var2 : this.M) {
                    rx9Var2.l();
                }
                v07Var.w();
            } else {
                boolean z9 = false;
                this.j0 = false;
                rx9[] rx9VarArr = this.M;
                int length2 = rx9VarArr.length;
                int i11 = 0;
                while (i11 < length2) {
                    rx9VarArr[i11].G(z9);
                    i11++;
                    z9 = false;
                }
            }
        } else if (z3) {
            j2 = k(j2);
            for (int i12 = 0; i12 < tx9VarArr.length; i12++) {
                tx9 tx9Var2 = tx9VarArr[i12];
                if (tx9Var2 != null) {
                    zArr2[i12] = true;
                    if (tx9Var2 instanceof o67) {
                        o67 o67Var3 = (o67) tx9Var2;
                        o67Var3.e.clear();
                        o67Var3.h = null;
                        o67Var3.n = -9223372036854775807L;
                        o67Var3.r = false;
                        o67Var3.s = false;
                        o67Var3.d.clear();
                    }
                }
            }
        }
        this.Y = true;
        return j2;
    }

    @Override
    public final a7c c0(int i, int i2) {
        return y(new t09(i, false));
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
    public final void f0(t3a t3aVar) {
        this.I.post(new is8(this, t3aVar, (byte) 23));
    }

    @Override
    public final sd6 f2(ud6 ud6Var, long j, long j2, IOException iOException, int i) {
        long min;
        int i2;
        sd6 sd6Var;
        t3a t3aVar;
        r09 r09Var = (r09) ud6Var;
        a7b a7bVar = r09Var.c;
        od6 od6Var = new od6(r09Var.a, r09Var.w, j);
        od6Var.d = a7bVar.c;
        od6Var.e = a7bVar.d;
        od6Var.f = j2;
        od6Var.g = a7bVar.b;
        pd6 pd6Var = new pd6(od6Var);
        String str = jhc.a;
        this.d.getClass();
        for (Throwable th = iOException; th != null; th = th.getCause()) {
            if ((th instanceof p28) || (th instanceof FileNotFoundException) || (th instanceof ll5) || (th instanceof wd6) || ((th instanceof q83) && ((q83) th).a == 2008)) {
                min = -9223372036854775807L;
                break;
            }
        }
        min = Math.min((i - 1) * 1000, 5000);
        if (min == -9223372036854775807L) {
            sd6Var = v07.E;
        } else {
            int i3 = i();
            if (i3 > this.i0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            if (!this.e0 && ((t3aVar = this.T) == null || t3aVar.h() == -9223372036854775807L)) {
                if (this.P && !C()) {
                    this.h0 = true;
                    sd6Var = v07.y;
                } else {
                    this.Z = this.P;
                    this.f0 = 0L;
                    this.i0 = 0;
                    for (rx9 rx9Var : this.M) {
                        rx9Var.G(false);
                    }
                    r09Var.h.a = 0L;
                    r09Var.s = 0L;
                    r09Var.r = true;
                    r09Var.y = false;
                }
            } else {
                this.i0 = i3;
            }
            sd6Var = new sd6(i2, min);
        }
        this.e.r(pd6Var, 1, -1, null, 0, null, r09Var.s, this.U, iOException, !sd6Var.a());
        return sd6Var;
    }

    public final void g() {
        x1f.p(this.P);
        this.S.getClass();
        this.T.getClass();
    }

    @Override
    public final void g0(ud6 ud6Var, long j, long j2) {
        long j3;
        r09 r09Var = (r09) ud6Var;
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
        a7b a7bVar = r09Var.c;
        od6 od6Var = new od6(r09Var.a, r09Var.w, j);
        od6Var.d = a7bVar.c;
        od6Var.e = a7bVar.d;
        od6Var.f = j2;
        od6Var.g = a7bVar.b;
        pd6 pd6Var = new pd6(od6Var);
        this.d.getClass();
        this.e.q(pd6Var, 1, -1, null, 0, null, r09Var.s, this.U);
        this.j0 = true;
        bx6 bx6Var = this.J;
        bx6Var.getClass();
        bx6Var.z(this);
    }

    @Override
    public final long h(long j, u3a u3aVar) {
        g();
        if (!this.T.c()) {
            return 0L;
        }
        s3a e = this.T.e(j);
        return u3aVar.a(j, e.a.a, e.b.a);
    }

    public final int i() {
        int i = 0;
        for (rx9 rx9Var : this.M) {
            i += rx9Var.z();
        }
        return i;
    }

    @Override
    public final void j() {
        int v3 = this.d.v3(this.W);
        v07 v07Var = this.y;
        IOException iOException = (IOException) v07Var.d;
        if (iOException == null) {
            td6 td6Var = (td6) v07Var.c;
            if (td6Var != null) {
                if (v3 == Integer.MIN_VALUE) {
                    v3 = td6Var.a;
                }
                IOException iOException2 = td6Var.e;
                if (iOException2 != null && td6Var.f > v3) {
                    throw iOException2;
                }
            }
            if (this.j0 && !this.P) {
                throw p28.a("Loading finished before preparation is complete.", null);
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
            o67 o67Var = (o67) obj;
            o67Var.e.clear();
            o67Var.h = null;
            o67Var.n = -9223372036854775807L;
            o67Var.r = false;
            o67Var.s = false;
            o67Var.d.clear();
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
        v07 v07Var = this.y;
        if (b != 7 && (this.j0 || v07Var.Z())) {
            int length = this.M.length;
            for (int i3 = 0; i3 < length; i3++) {
                rx9 rx9Var = this.M[i3];
                if (!this.L[i3].d.get()) {
                    if (this.R) {
                        rx9Var.I(rx9Var.q);
                    } else {
                        long r = rx9Var.r();
                        if (r != Long.MIN_VALUE && j <= r && (i = rx9Var.q) == 0 && z) {
                            rx9Var.I(i);
                        } else if (rx9Var.J(j, this.j0)) {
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
        if (v07Var.Z()) {
            for (rx9 rx9Var2 : this.M) {
                rx9Var2.l();
            }
            v07Var.w();
            return j;
        }
        v07Var.d = null;
        for (rx9 rx9Var3 : this.M) {
            rx9Var3.G(false);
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
                rda rdaVar = this.S;
                rdaVar.getClass();
                if (!((boolean[]) rdaVar.c)[i]) {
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
    public final void o(bx6 bx6Var, long j) {
        this.J = bx6Var;
        kq4 kq4Var = this.w;
        if (kq4Var != null) {
            c0(0, 3).g(kq4Var);
            z(new ls5(-9223372036854775807L, new long[]{0}, new long[]{0}));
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
    public final x6c q() {
        g();
        return (x6c) this.S.a;
    }

    @Override
    public final boolean r(de6 de6Var) {
        if (!this.j0) {
            v07 v07Var = this.y;
            if (!v07Var.V() && !this.h0) {
                if ((!this.P && this.w == null) || this.c0 != 0) {
                    boolean e = this.F.e();
                    if (!v07Var.Z()) {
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
                rda rdaVar = this.S;
                if (((boolean[]) rdaVar.b)[i] && ((boolean[]) rdaVar.c)[i]) {
                    rx9 rx9Var = this.M[i];
                    synchronized (rx9Var) {
                        z = rx9Var.z;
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
                    rx9[] rx9VarArr = this.M;
                    if (i >= rx9VarArr.length) {
                        break;
                    }
                    rda rdaVar = this.S;
                    if (((boolean[]) rdaVar.c)[i] && (((boolean[]) rdaVar.b)[i] || !this.Q)) {
                        rx9 rx9Var = rx9VarArr[i];
                        synchronized (rx9Var) {
                            if (rx9Var.x != -1) {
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
            for (rx9 rx9Var : this.M) {
                if (rx9Var.y() == null) {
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
                kq4 y = this.M[i2].y();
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
            w6c[] w6cVarArr = new w6c[length];
            boolean[] zArr = new boolean[length];
            int i4 = 0;
            while (i4 < length) {
                kq4 y2 = this.M[i4].y();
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
                so5 so5Var = this.K;
                if (so5Var != null) {
                    int i6 = so5Var.a;
                    if (i5 || this.N[i4].b) {
                        gj7 gj7Var = y2.m;
                        if (gj7Var == null) {
                            ej7[] ej7VarArr = new ej7[1];
                            ej7VarArr[z4 ? 1 : 0] = so5Var;
                            a = new gj7(ej7VarArr);
                        } else {
                            ej7[] ej7VarArr2 = new ej7[1];
                            ej7VarArr2[z4 ? 1 : 0] = so5Var;
                            a = gj7Var.a(ej7VarArr2);
                        }
                        jq4 a2 = y2.a();
                        a2.l = a;
                        y2 = new kq4(a2);
                    }
                    if (i5 && y2.i == -1 && y2.j == -1 && i6 != -1) {
                        jq4 a3 = y2.a();
                        a3.i = i6;
                        y2 = new kq4(a3);
                    }
                }
                int x = this.c.x(y2);
                jq4 a4 = y2.a();
                a4.W = x;
                kq4 kq4Var = new kq4(a4);
                if (i4 != i3) {
                    jq4 a5 = kq4Var.a();
                    a5.m = Integer.toString(i3);
                    kq4Var = new kq4(a5);
                }
                String num = Integer.toString(i4);
                kq4[] kq4VarArr = new kq4[1];
                kq4VarArr[z4 ? 1 : 0] = kq4Var;
                w6cVarArr[i4] = new w6c(num, kq4VarArr);
                this.M[i4].K(this.X);
                i4++;
                z3 = z4 ? 1 : 0;
            }
            x6c x6cVar = new x6c(w6cVarArr);
            ?? obj = new Object();
            obj.a = x6cVar;
            obj.b = zArr;
            int i7 = x6cVar.a;
            obj.c = new boolean[i7];
            obj.d = new boolean[i7];
            this.S = obj;
            if (this.R && this.U == -9223372036854775807L) {
                this.U = j;
                this.T = new p09(this, this.T);
            }
            this.h.v(this.U, this.T, this.V);
            this.P = true;
            bx6 bx6Var = this.J;
            bx6Var.getClass();
            bx6Var.a(this);
        }
    }

    public final void v(int i) {
        g();
        rda rdaVar = this.S;
        boolean[] zArr = (boolean[]) rdaVar.d;
        if (!zArr[i]) {
            kq4 kq4Var = ((x6c) rdaVar.a).a(i).d[0];
            this.e.i(pj7.h(kq4Var.t), kq4Var, 0, null, this.f0);
            zArr[i] = true;
        }
    }

    @Override
    public final void w(ud6 ud6Var, long j, long j2, boolean z) {
        r09 r09Var = (r09) ud6Var;
        a7b a7bVar = r09Var.c;
        od6 od6Var = new od6(r09Var.a, r09Var.w, j);
        od6Var.d = a7bVar.c;
        od6Var.e = a7bVar.d;
        od6Var.f = j2;
        od6Var.g = a7bVar.b;
        pd6 pd6Var = new pd6(od6Var);
        this.d.getClass();
        this.e.o(pd6Var, 1, -1, null, 0, null, r09Var.s, this.U);
        if (!z) {
            for (rx9 rx9Var : this.M) {
                rx9Var.G(false);
            }
            if (this.c0 > 0) {
                bx6 bx6Var = this.J;
                bx6Var.getClass();
                bx6Var.z(this);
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
                for (rx9 rx9Var : this.M) {
                    rx9Var.G(false);
                }
                bx6 bx6Var = this.J;
                bx6Var.getClass();
                bx6Var.z(this);
            }
        }
    }

    public final a7c y(t09 t09Var) {
        int length = this.M.length;
        for (int i = 0; i < length; i++) {
            if (t09Var.equals(this.N[i])) {
                return this.M[i];
            }
        }
        if (this.O) {
            ald.f("ProgressiveMediaPeriod", "Extractor added new track (id=" + t09Var.a + ") after finishing tracks.");
            return new wp3();
        }
        rx9 rx9Var = new rx9(this.n, this.c, this.f);
        q09 q09Var = new q09(rx9Var);
        rx9Var.f = this;
        int i2 = length + 1;
        t09[] t09VarArr = (t09[]) Arrays.copyOf(this.N, i2);
        t09VarArr[length] = t09Var;
        String str = jhc.a;
        this.N = t09VarArr;
        rx9[] rx9VarArr = (rx9[]) Arrays.copyOf(this.M, i2);
        rx9VarArr[length] = rx9Var;
        this.M = rx9VarArr;
        q09[] q09VarArr = (q09[]) Arrays.copyOf(this.L, i2);
        q09VarArr[length] = q09Var;
        this.L = q09VarArr;
        return q09Var;
    }

    public final void z(t3a t3aVar) {
        t3a ad0Var;
        boolean z;
        if (this.K == null) {
            ad0Var = t3aVar;
        } else {
            ad0Var = new ad0(-9223372036854775807L);
        }
        this.T = ad0Var;
        this.U = t3aVar.h();
        byte b = 1;
        if (!this.e0 && t3aVar.h() == -9223372036854775807L) {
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
            this.h.v(this.U, t3aVar, z);
        } else {
            u();
        }
    }
}
