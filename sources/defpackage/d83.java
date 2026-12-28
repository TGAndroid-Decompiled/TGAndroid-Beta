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
public final class d83 implements f07, nga {
    public static final Pattern W = Pattern.compile("CC([1-4])=(.+)");
    public static final Pattern X = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    public final wq I;
    public final bv3 J;
    public e07 K;
    public ft2 N;
    public z73 O;
    public int P;
    public List Q;
    public boolean S;
    public long T;
    public long U;
    public boolean V;
    public final int a;
    public final v37 b;
    public final yxe c;
    public final ev3 d;
    public final k4i e;
    public final fha f;
    public final long h;
    public final mh6 n;
    public final bl2 r;
    public final xwe s;
    public final c83[] w;
    public final gn7 x;
    public final so8 y;
    public boolean R = true;
    public qj2[] L = new qj2[0];
    public n84[] M = new n84[0];
    public final IdentityHashMap H = new IdentityHashMap();

    public d83(int i, z73 z73Var, fha fhaVar, int i2, v37 v37Var, yxe yxeVar, ev3 ev3Var, bv3 bv3Var, k4i k4iVar, wq wqVar, long j, mh6 mh6Var, bl2 bl2Var, gn7 gn7Var, i75 i75Var, uo8 uo8Var) {
        String j2;
        int i3;
        int[][] iArr;
        boolean[] zArr;
        dt4[][] dt4VarArr;
        dt4[] dt4VarArr2;
        ei3 c;
        Integer num;
        v37 v37Var2 = v37Var;
        ev3 ev3Var2 = ev3Var;
        this.a = i;
        this.O = z73Var;
        this.f = fhaVar;
        this.P = i2;
        this.b = v37Var2;
        this.c = yxeVar;
        this.d = ev3Var2;
        this.J = bv3Var;
        this.e = k4iVar;
        this.I = wqVar;
        this.h = j;
        this.n = mh6Var;
        this.r = bl2Var;
        this.x = gn7Var;
        boolean z = true;
        this.y = new so8(z73Var, i75Var, bl2Var);
        int i4 = 0;
        gn7Var.getClass();
        xr4 xr4Var = dv5.b;
        oh9 oh9Var = oh9.e;
        this.N = new ft2(oh9Var, oh9Var);
        if8 b = z73Var.b(i2);
        List list = b.d;
        this.Q = list;
        List list2 = b.c;
        int size = list2.size();
        HashMap hashMap = new HashMap(irh.a(size));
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
            ei3 c2 = c("http://dashif.org/guidelines/trickmode", list3);
            c2 = c2 == null ? c("http://dashif.org/guidelines/trickmode", list4) : c2;
            int intValue = (c2 == null || (num = (Integer) hashMap.get(Long.valueOf(Long.parseLong(c2.b)))) == null || !a(gaVar, (ga) list2.get(num.intValue()))) ? i6 : num.intValue();
            if (intValue == i6 && (c = c("urn:mpeg:dash:adaptation-set-switching:2016", list4)) != null) {
                String str = c.b;
                String str2 = t7f.a;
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
            int[] f = eph.f((Collection) arrayList.get(i8));
            iArr2[i8] = f;
            Arrays.sort(f);
        }
        boolean[] zArr2 = new boolean[size2];
        dt4[][] dt4VarArr3 = new dt4[size2];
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
                    if (!((bk9) list7.get(i12)).d.isEmpty()) {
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
                        ei3 ei3Var = (ei3) list8.get(i15);
                        zArr = zArr2;
                        dt4VarArr = dt4VarArr3;
                        if ("urn:scte:dash:cc:cea-608:2015".equals(ei3Var.a)) {
                            ct4 ct4Var = new ct4();
                            ct4Var.s = sm7.n("application/cea-608");
                            ct4Var.a = ss6.r(new StringBuilder(), gaVar2.a, ":cea608");
                            dt4VarArr2 = o(ei3Var, W, new dt4(ct4Var));
                            break;
                        } else if ("urn:scte:dash:cc:cea-708:2015".equals(ei3Var.a)) {
                            ct4 ct4Var2 = new ct4();
                            ct4Var2.s = sm7.n("application/cea-708");
                            ct4Var2.a = ss6.r(new StringBuilder(), gaVar2.a, ":cea708");
                            dt4VarArr2 = o(ei3Var, X, new dt4(ct4Var2));
                            break;
                        } else {
                            i15++;
                            dt4VarArr3 = dt4VarArr;
                            zArr2 = zArr;
                        }
                    }
                    i13++;
                    iArr4 = iArr5;
                } else {
                    zArr = zArr2;
                    dt4VarArr = dt4VarArr3;
                    dt4VarArr2 = new dt4[0];
                    break;
                }
            }
            dt4VarArr[i9] = dt4VarArr2;
            i10 += dt4VarArr2.length;
            i9++;
            dt4VarArr3 = dt4VarArr;
            iArr2 = iArr;
            zArr2 = zArr;
        }
        int[][] iArr6 = iArr2;
        boolean[] zArr3 = zArr2;
        dt4[][] dt4VarArr4 = dt4VarArr3;
        int size3 = list.size() + i10 + size2;
        wwe[] wweVarArr = new wwe[size3];
        c83[] c83VarArr = new c83[size3];
        int i16 = 0;
        int i17 = 0;
        while (i17 < size2) {
            int[] iArr7 = iArr6[i17];
            ArrayList arrayList3 = new ArrayList();
            for (int i18 : iArr7) {
                arrayList3.addAll(((ga) list2.get(i18)).c);
            }
            int size4 = arrayList3.size();
            dt4[] dt4VarArr5 = new dt4[size4];
            int i19 = 0;
            while (i19 < size4) {
                int i20 = size2;
                dt4 dt4Var = ((bk9) arrayList3.get(i19)).a;
                int i21 = i16;
                ct4 a = dt4Var.a();
                a.W = ev3Var2.v(dt4Var);
                dt4VarArr5[i19] = new dt4(a);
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
                j2 = emb.j(i17, "unset:");
            }
            int i24 = i23 + 1;
            if (zArr3[i17]) {
                i3 = i23 + 2;
            } else {
                i3 = i24;
                i24 = -1;
            }
            int i25 = dt4VarArr4[i17].length != 0 ? i3 : -1;
            i(v37Var2, dt4VarArr5);
            List list9 = list2;
            wweVarArr[i23] = new wwe(j2, dt4VarArr5);
            int i26 = i23;
            c83VarArr[i26] = new c83(gaVar3.b, 0, iArr7, i23, i24, i25, dt4VarArr4[i17].length, -1, null);
            int i27 = -1;
            if (i24 != -1) {
                String q = rh4.q(j2, ":emsg");
                ct4 ct4Var3 = new ct4();
                ct4Var3.a = q;
                ct4Var3.s = sm7.n("application/x-emsg");
                ct4Var3.m = j2;
                dt4[] dt4VarArr6 = new dt4[z3];
                dt4VarArr6[0] = new dt4(ct4Var3);
                wweVarArr[i24] = new wwe(q, dt4VarArr6);
                c83 c83Var = new c83(5, 1, iArr7, i26, -1, -1, -1, -1, null);
                i26 = i26;
                c83VarArr[i24] = c83Var;
                i27 = -1;
            }
            if (i25 != i27) {
                dt4[] dt4VarArr7 = dt4VarArr4[i17];
                i(v37Var2, dt4VarArr7);
                int i28 = 0;
                while (i28 < dt4VarArr7.length) {
                    dt4 dt4Var2 = dt4VarArr7[i28];
                    dt4[] dt4VarArr8 = dt4VarArr4[i17];
                    ct4 a2 = dt4Var2.a();
                    a2.m = j2;
                    int i29 = i26;
                    dt4VarArr8[i28] = new dt4(a2);
                    c83VarArr[i25] = new c83(3, 1, iArr7, i29, -1, -1, -1, -1, dt4Var2);
                    wweVarArr[i25] = new wwe(j2 + ":cc:" + i28, dt4VarArr4[i17][i28]);
                    i25++;
                    i28++;
                    i26 = i29;
                }
                i3 += dt4VarArr7.length;
            }
            i16 = i3;
            i17++;
            size2 = i22;
            v37Var2 = v37Var;
            ev3Var2 = ev3Var;
            list2 = list9;
            z3 = true;
        }
        int i30 = 0;
        while (i30 < list.size()) {
            o84 o84Var = (o84) list.get(i30);
            ct4 ct4Var4 = new ct4();
            ct4Var4.a = o84Var.a();
            ct4Var4.s = sm7.n("application/x-emsg");
            wweVarArr[i16] = new wwe(o84Var.a() + ":" + i30, new dt4(ct4Var4));
            c83VarArr[i16] = new c83(5, 2, new int[0], -1, -1, -1, -1, i30, null);
            i30++;
            i16++;
        }
        Pair create = Pair.create(new xwe(wweVarArr), c83VarArr);
        this.s = (xwe) create.first;
        this.w = (c83[]) create.second;
        this.U = Long.MIN_VALUE;
    }

    public static boolean a(ga gaVar, ga gaVar2) {
        int i = gaVar.b;
        List list = gaVar.c;
        int i2 = gaVar2.b;
        List list2 = gaVar2.c;
        if (i == i2) {
            if (!list.isEmpty() && !list2.isEmpty()) {
                dt4 dt4Var = ((bk9) list.get(0)).a;
                dt4 dt4Var2 = ((bk9) list2.get(0)).a;
                int i3 = dt4Var.f & (-16385);
                int i4 = dt4Var2.f & (-16385);
                if (Objects.equals(dt4Var.d, dt4Var2.d) && i3 == i4) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public static ei3 c(String str, List list) {
        for (int i = 0; i < list.size(); i++) {
            ei3 ei3Var = (ei3) list.get(i);
            if (str.equals(ei3Var.a)) {
                return ei3Var;
            }
        }
        return null;
    }

    public static void i(v37 v37Var, dt4[] dt4VarArr) {
        String str;
        for (int i = 0; i < dt4VarArr.length; i++) {
            dt4 dt4Var = dt4VarArr[i];
            e51 e51Var = (e51) v37Var.c;
            if (e51Var.b && ((egi) e51Var.c).h(dt4Var)) {
                ct4 a = dt4Var.a();
                String str2 = dt4Var.l;
                a.s = sm7.n("application/x-media3-cues");
                a.T = ((egi) e51Var.c).x(dt4Var);
                StringBuilder sb = new StringBuilder();
                sb.append(dt4Var.t);
                if (str2 != null) {
                    str = " ".concat(str2);
                } else {
                    str = "";
                }
                sb.append(str);
                a.k = sb.toString();
                a.x = Long.MAX_VALUE;
                dt4Var = new dt4(a);
            }
            dt4VarArr[i] = dt4Var;
        }
    }

    public static dt4[] o(ei3 ei3Var, Pattern pattern, dt4 dt4Var) {
        String str = ei3Var.b;
        if (str == null) {
            return new dt4[]{dt4Var};
        }
        String str2 = t7f.a;
        String[] split = str.split(";", -1);
        dt4[] dt4VarArr = new dt4[split.length];
        for (int i = 0; i < split.length; i++) {
            Matcher matcher = pattern.matcher(split[i]);
            if (!matcher.matches()) {
                return new dt4[]{dt4Var};
            }
            int parseInt = Integer.parseInt(matcher.group(1));
            ct4 a = dt4Var.a();
            a.a = dt4Var.a + ":" + parseInt;
            a.S = parseInt;
            a.d = matcher.group(2);
            dt4VarArr[i] = new dt4(a);
        }
        return dt4VarArr;
    }

    @Override
    public final long b(long j) {
        this.U = j;
        for (qj2 qj2Var : this.L) {
            qj2Var.F(j);
        }
        return j;
    }

    public final int e(int[] iArr, int i) {
        int i2 = iArr[i];
        if (i2 != -1) {
            c83[] c83VarArr = this.w;
            int i3 = c83VarArr[i2].e;
            for (int i4 = 0; i4 < iArr.length; i4++) {
                int i5 = iArr[i4];
                if (i5 == i3 && c83VarArr[i5].c == 0) {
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
    public final long g(ra4[] ra4VarArr, boolean[] zArr, f1a[] f1aVarArr, boolean[] zArr2, long j) {
        int i;
        boolean z;
        int[] iArr;
        int[] iArr2;
        int i2;
        int i3;
        ?? r29;
        int i4;
        wwe wweVar;
        int i5;
        ro8 ro8Var;
        int[] iArr3;
        long j2;
        ?? r13;
        boolean z2;
        ra4[] ra4VarArr2 = ra4VarArr;
        int[] iArr4 = new int[ra4VarArr2.length];
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i = -1;
            if (i7 >= ra4VarArr2.length) {
                break;
            }
            ra4 ra4Var = ra4VarArr2[i7];
            if (ra4Var != null) {
                iArr4[i7] = this.s.b(ra4Var.c());
            } else {
                iArr4[i7] = -1;
            }
            i7++;
        }
        for (int i8 = 0; i8 < ra4VarArr2.length; i8++) {
            if (ra4VarArr2[i8] == null || !zArr[i8]) {
                ?? r4 = f1aVarArr[i8];
                if (r4 instanceof qj2) {
                    ((qj2) r4).D(this);
                } else if (r4 instanceof pj2) {
                    pj2 pj2Var = (pj2) r4;
                    boolean[] zArr3 = pj2Var.e.d;
                    int i9 = pj2Var.c;
                    evh.q(zArr3[i9]);
                    zArr3[i9] = false;
                }
                f1aVarArr[i8] = 0;
            }
        }
        int i10 = 0;
        while (true) {
            z = true;
            if (i10 >= ra4VarArr2.length) {
                break;
            }
            ?? r42 = f1aVarArr[i10];
            if ((r42 instanceof e64) || (r42 instanceof pj2)) {
                int e = e(iArr4, i10);
                if (e == -1) {
                    z2 = f1aVarArr[i10] instanceof e64;
                } else {
                    ?? r10 = f1aVarArr[i10];
                    z2 = ((r10 instanceof pj2) && ((pj2) r10).a == f1aVarArr[e]) ? false : false;
                }
                if (!z2) {
                    ?? r43 = f1aVarArr[i10];
                    if (r43 instanceof pj2) {
                        pj2 pj2Var2 = (pj2) r43;
                        boolean[] zArr4 = pj2Var2.e.d;
                        int i11 = pj2Var2.c;
                        evh.q(zArr4[i11]);
                        zArr4[i11] = false;
                    }
                    f1aVarArr[i10] = 0;
                }
            }
            i10++;
        }
        int i12 = 0;
        while (i12 < ra4VarArr2.length) {
            ra4 ra4Var2 = ra4VarArr2[i12];
            if (ra4Var2 == null) {
                iArr2 = iArr4;
                i2 = i12;
                i3 = i6;
            } else {
                ?? r12 = f1aVarArr[i12];
                if (r12 == 0) {
                    zArr2[i12] = z;
                    c83 c83Var = this.w[iArr4[i12]];
                    byte b = c83Var.c;
                    if (b == 0) {
                        int i13 = c83Var.f;
                        if (i13 != i) {
                            r29 = z;
                        } else {
                            r29 = i6;
                        }
                        if (r29 != 0) {
                            wweVar = this.s.a(i13);
                            i4 = z;
                        } else {
                            i4 = i6;
                            wweVar = null;
                        }
                        bv5 p = dv5.p();
                        int i14 = i6;
                        if (c83Var.g != i) {
                            int i15 = i14;
                            z = z;
                            while (i15 < c83Var.h) {
                                boolean z3 = z;
                                dt4 dt4Var = this.w[c83Var.g + i15].i;
                                if (dt4Var != null) {
                                    p.c(dt4Var);
                                }
                                i15++;
                                z = z3;
                            }
                        }
                        boolean z4 = z;
                        oh9 g = p.g();
                        int i16 = i4 + g.d;
                        int i17 = i12;
                        dt4[] dt4VarArr = new dt4[i16];
                        int[] iArr5 = new int[i16];
                        if (r29 != 0) {
                            dt4VarArr[i14] = wweVar.d[i14];
                            iArr5[i14] = 5;
                            i5 = z4;
                        } else {
                            i5 = i14;
                        }
                        bv5 p2 = dv5.p();
                        for (int i18 = i14; i18 < g.d; i18++) {
                            dt4 dt4Var2 = (dt4) g.get(i18);
                            dt4VarArr[i5] = dt4Var2;
                            iArr5[i5] = 3;
                            p2.c(dt4Var2);
                            i5++;
                        }
                        oh9 g2 = p2.g();
                        if (this.O.d && r29 != 0) {
                            so8 so8Var = this.y;
                            ro8Var = new ro8(so8Var, so8Var.a);
                        } else {
                            ro8Var = null;
                        }
                        z73 z73Var = this.O;
                        int i19 = this.P;
                        int[] iArr6 = c83Var.a;
                        long d = z73Var.d(i19);
                        List list = z73Var.b(i19).c;
                        int i20 = i14;
                        while (true) {
                            if (i20 < iArr6.length) {
                                List list2 = ((ga) list.get(iArr6[i20])).c;
                                iArr3 = iArr4;
                                for (int i21 = i14; i21 < list2.size(); i21++) {
                                    j83 c = ((bk9) list2.get(i21)).c();
                                    if (c != null && c.M0(d) != 0) {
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
                            z73 z73Var2 = this.O;
                            int i22 = this.P;
                            int[] iArr7 = c83Var.a;
                            List list3 = z73Var2.b(i22).c;
                            bv5 p3 = dv5.p();
                            int length = iArr7.length;
                            for (int i23 = i14; i23 < length; i23++) {
                                p3.d(((ga) list3.get(iArr7[i23])).c);
                            }
                            oh9 g3 = p3.g();
                            for (int i24 = i14; i24 < ra4Var2.length(); i24++) {
                                dt4 dt4Var3 = ((bk9) g3.get(ra4Var2.j(i24))).a;
                                if (!sm7.a(dt4Var3.t, dt4Var3.l)) {
                                    r13 = z4;
                                    break;
                                }
                            }
                        }
                        r13 = i14;
                        v37 v37Var = this.b;
                        mh6 mh6Var = this.n;
                        z73 z73Var3 = this.O;
                        fha fhaVar = this.f;
                        int i25 = this.P;
                        int[] iArr8 = c83Var.a;
                        int i26 = c83Var.b;
                        long j4 = this.h;
                        yxe yxeVar = this.c;
                        h93 createDataSource = ((f93) v37Var.b).createDataSource();
                        if (yxeVar != null) {
                            createDataSource.addTransferListener(yxeVar);
                        }
                        i2 = i17;
                        ro8 ro8Var2 = ro8Var;
                        iArr2 = iArr3;
                        qj2 qj2Var = new qj2(c83Var.b, iArr5, dt4VarArr, new yc3((e51) v37Var.c, mh6Var, z73Var3, fhaVar, i25, iArr8, ra4Var2, i26, createDataSource, j4, r29, g2, ro8Var), this, this.r, j, this.d, this.J, this.e, this.I, r13, j3, null);
                        qj2Var.F(this.U);
                        synchronized (this) {
                            this.H.put(qj2Var, ro8Var2);
                        }
                        f1aVarArr[i2] = qj2Var;
                    } else {
                        iArr2 = iArr4;
                        i2 = i12;
                        if (b == 2) {
                            i3 = 0;
                            f1aVarArr[i2] = new n84((o84) this.Q.get(c83Var.d), ra4Var2.c().d[0], this.O.d);
                        }
                    }
                    i3 = 0;
                } else {
                    iArr2 = iArr4;
                    i2 = i12;
                    i3 = i6;
                    if (r12 instanceof qj2) {
                        ((qj2) r12).e.i = ra4Var2;
                    }
                }
            }
            i6 = i3;
            iArr4 = iArr2;
            i = -1;
            z = true;
            i12 = i2 + 1;
            ra4VarArr2 = ra4VarArr;
        }
        int[] iArr9 = iArr4;
        ?? r3 = i6;
        while (i6 < ra4VarArr.length) {
            if (f1aVarArr[i6] == 0 && ra4VarArr[i6] != null) {
                iArr = iArr9;
                c83 c83Var2 = this.w[iArr[i6]];
                if (c83Var2.c != 1) {
                    continue;
                } else {
                    int e2 = e(iArr, i6);
                    if (e2 == -1) {
                        f1aVarArr[i6] = new Object();
                    } else {
                        qj2 qj2Var2 = (qj2) f1aVarArr[e2];
                        int i27 = c83Var2.b;
                        boolean[] zArr5 = qj2Var2.d;
                        d1a[] d1aVarArr = qj2Var2.H;
                        for (int i28 = r3 == true ? 1 : 0; i28 < d1aVarArr.length; i28++) {
                            if (qj2Var2.b[i28] == i27) {
                                evh.q(!zArr5[i28]);
                                zArr5[i28] = true;
                                d1aVarArr[i28].J(j, true);
                                f1aVarArr[i6] = new pj2(qj2Var2, qj2Var2, d1aVarArr[i28], i28);
                            }
                        }
                        vce.a();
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
        int length2 = f1aVarArr.length;
        for (int i29 = r3 == true ? 1 : 0; i29 < length2; i29++) {
            ?? r9 = f1aVarArr[i29];
            if (r9 instanceof qj2) {
                qj2 qj2Var3 = (qj2) r9;
                if (this.S) {
                    qj2Var3.S = true;
                }
                arrayList.add(qj2Var3);
            } else if (r9 instanceof n84) {
                arrayList2.add((n84) r9);
            }
        }
        qj2[] qj2VarArr = new qj2[arrayList.size()];
        this.L = qj2VarArr;
        arrayList.toArray(qj2VarArr);
        n84[] n84VarArr = new n84[arrayList2.size()];
        this.M = n84VarArr;
        arrayList2.toArray(n84VarArr);
        gn7 gn7Var = this.x;
        AbstractList b2 = zqh.b(arrayList, new g51((byte) 4));
        gn7Var.getClass();
        this.N = new ft2(arrayList, b2);
        if (this.R) {
            this.R = r3;
            this.T = j;
            if (!this.S) {
                qj2[] qj2VarArr2 = this.L;
                int length3 = qj2VarArr2.length;
                int i30 = r3 == true ? 1 : 0;
                while (true) {
                    if (i30 >= length3) {
                        break;
                    } else if (qj2VarArr2[i30].A()) {
                        this.V = true;
                        qj2[] qj2VarArr3 = this.L;
                        int length4 = qj2VarArr3.length;
                        for (int i31 = r3 == true ? 1 : 0; i31 < length4; i31++) {
                            qj2VarArr3[i31].T = true;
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
    public final long k(long r19, defpackage.g7a r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d83.k(long, g7a):long");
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
        qj2[] qj2VarArr = this.L;
        int length = qj2VarArr.length;
        boolean z3 = false;
        int i3 = 0;
        while (i3 < length) {
            qj2 qj2Var = qj2VarArr[i3];
            d1a[] d1aVarArr = qj2Var.H;
            d1a d1aVar = qj2Var.y;
            w37 w37Var = qj2Var.r;
            ?? r14 = qj2Var.w;
            qj2Var.N = j;
            qj2Var.Q = z3;
            qj2Var.R = z3;
            if (qj2Var.z()) {
                qj2Var.M = j;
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
                    J = d1aVar.I(pi0Var.d(0));
                } else {
                    long j3 = qj2Var.j();
                    if (j3 != Long.MIN_VALUE && j >= j3) {
                        z = false;
                    } else {
                        z = true;
                    }
                    J = d1aVar.J(j, z);
                }
                if (J && (pi0Var2 = qj2Var.P) != null) {
                    i2 = 0;
                    if (pi0Var2.d(0) <= d1aVar.v()) {
                        J = false;
                    }
                } else {
                    i2 = 0;
                }
                if (J) {
                    qj2Var.O = qj2Var.C(d1aVar.v(), i2);
                    for (d1a d1aVar2 : d1aVarArr) {
                        d1aVar2.J(j, true);
                    }
                } else {
                    qj2Var.M = j;
                    qj2Var.V = false;
                    r14.clear();
                    qj2Var.O = 0;
                    if (w37Var.T()) {
                        d1aVar.l();
                        for (d1a d1aVar3 : d1aVarArr) {
                            d1aVar3.l();
                        }
                        w37Var.v();
                    } else {
                        w37Var.d = null;
                        z2 = false;
                        d1aVar.G(false);
                        for (d1a d1aVar4 : qj2Var.H) {
                            d1aVar4.G(false);
                        }
                    }
                }
                z2 = false;
            }
            i3 = i + 1;
            z3 = z2;
        }
        n84[] n84VarArr = this.M;
        int length2 = n84VarArr.length;
        for (int i5 = z3; i5 < length2; i5++) {
            n84 n84Var = n84VarArr[i5];
            int b = t7f.b(n84Var.c, j, true);
            n84Var.h = b;
            if (n84Var.d && b == n84Var.c.length) {
                j2 = j;
            } else {
                j2 = -9223372036854775807L;
            }
            n84Var.n = j2;
        }
        return j;
    }

    @Override
    public final void n(long j) {
        qj2[] qj2VarArr;
        for (qj2 qj2Var : this.L) {
            d1a d1aVar = qj2Var.y;
            if (!qj2Var.z()) {
                int i = d1aVar.q;
                d1aVar.k(j, true);
                int i2 = d1aVar.q;
                if (i2 > i) {
                    long r = d1aVar.r();
                    int i3 = 0;
                    while (true) {
                        d1a[] d1aVarArr = qj2Var.H;
                        if (i3 >= d1aVarArr.length) {
                            break;
                        }
                        d1aVarArr[i3].k(r, qj2Var.d[i3]);
                        i3++;
                    }
                }
                int min = Math.min(qj2Var.C(i2, 0), qj2Var.O);
                if (min > 0) {
                    t7f.d0(0, min, qj2Var.w);
                    qj2Var.O -= min;
                }
            }
        }
    }

    @Override
    public final void p(oga ogaVar) {
        this.K.p(this);
    }

    @Override
    public final long q() {
        qj2[] qj2VarArr;
        if (this.V) {
            boolean z = false;
            for (qj2 qj2Var : this.L) {
                qj2Var.getClass();
                try {
                    boolean z2 = qj2Var.R;
                    qj2Var.R = false;
                    z |= z2;
                } catch (Throwable th) {
                    qj2Var.R = false;
                    throw th;
                }
            }
            qj2[] qj2VarArr2 = this.L;
            int length = qj2VarArr2.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    if (qj2VarArr2[i].A()) {
                        break;
                    }
                    i++;
                } else {
                    this.V = false;
                    for (qj2 qj2Var2 : this.L) {
                        qj2Var2.T = false;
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
    public final void r(e07 e07Var, long j) {
        this.K = e07Var;
        e07Var.d(this);
    }

    @Override
    public final xwe s() {
        return this.s;
    }

    @Override
    public final boolean t(sh6 sh6Var) {
        return this.N.t(sh6Var);
    }

    @Override
    public final long u() {
        return this.N.u();
    }

    @Override
    public final void v(long j) {
        int i;
        qj2[] qj2VarArr = this.L;
        int length = qj2VarArr.length;
        int i2 = 0;
        while (i2 < length) {
            qj2 qj2Var = qj2VarArr[i2];
            if (!qj2Var.r.T()) {
                long d = this.O.d(this.P);
                d1a d1aVar = qj2Var.y;
                evh.q(!qj2Var.r.T());
                if (!qj2Var.z() && d != -9223372036854775807L && !qj2Var.w.isEmpty()) {
                    pi0 x = qj2Var.x();
                    long j2 = x.x;
                    if (j2 == -9223372036854775807L) {
                        j2 = x.n;
                    }
                    if (j2 > d) {
                        long s = d1aVar.s();
                        if (s > d) {
                            d1aVar.m(Math.max(d, d1aVar.t() + 1));
                            d1a[] d1aVarArr = qj2Var.H;
                            int length2 = d1aVarArr.length;
                            int i3 = 0;
                            while (i3 < length2) {
                                d1a d1aVar2 = d1aVarArr[i3];
                                d1aVar2.m(Math.max(d, d1aVar2.t() + 1));
                                i3++;
                                i2 = i2;
                            }
                            i = i2;
                            qj2Var.h.B(d, qj2Var.a, s);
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
