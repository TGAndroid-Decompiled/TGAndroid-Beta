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
import java.util.Map;
import java.util.TreeMap;
public final class my6 {
    public final zp6 a;
    public final Object b;
    public final c0a[] c;
    public boolean d;
    public boolean e;
    public boolean f;
    public ny6 g;
    public final boolean[] h;
    public final boolean[] i;
    public final yh0[] j;
    public final rf3 k;
    public final w47 l;
    public my6 m;
    public m9c n;
    public v9c o;
    public long p;

    public my6(yh0[] yh0VarArr, long j, rf3 rf3Var, f27 f27Var, w47 w47Var, ny6 ny6Var, v9c v9cVar) {
        this.j = yh0VarArr;
        this.p = j;
        this.k = rf3Var;
        this.l = w47Var;
        j47 j47Var = ny6Var.a;
        Object obj = j47Var.a;
        this.b = obj;
        this.g = ny6Var;
        this.n = m9c.d;
        this.o = v9cVar;
        this.c = new c0a[yh0VarArr.length];
        this.h = new boolean[yh0VarArr.length];
        this.i = new boolean[yh0VarArr.length];
        long j2 = ny6Var.b;
        w47Var.getClass();
        int i = ln8.n;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        j47 a = j47Var.a(pair.second);
        v47 v47Var = (v47) w47Var.e.get(obj2);
        v47Var.getClass();
        w47Var.h.add(v47Var);
        u47 u47Var = (u47) w47Var.g.get(v47Var);
        if (u47Var != null) {
            u47Var.a.f(u47Var.b);
        }
        v47Var.c.add(a);
        zp6 c = v47Var.a.c(a, f27Var, j2);
        w47Var.d.put(c, v47Var);
        w47Var.c();
        this.a = c;
    }

