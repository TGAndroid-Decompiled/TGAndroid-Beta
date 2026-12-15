package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
public final class ep8 {
    public static final ep8 H;
    public static final String I;
    public static final String J;
    public static final String K;
    public static final String L;
    public static final String M;
    public static final String N;
    public static final String O;
    public static final String P;
    public static final String Q;
    public static final String R;
    public static final String S;
    public static final String T;
    public static final String U;
    public static final String V;
    public static final String W;
    public static final String X;
    public static final String Y;
    public static final String Z;
    public static final String a0;
    public static final String b0;
    public static final String c0;
    public static final String d0;
    public static final String e0;
    public static final String f0;
    public static final String g0;
    public static final String h0;
    public static final String i0;
    public static final String j0;
    public static final String k0;
    public static final String l0;
    public static final String m0;
    public static final String n0;
    public static final String o0;
    public final int A;
    public final sz6 B;
    public final long C;
    public final long D;
    public final long E;
    public final lcc F;
    public final icc G;
    public final c94 a;
    public final int b;
    public final ija c;
    public final wo8 d;
    public final wo8 e;
    public final int f;
    public final io8 g;
    public final int h;
    public final boolean i;
    public final h2c j;
    public final int k;
    public final qqc l;
    public final sz6 m;
    public final float n;
    public final float o;
    public final int p;
    public final y00 q;
    public final i73 r;
    public final rh3 s;
    public final int t;
    public final boolean u;
    public final boolean v;
    public final int w;
    public final boolean x;
    public final boolean y;
    public final int z;

    static {
        ija ijaVar = ija.l;
        wo8 wo8Var = ija.k;
        io8 io8Var = io8.d;
        qqc qqcVar = qqc.d;
        d2c d2cVar = h2c.a;
        sz6 sz6Var = sz6.M;
        H = new ep8(null, 0, ijaVar, wo8Var, wo8Var, 0, io8Var, 0, false, qqcVar, d2cVar, 0, sz6Var, 1.0f, 1.0f, y00.i, 0, i73.d, rh3.c, 0, false, false, 1, 0, 1, false, false, sz6Var, 5000L, 15000L, 3000L, lcc.b, icc.J);
        String str = nmc.a;
        I = "1";
        J = "2";
        K = "3";
        L = "4";
        M = "5";
        N = "6";
        O = "7";
        P = "x";
        Q = "8";
        R = "9";
        S = "a";
        T = "b";
        U = "c";
        V = "d";
        W = "e";
        X = "f";
        Y = "g";
        Z = "h";
        a0 = "i";
        b0 = "j";
        c0 = "k";
        d0 = "l";
        e0 = "m";
        f0 = "n";
        g0 = "o";
        h0 = "p";
        i0 = "q";
        j0 = "r";
        k0 = "s";
        l0 = "t";
        m0 = "u";
        n0 = "v";
        o0 = "y";
    }

    public ep8(c94 c94Var, int i, ija ijaVar, wo8 wo8Var, wo8 wo8Var2, int i2, io8 io8Var, int i3, boolean z, qqc qqcVar, h2c h2cVar, int i4, sz6 sz6Var, float f, float f2, y00 y00Var, int i5, i73 i73Var, rh3 rh3Var, int i6, boolean z2, boolean z3, int i7, int i8, int i9, boolean z4, boolean z5, sz6 sz6Var2, long j, long j2, long j3, lcc lccVar, icc iccVar) {
        this.a = c94Var;
        this.b = i;
        this.c = ijaVar;
        this.d = wo8Var;
        this.e = wo8Var2;
        this.f = i2;
        this.g = io8Var;
        this.h = i3;
        this.i = z;
        this.l = qqcVar;
        this.j = h2cVar;
        this.k = i4;
        this.m = sz6Var;
        this.n = f;
        this.o = f2;
        this.p = i5;
        this.q = y00Var;
        this.r = i73Var;
        this.s = rh3Var;
        this.t = i6;
        this.u = z2;
        this.v = z3;
        this.w = i7;
        this.z = i8;
        this.A = i9;
        this.x = z4;
        this.y = z5;
        this.B = sz6Var2;
        this.C = j;
        this.D = j2;
        this.E = j3;
        this.F = lccVar;
        this.G = iccVar;
    }

