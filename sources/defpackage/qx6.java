package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.util.Pair;
import android.view.accessibility.CaptioningManager;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;
public final class qx6 {
    public final pp6 a;
    public final Object b;
    public final ax9[] c;
    public boolean d;
    public boolean e;
    public boolean f;
    public rx6 g;
    public final boolean[] h;
    public final boolean[] i;
    public final oi0[] j;
    public final qe3 k;
    public final x37 l;
    public qx6 m;
    public j8f n;
    public mo6 o;
    public long p;

    public qx6(oi0[] oi0VarArr, long j, qe3 qe3Var, oh2 oh2Var, x37 x37Var, rx6 rx6Var, mo6 mo6Var) {
        this.j = oi0VarArr;
        this.p = j;
        this.k = qe3Var;
        this.l = x37Var;
        k37 k37Var = rx6Var.a;
        Object obj = k37Var.a;
        this.b = obj;
        this.g = rx6Var;
        this.n = j8f.d;
        this.o = mo6Var;
        this.c = new ax9[oi0VarArr.length];
        this.h = new boolean[oi0VarArr.length];
        this.i = new boolean[oi0VarArr.length];
        long j2 = rx6Var.b;
        x37Var.getClass();
        int i = bm8.n;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        k37 a = k37Var.a(pair.second);
        w37 w37Var = (w37) x37Var.e.get(obj2);
        w37Var.getClass();
        x37Var.h.add(w37Var);
        v37 v37Var = (v37) x37Var.g.get(w37Var);
        if (v37Var != null) {
            v37Var.a.f(v37Var.b);
        }
        w37Var.c.add(a);
        pp6 c = w37Var.a.c(a, oh2Var, j2);
        x37Var.d.put(c, w37Var);
        x37Var.c();
        this.a = c;
    }

