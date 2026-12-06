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
public final class h83 implements ly6, mfa {
    public static final Pattern T = Pattern.compile("CC([1-4])=(.+)");
    public static final Pattern U = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    public final cq F;
    public final tt3 G;
    public ky6 H;
    public et2 K;
    public d83 L;
    public int M;
    public List N;
    public boolean P;
    public long Q;
    public final long R;
    public boolean S;
    public final int a;
    public final fj2 b;
    public final nac c;
    public final wt3 d;
    public final lff e;
    public final zfa f;
    public final long h;
    public final hf6 n;
    public final f27 r;
    public final m9c s;
    public final g83[] w;
    public final ol7 x;
    public final an8 y;
    public boolean O = true;
    public qj2[] I = new qj2[0];
    public m74[] J = new m74[0];
    public final IdentityHashMap E = new IdentityHashMap();

    public h83(int i, d83 d83Var, zfa zfaVar, int i2, fj2 fj2Var, nac nacVar, wt3 wt3Var, tt3 tt3Var, lff lffVar, cq cqVar, long j, hf6 hf6Var, f27 f27Var, ol7 ol7Var, in6 in6Var, cn8 cn8Var) {
        String k;
        int i3;
        int[][] iArr;
        boolean[] zArr;
        or4[][] or4VarArr;
        or4[] or4VarArr2;
        yg3 f;
        Integer num;
        fj2 fj2Var2 = fj2Var;
        wt3 wt3Var2 = wt3Var;
        this.a = i;
        this.L = d83Var;
        this.f = zfaVar;
        this.M = i2;
        this.b = fj2Var2;
        this.c = nacVar;
        this.d = wt3Var2;
        this.G = tt3Var;
        this.e = lffVar;
        this.F = cqVar;
        this.h = j;
        this.n = hf6Var;
        this.r = f27Var;
        this.x = ol7Var;
        boolean z = true;
        this.y = new an8(d83Var, in6Var, f27Var);
        int i4 = 0;
        ol7Var.getClass();
        ws5 ws5Var = ys5.b;
        ig9 ig9Var = ig9.e;
        this.K = new et2(ig9Var, ig9Var);
        kd8 b = d83Var.b(i2);
        List list = b.d;
        this.N = list;
        List list2 = b.c;
        int size = list2.size();
        HashMap hashMap = new HashMap(o1f.a(size));
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i5 = 0; i5 < size; i5++) {
            hashMap.put(Long.valueOf(((ha) list2.get(i5)).a), Integer.valueOf(i5));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i5));
            arrayList.add(arrayList2);
            sparseArray.put(i5, arrayList2);
        }
        int i6 = 0;
        while (i6 < size) {
            ha haVar = (ha) list2.get(i6);
            List list3 = haVar.e;
            List list4 = haVar.f;
            boolean z2 = z;
            yg3 f2 = f("http://dashif.org/guidelines/trickmode", list3);
            f2 = f2 == null ? f("http://dashif.org/guidelines/trickmode", list4) : f2;
            int intValue = (f2 == null || (num = (Integer) hashMap.get(Long.valueOf(Long.parseLong(f2.b)))) == null || !b(haVar, (ha) list2.get(num.intValue()))) ? i6 : num.intValue();
            if (intValue == i6 && (f = f("urn:mpeg:dash:adaptation-set-switching:2016", list4)) != null) {
                String str = f.b;
                String str2 = dkc.a;
                String[] split = str.split(",", -1);
                int length = split.length;
                for (int i7 = i4; i7 < length; i7++) {
                    Integer num2 = (Integer) hashMap.get(Long.valueOf(Long.parseLong(split[i7])));
                    if (num2 != null && b(haVar, (ha) list2.get(num2.intValue()))) {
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
            int[] e = oye.e((Collection) arrayList.get(i8));
            iArr2[i8] = e;
            Arrays.sort(e);
        }
        boolean[] zArr2 = new boolean[size2];
        or4[][] or4VarArr3 = new or4[size2];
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
                List list7 = ((ha) list2.get(iArr3[i11])).c;
                iArr = iArr2;
                for (int i12 = 0; i12 < list7.size(); i12++) {
                    if (!((wi9) list7.get(i12)).d.isEmpty()) {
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
                    ha haVar2 = (ha) list2.get(i14);
                    List list8 = ((ha) list2.get(i14)).d;
                    int[] iArr5 = iArr4;
                    int i15 = 0;
                    while (i15 < list8.size()) {
                        yg3 yg3Var = (yg3) list8.get(i15);
                        zArr = zArr2;
                        or4VarArr = or4VarArr3;
                        if ("urn:scte:dash:cc:cea-608:2015".equals(yg3Var.a)) {
                            nr4 nr4Var = new nr4();
                            nr4Var.s = al7.n("application/cea-608");
                            nr4Var.a = ez6.p(new StringBuilder(), haVar2.a, ":cea608");
                            or4VarArr2 = u(yg3Var, T, new or4(nr4Var));
                            break;
                        } else if ("urn:scte:dash:cc:cea-708:2015".equals(yg3Var.a)) {
                            nr4 nr4Var2 = new nr4();
                            nr4Var2.s = al7.n("application/cea-708");
                            nr4Var2.a = ez6.p(new StringBuilder(), haVar2.a, ":cea708");
                            or4VarArr2 = u(yg3Var, U, new or4(nr4Var2));
                            break;
                        } else {
                            i15++;
                            or4VarArr3 = or4VarArr;
                            zArr2 = zArr;
                        }
                    }
                    i13++;
                    iArr4 = iArr5;
                } else {
                    zArr = zArr2;
                    or4VarArr = or4VarArr3;
                    or4VarArr2 = new or4[0];
                    break;
                }
            }
            or4VarArr[i9] = or4VarArr2;
            i10 += or4VarArr2.length;
            i9++;
            or4VarArr3 = or4VarArr;
            iArr2 = iArr;
            zArr2 = zArr;
        }
        int[][] iArr6 = iArr2;
        boolean[] zArr3 = zArr2;
        or4[][] or4VarArr4 = or4VarArr3;
        int size3 = list.size() + i10 + size2;
        l9c[] l9cVarArr = new l9c[size3];
        g83[] g83VarArr = new g83[size3];
        int i16 = 0;
        int i17 = 0;
        while (i17 < size2) {
            int[] iArr7 = iArr6[i17];
            ArrayList arrayList3 = new ArrayList();
            for (int i18 : iArr7) {
                arrayList3.addAll(((ha) list2.get(i18)).c);
            }
            int size4 = arrayList3.size();
            or4[] or4VarArr5 = new or4[size4];
            int i19 = 0;
            while (i19 < size4) {
                int i20 = size2;
                or4 or4Var = ((wi9) arrayList3.get(i19)).a;
                int i21 = i16;
                nr4 a = or4Var.a();
                a.W = wt3Var2.w(or4Var);
                or4VarArr5[i19] = new or4(a);
                i19++;
                size2 = i20;
                i16 = i21;
            }
            int i22 = size2;
            int i23 = i16;
            ha haVar3 = (ha) list2.get(iArr7[0]);
            long j2 = haVar3.a;
            if (j2 != -1) {
                k = Long.toString(j2);
            } else {
                k = to9.k(i17, "unset:");
            }
            int i24 = i23 + 1;
            if (zArr3[i17]) {
                i3 = i23 + 2;
            } else {
                i3 = i24;
                i24 = -1;
            }
            int i25 = or4VarArr4[i17].length != 0 ? i3 : -1;
            m(fj2Var2, or4VarArr5);
            List list9 = list2;
            l9cVarArr[i23] = new l9c(k, or4VarArr5);
            int i26 = i23;
            g83VarArr[i26] = new g83(haVar3.b, 0, iArr7, i23, i24, i25, or4VarArr4[i17].length, -1, null);
            int i27 = -1;
            if (i24 != -1) {
                String o = xg4.o(k, ":emsg");
                nr4 nr4Var3 = new nr4();
                nr4Var3.a = o;
                nr4Var3.s = al7.n("application/x-emsg");
                nr4Var3.m = k;
                or4[] or4VarArr6 = new or4[z3];
                or4VarArr6[0] = new or4(nr4Var3);
                l9cVarArr[i24] = new l9c(o, or4VarArr6);
                g83 g83Var = new g83(5, 1, iArr7, i26, -1, -1, -1, -1, null);
                i26 = i26;
                g83VarArr[i24] = g83Var;
                i27 = -1;
            }
            if (i25 != i27) {
                or4[] or4VarArr7 = or4VarArr4[i17];
                m(fj2Var2, or4VarArr7);
                int i28 = 0;
                while (i28 < or4VarArr7.length) {
                    or4 or4Var2 = or4VarArr7[i28];
                    or4[] or4VarArr8 = or4VarArr4[i17];
                    nr4 a2 = or4Var2.a();
                    a2.m = k;
                    int i29 = i26;
                    or4VarArr8[i28] = new or4(a2);
                    g83VarArr[i25] = new g83(3, 1, iArr7, i29, -1, -1, -1, -1, or4Var2);
                    l9cVarArr[i25] = new l9c(k + ":cc:" + i28, or4VarArr4[i17][i28]);
                    i25++;
                    i28++;
                    i26 = i29;
                }
                i3 += or4VarArr7.length;
            }
            i16 = i3;
            i17++;
            size2 = i22;
            fj2Var2 = fj2Var;
            wt3Var2 = wt3Var;
            list2 = list9;
            z3 = true;
        }
        int i30 = 0;
        while (i30 < list.size()) {
            n74 n74Var = (n74) list.get(i30);
            nr4 nr4Var4 = new nr4();
            nr4Var4.a = n74Var.a();
            nr4Var4.s = al7.n("application/x-emsg");
            l9cVarArr[i16] = new l9c(n74Var.a() + ":" + i30, new or4(nr4Var4));
            g83VarArr[i16] = new g83(5, 2, new int[0], -1, -1, -1, -1, i30, null);
            i30++;
            i16++;
        }
        Pair create = Pair.create(new m9c(l9cVarArr), g83VarArr);
        this.s = (m9c) create.first;
        this.w = (g83[]) create.second;
        this.R = Long.MIN_VALUE;
    }

    public static boolean b(ha haVar, ha haVar2) {
        int i = haVar.b;
        List list = haVar.c;
        int i2 = haVar2.b;
        List list2 = haVar2.c;
        if (i == i2) {
            if (!list.isEmpty() && !list2.isEmpty()) {
                or4 or4Var = ((wi9) list.get(0)).a;
                or4 or4Var2 = ((wi9) list2.get(0)).a;
                int i3 = or4Var.f & (-16385);
                int i4 = or4Var2.f & (-16385);
                if (Objects.equals(or4Var.d, or4Var2.d) && i3 == i4) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public static yg3 f(String str, List list) {
        for (int i = 0; i < list.size(); i++) {
            yg3 yg3Var = (yg3) list.get(i);
            if (str.equals(yg3Var.a)) {
                return yg3Var;
            }
        }
        return null;
    }

    public static void m(fj2 fj2Var, or4[] or4VarArr) {
        String str;
        for (int i = 0; i < or4VarArr.length; i++) {
            or4 or4Var = or4VarArr[i];
            r41 r41Var = (r41) fj2Var.c;
            if (r41Var.b && ((grf) r41Var.c).j(or4Var)) {
                nr4 a = or4Var.a();
                String str2 = or4Var.l;
                a.s = al7.n("application/x-media3-cues");
                a.T = ((grf) r41Var.c).y(or4Var);
                StringBuilder sb = new StringBuilder();
                sb.append(or4Var.t);
                if (str2 != null) {
                    str = " ".concat(str2);
                } else {
                    str = "";
                }
                sb.append(str);
                a.k = sb.toString();
                a.x = Long.MAX_VALUE;
                or4Var = new or4(a);
            }
            or4VarArr[i] = or4Var;
        }
    }

    public static or4[] u(yg3 yg3Var, Pattern pattern, or4 or4Var) {
        String str = yg3Var.b;
        if (str == null) {
            return new or4[]{or4Var};
        }
        String str2 = dkc.a;
        String[] split = str.split(";", -1);
        or4[] or4VarArr = new or4[split.length];
        for (int i = 0; i < split.length; i++) {
            Matcher matcher = pattern.matcher(split[i]);
            if (!matcher.matches()) {
                return new or4[]{or4Var};
            }
            int parseInt = Integer.parseInt(matcher.group(1));
            nr4 a = or4Var.a();
            a.a = or4Var.a + ":" + parseInt;
            a.S = parseInt;
            a.d = matcher.group(2);
            or4VarArr[i] = new or4(a);
        }
        return or4VarArr;
    }

    @Override
    public final long c(defpackage.j94[] r37, boolean[] r38, defpackage.c0a[] r39, boolean[] r40, long r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h83.c(j94[], boolean[], c0a[], boolean[], long):long");
    }

    @Override
    public final void d() {
        this.P = true;
    }

    @Override
    public final boolean e() {
        return this.K.e();
    }

    @Override
    public final long g() {
        return this.K.g();
    }

    @Override
    public final long h(long r19, defpackage.d6a r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h83.h(long, d6a):long");
    }

    public final int i(int[] iArr, int i) {
        int i2 = iArr[i];
        if (i2 != -1) {
            g83[] g83VarArr = this.w;
            int i3 = g83VarArr[i2].e;
            for (int i4 = 0; i4 < iArr.length; i4++) {
                int i5 = iArr[i4];
                if (i5 == i3 && g83VarArr[i5].c == 0) {
                    return i4;
                }
            }
        }
        return -1;
    }

    @Override
    public final void j() {
        this.n.f();
    }

    @Override
    public final long k(long j) {
        long j2;
        int i;
        sh0 sh0Var;
        boolean z;
        boolean J;
        int i2;
        boolean z2;
        sh0 sh0Var2;
        qj2[] qj2VarArr = this.I;
        int length = qj2VarArr.length;
        boolean z3 = false;
        int i3 = 0;
        while (i3 < length) {
            qj2 qj2Var = qj2VarArr[i3];
            a0a[] a0aVarArr = qj2Var.E;
            a0a a0aVar = qj2Var.y;
            f27 f27Var = qj2Var.r;
            ?? r14 = qj2Var.w;
            qj2Var.K = j;
            qj2Var.N = z3;
            qj2Var.O = z3;
            if (qj2Var.y()) {
                qj2Var.J = j;
                z2 = z3;
                i = i3;
            } else {
                ?? r15 = z3;
                while (true) {
                    if (r15 < r14.size()) {
                        sh0Var = (sh0) r14.get(r15);
                        int i4 = (sh0Var.h > j ? 1 : (sh0Var.h == j ? 0 : -1));
                        i = i3;
                        if (i4 == 0 && sh0Var.w == -9223372036854775807L) {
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
                sh0Var = null;
                if (sh0Var != null) {
                    J = a0aVar.I(sh0Var.e(0));
                } else {
                    long g = qj2Var.g();
                    if (g != Long.MIN_VALUE && j >= g) {
                        z = false;
                    } else {
                        z = true;
                    }
                    J = a0aVar.J(j, z);
                }
                if (J && (sh0Var2 = qj2Var.M) != null) {
                    i2 = 0;
                    if (sh0Var2.e(0) <= a0aVar.v()) {
                        J = false;
                    }
                } else {
                    i2 = 0;
                }
                if (J) {
                    qj2Var.L = qj2Var.B(a0aVar.v(), i2);
                    for (a0a a0aVar2 : a0aVarArr) {
                        a0aVar2.J(j, true);
                    }
                } else {
                    qj2Var.J = j;
                    qj2Var.S = false;
                    r14.clear();
                    qj2Var.L = 0;
                    if (f27Var.Z()) {
                        a0aVar.l();
                        for (a0a a0aVar3 : a0aVarArr) {
                            a0aVar3.l();
                        }
                        f27Var.t();
                    } else {
                        f27Var.d = null;
                        z2 = false;
                        a0aVar.G(false);
                        for (a0a a0aVar4 : qj2Var.E) {
                            a0aVar4.G(false);
                        }
                    }
                }
                z2 = false;
            }
            i3 = i + 1;
            z3 = z2;
        }
        m74[] m74VarArr = this.J;
        int length2 = m74VarArr.length;
        for (int i5 = z3; i5 < length2; i5++) {
            m74 m74Var = m74VarArr[i5];
            int b = dkc.b(m74Var.c, j, true);
            m74Var.h = b;
            if (m74Var.d && b == m74Var.c.length) {
                j2 = j;
            } else {
                j2 = -9223372036854775807L;
            }
            m74Var.n = j2;
        }
        return j;
    }

    @Override
    public final void l(long j) {
        qj2[] qj2VarArr;
        for (qj2 qj2Var : this.I) {
            a0a a0aVar = qj2Var.y;
            if (!qj2Var.y()) {
                int i = a0aVar.q;
                a0aVar.k(j, true);
                int i2 = a0aVar.q;
                if (i2 > i) {
                    long r = a0aVar.r();
                    int i3 = 0;
                    while (true) {
                        a0a[] a0aVarArr = qj2Var.E;
                        if (i3 >= a0aVarArr.length) {
                            break;
                        }
                        a0aVarArr[i3].k(r, qj2Var.d[i3]);
                        i3++;
                    }
                }
                int min = Math.min(qj2Var.B(i2, 0), qj2Var.L);
                if (min > 0) {
                    dkc.Y(0, min, qj2Var.w);
                    qj2Var.L -= min;
                }
            }
        }
    }

    @Override
    public final long n() {
        qj2[] qj2VarArr;
        if (this.S) {
            boolean z = false;
            for (qj2 qj2Var : this.I) {
                qj2Var.getClass();
                try {
                    boolean z2 = qj2Var.O;
                    qj2Var.O = false;
                    z |= z2;
                } catch (Throwable th) {
                    qj2Var.O = false;
                    throw th;
                }
            }
            qj2[] qj2VarArr2 = this.I;
            int length = qj2VarArr2.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    if (qj2VarArr2[i].z()) {
                        break;
                    }
                    i++;
                } else {
                    this.S = false;
                    for (qj2 qj2Var2 : this.I) {
                        qj2Var2.Q = false;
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
    public final void o(ky6 ky6Var, long j) {
        this.H = ky6Var;
        ky6Var.a(this);
    }

    @Override
    public final m9c p() {
        return this.s;
    }

    @Override
    public final void q(nfa nfaVar) {
        this.H.q(this);
    }

    @Override
    public final boolean r(nf6 nf6Var) {
        return this.K.r(nf6Var);
    }

    @Override
    public final long s() {
        return this.K.s();
    }

    @Override
    public final void t(long j) {
        int i;
        qj2[] qj2VarArr = this.I;
        int length = qj2VarArr.length;
        int i2 = 0;
        while (i2 < length) {
            qj2 qj2Var = qj2VarArr[i2];
            if (!qj2Var.r.Z()) {
                long d = this.L.d(this.M);
                a0a a0aVar = qj2Var.y;
                u4f.p(!qj2Var.r.Z());
                if (!qj2Var.y() && d != -9223372036854775807L && !qj2Var.w.isEmpty()) {
                    sh0 v = qj2Var.v();
                    long j2 = v.x;
                    if (j2 == -9223372036854775807L) {
                        j2 = v.n;
                    }
                    if (j2 > d) {
                        long s = a0aVar.s();
                        if (s > d) {
                            a0aVar.m(Math.max(d, a0aVar.t() + 1));
                            a0a[] a0aVarArr = qj2Var.E;
                            int length2 = a0aVarArr.length;
                            int i3 = 0;
                            while (i3 < length2) {
                                a0a a0aVar2 = a0aVarArr[i3];
                                a0aVar2.m(Math.max(d, a0aVar2.t() + 1));
                                i3++;
                                i2 = i2;
                            }
                            i = i2;
                            qj2Var.h.C(d, qj2Var.a, s);
                            i2 = i + 1;
                        }
                    }
                }
            }
            i = i2;
            i2 = i + 1;
        }
        this.K.t(j);
    }
}
