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
public final class c83 implements gy6, bfa {
    public static final Pattern T = Pattern.compile("CC([1-4])=(.+)");
    public static final Pattern U = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    public final xp F;
    public final pt3 G;
    public fy6 H;
    public at2 K;
    public y73 L;
    public int M;
    public List N;
    public boolean P;
    public long Q;
    public final long R;
    public boolean S;
    public final int a;
    public final aj2 b;
    public final hac c;
    public final st3 d;
    public final fff e;
    public final ofa f;
    public final long h;
    public final cf6 n;
    public final z17 r;
    public final g9c s;
    public final b83[] w;
    public final il7 x;
    public final tm8 y;
    public boolean O = true;
    public lj2[] I = new lj2[0];
    public i74[] J = new i74[0];
    public final IdentityHashMap E = new IdentityHashMap();

    public c83(int i, y73 y73Var, ofa ofaVar, int i2, aj2 aj2Var, hac hacVar, st3 st3Var, pt3 pt3Var, fff fffVar, xp xpVar, long j, cf6 cf6Var, z17 z17Var, il7 il7Var, ghd ghdVar, vm8 vm8Var) {
        String j2;
        int i3;
        int[][] iArr;
        boolean[] zArr;
        mr4[][] mr4VarArr;
        mr4[] mr4VarArr2;
        sg3 i4;
        Integer num;
        aj2 aj2Var2 = aj2Var;
        st3 st3Var2 = st3Var;
        this.a = i;
        this.L = y73Var;
        this.f = ofaVar;
        this.M = i2;
        this.b = aj2Var2;
        this.c = hacVar;
        this.d = st3Var2;
        this.G = pt3Var;
        this.e = fffVar;
        this.F = xpVar;
        this.h = j;
        this.n = cf6Var;
        this.r = z17Var;
        this.x = il7Var;
        boolean z = true;
        this.y = new tm8(y73Var, ghdVar, z17Var);
        int i5 = 0;
        il7Var.getClass();
        ps5 ps5Var = rs5.b;
        yf9 yf9Var = yf9.e;
        this.K = new at2(yf9Var, yf9Var);
        dd8 b = y73Var.b(i2);
        List list = b.d;
        this.N = list;
        List list2 = b.c;
        int size = list2.size();
        HashMap hashMap = new HashMap(k1f.a(size));
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i6 = 0; i6 < size; i6++) {
            hashMap.put(Long.valueOf(((fa) list2.get(i6)).a), Integer.valueOf(i6));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i6));
            arrayList.add(arrayList2);
            sparseArray.put(i6, arrayList2);
        }
        int i7 = 0;
        while (i7 < size) {
            fa faVar = (fa) list2.get(i7);
            List list3 = faVar.e;
            List list4 = faVar.f;
            boolean z2 = z;
            sg3 i8 = i("http://dashif.org/guidelines/trickmode", list3);
            i8 = i8 == null ? i("http://dashif.org/guidelines/trickmode", list4) : i8;
            int intValue = (i8 == null || (num = (Integer) hashMap.get(Long.valueOf(Long.parseLong(i8.b)))) == null || !b(faVar, (fa) list2.get(num.intValue()))) ? i7 : num.intValue();
            if (intValue == i7 && (i4 = i("urn:mpeg:dash:adaptation-set-switching:2016", list4)) != null) {
                String str = i4.b;
                String str2 = wjc.a;
                String[] split = str.split(",", -1);
                int length = split.length;
                for (int i9 = i5; i9 < length; i9++) {
                    Integer num2 = (Integer) hashMap.get(Long.valueOf(Long.parseLong(split[i9])));
                    if (num2 != null && b(faVar, (fa) list2.get(num2.intValue()))) {
                        intValue = Math.min(intValue, num2.intValue());
                    }
                }
            }
            if (intValue != i7) {
                List list5 = (List) sparseArray.get(i7);
                List list6 = (List) sparseArray.get(intValue);
                list6.addAll(list5);
                sparseArray.put(i7, list6);
                arrayList.remove(list5);
            }
            i7++;
            z = z2;
            i5 = 0;
        }
        boolean z3 = z;
        int size2 = arrayList.size();
        int[][] iArr2 = new int[size2];
        for (int i10 = 0; i10 < size2; i10++) {
            int[] e = kye.e((Collection) arrayList.get(i10));
            iArr2[i10] = e;
            Arrays.sort(e);
        }
        boolean[] zArr2 = new boolean[size2];
        mr4[][] mr4VarArr3 = new mr4[size2];
        int i11 = 0;
        int i12 = 0;
        while (i11 < size2) {
            int[] iArr3 = iArr2[i11];
            int length2 = iArr3.length;
            int i13 = 0;
            while (true) {
                if (i13 >= length2) {
                    iArr = iArr2;
                    break;
                }
                List list7 = ((fa) list2.get(iArr3[i13])).c;
                iArr = iArr2;
                for (int i14 = 0; i14 < list7.size(); i14++) {
                    if (!((li9) list7.get(i14)).d.isEmpty()) {
                        zArr2[i11] = z3;
                        i12++;
                        break;
                    }
                }
                i13++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr[i11];
            int length3 = iArr4.length;
            int i15 = 0;
            while (true) {
                if (i15 < length3) {
                    int i16 = iArr4[i15];
                    fa faVar2 = (fa) list2.get(i16);
                    List list8 = ((fa) list2.get(i16)).d;
                    int[] iArr5 = iArr4;
                    int i17 = 0;
                    while (i17 < list8.size()) {
                        sg3 sg3Var = (sg3) list8.get(i17);
                        zArr = zArr2;
                        mr4VarArr = mr4VarArr3;
                        if ("urn:scte:dash:cc:cea-608:2015".equals(sg3Var.a)) {
                            lr4 lr4Var = new lr4();
                            lr4Var.s = uk7.n("application/cea-608");
                            lr4Var.a = wx6.q(new StringBuilder(), faVar2.a, ":cea608");
                            mr4VarArr2 = u(sg3Var, T, new mr4(lr4Var));
                            break;
                        } else if ("urn:scte:dash:cc:cea-708:2015".equals(sg3Var.a)) {
                            lr4 lr4Var2 = new lr4();
                            lr4Var2.s = uk7.n("application/cea-708");
                            lr4Var2.a = wx6.q(new StringBuilder(), faVar2.a, ":cea708");
                            mr4VarArr2 = u(sg3Var, U, new mr4(lr4Var2));
                            break;
                        } else {
                            i17++;
                            mr4VarArr3 = mr4VarArr;
                            zArr2 = zArr;
                        }
                    }
                    i15++;
                    iArr4 = iArr5;
                } else {
                    zArr = zArr2;
                    mr4VarArr = mr4VarArr3;
                    mr4VarArr2 = new mr4[0];
                    break;
                }
            }
            mr4VarArr[i11] = mr4VarArr2;
            i12 += mr4VarArr2.length;
            i11++;
            mr4VarArr3 = mr4VarArr;
            iArr2 = iArr;
            zArr2 = zArr;
        }
        int[][] iArr6 = iArr2;
        boolean[] zArr3 = zArr2;
        mr4[][] mr4VarArr4 = mr4VarArr3;
        int size3 = list.size() + i12 + size2;
        f9c[] f9cVarArr = new f9c[size3];
        b83[] b83VarArr = new b83[size3];
        int i18 = 0;
        int i19 = 0;
        while (i19 < size2) {
            int[] iArr7 = iArr6[i19];
            ArrayList arrayList3 = new ArrayList();
            for (int i20 : iArr7) {
                arrayList3.addAll(((fa) list2.get(i20)).c);
            }
            int size4 = arrayList3.size();
            mr4[] mr4VarArr5 = new mr4[size4];
            int i21 = 0;
            while (i21 < size4) {
                int i22 = size2;
                mr4 mr4Var = ((li9) arrayList3.get(i21)).a;
                int i23 = i18;
                lr4 a = mr4Var.a();
                a.W = st3Var2.x(mr4Var);
                mr4VarArr5[i21] = new mr4(a);
                i21++;
                size2 = i22;
                i18 = i23;
            }
            int i24 = size2;
            int i25 = i18;
            fa faVar3 = (fa) list2.get(iArr7[0]);
            long j3 = faVar3.a;
            if (j3 != -1) {
                j2 = Long.toString(j3);
            } else {
                j2 = io9.j(i19, "unset:");
            }
            int i26 = i25 + 1;
            if (zArr3[i19]) {
                i3 = i25 + 2;
            } else {
                i3 = i26;
                i26 = -1;
            }
            int i27 = mr4VarArr4[i19].length != 0 ? i3 : -1;
            p(aj2Var2, mr4VarArr5);
            List list9 = list2;
            f9cVarArr[i25] = new f9c(j2, mr4VarArr5);
            int i28 = i25;
            b83VarArr[i28] = new b83(faVar3.b, 0, iArr7, i25, i26, i27, mr4VarArr4[i19].length, -1, null);
            int i29 = -1;
            if (i26 != -1) {
                String p = tg4.p(j2, ":emsg");
                lr4 lr4Var3 = new lr4();
                lr4Var3.a = p;
                lr4Var3.s = uk7.n("application/x-emsg");
                lr4Var3.m = j2;
                mr4[] mr4VarArr6 = new mr4[z3];
                mr4VarArr6[0] = new mr4(lr4Var3);
                f9cVarArr[i26] = new f9c(p, mr4VarArr6);
                b83 b83Var = new b83(5, 1, iArr7, i28, -1, -1, -1, -1, null);
                i28 = i28;
                b83VarArr[i26] = b83Var;
                i29 = -1;
            }
            if (i27 != i29) {
                mr4[] mr4VarArr7 = mr4VarArr4[i19];
                p(aj2Var2, mr4VarArr7);
                int i30 = 0;
                while (i30 < mr4VarArr7.length) {
                    mr4 mr4Var2 = mr4VarArr7[i30];
                    mr4[] mr4VarArr8 = mr4VarArr4[i19];
                    lr4 a2 = mr4Var2.a();
                    a2.m = j2;
                    int i31 = i28;
                    mr4VarArr8[i30] = new mr4(a2);
                    b83VarArr[i27] = new b83(3, 1, iArr7, i31, -1, -1, -1, -1, mr4Var2);
                    f9cVarArr[i27] = new f9c(j2 + ":cc:" + i30, mr4VarArr4[i19][i30]);
                    i27++;
                    i30++;
                    i28 = i31;
                }
                i3 += mr4VarArr7.length;
            }
            i18 = i3;
            i19++;
            size2 = i24;
            aj2Var2 = aj2Var;
            st3Var2 = st3Var;
            list2 = list9;
            z3 = true;
        }
        int i32 = 0;
        while (i32 < list.size()) {
            j74 j74Var = (j74) list.get(i32);
            lr4 lr4Var4 = new lr4();
            lr4Var4.a = j74Var.a();
            lr4Var4.s = uk7.n("application/x-emsg");
            f9cVarArr[i18] = new f9c(j74Var.a() + ":" + i32, new mr4(lr4Var4));
            b83VarArr[i18] = new b83(5, 2, new int[0], -1, -1, -1, -1, i32, null);
            i32++;
            i18++;
        }
        Pair create = Pair.create(new g9c(f9cVarArr), b83VarArr);
        this.s = (g9c) create.first;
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
                mr4 mr4Var = ((li9) list.get(0)).a;
                mr4 mr4Var2 = ((li9) list2.get(0)).a;
                int i3 = mr4Var.f & (-16385);
                int i4 = mr4Var2.f & (-16385);
                if (Objects.equals(mr4Var.d, mr4Var2.d) && i3 == i4) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public static sg3 i(String str, List list) {
        for (int i = 0; i < list.size(); i++) {
            sg3 sg3Var = (sg3) list.get(i);
            if (str.equals(sg3Var.a)) {
                return sg3Var;
            }
        }
        return null;
    }

    public static void p(aj2 aj2Var, mr4[] mr4VarArr) {
        String str;
        for (int i = 0; i < mr4VarArr.length; i++) {
            mr4 mr4Var = mr4VarArr[i];
            m41 m41Var = (m41) aj2Var.c;
            if (m41Var.b && ((arf) m41Var.c).i(mr4Var)) {
                lr4 a = mr4Var.a();
                String str2 = mr4Var.l;
                a.s = uk7.n("application/x-media3-cues");
                a.T = ((arf) m41Var.c).I(mr4Var);
                StringBuilder sb = new StringBuilder();
                sb.append(mr4Var.t);
                if (str2 != null) {
                    str = " ".concat(str2);
                } else {
                    str = "";
                }
                sb.append(str);
                a.k = sb.toString();
                a.x = Long.MAX_VALUE;
                mr4Var = new mr4(a);
            }
            mr4VarArr[i] = mr4Var;
        }
    }

    public static mr4[] u(sg3 sg3Var, Pattern pattern, mr4 mr4Var) {
        String str = sg3Var.b;
        if (str == null) {
            return new mr4[]{mr4Var};
        }
        String str2 = wjc.a;
        String[] split = str.split(";", -1);
        mr4[] mr4VarArr = new mr4[split.length];
        for (int i = 0; i < split.length; i++) {
            Matcher matcher = pattern.matcher(split[i]);
            if (!matcher.matches()) {
                return new mr4[]{mr4Var};
            }
            int parseInt = Integer.parseInt(matcher.group(1));
            lr4 a = mr4Var.a();
            a.a = mr4Var.a + ":" + parseInt;
            a.S = parseInt;
            a.d = matcher.group(2);
            mr4VarArr[i] = new mr4(a);
        }
        return mr4VarArr;
    }

    @Override
    public final long c(defpackage.f94[] r37, boolean[] r38, defpackage.rz9[] r39, boolean[] r40, long r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c83.c(f94[], boolean[], rz9[], boolean[], long):long");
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
    public final void g(cfa cfaVar) {
        this.H.g(this);
    }

    @Override
    public final long h(long r19, defpackage.t5a r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c83.h(long, t5a):long");
    }

    @Override
    public final void j() {
        this.n.g();
    }

    @Override
    public final long k(long j) {
        long j2;
        int i;
        oh0 oh0Var;
        boolean z;
        boolean J;
        int i2;
        boolean z2;
        oh0 oh0Var2;
        lj2[] lj2VarArr = this.I;
        int length = lj2VarArr.length;
        boolean z3 = false;
        int i3 = 0;
        while (i3 < length) {
            lj2 lj2Var = lj2VarArr[i3];
            pz9[] pz9VarArr = lj2Var.E;
            pz9 pz9Var = lj2Var.y;
            z17 z17Var = lj2Var.r;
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
                        oh0Var = (oh0) r14.get(r15);
                        int i4 = (oh0Var.h > j ? 1 : (oh0Var.h == j ? 0 : -1));
                        i = i3;
                        if (i4 == 0 && oh0Var.w == -9223372036854775807L) {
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
                oh0Var = null;
                if (oh0Var != null) {
                    J = pz9Var.I(oh0Var.d(0));
                } else {
                    long e = lj2Var.e();
                    if (e != Long.MIN_VALUE && j >= e) {
                        z = false;
                    } else {
                        z = true;
                    }
                    J = pz9Var.J(j, z);
                }
                if (J && (oh0Var2 = lj2Var.M) != null) {
                    i2 = 0;
                    if (oh0Var2.d(0) <= pz9Var.v()) {
                        J = false;
                    }
                } else {
                    i2 = 0;
                }
                if (J) {
                    lj2Var.L = lj2Var.B(pz9Var.v(), i2);
                    for (pz9 pz9Var2 : pz9VarArr) {
                        pz9Var2.J(j, true);
                    }
                } else {
                    lj2Var.J = j;
                    lj2Var.S = false;
                    r14.clear();
                    lj2Var.L = 0;
                    if (z17Var.Z()) {
                        pz9Var.l();
                        for (pz9 pz9Var3 : pz9VarArr) {
                            pz9Var3.l();
                        }
                        z17Var.w();
                    } else {
                        z17Var.d = null;
                        z2 = false;
                        pz9Var.G(false);
                        for (pz9 pz9Var4 : lj2Var.E) {
                            pz9Var4.G(false);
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
            int b = wjc.b(i74Var.c, j, true);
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
            pz9 pz9Var = lj2Var.y;
            if (!lj2Var.y()) {
                int i = pz9Var.q;
                pz9Var.k(j, true);
                int i2 = pz9Var.q;
                if (i2 > i) {
                    long r = pz9Var.r();
                    int i3 = 0;
                    while (true) {
                        pz9[] pz9VarArr = lj2Var.E;
                        if (i3 >= pz9VarArr.length) {
                            break;
                        }
                        pz9VarArr[i3].k(r, lj2Var.d[i3]);
                        i3++;
                    }
                }
                int min = Math.min(lj2Var.B(i2, 0), lj2Var.L);
                if (min > 0) {
                    wjc.Y(0, min, lj2Var.w);
                    lj2Var.L -= min;
                }
            }
        }
    }

    public final int m(int[] iArr, int i) {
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
    public final void o(fy6 fy6Var, long j) {
        this.H = fy6Var;
        fy6Var.a(this);
    }

    @Override
    public final g9c q() {
        return this.s;
    }

    @Override
    public final boolean r(if6 if6Var) {
        return this.K.r(if6Var);
    }

    @Override
    public final long s() {
        return this.K.s();
    }

    @Override
    public final void t(long j) {
        int i;
        lj2[] lj2VarArr = this.I;
        int length = lj2VarArr.length;
        int i2 = 0;
        while (i2 < length) {
            lj2 lj2Var = lj2VarArr[i2];
            if (!lj2Var.r.Z()) {
                long d = this.L.d(this.M);
                pz9 pz9Var = lj2Var.y;
                q4f.p(!lj2Var.r.Z());
                if (!lj2Var.y() && d != -9223372036854775807L && !lj2Var.w.isEmpty()) {
                    oh0 w = lj2Var.w();
                    long j2 = w.x;
                    if (j2 == -9223372036854775807L) {
                        j2 = w.n;
                    }
                    if (j2 > d) {
                        long s = pz9Var.s();
                        if (s > d) {
                            pz9Var.m(Math.max(d, pz9Var.t() + 1));
                            pz9[] pz9VarArr = lj2Var.E;
                            int length2 = pz9VarArr.length;
                            int i3 = 0;
                            while (i3 < length2) {
                                pz9 pz9Var2 = pz9VarArr[i3];
                                pz9Var2.m(Math.max(d, pz9Var2.t() + 1));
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
        this.K.t(j);
    }
}
