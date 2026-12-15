package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
public final class hp8 {
    public static final hp8 H;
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
    public final vz6 B;
    public final long C;
    public final long D;
    public final long E;
    public final pcc F;
    public final mcc G;
    public final d94 a;
    public final int b;
    public final lja c;
    public final zo8 d;
    public final zo8 e;
    public final int f;
    public final lo8 g;
    public final int h;
    public final boolean i;
    public final l2c j;
    public final int k;
    public final uqc l;
    public final vz6 m;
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
        lja ljaVar = lja.l;
        zo8 zo8Var = lja.k;
        lo8 lo8Var = lo8.d;
        uqc uqcVar = uqc.d;
        h2c h2cVar = l2c.a;
        vz6 vz6Var = vz6.M;
        H = new hp8(null, 0, ljaVar, zo8Var, zo8Var, 0, lo8Var, 0, false, uqcVar, h2cVar, 0, vz6Var, 1.0f, 1.0f, y00.i, 0, i73.d, rh3.c, 0, false, false, 1, 0, 1, false, false, vz6Var, 5000L, 15000L, 3000L, pcc.b, mcc.J);
        String str = smc.a;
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

    public hp8(d94 d94Var, int i, lja ljaVar, zo8 zo8Var, zo8 zo8Var2, int i2, lo8 lo8Var, int i3, boolean z, uqc uqcVar, l2c l2cVar, int i4, vz6 vz6Var, float f, float f2, y00 y00Var, int i5, i73 i73Var, rh3 rh3Var, int i6, boolean z2, boolean z3, int i7, int i8, int i9, boolean z4, boolean z5, vz6 vz6Var2, long j, long j2, long j3, pcc pccVar, mcc mccVar) {
        this.a = d94Var;
        this.b = i;
        this.c = ljaVar;
        this.d = zo8Var;
        this.e = zo8Var2;
        this.f = i2;
        this.g = lo8Var;
        this.h = i3;
        this.i = z;
        this.l = uqcVar;
        this.j = l2cVar;
        this.k = i4;
        this.m = vz6Var;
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
        this.B = vz6Var2;
        this.C = j;
        this.D = j2;
        this.E = j3;
        this.F = pccVar;
        this.G = mccVar;
    }

    public final hp8 a(pcc pccVar) {
        boolean z;
        l2c l2cVar = this.j;
        boolean p = l2cVar.p();
        lja ljaVar = this.c;
        if (!p && ljaVar.a.b >= l2cVar.o()) {
            z = false;
        } else {
            z = true;
        }
        o7f.p(z);
        return new hp8(this.a, this.b, ljaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, l2cVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, pccVar, this.G);
    }

