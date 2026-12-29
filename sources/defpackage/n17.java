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
public final class n17 {
    public final kt6 a;
    public final Object b;
    public final y2a[] c;
    public boolean d;
    public boolean e;
    public boolean f;
    public o17 g;
    public final boolean[] h;
    public final boolean[] i;
    public final ui0[] j;
    public final hg3 k;
    public final u77 l;
    public n17 m;
    public b0f n;
    public fs6 o;
    public long p;

    public n17(ui0[] ui0VarArr, long j, hg3 hg3Var, cl2 cl2Var, u77 u77Var, o17 o17Var, fs6 fs6Var) {
        this.j = ui0VarArr;
        this.p = j;
        this.k = hg3Var;
        this.l = u77Var;
        h77 h77Var = o17Var.a;
        Object obj = h77Var.a;
        this.b = obj;
        this.g = o17Var;
        this.n = b0f.d;
        this.o = fs6Var;
        this.c = new y2a[ui0VarArr.length];
        this.h = new boolean[ui0VarArr.length];
        this.i = new boolean[ui0VarArr.length];
        long j2 = o17Var.b;
        u77Var.getClass();
        int i = vq8.n;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        h77 a = h77Var.a(pair.second);
        t77 t77Var = (t77) u77Var.e.get(obj2);
        t77Var.getClass();
        u77Var.h.add(t77Var);
        s77 s77Var = (s77) u77Var.g.get(t77Var);
        if (s77Var != null) {
            s77Var.a.f(s77Var.b);
        }
        t77Var.c.add(a);
        kt6 c = t77Var.a.c(a, cl2Var, j2);
        u77Var.d.put(c, t77Var);
        u77Var.c();
        this.a = c;
    }

