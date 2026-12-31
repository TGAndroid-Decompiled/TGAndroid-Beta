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
public final class gl5 implements wd6, ae6, bca, y94, xw9 {
    public static final Set t0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList H;
    public final List I;
    public final dl5 J;
    public final dl5 K;
    public final Handler L;
    public final ArrayList M;
    public final Map N;
    public ai2 O;
    public fl5[] P;
    public int[] Q;
    public final HashSet R;
    public final SparseIntArray S;
    public el5 T;
    public int U;
    public int V;
    public boolean W;
    public boolean X;
    public int Y;
    public qq4 Z;
    public final String a;
    public qq4 a0;
    public final byte b;
    public boolean b0;
    public final ej4 c;
    public j8f c0;
    public final ek5 d;
    public Set d0;
    public final oh2 e;
    public int[] e0;
    public final qq4 f;
    public int f0;
    public boolean g0;
    public final pt3 h;
    public boolean[] h0;
    public boolean[] i0;
    public long j0;
    public long k0;
    public boolean l0;
    public boolean m0;
    public final mt3 n;
    public boolean n0;
    public long o0;
    public boolean p0;
    public long q0;
    public final rfi r;
    public ht3 r0;
    public final f17 s;
    public gk5 s0;
    public final yq w;
    public final boolean x;
    public final yy y;

