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
public final class ux6 {
    public final hp6 a;
    public final Object b;
    public final jy9[] c;
    public boolean d;
    public boolean e;
    public boolean f;
    public vx6 g;
    public final boolean[] h;
    public final boolean[] i;
    public final sh0[] j;
    public final lf3 k;
    public final e47 l;
    public ux6 m;
    public r7c n;
    public a8c o;
    public long p;

    public ux6(sh0[] sh0VarArr, long j, lf3 lf3Var, n17 n17Var, e47 e47Var, vx6 vx6Var, a8c a8cVar) {
        this.j = sh0VarArr;
        this.p = j;
        this.k = lf3Var;
        this.l = e47Var;
        r37 r37Var = vx6Var.a;
        Object obj = r37Var.a;
        this.b = obj;
        this.g = vx6Var;
        this.n = r7c.d;
        this.o = a8cVar;
        this.c = new jy9[sh0VarArr.length];
        this.h = new boolean[sh0VarArr.length];
        this.i = new boolean[sh0VarArr.length];
        long j2 = vx6Var.b;
        e47Var.getClass();
        int i = wl8.n;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        r37 a = r37Var.a(pair.second);
        d47 d47Var = (d47) e47Var.e.get(obj2);
        d47Var.getClass();
        e47Var.h.add(d47Var);
        c47 c47Var = (c47) e47Var.g.get(d47Var);
        if (c47Var != null) {
            c47Var.a.f(c47Var.b);
        }
        d47Var.c.add(a);
        hp6 c = d47Var.a.c(a, n17Var, j2);
        e47Var.d.put(c, d47Var);
        e47Var.c();
        this.a = c;
    }

