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
public final class m83 implements qz6, hga {
    public static final Pattern T = Pattern.compile("CC([1-4])=(.+)");
    public static final Pattern U = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    public final jq F;
    public final xt3 G;
    public pz6 H;
    public jt2 K;
    public i83 L;
    public int M;
    public List N;
    public boolean P;
    public long Q;
    public final long R;
    public boolean S;
    public final int a;
    public final jj2 b;
    public final hbc c;
    public final au3 d;
    public final egf e;
    public final uga f;
    public final long h;
    public final mg6 n;
    public final j37 r;
    public final gac s;
    public final l83[] w;
    public final um7 x;
    public final ho8 y;
    public boolean O = true;
    public uj2[] I = new uj2[0];
    public q74[] J = new q74[0];
    public final IdentityHashMap E = new IdentityHashMap();

    public m83(int i, i83 i83Var, uga ugaVar, int i2, jj2 jj2Var, hbc hbcVar, au3 au3Var, xt3 xt3Var, egf egfVar, jq jqVar, long j, mg6 mg6Var, j37 j37Var, um7 um7Var, oo6 oo6Var, jo8 jo8Var) {
        String k;
        int i3;
        int[][] iArr;
        boolean[] zArr;
        ur4[][] ur4VarArr;
        ur4[] ur4VarArr2;
        dh3 f;
        Integer num;
        jj2 jj2Var2 = jj2Var;
        au3 au3Var2 = au3Var;
        this.a = i;
        this.L = i83Var;
        this.f = ugaVar;
        this.M = i2;
        this.b = jj2Var2;
        this.c = hbcVar;
        this.d = au3Var2;
        this.G = xt3Var;
        this.e = egfVar;
        this.F = jqVar;
        this.h = j;
        this.n = mg6Var;
        this.r = j37Var;
        this.x = um7Var;
        boolean z = true;
        this.y = new ho8(i83Var, oo6Var, j37Var);
        int i4 = 0;
        um7Var.getClass();
        au5 au5Var = cu5.b;
        mh9 mh9Var = mh9.e;
        this.K = new jt2(mh9Var, mh9Var);
        pe8 b = i83Var.b(i2);
        List list = b.d;
        this.N = list;
        List list2 = b.c;
        int size = list2.size();
        HashMap hashMap = new HashMap(j2f.a(size));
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
            dh3 f2 = f("http://dashif.org/guidelines/trickmode", list3);
            f2 = f2 == null ? f("http://dashif.org/guidelines/trickmode", list4) : f2;
            int intValue = (f2 == null || (num = (Integer) hashMap.get(Long.valueOf(Long.parseLong(f2.b)))) == null || !b(haVar, (ha) list2.get(num.intValue()))) ? i6 : num.intValue();
            if (intValue == i6 && (f = f("urn:mpeg:dash:adaptation-set-switching:2016", list4)) != null) {
                String str = f.b;
                String str2 = wkc.a;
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
            int[] e = jze.e((Collection) arrayList.get(i8));
            iArr2[i8] = e;
            Arrays.sort(e);
        }
        boolean[] zArr2 = new boolean[size2];
        ur4[][] ur4VarArr3 = new ur4[size2];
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
                    if (!((ak9) list7.get(i12)).d.isEmpty()) {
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
                        dh3 dh3Var = (dh3) list8.get(i15);
                        zArr = zArr2;
                        ur4VarArr = ur4VarArr3;
                        if ("urn:scte:dash:cc:cea-608:2015".equals(dh3Var.a)) {
                            tr4 tr4Var = new tr4();
                            tr4Var.s = gm7.n("application/cea-608");
                            tr4Var.a = j07.p(new StringBuilder(), haVar2.a, ":cea608");
                            ur4VarArr2 = n(dh3Var, T, new ur4(tr4Var));
                            break;
                        } else if ("urn:scte:dash:cc:cea-708:2015".equals(dh3Var.a)) {
                            tr4 tr4Var2 = new tr4();
                            tr4Var2.s = gm7.n("application/cea-708");
                            tr4Var2.a = j07.p(new StringBuilder(), haVar2.a, ":cea708");
                            ur4VarArr2 = n(dh3Var, U, new ur4(tr4Var2));
                            break;
                        } else {
                            i15++;
                            ur4VarArr3 = ur4VarArr;
                            zArr2 = zArr;
                        }
                    }
                    i13++;
                    iArr4 = iArr5;
                } else {
                    zArr = zArr2;
                    ur4VarArr = ur4VarArr3;
                    ur4VarArr2 = new ur4[0];
                    break;
                }
            }
            ur4VarArr[i9] = ur4VarArr2;
            i10 += ur4VarArr2.length;
            i9++;
            ur4VarArr3 = ur4VarArr;
            iArr2 = iArr;
            zArr2 = zArr;
        }
        int[][] iArr6 = iArr2;
        boolean[] zArr3 = zArr2;
        ur4[][] ur4VarArr4 = ur4VarArr3;
        int size3 = list.size() + i10 + size2;
        fac[] facVarArr = new fac[size3];
        l83[] l83VarArr = new l83[size3];
        int i16 = 0;
        int i17 = 0;
        while (i17 < size2) {
            int[] iArr7 = iArr6[i17];
            ArrayList arrayList3 = new ArrayList();
            for (int i18 : iArr7) {
                arrayList3.addAll(((ha) list2.get(i18)).c);
            }
            int size4 = arrayList3.size();
            ur4[] ur4VarArr5 = new ur4[size4];
            int i19 = 0;
            while (i19 < size4) {
                int i20 = size2;
                ur4 ur4Var = ((ak9) arrayList3.get(i19)).a;
                int i21 = i16;
                tr4 a = ur4Var.a();
                a.W = au3Var2.x(ur4Var);
                ur4VarArr5[i19] = new ur4(a);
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
                k = op9.k(i17, "unset:");
            }
            int i24 = i23 + 1;
            if (zArr3[i17]) {
                i3 = i23 + 2;
            } else {
                i3 = i24;
                i24 = -1;
            }
            int i25 = ur4VarArr4[i17].length != 0 ? i3 : -1;
            j(jj2Var2, ur4VarArr5);
            List list9 = list2;
            facVarArr[i23] = new fac(k, ur4VarArr5);
            int i26 = i23;
            l83VarArr[i26] = new l83(haVar3.b, 0, iArr7, i23, i24, i25, ur4VarArr4[i17].length, -1, null);
            int i27 = -1;
            if (i24 != -1) {
                String o = bh4.o(k, ":emsg");
                tr4 tr4Var3 = new tr4();
                tr4Var3.a = o;
                tr4Var3.s = gm7.n("application/x-emsg");
                tr4Var3.m = k;
                ur4[] ur4VarArr6 = new ur4[z3];
                ur4VarArr6[0] = new ur4(tr4Var3);
                facVarArr[i24] = new fac(o, ur4VarArr6);
                l83 l83Var = new l83(5, 1, iArr7, i26, -1, -1, -1, -1, null);
                i26 = i26;
                l83VarArr[i24] = l83Var;
                i27 = -1;
            }
            if (i25 != i27) {
                ur4[] ur4VarArr7 = ur4VarArr4[i17];
                j(jj2Var2, ur4VarArr7);
                int i28 = 0;
                while (i28 < ur4VarArr7.length) {
                    ur4 ur4Var2 = ur4VarArr7[i28];
                    ur4[] ur4VarArr8 = ur4VarArr4[i17];
                    tr4 a2 = ur4Var2.a();
                    a2.m = k;
                    int i29 = i26;
                    ur4VarArr8[i28] = new ur4(a2);
                    l83VarArr[i25] = new l83(3, 1, iArr7, i29, -1, -1, -1, -1, ur4Var2);
                    facVarArr[i25] = new fac(k + ":cc:" + i28, ur4VarArr4[i17][i28]);
                    i25++;
                    i28++;
                    i26 = i29;
                }
                i3 += ur4VarArr7.length;
            }
            i16 = i3;
            i17++;
            size2 = i22;
            jj2Var2 = jj2Var;
            au3Var2 = au3Var;
            list2 = list9;
            z3 = true;
        }
        int i30 = 0;
        while (i30 < list.size()) {
            r74 r74Var = (r74) list.get(i30);
            tr4 tr4Var4 = new tr4();
            tr4Var4.a = r74Var.a();
            tr4Var4.s = gm7.n("application/x-emsg");
            facVarArr[i16] = new fac(r74Var.a() + ":" + i30, new ur4(tr4Var4));
            l83VarArr[i16] = new l83(5, 2, new int[0], -1, -1, -1, -1, i30, null);
            i30++;
            i16++;
        }
        Pair create = Pair.create(new gac(facVarArr), l83VarArr);
        this.s = (gac) create.first;
        this.w = (l83[]) create.second;
        this.R = Long.MIN_VALUE;
    }

    public static boolean b(ha haVar, ha haVar2) {
        int i = haVar.b;
        List list = haVar.c;
        int i2 = haVar2.b;
        List list2 = haVar2.c;
        if (i == i2) {
            if (!list.isEmpty() && !list2.isEmpty()) {
                ur4 ur4Var = ((ak9) list.get(0)).a;
                ur4 ur4Var2 = ((ak9) list2.get(0)).a;
                int i3 = ur4Var.f & (-16385);
                int i4 = ur4Var2.f & (-16385);
                if (Objects.equals(ur4Var.d, ur4Var2.d) && i3 == i4) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public static dh3 f(String str, List list) {
        for (int i = 0; i < list.size(); i++) {
            dh3 dh3Var = (dh3) list.get(i);
            if (str.equals(dh3Var.a)) {
                return dh3Var;
            }
        }
        return null;
    }

    public static void j(jj2 jj2Var, ur4[] ur4VarArr) {
        String str;
        for (int i = 0; i < ur4VarArr.length; i++) {
            ur4 ur4Var = ur4VarArr[i];
            w41 w41Var = (w41) jj2Var.c;
            if (w41Var.b && ((zrf) w41Var.c).j(ur4Var)) {
                tr4 a = ur4Var.a();
                String str2 = ur4Var.l;
                a.s = gm7.n("application/x-media3-cues");
                a.T = ((zrf) w41Var.c).A(ur4Var);
                StringBuilder sb = new StringBuilder();
                sb.append(ur4Var.t);
                if (str2 != null) {
                    str = " ".concat(str2);
                } else {
                    str = "";
                }
                sb.append(str);
                a.k = sb.toString();
                a.x = Long.MAX_VALUE;
                ur4Var = new ur4(a);
            }
            ur4VarArr[i] = ur4Var;
        }
    }

    public static ur4[] n(dh3 dh3Var, Pattern pattern, ur4 ur4Var) {
        String str = dh3Var.b;
        if (str == null) {
            return new ur4[]{ur4Var};
        }
        String str2 = wkc.a;
        String[] split = str.split(";", -1);
        ur4[] ur4VarArr = new ur4[split.length];
        for (int i = 0; i < split.length; i++) {
            Matcher matcher = pattern.matcher(split[i]);
            if (!matcher.matches()) {
                return new ur4[]{ur4Var};
            }
            int parseInt = Integer.parseInt(matcher.group(1));
            tr4 a = ur4Var.a();
            a.a = ur4Var.a + ":" + parseInt;
            a.S = parseInt;
            a.d = matcher.group(2);
            ur4VarArr[i] = new ur4(a);
        }
        return ur4VarArr;
    }

    @Override
    public final long c(defpackage.n94[] r37, boolean[] r38, defpackage.x0a[] r39, boolean[] r40, long r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m83.c(n94[], boolean[], x0a[], boolean[], long):long");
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

    public final int h(int[] iArr, int i) {
        int i2 = iArr[i];
        if (i2 != -1) {
            l83[] l83VarArr = this.w;
            int i3 = l83VarArr[i2].e;
            for (int i4 = 0; i4 < iArr.length; i4++) {
                int i5 = iArr[i4];
                if (i5 == i3 && l83VarArr[i5].c == 0) {
                    return i4;
                }
            }
        }
        return -1;
    }

    @Override
    public final long i(long r19, defpackage.x6a r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m83.i(long, x6a):long");
    }

    @Override
    public final void k() {
        this.n.f();
    }

    @Override
    public final long l(long j) {
        long j2;
        int i;
        yh0 yh0Var;
        boolean z;
        boolean J;
        int i2;
        boolean z2;
        yh0 yh0Var2;
        uj2[] uj2VarArr = this.I;
        int length = uj2VarArr.length;
        boolean z3 = false;
        int i3 = 0;
        while (i3 < length) {
            uj2 uj2Var = uj2VarArr[i3];
            v0a[] v0aVarArr = uj2Var.E;
            v0a v0aVar = uj2Var.y;
            j37 j37Var = uj2Var.r;
            ?? r14 = uj2Var.w;
            uj2Var.K = j;
            uj2Var.N = z3;
            uj2Var.O = z3;
            if (uj2Var.y()) {
                uj2Var.J = j;
                z2 = z3;
                i = i3;
            } else {
                ?? r15 = z3;
                while (true) {
                    if (r15 < r14.size()) {
                        yh0Var = (yh0) r14.get(r15);
                        int i4 = (yh0Var.h > j ? 1 : (yh0Var.h == j ? 0 : -1));
                        i = i3;
                        if (i4 == 0 && yh0Var.w == -9223372036854775807L) {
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
                yh0Var = null;
                if (yh0Var != null) {
                    J = v0aVar.I(yh0Var.e(0));
                } else {
                    long g = uj2Var.g();
                    if (g != Long.MIN_VALUE && j >= g) {
                        z = false;
                    } else {
                        z = true;
                    }
                    J = v0aVar.J(j, z);
                }
                if (J && (yh0Var2 = uj2Var.M) != null) {
                    i2 = 0;
                    if (yh0Var2.e(0) <= v0aVar.v()) {
                        J = false;
                    }
                } else {
                    i2 = 0;
                }
                if (J) {
                    uj2Var.L = uj2Var.B(v0aVar.v(), i2);
                    for (v0a v0aVar2 : v0aVarArr) {
                        v0aVar2.J(j, true);
                    }
                } else {
                    uj2Var.J = j;
                    uj2Var.S = false;
                    r14.clear();
                    uj2Var.L = 0;
                    if (j37Var.c0()) {
                        v0aVar.l();
                        for (v0a v0aVar3 : v0aVarArr) {
                            v0aVar3.l();
                        }
                        j37Var.u();
                    } else {
                        j37Var.d = null;
                        z2 = false;
                        v0aVar.G(false);
                        for (v0a v0aVar4 : uj2Var.E) {
                            v0aVar4.G(false);
                        }
                    }
                }
                z2 = false;
            }
            i3 = i + 1;
            z3 = z2;
        }
        q74[] q74VarArr = this.J;
        int length2 = q74VarArr.length;
        for (int i5 = z3; i5 < length2; i5++) {
            q74 q74Var = q74VarArr[i5];
            int b = wkc.b(q74Var.c, j, true);
            q74Var.h = b;
            if (q74Var.d && b == q74Var.c.length) {
                j2 = j;
            } else {
                j2 = -9223372036854775807L;
            }
            q74Var.n = j2;
        }
        return j;
    }

    @Override
    public final void m(long j) {
        uj2[] uj2VarArr;
        for (uj2 uj2Var : this.I) {
            v0a v0aVar = uj2Var.y;
            if (!uj2Var.y()) {
                int i = v0aVar.q;
                v0aVar.k(j, true);
                int i2 = v0aVar.q;
                if (i2 > i) {
                    long r = v0aVar.r();
                    int i3 = 0;
                    while (true) {
                        v0a[] v0aVarArr = uj2Var.E;
                        if (i3 >= v0aVarArr.length) {
                            break;
                        }
                        v0aVarArr[i3].k(r, uj2Var.d[i3]);
                        i3++;
                    }
                }
                int min = Math.min(uj2Var.B(i2, 0), uj2Var.L);
                if (min > 0) {
                    wkc.Y(0, min, uj2Var.w);
                    uj2Var.L -= min;
                }
            }
        }
    }

    @Override
    public final void o(iga igaVar) {
        this.H.o(this);
    }

    @Override
    public final long p() {
        uj2[] uj2VarArr;
        if (this.S) {
            boolean z = false;
            for (uj2 uj2Var : this.I) {
                uj2Var.getClass();
                try {
                    boolean z2 = uj2Var.O;
                    uj2Var.O = false;
                    z |= z2;
                } catch (Throwable th) {
                    uj2Var.O = false;
                    throw th;
                }
            }
            uj2[] uj2VarArr2 = this.I;
            int length = uj2VarArr2.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    if (uj2VarArr2[i].z()) {
                        break;
                    }
                    i++;
                } else {
                    this.S = false;
                    for (uj2 uj2Var2 : this.I) {
                        uj2Var2.Q = false;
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
    public final void q(pz6 pz6Var, long j) {
        this.H = pz6Var;
        pz6Var.a(this);
    }

    @Override
    public final gac r() {
        return this.s;
    }

    @Override
    public final boolean s(sg6 sg6Var) {
        return this.K.s(sg6Var);
    }

    @Override
    public final long t() {
        return this.K.t();
    }

    @Override
    public final void u(long j) {
        int i;
        uj2[] uj2VarArr = this.I;
        int length = uj2VarArr.length;
        int i2 = 0;
        while (i2 < length) {
            uj2 uj2Var = uj2VarArr[i2];
            if (!uj2Var.r.c0()) {
                long d = this.L.d(this.M);
                v0a v0aVar = uj2Var.y;
                p5f.p(!uj2Var.r.c0());
                if (!uj2Var.y() && d != -9223372036854775807L && !uj2Var.w.isEmpty()) {
                    yh0 w = uj2Var.w();
                    long j2 = w.x;
                    if (j2 == -9223372036854775807L) {
                        j2 = w.n;
                    }
                    if (j2 > d) {
                        long s = v0aVar.s();
                        if (s > d) {
                            v0aVar.m(Math.max(d, v0aVar.t() + 1));
                            v0a[] v0aVarArr = uj2Var.E;
                            int length2 = v0aVarArr.length;
                            int i3 = 0;
                            while (i3 < length2) {
                                v0a v0aVar2 = v0aVarArr[i3];
                                v0aVar2.m(Math.max(d, v0aVar2.t() + 1));
                                i3++;
                                i2 = i2;
                            }
                            i = i2;
                            uj2Var.h.B(d, uj2Var.a, s);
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
