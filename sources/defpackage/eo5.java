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
public final class eo5 implements dh6, hh6, iha, db4, u1a {
    public static final Set q0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList E;
    public final List F;
    public final bo5 G;
    public final bo5 H;
    public final Handler I;
    public final ArrayList J;
    public final Map K;
    public bk2 L;
    public do5[] M;
    public int[] N;
    public final HashSet O;
    public final SparseIntArray P;
    public co5 Q;
    public int R;
    public int S;
    public boolean T;
    public boolean U;
    public int V;
    public hs4 W;
    public hs4 X;
    public boolean Y;
    public acc Z;
    public final String a;
    public Set a0;
    public final byte b;
    public int[] b0;
    public final wl4 c;
    public int c0;
    public final cn5 d;
    public boolean d0;
    public final v37 e;
    public boolean[] e0;
    public final hs4 f;
    public boolean[] f0;
    public long g0;
    public final ou3 h;
    public long h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final lu3 n;
    public long n0;
    public gu3 o0;
    public en5 p0;
    public final yhf r;
    public final v37 s;
    public final kq w;
    public final boolean x;
    public final oy y;

    public eo5(String str, int i, wl4 wl4Var, cn5 cn5Var, Map map, v37 v37Var, long j, hs4 hs4Var, ou3 ou3Var, lu3 lu3Var, yhf yhfVar, kq kqVar, int i2, qi9 qi9Var) {
        v37 v37Var2;
        this.a = str;
        this.b = i;
        this.c = wl4Var;
        this.d = cn5Var;
        this.K = map;
        this.e = v37Var;
        this.f = hs4Var;
        this.h = ou3Var;
        this.n = lu3Var;
        this.r = yhfVar;
        this.w = kqVar;
        this.x = i2;
        if (qi9Var != null) {
            v37Var2 = new v37(qi9Var, (byte) 5);
        } else {
            v37Var2 = new v37("Loader:HlsSampleStreamWrapper");
        }
        this.s = v37Var2;
        oy oyVar = new oy();
        oyVar.c = null;
        oyVar.b = false;
        oyVar.d = null;
        this.y = oyVar;
        this.N = new int[0];
        Set set = q0;
        this.O = new HashSet(set.size());
        this.P = new SparseIntArray(set.size());
        this.M = new do5[0];
        this.f0 = new boolean[0];
        this.e0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.E = arrayList;
        this.F = DesugarCollections.unmodifiableList(arrayList);
        this.J = new ArrayList();
        this.G = new Runnable(this) {
            public final eo5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                eo5 eo5Var = this.b;
                switch (b) {
                    case 0:
                        eo5Var.E();
                        return;
                    default:
                        for (do5 do5Var : eo5Var.M) {
                            do5Var.K(eo5Var.l0);
                        }
                        eo5Var.T = true;
                        eo5Var.E();
                        return;
                }
            }
        };
        this.H = new Runnable(this) {
            public final eo5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                eo5 eo5Var = this.b;
                switch (b) {
                    case 0:
                        eo5Var.E();
                        return;
                    default:
                        for (do5 do5Var : eo5Var.M) {
                            do5Var.K(eo5Var.l0);
                        }
                        eo5Var.T = true;
                        eo5Var.E();
                        return;
                }
            }
        };
        this.I = nmc.q(null);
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

    public static or3 o(int i, int i2) {
        jqd.f("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new or3();
    }

    public static hs4 x(hs4 hs4Var, hs4 hs4Var2, boolean z) {
        String b;
        int i;
        int i2;
        if (hs4Var == null) {
            return hs4Var2;
        }
        String str = hs4Var.l;
        String str2 = hs4Var2.t;
        int h = tm7.h(str2);
        if (nmc.v(h, str) == 1) {
            b = nmc.w(h, str);
            str2 = tm7.d(b);
        } else {
            b = tm7.b(str, str2);
        }
        hs4Var2.o = hs4Var.o;
        hs4Var2.p = hs4Var.p;
        hs4Var2.q = hs4Var.q;
        hs4Var2.r = hs4Var.r;
        gs4 a = hs4Var2.a();
        a.a = hs4Var.a;
        a.b = hs4Var.b;
        a.c = yu5.q(hs4Var.c);
        a.d = hs4Var.d;
        a.e = hs4Var.e;
        a.f = hs4Var.f;
        if (z) {
            i = hs4Var.i;
        } else {
            i = -1;
        }
        a.i = i;
        if (z) {
            i2 = hs4Var.j;
        } else {
            i2 = -1;
        }
        a.j = i2;
        a.k = b;
        a.q = hs4Var.q;
        a.o = hs4Var.p;
        a.n = hs4Var.o;
        a.p = hs4Var.r;
        if (h == 2) {
            a.z = hs4Var.A;
            a.A = hs4Var.B;
            a.a(hs4Var.F);
        }
        if (str2 != null) {
            a.s = tm7.n(str2);
        }
        int i3 = hs4Var.N;
        if (i3 != -1 && h == 1) {
            a.M = i3;
        }
        km7 km7Var = hs4Var.m;
        if (km7Var != null) {
            km7 km7Var2 = hs4Var2.m;
            if (km7Var2 != null) {
                km7Var = km7Var2.b(km7Var);
            }
            a.l = km7Var;
        }
        return new hs4(a);
    }

    public final en5 A() {
        return (en5) o40.h(1, this.E);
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
        hs4 x;
        if (!this.Y && this.b0 == null && this.T) {
            int i2 = 0;
            for (do5 do5Var : this.M) {
                if (do5Var.y() == null) {
                    return;
                }
            }
            acc accVar = this.Z;
            if (accVar != null) {
                int i3 = accVar.a;
                int[] iArr = new int[i3];
                this.b0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        do5[] do5VarArr = this.M;
                        if (i5 < do5VarArr.length) {
                            hs4 y = do5VarArr[i5].y();
                            y.getClass();
                            hs4 hs4Var = this.Z.a(i4).d[0];
                            String str = y.t;
                            String str2 = hs4Var.t;
                            int h = tm7.h(str);
                            if (h != 3) {
                                if (h == tm7.h(str2)) {
                                    break;
                                }
                                i5++;
                            } else {
                                if (!Objects.equals(str, str2)) {
                                    continue;
                                } else if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == hs4Var.T) {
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
                    ((ao5) obj).c();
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
                hs4 y2 = this.M[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (tm7.m(str3)) {
                    i9 = 2;
                } else if (!tm7.i(str3)) {
                    if (tm7.l(str3)) {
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
            zbc zbcVar = this.d.i;
            int i10 = zbcVar.a;
            this.c0 = -1;
            this.b0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.b0[i11] = i11;
            }
            zbc[] zbcVarArr = new zbc[length];
            int i12 = 0;
            while (i12 < length) {
                hs4 y3 = this.M[i12].y();
                y3.getClass();
                hs4 hs4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    hs4[] hs4VarArr = new hs4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        hs4 hs4Var3 = zbcVar.d[i13];
                        if (i8 == 1 && hs4Var2 != null) {
                            hs4Var3 = hs4Var3.d(hs4Var2);
                        }
                        if (i10 == 1) {
                            x = y3.d(hs4Var3);
                        } else {
                            x = x(hs4Var3, y3, true);
                        }
                        hs4VarArr[i13] = x;
                    }
                    zbcVarArr[i12] = new zbc(str4, hs4VarArr);
                    this.c0 = i12;
                    i = 0;
                } else {
                    hs4Var2 = (i8 == 2 && tm7.i(y3.t)) ? null : null;
                    StringBuilder m = o40.m(str4, ":muxed:");
                    m.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = m.toString();
                    i = 0;
                    gs4 a = x(hs4Var2, y3, false).a();
                    a.m = str4;
                    zbcVarArr[i12] = new zbc(sb, new hs4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.Z = t(zbcVarArr);
            if (this.a0 == null) {
                z = 1;
            } else {
                z = i14;
            }
            k7f.p(z);
            this.a0 = Collections.EMPTY_SET;
            this.U = true;
            this.c.w();
        }
    }

    public final void F() {
        this.s.b();
        cn5 cn5Var = this.d;
        ti0 ti0Var = cn5Var.o;
        if (ti0Var == null) {
            Uri uri = cn5Var.p;
            if (uri != null && uri.equals(cn5Var.q)) {
                cn5Var.g.j(cn5Var.p);
                return;
            }
            return;
        }
        throw ti0Var;
    }

    public final void G(zbc[] zbcVarArr, int... iArr) {
        this.Z = t(zbcVarArr);
        this.a0 = new HashSet();
        for (int i : iArr) {
            this.a0.add(this.Z.a(i));
        }
        this.c0 = 0;
        this.I.post(new wb5(this.c, (byte) 15));
        this.U = true;
    }

    public final void H() {
        for (do5 do5Var : this.M) {
            do5Var.G(this.i0);
        }
        this.i0 = false;
    }

    public final boolean I(long j, boolean z) {
        en5 en5Var;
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
                en5Var = (en5) arrayList.get(i);
                if (en5Var.h == j) {
                    break;
                }
            }
        }
        en5Var = null;
        if (this.T && !z && !arrayList.isEmpty()) {
            int length = this.M.length;
            for (int i2 = 0; i2 < length; i2++) {
                do5 do5Var = this.M[i2];
                if (en5Var != null) {
                    J = do5Var.I(en5Var.g(i2));
                } else {
                    long g = g();
                    if (g != Long.MIN_VALUE && j >= g) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    J = do5Var.J(j, z2);
                }
                if (J || (!this.f0[i2] && this.d0)) {
                }
            }
            return false;
        }
        this.h0 = j;
        this.k0 = false;
        arrayList.clear();
        v37 v37Var = this.s;
        if (v37Var.Y()) {
            if (this.T) {
                for (do5 do5Var2 : this.M) {
                    do5Var2.l();
                }
            }
            v37Var.s();
            return true;
        }
        v37Var.d = null;
        H();
        return true;
    }

    @Override
    public final void a() {
        this.I.post(this.G);
    }

    public final void b() {
        k7f.p(this.U);
        this.Z.getClass();
        this.a0.getClass();
    }

    @Override
    public final void c() {
        do5[] do5VarArr;
        for (do5 do5Var : this.M) {
            do5Var.G(true);
            iu3 iu3Var = do5Var.h;
            if (iu3Var != null) {
                iu3Var.c(do5Var.e);
                do5Var.h = null;
                do5Var.g = null;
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
    public final void i(gh6 gh6Var, long j, long j2, boolean z) {
        bk2 bk2Var = (bk2) gh6Var;
        this.L = null;
        ah6 ah6Var = new ah6(bk2Var.a, bk2Var.b, j);
        xbb xbbVar = bk2Var.r;
        ah6Var.d = xbbVar.c;
        ah6Var.e = xbbVar.d;
        ah6Var.f = j2;
        ah6Var.g = xbbVar.b;
        bh6 bh6Var = new bh6(ah6Var);
        this.r.getClass();
        this.w.o(bh6Var, bk2Var.c, this.b, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eo5.j(int):boolean");
    }

    @Override
    public final void l(gh6 gh6Var, long j, long j2) {
        bk2 bk2Var = (bk2) gh6Var;
        this.L = null;
        if (bk2Var instanceof ym5) {
            ym5 ym5Var = (ym5) bk2Var;
            byte[] bArr = ym5Var.s;
            cn5 cn5Var = this.d;
            cn5Var.n = bArr;
            v64 v64Var = cn5Var.k;
            Uri uri = ym5Var.b.a;
            byte[] bArr2 = ym5Var.x;
            bArr2.getClass();
            uri.getClass();
            byte[] bArr3 = (byte[]) ((pv4) v64Var.a).put(uri, bArr2);
        }
        ah6 ah6Var = new ah6(bk2Var.a, bk2Var.b, j);
        xbb xbbVar = bk2Var.r;
        ah6Var.d = xbbVar.c;
        ah6Var.e = xbbVar.d;
        ah6Var.f = j2;
        ah6Var.g = xbbVar.b;
        bh6 bh6Var = new bh6(ah6Var);
        this.r.getClass();
        this.w.q(bh6Var, bk2Var.c, this.b, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n);
        if (!this.U) {
            oh6 oh6Var = new oh6();
            oh6Var.a = this.g0;
            u(new ph6(oh6Var));
            return;
        }
        this.c.c(this);
    }

    @Override
    public final dcc m0(int i, int i2) {
        en5 en5Var;
        Integer valueOf = Integer.valueOf(i2);
        Set set = q0;
        boolean contains = set.contains(valueOf);
        boolean z = false;
        HashSet hashSet = this.O;
        SparseIntArray sparseIntArray = this.P;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            k7f.f(set.contains(Integer.valueOf(i2)));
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
            r5 = new do5(this.e, this.h, this.n, this.K);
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
                r5.F = en5Var.w;
            }
            r5.f = this;
            int i5 = length + 1;
            int[] copyOf = Arrays.copyOf(this.N, i5);
            this.N = copyOf;
            copyOf[length] = i;
            do5[] do5VarArr = this.M;
            String str = nmc.a;
            ?? copyOf2 = Arrays.copyOf(do5VarArr, do5VarArr.length + 1);
            copyOf2[do5VarArr.length] = r5;
            this.M = (do5[]) copyOf2;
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
            co5 co5Var = this.Q;
            if (co5Var == null) {
                co5 co5Var2 = new co5(r5, this.x ? 1 : 0);
                this.Q = co5Var2;
                return co5Var2;
            }
            return co5Var;
        }
        return r5;
    }

    @Override
    public final void r(gh6 gh6Var, long j, long j2, int i) {
        bk2 bk2Var = (bk2) gh6Var;
        ah6 ah6Var = new ah6(bk2Var.a, bk2Var.b, j);
        if (i != 0) {
            xbb xbbVar = bk2Var.r;
            ah6Var.d = xbbVar.c;
            ah6Var.e = xbbVar.d;
            ah6Var.f = j2;
            ah6Var.g = xbbVar.b;
        }
        this.w.u(new bh6(ah6Var), bk2Var.c, this.b, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n, i);
    }

    public final acc t(zbc[] zbcVarArr) {
        for (int i = 0; i < zbcVarArr.length; i++) {
            zbc zbcVar = zbcVarArr[i];
            hs4[] hs4VarArr = new hs4[zbcVar.a];
            for (int i2 = 0; i2 < zbcVar.a; i2++) {
                hs4 hs4Var = zbcVar.d[i2];
                int o = this.h.o(hs4Var);
                gs4 a = hs4Var.a();
                a.W = o;
                hs4VarArr[i2] = new hs4(a);
            }
            zbcVarArr[i] = new zbc(zbcVar.b, hs4VarArr);
        }
        return new acc(zbcVarArr);
    }

    @Override
    public final boolean u(defpackage.ph6 r69) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eo5.u(ph6):boolean");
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
        en5 A = A();
        if (!A.Y) {
            ArrayList arrayList = this.E;
            if (arrayList.size() > 1) {
                A = (en5) o40.h(2, arrayList);
            } else {
                A = null;
            }
        }
        if (A != null) {
            j = Math.max(j, A.n);
        }
        if (this.T) {
            for (do5 do5Var : this.M) {
                j = Math.max(j, do5Var.s());
            }
        }
        return j;
    }

    @Override
    public final void w(long j) {
        int size;
        v37 v37Var = this.s;
        if (!v37Var.T() && !D()) {
            boolean Y = v37Var.Y();
            boolean z = false;
            cn5 cn5Var = this.d;
            ArrayList arrayList = this.E;
            List list = this.F;
            if (Y) {
                bk2 bk2Var = this.L;
                bk2Var.getClass();
                if (!(bk2Var instanceof en5) || j(arrayList.size() - 1)) {
                    long j2 = this.l0;
                    if (j2 == Long.MIN_VALUE || bk2Var.h < j2) {
                        if (cn5Var.o == null) {
                            z = cn5Var.s.g(j, bk2Var, list);
                        }
                        if (!z) {
                            return;
                        }
                    }
                    v37Var.s();
                    return;
                }
                return;
            }
            int size2 = list.size();
            while (size2 > 0 && cn5Var.c((en5) list.get(size2 - 1)) == 2) {
                size2--;
            }
            if (size2 < list.size()) {
                y(size2);
            }
            int size3 = arrayList.size();
            if (cn5Var.o == null && cn5Var.s.length() >= 2) {
                size = cn5Var.s.k(j, list);
            } else {
                size = list.size();
            }
            int min = Math.min(size3, size);
            if (this.l0 != Long.MIN_VALUE) {
                while (min > 0 && ((en5) arrayList.get(min - 1)).h >= this.l0) {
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
        k7f.p(!this.s.Y());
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
        en5 en5Var = (en5) arrayList.get(i);
        nmc.Y(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.M.length; i2++) {
            this.M[i2].o(en5Var.g(i2));
        }
        if (arrayList.isEmpty()) {
            this.h0 = Math.max(this.g0, en5Var.h);
        } else {
            ((en5) l1f.b(arrayList)).a0 = true;
        }
        this.k0 = false;
        this.w.A(en5Var.h, this.R, j);
    }

    @Override
    public final defpackage.eh6 z(defpackage.gh6 r23, long r24, long r26, java.io.IOException r28, int r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eo5.z(gh6, long, long, java.io.IOException, int):eh6");
    }

    @Override
    public final void w0(x7a x7aVar) {
    }
}
