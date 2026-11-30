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
public final class p63 implements ew6, aca {
    public static final Pattern T = Pattern.compile("CC([1-4])=(.+)");
    public static final Pattern U = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    public final kp F;
    public final zr3 G;
    public dw6 H;
    public or2 K;
    public l63 L;
    public int M;
    public List N;
    public boolean P;
    public long Q;
    public final long R;
    public boolean S;
    public final int a;
    public final vz6 b;
    public final t6c c;
    public final cs3 d;
    public final obf e;
    public final nca f;
    public final long h;
    public final zc6 n;
    public final wz6 r;
    public final s5c s;
    public final o63[] w;
    public final cj7 x;
    public final qj8 y;
    public boolean O = true;
    public fi2[] I = new fi2[0];
    public s54[] J = new s54[0];
    public final IdentityHashMap E = new IdentityHashMap();

    public p63(int i, l63 l63Var, nca ncaVar, int i2, vz6 vz6Var, t6c t6cVar, cs3 cs3Var, zr3 zr3Var, obf obfVar, kp kpVar, long j, zc6 zc6Var, wz6 wz6Var, cj7 cj7Var, o15 o15Var, sj8 sj8Var) {
        String j2;
        int i3;
        int[][] iArr;
        boolean[] zArr;
        np4[][] np4VarArr;
        np4[] np4VarArr2;
        ff3 g;
        Integer num;
        vz6 vz6Var2 = vz6Var;
        cs3 cs3Var2 = cs3Var;
        this.a = i;
        this.L = l63Var;
        this.f = ncaVar;
        this.M = i2;
        this.b = vz6Var2;
        this.c = t6cVar;
        this.d = cs3Var2;
        this.G = zr3Var;
        this.e = obfVar;
        this.F = kpVar;
        this.h = j;
        this.n = zc6Var;
        this.r = wz6Var;
        this.x = cj7Var;
        boolean z = true;
        this.y = new qj8(l63Var, o15Var, wz6Var);
        int i4 = 0;
        cj7Var.getClass();
        qq5 qq5Var = sq5.b;
        yc9 yc9Var = yc9.e;
        this.K = new or2(yc9Var, yc9Var);
        aa8 b = l63Var.b(i2);
        List list = b.d;
        this.N = list;
        List list2 = b.c;
        int size = list2.size();
        HashMap hashMap = new HashMap(qxe.a(size));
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
            ff3 g2 = g("http://dashif.org/guidelines/trickmode", list3);
            g2 = g2 == null ? g("http://dashif.org/guidelines/trickmode", list4) : g2;
            int intValue = (g2 == null || (num = (Integer) hashMap.get(Long.valueOf(Long.parseLong(g2.b)))) == null || !b(faVar, (fa) list2.get(num.intValue()))) ? i6 : num.intValue();
            if (intValue == i6 && (g = g("urn:mpeg:dash:adaptation-set-switching:2016", list4)) != null) {
                String str = g.b;
                String str2 = egc.a;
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
            int[] e = que.e((Collection) arrayList.get(i8));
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
                    if (!((lf9) list7.get(i12)).d.isEmpty()) {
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
                        ff3 ff3Var = (ff3) list8.get(i15);
                        zArr = zArr2;
                        np4VarArr = np4VarArr3;
                        if ("urn:scte:dash:cc:cea-608:2015".equals(ff3Var.a)) {
                            mp4 mp4Var = new mp4();
                            mp4Var.s = oi7.n("application/cea-608");
                            mp4Var.a = uv6.q(new StringBuilder(), faVar2.a, ":cea608");
                            np4VarArr2 = u(ff3Var, T, new np4(mp4Var));
                            break;
                        } else if ("urn:scte:dash:cc:cea-708:2015".equals(ff3Var.a)) {
                            mp4 mp4Var2 = new mp4();
                            mp4Var2.s = oi7.n("application/cea-708");
                            mp4Var2.a = uv6.q(new StringBuilder(), faVar2.a, ":cea708");
                            np4VarArr2 = u(ff3Var, U, new np4(mp4Var2));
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
        r5c[] r5cVarArr = new r5c[size3];
        o63[] o63VarArr = new o63[size3];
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
                np4 np4Var = ((lf9) arrayList3.get(i19)).a;
                int i21 = i16;
                mp4 a = np4Var.a();
                a.W = cs3Var2.x(np4Var);
                np4VarArr5[i19] = new np4(a);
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
                j2 = jl9.j(i17, "unset:");
            }
            int i24 = i23 + 1;
            if (zArr3[i17]) {
                i3 = i23 + 2;
            } else {
                i3 = i24;
                i24 = -1;
            }
            int i25 = np4VarArr4[i17].length != 0 ? i3 : -1;
            n(vz6Var2, np4VarArr5);
            List list9 = list2;
            r5cVarArr[i23] = new r5c(j2, np4VarArr5);
            int i26 = i23;
            o63VarArr[i26] = new o63(faVar3.b, 0, iArr7, i23, i24, i25, np4VarArr4[i17].length, -1, null);
            int i27 = -1;
            if (i24 != -1) {
                String p = se4.p(j2, ":emsg");
                mp4 mp4Var3 = new mp4();
                mp4Var3.a = p;
                mp4Var3.s = oi7.n("application/x-emsg");
                mp4Var3.m = j2;
                np4[] np4VarArr6 = new np4[z3];
                np4VarArr6[0] = new np4(mp4Var3);
                r5cVarArr[i24] = new r5c(p, np4VarArr6);
                o63 o63Var = new o63(5, 1, iArr7, i26, -1, -1, -1, -1, null);
                i26 = i26;
                o63VarArr[i24] = o63Var;
                i27 = -1;
            }
            if (i25 != i27) {
                np4[] np4VarArr7 = np4VarArr4[i17];
                n(vz6Var2, np4VarArr7);
                int i28 = 0;
                while (i28 < np4VarArr7.length) {
                    np4 np4Var2 = np4VarArr7[i28];
                    np4[] np4VarArr8 = np4VarArr4[i17];
                    mp4 a2 = np4Var2.a();
                    a2.m = j2;
                    int i29 = i26;
                    np4VarArr8[i28] = new np4(a2);
                    o63VarArr[i25] = new o63(3, 1, iArr7, i29, -1, -1, -1, -1, np4Var2);
                    r5cVarArr[i25] = new r5c(j2 + ":cc:" + i28, np4VarArr4[i17][i28]);
                    i25++;
                    i28++;
                    i26 = i29;
                }
                i3 += np4VarArr7.length;
            }
            i16 = i3;
            i17++;
            size2 = i22;
            vz6Var2 = vz6Var;
            cs3Var2 = cs3Var;
            list2 = list9;
            z3 = true;
        }
        int i30 = 0;
        while (i30 < list.size()) {
            t54 t54Var = (t54) list.get(i30);
            mp4 mp4Var4 = new mp4();
            mp4Var4.a = t54Var.a();
            mp4Var4.s = oi7.n("application/x-emsg");
            r5cVarArr[i16] = new r5c(t54Var.a() + ":" + i30, new np4(mp4Var4));
            o63VarArr[i16] = new o63(5, 2, new int[0], -1, -1, -1, -1, i30, null);
            i30++;
            i16++;
        }
        Pair create = Pair.create(new s5c(r5cVarArr), o63VarArr);
        this.s = (s5c) create.first;
        this.w = (o63[]) create.second;
        this.R = Long.MIN_VALUE;
    }

    public static boolean b(fa faVar, fa faVar2) {
        int i = faVar.b;
        List list = faVar.c;
        int i2 = faVar2.b;
        List list2 = faVar2.c;
        if (i == i2) {
            if (!list.isEmpty() && !list2.isEmpty()) {
                np4 np4Var = ((lf9) list.get(0)).a;
                np4 np4Var2 = ((lf9) list2.get(0)).a;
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

    public static ff3 g(String str, List list) {
        for (int i = 0; i < list.size(); i++) {
            ff3 ff3Var = (ff3) list.get(i);
            if (str.equals(ff3Var.a)) {
                return ff3Var;
            }
        }
        return null;
    }

    public static void n(vz6 vz6Var, np4[] np4VarArr) {
        String str;
        for (int i = 0; i < np4VarArr.length; i++) {
            np4 np4Var = np4VarArr[i];
            o31 o31Var = (o31) vz6Var.c;
            if (o31Var.b && ((jnf) o31Var.c).j(np4Var)) {
                mp4 a = np4Var.a();
                String str2 = np4Var.l;
                a.s = oi7.n("application/x-media3-cues");
                a.T = ((jnf) o31Var.c).B(np4Var);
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

    public static np4[] u(ff3 ff3Var, Pattern pattern, np4 np4Var) {
        String str = ff3Var.b;
        if (str == null) {
            return new np4[]{np4Var};
        }
        String str2 = egc.a;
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
    public final long c(defpackage.p74[] r37, boolean[] r38, defpackage.rw9[] r39, boolean[] r40, long r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p63.c(p74[], boolean[], rw9[], boolean[], long):long");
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
    public final void h(bca bcaVar) {
        this.H.h(this);
    }

    @Override
    public final long i(long r19, defpackage.s2a r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p63.i(long, s2a):long");
    }

    public final int j(int[] iArr, int i) {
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
    public final void k() {
        this.n.g();
    }

    @Override
    public final long l(long j) {
        long j2;
        int i;
        pg0 pg0Var;
        boolean z;
        boolean J;
        int i2;
        boolean z2;
        pg0 pg0Var2;
        fi2[] fi2VarArr = this.I;
        int length = fi2VarArr.length;
        boolean z3 = false;
        int i3 = 0;
        while (i3 < length) {
            fi2 fi2Var = fi2VarArr[i3];
            pw9[] pw9VarArr = fi2Var.E;
            pw9 pw9Var = fi2Var.y;
            wz6 wz6Var = fi2Var.r;
            ?? r14 = fi2Var.w;
            fi2Var.K = j;
            fi2Var.N = z3;
            fi2Var.O = z3;
            if (fi2Var.y()) {
                fi2Var.J = j;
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
                    J = pw9Var.I(pg0Var.e(0));
                } else {
                    long f = fi2Var.f();
                    if (f != Long.MIN_VALUE && j >= f) {
                        z = false;
                    } else {
                        z = true;
                    }
                    J = pw9Var.J(j, z);
                }
                if (J && (pg0Var2 = fi2Var.M) != null) {
                    i2 = 0;
                    if (pg0Var2.e(0) <= pw9Var.v()) {
                        J = false;
                    }
                } else {
                    i2 = 0;
                }
                if (J) {
                    fi2Var.L = fi2Var.B(pw9Var.v(), i2);
                    for (pw9 pw9Var2 : pw9VarArr) {
                        pw9Var2.J(j, true);
                    }
                } else {
                    fi2Var.J = j;
                    fi2Var.S = false;
                    r14.clear();
                    fi2Var.L = 0;
                    if (wz6Var.X()) {
                        pw9Var.l();
                        for (pw9 pw9Var3 : pw9VarArr) {
                            pw9Var3.l();
                        }
                        wz6Var.v();
                    } else {
                        wz6Var.d = null;
                        z2 = false;
                        pw9Var.G(false);
                        for (pw9 pw9Var4 : fi2Var.E) {
                            pw9Var4.G(false);
                        }
                    }
                }
                z2 = false;
            }
            i3 = i + 1;
            z3 = z2;
        }
        s54[] s54VarArr = this.J;
        int length2 = s54VarArr.length;
        for (int i5 = z3; i5 < length2; i5++) {
            s54 s54Var = s54VarArr[i5];
            int b = egc.b(s54Var.c, j, true);
            s54Var.h = b;
            if (s54Var.d && b == s54Var.c.length) {
                j2 = j;
            } else {
                j2 = -9223372036854775807L;
            }
            s54Var.n = j2;
        }
        return j;
    }

    @Override
    public final void m(long j) {
        fi2[] fi2VarArr;
        for (fi2 fi2Var : this.I) {
            pw9 pw9Var = fi2Var.y;
            if (!fi2Var.y()) {
                int i = pw9Var.q;
                pw9Var.k(j, true);
                int i2 = pw9Var.q;
                if (i2 > i) {
                    long r = pw9Var.r();
                    int i3 = 0;
                    while (true) {
                        pw9[] pw9VarArr = fi2Var.E;
                        if (i3 >= pw9VarArr.length) {
                            break;
                        }
                        pw9VarArr[i3].k(r, fi2Var.d[i3]);
                        i3++;
                    }
                }
                int min = Math.min(fi2Var.B(i2, 0), fi2Var.L);
                if (min > 0) {
                    egc.Y(0, min, fi2Var.w);
                    fi2Var.L -= min;
                }
            }
        }
    }

    @Override
    public final long o() {
        fi2[] fi2VarArr;
        if (this.S) {
            boolean z = false;
            for (fi2 fi2Var : this.I) {
                fi2Var.getClass();
                try {
                    boolean z2 = fi2Var.O;
                    fi2Var.O = false;
                    z |= z2;
                } catch (Throwable th) {
                    fi2Var.O = false;
                    throw th;
                }
            }
            fi2[] fi2VarArr2 = this.I;
            int length = fi2VarArr2.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    if (fi2VarArr2[i].z()) {
                        break;
                    }
                    i++;
                } else {
                    this.S = false;
                    for (fi2 fi2Var2 : this.I) {
                        fi2Var2.Q = false;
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
    public final void p(dw6 dw6Var, long j) {
        this.H = dw6Var;
        dw6Var.a(this);
    }

    @Override
    public final s5c q() {
        return this.s;
    }

    @Override
    public final boolean r(fd6 fd6Var) {
        return this.K.r(fd6Var);
    }

    @Override
    public final long s() {
        return this.K.s();
    }

    @Override
    public final void t(long j) {
        int i;
        fi2[] fi2VarArr = this.I;
        int length = fi2VarArr.length;
        int i2 = 0;
        while (i2 < length) {
            fi2 fi2Var = fi2VarArr[i2];
            if (!fi2Var.r.X()) {
                long d = this.L.d(this.M);
                pw9 pw9Var = fi2Var.y;
                u0f.p(!fi2Var.r.X());
                if (!fi2Var.y() && d != -9223372036854775807L && !fi2Var.w.isEmpty()) {
                    pg0 v = fi2Var.v();
                    long j2 = v.x;
                    if (j2 == -9223372036854775807L) {
                        j2 = v.n;
                    }
                    if (j2 > d) {
                        long s = pw9Var.s();
                        if (s > d) {
                            pw9Var.m(Math.max(d, pw9Var.t() + 1));
                            pw9[] pw9VarArr = fi2Var.E;
                            int length2 = pw9VarArr.length;
                            int i3 = 0;
                            while (i3 < length2) {
                                pw9 pw9Var2 = pw9VarArr[i3];
                                pw9Var2.m(Math.max(d, pw9Var2.t() + 1));
                                i3++;
                                i2 = i2;
                            }
                            i = i2;
                            fi2Var.h.C(d, fi2Var.a, s);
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
