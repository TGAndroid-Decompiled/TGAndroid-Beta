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
public final class l73 implements vv6, aba {
    public static final Pattern T = Pattern.compile("CC([1-4])=(.+)");
    public static final Pattern U = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    public final kq F;
    public final us3 G;
    public uv6 H;
    public ks2 K;
    public h73 L;
    public int M;
    public List N;
    public boolean P;
    public long Q;
    public final long R;
    public boolean S;
    public final int a;
    public final si2 b;
    public final w5c c;
    public final xs3 d;
    public final iaf e;
    public final nba f;
    public final long h;
    public final qc6 n;
    public final oz6 r;
    public final v4c s;
    public final k73[] w;
    public final vi7 x;
    public final ri8 y;
    public boolean O = true;
    public dj2[] I = new dj2[0];
    public l64[] J = new l64[0];
    public final IdentityHashMap E = new IdentityHashMap();

    public l73(int i, h73 h73Var, nba nbaVar, int i2, si2 si2Var, w5c w5cVar, xs3 xs3Var, us3 us3Var, iaf iafVar, kq kqVar, long j, qc6 qc6Var, oz6 oz6Var, vi7 vi7Var, p15 p15Var, ti8 ti8Var) {
        String k;
        int i3;
        int[][] iArr;
        boolean[] zArr;
        np4[][] np4VarArr;
        np4[] np4VarArr2;
        cg3 g;
        Integer num;
        si2 si2Var2 = si2Var;
        xs3 xs3Var2 = xs3Var;
        this.a = i;
        this.L = h73Var;
        this.f = nbaVar;
        this.M = i2;
        this.b = si2Var2;
        this.c = w5cVar;
        this.d = xs3Var2;
        this.G = us3Var;
        this.e = iafVar;
        this.F = kqVar;
        this.h = j;
        this.n = qc6Var;
        this.r = oz6Var;
        this.x = vi7Var;
        boolean z = true;
        this.y = new ri8(h73Var, p15Var, oz6Var);
        int i4 = 0;
        vi7Var.getClass();
        iq5 iq5Var = kq5.b;
        bc9 bc9Var = bc9.e;
        this.K = new ks2(bc9Var, bc9Var);
        e98 b = h73Var.b(i2);
        List list = b.d;
        this.N = list;
        List list2 = b.c;
        int size = list2.size();
        HashMap hashMap = new HashMap(iwe.a(size));
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i5 = 0; i5 < size; i5++) {
            hashMap.put(Long.valueOf(((fa) list2.get(i5)).a), Integer.valueOf(i5));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i5));
            arrayList.add(arrayList2);
            sparseArray.put(i5, arrayList2);
        }
        int i6 = 0;
        while (i6 < size) {
            fa faVar = (fa) list2.get(i6);
            List list3 = faVar.e;
            List list4 = faVar.f;
            boolean z2 = z;
            cg3 g2 = g("http://dashif.org/guidelines/trickmode", list3);
            g2 = g2 == null ? g("http://dashif.org/guidelines/trickmode", list4) : g2;
            int intValue = (g2 == null || (num = (Integer) hashMap.get(Long.valueOf(Long.parseLong(g2.b)))) == null || !b(faVar, (fa) list2.get(num.intValue()))) ? i6 : num.intValue();
            if (intValue == i6 && (g = g("urn:mpeg:dash:adaptation-set-switching:2016", list4)) != null) {
                String str = g.b;
                String str2 = ifc.a;
                String[] split = str.split(",", -1);
                int length = split.length;
                for (int i7 = i4; i7 < length; i7++) {
                    Integer num2 = (Integer) hashMap.get(Long.valueOf(Long.parseLong(split[i7])));
                    if (num2 != null && b(faVar, (fa) list2.get(num2.intValue()))) {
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
            int[] e = ite.e((Collection) arrayList.get(i8));
            iArr2[i8] = e;
            Arrays.sort(e);
        }
        boolean[] zArr2 = new boolean[size2];
        np4[][] np4VarArr3 = new np4[size2];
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
                List list7 = ((fa) list2.get(iArr3[i11])).c;
                iArr = iArr2;
                for (int i12 = 0; i12 < list7.size(); i12++) {
                    if (!((oe9) list7.get(i12)).d.isEmpty()) {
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
                    fa faVar2 = (fa) list2.get(i14);
                    List list8 = ((fa) list2.get(i14)).d;
                    int[] iArr5 = iArr4;
                    int i15 = 0;
                    while (i15 < list8.size()) {
                        cg3 cg3Var = (cg3) list8.get(i15);
                        zArr = zArr2;
                        np4VarArr = np4VarArr3;
                        if ("urn:scte:dash:cc:cea-608:2015".equals(cg3Var.a)) {
                            mp4 mp4Var = new mp4();
                            mp4Var.s = hi7.n("application/cea-608");
                            mp4Var.a = ow6.p(new StringBuilder(), faVar2.a, ":cea608");
                            np4VarArr2 = p(cg3Var, T, new np4(mp4Var));
                            break;
                        } else if ("urn:scte:dash:cc:cea-708:2015".equals(cg3Var.a)) {
                            mp4 mp4Var2 = new mp4();
                            mp4Var2.s = hi7.n("application/cea-708");
                            mp4Var2.a = ow6.p(new StringBuilder(), faVar2.a, ":cea708");
                            np4VarArr2 = p(cg3Var, U, new np4(mp4Var2));
                            break;
                        } else {
                            i15++;
                            np4VarArr3 = np4VarArr;
                            zArr2 = zArr;
                        }
                    }
                    i13++;
                    iArr4 = iArr5;
                } else {
                    zArr = zArr2;
                    np4VarArr = np4VarArr3;
                    np4VarArr2 = new np4[0];
                    break;
                }
            }
            np4VarArr[i9] = np4VarArr2;
            i10 += np4VarArr2.length;
            i9++;
            np4VarArr3 = np4VarArr;
            iArr2 = iArr;
            zArr2 = zArr;
        }
        int[][] iArr6 = iArr2;
        boolean[] zArr3 = zArr2;
        np4[][] np4VarArr4 = np4VarArr3;
        int size3 = list.size() + i10 + size2;
        u4c[] u4cVarArr = new u4c[size3];
        k73[] k73VarArr = new k73[size3];
        int i16 = 0;
        int i17 = 0;
        while (i17 < size2) {
            int[] iArr7 = iArr6[i17];
            ArrayList arrayList3 = new ArrayList();
            for (int i18 : iArr7) {
                arrayList3.addAll(((fa) list2.get(i18)).c);
            }
            int size4 = arrayList3.size();
            np4[] np4VarArr5 = new np4[size4];
            int i19 = 0;
            while (i19 < size4) {
                int i20 = size2;
                np4 np4Var = ((oe9) arrayList3.get(i19)).a;
                int i21 = i16;
                mp4 a = np4Var.a();
                a.W = xs3Var2.x(np4Var);
                np4VarArr5[i19] = new np4(a);
                i19++;
                size2 = i20;
                i16 = i21;
            }
            int i22 = size2;
            int i23 = i16;
            fa faVar3 = (fa) list2.get(iArr7[0]);
            long j2 = faVar3.a;
            if (j2 != -1) {
                k = Long.toString(j2);
            } else {
                k = mk9.k(i17, "unset:");
            }
            int i24 = i23 + 1;
            if (zArr3[i17]) {
                i3 = i23 + 2;
            } else {
                i3 = i24;
                i24 = -1;
            }
            int i25 = np4VarArr4[i17].length != 0 ? i3 : -1;
            m(si2Var2, np4VarArr5);
            List list9 = list2;
            u4cVarArr[i23] = new u4c(k, np4VarArr5);
            int i26 = i23;
            k73VarArr[i26] = new k73(faVar3.b, 0, iArr7, i23, i24, i25, np4VarArr4[i17].length, -1, null);
            int i27 = -1;
            if (i24 != -1) {
                String o = te4.o(k, ":emsg");
                mp4 mp4Var3 = new mp4();
                mp4Var3.a = o;
                mp4Var3.s = hi7.n("application/x-emsg");
                mp4Var3.m = k;
                np4[] np4VarArr6 = new np4[z3];
                np4VarArr6[0] = new np4(mp4Var3);
                u4cVarArr[i24] = new u4c(o, np4VarArr6);
                k73 k73Var = new k73(5, 1, iArr7, i26, -1, -1, -1, -1, null);
                i26 = i26;
                k73VarArr[i24] = k73Var;
                i27 = -1;
            }
            if (i25 != i27) {
                np4[] np4VarArr7 = np4VarArr4[i17];
                m(si2Var2, np4VarArr7);
                int i28 = 0;
                while (i28 < np4VarArr7.length) {
                    np4 np4Var2 = np4VarArr7[i28];
                    np4[] np4VarArr8 = np4VarArr4[i17];
                    mp4 a2 = np4Var2.a();
                    a2.m = k;
                    int i29 = i26;
                    np4VarArr8[i28] = new np4(a2);
                    k73VarArr[i25] = new k73(3, 1, iArr7, i29, -1, -1, -1, -1, np4Var2);
                    u4cVarArr[i25] = new u4c(k + ":cc:" + i28, np4VarArr4[i17][i28]);
                    i25++;
                    i28++;
                    i26 = i29;
                }
                i3 += np4VarArr7.length;
            }
            i16 = i3;
            i17++;
            size2 = i22;
            si2Var2 = si2Var;
            xs3Var2 = xs3Var;
            list2 = list9;
            z3 = true;
        }
        int i30 = 0;
        while (i30 < list.size()) {
            m64 m64Var = (m64) list.get(i30);
            mp4 mp4Var4 = new mp4();
            mp4Var4.a = m64Var.a();
            mp4Var4.s = hi7.n("application/x-emsg");
            u4cVarArr[i16] = new u4c(m64Var.a() + ":" + i30, new np4(mp4Var4));
            k73VarArr[i16] = new k73(5, 2, new int[0], -1, -1, -1, -1, i30, null);
            i30++;
            i16++;
        }
        Pair create = Pair.create(new v4c(u4cVarArr), k73VarArr);
        this.s = (v4c) create.first;
        this.w = (k73[]) create.second;
        this.R = Long.MIN_VALUE;
    }

    public static boolean b(fa faVar, fa faVar2) {
        int i = faVar.b;
        List list = faVar.c;
        int i2 = faVar2.b;
        List list2 = faVar2.c;
        if (i == i2) {
            if (!list.isEmpty() && !list2.isEmpty()) {
                np4 np4Var = ((oe9) list.get(0)).a;
                np4 np4Var2 = ((oe9) list2.get(0)).a;
                int i3 = np4Var.f & (-16385);
                int i4 = np4Var2.f & (-16385);
                if (Objects.equals(np4Var.d, np4Var2.d) && i3 == i4) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public static cg3 g(String str, List list) {
        for (int i = 0; i < list.size(); i++) {
            cg3 cg3Var = (cg3) list.get(i);
            if (str.equals(cg3Var.a)) {
                return cg3Var;
            }
        }
        return null;
    }

    public static void m(si2 si2Var, np4[] np4VarArr) {
        String str;
        for (int i = 0; i < np4VarArr.length; i++) {
            np4 np4Var = np4VarArr[i];
            n41 n41Var = (n41) si2Var.c;
            if (n41Var.b && ((dmf) n41Var.c).j(np4Var)) {
                mp4 a = np4Var.a();
                String str2 = np4Var.l;
                a.s = hi7.n("application/x-media3-cues");
                a.T = ((dmf) n41Var.c).y(np4Var);
                StringBuilder sb = new StringBuilder();
                sb.append(np4Var.t);
                if (str2 != null) {
                    str = " ".concat(str2);
                } else {
                    str = "";
                }
                sb.append(str);
                a.k = sb.toString();
                a.x = Long.MAX_VALUE;
                np4Var = new np4(a);
            }
            np4VarArr[i] = np4Var;
        }
    }

    public static np4[] p(cg3 cg3Var, Pattern pattern, np4 np4Var) {
        String str = cg3Var.b;
        if (str == null) {
            return new np4[]{np4Var};
        }
        String str2 = ifc.a;
        String[] split = str.split(";", -1);
        np4[] np4VarArr = new np4[split.length];
        for (int i = 0; i < split.length; i++) {
            Matcher matcher = pattern.matcher(split[i]);
            if (!matcher.matches()) {
                return new np4[]{np4Var};
            }
            int parseInt = Integer.parseInt(matcher.group(1));
            mp4 a = np4Var.a();
            a.a = np4Var.a + ":" + parseInt;
            a.S = parseInt;
            a.d = matcher.group(2);
            np4VarArr[i] = new np4(a);
        }
        return np4VarArr;
    }

    @Override
    public final long c(defpackage.h84[] r37, boolean[] r38, defpackage.tv9[] r39, boolean[] r40, long r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l73.c(h84[], boolean[], tv9[], boolean[], long):long");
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
    public final long f() {
        return this.K.f();
    }

    @Override
    public final long h(long r19, defpackage.t1a r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l73.h(long, t1a):long");
    }

    public final int i(int[] iArr, int i) {
        int i2 = iArr[i];
        if (i2 != -1) {
            k73[] k73VarArr = this.w;
            int i3 = k73VarArr[i2].e;
            for (int i4 = 0; i4 < iArr.length; i4++) {
                int i5 = iArr[i4];
                if (i5 == i3 && k73VarArr[i5].c == 0) {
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
        qh0 qh0Var;
        boolean z;
        boolean J;
        int i2;
        boolean z2;
        qh0 qh0Var2;
        dj2[] dj2VarArr = this.I;
        int length = dj2VarArr.length;
        boolean z3 = false;
        int i3 = 0;
        while (i3 < length) {
            dj2 dj2Var = dj2VarArr[i3];
            rv9[] rv9VarArr = dj2Var.E;
            rv9 rv9Var = dj2Var.y;
            oz6 oz6Var = dj2Var.r;
            ?? r14 = dj2Var.w;
            dj2Var.K = j;
            dj2Var.N = z3;
            dj2Var.O = z3;
            if (dj2Var.y()) {
                dj2Var.J = j;
                z2 = z3;
                i = i3;
            } else {
                ?? r15 = z3;
                while (true) {
                    if (r15 < r14.size()) {
                        qh0Var = (qh0) r14.get(r15);
                        int i4 = (qh0Var.h > j ? 1 : (qh0Var.h == j ? 0 : -1));
                        i = i3;
                        if (i4 == 0 && qh0Var.w == -9223372036854775807L) {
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
                qh0Var = null;
                if (qh0Var != null) {
                    J = rv9Var.I(qh0Var.e(0));
                } else {
                    long f = dj2Var.f();
                    if (f != Long.MIN_VALUE && j >= f) {
                        z = false;
                    } else {
                        z = true;
                    }
                    J = rv9Var.J(j, z);
                }
                if (J && (qh0Var2 = dj2Var.M) != null) {
                    i2 = 0;
                    if (qh0Var2.e(0) <= rv9Var.v()) {
                        J = false;
                    }
                } else {
                    i2 = 0;
                }
                if (J) {
                    dj2Var.L = dj2Var.B(rv9Var.v(), i2);
                    for (rv9 rv9Var2 : rv9VarArr) {
                        rv9Var2.J(j, true);
                    }
                } else {
                    dj2Var.J = j;
                    dj2Var.S = false;
                    r14.clear();
                    dj2Var.L = 0;
                    if (oz6Var.X()) {
                        rv9Var.l();
                        for (rv9 rv9Var3 : rv9VarArr) {
                            rv9Var3.l();
                        }
                        oz6Var.v();
                    } else {
                        oz6Var.d = null;
                        z2 = false;
                        rv9Var.G(false);
                        for (rv9 rv9Var4 : dj2Var.E) {
                            rv9Var4.G(false);
                        }
                    }
                }
                z2 = false;
            }
            i3 = i + 1;
            z3 = z2;
        }
        l64[] l64VarArr = this.J;
        int length2 = l64VarArr.length;
        for (int i5 = z3; i5 < length2; i5++) {
            l64 l64Var = l64VarArr[i5];
            int b = ifc.b(l64Var.c, j, true);
            l64Var.h = b;
            if (l64Var.d && b == l64Var.c.length) {
                j2 = j;
            } else {
                j2 = -9223372036854775807L;
            }
            l64Var.n = j2;
        }
        return j;
    }

    @Override
    public final void l(long j) {
        dj2[] dj2VarArr;
        for (dj2 dj2Var : this.I) {
            rv9 rv9Var = dj2Var.y;
            if (!dj2Var.y()) {
                int i = rv9Var.q;
                rv9Var.k(j, true);
                int i2 = rv9Var.q;
                if (i2 > i) {
                    long r = rv9Var.r();
                    int i3 = 0;
                    while (true) {
                        rv9[] rv9VarArr = dj2Var.E;
                        if (i3 >= rv9VarArr.length) {
                            break;
                        }
                        rv9VarArr[i3].k(r, dj2Var.d[i3]);
                        i3++;
                    }
                }
                int min = Math.min(dj2Var.B(i2, 0), dj2Var.L);
                if (min > 0) {
                    ifc.Y(0, min, dj2Var.w);
                    dj2Var.L -= min;
                }
            }
        }
    }

    @Override
    public final long n() {
        dj2[] dj2VarArr;
        if (this.S) {
            boolean z = false;
            for (dj2 dj2Var : this.I) {
                dj2Var.getClass();
                try {
                    boolean z2 = dj2Var.O;
                    dj2Var.O = false;
                    z |= z2;
                } catch (Throwable th) {
                    dj2Var.O = false;
                    throw th;
                }
            }
            dj2[] dj2VarArr2 = this.I;
            int length = dj2VarArr2.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    if (dj2VarArr2[i].z()) {
                        break;
                    }
                    i++;
                } else {
                    this.S = false;
                    for (dj2 dj2Var2 : this.I) {
                        dj2Var2.Q = false;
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
    public final void o(uv6 uv6Var, long j) {
        this.H = uv6Var;
        uv6Var.a(this);
    }

    @Override
    public final v4c q() {
        return this.s;
    }

    @Override
    public final void r(bba bbaVar) {
        this.H.r(this);
    }

    @Override
    public final boolean s(wc6 wc6Var) {
        return this.K.s(wc6Var);
    }

    @Override
    public final long t() {
        return this.K.t();
    }

    @Override
    public final void u(long j) {
        int i;
        dj2[] dj2VarArr = this.I;
        int length = dj2VarArr.length;
        int i2 = 0;
        while (i2 < length) {
            dj2 dj2Var = dj2VarArr[i2];
            if (!dj2Var.r.X()) {
                long d = this.L.d(this.M);
                rv9 rv9Var = dj2Var.y;
                kze.p(!dj2Var.r.X());
                if (!dj2Var.y() && d != -9223372036854775807L && !dj2Var.w.isEmpty()) {
                    qh0 v = dj2Var.v();
                    long j2 = v.x;
                    if (j2 == -9223372036854775807L) {
                        j2 = v.n;
                    }
                    if (j2 > d) {
                        long s = rv9Var.s();
                        if (s > d) {
                            rv9Var.m(Math.max(d, rv9Var.t() + 1));
                            rv9[] rv9VarArr = dj2Var.E;
                            int length2 = rv9VarArr.length;
                            int i3 = 0;
                            while (i3 < length2) {
                                rv9 rv9Var2 = rv9VarArr[i3];
                                rv9Var2.m(Math.max(d, rv9Var2.t() + 1));
                                i3++;
                                i2 = i2;
                            }
                            i = i2;
                            dj2Var.h.C(d, dj2Var.a, s);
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
