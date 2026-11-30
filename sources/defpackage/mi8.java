package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
public final class mi8 {
    public static final mi8 H;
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
    public final ru6 B;
    public final long C;
    public final long D;
    public final long E;
    public final w4c F;
    public final t4c G;
    public final n64 a;
    public final int b;
    public final qca c;
    public final ei8 d;
    public final ei8 e;
    public final int f;
    public final qh8 g;
    public final int h;
    public final boolean i;
    public final qub j;
    public final int k;
    public final xic l;
    public final ru6 m;
    public final float n;
    public final float o;
    public final int p;
    public final nz q;
    public final w43 r;
    public final gf3 s;
    public final int t;
    public final boolean u;
    public final boolean v;
    public final int w;
    public final boolean x;
    public final boolean y;
    public final int z;

    static {
        qca qcaVar = qca.l;
        ei8 ei8Var = qca.k;
        qh8 qh8Var = qh8.d;
        xic xicVar = xic.d;
        mub mubVar = qub.a;
        ru6 ru6Var = ru6.M;
        H = new mi8(null, 0, qcaVar, ei8Var, ei8Var, 0, qh8Var, 0, false, xicVar, mubVar, 0, ru6Var, 1.0f, 1.0f, nz.i, 0, w43.d, gf3.c, 0, false, false, 1, 0, 1, false, false, ru6Var, 5000L, 15000L, 3000L, w4c.b, t4c.J);
        String str = xec.a;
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

    public mi8(n64 n64Var, int i, qca qcaVar, ei8 ei8Var, ei8 ei8Var2, int i2, qh8 qh8Var, int i3, boolean z, xic xicVar, qub qubVar, int i4, ru6 ru6Var, float f, float f2, nz nzVar, int i5, w43 w43Var, gf3 gf3Var, int i6, boolean z2, boolean z3, int i7, int i8, int i9, boolean z4, boolean z5, ru6 ru6Var2, long j, long j2, long j3, w4c w4cVar, t4c t4cVar) {
        this.a = n64Var;
        this.b = i;
        this.c = qcaVar;
        this.d = ei8Var;
        this.e = ei8Var2;
        this.f = i2;
        this.g = qh8Var;
        this.h = i3;
        this.i = z;
        this.l = xicVar;
        this.j = qubVar;
        this.k = i4;
        this.m = ru6Var;
        this.n = f;
        this.o = f2;
        this.p = i5;
        this.q = nzVar;
        this.r = w43Var;
        this.s = gf3Var;
        this.t = i6;
        this.u = z2;
        this.v = z3;
        this.w = i7;
        this.z = i8;
        this.A = i9;
        this.x = z4;
        this.y = z5;
        this.B = ru6Var2;
        this.C = j;
        this.D = j2;
        this.E = j3;
        this.F = w4cVar;
        this.G = t4cVar;
    }

    public final mi8 a(w4c w4cVar) {
        boolean z;
        qub qubVar = this.j;
        boolean p = qubVar.p();
        qca qcaVar = this.c;
        if (!p && qcaVar.a.b >= qubVar.o()) {
            z = false;
        } else {
            z = true;
        }
        yye.p(z);
        return new mi8(this.a, this.b, qcaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, qubVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, w4cVar, this.G);
    }

    public final mi8 b(int i, int i2, boolean z) {
        boolean z2;
        boolean z3 = false;
        int i3 = this.A;
        if (i3 == 3 && z && i2 == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        qub qubVar = this.j;
        boolean p = qubVar.p();
        qca qcaVar = this.c;
        if (p || qcaVar.a.b < qubVar.o()) {
            z3 = true;
        }
        yye.p(z3);
        return new mi8(this.a, this.b, qcaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, qubVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, z, i, i2, i3, z2, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final mi8 c(qub qubVar, qca qcaVar, int i) {
        boolean z;
        if (!qubVar.p() && qcaVar.a.b >= qubVar.o()) {
            z = false;
        } else {
            z = true;
        }
        yye.p(z);
        return new mi8(this.a, this.b, qcaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, qubVar, i, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final mi8 d(t4c t4cVar) {
        boolean z;
        qub qubVar = this.j;
        boolean p = qubVar.p();
        qca qcaVar = this.c;
        if (!p && qcaVar.a.b >= qubVar.o()) {
            z = false;
        } else {
            z = true;
        }
        yye.p(z);
        return new mi8(this.a, this.b, qcaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, qubVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, t4cVar);
    }

    public final mi8 e(bi8 bi8Var, boolean z, boolean z2) {
        ru6 ru6Var;
        float f;
        float f2;
        nz nzVar;
        w43 w43Var;
        int i;
        boolean z3;
        ru6 ru6Var2;
        w4c w4cVar;
        int i2;
        boolean a = bi8Var.a(16);
        boolean a2 = bi8Var.a(17);
        qca qcaVar = this.c;
        qca a3 = qcaVar.a(a, a2);
        ei8 b = this.d.b(a, a2);
        ei8 b2 = this.e.b(a, a2);
        boolean z4 = true;
        qub qubVar = this.j;
        if (!a2 && a && !qubVar.p()) {
            int i3 = qcaVar.a.b;
            if (qubVar.o() != 1) {
                pub m = qubVar.m(i3, new pub(), 0L);
                lp5 p = op5.p();
                int i4 = m.m;
                while (true) {
                    i2 = m.n;
                    if (i4 > i2) {
                        break;
                    }
                    nub f3 = qubVar.f(i4, new nub(), true);
                    f3.c = 0;
                    p.c(f3);
                    i4++;
                }
                m.n = i2 - m.m;
                m.m = 0;
                qubVar = new oub(op5.u(m), p.f(), new int[]{0});
            }
        } else if (z || !a2) {
            qubVar = qub.a;
        }
        qub qubVar2 = qubVar;
        if (!bi8Var.a(18)) {
            ru6Var = ru6.M;
        } else {
            ru6Var = this.m;
        }
        ru6 ru6Var3 = ru6Var;
        if (!bi8Var.a(22)) {
            f = 1.0f;
            f2 = 1.0f;
        } else {
            f = this.n;
            f2 = this.o;
        }
        if (!bi8Var.a(21)) {
            nzVar = nz.i;
        } else {
            nzVar = this.q;
        }
        nz nzVar2 = nzVar;
        if (!bi8Var.a(28)) {
            w43Var = w43.d;
        } else {
            w43Var = this.r;
        }
        w43 w43Var2 = w43Var;
        if (!bi8Var.a(23)) {
            i = 0;
            z3 = false;
        } else {
            i = this.t;
            z3 = this.u;
        }
        if (!bi8Var.a(18)) {
            ru6Var2 = ru6.M;
        } else {
            ru6Var2 = this.B;
        }
        ru6 ru6Var4 = ru6Var2;
        if (!z2 && bi8Var.a(30)) {
            w4cVar = this.F;
        } else {
            w4cVar = w4c.b;
        }
        w4c w4cVar2 = w4cVar;
        if (!qubVar2.p() && a3.a.b >= qubVar2.o()) {
            z4 = false;
        }
        yye.p(z4);
        return new mi8(this.a, this.b, a3, b, b2, this.f, this.g, this.h, this.i, this.l, qubVar2, this.k, ru6Var3, f, f2, nzVar2, this.p, w43Var2, this.s, i, z3, this.v, this.w, this.z, this.A, this.x, this.y, ru6Var4, this.C, this.D, this.E, w4cVar2, this.G);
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
        nub nubVar;
        int i4;
        ca[] caVarArr;
        Bundle b;
        Bundle bundle3 = new Bundle();
        n64 n64Var = this.a;
        if (n64Var != null) {
            Bundle bundle4 = new Bundle();
            bundle4.putInt(n64.w, n64Var.a);
            bundle4.putLong(n64.x, n64Var.b);
            bundle4.putString(n64.y, n64Var.getMessage());
            bundle4.putBundle(n64.G, n64Var.c);
            Throwable cause = n64Var.getCause();
            if (cause != null) {
                bundle4.putString(n64.E, cause.getClass().getName());
                bundle4.putString(n64.F, cause.getMessage());
            }
            bundle3.putBundle(a0, bundle4);
        }
        int i5 = this.b;
        if (i5 != 0) {
            bundle3.putInt(c0, i5);
        }
        qca qcaVar = this.c;
        if (i < 3 || !qcaVar.equals(qca.l)) {
            bundle3.putBundle(b0, qcaVar.b(i));
        }
        ei8 ei8Var = this.d;
        if (i < 3 || !qca.k.a(ei8Var)) {
            bundle3.putBundle(d0, ei8Var.c(i));
        }
        ei8 ei8Var2 = this.e;
        if (i < 3 || !qca.k.a(ei8Var2)) {
            bundle3.putBundle(e0, ei8Var2.c(i));
        }
        int i6 = this.f;
        if (i6 != 0) {
            bundle3.putInt(f0, i6);
        }
        qh8 qh8Var = qh8.d;
        qh8 qh8Var2 = this.g;
        if (!qh8Var2.equals(qh8Var)) {
            Bundle bundle5 = new Bundle();
            bundle5.putFloat(qh8.e, qh8Var2.a);
            bundle5.putFloat(qh8.f, qh8Var2.b);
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
        mub mubVar = qub.a;
        qub qubVar = this.j;
        boolean z3 = false;
        long j4 = 0;
        boolean z4 = true;
        if (!qubVar.equals(mubVar)) {
            ArrayList arrayList2 = new ArrayList();
            int o = qubVar.o();
            pub pubVar = new pub();
            int i8 = 0;
            while (i8 < o) {
                pub m = qubVar.m(i8, pubVar, 0L);
                m.getClass();
                Bundle bundle6 = new Bundle();
                if (!ju6.g.equals(m.b)) {
                    bundle6.putBundle(pub.r, m.b.b(i, z3));
                }
                long j5 = m.d;
                if (j5 != -9223372036854775807L) {
                    bundle6.putLong(pub.s, j5);
                }
                long j6 = m.e;
                if (j6 != -9223372036854775807L) {
                    bundle6.putLong(pub.t, j6);
                }
                long j7 = m.f;
                if (j7 != -9223372036854775807L) {
                    bundle6.putLong(pub.u, j7);
                }
                boolean z5 = m.g;
                if (z5) {
                    bundle6.putBoolean(pub.v, z5);
                }
                boolean z6 = m.h;
                if (z6) {
                    bundle6.putBoolean(pub.w, z6);
                }
                du6 du6Var = m.i;
                if (du6Var != null) {
                    bundle6.putBundle(pub.x, du6Var.b());
                }
                boolean z7 = m.j;
                if (z7) {
                    bundle6.putBoolean(pub.y, z7);
                }
                long j8 = m.k;
                if (j8 != 0) {
                    bundle6.putLong(pub.z, j8);
                }
                long j9 = m.l;
                if (j9 != -9223372036854775807L) {
                    bundle6.putLong(pub.A, j9);
                }
                int i9 = m.m;
                if (i9 != 0) {
                    bundle6.putInt(pub.B, i9);
                }
                int i10 = m.n;
                if (i10 != 0) {
                    bundle6.putInt(pub.C, i10);
                }
                long j10 = m.o;
                if (j10 != 0) {
                    bundle6.putLong(pub.D, j10);
                }
                Object obj = m.a;
                if (obj instanceof String) {
                    bundle6.putString(pub.E, (String) obj);
                }
                arrayList2.add(bundle6);
                i8++;
                z3 = false;
            }
            ArrayList arrayList3 = new ArrayList();
            int h = qubVar.h();
            nub nubVar2 = new nub();
            int i11 = 0;
            while (i11 < h) {
                nub f = qubVar.f(i11, nubVar2, z4);
                f.getClass();
                Bundle bundle7 = new Bundle();
                int i12 = f.c;
                if (i12 != 0) {
                    bundle7.putInt(nub.g, i12);
                }
                long j11 = j4;
                long j12 = f.d;
                if (j12 != -9223372036854775807L) {
                    bundle7.putLong(nub.h, j12);
                }
                long j13 = f.e;
                if (j13 != j11) {
                    bundle7.putLong(nub.i, j13);
                }
                boolean z8 = f.f;
                if (z8) {
                    bundle7.putBoolean(nub.j, z8);
                }
                da daVar = da.c;
                if (!daVar.equals(daVar)) {
                    String str = nub.k;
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
                        nub nubVar3 = nubVar2;
                        Bundle bundle10 = bundle3;
                        ArrayList arrayList5 = arrayList2;
                        bundle9.putLong(ba.h, j11);
                        bundle9.putInt(ba.i, baVar.a);
                        bundle9.putInt(ba.o, -1);
                        bundle9.putParcelableArrayList(ba.j, new ArrayList<>(Arrays.asList(baVar.b)));
                        String str2 = ba.p;
                        ArrayList<? extends Parcelable> arrayList6 = new ArrayList<>();
                        ju6[] ju6VarArr = baVar.c;
                        int i16 = i11;
                        int length2 = ju6VarArr.length;
                        int i17 = 0;
                        while (i17 < length2) {
                            ju6 ju6Var = ju6VarArr[i17];
                            int i18 = i17;
                            if (ju6Var == null) {
                                b = null;
                            } else {
                                b = ju6Var.b(i, true);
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
                        nubVar2 = nubVar3;
                        bundle3 = bundle10;
                        arrayList2 = arrayList5;
                        i11 = i16;
                        j11 = 0;
                    }
                    bundle2 = bundle3;
                    arrayList = arrayList2;
                    nubVar = nubVar2;
                    i4 = i11;
                    if (!arrayList4.isEmpty()) {
                        bundle8.putParcelableArrayList(da.e, arrayList4);
                    }
                    bundle7.putBundle(str, bundle8);
                } else {
                    bundle2 = bundle3;
                    arrayList = arrayList2;
                    i3 = h;
                    nubVar = nubVar2;
                    i4 = i11;
                }
                Object obj2 = f.a;
                if (obj2 instanceof String) {
                    bundle7.putString(nub.l, (String) obj2);
                }
                Object obj3 = f.b;
                if (obj3 instanceof String) {
                    bundle7.putString(nub.m, (String) obj3);
                }
                arrayList3.add(bundle7);
                i11 = i4 + 1;
                h = i3;
                nubVar2 = nubVar;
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
                iArr[0] = qubVar.a(true);
            } else {
                i2 = 0;
                z = true;
            }
            int i19 = z ? 1 : 0;
            while (i19 < o) {
                iArr[i19] = qubVar.e(iArr[i19 - 1], i2, z);
                i19++;
                i2 = 0;
                z = true;
            }
            Bundle bundle12 = new Bundle();
            bundle12.putBinder(qub.b, new g31(arrayList8));
            bundle12.putBinder(qub.c, new g31(arrayList3));
            bundle12.putIntArray(qub.d, iArr);
            bundle = bundle11;
            bundle.putBundle(L, bundle12);
        } else {
            bundle = bundle3;
        }
        int i20 = this.k;
        if (i20 != 0) {
            bundle.putInt(n0, i20);
        }
        xic xicVar = xic.d;
        xic xicVar2 = this.l;
        if (!xicVar2.equals(xicVar)) {
            Bundle bundle13 = new Bundle();
            int i21 = xicVar2.a;
            if (i21 != 0) {
                bundle13.putInt(xic.e, i21);
            }
            int i22 = xicVar2.b;
            if (i22 != 0) {
                bundle13.putInt(xic.f, i22);
            }
            float f2 = xicVar2.c;
            if (f2 != 1.0f) {
                bundle13.putFloat(xic.g, f2);
            }
            bundle.putBundle(M, bundle13);
        }
        ru6 ru6Var = ru6.M;
        ru6 ru6Var2 = this.m;
        if (!ru6Var2.equals(ru6Var)) {
            bundle.putBundle(N, ru6Var2.c(i));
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
        w43 w43Var = w43.d;
        w43 w43Var2 = this.r;
        if (!w43Var2.equals(w43Var)) {
            Bundle bundle15 = new Bundle();
            String str4 = w43.e;
            rb9 rb9Var = w43Var2.a;
            lp5 p = op5.p();
            for (int i29 = 0; i29 < rb9Var.d; i29++) {
                if (((v43) rb9Var.get(i29)).d == null) {
                    p.c((v43) rb9Var.get(i29));
                }
            }
            rb9 f5 = p.f();
            ArrayList<? extends Parcelable> arrayList9 = new ArrayList<>(f5.d);
            mp5 listIterator = f5.listIterator(0);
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
        gf3 gf3Var = gf3.c;
        gf3 gf3Var2 = this.s;
        if (!gf3Var2.equals(gf3Var)) {
            Bundle bundle16 = new Bundle();
            int i30 = gf3Var2.a;
            if (i30 != 0) {
                bundle16.putInt(gf3.d, i30);
            }
            int i31 = gf3Var2.b;
            if (i31 != 0) {
                bundle16.putInt(gf3.e, i31);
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
        ru6 ru6Var3 = ru6.M;
        ru6 ru6Var4 = this.B;
        if (!ru6Var4.equals(ru6Var3)) {
            bundle.putBundle(h0, ru6Var4.c(i));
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
        w4c w4cVar = w4c.b;
        w4c w4cVar2 = this.F;
        if (!w4cVar2.equals(w4cVar)) {
            Bundle bundle17 = new Bundle();
            bundle17.putParcelableArrayList(w4c.c, f31.c(w4cVar2.a, new q31((byte) 20)));
            bundle.putBundle(m0, bundle17);
        }
        t4c t4cVar = t4c.J;
        t4c t4cVar2 = this.G;
        if (!t4cVar2.equals(t4cVar)) {
            bundle.putBundle(l0, t4cVar2.c());
        }
        return bundle;
    }
}
