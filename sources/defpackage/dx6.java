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
public final class dx6 {
    public final po6 a;
    public final Object b;
    public final tx9[] c;
    public boolean d;
    public boolean e;
    public boolean f;
    public ex6 g;
    public final boolean[] h;
    public final boolean[] i;
    public final fh0[] j;
    public final se3 k;
    public final m37 l;
    public dx6 m;
    public x6c n;
    public g7c o;
    public long p;

    public dx6(fh0[] fh0VarArr, long j, se3 se3Var, v07 v07Var, m37 m37Var, ex6 ex6Var, g7c g7cVar) {
        this.j = fh0VarArr;
        this.p = j;
        this.k = se3Var;
        this.l = m37Var;
        z27 z27Var = ex6Var.a;
        Object obj = z27Var.a;
        this.b = obj;
        this.g = ex6Var;
        this.n = x6c.d;
        this.o = g7cVar;
        this.c = new tx9[fh0VarArr.length];
        this.h = new boolean[fh0VarArr.length];
        this.i = new boolean[fh0VarArr.length];
        long j2 = ex6Var.b;
        m37Var.getClass();
        int i = gl8.n;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        z27 a = z27Var.a(pair.second);
        l37 l37Var = (l37) m37Var.e.get(obj2);
        l37Var.getClass();
        m37Var.h.add(l37Var);
        k37 k37Var = (k37) m37Var.g.get(l37Var);
        if (k37Var != null) {
            k37Var.a.f(k37Var.b);
        }
        l37Var.c.add(a);
        po6 c = l37Var.a.c(a, v07Var, j2);
        m37Var.d.put(c, l37Var);
        m37Var.c();
        this.a = c;
    }