    public final hp8 b(int i, int i2, boolean z) {
        boolean z2;
        boolean z3 = false;
        int i3 = this.A;
        if (i3 == 3 && z && i2 == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        l2c l2cVar = this.j;
        boolean p = l2cVar.p();
        lja ljaVar = this.c;
        if (p || ljaVar.a.b < l2cVar.o()) {
            z3 = true;
        }
        o7f.p(z3);
        return new hp8(this.a, this.b, ljaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, l2cVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, z, i, i2, i3, z2, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final hp8 c(l2c l2cVar, lja ljaVar, int i) {
        boolean z;
        if (!l2cVar.p() && ljaVar.a.b >= l2cVar.o()) {
            z = false;
        } else {
            z = true;
        }
        o7f.p(z);
        return new hp8(this.a, this.b, ljaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, l2cVar, i, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final hp8 d(mcc mccVar) {
        boolean z;
        l2c l2cVar = this.j;
        boolean p = l2cVar.p();
        lja ljaVar = this.c;
        if (!p && ljaVar.a.b >= l2cVar.o()) {
            z = false;
        } else {
            z = true;
        }
        o7f.p(z);
        return new hp8(this.a, this.b, ljaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, l2cVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, mccVar);
    }

    public final hp8 e(wo8 wo8Var, boolean z, boolean z2) {
        vz6 vz6Var;
        float f;
        float f2;
        y00 y00Var;
        i73 i73Var;
        int i;
        boolean z3;
        vz6 vz6Var2;
        pcc pccVar;
        int i2;
        boolean a = wo8Var.a(16);
        boolean a2 = wo8Var.a(17);
        lja ljaVar = this.c;
        lja a3 = ljaVar.a(a, a2);
        zo8 b = this.d.b(a, a2);
        zo8 b2 = this.e.b(a, a2);
        boolean z4 = true;
        l2c l2cVar = this.j;
        if (!a2 && a && !l2cVar.p()) {
            int i3 = ljaVar.a.b;
            if (l2cVar.o() != 1) {
                k2c m = l2cVar.m(i3, new k2c(), 0L);
                yu5 p = bv5.p();
                int i4 = m.m;
                while (true) {
                    i2 = m.n;
                    if (i4 > i2) {
                        break;
                    }
                    i2c f3 = l2cVar.f(i4, new i2c(), true);
                    f3.c = 0;
                    p.c(f3);
                    i4++;
                }
                m.n = i2 - m.m;
                m.m = 0;
                l2cVar = new j2c(bv5.u(m), p.f(), new int[]{0});
            }
        } else if (z || !a2) {
            l2cVar = l2c.a;
        }
        l2c l2cVar2 = l2cVar;
        if (!wo8Var.a(18)) {
            vz6Var = vz6.M;
        } else {
            vz6Var = this.m;
        }
        vz6 vz6Var3 = vz6Var;
        if (!wo8Var.a(22)) {
            f = 1.0f;
            f2 = 1.0f;
        } else {
            f = this.n;
            f2 = this.o;
        }
        if (!wo8Var.a(21)) {
            y00Var = y00.i;
        } else {
            y00Var = this.q;
        }
        y00 y00Var2 = y00Var;
        if (!wo8Var.a(28)) {
            i73Var = i73.d;
        } else {
            i73Var = this.r;
        }
        i73 i73Var2 = i73Var;
        if (!wo8Var.a(23)) {
            i = 0;
            z3 = false;
        } else {
            i = this.t;
            z3 = this.u;
        }
        if (!wo8Var.a(18)) {
            vz6Var2 = vz6.M;
        } else {
            vz6Var2 = this.B;
        }
        vz6 vz6Var4 = vz6Var2;
        if (!z2 && wo8Var.a(30)) {
            pccVar = this.F;
        } else {
            pccVar = pcc.b;
        }
        pcc pccVar2 = pccVar;
        if (!l2cVar2.p() && a3.a.b >= l2cVar2.o()) {
            z4 = false;
        }
        o7f.p(z4);
        return new hp8(this.a, this.b, a3, b, b2, this.f, this.g, this.h, this.i, this.l, l2cVar2, this.k, vz6Var3, f, f2, y00Var2, this.p, i73Var2, this.s, i, z3, this.v, this.w, this.z, this.A, this.x, this.y, vz6Var4, this.C, this.D, this.E, pccVar2, this.G);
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
        i2c i2cVar;
        int i4;
        ga[] gaVarArr;
        Bundle b;
        Bundle bundle3 = new Bundle();
        d94 d94Var = this.a;
        if (d94Var != null) {
            Bundle bundle4 = new Bundle();
            bundle4.putInt(d94.w, d94Var.a);
            bundle4.putLong(d94.x, d94Var.b);
            bundle4.putString(d94.y, d94Var.getMessage());
            bundle4.putBundle(d94.G, d94Var.c);
            Throwable cause = d94Var.getCause();
            if (cause != null) {
                bundle4.putString(d94.E, cause.getClass().getName());
                bundle4.putString(d94.F, cause.getMessage());
            }
            bundle3.putBundle(a0, bundle4);
        }
        int i5 = this.b;
        if (i5 != 0) {
            bundle3.putInt(c0, i5);
        }
        lja ljaVar = this.c;
        if (i < 3 || !ljaVar.equals(lja.l)) {
            bundle3.putBundle(b0, ljaVar.b(i));
        }
        zo8 zo8Var = this.d;
        if (i < 3 || !lja.k.a(zo8Var)) {
            bundle3.putBundle(d0, zo8Var.c(i));
        }
        zo8 zo8Var2 = this.e;
        if (i < 3 || !lja.k.a(zo8Var2)) {
            bundle3.putBundle(e0, zo8Var2.c(i));
        }
        int i6 = this.f;
        if (i6 != 0) {
            bundle3.putInt(f0, i6);
        }
        lo8 lo8Var = lo8.d;
        lo8 lo8Var2 = this.g;
        if (!lo8Var2.equals(lo8Var)) {
            Bundle bundle5 = new Bundle();
            bundle5.putFloat(lo8.e, lo8Var2.a);
            bundle5.putFloat(lo8.f, lo8Var2.b);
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
        h2c h2cVar = l2c.a;
        l2c l2cVar = this.j;
        boolean z3 = false;
        long j4 = 0;
        boolean z4 = true;
        if (!l2cVar.equals(h2cVar)) {
            ArrayList arrayList2 = new ArrayList();
            int o = l2cVar.o();
            k2c k2cVar = new k2c();
            int i8 = 0;
            while (i8 < o) {
                k2c m = l2cVar.m(i8, k2cVar, 0L);
                m.getClass();
                Bundle bundle6 = new Bundle();
                if (!nz6.g.equals(m.b)) {
                    bundle6.putBundle(k2c.r, m.b.b(i, z3));
                }
                long j5 = m.d;
                if (j5 != -9223372036854775807L) {
                    bundle6.putLong(k2c.s, j5);
                }
                long j6 = m.e;
                if (j6 != -9223372036854775807L) {
                    bundle6.putLong(k2c.t, j6);
                }
                long j7 = m.f;
                if (j7 != -9223372036854775807L) {
                    bundle6.putLong(k2c.u, j7);
                }
                boolean z5 = m.g;
                if (z5) {
                    bundle6.putBoolean(k2c.v, z5);
                }
                boolean z6 = m.h;
                if (z6) {
                    bundle6.putBoolean(k2c.w, z6);
                }
                hz6 hz6Var = m.i;
                if (hz6Var != null) {
                    bundle6.putBundle(k2c.x, hz6Var.b());
                }
                boolean z7 = m.j;
                if (z7) {
                    bundle6.putBoolean(k2c.y, z7);
                }
                long j8 = m.k;
                if (j8 != 0) {
                    bundle6.putLong(k2c.z, j8);
                }
                long j9 = m.l;
                if (j9 != -9223372036854775807L) {
                    bundle6.putLong(k2c.A, j9);
                }
                int i9 = m.m;
                if (i9 != 0) {
                    bundle6.putInt(k2c.B, i9);
                }
                int i10 = m.n;
                if (i10 != 0) {
                    bundle6.putInt(k2c.C, i10);
                }
                long j10 = m.o;
                if (j10 != 0) {
                    bundle6.putLong(k2c.D, j10);
                }
                Object obj = m.a;
                if (obj instanceof String) {
                    bundle6.putString(k2c.E, (String) obj);
                }
                arrayList2.add(bundle6);
                i8++;
                z3 = false;
            }
            ArrayList arrayList3 = new ArrayList();
            int h = l2cVar.h();
            i2c i2cVar2 = new i2c();
            int i11 = 0;
            while (i11 < h) {
                i2c f = l2cVar.f(i11, i2cVar2, z4);
                f.getClass();
                Bundle bundle7 = new Bundle();
                int i12 = f.c;
                if (i12 != 0) {
                    bundle7.putInt(i2c.g, i12);
                }
                long j11 = j4;
                long j12 = f.d;
                if (j12 != -9223372036854775807L) {
                    bundle7.putLong(i2c.h, j12);
                }
                long j13 = f.e;
                if (j13 != j11) {
                    bundle7.putLong(i2c.i, j13);
                }
                boolean z8 = f.f;
                if (z8) {
                    bundle7.putBoolean(i2c.j, z8);
                }
                ha haVar = ha.c;
                if (!haVar.equals(haVar)) {
                    String str = i2c.k;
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
                        i2c i2cVar3 = i2cVar2;
                        Bundle bundle10 = bundle3;
                        ArrayList arrayList5 = arrayList2;
                        bundle9.putLong(fa.h, j11);
                        bundle9.putInt(fa.i, faVar.a);
                        bundle9.putInt(fa.o, -1);
                        bundle9.putParcelableArrayList(fa.j, new ArrayList<>(Arrays.asList(faVar.b)));
                        String str2 = fa.p;
                        ArrayList<? extends Parcelable> arrayList6 = new ArrayList<>();
                        nz6[] nz6VarArr = faVar.c;
                        int i16 = i11;
                        int length2 = nz6VarArr.length;
                        int i17 = 0;
                        while (i17 < length2) {
                            nz6 nz6Var = nz6VarArr[i17];
                            int i18 = i17;
                            if (nz6Var == null) {
                                b = null;
                            } else {
                                b = nz6Var.b(i, true);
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
                        i2cVar2 = i2cVar3;
                        bundle3 = bundle10;
                        arrayList2 = arrayList5;
                        i11 = i16;
                        j11 = 0;
                    }
                    bundle2 = bundle3;
                    arrayList = arrayList2;
                    i2cVar = i2cVar2;
                    i4 = i11;
                    if (!arrayList4.isEmpty()) {
                        bundle8.putParcelableArrayList(ha.e, arrayList4);
                    }
                    bundle7.putBundle(str, bundle8);
                } else {
                    bundle2 = bundle3;
                    arrayList = arrayList2;
                    i3 = h;
                    i2cVar = i2cVar2;
                    i4 = i11;
                }
                Object obj2 = f.a;
                if (obj2 instanceof String) {
                    bundle7.putString(i2c.l, (String) obj2);
                }
                Object obj3 = f.b;
                if (obj3 instanceof String) {
                    bundle7.putString(i2c.m, (String) obj3);
                }
                arrayList3.add(bundle7);
                i11 = i4 + 1;
                h = i3;
                i2cVar2 = i2cVar;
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
                iArr[0] = l2cVar.a(true);
            } else {
                i2 = 0;
                z = true;
            }
            int i19 = z ? 1 : 0;
            while (i19 < o) {
                iArr[i19] = l2cVar.e(iArr[i19 - 1], i2, z);
                i19++;
                i2 = 0;
                z = true;
            }
            Bundle bundle12 = new Bundle();
            bundle12.putBinder(l2c.b, new o41(arrayList8));
            bundle12.putBinder(l2c.c, new o41(arrayList3));
            bundle12.putIntArray(l2c.d, iArr);
            bundle = bundle11;
            bundle.putBundle(L, bundle12);
        } else {
            bundle = bundle3;
        }
        int i20 = this.k;
        if (i20 != 0) {
            bundle.putInt(n0, i20);
        }
        uqc uqcVar = uqc.d;
        uqc uqcVar2 = this.l;
        if (!uqcVar2.equals(uqcVar)) {
            Bundle bundle13 = new Bundle();
            int i21 = uqcVar2.a;
            if (i21 != 0) {
                bundle13.putInt(uqc.e, i21);
            }
            int i22 = uqcVar2.b;
            if (i22 != 0) {
                bundle13.putInt(uqc.f, i22);
            }
            float f2 = uqcVar2.c;
            if (f2 != 1.0f) {
                bundle13.putFloat(uqc.g, f2);
            }
            bundle.putBundle(M, bundle13);
        }
        vz6 vz6Var = vz6.M;
        vz6 vz6Var2 = this.m;
        if (!vz6Var2.equals(vz6Var)) {
            bundle.putBundle(N, vz6Var2.c(i));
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
            li9 li9Var = i73Var2.a;
            yu5 p = bv5.p();
            for (int i29 = 0; i29 < li9Var.d; i29++) {
                if (((h73) li9Var.get(i29)).d == null) {
                    p.c((h73) li9Var.get(i29));
                }
            }
            li9 f5 = p.f();
            ArrayList<? extends Parcelable> arrayList9 = new ArrayList<>(f5.d);
            zu5 listIterator = f5.listIterator(0);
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
        vz6 vz6Var3 = vz6.M;
        vz6 vz6Var4 = this.B;
        if (!vz6Var4.equals(vz6Var3)) {
            bundle.putBundle(h0, vz6Var4.c(i));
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
        pcc pccVar = pcc.b;
        pcc pccVar2 = this.F;
        if (!pccVar2.equals(pccVar)) {
            Bundle bundle17 = new Bundle();
            bundle17.putParcelableArrayList(pcc.c, n41.c(pccVar2.a, new y41((byte) 20)));
            bundle.putBundle(m0, bundle17);
        }
        mcc mccVar = mcc.J;
        mcc mccVar2 = this.G;
        if (!mccVar2.equals(mccVar)) {
            bundle.putBundle(l0, mccVar2.c());
        }
        return bundle;
    }
}
