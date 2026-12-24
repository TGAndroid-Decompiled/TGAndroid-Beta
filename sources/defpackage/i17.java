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
public final class i17 {
    public final ht6 a;
    public final Object b;
    public final t3a[] c;
    public boolean d;
    public boolean e;
    public boolean f;
    public j17 g;
    public final boolean[] h;
    public final boolean[] i;
    public final ei0[] j;
    public final eg3 k;
    public final s77 l;
    public i17 m;
    public tec n;
    public bs6 o;
    public long p;

    public i17(ei0[] ei0VarArr, long j, eg3 eg3Var, ue3 ue3Var, s77 s77Var, j17 j17Var, bs6 bs6Var) {
        this.j = ei0VarArr;
        this.p = j;
        this.k = eg3Var;
        this.l = s77Var;
        f77 f77Var = j17Var.a;
        Object obj = f77Var.a;
        this.b = obj;
        this.g = j17Var;
        this.n = tec.d;
        this.o = bs6Var;
        this.c = new t3a[ei0VarArr.length];
        this.h = new boolean[ei0VarArr.length];
        this.i = new boolean[ei0VarArr.length];
        long j2 = j17Var.b;
        s77Var.getClass();
        int i = er8.n;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        f77 a = f77Var.a(pair.second);
        r77 r77Var = (r77) s77Var.e.get(obj2);
        r77Var.getClass();
        s77Var.h.add(r77Var);
        q77 q77Var = (q77) s77Var.g.get(r77Var);
        if (q77Var != null) {
            q77Var.a.f(q77Var.b);
        }
        r77Var.c.add(a);
        ht6 c = r77Var.a.c(a, ue3Var, j2);
        s77Var.d.put(c, r77Var);
        s77Var.c();
        this.a = c;
    }