    public final long a(mo6 mo6Var, long j, boolean z, boolean[] zArr) {
        boolean[] zArr2;
        oi0[] oi0VarArr;
        boolean[] zArr3;
        ax9[] ax9VarArr;
        boolean z2;
        r84[] r84VarArr = (r84[]) mo6Var.d;
        int i = 0;
        while (true) {
            int i2 = mo6Var.b;
            zArr2 = this.i;
            boolean z3 = true;
            if (i >= i2) {
                break;
            }
            if (z || !mo6Var.t(this.o, i)) {
                z3 = false;
            }
            zArr2[i] = z3;
            i++;
        }
        int i3 = 0;
        while (true) {
            oi0VarArr = this.j;
            int length = oi0VarArr.length;
            zArr3 = zArr2;
            ax9VarArr = this.c;
            if (i3 >= length) {
                break;
            }
            if (oi0VarArr[i3].b == -2) {
                ax9VarArr[i3] = 0;
            }
            i3++;
            zArr2 = zArr3;
        }
        b();
        this.o = mo6Var;
        c();
        long f = this.a.f(r84VarArr, zArr3, ax9VarArr, zArr, j);
        for (int i4 = 0; i4 < oi0VarArr.length; i4++) {
            if (oi0VarArr[i4].b == -2 && this.o.u(i4)) {
                ax9VarArr[i4] = new Object();
            }
        }
        this.f = false;
        for (int i5 = 0; i5 < ax9VarArr.length; i5++) {
            if (ax9VarArr[i5] != 0) {
                a7i.q(mo6Var.u(i5));
                if (oi0VarArr[i5].b != -2) {
                    this.f = true;
                }
            } else {
                if (r84VarArr[i5] == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                a7i.q(z2);
            }
        }
        return f;
    }

    public final void b() {
        if (this.m == null) {
            int i = 0;
            while (true) {
                mo6 mo6Var = this.o;
                if (i < mo6Var.b) {
                    boolean u = mo6Var.u(i);
                    r84 r84Var = ((r84[]) this.o.d)[i];
                    if (u && r84Var != null) {
                        r84Var.l();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void c() {
        if (this.m == null) {
            int i = 0;
            while (true) {
                mo6 mo6Var = this.o;
                if (i < mo6Var.b) {
                    boolean u = mo6Var.u(i);
                    r84 r84Var = ((r84[]) this.o.d)[i];
                    if (u && r84Var != null) {
                        r84Var.enable();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final long d() {
        long j;
        if (!this.e) {
            return this.g.b;
        }
        if (this.f) {
            j = this.a.v();
        } else {
            j = Long.MIN_VALUE;
        }
        if (j == Long.MIN_VALUE) {
            return this.g.e;
        }
        return j;
    }

    public final long e() {
        return this.g.b + this.p;
    }

    public final void f(float f, zye zyeVar, boolean z) {
        this.e = true;
        this.n = this.a.s();
        mo6 j = j(f, zyeVar, z);
        rx6 rx6Var = this.g;
        long j2 = rx6Var.b;
        long j3 = rx6Var.e;
        if (j3 != -9223372036854775807L && j2 >= j3) {
            j2 = Math.max(0L, j3 - 1);
        }
        long a = a(j, j2, false, new boolean[this.j.length]);
        long j4 = this.p;
        rx6 rx6Var2 = this.g;
        this.p = (rx6Var2.b - a) + j4;
        this.g = rx6Var2.b(a, rx6Var2.c);
    }

    public final boolean g() {
        if (this.e) {
            if (!this.f || this.a.v() == Long.MIN_VALUE) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean h() {
        if (this.e) {
            if (g() || d() - this.g.b >= -9223372036854775807L) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void i() {
        b();
        x37 x37Var = this.l;
        pp6 pp6Var = this.a;
        try {
            IdentityHashMap identityHashMap = x37Var.d;
            w37 w37Var = (w37) identityHashMap.remove(pp6Var);
            w37Var.getClass();
            w37Var.a.o(pp6Var);
            w37Var.c.remove(pp6Var.a);
            if (!identityHashMap.isEmpty()) {
                x37Var.c();
            }
            x37Var.d(w37Var);
        } catch (RuntimeException e) {
            log.e("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    public final mo6 j(float f, zye zyeVar, boolean z) {
        int i;
        int[] iArr;
        Context context;
        String str;
        le3 le3Var;
        q84[] q84VarArr;
        int i2;
        String str2;
        int i3;
        int[] iArr2;
        j8f[] j8fVarArr;
        int[][][] iArr3;
        int[] iArr4;
        int i4;
        r84[] r84VarArr;
        wd9 wd9Var;
        pi0 qaVar;
        wd9 g;
        int i5;
        int[] iArr5;
        long[][] jArr;
        String str3;
        Pair l;
        CaptioningManager captioningManager;
        Locale locale;
        Pair l2;
        int i6;
        boolean z2;
        Context context2;
        int[] iArr6;
        qe3 qe3Var = this.k;
        oi0[] oi0VarArr = this.j;
        j8f j8fVar = this.n;
        qe3Var.getClass();
        int i7 = 1;
        int[] iArr7 = new int[oi0VarArr.length + 1];
        int length = oi0VarArr.length + 1;
        i8f[][] i8fVarArr = new i8f[length];
        int[][][] iArr8 = new int[oi0VarArr.length + 1][];
        for (int i8 = 0; i8 < length; i8++) {
            int i9 = j8fVar.a;
            i8fVarArr[i8] = new i8f[i9];
            iArr8[i8] = new int[i9];
        }
        int length2 = oi0VarArr.length;
        int[] iArr9 = new int[length2];
        for (int i10 = 0; i10 < length2; i10++) {
            iArr9[i10] = oi0VarArr[i10].H();
        }
        int i11 = 0;
        while (i11 < j8fVar.a) {
            i8f a = j8fVar.a(i11);
            int i12 = a.c == 5 ? i7 : 0;
            int length3 = oi0VarArr.length;
            int i13 = i7;
            int i14 = 0;
            int i15 = 0;
            while (i15 < oi0VarArr.length) {
                oi0 oi0Var = oi0VarArr[i15];
                j8f j8fVar2 = j8fVar;
                int[] iArr10 = iArr7;
                int i16 = i7;
                int i17 = 0;
                for (int i18 = 0; i18 < a.a; i18++) {
                    i17 = Math.max(i17, oi0Var.G(a.d[i18]) & 7);
                }
                int i19 = iArr10[i15] == 0 ? i16 : 0;
                if (i17 > i14 || (i17 == i14 && i12 != 0 && i13 == 0 && i19 != 0)) {
                    i14 = i17;
                    i13 = i19;
                    length3 = i15;
                }
                i15++;
                j8fVar = j8fVar2;
                iArr7 = iArr10;
                i7 = i16;
            }
            j8f j8fVar3 = j8fVar;
            int[] iArr11 = iArr7;
            int i20 = i7;
            if (length3 == oi0VarArr.length) {
                iArr6 = new int[a.a];
            } else {
                oi0 oi0Var2 = oi0VarArr[length3];
                int[] iArr12 = new int[a.a];
                for (int i21 = 0; i21 < a.a; i21++) {
                    iArr12[i21] = oi0Var2.G(a.d[i21]);
                }
                iArr6 = iArr12;
            }
            int i22 = iArr11[length3];
            i8fVarArr[length3][i22] = a;
            iArr8[length3][i22] = iArr6;
            iArr11[length3] = i22 + 1;
            i11++;
            j8fVar = j8fVar3;
            iArr7 = iArr11;
            i7 = i20;
        }
        int[] iArr13 = iArr7;
        int i23 = i7;
        char c = 7;
        j8f[] j8fVarArr2 = new j8f[oi0VarArr.length];
        String[] strArr = new String[oi0VarArr.length];
        int[] iArr14 = new int[oi0VarArr.length];
        for (int i24 = 0; i24 < oi0VarArr.length; i24++) {
            int i25 = iArr13[i24];
            j8fVarArr2[i24] = new j8f((i8f[]) pjf.Z(i25, i8fVarArr[i24]));
            iArr8[i24] = (int[][]) pjf.Z(i25, iArr8[i24]);
            strArr[i24] = oi0VarArr[i24].i();
            iArr14[i24] = oi0VarArr[i24].b;
        }
        int[] iArr15 = iArr14;
        dx4 dx4Var = new dx4(iArr15, j8fVarArr2, iArr9, iArr8, new j8f((i8f[]) pjf.Z(iArr13[oi0VarArr.length], i8fVarArr[oi0VarArr.length])));
        qe3Var.h = Thread.currentThread();
        Boolean bool = qe3Var.k;
        if (bool == null && (context2 = qe3Var.d) != null) {
            bool = Boolean.valueOf(pjf.T(context2));
            qe3Var.k = bool;
        }
        if (qe3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && qe3Var.i == null) {
            qe3Var.i = new rra(qe3Var.d, new qb3(qe3Var, (byte) 2), bool);
        }
        int i26 = dx4Var.a;
        q84[] q84VarArr2 = new q84[i26];
        qe3.c(dx4Var, qe3Var.g, q84VarArr2);
        qe3.a(dx4Var, qe3Var.g, q84VarArr2);
        qe3.b(dx4Var, qe3Var.g, q84VarArr2);
        le3 le3Var2 = qe3Var.g;
        Context context3 = qe3Var.d;
        int i27 = dx4Var.a;
        Pair e = qe3.e(q84VarArr2, i23);
        if (e == null) {
            int i28 = 0;
            while (true) {
                if (i28 >= i27) {
                    i6 = i27;
                    z2 = false;
                    break;
                } else if (2 == iArr15[i28] && j8fVarArr2[i28].a > 0) {
                    i6 = i27;
                    z2 = true;
                    break;
                } else {
                    i28++;
                }
            }
            i = i6;
            iArr = iArr9;
            context = context3;
            Pair l3 = qe3.l(1, dx4Var, iArr8, new th(qe3Var, le3Var2, z2, iArr, (byte) 3), new m03((byte) 7));
            if (l3 != null) {
                q84VarArr2[((Integer) l3.second).intValue()] = (q84) l3.first;
            }
            e = l3;
            c = 7;
        } else {
            i = i27;
            iArr = iArr9;
            context = context3;
        }
        if (e == null) {
            str = null;
        } else {
            q84 q84Var = (q84) e.first;
            str = q84Var.a.d[q84Var.b[0]].d;
        }
        Pair e2 = qe3.e(q84VarArr2, 2);
        Pair e3 = qe3.e(q84VarArr2, 4);
        if (e2 == null && e3 == null) {
            if (le3Var2.w.a == 2) {
                le3Var = le3Var2;
                q84VarArr = q84VarArr2;
                i2 = i26;
                str2 = str;
                l2 = null;
            } else {
                Point A = (!le3Var2.k || context == null) ? null : pjf.A(context);
                i2 = i26;
                le3Var = le3Var2;
                q84VarArr = q84VarArr2;
                str2 = str;
                l2 = qe3.l(2, dx4Var, iArr8, new zu(le3Var, str, iArr, A, (byte) 11), new m03((byte) 6));
            }
            Pair l4 = ((le3Var.E || l2 == null) && le3Var.w.a != 2) ? qe3.l(4, dx4Var, iArr8, new ge3(le3Var), new m03((byte) 5)) : null;
            if (l4 != null) {
                q84VarArr[((Integer) l4.second).intValue()] = (q84) l4.first;
            } else if (l2 != null) {
                q84VarArr[((Integer) l2.second).intValue()] = (q84) l2.first;
            }
        } else {
            le3Var = le3Var2;
            q84VarArr = q84VarArr2;
            i2 = i26;
            str2 = str;
        }
        if (qe3.e(q84VarArr, 3) == null) {
            if (le3Var.w.a == 2) {
                l = null;
            } else {
                if (!le3Var.B || context == null || (captioningManager = (CaptioningManager) context.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
                    str3 = null;
                } else {
                    String str4 = pjf.a;
                    str3 = locale.toLanguageTag();
                }
                l = qe3.l(3, dx4Var, iArr8, new qu2(le3Var, str2, str3, (byte) 5), new m03((byte) 8));
            }
            if (l != null) {
                q84VarArr[((Integer) l.second).intValue()] = (q84) l.first;
            }
        }
        int b = dd8.b(0, 0, 0, 0);
        if (le3Var.w.a == 2) {
            iArr2 = iArr15;
            j8fVarArr = j8fVarArr2;
            iArr3 = iArr8;
            i3 = i;
        } else {
            int i29 = hs5.c;
            ?? pr5Var = new pr5(4);
            int i30 = 0;
            while (i30 < i2) {
                q84 q84Var2 = q84VarArr[i30];
                if (q84Var2 != null) {
                    i8f i8fVar = q84Var2.a;
                    if (!le3Var.E0.get(i30) && !le3Var.I.contains(Integer.valueOf(i8fVar.c))) {
                        pr5Var.f(i8fVar.b);
                        int i31 = 0;
                        while (true) {
                            int[] iArr16 = q84Var2.b;
                            i4 = i30;
                            if (i31 < iArr16.length) {
                                String str5 = i8fVar.d[iArr16[i31]].n;
                                if (str5 != null) {
                                    pr5Var.f(str5);
                                }
                                i31++;
                                i30 = i4;
                            }
                        }
                        i30 = i4 + 1;
                    }
                }
                i4 = i30;
                i30 = i4 + 1;
            }
            hs5 h = pr5Var.h();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            i3 = i;
            int i32 = 0;
            while (i32 < i3) {
                int i33 = i32;
                if (iArr15[i32] != 5) {
                    iArr4 = iArr15;
                } else {
                    j8f j8fVar4 = j8fVarArr2[i33];
                    iArr4 = iArr15;
                    int i34 = 0;
                    while (i34 < j8fVar4.a) {
                        i8f a2 = j8fVar4.a(i34);
                        arrayList.add(a2);
                        j8f j8fVar5 = j8fVar4;
                        int[] iArr17 = (int[]) iArr8[i33][i34].clone();
                        j8f[] j8fVarArr3 = j8fVarArr2;
                        int[][][] iArr18 = iArr8;
                        for (int i35 = 0; i35 < iArr17.length; i35++) {
                            String str6 = a2.d[i35].n;
                            if (str6 != null && !h.contains(str6)) {
                                iArr17[i35] = b;
                            }
                        }
                        arrayList2.add(iArr17);
                        i34++;
                        j8fVarArr2 = j8fVarArr3;
                        j8fVar4 = j8fVar5;
                        iArr8 = iArr18;
                    }
                }
                i32 = i33 + 1;
                iArr15 = iArr4;
                j8fVarArr2 = j8fVarArr2;
                iArr8 = iArr8;
            }
            iArr2 = iArr15;
            j8fVarArr = j8fVarArr2;
            iArr3 = iArr8;
            int size = arrayList.size();
            i8f[] i8fVarArr2 = new i8f[size];
            a7i.q(arrayList.size() == size);
            arrayList.toArray(i8fVarArr2);
            j8f j8fVar6 = new j8f(i8fVarArr2);
            int size2 = arrayList2.size();
            int[][] iArr19 = new int[size2];
            a7i.q(arrayList2.size() == size2);
            arrayList2.toArray(iArr19);
            for (int i36 = 0; i36 < i3; i36++) {
                if (iArr2[i36] == 5) {
                    q84 k = qe3.k(j8fVar6, iArr19, le3Var);
                    q84VarArr[i36] = k;
                    if (k == null) {
                        break;
                    }
                    Arrays.fill(iArr19[j8fVar6.b(k.a)], b);
                }
            }
        }
        for (int i37 = 0; i37 < i3; i37++) {
            int i38 = iArr2[i37];
            if (i38 != 2 && i38 != 1 && i38 != 3 && i38 != 4 && i38 != 5 && q84VarArr[i37] == null) {
                q84VarArr[i37] = qe3.k(j8fVarArr[i37], iArr3[i37], le3Var);
            }
        }
        qe3.c(dx4Var, qe3Var.g, q84VarArr);
        qe3.a(dx4Var, qe3Var.g, q84VarArr);
        qe3.b(dx4Var, qe3Var.g, q84VarArr);
        hsi hsiVar = qe3Var.e;
        fb3 fb3Var = qe3Var.b;
        fb3Var.getClass();
        hsiVar.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (q84 q84Var3 : q84VarArr) {
            if (q84Var3 != null && q84Var3.b.length > 1) {
                tr5 p = vr5.p();
                p.c(new pa(0L, 0L));
                arrayList3.add(p);
            } else {
                arrayList3.add(null);
            }
        }
        int length4 = q84VarArr.length;
        long[][] jArr2 = new long[length4];
        for (int i39 = 0; i39 < q84VarArr.length; i39++) {
            q84 q84Var4 = q84VarArr[i39];
            if (q84Var4 == null) {
                jArr2[i39] = new long[0];
            } else {
                int[] iArr20 = q84Var4.b;
                jArr2[i39] = new long[iArr20.length];
                for (int i40 = 0; i40 < iArr20.length; i40++) {
                    long j = q84Var4.a.d[iArr20[i40]].k;
                    long[] jArr3 = jArr2[i39];
                    if (j == -1) {
                        j = 0;
                    }
                    jArr3[i40] = j;
                }
                Arrays.sort(jArr2[i39]);
            }
        }
        int[] iArr21 = new int[length4];
        long[] jArr4 = new long[length4];
        for (int i41 = 0; i41 < length4; i41++) {
            long[] jArr5 = jArr2[i41];
            jArr4[i41] = jArr5.length == 0 ? 0L : jArr5[0];
        }
        qa.v(arrayList3, jArr4);
        knh.b(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(ko7.b);
        ?? obj = new Object();
        knh.b(2, "expectedValuesPerKey");
        ?? a3Var = new a3(treeMap);
        a3Var.h = obj;
        int i42 = 0;
        while (i42 < length4) {
            long[] jArr6 = jArr2[i42];
            if (jArr6.length <= 1) {
                i5 = length4;
                iArr5 = iArr21;
                jArr = jArr2;
            } else {
                int length5 = jArr6.length;
                double[] dArr = new double[length5];
                i5 = length4;
                int i43 = 0;
                while (true) {
                    long[] jArr7 = jArr2[i42];
                    iArr5 = iArr21;
                    double d = 0.0d;
                    jArr = jArr2;
                    if (i43 >= jArr7.length) {
                        break;
                    }
                    long j2 = jArr7[i43];
                    if (j2 != -1) {
                        d = Math.log(j2);
                    }
                    dArr[i43] = d;
                    i43++;
                    iArr21 = iArr5;
                    jArr2 = jArr;
                }
                int i44 = length5 - 1;
                double d2 = dArr[i44] - dArr[0];
                int i45 = 0;
                while (i45 < i44) {
                    double d3 = dArr[i45];
                    i45++;
                    a3Var.n(Double.valueOf(d2 == 0.0d ? 1.0d : (((d3 + dArr[i45]) * 0.5d) - dArr[0]) / d2), Integer.valueOf(i42));
                    d2 = d2;
                }
            }
            i42++;
            length4 = i5;
            iArr21 = iArr5;
            jArr2 = jArr;
        }
        int[] iArr22 = iArr21;
        long[][] jArr8 = jArr2;
        Collection collection = a3Var.c;
        if (collection == null) {
            collection = new r3((Object) a3Var, (byte) 1);
            a3Var.c = collection;
        }
        vr5 q = vr5.q(collection);
        for (int i46 = 0; i46 < q.size(); i46++) {
            int intValue = ((Integer) q.get(i46)).intValue();
            int i47 = iArr22[intValue] + 1;
            iArr22[intValue] = i47;
            jArr4[intValue] = jArr8[intValue][i47];
            qa.v(arrayList3, jArr4);
        }
        for (int i48 = 0; i48 < q84VarArr.length; i48++) {
            if (arrayList3.get(i48) != null) {
                jArr4[i48] = jArr4[i48] << 1;
            }
        }
        qa.v(arrayList3, jArr4);
        tr5 p2 = vr5.p();
        for (int i49 = 0; i49 < arrayList3.size(); i49++) {
            tr5 tr5Var = (tr5) arrayList3.get(i49);
            if (tr5Var == null) {
                g = wd9.e;
            } else {
                g = tr5Var.g();
            }
            p2.c(g);
        }
        wd9 g2 = p2.g();
        r84[] r84VarArr2 = new r84[q84VarArr.length];
        for (int i50 = 0; i50 < q84VarArr.length; i50++) {
            q84 q84Var5 = q84VarArr[i50];
            if (q84Var5 != null) {
                int[] iArr23 = q84Var5.b;
                if (iArr23.length != 0) {
                    int length6 = iArr23.length;
                    i8f i8fVar2 = q84Var5.a;
                    if (length6 == 1) {
                        qaVar = new pi0(0, i8fVar2, new int[]{iArr23[0]});
                    } else {
                        qaVar = new qa(i8fVar2, iArr23, fb3Var, (vr5) g2.get(i50));
                    }
                    r84VarArr2[i50] = qaVar;
                }
            }
        }
        df9[] df9VarArr = new df9[i2];
        for (int i51 = 0; i51 < i2; i51++) {
            df9VarArr[i51] = (qe3Var.g.E0.get(i51) || qe3Var.g.I.contains(Integer.valueOf(((int[]) dx4Var.b)[i51])) || (((int[]) dx4Var.b)[i51] != -2 && r84VarArr2[i51] == null)) ? null : df9.c;
        }
        qe3Var.g.getClass();
        le3 le3Var3 = qe3Var.g;
        if (le3Var3.w.a != 0) {
            int i52 = 0;
            int i53 = 0;
            int i54 = -1;
            while (true) {
                if (i52 < dx4Var.a) {
                    int i55 = ((int[]) dx4Var.b)[i52];
                    r84 r84Var = r84VarArr2[i52];
                    if (i55 != 1) {
                        if (r84Var != null) {
                            break;
                        }
                    } else if (r84Var != null && r84Var.length() == 1) {
                        if (qe3.j(le3Var3, iArr3[i52][((j8f[]) dx4Var.c)[i52].b(r84Var.c())][r84Var.j(0)], r84Var.n())) {
                            i53++;
                            i54 = i52;
                        }
                    }
                    i52++;
                } else if (i53 == 1) {
                    int i56 = le3Var3.w.b ? 1 : 2;
                    df9 df9Var = df9VarArr[i54];
                    df9VarArr[i54] = new df9(i56, df9Var != null && df9Var.b);
                }
            }
        }
        Pair create = Pair.create(df9VarArr, r84VarArr2);
        r84[] r84VarArr3 = (r84[]) create.second;
        int length7 = r84VarArr3.length;
        List[] listArr = new List[length7];
        for (int i57 = 0; i57 < r84VarArr3.length; i57++) {
            r84 r84Var2 = r84VarArr3[i57];
            if (r84Var2 != null) {
                wd9Var = vr5.u(r84Var2);
            } else {
                mp4 mp4Var = vr5.b;
                wd9Var = wd9.e;
            }
            listArr[i57] = wd9Var;
        }
        ?? pr5Var2 = new pr5(4);
        int i58 = 0;
        while (true) {
            int i59 = dx4Var.a;
            j8f[] j8fVarArr4 = (j8f[]) dx4Var.c;
            if (i58 >= i59) {
                break;
            }
            j8f j8fVar7 = j8fVarArr4[i58];
            int i60 = 0;
            while (i60 < j8fVar7.a) {
                i8f a3 = j8fVar7.a(i60);
                int i61 = j8fVarArr4[i58].a(i60).a;
                int[] iArr24 = new int[i61];
                int i62 = 0;
                int i63 = 0;
                while (i63 < i61) {
                    List[] listArr2 = listArr;
                    if ((((int[][][]) dx4Var.e)[i58][i60][i63] & 7) == 4) {
                        iArr24[i62] = i63;
                        i62++;
                    }
                    i63++;
                    listArr = listArr2;
                }
                List[] listArr3 = listArr;
                int[] copyOf = Arrays.copyOf(iArr24, i62);
                int i64 = 16;
                int i65 = i58;
                int i66 = 0;
                String str7 = null;
                boolean z3 = false;
                int i67 = 0;
                while (i66 < copyOf.length) {
                    int[] iArr25 = copyOf;
                    String str8 = j8fVarArr4[i65].a(i60).d[copyOf[i66]].t;
                    int i68 = i67 + 1;
                    if (i67 == 0) {
                        str7 = str8;
                    } else {
                        z3 |= !Objects.equals(str7, str8);
                    }
                    i64 = Math.min(i64, ((int[][][]) dx4Var.e)[i65][i60][i66] & 24);
                    i66++;
                    i67 = i68;
                    copyOf = iArr25;
                }
                if (z3) {
                    i64 = Math.min(i64, ((int[]) dx4Var.d)[i65]);
                }
                boolean z4 = i64 != 0;
                int i69 = a3.a;
                int[] iArr26 = new int[i69];
                boolean[] zArr = new boolean[i69];
                int i70 = 0;
                while (i70 < a3.a) {
                    iArr26[i70] = ((int[][][]) dx4Var.e)[i65][i60][i70] & 7;
                    int i71 = 0;
                    boolean z5 = false;
                    while (i71 < length7) {
                        List list = listArr3[i71];
                        int i72 = length7;
                        j8f j8fVar8 = j8fVar7;
                        int i73 = 0;
                        while (true) {
                            if (i73 < list.size()) {
                                r84 r84Var3 = (r84) list.get(i73);
                                int i74 = i73;
                                if (r84Var3.c().equals(a3) && r84Var3.u(i70) != -1) {
                                    z5 = true;
                                    break;
                                }
                                i73 = i74 + 1;
                            }
                        }
                        i71++;
                        length7 = i72;
                        j8fVar7 = j8fVar8;
                    }
                    zArr[i70] = z5;
                    i70++;
                    j8fVar7 = j8fVar7;
                }
                pr5Var2.c(new s8f(a3, z4, iArr26, zArr));
                i60++;
                listArr = listArr3;
                i58 = i65;
                length7 = length7;
                j8fVar7 = j8fVar7;
            }
            i58++;
        }
        j8f j8fVar9 = (j8f) dx4Var.f;
        for (int i75 = 0; i75 < j8fVar9.a; i75++) {
            i8f a4 = j8fVar9.a(i75);
            int[] iArr27 = new int[a4.a];
            Arrays.fill(iArr27, 0);
            pr5Var2.c(new s8f(a4, false, iArr27, new boolean[a4.a]));
        }
        mo6 mo6Var = new mo6((df9[]) create.first, (r84[]) create.second, new t8f(pr5Var2.g()), dx4Var);
        for (int i76 = 0; i76 < mo6Var.b; i76++) {
            boolean u = mo6Var.u(i76);
            r84[] r84VarArr4 = (r84[]) mo6Var.d;
            if (u) {
                a7i.q(r84VarArr4[i76] != null || this.j[i76].b == -2);
            } else {
                a7i.q(r84VarArr4[i76] == null);
            }
        }
        for (r84 r84Var4 : (r84[]) mo6Var.d) {
            if (r84Var4 != null) {
                r84Var4.q(f);
                r84Var4.h(z);
            }
        }
        return mo6Var;
    }
}
