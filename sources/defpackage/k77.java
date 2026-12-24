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
public final class k77 {
    public final jz6 a;
    public final Object b;
    public final cba[] c;
    public boolean d;
    public boolean e;
    public boolean f;
    public l77 g;
    public final boolean[] h;
    public final boolean[] i;
    public final qj0[] j;
    public final kj3 k;
    public final sd7 l;
    public k77 m;
    public smc n;
    public dy6 o;
    public long p;

    public k77(qj0[] qj0VarArr, long j, kj3 kj3Var, b73 b73Var, sd7 sd7Var, l77 l77Var, dy6 dy6Var) {
        this.j = qj0VarArr;
        this.p = j;
        this.k = kj3Var;
        this.l = sd7Var;
        fd7 fd7Var = l77Var.a;
        Object obj = fd7Var.a;
        this.b = obj;
        this.g = l77Var;
        this.n = smc.d;
        this.o = dy6Var;
        this.c = new cba[qj0VarArr.length];
        this.h = new boolean[qj0VarArr.length];
        this.i = new boolean[qj0VarArr.length];
        long j2 = l77Var.b;
        sd7Var.getClass();
        int i = sx8.n;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        fd7 a = fd7Var.a(pair.second);
        rd7 rd7Var = (rd7) sd7Var.e.get(obj2);
        rd7Var.getClass();
        sd7Var.h.add(rd7Var);
        qd7 qd7Var = (qd7) sd7Var.g.get(rd7Var);
        if (qd7Var != null) {
            qd7Var.a.f(qd7Var.b);
        }
        rd7Var.c.add(a);
        jz6 c = rd7Var.a.c(a, b73Var, j2);
        sd7Var.d.put(c, rd7Var);
        sd7Var.c();
        this.a = c;
    }

