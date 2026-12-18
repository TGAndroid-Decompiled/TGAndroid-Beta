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
public final class ea3 implements x57, hpa {
    public static final Pattern W = Pattern.compile("CC([1-4])=(.+)");
    public static final Pattern X = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    public final lq I;
    public final ax3 J;
    public w57 K;
    public zu2 N;
    public aa3 O;
    public int P;
    public List Q;
    public boolean S;
    public long T;
    public long U;
    public boolean V;
    public final int a;
    public final o97 b;
    public final olc c;
    public final dx3 d;
    public final ewe e;
    public final zpa f;
    public final long h;
    public final qm6 n;
    public final re3 r;
    public final okc s;
    public final da3[] w;
    public final en2 x;
    public final uv8 y;
    public boolean R = true;
    public jl2[] L = new jl2[0];
    public db4[] M = new db4[0];
    public final IdentityHashMap H = new IdentityHashMap();

    public ea3(int i, aa3 aa3Var, zpa zpaVar, int i2, o97 o97Var, olc olcVar, dx3 dx3Var, ax3 ax3Var, ewe eweVar, lq lqVar, long j, qm6 qm6Var, re3 re3Var, en2 en2Var, ha5 ha5Var, wv8 wv8Var) {
        String l;
        int i3;
        int[][] iArr;
        boolean[] zArr;
        ew4[][] ew4VarArr;
        ew4[] ew4VarArr2;
        dk3 b;
        Integer num;
        o97 o97Var2 = o97Var;
        dx3 dx3Var2 = dx3Var;
        this.a = i;
        this.O = aa3Var;
        this.f = zpaVar;
        this.P = i2;
        this.b = o97Var2;
        this.c = olcVar;
        this.d = dx3Var2;
        this.J = ax3Var;
        this.e = eweVar;
        this.I = lqVar;
        this.h = j;
        this.n = qm6Var;
        this.r = re3Var;
        this.x = en2Var;
        boolean z = true;
        this.y = new uv8(aa3Var, ha5Var, re3Var);
        int i4 = 0;
        en2Var.getClass();
        xu4 xu4Var = uz5.b;
        hp9 hp9Var = hp9.e;
        this.N = new zu2(hp9Var, hp9Var);
        em8 b2 = aa3Var.b(i2);
        List list = b2.d;
        this.Q = list;
        List list2 = b2.c;
        int size = list2.size();
        HashMap hashMap = new HashMap(xef.a(size));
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
            dk3 b3 = b("http://dashif.org/guidelines/trickmode", list3);
            b3 = b3 == null ? b("http://dashif.org/guidelines/trickmode", list4) : b3;
            int intValue = (b3 == null || (num = (Integer) hashMap.get(Long.valueOf(Long.parseLong(b3.b)))) == null || !a(iaVar, (ia) list2.get(num.intValue()))) ? i6 : num.intValue();
            if (intValue == i6 && (b = b("urn:mpeg:dash:adaptation-set-switching:2016", list4)) != null) {
                String str = b.b;
                String str2 = ovc.a;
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
            int[] f = bcf.f((Collection) arrayList.get(i8));
            iArr2[i8] = f;
            Arrays.sort(f);
        }
        boolean[] zArr2 = new boolean[size2];
        ew4[][] ew4VarArr3 = new ew4[size2];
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
                    if (!((vr9) list7.get(i12)).d.isEmpty()) {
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
                        dk3 dk3Var = (dk3) list8.get(i15);
                        zArr = zArr2;
                        ew4VarArr = ew4VarArr3;
                        if ("urn:scte:dash:cc:cea-608:2015".equals(dk3Var.a)) {
                            dw4 dw4Var = new dw4();
                            dw4Var.s = ns7.n("application/cea-608");
                            dw4Var.a = ny6.p(new StringBuilder(), iaVar2.a, ":cea608");
                            ew4VarArr2 = k(dk3Var, W, new ew4(dw4Var));
                            break;
                        } else if ("urn:scte:dash:cc:cea-708:2015".equals(dk3Var.a)) {
                            dw4 dw4Var2 = new dw4();
                            dw4Var2.s = ns7.n("application/cea-708");
                            dw4Var2.a = ny6.p(new StringBuilder(), iaVar2.a, ":cea708");
                            ew4VarArr2 = k(dk3Var, X, new ew4(dw4Var2));
                            break;
                        } else {
                            i15++;
                            ew4VarArr3 = ew4VarArr;
                            zArr2 = zArr;
                        }
                    }
                    i13++;
                    iArr4 = iArr5;
                } else {
                    zArr = zArr2;
                    ew4VarArr = ew4VarArr3;
                    ew4VarArr2 = new ew4[0];
                    break;
                }
            }
            ew4VarArr[i9] = ew4VarArr2;
            i10 += ew4VarArr2.length;
            i9++;
            ew4VarArr3 = ew4VarArr;
            iArr2 = iArr;
            zArr2 = zArr;
        }
        int[][] iArr6 = iArr2;
        boolean[] zArr3 = zArr2;
        ew4[][] ew4VarArr4 = ew4VarArr3;
        int size3 = list.size() + i10 + size2;
        nkc[] nkcVarArr = new nkc[size3];
        da3[] da3VarArr = new da3[size3];
        int i16 = 0;
        int i17 = 0;
        while (i17 < size2) {
            int[] iArr7 = iArr6[i17];
            ArrayList arrayList3 = new ArrayList();
            for (int i18 : iArr7) {
                arrayList3.addAll(((ia) list2.get(i18)).c);
            }
            int size4 = arrayList3.size();
            ew4[] ew4VarArr5 = new ew4[size4];
            int i19 = 0;
            while (i19 < size4) {
                int i20 = size2;
                ew4 ew4Var = ((vr9) arrayList3.get(i19)).a;
                int i21 = i16;
                dw4 a = ew4Var.a();
                a.W = dx3Var2.X0(ew4Var);
                ew4VarArr5[i19] = new ew4(a);
                i19++;
                size2 = i20;
                i16 = i21;
            }
            int i22 = size2;
            int i23 = i16;
            ia iaVar3 = (ia) list2.get(iArr7[0]);
            long j2 = iaVar3.a;
            if (j2 != -1) {
                l = Long.toString(j2);
            } else {
                l = le9.l(i17, "unset:");
            }
            int i24 = i23 + 1;
            if (zArr3[i17]) {
                i3 = i23 + 2;
            } else {
                i3 = i24;
                i24 = -1;
            }
            int i25 = ew4VarArr4[i17].length != 0 ? i3 : -1;
            g(o97Var2, ew4VarArr5);
            List list9 = list2;
            nkcVarArr[i23] = new nkc(l, ew4VarArr5);
            int i26 = i23;
            da3VarArr[i26] = new da3(iaVar3.b, 0, iArr7, i23, i24, i25, ew4VarArr4[i17].length, -1, null);
            int i27 = -1;
            if (i24 != -1) {
                String q = nk4.q(l, ":emsg");
                dw4 dw4Var3 = new dw4();
                dw4Var3.a = q;
                dw4Var3.s = ns7.n("application/x-emsg");
                dw4Var3.m = l;
                ew4[] ew4VarArr6 = new ew4[z3];
                ew4VarArr6[0] = new ew4(dw4Var3);
                nkcVarArr[i24] = new nkc(q, ew4VarArr6);
                da3 da3Var = new da3(5, 1, iArr7, i26, -1, -1, -1, -1, null);
                i26 = i26;
                da3VarArr[i24] = da3Var;
                i27 = -1;
            }
            if (i25 != i27) {
                ew4[] ew4VarArr7 = ew4VarArr4[i17];
                g(o97Var2, ew4VarArr7);
                int i28 = 0;
                while (i28 < ew4VarArr7.length) {
                    ew4 ew4Var2 = ew4VarArr7[i28];
                    ew4[] ew4VarArr8 = ew4VarArr4[i17];
                    dw4 a2 = ew4Var2.a();
                    a2.m = l;
                    int i29 = i26;
                    ew4VarArr8[i28] = new ew4(a2);
                    da3VarArr[i25] = new da3(3, 1, iArr7, i29, -1, -1, -1, -1, ew4Var2);
                    nkcVarArr[i25] = new nkc(l + ":cc:" + i28, ew4VarArr4[i17][i28]);
                    i25++;
                    i28++;
                    i26 = i29;
                }
                i3 += ew4VarArr7.length;
            }
            i16 = i3;
            i17++;
            size2 = i22;
            o97Var2 = o97Var;
            dx3Var2 = dx3Var;
            list2 = list9;
            z3 = true;
        }
        int i30 = 0;
        while (i30 < list.size()) {
            eb4 eb4Var = (eb4) list.get(i30);
            dw4 dw4Var4 = new dw4();
            dw4Var4.a = eb4Var.a();
            dw4Var4.s = ns7.n("application/x-emsg");
            nkcVarArr[i16] = new nkc(eb4Var.a() + ":" + i30, new ew4(dw4Var4));
            da3VarArr[i16] = new da3(5, 2, new int[0], -1, -1, -1, -1, i30, null);
            i30++;
            i16++;
        }
        Pair create = Pair.create(new okc(nkcVarArr), da3VarArr);
        this.s = (okc) create.first;
        this.w = (da3[]) create.second;
        this.U = Long.MIN_VALUE;
    }

    public static boolean a(ia iaVar, ia iaVar2) {
        int i = iaVar.b;
        List list = iaVar.c;
        int i2 = iaVar2.b;
        List list2 = iaVar2.c;
        if (i == i2) {
            if (!list.isEmpty() && !list2.isEmpty()) {
                ew4 ew4Var = ((vr9) list.get(0)).a;
                ew4 ew4Var2 = ((vr9) list2.get(0)).a;
                int i3 = ew4Var.f & (-16385);
                int i4 = ew4Var2.f & (-16385);
                if (Objects.equals(ew4Var.d, ew4Var2.d) && i3 == i4) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public static dk3 b(String str, List list) {
        for (int i = 0; i < list.size(); i++) {
            dk3 dk3Var = (dk3) list.get(i);
            if (str.equals(dk3Var.a)) {
                return dk3Var;
            }
        }
        return null;
    }

    public static void g(o97 o97Var, ew4[] ew4VarArr) {
        String str;
        for (int i = 0; i < ew4VarArr.length; i++) {
            ew4 ew4Var = ew4VarArr[i];
            n51 n51Var = (n51) o97Var.b;
            if (n51Var.b && ((jsf) n51Var.c).s(ew4Var)) {
                dw4 a = ew4Var.a();
                String str2 = ew4Var.l;
                a.s = ns7.n("application/x-media3-cues");
                a.T = ((jsf) n51Var.c).b1(ew4Var);
                StringBuilder sb = new StringBuilder();
                sb.append(ew4Var.t);
                if (str2 != null) {
                    str = " ".concat(str2);
                } else {
                    str = "";
                }
                sb.append(str);
                a.k = sb.toString();
                a.x = Long.MAX_VALUE;
                ew4Var = new ew4(a);
            }
            ew4VarArr[i] = ew4Var;
        }
    }

    public static ew4[] k(dk3 dk3Var, Pattern pattern, ew4 ew4Var) {
        String str = dk3Var.b;
        if (str == null) {
            return new ew4[]{ew4Var};
        }
        String str2 = ovc.a;
        String[] split = str.split(";", -1);
        ew4[] ew4VarArr = new ew4[split.length];
        for (int i = 0; i < split.length; i++) {
            Matcher matcher = pattern.matcher(split[i]);
            if (!matcher.matches()) {
                return new ew4[]{ew4Var};
            }
            int parseInt = Integer.parseInt(matcher.group(1));
            dw4 a = ew4Var.a();
            a.a = ew4Var.a + ":" + parseInt;
            a.S = parseInt;
            a.d = matcher.group(2);
            ew4VarArr[i] = new ew4(a);
        }
        return ew4VarArr;
    }

    @Override
    public final void V(ipa ipaVar) {
        this.K.V(this);
    }

    @Override
    public final long c(long j) {
        this.U = j;
        for (jl2 jl2Var : this.L) {
            jl2Var.F(j);
        }
        return j;
    }

    public final int d(int[] iArr, int i) {
        int i2 = iArr[i];
        if (i2 != -1) {
            da3[] da3VarArr = this.w;
            int i3 = da3VarArr[i2].e;
            for (int i4 = 0; i4 < iArr.length; i4++) {
                int i5 = iArr[i4];
                if (i5 == i3 && da3VarArr[i5].c == 0) {
                    return i4;
                }
            }
        }
        return -1;
    }

    @Override
    public final long e(id4[] id4VarArr, boolean[] zArr, o9a[] o9aVarArr, boolean[] zArr2, long j) {
        int i;
        boolean z;
        int[] iArr;
        int[] iArr2;
        int i2;
        int i3;
        ?? r29;
        int i4;
        nkc nkcVar;
        int i5;
        tv8 tv8Var;
        int[] iArr3;
        long j2;
        ?? r13;
        boolean z2;
        id4[] id4VarArr2 = id4VarArr;
        int[] iArr4 = new int[id4VarArr2.length];
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i = -1;
            if (i7 >= id4VarArr2.length) {
                break;
            }
            id4 id4Var = id4VarArr2[i7];
            if (id4Var != null) {
                iArr4[i7] = this.s.b(id4Var.c());
            } else {
                iArr4[i7] = -1;
            }
            i7++;
        }
        for (int i8 = 0; i8 < id4VarArr2.length; i8++) {
            if (id4VarArr2[i8] == null || !zArr[i8]) {
                ?? r4 = o9aVarArr[i8];
                if (r4 instanceof jl2) {
                    ((jl2) r4).E(this);
                } else if (r4 instanceof il2) {
                    il2 il2Var = (il2) r4;
                    boolean[] zArr3 = il2Var.e.d;
                    int i9 = il2Var.c;
                    nif.q(zArr3[i9]);
                    zArr3[i9] = false;
                }
                o9aVarArr[i8] = 0;
            }
        }
        int i10 = 0;
        while (true) {
            z = true;
            if (i10 >= id4VarArr2.length) {
                break;
            }
            ?? r42 = o9aVarArr[i10];
            if ((r42 instanceof t84) || (r42 instanceof il2)) {
                int d = d(iArr4, i10);
                if (d == -1) {
                    z2 = o9aVarArr[i10] instanceof t84;
                } else {
                    ?? r10 = o9aVarArr[i10];
                    z2 = ((r10 instanceof il2) && ((il2) r10).a == o9aVarArr[d]) ? false : false;
                }
                if (!z2) {
                    ?? r43 = o9aVarArr[i10];
                    if (r43 instanceof il2) {
                        il2 il2Var2 = (il2) r43;
                        boolean[] zArr4 = il2Var2.e.d;
                        int i11 = il2Var2.c;
                        nif.q(zArr4[i11]);
                        zArr4[i11] = false;
                    }
                    o9aVarArr[i10] = 0;
                }
            }
            i10++;
        }
        int i12 = 0;
        while (i12 < id4VarArr2.length) {
            id4 id4Var2 = id4VarArr2[i12];
            if (id4Var2 == null) {
                iArr2 = iArr4;
                i2 = i12;
                i3 = i6;
            } else {
                ?? r12 = o9aVarArr[i12];
                if (r12 == 0) {
                    zArr2[i12] = z;
                    da3 da3Var = this.w[iArr4[i12]];
                    byte b = da3Var.c;
                    if (b == 0) {
                        int i13 = da3Var.f;
                        if (i13 != i) {
                            r29 = z;
                        } else {
                            r29 = i6;
                        }
                        if (r29 != 0) {
                            nkcVar = this.s.a(i13);
                            i4 = z;
                        } else {
                            i4 = i6;
                            nkcVar = null;
                        }
                        sz5 p = uz5.p();
                        int i14 = i6;
                        if (da3Var.g != i) {
                            int i15 = i14;
                            z = z;
                            while (i15 < da3Var.h) {
                                boolean z3 = z;
                                ew4 ew4Var = this.w[da3Var.g + i15].i;
                                if (ew4Var != null) {
                                    p.c(ew4Var);
                                }
                                i15++;
                                z = z3;
                            }
                        }
                        boolean z4 = z;
                        hp9 g = p.g();
                        int i16 = i4 + g.d;
                        int i17 = i12;
                        ew4[] ew4VarArr = new ew4[i16];
                        int[] iArr5 = new int[i16];
                        if (r29 != 0) {
                            ew4VarArr[i14] = nkcVar.d[i14];
                            iArr5[i14] = 5;
                            i5 = z4;
                        } else {
                            i5 = i14;
                        }
                        sz5 p2 = uz5.p();
                        for (int i18 = i14; i18 < g.d; i18++) {
                            ew4 ew4Var2 = (ew4) g.get(i18);
                            ew4VarArr[i5] = ew4Var2;
                            iArr5[i5] = 3;
                            p2.c(ew4Var2);
                            i5++;
                        }
                        hp9 g2 = p2.g();
                        if (this.O.d && r29 != 0) {
                            uv8 uv8Var = this.y;
                            tv8Var = new tv8(uv8Var, uv8Var.a);
                        } else {
                            tv8Var = null;
                        }
                        aa3 aa3Var = this.O;
                        int i19 = this.P;
                        int[] iArr6 = da3Var.a;
                        long d2 = aa3Var.d(i19);
                        List list = aa3Var.b(i19).c;
                        int i20 = i14;
                        while (true) {
                            if (i20 < iArr6.length) {
                                List list2 = ((ia) list.get(iArr6[i20])).c;
                                iArr3 = iArr4;
                                for (int i21 = i14; i21 < list2.size(); i21++) {
                                    ka3 b2 = ((vr9) list2.get(i21)).b();
                                    if (b2 != null && b2.n1(d2) != 0) {
                                        j2 = b2.d(b2.n0(j, d2));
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
                            aa3 aa3Var2 = this.O;
                            int i22 = this.P;
                            int[] iArr7 = da3Var.a;
                            List list3 = aa3Var2.b(i22).c;
                            sz5 p3 = uz5.p();
                            int length = iArr7.length;
                            for (int i23 = i14; i23 < length; i23++) {
                                p3.d(((ia) list3.get(iArr7[i23])).c);
                            }
                            hp9 g3 = p3.g();
                            for (int i24 = i14; i24 < id4Var2.length(); i24++) {
                                ew4 ew4Var3 = ((vr9) g3.get(id4Var2.j(i24))).a;
                                if (!ns7.a(ew4Var3.t, ew4Var3.l)) {
                                    r13 = z4;
                                    break;
                                }
                            }
                        }
                        r13 = i14;
                        o97 o97Var = this.b;
                        qm6 qm6Var = this.n;
                        aa3 aa3Var3 = this.O;
                        zpa zpaVar = this.f;
                        int i25 = this.P;
                        int[] iArr8 = da3Var.a;
                        int i26 = da3Var.b;
                        long j4 = this.h;
                        olc olcVar = this.c;
                        ib3 createDataSource = ((gb3) o97Var.a).createDataSource();
                        if (olcVar != null) {
                            createDataSource.addTransferListener(olcVar);
                        }
                        i2 = i17;
                        tv8 tv8Var2 = tv8Var;
                        iArr2 = iArr3;
                        jl2 jl2Var = new jl2(da3Var.b, iArr5, ew4VarArr, new af3((n51) o97Var.b, qm6Var, aa3Var3, zpaVar, i25, iArr8, id4Var2, i26, createDataSource, j4, r29, g2, tv8Var), this, this.r, j, this.d, this.J, this.e, this.I, r13, j3, null);
                        jl2Var.F(this.U);
                        synchronized (this) {
                            this.H.put(jl2Var, tv8Var2);
                        }
                        o9aVarArr[i2] = jl2Var;
                    } else {
                        iArr2 = iArr4;
                        i2 = i12;
                        if (b == 2) {
                            i3 = 0;
                            o9aVarArr[i2] = new db4((eb4) this.Q.get(da3Var.d), id4Var2.c().d[0], this.O.d);
                        }
                    }
                    i3 = 0;
                } else {
                    iArr2 = iArr4;
                    i2 = i12;
                    i3 = i6;
                    if (r12 instanceof jl2) {
                        ((jl2) r12).e.i = id4Var2;
                    }
                }
            }
            i6 = i3;
            iArr4 = iArr2;
            i = -1;
            z = true;
            i12 = i2 + 1;
            id4VarArr2 = id4VarArr;
        }
        int[] iArr9 = iArr4;
        ?? r3 = i6;
        while (i6 < id4VarArr.length) {
            if (o9aVarArr[i6] == 0 && id4VarArr[i6] != null) {
                iArr = iArr9;
                da3 da3Var2 = this.w[iArr[i6]];
                if (da3Var2.c != 1) {
                    continue;
                } else {
                    int d3 = d(iArr, i6);
                    if (d3 == -1) {
                        o9aVarArr[i6] = new Object();
                    } else {
                        jl2 jl2Var2 = (jl2) o9aVarArr[d3];
                        int i27 = da3Var2.b;
                        boolean[] zArr5 = jl2Var2.d;
                        m9a[] m9aVarArr = jl2Var2.H;
                        for (int i28 = r3 == true ? 1 : 0; i28 < m9aVarArr.length; i28++) {
                            if (jl2Var2.b[i28] == i27) {
                                nif.q(!zArr5[i28]);
                                zArr5[i28] = true;
                                m9aVarArr[i28].J(j, true);
                                o9aVarArr[i6] = new il2(jl2Var2, jl2Var2, m9aVarArr[i28], i28);
                            }
                        }
                        wzb.a();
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
        int length2 = o9aVarArr.length;
        for (int i29 = r3 == true ? 1 : 0; i29 < length2; i29++) {
            ?? r9 = o9aVarArr[i29];
            if (r9 instanceof jl2) {
                jl2 jl2Var3 = (jl2) r9;
                if (this.S) {
                    jl2Var3.S = true;
                }
                arrayList.add(jl2Var3);
            } else if (r9 instanceof db4) {
                arrayList2.add((db4) r9);
            }
        }
        jl2[] jl2VarArr = new jl2[arrayList.size()];
        this.L = jl2VarArr;
        arrayList.toArray(jl2VarArr);
        db4[] db4VarArr = new db4[arrayList2.size()];
        this.M = db4VarArr;
        arrayList2.toArray(db4VarArr);
        en2 en2Var = this.x;
        AbstractList b3 = pef.b(arrayList, new p51((byte) 4));
        en2Var.getClass();
        this.N = new zu2(arrayList, b3);
        if (this.R) {
            this.R = r3;
            this.T = j;
            if (!this.S) {
                jl2[] jl2VarArr2 = this.L;
                int length3 = jl2VarArr2.length;
                int i30 = r3 == true ? 1 : 0;
                while (true) {
                    if (i30 >= length3) {
                        break;
                    } else if (jl2VarArr2[i30].B()) {
                        this.V = true;
                        jl2[] jl2VarArr3 = this.L;
                        int length4 = jl2VarArr3.length;
                        for (int i31 = r3 == true ? 1 : 0; i31 < length4; i31++) {
                            jl2VarArr3[i31].T = true;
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
    public final boolean f() {
        return this.N.f();
    }

    @Override
    public final void h() {
        this.S = true;
    }

    @Override
    public final long i() {
        return this.N.i();
    }

    @Override
    public final long j(long r19, defpackage.tfa r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ea3.j(long, tfa):long");
    }

    @Override
    public final void l() {
        this.n.g();
    }

    @Override
    public final long m(long j) {
        long j2;
        int i;
        li0 li0Var;
        boolean z;
        boolean J;
        int i2;
        boolean z2;
        li0 li0Var2;
        jl2[] jl2VarArr = this.L;
        int length = jl2VarArr.length;
        boolean z3 = false;
        int i3 = 0;
        while (i3 < length) {
            jl2 jl2Var = jl2VarArr[i3];
            m9a[] m9aVarArr = jl2Var.H;
            m9a m9aVar = jl2Var.y;
            p97 p97Var = jl2Var.r;
            ?? r14 = jl2Var.w;
            jl2Var.N = j;
            jl2Var.Q = z3;
            jl2Var.R = z3;
            if (jl2Var.A()) {
                jl2Var.M = j;
                z2 = z3;
                i = i3;
            } else {
                ?? r15 = z3;
                while (true) {
                    if (r15 < r14.size()) {
                        li0Var = (li0) r14.get(r15);
                        int i4 = (li0Var.h > j ? 1 : (li0Var.h == j ? 0 : -1));
                        i = i3;
                        if (i4 == 0 && li0Var.w == -9223372036854775807L) {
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
                li0Var = null;
                if (li0Var != null) {
                    J = m9aVar.I(li0Var.d(0));
                } else {
                    long i5 = jl2Var.i();
                    if (i5 != Long.MIN_VALUE && j >= i5) {
                        z = false;
                    } else {
                        z = true;
                    }
                    J = m9aVar.J(j, z);
                }
                if (J && (li0Var2 = jl2Var.P) != null) {
                    i2 = 0;
                    if (li0Var2.d(0) <= m9aVar.v()) {
                        J = false;
                    }
                } else {
                    i2 = 0;
                }
                if (J) {
                    jl2Var.O = jl2Var.D(m9aVar.v(), i2);
                    for (m9a m9aVar2 : m9aVarArr) {
                        m9aVar2.J(j, true);
                    }
                } else {
                    jl2Var.M = j;
                    jl2Var.V = false;
                    r14.clear();
                    jl2Var.O = 0;
                    if (p97Var.c0()) {
                        m9aVar.l();
                        for (m9a m9aVar3 : m9aVarArr) {
                            m9aVar3.l();
                        }
                        p97Var.o();
                    } else {
                        p97Var.d = null;
                        z2 = false;
                        m9aVar.G(false);
                        for (m9a m9aVar4 : jl2Var.H) {
                            m9aVar4.G(false);
                        }
                    }
                }
                z2 = false;
            }
            i3 = i + 1;
            z3 = z2;
        }
        db4[] db4VarArr = this.M;
        int length2 = db4VarArr.length;
        for (int i6 = z3; i6 < length2; i6++) {
            db4 db4Var = db4VarArr[i6];
            int b = ovc.b(db4Var.c, j, true);
            db4Var.h = b;
            if (db4Var.d && b == db4Var.c.length) {
                j2 = j;
            } else {
                j2 = -9223372036854775807L;
            }
            db4Var.n = j2;
        }
        return j;
    }

    @Override
    public final void n(long j) {
        jl2[] jl2VarArr;
        for (jl2 jl2Var : this.L) {
            m9a m9aVar = jl2Var.y;
            if (!jl2Var.A()) {
                int i = m9aVar.q;
                m9aVar.k(j, true);
                int i2 = m9aVar.q;
                if (i2 > i) {
                    long r = m9aVar.r();
                    int i3 = 0;
                    while (true) {
                        m9a[] m9aVarArr = jl2Var.H;
                        if (i3 >= m9aVarArr.length) {
                            break;
                        }
                        m9aVarArr[i3].k(r, jl2Var.d[i3]);
                        i3++;
                    }
                }
                int min = Math.min(jl2Var.D(i2, 0), jl2Var.O);
                if (min > 0) {
                    ovc.d0(0, min, jl2Var.w);
                    jl2Var.O -= min;
                }
            }
        }
    }

    @Override
    public final long q() {
        jl2[] jl2VarArr;
        if (this.V) {
            boolean z = false;
            for (jl2 jl2Var : this.L) {
                jl2Var.getClass();
                try {
                    boolean z2 = jl2Var.R;
                    jl2Var.R = false;
                    z |= z2;
                } catch (Throwable th) {
                    jl2Var.R = false;
                    throw th;
                }
            }
            jl2[] jl2VarArr2 = this.L;
            int length = jl2VarArr2.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    if (jl2VarArr2[i].B()) {
                        break;
                    }
                    i++;
                } else {
                    this.V = false;
                    for (jl2 jl2Var2 : this.L) {
                        jl2Var2.T = false;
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
    public final void s(w57 w57Var, long j) {
        this.K = w57Var;
        w57Var.r(this);
    }

    @Override
    public final okc t() {
        return this.s;
    }

    @Override
    public final boolean u(wm6 wm6Var) {
        return this.N.u(wm6Var);
    }

    @Override
    public final long v() {
        return this.N.v();
    }

    @Override
    public final void w(long j) {
        int i;
        jl2[] jl2VarArr = this.L;
        int length = jl2VarArr.length;
        int i2 = 0;
        while (i2 < length) {
            jl2 jl2Var = jl2VarArr[i2];
            if (!jl2Var.r.c0()) {
                long d = this.O.d(this.P);
                m9a m9aVar = jl2Var.y;
                nif.q(!jl2Var.r.c0());
                if (!jl2Var.A() && d != -9223372036854775807L && !jl2Var.w.isEmpty()) {
                    li0 y = jl2Var.y();
                    long j2 = y.x;
                    if (j2 == -9223372036854775807L) {
                        j2 = y.n;
                    }
                    if (j2 > d) {
                        long s = m9aVar.s();
                        if (s > d) {
                            m9aVar.m(Math.max(d, m9aVar.t() + 1));
                            m9a[] m9aVarArr = jl2Var.H;
                            int length2 = m9aVarArr.length;
                            int i3 = 0;
                            while (i3 < length2) {
                                m9a m9aVar2 = m9aVarArr[i3];
                                m9aVar2.m(Math.max(d, m9aVar2.t() + 1));
                                i3++;
                                i2 = i2;
                            }
                            i = i2;
                            jl2Var.h.B(d, jl2Var.a, s);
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
