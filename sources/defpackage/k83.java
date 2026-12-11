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
public final class k83 implements ez6, zfa {
    public static final Pattern T = Pattern.compile("CC([1-4])=(.+)");
    public static final Pattern U = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    public final jq F;
    public final vt3 G;
    public dz6 H;
    public it2 K;
    public g83 L;
    public int M;
    public List N;
    public boolean P;
    public long Q;
    public final long R;
    public boolean S;
    public final int a;
    public final jj2 b;
    public final bbc c;
    public final yt3 d;
    public final wff e;
    public final mga f;
    public final long h;
    public final lg6 n;
    public final x27 r;
    public final aac s;
    public final j83[] w;
    public final hm7 x;
    public final xn8 y;
    public boolean O = true;
    public uj2[] I = new uj2[0];
    public p74[] J = new p74[0];
    public final IdentityHashMap E = new IdentityHashMap();

    public k83(int i, g83 g83Var, mga mgaVar, int i2, jj2 jj2Var, bbc bbcVar, yt3 yt3Var, vt3 vt3Var, wff wffVar, jq jqVar, long j, lg6 lg6Var, x27 x27Var, hm7 hm7Var, xhd xhdVar, zn8 zn8Var) {
        String k;
        int i3;
        int[][] iArr;
        boolean[] zArr;
        sr4[][] sr4VarArr;
        sr4[] sr4VarArr2;
        ch3 h;
        Integer num;
        jj2 jj2Var2 = jj2Var;
        yt3 yt3Var2 = yt3Var;
        this.a = i;
        this.L = g83Var;
        this.f = mgaVar;
        this.M = i2;
        this.b = jj2Var2;
        this.c = bbcVar;
        this.d = yt3Var2;
        this.G = vt3Var;
        this.e = wffVar;
        this.F = jqVar;
        this.h = j;
        this.n = lg6Var;
        this.r = x27Var;
        this.x = hm7Var;
        boolean z = true;
        this.y = new xn8(g83Var, xhdVar, x27Var);
        int i4 = 0;
        hm7Var.getClass();
        zt5 zt5Var = bu5.b;
        dh9 dh9Var = dh9.e;
        this.K = new it2(dh9Var, dh9Var);
        ge8 b = g83Var.b(i2);
        List list = b.d;
        this.N = list;
        List list2 = b.c;
        int size = list2.size();
        HashMap hashMap = new HashMap(a2f.a(size));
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
            ch3 h2 = h("http://dashif.org/guidelines/trickmode", list3);
            h2 = h2 == null ? h("http://dashif.org/guidelines/trickmode", list4) : h2;
            int intValue = (h2 == null || (num = (Integer) hashMap.get(Long.valueOf(Long.parseLong(h2.b)))) == null || !b(haVar, (ha) list2.get(num.intValue()))) ? i6 : num.intValue();
            if (intValue == i6 && (h = h("urn:mpeg:dash:adaptation-set-switching:2016", list4)) != null) {
                String str = h.b;
                String str2 = nkc.a;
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
            int[] e = aze.e((Collection) arrayList.get(i8));
            iArr2[i8] = e;
            Arrays.sort(e);
        }
        boolean[] zArr2 = new boolean[size2];
        sr4[][] sr4VarArr3 = new sr4[size2];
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
                    if (!((rj9) list7.get(i12)).d.isEmpty()) {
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
                        ch3 ch3Var = (ch3) list8.get(i15);
                        zArr = zArr2;
                        sr4VarArr = sr4VarArr3;
                        if ("urn:scte:dash:cc:cea-608:2015".equals(ch3Var.a)) {
                            rr4 rr4Var = new rr4();
                            rr4Var.s = tl7.n("application/cea-608");
                            rr4Var.a = xz6.p(new StringBuilder(), haVar2.a, ":cea608");
                            sr4VarArr2 = r(ch3Var, T, new sr4(rr4Var));
                            break;
                        } else if ("urn:scte:dash:cc:cea-708:2015".equals(ch3Var.a)) {
                            rr4 rr4Var2 = new rr4();
                            rr4Var2.s = tl7.n("application/cea-708");
                            rr4Var2.a = xz6.p(new StringBuilder(), haVar2.a, ":cea708");
                            sr4VarArr2 = r(ch3Var, U, new sr4(rr4Var2));
                            break;
                        } else {
                            i15++;
                            sr4VarArr3 = sr4VarArr;
                            zArr2 = zArr;
                        }
                    }
                    i13++;
                    iArr4 = iArr5;
                } else {
                    zArr = zArr2;
                    sr4VarArr = sr4VarArr3;
                    sr4VarArr2 = new sr4[0];
                    break;
                }
            }
            sr4VarArr[i9] = sr4VarArr2;
            i10 += sr4VarArr2.length;
            i9++;
            sr4VarArr3 = sr4VarArr;
            iArr2 = iArr;
            zArr2 = zArr;
        }
        int[][] iArr6 = iArr2;
        boolean[] zArr3 = zArr2;
        sr4[][] sr4VarArr4 = sr4VarArr3;
        int size3 = list.size() + i10 + size2;
        z9c[] z9cVarArr = new z9c[size3];
        j83[] j83VarArr = new j83[size3];
        int i16 = 0;
        int i17 = 0;
        while (i17 < size2) {
            int[] iArr7 = iArr6[i17];
            ArrayList arrayList3 = new ArrayList();
            for (int i18 : iArr7) {
                arrayList3.addAll(((ha) list2.get(i18)).c);
            }
            int size4 = arrayList3.size();
            sr4[] sr4VarArr5 = new sr4[size4];
            int i19 = 0;
            while (i19 < size4) {
                int i20 = size2;
                sr4 sr4Var = ((rj9) arrayList3.get(i19)).a;
                int i21 = i16;
                rr4 a = sr4Var.a();
                a.W = yt3Var2.x(sr4Var);
                sr4VarArr5[i19] = new sr4(a);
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
                k = gp9.k(i17, "unset:");
            }
            int i24 = i23 + 1;
            if (zArr3[i17]) {
                i3 = i23 + 2;
            } else {
                i3 = i24;
                i24 = -1;
            }
            int i25 = sr4VarArr4[i17].length != 0 ? i3 : -1;
            n(jj2Var2, sr4VarArr5);
            List list9 = list2;
            z9cVarArr[i23] = new z9c(k, sr4VarArr5);
            int i26 = i23;
            j83VarArr[i26] = new j83(haVar3.b, 0, iArr7, i23, i24, i25, sr4VarArr4[i17].length, -1, null);
            int i27 = -1;
            if (i24 != -1) {
                String o = ah4.o(k, ":emsg");
                rr4 rr4Var3 = new rr4();
                rr4Var3.a = o;
                rr4Var3.s = tl7.n("application/x-emsg");
                rr4Var3.m = k;
                sr4[] sr4VarArr6 = new sr4[z3];
                sr4VarArr6[0] = new sr4(rr4Var3);
                z9cVarArr[i24] = new z9c(o, sr4VarArr6);
                j83 j83Var = new j83(5, 1, iArr7, i26, -1, -1, -1, -1, null);
                i26 = i26;
                j83VarArr[i24] = j83Var;
                i27 = -1;
            }
            if (i25 != i27) {
                sr4[] sr4VarArr7 = sr4VarArr4[i17];
                n(jj2Var2, sr4VarArr7);
                int i28 = 0;
                while (i28 < sr4VarArr7.length) {
                    sr4 sr4Var2 = sr4VarArr7[i28];
                    sr4[] sr4VarArr8 = sr4VarArr4[i17];
                    rr4 a2 = sr4Var2.a();
                    a2.m = k;
                    int i29 = i26;
                    sr4VarArr8[i28] = new sr4(a2);
                    j83VarArr[i25] = new j83(3, 1, iArr7, i29, -1, -1, -1, -1, sr4Var2);
                    z9cVarArr[i25] = new z9c(k + ":cc:" + i28, sr4VarArr4[i17][i28]);
                    i25++;
                    i28++;
                    i26 = i29;
                }
                i3 += sr4VarArr7.length;
            }
            i16 = i3;
            i17++;
            size2 = i22;
            jj2Var2 = jj2Var;
            yt3Var2 = yt3Var;
            list2 = list9;
            z3 = true;
        }
        int i30 = 0;
        while (i30 < list.size()) {
            q74 q74Var = (q74) list.get(i30);
            rr4 rr4Var4 = new rr4();
            rr4Var4.a = q74Var.a();
            rr4Var4.s = tl7.n("application/x-emsg");
            z9cVarArr[i16] = new z9c(q74Var.a() + ":" + i30, new sr4(rr4Var4));
            j83VarArr[i16] = new j83(5, 2, new int[0], -1, -1, -1, -1, i30, null);
            i30++;
            i16++;
        }
        Pair create = Pair.create(new aac(z9cVarArr), j83VarArr);
        this.s = (aac) create.first;
        this.w = (j83[]) create.second;
        this.R = Long.MIN_VALUE;
    }

    public static boolean b(ha haVar, ha haVar2) {
        int i = haVar.b;
        List list = haVar.c;
        int i2 = haVar2.b;
        List list2 = haVar2.c;
        if (i == i2) {
            if (!list.isEmpty() && !list2.isEmpty()) {
                sr4 sr4Var = ((rj9) list.get(0)).a;
                sr4 sr4Var2 = ((rj9) list2.get(0)).a;
                int i3 = sr4Var.f & (-16385);
                int i4 = sr4Var2.f & (-16385);
                if (Objects.equals(sr4Var.d, sr4Var2.d) && i3 == i4) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public static ch3 h(String str, List list) {
        for (int i = 0; i < list.size(); i++) {
            ch3 ch3Var = (ch3) list.get(i);
            if (str.equals(ch3Var.a)) {
                return ch3Var;
            }
        }
        return null;
    }

    public static void n(jj2 jj2Var, sr4[] sr4VarArr) {
        String str;
        for (int i = 0; i < sr4VarArr.length; i++) {
            sr4 sr4Var = sr4VarArr[i];
            w41 w41Var = (w41) jj2Var.c;
            if (w41Var.b && ((rrf) w41Var.c).j(sr4Var)) {
                rr4 a = sr4Var.a();
                String str2 = sr4Var.l;
                a.s = tl7.n("application/x-media3-cues");
                a.T = ((rrf) w41Var.c).A(sr4Var);
                StringBuilder sb = new StringBuilder();
                sb.append(sr4Var.t);
                if (str2 != null) {
                    str = " ".concat(str2);
                } else {
                    str = "";
                }
                sb.append(str);
                a.k = sb.toString();
                a.x = Long.MAX_VALUE;
                sr4Var = new sr4(a);
            }
            sr4VarArr[i] = sr4Var;
        }
    }

    public static sr4[] r(ch3 ch3Var, Pattern pattern, sr4 sr4Var) {
        String str = ch3Var.b;
        if (str == null) {
            return new sr4[]{sr4Var};
        }
        String str2 = nkc.a;
        String[] split = str.split(";", -1);
        sr4[] sr4VarArr = new sr4[split.length];
        for (int i = 0; i < split.length; i++) {
            Matcher matcher = pattern.matcher(split[i]);
            if (!matcher.matches()) {
                return new sr4[]{sr4Var};
            }
            int parseInt = Integer.parseInt(matcher.group(1));
            rr4 a = sr4Var.a();
            a.a = sr4Var.a + ":" + parseInt;
            a.S = parseInt;
            a.d = matcher.group(2);
            sr4VarArr[i] = new sr4(a);
        }
        return sr4VarArr;
    }

    @Override
    public final long c(defpackage.m94[] r37, boolean[] r38, defpackage.o0a[] r39, boolean[] r40, long r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k83.c(m94[], boolean[], o0a[], boolean[], long):long");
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
    public final void f(aga agaVar) {
        this.H.f(this);
    }

    @Override
    public final boolean g() {
        return this.K.g();
    }

    @Override
    public final long i(long r19, defpackage.r6a r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k83.i(long, r6a):long");
    }

    public final int j(int[] iArr, int i) {
        int i2 = iArr[i];
        if (i2 != -1) {
            j83[] j83VarArr = this.w;
            int i3 = j83VarArr[i2].e;
            for (int i4 = 0; i4 < iArr.length; i4++) {
                int i5 = iArr[i4];
                if (i5 == i3 && j83VarArr[i5].c == 0) {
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
        uj2[] uj2VarArr = this.I;
        int length = uj2VarArr.length;
        boolean z3 = false;
        int i3 = 0;
        while (i3 < length) {
            uj2 uj2Var = uj2VarArr[i3];
            m0a[] m0aVarArr = uj2Var.E;
            m0a m0aVar = uj2Var.y;
            x27 x27Var = uj2Var.r;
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
                    J = m0aVar.I(zh0Var.e(0));
                } else {
                    long e = uj2Var.e();
                    if (e != Long.MIN_VALUE && j >= e) {
                        z = false;
                    } else {
                        z = true;
                    }
                    J = m0aVar.J(j, z);
                }
                if (J && (zh0Var2 = uj2Var.M) != null) {
                    i2 = 0;
                    if (zh0Var2.e(0) <= m0aVar.v()) {
                        J = false;
                    }
                } else {
                    i2 = 0;
                }
                if (J) {
                    uj2Var.L = uj2Var.B(m0aVar.v(), i2);
                    for (m0a m0aVar2 : m0aVarArr) {
                        m0aVar2.J(j, true);
                    }
                } else {
                    uj2Var.J = j;
                    uj2Var.S = false;
                    r14.clear();
                    uj2Var.L = 0;
                    if (x27Var.Y()) {
                        m0aVar.l();
                        for (m0a m0aVar3 : m0aVarArr) {
                            m0aVar3.l();
                        }
                        x27Var.v();
                    } else {
                        x27Var.d = null;
                        z2 = false;
                        m0aVar.G(false);
                        for (m0a m0aVar4 : uj2Var.E) {
                            m0aVar4.G(false);
                        }
                    }
                }
                z2 = false;
            }
            i3 = i + 1;
            z3 = z2;
        }
        p74[] p74VarArr = this.J;
        int length2 = p74VarArr.length;
        for (int i5 = z3; i5 < length2; i5++) {
            p74 p74Var = p74VarArr[i5];
            int b = nkc.b(p74Var.c, j, true);
            p74Var.h = b;
            if (p74Var.d && b == p74Var.c.length) {
                j2 = j;
            } else {
                j2 = -9223372036854775807L;
            }
            p74Var.n = j2;
        }
        return j;
    }

    @Override
    public final void m(long j) {
        uj2[] uj2VarArr;
        for (uj2 uj2Var : this.I) {
            m0a m0aVar = uj2Var.y;
            if (!uj2Var.y()) {
                int i = m0aVar.q;
                m0aVar.k(j, true);
                int i2 = m0aVar.q;
                if (i2 > i) {
                    long r = m0aVar.r();
                    int i3 = 0;
                    while (true) {
                        m0a[] m0aVarArr = uj2Var.E;
                        if (i3 >= m0aVarArr.length) {
                            break;
                        }
                        m0aVarArr[i3].k(r, uj2Var.d[i3]);
                        i3++;
                    }
                }
                int min = Math.min(uj2Var.B(i2, 0), uj2Var.L);
                if (min > 0) {
                    nkc.Y(0, min, uj2Var.w);
                    uj2Var.L -= min;
                }
            }
        }
    }

    @Override
    public final long o() {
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
    public final void p(dz6 dz6Var, long j) {
        this.H = dz6Var;
        dz6Var.a(this);
    }

    @Override
    public final aac q() {
        return this.s;
    }

    @Override
    public final boolean s(rg6 rg6Var) {
        return this.K.s(rg6Var);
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
            if (!uj2Var.r.Y()) {
                long d = this.L.d(this.M);
                m0a m0aVar = uj2Var.y;
                g5f.p(!uj2Var.r.Y());
                if (!uj2Var.y() && d != -9223372036854775807L && !uj2Var.w.isEmpty()) {
                    zh0 w = uj2Var.w();
                    long j2 = w.x;
                    if (j2 == -9223372036854775807L) {
                        j2 = w.n;
                    }
                    if (j2 > d) {
                        long s = m0aVar.s();
                        if (s > d) {
                            m0aVar.m(Math.max(d, m0aVar.t() + 1));
                            m0a[] m0aVarArr = uj2Var.E;
                            int length2 = m0aVarArr.length;
                            int i3 = 0;
                            while (i3 < length2) {
                                m0a m0aVar2 = m0aVarArr[i3];
                                m0aVar2.m(Math.max(d, m0aVar2.t() + 1));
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
