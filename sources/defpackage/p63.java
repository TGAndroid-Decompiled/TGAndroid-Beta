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
public final class p63 implements px6, aca {
    public static final Pattern W = Pattern.compile("CC([1-4])=(.+)");
    public static final Pattern X = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    public final yq I;
    public final mt3 J;
    public ox6 K;
    public qr2 N;
    public l63 O;
    public int P;
    public List Q;
    public boolean S;
    public long T;
    public long U;
    public boolean V;
    public final int a;
    public final uh2 b;
    public final l9f c;
    public final pt3 d;
    public final rfi e;
    public final sca f;
    public final long h;
    public final ce6 n;
    public final oh2 r;
    public final j8f s;
    public final o63[] w;
    public final fk7 x;
    public final ql8 y;
    public boolean R = true;
    public fi2[] L = new fi2[0];
    public n64[] M = new n64[0];
    public final IdentityHashMap H = new IdentityHashMap();

    public p63(int i, l63 l63Var, sca scaVar, int i2, uh2 uh2Var, l9f l9fVar, pt3 pt3Var, mt3 mt3Var, rfi rfiVar, yq yqVar, long j, ce6 ce6Var, oh2 oh2Var, fk7 fk7Var, tq9 tq9Var, sl8 sl8Var) {
        String k;
        int i3;
        int[][] iArr;
        boolean[] zArr;
        qq4[][] qq4VarArr;
        qq4[] qq4VarArr2;
        ng3 c;
        Integer num;
        uh2 uh2Var2 = uh2Var;
        pt3 pt3Var2 = pt3Var;
        this.a = i;
        this.O = l63Var;
        this.f = scaVar;
        this.P = i2;
        this.b = uh2Var2;
        this.c = l9fVar;
        this.d = pt3Var2;
        this.J = mt3Var;
        this.e = rfiVar;
        this.I = yqVar;
        this.h = j;
        this.n = ce6Var;
        this.r = oh2Var;
        this.x = fk7Var;
        boolean z = true;
        this.y = new ql8(l63Var, tq9Var, oh2Var);
        int i4 = 0;
        fk7Var.getClass();
        mp4 mp4Var = vr5.b;
        wd9 wd9Var = wd9.e;
        this.N = new qr2(wd9Var, wd9Var);
        ec8 b = l63Var.b(i2);
        List list = b.d;
        this.Q = list;
        List list2 = b.c;
        int size = list2.size();
        HashMap hashMap = new HashMap(h3i.a(size));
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
            ng3 c2 = c("http://dashif.org/guidelines/trickmode", list3);
            c2 = c2 == null ? c("http://dashif.org/guidelines/trickmode", list4) : c2;
            int intValue = (c2 == null || (num = (Integer) hashMap.get(Long.valueOf(Long.parseLong(c2.b)))) == null || !a(iaVar, (ia) list2.get(num.intValue()))) ? i6 : num.intValue();
            if (intValue == i6 && (c = c("urn:mpeg:dash:adaptation-set-switching:2016", list4)) != null) {
                String str = c.b;
                String str2 = pjf.a;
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
            int[] f = h1i.f((Collection) arrayList.get(i8));
            iArr2[i8] = f;
            Arrays.sort(f);
        }
        boolean[] zArr2 = new boolean[size2];
        qq4[][] qq4VarArr3 = new qq4[size2];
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
                    if (!((ig9) list7.get(i12)).d.isEmpty()) {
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
                        ng3 ng3Var = (ng3) list8.get(i15);
                        zArr = zArr2;
                        qq4VarArr = qq4VarArr3;
                        if ("urn:scte:dash:cc:cea-608:2015".equals(ng3Var.a)) {
                            pq4 pq4Var = new pq4();
                            pq4Var.s = rj7.n("application/cea-608");
                            pq4Var.a = zo6.r(new StringBuilder(), iaVar2.a, ":cea608");
                            qq4VarArr2 = n(ng3Var, W, new qq4(pq4Var));
                            break;
                        } else if ("urn:scte:dash:cc:cea-708:2015".equals(ng3Var.a)) {
                            pq4 pq4Var2 = new pq4();
                            pq4Var2.s = rj7.n("application/cea-708");
                            pq4Var2.a = zo6.r(new StringBuilder(), iaVar2.a, ":cea708");
                            qq4VarArr2 = n(ng3Var, X, new qq4(pq4Var2));
                            break;
                        } else {
                            i15++;
                            qq4VarArr3 = qq4VarArr;
                            zArr2 = zArr;
                        }
                    }
                    i13++;
                    iArr4 = iArr5;
                } else {
                    zArr = zArr2;
                    qq4VarArr = qq4VarArr3;
                    qq4VarArr2 = new qq4[0];
                    break;
                }
            }
            qq4VarArr[i9] = qq4VarArr2;
            i10 += qq4VarArr2.length;
            i9++;
            qq4VarArr3 = qq4VarArr;
            iArr2 = iArr;
            zArr2 = zArr;
        }
        int[][] iArr6 = iArr2;
        boolean[] zArr3 = zArr2;
        qq4[][] qq4VarArr4 = qq4VarArr3;
        int size3 = list.size() + i10 + size2;
        i8f[] i8fVarArr = new i8f[size3];
        o63[] o63VarArr = new o63[size3];
        int i16 = 0;
        int i17 = 0;
        while (i17 < size2) {
            int[] iArr7 = iArr6[i17];
            ArrayList arrayList3 = new ArrayList();
            for (int i18 : iArr7) {
                arrayList3.addAll(((ia) list2.get(i18)).c);
            }
            int size4 = arrayList3.size();
            qq4[] qq4VarArr5 = new qq4[size4];
            int i19 = 0;
            while (i19 < size4) {
                int i20 = size2;
                qq4 qq4Var = ((ig9) arrayList3.get(i19)).a;
                int i21 = i16;
                pq4 a = qq4Var.a();
                a.W = pt3Var2.z(qq4Var);
                qq4VarArr5[i19] = new qq4(a);
                i19++;
                size2 = i20;
                i16 = i21;
            }
            int i22 = size2;
            int i23 = i16;
            ia iaVar3 = (ia) list2.get(iArr7[0]);
            long j2 = iaVar3.a;
            if (j2 != -1) {
                k = Long.toString(j2);
            } else {
                k = loa.k(i17, "unset:");
            }
            int i24 = i23 + 1;
            if (zArr3[i17]) {
                i3 = i23 + 2;
            } else {
                i3 = i24;
                i24 = -1;
            }
            int i25 = qq4VarArr4[i17].length != 0 ? i3 : -1;
            j(uh2Var2, qq4VarArr5);
            List list9 = list2;
            i8fVarArr[i23] = new i8f(k, qq4VarArr5);
            int i26 = i23;
            o63VarArr[i26] = new o63(iaVar3.b, 0, iArr7, i23, i24, i25, qq4VarArr4[i17].length, -1, null);
            int i27 = -1;
            if (i24 != -1) {
                String r = of4.r(k, ":emsg");
                pq4 pq4Var3 = new pq4();
                pq4Var3.a = r;
                pq4Var3.s = rj7.n("application/x-emsg");
                pq4Var3.m = k;
                qq4[] qq4VarArr6 = new qq4[z3];
                qq4VarArr6[0] = new qq4(pq4Var3);
                i8fVarArr[i24] = new i8f(r, qq4VarArr6);
                o63 o63Var = new o63(5, 1, iArr7, i26, -1, -1, -1, -1, null);
                i26 = i26;
                o63VarArr[i24] = o63Var;
                i27 = -1;
            }
            if (i25 != i27) {
                qq4[] qq4VarArr7 = qq4VarArr4[i17];
                j(uh2Var2, qq4VarArr7);
                int i28 = 0;
                while (i28 < qq4VarArr7.length) {
                    qq4 qq4Var2 = qq4VarArr7[i28];
                    qq4[] qq4VarArr8 = qq4VarArr4[i17];
                    pq4 a2 = qq4Var2.a();
                    a2.m = k;
                    int i29 = i26;
                    qq4VarArr8[i28] = new qq4(a2);
                    o63VarArr[i25] = new o63(3, 1, iArr7, i29, -1, -1, -1, -1, qq4Var2);
                    i8fVarArr[i25] = new i8f(k + ":cc:" + i28, qq4VarArr4[i17][i28]);
                    i25++;
                    i28++;
                    i26 = i29;
                }
                i3 += qq4VarArr7.length;
            }
            i16 = i3;
            i17++;
            size2 = i22;
            uh2Var2 = uh2Var;
            pt3Var2 = pt3Var;
            list2 = list9;
            z3 = true;
        }
        int i30 = 0;
        while (i30 < list.size()) {
            o64 o64Var = (o64) list.get(i30);
            pq4 pq4Var4 = new pq4();
            pq4Var4.a = o64Var.a();
            pq4Var4.s = rj7.n("application/x-emsg");
            i8fVarArr[i16] = new i8f(o64Var.a() + ":" + i30, new qq4(pq4Var4));
            o63VarArr[i16] = new o63(5, 2, new int[0], -1, -1, -1, -1, i30, null);
            i30++;
            i16++;
        }
        Pair create = Pair.create(new j8f(i8fVarArr), o63VarArr);
        this.s = (j8f) create.first;
        this.w = (o63[]) create.second;
        this.U = Long.MIN_VALUE;
    }

    public static boolean a(ia iaVar, ia iaVar2) {
        int i = iaVar.b;
        List list = iaVar.c;
        int i2 = iaVar2.b;
        List list2 = iaVar2.c;
        if (i == i2) {
            if (!list.isEmpty() && !list2.isEmpty()) {
                qq4 qq4Var = ((ig9) list.get(0)).a;
                qq4 qq4Var2 = ((ig9) list2.get(0)).a;
                int i3 = qq4Var.f & (-16385);
                int i4 = qq4Var2.f & (-16385);
                if (Objects.equals(qq4Var.d, qq4Var2.d) && i3 == i4) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public static ng3 c(String str, List list) {
        for (int i = 0; i < list.size(); i++) {
            ng3 ng3Var = (ng3) list.get(i);
            if (str.equals(ng3Var.a)) {
                return ng3Var;
            }
        }
        return null;
    }

    public static void j(uh2 uh2Var, qq4[] qq4VarArr) {
        String str;
        for (int i = 0; i < qq4VarArr.length; i++) {
            qq4 qq4Var = qq4VarArr[i];
            t41 t41Var = (t41) uh2Var.c;
            if (t41Var.b && ((jri) t41Var.c).l(qq4Var)) {
                pq4 a = qq4Var.a();
                String str2 = qq4Var.l;
                a.s = rj7.n("application/x-media3-cues");
                a.T = ((jri) t41Var.c).C(qq4Var);
                StringBuilder sb = new StringBuilder();
                sb.append(qq4Var.t);
                if (str2 != null) {
                    str = " ".concat(str2);
                } else {
                    str = "";
                }
                sb.append(str);
                a.k = sb.toString();
                a.x = Long.MAX_VALUE;
                qq4Var = new qq4(a);
            }
            qq4VarArr[i] = qq4Var;
        }
    }

    public static qq4[] n(ng3 ng3Var, Pattern pattern, qq4 qq4Var) {
        String str = ng3Var.b;
        if (str == null) {
            return new qq4[]{qq4Var};
        }
        String str2 = pjf.a;
        String[] split = str.split(";", -1);
        qq4[] qq4VarArr = new qq4[split.length];
        for (int i = 0; i < split.length; i++) {
            Matcher matcher = pattern.matcher(split[i]);
            if (!matcher.matches()) {
                return new qq4[]{qq4Var};
            }
            int parseInt = Integer.parseInt(matcher.group(1));
            pq4 a = qq4Var.a();
            a.a = qq4Var.a + ":" + parseInt;
            a.S = parseInt;
            a.d = matcher.group(2);
            qq4VarArr[i] = new qq4(a);
        }
        return qq4VarArr;
    }

    @Override
    public final long b(long j) {
        this.U = j;
        for (fi2 fi2Var : this.L) {
            fi2Var.F(j);
        }
        return j;
    }

    @Override
    public final boolean d() {
        return this.N.d();
    }

    public final int e(int[] iArr, int i) {
        int i2 = iArr[i];
        if (i2 != -1) {
            o63[] o63VarArr = this.w;
            int i3 = o63VarArr[i2].e;
            for (int i4 = 0; i4 < iArr.length; i4++) {
                int i5 = iArr[i4];
                if (i5 == i3 && o63VarArr[i5].c == 0) {
                    return i4;
                }
            }
        }
        return -1;
    }

    @Override
    public final long f(r84[] r84VarArr, boolean[] zArr, ax9[] ax9VarArr, boolean[] zArr2, long j) {
        int i;
        boolean z;
        int[] iArr;
        int[] iArr2;
        int i2;
        int i3;
        ?? r29;
        int i4;
        i8f i8fVar;
        int i5;
        pl8 pl8Var;
        int[] iArr3;
        long j2;
        ?? r13;
        boolean z2;
        r84[] r84VarArr2 = r84VarArr;
        int[] iArr4 = new int[r84VarArr2.length];
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i = -1;
            if (i7 >= r84VarArr2.length) {
                break;
            }
            r84 r84Var = r84VarArr2[i7];
            if (r84Var != null) {
                iArr4[i7] = this.s.b(r84Var.c());
            } else {
                iArr4[i7] = -1;
            }
            i7++;
        }
        for (int i8 = 0; i8 < r84VarArr2.length; i8++) {
            if (r84VarArr2[i8] == null || !zArr[i8]) {
                ?? r4 = ax9VarArr[i8];
                if (r4 instanceof fi2) {
                    ((fi2) r4).E(this);
                } else if (r4 instanceof ei2) {
                    ei2 ei2Var = (ei2) r4;
                    boolean[] zArr3 = ei2Var.e.d;
                    int i9 = ei2Var.c;
                    a7i.q(zArr3[i9]);
                    zArr3[i9] = false;
                }
                ax9VarArr[i8] = 0;
            }
        }
        int i10 = 0;
        while (true) {
            z = true;
            if (i10 >= r84VarArr2.length) {
                break;
            }
            ?? r42 = ax9VarArr[i10];
            if ((r42 instanceof h44) || (r42 instanceof ei2)) {
                int e = e(iArr4, i10);
                if (e == -1) {
                    z2 = ax9VarArr[i10] instanceof h44;
                } else {
                    ?? r10 = ax9VarArr[i10];
                    z2 = ((r10 instanceof ei2) && ((ei2) r10).a == ax9VarArr[e]) ? false : false;
                }
                if (!z2) {
                    ?? r43 = ax9VarArr[i10];
                    if (r43 instanceof ei2) {
                        ei2 ei2Var2 = (ei2) r43;
                        boolean[] zArr4 = ei2Var2.e.d;
                        int i11 = ei2Var2.c;
                        a7i.q(zArr4[i11]);
                        zArr4[i11] = false;
                    }
                    ax9VarArr[i10] = 0;
                }
            }
            i10++;
        }
        int i12 = 0;
        while (i12 < r84VarArr2.length) {
            r84 r84Var2 = r84VarArr2[i12];
            if (r84Var2 == null) {
                iArr2 = iArr4;
                i2 = i12;
                i3 = i6;
            } else {
                ?? r12 = ax9VarArr[i12];
                if (r12 == 0) {
                    zArr2[i12] = z;
                    o63 o63Var = this.w[iArr4[i12]];
                    byte b = o63Var.c;
                    if (b == 0) {
                        int i13 = o63Var.f;
                        if (i13 != i) {
                            r29 = z;
                        } else {
                            r29 = i6;
                        }
                        if (r29 != 0) {
                            i8fVar = this.s.a(i13);
                            i4 = z;
                        } else {
                            i4 = i6;
                            i8fVar = null;
                        }
                        tr5 p = vr5.p();
                        int i14 = i6;
                        if (o63Var.g != i) {
                            int i15 = i14;
                            z = z;
                            while (i15 < o63Var.h) {
                                boolean z3 = z;
                                qq4 qq4Var = this.w[o63Var.g + i15].i;
                                if (qq4Var != null) {
                                    p.c(qq4Var);
                                }
                                i15++;
                                z = z3;
                            }
                        }
                        boolean z4 = z;
                        wd9 g = p.g();
                        int i16 = i4 + g.d;
                        int i17 = i12;
                        qq4[] qq4VarArr = new qq4[i16];
                        int[] iArr5 = new int[i16];
                        if (r29 != 0) {
                            qq4VarArr[i14] = i8fVar.d[i14];
                            iArr5[i14] = 5;
                            i5 = z4;
                        } else {
                            i5 = i14;
                        }
                        tr5 p2 = vr5.p();
                        for (int i18 = i14; i18 < g.d; i18++) {
                            qq4 qq4Var2 = (qq4) g.get(i18);
                            qq4VarArr[i5] = qq4Var2;
                            iArr5[i5] = 3;
                            p2.c(qq4Var2);
                            i5++;
                        }
                        wd9 g2 = p2.g();
                        if (this.O.d && r29 != 0) {
                            ql8 ql8Var = this.y;
                            pl8Var = new pl8(ql8Var, ql8Var.a);
                        } else {
                            pl8Var = null;
                        }
                        l63 l63Var = this.O;
                        int i19 = this.P;
                        int[] iArr6 = o63Var.a;
                        long d = l63Var.d(i19);
                        List list = l63Var.b(i19).c;
                        int i20 = i14;
                        while (true) {
                            if (i20 < iArr6.length) {
                                List list2 = ((ia) list.get(iArr6[i20])).c;
                                iArr3 = iArr4;
                                for (int i21 = i14; i21 < list2.size(); i21++) {
                                    v63 c = ((ig9) list2.get(i21)).c();
                                    if (c != null && c.q0(d) != 0) {
                                        j2 = c.a(c.y(j, d));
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
                            l63 l63Var2 = this.O;
                            int i22 = this.P;
                            int[] iArr7 = o63Var.a;
                            List list3 = l63Var2.b(i22).c;
                            tr5 p3 = vr5.p();
                            int length = iArr7.length;
                            for (int i23 = i14; i23 < length; i23++) {
                                p3.d(((ia) list3.get(iArr7[i23])).c);
                            }
                            wd9 g3 = p3.g();
                            for (int i24 = i14; i24 < r84Var2.length(); i24++) {
                                qq4 qq4Var3 = ((ig9) g3.get(r84Var2.j(i24))).a;
                                if (!rj7.a(qq4Var3.t, qq4Var3.l)) {
                                    r13 = z4;
                                    break;
                                }
                            }
                        }
                        r13 = i14;
                        uh2 uh2Var = this.b;
                        ce6 ce6Var = this.n;
                        l63 l63Var3 = this.O;
                        sca scaVar = this.f;
                        int i25 = this.P;
                        int[] iArr8 = o63Var.a;
                        int i26 = o63Var.b;
                        long j4 = this.h;
                        l9f l9fVar = this.c;
                        t73 createDataSource = ((r73) uh2Var.b).createDataSource();
                        if (l9fVar != null) {
                            createDataSource.addTransferListener(l9fVar);
                        }
                        i2 = i17;
                        pl8 pl8Var2 = pl8Var;
                        iArr2 = iArr3;
                        fi2 fi2Var = new fi2(o63Var.b, iArr5, qq4VarArr, new kb3((t41) uh2Var.c, ce6Var, l63Var3, scaVar, i25, iArr8, r84Var2, i26, createDataSource, j4, r29, g2, pl8Var), this, this.r, j, this.d, this.J, this.e, this.I, r13, j3, null);
                        fi2Var.F(this.U);
                        synchronized (this) {
                            this.H.put(fi2Var, pl8Var2);
                        }
                        ax9VarArr[i2] = fi2Var;
                    } else {
                        iArr2 = iArr4;
                        i2 = i12;
                        if (b == 2) {
                            i3 = 0;
                            ax9VarArr[i2] = new n64((o64) this.Q.get(o63Var.d), r84Var2.c().d[0], this.O.d);
                        }
                    }
                    i3 = 0;
                } else {
                    iArr2 = iArr4;
                    i2 = i12;
                    i3 = i6;
                    if (r12 instanceof fi2) {
                        ((fi2) r12).e.i = r84Var2;
                    }
                }
            }
            i6 = i3;
            iArr4 = iArr2;
            i = -1;
            z = true;
            i12 = i2 + 1;
            r84VarArr2 = r84VarArr;
        }
        int[] iArr9 = iArr4;
        ?? r3 = i6;
        while (i6 < r84VarArr.length) {
            if (ax9VarArr[i6] == 0 && r84VarArr[i6] != null) {
                iArr = iArr9;
                o63 o63Var2 = this.w[iArr[i6]];
                if (o63Var2.c != 1) {
                    continue;
                } else {
                    int e2 = e(iArr, i6);
                    if (e2 == -1) {
                        ax9VarArr[i6] = new Object();
                    } else {
                        fi2 fi2Var2 = (fi2) ax9VarArr[e2];
                        int i27 = o63Var2.b;
                        boolean[] zArr5 = fi2Var2.d;
                        yw9[] yw9VarArr = fi2Var2.H;
                        for (int i28 = r3 == true ? 1 : 0; i28 < yw9VarArr.length; i28++) {
                            if (fi2Var2.b[i28] == i27) {
                                a7i.q(!zArr5[i28]);
                                zArr5[i28] = true;
                                yw9VarArr[i28].J(j, true);
                                ax9VarArr[i6] = new ei2(fi2Var2, fi2Var2, yw9VarArr[i28], i28);
                            }
                        }
                        une.a();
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
        int length2 = ax9VarArr.length;
        for (int i29 = r3 == true ? 1 : 0; i29 < length2; i29++) {
            ?? r9 = ax9VarArr[i29];
            if (r9 instanceof fi2) {
                fi2 fi2Var3 = (fi2) r9;
                if (this.S) {
                    fi2Var3.S = true;
                }
                arrayList.add(fi2Var3);
            } else if (r9 instanceof n64) {
                arrayList2.add((n64) r9);
            }
        }
        fi2[] fi2VarArr = new fi2[arrayList.size()];
        this.L = fi2VarArr;
        arrayList.toArray(fi2VarArr);
        n64[] n64VarArr = new n64[arrayList2.size()];
        this.M = n64VarArr;
        arrayList2.toArray(n64VarArr);
        fk7 fk7Var = this.x;
        AbstractList b2 = w2i.b(arrayList, new v41((byte) 4));
        fk7Var.getClass();
        this.N = new qr2(arrayList, b2);
        if (this.R) {
            this.R = r3;
            this.T = j;
            if (!this.S) {
                fi2[] fi2VarArr2 = this.L;
                int length3 = fi2VarArr2.length;
                int i30 = r3 == true ? 1 : 0;
                while (true) {
                    if (i30 >= length3) {
                        break;
                    } else if (fi2VarArr2[i30].B()) {
                        this.V = true;
                        fi2[] fi2VarArr3 = this.L;
                        int length4 = fi2VarArr3.length;
                        for (int i31 = r3 == true ? 1 : 0; i31 < length4; i31++) {
                            fi2VarArr3[i31].T = true;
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
    public final void g() {
        this.S = true;
    }

    @Override
    public final long h() {
        return this.N.h();
    }

    @Override
    public final long i(long r19, defpackage.b3a r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p63.i(long, b3a):long");
    }

    @Override
    public final void k() {
        this.n.c();
    }

    @Override
    public final long l(long j) {
        long j2;
        int i;
        ji0 ji0Var;
        boolean z;
        boolean J;
        int i2;
        boolean z2;
        ji0 ji0Var2;
        fi2[] fi2VarArr = this.L;
        int length = fi2VarArr.length;
        boolean z3 = false;
        int i3 = 0;
        while (i3 < length) {
            fi2 fi2Var = fi2VarArr[i3];
            yw9[] yw9VarArr = fi2Var.H;
            yw9 yw9Var = fi2Var.y;
            f17 f17Var = fi2Var.r;
            ?? r14 = fi2Var.w;
            fi2Var.N = j;
            fi2Var.Q = z3;
            fi2Var.R = z3;
            if (fi2Var.z()) {
                fi2Var.M = j;
                z2 = z3;
                i = i3;
            } else {
                ?? r15 = z3;
                while (true) {
                    if (r15 < r14.size()) {
                        ji0Var = (ji0) r14.get(r15);
                        int i4 = (ji0Var.h > j ? 1 : (ji0Var.h == j ? 0 : -1));
                        i = i3;
                        if (i4 == 0 && ji0Var.w == -9223372036854775807L) {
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
                ji0Var = null;
                if (ji0Var != null) {
                    J = yw9Var.I(ji0Var.e(0));
                } else {
                    long h = fi2Var.h();
                    if (h != Long.MIN_VALUE && j >= h) {
                        z = false;
                    } else {
                        z = true;
                    }
                    J = yw9Var.J(j, z);
                }
                if (J && (ji0Var2 = fi2Var.P) != null) {
                    i2 = 0;
                    if (ji0Var2.e(0) <= yw9Var.v()) {
                        J = false;
                    }
                } else {
                    i2 = 0;
                }
                if (J) {
                    fi2Var.O = fi2Var.D(yw9Var.v(), i2);
                    for (yw9 yw9Var2 : yw9VarArr) {
                        yw9Var2.J(j, true);
                    }
                } else {
                    fi2Var.M = j;
                    fi2Var.V = false;
                    r14.clear();
                    fi2Var.O = 0;
                    if (f17Var.R()) {
                        yw9Var.l();
                        for (yw9 yw9Var3 : yw9VarArr) {
                            yw9Var3.l();
                        }
                        f17Var.o();
                    } else {
                        f17Var.d = null;
                        z2 = false;
                        yw9Var.G(false);
                        for (yw9 yw9Var4 : fi2Var.H) {
                            yw9Var4.G(false);
                        }
                    }
                }
                z2 = false;
            }
            i3 = i + 1;
            z3 = z2;
        }
        n64[] n64VarArr = this.M;
        int length2 = n64VarArr.length;
        for (int i5 = z3; i5 < length2; i5++) {
            n64 n64Var = n64VarArr[i5];
            int b = pjf.b(n64Var.c, j, true);
            n64Var.h = b;
            if (n64Var.d && b == n64Var.c.length) {
                j2 = j;
            } else {
                j2 = -9223372036854775807L;
            }
            n64Var.n = j2;
        }
        return j;
    }

    @Override
    public final void m(long j) {
        fi2[] fi2VarArr;
        for (fi2 fi2Var : this.L) {
            yw9 yw9Var = fi2Var.y;
            if (!fi2Var.z()) {
                int i = yw9Var.q;
                yw9Var.k(j, true);
                int i2 = yw9Var.q;
                if (i2 > i) {
                    long r = yw9Var.r();
                    int i3 = 0;
                    while (true) {
                        yw9[] yw9VarArr = fi2Var.H;
                        if (i3 >= yw9VarArr.length) {
                            break;
                        }
                        yw9VarArr[i3].k(r, fi2Var.d[i3]);
                        i3++;
                    }
                }
                int min = Math.min(fi2Var.D(i2, 0), fi2Var.O);
                if (min > 0) {
                    pjf.d0(0, min, fi2Var.w);
                    fi2Var.O -= min;
                }
            }
        }
    }

    @Override
    public final long o() {
        fi2[] fi2VarArr;
        if (this.V) {
            boolean z = false;
            for (fi2 fi2Var : this.L) {
                fi2Var.getClass();
                try {
                    boolean z2 = fi2Var.R;
                    fi2Var.R = false;
                    z |= z2;
                } catch (Throwable th) {
                    fi2Var.R = false;
                    throw th;
                }
            }
            fi2[] fi2VarArr2 = this.L;
            int length = fi2VarArr2.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    if (fi2VarArr2[i].B()) {
                        break;
                    }
                    i++;
                } else {
                    this.V = false;
                    for (fi2 fi2Var2 : this.L) {
                        fi2Var2.T = false;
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
    public final void q(ox6 ox6Var, long j) {
        this.K = ox6Var;
        ox6Var.p(this);
    }

    @Override
    public final void r(bca bcaVar) {
        this.K.r(this);
    }

    @Override
    public final j8f s() {
        return this.s;
    }

    @Override
    public final boolean u(ie6 ie6Var) {
        return this.N.u(ie6Var);
    }

    @Override
    public final long v() {
        return this.N.v();
    }

    @Override
    public final void w(long j) {
        int i;
        fi2[] fi2VarArr = this.L;
        int length = fi2VarArr.length;
        int i2 = 0;
        while (i2 < length) {
            fi2 fi2Var = fi2VarArr[i2];
            if (!fi2Var.r.R()) {
                long d = this.O.d(this.P);
                yw9 yw9Var = fi2Var.y;
                a7i.q(!fi2Var.r.R());
                if (!fi2Var.z() && d != -9223372036854775807L && !fi2Var.w.isEmpty()) {
                    ji0 x = fi2Var.x();
                    long j2 = x.x;
                    if (j2 == -9223372036854775807L) {
                        j2 = x.n;
                    }
                    if (j2 > d) {
                        long s = yw9Var.s();
                        if (s > d) {
                            yw9Var.m(Math.max(d, yw9Var.t() + 1));
                            yw9[] yw9VarArr = fi2Var.H;
                            int length2 = yw9VarArr.length;
                            int i3 = 0;
                            while (i3 < length2) {
                                yw9 yw9Var2 = yw9VarArr[i3];
                                yw9Var2.m(Math.max(d, yw9Var2.t() + 1));
                                i3++;
                                i2 = i2;
                            }
                            i = i2;
                            fi2Var.h.E(d, fi2Var.a, s);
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
