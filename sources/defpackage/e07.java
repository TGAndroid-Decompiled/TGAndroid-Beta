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
public final class e07 {
    public final cs6 a;
    public final Object b;
    public final y1a[] c;
    public boolean d;
    public boolean e;
    public boolean f;
    public f07 g;
    public final boolean[] h;
    public final boolean[] i;
    public final ei0[] j;
    public final hg3 k;
    public final n67 l;
    public e07 m;
    public ccc n;
    public lcc o;
    public long p;

    public e07(ei0[] ei0VarArr, long j, hg3 hg3Var, w37 w37Var, n67 n67Var, f07 f07Var, lcc lccVar) {
        this.j = ei0VarArr;
        this.p = j;
        this.k = hg3Var;
        this.l = n67Var;
        a67 a67Var = f07Var.a;
        Object obj = a67Var.a;
        this.b = obj;
        this.g = f07Var;
        this.n = ccc.d;
        this.o = lccVar;
        this.c = new y1a[ei0VarArr.length];
        this.h = new boolean[ei0VarArr.length];
        this.i = new boolean[ei0VarArr.length];
        long j2 = f07Var.b;
        n67Var.getClass();
        int i = mp8.n;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        a67 a = a67Var.a(pair.second);
        m67 m67Var = (m67) n67Var.e.get(obj2);
        m67Var.getClass();
        n67Var.h.add(m67Var);
        l67 l67Var = (l67) n67Var.g.get(m67Var);
        if (l67Var != null) {
            l67Var.a.f(l67Var.b);
        }
        m67Var.c.add(a);
        cs6 c = m67Var.a.c(a, w37Var, j2);
        n67Var.d.put(c, m67Var);
        n67Var.c();
        this.a = c;
    }

