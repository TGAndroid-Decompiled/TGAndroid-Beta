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
public final class v67 {
    public final uy6 a;
    public final Object b;
    public final caa[] c;
    public boolean d;
    public boolean e;
    public boolean f;
    public w67 g;
    public final boolean[] h;
    public final boolean[] i;
    public final qj0[] j;
    public final ij3 k;
    public final dd7 l;
    public v67 m;
    public ilc n;
    public rlc o;
    public long p;

    public v67(qj0[] qj0VarArr, long j, ij3 ij3Var, z63 z63Var, dd7 dd7Var, w67 w67Var, rlc rlcVar) {
        this.j = qj0VarArr;
        this.p = j;
        this.k = ij3Var;
        this.l = dd7Var;
        qc7 qc7Var = w67Var.a;
        Object obj = qc7Var.a;
        this.b = obj;
        this.g = w67Var;
        this.n = ilc.d;
        this.o = rlcVar;
        this.c = new caa[qj0VarArr.length];
        this.h = new boolean[qj0VarArr.length];
        this.i = new boolean[qj0VarArr.length];
        long j2 = w67Var.b;
        dd7Var.getClass();
        int i = sw8.n;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        qc7 a = qc7Var.a(pair.second);
        cd7 cd7Var = (cd7) dd7Var.e.get(obj2);
        cd7Var.getClass();
        dd7Var.h.add(cd7Var);
        bd7 bd7Var = (bd7) dd7Var.g.get(cd7Var);
        if (bd7Var != null) {
            bd7Var.a.f(bd7Var.b);
        }
        cd7Var.c.add(a);
        uy6 c = cd7Var.a.c(a, z63Var, j2);
        dd7Var.d.put(c, cd7Var);
        dd7Var.c();
        this.a = c;
    }

