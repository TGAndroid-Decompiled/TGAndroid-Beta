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
public final class io5 implements gh6, kh6, oga, yb4, c1a {
    public static final Set t0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList H;
    public final List I;
    public final fo5 J;
    public final fo5 K;
    public final Handler L;
    public final ArrayList M;
    public final Map N;
    public lj2 O;
    public ho5[] P;
    public int[] Q;
    public final HashSet R;
    public final SparseIntArray S;
    public go5 T;
    public int U;
    public int V;
    public boolean W;
    public boolean X;
    public int Y;
    public dt4 Z;
    public final String a;
    public dt4 a0;
    public final byte b;
    public boolean b0;
    public final ae3 c;
    public xwe c0;
    public final gn5 d;
    public Set d0;
    public final bl2 e;
    public int[] e0;
    public final dt4 f;
    public int f0;
    public boolean g0;
    public final ev3 h;
    public boolean[] h0;
    public boolean[] i0;
    public long j0;
    public long k0;
    public boolean l0;
    public boolean m0;
    public final bv3 n;
    public boolean n0;
    public long o0;
    public boolean p0;
    public long q0;
    public final k4i r;
    public wu3 r0;
    public final w37 s;
    public in5 s0;
    public final wq w;
    public final boolean x;
    public final cz y;

