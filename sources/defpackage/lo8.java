package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
public final class lo8 {
    public static final lo8 H;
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
    public final gz6 B;
    public final long C;
    public final long D;
    public final long E;
    public final rac F;
    public final oac G;
    public final n84 a;
    public final int b;
    public final dia c;
    public final do8 d;
    public final do8 e;
    public final int f;
    public final pn8 g;
    public final int h;
    public final boolean i;
    public final o0c j;
    public final int k;
    public final zoc l;
    public final gz6 m;
    public final float n;
    public final float o;
    public final int p;
    public final y00 q;
    public final w63 r;
    public final gh3 s;
    public final int t;
    public final boolean u;
    public final boolean v;
    public final int w;
    public final boolean x;
    public final boolean y;
    public final int z;

    static {
        dia diaVar = dia.l;
        do8 do8Var = dia.k;
        pn8 pn8Var = pn8.d;
        zoc zocVar = zoc.d;
        k0c k0cVar = o0c.a;
        gz6 gz6Var = gz6.M;
        H = new lo8(null, 0, diaVar, do8Var, do8Var, 0, pn8Var, 0, false, zocVar, k0cVar, 0, gz6Var, 1.0f, 1.0f, y00.i, 0, w63.d, gh3.c, 0, false, false, 1, 0, 1, false, false, gz6Var, 5000L, 15000L, 3000L, rac.b, oac.J);
        String str = wkc.a;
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

    public lo8(n84 n84Var, int i, dia diaVar, do8 do8Var, do8 do8Var2, int i2, pn8 pn8Var, int i3, boolean z, zoc zocVar, o0c o0cVar, int i4, gz6 gz6Var, float f, float f2, y00 y00Var, int i5, w63 w63Var, gh3 gh3Var, int i6, boolean z2, boolean z3, int i7, int i8, int i9, boolean z4, boolean z5, gz6 gz6Var2, long j, long j2, long j3, rac racVar, oac oacVar) {
        this.a = n84Var;
        this.b = i;
        this.c = diaVar;
        this.d = do8Var;
        this.e = do8Var2;
        this.f = i2;
        this.g = pn8Var;
        this.h = i3;
        this.i = z;
        this.l = zocVar;
        this.j = o0cVar;
        this.k = i4;
        this.m = gz6Var;
        this.n = f;
        this.o = f2;
        this.p = i5;
        this.q = y00Var;
        this.r = w63Var;
        this.s = gh3Var;
        this.t = i6;
        this.u = z2;
        this.v = z3;
        this.w = i7;
        this.z = i8;
        this.A = i9;
        this.x = z4;
        this.y = z5;
        this.B = gz6Var2;
        this.C = j;
        this.D = j2;
        this.E = j3;
        this.F = racVar;
        this.G = oacVar;
    }

    public final lo8 a(rac racVar) {
        boolean z;
        o0c o0cVar = this.j;
        boolean p = o0cVar.p();
        dia diaVar = this.c;
        if (!p && diaVar.a.b >= o0cVar.o()) {
            z = false;
        } else {
            z = true;
        }
        p5f.p(z);
        return new lo8(this.a, this.b, diaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, o0cVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, racVar, this.G);
    }

    public final lo8 b(int i, int i2, boolean z) {
        boolean z2;
        boolean z3 = false;
        int i3 = this.A;
        if (i3 == 3 && z && i2 == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        o0c o0cVar = this.j;
        boolean p = o0cVar.p();
        dia diaVar = this.c;
        if (p || diaVar.a.b < o0cVar.o()) {
            z3 = true;
        }
        p5f.p(z3);
        return new lo8(this.a, this.b, diaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, o0cVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, z, i, i2, i3, z2, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final lo8 c(o0c o0cVar, dia diaVar, int i) {
        boolean z;
        if (!o0cVar.p() && diaVar.a.b >= o0cVar.o()) {
            z = false;
        } else {
            z = true;
        }
        p5f.p(z);
        return new lo8(this.a, this.b, diaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, o0cVar, i, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final lo8 d(oac oacVar) {
        boolean z;
        o0c o0cVar = this.j;
        boolean p = o0cVar.p();
        dia diaVar = this.c;
        if (!p && diaVar.a.b >= o0cVar.o()) {
            z = false;
        } else {
            z = true;
        }
        p5f.p(z);
        return new lo8(this.a, this.b, diaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, o0cVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, oacVar);
    }

    public final lo8 e(ao8 ao8Var, boolean z, boolean z2) {
        gz6 gz6Var;
        float f;
        float f2;
        y00 y00Var;
        w63 w63Var;
        int i;
        boolean z3;
        gz6 gz6Var2;
        rac racVar;
        int i2;
        boolean a = ao8Var.a(16);
        boolean a2 = ao8Var.a(17);
        dia diaVar = this.c;
        dia a3 = diaVar.a(a, a2);
        do8 b = this.d.b(a, a2);
        do8 b2 = this.e.b(a, a2);
        boolean z4 = true;
        o0c o0cVar = this.j;
        if (!a2 && a && !o0cVar.p()) {
            int i3 = diaVar.a.b;
            if (o0cVar.o() != 1) {
                n0c m = o0cVar.m(i3, new n0c(), 0L);
                zt5 p = cu5.p();
                int i4 = m.m;
                while (true) {
                    i2 = m.n;
                    if (i4 > i2) {
                        break;
                    }
                    l0c f3 = o0cVar.f(i4, new l0c(), true);
                    f3.c = 0;
                    p.c(f3);
                    i4++;
                }
                m.n = i2 - m.m;
                m.m = 0;
                o0cVar = new m0c(cu5.u(m), p.f(), new int[]{0});
            }
        } else if (z || !a2) {
            o0cVar = o0c.a;
        }
        o0c o0cVar2 = o0cVar;
        if (!ao8Var.a(18)) {
            gz6Var = gz6.M;
        } else {
            gz6Var = this.m;
        }
        gz6 gz6Var3 = gz6Var;
        if (!ao8Var.a(22)) {
            f = 1.0f;
            f2 = 1.0f;
        } else {
            f = this.n;
            f2 = this.o;
        }
        if (!ao8Var.a(21)) {
            y00Var = y00.i;
        } else {
            y00Var = this.q;
        }
        y00 y00Var2 = y00Var;
        if (!ao8Var.a(28)) {
            w63Var = w63.d;
        } else {
            w63Var = this.r;
        }
        w63 w63Var2 = w63Var;
        if (!ao8Var.a(23)) {
            i = 0;
            z3 = false;
        } else {
            i = this.t;
            z3 = this.u;
        }
        if (!ao8Var.a(18)) {
            gz6Var2 = gz6.M;
        } else {
            gz6Var2 = this.B;
        }
        gz6 gz6Var4 = gz6Var2;
        if (!z2 && ao8Var.a(30)) {
            racVar = this.F;
        } else {
            racVar = rac.b;
        }
        rac racVar2 = racVar;
        if (!o0cVar2.p() && a3.a.b >= o0cVar2.o()) {
            z4 = false;
        }
        p5f.p(z4);
        return new lo8(this.a, this.b, a3, b, b2, this.f, this.g, this.h, this.i, this.l, o0cVar2, this.k, gz6Var3, f, f2, y00Var2, this.p, w63Var2, this.s, i, z3, this.v, this.w, this.z, this.A, this.x, this.y, gz6Var4, this.C, this.D, this.E, racVar2, this.G);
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
        l0c l0cVar;
        int i4;
        fa[] faVarArr;
        Bundle b;
        Bundle bundle3 = new Bundle();
        n84 n84Var = this.a;
        if (n84Var != null) {
            Bundle bundle4 = new Bundle();
            bundle4.putInt(n84.w, n84Var.a);
            bundle4.putLong(n84.x, n84Var.b);
            bundle4.putString(n84.y, n84Var.getMessage());
            bundle4.putBundle(n84.G, n84Var.c);
            Throwable cause = n84Var.getCause();
            if (cause != null) {
                bundle4.putString(n84.E, cause.getClass().getName());
                bundle4.putString(n84.F, cause.getMessage());
            }
            bundle3.putBundle(a0, bundle4);
        }
        int i5 = this.b;
        if (i5 != 0) {
            bundle3.putInt(c0, i5);
        }
        dia diaVar = this.c;
        if (i < 3 || !diaVar.equals(dia.l)) {
            bundle3.putBundle(b0, diaVar.b(i));
        }
        do8 do8Var = this.d;
        if (i < 3 || !dia.k.a(do8Var)) {
            bundle3.putBundle(d0, do8Var.c(i));
        }
        do8 do8Var2 = this.e;
        if (i < 3 || !dia.k.a(do8Var2)) {
            bundle3.putBundle(e0, do8Var2.c(i));
        }
        int i6 = this.f;
        if (i6 != 0) {
            bundle3.putInt(f0, i6);
        }
        pn8 pn8Var = pn8.d;
        pn8 pn8Var2 = this.g;
        if (!pn8Var2.equals(pn8Var)) {
            Bundle bundle5 = new Bundle();
            bundle5.putFloat(pn8.e, pn8Var2.a);
            bundle5.putFloat(pn8.f, pn8Var2.b);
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
        k0c k0cVar = o0c.a;
        o0c o0cVar = this.j;
        boolean z3 = false;
        long j4 = 0;
        boolean z4 = true;
        if (!o0cVar.equals(k0cVar)) {
            ArrayList arrayList2 = new ArrayList();
            int o = o0cVar.o();
            n0c n0cVar = new n0c();
            int i8 = 0;
            while (i8 < o) {
                n0c m = o0cVar.m(i8, n0cVar, 0L);
                m.getClass();
                Bundle bundle6 = new Bundle();
                if (!yy6.g.equals(m.b)) {
                    bundle6.putBundle(n0c.r, m.b.b(i, z3));
                }
                long j5 = m.d;
                if (j5 != -9223372036854775807L) {
                    bundle6.putLong(n0c.s, j5);
                }
                long j6 = m.e;
                if (j6 != -9223372036854775807L) {
                    bundle6.putLong(n0c.t, j6);
                }
                long j7 = m.f;
                if (j7 != -9223372036854775807L) {
                    bundle6.putLong(n0c.u, j7);
                }
                boolean z5 = m.g;
                if (z5) {
                    bundle6.putBoolean(n0c.v, z5);
                }
                boolean z6 = m.h;
                if (z6) {
                    bundle6.putBoolean(n0c.w, z6);
                }
                sy6 sy6Var = m.i;
                if (sy6Var != null) {
                    bundle6.putBundle(n0c.x, sy6Var.b());
                }
                boolean z7 = m.j;
                if (z7) {
                    bundle6.putBoolean(n0c.y, z7);
                }
                long j8 = m.k;
                if (j8 != 0) {
                    bundle6.putLong(n0c.z, j8);
                }
                long j9 = m.l;
                if (j9 != -9223372036854775807L) {
                    bundle6.putLong(n0c.A, j9);
                }
                int i9 = m.m;
                if (i9 != 0) {
                    bundle6.putInt(n0c.B, i9);
                }
                int i10 = m.n;
                if (i10 != 0) {
                    bundle6.putInt(n0c.C, i10);
                }
                long j10 = m.o;
                if (j10 != 0) {
                    bundle6.putLong(n0c.D, j10);
                }
                Object obj = m.a;
                if (obj instanceof String) {
                    bundle6.putString(n0c.E, (String) obj);
                }
                arrayList2.add(bundle6);
                i8++;
                z3 = false;
            }
            ArrayList arrayList3 = new ArrayList();
            int h = o0cVar.h();
            l0c l0cVar2 = new l0c();
            int i11 = 0;
            while (i11 < h) {
                l0c f = o0cVar.f(i11, l0cVar2, z4);
                f.getClass();
                Bundle bundle7 = new Bundle();
                int i12 = f.c;
                if (i12 != 0) {
                    bundle7.putInt(l0c.g, i12);
                }
                long j11 = j4;
                long j12 = f.d;
                if (j12 != -9223372036854775807L) {
                    bundle7.putLong(l0c.h, j12);
                }
                long j13 = f.e;
                if (j13 != j11) {
                    bundle7.putLong(l0c.i, j13);
                }
                boolean z8 = f.f;
                if (z8) {
                    bundle7.putBoolean(l0c.j, z8);
                }
                ga gaVar = ga.c;
                if (!gaVar.equals(gaVar)) {
                    String str = l0c.k;
                    Bundle bundle8 = new Bundle();
                    ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>();
                    ea[] eaVarArr = gaVar.b;
                    i3 = h;
                    int length = eaVarArr.length;
                    int i13 = 0;
                    while (i13 < length) {
                        int i14 = i13;
                        ea eaVar = eaVarArr[i14];
                        eaVar.getClass();
                        int i15 = length;
                        Bundle bundle9 = new Bundle();
                        l0c l0cVar3 = l0cVar2;
                        Bundle bundle10 = bundle3;
                        ArrayList arrayList5 = arrayList2;
                        bundle9.putLong(ea.h, j11);
                        bundle9.putInt(ea.i, eaVar.a);
                        bundle9.putInt(ea.o, -1);
                        bundle9.putParcelableArrayList(ea.j, new ArrayList<>(Arrays.asList(eaVar.b)));
                        String str2 = ea.p;
                        ArrayList<? extends Parcelable> arrayList6 = new ArrayList<>();
                        yy6[] yy6VarArr = eaVar.c;
                        int i16 = i11;
                        int length2 = yy6VarArr.length;
                        int i17 = 0;
                        while (i17 < length2) {
                            yy6 yy6Var = yy6VarArr[i17];
                            int i18 = i17;
                            if (yy6Var == null) {
                                b = null;
                            } else {
                                b = yy6Var.b(i, true);
                            }
                            arrayList6.add(b);
                            i17 = i18 + 1;
                        }
                        bundle9.putParcelableArrayList(str2, arrayList6);
                        bundle9.putIntArray(ea.k, eaVar.d);
                        bundle9.putLongArray(ea.l, eaVar.e);
                        bundle9.putLong(ea.m, 0L);
                        bundle9.putBoolean(ea.n, false);
                        bundle9.putStringArrayList(ea.q, new ArrayList<>(Arrays.asList(eaVar.f)));
                        String str3 = ea.s;
                        ArrayList<? extends Parcelable> arrayList7 = new ArrayList<>();
                        for (fa faVar : eaVar.g) {
                            arrayList7.add(null);
                        }
                        bundle9.putParcelableArrayList(str3, arrayList7);
                        bundle9.putBoolean(ea.r, false);
                        arrayList4.add(bundle9);
                        i13 = i14 + 1;
                        length = i15;
                        l0cVar2 = l0cVar3;
                        bundle3 = bundle10;
                        arrayList2 = arrayList5;
                        i11 = i16;
                        j11 = 0;
                    }
                    bundle2 = bundle3;
                    arrayList = arrayList2;
                    l0cVar = l0cVar2;
                    i4 = i11;
                    if (!arrayList4.isEmpty()) {
                        bundle8.putParcelableArrayList(ga.e, arrayList4);
                    }
                    bundle7.putBundle(str, bundle8);
                } else {
                    bundle2 = bundle3;
                    arrayList = arrayList2;
                    i3 = h;
                    l0cVar = l0cVar2;
                    i4 = i11;
                }
                Object obj2 = f.a;
                if (obj2 instanceof String) {
                    bundle7.putString(l0c.l, (String) obj2);
                }
                Object obj3 = f.b;
                if (obj3 instanceof String) {
                    bundle7.putString(l0c.m, (String) obj3);
                }
                arrayList3.add(bundle7);
                i11 = i4 + 1;
                h = i3;
                l0cVar2 = l0cVar;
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
                iArr[0] = o0cVar.a(true);
            } else {
                i2 = 0;
                z = true;
            }
            int i19 = z ? 1 : 0;
            while (i19 < o) {
                iArr[i19] = o0cVar.e(iArr[i19 - 1], i2, z);
                i19++;
                i2 = 0;
                z = true;
            }
            Bundle bundle12 = new Bundle();
            bundle12.putBinder(o0c.b, new o41(arrayList8));
            bundle12.putBinder(o0c.c, new o41(arrayList3));
            bundle12.putIntArray(o0c.d, iArr);
            bundle = bundle11;
            bundle.putBundle(L, bundle12);
        } else {
            bundle = bundle3;
        }
        int i20 = this.k;
        if (i20 != 0) {
            bundle.putInt(n0, i20);
        }
        zoc zocVar = zoc.d;
        zoc zocVar2 = this.l;
        if (!zocVar2.equals(zocVar)) {
            Bundle bundle13 = new Bundle();
            int i21 = zocVar2.a;
            if (i21 != 0) {
                bundle13.putInt(zoc.e, i21);
            }
            int i22 = zocVar2.b;
            if (i22 != 0) {
                bundle13.putInt(zoc.f, i22);
            }
            float f2 = zocVar2.c;
            if (f2 != 1.0f) {
                bundle13.putFloat(zoc.g, f2);
            }
            bundle.putBundle(M, bundle13);
        }
        gz6 gz6Var = gz6.M;
        gz6 gz6Var2 = this.m;
        if (!gz6Var2.equals(gz6Var)) {
            bundle.putBundle(N, gz6Var2.c(i));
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
        w63 w63Var = w63.d;
        w63 w63Var2 = this.r;
        if (!w63Var2.equals(w63Var)) {
            Bundle bundle15 = new Bundle();
            String str4 = w63.e;
            mh9 mh9Var = w63Var2.a;
            zt5 p = cu5.p();
            for (int i29 = 0; i29 < mh9Var.d; i29++) {
                if (((v63) mh9Var.get(i29)).d == null) {
                    p.c((v63) mh9Var.get(i29));
                }
            }
            mh9 f5 = p.f();
            ArrayList<? extends Parcelable> arrayList9 = new ArrayList<>(f5.d);
            au5 listIterator = f5.listIterator(0);
            while (listIterator.hasNext()) {
                v63 v63Var = (v63) listIterator.next();
                Bundle a = v63Var.a();
                Bitmap bitmap = v63Var.d;
                if (bitmap != null) {
                    a.putParcelable(v63.w, bitmap);
                }
                arrayList9.add(a);
            }
            bundle15.putParcelableArrayList(str4, arrayList9);
            bundle15.putLong(w63.f, w63Var2.b);
            bundle.putBundle(g0, bundle15);
        }
        gh3 gh3Var = gh3.c;
        gh3 gh3Var2 = this.s;
        if (!gh3Var2.equals(gh3Var)) {
            Bundle bundle16 = new Bundle();
            int i30 = gh3Var2.a;
            if (i30 != 0) {
                bundle16.putInt(gh3.d, i30);
            }
            int i31 = gh3Var2.b;
            if (i31 != 0) {
                bundle16.putInt(gh3.e, i31);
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
        gz6 gz6Var3 = gz6.M;
        gz6 gz6Var4 = this.B;
        if (!gz6Var4.equals(gz6Var3)) {
            bundle.putBundle(h0, gz6Var4.c(i));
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
        rac racVar = rac.b;
        rac racVar2 = this.F;
        if (!racVar2.equals(racVar)) {
            Bundle bundle17 = new Bundle();
            bundle17.putParcelableArrayList(rac.c, n41.c(racVar2.a, new y41((byte) 20)));
            bundle.putBundle(m0, bundle17);
        }
        oac oacVar = oac.J;
        oac oacVar2 = this.G;
        if (!oacVar2.equals(oacVar)) {
            bundle.putBundle(l0, oacVar2.c());
        }
        return bundle;
    }
}