    public final ep8 a(lcc lccVar) {
        boolean z;
        h2c h2cVar = this.j;
        boolean p = h2cVar.p();
        ija ijaVar = this.c;
        if (!p && ijaVar.a.b >= h2cVar.o()) {
            z = false;
        } else {
            z = true;
        }
        k7f.p(z);
        return new ep8(this.a, this.b, ijaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, h2cVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, lccVar, this.G);
    }

    public final ep8 b(int i, int i2, boolean z) {
        boolean z2;
        boolean z3 = false;
        int i3 = this.A;
        if (i3 == 3 && z && i2 == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        h2c h2cVar = this.j;
        boolean p = h2cVar.p();
        ija ijaVar = this.c;
        if (p || ijaVar.a.b < h2cVar.o()) {
            z3 = true;
        }
        k7f.p(z3);
        return new ep8(this.a, this.b, ijaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, h2cVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, z, i, i2, i3, z2, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final ep8 c(h2c h2cVar, ija ijaVar, int i) {
        boolean z;
        if (!h2cVar.p() && ijaVar.a.b >= h2cVar.o()) {
            z = false;
        } else {
            z = true;
        }
        k7f.p(z);
        return new ep8(this.a, this.b, ijaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, h2cVar, i, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final ep8 d(icc iccVar) {
        boolean z;
        h2c h2cVar = this.j;
        boolean p = h2cVar.p();
        ija ijaVar = this.c;
        if (!p && ijaVar.a.b >= h2cVar.o()) {
            z = false;
        } else {
            z = true;
        }
        k7f.p(z);
        return new ep8(this.a, this.b, ijaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, h2cVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, iccVar);
    }

    public final ep8 e(to8 to8Var, boolean z, boolean z2) {
        sz6 sz6Var;
        float f;
        float f2;
        y00 y00Var;
        i73 i73Var;
        int i;
        boolean z3;
        sz6 sz6Var2;
        lcc lccVar;
        int i2;
        boolean a = to8Var.a(16);
        boolean a2 = to8Var.a(17);
        ija ijaVar = this.c;
        ija a3 = ijaVar.a(a, a2);
        wo8 b = this.d.b(a, a2);
        wo8 b2 = this.e.b(a, a2);
        boolean z4 = true;
        h2c h2cVar = this.j;
        if (!a2 && a && !h2cVar.p()) {
            int i3 = ijaVar.a.b;
            if (h2cVar.o() != 1) {
                g2c m = h2cVar.m(i3, new g2c(), 0L);
                vu5 p = yu5.p();
                int i4 = m.m;
                while (true) {
                    i2 = m.n;
                    if (i4 > i2) {
                        break;
                    }
                    e2c f3 = h2cVar.f(i4, new e2c(), true);
                    f3.c = 0;
                    p.c(f3);
                    i4++;
                }
                m.n = i2 - m.m;
                m.m = 0;
                h2cVar = new f2c(yu5.u(m), p.f(), new int[]{0});
            }
        } else if (z || !a2) {
            h2cVar = h2c.a;
        }
        h2c h2cVar2 = h2cVar;
        if (!to8Var.a(18)) {
            sz6Var = sz6.M;
        } else {
            sz6Var = this.m;
        }
        sz6 sz6Var3 = sz6Var;
        if (!to8Var.a(22)) {
            f = 1.0f;
            f2 = 1.0f;
        } else {
            f = this.n;
            f2 = this.o;
        }
        if (!to8Var.a(21)) {
            y00Var = y00.i;
        } else {
            y00Var = this.q;
        }
        y00 y00Var2 = y00Var;
        if (!to8Var.a(28)) {
            i73Var = i73.d;
        } else {
            i73Var = this.r;
        }
        i73 i73Var2 = i73Var;
        if (!to8Var.a(23)) {
            i = 0;
            z3 = false;
        } else {
            i = this.t;
            z3 = this.u;
        }
        if (!to8Var.a(18)) {
            sz6Var2 = sz6.M;
        } else {
            sz6Var2 = this.B;
        }
        sz6 sz6Var4 = sz6Var2;
        if (!z2 && to8Var.a(30)) {
            lccVar = this.F;
        } else {
            lccVar = lcc.b;
        }
        lcc lccVar2 = lccVar;
        if (!h2cVar2.p() && a3.a.b >= h2cVar2.o()) {
            z4 = false;
        }
        k7f.p(z4);
        return new ep8(this.a, this.b, a3, b, b2, this.f, this.g, this.h, this.i, this.l, h2cVar2, this.k, sz6Var3, f, f2, y00Var2, this.p, i73Var2, this.s, i, z3, this.v, this.w, this.z, this.A, this.x, this.y, sz6Var4, this.C, this.D, this.E, lccVar2, this.G);
    }

    public final Bundle f(int i) {
        Bundle bundle;
        long j;
        long j2;
        long j3;
        int i2;
        boolean z;
        Bundle bundle2;
        ArrayList arrayList;
        int i3;
        e2c e2cVar;
        int i4;
        ga[] gaVarArr;
        Bundle b;
        Bundle bundle3 = new Bundle();
        c94 c94Var = this.a;
        if (c94Var != null) {
            Bundle bundle4 = new Bundle();
            bundle4.putInt(c94.w, c94Var.a);
            bundle4.putLong(c94.x, c94Var.b);
            bundle4.putString(c94.y, c94Var.getMessage());
            bundle4.putBundle(c94.G, c94Var.c);
            Throwable cause = c94Var.getCause();
            if (cause != null) {
                bundle4.putString(c94.E, cause.getClass().getName());
                bundle4.putString(c94.F, cause.getMessage());
            }
            bundle3.putBundle(a0, bundle4);
        }
        int i5 = this.b;
        if (i5 != 0) {
            bundle3.putInt(c0, i5);
        }
        ija ijaVar = this.c;
        if (i < 3 || !ijaVar.equals(ija.l)) {
            bundle3.putBundle(b0, ijaVar.b(i));
        }
        wo8 wo8Var = this.d;
        if (i < 3 || !ija.k.a(wo8Var)) {
            bundle3.putBundle(d0, wo8Var.c(i));
        }
        wo8 wo8Var2 = this.e;
        if (i < 3 || !ija.k.a(wo8Var2)) {
            bundle3.putBundle(e0, wo8Var2.c(i));
        }
        int i6 = this.f;
        if (i6 != 0) {
            bundle3.putInt(f0, i6);
        }
        io8 io8Var = io8.d;
        io8 io8Var2 = this.g;
        if (!io8Var2.equals(io8Var)) {
            Bundle bundle5 = new Bundle();
            bundle5.putFloat(io8.e, io8Var2.a);
            bundle5.putFloat(io8.f, io8Var2.b);
            bundle3.putBundle(I, bundle5);
        }
        int i7 = this.h;
        if (i7 != 0) {
            bundle3.putInt(J, i7);
        }
        boolean z2 = this.i;
        if (z2) {
            bundle3.putBoolean(K, z2);
        }
        d2c d2cVar = h2c.a;
        h2c h2cVar = this.j;
        boolean z3 = false;
        long j4 = 0;
        boolean z4 = true;
        if (!h2cVar.equals(d2cVar)) {
            ArrayList arrayList2 = new ArrayList();
            int o = h2cVar.o();
            g2c g2cVar = new g2c();
            int i8 = 0;
            while (i8 < o) {
                g2c m = h2cVar.m(i8, g2cVar, 0L);
                m.getClass();
                Bundle bundle6 = new Bundle();
                if (!kz6.g.equals(m.b)) {
                    bundle6.putBundle(g2c.r, m.b.b(i, z3));
                }
                long j5 = m.d;
                if (j5 != -9223372036854775807L) {
                    bundle6.putLong(g2c.s, j5);
                }
                long j6 = m.e;
                if (j6 != -9223372036854775807L) {
                    bundle6.putLong(g2c.t, j6);
                }
                long j7 = m.f;
                if (j7 != -9223372036854775807L) {
                    bundle6.putLong(g2c.u, j7);
                }
                boolean z5 = m.g;
                if (z5) {
                    bundle6.putBoolean(g2c.v, z5);
                }
                boolean z6 = m.h;
                if (z6) {
                    bundle6.putBoolean(g2c.w, z6);
                }
                ez6 ez6Var = m.i;
                if (ez6Var != null) {
                    bundle6.putBundle(g2c.x, ez6Var.b());
                }
                boolean z7 = m.j;
                if (z7) {
                    bundle6.putBoolean(g2c.y, z7);
                }
                long j8 = m.k;
                if (j8 != 0) {
                    bundle6.putLong(g2c.z, j8);
                }
                long j9 = m.l;
                if (j9 != -9223372036854775807L) {
                    bundle6.putLong(g2c.A, j9);
                }
                int i9 = m.m;
                if (i9 != 0) {
                    bundle6.putInt(g2c.B, i9);
                }
                int i10 = m.n;
                if (i10 != 0) {
                    bundle6.putInt(g2c.C, i10);
                }
                long j10 = m.o;
                if (j10 != 0) {
                    bundle6.putLong(g2c.D, j10);
                }
                Object obj = m.a;
                if (obj instanceof String) {
                    bundle6.putString(g2c.E, (String) obj);
                }
                arrayList2.add(bundle6);
                i8++;
                z3 = false;
            }
            ArrayList arrayList3 = new ArrayList();
            int h = h2cVar.h();
            e2c e2cVar2 = new e2c();
            int i11 = 0;
            while (i11 < h) {
                e2c f = h2cVar.f(i11, e2cVar2, z4);
                f.getClass();
                Bundle bundle7 = new Bundle();
                int i12 = f.c;
                if (i12 != 0) {
                    bundle7.putInt(e2c.g, i12);
                }
                long j11 = j4;
                long j12 = f.d;
                if (j12 != -9223372036854775807L) {
                    bundle7.putLong(e2c.h, j12);
                }
                long j13 = f.e;
                if (j13 != j11) {
                    bundle7.putLong(e2c.i, j13);
                }
                boolean z8 = f.f;
                if (z8) {
                    bundle7.putBoolean(e2c.j, z8);
                }
                ha haVar = ha.c;
                if (!haVar.equals(haVar)) {
                    String str = e2c.k;
                    Bundle bundle8 = new Bundle();
                    ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>();
                    fa[] faVarArr = haVar.b;
                    i3 = h;
                    int length = faVarArr.length;
                    int i13 = 0;
                    while (i13 < length) {
                        int i14 = i13;
                        fa faVar = faVarArr[i14];
                        faVar.getClass();
                        int i15 = length;
                        Bundle bundle9 = new Bundle();
                        e2c e2cVar3 = e2cVar2;
                        Bundle bundle10 = bundle3;
                        ArrayList arrayList5 = arrayList2;
                        bundle9.putLong(fa.h, j11);
                        bundle9.putInt(fa.i, faVar.a);
                        bundle9.putInt(fa.o, -1);
                        bundle9.putParcelableArrayList(fa.j, new ArrayList<>(Arrays.asList(faVar.b)));
                        String str2 = fa.p;
                        ArrayList<? extends Parcelable> arrayList6 = new ArrayList<>();
                        kz6[] kz6VarArr = faVar.c;
                        int i16 = i11;
                        int length2 = kz6VarArr.length;
                        int i17 = 0;
                        while (i17 < length2) {
                            kz6 kz6Var = kz6VarArr[i17];
                            int i18 = i17;
                            if (kz6Var == null) {
                                b = null;
                            } else {
                                b = kz6Var.b(i, true);
                            }
                            arrayList6.add(b);
                            i17 = i18 + 1;
                        }
                        bundle9.putParcelableArrayList(str2, arrayList6);
                        bundle9.putIntArray(fa.k, faVar.d);
                        bundle9.putLongArray(fa.l, faVar.e);
                        bundle9.putLong(fa.m, 0L);
                        bundle9.putBoolean(fa.n, false);
                        bundle9.putStringArrayList(fa.q, new ArrayList<>(Arrays.asList(faVar.f)));
                        String str3 = fa.s;
                        ArrayList<? extends Parcelable> arrayList7 = new ArrayList<>();
                        for (ga gaVar : faVar.g) {
                            arrayList7.add(null);
                        }
                        bundle9.putParcelableArrayList(str3, arrayList7);
                        bundle9.putBoolean(fa.r, false);
                        arrayList4.add(bundle9);
                        i13 = i14 + 1;
                        length = i15;
                        e2cVar2 = e2cVar3;
                        bundle3 = bundle10;
                        arrayList2 = arrayList5;
                        i11 = i16;
                        j11 = 0;
                    }
                    bundle2 = bundle3;
                    arrayList = arrayList2;
                    e2cVar = e2cVar2;
                    i4 = i11;
                    if (!arrayList4.isEmpty()) {
                        bundle8.putParcelableArrayList(ha.e, arrayList4);
                    }
                    bundle7.putBundle(str, bundle8);
                } else {
                    bundle2 = bundle3;
                    arrayList = arrayList2;
                    i3 = h;
                    e2cVar = e2cVar2;
                    i4 = i11;
                }
                Object obj2 = f.a;
                if (obj2 instanceof String) {
                    bundle7.putString(e2c.l, (String) obj2);
                }
                Object obj3 = f.b;
                if (obj3 instanceof String) {
                    bundle7.putString(e2c.m, (String) obj3);
                }
                arrayList3.add(bundle7);
                i11 = i4 + 1;
                h = i3;
                e2cVar2 = e2cVar;
                bundle3 = bundle2;
                arrayList2 = arrayList;
                j4 = 0;
                z4 = true;
            }
            Bundle bundle11 = bundle3;
            ArrayList arrayList8 = arrayList2;
            int[] iArr = new int[o];
            if (o > 0) {
                z = true;
                i2 = 0;
                iArr[0] = h2cVar.a(true);
            } else {
                i2 = 0;
                z = true;
            }
            int i19 = z ? 1 : 0;
            while (i19 < o) {
                iArr[i19] = h2cVar.e(iArr[i19 - 1], i2, z);
                i19++;
                i2 = 0;
                z = true;
            }
            Bundle bundle12 = new Bundle();
            bundle12.putBinder(h2c.b, new o41(arrayList8));
            bundle12.putBinder(h2c.c, new o41(arrayList3));
            bundle12.putIntArray(h2c.d, iArr);
            bundle = bundle11;
            bundle.putBundle(L, bundle12);
        } else {
            bundle = bundle3;
        }
        int i20 = this.k;
        if (i20 != 0) {
            bundle.putInt(n0, i20);
        }
        qqc qqcVar = qqc.d;
        qqc qqcVar2 = this.l;
        if (!qqcVar2.equals(qqcVar)) {
            Bundle bundle13 = new Bundle();
            int i21 = qqcVar2.a;
            if (i21 != 0) {
                bundle13.putInt(qqc.e, i21);
            }
            int i22 = qqcVar2.b;
            if (i22 != 0) {
                bundle13.putInt(qqc.f, i22);
            }
            float f2 = qqcVar2.c;
            if (f2 != 1.0f) {
                bundle13.putFloat(qqc.g, f2);
            }
            bundle.putBundle(M, bundle13);
        }
        sz6 sz6Var = sz6.M;
        sz6 sz6Var2 = this.m;
        if (!sz6Var2.equals(sz6Var)) {
            bundle.putBundle(N, sz6Var2.c(i));
        }
        float f3 = this.n;
        if (f3 != 1.0f) {
            bundle.putFloat(O, f3);
        }
        float f4 = this.o;
        if (f4 != 1.0f) {
            bundle.putFloat(P, f4);
        }
        int i23 = this.p;
        if (i23 != 0) {
            bundle.putInt(o0, i23);
        }
        y00 y00Var = y00.i;
        y00 y00Var2 = this.q;
        if (!y00Var2.equals(y00Var)) {
            Bundle bundle14 = new Bundle();
            int i24 = y00Var2.a;
            if (i24 != 0) {
                bundle14.putInt(y00.j, i24);
            }
            int i25 = y00Var2.b;
            if (i25 != 0) {
                bundle14.putInt(y00.k, i25);
            }
            int i26 = y00Var2.c;
            if (i26 != 1) {
                bundle14.putInt(y00.l, i26);
            }
            int i27 = y00Var2.d;
            if (i27 != 1) {
                bundle14.putInt(y00.m, i27);
            }
            int i28 = y00Var2.e;
            if (i28 != 0) {
                bundle14.putInt(y00.n, i28);
            }
            boolean z9 = y00Var2.f;
            if (z9) {
                bundle14.putBoolean(y00.o, z9);
            }
            boolean z10 = y00Var2.g;
            if (!z10) {
                bundle14.putBoolean(y00.p, z10);
            }
            bundle.putBundle(Q, bundle14);
        }
        i73 i73Var = i73.d;
        i73 i73Var2 = this.r;
        if (!i73Var2.equals(i73Var)) {
            Bundle bundle15 = new Bundle();
            String str4 = i73.e;
            ii9 ii9Var = i73Var2.a;
            vu5 p = yu5.p();
            for (int i29 = 0; i29 < ii9Var.d; i29++) {
                if (((h73) ii9Var.get(i29)).d == null) {
                    p.c((h73) ii9Var.get(i29));
                }
            }
            ii9 f5 = p.f();
            ArrayList<? extends Parcelable> arrayList9 = new ArrayList<>(f5.d);
            wu5 listIterator = f5.listIterator(0);
            while (listIterator.hasNext()) {
                h73 h73Var = (h73) listIterator.next();
                Bundle a = h73Var.a();
                Bitmap bitmap = h73Var.d;
                if (bitmap != null) {
                    a.putParcelable(h73.w, bitmap);
                }
                arrayList9.add(a);
            }
            bundle15.putParcelableArrayList(str4, arrayList9);
            bundle15.putLong(i73.f, i73Var2.b);
            bundle.putBundle(g0, bundle15);
        }
        rh3 rh3Var = rh3.c;
        rh3 rh3Var2 = this.s;
        if (!rh3Var2.equals(rh3Var)) {
            Bundle bundle16 = new Bundle();
            int i30 = rh3Var2.a;
            if (i30 != 0) {
                bundle16.putInt(rh3.d, i30);
            }
            int i31 = rh3Var2.b;
            if (i31 != 0) {
                bundle16.putInt(rh3.e, i31);
            }
            bundle.putBundle(R, bundle16);
        }
        int i32 = this.t;
        if (i32 != 0) {
            bundle.putInt(S, i32);
        }
        boolean z11 = this.u;
        if (z11) {
            bundle.putBoolean(T, z11);
        }
        boolean z12 = this.v;
        if (z12) {
            bundle.putBoolean(U, z12);
        }
        int i33 = this.w;
        if (i33 != 1) {
            bundle.putInt(V, i33);
        }
        int i34 = this.z;
        if (i34 != 0) {
            bundle.putInt(W, i34);
        }
        int i35 = this.A;
        if (i35 != 1) {
            bundle.putInt(X, i35);
        }
        boolean z13 = this.x;
        if (z13) {
            bundle.putBoolean(Y, z13);
        }
        boolean z14 = this.y;
        if (z14) {
            bundle.putBoolean(Z, z14);
        }
        sz6 sz6Var3 = sz6.M;
        sz6 sz6Var4 = this.B;
        if (!sz6Var4.equals(sz6Var3)) {
            bundle.putBundle(h0, sz6Var4.c(i));
        }
        if (i < 6) {
            j = 0;
        } else {
            j = 5000;
        }
        long j14 = this.C;
        if (j14 != j) {
            bundle.putLong(i0, j14);
        }
        if (i < 6) {
            j2 = 0;
        } else {
            j2 = 15000;
        }
        long j15 = this.D;
        if (j15 != j2) {
            bundle.putLong(j0, j15);
        }
        if (i < 6) {
            j3 = 0;
        } else {
            j3 = 3000;
        }
        long j16 = this.E;
        if (j16 != j3) {
            bundle.putLong(k0, j16);
        }
        lcc lccVar = lcc.b;
        lcc lccVar2 = this.F;
        if (!lccVar2.equals(lccVar)) {
            Bundle bundle17 = new Bundle();
            bundle17.putParcelableArrayList(lcc.c, n41.c(lccVar2.a, new y41((byte) 20)));
            bundle.putBundle(m0, bundle17);
        }
        icc iccVar = icc.J;
        icc iccVar2 = this.G;
        if (!iccVar2.equals(iccVar)) {
            bundle.putBundle(l0, iccVar2.c());
        }
        return bundle;
    }
}
