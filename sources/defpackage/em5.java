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
public final class em5 implements bf6, ff6, nfa, ka4, zz9 {
    public static final Set q0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList E;
    public final List F;
    public final bm5 G;
    public final bm5 H;
    public final Handler I;
    public final ArrayList J;
    public final Map K;
    public lj2 L;
    public dm5[] M;
    public int[] N;
    public final HashSet O;
    public final SparseIntArray P;
    public cm5 Q;
    public int R;
    public int S;
    public boolean T;
    public boolean U;
    public int V;
    public or4 W;
    public or4 X;
    public boolean Y;
    public m9c Z;
    public final String a;
    public Set a0;
    public final byte b;
    public int[] b0;
    public final kt4 c;
    public int c0;
    public final cl5 d;
    public boolean d0;
    public final f27 e;
    public boolean[] e0;
    public final or4 f;
    public boolean[] f0;
    public long g0;
    public final wt3 h;
    public long h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final tt3 n;
    public long n0;
    public ot3 o0;
    public el5 p0;
    public final lff r;
    public final f27 s;
    public final cq w;
    public final boolean x;
    public final jy y;

    public em5(String str, int i, kt4 kt4Var, cl5 cl5Var, Map map, f27 f27Var, long j, or4 or4Var, wt3 wt3Var, tt3 tt3Var, lff lffVar, cq cqVar, int i2, qg9 qg9Var) {
        f27 f27Var2;
        this.a = str;
        this.b = i;
        this.c = kt4Var;
        this.d = cl5Var;
        this.K = map;
        this.e = f27Var;
        this.f = or4Var;
        this.h = wt3Var;
        this.n = tt3Var;
        this.r = lffVar;
        this.w = cqVar;
        this.x = i2;
        if (qg9Var != null) {
            f27Var2 = new f27(qg9Var, (byte) 5);
        } else {
            f27Var2 = new f27("Loader:HlsSampleStreamWrapper");
        }
        this.s = f27Var2;
        jy jyVar = new jy();
        jyVar.c = null;
        jyVar.b = false;
        jyVar.d = null;
        this.y = jyVar;
        this.N = new int[0];
        Set set = q0;
        this.O = new HashSet(set.size());
        this.P = new SparseIntArray(set.size());
        this.M = new dm5[0];
        this.f0 = new boolean[0];
        this.e0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.E = arrayList;
        this.F = DesugarCollections.unmodifiableList(arrayList);
        this.J = new ArrayList();
        this.G = new Runnable(this) {
            public final em5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                em5 em5Var = this.b;
                switch (b) {
                    case 0:
                        em5Var.A();
                        return;
                    default:
                        for (dm5 dm5Var : em5Var.M) {
                            dm5Var.K(em5Var.l0);
                        }
                        em5Var.T = true;
                        em5Var.A();
                        return;
                }
            }
        };
        this.H = new Runnable(this) {
            public final em5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                em5 em5Var = this.b;
                switch (b) {
                    case 0:
                        em5Var.A();
                        return;
                    default:
                        for (dm5 dm5Var : em5Var.M) {
                            dm5Var.K(em5Var.l0);
                        }
                        em5Var.T = true;
                        em5Var.A();
                        return;
                }
            }
        };
        this.I = dkc.q(null);
        this.g0 = j;
        this.h0 = j;
        this.l0 = Long.MIN_VALUE;
    }

    public static wq3 m(int i, int i2) {
        vnd.f("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new wq3();
    }

    public static or4 u(or4 or4Var, or4 or4Var2, boolean z) {
        String b;
        int i;
        int i2;
        if (or4Var == null) {
            return or4Var2;
        }
        String str = or4Var.l;
        String str2 = or4Var2.t;
        int h = al7.h(str2);
        if (dkc.v(h, str) == 1) {
            b = dkc.w(h, str);
            str2 = al7.d(b);
        } else {
            b = al7.b(str, str2);
        }
        or4Var2.o = or4Var.o;
        or4Var2.p = or4Var.p;
        or4Var2.q = or4Var.q;
        or4Var2.r = or4Var.r;
        nr4 a = or4Var2.a();
        a.a = or4Var.a;
        a.b = or4Var.b;
        a.c = ys5.q(or4Var.c);
        a.d = or4Var.d;
        a.e = or4Var.e;
        a.f = or4Var.f;
        if (z) {
            i = or4Var.i;
        } else {
            i = -1;
        }
        a.i = i;
        if (z) {
            i2 = or4Var.j;
        } else {
            i2 = -1;
        }
        a.j = i2;
        a.k = b;
        a.q = or4Var.q;
        a.o = or4Var.p;
        a.n = or4Var.o;
        a.p = or4Var.r;
        if (h == 2) {
            a.z = or4Var.A;
            a.A = or4Var.B;
            a.a(or4Var.F);
        }
        if (str2 != null) {
            a.s = al7.n(str2);
        }
        int i3 = or4Var.N;
        if (i3 != -1 && h == 1) {
            a.M = i3;
        }
        rk7 rk7Var = or4Var.m;
        if (rk7Var != null) {
            rk7 rk7Var2 = or4Var2.m;
            if (rk7Var2 != null) {
                rk7Var = rk7Var2.b(rk7Var);
            }
            a.l = rk7Var;
        }
        return new or4(a);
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
        or4 u;
        if (!this.Y && this.b0 == null && this.T) {
            int i2 = 0;
            for (dm5 dm5Var : this.M) {
                if (dm5Var.y() == null) {
                    return;
                }
            }
            m9c m9cVar = this.Z;
            if (m9cVar != null) {
                int i3 = m9cVar.a;
                int[] iArr = new int[i3];
                this.b0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        dm5[] dm5VarArr = this.M;
                        if (i5 < dm5VarArr.length) {
                            or4 y = dm5VarArr[i5].y();
                            y.getClass();
                            or4 or4Var = this.Z.a(i4).d[0];
                            String str = y.t;
                            String str2 = or4Var.t;
                            int h = al7.h(str);
                            if (h != 3) {
                                if (h == al7.h(str2)) {
                                    break;
                                }
                                i5++;
                            } else {
                                if (!Objects.equals(str, str2)) {
                                    continue;
                                } else if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == or4Var.T) {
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
                    ((am5) obj).b();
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
                or4 y2 = this.M[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (al7.m(str3)) {
                    i9 = 2;
                } else if (!al7.i(str3)) {
                    if (al7.l(str3)) {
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
            l9c l9cVar = this.d.i;
            int i10 = l9cVar.a;
            this.c0 = -1;
            this.b0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.b0[i11] = i11;
            }
            l9c[] l9cVarArr = new l9c[length];
            int i12 = 0;
            while (i12 < length) {
                or4 y3 = this.M[i12].y();
                y3.getClass();
                or4 or4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    or4[] or4VarArr = new or4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        or4 or4Var3 = l9cVar.d[i13];
                        if (i8 == 1 && or4Var2 != null) {
                            or4Var3 = or4Var3.d(or4Var2);
                        }
                        if (i10 == 1) {
                            u = y3.d(or4Var3);
                        } else {
                            u = u(or4Var3, y3, true);
                        }
                        or4VarArr[i13] = u;
                    }
                    l9cVarArr[i12] = new l9c(str4, or4VarArr);
                    this.c0 = i12;
                    i = 0;
                } else {
                    or4Var2 = (i8 == 2 && al7.i(y3.t)) ? null : null;
                    StringBuilder l = f10.l(str4, ":muxed:");
                    l.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = l.toString();
                    i = 0;
                    nr4 a = u(or4Var2, y3, false).a();
                    a.m = str4;
                    l9cVarArr[i12] = new l9c(sb, new or4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.Z = q(l9cVarArr);
            if (this.a0 == null) {
                z = 1;
            } else {
                z = i14;
            }
            u4f.p(z);
            this.a0 = Collections.EMPTY_SET;
            this.U = true;
            this.c.F();
        }
    }

    @Override
    public final void B() {
        this.m0 = true;
        this.I.post(this.H);
    }

    public final void C() {
        this.s.f();
        cl5 cl5Var = this.d;
        ni0 ni0Var = cl5Var.o;
        if (ni0Var == null) {
            Uri uri = cl5Var.p;
            if (uri != null && uri.equals(cl5Var.q)) {
                cl5Var.g.i(cl5Var.p);
                return;
            }
            return;
        }
        throw ni0Var;
    }

    public final void D(l9c[] l9cVarArr, int... iArr) {
        this.Z = q(l9cVarArr);
        this.a0 = new HashSet();
        for (int i : iArr) {
            this.a0.add(this.Z.a(i));
        }
        this.c0 = 0;
        this.I.post(new dd5(this.c, (byte) 13));
        this.U = true;
    }

    public final void E() {
        for (dm5 dm5Var : this.M) {
            dm5Var.G(this.i0);
        }
        this.i0 = false;
    }

    public final boolean F(long j, boolean z) {
        el5 el5Var;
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
                el5Var = (el5) arrayList.get(i);
                if (el5Var.h == j) {
                    break;
                }
            }
        }
        el5Var = null;
        if (this.T && !z && !arrayList.isEmpty()) {
            int length = this.M.length;
            for (int i2 = 0; i2 < length; i2++) {
                dm5 dm5Var = this.M[i2];
                if (el5Var != null) {
                    J = dm5Var.I(el5Var.g(i2));
                } else {
                    long g = g();
                    if (g != Long.MIN_VALUE && j >= g) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    J = dm5Var.J(j, z2);
                }
                if (J || (!this.f0[i2] && this.d0)) {
                }
            }
            return false;
        }
        this.h0 = j;
        this.k0 = false;
        arrayList.clear();
        f27 f27Var = this.s;
        if (f27Var.Z()) {
            if (this.T) {
                for (dm5 dm5Var2 : this.M) {
                    dm5Var2.l();
                }
            }
            f27Var.t();
            return true;
        }
        f27Var.d = null;
        E();
        return true;
    }

    @Override
    public final void K0(ef6 ef6Var, long j, long j2, int i) {
        lj2 lj2Var = (lj2) ef6Var;
        ye6 ye6Var = new ye6(lj2Var.a, lj2Var.b, j);
        if (i != 0) {
            q9b q9bVar = lj2Var.r;
            ye6Var.d = q9bVar.c;
            ye6Var.e = q9bVar.d;
            ye6Var.f = j2;
            ye6Var.g = q9bVar.b;
        }
        this.w.v(new ze6(ye6Var), lj2Var.c, this.b, lj2Var.d, lj2Var.e, lj2Var.f, lj2Var.h, lj2Var.n, i);
    }

    @Override
    public final void a() {
        this.I.post(this.G);
    }

    @Override
    public final p9c a0(int i, int i2) {
        el5 el5Var;
        Integer valueOf = Integer.valueOf(i2);
        Set set = q0;
        boolean contains = set.contains(valueOf);
        boolean z = false;
        HashSet hashSet = this.O;
        SparseIntArray sparseIntArray = this.P;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            u4f.f(set.contains(Integer.valueOf(i2)));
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
            r5 = new dm5(this.e, this.h, this.n, this.K);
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
                r5.F = el5Var.w;
            }
            r5.f = this;
            int i5 = length + 1;
            int[] copyOf = Arrays.copyOf(this.N, i5);
            this.N = copyOf;
            copyOf[length] = i;
            dm5[] dm5VarArr = this.M;
            String str = dkc.a;
            ?? copyOf2 = Arrays.copyOf(dm5VarArr, dm5VarArr.length + 1);
            copyOf2[dm5VarArr.length] = r5;
            this.M = (dm5[]) copyOf2;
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
            cm5 cm5Var = this.Q;
            if (cm5Var == null) {
                cm5 cm5Var2 = new cm5(r5, this.x ? 1 : 0);
                this.Q = cm5Var2;
                return cm5Var2;
            }
            return cm5Var;
        }
        return r5;
    }

    @Override
    public final void b() {
        dm5[] dm5VarArr;
        for (dm5 dm5Var : this.M) {
            dm5Var.G(true);
            qt3 qt3Var = dm5Var.h;
            if (qt3Var != null) {
                qt3Var.c(dm5Var.e);
                dm5Var.h = null;
                dm5Var.g = null;
            }
        }
    }

    @Override
    public final defpackage.cf6 b2(defpackage.ef6 r23, long r24, long r26, java.io.IOException r28, int r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.em5.b2(ef6, long, long, java.io.IOException, int):cf6");
    }

    @Override
    public final boolean e() {
        return this.s.Z();
    }

    @Override
    public final void e0(ef6 ef6Var, long j, long j2) {
        lj2 lj2Var = (lj2) ef6Var;
        this.L = null;
        if (lj2Var instanceof yk5) {
            yk5 yk5Var = (yk5) lj2Var;
            byte[] bArr = yk5Var.s;
            cl5 cl5Var = this.d;
            cl5Var.n = bArr;
            xu4 xu4Var = cl5Var.k;
            Uri uri = yk5Var.b.a;
            byte[] bArr2 = yk5Var.x;
            bArr2.getClass();
            uri.getClass();
            byte[] bArr3 = (byte[]) ((wu4) xu4Var.b).put(uri, bArr2);
        }
        ye6 ye6Var = new ye6(lj2Var.a, lj2Var.b, j);
        q9b q9bVar = lj2Var.r;
        ye6Var.d = q9bVar.c;
        ye6Var.e = q9bVar.d;
        ye6Var.f = j2;
        ye6Var.g = q9bVar.b;
        ze6 ze6Var = new ze6(ye6Var);
        this.r.getClass();
        this.w.q(ze6Var, lj2Var.c, this.b, lj2Var.d, lj2Var.e, lj2Var.f, lj2Var.h, lj2Var.n);
        if (!this.U) {
            mf6 mf6Var = new mf6();
            mf6Var.a = this.g0;
            r(new nf6(mf6Var));
            return;
        }
        this.c.q(this);
    }

    public final void f() {
        u4f.p(this.U);
        this.Z.getClass();
        this.a0.getClass();
    }

    @Override
    public final long g() {
        if (z()) {
            return this.h0;
        }
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        return x().n;
    }

    public final boolean i(int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.em5.i(int):boolean");
    }

    public final m9c q(l9c[] l9cVarArr) {
        for (int i = 0; i < l9cVarArr.length; i++) {
            l9c l9cVar = l9cVarArr[i];
            or4[] or4VarArr = new or4[l9cVar.a];
            for (int i2 = 0; i2 < l9cVar.a; i2++) {
                or4 or4Var = l9cVar.d[i2];
                int w = this.h.w(or4Var);
                nr4 a = or4Var.a();
                a.W = w;
                or4VarArr[i2] = new or4(a);
            }
            l9cVarArr[i] = new l9c(l9cVar.b, or4VarArr);
        }
        return new m9c(l9cVarArr);
    }

    @Override
    public final boolean r(defpackage.nf6 r69) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.em5.r(nf6):boolean");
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
        el5 x = x();
        if (!x.Y) {
            ArrayList arrayList = this.E;
            if (arrayList.size() > 1) {
                x = (el5) f10.g(2, arrayList);
            } else {
                x = null;
            }
        }
        if (x != null) {
            j = Math.max(j, x.n);
        }
        if (this.T) {
            for (dm5 dm5Var : this.M) {
                j = Math.max(j, dm5Var.s());
            }
        }
        return j;
    }

    @Override
    public final void t(long j) {
        int size;
        f27 f27Var = this.s;
        if (!f27Var.V() && !z()) {
            boolean Z = f27Var.Z();
            boolean z = false;
            cl5 cl5Var = this.d;
            ArrayList arrayList = this.E;
            List list = this.F;
            if (Z) {
                lj2 lj2Var = this.L;
                lj2Var.getClass();
                if (!(lj2Var instanceof el5) || i(arrayList.size() - 1)) {
                    long j2 = this.l0;
                    if (j2 == Long.MIN_VALUE || lj2Var.h < j2) {
                        if (cl5Var.o == null) {
                            z = cl5Var.s.g(j, lj2Var, list);
                        }
                        if (!z) {
                            return;
                        }
                    }
                    f27Var.t();
                    return;
                }
                return;
            }
            int size2 = list.size();
            while (size2 > 0 && cl5Var.c((el5) list.get(size2 - 1)) == 2) {
                size2--;
            }
            if (size2 < list.size()) {
                v(size2);
            }
            int size3 = arrayList.size();
            if (cl5Var.o == null && cl5Var.s.length() >= 2) {
                size = cl5Var.s.k(j, list);
            } else {
                size = list.size();
            }
            int min = Math.min(size3, size);
            if (this.l0 != Long.MIN_VALUE) {
                while (min > 0 && ((el5) arrayList.get(min - 1)).h >= this.l0) {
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
        u4f.p(!this.s.Z());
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
        el5 el5Var = (el5) arrayList.get(i);
        dkc.Y(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.M.length; i2++) {
            this.M[i2].o(el5Var.g(i2));
        }
        if (arrayList.isEmpty()) {
            this.h0 = Math.max(this.g0, el5Var.h);
        } else {
            ((el5) sye.b(arrayList)).a0 = true;
        }
        this.k0 = false;
        this.w.C(el5Var.h, this.R, j);
    }

    @Override
    public final void w(ef6 ef6Var, long j, long j2, boolean z) {
        lj2 lj2Var = (lj2) ef6Var;
        this.L = null;
        ye6 ye6Var = new ye6(lj2Var.a, lj2Var.b, j);
        q9b q9bVar = lj2Var.r;
        ye6Var.d = q9bVar.c;
        ye6Var.e = q9bVar.d;
        ye6Var.f = j2;
        ye6Var.g = q9bVar.b;
        ze6 ze6Var = new ze6(ye6Var);
        this.r.getClass();
        this.w.o(ze6Var, lj2Var.c, this.b, lj2Var.d, lj2Var.e, lj2Var.f, lj2Var.h, lj2Var.n);
        if (!z) {
            if (z() || this.V == 0) {
                E();
            }
            if (this.V > 0) {
                this.c.q(this);
            }
        }
    }

    public final el5 x() {
        return (el5) f10.g(1, this.E);
    }

    public final boolean z() {
        if (this.h0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    @Override
    public final void l0(c6a c6aVar) {
    }
}
