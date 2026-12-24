package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
public final class lx8 {
    public static final lx8 H;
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
    public final a77 B;
    public final long C;
    public final long D;
    public final long E;
    public final cnc F;
    public final anc G;
    public final jd4 a;
    public final int b;
    public final zsa c;
    public final dx8 d;
    public final dx8 e;
    public final int f;
    public final ow8 g;
    public final int h;
    public final boolean i;
    public final wcc j;
    public final int k;
    public final l3d l;
    public final a77 m;
    public final float n;
    public final float o;
    public final int p;
    public final e20 q;
    public final p93 r;
    public final ll3 s;
    public final int t;
    public final boolean u;
    public final boolean v;
    public final int w;
    public final boolean x;
    public final boolean y;
    public final int z;

    static {
        zsa zsaVar = zsa.l;
        dx8 dx8Var = zsa.k;
        ow8 ow8Var = ow8.d;
        l3d l3dVar = l3d.d;
        scc sccVar = wcc.a;
        a77 a77Var = a77.M;
        H = new lx8(null, 0, zsaVar, dx8Var, dx8Var, 0, ow8Var, 0, false, l3dVar, sccVar, 0, a77Var, 1.0f, 1.0f, e20.i, 0, p93.d, ll3.c, 0, false, false, 1, 0, 1, false, false, a77Var, 5000L, 15000L, 3000L, cnc.b, anc.J);
        String str = ayc.a;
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

    public lx8(jd4 jd4Var, int i, zsa zsaVar, dx8 dx8Var, dx8 dx8Var2, int i2, ow8 ow8Var, int i3, boolean z, l3d l3dVar, wcc wccVar, int i4, a77 a77Var, float f, float f2, e20 e20Var, int i5, p93 p93Var, ll3 ll3Var, int i6, boolean z2, boolean z3, int i7, int i8, int i9, boolean z4, boolean z5, a77 a77Var2, long j, long j2, long j3, cnc cncVar, anc ancVar) {
        this.a = jd4Var;
        this.b = i;
        this.c = zsaVar;
        this.d = dx8Var;
        this.e = dx8Var2;
        this.f = i2;
        this.g = ow8Var;
        this.h = i3;
        this.i = z;
        this.l = l3dVar;
        this.j = wccVar;
        this.k = i4;
        this.m = a77Var;
        this.n = f;
        this.o = f2;
        this.p = i5;
        this.q = e20Var;
        this.r = p93Var;
        this.s = ll3Var;
        this.t = i6;
        this.u = z2;
        this.v = z3;
        this.w = i7;
        this.z = i8;
        this.A = i9;
        this.x = z4;
        this.y = z5;
        this.B = a77Var2;
        this.C = j;
        this.D = j2;
        this.E = j3;
        this.F = cncVar;
        this.G = ancVar;
    }

    public final lx8 a(cnc cncVar) {
        boolean z;
        wcc wccVar = this.j;
        boolean p = wccVar.p();
        zsa zsaVar = this.c;
        if (!p && zsaVar.a.b >= wccVar.o()) {
            z = false;
        } else {
            z = true;
        }
        alf.q(z);
        return new lx8(this.a, this.b, zsaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, wccVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, cncVar, this.G);
    }

    public final lx8 b(int i, int i2, boolean z) {
        boolean z2;
        boolean z3 = false;
        int i3 = this.A;
        if (i3 == 3 && z && i2 == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        wcc wccVar = this.j;
        boolean p = wccVar.p();
        zsa zsaVar = this.c;
        if (p || zsaVar.a.b < wccVar.o()) {
            z3 = true;
        }
        alf.q(z3);
        return new lx8(this.a, this.b, zsaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, wccVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, z, i, i2, i3, z2, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final lx8 c(wcc wccVar, zsa zsaVar, int i) {
        boolean z;
        if (!wccVar.p() && zsaVar.a.b >= wccVar.o()) {
            z = false;
        } else {
            z = true;
        }
        alf.q(z);
        return new lx8(this.a, this.b, zsaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, wccVar, i, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final lx8 d(anc ancVar) {
        boolean z;
        wcc wccVar = this.j;
        boolean p = wccVar.p();
        zsa zsaVar = this.c;
        if (!p && zsaVar.a.b >= wccVar.o()) {
            z = false;
        } else {
            z = true;
        }
        alf.q(z);
        return new lx8(this.a, this.b, zsaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, wccVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, ancVar);
    }

    public final lx8 e(ax8 ax8Var, boolean z, boolean z2) {
        a77 a77Var;
        float f;
        float f2;
        e20 e20Var;
        p93 p93Var;
        int i;
        boolean z3;
        a77 a77Var2;
        cnc cncVar;
        int i2;
        boolean a = ax8Var.a(16);
        boolean a2 = ax8Var.a(17);
        zsa zsaVar = this.c;
        zsa a3 = zsaVar.a(a, a2);
        dx8 b = this.d.b(a, a2);
        dx8 b2 = this.e.b(a, a2);
        boolean z4 = true;
        wcc wccVar = this.j;
        if (!a2 && a && !wccVar.p()) {
            int i3 = zsaVar.a.b;
            if (wccVar.o() != 1) {
                vcc m = wccVar.m(i3, new vcc(), 0L);
                z06 p = b16.p();
                int i4 = m.m;
                while (true) {
                    i2 = m.n;
                    if (i4 > i2) {
                        break;
                    }
                    tcc f3 = wccVar.f(i4, new tcc(), true);
                    f3.c = 0;
                    p.c(f3);
                    i4++;
                }
                m.n = i2 - m.m;
                m.m = 0;
                wccVar = new ucc(b16.u(m), p.g(), new int[]{0});
            }
        } else if (z || !a2) {
            wccVar = wcc.a;
        }
        wcc wccVar2 = wccVar;
        if (!ax8Var.a(18)) {
            a77Var = a77.M;
        } else {
            a77Var = this.m;
        }
        a77 a77Var3 = a77Var;
        if (!ax8Var.a(22)) {
            f = 1.0f;
            f2 = 1.0f;
        } else {
            f = this.n;
            f2 = this.o;
        }
        if (!ax8Var.a(21)) {
            e20Var = e20.i;
        } else {
            e20Var = this.q;
        }
        e20 e20Var2 = e20Var;
        if (!ax8Var.a(28)) {
            p93Var = p93.d;
        } else {
            p93Var = this.r;
        }
        p93 p93Var2 = p93Var;
        if (!ax8Var.a(23)) {
            i = 0;
            z3 = false;
        } else {
            i = this.t;
            z3 = this.u;
        }
        if (!ax8Var.a(18)) {
            a77Var2 = a77.M;
        } else {
            a77Var2 = this.B;
        }
        a77 a77Var4 = a77Var2;
        if (!z2 && ax8Var.a(30)) {
            cncVar = this.F;
        } else {
            cncVar = cnc.b;
        }
        cnc cncVar2 = cncVar;
        if (!wccVar2.p() && a3.a.b >= wccVar2.o()) {
            z4 = false;
        }
        alf.q(z4);
        return new lx8(this.a, this.b, a3, b, b2, this.f, this.g, this.h, this.i, this.l, wccVar2, this.k, a77Var3, f, f2, e20Var2, this.p, p93Var2, this.s, i, z3, this.v, this.w, this.z, this.A, this.x, this.y, a77Var4, this.C, this.D, this.E, cncVar2, this.G);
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
        tcc tccVar;
        int i4;
        ga[] gaVarArr;
        Bundle b;
        Bundle bundle3 = new Bundle();
        jd4 jd4Var = this.a;
        if (jd4Var != null) {
            Bundle bundle4 = new Bundle();
            bundle4.putInt(jd4.w, jd4Var.a);
            bundle4.putLong(jd4.x, jd4Var.b);
            bundle4.putString(jd4.y, jd4Var.getMessage());
            bundle4.putBundle(jd4.J, jd4Var.c);
            Throwable cause = jd4Var.getCause();
            if (cause != null) {
                bundle4.putString(jd4.H, cause.getClass().getName());
                bundle4.putString(jd4.I, cause.getMessage());
            }
            bundle3.putBundle(a0, bundle4);
        }
        int i5 = this.b;
        if (i5 != 0) {
            bundle3.putInt(c0, i5);
        }
        zsa zsaVar = this.c;
        if (i < 3 || !zsaVar.equals(zsa.l)) {
            bundle3.putBundle(b0, zsaVar.b(i));
        }
        dx8 dx8Var = this.d;
        if (i < 3 || !zsa.k.a(dx8Var)) {
            bundle3.putBundle(d0, dx8Var.c(i));
        }
        dx8 dx8Var2 = this.e;
        if (i < 3 || !zsa.k.a(dx8Var2)) {
            bundle3.putBundle(e0, dx8Var2.c(i));
        }
        int i6 = this.f;
        if (i6 != 0) {
            bundle3.putInt(f0, i6);
        }
        ow8 ow8Var = ow8.d;
        ow8 ow8Var2 = this.g;
        if (!ow8Var2.equals(ow8Var)) {
            Bundle bundle5 = new Bundle();
            bundle5.putFloat(ow8.e, ow8Var2.a);
            bundle5.putFloat(ow8.f, ow8Var2.b);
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
        scc sccVar = wcc.a;
        wcc wccVar = this.j;
        boolean z3 = false;
        long j4 = 0;
        boolean z4 = true;
        if (!wccVar.equals(sccVar)) {
            ArrayList arrayList2 = new ArrayList();
            int o = wccVar.o();
            vcc vccVar = new vcc();
            int i8 = 0;
            while (i8 < o) {
                vcc m = wccVar.m(i8, vccVar, 0L);
                m.getClass();
                Bundle bundle6 = new Bundle();
                if (!s67.g.equals(m.b)) {
                    bundle6.putBundle(vcc.r, m.b.b(i, z3));
                }
                long j5 = m.d;
                if (j5 != -9223372036854775807L) {
                    bundle6.putLong(vcc.s, j5);
                }
                long j6 = m.e;
                if (j6 != -9223372036854775807L) {
                    bundle6.putLong(vcc.t, j6);
                }
                long j7 = m.f;
                if (j7 != -9223372036854775807L) {
                    bundle6.putLong(vcc.u, j7);
                }
                boolean z5 = m.g;
                if (z5) {
                    bundle6.putBoolean(vcc.v, z5);
                }
                boolean z6 = m.h;
                if (z6) {
                    bundle6.putBoolean(vcc.w, z6);
                }
                m67 m67Var = m.i;
                if (m67Var != null) {
                    bundle6.putBundle(vcc.x, m67Var.b());
                }
                boolean z7 = m.j;
                if (z7) {
                    bundle6.putBoolean(vcc.y, z7);
                }
                long j8 = m.k;
                if (j8 != 0) {
                    bundle6.putLong(vcc.z, j8);
                }
                long j9 = m.l;
                if (j9 != -9223372036854775807L) {
                    bundle6.putLong(vcc.A, j9);
                }
                int i9 = m.m;
                if (i9 != 0) {
                    bundle6.putInt(vcc.B, i9);
                }
                int i10 = m.n;
                if (i10 != 0) {
                    bundle6.putInt(vcc.C, i10);
                }
                long j10 = m.o;
                if (j10 != 0) {
                    bundle6.putLong(vcc.D, j10);
                }
                Object obj = m.a;
                if (obj instanceof String) {
                    bundle6.putString(vcc.E, (String) obj);
                }
                arrayList2.add(bundle6);
                i8++;
                z3 = false;
            }
            ArrayList arrayList3 = new ArrayList();
            int h = wccVar.h();
            tcc tccVar2 = new tcc();
            int i11 = 0;
            while (i11 < h) {
                tcc f = wccVar.f(i11, tccVar2, z4);
                f.getClass();
                Bundle bundle7 = new Bundle();
                int i12 = f.c;
                if (i12 != 0) {
                    bundle7.putInt(tcc.g, i12);
                }
                long j11 = j4;
                long j12 = f.d;
                if (j12 != -9223372036854775807L) {
                    bundle7.putLong(tcc.h, j12);
                }
                long j13 = f.e;
                if (j13 != j11) {
                    bundle7.putLong(tcc.i, j13);
                }
                boolean z8 = f.f;
                if (z8) {
                    bundle7.putBoolean(tcc.j, z8);
                }
                ha haVar = ha.c;
                if (!haVar.equals(haVar)) {
                    String str = tcc.k;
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
                        tcc tccVar3 = tccVar2;
                        Bundle bundle10 = bundle3;
                        ArrayList arrayList5 = arrayList2;
                        bundle9.putLong(fa.h, j11);
                        bundle9.putInt(fa.i, faVar.a);
                        bundle9.putInt(fa.o, -1);
                        bundle9.putParcelableArrayList(fa.j, new ArrayList<>(Arrays.asList(faVar.b)));
                        String str2 = fa.p;
                        ArrayList<? extends Parcelable> arrayList6 = new ArrayList<>();
                        s67[] s67VarArr = faVar.c;
                        int i16 = i11;
                        int length2 = s67VarArr.length;
                        int i17 = 0;
                        while (i17 < length2) {
                            s67 s67Var = s67VarArr[i17];
                            int i18 = i17;
                            if (s67Var == null) {
                                b = null;
                            } else {
                                b = s67Var.b(i, true);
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
                        tccVar2 = tccVar3;
                        bundle3 = bundle10;
                        arrayList2 = arrayList5;
                        i11 = i16;
                        j11 = 0;
                    }
                    bundle2 = bundle3;
                    arrayList = arrayList2;
                    tccVar = tccVar2;
                    i4 = i11;
                    if (!arrayList4.isEmpty()) {
                        bundle8.putParcelableArrayList(ha.e, arrayList4);
                    }
                    bundle7.putBundle(str, bundle8);
                } else {
                    bundle2 = bundle3;
                    arrayList = arrayList2;
                    i3 = h;
                    tccVar = tccVar2;
                    i4 = i11;
                }
                Object obj2 = f.a;
                if (obj2 instanceof String) {
                    bundle7.putString(tcc.l, (String) obj2);
                }
                Object obj3 = f.b;
                if (obj3 instanceof String) {
                    bundle7.putString(tcc.m, (String) obj3);
                }
                arrayList3.add(bundle7);
                i11 = i4 + 1;
                h = i3;
                tccVar2 = tccVar;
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
                iArr[0] = wccVar.a(true);
            } else {
                i2 = 0;
                z = true;
            }
            int i19 = z ? 1 : 0;
            while (i19 < o) {
                iArr[i19] = wccVar.e(iArr[i19 - 1], i2, z);
                i19++;
                i2 = 0;
                z = true;
            }
            Bundle bundle12 = new Bundle();
            bundle12.putBinder(wcc.b, new f61(arrayList8));
            bundle12.putBinder(wcc.c, new f61(arrayList3));
            bundle12.putIntArray(wcc.d, iArr);
            bundle = bundle11;
            bundle.putBundle(L, bundle12);
        } else {
            bundle = bundle3;
        }
        int i20 = this.k;
        if (i20 != 0) {
            bundle.putInt(n0, i20);
        }
        l3d l3dVar = l3d.d;
        l3d l3dVar2 = this.l;
        if (!l3dVar2.equals(l3dVar)) {
            Bundle bundle13 = new Bundle();
            int i21 = l3dVar2.a;
            if (i21 != 0) {
                bundle13.putInt(l3d.e, i21);
            }
            int i22 = l3dVar2.b;
            if (i22 != 0) {
                bundle13.putInt(l3d.f, i22);
            }
            float f2 = l3dVar2.c;
            if (f2 != 1.0f) {
                bundle13.putFloat(l3d.g, f2);
            }
            bundle.putBundle(M, bundle13);
        }
        a77 a77Var = a77.M;
        a77 a77Var2 = this.m;
        if (!a77Var2.equals(a77Var)) {
            bundle.putBundle(N, a77Var2.c(i));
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
        e20 e20Var = e20.i;
        e20 e20Var2 = this.q;
        if (!e20Var2.equals(e20Var)) {
            Bundle bundle14 = new Bundle();
            int i24 = e20Var2.a;
            if (i24 != 0) {
                bundle14.putInt(e20.j, i24);
            }
            int i25 = e20Var2.b;
            if (i25 != 0) {
                bundle14.putInt(e20.k, i25);
            }
            int i26 = e20Var2.c;
            if (i26 != 1) {
                bundle14.putInt(e20.l, i26);
            }
            int i27 = e20Var2.d;
            if (i27 != 1) {
                bundle14.putInt(e20.m, i27);
            }
            int i28 = e20Var2.e;
            if (i28 != 0) {
                bundle14.putInt(e20.n, i28);
            }
            boolean z9 = e20Var2.f;
            if (z9) {
                bundle14.putBoolean(e20.o, z9);
            }
            boolean z10 = e20Var2.g;
            if (!z10) {
                bundle14.putBoolean(e20.p, z10);
            }
            bundle.putBundle(Q, bundle14);
        }
        p93 p93Var = p93.d;
        p93 p93Var2 = this.r;
        if (!p93Var2.equals(p93Var)) {
            Bundle bundle15 = new Bundle();
            String str4 = p93.e;
            zq9 zq9Var = p93Var2.a;
            z06 p = b16.p();
            for (int i29 = 0; i29 < zq9Var.d; i29++) {
                if (((o93) zq9Var.get(i29)).d == null) {
                    p.c((o93) zq9Var.get(i29));
                }
            }
            zq9 g = p.g();
            ArrayList<? extends Parcelable> arrayList9 = new ArrayList<>(g.d);
            bw4 listIterator = g.listIterator(0);
            while (listIterator.hasNext()) {
                o93 o93Var = (o93) listIterator.next();
                Bundle a = o93Var.a();
                Bitmap bitmap = o93Var.d;
                if (bitmap != null) {
                    a.putParcelable(o93.w, bitmap);
                }
                arrayList9.add(a);
            }
            bundle15.putParcelableArrayList(str4, arrayList9);
            bundle15.putLong(p93.f, p93Var2.b);
            bundle.putBundle(g0, bundle15);
        }
        ll3 ll3Var = ll3.c;
        ll3 ll3Var2 = this.s;
        if (!ll3Var2.equals(ll3Var)) {
            Bundle bundle16 = new Bundle();
            int i30 = ll3Var2.a;
            if (i30 != 0) {
                bundle16.putInt(ll3.d, i30);
            }
            int i31 = ll3Var2.b;
            if (i31 != 0) {
                bundle16.putInt(ll3.e, i31);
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
        a77 a77Var3 = a77.M;
        a77 a77Var4 = this.B;
        if (!a77Var4.equals(a77Var3)) {
            bundle.putBundle(h0, a77Var4.c(i));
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
        cnc cncVar = cnc.b;
        cnc cncVar2 = this.F;
        if (!cncVar2.equals(cncVar)) {
            Bundle bundle17 = new Bundle();
            bundle17.putParcelableArrayList(cnc.c, e61.c(cncVar2.a, new p61((byte) 20)));
            bundle.putBundle(m0, bundle17);
        }
        anc ancVar = anc.J;
        anc ancVar2 = this.G;
        if (!ancVar2.equals(ancVar)) {
            bundle.putBundle(l0, ancVar2.c());
        }
        return bundle;
    }
}
