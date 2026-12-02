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
public final class ql5 implements le6, pe6, vda, ha4, hy9 {
    public static final Set q0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList E;
    public final List F;
    public final nl5 G;
    public final nl5 H;
    public final Handler I;
    public final ArrayList J;
    public final Map K;
    public gj2 L;
    public pl5[] M;
    public int[] N;
    public final HashSet O;
    public final SparseIntArray P;
    public ol5 Q;
    public int R;
    public int S;
    public boolean T;
    public boolean U;
    public int V;
    public dr4 W;
    public dr4 X;
    public boolean Y;
    public s7c Z;
    public final String a;
    public Set a0;
    public final byte b;
    public int[] b0;
    public final co4 c;
    public int c0;
    public final nk5 d;
    public boolean d0;
    public final o17 e;
    public boolean[] e0;
    public final dr4 f;
    public boolean[] f0;
    public long g0;
    public final qt3 h;
    public long h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final nt3 n;
    public long n0;
    public it3 o0;
    public qk5 p0;
    public final rdf r;
    public final o17 s;
    public final wp w;
    public final boolean x;
    public final dy y;

    public ql5(String str, int i, co4 co4Var, nk5 nk5Var, Map map, o17 o17Var, long j, dr4 dr4Var, qt3 qt3Var, nt3 nt3Var, rdf rdfVar, wp wpVar, int i2, bf9 bf9Var) {
        o17 o17Var2;
        this.a = str;
        this.b = i;
        this.c = co4Var;
        this.d = nk5Var;
        this.K = map;
        this.e = o17Var;
        this.f = dr4Var;
        this.h = qt3Var;
        this.n = nt3Var;
        this.r = rdfVar;
        this.w = wpVar;
        this.x = i2;
        if (bf9Var != null) {
            o17Var2 = new o17(bf9Var, (byte) 5);
        } else {
            o17Var2 = new o17("Loader:HlsSampleStreamWrapper");
        }
        this.s = o17Var2;
        dy dyVar = new dy();
        dyVar.c = null;
        dyVar.b = false;
        dyVar.d = null;
        this.y = dyVar;
        this.N = new int[0];
        Set set = q0;
        this.O = new HashSet(set.size());
        this.P = new SparseIntArray(set.size());
        this.M = new pl5[0];
        this.f0 = new boolean[0];
        this.e0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.E = arrayList;
        this.F = DesugarCollections.unmodifiableList(arrayList);
        this.J = new ArrayList();
        this.G = new Runnable(this) {
            public final ql5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                ql5 ql5Var = this.b;
                switch (b) {
                    case 0:
                        ql5Var.A();
                        return;
                    default:
                        for (pl5 pl5Var : ql5Var.M) {
                            pl5Var.K(ql5Var.l0);
                        }
                        ql5Var.T = true;
                        ql5Var.A();
                        return;
                }
            }
        };
        this.H = new Runnable(this) {
            public final ql5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                ql5 ql5Var = this.b;
                switch (b) {
                    case 0:
                        ql5Var.A();
                        return;
                    default:
                        for (pl5 pl5Var : ql5Var.M) {
                            pl5Var.K(ql5Var.l0);
                        }
                        ql5Var.T = true;
                        ql5Var.A();
                        return;
                }
            }
        };
        this.I = hic.q(null);
        this.g0 = j;
        this.h0 = j;
        this.l0 = Long.MIN_VALUE;
    }

    public static qq3 m(int i, int i2) {
        bmd.f("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new qq3();
    }

    public static dr4 t(dr4 dr4Var, dr4 dr4Var2, boolean z) {
        String b;
        int i;
        int i2;
        if (dr4Var == null) {
            return dr4Var2;
        }
        String str = dr4Var.l;
        String str2 = dr4Var2.t;
        int h = jk7.h(str2);
        if (hic.v(h, str) == 1) {
            b = hic.w(h, str);
            str2 = jk7.d(b);
        } else {
            b = jk7.b(str, str2);
        }
        dr4Var2.o = dr4Var.o;
        dr4Var2.p = dr4Var.p;
        dr4Var2.q = dr4Var.q;
        dr4Var2.r = dr4Var.r;
        cr4 a = dr4Var2.a();
        a.a = dr4Var.a;
        a.b = dr4Var.b;
        a.c = js5.q(dr4Var.c);
        a.d = dr4Var.d;
        a.e = dr4Var.e;
        a.f = dr4Var.f;
        if (z) {
            i = dr4Var.i;
        } else {
            i = -1;
        }
        a.i = i;
        if (z) {
            i2 = dr4Var.j;
        } else {
            i2 = -1;
        }
        a.j = i2;
        a.k = b;
        a.q = dr4Var.q;
        a.o = dr4Var.p;
        a.n = dr4Var.o;
        a.p = dr4Var.r;
        if (h == 2) {
            a.z = dr4Var.A;
            a.A = dr4Var.B;
            a.a(dr4Var.F);
        }
        if (str2 != null) {
            a.s = jk7.n(str2);
        }
        int i3 = dr4Var.N;
        if (i3 != -1 && h == 1) {
            a.M = i3;
        }
        ak7 ak7Var = dr4Var.m;
        if (ak7Var != null) {
            ak7 ak7Var2 = dr4Var2.m;
            if (ak7Var2 != null) {
                ak7Var = ak7Var2.b(ak7Var);
            }
            a.l = ak7Var;
        }
        return new dr4(a);
    }

    public static int y(int i) {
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

    public final void A() {
        boolean z;
        int i;
        dr4 t;
        if (!this.Y && this.b0 == null && this.T) {
            int i2 = 0;
            for (pl5 pl5Var : this.M) {
                if (pl5Var.y() == null) {
                    return;
                }
            }
            s7c s7cVar = this.Z;
            if (s7cVar != null) {
                int i3 = s7cVar.a;
                int[] iArr = new int[i3];
                this.b0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        pl5[] pl5VarArr = this.M;
                        if (i5 < pl5VarArr.length) {
                            dr4 y = pl5VarArr[i5].y();
                            y.getClass();
                            dr4 dr4Var = this.Z.a(i4).d[0];
                            String str = y.t;
                            String str2 = dr4Var.t;
                            int h = jk7.h(str);
                            if (h != 3) {
                                if (h == jk7.h(str2)) {
                                    break;
                                }
                                i5++;
                            } else {
                                if (!Objects.equals(str, str2)) {
                                    continue;
                                } else if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == dr4Var.T) {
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
                    ((ml5) obj).b();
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
                dr4 y2 = this.M[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (jk7.m(str3)) {
                    i9 = 2;
                } else if (!jk7.i(str3)) {
                    if (jk7.l(str3)) {
                        i9 = 3;
                    } else {
                        i9 = -2;
                    }
                }
                if (y(i9) > y(i8)) {
                    i7 = i6;
                    i8 = i9;
                } else if (i9 == i8 && i7 != -1) {
                    i7 = -1;
                }
                i6++;
            }
            r7c r7cVar = this.d.i;
            int i10 = r7cVar.a;
            this.c0 = -1;
            this.b0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.b0[i11] = i11;
            }
            r7c[] r7cVarArr = new r7c[length];
            int i12 = 0;
            while (i12 < length) {
                dr4 y3 = this.M[i12].y();
                y3.getClass();
                dr4 dr4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    dr4[] dr4VarArr = new dr4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        dr4 dr4Var3 = r7cVar.d[i13];
                        if (i8 == 1 && dr4Var2 != null) {
                            dr4Var3 = dr4Var3.d(dr4Var2);
                        }
                        if (i10 == 1) {
                            t = y3.d(dr4Var3);
                        } else {
                            t = t(dr4Var3, y3, true);
                        }
                        dr4VarArr[i13] = t;
                    }
                    r7cVarArr[i12] = new r7c(str4, dr4VarArr);
                    this.c0 = i12;
                    i = 0;
                } else {
                    dr4Var2 = (i8 == 2 && jk7.i(y3.t)) ? null : null;
                    StringBuilder l = z00.l(str4, ":muxed:");
                    l.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = l.toString();
                    i = 0;
                    cr4 a = t(dr4Var2, y3, false).a();
                    a.m = str4;
                    r7cVarArr[i12] = new r7c(sb, new dr4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.Z = p(r7cVarArr);
            if (this.a0 == null) {
                z = 1;
            } else {
                z = i14;
            }
            w2f.p(z);
            this.a0 = Collections.EMPTY_SET;
            this.U = true;
            this.c.T();
        }
    }

    @Override
    public final void B() {
        this.m0 = true;
        this.I.post(this.H);
    }

    public final void C() {
        this.s.g();
        nk5 nk5Var = this.d;
        hi0 hi0Var = nk5Var.o;
        if (hi0Var == null) {
            Uri uri = nk5Var.p;
            if (uri != null && uri.equals(nk5Var.q)) {
                nk5Var.g.i(nk5Var.p);
                return;
            }
            return;
        }
        throw hi0Var;
    }

    public final void D(r7c[] r7cVarArr, int... iArr) {
        this.Z = p(r7cVarArr);
        this.a0 = new HashSet();
        for (int i : iArr) {
            this.a0.add(this.Z.a(i));
        }
        this.c0 = 0;
        this.I.post(new rc5(this.c, (byte) 12));
        this.U = true;
    }

    public final void E() {
        for (pl5 pl5Var : this.M) {
            pl5Var.G(this.i0);
        }
        this.i0 = false;
    }

    public final boolean F(long j, boolean z) {
        qk5 qk5Var;
        boolean z2;
        boolean J;
        this.g0 = j;
        if (z()) {
            this.h0 = j;
            return true;
        }
        boolean z3 = this.d.r;
        ArrayList arrayList = this.E;
        if (z3) {
            for (int i = 0; i < arrayList.size(); i++) {
                qk5Var = (qk5) arrayList.get(i);
                if (qk5Var.h == j) {
                    break;
                }
            }
        }
        qk5Var = null;
        if (this.T && !z && !arrayList.isEmpty()) {
            int length = this.M.length;
            for (int i2 = 0; i2 < length; i2++) {
                pl5 pl5Var = this.M[i2];
                if (qk5Var != null) {
                    J = pl5Var.I(qk5Var.g(i2));
                } else {
                    long e = e();
                    if (e != Long.MIN_VALUE && j >= e) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    J = pl5Var.J(j, z2);
                }
                if (J || (!this.f0[i2] && this.d0)) {
                }
            }
            return false;
        }
        this.h0 = j;
        this.k0 = false;
        arrayList.clear();
        o17 o17Var = this.s;
        if (o17Var.Z()) {
            if (this.T) {
                for (pl5 pl5Var2 : this.M) {
                    pl5Var2.l();
                }
            }
            o17Var.w();
            return true;
        }
        o17Var.d = null;
        E();
        return true;
    }

    @Override
    public final void R0(oe6 oe6Var, long j, long j2, int i) {
        gj2 gj2Var = (gj2) oe6Var;
        ie6 ie6Var = new ie6(gj2Var.a, gj2Var.b, j);
        if (i != 0) {
            u7b u7bVar = gj2Var.r;
            ie6Var.d = u7bVar.c;
            ie6Var.e = u7bVar.d;
            ie6Var.f = j2;
            ie6Var.g = u7bVar.b;
        }
        this.w.v(new je6(ie6Var), gj2Var.c, this.b, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n, i);
    }

    @Override
    public final void a() {
        this.I.post(this.G);
    }

    @Override
    public final void b() {
        pl5[] pl5VarArr;
        for (pl5 pl5Var : this.M) {
            pl5Var.G(true);
            kt3 kt3Var = pl5Var.h;
            if (kt3Var != null) {
                kt3Var.c(pl5Var.e);
                pl5Var.h = null;
                pl5Var.g = null;
            }
        }
    }

    @Override
    public final defpackage.me6 c2(defpackage.oe6 r23, long r24, long r26, java.io.IOException r28, int r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ql5.c2(oe6, long, long, java.io.IOException, int):me6");
    }

    @Override
    public final long e() {
        if (z()) {
            return this.h0;
        }
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        return x().n;
    }

    @Override
    public final v7c e0(int i, int i2) {
        qk5 qk5Var;
        Integer valueOf = Integer.valueOf(i2);
        Set set = q0;
        boolean contains = set.contains(valueOf);
        boolean z = false;
        HashSet hashSet = this.O;
        SparseIntArray sparseIntArray = this.P;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            w2f.f(set.contains(Integer.valueOf(i2)));
            int i3 = sparseIntArray.get(i2, -1);
            if (i3 != -1) {
                if (hashSet.add(Integer.valueOf(i2))) {
                    this.N[i3] = i;
                }
                r5 = this.N[i3] == i ? this.M[i3] : m(i, i2);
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
                return m(i, i2);
            }
            int length = this.M.length;
            if (i2 == 1 || i2 == 2) {
                z = true;
            }
            r5 = new pl5(this.e, this.h, this.n, this.K);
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
                r5.F = qk5Var.w;
            }
            r5.f = this;
            int i5 = length + 1;
            int[] copyOf = Arrays.copyOf(this.N, i5);
            this.N = copyOf;
            copyOf[length] = i;
            pl5[] pl5VarArr = this.M;
            String str = hic.a;
            ?? copyOf2 = Arrays.copyOf(pl5VarArr, pl5VarArr.length + 1);
            copyOf2[pl5VarArr.length] = r5;
            this.M = (pl5[]) copyOf2;
            boolean[] copyOf3 = Arrays.copyOf(this.f0, i5);
            this.f0 = copyOf3;
            copyOf3[length] = z;
            this.d0 |= z;
            hashSet.add(Integer.valueOf(i2));
            sparseIntArray.append(i2, length);
            if (y(i2) > y(this.R)) {
                this.S = length;
                this.R = i2;
            }
            this.e0 = Arrays.copyOf(this.e0, i5);
        }
        if (i2 == 5) {
            ol5 ol5Var = this.Q;
            if (ol5Var == null) {
                ol5 ol5Var2 = new ol5(r5, this.x ? 1 : 0);
                this.Q = ol5Var2;
                return ol5Var2;
            }
            return ol5Var;
        }
        return r5;
    }

    @Override
    public final boolean f() {
        return this.s.Z();
    }

    @Override
    public final void f0(oe6 oe6Var, long j, long j2) {
        gj2 gj2Var = (gj2) oe6Var;
        this.L = null;
        if (gj2Var instanceof jk5) {
            jk5 jk5Var = (jk5) gj2Var;
            byte[] bArr = jk5Var.s;
            nk5 nk5Var = this.d;
            nk5Var.n = bArr;
            gj4 gj4Var = nk5Var.k;
            Uri uri = jk5Var.b.a;
            byte[] bArr2 = jk5Var.x;
            bArr2.getClass();
            uri.getClass();
            byte[] bArr3 = (byte[]) ((ju4) gj4Var.b).put(uri, bArr2);
        }
        ie6 ie6Var = new ie6(gj2Var.a, gj2Var.b, j);
        u7b u7bVar = gj2Var.r;
        ie6Var.d = u7bVar.c;
        ie6Var.e = u7bVar.d;
        ie6Var.f = j2;
        ie6Var.g = u7bVar.b;
        je6 je6Var = new je6(ie6Var);
        this.r.getClass();
        this.w.q(je6Var, gj2Var.c, this.b, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n);
        if (!this.U) {
            we6 we6Var = new we6();
            we6Var.a = this.g0;
            r(new xe6(we6Var));
            return;
        }
        this.c.t(this);
    }

    public final void g() {
        w2f.p(this.U);
        this.Z.getClass();
        this.a0.getClass();
    }

    public final boolean i(int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ql5.i(int):boolean");
    }

    public final s7c p(r7c[] r7cVarArr) {
        for (int i = 0; i < r7cVarArr.length; i++) {
            r7c r7cVar = r7cVarArr[i];
            dr4[] dr4VarArr = new dr4[r7cVar.a];
            for (int i2 = 0; i2 < r7cVar.a; i2++) {
                dr4 dr4Var = r7cVar.d[i2];
                int x = this.h.x(dr4Var);
                cr4 a = dr4Var.a();
                a.W = x;
                dr4VarArr[i2] = new dr4(a);
            }
            r7cVarArr[i] = new r7c(r7cVar.b, dr4VarArr);
        }
        return new s7c(r7cVarArr);
    }

    @Override
    public final boolean r(defpackage.xe6 r69) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ql5.r(xe6):boolean");
    }

    @Override
    public final long s() {
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        if (z()) {
            return this.h0;
        }
        long j = this.g0;
        qk5 x = x();
        if (!x.Y) {
            ArrayList arrayList = this.E;
            if (arrayList.size() > 1) {
                x = (qk5) z00.g(2, arrayList);
            } else {
                x = null;
            }
        }
        if (x != null) {
            j = Math.max(j, x.n);
        }
        if (this.T) {
            for (pl5 pl5Var : this.M) {
                j = Math.max(j, pl5Var.s());
            }
        }
        return j;
    }

    @Override
    public final void u(long j) {
        int size;
        o17 o17Var = this.s;
        if (!o17Var.V() && !z()) {
            boolean Z = o17Var.Z();
            boolean z = false;
            nk5 nk5Var = this.d;
            ArrayList arrayList = this.E;
            List list = this.F;
            if (Z) {
                gj2 gj2Var = this.L;
                gj2Var.getClass();
                if (!(gj2Var instanceof qk5) || i(arrayList.size() - 1)) {
                    long j2 = this.l0;
                    if (j2 == Long.MIN_VALUE || gj2Var.h < j2) {
                        if (nk5Var.o == null) {
                            z = nk5Var.s.g(j, gj2Var, list);
                        }
                        if (!z) {
                            return;
                        }
                    }
                    o17Var.w();
                    return;
                }
                return;
            }
            int size2 = list.size();
            while (size2 > 0 && nk5Var.c((qk5) list.get(size2 - 1)) == 2) {
                size2--;
            }
            if (size2 < list.size()) {
                v(size2);
            }
            int size3 = arrayList.size();
            if (nk5Var.o == null && nk5Var.s.length() >= 2) {
                size = nk5Var.s.k(j, list);
            } else {
                size = list.size();
            }
            int min = Math.min(size3, size);
            if (this.l0 != Long.MIN_VALUE) {
                while (min > 0 && ((qk5) arrayList.get(min - 1)).h >= this.l0) {
                    min--;
                    z = true;
                }
            }
            if (min < arrayList.size()) {
                v(min);
            }
            if (z) {
                this.h0 = -9223372036854775807L;
                this.k0 = true;
            }
        }
    }

    public final void v(int i) {
        ArrayList arrayList;
        w2f.p(!this.s.Z());
        while (true) {
            arrayList = this.E;
            if (i < arrayList.size()) {
                if (i(i)) {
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
        long j = x().n;
        qk5 qk5Var = (qk5) arrayList.get(i);
        hic.Y(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.M.length; i2++) {
            this.M[i2].o(qk5Var.g(i2));
        }
        if (arrayList.isEmpty()) {
            this.h0 = Math.max(this.g0, qk5Var.h);
        } else {
            ((qk5) ywe.b(arrayList)).a0 = true;
        }
        this.k0 = false;
        this.w.B(qk5Var.h, this.R, j);
    }

    @Override
    public final void w(oe6 oe6Var, long j, long j2, boolean z) {
        gj2 gj2Var = (gj2) oe6Var;
        this.L = null;
        ie6 ie6Var = new ie6(gj2Var.a, gj2Var.b, j);
        u7b u7bVar = gj2Var.r;
        ie6Var.d = u7bVar.c;
        ie6Var.e = u7bVar.d;
        ie6Var.f = j2;
        ie6Var.g = u7bVar.b;
        je6 je6Var = new je6(ie6Var);
        this.r.getClass();
        this.w.o(je6Var, gj2Var.c, this.b, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n);
        if (!z) {
            if (z() || this.V == 0) {
                E();
            }
            if (this.V > 0) {
                this.c.t(this);
            }
        }
    }

    public final qk5 x() {
        return (qk5) z00.g(1, this.E);
    }

    public final boolean z() {
        if (this.h0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    @Override
    public final void m0(k4a k4aVar) {
    }
}
