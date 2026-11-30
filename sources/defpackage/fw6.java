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
public final class fw6 {
    public final rn6 a;
    public final Object b;
    public final rw9[] c;
    public boolean d;
    public boolean e;
    public boolean f;
    public gw6 g;
    public final boolean[] h;
    public final boolean[] i;
    public final vg0[] j;
    public final xd3 k;
    public final n27 l;
    public fw6 m;
    public s5c n;
    public b6c o;
    public long p;

    public fw6(vg0[] vg0VarArr, long j, xd3 xd3Var, wz6 wz6Var, n27 n27Var, gw6 gw6Var, b6c b6cVar) {
        this.j = vg0VarArr;
        this.p = j;
        this.k = xd3Var;
        this.l = n27Var;
        a27 a27Var = gw6Var.a;
        Object obj = a27Var.a;
        this.b = obj;
        this.g = gw6Var;
        this.n = s5c.d;
        this.o = b6cVar;
        this.c = new rw9[vg0VarArr.length];
        this.h = new boolean[vg0VarArr.length];
        this.i = new boolean[vg0VarArr.length];
        long j2 = gw6Var.b;
        n27Var.getClass();
        int i = bk8.n;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        a27 a = a27Var.a(pair.second);
        m27 m27Var = (m27) n27Var.e.get(obj2);
        m27Var.getClass();
        n27Var.h.add(m27Var);
        l27 l27Var = (l27) n27Var.g.get(m27Var);
        if (l27Var != null) {
            l27Var.a.f(l27Var.b);
        }
        m27Var.c.add(a);
        rn6 c = m27Var.a.c(a, wz6Var, j2);
        n27Var.d.put(c, m27Var);
        n27Var.c();
        this.a = c;
    }