    public final long a(g7c g7cVar, long j, boolean z, boolean[] zArr) {
        boolean[] zArr2;
        fh0[] fh0VarArr;
        boolean[] zArr3;
        tx9[] tx9VarArr;
        boolean z2;
        l84[] l84VarArr = (l84[]) g7cVar.d;
        int i = 0;
        while (true) {
            int i2 = g7cVar.b;
            zArr2 = this.i;
            boolean z3 = true;
            if (i >= i2) {
                break;
            }
            if (z || !g7cVar.p(this.o, i)) {
                z3 = false;
            }
            zArr2[i] = z3;
            i++;
        }
        int i3 = 0;
        while (true) {
            fh0VarArr = this.j;
            int length = fh0VarArr.length;
            zArr3 = zArr2;
            tx9VarArr = this.c;
            if (i3 >= length) {
                break;
            }
            if (fh0VarArr[i3].b == -2) {
                tx9VarArr[i3] = 0;
            }
            i3++;
            zArr2 = zArr3;
        }
        b();
        this.o = g7cVar;
        c();
        long c = this.a.c(l84VarArr, zArr3, tx9VarArr, zArr, j);
        for (int i4 = 0; i4 < fh0VarArr.length; i4++) {
            if (fh0VarArr[i4].b == -2 && this.o.q(i4)) {
                tx9VarArr[i4] = new Object();
            }
        }
        this.f = false;
        for (int i5 = 0; i5 < tx9VarArr.length; i5++) {
            if (tx9VarArr[i5] != 0) {
                x1f.p(g7cVar.q(i5));
                if (fh0VarArr[i5].b != -2) {
                    this.f = true;
                }
            } else {
                if (l84VarArr[i5] == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                x1f.p(z2);
            }
        }
        return c;
    }

    public final void b() {
        if (this.m == null) {
            int i = 0;
            while (true) {
                g7c g7cVar = this.o;
                if (i < g7cVar.b) {
                    boolean q = g7cVar.q(i);
                    l84 l84Var = ((l84[]) this.o.d)[i];
                    if (q && l84Var != null) {
                        l84Var.l();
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
                g7c g7cVar = this.o;
                if (i < g7cVar.b) {
                    boolean q = g7cVar.q(i);
                    l84 l84Var = ((l84[]) this.o.d)[i];
                    if (q && l84Var != null) {
                        l84Var.enable();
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

    public final void f(float f, cxb cxbVar, boolean z) {
        this.e = true;
        this.n = this.a.q();
        g7c j = j(f, cxbVar, z);
        ex6 ex6Var = this.g;
        long j2 = ex6Var.b;
        long j3 = ex6Var.e;
        if (j3 != -9223372036854775807L && j2 >= j3) {
            j2 = Math.max(0L, j3 - 1);
        }
        long a = a(j, j2, false, new boolean[this.j.length]);
        long j4 = this.p;
        ex6 ex6Var2 = this.g;
        this.p = (ex6Var2.b - a) + j4;
        this.g = ex6Var2.b(a, ex6Var2.c);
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
        m37 m37Var = this.l;
        po6 po6Var = this.a;
        try {
            IdentityHashMap identityHashMap = m37Var.d;
            l37 l37Var = (l37) identityHashMap.remove(po6Var);
            l37Var.getClass();
            l37Var.a.o(po6Var);
            l37Var.c.remove(po6Var.a);
            if (!identityHashMap.isEmpty()) {
                m37Var.c();
            }
            m37Var.d(l37Var);
        } catch (RuntimeException e) {
            ald.d("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    public final g7c j(float f, cxb cxbVar, boolean z) {
        int i;
        ne3 ne3Var;
        boolean z2;
        int i2;
        int[] iArr;
        Context context;
        String str;
        ne3 ne3Var2;
        int i3;
        k84[] k84VarArr;
        String str2;
        int[] iArr2;
        x6c[] x6cVarArr;
        int[][][] iArr3;
        int i4;
        int i5;
        int[] iArr4;
        rb3 rb3Var;
        ce9 f2;
        ce9 f3;
        l84[] l84VarArr;
        ce9 ce9Var;
        gh0 maVar;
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
        se3 se3Var = this.k;
        fh0[] fh0VarArr = this.j;
        x6c x6cVar = this.n;
        se3Var.getClass();
        int i8 = 1;
        int[] iArr7 = new int[fh0VarArr.length + 1];
        int length = fh0VarArr.length + 1;
        w6c[][] w6cVarArr = new w6c[length];
        int[][][] iArr8 = new int[fh0VarArr.length + 1][];
        for (int i9 = 0; i9 < length; i9++) {
            int i10 = x6cVar.a;
            w6cVarArr[i9] = new w6c[i10];
            iArr8[i9] = new int[i10];
        }
        int length2 = fh0VarArr.length;
        int[] iArr9 = new int[length2];
        for (int i11 = 0; i11 < length2; i11++) {
            iArr9[i11] = fh0VarArr[i11].H();
        }
        int i12 = 0;
        while (i12 < x6cVar.a) {
            w6c a = x6cVar.a(i12);
            int i13 = a.c == 5 ? i8 : 0;
            int length3 = fh0VarArr.length;
            int i14 = i8;
            int i15 = 0;
            int i16 = 0;
            while (i15 < fh0VarArr.length) {
                fh0 fh0Var = fh0VarArr[i15];
                x6c x6cVar2 = x6cVar;
                int[] iArr10 = iArr7;
                int i17 = 0;
                for (int i18 = 0; i18 < a.a; i18++) {
                    i17 = Math.max(i17, fh0Var.G(a.d[i18]) & 7);
                }
                int i19 = iArr10[i15] == 0 ? i14 : 0;
                if (i17 > i16 || (i17 == i16 && i13 != 0 && i14 == 0 && i19 != 0)) {
                    i16 = i17;
                    i14 = i19;
                    length3 = i15;
                }
                i15++;
                x6cVar = x6cVar2;
                iArr7 = iArr10;
            }
            x6c x6cVar3 = x6cVar;
            int[] iArr11 = iArr7;
            if (length3 == fh0VarArr.length) {
                iArr6 = new int[a.a];
            } else {
                fh0 fh0Var2 = fh0VarArr[length3];
                int[] iArr12 = new int[a.a];
                for (int i20 = 0; i20 < a.a; i20++) {
                    iArr12[i20] = fh0Var2.G(a.d[i20]);
                }
                iArr6 = iArr12;
            }
            int i21 = iArr11[length3];
            w6cVarArr[length3][i21] = a;
            iArr8[length3][i21] = iArr6;
            iArr11[length3] = i21 + 1;
            i12++;
            x6cVar = x6cVar3;
            iArr7 = iArr11;
            i8 = i14;
        }
        int[] iArr13 = iArr7;
        int i22 = i8;
        x6c[] x6cVarArr2 = new x6c[fh0VarArr.length];
        String[] strArr = new String[fh0VarArr.length];
        int[] iArr14 = new int[fh0VarArr.length];
        for (int i23 = 0; i23 < fh0VarArr.length; i23++) {
            int i24 = iArr13[i23];
            x6cVarArr2[i23] = new x6c((w6c[]) jhc.V(i24, w6cVarArr[i23]));
            iArr8[i23] = (int[][]) jhc.V(i24, iArr8[i23]);
            strArr[i23] = fh0VarArr[i23].l();
            iArr14[i23] = fh0VarArr[i23].b;
        }
        int[] iArr15 = iArr14;
        pw4 pw4Var = new pw4(iArr15, x6cVarArr2, iArr9, iArr8, new x6c((w6c[]) jhc.V(iArr13[fh0VarArr.length], w6cVarArr[fh0VarArr.length])));
        se3Var.h = Thread.currentThread();
        Boolean bool = se3Var.k;
        if (bool == null && (context2 = se3Var.d) != null) {
            bool = Boolean.valueOf(jhc.Q(context2));
            se3Var.k = bool;
        }
        if (se3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && se3Var.i == null) {
            se3Var.i = new lta(se3Var.d, new ie3(se3Var, (byte) 0), bool);
        }
        int i25 = pw4Var.a;
        k84[] k84VarArr2 = new k84[i25];
        se3.c(pw4Var, se3Var.g, k84VarArr2);
        se3.a(pw4Var, se3Var.g, k84VarArr2);
        se3.b(pw4Var, se3Var.g, k84VarArr2);
        ne3 ne3Var3 = se3Var.g;
        Context context3 = se3Var.d;
        int i26 = pw4Var.a;
        Pair e = se3.e(k84VarArr2, i22);
        if (e == null) {
            int i27 = 0;
            while (true) {
                if (i27 >= i26) {
                    i7 = 2;
                    z3 = false;
                    break;
                } else if (2 == iArr15[i27] && x6cVarArr2[i27].a > 0) {
                    i7 = 2;
                    z3 = true;
                    break;
                } else {
                    i27++;
                }
            }
            i = i26;
            ne3Var = ne3Var3;
            i2 = i7;
            context = context3;
            iArr = iArr9;
            z2 = true;
            Pair l3 = se3.l(1, pw4Var, iArr8, new zf(se3Var, ne3Var, z3, iArr9, (byte) 3), new i13((byte) 7));
            if (l3 != null) {
                k84VarArr2[((Integer) l3.second).intValue()] = (k84) l3.first;
            }
            e = l3;
        } else {
            i = i26;
            ne3Var = ne3Var3;
            z2 = true;
            i2 = 2;
            iArr = iArr9;
            context = context3;
        }
        if (e == null) {
            str = null;
        } else {
            k84 k84Var = (k84) e.first;
            str = k84Var.a.d[k84Var.b[0]].d;
        }
        Pair e2 = se3.e(k84VarArr2, i2);
        Pair e3 = se3.e(k84VarArr2, 4);
        if (e2 == null && e3 == null) {
            if (ne3Var.w.a == i2) {
                int i28 = i;
                ne3Var2 = ne3Var;
                i3 = i28;
                k84VarArr = k84VarArr2;
                str2 = str;
                l2 = null;
            } else {
                Point y = (!ne3Var.k || context == null) ? null : jhc.y(context);
                k84VarArr = k84VarArr2;
                int i29 = i;
                ne3Var2 = ne3Var;
                i3 = i29;
                str2 = str;
                l2 = se3.l(i2, pw4Var, iArr8, new nt(ne3Var2, str, iArr, y, (byte) 11), new i13((byte) 6));
            }
            Pair l4 = ((ne3Var2.E || l2 == null) && ne3Var2.w.a != i2) ? se3.l(4, pw4Var, iArr8, new ku2(ne3Var2, (byte) 20), new i13((byte) 5)) : null;
            if (l4 != null) {
                k84VarArr[((Integer) l4.second).intValue()] = (k84) l4.first;
            } else if (l2 != null) {
                k84VarArr[((Integer) l2.second).intValue()] = (k84) l2.first;
            }
        } else {
            int i30 = i;
            ne3Var2 = ne3Var;
            i3 = i30;
            k84VarArr = k84VarArr2;
            str2 = str;
        }
        if (se3.e(k84VarArr, 3) == null) {
            if (ne3Var2.w.a == 2) {
                l = null;
            } else {
                if (!ne3Var2.B || context == null || (captioningManager = (CaptioningManager) context.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
                    str3 = null;
                } else {
                    String str4 = jhc.a;
                    str3 = locale.toLanguageTag();
                }
                l = se3.l(3, pw4Var, iArr8, new iv2(ne3Var2, str2, str3, (byte) 5), new i13((byte) 8));
            }
            if (l != null) {
                k84VarArr[((Integer) l.second).intValue()] = (k84) l.first;
            }
        }
        int a2 = sw6.a(0, 0, 0, 0);
        if (ne3Var2.w.a == 2) {
            iArr2 = iArr15;
            x6cVarArr = x6cVarArr2;
            iArr3 = iArr8;
        } else {
            int i31 = bs5.c;
            ?? hr5Var = new hr5(4);
            int i32 = 0;
            while (i32 < i25) {
                k84 k84Var2 = k84VarArr[i32];
                if (k84Var2 != null) {
                    w6c w6cVar = k84Var2.a;
                    if (!ne3Var2.E0.get(i32)) {
                        i5 = i32;
                        if (!ne3Var2.I.contains(Integer.valueOf(w6cVar.c))) {
                            hr5Var.f(w6cVar.b);
                            int i33 = 0;
                            while (true) {
                                int[] iArr16 = k84Var2.b;
                                iArr4 = iArr15;
                                if (i33 < iArr16.length) {
                                    String str5 = w6cVar.d[iArr16[i33]].n;
                                    if (str5 != null) {
                                        hr5Var.c(str5);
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
            bs5 g = hr5Var.g();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int i34 = 0;
            while (i34 < i3) {
                if (iArr2[i34] != 5) {
                    i4 = i34;
                } else {
                    x6c x6cVar4 = x6cVarArr2[i34];
                    i4 = i34;
                    int i35 = 0;
                    while (i35 < x6cVar4.a) {
                        w6c a3 = x6cVar4.a(i35);
                        arrayList.add(a3);
                        x6c[] x6cVarArr3 = x6cVarArr2;
                        int[] iArr17 = (int[]) iArr8[i4][i35].clone();
                        x6c x6cVar5 = x6cVar4;
                        int[][][] iArr18 = iArr8;
                        for (int i36 = 0; i36 < iArr17.length; i36++) {
                            String str6 = a3.d[i36].n;
                            if (str6 != null && !g.contains(str6)) {
                                iArr17[i36] = a2;
                            }
                        }
                        arrayList2.add(iArr17);
                        i35++;
                        x6cVar4 = x6cVar5;
                        x6cVarArr2 = x6cVarArr3;
                        iArr8 = iArr18;
                    }
                }
                i34 = i4 + 1;
                x6cVarArr2 = x6cVarArr2;
                iArr8 = iArr8;
            }
            x6cVarArr = x6cVarArr2;
            iArr3 = iArr8;
            int size = arrayList.size();
            w6c[] w6cVarArr2 = new w6c[size];
            x1f.p(arrayList.size() == size);
            arrayList.toArray(w6cVarArr2);
            x6c x6cVar6 = new x6c(w6cVarArr2);
            int size2 = arrayList2.size();
            int[][] iArr19 = new int[size2];
            x1f.p(arrayList2.size() == size2);
            arrayList2.toArray(iArr19);
            for (int i37 = 0; i37 < i3; i37++) {
                if (iArr2[i37] == 5) {
                    k84 k = se3.k(x6cVar6, iArr19, ne3Var2);
                    k84VarArr[i37] = k;
                    if (k == null) {
                        break;
                    }
                    Arrays.fill(iArr19[x6cVar6.b(k.a)], a2);
                }
            }
        }
        for (int i38 = 0; i38 < i3; i38++) {
            int i39 = iArr2[i38];
            if (i39 != 2 && i39 != 1 && i39 != 3 && i39 != 4 && i39 != 5 && k84VarArr[i38] == null) {
                k84VarArr[i38] = se3.k(x6cVarArr[i38], iArr3[i38], ne3Var2);
            }
        }
        se3.c(pw4Var, se3Var.g, k84VarArr);
        se3.a(pw4Var, se3Var.g, k84VarArr);
        se3.b(pw4Var, se3Var.g, k84VarArr);
        wff wffVar = se3Var.e;
        rb3 rb3Var2 = se3Var.b;
        rb3Var2.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (k84 k84Var3 : k84VarArr) {
            if (k84Var3 != null && k84Var3.b.length > 1) {
                mr5 p = pr5.p();
                p.c(new la(0L, 0L));
                arrayList3.add(p);
            } else {
                arrayList3.add(null);
            }
        }
        int length4 = k84VarArr.length;
        long[][] jArr = new long[length4];
        for (int i40 = 0; i40 < k84VarArr.length; i40++) {
            k84 k84Var4 = k84VarArr[i40];
            if (k84Var4 == null) {
                jArr[i40] = new long[0];
            } else {
                int[] iArr20 = k84Var4.b;
                jArr[i40] = new long[iArr20.length];
                for (int i41 = 0; i41 < iArr20.length; i41++) {
                    long j = k84Var4.a.d[iArr20[i41]].k;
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
        ma.v(arrayList3, jArr3);
        e2e.b(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(co7.b);
        ?? obj = new Object();
        e2e.b(2, "expectedValuesPerKey");
        rm7 rm7Var = new rm7(treeMap);
        rm7Var.h = obj;
        int i43 = 0;
        loop13: while (true) {
            if (i43 < length4) {
                long[] jArr5 = jArr[i43];
                if (jArr5.length <= 1) {
                    rb3Var = rb3Var2;
                    i6 = length4;
                    iArr5 = iArr21;
                } else {
                    int length5 = jArr5.length;
                    double[] dArr = new double[length5];
                    rb3Var = rb3Var2;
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
                        Map map = rm7Var.e;
                        Collection collection = (Collection) map.get(valueOf);
                        if (collection == null) {
                            Collection m = rm7Var.m();
                            if (m.add(valueOf2)) {
                                rm7Var.f++;
                                map.put(valueOf, m);
                            } else {
                                i27.c("New Collection violated the Collection spec");
                                f2 = null;
                                break loop13;
                            }
                        } else if (collection.add(valueOf2)) {
                            rm7Var.f++;
                        }
                        i46 = i47;
                        d2 = d4;
                    }
                    continue;
                }
                i43++;
                length4 = i6;
                iArr21 = iArr5;
                rb3Var2 = rb3Var;
            } else {
                rb3Var = rb3Var2;
                int[] iArr22 = iArr21;
                Collection collection2 = rm7Var.c;
                if (collection2 == null) {
                    collection2 = new q3(rm7Var, (byte) 1);
                    rm7Var.c = collection2;
                }
                pr5 q = pr5.q(collection2);
                for (int i48 = 0; i48 < q.size(); i48++) {
                    int intValue = ((Integer) q.get(i48)).intValue();
                    int i49 = iArr22[intValue] + 1;
                    iArr22[intValue] = i49;
                    jArr3[intValue] = jArr[intValue][i49];
                    ma.v(arrayList3, jArr3);
                }
                for (int i50 = 0; i50 < k84VarArr.length; i50++) {
                    if (arrayList3.get(i50) != null) {
                        jArr3[i50] = jArr3[i50] << 1;
                    }
                }
                ma.v(arrayList3, jArr3);
                mr5 p2 = pr5.p();
                for (int i51 = 0; i51 < arrayList3.size(); i51++) {
                    mr5 mr5Var = (mr5) arrayList3.get(i51);
                    if (mr5Var == null) {
                        f3 = ce9.e;
                    } else {
                        f3 = mr5Var.f();
                    }
                    p2.c(f3);
                }
                f2 = p2.f();
            }
        }
        l84[] l84VarArr2 = new l84[k84VarArr.length];
        for (int i52 = 0; i52 < k84VarArr.length; i52++) {
            k84 k84Var5 = k84VarArr[i52];
            if (k84Var5 != null) {
                int[] iArr23 = k84Var5.b;
                if (iArr23.length != 0) {
                    int length6 = iArr23.length;
                    w6c w6cVar2 = k84Var5.a;
                    if (length6 == 1) {
                        maVar = new gh0(0, w6cVar2, new int[]{iArr23[0]});
                    } else {
                        maVar = new ma(w6cVar2, iArr23, rb3Var, 10000L, 25000L, 25000L, (pr5) f2.get(i52));
                    }
                    l84VarArr2[i52] = maVar;
                }
            }
        }
        jf9[] jf9VarArr = new jf9[i25];
        for (int i53 = 0; i53 < i25; i53++) {
            jf9VarArr[i53] = (se3Var.g.E0.get(i53) || se3Var.g.I.contains(Integer.valueOf(((int[]) pw4Var.b)[i53])) || (((int[]) pw4Var.b)[i53] != -2 && l84VarArr2[i53] == null)) ? null : jf9.c;
        }
        se3Var.g.getClass();
        ne3 ne3Var4 = se3Var.g;
        if (ne3Var4.w.a != 0) {
            int i54 = 0;
            int i55 = 0;
            int i56 = -1;
            while (true) {
                if (i54 < pw4Var.a) {
                    int i57 = ((int[]) pw4Var.b)[i54];
                    l84 l84Var = l84VarArr2[i54];
                    if (i57 != 1) {
                        if (l84Var != null) {
                            break;
                        }
                    } else if (l84Var != null && l84Var.length() == 1) {
                        if (se3.j(ne3Var4, iArr3[i54][((x6c[]) pw4Var.c)[i54].b(l84Var.c())][l84Var.j(0)], l84Var.n())) {
                            i55++;
                            i56 = i54;
                        }
                    }
                    i54++;
                } else if (i55 == 1) {
                    int i58 = ne3Var4.w.b ? 1 : 2;
                    jf9 jf9Var = jf9VarArr[i56];
                    jf9VarArr[i56] = new jf9(i58, jf9Var != null && jf9Var.b);
                }
            }
        }
        Pair create = Pair.create(jf9VarArr, l84VarArr2);
        l84[] l84VarArr3 = (l84[]) create.second;
        int length7 = l84VarArr3.length;
        List[] listArr = new List[length7];
        for (int i59 = 0; i59 < l84VarArr3.length; i59++) {
            l84 l84Var2 = l84VarArr3[i59];
            if (l84Var2 != null) {
                ce9Var = pr5.u(l84Var2);
            } else {
                nr5 nr5Var = pr5.b;
                ce9Var = ce9.e;
            }
            listArr[i59] = ce9Var;
        }
        ?? hr5Var2 = new hr5(4);
        int i60 = 0;
        while (true) {
            int i61 = pw4Var.a;
            x6c[] x6cVarArr4 = (x6c[]) pw4Var.c;
            if (i60 >= i61) {
                break;
            }
            x6c x6cVar7 = x6cVarArr4[i60];
            int i62 = 0;
            while (i62 < x6cVar7.a) {
                w6c a4 = x6cVar7.a(i62);
                int i63 = x6cVarArr4[i60].a(i62).a;
                int[] iArr24 = new int[i63];
                int i64 = 0;
                int i65 = 0;
                while (i65 < i63) {
                    List[] listArr2 = listArr;
                    if ((((int[][][]) pw4Var.e)[i60][i62][i65] & 7) == 4) {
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
                    String str8 = x6cVarArr4[i67].a(i62).d[copyOf[i68]].t;
                    int i70 = i69 + 1;
                    if (i69 == 0) {
                        str7 = str8;
                    } else {
                        z4 |= !Objects.equals(str7, str8);
                    }
                    i66 = Math.min(i66, ((int[][][]) pw4Var.e)[i67][i62][i68] & 24);
                    i68++;
                    i69 = i70;
                    copyOf = iArr25;
                }
                if (z4) {
                    i66 = Math.min(i66, ((int[]) pw4Var.d)[i67]);
                }
                boolean z5 = i66 != 0;
                int i71 = a4.a;
                int[] iArr26 = new int[i71];
                boolean[] zArr = new boolean[i71];
                int i72 = 0;
                while (i72 < a4.a) {
                    iArr26[i72] = ((int[][][]) pw4Var.e)[i67][i62][i72] & 7;
                    int i73 = 0;
                    boolean z6 = false;
                    while (i73 < length7) {
                        List list = listArr3[i73];
                        int i74 = length7;
                        x6c x6cVar8 = x6cVar7;
                        int i75 = 0;
                        while (true) {
                            if (i75 < list.size()) {
                                l84 l84Var3 = (l84) list.get(i75);
                                int i76 = i75;
                                if (l84Var3.c().equals(a4) && l84Var3.u(i72) != -1) {
                                    z6 = true;
                                    break;
                                }
                                i75 = i76 + 1;
                            }
                        }
                        i73++;
                        length7 = i74;
                        x6cVar7 = x6cVar8;
                    }
                    zArr[i72] = z6;
                    i72++;
                    x6cVar7 = x6cVar7;
                }
                hr5Var2.c(new h7c(a4, z5, iArr26, zArr));
                i62++;
                listArr = listArr3;
                i60 = i67;
                length7 = length7;
                x6cVar7 = x6cVar7;
            }
            i60++;
        }
        x6c x6cVar9 = (x6c) pw4Var.f;
        for (int i77 = 0; i77 < x6cVar9.a; i77++) {
            w6c a5 = x6cVar9.a(i77);
            int[] iArr27 = new int[a5.a];
            Arrays.fill(iArr27, 0);
            hr5Var2.c(new h7c(a5, false, iArr27, new boolean[a5.a]));
        }
        g7c g7cVar = new g7c((jf9[]) create.first, (l84[]) create.second, new i7c(hr5Var2.f()), pw4Var);
        for (int i78 = 0; i78 < g7cVar.b; i78++) {
            boolean q2 = g7cVar.q(i78);
            l84[] l84VarArr4 = (l84[]) g7cVar.d;
            if (q2) {
                x1f.p(l84VarArr4[i78] != null || this.j[i78].b == -2);
            } else {
                x1f.p(l84VarArr4[i78] == null);
            }
        }
        for (l84 l84Var4 : (l84[]) g7cVar.d) {
            if (l84Var4 != null) {
                l84Var4.q(f);
                l84Var4.h(z);
            }
        }
        return g7cVar;
    }
}
