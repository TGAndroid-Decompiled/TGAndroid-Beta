package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
public final class ql8 {
    public static final ql8 H;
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
    public final kx6 B;
    public final long C;
    public final long D;
    public final long E;
    public final d8c F;
    public final a8c G;
    public final f84 a;
    public final int b;
    public final qfa c;
    public final il8 d;
    public final il8 e;
    public final int f;
    public final uk8 g;
    public final int h;
    public final boolean i;
    public final xxb j;
    public final int k;
    public final imc l;
    public final kx6 m;
    public final float n;
    public final float o;
    public final int p;
    public final n00 q;
    public final m63 r;
    public final vg3 s;
    public final int t;
    public final boolean u;
    public final boolean v;
    public final int w;
    public final boolean x;
    public final boolean y;
    public final int z;

    static {
        qfa qfaVar = qfa.l;
        il8 il8Var = qfa.k;
        uk8 uk8Var = uk8.d;
        imc imcVar = imc.d;
        txb txbVar = xxb.a;
        kx6 kx6Var = kx6.M;
        H = new ql8(null, 0, qfaVar, il8Var, il8Var, 0, uk8Var, 0, false, imcVar, txbVar, 0, kx6Var, 1.0f, 1.0f, n00.i, 0, m63.d, vg3.c, 0, false, false, 1, 0, 1, false, false, kx6Var, 5000L, 15000L, 3000L, d8c.b, a8c.J);
        String str = hic.a;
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

    public ql8(f84 f84Var, int i, qfa qfaVar, il8 il8Var, il8 il8Var2, int i2, uk8 uk8Var, int i3, boolean z, imc imcVar, xxb xxbVar, int i4, kx6 kx6Var, float f, float f2, n00 n00Var, int i5, m63 m63Var, vg3 vg3Var, int i6, boolean z2, boolean z3, int i7, int i8, int i9, boolean z4, boolean z5, kx6 kx6Var2, long j, long j2, long j3, d8c d8cVar, a8c a8cVar) {
        this.a = f84Var;
        this.b = i;
        this.c = qfaVar;
        this.d = il8Var;
        this.e = il8Var2;
        this.f = i2;
        this.g = uk8Var;
        this.h = i3;
        this.i = z;
        this.l = imcVar;
        this.j = xxbVar;
        this.k = i4;
        this.m = kx6Var;
        this.n = f;
        this.o = f2;
        this.p = i5;
        this.q = n00Var;
        this.r = m63Var;
        this.s = vg3Var;
        this.t = i6;
        this.u = z2;
        this.v = z3;
        this.w = i7;
        this.z = i8;
        this.A = i9;
        this.x = z4;
        this.y = z5;
        this.B = kx6Var2;
        this.C = j;
        this.D = j2;
        this.E = j3;
        this.F = d8cVar;
        this.G = a8cVar;
    }

    public final ql8 a(d8c d8cVar) {
        boolean z;
        xxb xxbVar = this.j;
        boolean p = xxbVar.p();
        qfa qfaVar = this.c;
        if (!p && qfaVar.a.b >= xxbVar.o()) {
            z = false;
        } else {
            z = true;
        }
        w2f.p(z);
        return new ql8(this.a, this.b, qfaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, xxbVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, d8cVar, this.G);
    }

    public final ql8 b(int i, int i2, boolean z) {
        boolean z2;
        boolean z3 = false;
        int i3 = this.A;
        if (i3 == 3 && z && i2 == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        xxb xxbVar = this.j;
        boolean p = xxbVar.p();
        qfa qfaVar = this.c;
        if (p || qfaVar.a.b < xxbVar.o()) {
            z3 = true;
        }
        w2f.p(z3);
        return new ql8(this.a, this.b, qfaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, xxbVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, z, i, i2, i3, z2, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final ql8 c(xxb xxbVar, qfa qfaVar, int i) {
        boolean z;
        if (!xxbVar.p() && qfaVar.a.b >= xxbVar.o()) {
            z = false;
        } else {
            z = true;
        }
        w2f.p(z);
        return new ql8(this.a, this.b, qfaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, xxbVar, i, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final ql8 d(a8c a8cVar) {
        boolean z;
        xxb xxbVar = this.j;
        boolean p = xxbVar.p();
        qfa qfaVar = this.c;
        if (!p && qfaVar.a.b >= xxbVar.o()) {
            z = false;
        } else {
            z = true;
        }
        w2f.p(z);
        return new ql8(this.a, this.b, qfaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, xxbVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, a8cVar);
    }

    public final ql8 e(fl8 fl8Var, boolean z, boolean z2) {
        kx6 kx6Var;
        float f;
        float f2;
        n00 n00Var;
        m63 m63Var;
        int i;
        boolean z3;
        kx6 kx6Var2;
        d8c d8cVar;
        int i2;
        boolean a = fl8Var.a(16);
        boolean a2 = fl8Var.a(17);
        qfa qfaVar = this.c;
        qfa a3 = qfaVar.a(a, a2);
        il8 b = this.d.b(a, a2);
        il8 b2 = this.e.b(a, a2);
        boolean z4 = true;
        xxb xxbVar = this.j;
        if (!a2 && a && !xxbVar.p()) {
            int i3 = qfaVar.a.b;
            if (xxbVar.o() != 1) {
                wxb m = xxbVar.m(i3, new wxb(), 0L);
                gs5 p = js5.p();
                int i4 = m.m;
                while (true) {
                    i2 = m.n;
                    if (i4 > i2) {
                        break;
                    }
                    uxb f3 = xxbVar.f(i4, new uxb(), true);
                    f3.c = 0;
                    p.c(f3);
                    i4++;
                }
                m.n = i2 - m.m;
                m.m = 0;
                xxbVar = new vxb(js5.u(m), p.f(), new int[]{0});
            }
        } else if (z || !a2) {
            xxbVar = xxb.a;
        }
        xxb xxbVar2 = xxbVar;
        if (!fl8Var.a(18)) {
            kx6Var = kx6.M;
        } else {
            kx6Var = this.m;
        }
        kx6 kx6Var3 = kx6Var;
        if (!fl8Var.a(22)) {
            f = 1.0f;
            f2 = 1.0f;
        } else {
            f = this.n;
            f2 = this.o;
        }
        if (!fl8Var.a(21)) {
            n00Var = n00.i;
        } else {
            n00Var = this.q;
        }
        n00 n00Var2 = n00Var;
        if (!fl8Var.a(28)) {
            m63Var = m63.d;
        } else {
            m63Var = this.r;
        }
        m63 m63Var2 = m63Var;
        if (!fl8Var.a(23)) {
            i = 0;
            z3 = false;
        } else {
            i = this.t;
            z3 = this.u;
        }
        if (!fl8Var.a(18)) {
            kx6Var2 = kx6.M;
        } else {
            kx6Var2 = this.B;
        }
        kx6 kx6Var4 = kx6Var2;
        if (!z2 && fl8Var.a(30)) {
            d8cVar = this.F;
        } else {
            d8cVar = d8c.b;
        }
        d8c d8cVar2 = d8cVar;
        if (!xxbVar2.p() && a3.a.b >= xxbVar2.o()) {
            z4 = false;
        }
        w2f.p(z4);
        return new ql8(this.a, this.b, a3, b, b2, this.f, this.g, this.h, this.i, this.l, xxbVar2, this.k, kx6Var3, f, f2, n00Var2, this.p, m63Var2, this.s, i, z3, this.v, this.w, this.z, this.A, this.x, this.y, kx6Var4, this.C, this.D, this.E, d8cVar2, this.G);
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
        uxb uxbVar;
        int i4;
        da[] daVarArr;
        Bundle b;
        Bundle bundle3 = new Bundle();
        f84 f84Var = this.a;
        if (f84Var != null) {
            Bundle bundle4 = new Bundle();
            bundle4.putInt(f84.w, f84Var.a);
            bundle4.putLong(f84.x, f84Var.b);
            bundle4.putString(f84.y, f84Var.getMessage());
            bundle4.putBundle(f84.G, f84Var.c);
            Throwable cause = f84Var.getCause();
            if (cause != null) {
                bundle4.putString(f84.E, cause.getClass().getName());
                bundle4.putString(f84.F, cause.getMessage());
            }
            bundle3.putBundle(a0, bundle4);
        }
        int i5 = this.b;
        if (i5 != 0) {
            bundle3.putInt(c0, i5);
        }
        qfa qfaVar = this.c;
        if (i < 3 || !qfaVar.equals(qfa.l)) {
            bundle3.putBundle(b0, qfaVar.b(i));
        }
        il8 il8Var = this.d;
        if (i < 3 || !qfa.k.a(il8Var)) {
            bundle3.putBundle(d0, il8Var.c(i));
        }
        il8 il8Var2 = this.e;
        if (i < 3 || !qfa.k.a(il8Var2)) {
            bundle3.putBundle(e0, il8Var2.c(i));
        }
        int i6 = this.f;
        if (i6 != 0) {
            bundle3.putInt(f0, i6);
        }
        uk8 uk8Var = uk8.d;
        uk8 uk8Var2 = this.g;
        if (!uk8Var2.equals(uk8Var)) {
            Bundle bundle5 = new Bundle();
            bundle5.putFloat(uk8.e, uk8Var2.a);
            bundle5.putFloat(uk8.f, uk8Var2.b);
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
        txb txbVar = xxb.a;
        xxb xxbVar = this.j;
        boolean z3 = false;
        long j4 = 0;
        boolean z4 = true;
        if (!xxbVar.equals(txbVar)) {
            ArrayList arrayList2 = new ArrayList();
            int o = xxbVar.o();
            wxb wxbVar = new wxb();
            int i8 = 0;
            while (i8 < o) {
                wxb m = xxbVar.m(i8, wxbVar, 0L);
                m.getClass();
                Bundle bundle6 = new Bundle();
                if (!cx6.g.equals(m.b)) {
                    bundle6.putBundle(wxb.r, m.b.b(i, z3));
                }
                long j5 = m.d;
                if (j5 != -9223372036854775807L) {
                    bundle6.putLong(wxb.s, j5);
                }
                long j6 = m.e;
                if (j6 != -9223372036854775807L) {
                    bundle6.putLong(wxb.t, j6);
                }
                long j7 = m.f;
                if (j7 != -9223372036854775807L) {
                    bundle6.putLong(wxb.u, j7);
                }
                boolean z5 = m.g;
                if (z5) {
                    bundle6.putBoolean(wxb.v, z5);
                }
                boolean z6 = m.h;
                if (z6) {
                    bundle6.putBoolean(wxb.w, z6);
                }
                ww6 ww6Var = m.i;
                if (ww6Var != null) {
                    bundle6.putBundle(wxb.x, ww6Var.b());
                }
                boolean z7 = m.j;
                if (z7) {
                    bundle6.putBoolean(wxb.y, z7);
                }
                long j8 = m.k;
                if (j8 != 0) {
                    bundle6.putLong(wxb.z, j8);
                }
                long j9 = m.l;
                if (j9 != -9223372036854775807L) {
                    bundle6.putLong(wxb.A, j9);
                }
                int i9 = m.m;
                if (i9 != 0) {
                    bundle6.putInt(wxb.B, i9);
                }
                int i10 = m.n;
                if (i10 != 0) {
                    bundle6.putInt(wxb.C, i10);
                }
                long j10 = m.o;
                if (j10 != 0) {
                    bundle6.putLong(wxb.D, j10);
                }
                Object obj = m.a;
                if (obj instanceof String) {
                    bundle6.putString(wxb.E, (String) obj);
                }
                arrayList2.add(bundle6);
                i8++;
                z3 = false;
            }
            ArrayList arrayList3 = new ArrayList();
            int h = xxbVar.h();
            uxb uxbVar2 = new uxb();
            int i11 = 0;
            while (i11 < h) {
                uxb f = xxbVar.f(i11, uxbVar2, z4);
                f.getClass();
                Bundle bundle7 = new Bundle();
                int i12 = f.c;
                if (i12 != 0) {
                    bundle7.putInt(uxb.g, i12);
                }
                long j11 = j4;
                long j12 = f.d;
                if (j12 != -9223372036854775807L) {
                    bundle7.putLong(uxb.h, j12);
                }
                long j13 = f.e;
                if (j13 != j11) {
                    bundle7.putLong(uxb.i, j13);
                }
                boolean z8 = f.f;
                if (z8) {
                    bundle7.putBoolean(uxb.j, z8);
                }
                ea eaVar = ea.c;
                if (!eaVar.equals(eaVar)) {
                    String str = uxb.k;
                    Bundle bundle8 = new Bundle();
                    ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>();
                    ca[] caVarArr = eaVar.b;
                    i3 = h;
                    int length = caVarArr.length;
                    int i13 = 0;
                    while (i13 < length) {
                        int i14 = i13;
                        ca caVar = caVarArr[i14];
                        caVar.getClass();
                        int i15 = length;
                        Bundle bundle9 = new Bundle();
                        uxb uxbVar3 = uxbVar2;
                        Bundle bundle10 = bundle3;
                        ArrayList arrayList5 = arrayList2;
                        bundle9.putLong(ca.h, j11);
                        bundle9.putInt(ca.i, caVar.a);
                        bundle9.putInt(ca.o, -1);
                        bundle9.putParcelableArrayList(ca.j, new ArrayList<>(Arrays.asList(caVar.b)));
                        String str2 = ca.p;
                        ArrayList<? extends Parcelable> arrayList6 = new ArrayList<>();
                        cx6[] cx6VarArr = caVar.c;
                        int i16 = i11;
                        int length2 = cx6VarArr.length;
                        int i17 = 0;
                        while (i17 < length2) {
                            cx6 cx6Var = cx6VarArr[i17];
                            int i18 = i17;
                            if (cx6Var == null) {
                                b = null;
                            } else {
                                b = cx6Var.b(i, true);
                            }
                            arrayList6.add(b);
                            i17 = i18 + 1;
                        }
                        bundle9.putParcelableArrayList(str2, arrayList6);
                        bundle9.putIntArray(ca.k, caVar.d);
                        bundle9.putLongArray(ca.l, caVar.e);
                        bundle9.putLong(ca.m, 0L);
                        bundle9.putBoolean(ca.n, false);
                        bundle9.putStringArrayList(ca.q, new ArrayList<>(Arrays.asList(caVar.f)));
                        String str3 = ca.s;
                        ArrayList<? extends Parcelable> arrayList7 = new ArrayList<>();
                        for (da daVar : caVar.g) {
                            arrayList7.add(null);
                        }
                        bundle9.putParcelableArrayList(str3, arrayList7);
                        bundle9.putBoolean(ca.r, false);
                        arrayList4.add(bundle9);
                        i13 = i14 + 1;
                        length = i15;
                        uxbVar2 = uxbVar3;
                        bundle3 = bundle10;
                        arrayList2 = arrayList5;
                        i11 = i16;
                        j11 = 0;
                    }
                    bundle2 = bundle3;
                    arrayList = arrayList2;
                    uxbVar = uxbVar2;
                    i4 = i11;
                    if (!arrayList4.isEmpty()) {
                        bundle8.putParcelableArrayList(ea.e, arrayList4);
                    }
                    bundle7.putBundle(str, bundle8);
                } else {
                    bundle2 = bundle3;
                    arrayList = arrayList2;
                    i3 = h;
                    uxbVar = uxbVar2;
                    i4 = i11;
                }
                Object obj2 = f.a;
                if (obj2 instanceof String) {
                    bundle7.putString(uxb.l, (String) obj2);
                }
                Object obj3 = f.b;
                if (obj3 instanceof String) {
                    bundle7.putString(uxb.m, (String) obj3);
                }
                arrayList3.add(bundle7);
                i11 = i4 + 1;
                h = i3;
                uxbVar2 = uxbVar;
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
                iArr[0] = xxbVar.a(true);
            } else {
                i2 = 0;
                z = true;
            }
            int i19 = z ? 1 : 0;
            while (i19 < o) {
                iArr[i19] = xxbVar.e(iArr[i19 - 1], i2, z);
                i19++;
                i2 = 0;
                z = true;
            }
            Bundle bundle12 = new Bundle();
            bundle12.putBinder(xxb.b, new d41(arrayList8));
            bundle12.putBinder(xxb.c, new d41(arrayList3));
            bundle12.putIntArray(xxb.d, iArr);
            bundle = bundle11;
            bundle.putBundle(L, bundle12);
        } else {
            bundle = bundle3;
        }
        int i20 = this.k;
        if (i20 != 0) {
            bundle.putInt(n0, i20);
        }
        imc imcVar = imc.d;
        imc imcVar2 = this.l;
        if (!imcVar2.equals(imcVar)) {
            Bundle bundle13 = new Bundle();
            int i21 = imcVar2.a;
            if (i21 != 0) {
                bundle13.putInt(imc.e, i21);
            }
            int i22 = imcVar2.b;
            if (i22 != 0) {
                bundle13.putInt(imc.f, i22);
            }
            float f2 = imcVar2.c;
            if (f2 != 1.0f) {
                bundle13.putFloat(imc.g, f2);
            }
            bundle.putBundle(M, bundle13);
        }
        kx6 kx6Var = kx6.M;
        kx6 kx6Var2 = this.m;
        if (!kx6Var2.equals(kx6Var)) {
            bundle.putBundle(N, kx6Var2.c(i));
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
        n00 n00Var = n00.i;
        n00 n00Var2 = this.q;
        if (!n00Var2.equals(n00Var)) {
            Bundle bundle14 = new Bundle();
            int i24 = n00Var2.a;
            if (i24 != 0) {
                bundle14.putInt(n00.j, i24);
            }
            int i25 = n00Var2.b;
            if (i25 != 0) {
                bundle14.putInt(n00.k, i25);
            }
            int i26 = n00Var2.c;
            if (i26 != 1) {
                bundle14.putInt(n00.l, i26);
            }
            int i27 = n00Var2.d;
            if (i27 != 1) {
                bundle14.putInt(n00.m, i27);
            }
            int i28 = n00Var2.e;
            if (i28 != 0) {
                bundle14.putInt(n00.n, i28);
            }
            boolean z9 = n00Var2.f;
            if (z9) {
                bundle14.putBoolean(n00.o, z9);
            }
            boolean z10 = n00Var2.g;
            if (!z10) {
                bundle14.putBoolean(n00.p, z10);
            }
            bundle.putBundle(Q, bundle14);
        }
        m63 m63Var = m63.d;
        m63 m63Var2 = this.r;
        if (!m63Var2.equals(m63Var)) {
            Bundle bundle15 = new Bundle();
            String str4 = m63.e;
            te9 te9Var = m63Var2.a;
            gs5 p = js5.p();
            for (int i29 = 0; i29 < te9Var.d; i29++) {
                if (((l63) te9Var.get(i29)).d == null) {
                    p.c((l63) te9Var.get(i29));
                }
            }
            te9 f5 = p.f();
            ArrayList<? extends Parcelable> arrayList9 = new ArrayList<>(f5.d);
            hs5 listIterator = f5.listIterator(0);
            while (listIterator.hasNext()) {
                l63 l63Var = (l63) listIterator.next();
                Bundle a = l63Var.a();
                Bitmap bitmap = l63Var.d;
                if (bitmap != null) {
                    a.putParcelable(l63.w, bitmap);
                }
                arrayList9.add(a);
            }
            bundle15.putParcelableArrayList(str4, arrayList9);
            bundle15.putLong(m63.f, m63Var2.b);
            bundle.putBundle(g0, bundle15);
        }
        vg3 vg3Var = vg3.c;
        vg3 vg3Var2 = this.s;
        if (!vg3Var2.equals(vg3Var)) {
            Bundle bundle16 = new Bundle();
            int i30 = vg3Var2.a;
            if (i30 != 0) {
                bundle16.putInt(vg3.d, i30);
            }
            int i31 = vg3Var2.b;
            if (i31 != 0) {
                bundle16.putInt(vg3.e, i31);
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
        kx6 kx6Var3 = kx6.M;
        kx6 kx6Var4 = this.B;
        if (!kx6Var4.equals(kx6Var3)) {
            bundle.putBundle(h0, kx6Var4.c(i));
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
        d8c d8cVar = d8c.b;
        d8c d8cVar2 = this.F;
        if (!d8cVar2.equals(d8cVar)) {
            Bundle bundle17 = new Bundle();
            bundle17.putParcelableArrayList(d8c.c, c41.c(d8cVar2.a, new n41((byte) 20)));
            bundle.putBundle(m0, bundle17);
        }
        a8c a8cVar = a8c.J;
        a8c a8cVar2 = this.G;
        if (!a8cVar2.equals(a8cVar)) {
            bundle.putBundle(l0, a8cVar2.c());
        }
        return bundle;
    }
}
