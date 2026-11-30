package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
public final class uj8 {
    public static final uj8 H;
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
    public final tv6 B;
    public final long C;
    public final long D;
    public final long E;
    public final d6c F;
    public final a6c G;
    public final p64 a;
    public final int b;
    public final wda c;
    public final mj8 d;
    public final mj8 e;
    public final int f;
    public final yi8 g;
    public final int h;
    public final boolean i;
    public final xvb j;
    public final int k;
    public final fkc l;
    public final tv6 m;
    public final float n;
    public final float o;
    public final int p;
    public final nz q;
    public final y43 r;
    public final jf3 s;
    public final int t;
    public final boolean u;
    public final boolean v;
    public final int w;
    public final boolean x;
    public final boolean y;
    public final int z;

    static {
        wda wdaVar = wda.l;
        mj8 mj8Var = wda.k;
        yi8 yi8Var = yi8.d;
        fkc fkcVar = fkc.d;
        tvb tvbVar = xvb.a;
        tv6 tv6Var = tv6.M;
        H = new uj8(null, 0, wdaVar, mj8Var, mj8Var, 0, yi8Var, 0, false, fkcVar, tvbVar, 0, tv6Var, 1.0f, 1.0f, nz.i, 0, y43.d, jf3.c, 0, false, false, 1, 0, 1, false, false, tv6Var, 5000L, 15000L, 3000L, d6c.b, a6c.J);
        String str = egc.a;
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

    public uj8(p64 p64Var, int i, wda wdaVar, mj8 mj8Var, mj8 mj8Var2, int i2, yi8 yi8Var, int i3, boolean z, fkc fkcVar, xvb xvbVar, int i4, tv6 tv6Var, float f, float f2, nz nzVar, int i5, y43 y43Var, jf3 jf3Var, int i6, boolean z2, boolean z3, int i7, int i8, int i9, boolean z4, boolean z5, tv6 tv6Var2, long j, long j2, long j3, d6c d6cVar, a6c a6cVar) {
        this.a = p64Var;
        this.b = i;
        this.c = wdaVar;
        this.d = mj8Var;
        this.e = mj8Var2;
        this.f = i2;
        this.g = yi8Var;
        this.h = i3;
        this.i = z;
        this.l = fkcVar;
        this.j = xvbVar;
        this.k = i4;
        this.m = tv6Var;
        this.n = f;
        this.o = f2;
        this.p = i5;
        this.q = nzVar;
        this.r = y43Var;
        this.s = jf3Var;
        this.t = i6;
        this.u = z2;
        this.v = z3;
        this.w = i7;
        this.z = i8;
        this.A = i9;
        this.x = z4;
        this.y = z5;
        this.B = tv6Var2;
        this.C = j;
        this.D = j2;
        this.E = j3;
        this.F = d6cVar;
        this.G = a6cVar;
    }

    public final uj8 a(d6c d6cVar) {
        boolean z;
        xvb xvbVar = this.j;
        boolean p = xvbVar.p();
        wda wdaVar = this.c;
        if (!p && wdaVar.a.b >= xvbVar.o()) {
            z = false;
        } else {
            z = true;
        }
        u0f.p(z);
        return new uj8(this.a, this.b, wdaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, xvbVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, d6cVar, this.G);
    }

    public final uj8 b(int i, int i2, boolean z) {
        boolean z2;
        boolean z3 = false;
        int i3 = this.A;
        if (i3 == 3 && z && i2 == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        xvb xvbVar = this.j;
        boolean p = xvbVar.p();
        wda wdaVar = this.c;
        if (p || wdaVar.a.b < xvbVar.o()) {
            z3 = true;
        }
        u0f.p(z3);
        return new uj8(this.a, this.b, wdaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, xvbVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, z, i, i2, i3, z2, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final uj8 c(xvb xvbVar, wda wdaVar, int i) {
        boolean z;
        if (!xvbVar.p() && wdaVar.a.b >= xvbVar.o()) {
            z = false;
        } else {
            z = true;
        }
        u0f.p(z);
        return new uj8(this.a, this.b, wdaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, xvbVar, i, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final uj8 d(a6c a6cVar) {
        boolean z;
        xvb xvbVar = this.j;
        boolean p = xvbVar.p();
        wda wdaVar = this.c;
        if (!p && wdaVar.a.b >= xvbVar.o()) {
            z = false;
        } else {
            z = true;
        }
        u0f.p(z);
        return new uj8(this.a, this.b, wdaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, xvbVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, a6cVar);
    }

    public final uj8 e(jj8 jj8Var, boolean z, boolean z2) {
        tv6 tv6Var;
        float f;
        float f2;
        nz nzVar;
        y43 y43Var;
        int i;
        boolean z3;
        tv6 tv6Var2;
        d6c d6cVar;
        int i2;
        boolean a = jj8Var.a(16);
        boolean a2 = jj8Var.a(17);
        wda wdaVar = this.c;
        wda a3 = wdaVar.a(a, a2);
        mj8 b = this.d.b(a, a2);
        mj8 b2 = this.e.b(a, a2);
        boolean z4 = true;
        xvb xvbVar = this.j;
        if (!a2 && a && !xvbVar.p()) {
            int i3 = wdaVar.a.b;
            if (xvbVar.o() != 1) {
                wvb m = xvbVar.m(i3, new wvb(), 0L);
                pq5 p = sq5.p();
                int i4 = m.m;
                while (true) {
                    i2 = m.n;
                    if (i4 > i2) {
                        break;
                    }
                    uvb f3 = xvbVar.f(i4, new uvb(), true);
                    f3.c = 0;
                    p.c(f3);
                    i4++;
                }
                m.n = i2 - m.m;
                m.m = 0;
                xvbVar = new vvb(sq5.u(m), p.f(), new int[]{0});
            }
        } else if (z || !a2) {
            xvbVar = xvb.a;
        }
        xvb xvbVar2 = xvbVar;
        if (!jj8Var.a(18)) {
            tv6Var = tv6.M;
        } else {
            tv6Var = this.m;
        }
        tv6 tv6Var3 = tv6Var;
        if (!jj8Var.a(22)) {
            f = 1.0f;
            f2 = 1.0f;
        } else {
            f = this.n;
            f2 = this.o;
        }
        if (!jj8Var.a(21)) {
            nzVar = nz.i;
        } else {
            nzVar = this.q;
        }
        nz nzVar2 = nzVar;
        if (!jj8Var.a(28)) {
            y43Var = y43.d;
        } else {
            y43Var = this.r;
        }
        y43 y43Var2 = y43Var;
        if (!jj8Var.a(23)) {
            i = 0;
            z3 = false;
        } else {
            i = this.t;
            z3 = this.u;
        }
        if (!jj8Var.a(18)) {
            tv6Var2 = tv6.M;
        } else {
            tv6Var2 = this.B;
        }
        tv6 tv6Var4 = tv6Var2;
        if (!z2 && jj8Var.a(30)) {
            d6cVar = this.F;
        } else {
            d6cVar = d6c.b;
        }
        d6c d6cVar2 = d6cVar;
        if (!xvbVar2.p() && a3.a.b >= xvbVar2.o()) {
            z4 = false;
        }
        u0f.p(z4);
        return new uj8(this.a, this.b, a3, b, b2, this.f, this.g, this.h, this.i, this.l, xvbVar2, this.k, tv6Var3, f, f2, nzVar2, this.p, y43Var2, this.s, i, z3, this.v, this.w, this.z, this.A, this.x, this.y, tv6Var4, this.C, this.D, this.E, d6cVar2, this.G);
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
        uvb uvbVar;
        int i4;
        da[] daVarArr;
        Bundle b;
        Bundle bundle3 = new Bundle();
        p64 p64Var = this.a;
        if (p64Var != null) {
            Bundle bundle4 = new Bundle();
            bundle4.putInt(p64.w, p64Var.a);
            bundle4.putLong(p64.x, p64Var.b);
            bundle4.putString(p64.y, p64Var.getMessage());
            bundle4.putBundle(p64.G, p64Var.c);
            Throwable cause = p64Var.getCause();
            if (cause != null) {
                bundle4.putString(p64.E, cause.getClass().getName());
                bundle4.putString(p64.F, cause.getMessage());
            }
            bundle3.putBundle(a0, bundle4);
        }
        int i5 = this.b;
        if (i5 != 0) {
            bundle3.putInt(c0, i5);
        }
        wda wdaVar = this.c;
        if (i < 3 || !wdaVar.equals(wda.l)) {
            bundle3.putBundle(b0, wdaVar.b(i));
        }
        mj8 mj8Var = this.d;
        if (i < 3 || !wda.k.a(mj8Var)) {
            bundle3.putBundle(d0, mj8Var.c(i));
        }
        mj8 mj8Var2 = this.e;
        if (i < 3 || !wda.k.a(mj8Var2)) {
            bundle3.putBundle(e0, mj8Var2.c(i));
        }
        int i6 = this.f;
        if (i6 != 0) {
            bundle3.putInt(f0, i6);
        }
        yi8 yi8Var = yi8.d;
        yi8 yi8Var2 = this.g;
        if (!yi8Var2.equals(yi8Var)) {
            Bundle bundle5 = new Bundle();
            bundle5.putFloat(yi8.e, yi8Var2.a);
            bundle5.putFloat(yi8.f, yi8Var2.b);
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
        tvb tvbVar = xvb.a;
        xvb xvbVar = this.j;
        boolean z3 = false;
        long j4 = 0;
        boolean z4 = true;
        if (!xvbVar.equals(tvbVar)) {
            ArrayList arrayList2 = new ArrayList();
            int o = xvbVar.o();
            wvb wvbVar = new wvb();
            int i8 = 0;
            while (i8 < o) {
                wvb m = xvbVar.m(i8, wvbVar, 0L);
                m.getClass();
                Bundle bundle6 = new Bundle();
                if (!lv6.g.equals(m.b)) {
                    bundle6.putBundle(wvb.r, m.b.b(i, z3));
                }
                long j5 = m.d;
                if (j5 != -9223372036854775807L) {
                    bundle6.putLong(wvb.s, j5);
                }
                long j6 = m.e;
                if (j6 != -9223372036854775807L) {
                    bundle6.putLong(wvb.t, j6);
                }
                long j7 = m.f;
                if (j7 != -9223372036854775807L) {
                    bundle6.putLong(wvb.u, j7);
                }
                boolean z5 = m.g;
                if (z5) {
                    bundle6.putBoolean(wvb.v, z5);
                }
                boolean z6 = m.h;
                if (z6) {
                    bundle6.putBoolean(wvb.w, z6);
                }
                fv6 fv6Var = m.i;
                if (fv6Var != null) {
                    bundle6.putBundle(wvb.x, fv6Var.b());
                }
                boolean z7 = m.j;
                if (z7) {
                    bundle6.putBoolean(wvb.y, z7);
                }
                long j8 = m.k;
                if (j8 != 0) {
                    bundle6.putLong(wvb.z, j8);
                }
                long j9 = m.l;
                if (j9 != -9223372036854775807L) {
                    bundle6.putLong(wvb.A, j9);
                }
                int i9 = m.m;
                if (i9 != 0) {
                    bundle6.putInt(wvb.B, i9);
                }
                int i10 = m.n;
                if (i10 != 0) {
                    bundle6.putInt(wvb.C, i10);
                }
                long j10 = m.o;
                if (j10 != 0) {
                    bundle6.putLong(wvb.D, j10);
                }
                Object obj = m.a;
                if (obj instanceof String) {
                    bundle6.putString(wvb.E, (String) obj);
                }
                arrayList2.add(bundle6);
                i8++;
                z3 = false;
            }
            ArrayList arrayList3 = new ArrayList();
            int h = xvbVar.h();
            uvb uvbVar2 = new uvb();
            int i11 = 0;
            while (i11 < h) {
                uvb f = xvbVar.f(i11, uvbVar2, z4);
                f.getClass();
                Bundle bundle7 = new Bundle();
                int i12 = f.c;
                if (i12 != 0) {
                    bundle7.putInt(uvb.g, i12);
                }
                long j11 = j4;
                long j12 = f.d;
                if (j12 != -9223372036854775807L) {
                    bundle7.putLong(uvb.h, j12);
                }
                long j13 = f.e;
                if (j13 != j11) {
                    bundle7.putLong(uvb.i, j13);
                }
                boolean z8 = f.f;
                if (z8) {
                    bundle7.putBoolean(uvb.j, z8);
                }
                ea eaVar = ea.c;
                if (!eaVar.equals(eaVar)) {
                    String str = uvb.k;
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
                        uvb uvbVar3 = uvbVar2;
                        Bundle bundle10 = bundle3;
                        ArrayList arrayList5 = arrayList2;
                        bundle9.putLong(ca.h, j11);
                        bundle9.putInt(ca.i, caVar.a);
                        bundle9.putInt(ca.o, -1);
                        bundle9.putParcelableArrayList(ca.j, new ArrayList<>(Arrays.asList(caVar.b)));
                        String str2 = ca.p;
                        ArrayList<? extends Parcelable> arrayList6 = new ArrayList<>();
                        lv6[] lv6VarArr = caVar.c;
                        int i16 = i11;
                        int length2 = lv6VarArr.length;
                        int i17 = 0;
                        while (i17 < length2) {
                            lv6 lv6Var = lv6VarArr[i17];
                            int i18 = i17;
                            if (lv6Var == null) {
                                b = null;
                            } else {
                                b = lv6Var.b(i, true);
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
                        uvbVar2 = uvbVar3;
                        bundle3 = bundle10;
                        arrayList2 = arrayList5;
                        i11 = i16;
                        j11 = 0;
                    }
                    bundle2 = bundle3;
                    arrayList = arrayList2;
                    uvbVar = uvbVar2;
                    i4 = i11;
                    if (!arrayList4.isEmpty()) {
                        bundle8.putParcelableArrayList(ea.e, arrayList4);
                    }
                    bundle7.putBundle(str, bundle8);
                } else {
                    bundle2 = bundle3;
                    arrayList = arrayList2;
                    i3 = h;
                    uvbVar = uvbVar2;
                    i4 = i11;
                }
                Object obj2 = f.a;
                if (obj2 instanceof String) {
                    bundle7.putString(uvb.l, (String) obj2);
                }
                Object obj3 = f.b;
                if (obj3 instanceof String) {
                    bundle7.putString(uvb.m, (String) obj3);
                }
                arrayList3.add(bundle7);
                i11 = i4 + 1;
                h = i3;
                uvbVar2 = uvbVar;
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
                iArr[0] = xvbVar.a(true);
            } else {
                i2 = 0;
                z = true;
            }
            int i19 = z ? 1 : 0;
            while (i19 < o) {
                iArr[i19] = xvbVar.e(iArr[i19 - 1], i2, z);
                i19++;
                i2 = 0;
                z = true;
            }
            Bundle bundle12 = new Bundle();
            bundle12.putBinder(xvb.b, new g31(arrayList8));
            bundle12.putBinder(xvb.c, new g31(arrayList3));
            bundle12.putIntArray(xvb.d, iArr);
            bundle = bundle11;
            bundle.putBundle(L, bundle12);
        } else {
            bundle = bundle3;
        }
        int i20 = this.k;
        if (i20 != 0) {
            bundle.putInt(n0, i20);
        }
        fkc fkcVar = fkc.d;
        fkc fkcVar2 = this.l;
        if (!fkcVar2.equals(fkcVar)) {
            Bundle bundle13 = new Bundle();
            int i21 = fkcVar2.a;
            if (i21 != 0) {
                bundle13.putInt(fkc.e, i21);
            }
            int i22 = fkcVar2.b;
            if (i22 != 0) {
                bundle13.putInt(fkc.f, i22);
            }
            float f2 = fkcVar2.c;
            if (f2 != 1.0f) {
                bundle13.putFloat(fkc.g, f2);
            }
            bundle.putBundle(M, bundle13);
        }
        tv6 tv6Var = tv6.M;
        tv6 tv6Var2 = this.m;
        if (!tv6Var2.equals(tv6Var)) {
            bundle.putBundle(N, tv6Var2.c(i));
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
        nz nzVar = nz.i;
        nz nzVar2 = this.q;
        if (!nzVar2.equals(nzVar)) {
            Bundle bundle14 = new Bundle();
            int i24 = nzVar2.a;
            if (i24 != 0) {
                bundle14.putInt(nz.j, i24);
            }
            int i25 = nzVar2.b;
            if (i25 != 0) {
                bundle14.putInt(nz.k, i25);
            }
            int i26 = nzVar2.c;
            if (i26 != 1) {
                bundle14.putInt(nz.l, i26);
            }
            int i27 = nzVar2.d;
            if (i27 != 1) {
                bundle14.putInt(nz.m, i27);
            }
            int i28 = nzVar2.e;
            if (i28 != 0) {
                bundle14.putInt(nz.n, i28);
            }
            boolean z9 = nzVar2.f;
            if (z9) {
                bundle14.putBoolean(nz.o, z9);
            }
            boolean z10 = nzVar2.g;
            if (!z10) {
                bundle14.putBoolean(nz.p, z10);
            }
            bundle.putBundle(Q, bundle14);
        }
        y43 y43Var = y43.d;
        y43 y43Var2 = this.r;
        if (!y43Var2.equals(y43Var)) {
            Bundle bundle15 = new Bundle();
            String str4 = y43.e;
            yc9 yc9Var = y43Var2.a;
            pq5 p = sq5.p();
            for (int i29 = 0; i29 < yc9Var.d; i29++) {
                if (((x43) yc9Var.get(i29)).d == null) {
                    p.c((x43) yc9Var.get(i29));
                }
            }
            yc9 f5 = p.f();
            ArrayList<? extends Parcelable> arrayList9 = new ArrayList<>(f5.d);
            qq5 listIterator = f5.listIterator(0);
            while (listIterator.hasNext()) {
                x43 x43Var = (x43) listIterator.next();
                Bundle a = x43Var.a();
                Bitmap bitmap = x43Var.d;
                if (bitmap != null) {
                    a.putParcelable(x43.w, bitmap);
                }
                arrayList9.add(a);
            }
            bundle15.putParcelableArrayList(str4, arrayList9);
            bundle15.putLong(y43.f, y43Var2.b);
            bundle.putBundle(g0, bundle15);
        }
        jf3 jf3Var = jf3.c;
        jf3 jf3Var2 = this.s;
        if (!jf3Var2.equals(jf3Var)) {
            Bundle bundle16 = new Bundle();
            int i30 = jf3Var2.a;
            if (i30 != 0) {
                bundle16.putInt(jf3.d, i30);
            }
            int i31 = jf3Var2.b;
            if (i31 != 0) {
                bundle16.putInt(jf3.e, i31);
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
        tv6 tv6Var3 = tv6.M;
        tv6 tv6Var4 = this.B;
        if (!tv6Var4.equals(tv6Var3)) {
            bundle.putBundle(h0, tv6Var4.c(i));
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
        d6c d6cVar = d6c.b;
        d6c d6cVar2 = this.F;
        if (!d6cVar2.equals(d6cVar)) {
            Bundle bundle17 = new Bundle();
            bundle17.putParcelableArrayList(d6c.c, f31.c(d6cVar2.a, new q31((byte) 20)));
            bundle.putBundle(m0, bundle17);
        }
        a6c a6cVar = a6c.J;
        a6c a6cVar2 = this.G;
        if (!a6cVar2.equals(a6cVar)) {
            bundle.putBundle(l0, a6cVar2.c());
        }
        return bundle;
    }
}
