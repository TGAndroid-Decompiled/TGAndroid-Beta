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
public final class d07 {
    public final bs6 a;
    public final Object b;
    public final x1a[] c;
    public boolean d;
    public boolean e;
    public boolean f;
    public e07 g;
    public final boolean[] h;
    public final boolean[] i;
    public final ei0[] j;
    public final hg3 k;
    public final m67 l;
    public d07 m;
    public acc n;
    public jcc o;
    public long p;

    public d07(ei0[] ei0VarArr, long j, hg3 hg3Var, v37 v37Var, m67 m67Var, e07 e07Var, jcc jccVar) {
        this.j = ei0VarArr;
        this.p = j;
        this.k = hg3Var;
        this.l = m67Var;
        z57 z57Var = e07Var.a;
        Object obj = z57Var.a;
        this.b = obj;
        this.g = e07Var;
        this.n = acc.d;
        this.o = jccVar;
        this.c = new x1a[ei0VarArr.length];
        this.h = new boolean[ei0VarArr.length];
        this.i = new boolean[ei0VarArr.length];
        long j2 = e07Var.b;
        m67Var.getClass();
        int i = lp8.n;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        z57 a = z57Var.a(pair.second);
        l67 l67Var = (l67) m67Var.e.get(obj2);
        l67Var.getClass();
        m67Var.h.add(l67Var);
        k67 k67Var = (k67) m67Var.g.get(l67Var);
        if (k67Var != null) {
            k67Var.a.f(k67Var.b);
        }
        l67Var.c.add(a);
        bs6 c = l67Var.a.c(a, v37Var, j2);
        m67Var.d.put(c, l67Var);
        m67Var.c();
        this.a = c;
    }

