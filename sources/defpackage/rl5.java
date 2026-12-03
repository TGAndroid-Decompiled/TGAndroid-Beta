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
public final class rl5 implements me6, qe6, vda, ha4, hy9 {
    public static final Set q0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList E;
    public final List F;
    public final ol5 G;
    public final ol5 H;
    public final Handler I;
    public final ArrayList J;
    public final Map K;
    public hj2 L;
    public ql5[] M;
    public int[] N;
    public final HashSet O;
    public final SparseIntArray P;
    public pl5 Q;
    public int R;
    public int S;
    public boolean T;
    public boolean U;
    public int V;
    public er4 W;
    public er4 X;
    public boolean Y;
    public s7c Z;
    public final String a;
    public Set a0;
    public final byte b;
    public int[] b0;
    public final do4 c;
    public int c0;
    public final ok5 d;
    public boolean d0;
    public final p17 e;
    public boolean[] e0;
    public final er4 f;
    public boolean[] f0;
    public long g0;
    public final rt3 h;
    public long h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final ot3 n;
    public long n0;
    public jt3 o0;
    public rk5 p0;
    public final qdf r;
    public final p17 s;
    public final xp w;
    public final boolean x;
    public final ey y;

    public rl5(String str, int i, do4 do4Var, ok5 ok5Var, Map map, p17 p17Var, long j, er4 er4Var, rt3 rt3Var, ot3 ot3Var, qdf qdfVar, xp xpVar, int i2, bf9 bf9Var) {
        p17 p17Var2;
        this.a = str;
        this.b = i;
        this.c = do4Var;
        this.d = ok5Var;
        this.K = map;
        this.e = p17Var;
        this.f = er4Var;
        this.h = rt3Var;
        this.n = ot3Var;
        this.r = qdfVar;
        this.w = xpVar;
        this.x = i2;
        if (bf9Var != null) {
            p17Var2 = new p17(bf9Var, (byte) 5);
        } else {
            p17Var2 = new p17("Loader:HlsSampleStreamWrapper");
        }
        this.s = p17Var2;
        ey eyVar = new ey();
        eyVar.c = null;
        eyVar.b = false;
        eyVar.d = null;
        this.y = eyVar;
        this.N = new int[0];
        Set set = q0;
        this.O = new HashSet(set.size());
        this.P = new SparseIntArray(set.size());
        this.M = new ql5[0];
        this.f0 = new boolean[0];
        this.e0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.E = arrayList;
        this.F = DesugarCollections.unmodifiableList(arrayList);
        this.J = new ArrayList();
        this.G = new Runnable(this) {
            public final rl5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                rl5 rl5Var = this.b;
                switch (b) {
                    case 0:
                        rl5Var.A();
                        return;
                    default:
                        for (ql5 ql5Var : rl5Var.M) {
                            ql5Var.K(rl5Var.l0);
                        }
                        rl5Var.T = true;
                        rl5Var.A();
                        return;
                }
            }
        };
        this.H = new Runnable(this) {
            public final rl5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                rl5 rl5Var = this.b;
                switch (b) {
                    case 0:
                        rl5Var.A();
                        return;
                    default:
                        for (ql5 ql5Var : rl5Var.M) {
                            ql5Var.K(rl5Var.l0);
                        }
                        rl5Var.T = true;
                        rl5Var.A();
                        return;
                }
            }
        };
        this.I = hic.q(null);
        this.g0 = j;
        this.h0 = j;
        this.l0 = Long.MIN_VALUE;
    }

    public static rq3 m(int i, int i2) {
        amd.f("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new rq3();
    }

    public static er4 t(er4 er4Var, er4 er4Var2, boolean z) {
        String b;
        int i;
        int i2;
        if (er4Var == null) {
            return er4Var2;
        }
        String str = er4Var.l;
        String str2 = er4Var2.t;
        int h = jk7.h(str2);
        if (hic.v(h, str) == 1) {
            b = hic.w(h, str);
            str2 = jk7.d(b);
        } else {
            b = jk7.b(str, str2);
        }
        er4Var2.o = er4Var.o;
        er4Var2.p = er4Var.p;
        er4Var2.q = er4Var.q;
        er4Var2.r = er4Var.r;
        dr4 a = er4Var2.a();
        a.a = er4Var.a;
        a.b = er4Var.b;
        a.c = ks5.q(er4Var.c);
        a.d = er4Var.d;
        a.e = er4Var.e;
        a.f = er4Var.f;
        if (z) {
            i = er4Var.i;
        } else {
            i = -1;
        }
        a.i = i;
        if (z) {
            i2 = er4Var.j;
        } else {
            i2 = -1;
        }
        a.j = i2;
        a.k = b;
        a.q = er4Var.q;
        a.o = er4Var.p;
        a.n = er4Var.o;
        a.p = er4Var.r;
        if (h == 2) {
            a.z = er4Var.A;
            a.A = er4Var.B;
            a.a(er4Var.F);
        }
        if (str2 != null) {
            a.s = jk7.n(str2);
        }
        int i3 = er4Var.N;
        if (i3 != -1 && h == 1) {
            a.M = i3;
        }
        ak7 ak7Var = er4Var.m;
        if (ak7Var != null) {
            ak7 ak7Var2 = er4Var2.m;
            if (ak7Var2 != null) {
                ak7Var = ak7Var2.b(ak7Var);
            }
            a.l = ak7Var;
        }
        return new er4(a);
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
        er4 t;
        if (!this.Y && this.b0 == null && this.T) {
            int i2 = 0;
            for (ql5 ql5Var : this.M) {
                if (ql5Var.y() == null) {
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
                        ql5[] ql5VarArr = this.M;
                        if (i5 < ql5VarArr.length) {
                            er4 y = ql5VarArr[i5].y();
                            y.getClass();
                            er4 er4Var = this.Z.a(i4).d[0];
                            String str = y.t;
                            String str2 = er4Var.t;
                            int h = jk7.h(str);
                            if (h != 3) {
                                if (h == jk7.h(str2)) {
                                    break;
                                }
                                i5++;
                            } else {
                                if (!Objects.equals(str, str2)) {
                                    continue;
                                } else if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == er4Var.T) {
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
                    ((nl5) obj).b();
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
                er4 y2 = this.M[i6].y();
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
                er4 y3 = this.M[i12].y();
                y3.getClass();
                er4 er4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    er4[] er4VarArr = new er4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        er4 er4Var3 = r7cVar.d[i13];
                        if (i8 == 1 && er4Var2 != null) {
                            er4Var3 = er4Var3.d(er4Var2);
                        }
                        if (i10 == 1) {
                            t = y3.d(er4Var3);
                        } else {
                            t = t(er4Var3, y3, true);
                        }
                        er4VarArr[i13] = t;
                    }
                    r7cVarArr[i12] = new r7c(str4, er4VarArr);
                    this.c0 = i12;
                    i = 0;
                } else {
                    er4Var2 = (i8 == 2 && jk7.i(y3.t)) ? null : null;
                    StringBuilder l = a10.l(str4, ":muxed:");
                    l.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = l.toString();
                    i = 0;
                    dr4 a = t(er4Var2, y3, false).a();
                    a.m = str4;
                    r7cVarArr[i12] = new r7c(sb, new er4(a));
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
        ok5 ok5Var = this.d;
        ii0 ii0Var = ok5Var.o;
        if (ii0Var == null) {
            Uri uri = ok5Var.p;
            if (uri != null && uri.equals(ok5Var.q)) {
                ok5Var.g.i(ok5Var.p);
                return;
            }
            return;
        }
        throw ii0Var;
    }

    public final void D(r7c[] r7cVarArr, int... iArr) {
        this.Z = p(r7cVarArr);
        this.a0 = new HashSet();
        for (int i : iArr) {
            this.a0.add(this.Z.a(i));
        }
        this.c0 = 0;
        this.I.post(new sc5(this.c, (byte) 12));
        this.U = true;
    }

    public final void E() {
        for (ql5 ql5Var : this.M) {
            ql5Var.G(this.i0);
        }
        this.i0 = false;
    }

    public final boolean F(long j, boolean z) {
        rk5 rk5Var;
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
                rk5Var = (rk5) arrayList.get(i);
                if (rk5Var.h == j) {
                    break;
                }
            }
        }
        rk5Var = null;
        if (this.T && !z && !arrayList.isEmpty()) {
            int length = this.M.length;
            for (int i2 = 0; i2 < length; i2++) {
                ql5 ql5Var = this.M[i2];
                if (rk5Var != null) {
                    J = ql5Var.I(rk5Var.g(i2));
                } else {
                    long e = e();
                    if (e != Long.MIN_VALUE && j >= e) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    J = ql5Var.J(j, z2);
                }
                if (J || (!this.f0[i2] && this.d0)) {
                }
            }
            return false;
        }
        this.h0 = j;
        this.k0 = false;
        arrayList.clear();
        p17 p17Var = this.s;
        if (p17Var.Z()) {
            if (this.T) {
                for (ql5 ql5Var2 : this.M) {
                    ql5Var2.l();
                }
            }
            p17Var.w();
            return true;
        }
        p17Var.d = null;
        E();
        return true;
    }

    @Override
    public final void R0(pe6 pe6Var, long j, long j2, int i) {
        hj2 hj2Var = (hj2) pe6Var;
        je6 je6Var = new je6(hj2Var.a, hj2Var.b, j);
        if (i != 0) {
            u7b u7bVar = hj2Var.r;
            je6Var.d = u7bVar.c;
            je6Var.e = u7bVar.d;
            je6Var.f = j2;
            je6Var.g = u7bVar.b;
        }
        this.w.v(new ke6(je6Var), hj2Var.c, this.b, hj2Var.d, hj2Var.e, hj2Var.f, hj2Var.h, hj2Var.n, i);
    }

    @Override
    public final void a() {
        this.I.post(this.G);
    }

    @Override
    public final void b() {
        ql5[] ql5VarArr;
        for (ql5 ql5Var : this.M) {
            ql5Var.G(true);
            lt3 lt3Var = ql5Var.h;
            if (lt3Var != null) {
                lt3Var.c(ql5Var.e);
                ql5Var.h = null;
                ql5Var.g = null;
            }
        }
    }

    @Override
    public final defpackage.ne6 c2(defpackage.pe6 r23, long r24, long r26, java.io.IOException r28, int r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl5.c2(pe6, long, long, java.io.IOException, int):ne6");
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
        rk5 rk5Var;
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
            r5 = new ql5(this.e, this.h, this.n, this.K);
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
                r5.F = rk5Var.w;
            }
            r5.f = this;
            int i5 = length + 1;
            int[] copyOf = Arrays.copyOf(this.N, i5);
            this.N = copyOf;
            copyOf[length] = i;
            ql5[] ql5VarArr = this.M;
            String str = hic.a;
            ?? copyOf2 = Arrays.copyOf(ql5VarArr, ql5VarArr.length + 1);
            copyOf2[ql5VarArr.length] = r5;
            this.M = (ql5[]) copyOf2;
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
            pl5 pl5Var = this.Q;
            if (pl5Var == null) {
                pl5 pl5Var2 = new pl5(r5, this.x ? 1 : 0);
                this.Q = pl5Var2;
                return pl5Var2;
            }
            return pl5Var;
        }
        return r5;
    }

    @Override
    public final boolean f() {
        return this.s.Z();
    }

    @Override
    public final void f0(pe6 pe6Var, long j, long j2) {
        hj2 hj2Var = (hj2) pe6Var;
        this.L = null;
        if (hj2Var instanceof kk5) {
            kk5 kk5Var = (kk5) hj2Var;
            byte[] bArr = kk5Var.s;
            ok5 ok5Var = this.d;
            ok5Var.n = bArr;
            gj4 gj4Var = ok5Var.k;
            Uri uri = kk5Var.b.a;
            byte[] bArr2 = kk5Var.x;
            bArr2.getClass();
            uri.getClass();
            byte[] bArr3 = (byte[]) ((ku4) gj4Var.b).put(uri, bArr2);
        }
        je6 je6Var = new je6(hj2Var.a, hj2Var.b, j);
        u7b u7bVar = hj2Var.r;
        je6Var.d = u7bVar.c;
        je6Var.e = u7bVar.d;
        je6Var.f = j2;
        je6Var.g = u7bVar.b;
        ke6 ke6Var = new ke6(je6Var);
        this.r.getClass();
        this.w.q(ke6Var, hj2Var.c, this.b, hj2Var.d, hj2Var.e, hj2Var.f, hj2Var.h, hj2Var.n);
        if (!this.U) {
            xe6 xe6Var = new xe6();
            xe6Var.a = this.g0;
            r(new ye6(xe6Var));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl5.i(int):boolean");
    }

    public final s7c p(r7c[] r7cVarArr) {
        for (int i = 0; i < r7cVarArr.length; i++) {
            r7c r7cVar = r7cVarArr[i];
            er4[] er4VarArr = new er4[r7cVar.a];
            for (int i2 = 0; i2 < r7cVar.a; i2++) {
                er4 er4Var = r7cVar.d[i2];
                int x = this.h.x(er4Var);
                dr4 a = er4Var.a();
                a.W = x;
                er4VarArr[i2] = new er4(a);
            }
            r7cVarArr[i] = new r7c(r7cVar.b, er4VarArr);
        }
        return new s7c(r7cVarArr);
    }

    @Override
    public final boolean r(defpackage.ye6 r69) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl5.r(ye6):boolean");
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
        rk5 x = x();
        if (!x.Y) {
            ArrayList arrayList = this.E;
            if (arrayList.size() > 1) {
                x = (rk5) a10.g(2, arrayList);
            } else {
                x = null;
            }
        }
        if (x != null) {
            j = Math.max(j, x.n);
        }
        if (this.T) {
            for (ql5 ql5Var : this.M) {
                j = Math.max(j, ql5Var.s());
            }
        }
        return j;
    }

    @Override
    public final void u(long j) {
        int size;
        p17 p17Var = this.s;
        if (!p17Var.V() && !z()) {
            boolean Z = p17Var.Z();
            boolean z = false;
            ok5 ok5Var = this.d;
            ArrayList arrayList = this.E;
            List list = this.F;
            if (Z) {
                hj2 hj2Var = this.L;
                hj2Var.getClass();
                if (!(hj2Var instanceof rk5) || i(arrayList.size() - 1)) {
                    long j2 = this.l0;
                    if (j2 == Long.MIN_VALUE || hj2Var.h < j2) {
                        if (ok5Var.o == null) {
                            z = ok5Var.s.g(j, hj2Var, list);
                        }
                        if (!z) {
                            return;
                        }
                    }
                    p17Var.w();
                    return;
                }
                return;
            }
            int size2 = list.size();
            while (size2 > 0 && ok5Var.c((rk5) list.get(size2 - 1)) == 2) {
                size2--;
            }
            if (size2 < list.size()) {
                v(size2);
            }
            int size3 = arrayList.size();
            if (ok5Var.o == null && ok5Var.s.length() >= 2) {
                size = ok5Var.s.k(j, list);
            } else {
                size = list.size();
            }
            int min = Math.min(size3, size);
            if (this.l0 != Long.MIN_VALUE) {
                while (min > 0 && ((rk5) arrayList.get(min - 1)).h >= this.l0) {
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
        rk5 rk5Var = (rk5) arrayList.get(i);
        hic.Y(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.M.length; i2++) {
            this.M[i2].o(rk5Var.g(i2));
        }
        if (arrayList.isEmpty()) {
            this.h0 = Math.max(this.g0, rk5Var.h);
        } else {
            ((rk5) xwe.b(arrayList)).a0 = true;
        }
        this.k0 = false;
        this.w.B(rk5Var.h, this.R, j);
    }

    @Override
    public final void w(pe6 pe6Var, long j, long j2, boolean z) {
        hj2 hj2Var = (hj2) pe6Var;
        this.L = null;
        je6 je6Var = new je6(hj2Var.a, hj2Var.b, j);
        u7b u7bVar = hj2Var.r;
        je6Var.d = u7bVar.c;
        je6Var.e = u7bVar.d;
        je6Var.f = j2;
        je6Var.g = u7bVar.b;
        ke6 ke6Var = new ke6(je6Var);
        this.r.getClass();
        this.w.o(ke6Var, hj2Var.c, this.b, hj2Var.d, hj2Var.e, hj2Var.f, hj2Var.h, hj2Var.n);
        if (!z) {
            if (z() || this.V == 0) {
                E();
            }
            if (this.V > 0) {
                this.c.t(this);
            }
        }
    }

    public final rk5 x() {
        return (rk5) a10.g(1, this.E);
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
