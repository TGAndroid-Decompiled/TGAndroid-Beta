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
public final class fz6 {
    public final fr6 a;
    public final Object b;
    public final o0a[] c;
    public boolean d;
    public boolean e;
    public boolean f;
    public gz6 g;
    public final boolean[] h;
    public final boolean[] i;
    public final ei0[] j;
    public final uf3 k;
    public final o57 l;
    public fz6 m;
    public aac n;
    public jac o;
    public long p;

    public fz6(ei0[] ei0VarArr, long j, uf3 uf3Var, x27 x27Var, o57 o57Var, gz6 gz6Var, jac jacVar) {
        this.j = ei0VarArr;
        this.p = j;
        this.k = uf3Var;
        this.l = o57Var;
        b57 b57Var = gz6Var.a;
        Object obj = b57Var.a;
        this.b = obj;
        this.g = gz6Var;
        this.n = aac.d;
        this.o = jacVar;
        this.c = new o0a[ei0VarArr.length];
        this.h = new boolean[ei0VarArr.length];
        this.i = new boolean[ei0VarArr.length];
        long j2 = gz6Var.b;
        o57Var.getClass();
        int i = io8.n;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        b57 a = b57Var.a(pair.second);
        n57 n57Var = (n57) o57Var.e.get(obj2);
        n57Var.getClass();
        o57Var.h.add(n57Var);
        m57 m57Var = (m57) o57Var.g.get(n57Var);
        if (m57Var != null) {
            m57Var.a.f(m57Var.b);
        }
        n57Var.c.add(a);
        fr6 c = n57Var.a.c(a, x27Var, j2);
        o57Var.d.put(c, n57Var);
        o57Var.c();
        this.a = c;
    }

