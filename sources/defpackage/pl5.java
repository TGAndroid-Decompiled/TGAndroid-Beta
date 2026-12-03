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
public final class pl5 implements ke6, oe6, uda, ga4, gy9 {
    public static final Set q0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList E;
    public final List F;
    public final ml5 G;
    public final ml5 H;
    public final Handler I;
    public final ArrayList J;
    public final Map K;
    public gj2 L;
    public ol5[] M;
    public int[] N;
    public final HashSet O;
    public final SparseIntArray P;
    public nl5 Q;
    public int R;
    public int S;
    public boolean T;
    public boolean U;
    public int V;
    public cr4 W;
    public cr4 X;
    public boolean Y;
    public r7c Z;
    public final String a;
    public Set a0;
    public final byte b;
    public int[] b0;
    public final bo4 c;
    public int c0;
    public final mk5 d;
    public boolean d0;
    public final n17 e;
    public boolean[] e0;
    public final cr4 f;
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
    public pk5 p0;
    public final qdf r;
    public final n17 s;
    public final wp w;
    public final boolean x;
    public final dy y;

    public pl5(String str, int i, bo4 bo4Var, mk5 mk5Var, Map map, n17 n17Var, long j, cr4 cr4Var, qt3 qt3Var, nt3 nt3Var, qdf qdfVar, wp wpVar, int i2, af9 af9Var) {
        n17 n17Var2;
        this.a = str;
        this.b = i;
        this.c = bo4Var;
        this.d = mk5Var;
        this.K = map;
        this.e = n17Var;
        this.f = cr4Var;
        this.h = qt3Var;
        this.n = nt3Var;
        this.r = qdfVar;
        this.w = wpVar;
        this.x = i2;
        if (af9Var != null) {
            n17Var2 = new n17(af9Var, (byte) 5);
        } else {
            n17Var2 = new n17("Loader:HlsSampleStreamWrapper");
        }
        this.s = n17Var2;
        dy dyVar = new dy();
        dyVar.c = null;
        dyVar.b = false;
        dyVar.d = null;
        this.y = dyVar;
        this.N = new int[0];
        Set set = q0;
        this.O = new HashSet(set.size());
        this.P = new SparseIntArray(set.size());
        this.M = new ol5[0];
        this.f0 = new boolean[0];
        this.e0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.E = arrayList;
        this.F = DesugarCollections.unmodifiableList(arrayList);
        this.J = new ArrayList();
        this.G = new Runnable(this) {
            public final pl5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                pl5 pl5Var = this.b;
                switch (b) {
                    case 0:
                        pl5Var.A();
                        return;
                    default:
                        for (ol5 ol5Var : pl5Var.M) {
                            ol5Var.K(pl5Var.l0);
                        }
                        pl5Var.T = true;
                        pl5Var.A();
                        return;
                }
            }
        };
        this.H = new Runnable(this) {
            public final pl5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                pl5 pl5Var = this.b;
                switch (b) {
                    case 0:
                        pl5Var.A();
                        return;
                    default:
                        for (ol5 ol5Var : pl5Var.M) {
                            ol5Var.K(pl5Var.l0);
                        }
                        pl5Var.T = true;
                        pl5Var.A();
                        return;
                }
            }
        };
        this.I = gic.q(null);
        this.g0 = j;
        this.h0 = j;
        this.l0 = Long.MIN_VALUE;
    }

    public static qq3 m(int i, int i2) {
        amd.f("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new qq3();
    }

    public static cr4 t(cr4 cr4Var, cr4 cr4Var2, boolean z) {
        String b;
        int i;
        int i2;
        if (cr4Var == null) {
            return cr4Var2;
        }
        String str = cr4Var.l;
        String str2 = cr4Var2.t;
        int h = ik7.h(str2);
        if (gic.v(h, str) == 1) {
            b = gic.w(h, str);
            str2 = ik7.d(b);
        } else {
            b = ik7.b(str, str2);
        }
        cr4Var2.o = cr4Var.o;
        cr4Var2.p = cr4Var.p;
        cr4Var2.q = cr4Var.q;
        cr4Var2.r = cr4Var.r;
        br4 a = cr4Var2.a();
        a.a = cr4Var.a;
        a.b = cr4Var.b;
        a.c = is5.q(cr4Var.c);
        a.d = cr4Var.d;
        a.e = cr4Var.e;
        a.f = cr4Var.f;
        if (z) {
            i = cr4Var.i;
        } else {
            i = -1;
        }
        a.i = i;
        if (z) {
            i2 = cr4Var.j;
        } else {
            i2 = -1;
        }
        a.j = i2;
        a.k = b;
        a.q = cr4Var.q;
        a.o = cr4Var.p;
        a.n = cr4Var.o;
        a.p = cr4Var.r;
        if (h == 2) {
            a.z = cr4Var.A;
            a.A = cr4Var.B;
            a.a(cr4Var.F);
        }
        if (str2 != null) {
            a.s = ik7.n(str2);
        }
        int i3 = cr4Var.N;
        if (i3 != -1 && h == 1) {
            a.M = i3;
        }
        zj7 zj7Var = cr4Var.m;
        if (zj7Var != null) {
            zj7 zj7Var2 = cr4Var2.m;
            if (zj7Var2 != null) {
                zj7Var = zj7Var2.b(zj7Var);
            }
            a.l = zj7Var;
        }
        return new cr4(a);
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
        cr4 t;
        if (!this.Y && this.b0 == null && this.T) {
            int i2 = 0;
            for (ol5 ol5Var : this.M) {
                if (ol5Var.y() == null) {
                    return;
                }
            }
            r7c r7cVar = this.Z;
            if (r7cVar != null) {
                int i3 = r7cVar.a;
                int[] iArr = new int[i3];
                this.b0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        ol5[] ol5VarArr = this.M;
                        if (i5 < ol5VarArr.length) {
                            cr4 y = ol5VarArr[i5].y();
                            y.getClass();
                            cr4 cr4Var = this.Z.a(i4).d[0];
                            String str = y.t;
                            String str2 = cr4Var.t;
                            int h = ik7.h(str);
                            if (h != 3) {
                                if (h == ik7.h(str2)) {
                                    break;
                                }
                                i5++;
                            } else {
                                if (!Objects.equals(str, str2)) {
                                    continue;
                                } else if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == cr4Var.T) {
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
                    ((ll5) obj).b();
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
                cr4 y2 = this.M[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (ik7.m(str3)) {
                    i9 = 2;
                } else if (!ik7.i(str3)) {
                    if (ik7.l(str3)) {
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
            q7c q7cVar = this.d.i;
            int i10 = q7cVar.a;
            this.c0 = -1;
            this.b0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.b0[i11] = i11;
            }
            q7c[] q7cVarArr = new q7c[length];
            int i12 = 0;
            while (i12 < length) {
                cr4 y3 = this.M[i12].y();
                y3.getClass();
                cr4 cr4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    cr4[] cr4VarArr = new cr4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        cr4 cr4Var3 = q7cVar.d[i13];
                        if (i8 == 1 && cr4Var2 != null) {
                            cr4Var3 = cr4Var3.d(cr4Var2);
                        }
                        if (i10 == 1) {
                            t = y3.d(cr4Var3);
                        } else {
                            t = t(cr4Var3, y3, true);
                        }
                        cr4VarArr[i13] = t;
                    }
                    q7cVarArr[i12] = new q7c(str4, cr4VarArr);
                    this.c0 = i12;
                    i = 0;
                } else {
                    cr4Var2 = (i8 == 2 && ik7.i(y3.t)) ? null : null;
                    StringBuilder l = z00.l(str4, ":muxed:");
                    l.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = l.toString();
                    i = 0;
                    br4 a = t(cr4Var2, y3, false).a();
                    a.m = str4;
                    q7cVarArr[i12] = new q7c(sb, new cr4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.Z = p(q7cVarArr);
            if (this.a0 == null) {
                z = 1;
            } else {
                z = i14;
            }
            v2f.p(z);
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
        mk5 mk5Var = this.d;
        hi0 hi0Var = mk5Var.o;
        if (hi0Var == null) {
            Uri uri = mk5Var.p;
            if (uri != null && uri.equals(mk5Var.q)) {
                mk5Var.g.i(mk5Var.p);
                return;
            }
            return;
        }
        throw hi0Var;
    }

    public final void D(q7c[] q7cVarArr, int... iArr) {
        this.Z = p(q7cVarArr);
        this.a0 = new HashSet();
        for (int i : iArr) {
            this.a0.add(this.Z.a(i));
        }
        this.c0 = 0;
        this.I.post(new qc5(this.c, (byte) 12));
        this.U = true;
    }

    public final void E() {
        for (ol5 ol5Var : this.M) {
            ol5Var.G(this.i0);
        }
        this.i0 = false;
    }

    public final boolean F(long j, boolean z) {
        pk5 pk5Var;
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
                pk5Var = (pk5) arrayList.get(i);
                if (pk5Var.h == j) {
                    break;
                }
            }
        }
        pk5Var = null;
        if (this.T && !z && !arrayList.isEmpty()) {
            int length = this.M.length;
            for (int i2 = 0; i2 < length; i2++) {
                ol5 ol5Var = this.M[i2];
                if (pk5Var != null) {
                    J = ol5Var.I(pk5Var.g(i2));
                } else {
                    long e = e();
                    if (e != Long.MIN_VALUE && j >= e) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    J = ol5Var.J(j, z2);
                }
                if (J || (!this.f0[i2] && this.d0)) {
                }
            }
            return false;
        }
        this.h0 = j;
        this.k0 = false;
        arrayList.clear();
        n17 n17Var = this.s;
        if (n17Var.Z()) {
            if (this.T) {
                for (ol5 ol5Var2 : this.M) {
                    ol5Var2.l();
                }
            }
            n17Var.w();
            return true;
        }
        n17Var.d = null;
        E();
        return true;
    }

    @Override
    public final void R0(ne6 ne6Var, long j, long j2, int i) {
        gj2 gj2Var = (gj2) ne6Var;
        he6 he6Var = new he6(gj2Var.a, gj2Var.b, j);
        if (i != 0) {
            t7b t7bVar = gj2Var.r;
            he6Var.d = t7bVar.c;
            he6Var.e = t7bVar.d;
            he6Var.f = j2;
            he6Var.g = t7bVar.b;
        }
        this.w.v(new ie6(he6Var), gj2Var.c, this.b, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n, i);
    }

    @Override
    public final void a() {
        this.I.post(this.G);
    }

    @Override
    public final void b() {
        ol5[] ol5VarArr;
        for (ol5 ol5Var : this.M) {
            ol5Var.G(true);
            kt3 kt3Var = ol5Var.h;
            if (kt3Var != null) {
                kt3Var.c(ol5Var.e);
                ol5Var.h = null;
                ol5Var.g = null;
            }
        }
    }

    @Override
    public final defpackage.le6 c2(defpackage.ne6 r23, long r24, long r26, java.io.IOException r28, int r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pl5.c2(ne6, long, long, java.io.IOException, int):le6");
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
    public final u7c e0(int i, int i2) {
        pk5 pk5Var;
        Integer valueOf = Integer.valueOf(i2);
        Set set = q0;
        boolean contains = set.contains(valueOf);
        boolean z = false;
        HashSet hashSet = this.O;
        SparseIntArray sparseIntArray = this.P;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            v2f.f(set.contains(Integer.valueOf(i2)));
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
            r5 = new ol5(this.e, this.h, this.n, this.K);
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
                r5.F = pk5Var.w;
            }
            r5.f = this;
            int i5 = length + 1;
            int[] copyOf = Arrays.copyOf(this.N, i5);
            this.N = copyOf;
            copyOf[length] = i;
            ol5[] ol5VarArr = this.M;
            String str = gic.a;
            ?? copyOf2 = Arrays.copyOf(ol5VarArr, ol5VarArr.length + 1);
            copyOf2[ol5VarArr.length] = r5;
            this.M = (ol5[]) copyOf2;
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
            nl5 nl5Var = this.Q;
            if (nl5Var == null) {
                nl5 nl5Var2 = new nl5(r5, this.x ? 1 : 0);
                this.Q = nl5Var2;
                return nl5Var2;
            }
            return nl5Var;
        }
        return r5;
    }

    @Override
    public final boolean f() {
        return this.s.Z();
    }

    @Override
    public final void f0(ne6 ne6Var, long j, long j2) {
        gj2 gj2Var = (gj2) ne6Var;
        this.L = null;
        if (gj2Var instanceof ik5) {
            ik5 ik5Var = (ik5) gj2Var;
            byte[] bArr = ik5Var.s;
            mk5 mk5Var = this.d;
            mk5Var.n = bArr;
            fj4 fj4Var = mk5Var.k;
            Uri uri = ik5Var.b.a;
            byte[] bArr2 = ik5Var.x;
            bArr2.getClass();
            uri.getClass();
            byte[] bArr3 = (byte[]) ((iu4) fj4Var.b).put(uri, bArr2);
        }
        he6 he6Var = new he6(gj2Var.a, gj2Var.b, j);
        t7b t7bVar = gj2Var.r;
        he6Var.d = t7bVar.c;
        he6Var.e = t7bVar.d;
        he6Var.f = j2;
        he6Var.g = t7bVar.b;
        ie6 ie6Var = new ie6(he6Var);
        this.r.getClass();
        this.w.q(ie6Var, gj2Var.c, this.b, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n);
        if (!this.U) {
            ve6 ve6Var = new ve6();
            ve6Var.a = this.g0;
            r(new we6(ve6Var));
            return;
        }
        this.c.t(this);
    }

    public final void g() {
        v2f.p(this.U);
        this.Z.getClass();
        this.a0.getClass();
    }

    public final boolean i(int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pl5.i(int):boolean");
    }

    public final r7c p(q7c[] q7cVarArr) {
        for (int i = 0; i < q7cVarArr.length; i++) {
            q7c q7cVar = q7cVarArr[i];
            cr4[] cr4VarArr = new cr4[q7cVar.a];
            for (int i2 = 0; i2 < q7cVar.a; i2++) {
                cr4 cr4Var = q7cVar.d[i2];
                int x = this.h.x(cr4Var);
                br4 a = cr4Var.a();
                a.W = x;
                cr4VarArr[i2] = new cr4(a);
            }
            q7cVarArr[i] = new q7c(q7cVar.b, cr4VarArr);
        }
        return new r7c(q7cVarArr);
    }

    @Override
    public final boolean r(defpackage.we6 r69) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pl5.r(we6):boolean");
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
        pk5 x = x();
        if (!x.Y) {
            ArrayList arrayList = this.E;
            if (arrayList.size() > 1) {
                x = (pk5) z00.g(2, arrayList);
            } else {
                x = null;
            }
        }
        if (x != null) {
            j = Math.max(j, x.n);
        }
        if (this.T) {
            for (ol5 ol5Var : this.M) {
                j = Math.max(j, ol5Var.s());
            }
        }
        return j;
    }

    @Override
    public final void u(long j) {
        int size;
        n17 n17Var = this.s;
        if (!n17Var.V() && !z()) {
            boolean Z = n17Var.Z();
            boolean z = false;
            mk5 mk5Var = this.d;
            ArrayList arrayList = this.E;
            List list = this.F;
            if (Z) {
                gj2 gj2Var = this.L;
                gj2Var.getClass();
                if (!(gj2Var instanceof pk5) || i(arrayList.size() - 1)) {
                    long j2 = this.l0;
                    if (j2 == Long.MIN_VALUE || gj2Var.h < j2) {
                        if (mk5Var.o == null) {
                            z = mk5Var.s.g(j, gj2Var, list);
                        }
                        if (!z) {
                            return;
                        }
                    }
                    n17Var.w();
                    return;
                }
                return;
            }
            int size2 = list.size();
            while (size2 > 0 && mk5Var.c((pk5) list.get(size2 - 1)) == 2) {
                size2--;
            }
            if (size2 < list.size()) {
                v(size2);
            }
            int size3 = arrayList.size();
            if (mk5Var.o == null && mk5Var.s.length() >= 2) {
                size = mk5Var.s.k(j, list);
            } else {
                size = list.size();
            }
            int min = Math.min(size3, size);
            if (this.l0 != Long.MIN_VALUE) {
                while (min > 0 && ((pk5) arrayList.get(min - 1)).h >= this.l0) {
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
        v2f.p(!this.s.Z());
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
        pk5 pk5Var = (pk5) arrayList.get(i);
        gic.Y(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.M.length; i2++) {
            this.M[i2].o(pk5Var.g(i2));
        }
        if (arrayList.isEmpty()) {
            this.h0 = Math.max(this.g0, pk5Var.h);
        } else {
            ((pk5) xwe.b(arrayList)).a0 = true;
        }
        this.k0 = false;
        this.w.B(pk5Var.h, this.R, j);
    }

    @Override
    public final void w(ne6 ne6Var, long j, long j2, boolean z) {
        gj2 gj2Var = (gj2) ne6Var;
        this.L = null;
        he6 he6Var = new he6(gj2Var.a, gj2Var.b, j);
        t7b t7bVar = gj2Var.r;
        he6Var.d = t7bVar.c;
        he6Var.e = t7bVar.d;
        he6Var.f = j2;
        he6Var.g = t7bVar.b;
        ie6 ie6Var = new ie6(he6Var);
        this.r.getClass();
        this.w.o(ie6Var, gj2Var.c, this.b, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n);
        if (!z) {
            if (z() || this.V == 0) {
                E();
            }
            if (this.V > 0) {
                this.c.t(this);
            }
        }
    }

    public final pk5 x() {
        return (pk5) z00.g(1, this.E);
    }

    public final boolean z() {
        if (this.h0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    @Override
    public final void m0(j4a j4aVar) {
    }
}
