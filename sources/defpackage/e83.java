package defpackage;

import android.util.Pair;
import android.util.SparseArray;
import j$.util.Objects;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class e83 implements m17, hia {
    public static final Pattern W = Pattern.compile("CC([1-4])=(.+)");
    public static final Pattern X = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    public final wq I;
    public final cv3 J;
    public l17 K;
    public gt2 N;
    public a83 O;
    public int P;
    public List Q;
    public boolean S;
    public long T;
    public long U;
    public boolean V;
    public final int a;
    public final c57 b;
    public final b1f c;
    public final fv3 d;
    public final d8i e;
    public final zia f;
    public final long h;
    public final qh6 n;
    public final cl2 r;
    public final b0f s;
    public final d83[] w;
    public final lo7 x;
    public final kq8 y;
    public boolean R = true;
    public rj2[] L = new rj2[0];
    public o84[] M = new o84[0];
    public final IdentityHashMap H = new IdentityHashMap();

    public e83(int i, a83 a83Var, zia ziaVar, int i2, c57 c57Var, b1f b1fVar, fv3 fv3Var, cv3 cv3Var, d8i d8iVar, wq wqVar, long j, qh6 qh6Var, cl2 cl2Var, lo7 lo7Var, j75 j75Var, mq8 mq8Var) {
        String j2;
        int i3;
        int[][] iArr;
        boolean[] zArr;
        et4[][] et4VarArr;
        et4[] et4VarArr2;
        fi3 c;
        Integer num;
        c57 c57Var2 = c57Var;
        fv3 fv3Var2 = fv3Var;
        this.a = i;
        this.O = a83Var;
        this.f = ziaVar;
        this.P = i2;
        this.b = c57Var2;
        this.c = b1fVar;
        this.d = fv3Var2;
        this.J = cv3Var;
        this.e = d8iVar;
        this.I = wqVar;
        this.h = j;
        this.n = qh6Var;
        this.r = cl2Var;
        this.x = lo7Var;
        boolean z = true;
        this.y = new kq8(a83Var, j75Var, cl2Var);
        int i4 = 0;
        lo7Var.getClass();
        yr4 yr4Var = fv5.b;
        gj9 gj9Var = gj9.e;
        this.N = new gt2(gj9Var, gj9Var);
        ah8 b = a83Var.b(i2);
        List list = b.d;
        this.Q = list;
        List list2 = b.c;
        int size = list2.size();
        HashMap hashMap = new HashMap(zuh.a(size));
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i5 = 0; i5 < size; i5++) {
            hashMap.put(Long.valueOf(((ga) list2.get(i5)).a), Integer.valueOf(i5));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i5));
            arrayList.add(arrayList2);
            sparseArray.put(i5, arrayList2);
        }
        int i6 = 0;
        while (i6 < size) {
            ga gaVar = (ga) list2.get(i6);
            List list3 = gaVar.e;
            List list4 = gaVar.f;
            boolean z2 = z;
            fi3 c2 = c("http://dashif.org/guidelines/trickmode", list3);
            c2 = c2 == null ? c("http://dashif.org/guidelines/trickmode", list4) : c2;
            int intValue = (c2 == null || (num = (Integer) hashMap.get(Long.valueOf(Long.parseLong(c2.b)))) == null || !a(gaVar, (ga) list2.get(num.intValue()))) ? i6 : num.intValue();
            if (intValue == i6 && (c = c("urn:mpeg:dash:adaptation-set-switching:2016", list4)) != null) {
                String str = c.b;
                String str2 = lbf.a;
                String[] split = str.split(",", -1);
                int length = split.length;
                for (int i7 = i4; i7 < length; i7++) {
                    Integer num2 = (Integer) hashMap.get(Long.valueOf(Long.parseLong(split[i7])));
                    if (num2 != null && a(gaVar, (ga) list2.get(num2.intValue()))) {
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
            int[] f = xsh.f((Collection) arrayList.get(i8));
            iArr2[i8] = f;
            Arrays.sort(f);
        }
        boolean[] zArr2 = new boolean[size2];
        et4[][] et4VarArr3 = new et4[size2];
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
                List list7 = ((ga) list2.get(iArr3[i11])).c;
                iArr = iArr2;
                for (int i12 = 0; i12 < list7.size(); i12++) {
                    if (!((tl9) list7.get(i12)).d.isEmpty()) {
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
                    ga gaVar2 = (ga) list2.get(i14);
                    List list8 = ((ga) list2.get(i14)).d;
                    int[] iArr5 = iArr4;
                    int i15 = 0;
                    while (i15 < list8.size()) {
                        fi3 fi3Var = (fi3) list8.get(i15);
                        zArr = zArr2;
                        et4VarArr = et4VarArr3;
                        if ("urn:scte:dash:cc:cea-608:2015".equals(fi3Var.a)) {
                            dt4 dt4Var = new dt4();
                            dt4Var.s = xn7.n("application/cea-608");
                            dt4Var.a = zt6.r(new StringBuilder(), gaVar2.a, ":cea608");
                            et4VarArr2 = o(fi3Var, W, new et4(dt4Var));
                            break;
                        } else if ("urn:scte:dash:cc:cea-708:2015".equals(fi3Var.a)) {
                            dt4 dt4Var2 = new dt4();
                            dt4Var2.s = xn7.n("application/cea-708");
                            dt4Var2.a = zt6.r(new StringBuilder(), gaVar2.a, ":cea708");
                            et4VarArr2 = o(fi3Var, X, new et4(dt4Var2));
                            break;
                        } else {
                            i15++;
                            et4VarArr3 = et4VarArr;
                            zArr2 = zArr;
                        }
                    }
                    i13++;
                    iArr4 = iArr5;
                } else {
                    zArr = zArr2;
                    et4VarArr = et4VarArr3;
                    et4VarArr2 = new et4[0];
                    break;
                }
            }
            et4VarArr[i9] = et4VarArr2;
            i10 += et4VarArr2.length;
            i9++;
            et4VarArr3 = et4VarArr;
            iArr2 = iArr;
            zArr2 = zArr;
        }
        int[][] iArr6 = iArr2;
        boolean[] zArr3 = zArr2;
        et4[][] et4VarArr4 = et4VarArr3;
        int size3 = list.size() + i10 + size2;
        a0f[] a0fVarArr = new a0f[size3];
        d83[] d83VarArr = new d83[size3];
        int i16 = 0;
        int i17 = 0;
        while (i17 < size2) {
            int[] iArr7 = iArr6[i17];
            ArrayList arrayList3 = new ArrayList();
            for (int i18 : iArr7) {
                arrayList3.addAll(((ga) list2.get(i18)).c);
            }
            int size4 = arrayList3.size();
            et4[] et4VarArr5 = new et4[size4];
            int i19 = 0;
            while (i19 < size4) {
                int i20 = size2;
                et4 et4Var = ((tl9) arrayList3.get(i19)).a;
                int i21 = i16;
                dt4 a = et4Var.a();
                a.W = fv3Var2.v(et4Var);
                et4VarArr5[i19] = new et4(a);
                i19++;
                size2 = i20;
                i16 = i21;
            }
            int i22 = size2;
            int i23 = i16;
            ga gaVar3 = (ga) list2.get(iArr7[0]);
            long j3 = gaVar3.a;
            if (j3 != -1) {
                j2 = Long.toString(j3);
            } else {
                j2 = mob.j(i17, "unset:");
            }
            int i24 = i23 + 1;
            if (zArr3[i17]) {
                i3 = i23 + 2;
            } else {
                i3 = i24;
                i24 = -1;
            }
            int i25 = et4VarArr4[i17].length != 0 ? i3 : -1;
            i(c57Var2, et4VarArr5);
            List list9 = list2;
            a0fVarArr[i23] = new a0f(j2, et4VarArr5);
            int i26 = i23;
            d83VarArr[i26] = new d83(gaVar3.b, 0, iArr7, i23, i24, i25, et4VarArr4[i17].length, -1, null);
            int i27 = -1;
            if (i24 != -1) {
                String q = sh4.q(j2, ":emsg");
                dt4 dt4Var3 = new dt4();
                dt4Var3.a = q;
                dt4Var3.s = xn7.n("application/x-emsg");
                dt4Var3.m = j2;
                et4[] et4VarArr6 = new et4[z3];
                et4VarArr6[0] = new et4(dt4Var3);
                a0fVarArr[i24] = new a0f(q, et4VarArr6);
                d83 d83Var = new d83(5, 1, iArr7, i26, -1, -1, -1, -1, null);
                i26 = i26;
                d83VarArr[i24] = d83Var;
                i27 = -1;
            }
            if (i25 != i27) {
                et4[] et4VarArr7 = et4VarArr4[i17];
                i(c57Var2, et4VarArr7);
                int i28 = 0;
                while (i28 < et4VarArr7.length) {
                    et4 et4Var2 = et4VarArr7[i28];
                    et4[] et4VarArr8 = et4VarArr4[i17];
                    dt4 a2 = et4Var2.a();
                    a2.m = j2;
                    int i29 = i26;
                    et4VarArr8[i28] = new et4(a2);
                    d83VarArr[i25] = new d83(3, 1, iArr7, i29, -1, -1, -1, -1, et4Var2);
                    a0fVarArr[i25] = new a0f(j2 + ":cc:" + i28, et4VarArr4[i17][i28]);
                    i25++;
                    i28++;
                    i26 = i29;
                }
                i3 += et4VarArr7.length;
            }
            i16 = i3;
            i17++;
            size2 = i22;
            c57Var2 = c57Var;
            fv3Var2 = fv3Var;
            list2 = list9;
            z3 = true;
        }
        int i30 = 0;
        while (i30 < list.size()) {
            p84 p84Var = (p84) list.get(i30);
            dt4 dt4Var4 = new dt4();
            dt4Var4.a = p84Var.a();
            dt4Var4.s = xn7.n("application/x-emsg");
            a0fVarArr[i16] = new a0f(p84Var.a() + ":" + i30, new et4(dt4Var4));
            d83VarArr[i16] = new d83(5, 2, new int[0], -1, -1, -1, -1, i30, null);
            i30++;
            i16++;
        }
        Pair create = Pair.create(new b0f(a0fVarArr), d83VarArr);
        this.s = (b0f) create.first;
        this.w = (d83[]) create.second;
        this.U = Long.MIN_VALUE;
    }

    public static boolean a(ga gaVar, ga gaVar2) {
        int i = gaVar.b;
        List list = gaVar.c;
        int i2 = gaVar2.b;
        List list2 = gaVar2.c;
        if (i == i2) {
            if (!list.isEmpty() && !list2.isEmpty()) {
                et4 et4Var = ((tl9) list.get(0)).a;
                et4 et4Var2 = ((tl9) list2.get(0)).a;
                int i3 = et4Var.f & (-16385);
                int i4 = et4Var2.f & (-16385);
                if (Objects.equals(et4Var.d, et4Var2.d) && i3 == i4) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public static fi3 c(String str, List list) {
        for (int i = 0; i < list.size(); i++) {
            fi3 fi3Var = (fi3) list.get(i);
            if (str.equals(fi3Var.a)) {
                return fi3Var;
            }
        }
        return null;
    }

    public static void i(c57 c57Var, et4[] et4VarArr) {
        String str;
        for (int i = 0; i < et4VarArr.length; i++) {
            et4 et4Var = et4VarArr[i];
            f51 f51Var = (f51) c57Var.c;
            if (f51Var.b && ((yji) f51Var.c).h(et4Var)) {
                dt4 a = et4Var.a();
                String str2 = et4Var.l;
                a.s = xn7.n("application/x-media3-cues");
                a.T = ((yji) f51Var.c).x(et4Var);
                StringBuilder sb = new StringBuilder();
                sb.append(et4Var.t);
                if (str2 != null) {
                    str = " ".concat(str2);
                } else {
                    str = "";
                }
                sb.append(str);
                a.k = sb.toString();
                a.x = Long.MAX_VALUE;
                et4Var = new et4(a);
            }
            et4VarArr[i] = et4Var;
        }
    }

    public static et4[] o(fi3 fi3Var, Pattern pattern, et4 et4Var) {
        String str = fi3Var.b;
        if (str == null) {
            return new et4[]{et4Var};
        }
        String str2 = lbf.a;
        String[] split = str.split(";", -1);
        et4[] et4VarArr = new et4[split.length];
        for (int i = 0; i < split.length; i++) {
            Matcher matcher = pattern.matcher(split[i]);
            if (!matcher.matches()) {
                return new et4[]{et4Var};
            }
            int parseInt = Integer.parseInt(matcher.group(1));
            dt4 a = et4Var.a();
            a.a = et4Var.a + ":" + parseInt;
            a.S = parseInt;
            a.d = matcher.group(2);
            et4VarArr[i] = new et4(a);
        }
        return et4VarArr;
    }

    @Override
    public final long b(long j) {
        this.U = j;
        for (rj2 rj2Var : this.L) {
            rj2Var.F(j);
        }
        return j;
    }

    public final int e(int[] iArr, int i) {
        int i2 = iArr[i];
        if (i2 != -1) {
            d83[] d83VarArr = this.w;
            int i3 = d83VarArr[i2].e;
            for (int i4 = 0; i4 < iArr.length; i4++) {
                int i5 = iArr[i4];
                if (i5 == i3 && d83VarArr[i5].c == 0) {
                    return i4;
                }
            }
        }
        return -1;
    }

    @Override
    public final boolean f() {
        return this.N.f();
    }

    @Override
    public final long g(sa4[] sa4VarArr, boolean[] zArr, y2a[] y2aVarArr, boolean[] zArr2, long j) {
        int i;
        boolean z;
        int[] iArr;
        int[] iArr2;
        int i2;
        int i3;
        ?? r29;
        int i4;
        a0f a0fVar;
        int i5;
        jq8 jq8Var;
        int[] iArr3;
        long j2;
        ?? r13;
        boolean z2;
        sa4[] sa4VarArr2 = sa4VarArr;
        int[] iArr4 = new int[sa4VarArr2.length];
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i = -1;
            if (i7 >= sa4VarArr2.length) {
                break;
            }
            sa4 sa4Var = sa4VarArr2[i7];
            if (sa4Var != null) {
                iArr4[i7] = this.s.b(sa4Var.c());
            } else {
                iArr4[i7] = -1;
            }
            i7++;
        }
        for (int i8 = 0; i8 < sa4VarArr2.length; i8++) {
            if (sa4VarArr2[i8] == null || !zArr[i8]) {
                ?? r4 = y2aVarArr[i8];
                if (r4 instanceof rj2) {
                    ((rj2) r4).D(this);
                } else if (r4 instanceof qj2) {
                    qj2 qj2Var = (qj2) r4;
                    boolean[] zArr3 = qj2Var.e.d;
                    int i9 = qj2Var.c;
                    wyh.q(zArr3[i9]);
                    zArr3[i9] = false;
                }
                y2aVarArr[i8] = 0;
            }
        }
        int i10 = 0;
        while (true) {
            z = true;
            if (i10 >= sa4VarArr2.length) {
                break;
            }
            ?? r42 = y2aVarArr[i10];
            if ((r42 instanceof f64) || (r42 instanceof qj2)) {
                int e = e(iArr4, i10);
                if (e == -1) {
                    z2 = y2aVarArr[i10] instanceof f64;
                } else {
                    ?? r10 = y2aVarArr[i10];
                    z2 = ((r10 instanceof qj2) && ((qj2) r10).a == y2aVarArr[e]) ? false : false;
                }
                if (!z2) {
                    ?? r43 = y2aVarArr[i10];
                    if (r43 instanceof qj2) {
                        qj2 qj2Var2 = (qj2) r43;
                        boolean[] zArr4 = qj2Var2.e.d;
                        int i11 = qj2Var2.c;
                        wyh.q(zArr4[i11]);
                        zArr4[i11] = false;
                    }
                    y2aVarArr[i10] = 0;
                }
            }
            i10++;
        }
        int i12 = 0;
        while (i12 < sa4VarArr2.length) {
            sa4 sa4Var2 = sa4VarArr2[i12];
            if (sa4Var2 == null) {
                iArr2 = iArr4;
                i2 = i12;
                i3 = i6;
            } else {
                ?? r12 = y2aVarArr[i12];
                if (r12 == 0) {
                    zArr2[i12] = z;
                    d83 d83Var = this.w[iArr4[i12]];
                    byte b = d83Var.c;
                    if (b == 0) {
                        int i13 = d83Var.f;
                        if (i13 != i) {
                            r29 = z;
                        } else {
                            r29 = i6;
                        }
                        if (r29 != 0) {
                            a0fVar = this.s.a(i13);
                            i4 = z;
                        } else {
                            i4 = i6;
                            a0fVar = null;
                        }
                        dv5 p = fv5.p();
                        int i14 = i6;
                        if (d83Var.g != i) {
                            int i15 = i14;
                            z = z;
                            while (i15 < d83Var.h) {
                                boolean z3 = z;
                                et4 et4Var = this.w[d83Var.g + i15].i;
                                if (et4Var != null) {
                                    p.c(et4Var);
                                }
                                i15++;
                                z = z3;
                            }
                        }
                        boolean z4 = z;
                        gj9 g = p.g();
                        int i16 = i4 + g.d;
                        int i17 = i12;
                        et4[] et4VarArr = new et4[i16];
                        int[] iArr5 = new int[i16];
                        if (r29 != 0) {
                            et4VarArr[i14] = a0fVar.d[i14];
                            iArr5[i14] = 5;
                            i5 = z4;
                        } else {
                            i5 = i14;
                        }
                        dv5 p2 = fv5.p();
                        for (int i18 = i14; i18 < g.d; i18++) {
                            et4 et4Var2 = (et4) g.get(i18);
                            et4VarArr[i5] = et4Var2;
                            iArr5[i5] = 3;
                            p2.c(et4Var2);
                            i5++;
                        }
                        gj9 g2 = p2.g();
                        if (this.O.d && r29 != 0) {
                            kq8 kq8Var = this.y;
                            jq8Var = new jq8(kq8Var, kq8Var.a);
                        } else {
                            jq8Var = null;
                        }
                        a83 a83Var = this.O;
                        int i19 = this.P;
                        int[] iArr6 = d83Var.a;
                        long d = a83Var.d(i19);
                        List list = a83Var.b(i19).c;
                        int i20 = i14;
                        while (true) {
                            if (i20 < iArr6.length) {
                                List list2 = ((ga) list.get(iArr6[i20])).c;
                                iArr3 = iArr4;
                                for (int i21 = i14; i21 < list2.size(); i21++) {
                                    k83 c = ((tl9) list2.get(i21)).c();
                                    if (c != null && c.N0(d) != 0) {
                                        j2 = c.b(c.p0(j, d));
                                        break;
                                    }
                                }
                                i20++;
                                iArr4 = iArr3;
                            } else {
                                iArr3 = iArr4;
                                j2 = -9223372036854775807L;
                                break;
                            }
                        }
                        long j3 = j2;
                        if (this.R) {
                            a83 a83Var2 = this.O;
                            int i22 = this.P;
                            int[] iArr7 = d83Var.a;
                            List list3 = a83Var2.b(i22).c;
                            dv5 p3 = fv5.p();
                            int length = iArr7.length;
                            for (int i23 = i14; i23 < length; i23++) {
                                p3.d(((ga) list3.get(iArr7[i23])).c);
                            }
                            gj9 g3 = p3.g();
                            for (int i24 = i14; i24 < sa4Var2.length(); i24++) {
                                et4 et4Var3 = ((tl9) g3.get(sa4Var2.j(i24))).a;
                                if (!xn7.a(et4Var3.t, et4Var3.l)) {
                                    r13 = z4;
                                    break;
                                }
                            }
                        }
                        r13 = i14;
                        c57 c57Var = this.b;
                        qh6 qh6Var = this.n;
                        a83 a83Var3 = this.O;
                        zia ziaVar = this.f;
                        int i25 = this.P;
                        int[] iArr8 = d83Var.a;
                        int i26 = d83Var.b;
                        long j4 = this.h;
                        b1f b1fVar = this.c;
                        i93 createDataSource = ((g93) c57Var.b).createDataSource();
                        if (b1fVar != null) {
                            createDataSource.addTransferListener(b1fVar);
                        }
                        i2 = i17;
                        jq8 jq8Var2 = jq8Var;
                        iArr2 = iArr3;
                        rj2 rj2Var = new rj2(d83Var.b, iArr5, et4VarArr, new zc3((f51) c57Var.c, qh6Var, a83Var3, ziaVar, i25, iArr8, sa4Var2, i26, createDataSource, j4, r29, g2, jq8Var), this, this.r, j, this.d, this.J, this.e, this.I, r13, j3, null);
                        rj2Var.F(this.U);
                        synchronized (this) {
                            this.H.put(rj2Var, jq8Var2);
                        }
                        y2aVarArr[i2] = rj2Var;
                    } else {
                        iArr2 = iArr4;
                        i2 = i12;
                        if (b == 2) {
                            i3 = 0;
                            y2aVarArr[i2] = new o84((p84) this.Q.get(d83Var.d), sa4Var2.c().d[0], this.O.d);
                        }
                    }
                    i3 = 0;
                } else {
                    iArr2 = iArr4;
                    i2 = i12;
                    i3 = i6;
                    if (r12 instanceof rj2) {
                        ((rj2) r12).e.i = sa4Var2;
                    }
                }
            }
            i6 = i3;
            iArr4 = iArr2;
            i = -1;
            z = true;
            i12 = i2 + 1;
            sa4VarArr2 = sa4VarArr;
        }
        int[] iArr9 = iArr4;
        ?? r3 = i6;
        while (i6 < sa4VarArr.length) {
            if (y2aVarArr[i6] == 0 && sa4VarArr[i6] != null) {
                iArr = iArr9;
                d83 d83Var2 = this.w[iArr[i6]];
                if (d83Var2.c != 1) {
                    continue;
                } else {
                    int e2 = e(iArr, i6);
                    if (e2 == -1) {
                        y2aVarArr[i6] = new Object();
                    } else {
                        rj2 rj2Var2 = (rj2) y2aVarArr[e2];
                        int i27 = d83Var2.b;
                        boolean[] zArr5 = rj2Var2.d;
                        w2a[] w2aVarArr = rj2Var2.H;
                        for (int i28 = r3 == true ? 1 : 0; i28 < w2aVarArr.length; i28++) {
                            if (rj2Var2.b[i28] == i27) {
                                wyh.q(!zArr5[i28]);
                                zArr5[i28] = true;
                                w2aVarArr[i28].J(j, true);
                                y2aVarArr[i6] = new qj2(rj2Var2, rj2Var2, w2aVarArr[i28], i28);
                            }
                        }
                        rfe.a();
                        return 0L;
                    }
                }
            } else {
                iArr = iArr9;
            }
            i6++;
            iArr9 = iArr;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int length2 = y2aVarArr.length;
        for (int i29 = r3 == true ? 1 : 0; i29 < length2; i29++) {
            ?? r9 = y2aVarArr[i29];
            if (r9 instanceof rj2) {
                rj2 rj2Var3 = (rj2) r9;
                if (this.S) {
                    rj2Var3.S = true;
                }
                arrayList.add(rj2Var3);
            } else if (r9 instanceof o84) {
                arrayList2.add((o84) r9);
            }
        }
        rj2[] rj2VarArr = new rj2[arrayList.size()];
        this.L = rj2VarArr;
        arrayList.toArray(rj2VarArr);
        o84[] o84VarArr = new o84[arrayList2.size()];
        this.M = o84VarArr;
        arrayList2.toArray(o84VarArr);
        lo7 lo7Var = this.x;
        AbstractList b2 = suh.b(arrayList, new h51((byte) 4));
        lo7Var.getClass();
        this.N = new gt2(arrayList, b2);
        if (this.R) {
            this.R = r3;
            this.T = j;
            if (!this.S) {
                rj2[] rj2VarArr2 = this.L;
                int length3 = rj2VarArr2.length;
                int i30 = r3 == true ? 1 : 0;
                while (true) {
                    if (i30 >= length3) {
                        break;
                    } else if (rj2VarArr2[i30].A()) {
                        this.V = true;
                        rj2[] rj2VarArr3 = this.L;
                        int length4 = rj2VarArr3.length;
                        for (int i31 = r3 == true ? 1 : 0; i31 < length4; i31++) {
                            rj2VarArr3[i31].T = true;
                        }
                    } else {
                        i30++;
                    }
                }
            }
        }
        return j;
    }

    @Override
    public final void h() {
        this.S = true;
    }

    @Override
    public final long j() {
        return this.N.j();
    }

    @Override
    public final long k(long r19, defpackage.c9a r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e83.k(long, c9a):long");
    }

    @Override
    public final void l() {
        this.n.e();
    }

    @Override
    public final long m(long j) {
        long j2;
        int i;
        pi0 pi0Var;
        boolean z;
        boolean J;
        int i2;
        boolean z2;
        pi0 pi0Var2;
        rj2[] rj2VarArr = this.L;
        int length = rj2VarArr.length;
        boolean z3 = false;
        int i3 = 0;
        while (i3 < length) {
            rj2 rj2Var = rj2VarArr[i3];
            w2a[] w2aVarArr = rj2Var.H;
            w2a w2aVar = rj2Var.y;
            d57 d57Var = rj2Var.r;
            ?? r14 = rj2Var.w;
            rj2Var.N = j;
            rj2Var.Q = z3;
            rj2Var.R = z3;
            if (rj2Var.z()) {
                rj2Var.M = j;
                z2 = z3;
                i = i3;
            } else {
                ?? r15 = z3;
                while (true) {
                    if (r15 < r14.size()) {
                        pi0Var = (pi0) r14.get(r15);
                        int i4 = (pi0Var.h > j ? 1 : (pi0Var.h == j ? 0 : -1));
                        i = i3;
                        if (i4 == 0 && pi0Var.w == -9223372036854775807L) {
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
                pi0Var = null;
                if (pi0Var != null) {
                    J = w2aVar.I(pi0Var.d(0));
                } else {
                    long j3 = rj2Var.j();
                    if (j3 != Long.MIN_VALUE && j >= j3) {
                        z = false;
                    } else {
                        z = true;
                    }
                    J = w2aVar.J(j, z);
                }
                if (J && (pi0Var2 = rj2Var.P) != null) {
                    i2 = 0;
                    if (pi0Var2.d(0) <= w2aVar.v()) {
                        J = false;
                    }
                } else {
                    i2 = 0;
                }
                if (J) {
                    rj2Var.O = rj2Var.C(w2aVar.v(), i2);
                    for (w2a w2aVar2 : w2aVarArr) {
                        w2aVar2.J(j, true);
                    }
                } else {
                    rj2Var.M = j;
                    rj2Var.V = false;
                    r14.clear();
                    rj2Var.O = 0;
                    if (d57Var.T()) {
                        w2aVar.l();
                        for (w2a w2aVar3 : w2aVarArr) {
                            w2aVar3.l();
                        }
                        d57Var.v();
                    } else {
                        d57Var.d = null;
                        z2 = false;
                        w2aVar.G(false);
                        for (w2a w2aVar4 : rj2Var.H) {
                            w2aVar4.G(false);
                        }
                    }
                }
                z2 = false;
            }
            i3 = i + 1;
            z3 = z2;
        }
        o84[] o84VarArr = this.M;
        int length2 = o84VarArr.length;
        for (int i5 = z3; i5 < length2; i5++) {
            o84 o84Var = o84VarArr[i5];
            int b = lbf.b(o84Var.c, j, true);
            o84Var.h = b;
            if (o84Var.d && b == o84Var.c.length) {
                j2 = j;
            } else {
                j2 = -9223372036854775807L;
            }
            o84Var.n = j2;
        }
        return j;
    }

    @Override
    public final void n(long j) {
        rj2[] rj2VarArr;
        for (rj2 rj2Var : this.L) {
            w2a w2aVar = rj2Var.y;
            if (!rj2Var.z()) {
                int i = w2aVar.q;
                w2aVar.k(j, true);
                int i2 = w2aVar.q;
                if (i2 > i) {
                    long r = w2aVar.r();
                    int i3 = 0;
                    while (true) {
                        w2a[] w2aVarArr = rj2Var.H;
                        if (i3 >= w2aVarArr.length) {
                            break;
                        }
                        w2aVarArr[i3].k(r, rj2Var.d[i3]);
                        i3++;
                    }
                }
                int min = Math.min(rj2Var.C(i2, 0), rj2Var.O);
                if (min > 0) {
                    lbf.d0(0, min, rj2Var.w);
                    rj2Var.O -= min;
                }
            }
        }
    }

    @Override
    public final void p(iia iiaVar) {
        this.K.p(this);
    }

    @Override
    public final long q() {
        rj2[] rj2VarArr;
        if (this.V) {
            boolean z = false;
            for (rj2 rj2Var : this.L) {
                rj2Var.getClass();
                try {
                    boolean z2 = rj2Var.R;
                    rj2Var.R = false;
                    z |= z2;
                } catch (Throwable th) {
                    rj2Var.R = false;
                    throw th;
                }
            }
            rj2[] rj2VarArr2 = this.L;
            int length = rj2VarArr2.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    if (rj2VarArr2[i].A()) {
                        break;
                    }
                    i++;
                } else {
                    this.V = false;
                    for (rj2 rj2Var2 : this.L) {
                        rj2Var2.T = false;
                    }
                }
            }
            if (z) {
                return this.T;
            }
            return -9223372036854775807L;
        }
        return -9223372036854775807L;
    }

    @Override
    public final void r(l17 l17Var, long j) {
        this.K = l17Var;
        l17Var.d(this);
    }

    @Override
    public final b0f s() {
        return this.s;
    }

    @Override
    public final boolean t(wh6 wh6Var) {
        return this.N.t(wh6Var);
    }

    @Override
    public final long u() {
        return this.N.u();
    }

    @Override
    public final void v(long j) {
        int i;
        rj2[] rj2VarArr = this.L;
        int length = rj2VarArr.length;
        int i2 = 0;
        while (i2 < length) {
            rj2 rj2Var = rj2VarArr[i2];
            if (!rj2Var.r.T()) {
                long d = this.O.d(this.P);
                w2a w2aVar = rj2Var.y;
                wyh.q(!rj2Var.r.T());
                if (!rj2Var.z() && d != -9223372036854775807L && !rj2Var.w.isEmpty()) {
                    pi0 x = rj2Var.x();
                    long j2 = x.x;
                    if (j2 == -9223372036854775807L) {
                        j2 = x.n;
                    }
                    if (j2 > d) {
                        long s = w2aVar.s();
                        if (s > d) {
                            w2aVar.m(Math.max(d, w2aVar.t() + 1));
                            w2a[] w2aVarArr = rj2Var.H;
                            int length2 = w2aVarArr.length;
                            int i3 = 0;
                            while (i3 < length2) {
                                w2a w2aVar2 = w2aVarArr[i3];
                                w2aVar2.m(Math.max(d, w2aVar2.t() + 1));
                                i3++;
                                i2 = i2;
                            }
                            i = i2;
                            rj2Var.h.B(d, rj2Var.a, s);
                            i2 = i + 1;
                        }
                    }
                }
            }
            i = i2;
            i2 = i + 1;
        }
        this.N.v(j);
    }
}
