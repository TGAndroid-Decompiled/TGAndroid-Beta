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
public final class t83 implements h17, gja {
    public static final Pattern T = Pattern.compile("CC([1-4])=(.+)");
    public static final Pattern U = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    public final kq F;
    public final nu3 G;
    public g17 H;
    public st2 K;
    public p83 L;
    public int M;
    public List N;
    public boolean P;
    public long Q;
    public final long R;
    public boolean S;
    public final int a;
    public final a57 b;
    public final ufc c;
    public final qu3 d;
    public final llf e;
    public final yja f;
    public final long h;
    public final yh6 n;
    public final ue3 r;
    public final tec s;
    public final s83[] w;
    public final mo7 x;
    public final tq8 y;
    public boolean O = true;
    public gk2[] I = new gk2[0];
    public d84[] J = new d84[0];
    public final IdentityHashMap E = new IdentityHashMap();

    public t83(int i, p83 p83Var, yja yjaVar, int i2, a57 a57Var, ufc ufcVar, qu3 qu3Var, nu3 nu3Var, llf llfVar, kq kqVar, long j, yh6 yh6Var, ue3 ue3Var, mo7 mo7Var, d65 d65Var, vq8 vq8Var) {
        String k;
        int i3;
        int[][] iArr;
        boolean[] zArr;
        is4[][] is4VarArr;
        is4[] is4VarArr2;
        lh3 d;
        Integer num;
        a57 a57Var2 = a57Var;
        qu3 qu3Var2 = qu3Var;
        this.a = i;
        this.L = p83Var;
        this.f = yjaVar;
        this.M = i2;
        this.b = a57Var2;
        this.c = ufcVar;
        this.d = qu3Var2;
        this.G = nu3Var;
        this.e = llfVar;
        this.F = kqVar;
        this.h = j;
        this.n = yh6Var;
        this.r = ue3Var;
        this.x = mo7Var;
        boolean z = true;
        this.y = new tq8(p83Var, d65Var, ue3Var);
        int i4 = 0;
        mo7Var.getClass();
        jv5 jv5Var = lv5.b;
        gk9 gk9Var = gk9.e;
        this.K = new st2(gk9Var, gk9Var);
        ch8 b = p83Var.b(i2);
        List list = b.d;
        this.N = list;
        List list2 = b.c;
        int size = list2.size();
        HashMap hashMap = new HashMap(p7f.a(size));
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
            lh3 d2 = d("http://dashif.org/guidelines/trickmode", list3);
            d2 = d2 == null ? d("http://dashif.org/guidelines/trickmode", list4) : d2;
            int intValue = (d2 == null || (num = (Integer) hashMap.get(Long.valueOf(Long.parseLong(d2.b)))) == null || !b(iaVar, (ia) list2.get(num.intValue()))) ? i6 : num.intValue();
            if (intValue == i6 && (d = d("urn:mpeg:dash:adaptation-set-switching:2016", list4)) != null) {
                String str = d.b;
                String str2 = spc.a;
                String[] split = str.split(",", -1);
                int length = split.length;
                for (int i7 = i4; i7 < length; i7++) {
                    Integer num2 = (Integer) hashMap.get(Long.valueOf(Long.parseLong(split[i7])));
                    if (num2 != null && b(iaVar, (ia) list2.get(num2.intValue()))) {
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
            int[] e = p4f.e((Collection) arrayList.get(i8));
            iArr2[i8] = e;
            Arrays.sort(e);
        }
        boolean[] zArr2 = new boolean[size2];
        is4[][] is4VarArr3 = new is4[size2];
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
                    if (!((tm9) list7.get(i12)).d.isEmpty()) {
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
                        lh3 lh3Var = (lh3) list8.get(i15);
                        zArr = zArr2;
                        is4VarArr = is4VarArr3;
                        if ("urn:scte:dash:cc:cea-608:2015".equals(lh3Var.a)) {
                            hs4 hs4Var = new hs4();
                            hs4Var.s = yn7.n("application/cea-608");
                            hs4Var.a = j47.p(new StringBuilder(), iaVar2.a, ":cea608");
                            is4VarArr2 = o(lh3Var, T, new is4(hs4Var));
                            break;
                        } else if ("urn:scte:dash:cc:cea-708:2015".equals(lh3Var.a)) {
                            hs4 hs4Var2 = new hs4();
                            hs4Var2.s = yn7.n("application/cea-708");
                            hs4Var2.a = j47.p(new StringBuilder(), iaVar2.a, ":cea708");
                            is4VarArr2 = o(lh3Var, U, new is4(hs4Var2));
                            break;
                        } else {
                            i15++;
                            is4VarArr3 = is4VarArr;
                            zArr2 = zArr;
                        }
                    }
                    i13++;
                    iArr4 = iArr5;
                } else {
                    zArr = zArr2;
                    is4VarArr = is4VarArr3;
                    is4VarArr2 = new is4[0];
                    break;
                }
            }
            is4VarArr[i9] = is4VarArr2;
            i10 += is4VarArr2.length;
            i9++;
            is4VarArr3 = is4VarArr;
            iArr2 = iArr;
            zArr2 = zArr;
        }
        int[][] iArr6 = iArr2;
        boolean[] zArr3 = zArr2;
        is4[][] is4VarArr4 = is4VarArr3;
        int size3 = list.size() + i10 + size2;
        sec[] secVarArr = new sec[size3];
        s83[] s83VarArr = new s83[size3];
        int i16 = 0;
        int i17 = 0;
        while (i17 < size2) {
            int[] iArr7 = iArr6[i17];
            ArrayList arrayList3 = new ArrayList();
            for (int i18 : iArr7) {
                arrayList3.addAll(((ia) list2.get(i18)).c);
            }
            int size4 = arrayList3.size();
            is4[] is4VarArr5 = new is4[size4];
            int i19 = 0;
            while (i19 < size4) {
                int i20 = size2;
                is4 is4Var = ((tm9) arrayList3.get(i19)).a;
                int i21 = i16;
                hs4 a = is4Var.a();
                a.W = qu3Var2.v(is4Var);
                is4VarArr5[i19] = new is4(a);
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
                k = nu9.k(i17, "unset:");
            }
            int i24 = i23 + 1;
            if (zArr3[i17]) {
                i3 = i23 + 2;
            } else {
                i3 = i24;
                i24 = -1;
            }
            int i25 = is4VarArr4[i17].length != 0 ? i3 : -1;
            m(a57Var2, is4VarArr5);
            List list9 = list2;
            secVarArr[i23] = new sec(k, is4VarArr5);
            int i26 = i23;
            s83VarArr[i26] = new s83(iaVar3.b, 0, iArr7, i23, i24, i25, is4VarArr4[i17].length, -1, null);
            int i27 = -1;
            if (i24 != -1) {
                String o = ho4.o(k, ":emsg");
                hs4 hs4Var3 = new hs4();
                hs4Var3.a = o;
                hs4Var3.s = yn7.n("application/x-emsg");
                hs4Var3.m = k;
                is4[] is4VarArr6 = new is4[z3];
                is4VarArr6[0] = new is4(hs4Var3);
                secVarArr[i24] = new sec(o, is4VarArr6);
                s83 s83Var = new s83(5, 1, iArr7, i26, -1, -1, -1, -1, null);
                i26 = i26;
                s83VarArr[i24] = s83Var;
                i27 = -1;
            }
            if (i25 != i27) {
                is4[] is4VarArr7 = is4VarArr4[i17];
                m(a57Var2, is4VarArr7);
                int i28 = 0;
                while (i28 < is4VarArr7.length) {
                    is4 is4Var2 = is4VarArr7[i28];
                    is4[] is4VarArr8 = is4VarArr4[i17];
                    hs4 a2 = is4Var2.a();
                    a2.m = k;
                    int i29 = i26;
                    is4VarArr8[i28] = new is4(a2);
                    s83VarArr[i25] = new s83(3, 1, iArr7, i29, -1, -1, -1, -1, is4Var2);
                    secVarArr[i25] = new sec(k + ":cc:" + i28, is4VarArr4[i17][i28]);
                    i25++;
                    i28++;
                    i26 = i29;
                }
                i3 += is4VarArr7.length;
            }
            i16 = i3;
            i17++;
            size2 = i22;
            a57Var2 = a57Var;
            qu3Var2 = qu3Var;
            list2 = list9;
            z3 = true;
        }
        int i30 = 0;
        while (i30 < list.size()) {
            e84 e84Var = (e84) list.get(i30);
            hs4 hs4Var4 = new hs4();
            hs4Var4.a = e84Var.a();
            hs4Var4.s = yn7.n("application/x-emsg");
            secVarArr[i16] = new sec(e84Var.a() + ":" + i30, new is4(hs4Var4));
            s83VarArr[i16] = new s83(5, 2, new int[0], -1, -1, -1, -1, i30, null);
            i30++;
            i16++;
        }
        Pair create = Pair.create(new tec(secVarArr), s83VarArr);
        this.s = (tec) create.first;
        this.w = (s83[]) create.second;
        this.R = Long.MIN_VALUE;
    }

    public static boolean b(ia iaVar, ia iaVar2) {
        int i = iaVar.b;
        List list = iaVar.c;
        int i2 = iaVar2.b;
        List list2 = iaVar2.c;
        if (i == i2) {
            if (!list.isEmpty() && !list2.isEmpty()) {
                is4 is4Var = ((tm9) list.get(0)).a;
                is4 is4Var2 = ((tm9) list2.get(0)).a;
                int i3 = is4Var.f & (-16385);
                int i4 = is4Var2.f & (-16385);
                if (Objects.equals(is4Var.d, is4Var2.d) && i3 == i4) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public static lh3 d(String str, List list) {
        for (int i = 0; i < list.size(); i++) {
            lh3 lh3Var = (lh3) list.get(i);
            if (str.equals(lh3Var.a)) {
                return lh3Var;
            }
        }
        return null;
    }

    public static void m(a57 a57Var, is4[] is4VarArr) {
        String str;
        for (int i = 0; i < is4VarArr.length; i++) {
            is4 is4Var = is4VarArr[i];
            t41 t41Var = (t41) a57Var.c;
            if (t41Var.b && ((gxf) t41Var.c).g(is4Var)) {
                hs4 a = is4Var.a();
                String str2 = is4Var.l;
                a.s = yn7.n("application/x-media3-cues");
                a.T = ((gxf) t41Var.c).y(is4Var);
                StringBuilder sb = new StringBuilder();
                sb.append(is4Var.t);
                if (str2 != null) {
                    str = " ".concat(str2);
                } else {
                    str = "";
                }
                sb.append(str);
                a.k = sb.toString();
                a.x = Long.MAX_VALUE;
                is4Var = new is4(a);
            }
            is4VarArr[i] = is4Var;
        }
    }

    public static is4[] o(lh3 lh3Var, Pattern pattern, is4 is4Var) {
        String str = lh3Var.b;
        if (str == null) {
            return new is4[]{is4Var};
        }
        String str2 = spc.a;
        String[] split = str.split(";", -1);
        is4[] is4VarArr = new is4[split.length];
        for (int i = 0; i < split.length; i++) {
            Matcher matcher = pattern.matcher(split[i]);
            if (!matcher.matches()) {
                return new is4[]{is4Var};
            }
            int parseInt = Integer.parseInt(matcher.group(1));
            hs4 a = is4Var.a();
            a.a = is4Var.a + ":" + parseInt;
            a.S = parseInt;
            a.d = matcher.group(2);
            is4VarArr[i] = new is4(a);
        }
        return is4VarArr;
    }

    @Override
    public final long c(defpackage.aa4[] r37, boolean[] r38, defpackage.t3a[] r39, boolean[] r40, long r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t83.c(aa4[], boolean[], t3a[], boolean[], long):long");
    }

    @Override
    public final void e() {
        this.P = true;
    }

    @Override
    public final void f(hja hjaVar) {
        this.H.f(this);
    }

    @Override
    public final boolean g() {
        return this.K.g();
    }

    @Override
    public final long h() {
        return this.K.h();
    }

    @Override
    public final long i(long r19, defpackage.w9a r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t83.i(long, w9a):long");
    }

    public final int j(int[] iArr, int i) {
        int i2 = iArr[i];
        if (i2 != -1) {
            s83[] s83VarArr = this.w;
            int i3 = s83VarArr[i2].e;
            for (int i4 = 0; i4 < iArr.length; i4++) {
                int i5 = iArr[i4];
                if (i5 == i3 && s83VarArr[i5].c == 0) {
                    return i4;
                }
            }
        }
        return -1;
    }

    @Override
    public final void k() {
        this.n.f();
    }

    @Override
    public final long l(long j) {
        long j2;
        int i;
        zh0 zh0Var;
        boolean z;
        boolean J;
        int i2;
        boolean z2;
        zh0 zh0Var2;
        gk2[] gk2VarArr = this.I;
        int length = gk2VarArr.length;
        boolean z3 = false;
        int i3 = 0;
        while (i3 < length) {
            gk2 gk2Var = gk2VarArr[i3];
            r3a[] r3aVarArr = gk2Var.E;
            r3a r3aVar = gk2Var.y;
            b57 b57Var = gk2Var.r;
            ?? r14 = gk2Var.w;
            gk2Var.K = j;
            gk2Var.N = z3;
            gk2Var.O = z3;
            if (gk2Var.A()) {
                gk2Var.J = j;
                z2 = z3;
                i = i3;
            } else {
                ?? r15 = z3;
                while (true) {
                    if (r15 < r14.size()) {
                        zh0Var = (zh0) r14.get(r15);
                        int i4 = (zh0Var.h > j ? 1 : (zh0Var.h == j ? 0 : -1));
                        i = i3;
                        if (i4 == 0 && zh0Var.w == -9223372036854775807L) {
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
                zh0Var = null;
                if (zh0Var != null) {
                    J = r3aVar.I(zh0Var.e(0));
                } else {
                    long h = gk2Var.h();
                    if (h != Long.MIN_VALUE && j >= h) {
                        z = false;
                    } else {
                        z = true;
                    }
                    J = r3aVar.J(j, z);
                }
                if (J && (zh0Var2 = gk2Var.M) != null) {
                    i2 = 0;
                    if (zh0Var2.e(0) <= r3aVar.v()) {
                        J = false;
                    }
                } else {
                    i2 = 0;
                }
                if (J) {
                    gk2Var.L = gk2Var.D(r3aVar.v(), i2);
                    for (r3a r3aVar2 : r3aVarArr) {
                        r3aVar2.J(j, true);
                    }
                } else {
                    gk2Var.J = j;
                    gk2Var.S = false;
                    r14.clear();
                    gk2Var.L = 0;
                    if (b57Var.a0()) {
                        r3aVar.l();
                        for (r3a r3aVar3 : r3aVarArr) {
                            r3aVar3.l();
                        }
                        b57Var.n();
                    } else {
                        b57Var.d = null;
                        z2 = false;
                        r3aVar.G(false);
                        for (r3a r3aVar4 : gk2Var.E) {
                            r3aVar4.G(false);
                        }
                    }
                }
                z2 = false;
            }
            i3 = i + 1;
            z3 = z2;
        }
        d84[] d84VarArr = this.J;
        int length2 = d84VarArr.length;
        for (int i5 = z3; i5 < length2; i5++) {
            d84 d84Var = d84VarArr[i5];
            int b = spc.b(d84Var.c, j, true);
            d84Var.h = b;
            if (d84Var.d && b == d84Var.c.length) {
                j2 = j;
            } else {
                j2 = -9223372036854775807L;
            }
            d84Var.n = j2;
        }
        return j;
    }

    @Override
    public final void n(long j) {
        gk2[] gk2VarArr;
        for (gk2 gk2Var : this.I) {
            r3a r3aVar = gk2Var.y;
            if (!gk2Var.A()) {
                int i = r3aVar.q;
                r3aVar.k(j, true);
                int i2 = r3aVar.q;
                if (i2 > i) {
                    long r = r3aVar.r();
                    int i3 = 0;
                    while (true) {
                        r3a[] r3aVarArr = gk2Var.E;
                        if (i3 >= r3aVarArr.length) {
                            break;
                        }
                        r3aVarArr[i3].k(r, gk2Var.d[i3]);
                        i3++;
                    }
                }
                int min = Math.min(gk2Var.D(i2, 0), gk2Var.L);
                if (min > 0) {
                    spc.Y(0, min, gk2Var.w);
                    gk2Var.L -= min;
                }
            }
        }
    }

    @Override
    public final long p() {
        gk2[] gk2VarArr;
        if (this.S) {
            boolean z = false;
            for (gk2 gk2Var : this.I) {
                gk2Var.getClass();
                try {
                    boolean z2 = gk2Var.O;
                    gk2Var.O = false;
                    z |= z2;
                } catch (Throwable th) {
                    gk2Var.O = false;
                    throw th;
                }
            }
            gk2[] gk2VarArr2 = this.I;
            int length = gk2VarArr2.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    if (gk2VarArr2[i].B()) {
                        break;
                    }
                    i++;
                } else {
                    this.S = false;
                    for (gk2 gk2Var2 : this.I) {
                        gk2Var2.Q = false;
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
    public final void q(g17 g17Var, long j) {
        this.H = g17Var;
        g17Var.a(this);
    }

    @Override
    public final tec s() {
        return this.s;
    }

    @Override
    public final boolean t(ei6 ei6Var) {
        return this.K.t(ei6Var);
    }

    @Override
    public final long v() {
        return this.K.v();
    }

    @Override
    public final void w(long j) {
        int i;
        gk2[] gk2VarArr = this.I;
        int length = gk2VarArr.length;
        int i2 = 0;
        while (i2 < length) {
            gk2 gk2Var = gk2VarArr[i2];
            if (!gk2Var.r.a0()) {
                long d = this.L.d(this.M);
                r3a r3aVar = gk2Var.y;
                vaf.p(!gk2Var.r.a0());
                if (!gk2Var.A() && d != -9223372036854775807L && !gk2Var.w.isEmpty()) {
                    zh0 y = gk2Var.y();
                    long j2 = y.x;
                    if (j2 == -9223372036854775807L) {
                        j2 = y.n;
                    }
                    if (j2 > d) {
                        long s = r3aVar.s();
                        if (s > d) {
                            r3aVar.m(Math.max(d, r3aVar.t() + 1));
                            r3a[] r3aVarArr = gk2Var.E;
                            int length2 = r3aVarArr.length;
                            int i3 = 0;
                            while (i3 < length2) {
                                r3a r3aVar2 = r3aVarArr[i3];
                                r3aVar2.m(Math.max(d, r3aVar2.t() + 1));
                                i3++;
                                i2 = i2;
                            }
                            i = i2;
                            gk2Var.h.B(d, gk2Var.a, s);
                            i2 = i + 1;
                        }
                    }
                }
            }
            i = i2;
            i2 = i + 1;
        }
        this.K.w(j);
    }
}
