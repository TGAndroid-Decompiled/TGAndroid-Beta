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
public final class ib3 implements j77, yqa {
    public static final Pattern W = Pattern.compile("CC([1-4])=(.+)");
    public static final Pattern X = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    public final lr I;
    public final iy3 J;
    public i77 K;
    public cw2 N;
    public eb3 O;
    public int P;
    public List Q;
    public boolean S;
    public long T;
    public long U;
    public boolean V;
    public final int a;
    public final bm2 b;
    public final snc c;
    public final ly3 d;
    public final sye e;
    public final qra f;
    public final long h;
    public final zn6 n;
    public final b73 r;
    public final smc s;
    public final hb3[] w;
    public final ho2 x;
    public final hx8 y;
    public boolean R = true;
    public mm2[] L = new mm2[0];
    public jc4[] M = new jc4[0];
    public final IdentityHashMap H = new IdentityHashMap();

    public ib3(int i, eb3 eb3Var, qra qraVar, int i2, bm2 bm2Var, snc sncVar, ly3 ly3Var, iy3 iy3Var, sye syeVar, lr lrVar, long j, zn6 zn6Var, b73 b73Var, ho2 ho2Var, qb5 qb5Var, jx8 jx8Var) {
        String m;
        int i3;
        int[][] iArr;
        boolean[] zArr;
        ix4[][] ix4VarArr;
        ix4[] ix4VarArr2;
        il3 c;
        Integer num;
        bm2 bm2Var2 = bm2Var;
        ly3 ly3Var2 = ly3Var;
        this.a = i;
        this.O = eb3Var;
        this.f = qraVar;
        this.P = i2;
        this.b = bm2Var2;
        this.c = sncVar;
        this.d = ly3Var2;
        this.J = iy3Var;
        this.e = syeVar;
        this.I = lrVar;
        this.h = j;
        this.n = zn6Var;
        this.r = b73Var;
        this.x = ho2Var;
        boolean z = true;
        this.y = new hx8(eb3Var, qb5Var, b73Var);
        int i4 = 0;
        ho2Var.getClass();
        bw4 bw4Var = b16.b;
        zq9 zq9Var = zq9.e;
        this.N = new cw2(zq9Var, zq9Var);
        qn8 b = eb3Var.b(i2);
        List list = b.d;
        this.Q = list;
        List list2 = b.c;
        int size = list2.size();
        HashMap hashMap = new HashMap(khf.a(size));
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i5 = 0; i5 < size; i5++) {
            hashMap.put(Long.valueOf(((ia) list2.get(i5)).a), Integer.valueOf(i5));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i5));
            arrayList.add(arrayList2);
            sparseArray.put(i5, arrayList2);
        }
        int i6 = 0;
        while (i6 < size) {
            ia iaVar = (ia) list2.get(i6);
            List list3 = iaVar.e;
            List list4 = iaVar.f;
            boolean z2 = z;
            il3 c2 = c("http://dashif.org/guidelines/trickmode", list3);
            c2 = c2 == null ? c("http://dashif.org/guidelines/trickmode", list4) : c2;
            int intValue = (c2 == null || (num = (Integer) hashMap.get(Long.valueOf(Long.parseLong(c2.b)))) == null || !a(iaVar, (ia) list2.get(num.intValue()))) ? i6 : num.intValue();
            if (intValue == i6 && (c = c("urn:mpeg:dash:adaptation-set-switching:2016", list4)) != null) {
                String str = c.b;
                String str2 = ayc.a;
                String[] split = str.split(",", -1);
                int length = split.length;
                for (int i7 = i4; i7 < length; i7++) {
                    Integer num2 = (Integer) hashMap.get(Long.valueOf(Long.parseLong(split[i7])));
                    if (num2 != null && a(iaVar, (ia) list2.get(num2.intValue()))) {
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
            int[] f = oef.f((Collection) arrayList.get(i8));
            iArr2[i8] = f;
            Arrays.sort(f);
        }
        boolean[] zArr2 = new boolean[size2];
        ix4[][] ix4VarArr3 = new ix4[size2];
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
                List list7 = ((ia) list2.get(iArr3[i11])).c;
                iArr = iArr2;
                for (int i12 = 0; i12 < list7.size(); i12++) {
                    if (!((nt9) list7.get(i12)).d.isEmpty()) {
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
                    ia iaVar2 = (ia) list2.get(i14);
                    List list8 = ((ia) list2.get(i14)).d;
                    int[] iArr5 = iArr4;
                    int i15 = 0;
                    while (i15 < list8.size()) {
                        il3 il3Var = (il3) list8.get(i15);
                        zArr = zArr2;
                        ix4VarArr = ix4VarArr3;
                        if ("urn:scte:dash:cc:cea-608:2015".equals(il3Var.a)) {
                            hx4 hx4Var = new hx4();
                            hx4Var.s = zt7.n("application/cea-608");
                            hx4Var.a = yz6.p(new StringBuilder(), iaVar2.a, ":cea608");
                            ix4VarArr2 = l(il3Var, W, new ix4(hx4Var));
                            break;
                        } else if ("urn:scte:dash:cc:cea-708:2015".equals(il3Var.a)) {
                            hx4 hx4Var2 = new hx4();
                            hx4Var2.s = zt7.n("application/cea-708");
                            hx4Var2.a = yz6.p(new StringBuilder(), iaVar2.a, ":cea708");
                            ix4VarArr2 = l(il3Var, X, new ix4(hx4Var2));
                            break;
                        } else {
                            i15++;
                            ix4VarArr3 = ix4VarArr;
                            zArr2 = zArr;
                        }
                    }
                    i13++;
                    iArr4 = iArr5;
                } else {
                    zArr = zArr2;
                    ix4VarArr = ix4VarArr3;
                    ix4VarArr2 = new ix4[0];
                    break;
                }
            }
            ix4VarArr[i9] = ix4VarArr2;
            i10 += ix4VarArr2.length;
            i9++;
            ix4VarArr3 = ix4VarArr;
            iArr2 = iArr;
            zArr2 = zArr;
        }
        int[][] iArr6 = iArr2;
        boolean[] zArr3 = zArr2;
        ix4[][] ix4VarArr4 = ix4VarArr3;
        int size3 = list.size() + i10 + size2;
        rmc[] rmcVarArr = new rmc[size3];
        hb3[] hb3VarArr = new hb3[size3];
        int i16 = 0;
        int i17 = 0;
        while (i17 < size2) {
            int[] iArr7 = iArr6[i17];
            ArrayList arrayList3 = new ArrayList();
            for (int i18 : iArr7) {
                arrayList3.addAll(((ia) list2.get(i18)).c);
            }
            int size4 = arrayList3.size();
            ix4[] ix4VarArr5 = new ix4[size4];
            int i19 = 0;
            while (i19 < size4) {
                int i20 = size2;
                ix4 ix4Var = ((nt9) arrayList3.get(i19)).a;
                int i21 = i16;
                hx4 a = ix4Var.a();
                a.W = ly3Var2.E0(ix4Var);
                ix4VarArr5[i19] = new ix4(a);
                i19++;
                size2 = i20;
                i16 = i21;
            }
            int i22 = size2;
            int i23 = i16;
            ia iaVar3 = (ia) list2.get(iArr7[0]);
            long j2 = iaVar3.a;
            if (j2 != -1) {
                m = Long.toString(j2);
            } else {
                m = dg9.m(i17, "unset:");
            }
            int i24 = i23 + 1;
            if (zArr3[i17]) {
                i3 = i23 + 2;
            } else {
                i3 = i24;
                i24 = -1;
            }
            int i25 = ix4VarArr4[i17].length != 0 ? i3 : -1;
            j(bm2Var2, ix4VarArr5);
            List list9 = list2;
            rmcVarArr[i23] = new rmc(m, ix4VarArr5);
            int i26 = i23;
            hb3VarArr[i26] = new hb3(iaVar3.b, 0, iArr7, i23, i24, i25, ix4VarArr4[i17].length, -1, null);
            int i27 = -1;
            if (i24 != -1) {
                String q = rl4.q(m, ":emsg");
                hx4 hx4Var3 = new hx4();
                hx4Var3.a = q;
                hx4Var3.s = zt7.n("application/x-emsg");
                hx4Var3.m = m;
                ix4[] ix4VarArr6 = new ix4[z3];
                ix4VarArr6[0] = new ix4(hx4Var3);
                rmcVarArr[i24] = new rmc(q, ix4VarArr6);
                hb3 hb3Var = new hb3(5, 1, iArr7, i26, -1, -1, -1, -1, null);
                i26 = i26;
                hb3VarArr[i24] = hb3Var;
                i27 = -1;
            }
            if (i25 != i27) {
                ix4[] ix4VarArr7 = ix4VarArr4[i17];
                j(bm2Var2, ix4VarArr7);
                int i28 = 0;
                while (i28 < ix4VarArr7.length) {
                    ix4 ix4Var2 = ix4VarArr7[i28];
                    ix4[] ix4VarArr8 = ix4VarArr4[i17];
                    hx4 a2 = ix4Var2.a();
                    a2.m = m;
                    int i29 = i26;
                    ix4VarArr8[i28] = new ix4(a2);
                    hb3VarArr[i25] = new hb3(3, 1, iArr7, i29, -1, -1, -1, -1, ix4Var2);
                    rmcVarArr[i25] = new rmc(m + ":cc:" + i28, ix4VarArr4[i17][i28]);
                    i25++;
                    i28++;
                    i26 = i29;
                }
                i3 += ix4VarArr7.length;
            }
            i16 = i3;
            i17++;
            size2 = i22;
            bm2Var2 = bm2Var;
            ly3Var2 = ly3Var;
            list2 = list9;
            z3 = true;
        }
        int i30 = 0;
        while (i30 < list.size()) {
            kc4 kc4Var = (kc4) list.get(i30);
            hx4 hx4Var4 = new hx4();
            hx4Var4.a = kc4Var.a();
            hx4Var4.s = zt7.n("application/x-emsg");
            rmcVarArr[i16] = new rmc(kc4Var.a() + ":" + i30, new ix4(hx4Var4));
            hb3VarArr[i16] = new hb3(5, 2, new int[0], -1, -1, -1, -1, i30, null);
            i30++;
            i16++;
        }
        Pair create = Pair.create(new smc(rmcVarArr), hb3VarArr);
        this.s = (smc) create.first;
        this.w = (hb3[]) create.second;
        this.U = Long.MIN_VALUE;
    }

    public static boolean a(ia iaVar, ia iaVar2) {
        int i = iaVar.b;
        List list = iaVar.c;
        int i2 = iaVar2.b;
        List list2 = iaVar2.c;
        if (i == i2) {
            if (!list.isEmpty() && !list2.isEmpty()) {
                ix4 ix4Var = ((nt9) list.get(0)).a;
                ix4 ix4Var2 = ((nt9) list2.get(0)).a;
                int i3 = ix4Var.f & (-16385);
                int i4 = ix4Var2.f & (-16385);
                if (Objects.equals(ix4Var.d, ix4Var2.d) && i3 == i4) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public static il3 c(String str, List list) {
        for (int i = 0; i < list.size(); i++) {
            il3 il3Var = (il3) list.get(i);
            if (str.equals(il3Var.a)) {
                return il3Var;
            }
        }
        return null;
    }

    public static void j(bm2 bm2Var, ix4[] ix4VarArr) {
        String str;
        for (int i = 0; i < ix4VarArr.length; i++) {
            ix4 ix4Var = ix4VarArr[i];
            n61 n61Var = (n61) bm2Var.c;
            if (n61Var.b && ((wuf) n61Var.c).t(ix4Var)) {
                hx4 a = ix4Var.a();
                String str2 = ix4Var.l;
                a.s = zt7.n("application/x-media3-cues");
                a.T = ((wuf) n61Var.c).W0(ix4Var);
                StringBuilder sb = new StringBuilder();
                sb.append(ix4Var.t);
                if (str2 != null) {
                    str = " ".concat(str2);
                } else {
                    str = "";
                }
                sb.append(str);
                a.k = sb.toString();
                a.x = Long.MAX_VALUE;
                ix4Var = new ix4(a);
            }
            ix4VarArr[i] = ix4Var;
        }
    }

    public static ix4[] l(il3 il3Var, Pattern pattern, ix4 ix4Var) {
        String str = il3Var.b;
        if (str == null) {
            return new ix4[]{ix4Var};
        }
        String str2 = ayc.a;
        String[] split = str.split(";", -1);
        ix4[] ix4VarArr = new ix4[split.length];
        for (int i = 0; i < split.length; i++) {
            Matcher matcher = pattern.matcher(split[i]);
            if (!matcher.matches()) {
                return new ix4[]{ix4Var};
            }
            int parseInt = Integer.parseInt(matcher.group(1));
            hx4 a = ix4Var.a();
            a.a = ix4Var.a + ":" + parseInt;
            a.S = parseInt;
            a.d = matcher.group(2);
            ix4VarArr[i] = new ix4(a);
        }
        return ix4VarArr;
    }

    @Override
    public final void R(zqa zqaVar) {
        this.K.R(this);
    }

    @Override
    public final long b(long j) {
        this.U = j;
        for (mm2 mm2Var : this.L) {
            mm2Var.G(j);
        }
        return j;
    }

    @Override
    public final long d(ne4[] ne4VarArr, boolean[] zArr, cba[] cbaVarArr, boolean[] zArr2, long j) {
        int i;
        boolean z;
        int[] iArr;
        int[] iArr2;
        int i2;
        int i3;
        ?? r29;
        int i4;
        rmc rmcVar;
        int i5;
        gx8 gx8Var;
        int[] iArr3;
        long j2;
        ?? r13;
        boolean z2;
        ne4[] ne4VarArr2 = ne4VarArr;
        int[] iArr4 = new int[ne4VarArr2.length];
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i = -1;
            if (i7 >= ne4VarArr2.length) {
                break;
            }
            ne4 ne4Var = ne4VarArr2[i7];
            if (ne4Var != null) {
                iArr4[i7] = this.s.b(ne4Var.c());
            } else {
                iArr4[i7] = -1;
            }
            i7++;
        }
        for (int i8 = 0; i8 < ne4VarArr2.length; i8++) {
            if (ne4VarArr2[i8] == null || !zArr[i8]) {
                ?? r4 = cbaVarArr[i8];
                if (r4 instanceof mm2) {
                    ((mm2) r4).E(this);
                } else if (r4 instanceof lm2) {
                    lm2 lm2Var = (lm2) r4;
                    boolean[] zArr3 = lm2Var.e.d;
                    int i9 = lm2Var.c;
                    alf.q(zArr3[i9]);
                    zArr3[i9] = false;
                }
                cbaVarArr[i8] = 0;
            }
        }
        int i10 = 0;
        while (true) {
            z = true;
            if (i10 >= ne4VarArr2.length) {
                break;
            }
            ?? r42 = cbaVarArr[i10];
            if ((r42 instanceof aa4) || (r42 instanceof lm2)) {
                int g = g(iArr4, i10);
                if (g == -1) {
                    z2 = cbaVarArr[i10] instanceof aa4;
                } else {
                    ?? r10 = cbaVarArr[i10];
                    z2 = ((r10 instanceof lm2) && ((lm2) r10).a == cbaVarArr[g]) ? false : false;
                }
                if (!z2) {
                    ?? r43 = cbaVarArr[i10];
                    if (r43 instanceof lm2) {
                        lm2 lm2Var2 = (lm2) r43;
                        boolean[] zArr4 = lm2Var2.e.d;
                        int i11 = lm2Var2.c;
                        alf.q(zArr4[i11]);
                        zArr4[i11] = false;
                    }
                    cbaVarArr[i10] = 0;
                }
            }
            i10++;
        }
        int i12 = 0;
        while (i12 < ne4VarArr2.length) {
            ne4 ne4Var2 = ne4VarArr2[i12];
            if (ne4Var2 == null) {
                iArr2 = iArr4;
                i2 = i12;
                i3 = i6;
            } else {
                ?? r12 = cbaVarArr[i12];
                if (r12 == 0) {
                    zArr2[i12] = z;
                    hb3 hb3Var = this.w[iArr4[i12]];
                    byte b = hb3Var.c;
                    if (b == 0) {
                        int i13 = hb3Var.f;
                        if (i13 != i) {
                            r29 = z;
                        } else {
                            r29 = i6;
                        }
                        if (r29 != 0) {
                            rmcVar = this.s.a(i13);
                            i4 = z;
                        } else {
                            i4 = i6;
                            rmcVar = null;
                        }
                        z06 p = b16.p();
                        int i14 = i6;
                        if (hb3Var.g != i) {
                            int i15 = i14;
                            z = z;
                            while (i15 < hb3Var.h) {
                                boolean z3 = z;
                                ix4 ix4Var = this.w[hb3Var.g + i15].i;
                                if (ix4Var != null) {
                                    p.c(ix4Var);
                                }
                                i15++;
                                z = z3;
                            }
                        }
                        boolean z4 = z;
                        zq9 g2 = p.g();
                        int i16 = i4 + g2.d;
                        int i17 = i12;
                        ix4[] ix4VarArr = new ix4[i16];
                        int[] iArr5 = new int[i16];
                        if (r29 != 0) {
                            ix4VarArr[i14] = rmcVar.d[i14];
                            iArr5[i14] = 5;
                            i5 = z4;
                        } else {
                            i5 = i14;
                        }
                        z06 p2 = b16.p();
                        for (int i18 = i14; i18 < g2.d; i18++) {
                            ix4 ix4Var2 = (ix4) g2.get(i18);
                            ix4VarArr[i5] = ix4Var2;
                            iArr5[i5] = 3;
                            p2.c(ix4Var2);
                            i5++;
                        }
                        zq9 g3 = p2.g();
                        if (this.O.d && r29 != 0) {
                            hx8 hx8Var = this.y;
                            gx8Var = new gx8(hx8Var, hx8Var.a);
                        } else {
                            gx8Var = null;
                        }
                        eb3 eb3Var = this.O;
                        int i19 = this.P;
                        int[] iArr6 = hb3Var.a;
                        long d = eb3Var.d(i19);
                        List list = eb3Var.b(i19).c;
                        int i20 = i14;
                        while (true) {
                            if (i20 < iArr6.length) {
                                List list2 = ((ia) list.get(iArr6[i20])).c;
                                iArr3 = iArr4;
                                for (int i21 = i14; i21 < list2.size(); i21++) {
                                    ob3 b2 = ((nt9) list2.get(i21)).b();
                                    if (b2 != null && b2.W1(d) != 0) {
                                        j2 = b2.d(b2.B0(j, d));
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
                            eb3 eb3Var2 = this.O;
                            int i22 = this.P;
                            int[] iArr7 = hb3Var.a;
                            List list3 = eb3Var2.b(i22).c;
                            z06 p3 = b16.p();
                            int length = iArr7.length;
                            for (int i23 = i14; i23 < length; i23++) {
                                p3.d(((ia) list3.get(iArr7[i23])).c);
                            }
                            zq9 g4 = p3.g();
                            for (int i24 = i14; i24 < ne4Var2.length(); i24++) {
                                ix4 ix4Var3 = ((nt9) g4.get(ne4Var2.j(i24))).a;
                                if (!zt7.a(ix4Var3.t, ix4Var3.l)) {
                                    r13 = z4;
                                    break;
                                }
                            }
                        }
                        r13 = i14;
                        bm2 bm2Var = this.b;
                        zn6 zn6Var = this.n;
                        eb3 eb3Var3 = this.O;
                        qra qraVar = this.f;
                        int i25 = this.P;
                        int[] iArr8 = hb3Var.a;
                        int i26 = hb3Var.b;
                        long j4 = this.h;
                        snc sncVar = this.c;
                        mc3 createDataSource = ((kc3) bm2Var.b).createDataSource();
                        if (sncVar != null) {
                            createDataSource.addTransferListener(sncVar);
                        }
                        i2 = i17;
                        gx8 gx8Var2 = gx8Var;
                        iArr2 = iArr3;
                        mm2 mm2Var = new mm2(hb3Var.b, iArr5, ix4VarArr, new dg3((n61) bm2Var.c, zn6Var, eb3Var3, qraVar, i25, iArr8, ne4Var2, i26, createDataSource, j4, r29, g3, gx8Var), this, this.r, j, this.d, this.J, this.e, this.I, r13, j3, null);
                        mm2Var.G(this.U);
                        synchronized (this) {
                            this.H.put(mm2Var, gx8Var2);
                        }
                        cbaVarArr[i2] = mm2Var;
                    } else {
                        iArr2 = iArr4;
                        i2 = i12;
                        if (b == 2) {
                            i3 = 0;
                            cbaVarArr[i2] = new jc4((kc4) this.Q.get(hb3Var.d), ne4Var2.c().d[0], this.O.d);
                        }
                    }
                    i3 = 0;
                } else {
                    iArr2 = iArr4;
                    i2 = i12;
                    i3 = i6;
                    if (r12 instanceof mm2) {
                        ((mm2) r12).e.i = ne4Var2;
                    }
                }
            }
            i6 = i3;
            iArr4 = iArr2;
            i = -1;
            z = true;
            i12 = i2 + 1;
            ne4VarArr2 = ne4VarArr;
        }
        int[] iArr9 = iArr4;
        ?? r3 = i6;
        while (i6 < ne4VarArr.length) {
            if (cbaVarArr[i6] == 0 && ne4VarArr[i6] != null) {
                iArr = iArr9;
                hb3 hb3Var2 = this.w[iArr[i6]];
                if (hb3Var2.c != 1) {
                    continue;
                } else {
                    int g5 = g(iArr, i6);
                    if (g5 == -1) {
                        cbaVarArr[i6] = new Object();
                    } else {
                        mm2 mm2Var2 = (mm2) cbaVarArr[g5];
                        int i27 = hb3Var2.b;
                        boolean[] zArr5 = mm2Var2.d;
                        aba[] abaVarArr = mm2Var2.H;
                        for (int i28 = r3 == true ? 1 : 0; i28 < abaVarArr.length; i28++) {
                            if (mm2Var2.b[i28] == i27) {
                                alf.q(!zArr5[i28]);
                                zArr5[i28] = true;
                                abaVarArr[i28].J(j, true);
                                cbaVarArr[i6] = new lm2(mm2Var2, mm2Var2, abaVarArr[i28], i28);
                            }
                        }
                        w5c.e();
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
        int length2 = cbaVarArr.length;
        for (int i29 = r3 == true ? 1 : 0; i29 < length2; i29++) {
            ?? r9 = cbaVarArr[i29];
            if (r9 instanceof mm2) {
                mm2 mm2Var3 = (mm2) r9;
                if (this.S) {
                    mm2Var3.S = true;
                }
                arrayList.add(mm2Var3);
            } else if (r9 instanceof jc4) {
                arrayList2.add((jc4) r9);
            }
        }
        mm2[] mm2VarArr = new mm2[arrayList.size()];
        this.L = mm2VarArr;
        arrayList.toArray(mm2VarArr);
        jc4[] jc4VarArr = new jc4[arrayList2.size()];
        this.M = jc4VarArr;
        arrayList2.toArray(jc4VarArr);
        ho2 ho2Var = this.x;
        AbstractList b3 = chf.b(arrayList, new p61((byte) 4));
        ho2Var.getClass();
        this.N = new cw2(arrayList, b3);
        if (this.R) {
            this.R = r3;
            this.T = j;
            if (!this.S) {
                mm2[] mm2VarArr2 = this.L;
                int length3 = mm2VarArr2.length;
                int i30 = r3 == true ? 1 : 0;
                while (true) {
                    if (i30 >= length3) {
                        break;
                    } else if (mm2VarArr2[i30].B()) {
                        this.V = true;
                        mm2[] mm2VarArr3 = this.L;
                        int length4 = mm2VarArr3.length;
                        for (int i31 = r3 == true ? 1 : 0; i31 < length4; i31++) {
                            mm2VarArr3[i31].T = true;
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
    public final void e() {
        this.S = true;
    }

    @Override
    public final boolean f() {
        return this.N.f();
    }

    public final int g(int[] iArr, int i) {
        int i2 = iArr[i];
        if (i2 != -1) {
            hb3[] hb3VarArr = this.w;
            int i3 = hb3VarArr[i2].e;
            for (int i4 = 0; i4 < iArr.length; i4++) {
                int i5 = iArr[i4];
                if (i5 == i3 && hb3VarArr[i5].c == 0) {
                    return i4;
                }
            }
        }
        return -1;
    }

    @Override
    public final long h() {
        return this.N.h();
    }

    @Override
    public final long i(long r19, defpackage.jha r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ib3.i(long, jha):long");
    }

    @Override
    public final void k() {
        this.n.g();
    }

    @Override
    public final long m(long j) {
        long j2;
        int i;
        lj0 lj0Var;
        boolean z;
        boolean J;
        int i2;
        boolean z2;
        lj0 lj0Var2;
        mm2[] mm2VarArr = this.L;
        int length = mm2VarArr.length;
        boolean z3 = false;
        int i3 = 0;
        while (i3 < length) {
            mm2 mm2Var = mm2VarArr[i3];
            aba[] abaVarArr = mm2Var.H;
            aba abaVar = mm2Var.y;
            bb7 bb7Var = mm2Var.r;
            ?? r14 = mm2Var.w;
            mm2Var.N = j;
            mm2Var.Q = z3;
            mm2Var.R = z3;
            if (mm2Var.A()) {
                mm2Var.M = j;
                z2 = z3;
                i = i3;
            } else {
                ?? r15 = z3;
                while (true) {
                    if (r15 < r14.size()) {
                        lj0Var = (lj0) r14.get(r15);
                        int i4 = (lj0Var.h > j ? 1 : (lj0Var.h == j ? 0 : -1));
                        i = i3;
                        if (i4 == 0 && lj0Var.w == -9223372036854775807L) {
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
                lj0Var = null;
                if (lj0Var != null) {
                    J = abaVar.I(lj0Var.d(0));
                } else {
                    long h = mm2Var.h();
                    if (h != Long.MIN_VALUE && j >= h) {
                        z = false;
                    } else {
                        z = true;
                    }
                    J = abaVar.J(j, z);
                }
                if (J && (lj0Var2 = mm2Var.P) != null) {
                    i2 = 0;
                    if (lj0Var2.d(0) <= abaVar.v()) {
                        J = false;
                    }
                } else {
                    i2 = 0;
                }
                if (J) {
                    mm2Var.O = mm2Var.D(abaVar.v(), i2);
                    for (aba abaVar2 : abaVarArr) {
                        abaVar2.J(j, true);
                    }
                } else {
                    mm2Var.M = j;
                    mm2Var.V = false;
                    r14.clear();
                    mm2Var.O = 0;
                    if (bb7Var.d0()) {
                        abaVar.l();
                        for (aba abaVar3 : abaVarArr) {
                            abaVar3.l();
                        }
                        bb7Var.p();
                    } else {
                        bb7Var.d = null;
                        z2 = false;
                        abaVar.G(false);
                        for (aba abaVar4 : mm2Var.H) {
                            abaVar4.G(false);
                        }
                    }
                }
                z2 = false;
            }
            i3 = i + 1;
            z3 = z2;
        }
        jc4[] jc4VarArr = this.M;
        int length2 = jc4VarArr.length;
        for (int i5 = z3; i5 < length2; i5++) {
            jc4 jc4Var = jc4VarArr[i5];
            int b = ayc.b(jc4Var.c, j, true);
            jc4Var.h = b;
            if (jc4Var.d && b == jc4Var.c.length) {
                j2 = j;
            } else {
                j2 = -9223372036854775807L;
            }
            jc4Var.n = j2;
        }
        return j;
    }

    @Override
    public final void n(long j) {
        mm2[] mm2VarArr;
        for (mm2 mm2Var : this.L) {
            aba abaVar = mm2Var.y;
            if (!mm2Var.A()) {
                int i = abaVar.q;
                abaVar.k(j, true);
                int i2 = abaVar.q;
                if (i2 > i) {
                    long r = abaVar.r();
                    int i3 = 0;
                    while (true) {
                        aba[] abaVarArr = mm2Var.H;
                        if (i3 >= abaVarArr.length) {
                            break;
                        }
                        abaVarArr[i3].k(r, mm2Var.d[i3]);
                        i3++;
                    }
                }
                int min = Math.min(mm2Var.D(i2, 0), mm2Var.O);
                if (min > 0) {
                    ayc.d0(0, min, mm2Var.w);
                    mm2Var.O -= min;
                }
            }
        }
    }

    @Override
    public final long p() {
        mm2[] mm2VarArr;
        if (this.V) {
            boolean z = false;
            for (mm2 mm2Var : this.L) {
                mm2Var.getClass();
                try {
                    boolean z2 = mm2Var.R;
                    mm2Var.R = false;
                    z |= z2;
                } catch (Throwable th) {
                    mm2Var.R = false;
                    throw th;
                }
            }
            mm2[] mm2VarArr2 = this.L;
            int length = mm2VarArr2.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    if (mm2VarArr2[i].B()) {
                        break;
                    }
                    i++;
                } else {
                    this.V = false;
                    for (mm2 mm2Var2 : this.L) {
                        mm2Var2.T = false;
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
    public final void q(i77 i77Var, long j) {
        this.K = i77Var;
        i77Var.r(this);
    }

    @Override
    public final smc s() {
        return this.s;
    }

    @Override
    public final boolean t(fo6 fo6Var) {
        return this.N.t(fo6Var);
    }

    @Override
    public final long v() {
        return this.N.v();
    }

    @Override
    public final void w(long j) {
        int i;
        mm2[] mm2VarArr = this.L;
        int length = mm2VarArr.length;
        int i2 = 0;
        while (i2 < length) {
            mm2 mm2Var = mm2VarArr[i2];
            if (!mm2Var.r.d0()) {
                long d = this.O.d(this.P);
                aba abaVar = mm2Var.y;
                alf.q(!mm2Var.r.d0());
                if (!mm2Var.A() && d != -9223372036854775807L && !mm2Var.w.isEmpty()) {
                    lj0 y = mm2Var.y();
                    long j2 = y.x;
                    if (j2 == -9223372036854775807L) {
                        j2 = y.n;
                    }
                    if (j2 > d) {
                        long s = abaVar.s();
                        if (s > d) {
                            abaVar.m(Math.max(d, abaVar.t() + 1));
                            aba[] abaVarArr = mm2Var.H;
                            int length2 = abaVarArr.length;
                            int i3 = 0;
                            while (i3 < length2) {
                                aba abaVar2 = abaVarArr[i3];
                                abaVar2.m(Math.max(d, abaVar2.t() + 1));
                                i3++;
                                i2 = i2;
                            }
                            i = i2;
                            mm2Var.h.B(d, mm2Var.a, s);
                            i2 = i + 1;
                        }
                    }
                }
            }
            i = i2;
            i2 = i + 1;
        }
        this.N.w(j);
    }
}