    public final long a(jcc jccVar, long j, boolean z, boolean[] zArr) {
        boolean[] zArr2;
        ei0[] ei0VarArr;
        boolean[] zArr3;
        x1a[] x1aVarArr;
        boolean z2;
        ca4[] ca4VarArr = (ca4[]) jccVar.d;
        int i = 0;
        while (true) {
            int i2 = jccVar.b;
            zArr2 = this.i;
            boolean z3 = true;
            if (i >= i2) {
                break;
            }
            if (z || !jccVar.p(this.o, i)) {
                z3 = false;
            }
            zArr2[i] = z3;
            i++;
        }
        int i3 = 0;
        while (true) {
            ei0VarArr = this.j;
            int length = ei0VarArr.length;
            zArr3 = zArr2;
            x1aVarArr = this.c;
            if (i3 >= length) {
                break;
            }
            if (ei0VarArr[i3].b == -2) {
                x1aVarArr[i3] = 0;
            }
            i3++;
            zArr2 = zArr3;
        }
        b();
        this.o = jccVar;
        c();
        long e = this.a.e(ca4VarArr, zArr3, x1aVarArr, zArr, j);
        for (int i4 = 0; i4 < ei0VarArr.length; i4++) {
            if (ei0VarArr[i4].b == -2 && this.o.q(i4)) {
                x1aVarArr[i4] = new Object();
            }
        }
        this.f = false;
        for (int i5 = 0; i5 < x1aVarArr.length; i5++) {
            if (x1aVarArr[i5] != 0) {
                k7f.p(jccVar.q(i5));
                if (ei0VarArr[i5].b != -2) {
                    this.f = true;
                }
            } else {
                if (ca4VarArr[i5] == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                k7f.p(z2);
            }
        }
        return e;
    }

    public final void b() {
        if (this.m == null) {
            int i = 0;
            while (true) {
                jcc jccVar = this.o;
                if (i < jccVar.b) {
                    boolean q = jccVar.q(i);
                    ca4 ca4Var = ((ca4[]) this.o.d)[i];
                    if (q && ca4Var != null) {
                        ca4Var.l();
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
                jcc jccVar = this.o;
                if (i < jccVar.b) {
                    boolean q = jccVar.q(i);
                    ca4 ca4Var = ((ca4[]) this.o.d)[i];
                    if (q && ca4Var != null) {
                        ca4Var.enable();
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

    public final void f(float f, h2c h2cVar, boolean z) {
        this.e = true;
        this.n = this.a.s();
        jcc j = j(f, h2cVar, z);
        e07 e07Var = this.g;
        long j2 = e07Var.b;
        long j3 = e07Var.e;
        if (j3 != -9223372036854775807L && j2 >= j3) {
            j2 = Math.max(0L, j3 - 1);
        }
        long a = a(j, j2, false, new boolean[this.j.length]);
        long j4 = this.p;
        e07 e07Var2 = this.g;
        this.p = (e07Var2.b - a) + j4;
        this.g = e07Var2.b(a, e07Var2.c);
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
        m67 m67Var = this.l;
        bs6 bs6Var = this.a;
        try {
            IdentityHashMap identityHashMap = m67Var.d;
            l67 l67Var = (l67) identityHashMap.remove(bs6Var);
            l67Var.getClass();
            l67Var.a.o(bs6Var);
            l67Var.c.remove(bs6Var.a);
            if (!identityHashMap.isEmpty()) {
                m67Var.c();
            }
            m67Var.d(l67Var);
        } catch (RuntimeException e) {
            jqd.d("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    public final jcc j(float f, h2c h2cVar, boolean z) {
        int i;
        cg3 cg3Var;
        boolean z2;
        int i2;
        int[] iArr;
        Context context;
        String str;
        cg3 cg3Var2;
        int i3;
        ba4[] ba4VarArr;
        String str2;
        int[] iArr2;
        acc[] accVarArr;
        int[][][] iArr3;
        boolean z3;
        boolean z4;
        int i4;
        int i5;
        int[] iArr4;
        gd3 gd3Var;
        ii9 f2;
        ii9 f3;
        ca4[] ca4VarArr;
        boolean z5;
        boolean z6;
        boolean z7;
        ii9 ii9Var;
        int i6;
        boolean z8;
        pj9 pj9Var;
        fi0 qaVar;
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
        hg3 hg3Var = this.k;
        ei0[] ei0VarArr = this.j;
        acc accVar = this.n;
        hg3Var.getClass();
        int i11 = 1;
        int[] iArr7 = new int[ei0VarArr.length + 1];
        int length = ei0VarArr.length + 1;
        zbc[][] zbcVarArr = new zbc[length];
        int[][][] iArr8 = new int[ei0VarArr.length + 1][];
        for (int i12 = 0; i12 < length; i12++) {
            int i13 = accVar.a;
            zbcVarArr[i12] = new zbc[i13];
            iArr8[i12] = new int[i13];
        }
        int length2 = ei0VarArr.length;
        int[] iArr9 = new int[length2];
        for (int i14 = 0; i14 < length2; i14++) {
            iArr9[i14] = ei0VarArr[i14].H();
        }
        int i15 = 0;
        while (i15 < accVar.a) {
            zbc a = accVar.a(i15);
            if (a.c == 5) {
                i9 = i11;
            } else {
                i9 = 0;
            }
            int length3 = ei0VarArr.length;
            int i16 = i11;
            int i17 = 0;
            int i18 = 0;
            while (i17 < ei0VarArr.length) {
                ei0 ei0Var = ei0VarArr[i17];
                acc accVar2 = accVar;
                int[] iArr10 = iArr7;
                int i19 = 0;
                for (int i20 = 0; i20 < a.a; i20++) {
                    i19 = Math.max(i19, ei0Var.G(a.d[i20]) & 7);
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
                accVar = accVar2;
                iArr7 = iArr10;
            }
            acc accVar3 = accVar;
            int[] iArr11 = iArr7;
            if (length3 == ei0VarArr.length) {
                iArr6 = new int[a.a];
            } else {
                ei0 ei0Var2 = ei0VarArr[length3];
                int[] iArr12 = new int[a.a];
                for (int i21 = 0; i21 < a.a; i21++) {
                    iArr12[i21] = ei0Var2.G(a.d[i21]);
                }
                iArr6 = iArr12;
            }
            int i22 = iArr11[length3];
            zbcVarArr[length3][i22] = a;
            iArr8[length3][i22] = iArr6;
            iArr11[length3] = i22 + 1;
            i15++;
            accVar = accVar3;
            iArr7 = iArr11;
            i11 = i16;
        }
        int[] iArr13 = iArr7;
        int i23 = i11;
        acc[] accVarArr2 = new acc[ei0VarArr.length];
        String[] strArr = new String[ei0VarArr.length];
        int[] iArr14 = new int[ei0VarArr.length];
        for (int i24 = 0; i24 < ei0VarArr.length; i24++) {
            int i25 = iArr13[i24];
            accVarArr2[i24] = new acc((zbc[]) nmc.V(i25, zbcVarArr[i24]));
            iArr8[i24] = (int[][]) nmc.V(i25, iArr8[i24]);
            strArr[i24] = ei0VarArr[i24].l();
            iArr14[i24] = ei0VarArr[i24].b;
        }
        int[] iArr15 = iArr14;
        qy4 qy4Var = new qy4(iArr15, accVarArr2, iArr9, iArr8, new acc((zbc[]) nmc.V(iArr13[ei0VarArr.length], zbcVarArr[ei0VarArr.length])));
        hg3Var.h = Thread.currentThread();
        Boolean bool = hg3Var.k;
        if (bool == null && (context2 = hg3Var.d) != null) {
            bool = Boolean.valueOf(nmc.Q(context2));
            hg3Var.k = bool;
        }
        if (hg3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && hg3Var.i == null) {
            hg3Var.i = new cya(hg3Var.d, new xf3(hg3Var, (byte) 0), bool);
        }
        int i26 = qy4Var.a;
        ba4[] ba4VarArr2 = new ba4[i26];
        hg3.c(qy4Var, hg3Var.g, ba4VarArr2);
        hg3.a(qy4Var, hg3Var.g, ba4VarArr2);
        hg3.b(qy4Var, hg3Var.g, ba4VarArr2);
        cg3 cg3Var3 = hg3Var.g;
        Context context3 = hg3Var.d;
        int i27 = qy4Var.a;
        Pair e = hg3.e(ba4VarArr2, i23);
        if (e == null) {
            int i28 = 0;
            while (true) {
                if (i28 < i27) {
                    if (2 == iArr15[i28] && accVarArr2[i28].a > 0) {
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
            cg3Var = cg3Var3;
            i2 = i8;
            context = context3;
            iArr = iArr9;
            z2 = true;
            Pair l4 = hg3.l(1, qy4Var, iArr8, new ug(hg3Var, cg3Var, z9, iArr9, (byte) 3), new v23((byte) 7));
            if (l4 != null) {
                ba4VarArr2[((Integer) l4.second).intValue()] = (ba4) l4.first;
            }
            e = l4;
        } else {
            i = i27;
            cg3Var = cg3Var3;
            z2 = true;
            i2 = 2;
            iArr = iArr9;
            context = context3;
        }
        if (e == null) {
            str = null;
        } else {
            ba4 ba4Var = (ba4) e.first;
            str = ba4Var.a.d[ba4Var.b[0]].d;
        }
        Pair e2 = hg3.e(ba4VarArr2, i2);
        Pair e3 = hg3.e(ba4VarArr2, 4);
        if (e2 == null && e3 == null) {
            if (cg3Var.w.a == i2) {
                int i29 = i;
                cg3Var2 = cg3Var;
                i3 = i29;
                ba4VarArr = ba4VarArr2;
                str2 = str;
                l2 = null;
            } else {
                if (cg3Var.k && context != null) {
                    point = nmc.y(context);
                } else {
                    point = null;
                }
                ba4VarArr = ba4VarArr2;
                int i30 = i;
                cg3Var2 = cg3Var;
                i3 = i30;
                str2 = str;
                l2 = hg3.l(i2, qy4Var, iArr8, new mu(cg3Var2, str, iArr, point, (byte) 11), new v23((byte) 6));
            }
            if ((!cg3Var2.E && l2 != null) || cg3Var2.w.a == i2) {
                l3 = null;
            } else {
                l3 = hg3.l(4, qy4Var, iArr8, new ow2(cg3Var2, (byte) 19), new v23((byte) 5));
            }
            if (l3 != null) {
                ba4VarArr[((Integer) l3.second).intValue()] = (ba4) l3.first;
            } else if (l2 != null) {
                ba4VarArr[((Integer) l2.second).intValue()] = (ba4) l2.first;
            }
        } else {
            int i31 = i;
            cg3Var2 = cg3Var;
            i3 = i31;
            ba4VarArr = ba4VarArr2;
            str2 = str;
        }
        if (hg3.e(ba4VarArr, 3) == null) {
            if (cg3Var2.w.a == 2) {
                l = null;
            } else {
                if (cg3Var2.B && context != null && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled() && (locale = captioningManager.getLocale()) != null) {
                    String str4 = nmc.a;
                    str3 = locale.toLanguageTag();
                } else {
                    str3 = null;
                }
                l = hg3.l(3, qy4Var, iArr8, new ww2(cg3Var2, str2, str3, (byte) 5), new v23((byte) 8));
            }
            if (l != null) {
                ba4VarArr[((Integer) l.second).intValue()] = (ba4) l.first;
            }
        }
        int a2 = d37.a(0, 0, 0, 0);
        if (cg3Var2.w.a == 2) {
            iArr2 = iArr15;
            accVarArr = accVarArr2;
            iArr3 = iArr8;
        } else {
            int i32 = kv5.c;
            ?? qu5Var = new qu5(4);
            int i33 = 0;
            while (i33 < i26) {
                ba4 ba4Var2 = ba4VarArr[i33];
                if (ba4Var2 != null) {
                    zbc zbcVar = ba4Var2.a;
                    if (!cg3Var2.E0.get(i33)) {
                        i5 = i33;
                        if (!cg3Var2.I.contains(Integer.valueOf(zbcVar.c))) {
                            qu5Var.f(zbcVar.b);
                            int i34 = 0;
                            while (true) {
                                int[] iArr16 = ba4Var2.b;
                                iArr4 = iArr15;
                                if (i34 < iArr16.length) {
                                    String str5 = zbcVar.d[iArr16[i34]].n;
                                    if (str5 != null) {
                                        qu5Var.c(str5);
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
            kv5 g = qu5Var.g();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int i35 = 0;
            while (i35 < i3) {
                if (iArr2[i35] != 5) {
                    i4 = i35;
                } else {
                    acc accVar4 = accVarArr2[i35];
                    i4 = i35;
                    int i36 = 0;
                    while (i36 < accVar4.a) {
                        zbc a3 = accVar4.a(i36);
                        arrayList.add(a3);
                        acc[] accVarArr3 = accVarArr2;
                        int[] iArr17 = (int[]) iArr8[i4][i36].clone();
                        acc accVar5 = accVar4;
                        int[][][] iArr18 = iArr8;
                        for (int i37 = 0; i37 < iArr17.length; i37++) {
                            String str6 = a3.d[i37].n;
                            if (str6 != null && !g.contains(str6)) {
                                iArr17[i37] = a2;
                            }
                        }
                        arrayList2.add(iArr17);
                        i36++;
                        accVar4 = accVar5;
                        accVarArr2 = accVarArr3;
                        iArr8 = iArr18;
                    }
                }
                i35 = i4 + 1;
                accVarArr2 = accVarArr2;
                iArr8 = iArr8;
            }
            accVarArr = accVarArr2;
            iArr3 = iArr8;
            int size = arrayList.size();
            zbc[] zbcVarArr2 = new zbc[size];
            if (arrayList.size() == size) {
                z3 = true;
            } else {
                z3 = false;
            }
            k7f.p(z3);
            arrayList.toArray(zbcVarArr2);
            acc accVar6 = new acc(zbcVarArr2);
            int size2 = arrayList2.size();
            int[][] iArr19 = new int[size2];
            if (arrayList2.size() == size2) {
                z4 = true;
            } else {
                z4 = false;
            }
            k7f.p(z4);
            arrayList2.toArray(iArr19);
            for (int i38 = 0; i38 < i3; i38++) {
                if (iArr2[i38] == 5) {
                    ba4 k = hg3.k(accVar6, iArr19, cg3Var2);
                    ba4VarArr[i38] = k;
                    if (k == null) {
                        break;
                    }
                    Arrays.fill(iArr19[accVar6.b(k.a)], a2);
                }
            }
        }
        for (int i39 = 0; i39 < i3; i39++) {
            int i40 = iArr2[i39];
            if (i40 != 2 && i40 != 1 && i40 != 3 && i40 != 4 && i40 != 5 && ba4VarArr[i39] == null) {
                ba4VarArr[i39] = hg3.k(accVarArr[i39], iArr3[i39], cg3Var2);
            }
        }
        hg3.c(qy4Var, hg3Var.g, ba4VarArr);
        hg3.a(qy4Var, hg3Var.g, ba4VarArr);
        hg3.b(qy4Var, hg3Var.g, ba4VarArr);
        elf elfVar = hg3Var.e;
        gd3 gd3Var2 = hg3Var.b;
        gd3Var2.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (ba4 ba4Var3 : ba4VarArr) {
            if (ba4Var3 != null && ba4Var3.b.length > 1) {
                vu5 p = yu5.p();
                p.c(new pa(0L, 0L));
                arrayList3.add(p);
            } else {
                arrayList3.add(null);
            }
        }
        int length4 = ba4VarArr.length;
        long[][] jArr = new long[length4];
        for (int i41 = 0; i41 < ba4VarArr.length; i41++) {
            ba4 ba4Var4 = ba4VarArr[i41];
            if (ba4Var4 == null) {
                jArr[i41] = new long[0];
            } else {
                int[] iArr20 = ba4Var4.b;
                jArr[i41] = new long[iArr20.length];
                for (int i42 = 0; i42 < iArr20.length; i42++) {
                    long j2 = ba4Var4.a.d[iArr20[i42]].k;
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
        qa.v(arrayList3, jArr3);
        s7e.b(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(dr7.b);
        ?? obj = new Object();
        s7e.b(2, "expectedValuesPerKey");
        rp7 rp7Var = new rp7(treeMap);
        rp7Var.h = obj;
        int i44 = 0;
        loop13: while (true) {
            if (i44 < length4) {
                long[] jArr5 = jArr[i44];
                if (jArr5.length <= 1) {
                    gd3Var = gd3Var2;
                    i7 = length4;
                    iArr5 = iArr21;
                } else {
                    int length5 = jArr5.length;
                    double[] dArr = new double[length5];
                    gd3Var = gd3Var2;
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
                        Map map = rp7Var.e;
                        Collection collection = (Collection) map.get(valueOf);
                        if (collection == null) {
                            Collection m = rp7Var.m();
                            if (m.add(valueOf2)) {
                                rp7Var.f++;
                                map.put(valueOf, m);
                            } else {
                                i57.a("New Collection violated the Collection spec");
                                f2 = null;
                                break loop13;
                            }
                        } else if (collection.add(valueOf2)) {
                            rp7Var.f++;
                        }
                        i47 = i48;
                        d3 = d6;
                    }
                    continue;
                }
                i44++;
                length4 = i7;
                iArr21 = iArr5;
                gd3Var2 = gd3Var;
            } else {
                gd3Var = gd3Var2;
                int[] iArr22 = iArr21;
                Collection collection2 = rp7Var.c;
                if (collection2 == null) {
                    collection2 = new q3(rp7Var, (byte) 1);
                    rp7Var.c = collection2;
                }
                yu5 q = yu5.q(collection2);
                for (int i49 = 0; i49 < q.size(); i49++) {
                    int intValue = ((Integer) q.get(i49)).intValue();
                    int i50 = iArr22[intValue] + 1;
                    iArr22[intValue] = i50;
                    jArr3[intValue] = jArr[intValue][i50];
                    qa.v(arrayList3, jArr3);
                }
                for (int i51 = 0; i51 < ba4VarArr.length; i51++) {
                    if (arrayList3.get(i51) != null) {
                        jArr3[i51] = jArr3[i51] << 1;
                    }
                }
                qa.v(arrayList3, jArr3);
                vu5 p2 = yu5.p();
                for (int i52 = 0; i52 < arrayList3.size(); i52++) {
                    vu5 vu5Var = (vu5) arrayList3.get(i52);
                    if (vu5Var == null) {
                        f3 = ii9.e;
                    } else {
                        f3 = vu5Var.f();
                    }
                    p2.c(f3);
                }
                f2 = p2.f();
            }
        }
        ca4[] ca4VarArr2 = new ca4[ba4VarArr.length];
        for (int i53 = 0; i53 < ba4VarArr.length; i53++) {
            ba4 ba4Var5 = ba4VarArr[i53];
            if (ba4Var5 != null) {
                int[] iArr23 = ba4Var5.b;
                if (iArr23.length != 0) {
                    int length6 = iArr23.length;
                    zbc zbcVar2 = ba4Var5.a;
                    if (length6 == 1) {
                        qaVar = new fi0(0, zbcVar2, new int[]{iArr23[0]});
                    } else {
                        qaVar = new qa(zbcVar2, iArr23, gd3Var, 10000L, 25000L, 25000L, (yu5) f2.get(i53));
                    }
                    ca4VarArr2[i53] = qaVar;
                }
            }
        }
        pj9[] pj9VarArr = new pj9[i26];
        for (int i54 = 0; i54 < i26; i54++) {
            int i55 = ((int[]) qy4Var.b)[i54];
            if (!hg3Var.g.E0.get(i54) && !hg3Var.g.I.contains(Integer.valueOf(i55)) && (((int[]) qy4Var.b)[i54] == -2 || ca4VarArr2[i54] != null)) {
                pj9Var = pj9.c;
            } else {
                pj9Var = null;
            }
            pj9VarArr[i54] = pj9Var;
        }
        hg3Var.g.getClass();
        cg3 cg3Var4 = hg3Var.g;
        if (cg3Var4.w.a != 0) {
            int i56 = 0;
            int i57 = 0;
            int i58 = -1;
            while (true) {
                if (i56 < qy4Var.a) {
                    int i59 = ((int[]) qy4Var.b)[i56];
                    ca4 ca4Var = ca4VarArr2[i56];
                    if (i59 != 1) {
                        if (ca4Var != null) {
                            break;
                        }
                    } else if (ca4Var != null && ca4Var.length() == 1) {
                        if (hg3.j(cg3Var4, iArr3[i56][((acc[]) qy4Var.c)[i56].b(ca4Var.c())][ca4Var.j(0)], ca4Var.n())) {
                            i57++;
                            i58 = i56;
                        }
                    }
                    i56++;
                } else if (i57 == 1) {
                    if (cg3Var4.w.b) {
                        i6 = 1;
                    } else {
                        i6 = 2;
                    }
                    pj9 pj9Var2 = pj9VarArr[i58];
                    if (pj9Var2 != null && pj9Var2.b) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    pj9VarArr[i58] = new pj9(i6, z8);
                }
            }
        }
        Pair create = Pair.create(pj9VarArr, ca4VarArr2);
        ca4[] ca4VarArr3 = (ca4[]) create.second;
        int length7 = ca4VarArr3.length;
        List[] listArr = new List[length7];
        for (int i60 = 0; i60 < ca4VarArr3.length; i60++) {
            ca4 ca4Var2 = ca4VarArr3[i60];
            if (ca4Var2 != null) {
                ii9Var = yu5.u(ca4Var2);
            } else {
                wu5 wu5Var = yu5.b;
                ii9Var = ii9.e;
            }
            listArr[i60] = ii9Var;
        }
        ?? qu5Var2 = new qu5(4);
        int i61 = 0;
        while (true) {
            int i62 = qy4Var.a;
            acc[] accVarArr4 = (acc[]) qy4Var.c;
            if (i61 >= i62) {
                break;
            }
            acc accVar7 = accVarArr4[i61];
            int i63 = 0;
            while (i63 < accVar7.a) {
                zbc a4 = accVar7.a(i63);
                int i64 = accVarArr4[i61].a(i63).a;
                int[] iArr24 = new int[i64];
                int i65 = 0;
                int i66 = 0;
                while (i66 < i64) {
                    List[] listArr2 = listArr;
                    if ((((int[][][]) qy4Var.e)[i61][i63][i66] & 7) == 4) {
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
                    String str8 = accVarArr4[i68].a(i63).d[copyOf[i69]].t;
                    int i71 = i70 + 1;
                    if (i70 == 0) {
                        str7 = str8;
                    } else {
                        z10 |= !Objects.equals(str7, str8);
                    }
                    i67 = Math.min(i67, ((int[][][]) qy4Var.e)[i68][i63][i69] & 24);
                    i69++;
                    i70 = i71;
                    copyOf = iArr25;
                }
                if (z10) {
                    i67 = Math.min(i67, ((int[]) qy4Var.d)[i68]);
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
                    iArr26[i73] = ((int[][][]) qy4Var.e)[i68][i63][i73] & 7;
                    int i74 = 0;
                    boolean z11 = false;
                    while (i74 < length7) {
                        List list = listArr3[i74];
                        int i75 = length7;
                        acc accVar8 = accVar7;
                        int i76 = 0;
                        while (true) {
                            if (i76 < list.size()) {
                                ca4 ca4Var3 = (ca4) list.get(i76);
                                int i77 = i76;
                                if (ca4Var3.c().equals(a4) && ca4Var3.u(i73) != -1) {
                                    z11 = true;
                                    break;
                                }
                                i76 = i77 + 1;
                            }
                        }
                        i74++;
                        length7 = i75;
                        accVar7 = accVar8;
                    }
                    zArr[i73] = z11;
                    i73++;
                    accVar7 = accVar7;
                }
                qu5Var2.c(new kcc(a4, z7, iArr26, zArr));
                i63++;
                listArr = listArr3;
                i61 = i68;
                length7 = length7;
                accVar7 = accVar7;
            }
            i61++;
        }
        acc accVar9 = (acc) qy4Var.f;
        for (int i78 = 0; i78 < accVar9.a; i78++) {
            zbc a5 = accVar9.a(i78);
            int[] iArr27 = new int[a5.a];
            Arrays.fill(iArr27, 0);
            qu5Var2.c(new kcc(a5, false, iArr27, new boolean[a5.a]));
        }
        jcc jccVar = new jcc((pj9[]) create.first, (ca4[]) create.second, new lcc(qu5Var2.f()), qy4Var);
        for (int i79 = 0; i79 < jccVar.b; i79++) {
            boolean q2 = jccVar.q(i79);
            ca4[] ca4VarArr4 = (ca4[]) jccVar.d;
            if (q2) {
                if (ca4VarArr4[i79] == null && this.j[i79].b != -2) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                k7f.p(z6);
            } else {
                if (ca4VarArr4[i79] == null) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                k7f.p(z5);
            }
        }
        for (ca4 ca4Var4 : (ca4[]) jccVar.d) {
            if (ca4Var4 != null) {
                ca4Var4.q(f);
                ca4Var4.h(z);
            }
        }
        return jccVar;
    }
}