    public final long a(jac jacVar, long j, boolean z, boolean[] zArr) {
        boolean[] zArr2;
        ei0[] ei0VarArr;
        boolean[] zArr3;
        o0a[] o0aVarArr;
        boolean z2;
        m94[] m94VarArr = (m94[]) jacVar.d;
        int i = 0;
        while (true) {
            int i2 = jacVar.b;
            zArr2 = this.i;
            boolean z3 = true;
            if (i >= i2) {
                break;
            }
            if (z || !jacVar.p(this.o, i)) {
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
            o0aVarArr = this.c;
            if (i3 >= length) {
                break;
            }
            if (ei0VarArr[i3].b == -2) {
                o0aVarArr[i3] = 0;
            }
            i3++;
            zArr2 = zArr3;
        }
        b();
        this.o = jacVar;
        c();
        long c = this.a.c(m94VarArr, zArr3, o0aVarArr, zArr, j);
        for (int i4 = 0; i4 < ei0VarArr.length; i4++) {
            if (ei0VarArr[i4].b == -2 && this.o.q(i4)) {
                o0aVarArr[i4] = new Object();
            }
        }
        this.f = false;
        for (int i5 = 0; i5 < o0aVarArr.length; i5++) {
            if (o0aVarArr[i5] != 0) {
                g5f.p(jacVar.q(i5));
                if (ei0VarArr[i5].b != -2) {
                    this.f = true;
                }
            } else {
                if (m94VarArr[i5] == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                g5f.p(z2);
            }
        }
        return c;
    }

    public final void b() {
        if (this.m == null) {
            int i = 0;
            while (true) {
                jac jacVar = this.o;
                if (i < jacVar.b) {
                    boolean q = jacVar.q(i);
                    m94 m94Var = ((m94[]) this.o.d)[i];
                    if (q && m94Var != null) {
                        m94Var.l();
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
                jac jacVar = this.o;
                if (i < jacVar.b) {
                    boolean q = jacVar.q(i);
                    m94 m94Var = ((m94[]) this.o.d)[i];
                    if (q && m94Var != null) {
                        m94Var.enable();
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

    public final void f(float f, j0c j0cVar, boolean z) {
        this.e = true;
        this.n = this.a.q();
        jac j = j(f, j0cVar, z);
        gz6 gz6Var = this.g;
        long j2 = gz6Var.b;
        long j3 = gz6Var.e;
        if (j3 != -9223372036854775807L && j2 >= j3) {
            j2 = Math.max(0L, j3 - 1);
        }
        long a = a(j, j2, false, new boolean[this.j.length]);
        long j4 = this.p;
        gz6 gz6Var2 = this.g;
        this.p = (gz6Var2.b - a) + j4;
        this.g = gz6Var2.b(a, gz6Var2.c);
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
        o57 o57Var = this.l;
        fr6 fr6Var = this.a;
        try {
            IdentityHashMap identityHashMap = o57Var.d;
            n57 n57Var = (n57) identityHashMap.remove(fr6Var);
            n57Var.getClass();
            n57Var.a.o(fr6Var);
            n57Var.c.remove(fr6Var.a);
            if (!identityHashMap.isEmpty()) {
                o57Var.c();
            }
            o57Var.d(n57Var);
        } catch (RuntimeException e) {
            hod.d("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    public final jac j(float f, j0c j0cVar, boolean z) {
        int i;
        pf3 pf3Var;
        boolean z2;
        int i2;
        int[] iArr;
        Context context;
        String str;
        pf3 pf3Var2;
        int i3;
        l94[] l94VarArr;
        String str2;
        int[] iArr2;
        aac[] aacVarArr;
        int[][][] iArr3;
        boolean z3;
        boolean z4;
        int i4;
        int i5;
        int[] iArr4;
        sc3 sc3Var;
        dh9 f2;
        dh9 f3;
        m94[] m94VarArr;
        boolean z5;
        boolean z6;
        boolean z7;
        dh9 dh9Var;
        int i6;
        boolean z8;
        ki9 ki9Var;
        fi0 paVar;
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
        uf3 uf3Var = this.k;
        ei0[] ei0VarArr = this.j;
        aac aacVar = this.n;
        uf3Var.getClass();
        int i11 = 1;
        int[] iArr7 = new int[ei0VarArr.length + 1];
        int length = ei0VarArr.length + 1;
        z9c[][] z9cVarArr = new z9c[length];
        int[][][] iArr8 = new int[ei0VarArr.length + 1][];
        for (int i12 = 0; i12 < length; i12++) {
            int i13 = aacVar.a;
            z9cVarArr[i12] = new z9c[i13];
            iArr8[i12] = new int[i13];
        }
        int length2 = ei0VarArr.length;
        int[] iArr9 = new int[length2];
        for (int i14 = 0; i14 < length2; i14++) {
            iArr9[i14] = ei0VarArr[i14].H();
        }
        int i15 = 0;
        while (i15 < aacVar.a) {
            z9c a = aacVar.a(i15);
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
                aac aacVar2 = aacVar;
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
                aacVar = aacVar2;
                iArr7 = iArr10;
            }
            aac aacVar3 = aacVar;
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
            z9cVarArr[length3][i22] = a;
            iArr8[length3][i22] = iArr6;
            iArr11[length3] = i22 + 1;
            i15++;
            aacVar = aacVar3;
            iArr7 = iArr11;
            i11 = i16;
        }
        int[] iArr13 = iArr7;
        int i23 = i11;
        aac[] aacVarArr2 = new aac[ei0VarArr.length];
        String[] strArr = new String[ei0VarArr.length];
        int[] iArr14 = new int[ei0VarArr.length];
        for (int i24 = 0; i24 < ei0VarArr.length; i24++) {
            int i25 = iArr13[i24];
            aacVarArr2[i24] = new aac((z9c[]) nkc.V(i25, z9cVarArr[i24]));
            iArr8[i24] = (int[][]) nkc.V(i25, iArr8[i24]);
            strArr[i24] = ei0VarArr[i24].i();
            iArr14[i24] = ei0VarArr[i24].b;
        }
        int[] iArr15 = iArr14;
        ay4 ay4Var = new ay4(iArr15, aacVarArr2, iArr9, iArr8, new aac((z9c[]) nkc.V(iArr13[ei0VarArr.length], z9cVarArr[ei0VarArr.length])));
        uf3Var.h = Thread.currentThread();
        Boolean bool = uf3Var.k;
        if (bool == null && (context2 = uf3Var.d) != null) {
            bool = Boolean.valueOf(nkc.Q(context2));
            uf3Var.k = bool;
        }
        if (uf3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && uf3Var.i == null) {
            uf3Var.i = new qwa(uf3Var.d, new kf3(uf3Var, (byte) 0), bool);
        }
        int i26 = ay4Var.a;
        l94[] l94VarArr2 = new l94[i26];
        uf3.c(ay4Var, uf3Var.g, l94VarArr2);
        uf3.a(ay4Var, uf3Var.g, l94VarArr2);
        uf3.b(ay4Var, uf3Var.g, l94VarArr2);
        pf3 pf3Var3 = uf3Var.g;
        Context context3 = uf3Var.d;
        int i27 = ay4Var.a;
        Pair e = uf3.e(l94VarArr2, i23);
        if (e == null) {
            int i28 = 0;
            while (true) {
                if (i28 < i27) {
                    if (2 == iArr15[i28] && aacVarArr2[i28].a > 0) {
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
            pf3Var = pf3Var3;
            i2 = i8;
            context = context3;
            iArr = iArr9;
            z2 = true;
            Pair l4 = uf3.l(1, ay4Var, iArr8, new tg(uf3Var, pf3Var, z9, iArr9, (byte) 3), new j23((byte) 7));
            if (l4 != null) {
                l94VarArr2[((Integer) l4.second).intValue()] = (l94) l4.first;
            }
            e = l4;
        } else {
            i = i27;
            pf3Var = pf3Var3;
            z2 = true;
            i2 = 2;
            iArr = iArr9;
            context = context3;
        }
        if (e == null) {
            str = null;
        } else {
            l94 l94Var = (l94) e.first;
            str = l94Var.a.d[l94Var.b[0]].d;
        }
        Pair e2 = uf3.e(l94VarArr2, i2);
        Pair e3 = uf3.e(l94VarArr2, 4);
        if (e2 == null && e3 == null) {
            if (pf3Var.w.a == i2) {
                int i29 = i;
                pf3Var2 = pf3Var;
                i3 = i29;
                l94VarArr = l94VarArr2;
                str2 = str;
                l2 = null;
            } else {
                if (pf3Var.k && context != null) {
                    point = nkc.y(context);
                } else {
                    point = null;
                }
                l94VarArr = l94VarArr2;
                int i30 = i;
                pf3Var2 = pf3Var;
                i3 = i30;
                str2 = str;
                l2 = uf3.l(i2, ay4Var, iArr8, new lu(pf3Var2, str, iArr, point, (byte) 11), new j23((byte) 6));
            }
            if ((!pf3Var2.E && l2 != null) || pf3Var2.w.a == i2) {
                l3 = null;
            } else {
                l3 = uf3.l(4, ay4Var, iArr8, new lv2(pf3Var2, (byte) 20), new j23((byte) 5));
            }
            if (l3 != null) {
                l94VarArr[((Integer) l3.second).intValue()] = (l94) l3.first;
            } else if (l2 != null) {
                l94VarArr[((Integer) l2.second).intValue()] = (l94) l2.first;
            }
        } else {
            int i31 = i;
            pf3Var2 = pf3Var;
            i3 = i31;
            l94VarArr = l94VarArr2;
            str2 = str;
        }
        if (uf3.e(l94VarArr, 3) == null) {
            if (pf3Var2.w.a == 2) {
                l = null;
            } else {
                if (pf3Var2.B && context != null && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled() && (locale = captioningManager.getLocale()) != null) {
                    String str4 = nkc.a;
                    str3 = locale.toLanguageTag();
                } else {
                    str3 = null;
                }
                l = uf3.l(3, ay4Var, iArr8, new jw2(pf3Var2, str2, str3, (byte) 5), new j23((byte) 8));
            }
            if (l != null) {
                l94VarArr[((Integer) l.second).intValue()] = (l94) l.first;
            }
        }
        int a2 = xz6.a(0, 0, 0, 0);
        if (pf3Var2.w.a == 2) {
            iArr2 = iArr15;
            aacVarArr = aacVarArr2;
            iArr3 = iArr8;
        } else {
            int i32 = nu5.c;
            ?? tt5Var = new tt5(4);
            int i33 = 0;
            while (i33 < i26) {
                l94 l94Var2 = l94VarArr[i33];
                if (l94Var2 != null) {
                    z9c z9cVar = l94Var2.a;
                    if (!pf3Var2.E0.get(i33)) {
                        i5 = i33;
                        if (!pf3Var2.I.contains(Integer.valueOf(z9cVar.c))) {
                            tt5Var.f(z9cVar.b);
                            int i34 = 0;
                            while (true) {
                                int[] iArr16 = l94Var2.b;
                                iArr4 = iArr15;
                                if (i34 < iArr16.length) {
                                    String str5 = z9cVar.d[iArr16[i34]].n;
                                    if (str5 != null) {
                                        tt5Var.c(str5);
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
            nu5 g = tt5Var.g();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int i35 = 0;
            while (i35 < i3) {
                if (iArr2[i35] != 5) {
                    i4 = i35;
                } else {
                    aac aacVar4 = aacVarArr2[i35];
                    i4 = i35;
                    int i36 = 0;
                    while (i36 < aacVar4.a) {
                        z9c a3 = aacVar4.a(i36);
                        arrayList.add(a3);
                        aac[] aacVarArr3 = aacVarArr2;
                        int[] iArr17 = (int[]) iArr8[i4][i36].clone();
                        aac aacVar5 = aacVar4;
                        int[][][] iArr18 = iArr8;
                        for (int i37 = 0; i37 < iArr17.length; i37++) {
                            String str6 = a3.d[i37].n;
                            if (str6 != null && !g.contains(str6)) {
                                iArr17[i37] = a2;
                            }
                        }
                        arrayList2.add(iArr17);
                        i36++;
                        aacVar4 = aacVar5;
                        aacVarArr2 = aacVarArr3;
                        iArr8 = iArr18;
                    }
                }
                i35 = i4 + 1;
                aacVarArr2 = aacVarArr2;
                iArr8 = iArr8;
            }
            aacVarArr = aacVarArr2;
            iArr3 = iArr8;
            int size = arrayList.size();
            z9c[] z9cVarArr2 = new z9c[size];
            if (arrayList.size() == size) {
                z3 = true;
            } else {
                z3 = false;
            }
            g5f.p(z3);
            arrayList.toArray(z9cVarArr2);
            aac aacVar6 = new aac(z9cVarArr2);
            int size2 = arrayList2.size();
            int[][] iArr19 = new int[size2];
            if (arrayList2.size() == size2) {
                z4 = true;
            } else {
                z4 = false;
            }
            g5f.p(z4);
            arrayList2.toArray(iArr19);
            for (int i38 = 0; i38 < i3; i38++) {
                if (iArr2[i38] == 5) {
                    l94 k = uf3.k(aacVar6, iArr19, pf3Var2);
                    l94VarArr[i38] = k;
                    if (k == null) {
                        break;
                    }
                    Arrays.fill(iArr19[aacVar6.b(k.a)], a2);
                }
            }
        }
        for (int i39 = 0; i39 < i3; i39++) {
            int i40 = iArr2[i39];
            if (i40 != 2 && i40 != 1 && i40 != 3 && i40 != 4 && i40 != 5 && l94VarArr[i39] == null) {
                l94VarArr[i39] = uf3.k(aacVarArr[i39], iArr3[i39], pf3Var2);
            }
        }
        uf3.c(ay4Var, uf3Var.g, l94VarArr);
        uf3.a(ay4Var, uf3Var.g, l94VarArr);
        uf3.b(ay4Var, uf3Var.g, l94VarArr);
        cjf cjfVar = uf3Var.e;
        sc3 sc3Var2 = uf3Var.b;
        sc3Var2.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (l94 l94Var3 : l94VarArr) {
            if (l94Var3 != null && l94Var3.b.length > 1) {
                yt5 p = bu5.p();
                p.c(new oa(0L, 0L));
                arrayList3.add(p);
            } else {
                arrayList3.add(null);
            }
        }
        int length4 = l94VarArr.length;
        long[][] jArr = new long[length4];
        for (int i41 = 0; i41 < l94VarArr.length; i41++) {
            l94 l94Var4 = l94VarArr[i41];
            if (l94Var4 == null) {
                jArr[i41] = new long[0];
            } else {
                int[] iArr20 = l94Var4.b;
                jArr[i41] = new long[iArr20.length];
                for (int i42 = 0; i42 < iArr20.length; i42++) {
                    long j2 = l94Var4.a.d[iArr20[i42]].k;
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
        l5e.b(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(eq7.b);
        ?? obj = new Object();
        l5e.b(2, "expectedValuesPerKey");
        so7 so7Var = new so7(treeMap);
        so7Var.h = obj;
        int i44 = 0;
        loop13: while (true) {
            if (i44 < length4) {
                long[] jArr5 = jArr[i44];
                if (jArr5.length <= 1) {
                    sc3Var = sc3Var2;
                    i7 = length4;
                    iArr5 = iArr21;
                } else {
                    int length5 = jArr5.length;
                    double[] dArr = new double[length5];
                    sc3Var = sc3Var2;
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
                        Map map = so7Var.e;
                        Collection collection = (Collection) map.get(valueOf);
                        if (collection == null) {
                            Collection m = so7Var.m();
                            if (m.add(valueOf2)) {
                                so7Var.f++;
                                map.put(valueOf, m);
                            } else {
                                k47.b("New Collection violated the Collection spec");
                                f2 = null;
                                break loop13;
                            }
                        } else if (collection.add(valueOf2)) {
                            so7Var.f++;
                        }
                        i47 = i48;
                        d3 = d6;
                    }
                    continue;
                }
                i44++;
                length4 = i7;
                iArr21 = iArr5;
                sc3Var2 = sc3Var;
            } else {
                sc3Var = sc3Var2;
                int[] iArr22 = iArr21;
                Collection collection2 = so7Var.c;
                if (collection2 == null) {
                    collection2 = new q3(so7Var, (byte) 1);
                    so7Var.c = collection2;
                }
                bu5 q = bu5.q(collection2);
                for (int i49 = 0; i49 < q.size(); i49++) {
                    int intValue = ((Integer) q.get(i49)).intValue();
                    int i50 = iArr22[intValue] + 1;
                    iArr22[intValue] = i50;
                    jArr3[intValue] = jArr[intValue][i50];
                    pa.v(arrayList3, jArr3);
                }
                for (int i51 = 0; i51 < l94VarArr.length; i51++) {
                    if (arrayList3.get(i51) != null) {
                        jArr3[i51] = jArr3[i51] << 1;
                    }
                }
                pa.v(arrayList3, jArr3);
                yt5 p2 = bu5.p();
                for (int i52 = 0; i52 < arrayList3.size(); i52++) {
                    yt5 yt5Var = (yt5) arrayList3.get(i52);
                    if (yt5Var == null) {
                        f3 = dh9.e;
                    } else {
                        f3 = yt5Var.f();
                    }
                    p2.c(f3);
                }
                f2 = p2.f();
            }
        }
        m94[] m94VarArr2 = new m94[l94VarArr.length];
        for (int i53 = 0; i53 < l94VarArr.length; i53++) {
            l94 l94Var5 = l94VarArr[i53];
            if (l94Var5 != null) {
                int[] iArr23 = l94Var5.b;
                if (iArr23.length != 0) {
                    int length6 = iArr23.length;
                    z9c z9cVar2 = l94Var5.a;
                    if (length6 == 1) {
                        paVar = new fi0(0, z9cVar2, new int[]{iArr23[0]});
                    } else {
                        paVar = new pa(z9cVar2, iArr23, sc3Var, 10000L, 25000L, 25000L, (bu5) f2.get(i53));
                    }
                    m94VarArr2[i53] = paVar;
                }
            }
        }
        ki9[] ki9VarArr = new ki9[i26];
        for (int i54 = 0; i54 < i26; i54++) {
            int i55 = ((int[]) ay4Var.b)[i54];
            if (!uf3Var.g.E0.get(i54) && !uf3Var.g.I.contains(Integer.valueOf(i55)) && (((int[]) ay4Var.b)[i54] == -2 || m94VarArr2[i54] != null)) {
                ki9Var = ki9.c;
            } else {
                ki9Var = null;
            }
            ki9VarArr[i54] = ki9Var;
        }
        uf3Var.g.getClass();
        pf3 pf3Var4 = uf3Var.g;
        if (pf3Var4.w.a != 0) {
            int i56 = 0;
            int i57 = 0;
            int i58 = -1;
            while (true) {
                if (i56 < ay4Var.a) {
                    int i59 = ((int[]) ay4Var.b)[i56];
                    m94 m94Var = m94VarArr2[i56];
                    if (i59 != 1) {
                        if (m94Var != null) {
                            break;
                        }
                    } else if (m94Var != null && m94Var.length() == 1) {
                        if (uf3.j(pf3Var4, iArr3[i56][((aac[]) ay4Var.c)[i56].b(m94Var.c())][m94Var.j(0)], m94Var.n())) {
                            i57++;
                            i58 = i56;
                        }
                    }
                    i56++;
                } else if (i57 == 1) {
                    if (pf3Var4.w.b) {
                        i6 = 1;
                    } else {
                        i6 = 2;
                    }
                    ki9 ki9Var2 = ki9VarArr[i58];
                    if (ki9Var2 != null && ki9Var2.b) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    ki9VarArr[i58] = new ki9(i6, z8);
                }
            }
        }
        Pair create = Pair.create(ki9VarArr, m94VarArr2);
        m94[] m94VarArr3 = (m94[]) create.second;
        int length7 = m94VarArr3.length;
        List[] listArr = new List[length7];
        for (int i60 = 0; i60 < m94VarArr3.length; i60++) {
            m94 m94Var2 = m94VarArr3[i60];
            if (m94Var2 != null) {
                dh9Var = bu5.u(m94Var2);
            } else {
                zt5 zt5Var = bu5.b;
                dh9Var = dh9.e;
            }
            listArr[i60] = dh9Var;
        }
        ?? tt5Var2 = new tt5(4);
        int i61 = 0;
        while (true) {
            int i62 = ay4Var.a;
            aac[] aacVarArr4 = (aac[]) ay4Var.c;
            if (i61 >= i62) {
                break;
            }
            aac aacVar7 = aacVarArr4[i61];
            int i63 = 0;
            while (i63 < aacVar7.a) {
                z9c a4 = aacVar7.a(i63);
                int i64 = aacVarArr4[i61].a(i63).a;
                int[] iArr24 = new int[i64];
                int i65 = 0;
                int i66 = 0;
                while (i66 < i64) {
                    List[] listArr2 = listArr;
                    if ((((int[][][]) ay4Var.e)[i61][i63][i66] & 7) == 4) {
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
                    String str8 = aacVarArr4[i68].a(i63).d[copyOf[i69]].t;
                    int i71 = i70 + 1;
                    if (i70 == 0) {
                        str7 = str8;
                    } else {
                        z10 |= !Objects.equals(str7, str8);
                    }
                    i67 = Math.min(i67, ((int[][][]) ay4Var.e)[i68][i63][i69] & 24);
                    i69++;
                    i70 = i71;
                    copyOf = iArr25;
                }
                if (z10) {
                    i67 = Math.min(i67, ((int[]) ay4Var.d)[i68]);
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
                    iArr26[i73] = ((int[][][]) ay4Var.e)[i68][i63][i73] & 7;
                    int i74 = 0;
                    boolean z11 = false;
                    while (i74 < length7) {
                        List list = listArr3[i74];
                        int i75 = length7;
                        aac aacVar8 = aacVar7;
                        int i76 = 0;
                        while (true) {
                            if (i76 < list.size()) {
                                m94 m94Var3 = (m94) list.get(i76);
                                int i77 = i76;
                                if (m94Var3.c().equals(a4) && m94Var3.u(i73) != -1) {
                                    z11 = true;
                                    break;
                                }
                                i76 = i77 + 1;
                            }
                        }
                        i74++;
                        length7 = i75;
                        aacVar7 = aacVar8;
                    }
                    zArr[i73] = z11;
                    i73++;
                    aacVar7 = aacVar7;
                }
                tt5Var2.c(new kac(a4, z7, iArr26, zArr));
                i63++;
                listArr = listArr3;
                i61 = i68;
                length7 = length7;
                aacVar7 = aacVar7;
            }
            i61++;
        }
        aac aacVar9 = (aac) ay4Var.f;
        for (int i78 = 0; i78 < aacVar9.a; i78++) {
            z9c a5 = aacVar9.a(i78);
            int[] iArr27 = new int[a5.a];
            Arrays.fill(iArr27, 0);
            tt5Var2.c(new kac(a5, false, iArr27, new boolean[a5.a]));
        }
        jac jacVar = new jac((ki9[]) create.first, (m94[]) create.second, new lac(tt5Var2.f()), ay4Var);
        for (int i79 = 0; i79 < jacVar.b; i79++) {
            boolean q2 = jacVar.q(i79);
            m94[] m94VarArr4 = (m94[]) jacVar.d;
            if (q2) {
                if (m94VarArr4[i79] == null && this.j[i79].b != -2) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                g5f.p(z6);
            } else {
                if (m94VarArr4[i79] == null) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                g5f.p(z5);
            }
        }
        for (m94 m94Var4 : (m94[]) jacVar.d) {
            if (m94Var4 != null) {
                m94Var4.q(f);
                m94Var4.h(z);
            }
        }
        return jacVar;
    }
}
