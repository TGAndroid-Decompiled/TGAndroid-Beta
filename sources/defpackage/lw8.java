package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
public final class lw8 {
    public static final lw8 H;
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
    public final l67 B;
    public final long C;
    public final long D;
    public final long E;
    public final tlc F;
    public final qlc G;
    public final hd4 a;
    public final int b;
    public final zra c;
    public final dw8 d;
    public final dw8 e;
    public final int f;
    public final ov8 g;
    public final int h;
    public final boolean i;
    public final lbc j;
    public final int k;
    public final a2d l;
    public final l67 m;
    public final float n;
    public final float o;
    public final int p;
    public final e20 q;
    public final n93 r;
    public final jl3 s;
    public final int t;
    public final boolean u;
    public final boolean v;
    public final int w;
    public final boolean x;
    public final boolean y;
    public final int z;

    static {
        zra zraVar = zra.l;
        dw8 dw8Var = zra.k;
        ov8 ov8Var = ov8.d;
        a2d a2dVar = a2d.d;
        hbc hbcVar = lbc.a;
        l67 l67Var = l67.M;
        H = new lw8(null, 0, zraVar, dw8Var, dw8Var, 0, ov8Var, 0, false, a2dVar, hbcVar, 0, l67Var, 1.0f, 1.0f, e20.i, 0, n93.d, jl3.c, 0, false, false, 1, 0, 1, false, false, l67Var, 5000L, 15000L, 3000L, tlc.b, qlc.J);
        String str = swc.a;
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

    public lw8(hd4 hd4Var, int i, zra zraVar, dw8 dw8Var, dw8 dw8Var2, int i2, ov8 ov8Var, int i3, boolean z, a2d a2dVar, lbc lbcVar, int i4, l67 l67Var, float f, float f2, e20 e20Var, int i5, n93 n93Var, jl3 jl3Var, int i6, boolean z2, boolean z3, int i7, int i8, int i9, boolean z4, boolean z5, l67 l67Var2, long j, long j2, long j3, tlc tlcVar, qlc qlcVar) {
        this.a = hd4Var;
        this.b = i;
        this.c = zraVar;
        this.d = dw8Var;
        this.e = dw8Var2;
        this.f = i2;
        this.g = ov8Var;
        this.h = i3;
        this.i = z;
        this.l = a2dVar;
        this.j = lbcVar;
        this.k = i4;
        this.m = l67Var;
        this.n = f;
        this.o = f2;
        this.p = i5;
        this.q = e20Var;
        this.r = n93Var;
        this.s = jl3Var;
        this.t = i6;
        this.u = z2;
        this.v = z3;
        this.w = i7;
        this.z = i8;
        this.A = i9;
        this.x = z4;
        this.y = z5;
        this.B = l67Var2;
        this.C = j;
        this.D = j2;
        this.E = j3;
        this.F = tlcVar;
        this.G = qlcVar;
    }

    public final lw8 a(tlc tlcVar) {
        boolean z;
        lbc lbcVar = this.j;
        boolean p = lbcVar.p();
        zra zraVar = this.c;
        if (!p && zraVar.a.b >= lbcVar.o()) {
            z = false;
        } else {
            z = true;
        }
        tjf.q(z);
        return new lw8(this.a, this.b, zraVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, lbcVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, tlcVar, this.G);
    }

    public final lw8 b(int i, int i2, boolean z) {
        boolean z2;
        boolean z3 = false;
        int i3 = this.A;
        if (i3 == 3 && z && i2 == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        lbc lbcVar = this.j;
        boolean p = lbcVar.p();
        zra zraVar = this.c;
        if (p || zraVar.a.b < lbcVar.o()) {
            z3 = true;
        }
        tjf.q(z3);
        return new lw8(this.a, this.b, zraVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, lbcVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, z, i, i2, i3, z2, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final lw8 c(lbc lbcVar, zra zraVar, int i) {
        boolean z;
        if (!lbcVar.p() && zraVar.a.b >= lbcVar.o()) {
            z = false;
        } else {
            z = true;
        }
        tjf.q(z);
        return new lw8(this.a, this.b, zraVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, lbcVar, i, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final lw8 d(qlc qlcVar) {
        boolean z;
        lbc lbcVar = this.j;
        boolean p = lbcVar.p();
        zra zraVar = this.c;
        if (!p && zraVar.a.b >= lbcVar.o()) {
            z = false;
        } else {
            z = true;
        }
        tjf.q(z);
        return new lw8(this.a, this.b, zraVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, lbcVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, qlcVar);
    }

    public final lw8 e(aw8 aw8Var, boolean z, boolean z2) {
        l67 l67Var;
        float f;
        float f2;
        e20 e20Var;
        n93 n93Var;
        int i;
        boolean z3;
        l67 l67Var2;
        tlc tlcVar;
        int i2;
        boolean a = aw8Var.a(16);
        boolean a2 = aw8Var.a(17);
        zra zraVar = this.c;
        zra a3 = zraVar.a(a, a2);
        dw8 b = this.d.b(a, a2);
        dw8 b2 = this.e.b(a, a2);
        boolean z4 = true;
        lbc lbcVar = this.j;
        if (!a2 && a && !lbcVar.p()) {
            int i3 = zraVar.a.b;
            if (lbcVar.o() != 1) {
                kbc m = lbcVar.m(i3, new kbc(), 0L);
                v06 p = x06.p();
                int i4 = m.m;
                while (true) {
                    i2 = m.n;
                    if (i4 > i2) {
                        break;
                    }
                    ibc f3 = lbcVar.f(i4, new ibc(), true);
                    f3.c = 0;
                    p.c(f3);
                    i4++;
                }
                m.n = i2 - m.m;
                m.m = 0;
                lbcVar = new jbc(x06.u(m), p.g(), new int[]{0});
            }
        } else if (z || !a2) {
            lbcVar = lbc.a;
        }
        lbc lbcVar2 = lbcVar;
        if (!aw8Var.a(18)) {
            l67Var = l67.M;
        } else {
            l67Var = this.m;
        }
        l67 l67Var3 = l67Var;
        if (!aw8Var.a(22)) {
            f = 1.0f;
            f2 = 1.0f;
        } else {
            f = this.n;
            f2 = this.o;
        }
        if (!aw8Var.a(21)) {
            e20Var = e20.i;
        } else {
            e20Var = this.q;
        }
        e20 e20Var2 = e20Var;
        if (!aw8Var.a(28)) {
            n93Var = n93.d;
        } else {
            n93Var = this.r;
        }
        n93 n93Var2 = n93Var;
        if (!aw8Var.a(23)) {
            i = 0;
            z3 = false;
        } else {
            i = this.t;
            z3 = this.u;
        }
        if (!aw8Var.a(18)) {
            l67Var2 = l67.M;
        } else {
            l67Var2 = this.B;
        }
        l67 l67Var4 = l67Var2;
        if (!z2 && aw8Var.a(30)) {
            tlcVar = this.F;
        } else {
            tlcVar = tlc.b;
        }
        tlc tlcVar2 = tlcVar;
        if (!lbcVar2.p() && a3.a.b >= lbcVar2.o()) {
            z4 = false;
        }
        tjf.q(z4);
        return new lw8(this.a, this.b, a3, b, b2, this.f, this.g, this.h, this.i, this.l, lbcVar2, this.k, l67Var3, f, f2, e20Var2, this.p, n93Var2, this.s, i, z3, this.v, this.w, this.z, this.A, this.x, this.y, l67Var4, this.C, this.D, this.E, tlcVar2, this.G);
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
        ibc ibcVar;
        int i4;
        ga[] gaVarArr;
        Bundle b;
        Bundle bundle3 = new Bundle();
        hd4 hd4Var = this.a;
        if (hd4Var != null) {
            Bundle bundle4 = new Bundle();
            bundle4.putInt(hd4.w, hd4Var.a);
            bundle4.putLong(hd4.x, hd4Var.b);
            bundle4.putString(hd4.y, hd4Var.getMessage());
            bundle4.putBundle(hd4.J, hd4Var.c);
            Throwable cause = hd4Var.getCause();
            if (cause != null) {
                bundle4.putString(hd4.H, cause.getClass().getName());
                bundle4.putString(hd4.I, cause.getMessage());
            }
            bundle3.putBundle(a0, bundle4);
        }
        int i5 = this.b;
        if (i5 != 0) {
            bundle3.putInt(c0, i5);
        }
        zra zraVar = this.c;
        if (i < 3 || !zraVar.equals(zra.l)) {
            bundle3.putBundle(b0, zraVar.b(i));
        }
        dw8 dw8Var = this.d;
        if (i < 3 || !zra.k.a(dw8Var)) {
            bundle3.putBundle(d0, dw8Var.c(i));
        }
        dw8 dw8Var2 = this.e;
        if (i < 3 || !zra.k.a(dw8Var2)) {
            bundle3.putBundle(e0, dw8Var2.c(i));
        }
        int i6 = this.f;
        if (i6 != 0) {
            bundle3.putInt(f0, i6);
        }
        ov8 ov8Var = ov8.d;
        ov8 ov8Var2 = this.g;
        if (!ov8Var2.equals(ov8Var)) {
            Bundle bundle5 = new Bundle();
            bundle5.putFloat(ov8.e, ov8Var2.a);
            bundle5.putFloat(ov8.f, ov8Var2.b);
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
        hbc hbcVar = lbc.a;
        lbc lbcVar = this.j;
        boolean z3 = false;
        long j4 = 0;
        boolean z4 = true;
        if (!lbcVar.equals(hbcVar)) {
            ArrayList arrayList2 = new ArrayList();
            int o = lbcVar.o();
            kbc kbcVar = new kbc();
            int i8 = 0;
            while (i8 < o) {
                kbc m = lbcVar.m(i8, kbcVar, 0L);
                m.getClass();
                Bundle bundle6 = new Bundle();
                if (!d67.g.equals(m.b)) {
                    bundle6.putBundle(kbc.r, m.b.b(i, z3));
                }
                long j5 = m.d;
                if (j5 != -9223372036854775807L) {
                    bundle6.putLong(kbc.s, j5);
                }
                long j6 = m.e;
                if (j6 != -9223372036854775807L) {
                    bundle6.putLong(kbc.t, j6);
                }
                long j7 = m.f;
                if (j7 != -9223372036854775807L) {
                    bundle6.putLong(kbc.u, j7);
                }
                boolean z5 = m.g;
                if (z5) {
                    bundle6.putBoolean(kbc.v, z5);
                }
                boolean z6 = m.h;
                if (z6) {
                    bundle6.putBoolean(kbc.w, z6);
                }
                x57 x57Var = m.i;
                if (x57Var != null) {
                    bundle6.putBundle(kbc.x, x57Var.b());
                }
                boolean z7 = m.j;
                if (z7) {
                    bundle6.putBoolean(kbc.y, z7);
                }
                long j8 = m.k;
                if (j8 != 0) {
                    bundle6.putLong(kbc.z, j8);
                }
                long j9 = m.l;
                if (j9 != -9223372036854775807L) {
                    bundle6.putLong(kbc.A, j9);
                }
                int i9 = m.m;
                if (i9 != 0) {
                    bundle6.putInt(kbc.B, i9);
                }
                int i10 = m.n;
                if (i10 != 0) {
                    bundle6.putInt(kbc.C, i10);
                }
                long j10 = m.o;
                if (j10 != 0) {
                    bundle6.putLong(kbc.D, j10);
                }
                Object obj = m.a;
                if (obj instanceof String) {
                    bundle6.putString(kbc.E, (String) obj);
                }
                arrayList2.add(bundle6);
                i8++;
                z3 = false;
            }
            ArrayList arrayList3 = new ArrayList();
            int h = lbcVar.h();
            ibc ibcVar2 = new ibc();
            int i11 = 0;
            while (i11 < h) {
                ibc f = lbcVar.f(i11, ibcVar2, z4);
                f.getClass();
                Bundle bundle7 = new Bundle();
                int i12 = f.c;
                if (i12 != 0) {
                    bundle7.putInt(ibc.g, i12);
                }
                long j11 = j4;
                long j12 = f.d;
                if (j12 != -9223372036854775807L) {
                    bundle7.putLong(ibc.h, j12);
                }
                long j13 = f.e;
                if (j13 != j11) {
                    bundle7.putLong(ibc.i, j13);
                }
                boolean z8 = f.f;
                if (z8) {
                    bundle7.putBoolean(ibc.j, z8);
                }
                ha haVar = ha.c;
                if (!haVar.equals(haVar)) {
                    String str = ibc.k;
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
                        ibc ibcVar3 = ibcVar2;
                        Bundle bundle10 = bundle3;
                        ArrayList arrayList5 = arrayList2;
                        bundle9.putLong(fa.h, j11);
                        bundle9.putInt(fa.i, faVar.a);
                        bundle9.putInt(fa.o, -1);
                        bundle9.putParcelableArrayList(fa.j, new ArrayList<>(Arrays.asList(faVar.b)));
                        String str2 = fa.p;
                        ArrayList<? extends Parcelable> arrayList6 = new ArrayList<>();
                        d67[] d67VarArr = faVar.c;
                        int i16 = i11;
                        int length2 = d67VarArr.length;
                        int i17 = 0;
                        while (i17 < length2) {
                            d67 d67Var = d67VarArr[i17];
                            int i18 = i17;
                            if (d67Var == null) {
                                b = null;
                            } else {
                                b = d67Var.b(i, true);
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
                        ibcVar2 = ibcVar3;
                        bundle3 = bundle10;
                        arrayList2 = arrayList5;
                        i11 = i16;
                        j11 = 0;
                    }
                    bundle2 = bundle3;
                    arrayList = arrayList2;
                    ibcVar = ibcVar2;
                    i4 = i11;
                    if (!arrayList4.isEmpty()) {
                        bundle8.putParcelableArrayList(ha.e, arrayList4);
                    }
                    bundle7.putBundle(str, bundle8);
                } else {
                    bundle2 = bundle3;
                    arrayList = arrayList2;
                    i3 = h;
                    ibcVar = ibcVar2;
                    i4 = i11;
                }
                Object obj2 = f.a;
                if (obj2 instanceof String) {
                    bundle7.putString(ibc.l, (String) obj2);
                }
                Object obj3 = f.b;
                if (obj3 instanceof String) {
                    bundle7.putString(ibc.m, (String) obj3);
                }
                arrayList3.add(bundle7);
                i11 = i4 + 1;
                h = i3;
                ibcVar2 = ibcVar;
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
                iArr[0] = lbcVar.a(true);
            } else {
                i2 = 0;
                z = true;
            }
            int i19 = z ? 1 : 0;
            while (i19 < o) {
                iArr[i19] = lbcVar.e(iArr[i19 - 1], i2, z);
                i19++;
                i2 = 0;
                z = true;
            }
            Bundle bundle12 = new Bundle();
            bundle12.putBinder(lbc.b, new d61(arrayList8));
            bundle12.putBinder(lbc.c, new d61(arrayList3));
            bundle12.putIntArray(lbc.d, iArr);
            bundle = bundle11;
            bundle.putBundle(L, bundle12);
        } else {
            bundle = bundle3;
        }
        int i20 = this.k;
        if (i20 != 0) {
            bundle.putInt(n0, i20);
        }
        a2d a2dVar = a2d.d;
        a2d a2dVar2 = this.l;
        if (!a2dVar2.equals(a2dVar)) {
            Bundle bundle13 = new Bundle();
            int i21 = a2dVar2.a;
            if (i21 != 0) {
                bundle13.putInt(a2d.e, i21);
            }
            int i22 = a2dVar2.b;
            if (i22 != 0) {
                bundle13.putInt(a2d.f, i22);
            }
            float f2 = a2dVar2.c;
            if (f2 != 1.0f) {
                bundle13.putFloat(a2d.g, f2);
            }
            bundle.putBundle(M, bundle13);
        }
        l67 l67Var = l67.M;
        l67 l67Var2 = this.m;
        if (!l67Var2.equals(l67Var)) {
            bundle.putBundle(N, l67Var2.c(i));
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
        e20 e20Var = e20.i;
        e20 e20Var2 = this.q;
        if (!e20Var2.equals(e20Var)) {
            Bundle bundle14 = new Bundle();
            int i24 = e20Var2.a;
            if (i24 != 0) {
                bundle14.putInt(e20.j, i24);
            }
            int i25 = e20Var2.b;
            if (i25 != 0) {
                bundle14.putInt(e20.k, i25);
            }
            int i26 = e20Var2.c;
            if (i26 != 1) {
                bundle14.putInt(e20.l, i26);
            }
            int i27 = e20Var2.d;
            if (i27 != 1) {
                bundle14.putInt(e20.m, i27);
            }
            int i28 = e20Var2.e;
            if (i28 != 0) {
                bundle14.putInt(e20.n, i28);
            }
            boolean z9 = e20Var2.f;
            if (z9) {
                bundle14.putBoolean(e20.o, z9);
            }
            boolean z10 = e20Var2.g;
            if (!z10) {
                bundle14.putBoolean(e20.p, z10);
            }
            bundle.putBundle(Q, bundle14);
        }
        n93 n93Var = n93.d;
        n93 n93Var2 = this.r;
        if (!n93Var2.equals(n93Var)) {
            Bundle bundle15 = new Bundle();
            String str4 = n93.e;
            zp9 zp9Var = n93Var2.a;
            v06 p = x06.p();
            for (int i29 = 0; i29 < zp9Var.d; i29++) {
                if (((m93) zp9Var.get(i29)).d == null) {
                    p.c((m93) zp9Var.get(i29));
                }
            }
            zp9 g = p.g();
            ArrayList<? extends Parcelable> arrayList9 = new ArrayList<>(g.d);
            zv4 listIterator = g.listIterator(0);
            while (listIterator.hasNext()) {
                m93 m93Var = (m93) listIterator.next();
                Bundle a = m93Var.a();
                Bitmap bitmap = m93Var.d;
                if (bitmap != null) {
                    a.putParcelable(m93.w, bitmap);
                }
                arrayList9.add(a);
            }
            bundle15.putParcelableArrayList(str4, arrayList9);
            bundle15.putLong(n93.f, n93Var2.b);
            bundle.putBundle(g0, bundle15);
        }
        jl3 jl3Var = jl3.c;
        jl3 jl3Var2 = this.s;
        if (!jl3Var2.equals(jl3Var)) {
            Bundle bundle16 = new Bundle();
            int i30 = jl3Var2.a;
            if (i30 != 0) {
                bundle16.putInt(jl3.d, i30);
            }
            int i31 = jl3Var2.b;
            if (i31 != 0) {
                bundle16.putInt(jl3.e, i31);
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
        l67 l67Var3 = l67.M;
        l67 l67Var4 = this.B;
        if (!l67Var4.equals(l67Var3)) {
            bundle.putBundle(h0, l67Var4.c(i));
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
        tlc tlcVar = tlc.b;
        tlc tlcVar2 = this.F;
        if (!tlcVar2.equals(tlcVar)) {
            Bundle bundle17 = new Bundle();
            bundle17.putParcelableArrayList(tlc.c, c61.c(tlcVar2.a, new n61((byte) 20)));
            bundle.putBundle(m0, bundle17);
        }
        qlc qlcVar = qlc.J;
        qlc qlcVar2 = this.G;
        if (!qlcVar2.equals(qlcVar)) {
            bundle.putBundle(l0, qlcVar2.c());
        }
        return bundle;
    }
}