    public final long a(bs6 bs6Var, long j, boolean z, boolean[] zArr) {
        boolean[] zArr2;
        ei0[] ei0VarArr;
        boolean[] zArr3;
        t3a[] t3aVarArr;
        boolean z2;
        aa4[] aa4VarArr = (aa4[]) bs6Var.d;
        int i = 0;
        while (true) {
            int i2 = bs6Var.b;
            zArr2 = this.i;
            boolean z3 = true;
            if (i >= i2) {
                break;
            }
            if (z || !bs6Var.q(this.o, i)) {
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
            t3aVarArr = this.c;
            if (i3 >= length) {
                break;
            }
            if (ei0VarArr[i3].b == -2) {
                t3aVarArr[i3] = 0;
            }
            i3++;
            zArr2 = zArr3;
        }
        b();
        this.o = bs6Var;
        c();
        long c = this.a.c(aa4VarArr, zArr3, t3aVarArr, zArr, j);
        for (int i4 = 0; i4 < ei0VarArr.length; i4++) {
            if (ei0VarArr[i4].b == -2 && this.o.r(i4)) {
                t3aVarArr[i4] = new Object();
            }
        }
        this.f = false;
        for (int i5 = 0; i5 < t3aVarArr.length; i5++) {
            if (t3aVarArr[i5] != 0) {
                uaf.p(bs6Var.r(i5));
                if (ei0VarArr[i5].b != -2) {
                    this.f = true;
                }
            } else {
                if (aa4VarArr[i5] == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                uaf.p(z2);
            }
        }
        return c;
    }

    public final void b() {
        if (this.m == null) {
            int i = 0;
            while (true) {
                bs6 bs6Var = this.o;
                if (i < bs6Var.b) {
                    boolean r = bs6Var.r(i);
                    aa4 aa4Var = ((aa4[]) this.o.d)[i];
                    if (r && aa4Var != null) {
                        aa4Var.l();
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
                bs6 bs6Var = this.o;
                if (i < bs6Var.b) {
                    boolean r = bs6Var.r(i);
                    aa4 aa4Var = ((aa4[]) this.o.d)[i];
                    if (r && aa4Var != null) {
                        aa4Var.enable();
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

    public final void f(float f, y4c y4cVar, boolean z) {
        this.e = true;
        this.n = this.a.s();
        bs6 j = j(f, y4cVar, z);
        j17 j17Var = this.g;
        long j2 = j17Var.b;
        long j3 = j17Var.e;
        if (j3 != -9223372036854775807L && j2 >= j3) {
            j2 = Math.max(0L, j3 - 1);
        }
        long a = a(j, j2, false, new boolean[this.j.length]);
        long j4 = this.p;
        j17 j17Var2 = this.g;
        this.p = (j17Var2.b - a) + j4;
        this.g = j17Var2.b(a, j17Var2.c);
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
        s77 s77Var = this.l;
        ht6 ht6Var = this.a;
        try {
            IdentityHashMap identityHashMap = s77Var.d;
            r77 r77Var = (r77) identityHashMap.remove(ht6Var);
            r77Var.getClass();
            r77Var.a.o(ht6Var);
            r77Var.c.remove(ht6Var.a);
            if (!identityHashMap.isEmpty()) {
                s77Var.c();
            }
            s77Var.d(r77Var);
        } catch (RuntimeException e) {
            rtd.d("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    public final bs6 j(float f, y4c y4cVar, boolean z) {
        int i;
        zf3 zf3Var;
        boolean z2;
        int i2;
        int[] iArr;
        Context context;
        String str;
        zf3 zf3Var2;
        int i3;
        z94[] z94VarArr;
        String str2;
        int[] iArr2;
        tec[] tecVarArr;
        int[][][] iArr3;
        boolean z3;
        boolean z4;
        int i4;
        int i5;
        int[] iArr4;
        gk9 f2;
        gk9 f3;
        aa4[] aa4VarArr;
        boolean z5;
        boolean z6;
        boolean z7;
        gk9 gk9Var;
        int i6;
        boolean z8;
        nl9 nl9Var;
        fi0 qaVar;
        int i7;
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
        int i8;
        boolean z9;
        Context context2;
        int i9;
        int[] iArr6;
        int i10;
        eg3 eg3Var = this.k;
        ei0[] ei0VarArr = this.j;
        tec tecVar = this.n;
        eg3Var.getClass();
        int i11 = 1;
        int[] iArr7 = new int[ei0VarArr.length + 1];
        int length = ei0VarArr.length + 1;
        sec[][] secVarArr = new sec[length];
        int[][][] iArr8 = new int[ei0VarArr.length + 1][];
        for (int i12 = 0; i12 < length; i12++) {
            int i13 = tecVar.a;
            secVarArr[i12] = new sec[i13];
            iArr8[i12] = new int[i13];
        }
        int length2 = ei0VarArr.length;
        int[] iArr9 = new int[length2];
        for (int i14 = 0; i14 < length2; i14++) {
            iArr9[i14] = ei0VarArr[i14].H();
        }
        int i15 = 0;
        while (i15 < tecVar.a) {
            sec a = tecVar.a(i15);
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
                tec tecVar2 = tecVar;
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
                tecVar = tecVar2;
                iArr7 = iArr10;
            }
            tec tecVar3 = tecVar;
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
            secVarArr[length3][i22] = a;
            iArr8[length3][i22] = iArr6;
            iArr11[length3] = i22 + 1;
            i15++;
            tecVar = tecVar3;
            iArr7 = iArr11;
            i11 = i16;
        }
        int[] iArr13 = iArr7;
        int i23 = i11;
        tec[] tecVarArr2 = new tec[ei0VarArr.length];
        String[] strArr = new String[ei0VarArr.length];
        int[] iArr14 = new int[ei0VarArr.length];
        for (int i24 = 0; i24 < ei0VarArr.length; i24++) {
            int i25 = iArr13[i24];
            tecVarArr2[i24] = new tec((sec[]) spc.V(i25, secVarArr[i24]));
            iArr8[i24] = (int[][]) spc.V(i25, iArr8[i24]);
            strArr[i24] = ei0VarArr[i24].l();
            iArr14[i24] = ei0VarArr[i24].b;
        }
        int[] iArr15 = iArr14;
        xy4 xy4Var = new xy4(iArr15, tecVarArr2, iArr9, iArr8, new tec((sec[]) spc.V(iArr13[ei0VarArr.length], secVarArr[ei0VarArr.length])));
        eg3Var.h = Thread.currentThread();
        Boolean bool = eg3Var.k;
        if (bool == null && (context2 = eg3Var.d) != null) {
            bool = Boolean.valueOf(spc.Q(context2));
            eg3Var.k = bool;
        }
        if (eg3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && eg3Var.i == null) {
            eg3Var.i = new d0b(eg3Var.d, new uf3(eg3Var, (byte) 0), bool);
        }
        int i26 = xy4Var.a;
        z94[] z94VarArr2 = new z94[i26];
        eg3.c(xy4Var, eg3Var.g, z94VarArr2);
        eg3.a(xy4Var, eg3Var.g, z94VarArr2);
        eg3.b(xy4Var, eg3Var.g, z94VarArr2);
        zf3 zf3Var3 = eg3Var.g;
        Context context3 = eg3Var.d;
        int i27 = xy4Var.a;
        Pair e = eg3.e(z94VarArr2, i23);
        if (e == null) {
            int i28 = 0;
            while (true) {
                if (i28 < i27) {
                    if (2 == iArr15[i28] && tecVarArr2[i28].a > 0) {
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
            zf3Var = zf3Var3;
            i2 = i8;
            context = context3;
            iArr = iArr9;
            z2 = true;
            Pair l4 = eg3.l(1, xy4Var, iArr8, new ug(eg3Var, zf3Var, z9, iArr9, (byte) 3), new t23((byte) 7));
            if (l4 != null) {
                z94VarArr2[((Integer) l4.second).intValue()] = (z94) l4.first;
            }
            e = l4;
        } else {
            i = i27;
            zf3Var = zf3Var3;
            z2 = true;
            i2 = 2;
            iArr = iArr9;
            context = context3;
        }
        if (e == null) {
            str = null;
        } else {
            z94 z94Var = (z94) e.first;
            str = z94Var.a.d[z94Var.b[0]].d;
        }
        Pair e2 = eg3.e(z94VarArr2, i2);
        Pair e3 = eg3.e(z94VarArr2, 4);
        if (e2 == null && e3 == null) {
            if (zf3Var.w.a == i2) {
                int i29 = i;
                zf3Var2 = zf3Var;
                i3 = i29;
                z94VarArr = z94VarArr2;
                str2 = str;
                l2 = null;
            } else {
                if (zf3Var.k && context != null) {
                    point = spc.y(context);
                } else {
                    point = null;
                }
                z94VarArr = z94VarArr2;
                int i30 = i;
                zf3Var2 = zf3Var;
                i3 = i30;
                str2 = str;
                l2 = eg3.l(i2, xy4Var, iArr8, new mu(zf3Var2, str, iArr, point, (byte) 11), new t23((byte) 6));
            }
            if ((!zf3Var2.E && l2 != null) || zf3Var2.w.a == i2) {
                l3 = null;
            } else {
                l3 = eg3.l(4, xy4Var, iArr8, new uv2(zf3Var2, (byte) 20), new t23((byte) 5));
            }
            if (l3 != null) {
                z94VarArr[((Integer) l3.second).intValue()] = (z94) l3.first;
            } else if (l2 != null) {
                z94VarArr[((Integer) l2.second).intValue()] = (z94) l2.first;
            }
        } else {
            int i31 = i;
            zf3Var2 = zf3Var;
            i3 = i31;
            z94VarArr = z94VarArr2;
            str2 = str;
        }
        if (eg3.e(z94VarArr, 3) == null) {
            if (zf3Var2.w.a == 2) {
                l = null;
            } else {
                if (zf3Var2.B && context != null && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled() && (locale = captioningManager.getLocale()) != null) {
                    String str4 = spc.a;
                    str3 = locale.toLanguageTag();
                } else {
                    str3 = null;
                }
                l = eg3.l(3, xy4Var, iArr8, new tw2(zf3Var2, str2, str3, (byte) 5), new t23((byte) 8));
            }
            if (l != null) {
                z94VarArr[((Integer) l.second).intValue()] = (z94) l.first;
            }
        }
        int a2 = j47.a(0, 0, 0, 0);
        if (zf3Var2.w.a == 2) {
            iArr2 = iArr15;
            tecVarArr = tecVarArr2;
            iArr3 = iArr8;
        } else {
            int i32 = xv5.c;
            ?? dv5Var = new dv5(4);
            int i33 = 0;
            while (i33 < i26) {
                z94 z94Var2 = z94VarArr[i33];
                if (z94Var2 != null) {
                    sec secVar = z94Var2.a;
                    if (!zf3Var2.E0.get(i33)) {
                        i5 = i33;
                        if (!zf3Var2.I.contains(Integer.valueOf(secVar.c))) {
                            dv5Var.f(secVar.b);
                            int i34 = 0;
                            while (true) {
                                int[] iArr16 = z94Var2.b;
                                iArr4 = iArr15;
                                if (i34 < iArr16.length) {
                                    String str5 = secVar.d[iArr16[i34]].n;
                                    if (str5 != null) {
                                        dv5Var.c(str5);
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
            xv5 g = dv5Var.g();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int i35 = 0;
            while (i35 < i3) {
                if (iArr2[i35] != 5) {
                    i4 = i35;
                } else {
                    tec tecVar4 = tecVarArr2[i35];
                    i4 = i35;
                    int i36 = 0;
                    while (i36 < tecVar4.a) {
                        sec a3 = tecVar4.a(i36);
                        arrayList.add(a3);
                        tec[] tecVarArr3 = tecVarArr2;
                        int[] iArr17 = (int[]) iArr8[i4][i36].clone();
                        tec tecVar5 = tecVar4;
                        int[][][] iArr18 = iArr8;
                        for (int i37 = 0; i37 < iArr17.length; i37++) {
                            String str6 = a3.d[i37].n;
                            if (str6 != null && !g.contains(str6)) {
                                iArr17[i37] = a2;
                            }
                        }
                        arrayList2.add(iArr17);
                        i36++;
                        tecVar4 = tecVar5;
                        tecVarArr2 = tecVarArr3;
                        iArr8 = iArr18;
                    }
                }
                i35 = i4 + 1;
                tecVarArr2 = tecVarArr2;
                iArr8 = iArr8;
            }
            tecVarArr = tecVarArr2;
            iArr3 = iArr8;
            int size = arrayList.size();
            sec[] secVarArr2 = new sec[size];
            if (arrayList.size() == size) {
                z3 = true;
            } else {
                z3 = false;
            }
            uaf.p(z3);
            arrayList.toArray(secVarArr2);
            tec tecVar6 = new tec(secVarArr2);
            int size2 = arrayList2.size();
            int[][] iArr19 = new int[size2];
            if (arrayList2.size() == size2) {
                z4 = true;
            } else {
                z4 = false;
            }
            uaf.p(z4);
            arrayList2.toArray(iArr19);
            for (int i38 = 0; i38 < i3; i38++) {
                if (iArr2[i38] == 5) {
                    z94 k = eg3.k(tecVar6, iArr19, zf3Var2);
                    z94VarArr[i38] = k;
                    if (k == null) {
                        break;
                    }
                    Arrays.fill(iArr19[tecVar6.b(k.a)], a2);
                }
            }
        }
        for (int i39 = 0; i39 < i3; i39++) {
            int i40 = iArr2[i39];
            if (i40 != 2 && i40 != 1 && i40 != 3 && i40 != 4 && i40 != 5 && z94VarArr[i39] == null) {
                z94VarArr[i39] = eg3.k(tecVarArr[i39], iArr3[i39], zf3Var2);
            }
        }
        eg3.c(xy4Var, eg3Var.g, z94VarArr);
        eg3.a(xy4Var, eg3Var.g, z94VarArr);
        eg3.b(xy4Var, eg3Var.g, z94VarArr);
        qof qofVar = eg3Var.e;
        bd3 bd3Var = eg3Var.b;
        bd3Var.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (z94 z94Var3 : z94VarArr) {
            if (z94Var3 != null && z94Var3.b.length > 1) {
                iv5 p = lv5.p();
                p.c(new pa(0L, 0L));
                arrayList3.add(p);
            } else {
                arrayList3.add(null);
            }
        }
        int length4 = z94VarArr.length;
        long[][] jArr2 = new long[length4];
        for (int i41 = 0; i41 < z94VarArr.length; i41++) {
            z94 z94Var4 = z94VarArr[i41];
            if (z94Var4 == null) {
                jArr2[i41] = new long[0];
            } else {
                int[] iArr20 = z94Var4.b;
                jArr2[i41] = new long[iArr20.length];
                for (int i42 = 0; i42 < iArr20.length; i42++) {
                    long j2 = z94Var4.a.d[iArr20[i42]].k;
                    long[] jArr3 = jArr2[i41];
                    if (j2 == -1) {
                        j2 = 0;
                    }
                    jArr3[i42] = j2;
                }
                Arrays.sort(jArr2[i41]);
            }
        }
        int[] iArr21 = new int[length4];
        long[] jArr4 = new long[length4];
        for (int i43 = 0; i43 < length4; i43++) {
            long[] jArr5 = jArr2[i43];
            if (jArr5.length == 0) {
                j = 0;
            } else {
                j = jArr5[0];
            }
            jArr4[i43] = j;
        }
        qa.v(arrayList3, jArr4);
        uae.b(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(is7.b);
        ?? obj = new Object();
        uae.b(2, "expectedValuesPerKey");
        wq7 wq7Var = new wq7(treeMap);
        wq7Var.h = obj;
        int i44 = 0;
        loop13: while (true) {
            if (i44 < length4) {
                long[] jArr6 = jArr2[i44];
                if (jArr6.length <= 1) {
                    i7 = length4;
                    iArr5 = iArr21;
                    jArr = jArr2;
                } else {
                    int length5 = jArr6.length;
                    double[] dArr = new double[length5];
                    i7 = length4;
                    int i45 = 0;
                    while (true) {
                        long[] jArr7 = jArr2[i44];
                        iArr5 = iArr21;
                        double d2 = 0.0d;
                        jArr = jArr2;
                        if (i45 >= jArr7.length) {
                            break;
                        }
                        long j3 = jArr7[i45];
                        if (j3 != -1) {
                            d2 = Math.log(j3);
                        }
                        dArr[i45] = d2;
                        i45++;
                        iArr21 = iArr5;
                        jArr2 = jArr;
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
                        double d6 = d3;
                        Integer valueOf2 = Integer.valueOf(i44);
                        Map map = wq7Var.e;
                        Collection collection = (Collection) map.get(valueOf);
                        if (collection == null) {
                            Collection m = wq7Var.m();
                            if (m.add(valueOf2)) {
                                wq7Var.f++;
                                map.put(valueOf, m);
                            } else {
                                o67.b("New Collection violated the Collection spec");
                                f2 = null;
                                break loop13;
                            }
                        } else if (collection.add(valueOf2)) {
                            wq7Var.f++;
                        }
                        d3 = d6;
                        i47 = i48;
                    }
                    continue;
                }
                i44++;
                length4 = i7;
                iArr21 = iArr5;
                jArr2 = jArr;
            } else {
                int[] iArr22 = iArr21;
                long[][] jArr8 = jArr2;
                Collection collection2 = wq7Var.c;
                if (collection2 == null) {
                    collection2 = new q3(wq7Var, (byte) 1);
                    wq7Var.c = collection2;
                }
                lv5 q = lv5.q(collection2);
                for (int i49 = 0; i49 < q.size(); i49++) {
                    int intValue = ((Integer) q.get(i49)).intValue();
                    int i50 = iArr22[intValue] + 1;
                    iArr22[intValue] = i50;
                    jArr4[intValue] = jArr8[intValue][i50];
                    qa.v(arrayList3, jArr4);
                }
                for (int i51 = 0; i51 < z94VarArr.length; i51++) {
                    if (arrayList3.get(i51) != null) {
                        jArr4[i51] = jArr4[i51] << 1;
                    }
                }
                qa.v(arrayList3, jArr4);
                iv5 p2 = lv5.p();
                for (int i52 = 0; i52 < arrayList3.size(); i52++) {
                    iv5 iv5Var = (iv5) arrayList3.get(i52);
                    if (iv5Var == null) {
                        f3 = gk9.e;
                    } else {
                        f3 = iv5Var.f();
                    }
                    p2.c(f3);
                }
                f2 = p2.f();
            }
        }
        aa4[] aa4VarArr2 = new aa4[z94VarArr.length];
        for (int i53 = 0; i53 < z94VarArr.length; i53++) {
            z94 z94Var5 = z94VarArr[i53];
            if (z94Var5 != null) {
                int[] iArr23 = z94Var5.b;
                if (iArr23.length != 0) {
                    int length6 = iArr23.length;
                    sec secVar2 = z94Var5.a;
                    if (length6 == 1) {
                        qaVar = new fi0(0, secVar2, new int[]{iArr23[0]});
                    } else {
                        qaVar = new qa(secVar2, iArr23, bd3Var, (lv5) f2.get(i53));
                    }
                    aa4VarArr2[i53] = qaVar;
                }
            }
        }
        nl9[] nl9VarArr = new nl9[i26];
        for (int i54 = 0; i54 < i26; i54++) {
            int i55 = ((int[]) xy4Var.b)[i54];
            if (!eg3Var.g.E0.get(i54) && !eg3Var.g.I.contains(Integer.valueOf(i55)) && (((int[]) xy4Var.b)[i54] == -2 || aa4VarArr2[i54] != null)) {
                nl9Var = nl9.c;
            } else {
                nl9Var = null;
            }
            nl9VarArr[i54] = nl9Var;
        }
        eg3Var.g.getClass();
        zf3 zf3Var4 = eg3Var.g;
        if (zf3Var4.w.a != 0) {
            int i56 = 0;
            int i57 = 0;
            int i58 = -1;
            while (true) {
                if (i56 < xy4Var.a) {
                    int i59 = ((int[]) xy4Var.b)[i56];
                    aa4 aa4Var = aa4VarArr2[i56];
                    if (i59 != 1) {
                        if (aa4Var != null) {
                            break;
                        }
                    } else if (aa4Var != null && aa4Var.length() == 1) {
                        if (eg3.j(zf3Var4, iArr3[i56][((tec[]) xy4Var.c)[i56].b(aa4Var.c())][aa4Var.j(0)], aa4Var.n())) {
                            i57++;
                            i58 = i56;
                        }
                    }
                    i56++;
                } else if (i57 == 1) {
                    if (zf3Var4.w.b) {
                        i6 = 1;
                    } else {
                        i6 = 2;
                    }
                    nl9 nl9Var2 = nl9VarArr[i58];
                    if (nl9Var2 != null && nl9Var2.b) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    nl9VarArr[i58] = new nl9(i6, z8);
                }
            }
        }
        Pair create = Pair.create(nl9VarArr, aa4VarArr2);
        aa4[] aa4VarArr3 = (aa4[]) create.second;
        int length7 = aa4VarArr3.length;
        List[] listArr = new List[length7];
        for (int i60 = 0; i60 < aa4VarArr3.length; i60++) {
            aa4 aa4Var2 = aa4VarArr3[i60];
            if (aa4Var2 != null) {
                gk9Var = lv5.u(aa4Var2);
            } else {
                jv5 jv5Var = lv5.b;
                gk9Var = gk9.e;
            }
            listArr[i60] = gk9Var;
        }
        ?? dv5Var2 = new dv5(4);
        int i61 = 0;
        while (true) {
            int i62 = xy4Var.a;
            tec[] tecVarArr4 = (tec[]) xy4Var.c;
            if (i61 >= i62) {
                break;
            }
            tec tecVar7 = tecVarArr4[i61];
            int i63 = 0;
            while (i63 < tecVar7.a) {
                sec a4 = tecVar7.a(i63);
                int i64 = tecVarArr4[i61].a(i63).a;
                int[] iArr24 = new int[i64];
                int i65 = 0;
                int i66 = 0;
                while (i66 < i64) {
                    List[] listArr2 = listArr;
                    if ((((int[][][]) xy4Var.e)[i61][i63][i66] & 7) == 4) {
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
                    String str8 = tecVarArr4[i68].a(i63).d[copyOf[i69]].t;
                    int i71 = i70 + 1;
                    if (i70 == 0) {
                        str7 = str8;
                    } else {
                        z10 |= !Objects.equals(str7, str8);
                    }
                    i67 = Math.min(i67, ((int[][][]) xy4Var.e)[i68][i63][i69] & 24);
                    i69++;
                    i70 = i71;
                    copyOf = iArr25;
                }
                if (z10) {
                    i67 = Math.min(i67, ((int[]) xy4Var.d)[i68]);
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
                    iArr26[i73] = ((int[][][]) xy4Var.e)[i68][i63][i73] & 7;
                    int i74 = 0;
                    boolean z11 = false;
                    while (i74 < length7) {
                        List list = listArr3[i74];
                        int i75 = length7;
                        tec tecVar8 = tecVar7;
                        int i76 = 0;
                        while (true) {
                            if (i76 < list.size()) {
                                aa4 aa4Var3 = (aa4) list.get(i76);
                                int i77 = i76;
                                if (aa4Var3.c().equals(a4) && aa4Var3.u(i73) != -1) {
                                    z11 = true;
                                    break;
                                }
                                i76 = i77 + 1;
                            }
                        }
                        i74++;
                        length7 = i75;
                        tecVar7 = tecVar8;
                    }
                    zArr[i73] = z11;
                    i73++;
                    tecVar7 = tecVar7;
                }
                dv5Var2.c(new cfc(a4, z7, iArr26, zArr));
                i63++;
                listArr = listArr3;
                i61 = i68;
                length7 = length7;
                tecVar7 = tecVar7;
            }
            i61++;
        }
        tec tecVar9 = (tec) xy4Var.f;
        for (int i78 = 0; i78 < tecVar9.a; i78++) {
            sec a5 = tecVar9.a(i78);
            int[] iArr27 = new int[a5.a];
            Arrays.fill(iArr27, 0);
            dv5Var2.c(new cfc(a5, false, iArr27, new boolean[a5.a]));
        }
        bs6 bs6Var = new bs6((nl9[]) create.first, (aa4[]) create.second, new dfc(dv5Var2.f()), xy4Var);
        for (int i79 = 0; i79 < bs6Var.b; i79++) {
            boolean r = bs6Var.r(i79);
            aa4[] aa4VarArr4 = (aa4[]) bs6Var.d;
            if (r) {
                if (aa4VarArr4[i79] == null && this.j[i79].b != -2) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                uaf.p(z6);
            } else {
                if (aa4VarArr4[i79] == null) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                uaf.p(z5);
            }
        }
        for (aa4 aa4Var4 : (aa4[]) bs6Var.d) {
            if (aa4Var4 != null) {
                aa4Var4.q(f);
                aa4Var4.h(z);
            }
        }
        return bs6Var;
    }
}
