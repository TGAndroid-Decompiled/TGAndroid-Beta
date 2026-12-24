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
public final class so5 implements sh6, wh6, hja, bb4, q3a {
    public static final Set q0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList E;
    public final List F;
    public final po5 G;
    public final po5 H;
    public final Handler I;
    public final ArrayList J;
    public final Map K;
    public bk2 L;
    public ro5[] M;
    public int[] N;
    public final HashSet O;
    public final SparseIntArray P;
    public qo5 Q;
    public int R;
    public int S;
    public boolean T;
    public boolean U;
    public int V;
    public is4 W;
    public is4 X;
    public boolean Y;
    public tec Z;
    public final String a;
    public Set a0;
    public final byte b;
    public int[] b0;
    public final pr4 c;
    public int c0;
    public final qn5 d;
    public boolean d0;
    public final ue3 e;
    public boolean[] e0;
    public final is4 f;
    public boolean[] f0;
    public long g0;
    public final qu3 h;
    public long h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final nu3 n;
    public long n0;
    public iu3 o0;
    public sn5 p0;
    public final llf r;
    public final b57 s;
    public final kq w;
    public final boolean x;
    public final oy y;

    public so5(String str, int i, pr4 pr4Var, qn5 qn5Var, Map map, ue3 ue3Var, long j, is4 is4Var, qu3 qu3Var, nu3 nu3Var, llf llfVar, kq kqVar, int i2, ok9 ok9Var) {
        b57 b57Var;
        this.a = str;
        this.b = i;
        this.c = pr4Var;
        this.d = qn5Var;
        this.K = map;
        this.e = ue3Var;
        this.f = is4Var;
        this.h = qu3Var;
        this.n = nu3Var;
        this.r = llfVar;
        this.w = kqVar;
        this.x = i2;
        if (ok9Var != null) {
            b57Var = new b57(ok9Var, (byte) 5);
        } else {
            b57Var = new b57("Loader:HlsSampleStreamWrapper");
        }
        this.s = b57Var;
        oy oyVar = new oy();
        oyVar.c = null;
        oyVar.b = false;
        oyVar.d = null;
        this.y = oyVar;
        this.N = new int[0];
        Set set = q0;
        this.O = new HashSet(set.size());
        this.P = new SparseIntArray(set.size());
        this.M = new ro5[0];
        this.f0 = new boolean[0];
        this.e0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.E = arrayList;
        this.F = DesugarCollections.unmodifiableList(arrayList);
        this.J = new ArrayList();
        this.G = new Runnable(this) {
            public final so5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                so5 so5Var = this.b;
                switch (b) {
                    case 0:
                        so5Var.C();
                        return;
                    default:
                        for (ro5 ro5Var : so5Var.M) {
                            ro5Var.K(so5Var.l0);
                        }
                        so5Var.T = true;
                        so5Var.C();
                        return;
                }
            }
        };
        this.H = new Runnable(this) {
            public final so5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                so5 so5Var = this.b;
                switch (b) {
                    case 0:
                        so5Var.C();
                        return;
                    default:
                        for (ro5 ro5Var : so5Var.M) {
                            ro5Var.K(so5Var.l0);
                        }
                        so5Var.T = true;
                        so5Var.C();
                        return;
                }
            }
        };
        this.I = spc.q(null);
        this.g0 = j;
        this.h0 = j;
        this.l0 = Long.MIN_VALUE;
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

    public static sr3 o(int i, int i2) {
        rtd.f("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new sr3();
    }

    public static is4 x(is4 is4Var, is4 is4Var2, boolean z) {
        String b;
        int i;
        int i2;
        if (is4Var == null) {
            return is4Var2;
        }
        String str = is4Var.l;
        String str2 = is4Var2.t;
        int h = yn7.h(str2);
        if (spc.v(h, str) == 1) {
            b = spc.w(h, str);
            str2 = yn7.d(b);
        } else {
            b = yn7.b(str, str2);
        }
        is4Var2.o = is4Var.o;
        is4Var2.p = is4Var.p;
        is4Var2.q = is4Var.q;
        is4Var2.r = is4Var.r;
        hs4 a = is4Var2.a();
        a.a = is4Var.a;
        a.b = is4Var.b;
        a.c = lv5.q(is4Var.c);
        a.d = is4Var.d;
        a.e = is4Var.e;
        a.f = is4Var.f;
        if (z) {
            i = is4Var.i;
        } else {
            i = -1;
        }
        a.i = i;
        if (z) {
            i2 = is4Var.j;
        } else {
            i2 = -1;
        }
        a.j = i2;
        a.k = b;
        a.q = is4Var.q;
        a.o = is4Var.p;
        a.n = is4Var.o;
        a.p = is4Var.r;
        if (h == 2) {
            a.z = is4Var.A;
            a.A = is4Var.B;
            a.a(is4Var.F);
        }
        if (str2 != null) {
            a.s = yn7.n(str2);
        }
        int i3 = is4Var.N;
        if (i3 != -1 && h == 1) {
            a.M = i3;
        }
        pn7 pn7Var = is4Var.m;
        if (pn7Var != null) {
            pn7 pn7Var2 = is4Var2.m;
            if (pn7Var2 != null) {
                pn7Var = pn7Var2.b(pn7Var);
            }
            a.l = pn7Var;
        }
        return new is4(a);
    }

    public final boolean B() {
        if (this.h0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    public final void C() {
        boolean z;
        int i;
        is4 x;
        if (!this.Y && this.b0 == null && this.T) {
            int i2 = 0;
            for (ro5 ro5Var : this.M) {
                if (ro5Var.y() == null) {
                    return;
                }
            }
            tec tecVar = this.Z;
            if (tecVar != null) {
                int i3 = tecVar.a;
                int[] iArr = new int[i3];
                this.b0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        ro5[] ro5VarArr = this.M;
                        if (i5 < ro5VarArr.length) {
                            is4 y = ro5VarArr[i5].y();
                            y.getClass();
                            is4 is4Var = this.Z.a(i4).d[0];
                            String str = y.t;
                            String str2 = is4Var.t;
                            int h = yn7.h(str);
                            if (h != 3) {
                                if (h == yn7.h(str2)) {
                                    break;
                                }
                                i5++;
                            } else {
                                if (!Objects.equals(str, str2)) {
                                    continue;
                                } else if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == is4Var.T) {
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
                    ((oo5) obj).b();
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
                is4 y2 = this.M[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (yn7.m(str3)) {
                    i9 = 2;
                } else if (!yn7.i(str3)) {
                    if (yn7.l(str3)) {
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
            sec secVar = this.d.i;
            int i10 = secVar.a;
            this.c0 = -1;
            this.b0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.b0[i11] = i11;
            }
            sec[] secVarArr = new sec[length];
            int i12 = 0;
            while (i12 < length) {
                is4 y3 = this.M[i12].y();
                y3.getClass();
                is4 is4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    is4[] is4VarArr = new is4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        is4 is4Var3 = secVar.d[i13];
                        if (i8 == 1 && is4Var2 != null) {
                            is4Var3 = is4Var3.d(is4Var2);
                        }
                        if (i10 == 1) {
                            x = y3.d(is4Var3);
                        } else {
                            x = x(is4Var3, y3, true);
                        }
                        is4VarArr[i13] = x;
                    }
                    secVarArr[i12] = new sec(str4, is4VarArr);
                    this.c0 = i12;
                    i = 0;
                } else {
                    is4Var2 = (i8 == 2 && yn7.i(y3.t)) ? null : null;
                    StringBuilder m = o40.m(str4, ":muxed:");
                    m.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = m.toString();
                    i = 0;
                    hs4 a = x(is4Var2, y3, false).a();
                    a.m = str4;
                    secVarArr[i12] = new sec(sb, new is4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.Z = r(secVarArr);
            if (this.a0 == null) {
                z = 1;
            } else {
                z = i14;
            }
            vaf.p(z);
            this.a0 = Collections.EMPTY_SET;
            this.U = true;
            this.c.w();
        }
    }

    public final void D() {
        this.s.f();
        qn5 qn5Var = this.d;
        ti0 ti0Var = qn5Var.o;
        if (ti0Var == null) {
            Uri uri = qn5Var.p;
            if (uri != null && uri.equals(qn5Var.q)) {
                qn5Var.g.j(qn5Var.p);
                return;
            }
            return;
        }
        throw ti0Var;
    }

    public final void E(sec[] secVarArr, int... iArr) {
        this.Z = r(secVarArr);
        this.a0 = new HashSet();
        for (int i : iArr) {
            this.a0.add(this.Z.a(i));
        }
        this.c0 = 0;
        this.I.post(new ya5(this.c, (byte) 16));
        this.U = true;
    }

    public final void F() {
        for (ro5 ro5Var : this.M) {
            ro5Var.G(this.i0);
        }
        this.i0 = false;
    }

    public final boolean G(long j, boolean z) {
        sn5 sn5Var;
        boolean z2;
        boolean J;
        this.g0 = j;
        if (B()) {
            this.h0 = j;
            return true;
        }
        boolean z3 = this.d.r;
        ArrayList arrayList = this.E;
        if (z3) {
            for (int i = 0; i < arrayList.size(); i++) {
                sn5Var = (sn5) arrayList.get(i);
                if (sn5Var.h == j) {
                    break;
                }
            }
        }
        sn5Var = null;
        if (this.T && !z && !arrayList.isEmpty()) {
            int length = this.M.length;
            for (int i2 = 0; i2 < length; i2++) {
                ro5 ro5Var = this.M[i2];
                if (sn5Var != null) {
                    J = ro5Var.I(sn5Var.g(i2));
                } else {
                    long h = h();
                    if (h != Long.MIN_VALUE && j >= h) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    J = ro5Var.J(j, z2);
                }
                if (J || (!this.f0[i2] && this.d0)) {
                }
            }
            return false;
        }
        this.h0 = j;
        this.k0 = false;
        arrayList.clear();
        b57 b57Var = this.s;
        if (b57Var.a0()) {
            if (this.T) {
                for (ro5 ro5Var2 : this.M) {
                    ro5Var2.l();
                }
            }
            b57Var.n();
            return true;
        }
        b57Var.d = null;
        F();
        return true;
    }

    @Override
    public final defpackage.th6 K(defpackage.vh6 r23, long r24, long r26, java.io.IOException r28, int r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.so5.K(vh6, long, long, java.io.IOException, int):th6");
    }

    @Override
    public final void a() {
        this.I.post(this.G);
    }

    @Override
    public final void b() {
        ro5[] ro5VarArr;
        for (ro5 ro5Var : this.M) {
            ro5Var.G(true);
            ku3 ku3Var = ro5Var.h;
            if (ku3Var != null) {
                ku3Var.c(ro5Var.e);
                ro5Var.h = null;
                ro5Var.g = null;
            }
        }
    }

    @Override
    public final void d(vh6 vh6Var, long j, long j2, boolean z) {
        bk2 bk2Var = (bk2) vh6Var;
        this.L = null;
        ph6 ph6Var = new ph6(bk2Var.a, bk2Var.b, j);
        udb udbVar = bk2Var.r;
        ph6Var.d = udbVar.c;
        ph6Var.e = udbVar.d;
        ph6Var.f = j2;
        ph6Var.g = udbVar.b;
        qh6 qh6Var = new qh6(ph6Var);
        this.r.getClass();
        this.w.p(qh6Var, bk2Var.c, this.b, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n);
        if (!z) {
            if (B() || this.V == 0) {
                F();
            }
            if (this.V > 0) {
                this.c.f(this);
            }
        }
    }

    public final void f() {
        vaf.p(this.U);
        this.Z.getClass();
        this.a0.getClass();
    }

    @Override
    public final boolean g() {
        return this.s.a0();
    }

    @Override
    public final long h() {
        if (B()) {
            return this.h0;
        }
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        return z().n;
    }

    public final boolean j(int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.so5.j(int):boolean");
    }

    @Override
    public final void j0() {
        this.m0 = true;
        this.I.post(this.H);
    }

    @Override
    public final void m(vh6 vh6Var, long j, long j2) {
        bk2 bk2Var = (bk2) vh6Var;
        this.L = null;
        if (bk2Var instanceof mn5) {
            mn5 mn5Var = (mn5) bk2Var;
            byte[] bArr = mn5Var.s;
            qn5 qn5Var = this.d;
            qn5Var.n = bArr;
            zd3 zd3Var = qn5Var.k;
            Uri uri = mn5Var.b.a;
            byte[] bArr2 = mn5Var.x;
            bArr2.getClass();
            uri.getClass();
            byte[] bArr3 = (byte[]) ((xv4) zd3Var.a).put(uri, bArr2);
        }
        ph6 ph6Var = new ph6(bk2Var.a, bk2Var.b, j);
        udb udbVar = bk2Var.r;
        ph6Var.d = udbVar.c;
        ph6Var.e = udbVar.d;
        ph6Var.f = j2;
        ph6Var.g = udbVar.b;
        qh6 qh6Var = new qh6(ph6Var);
        this.r.getClass();
        this.w.r(qh6Var, bk2Var.c, this.b, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n);
        if (!this.U) {
            di6 di6Var = new di6();
            di6Var.a = this.g0;
            t(new ei6(di6Var));
            return;
        }
        this.c.f(this);
    }

    public final tec r(sec[] secVarArr) {
        for (int i = 0; i < secVarArr.length; i++) {
            sec secVar = secVarArr[i];
            is4[] is4VarArr = new is4[secVar.a];
            for (int i2 = 0; i2 < secVar.a; i2++) {
                is4 is4Var = secVar.d[i2];
                int v = this.h.v(is4Var);
                hs4 a = is4Var.a();
                a.W = v;
                is4VarArr[i2] = new is4(a);
            }
            secVarArr[i] = new sec(secVar.b, is4VarArr);
        }
        return new tec(secVarArr);
    }

    @Override
    public final wec r0(int i, int i2) {
        sn5 sn5Var;
        Integer valueOf = Integer.valueOf(i2);
        Set set = q0;
        boolean contains = set.contains(valueOf);
        boolean z = false;
        HashSet hashSet = this.O;
        SparseIntArray sparseIntArray = this.P;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            vaf.f(set.contains(Integer.valueOf(i2)));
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
            r5 = new ro5(this.e, this.h, this.n, this.K);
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
                r5.F = sn5Var.w;
            }
            r5.f = this;
            int i5 = length + 1;
            int[] copyOf = Arrays.copyOf(this.N, i5);
            this.N = copyOf;
            copyOf[length] = i;
            ro5[] ro5VarArr = this.M;
            String str = spc.a;
            ?? copyOf2 = Arrays.copyOf(ro5VarArr, ro5VarArr.length + 1);
            copyOf2[ro5VarArr.length] = r5;
            this.M = (ro5[]) copyOf2;
            boolean[] copyOf3 = Arrays.copyOf(this.f0, i5);
            this.f0 = copyOf3;
            copyOf3[length] = z;
            this.d0 |= z;
            hashSet.add(Integer.valueOf(i2));
            sparseIntArray.append(i2, length);
            if (A(i2) > A(this.R)) {
                this.S = length;
                this.R = i2;
            }
            this.e0 = Arrays.copyOf(this.e0, i5);
        }
        if (i2 == 5) {
            qo5 qo5Var = this.Q;
            if (qo5Var == null) {
                qo5 qo5Var2 = new qo5(r5, this.x ? 1 : 0);
                this.Q = qo5Var2;
                return qo5Var2;
            }
            return qo5Var;
        }
        return r5;
    }

    @Override
    public final boolean t(defpackage.ei6 r69) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.so5.t(ei6):boolean");
    }

    @Override
    public final void u(vh6 vh6Var, long j, long j2, int i) {
        bk2 bk2Var = (bk2) vh6Var;
        ph6 ph6Var = new ph6(bk2Var.a, bk2Var.b, j);
        if (i != 0) {
            udb udbVar = bk2Var.r;
            ph6Var.d = udbVar.c;
            ph6Var.e = udbVar.d;
            ph6Var.f = j2;
            ph6Var.g = udbVar.b;
        }
        this.w.v(new qh6(ph6Var), bk2Var.c, this.b, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n, i);
    }

    @Override
    public final long v() {
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        if (B()) {
            return this.h0;
        }
        long j = this.g0;
        sn5 z = z();
        if (!z.Y) {
            ArrayList arrayList = this.E;
            if (arrayList.size() > 1) {
                z = (sn5) o40.h(2, arrayList);
            } else {
                z = null;
            }
        }
        if (z != null) {
            j = Math.max(j, z.n);
        }
        if (this.T) {
            for (ro5 ro5Var : this.M) {
                j = Math.max(j, ro5Var.s());
            }
        }
        return j;
    }

    @Override
    public final void w(long j) {
        int size;
        b57 b57Var = this.s;
        if (!b57Var.W() && !B()) {
            boolean a0 = b57Var.a0();
            boolean z = false;
            qn5 qn5Var = this.d;
            ArrayList arrayList = this.E;
            List list = this.F;
            if (a0) {
                bk2 bk2Var = this.L;
                bk2Var.getClass();
                if (!(bk2Var instanceof sn5) || j(arrayList.size() - 1)) {
                    long j2 = this.l0;
                    if (j2 == Long.MIN_VALUE || bk2Var.h < j2) {
                        if (qn5Var.o == null) {
                            z = qn5Var.s.g(j, bk2Var, list);
                        }
                        if (!z) {
                            return;
                        }
                    }
                    b57Var.n();
                    return;
                }
                return;
            }
            int size2 = list.size();
            while (size2 > 0 && qn5Var.c((sn5) list.get(size2 - 1)) == 2) {
                size2--;
            }
            if (size2 < list.size()) {
                y(size2);
            }
            int size3 = arrayList.size();
            if (qn5Var.o == null && qn5Var.s.length() >= 2) {
                size = qn5Var.s.k(j, list);
            } else {
                size = list.size();
            }
            int min = Math.min(size3, size);
            if (this.l0 != Long.MIN_VALUE) {
                while (min > 0 && ((sn5) arrayList.get(min - 1)).h >= this.l0) {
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
        vaf.p(!this.s.a0());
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
        long j = z().n;
        sn5 sn5Var = (sn5) arrayList.get(i);
        spc.Y(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.M.length; i2++) {
            this.M[i2].o(sn5Var.g(i2));
        }
        if (arrayList.isEmpty()) {
            this.h0 = Math.max(this.g0, sn5Var.h);
        } else {
            ((sn5) t4f.b(arrayList)).a0 = true;
        }
        this.k0 = false;
        this.w.B(sn5Var.h, this.R, j);
    }

    public final sn5 z() {
        return (sn5) o40.h(1, this.E);
    }

    @Override
    public final void u0(v9a v9aVar) {
    }
}
