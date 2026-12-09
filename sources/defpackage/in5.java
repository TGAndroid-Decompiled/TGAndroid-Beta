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
public final class in5 implements gg6, kg6, iga, oa4, u0a {
    public static final Set q0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList E;
    public final List F;
    public final fn5 G;
    public final fn5 H;
    public final Handler I;
    public final ArrayList J;
    public final Map K;
    public pj2 L;
    public hn5[] M;
    public int[] N;
    public final HashSet O;
    public final SparseIntArray P;
    public gn5 Q;
    public int R;
    public int S;
    public boolean T;
    public boolean U;
    public int V;
    public ur4 W;
    public ur4 X;
    public boolean Y;
    public gac Z;
    public final String a;
    public Set a0;
    public final byte b;
    public int[] b0;
    public final wr3 c;
    public int c0;
    public final gm5 d;
    public boolean d0;
    public final j37 e;
    public boolean[] e0;
    public final ur4 f;
    public boolean[] f0;
    public long g0;
    public final au3 h;
    public long h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final xt3 n;
    public long n0;
    public st3 o0;
    public im5 p0;
    public final egf r;
    public final j37 s;
    public final jq w;
    public final boolean x;
    public final oy y;

    public in5(String str, int i, wr3 wr3Var, gm5 gm5Var, Map map, j37 j37Var, long j, ur4 ur4Var, au3 au3Var, xt3 xt3Var, egf egfVar, jq jqVar, int i2, uh9 uh9Var) {
        j37 j37Var2;
        this.a = str;
        this.b = i;
        this.c = wr3Var;
        this.d = gm5Var;
        this.K = map;
        this.e = j37Var;
        this.f = ur4Var;
        this.h = au3Var;
        this.n = xt3Var;
        this.r = egfVar;
        this.w = jqVar;
        this.x = i2;
        if (uh9Var != null) {
            j37Var2 = new j37(uh9Var, (byte) 5);
        } else {
            j37Var2 = new j37("Loader:HlsSampleStreamWrapper");
        }
        this.s = j37Var2;
        oy oyVar = new oy();
        oyVar.c = null;
        oyVar.b = false;
        oyVar.d = null;
        this.y = oyVar;
        this.N = new int[0];
        Set set = q0;
        this.O = new HashSet(set.size());
        this.P = new SparseIntArray(set.size());
        this.M = new hn5[0];
        this.f0 = new boolean[0];
        this.e0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.E = arrayList;
        this.F = DesugarCollections.unmodifiableList(arrayList);
        this.J = new ArrayList();
        this.G = new Runnable(this) {
            public final in5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                in5 in5Var = this.b;
                switch (b) {
                    case 0:
                        in5Var.B();
                        return;
                    default:
                        for (hn5 hn5Var : in5Var.M) {
                            hn5Var.K(in5Var.l0);
                        }
                        in5Var.T = true;
                        in5Var.B();
                        return;
                }
            }
        };
        this.H = new Runnable(this) {
            public final in5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                in5 in5Var = this.b;
                switch (b) {
                    case 0:
                        in5Var.B();
                        return;
                    default:
                        for (hn5 hn5Var : in5Var.M) {
                            hn5Var.K(in5Var.l0);
                        }
                        in5Var.T = true;
                        in5Var.B();
                        return;
                }
            }
        };
        this.I = wkc.q(null);
        this.g0 = j;
        this.h0 = j;
        this.l0 = Long.MIN_VALUE;
    }

    public static zq3 n(int i, int i2) {
        ood.f("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new zq3();
    }

    public static ur4 v(ur4 ur4Var, ur4 ur4Var2, boolean z) {
        String b;
        int i;
        int i2;
        if (ur4Var == null) {
            return ur4Var2;
        }
        String str = ur4Var.l;
        String str2 = ur4Var2.t;
        int h = gm7.h(str2);
        if (wkc.v(h, str) == 1) {
            b = wkc.w(h, str);
            str2 = gm7.d(b);
        } else {
            b = gm7.b(str, str2);
        }
        ur4Var2.o = ur4Var.o;
        ur4Var2.p = ur4Var.p;
        ur4Var2.q = ur4Var.q;
        ur4Var2.r = ur4Var.r;
        tr4 a = ur4Var2.a();
        a.a = ur4Var.a;
        a.b = ur4Var.b;
        a.c = cu5.q(ur4Var.c);
        a.d = ur4Var.d;
        a.e = ur4Var.e;
        a.f = ur4Var.f;
        if (z) {
            i = ur4Var.i;
        } else {
            i = -1;
        }
        a.i = i;
        if (z) {
            i2 = ur4Var.j;
        } else {
            i2 = -1;
        }
        a.j = i2;
        a.k = b;
        a.q = ur4Var.q;
        a.o = ur4Var.p;
        a.n = ur4Var.o;
        a.p = ur4Var.r;
        if (h == 2) {
            a.z = ur4Var.A;
            a.A = ur4Var.B;
            a.a(ur4Var.F);
        }
        if (str2 != null) {
            a.s = gm7.n(str2);
        }
        int i3 = ur4Var.N;
        if (i3 != -1 && h == 1) {
            a.M = i3;
        }
        xl7 xl7Var = ur4Var.m;
        if (xl7Var != null) {
            xl7 xl7Var2 = ur4Var2.m;
            if (xl7Var2 != null) {
                xl7Var = xl7Var2.b(xl7Var);
            }
            a.l = xl7Var;
        }
        return new ur4(a);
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

    @Override
    public final void A() {
        this.m0 = true;
        this.I.post(this.H);
    }

    public final void B() {
        boolean z;
        int i;
        ur4 v;
        if (!this.Y && this.b0 == null && this.T) {
            int i2 = 0;
            for (hn5 hn5Var : this.M) {
                if (hn5Var.y() == null) {
                    return;
                }
            }
            gac gacVar = this.Z;
            if (gacVar != null) {
                int i3 = gacVar.a;
                int[] iArr = new int[i3];
                this.b0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        hn5[] hn5VarArr = this.M;
                        if (i5 < hn5VarArr.length) {
                            ur4 y = hn5VarArr[i5].y();
                            y.getClass();
                            ur4 ur4Var = this.Z.a(i4).d[0];
                            String str = y.t;
                            String str2 = ur4Var.t;
                            int h = gm7.h(str);
                            if (h != 3) {
                                if (h == gm7.h(str2)) {
                                    break;
                                }
                                i5++;
                            } else {
                                if (!Objects.equals(str, str2)) {
                                    continue;
                                } else if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == ur4Var.T) {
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
                    ((en5) obj).b();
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
                ur4 y2 = this.M[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (gm7.m(str3)) {
                    i9 = 2;
                } else if (!gm7.i(str3)) {
                    if (gm7.l(str3)) {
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
            fac facVar = this.d.i;
            int i10 = facVar.a;
            this.c0 = -1;
            this.b0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.b0[i11] = i11;
            }
            fac[] facVarArr = new fac[length];
            int i12 = 0;
            while (i12 < length) {
                ur4 y3 = this.M[i12].y();
                y3.getClass();
                ur4 ur4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    ur4[] ur4VarArr = new ur4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        ur4 ur4Var3 = facVar.d[i13];
                        if (i8 == 1 && ur4Var2 != null) {
                            ur4Var3 = ur4Var3.d(ur4Var2);
                        }
                        if (i10 == 1) {
                            v = y3.d(ur4Var3);
                        } else {
                            v = v(ur4Var3, y3, true);
                        }
                        ur4VarArr[i13] = v;
                    }
                    facVarArr[i12] = new fac(str4, ur4VarArr);
                    this.c0 = i12;
                    i = 0;
                } else {
                    ur4Var2 = (i8 == 2 && gm7.i(y3.t)) ? null : null;
                    StringBuilder l = k10.l(str4, ":muxed:");
                    l.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = l.toString();
                    i = 0;
                    tr4 a = v(ur4Var2, y3, false).a();
                    a.m = str4;
                    facVarArr[i12] = new fac(sb, new ur4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.Z = o(facVarArr);
            if (this.a0 == null) {
                z = 1;
            } else {
                z = i14;
            }
            p5f.p(z);
            this.a0 = Collections.EMPTY_SET;
            this.U = true;
            this.c.A();
        }
    }

    public final void C() {
        this.s.f();
        gm5 gm5Var = this.d;
        si0 si0Var = gm5Var.o;
        if (si0Var == null) {
            Uri uri = gm5Var.p;
            if (uri != null && uri.equals(gm5Var.q)) {
                gm5Var.g.j(gm5Var.p);
                return;
            }
            return;
        }
        throw si0Var;
    }

    public final void D(fac[] facVarArr, int... iArr) {
        this.Z = o(facVarArr);
        this.a0 = new HashSet();
        for (int i : iArr) {
            this.a0.add(this.Z.a(i));
        }
        this.c0 = 0;
        this.I.post(new k75(this.c, (byte) 17));
        this.U = true;
    }

    public final void E() {
        for (hn5 hn5Var : this.M) {
            hn5Var.G(this.i0);
        }
        this.i0 = false;
    }

    public final boolean F(long j, boolean z) {
        im5 im5Var;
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
                im5Var = (im5) arrayList.get(i);
                if (im5Var.h == j) {
                    break;
                }
            }
        }
        im5Var = null;
        if (this.T && !z && !arrayList.isEmpty()) {
            int length = this.M.length;
            for (int i2 = 0; i2 < length; i2++) {
                hn5 hn5Var = this.M[i2];
                if (im5Var != null) {
                    J = hn5Var.I(im5Var.g(i2));
                } else {
                    long g = g();
                    if (g != Long.MIN_VALUE && j >= g) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    J = hn5Var.J(j, z2);
                }
                if (J || (!this.f0[i2] && this.d0)) {
                }
            }
            return false;
        }
        this.h0 = j;
        this.k0 = false;
        arrayList.clear();
        j37 j37Var = this.s;
        if (j37Var.c0()) {
            if (this.T) {
                for (hn5 hn5Var2 : this.M) {
                    hn5Var2.l();
                }
            }
            j37Var.u();
            return true;
        }
        j37Var.d = null;
        E();
        return true;
    }

    @Override
    public final void Q0(jg6 jg6Var, long j, long j2, int i) {
        pj2 pj2Var = (pj2) jg6Var;
        dg6 dg6Var = new dg6(pj2Var.a, pj2Var.b, j);
        if (i != 0) {
            mab mabVar = pj2Var.r;
            dg6Var.d = mabVar.c;
            dg6Var.e = mabVar.d;
            dg6Var.f = j2;
            dg6Var.g = mabVar.b;
        }
        this.w.v(new eg6(dg6Var), pj2Var.c, this.b, pj2Var.d, pj2Var.e, pj2Var.f, pj2Var.h, pj2Var.n, i);
    }

    @Override
    public final void a() {
        this.I.post(this.G);
    }

    @Override
    public final void b() {
        hn5[] hn5VarArr;
        for (hn5 hn5Var : this.M) {
            hn5Var.G(true);
            ut3 ut3Var = hn5Var.h;
            if (ut3Var != null) {
                ut3Var.c(hn5Var.e);
                hn5Var.h = null;
                hn5Var.g = null;
            }
        }
    }

    @Override
    public final defpackage.hg6 d2(defpackage.jg6 r23, long r24, long r26, java.io.IOException r28, int r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.in5.d2(jg6, long, long, java.io.IOException, int):hg6");
    }

    @Override
    public final boolean e() {
        return this.s.c0();
    }

    public final void f() {
        p5f.p(this.U);
        this.Z.getClass();
        this.a0.getClass();
    }

    @Override
    public final void f0(jg6 jg6Var, long j, long j2) {
        pj2 pj2Var = (pj2) jg6Var;
        this.L = null;
        if (pj2Var instanceof cm5) {
            cm5 cm5Var = (cm5) pj2Var;
            byte[] bArr = cm5Var.s;
            gm5 gm5Var = this.d;
            gm5Var.n = bArr;
            cv4 cv4Var = gm5Var.k;
            Uri uri = cm5Var.b.a;
            byte[] bArr2 = cm5Var.x;
            bArr2.getClass();
            uri.getClass();
            byte[] bArr3 = (byte[]) ((bv4) cv4Var.a).put(uri, bArr2);
        }
        dg6 dg6Var = new dg6(pj2Var.a, pj2Var.b, j);
        mab mabVar = pj2Var.r;
        dg6Var.d = mabVar.c;
        dg6Var.e = mabVar.d;
        dg6Var.f = j2;
        dg6Var.g = mabVar.b;
        eg6 eg6Var = new eg6(dg6Var);
        this.r.getClass();
        this.w.q(eg6Var, pj2Var.c, this.b, pj2Var.d, pj2Var.e, pj2Var.f, pj2Var.h, pj2Var.n);
        if (!this.U) {
            rg6 rg6Var = new rg6();
            rg6Var.a = this.g0;
            s(new sg6(rg6Var));
            return;
        }
        this.c.o(this);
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

    @Override
    public final void h(jg6 jg6Var, long j, long j2, boolean z) {
        pj2 pj2Var = (pj2) jg6Var;
        this.L = null;
        dg6 dg6Var = new dg6(pj2Var.a, pj2Var.b, j);
        mab mabVar = pj2Var.r;
        dg6Var.d = mabVar.c;
        dg6Var.e = mabVar.d;
        dg6Var.f = j2;
        dg6Var.g = mabVar.b;
        eg6 eg6Var = new eg6(dg6Var);
        this.r.getClass();
        this.w.o(eg6Var, pj2Var.c, this.b, pj2Var.d, pj2Var.e, pj2Var.f, pj2Var.h, pj2Var.n);
        if (!z) {
            if (z() || this.V == 0) {
                E();
            }
            if (this.V > 0) {
                this.c.o(this);
            }
        }
    }

    public final boolean j(int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.in5.j(int):boolean");
    }

    @Override
    public final jac m0(int i, int i2) {
        im5 im5Var;
        Integer valueOf = Integer.valueOf(i2);
        Set set = q0;
        boolean contains = set.contains(valueOf);
        boolean z = false;
        HashSet hashSet = this.O;
        SparseIntArray sparseIntArray = this.P;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            p5f.f(set.contains(Integer.valueOf(i2)));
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
            r5 = new hn5(this.e, this.h, this.n, this.K);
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
                r5.F = im5Var.w;
            }
            r5.f = this;
            int i5 = length + 1;
            int[] copyOf = Arrays.copyOf(this.N, i5);
            this.N = copyOf;
            copyOf[length] = i;
            hn5[] hn5VarArr = this.M;
            String str = wkc.a;
            ?? copyOf2 = Arrays.copyOf(hn5VarArr, hn5VarArr.length + 1);
            copyOf2[hn5VarArr.length] = r5;
            this.M = (hn5[]) copyOf2;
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
            gn5 gn5Var = this.Q;
            if (gn5Var == null) {
                gn5 gn5Var2 = new gn5(r5, this.x ? 1 : 0);
                this.Q = gn5Var2;
                return gn5Var2;
            }
            return gn5Var;
        }
        return r5;
    }

    public final gac o(fac[] facVarArr) {
        for (int i = 0; i < facVarArr.length; i++) {
            fac facVar = facVarArr[i];
            ur4[] ur4VarArr = new ur4[facVar.a];
            for (int i2 = 0; i2 < facVar.a; i2++) {
                ur4 ur4Var = facVar.d[i2];
                int x = this.h.x(ur4Var);
                tr4 a = ur4Var.a();
                a.W = x;
                ur4VarArr[i2] = new ur4(a);
            }
            facVarArr[i] = new fac(facVar.b, ur4VarArr);
        }
        return new gac(facVarArr);
    }

    @Override
    public final boolean s(defpackage.sg6 r69) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.in5.s(sg6):boolean");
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
        im5 x = x();
        if (!x.Y) {
            ArrayList arrayList = this.E;
            if (arrayList.size() > 1) {
                x = (im5) k10.g(2, arrayList);
            } else {
                x = null;
            }
        }
        if (x != null) {
            j = Math.max(j, x.n);
        }
        if (this.T) {
            for (hn5 hn5Var : this.M) {
                j = Math.max(j, hn5Var.s());
            }
        }
        return j;
    }

    @Override
    public final void u(long j) {
        int size;
        j37 j37Var = this.s;
        if (!j37Var.X() && !z()) {
            boolean c0 = j37Var.c0();
            boolean z = false;
            gm5 gm5Var = this.d;
            ArrayList arrayList = this.E;
            List list = this.F;
            if (c0) {
                pj2 pj2Var = this.L;
                pj2Var.getClass();
                if (!(pj2Var instanceof im5) || j(arrayList.size() - 1)) {
                    long j2 = this.l0;
                    if (j2 == Long.MIN_VALUE || pj2Var.h < j2) {
                        if (gm5Var.o == null) {
                            z = gm5Var.s.g(j, pj2Var, list);
                        }
                        if (!z) {
                            return;
                        }
                    }
                    j37Var.u();
                    return;
                }
                return;
            }
            int size2 = list.size();
            while (size2 > 0 && gm5Var.c((im5) list.get(size2 - 1)) == 2) {
                size2--;
            }
            if (size2 < list.size()) {
                w(size2);
            }
            int size3 = arrayList.size();
            if (gm5Var.o == null && gm5Var.s.length() >= 2) {
                size = gm5Var.s.k(j, list);
            } else {
                size = list.size();
            }
            int min = Math.min(size3, size);
            if (this.l0 != Long.MIN_VALUE) {
                while (min > 0 && ((im5) arrayList.get(min - 1)).h >= this.l0) {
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
        p5f.p(!this.s.c0());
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
        im5 im5Var = (im5) arrayList.get(i);
        wkc.Y(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.M.length; i2++) {
            this.M[i2].o(im5Var.g(i2));
        }
        if (arrayList.isEmpty()) {
            this.h0 = Math.max(this.g0, im5Var.h);
        } else {
            ((im5) nze.b(arrayList)).a0 = true;
        }
        this.k0 = false;
        this.w.B(im5Var.h, this.R, j);
    }

    public final im5 x() {
        return (im5) k10.g(1, this.E);
    }

    public final boolean z() {
        if (this.h0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    @Override
    public final void x0(w6a w6aVar) {
    }
}
