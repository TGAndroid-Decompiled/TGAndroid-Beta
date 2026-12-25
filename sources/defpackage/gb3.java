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
public final class gb3 implements u67, ypa {
    public static final Pattern W = Pattern.compile("CC([1-4])=(.+)");
    public static final Pattern X = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    public final lr I;
    public final gy3 J;
    public t67 K;
    public aw2 N;
    public cb3 O;
    public int P;
    public List Q;
    public boolean S;
    public long T;
    public long U;
    public boolean V;
    public final int a;
    public final zl2 b;
    public final kmc c;
    public final jy3 d;
    public final jxe e;
    public final qqa f;
    public final long h;
    public final wn6 n;
    public final z63 r;
    public final ilc s;
    public final fb3[] w;
    public final fo2 x;
    public final hw8 y;
    public boolean R = true;
    public km2[] L = new km2[0];
    public hc4[] M = new hc4[0];
    public final IdentityHashMap H = new IdentityHashMap();

    public gb3(int i, cb3 cb3Var, qqa qqaVar, int i2, zl2 zl2Var, kmc kmcVar, jy3 jy3Var, gy3 gy3Var, jxe jxeVar, lr lrVar, long j, wn6 wn6Var, z63 z63Var, fo2 fo2Var, ob5 ob5Var, jw8 jw8Var) {
        String i3;
        int i4;
        int[][] iArr;
        boolean[] zArr;
        gx4[][] gx4VarArr;
        gx4[] gx4VarArr2;
        gl3 c;
        Integer num;
        zl2 zl2Var2 = zl2Var;
        jy3 jy3Var2 = jy3Var;
        this.a = i;
        this.O = cb3Var;
        this.f = qqaVar;
        this.P = i2;
        this.b = zl2Var2;
        this.c = kmcVar;
        this.d = jy3Var2;
        this.J = gy3Var;
        this.e = jxeVar;
        this.I = lrVar;
        this.h = j;
        this.n = wn6Var;
        this.r = z63Var;
        this.x = fo2Var;
        boolean z = true;
        this.y = new hw8(cb3Var, ob5Var, z63Var);
        int i5 = 0;
        fo2Var.getClass();
        zv4 zv4Var = x06.b;
        zp9 zp9Var = zp9.e;
        this.N = new aw2(zp9Var, zp9Var);
        qm8 b = cb3Var.b(i2);
        List list = b.d;
        this.Q = list;
        List list2 = b.c;
        int size = list2.size();
        HashMap hashMap = new HashMap(cgf.a(size));
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i6 = 0; i6 < size; i6++) {
            hashMap.put(Long.valueOf(((ia) list2.get(i6)).a), Integer.valueOf(i6));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i6));
            arrayList.add(arrayList2);
            sparseArray.put(i6, arrayList2);
        }
        int i7 = 0;
        while (i7 < size) {
            ia iaVar = (ia) list2.get(i7);
            List list3 = iaVar.e;
            List list4 = iaVar.f;
            boolean z2 = z;
            gl3 c2 = c("http://dashif.org/guidelines/trickmode", list3);
            c2 = c2 == null ? c("http://dashif.org/guidelines/trickmode", list4) : c2;
            int intValue = (c2 == null || (num = (Integer) hashMap.get(Long.valueOf(Long.parseLong(c2.b)))) == null || !a(iaVar, (ia) list2.get(num.intValue()))) ? i7 : num.intValue();
            if (intValue == i7 && (c = c("urn:mpeg:dash:adaptation-set-switching:2016", list4)) != null) {
                String str = c.b;
                String str2 = swc.a;
                String[] split = str.split(",", -1);
                int length = split.length;
                for (int i8 = i5; i8 < length; i8++) {
                    Integer num2 = (Integer) hashMap.get(Long.valueOf(Long.parseLong(split[i8])));
                    if (num2 != null && a(iaVar, (ia) list2.get(num2.intValue()))) {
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
        for (int i9 = 0; i9 < size2; i9++) {
            int[] f = hdf.f((Collection) arrayList.get(i9));
            iArr2[i9] = f;
            Arrays.sort(f);
        }
        boolean[] zArr2 = new boolean[size2];
        gx4[][] gx4VarArr3 = new gx4[size2];
        int i10 = 0;
        int i11 = 0;
        while (i10 < size2) {
            int[] iArr3 = iArr2[i10];
            int length2 = iArr3.length;
            int i12 = 0;
            while (true) {
                if (i12 >= length2) {
                    iArr = iArr2;
                    break;
                }
                List list7 = ((ia) list2.get(iArr3[i12])).c;
                iArr = iArr2;
                for (int i13 = 0; i13 < list7.size(); i13++) {
                    if (!((ns9) list7.get(i13)).d.isEmpty()) {
                        zArr2[i10] = z3;
                        i11++;
                        break;
                    }
                }
                i12++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr[i10];
            int length3 = iArr4.length;
            int i14 = 0;
            while (true) {
                if (i14 < length3) {
                    int i15 = iArr4[i14];
                    ia iaVar2 = (ia) list2.get(i15);
                    List list8 = ((ia) list2.get(i15)).d;
                    int[] iArr5 = iArr4;
                    int i16 = 0;
                    while (i16 < list8.size()) {
                        gl3 gl3Var = (gl3) list8.get(i16);
                        zArr = zArr2;
                        gx4VarArr = gx4VarArr3;
                        if ("urn:scte:dash:cc:cea-608:2015".equals(gl3Var.a)) {
                            fx4 fx4Var = new fx4();
                            fx4Var.s = lt7.n("application/cea-608");
                            fx4Var.a = jz6.q(new StringBuilder(), iaVar2.a, ":cea608");
                            gx4VarArr2 = l(gl3Var, W, new gx4(fx4Var));
                            break;
                        } else if ("urn:scte:dash:cc:cea-708:2015".equals(gl3Var.a)) {
                            fx4 fx4Var2 = new fx4();
                            fx4Var2.s = lt7.n("application/cea-708");
                            fx4Var2.a = jz6.q(new StringBuilder(), iaVar2.a, ":cea708");
                            gx4VarArr2 = l(gl3Var, X, new gx4(fx4Var2));
                            break;
                        } else {
                            i16++;
                            gx4VarArr3 = gx4VarArr;
                            zArr2 = zArr;
                        }
                    }
                    i14++;
                    iArr4 = iArr5;
                } else {
                    zArr = zArr2;
                    gx4VarArr = gx4VarArr3;
                    gx4VarArr2 = new gx4[0];
                    break;
                }
            }
            gx4VarArr[i10] = gx4VarArr2;
            i11 += gx4VarArr2.length;
            i10++;
            gx4VarArr3 = gx4VarArr;
            iArr2 = iArr;
            zArr2 = zArr;
        }
        int[][] iArr6 = iArr2;
        boolean[] zArr3 = zArr2;
        gx4[][] gx4VarArr4 = gx4VarArr3;
        int size3 = list.size() + i11 + size2;
        hlc[] hlcVarArr = new hlc[size3];
        fb3[] fb3VarArr = new fb3[size3];
        int i17 = 0;
        int i18 = 0;
        while (i18 < size2) {
            int[] iArr7 = iArr6[i18];
            ArrayList arrayList3 = new ArrayList();
            for (int i19 : iArr7) {
                arrayList3.addAll(((ia) list2.get(i19)).c);
            }
            int size4 = arrayList3.size();
            gx4[] gx4VarArr5 = new gx4[size4];
            int i20 = 0;
            while (i20 < size4) {
                int i21 = size2;
                gx4 gx4Var = ((ns9) arrayList3.get(i20)).a;
                int i22 = i17;
                fx4 a = gx4Var.a();
                a.W = jy3Var2.D0(gx4Var);
                gx4VarArr5[i20] = new gx4(a);
                i20++;
                size2 = i21;
                i17 = i22;
            }
            int i23 = size2;
            int i24 = i17;
            ia iaVar3 = (ia) list2.get(iArr7[0]);
            long j2 = iaVar3.a;
            if (j2 != -1) {
                i3 = Long.toString(j2);
            } else {
                i3 = bxb.i(i18, "unset:");
            }
            int i25 = i24 + 1;
            if (zArr3[i18]) {
                i4 = i24 + 2;
            } else {
                i4 = i25;
                i25 = -1;
            }
            int i26 = gx4VarArr4[i18].length != 0 ? i4 : -1;
            j(zl2Var2, gx4VarArr5);
            List list9 = list2;
            hlcVarArr[i24] = new hlc(i3, gx4VarArr5);
            int i27 = i24;
            fb3VarArr[i27] = new fb3(iaVar3.b, 0, iArr7, i24, i25, i26, gx4VarArr4[i18].length, -1, null);
            int i28 = -1;
            if (i25 != -1) {
                String q = pl4.q(i3, ":emsg");
                fx4 fx4Var3 = new fx4();
                fx4Var3.a = q;
                fx4Var3.s = lt7.n("application/x-emsg");
                fx4Var3.m = i3;
                gx4[] gx4VarArr6 = new gx4[z3];
                gx4VarArr6[0] = new gx4(fx4Var3);
                hlcVarArr[i25] = new hlc(q, gx4VarArr6);
                fb3 fb3Var = new fb3(5, 1, iArr7, i27, -1, -1, -1, -1, null);
                i27 = i27;
                fb3VarArr[i25] = fb3Var;
                i28 = -1;
            }
            if (i26 != i28) {
                gx4[] gx4VarArr7 = gx4VarArr4[i18];
                j(zl2Var2, gx4VarArr7);
                int i29 = 0;
                while (i29 < gx4VarArr7.length) {
                    gx4 gx4Var2 = gx4VarArr7[i29];
                    gx4[] gx4VarArr8 = gx4VarArr4[i18];
                    fx4 a2 = gx4Var2.a();
                    a2.m = i3;
                    int i30 = i27;
                    gx4VarArr8[i29] = new gx4(a2);
                    fb3VarArr[i26] = new fb3(3, 1, iArr7, i30, -1, -1, -1, -1, gx4Var2);
                    hlcVarArr[i26] = new hlc(i3 + ":cc:" + i29, gx4VarArr4[i18][i29]);
                    i26++;
                    i29++;
                    i27 = i30;
                }
                i4 += gx4VarArr7.length;
            }
            i17 = i4;
            i18++;
            size2 = i23;
            zl2Var2 = zl2Var;
            jy3Var2 = jy3Var;
            list2 = list9;
            z3 = true;
        }
        int i31 = 0;
        while (i31 < list.size()) {
            ic4 ic4Var = (ic4) list.get(i31);
            fx4 fx4Var4 = new fx4();
            fx4Var4.a = ic4Var.a();
            fx4Var4.s = lt7.n("application/x-emsg");
            hlcVarArr[i17] = new hlc(ic4Var.a() + ":" + i31, new gx4(fx4Var4));
            fb3VarArr[i17] = new fb3(5, 2, new int[0], -1, -1, -1, -1, i31, null);
            i31++;
            i17++;
        }
        Pair create = Pair.create(new ilc(hlcVarArr), fb3VarArr);
        this.s = (ilc) create.first;
        this.w = (fb3[]) create.second;
        this.U = Long.MIN_VALUE;
    }

    public static boolean a(ia iaVar, ia iaVar2) {
        int i = iaVar.b;
        List list = iaVar.c;
        int i2 = iaVar2.b;
        List list2 = iaVar2.c;
        if (i == i2) {
            if (!list.isEmpty() && !list2.isEmpty()) {
                gx4 gx4Var = ((ns9) list.get(0)).a;
                gx4 gx4Var2 = ((ns9) list2.get(0)).a;
                int i3 = gx4Var.f & (-16385);
                int i4 = gx4Var2.f & (-16385);
                if (Objects.equals(gx4Var.d, gx4Var2.d) && i3 == i4) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public static gl3 c(String str, List list) {
        for (int i = 0; i < list.size(); i++) {
            gl3 gl3Var = (gl3) list.get(i);
            if (str.equals(gl3Var.a)) {
                return gl3Var;
            }
        }
        return null;
    }

    public static void j(zl2 zl2Var, gx4[] gx4VarArr) {
        String str;
        for (int i = 0; i < gx4VarArr.length; i++) {
            gx4 gx4Var = gx4VarArr[i];
            l61 l61Var = (l61) zl2Var.c;
            if (l61Var.b && ((ntf) l61Var.c).t(gx4Var)) {
                fx4 a = gx4Var.a();
                String str2 = gx4Var.l;
                a.s = lt7.n("application/x-media3-cues");
                a.T = ((ntf) l61Var.c).V0(gx4Var);
                StringBuilder sb = new StringBuilder();
                sb.append(gx4Var.t);
                if (str2 != null) {
                    str = " ".concat(str2);
                } else {
                    str = "";
                }
                sb.append(str);
                a.k = sb.toString();
                a.x = Long.MAX_VALUE;
                gx4Var = new gx4(a);
            }
            gx4VarArr[i] = gx4Var;
        }
    }

    public static gx4[] l(gl3 gl3Var, Pattern pattern, gx4 gx4Var) {
        String str = gl3Var.b;
        if (str == null) {
            return new gx4[]{gx4Var};
        }
        String str2 = swc.a;
        String[] split = str.split(";", -1);
        gx4[] gx4VarArr = new gx4[split.length];
        for (int i = 0; i < split.length; i++) {
            Matcher matcher = pattern.matcher(split[i]);
            if (!matcher.matches()) {
                return new gx4[]{gx4Var};
            }
            int parseInt = Integer.parseInt(matcher.group(1));
            fx4 a = gx4Var.a();
            a.a = gx4Var.a + ":" + parseInt;
            a.S = parseInt;
            a.d = matcher.group(2);
            gx4VarArr[i] = new gx4(a);
        }
        return gx4VarArr;
    }

    @Override
    public final void R(zpa zpaVar) {
        this.K.R(this);
    }

    @Override
    public final long b(long j) {
        this.U = j;
        for (km2 km2Var : this.L) {
            km2Var.G(j);
        }
        return j;
    }

    @Override
    public final long d(le4[] le4VarArr, boolean[] zArr, caa[] caaVarArr, boolean[] zArr2, long j) {
        int i;
        boolean z;
        int[] iArr;
        int[] iArr2;
        int i2;
        int i3;
        ?? r29;
        int i4;
        hlc hlcVar;
        int i5;
        gw8 gw8Var;
        int[] iArr3;
        long j2;
        ?? r13;
        boolean z2;
        le4[] le4VarArr2 = le4VarArr;
        int[] iArr4 = new int[le4VarArr2.length];
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i = -1;
            if (i7 >= le4VarArr2.length) {
                break;
            }
            le4 le4Var = le4VarArr2[i7];
            if (le4Var != null) {
                iArr4[i7] = this.s.b(le4Var.c());
            } else {
                iArr4[i7] = -1;
            }
            i7++;
        }
        for (int i8 = 0; i8 < le4VarArr2.length; i8++) {
            if (le4VarArr2[i8] == null || !zArr[i8]) {
                ?? r4 = caaVarArr[i8];
                if (r4 instanceof km2) {
                    ((km2) r4).E(this);
                } else if (r4 instanceof jm2) {
                    jm2 jm2Var = (jm2) r4;
                    boolean[] zArr3 = jm2Var.e.d;
                    int i9 = jm2Var.c;
                    tjf.q(zArr3[i9]);
                    zArr3[i9] = false;
                }
                caaVarArr[i8] = 0;
            }
        }
        int i10 = 0;
        while (true) {
            z = true;
            if (i10 >= le4VarArr2.length) {
                break;
            }
            ?? r42 = caaVarArr[i10];
            if ((r42 instanceof y94) || (r42 instanceof jm2)) {
                int g = g(iArr4, i10);
                if (g == -1) {
                    z2 = caaVarArr[i10] instanceof y94;
                } else {
                    ?? r10 = caaVarArr[i10];
                    z2 = ((r10 instanceof jm2) && ((jm2) r10).a == caaVarArr[g]) ? false : false;
                }
                if (!z2) {
                    ?? r43 = caaVarArr[i10];
                    if (r43 instanceof jm2) {
                        jm2 jm2Var2 = (jm2) r43;
                        boolean[] zArr4 = jm2Var2.e.d;
                        int i11 = jm2Var2.c;
                        tjf.q(zArr4[i11]);
                        zArr4[i11] = false;
                    }
                    caaVarArr[i10] = 0;
                }
            }
            i10++;
        }
        int i12 = 0;
        while (i12 < le4VarArr2.length) {
            le4 le4Var2 = le4VarArr2[i12];
            if (le4Var2 == null) {
                iArr2 = iArr4;
                i2 = i12;
                i3 = i6;
            } else {
                ?? r12 = caaVarArr[i12];
                if (r12 == 0) {
                    zArr2[i12] = z;
                    fb3 fb3Var = this.w[iArr4[i12]];
                    byte b = fb3Var.c;
                    if (b == 0) {
                        int i13 = fb3Var.f;
                        if (i13 != i) {
                            r29 = z;
                        } else {
                            r29 = i6;
                        }
                        if (r29 != 0) {
                            hlcVar = this.s.a(i13);
                            i4 = z;
                        } else {
                            i4 = i6;
                            hlcVar = null;
                        }
                        v06 p = x06.p();
                        int i14 = i6;
                        if (fb3Var.g != i) {
                            int i15 = i14;
                            z = z;
                            while (i15 < fb3Var.h) {
                                boolean z3 = z;
                                gx4 gx4Var = this.w[fb3Var.g + i15].i;
                                if (gx4Var != null) {
                                    p.c(gx4Var);
                                }
                                i15++;
                                z = z3;
                            }
                        }
                        boolean z4 = z;
                        zp9 g2 = p.g();
                        int i16 = i4 + g2.d;
                        int i17 = i12;
                        gx4[] gx4VarArr = new gx4[i16];
                        int[] iArr5 = new int[i16];
                        if (r29 != 0) {
                            gx4VarArr[i14] = hlcVar.d[i14];
                            iArr5[i14] = 5;
                            i5 = z4;
                        } else {
                            i5 = i14;
                        }
                        v06 p2 = x06.p();
                        for (int i18 = i14; i18 < g2.d; i18++) {
                            gx4 gx4Var2 = (gx4) g2.get(i18);
                            gx4VarArr[i5] = gx4Var2;
                            iArr5[i5] = 3;
                            p2.c(gx4Var2);
                            i5++;
                        }
                        zp9 g3 = p2.g();
                        if (this.O.d && r29 != 0) {
                            hw8 hw8Var = this.y;
                            gw8Var = new gw8(hw8Var, hw8Var.a);
                        } else {
                            gw8Var = null;
                        }
                        cb3 cb3Var = this.O;
                        int i19 = this.P;
                        int[] iArr6 = fb3Var.a;
                        long d = cb3Var.d(i19);
                        List list = cb3Var.b(i19).c;
                        int i20 = i14;
                        while (true) {
                            if (i20 < iArr6.length) {
                                List list2 = ((ia) list.get(iArr6[i20])).c;
                                iArr3 = iArr4;
                                for (int i21 = i14; i21 < list2.size(); i21++) {
                                    mb3 b2 = ((ns9) list2.get(i21)).b();
                                    if (b2 != null && b2.W1(d) != 0) {
                                        j2 = b2.d(b2.A0(j, d));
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
                            cb3 cb3Var2 = this.O;
                            int i22 = this.P;
                            int[] iArr7 = fb3Var.a;
                            List list3 = cb3Var2.b(i22).c;
                            v06 p3 = x06.p();
                            int length = iArr7.length;
                            for (int i23 = i14; i23 < length; i23++) {
                                p3.d(((ia) list3.get(iArr7[i23])).c);
                            }
                            zp9 g4 = p3.g();
                            for (int i24 = i14; i24 < le4Var2.length(); i24++) {
                                gx4 gx4Var3 = ((ns9) g4.get(le4Var2.j(i24))).a;
                                if (!lt7.a(gx4Var3.t, gx4Var3.l)) {
                                    r13 = z4;
                                    break;
                                }
                            }
                        }
                        r13 = i14;
                        zl2 zl2Var = this.b;
                        wn6 wn6Var = this.n;
                        cb3 cb3Var3 = this.O;
                        qqa qqaVar = this.f;
                        int i25 = this.P;
                        int[] iArr8 = fb3Var.a;
                        int i26 = fb3Var.b;
                        long j4 = this.h;
                        kmc kmcVar = this.c;
                        kc3 createDataSource = ((ic3) zl2Var.b).createDataSource();
                        if (kmcVar != null) {
                            createDataSource.addTransferListener(kmcVar);
                        }
                        i2 = i17;
                        gw8 gw8Var2 = gw8Var;
                        iArr2 = iArr3;
                        km2 km2Var = new km2(fb3Var.b, iArr5, gx4VarArr, new bg3((l61) zl2Var.c, wn6Var, cb3Var3, qqaVar, i25, iArr8, le4Var2, i26, createDataSource, j4, r29, g3, gw8Var), this, this.r, j, this.d, this.J, this.e, this.I, r13, j3, null);
                        km2Var.G(this.U);
                        synchronized (this) {
                            this.H.put(km2Var, gw8Var2);
                        }
                        caaVarArr[i2] = km2Var;
                    } else {
                        iArr2 = iArr4;
                        i2 = i12;
                        if (b == 2) {
                            i3 = 0;
                            caaVarArr[i2] = new hc4((ic4) this.Q.get(fb3Var.d), le4Var2.c().d[0], this.O.d);
                        }
                    }
                    i3 = 0;
                } else {
                    iArr2 = iArr4;
                    i2 = i12;
                    i3 = i6;
                    if (r12 instanceof km2) {
                        ((km2) r12).e.i = le4Var2;
                    }
                }
            }
            i6 = i3;
            iArr4 = iArr2;
            i = -1;
            z = true;
            i12 = i2 + 1;
            le4VarArr2 = le4VarArr;
        }
        int[] iArr9 = iArr4;
        ?? r3 = i6;
        while (i6 < le4VarArr.length) {
            if (caaVarArr[i6] == 0 && le4VarArr[i6] != null) {
                iArr = iArr9;
                fb3 fb3Var2 = this.w[iArr[i6]];
                if (fb3Var2.c != 1) {
                    continue;
                } else {
                    int g5 = g(iArr, i6);
                    if (g5 == -1) {
                        caaVarArr[i6] = new Object();
                    } else {
                        km2 km2Var2 = (km2) caaVarArr[g5];
                        int i27 = fb3Var2.b;
                        boolean[] zArr5 = km2Var2.d;
                        aaa[] aaaVarArr = km2Var2.H;
                        for (int i28 = r3 == true ? 1 : 0; i28 < aaaVarArr.length; i28++) {
                            if (km2Var2.b[i28] == i27) {
                                tjf.q(!zArr5[i28]);
                                zArr5[i28] = true;
                                aaaVarArr[i28].J(j, true);
                                caaVarArr[i6] = new jm2(km2Var2, km2Var2, aaaVarArr[i28], i28);
                            }
                        }
                        qac.e();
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
        int length2 = caaVarArr.length;
        for (int i29 = r3 == true ? 1 : 0; i29 < length2; i29++) {
            ?? r9 = caaVarArr[i29];
            if (r9 instanceof km2) {
                km2 km2Var3 = (km2) r9;
                if (this.S) {
                    km2Var3.S = true;
                }
                arrayList.add(km2Var3);
            } else if (r9 instanceof hc4) {
                arrayList2.add((hc4) r9);
            }
        }
        km2[] km2VarArr = new km2[arrayList.size()];
        this.L = km2VarArr;
        arrayList.toArray(km2VarArr);
        hc4[] hc4VarArr = new hc4[arrayList2.size()];
        this.M = hc4VarArr;
        arrayList2.toArray(hc4VarArr);
        fo2 fo2Var = this.x;
        AbstractList b3 = uff.b(arrayList, new n61((byte) 4));
        fo2Var.getClass();
        this.N = new aw2(arrayList, b3);
        if (this.R) {
            this.R = r3;
            this.T = j;
            if (!this.S) {
                km2[] km2VarArr2 = this.L;
                int length3 = km2VarArr2.length;
                int i30 = r3 == true ? 1 : 0;
                while (true) {
                    if (i30 >= length3) {
                        break;
                    } else if (km2VarArr2[i30].B()) {
                        this.V = true;
                        km2[] km2VarArr3 = this.L;
                        int length4 = km2VarArr3.length;
                        for (int i31 = r3 == true ? 1 : 0; i31 < length4; i31++) {
                            km2VarArr3[i31].T = true;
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
    public final void e() {
        this.S = true;
    }

    @Override
    public final boolean f() {
        return this.N.f();
    }

    public final int g(int[] iArr, int i) {
        int i2 = iArr[i];
        if (i2 != -1) {
            fb3[] fb3VarArr = this.w;
            int i3 = fb3VarArr[i2].e;
            for (int i4 = 0; i4 < iArr.length; i4++) {
                int i5 = iArr[i4];
                if (i5 == i3 && fb3VarArr[i5].c == 0) {
                    return i4;
                }
            }
        }
        return -1;
    }

    @Override
    public final long h() {
        return this.N.h();
    }

    @Override
    public final long i(long r19, defpackage.jga r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gb3.i(long, jga):long");
    }

    @Override
    public final void k() {
        this.n.g();
    }

    @Override
    public final long m(long j) {
        long j2;
        int i;
        lj0 lj0Var;
        boolean z;
        boolean J;
        int i2;
        boolean z2;
        lj0 lj0Var2;
        km2[] km2VarArr = this.L;
        int length = km2VarArr.length;
        boolean z3 = false;
        int i3 = 0;
        while (i3 < length) {
            km2 km2Var = km2VarArr[i3];
            aaa[] aaaVarArr = km2Var.H;
            aaa aaaVar = km2Var.y;
            ma7 ma7Var = km2Var.r;
            ?? r14 = km2Var.w;
            km2Var.N = j;
            km2Var.Q = z3;
            km2Var.R = z3;
            if (km2Var.A()) {
                km2Var.M = j;
                z2 = z3;
                i = i3;
            } else {
                ?? r15 = z3;
                while (true) {
                    if (r15 < r14.size()) {
                        lj0Var = (lj0) r14.get(r15);
                        int i4 = (lj0Var.h > j ? 1 : (lj0Var.h == j ? 0 : -1));
                        i = i3;
                        if (i4 == 0 && lj0Var.w == -9223372036854775807L) {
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
                lj0Var = null;
                if (lj0Var != null) {
                    J = aaaVar.I(lj0Var.d(0));
                } else {
                    long h = km2Var.h();
                    if (h != Long.MIN_VALUE && j >= h) {
                        z = false;
                    } else {
                        z = true;
                    }
                    J = aaaVar.J(j, z);
                }
                if (J && (lj0Var2 = km2Var.P) != null) {
                    i2 = 0;
                    if (lj0Var2.d(0) <= aaaVar.v()) {
                        J = false;
                    }
                } else {
                    i2 = 0;
                }
                if (J) {
                    km2Var.O = km2Var.D(aaaVar.v(), i2);
                    for (aaa aaaVar2 : aaaVarArr) {
                        aaaVar2.J(j, true);
                    }
                } else {
                    km2Var.M = j;
                    km2Var.V = false;
                    r14.clear();
                    km2Var.O = 0;
                    if (ma7Var.d0()) {
                        aaaVar.l();
                        for (aaa aaaVar3 : aaaVarArr) {
                            aaaVar3.l();
                        }
                        ma7Var.p();
                    } else {
                        ma7Var.d = null;
                        z2 = false;
                        aaaVar.G(false);
                        for (aaa aaaVar4 : km2Var.H) {
                            aaaVar4.G(false);
                        }
                    }
                }
                z2 = false;
            }
            i3 = i + 1;
            z3 = z2;
        }
        hc4[] hc4VarArr = this.M;
        int length2 = hc4VarArr.length;
        for (int i5 = z3; i5 < length2; i5++) {
            hc4 hc4Var = hc4VarArr[i5];
            int b = swc.b(hc4Var.c, j, true);
            hc4Var.h = b;
            if (hc4Var.d && b == hc4Var.c.length) {
                j2 = j;
            } else {
                j2 = -9223372036854775807L;
            }
            hc4Var.n = j2;
        }
        return j;
    }

    @Override
    public final void n(long j) {
        km2[] km2VarArr;
        for (km2 km2Var : this.L) {
            aaa aaaVar = km2Var.y;
            if (!km2Var.A()) {
                int i = aaaVar.q;
                aaaVar.k(j, true);
                int i2 = aaaVar.q;
                if (i2 > i) {
                    long r = aaaVar.r();
                    int i3 = 0;
                    while (true) {
                        aaa[] aaaVarArr = km2Var.H;
                        if (i3 >= aaaVarArr.length) {
                            break;
                        }
                        aaaVarArr[i3].k(r, km2Var.d[i3]);
                        i3++;
                    }
                }
                int min = Math.min(km2Var.D(i2, 0), km2Var.O);
                if (min > 0) {
                    swc.d0(0, min, km2Var.w);
                    km2Var.O -= min;
                }
            }
        }
    }

    @Override
    public final long p() {
        km2[] km2VarArr;
        if (this.V) {
            boolean z = false;
            for (km2 km2Var : this.L) {
                km2Var.getClass();
                try {
                    boolean z2 = km2Var.R;
                    km2Var.R = false;
                    z |= z2;
                } catch (Throwable th) {
                    km2Var.R = false;
                    throw th;
                }
            }
            km2[] km2VarArr2 = this.L;
            int length = km2VarArr2.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    if (km2VarArr2[i].B()) {
                        break;
                    }
                    i++;
                } else {
                    this.V = false;
                    for (km2 km2Var2 : this.L) {
                        km2Var2.T = false;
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
    public final void q(t67 t67Var, long j) {
        this.K = t67Var;
        t67Var.r(this);
    }

    @Override
    public final ilc s() {
        return this.s;
    }

    @Override
    public final boolean t(co6 co6Var) {
        return this.N.t(co6Var);
    }

    @Override
    public final long v() {
        return this.N.v();
    }

    @Override
    public final void w(long j) {
        int i;
        km2[] km2VarArr = this.L;
        int length = km2VarArr.length;
        int i2 = 0;
        while (i2 < length) {
            km2 km2Var = km2VarArr[i2];
            if (!km2Var.r.d0()) {
                long d = this.O.d(this.P);
                aaa aaaVar = km2Var.y;
                tjf.q(!km2Var.r.d0());
                if (!km2Var.A() && d != -9223372036854775807L && !km2Var.w.isEmpty()) {
                    lj0 y = km2Var.y();
                    long j2 = y.x;
                    if (j2 == -9223372036854775807L) {
                        j2 = y.n;
                    }
                    if (j2 > d) {
                        long s = aaaVar.s();
                        if (s > d) {
                            aaaVar.m(Math.max(d, aaaVar.t() + 1));
                            aaa[] aaaVarArr = km2Var.H;
                            int length2 = aaaVarArr.length;
                            int i3 = 0;
                            while (i3 < length2) {
                                aaa aaaVar2 = aaaVarArr[i3];
                                aaaVar2.m(Math.max(d, aaaVar2.t() + 1));
                                i3++;
                                i2 = i2;
                            }
                            i = i2;
                            km2Var.h.B(d, km2Var.a, s);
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
