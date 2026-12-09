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
public final class rz6 {
    public final gr6 a;
    public final Object b;
    public final x0a[] c;
    public boolean d;
    public boolean e;
    public boolean f;
    public sz6 g;
    public final boolean[] h;
    public final boolean[] i;
    public final di0[] j;
    public final vf3 k;
    public final a67 l;
    public rz6 m;
    public gac n;
    public pac o;
    public long p;

    public rz6(di0[] di0VarArr, long j, vf3 vf3Var, j37 j37Var, a67 a67Var, sz6 sz6Var, pac pacVar) {
        this.j = di0VarArr;
        this.p = j;
        this.k = vf3Var;
        this.l = a67Var;
        n57 n57Var = sz6Var.a;
        Object obj = n57Var.a;
        this.b = obj;
        this.g = sz6Var;
        this.n = gac.d;
        this.o = pacVar;
        this.c = new x0a[di0VarArr.length];
        this.h = new boolean[di0VarArr.length];
        this.i = new boolean[di0VarArr.length];
        long j2 = sz6Var.b;
        a67Var.getClass();
        int i = so8.n;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        n57 a = n57Var.a(pair.second);
        z57 z57Var = (z57) a67Var.e.get(obj2);
        z57Var.getClass();
        a67Var.h.add(z57Var);
        y57 y57Var = (y57) a67Var.g.get(z57Var);
        if (y57Var != null) {
            y57Var.a.f(y57Var.b);
        }
        z57Var.c.add(a);
        gr6 c = z57Var.a.c(a, j37Var, j2);
        a67Var.d.put(c, z57Var);
        a67Var.c();
        this.a = c;
    }

