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
public final class cv6 {
    public final om6 a;
    public final Object b;
    public final jv9[] c;
    public boolean d;
    public boolean e;
    public boolean f;
    public dv6 g;
    public final boolean[] h;
    public final boolean[] i;
    public final vg0[] j;
    public final ud3 k;
    public final m17 l;
    public cv6 m;
    public l4c n;
    public u4c o;
    public long p;

    public cv6(vg0[] vg0VarArr, long j, ud3 ud3Var, vy6 vy6Var, m17 m17Var, dv6 dv6Var, u4c u4cVar) {
        this.j = vg0VarArr;
        this.p = j;
        this.k = ud3Var;
        this.l = m17Var;
        z07 z07Var = dv6Var.a;
        Object obj = z07Var.a;
        this.b = obj;
        this.g = dv6Var;
        this.n = l4c.d;
        this.o = u4cVar;
        this.c = new jv9[vg0VarArr.length];
        this.h = new boolean[vg0VarArr.length];
        this.i = new boolean[vg0VarArr.length];
        long j2 = dv6Var.b;
        m17Var.getClass();
        int i = ti8.n;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        z07 a = z07Var.a(pair.second);
        l17 l17Var = (l17) m17Var.e.get(obj2);
        l17Var.getClass();
        m17Var.h.add(l17Var);
        k17 k17Var = (k17) m17Var.g.get(l17Var);
        if (k17Var != null) {
            k17Var.a.f(k17Var.b);
        }
        l17Var.c.add(a);
        om6 c = l17Var.a.c(a, vy6Var, j2);
        m17Var.d.put(c, l17Var);
        m17Var.c();
        this.a = c;
    }

