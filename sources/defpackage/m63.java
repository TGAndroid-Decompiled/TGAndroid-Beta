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
public final class m63 implements bv6, uaa {
    public static final Pattern T = Pattern.compile("CC([1-4])=(.+)");
    public static final Pattern U = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    public final kp F;
    public final wr3 G;
    public av6 H;
    public nr2 K;
    public i63 L;
    public int M;
    public List N;
    public boolean P;
    public long Q;
    public final long R;
    public boolean S;
    public final int a;
    public final uy6 b;
    public final m5c c;
    public final zr3 d;
    public final w9f e;
    public final hba f;
    public final long h;
    public final vb6 n;
    public final vy6 r;
    public final l4c s;
    public final l63[] w;
    public final zh7 x;
    public final ii8 y;
    public boolean O = true;
    public ei2[] I = new ei2[0];
    public q54[] J = new q54[0];
    public final IdentityHashMap E = new IdentityHashMap();

    public m63(int i, i63 i63Var, hba hbaVar, int i2, uy6 uy6Var, m5c m5cVar, zr3 zr3Var, wr3 wr3Var, w9f w9fVar, kp kpVar, long j, vb6 vb6Var, vy6 vy6Var, zh7 zh7Var, t05 t05Var, ki8 ki8Var) {
        String k;
        int i3;
        int[][] iArr;
        boolean[] zArr;
        ip4[][] ip4VarArr;
        ip4[] ip4VarArr2;
        cf3 g;
        Integer num;
        uy6 uy6Var2 = uy6Var;
        zr3 zr3Var2 = zr3Var;
        this.a = i;
        this.L = i63Var;
        this.f = hbaVar;
        this.M = i2;
        this.b = uy6Var2;
        this.c = m5cVar;
        this.d = zr3Var2;
        this.G = wr3Var;
        this.e = w9fVar;
        this.F = kpVar;
        this.h = j;
        this.n = vb6Var;
        this.r = vy6Var;
        this.x = zh7Var;
        boolean z = true;
        this.y = new ii8(i63Var, t05Var, vy6Var);
        int i4 = 0;
        zh7Var.getClass();
        mp5 mp5Var = op5.b;
        rb9 rb9Var = rb9.e;
        this.K = new nr2(rb9Var, rb9Var);
        t88 b = i63Var.b(i2);
        List list = b.d;
        this.N = list;
        List list2 = b.c;
        int size = list2.size();
        HashMap hashMap = new HashMap(rve.a(size));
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
            cf3 g2 = g("http://dashif.org/guidelines/trickmode", list3);
            g2 = g2 == null ? g("http://dashif.org/guidelines/trickmode", list4) : g2;
            int intValue = (g2 == null || (num = (Integer) hashMap.get(Long.valueOf(Long.parseLong(g2.b)))) == null || !b(eaVar, (ea) list2.get(num.intValue()))) ? i6 : num.intValue();
            if (intValue == i6 && (g = g("urn:mpeg:dash:adaptation-set-switching:2016", list4)) != null) {
                String str = g.b;
                String str2 = xec.a;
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
            int[] e = vse.e((Collection) arrayList.get(i8));
            iArr2[i8] = e;
            Arrays.sort(e);
        }
        boolean[] zArr2 = new boolean[size2];
        ip4[][] ip4VarArr3 = new ip4[size2];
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
                    if (!((ee9) list7.get(i12)).d.isEmpty()) {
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
                        cf3 cf3Var = (cf3) list8.get(i15);
                        zArr = zArr2;
                        ip4VarArr = ip4VarArr3;
                        if ("urn:scte:dash:cc:cea-608:2015".equals(cf3Var.a)) {
                            hp4 hp4Var = new hp4();
                            hp4Var.s = lh7.n("application/cea-608");
                            hp4Var.a = uv6.p(new StringBuilder(), eaVar2.a, ":cea608");
                            ip4VarArr2 = o(cf3Var, T, new ip4(hp4Var));
                            break;
                        } else if ("urn:scte:dash:cc:cea-708:2015".equals(cf3Var.a)) {
                            hp4 hp4Var2 = new hp4();
                            hp4Var2.s = lh7.n("application/cea-708");
                            hp4Var2.a = uv6.p(new StringBuilder(), eaVar2.a, ":cea708");
                            ip4VarArr2 = o(cf3Var, U, new ip4(hp4Var2));
                            break;
                        } else {
                            i15++;
                            ip4VarArr3 = ip4VarArr;
                            zArr2 = zArr;
                        }
                    }
                    i13++;
                    iArr4 = iArr5;
                } else {
                    zArr = zArr2;
                    ip4VarArr = ip4VarArr3;
                    ip4VarArr2 = new ip4[0];
                    break;
                }
            }
            ip4VarArr[i9] = ip4VarArr2;
            i10 += ip4VarArr2.length;
            i9++;
            ip4VarArr3 = ip4VarArr;
            iArr2 = iArr;
            zArr2 = zArr;
        }
        int[][] iArr6 = iArr2;
        boolean[] zArr3 = zArr2;
        ip4[][] ip4VarArr4 = ip4VarArr3;
        int size3 = list.size() + i10 + size2;
        k4c[] k4cVarArr = new k4c[size3];
        l63[] l63VarArr = new l63[size3];
        int i16 = 0;
        int i17 = 0;
        while (i17 < size2) {
            int[] iArr7 = iArr6[i17];
            ArrayList arrayList3 = new ArrayList();
            for (int i18 : iArr7) {
                arrayList3.addAll(((ea) list2.get(i18)).c);
            }
            int size4 = arrayList3.size();
            ip4[] ip4VarArr5 = new ip4[size4];
            int i19 = 0;
            while (i19 < size4) {
                int i20 = size2;
                ip4 ip4Var = ((ee9) arrayList3.get(i19)).a;
                int i21 = i16;
                hp4 a = ip4Var.a();
                a.W = zr3Var2.x(ip4Var);
                ip4VarArr5[i19] = new ip4(a);
                i19++;
                size2 = i20;
                i16 = i21;
            }
            int i22 = size2;
            int i23 = i16;
            ea eaVar3 = (ea) list2.get(iArr7[0]);
            long j2 = eaVar3.a;
            if (j2 != -1) {
                k = Long.toString(j2);
            } else {
                k = ck9.k(i17, "unset:");
            }
            int i24 = i23 + 1;
            if (zArr3[i17]) {
                i3 = i23 + 2;
            } else {
                i3 = i24;
                i24 = -1;
            }
            int i25 = ip4VarArr4[i17].length != 0 ? i3 : -1;
            k(uy6Var2, ip4VarArr5);
            List list9 = list2;
            k4cVarArr[i23] = new k4c(k, ip4VarArr5);
            int i26 = i23;
            l63VarArr[i26] = new l63(eaVar3.b, 0, iArr7, i23, i24, i25, ip4VarArr4[i17].length, -1, null);
            int i27 = -1;
            if (i24 != -1) {
                String o = me4.o(k, ":emsg");
                hp4 hp4Var3 = new hp4();
                hp4Var3.a = o;
                hp4Var3.s = lh7.n("application/x-emsg");
                hp4Var3.m = k;
                ip4[] ip4VarArr6 = new ip4[z3];
                ip4VarArr6[0] = new ip4(hp4Var3);
                k4cVarArr[i24] = new k4c(o, ip4VarArr6);
                l63 l63Var = new l63(5, 1, iArr7, i26, -1, -1, -1, -1, null);
                i26 = i26;
                l63VarArr[i24] = l63Var;
                i27 = -1;
            }
            if (i25 != i27) {
                ip4[] ip4VarArr7 = ip4VarArr4[i17];
                k(uy6Var2, ip4VarArr7);
                int i28 = 0;
                while (i28 < ip4VarArr7.length) {
                    ip4 ip4Var2 = ip4VarArr7[i28];
                    ip4[] ip4VarArr8 = ip4VarArr4[i17];
                    hp4 a2 = ip4Var2.a();
                    a2.m = k;
                    int i29 = i26;
                    ip4VarArr8[i28] = new ip4(a2);
                    l63VarArr[i25] = new l63(3, 1, iArr7, i29, -1, -1, -1, -1, ip4Var2);
                    k4cVarArr[i25] = new k4c(k + ":cc:" + i28, ip4VarArr4[i17][i28]);
                    i25++;
                    i28++;
                    i26 = i29;
                }
                i3 += ip4VarArr7.length;
            }
            i16 = i3;
            i17++;
            size2 = i22;
            uy6Var2 = uy6Var;
            zr3Var2 = zr3Var;
            list2 = list9;
            z3 = true;
        }
        int i30 = 0;
        while (i30 < list.size()) {
            r54 r54Var = (r54) list.get(i30);
            hp4 hp4Var4 = new hp4();
            hp4Var4.a = r54Var.a();
            hp4Var4.s = lh7.n("application/x-emsg");
            k4cVarArr[i16] = new k4c(r54Var.a() + ":" + i30, new ip4(hp4Var4));
            l63VarArr[i16] = new l63(5, 2, new int[0], -1, -1, -1, -1, i30, null);
            i30++;
            i16++;
        }
        Pair create = Pair.create(new l4c(k4cVarArr), l63VarArr);
        this.s = (l4c) create.first;
        this.w = (l63[]) create.second;
        this.R = Long.MIN_VALUE;
    }

    public static boolean b(ea eaVar, ea eaVar2) {
        int i = eaVar.b;
        List list = eaVar.c;
        int i2 = eaVar2.b;
        List list2 = eaVar2.c;
        if (i == i2) {
            if (!list.isEmpty() && !list2.isEmpty()) {
                ip4 ip4Var = ((ee9) list.get(0)).a;
                ip4 ip4Var2 = ((ee9) list2.get(0)).a;
                int i3 = ip4Var.f & (-16385);
                int i4 = ip4Var2.f & (-16385);
                if (Objects.equals(ip4Var.d, ip4Var2.d) && i3 == i4) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public static cf3 g(String str, List list) {
        for (int i = 0; i < list.size(); i++) {
            cf3 cf3Var = (cf3) list.get(i);
            if (str.equals(cf3Var.a)) {
                return cf3Var;
            }
        }
        return null;
    }

    public static void k(uy6 uy6Var, ip4[] ip4VarArr) {
        String str;
        for (int i = 0; i < ip4VarArr.length; i++) {
            ip4 ip4Var = ip4VarArr[i];
            o31 o31Var = (o31) uy6Var.c;
            if (o31Var.b && ((rlf) o31Var.c).j(ip4Var)) {
                hp4 a = ip4Var.a();
                String str2 = ip4Var.l;
                a.s = lh7.n("application/x-media3-cues");
                a.T = ((rlf) o31Var.c).y(ip4Var);
                StringBuilder sb = new StringBuilder();
                sb.append(ip4Var.t);
                if (str2 != null) {
                    str = " ".concat(str2);
                } else {
                    str = "";
                }
                sb.append(str);
                a.k = sb.toString();
                a.x = Long.MAX_VALUE;
                ip4Var = new ip4(a);
            }
            ip4VarArr[i] = ip4Var;
        }
    }

    public static ip4[] o(cf3 cf3Var, Pattern pattern, ip4 ip4Var) {
        String str = cf3Var.b;
        if (str == null) {
            return new ip4[]{ip4Var};
        }
        String str2 = xec.a;
        String[] split = str.split(";", -1);
        ip4[] ip4VarArr = new ip4[split.length];
        for (int i = 0; i < split.length; i++) {
            Matcher matcher = pattern.matcher(split[i]);
            if (!matcher.matches()) {
                return new ip4[]{ip4Var};
            }
            int parseInt = Integer.parseInt(matcher.group(1));
            hp4 a = ip4Var.a();
            a.a = ip4Var.a + ":" + parseInt;
            a.S = parseInt;
            a.d = matcher.group(2);
            ip4VarArr[i] = new ip4(a);
        }
        return ip4VarArr;
    }

    @Override
    public final long c(defpackage.n74[] r37, boolean[] r38, defpackage.jv9[] r39, boolean[] r40, long r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m63.c(n74[], boolean[], jv9[], boolean[], long):long");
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
    public final void f(vaa vaaVar) {
        this.H.f(this);
    }

    @Override
    public final long h() {
        return this.K.h();
    }

    public final int i(int[] iArr, int i) {
        int i2 = iArr[i];
        if (i2 != -1) {
            l63[] l63VarArr = this.w;
            int i3 = l63VarArr[i2].e;
            for (int i4 = 0; i4 < iArr.length; i4++) {
                int i5 = iArr[i4];
                if (i5 == i3 && l63VarArr[i5].c == 0) {
                    return i4;
                }
            }
        }
        return -1;
    }

    @Override
    public final long j(long r19, defpackage.l1a r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m63.j(long, l1a):long");
    }

    @Override
    public final void l() {
        this.n.g();
    }

    @Override
    public final long m(long j) {
        long j2;
        int i;
        pg0 pg0Var;
        boolean z;
        boolean J;
        int i2;
        boolean z2;
        pg0 pg0Var2;
        ei2[] ei2VarArr = this.I;
        int length = ei2VarArr.length;
        boolean z3 = false;
        int i3 = 0;
        while (i3 < length) {
            ei2 ei2Var = ei2VarArr[i3];
            hv9[] hv9VarArr = ei2Var.E;
            hv9 hv9Var = ei2Var.y;
            vy6 vy6Var = ei2Var.r;
            ?? r14 = ei2Var.w;
            ei2Var.K = j;
            ei2Var.N = z3;
            ei2Var.O = z3;
            if (ei2Var.y()) {
                ei2Var.J = j;
                z2 = z3;
                i = i3;
            } else {
                ?? r15 = z3;
                while (true) {
                    if (r15 < r14.size()) {
                        pg0Var = (pg0) r14.get(r15);
                        int i4 = (pg0Var.h > j ? 1 : (pg0Var.h == j ? 0 : -1));
                        i = i3;
                        if (i4 == 0 && pg0Var.w == -9223372036854775807L) {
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
                pg0Var = null;
                if (pg0Var != null) {
                    J = hv9Var.I(pg0Var.e(0));
                } else {
                    long h = ei2Var.h();
                    if (h != Long.MIN_VALUE && j >= h) {
                        z = false;
                    } else {
                        z = true;
                    }
                    J = hv9Var.J(j, z);
                }
                if (J && (pg0Var2 = ei2Var.M) != null) {
                    i2 = 0;
                    if (pg0Var2.e(0) <= hv9Var.v()) {
                        J = false;
                    }
                } else {
                    i2 = 0;
                }
                if (J) {
                    ei2Var.L = ei2Var.B(hv9Var.v(), i2);
                    for (hv9 hv9Var2 : hv9VarArr) {
                        hv9Var2.J(j, true);
                    }
                } else {
                    ei2Var.J = j;
                    ei2Var.S = false;
                    r14.clear();
                    ei2Var.L = 0;
                    if (vy6Var.Z()) {
                        hv9Var.l();
                        for (hv9 hv9Var3 : hv9VarArr) {
                            hv9Var3.l();
                        }
                        vy6Var.u();
                    } else {
                        vy6Var.d = null;
                        z2 = false;
                        hv9Var.G(false);
                        for (hv9 hv9Var4 : ei2Var.E) {
                            hv9Var4.G(false);
                        }
                    }
                }
                z2 = false;
            }
            i3 = i + 1;
            z3 = z2;
        }
        q54[] q54VarArr = this.J;
        int length2 = q54VarArr.length;
        for (int i5 = z3; i5 < length2; i5++) {
            q54 q54Var = q54VarArr[i5];
            int b = xec.b(q54Var.c, j, true);
            q54Var.h = b;
            if (q54Var.d && b == q54Var.c.length) {
                j2 = j;
            } else {
                j2 = -9223372036854775807L;
            }
            q54Var.n = j2;
        }
        return j;
    }

    @Override
    public final void n(long j) {
        ei2[] ei2VarArr;
        for (ei2 ei2Var : this.I) {
            hv9 hv9Var = ei2Var.y;
            if (!ei2Var.y()) {
                int i = hv9Var.q;
                hv9Var.k(j, true);
                int i2 = hv9Var.q;
                if (i2 > i) {
                    long r = hv9Var.r();
                    int i3 = 0;
                    while (true) {
                        hv9[] hv9VarArr = ei2Var.E;
                        if (i3 >= hv9VarArr.length) {
                            break;
                        }
                        hv9VarArr[i3].k(r, ei2Var.d[i3]);
                        i3++;
                    }
                }
                int min = Math.min(ei2Var.B(i2, 0), ei2Var.L);
                if (min > 0) {
                    xec.Y(0, min, ei2Var.w);
                    ei2Var.L -= min;
                }
            }
        }
    }

    @Override
    public final long p() {
        ei2[] ei2VarArr;
        if (this.S) {
            boolean z = false;
            for (ei2 ei2Var : this.I) {
                ei2Var.getClass();
                try {
                    boolean z2 = ei2Var.O;
                    ei2Var.O = false;
                    z |= z2;
                } catch (Throwable th) {
                    ei2Var.O = false;
                    throw th;
                }
            }
            ei2[] ei2VarArr2 = this.I;
            int length = ei2VarArr2.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    if (ei2VarArr2[i].z()) {
                        break;
                    }
                    i++;
                } else {
                    this.S = false;
                    for (ei2 ei2Var2 : this.I) {
                        ei2Var2.Q = false;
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
    public final void q(av6 av6Var, long j) {
        this.H = av6Var;
        av6Var.a(this);
    }

    @Override
    public final l4c r() {
        return this.s;
    }

    @Override
    public final boolean s(bc6 bc6Var) {
        return this.K.s(bc6Var);
    }

    @Override
    public final long t() {
        return this.K.t();
    }

    @Override
    public final void u(long j) {
        int i;
        ei2[] ei2VarArr = this.I;
        int length = ei2VarArr.length;
        int i2 = 0;
        while (i2 < length) {
            ei2 ei2Var = ei2VarArr[i2];
            if (!ei2Var.r.Z()) {
                long d = this.L.d(this.M);
                hv9 hv9Var = ei2Var.y;
                yye.p(!ei2Var.r.Z());
                if (!ei2Var.y() && d != -9223372036854775807L && !ei2Var.w.isEmpty()) {
                    pg0 w = ei2Var.w();
                    long j2 = w.x;
                    if (j2 == -9223372036854775807L) {
                        j2 = w.n;
                    }
                    if (j2 > d) {
                        long s = hv9Var.s();
                        if (s > d) {
                            hv9Var.m(Math.max(d, hv9Var.t() + 1));
                            hv9[] hv9VarArr = ei2Var.E;
                            int length2 = hv9VarArr.length;
                            int i3 = 0;
                            while (i3 < length2) {
                                hv9 hv9Var2 = hv9VarArr[i3];
                                hv9Var2.m(Math.max(d, hv9Var2.t() + 1));
                                i3++;
                                i2 = i2;
                            }
                            i = i2;
                            ei2Var.h.B(d, ei2Var.a, s);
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
