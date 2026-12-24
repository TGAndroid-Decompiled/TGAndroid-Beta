package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.util.SparseIntArray;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
public final class gu5 implements tn6, xn6, zqa, vf4, zaa {
    public static final Set t0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList H;
    public final List I;
    public final du5 J;
    public final du5 K;
    public final Handler L;
    public final ArrayList M;
    public final Map N;
    public hm2 O;
    public fu5[] P;
    public int[] Q;
    public final HashSet R;
    public final SparseIntArray S;
    public eu5 T;
    public int U;
    public int V;
    public boolean W;
    public boolean X;
    public int Y;
    public ix4 Z;
    public final String a;
    public ix4 a0;
    public final byte b;
    public boolean b0;
    public final lo4 c;
    public smc c0;
    public final et5 d;
    public Set d0;
    public final b73 e;
    public int[] e0;
    public final ix4 f;
    public int f0;
    public boolean g0;
    public final ly3 h;
    public boolean[] h0;
    public boolean[] i0;
    public long j0;
    public long k0;
    public boolean l0;
    public boolean m0;
    public final iy3 n;
    public boolean n0;
    public long o0;
    public boolean p0;
    public long q0;
    public final sye r;
    public dy3 r0;
    public final bb7 s;
    public gt5 s0;
    public final lr w;
    public final boolean x;
    public final tz y;

