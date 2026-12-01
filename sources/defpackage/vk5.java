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
public final class vk5 implements qd6, ud6, gda, m94, rx9 {
    public static final Set q0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList E;
    public final List F;
    public final sk5 G;
    public final sk5 H;
    public final Handler I;
    public final ArrayList J;
    public final Map K;
    public ti2 L;
    public uk5[] M;
    public int[] N;
    public final HashSet O;
    public final SparseIntArray P;
    public tk5 Q;
    public int R;
    public int S;
    public boolean T;
    public boolean U;
    public int V;
    public jq4 W;
    public jq4 X;
    public boolean Y;
    public z6c Z;
    public final String a;
    public Set a0;
    public final byte b;
    public int[] b0;
    public final th4 c;
    public int c0;
    public final sj5 d;
    public boolean d0;
    public final u07 e;
    public boolean[] e0;
    public final jq4 f;
    public boolean[] f0;
    public long g0;
    public final ws3 h;
    public long h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final ts3 n;
    public long n0;
    public os3 o0;
    public vj5 p0;
    public final rcf r;
    public final u07 s;
    public final jp w;
    public final boolean x;
    public final px y;

    public vk5(String str, int i, th4 th4Var, sj5 sj5Var, Map map, u07 u07Var, long j, jq4 jq4Var, ws3 ws3Var, ts3 ts3Var, rcf rcfVar, jp jpVar, int i2, le9 le9Var) {
        u07 u07Var2;
        this.a = str;
        this.b = i;
        this.c = th4Var;
        this.d = sj5Var;
        this.K = map;
        this.e = u07Var;
        this.f = jq4Var;
        this.h = ws3Var;
        this.n = ts3Var;
        this.r = rcfVar;
        this.w = jpVar;
        this.x = i2;
        if (le9Var != null) {
            u07Var2 = new u07(le9Var, (byte) 5);
        } else {
            u07Var2 = new u07("Loader:HlsSampleStreamWrapper");
        }
        this.s = u07Var2;
        px pxVar = new px();
        pxVar.c = null;
        pxVar.b = false;
        pxVar.d = null;
        this.y = pxVar;
        this.N = new int[0];
        Set set = q0;
        this.O = new HashSet(set.size());
        this.P = new SparseIntArray(set.size());
        this.M = new uk5[0];
        this.f0 = new boolean[0];
        this.e0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.E = arrayList;
        this.F = DesugarCollections.unmodifiableList(arrayList);
        this.J = new ArrayList();
        this.G = new Runnable(this) {
            public final vk5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                vk5 vk5Var = this.b;
                switch (b) {
                    case 0:
                        vk5Var.A();
                        return;
                    default:
                        for (uk5 uk5Var : vk5Var.M) {
                            uk5Var.K(vk5Var.l0);
                        }
                        vk5Var.T = true;
                        vk5Var.A();
                        return;
                }
            }
        };
        this.H = new Runnable(this) {
            public final vk5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                vk5 vk5Var = this.b;
                switch (b) {
                    case 0:
                        vk5Var.A();
                        return;
                    default:
                        for (uk5 uk5Var : vk5Var.M) {
                            uk5Var.K(vk5Var.l0);
                        }
                        vk5Var.T = true;
                        vk5Var.A();
                        return;
                }
            }
        };
        this.I = mhc.q(null);
        this.g0 = j;
        this.h0 = j;
        this.l0 = Long.MIN_VALUE;
    }

    public static vp3 m(int i, int i2) {
        bld.f("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new vp3();
    }

    public static jq4 u(jq4 jq4Var, jq4 jq4Var2, boolean z) {
        String b;
        int i;
        int i2;
        if (jq4Var == null) {
            return jq4Var2;
        }
        String str = jq4Var.l;
        String str2 = jq4Var2.t;
        int h = pj7.h(str2);
        if (mhc.v(h, str) == 1) {
            b = mhc.w(h, str);
            str2 = pj7.d(b);
        } else {
            b = pj7.b(str, str2);
        }
        jq4Var2.o = jq4Var.o;
        jq4Var2.p = jq4Var.p;
        jq4Var2.q = jq4Var.q;
        jq4Var2.r = jq4Var.r;
        iq4 a = jq4Var2.a();
        a.a = jq4Var.a;
        a.b = jq4Var.b;
        a.c = or5.q(jq4Var.c);
        a.d = jq4Var.d;
        a.e = jq4Var.e;
        a.f = jq4Var.f;
        if (z) {
            i = jq4Var.i;
        } else {
            i = -1;
        }
        a.i = i;
        if (z) {
            i2 = jq4Var.j;
        } else {
            i2 = -1;
        }
        a.j = i2;
        a.k = b;
        a.q = jq4Var.q;
        a.o = jq4Var.p;
        a.n = jq4Var.o;
        a.p = jq4Var.r;
        if (h == 2) {
            a.z = jq4Var.A;
            a.A = jq4Var.B;
            a.a(jq4Var.F);
        }
        if (str2 != null) {
            a.s = pj7.n(str2);
        }
        int i3 = jq4Var.N;
        if (i3 != -1 && h == 1) {
            a.M = i3;
        }
        gj7 gj7Var = jq4Var.m;
        if (gj7Var != null) {
            gj7 gj7Var2 = jq4Var2.m;
            if (gj7Var2 != null) {
                gj7Var = gj7Var2.b(gj7Var);
            }
            a.l = gj7Var;
        }
        return new jq4(a);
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
        jq4 u;
        if (!this.Y && this.b0 == null && this.T) {
            int i2 = 0;
            for (uk5 uk5Var : this.M) {
                if (uk5Var.y() == null) {
                    return;
                }
            }
            z6c z6cVar = this.Z;
            if (z6cVar != null) {
                int i3 = z6cVar.a;
                int[] iArr = new int[i3];
                this.b0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        uk5[] uk5VarArr = this.M;
                        if (i5 < uk5VarArr.length) {
                            jq4 y = uk5VarArr[i5].y();
                            y.getClass();
                            jq4 jq4Var = this.Z.a(i4).d[0];
                            String str = y.t;
                            String str2 = jq4Var.t;
                            int h = pj7.h(str);
                            if (h != 3) {
                                if (h == pj7.h(str2)) {
                                    break;
                                }
                                i5++;
                            } else {
                                if (!Objects.equals(str, str2)) {
                                    continue;
                                } else if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == jq4Var.T) {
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
                    ((rk5) obj).b();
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
                jq4 y2 = this.M[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (pj7.m(str3)) {
                    i9 = 2;
                } else if (!pj7.i(str3)) {
                    if (pj7.l(str3)) {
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
            y6c y6cVar = this.d.i;
            int i10 = y6cVar.a;
            this.c0 = -1;
            this.b0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.b0[i11] = i11;
            }
            y6c[] y6cVarArr = new y6c[length];
            int i12 = 0;
            while (i12 < length) {
                jq4 y3 = this.M[i12].y();
                y3.getClass();
                jq4 jq4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    jq4[] jq4VarArr = new jq4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        jq4 jq4Var3 = y6cVar.d[i13];
                        if (i8 == 1 && jq4Var2 != null) {
                            jq4Var3 = jq4Var3.d(jq4Var2);
                        }
                        if (i10 == 1) {
                            u = y3.d(jq4Var3);
                        } else {
                            u = u(jq4Var3, y3, true);
                        }
                        jq4VarArr[i13] = u;
                    }
                    y6cVarArr[i12] = new y6c(str4, jq4VarArr);
                    this.c0 = i12;
                    i = 0;
                } else {
                    jq4Var2 = (i8 == 2 && pj7.i(y3.t)) ? null : null;
                    StringBuilder l = m00.l(str4, ":muxed:");
                    l.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = l.toString();
                    i = 0;
                    iq4 a = u(jq4Var2, y3, false).a();
                    a.m = str4;
                    y6cVarArr[i12] = new y6c(sb, new jq4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.Z = p(y6cVarArr);
            if (this.a0 == null) {
                z = 1;
            } else {
                z = i14;
            }
            y1f.p(z);
            this.a0 = Collections.EMPTY_SET;
            this.U = true;
            this.c.S();
        }
    }

    @Override
    public final void B() {
        this.m0 = true;
        this.I.post(this.H);
    }

    public final void C() {
        this.s.g();
        sj5 sj5Var = this.d;
        uh0 uh0Var = sj5Var.o;
        if (uh0Var == null) {
            Uri uri = sj5Var.p;
            if (uri != null && uri.equals(sj5Var.q)) {
                sj5Var.g.i(sj5Var.p);
                return;
            }
            return;
        }
        throw uh0Var;
    }

    public final void D(y6c[] y6cVarArr, int... iArr) {
        this.Z = p(y6cVarArr);
        this.a0 = new HashSet();
        for (int i : iArr) {
            this.a0.add(this.Z.a(i));
        }
        this.c0 = 0;
        this.I.post(new tb5(this.c, (byte) 13));
        this.U = true;
    }

    public final void E() {
        for (uk5 uk5Var : this.M) {
            uk5Var.G(this.i0);
        }
        this.i0 = false;
    }

    public final boolean F(long j, boolean z) {
        vj5 vj5Var;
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
                vj5Var = (vj5) arrayList.get(i);
                if (vj5Var.h == j) {
                    break;
                }
            }
        }
        vj5Var = null;
        if (this.T && !z && !arrayList.isEmpty()) {
            int length = this.M.length;
            for (int i2 = 0; i2 < length; i2++) {
                uk5 uk5Var = this.M[i2];
                if (vj5Var != null) {
                    J = uk5Var.I(vj5Var.g(i2));
                } else {
                    long e = e();
                    if (e != Long.MIN_VALUE && j >= e) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    J = uk5Var.J(j, z2);
                }
                if (J || (!this.f0[i2] && this.d0)) {
                }
            }
            return false;
        }
        this.h0 = j;
        this.k0 = false;
        arrayList.clear();
        u07 u07Var = this.s;
        if (u07Var.Z()) {
            if (this.T) {
                for (uk5 uk5Var2 : this.M) {
                    uk5Var2.l();
                }
            }
            u07Var.w();
            return true;
        }
        u07Var.d = null;
        E();
        return true;
    }

    @Override
    public final void W0(td6 td6Var, long j, long j2, int i) {
        ti2 ti2Var = (ti2) td6Var;
        nd6 nd6Var = new nd6(ti2Var.a, ti2Var.b, j);
        if (i != 0) {
            b7b b7bVar = ti2Var.r;
            nd6Var.d = b7bVar.c;
            nd6Var.e = b7bVar.d;
            nd6Var.f = j2;
            nd6Var.g = b7bVar.b;
        }
        this.w.u(new od6(nd6Var), ti2Var.c, this.b, ti2Var.d, ti2Var.e, ti2Var.f, ti2Var.h, ti2Var.n, i);
    }

    @Override
    public final void a() {
        this.I.post(this.G);
    }

    @Override
    public final void b() {
        uk5[] uk5VarArr;
        for (uk5 uk5Var : this.M) {
            uk5Var.G(true);
            qs3 qs3Var = uk5Var.h;
            if (qs3Var != null) {
                qs3Var.c(uk5Var.e);
                uk5Var.h = null;
                uk5Var.g = null;
            }
        }
    }

    @Override
    public final c7c c0(int i, int i2) {
        vj5 vj5Var;
        Integer valueOf = Integer.valueOf(i2);
        Set set = q0;
        boolean contains = set.contains(valueOf);
        boolean z = false;
        HashSet hashSet = this.O;
        SparseIntArray sparseIntArray = this.P;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            y1f.f(set.contains(Integer.valueOf(i2)));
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
            r5 = new uk5(this.e, this.h, this.n, this.K);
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
                r5.F = vj5Var.w;
            }
            r5.f = this;
            int i5 = length + 1;
            int[] copyOf = Arrays.copyOf(this.N, i5);
            this.N = copyOf;
            copyOf[length] = i;
            uk5[] uk5VarArr = this.M;
            String str = mhc.a;
            ?? copyOf2 = Arrays.copyOf(uk5VarArr, uk5VarArr.length + 1);
            copyOf2[uk5VarArr.length] = r5;
            this.M = (uk5[]) copyOf2;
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
            tk5 tk5Var = this.Q;
            if (tk5Var == null) {
                tk5 tk5Var2 = new tk5(r5, this.x ? 1 : 0);
                this.Q = tk5Var2;
                return tk5Var2;
            }
            return tk5Var;
        }
        return r5;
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
    public final boolean f() {
        return this.s.Z();
    }

    @Override
    public final defpackage.rd6 f2(defpackage.td6 r23, long r24, long r26, java.io.IOException r28, int r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vk5.f2(td6, long, long, java.io.IOException, int):rd6");
    }

    public final void g() {
        y1f.p(this.U);
        this.Z.getClass();
        this.a0.getClass();
    }

    @Override
    public final void g0(td6 td6Var, long j, long j2) {
        ti2 ti2Var = (ti2) td6Var;
        this.L = null;
        if (ti2Var instanceof oj5) {
            oj5 oj5Var = (oj5) ti2Var;
            byte[] bArr = oj5Var.s;
            sj5 sj5Var = this.d;
            sj5Var.n = bArr;
            li4 li4Var = sj5Var.k;
            Uri uri = oj5Var.b.a;
            byte[] bArr2 = oj5Var.x;
            bArr2.getClass();
            uri.getClass();
            byte[] bArr3 = (byte[]) ((pt4) li4Var.b).put(uri, bArr2);
        }
        nd6 nd6Var = new nd6(ti2Var.a, ti2Var.b, j);
        b7b b7bVar = ti2Var.r;
        nd6Var.d = b7bVar.c;
        nd6Var.e = b7bVar.d;
        nd6Var.f = j2;
        nd6Var.g = b7bVar.b;
        od6 od6Var = new od6(nd6Var);
        this.r.getClass();
        this.w.q(od6Var, ti2Var.c, this.b, ti2Var.d, ti2Var.e, ti2Var.f, ti2Var.h, ti2Var.n);
        if (!this.U) {
            be6 be6Var = new be6();
            be6Var.a = this.g0;
            r(new ce6(be6Var));
            return;
        }
        this.c.z(this);
    }

    public final boolean i(int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vk5.i(int):boolean");
    }

    public final z6c p(y6c[] y6cVarArr) {
        for (int i = 0; i < y6cVarArr.length; i++) {
            y6c y6cVar = y6cVarArr[i];
            jq4[] jq4VarArr = new jq4[y6cVar.a];
            for (int i2 = 0; i2 < y6cVar.a; i2++) {
                jq4 jq4Var = y6cVar.d[i2];
                int x = this.h.x(jq4Var);
                iq4 a = jq4Var.a();
                a.W = x;
                jq4VarArr[i2] = new jq4(a);
            }
            y6cVarArr[i] = new y6c(y6cVar.b, jq4VarArr);
        }
        return new z6c(y6cVarArr);
    }

    @Override
    public final boolean r(defpackage.ce6 r69) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vk5.r(ce6):boolean");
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
        vj5 x = x();
        if (!x.Y) {
            ArrayList arrayList = this.E;
            if (arrayList.size() > 1) {
                x = (vj5) m00.g(2, arrayList);
            } else {
                x = null;
            }
        }
        if (x != null) {
            j = Math.max(j, x.n);
        }
        if (this.T) {
            for (uk5 uk5Var : this.M) {
                j = Math.max(j, uk5Var.s());
            }
        }
        return j;
    }

    @Override
    public final void t(long j) {
        int size;
        u07 u07Var = this.s;
        if (!u07Var.V() && !z()) {
            boolean Z = u07Var.Z();
            boolean z = false;
            sj5 sj5Var = this.d;
            ArrayList arrayList = this.E;
            List list = this.F;
            if (Z) {
                ti2 ti2Var = this.L;
                ti2Var.getClass();
                if (!(ti2Var instanceof vj5) || i(arrayList.size() - 1)) {
                    long j2 = this.l0;
                    if (j2 == Long.MIN_VALUE || ti2Var.h < j2) {
                        if (sj5Var.o == null) {
                            z = sj5Var.s.g(j, ti2Var, list);
                        }
                        if (!z) {
                            return;
                        }
                    }
                    u07Var.w();
                    return;
                }
                return;
            }
            int size2 = list.size();
            while (size2 > 0 && sj5Var.c((vj5) list.get(size2 - 1)) == 2) {
                size2--;
            }
            if (size2 < list.size()) {
                v(size2);
            }
            int size3 = arrayList.size();
            if (sj5Var.o == null && sj5Var.s.length() >= 2) {
                size = sj5Var.s.k(j, list);
            } else {
                size = list.size();
            }
            int min = Math.min(size3, size);
            if (this.l0 != Long.MIN_VALUE) {
                while (min > 0 && ((vj5) arrayList.get(min - 1)).h >= this.l0) {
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
        y1f.p(!this.s.Z());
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
        vj5 vj5Var = (vj5) arrayList.get(i);
        mhc.Y(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.M.length; i2++) {
            this.M[i2].o(vj5Var.g(i2));
        }
        if (arrayList.isEmpty()) {
            this.h0 = Math.max(this.g0, vj5Var.h);
        } else {
            ((vj5) awe.b(arrayList)).a0 = true;
        }
        this.k0 = false;
        this.w.B(vj5Var.h, this.R, j);
    }

    @Override
    public final void w(td6 td6Var, long j, long j2, boolean z) {
        ti2 ti2Var = (ti2) td6Var;
        this.L = null;
        nd6 nd6Var = new nd6(ti2Var.a, ti2Var.b, j);
        b7b b7bVar = ti2Var.r;
        nd6Var.d = b7bVar.c;
        nd6Var.e = b7bVar.d;
        nd6Var.f = j2;
        nd6Var.g = b7bVar.b;
        od6 od6Var = new od6(nd6Var);
        this.r.getClass();
        this.w.o(od6Var, ti2Var.c, this.b, ti2Var.d, ti2Var.e, ti2Var.f, ti2Var.h, ti2Var.n);
        if (!z) {
            if (z() || this.V == 0) {
                E();
            }
            if (this.V > 0) {
                this.c.z(this);
            }
        }
    }

    public final vj5 x() {
        return (vj5) m00.g(1, this.E);
    }

    public final boolean z() {
        if (this.h0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    @Override
    public final void f0(u3a u3aVar) {
    }
}