    public final long a(u4c u4cVar, long j, boolean z, boolean[] zArr) {
        boolean[] zArr2;
        vg0[] vg0VarArr;
        boolean[] zArr3;
        jv9[] jv9VarArr;
        boolean z2;
        n74[] n74VarArr = (n74[]) u4cVar.d;
        int i = 0;
        while (true) {
            int i2 = u4cVar.b;
            zArr2 = this.i;
            boolean z3 = true;
            if (i >= i2) {
                break;
            }
            if (z || !u4cVar.p(this.o, i)) {
                z3 = false;
            }
            zArr2[i] = z3;
            i++;
        }
        int i3 = 0;
        while (true) {
            vg0VarArr = this.j;
            int length = vg0VarArr.length;
            zArr3 = zArr2;
            jv9VarArr = this.c;
            if (i3 >= length) {
                break;
            }
            if (vg0VarArr[i3].b == -2) {
                jv9VarArr[i3] = 0;
            }
            i3++;
            zArr2 = zArr3;
        }
        b();
        this.o = u4cVar;
        c();
        long c = this.a.c(n74VarArr, zArr3, jv9VarArr, zArr, j);
        for (int i4 = 0; i4 < vg0VarArr.length; i4++) {
            if (vg0VarArr[i4].b == -2 && this.o.q(i4)) {
                jv9VarArr[i4] = new Object();
            }
        }
        this.f = false;
        for (int i5 = 0; i5 < jv9VarArr.length; i5++) {
            if (jv9VarArr[i5] != 0) {
                yye.p(u4cVar.q(i5));
                if (vg0VarArr[i5].b != -2) {
                    this.f = true;
                }
            } else {
                if (n74VarArr[i5] == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                yye.p(z2);
            }
        }
        return c;
    }

    public final void b() {
        if (this.m == null) {
            int i = 0;
            while (true) {
                u4c u4cVar = this.o;
                if (i < u4cVar.b) {
                    boolean q = u4cVar.q(i);
                    n74 n74Var = ((n74[]) this.o.d)[i];
                    if (q && n74Var != null) {
                        n74Var.l();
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
                u4c u4cVar = this.o;
                if (i < u4cVar.b) {
                    boolean q = u4cVar.q(i);
                    n74 n74Var = ((n74[]) this.o.d)[i];
                    if (q && n74Var != null) {
                        n74Var.enable();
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

    public final void f(float f, qub qubVar, boolean z) {
        this.e = true;
        this.n = this.a.r();
        u4c j = j(f, qubVar, z);
        dv6 dv6Var = this.g;
        long j2 = dv6Var.b;
        long j3 = dv6Var.e;
        if (j3 != -9223372036854775807L && j2 >= j3) {
            j2 = Math.max(0L, j3 - 1);
        }
        long a = a(j, j2, false, new boolean[this.j.length]);
        long j4 = this.p;
        dv6 dv6Var2 = this.g;
        this.p = (dv6Var2.b - a) + j4;
        this.g = dv6Var2.b(a, dv6Var2.c);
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
        m17 m17Var = this.l;
        om6 om6Var = this.a;
        try {
            IdentityHashMap identityHashMap = m17Var.d;
            l17 l17Var = (l17) identityHashMap.remove(om6Var);
            l17Var.getClass();
            l17Var.a.o(om6Var);
            l17Var.c.remove(om6Var.a);
            if (!identityHashMap.isEmpty()) {
                m17Var.c();
            }
            m17Var.d(l17Var);
        } catch (RuntimeException e) {
            bid.d("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    public final u4c j(float f, qub qubVar, boolean z) {
        int i;
        pd3 pd3Var;
        int i2;
        boolean z2;
        int[] iArr;
        Context context;
        String str;
        pd3 pd3Var2;
        int i3;
        m74[] m74VarArr;
        String str2;
        int[] iArr2;
        l4c[] l4cVarArr;
        int[][][] iArr3;
        int i4;
        int i5;
        int[] iArr4;
        ua3 ua3Var;
        rb9 f2;
        rb9 f3;
        n74[] n74VarArr;
        rb9 rb9Var;
        wg0 maVar;
        int i6;
        int[] iArr5;
        long[][] jArr;
        String str3;
        Pair l;
        CaptioningManager captioningManager;
        Locale locale;
        Pair l2;
        int i7;
        boolean z3;
        Context context2;
        int[] iArr6;
        ud3 ud3Var = this.k;
        vg0[] vg0VarArr = this.j;
        l4c l4cVar = this.n;
        ud3Var.getClass();
        int i8 = 1;
        int[] iArr7 = new int[vg0VarArr.length + 1];
        int length = vg0VarArr.length + 1;
        k4c[][] k4cVarArr = new k4c[length];
        int[][][] iArr8 = new int[vg0VarArr.length + 1][];
        for (int i9 = 0; i9 < length; i9++) {
            int i10 = l4cVar.a;
            k4cVarArr[i9] = new k4c[i10];
            iArr8[i9] = new int[i10];
        }
        int length2 = vg0VarArr.length;
        int[] iArr9 = new int[length2];
        for (int i11 = 0; i11 < length2; i11++) {
            iArr9[i11] = vg0VarArr[i11].H();
        }
        int i12 = 0;
        while (i12 < l4cVar.a) {
            k4c a = l4cVar.a(i12);
            int i13 = a.c == 5 ? i8 : 0;
            int length3 = vg0VarArr.length;
            int i14 = i8;
            int i15 = 0;
            int i16 = 0;
            while (i16 < vg0VarArr.length) {
                vg0 vg0Var = vg0VarArr[i16];
                l4c l4cVar2 = l4cVar;
                int[] iArr10 = iArr7;
                int i17 = i8;
                int i18 = 0;
                for (int i19 = 0; i19 < a.a; i19++) {
                    i18 = Math.max(i18, vg0Var.G(a.d[i19]) & 7);
                }
                int i20 = iArr10[i16] == 0 ? i17 : 0;
                if (i18 > i15 || (i18 == i15 && i13 != 0 && i14 == 0 && i20 != 0)) {
                    i15 = i18;
                    i14 = i20;
                    length3 = i16;
                }
                i16++;
                l4cVar = l4cVar2;
                iArr7 = iArr10;
                i8 = i17;
            }
            l4c l4cVar3 = l4cVar;
            int[] iArr11 = iArr7;
            int i21 = i8;
            if (length3 == vg0VarArr.length) {
                iArr6 = new int[a.a];
            } else {
                vg0 vg0Var2 = vg0VarArr[length3];
                int[] iArr12 = new int[a.a];
                for (int i22 = 0; i22 < a.a; i22++) {
                    iArr12[i22] = vg0Var2.G(a.d[i22]);
                }
                iArr6 = iArr12;
            }
            int i23 = iArr11[length3];
            k4cVarArr[length3][i23] = a;
            iArr8[length3][i23] = iArr6;
            iArr11[length3] = i23 + 1;
            i12++;
            l4cVar = l4cVar3;
            iArr7 = iArr11;
            i8 = i21;
        }
        int[] iArr13 = iArr7;
        int i24 = i8;
        l4c[] l4cVarArr2 = new l4c[vg0VarArr.length];
        String[] strArr = new String[vg0VarArr.length];
        int[] iArr14 = new int[vg0VarArr.length];
        for (int i25 = 0; i25 < vg0VarArr.length; i25++) {
            int i26 = iArr13[i25];
            l4cVarArr2[i25] = new l4c((k4c[]) xec.V(i26, k4cVarArr[i25]));
            iArr8[i25] = (int[][]) xec.V(i26, iArr8[i25]);
            strArr[i25] = vg0VarArr[i25].l();
            iArr14[i25] = vg0VarArr[i25].b;
        }
        int[] iArr15 = iArr14;
        ko koVar = new ko(iArr15, l4cVarArr2, iArr9, iArr8, new l4c((k4c[]) xec.V(iArr13[vg0VarArr.length], k4cVarArr[vg0VarArr.length])));
        ud3Var.h = Thread.currentThread();
        Boolean bool = ud3Var.k;
        if (bool == null && (context2 = ud3Var.d) != null) {
            bool = Boolean.valueOf(xec.Q(context2));
            ud3Var.k = bool;
        }
        if (ud3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && ud3Var.i == null) {
            ud3Var.i = new zqa(ud3Var.d, new ee2(ud3Var, (byte) 28), bool);
        }
        int i27 = koVar.a;
        m74[] m74VarArr2 = new m74[i27];
        ud3.c(koVar, ud3Var.g, m74VarArr2);
        ud3.a(koVar, ud3Var.g, m74VarArr2);
        ud3.b(koVar, ud3Var.g, m74VarArr2);
        pd3 pd3Var3 = ud3Var.g;
        Context context3 = ud3Var.d;
        int i28 = koVar.a;
        Pair e = ud3.e(m74VarArr2, i24);
        if (e == null) {
            int i29 = 0;
            while (true) {
                if (i29 >= i28) {
                    i7 = 2;
                    z3 = false;
                    break;
                } else if (2 == iArr15[i29] && l4cVarArr2[i29].a > 0) {
                    i7 = 2;
                    z3 = true;
                    break;
                } else {
                    i29++;
                }
            }
            i = i28;
            pd3Var = pd3Var3;
            i2 = i7;
            context = context3;
            zf zfVar = new zf(ud3Var, pd3Var, z3, iArr9, (byte) 3);
            z2 = true;
            iArr = iArr9;
            e = ud3.l(1, koVar, iArr8, zfVar, new o03((byte) 7));
            if (e != null) {
                m74VarArr2[((Integer) e.second).intValue()] = (m74) e.first;
            }
        } else {
            i = i28;
            pd3Var = pd3Var3;
            i2 = 2;
            z2 = true;
            iArr = iArr9;
            context = context3;
        }
        if (e == null) {
            str = null;
        } else {
            m74 m74Var = (m74) e.first;
            str = m74Var.a.d[m74Var.b[0]].d;
        }
        Pair e2 = ud3.e(m74VarArr2, i2);
        Pair e3 = ud3.e(m74VarArr2, 4);
        if (e2 == null && e3 == null) {
            if (pd3Var.w.a == i2) {
                int i30 = i;
                pd3Var2 = pd3Var;
                i3 = i30;
                m74VarArr = m74VarArr2;
                str2 = str;
                l2 = null;
            } else {
                Point y = (!pd3Var.k || context == null) ? null : xec.y(context);
                m74VarArr = m74VarArr2;
                int i31 = i;
                pd3Var2 = pd3Var;
                i3 = i31;
                str2 = str;
                l2 = ud3.l(i2, koVar, iArr8, new ot(pd3Var2, str, iArr, y, (byte) 11), new o03((byte) 6));
            }
            Pair l3 = ((pd3Var2.E || l2 == null) && pd3Var2.w.a != i2) ? ud3.l(4, koVar, iArr8, new qt2(pd3Var2, (byte) 20), new o03((byte) 5)) : null;
            if (l3 != null) {
                m74VarArr[((Integer) l3.second).intValue()] = (m74) l3.first;
            } else if (l2 != null) {
                m74VarArr[((Integer) l2.second).intValue()] = (m74) l2.first;
            }
        } else {
            int i32 = i;
            pd3Var2 = pd3Var;
            i3 = i32;
            m74VarArr = m74VarArr2;
            str2 = str;
        }
        if (ud3.e(m74VarArr, 3) == null) {
            if (pd3Var2.w.a == 2) {
                l = null;
            } else {
                if (!pd3Var2.B || context == null || (captioningManager = (CaptioningManager) context.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
                    str3 = null;
                } else {
                    String str4 = xec.a;
                    str3 = locale.toLanguageTag();
                }
                l = ud3.l(3, koVar, iArr8, new ou2(pd3Var2, str2, str3, (byte) 5), new o03((byte) 8));
            }
            if (l != null) {
                m74VarArr[((Integer) l.second).intValue()] = (m74) l.first;
            }
        }
        int a2 = uv6.a(0, 0, 0, 0);
        if (pd3Var2.w.a == 2) {
            iArr2 = iArr15;
            l4cVarArr = l4cVarArr2;
            iArr3 = iArr8;
        } else {
            int i33 = aq5.c;
            ?? gp5Var = new gp5(4);
            int i34 = 0;
            while (i34 < i27) {
                m74 m74Var2 = m74VarArr[i34];
                if (m74Var2 != null) {
                    k4c k4cVar = m74Var2.a;
                    if (!pd3Var2.E0.get(i34)) {
                        i5 = i34;
                        if (!pd3Var2.I.contains(Integer.valueOf(k4cVar.c))) {
                            gp5Var.f(k4cVar.b);
                            int i35 = 0;
                            while (true) {
                                int[] iArr16 = m74Var2.b;
                                iArr4 = iArr15;
                                if (i35 < iArr16.length) {
                                    String str5 = k4cVar.d[iArr16[i35]].n;
                                    if (str5 != null) {
                                        gp5Var.c(str5);
                                    }
                                    i35++;
                                    iArr15 = iArr4;
                                }
                            }
                            i34 = i5 + 1;
                            iArr15 = iArr4;
                        }
                        iArr4 = iArr15;
                        i34 = i5 + 1;
                        iArr15 = iArr4;
                    }
                }
                i5 = i34;
                iArr4 = iArr15;
                i34 = i5 + 1;
                iArr15 = iArr4;
            }
            iArr2 = iArr15;
            aq5 g = gp5Var.g();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int i36 = 0;
            while (i36 < i3) {
                if (iArr2[i36] != 5) {
                    i4 = i36;
                } else {
                    l4c l4cVar4 = l4cVarArr2[i36];
                    i4 = i36;
                    int i37 = 0;
                    while (i37 < l4cVar4.a) {
                        k4c a3 = l4cVar4.a(i37);
                        arrayList.add(a3);
                        l4c[] l4cVarArr3 = l4cVarArr2;
                        int[] iArr17 = (int[]) iArr8[i4][i37].clone();
                        l4c l4cVar5 = l4cVar4;
                        int[][][] iArr18 = iArr8;
                        for (int i38 = 0; i38 < iArr17.length; i38++) {
                            String str6 = a3.d[i38].n;
                            if (str6 != null && !g.contains(str6)) {
                                iArr17[i38] = a2;
                            }
                        }
                        arrayList2.add(iArr17);
                        i37++;
                        l4cVar4 = l4cVar5;
                        l4cVarArr2 = l4cVarArr3;
                        iArr8 = iArr18;
                    }
                }
                i36 = i4 + 1;
                l4cVarArr2 = l4cVarArr2;
                iArr8 = iArr8;
            }
            l4cVarArr = l4cVarArr2;
            iArr3 = iArr8;
            int size = arrayList.size();
            k4c[] k4cVarArr2 = new k4c[size];
            yye.p(arrayList.size() == size);
            arrayList.toArray(k4cVarArr2);
            l4c l4cVar6 = new l4c(k4cVarArr2);
            int size2 = arrayList2.size();
            int[][] iArr19 = new int[size2];
            yye.p(arrayList2.size() == size2);
            arrayList2.toArray(iArr19);
            for (int i39 = 0; i39 < i3; i39++) {
                if (iArr2[i39] == 5) {
                    m74 k = ud3.k(l4cVar6, iArr19, pd3Var2);
                    m74VarArr[i39] = k;
                    if (k == null) {
                        break;
                    }
                    Arrays.fill(iArr19[l4cVar6.b(k.a)], a2);
                }
            }
        }
        for (int i40 = 0; i40 < i3; i40++) {
            int i41 = iArr2[i40];
            if (i41 != 2 && i41 != 1 && i41 != 3 && i41 != 4 && i41 != 5 && m74VarArr[i40] == null) {
                m74VarArr[i40] = ud3.k(l4cVarArr[i40], iArr3[i40], pd3Var2);
            }
        }
        ud3.c(koVar, ud3Var.g, m74VarArr);
        ud3.a(koVar, ud3Var.g, m74VarArr);
        ud3.b(koVar, ud3Var.g, m74VarArr);
        cdf cdfVar = ud3Var.e;
        ua3 ua3Var2 = ud3Var.b;
        ua3Var2.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (m74 m74Var3 : m74VarArr) {
            if (m74Var3 != null && m74Var3.b.length > 1) {
                lp5 p = op5.p();
                p.c(new la(0L, 0L));
                arrayList3.add(p);
            } else {
                arrayList3.add(null);
            }
        }
        int length4 = m74VarArr.length;
        long[][] jArr2 = new long[length4];
        for (int i42 = 0; i42 < m74VarArr.length; i42++) {
            m74 m74Var4 = m74VarArr[i42];
            if (m74Var4 == null) {
                jArr2[i42] = new long[0];
            } else {
                int[] iArr20 = m74Var4.b;
                jArr2[i42] = new long[iArr20.length];
                for (int i43 = 0; i43 < iArr20.length; i43++) {
                    long j = m74Var4.a.d[iArr20[i43]].k;
                    long[] jArr3 = jArr2[i42];
                    if (j == -1) {
                        j = 0;
                    }
                    jArr3[i43] = j;
                }
                Arrays.sort(jArr2[i42]);
            }
        }
        int[] iArr21 = new int[length4];
        long[] jArr4 = new long[length4];
        for (int i44 = 0; i44 < length4; i44++) {
            long[] jArr5 = jArr2[i44];
            jArr4[i44] = jArr5.length == 0 ? 0L : jArr5[0];
        }
        ma.v(arrayList3, jArr4);
        xyd.b(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(am7.b);
        ?? obj = new Object();
        xyd.b(2, "expectedValuesPerKey");
        pk7 pk7Var = new pk7(treeMap);
        pk7Var.h = obj;
        int i45 = 0;
        loop13: while (true) {
            if (i45 < length4) {
                long[] jArr6 = jArr2[i45];
                if (jArr6.length <= 1) {
                    ua3Var = ua3Var2;
                    i6 = length4;
                    iArr5 = iArr21;
                    jArr = jArr2;
                } else {
                    int length5 = jArr6.length;
                    double[] dArr = new double[length5];
                    ua3Var = ua3Var2;
                    int i46 = 0;
                    while (true) {
                        long[] jArr7 = jArr2[i45];
                        i6 = length4;
                        double d = 0.0d;
                        iArr5 = iArr21;
                        if (i46 >= jArr7.length) {
                            break;
                        }
                        long[][] jArr8 = jArr2;
                        long j2 = jArr7[i46];
                        if (j2 != -1) {
                            d = Math.log(j2);
                        }
                        dArr[i46] = d;
                        i46++;
                        jArr2 = jArr8;
                        length4 = i6;
                        iArr21 = iArr5;
                    }
                    long[][] jArr9 = jArr2;
                    int i47 = length5 - 1;
                    double d2 = dArr[i47] - dArr[0];
                    int i48 = 0;
                    while (i48 < i47) {
                        double d3 = dArr[i48];
                        int i49 = i48 + 1;
                        Double valueOf = Double.valueOf(d2 == 0.0d ? 1.0d : (((d3 + dArr[i49]) * 0.5d) - dArr[0]) / d2);
                        Integer valueOf2 = Integer.valueOf(i45);
                        long[][] jArr10 = jArr9;
                        Map map = pk7Var.e;
                        double d4 = d2;
                        Collection collection = (Collection) map.get(valueOf);
                        if (collection == null) {
                            Collection m = pk7Var.m();
                            if (m.add(valueOf2)) {
                                pk7Var.f++;
                                map.put(valueOf, m);
                            } else {
                                l07.e("New Collection violated the Collection spec");
                                f2 = null;
                                break loop13;
                            }
                        } else if (collection.add(valueOf2)) {
                            pk7Var.f++;
                        }
                        i48 = i49;
                        jArr9 = jArr10;
                        d2 = d4;
                    }
                    jArr = jArr9;
                }
                i45++;
                length4 = i6;
                iArr21 = iArr5;
                jArr2 = jArr;
                ua3Var2 = ua3Var;
            } else {
                ua3Var = ua3Var2;
                int[] iArr22 = iArr21;
                long[][] jArr11 = jArr2;
                Collection collection2 = pk7Var.c;
                if (collection2 == null) {
                    collection2 = new q3(pk7Var, (byte) 1);
                    pk7Var.c = collection2;
                }
                op5 q = op5.q(collection2);
                for (int i50 = 0; i50 < q.size(); i50++) {
                    int intValue = ((Integer) q.get(i50)).intValue();
                    int i51 = iArr22[intValue] + 1;
                    iArr22[intValue] = i51;
                    jArr4[intValue] = jArr11[intValue][i51];
                    ma.v(arrayList3, jArr4);
                }
                for (int i52 = 0; i52 < m74VarArr.length; i52++) {
                    if (arrayList3.get(i52) != null) {
                        jArr4[i52] = jArr4[i52] << 1;
                    }
                }
                ma.v(arrayList3, jArr4);
                lp5 p2 = op5.p();
                for (int i53 = 0; i53 < arrayList3.size(); i53++) {
                    lp5 lp5Var = (lp5) arrayList3.get(i53);
                    if (lp5Var == null) {
                        f3 = rb9.e;
                    } else {
                        f3 = lp5Var.f();
                    }
                    p2.c(f3);
                }
                f2 = p2.f();
            }
        }
        n74[] n74VarArr2 = new n74[m74VarArr.length];
        for (int i54 = 0; i54 < m74VarArr.length; i54++) {
            m74 m74Var5 = m74VarArr[i54];
            if (m74Var5 != null) {
                int[] iArr23 = m74Var5.b;
                if (iArr23.length != 0) {
                    int length6 = iArr23.length;
                    k4c k4cVar2 = m74Var5.a;
                    if (length6 == 1) {
                        maVar = new wg0(0, k4cVar2, new int[]{iArr23[0]});
                    } else {
                        maVar = new ma(k4cVar2, iArr23, ua3Var, 10000L, 25000L, 25000L, (op5) f2.get(i54));
                    }
                    n74VarArr2[i54] = maVar;
                }
            }
        }
        yc9[] yc9VarArr = new yc9[i27];
        for (int i55 = 0; i55 < i27; i55++) {
            yc9VarArr[i55] = (ud3Var.g.E0.get(i55) || ud3Var.g.I.contains(Integer.valueOf(((int[]) koVar.b)[i55])) || (((int[]) koVar.b)[i55] != -2 && n74VarArr2[i55] == null)) ? null : yc9.c;
        }
        ud3Var.g.getClass();
        pd3 pd3Var4 = ud3Var.g;
        if (pd3Var4.w.a != 0) {
            int i56 = 0;
            int i57 = 0;
            int i58 = -1;
            while (true) {
                if (i56 < koVar.a) {
                    int i59 = ((int[]) koVar.b)[i56];
                    n74 n74Var = n74VarArr2[i56];
                    if (i59 != 1) {
                        if (n74Var != null) {
                            break;
                        }
                    } else if (n74Var != null && n74Var.length() == 1) {
                        if (ud3.j(pd3Var4, iArr3[i56][((l4c[]) koVar.c)[i56].b(n74Var.c())][n74Var.j(0)], n74Var.n())) {
                            i57++;
                            i58 = i56;
                        }
                    }
                    i56++;
                } else if (i57 == 1) {
                    int i60 = pd3Var4.w.b ? 1 : 2;
                    yc9 yc9Var = yc9VarArr[i58];
                    yc9VarArr[i58] = new yc9(i60, yc9Var != null && yc9Var.b);
                }
            }
        }
        Pair create = Pair.create(yc9VarArr, n74VarArr2);
        n74[] n74VarArr3 = (n74[]) create.second;
        int length7 = n74VarArr3.length;
        List[] listArr = new List[length7];
        for (int i61 = 0; i61 < n74VarArr3.length; i61++) {
            n74 n74Var2 = n74VarArr3[i61];
            if (n74Var2 != null) {
                rb9Var = op5.u(n74Var2);
            } else {
                mp5 mp5Var = op5.b;
                rb9Var = rb9.e;
            }
            listArr[i61] = rb9Var;
        }
        ?? gp5Var2 = new gp5(4);
        int i62 = 0;
        while (true) {
            int i63 = koVar.a;
            l4c[] l4cVarArr4 = (l4c[]) koVar.c;
            if (i62 >= i63) {
                break;
            }
            l4c l4cVar7 = l4cVarArr4[i62];
            int i64 = 0;
            while (i64 < l4cVar7.a) {
                k4c a4 = l4cVar7.a(i64);
                int i65 = l4cVarArr4[i62].a(i64).a;
                int[] iArr24 = new int[i65];
                int i66 = 0;
                int i67 = 0;
                while (i67 < i65) {
                    List[] listArr2 = listArr;
                    if ((((int[][][]) koVar.e)[i62][i64][i67] & 7) == 4) {
                        iArr24[i66] = i67;
                        i66++;
                    }
                    i67++;
                    listArr = listArr2;
                }
                List[] listArr3 = listArr;
                int[] copyOf = Arrays.copyOf(iArr24, i66);
                int i68 = 16;
                int i69 = i62;
                String str7 = null;
                int i70 = 0;
                boolean z4 = false;
                int i71 = 0;
                while (i70 < copyOf.length) {
                    int[] iArr25 = copyOf;
                    String str8 = l4cVarArr4[i69].a(i64).d[copyOf[i70]].t;
                    int i72 = i71 + 1;
                    if (i71 == 0) {
                        str7 = str8;
                    } else {
                        z4 |= !Objects.equals(str7, str8);
                    }
                    i68 = Math.min(i68, ((int[][][]) koVar.e)[i69][i64][i70] & 24);
                    i70++;
                    i71 = i72;
                    copyOf = iArr25;
                }
                if (z4) {
                    i68 = Math.min(i68, ((int[]) koVar.d)[i69]);
                }
                boolean z5 = i68 != 0;
                int i73 = a4.a;
                int[] iArr26 = new int[i73];
                boolean[] zArr = new boolean[i73];
                int i74 = 0;
                while (i74 < a4.a) {
                    iArr26[i74] = ((int[][][]) koVar.e)[i69][i64][i74] & 7;
                    int i75 = 0;
                    boolean z6 = false;
                    while (i75 < length7) {
                        List list = listArr3[i75];
                        int i76 = length7;
                        l4c l4cVar8 = l4cVar7;
                        int i77 = 0;
                        while (true) {
                            if (i77 < list.size()) {
                                n74 n74Var3 = (n74) list.get(i77);
                                int i78 = i77;
                                if (n74Var3.c().equals(a4) && n74Var3.u(i74) != -1) {
                                    z6 = true;
                                    break;
                                }
                                i77 = i78 + 1;
                            }
                        }
                        i75++;
                        length7 = i76;
                        l4cVar7 = l4cVar8;
                    }
                    zArr[i74] = z6;
                    i74++;
                    l4cVar7 = l4cVar7;
                }
                gp5Var2.c(new v4c(a4, z5, iArr26, zArr));
                i64++;
                listArr = listArr3;
                i62 = i69;
                length7 = length7;
                l4cVar7 = l4cVar7;
            }
            i62++;
        }
        l4c l4cVar9 = (l4c) koVar.f;
        for (int i79 = 0; i79 < l4cVar9.a; i79++) {
            k4c a5 = l4cVar9.a(i79);
            int[] iArr27 = new int[a5.a];
            Arrays.fill(iArr27, 0);
            gp5Var2.c(new v4c(a5, false, iArr27, new boolean[a5.a]));
        }
        u4c u4cVar = new u4c((yc9[]) create.first, (n74[]) create.second, new w4c(gp5Var2.f()), koVar);
        for (int i80 = 0; i80 < u4cVar.b; i80++) {
            boolean q2 = u4cVar.q(i80);
            n74[] n74VarArr4 = (n74[]) u4cVar.d;
            if (q2) {
                yye.p(n74VarArr4[i80] != null || this.j[i80].b == -2);
            } else {
                yye.p(n74VarArr4[i80] == null);
            }
        }
        for (n74 n74Var4 : (n74[]) u4cVar.d) {
            if (n74Var4 != null) {
                n74Var4.q(f);
                n74Var4.h(z);
            }
        }
        return u4cVar;
    }
}
