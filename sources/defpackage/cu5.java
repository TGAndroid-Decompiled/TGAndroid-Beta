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
public final class cu5 implements qn6, un6, zpa, tf4, z9a {
    public static final Set t0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList H;
    public final List I;
    public final zt5 J;
    public final zt5 K;
    public final Handler L;
    public final ArrayList M;
    public final Map N;
    public fm2 O;
    public bu5[] P;
    public int[] Q;
    public final HashSet R;
    public final SparseIntArray S;
    public au5 T;
    public int U;
    public int V;
    public boolean W;
    public boolean X;
    public int Y;
    public gx4 Z;
    public final String a;
    public gx4 a0;
    public final byte b;
    public boolean b0;
    public final jo4 c;
    public ilc c0;
    public final at5 d;
    public Set d0;
    public final z63 e;
    public int[] e0;
    public final gx4 f;
    public int f0;
    public boolean g0;
    public final jy3 h;
    public boolean[] h0;
    public boolean[] i0;
    public long j0;
    public long k0;
    public boolean l0;
    public boolean m0;
    public final gy3 n;
    public boolean n0;
    public long o0;
    public boolean p0;
    public long q0;
    public final jxe r;
    public by3 r0;
    public final ma7 s;
    public ct5 s0;
    public final lr w;
    public final boolean x;
    public final tz y;