    public gl5(String str, int i, ej4 ej4Var, ek5 ek5Var, Map map, oh2 oh2Var, long j, qq4 qq4Var, pt3 pt3Var, mt3 mt3Var, rfi rfiVar, yq yqVar, int i2, ee9 ee9Var) {
        f17 f17Var;
        this.a = str;
        this.b = i;
        this.c = ej4Var;
        this.d = ek5Var;
        this.N = map;
        this.e = oh2Var;
        this.f = qq4Var;
        this.h = pt3Var;
        this.n = mt3Var;
        this.r = rfiVar;
        this.w = yqVar;
        this.x = i2;
        if (ee9Var != null) {
            f17Var = new f17(ee9Var, (byte) 5);
        } else {
            f17Var = new f17("Loader:HlsSampleStreamWrapper");
        }
        this.s = f17Var;
        yy yyVar = new yy();
        yyVar.c = null;
        yyVar.b = false;
        yyVar.d = null;
        this.y = yyVar;
        this.Q = new int[0];
        Set set = t0;
        this.R = new HashSet(set.size());
        this.S = new SparseIntArray(set.size());
        this.P = new fl5[0];
        this.i0 = new boolean[0];
        this.h0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.H = arrayList;
        this.I = DesugarCollections.unmodifiableList(arrayList);
        this.M = new ArrayList();
        this.J = new Runnable(this) {
            public final gl5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                gl5 gl5Var = this.b;
                switch (b) {
                    case 0:
                        gl5Var.C();
                        return;
                    default:
                        for (fl5 fl5Var : gl5Var.P) {
                            fl5Var.K(gl5Var.o0);
                        }
                        gl5Var.W = true;
                        gl5Var.C();
                        return;
                }
            }
        };
        this.K = new Runnable(this) {
            public final gl5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                gl5 gl5Var = this.b;
                switch (b) {
                    case 0:
                        gl5Var.C();
                        return;
                    default:
                        for (fl5 fl5Var : gl5Var.P) {
                            fl5Var.K(gl5Var.o0);
                        }
                        gl5Var.W = true;
                        gl5Var.C();
                        return;
                }
            }
        };
        this.L = pjf.r(null);
        this.j0 = j;
        this.k0 = j;
        this.o0 = Long.MIN_VALUE;
    }

    public static pq3 n(int i, int i2) {
        log.g("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new pq3();
    }

    public static qq4 r(qq4 qq4Var, qq4 qq4Var2, boolean z) {
        String b;
        int i;
        int i2;
        if (qq4Var == null) {
            return qq4Var2;
        }
        String str = qq4Var.l;
        String str2 = qq4Var2.t;
        int h = rj7.h(str2);
        if (pjf.x(h, str) == 1) {
            b = pjf.y(h, str);
            str2 = rj7.d(b);
        } else {
            b = rj7.b(str, str2);
        }
        qq4Var2.o = qq4Var.o;
        qq4Var2.p = qq4Var.p;
        qq4Var2.q = qq4Var.q;
        qq4Var2.r = qq4Var.r;
        pq4 a = qq4Var2.a();
        a.a = qq4Var.a;
        a.b = qq4Var.b;
        a.c = vr5.q(qq4Var.c);
        a.d = qq4Var.d;
        a.e = qq4Var.e;
        a.f = qq4Var.f;
        if (z) {
            i = qq4Var.i;
        } else {
            i = -1;
        }
        a.i = i;
        if (z) {
            i2 = qq4Var.j;
        } else {
            i2 = -1;
        }
        a.j = i2;
        a.k = b;
        a.q = qq4Var.q;
        a.o = qq4Var.p;
        a.n = qq4Var.o;
        a.p = qq4Var.r;
        if (h == 2) {
            a.z = qq4Var.A;
            a.A = qq4Var.B;
            a.a(qq4Var.F);
        }
        if (str2 != null) {
            a.s = rj7.n(str2);
        }
        int i3 = qq4Var.N;
        if (i3 != -1 && h == 1) {
            a.M = i3;
        }
        ij7 ij7Var = qq4Var.m;
        if (ij7Var != null) {
            ij7 ij7Var2 = qq4Var2.m;
            if (ij7Var2 != null) {
                ij7Var = ij7Var2.b(ij7Var);
            }
            a.l = ij7Var;
        }
        return new qq4(a);
    }

    public static int z(int i) {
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
    public final void A(zd6 zd6Var, long j, long j2) {
        ai2 ai2Var = (ai2) zd6Var;
        this.O = null;
        if (ai2Var instanceof ak5) {
            ak5 ak5Var = (ak5) ai2Var;
            byte[] bArr = ak5Var.s;
            ek5 ek5Var = this.d;
            ek5Var.n = bArr;
            ej4 ej4Var = ek5Var.k;
            Uri uri = ak5Var.b.a;
            byte[] bArr2 = ak5Var.x;
            bArr2.getClass();
            uri.getClass();
            byte[] bArr3 = (byte[]) ((eu4) ej4Var.b).put(uri, bArr2);
        }
        td6 td6Var = new td6(ai2Var.a, ai2Var.b, j);
        w4b w4bVar = ai2Var.r;
        td6Var.d = w4bVar.c;
        td6Var.e = w4bVar.d;
        td6Var.f = j2;
        td6Var.g = w4bVar.b;
        ud6 ud6Var = new ud6(td6Var);
        this.r.getClass();
        this.w.s(ud6Var, ai2Var.c, this.b, ai2Var.d, ai2Var.e, ai2Var.f, ai2Var.h, ai2Var.n);
        if (!this.X) {
            he6 he6Var = new he6();
            he6Var.a = this.j0;
            u(new ie6(he6Var));
            return;
        }
        this.c.r(this);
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
        qq4 r;
        if (!this.b0 && this.e0 == null && this.W) {
            int i2 = 0;
            for (fl5 fl5Var : this.P) {
                if (fl5Var.y() == null) {
                    return;
                }
            }
            j8f j8fVar = this.c0;
            if (j8fVar != null) {
                int i3 = j8fVar.a;
                int[] iArr = new int[i3];
                this.e0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        fl5[] fl5VarArr = this.P;
                        if (i5 < fl5VarArr.length) {
                            qq4 y = fl5VarArr[i5].y();
                            y.getClass();
                            qq4 qq4Var = this.c0.a(i4).d[0];
                            String str = y.t;
                            String str2 = qq4Var.t;
                            int h = rj7.h(str);
                            if (h != 3) {
                                if (h == rj7.h(str2)) {
                                    break;
                                }
                                i5++;
                            } else {
                                if (!Objects.equals(str, str2)) {
                                    continue;
                                } else if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == qq4Var.T) {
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
                    ((cl5) obj).b();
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
                qq4 y2 = this.P[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (rj7.m(str3)) {
                    i9 = 2;
                } else if (!rj7.i(str3)) {
                    if (rj7.l(str3)) {
                        i9 = 3;
                    } else {
                        i9 = -2;
                    }
                }
                if (z(i9) > z(i8)) {
                    i7 = i6;
                    i8 = i9;
                } else if (i9 == i8 && i7 != -1) {
                    i7 = -1;
                }
                i6++;
            }
            i8f i8fVar = this.d.i;
            int i10 = i8fVar.a;
            this.f0 = -1;
            this.e0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.e0[i11] = i11;
            }
            i8f[] i8fVarArr = new i8f[length];
            int i12 = 0;
            while (i12 < length) {
                qq4 y3 = this.P[i12].y();
                y3.getClass();
                qq4 qq4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    qq4[] qq4VarArr = new qq4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        qq4 qq4Var3 = i8fVar.d[i13];
                        if (i8 == 1 && qq4Var2 != null) {
                            qq4Var3 = qq4Var3.e(qq4Var2);
                        }
                        if (i10 == 1) {
                            r = y3.e(qq4Var3);
                        } else {
                            r = r(qq4Var3, y3, true);
                        }
                        qq4VarArr[i13] = r;
                    }
                    i8fVarArr[i12] = new i8f(str4, qq4VarArr);
                    this.f0 = i12;
                    i = 0;
                } else {
                    qq4Var2 = (i8 == 2 && rj7.i(y3.t)) ? null : null;
                    StringBuilder l = c50.l(str4, ":muxed:");
                    l.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = l.toString();
                    i = 0;
                    pq4 a = r(qq4Var2, y3, false).a();
                    a.m = str4;
                    i8fVarArr[i12] = new i8f(sb, new qq4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.c0 = p(i8fVarArr);
            if (this.d0 == null) {
                z = 1;
            } else {
                z = i14;
            }
            a7i.q(z);
            this.d0 = Collections.EMPTY_SET;
            this.X = true;
            this.c.f2();
        }
    }

    public final void D() {
        this.s.c();
        ek5 ek5Var = this.d;
        dj0 dj0Var = ek5Var.o;
        if (dj0Var == null) {
            Uri uri = ek5Var.p;
            if (uri != null && uri.equals(ek5Var.q)) {
                ek5Var.g.i(ek5Var.p);
                return;
            }
            return;
        }
        throw dj0Var;
    }

    @Override
    public final m8f D1(int i, int i2) {
        gk5 gk5Var;
        Integer valueOf = Integer.valueOf(i2);
        Set set = t0;
        boolean contains = set.contains(valueOf);
        boolean z = false;
        HashSet hashSet = this.R;
        SparseIntArray sparseIntArray = this.S;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            a7i.f(set.contains(Integer.valueOf(i2)));
            int i3 = sparseIntArray.get(i2, -1);
            if (i3 != -1) {
                if (hashSet.add(Integer.valueOf(i2))) {
                    this.Q[i3] = i;
                }
                r5 = this.Q[i3] == i ? this.P[i3] : n(i, i2);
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
                return n(i, i2);
            }
            int length = this.P.length;
            if (i2 == 1 || i2 == 2) {
                z = true;
            }
            r5 = new fl5(this.e, this.h, this.n, this.N);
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
                r5.F = gk5Var.w;
            }
            r5.f = this;
            int i5 = length + 1;
            int[] copyOf = Arrays.copyOf(this.Q, i5);
            this.Q = copyOf;
            copyOf[length] = i;
            fl5[] fl5VarArr = this.P;
            String str = pjf.a;
            ?? copyOf2 = Arrays.copyOf(fl5VarArr, fl5VarArr.length + 1);
            copyOf2[fl5VarArr.length] = r5;
            this.P = (fl5[]) copyOf2;
            boolean[] copyOf3 = Arrays.copyOf(this.i0, i5);
            this.i0 = copyOf3;
            copyOf3[length] = z;
            this.g0 |= z;
            hashSet.add(Integer.valueOf(i2));
            sparseIntArray.append(i2, length);
            if (z(i2) > z(this.U)) {
                this.V = length;
                this.U = i2;
            }
            this.h0 = Arrays.copyOf(this.h0, i5);
        }
        if (i2 == 5) {
            el5 el5Var = this.T;
            if (el5Var == null) {
                el5 el5Var2 = new el5(r5, this.x ? 1 : 0);
                this.T = el5Var2;
                return el5Var2;
            }
            return el5Var;
        }
        return r5;
    }

    public final void E(i8f[] i8fVarArr, int... iArr) {
        this.c0 = p(i8fVarArr);
        this.d0 = new HashSet();
        for (int i : iArr) {
            this.d0.add(this.c0.a(i));
        }
        this.f0 = 0;
        this.L.post(new u65(this.c, (byte) 21));
        this.X = true;
    }

    public final void F() {
        for (fl5 fl5Var : this.P) {
            fl5Var.G(this.l0);
        }
        this.l0 = false;
    }

    public final boolean G(long j, boolean z) {
        gk5 gk5Var;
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
                gk5Var = (gk5) arrayList.get(i);
                if (gk5Var.h == j) {
                    break;
                }
            }
        }
        gk5Var = null;
        if (this.W && !z && !arrayList.isEmpty()) {
            int length = this.P.length;
            for (int i2 = 0; i2 < length; i2++) {
                fl5 fl5Var = this.P[i2];
                if (gk5Var != null) {
                    J = fl5Var.I(gk5Var.g(i2));
                } else {
                    long h = h();
                    if (h != Long.MIN_VALUE && j >= h) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    J = fl5Var.J(j, z2);
                }
                if (J || (!this.i0[i2] && this.g0)) {
                }
            }
            return false;
        }
        this.k0 = j;
        this.n0 = false;
        arrayList.clear();
        f17 f17Var = this.s;
        if (f17Var.R()) {
            if (this.W) {
                for (fl5 fl5Var2 : this.P) {
                    fl5Var2.l();
                }
            }
            f17Var.o();
            return true;
        }
        f17Var.d = null;
        F();
        return true;
    }

    public final void H(long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gl5.H(long):void");
    }

    @Override
    public final void O0() {
        this.p0 = true;
        this.L.post(this.K);
    }

    @Override
    public final void Q(zd6 zd6Var, long j, long j2, int i) {
        ai2 ai2Var = (ai2) zd6Var;
        td6 td6Var = new td6(ai2Var.a, ai2Var.b, j);
        if (i != 0) {
            w4b w4bVar = ai2Var.r;
            td6Var.d = w4bVar.c;
            td6Var.e = w4bVar.d;
            td6Var.f = j2;
            td6Var.g = w4bVar.b;
        }
        this.w.w(new ud6(td6Var), ai2Var.c, this.b, ai2Var.d, ai2Var.e, ai2Var.f, ai2Var.h, ai2Var.n, i);
    }

    @Override
    public final void a() {
        this.L.post(this.J);
    }

    public final void c() {
        a7i.q(this.X);
        this.c0.getClass();
        this.d0.getClass();
    }

    @Override
    public final boolean d() {
        return this.s.R();
    }

    @Override
    public final void e() {
        fl5[] fl5VarArr;
        for (fl5 fl5Var : this.P) {
            fl5Var.G(true);
            jt3 jt3Var = fl5Var.h;
            if (jt3Var != null) {
                jt3Var.c(fl5Var.e);
                fl5Var.h = null;
                fl5Var.g = null;
            }
        }
    }

    @Override
    public final defpackage.xd6 g0(defpackage.zd6 r23, long r24, long r26, java.io.IOException r28, int r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gl5.g0(zd6, long, long, java.io.IOException, int):xd6");
    }

    @Override
    public final long h() {
        if (B()) {
            return this.k0;
        }
        if (this.n0) {
            return Long.MIN_VALUE;
        }
        return y().n;
    }

    public final boolean j(int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gl5.j(int):boolean");
    }

    public final j8f p(i8f[] i8fVarArr) {
        for (int i = 0; i < i8fVarArr.length; i++) {
            i8f i8fVar = i8fVarArr[i];
            qq4[] qq4VarArr = new qq4[i8fVar.a];
            for (int i2 = 0; i2 < i8fVar.a; i2++) {
                qq4 qq4Var = i8fVar.d[i2];
                int z = this.h.z(qq4Var);
                pq4 a = qq4Var.a();
                a.W = z;
                qq4VarArr[i2] = new qq4(a);
            }
            i8fVarArr[i] = new i8f(i8fVar.b, qq4VarArr);
        }
        return new j8f(i8fVarArr);
    }

    @Override
    public final void t(zd6 zd6Var, long j, long j2, boolean z) {
        ai2 ai2Var = (ai2) zd6Var;
        this.O = null;
        td6 td6Var = new td6(ai2Var.a, ai2Var.b, j);
        w4b w4bVar = ai2Var.r;
        td6Var.d = w4bVar.c;
        td6Var.e = w4bVar.d;
        td6Var.f = j2;
        td6Var.g = w4bVar.b;
        ud6 ud6Var = new ud6(td6Var);
        this.r.getClass();
        this.w.q(ud6Var, ai2Var.c, this.b, ai2Var.d, ai2Var.e, ai2Var.f, ai2Var.h, ai2Var.n);
        if (!z) {
            if (B() || this.Y == 0) {
                F();
            }
            if (this.Y > 0) {
                this.c.r(this);
            }
        }
    }

    @Override
    public final boolean u(defpackage.ie6 r69) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gl5.u(ie6):boolean");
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
        gk5 y = y();
        if (!y.b0) {
            ArrayList arrayList = this.H;
            if (arrayList.size() > 1) {
                y = (gk5) c50.g(2, arrayList);
            } else {
                y = null;
            }
        }
        if (y != null) {
            j = Math.max(j, y.n);
        }
        if (this.W) {
            for (fl5 fl5Var : this.P) {
                j = Math.max(j, fl5Var.s());
            }
        }
        return j;
    }

    @Override
    public final void w(long j) {
        int size;
        f17 f17Var = this.s;
        if (!f17Var.O() && !B()) {
            boolean R = f17Var.R();
            boolean z = false;
            ek5 ek5Var = this.d;
            ArrayList arrayList = this.H;
            List list = this.I;
            if (R) {
                ai2 ai2Var = this.O;
                ai2Var.getClass();
                if (!(ai2Var instanceof gk5) || j(arrayList.size() - 1)) {
                    long j2 = this.o0;
                    if (j2 == Long.MIN_VALUE || ai2Var.h < j2) {
                        if (ek5Var.o == null) {
                            z = ek5Var.s.g(j, ai2Var, list);
                        }
                        if (!z) {
                            return;
                        }
                    }
                    f17Var.o();
                    return;
                }
                return;
            }
            int size2 = list.size();
            while (size2 > 0 && ek5Var.c((gk5) list.get(size2 - 1)) == 2) {
                size2--;
            }
            if (size2 < list.size()) {
                x(size2);
            }
            int size3 = arrayList.size();
            if (ek5Var.o == null && ek5Var.s.length() >= 2) {
                size = ek5Var.s.k(j, list);
            } else {
                size = list.size();
            }
            int min = Math.min(size3, size);
            if (this.o0 != Long.MIN_VALUE) {
                while (min > 0 && ((gk5) arrayList.get(min - 1)).h >= this.o0) {
                    min--;
                    z = true;
                }
            }
            if (min < arrayList.size()) {
                x(min);
            }
            if (z) {
                this.k0 = -9223372036854775807L;
                this.n0 = true;
            }
        }
    }

    public final void x(int i) {
        ArrayList arrayList;
        a7i.q(!this.s.R());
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
        long j = y().n;
        gk5 gk5Var = (gk5) arrayList.get(i);
        pjf.d0(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.P.length; i2++) {
            this.P[i2].o(gk5Var.g(i2));
        }
        if (arrayList.isEmpty()) {
            this.k0 = Math.max(this.j0, gk5Var.h);
        } else {
            ((gk5) m1i.c(arrayList)).d0 = true;
        }
        this.n0 = false;
        this.w.E(gk5Var.h, this.U, j);
    }

    public final gk5 y() {
        return (gk5) c50.g(1, this.H);
    }

    @Override
    public final void S1(a3a a3aVar) {
    }
}
