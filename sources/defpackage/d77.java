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
public final class d77 {
    public final bz6 a;
    public final Object b;
    public final uaa[] c;
    public boolean d;
    public boolean e;
    public boolean f;
    public e77 g;
    public final boolean[] h;
    public final boolean[] i;
    public final nj0[] j;
    public final bj3 k;
    public final kd7 l;
    public d77 m;
    public w5e n;
    public wx6 o;
    public long p;

    public d77(nj0[] nj0VarArr, long j, bj3 bj3Var, t63 t63Var, kd7 kd7Var, e77 e77Var, wx6 wx6Var) {
        this.j = nj0VarArr;
        this.p = j;
        this.k = bj3Var;
        this.l = kd7Var;
        xc7 xc7Var = e77Var.a;
        Object obj = xc7Var.a;
        this.b = obj;
        this.g = e77Var;
        this.n = w5e.d;
        this.o = wx6Var;
        this.c = new uaa[nj0VarArr.length];
        this.h = new boolean[nj0VarArr.length];
        this.i = new boolean[nj0VarArr.length];
        long j2 = e77Var.b;
        kd7Var.getClass();
        int i = nx8.n;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        xc7 a = xc7Var.a(pair.second);
        jd7 jd7Var = (jd7) kd7Var.e.get(obj2);
        jd7Var.getClass();
        kd7Var.h.add(jd7Var);
        id7 id7Var = (id7) kd7Var.g.get(jd7Var);
        if (id7Var != null) {
            id7Var.a.f(id7Var.b);
        }
        jd7Var.c.add(a);
        bz6 c = jd7Var.a.c(a, t63Var, j2);
        kd7Var.d.put(c, jd7Var);
        kd7Var.c();
        this.a = c;
    }

