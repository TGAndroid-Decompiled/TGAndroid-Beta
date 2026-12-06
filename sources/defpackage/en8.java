package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
public final class en8 {
    public static final en8 H;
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
    public final by6 B;
    public final long C;
    public final long D;
    public final long E;
    public final x9c F;
    public final u9c G;
    public final j84 a;
    public final int b;
    public final iha c;
    public final wm8 d;
    public final wm8 e;
    public final int f;
    public final im8 g;
    public final int h;
    public final boolean i;
    public final uzb j;
    public final int k;
    public final foc l;
    public final by6 m;
    public final float n;
    public final float o;
    public final int p;
    public final t00 q;
    public final q63 r;
    public final bh3 s;
    public final int t;
    public final boolean u;
    public final boolean v;
    public final int w;
    public final boolean x;
    public final boolean y;
    public final int z;

    static {
        iha ihaVar = iha.l;
        wm8 wm8Var = iha.k;
        im8 im8Var = im8.d;
        foc focVar = foc.d;
        qzb qzbVar = uzb.a;
        by6 by6Var = by6.M;
        H = new en8(null, 0, ihaVar, wm8Var, wm8Var, 0, im8Var, 0, false, focVar, qzbVar, 0, by6Var, 1.0f, 1.0f, t00.i, 0, q63.d, bh3.c, 0, false, false, 1, 0, 1, false, false, by6Var, 5000L, 15000L, 3000L, x9c.b, u9c.J);
        String str = dkc.a;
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

    public en8(j84 j84Var, int i, iha ihaVar, wm8 wm8Var, wm8 wm8Var2, int i2, im8 im8Var, int i3, boolean z, foc focVar, uzb uzbVar, int i4, by6 by6Var, float f, float f2, t00 t00Var, int i5, q63 q63Var, bh3 bh3Var, int i6, boolean z2, boolean z3, int i7, int i8, int i9, boolean z4, boolean z5, by6 by6Var2, long j, long j2, long j3, x9c x9cVar, u9c u9cVar) {
        this.a = j84Var;
        this.b = i;
        this.c = ihaVar;
        this.d = wm8Var;
        this.e = wm8Var2;
        this.f = i2;
        this.g = im8Var;
        this.h = i3;
        this.i = z;
        this.l = focVar;
        this.j = uzbVar;
        this.k = i4;
        this.m = by6Var;
        this.n = f;
        this.o = f2;
        this.p = i5;
        this.q = t00Var;
        this.r = q63Var;
        this.s = bh3Var;
        this.t = i6;
        this.u = z2;
        this.v = z3;
        this.w = i7;
        this.z = i8;
        this.A = i9;
        this.x = z4;
        this.y = z5;
        this.B = by6Var2;
        this.C = j;
        this.D = j2;
        this.E = j3;
        this.F = x9cVar;
        this.G = u9cVar;
    }

    public final en8 a(x9c x9cVar) {
        boolean z;
        uzb uzbVar = this.j;
        boolean p = uzbVar.p();
        iha ihaVar = this.c;
        if (!p && ihaVar.a.b >= uzbVar.o()) {
            z = false;
        } else {
            z = true;
        }
        u4f.p(z);
        return new en8(this.a, this.b, ihaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, uzbVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, x9cVar, this.G);
    }

    public final en8 b(int i, int i2, boolean z) {
        boolean z2;
        boolean z3 = false;
        int i3 = this.A;
        if (i3 == 3 && z && i2 == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        uzb uzbVar = this.j;
        boolean p = uzbVar.p();
        iha ihaVar = this.c;
        if (p || ihaVar.a.b < uzbVar.o()) {
            z3 = true;
        }
        u4f.p(z3);
        return new en8(this.a, this.b, ihaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, uzbVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, z, i, i2, i3, z2, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final en8 c(uzb uzbVar, iha ihaVar, int i) {
        boolean z;
        if (!uzbVar.p() && ihaVar.a.b >= uzbVar.o()) {
            z = false;
        } else {
            z = true;
        }
        u4f.p(z);
        return new en8(this.a, this.b, ihaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, uzbVar, i, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final en8 d(u9c u9cVar) {
        boolean z;
        uzb uzbVar = this.j;
        boolean p = uzbVar.p();
        iha ihaVar = this.c;
        if (!p && ihaVar.a.b >= uzbVar.o()) {
            z = false;
        } else {
            z = true;
        }
        u4f.p(z);
        return new en8(this.a, this.b, ihaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, uzbVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, u9cVar);
    }

    public final en8 e(tm8 tm8Var, boolean z, boolean z2) {
        by6 by6Var;
        float f;
        float f2;
        t00 t00Var;
        q63 q63Var;
        int i;
        boolean z3;
        by6 by6Var2;
        x9c x9cVar;
        int i2;
        boolean a = tm8Var.a(16);
        boolean a2 = tm8Var.a(17);
        iha ihaVar = this.c;
        iha a3 = ihaVar.a(a, a2);
        wm8 b = this.d.b(a, a2);
        wm8 b2 = this.e.b(a, a2);
        boolean z4 = true;
        uzb uzbVar = this.j;
        if (!a2 && a && !uzbVar.p()) {
            int i3 = ihaVar.a.b;
            if (uzbVar.o() != 1) {
                tzb m = uzbVar.m(i3, new tzb(), 0L);
                vs5 p = ys5.p();
                int i4 = m.m;
                while (true) {
                    i2 = m.n;
                    if (i4 > i2) {
                        break;
                    }
                    rzb f3 = uzbVar.f(i4, new rzb(), true);
                    f3.c = 0;
                    p.c(f3);
                    i4++;
                }
                m.n = i2 - m.m;
                m.m = 0;
                uzbVar = new szb(ys5.u(m), p.f(), new int[]{0});
            }
        } else if (z || !a2) {
            uzbVar = uzb.a;
        }
        uzb uzbVar2 = uzbVar;
        if (!tm8Var.a(18)) {
            by6Var = by6.M;
        } else {
            by6Var = this.m;
        }
        by6 by6Var3 = by6Var;
        if (!tm8Var.a(22)) {
            f = 1.0f;
            f2 = 1.0f;
        } else {
            f = this.n;
            f2 = this.o;
        }
        if (!tm8Var.a(21)) {
            t00Var = t00.i;
        } else {
            t00Var = this.q;
        }
        t00 t00Var2 = t00Var;
        if (!tm8Var.a(28)) {
            q63Var = q63.d;
        } else {
            q63Var = this.r;
        }
        q63 q63Var2 = q63Var;
        if (!tm8Var.a(23)) {
            i = 0;
            z3 = false;
        } else {
            i = this.t;
            z3 = this.u;
        }
        if (!tm8Var.a(18)) {
            by6Var2 = by6.M;
        } else {
            by6Var2 = this.B;
        }
        by6 by6Var4 = by6Var2;
        if (!z2 && tm8Var.a(30)) {
            x9cVar = this.F;
        } else {
            x9cVar = x9c.b;
        }
        x9c x9cVar2 = x9cVar;
        if (!uzbVar2.p() && a3.a.b >= uzbVar2.o()) {
            z4 = false;
        }
        u4f.p(z4);
        return new en8(this.a, this.b, a3, b, b2, this.f, this.g, this.h, this.i, this.l, uzbVar2, this.k, by6Var3, f, f2, t00Var2, this.p, q63Var2, this.s, i, z3, this.v, this.w, this.z, this.A, this.x, this.y, by6Var4, this.C, this.D, this.E, x9cVar2, this.G);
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
        rzb rzbVar;
        int i4;
        fa[] faVarArr;
        Bundle b;
        Bundle bundle3 = new Bundle();
        j84 j84Var = this.a;
        if (j84Var != null) {
            Bundle bundle4 = new Bundle();
            bundle4.putInt(j84.w, j84Var.a);
            bundle4.putLong(j84.x, j84Var.b);
            bundle4.putString(j84.y, j84Var.getMessage());
            bundle4.putBundle(j84.G, j84Var.c);
            Throwable cause = j84Var.getCause();
            if (cause != null) {
                bundle4.putString(j84.E, cause.getClass().getName());
                bundle4.putString(j84.F, cause.getMessage());
            }
            bundle3.putBundle(a0, bundle4);
        }
        int i5 = this.b;
        if (i5 != 0) {
            bundle3.putInt(c0, i5);
        }
        iha ihaVar = this.c;
        if (i < 3 || !ihaVar.equals(iha.l)) {
            bundle3.putBundle(b0, ihaVar.b(i));
        }
        wm8 wm8Var = this.d;
        if (i < 3 || !iha.k.a(wm8Var)) {
            bundle3.putBundle(d0, wm8Var.c(i));
        }
        wm8 wm8Var2 = this.e;
        if (i < 3 || !iha.k.a(wm8Var2)) {
            bundle3.putBundle(e0, wm8Var2.c(i));
        }
        int i6 = this.f;
        if (i6 != 0) {
            bundle3.putInt(f0, i6);
        }
        im8 im8Var = im8.d;
        im8 im8Var2 = this.g;
        if (!im8Var2.equals(im8Var)) {
            Bundle bundle5 = new Bundle();
            bundle5.putFloat(im8.e, im8Var2.a);
            bundle5.putFloat(im8.f, im8Var2.b);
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
        qzb qzbVar = uzb.a;
        uzb uzbVar = this.j;
        boolean z3 = false;
        long j4 = 0;
        boolean z4 = true;
        if (!uzbVar.equals(qzbVar)) {
            ArrayList arrayList2 = new ArrayList();
            int o = uzbVar.o();
            tzb tzbVar = new tzb();
            int i8 = 0;
            while (i8 < o) {
                tzb m = uzbVar.m(i8, tzbVar, 0L);
                m.getClass();
                Bundle bundle6 = new Bundle();
                if (!tx6.g.equals(m.b)) {
                    bundle6.putBundle(tzb.r, m.b.b(i, z3));
                }
                long j5 = m.d;
                if (j5 != -9223372036854775807L) {
                    bundle6.putLong(tzb.s, j5);
                }
                long j6 = m.e;
                if (j6 != -9223372036854775807L) {
                    bundle6.putLong(tzb.t, j6);
                }
                long j7 = m.f;
                if (j7 != -9223372036854775807L) {
                    bundle6.putLong(tzb.u, j7);
                }
                boolean z5 = m.g;
                if (z5) {
                    bundle6.putBoolean(tzb.v, z5);
                }
                boolean z6 = m.h;
                if (z6) {
                    bundle6.putBoolean(tzb.w, z6);
                }
                nx6 nx6Var = m.i;
                if (nx6Var != null) {
                    bundle6.putBundle(tzb.x, nx6Var.b());
                }
                boolean z7 = m.j;
                if (z7) {
                    bundle6.putBoolean(tzb.y, z7);
                }
                long j8 = m.k;
                if (j8 != 0) {
                    bundle6.putLong(tzb.z, j8);
                }
                long j9 = m.l;
                if (j9 != -9223372036854775807L) {
                    bundle6.putLong(tzb.A, j9);
                }
                int i9 = m.m;
                if (i9 != 0) {
                    bundle6.putInt(tzb.B, i9);
                }
                int i10 = m.n;
                if (i10 != 0) {
                    bundle6.putInt(tzb.C, i10);
                }
                long j10 = m.o;
                if (j10 != 0) {
                    bundle6.putLong(tzb.D, j10);
                }
                Object obj = m.a;
                if (obj instanceof String) {
                    bundle6.putString(tzb.E, (String) obj);
                }
                arrayList2.add(bundle6);
                i8++;
                z3 = false;
            }
            ArrayList arrayList3 = new ArrayList();
            int h = uzbVar.h();
            rzb rzbVar2 = new rzb();
            int i11 = 0;
            while (i11 < h) {
                rzb f = uzbVar.f(i11, rzbVar2, z4);
                f.getClass();
                Bundle bundle7 = new Bundle();
                int i12 = f.c;
                if (i12 != 0) {
                    bundle7.putInt(rzb.g, i12);
                }
                long j11 = j4;
                long j12 = f.d;
                if (j12 != -9223372036854775807L) {
                    bundle7.putLong(rzb.h, j12);
                }
                long j13 = f.e;
                if (j13 != j11) {
                    bundle7.putLong(rzb.i, j13);
                }
                boolean z8 = f.f;
                if (z8) {
                    bundle7.putBoolean(rzb.j, z8);
                }
                ga gaVar = ga.c;
                if (!gaVar.equals(gaVar)) {
                    String str = rzb.k;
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
                        rzb rzbVar3 = rzbVar2;
                        Bundle bundle10 = bundle3;
                        ArrayList arrayList5 = arrayList2;
                        bundle9.putLong(ea.h, j11);
                        bundle9.putInt(ea.i, eaVar.a);
                        bundle9.putInt(ea.o, -1);
                        bundle9.putParcelableArrayList(ea.j, new ArrayList<>(Arrays.asList(eaVar.b)));
                        String str2 = ea.p;
                        ArrayList<? extends Parcelable> arrayList6 = new ArrayList<>();
                        tx6[] tx6VarArr = eaVar.c;
                        int i16 = i11;
                        int length2 = tx6VarArr.length;
                        int i17 = 0;
                        while (i17 < length2) {
                            tx6 tx6Var = tx6VarArr[i17];
                            int i18 = i17;
                            if (tx6Var == null) {
                                b = null;
                            } else {
                                b = tx6Var.b(i, true);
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
                        rzbVar2 = rzbVar3;
                        bundle3 = bundle10;
                        arrayList2 = arrayList5;
                        i11 = i16;
                        j11 = 0;
                    }
                    bundle2 = bundle3;
                    arrayList = arrayList2;
                    rzbVar = rzbVar2;
                    i4 = i11;
                    if (!arrayList4.isEmpty()) {
                        bundle8.putParcelableArrayList(ga.e, arrayList4);
                    }
                    bundle7.putBundle(str, bundle8);
                } else {
                    bundle2 = bundle3;
                    arrayList = arrayList2;
                    i3 = h;
                    rzbVar = rzbVar2;
                    i4 = i11;
                }
                Object obj2 = f.a;
                if (obj2 instanceof String) {
                    bundle7.putString(rzb.l, (String) obj2);
                }
                Object obj3 = f.b;
                if (obj3 instanceof String) {
                    bundle7.putString(rzb.m, (String) obj3);
                }
                arrayList3.add(bundle7);
                i11 = i4 + 1;
                h = i3;
                rzbVar2 = rzbVar;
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
                iArr[0] = uzbVar.a(true);
            } else {
                i2 = 0;
                z = true;
            }
            int i19 = z ? 1 : 0;
            while (i19 < o) {
                iArr[i19] = uzbVar.e(iArr[i19 - 1], i2, z);
                i19++;
                i2 = 0;
                z = true;
            }
            Bundle bundle12 = new Bundle();
            bundle12.putBinder(uzb.b, new j41(arrayList8));
            bundle12.putBinder(uzb.c, new j41(arrayList3));
            bundle12.putIntArray(uzb.d, iArr);
            bundle = bundle11;
            bundle.putBundle(L, bundle12);
        } else {
            bundle = bundle3;
        }
        int i20 = this.k;
        if (i20 != 0) {
            bundle.putInt(n0, i20);
        }
        foc focVar = foc.d;
        foc focVar2 = this.l;
        if (!focVar2.equals(focVar)) {
            Bundle bundle13 = new Bundle();
            int i21 = focVar2.a;
            if (i21 != 0) {
                bundle13.putInt(foc.e, i21);
            }
            int i22 = focVar2.b;
            if (i22 != 0) {
                bundle13.putInt(foc.f, i22);
            }
            float f2 = focVar2.c;
            if (f2 != 1.0f) {
                bundle13.putFloat(foc.g, f2);
            }
            bundle.putBundle(M, bundle13);
        }
        by6 by6Var = by6.M;
        by6 by6Var2 = this.m;
        if (!by6Var2.equals(by6Var)) {
            bundle.putBundle(N, by6Var2.c(i));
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
        t00 t00Var = t00.i;
        t00 t00Var2 = this.q;
        if (!t00Var2.equals(t00Var)) {
            Bundle bundle14 = new Bundle();
            int i24 = t00Var2.a;
            if (i24 != 0) {
                bundle14.putInt(t00.j, i24);
            }
            int i25 = t00Var2.b;
            if (i25 != 0) {
                bundle14.putInt(t00.k, i25);
            }
            int i26 = t00Var2.c;
            if (i26 != 1) {
                bundle14.putInt(t00.l, i26);
            }
            int i27 = t00Var2.d;
            if (i27 != 1) {
                bundle14.putInt(t00.m, i27);
            }
            int i28 = t00Var2.e;
            if (i28 != 0) {
                bundle14.putInt(t00.n, i28);
            }
            boolean z9 = t00Var2.f;
            if (z9) {
                bundle14.putBoolean(t00.o, z9);
            }
            boolean z10 = t00Var2.g;
            if (!z10) {
                bundle14.putBoolean(t00.p, z10);
            }
            bundle.putBundle(Q, bundle14);
        }
        q63 q63Var = q63.d;
        q63 q63Var2 = this.r;
        if (!q63Var2.equals(q63Var)) {
            Bundle bundle15 = new Bundle();
            String str4 = q63.e;
            ig9 ig9Var = q63Var2.a;
            vs5 p = ys5.p();
            for (int i29 = 0; i29 < ig9Var.d; i29++) {
                if (((p63) ig9Var.get(i29)).d == null) {
                    p.c((p63) ig9Var.get(i29));
                }
            }
            ig9 f5 = p.f();
            ArrayList<? extends Parcelable> arrayList9 = new ArrayList<>(f5.d);
            ws5 listIterator = f5.listIterator(0);
            while (listIterator.hasNext()) {
                p63 p63Var = (p63) listIterator.next();
                Bundle a = p63Var.a();
                Bitmap bitmap = p63Var.d;
                if (bitmap != null) {
                    a.putParcelable(p63.w, bitmap);
                }
                arrayList9.add(a);
            }
            bundle15.putParcelableArrayList(str4, arrayList9);
            bundle15.putLong(q63.f, q63Var2.b);
            bundle.putBundle(g0, bundle15);
        }
        bh3 bh3Var = bh3.c;
        bh3 bh3Var2 = this.s;
        if (!bh3Var2.equals(bh3Var)) {
            Bundle bundle16 = new Bundle();
            int i30 = bh3Var2.a;
            if (i30 != 0) {
                bundle16.putInt(bh3.d, i30);
            }
            int i31 = bh3Var2.b;
            if (i31 != 0) {
                bundle16.putInt(bh3.e, i31);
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
        by6 by6Var3 = by6.M;
        by6 by6Var4 = this.B;
        if (!by6Var4.equals(by6Var3)) {
            bundle.putBundle(h0, by6Var4.c(i));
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
        x9c x9cVar = x9c.b;
        x9c x9cVar2 = this.F;
        if (!x9cVar2.equals(x9cVar)) {
            Bundle bundle17 = new Bundle();
            bundle17.putParcelableArrayList(x9c.c, i41.c(x9cVar2.a, new t41((byte) 20)));
            bundle.putBundle(m0, bundle17);
        }
        u9c u9cVar = u9c.J;
        u9c u9cVar2 = this.G;
        if (!u9cVar2.equals(u9cVar)) {
            bundle.putBundle(l0, u9cVar2.c());
        }
        return bundle;
    }
}
