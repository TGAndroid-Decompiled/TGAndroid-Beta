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
public final class d83 implements vx6, uda {
    public static final Pattern T = Pattern.compile("CC([1-4])=(.+)");
    public static final Pattern U = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    public final xp F;
    public final ot3 G;
    public ux6 H;
    public at2 K;
    public z73 L;
    public int M;
    public List N;
    public boolean P;
    public long Q;
    public final long R;
    public boolean S;
    public final int a;
    public final bj2 b;
    public final t8c c;
    public final rt3 d;
    public final qdf e;
    public final hea f;
    public final long h;
    public final se6 n;
    public final p17 r;
    public final s7c s;
    public final c83[] w;
    public final xk7 x;
    public final ml8 y;
    public boolean O = true;
    public mj2[] I = new mj2[0];
    public j74[] J = new j74[0];
    public final IdentityHashMap E = new IdentityHashMap();

    public d83(int i, z73 z73Var, hea heaVar, int i2, bj2 bj2Var, t8c t8cVar, rt3 rt3Var, ot3 ot3Var, qdf qdfVar, xp xpVar, long j, se6 se6Var, p17 p17Var, xk7 xk7Var, rfd rfdVar, ol8 ol8Var) {
        String j2;
        int i3;
        int[][] iArr;
        boolean[] zArr;
        er4[][] er4VarArr;
        er4[] er4VarArr2;
        tg3 g;
        Integer num;
        bj2 bj2Var2 = bj2Var;
        rt3 rt3Var2 = rt3Var;
        this.a = i;
        this.L = z73Var;
        this.f = heaVar;
        this.M = i2;
        this.b = bj2Var2;
        this.c = t8cVar;
        this.d = rt3Var2;
        this.G = ot3Var;
        this.e = qdfVar;
        this.F = xpVar;
        this.h = j;
        this.n = se6Var;
        this.r = p17Var;
        this.x = xk7Var;
        boolean z = true;
        this.y = new ml8(z73Var, rfdVar, p17Var);
        int i4 = 0;
        xk7Var.getClass();
        is5 is5Var = ks5.b;
        te9 te9Var = te9.e;
        this.K = new at2(te9Var, te9Var);
        vb8 b = z73Var.b(i2);
        List list = b.d;
        this.N = list;
        List list2 = b.c;
        int size = list2.size();
        HashMap hashMap = new HashMap(tze.a(size));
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
            tg3 g2 = g("http://dashif.org/guidelines/trickmode", list3);
            g2 = g2 == null ? g("http://dashif.org/guidelines/trickmode", list4) : g2;
            int intValue = (g2 == null || (num = (Integer) hashMap.get(Long.valueOf(Long.parseLong(g2.b)))) == null || !b(faVar, (fa) list2.get(num.intValue()))) ? i6 : num.intValue();
            if (intValue == i6 && (g = g("urn:mpeg:dash:adaptation-set-switching:2016", list4)) != null) {
                String str = g.b;
                String str2 = hic.a;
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
            int[] e = twe.e((Collection) arrayList.get(i8));
            iArr2[i8] = e;
            Arrays.sort(e);
        }
        boolean[] zArr2 = new boolean[size2];
        er4[][] er4VarArr3 = new er4[size2];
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
                    if (!((fh9) list7.get(i12)).d.isEmpty()) {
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
                        tg3 tg3Var = (tg3) list8.get(i15);
                        zArr = zArr2;
                        er4VarArr = er4VarArr3;
                        if ("urn:scte:dash:cc:cea-608:2015".equals(tg3Var.a)) {
                            dr4 dr4Var = new dr4();
                            dr4Var.s = jk7.n("application/cea-608");
                            dr4Var.a = x07.p(new StringBuilder(), faVar2.a, ":cea608");
                            er4VarArr2 = p(tg3Var, T, new er4(dr4Var));
                            break;
                        } else if ("urn:scte:dash:cc:cea-708:2015".equals(tg3Var.a)) {
                            dr4 dr4Var2 = new dr4();
                            dr4Var2.s = jk7.n("application/cea-708");
                            dr4Var2.a = x07.p(new StringBuilder(), faVar2.a, ":cea708");
                            er4VarArr2 = p(tg3Var, U, new er4(dr4Var2));
                            break;
                        } else {
                            i15++;
                            er4VarArr3 = er4VarArr;
                            zArr2 = zArr;
                        }
                    }
                    i13++;
                    iArr4 = iArr5;
                } else {
                    zArr = zArr2;
                    er4VarArr = er4VarArr3;
                    er4VarArr2 = new er4[0];
                    break;
                }
            }
            er4VarArr[i9] = er4VarArr2;
            i10 += er4VarArr2.length;
            i9++;
            er4VarArr3 = er4VarArr;
            iArr2 = iArr;
            zArr2 = zArr;
        }
        int[][] iArr6 = iArr2;
        boolean[] zArr3 = zArr2;
        er4[][] er4VarArr4 = er4VarArr3;
        int size3 = list.size() + i10 + size2;
        r7c[] r7cVarArr = new r7c[size3];
        c83[] c83VarArr = new c83[size3];
        int i16 = 0;
        int i17 = 0;
        while (i17 < size2) {
            int[] iArr7 = iArr6[i17];
            ArrayList arrayList3 = new ArrayList();
            for (int i18 : iArr7) {
                arrayList3.addAll(((fa) list2.get(i18)).c);
            }
            int size4 = arrayList3.size();
            er4[] er4VarArr5 = new er4[size4];
            int i19 = 0;
            while (i19 < size4) {
                int i20 = size2;
                er4 er4Var = ((fh9) arrayList3.get(i19)).a;
                int i21 = i16;
                dr4 a = er4Var.a();
                a.W = rt3Var2.x(er4Var);
                er4VarArr5[i19] = new er4(a);
                i19++;
                size2 = i20;
                i16 = i21;
            }
            int i22 = size2;
            int i23 = i16;
            fa faVar3 = (fa) list2.get(iArr7[0]);
            long j3 = faVar3.a;
            if (j3 != -1) {
                j2 = Long.toString(j3);
            } else {
                j2 = ep9.j(i17, "unset:");
            }
            int i24 = i23 + 1;
            if (zArr3[i17]) {
                i3 = i23 + 2;
            } else {
                i3 = i24;
                i24 = -1;
            }
            int i25 = er4VarArr4[i17].length != 0 ? i3 : -1;
            m(bj2Var2, er4VarArr5);
            List list9 = list2;
            r7cVarArr[i23] = new r7c(j2, er4VarArr5);
            int i26 = i23;
            c83VarArr[i26] = new c83(faVar3.b, 0, iArr7, i23, i24, i25, er4VarArr4[i17].length, -1, null);
            int i27 = -1;
            if (i24 != -1) {
                String o = en4.o(j2, ":emsg");
                dr4 dr4Var3 = new dr4();
                dr4Var3.a = o;
                dr4Var3.s = jk7.n("application/x-emsg");
                dr4Var3.m = j2;
                er4[] er4VarArr6 = new er4[z3];
                er4VarArr6[0] = new er4(dr4Var3);
                r7cVarArr[i24] = new r7c(o, er4VarArr6);
                c83 c83Var = new c83(5, 1, iArr7, i26, -1, -1, -1, -1, null);
                i26 = i26;
                c83VarArr[i24] = c83Var;
                i27 = -1;
            }
            if (i25 != i27) {
                er4[] er4VarArr7 = er4VarArr4[i17];
                m(bj2Var2, er4VarArr7);
                int i28 = 0;
                while (i28 < er4VarArr7.length) {
                    er4 er4Var2 = er4VarArr7[i28];
                    er4[] er4VarArr8 = er4VarArr4[i17];
                    dr4 a2 = er4Var2.a();
                    a2.m = j2;
                    int i29 = i26;
                    er4VarArr8[i28] = new er4(a2);
                    c83VarArr[i25] = new c83(3, 1, iArr7, i29, -1, -1, -1, -1, er4Var2);
                    r7cVarArr[i25] = new r7c(j2 + ":cc:" + i28, er4VarArr4[i17][i28]);
                    i25++;
                    i28++;
                    i26 = i29;
                }
                i3 += er4VarArr7.length;
            }
            i16 = i3;
            i17++;
            size2 = i22;
            bj2Var2 = bj2Var;
            rt3Var2 = rt3Var;
            list2 = list9;
            z3 = true;
        }
        int i30 = 0;
        while (i30 < list.size()) {
            k74 k74Var = (k74) list.get(i30);
            dr4 dr4Var4 = new dr4();
            dr4Var4.a = k74Var.a();
            dr4Var4.s = jk7.n("application/x-emsg");
            r7cVarArr[i16] = new r7c(k74Var.a() + ":" + i30, new er4(dr4Var4));
            c83VarArr[i16] = new c83(5, 2, new int[0], -1, -1, -1, -1, i30, null);
            i30++;
            i16++;
        }
        Pair create = Pair.create(new s7c(r7cVarArr), c83VarArr);
        this.s = (s7c) create.first;
        this.w = (c83[]) create.second;
        this.R = Long.MIN_VALUE;
    }

    public static boolean b(fa faVar, fa faVar2) {
        int i = faVar.b;
        List list = faVar.c;
        int i2 = faVar2.b;
        List list2 = faVar2.c;
        if (i == i2) {
            if (!list.isEmpty() && !list2.isEmpty()) {
                er4 er4Var = ((fh9) list.get(0)).a;
                er4 er4Var2 = ((fh9) list2.get(0)).a;
                int i3 = er4Var.f & (-16385);
                int i4 = er4Var2.f & (-16385);
                if (Objects.equals(er4Var.d, er4Var2.d) && i3 == i4) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public static tg3 g(String str, List list) {
        for (int i = 0; i < list.size(); i++) {
            tg3 tg3Var = (tg3) list.get(i);
            if (str.equals(tg3Var.a)) {
                return tg3Var;
            }
        }
        return null;
    }

    public static void m(bj2 bj2Var, er4[] er4VarArr) {
        String str;
        for (int i = 0; i < er4VarArr.length; i++) {
            er4 er4Var = er4VarArr[i];
            m41 m41Var = (m41) bj2Var.c;
            if (m41Var.b && ((lpf) m41Var.c).k(er4Var)) {
                dr4 a = er4Var.a();
                String str2 = er4Var.l;
                a.s = jk7.n("application/x-media3-cues");
                a.T = ((lpf) m41Var.c).B(er4Var);
                StringBuilder sb = new StringBuilder();
                sb.append(er4Var.t);
                if (str2 != null) {
                    str = " ".concat(str2);
                } else {
                    str = "";
                }
                sb.append(str);
                a.k = sb.toString();
                a.x = Long.MAX_VALUE;
                er4Var = new er4(a);
            }
            er4VarArr[i] = er4Var;
        }
    }

    public static er4[] p(tg3 tg3Var, Pattern pattern, er4 er4Var) {
        String str = tg3Var.b;
        if (str == null) {
            return new er4[]{er4Var};
        }
        String str2 = hic.a;
        String[] split = str.split(";", -1);
        er4[] er4VarArr = new er4[split.length];
        for (int i = 0; i < split.length; i++) {
            Matcher matcher = pattern.matcher(split[i]);
            if (!matcher.matches()) {
                return new er4[]{er4Var};
            }
            int parseInt = Integer.parseInt(matcher.group(1));
            dr4 a = er4Var.a();
            a.a = er4Var.a + ":" + parseInt;
            a.S = parseInt;
            a.d = matcher.group(2);
            er4VarArr[i] = new er4(a);
        }
        return er4VarArr;
    }

    @Override
    public final long c(defpackage.g94[] r37, boolean[] r38, defpackage.ky9[] r39, boolean[] r40, long r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d83.c(g94[], boolean[], ky9[], boolean[], long):long");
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
    public final long h(long r19, defpackage.l4a r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d83.h(long, l4a):long");
    }

    public final int i(int[] iArr, int i) {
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
        mj2[] mj2VarArr = this.I;
        int length = mj2VarArr.length;
        boolean z3 = false;
        int i3 = 0;
        while (i3 < length) {
            mj2 mj2Var = mj2VarArr[i3];
            iy9[] iy9VarArr = mj2Var.E;
            iy9 iy9Var = mj2Var.y;
            p17 p17Var = mj2Var.r;
            ?? r14 = mj2Var.w;
            mj2Var.K = j;
            mj2Var.N = z3;
            mj2Var.O = z3;
            if (mj2Var.y()) {
                mj2Var.J = j;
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
                    J = iy9Var.I(oh0Var.d(0));
                } else {
                    long e = mj2Var.e();
                    if (e != Long.MIN_VALUE && j >= e) {
                        z = false;
                    } else {
                        z = true;
                    }
                    J = iy9Var.J(j, z);
                }
                if (J && (oh0Var2 = mj2Var.M) != null) {
                    i2 = 0;
                    if (oh0Var2.d(0) <= iy9Var.v()) {
                        J = false;
                    }
                } else {
                    i2 = 0;
                }
                if (J) {
                    mj2Var.L = mj2Var.B(iy9Var.v(), i2);
                    for (iy9 iy9Var2 : iy9VarArr) {
                        iy9Var2.J(j, true);
                    }
                } else {
                    mj2Var.J = j;
                    mj2Var.S = false;
                    r14.clear();
                    mj2Var.L = 0;
                    if (p17Var.Z()) {
                        iy9Var.l();
                        for (iy9 iy9Var3 : iy9VarArr) {
                            iy9Var3.l();
                        }
                        p17Var.w();
                    } else {
                        p17Var.d = null;
                        z2 = false;
                        iy9Var.G(false);
                        for (iy9 iy9Var4 : mj2Var.E) {
                            iy9Var4.G(false);
                        }
                    }
                }
                z2 = false;
            }
            i3 = i + 1;
            z3 = z2;
        }
        j74[] j74VarArr = this.J;
        int length2 = j74VarArr.length;
        for (int i5 = z3; i5 < length2; i5++) {
            j74 j74Var = j74VarArr[i5];
            int b = hic.b(j74Var.c, j, true);
            j74Var.h = b;
            if (j74Var.d && b == j74Var.c.length) {
                j2 = j;
            } else {
                j2 = -9223372036854775807L;
            }
            j74Var.n = j2;
        }
        return j;
    }

    @Override
    public final void l(long j) {
        mj2[] mj2VarArr;
        for (mj2 mj2Var : this.I) {
            iy9 iy9Var = mj2Var.y;
            if (!mj2Var.y()) {
                int i = iy9Var.q;
                iy9Var.k(j, true);
                int i2 = iy9Var.q;
                if (i2 > i) {
                    long r = iy9Var.r();
                    int i3 = 0;
                    while (true) {
                        iy9[] iy9VarArr = mj2Var.E;
                        if (i3 >= iy9VarArr.length) {
                            break;
                        }
                        iy9VarArr[i3].k(r, mj2Var.d[i3]);
                        i3++;
                    }
                }
                int min = Math.min(mj2Var.B(i2, 0), mj2Var.L);
                if (min > 0) {
                    hic.Y(0, min, mj2Var.w);
                    mj2Var.L -= min;
                }
            }
        }
    }

    @Override
    public final long n() {
        mj2[] mj2VarArr;
        if (this.S) {
            boolean z = false;
            for (mj2 mj2Var : this.I) {
                mj2Var.getClass();
                try {
                    boolean z2 = mj2Var.O;
                    mj2Var.O = false;
                    z |= z2;
                } catch (Throwable th) {
                    mj2Var.O = false;
                    throw th;
                }
            }
            mj2[] mj2VarArr2 = this.I;
            int length = mj2VarArr2.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    if (mj2VarArr2[i].z()) {
                        break;
                    }
                    i++;
                } else {
                    this.S = false;
                    for (mj2 mj2Var2 : this.I) {
                        mj2Var2.Q = false;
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
    public final void o(ux6 ux6Var, long j) {
        this.H = ux6Var;
        ux6Var.a(this);
    }

    @Override
    public final s7c q() {
        return this.s;
    }

    @Override
    public final boolean r(ye6 ye6Var) {
        return this.K.r(ye6Var);
    }

    @Override
    public final long s() {
        return this.K.s();
    }

    @Override
    public final void t(vda vdaVar) {
        this.H.t(this);
    }

    @Override
    public final void u(long j) {
        int i;
        mj2[] mj2VarArr = this.I;
        int length = mj2VarArr.length;
        int i2 = 0;
        while (i2 < length) {
            mj2 mj2Var = mj2VarArr[i2];
            if (!mj2Var.r.Z()) {
                long d = this.L.d(this.M);
                iy9 iy9Var = mj2Var.y;
                v2f.p(!mj2Var.r.Z());
                if (!mj2Var.y() && d != -9223372036854775807L && !mj2Var.w.isEmpty()) {
                    oh0 v = mj2Var.v();
                    long j2 = v.x;
                    if (j2 == -9223372036854775807L) {
                        j2 = v.n;
                    }
                    if (j2 > d) {
                        long s = iy9Var.s();
                        if (s > d) {
                            iy9Var.m(Math.max(d, iy9Var.t() + 1));
                            iy9[] iy9VarArr = mj2Var.E;
                            int length2 = iy9VarArr.length;
                            int i3 = 0;
                            while (i3 < length2) {
                                iy9 iy9Var2 = iy9VarArr[i3];
                                iy9Var2.m(Math.max(d, iy9Var2.t() + 1));
                                i3++;
                                i2 = i2;
                            }
                            i = i2;
                            mj2Var.h.B(d, mj2Var.a, s);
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
