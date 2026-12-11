package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
public final class bo8 {
    public static final bo8 H;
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
    public final uy6 B;
    public final long C;
    public final long D;
    public final long E;
    public final lac F;
    public final iac G;
    public final m84 a;
    public final int b;
    public final vha c;
    public final tn8 d;
    public final tn8 e;
    public final int f;
    public final fn8 g;
    public final int h;
    public final boolean i;
    public final j0c j;
    public final int k;
    public final poc l;
    public final uy6 m;
    public final float n;
    public final float o;
    public final int p;
    public final x00 q;
    public final u63 r;
    public final fh3 s;
    public final int t;
    public final boolean u;
    public final boolean v;
    public final int w;
    public final boolean x;
    public final boolean y;
    public final int z;

    static {
        vha vhaVar = vha.l;
        tn8 tn8Var = vha.k;
        fn8 fn8Var = fn8.d;
        poc pocVar = poc.d;
        f0c f0cVar = j0c.a;
        uy6 uy6Var = uy6.M;
        H = new bo8(null, 0, vhaVar, tn8Var, tn8Var, 0, fn8Var, 0, false, pocVar, f0cVar, 0, uy6Var, 1.0f, 1.0f, x00.i, 0, u63.d, fh3.c, 0, false, false, 1, 0, 1, false, false, uy6Var, 5000L, 15000L, 3000L, lac.b, iac.J);
        String str = nkc.a;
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

    public bo8(m84 m84Var, int i, vha vhaVar, tn8 tn8Var, tn8 tn8Var2, int i2, fn8 fn8Var, int i3, boolean z, poc pocVar, j0c j0cVar, int i4, uy6 uy6Var, float f, float f2, x00 x00Var, int i5, u63 u63Var, fh3 fh3Var, int i6, boolean z2, boolean z3, int i7, int i8, int i9, boolean z4, boolean z5, uy6 uy6Var2, long j, long j2, long j3, lac lacVar, iac iacVar) {
        this.a = m84Var;
        this.b = i;
        this.c = vhaVar;
        this.d = tn8Var;
        this.e = tn8Var2;
        this.f = i2;
        this.g = fn8Var;
        this.h = i3;
        this.i = z;
        this.l = pocVar;
        this.j = j0cVar;
        this.k = i4;
        this.m = uy6Var;
        this.n = f;
        this.o = f2;
        this.p = i5;
        this.q = x00Var;
        this.r = u63Var;
        this.s = fh3Var;
        this.t = i6;
        this.u = z2;
        this.v = z3;
        this.w = i7;
        this.z = i8;
        this.A = i9;
        this.x = z4;
        this.y = z5;
        this.B = uy6Var2;
        this.C = j;
        this.D = j2;
        this.E = j3;
        this.F = lacVar;
        this.G = iacVar;
    }

    public final bo8 a(lac lacVar) {
        boolean z;
        j0c j0cVar = this.j;
        boolean p = j0cVar.p();
        vha vhaVar = this.c;
        if (!p && vhaVar.a.b >= j0cVar.o()) {
            z = false;
        } else {
            z = true;
        }
        g5f.p(z);
        return new bo8(this.a, this.b, vhaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, j0cVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, lacVar, this.G);
    }

    public final bo8 b(int i, int i2, boolean z) {
        boolean z2;
        boolean z3 = false;
        int i3 = this.A;
        if (i3 == 3 && z && i2 == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        j0c j0cVar = this.j;
        boolean p = j0cVar.p();
        vha vhaVar = this.c;
        if (p || vhaVar.a.b < j0cVar.o()) {
            z3 = true;
        }
        g5f.p(z3);
        return new bo8(this.a, this.b, vhaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, j0cVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, z, i, i2, i3, z2, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final bo8 c(j0c j0cVar, vha vhaVar, int i) {
        boolean z;
        if (!j0cVar.p() && vhaVar.a.b >= j0cVar.o()) {
            z = false;
        } else {
            z = true;
        }
        g5f.p(z);
        return new bo8(this.a, this.b, vhaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, j0cVar, i, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final bo8 d(iac iacVar) {
        boolean z;
        j0c j0cVar = this.j;
        boolean p = j0cVar.p();
        vha vhaVar = this.c;
        if (!p && vhaVar.a.b >= j0cVar.o()) {
            z = false;
        } else {
            z = true;
        }
        g5f.p(z);
        return new bo8(this.a, this.b, vhaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, j0cVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, iacVar);
    }

    public final bo8 e(qn8 qn8Var, boolean z, boolean z2) {
        uy6 uy6Var;
        float f;
        float f2;
        x00 x00Var;
        u63 u63Var;
        int i;
        boolean z3;
        uy6 uy6Var2;
        lac lacVar;
        int i2;
        boolean a = qn8Var.a(16);
        boolean a2 = qn8Var.a(17);
        vha vhaVar = this.c;
        vha a3 = vhaVar.a(a, a2);
        tn8 b = this.d.b(a, a2);
        tn8 b2 = this.e.b(a, a2);
        boolean z4 = true;
        j0c j0cVar = this.j;
        if (!a2 && a && !j0cVar.p()) {
            int i3 = vhaVar.a.b;
            if (j0cVar.o() != 1) {
                i0c m = j0cVar.m(i3, new i0c(), 0L);
                yt5 p = bu5.p();
                int i4 = m.m;
                while (true) {
                    i2 = m.n;
                    if (i4 > i2) {
                        break;
                    }
                    g0c f3 = j0cVar.f(i4, new g0c(), true);
                    f3.c = 0;
                    p.c(f3);
                    i4++;
                }
                m.n = i2 - m.m;
                m.m = 0;
                j0cVar = new h0c(bu5.u(m), p.f(), new int[]{0});
            }
        } else if (z || !a2) {
            j0cVar = j0c.a;
        }
        j0c j0cVar2 = j0cVar;
        if (!qn8Var.a(18)) {
            uy6Var = uy6.M;
        } else {
            uy6Var = this.m;
        }
        uy6 uy6Var3 = uy6Var;
        if (!qn8Var.a(22)) {
            f = 1.0f;
            f2 = 1.0f;
        } else {
            f = this.n;
            f2 = this.o;
        }
        if (!qn8Var.a(21)) {
            x00Var = x00.i;
        } else {
            x00Var = this.q;
        }
        x00 x00Var2 = x00Var;
        if (!qn8Var.a(28)) {
            u63Var = u63.d;
        } else {
            u63Var = this.r;
        }
        u63 u63Var2 = u63Var;
        if (!qn8Var.a(23)) {
            i = 0;
            z3 = false;
        } else {
            i = this.t;
            z3 = this.u;
        }
        if (!qn8Var.a(18)) {
            uy6Var2 = uy6.M;
        } else {
            uy6Var2 = this.B;
        }
        uy6 uy6Var4 = uy6Var2;
        if (!z2 && qn8Var.a(30)) {
            lacVar = this.F;
        } else {
            lacVar = lac.b;
        }
        lac lacVar2 = lacVar;
        if (!j0cVar2.p() && a3.a.b >= j0cVar2.o()) {
            z4 = false;
        }
        g5f.p(z4);
        return new bo8(this.a, this.b, a3, b, b2, this.f, this.g, this.h, this.i, this.l, j0cVar2, this.k, uy6Var3, f, f2, x00Var2, this.p, u63Var2, this.s, i, z3, this.v, this.w, this.z, this.A, this.x, this.y, uy6Var4, this.C, this.D, this.E, lacVar2, this.G);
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
        g0c g0cVar;
        int i4;
        fa[] faVarArr;
        Bundle b;
        Bundle bundle3 = new Bundle();
        m84 m84Var = this.a;
        if (m84Var != null) {
            Bundle bundle4 = new Bundle();
            bundle4.putInt(m84.w, m84Var.a);
            bundle4.putLong(m84.x, m84Var.b);
            bundle4.putString(m84.y, m84Var.getMessage());
            bundle4.putBundle(m84.G, m84Var.c);
            Throwable cause = m84Var.getCause();
            if (cause != null) {
                bundle4.putString(m84.E, cause.getClass().getName());
                bundle4.putString(m84.F, cause.getMessage());
            }
            bundle3.putBundle(a0, bundle4);
        }
        int i5 = this.b;
        if (i5 != 0) {
            bundle3.putInt(c0, i5);
        }
        vha vhaVar = this.c;
        if (i < 3 || !vhaVar.equals(vha.l)) {
            bundle3.putBundle(b0, vhaVar.b(i));
        }
        tn8 tn8Var = this.d;
        if (i < 3 || !vha.k.a(tn8Var)) {
            bundle3.putBundle(d0, tn8Var.c(i));
        }
        tn8 tn8Var2 = this.e;
        if (i < 3 || !vha.k.a(tn8Var2)) {
            bundle3.putBundle(e0, tn8Var2.c(i));
        }
        int i6 = this.f;
        if (i6 != 0) {
            bundle3.putInt(f0, i6);
        }
        fn8 fn8Var = fn8.d;
        fn8 fn8Var2 = this.g;
        if (!fn8Var2.equals(fn8Var)) {
            Bundle bundle5 = new Bundle();
            bundle5.putFloat(fn8.e, fn8Var2.a);
            bundle5.putFloat(fn8.f, fn8Var2.b);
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
        f0c f0cVar = j0c.a;
        j0c j0cVar = this.j;
        boolean z3 = false;
        long j4 = 0;
        boolean z4 = true;
        if (!j0cVar.equals(f0cVar)) {
            ArrayList arrayList2 = new ArrayList();
            int o = j0cVar.o();
            i0c i0cVar = new i0c();
            int i8 = 0;
            while (i8 < o) {
                i0c m = j0cVar.m(i8, i0cVar, 0L);
                m.getClass();
                Bundle bundle6 = new Bundle();
                if (!my6.g.equals(m.b)) {
                    bundle6.putBundle(i0c.r, m.b.b(i, z3));
                }
                long j5 = m.d;
                if (j5 != -9223372036854775807L) {
                    bundle6.putLong(i0c.s, j5);
                }
                long j6 = m.e;
                if (j6 != -9223372036854775807L) {
                    bundle6.putLong(i0c.t, j6);
                }
                long j7 = m.f;
                if (j7 != -9223372036854775807L) {
                    bundle6.putLong(i0c.u, j7);
                }
                boolean z5 = m.g;
                if (z5) {
                    bundle6.putBoolean(i0c.v, z5);
                }
                boolean z6 = m.h;
                if (z6) {
                    bundle6.putBoolean(i0c.w, z6);
                }
                gy6 gy6Var = m.i;
                if (gy6Var != null) {
                    bundle6.putBundle(i0c.x, gy6Var.b());
                }
                boolean z7 = m.j;
                if (z7) {
                    bundle6.putBoolean(i0c.y, z7);
                }
                long j8 = m.k;
                if (j8 != 0) {
                    bundle6.putLong(i0c.z, j8);
                }
                long j9 = m.l;
                if (j9 != -9223372036854775807L) {
                    bundle6.putLong(i0c.A, j9);
                }
                int i9 = m.m;
                if (i9 != 0) {
                    bundle6.putInt(i0c.B, i9);
                }
                int i10 = m.n;
                if (i10 != 0) {
                    bundle6.putInt(i0c.C, i10);
                }
                long j10 = m.o;
                if (j10 != 0) {
                    bundle6.putLong(i0c.D, j10);
                }
                Object obj = m.a;
                if (obj instanceof String) {
                    bundle6.putString(i0c.E, (String) obj);
                }
                arrayList2.add(bundle6);
                i8++;
                z3 = false;
            }
            ArrayList arrayList3 = new ArrayList();
            int h = j0cVar.h();
            g0c g0cVar2 = new g0c();
            int i11 = 0;
            while (i11 < h) {
                g0c f = j0cVar.f(i11, g0cVar2, z4);
                f.getClass();
                Bundle bundle7 = new Bundle();
                int i12 = f.c;
                if (i12 != 0) {
                    bundle7.putInt(g0c.g, i12);
                }
                long j11 = j4;
                long j12 = f.d;
                if (j12 != -9223372036854775807L) {
                    bundle7.putLong(g0c.h, j12);
                }
                long j13 = f.e;
                if (j13 != j11) {
                    bundle7.putLong(g0c.i, j13);
                }
                boolean z8 = f.f;
                if (z8) {
                    bundle7.putBoolean(g0c.j, z8);
                }
                ga gaVar = ga.c;
                if (!gaVar.equals(gaVar)) {
                    String str = g0c.k;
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
                        g0c g0cVar3 = g0cVar2;
                        Bundle bundle10 = bundle3;
                        ArrayList arrayList5 = arrayList2;
                        bundle9.putLong(ea.h, j11);
                        bundle9.putInt(ea.i, eaVar.a);
                        bundle9.putInt(ea.o, -1);
                        bundle9.putParcelableArrayList(ea.j, new ArrayList<>(Arrays.asList(eaVar.b)));
                        String str2 = ea.p;
                        ArrayList<? extends Parcelable> arrayList6 = new ArrayList<>();
                        my6[] my6VarArr = eaVar.c;
                        int i16 = i11;
                        int length2 = my6VarArr.length;
                        int i17 = 0;
                        while (i17 < length2) {
                            my6 my6Var = my6VarArr[i17];
                            int i18 = i17;
                            if (my6Var == null) {
                                b = null;
                            } else {
                                b = my6Var.b(i, true);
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
                        g0cVar2 = g0cVar3;
                        bundle3 = bundle10;
                        arrayList2 = arrayList5;
                        i11 = i16;
                        j11 = 0;
                    }
                    bundle2 = bundle3;
                    arrayList = arrayList2;
                    g0cVar = g0cVar2;
                    i4 = i11;
                    if (!arrayList4.isEmpty()) {
                        bundle8.putParcelableArrayList(ga.e, arrayList4);
                    }
                    bundle7.putBundle(str, bundle8);
                } else {
                    bundle2 = bundle3;
                    arrayList = arrayList2;
                    i3 = h;
                    g0cVar = g0cVar2;
                    i4 = i11;
                }
                Object obj2 = f.a;
                if (obj2 instanceof String) {
                    bundle7.putString(g0c.l, (String) obj2);
                }
                Object obj3 = f.b;
                if (obj3 instanceof String) {
                    bundle7.putString(g0c.m, (String) obj3);
                }
                arrayList3.add(bundle7);
                i11 = i4 + 1;
                h = i3;
                g0cVar2 = g0cVar;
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
                iArr[0] = j0cVar.a(true);
            } else {
                i2 = 0;
                z = true;
            }
            int i19 = z ? 1 : 0;
            while (i19 < o) {
                iArr[i19] = j0cVar.e(iArr[i19 - 1], i2, z);
                i19++;
                i2 = 0;
                z = true;
            }
            Bundle bundle12 = new Bundle();
            bundle12.putBinder(j0c.b, new o41(arrayList8));
            bundle12.putBinder(j0c.c, new o41(arrayList3));
            bundle12.putIntArray(j0c.d, iArr);
            bundle = bundle11;
            bundle.putBundle(L, bundle12);
        } else {
            bundle = bundle3;
        }
        int i20 = this.k;
        if (i20 != 0) {
            bundle.putInt(n0, i20);
        }
        poc pocVar = poc.d;
        poc pocVar2 = this.l;
        if (!pocVar2.equals(pocVar)) {
            Bundle bundle13 = new Bundle();
            int i21 = pocVar2.a;
            if (i21 != 0) {
                bundle13.putInt(poc.e, i21);
            }
            int i22 = pocVar2.b;
            if (i22 != 0) {
                bundle13.putInt(poc.f, i22);
            }
            float f2 = pocVar2.c;
            if (f2 != 1.0f) {
                bundle13.putFloat(poc.g, f2);
            }
            bundle.putBundle(M, bundle13);
        }
        uy6 uy6Var = uy6.M;
        uy6 uy6Var2 = this.m;
        if (!uy6Var2.equals(uy6Var)) {
            bundle.putBundle(N, uy6Var2.c(i));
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
        x00 x00Var = x00.i;
        x00 x00Var2 = this.q;
        if (!x00Var2.equals(x00Var)) {
            Bundle bundle14 = new Bundle();
            int i24 = x00Var2.a;
            if (i24 != 0) {
                bundle14.putInt(x00.j, i24);
            }
            int i25 = x00Var2.b;
            if (i25 != 0) {
                bundle14.putInt(x00.k, i25);
            }
            int i26 = x00Var2.c;
            if (i26 != 1) {
                bundle14.putInt(x00.l, i26);
            }
            int i27 = x00Var2.d;
            if (i27 != 1) {
                bundle14.putInt(x00.m, i27);
            }
            int i28 = x00Var2.e;
            if (i28 != 0) {
                bundle14.putInt(x00.n, i28);
            }
            boolean z9 = x00Var2.f;
            if (z9) {
                bundle14.putBoolean(x00.o, z9);
            }
            boolean z10 = x00Var2.g;
            if (!z10) {
                bundle14.putBoolean(x00.p, z10);
            }
            bundle.putBundle(Q, bundle14);
        }
        u63 u63Var = u63.d;
        u63 u63Var2 = this.r;
        if (!u63Var2.equals(u63Var)) {
            Bundle bundle15 = new Bundle();
            String str4 = u63.e;
            dh9 dh9Var = u63Var2.a;
            yt5 p = bu5.p();
            for (int i29 = 0; i29 < dh9Var.d; i29++) {
                if (((t63) dh9Var.get(i29)).d == null) {
                    p.c((t63) dh9Var.get(i29));
                }
            }
            dh9 f5 = p.f();
            ArrayList<? extends Parcelable> arrayList9 = new ArrayList<>(f5.d);
            zt5 listIterator = f5.listIterator(0);
            while (listIterator.hasNext()) {
                t63 t63Var = (t63) listIterator.next();
                Bundle a = t63Var.a();
                Bitmap bitmap = t63Var.d;
                if (bitmap != null) {
                    a.putParcelable(t63.w, bitmap);
                }
                arrayList9.add(a);
            }
            bundle15.putParcelableArrayList(str4, arrayList9);
            bundle15.putLong(u63.f, u63Var2.b);
            bundle.putBundle(g0, bundle15);
        }
        fh3 fh3Var = fh3.c;
        fh3 fh3Var2 = this.s;
        if (!fh3Var2.equals(fh3Var)) {
            Bundle bundle16 = new Bundle();
            int i30 = fh3Var2.a;
            if (i30 != 0) {
                bundle16.putInt(fh3.d, i30);
            }
            int i31 = fh3Var2.b;
            if (i31 != 0) {
                bundle16.putInt(fh3.e, i31);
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
        uy6 uy6Var3 = uy6.M;
        uy6 uy6Var4 = this.B;
        if (!uy6Var4.equals(uy6Var3)) {
            bundle.putBundle(h0, uy6Var4.c(i));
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
        lac lacVar = lac.b;
        lac lacVar2 = this.F;
        if (!lacVar2.equals(lacVar)) {
            Bundle bundle17 = new Bundle();
            bundle17.putParcelableArrayList(lac.c, n41.c(lacVar2.a, new y41((byte) 20)));
            bundle.putBundle(m0, bundle17);
        }
        iac iacVar = iac.J;
        iac iacVar2 = this.G;
        if (!iacVar2.equals(iacVar)) {
            bundle.putBundle(l0, iacVar2.c());
        }
        return bundle;
    }
}