    public final long a(a8c a8cVar, long j, boolean z, boolean[] zArr) {
        boolean[] zArr2;
        sh0[] sh0VarArr;
        boolean[] zArr3;
        jy9[] jy9VarArr;
        boolean z2;
        f94[] f94VarArr = (f94[]) a8cVar.d;
        int i = 0;
        while (true) {
            int i2 = a8cVar.b;
            zArr2 = this.i;
            boolean z3 = true;
            if (i >= i2) {
                break;
            }
            if (z || !a8cVar.p(this.o, i)) {
                z3 = false;
            }
            zArr2[i] = z3;
            i++;
        }
        int i3 = 0;
        while (true) {
            sh0VarArr = this.j;
            int length = sh0VarArr.length;
            zArr3 = zArr2;
            jy9VarArr = this.c;
            if (i3 >= length) {
                break;
            }
            if (sh0VarArr[i3].b == -2) {
                jy9VarArr[i3] = 0;
            }
            i3++;
            zArr2 = zArr3;
        }
        b();
        this.o = a8cVar;
        c();
        long c = this.a.c(f94VarArr, zArr3, jy9VarArr, zArr, j);
        for (int i4 = 0; i4 < sh0VarArr.length; i4++) {
            if (sh0VarArr[i4].b == -2 && this.o.q(i4)) {
                jy9VarArr[i4] = new Object();
            }
        }
        this.f = false;
        for (int i5 = 0; i5 < jy9VarArr.length; i5++) {
            if (jy9VarArr[i5] != 0) {
                v2f.p(a8cVar.q(i5));
                if (sh0VarArr[i5].b != -2) {
                    this.f = true;
                }
            } else {
                if (f94VarArr[i5] == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                v2f.p(z2);
            }
        }
        return c;
    }

    public final void b() {
        if (this.m == null) {
            int i = 0;
            while (true) {
                a8c a8cVar = this.o;
                if (i < a8cVar.b) {
                    boolean q = a8cVar.q(i);
                    f94 f94Var = ((f94[]) this.o.d)[i];
                    if (q && f94Var != null) {
                        f94Var.l();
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
                a8c a8cVar = this.o;
                if (i < a8cVar.b) {
                    boolean q = a8cVar.q(i);
                    f94 f94Var = ((f94[]) this.o.d)[i];
                    if (q && f94Var != null) {
                        f94Var.enable();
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

    public final void f(float f, wxb wxbVar, boolean z) {
        this.e = true;
        this.n = this.a.q();
        a8c j = j(f, wxbVar, z);
        vx6 vx6Var = this.g;
        long j2 = vx6Var.b;
        long j3 = vx6Var.e;
        if (j3 != -9223372036854775807L && j2 >= j3) {
            j2 = Math.max(0L, j3 - 1);
        }
        long a = a(j, j2, false, new boolean[this.j.length]);
        long j4 = this.p;
        vx6 vx6Var2 = this.g;
        this.p = (vx6Var2.b - a) + j4;
        this.g = vx6Var2.b(a, vx6Var2.c);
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
        e47 e47Var = this.l;
        hp6 hp6Var = this.a;
        try {
            IdentityHashMap identityHashMap = e47Var.d;
            d47 d47Var = (d47) identityHashMap.remove(hp6Var);
            d47Var.getClass();
            d47Var.a.o(hp6Var);
            d47Var.c.remove(hp6Var.a);
            if (!identityHashMap.isEmpty()) {
                e47Var.c();
            }
            e47Var.d(d47Var);
        } catch (RuntimeException e) {
            amd.d("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    public final a8c j(float f, wxb wxbVar, boolean z) {
        int i;
        gf3 gf3Var;
        boolean z2;
        int i2;
        int[] iArr;
        Context context;
        String str;
        gf3 gf3Var2;
        int i3;
        e94[] e94VarArr;
        String str2;
        int[] iArr2;
        r7c[] r7cVarArr;
        int[][][] iArr3;
        int i4;
        int i5;
        int[] iArr4;
        kc3 kc3Var;
        se9 f2;
        se9 f3;
        f94[] f94VarArr;
        se9 se9Var;
        th0 naVar;
        int i6;
        int[] iArr5;
        String str3;
        Pair l;
        CaptioningManager captioningManager;
        Locale locale;
        Pair l2;
        int i7;
        boolean z3;
        Context context2;
        int[] iArr6;
        lf3 lf3Var = this.k;
        sh0[] sh0VarArr = this.j;
        r7c r7cVar = this.n;
        lf3Var.getClass();
        int i8 = 1;
        int[] iArr7 = new int[sh0VarArr.length + 1];
        int length = sh0VarArr.length + 1;
        q7c[][] q7cVarArr = new q7c[length];
        int[][][] iArr8 = new int[sh0VarArr.length + 1][];
        for (int i9 = 0; i9 < length; i9++) {
            int i10 = r7cVar.a;
            q7cVarArr[i9] = new q7c[i10];
            iArr8[i9] = new int[i10];
        }
        int length2 = sh0VarArr.length;
        int[] iArr9 = new int[length2];
        for (int i11 = 0; i11 < length2; i11++) {
            iArr9[i11] = sh0VarArr[i11].H();
        }
        int i12 = 0;
        while (i12 < r7cVar.a) {
            q7c a = r7cVar.a(i12);
            int i13 = a.c == 5 ? i8 : 0;
            int length3 = sh0VarArr.length;
            int i14 = i8;
            int i15 = 0;
            int i16 = 0;
            while (i15 < sh0VarArr.length) {
                sh0 sh0Var = sh0VarArr[i15];
                r7c r7cVar2 = r7cVar;
                int[] iArr10 = iArr7;
                int i17 = 0;
                for (int i18 = 0; i18 < a.a; i18++) {
                    i17 = Math.max(i17, sh0Var.G(a.d[i18]) & 7);
                }
                int i19 = iArr10[i15] == 0 ? i14 : 0;
                if (i17 > i16 || (i17 == i16 && i13 != 0 && i14 == 0 && i19 != 0)) {
                    i16 = i17;
                    i14 = i19;
                    length3 = i15;
                }
                i15++;
                r7cVar = r7cVar2;
                iArr7 = iArr10;
            }
            r7c r7cVar3 = r7cVar;
            int[] iArr11 = iArr7;
            if (length3 == sh0VarArr.length) {
                iArr6 = new int[a.a];
            } else {
                sh0 sh0Var2 = sh0VarArr[length3];
                int[] iArr12 = new int[a.a];
                for (int i20 = 0; i20 < a.a; i20++) {
                    iArr12[i20] = sh0Var2.G(a.d[i20]);
                }
                iArr6 = iArr12;
            }
            int i21 = iArr11[length3];
            q7cVarArr[length3][i21] = a;
            iArr8[length3][i21] = iArr6;
            iArr11[length3] = i21 + 1;
            i12++;
            r7cVar = r7cVar3;
            iArr7 = iArr11;
            i8 = i14;
        }
        int[] iArr13 = iArr7;
        int i22 = i8;
        r7c[] r7cVarArr2 = new r7c[sh0VarArr.length];
        String[] strArr = new String[sh0VarArr.length];
        int[] iArr14 = new int[sh0VarArr.length];
        for (int i23 = 0; i23 < sh0VarArr.length; i23++) {
            int i24 = iArr13[i23];
            r7cVarArr2[i23] = new r7c((q7c[]) gic.V(i24, q7cVarArr[i23]));
            iArr8[i23] = (int[][]) gic.V(i24, iArr8[i23]);
            strArr[i23] = sh0VarArr[i23].l();
            iArr14[i23] = sh0VarArr[i23].b;
        }
        int[] iArr15 = iArr14;
        ix4 ix4Var = new ix4(iArr15, r7cVarArr2, iArr9, iArr8, new r7c((q7c[]) gic.V(iArr13[sh0VarArr.length], q7cVarArr[sh0VarArr.length])));
        lf3Var.h = Thread.currentThread();
        Boolean bool = lf3Var.k;
        if (bool == null && (context2 = lf3Var.d) != null) {
            bool = Boolean.valueOf(gic.Q(context2));
            lf3Var.k = bool;
        }
        if (lf3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && lf3Var.i == null) {
            lf3Var.i = new eua(lf3Var.d, new bf3(lf3Var, (byte) 0), bool);
        }
        int i25 = ix4Var.a;
        e94[] e94VarArr2 = new e94[i25];
        lf3.c(ix4Var, lf3Var.g, e94VarArr2);
        lf3.a(ix4Var, lf3Var.g, e94VarArr2);
        lf3.b(ix4Var, lf3Var.g, e94VarArr2);
        gf3 gf3Var3 = lf3Var.g;
        Context context3 = lf3Var.d;
        int i26 = ix4Var.a;
        Pair e = lf3.e(e94VarArr2, i22);
        if (e == null) {
            int i27 = 0;
            while (true) {
                if (i27 >= i26) {
                    i7 = 2;
                    z3 = false;
                    break;
                } else if (2 == iArr15[i27] && r7cVarArr2[i27].a > 0) {
                    i7 = 2;
                    z3 = true;
                    break;
                } else {
                    i27++;
                }
            }
            i = i26;
            gf3Var = gf3Var3;
            i2 = i7;
            context = context3;
            iArr = iArr9;
            z2 = true;
            Pair l3 = lf3.l(1, ix4Var, iArr8, new hg(lf3Var, gf3Var, z3, iArr9, (byte) 3), new b23((byte) 7));
            if (l3 != null) {
                e94VarArr2[((Integer) l3.second).intValue()] = (e94) l3.first;
            }
            e = l3;
        } else {
            i = i26;
            gf3Var = gf3Var3;
            z2 = true;
            i2 = 2;
            iArr = iArr9;
            context = context3;
        }
        if (e == null) {
            str = null;
        } else {
            e94 e94Var = (e94) e.first;
            str = e94Var.a.d[e94Var.b[0]].d;
        }
        Pair e2 = lf3.e(e94VarArr2, i2);
        Pair e3 = lf3.e(e94VarArr2, 4);
        if (e2 == null && e3 == null) {
            if (gf3Var.w.a == i2) {
                int i28 = i;
                gf3Var2 = gf3Var;
                i3 = i28;
                e94VarArr = e94VarArr2;
                str2 = str;
                l2 = null;
            } else {
                Point y = (!gf3Var.k || context == null) ? null : gic.y(context);
                e94VarArr = e94VarArr2;
                int i29 = i;
                gf3Var2 = gf3Var;
                i3 = i29;
                str2 = str;
                l2 = lf3.l(i2, ix4Var, iArr8, new au(gf3Var2, str, iArr, y, (byte) 11), new b23((byte) 6));
            }
            Pair l4 = ((gf3Var2.E || l2 == null) && gf3Var2.w.a != i2) ? lf3.l(4, ix4Var, iArr8, new dv2(gf3Var2, (byte) 20), new b23((byte) 5)) : null;
            if (l4 != null) {
                e94VarArr[((Integer) l4.second).intValue()] = (e94) l4.first;
            } else if (l2 != null) {
                e94VarArr[((Integer) l2.second).intValue()] = (e94) l2.first;
            }
        } else {
            int i30 = i;
            gf3Var2 = gf3Var;
            i3 = i30;
            e94VarArr = e94VarArr2;
            str2 = str;
        }
        if (lf3.e(e94VarArr, 3) == null) {
            if (gf3Var2.w.a == 2) {
                l = null;
            } else {
                if (!gf3Var2.B || context == null || (captioningManager = (CaptioningManager) context.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
                    str3 = null;
                } else {
                    String str4 = gic.a;
                    str3 = locale.toLanguageTag();
                }
                l = lf3.l(3, ix4Var, iArr8, new bw2(gf3Var2, str2, str3, (byte) 5), new b23((byte) 8));
            }
            if (l != null) {
                e94VarArr[((Integer) l.second).intValue()] = (e94) l.first;
            }
        }
        int a2 = my6.a(0, 0, 0, 0);
        if (gf3Var2.w.a == 2) {
            iArr2 = iArr15;
            r7cVarArr = r7cVarArr2;
            iArr3 = iArr8;
        } else {
            int i31 = us5.c;
            ?? as5Var = new as5(4);
            int i32 = 0;
            while (i32 < i25) {
                e94 e94Var2 = e94VarArr[i32];
                if (e94Var2 != null) {
                    q7c q7cVar = e94Var2.a;
                    if (!gf3Var2.E0.get(i32)) {
                        i5 = i32;
                        if (!gf3Var2.I.contains(Integer.valueOf(q7cVar.c))) {
                            as5Var.f(q7cVar.b);
                            int i33 = 0;
                            while (true) {
                                int[] iArr16 = e94Var2.b;
                                iArr4 = iArr15;
                                if (i33 < iArr16.length) {
                                    String str5 = q7cVar.d[iArr16[i33]].n;
                                    if (str5 != null) {
                                        as5Var.c(str5);
                                    }
                                    i33++;
                                    iArr15 = iArr4;
                                }
                            }
                            i32 = i5 + 1;
                            iArr15 = iArr4;
                        }
                        iArr4 = iArr15;
                        i32 = i5 + 1;
                        iArr15 = iArr4;
                    }
                }
                i5 = i32;
                iArr4 = iArr15;
                i32 = i5 + 1;
                iArr15 = iArr4;
            }
            iArr2 = iArr15;
            us5 g = as5Var.g();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int i34 = 0;
            while (i34 < i3) {
                if (iArr2[i34] != 5) {
                    i4 = i34;
                } else {
                    r7c r7cVar4 = r7cVarArr2[i34];
                    i4 = i34;
                    int i35 = 0;
                    while (i35 < r7cVar4.a) {
                        q7c a3 = r7cVar4.a(i35);
                        arrayList.add(a3);
                        r7c[] r7cVarArr3 = r7cVarArr2;
                        int[] iArr17 = (int[]) iArr8[i4][i35].clone();
                        r7c r7cVar5 = r7cVar4;
                        int[][][] iArr18 = iArr8;
                        for (int i36 = 0; i36 < iArr17.length; i36++) {
                            String str6 = a3.d[i36].n;
                            if (str6 != null && !g.contains(str6)) {
                                iArr17[i36] = a2;
                            }
                        }
                        arrayList2.add(iArr17);
                        i35++;
                        r7cVar4 = r7cVar5;
                        r7cVarArr2 = r7cVarArr3;
                        iArr8 = iArr18;
                    }
                }
                i34 = i4 + 1;
                r7cVarArr2 = r7cVarArr2;
                iArr8 = iArr8;
            }
            r7cVarArr = r7cVarArr2;
            iArr3 = iArr8;
            int size = arrayList.size();
            q7c[] q7cVarArr2 = new q7c[size];
            v2f.p(arrayList.size() == size);
            arrayList.toArray(q7cVarArr2);
            r7c r7cVar6 = new r7c(q7cVarArr2);
            int size2 = arrayList2.size();
            int[][] iArr19 = new int[size2];
            v2f.p(arrayList2.size() == size2);
            arrayList2.toArray(iArr19);
            for (int i37 = 0; i37 < i3; i37++) {
                if (iArr2[i37] == 5) {
                    e94 k = lf3.k(r7cVar6, iArr19, gf3Var2);
                    e94VarArr[i37] = k;
                    if (k == null) {
                        break;
                    }
                    Arrays.fill(iArr19[r7cVar6.b(k.a)], a2);
                }
            }
        }
        for (int i38 = 0; i38 < i3; i38++) {
            int i39 = iArr2[i38];
            if (i39 != 2 && i39 != 1 && i39 != 3 && i39 != 4 && i39 != 5 && e94VarArr[i38] == null) {
                e94VarArr[i38] = lf3.k(r7cVarArr[i38], iArr3[i38], gf3Var2);
            }
        }
        lf3.c(ix4Var, lf3Var.g, e94VarArr);
        lf3.a(ix4Var, lf3Var.g, e94VarArr);
        lf3.b(ix4Var, lf3Var.g, e94VarArr);
        wgf wgfVar = lf3Var.e;
        kc3 kc3Var2 = lf3Var.b;
        kc3Var2.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (e94 e94Var3 : e94VarArr) {
            if (e94Var3 != null && e94Var3.b.length > 1) {
                fs5 p = is5.p();
                p.c(new ma(0L, 0L));
                arrayList3.add(p);
            } else {
                arrayList3.add(null);
            }
        }
        int length4 = e94VarArr.length;
        long[][] jArr = new long[length4];
        for (int i40 = 0; i40 < e94VarArr.length; i40++) {
            e94 e94Var4 = e94VarArr[i40];
            if (e94Var4 == null) {
                jArr[i40] = new long[0];
            } else {
                int[] iArr20 = e94Var4.b;
                jArr[i40] = new long[iArr20.length];
                for (int i41 = 0; i41 < iArr20.length; i41++) {
                    long j = e94Var4.a.d[iArr20[i41]].k;
                    long[] jArr2 = jArr[i40];
                    if (j == -1) {
                        j = 0;
                    }
                    jArr2[i41] = j;
                }
                Arrays.sort(jArr[i40]);
            }
        }
        int[] iArr21 = new int[length4];
        long[] jArr3 = new long[length4];
        for (int i42 = 0; i42 < length4; i42++) {
            long[] jArr4 = jArr[i42];
            jArr3[i42] = jArr4.length == 0 ? 0L : jArr4[0];
        }
        na.v(arrayList3, jArr3);
        e3e.b(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(ro7.b);
        ?? obj = new Object();
        e3e.b(2, "expectedValuesPerKey");
        gn7 gn7Var = new gn7(treeMap);
        gn7Var.h = obj;
        int i43 = 0;
        loop13: while (true) {
            if (i43 < length4) {
                long[] jArr5 = jArr[i43];
                if (jArr5.length <= 1) {
                    kc3Var = kc3Var2;
                    i6 = length4;
                    iArr5 = iArr21;
                } else {
                    int length5 = jArr5.length;
                    double[] dArr = new double[length5];
                    kc3Var = kc3Var2;
                    int i44 = 0;
                    while (true) {
                        long[] jArr6 = jArr[i43];
                        i6 = length4;
                        double d = 0.0d;
                        iArr5 = iArr21;
                        if (i44 >= jArr6.length) {
                            break;
                        }
                        long j2 = jArr6[i44];
                        if (j2 != -1) {
                            d = Math.log(j2);
                        }
                        dArr[i44] = d;
                        i44++;
                        length4 = i6;
                        iArr21 = iArr5;
                    }
                    int i45 = length5 - 1;
                    double d2 = dArr[i45] - dArr[0];
                    int i46 = 0;
                    while (i46 < i45) {
                        double d3 = dArr[i46];
                        int i47 = i46 + 1;
                        Double valueOf = Double.valueOf(d2 == 0.0d ? 1.0d : (((d3 + dArr[i47]) * 0.5d) - dArr[0]) / d2);
                        Integer valueOf2 = Integer.valueOf(i43);
                        double d4 = d2;
                        Map map = gn7Var.e;
                        Collection collection = (Collection) map.get(valueOf);
                        if (collection == null) {
                            Collection m = gn7Var.m();
                            if (m.add(valueOf2)) {
                                gn7Var.f++;
                                map.put(valueOf, m);
                            } else {
                                a37.c("New Collection violated the Collection spec");
                                f2 = null;
                                break loop13;
                            }
                        } else if (collection.add(valueOf2)) {
                            gn7Var.f++;
                        }
                        i46 = i47;
                        d2 = d4;
                    }
                    continue;
                }
                i43++;
                length4 = i6;
                iArr21 = iArr5;
                kc3Var2 = kc3Var;
            } else {
                kc3Var = kc3Var2;
                int[] iArr22 = iArr21;
                Collection collection2 = gn7Var.c;
                if (collection2 == null) {
                    collection2 = new q3(gn7Var, (byte) 1);
                    gn7Var.c = collection2;
                }
                is5 q = is5.q(collection2);
                for (int i48 = 0; i48 < q.size(); i48++) {
                    int intValue = ((Integer) q.get(i48)).intValue();
                    int i49 = iArr22[intValue] + 1;
                    iArr22[intValue] = i49;
                    jArr3[intValue] = jArr[intValue][i49];
                    na.v(arrayList3, jArr3);
                }
                for (int i50 = 0; i50 < e94VarArr.length; i50++) {
                    if (arrayList3.get(i50) != null) {
                        jArr3[i50] = jArr3[i50] << 1;
                    }
                }
                na.v(arrayList3, jArr3);
                fs5 p2 = is5.p();
                for (int i51 = 0; i51 < arrayList3.size(); i51++) {
                    fs5 fs5Var = (fs5) arrayList3.get(i51);
                    if (fs5Var == null) {
                        f3 = se9.e;
                    } else {
                        f3 = fs5Var.f();
                    }
                    p2.c(f3);
                }
                f2 = p2.f();
            }
        }
        f94[] f94VarArr2 = new f94[e94VarArr.length];
        for (int i52 = 0; i52 < e94VarArr.length; i52++) {
            e94 e94Var5 = e94VarArr[i52];
            if (e94Var5 != null) {
                int[] iArr23 = e94Var5.b;
                if (iArr23.length != 0) {
                    int length6 = iArr23.length;
                    q7c q7cVar2 = e94Var5.a;
                    if (length6 == 1) {
                        naVar = new th0(0, q7cVar2, new int[]{iArr23[0]});
                    } else {
                        naVar = new na(q7cVar2, iArr23, kc3Var, 10000L, 25000L, 25000L, (is5) f2.get(i52));
                    }
                    f94VarArr2[i52] = naVar;
                }
            }
        }
        zf9[] zf9VarArr = new zf9[i25];
        for (int i53 = 0; i53 < i25; i53++) {
            zf9VarArr[i53] = (lf3Var.g.E0.get(i53) || lf3Var.g.I.contains(Integer.valueOf(((int[]) ix4Var.b)[i53])) || (((int[]) ix4Var.b)[i53] != -2 && f94VarArr2[i53] == null)) ? null : zf9.c;
        }
        lf3Var.g.getClass();
        gf3 gf3Var4 = lf3Var.g;
        if (gf3Var4.w.a != 0) {
            int i54 = 0;
            int i55 = 0;
            int i56 = -1;
            while (true) {
                if (i54 < ix4Var.a) {
                    int i57 = ((int[]) ix4Var.b)[i54];
                    f94 f94Var = f94VarArr2[i54];
                    if (i57 != 1) {
                        if (f94Var != null) {
                            break;
                        }
                    } else if (f94Var != null && f94Var.length() == 1) {
                        if (lf3.j(gf3Var4, iArr3[i54][((r7c[]) ix4Var.c)[i54].b(f94Var.c())][f94Var.j(0)], f94Var.n())) {
                            i55++;
                            i56 = i54;
                        }
                    }
                    i54++;
                } else if (i55 == 1) {
                    int i58 = gf3Var4.w.b ? 1 : 2;
                    zf9 zf9Var = zf9VarArr[i56];
                    zf9VarArr[i56] = new zf9(i58, zf9Var != null && zf9Var.b);
                }
            }
        }
        Pair create = Pair.create(zf9VarArr, f94VarArr2);
        f94[] f94VarArr3 = (f94[]) create.second;
        int length7 = f94VarArr3.length;
        List[] listArr = new List[length7];
        for (int i59 = 0; i59 < f94VarArr3.length; i59++) {
            f94 f94Var2 = f94VarArr3[i59];
            if (f94Var2 != null) {
                se9Var = is5.u(f94Var2);
            } else {
                gs5 gs5Var = is5.b;
                se9Var = se9.e;
            }
            listArr[i59] = se9Var;
        }
        ?? as5Var2 = new as5(4);
        int i60 = 0;
        while (true) {
            int i61 = ix4Var.a;
            r7c[] r7cVarArr4 = (r7c[]) ix4Var.c;
            if (i60 >= i61) {
                break;
            }
            r7c r7cVar7 = r7cVarArr4[i60];
            int i62 = 0;
            while (i62 < r7cVar7.a) {
                q7c a4 = r7cVar7.a(i62);
                int i63 = r7cVarArr4[i60].a(i62).a;
                int[] iArr24 = new int[i63];
                int i64 = 0;
                int i65 = 0;
                while (i65 < i63) {
                    List[] listArr2 = listArr;
                    if ((((int[][][]) ix4Var.e)[i60][i62][i65] & 7) == 4) {
                        iArr24[i64] = i65;
                        i64++;
                    }
                    i65++;
                    listArr = listArr2;
                }
                List[] listArr3 = listArr;
                int[] copyOf = Arrays.copyOf(iArr24, i64);
                int i66 = 16;
                int i67 = i60;
                String str7 = null;
                int i68 = 0;
                boolean z4 = false;
                int i69 = 0;
                while (i68 < copyOf.length) {
                    int[] iArr25 = copyOf;
                    String str8 = r7cVarArr4[i67].a(i62).d[copyOf[i68]].t;
                    int i70 = i69 + 1;
                    if (i69 == 0) {
                        str7 = str8;
                    } else {
                        z4 |= !Objects.equals(str7, str8);
                    }
                    i66 = Math.min(i66, ((int[][][]) ix4Var.e)[i67][i62][i68] & 24);
                    i68++;
                    i69 = i70;
                    copyOf = iArr25;
                }
                if (z4) {
                    i66 = Math.min(i66, ((int[]) ix4Var.d)[i67]);
                }
                boolean z5 = i66 != 0;
                int i71 = a4.a;
                int[] iArr26 = new int[i71];
                boolean[] zArr = new boolean[i71];
                int i72 = 0;
                while (i72 < a4.a) {
                    iArr26[i72] = ((int[][][]) ix4Var.e)[i67][i62][i72] & 7;
                    int i73 = 0;
                    boolean z6 = false;
                    while (i73 < length7) {
                        List list = listArr3[i73];
                        int i74 = length7;
                        r7c r7cVar8 = r7cVar7;
                        int i75 = 0;
                        while (true) {
                            if (i75 < list.size()) {
                                f94 f94Var3 = (f94) list.get(i75);
                                int i76 = i75;
                                if (f94Var3.c().equals(a4) && f94Var3.u(i72) != -1) {
                                    z6 = true;
                                    break;
                                }
                                i75 = i76 + 1;
                            }
                        }
                        i73++;
                        length7 = i74;
                        r7cVar7 = r7cVar8;
                    }
                    zArr[i72] = z6;
                    i72++;
                    r7cVar7 = r7cVar7;
                }
                as5Var2.c(new b8c(a4, z5, iArr26, zArr));
                i62++;
                listArr = listArr3;
                i60 = i67;
                length7 = length7;
                r7cVar7 = r7cVar7;
            }
            i60++;
        }
        r7c r7cVar9 = (r7c) ix4Var.f;
        for (int i77 = 0; i77 < r7cVar9.a; i77++) {
            q7c a5 = r7cVar9.a(i77);
            int[] iArr27 = new int[a5.a];
            Arrays.fill(iArr27, 0);
            as5Var2.c(new b8c(a5, false, iArr27, new boolean[a5.a]));
        }
        a8c a8cVar = new a8c((zf9[]) create.first, (f94[]) create.second, new c8c(as5Var2.f()), ix4Var);
        for (int i78 = 0; i78 < a8cVar.b; i78++) {
            boolean q2 = a8cVar.q(i78);
            f94[] f94VarArr4 = (f94[]) a8cVar.d;
            if (q2) {
                v2f.p(f94VarArr4[i78] != null || this.j[i78].b == -2);
            } else {
                v2f.p(f94VarArr4[i78] == null);
            }
        }
        for (f94 f94Var4 : (f94[]) a8cVar.d) {
            if (f94Var4 != null) {
                f94Var4.q(f);
                f94Var4.h(z);
            }
        }
        return a8cVar;
    }
}