    public final long a(b6c b6cVar, long j, boolean z, boolean[] zArr) {
        boolean[] zArr2;
        vg0[] vg0VarArr;
        boolean[] zArr3;
        rw9[] rw9VarArr;
        boolean z2;
        p74[] p74VarArr = (p74[]) b6cVar.d;
        int i = 0;
        while (true) {
            int i2 = b6cVar.b;
            zArr2 = this.i;
            boolean z3 = true;
            if (i >= i2) {
                break;
            }
            if (z || !b6cVar.p(this.o, i)) {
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
            rw9VarArr = this.c;
            if (i3 >= length) {
                break;
            }
            if (vg0VarArr[i3].b == -2) {
                rw9VarArr[i3] = 0;
            }
            i3++;
            zArr2 = zArr3;
        }
        b();
        this.o = b6cVar;
        c();
        long c = this.a.c(p74VarArr, zArr3, rw9VarArr, zArr, j);
        for (int i4 = 0; i4 < vg0VarArr.length; i4++) {
            if (vg0VarArr[i4].b == -2 && this.o.q(i4)) {
                rw9VarArr[i4] = new Object();
            }
        }
        this.f = false;
        for (int i5 = 0; i5 < rw9VarArr.length; i5++) {
            if (rw9VarArr[i5] != 0) {
                u0f.p(b6cVar.q(i5));
                if (vg0VarArr[i5].b != -2) {
                    this.f = true;
                }
            } else {
                if (p74VarArr[i5] == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                u0f.p(z2);
            }
        }
        return c;
    }

    public final void b() {
        if (this.m == null) {
            int i = 0;
            while (true) {
                b6c b6cVar = this.o;
                if (i < b6cVar.b) {
                    boolean q = b6cVar.q(i);
                    p74 p74Var = ((p74[]) this.o.d)[i];
                    if (q && p74Var != null) {
                        p74Var.l();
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
                b6c b6cVar = this.o;
                if (i < b6cVar.b) {
                    boolean q = b6cVar.q(i);
                    p74 p74Var = ((p74[]) this.o.d)[i];
                    if (q && p74Var != null) {
                        p74Var.enable();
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

    public final void f(float f, xvb xvbVar, boolean z) {
        this.e = true;
        this.n = this.a.q();
        b6c j = j(f, xvbVar, z);
        gw6 gw6Var = this.g;
        long j2 = gw6Var.b;
        long j3 = gw6Var.e;
        if (j3 != -9223372036854775807L && j2 >= j3) {
            j2 = Math.max(0L, j3 - 1);
        }
        long a = a(j, j2, false, new boolean[this.j.length]);
        long j4 = this.p;
        gw6 gw6Var2 = this.g;
        this.p = (gw6Var2.b - a) + j4;
        this.g = gw6Var2.b(a, gw6Var2.c);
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
        n27 n27Var = this.l;
        rn6 rn6Var = this.a;
        try {
            IdentityHashMap identityHashMap = n27Var.d;
            m27 m27Var = (m27) identityHashMap.remove(rn6Var);
            m27Var.getClass();
            m27Var.a.o(rn6Var);
            m27Var.c.remove(rn6Var.a);
            if (!identityHashMap.isEmpty()) {
                n27Var.c();
            }
            n27Var.d(m27Var);
        } catch (RuntimeException e) {
            xjd.d("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    public final b6c j(float f, xvb xvbVar, boolean z) {
        int i;
        sd3 sd3Var;
        int i2;
        boolean z2;
        int[] iArr;
        Context context;
        String str;
        sd3 sd3Var2;
        int i3;
        o74[] o74VarArr;
        String str2;
        int[] iArr2;
        s5c[] s5cVarArr;
        int[][][] iArr3;
        int i4;
        int i5;
        int[] iArr4;
        xa3 xa3Var;
        yc9 f2;
        yc9 f3;
        p74[] p74VarArr;
        yc9 yc9Var;
        wg0 naVar;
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
        xd3 xd3Var = this.k;
        vg0[] vg0VarArr = this.j;
        s5c s5cVar = this.n;
        xd3Var.getClass();
        int i8 = 1;
        int[] iArr7 = new int[vg0VarArr.length + 1];
        int length = vg0VarArr.length + 1;
        r5c[][] r5cVarArr = new r5c[length];
        int[][][] iArr8 = new int[vg0VarArr.length + 1][];
        for (int i9 = 0; i9 < length; i9++) {
            int i10 = s5cVar.a;
            r5cVarArr[i9] = new r5c[i10];
            iArr8[i9] = new int[i10];
        }
        int length2 = vg0VarArr.length;
        int[] iArr9 = new int[length2];
        for (int i11 = 0; i11 < length2; i11++) {
            iArr9[i11] = vg0VarArr[i11].H();
        }
        int i12 = 0;
        while (i12 < s5cVar.a) {
            r5c a = s5cVar.a(i12);
            int i13 = a.c == 5 ? i8 : 0;
            int length3 = vg0VarArr.length;
            int i14 = i8;
            int i15 = 0;
            int i16 = 0;
            while (i16 < vg0VarArr.length) {
                vg0 vg0Var = vg0VarArr[i16];
                s5c s5cVar2 = s5cVar;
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
                s5cVar = s5cVar2;
                iArr7 = iArr10;
                i8 = i17;
            }
            s5c s5cVar3 = s5cVar;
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
            r5cVarArr[length3][i23] = a;
            iArr8[length3][i23] = iArr6;
            iArr11[length3] = i23 + 1;
            i12++;
            s5cVar = s5cVar3;
            iArr7 = iArr11;
            i8 = i21;
        }
        int[] iArr13 = iArr7;
        int i24 = i8;
        s5c[] s5cVarArr2 = new s5c[vg0VarArr.length];
        String[] strArr = new String[vg0VarArr.length];
        int[] iArr14 = new int[vg0VarArr.length];
        for (int i25 = 0; i25 < vg0VarArr.length; i25++) {
            int i26 = iArr13[i25];
            s5cVarArr2[i25] = new s5c((r5c[]) egc.V(i26, r5cVarArr[i25]));
            iArr8[i25] = (int[][]) egc.V(i26, iArr8[i25]);
            strArr[i25] = vg0VarArr[i25].l();
            iArr14[i25] = vg0VarArr[i25].b;
        }
        int[] iArr15 = iArr14;
        sv4 sv4Var = new sv4(iArr15, s5cVarArr2, iArr9, iArr8, new s5c((r5c[]) egc.V(iArr13[vg0VarArr.length], r5cVarArr[vg0VarArr.length])));
        xd3Var.h = Thread.currentThread();
        Boolean bool = xd3Var.k;
        if (bool == null && (context2 = xd3Var.d) != null) {
            bool = Boolean.valueOf(egc.Q(context2));
            xd3Var.k = bool;
        }
        if (xd3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && xd3Var.i == null) {
            xd3Var.i = new hsa(xd3Var.d, new fe2(xd3Var, (byte) 28), bool);
        }
        int i27 = sv4Var.a;
        o74[] o74VarArr2 = new o74[i27];
        xd3.c(sv4Var, xd3Var.g, o74VarArr2);
        xd3.a(sv4Var, xd3Var.g, o74VarArr2);
        xd3.b(sv4Var, xd3Var.g, o74VarArr2);
        sd3 sd3Var3 = xd3Var.g;
        Context context3 = xd3Var.d;
        int i28 = sv4Var.a;
        Pair e = xd3.e(o74VarArr2, i24);
        if (e == null) {
            int i29 = 0;
            while (true) {
                if (i29 >= i28) {
                    i7 = 2;
                    z3 = false;
                    break;
                } else if (2 == iArr15[i29] && s5cVarArr2[i29].a > 0) {
                    i7 = 2;
                    z3 = true;
                    break;
                } else {
                    i29++;
                }
            }
            i = i28;
            sd3Var = sd3Var3;
            i2 = i7;
            context = context3;
            ag agVar = new ag(xd3Var, sd3Var, z3, iArr9, (byte) 3);
            z2 = true;
            iArr = iArr9;
            e = xd3.l(1, sv4Var, iArr8, agVar, new p03((byte) 7));
            if (e != null) {
                o74VarArr2[((Integer) e.second).intValue()] = (o74) e.first;
            }
        } else {
            i = i28;
            sd3Var = sd3Var3;
            i2 = 2;
            z2 = true;
            iArr = iArr9;
            context = context3;
        }
        if (e == null) {
            str = null;
        } else {
            o74 o74Var = (o74) e.first;
            str = o74Var.a.d[o74Var.b[0]].d;
        }
        Pair e2 = xd3.e(o74VarArr2, i2);
        Pair e3 = xd3.e(o74VarArr2, 4);
        if (e2 == null && e3 == null) {
            if (sd3Var.w.a == i2) {
                int i30 = i;
                sd3Var2 = sd3Var;
                i3 = i30;
                o74VarArr = o74VarArr2;
                str2 = str;
                l2 = null;
            } else {
                Point y = (!sd3Var.k || context == null) ? null : egc.y(context);
                o74VarArr = o74VarArr2;
                int i31 = i;
                sd3Var2 = sd3Var;
                i3 = i31;
                str2 = str;
                l2 = xd3.l(i2, sv4Var, iArr8, new ot(sd3Var2, str, iArr, y, (byte) 11), new p03((byte) 6));
            }
            Pair l3 = ((sd3Var2.E || l2 == null) && sd3Var2.w.a != i2) ? xd3.l(4, sv4Var, iArr8, new hu2(sd3Var2, (byte) 19), new p03((byte) 5)) : null;
            if (l3 != null) {
                o74VarArr[((Integer) l3.second).intValue()] = (o74) l3.first;
            } else if (l2 != null) {
                o74VarArr[((Integer) l2.second).intValue()] = (o74) l2.first;
            }
        } else {
            int i32 = i;
            sd3Var2 = sd3Var;
            i3 = i32;
            o74VarArr = o74VarArr2;
            str2 = str;
        }
        if (xd3.e(o74VarArr, 3) == null) {
            if (sd3Var2.w.a == 2) {
                l = null;
            } else {
                if (!sd3Var2.B || context == null || (captioningManager = (CaptioningManager) context.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
                    str3 = null;
                } else {
                    String str4 = egc.a;
                    str3 = locale.toLanguageTag();
                }
                l = xd3.l(3, sv4Var, iArr8, new pu2(sd3Var2, str2, str3, (byte) 5), new p03((byte) 8));
            }
            if (l != null) {
                o74VarArr[((Integer) l.second).intValue()] = (o74) l.first;
            }
        }
        int a2 = uv6.a(0, 0, 0, 0);
        if (sd3Var2.w.a == 2) {
            iArr2 = iArr15;
            s5cVarArr = s5cVarArr2;
            iArr3 = iArr8;
        } else {
            int i33 = er5.c;
            ?? kq5Var = new kq5(4);
            int i34 = 0;
            while (i34 < i27) {
                o74 o74Var2 = o74VarArr[i34];
                if (o74Var2 != null) {
                    r5c r5cVar = o74Var2.a;
                    if (!sd3Var2.E0.get(i34)) {
                        i5 = i34;
                        if (!sd3Var2.I.contains(Integer.valueOf(r5cVar.c))) {
                            kq5Var.f(r5cVar.b);
                            int i35 = 0;
                            while (true) {
                                int[] iArr16 = o74Var2.b;
                                iArr4 = iArr15;
                                if (i35 < iArr16.length) {
                                    String str5 = r5cVar.d[iArr16[i35]].n;
                                    if (str5 != null) {
                                        kq5Var.c(str5);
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
            er5 g = kq5Var.g();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int i36 = 0;
            while (i36 < i3) {
                if (iArr2[i36] != 5) {
                    i4 = i36;
                } else {
                    s5c s5cVar4 = s5cVarArr2[i36];
                    i4 = i36;
                    int i37 = 0;
                    while (i37 < s5cVar4.a) {
                        r5c a3 = s5cVar4.a(i37);
                        arrayList.add(a3);
                        s5c[] s5cVarArr3 = s5cVarArr2;
                        int[] iArr17 = (int[]) iArr8[i4][i37].clone();
                        s5c s5cVar5 = s5cVar4;
                        int[][][] iArr18 = iArr8;
                        for (int i38 = 0; i38 < iArr17.length; i38++) {
                            String str6 = a3.d[i38].n;
                            if (str6 != null && !g.contains(str6)) {
                                iArr17[i38] = a2;
                            }
                        }
                        arrayList2.add(iArr17);
                        i37++;
                        s5cVar4 = s5cVar5;
                        s5cVarArr2 = s5cVarArr3;
                        iArr8 = iArr18;
                    }
                }
                i36 = i4 + 1;
                s5cVarArr2 = s5cVarArr2;
                iArr8 = iArr8;
            }
            s5cVarArr = s5cVarArr2;
            iArr3 = iArr8;
            int size = arrayList.size();
            r5c[] r5cVarArr2 = new r5c[size];
            u0f.p(arrayList.size() == size);
            arrayList.toArray(r5cVarArr2);
            s5c s5cVar6 = new s5c(r5cVarArr2);
            int size2 = arrayList2.size();
            int[][] iArr19 = new int[size2];
            u0f.p(arrayList2.size() == size2);
            arrayList2.toArray(iArr19);
            for (int i39 = 0; i39 < i3; i39++) {
                if (iArr2[i39] == 5) {
                    o74 k = xd3.k(s5cVar6, iArr19, sd3Var2);
                    o74VarArr[i39] = k;
                    if (k == null) {
                        break;
                    }
                    Arrays.fill(iArr19[s5cVar6.b(k.a)], a2);
                }
            }
        }
        for (int i40 = 0; i40 < i3; i40++) {
            int i41 = iArr2[i40];
            if (i41 != 2 && i41 != 1 && i41 != 3 && i41 != 4 && i41 != 5 && o74VarArr[i40] == null) {
                o74VarArr[i40] = xd3.k(s5cVarArr[i40], iArr3[i40], sd3Var2);
            }
        }
        xd3.c(sv4Var, xd3Var.g, o74VarArr);
        xd3.a(sv4Var, xd3Var.g, o74VarArr);
        xd3.b(sv4Var, xd3Var.g, o74VarArr);
        uef uefVar = xd3Var.e;
        xa3 xa3Var2 = xd3Var.b;
        xa3Var2.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (o74 o74Var3 : o74VarArr) {
            if (o74Var3 != null && o74Var3.b.length > 1) {
                pq5 p = sq5.p();
                p.c(new ma(0L, 0L));
                arrayList3.add(p);
            } else {
                arrayList3.add(null);
            }
        }
        int length4 = o74VarArr.length;
        long[][] jArr2 = new long[length4];
        for (int i42 = 0; i42 < o74VarArr.length; i42++) {
            o74 o74Var4 = o74VarArr[i42];
            if (o74Var4 == null) {
                jArr2[i42] = new long[0];
            } else {
                int[] iArr20 = o74Var4.b;
                jArr2[i42] = new long[iArr20.length];
                for (int i43 = 0; i43 < iArr20.length; i43++) {
                    long j = o74Var4.a.d[iArr20[i43]].k;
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
        na.v(arrayList3, jArr4);
        x0e.b(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(cn7.b);
        ?? obj = new Object();
        x0e.b(2, "expectedValuesPerKey");
        rl7 rl7Var = new rl7(treeMap);
        rl7Var.h = obj;
        int i45 = 0;
        loop13: while (true) {
            if (i45 < length4) {
                long[] jArr6 = jArr2[i45];
                if (jArr6.length <= 1) {
                    xa3Var = xa3Var2;
                    i6 = length4;
                    iArr5 = iArr21;
                    jArr = jArr2;
                } else {
                    int length5 = jArr6.length;
                    double[] dArr = new double[length5];
                    xa3Var = xa3Var2;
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
                        Map map = rl7Var.e;
                        double d4 = d2;
                        Collection collection = (Collection) map.get(valueOf);
                        if (collection == null) {
                            Collection m = rl7Var.m();
                            if (m.add(valueOf2)) {
                                rl7Var.f++;
                                map.put(valueOf, m);
                            } else {
                                j17.c("New Collection violated the Collection spec");
                                f2 = null;
                                break loop13;
                            }
                        } else if (collection.add(valueOf2)) {
                            rl7Var.f++;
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
                xa3Var2 = xa3Var;
            } else {
                xa3Var = xa3Var2;
                int[] iArr22 = iArr21;
                long[][] jArr11 = jArr2;
                Collection collection2 = rl7Var.c;
                if (collection2 == null) {
                    collection2 = new q3(rl7Var, (byte) 1);
                    rl7Var.c = collection2;
                }
                sq5 q = sq5.q(collection2);
                for (int i50 = 0; i50 < q.size(); i50++) {
                    int intValue = ((Integer) q.get(i50)).intValue();
                    int i51 = iArr22[intValue] + 1;
                    iArr22[intValue] = i51;
                    jArr4[intValue] = jArr11[intValue][i51];
                    na.v(arrayList3, jArr4);
                }
                for (int i52 = 0; i52 < o74VarArr.length; i52++) {
                    if (arrayList3.get(i52) != null) {
                        jArr4[i52] = jArr4[i52] << 1;
                    }
                }
                na.v(arrayList3, jArr4);
                pq5 p2 = sq5.p();
                for (int i53 = 0; i53 < arrayList3.size(); i53++) {
                    pq5 pq5Var = (pq5) arrayList3.get(i53);
                    if (pq5Var == null) {
                        f3 = yc9.e;
                    } else {
                        f3 = pq5Var.f();
                    }
                    p2.c(f3);
                }
                f2 = p2.f();
            }
        }
        p74[] p74VarArr2 = new p74[o74VarArr.length];
        for (int i54 = 0; i54 < o74VarArr.length; i54++) {
            o74 o74Var5 = o74VarArr[i54];
            if (o74Var5 != null) {
                int[] iArr23 = o74Var5.b;
                if (iArr23.length != 0) {
                    int length6 = iArr23.length;
                    r5c r5cVar2 = o74Var5.a;
                    if (length6 == 1) {
                        naVar = new wg0(0, r5cVar2, new int[]{iArr23[0]});
                    } else {
                        naVar = new na(r5cVar2, iArr23, xa3Var, 10000L, 25000L, 25000L, (sq5) f2.get(i54));
                    }
                    p74VarArr2[i54] = naVar;
                }
            }
        }
        fe9[] fe9VarArr = new fe9[i27];
        for (int i55 = 0; i55 < i27; i55++) {
            fe9VarArr[i55] = (xd3Var.g.E0.get(i55) || xd3Var.g.I.contains(Integer.valueOf(((int[]) sv4Var.b)[i55])) || (((int[]) sv4Var.b)[i55] != -2 && p74VarArr2[i55] == null)) ? null : fe9.c;
        }
        xd3Var.g.getClass();
        sd3 sd3Var4 = xd3Var.g;
        if (sd3Var4.w.a != 0) {
            int i56 = 0;
            int i57 = 0;
            int i58 = -1;
            while (true) {
                if (i56 < sv4Var.a) {
                    int i59 = ((int[]) sv4Var.b)[i56];
                    p74 p74Var = p74VarArr2[i56];
                    if (i59 != 1) {
                        if (p74Var != null) {
                            break;
                        }
                    } else if (p74Var != null && p74Var.length() == 1) {
                        if (xd3.j(sd3Var4, iArr3[i56][((s5c[]) sv4Var.c)[i56].b(p74Var.c())][p74Var.j(0)], p74Var.n())) {
                            i57++;
                            i58 = i56;
                        }
                    }
                    i56++;
                } else if (i57 == 1) {
                    int i60 = sd3Var4.w.b ? 1 : 2;
                    fe9 fe9Var = fe9VarArr[i58];
                    fe9VarArr[i58] = new fe9(i60, fe9Var != null && fe9Var.b);
                }
            }
        }
        Pair create = Pair.create(fe9VarArr, p74VarArr2);
        p74[] p74VarArr3 = (p74[]) create.second;
        int length7 = p74VarArr3.length;
        List[] listArr = new List[length7];
        for (int i61 = 0; i61 < p74VarArr3.length; i61++) {
            p74 p74Var2 = p74VarArr3[i61];
            if (p74Var2 != null) {
                yc9Var = sq5.u(p74Var2);
            } else {
                qq5 qq5Var = sq5.b;
                yc9Var = yc9.e;
            }
            listArr[i61] = yc9Var;
        }
        ?? kq5Var2 = new kq5(4);
        int i62 = 0;
        while (true) {
            int i63 = sv4Var.a;
            s5c[] s5cVarArr4 = (s5c[]) sv4Var.c;
            if (i62 >= i63) {
                break;
            }
            s5c s5cVar7 = s5cVarArr4[i62];
            int i64 = 0;
            while (i64 < s5cVar7.a) {
                r5c a4 = s5cVar7.a(i64);
                int i65 = s5cVarArr4[i62].a(i64).a;
                int[] iArr24 = new int[i65];
                int i66 = 0;
                int i67 = 0;
                while (i67 < i65) {
                    List[] listArr2 = listArr;
                    if ((((int[][][]) sv4Var.e)[i62][i64][i67] & 7) == 4) {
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
                    String str8 = s5cVarArr4[i69].a(i64).d[copyOf[i70]].t;
                    int i72 = i71 + 1;
                    if (i71 == 0) {
                        str7 = str8;
                    } else {
                        z4 |= !Objects.equals(str7, str8);
                    }
                    i68 = Math.min(i68, ((int[][][]) sv4Var.e)[i69][i64][i70] & 24);
                    i70++;
                    i71 = i72;
                    copyOf = iArr25;
                }
                if (z4) {
                    i68 = Math.min(i68, ((int[]) sv4Var.d)[i69]);
                }
                boolean z5 = i68 != 0;
                int i73 = a4.a;
                int[] iArr26 = new int[i73];
                boolean[] zArr = new boolean[i73];
                int i74 = 0;
                while (i74 < a4.a) {
                    iArr26[i74] = ((int[][][]) sv4Var.e)[i69][i64][i74] & 7;
                    int i75 = 0;
                    boolean z6 = false;
                    while (i75 < length7) {
                        List list = listArr3[i75];
                        int i76 = length7;
                        s5c s5cVar8 = s5cVar7;
                        int i77 = 0;
                        while (true) {
                            if (i77 < list.size()) {
                                p74 p74Var3 = (p74) list.get(i77);
                                int i78 = i77;
                                if (p74Var3.c().equals(a4) && p74Var3.u(i74) != -1) {
                                    z6 = true;
                                    break;
                                }
                                i77 = i78 + 1;
                            }
                        }
                        i75++;
                        length7 = i76;
                        s5cVar7 = s5cVar8;
                    }
                    zArr[i74] = z6;
                    i74++;
                    s5cVar7 = s5cVar7;
                }
                kq5Var2.c(new c6c(a4, z5, iArr26, zArr));
                i64++;
                listArr = listArr3;
                i62 = i69;
                length7 = length7;
                s5cVar7 = s5cVar7;
            }
            i62++;
        }
        s5c s5cVar9 = (s5c) sv4Var.f;
        for (int i79 = 0; i79 < s5cVar9.a; i79++) {
            r5c a5 = s5cVar9.a(i79);
            int[] iArr27 = new int[a5.a];
            Arrays.fill(iArr27, 0);
            kq5Var2.c(new c6c(a5, false, iArr27, new boolean[a5.a]));
        }
        b6c b6cVar = new b6c((fe9[]) create.first, (p74[]) create.second, new d6c(kq5Var2.f()), sv4Var);
        for (int i80 = 0; i80 < b6cVar.b; i80++) {
            boolean q2 = b6cVar.q(i80);
            p74[] p74VarArr4 = (p74[]) b6cVar.d;
            if (q2) {
                u0f.p(p74VarArr4[i80] != null || this.j[i80].b == -2);
            } else {
                u0f.p(p74VarArr4[i80] == null);
            }
        }
        for (p74 p74Var4 : (p74[]) b6cVar.d) {
            if (p74Var4 != null) {
                p74Var4.q(f);
                p74Var4.h(z);
            }
        }
        return b6cVar;
    }
}
