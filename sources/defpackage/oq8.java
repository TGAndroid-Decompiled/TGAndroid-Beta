package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
public final class oq8 {
    public static final oq8 H;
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
    public final c17 B;
    public final long C;
    public final long D;
    public final long E;
    public final l0f F;
    public final j0f G;
    public final o94 a;
    public final int b;
    public final dka c;
    public final gq8 d;
    public final gq8 e;
    public final int f;
    public final rp8 g;
    public final int h;
    public final boolean i;
    public final dqe j;
    public final int k;
    public final ahf l;
    public final c17 m;
    public final float n;
    public final float o;
    public final int p;
    public final n10 q;
    public final l63 r;
    public final ii3 s;
    public final int t;
    public final boolean u;
    public final boolean v;
    public final int w;
    public final boolean x;
    public final boolean y;
    public final int z;

    static {
        dka dkaVar = dka.l;
        gq8 gq8Var = dka.k;
        rp8 rp8Var = rp8.d;
        ahf ahfVar = ahf.d;
        zpe zpeVar = dqe.a;
        c17 c17Var = c17.M;
        H = new oq8(null, 0, dkaVar, gq8Var, gq8Var, 0, rp8Var, 0, false, ahfVar, zpeVar, 0, c17Var, 1.0f, 1.0f, n10.i, 0, l63.d, ii3.c, 0, false, false, 1, 0, 1, false, false, c17Var, 5000L, 15000L, 3000L, l0f.b, j0f.J);
        String str = lbf.a;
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

    public oq8(o94 o94Var, int i, dka dkaVar, gq8 gq8Var, gq8 gq8Var2, int i2, rp8 rp8Var, int i3, boolean z, ahf ahfVar, dqe dqeVar, int i4, c17 c17Var, float f, float f2, n10 n10Var, int i5, l63 l63Var, ii3 ii3Var, int i6, boolean z2, boolean z3, int i7, int i8, int i9, boolean z4, boolean z5, c17 c17Var2, long j, long j2, long j3, l0f l0fVar, j0f j0fVar) {
        this.a = o94Var;
        this.b = i;
        this.c = dkaVar;
        this.d = gq8Var;
        this.e = gq8Var2;
        this.f = i2;
        this.g = rp8Var;
        this.h = i3;
        this.i = z;
        this.l = ahfVar;
        this.j = dqeVar;
        this.k = i4;
        this.m = c17Var;
        this.n = f;
        this.o = f2;
        this.p = i5;
        this.q = n10Var;
        this.r = l63Var;
        this.s = ii3Var;
        this.t = i6;
        this.u = z2;
        this.v = z3;
        this.w = i7;
        this.z = i8;
        this.A = i9;
        this.x = z4;
        this.y = z5;
        this.B = c17Var2;
        this.C = j;
        this.D = j2;
        this.E = j3;
        this.F = l0fVar;
        this.G = j0fVar;
    }

    public final oq8 a(l0f l0fVar) {
        boolean z;
        dqe dqeVar = this.j;
        boolean p = dqeVar.p();
        dka dkaVar = this.c;
        if (!p && dkaVar.a.b >= dqeVar.o()) {
            z = false;
        } else {
            z = true;
        }
        wyh.q(z);
        return new oq8(this.a, this.b, dkaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, dqeVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, l0fVar, this.G);
    }

    public final oq8 b(int i, int i2, boolean z) {
        boolean z2;
        boolean z3 = false;
        int i3 = this.A;
        if (i3 == 3 && z && i2 == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        dqe dqeVar = this.j;
        boolean p = dqeVar.p();
        dka dkaVar = this.c;
        if (p || dkaVar.a.b < dqeVar.o()) {
            z3 = true;
        }
        wyh.q(z3);
        return new oq8(this.a, this.b, dkaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, dqeVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, z, i, i2, i3, z2, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final oq8 c(dqe dqeVar, dka dkaVar, int i) {
        boolean z;
        if (!dqeVar.p() && dkaVar.a.b >= dqeVar.o()) {
            z = false;
        } else {
            z = true;
        }
        wyh.q(z);
        return new oq8(this.a, this.b, dkaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, dqeVar, i, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final oq8 d(j0f j0fVar) {
        boolean z;
        dqe dqeVar = this.j;
        boolean p = dqeVar.p();
        dka dkaVar = this.c;
        if (!p && dkaVar.a.b >= dqeVar.o()) {
            z = false;
        } else {
            z = true;
        }
        wyh.q(z);
        return new oq8(this.a, this.b, dkaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, dqeVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, j0fVar);
    }

    public final oq8 e(dq8 dq8Var, boolean z, boolean z2) {
        c17 c17Var;
        float f;
        float f2;
        n10 n10Var;
        l63 l63Var;
        int i;
        boolean z3;
        c17 c17Var2;
        l0f l0fVar;
        int i2;
        boolean a = dq8Var.a(16);
        boolean a2 = dq8Var.a(17);
        dka dkaVar = this.c;
        dka a3 = dkaVar.a(a, a2);
        gq8 b = this.d.b(a, a2);
        gq8 b2 = this.e.b(a, a2);
        boolean z4 = true;
        dqe dqeVar = this.j;
        if (!a2 && a && !dqeVar.p()) {
            int i3 = dkaVar.a.b;
            if (dqeVar.o() != 1) {
                cqe m = dqeVar.m(i3, new cqe(), 0L);
                dv5 p = fv5.p();
                int i4 = m.m;
                while (true) {
                    i2 = m.n;
                    if (i4 > i2) {
                        break;
                    }
                    aqe f3 = dqeVar.f(i4, new aqe(), true);
                    f3.c = 0;
                    p.c(f3);
                    i4++;
                }
                m.n = i2 - m.m;
                m.m = 0;
                dqeVar = new bqe(fv5.u(m), p.g(), new int[]{0});
            }
        } else if (z || !a2) {
            dqeVar = dqe.a;
        }
        dqe dqeVar2 = dqeVar;
        if (!dq8Var.a(18)) {
            c17Var = c17.M;
        } else {
            c17Var = this.m;
        }
        c17 c17Var3 = c17Var;
        if (!dq8Var.a(22)) {
            f = 1.0f;
            f2 = 1.0f;
        } else {
            f = this.n;
            f2 = this.o;
        }
        if (!dq8Var.a(21)) {
            n10Var = n10.i;
        } else {
            n10Var = this.q;
        }
        n10 n10Var2 = n10Var;
        if (!dq8Var.a(28)) {
            l63Var = l63.d;
        } else {
            l63Var = this.r;
        }
        l63 l63Var2 = l63Var;
        if (!dq8Var.a(23)) {
            i = 0;
            z3 = false;
        } else {
            i = this.t;
            z3 = this.u;
        }
        if (!dq8Var.a(18)) {
            c17Var2 = c17.M;
        } else {
            c17Var2 = this.B;
        }
        c17 c17Var4 = c17Var2;
        if (!z2 && dq8Var.a(30)) {
            l0fVar = this.F;
        } else {
            l0fVar = l0f.b;
        }
        l0f l0fVar2 = l0fVar;
        if (!dqeVar2.p() && a3.a.b >= dqeVar2.o()) {
            z4 = false;
        }
        wyh.q(z4);
        return new oq8(this.a, this.b, a3, b, b2, this.f, this.g, this.h, this.i, this.l, dqeVar2, this.k, c17Var3, f, f2, n10Var2, this.p, l63Var2, this.s, i, z3, this.v, this.w, this.z, this.A, this.x, this.y, c17Var4, this.C, this.D, this.E, l0fVar2, this.G);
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
        aqe aqeVar;
        int i4;
        ea[] eaVarArr;
        Bundle b;
        Bundle bundle3 = new Bundle();
        o94 o94Var = this.a;
        if (o94Var != null) {
            Bundle bundle4 = new Bundle();
            bundle4.putInt(o94.w, o94Var.a);
            bundle4.putLong(o94.x, o94Var.b);
            bundle4.putString(o94.y, o94Var.getMessage());
            bundle4.putBundle(o94.J, o94Var.c);
            Throwable cause = o94Var.getCause();
            if (cause != null) {
                bundle4.putString(o94.H, cause.getClass().getName());
                bundle4.putString(o94.I, cause.getMessage());
            }
            bundle3.putBundle(a0, bundle4);
        }
        int i5 = this.b;
        if (i5 != 0) {
            bundle3.putInt(c0, i5);
        }
        dka dkaVar = this.c;
        if (i < 3 || !dkaVar.equals(dka.l)) {
            bundle3.putBundle(b0, dkaVar.b(i));
        }
        gq8 gq8Var = this.d;
        if (i < 3 || !dka.k.a(gq8Var)) {
            bundle3.putBundle(d0, gq8Var.c(i));
        }
        gq8 gq8Var2 = this.e;
        if (i < 3 || !dka.k.a(gq8Var2)) {
            bundle3.putBundle(e0, gq8Var2.c(i));
        }
        int i6 = this.f;
        if (i6 != 0) {
            bundle3.putInt(f0, i6);
        }
        rp8 rp8Var = rp8.d;
        rp8 rp8Var2 = this.g;
        if (!rp8Var2.equals(rp8Var)) {
            Bundle bundle5 = new Bundle();
            bundle5.putFloat(rp8.e, rp8Var2.a);
            bundle5.putFloat(rp8.f, rp8Var2.b);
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
        zpe zpeVar = dqe.a;
        dqe dqeVar = this.j;
        boolean z3 = false;
        long j4 = 0;
        boolean z4 = true;
        if (!dqeVar.equals(zpeVar)) {
            ArrayList arrayList2 = new ArrayList();
            int o = dqeVar.o();
            cqe cqeVar = new cqe();
            int i8 = 0;
            while (i8 < o) {
                cqe m = dqeVar.m(i8, cqeVar, 0L);
                m.getClass();
                Bundle bundle6 = new Bundle();
                if (!u07.g.equals(m.b)) {
                    bundle6.putBundle(cqe.r, m.b.b(i, z3));
                }
                long j5 = m.d;
                if (j5 != -9223372036854775807L) {
                    bundle6.putLong(cqe.s, j5);
                }
                long j6 = m.e;
                if (j6 != -9223372036854775807L) {
                    bundle6.putLong(cqe.t, j6);
                }
                long j7 = m.f;
                if (j7 != -9223372036854775807L) {
                    bundle6.putLong(cqe.u, j7);
                }
                boolean z5 = m.g;
                if (z5) {
                    bundle6.putBoolean(cqe.v, z5);
                }
                boolean z6 = m.h;
                if (z6) {
                    bundle6.putBoolean(cqe.w, z6);
                }
                o07 o07Var = m.i;
                if (o07Var != null) {
                    bundle6.putBundle(cqe.x, o07Var.b());
                }
                boolean z7 = m.j;
                if (z7) {
                    bundle6.putBoolean(cqe.y, z7);
                }
                long j8 = m.k;
                if (j8 != 0) {
                    bundle6.putLong(cqe.z, j8);
                }
                long j9 = m.l;
                if (j9 != -9223372036854775807L) {
                    bundle6.putLong(cqe.A, j9);
                }
                int i9 = m.m;
                if (i9 != 0) {
                    bundle6.putInt(cqe.B, i9);
                }
                int i10 = m.n;
                if (i10 != 0) {
                    bundle6.putInt(cqe.C, i10);
                }
                long j10 = m.o;
                if (j10 != 0) {
                    bundle6.putLong(cqe.D, j10);
                }
                Object obj = m.a;
                if (obj instanceof String) {
                    bundle6.putString(cqe.E, (String) obj);
                }
                arrayList2.add(bundle6);
                i8++;
                z3 = false;
            }
            ArrayList arrayList3 = new ArrayList();
            int h = dqeVar.h();
            aqe aqeVar2 = new aqe();
            int i11 = 0;
            while (i11 < h) {
                aqe f = dqeVar.f(i11, aqeVar2, z4);
                f.getClass();
                Bundle bundle7 = new Bundle();
                int i12 = f.c;
                if (i12 != 0) {
                    bundle7.putInt(aqe.g, i12);
                }
                long j11 = j4;
                long j12 = f.d;
                if (j12 != -9223372036854775807L) {
                    bundle7.putLong(aqe.h, j12);
                }
                long j13 = f.e;
                if (j13 != j11) {
                    bundle7.putLong(aqe.i, j13);
                }
                boolean z8 = f.f;
                if (z8) {
                    bundle7.putBoolean(aqe.j, z8);
                }
                fa faVar = fa.c;
                if (!faVar.equals(faVar)) {
                    String str = aqe.k;
                    Bundle bundle8 = new Bundle();
                    ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>();
                    da[] daVarArr = faVar.b;
                    i3 = h;
                    int length = daVarArr.length;
                    int i13 = 0;
                    while (i13 < length) {
                        int i14 = i13;
                        da daVar = daVarArr[i14];
                        daVar.getClass();
                        int i15 = length;
                        Bundle bundle9 = new Bundle();
                        aqe aqeVar3 = aqeVar2;
                        Bundle bundle10 = bundle3;
                        ArrayList arrayList5 = arrayList2;
                        bundle9.putLong(da.h, j11);
                        bundle9.putInt(da.i, daVar.a);
                        bundle9.putInt(da.o, -1);
                        bundle9.putParcelableArrayList(da.j, new ArrayList<>(Arrays.asList(daVar.b)));
                        String str2 = da.p;
                        ArrayList<? extends Parcelable> arrayList6 = new ArrayList<>();
                        u07[] u07VarArr = daVar.c;
                        int i16 = i11;
                        int length2 = u07VarArr.length;
                        int i17 = 0;
                        while (i17 < length2) {
                            u07 u07Var = u07VarArr[i17];
                            int i18 = i17;
                            if (u07Var == null) {
                                b = null;
                            } else {
                                b = u07Var.b(i, true);
                            }
                            arrayList6.add(b);
                            i17 = i18 + 1;
                        }
                        bundle9.putParcelableArrayList(str2, arrayList6);
                        bundle9.putIntArray(da.k, daVar.d);
                        bundle9.putLongArray(da.l, daVar.e);
                        bundle9.putLong(da.m, 0L);
                        bundle9.putBoolean(da.n, false);
                        bundle9.putStringArrayList(da.q, new ArrayList<>(Arrays.asList(daVar.f)));
                        String str3 = da.s;
                        ArrayList<? extends Parcelable> arrayList7 = new ArrayList<>();
                        for (ea eaVar : daVar.g) {
                            arrayList7.add(null);
                        }
                        bundle9.putParcelableArrayList(str3, arrayList7);
                        bundle9.putBoolean(da.r, false);
                        arrayList4.add(bundle9);
                        i13 = i14 + 1;
                        length = i15;
                        aqeVar2 = aqeVar3;
                        bundle3 = bundle10;
                        arrayList2 = arrayList5;
                        i11 = i16;
                        j11 = 0;
                    }
                    bundle2 = bundle3;
                    arrayList = arrayList2;
                    aqeVar = aqeVar2;
                    i4 = i11;
                    if (!arrayList4.isEmpty()) {
                        bundle8.putParcelableArrayList(fa.e, arrayList4);
                    }
                    bundle7.putBundle(str, bundle8);
                } else {
                    bundle2 = bundle3;
                    arrayList = arrayList2;
                    i3 = h;
                    aqeVar = aqeVar2;
                    i4 = i11;
                }
                Object obj2 = f.a;
                if (obj2 instanceof String) {
                    bundle7.putString(aqe.l, (String) obj2);
                }
                Object obj3 = f.b;
                if (obj3 instanceof String) {
                    bundle7.putString(aqe.m, (String) obj3);
                }
                arrayList3.add(bundle7);
                i11 = i4 + 1;
                h = i3;
                aqeVar2 = aqeVar;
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
                iArr[0] = dqeVar.a(true);
            } else {
                i2 = 0;
                z = true;
            }
            int i19 = z ? 1 : 0;
            while (i19 < o) {
                iArr[i19] = dqeVar.e(iArr[i19 - 1], i2, z);
                i19++;
                i2 = 0;
                z = true;
            }
            Bundle bundle12 = new Bundle();
            bundle12.putBinder(dqe.b, new x41(arrayList8));
            bundle12.putBinder(dqe.c, new x41(arrayList3));
            bundle12.putIntArray(dqe.d, iArr);
            bundle = bundle11;
            bundle.putBundle(L, bundle12);
        } else {
            bundle = bundle3;
        }
        int i20 = this.k;
        if (i20 != 0) {
            bundle.putInt(n0, i20);
        }
        ahf ahfVar = ahf.d;
        ahf ahfVar2 = this.l;
        if (!ahfVar2.equals(ahfVar)) {
            Bundle bundle13 = new Bundle();
            int i21 = ahfVar2.a;
            if (i21 != 0) {
                bundle13.putInt(ahf.e, i21);
            }
            int i22 = ahfVar2.b;
            if (i22 != 0) {
                bundle13.putInt(ahf.f, i22);
            }
            float f2 = ahfVar2.c;
            if (f2 != 1.0f) {
                bundle13.putFloat(ahf.g, f2);
            }
            bundle.putBundle(M, bundle13);
        }
        c17 c17Var = c17.M;
        c17 c17Var2 = this.m;
        if (!c17Var2.equals(c17Var)) {
            bundle.putBundle(N, c17Var2.c(i));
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
        n10 n10Var = n10.i;
        n10 n10Var2 = this.q;
        if (!n10Var2.equals(n10Var)) {
            Bundle bundle14 = new Bundle();
            int i24 = n10Var2.a;
            if (i24 != 0) {
                bundle14.putInt(n10.j, i24);
            }
            int i25 = n10Var2.b;
            if (i25 != 0) {
                bundle14.putInt(n10.k, i25);
            }
            int i26 = n10Var2.c;
            if (i26 != 1) {
                bundle14.putInt(n10.l, i26);
            }
            int i27 = n10Var2.d;
            if (i27 != 1) {
                bundle14.putInt(n10.m, i27);
            }
            int i28 = n10Var2.e;
            if (i28 != 0) {
                bundle14.putInt(n10.n, i28);
            }
            boolean z9 = n10Var2.f;
            if (z9) {
                bundle14.putBoolean(n10.o, z9);
            }
            boolean z10 = n10Var2.g;
            if (!z10) {
                bundle14.putBoolean(n10.p, z10);
            }
            bundle.putBundle(Q, bundle14);
        }
        l63 l63Var = l63.d;
        l63 l63Var2 = this.r;
        if (!l63Var2.equals(l63Var)) {
            Bundle bundle15 = new Bundle();
            String str4 = l63.e;
            gj9 gj9Var = l63Var2.a;
            dv5 p = fv5.p();
            for (int i29 = 0; i29 < gj9Var.d; i29++) {
                if (((k63) gj9Var.get(i29)).d == null) {
                    p.c((k63) gj9Var.get(i29));
                }
            }
            gj9 g = p.g();
            ArrayList<? extends Parcelable> arrayList9 = new ArrayList<>(g.d);
            yr4 listIterator = g.listIterator(0);
            while (listIterator.hasNext()) {
                k63 k63Var = (k63) listIterator.next();
                Bundle a = k63Var.a();
                Bitmap bitmap = k63Var.d;
                if (bitmap != null) {
                    a.putParcelable(k63.w, bitmap);
                }
                arrayList9.add(a);
            }
            bundle15.putParcelableArrayList(str4, arrayList9);
            bundle15.putLong(l63.f, l63Var2.b);
            bundle.putBundle(g0, bundle15);
        }
        ii3 ii3Var = ii3.c;
        ii3 ii3Var2 = this.s;
        if (!ii3Var2.equals(ii3Var)) {
            Bundle bundle16 = new Bundle();
            int i30 = ii3Var2.a;
            if (i30 != 0) {
                bundle16.putInt(ii3.d, i30);
            }
            int i31 = ii3Var2.b;
            if (i31 != 0) {
                bundle16.putInt(ii3.e, i31);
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
        c17 c17Var3 = c17.M;
        c17 c17Var4 = this.B;
        if (!c17Var4.equals(c17Var3)) {
            bundle.putBundle(h0, c17Var4.c(i));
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
        l0f l0fVar = l0f.b;
        l0f l0fVar2 = this.F;
        if (!l0fVar2.equals(l0fVar)) {
            Bundle bundle17 = new Bundle();
            bundle17.putParcelableArrayList(l0f.c, w41.e(l0fVar2.a, new h51((byte) 20)));
            bundle.putBundle(m0, bundle17);
        }
        j0f j0fVar = j0f.J;
        j0f j0fVar2 = this.G;
        if (!j0fVar2.equals(j0fVar)) {
            bundle.putBundle(l0, j0fVar2.c());
        }
        return bundle;
    }
}