    public final long a(wx6 wx6Var, long j, boolean z, boolean[] zArr) {
        boolean[] zArr2;
        nj0[] nj0VarArr;
        boolean[] zArr3;
        uaa[] uaaVarArr;
        boolean z2;
        ge4[] ge4VarArr = (ge4[]) wx6Var.d;
        int i = 0;
        while (true) {
            int i2 = wx6Var.b;
            zArr2 = this.i;
            boolean z3 = true;
            if (i >= i2) {
                break;
            }
            if (z || !wx6Var.q(this.o, i)) {
                z3 = false;
            }
            zArr2[i] = z3;
            i++;
        }
        int i3 = 0;
        while (true) {
            nj0VarArr = this.j;
            int length = nj0VarArr.length;
            zArr3 = zArr2;
            uaaVarArr = this.c;
            if (i3 >= length) {
                break;
            }
            if (nj0VarArr[i3].b == -2) {
                uaaVarArr[i3] = 0;
            }
            i3++;
            zArr2 = zArr3;
        }
        b();
        this.o = wx6Var;
        c();
        long e = this.a.e(ge4VarArr, zArr3, uaaVarArr, zArr, j);
        for (int i4 = 0; i4 < nj0VarArr.length; i4++) {
            if (nj0VarArr[i4].b == -2 && this.o.r(i4)) {
                uaaVarArr[i4] = new Object();
            }
        }
        this.f = false;
        for (int i5 = 0; i5 < uaaVarArr.length; i5++) {
            if (uaaVarArr[i5] != 0) {
                i4h.q(wx6Var.r(i5));
                if (nj0VarArr[i5].b != -2) {
                    this.f = true;
                }
            } else {
                if (ge4VarArr[i5] == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                i4h.q(z2);
            }
        }
        return e;
    }

    public final void b() {
        if (this.m == null) {
            int i = 0;
            while (true) {
                wx6 wx6Var = this.o;
                if (i < wx6Var.b) {
                    boolean r = wx6Var.r(i);
                    ge4 ge4Var = ((ge4[]) this.o.d)[i];
                    if (r && ge4Var != null) {
                        ge4Var.l();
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
                wx6 wx6Var = this.o;
                if (i < wx6Var.b) {
                    boolean r = wx6Var.r(i);
                    ge4 ge4Var = ((ge4[]) this.o.d)[i];
                    if (r && ge4Var != null) {
                        ge4Var.enable();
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
            j = this.a.t();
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

    public final void f(float f, awd awdVar, boolean z) {
        this.e = true;
        this.n = this.a.r();
        wx6 j = j(f, awdVar, z);
        e77 e77Var = this.g;
        long j2 = e77Var.b;
        long j3 = e77Var.e;
        if (j3 != -9223372036854775807L && j2 >= j3) {
            j2 = Math.max(0L, j3 - 1);
        }
        long a = a(j, j2, false, new boolean[this.j.length]);
        long j4 = this.p;
        e77 e77Var2 = this.g;
        this.p = (e77Var2.b - a) + j4;
        this.g = e77Var2.b(a, e77Var2.c);
    }

    public final boolean g() {
        if (this.e) {
            if (!this.f || this.a.t() == Long.MIN_VALUE) {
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
        kd7 kd7Var = this.l;
        bz6 bz6Var = this.a;
        try {
            IdentityHashMap identityHashMap = kd7Var.d;
            jd7 jd7Var = (jd7) identityHashMap.remove(bz6Var);
            jd7Var.getClass();
            jd7Var.a.o(bz6Var);
            jd7Var.c.remove(bz6Var.a);
            if (!identityHashMap.isEmpty()) {
                kd7Var.c();
            }
            kd7Var.d(jd7Var);
        } catch (RuntimeException e) {
            rmf.e("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    public final wx6 j(float f, awd awdVar, boolean z) {
        int i;
        int[] iArr;
        Context context;
        String str;
        wi3 wi3Var;
        fe4[] fe4VarArr;
        int i2;
        String str2;
        int i3;
        int[] iArr2;
        w5e[] w5eVarArr;
        int[][][] iArr3;
        boolean z2;
        boolean z3;
        int[] iArr4;
        int i4;
        ge4[] ge4VarArr;
        boolean z4;
        boolean z5;
        boolean z6;
        tq9 tq9Var;
        int i5;
        boolean z7;
        as9 as9Var;
        oj0 qaVar;
        tq9 g;
        int i6;
        int[] iArr5;
        long[][] jArr;
        double d;
        long j;
        String str3;
        Pair l;
        CaptioningManager captioningManager;
        Locale locale;
        Point point;
        Pair l2;
        Pair l3;
        int i7;
        boolean z8;
        Context context2;
        int i8;
        int[] iArr6;
        int i9;
        bj3 bj3Var = this.k;
        nj0[] nj0VarArr = this.j;
        w5e w5eVar = this.n;
        bj3Var.getClass();
        int i10 = 1;
        int[] iArr7 = new int[nj0VarArr.length + 1];
        int length = nj0VarArr.length + 1;
        v5e[][] v5eVarArr = new v5e[length];
        int[][][] iArr8 = new int[nj0VarArr.length + 1][];
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = w5eVar.a;
            v5eVarArr[i11] = new v5e[i12];
            iArr8[i11] = new int[i12];
        }
        int length2 = nj0VarArr.length;
        int[] iArr9 = new int[length2];
        for (int i13 = 0; i13 < length2; i13++) {
            iArr9[i13] = nj0VarArr[i13].H();
        }
        int i14 = 0;
        while (i14 < w5eVar.a) {
            v5e a = w5eVar.a(i14);
            if (a.c == 5) {
                i8 = i10;
            } else {
                i8 = 0;
            }
            int length3 = nj0VarArr.length;
            int i15 = i10;
            int i16 = 0;
            int i17 = 0;
            while (i17 < nj0VarArr.length) {
                nj0 nj0Var = nj0VarArr[i17];
                w5e w5eVar2 = w5eVar;
                int[] iArr10 = iArr7;
                int i18 = i10;
                int i19 = 0;
                for (int i20 = 0; i20 < a.a; i20++) {
                    i19 = Math.max(i19, nj0Var.G(a.d[i20]) & 7);
                }
                if (iArr10[i17] == 0) {
                    i9 = i18;
                } else {
                    i9 = 0;
                }
                if (i19 > i16 || (i19 == i16 && i8 != 0 && i15 == 0 && i9 != 0)) {
                    i16 = i19;
                    i15 = i9;
                    length3 = i17;
                }
                i17++;
                w5eVar = w5eVar2;
                iArr7 = iArr10;
                i10 = i18;
            }
            w5e w5eVar3 = w5eVar;
            int[] iArr11 = iArr7;
            int i21 = i10;
            if (length3 == nj0VarArr.length) {
                iArr6 = new int[a.a];
            } else {
                nj0 nj0Var2 = nj0VarArr[length3];
                int[] iArr12 = new int[a.a];
                for (int i22 = 0; i22 < a.a; i22++) {
                    iArr12[i22] = nj0Var2.G(a.d[i22]);
                }
                iArr6 = iArr12;
            }
            int i23 = iArr11[length3];
            v5eVarArr[length3][i23] = a;
            iArr8[length3][i23] = iArr6;
            iArr11[length3] = i23 + 1;
            i14++;
            w5eVar = w5eVar3;
            iArr7 = iArr11;
            i10 = i21;
        }
        int[] iArr13 = iArr7;
        int i24 = i10;
        char c = 7;
        w5e[] w5eVarArr2 = new w5e[nj0VarArr.length];
        String[] strArr = new String[nj0VarArr.length];
        int[] iArr14 = new int[nj0VarArr.length];
        for (int i25 = 0; i25 < nj0VarArr.length; i25++) {
            int i26 = iArr13[i25];
            w5eVarArr2[i25] = new w5e((v5e[]) ghe.Z(i26, v5eVarArr[i25]));
            iArr8[i25] = (int[][]) ghe.Z(i26, iArr8[i25]);
            strArr[i25] = nj0VarArr[i25].i();
            iArr14[i25] = nj0VarArr[i25].b;
        }
        int[] iArr15 = iArr14;
        t35 t35Var = new t35(iArr15, w5eVarArr2, iArr9, iArr8, new w5e((v5e[]) ghe.Z(iArr13[nj0VarArr.length], v5eVarArr[nj0VarArr.length])));
        bj3Var.h = Thread.currentThread();
        Boolean bool = bj3Var.k;
        if (bool == null && (context2 = bj3Var.d) != null) {
            bool = Boolean.valueOf(ghe.T(context2));
            bj3Var.k = bool;
        }
        if (bj3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && bj3Var.i == null) {
            bj3Var.i = new q7b(bj3Var.d, new bg3(bj3Var, (byte) 2), bool);
        }
        int i27 = t35Var.a;
        fe4[] fe4VarArr2 = new fe4[i27];
        bj3.c(t35Var, bj3Var.g, fe4VarArr2);
        bj3.a(t35Var, bj3Var.g, fe4VarArr2);
        bj3.b(t35Var, bj3Var.g, fe4VarArr2);
        wi3 wi3Var2 = bj3Var.g;
        Context context3 = bj3Var.d;
        int i28 = t35Var.a;
        Pair e = bj3.e(fe4VarArr2, i24);
        if (e == null) {
            int i29 = 0;
            while (true) {
                if (i29 < i28) {
                    if (2 == iArr15[i29] && w5eVarArr2[i29].a > 0) {
                        i7 = i28;
                        z8 = true;
                        break;
                    }
                    i29++;
                } else {
                    i7 = i28;
                    z8 = false;
                    break;
                }
            }
            i = i7;
            iArr = iArr9;
            context = context3;
            Pair l4 = bj3.l(1, t35Var, iArr8, new uh(bj3Var, wi3Var2, z8, iArr, (byte) 3), new v43((byte) 7));
            if (l4 != null) {
                fe4VarArr2[((Integer) l4.second).intValue()] = (fe4) l4.first;
            }
            e = l4;
            c = 7;
        } else {
            i = i28;
            iArr = iArr9;
            context = context3;
        }
        if (e == null) {
            str = null;
        } else {
            fe4 fe4Var = (fe4) e.first;
            str = fe4Var.a.d[fe4Var.b[0]].d;
        }
        Pair e2 = bj3.e(fe4VarArr2, 2);
        Pair e3 = bj3.e(fe4VarArr2, 4);
        if (e2 == null && e3 == null) {
            if (wi3Var2.w.a == 2) {
                wi3Var = wi3Var2;
                fe4VarArr = fe4VarArr2;
                i2 = i27;
                str2 = str;
                l2 = null;
            } else {
                if (wi3Var2.k && context != null) {
                    point = ghe.A(context);
                } else {
                    point = null;
                }
                i2 = i27;
                wi3Var = wi3Var2;
                fe4VarArr = fe4VarArr2;
                str2 = str;
                l2 = bj3.l(2, t35Var, iArr8, new mv(wi3Var, str, iArr, point, (byte) 11), new v43((byte) 6));
            }
            if ((!wi3Var.E && l2 != null) || wi3Var.w.a == 2) {
                l3 = null;
            } else {
                l3 = bj3.l(4, t35Var, iArr8, new ri3(wi3Var), new v43((byte) 5));
            }
            if (l3 != null) {
                fe4VarArr[((Integer) l3.second).intValue()] = (fe4) l3.first;
            } else if (l2 != null) {
                fe4VarArr[((Integer) l2.second).intValue()] = (fe4) l2.first;
            }
        } else {
            wi3Var = wi3Var2;
            fe4VarArr = fe4VarArr2;
            i2 = i27;
            str2 = str;
        }
        if (bj3.e(fe4VarArr, 3) == null) {
            if (wi3Var.w.a == 2) {
                l = null;
            } else {
                if (wi3Var.B && context != null && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled() && (locale = captioningManager.getLocale()) != null) {
                    String str4 = ghe.a;
                    str3 = locale.toLanguageTag();
                } else {
                    str3 = null;
                }
                l = bj3.l(3, t35Var, iArr8, new wy2(wi3Var, str2, str3, (byte) 5), new v43((byte) 8));
            }
            if (l != null) {
                fe4VarArr[((Integer) l.second).intValue()] = (fe4) l.first;
            }
        }
        int b = de9.b(0, 0, 0, 0);
        if (wi3Var.w.a == 2) {
            iArr2 = iArr15;
            w5eVarArr = w5eVarArr2;
            iArr3 = iArr8;
            i3 = i;
        } else {
            int i30 = f16.c;
            ?? m06Var = new m06(4);
            int i31 = 0;
            while (i31 < i2) {
                fe4 fe4Var2 = fe4VarArr[i31];
                if (fe4Var2 != null) {
                    v5e v5eVar = fe4Var2.a;
                    if (!wi3Var.E0.get(i31) && !wi3Var.I.contains(Integer.valueOf(v5eVar.c))) {
                        m06Var.f(v5eVar.b);
                        int i32 = 0;
                        while (true) {
                            int[] iArr16 = fe4Var2.b;
                            i4 = i31;
                            if (i32 < iArr16.length) {
                                String str5 = v5eVar.d[iArr16[i32]].n;
                                if (str5 != null) {
                                    m06Var.c(str5);
                                }
                                i32++;
                                i31 = i4;
                            }
                        }
                        i31 = i4 + 1;
                    }
                }
                i4 = i31;
                i31 = i4 + 1;
            }
            f16 h = m06Var.h();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            i3 = i;
            int i33 = 0;
            while (i33 < i3) {
                int i34 = i33;
                if (iArr15[i33] != 5) {
                    iArr4 = iArr15;
                } else {
                    w5e w5eVar4 = w5eVarArr2[i34];
                    iArr4 = iArr15;
                    int i35 = 0;
                    while (i35 < w5eVar4.a) {
                        v5e a2 = w5eVar4.a(i35);
                        arrayList.add(a2);
                        w5e w5eVar5 = w5eVar4;
                        int[] iArr17 = (int[]) iArr8[i34][i35].clone();
                        w5e[] w5eVarArr3 = w5eVarArr2;
                        int[][][] iArr18 = iArr8;
                        for (int i36 = 0; i36 < iArr17.length; i36++) {
                            String str6 = a2.d[i36].n;
                            if (str6 != null && !h.contains(str6)) {
                                iArr17[i36] = b;
                            }
                        }
                        arrayList2.add(iArr17);
                        i35++;
                        w5eVarArr2 = w5eVarArr3;
                        w5eVar4 = w5eVar5;
                        iArr8 = iArr18;
                    }
                }
                i33 = i34 + 1;
                iArr15 = iArr4;
                w5eVarArr2 = w5eVarArr2;
                iArr8 = iArr8;
            }
            iArr2 = iArr15;
            w5eVarArr = w5eVarArr2;
            iArr3 = iArr8;
            int size = arrayList.size();
            v5e[] v5eVarArr2 = new v5e[size];
            if (arrayList.size() == size) {
                z2 = true;
            } else {
                z2 = false;
            }
            i4h.q(z2);
            arrayList.toArray(v5eVarArr2);
            w5e w5eVar6 = new w5e(v5eVarArr2);
            int size2 = arrayList2.size();
            int[][] iArr19 = new int[size2];
            if (arrayList2.size() == size2) {
                z3 = true;
            } else {
                z3 = false;
            }
            i4h.q(z3);
            arrayList2.toArray(iArr19);
            for (int i37 = 0; i37 < i3; i37++) {
                if (iArr2[i37] == 5) {
                    fe4 k = bj3.k(w5eVar6, iArr19, wi3Var);
                    fe4VarArr[i37] = k;
                    if (k == null) {
                        break;
                    }
                    Arrays.fill(iArr19[w5eVar6.b(k.a)], b);
                }
            }
        }
        for (int i38 = 0; i38 < i3; i38++) {
            int i39 = iArr2[i38];
            if (i39 != 2 && i39 != 1 && i39 != 3 && i39 != 4 && i39 != 5 && fe4VarArr[i38] == null) {
                fe4VarArr[i38] = bj3.k(w5eVarArr[i38], iArr3[i38], wi3Var);
            }
        }
        bj3.c(t35Var, bj3Var.g, fe4VarArr);
        bj3.a(t35Var, bj3Var.g, fe4VarArr);
        bj3.b(t35Var, bj3Var.g, fe4VarArr);
        vqh vqhVar = bj3Var.e;
        qf3 qf3Var = bj3Var.b;
        qf3Var.getClass();
        vqhVar.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (fe4 fe4Var3 : fe4VarArr) {
            if (fe4Var3 != null && fe4Var3.b.length > 1) {
                r06 p = t06.p();
                p.c(new pa(0L, 0L));
                arrayList3.add(p);
            } else {
                arrayList3.add(null);
            }
        }
        int length4 = fe4VarArr.length;
        long[][] jArr2 = new long[length4];
        for (int i40 = 0; i40 < fe4VarArr.length; i40++) {
            fe4 fe4Var4 = fe4VarArr[i40];
            if (fe4Var4 == null) {
                jArr2[i40] = new long[0];
            } else {
                int[] iArr20 = fe4Var4.b;
                jArr2[i40] = new long[iArr20.length];
                for (int i41 = 0; i41 < iArr20.length; i41++) {
                    long j2 = fe4Var4.a.d[iArr20[i41]].k;
                    long[] jArr3 = jArr2[i40];
                    if (j2 == -1) {
                        j2 = 0;
                    }
                    jArr3[i41] = j2;
                }
                Arrays.sort(jArr2[i40]);
            }
        }
        int[] iArr21 = new int[length4];
        long[] jArr4 = new long[length4];
        for (int i42 = 0; i42 < length4; i42++) {
            long[] jArr5 = jArr2[i42];
            if (jArr5.length == 0) {
                j = 0;
            } else {
                j = jArr5[0];
            }
            jArr4[i42] = j;
        }
        qa.v(arrayList3, jArr4);
        u5g.b(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(ry7.b);
        ?? obj = new Object();
        u5g.b(2, "expectedValuesPerKey");
        ?? z2Var = new z2(treeMap);
        z2Var.h = obj;
        int i43 = 0;
        while (i43 < length4) {
            long[] jArr6 = jArr2[i43];
            if (jArr6.length <= 1) {
                i6 = length4;
                iArr5 = iArr21;
                jArr = jArr2;
            } else {
                int length5 = jArr6.length;
                double[] dArr = new double[length5];
                i6 = length4;
                int i44 = 0;
                while (true) {
                    long[] jArr7 = jArr2[i43];
                    iArr5 = iArr21;
                    double d2 = 0.0d;
                    jArr = jArr2;
                    if (i44 >= jArr7.length) {
                        break;
                    }
                    long j3 = jArr7[i44];
                    if (j3 != -1) {
                        d2 = Math.log(j3);
                    }
                    dArr[i44] = d2;
                    i44++;
                    iArr21 = iArr5;
                    jArr2 = jArr;
                }
                int i45 = length5 - 1;
                double d3 = dArr[i45] - dArr[0];
                int i46 = 0;
                while (i46 < i45) {
                    double d4 = dArr[i46];
                    i46++;
                    double d5 = (d4 + dArr[i46]) * 0.5d;
                    if (d3 == 0.0d) {
                        d = 1.0d;
                    } else {
                        d = (d5 - dArr[0]) / d3;
                    }
                    z2Var.n(Double.valueOf(d), Integer.valueOf(i43));
                    d3 = d3;
                }
            }
            i43++;
            length4 = i6;
            iArr21 = iArr5;
            jArr2 = jArr;
        }
        int[] iArr22 = iArr21;
        long[][] jArr8 = jArr2;
        Collection collection = z2Var.c;
        if (collection == null) {
            collection = new q3((Object) z2Var, (byte) 1);
            z2Var.c = collection;
        }
        t06 q = t06.q(collection);
        for (int i47 = 0; i47 < q.size(); i47++) {
            int intValue = ((Integer) q.get(i47)).intValue();
            int i48 = iArr22[intValue] + 1;
            iArr22[intValue] = i48;
            jArr4[intValue] = jArr8[intValue][i48];
            qa.v(arrayList3, jArr4);
        }
        for (int i49 = 0; i49 < fe4VarArr.length; i49++) {
            if (arrayList3.get(i49) != null) {
                jArr4[i49] = jArr4[i49] << 1;
            }
        }
        qa.v(arrayList3, jArr4);
        r06 p2 = t06.p();
        for (int i50 = 0; i50 < arrayList3.size(); i50++) {
            r06 r06Var = (r06) arrayList3.get(i50);
            if (r06Var == null) {
                g = tq9.e;
            } else {
                g = r06Var.g();
            }
            p2.c(g);
        }
        tq9 g2 = p2.g();
        ge4[] ge4VarArr2 = new ge4[fe4VarArr.length];
        for (int i51 = 0; i51 < fe4VarArr.length; i51++) {
            fe4 fe4Var5 = fe4VarArr[i51];
            if (fe4Var5 != null) {
                int[] iArr23 = fe4Var5.b;
                if (iArr23.length != 0) {
                    int length6 = iArr23.length;
                    v5e v5eVar2 = fe4Var5.a;
                    if (length6 == 1) {
                        qaVar = new oj0(0, v5eVar2, new int[]{iArr23[0]});
                    } else {
                        qaVar = new qa(v5eVar2, iArr23, qf3Var, (t06) g2.get(i51));
                    }
                    ge4VarArr2[i51] = qaVar;
                }
            }
        }
        as9[] as9VarArr = new as9[i2];
        for (int i52 = 0; i52 < i2; i52++) {
            int i53 = ((int[]) t35Var.b)[i52];
            if (!bj3Var.g.E0.get(i52) && !bj3Var.g.I.contains(Integer.valueOf(i53)) && (((int[]) t35Var.b)[i52] == -2 || ge4VarArr2[i52] != null)) {
                as9Var = as9.c;
            } else {
                as9Var = null;
            }
            as9VarArr[i52] = as9Var;
        }
        bj3Var.g.getClass();
        wi3 wi3Var3 = bj3Var.g;
        if (wi3Var3.w.a != 0) {
            int i54 = 0;
            int i55 = 0;
            int i56 = -1;
            while (true) {
                if (i54 < t35Var.a) {
                    int i57 = ((int[]) t35Var.b)[i54];
                    ge4 ge4Var = ge4VarArr2[i54];
                    if (i57 != 1) {
                        if (ge4Var != null) {
                            break;
                        }
                    } else if (ge4Var != null && ge4Var.length() == 1) {
                        if (bj3.j(wi3Var3, iArr3[i54][((w5e[]) t35Var.c)[i54].b(ge4Var.c())][ge4Var.j(0)], ge4Var.n())) {
                            i55++;
                            i56 = i54;
                        }
                    }
                    i54++;
                } else if (i55 == 1) {
                    if (wi3Var3.w.b) {
                        i5 = 1;
                    } else {
                        i5 = 2;
                    }
                    as9 as9Var2 = as9VarArr[i56];
                    if (as9Var2 != null && as9Var2.b) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    as9VarArr[i56] = new as9(i5, z7);
                }
            }
        }
        Pair create = Pair.create(as9VarArr, ge4VarArr2);
        ge4[] ge4VarArr3 = (ge4[]) create.second;
        int length7 = ge4VarArr3.length;
        List[] listArr = new List[length7];
        for (int i58 = 0; i58 < ge4VarArr3.length; i58++) {
            ge4 ge4Var2 = ge4VarArr3[i58];
            if (ge4Var2 != null) {
                tq9Var = t06.u(ge4Var2);
            } else {
                vv4 vv4Var = t06.b;
                tq9Var = tq9.e;
            }
            listArr[i58] = tq9Var;
        }
        ?? m06Var2 = new m06(4);
        int i59 = 0;
        while (true) {
            int i60 = t35Var.a;
            w5e[] w5eVarArr4 = (w5e[]) t35Var.c;
            if (i59 >= i60) {
                break;
            }
            w5e w5eVar7 = w5eVarArr4[i59];
            int i61 = 0;
            while (i61 < w5eVar7.a) {
                v5e a3 = w5eVar7.a(i61);
                int i62 = w5eVarArr4[i59].a(i61).a;
                int[] iArr24 = new int[i62];
                int i63 = 0;
                int i64 = 0;
                while (i64 < i62) {
                    List[] listArr2 = listArr;
                    if ((((int[][][]) t35Var.e)[i59][i61][i64] & 7) == 4) {
                        iArr24[i63] = i64;
                        i63++;
                    }
                    i64++;
                    listArr = listArr2;
                }
                List[] listArr3 = listArr;
                int[] copyOf = Arrays.copyOf(iArr24, i63);
                int i65 = 16;
                int i66 = i59;
                int i67 = 0;
                String str7 = null;
                boolean z9 = false;
                int i68 = 0;
                while (i67 < copyOf.length) {
                    int[] iArr25 = copyOf;
                    String str8 = w5eVarArr4[i66].a(i61).d[copyOf[i67]].t;
                    int i69 = i68 + 1;
                    if (i68 == 0) {
                        str7 = str8;
                    } else {
                        z9 |= !Objects.equals(str7, str8);
                    }
                    i65 = Math.min(i65, ((int[][][]) t35Var.e)[i66][i61][i67] & 24);
                    i67++;
                    i68 = i69;
                    copyOf = iArr25;
                }
                if (z9) {
                    i65 = Math.min(i65, ((int[]) t35Var.d)[i66]);
                }
                if (i65 != 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                int i70 = a3.a;
                int[] iArr26 = new int[i70];
                boolean[] zArr = new boolean[i70];
                int i71 = 0;
                while (i71 < a3.a) {
                    iArr26[i71] = ((int[][][]) t35Var.e)[i66][i61][i71] & 7;
                    int i72 = 0;
                    boolean z10 = false;
                    while (i72 < length7) {
                        List list = listArr3[i72];
                        int i73 = length7;
                        w5e w5eVar8 = w5eVar7;
                        int i74 = 0;
                        while (true) {
                            if (i74 < list.size()) {
                                ge4 ge4Var3 = (ge4) list.get(i74);
                                int i75 = i74;
                                if (ge4Var3.c().equals(a3) && ge4Var3.u(i71) != -1) {
                                    z10 = true;
                                    break;
                                }
                                i74 = i75 + 1;
                            }
                        }
                        i72++;
                        length7 = i73;
                        w5eVar7 = w5eVar8;
                    }
                    zArr[i71] = z10;
                    i71++;
                    w5eVar7 = w5eVar7;
                }
                m06Var2.c(new f6e(a3, z6, iArr26, zArr));
                i61++;
                listArr = listArr3;
                i59 = i66;
                length7 = length7;
                w5eVar7 = w5eVar7;
            }
            i59++;
        }
        w5e w5eVar9 = (w5e) t35Var.f;
        for (int i76 = 0; i76 < w5eVar9.a; i76++) {
            v5e a4 = w5eVar9.a(i76);
            int[] iArr27 = new int[a4.a];
            Arrays.fill(iArr27, 0);
            m06Var2.c(new f6e(a4, false, iArr27, new boolean[a4.a]));
        }
        wx6 wx6Var = new wx6((as9[]) create.first, (ge4[]) create.second, new g6e(m06Var2.g()), t35Var);
        for (int i77 = 0; i77 < wx6Var.b; i77++) {
            boolean r = wx6Var.r(i77);
            ge4[] ge4VarArr4 = (ge4[]) wx6Var.d;
            if (r) {
                if (ge4VarArr4[i77] == null && this.j[i77].b != -2) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                i4h.q(z5);
            } else {
                if (ge4VarArr4[i77] == null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                i4h.q(z4);
            }
        }
        for (ge4 ge4Var4 : (ge4[]) wx6Var.d) {
            if (ge4Var4 != null) {
                ge4Var4.q(f);
                ge4Var4.h(z);
            }
        }
        return wx6Var;
    }
}