    public final long a(pac pacVar, long j, boolean z, boolean[] zArr) {
        boolean[] zArr2;
        di0[] di0VarArr;
        boolean[] zArr3;
        x0a[] x0aVarArr;
        boolean z2;
        n94[] n94VarArr = (n94[]) pacVar.d;
        int i = 0;
        while (true) {
            int i2 = pacVar.b;
            zArr2 = this.i;
            boolean z3 = true;
            if (i >= i2) {
                break;
            }
            if (z || !pacVar.p(this.o, i)) {
                z3 = false;
            }
            zArr2[i] = z3;
            i++;
        }
        int i3 = 0;
        while (true) {
            di0VarArr = this.j;
            int length = di0VarArr.length;
            zArr3 = zArr2;
            x0aVarArr = this.c;
            if (i3 >= length) {
                break;
            }
            if (di0VarArr[i3].b == -2) {
                x0aVarArr[i3] = 0;
            }
            i3++;
            zArr2 = zArr3;
        }
        b();
        this.o = pacVar;
        c();
        long c = this.a.c(n94VarArr, zArr3, x0aVarArr, zArr, j);
        for (int i4 = 0; i4 < di0VarArr.length; i4++) {
            if (di0VarArr[i4].b == -2 && this.o.q(i4)) {
                x0aVarArr[i4] = new Object();
            }
        }
        this.f = false;
        for (int i5 = 0; i5 < x0aVarArr.length; i5++) {
            if (x0aVarArr[i5] != 0) {
                p5f.p(pacVar.q(i5));
                if (di0VarArr[i5].b != -2) {
                    this.f = true;
                }
            } else {
                if (n94VarArr[i5] == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                p5f.p(z2);
            }
        }
        return c;
    }

    public final void b() {
        if (this.m == null) {
            int i = 0;
            while (true) {
                pac pacVar = this.o;
                if (i < pacVar.b) {
                    boolean q = pacVar.q(i);
                    n94 n94Var = ((n94[]) this.o.d)[i];
                    if (q && n94Var != null) {
                        n94Var.l();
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
                pac pacVar = this.o;
                if (i < pacVar.b) {
                    boolean q = pacVar.q(i);
                    n94 n94Var = ((n94[]) this.o.d)[i];
                    if (q && n94Var != null) {
                        n94Var.enable();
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

    public final void f(float f, o0c o0cVar, boolean z) {
        this.e = true;
        this.n = this.a.r();
        pac j = j(f, o0cVar, z);
        sz6 sz6Var = this.g;
        long j2 = sz6Var.b;
        long j3 = sz6Var.e;
        if (j3 != -9223372036854775807L && j2 >= j3) {
            j2 = Math.max(0L, j3 - 1);
        }
        long a = a(j, j2, false, new boolean[this.j.length]);
        long j4 = this.p;
        sz6 sz6Var2 = this.g;
        this.p = (sz6Var2.b - a) + j4;
        this.g = sz6Var2.b(a, sz6Var2.c);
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
        a67 a67Var = this.l;
        gr6 gr6Var = this.a;
        try {
            IdentityHashMap identityHashMap = a67Var.d;
            z57 z57Var = (z57) identityHashMap.remove(gr6Var);
            z57Var.getClass();
            z57Var.a.o(gr6Var);
            z57Var.c.remove(gr6Var.a);
            if (!identityHashMap.isEmpty()) {
                a67Var.c();
            }
            a67Var.d(z57Var);
        } catch (RuntimeException e) {
            ood.d("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    public final pac j(float f, o0c o0cVar, boolean z) {
        int i;
        int[] iArr;
        Context context;
        String str;
        qf3 qf3Var;
        m94[] m94VarArr;
        int i2;
        String str2;
        int i3;
        int[] iArr2;
        gac[] gacVarArr;
        int[][][] iArr3;
        boolean z2;
        boolean z3;
        int[] iArr4;
        int i4;
        uc3 uc3Var;
        mh9 f2;
        mh9 f3;
        n94[] n94VarArr;
        boolean z4;
        boolean z5;
        boolean z6;
        mh9 mh9Var;
        int i5;
        boolean z7;
        ti9 ti9Var;
        ei0 qaVar;
        int i6;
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
        int i7;
        boolean z8;
        Context context2;
        int i8;
        int[] iArr6;
        int i9;
        vf3 vf3Var = this.k;
        di0[] di0VarArr = this.j;
        gac gacVar = this.n;
        vf3Var.getClass();
        int i10 = 1;
        int[] iArr7 = new int[di0VarArr.length + 1];
        int length = di0VarArr.length + 1;
        fac[][] facVarArr = new fac[length];
        int[][][] iArr8 = new int[di0VarArr.length + 1][];
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = gacVar.a;
            facVarArr[i11] = new fac[i12];
            iArr8[i11] = new int[i12];
        }
        int length2 = di0VarArr.length;
        int[] iArr9 = new int[length2];
        for (int i13 = 0; i13 < length2; i13++) {
            iArr9[i13] = di0VarArr[i13].H();
        }
        int i14 = 0;
        while (i14 < gacVar.a) {
            fac a = gacVar.a(i14);
            if (a.c == 5) {
                i8 = i10;
            } else {
                i8 = 0;
            }
            int length3 = di0VarArr.length;
            int i15 = i10;
            int i16 = 0;
            int i17 = 0;
            while (i17 < di0VarArr.length) {
                di0 di0Var = di0VarArr[i17];
                gac gacVar2 = gacVar;
                int[] iArr10 = iArr7;
                int i18 = i10;
                int i19 = 0;
                for (int i20 = 0; i20 < a.a; i20++) {
                    i19 = Math.max(i19, di0Var.G(a.d[i20]) & 7);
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
                gacVar = gacVar2;
                iArr7 = iArr10;
                i10 = i18;
            }
            gac gacVar3 = gacVar;
            int[] iArr11 = iArr7;
            int i21 = i10;
            if (length3 == di0VarArr.length) {
                iArr6 = new int[a.a];
            } else {
                di0 di0Var2 = di0VarArr[length3];
                int[] iArr12 = new int[a.a];
                for (int i22 = 0; i22 < a.a; i22++) {
                    iArr12[i22] = di0Var2.G(a.d[i22]);
                }
                iArr6 = iArr12;
            }
            int i23 = iArr11[length3];
            facVarArr[length3][i23] = a;
            iArr8[length3][i23] = iArr6;
            iArr11[length3] = i23 + 1;
            i14++;
            gacVar = gacVar3;
            iArr7 = iArr11;
            i10 = i21;
        }
        int[] iArr13 = iArr7;
        int i24 = i10;
        char c = 7;
        gac[] gacVarArr2 = new gac[di0VarArr.length];
        String[] strArr = new String[di0VarArr.length];
        int[] iArr14 = new int[di0VarArr.length];
        for (int i25 = 0; i25 < di0VarArr.length; i25++) {
            int i26 = iArr13[i25];
            gacVarArr2[i25] = new gac((fac[]) wkc.V(i26, facVarArr[i25]));
            iArr8[i25] = (int[][]) wkc.V(i26, iArr8[i25]);
            strArr[i25] = di0VarArr[i25].i();
            iArr14[i25] = di0VarArr[i25].b;
        }
        int[] iArr15 = iArr14;
        cy4 cy4Var = new cy4(iArr15, gacVarArr2, iArr9, iArr8, new gac((fac[]) wkc.V(iArr13[di0VarArr.length], facVarArr[di0VarArr.length])));
        vf3Var.h = Thread.currentThread();
        Boolean bool = vf3Var.k;
        if (bool == null && (context2 = vf3Var.d) != null) {
            bool = Boolean.valueOf(wkc.Q(context2));
            vf3Var.k = bool;
        }
        if (vf3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && vf3Var.i == null) {
            vf3Var.i = new wwa(vf3Var.d, new ed3(vf3Var, (byte) 2), bool);
        }
        int i27 = cy4Var.a;
        m94[] m94VarArr2 = new m94[i27];
        vf3.c(cy4Var, vf3Var.g, m94VarArr2);
        vf3.a(cy4Var, vf3Var.g, m94VarArr2);
        vf3.b(cy4Var, vf3Var.g, m94VarArr2);
        qf3 qf3Var2 = vf3Var.g;
        Context context3 = vf3Var.d;
        int i28 = cy4Var.a;
        Pair e = vf3.e(m94VarArr2, i24);
        if (e == null) {
            int i29 = 0;
            while (true) {
                if (i29 < i28) {
                    if (2 == iArr15[i29] && gacVarArr2[i29].a > 0) {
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
            Pair l4 = vf3.l(1, cy4Var, iArr8, new ug(vf3Var, qf3Var2, z8, iArr, (byte) 3), new l23((byte) 7));
            if (l4 != null) {
                m94VarArr2[((Integer) l4.second).intValue()] = (m94) l4.first;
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
            m94 m94Var = (m94) e.first;
            str = m94Var.a.d[m94Var.b[0]].d;
        }
        Pair e2 = vf3.e(m94VarArr2, 2);
        Pair e3 = vf3.e(m94VarArr2, 4);
        if (e2 == null && e3 == null) {
            if (qf3Var2.w.a == 2) {
                qf3Var = qf3Var2;
                m94VarArr = m94VarArr2;
                i2 = i27;
                str2 = str;
                l2 = null;
            } else {
                if (qf3Var2.k && context != null) {
                    point = wkc.y(context);
                } else {
                    point = null;
                }
                i2 = i27;
                qf3Var = qf3Var2;
                m94VarArr = m94VarArr2;
                str2 = str;
                l2 = vf3.l(2, cy4Var, iArr8, new lu(qf3Var, str, iArr, point, (byte) 11), new l23((byte) 6));
            }
            if ((!qf3Var.E && l2 != null) || qf3Var.w.a == 2) {
                l3 = null;
            } else {
                l3 = vf3.l(4, cy4Var, iArr8, new nv2(qf3Var, (byte) 20), new l23((byte) 5));
            }
            if (l3 != null) {
                m94VarArr[((Integer) l3.second).intValue()] = (m94) l3.first;
            } else if (l2 != null) {
                m94VarArr[((Integer) l2.second).intValue()] = (m94) l2.first;
            }
        } else {
            qf3Var = qf3Var2;
            m94VarArr = m94VarArr2;
            i2 = i27;
            str2 = str;
        }
        if (vf3.e(m94VarArr, 3) == null) {
            if (qf3Var.w.a == 2) {
                l = null;
            } else {
                if (qf3Var.B && context != null && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled() && (locale = captioningManager.getLocale()) != null) {
                    String str4 = wkc.a;
                    str3 = locale.toLanguageTag();
                } else {
                    str3 = null;
                }
                l = vf3.l(3, cy4Var, iArr8, new lw2(qf3Var, str2, str3, (byte) 5), new l23((byte) 8));
            }
            if (l != null) {
                m94VarArr[((Integer) l.second).intValue()] = (m94) l.first;
            }
        }
        int a2 = j07.a(0, 0, 0, 0);
        if (qf3Var.w.a == 2) {
            iArr2 = iArr15;
            gacVarArr = gacVarArr2;
            iArr3 = iArr8;
            i3 = i;
        } else {
            int i30 = ou5.c;
            ?? ut5Var = new ut5(4);
            int i31 = 0;
            while (i31 < i2) {
                m94 m94Var2 = m94VarArr[i31];
                if (m94Var2 != null) {
                    fac facVar = m94Var2.a;
                    if (!qf3Var.E0.get(i31) && !qf3Var.I.contains(Integer.valueOf(facVar.c))) {
                        ut5Var.f(facVar.b);
                        int i32 = 0;
                        while (true) {
                            int[] iArr16 = m94Var2.b;
                            i4 = i31;
                            if (i32 < iArr16.length) {
                                String str5 = facVar.d[iArr16[i32]].n;
                                if (str5 != null) {
                                    ut5Var.c(str5);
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
            ou5 g = ut5Var.g();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            i3 = i;
            int i33 = 0;
            while (i33 < i3) {
                int i34 = i33;
                if (iArr15[i33] != 5) {
                    iArr4 = iArr15;
                } else {
                    gac gacVar4 = gacVarArr2[i34];
                    iArr4 = iArr15;
                    int i35 = 0;
                    while (i35 < gacVar4.a) {
                        fac a3 = gacVar4.a(i35);
                        arrayList.add(a3);
                        gac gacVar5 = gacVar4;
                        int[] iArr17 = (int[]) iArr8[i34][i35].clone();
                        gac[] gacVarArr3 = gacVarArr2;
                        int[][][] iArr18 = iArr8;
                        for (int i36 = 0; i36 < iArr17.length; i36++) {
                            String str6 = a3.d[i36].n;
                            if (str6 != null && !g.contains(str6)) {
                                iArr17[i36] = a2;
                            }
                        }
                        arrayList2.add(iArr17);
                        i35++;
                        gacVarArr2 = gacVarArr3;
                        gacVar4 = gacVar5;
                        iArr8 = iArr18;
                    }
                }
                i33 = i34 + 1;
                iArr15 = iArr4;
                gacVarArr2 = gacVarArr2;
                iArr8 = iArr8;
            }
            iArr2 = iArr15;
            gacVarArr = gacVarArr2;
            iArr3 = iArr8;
            int size = arrayList.size();
            fac[] facVarArr2 = new fac[size];
            if (arrayList.size() == size) {
                z2 = true;
            } else {
                z2 = false;
            }
            p5f.p(z2);
            arrayList.toArray(facVarArr2);
            gac gacVar6 = new gac(facVarArr2);
            int size2 = arrayList2.size();
            int[][] iArr19 = new int[size2];
            if (arrayList2.size() == size2) {
                z3 = true;
            } else {
                z3 = false;
            }
            p5f.p(z3);
            arrayList2.toArray(iArr19);
            for (int i37 = 0; i37 < i3; i37++) {
                if (iArr2[i37] == 5) {
                    m94 k = vf3.k(gacVar6, iArr19, qf3Var);
                    m94VarArr[i37] = k;
                    if (k == null) {
                        break;
                    }
                    Arrays.fill(iArr19[gacVar6.b(k.a)], a2);
                }
            }
        }
        for (int i38 = 0; i38 < i3; i38++) {
            int i39 = iArr2[i38];
            if (i39 != 2 && i39 != 1 && i39 != 3 && i39 != 4 && i39 != 5 && m94VarArr[i38] == null) {
                m94VarArr[i38] = vf3.k(gacVarArr[i38], iArr3[i38], qf3Var);
            }
        }
        vf3.c(cy4Var, vf3Var.g, m94VarArr);
        vf3.a(cy4Var, vf3Var.g, m94VarArr);
        vf3.b(cy4Var, vf3Var.g, m94VarArr);
        kjf kjfVar = vf3Var.e;
        uc3 uc3Var2 = vf3Var.b;
        uc3Var2.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (m94 m94Var3 : m94VarArr) {
            if (m94Var3 != null && m94Var3.b.length > 1) {
                zt5 p = cu5.p();
                p.c(new pa(0L, 0L));
                arrayList3.add(p);
            } else {
                arrayList3.add(null);
            }
        }
        int length4 = m94VarArr.length;
        long[][] jArr = new long[length4];
        for (int i40 = 0; i40 < m94VarArr.length; i40++) {
            m94 m94Var4 = m94VarArr[i40];
            if (m94Var4 == null) {
                jArr[i40] = new long[0];
            } else {
                int[] iArr20 = m94Var4.b;
                jArr[i40] = new long[iArr20.length];
                for (int i41 = 0; i41 < iArr20.length; i41++) {
                    long j2 = m94Var4.a.d[iArr20[i41]].k;
                    long[] jArr2 = jArr[i40];
                    if (j2 == -1) {
                        j2 = 0;
                    }
                    jArr2[i41] = j2;
                }
                Arrays.sort(jArr[i40]);
            }
        }
        int[] iArr21 = new int[length4];
        long[] jArr3 = new long[length4];
        for (int i42 = 0; i42 < length4; i42++) {
            long[] jArr4 = jArr[i42];
            if (jArr4.length == 0) {
                j = 0;
            } else {
                j = jArr4[0];
            }
            jArr3[i42] = j;
        }
        qa.v(arrayList3, jArr3);
        s5e.b(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(rq7.b);
        ?? obj = new Object();
        s5e.b(2, "expectedValuesPerKey");
        fp7 fp7Var = new fp7(treeMap);
        fp7Var.h = obj;
        int i43 = 0;
        loop13: while (true) {
            if (i43 < length4) {
                long[] jArr5 = jArr[i43];
                if (jArr5.length <= 1) {
                    uc3Var = uc3Var2;
                    i6 = length4;
                    iArr5 = iArr21;
                } else {
                    int length5 = jArr5.length;
                    double[] dArr = new double[length5];
                    uc3Var = uc3Var2;
                    int i44 = 0;
                    while (true) {
                        long[] jArr6 = jArr[i43];
                        i6 = length4;
                        double d2 = 0.0d;
                        iArr5 = iArr21;
                        if (i44 >= jArr6.length) {
                            break;
                        }
                        long j3 = jArr6[i44];
                        if (j3 != -1) {
                            d2 = Math.log(j3);
                        }
                        dArr[i44] = d2;
                        i44++;
                        length4 = i6;
                        iArr21 = iArr5;
                    }
                    int i45 = length5 - 1;
                    double d3 = dArr[i45] - dArr[0];
                    int i46 = 0;
                    while (i46 < i45) {
                        double d4 = dArr[i46];
                        int i47 = i46 + 1;
                        double d5 = (d4 + dArr[i47]) * 0.5d;
                        if (d3 == 0.0d) {
                            d = 1.0d;
                        } else {
                            d = (d5 - dArr[0]) / d3;
                        }
                        Double valueOf = Double.valueOf(d);
                        Integer valueOf2 = Integer.valueOf(i43);
                        double d6 = d3;
                        Map map = fp7Var.e;
                        Collection collection = (Collection) map.get(valueOf);
                        if (collection == null) {
                            Collection m = fp7Var.m();
                            if (m.add(valueOf2)) {
                                fp7Var.f++;
                                map.put(valueOf, m);
                            } else {
                                w47.b("New Collection violated the Collection spec");
                                f2 = null;
                                break loop13;
                            }
                        } else if (collection.add(valueOf2)) {
                            fp7Var.f++;
                        }
                        i46 = i47;
                        d3 = d6;
                    }
                    continue;
                }
                i43++;
                length4 = i6;
                iArr21 = iArr5;
                uc3Var2 = uc3Var;
            } else {
                uc3Var = uc3Var2;
                int[] iArr22 = iArr21;
                Collection collection2 = fp7Var.c;
                if (collection2 == null) {
                    collection2 = new q3(fp7Var, (byte) 1);
                    fp7Var.c = collection2;
                }
                cu5 q = cu5.q(collection2);
                for (int i48 = 0; i48 < q.size(); i48++) {
                    int intValue = ((Integer) q.get(i48)).intValue();
                    int i49 = iArr22[intValue] + 1;
                    iArr22[intValue] = i49;
                    jArr3[intValue] = jArr[intValue][i49];
                    qa.v(arrayList3, jArr3);
                }
                for (int i50 = 0; i50 < m94VarArr.length; i50++) {
                    if (arrayList3.get(i50) != null) {
                        jArr3[i50] = jArr3[i50] << 1;
                    }
                }
                qa.v(arrayList3, jArr3);
                zt5 p2 = cu5.p();
                for (int i51 = 0; i51 < arrayList3.size(); i51++) {
                    zt5 zt5Var = (zt5) arrayList3.get(i51);
                    if (zt5Var == null) {
                        f3 = mh9.e;
                    } else {
                        f3 = zt5Var.f();
                    }
                    p2.c(f3);
                }
                f2 = p2.f();
            }
        }
        n94[] n94VarArr2 = new n94[m94VarArr.length];
        for (int i52 = 0; i52 < m94VarArr.length; i52++) {
            m94 m94Var5 = m94VarArr[i52];
            if (m94Var5 != null) {
                int[] iArr23 = m94Var5.b;
                if (iArr23.length != 0) {
                    int length6 = iArr23.length;
                    fac facVar2 = m94Var5.a;
                    if (length6 == 1) {
                        qaVar = new ei0(0, facVar2, new int[]{iArr23[0]});
                    } else {
                        qaVar = new qa(facVar2, iArr23, uc3Var, 10000L, 25000L, 25000L, (cu5) f2.get(i52));
                    }
                    n94VarArr2[i52] = qaVar;
                }
            }
        }
        ti9[] ti9VarArr = new ti9[i2];
        for (int i53 = 0; i53 < i2; i53++) {
            int i54 = ((int[]) cy4Var.b)[i53];
            if (!vf3Var.g.E0.get(i53) && !vf3Var.g.I.contains(Integer.valueOf(i54)) && (((int[]) cy4Var.b)[i53] == -2 || n94VarArr2[i53] != null)) {
                ti9Var = ti9.c;
            } else {
                ti9Var = null;
            }
            ti9VarArr[i53] = ti9Var;
        }
        vf3Var.g.getClass();
        qf3 qf3Var3 = vf3Var.g;
        if (qf3Var3.w.a != 0) {
            int i55 = 0;
            int i56 = 0;
            int i57 = -1;
            while (true) {
                if (i55 < cy4Var.a) {
                    int i58 = ((int[]) cy4Var.b)[i55];
                    n94 n94Var = n94VarArr2[i55];
                    if (i58 != 1) {
                        if (n94Var != null) {
                            break;
                        }
                    } else if (n94Var != null && n94Var.length() == 1) {
                        if (vf3.j(qf3Var3, iArr3[i55][((gac[]) cy4Var.c)[i55].b(n94Var.c())][n94Var.j(0)], n94Var.n())) {
                            i56++;
                            i57 = i55;
                        }
                    }
                    i55++;
                } else if (i56 == 1) {
                    if (qf3Var3.w.b) {
                        i5 = 1;
                    } else {
                        i5 = 2;
                    }
                    ti9 ti9Var2 = ti9VarArr[i57];
                    if (ti9Var2 != null && ti9Var2.b) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    ti9VarArr[i57] = new ti9(i5, z7);
                }
            }
        }
        Pair create = Pair.create(ti9VarArr, n94VarArr2);
        n94[] n94VarArr3 = (n94[]) create.second;
        int length7 = n94VarArr3.length;
        List[] listArr = new List[length7];
        for (int i59 = 0; i59 < n94VarArr3.length; i59++) {
            n94 n94Var2 = n94VarArr3[i59];
            if (n94Var2 != null) {
                mh9Var = cu5.u(n94Var2);
            } else {
                au5 au5Var = cu5.b;
                mh9Var = mh9.e;
            }
            listArr[i59] = mh9Var;
        }
        ?? ut5Var2 = new ut5(4);
        int i60 = 0;
        while (true) {
            int i61 = cy4Var.a;
            gac[] gacVarArr4 = (gac[]) cy4Var.c;
            if (i60 >= i61) {
                break;
            }
            gac gacVar7 = gacVarArr4[i60];
            int i62 = 0;
            while (i62 < gacVar7.a) {
                fac a4 = gacVar7.a(i62);
                int i63 = gacVarArr4[i60].a(i62).a;
                int[] iArr24 = new int[i63];
                int i64 = 0;
                int i65 = 0;
                while (i65 < i63) {
                    List[] listArr2 = listArr;
                    if ((((int[][][]) cy4Var.e)[i60][i62][i65] & 7) == 4) {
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
                boolean z9 = false;
                int i69 = 0;
                while (i68 < copyOf.length) {
                    int[] iArr25 = copyOf;
                    String str8 = gacVarArr4[i67].a(i62).d[copyOf[i68]].t;
                    int i70 = i69 + 1;
                    if (i69 == 0) {
                        str7 = str8;
                    } else {
                        z9 |= !Objects.equals(str7, str8);
                    }
                    i66 = Math.min(i66, ((int[][][]) cy4Var.e)[i67][i62][i68] & 24);
                    i68++;
                    i69 = i70;
                    copyOf = iArr25;
                }
                if (z9) {
                    i66 = Math.min(i66, ((int[]) cy4Var.d)[i67]);
                }
                if (i66 != 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                int i71 = a4.a;
                int[] iArr26 = new int[i71];
                boolean[] zArr = new boolean[i71];
                int i72 = 0;
                while (i72 < a4.a) {
                    iArr26[i72] = ((int[][][]) cy4Var.e)[i67][i62][i72] & 7;
                    int i73 = 0;
                    boolean z10 = false;
                    while (i73 < length7) {
                        List list = listArr3[i73];
                        int i74 = length7;
                        gac gacVar8 = gacVar7;
                        int i75 = 0;
                        while (true) {
                            if (i75 < list.size()) {
                                n94 n94Var3 = (n94) list.get(i75);
                                int i76 = i75;
                                if (n94Var3.c().equals(a4) && n94Var3.u(i72) != -1) {
                                    z10 = true;
                                    break;
                                }
                                i75 = i76 + 1;
                            }
                        }
                        i73++;
                        length7 = i74;
                        gacVar7 = gacVar8;
                    }
                    zArr[i72] = z10;
                    i72++;
                    gacVar7 = gacVar7;
                }
                ut5Var2.c(new qac(a4, z6, iArr26, zArr));
                i62++;
                listArr = listArr3;
                i60 = i67;
                length7 = length7;
                gacVar7 = gacVar7;
            }
            i60++;
        }
        gac gacVar9 = (gac) cy4Var.f;
        for (int i77 = 0; i77 < gacVar9.a; i77++) {
            fac a5 = gacVar9.a(i77);
            int[] iArr27 = new int[a5.a];
            Arrays.fill(iArr27, 0);
            ut5Var2.c(new qac(a5, false, iArr27, new boolean[a5.a]));
        }
        pac pacVar = new pac((ti9[]) create.first, (n94[]) create.second, new rac(ut5Var2.f()), cy4Var);
        for (int i78 = 0; i78 < pacVar.b; i78++) {
            boolean q2 = pacVar.q(i78);
            n94[] n94VarArr4 = (n94[]) pacVar.d;
            if (q2) {
                if (n94VarArr4[i78] == null && this.j[i78].b != -2) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                p5f.p(z5);
            } else {
                if (n94VarArr4[i78] == null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                p5f.p(z4);
            }
        }
        for (n94 n94Var4 : (n94[]) pacVar.d) {
            if (n94Var4 != null) {
                n94Var4.q(f);
                n94Var4.h(z);
            }
        }
        return pacVar;
    }
}