    public final long a(dy6 dy6Var, long j, boolean z, boolean[] zArr) {
        boolean[] zArr2;
        qj0[] qj0VarArr;
        boolean[] zArr3;
        cba[] cbaVarArr;
        boolean z2;
        ne4[] ne4VarArr = (ne4[]) dy6Var.d;
        int i = 0;
        while (true) {
            int i2 = dy6Var.b;
            zArr2 = this.i;
            boolean z3 = true;
            if (i >= i2) {
                break;
            }
            if (z || !dy6Var.q(this.o, i)) {
                z3 = false;
            }
            zArr2[i] = z3;
            i++;
        }
        int i3 = 0;
        while (true) {
            qj0VarArr = this.j;
            int length = qj0VarArr.length;
            zArr3 = zArr2;
            cbaVarArr = this.c;
            if (i3 >= length) {
                break;
            }
            if (qj0VarArr[i3].b == -2) {
                cbaVarArr[i3] = 0;
            }
            i3++;
            zArr2 = zArr3;
        }
        b();
        this.o = dy6Var;
        c();
        long d = this.a.d(ne4VarArr, zArr3, cbaVarArr, zArr, j);
        for (int i4 = 0; i4 < qj0VarArr.length; i4++) {
            if (qj0VarArr[i4].b == -2 && this.o.r(i4)) {
                cbaVarArr[i4] = new Object();
            }
        }
        this.f = false;
        for (int i5 = 0; i5 < cbaVarArr.length; i5++) {
            if (cbaVarArr[i5] != 0) {
                alf.q(dy6Var.r(i5));
                if (qj0VarArr[i5].b != -2) {
                    this.f = true;
                }
            } else {
                if (ne4VarArr[i5] == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                alf.q(z2);
            }
        }
        return d;
    }

    public final void b() {
        if (this.m == null) {
            int i = 0;
            while (true) {
                dy6 dy6Var = this.o;
                if (i < dy6Var.b) {
                    boolean r = dy6Var.r(i);
                    ne4 ne4Var = ((ne4[]) this.o.d)[i];
                    if (r && ne4Var != null) {
                        ne4Var.l();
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
                dy6 dy6Var = this.o;
                if (i < dy6Var.b) {
                    boolean r = dy6Var.r(i);
                    ne4 ne4Var = ((ne4[]) this.o.d)[i];
                    if (r && ne4Var != null) {
                        ne4Var.enable();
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

    public final void f(float f, wcc wccVar, boolean z) {
        this.e = true;
        this.n = this.a.s();
        dy6 j = j(f, wccVar, z);
        l77 l77Var = this.g;
        long j2 = l77Var.b;
        long j3 = l77Var.e;
        if (j3 != -9223372036854775807L && j2 >= j3) {
            j2 = Math.max(0L, j3 - 1);
        }
        long a = a(j, j2, false, new boolean[this.j.length]);
        long j4 = this.p;
        l77 l77Var2 = this.g;
        this.p = (l77Var2.b - a) + j4;
        this.g = l77Var2.b(a, l77Var2.c);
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
        sd7 sd7Var = this.l;
        jz6 jz6Var = this.a;
        try {
            IdentityHashMap identityHashMap = sd7Var.d;
            rd7 rd7Var = (rd7) identityHashMap.remove(jz6Var);
            rd7Var.getClass();
            rd7Var.a.o(jz6Var);
            rd7Var.c.remove(jz6Var.a);
            if (!identityHashMap.isEmpty()) {
                sd7Var.c();
            }
            sd7Var.d(rd7Var);
        } catch (RuntimeException e) {
            j3e.e("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    public final dy6 j(float f, wcc wccVar, boolean z) {
        int i;
        fj3 fj3Var;
        int i2;
        int[] iArr;
        Context context;
        String str;
        fj3 fj3Var2;
        int i3;
        me4[] me4VarArr;
        String str2;
        int[] iArr2;
        smc[] smcVarArr;
        int[][][] iArr3;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        int[] iArr4;
        ne4[] ne4VarArr;
        boolean z4;
        boolean z5;
        boolean z6;
        zq9 zq9Var;
        int i6;
        boolean z7;
        gs9 gs9Var;
        rj0 qaVar;
        zq9 g;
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
        boolean z8;
        Context context2;
        byte b;
        int[] iArr6;
        byte b2;
        kj3 kj3Var = this.k;
        qj0[] qj0VarArr = this.j;
        smc smcVar = this.n;
        kj3Var.getClass();
        byte b3 = 1;
        int[] iArr7 = new int[qj0VarArr.length + 1];
        int length = qj0VarArr.length + 1;
        rmc[][] rmcVarArr = new rmc[length];
        int[][][] iArr8 = new int[qj0VarArr.length + 1][];
        for (int i8 = 0; i8 < length; i8++) {
            int i9 = smcVar.a;
            rmcVarArr[i8] = new rmc[i9];
            iArr8[i8] = new int[i9];
        }
        int length2 = qj0VarArr.length;
        int[] iArr9 = new int[length2];
        for (int i10 = 0; i10 < length2; i10++) {
            iArr9[i10] = qj0VarArr[i10].H();
        }
        int i11 = 0;
        while (i11 < smcVar.a) {
            rmc a = smcVar.a(i11);
            if (a.c == 5) {
                b = b3;
            } else {
                b = 0;
            }
            int length3 = qj0VarArr.length;
            byte b4 = b3;
            int i12 = 0;
            int i13 = 0;
            while (i13 < qj0VarArr.length) {
                qj0 qj0Var = qj0VarArr[i13];
                smc smcVar2 = smcVar;
                int[] iArr10 = iArr7;
                byte b5 = b3;
                int i14 = 0;
                for (int i15 = 0; i15 < a.a; i15++) {
                    i14 = Math.max(i14, qj0Var.G(a.d[i15]) & 7);
                }
                if (iArr10[i13] == 0) {
                    b2 = b5;
                } else {
                    b2 = 0;
                }
                if (i14 > i12 || (i14 == i12 && b != 0 && b4 == 0 && b2 != 0)) {
                    i12 = i14;
                    b4 = b2;
                    length3 = i13;
                }
                i13++;
                smcVar = smcVar2;
                iArr7 = iArr10;
                b3 = b5;
            }
            smc smcVar3 = smcVar;
            int[] iArr11 = iArr7;
            byte b6 = b3;
            if (length3 == qj0VarArr.length) {
                iArr6 = new int[a.a];
            } else {
                qj0 qj0Var2 = qj0VarArr[length3];
                int[] iArr12 = new int[a.a];
                for (int i16 = 0; i16 < a.a; i16++) {
                    iArr12[i16] = qj0Var2.G(a.d[i16]);
                }
                iArr6 = iArr12;
            }
            int i17 = iArr11[length3];
            rmcVarArr[length3][i17] = a;
            iArr8[length3][i17] = iArr6;
            iArr11[length3] = i17 + 1;
            i11++;
            smcVar = smcVar3;
            iArr7 = iArr11;
            b3 = b6;
        }
        int[] iArr13 = iArr7;
        byte b7 = b3;
        smc[] smcVarArr2 = new smc[qj0VarArr.length];
        String[] strArr = new String[qj0VarArr.length];
        int[] iArr14 = new int[qj0VarArr.length];
        for (int i18 = 0; i18 < qj0VarArr.length; i18++) {
            int i19 = iArr13[i18];
            smcVarArr2[i18] = new smc((rmc[]) ayc.Z(i19, rmcVarArr[i18]));
            iArr8[i18] = (int[][]) ayc.Z(i19, iArr8[i18]);
            strArr[i18] = qj0VarArr[i18].i();
            iArr14[i18] = qj0VarArr[i18].b;
        }
        int[] iArr15 = iArr14;
        y35 y35Var = new y35(iArr15, smcVarArr2, iArr9, iArr8, new smc((rmc[]) ayc.Z(iArr13[qj0VarArr.length], rmcVarArr[qj0VarArr.length])));
        kj3Var.h = Thread.currentThread();
        Boolean bool = kj3Var.k;
        if (bool == null && (context2 = kj3Var.d) != null) {
            bool = Boolean.valueOf(ayc.T(context2));
            kj3Var.k = bool;
        }
        if (kj3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && kj3Var.i == null) {
            kj3Var.i = new x7b(kj3Var.d, new kg3(kj3Var, b7), bool);
        }
        int i20 = y35Var.a;
        me4[] me4VarArr2 = new me4[i20];
        kj3.c(y35Var, kj3Var.g, me4VarArr2);
        kj3.a(y35Var, kj3Var.g, me4VarArr2);
        kj3.b(y35Var, kj3Var.g, me4VarArr2);
        fj3 fj3Var3 = kj3Var.g;
        Context context3 = kj3Var.d;
        int i21 = y35Var.a;
        Pair e = kj3.e(me4VarArr2, 1);
        if (e == null) {
            int i22 = 0;
            while (true) {
                if (i22 < i21) {
                    if (2 == iArr15[i22] && smcVarArr2[i22].a > 0) {
                        z8 = true;
                        break;
                    }
                    i22++;
                } else {
                    z8 = false;
                    break;
                }
            }
            i = i21;
            fj3Var = fj3Var3;
            i2 = 2;
            iArr = iArr9;
            context = context3;
            e = kj3.l(1, y35Var, iArr8, new vh(kj3Var, fj3Var, z8, iArr, (byte) 3), new d53((byte) 7));
            if (e != null) {
                me4VarArr2[((Integer) e.second).intValue()] = (me4) e.first;
            }
        } else {
            i = i21;
            fj3Var = fj3Var3;
            i2 = 2;
            iArr = iArr9;
            context = context3;
        }
        if (e == null) {
            str = null;
        } else {
            me4 me4Var = (me4) e.first;
            str = me4Var.a.d[me4Var.b[0]].d;
        }
        Pair e2 = kj3.e(me4VarArr2, i2);
        Pair e3 = kj3.e(me4VarArr2, 4);
        if (e2 == null && e3 == null) {
            if (fj3Var.w.a == i2) {
                int i23 = i;
                fj3Var2 = fj3Var;
                i3 = i23;
                me4VarArr = me4VarArr2;
                str2 = str;
                l2 = null;
            } else {
                if (fj3Var.k && context != null) {
                    point = ayc.A(context);
                } else {
                    point = null;
                }
                me4VarArr = me4VarArr2;
                int i24 = i;
                fj3Var2 = fj3Var;
                i3 = i24;
                str2 = str;
                l2 = kj3.l(i2, y35Var, iArr8, new ov(fj3Var2, str, iArr, point, (byte) 11), new d53((byte) 6));
            }
            if ((!fj3Var2.E && l2 != null) || fj3Var2.w.a == i2) {
                l3 = null;
            } else {
                l3 = kj3.l(4, y35Var, iArr8, new aj3(fj3Var2), new d53((byte) 5));
            }
            if (l3 != null) {
                me4VarArr[((Integer) l3.second).intValue()] = (me4) l3.first;
            } else if (l2 != null) {
                me4VarArr[((Integer) l2.second).intValue()] = (me4) l2.first;
            }
        } else {
            int i25 = i;
            fj3Var2 = fj3Var;
            i3 = i25;
            me4VarArr = me4VarArr2;
            str2 = str;
        }
        if (kj3.e(me4VarArr, 3) == null) {
            if (fj3Var2.w.a == 2) {
                l = null;
            } else {
                if (fj3Var2.B && context != null && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled() && (locale = captioningManager.getLocale()) != null) {
                    String str4 = ayc.a;
                    str3 = locale.toLanguageTag();
                } else {
                    str3 = null;
                }
                l = kj3.l(3, y35Var, iArr8, new ez2(fj3Var2, str2, str3, (byte) 5), new d53((byte) 8));
            }
            if (l != null) {
                me4VarArr[((Integer) l.second).intValue()] = (me4) l.first;
            }
        }
        int b8 = dg9.b(0, 0, 0, 0);
        if (fj3Var2.w.a == 2) {
            iArr2 = iArr15;
            smcVarArr = smcVarArr2;
            iArr3 = iArr8;
        } else {
            int i26 = n16.c;
            ?? u06Var = new u06(4);
            int i27 = 0;
            while (i27 < i20) {
                me4 me4Var2 = me4VarArr[i27];
                if (me4Var2 != null) {
                    rmc rmcVar = me4Var2.a;
                    if (!fj3Var2.E0.get(i27)) {
                        i5 = i27;
                        if (!fj3Var2.I.contains(Integer.valueOf(rmcVar.c))) {
                            u06Var.f(rmcVar.b);
                            int i28 = 0;
                            while (true) {
                                int[] iArr16 = me4Var2.b;
                                iArr4 = iArr15;
                                if (i28 < iArr16.length) {
                                    String str5 = rmcVar.d[iArr16[i28]].n;
                                    if (str5 != null) {
                                        u06Var.c(str5);
                                    }
                                    i28++;
                                    iArr15 = iArr4;
                                }
                            }
                            i27 = i5 + 1;
                            iArr15 = iArr4;
                        }
                        iArr4 = iArr15;
                        i27 = i5 + 1;
                        iArr15 = iArr4;
                    }
                }
                i5 = i27;
                iArr4 = iArr15;
                i27 = i5 + 1;
                iArr15 = iArr4;
            }
            iArr2 = iArr15;
            n16 h = u06Var.h();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int i29 = 0;
            while (i29 < i3) {
                if (iArr2[i29] != 5) {
                    i4 = i29;
                } else {
                    smc smcVar4 = smcVarArr2[i29];
                    i4 = i29;
                    int i30 = 0;
                    while (i30 < smcVar4.a) {
                        rmc a2 = smcVar4.a(i30);
                        arrayList.add(a2);
                        smc[] smcVarArr3 = smcVarArr2;
                        int[] iArr17 = (int[]) iArr8[i4][i30].clone();
                        smc smcVar5 = smcVar4;
                        int[][][] iArr18 = iArr8;
                        for (int i31 = 0; i31 < iArr17.length; i31++) {
                            String str6 = a2.d[i31].n;
                            if (str6 != null && !h.contains(str6)) {
                                iArr17[i31] = b8;
                            }
                        }
                        arrayList2.add(iArr17);
                        i30++;
                        smcVar4 = smcVar5;
                        smcVarArr2 = smcVarArr3;
                        iArr8 = iArr18;
                    }
                }
                i29 = i4 + 1;
                smcVarArr2 = smcVarArr2;
                iArr8 = iArr8;
            }
            smcVarArr = smcVarArr2;
            iArr3 = iArr8;
            int size = arrayList.size();
            rmc[] rmcVarArr2 = new rmc[size];
            if (arrayList.size() == size) {
                z2 = true;
            } else {
                z2 = false;
            }
            alf.q(z2);
            arrayList.toArray(rmcVarArr2);
            smc smcVar6 = new smc(rmcVarArr2);
            int size2 = arrayList2.size();
            int[][] iArr19 = new int[size2];
            if (arrayList2.size() == size2) {
                z3 = true;
            } else {
                z3 = false;
            }
            alf.q(z3);
            arrayList2.toArray(iArr19);
            for (int i32 = 0; i32 < i3; i32++) {
                if (iArr2[i32] == 5) {
                    me4 k = kj3.k(smcVar6, iArr19, fj3Var2);
                    me4VarArr[i32] = k;
                    if (k == null) {
                        break;
                    }
                    Arrays.fill(iArr19[smcVar6.b(k.a)], b8);
                }
            }
        }
        for (int i33 = 0; i33 < i3; i33++) {
            int i34 = iArr2[i33];
            if (i34 != 2 && i34 != 1 && i34 != 3 && i34 != 4 && i34 != 5 && me4VarArr[i33] == null) {
                me4VarArr[i33] = kj3.k(smcVarArr[i33], iArr3[i33], fj3Var2);
            }
        }
        kj3.c(y35Var, kj3Var.g, me4VarArr);
        kj3.a(y35Var, kj3Var.g, me4VarArr);
        kj3.b(y35Var, kj3Var.g, me4VarArr);
        o7g o7gVar = kj3Var.e;
        yf3 yf3Var = kj3Var.b;
        yf3Var.getClass();
        o7gVar.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (me4 me4Var3 : me4VarArr) {
            if (me4Var3 != null && me4Var3.b.length > 1) {
                z06 p = b16.p();
                p.c(new pa(0L, 0L));
                arrayList3.add(p);
            } else {
                arrayList3.add(null);
            }
        }
        int length4 = me4VarArr.length;
        long[][] jArr2 = new long[length4];
        for (int i35 = 0; i35 < me4VarArr.length; i35++) {
            me4 me4Var4 = me4VarArr[i35];
            if (me4Var4 == null) {
                jArr2[i35] = new long[0];
            } else {
                int[] iArr20 = me4Var4.b;
                jArr2[i35] = new long[iArr20.length];
                for (int i36 = 0; i36 < iArr20.length; i36++) {
                    long j2 = me4Var4.a.d[iArr20[i36]].k;
                    long[] jArr3 = jArr2[i35];
                    if (j2 == -1) {
                        j2 = 0;
                    }
                    jArr3[i36] = j2;
                }
                Arrays.sort(jArr2[i35]);
            }
        }
        int[] iArr21 = new int[length4];
        long[] jArr4 = new long[length4];
        for (int i37 = 0; i37 < length4; i37++) {
            long[] jArr5 = jArr2[i37];
            if (jArr5.length == 0) {
                j = 0;
            } else {
                j = jArr5[0];
            }
            jArr4[i37] = j;
        }
        qa.v(arrayList3, jArr4);
        ime.b(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(uy7.b);
        ?? obj = new Object();
        ime.b(2, "expectedValuesPerKey");
        ?? z2Var = new z2(treeMap);
        z2Var.h = obj;
        int i38 = 0;
        while (i38 < length4) {
            long[] jArr6 = jArr2[i38];
            if (jArr6.length <= 1) {
                i7 = length4;
                iArr5 = iArr21;
                jArr = jArr2;
            } else {
                int length5 = jArr6.length;
                double[] dArr = new double[length5];
                i7 = length4;
                int i39 = 0;
                while (true) {
                    long[] jArr7 = jArr2[i38];
                    iArr5 = iArr21;
                    double d2 = 0.0d;
                    jArr = jArr2;
                    if (i39 >= jArr7.length) {
                        break;
                    }
                    long j3 = jArr7[i39];
                    if (j3 != -1) {
                        d2 = Math.log(j3);
                    }
                    dArr[i39] = d2;
                    i39++;
                    iArr21 = iArr5;
                    jArr2 = jArr;
                }
                int i40 = length5 - 1;
                double d3 = dArr[i40] - dArr[0];
                int i41 = 0;
                while (i41 < i40) {
                    double d4 = dArr[i41];
                    i41++;
                    double d5 = (d4 + dArr[i41]) * 0.5d;
                    if (d3 == 0.0d) {
                        d = 1.0d;
                    } else {
                        d = (d5 - dArr[0]) / d3;
                    }
                    z2Var.n(Double.valueOf(d), Integer.valueOf(i38));
                    d3 = d3;
                }
            }
            i38++;
            length4 = i7;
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
        b16 q = b16.q(collection);
        for (int i42 = 0; i42 < q.size(); i42++) {
            int intValue = ((Integer) q.get(i42)).intValue();
            int i43 = iArr22[intValue] + 1;
            iArr22[intValue] = i43;
            jArr4[intValue] = jArr8[intValue][i43];
            qa.v(arrayList3, jArr4);
        }
        for (int i44 = 0; i44 < me4VarArr.length; i44++) {
            if (arrayList3.get(i44) != null) {
                jArr4[i44] = jArr4[i44] << 1;
            }
        }
        qa.v(arrayList3, jArr4);
        z06 p2 = b16.p();
        for (int i45 = 0; i45 < arrayList3.size(); i45++) {
            z06 z06Var = (z06) arrayList3.get(i45);
            if (z06Var == null) {
                g = zq9.e;
            } else {
                g = z06Var.g();
            }
            p2.c(g);
        }
        zq9 g2 = p2.g();
        ne4[] ne4VarArr2 = new ne4[me4VarArr.length];
        for (int i46 = 0; i46 < me4VarArr.length; i46++) {
            me4 me4Var5 = me4VarArr[i46];
            if (me4Var5 != null) {
                int[] iArr23 = me4Var5.b;
                if (iArr23.length != 0) {
                    int length6 = iArr23.length;
                    rmc rmcVar2 = me4Var5.a;
                    if (length6 == 1) {
                        qaVar = new rj0(0, rmcVar2, new int[]{iArr23[0]});
                    } else {
                        qaVar = new qa(rmcVar2, iArr23, yf3Var, (b16) g2.get(i46));
                    }
                    ne4VarArr2[i46] = qaVar;
                }
            }
        }
        gs9[] gs9VarArr = new gs9[i20];
        for (int i47 = 0; i47 < i20; i47++) {
            int i48 = ((int[]) y35Var.b)[i47];
            if (!kj3Var.g.E0.get(i47) && !kj3Var.g.I.contains(Integer.valueOf(i48)) && (((int[]) y35Var.b)[i47] == -2 || ne4VarArr2[i47] != null)) {
                gs9Var = gs9.c;
            } else {
                gs9Var = null;
            }
            gs9VarArr[i47] = gs9Var;
        }
        kj3Var.g.getClass();
        fj3 fj3Var4 = kj3Var.g;
        if (fj3Var4.w.a != 0) {
            int i49 = 0;
            int i50 = 0;
            int i51 = -1;
            while (true) {
                if (i49 < y35Var.a) {
                    int i52 = ((int[]) y35Var.b)[i49];
                    ne4 ne4Var = ne4VarArr2[i49];
                    if (i52 != 1) {
                        if (ne4Var != null) {
                            break;
                        }
                    } else if (ne4Var != null && ne4Var.length() == 1) {
                        if (kj3.j(fj3Var4, iArr3[i49][((smc[]) y35Var.c)[i49].b(ne4Var.c())][ne4Var.j(0)], ne4Var.n())) {
                            i50++;
                            i51 = i49;
                        }
                    }
                    i49++;
                } else if (i50 == 1) {
                    if (fj3Var4.w.b) {
                        i6 = 1;
                    } else {
                        i6 = 2;
                    }
                    gs9 gs9Var2 = gs9VarArr[i51];
                    if (gs9Var2 != null && gs9Var2.b) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    gs9VarArr[i51] = new gs9(i6, z7);
                }
            }
        }
        Pair create = Pair.create(gs9VarArr, ne4VarArr2);
        ne4[] ne4VarArr3 = (ne4[]) create.second;
        int length7 = ne4VarArr3.length;
        List[] listArr = new List[length7];
        for (int i53 = 0; i53 < ne4VarArr3.length; i53++) {
            ne4 ne4Var2 = ne4VarArr3[i53];
            if (ne4Var2 != null) {
                zq9Var = b16.u(ne4Var2);
            } else {
                bw4 bw4Var = b16.b;
                zq9Var = zq9.e;
            }
            listArr[i53] = zq9Var;
        }
        ?? u06Var2 = new u06(4);
        int i54 = 0;
        while (true) {
            int i55 = y35Var.a;
            smc[] smcVarArr4 = (smc[]) y35Var.c;
            if (i54 >= i55) {
                break;
            }
            smc smcVar7 = smcVarArr4[i54];
            int i56 = 0;
            while (i56 < smcVar7.a) {
                rmc a3 = smcVar7.a(i56);
                int i57 = smcVarArr4[i54].a(i56).a;
                int[] iArr24 = new int[i57];
                int i58 = 0;
                int i59 = 0;
                while (i59 < i57) {
                    List[] listArr2 = listArr;
                    if ((((int[][][]) y35Var.e)[i54][i56][i59] & 7) == 4) {
                        iArr24[i58] = i59;
                        i58++;
                    }
                    i59++;
                    listArr = listArr2;
                }
                List[] listArr3 = listArr;
                int[] copyOf = Arrays.copyOf(iArr24, i58);
                int i60 = 16;
                int i61 = i54;
                String str7 = null;
                int i62 = 0;
                boolean z9 = false;
                int i63 = 0;
                while (i62 < copyOf.length) {
                    int[] iArr25 = copyOf;
                    String str8 = smcVarArr4[i61].a(i56).d[copyOf[i62]].t;
                    int i64 = i63 + 1;
                    if (i63 == 0) {
                        str7 = str8;
                    } else {
                        z9 |= !Objects.equals(str7, str8);
                    }
                    i60 = Math.min(i60, ((int[][][]) y35Var.e)[i61][i56][i62] & 24);
                    i62++;
                    i63 = i64;
                    copyOf = iArr25;
                }
                if (z9) {
                    i60 = Math.min(i60, ((int[]) y35Var.d)[i61]);
                }
                if (i60 != 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                int i65 = a3.a;
                int[] iArr26 = new int[i65];
                boolean[] zArr = new boolean[i65];
                int i66 = 0;
                while (i66 < a3.a) {
                    iArr26[i66] = ((int[][][]) y35Var.e)[i61][i56][i66] & 7;
                    int i67 = 0;
                    boolean z10 = false;
                    while (i67 < length7) {
                        List list = listArr3[i67];
                        int i68 = length7;
                        smc smcVar8 = smcVar7;
                        int i69 = 0;
                        while (true) {
                            if (i69 < list.size()) {
                                ne4 ne4Var3 = (ne4) list.get(i69);
                                int i70 = i69;
                                if (ne4Var3.c().equals(a3) && ne4Var3.u(i66) != -1) {
                                    z10 = true;
                                    break;
                                }
                                i69 = i70 + 1;
                            }
                        }
                        i67++;
                        length7 = i68;
                        smcVar7 = smcVar8;
                    }
                    zArr[i66] = z10;
                    i66++;
                    smcVar7 = smcVar7;
                }
                u06Var2.c(new bnc(a3, z6, iArr26, zArr));
                i56++;
                listArr = listArr3;
                i54 = i61;
                length7 = length7;
                smcVar7 = smcVar7;
            }
            i54++;
        }
        smc smcVar9 = (smc) y35Var.f;
        for (int i71 = 0; i71 < smcVar9.a; i71++) {
            rmc a4 = smcVar9.a(i71);
            int[] iArr27 = new int[a4.a];
            Arrays.fill(iArr27, 0);
            u06Var2.c(new bnc(a4, false, iArr27, new boolean[a4.a]));
        }
        dy6 dy6Var = new dy6((gs9[]) create.first, (ne4[]) create.second, new cnc(u06Var2.g()), y35Var);
        for (int i72 = 0; i72 < dy6Var.b; i72++) {
            boolean r = dy6Var.r(i72);
            ne4[] ne4VarArr4 = (ne4[]) dy6Var.d;
            if (r) {
                if (ne4VarArr4[i72] == null && this.j[i72].b != -2) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                alf.q(z5);
            } else {
                if (ne4VarArr4[i72] == null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                alf.q(z4);
            }
        }
        for (ne4 ne4Var4 : (ne4[]) dy6Var.d) {
            if (ne4Var4 != null) {
                ne4Var4.q(f);
                ne4Var4.h(z);
            }
        }
        return dy6Var;
    }
}
