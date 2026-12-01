package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
public final class al8 {
    public static final al8 H;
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
    public final qw6 B;
    public final long C;
    public final long D;
    public final long E;
    public final k7c F;
    public final h7c G;
    public final k74 a;
    public final int b;
    public final bfa c;
    public final sk8 d;
    public final sk8 e;
    public final int f;
    public final ek8 g;
    public final int h;
    public final boolean i;
    public final exb j;
    public final int k;
    public final nlc l;
    public final qw6 m;
    public final float n;
    public final float o;
    public final int p;
    public final a00 q;
    public final t53 r;
    public final cg3 s;
    public final int t;
    public final boolean u;
    public final boolean v;
    public final int w;
    public final boolean x;
    public final boolean y;
    public final int z;

    static {
        bfa bfaVar = bfa.l;
        sk8 sk8Var = bfa.k;
        ek8 ek8Var = ek8.d;
        nlc nlcVar = nlc.d;
        axb axbVar = exb.a;
        qw6 qw6Var = qw6.M;
        H = new al8(null, 0, bfaVar, sk8Var, sk8Var, 0, ek8Var, 0, false, nlcVar, axbVar, 0, qw6Var, 1.0f, 1.0f, a00.i, 0, t53.d, cg3.c, 0, false, false, 1, 0, 1, false, false, qw6Var, 5000L, 15000L, 3000L, k7c.b, h7c.J);
        String str = mhc.a;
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

    public al8(k74 k74Var, int i, bfa bfaVar, sk8 sk8Var, sk8 sk8Var2, int i2, ek8 ek8Var, int i3, boolean z, nlc nlcVar, exb exbVar, int i4, qw6 qw6Var, float f, float f2, a00 a00Var, int i5, t53 t53Var, cg3 cg3Var, int i6, boolean z2, boolean z3, int i7, int i8, int i9, boolean z4, boolean z5, qw6 qw6Var2, long j, long j2, long j3, k7c k7cVar, h7c h7cVar) {
        this.a = k74Var;
        this.b = i;
        this.c = bfaVar;
        this.d = sk8Var;
        this.e = sk8Var2;
        this.f = i2;
        this.g = ek8Var;
        this.h = i3;
        this.i = z;
        this.l = nlcVar;
        this.j = exbVar;
        this.k = i4;
        this.m = qw6Var;
        this.n = f;
        this.o = f2;
        this.p = i5;
        this.q = a00Var;
        this.r = t53Var;
        this.s = cg3Var;
        this.t = i6;
        this.u = z2;
        this.v = z3;
        this.w = i7;
        this.z = i8;
        this.A = i9;
        this.x = z4;
        this.y = z5;
        this.B = qw6Var2;
        this.C = j;
        this.D = j2;
        this.E = j3;
        this.F = k7cVar;
        this.G = h7cVar;
    }

    public final al8 a(k7c k7cVar) {
        boolean z;
        exb exbVar = this.j;
        boolean p = exbVar.p();
        bfa bfaVar = this.c;
        if (!p && bfaVar.a.b >= exbVar.o()) {
            z = false;
        } else {
            z = true;
        }
        y1f.p(z);
        return new al8(this.a, this.b, bfaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, exbVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, k7cVar, this.G);
    }

    public final al8 b(int i, int i2, boolean z) {
        boolean z2;
        boolean z3 = false;
        int i3 = this.A;
        if (i3 == 3 && z && i2 == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        exb exbVar = this.j;
        boolean p = exbVar.p();
        bfa bfaVar = this.c;
        if (p || bfaVar.a.b < exbVar.o()) {
            z3 = true;
        }
        y1f.p(z3);
        return new al8(this.a, this.b, bfaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, exbVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, z, i, i2, i3, z2, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final al8 c(exb exbVar, bfa bfaVar, int i) {
        boolean z;
        if (!exbVar.p() && bfaVar.a.b >= exbVar.o()) {
            z = false;
        } else {
            z = true;
        }
        y1f.p(z);
        return new al8(this.a, this.b, bfaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, exbVar, i, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final al8 d(h7c h7cVar) {
        boolean z;
        exb exbVar = this.j;
        boolean p = exbVar.p();
        bfa bfaVar = this.c;
        if (!p && bfaVar.a.b >= exbVar.o()) {
            z = false;
        } else {
            z = true;
        }
        y1f.p(z);
        return new al8(this.a, this.b, bfaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, exbVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, h7cVar);
    }

    public final al8 e(pk8 pk8Var, boolean z, boolean z2) {
        qw6 qw6Var;
        float f;
        float f2;
        a00 a00Var;
        t53 t53Var;
        int i;
        boolean z3;
        qw6 qw6Var2;
        k7c k7cVar;
        int i2;
        boolean a = pk8Var.a(16);
        boolean a2 = pk8Var.a(17);
        bfa bfaVar = this.c;
        bfa a3 = bfaVar.a(a, a2);
        sk8 b = this.d.b(a, a2);
        sk8 b2 = this.e.b(a, a2);
        boolean z4 = true;
        exb exbVar = this.j;
        if (!a2 && a && !exbVar.p()) {
            int i3 = bfaVar.a.b;
            if (exbVar.o() != 1) {
                dxb m = exbVar.m(i3, new dxb(), 0L);
                lr5 p = or5.p();
                int i4 = m.m;
                while (true) {
                    i2 = m.n;
                    if (i4 > i2) {
                        break;
                    }
                    bxb f3 = exbVar.f(i4, new bxb(), true);
                    f3.c = 0;
                    p.c(f3);
                    i4++;
                }
                m.n = i2 - m.m;
                m.m = 0;
                exbVar = new cxb(or5.u(m), p.f(), new int[]{0});
            }
        } else if (z || !a2) {
            exbVar = exb.a;
        }
        exb exbVar2 = exbVar;
        if (!pk8Var.a(18)) {
            qw6Var = qw6.M;
        } else {
            qw6Var = this.m;
        }
        qw6 qw6Var3 = qw6Var;
        if (!pk8Var.a(22)) {
            f = 1.0f;
            f2 = 1.0f;
        } else {
            f = this.n;
            f2 = this.o;
        }
        if (!pk8Var.a(21)) {
            a00Var = a00.i;
        } else {
            a00Var = this.q;
        }
        a00 a00Var2 = a00Var;
        if (!pk8Var.a(28)) {
            t53Var = t53.d;
        } else {
            t53Var = this.r;
        }
        t53 t53Var2 = t53Var;
        if (!pk8Var.a(23)) {
            i = 0;
            z3 = false;
        } else {
            i = this.t;
            z3 = this.u;
        }
        if (!pk8Var.a(18)) {
            qw6Var2 = qw6.M;
        } else {
            qw6Var2 = this.B;
        }
        qw6 qw6Var4 = qw6Var2;
        if (!z2 && pk8Var.a(30)) {
            k7cVar = this.F;
        } else {
            k7cVar = k7c.b;
        }
        k7c k7cVar2 = k7cVar;
        if (!exbVar2.p() && a3.a.b >= exbVar2.o()) {
            z4 = false;
        }
        y1f.p(z4);
        return new al8(this.a, this.b, a3, b, b2, this.f, this.g, this.h, this.i, this.l, exbVar2, this.k, qw6Var3, f, f2, a00Var2, this.p, t53Var2, this.s, i, z3, this.v, this.w, this.z, this.A, this.x, this.y, qw6Var4, this.C, this.D, this.E, k7cVar2, this.G);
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
        bxb bxbVar;
        int i4;
        ca[] caVarArr;
        Bundle b;
        Bundle bundle3 = new Bundle();
        k74 k74Var = this.a;
        if (k74Var != null) {
            Bundle bundle4 = new Bundle();
            bundle4.putInt(k74.w, k74Var.a);
            bundle4.putLong(k74.x, k74Var.b);
            bundle4.putString(k74.y, k74Var.getMessage());
            bundle4.putBundle(k74.G, k74Var.c);
            Throwable cause = k74Var.getCause();
            if (cause != null) {
                bundle4.putString(k74.E, cause.getClass().getName());
                bundle4.putString(k74.F, cause.getMessage());
            }
            bundle3.putBundle(a0, bundle4);
        }
        int i5 = this.b;
        if (i5 != 0) {
            bundle3.putInt(c0, i5);
        }
        bfa bfaVar = this.c;
        if (i < 3 || !bfaVar.equals(bfa.l)) {
            bundle3.putBundle(b0, bfaVar.b(i));
        }
        sk8 sk8Var = this.d;
        if (i < 3 || !bfa.k.a(sk8Var)) {
            bundle3.putBundle(d0, sk8Var.c(i));
        }
        sk8 sk8Var2 = this.e;
        if (i < 3 || !bfa.k.a(sk8Var2)) {
            bundle3.putBundle(e0, sk8Var2.c(i));
        }
        int i6 = this.f;
        if (i6 != 0) {
            bundle3.putInt(f0, i6);
        }
        ek8 ek8Var = ek8.d;
        ek8 ek8Var2 = this.g;
        if (!ek8Var2.equals(ek8Var)) {
            Bundle bundle5 = new Bundle();
            bundle5.putFloat(ek8.e, ek8Var2.a);
            bundle5.putFloat(ek8.f, ek8Var2.b);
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
        axb axbVar = exb.a;
        exb exbVar = this.j;
        boolean z3 = false;
        long j4 = 0;
        boolean z4 = true;
        if (!exbVar.equals(axbVar)) {
            ArrayList arrayList2 = new ArrayList();
            int o = exbVar.o();
            dxb dxbVar = new dxb();
            int i8 = 0;
            while (i8 < o) {
                dxb m = exbVar.m(i8, dxbVar, 0L);
                m.getClass();
                Bundle bundle6 = new Bundle();
                if (!iw6.g.equals(m.b)) {
                    bundle6.putBundle(dxb.r, m.b.b(i, z3));
                }
                long j5 = m.d;
                if (j5 != -9223372036854775807L) {
                    bundle6.putLong(dxb.s, j5);
                }
                long j6 = m.e;
                if (j6 != -9223372036854775807L) {
                    bundle6.putLong(dxb.t, j6);
                }
                long j7 = m.f;
                if (j7 != -9223372036854775807L) {
                    bundle6.putLong(dxb.u, j7);
                }
                boolean z5 = m.g;
                if (z5) {
                    bundle6.putBoolean(dxb.v, z5);
                }
                boolean z6 = m.h;
                if (z6) {
                    bundle6.putBoolean(dxb.w, z6);
                }
                cw6 cw6Var = m.i;
                if (cw6Var != null) {
                    bundle6.putBundle(dxb.x, cw6Var.b());
                }
                boolean z7 = m.j;
                if (z7) {
                    bundle6.putBoolean(dxb.y, z7);
                }
                long j8 = m.k;
                if (j8 != 0) {
                    bundle6.putLong(dxb.z, j8);
                }
                long j9 = m.l;
                if (j9 != -9223372036854775807L) {
                    bundle6.putLong(dxb.A, j9);
                }
                int i9 = m.m;
                if (i9 != 0) {
                    bundle6.putInt(dxb.B, i9);
                }
                int i10 = m.n;
                if (i10 != 0) {
                    bundle6.putInt(dxb.C, i10);
                }
                long j10 = m.o;
                if (j10 != 0) {
                    bundle6.putLong(dxb.D, j10);
                }
                Object obj = m.a;
                if (obj instanceof String) {
                    bundle6.putString(dxb.E, (String) obj);
                }
                arrayList2.add(bundle6);
                i8++;
                z3 = false;
            }
            ArrayList arrayList3 = new ArrayList();
            int h = exbVar.h();
            bxb bxbVar2 = new bxb();
            int i11 = 0;
            while (i11 < h) {
                bxb f = exbVar.f(i11, bxbVar2, z4);
                f.getClass();
                Bundle bundle7 = new Bundle();
                int i12 = f.c;
                if (i12 != 0) {
                    bundle7.putInt(bxb.g, i12);
                }
                long j11 = j4;
                long j12 = f.d;
                if (j12 != -9223372036854775807L) {
                    bundle7.putLong(bxb.h, j12);
                }
                long j13 = f.e;
                if (j13 != j11) {
                    bundle7.putLong(bxb.i, j13);
                }
                boolean z8 = f.f;
                if (z8) {
                    bundle7.putBoolean(bxb.j, z8);
                }
                da daVar = da.c;
                if (!daVar.equals(daVar)) {
                    String str = bxb.k;
                    Bundle bundle8 = new Bundle();
                    ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>();
                    ba[] baVarArr = daVar.b;
                    i3 = h;
                    int length = baVarArr.length;
                    int i13 = 0;
                    while (i13 < length) {
                        int i14 = i13;
                        ba baVar = baVarArr[i14];
                        baVar.getClass();
                        int i15 = length;
                        Bundle bundle9 = new Bundle();
                        bxb bxbVar3 = bxbVar2;
                        Bundle bundle10 = bundle3;
                        ArrayList arrayList5 = arrayList2;
                        bundle9.putLong(ba.h, j11);
                        bundle9.putInt(ba.i, baVar.a);
                        bundle9.putInt(ba.o, -1);
                        bundle9.putParcelableArrayList(ba.j, new ArrayList<>(Arrays.asList(baVar.b)));
                        String str2 = ba.p;
                        ArrayList<? extends Parcelable> arrayList6 = new ArrayList<>();
                        iw6[] iw6VarArr = baVar.c;
                        int i16 = i11;
                        int length2 = iw6VarArr.length;
                        int i17 = 0;
                        while (i17 < length2) {
                            iw6 iw6Var = iw6VarArr[i17];
                            int i18 = i17;
                            if (iw6Var == null) {
                                b = null;
                            } else {
                                b = iw6Var.b(i, true);
                            }
                            arrayList6.add(b);
                            i17 = i18 + 1;
                        }
                        bundle9.putParcelableArrayList(str2, arrayList6);
                        bundle9.putIntArray(ba.k, baVar.d);
                        bundle9.putLongArray(ba.l, baVar.e);
                        bundle9.putLong(ba.m, 0L);
                        bundle9.putBoolean(ba.n, false);
                        bundle9.putStringArrayList(ba.q, new ArrayList<>(Arrays.asList(baVar.f)));
                        String str3 = ba.s;
                        ArrayList<? extends Parcelable> arrayList7 = new ArrayList<>();
                        for (ca caVar : baVar.g) {
                            arrayList7.add(null);
                        }
                        bundle9.putParcelableArrayList(str3, arrayList7);
                        bundle9.putBoolean(ba.r, false);
                        arrayList4.add(bundle9);
                        i13 = i14 + 1;
                        length = i15;
                        bxbVar2 = bxbVar3;
                        bundle3 = bundle10;
                        arrayList2 = arrayList5;
                        i11 = i16;
                        j11 = 0;
                    }
                    bundle2 = bundle3;
                    arrayList = arrayList2;
                    bxbVar = bxbVar2;
                    i4 = i11;
                    if (!arrayList4.isEmpty()) {
                        bundle8.putParcelableArrayList(da.e, arrayList4);
                    }
                    bundle7.putBundle(str, bundle8);
                } else {
                    bundle2 = bundle3;
                    arrayList = arrayList2;
                    i3 = h;
                    bxbVar = bxbVar2;
                    i4 = i11;
                }
                Object obj2 = f.a;
                if (obj2 instanceof String) {
                    bundle7.putString(bxb.l, (String) obj2);
                }
                Object obj3 = f.b;
                if (obj3 instanceof String) {
                    bundle7.putString(bxb.m, (String) obj3);
                }
                arrayList3.add(bundle7);
                i11 = i4 + 1;
                h = i3;
                bxbVar2 = bxbVar;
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
                iArr[0] = exbVar.a(true);
            } else {
                i2 = 0;
                z = true;
            }
            int i19 = z ? 1 : 0;
            while (i19 < o) {
                iArr[i19] = exbVar.e(iArr[i19 - 1], i2, z);
                i19++;
                i2 = 0;
                z = true;
            }
            Bundle bundle12 = new Bundle();
            bundle12.putBinder(exb.b, new r31(arrayList8));
            bundle12.putBinder(exb.c, new r31(arrayList3));
            bundle12.putIntArray(exb.d, iArr);
            bundle = bundle11;
            bundle.putBundle(L, bundle12);
        } else {
            bundle = bundle3;
        }
        int i20 = this.k;
        if (i20 != 0) {
            bundle.putInt(n0, i20);
        }
        nlc nlcVar = nlc.d;
        nlc nlcVar2 = this.l;
        if (!nlcVar2.equals(nlcVar)) {
            Bundle bundle13 = new Bundle();
            int i21 = nlcVar2.a;
            if (i21 != 0) {
                bundle13.putInt(nlc.e, i21);
            }
            int i22 = nlcVar2.b;
            if (i22 != 0) {
                bundle13.putInt(nlc.f, i22);
            }
            float f2 = nlcVar2.c;
            if (f2 != 1.0f) {
                bundle13.putFloat(nlc.g, f2);
            }
            bundle.putBundle(M, bundle13);
        }
        qw6 qw6Var = qw6.M;
        qw6 qw6Var2 = this.m;
        if (!qw6Var2.equals(qw6Var)) {
            bundle.putBundle(N, qw6Var2.c(i));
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
        a00 a00Var = a00.i;
        a00 a00Var2 = this.q;
        if (!a00Var2.equals(a00Var)) {
            Bundle bundle14 = new Bundle();
            int i24 = a00Var2.a;
            if (i24 != 0) {
                bundle14.putInt(a00.j, i24);
            }
            int i25 = a00Var2.b;
            if (i25 != 0) {
                bundle14.putInt(a00.k, i25);
            }
            int i26 = a00Var2.c;
            if (i26 != 1) {
                bundle14.putInt(a00.l, i26);
            }
            int i27 = a00Var2.d;
            if (i27 != 1) {
                bundle14.putInt(a00.m, i27);
            }
            int i28 = a00Var2.e;
            if (i28 != 0) {
                bundle14.putInt(a00.n, i28);
            }
            boolean z9 = a00Var2.f;
            if (z9) {
                bundle14.putBoolean(a00.o, z9);
            }
            boolean z10 = a00Var2.g;
            if (!z10) {
                bundle14.putBoolean(a00.p, z10);
            }
            bundle.putBundle(Q, bundle14);
        }
        t53 t53Var = t53.d;
        t53 t53Var2 = this.r;
        if (!t53Var2.equals(t53Var)) {
            Bundle bundle15 = new Bundle();
            String str4 = t53.e;
            de9 de9Var = t53Var2.a;
            lr5 p = or5.p();
            for (int i29 = 0; i29 < de9Var.d; i29++) {
                if (((s53) de9Var.get(i29)).d == null) {
                    p.c((s53) de9Var.get(i29));
                }
            }
            de9 f5 = p.f();
            ArrayList<? extends Parcelable> arrayList9 = new ArrayList<>(f5.d);
            mr5 listIterator = f5.listIterator(0);
            while (listIterator.hasNext()) {
                s53 s53Var = (s53) listIterator.next();
                Bundle a = s53Var.a();
                Bitmap bitmap = s53Var.d;
                if (bitmap != null) {
                    a.putParcelable(s53.w, bitmap);
                }
                arrayList9.add(a);
            }
            bundle15.putParcelableArrayList(str4, arrayList9);
            bundle15.putLong(t53.f, t53Var2.b);
            bundle.putBundle(g0, bundle15);
        }
        cg3 cg3Var = cg3.c;
        cg3 cg3Var2 = this.s;
        if (!cg3Var2.equals(cg3Var)) {
            Bundle bundle16 = new Bundle();
            int i30 = cg3Var2.a;
            if (i30 != 0) {
                bundle16.putInt(cg3.d, i30);
            }
            int i31 = cg3Var2.b;
            if (i31 != 0) {
                bundle16.putInt(cg3.e, i31);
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
        qw6 qw6Var3 = qw6.M;
        qw6 qw6Var4 = this.B;
        if (!qw6Var4.equals(qw6Var3)) {
            bundle.putBundle(h0, qw6Var4.c(i));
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
        k7c k7cVar = k7c.b;
        k7c k7cVar2 = this.F;
        if (!k7cVar2.equals(k7cVar)) {
            Bundle bundle17 = new Bundle();
            bundle17.putParcelableArrayList(k7c.c, q31.c(k7cVar2.a, new b41((byte) 20)));
            bundle.putBundle(m0, bundle17);
        }
        h7c h7cVar = h7c.J;
        h7c h7cVar2 = this.G;
        if (!h7cVar2.equals(h7cVar)) {
            bundle.putBundle(l0, h7cVar2.c());
        }
        return bundle;
    }
}
