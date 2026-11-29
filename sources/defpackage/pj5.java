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
public final class pj5 implements kc6, oc6, bba, j94, qv9 {
    public static final Set q0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList E;
    public final List F;
    public final mj5 G;
    public final mj5 H;
    public final Handler I;
    public final ArrayList J;
    public final Map K;
    public yi2 L;
    public oj5[] M;
    public int[] N;
    public final HashSet O;
    public final SparseIntArray P;
    public nj5 Q;
    public int R;
    public int S;
    public boolean T;
    public boolean U;
    public int V;
    public np4 W;
    public np4 X;
    public boolean Y;
    public v4c Z;
    public final String a;
    public Set a0;
    public final byte b;
    public int[] b0;
    public final dj4 c;
    public int c0;
    public final ni5 d;
    public boolean d0;
    public final oz6 e;
    public boolean[] e0;
    public final np4 f;
    public boolean[] f0;
    public long g0;
    public final xs3 h;
    public long h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final us3 n;
    public long n0;
    public ps3 o0;
    public pi5 p0;
    public final iaf r;
    public final oz6 s;
    public final kq w;
    public final boolean x;
    public final ry y;

    public pj5(String str, int i, dj4 dj4Var, ni5 ni5Var, Map map, oz6 oz6Var, long j, np4 np4Var, xs3 xs3Var, us3 us3Var, iaf iafVar, kq kqVar, int i2, jc9 jc9Var) {
        oz6 oz6Var2;
        this.a = str;
        this.b = i;
        this.c = dj4Var;
        this.d = ni5Var;
        this.K = map;
        this.e = oz6Var;
        this.f = np4Var;
        this.h = xs3Var;
        this.n = us3Var;
        this.r = iafVar;
        this.w = kqVar;
        this.x = i2;
        if (jc9Var != null) {
            oz6Var2 = new oz6(jc9Var, (byte) 5);
        } else {
            oz6Var2 = new oz6("Loader:HlsSampleStreamWrapper");
        }
        this.s = oz6Var2;
        ry ryVar = new ry();
        ryVar.c = null;
        ryVar.b = false;
        ryVar.d = null;
        this.y = ryVar;
        this.N = new int[0];
        Set set = q0;
        this.O = new HashSet(set.size());
        this.P = new SparseIntArray(set.size());
        this.M = new oj5[0];
        this.f0 = new boolean[0];
        this.e0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.E = arrayList;
        this.F = DesugarCollections.unmodifiableList(arrayList);
        this.J = new ArrayList();
        this.G = new Runnable(this) {
            public final pj5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                pj5 pj5Var = this.b;
                switch (b) {
                    case 0:
                        pj5Var.A();
                        return;
                    default:
                        for (oj5 oj5Var : pj5Var.M) {
                            oj5Var.K(pj5Var.l0);
                        }
                        pj5Var.T = true;
                        pj5Var.A();
                        return;
                }
            }
        };
        this.H = new Runnable(this) {
            public final pj5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                pj5 pj5Var = this.b;
                switch (b) {
                    case 0:
                        pj5Var.A();
                        return;
                    default:
                        for (oj5 oj5Var : pj5Var.M) {
                            oj5Var.K(pj5Var.l0);
                        }
                        pj5Var.T = true;
                        pj5Var.A();
                        return;
                }
            }
        };
        this.I = ifc.q(null);
        this.g0 = j;
        this.h0 = j;
        this.l0 = Long.MIN_VALUE;
    }

    public static wp3 m(int i, int i2) {
        rid.f("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new wp3();
    }

    public static np4 r(np4 np4Var, np4 np4Var2, boolean z) {
        String b;
        int i;
        int i2;
        if (np4Var == null) {
            return np4Var2;
        }
        String str = np4Var.l;
        String str2 = np4Var2.t;
        int h = hi7.h(str2);
        if (ifc.v(h, str) == 1) {
            b = ifc.w(h, str);
            str2 = hi7.d(b);
        } else {
            b = hi7.b(str, str2);
        }
        np4Var2.o = np4Var.o;
        np4Var2.p = np4Var.p;
        np4Var2.q = np4Var.q;
        np4Var2.r = np4Var.r;
        mp4 a = np4Var2.a();
        a.a = np4Var.a;
        a.b = np4Var.b;
        a.c = kq5.q(np4Var.c);
        a.d = np4Var.d;
        a.e = np4Var.e;
        a.f = np4Var.f;
        if (z) {
            i = np4Var.i;
        } else {
            i = -1;
        }
        a.i = i;
        if (z) {
            i2 = np4Var.j;
        } else {
            i2 = -1;
        }
        a.j = i2;
        a.k = b;
        a.q = np4Var.q;
        a.o = np4Var.p;
        a.n = np4Var.o;
        a.p = np4Var.r;
        if (h == 2) {
            a.z = np4Var.A;
            a.A = np4Var.B;
            a.a(np4Var.F);
        }
        if (str2 != null) {
            a.s = hi7.n(str2);
        }
        int i3 = np4Var.N;
        if (i3 != -1 && h == 1) {
            a.M = i3;
        }
        yh7 yh7Var = np4Var.m;
        if (yh7Var != null) {
            yh7 yh7Var2 = np4Var2.m;
            if (yh7Var2 != null) {
                yh7Var = yh7Var2.b(yh7Var);
            }
            a.l = yh7Var;
        }
        return new np4(a);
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
        np4 r;
        if (!this.Y && this.b0 == null && this.T) {
            int i2 = 0;
            for (oj5 oj5Var : this.M) {
                if (oj5Var.y() == null) {
                    return;
                }
            }
            v4c v4cVar = this.Z;
            if (v4cVar != null) {
                int i3 = v4cVar.a;
                int[] iArr = new int[i3];
                this.b0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        oj5[] oj5VarArr = this.M;
                        if (i5 < oj5VarArr.length) {
                            np4 y = oj5VarArr[i5].y();
                            y.getClass();
                            np4 np4Var = this.Z.a(i4).d[0];
                            String str = y.t;
                            String str2 = np4Var.t;
                            int h = hi7.h(str);
                            if (h != 3) {
                                if (h == hi7.h(str2)) {
                                    break;
                                }
                                i5++;
                            } else {
                                if (!Objects.equals(str, str2)) {
                                    continue;
                                } else if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == np4Var.T) {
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
                    ((lj5) obj).b();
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
                np4 y2 = this.M[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (hi7.m(str3)) {
                    i9 = 2;
                } else if (!hi7.i(str3)) {
                    if (hi7.l(str3)) {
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
            u4c u4cVar = this.d.i;
            int i10 = u4cVar.a;
            this.c0 = -1;
            this.b0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.b0[i11] = i11;
            }
            u4c[] u4cVarArr = new u4c[length];
            int i12 = 0;
            while (i12 < length) {
                np4 y3 = this.M[i12].y();
                y3.getClass();
                np4 np4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    np4[] np4VarArr = new np4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        np4 np4Var3 = u4cVar.d[i13];
                        if (i8 == 1 && np4Var2 != null) {
                            np4Var3 = np4Var3.d(np4Var2);
                        }
                        if (i10 == 1) {
                            r = y3.d(np4Var3);
                        } else {
                            r = r(np4Var3, y3, true);
                        }
                        np4VarArr[i13] = r;
                    }
                    u4cVarArr[i12] = new u4c(str4, np4VarArr);
                    this.c0 = i12;
                    i = 0;
                } else {
                    np4Var2 = (i8 == 2 && hi7.i(y3.t)) ? null : null;
                    StringBuilder l = b10.l(str4, ":muxed:");
                    l.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = l.toString();
                    i = 0;
                    mp4 a = r(np4Var2, y3, false).a();
                    a.m = str4;
                    u4cVarArr[i12] = new u4c(sb, new np4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.Z = p(u4cVarArr);
            if (this.a0 == null) {
                z = 1;
            } else {
                z = i14;
            }
            kze.p(z);
            this.a0 = Collections.EMPTY_SET;
            this.U = true;
            this.c.W();
        }
    }

    @Override
    public final void B() {
        this.m0 = true;
        this.I.post(this.H);
    }

    public final void C() {
        this.s.g();
        ni5 ni5Var = this.d;
        ki0 ki0Var = ni5Var.o;
        if (ki0Var == null) {
            Uri uri = ni5Var.p;
            if (uri != null && uri.equals(ni5Var.q)) {
                ni5Var.g.i(ni5Var.p);
                return;
            }
            return;
        }
        throw ki0Var;
    }

    public final void D(u4c[] u4cVarArr, int... iArr) {
        this.Z = p(u4cVarArr);
        this.a0 = new HashSet();
        for (int i : iArr) {
            this.a0.add(this.Z.a(i));
        }
        this.c0 = 0;
        this.I.post(new na5(this.c, (byte) 13));
        this.U = true;
    }

    public final void E() {
        for (oj5 oj5Var : this.M) {
            oj5Var.G(this.i0);
        }
        this.i0 = false;
    }

    public final boolean F(long j, boolean z) {
        pi5 pi5Var;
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
                pi5Var = (pi5) arrayList.get(i);
                if (pi5Var.h == j) {
                    break;
                }
            }
        }
        pi5Var = null;
        if (this.T && !z && !arrayList.isEmpty()) {
            int length = this.M.length;
            for (int i2 = 0; i2 < length; i2++) {
                oj5 oj5Var = this.M[i2];
                if (pi5Var != null) {
                    J = oj5Var.I(pi5Var.g(i2));
                } else {
                    long f = f();
                    if (f != Long.MIN_VALUE && j >= f) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    J = oj5Var.J(j, z2);
                }
                if (J || (!this.f0[i2] && this.d0)) {
                }
            }
            return false;
        }
        this.h0 = j;
        this.k0 = false;
        arrayList.clear();
        oz6 oz6Var = this.s;
        if (oz6Var.X()) {
            if (this.T) {
                for (oj5 oj5Var2 : this.M) {
                    oj5Var2.l();
                }
            }
            oz6Var.v();
            return true;
        }
        oz6Var.d = null;
        E();
        return true;
    }

    @Override
    public final void R0(nc6 nc6Var, long j, long j2, int i) {
        yi2 yi2Var = (yi2) nc6Var;
        hc6 hc6Var = new hc6(yi2Var.a, yi2Var.b, j);
        if (i != 0) {
            v4b v4bVar = yi2Var.r;
            hc6Var.d = v4bVar.c;
            hc6Var.e = v4bVar.d;
            hc6Var.f = j2;
            hc6Var.g = v4bVar.b;
        }
        this.w.v(new ic6(hc6Var), yi2Var.c, this.b, yi2Var.d, yi2Var.e, yi2Var.f, yi2Var.h, yi2Var.n, i);
    }

    @Override
    public final void a() {
        this.I.post(this.G);
    }

    @Override
    public final void b() {
        oj5[] oj5VarArr;
        for (oj5 oj5Var : this.M) {
            oj5Var.G(true);
            rs3 rs3Var = oj5Var.h;
            if (rs3Var != null) {
                rs3Var.c(oj5Var.e);
                oj5Var.h = null;
                oj5Var.g = null;
            }
        }
    }

    @Override
    public final defpackage.lc6 c2(defpackage.nc6 r23, long r24, long r26, java.io.IOException r28, int r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pj5.c2(nc6, long, long, java.io.IOException, int):lc6");
    }

    @Override
    public final boolean e() {
        return this.s.X();
    }

    @Override
    public final y4c e0(int i, int i2) {
        pi5 pi5Var;
        Integer valueOf = Integer.valueOf(i2);
        Set set = q0;
        boolean contains = set.contains(valueOf);
        boolean z = false;
        HashSet hashSet = this.O;
        SparseIntArray sparseIntArray = this.P;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            kze.f(set.contains(Integer.valueOf(i2)));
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
            r5 = new oj5(this.e, this.h, this.n, this.K);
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
                r5.F = pi5Var.w;
            }
            r5.f = this;
            int i5 = length + 1;
            int[] copyOf = Arrays.copyOf(this.N, i5);
            this.N = copyOf;
            copyOf[length] = i;
            oj5[] oj5VarArr = this.M;
            String str = ifc.a;
            ?? copyOf2 = Arrays.copyOf(oj5VarArr, oj5VarArr.length + 1);
            copyOf2[oj5VarArr.length] = r5;
            this.M = (oj5[]) copyOf2;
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
            nj5 nj5Var = this.Q;
            if (nj5Var == null) {
                nj5 nj5Var2 = new nj5(r5, this.x ? 1 : 0);
                this.Q = nj5Var2;
                return nj5Var2;
            }
            return nj5Var;
        }
        return r5;
    }

    @Override
    public final long f() {
        if (z()) {
            return this.h0;
        }
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        return x().n;
    }

    @Override
    public final void f0(nc6 nc6Var, long j, long j2) {
        yi2 yi2Var = (yi2) nc6Var;
        this.L = null;
        if (yi2Var instanceof ji5) {
            ji5 ji5Var = (ji5) yi2Var;
            byte[] bArr = ji5Var.s;
            ni5 ni5Var = this.d;
            ni5Var.n = bArr;
            a54 a54Var = ni5Var.k;
            Uri uri = ji5Var.b.a;
            byte[] bArr2 = ji5Var.x;
            bArr2.getClass();
            uri.getClass();
            byte[] bArr3 = (byte[]) ((ts4) a54Var.b).put(uri, bArr2);
        }
        hc6 hc6Var = new hc6(yi2Var.a, yi2Var.b, j);
        v4b v4bVar = yi2Var.r;
        hc6Var.d = v4bVar.c;
        hc6Var.e = v4bVar.d;
        hc6Var.f = j2;
        hc6Var.g = v4bVar.b;
        ic6 ic6Var = new ic6(hc6Var);
        this.r.getClass();
        this.w.q(ic6Var, yi2Var.c, this.b, yi2Var.d, yi2Var.e, yi2Var.f, yi2Var.h, yi2Var.n);
        if (!this.U) {
            vc6 vc6Var = new vc6();
            vc6Var.a = this.g0;
            s(new wc6(vc6Var));
            return;
        }
        this.c.r(this);
    }

    public final void g() {
        kze.p(this.U);
        this.Z.getClass();
        this.a0.getClass();
    }

    public final boolean i(int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pj5.i(int):boolean");
    }

    public final v4c p(u4c[] u4cVarArr) {
        for (int i = 0; i < u4cVarArr.length; i++) {
            u4c u4cVar = u4cVarArr[i];
            np4[] np4VarArr = new np4[u4cVar.a];
            for (int i2 = 0; i2 < u4cVar.a; i2++) {
                np4 np4Var = u4cVar.d[i2];
                int x = this.h.x(np4Var);
                mp4 a = np4Var.a();
                a.W = x;
                np4VarArr[i2] = new np4(a);
            }
            u4cVarArr[i] = new u4c(u4cVar.b, np4VarArr);
        }
        return new v4c(u4cVarArr);
    }

    @Override
    public final boolean s(defpackage.wc6 r69) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pj5.s(wc6):boolean");
    }

    @Override
    public final long t() {
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        if (z()) {
            return this.h0;
        }
        long j = this.g0;
        pi5 x = x();
        if (!x.Y) {
            ArrayList arrayList = this.E;
            if (arrayList.size() > 1) {
                x = (pi5) b10.g(2, arrayList);
            } else {
                x = null;
            }
        }
        if (x != null) {
            j = Math.max(j, x.n);
        }
        if (this.T) {
            for (oj5 oj5Var : this.M) {
                j = Math.max(j, oj5Var.s());
            }
        }
        return j;
    }

    @Override
    public final void u(long j) {
        int size;
        oz6 oz6Var = this.s;
        if (!oz6Var.T() && !z()) {
            boolean X = oz6Var.X();
            boolean z = false;
            ni5 ni5Var = this.d;
            ArrayList arrayList = this.E;
            List list = this.F;
            if (X) {
                yi2 yi2Var = this.L;
                yi2Var.getClass();
                if (!(yi2Var instanceof pi5) || i(arrayList.size() - 1)) {
                    long j2 = this.l0;
                    if (j2 == Long.MIN_VALUE || yi2Var.h < j2) {
                        if (ni5Var.o == null) {
                            z = ni5Var.s.g(j, yi2Var, list);
                        }
                        if (!z) {
                            return;
                        }
                    }
                    oz6Var.v();
                    return;
                }
                return;
            }
            int size2 = list.size();
            while (size2 > 0 && ni5Var.c((pi5) list.get(size2 - 1)) == 2) {
                size2--;
            }
            if (size2 < list.size()) {
                v(size2);
            }
            int size3 = arrayList.size();
            if (ni5Var.o == null && ni5Var.s.length() >= 2) {
                size = ni5Var.s.k(j, list);
            } else {
                size = list.size();
            }
            int min = Math.min(size3, size);
            if (this.l0 != Long.MIN_VALUE) {
                while (min > 0 && ((pi5) arrayList.get(min - 1)).h >= this.l0) {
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
        kze.p(!this.s.X());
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
        pi5 pi5Var = (pi5) arrayList.get(i);
        ifc.Y(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.M.length; i2++) {
            this.M[i2].o(pi5Var.g(i2));
        }
        if (arrayList.isEmpty()) {
            this.h0 = Math.max(this.g0, pi5Var.h);
        } else {
            ((pi5) nte.b(arrayList)).a0 = true;
        }
        this.k0 = false;
        this.w.C(pi5Var.h, this.R, j);
    }

    @Override
    public final void w(nc6 nc6Var, long j, long j2, boolean z) {
        yi2 yi2Var = (yi2) nc6Var;
        this.L = null;
        hc6 hc6Var = new hc6(yi2Var.a, yi2Var.b, j);
        v4b v4bVar = yi2Var.r;
        hc6Var.d = v4bVar.c;
        hc6Var.e = v4bVar.d;
        hc6Var.f = j2;
        hc6Var.g = v4bVar.b;
        ic6 ic6Var = new ic6(hc6Var);
        this.r.getClass();
        this.w.o(ic6Var, yi2Var.c, this.b, yi2Var.d, yi2Var.e, yi2Var.f, yi2Var.h, yi2Var.n);
        if (!z) {
            if (z() || this.V == 0) {
                E();
            }
            if (this.V > 0) {
                this.c.r(this);
            }
        }
    }

    public final pi5 x() {
        return (pi5) b10.g(1, this.E);
    }

    public final boolean z() {
        if (this.h0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    @Override
    public final void m0(s1a s1aVar) {
    }
}
