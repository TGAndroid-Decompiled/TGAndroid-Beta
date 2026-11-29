package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
public final class vi8 {
    public static final vi8 H;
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
    public final lv6 B;
    public final long C;
    public final long D;
    public final long E;
    public final g5c F;
    public final d5c G;
    public final i74 a;
    public final int b;
    public final wca c;
    public final ni8 d;
    public final ni8 e;
    public final int f;
    public final zh8 g;
    public final int h;
    public final boolean i;
    public final cvb j;
    public final int k;
    public final ijc l;
    public final lv6 m;
    public final float n;
    public final float o;
    public final int p;
    public final o00 q;
    public final u53 r;
    public final fg3 s;
    public final int t;
    public final boolean u;
    public final boolean v;
    public final int w;
    public final boolean x;
    public final boolean y;
    public final int z;

    static {
        wca wcaVar = wca.l;
        ni8 ni8Var = wca.k;
        zh8 zh8Var = zh8.d;
        ijc ijcVar = ijc.d;
        yub yubVar = cvb.a;
        lv6 lv6Var = lv6.M;
        H = new vi8(null, 0, wcaVar, ni8Var, ni8Var, 0, zh8Var, 0, false, ijcVar, yubVar, 0, lv6Var, 1.0f, 1.0f, o00.i, 0, u53.d, fg3.c, 0, false, false, 1, 0, 1, false, false, lv6Var, 5000L, 15000L, 3000L, g5c.b, d5c.J);
        String str = ifc.a;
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

    public vi8(i74 i74Var, int i, wca wcaVar, ni8 ni8Var, ni8 ni8Var2, int i2, zh8 zh8Var, int i3, boolean z, ijc ijcVar, cvb cvbVar, int i4, lv6 lv6Var, float f, float f2, o00 o00Var, int i5, u53 u53Var, fg3 fg3Var, int i6, boolean z2, boolean z3, int i7, int i8, int i9, boolean z4, boolean z5, lv6 lv6Var2, long j, long j2, long j3, g5c g5cVar, d5c d5cVar) {
        this.a = i74Var;
        this.b = i;
        this.c = wcaVar;
        this.d = ni8Var;
        this.e = ni8Var2;
        this.f = i2;
        this.g = zh8Var;
        this.h = i3;
        this.i = z;
        this.l = ijcVar;
        this.j = cvbVar;
        this.k = i4;
        this.m = lv6Var;
        this.n = f;
        this.o = f2;
        this.p = i5;
        this.q = o00Var;
        this.r = u53Var;
        this.s = fg3Var;
        this.t = i6;
        this.u = z2;
        this.v = z3;
        this.w = i7;
        this.z = i8;
        this.A = i9;
        this.x = z4;
        this.y = z5;
        this.B = lv6Var2;
        this.C = j;
        this.D = j2;
        this.E = j3;
        this.F = g5cVar;
        this.G = d5cVar;
    }

    public final vi8 a(g5c g5cVar) {
        boolean z;
        cvb cvbVar = this.j;
        boolean p = cvbVar.p();
        wca wcaVar = this.c;
        if (!p && wcaVar.a.b >= cvbVar.o()) {
            z = false;
        } else {
            z = true;
        }
        kze.p(z);
        return new vi8(this.a, this.b, wcaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, cvbVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, g5cVar, this.G);
    }

    public final vi8 b(int i, int i2, boolean z) {
        boolean z2;
        boolean z3 = false;
        int i3 = this.A;
        if (i3 == 3 && z && i2 == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        cvb cvbVar = this.j;
        boolean p = cvbVar.p();
        wca wcaVar = this.c;
        if (p || wcaVar.a.b < cvbVar.o()) {
            z3 = true;
        }
        kze.p(z3);
        return new vi8(this.a, this.b, wcaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, cvbVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, z, i, i2, i3, z2, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final vi8 c(cvb cvbVar, wca wcaVar, int i) {
        boolean z;
        if (!cvbVar.p() && wcaVar.a.b >= cvbVar.o()) {
            z = false;
        } else {
            z = true;
        }
        kze.p(z);
        return new vi8(this.a, this.b, wcaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, cvbVar, i, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final vi8 d(d5c d5cVar) {
        boolean z;
        cvb cvbVar = this.j;
        boolean p = cvbVar.p();
        wca wcaVar = this.c;
        if (!p && wcaVar.a.b >= cvbVar.o()) {
            z = false;
        } else {
            z = true;
        }
        kze.p(z);
        return new vi8(this.a, this.b, wcaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, cvbVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, d5cVar);
    }

    public final vi8 e(ki8 ki8Var, boolean z, boolean z2) {
        lv6 lv6Var;
        float f;
        float f2;
        o00 o00Var;
        u53 u53Var;
        int i;
        boolean z3;
        lv6 lv6Var2;
        g5c g5cVar;
        int i2;
        boolean a = ki8Var.a(16);
        boolean a2 = ki8Var.a(17);
        wca wcaVar = this.c;
        wca a3 = wcaVar.a(a, a2);
        ni8 b = this.d.b(a, a2);
        ni8 b2 = this.e.b(a, a2);
        boolean z4 = true;
        cvb cvbVar = this.j;
        if (!a2 && a && !cvbVar.p()) {
            int i3 = wcaVar.a.b;
            if (cvbVar.o() != 1) {
                bvb m = cvbVar.m(i3, new bvb(), 0L);
                hq5 p = kq5.p();
                int i4 = m.m;
                while (true) {
                    i2 = m.n;
                    if (i4 > i2) {
                        break;
                    }
                    zub f3 = cvbVar.f(i4, new zub(), true);
                    f3.c = 0;
                    p.c(f3);
                    i4++;
                }
                m.n = i2 - m.m;
                m.m = 0;
                cvbVar = new avb(kq5.u(m), p.f(), new int[]{0});
            }
        } else if (z || !a2) {
            cvbVar = cvb.a;
        }
        cvb cvbVar2 = cvbVar;
        if (!ki8Var.a(18)) {
            lv6Var = lv6.M;
        } else {
            lv6Var = this.m;
        }
        lv6 lv6Var3 = lv6Var;
        if (!ki8Var.a(22)) {
            f = 1.0f;
            f2 = 1.0f;
        } else {
            f = this.n;
            f2 = this.o;
        }
        if (!ki8Var.a(21)) {
            o00Var = o00.i;
        } else {
            o00Var = this.q;
        }
        o00 o00Var2 = o00Var;
        if (!ki8Var.a(28)) {
            u53Var = u53.d;
        } else {
            u53Var = this.r;
        }
        u53 u53Var2 = u53Var;
        if (!ki8Var.a(23)) {
            i = 0;
            z3 = false;
        } else {
            i = this.t;
            z3 = this.u;
        }
        if (!ki8Var.a(18)) {
            lv6Var2 = lv6.M;
        } else {
            lv6Var2 = this.B;
        }
        lv6 lv6Var4 = lv6Var2;
        if (!z2 && ki8Var.a(30)) {
            g5cVar = this.F;
        } else {
            g5cVar = g5c.b;
        }
        g5c g5cVar2 = g5cVar;
        if (!cvbVar2.p() && a3.a.b >= cvbVar2.o()) {
            z4 = false;
        }
        kze.p(z4);
        return new vi8(this.a, this.b, a3, b, b2, this.f, this.g, this.h, this.i, this.l, cvbVar2, this.k, lv6Var3, f, f2, o00Var2, this.p, u53Var2, this.s, i, z3, this.v, this.w, this.z, this.A, this.x, this.y, lv6Var4, this.C, this.D, this.E, g5cVar2, this.G);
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
        zub zubVar;
        int i4;
        da[] daVarArr;
        Bundle b;
        Bundle bundle3 = new Bundle();
        i74 i74Var = this.a;
        if (i74Var != null) {
            Bundle bundle4 = new Bundle();
            bundle4.putInt(i74.w, i74Var.a);
            bundle4.putLong(i74.x, i74Var.b);
            bundle4.putString(i74.y, i74Var.getMessage());
            bundle4.putBundle(i74.G, i74Var.c);
            Throwable cause = i74Var.getCause();
            if (cause != null) {
                bundle4.putString(i74.E, cause.getClass().getName());
                bundle4.putString(i74.F, cause.getMessage());
            }
            bundle3.putBundle(a0, bundle4);
        }
        int i5 = this.b;
        if (i5 != 0) {
            bundle3.putInt(c0, i5);
        }
        wca wcaVar = this.c;
        if (i < 3 || !wcaVar.equals(wca.l)) {
            bundle3.putBundle(b0, wcaVar.b(i));
        }
        ni8 ni8Var = this.d;
        if (i < 3 || !wca.k.a(ni8Var)) {
            bundle3.putBundle(d0, ni8Var.c(i));
        }
        ni8 ni8Var2 = this.e;
        if (i < 3 || !wca.k.a(ni8Var2)) {
            bundle3.putBundle(e0, ni8Var2.c(i));
        }
        int i6 = this.f;
        if (i6 != 0) {
            bundle3.putInt(f0, i6);
        }
        zh8 zh8Var = zh8.d;
        zh8 zh8Var2 = this.g;
        if (!zh8Var2.equals(zh8Var)) {
            Bundle bundle5 = new Bundle();
            bundle5.putFloat(zh8.e, zh8Var2.a);
            bundle5.putFloat(zh8.f, zh8Var2.b);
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
        yub yubVar = cvb.a;
        cvb cvbVar = this.j;
        boolean z3 = false;
        long j4 = 0;
        boolean z4 = true;
        if (!cvbVar.equals(yubVar)) {
            ArrayList arrayList2 = new ArrayList();
            int o = cvbVar.o();
            bvb bvbVar = new bvb();
            int i8 = 0;
            while (i8 < o) {
                bvb m = cvbVar.m(i8, bvbVar, 0L);
                m.getClass();
                Bundle bundle6 = new Bundle();
                if (!dv6.g.equals(m.b)) {
                    bundle6.putBundle(bvb.r, m.b.b(i, z3));
                }
                long j5 = m.d;
                if (j5 != -9223372036854775807L) {
                    bundle6.putLong(bvb.s, j5);
                }
                long j6 = m.e;
                if (j6 != -9223372036854775807L) {
                    bundle6.putLong(bvb.t, j6);
                }
                long j7 = m.f;
                if (j7 != -9223372036854775807L) {
                    bundle6.putLong(bvb.u, j7);
                }
                boolean z5 = m.g;
                if (z5) {
                    bundle6.putBoolean(bvb.v, z5);
                }
                boolean z6 = m.h;
                if (z6) {
                    bundle6.putBoolean(bvb.w, z6);
                }
                xu6 xu6Var = m.i;
                if (xu6Var != null) {
                    bundle6.putBundle(bvb.x, xu6Var.b());
                }
                boolean z7 = m.j;
                if (z7) {
                    bundle6.putBoolean(bvb.y, z7);
                }
                long j8 = m.k;
                if (j8 != 0) {
                    bundle6.putLong(bvb.z, j8);
                }
                long j9 = m.l;
                if (j9 != -9223372036854775807L) {
                    bundle6.putLong(bvb.A, j9);
                }
                int i9 = m.m;
                if (i9 != 0) {
                    bundle6.putInt(bvb.B, i9);
                }
                int i10 = m.n;
                if (i10 != 0) {
                    bundle6.putInt(bvb.C, i10);
                }
                long j10 = m.o;
                if (j10 != 0) {
                    bundle6.putLong(bvb.D, j10);
                }
                Object obj = m.a;
                if (obj instanceof String) {
                    bundle6.putString(bvb.E, (String) obj);
                }
                arrayList2.add(bundle6);
                i8++;
                z3 = false;
            }
            ArrayList arrayList3 = new ArrayList();
            int h = cvbVar.h();
            zub zubVar2 = new zub();
            int i11 = 0;
            while (i11 < h) {
                zub f = cvbVar.f(i11, zubVar2, z4);
                f.getClass();
                Bundle bundle7 = new Bundle();
                int i12 = f.c;
                if (i12 != 0) {
                    bundle7.putInt(zub.g, i12);
                }
                long j11 = j4;
                long j12 = f.d;
                if (j12 != -9223372036854775807L) {
                    bundle7.putLong(zub.h, j12);
                }
                long j13 = f.e;
                if (j13 != j11) {
                    bundle7.putLong(zub.i, j13);
                }
                boolean z8 = f.f;
                if (z8) {
                    bundle7.putBoolean(zub.j, z8);
                }
                ea eaVar = ea.c;
                if (!eaVar.equals(eaVar)) {
                    String str = zub.k;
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
                        zub zubVar3 = zubVar2;
                        Bundle bundle10 = bundle3;
                        ArrayList arrayList5 = arrayList2;
                        bundle9.putLong(ca.h, j11);
                        bundle9.putInt(ca.i, caVar.a);
                        bundle9.putInt(ca.o, -1);
                        bundle9.putParcelableArrayList(ca.j, new ArrayList<>(Arrays.asList(caVar.b)));
                        String str2 = ca.p;
                        ArrayList<? extends Parcelable> arrayList6 = new ArrayList<>();
                        dv6[] dv6VarArr = caVar.c;
                        int i16 = i11;
                        int length2 = dv6VarArr.length;
                        int i17 = 0;
                        while (i17 < length2) {
                            dv6 dv6Var = dv6VarArr[i17];
                            int i18 = i17;
                            if (dv6Var == null) {
                                b = null;
                            } else {
                                b = dv6Var.b(i, true);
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
                        zubVar2 = zubVar3;
                        bundle3 = bundle10;
                        arrayList2 = arrayList5;
                        i11 = i16;
                        j11 = 0;
                    }
                    bundle2 = bundle3;
                    arrayList = arrayList2;
                    zubVar = zubVar2;
                    i4 = i11;
                    if (!arrayList4.isEmpty()) {
                        bundle8.putParcelableArrayList(ea.e, arrayList4);
                    }
                    bundle7.putBundle(str, bundle8);
                } else {
                    bundle2 = bundle3;
                    arrayList = arrayList2;
                    i3 = h;
                    zubVar = zubVar2;
                    i4 = i11;
                }
                Object obj2 = f.a;
                if (obj2 instanceof String) {
                    bundle7.putString(zub.l, (String) obj2);
                }
                Object obj3 = f.b;
                if (obj3 instanceof String) {
                    bundle7.putString(zub.m, (String) obj3);
                }
                arrayList3.add(bundle7);
                i11 = i4 + 1;
                h = i3;
                zubVar2 = zubVar;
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
                iArr[0] = cvbVar.a(true);
            } else {
                i2 = 0;
                z = true;
            }
            int i19 = z ? 1 : 0;
            while (i19 < o) {
                iArr[i19] = cvbVar.e(iArr[i19 - 1], i2, z);
                i19++;
                i2 = 0;
                z = true;
            }
            Bundle bundle12 = new Bundle();
            bundle12.putBinder(cvb.b, new f41(arrayList8));
            bundle12.putBinder(cvb.c, new f41(arrayList3));
            bundle12.putIntArray(cvb.d, iArr);
            bundle = bundle11;
            bundle.putBundle(L, bundle12);
        } else {
            bundle = bundle3;
        }
        int i20 = this.k;
        if (i20 != 0) {
            bundle.putInt(n0, i20);
        }
        ijc ijcVar = ijc.d;
        ijc ijcVar2 = this.l;
        if (!ijcVar2.equals(ijcVar)) {
            Bundle bundle13 = new Bundle();
            int i21 = ijcVar2.a;
            if (i21 != 0) {
                bundle13.putInt(ijc.e, i21);
            }
            int i22 = ijcVar2.b;
            if (i22 != 0) {
                bundle13.putInt(ijc.f, i22);
            }
            float f2 = ijcVar2.c;
            if (f2 != 1.0f) {
                bundle13.putFloat(ijc.g, f2);
            }
            bundle.putBundle(M, bundle13);
        }
        lv6 lv6Var = lv6.M;
        lv6 lv6Var2 = this.m;
        if (!lv6Var2.equals(lv6Var)) {
            bundle.putBundle(N, lv6Var2.c(i));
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
        o00 o00Var = o00.i;
        o00 o00Var2 = this.q;
        if (!o00Var2.equals(o00Var)) {
            Bundle bundle14 = new Bundle();
            int i24 = o00Var2.a;
            if (i24 != 0) {
                bundle14.putInt(o00.j, i24);
            }
            int i25 = o00Var2.b;
            if (i25 != 0) {
                bundle14.putInt(o00.k, i25);
            }
            int i26 = o00Var2.c;
            if (i26 != 1) {
                bundle14.putInt(o00.l, i26);
            }
            int i27 = o00Var2.d;
            if (i27 != 1) {
                bundle14.putInt(o00.m, i27);
            }
            int i28 = o00Var2.e;
            if (i28 != 0) {
                bundle14.putInt(o00.n, i28);
            }
            boolean z9 = o00Var2.f;
            if (z9) {
                bundle14.putBoolean(o00.o, z9);
            }
            boolean z10 = o00Var2.g;
            if (!z10) {
                bundle14.putBoolean(o00.p, z10);
            }
            bundle.putBundle(Q, bundle14);
        }
        u53 u53Var = u53.d;
        u53 u53Var2 = this.r;
        if (!u53Var2.equals(u53Var)) {
            Bundle bundle15 = new Bundle();
            String str4 = u53.e;
            bc9 bc9Var = u53Var2.a;
            hq5 p = kq5.p();
            for (int i29 = 0; i29 < bc9Var.d; i29++) {
                if (((t53) bc9Var.get(i29)).d == null) {
                    p.c((t53) bc9Var.get(i29));
                }
            }
            bc9 f5 = p.f();
            ArrayList<? extends Parcelable> arrayList9 = new ArrayList<>(f5.d);
            iq5 listIterator = f5.listIterator(0);
            while (listIterator.hasNext()) {
                t53 t53Var = (t53) listIterator.next();
                Bundle a = t53Var.a();
                Bitmap bitmap = t53Var.d;
                if (bitmap != null) {
                    a.putParcelable(t53.w, bitmap);
                }
                arrayList9.add(a);
            }
            bundle15.putParcelableArrayList(str4, arrayList9);
            bundle15.putLong(u53.f, u53Var2.b);
            bundle.putBundle(g0, bundle15);
        }
        fg3 fg3Var = fg3.c;
        fg3 fg3Var2 = this.s;
        if (!fg3Var2.equals(fg3Var)) {
            Bundle bundle16 = new Bundle();
            int i30 = fg3Var2.a;
            if (i30 != 0) {
                bundle16.putInt(fg3.d, i30);
            }
            int i31 = fg3Var2.b;
            if (i31 != 0) {
                bundle16.putInt(fg3.e, i31);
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
        lv6 lv6Var3 = lv6.M;
        lv6 lv6Var4 = this.B;
        if (!lv6Var4.equals(lv6Var3)) {
            bundle.putBundle(h0, lv6Var4.c(i));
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
        g5c g5cVar = g5c.b;
        g5c g5cVar2 = this.F;
        if (!g5cVar2.equals(g5cVar)) {
            Bundle bundle17 = new Bundle();
            bundle17.putParcelableArrayList(g5c.c, e41.c(g5cVar2.a, new p41((byte) 20)));
            bundle.putBundle(m0, bundle17);
        }
        d5c d5cVar = d5c.J;
        d5c d5cVar2 = this.G;
        if (!d5cVar2.equals(d5cVar)) {
            bundle.putBundle(l0, d5cVar2.c());
        }
        return bundle;
    }
}
