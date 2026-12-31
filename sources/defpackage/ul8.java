package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
public final class ul8 {
    public static final ul8 H;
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
    public final ex6 B;
    public final long C;
    public final long D;
    public final long E;
    public final t8f F;
    public final r8f G;
    public final n74 a;
    public final int b;
    public final vda c;
    public final ml8 d;
    public final ml8 e;
    public final int f;
    public final xk8 g;
    public final int h;
    public final boolean i;
    public final zye j;
    public final int k;
    public final dpf l;
    public final ex6 m;
    public final float n;
    public final float o;
    public final int p;
    public final i10 q;
    public final w43 r;
    public final qg3 s;
    public final int t;
    public final boolean u;
    public final boolean v;
    public final int w;
    public final boolean x;
    public final boolean y;
    public final int z;

    static {
        vda vdaVar = vda.l;
        ml8 ml8Var = vda.k;
        xk8 xk8Var = xk8.d;
        dpf dpfVar = dpf.d;
        vye vyeVar = zye.a;
        ex6 ex6Var = ex6.M;
        H = new ul8(null, 0, vdaVar, ml8Var, ml8Var, 0, xk8Var, 0, false, dpfVar, vyeVar, 0, ex6Var, 1.0f, 1.0f, i10.i, 0, w43.d, qg3.c, 0, false, false, 1, 0, 1, false, false, ex6Var, 5000L, 15000L, 3000L, t8f.b, r8f.J);
        String str = pjf.a;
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

    public ul8(n74 n74Var, int i, vda vdaVar, ml8 ml8Var, ml8 ml8Var2, int i2, xk8 xk8Var, int i3, boolean z, dpf dpfVar, zye zyeVar, int i4, ex6 ex6Var, float f, float f2, i10 i10Var, int i5, w43 w43Var, qg3 qg3Var, int i6, boolean z2, boolean z3, int i7, int i8, int i9, boolean z4, boolean z5, ex6 ex6Var2, long j, long j2, long j3, t8f t8fVar, r8f r8fVar) {
        this.a = n74Var;
        this.b = i;
        this.c = vdaVar;
        this.d = ml8Var;
        this.e = ml8Var2;
        this.f = i2;
        this.g = xk8Var;
        this.h = i3;
        this.i = z;
        this.l = dpfVar;
        this.j = zyeVar;
        this.k = i4;
        this.m = ex6Var;
        this.n = f;
        this.o = f2;
        this.p = i5;
        this.q = i10Var;
        this.r = w43Var;
        this.s = qg3Var;
        this.t = i6;
        this.u = z2;
        this.v = z3;
        this.w = i7;
        this.z = i8;
        this.A = i9;
        this.x = z4;
        this.y = z5;
        this.B = ex6Var2;
        this.C = j;
        this.D = j2;
        this.E = j3;
        this.F = t8fVar;
        this.G = r8fVar;
    }

    public final ul8 a(t8f t8fVar) {
        boolean z;
        zye zyeVar = this.j;
        boolean p = zyeVar.p();
        vda vdaVar = this.c;
        if (!p && vdaVar.a.b >= zyeVar.o()) {
            z = false;
        } else {
            z = true;
        }
        a7i.q(z);
        return new ul8(this.a, this.b, vdaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, zyeVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, t8fVar, this.G);
    }

    public final ul8 b(int i, int i2, boolean z) {
        boolean z2;
        boolean z3 = false;
        int i3 = this.A;
        if (i3 == 3 && z && i2 == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        zye zyeVar = this.j;
        boolean p = zyeVar.p();
        vda vdaVar = this.c;
        if (p || vdaVar.a.b < zyeVar.o()) {
            z3 = true;
        }
        a7i.q(z3);
        return new ul8(this.a, this.b, vdaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, zyeVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, z, i, i2, i3, z2, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final ul8 c(zye zyeVar, vda vdaVar, int i) {
        boolean z;
        if (!zyeVar.p() && vdaVar.a.b >= zyeVar.o()) {
            z = false;
        } else {
            z = true;
        }
        a7i.q(z);
        return new ul8(this.a, this.b, vdaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, zyeVar, i, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final ul8 d(r8f r8fVar) {
        boolean z;
        zye zyeVar = this.j;
        boolean p = zyeVar.p();
        vda vdaVar = this.c;
        if (!p && vdaVar.a.b >= zyeVar.o()) {
            z = false;
        } else {
            z = true;
        }
        a7i.q(z);
        return new ul8(this.a, this.b, vdaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, zyeVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, r8fVar);
    }

    public final ul8 e(jl8 jl8Var, boolean z, boolean z2) {
        ex6 ex6Var;
        float f;
        float f2;
        i10 i10Var;
        w43 w43Var;
        int i;
        boolean z3;
        ex6 ex6Var2;
        t8f t8fVar;
        int i2;
        boolean a = jl8Var.a(16);
        boolean a2 = jl8Var.a(17);
        vda vdaVar = this.c;
        vda a3 = vdaVar.a(a, a2);
        ml8 b = this.d.b(a, a2);
        ml8 b2 = this.e.b(a, a2);
        boolean z4 = true;
        zye zyeVar = this.j;
        if (!a2 && a && !zyeVar.p()) {
            int i3 = vdaVar.a.b;
            if (zyeVar.o() != 1) {
                yye m = zyeVar.m(i3, new yye(), 0L);
                tr5 p = vr5.p();
                int i4 = m.m;
                while (true) {
                    i2 = m.n;
                    if (i4 > i2) {
                        break;
                    }
                    wye f3 = zyeVar.f(i4, new wye(), true);
                    f3.c = 0;
                    p.c(f3);
                    i4++;
                }
                m.n = i2 - m.m;
                m.m = 0;
                zyeVar = new xye(vr5.u(m), p.g(), new int[]{0});
            }
        } else if (z || !a2) {
            zyeVar = zye.a;
        }
        zye zyeVar2 = zyeVar;
        if (!jl8Var.a(18)) {
            ex6Var = ex6.M;
        } else {
            ex6Var = this.m;
        }
        ex6 ex6Var3 = ex6Var;
        if (!jl8Var.a(22)) {
            f = 1.0f;
            f2 = 1.0f;
        } else {
            f = this.n;
            f2 = this.o;
        }
        if (!jl8Var.a(21)) {
            i10Var = i10.i;
        } else {
            i10Var = this.q;
        }
        i10 i10Var2 = i10Var;
        if (!jl8Var.a(28)) {
            w43Var = w43.d;
        } else {
            w43Var = this.r;
        }
        w43 w43Var2 = w43Var;
        if (!jl8Var.a(23)) {
            i = 0;
            z3 = false;
        } else {
            i = this.t;
            z3 = this.u;
        }
        if (!jl8Var.a(18)) {
            ex6Var2 = ex6.M;
        } else {
            ex6Var2 = this.B;
        }
        ex6 ex6Var4 = ex6Var2;
        if (!z2 && jl8Var.a(30)) {
            t8fVar = this.F;
        } else {
            t8fVar = t8f.b;
        }
        t8f t8fVar2 = t8fVar;
        if (!zyeVar2.p() && a3.a.b >= zyeVar2.o()) {
            z4 = false;
        }
        a7i.q(z4);
        return new ul8(this.a, this.b, a3, b, b2, this.f, this.g, this.h, this.i, this.l, zyeVar2, this.k, ex6Var3, f, f2, i10Var2, this.p, w43Var2, this.s, i, z3, this.v, this.w, this.z, this.A, this.x, this.y, ex6Var4, this.C, this.D, this.E, t8fVar2, this.G);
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
        wye wyeVar;
        int i4;
        ga[] gaVarArr;
        Bundle b;
        Bundle bundle3 = new Bundle();
        n74 n74Var = this.a;
        if (n74Var != null) {
            Bundle bundle4 = new Bundle();
            bundle4.putInt(n74.w, n74Var.a);
            bundle4.putLong(n74.x, n74Var.b);
            bundle4.putString(n74.y, n74Var.getMessage());
            bundle4.putBundle(n74.J, n74Var.c);
            Throwable cause = n74Var.getCause();
            if (cause != null) {
                bundle4.putString(n74.H, cause.getClass().getName());
                bundle4.putString(n74.I, cause.getMessage());
            }
            bundle3.putBundle(a0, bundle4);
        }
        int i5 = this.b;
        if (i5 != 0) {
            bundle3.putInt(c0, i5);
        }
        vda vdaVar = this.c;
        if (i < 3 || !vdaVar.equals(vda.l)) {
            bundle3.putBundle(b0, vdaVar.b(i));
        }
        ml8 ml8Var = this.d;
        if (i < 3 || !vda.k.a(ml8Var)) {
            bundle3.putBundle(d0, ml8Var.c(i));
        }
        ml8 ml8Var2 = this.e;
        if (i < 3 || !vda.k.a(ml8Var2)) {
            bundle3.putBundle(e0, ml8Var2.c(i));
        }
        int i6 = this.f;
        if (i6 != 0) {
            bundle3.putInt(f0, i6);
        }
        xk8 xk8Var = xk8.d;
        xk8 xk8Var2 = this.g;
        if (!xk8Var2.equals(xk8Var)) {
            Bundle bundle5 = new Bundle();
            bundle5.putFloat(xk8.e, xk8Var2.a);
            bundle5.putFloat(xk8.f, xk8Var2.b);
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
        vye vyeVar = zye.a;
        zye zyeVar = this.j;
        boolean z3 = false;
        long j4 = 0;
        boolean z4 = true;
        if (!zyeVar.equals(vyeVar)) {
            ArrayList arrayList2 = new ArrayList();
            int o = zyeVar.o();
            yye yyeVar = new yye();
            int i8 = 0;
            while (i8 < o) {
                yye m = zyeVar.m(i8, yyeVar, 0L);
                m.getClass();
                Bundle bundle6 = new Bundle();
                if (!ww6.g.equals(m.b)) {
                    bundle6.putBundle(yye.r, m.b.b(i, z3));
                }
                long j5 = m.d;
                if (j5 != -9223372036854775807L) {
                    bundle6.putLong(yye.s, j5);
                }
                long j6 = m.e;
                if (j6 != -9223372036854775807L) {
                    bundle6.putLong(yye.t, j6);
                }
                long j7 = m.f;
                if (j7 != -9223372036854775807L) {
                    bundle6.putLong(yye.u, j7);
                }
                boolean z5 = m.g;
                if (z5) {
                    bundle6.putBoolean(yye.v, z5);
                }
                boolean z6 = m.h;
                if (z6) {
                    bundle6.putBoolean(yye.w, z6);
                }
                rw6 rw6Var = m.i;
                if (rw6Var != null) {
                    bundle6.putBundle(yye.x, rw6Var.b());
                }
                boolean z7 = m.j;
                if (z7) {
                    bundle6.putBoolean(yye.y, z7);
                }
                long j8 = m.k;
                if (j8 != 0) {
                    bundle6.putLong(yye.z, j8);
                }
                long j9 = m.l;
                if (j9 != -9223372036854775807L) {
                    bundle6.putLong(yye.A, j9);
                }
                int i9 = m.m;
                if (i9 != 0) {
                    bundle6.putInt(yye.B, i9);
                }
                int i10 = m.n;
                if (i10 != 0) {
                    bundle6.putInt(yye.C, i10);
                }
                long j10 = m.o;
                if (j10 != 0) {
                    bundle6.putLong(yye.D, j10);
                }
                Object obj = m.a;
                if (obj instanceof String) {
                    bundle6.putString(yye.E, (String) obj);
                }
                arrayList2.add(bundle6);
                i8++;
                z3 = false;
            }
            ArrayList arrayList3 = new ArrayList();
            int h = zyeVar.h();
            wye wyeVar2 = new wye();
            int i11 = 0;
            while (i11 < h) {
                wye f = zyeVar.f(i11, wyeVar2, z4);
                f.getClass();
                Bundle bundle7 = new Bundle();
                int i12 = f.c;
                if (i12 != 0) {
                    bundle7.putInt(wye.g, i12);
                }
                long j11 = j4;
                long j12 = f.d;
                if (j12 != -9223372036854775807L) {
                    bundle7.putLong(wye.h, j12);
                }
                long j13 = f.e;
                if (j13 != j11) {
                    bundle7.putLong(wye.i, j13);
                }
                boolean z8 = f.f;
                if (z8) {
                    bundle7.putBoolean(wye.j, z8);
                }
                ha haVar = ha.c;
                if (!haVar.equals(haVar)) {
                    String str = wye.k;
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
                        wye wyeVar3 = wyeVar2;
                        Bundle bundle10 = bundle3;
                        ArrayList arrayList5 = arrayList2;
                        bundle9.putLong(fa.h, j11);
                        bundle9.putInt(fa.i, faVar.a);
                        bundle9.putInt(fa.o, -1);
                        bundle9.putParcelableArrayList(fa.j, new ArrayList<>(Arrays.asList(faVar.b)));
                        String str2 = fa.p;
                        ArrayList<? extends Parcelable> arrayList6 = new ArrayList<>();
                        ww6[] ww6VarArr = faVar.c;
                        int i16 = i11;
                        int length2 = ww6VarArr.length;
                        int i17 = 0;
                        while (i17 < length2) {
                            ww6 ww6Var = ww6VarArr[i17];
                            int i18 = i17;
                            if (ww6Var == null) {
                                b = null;
                            } else {
                                b = ww6Var.b(i, true);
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
                        wyeVar2 = wyeVar3;
                        bundle3 = bundle10;
                        arrayList2 = arrayList5;
                        i11 = i16;
                        j11 = 0;
                    }
                    bundle2 = bundle3;
                    arrayList = arrayList2;
                    wyeVar = wyeVar2;
                    i4 = i11;
                    if (!arrayList4.isEmpty()) {
                        bundle8.putParcelableArrayList(ha.e, arrayList4);
                    }
                    bundle7.putBundle(str, bundle8);
                } else {
                    bundle2 = bundle3;
                    arrayList = arrayList2;
                    i3 = h;
                    wyeVar = wyeVar2;
                    i4 = i11;
                }
                Object obj2 = f.a;
                if (obj2 instanceof String) {
                    bundle7.putString(wye.l, (String) obj2);
                }
                Object obj3 = f.b;
                if (obj3 instanceof String) {
                    bundle7.putString(wye.m, (String) obj3);
                }
                arrayList3.add(bundle7);
                i11 = i4 + 1;
                h = i3;
                wyeVar2 = wyeVar;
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
                iArr[0] = zyeVar.a(true);
            } else {
                i2 = 0;
                z = true;
            }
            int i19 = z ? 1 : 0;
            while (i19 < o) {
                iArr[i19] = zyeVar.e(iArr[i19 - 1], i2, z);
                i19++;
                i2 = 0;
                z = true;
            }
            Bundle bundle12 = new Bundle();
            bundle12.putBinder(zye.b, new l41(arrayList8));
            bundle12.putBinder(zye.c, new l41(arrayList3));
            bundle12.putIntArray(zye.d, iArr);
            bundle = bundle11;
            bundle.putBundle(L, bundle12);
        } else {
            bundle = bundle3;
        }
        int i20 = this.k;
        if (i20 != 0) {
            bundle.putInt(n0, i20);
        }
        dpf dpfVar = dpf.d;
        dpf dpfVar2 = this.l;
        if (!dpfVar2.equals(dpfVar)) {
            Bundle bundle13 = new Bundle();
            int i21 = dpfVar2.a;
            if (i21 != 0) {
                bundle13.putInt(dpf.e, i21);
            }
            int i22 = dpfVar2.b;
            if (i22 != 0) {
                bundle13.putInt(dpf.f, i22);
            }
            float f2 = dpfVar2.c;
            if (f2 != 1.0f) {
                bundle13.putFloat(dpf.g, f2);
            }
            bundle.putBundle(M, bundle13);
        }
        ex6 ex6Var = ex6.M;
        ex6 ex6Var2 = this.m;
        if (!ex6Var2.equals(ex6Var)) {
            bundle.putBundle(N, ex6Var2.c(i));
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
        i10 i10Var = i10.i;
        i10 i10Var2 = this.q;
        if (!i10Var2.equals(i10Var)) {
            Bundle bundle14 = new Bundle();
            int i24 = i10Var2.a;
            if (i24 != 0) {
                bundle14.putInt(i10.j, i24);
            }
            int i25 = i10Var2.b;
            if (i25 != 0) {
                bundle14.putInt(i10.k, i25);
            }
            int i26 = i10Var2.c;
            if (i26 != 1) {
                bundle14.putInt(i10.l, i26);
            }
            int i27 = i10Var2.d;
            if (i27 != 1) {
                bundle14.putInt(i10.m, i27);
            }
            int i28 = i10Var2.e;
            if (i28 != 0) {
                bundle14.putInt(i10.n, i28);
            }
            boolean z9 = i10Var2.f;
            if (z9) {
                bundle14.putBoolean(i10.o, z9);
            }
            boolean z10 = i10Var2.g;
            if (!z10) {
                bundle14.putBoolean(i10.p, z10);
            }
            bundle.putBundle(Q, bundle14);
        }
        w43 w43Var = w43.d;
        w43 w43Var2 = this.r;
        if (!w43Var2.equals(w43Var)) {
            Bundle bundle15 = new Bundle();
            String str4 = w43.e;
            wd9 wd9Var = w43Var2.a;
            tr5 p = vr5.p();
            for (int i29 = 0; i29 < wd9Var.d; i29++) {
                if (((v43) wd9Var.get(i29)).d == null) {
                    p.c((v43) wd9Var.get(i29));
                }
            }
            wd9 g = p.g();
            ArrayList<? extends Parcelable> arrayList9 = new ArrayList<>(g.d);
            mp4 listIterator = g.listIterator(0);
            while (listIterator.hasNext()) {
                v43 v43Var = (v43) listIterator.next();
                Bundle a = v43Var.a();
                Bitmap bitmap = v43Var.d;
                if (bitmap != null) {
                    a.putParcelable(v43.w, bitmap);
                }
                arrayList9.add(a);
            }
            bundle15.putParcelableArrayList(str4, arrayList9);
            bundle15.putLong(w43.f, w43Var2.b);
            bundle.putBundle(g0, bundle15);
        }
        qg3 qg3Var = qg3.c;
        qg3 qg3Var2 = this.s;
        if (!qg3Var2.equals(qg3Var)) {
            Bundle bundle16 = new Bundle();
            int i30 = qg3Var2.a;
            if (i30 != 0) {
                bundle16.putInt(qg3.d, i30);
            }
            int i31 = qg3Var2.b;
            if (i31 != 0) {
                bundle16.putInt(qg3.e, i31);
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
        ex6 ex6Var3 = ex6.M;
        ex6 ex6Var4 = this.B;
        if (!ex6Var4.equals(ex6Var3)) {
            bundle.putBundle(h0, ex6Var4.c(i));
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
        t8f t8fVar = t8f.b;
        t8f t8fVar2 = this.F;
        if (!t8fVar2.equals(t8fVar)) {
            Bundle bundle17 = new Bundle();
            bundle17.putParcelableArrayList(t8f.c, k41.e(t8fVar2.a, new v41((byte) 20)));
            bundle.putBundle(m0, bundle17);
        }
        r8f r8fVar = r8f.J;
        r8f r8fVar2 = this.G;
        if (!r8fVar2.equals(r8fVar)) {
            bundle.putBundle(l0, r8fVar2.c());
        }
        return bundle;
    }
}
