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
public final class hn5 implements fg6, jg6, aga, na4, l0a {
    public static final Set q0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList E;
    public final List F;
    public final en5 G;
    public final en5 H;
    public final Handler I;
    public final ArrayList J;
    public final Map K;
    public pj2 L;
    public gn5[] M;
    public int[] N;
    public final HashSet O;
    public final SparseIntArray P;
    public fn5 Q;
    public int R;
    public int S;
    public boolean T;
    public boolean U;
    public int V;
    public sr4 W;
    public sr4 X;
    public boolean Y;
    public aac Z;
    public final String a;
    public Set a0;
    public final byte b;
    public int[] b0;
    public final dd3 c;
    public int c0;
    public final fm5 d;
    public boolean d0;
    public final x27 e;
    public boolean[] e0;
    public final sr4 f;
    public boolean[] f0;
    public long g0;
    public final yt3 h;
    public long h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final vt3 n;
    public long n0;
    public qt3 o0;
    public hm5 p0;
    public final wff r;
    public final x27 s;
    public final jq w;
    public final boolean x;
    public final ny y;

    public hn5(String str, int i, dd3 dd3Var, fm5 fm5Var, Map map, x27 x27Var, long j, sr4 sr4Var, yt3 yt3Var, vt3 vt3Var, wff wffVar, jq jqVar, int i2, lh9 lh9Var) {
        x27 x27Var2;
        this.a = str;
        this.b = i;
        this.c = dd3Var;
        this.d = fm5Var;
        this.K = map;
        this.e = x27Var;
        this.f = sr4Var;
        this.h = yt3Var;
        this.n = vt3Var;
        this.r = wffVar;
        this.w = jqVar;
        this.x = i2;
        if (lh9Var != null) {
            x27Var2 = new x27(lh9Var, (byte) 5);
        } else {
            x27Var2 = new x27("Loader:HlsSampleStreamWrapper");
        }
        this.s = x27Var2;
        ny nyVar = new ny();
        nyVar.c = null;
        nyVar.b = false;
        nyVar.d = null;
        this.y = nyVar;
        this.N = new int[0];
        Set set = q0;
        this.O = new HashSet(set.size());
        this.P = new SparseIntArray(set.size());
        this.M = new gn5[0];
        this.f0 = new boolean[0];
        this.e0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.E = arrayList;
        this.F = DesugarCollections.unmodifiableList(arrayList);
        this.J = new ArrayList();
        this.G = new Runnable(this) {
            public final hn5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                hn5 hn5Var = this.b;
                switch (b) {
                    case 0:
                        hn5Var.A();
                        return;
                    default:
                        for (gn5 gn5Var : hn5Var.M) {
                            gn5Var.K(hn5Var.l0);
                        }
                        hn5Var.T = true;
                        hn5Var.A();
                        return;
                }
            }
        };
        this.H = new Runnable(this) {
            public final hn5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                hn5 hn5Var = this.b;
                switch (b) {
                    case 0:
                        hn5Var.A();
                        return;
                    default:
                        for (gn5 gn5Var : hn5Var.M) {
                            gn5Var.K(hn5Var.l0);
                        }
                        hn5Var.T = true;
                        hn5Var.A();
                        return;
                }
            }
        };
        this.I = nkc.q(null);
        this.g0 = j;
        this.h0 = j;
        this.l0 = Long.MIN_VALUE;
    }

    public static yq3 n(int i, int i2) {
        hod.f("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new yq3();
    }

    public static sr4 v(sr4 sr4Var, sr4 sr4Var2, boolean z) {
        String b;
        int i;
        int i2;
        if (sr4Var == null) {
            return sr4Var2;
        }
        String str = sr4Var.l;
        String str2 = sr4Var2.t;
        int h = tl7.h(str2);
        if (nkc.v(h, str) == 1) {
            b = nkc.w(h, str);
            str2 = tl7.d(b);
        } else {
            b = tl7.b(str, str2);
        }
        sr4Var2.o = sr4Var.o;
        sr4Var2.p = sr4Var.p;
        sr4Var2.q = sr4Var.q;
        sr4Var2.r = sr4Var.r;
        rr4 a = sr4Var2.a();
        a.a = sr4Var.a;
        a.b = sr4Var.b;
        a.c = bu5.q(sr4Var.c);
        a.d = sr4Var.d;
        a.e = sr4Var.e;
        a.f = sr4Var.f;
        if (z) {
            i = sr4Var.i;
        } else {
            i = -1;
        }
        a.i = i;
        if (z) {
            i2 = sr4Var.j;
        } else {
            i2 = -1;
        }
        a.j = i2;
        a.k = b;
        a.q = sr4Var.q;
        a.o = sr4Var.p;
        a.n = sr4Var.o;
        a.p = sr4Var.r;
        if (h == 2) {
            a.z = sr4Var.A;
            a.A = sr4Var.B;
            a.a(sr4Var.F);
        }
        if (str2 != null) {
            a.s = tl7.n(str2);
        }
        int i3 = sr4Var.N;
        if (i3 != -1 && h == 1) {
            a.M = i3;
        }
        kl7 kl7Var = sr4Var.m;
        if (kl7Var != null) {
            kl7 kl7Var2 = sr4Var2.m;
            if (kl7Var2 != null) {
                kl7Var = kl7Var2.b(kl7Var);
            }
            a.l = kl7Var;
        }
        return new sr4(a);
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
        sr4 v;
        if (!this.Y && this.b0 == null && this.T) {
            int i2 = 0;
            for (gn5 gn5Var : this.M) {
                if (gn5Var.y() == null) {
                    return;
                }
            }
            aac aacVar = this.Z;
            if (aacVar != null) {
                int i3 = aacVar.a;
                int[] iArr = new int[i3];
                this.b0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        gn5[] gn5VarArr = this.M;
                        if (i5 < gn5VarArr.length) {
                            sr4 y = gn5VarArr[i5].y();
                            y.getClass();
                            sr4 sr4Var = this.Z.a(i4).d[0];
                            String str = y.t;
                            String str2 = sr4Var.t;
                            int h = tl7.h(str);
                            if (h != 3) {
                                if (h == tl7.h(str2)) {
                                    break;
                                }
                                i5++;
                            } else {
                                if (!Objects.equals(str, str2)) {
                                    continue;
                                } else if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == sr4Var.T) {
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
                    ((dn5) obj).b();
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
                sr4 y2 = this.M[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (tl7.m(str3)) {
                    i9 = 2;
                } else if (!tl7.i(str3)) {
                    if (tl7.l(str3)) {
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
            z9c z9cVar = this.d.i;
            int i10 = z9cVar.a;
            this.c0 = -1;
            this.b0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.b0[i11] = i11;
            }
            z9c[] z9cVarArr = new z9c[length];
            int i12 = 0;
            while (i12 < length) {
                sr4 y3 = this.M[i12].y();
                y3.getClass();
                sr4 sr4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    sr4[] sr4VarArr = new sr4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        sr4 sr4Var3 = z9cVar.d[i13];
                        if (i8 == 1 && sr4Var2 != null) {
                            sr4Var3 = sr4Var3.d(sr4Var2);
                        }
                        if (i10 == 1) {
                            v = y3.d(sr4Var3);
                        } else {
                            v = v(sr4Var3, y3, true);
                        }
                        sr4VarArr[i13] = v;
                    }
                    z9cVarArr[i12] = new z9c(str4, sr4VarArr);
                    this.c0 = i12;
                    i = 0;
                } else {
                    sr4Var2 = (i8 == 2 && tl7.i(y3.t)) ? null : null;
                    StringBuilder l = j10.l(str4, ":muxed:");
                    l.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = l.toString();
                    i = 0;
                    rr4 a = v(sr4Var2, y3, false).a();
                    a.m = str4;
                    z9cVarArr[i12] = new z9c(sb, new sr4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.Z = r(z9cVarArr);
            if (this.a0 == null) {
                z = 1;
            } else {
                z = i14;
            }
            g5f.p(z);
            this.a0 = Collections.EMPTY_SET;
            this.U = true;
            this.c.u();
        }
    }

    @Override
    public final void B() {
        this.m0 = true;
        this.I.post(this.H);
    }

    public final void C() {
        this.s.f();
        fm5 fm5Var = this.d;
        ti0 ti0Var = fm5Var.o;
        if (ti0Var == null) {
            Uri uri = fm5Var.p;
            if (uri != null && uri.equals(fm5Var.q)) {
                fm5Var.g.j(fm5Var.p);
                return;
            }
            return;
        }
        throw ti0Var;
    }

    public final void D(z9c[] z9cVarArr, int... iArr) {
        this.Z = r(z9cVarArr);
        this.a0 = new HashSet();
        for (int i : iArr) {
            this.a0.add(this.Z.a(i));
        }
        this.c0 = 0;
        this.I.post(new cb5(this.c, (byte) 14));
        this.U = true;
    }

    public final void E() {
        for (gn5 gn5Var : this.M) {
            gn5Var.G(this.i0);
        }
        this.i0 = false;
    }

    public final boolean F(long j, boolean z) {
        hm5 hm5Var;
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
                hm5Var = (hm5) arrayList.get(i);
                if (hm5Var.h == j) {
                    break;
                }
            }
        }
        hm5Var = null;
        if (this.T && !z && !arrayList.isEmpty()) {
            int length = this.M.length;
            for (int i2 = 0; i2 < length; i2++) {
                gn5 gn5Var = this.M[i2];
                if (hm5Var != null) {
                    J = gn5Var.I(hm5Var.g(i2));
                } else {
                    long e = e();
                    if (e != Long.MIN_VALUE && j >= e) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    J = gn5Var.J(j, z2);
                }
                if (J || (!this.f0[i2] && this.d0)) {
                }
            }
            return false;
        }
        this.h0 = j;
        this.k0 = false;
        arrayList.clear();
        x27 x27Var = this.s;
        if (x27Var.Y()) {
            if (this.T) {
                for (gn5 gn5Var2 : this.M) {
                    gn5Var2.l();
                }
            }
            x27Var.v();
            return true;
        }
        x27Var.d = null;
        E();
        return true;
    }

    @Override
    public final void J0(ig6 ig6Var, long j, long j2, int i) {
        pj2 pj2Var = (pj2) ig6Var;
        cg6 cg6Var = new cg6(pj2Var.a, pj2Var.b, j);
        if (i != 0) {
            hab habVar = pj2Var.r;
            cg6Var.d = habVar.c;
            cg6Var.e = habVar.d;
            cg6Var.f = j2;
            cg6Var.g = habVar.b;
        }
        this.w.u(new dg6(cg6Var), pj2Var.c, this.b, pj2Var.d, pj2Var.e, pj2Var.f, pj2Var.h, pj2Var.n, i);
    }

    @Override
    public final void a() {
        this.I.post(this.G);
    }

    @Override
    public final void b() {
        gn5[] gn5VarArr;
        for (gn5 gn5Var : this.M) {
            gn5Var.G(true);
            st3 st3Var = gn5Var.h;
            if (st3Var != null) {
                st3Var.c(gn5Var.e);
                gn5Var.h = null;
                gn5Var.g = null;
            }
        }
    }

    @Override
    public final defpackage.gg6 c2(defpackage.ig6 r23, long r24, long r26, java.io.IOException r28, int r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hn5.c2(ig6, long, long, java.io.IOException, int):gg6");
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
    public final void e0(ig6 ig6Var, long j, long j2) {
        pj2 pj2Var = (pj2) ig6Var;
        this.L = null;
        if (pj2Var instanceof bm5) {
            bm5 bm5Var = (bm5) pj2Var;
            byte[] bArr = bm5Var.s;
            fm5 fm5Var = this.d;
            fm5Var.n = bArr;
            av4 av4Var = fm5Var.k;
            Uri uri = bm5Var.b.a;
            byte[] bArr2 = bm5Var.x;
            bArr2.getClass();
            uri.getClass();
            byte[] bArr3 = (byte[]) ((zu4) av4Var.a).put(uri, bArr2);
        }
        cg6 cg6Var = new cg6(pj2Var.a, pj2Var.b, j);
        hab habVar = pj2Var.r;
        cg6Var.d = habVar.c;
        cg6Var.e = habVar.d;
        cg6Var.f = j2;
        cg6Var.g = habVar.b;
        dg6 dg6Var = new dg6(cg6Var);
        this.r.getClass();
        this.w.q(dg6Var, pj2Var.c, this.b, pj2Var.d, pj2Var.e, pj2Var.f, pj2Var.h, pj2Var.n);
        if (!this.U) {
            qg6 qg6Var = new qg6();
            qg6Var.a = this.g0;
            s(new rg6(qg6Var));
            return;
        }
        this.c.f(this);
    }

    public final void f() {
        g5f.p(this.U);
        this.Z.getClass();
        this.a0.getClass();
    }

    @Override
    public final boolean g() {
        return this.s.Y();
    }

    @Override
    public final void h(ig6 ig6Var, long j, long j2, boolean z) {
        pj2 pj2Var = (pj2) ig6Var;
        this.L = null;
        cg6 cg6Var = new cg6(pj2Var.a, pj2Var.b, j);
        hab habVar = pj2Var.r;
        cg6Var.d = habVar.c;
        cg6Var.e = habVar.d;
        cg6Var.f = j2;
        cg6Var.g = habVar.b;
        dg6 dg6Var = new dg6(cg6Var);
        this.r.getClass();
        this.w.o(dg6Var, pj2Var.c, this.b, pj2Var.d, pj2Var.e, pj2Var.f, pj2Var.h, pj2Var.n);
        if (!z) {
            if (z() || this.V == 0) {
                E();
            }
            if (this.V > 0) {
                this.c.f(this);
            }
        }
    }

    public final boolean j(int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hn5.j(int):boolean");
    }

    @Override
    public final dac o0(int i, int i2) {
        hm5 hm5Var;
        Integer valueOf = Integer.valueOf(i2);
        Set set = q0;
        boolean contains = set.contains(valueOf);
        boolean z = false;
        HashSet hashSet = this.O;
        SparseIntArray sparseIntArray = this.P;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            g5f.f(set.contains(Integer.valueOf(i2)));
            int i3 = sparseIntArray.get(i2, -1);
            if (i3 != -1) {
                if (hashSet.add(Integer.valueOf(i2))) {
                    this.N[i3] = i;
                }
                r5 = this.N[i3] == i ? this.M[i3] : n(i, i2);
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
                return n(i, i2);
            }
            int length = this.M.length;
            if (i2 == 1 || i2 == 2) {
                z = true;
            }
            r5 = new gn5(this.e, this.h, this.n, this.K);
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
                r5.F = hm5Var.w;
            }
            r5.f = this;
            int i5 = length + 1;
            int[] copyOf = Arrays.copyOf(this.N, i5);
            this.N = copyOf;
            copyOf[length] = i;
            gn5[] gn5VarArr = this.M;
            String str = nkc.a;
            ?? copyOf2 = Arrays.copyOf(gn5VarArr, gn5VarArr.length + 1);
            copyOf2[gn5VarArr.length] = r5;
            this.M = (gn5[]) copyOf2;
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
            fn5 fn5Var = this.Q;
            if (fn5Var == null) {
                fn5 fn5Var2 = new fn5(r5, this.x ? 1 : 0);
                this.Q = fn5Var2;
                return fn5Var2;
            }
            return fn5Var;
        }
        return r5;
    }

    public final aac r(z9c[] z9cVarArr) {
        for (int i = 0; i < z9cVarArr.length; i++) {
            z9c z9cVar = z9cVarArr[i];
            sr4[] sr4VarArr = new sr4[z9cVar.a];
            for (int i2 = 0; i2 < z9cVar.a; i2++) {
                sr4 sr4Var = z9cVar.d[i2];
                int x = this.h.x(sr4Var);
                rr4 a = sr4Var.a();
                a.W = x;
                sr4VarArr[i2] = new sr4(a);
            }
            z9cVarArr[i] = new z9c(z9cVar.b, sr4VarArr);
        }
        return new aac(z9cVarArr);
    }

    @Override
    public final boolean s(defpackage.rg6 r69) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hn5.s(rg6):boolean");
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
        hm5 x = x();
        if (!x.Y) {
            ArrayList arrayList = this.E;
            if (arrayList.size() > 1) {
                x = (hm5) j10.g(2, arrayList);
            } else {
                x = null;
            }
        }
        if (x != null) {
            j = Math.max(j, x.n);
        }
        if (this.T) {
            for (gn5 gn5Var : this.M) {
                j = Math.max(j, gn5Var.s());
            }
        }
        return j;
    }

    @Override
    public final void u(long j) {
        int size;
        x27 x27Var = this.s;
        if (!x27Var.U() && !z()) {
            boolean Y = x27Var.Y();
            boolean z = false;
            fm5 fm5Var = this.d;
            ArrayList arrayList = this.E;
            List list = this.F;
            if (Y) {
                pj2 pj2Var = this.L;
                pj2Var.getClass();
                if (!(pj2Var instanceof hm5) || j(arrayList.size() - 1)) {
                    long j2 = this.l0;
                    if (j2 == Long.MIN_VALUE || pj2Var.h < j2) {
                        if (fm5Var.o == null) {
                            z = fm5Var.s.g(j, pj2Var, list);
                        }
                        if (!z) {
                            return;
                        }
                    }
                    x27Var.v();
                    return;
                }
                return;
            }
            int size2 = list.size();
            while (size2 > 0 && fm5Var.c((hm5) list.get(size2 - 1)) == 2) {
                size2--;
            }
            if (size2 < list.size()) {
                w(size2);
            }
            int size3 = arrayList.size();
            if (fm5Var.o == null && fm5Var.s.length() >= 2) {
                size = fm5Var.s.k(j, list);
            } else {
                size = list.size();
            }
            int min = Math.min(size3, size);
            if (this.l0 != Long.MIN_VALUE) {
                while (min > 0 && ((hm5) arrayList.get(min - 1)).h >= this.l0) {
                    min--;
                    z = true;
                }
            }
            if (min < arrayList.size()) {
                w(min);
            }
            if (z) {
                this.h0 = -9223372036854775807L;
                this.k0 = true;
            }
        }
    }

    public final void w(int i) {
        ArrayList arrayList;
        g5f.p(!this.s.Y());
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
        long j = x().n;
        hm5 hm5Var = (hm5) arrayList.get(i);
        nkc.Y(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.M.length; i2++) {
            this.M[i2].o(hm5Var.g(i2));
        }
        if (arrayList.isEmpty()) {
            this.h0 = Math.max(this.g0, hm5Var.h);
        } else {
            ((hm5) eze.b(arrayList)).a0 = true;
        }
        this.k0 = false;
        this.w.B(hm5Var.h, this.R, j);
    }

    public final hm5 x() {
        return (hm5) j10.g(1, this.E);
    }

    public final boolean z() {
        if (this.h0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    @Override
    public final void Q0(q6a q6aVar) {
    }
}
