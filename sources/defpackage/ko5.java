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
public final class ko5 implements kh6, oh6, iia, zb4, v2a {
    public static final Set t0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList H;
    public final List I;
    public final ho5 J;
    public final ho5 K;
    public final Handler L;
    public final ArrayList M;
    public final Map N;
    public mj2 O;
    public jo5[] P;
    public int[] Q;
    public final HashSet R;
    public final SparseIntArray S;
    public io5 T;
    public int U;
    public int V;
    public boolean W;
    public boolean X;
    public int Y;
    public et4 Z;
    public final String a;
    public et4 a0;
    public final byte b;
    public boolean b0;
    public final be3 c;
    public b0f c0;
    public final in5 d;
    public Set d0;
    public final cl2 e;
    public int[] e0;
    public final et4 f;
    public int f0;
    public boolean g0;
    public final fv3 h;
    public boolean[] h0;
    public boolean[] i0;
    public long j0;
    public long k0;
    public boolean l0;
    public boolean m0;
    public final cv3 n;
    public boolean n0;
    public long o0;
    public boolean p0;
    public long q0;
    public final d8i r;
    public xu3 r0;
    public final d57 s;
    public kn5 s0;
    public final wq w;
    public final boolean x;
    public final cz y;

    public ko5(String str, int i, be3 be3Var, in5 in5Var, Map map, cl2 cl2Var, long j, et4 et4Var, fv3 fv3Var, cv3 cv3Var, d8i d8iVar, wq wqVar, int i2, oj9 oj9Var) {
        d57 d57Var;
        this.a = str;
        this.b = i;
        this.c = be3Var;
        this.d = in5Var;
        this.N = map;
        this.e = cl2Var;
        this.f = et4Var;
        this.h = fv3Var;
        this.n = cv3Var;
        this.r = d8iVar;
        this.w = wqVar;
        this.x = i2;
        if (oj9Var != null) {
            d57Var = new d57(oj9Var, (byte) 5);
        } else {
            d57Var = new d57("Loader:HlsSampleStreamWrapper");
        }
        this.s = d57Var;
        cz czVar = new cz();
        czVar.c = null;
        czVar.b = false;
        czVar.d = null;
        this.y = czVar;
        this.Q = new int[0];
        Set set = t0;
        this.R = new HashSet(set.size());
        this.S = new SparseIntArray(set.size());
        this.P = new jo5[0];
        this.i0 = new boolean[0];
        this.h0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.H = arrayList;
        this.I = DesugarCollections.unmodifiableList(arrayList);
        this.M = new ArrayList();
        this.J = new Runnable(this) {
            public final ko5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                ko5 ko5Var = this.b;
                switch (b) {
                    case 0:
                        ko5Var.B();
                        return;
                    default:
                        for (jo5 jo5Var : ko5Var.P) {
                            jo5Var.K(ko5Var.o0);
                        }
                        ko5Var.W = true;
                        ko5Var.B();
                        return;
                }
            }
        };
        this.K = new Runnable(this) {
            public final ko5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                ko5 ko5Var = this.b;
                switch (b) {
                    case 0:
                        ko5Var.B();
                        return;
                    default:
                        for (jo5 jo5Var : ko5Var.P) {
                            jo5Var.K(ko5Var.o0);
                        }
                        ko5Var.W = true;
                        ko5Var.B();
                        return;
                }
            }
        };
        this.L = lbf.r(null);
        this.j0 = j;
        this.k0 = j;
        this.o0 = Long.MIN_VALUE;
    }

    public static fs3 o(int i, int i2) {
        tgg.g("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new fs3();
    }

    public static et4 w(et4 et4Var, et4 et4Var2, boolean z) {
        String b;
        int i;
        int i2;
        if (et4Var == null) {
            return et4Var2;
        }
        String str = et4Var.l;
        String str2 = et4Var2.t;
        int h = xn7.h(str2);
        if (lbf.x(h, str) == 1) {
            b = lbf.y(h, str);
            str2 = xn7.d(b);
        } else {
            b = xn7.b(str, str2);
        }
        et4Var2.o = et4Var.o;
        et4Var2.p = et4Var.p;
        et4Var2.q = et4Var.q;
        et4Var2.r = et4Var.r;
        dt4 a = et4Var2.a();
        a.a = et4Var.a;
        a.b = et4Var.b;
        a.c = fv5.q(et4Var.c);
        a.d = et4Var.d;
        a.e = et4Var.e;
        a.f = et4Var.f;
        if (z) {
            i = et4Var.i;
        } else {
            i = -1;
        }
        a.i = i;
        if (z) {
            i2 = et4Var.j;
        } else {
            i2 = -1;
        }
        a.j = i2;
        a.k = b;
        a.q = et4Var.q;
        a.o = et4Var.p;
        a.n = et4Var.o;
        a.p = et4Var.r;
        if (h == 2) {
            a.z = et4Var.A;
            a.A = et4Var.B;
            a.a(et4Var.F);
        }
        if (str2 != null) {
            a.s = xn7.n(str2);
        }
        int i3 = et4Var.N;
        if (i3 != -1 && h == 1) {
            a.M = i3;
        }
        on7 on7Var = et4Var.m;
        if (on7Var != null) {
            on7 on7Var2 = et4Var2.m;
            if (on7Var2 != null) {
                on7Var = on7Var2.b(on7Var);
            }
            a.l = on7Var;
        }
        return new et4(a);
    }

    public static int z(int i) {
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

    public final boolean A() {
        if (this.k0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    public final void B() {
        boolean z;
        int i;
        et4 w;
        if (!this.b0 && this.e0 == null && this.W) {
            int i2 = 0;
            for (jo5 jo5Var : this.P) {
                if (jo5Var.y() == null) {
                    return;
                }
            }
            b0f b0fVar = this.c0;
            if (b0fVar != null) {
                int i3 = b0fVar.a;
                int[] iArr = new int[i3];
                this.e0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        jo5[] jo5VarArr = this.P;
                        if (i5 < jo5VarArr.length) {
                            et4 y = jo5VarArr[i5].y();
                            y.getClass();
                            et4 et4Var = this.c0.a(i4).d[0];
                            String str = y.t;
                            String str2 = et4Var.t;
                            int h = xn7.h(str);
                            if (h != 3) {
                                if (h == xn7.h(str2)) {
                                    break;
                                }
                                i5++;
                            } else {
                                if (!Objects.equals(str, str2)) {
                                    continue;
                                } else if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == et4Var.T) {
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
                    ((go5) obj).b();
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
                et4 y2 = this.P[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (xn7.m(str3)) {
                    i9 = 2;
                } else if (!xn7.i(str3)) {
                    if (xn7.l(str3)) {
                        i9 = 3;
                    } else {
                        i9 = -2;
                    }
                }
                if (z(i9) > z(i8)) {
                    i7 = i6;
                    i8 = i9;
                } else if (i9 == i8 && i7 != -1) {
                    i7 = -1;
                }
                i6++;
            }
            a0f a0fVar = this.d.i;
            int i10 = a0fVar.a;
            this.f0 = -1;
            this.e0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.e0[i11] = i11;
            }
            a0f[] a0fVarArr = new a0f[length];
            int i12 = 0;
            while (i12 < length) {
                et4 y3 = this.P[i12].y();
                y3.getClass();
                et4 et4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    et4[] et4VarArr = new et4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        et4 et4Var3 = a0fVar.d[i13];
                        if (i8 == 1 && et4Var2 != null) {
                            et4Var3 = et4Var3.e(et4Var2);
                        }
                        if (i10 == 1) {
                            w = y3.e(et4Var3);
                        } else {
                            w = w(et4Var3, y3, true);
                        }
                        et4VarArr[i13] = w;
                    }
                    a0fVarArr[i12] = new a0f(str4, et4VarArr);
                    this.f0 = i12;
                    i = 0;
                } else {
                    et4Var2 = (i8 == 2 && xn7.i(y3.t)) ? null : null;
                    StringBuilder l = h50.l(str4, ":muxed:");
                    l.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = l.toString();
                    i = 0;
                    dt4 a = w(et4Var2, y3, false).a();
                    a.m = str4;
                    a0fVarArr[i12] = new a0f(sb, new et4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.c0 = p(a0fVarArr);
            if (this.d0 == null) {
                z = 1;
            } else {
                z = i14;
            }
            wyh.q(z);
            this.d0 = Collections.EMPTY_SET;
            this.X = true;
            this.c.F();
        }
    }

    public final void C() {
        this.s.e();
        in5 in5Var = this.d;
        jj0 jj0Var = in5Var.o;
        if (jj0Var == null) {
            Uri uri = in5Var.p;
            if (uri != null && uri.equals(in5Var.q)) {
                in5Var.g.j(in5Var.p);
                return;
            }
            return;
        }
        throw jj0Var;
    }

    public final void D(a0f[] a0fVarArr, int... iArr) {
        this.c0 = p(a0fVarArr);
        this.d0 = new HashSet();
        for (int i : iArr) {
            this.d0.add(this.c0.a(i));
        }
        this.f0 = 0;
        this.L.post(new s45(this.c, (byte) 24));
        this.X = true;
    }

    @Override
    public final void E(nh6 nh6Var, long j, long j2) {
        mj2 mj2Var = (mj2) nh6Var;
        this.O = null;
        if (mj2Var instanceof en5) {
            en5 en5Var = (en5) mj2Var;
            byte[] bArr = en5Var.s;
            in5 in5Var = this.d;
            in5Var.n = bArr;
            be3 be3Var = in5Var.k;
            Uri uri = en5Var.b.a;
            byte[] bArr2 = en5Var.x;
            bArr2.getClass();
            uri.getClass();
            byte[] bArr3 = (byte[]) ((uw4) be3Var.b).put(uri, bArr2);
        }
        hh6 hh6Var = new hh6(mj2Var.a, mj2Var.b, j);
        vbb vbbVar = mj2Var.r;
        hh6Var.d = vbbVar.c;
        hh6Var.e = vbbVar.d;
        hh6Var.f = j2;
        hh6Var.g = vbbVar.b;
        ih6 ih6Var = new ih6(hh6Var);
        this.r.getClass();
        this.w.r(ih6Var, mj2Var.c, this.b, mj2Var.d, mj2Var.e, mj2Var.f, mj2Var.h, mj2Var.n);
        if (!this.X) {
            vh6 vh6Var = new vh6();
            vh6Var.a = this.j0;
            t(new wh6(vh6Var));
            return;
        }
        this.c.p(this);
    }

    public final void F() {
        for (jo5 jo5Var : this.P) {
            jo5Var.G(this.l0);
        }
        this.l0 = false;
    }

    public final boolean G(long j, boolean z) {
        kn5 kn5Var;
        boolean z2;
        boolean J;
        this.j0 = j;
        if (A()) {
            this.k0 = j;
            return true;
        }
        boolean z3 = this.d.r;
        ArrayList arrayList = this.H;
        if (z3) {
            for (int i = 0; i < arrayList.size(); i++) {
                kn5Var = (kn5) arrayList.get(i);
                if (kn5Var.h == j) {
                    break;
                }
            }
        }
        kn5Var = null;
        if (this.W && !z && !arrayList.isEmpty()) {
            int length = this.P.length;
            for (int i2 = 0; i2 < length; i2++) {
                jo5 jo5Var = this.P[i2];
                if (kn5Var != null) {
                    J = jo5Var.I(kn5Var.g(i2));
                } else {
                    long j2 = j();
                    if (j2 != Long.MIN_VALUE && j >= j2) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    J = jo5Var.J(j, z2);
                }
                if (J || (!this.i0[i2] && this.g0)) {
                }
            }
            return false;
        }
        this.k0 = j;
        this.n0 = false;
        arrayList.clear();
        d57 d57Var = this.s;
        if (d57Var.T()) {
            if (this.W) {
                for (jo5 jo5Var2 : this.P) {
                    jo5Var2.l();
                }
            }
            d57Var.v();
            return true;
        }
        d57Var.d = null;
        F();
        return true;
    }

    public final void H(long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ko5.H(long):void");
    }

    @Override
    public final void R(nh6 nh6Var, long j, long j2, int i) {
        mj2 mj2Var = (mj2) nh6Var;
        hh6 hh6Var = new hh6(mj2Var.a, mj2Var.b, j);
        if (i != 0) {
            vbb vbbVar = mj2Var.r;
            hh6Var.d = vbbVar.c;
            hh6Var.e = vbbVar.d;
            hh6Var.f = j2;
            hh6Var.g = vbbVar.b;
        }
        this.w.v(new ih6(hh6Var), mj2Var.c, this.b, mj2Var.d, mj2Var.e, mj2Var.f, mj2Var.h, mj2Var.n, i);
    }

    @Override
    public final e0f Z0(int i, int i2) {
        kn5 kn5Var;
        Integer valueOf = Integer.valueOf(i2);
        Set set = t0;
        boolean contains = set.contains(valueOf);
        boolean z = false;
        HashSet hashSet = this.R;
        SparseIntArray sparseIntArray = this.S;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            wyh.f(set.contains(Integer.valueOf(i2)));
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
            r5 = new jo5(this.e, this.h, this.n, this.N);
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
                r5.F = kn5Var.w;
            }
            r5.f = this;
            int i5 = length + 1;
            int[] copyOf = Arrays.copyOf(this.Q, i5);
            this.Q = copyOf;
            copyOf[length] = i;
            jo5[] jo5VarArr = this.P;
            String str = lbf.a;
            ?? copyOf2 = Arrays.copyOf(jo5VarArr, jo5VarArr.length + 1);
            copyOf2[jo5VarArr.length] = r5;
            this.P = (jo5[]) copyOf2;
            boolean[] copyOf3 = Arrays.copyOf(this.i0, i5);
            this.i0 = copyOf3;
            copyOf3[length] = z;
            this.g0 |= z;
            hashSet.add(Integer.valueOf(i2));
            sparseIntArray.append(i2, length);
            if (z(i2) > z(this.U)) {
                this.V = length;
                this.U = i2;
            }
            this.h0 = Arrays.copyOf(this.h0, i5);
        }
        if (i2 == 5) {
            io5 io5Var = this.T;
            if (io5Var == null) {
                io5 io5Var2 = new io5(r5, this.x ? 1 : 0);
                this.T = io5Var2;
                return io5Var2;
            }
            return io5Var;
        }
        return r5;
    }

    @Override
    public final void a() {
        this.L.post(this.J);
    }

    @Override
    public final void c() {
        jo5[] jo5VarArr;
        for (jo5 jo5Var : this.P) {
            jo5Var.G(true);
            zu3 zu3Var = jo5Var.h;
            if (zu3Var != null) {
                zu3Var.c(jo5Var.e);
                jo5Var.h = null;
                jo5Var.g = null;
            }
        }
    }

    public final void d() {
        wyh.q(this.X);
        this.c0.getClass();
        this.d0.getClass();
    }

    public final boolean e(int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ko5.e(int):boolean");
    }

    @Override
    public final boolean f() {
        return this.s.T();
    }

    @Override
    public final void i(nh6 nh6Var, long j, long j2, boolean z) {
        mj2 mj2Var = (mj2) nh6Var;
        this.O = null;
        hh6 hh6Var = new hh6(mj2Var.a, mj2Var.b, j);
        vbb vbbVar = mj2Var.r;
        hh6Var.d = vbbVar.c;
        hh6Var.e = vbbVar.d;
        hh6Var.f = j2;
        hh6Var.g = vbbVar.b;
        ih6 ih6Var = new ih6(hh6Var);
        this.r.getClass();
        this.w.o(ih6Var, mj2Var.c, this.b, mj2Var.d, mj2Var.e, mj2Var.f, mj2Var.h, mj2Var.n);
        if (!z) {
            if (A() || this.Y == 0) {
                F();
            }
            if (this.Y > 0) {
                this.c.p(this);
            }
        }
    }

    @Override
    public final long j() {
        if (A()) {
            return this.k0;
        }
        if (this.n0) {
            return Long.MIN_VALUE;
        }
        return y().n;
    }

    @Override
    public final defpackage.lh6 o0(defpackage.nh6 r23, long r24, long r26, java.io.IOException r28, int r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ko5.o0(nh6, long, long, java.io.IOException, int):lh6");
    }

    public final b0f p(a0f[] a0fVarArr) {
        for (int i = 0; i < a0fVarArr.length; i++) {
            a0f a0fVar = a0fVarArr[i];
            et4[] et4VarArr = new et4[a0fVar.a];
            for (int i2 = 0; i2 < a0fVar.a; i2++) {
                et4 et4Var = a0fVar.d[i2];
                int v = this.h.v(et4Var);
                dt4 a = et4Var.a();
                a.W = v;
                et4VarArr[i2] = new et4(a);
            }
            a0fVarArr[i] = new a0f(a0fVar.b, et4VarArr);
        }
        return new b0f(a0fVarArr);
    }

    @Override
    public final boolean t(defpackage.wh6 r69) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ko5.t(wh6):boolean");
    }

    @Override
    public final long u() {
        if (this.n0) {
            return Long.MIN_VALUE;
        }
        if (A()) {
            return this.k0;
        }
        long j = this.j0;
        kn5 y = y();
        if (!y.b0) {
            ArrayList arrayList = this.H;
            if (arrayList.size() > 1) {
                y = (kn5) h50.g(2, arrayList);
            } else {
                y = null;
            }
        }
        if (y != null) {
            j = Math.max(j, y.n);
        }
        if (this.W) {
            for (jo5 jo5Var : this.P) {
                j = Math.max(j, jo5Var.s());
            }
        }
        return j;
    }

    @Override
    public final void v(long j) {
        int size;
        d57 d57Var = this.s;
        if (!d57Var.Q() && !A()) {
            boolean T = d57Var.T();
            boolean z = false;
            in5 in5Var = this.d;
            ArrayList arrayList = this.H;
            List list = this.I;
            if (T) {
                mj2 mj2Var = this.O;
                mj2Var.getClass();
                if (!(mj2Var instanceof kn5) || e(arrayList.size() - 1)) {
                    long j2 = this.o0;
                    if (j2 == Long.MIN_VALUE || mj2Var.h < j2) {
                        if (in5Var.o == null) {
                            z = in5Var.s.g(j, mj2Var, list);
                        }
                        if (!z) {
                            return;
                        }
                    }
                    d57Var.v();
                    return;
                }
                return;
            }
            int size2 = list.size();
            while (size2 > 0 && in5Var.c((kn5) list.get(size2 - 1)) == 2) {
                size2--;
            }
            if (size2 < list.size()) {
                x(size2);
            }
            int size3 = arrayList.size();
            if (in5Var.o == null && in5Var.s.length() >= 2) {
                size = in5Var.s.k(j, list);
            } else {
                size = list.size();
            }
            int min = Math.min(size3, size);
            if (this.o0 != Long.MIN_VALUE) {
                while (min > 0 && ((kn5) arrayList.get(min - 1)).h >= this.o0) {
                    min--;
                    z = true;
                }
            }
            if (min < arrayList.size()) {
                x(min);
            }
            if (z) {
                this.k0 = -9223372036854775807L;
                this.n0 = true;
            }
        }
    }

    public final void x(int i) {
        ArrayList arrayList;
        wyh.q(!this.s.T());
        while (true) {
            arrayList = this.H;
            if (i < arrayList.size()) {
                if (e(i)) {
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
        long j = y().n;
        kn5 kn5Var = (kn5) arrayList.get(i);
        lbf.d0(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.P.length; i2++) {
            this.P[i2].o(kn5Var.g(i2));
        }
        if (arrayList.isEmpty()) {
            this.k0 = Math.max(this.j0, kn5Var.h);
        } else {
            ((kn5) gth.c(arrayList)).d0 = true;
        }
        this.n0 = false;
        this.w.B(kn5Var.h, this.U, j);
    }

    public final kn5 y() {
        return (kn5) h50.g(1, this.H);
    }

    @Override
    public final void z0() {
        this.p0 = true;
        this.L.post(this.K);
    }

    @Override
    public final void h1(b9a b9aVar) {
    }
}
