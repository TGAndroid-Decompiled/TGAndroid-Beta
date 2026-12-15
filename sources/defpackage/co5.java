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
public final class co5 implements bh6, fh6, fha, bb4, r1a {
    public static final Set q0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList E;
    public final List F;
    public final zn5 G;
    public final zn5 H;
    public final Handler I;
    public final ArrayList J;
    public final Map K;
    public bk2 L;
    public bo5[] M;
    public int[] N;
    public final HashSet O;
    public final SparseIntArray P;
    public ao5 Q;
    public int R;
    public int S;
    public boolean T;
    public boolean U;
    public int V;
    public fs4 W;
    public fs4 X;
    public boolean Y;
    public tbc Z;
    public final String a;
    public Set a0;
    public final byte b;
    public int[] b0;
    public final ul4 c;
    public int c0;
    public final an5 d;
    public boolean d0;
    public final s37 e;
    public boolean[] e0;
    public final fs4 f;
    public boolean[] f0;
    public long g0;
    public final mu3 h;
    public long h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final ju3 n;
    public long n0;
    public eu3 o0;
    public cn5 p0;
    public final ohf r;
    public final s37 s;
    public final kq w;
    public final boolean x;
    public final oy y;

    public co5(String str, int i, ul4 ul4Var, an5 an5Var, Map map, s37 s37Var, long j, fs4 fs4Var, mu3 mu3Var, ju3 ju3Var, ohf ohfVar, kq kqVar, int i2, ni9 ni9Var) {
        s37 s37Var2;
        this.a = str;
        this.b = i;
        this.c = ul4Var;
        this.d = an5Var;
        this.K = map;
        this.e = s37Var;
        this.f = fs4Var;
        this.h = mu3Var;
        this.n = ju3Var;
        this.r = ohfVar;
        this.w = kqVar;
        this.x = i2;
        if (ni9Var != null) {
            s37Var2 = new s37(ni9Var, (byte) 5);
        } else {
            s37Var2 = new s37("Loader:HlsSampleStreamWrapper");
        }
        this.s = s37Var2;
        oy oyVar = new oy();
        oyVar.c = null;
        oyVar.b = false;
        oyVar.d = null;
        this.y = oyVar;
        this.N = new int[0];
        Set set = q0;
        this.O = new HashSet(set.size());
        this.P = new SparseIntArray(set.size());
        this.M = new bo5[0];
        this.f0 = new boolean[0];
        this.e0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.E = arrayList;
        this.F = DesugarCollections.unmodifiableList(arrayList);
        this.J = new ArrayList();
        this.G = new Runnable(this) {
            public final co5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                co5 co5Var = this.b;
                switch (b) {
                    case 0:
                        co5Var.E();
                        return;
                    default:
                        for (bo5 bo5Var : co5Var.M) {
                            bo5Var.K(co5Var.l0);
                        }
                        co5Var.T = true;
                        co5Var.E();
                        return;
                }
            }
        };
        this.H = new Runnable(this) {
            public final co5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                co5 co5Var = this.b;
                switch (b) {
                    case 0:
                        co5Var.E();
                        return;
                    default:
                        for (bo5 bo5Var : co5Var.M) {
                            bo5Var.K(co5Var.l0);
                        }
                        co5Var.T = true;
                        co5Var.E();
                        return;
                }
            }
        };
        this.I = gmc.q(null);
        this.g0 = j;
        this.h0 = j;
        this.l0 = Long.MIN_VALUE;
    }

    public static int B(int i) {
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

    public static mr3 o(int i, int i2) {
        zpd.f("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new mr3();
    }

    public static fs4 x(fs4 fs4Var, fs4 fs4Var2, boolean z) {
        String b;
        int i;
        int i2;
        if (fs4Var == null) {
            return fs4Var2;
        }
        String str = fs4Var.l;
        String str2 = fs4Var2.t;
        int h = qm7.h(str2);
        if (gmc.v(h, str) == 1) {
            b = gmc.w(h, str);
            str2 = qm7.d(b);
        } else {
            b = qm7.b(str, str2);
        }
        fs4Var2.o = fs4Var.o;
        fs4Var2.p = fs4Var.p;
        fs4Var2.q = fs4Var.q;
        fs4Var2.r = fs4Var.r;
        es4 a = fs4Var2.a();
        a.a = fs4Var.a;
        a.b = fs4Var.b;
        a.c = wu5.q(fs4Var.c);
        a.d = fs4Var.d;
        a.e = fs4Var.e;
        a.f = fs4Var.f;
        if (z) {
            i = fs4Var.i;
        } else {
            i = -1;
        }
        a.i = i;
        if (z) {
            i2 = fs4Var.j;
        } else {
            i2 = -1;
        }
        a.j = i2;
        a.k = b;
        a.q = fs4Var.q;
        a.o = fs4Var.p;
        a.n = fs4Var.o;
        a.p = fs4Var.r;
        if (h == 2) {
            a.z = fs4Var.A;
            a.A = fs4Var.B;
            a.a(fs4Var.F);
        }
        if (str2 != null) {
            a.s = qm7.n(str2);
        }
        int i3 = fs4Var.N;
        if (i3 != -1 && h == 1) {
            a.M = i3;
        }
        hm7 hm7Var = fs4Var.m;
        if (hm7Var != null) {
            hm7 hm7Var2 = fs4Var2.m;
            if (hm7Var2 != null) {
                hm7Var = hm7Var2.b(hm7Var);
            }
            a.l = hm7Var;
        }
        return new fs4(a);
    }

    public final cn5 A() {
        return (cn5) o40.h(1, this.E);
    }

    @Override
    public final void C() {
        this.m0 = true;
        this.I.post(this.H);
    }

    public final boolean D() {
        if (this.h0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    public final void E() {
        boolean z;
        int i;
        fs4 x;
        if (!this.Y && this.b0 == null && this.T) {
            int i2 = 0;
            for (bo5 bo5Var : this.M) {
                if (bo5Var.y() == null) {
                    return;
                }
            }
            tbc tbcVar = this.Z;
            if (tbcVar != null) {
                int i3 = tbcVar.a;
                int[] iArr = new int[i3];
                this.b0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        bo5[] bo5VarArr = this.M;
                        if (i5 < bo5VarArr.length) {
                            fs4 y = bo5VarArr[i5].y();
                            y.getClass();
                            fs4 fs4Var = this.Z.a(i4).d[0];
                            String str = y.t;
                            String str2 = fs4Var.t;
                            int h = qm7.h(str);
                            if (h != 3) {
                                if (h == qm7.h(str2)) {
                                    break;
                                }
                                i5++;
                            } else {
                                if (!Objects.equals(str, str2)) {
                                    continue;
                                } else if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == fs4Var.T) {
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
                    ((yn5) obj).c();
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
                fs4 y2 = this.M[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (qm7.m(str3)) {
                    i9 = 2;
                } else if (!qm7.i(str3)) {
                    if (qm7.l(str3)) {
                        i9 = 3;
                    } else {
                        i9 = -2;
                    }
                }
                if (B(i9) > B(i8)) {
                    i7 = i6;
                    i8 = i9;
                } else if (i9 == i8 && i7 != -1) {
                    i7 = -1;
                }
                i6++;
            }
            sbc sbcVar = this.d.i;
            int i10 = sbcVar.a;
            this.c0 = -1;
            this.b0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.b0[i11] = i11;
            }
            sbc[] sbcVarArr = new sbc[length];
            int i12 = 0;
            while (i12 < length) {
                fs4 y3 = this.M[i12].y();
                y3.getClass();
                fs4 fs4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    fs4[] fs4VarArr = new fs4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        fs4 fs4Var3 = sbcVar.d[i13];
                        if (i8 == 1 && fs4Var2 != null) {
                            fs4Var3 = fs4Var3.d(fs4Var2);
                        }
                        if (i10 == 1) {
                            x = y3.d(fs4Var3);
                        } else {
                            x = x(fs4Var3, y3, true);
                        }
                        fs4VarArr[i13] = x;
                    }
                    sbcVarArr[i12] = new sbc(str4, fs4VarArr);
                    this.c0 = i12;
                    i = 0;
                } else {
                    fs4Var2 = (i8 == 2 && qm7.i(y3.t)) ? null : null;
                    StringBuilder m = o40.m(str4, ":muxed:");
                    m.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = m.toString();
                    i = 0;
                    es4 a = x(fs4Var2, y3, false).a();
                    a.m = str4;
                    sbcVarArr[i12] = new sbc(sb, new fs4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.Z = t(sbcVarArr);
            if (this.a0 == null) {
                z = 1;
            } else {
                z = i14;
            }
            a7f.p(z);
            this.a0 = Collections.EMPTY_SET;
            this.U = true;
            this.c.w();
        }
    }

    public final void F() {
        this.s.b();
        an5 an5Var = this.d;
        ti0 ti0Var = an5Var.o;
        if (ti0Var == null) {
            Uri uri = an5Var.p;
            if (uri != null && uri.equals(an5Var.q)) {
                an5Var.g.j(an5Var.p);
                return;
            }
            return;
        }
        throw ti0Var;
    }

    public final void G(sbc[] sbcVarArr, int... iArr) {
        this.Z = t(sbcVarArr);
        this.a0 = new HashSet();
        for (int i : iArr) {
            this.a0.add(this.Z.a(i));
        }
        this.c0 = 0;
        this.I.post(new ub5(this.c, (byte) 15));
        this.U = true;
    }

    public final void H() {
        for (bo5 bo5Var : this.M) {
            bo5Var.G(this.i0);
        }
        this.i0 = false;
    }

    public final boolean I(long j, boolean z) {
        cn5 cn5Var;
        boolean z2;
        boolean J;
        this.g0 = j;
        if (D()) {
            this.h0 = j;
            return true;
        }
        boolean z3 = this.d.r;
        ArrayList arrayList = this.E;
        if (z3) {
            for (int i = 0; i < arrayList.size(); i++) {
                cn5Var = (cn5) arrayList.get(i);
                if (cn5Var.h == j) {
                    break;
                }
            }
        }
        cn5Var = null;
        if (this.T && !z && !arrayList.isEmpty()) {
            int length = this.M.length;
            for (int i2 = 0; i2 < length; i2++) {
                bo5 bo5Var = this.M[i2];
                if (cn5Var != null) {
                    J = bo5Var.I(cn5Var.g(i2));
                } else {
                    long g = g();
                    if (g != Long.MIN_VALUE && j >= g) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    J = bo5Var.J(j, z2);
                }
                if (J || (!this.f0[i2] && this.d0)) {
                }
            }
            return false;
        }
        this.h0 = j;
        this.k0 = false;
        arrayList.clear();
        s37 s37Var = this.s;
        if (s37Var.Y()) {
            if (this.T) {
                for (bo5 bo5Var2 : this.M) {
                    bo5Var2.l();
                }
            }
            s37Var.s();
            return true;
        }
        s37Var.d = null;
        H();
        return true;
    }

    @Override
    public final void a() {
        this.I.post(this.G);
    }

    public final void b() {
        a7f.p(this.U);
        this.Z.getClass();
        this.a0.getClass();
    }

    @Override
    public final void c() {
        bo5[] bo5VarArr;
        for (bo5 bo5Var : this.M) {
            bo5Var.G(true);
            gu3 gu3Var = bo5Var.h;
            if (gu3Var != null) {
                gu3Var.c(bo5Var.e);
                bo5Var.h = null;
                bo5Var.g = null;
            }
        }
    }

    @Override
    public final boolean d() {
        return this.s.Y();
    }

    @Override
    public final long g() {
        if (D()) {
            return this.h0;
        }
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        return A().n;
    }

    @Override
    public final void i(eh6 eh6Var, long j, long j2, boolean z) {
        bk2 bk2Var = (bk2) eh6Var;
        this.L = null;
        yg6 yg6Var = new yg6(bk2Var.a, bk2Var.b, j);
        ubb ubbVar = bk2Var.r;
        yg6Var.d = ubbVar.c;
        yg6Var.e = ubbVar.d;
        yg6Var.f = j2;
        yg6Var.g = ubbVar.b;
        zg6 zg6Var = new zg6(yg6Var);
        this.r.getClass();
        this.w.o(zg6Var, bk2Var.c, this.b, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n);
        if (!z) {
            if (D() || this.V == 0) {
                H();
            }
            if (this.V > 0) {
                this.c.c(this);
            }
        }
    }

    public final boolean j(int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.co5.j(int):boolean");
    }

    @Override
    public final void l(eh6 eh6Var, long j, long j2) {
        bk2 bk2Var = (bk2) eh6Var;
        this.L = null;
        if (bk2Var instanceof wm5) {
            wm5 wm5Var = (wm5) bk2Var;
            byte[] bArr = wm5Var.s;
            an5 an5Var = this.d;
            an5Var.n = bArr;
            t64 t64Var = an5Var.k;
            Uri uri = wm5Var.b.a;
            byte[] bArr2 = wm5Var.x;
            bArr2.getClass();
            uri.getClass();
            byte[] bArr3 = (byte[]) ((nv4) t64Var.a).put(uri, bArr2);
        }
        yg6 yg6Var = new yg6(bk2Var.a, bk2Var.b, j);
        ubb ubbVar = bk2Var.r;
        yg6Var.d = ubbVar.c;
        yg6Var.e = ubbVar.d;
        yg6Var.f = j2;
        yg6Var.g = ubbVar.b;
        zg6 zg6Var = new zg6(yg6Var);
        this.r.getClass();
        this.w.q(zg6Var, bk2Var.c, this.b, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n);
        if (!this.U) {
            mh6 mh6Var = new mh6();
            mh6Var.a = this.g0;
            u(new nh6(mh6Var));
            return;
        }
        this.c.c(this);
    }

    @Override
    public final wbc m0(int i, int i2) {
        cn5 cn5Var;
        Integer valueOf = Integer.valueOf(i2);
        Set set = q0;
        boolean contains = set.contains(valueOf);
        boolean z = false;
        HashSet hashSet = this.O;
        SparseIntArray sparseIntArray = this.P;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            a7f.f(set.contains(Integer.valueOf(i2)));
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
            r5 = new bo5(this.e, this.h, this.n, this.K);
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
                r5.F = cn5Var.w;
            }
            r5.f = this;
            int i5 = length + 1;
            int[] copyOf = Arrays.copyOf(this.N, i5);
            this.N = copyOf;
            copyOf[length] = i;
            bo5[] bo5VarArr = this.M;
            String str = gmc.a;
            ?? copyOf2 = Arrays.copyOf(bo5VarArr, bo5VarArr.length + 1);
            copyOf2[bo5VarArr.length] = r5;
            this.M = (bo5[]) copyOf2;
            boolean[] copyOf3 = Arrays.copyOf(this.f0, i5);
            this.f0 = copyOf3;
            copyOf3[length] = z;
            this.d0 |= z;
            hashSet.add(Integer.valueOf(i2));
            sparseIntArray.append(i2, length);
            if (B(i2) > B(this.R)) {
                this.S = length;
                this.R = i2;
            }
            this.e0 = Arrays.copyOf(this.e0, i5);
        }
        if (i2 == 5) {
            ao5 ao5Var = this.Q;
            if (ao5Var == null) {
                ao5 ao5Var2 = new ao5(r5, this.x ? 1 : 0);
                this.Q = ao5Var2;
                return ao5Var2;
            }
            return ao5Var;
        }
        return r5;
    }

    @Override
    public final void r(eh6 eh6Var, long j, long j2, int i) {
        bk2 bk2Var = (bk2) eh6Var;
        yg6 yg6Var = new yg6(bk2Var.a, bk2Var.b, j);
        if (i != 0) {
            ubb ubbVar = bk2Var.r;
            yg6Var.d = ubbVar.c;
            yg6Var.e = ubbVar.d;
            yg6Var.f = j2;
            yg6Var.g = ubbVar.b;
        }
        this.w.u(new zg6(yg6Var), bk2Var.c, this.b, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n, i);
    }

    public final tbc t(sbc[] sbcVarArr) {
        for (int i = 0; i < sbcVarArr.length; i++) {
            sbc sbcVar = sbcVarArr[i];
            fs4[] fs4VarArr = new fs4[sbcVar.a];
            for (int i2 = 0; i2 < sbcVar.a; i2++) {
                fs4 fs4Var = sbcVar.d[i2];
                int o = this.h.o(fs4Var);
                es4 a = fs4Var.a();
                a.W = o;
                fs4VarArr[i2] = new fs4(a);
            }
            sbcVarArr[i] = new sbc(sbcVar.b, fs4VarArr);
        }
        return new tbc(sbcVarArr);
    }

    @Override
    public final boolean u(defpackage.nh6 r69) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.co5.u(nh6):boolean");
    }

    @Override
    public final long v() {
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        if (D()) {
            return this.h0;
        }
        long j = this.g0;
        cn5 A = A();
        if (!A.Y) {
            ArrayList arrayList = this.E;
            if (arrayList.size() > 1) {
                A = (cn5) o40.h(2, arrayList);
            } else {
                A = null;
            }
        }
        if (A != null) {
            j = Math.max(j, A.n);
        }
        if (this.T) {
            for (bo5 bo5Var : this.M) {
                j = Math.max(j, bo5Var.s());
            }
        }
        return j;
    }

    @Override
    public final void w(long j) {
        int size;
        s37 s37Var = this.s;
        if (!s37Var.T() && !D()) {
            boolean Y = s37Var.Y();
            boolean z = false;
            an5 an5Var = this.d;
            ArrayList arrayList = this.E;
            List list = this.F;
            if (Y) {
                bk2 bk2Var = this.L;
                bk2Var.getClass();
                if (!(bk2Var instanceof cn5) || j(arrayList.size() - 1)) {
                    long j2 = this.l0;
                    if (j2 == Long.MIN_VALUE || bk2Var.h < j2) {
                        if (an5Var.o == null) {
                            z = an5Var.s.g(j, bk2Var, list);
                        }
                        if (!z) {
                            return;
                        }
                    }
                    s37Var.s();
                    return;
                }
                return;
            }
            int size2 = list.size();
            while (size2 > 0 && an5Var.c((cn5) list.get(size2 - 1)) == 2) {
                size2--;
            }
            if (size2 < list.size()) {
                y(size2);
            }
            int size3 = arrayList.size();
            if (an5Var.o == null && an5Var.s.length() >= 2) {
                size = an5Var.s.k(j, list);
            } else {
                size = list.size();
            }
            int min = Math.min(size3, size);
            if (this.l0 != Long.MIN_VALUE) {
                while (min > 0 && ((cn5) arrayList.get(min - 1)).h >= this.l0) {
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
        a7f.p(!this.s.Y());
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
        long j = A().n;
        cn5 cn5Var = (cn5) arrayList.get(i);
        gmc.Y(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.M.length; i2++) {
            this.M[i2].o(cn5Var.g(i2));
        }
        if (arrayList.isEmpty()) {
            this.h0 = Math.max(this.g0, cn5Var.h);
        } else {
            ((cn5) b1f.b(arrayList)).a0 = true;
        }
        this.k0 = false;
        this.w.A(cn5Var.h, this.R, j);
    }

    @Override
    public final defpackage.ch6 z(defpackage.eh6 r23, long r24, long r26, java.io.IOException r28, int r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.co5.z(eh6, long, long, java.io.IOException, int):ch6");
    }

    @Override
    public final void w0(u7a u7aVar) {
    }
}