    public io5(String str, int i, ae3 ae3Var, gn5 gn5Var, Map map, bl2 bl2Var, long j, dt4 dt4Var, ev3 ev3Var, bv3 bv3Var, k4i k4iVar, wq wqVar, int i2, wh9 wh9Var) {
        w37 w37Var;
        this.a = str;
        this.b = i;
        this.c = ae3Var;
        this.d = gn5Var;
        this.N = map;
        this.e = bl2Var;
        this.f = dt4Var;
        this.h = ev3Var;
        this.n = bv3Var;
        this.r = k4iVar;
        this.w = wqVar;
        this.x = i2;
        if (wh9Var != null) {
            w37Var = new w37(wh9Var, (byte) 5);
        } else {
            w37Var = new w37("Loader:HlsSampleStreamWrapper");
        }
        this.s = w37Var;
        cz czVar = new cz();
        czVar.c = null;
        czVar.b = false;
        czVar.d = null;
        this.y = czVar;
        this.Q = new int[0];
        Set set = t0;
        this.R = new HashSet(set.size());
        this.S = new SparseIntArray(set.size());
        this.P = new ho5[0];
        this.i0 = new boolean[0];
        this.h0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.H = arrayList;
        this.I = DesugarCollections.unmodifiableList(arrayList);
        this.M = new ArrayList();
        this.J = new Runnable(this) {
            public final io5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                io5 io5Var = this.b;
                switch (b) {
                    case 0:
                        io5Var.B();
                        return;
                    default:
                        for (ho5 ho5Var : io5Var.P) {
                            ho5Var.K(io5Var.o0);
                        }
                        io5Var.W = true;
                        io5Var.B();
                        return;
                }
            }
        };
        this.K = new Runnable(this) {
            public final io5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                io5 io5Var = this.b;
                switch (b) {
                    case 0:
                        io5Var.B();
                        return;
                    default:
                        for (ho5 ho5Var : io5Var.P) {
                            ho5Var.K(io5Var.o0);
                        }
                        io5Var.W = true;
                        io5Var.B();
                        return;
                }
            }
        };
        this.L = t7f.r(null);
        this.j0 = j;
        this.k0 = j;
        this.o0 = Long.MIN_VALUE;
    }

    public static es3 o(int i, int i2) {
        cdg.g("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new es3();
    }

    public static dt4 w(dt4 dt4Var, dt4 dt4Var2, boolean z) {
        String b;
        int i;
        int i2;
        if (dt4Var == null) {
            return dt4Var2;
        }
        String str = dt4Var.l;
        String str2 = dt4Var2.t;
        int h = sm7.h(str2);
        if (t7f.x(h, str) == 1) {
            b = t7f.y(h, str);
            str2 = sm7.d(b);
        } else {
            b = sm7.b(str, str2);
        }
        dt4Var2.o = dt4Var.o;
        dt4Var2.p = dt4Var.p;
        dt4Var2.q = dt4Var.q;
        dt4Var2.r = dt4Var.r;
        ct4 a = dt4Var2.a();
        a.a = dt4Var.a;
        a.b = dt4Var.b;
        a.c = dv5.q(dt4Var.c);
        a.d = dt4Var.d;
        a.e = dt4Var.e;
        a.f = dt4Var.f;
        if (z) {
            i = dt4Var.i;
        } else {
            i = -1;
        }
        a.i = i;
        if (z) {
            i2 = dt4Var.j;
        } else {
            i2 = -1;
        }
        a.j = i2;
        a.k = b;
        a.q = dt4Var.q;
        a.o = dt4Var.p;
        a.n = dt4Var.o;
        a.p = dt4Var.r;
        if (h == 2) {
            a.z = dt4Var.A;
            a.A = dt4Var.B;
            a.a(dt4Var.F);
        }
        if (str2 != null) {
            a.s = sm7.n(str2);
        }
        int i3 = dt4Var.N;
        if (i3 != -1 && h == 1) {
            a.M = i3;
        }
        jm7 jm7Var = dt4Var.m;
        if (jm7Var != null) {
            jm7 jm7Var2 = dt4Var2.m;
            if (jm7Var2 != null) {
                jm7Var = jm7Var2.b(jm7Var);
            }
            a.l = jm7Var;
        }
        return new dt4(a);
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
        dt4 w;
        if (!this.b0 && this.e0 == null && this.W) {
            int i2 = 0;
            for (ho5 ho5Var : this.P) {
                if (ho5Var.y() == null) {
                    return;
                }
            }
            xwe xweVar = this.c0;
            if (xweVar != null) {
                int i3 = xweVar.a;
                int[] iArr = new int[i3];
                this.e0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        ho5[] ho5VarArr = this.P;
                        if (i5 < ho5VarArr.length) {
                            dt4 y = ho5VarArr[i5].y();
                            y.getClass();
                            dt4 dt4Var = this.c0.a(i4).d[0];
                            String str = y.t;
                            String str2 = dt4Var.t;
                            int h = sm7.h(str);
                            if (h != 3) {
                                if (h == sm7.h(str2)) {
                                    break;
                                }
                                i5++;
                            } else {
                                if (!Objects.equals(str, str2)) {
                                    continue;
                                } else if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == dt4Var.T) {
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
                    ((eo5) obj).b();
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
                dt4 y2 = this.P[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (sm7.m(str3)) {
                    i9 = 2;
                } else if (!sm7.i(str3)) {
                    if (sm7.l(str3)) {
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
            wwe wweVar = this.d.i;
            int i10 = wweVar.a;
            this.f0 = -1;
            this.e0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.e0[i11] = i11;
            }
            wwe[] wweVarArr = new wwe[length];
            int i12 = 0;
            while (i12 < length) {
                dt4 y3 = this.P[i12].y();
                y3.getClass();
                dt4 dt4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    dt4[] dt4VarArr = new dt4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        dt4 dt4Var3 = wweVar.d[i13];
                        if (i8 == 1 && dt4Var2 != null) {
                            dt4Var3 = dt4Var3.e(dt4Var2);
                        }
                        if (i10 == 1) {
                            w = y3.e(dt4Var3);
                        } else {
                            w = w(dt4Var3, y3, true);
                        }
                        dt4VarArr[i13] = w;
                    }
                    wweVarArr[i12] = new wwe(str4, dt4VarArr);
                    this.f0 = i12;
                    i = 0;
                } else {
                    dt4Var2 = (i8 == 2 && sm7.i(y3.t)) ? null : null;
                    StringBuilder l = h50.l(str4, ":muxed:");
                    l.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = l.toString();
                    i = 0;
                    ct4 a = w(dt4Var2, y3, false).a();
                    a.m = str4;
                    wweVarArr[i12] = new wwe(sb, new dt4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.c0 = p(wweVarArr);
            if (this.d0 == null) {
                z = 1;
            } else {
                z = i14;
            }
            evh.q(z);
            this.d0 = Collections.EMPTY_SET;
            this.X = true;
            this.c.F();
        }
    }

    public final void C() {
        this.s.e();
        gn5 gn5Var = this.d;
        jj0 jj0Var = gn5Var.o;
        if (jj0Var == null) {
            Uri uri = gn5Var.p;
            if (uri != null && uri.equals(gn5Var.q)) {
                gn5Var.g.j(gn5Var.p);
                return;
            }
            return;
        }
        throw jj0Var;
    }

    public final void D(wwe[] wweVarArr, int... iArr) {
        this.c0 = p(wweVarArr);
        this.d0 = new HashSet();
        for (int i : iArr) {
            this.d0.add(this.c0.a(i));
        }
        this.f0 = 0;
        this.L.post(new r45(this.c, (byte) 24));
        this.X = true;
    }

    @Override
    public final void E(jh6 jh6Var, long j, long j2) {
        lj2 lj2Var = (lj2) jh6Var;
        this.O = null;
        if (lj2Var instanceof cn5) {
            cn5 cn5Var = (cn5) lj2Var;
            byte[] bArr = cn5Var.s;
            gn5 gn5Var = this.d;
            gn5Var.n = bArr;
            ae3 ae3Var = gn5Var.k;
            Uri uri = cn5Var.b.a;
            byte[] bArr2 = cn5Var.x;
            bArr2.getClass();
            uri.getClass();
            byte[] bArr3 = (byte[]) ((tw4) ae3Var.b).put(uri, bArr2);
        }
        dh6 dh6Var = new dh6(lj2Var.a, lj2Var.b, j);
        cab cabVar = lj2Var.r;
        dh6Var.d = cabVar.c;
        dh6Var.e = cabVar.d;
        dh6Var.f = j2;
        dh6Var.g = cabVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        this.r.getClass();
        this.w.r(eh6Var, lj2Var.c, this.b, lj2Var.d, lj2Var.e, lj2Var.f, lj2Var.h, lj2Var.n);
        if (!this.X) {
            rh6 rh6Var = new rh6();
            rh6Var.a = this.j0;
            t(new sh6(rh6Var));
            return;
        }
        this.c.p(this);
    }

    public final void F() {
        for (ho5 ho5Var : this.P) {
            ho5Var.G(this.l0);
        }
        this.l0 = false;
    }

    public final boolean G(long j, boolean z) {
        in5 in5Var;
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
                in5Var = (in5) arrayList.get(i);
                if (in5Var.h == j) {
                    break;
                }
            }
        }
        in5Var = null;
        if (this.W && !z && !arrayList.isEmpty()) {
            int length = this.P.length;
            for (int i2 = 0; i2 < length; i2++) {
                ho5 ho5Var = this.P[i2];
                if (in5Var != null) {
                    J = ho5Var.I(in5Var.g(i2));
                } else {
                    long j2 = j();
                    if (j2 != Long.MIN_VALUE && j >= j2) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    J = ho5Var.J(j, z2);
                }
                if (J || (!this.i0[i2] && this.g0)) {
                }
            }
            return false;
        }
        this.k0 = j;
        this.n0 = false;
        arrayList.clear();
        w37 w37Var = this.s;
        if (w37Var.T()) {
            if (this.W) {
                for (ho5 ho5Var2 : this.P) {
                    ho5Var2.l();
                }
            }
            w37Var.v();
            return true;
        }
        w37Var.d = null;
        F();
        return true;
    }

    public final void H(long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.io5.H(long):void");
    }

    @Override
    public final void R(jh6 jh6Var, long j, long j2, int i) {
        lj2 lj2Var = (lj2) jh6Var;
        dh6 dh6Var = new dh6(lj2Var.a, lj2Var.b, j);
        if (i != 0) {
            cab cabVar = lj2Var.r;
            dh6Var.d = cabVar.c;
            dh6Var.e = cabVar.d;
            dh6Var.f = j2;
            dh6Var.g = cabVar.b;
        }
        this.w.v(new eh6(dh6Var), lj2Var.c, this.b, lj2Var.d, lj2Var.e, lj2Var.f, lj2Var.h, lj2Var.n, i);
    }

    @Override
    public final axe X0(int i, int i2) {
        in5 in5Var;
        Integer valueOf = Integer.valueOf(i2);
        Set set = t0;
        boolean contains = set.contains(valueOf);
        boolean z = false;
        HashSet hashSet = this.R;
        SparseIntArray sparseIntArray = this.S;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            evh.f(set.contains(Integer.valueOf(i2)));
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
            r5 = new ho5(this.e, this.h, this.n, this.N);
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
                r5.F = in5Var.w;
            }
            r5.f = this;
            int i5 = length + 1;
            int[] copyOf = Arrays.copyOf(this.Q, i5);
            this.Q = copyOf;
            copyOf[length] = i;
            ho5[] ho5VarArr = this.P;
            String str = t7f.a;
            ?? copyOf2 = Arrays.copyOf(ho5VarArr, ho5VarArr.length + 1);
            copyOf2[ho5VarArr.length] = r5;
            this.P = (ho5[]) copyOf2;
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
            go5 go5Var = this.T;
            if (go5Var == null) {
                go5 go5Var2 = new go5(r5, this.x ? 1 : 0);
                this.T = go5Var2;
                return go5Var2;
            }
            return go5Var;
        }
        return r5;
    }

    @Override
    public final void a() {
        this.L.post(this.J);
    }

    @Override
    public final void c() {
        ho5[] ho5VarArr;
        for (ho5 ho5Var : this.P) {
            ho5Var.G(true);
            yu3 yu3Var = ho5Var.h;
            if (yu3Var != null) {
                yu3Var.c(ho5Var.e);
                ho5Var.h = null;
                ho5Var.g = null;
            }
        }
    }

    public final void d() {
        evh.q(this.X);
        this.c0.getClass();
        this.d0.getClass();
    }

    public final boolean e(int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.io5.e(int):boolean");
    }

    @Override
    public final boolean f() {
        return this.s.T();
    }

    @Override
    public final void i(jh6 jh6Var, long j, long j2, boolean z) {
        lj2 lj2Var = (lj2) jh6Var;
        this.O = null;
        dh6 dh6Var = new dh6(lj2Var.a, lj2Var.b, j);
        cab cabVar = lj2Var.r;
        dh6Var.d = cabVar.c;
        dh6Var.e = cabVar.d;
        dh6Var.f = j2;
        dh6Var.g = cabVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        this.r.getClass();
        this.w.o(eh6Var, lj2Var.c, this.b, lj2Var.d, lj2Var.e, lj2Var.f, lj2Var.h, lj2Var.n);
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
    public final void n0() {
        this.p0 = true;
        this.L.post(this.K);
    }

    public final xwe p(wwe[] wweVarArr) {
        for (int i = 0; i < wweVarArr.length; i++) {
            wwe wweVar = wweVarArr[i];
            dt4[] dt4VarArr = new dt4[wweVar.a];
            for (int i2 = 0; i2 < wweVar.a; i2++) {
                dt4 dt4Var = wweVar.d[i2];
                int v = this.h.v(dt4Var);
                ct4 a = dt4Var.a();
                a.W = v;
                dt4VarArr[i2] = new dt4(a);
            }
            wweVarArr[i] = new wwe(wweVar.b, dt4VarArr);
        }
        return new xwe(wweVarArr);
    }

    @Override
    public final defpackage.hh6 p0(defpackage.jh6 r23, long r24, long r26, java.io.IOException r28, int r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.io5.p0(jh6, long, long, java.io.IOException, int):hh6");
    }

    @Override
    public final boolean t(defpackage.sh6 r69) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.io5.t(sh6):boolean");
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
        in5 y = y();
        if (!y.b0) {
            ArrayList arrayList = this.H;
            if (arrayList.size() > 1) {
                y = (in5) h50.g(2, arrayList);
            } else {
                y = null;
            }
        }
        if (y != null) {
            j = Math.max(j, y.n);
        }
        if (this.W) {
            for (ho5 ho5Var : this.P) {
                j = Math.max(j, ho5Var.s());
            }
        }
        return j;
    }

    @Override
    public final void v(long j) {
        int size;
        w37 w37Var = this.s;
        if (!w37Var.Q() && !A()) {
            boolean T = w37Var.T();
            boolean z = false;
            gn5 gn5Var = this.d;
            ArrayList arrayList = this.H;
            List list = this.I;
            if (T) {
                lj2 lj2Var = this.O;
                lj2Var.getClass();
                if (!(lj2Var instanceof in5) || e(arrayList.size() - 1)) {
                    long j2 = this.o0;
                    if (j2 == Long.MIN_VALUE || lj2Var.h < j2) {
                        if (gn5Var.o == null) {
                            z = gn5Var.s.g(j, lj2Var, list);
                        }
                        if (!z) {
                            return;
                        }
                    }
                    w37Var.v();
                    return;
                }
                return;
            }
            int size2 = list.size();
            while (size2 > 0 && gn5Var.c((in5) list.get(size2 - 1)) == 2) {
                size2--;
            }
            if (size2 < list.size()) {
                x(size2);
            }
            int size3 = arrayList.size();
            if (gn5Var.o == null && gn5Var.s.length() >= 2) {
                size = gn5Var.s.k(j, list);
            } else {
                size = list.size();
            }
            int min = Math.min(size3, size);
            if (this.o0 != Long.MIN_VALUE) {
                while (min > 0 && ((in5) arrayList.get(min - 1)).h >= this.o0) {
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
        evh.q(!this.s.T());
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
        in5 in5Var = (in5) arrayList.get(i);
        t7f.d0(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.P.length; i2++) {
            this.P[i2].o(in5Var.g(i2));
        }
        if (arrayList.isEmpty()) {
            this.k0 = Math.max(this.j0, in5Var.h);
        } else {
            ((in5) pph.c(arrayList)).d0 = true;
        }
        this.n0 = false;
        this.w.B(in5Var.h, this.U, j);
    }

    public final in5 y() {
        return (in5) h50.g(1, this.H);
    }

    @Override
    public final void Z0(f7a f7aVar) {
    }
}
