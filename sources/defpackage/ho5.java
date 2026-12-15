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
public final class ho5 implements gh6, kh6, lha, eb4, x1a {
    public static final Set q0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList E;
    public final List F;
    public final eo5 G;
    public final eo5 H;
    public final Handler I;
    public final ArrayList J;
    public final Map K;
    public bk2 L;
    public go5[] M;
    public int[] N;
    public final HashSet O;
    public final SparseIntArray P;
    public fo5 Q;
    public int R;
    public int S;
    public boolean T;
    public boolean U;
    public int V;
    public is4 W;
    public is4 X;
    public boolean Y;
    public ecc Z;
    public final String a;
    public Set a0;
    public final byte b;
    public int[] b0;
    public final xl4 c;
    public int c0;
    public final fn5 d;
    public boolean d0;
    public final y37 e;
    public boolean[] e0;
    public final is4 f;
    public boolean[] f0;
    public long g0;
    public final pu3 h;
    public long h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final mu3 n;
    public long n0;
    public hu3 o0;
    public hn5 p0;
    public final cif r;
    public final y37 s;
    public final kq w;
    public final boolean x;
    public final oy y;

    public ho5(String str, int i, xl4 xl4Var, fn5 fn5Var, Map map, y37 y37Var, long j, is4 is4Var, pu3 pu3Var, mu3 mu3Var, cif cifVar, kq kqVar, int i2, ti9 ti9Var) {
        y37 y37Var2;
        this.a = str;
        this.b = i;
        this.c = xl4Var;
        this.d = fn5Var;
        this.K = map;
        this.e = y37Var;
        this.f = is4Var;
        this.h = pu3Var;
        this.n = mu3Var;
        this.r = cifVar;
        this.w = kqVar;
        this.x = i2;
        if (ti9Var != null) {
            y37Var2 = new y37(ti9Var, (byte) 5);
        } else {
            y37Var2 = new y37("Loader:HlsSampleStreamWrapper");
        }
        this.s = y37Var2;
        oy oyVar = new oy();
        oyVar.c = null;
        oyVar.b = false;
        oyVar.d = null;
        this.y = oyVar;
        this.N = new int[0];
        Set set = q0;
        this.O = new HashSet(set.size());
        this.P = new SparseIntArray(set.size());
        this.M = new go5[0];
        this.f0 = new boolean[0];
        this.e0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.E = arrayList;
        this.F = DesugarCollections.unmodifiableList(arrayList);
        this.J = new ArrayList();
        this.G = new Runnable(this) {
            public final ho5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                ho5 ho5Var = this.b;
                switch (b) {
                    case 0:
                        ho5Var.E();
                        return;
                    default:
                        for (go5 go5Var : ho5Var.M) {
                            go5Var.K(ho5Var.l0);
                        }
                        ho5Var.T = true;
                        ho5Var.E();
                        return;
                }
            }
        };
        this.H = new Runnable(this) {
            public final ho5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                ho5 ho5Var = this.b;
                switch (b) {
                    case 0:
                        ho5Var.E();
                        return;
                    default:
                        for (go5 go5Var : ho5Var.M) {
                            go5Var.K(ho5Var.l0);
                        }
                        ho5Var.T = true;
                        ho5Var.E();
                        return;
                }
            }
        };
        this.I = smc.q(null);
        this.g0 = j;
        this.h0 = j;
        this.l0 = Long.MIN_VALUE;
    }

    public static int B(int i) {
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

    public static pr3 o(int i, int i2) {
        nqd.f("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new pr3();
    }

    public static is4 x(is4 is4Var, is4 is4Var2, boolean z) {
        String b;
        int i;
        int i2;
        if (is4Var == null) {
            return is4Var2;
        }
        String str = is4Var.l;
        String str2 = is4Var2.t;
        int h = wm7.h(str2);
        if (smc.v(h, str) == 1) {
            b = smc.w(h, str);
            str2 = wm7.d(b);
        } else {
            b = wm7.b(str, str2);
        }
        is4Var2.o = is4Var.o;
        is4Var2.p = is4Var.p;
        is4Var2.q = is4Var.q;
        is4Var2.r = is4Var.r;
        hs4 a = is4Var2.a();
        a.a = is4Var.a;
        a.b = is4Var.b;
        a.c = bv5.q(is4Var.c);
        a.d = is4Var.d;
        a.e = is4Var.e;
        a.f = is4Var.f;
        if (z) {
            i = is4Var.i;
        } else {
            i = -1;
        }
        a.i = i;
        if (z) {
            i2 = is4Var.j;
        } else {
            i2 = -1;
        }
        a.j = i2;
        a.k = b;
        a.q = is4Var.q;
        a.o = is4Var.p;
        a.n = is4Var.o;
        a.p = is4Var.r;
        if (h == 2) {
            a.z = is4Var.A;
            a.A = is4Var.B;
            a.a(is4Var.F);
        }
        if (str2 != null) {
            a.s = wm7.n(str2);
        }
        int i3 = is4Var.N;
        if (i3 != -1 && h == 1) {
            a.M = i3;
        }
        nm7 nm7Var = is4Var.m;
        if (nm7Var != null) {
            nm7 nm7Var2 = is4Var2.m;
            if (nm7Var2 != null) {
                nm7Var = nm7Var2.b(nm7Var);
            }
            a.l = nm7Var;
        }
        return new is4(a);
    }

    public final hn5 A() {
        return (hn5) o40.h(1, this.E);
    }

    @Override
    public final void C() {
        this.m0 = true;
        this.I.post(this.H);
    }

    public final boolean D() {
        if (this.h0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    public final void E() {
        boolean z;
        int i;
        is4 x;
        if (!this.Y && this.b0 == null && this.T) {
            int i2 = 0;
            for (go5 go5Var : this.M) {
                if (go5Var.y() == null) {
                    return;
                }
            }
            ecc eccVar = this.Z;
            if (eccVar != null) {
                int i3 = eccVar.a;
                int[] iArr = new int[i3];
                this.b0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        go5[] go5VarArr = this.M;
                        if (i5 < go5VarArr.length) {
                            is4 y = go5VarArr[i5].y();
                            y.getClass();
                            is4 is4Var = this.Z.a(i4).d[0];
                            String str = y.t;
                            String str2 = is4Var.t;
                            int h = wm7.h(str);
                            if (h != 3) {
                                if (h == wm7.h(str2)) {
                                    break;
                                }
                                i5++;
                            } else {
                                if (!Objects.equals(str, str2)) {
                                    continue;
                                } else if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == is4Var.T) {
                                    break;
                                }
                                i5++;
                            }
                        }
                    }
                    this.b0[i4] = i5;
                }
                ArrayList arrayList = this.J;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((do5) obj).c();
                }
                return;
            }
            int length = this.M.length;
            int i6 = 0;
            int i7 = -1;
            int i8 = -2;
            while (true) {
                int i9 = 1;
                if (i6 >= length) {
                    break;
                }
                is4 y2 = this.M[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (wm7.m(str3)) {
                    i9 = 2;
                } else if (!wm7.i(str3)) {
                    if (wm7.l(str3)) {
                        i9 = 3;
                    } else {
                        i9 = -2;
                    }
                }
                if (B(i9) > B(i8)) {
                    i7 = i6;
                    i8 = i9;
                } else if (i9 == i8 && i7 != -1) {
                    i7 = -1;
                }
                i6++;
            }
            dcc dccVar = this.d.i;
            int i10 = dccVar.a;
            this.c0 = -1;
            this.b0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.b0[i11] = i11;
            }
            dcc[] dccVarArr = new dcc[length];
            int i12 = 0;
            while (i12 < length) {
                is4 y3 = this.M[i12].y();
                y3.getClass();
                is4 is4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    is4[] is4VarArr = new is4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        is4 is4Var3 = dccVar.d[i13];
                        if (i8 == 1 && is4Var2 != null) {
                            is4Var3 = is4Var3.d(is4Var2);
                        }
                        if (i10 == 1) {
                            x = y3.d(is4Var3);
                        } else {
                            x = x(is4Var3, y3, true);
                        }
                        is4VarArr[i13] = x;
                    }
                    dccVarArr[i12] = new dcc(str4, is4VarArr);
                    this.c0 = i12;
                    i = 0;
                } else {
                    is4Var2 = (i8 == 2 && wm7.i(y3.t)) ? null : null;
                    StringBuilder m = o40.m(str4, ":muxed:");
                    m.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = m.toString();
                    i = 0;
                    hs4 a = x(is4Var2, y3, false).a();
                    a.m = str4;
                    dccVarArr[i12] = new dcc(sb, new is4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.Z = t(dccVarArr);
            if (this.a0 == null) {
                z = 1;
            } else {
                z = i14;
            }
            o7f.p(z);
            this.a0 = Collections.EMPTY_SET;
            this.U = true;
            this.c.w();
        }
    }

    public final void F() {
        this.s.b();
        fn5 fn5Var = this.d;
        ti0 ti0Var = fn5Var.o;
        if (ti0Var == null) {
            Uri uri = fn5Var.p;
            if (uri != null && uri.equals(fn5Var.q)) {
                fn5Var.g.j(fn5Var.p);
                return;
            }
            return;
        }
        throw ti0Var;
    }

    public final void G(dcc[] dccVarArr, int... iArr) {
        this.Z = t(dccVarArr);
        this.a0 = new HashSet();
        for (int i : iArr) {
            this.a0.add(this.Z.a(i));
        }
        this.c0 = 0;
        this.I.post(new ra5(this.c, (byte) 16));
        this.U = true;
    }

    public final void H() {
        for (go5 go5Var : this.M) {
            go5Var.G(this.i0);
        }
        this.i0 = false;
    }

    public final boolean I(long j, boolean z) {
        hn5 hn5Var;
        boolean z2;
        boolean J;
        this.g0 = j;
        if (D()) {
            this.h0 = j;
            return true;
        }
        boolean z3 = this.d.r;
        ArrayList arrayList = this.E;
        if (z3) {
            for (int i = 0; i < arrayList.size(); i++) {
                hn5Var = (hn5) arrayList.get(i);
                if (hn5Var.h == j) {
                    break;
                }
            }
        }
        hn5Var = null;
        if (this.T && !z && !arrayList.isEmpty()) {
            int length = this.M.length;
            for (int i2 = 0; i2 < length; i2++) {
                go5 go5Var = this.M[i2];
                if (hn5Var != null) {
                    J = go5Var.I(hn5Var.g(i2));
                } else {
                    long g = g();
                    if (g != Long.MIN_VALUE && j >= g) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    J = go5Var.J(j, z2);
                }
                if (J || (!this.f0[i2] && this.d0)) {
                }
            }
            return false;
        }
        this.h0 = j;
        this.k0 = false;
        arrayList.clear();
        y37 y37Var = this.s;
        if (y37Var.Y()) {
            if (this.T) {
                for (go5 go5Var2 : this.M) {
                    go5Var2.l();
                }
            }
            y37Var.s();
            return true;
        }
        y37Var.d = null;
        H();
        return true;
    }

    @Override
    public final void a() {
        this.I.post(this.G);
    }

    public final void b() {
        o7f.p(this.U);
        this.Z.getClass();
        this.a0.getClass();
    }

    @Override
    public final void c() {
        go5[] go5VarArr;
        for (go5 go5Var : this.M) {
            go5Var.G(true);
            ju3 ju3Var = go5Var.h;
            if (ju3Var != null) {
                ju3Var.c(go5Var.e);
                go5Var.h = null;
                go5Var.g = null;
            }
        }
    }

    @Override
    public final boolean d() {
        return this.s.Y();
    }

    @Override
    public final long g() {
        if (D()) {
            return this.h0;
        }
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        return A().n;
    }

    @Override
    public final void i(jh6 jh6Var, long j, long j2, boolean z) {
        bk2 bk2Var = (bk2) jh6Var;
        this.L = null;
        dh6 dh6Var = new dh6(bk2Var.a, bk2Var.b, j);
        acb acbVar = bk2Var.r;
        dh6Var.d = acbVar.c;
        dh6Var.e = acbVar.d;
        dh6Var.f = j2;
        dh6Var.g = acbVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        this.r.getClass();
        this.w.o(eh6Var, bk2Var.c, this.b, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n);
        if (!z) {
            if (D() || this.V == 0) {
                H();
            }
            if (this.V > 0) {
                this.c.c(this);
            }
        }
    }

    public final boolean j(int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ho5.j(int):boolean");
    }

    @Override
    public final void l(jh6 jh6Var, long j, long j2) {
        bk2 bk2Var = (bk2) jh6Var;
        this.L = null;
        if (bk2Var instanceof bn5) {
            bn5 bn5Var = (bn5) bk2Var;
            byte[] bArr = bn5Var.s;
            fn5 fn5Var = this.d;
            fn5Var.n = bArr;
            w64 w64Var = fn5Var.k;
            Uri uri = bn5Var.b.a;
            byte[] bArr2 = bn5Var.x;
            bArr2.getClass();
            uri.getClass();
            byte[] bArr3 = (byte[]) ((sv4) w64Var.a).put(uri, bArr2);
        }
        dh6 dh6Var = new dh6(bk2Var.a, bk2Var.b, j);
        acb acbVar = bk2Var.r;
        dh6Var.d = acbVar.c;
        dh6Var.e = acbVar.d;
        dh6Var.f = j2;
        dh6Var.g = acbVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        this.r.getClass();
        this.w.q(eh6Var, bk2Var.c, this.b, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n);
        if (!this.U) {
            rh6 rh6Var = new rh6();
            rh6Var.a = this.g0;
            u(new sh6(rh6Var));
            return;
        }
        this.c.c(this);
    }

    @Override
    public final hcc m0(int i, int i2) {
        hn5 hn5Var;
        Integer valueOf = Integer.valueOf(i2);
        Set set = q0;
        boolean contains = set.contains(valueOf);
        boolean z = false;
        HashSet hashSet = this.O;
        SparseIntArray sparseIntArray = this.P;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            o7f.f(set.contains(Integer.valueOf(i2)));
            int i3 = sparseIntArray.get(i2, -1);
            if (i3 != -1) {
                if (hashSet.add(Integer.valueOf(i2))) {
                    this.N[i3] = i;
                }
                r5 = this.N[i3] == i ? this.M[i3] : o(i, i2);
            }
        } else {
            int i4 = 0;
            while (true) {
                ?? r1 = this.M;
                if (i4 >= r1.length) {
                    break;
                } else if (this.N[i4] == i) {
                    r5 = r1[i4];
                    break;
                } else {
                    i4++;
                }
            }
        }
        if (r5 == 0) {
            if (this.m0) {
                return o(i, i2);
            }
            int length = this.M.length;
            if (i2 == 1 || i2 == 2) {
                z = true;
            }
            r5 = new go5(this.e, this.h, this.n, this.K);
            r5.t = this.g0;
            if (z) {
                r5.L = this.o0;
                r5.C = true;
            }
            long j = this.n0;
            if (r5.I != j) {
                r5.I = j;
                r5.C = true;
            }
            if (this.p0 != null) {
                r5.F = hn5Var.w;
            }
            r5.f = this;
            int i5 = length + 1;
            int[] copyOf = Arrays.copyOf(this.N, i5);
            this.N = copyOf;
            copyOf[length] = i;
            go5[] go5VarArr = this.M;
            String str = smc.a;
            ?? copyOf2 = Arrays.copyOf(go5VarArr, go5VarArr.length + 1);
            copyOf2[go5VarArr.length] = r5;
            this.M = (go5[]) copyOf2;
            boolean[] copyOf3 = Arrays.copyOf(this.f0, i5);
            this.f0 = copyOf3;
            copyOf3[length] = z;
            this.d0 |= z;
            hashSet.add(Integer.valueOf(i2));
            sparseIntArray.append(i2, length);
            if (B(i2) > B(this.R)) {
                this.S = length;
                this.R = i2;
            }
            this.e0 = Arrays.copyOf(this.e0, i5);
        }
        if (i2 == 5) {
            fo5 fo5Var = this.Q;
            if (fo5Var == null) {
                fo5 fo5Var2 = new fo5(r5, this.x ? 1 : 0);
                this.Q = fo5Var2;
                return fo5Var2;
            }
            return fo5Var;
        }
        return r5;
    }

    @Override
    public final void r(jh6 jh6Var, long j, long j2, int i) {
        bk2 bk2Var = (bk2) jh6Var;
        dh6 dh6Var = new dh6(bk2Var.a, bk2Var.b, j);
        if (i != 0) {
            acb acbVar = bk2Var.r;
            dh6Var.d = acbVar.c;
            dh6Var.e = acbVar.d;
            dh6Var.f = j2;
            dh6Var.g = acbVar.b;
        }
        this.w.u(new eh6(dh6Var), bk2Var.c, this.b, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n, i);
    }

    public final ecc t(dcc[] dccVarArr) {
        for (int i = 0; i < dccVarArr.length; i++) {
            dcc dccVar = dccVarArr[i];
            is4[] is4VarArr = new is4[dccVar.a];
            for (int i2 = 0; i2 < dccVar.a; i2++) {
                is4 is4Var = dccVar.d[i2];
                int o = this.h.o(is4Var);
                hs4 a = is4Var.a();
                a.W = o;
                is4VarArr[i2] = new is4(a);
            }
            dccVarArr[i] = new dcc(dccVar.b, is4VarArr);
        }
        return new ecc(dccVarArr);
    }

    @Override
    public final boolean u(defpackage.sh6 r69) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ho5.u(sh6):boolean");
    }

    @Override
    public final long v() {
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        if (D()) {
            return this.h0;
        }
        long j = this.g0;
        hn5 A = A();
        if (!A.Y) {
            ArrayList arrayList = this.E;
            if (arrayList.size() > 1) {
                A = (hn5) o40.h(2, arrayList);
            } else {
                A = null;
            }
        }
        if (A != null) {
            j = Math.max(j, A.n);
        }
        if (this.T) {
            for (go5 go5Var : this.M) {
                j = Math.max(j, go5Var.s());
            }
        }
        return j;
    }

    @Override
    public final void w(long j) {
        int size;
        y37 y37Var = this.s;
        if (!y37Var.T() && !D()) {
            boolean Y = y37Var.Y();
            boolean z = false;
            fn5 fn5Var = this.d;
            ArrayList arrayList = this.E;
            List list = this.F;
            if (Y) {
                bk2 bk2Var = this.L;
                bk2Var.getClass();
                if (!(bk2Var instanceof hn5) || j(arrayList.size() - 1)) {
                    long j2 = this.l0;
                    if (j2 == Long.MIN_VALUE || bk2Var.h < j2) {
                        if (fn5Var.o == null) {
                            z = fn5Var.s.g(j, bk2Var, list);
                        }
                        if (!z) {
                            return;
                        }
                    }
                    y37Var.s();
                    return;
                }
                return;
            }
            int size2 = list.size();
            while (size2 > 0 && fn5Var.c((hn5) list.get(size2 - 1)) == 2) {
                size2--;
            }
            if (size2 < list.size()) {
                y(size2);
            }
            int size3 = arrayList.size();
            if (fn5Var.o == null && fn5Var.s.length() >= 2) {
                size = fn5Var.s.k(j, list);
            } else {
                size = list.size();
            }
            int min = Math.min(size3, size);
            if (this.l0 != Long.MIN_VALUE) {
                while (min > 0 && ((hn5) arrayList.get(min - 1)).h >= this.l0) {
                    min--;
                    z = true;
                }
            }
            if (min < arrayList.size()) {
                y(min);
            }
            if (z) {
                this.h0 = -9223372036854775807L;
                this.k0 = true;
            }
        }
    }

    public final void y(int i) {
        ArrayList arrayList;
        o7f.p(!this.s.Y());
        while (true) {
            arrayList = this.E;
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
        long j = A().n;
        hn5 hn5Var = (hn5) arrayList.get(i);
        smc.Y(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.M.length; i2++) {
            this.M[i2].o(hn5Var.g(i2));
        }
        if (arrayList.isEmpty()) {
            this.h0 = Math.max(this.g0, hn5Var.h);
        } else {
            ((hn5) p1f.b(arrayList)).a0 = true;
        }
        this.k0 = false;
        this.w.A(hn5Var.h, this.R, j);
    }

    @Override
    public final defpackage.hh6 z(defpackage.jh6 r23, long r24, long r26, java.io.IOException r28, int r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ho5.z(jh6, long, long, java.io.IOException, int):hh6");
    }

    @Override
    public final void w0(a8a a8aVar) {
    }
}
