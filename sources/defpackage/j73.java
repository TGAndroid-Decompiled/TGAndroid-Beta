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
public final class j73 implements bx6, bda {
    public static final Pattern T = Pattern.compile("CC([1-4])=(.+)");
    public static final Pattern U = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    public final jp F;
    public final ts3 G;
    public ax6 H;
    public hs2 K;
    public f73 L;
    public int M;
    public List N;
    public boolean P;
    public long Q;
    public final long R;
    public boolean S;
    public final int a;
    public final ni2 b;
    public final v7c c;
    public final ws3 d;
    public final ncf e;
    public final oda f;
    public final long h;
    public final wd6 n;
    public final u07 r;
    public final u6c s;
    public final i73[] w;
    public final ck7 x;
    public final sk8 y;
    public boolean O = true;
    public yi2[] I = new yi2[0];
    public n64[] J = new n64[0];
    public final IdentityHashMap E = new IdentityHashMap();

    public j73(int i, f73 f73Var, oda odaVar, int i2, ni2 ni2Var, v7c v7cVar, ws3 ws3Var, ts3 ts3Var, ncf ncfVar, jp jpVar, long j, wd6 wd6Var, u07 u07Var, ck7 ck7Var, oed oedVar, uk8 uk8Var) {
        String j2;
        int i3;
        int[][] iArr;
        boolean[] zArr;
        jq4[][] jq4VarArr;
        jq4[] jq4VarArr2;
        zf3 g;
        Integer num;
        ni2 ni2Var2 = ni2Var;
        ws3 ws3Var2 = ws3Var;
        this.a = i;
        this.L = f73Var;
        this.f = odaVar;
        this.M = i2;
        this.b = ni2Var2;
        this.c = v7cVar;
        this.d = ws3Var2;
        this.G = ts3Var;
        this.e = ncfVar;
        this.F = jpVar;
        this.h = j;
        this.n = wd6Var;
        this.r = u07Var;
        this.x = ck7Var;
        boolean z = true;
        this.y = new sk8(f73Var, oedVar, u07Var);
        int i4 = 0;
        ck7Var.getClass();
        mr5 mr5Var = or5.b;
        zd9 zd9Var = zd9.e;
        this.K = new hs2(zd9Var, zd9Var);
        bb8 b = f73Var.b(i2);
        List list = b.d;
        this.N = list;
        List list2 = b.c;
        int size = list2.size();
        HashMap hashMap = new HashMap(sye.a(size));
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i5 = 0; i5 < size; i5++) {
            hashMap.put(Long.valueOf(((ea) list2.get(i5)).a), Integer.valueOf(i5));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i5));
            arrayList.add(arrayList2);
            sparseArray.put(i5, arrayList2);
        }
        int i6 = 0;
        while (i6 < size) {
            ea eaVar = (ea) list2.get(i6);
            List list3 = eaVar.e;
            List list4 = eaVar.f;
            boolean z2 = z;
            zf3 g2 = g("http://dashif.org/guidelines/trickmode", list3);
            g2 = g2 == null ? g("http://dashif.org/guidelines/trickmode", list4) : g2;
            int intValue = (g2 == null || (num = (Integer) hashMap.get(Long.valueOf(Long.parseLong(g2.b)))) == null || !b(eaVar, (ea) list2.get(num.intValue()))) ? i6 : num.intValue();
            if (intValue == i6 && (g = g("urn:mpeg:dash:adaptation-set-switching:2016", list4)) != null) {
                String str = g.b;
                String str2 = ghc.a;
                String[] split = str.split(",", -1);
                int length = split.length;
                for (int i7 = i4; i7 < length; i7++) {
                    Integer num2 = (Integer) hashMap.get(Long.valueOf(Long.parseLong(split[i7])));
                    if (num2 != null && b(eaVar, (ea) list2.get(num2.intValue()))) {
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
            int[] e = sve.e((Collection) arrayList.get(i8));
            iArr2[i8] = e;
            Arrays.sort(e);
        }
        boolean[] zArr2 = new boolean[size2];
        jq4[][] jq4VarArr3 = new jq4[size2];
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
                List list7 = ((ea) list2.get(iArr3[i11])).c;
                iArr = iArr2;
                for (int i12 = 0; i12 < list7.size(); i12++) {
                    if (!((mg9) list7.get(i12)).d.isEmpty()) {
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
                    ea eaVar2 = (ea) list2.get(i14);
                    List list8 = ((ea) list2.get(i14)).d;
                    int[] iArr5 = iArr4;
                    int i15 = 0;
                    while (i15 < list8.size()) {
                        zf3 zf3Var = (zf3) list8.get(i15);
                        zArr = zArr2;
                        jq4VarArr = jq4VarArr3;
                        if ("urn:scte:dash:cc:cea-608:2015".equals(zf3Var.a)) {
                            iq4 iq4Var = new iq4();
                            iq4Var.s = oj7.n("application/cea-608");
                            iq4Var.a = rw6.q(new StringBuilder(), eaVar2.a, ":cea608");
                            jq4VarArr2 = p(zf3Var, T, new jq4(iq4Var));
                            break;
                        } else if ("urn:scte:dash:cc:cea-708:2015".equals(zf3Var.a)) {
                            iq4 iq4Var2 = new iq4();
                            iq4Var2.s = oj7.n("application/cea-708");
                            iq4Var2.a = rw6.q(new StringBuilder(), eaVar2.a, ":cea708");
                            jq4VarArr2 = p(zf3Var, U, new jq4(iq4Var2));
                            break;
                        } else {
                            i15++;
                            jq4VarArr3 = jq4VarArr;
                            zArr2 = zArr;
                        }
                    }
                    i13++;
                    iArr4 = iArr5;
                } else {
                    zArr = zArr2;
                    jq4VarArr = jq4VarArr3;
                    jq4VarArr2 = new jq4[0];
                    break;
                }
            }
            jq4VarArr[i9] = jq4VarArr2;
            i10 += jq4VarArr2.length;
            i9++;
            jq4VarArr3 = jq4VarArr;
            iArr2 = iArr;
            zArr2 = zArr;
        }
        int[][] iArr6 = iArr2;
        boolean[] zArr3 = zArr2;
        jq4[][] jq4VarArr4 = jq4VarArr3;
        int size3 = list.size() + i10 + size2;
        t6c[] t6cVarArr = new t6c[size3];
        i73[] i73VarArr = new i73[size3];
        int i16 = 0;
        int i17 = 0;
        while (i17 < size2) {
            int[] iArr7 = iArr6[i17];
            ArrayList arrayList3 = new ArrayList();
            for (int i18 : iArr7) {
                arrayList3.addAll(((ea) list2.get(i18)).c);
            }
            int size4 = arrayList3.size();
            jq4[] jq4VarArr5 = new jq4[size4];
            int i19 = 0;
            while (i19 < size4) {
                int i20 = size2;
                jq4 jq4Var = ((mg9) arrayList3.get(i19)).a;
                int i21 = i16;
                iq4 a = jq4Var.a();
                a.W = ws3Var2.x(jq4Var);
                jq4VarArr5[i19] = new jq4(a);
                i19++;
                size2 = i20;
                i16 = i21;
            }
            int i22 = size2;
            int i23 = i16;
            ea eaVar3 = (ea) list2.get(iArr7[0]);
            long j3 = eaVar3.a;
            if (j3 != -1) {
                j2 = Long.toString(j3);
            } else {
                j2 = jm9.j(i17, "unset:");
            }
            int i24 = i23 + 1;
            if (zArr3[i17]) {
                i3 = i23 + 2;
            } else {
                i3 = i24;
                i24 = -1;
            }
            int i25 = jq4VarArr4[i17].length != 0 ? i3 : -1;
            m(ni2Var2, jq4VarArr5);
            List list9 = list2;
            t6cVarArr[i23] = new t6c(j2, jq4VarArr5);
            int i26 = i23;
            i73VarArr[i26] = new i73(eaVar3.b, 0, iArr7, i23, i24, i25, jq4VarArr4[i17].length, -1, null);
            int i27 = -1;
            if (i24 != -1) {
                String p = nf4.p(j2, ":emsg");
                iq4 iq4Var3 = new iq4();
                iq4Var3.a = p;
                iq4Var3.s = oj7.n("application/x-emsg");
                iq4Var3.m = j2;
                jq4[] jq4VarArr6 = new jq4[z3];
                jq4VarArr6[0] = new jq4(iq4Var3);
                t6cVarArr[i24] = new t6c(p, jq4VarArr6);
                i73 i73Var = new i73(5, 1, iArr7, i26, -1, -1, -1, -1, null);
                i26 = i26;
                i73VarArr[i24] = i73Var;
                i27 = -1;
            }
            if (i25 != i27) {
                jq4[] jq4VarArr7 = jq4VarArr4[i17];
                m(ni2Var2, jq4VarArr7);
                int i28 = 0;
                while (i28 < jq4VarArr7.length) {
                    jq4 jq4Var2 = jq4VarArr7[i28];
                    jq4[] jq4VarArr8 = jq4VarArr4[i17];
                    iq4 a2 = jq4Var2.a();
                    a2.m = j2;
                    int i29 = i26;
                    jq4VarArr8[i28] = new jq4(a2);
                    i73VarArr[i25] = new i73(3, 1, iArr7, i29, -1, -1, -1, -1, jq4Var2);
                    t6cVarArr[i25] = new t6c(j2 + ":cc:" + i28, jq4VarArr4[i17][i28]);
                    i25++;
                    i28++;
                    i26 = i29;
                }
                i3 += jq4VarArr7.length;
            }
            i16 = i3;
            i17++;
            size2 = i22;
            ni2Var2 = ni2Var;
            ws3Var2 = ws3Var;
            list2 = list9;
            z3 = true;
        }
        int i30 = 0;
        while (i30 < list.size()) {
            o64 o64Var = (o64) list.get(i30);
            iq4 iq4Var4 = new iq4();
            iq4Var4.a = o64Var.a();
            iq4Var4.s = oj7.n("application/x-emsg");
            t6cVarArr[i16] = new t6c(o64Var.a() + ":" + i30, new jq4(iq4Var4));
            i73VarArr[i16] = new i73(5, 2, new int[0], -1, -1, -1, -1, i30, null);
            i30++;
            i16++;
        }
        Pair create = Pair.create(new u6c(t6cVarArr), i73VarArr);
        this.s = (u6c) create.first;
        this.w = (i73[]) create.second;
        this.R = Long.MIN_VALUE;
    }

    public static boolean b(ea eaVar, ea eaVar2) {
        int i = eaVar.b;
        List list = eaVar.c;
        int i2 = eaVar2.b;
        List list2 = eaVar2.c;
        if (i == i2) {
            if (!list.isEmpty() && !list2.isEmpty()) {
                jq4 jq4Var = ((mg9) list.get(0)).a;
                jq4 jq4Var2 = ((mg9) list2.get(0)).a;
                int i3 = jq4Var.f & (-16385);
                int i4 = jq4Var2.f & (-16385);
                if (Objects.equals(jq4Var.d, jq4Var2.d) && i3 == i4) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public static zf3 g(String str, List list) {
        for (int i = 0; i < list.size(); i++) {
            zf3 zf3Var = (zf3) list.get(i);
            if (str.equals(zf3Var.a)) {
                return zf3Var;
            }
        }
        return null;
    }

    public static void m(ni2 ni2Var, jq4[] jq4VarArr) {
        String str;
        for (int i = 0; i < jq4VarArr.length; i++) {
            jq4 jq4Var = jq4VarArr[i];
            z31 z31Var = (z31) ni2Var.c;
            if (z31Var.b && ((iof) z31Var.c).i(jq4Var)) {
                iq4 a = jq4Var.a();
                String str2 = jq4Var.l;
                a.s = oj7.n("application/x-media3-cues");
                a.T = ((iof) z31Var.c).B(jq4Var);
                StringBuilder sb = new StringBuilder();
                sb.append(jq4Var.t);
                if (str2 != null) {
                    str = " ".concat(str2);
                } else {
                    str = "";
                }
                sb.append(str);
                a.k = sb.toString();
                a.x = Long.MAX_VALUE;
                jq4Var = new jq4(a);
            }
            jq4VarArr[i] = jq4Var;
        }
    }

    public static jq4[] p(zf3 zf3Var, Pattern pattern, jq4 jq4Var) {
        String str = zf3Var.b;
        if (str == null) {
            return new jq4[]{jq4Var};
        }
        String str2 = ghc.a;
        String[] split = str.split(";", -1);
        jq4[] jq4VarArr = new jq4[split.length];
        for (int i = 0; i < split.length; i++) {
            Matcher matcher = pattern.matcher(split[i]);
            if (!matcher.matches()) {
                return new jq4[]{jq4Var};
            }
            int parseInt = Integer.parseInt(matcher.group(1));
            iq4 a = jq4Var.a();
            a.a = jq4Var.a + ":" + parseInt;
            a.S = parseInt;
            a.d = matcher.group(2);
            jq4VarArr[i] = new jq4(a);
        }
        return jq4VarArr;
    }

    @Override
    public final long c(defpackage.k84[] r37, boolean[] r38, defpackage.qx9[] r39, boolean[] r40, long r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j73.c(k84[], boolean[], qx9[], boolean[], long):long");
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
    public final long h(long r19, defpackage.r3a r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j73.h(long, r3a):long");
    }

    public final int i(int[] iArr, int i) {
        int i2 = iArr[i];
        if (i2 != -1) {
            i73[] i73VarArr = this.w;
            int i3 = i73VarArr[i2].e;
            for (int i4 = 0; i4 < iArr.length; i4++) {
                int i5 = iArr[i4];
                if (i5 == i3 && i73VarArr[i5].c == 0) {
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
        ah0 ah0Var;
        boolean z;
        boolean J;
        int i2;
        boolean z2;
        ah0 ah0Var2;
        yi2[] yi2VarArr = this.I;
        int length = yi2VarArr.length;
        boolean z3 = false;
        int i3 = 0;
        while (i3 < length) {
            yi2 yi2Var = yi2VarArr[i3];
            ox9[] ox9VarArr = yi2Var.E;
            ox9 ox9Var = yi2Var.y;
            u07 u07Var = yi2Var.r;
            ?? r14 = yi2Var.w;
            yi2Var.K = j;
            yi2Var.N = z3;
            yi2Var.O = z3;
            if (yi2Var.y()) {
                yi2Var.J = j;
                z2 = z3;
                i = i3;
            } else {
                ?? r15 = z3;
                while (true) {
                    if (r15 < r14.size()) {
                        ah0Var = (ah0) r14.get(r15);
                        int i4 = (ah0Var.h > j ? 1 : (ah0Var.h == j ? 0 : -1));
                        i = i3;
                        if (i4 == 0 && ah0Var.w == -9223372036854775807L) {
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
                ah0Var = null;
                if (ah0Var != null) {
                    J = ox9Var.I(ah0Var.d(0));
                } else {
                    long e = yi2Var.e();
                    if (e != Long.MIN_VALUE && j >= e) {
                        z = false;
                    } else {
                        z = true;
                    }
                    J = ox9Var.J(j, z);
                }
                if (J && (ah0Var2 = yi2Var.M) != null) {
                    i2 = 0;
                    if (ah0Var2.d(0) <= ox9Var.v()) {
                        J = false;
                    }
                } else {
                    i2 = 0;
                }
                if (J) {
                    yi2Var.L = yi2Var.B(ox9Var.v(), i2);
                    for (ox9 ox9Var2 : ox9VarArr) {
                        ox9Var2.J(j, true);
                    }
                } else {
                    yi2Var.J = j;
                    yi2Var.S = false;
                    r14.clear();
                    yi2Var.L = 0;
                    if (u07Var.Z()) {
                        ox9Var.l();
                        for (ox9 ox9Var3 : ox9VarArr) {
                            ox9Var3.l();
                        }
                        u07Var.w();
                    } else {
                        u07Var.d = null;
                        z2 = false;
                        ox9Var.G(false);
                        for (ox9 ox9Var4 : yi2Var.E) {
                            ox9Var4.G(false);
                        }
                    }
                }
                z2 = false;
            }
            i3 = i + 1;
            z3 = z2;
        }
        n64[] n64VarArr = this.J;
        int length2 = n64VarArr.length;
        for (int i5 = z3; i5 < length2; i5++) {
            n64 n64Var = n64VarArr[i5];
            int b = ghc.b(n64Var.c, j, true);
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
    public final void l(long j) {
        yi2[] yi2VarArr;
        for (yi2 yi2Var : this.I) {
            ox9 ox9Var = yi2Var.y;
            if (!yi2Var.y()) {
                int i = ox9Var.q;
                ox9Var.k(j, true);
                int i2 = ox9Var.q;
                if (i2 > i) {
                    long r = ox9Var.r();
                    int i3 = 0;
                    while (true) {
                        ox9[] ox9VarArr = yi2Var.E;
                        if (i3 >= ox9VarArr.length) {
                            break;
                        }
                        ox9VarArr[i3].k(r, yi2Var.d[i3]);
                        i3++;
                    }
                }
                int min = Math.min(yi2Var.B(i2, 0), yi2Var.L);
                if (min > 0) {
                    ghc.Y(0, min, yi2Var.w);
                    yi2Var.L -= min;
                }
            }
        }
    }

    @Override
    public final long n() {
        yi2[] yi2VarArr;
        if (this.S) {
            boolean z = false;
            for (yi2 yi2Var : this.I) {
                yi2Var.getClass();
                try {
                    boolean z2 = yi2Var.O;
                    yi2Var.O = false;
                    z |= z2;
                } catch (Throwable th) {
                    yi2Var.O = false;
                    throw th;
                }
            }
            yi2[] yi2VarArr2 = this.I;
            int length = yi2VarArr2.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    if (yi2VarArr2[i].z()) {
                        break;
                    }
                    i++;
                } else {
                    this.S = false;
                    for (yi2 yi2Var2 : this.I) {
                        yi2Var2.Q = false;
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
    public final void o(ax6 ax6Var, long j) {
        this.H = ax6Var;
        ax6Var.a(this);
    }

    @Override
    public final u6c q() {
        return this.s;
    }

    @Override
    public final boolean r(ce6 ce6Var) {
        return this.K.r(ce6Var);
    }

    @Override
    public final long s() {
        return this.K.s();
    }

    @Override
    public final void t(long j) {
        int i;
        yi2[] yi2VarArr = this.I;
        int length = yi2VarArr.length;
        int i2 = 0;
        while (i2 < length) {
            yi2 yi2Var = yi2VarArr[i2];
            if (!yi2Var.r.Z()) {
                long d = this.L.d(this.M);
                ox9 ox9Var = yi2Var.y;
                u1f.p(!yi2Var.r.Z());
                if (!yi2Var.y() && d != -9223372036854775807L && !yi2Var.w.isEmpty()) {
                    ah0 v = yi2Var.v();
                    long j2 = v.x;
                    if (j2 == -9223372036854775807L) {
                        j2 = v.n;
                    }
                    if (j2 > d) {
                        long s = ox9Var.s();
                        if (s > d) {
                            ox9Var.m(Math.max(d, ox9Var.t() + 1));
                            ox9[] ox9VarArr = yi2Var.E;
                            int length2 = ox9VarArr.length;
                            int i3 = 0;
                            while (i3 < length2) {
                                ox9 ox9Var2 = ox9VarArr[i3];
                                ox9Var2.m(Math.max(d, ox9Var2.t() + 1));
                                i3++;
                                i2 = i2;
                            }
                            i = i2;
                            yi2Var.h.B(d, yi2Var.a, s);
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

    @Override
    public final void z(cda cdaVar) {
        this.H.z(this);
    }
}