    public final long a(rlc rlcVar, long j, boolean z, boolean[] zArr) {
        boolean[] zArr2;
        qj0[] qj0VarArr;
        boolean[] zArr3;
        caa[] caaVarArr;
        boolean z2;
        le4[] le4VarArr = (le4[]) rlcVar.d;
        int i = 0;
        while (true) {
            int i2 = rlcVar.b;
            zArr2 = this.i;
            boolean z3 = true;
            if (i >= i2) {
                break;
            }
            if (z || !rlcVar.p(this.o, i)) {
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
            caaVarArr = this.c;
            if (i3 >= length) {
                break;
            }
            if (qj0VarArr[i3].b == -2) {
                caaVarArr[i3] = 0;
            }
            i3++;
            zArr2 = zArr3;
        }
        b();
        this.o = rlcVar;
        c();
        long d = this.a.d(le4VarArr, zArr3, caaVarArr, zArr, j);
        for (int i4 = 0; i4 < qj0VarArr.length; i4++) {
            if (qj0VarArr[i4].b == -2 && this.o.q(i4)) {
                caaVarArr[i4] = new Object();
            }
        }
        this.f = false;
        for (int i5 = 0; i5 < caaVarArr.length; i5++) {
            if (caaVarArr[i5] != 0) {
                tjf.q(rlcVar.q(i5));
                if (qj0VarArr[i5].b != -2) {
                    this.f = true;
                }
            } else {
                if (le4VarArr[i5] == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                tjf.q(z2);
            }
        }
        return d;
    }

    public final void b() {
        if (this.m == null) {
            int i = 0;
            while (true) {
                rlc rlcVar = this.o;
                if (i < rlcVar.b) {
                    boolean q = rlcVar.q(i);
                    le4 le4Var = ((le4[]) this.o.d)[i];
                    if (q && le4Var != null) {
                        le4Var.l();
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
                rlc rlcVar = this.o;
                if (i < rlcVar.b) {
                    boolean q = rlcVar.q(i);
                    le4 le4Var = ((le4[]) this.o.d)[i];
                    if (q && le4Var != null) {
                        le4Var.enable();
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

    public final void f(float f, lbc lbcVar, boolean z) {
        this.e = true;
        this.n = this.a.s();
        rlc j = j(f, lbcVar, z);
        w67 w67Var = this.g;
        long j2 = w67Var.b;
        long j3 = w67Var.e;
        if (j3 != -9223372036854775807L && j2 >= j3) {
            j2 = Math.max(0L, j3 - 1);
        }
        long a = a(j, j2, false, new boolean[this.j.length]);
        long j4 = this.p;
        w67 w67Var2 = this.g;
        this.p = (w67Var2.b - a) + j4;
        this.g = w67Var2.b(a, w67Var2.c);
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
        dd7 dd7Var = this.l;
        uy6 uy6Var = this.a;
        try {
            IdentityHashMap identityHashMap = dd7Var.d;
            cd7 cd7Var = (cd7) identityHashMap.remove(uy6Var);
            cd7Var.getClass();
            cd7Var.a.o(uy6Var);
            cd7Var.c.remove(uy6Var.a);
            if (!identityHashMap.isEmpty()) {
                dd7Var.c();
            }
            dd7Var.d(cd7Var);
        } catch (RuntimeException e) {
            b2e.e("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    public final rlc j(float f, lbc lbcVar, boolean z) {
        int i;
        int[] iArr;
        Context context;
        String str;
        dj3 dj3Var;
        ke4[] ke4VarArr;
        int i2;
        String str2;
        int i3;
        int[] iArr2;
        ilc[] ilcVarArr;
        int[][][] iArr3;
        boolean z2;
        boolean z3;
        int[] iArr4;
        int i4;
        le4[] le4VarArr;
        boolean z4;
        boolean z5;
        boolean z6;
        zp9 zp9Var;
        int i5;
        boolean z7;
        gr9 gr9Var;
        rj0 qaVar;
        zp9 g;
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
        ij3 ij3Var = this.k;
        qj0[] qj0VarArr = this.j;
        ilc ilcVar = this.n;
        ij3Var.getClass();
        int i10 = 1;
        int[] iArr7 = new int[qj0VarArr.length + 1];
        int length = qj0VarArr.length + 1;
        hlc[][] hlcVarArr = new hlc[length];
        int[][][] iArr8 = new int[qj0VarArr.length + 1][];
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = ilcVar.a;
            hlcVarArr[i11] = new hlc[i12];
            iArr8[i11] = new int[i12];
        }
        int length2 = qj0VarArr.length;
        int[] iArr9 = new int[length2];
        for (int i13 = 0; i13 < length2; i13++) {
            iArr9[i13] = qj0VarArr[i13].H();
        }
        int i14 = 0;
        while (i14 < ilcVar.a) {
            hlc a = ilcVar.a(i14);
            if (a.c == 5) {
                i8 = i10;
            } else {
                i8 = 0;
            }
            int length3 = qj0VarArr.length;
            int i15 = i10;
            int i16 = 0;
            int i17 = 0;
            while (i17 < qj0VarArr.length) {
                qj0 qj0Var = qj0VarArr[i17];
                ilc ilcVar2 = ilcVar;
                int[] iArr10 = iArr7;
                int i18 = i10;
                int i19 = 0;
                for (int i20 = 0; i20 < a.a; i20++) {
                    i19 = Math.max(i19, qj0Var.G(a.d[i20]) & 7);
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
                ilcVar = ilcVar2;
                iArr7 = iArr10;
                i10 = i18;
            }
            ilc ilcVar3 = ilcVar;
            int[] iArr11 = iArr7;
            int i21 = i10;
            if (length3 == qj0VarArr.length) {
                iArr6 = new int[a.a];
            } else {
                qj0 qj0Var2 = qj0VarArr[length3];
                int[] iArr12 = new int[a.a];
                for (int i22 = 0; i22 < a.a; i22++) {
                    iArr12[i22] = qj0Var2.G(a.d[i22]);
                }
                iArr6 = iArr12;
            }
            int i23 = iArr11[length3];
            hlcVarArr[length3][i23] = a;
            iArr8[length3][i23] = iArr6;
            iArr11[length3] = i23 + 1;
            i14++;
            ilcVar = ilcVar3;
            iArr7 = iArr11;
            i10 = i21;
        }
        int[] iArr13 = iArr7;
        int i24 = i10;
        char c = 7;
        ilc[] ilcVarArr2 = new ilc[qj0VarArr.length];
        String[] strArr = new String[qj0VarArr.length];
        int[] iArr14 = new int[qj0VarArr.length];
        for (int i25 = 0; i25 < qj0VarArr.length; i25++) {
            int i26 = iArr13[i25];
            ilcVarArr2[i25] = new ilc((hlc[]) swc.Z(i26, hlcVarArr[i25]));
            iArr8[i25] = (int[][]) swc.Z(i26, iArr8[i25]);
            strArr[i25] = qj0VarArr[i25].i();
            iArr14[i25] = qj0VarArr[i25].b;
        }
        int[] iArr15 = iArr14;
        w35 w35Var = new w35(iArr15, ilcVarArr2, iArr9, iArr8, new ilc((hlc[]) swc.Z(iArr13[qj0VarArr.length], hlcVarArr[qj0VarArr.length])));
        ij3Var.h = Thread.currentThread();
        Boolean bool = ij3Var.k;
        if (bool == null && (context2 = ij3Var.d) != null) {
            bool = Boolean.valueOf(swc.T(context2));
            ij3Var.k = bool;
        }
        if (ij3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && ij3Var.i == null) {
            ij3Var.i = new y6b(ij3Var.d, new hg3(ij3Var, (byte) 2), bool);
        }
        int i27 = w35Var.a;
        ke4[] ke4VarArr2 = new ke4[i27];
        ij3.c(w35Var, ij3Var.g, ke4VarArr2);
        ij3.a(w35Var, ij3Var.g, ke4VarArr2);
        ij3.b(w35Var, ij3Var.g, ke4VarArr2);
        dj3 dj3Var2 = ij3Var.g;
        Context context3 = ij3Var.d;
        int i28 = w35Var.a;
        Pair e = ij3.e(ke4VarArr2, i24);
        if (e == null) {
            int i29 = 0;
            while (true) {
                if (i29 < i28) {
                    if (2 == iArr15[i29] && ilcVarArr2[i29].a > 0) {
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
            Pair l4 = ij3.l(1, w35Var, iArr8, new vh(ij3Var, dj3Var2, z8, iArr, (byte) 3), new b53((byte) 7));
            if (l4 != null) {
                ke4VarArr2[((Integer) l4.second).intValue()] = (ke4) l4.first;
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
            ke4 ke4Var = (ke4) e.first;
            str = ke4Var.a.d[ke4Var.b[0]].d;
        }
        Pair e2 = ij3.e(ke4VarArr2, 2);
        Pair e3 = ij3.e(ke4VarArr2, 4);
        if (e2 == null && e3 == null) {
            if (dj3Var2.w.a == 2) {
                dj3Var = dj3Var2;
                ke4VarArr = ke4VarArr2;
                i2 = i27;
                str2 = str;
                l2 = null;
            } else {
                if (dj3Var2.k && context != null) {
                    point = swc.A(context);
                } else {
                    point = null;
                }
                i2 = i27;
                dj3Var = dj3Var2;
                ke4VarArr = ke4VarArr2;
                str2 = str;
                l2 = ij3.l(2, w35Var, iArr8, new ov(dj3Var, str, iArr, point, (byte) 11), new b53((byte) 6));
            }
            if ((!dj3Var.E && l2 != null) || dj3Var.w.a == 2) {
                l3 = null;
            } else {
                l3 = ij3.l(4, w35Var, iArr8, new yi3(dj3Var), new b53((byte) 5));
            }
            if (l3 != null) {
                ke4VarArr[((Integer) l3.second).intValue()] = (ke4) l3.first;
            } else if (l2 != null) {
                ke4VarArr[((Integer) l2.second).intValue()] = (ke4) l2.first;
            }
        } else {
            dj3Var = dj3Var2;
            ke4VarArr = ke4VarArr2;
            i2 = i27;
            str2 = str;
        }
        if (ij3.e(ke4VarArr, 3) == null) {
            if (dj3Var.w.a == 2) {
                l = null;
            } else {
                if (dj3Var.B && context != null && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled() && (locale = captioningManager.getLocale()) != null) {
                    String str4 = swc.a;
                    str3 = locale.toLanguageTag();
                } else {
                    str3 = null;
                }
                l = ij3.l(3, w35Var, iArr8, new cz2(dj3Var, str2, str3, (byte) 5), new b53((byte) 8));
            }
            if (l != null) {
                ke4VarArr[((Integer) l.second).intValue()] = (ke4) l.first;
            }
        }
        int b = hd9.b(0, 0, 0, 0);
        if (dj3Var.w.a == 2) {
            iArr2 = iArr15;
            ilcVarArr = ilcVarArr2;
            iArr3 = iArr8;
            i3 = i;
        } else {
            int i30 = j16.c;
            ?? q06Var = new q06(4);
            int i31 = 0;
            while (i31 < i2) {
                ke4 ke4Var2 = ke4VarArr[i31];
                if (ke4Var2 != null) {
                    hlc hlcVar = ke4Var2.a;
                    if (!dj3Var.E0.get(i31) && !dj3Var.I.contains(Integer.valueOf(hlcVar.c))) {
                        q06Var.f(hlcVar.b);
                        int i32 = 0;
                        while (true) {
                            int[] iArr16 = ke4Var2.b;
                            i4 = i31;
                            if (i32 < iArr16.length) {
                                String str5 = hlcVar.d[iArr16[i32]].n;
                                if (str5 != null) {
                                    q06Var.c(str5);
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
            j16 h = q06Var.h();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            i3 = i;
            int i33 = 0;
            while (i33 < i3) {
                int i34 = i33;
                if (iArr15[i33] != 5) {
                    iArr4 = iArr15;
                } else {
                    ilc ilcVar4 = ilcVarArr2[i34];
                    iArr4 = iArr15;
                    int i35 = 0;
                    while (i35 < ilcVar4.a) {
                        hlc a2 = ilcVar4.a(i35);
                        arrayList.add(a2);
                        ilc ilcVar5 = ilcVar4;
                        int[] iArr17 = (int[]) iArr8[i34][i35].clone();
                        ilc[] ilcVarArr3 = ilcVarArr2;
                        int[][][] iArr18 = iArr8;
                        for (int i36 = 0; i36 < iArr17.length; i36++) {
                            String str6 = a2.d[i36].n;
                            if (str6 != null && !h.contains(str6)) {
                                iArr17[i36] = b;
                            }
                        }
                        arrayList2.add(iArr17);
                        i35++;
                        ilcVarArr2 = ilcVarArr3;
                        ilcVar4 = ilcVar5;
                        iArr8 = iArr18;
                    }
                }
                i33 = i34 + 1;
                iArr15 = iArr4;
                ilcVarArr2 = ilcVarArr2;
                iArr8 = iArr8;
            }
            iArr2 = iArr15;
            ilcVarArr = ilcVarArr2;
            iArr3 = iArr8;
            int size = arrayList.size();
            hlc[] hlcVarArr2 = new hlc[size];
            if (arrayList.size() == size) {
                z2 = true;
            } else {
                z2 = false;
            }
            tjf.q(z2);
            arrayList.toArray(hlcVarArr2);
            ilc ilcVar6 = new ilc(hlcVarArr2);
            int size2 = arrayList2.size();
            int[][] iArr19 = new int[size2];
            if (arrayList2.size() == size2) {
                z3 = true;
            } else {
                z3 = false;
            }
            tjf.q(z3);
            arrayList2.toArray(iArr19);
            for (int i37 = 0; i37 < i3; i37++) {
                if (iArr2[i37] == 5) {
                    ke4 k = ij3.k(ilcVar6, iArr19, dj3Var);
                    ke4VarArr[i37] = k;
                    if (k == null) {
                        break;
                    }
                    Arrays.fill(iArr19[ilcVar6.b(k.a)], b);
                }
            }
        }
        for (int i38 = 0; i38 < i3; i38++) {
            int i39 = iArr2[i38];
            if (i39 != 2 && i39 != 1 && i39 != 3 && i39 != 4 && i39 != 5 && ke4VarArr[i38] == null) {
                ke4VarArr[i38] = ij3.k(ilcVarArr[i38], iArr3[i38], dj3Var);
            }
        }
        ij3.c(w35Var, ij3Var.g, ke4VarArr);
        ij3.a(w35Var, ij3Var.g, ke4VarArr);
        ij3.b(w35Var, ij3Var.g, ke4VarArr);
        f6g f6gVar = ij3Var.e;
        wf3 wf3Var = ij3Var.b;
        wf3Var.getClass();
        f6gVar.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (ke4 ke4Var3 : ke4VarArr) {
            if (ke4Var3 != null && ke4Var3.b.length > 1) {
                v06 p = x06.p();
                p.c(new pa(0L, 0L));
                arrayList3.add(p);
            } else {
                arrayList3.add(null);
            }
        }
        int length4 = ke4VarArr.length;
        long[][] jArr2 = new long[length4];
        for (int i40 = 0; i40 < ke4VarArr.length; i40++) {
            ke4 ke4Var4 = ke4VarArr[i40];
            if (ke4Var4 == null) {
                jArr2[i40] = new long[0];
            } else {
                int[] iArr20 = ke4Var4.b;
                jArr2[i40] = new long[iArr20.length];
                for (int i41 = 0; i41 < iArr20.length; i41++) {
                    long j2 = ke4Var4.a.d[iArr20[i41]].k;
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
        qa.v(arrayList3, jArr4);
        fle.b(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(gy7.b);
        ?? obj = new Object();
        fle.b(2, "expectedValuesPerKey");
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
        x06 q = x06.q(collection);
        for (int i47 = 0; i47 < q.size(); i47++) {
            int intValue = ((Integer) q.get(i47)).intValue();
            int i48 = iArr22[intValue] + 1;
            iArr22[intValue] = i48;
            jArr4[intValue] = jArr8[intValue][i48];
            qa.v(arrayList3, jArr4);
        }
        for (int i49 = 0; i49 < ke4VarArr.length; i49++) {
            if (arrayList3.get(i49) != null) {
                jArr4[i49] = jArr4[i49] << 1;
            }
        }
        qa.v(arrayList3, jArr4);
        v06 p2 = x06.p();
        for (int i50 = 0; i50 < arrayList3.size(); i50++) {
            v06 v06Var = (v06) arrayList3.get(i50);
            if (v06Var == null) {
                g = zp9.e;
            } else {
                g = v06Var.g();
            }
            p2.c(g);
        }
        zp9 g2 = p2.g();
        le4[] le4VarArr2 = new le4[ke4VarArr.length];
        for (int i51 = 0; i51 < ke4VarArr.length; i51++) {
            ke4 ke4Var5 = ke4VarArr[i51];
            if (ke4Var5 != null) {
                int[] iArr23 = ke4Var5.b;
                if (iArr23.length != 0) {
                    int length6 = iArr23.length;
                    hlc hlcVar2 = ke4Var5.a;
                    if (length6 == 1) {
                        qaVar = new rj0(0, hlcVar2, new int[]{iArr23[0]});
                    } else {
                        qaVar = new qa(hlcVar2, iArr23, wf3Var, (x06) g2.get(i51));
                    }
                    le4VarArr2[i51] = qaVar;
                }
            }
        }
        gr9[] gr9VarArr = new gr9[i2];
        for (int i52 = 0; i52 < i2; i52++) {
            int i53 = ((int[]) w35Var.b)[i52];
            if (!ij3Var.g.E0.get(i52) && !ij3Var.g.I.contains(Integer.valueOf(i53)) && (((int[]) w35Var.b)[i52] == -2 || le4VarArr2[i52] != null)) {
                gr9Var = gr9.c;
            } else {
                gr9Var = null;
            }
            gr9VarArr[i52] = gr9Var;
        }
        ij3Var.g.getClass();
        dj3 dj3Var3 = ij3Var.g;
        if (dj3Var3.w.a != 0) {
            int i54 = 0;
            int i55 = 0;
            int i56 = -1;
            while (true) {
                if (i54 < w35Var.a) {
                    int i57 = ((int[]) w35Var.b)[i54];
                    le4 le4Var = le4VarArr2[i54];
                    if (i57 != 1) {
                        if (le4Var != null) {
                            break;
                        }
                    } else if (le4Var != null && le4Var.length() == 1) {
                        if (ij3.j(dj3Var3, iArr3[i54][((ilc[]) w35Var.c)[i54].b(le4Var.c())][le4Var.j(0)], le4Var.n())) {
                            i55++;
                            i56 = i54;
                        }
                    }
                    i54++;
                } else if (i55 == 1) {
                    if (dj3Var3.w.b) {
                        i5 = 1;
                    } else {
                        i5 = 2;
                    }
                    gr9 gr9Var2 = gr9VarArr[i56];
                    if (gr9Var2 != null && gr9Var2.b) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    gr9VarArr[i56] = new gr9(i5, z7);
                }
            }
        }
        Pair create = Pair.create(gr9VarArr, le4VarArr2);
        le4[] le4VarArr3 = (le4[]) create.second;
        int length7 = le4VarArr3.length;
        List[] listArr = new List[length7];
        for (int i58 = 0; i58 < le4VarArr3.length; i58++) {
            le4 le4Var2 = le4VarArr3[i58];
            if (le4Var2 != null) {
                zp9Var = x06.u(le4Var2);
            } else {
                zv4 zv4Var = x06.b;
                zp9Var = zp9.e;
            }
            listArr[i58] = zp9Var;
        }
        ?? q06Var2 = new q06(4);
        int i59 = 0;
        while (true) {
            int i60 = w35Var.a;
            ilc[] ilcVarArr4 = (ilc[]) w35Var.c;
            if (i59 >= i60) {
                break;
            }
            ilc ilcVar7 = ilcVarArr4[i59];
            int i61 = 0;
            while (i61 < ilcVar7.a) {
                hlc a3 = ilcVar7.a(i61);
                int i62 = ilcVarArr4[i59].a(i61).a;
                int[] iArr24 = new int[i62];
                int i63 = 0;
                int i64 = 0;
                while (i64 < i62) {
                    List[] listArr2 = listArr;
                    if ((((int[][][]) w35Var.e)[i59][i61][i64] & 7) == 4) {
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
                    String str8 = ilcVarArr4[i66].a(i61).d[copyOf[i67]].t;
                    int i69 = i68 + 1;
                    if (i68 == 0) {
                        str7 = str8;
                    } else {
                        z9 |= !Objects.equals(str7, str8);
                    }
                    i65 = Math.min(i65, ((int[][][]) w35Var.e)[i66][i61][i67] & 24);
                    i67++;
                    i68 = i69;
                    copyOf = iArr25;
                }
                if (z9) {
                    i65 = Math.min(i65, ((int[]) w35Var.d)[i66]);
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
                    iArr26[i71] = ((int[][][]) w35Var.e)[i66][i61][i71] & 7;
                    int i72 = 0;
                    boolean z10 = false;
                    while (i72 < length7) {
                        List list = listArr3[i72];
                        int i73 = length7;
                        ilc ilcVar8 = ilcVar7;
                        int i74 = 0;
                        while (true) {
                            if (i74 < list.size()) {
                                le4 le4Var3 = (le4) list.get(i74);
                                int i75 = i74;
                                if (le4Var3.c().equals(a3) && le4Var3.u(i71) != -1) {
                                    z10 = true;
                                    break;
                                }
                                i74 = i75 + 1;
                            }
                        }
                        i72++;
                        length7 = i73;
                        ilcVar7 = ilcVar8;
                    }
                    zArr[i71] = z10;
                    i71++;
                    ilcVar7 = ilcVar7;
                }
                q06Var2.c(new slc(a3, z6, iArr26, zArr));
                i61++;
                listArr = listArr3;
                i59 = i66;
                length7 = length7;
                ilcVar7 = ilcVar7;
            }
            i59++;
        }
        ilc ilcVar9 = (ilc) w35Var.f;
        for (int i76 = 0; i76 < ilcVar9.a; i76++) {
            hlc a4 = ilcVar9.a(i76);
            int[] iArr27 = new int[a4.a];
            Arrays.fill(iArr27, 0);
            q06Var2.c(new slc(a4, false, iArr27, new boolean[a4.a]));
        }
        rlc rlcVar = new rlc((gr9[]) create.first, (le4[]) create.second, new tlc(q06Var2.g()), w35Var);
        for (int i77 = 0; i77 < rlcVar.b; i77++) {
            boolean q2 = rlcVar.q(i77);
            le4[] le4VarArr4 = (le4[]) rlcVar.d;
            if (q2) {
                if (le4VarArr4[i77] == null && this.j[i77].b != -2) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                tjf.q(z5);
            } else {
                if (le4VarArr4[i77] == null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                tjf.q(z4);
            }
        }
        for (le4 le4Var4 : (le4[]) rlcVar.d) {
            if (le4Var4 != null) {
                le4Var4.q(f);
                le4Var4.h(z);
            }
        }
        return rlcVar;
    }
}