    public final long a(fs6 fs6Var, long j, boolean z, boolean[] zArr) {
        boolean[] zArr2;
        ui0[] ui0VarArr;
        boolean[] zArr3;
        y2a[] y2aVarArr;
        boolean z2;
        sa4[] sa4VarArr = (sa4[]) fs6Var.d;
        int i = 0;
        while (true) {
            int i2 = fs6Var.b;
            zArr2 = this.i;
            boolean z3 = true;
            if (i >= i2) {
                break;
            }
            if (z || !fs6Var.r(this.o, i)) {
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
            y2aVarArr = this.c;
            if (i3 >= length) {
                break;
            }
            if (ui0VarArr[i3].b == -2) {
                y2aVarArr[i3] = 0;
            }
            i3++;
            zArr2 = zArr3;
        }
        b();
        this.o = fs6Var;
        c();
        long g = this.a.g(sa4VarArr, zArr3, y2aVarArr, zArr, j);
        for (int i4 = 0; i4 < ui0VarArr.length; i4++) {
            if (ui0VarArr[i4].b == -2 && this.o.s(i4)) {
                y2aVarArr[i4] = new Object();
            }
        }
        this.f = false;
        for (int i5 = 0; i5 < y2aVarArr.length; i5++) {
            if (y2aVarArr[i5] != 0) {
                wyh.q(fs6Var.s(i5));
                if (ui0VarArr[i5].b != -2) {
                    this.f = true;
                }
            } else {
                if (sa4VarArr[i5] == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                wyh.q(z2);
            }
        }
        return g;
    }

    public final void b() {
        if (this.m == null) {
            int i = 0;
            while (true) {
                fs6 fs6Var = this.o;
                if (i < fs6Var.b) {
                    boolean s = fs6Var.s(i);
                    sa4 sa4Var = ((sa4[]) this.o.d)[i];
                    if (s && sa4Var != null) {
                        sa4Var.l();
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
                fs6 fs6Var = this.o;
                if (i < fs6Var.b) {
                    boolean s = fs6Var.s(i);
                    sa4 sa4Var = ((sa4[]) this.o.d)[i];
                    if (s && sa4Var != null) {
                        sa4Var.enable();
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

    public final void f(float f, dqe dqeVar, boolean z) {
        this.e = true;
        this.n = this.a.s();
        fs6 j = j(f, dqeVar, z);
        o17 o17Var = this.g;
        long j2 = o17Var.b;
        long j3 = o17Var.e;
        if (j3 != -9223372036854775807L && j2 >= j3) {
            j2 = Math.max(0L, j3 - 1);
        }
        long a = a(j, j2, false, new boolean[this.j.length]);
        long j4 = this.p;
        o17 o17Var2 = this.g;
        this.p = (o17Var2.b - a) + j4;
        this.g = o17Var2.b(a, o17Var2.c);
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
        u77 u77Var = this.l;
        kt6 kt6Var = this.a;
        try {
            IdentityHashMap identityHashMap = u77Var.d;
            t77 t77Var = (t77) identityHashMap.remove(kt6Var);
            t77Var.getClass();
            t77Var.a.o(kt6Var);
            t77Var.c.remove(kt6Var.a);
            if (!identityHashMap.isEmpty()) {
                u77Var.c();
            }
            u77Var.d(t77Var);
        } catch (RuntimeException e) {
            tgg.e("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    public final fs6 j(float f, dqe dqeVar, boolean z) {
        int i;
        int[] iArr;
        Context context;
        String str;
        cg3 cg3Var;
        ra4[] ra4VarArr;
        int i2;
        String str2;
        int i3;
        int[] iArr2;
        b0f[] b0fVarArr;
        int[][][] iArr3;
        boolean z2;
        boolean z3;
        int[] iArr4;
        int i4;
        sa4[] sa4VarArr;
        boolean z4;
        boolean z5;
        boolean z6;
        gj9 gj9Var;
        int i5;
        boolean z7;
        nk9 nk9Var;
        vi0 oaVar;
        gj9 g;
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
        hg3 hg3Var = this.k;
        ui0[] ui0VarArr = this.j;
        b0f b0fVar = this.n;
        hg3Var.getClass();
        int i10 = 1;
        int[] iArr7 = new int[ui0VarArr.length + 1];
        int length = ui0VarArr.length + 1;
        a0f[][] a0fVarArr = new a0f[length];
        int[][][] iArr8 = new int[ui0VarArr.length + 1][];
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = b0fVar.a;
            a0fVarArr[i11] = new a0f[i12];
            iArr8[i11] = new int[i12];
        }
        int length2 = ui0VarArr.length;
        int[] iArr9 = new int[length2];
        for (int i13 = 0; i13 < length2; i13++) {
            iArr9[i13] = ui0VarArr[i13].H();
        }
        int i14 = 0;
        while (i14 < b0fVar.a) {
            a0f a = b0fVar.a(i14);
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
                b0f b0fVar2 = b0fVar;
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
                b0fVar = b0fVar2;
                iArr7 = iArr10;
                i10 = i18;
            }
            b0f b0fVar3 = b0fVar;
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
            a0fVarArr[length3][i23] = a;
            iArr8[length3][i23] = iArr6;
            iArr11[length3] = i23 + 1;
            i14++;
            b0fVar = b0fVar3;
            iArr7 = iArr11;
            i10 = i21;
        }
        int[] iArr13 = iArr7;
        int i24 = i10;
        char c = 7;
        b0f[] b0fVarArr2 = new b0f[ui0VarArr.length];
        String[] strArr = new String[ui0VarArr.length];
        int[] iArr14 = new int[ui0VarArr.length];
        for (int i25 = 0; i25 < ui0VarArr.length; i25++) {
            int i26 = iArr13[i25];
            b0fVarArr2[i25] = new b0f((a0f[]) lbf.Z(i26, a0fVarArr[i25]));
            iArr8[i25] = (int[][]) lbf.Z(i26, iArr8[i25]);
            strArr[i25] = ui0VarArr[i25].i();
            iArr14[i25] = ui0VarArr[i25].b;
        }
        int[] iArr15 = iArr14;
        tz4 tz4Var = new tz4(iArr15, b0fVarArr2, iArr9, iArr8, new b0f((a0f[]) lbf.Z(iArr13[ui0VarArr.length], a0fVarArr[ui0VarArr.length])));
        hg3Var.h = Thread.currentThread();
        Boolean bool = hg3Var.k;
        if (bool == null && (context2 = hg3Var.d) != null) {
            bool = Boolean.valueOf(lbf.T(context2));
            hg3Var.k = bool;
        }
        if (hg3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && hg3Var.i == null) {
            hg3Var.i = new jya(hg3Var.d, new fd3(hg3Var, (byte) 2), bool);
        }
        int i27 = tz4Var.a;
        ra4[] ra4VarArr2 = new ra4[i27];
        hg3.c(tz4Var, hg3Var.g, ra4VarArr2);
        hg3.a(tz4Var, hg3Var.g, ra4VarArr2);
        hg3.b(tz4Var, hg3Var.g, ra4VarArr2);
        cg3 cg3Var2 = hg3Var.g;
        Context context3 = hg3Var.d;
        int i28 = tz4Var.a;
        Pair e = hg3.e(ra4VarArr2, i24);
        if (e == null) {
            int i29 = 0;
            while (true) {
                if (i29 < i28) {
                    if (2 == iArr15[i29] && b0fVarArr2[i29].a > 0) {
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
            Pair l4 = hg3.l(1, tz4Var, iArr8, new rh(hg3Var, cg3Var2, z8, iArr, (byte) 3), new b23((byte) 7));
            if (l4 != null) {
                ra4VarArr2[((Integer) l4.second).intValue()] = (ra4) l4.first;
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
            ra4 ra4Var = (ra4) e.first;
            str = ra4Var.a.d[ra4Var.b[0]].d;
        }
        Pair e2 = hg3.e(ra4VarArr2, 2);
        Pair e3 = hg3.e(ra4VarArr2, 4);
        if (e2 == null && e3 == null) {
            if (cg3Var2.w.a == 2) {
                cg3Var = cg3Var2;
                ra4VarArr = ra4VarArr2;
                i2 = i27;
                str2 = str;
                l2 = null;
            } else {
                if (cg3Var2.k && context != null) {
                    point = lbf.A(context);
                } else {
                    point = null;
                }
                i2 = i27;
                cg3Var = cg3Var2;
                ra4VarArr = ra4VarArr2;
                str2 = str;
                l2 = hg3.l(2, tz4Var, iArr8, new yu(cg3Var, str, iArr, point, (byte) 11), new b23((byte) 6));
            }
            if ((!cg3Var.E && l2 != null) || cg3Var.w.a == 2) {
                l3 = null;
            } else {
                l3 = hg3.l(4, tz4Var, iArr8, new xf3(cg3Var), new b23((byte) 5));
            }
            if (l3 != null) {
                ra4VarArr[((Integer) l3.second).intValue()] = (ra4) l3.first;
            } else if (l2 != null) {
                ra4VarArr[((Integer) l2.second).intValue()] = (ra4) l2.first;
            }
        } else {
            cg3Var = cg3Var2;
            ra4VarArr = ra4VarArr2;
            i2 = i27;
            str2 = str;
        }
        if (hg3.e(ra4VarArr, 3) == null) {
            if (cg3Var.w.a == 2) {
                l = null;
            } else {
                if (cg3Var.B && context != null && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled() && (locale = captioningManager.getLocale()) != null) {
                    String str4 = lbf.a;
                    str3 = locale.toLanguageTag();
                } else {
                    str3 = null;
                }
                l = hg3.l(3, tz4Var, iArr8, new fw2(cg3Var, str2, str3, (byte) 5), new b23((byte) 8));
            }
            if (l != null) {
                ra4VarArr[((Integer) l.second).intValue()] = (ra4) l.first;
            }
        }
        int b = y69.b(0, 0, 0, 0);
        if (cg3Var.w.a == 2) {
            iArr2 = iArr15;
            b0fVarArr = b0fVarArr2;
            iArr3 = iArr8;
            i3 = i;
        } else {
            int i30 = rv5.c;
            ?? yu5Var = new yu5(4);
            int i31 = 0;
            while (i31 < i2) {
                ra4 ra4Var2 = ra4VarArr[i31];
                if (ra4Var2 != null) {
                    a0f a0fVar = ra4Var2.a;
                    if (!cg3Var.E0.get(i31) && !cg3Var.I.contains(Integer.valueOf(a0fVar.c))) {
                        yu5Var.f(a0fVar.b);
                        int i32 = 0;
                        while (true) {
                            int[] iArr16 = ra4Var2.b;
                            i4 = i31;
                            if (i32 < iArr16.length) {
                                String str5 = a0fVar.d[iArr16[i32]].n;
                                if (str5 != null) {
                                    yu5Var.c(str5);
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
            rv5 h = yu5Var.h();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            i3 = i;
            int i33 = 0;
            while (i33 < i3) {
                int i34 = i33;
                if (iArr15[i33] != 5) {
                    iArr4 = iArr15;
                } else {
                    b0f b0fVar4 = b0fVarArr2[i34];
                    iArr4 = iArr15;
                    int i35 = 0;
                    while (i35 < b0fVar4.a) {
                        a0f a2 = b0fVar4.a(i35);
                        arrayList.add(a2);
                        b0f b0fVar5 = b0fVar4;
                        int[] iArr17 = (int[]) iArr8[i34][i35].clone();
                        b0f[] b0fVarArr3 = b0fVarArr2;
                        int[][][] iArr18 = iArr8;
                        for (int i36 = 0; i36 < iArr17.length; i36++) {
                            String str6 = a2.d[i36].n;
                            if (str6 != null && !h.contains(str6)) {
                                iArr17[i36] = b;
                            }
                        }
                        arrayList2.add(iArr17);
                        i35++;
                        b0fVarArr2 = b0fVarArr3;
                        b0fVar4 = b0fVar5;
                        iArr8 = iArr18;
                    }
                }
                i33 = i34 + 1;
                iArr15 = iArr4;
                b0fVarArr2 = b0fVarArr2;
                iArr8 = iArr8;
            }
            iArr2 = iArr15;
            b0fVarArr = b0fVarArr2;
            iArr3 = iArr8;
            int size = arrayList.size();
            a0f[] a0fVarArr2 = new a0f[size];
            if (arrayList.size() == size) {
                z2 = true;
            } else {
                z2 = false;
            }
            wyh.q(z2);
            arrayList.toArray(a0fVarArr2);
            b0f b0fVar6 = new b0f(a0fVarArr2);
            int size2 = arrayList2.size();
            int[][] iArr19 = new int[size2];
            if (arrayList2.size() == size2) {
                z3 = true;
            } else {
                z3 = false;
            }
            wyh.q(z3);
            arrayList2.toArray(iArr19);
            for (int i37 = 0; i37 < i3; i37++) {
                if (iArr2[i37] == 5) {
                    ra4 k = hg3.k(b0fVar6, iArr19, cg3Var);
                    ra4VarArr[i37] = k;
                    if (k == null) {
                        break;
                    }
                    Arrays.fill(iArr19[b0fVar6.b(k.a)], b);
                }
            }
        }
        for (int i38 = 0; i38 < i3; i38++) {
            int i39 = iArr2[i38];
            if (i39 != 2 && i39 != 1 && i39 != 3 && i39 != 4 && i39 != 5 && ra4VarArr[i38] == null) {
                ra4VarArr[i38] = hg3.k(b0fVarArr[i38], iArr3[i38], cg3Var);
            }
        }
        hg3.c(tz4Var, hg3Var.g, ra4VarArr);
        hg3.a(tz4Var, hg3Var.g, ra4VarArr);
        hg3.b(tz4Var, hg3Var.g, ra4VarArr);
        wki wkiVar = hg3Var.e;
        uc3 uc3Var = hg3Var.b;
        uc3Var.getClass();
        wkiVar.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (ra4 ra4Var3 : ra4VarArr) {
            if (ra4Var3 != null && ra4Var3.b.length > 1) {
                dv5 p = fv5.p();
                p.c(new na(0L, 0L));
                arrayList3.add(p);
            } else {
                arrayList3.add(null);
            }
        }
        int length4 = ra4VarArr.length;
        long[][] jArr2 = new long[length4];
        for (int i40 = 0; i40 < ra4VarArr.length; i40++) {
            ra4 ra4Var4 = ra4VarArr[i40];
            if (ra4Var4 == null) {
                jArr2[i40] = new long[0];
            } else {
                int[] iArr20 = ra4Var4.b;
                jArr2[i40] = new long[iArr20.length];
                for (int i41 = 0; i41 < iArr20.length; i41++) {
                    long j2 = ra4Var4.a.d[iArr20[i41]].k;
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
        seh.b(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(qs7.b);
        ?? obj = new Object();
        seh.b(2, "expectedValuesPerKey");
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
        fv5 q = fv5.q(collection);
        for (int i47 = 0; i47 < q.size(); i47++) {
            int intValue = ((Integer) q.get(i47)).intValue();
            int i48 = iArr22[intValue] + 1;
            iArr22[intValue] = i48;
            jArr4[intValue] = jArr8[intValue][i48];
            oa.v(arrayList3, jArr4);
        }
        for (int i49 = 0; i49 < ra4VarArr.length; i49++) {
            if (arrayList3.get(i49) != null) {
                jArr4[i49] = jArr4[i49] << 1;
            }
        }
        oa.v(arrayList3, jArr4);
        dv5 p2 = fv5.p();
        for (int i50 = 0; i50 < arrayList3.size(); i50++) {
            dv5 dv5Var = (dv5) arrayList3.get(i50);
            if (dv5Var == null) {
                g = gj9.e;
            } else {
                g = dv5Var.g();
            }
            p2.c(g);
        }
        gj9 g2 = p2.g();
        sa4[] sa4VarArr2 = new sa4[ra4VarArr.length];
        for (int i51 = 0; i51 < ra4VarArr.length; i51++) {
            ra4 ra4Var5 = ra4VarArr[i51];
            if (ra4Var5 != null) {
                int[] iArr23 = ra4Var5.b;
                if (iArr23.length != 0) {
                    int length6 = iArr23.length;
                    a0f a0fVar2 = ra4Var5.a;
                    if (length6 == 1) {
                        oaVar = new vi0(0, a0fVar2, new int[]{iArr23[0]});
                    } else {
                        oaVar = new oa(a0fVar2, iArr23, uc3Var, (fv5) g2.get(i51));
                    }
                    sa4VarArr2[i51] = oaVar;
                }
            }
        }
        nk9[] nk9VarArr = new nk9[i2];
        for (int i52 = 0; i52 < i2; i52++) {
            int i53 = ((int[]) tz4Var.b)[i52];
            if (!hg3Var.g.E0.get(i52) && !hg3Var.g.I.contains(Integer.valueOf(i53)) && (((int[]) tz4Var.b)[i52] == -2 || sa4VarArr2[i52] != null)) {
                nk9Var = nk9.c;
            } else {
                nk9Var = null;
            }
            nk9VarArr[i52] = nk9Var;
        }
        hg3Var.g.getClass();
        cg3 cg3Var3 = hg3Var.g;
        if (cg3Var3.w.a != 0) {
            int i54 = 0;
            int i55 = 0;
            int i56 = -1;
            while (true) {
                if (i54 < tz4Var.a) {
                    int i57 = ((int[]) tz4Var.b)[i54];
                    sa4 sa4Var = sa4VarArr2[i54];
                    if (i57 != 1) {
                        if (sa4Var != null) {
                            break;
                        }
                    } else if (sa4Var != null && sa4Var.length() == 1) {
                        if (hg3.j(cg3Var3, iArr3[i54][((b0f[]) tz4Var.c)[i54].b(sa4Var.c())][sa4Var.j(0)], sa4Var.n())) {
                            i55++;
                            i56 = i54;
                        }
                    }
                    i54++;
                } else if (i55 == 1) {
                    if (cg3Var3.w.b) {
                        i5 = 1;
                    } else {
                        i5 = 2;
                    }
                    nk9 nk9Var2 = nk9VarArr[i56];
                    if (nk9Var2 != null && nk9Var2.b) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    nk9VarArr[i56] = new nk9(i5, z7);
                }
            }
        }
        Pair create = Pair.create(nk9VarArr, sa4VarArr2);
        sa4[] sa4VarArr3 = (sa4[]) create.second;
        int length7 = sa4VarArr3.length;
        List[] listArr = new List[length7];
        for (int i58 = 0; i58 < sa4VarArr3.length; i58++) {
            sa4 sa4Var2 = sa4VarArr3[i58];
            if (sa4Var2 != null) {
                gj9Var = fv5.u(sa4Var2);
            } else {
                yr4 yr4Var = fv5.b;
                gj9Var = gj9.e;
            }
            listArr[i58] = gj9Var;
        }
        ?? yu5Var2 = new yu5(4);
        int i59 = 0;
        while (true) {
            int i60 = tz4Var.a;
            b0f[] b0fVarArr4 = (b0f[]) tz4Var.c;
            if (i59 >= i60) {
                break;
            }
            b0f b0fVar7 = b0fVarArr4[i59];
            int i61 = 0;
            while (i61 < b0fVar7.a) {
                a0f a3 = b0fVar7.a(i61);
                int i62 = b0fVarArr4[i59].a(i61).a;
                int[] iArr24 = new int[i62];
                int i63 = 0;
                int i64 = 0;
                while (i64 < i62) {
                    List[] listArr2 = listArr;
                    if ((((int[][][]) tz4Var.e)[i59][i61][i64] & 7) == 4) {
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
                    String str8 = b0fVarArr4[i66].a(i61).d[copyOf[i67]].t;
                    int i69 = i68 + 1;
                    if (i68 == 0) {
                        str7 = str8;
                    } else {
                        z9 |= !Objects.equals(str7, str8);
                    }
                    i65 = Math.min(i65, ((int[][][]) tz4Var.e)[i66][i61][i67] & 24);
                    i67++;
                    i68 = i69;
                    copyOf = iArr25;
                }
                if (z9) {
                    i65 = Math.min(i65, ((int[]) tz4Var.d)[i66]);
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
                    iArr26[i71] = ((int[][][]) tz4Var.e)[i66][i61][i71] & 7;
                    int i72 = 0;
                    boolean z10 = false;
                    while (i72 < length7) {
                        List list = listArr3[i72];
                        int i73 = length7;
                        b0f b0fVar8 = b0fVar7;
                        int i74 = 0;
                        while (true) {
                            if (i74 < list.size()) {
                                sa4 sa4Var3 = (sa4) list.get(i74);
                                int i75 = i74;
                                if (sa4Var3.c().equals(a3) && sa4Var3.u(i71) != -1) {
                                    z10 = true;
                                    break;
                                }
                                i74 = i75 + 1;
                            }
                        }
                        i72++;
                        length7 = i73;
                        b0fVar7 = b0fVar8;
                    }
                    zArr[i71] = z10;
                    i71++;
                    b0fVar7 = b0fVar7;
                }
                yu5Var2.c(new k0f(a3, z6, iArr26, zArr));
                i61++;
                listArr = listArr3;
                i59 = i66;
                length7 = length7;
                b0fVar7 = b0fVar7;
            }
            i59++;
        }
        b0f b0fVar9 = (b0f) tz4Var.f;
        for (int i76 = 0; i76 < b0fVar9.a; i76++) {
            a0f a4 = b0fVar9.a(i76);
            int[] iArr27 = new int[a4.a];
            Arrays.fill(iArr27, 0);
            yu5Var2.c(new k0f(a4, false, iArr27, new boolean[a4.a]));
        }
        fs6 fs6Var = new fs6((nk9[]) create.first, (sa4[]) create.second, new l0f(yu5Var2.g()), tz4Var);
        for (int i77 = 0; i77 < fs6Var.b; i77++) {
            boolean s = fs6Var.s(i77);
            sa4[] sa4VarArr4 = (sa4[]) fs6Var.d;
            if (s) {
                if (sa4VarArr4[i77] == null && this.j[i77].b != -2) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                wyh.q(z5);
            } else {
                if (sa4VarArr4[i77] == null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                wyh.q(z4);
            }
        }
        for (sa4 sa4Var4 : (sa4[]) fs6Var.d) {
            if (sa4Var4 != null) {
                sa4Var4.q(f);
                sa4Var4.h(z);
            }
        }
        return fs6Var;
    }
}