    public final long a(v9c v9cVar, long j, boolean z, boolean[] zArr) {
        boolean[] zArr2;
        yh0[] yh0VarArr;
        boolean[] zArr3;
        c0a[] c0aVarArr;
        boolean z2;
        j94[] j94VarArr = (j94[]) v9cVar.d;
        int i = 0;
        while (true) {
            int i2 = v9cVar.b;
            zArr2 = this.i;
            boolean z3 = true;
            if (i >= i2) {
                break;
            }
            if (z || !v9cVar.p(this.o, i)) {
                z3 = false;
            }
            zArr2[i] = z3;
            i++;
        }
        int i3 = 0;
        while (true) {
            yh0VarArr = this.j;
            int length = yh0VarArr.length;
            zArr3 = zArr2;
            c0aVarArr = this.c;
            if (i3 >= length) {
                break;
            }
            if (yh0VarArr[i3].b == -2) {
                c0aVarArr[i3] = 0;
            }
            i3++;
            zArr2 = zArr3;
        }
        b();
        this.o = v9cVar;
        c();
        long c = this.a.c(j94VarArr, zArr3, c0aVarArr, zArr, j);
        for (int i4 = 0; i4 < yh0VarArr.length; i4++) {
            if (yh0VarArr[i4].b == -2 && this.o.q(i4)) {
                c0aVarArr[i4] = new Object();
            }
        }
        this.f = false;
        for (int i5 = 0; i5 < c0aVarArr.length; i5++) {
            if (c0aVarArr[i5] != 0) {
                u4f.p(v9cVar.q(i5));
                if (yh0VarArr[i5].b != -2) {
                    this.f = true;
                }
            } else {
                if (j94VarArr[i5] == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                u4f.p(z2);
            }
        }
        return c;
    }

    public final void b() {
        if (this.m == null) {
            int i = 0;
            while (true) {
                v9c v9cVar = this.o;
                if (i < v9cVar.b) {
                    boolean q = v9cVar.q(i);
                    j94 j94Var = ((j94[]) this.o.d)[i];
                    if (q && j94Var != null) {
                        j94Var.l();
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
                v9c v9cVar = this.o;
                if (i < v9cVar.b) {
                    boolean q = v9cVar.q(i);
                    j94 j94Var = ((j94[]) this.o.d)[i];
                    if (q && j94Var != null) {
                        j94Var.enable();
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
            j = this.a.s();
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

    public final void f(float f, uzb uzbVar, boolean z) {
        this.e = true;
        this.n = this.a.p();
        v9c j = j(f, uzbVar, z);
        ny6 ny6Var = this.g;
        long j2 = ny6Var.b;
        long j3 = ny6Var.e;
        if (j3 != -9223372036854775807L && j2 >= j3) {
            j2 = Math.max(0L, j3 - 1);
        }
        long a = a(j, j2, false, new boolean[this.j.length]);
        long j4 = this.p;
        ny6 ny6Var2 = this.g;
        this.p = (ny6Var2.b - a) + j4;
        this.g = ny6Var2.b(a, ny6Var2.c);
    }

    public final boolean g() {
        if (this.e) {
            if (!this.f || this.a.s() == Long.MIN_VALUE) {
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
        w47 w47Var = this.l;
        zp6 zp6Var = this.a;
        try {
            IdentityHashMap identityHashMap = w47Var.d;
            v47 v47Var = (v47) identityHashMap.remove(zp6Var);
            v47Var.getClass();
            v47Var.a.o(zp6Var);
            v47Var.c.remove(zp6Var.a);
            if (!identityHashMap.isEmpty()) {
                w47Var.c();
            }
            w47Var.d(v47Var);
        } catch (RuntimeException e) {
            vnd.d("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    public final v9c j(float f, uzb uzbVar, boolean z) {
        int i;
        mf3 mf3Var;
        boolean z2;
        int i2;
        int[] iArr;
        Context context;
        String str;
        mf3 mf3Var2;
        int i3;
        i94[] i94VarArr;
        String str2;
        int[] iArr2;
        m9c[] m9cVarArr;
        int[][][] iArr3;
        boolean z3;
        boolean z4;
        int i4;
        int i5;
        int[] iArr4;
        pc3 pc3Var;
        ig9 f2;
        ig9 f3;
        j94[] j94VarArr;
        boolean z5;
        boolean z6;
        boolean z7;
        ig9 ig9Var;
        int i6;
        boolean z8;
        qh9 qh9Var;
        zh0 paVar;
        int i7;
        int[] iArr5;
        double d;
        long j;
        String str3;
        Pair l;
        CaptioningManager captioningManager;
        Locale locale;
        Point point;
        Pair l2;
        Pair l3;
        int i8;
        boolean z9;
        Context context2;
        int i9;
        int[] iArr6;
        int i10;
        rf3 rf3Var = this.k;
        yh0[] yh0VarArr = this.j;
        m9c m9cVar = this.n;
        rf3Var.getClass();
        int i11 = 1;
        int[] iArr7 = new int[yh0VarArr.length + 1];
        int length = yh0VarArr.length + 1;
        l9c[][] l9cVarArr = new l9c[length];
        int[][][] iArr8 = new int[yh0VarArr.length + 1][];
        for (int i12 = 0; i12 < length; i12++) {
            int i13 = m9cVar.a;
            l9cVarArr[i12] = new l9c[i13];
            iArr8[i12] = new int[i13];
        }
        int length2 = yh0VarArr.length;
        int[] iArr9 = new int[length2];
        for (int i14 = 0; i14 < length2; i14++) {
            iArr9[i14] = yh0VarArr[i14].H();
        }
        int i15 = 0;
        while (i15 < m9cVar.a) {
            l9c a = m9cVar.a(i15);
            if (a.c == 5) {
                i9 = i11;
            } else {
                i9 = 0;
            }
            int length3 = yh0VarArr.length;
            int i16 = i11;
            int i17 = 0;
            int i18 = 0;
            while (i17 < yh0VarArr.length) {
                yh0 yh0Var = yh0VarArr[i17];
                m9c m9cVar2 = m9cVar;
                int[] iArr10 = iArr7;
                int i19 = 0;
                for (int i20 = 0; i20 < a.a; i20++) {
                    i19 = Math.max(i19, yh0Var.G(a.d[i20]) & 7);
                }
                if (iArr10[i17] == 0) {
                    i10 = i16;
                } else {
                    i10 = 0;
                }
                if (i19 > i18 || (i19 == i18 && i9 != 0 && i16 == 0 && i10 != 0)) {
                    i18 = i19;
                    i16 = i10;
                    length3 = i17;
                }
                i17++;
                m9cVar = m9cVar2;
                iArr7 = iArr10;
            }
            m9c m9cVar3 = m9cVar;
            int[] iArr11 = iArr7;
            if (length3 == yh0VarArr.length) {
                iArr6 = new int[a.a];
            } else {
                yh0 yh0Var2 = yh0VarArr[length3];
                int[] iArr12 = new int[a.a];
                for (int i21 = 0; i21 < a.a; i21++) {
                    iArr12[i21] = yh0Var2.G(a.d[i21]);
                }
                iArr6 = iArr12;
            }
            int i22 = iArr11[length3];
            l9cVarArr[length3][i22] = a;
            iArr8[length3][i22] = iArr6;
            iArr11[length3] = i22 + 1;
            i15++;
            m9cVar = m9cVar3;
            iArr7 = iArr11;
            i11 = i16;
        }
        int[] iArr13 = iArr7;
        int i23 = i11;
        m9c[] m9cVarArr2 = new m9c[yh0VarArr.length];
        String[] strArr = new String[yh0VarArr.length];
        int[] iArr14 = new int[yh0VarArr.length];
        for (int i24 = 0; i24 < yh0VarArr.length; i24++) {
            int i25 = iArr13[i24];
            m9cVarArr2[i24] = new m9c((l9c[]) dkc.V(i25, l9cVarArr[i24]));
            iArr8[i24] = (int[][]) dkc.V(i25, iArr8[i24]);
            strArr[i24] = yh0VarArr[i24].i();
            iArr14[i24] = yh0VarArr[i24].b;
        }
        int[] iArr15 = iArr14;
        yx4 yx4Var = new yx4(iArr15, m9cVarArr2, iArr9, iArr8, new m9c((l9c[]) dkc.V(iArr13[yh0VarArr.length], l9cVarArr[yh0VarArr.length])));
        rf3Var.h = Thread.currentThread();
        Boolean bool = rf3Var.k;
        if (bool == null && (context2 = rf3Var.d) != null) {
            bool = Boolean.valueOf(dkc.Q(context2));
            rf3Var.k = bool;
        }
        if (rf3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && rf3Var.i == null) {
            rf3Var.i = new awa(rf3Var.d, new hf3(rf3Var, (byte) 0), bool);
        }
        int i26 = yx4Var.a;
        i94[] i94VarArr2 = new i94[i26];
        rf3.c(yx4Var, rf3Var.g, i94VarArr2);
        rf3.a(yx4Var, rf3Var.g, i94VarArr2);
        rf3.b(yx4Var, rf3Var.g, i94VarArr2);
        mf3 mf3Var3 = rf3Var.g;
        Context context3 = rf3Var.d;
        int i27 = yx4Var.a;
        Pair e = rf3.e(i94VarArr2, i23);
        if (e == null) {
            int i28 = 0;
            while (true) {
                if (i28 < i27) {
                    if (2 == iArr15[i28] && m9cVarArr2[i28].a > 0) {
                        i8 = 2;
                        z9 = true;
                        break;
                    }
                    i28++;
                } else {
                    i8 = 2;
                    z9 = false;
                    break;
                }
            }
            i = i27;
            mf3Var = mf3Var3;
            i2 = i8;
            context = context3;
            iArr = iArr9;
            z2 = true;
            Pair l4 = rf3.l(1, yx4Var, iArr8, new og(rf3Var, mf3Var, z9, iArr9, (byte) 3), new g23((byte) 7));
            if (l4 != null) {
                i94VarArr2[((Integer) l4.second).intValue()] = (i94) l4.first;
            }
            e = l4;
        } else {
            i = i27;
            mf3Var = mf3Var3;
            z2 = true;
            i2 = 2;
            iArr = iArr9;
            context = context3;
        }
        if (e == null) {
            str = null;
        } else {
            i94 i94Var = (i94) e.first;
            str = i94Var.a.d[i94Var.b[0]].d;
        }
        Pair e2 = rf3.e(i94VarArr2, i2);
        Pair e3 = rf3.e(i94VarArr2, 4);
        if (e2 == null && e3 == null) {
            if (mf3Var.w.a == i2) {
                int i29 = i;
                mf3Var2 = mf3Var;
                i3 = i29;
                i94VarArr = i94VarArr2;
                str2 = str;
                l2 = null;
            } else {
                if (mf3Var.k && context != null) {
                    point = dkc.y(context);
                } else {
                    point = null;
                }
                i94VarArr = i94VarArr2;
                int i30 = i;
                mf3Var2 = mf3Var;
                i3 = i30;
                str2 = str;
                l2 = rf3.l(i2, yx4Var, iArr8, new gu(mf3Var2, str, iArr, point, (byte) 11), new g23((byte) 6));
            }
            if ((!mf3Var2.E && l2 != null) || mf3Var2.w.a == i2) {
                l3 = null;
            } else {
                l3 = rf3.l(4, yx4Var, iArr8, new yv2(mf3Var2, (byte) 19), new g23((byte) 5));
            }
            if (l3 != null) {
                i94VarArr[((Integer) l3.second).intValue()] = (i94) l3.first;
            } else if (l2 != null) {
                i94VarArr[((Integer) l2.second).intValue()] = (i94) l2.first;
            }
        } else {
            int i31 = i;
            mf3Var2 = mf3Var;
            i3 = i31;
            i94VarArr = i94VarArr2;
            str2 = str;
        }
        if (rf3.e(i94VarArr, 3) == null) {
            if (mf3Var2.w.a == 2) {
                l = null;
            } else {
                if (mf3Var2.B && context != null && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled() && (locale = captioningManager.getLocale()) != null) {
                    String str4 = dkc.a;
                    str3 = locale.toLanguageTag();
                } else {
                    str3 = null;
                }
                l = rf3.l(3, yx4Var, iArr8, new gw2(mf3Var2, str2, str3, (byte) 5), new g23((byte) 8));
            }
            if (l != null) {
                i94VarArr[((Integer) l.second).intValue()] = (i94) l.first;
            }
        }
        int a2 = ez6.a(0, 0, 0, 0);
        if (mf3Var2.w.a == 2) {
            iArr2 = iArr15;
            m9cVarArr = m9cVarArr2;
            iArr3 = iArr8;
        } else {
            int i32 = kt5.c;
            ?? qs5Var = new qs5(4);
            int i33 = 0;
            while (i33 < i26) {
                i94 i94Var2 = i94VarArr[i33];
                if (i94Var2 != null) {
                    l9c l9cVar = i94Var2.a;
                    if (!mf3Var2.E0.get(i33)) {
                        i5 = i33;
                        if (!mf3Var2.I.contains(Integer.valueOf(l9cVar.c))) {
                            qs5Var.f(l9cVar.b);
                            int i34 = 0;
                            while (true) {
                                int[] iArr16 = i94Var2.b;
                                iArr4 = iArr15;
                                if (i34 < iArr16.length) {
                                    String str5 = l9cVar.d[iArr16[i34]].n;
                                    if (str5 != null) {
                                        qs5Var.c(str5);
                                    }
                                    i34++;
                                    iArr15 = iArr4;
                                }
                            }
                            i33 = i5 + 1;
                            iArr15 = iArr4;
                        }
                        iArr4 = iArr15;
                        i33 = i5 + 1;
                        iArr15 = iArr4;
                    }
                }
                i5 = i33;
                iArr4 = iArr15;
                i33 = i5 + 1;
                iArr15 = iArr4;
            }
            iArr2 = iArr15;
            kt5 g = qs5Var.g();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int i35 = 0;
            while (i35 < i3) {
                if (iArr2[i35] != 5) {
                    i4 = i35;
                } else {
                    m9c m9cVar4 = m9cVarArr2[i35];
                    i4 = i35;
                    int i36 = 0;
                    while (i36 < m9cVar4.a) {
                        l9c a3 = m9cVar4.a(i36);
                        arrayList.add(a3);
                        m9c[] m9cVarArr3 = m9cVarArr2;
                        int[] iArr17 = (int[]) iArr8[i4][i36].clone();
                        m9c m9cVar5 = m9cVar4;
                        int[][][] iArr18 = iArr8;
                        for (int i37 = 0; i37 < iArr17.length; i37++) {
                            String str6 = a3.d[i37].n;
                            if (str6 != null && !g.contains(str6)) {
                                iArr17[i37] = a2;
                            }
                        }
                        arrayList2.add(iArr17);
                        i36++;
                        m9cVar4 = m9cVar5;
                        m9cVarArr2 = m9cVarArr3;
                        iArr8 = iArr18;
                    }
                }
                i35 = i4 + 1;
                m9cVarArr2 = m9cVarArr2;
                iArr8 = iArr8;
            }
            m9cVarArr = m9cVarArr2;
            iArr3 = iArr8;
            int size = arrayList.size();
            l9c[] l9cVarArr2 = new l9c[size];
            if (arrayList.size() == size) {
                z3 = true;
            } else {
                z3 = false;
            }
            u4f.p(z3);
            arrayList.toArray(l9cVarArr2);
            m9c m9cVar6 = new m9c(l9cVarArr2);
            int size2 = arrayList2.size();
            int[][] iArr19 = new int[size2];
            if (arrayList2.size() == size2) {
                z4 = true;
            } else {
                z4 = false;
            }
            u4f.p(z4);
            arrayList2.toArray(iArr19);
            for (int i38 = 0; i38 < i3; i38++) {
                if (iArr2[i38] == 5) {
                    i94 k = rf3.k(m9cVar6, iArr19, mf3Var2);
                    i94VarArr[i38] = k;
                    if (k == null) {
                        break;
                    }
                    Arrays.fill(iArr19[m9cVar6.b(k.a)], a2);
                }
            }
        }
        for (int i39 = 0; i39 < i3; i39++) {
            int i40 = iArr2[i39];
            if (i40 != 2 && i40 != 1 && i40 != 3 && i40 != 4 && i40 != 5 && i94VarArr[i39] == null) {
                i94VarArr[i39] = rf3.k(m9cVarArr[i39], iArr3[i39], mf3Var2);
            }
        }
        rf3.c(yx4Var, rf3Var.g, i94VarArr);
        rf3.a(yx4Var, rf3Var.g, i94VarArr);
        rf3.b(yx4Var, rf3Var.g, i94VarArr);
        rif rifVar = rf3Var.e;
        pc3 pc3Var2 = rf3Var.b;
        pc3Var2.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (i94 i94Var3 : i94VarArr) {
            if (i94Var3 != null && i94Var3.b.length > 1) {
                vs5 p = ys5.p();
                p.c(new oa(0L, 0L));
                arrayList3.add(p);
            } else {
                arrayList3.add(null);
            }
        }
        int length4 = i94VarArr.length;
        long[][] jArr = new long[length4];
        for (int i41 = 0; i41 < i94VarArr.length; i41++) {
            i94 i94Var4 = i94VarArr[i41];
            if (i94Var4 == null) {
                jArr[i41] = new long[0];
            } else {
                int[] iArr20 = i94Var4.b;
                jArr[i41] = new long[iArr20.length];
                for (int i42 = 0; i42 < iArr20.length; i42++) {
                    long j2 = i94Var4.a.d[iArr20[i42]].k;
                    long[] jArr2 = jArr[i41];
                    if (j2 == -1) {
                        j2 = 0;
                    }
                    jArr2[i42] = j2;
                }
                Arrays.sort(jArr[i41]);
            }
        }
        int[] iArr21 = new int[length4];
        long[] jArr3 = new long[length4];
        for (int i43 = 0; i43 < length4; i43++) {
            long[] jArr4 = jArr[i43];
            if (jArr4.length == 0) {
                j = 0;
            } else {
                j = jArr4[0];
            }
            jArr3[i43] = j;
        }
        pa.v(arrayList3, jArr3);
        z4e.b(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(jp7.b);
        ?? obj = new Object();
        z4e.b(2, "expectedValuesPerKey");
        yn7 yn7Var = new yn7(treeMap);
        yn7Var.h = obj;
        int i44 = 0;
        loop13: while (true) {
            if (i44 < length4) {
                long[] jArr5 = jArr[i44];
                if (jArr5.length <= 1) {
                    pc3Var = pc3Var2;
                    i7 = length4;
                    iArr5 = iArr21;
                } else {
                    int length5 = jArr5.length;
                    double[] dArr = new double[length5];
                    pc3Var = pc3Var2;
                    int i45 = 0;
                    while (true) {
                        long[] jArr6 = jArr[i44];
                        i7 = length4;
                        double d2 = 0.0d;
                        iArr5 = iArr21;
                        if (i45 >= jArr6.length) {
                            break;
                        }
                        long j3 = jArr6[i45];
                        if (j3 != -1) {
                            d2 = Math.log(j3);
                        }
                        dArr[i45] = d2;
                        i45++;
                        length4 = i7;
                        iArr21 = iArr5;
                    }
                    int i46 = length5 - 1;
                    double d3 = dArr[i46] - dArr[0];
                    int i47 = 0;
                    while (i47 < i46) {
                        double d4 = dArr[i47];
                        int i48 = i47 + 1;
                        double d5 = (d4 + dArr[i48]) * 0.5d;
                        if (d3 == 0.0d) {
                            d = 1.0d;
                        } else {
                            d = (d5 - dArr[0]) / d3;
                        }
                        Double valueOf = Double.valueOf(d);
                        Integer valueOf2 = Integer.valueOf(i44);
                        double d6 = d3;
                        Map map = yn7Var.e;
                        Collection collection = (Collection) map.get(valueOf);
                        if (collection == null) {
                            Collection m = yn7Var.m();
                            if (m.add(valueOf2)) {
                                yn7Var.f++;
                                map.put(valueOf, m);
                            } else {
                                s37.b("New Collection violated the Collection spec");
                                f2 = null;
                                break loop13;
                            }
                        } else if (collection.add(valueOf2)) {
                            yn7Var.f++;
                        }
                        i47 = i48;
                        d3 = d6;
                    }
                    continue;
                }
                i44++;
                length4 = i7;
                iArr21 = iArr5;
                pc3Var2 = pc3Var;
            } else {
                pc3Var = pc3Var2;
                int[] iArr22 = iArr21;
                Collection collection2 = yn7Var.c;
                if (collection2 == null) {
                    collection2 = new q3(yn7Var, (byte) 1);
                    yn7Var.c = collection2;
                }
                ys5 q = ys5.q(collection2);
                for (int i49 = 0; i49 < q.size(); i49++) {
                    int intValue = ((Integer) q.get(i49)).intValue();
                    int i50 = iArr22[intValue] + 1;
                    iArr22[intValue] = i50;
                    jArr3[intValue] = jArr[intValue][i50];
                    pa.v(arrayList3, jArr3);
                }
                for (int i51 = 0; i51 < i94VarArr.length; i51++) {
                    if (arrayList3.get(i51) != null) {
                        jArr3[i51] = jArr3[i51] << 1;
                    }
                }
                pa.v(arrayList3, jArr3);
                vs5 p2 = ys5.p();
                for (int i52 = 0; i52 < arrayList3.size(); i52++) {
                    vs5 vs5Var = (vs5) arrayList3.get(i52);
                    if (vs5Var == null) {
                        f3 = ig9.e;
                    } else {
                        f3 = vs5Var.f();
                    }
                    p2.c(f3);
                }
                f2 = p2.f();
            }
        }
        j94[] j94VarArr2 = new j94[i94VarArr.length];
        for (int i53 = 0; i53 < i94VarArr.length; i53++) {
            i94 i94Var5 = i94VarArr[i53];
            if (i94Var5 != null) {
                int[] iArr23 = i94Var5.b;
                if (iArr23.length != 0) {
                    int length6 = iArr23.length;
                    l9c l9cVar2 = i94Var5.a;
                    if (length6 == 1) {
                        paVar = new zh0(0, l9cVar2, new int[]{iArr23[0]});
                    } else {
                        paVar = new pa(l9cVar2, iArr23, pc3Var, 10000L, 25000L, 25000L, (ys5) f2.get(i53));
                    }
                    j94VarArr2[i53] = paVar;
                }
            }
        }
        qh9[] qh9VarArr = new qh9[i26];
        for (int i54 = 0; i54 < i26; i54++) {
            int i55 = ((int[]) yx4Var.b)[i54];
            if (!rf3Var.g.E0.get(i54) && !rf3Var.g.I.contains(Integer.valueOf(i55)) && (((int[]) yx4Var.b)[i54] == -2 || j94VarArr2[i54] != null)) {
                qh9Var = qh9.c;
            } else {
                qh9Var = null;
            }
            qh9VarArr[i54] = qh9Var;
        }
        rf3Var.g.getClass();
        mf3 mf3Var4 = rf3Var.g;
        if (mf3Var4.w.a != 0) {
            int i56 = 0;
            int i57 = 0;
            int i58 = -1;
            while (true) {
                if (i56 < yx4Var.a) {
                    int i59 = ((int[]) yx4Var.b)[i56];
                    j94 j94Var = j94VarArr2[i56];
                    if (i59 != 1) {
                        if (j94Var != null) {
                            break;
                        }
                    } else if (j94Var != null && j94Var.length() == 1) {
                        if (rf3.j(mf3Var4, iArr3[i56][((m9c[]) yx4Var.c)[i56].b(j94Var.c())][j94Var.j(0)], j94Var.n())) {
                            i57++;
                            i58 = i56;
                        }
                    }
                    i56++;
                } else if (i57 == 1) {
                    if (mf3Var4.w.b) {
                        i6 = 1;
                    } else {
                        i6 = 2;
                    }
                    qh9 qh9Var2 = qh9VarArr[i58];
                    if (qh9Var2 != null && qh9Var2.b) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    qh9VarArr[i58] = new qh9(i6, z8);
                }
            }
        }
        Pair create = Pair.create(qh9VarArr, j94VarArr2);
        j94[] j94VarArr3 = (j94[]) create.second;
        int length7 = j94VarArr3.length;
        List[] listArr = new List[length7];
        for (int i60 = 0; i60 < j94VarArr3.length; i60++) {
            j94 j94Var2 = j94VarArr3[i60];
            if (j94Var2 != null) {
                ig9Var = ys5.u(j94Var2);
            } else {
                ws5 ws5Var = ys5.b;
                ig9Var = ig9.e;
            }
            listArr[i60] = ig9Var;
        }
        ?? qs5Var2 = new qs5(4);
        int i61 = 0;
        while (true) {
            int i62 = yx4Var.a;
            m9c[] m9cVarArr4 = (m9c[]) yx4Var.c;
            if (i61 >= i62) {
                break;
            }
            m9c m9cVar7 = m9cVarArr4[i61];
            int i63 = 0;
            while (i63 < m9cVar7.a) {
                l9c a4 = m9cVar7.a(i63);
                int i64 = m9cVarArr4[i61].a(i63).a;
                int[] iArr24 = new int[i64];
                int i65 = 0;
                int i66 = 0;
                while (i66 < i64) {
                    List[] listArr2 = listArr;
                    if ((((int[][][]) yx4Var.e)[i61][i63][i66] & 7) == 4) {
                        iArr24[i65] = i66;
                        i65++;
                    }
                    i66++;
                    listArr = listArr2;
                }
                List[] listArr3 = listArr;
                int[] copyOf = Arrays.copyOf(iArr24, i65);
                int i67 = 16;
                int i68 = i61;
                String str7 = null;
                int i69 = 0;
                boolean z10 = false;
                int i70 = 0;
                while (i69 < copyOf.length) {
                    int[] iArr25 = copyOf;
                    String str8 = m9cVarArr4[i68].a(i63).d[copyOf[i69]].t;
                    int i71 = i70 + 1;
                    if (i70 == 0) {
                        str7 = str8;
                    } else {
                        z10 |= !Objects.equals(str7, str8);
                    }
                    i67 = Math.min(i67, ((int[][][]) yx4Var.e)[i68][i63][i69] & 24);
                    i69++;
                    i70 = i71;
                    copyOf = iArr25;
                }
                if (z10) {
                    i67 = Math.min(i67, ((int[]) yx4Var.d)[i68]);
                }
                if (i67 != 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                int i72 = a4.a;
                int[] iArr26 = new int[i72];
                boolean[] zArr = new boolean[i72];
                int i73 = 0;
                while (i73 < a4.a) {
                    iArr26[i73] = ((int[][][]) yx4Var.e)[i68][i63][i73] & 7;
                    int i74 = 0;
                    boolean z11 = false;
                    while (i74 < length7) {
                        List list = listArr3[i74];
                        int i75 = length7;
                        m9c m9cVar8 = m9cVar7;
                        int i76 = 0;
                        while (true) {
                            if (i76 < list.size()) {
                                j94 j94Var3 = (j94) list.get(i76);
                                int i77 = i76;
                                if (j94Var3.c().equals(a4) && j94Var3.u(i73) != -1) {
                                    z11 = true;
                                    break;
                                }
                                i76 = i77 + 1;
                            }
                        }
                        i74++;
                        length7 = i75;
                        m9cVar7 = m9cVar8;
                    }
                    zArr[i73] = z11;
                    i73++;
                    m9cVar7 = m9cVar7;
                }
                qs5Var2.c(new w9c(a4, z7, iArr26, zArr));
                i63++;
                listArr = listArr3;
                i61 = i68;
                length7 = length7;
                m9cVar7 = m9cVar7;
            }
            i61++;
        }
        m9c m9cVar9 = (m9c) yx4Var.f;
        for (int i78 = 0; i78 < m9cVar9.a; i78++) {
            l9c a5 = m9cVar9.a(i78);
            int[] iArr27 = new int[a5.a];
            Arrays.fill(iArr27, 0);
            qs5Var2.c(new w9c(a5, false, iArr27, new boolean[a5.a]));
        }
        v9c v9cVar = new v9c((qh9[]) create.first, (j94[]) create.second, new x9c(qs5Var2.f()), yx4Var);
        for (int i79 = 0; i79 < v9cVar.b; i79++) {
            boolean q2 = v9cVar.q(i79);
            j94[] j94VarArr4 = (j94[]) v9cVar.d;
            if (q2) {
                if (j94VarArr4[i79] == null && this.j[i79].b != -2) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                u4f.p(z6);
            } else {
                if (j94VarArr4[i79] == null) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                u4f.p(z5);
            }
        }
        for (j94 j94Var4 : (j94[]) v9cVar.d) {
            if (j94Var4 != null) {
                j94Var4.q(f);
                j94Var4.h(z);
            }
        }
        return v9cVar;
    }
}
