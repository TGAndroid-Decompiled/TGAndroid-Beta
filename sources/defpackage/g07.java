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
public final class g07 {
    public final ds6 a;
    public final Object b;
    public final f1a[] c;
    public boolean d;
    public boolean e;
    public boolean f;
    public h07 g;
    public final boolean[] h;
    public final boolean[] i;
    public final ui0[] j;
    public final gg3 k;
    public final n67 l;
    public g07 m;
    public xwe n;
    public gxe o;
    public long p;

    public g07(ui0[] ui0VarArr, long j, gg3 gg3Var, bl2 bl2Var, n67 n67Var, h07 h07Var, gxe gxeVar) {
        this.j = ui0VarArr;
        this.p = j;
        this.k = gg3Var;
        this.l = n67Var;
        a67 a67Var = h07Var.a;
        Object obj = a67Var.a;
        this.b = obj;
        this.g = h07Var;
        this.n = xwe.d;
        this.o = gxeVar;
        this.c = new f1a[ui0VarArr.length];
        this.h = new boolean[ui0VarArr.length];
        this.i = new boolean[ui0VarArr.length];
        long j2 = h07Var.b;
        n67Var.getClass();
        int i = dp8.n;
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
        ds6 c = m67Var.a.c(a, bl2Var, j2);
        n67Var.d.put(c, m67Var);
        n67Var.c();
        this.a = c;
    }

