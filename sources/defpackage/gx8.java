package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
public final class gx8 {
    public static final gx8 H;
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
    public final t67 B;
    public final long C;
    public final long D;
    public final long E;
    public final g6e F;
    public final e6e G;
    public final cd4 a;
    public final int b;
    public final rsa c;
    public final yw8 d;
    public final yw8 e;
    public final int f;
    public final jw8 g;
    public final int h;
    public final boolean i;
    public final awd j;
    public final int k;
    public final rme l;
    public final t67 m;
    public final float n;
    public final float o;
    public final int p;
    public final c20 q;
    public final g93 r;
    public final el3 s;
    public final int t;
    public final boolean u;
    public final boolean v;
    public final int w;
    public final boolean x;
    public final boolean y;
    public final int z;

    static {
        rsa rsaVar = rsa.l;
        yw8 yw8Var = rsa.k;
        jw8 jw8Var = jw8.d;
        rme rmeVar = rme.d;
        wvd wvdVar = awd.a;
        t67 t67Var = t67.M;
        H = new gx8(null, 0, rsaVar, yw8Var, yw8Var, 0, jw8Var, 0, false, rmeVar, wvdVar, 0, t67Var, 1.0f, 1.0f, c20.i, 0, g93.d, el3.c, 0, false, false, 1, 0, 1, false, false, t67Var, 5000L, 15000L, 3000L, g6e.b, e6e.J);
        String str = ghe.a;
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

    public gx8(cd4 cd4Var, int i, rsa rsaVar, yw8 yw8Var, yw8 yw8Var2, int i2, jw8 jw8Var, int i3, boolean z, rme rmeVar, awd awdVar, int i4, t67 t67Var, float f, float f2, c20 c20Var, int i5, g93 g93Var, el3 el3Var, int i6, boolean z2, boolean z3, int i7, int i8, int i9, boolean z4, boolean z5, t67 t67Var2, long j, long j2, long j3, g6e g6eVar, e6e e6eVar) {
        this.a = cd4Var;
        this.b = i;
        this.c = rsaVar;
        this.d = yw8Var;
        this.e = yw8Var2;
        this.f = i2;
        this.g = jw8Var;
        this.h = i3;
        this.i = z;
        this.l = rmeVar;
        this.j = awdVar;
        this.k = i4;
        this.m = t67Var;
        this.n = f;
        this.o = f2;
        this.p = i5;
        this.q = c20Var;
        this.r = g93Var;
        this.s = el3Var;
        this.t = i6;
        this.u = z2;
        this.v = z3;
        this.w = i7;
        this.z = i8;
        this.A = i9;
        this.x = z4;
        this.y = z5;
        this.B = t67Var2;
        this.C = j;
        this.D = j2;
        this.E = j3;
        this.F = g6eVar;
        this.G = e6eVar;
    }

    public final gx8 a(g6e g6eVar) {
        boolean z;
        awd awdVar = this.j;
        boolean p = awdVar.p();
        rsa rsaVar = this.c;
        if (!p && rsaVar.a.b >= awdVar.o()) {
            z = false;
        } else {
            z = true;
        }
        i4h.q(z);
        return new gx8(this.a, this.b, rsaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, awdVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, g6eVar, this.G);
    }

    public final gx8 b(int i, int i2, boolean z) {
        boolean z2;
        boolean z3 = false;
        int i3 = this.A;
        if (i3 == 3 && z && i2 == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        awd awdVar = this.j;
        boolean p = awdVar.p();
        rsa rsaVar = this.c;
        if (p || rsaVar.a.b < awdVar.o()) {
            z3 = true;
        }
        i4h.q(z3);
        return new gx8(this.a, this.b, rsaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, awdVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, z, i, i2, i3, z2, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final gx8 c(awd awdVar, rsa rsaVar, int i) {
        boolean z;
        if (!awdVar.p() && rsaVar.a.b >= awdVar.o()) {
            z = false;
        } else {
            z = true;
        }
        i4h.q(z);
        return new gx8(this.a, this.b, rsaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, awdVar, i, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final gx8 d(e6e e6eVar) {
        boolean z;
        awd awdVar = this.j;
        boolean p = awdVar.p();
        rsa rsaVar = this.c;
        if (!p && rsaVar.a.b >= awdVar.o()) {
            z = false;
        } else {
            z = true;
        }
        i4h.q(z);
        return new gx8(this.a, this.b, rsaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, awdVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, e6eVar);
    }

    public final gx8 e(vw8 vw8Var, boolean z, boolean z2) {
        t67 t67Var;
        float f;
        float f2;
        c20 c20Var;
        g93 g93Var;
        int i;
        boolean z3;
        t67 t67Var2;
        g6e g6eVar;
        int i2;
        boolean a = vw8Var.a(16);
        boolean a2 = vw8Var.a(17);
        rsa rsaVar = this.c;
        rsa a3 = rsaVar.a(a, a2);
        yw8 b = this.d.b(a, a2);
        yw8 b2 = this.e.b(a, a2);
        boolean z4 = true;
        awd awdVar = this.j;
        if (!a2 && a && !awdVar.p()) {
            int i3 = rsaVar.a.b;
            if (awdVar.o() != 1) {
                zvd m = awdVar.m(i3, new zvd(), 0L);
                r06 p = t06.p();
                int i4 = m.m;
                while (true) {
                    i2 = m.n;
                    if (i4 > i2) {
                        break;
                    }
                    xvd f3 = awdVar.f(i4, new xvd(), true);
                    f3.c = 0;
                    p.c(f3);
                    i4++;
                }
                m.n = i2 - m.m;
                m.m = 0;
                awdVar = new yvd(t06.u(m), p.g(), new int[]{0});
            }
        } else if (z || !a2) {
            awdVar = awd.a;
        }
        awd awdVar2 = awdVar;
        if (!vw8Var.a(18)) {
            t67Var = t67.M;
        } else {
            t67Var = this.m;
        }
        t67 t67Var3 = t67Var;
        if (!vw8Var.a(22)) {
            f = 1.0f;
            f2 = 1.0f;
        } else {
            f = this.n;
            f2 = this.o;
        }
        if (!vw8Var.a(21)) {
            c20Var = c20.i;
        } else {
            c20Var = this.q;
        }
        c20 c20Var2 = c20Var;
        if (!vw8Var.a(28)) {
            g93Var = g93.d;
        } else {
            g93Var = this.r;
        }
        g93 g93Var2 = g93Var;
        if (!vw8Var.a(23)) {
            i = 0;
            z3 = false;
        } else {
            i = this.t;
            z3 = this.u;
        }
        if (!vw8Var.a(18)) {
            t67Var2 = t67.M;
        } else {
            t67Var2 = this.B;
        }
        t67 t67Var4 = t67Var2;
        if (!z2 && vw8Var.a(30)) {
            g6eVar = this.F;
        } else {
            g6eVar = g6e.b;
        }
        g6e g6eVar2 = g6eVar;
        if (!awdVar2.p() && a3.a.b >= awdVar2.o()) {
            z4 = false;
        }
        i4h.q(z4);
        return new gx8(this.a, this.b, a3, b, b2, this.f, this.g, this.h, this.i, this.l, awdVar2, this.k, t67Var3, f, f2, c20Var2, this.p, g93Var2, this.s, i, z3, this.v, this.w, this.z, this.A, this.x, this.y, t67Var4, this.C, this.D, this.E, g6eVar2, this.G);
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
        xvd xvdVar;
        int i4;
        ga[] gaVarArr;
        Bundle b;
        Bundle bundle3 = new Bundle();
        cd4 cd4Var = this.a;
        if (cd4Var != null) {
            Bundle bundle4 = new Bundle();
            bundle4.putInt(cd4.w, cd4Var.a);
            bundle4.putLong(cd4.x, cd4Var.b);
            bundle4.putString(cd4.y, cd4Var.getMessage());
            bundle4.putBundle(cd4.J, cd4Var.c);
            Throwable cause = cd4Var.getCause();
            if (cause != null) {
                bundle4.putString(cd4.H, cause.getClass().getName());
                bundle4.putString(cd4.I, cause.getMessage());
            }
            bundle3.putBundle(a0, bundle4);
        }
        int i5 = this.b;
        if (i5 != 0) {
            bundle3.putInt(c0, i5);
        }
        rsa rsaVar = this.c;
        if (i < 3 || !rsaVar.equals(rsa.l)) {
            bundle3.putBundle(b0, rsaVar.b(i));
        }
        yw8 yw8Var = this.d;
        if (i < 3 || !rsa.k.a(yw8Var)) {
            bundle3.putBundle(d0, yw8Var.c(i));
        }
        yw8 yw8Var2 = this.e;
        if (i < 3 || !rsa.k.a(yw8Var2)) {
            bundle3.putBundle(e0, yw8Var2.c(i));
        }
        int i6 = this.f;
        if (i6 != 0) {
            bundle3.putInt(f0, i6);
        }
        jw8 jw8Var = jw8.d;
        jw8 jw8Var2 = this.g;
        if (!jw8Var2.equals(jw8Var)) {
            Bundle bundle5 = new Bundle();
            bundle5.putFloat(jw8.e, jw8Var2.a);
            bundle5.putFloat(jw8.f, jw8Var2.b);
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
        wvd wvdVar = awd.a;
        awd awdVar = this.j;
        boolean z3 = false;
        long j4 = 0;
        boolean z4 = true;
        if (!awdVar.equals(wvdVar)) {
            ArrayList arrayList2 = new ArrayList();
            int o = awdVar.o();
            zvd zvdVar = new zvd();
            int i8 = 0;
            while (i8 < o) {
                zvd m = awdVar.m(i8, zvdVar, 0L);
                m.getClass();
                Bundle bundle6 = new Bundle();
                if (!l67.g.equals(m.b)) {
                    bundle6.putBundle(zvd.r, m.b.b(i, z3));
                }
                long j5 = m.d;
                if (j5 != -9223372036854775807L) {
                    bundle6.putLong(zvd.s, j5);
                }
                long j6 = m.e;
                if (j6 != -9223372036854775807L) {
                    bundle6.putLong(zvd.t, j6);
                }
                long j7 = m.f;
                if (j7 != -9223372036854775807L) {
                    bundle6.putLong(zvd.u, j7);
                }
                boolean z5 = m.g;
                if (z5) {
                    bundle6.putBoolean(zvd.v, z5);
                }
                boolean z6 = m.h;
                if (z6) {
                    bundle6.putBoolean(zvd.w, z6);
                }
                f67 f67Var = m.i;
                if (f67Var != null) {
                    bundle6.putBundle(zvd.x, f67Var.b());
                }
                boolean z7 = m.j;
                if (z7) {
                    bundle6.putBoolean(zvd.y, z7);
                }
                long j8 = m.k;
                if (j8 != 0) {
                    bundle6.putLong(zvd.z, j8);
                }
                long j9 = m.l;
                if (j9 != -9223372036854775807L) {
                    bundle6.putLong(zvd.A, j9);
                }
                int i9 = m.m;
                if (i9 != 0) {
                    bundle6.putInt(zvd.B, i9);
                }
                int i10 = m.n;
                if (i10 != 0) {
                    bundle6.putInt(zvd.C, i10);
                }
                long j10 = m.o;
                if (j10 != 0) {
                    bundle6.putLong(zvd.D, j10);
                }
                Object obj = m.a;
                if (obj instanceof String) {
                    bundle6.putString(zvd.E, (String) obj);
                }
                arrayList2.add(bundle6);
                i8++;
                z3 = false;
            }
            ArrayList arrayList3 = new ArrayList();
            int h = awdVar.h();
            xvd xvdVar2 = new xvd();
            int i11 = 0;
            while (i11 < h) {
                xvd f = awdVar.f(i11, xvdVar2, z4);
                f.getClass();
                Bundle bundle7 = new Bundle();
                int i12 = f.c;
                if (i12 != 0) {
                    bundle7.putInt(xvd.g, i12);
                }
                long j11 = j4;
                long j12 = f.d;
                if (j12 != -9223372036854775807L) {
                    bundle7.putLong(xvd.h, j12);
                }
                long j13 = f.e;
                if (j13 != j11) {
                    bundle7.putLong(xvd.i, j13);
                }
                boolean z8 = f.f;
                if (z8) {
                    bundle7.putBoolean(xvd.j, z8);
                }
                ha haVar = ha.c;
                if (!haVar.equals(haVar)) {
                    String str = xvd.k;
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
                        xvd xvdVar3 = xvdVar2;
                        Bundle bundle10 = bundle3;
                        ArrayList arrayList5 = arrayList2;
                        bundle9.putLong(fa.h, j11);
                        bundle9.putInt(fa.i, faVar.a);
                        bundle9.putInt(fa.o, -1);
                        bundle9.putParcelableArrayList(fa.j, new ArrayList<>(Arrays.asList(faVar.b)));
                        String str2 = fa.p;
                        ArrayList<? extends Parcelable> arrayList6 = new ArrayList<>();
                        l67[] l67VarArr = faVar.c;
                        int i16 = i11;
                        int length2 = l67VarArr.length;
                        int i17 = 0;
                        while (i17 < length2) {
                            l67 l67Var = l67VarArr[i17];
                            int i18 = i17;
                            if (l67Var == null) {
                                b = null;
                            } else {
                                b = l67Var.b(i, true);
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
                        xvdVar2 = xvdVar3;
                        bundle3 = bundle10;
                        arrayList2 = arrayList5;
                        i11 = i16;
                        j11 = 0;
                    }
                    bundle2 = bundle3;
                    arrayList = arrayList2;
                    xvdVar = xvdVar2;
                    i4 = i11;
                    if (!arrayList4.isEmpty()) {
                        bundle8.putParcelableArrayList(ha.e, arrayList4);
                    }
                    bundle7.putBundle(str, bundle8);
                } else {
                    bundle2 = bundle3;
                    arrayList = arrayList2;
                    i3 = h;
                    xvdVar = xvdVar2;
                    i4 = i11;
                }
                Object obj2 = f.a;
                if (obj2 instanceof String) {
                    bundle7.putString(xvd.l, (String) obj2);
                }
                Object obj3 = f.b;
                if (obj3 instanceof String) {
                    bundle7.putString(xvd.m, (String) obj3);
                }
                arrayList3.add(bundle7);
                i11 = i4 + 1;
                h = i3;
                xvdVar2 = xvdVar;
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
                iArr[0] = awdVar.a(true);
            } else {
                i2 = 0;
                z = true;
            }
            int i19 = z ? 1 : 0;
            while (i19 < o) {
                iArr[i19] = awdVar.e(iArr[i19 - 1], i2, z);
                i19++;
                i2 = 0;
                z = true;
            }
            Bundle bundle12 = new Bundle();
            bundle12.putBinder(awd.b, new z51(arrayList8));
            bundle12.putBinder(awd.c, new z51(arrayList3));
            bundle12.putIntArray(awd.d, iArr);
            bundle = bundle11;
            bundle.putBundle(L, bundle12);
        } else {
            bundle = bundle3;
        }
        int i20 = this.k;
        if (i20 != 0) {
            bundle.putInt(n0, i20);
        }
        rme rmeVar = rme.d;
        rme rmeVar2 = this.l;
        if (!rmeVar2.equals(rmeVar)) {
            Bundle bundle13 = new Bundle();
            int i21 = rmeVar2.a;
            if (i21 != 0) {
                bundle13.putInt(rme.e, i21);
            }
            int i22 = rmeVar2.b;
            if (i22 != 0) {
                bundle13.putInt(rme.f, i22);
            }
            float f2 = rmeVar2.c;
            if (f2 != 1.0f) {
                bundle13.putFloat(rme.g, f2);
            }
            bundle.putBundle(M, bundle13);
        }
        t67 t67Var = t67.M;
        t67 t67Var2 = this.m;
        if (!t67Var2.equals(t67Var)) {
            bundle.putBundle(N, t67Var2.c(i));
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
        c20 c20Var = c20.i;
        c20 c20Var2 = this.q;
        if (!c20Var2.equals(c20Var)) {
            Bundle bundle14 = new Bundle();
            int i24 = c20Var2.a;
            if (i24 != 0) {
                bundle14.putInt(c20.j, i24);
            }
            int i25 = c20Var2.b;
            if (i25 != 0) {
                bundle14.putInt(c20.k, i25);
            }
            int i26 = c20Var2.c;
            if (i26 != 1) {
                bundle14.putInt(c20.l, i26);
            }
            int i27 = c20Var2.d;
            if (i27 != 1) {
                bundle14.putInt(c20.m, i27);
            }
            int i28 = c20Var2.e;
            if (i28 != 0) {
                bundle14.putInt(c20.n, i28);
            }
            boolean z9 = c20Var2.f;
            if (z9) {
                bundle14.putBoolean(c20.o, z9);
            }
            boolean z10 = c20Var2.g;
            if (!z10) {
                bundle14.putBoolean(c20.p, z10);
            }
            bundle.putBundle(Q, bundle14);
        }
        g93 g93Var = g93.d;
        g93 g93Var2 = this.r;
        if (!g93Var2.equals(g93Var)) {
            Bundle bundle15 = new Bundle();
            String str4 = g93.e;
            tq9 tq9Var = g93Var2.a;
            r06 p = t06.p();
            for (int i29 = 0; i29 < tq9Var.d; i29++) {
                if (((f93) tq9Var.get(i29)).d == null) {
                    p.c((f93) tq9Var.get(i29));
                }
            }
            tq9 g = p.g();
            ArrayList<? extends Parcelable> arrayList9 = new ArrayList<>(g.d);
            vv4 listIterator = g.listIterator(0);
            while (listIterator.hasNext()) {
                f93 f93Var = (f93) listIterator.next();
                Bundle a = f93Var.a();
                Bitmap bitmap = f93Var.d;
                if (bitmap != null) {
                    a.putParcelable(f93.w, bitmap);
                }
                arrayList9.add(a);
            }
            bundle15.putParcelableArrayList(str4, arrayList9);
            bundle15.putLong(g93.f, g93Var2.b);
            bundle.putBundle(g0, bundle15);
        }
        el3 el3Var = el3.c;
        el3 el3Var2 = this.s;
        if (!el3Var2.equals(el3Var)) {
            Bundle bundle16 = new Bundle();
            int i30 = el3Var2.a;
            if (i30 != 0) {
                bundle16.putInt(el3.d, i30);
            }
            int i31 = el3Var2.b;
            if (i31 != 0) {
                bundle16.putInt(el3.e, i31);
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
        t67 t67Var3 = t67.M;
        t67 t67Var4 = this.B;
        if (!t67Var4.equals(t67Var3)) {
            bundle.putBundle(h0, t67Var4.c(i));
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
        g6e g6eVar = g6e.b;
        g6e g6eVar2 = this.F;
        if (!g6eVar2.equals(g6eVar)) {
            Bundle bundle17 = new Bundle();
            bundle17.putParcelableArrayList(g6e.c, y51.e(g6eVar2.a, new j61((byte) 20)));
            bundle.putBundle(m0, bundle17);
        }
        e6e e6eVar = e6e.J;
        e6e e6eVar2 = this.G;
        if (!e6eVar2.equals(e6eVar)) {
            bundle.putBundle(l0, e6eVar2.c());
        }
        return bundle;
    }
}
