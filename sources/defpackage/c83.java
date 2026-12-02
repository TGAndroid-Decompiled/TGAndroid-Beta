package defpackage;

import android.util.Pair;
import android.util.SparseArray;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class c83 implements ux6, uda {
    public static final Pattern T = Pattern.compile("CC([1-4])=(.+)");
    public static final Pattern U = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    public final wp F;
    public final nt3 G;
    public tx6 H;
    public zs2 K;
    public y73 L;
    public int M;
    public List N;
    public boolean P;
    public long Q;
    public final long R;
    public boolean S;
    public final int a;
    public final aj2 b;
    public final t8c c;
    public final qt3 d;
    public final rdf e;
    public final hea f;
    public final long h;
    public final re6 n;
    public final o17 r;
    public final s7c s;
    public final b83[] w;
    public final xk7 x;
    public final ml8 y;
    public boolean O = true;
    public lj2[] I = new lj2[0];
    public i74[] J = new i74[0];
    public final IdentityHashMap E = new IdentityHashMap();

    public c83(int i, y73 y73Var, hea heaVar, int i2, aj2 aj2Var, t8c t8cVar, qt3 qt3Var, nt3 nt3Var, rdf rdfVar, wp wpVar, long j, re6 re6Var, o17 o17Var, xk7 xk7Var, sfd sfdVar, ol8 ol8Var) {
        String k;
        int i3;
        int[][] iArr;
        boolean[] zArr;
        dr4[][] dr4VarArr;
        dr4[] dr4VarArr2;
        sg3 g;
        Integer num;
        aj2 aj2Var2 = aj2Var;
        qt3 qt3Var2 = qt3Var;
        this.a = i;
        this.L = y73Var;
        this.f = heaVar;
        this.M = i2;
        this.b = aj2Var2;
        this.c = t8cVar;
        this.d = qt3Var2;
        this.G = nt3Var;
        this.e = rdfVar;
        this.F = wpVar;
        this.h = j;
        this.n = re6Var;
        this.r = o17Var;
        this.x = xk7Var;
        boolean z = true;
        this.y = new ml8(y73Var, sfdVar, o17Var);
        int i4 = 0;
        xk7Var.getClass();
        hs5 hs5Var = js5.b;
        te9 te9Var = te9.e;
        this.K = new zs2(te9Var, te9Var);
        vb8 b = y73Var.b(i2);
        List list = b.d;
        this.N = list;
        List list2 = b.c;
        int size = list2.size();
        HashMap hashMap = new HashMap(uze.a(size));
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i5 = 0; i5 < size; i5++) {
            hashMap.put(Long.valueOf(((fa) list2.get(i5)).a), Integer.valueOf(i5));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i5));
            arrayList.add(arrayList2);
            sparseArray.put(i5, arrayList2);
        }
        int i6 = 0;
        while (i6 < size) {
            fa faVar = (fa) list2.get(i6);
            List list3 = faVar.e;
            List list4 = faVar.f;
            boolean z2 = z;
            sg3 g2 = g("http://dashif.org/guidelines/trickmode", list3);
            g2 = g2 == null ? g("http://dashif.org/guidelines/trickmode", list4) : g2;
            int intValue = (g2 == null || (num = (Integer) hashMap.get(Long.valueOf(Long.parseLong(g2.b)))) == null || !b(faVar, (fa) list2.get(num.intValue()))) ? i6 : num.intValue();
            if (intValue == i6 && (g = g("urn:mpeg:dash:adaptation-set-switching:2016", list4)) != null) {
                String str = g.b;
                String str2 = hic.a;
                String[] split = str.split(",", -1);
                int length = split.length;
                for (int i7 = i4; i7 < length; i7++) {
                    Integer num2 = (Integer) hashMap.get(Long.valueOf(Long.parseLong(split[i7])));
                    if (num2 != null && b(faVar, (fa) list2.get(num2.intValue()))) {
                        intValue = Math.min(intValue, num2.intValue());
                    }
                }
            }
            if (intValue != i6) {
                List list5 = (List) sparseArray.get(i6);
                List list6 = (List) sparseArray.get(intValue);
                list6.addAll(list5);
                sparseArray.put(i6, list6);
                arrayList.remove(list5);
            }
            i6++;
            z = z2;
            i4 = 0;
        }
        boolean z3 = z;
        int size2 = arrayList.size();
        int[][] iArr2 = new int[size2];
        for (int i8 = 0; i8 < size2; i8++) {
            int[] e = uwe.e((Collection) arrayList.get(i8));
            iArr2[i8] = e;
            Arrays.sort(e);
        }
        boolean[] zArr2 = new boolean[size2];
        dr4[][] dr4VarArr3 = new dr4[size2];
        int i9 = 0;
        int i10 = 0;
        while (i9 < size2) {
            int[] iArr3 = iArr2[i9];
            int length2 = iArr3.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length2) {
                    iArr = iArr2;
                    break;
                }
                List list7 = ((fa) list2.get(iArr3[i11])).c;
                iArr = iArr2;
                for (int i12 = 0; i12 < list7.size(); i12++) {
                    if (!((fh9) list7.get(i12)).d.isEmpty()) {
                        zArr2[i9] = z3;
                        i10++;
                        break;
                    }
                }
                i11++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr[i9];
            int length3 = iArr4.length;
            int i13 = 0;
            while (true) {
                if (i13 < length3) {
                    int i14 = iArr4[i13];
                    fa faVar2 = (fa) list2.get(i14);
                    List list8 = ((fa) list2.get(i14)).d;
                    int[] iArr5 = iArr4;
                    int i15 = 0;
                    while (i15 < list8.size()) {
                        sg3 sg3Var = (sg3) list8.get(i15);
                        zArr = zArr2;
                        dr4VarArr = dr4VarArr3;
                        if ("urn:scte:dash:cc:cea-608:2015".equals(sg3Var.a)) {
                            cr4 cr4Var = new cr4();
                            cr4Var.s = jk7.n("application/cea-608");
                            cr4Var.a = ny6.p(new StringBuilder(), faVar2.a, ":cea608");
                            dr4VarArr2 = p(sg3Var, T, new dr4(cr4Var));
                            break;
                        } else if ("urn:scte:dash:cc:cea-708:2015".equals(sg3Var.a)) {
                            cr4 cr4Var2 = new cr4();
                            cr4Var2.s = jk7.n("application/cea-708");
                            cr4Var2.a = ny6.p(new StringBuilder(), faVar2.a, ":cea708");
                            dr4VarArr2 = p(sg3Var, U, new dr4(cr4Var2));
                            break;
                        } else {
                            i15++;
                            dr4VarArr3 = dr4VarArr;
                            zArr2 = zArr;
                        }
                    }
                    i13++;
                    iArr4 = iArr5;
                } else {
                    zArr = zArr2;
                    dr4VarArr = dr4VarArr3;
                    dr4VarArr2 = new dr4[0];
                    break;
                }
            }
            dr4VarArr[i9] = dr4VarArr2;
            i10 += dr4VarArr2.length;
            i9++;
            dr4VarArr3 = dr4VarArr;
            iArr2 = iArr;
            zArr2 = zArr;
        }
        int[][] iArr6 = iArr2;
        boolean[] zArr3 = zArr2;
        dr4[][] dr4VarArr4 = dr4VarArr3;
        int size3 = list.size() + i10 + size2;
        r7c[] r7cVarArr = new r7c[size3];
        b83[] b83VarArr = new b83[size3];
        int i16 = 0;
        int i17 = 0;
        while (i17 < size2) {
            int[] iArr7 = iArr6[i17];
            ArrayList arrayList3 = new ArrayList();
            for (int i18 : iArr7) {
                arrayList3.addAll(((fa) list2.get(i18)).c);
            }
            int size4 = arrayList3.size();
            dr4[] dr4VarArr5 = new dr4[size4];
            int i19 = 0;
            while (i19 < size4) {
                int i20 = size2;
                dr4 dr4Var = ((fh9) arrayList3.get(i19)).a;
                int i21 = i16;
                cr4 a = dr4Var.a();
                a.W = qt3Var2.x(dr4Var);
                dr4VarArr5[i19] = new dr4(a);
                i19++;
                size2 = i20;
                i16 = i21;
            }
            int i22 = size2;
            int i23 = i16;
            fa faVar3 = (fa) list2.get(iArr7[0]);
            long j2 = faVar3.a;
            if (j2 != -1) {
                k = Long.toString(j2);
            } else {
                k = dn9.k(i17, "unset:");
            }
            int i24 = i23 + 1;
            if (zArr3[i17]) {
                i3 = i23 + 2;
            } else {
                i3 = i24;
                i24 = -1;
            }
            int i25 = dr4VarArr4[i17].length != 0 ? i3 : -1;
            m(aj2Var2, dr4VarArr5);
            List list9 = list2;
            r7cVarArr[i23] = new r7c(k, dr4VarArr5);
            int i26 = i23;
            b83VarArr[i26] = new b83(faVar3.b, 0, iArr7, i23, i24, i25, dr4VarArr4[i17].length, -1, null);
            int i27 = -1;
            if (i24 != -1) {
                String o = jg4.o(k, ":emsg");
                cr4 cr4Var3 = new cr4();
                cr4Var3.a = o;
                cr4Var3.s = jk7.n("application/x-emsg");
                cr4Var3.m = k;
                dr4[] dr4VarArr6 = new dr4[z3];
                dr4VarArr6[0] = new dr4(cr4Var3);
                r7cVarArr[i24] = new r7c(o, dr4VarArr6);
                b83 b83Var = new b83(5, 1, iArr7, i26, -1, -1, -1, -1, null);
                i26 = i26;
                b83VarArr[i24] = b83Var;
                i27 = -1;
            }
            if (i25 != i27) {
                dr4[] dr4VarArr7 = dr4VarArr4[i17];
                m(aj2Var2, dr4VarArr7);
                int i28 = 0;
                while (i28 < dr4VarArr7.length) {
                    dr4 dr4Var2 = dr4VarArr7[i28];
                    dr4[] dr4VarArr8 = dr4VarArr4[i17];
                    cr4 a2 = dr4Var2.a();
                    a2.m = k;
                    int i29 = i26;
                    dr4VarArr8[i28] = new dr4(a2);
                    b83VarArr[i25] = new b83(3, 1, iArr7, i29, -1, -1, -1, -1, dr4Var2);
                    r7cVarArr[i25] = new r7c(k + ":cc:" + i28, dr4VarArr4[i17][i28]);
                    i25++;
                    i28++;
                    i26 = i29;
                }
                i3 += dr4VarArr7.length;
            }
            i16 = i3;
            i17++;
            size2 = i22;
            aj2Var2 = aj2Var;
            qt3Var2 = qt3Var;
            list2 = list9;
            z3 = true;
        }
        int i30 = 0;
        while (i30 < list.size()) {
            j74 j74Var = (j74) list.get(i30);
            cr4 cr4Var4 = new cr4();
            cr4Var4.a = j74Var.a();
            cr4Var4.s = jk7.n("application/x-emsg");
            r7cVarArr[i16] = new r7c(j74Var.a() + ":" + i30, new dr4(cr4Var4));
            b83VarArr[i16] = new b83(5, 2, new int[0], -1, -1, -1, -1, i30, null);
            i30++;
            i16++;
        }
        Pair create = Pair.create(new s7c(r7cVarArr), b83VarArr);
        this.s = (s7c) create.first;
        this.w = (b83[]) create.second;
        this.R = Long.MIN_VALUE;
    }

    public static boolean b(fa faVar, fa faVar2) {
        int i = faVar.b;
        List list = faVar.c;
        int i2 = faVar2.b;
        List list2 = faVar2.c;
        if (i == i2) {
            if (!list.isEmpty() && !list2.isEmpty()) {
                dr4 dr4Var = ((fh9) list.get(0)).a;
                dr4 dr4Var2 = ((fh9) list2.get(0)).a;
                int i3 = dr4Var.f & (-16385);
                int i4 = dr4Var2.f & (-16385);
                if (Objects.equals(dr4Var.d, dr4Var2.d) && i3 == i4) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public static sg3 g(String str, List list) {
        for (int i = 0; i < list.size(); i++) {
            sg3 sg3Var = (sg3) list.get(i);
            if (str.equals(sg3Var.a)) {
                return sg3Var;
            }
        }
        return null;
    }

    public static void m(aj2 aj2Var, dr4[] dr4VarArr) {
        String str;
        for (int i = 0; i < dr4VarArr.length; i++) {
            dr4 dr4Var = dr4VarArr[i];
            l41 l41Var = (l41) aj2Var.c;
            if (l41Var.b && ((mpf) l41Var.c).k(dr4Var)) {
                cr4 a = dr4Var.a();
                String str2 = dr4Var.l;
                a.s = jk7.n("application/x-media3-cues");
                a.T = ((mpf) l41Var.c).B(dr4Var);
                StringBuilder sb = new StringBuilder();
                sb.append(dr4Var.t);
                if (str2 != null) {
                    str = " ".concat(str2);
                } else {
                    str = "";
                }
                sb.append(str);
                a.k = sb.toString();
                a.x = Long.MAX_VALUE;
                dr4Var = new dr4(a);
            }
            dr4VarArr[i] = dr4Var;
        }
    }

    public static dr4[] p(sg3 sg3Var, Pattern pattern, dr4 dr4Var) {
        String str = sg3Var.b;
        if (str == null) {
            return new dr4[]{dr4Var};
        }
        String str2 = hic.a;
        String[] split = str.split(";", -1);
        dr4[] dr4VarArr = new dr4[split.length];
        for (int i = 0; i < split.length; i++) {
            Matcher matcher = pattern.matcher(split[i]);
            if (!matcher.matches()) {
                return new dr4[]{dr4Var};
            }
            int parseInt = Integer.parseInt(matcher.group(1));
            cr4 a = dr4Var.a();
            a.a = dr4Var.a + ":" + parseInt;
            a.S = parseInt;
            a.d = matcher.group(2);
            dr4VarArr[i] = new dr4(a);
        }
        return dr4VarArr;
    }

    @Override
    public final long c(defpackage.f94[] r37, boolean[] r38, defpackage.ky9[] r39, boolean[] r40, long r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c83.c(f94[], boolean[], ky9[], boolean[], long):long");
    }

    @Override
    public final void d() {
        this.P = true;
    }

    @Override
    public final long e() {
        return this.K.e();
    }

    @Override
    public final boolean f() {
        return this.K.f();
    }

    @Override
    public final long h(long r19, defpackage.l4a r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c83.h(long, l4a):long");
    }

    public final int i(int[] iArr, int i) {
        int i2 = iArr[i];
        if (i2 != -1) {
            b83[] b83VarArr = this.w;
            int i3 = b83VarArr[i2].e;
            for (int i4 = 0; i4 < iArr.length; i4++) {
                int i5 = iArr[i4];
                if (i5 == i3 && b83VarArr[i5].c == 0) {
                    return i4;
                }
            }
        }
        return -1;
    }

    @Override
    public final void j() {
        this.n.g();
    }

    @Override
    public final long k(long j) {
        long j2;
        int i;
        nh0 nh0Var;
        boolean z;
        boolean J;
        int i2;
        boolean z2;
        nh0 nh0Var2;
        lj2[] lj2VarArr = this.I;
        int length = lj2VarArr.length;
        boolean z3 = false;
        int i3 = 0;
        while (i3 < length) {
            lj2 lj2Var = lj2VarArr[i3];
            iy9[] iy9VarArr = lj2Var.E;
            iy9 iy9Var = lj2Var.y;
            o17 o17Var = lj2Var.r;
            ?? r14 = lj2Var.w;
            lj2Var.K = j;
            lj2Var.N = z3;
            lj2Var.O = z3;
            if (lj2Var.y()) {
                lj2Var.J = j;
                z2 = z3;
                i = i3;
            } else {
                ?? r15 = z3;
                while (true) {
                    if (r15 < r14.size()) {
                        nh0Var = (nh0) r14.get(r15);
                        int i4 = (nh0Var.h > j ? 1 : (nh0Var.h == j ? 0 : -1));
                        i = i3;
                        if (i4 == 0 && nh0Var.w == -9223372036854775807L) {
                            break;
                        }
                        if (i4 > 0) {
                            break;
                        }
                        r15++;
                        i3 = i;
                    } else {
                        i = i3;
                        break;
                    }
                }
                nh0Var = null;
                if (nh0Var != null) {
                    J = iy9Var.I(nh0Var.d(0));
                } else {
                    long e = lj2Var.e();
                    if (e != Long.MIN_VALUE && j >= e) {
                        z = false;
                    } else {
                        z = true;
                    }
                    J = iy9Var.J(j, z);
                }
                if (J && (nh0Var2 = lj2Var.M) != null) {
                    i2 = 0;
                    if (nh0Var2.d(0) <= iy9Var.v()) {
                        J = false;
                    }
                } else {
                    i2 = 0;
                }
                if (J) {
                    lj2Var.L = lj2Var.B(iy9Var.v(), i2);
                    for (iy9 iy9Var2 : iy9VarArr) {
                        iy9Var2.J(j, true);
                    }
                } else {
                    lj2Var.J = j;
                    lj2Var.S = false;
                    r14.clear();
                    lj2Var.L = 0;
                    if (o17Var.Z()) {
                        iy9Var.l();
                        for (iy9 iy9Var3 : iy9VarArr) {
                            iy9Var3.l();
                        }
                        o17Var.w();
                    } else {
                        o17Var.d = null;
                        z2 = false;
                        iy9Var.G(false);
                        for (iy9 iy9Var4 : lj2Var.E) {
                            iy9Var4.G(false);
                        }
                    }
                }
                z2 = false;
            }
            i3 = i + 1;
            z3 = z2;
        }
        i74[] i74VarArr = this.J;
        int length2 = i74VarArr.length;
        for (int i5 = z3; i5 < length2; i5++) {
            i74 i74Var = i74VarArr[i5];
            int b = hic.b(i74Var.c, j, true);
            i74Var.h = b;
            if (i74Var.d && b == i74Var.c.length) {
                j2 = j;
            } else {
                j2 = -9223372036854775807L;
            }
            i74Var.n = j2;
        }
        return j;
    }

    @Override
    public final void l(long j) {
        lj2[] lj2VarArr;
        for (lj2 lj2Var : this.I) {
            iy9 iy9Var = lj2Var.y;
            if (!lj2Var.y()) {
                int i = iy9Var.q;
                iy9Var.k(j, true);
                int i2 = iy9Var.q;
                if (i2 > i) {
                    long r = iy9Var.r();
                    int i3 = 0;
                    while (true) {
                        iy9[] iy9VarArr = lj2Var.E;
                        if (i3 >= iy9VarArr.length) {
                            break;
                        }
                        iy9VarArr[i3].k(r, lj2Var.d[i3]);
                        i3++;
                    }
                }
                int min = Math.min(lj2Var.B(i2, 0), lj2Var.L);
                if (min > 0) {
                    hic.Y(0, min, lj2Var.w);
                    lj2Var.L -= min;
                }
            }
        }
    }

    @Override
    public final long n() {
        lj2[] lj2VarArr;
        if (this.S) {
            boolean z = false;
            for (lj2 lj2Var : this.I) {
                lj2Var.getClass();
                try {
                    boolean z2 = lj2Var.O;
                    lj2Var.O = false;
                    z |= z2;
                } catch (Throwable th) {
                    lj2Var.O = false;
                    throw th;
                }
            }
            lj2[] lj2VarArr2 = this.I;
            int length = lj2VarArr2.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    if (lj2VarArr2[i].z()) {
                        break;
                    }
                    i++;
                } else {
                    this.S = false;
                    for (lj2 lj2Var2 : this.I) {
                        lj2Var2.Q = false;
                    }
                }
            }
            if (z) {
                return this.Q;
            }
            return -9223372036854775807L;
        }
        return -9223372036854775807L;
    }

    @Override
    public final void o(tx6 tx6Var, long j) {
        this.H = tx6Var;
        tx6Var.a(this);
    }

    @Override
    public final s7c q() {
        return this.s;
    }

    @Override
    public final boolean r(xe6 xe6Var) {
        return this.K.r(xe6Var);
    }

    @Override
    public final long s() {
        return this.K.s();
    }

    @Override
    public final void t(vda vdaVar) {
        this.H.t(this);
    }

    @Override
    public final void u(long j) {
        int i;
        lj2[] lj2VarArr = this.I;
        int length = lj2VarArr.length;
        int i2 = 0;
        while (i2 < length) {
            lj2 lj2Var = lj2VarArr[i2];
            if (!lj2Var.r.Z()) {
                long d = this.L.d(this.M);
                iy9 iy9Var = lj2Var.y;
                w2f.p(!lj2Var.r.Z());
                if (!lj2Var.y() && d != -9223372036854775807L && !lj2Var.w.isEmpty()) {
                    nh0 v = lj2Var.v();
                    long j2 = v.x;
                    if (j2 == -9223372036854775807L) {
                        j2 = v.n;
                    }
                    if (j2 > d) {
                        long s = iy9Var.s();
                        if (s > d) {
                            iy9Var.m(Math.max(d, iy9Var.t() + 1));
                            iy9[] iy9VarArr = lj2Var.E;
                            int length2 = iy9VarArr.length;
                            int i3 = 0;
                            while (i3 < length2) {
                                iy9 iy9Var2 = iy9VarArr[i3];
                                iy9Var2.m(Math.max(d, iy9Var2.t() + 1));
                                i3++;
                                i2 = i2;
                            }
                            i = i2;
                            lj2Var.h.B(d, lj2Var.a, s);
                            i2 = i + 1;
                        }
                    }
                }
            }
            i = i2;
            i2 = i + 1;
        }
        this.K.u(j);
    }
}