    public cu5(String str, int i, jo4 jo4Var, at5 at5Var, Map map, z63 z63Var, long j, gx4 gx4Var, jy3 jy3Var, gy3 gy3Var, jxe jxeVar, lr lrVar, int i2, hq9 hq9Var) {
        ma7 ma7Var;
        this.a = str;
        this.b = i;
        this.c = jo4Var;
        this.d = at5Var;
        this.N = map;
        this.e = z63Var;
        this.f = gx4Var;
        this.h = jy3Var;
        this.n = gy3Var;
        this.r = jxeVar;
        this.w = lrVar;
        this.x = i2;
        if (hq9Var != null) {
            ma7Var = new ma7(hq9Var, (byte) 5);
        } else {
            ma7Var = new ma7("Loader:HlsSampleStreamWrapper");
        }
        this.s = ma7Var;
        tz tzVar = new tz();
        tzVar.c = null;
        tzVar.b = false;
        tzVar.d = null;
        this.y = tzVar;
        this.Q = new int[0];
        Set set = t0;
        this.R = new HashSet(set.size());
        this.S = new SparseIntArray(set.size());
        this.P = new bu5[0];
        this.i0 = new boolean[0];
        this.h0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.H = arrayList;
        this.I = DesugarCollections.unmodifiableList(arrayList);
        this.M = new ArrayList();
        this.J = new Runnable(this) {
            public final cu5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                cu5 cu5Var = this.b;
                switch (b) {
                    case 0:
                        cu5Var.C();
                        return;
                    default:
                        for (bu5 bu5Var : cu5Var.P) {
                            bu5Var.K(cu5Var.o0);
                        }
                        cu5Var.W = true;
                        cu5Var.C();
                        return;
                }
            }
        };
        this.K = new Runnable(this) {
            public final cu5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                cu5 cu5Var = this.b;
                switch (b) {
                    case 0:
                        cu5Var.C();
                        return;
                    default:
                        for (bu5 bu5Var : cu5Var.P) {
                            bu5Var.K(cu5Var.o0);
                        }
                        cu5Var.W = true;
                        cu5Var.C();
                        return;
                }
            }
        };
        this.L = swc.r(null);
        this.j0 = j;
        this.k0 = j;
        this.o0 = Long.MIN_VALUE;
    }

    public static int A(int i) {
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

    public static jv3 o(int i, int i2) {
        b2e.g("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new jv3();
    }

    public static gx4 x(gx4 gx4Var, gx4 gx4Var2, boolean z) {
        String b;
        int i;
        int i2;
        if (gx4Var == null) {
            return gx4Var2;
        }
        String str = gx4Var.l;
        String str2 = gx4Var2.t;
        int h = lt7.h(str2);
        if (swc.x(h, str) == 1) {
            b = swc.y(h, str);
            str2 = lt7.d(b);
        } else {
            b = lt7.b(str, str2);
        }
        gx4Var2.o = gx4Var.o;
        gx4Var2.p = gx4Var.p;
        gx4Var2.q = gx4Var.q;
        gx4Var2.r = gx4Var.r;
        fx4 a = gx4Var2.a();
        a.a = gx4Var.a;
        a.b = gx4Var.b;
        a.c = x06.q(gx4Var.c);
        a.d = gx4Var.d;
        a.e = gx4Var.e;
        a.f = gx4Var.f;
        if (z) {
            i = gx4Var.i;
        } else {
            i = -1;
        }
        a.i = i;
        if (z) {
            i2 = gx4Var.j;
        } else {
            i2 = -1;
        }
        a.j = i2;
        a.k = b;
        a.q = gx4Var.q;
        a.o = gx4Var.p;
        a.n = gx4Var.o;
        a.p = gx4Var.r;
        if (h == 2) {
            a.z = gx4Var.A;
            a.A = gx4Var.B;
            a.a(gx4Var.F);
        }
        if (str2 != null) {
            a.s = lt7.n(str2);
        }
        int i3 = gx4Var.N;
        if (i3 != -1 && h == 1) {
            a.M = i3;
        }
        ct7 ct7Var = gx4Var.m;
        if (ct7Var != null) {
            ct7 ct7Var2 = gx4Var2.m;
            if (ct7Var2 != null) {
                ct7Var = ct7Var2.b(ct7Var);
            }
            a.l = ct7Var;
        }
        return new gx4(a);
    }

    public final boolean B() {
        if (this.k0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    public final void C() {
        boolean z;
        int i;
        gx4 x;
        if (!this.b0 && this.e0 == null && this.W) {
            int i2 = 0;
            for (bu5 bu5Var : this.P) {
                if (bu5Var.y() == null) {
                    return;
                }
            }
            ilc ilcVar = this.c0;
            if (ilcVar != null) {
                int i3 = ilcVar.a;
                int[] iArr = new int[i3];
                this.e0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        bu5[] bu5VarArr = this.P;
                        if (i5 < bu5VarArr.length) {
                            gx4 y = bu5VarArr[i5].y();
                            y.getClass();
                            gx4 gx4Var = this.c0.a(i4).d[0];
                            String str = y.t;
                            String str2 = gx4Var.t;
                            int h = lt7.h(str);
                            if (h != 3) {
                                if (h == lt7.h(str2)) {
                                    break;
                                }
                                i5++;
                            } else {
                                if (!Objects.equals(str, str2)) {
                                    continue;
                                } else if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == gx4Var.T) {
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
                    ((yt5) obj).b();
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
                gx4 y2 = this.P[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (lt7.m(str3)) {
                    i9 = 2;
                } else if (!lt7.i(str3)) {
                    if (lt7.l(str3)) {
                        i9 = 3;
                    } else {
                        i9 = -2;
                    }
                }
                if (A(i9) > A(i8)) {
                    i7 = i6;
                    i8 = i9;
                } else if (i9 == i8 && i7 != -1) {
                    i7 = -1;
                }
                i6++;
            }
            hlc hlcVar = this.d.i;
            int i10 = hlcVar.a;
            this.f0 = -1;
            this.e0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.e0[i11] = i11;
            }
            hlc[] hlcVarArr = new hlc[length];
            int i12 = 0;
            while (i12 < length) {
                gx4 y3 = this.P[i12].y();
                y3.getClass();
                gx4 gx4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    gx4[] gx4VarArr = new gx4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        gx4 gx4Var3 = hlcVar.d[i13];
                        if (i8 == 1 && gx4Var2 != null) {
                            gx4Var3 = gx4Var3.e(gx4Var2);
                        }
                        if (i10 == 1) {
                            x = y3.e(gx4Var3);
                        } else {
                            x = x(gx4Var3, y3, true);
                        }
                        gx4VarArr[i13] = x;
                    }
                    hlcVarArr[i12] = new hlc(str4, gx4VarArr);
                    this.f0 = i12;
                    i = 0;
                } else {
                    gx4Var2 = (i8 == 2 && lt7.i(y3.t)) ? null : null;
                    StringBuilder l = y50.l(str4, ":muxed:");
                    l.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = l.toString();
                    i = 0;
                    fx4 a = x(gx4Var2, y3, false).a();
                    a.m = str4;
                    hlcVarArr[i12] = new hlc(sb, new gx4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.c0 = r(hlcVarArr);
            if (this.d0 == null) {
                z = 1;
            } else {
                z = i14;
            }
            tjf.q(z);
            this.d0 = Collections.EMPTY_SET;
            this.X = true;
            this.c.O0();
        }
    }

    public final void D() {
        this.s.g();
        at5 at5Var = this.d;
        fk0 fk0Var = at5Var.o;
        if (fk0Var == null) {
            Uri uri = at5Var.p;
            if (uri != null && uri.equals(at5Var.q)) {
                at5Var.g.i(at5Var.p);
                return;
            }
            return;
        }
        throw fk0Var;
    }

    public final void E(hlc[] hlcVarArr, int... iArr) {
        this.c0 = r(hlcVarArr);
        this.d0 = new HashSet();
        for (int i : iArr) {
            this.d0.add(this.c0.a(i));
        }
        this.f0 = 0;
        this.L.post(new w85(this.c, (byte) 24));
        this.X = true;
    }

    @Override
    public final void F(tn6 tn6Var, long j, long j2, int i) {
        fm2 fm2Var = (fm2) tn6Var;
        nn6 nn6Var = new nn6(fm2Var.a, fm2Var.b, j);
        if (i != 0) {
            rkb rkbVar = fm2Var.r;
            nn6Var.d = rkbVar.c;
            nn6Var.e = rkbVar.d;
            nn6Var.f = j2;
            nn6Var.g = rkbVar.b;
        }
        this.w.v(new on6(nn6Var), fm2Var.c, this.b, fm2Var.d, fm2Var.e, fm2Var.f, fm2Var.h, fm2Var.n, i);
    }

    public final void G() {
        for (bu5 bu5Var : this.P) {
            bu5Var.G(this.l0);
        }
        this.l0 = false;
    }

    public final boolean H(long j, boolean z) {
        ct5 ct5Var;
        boolean z2;
        boolean J;
        this.j0 = j;
        if (B()) {
            this.k0 = j;
            return true;
        }
        boolean z3 = this.d.r;
        ArrayList arrayList = this.H;
        if (z3) {
            for (int i = 0; i < arrayList.size(); i++) {
                ct5Var = (ct5) arrayList.get(i);
                if (ct5Var.h == j) {
                    break;
                }
            }
        }
        ct5Var = null;
        if (this.W && !z && !arrayList.isEmpty()) {
            int length = this.P.length;
            for (int i2 = 0; i2 < length; i2++) {
                bu5 bu5Var = this.P[i2];
                if (ct5Var != null) {
                    J = bu5Var.I(ct5Var.f(i2));
                } else {
                    long h = h();
                    if (h != Long.MIN_VALUE && j >= h) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    J = bu5Var.J(j, z2);
                }
                if (J || (!this.i0[i2] && this.g0)) {
                }
            }
            return false;
        }
        this.k0 = j;
        this.n0 = false;
        arrayList.clear();
        ma7 ma7Var = this.s;
        if (ma7Var.d0()) {
            if (this.W) {
                for (bu5 bu5Var2 : this.P) {
                    bu5Var2.l();
                }
            }
            ma7Var.p();
            return true;
        }
        ma7Var.d = null;
        G();
        return true;
    }

    public final void I(long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cu5.I(long):void");
    }

    @Override
    public final defpackage.rn6 V(defpackage.tn6 r23, long r24, long r26, java.io.IOException r28, int r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cu5.V(tn6, long, long, java.io.IOException, int):rn6");
    }

    @Override
    public final void Z() {
        this.p0 = true;
        this.L.post(this.K);
    }

    @Override
    public final void a() {
        this.L.post(this.J);
    }

    @Override
    public final void c() {
        bu5[] bu5VarArr;
        for (bu5 bu5Var : this.P) {
            bu5Var.G(true);
            dy3 dy3Var = bu5Var.h;
            if (dy3Var != null) {
                dy3Var.c(bu5Var.e);
                bu5Var.h = null;
                bu5Var.g = null;
            }
        }
    }

    @Override
    public final boolean f() {
        return this.s.d0();
    }

    public final void g() {
        tjf.q(this.X);
        this.c0.getClass();
        this.d0.getClass();
    }

    @Override
    public final long h() {
        if (B()) {
            return this.k0;
        }
        if (this.n0) {
            return Long.MIN_VALUE;
        }
        return z().n;
    }

    public final boolean j(int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cu5.j(int):boolean");
    }

    @Override
    public final void l(tn6 tn6Var, long j, long j2, boolean z) {
        fm2 fm2Var = (fm2) tn6Var;
        this.O = null;
        nn6 nn6Var = new nn6(fm2Var.a, fm2Var.b, j);
        rkb rkbVar = fm2Var.r;
        nn6Var.d = rkbVar.c;
        nn6Var.e = rkbVar.d;
        nn6Var.f = j2;
        nn6Var.g = rkbVar.b;
        on6 on6Var = new on6(nn6Var);
        this.r.getClass();
        this.w.p(on6Var, fm2Var.c, this.b, fm2Var.d, fm2Var.e, fm2Var.f, fm2Var.h, fm2Var.n);
        if (!z) {
            if (B() || this.Y == 0) {
                G();
            }
            if (this.Y > 0) {
                this.c.R(this);
            }
        }
    }

    @Override
    public final llc m1(int i, int i2) {
        ct5 ct5Var;
        Integer valueOf = Integer.valueOf(i2);
        Set set = t0;
        boolean contains = set.contains(valueOf);
        boolean z = false;
        HashSet hashSet = this.R;
        SparseIntArray sparseIntArray = this.S;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            tjf.f(set.contains(Integer.valueOf(i2)));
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
            r5 = new bu5(this.e, this.h, this.n, this.N);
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
                r5.F = ct5Var.w;
            }
            r5.f = this;
            int i5 = length + 1;
            int[] copyOf = Arrays.copyOf(this.Q, i5);
            this.Q = copyOf;
            copyOf[length] = i;
            bu5[] bu5VarArr = this.P;
            String str = swc.a;
            ?? copyOf2 = Arrays.copyOf(bu5VarArr, bu5VarArr.length + 1);
            copyOf2[bu5VarArr.length] = r5;
            this.P = (bu5[]) copyOf2;
            boolean[] copyOf3 = Arrays.copyOf(this.i0, i5);
            this.i0 = copyOf3;
            copyOf3[length] = z;
            this.g0 |= z;
            hashSet.add(Integer.valueOf(i2));
            sparseIntArray.append(i2, length);
            if (A(i2) > A(this.U)) {
                this.V = length;
                this.U = i2;
            }
            this.h0 = Arrays.copyOf(this.h0, i5);
        }
        if (i2 == 5) {
            au5 au5Var = this.T;
            if (au5Var == null) {
                au5 au5Var2 = new au5(r5, this.x ? 1 : 0);
                this.T = au5Var2;
                return au5Var2;
            }
            return au5Var;
        }
        return r5;
    }

    public final ilc r(hlc[] hlcVarArr) {
        for (int i = 0; i < hlcVarArr.length; i++) {
            hlc hlcVar = hlcVarArr[i];
            gx4[] gx4VarArr = new gx4[hlcVar.a];
            for (int i2 = 0; i2 < hlcVar.a; i2++) {
                gx4 gx4Var = hlcVar.d[i2];
                int D0 = this.h.D0(gx4Var);
                fx4 a = gx4Var.a();
                a.W = D0;
                gx4VarArr[i2] = new gx4(a);
            }
            hlcVarArr[i] = new hlc(hlcVar.b, gx4VarArr);
        }
        return new ilc(hlcVarArr);
    }

    @Override
    public final boolean t(defpackage.co6 r69) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cu5.t(co6):boolean");
    }

    @Override
    public final void u(tn6 tn6Var, long j, long j2) {
        fm2 fm2Var = (fm2) tn6Var;
        this.O = null;
        if (fm2Var instanceof ws5) {
            ws5 ws5Var = (ws5) fm2Var;
            byte[] bArr = ws5Var.s;
            at5 at5Var = this.d;
            at5Var.n = bArr;
            ci3 ci3Var = at5Var.k;
            Uri uri = ws5Var.b.a;
            byte[] bArr2 = ws5Var.x;
            bArr2.getClass();
            uri.getClass();
            byte[] bArr3 = (byte[]) ((x05) ci3Var.a).put(uri, bArr2);
        }
        nn6 nn6Var = new nn6(fm2Var.a, fm2Var.b, j);
        rkb rkbVar = fm2Var.r;
        nn6Var.d = rkbVar.c;
        nn6Var.e = rkbVar.d;
        nn6Var.f = j2;
        nn6Var.g = rkbVar.b;
        on6 on6Var = new on6(nn6Var);
        this.r.getClass();
        this.w.r(on6Var, fm2Var.c, this.b, fm2Var.d, fm2Var.e, fm2Var.f, fm2Var.h, fm2Var.n);
        if (!this.X) {
            bo6 bo6Var = new bo6();
            bo6Var.a = this.j0;
            t(new co6(bo6Var));
            return;
        }
        this.c.R(this);
    }

    @Override
    public final long v() {
        if (this.n0) {
            return Long.MIN_VALUE;
        }
        if (B()) {
            return this.k0;
        }
        long j = this.j0;
        ct5 z = z();
        if (!z.b0) {
            ArrayList arrayList = this.H;
            if (arrayList.size() > 1) {
                z = (ct5) y50.g(2, arrayList);
            } else {
                z = null;
            }
        }
        if (z != null) {
            j = Math.max(j, z.n);
        }
        if (this.W) {
            for (bu5 bu5Var : this.P) {
                j = Math.max(j, bu5Var.s());
            }
        }
        return j;
    }

    @Override
    public final void w(long j) {
        int size;
        ma7 ma7Var = this.s;
        if (!ma7Var.Z() && !B()) {
            boolean d0 = ma7Var.d0();
            boolean z = false;
            at5 at5Var = this.d;
            ArrayList arrayList = this.H;
            List list = this.I;
            if (d0) {
                fm2 fm2Var = this.O;
                fm2Var.getClass();
                if (!(fm2Var instanceof ct5) || j(arrayList.size() - 1)) {
                    long j2 = this.o0;
                    if (j2 == Long.MIN_VALUE || fm2Var.h < j2) {
                        if (at5Var.o == null) {
                            z = at5Var.s.g(j, fm2Var, list);
                        }
                        if (!z) {
                            return;
                        }
                    }
                    ma7Var.p();
                    return;
                }
                return;
            }
            int size2 = list.size();
            while (size2 > 0 && at5Var.c((ct5) list.get(size2 - 1)) == 2) {
                size2--;
            }
            if (size2 < list.size()) {
                y(size2);
            }
            int size3 = arrayList.size();
            if (at5Var.o == null && at5Var.s.length() >= 2) {
                size = at5Var.s.k(j, list);
            } else {
                size = list.size();
            }
            int min = Math.min(size3, size);
            if (this.o0 != Long.MIN_VALUE) {
                while (min > 0 && ((ct5) arrayList.get(min - 1)).h >= this.o0) {
                    min--;
                    z = true;
                }
            }
            if (min < arrayList.size()) {
                y(min);
            }
            if (z) {
                this.k0 = -9223372036854775807L;
                this.n0 = true;
            }
        }
    }

    public final void y(int i) {
        ArrayList arrayList;
        tjf.q(!this.s.d0());
        while (true) {
            arrayList = this.H;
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
        long j = z().n;
        ct5 ct5Var = (ct5) arrayList.get(i);
        swc.d0(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.P.length; i2++) {
            this.P[i2].o(ct5Var.f(i2));
        }
        if (arrayList.isEmpty()) {
            this.k0 = Math.max(this.j0, ct5Var.h);
        } else {
            ((ct5) sdf.c(arrayList)).d0 = true;
        }
        this.n0 = false;
        this.w.B(ct5Var.h, this.U, j);
    }

    public final ct5 z() {
        return (ct5) y50.g(1, this.H);
    }

    @Override
    public final void z1(iga igaVar) {
    }
}