    public gu5(String str, int i, lo4 lo4Var, et5 et5Var, Map map, b73 b73Var, long j, ix4 ix4Var, ly3 ly3Var, iy3 iy3Var, sye syeVar, lr lrVar, int i2, hr9 hr9Var) {
        bb7 bb7Var;
        this.a = str;
        this.b = i;
        this.c = lo4Var;
        this.d = et5Var;
        this.N = map;
        this.e = b73Var;
        this.f = ix4Var;
        this.h = ly3Var;
        this.n = iy3Var;
        this.r = syeVar;
        this.w = lrVar;
        this.x = i2;
        if (hr9Var != null) {
            bb7Var = new bb7(hr9Var, (byte) 5);
        } else {
            bb7Var = new bb7("Loader:HlsSampleStreamWrapper");
        }
        this.s = bb7Var;
        tz tzVar = new tz();
        tzVar.c = null;
        tzVar.b = false;
        tzVar.d = null;
        this.y = tzVar;
        this.Q = new int[0];
        Set set = t0;
        this.R = new HashSet(set.size());
        this.S = new SparseIntArray(set.size());
        this.P = new fu5[0];
        this.i0 = new boolean[0];
        this.h0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.H = arrayList;
        this.I = DesugarCollections.unmodifiableList(arrayList);
        this.M = new ArrayList();
        this.J = new Runnable(this) {
            public final gu5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                gu5 gu5Var = this.b;
                switch (b) {
                    case 0:
                        gu5Var.C();
                        return;
                    default:
                        for (fu5 fu5Var : gu5Var.P) {
                            fu5Var.K(gu5Var.o0);
                        }
                        gu5Var.W = true;
                        gu5Var.C();
                        return;
                }
            }
        };
        this.K = new Runnable(this) {
            public final gu5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                gu5 gu5Var = this.b;
                switch (b) {
                    case 0:
                        gu5Var.C();
                        return;
                    default:
                        for (fu5 fu5Var : gu5Var.P) {
                            fu5Var.K(gu5Var.o0);
                        }
                        gu5Var.W = true;
                        gu5Var.C();
                        return;
                }
            }
        };
        this.L = ayc.r(null);
        this.j0 = j;
        this.k0 = j;
        this.o0 = Long.MIN_VALUE;
    }

    public static int A(int i) {
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        if (i == 3) {
            return 1;
        }
        return 0;
    }

    public static lv3 o(int i, int i2) {
        j3e.g("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new lv3();
    }

    public static ix4 x(ix4 ix4Var, ix4 ix4Var2, boolean z) {
        String b;
        int i;
        int i2;
        if (ix4Var == null) {
            return ix4Var2;
        }
        String str = ix4Var.l;
        String str2 = ix4Var2.t;
        int h = zt7.h(str2);
        if (ayc.x(h, str) == 1) {
            b = ayc.y(h, str);
            str2 = zt7.d(b);
        } else {
            b = zt7.b(str, str2);
        }
        ix4Var2.o = ix4Var.o;
        ix4Var2.p = ix4Var.p;
        ix4Var2.q = ix4Var.q;
        ix4Var2.r = ix4Var.r;
        hx4 a = ix4Var2.a();
        a.a = ix4Var.a;
        a.b = ix4Var.b;
        a.c = b16.q(ix4Var.c);
        a.d = ix4Var.d;
        a.e = ix4Var.e;
        a.f = ix4Var.f;
        if (z) {
            i = ix4Var.i;
        } else {
            i = -1;
        }
        a.i = i;
        if (z) {
            i2 = ix4Var.j;
        } else {
            i2 = -1;
        }
        a.j = i2;
        a.k = b;
        a.q = ix4Var.q;
        a.o = ix4Var.p;
        a.n = ix4Var.o;
        a.p = ix4Var.r;
        if (h == 2) {
            a.z = ix4Var.A;
            a.A = ix4Var.B;
            a.a(ix4Var.F);
        }
        if (str2 != null) {
            a.s = zt7.n(str2);
        }
        int i3 = ix4Var.N;
        if (i3 != -1 && h == 1) {
            a.M = i3;
        }
        qt7 qt7Var = ix4Var.m;
        if (qt7Var != null) {
            qt7 qt7Var2 = ix4Var2.m;
            if (qt7Var2 != null) {
                qt7Var = qt7Var2.b(qt7Var);
            }
            a.l = qt7Var;
        }
        return new ix4(a);
    }

    public final boolean B() {
        if (this.k0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    public final void C() {
        boolean z;
        int i;
        ix4 x;
        if (!this.b0 && this.e0 == null && this.W) {
            int i2 = 0;
            for (fu5 fu5Var : this.P) {
                if (fu5Var.y() == null) {
                    return;
                }
            }
            smc smcVar = this.c0;
            if (smcVar != null) {
                int i3 = smcVar.a;
                int[] iArr = new int[i3];
                this.e0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        fu5[] fu5VarArr = this.P;
                        if (i5 < fu5VarArr.length) {
                            ix4 y = fu5VarArr[i5].y();
                            y.getClass();
                            ix4 ix4Var = this.c0.a(i4).d[0];
                            String str = y.t;
                            String str2 = ix4Var.t;
                            int h = zt7.h(str);
                            if (h != 3) {
                                if (h == zt7.h(str2)) {
                                    break;
                                }
                                i5++;
                            } else {
                                if (!Objects.equals(str, str2)) {
                                    continue;
                                } else if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == ix4Var.T) {
                                    break;
                                }
                                i5++;
                            }
                        }
                    }
                    this.e0[i4] = i5;
                }
                ArrayList arrayList = this.M;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((cu5) obj).b();
                }
                return;
            }
            int length = this.P.length;
            int i6 = 0;
            int i7 = -1;
            int i8 = -2;
            while (true) {
                int i9 = 1;
                if (i6 >= length) {
                    break;
                }
                ix4 y2 = this.P[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (zt7.m(str3)) {
                    i9 = 2;
                } else if (!zt7.i(str3)) {
                    if (zt7.l(str3)) {
                        i9 = 3;
                    } else {
                        i9 = -2;
                    }
                }
                if (A(i9) > A(i8)) {
                    i7 = i6;
                    i8 = i9;
                } else if (i9 == i8 && i7 != -1) {
                    i7 = -1;
                }
                i6++;
            }
            rmc rmcVar = this.d.i;
            int i10 = rmcVar.a;
            this.f0 = -1;
            this.e0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.e0[i11] = i11;
            }
            rmc[] rmcVarArr = new rmc[length];
            int i12 = 0;
            while (i12 < length) {
                ix4 y3 = this.P[i12].y();
                y3.getClass();
                ix4 ix4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    ix4[] ix4VarArr = new ix4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        ix4 ix4Var3 = rmcVar.d[i13];
                        if (i8 == 1 && ix4Var2 != null) {
                            ix4Var3 = ix4Var3.e(ix4Var2);
                        }
                        if (i10 == 1) {
                            x = y3.e(ix4Var3);
                        } else {
                            x = x(ix4Var3, y3, true);
                        }
                        ix4VarArr[i13] = x;
                    }
                    rmcVarArr[i12] = new rmc(str4, ix4VarArr);
                    this.f0 = i12;
                    i = 0;
                } else {
                    ix4Var2 = (i8 == 2 && zt7.i(y3.t)) ? null : null;
                    StringBuilder l = y50.l(str4, ":muxed:");
                    l.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = l.toString();
                    i = 0;
                    hx4 a = x(ix4Var2, y3, false).a();
                    a.m = str4;
                    rmcVarArr[i12] = new rmc(sb, new ix4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.c0 = r(rmcVarArr);
            if (this.d0 == null) {
                z = 1;
            } else {
                z = i14;
            }
            alf.q(z);
            this.d0 = Collections.EMPTY_SET;
            this.X = true;
            this.c.O0();
        }
    }

    public final void D() {
        this.s.g();
        et5 et5Var = this.d;
        fk0 fk0Var = et5Var.o;
        if (fk0Var == null) {
            Uri uri = et5Var.p;
            if (uri != null && uri.equals(et5Var.q)) {
                et5Var.g.i(et5Var.p);
                return;
            }
            return;
        }
        throw fk0Var;
    }

    public final void E(rmc[] rmcVarArr, int... iArr) {
        this.c0 = r(rmcVarArr);
        this.d0 = new HashSet();
        for (int i : iArr) {
            this.d0.add(this.c0.a(i));
        }
        this.f0 = 0;
        this.L.post(new rb5(this.c, (byte) 22));
        this.X = true;
    }

    @Override
    public final void F(wn6 wn6Var, long j, long j2, int i) {
        hm2 hm2Var = (hm2) wn6Var;
        qn6 qn6Var = new qn6(hm2Var.a, hm2Var.b, j);
        if (i != 0) {
            qlb qlbVar = hm2Var.r;
            qn6Var.d = qlbVar.c;
            qn6Var.e = qlbVar.d;
            qn6Var.f = j2;
            qn6Var.g = qlbVar.b;
        }
        this.w.v(new rn6(qn6Var), hm2Var.c, this.b, hm2Var.d, hm2Var.e, hm2Var.f, hm2Var.h, hm2Var.n, i);
    }

    public final void G() {
        for (fu5 fu5Var : this.P) {
            fu5Var.G(this.l0);
        }
        this.l0 = false;
    }

    public final boolean H(long j, boolean z) {
        gt5 gt5Var;
        boolean z2;
        boolean J;
        this.j0 = j;
        if (B()) {
            this.k0 = j;
            return true;
        }
        boolean z3 = this.d.r;
        ArrayList arrayList = this.H;
        if (z3) {
            for (int i = 0; i < arrayList.size(); i++) {
                gt5Var = (gt5) arrayList.get(i);
                if (gt5Var.h == j) {
                    break;
                }
            }
        }
        gt5Var = null;
        if (this.W && !z && !arrayList.isEmpty()) {
            int length = this.P.length;
            for (int i2 = 0; i2 < length; i2++) {
                fu5 fu5Var = this.P[i2];
                if (gt5Var != null) {
                    J = fu5Var.I(gt5Var.f(i2));
                } else {
                    long h = h();
                    if (h != Long.MIN_VALUE && j >= h) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    J = fu5Var.J(j, z2);
                }
                if (J || (!this.i0[i2] && this.g0)) {
                }
            }
            return false;
        }
        this.k0 = j;
        this.n0 = false;
        arrayList.clear();
        bb7 bb7Var = this.s;
        if (bb7Var.d0()) {
            if (this.W) {
                for (fu5 fu5Var2 : this.P) {
                    fu5Var2.l();
                }
            }
            bb7Var.p();
            return true;
        }
        bb7Var.d = null;
        G();
        return true;
    }

    public final void I(long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gu5.I(long):void");
    }

    @Override
    public final defpackage.un6 V(defpackage.wn6 r23, long r24, long r26, java.io.IOException r28, int r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gu5.V(wn6, long, long, java.io.IOException, int):un6");
    }

    @Override
    public final void a() {
        this.L.post(this.J);
    }

    @Override
    public final void a0() {
        this.p0 = true;
        this.L.post(this.K);
    }

    @Override
    public final void c() {
        fu5[] fu5VarArr;
        for (fu5 fu5Var : this.P) {
            fu5Var.G(true);
            fy3 fy3Var = fu5Var.h;
            if (fy3Var != null) {
                fy3Var.c(fu5Var.e);
                fu5Var.h = null;
                fu5Var.g = null;
            }
        }
    }

    @Override
    public final boolean f() {
        return this.s.d0();
    }

    public final void g() {
        alf.q(this.X);
        this.c0.getClass();
        this.d0.getClass();
    }

    @Override
    public final long h() {
        if (B()) {
            return this.k0;
        }
        if (this.n0) {
            return Long.MIN_VALUE;
        }
        return z().n;
    }

    public final boolean j(int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gu5.j(int):boolean");
    }

    @Override
    public final void l(wn6 wn6Var, long j, long j2, boolean z) {
        hm2 hm2Var = (hm2) wn6Var;
        this.O = null;
        qn6 qn6Var = new qn6(hm2Var.a, hm2Var.b, j);
        qlb qlbVar = hm2Var.r;
        qn6Var.d = qlbVar.c;
        qn6Var.e = qlbVar.d;
        qn6Var.f = j2;
        qn6Var.g = qlbVar.b;
        rn6 rn6Var = new rn6(qn6Var);
        this.r.getClass();
        this.w.p(rn6Var, hm2Var.c, this.b, hm2Var.d, hm2Var.e, hm2Var.f, hm2Var.h, hm2Var.n);
        if (!z) {
            if (B() || this.Y == 0) {
                G();
            }
            if (this.Y > 0) {
                this.c.R(this);
            }
        }
    }

    @Override
    public final vmc n1(int i, int i2) {
        gt5 gt5Var;
        Integer valueOf = Integer.valueOf(i2);
        Set set = t0;
        boolean contains = set.contains(valueOf);
        boolean z = false;
        HashSet hashSet = this.R;
        SparseIntArray sparseIntArray = this.S;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            alf.f(set.contains(Integer.valueOf(i2)));
            int i3 = sparseIntArray.get(i2, -1);
            if (i3 != -1) {
                if (hashSet.add(Integer.valueOf(i2))) {
                    this.Q[i3] = i;
                }
                r5 = this.Q[i3] == i ? this.P[i3] : o(i, i2);
            }
        } else {
            int i4 = 0;
            while (true) {
                ?? r1 = this.P;
                if (i4 >= r1.length) {
                    break;
                } else if (this.Q[i4] == i) {
                    r5 = r1[i4];
                    break;
                } else {
                    i4++;
                }
            }
        }
        if (r5 == 0) {
            if (this.p0) {
                return o(i, i2);
            }
            int length = this.P.length;
            if (i2 == 1 || i2 == 2) {
                z = true;
            }
            r5 = new fu5(this.e, this.h, this.n, this.N);
            r5.t = this.j0;
            if (z) {
                r5.L = this.r0;
                r5.C = true;
            }
            long j = this.q0;
            if (r5.I != j) {
                r5.I = j;
                r5.C = true;
            }
            if (this.s0 != null) {
                r5.F = gt5Var.w;
            }
            r5.f = this;
            int i5 = length + 1;
            int[] copyOf = Arrays.copyOf(this.Q, i5);
            this.Q = copyOf;
            copyOf[length] = i;
            fu5[] fu5VarArr = this.P;
            String str = ayc.a;
            ?? copyOf2 = Arrays.copyOf(fu5VarArr, fu5VarArr.length + 1);
            copyOf2[fu5VarArr.length] = r5;
            this.P = (fu5[]) copyOf2;
            boolean[] copyOf3 = Arrays.copyOf(this.i0, i5);
            this.i0 = copyOf3;
            copyOf3[length] = z;
            this.g0 |= z;
            hashSet.add(Integer.valueOf(i2));
            sparseIntArray.append(i2, length);
            if (A(i2) > A(this.U)) {
                this.V = length;
                this.U = i2;
            }
            this.h0 = Arrays.copyOf(this.h0, i5);
        }
        if (i2 == 5) {
            eu5 eu5Var = this.T;
            if (eu5Var == null) {
                eu5 eu5Var2 = new eu5(r5, this.x ? 1 : 0);
                this.T = eu5Var2;
                return eu5Var2;
            }
            return eu5Var;
        }
        return r5;
    }

    public final smc r(rmc[] rmcVarArr) {
        for (int i = 0; i < rmcVarArr.length; i++) {
            rmc rmcVar = rmcVarArr[i];
            ix4[] ix4VarArr = new ix4[rmcVar.a];
            for (int i2 = 0; i2 < rmcVar.a; i2++) {
                ix4 ix4Var = rmcVar.d[i2];
                int E0 = this.h.E0(ix4Var);
                hx4 a = ix4Var.a();
                a.W = E0;
                ix4VarArr[i2] = new ix4(a);
            }
            rmcVarArr[i] = new rmc(rmcVar.b, ix4VarArr);
        }
        return new smc(rmcVarArr);
    }

    @Override
    public final boolean t(defpackage.fo6 r69) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gu5.t(fo6):boolean");
    }

    @Override
    public final void u(wn6 wn6Var, long j, long j2) {
        hm2 hm2Var = (hm2) wn6Var;
        this.O = null;
        if (hm2Var instanceof at5) {
            at5 at5Var = (at5) hm2Var;
            byte[] bArr = at5Var.s;
            et5 et5Var = this.d;
            et5Var.n = bArr;
            ei3 ei3Var = et5Var.k;
            Uri uri = at5Var.b.a;
            byte[] bArr2 = at5Var.x;
            bArr2.getClass();
            uri.getClass();
            byte[] bArr3 = (byte[]) ((z05) ei3Var.a).put(uri, bArr2);
        }
        qn6 qn6Var = new qn6(hm2Var.a, hm2Var.b, j);
        qlb qlbVar = hm2Var.r;
        qn6Var.d = qlbVar.c;
        qn6Var.e = qlbVar.d;
        qn6Var.f = j2;
        qn6Var.g = qlbVar.b;
        rn6 rn6Var = new rn6(qn6Var);
        this.r.getClass();
        this.w.r(rn6Var, hm2Var.c, this.b, hm2Var.d, hm2Var.e, hm2Var.f, hm2Var.h, hm2Var.n);
        if (!this.X) {
            eo6 eo6Var = new eo6();
            eo6Var.a = this.j0;
            t(new fo6(eo6Var));
            return;
        }
        this.c.R(this);
    }

    @Override
    public final long v() {
        if (this.n0) {
            return Long.MIN_VALUE;
        }
        if (B()) {
            return this.k0;
        }
        long j = this.j0;
        gt5 z = z();
        if (!z.b0) {
            ArrayList arrayList = this.H;
            if (arrayList.size() > 1) {
                z = (gt5) y50.g(2, arrayList);
            } else {
                z = null;
            }
        }
        if (z != null) {
            j = Math.max(j, z.n);
        }
        if (this.W) {
            for (fu5 fu5Var : this.P) {
                j = Math.max(j, fu5Var.s());
            }
        }
        return j;
    }

    @Override
    public final void w(long j) {
        int size;
        bb7 bb7Var = this.s;
        if (!bb7Var.Y() && !B()) {
            boolean d0 = bb7Var.d0();
            boolean z = false;
            et5 et5Var = this.d;
            ArrayList arrayList = this.H;
            List list = this.I;
            if (d0) {
                hm2 hm2Var = this.O;
                hm2Var.getClass();
                if (!(hm2Var instanceof gt5) || j(arrayList.size() - 1)) {
                    long j2 = this.o0;
                    if (j2 == Long.MIN_VALUE || hm2Var.h < j2) {
                        if (et5Var.o == null) {
                            z = et5Var.s.g(j, hm2Var, list);
                        }
                        if (!z) {
                            return;
                        }
                    }
                    bb7Var.p();
                    return;
                }
                return;
            }
            int size2 = list.size();
            while (size2 > 0 && et5Var.c((gt5) list.get(size2 - 1)) == 2) {
                size2--;
            }
            if (size2 < list.size()) {
                y(size2);
            }
            int size3 = arrayList.size();
            if (et5Var.o == null && et5Var.s.length() >= 2) {
                size = et5Var.s.k(j, list);
            } else {
                size = list.size();
            }
            int min = Math.min(size3, size);
            if (this.o0 != Long.MIN_VALUE) {
                while (min > 0 && ((gt5) arrayList.get(min - 1)).h >= this.o0) {
                    min--;
                    z = true;
                }
            }
            if (min < arrayList.size()) {
                y(min);
            }
            if (z) {
                this.k0 = -9223372036854775807L;
                this.n0 = true;
            }
        }
    }

    public final void y(int i) {
        ArrayList arrayList;
        alf.q(!this.s.d0());
        while (true) {
            arrayList = this.H;
            if (i < arrayList.size()) {
                if (j(i)) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i == -1) {
            return;
        }
        long j = z().n;
        gt5 gt5Var = (gt5) arrayList.get(i);
        ayc.d0(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.P.length; i2++) {
            this.P[i2].o(gt5Var.f(i2));
        }
        if (arrayList.isEmpty()) {
            this.k0 = Math.max(this.j0, gt5Var.h);
        } else {
            ((gt5) xef.c(arrayList)).d0 = true;
        }
        this.n0 = false;
        this.w.B(gt5Var.h, this.U, j);
    }

    public final gt5 z() {
        return (gt5) y50.g(1, this.H);
    }

    @Override
    public final void A1(iha ihaVar) {
    }
}