    public final long a(lcc lccVar, long j, boolean z, boolean[] zArr) {
        boolean[] zArr2;
        ei0[] ei0VarArr;
        boolean[] zArr3;
        y1a[] y1aVarArr;
        boolean z2;
        da4[] da4VarArr = (da4[]) lccVar.d;
        int i = 0;
        while (true) {
            int i2 = lccVar.b;
            zArr2 = this.i;
            boolean z3 = true;
            if (i >= i2) {
                break;
            }
            if (z || !lccVar.p(this.o, i)) {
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
            y1aVarArr = this.c;
            if (i3 >= length) {
                break;
            }
            if (ei0VarArr[i3].b == -2) {
                y1aVarArr[i3] = 0;
            }
            i3++;
            zArr2 = zArr3;
        }
        b();
        this.o = lccVar;
        c();
        long e = this.a.e(da4VarArr, zArr3, y1aVarArr, zArr, j);
        for (int i4 = 0; i4 < ei0VarArr.length; i4++) {
            if (ei0VarArr[i4].b == -2 && this.o.q(i4)) {
                y1aVarArr[i4] = new Object();
            }
        }
        this.f = false;
        for (int i5 = 0; i5 < y1aVarArr.length; i5++) {
            if (y1aVarArr[i5] != 0) {
                m7f.p(lccVar.q(i5));
                if (ei0VarArr[i5].b != -2) {
                    this.f = true;
                }
            } else {
                if (da4VarArr[i5] == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                m7f.p(z2);
            }
        }
        return e;
    }

    public final void b() {
        if (this.m == null) {
            int i = 0;
            while (true) {
                lcc lccVar = this.o;
                if (i < lccVar.b) {
                    boolean q = lccVar.q(i);
                    da4 da4Var = ((da4[]) this.o.d)[i];
                    if (q && da4Var != null) {
                        da4Var.l();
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
                lcc lccVar = this.o;
                if (i < lccVar.b) {
                    boolean q = lccVar.q(i);
                    da4 da4Var = ((da4[]) this.o.d)[i];
                    if (q && da4Var != null) {
                        da4Var.enable();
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

    public final void f(float f, j2c j2cVar, boolean z) {
        this.e = true;
        this.n = this.a.s();
        lcc j = j(f, j2cVar, z);
        f07 f07Var = this.g;
        long j2 = f07Var.b;
        long j3 = f07Var.e;
        if (j3 != -9223372036854775807L && j2 >= j3) {
            j2 = Math.max(0L, j3 - 1);
        }
        long a = a(j, j2, false, new boolean[this.j.length]);
        long j4 = this.p;
        f07 f07Var2 = this.g;
        this.p = (f07Var2.b - a) + j4;
        this.g = f07Var2.b(a, f07Var2.c);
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
        n67 n67Var = this.l;
        cs6 cs6Var = this.a;
        try {
            IdentityHashMap identityHashMap = n67Var.d;
            m67 m67Var = (m67) identityHashMap.remove(cs6Var);
            m67Var.getClass();
            m67Var.a.o(cs6Var);
            m67Var.c.remove(cs6Var.a);
            if (!identityHashMap.isEmpty()) {
                n67Var.c();
            }
            n67Var.d(m67Var);
        } catch (RuntimeException e) {
            lqd.d("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    public final lcc j(float f, j2c j2cVar, boolean z) {
        int i;
        cg3 cg3Var;
        boolean z2;
        int i2;
        int[] iArr;
        Context context;
        String str;
        cg3 cg3Var2;
        int i3;
        ca4[] ca4VarArr;
        String str2;
        int[] iArr2;
        ccc[] cccVarArr;
        int[][][] iArr3;
        boolean z3;
        boolean z4;
        int i4;
        int i5;
        int[] iArr4;
        gd3 gd3Var;
        ji9 f2;
        ji9 f3;
        da4[] da4VarArr;
        boolean z5;
        boolean z6;
        boolean z7;
        ji9 ji9Var;
        int i6;
        boolean z8;
        qj9 qj9Var;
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
        ccc cccVar = this.n;
        hg3Var.getClass();
        int i11 = 1;
        int[] iArr7 = new int[ei0VarArr.length + 1];
        int length = ei0VarArr.length + 1;
        bcc[][] bccVarArr = new bcc[length];
        int[][][] iArr8 = new int[ei0VarArr.length + 1][];
        for (int i12 = 0; i12 < length; i12++) {
            int i13 = cccVar.a;
            bccVarArr[i12] = new bcc[i13];
            iArr8[i12] = new int[i13];
        }
        int length2 = ei0VarArr.length;
        int[] iArr9 = new int[length2];
        for (int i14 = 0; i14 < length2; i14++) {
            iArr9[i14] = ei0VarArr[i14].H();
        }
        int i15 = 0;
        while (i15 < cccVar.a) {
            bcc a = cccVar.a(i15);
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
                ccc cccVar2 = cccVar;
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
                cccVar = cccVar2;
                iArr7 = iArr10;
            }
            ccc cccVar3 = cccVar;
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
            bccVarArr[length3][i22] = a;
            iArr8[length3][i22] = iArr6;
            iArr11[length3] = i22 + 1;
            i15++;
            cccVar = cccVar3;
            iArr7 = iArr11;
            i11 = i16;
        }
        int[] iArr13 = iArr7;
        int i23 = i11;
        ccc[] cccVarArr2 = new ccc[ei0VarArr.length];
        String[] strArr = new String[ei0VarArr.length];
        int[] iArr14 = new int[ei0VarArr.length];
        for (int i24 = 0; i24 < ei0VarArr.length; i24++) {
            int i25 = iArr13[i24];
            cccVarArr2[i24] = new ccc((bcc[]) pmc.V(i25, bccVarArr[i24]));
            iArr8[i24] = (int[][]) pmc.V(i25, iArr8[i24]);
            strArr[i24] = ei0VarArr[i24].l();
            iArr14[i24] = ei0VarArr[i24].b;
        }
        int[] iArr15 = iArr14;
        ry4 ry4Var = new ry4(iArr15, cccVarArr2, iArr9, iArr8, new ccc((bcc[]) pmc.V(iArr13[ei0VarArr.length], bccVarArr[ei0VarArr.length])));
        hg3Var.h = Thread.currentThread();
        Boolean bool = hg3Var.k;
        if (bool == null && (context2 = hg3Var.d) != null) {
            bool = Boolean.valueOf(pmc.Q(context2));
            hg3Var.k = bool;
        }
        if (hg3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && hg3Var.i == null) {
            hg3Var.i = new dya(hg3Var.d, new xf3(hg3Var, (byte) 0), bool);
        }
        int i26 = ry4Var.a;
        ca4[] ca4VarArr2 = new ca4[i26];
        hg3.c(ry4Var, hg3Var.g, ca4VarArr2);
        hg3.a(ry4Var, hg3Var.g, ca4VarArr2);
        hg3.b(ry4Var, hg3Var.g, ca4VarArr2);
        cg3 cg3Var3 = hg3Var.g;
        Context context3 = hg3Var.d;
        int i27 = ry4Var.a;
        Pair e = hg3.e(ca4VarArr2, i23);
        if (e == null) {
            int i28 = 0;
            while (true) {
                if (i28 < i27) {
                    if (2 == iArr15[i28] && cccVarArr2[i28].a > 0) {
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
            Pair l4 = hg3.l(1, ry4Var, iArr8, new ug(hg3Var, cg3Var, z9, iArr9, (byte) 3), new v23((byte) 7));
            if (l4 != null) {
                ca4VarArr2[((Integer) l4.second).intValue()] = (ca4) l4.first;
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
            ca4 ca4Var = (ca4) e.first;
            str = ca4Var.a.d[ca4Var.b[0]].d;
        }
        Pair e2 = hg3.e(ca4VarArr2, i2);
        Pair e3 = hg3.e(ca4VarArr2, 4);
        if (e2 == null && e3 == null) {
            if (cg3Var.w.a == i2) {
                int i29 = i;
                cg3Var2 = cg3Var;
                i3 = i29;
                ca4VarArr = ca4VarArr2;
                str2 = str;
                l2 = null;
            } else {
                if (cg3Var.k && context != null) {
                    point = pmc.y(context);
                } else {
                    point = null;
                }
                ca4VarArr = ca4VarArr2;
                int i30 = i;
                cg3Var2 = cg3Var;
                i3 = i30;
                str2 = str;
                l2 = hg3.l(i2, ry4Var, iArr8, new mu(cg3Var2, str, iArr, point, (byte) 11), new v23((byte) 6));
            }
            if ((!cg3Var2.E && l2 != null) || cg3Var2.w.a == i2) {
                l3 = null;
            } else {
                l3 = hg3.l(4, ry4Var, iArr8, new ow2(cg3Var2, (byte) 19), new v23((byte) 5));
            }
            if (l3 != null) {
                ca4VarArr[((Integer) l3.second).intValue()] = (ca4) l3.first;
            } else if (l2 != null) {
                ca4VarArr[((Integer) l2.second).intValue()] = (ca4) l2.first;
            }
        } else {
            int i31 = i;
            cg3Var2 = cg3Var;
            i3 = i31;
            ca4VarArr = ca4VarArr2;
            str2 = str;
        }
        if (hg3.e(ca4VarArr, 3) == null) {
            if (cg3Var2.w.a == 2) {
                l = null;
            } else {
                if (cg3Var2.B && context != null && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled() && (locale = captioningManager.getLocale()) != null) {
                    String str4 = pmc.a;
                    str3 = locale.toLanguageTag();
                } else {
                    str3 = null;
                }
                l = hg3.l(3, ry4Var, iArr8, new ww2(cg3Var2, str2, str3, (byte) 5), new v23((byte) 8));
            }
            if (l != null) {
                ca4VarArr[((Integer) l.second).intValue()] = (ca4) l.first;
            }
        }
        int a2 = e37.a(0, 0, 0, 0);
        if (cg3Var2.w.a == 2) {
            iArr2 = iArr15;
            cccVarArr = cccVarArr2;
            iArr3 = iArr8;
        } else {
            int i32 = lv5.c;
            ?? ru5Var = new ru5(4);
            int i33 = 0;
            while (i33 < i26) {
                ca4 ca4Var2 = ca4VarArr[i33];
                if (ca4Var2 != null) {
                    bcc bccVar = ca4Var2.a;
                    if (!cg3Var2.E0.get(i33)) {
                        i5 = i33;
                        if (!cg3Var2.I.contains(Integer.valueOf(bccVar.c))) {
                            ru5Var.f(bccVar.b);
                            int i34 = 0;
                            while (true) {
                                int[] iArr16 = ca4Var2.b;
                                iArr4 = iArr15;
                                if (i34 < iArr16.length) {
                                    String str5 = bccVar.d[iArr16[i34]].n;
                                    if (str5 != null) {
                                        ru5Var.c(str5);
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
            lv5 g = ru5Var.g();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int i35 = 0;
            while (i35 < i3) {
                if (iArr2[i35] != 5) {
                    i4 = i35;
                } else {
                    ccc cccVar4 = cccVarArr2[i35];
                    i4 = i35;
                    int i36 = 0;
                    while (i36 < cccVar4.a) {
                        bcc a3 = cccVar4.a(i36);
                        arrayList.add(a3);
                        ccc[] cccVarArr3 = cccVarArr2;
                        int[] iArr17 = (int[]) iArr8[i4][i36].clone();
                        ccc cccVar5 = cccVar4;
                        int[][][] iArr18 = iArr8;
                        for (int i37 = 0; i37 < iArr17.length; i37++) {
                            String str6 = a3.d[i37].n;
                            if (str6 != null && !g.contains(str6)) {
                                iArr17[i37] = a2;
                            }
                        }
                        arrayList2.add(iArr17);
                        i36++;
                        cccVar4 = cccVar5;
                        cccVarArr2 = cccVarArr3;
                        iArr8 = iArr18;
                    }
                }
                i35 = i4 + 1;
                cccVarArr2 = cccVarArr2;
                iArr8 = iArr8;
            }
            cccVarArr = cccVarArr2;
            iArr3 = iArr8;
            int size = arrayList.size();
            bcc[] bccVarArr2 = new bcc[size];
            if (arrayList.size() == size) {
                z3 = true;
            } else {
                z3 = false;
            }
            m7f.p(z3);
            arrayList.toArray(bccVarArr2);
            ccc cccVar6 = new ccc(bccVarArr2);
            int size2 = arrayList2.size();
            int[][] iArr19 = new int[size2];
            if (arrayList2.size() == size2) {
                z4 = true;
            } else {
                z4 = false;
            }
            m7f.p(z4);
            arrayList2.toArray(iArr19);
            for (int i38 = 0; i38 < i3; i38++) {
                if (iArr2[i38] == 5) {
                    ca4 k = hg3.k(cccVar6, iArr19, cg3Var2);
                    ca4VarArr[i38] = k;
                    if (k == null) {
                        break;
                    }
                    Arrays.fill(iArr19[cccVar6.b(k.a)], a2);
                }
            }
        }
        for (int i39 = 0; i39 < i3; i39++) {
            int i40 = iArr2[i39];
            if (i40 != 2 && i40 != 1 && i40 != 3 && i40 != 4 && i40 != 5 && ca4VarArr[i39] == null) {
                ca4VarArr[i39] = hg3.k(cccVarArr[i39], iArr3[i39], cg3Var2);
            }
        }
        hg3.c(ry4Var, hg3Var.g, ca4VarArr);
        hg3.a(ry4Var, hg3Var.g, ca4VarArr);
        hg3.b(ry4Var, hg3Var.g, ca4VarArr);
        glf glfVar = hg3Var.e;
        gd3 gd3Var2 = hg3Var.b;
        gd3Var2.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (ca4 ca4Var3 : ca4VarArr) {
            if (ca4Var3 != null && ca4Var3.b.length > 1) {
                wu5 p = zu5.p();
                p.c(new pa(0L, 0L));
                arrayList3.add(p);
            } else {
                arrayList3.add(null);
            }
        }
        int length4 = ca4VarArr.length;
        long[][] jArr = new long[length4];
        for (int i41 = 0; i41 < ca4VarArr.length; i41++) {
            ca4 ca4Var4 = ca4VarArr[i41];
            if (ca4Var4 == null) {
                jArr[i41] = new long[0];
            } else {
                int[] iArr20 = ca4Var4.b;
                jArr[i41] = new long[iArr20.length];
                for (int i42 = 0; i42 < iArr20.length; i42++) {
                    long j2 = ca4Var4.a.d[iArr20[i42]].k;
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
        u7e.b(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(er7.b);
        ?? obj = new Object();
        u7e.b(2, "expectedValuesPerKey");
        sp7 sp7Var = new sp7(treeMap);
        sp7Var.h = obj;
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
                        Map map = sp7Var.e;
                        Collection collection = (Collection) map.get(valueOf);
                        if (collection == null) {
                            Collection m = sp7Var.m();
                            if (m.add(valueOf2)) {
                                sp7Var.f++;
                                map.put(valueOf, m);
                            } else {
                                j57.a("New Collection violated the Collection spec");
                                f2 = null;
                                break loop13;
                            }
                        } else if (collection.add(valueOf2)) {
                            sp7Var.f++;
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
                Collection collection2 = sp7Var.c;
                if (collection2 == null) {
                    collection2 = new q3(sp7Var, (byte) 1);
                    sp7Var.c = collection2;
                }
                zu5 q = zu5.q(collection2);
                for (int i49 = 0; i49 < q.size(); i49++) {
                    int intValue = ((Integer) q.get(i49)).intValue();
                    int i50 = iArr22[intValue] + 1;
                    iArr22[intValue] = i50;
                    jArr3[intValue] = jArr[intValue][i50];
                    qa.v(arrayList3, jArr3);
                }
                for (int i51 = 0; i51 < ca4VarArr.length; i51++) {
                    if (arrayList3.get(i51) != null) {
                        jArr3[i51] = jArr3[i51] << 1;
                    }
                }
                qa.v(arrayList3, jArr3);
                wu5 p2 = zu5.p();
                for (int i52 = 0; i52 < arrayList3.size(); i52++) {
                    wu5 wu5Var = (wu5) arrayList3.get(i52);
                    if (wu5Var == null) {
                        f3 = ji9.e;
                    } else {
                        f3 = wu5Var.f();
                    }
                    p2.c(f3);
                }
                f2 = p2.f();
            }
        }
        da4[] da4VarArr2 = new da4[ca4VarArr.length];
        for (int i53 = 0; i53 < ca4VarArr.length; i53++) {
            ca4 ca4Var5 = ca4VarArr[i53];
            if (ca4Var5 != null) {
                int[] iArr23 = ca4Var5.b;
                if (iArr23.length != 0) {
                    int length6 = iArr23.length;
                    bcc bccVar2 = ca4Var5.a;
                    if (length6 == 1) {
                        qaVar = new fi0(0, bccVar2, new int[]{iArr23[0]});
                    } else {
                        qaVar = new qa(bccVar2, iArr23, gd3Var, 10000L, 25000L, 25000L, (zu5) f2.get(i53));
                    }
                    da4VarArr2[i53] = qaVar;
                }
            }
        }
        qj9[] qj9VarArr = new qj9[i26];
        for (int i54 = 0; i54 < i26; i54++) {
            int i55 = ((int[]) ry4Var.b)[i54];
            if (!hg3Var.g.E0.get(i54) && !hg3Var.g.I.contains(Integer.valueOf(i55)) && (((int[]) ry4Var.b)[i54] == -2 || da4VarArr2[i54] != null)) {
                qj9Var = qj9.c;
            } else {
                qj9Var = null;
            }
            qj9VarArr[i54] = qj9Var;
        }
        hg3Var.g.getClass();
        cg3 cg3Var4 = hg3Var.g;
        if (cg3Var4.w.a != 0) {
            int i56 = 0;
            int i57 = 0;
            int i58 = -1;
            while (true) {
                if (i56 < ry4Var.a) {
                    int i59 = ((int[]) ry4Var.b)[i56];
                    da4 da4Var = da4VarArr2[i56];
                    if (i59 != 1) {
                        if (da4Var != null) {
                            break;
                        }
                    } else if (da4Var != null && da4Var.length() == 1) {
                        if (hg3.j(cg3Var4, iArr3[i56][((ccc[]) ry4Var.c)[i56].b(da4Var.c())][da4Var.j(0)], da4Var.n())) {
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
                    qj9 qj9Var2 = qj9VarArr[i58];
                    if (qj9Var2 != null && qj9Var2.b) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    qj9VarArr[i58] = new qj9(i6, z8);
                }
            }
        }
        Pair create = Pair.create(qj9VarArr, da4VarArr2);
        da4[] da4VarArr3 = (da4[]) create.second;
        int length7 = da4VarArr3.length;
        List[] listArr = new List[length7];
        for (int i60 = 0; i60 < da4VarArr3.length; i60++) {
            da4 da4Var2 = da4VarArr3[i60];
            if (da4Var2 != null) {
                ji9Var = zu5.u(da4Var2);
            } else {
                xu5 xu5Var = zu5.b;
                ji9Var = ji9.e;
            }
            listArr[i60] = ji9Var;
        }
        ?? ru5Var2 = new ru5(4);
        int i61 = 0;
        while (true) {
            int i62 = ry4Var.a;
            ccc[] cccVarArr4 = (ccc[]) ry4Var.c;
            if (i61 >= i62) {
                break;
            }
            ccc cccVar7 = cccVarArr4[i61];
            int i63 = 0;
            while (i63 < cccVar7.a) {
                bcc a4 = cccVar7.a(i63);
                int i64 = cccVarArr4[i61].a(i63).a;
                int[] iArr24 = new int[i64];
                int i65 = 0;
                int i66 = 0;
                while (i66 < i64) {
                    List[] listArr2 = listArr;
                    if ((((int[][][]) ry4Var.e)[i61][i63][i66] & 7) == 4) {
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
                    String str8 = cccVarArr4[i68].a(i63).d[copyOf[i69]].t;
                    int i71 = i70 + 1;
                    if (i70 == 0) {
                        str7 = str8;
                    } else {
                        z10 |= !Objects.equals(str7, str8);
                    }
                    i67 = Math.min(i67, ((int[][][]) ry4Var.e)[i68][i63][i69] & 24);
                    i69++;
                    i70 = i71;
                    copyOf = iArr25;
                }
                if (z10) {
                    i67 = Math.min(i67, ((int[]) ry4Var.d)[i68]);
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
                    iArr26[i73] = ((int[][][]) ry4Var.e)[i68][i63][i73] & 7;
                    int i74 = 0;
                    boolean z11 = false;
                    while (i74 < length7) {
                        List list = listArr3[i74];
                        int i75 = length7;
                        ccc cccVar8 = cccVar7;
                        int i76 = 0;
                        while (true) {
                            if (i76 < list.size()) {
                                da4 da4Var3 = (da4) list.get(i76);
                                int i77 = i76;
                                if (da4Var3.c().equals(a4) && da4Var3.u(i73) != -1) {
                                    z11 = true;
                                    break;
                                }
                                i76 = i77 + 1;
                            }
                        }
                        i74++;
                        length7 = i75;
                        cccVar7 = cccVar8;
                    }
                    zArr[i73] = z11;
                    i73++;
                    cccVar7 = cccVar7;
                }
                ru5Var2.c(new mcc(a4, z7, iArr26, zArr));
                i63++;
                listArr = listArr3;
                i61 = i68;
                length7 = length7;
                cccVar7 = cccVar7;
            }
            i61++;
        }
        ccc cccVar9 = (ccc) ry4Var.f;
        for (int i78 = 0; i78 < cccVar9.a; i78++) {
            bcc a5 = cccVar9.a(i78);
            int[] iArr27 = new int[a5.a];
            Arrays.fill(iArr27, 0);
            ru5Var2.c(new mcc(a5, false, iArr27, new boolean[a5.a]));
        }
        lcc lccVar = new lcc((qj9[]) create.first, (da4[]) create.second, new ncc(ru5Var2.f()), ry4Var);
        for (int i79 = 0; i79 < lccVar.b; i79++) {
            boolean q2 = lccVar.q(i79);
            da4[] da4VarArr4 = (da4[]) lccVar.d;
            if (q2) {
                if (da4VarArr4[i79] == null && this.j[i79].b != -2) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                m7f.p(z6);
            } else {
                if (da4VarArr4[i79] == null) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                m7f.p(z5);
            }
        }
        for (da4 da4Var4 : (da4[]) lccVar.d) {
            if (da4Var4 != null) {
                da4Var4.q(f);
                da4Var4.h(z);
            }
        }
        return lccVar;
    }
}
