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
public final class ui5 implements pb6, tb6, vaa, p84, gv9 {
    public static final Set q0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList E;
    public final List F;
    public final ri5 G;
    public final ri5 H;
    public final Handler I;
    public final ArrayList J;
    public final Map K;
    public zh2 L;
    public ti5[] M;
    public int[] N;
    public final HashSet O;
    public final SparseIntArray P;
    public si5 Q;
    public int R;
    public int S;
    public boolean T;
    public boolean U;
    public int V;
    public ip4 W;
    public ip4 X;
    public boolean Y;
    public l4c Z;
    public final String a;
    public Set a0;
    public final byte b;
    public int[] b0;
    public final hk4 c;
    public int c0;
    public final rh5 d;
    public boolean d0;
    public final vy6 e;
    public boolean[] e0;
    public final ip4 f;
    public boolean[] f0;
    public long g0;
    public final zr3 h;
    public long h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final wr3 n;
    public long n0;
    public rr3 o0;
    public uh5 p0;
    public final w9f r;
    public final vy6 s;
    public final kp w;
    public final boolean x;
    public final qx y;

    public ui5(String str, int i, hk4 hk4Var, rh5 rh5Var, Map map, vy6 vy6Var, long j, ip4 ip4Var, zr3 zr3Var, wr3 wr3Var, w9f w9fVar, kp kpVar, int i2, zb9 zb9Var) {
        vy6 vy6Var2;
        this.a = str;
        this.b = i;
        this.c = hk4Var;
        this.d = rh5Var;
        this.K = map;
        this.e = vy6Var;
        this.f = ip4Var;
        this.h = zr3Var;
        this.n = wr3Var;
        this.r = w9fVar;
        this.w = kpVar;
        this.x = i2;
        if (zb9Var != null) {
            vy6Var2 = new vy6(zb9Var, (byte) 5);
        } else {
            vy6Var2 = new vy6("Loader:HlsSampleStreamWrapper");
        }
        this.s = vy6Var2;
        qx qxVar = new qx();
        qxVar.c = null;
        qxVar.b = false;
        qxVar.d = null;
        this.y = qxVar;
        this.N = new int[0];
        Set set = q0;
        this.O = new HashSet(set.size());
        this.P = new SparseIntArray(set.size());
        this.M = new ti5[0];
        this.f0 = new boolean[0];
        this.e0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.E = arrayList;
        this.F = DesugarCollections.unmodifiableList(arrayList);
        this.J = new ArrayList();
        this.G = new Runnable(this) {
            public final ui5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                ui5 ui5Var = this.b;
                switch (b) {
                    case 0:
                        ui5Var.A();
                        return;
                    default:
                        for (ti5 ti5Var : ui5Var.M) {
                            ti5Var.K(ui5Var.l0);
                        }
                        ui5Var.T = true;
                        ui5Var.A();
                        return;
                }
            }
        };
        this.H = new Runnable(this) {
            public final ui5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                ui5 ui5Var = this.b;
                switch (b) {
                    case 0:
                        ui5Var.A();
                        return;
                    default:
                        for (ti5 ti5Var : ui5Var.M) {
                            ti5Var.K(ui5Var.l0);
                        }
                        ui5Var.T = true;
                        ui5Var.A();
                        return;
                }
            }
        };
        this.I = xec.q(null);
        this.g0 = j;
        this.h0 = j;
        this.l0 = Long.MIN_VALUE;
    }

    public static zo3 k(int i, int i2) {
        bid.f("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new zo3();
    }

    public static ip4 v(ip4 ip4Var, ip4 ip4Var2, boolean z) {
        String b;
        int i;
        int i2;
        if (ip4Var == null) {
            return ip4Var2;
        }
        String str = ip4Var.l;
        String str2 = ip4Var2.t;
        int h = lh7.h(str2);
        if (xec.v(h, str) == 1) {
            b = xec.w(h, str);
            str2 = lh7.d(b);
        } else {
            b = lh7.b(str, str2);
        }
        ip4Var2.o = ip4Var.o;
        ip4Var2.p = ip4Var.p;
        ip4Var2.q = ip4Var.q;
        ip4Var2.r = ip4Var.r;
        hp4 a = ip4Var2.a();
        a.a = ip4Var.a;
        a.b = ip4Var.b;
        a.c = op5.q(ip4Var.c);
        a.d = ip4Var.d;
        a.e = ip4Var.e;
        a.f = ip4Var.f;
        if (z) {
            i = ip4Var.i;
        } else {
            i = -1;
        }
        a.i = i;
        if (z) {
            i2 = ip4Var.j;
        } else {
            i2 = -1;
        }
        a.j = i2;
        a.k = b;
        a.q = ip4Var.q;
        a.o = ip4Var.p;
        a.n = ip4Var.o;
        a.p = ip4Var.r;
        if (h == 2) {
            a.z = ip4Var.A;
            a.A = ip4Var.B;
            a.a(ip4Var.F);
        }
        if (str2 != null) {
            a.s = lh7.n(str2);
        }
        int i3 = ip4Var.N;
        if (i3 != -1 && h == 1) {
            a.M = i3;
        }
        ch7 ch7Var = ip4Var.m;
        if (ch7Var != null) {
            ch7 ch7Var2 = ip4Var2.m;
            if (ch7Var2 != null) {
                ch7Var = ch7Var2.b(ch7Var);
            }
            a.l = ch7Var;
        }
        return new ip4(a);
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
        ip4 v;
        if (!this.Y && this.b0 == null && this.T) {
            int i2 = 0;
            for (ti5 ti5Var : this.M) {
                if (ti5Var.y() == null) {
                    return;
                }
            }
            l4c l4cVar = this.Z;
            if (l4cVar != null) {
                int i3 = l4cVar.a;
                int[] iArr = new int[i3];
                this.b0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        ti5[] ti5VarArr = this.M;
                        if (i5 < ti5VarArr.length) {
                            ip4 y = ti5VarArr[i5].y();
                            y.getClass();
                            ip4 ip4Var = this.Z.a(i4).d[0];
                            String str = y.t;
                            String str2 = ip4Var.t;
                            int h = lh7.h(str);
                            if (h != 3) {
                                if (h == lh7.h(str2)) {
                                    break;
                                }
                                i5++;
                            } else {
                                if (!Objects.equals(str, str2)) {
                                    continue;
                                } else if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == ip4Var.T) {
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
                    ((qi5) obj).b();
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
                ip4 y2 = this.M[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (lh7.m(str3)) {
                    i9 = 2;
                } else if (!lh7.i(str3)) {
                    if (lh7.l(str3)) {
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
            k4c k4cVar = this.d.i;
            int i10 = k4cVar.a;
            this.c0 = -1;
            this.b0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.b0[i11] = i11;
            }
            k4c[] k4cVarArr = new k4c[length];
            int i12 = 0;
            while (i12 < length) {
                ip4 y3 = this.M[i12].y();
                y3.getClass();
                ip4 ip4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    ip4[] ip4VarArr = new ip4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        ip4 ip4Var3 = k4cVar.d[i13];
                        if (i8 == 1 && ip4Var2 != null) {
                            ip4Var3 = ip4Var3.d(ip4Var2);
                        }
                        if (i10 == 1) {
                            v = y3.d(ip4Var3);
                        } else {
                            v = v(ip4Var3, y3, true);
                        }
                        ip4VarArr[i13] = v;
                    }
                    k4cVarArr[i12] = new k4c(str4, ip4VarArr);
                    this.c0 = i12;
                    i = 0;
                } else {
                    ip4Var2 = (i8 == 2 && lh7.i(y3.t)) ? null : null;
                    StringBuilder l = b00.l(str4, ":muxed:");
                    l.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = l.toString();
                    i = 0;
                    hp4 a = v(ip4Var2, y3, false).a();
                    a.m = str4;
                    k4cVarArr[i12] = new k4c(sb, new ip4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.Z = o(k4cVarArr);
            if (this.a0 == null) {
                z = 1;
            } else {
                z = i14;
            }
            yye.p(z);
            this.a0 = Collections.EMPTY_SET;
            this.U = true;
            this.c.Y();
        }
    }

    public final void B() {
        this.s.g();
        rh5 rh5Var = this.d;
        kh0 kh0Var = rh5Var.o;
        if (kh0Var == null) {
            Uri uri = rh5Var.p;
            if (uri != null && uri.equals(rh5Var.q)) {
                rh5Var.g.j(rh5Var.p);
                return;
            }
            return;
        }
        throw kh0Var;
    }

    public final void C(k4c[] k4cVarArr, int... iArr) {
        this.Z = o(k4cVarArr);
        this.a0 = new HashSet();
        for (int i : iArr) {
            this.a0.add(this.Z.a(i));
        }
        this.c0 = 0;
        this.I.post(new ib5(this.c, (byte) 8));
        this.U = true;
    }

    @Override
    public final void D() {
        this.m0 = true;
        this.I.post(this.H);
    }

    public final void E() {
        for (ti5 ti5Var : this.M) {
            ti5Var.G(this.i0);
        }
        this.i0 = false;
    }

    public final boolean F(long j, boolean z) {
        uh5 uh5Var;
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
                uh5Var = (uh5) arrayList.get(i);
                if (uh5Var.h == j) {
                    break;
                }
            }
        }
        uh5Var = null;
        if (this.T && !z && !arrayList.isEmpty()) {
            int length = this.M.length;
            for (int i2 = 0; i2 < length; i2++) {
                ti5 ti5Var = this.M[i2];
                if (uh5Var != null) {
                    J = ti5Var.I(uh5Var.g(i2));
                } else {
                    long h = h();
                    if (h != Long.MIN_VALUE && j >= h) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    J = ti5Var.J(j, z2);
                }
                if (J || (!this.f0[i2] && this.d0)) {
                }
            }
            return false;
        }
        this.h0 = j;
        this.k0 = false;
        arrayList.clear();
        vy6 vy6Var = this.s;
        if (vy6Var.Z()) {
            if (this.T) {
                for (ti5 ti5Var2 : this.M) {
                    ti5Var2.l();
                }
            }
            vy6Var.u();
            return true;
        }
        vy6Var.d = null;
        E();
        return true;
    }

    @Override
    public final void R0(sb6 sb6Var, long j, long j2, int i) {
        zh2 zh2Var = (zh2) sb6Var;
        mb6 mb6Var = new mb6(zh2Var.a, zh2Var.b, j);
        if (i != 0) {
            p4b p4bVar = zh2Var.r;
            mb6Var.d = p4bVar.c;
            mb6Var.e = p4bVar.d;
            mb6Var.f = j2;
            mb6Var.g = p4bVar.b;
        }
        this.w.v(new nb6(mb6Var), zh2Var.c, this.b, zh2Var.d, zh2Var.e, zh2Var.f, zh2Var.h, zh2Var.n, i);
    }

    @Override
    public final void a() {
        this.I.post(this.G);
    }

    @Override
    public final void b() {
        ti5[] ti5VarArr;
        for (ti5 ti5Var : this.M) {
            ti5Var.G(true);
            tr3 tr3Var = ti5Var.h;
            if (tr3Var != null) {
                tr3Var.c(ti5Var.e);
                ti5Var.h = null;
                ti5Var.g = null;
            }
        }
    }

    @Override
    public final defpackage.qb6 c2(defpackage.sb6 r23, long r24, long r26, java.io.IOException r28, int r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ui5.c2(sb6, long, long, java.io.IOException, int):qb6");
    }

    @Override
    public final boolean e() {
        return this.s.Z();
    }

    @Override
    public final o4c e0(int i, int i2) {
        uh5 uh5Var;
        Integer valueOf = Integer.valueOf(i2);
        Set set = q0;
        boolean contains = set.contains(valueOf);
        boolean z = false;
        HashSet hashSet = this.O;
        SparseIntArray sparseIntArray = this.P;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            yye.f(set.contains(Integer.valueOf(i2)));
            int i3 = sparseIntArray.get(i2, -1);
            if (i3 != -1) {
                if (hashSet.add(Integer.valueOf(i2))) {
                    this.N[i3] = i;
                }
                r5 = this.N[i3] == i ? this.M[i3] : k(i, i2);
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
                return k(i, i2);
            }
            int length = this.M.length;
            if (i2 == 1 || i2 == 2) {
                z = true;
            }
            r5 = new ti5(this.e, this.h, this.n, this.K);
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
                r5.F = uh5Var.w;
            }
            r5.f = this;
            int i5 = length + 1;
            int[] copyOf = Arrays.copyOf(this.N, i5);
            this.N = copyOf;
            copyOf[length] = i;
            ti5[] ti5VarArr = this.M;
            String str = xec.a;
            ?? copyOf2 = Arrays.copyOf(ti5VarArr, ti5VarArr.length + 1);
            copyOf2[ti5VarArr.length] = r5;
            this.M = (ti5[]) copyOf2;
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
            si5 si5Var = this.Q;
            if (si5Var == null) {
                si5 si5Var2 = new si5(r5, this.x ? 1 : 0);
                this.Q = si5Var2;
                return si5Var2;
            }
            return si5Var;
        }
        return r5;
    }

    @Override
    public final void f(sb6 sb6Var, long j, long j2, boolean z) {
        zh2 zh2Var = (zh2) sb6Var;
        this.L = null;
        mb6 mb6Var = new mb6(zh2Var.a, zh2Var.b, j);
        p4b p4bVar = zh2Var.r;
        mb6Var.d = p4bVar.c;
        mb6Var.e = p4bVar.d;
        mb6Var.f = j2;
        mb6Var.g = p4bVar.b;
        nb6 nb6Var = new nb6(mb6Var);
        this.r.getClass();
        this.w.o(nb6Var, zh2Var.c, this.b, zh2Var.d, zh2Var.e, zh2Var.f, zh2Var.h, zh2Var.n);
        if (!z) {
            if (z() || this.V == 0) {
                E();
            }
            if (this.V > 0) {
                this.c.f(this);
            }
        }
    }

    @Override
    public final void f0(sb6 sb6Var, long j, long j2) {
        zh2 zh2Var = (zh2) sb6Var;
        this.L = null;
        if (zh2Var instanceof nh5) {
            nh5 nh5Var = (nh5) zh2Var;
            byte[] bArr = nh5Var.s;
            rh5 rh5Var = this.d;
            rh5Var.n = bArr;
            e44 e44Var = rh5Var.k;
            Uri uri = nh5Var.b.a;
            byte[] bArr2 = nh5Var.x;
            bArr2.getClass();
            uri.getClass();
            byte[] bArr3 = (byte[]) ((os4) e44Var.b).put(uri, bArr2);
        }
        mb6 mb6Var = new mb6(zh2Var.a, zh2Var.b, j);
        p4b p4bVar = zh2Var.r;
        mb6Var.d = p4bVar.c;
        mb6Var.e = p4bVar.d;
        mb6Var.f = j2;
        mb6Var.g = p4bVar.b;
        nb6 nb6Var = new nb6(mb6Var);
        this.r.getClass();
        this.w.q(nb6Var, zh2Var.c, this.b, zh2Var.d, zh2Var.e, zh2Var.f, zh2Var.h, zh2Var.n);
        if (!this.U) {
            ac6 ac6Var = new ac6();
            ac6Var.a = this.g0;
            s(new bc6(ac6Var));
            return;
        }
        this.c.f(this);
    }

    public final void g() {
        yye.p(this.U);
        this.Z.getClass();
        this.a0.getClass();
    }

    @Override
    public final long h() {
        if (z()) {
            return this.h0;
        }
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        return x().n;
    }

    public final boolean i(int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ui5.i(int):boolean");
    }

    public final l4c o(k4c[] k4cVarArr) {
        for (int i = 0; i < k4cVarArr.length; i++) {
            k4c k4cVar = k4cVarArr[i];
            ip4[] ip4VarArr = new ip4[k4cVar.a];
            for (int i2 = 0; i2 < k4cVar.a; i2++) {
                ip4 ip4Var = k4cVar.d[i2];
                int x = this.h.x(ip4Var);
                hp4 a = ip4Var.a();
                a.W = x;
                ip4VarArr[i2] = new ip4(a);
            }
            k4cVarArr[i] = new k4c(k4cVar.b, ip4VarArr);
        }
        return new l4c(k4cVarArr);
    }

    @Override
    public final boolean s(defpackage.bc6 r69) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ui5.s(bc6):boolean");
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
        uh5 x = x();
        if (!x.Y) {
            ArrayList arrayList = this.E;
            if (arrayList.size() > 1) {
                x = (uh5) b00.g(2, arrayList);
            } else {
                x = null;
            }
        }
        if (x != null) {
            j = Math.max(j, x.n);
        }
        if (this.T) {
            for (ti5 ti5Var : this.M) {
                j = Math.max(j, ti5Var.s());
            }
        }
        return j;
    }

    @Override
    public final void u(long j) {
        int size;
        vy6 vy6Var = this.s;
        if (!vy6Var.U() && !z()) {
            boolean Z = vy6Var.Z();
            boolean z = false;
            rh5 rh5Var = this.d;
            ArrayList arrayList = this.E;
            List list = this.F;
            if (Z) {
                zh2 zh2Var = this.L;
                zh2Var.getClass();
                if (!(zh2Var instanceof uh5) || i(arrayList.size() - 1)) {
                    long j2 = this.l0;
                    if (j2 == Long.MIN_VALUE || zh2Var.h < j2) {
                        if (rh5Var.o == null) {
                            z = rh5Var.s.g(j, zh2Var, list);
                        }
                        if (!z) {
                            return;
                        }
                    }
                    vy6Var.u();
                    return;
                }
                return;
            }
            int size2 = list.size();
            while (size2 > 0 && rh5Var.c((uh5) list.get(size2 - 1)) == 2) {
                size2--;
            }
            if (size2 < list.size()) {
                w(size2);
            }
            int size3 = arrayList.size();
            if (rh5Var.o == null && rh5Var.s.length() >= 2) {
                size = rh5Var.s.k(j, list);
            } else {
                size = list.size();
            }
            int min = Math.min(size3, size);
            if (this.l0 != Long.MIN_VALUE) {
                while (min > 0 && ((uh5) arrayList.get(min - 1)).h >= this.l0) {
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
        yye.p(!this.s.Z());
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
        uh5 uh5Var = (uh5) arrayList.get(i);
        xec.Y(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.M.length; i2++) {
            this.M[i2].o(uh5Var.g(i2));
        }
        if (arrayList.isEmpty()) {
            this.h0 = Math.max(this.g0, uh5Var.h);
        } else {
            ((uh5) ate.b(arrayList)).a0 = true;
        }
        this.k0 = false;
        this.w.B(uh5Var.h, this.R, j);
    }

    public final uh5 x() {
        return (uh5) b00.g(1, this.E);
    }

    public final boolean z() {
        if (this.h0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    @Override
    public final void m0(k1a k1aVar) {
    }
}