    public final long a(gxe gxeVar, long j, boolean z, boolean[] zArr) {
        boolean[] zArr2;
        ui0[] ui0VarArr;
        boolean[] zArr3;
        f1a[] f1aVarArr;
        boolean z2;
        ra4[] ra4VarArr = (ra4[]) gxeVar.d;
        int i = 0;
        while (true) {
            int i2 = gxeVar.b;
            zArr2 = this.i;
            boolean z3 = true;
            if (i >= i2) {
                break;
            }
            if (z || !gxeVar.q(this.o, i)) {
                z3 = false;
            }
            zArr2[i] = z3;
            i++;
        }
        int i3 = 0;
        while (true) {
            ui0VarArr = this.j;
            int length = ui0VarArr.length;
            zArr3 = zArr2;
            f1aVarArr = this.c;
            if (i3 >= length) {
                break;
            }
            if (ui0VarArr[i3].b == -2) {
                f1aVarArr[i3] = 0;
            }
            i3++;
            zArr2 = zArr3;
        }
        b();
        this.o = gxeVar;
        c();
        long g = this.a.g(ra4VarArr, zArr3, f1aVarArr, zArr, j);
        for (int i4 = 0; i4 < ui0VarArr.length; i4++) {
            if (ui0VarArr[i4].b == -2 && this.o.r(i4)) {
                f1aVarArr[i4] = new Object();
            }
        }
        this.f = false;
        for (int i5 = 0; i5 < f1aVarArr.length; i5++) {
            if (f1aVarArr[i5] != 0) {
                evh.q(gxeVar.r(i5));
                if (ui0VarArr[i5].b != -2) {
                    this.f = true;
                }
            } else {
                if (ra4VarArr[i5] == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                evh.q(z2);
            }
        }
        return g;
    }

    public final void b() {
        if (this.m == null) {
            int i = 0;
            while (true) {
                gxe gxeVar = this.o;
                if (i < gxeVar.b) {
                    boolean r = gxeVar.r(i);
                    ra4 ra4Var = ((ra4[]) this.o.d)[i];
                    if (r && ra4Var != null) {
                        ra4Var.l();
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
                gxe gxeVar = this.o;
                if (i < gxeVar.b) {
                    boolean r = gxeVar.r(i);
                    ra4 ra4Var = ((ra4[]) this.o.d)[i];
                    if (r && ra4Var != null) {
                        ra4Var.enable();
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
            j = this.a.u();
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

    public final void f(float f, cne cneVar, boolean z) {
        this.e = true;
        this.n = this.a.s();
        gxe j = j(f, cneVar, z);
        h07 h07Var = this.g;
        long j2 = h07Var.b;
        long j3 = h07Var.e;
        if (j3 != -9223372036854775807L && j2 >= j3) {
            j2 = Math.max(0L, j3 - 1);
        }
        long a = a(j, j2, false, new boolean[this.j.length]);
        long j4 = this.p;
        h07 h07Var2 = this.g;
        this.p = (h07Var2.b - a) + j4;
        this.g = h07Var2.b(a, h07Var2.c);
    }

    public final boolean g() {
        if (this.e) {
            if (!this.f || this.a.u() == Long.MIN_VALUE) {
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
        ds6 ds6Var = this.a;
        try {
            IdentityHashMap identityHashMap = n67Var.d;
            m67 m67Var = (m67) identityHashMap.remove(ds6Var);
            m67Var.getClass();
            m67Var.a.o(ds6Var);
            m67Var.c.remove(ds6Var.a);
            if (!identityHashMap.isEmpty()) {
                n67Var.c();
            }
            n67Var.d(m67Var);
        } catch (RuntimeException e) {
            cdg.e("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    public final gxe j(float f, cne cneVar, boolean z) {
        int i;
        int[] iArr;
        Context context;
        String str;
        bg3 bg3Var;
        qa4[] qa4VarArr;
        int i2;
        String str2;
        int i3;
        int[] iArr2;
        xwe[] xweVarArr;
        int[][][] iArr3;
        boolean z2;
        boolean z3;
        int[] iArr4;
        int i4;
        ra4[] ra4VarArr;
        boolean z4;
        boolean z5;
        boolean z6;
        oh9 oh9Var;
        int i5;
        boolean z7;
        vi9 vi9Var;
        vi0 oaVar;
        oh9 g;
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
        gg3 gg3Var = this.k;
        ui0[] ui0VarArr = this.j;
        xwe xweVar = this.n;
        gg3Var.getClass();
        int i10 = 1;
        int[] iArr7 = new int[ui0VarArr.length + 1];
        int length = ui0VarArr.length + 1;
        wwe[][] wweVarArr = new wwe[length];
        int[][][] iArr8 = new int[ui0VarArr.length + 1][];
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = xweVar.a;
            wweVarArr[i11] = new wwe[i12];
            iArr8[i11] = new int[i12];
        }
        int length2 = ui0VarArr.length;
        int[] iArr9 = new int[length2];
        for (int i13 = 0; i13 < length2; i13++) {
            iArr9[i13] = ui0VarArr[i13].H();
        }
        int i14 = 0;
        while (i14 < xweVar.a) {
            wwe a = xweVar.a(i14);
            if (a.c == 5) {
                i8 = i10;
            } else {
                i8 = 0;
            }
            int length3 = ui0VarArr.length;
            int i15 = i10;
            int i16 = 0;
            int i17 = 0;
            while (i17 < ui0VarArr.length) {
                ui0 ui0Var = ui0VarArr[i17];
                xwe xweVar2 = xweVar;
                int[] iArr10 = iArr7;
                int i18 = i10;
                int i19 = 0;
                for (int i20 = 0; i20 < a.a; i20++) {
                    i19 = Math.max(i19, ui0Var.G(a.d[i20]) & 7);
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
                xweVar = xweVar2;
                iArr7 = iArr10;
                i10 = i18;
            }
            xwe xweVar3 = xweVar;
            int[] iArr11 = iArr7;
            int i21 = i10;
            if (length3 == ui0VarArr.length) {
                iArr6 = new int[a.a];
            } else {
                ui0 ui0Var2 = ui0VarArr[length3];
                int[] iArr12 = new int[a.a];
                for (int i22 = 0; i22 < a.a; i22++) {
                    iArr12[i22] = ui0Var2.G(a.d[i22]);
                }
                iArr6 = iArr12;
            }
            int i23 = iArr11[length3];
            wweVarArr[length3][i23] = a;
            iArr8[length3][i23] = iArr6;
            iArr11[length3] = i23 + 1;
            i14++;
            xweVar = xweVar3;
            iArr7 = iArr11;
            i10 = i21;
        }
        int[] iArr13 = iArr7;
        int i24 = i10;
        char c = 7;
        xwe[] xweVarArr2 = new xwe[ui0VarArr.length];
        String[] strArr = new String[ui0VarArr.length];
        int[] iArr14 = new int[ui0VarArr.length];
        for (int i25 = 0; i25 < ui0VarArr.length; i25++) {
            int i26 = iArr13[i25];
            xweVarArr2[i25] = new xwe((wwe[]) t7f.Z(i26, wweVarArr[i25]));
            iArr8[i25] = (int[][]) t7f.Z(i26, iArr8[i25]);
            strArr[i25] = ui0VarArr[i25].i();
            iArr14[i25] = ui0VarArr[i25].b;
        }
        int[] iArr15 = iArr14;
        sz4 sz4Var = new sz4(iArr15, xweVarArr2, iArr9, iArr8, new xwe((wwe[]) t7f.Z(iArr13[ui0VarArr.length], wweVarArr[ui0VarArr.length])));
        gg3Var.h = Thread.currentThread();
        Boolean bool = gg3Var.k;
        if (bool == null && (context2 = gg3Var.d) != null) {
            bool = Boolean.valueOf(t7f.T(context2));
            gg3Var.k = bool;
        }
        if (gg3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && gg3Var.i == null) {
            gg3Var.i = new owa(gg3Var.d, new ed3(gg3Var, (byte) 2), bool);
        }
        int i27 = sz4Var.a;
        qa4[] qa4VarArr2 = new qa4[i27];
        gg3.c(sz4Var, gg3Var.g, qa4VarArr2);
        gg3.a(sz4Var, gg3Var.g, qa4VarArr2);
        gg3.b(sz4Var, gg3Var.g, qa4VarArr2);
        bg3 bg3Var2 = gg3Var.g;
        Context context3 = gg3Var.d;
        int i28 = sz4Var.a;
        Pair e = gg3.e(qa4VarArr2, i24);
        if (e == null) {
            int i29 = 0;
            while (true) {
                if (i29 < i28) {
                    if (2 == iArr15[i29] && xweVarArr2[i29].a > 0) {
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
            Pair l4 = gg3.l(1, sz4Var, iArr8, new rh(gg3Var, bg3Var2, z8, iArr, (byte) 3), new a23((byte) 7));
            if (l4 != null) {
                qa4VarArr2[((Integer) l4.second).intValue()] = (qa4) l4.first;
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
            qa4 qa4Var = (qa4) e.first;
            str = qa4Var.a.d[qa4Var.b[0]].d;
        }
        Pair e2 = gg3.e(qa4VarArr2, 2);
        Pair e3 = gg3.e(qa4VarArr2, 4);
        if (e2 == null && e3 == null) {
            if (bg3Var2.w.a == 2) {
                bg3Var = bg3Var2;
                qa4VarArr = qa4VarArr2;
                i2 = i27;
                str2 = str;
                l2 = null;
            } else {
                if (bg3Var2.k && context != null) {
                    point = t7f.A(context);
                } else {
                    point = null;
                }
                i2 = i27;
                bg3Var = bg3Var2;
                qa4VarArr = qa4VarArr2;
                str2 = str;
                l2 = gg3.l(2, sz4Var, iArr8, new yu(bg3Var, str, iArr, point, (byte) 11), new a23((byte) 6));
            }
            if ((!bg3Var.E && l2 != null) || bg3Var.w.a == 2) {
                l3 = null;
            } else {
                l3 = gg3.l(4, sz4Var, iArr8, new wf3(bg3Var), new a23((byte) 5));
            }
            if (l3 != null) {
                qa4VarArr[((Integer) l3.second).intValue()] = (qa4) l3.first;
            } else if (l2 != null) {
                qa4VarArr[((Integer) l2.second).intValue()] = (qa4) l2.first;
            }
        } else {
            bg3Var = bg3Var2;
            qa4VarArr = qa4VarArr2;
            i2 = i27;
            str2 = str;
        }
        if (gg3.e(qa4VarArr, 3) == null) {
            if (bg3Var.w.a == 2) {
                l = null;
            } else {
                if (bg3Var.B && context != null && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled() && (locale = captioningManager.getLocale()) != null) {
                    String str4 = t7f.a;
                    str3 = locale.toLanguageTag();
                } else {
                    str3 = null;
                }
                l = gg3.l(3, sz4Var, iArr8, new ew2(bg3Var, str2, str3, (byte) 5), new a23((byte) 8));
            }
            if (l != null) {
                qa4VarArr[((Integer) l.second).intValue()] = (qa4) l.first;
            }
        }
        int b = g59.b(0, 0, 0, 0);
        if (bg3Var.w.a == 2) {
            iArr2 = iArr15;
            xweVarArr = xweVarArr2;
            iArr3 = iArr8;
            i3 = i;
        } else {
            int i30 = pv5.c;
            ?? wu5Var = new wu5(4);
            int i31 = 0;
            while (i31 < i2) {
                qa4 qa4Var2 = qa4VarArr[i31];
                if (qa4Var2 != null) {
                    wwe wweVar = qa4Var2.a;
                    if (!bg3Var.E0.get(i31) && !bg3Var.I.contains(Integer.valueOf(wweVar.c))) {
                        wu5Var.f(wweVar.b);
                        int i32 = 0;
                        while (true) {
                            int[] iArr16 = qa4Var2.b;
                            i4 = i31;
                            if (i32 < iArr16.length) {
                                String str5 = wweVar.d[iArr16[i32]].n;
                                if (str5 != null) {
                                    wu5Var.c(str5);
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
            pv5 h = wu5Var.h();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            i3 = i;
            int i33 = 0;
            while (i33 < i3) {
                int i34 = i33;
                if (iArr15[i33] != 5) {
                    iArr4 = iArr15;
                } else {
                    xwe xweVar4 = xweVarArr2[i34];
                    iArr4 = iArr15;
                    int i35 = 0;
                    while (i35 < xweVar4.a) {
                        wwe a2 = xweVar4.a(i35);
                        arrayList.add(a2);
                        xwe xweVar5 = xweVar4;
                        int[] iArr17 = (int[]) iArr8[i34][i35].clone();
                        xwe[] xweVarArr3 = xweVarArr2;
                        int[][][] iArr18 = iArr8;
                        for (int i36 = 0; i36 < iArr17.length; i36++) {
                            String str6 = a2.d[i36].n;
                            if (str6 != null && !h.contains(str6)) {
                                iArr17[i36] = b;
                            }
                        }
                        arrayList2.add(iArr17);
                        i35++;
                        xweVarArr2 = xweVarArr3;
                        xweVar4 = xweVar5;
                        iArr8 = iArr18;
                    }
                }
                i33 = i34 + 1;
                iArr15 = iArr4;
                xweVarArr2 = xweVarArr2;
                iArr8 = iArr8;
            }
            iArr2 = iArr15;
            xweVarArr = xweVarArr2;
            iArr3 = iArr8;
            int size = arrayList.size();
            wwe[] wweVarArr2 = new wwe[size];
            if (arrayList.size() == size) {
                z2 = true;
            } else {
                z2 = false;
            }
            evh.q(z2);
            arrayList.toArray(wweVarArr2);
            xwe xweVar6 = new xwe(wweVarArr2);
            int size2 = arrayList2.size();
            int[][] iArr19 = new int[size2];
            if (arrayList2.size() == size2) {
                z3 = true;
            } else {
                z3 = false;
            }
            evh.q(z3);
            arrayList2.toArray(iArr19);
            for (int i37 = 0; i37 < i3; i37++) {
                if (iArr2[i37] == 5) {
                    qa4 k = gg3.k(xweVar6, iArr19, bg3Var);
                    qa4VarArr[i37] = k;
                    if (k == null) {
                        break;
                    }
                    Arrays.fill(iArr19[xweVar6.b(k.a)], b);
                }
            }
        }
        for (int i38 = 0; i38 < i3; i38++) {
            int i39 = iArr2[i38];
            if (i39 != 2 && i39 != 1 && i39 != 3 && i39 != 4 && i39 != 5 && qa4VarArr[i38] == null) {
                qa4VarArr[i38] = gg3.k(xweVarArr[i38], iArr3[i38], bg3Var);
            }
        }
        gg3.c(sz4Var, gg3Var.g, qa4VarArr);
        gg3.a(sz4Var, gg3Var.g, qa4VarArr);
        gg3.b(sz4Var, gg3Var.g, qa4VarArr);
        chi chiVar = gg3Var.e;
        tc3 tc3Var = gg3Var.b;
        tc3Var.getClass();
        chiVar.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (qa4 qa4Var3 : qa4VarArr) {
            if (qa4Var3 != null && qa4Var3.b.length > 1) {
                bv5 p = dv5.p();
                p.c(new na(0L, 0L));
                arrayList3.add(p);
            } else {
                arrayList3.add(null);
            }
        }
        int length4 = qa4VarArr.length;
        long[][] jArr2 = new long[length4];
        for (int i40 = 0; i40 < qa4VarArr.length; i40++) {
            qa4 qa4Var4 = qa4VarArr[i40];
            if (qa4Var4 == null) {
                jArr2[i40] = new long[0];
            } else {
                int[] iArr20 = qa4Var4.b;
                jArr2[i40] = new long[iArr20.length];
                for (int i41 = 0; i41 < iArr20.length; i41++) {
                    long j2 = qa4Var4.a.d[iArr20[i41]].k;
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
        oa.v(arrayList3, jArr4);
        ebh.b(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(lr7.b);
        ?? obj = new Object();
        ebh.b(2, "expectedValuesPerKey");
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
        dv5 q = dv5.q(collection);
        for (int i47 = 0; i47 < q.size(); i47++) {
            int intValue = ((Integer) q.get(i47)).intValue();
            int i48 = iArr22[intValue] + 1;
            iArr22[intValue] = i48;
            jArr4[intValue] = jArr8[intValue][i48];
            oa.v(arrayList3, jArr4);
        }
        for (int i49 = 0; i49 < qa4VarArr.length; i49++) {
            if (arrayList3.get(i49) != null) {
                jArr4[i49] = jArr4[i49] << 1;
            }
        }
        oa.v(arrayList3, jArr4);
        bv5 p2 = dv5.p();
        for (int i50 = 0; i50 < arrayList3.size(); i50++) {
            bv5 bv5Var = (bv5) arrayList3.get(i50);
            if (bv5Var == null) {
                g = oh9.e;
            } else {
                g = bv5Var.g();
            }
            p2.c(g);
        }
        oh9 g2 = p2.g();
        ra4[] ra4VarArr2 = new ra4[qa4VarArr.length];
        for (int i51 = 0; i51 < qa4VarArr.length; i51++) {
            qa4 qa4Var5 = qa4VarArr[i51];
            if (qa4Var5 != null) {
                int[] iArr23 = qa4Var5.b;
                if (iArr23.length != 0) {
                    int length6 = iArr23.length;
                    wwe wweVar2 = qa4Var5.a;
                    if (length6 == 1) {
                        oaVar = new vi0(0, wweVar2, new int[]{iArr23[0]});
                    } else {
                        oaVar = new oa(wweVar2, iArr23, tc3Var, (dv5) g2.get(i51));
                    }
                    ra4VarArr2[i51] = oaVar;
                }
            }
        }
        vi9[] vi9VarArr = new vi9[i2];
        for (int i52 = 0; i52 < i2; i52++) {
            int i53 = ((int[]) sz4Var.b)[i52];
            if (!gg3Var.g.E0.get(i52) && !gg3Var.g.I.contains(Integer.valueOf(i53)) && (((int[]) sz4Var.b)[i52] == -2 || ra4VarArr2[i52] != null)) {
                vi9Var = vi9.c;
            } else {
                vi9Var = null;
            }
            vi9VarArr[i52] = vi9Var;
        }
        gg3Var.g.getClass();
        bg3 bg3Var3 = gg3Var.g;
        if (bg3Var3.w.a != 0) {
            int i54 = 0;
            int i55 = 0;
            int i56 = -1;
            while (true) {
                if (i54 < sz4Var.a) {
                    int i57 = ((int[]) sz4Var.b)[i54];
                    ra4 ra4Var = ra4VarArr2[i54];
                    if (i57 != 1) {
                        if (ra4Var != null) {
                            break;
                        }
                    } else if (ra4Var != null && ra4Var.length() == 1) {
                        if (gg3.j(bg3Var3, iArr3[i54][((xwe[]) sz4Var.c)[i54].b(ra4Var.c())][ra4Var.j(0)], ra4Var.n())) {
                            i55++;
                            i56 = i54;
                        }
                    }
                    i54++;
                } else if (i55 == 1) {
                    if (bg3Var3.w.b) {
                        i5 = 1;
                    } else {
                        i5 = 2;
                    }
                    vi9 vi9Var2 = vi9VarArr[i56];
                    if (vi9Var2 != null && vi9Var2.b) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    vi9VarArr[i56] = new vi9(i5, z7);
                }
            }
        }
        Pair create = Pair.create(vi9VarArr, ra4VarArr2);
        ra4[] ra4VarArr3 = (ra4[]) create.second;
        int length7 = ra4VarArr3.length;
        List[] listArr = new List[length7];
        for (int i58 = 0; i58 < ra4VarArr3.length; i58++) {
            ra4 ra4Var2 = ra4VarArr3[i58];
            if (ra4Var2 != null) {
                oh9Var = dv5.u(ra4Var2);
            } else {
                xr4 xr4Var = dv5.b;
                oh9Var = oh9.e;
            }
            listArr[i58] = oh9Var;
        }
        ?? wu5Var2 = new wu5(4);
        int i59 = 0;
        while (true) {
            int i60 = sz4Var.a;
            xwe[] xweVarArr4 = (xwe[]) sz4Var.c;
            if (i59 >= i60) {
                break;
            }
            xwe xweVar7 = xweVarArr4[i59];
            int i61 = 0;
            while (i61 < xweVar7.a) {
                wwe a3 = xweVar7.a(i61);
                int i62 = xweVarArr4[i59].a(i61).a;
                int[] iArr24 = new int[i62];
                int i63 = 0;
                int i64 = 0;
                while (i64 < i62) {
                    List[] listArr2 = listArr;
                    if ((((int[][][]) sz4Var.e)[i59][i61][i64] & 7) == 4) {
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
                    String str8 = xweVarArr4[i66].a(i61).d[copyOf[i67]].t;
                    int i69 = i68 + 1;
                    if (i68 == 0) {
                        str7 = str8;
                    } else {
                        z9 |= !Objects.equals(str7, str8);
                    }
                    i65 = Math.min(i65, ((int[][][]) sz4Var.e)[i66][i61][i67] & 24);
                    i67++;
                    i68 = i69;
                    copyOf = iArr25;
                }
                if (z9) {
                    i65 = Math.min(i65, ((int[]) sz4Var.d)[i66]);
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
                    iArr26[i71] = ((int[][][]) sz4Var.e)[i66][i61][i71] & 7;
                    int i72 = 0;
                    boolean z10 = false;
                    while (i72 < length7) {
                        List list = listArr3[i72];
                        int i73 = length7;
                        xwe xweVar8 = xweVar7;
                        int i74 = 0;
                        while (true) {
                            if (i74 < list.size()) {
                                ra4 ra4Var3 = (ra4) list.get(i74);
                                int i75 = i74;
                                if (ra4Var3.c().equals(a3) && ra4Var3.u(i71) != -1) {
                                    z10 = true;
                                    break;
                                }
                                i74 = i75 + 1;
                            }
                        }
                        i72++;
                        length7 = i73;
                        xweVar7 = xweVar8;
                    }
                    zArr[i71] = z10;
                    i71++;
                    xweVar7 = xweVar7;
                }
                wu5Var2.c(new hxe(a3, z6, iArr26, zArr));
                i61++;
                listArr = listArr3;
                i59 = i66;
                length7 = length7;
                xweVar7 = xweVar7;
            }
            i59++;
        }
        xwe xweVar9 = (xwe) sz4Var.f;
        for (int i76 = 0; i76 < xweVar9.a; i76++) {
            wwe a4 = xweVar9.a(i76);
            int[] iArr27 = new int[a4.a];
            Arrays.fill(iArr27, 0);
            wu5Var2.c(new hxe(a4, false, iArr27, new boolean[a4.a]));
        }
        gxe gxeVar = new gxe((vi9[]) create.first, (ra4[]) create.second, new ixe(wu5Var2.g()), sz4Var);
        for (int i77 = 0; i77 < gxeVar.b; i77++) {
            boolean r = gxeVar.r(i77);
            ra4[] ra4VarArr4 = (ra4[]) gxeVar.d;
            if (r) {
                if (ra4VarArr4[i77] == null && this.j[i77].b != -2) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                evh.q(z5);
            } else {
                if (ra4VarArr4[i77] == null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                evh.q(z4);
            }
        }
        for (ra4 ra4Var4 : (ra4[]) gxeVar.d) {
            if (ra4Var4 != null) {
                ra4Var4.q(f);
                ra4Var4.h(z);
            }
        }
        return gxeVar;
    }
}
