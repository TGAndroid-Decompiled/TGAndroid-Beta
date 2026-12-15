package defpackage;

import android.net.Uri;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
public final class fn5 implements c07, xn5 {
    public final boolean E;
    public final cp8 F;
    public final wl4 G = new wl4(this, (byte) 9);
    public b07 H;
    public int I;
    public acc J;
    public eo5[] K;
    public eo5[] L;
    public int M;
    public ut2 N;
    public final long O;
    public final ee3 a;
    public final ie3 b;
    public final xi9 c;
    public final bdc d;
    public final ou3 e;
    public final lu3 f;
    public final yhf h;
    public final kq n;
    public final v37 r;
    public final IdentityHashMap s;
    public final kx8 w;
    public final hn7 x;
    public final boolean y;

    public fn5(ee3 ee3Var, ie3 ie3Var, xi9 xi9Var, bdc bdcVar, ou3 ou3Var, lu3 lu3Var, yhf yhfVar, kq kqVar, v37 v37Var, hn7 hn7Var, boolean z, int i, cp8 cp8Var) {
        this.a = ee3Var;
        this.b = ie3Var;
        this.c = xi9Var;
        this.d = bdcVar;
        this.e = ou3Var;
        this.f = lu3Var;
        this.h = yhfVar;
        this.n = kqVar;
        this.r = v37Var;
        this.x = hn7Var;
        this.y = z;
        this.E = i;
        this.F = cp8Var;
        hn7Var.getClass();
        wu5 wu5Var = yu5.b;
        ii9 ii9Var = ii9.e;
        this.N = new ut2(ii9Var, ii9Var);
        this.s = new IdentityHashMap();
        this.w = new kx8((byte) 24);
        this.K = new eo5[0];
        this.L = new eo5[0];
        this.O = Long.MIN_VALUE;
    }

    public static hs4 i(hs4 hs4Var, hs4 hs4Var2, boolean z) {
        km7 km7Var;
        int i;
        String str;
        String str2;
        yu5 yu5Var;
        int i2;
        int i3;
        String str3;
        int i4;
        wu5 wu5Var = yu5.b;
        ii9 ii9Var = ii9.e;
        int i5 = -1;
        if (hs4Var2 != null) {
            str2 = hs4Var2.l;
            km7Var = hs4Var2.m;
            i2 = hs4Var2.N;
            i = hs4Var2.e;
            i3 = hs4Var2.f;
            str = hs4Var2.d;
            str3 = hs4Var2.b;
            yu5Var = hs4Var2.c;
        } else {
            String w = nmc.w(1, hs4Var.l);
            km7Var = hs4Var.m;
            if (z) {
                i2 = hs4Var.N;
                i = hs4Var.e;
                i3 = hs4Var.f;
                str = hs4Var.d;
                str3 = hs4Var.b;
                str2 = w;
                yu5Var = hs4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = w;
                yu5Var = ii9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = tm7.d(str2);
        if (z) {
            int i6 = hs4Var.i;
            i5 = hs4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        gs4 gs4Var = new gs4();
        gs4Var.a = hs4Var.a;
        gs4Var.b = str3;
        gs4Var.c = yu5.q(yu5Var);
        gs4Var.r = tm7.n(hs4Var.s);
        gs4Var.s = tm7.n(d);
        gs4Var.k = str2;
        gs4Var.l = km7Var;
        gs4Var.i = i4;
        gs4Var.j = i5;
        gs4Var.M = i2;
        gs4Var.e = i;
        gs4Var.f = i3;
        gs4Var.d = str;
        return new hs4(gs4Var);
    }

    @Override
    public final void a() {
        eo5[] eo5VarArr;
        yu5 yu5Var;
        long j;
        for (eo5 eo5Var : this.K) {
            v37 v37Var = eo5Var.s;
            cn5 cn5Var = eo5Var.d;
            ArrayList arrayList = eo5Var.E;
            if (!arrayList.isEmpty()) {
                en5 en5Var = (en5) l1f.b(arrayList);
                int c = cn5Var.c(en5Var);
                int i = en5Var.F;
                boolean z = true;
                if (c == 1) {
                    if (!en5Var.h()) {
                        if (i == -1) {
                            z = false;
                        }
                        k7f.p(z);
                        on5 b = cn5Var.g.b(en5Var.y, false);
                        b.getClass();
                        yu5 yu5Var2 = b.r;
                        int i2 = (int) (en5Var.s - b.k);
                        if (i2 < 0) {
                            j = 0;
                        } else {
                            if (i2 < yu5Var2.size()) {
                                yu5Var = ((ln5) yu5Var2.get(i2)).y;
                            } else {
                                yu5Var = b.s;
                            }
                            j = ((jn5) yu5Var.get(i)).c;
                        }
                        en5Var.b0 = j;
                    }
                } else if (c == 0) {
                    eo5Var.I.post(new rj5(eo5Var, en5Var, (byte) 5));
                } else if (c == 2 && !eo5Var.k0 && v37Var.Y()) {
                    v37Var.s();
                }
            }
        }
        this.H.c(this);
    }

    @Override
    public final boolean b(Uri uri, qd qdVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        zn5 zn5Var;
        zg6 zg6Var;
        int u;
        boolean z4;
        zn5 zn5Var2;
        eo5[] eo5VarArr = this.K;
        int length = eo5VarArr.length;
        int i2 = 0;
        boolean z5 = false;
        while (i2 < length) {
            eo5 eo5Var = eo5VarArr[i2];
            cn5 cn5Var = eo5Var.d;
            zn5[] zn5VarArr = cn5Var.e;
            HashMap hashMap = cn5Var.g.d;
            int length2 = zn5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                zn5 zn5Var3 = zn5VarArr[i3];
                he3 he3Var = (he3) hashMap.get(uri);
                if (he3Var != null) {
                    zn5Var = he3Var.a;
                } else {
                    zn5Var = null;
                }
                if (zn5Var3.equals(zn5Var)) {
                    if (!z) {
                        yg6 a = cn5Var.a(uri);
                        eo5Var.r.getClass();
                        zg6Var = yhf.u3(a, qdVar);
                    } else {
                        zg6Var = null;
                    }
                    cn5Var.p = uri;
                    if (zg6Var != null) {
                        byte b = zg6Var.a;
                        dn5 dn5Var = cn5Var.h;
                        if (dn5Var == null || !dn5Var.k) {
                            dn5Var = null;
                        }
                        i = i2;
                        boolean z6 = false;
                        long j = zg6Var.b;
                        if (b != 1) {
                            if (b == 2) {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < zn5VarArr.length) {
                                        zn5 zn5Var4 = zn5VarArr[i4];
                                        z2 = z6;
                                        he3 he3Var2 = (he3) hashMap.get(uri);
                                        if (he3Var2 != null) {
                                            zn5Var2 = he3Var2.a;
                                        } else {
                                            zn5Var2 = null;
                                        }
                                        if (zn5Var4.equals(zn5Var2)) {
                                            break;
                                        }
                                        i4++;
                                        z6 = z2;
                                    } else {
                                        z2 = z6;
                                        i4 = -1;
                                        break;
                                    }
                                }
                                if (i4 != -1 && (u = cn5Var.s.u(i4)) != -1 && cn5Var.s.p(u, j)) {
                                    he3 he3Var3 = (he3) hashMap.get(uri);
                                    if (he3Var3 != null) {
                                        z4 = he3Var3.a(j, uri, null);
                                    } else {
                                        z4 = z2;
                                    }
                                    if (z4) {
                                        z3 = true;
                                    }
                                }
                            } else {
                                prb.b(ps9.j(b, "Invalid fallback selection type: "));
                                return false;
                            }
                        } else {
                            z2 = false;
                            if (dn5Var != null) {
                                cn5Var.s.f();
                                z3 = dn5Var.a(j);
                            } else {
                                he3 he3Var4 = (he3) hashMap.get(uri);
                                if (he3Var4 != null) {
                                    z3 = he3Var4.a(j, uri, null);
                                }
                            }
                        }
                    }
                } else {
                    i3++;
                }
            }
            i = i2;
            z2 = false;
            z3 = z2;
            z5 |= z3;
            i2 = i + 1;
        }
        this.H.c(this);
        return z5;
    }

    public final defpackage.eo5 c(java.lang.String r18, int r19, defpackage.zn5[] r20, defpackage.hs4[] r21, defpackage.hs4 r22, java.util.List r23, java.util.Map r24, long r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fn5.c(java.lang.String, int, zn5[], hs4[], hs4, java.util.List, java.util.Map, long):eo5");
    }

    @Override
    public final boolean d() {
        return this.N.d();
    }

    @Override
    public final long e(defpackage.ca4[] r41, boolean[] r42, defpackage.x1a[] r43, boolean[] r44, long r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fn5.e(ca4[], boolean[], x1a[], boolean[], long):long");
    }

    @Override
    public final long g() {
        return this.N.g();
    }

    @Override
    public final long h(long j, y7a y7aVar) {
        on5 on5Var;
        long j2;
        eo5[] eo5VarArr = this.L;
        int length = eo5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            eo5 eo5Var = eo5VarArr[i];
            if (eo5Var.R == 2) {
                cn5 cn5Var = eo5Var.d;
                ie3 ie3Var = cn5Var.g;
                int d = cn5Var.s.d();
                zn5[] zn5VarArr = cn5Var.e;
                if (d < zn5VarArr.length && d != -1) {
                    on5Var = ie3Var.b(zn5VarArr[cn5Var.s.m()].b(), true);
                } else {
                    on5Var = null;
                }
                if (on5Var != null) {
                    yu5 yu5Var = on5Var.r;
                    if (!yu5Var.isEmpty()) {
                        long j3 = on5Var.h - ie3Var.M;
                        long j4 = j - j3;
                        int d2 = nmc.d(yu5Var, Long.valueOf(j4), true);
                        long j5 = ((ln5) yu5Var.get(d2)).e;
                        if (on5Var.c && d2 != yu5Var.size() - 1) {
                            j2 = ((ln5) yu5Var.get(d2 + 1)).e;
                        } else {
                            j2 = j5;
                        }
                        return y7aVar.a(j4, j5, j2) + j3;
                    }
                }
            } else {
                i++;
            }
        }
        return j;
    }

    @Override
    public final void k() {
        eo5[] eo5VarArr;
        for (eo5 eo5Var : this.K) {
            eo5Var.F();
            if (eo5Var.k0 && !eo5Var.U) {
                throw v68.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override
    public final long m(long j) {
        eo5[] eo5VarArr = this.L;
        if (eo5VarArr.length > 0) {
            boolean I = eo5VarArr[0].I(j, false);
            int i = 1;
            while (true) {
                eo5[] eo5VarArr2 = this.L;
                if (i >= eo5VarArr2.length) {
                    break;
                }
                eo5VarArr2[i].I(j, I);
                i++;
            }
            if (I) {
                ((SparseArray) this.w.b).clear();
            }
        }
        return j;
    }

    @Override
    public final void n(long j) {
        eo5[] eo5VarArr;
        for (eo5 eo5Var : this.L) {
            if (eo5Var.T && !eo5Var.D()) {
                int length = eo5Var.M.length;
                for (int i = 0; i < length; i++) {
                    eo5Var.M[i].k(j, eo5Var.e0[i]);
                }
            }
        }
    }

    @Override
    public final long p() {
        return -9223372036854775807L;
    }

    @Override
    public final void q(b07 b07Var, long j) {
        String str;
        ee3 ee3Var;
        boolean z;
        Map map;
        eo5[] eo5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        yu5 yu5Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        boolean z5;
        List list;
        this.H = b07Var;
        ie3 ie3Var = this.b;
        ie3Var.e.add(this);
        sn5 sn5Var = ie3Var.w;
        sn5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        yu5 c = ie3Var.c(0);
        c.getClass();
        yu5 c2 = ie3Var.c(2);
        c2.getClass();
        yu5 c3 = ie3Var.c(3);
        c3.getClass();
        boolean isEmpty = c.isEmpty();
        this.I = 0;
        ArrayList arrayList3 = new ArrayList();
        ee3 ee3Var2 = this.a;
        boolean z6 = this.y;
        if (isEmpty) {
            str = "ID3";
            ee3Var = ee3Var2;
            z = z6;
            map = map3;
        } else {
            hs4 hs4Var = sn5Var.j;
            List list2 = sn5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                hs4 hs4Var2 = ((zn5) c.get(i6)).a.a;
                int i7 = hs4Var2.B;
                String str2 = hs4Var2.l;
                if (i7 <= 0 && nmc.w(2, str2) == null) {
                    if (nmc.w(1, str2) != null) {
                        iArr[i6] = 1;
                        i5++;
                    } else {
                        iArr[i6] = -1;
                    }
                } else {
                    iArr[i6] = 2;
                    i4++;
                    i5 = i5;
                }
            }
            int i8 = i5;
            if (i4 > 0) {
                z4 = false;
                i3 = i4;
                z3 = true;
            } else if (i8 < size) {
                int i9 = size - i8;
                z3 = false;
                i3 = i9;
                z4 = true;
            } else {
                z3 = false;
                z4 = false;
                i3 = size;
            }
            zn5[] zn5VarArr = new zn5[i3];
            hs4[] hs4VarArr = new hs4[i3];
            int i10 = 0;
            boolean z7 = z3;
            int i11 = 0;
            while (i11 < c.size()) {
                if (z7) {
                    list = list2;
                    if (iArr[i11] != 2) {
                        i11++;
                        list2 = list;
                    }
                } else {
                    list = list2;
                }
                if (!z4 || iArr[i11] != 1) {
                    zn5 zn5Var = (zn5) c.get(i11);
                    zn5VarArr[i10] = zn5Var;
                    hs4VarArr[i10] = zn5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = hs4VarArr[0].l;
            int v = nmc.v(2, str3);
            int i12 = 1;
            int v2 = nmc.v(1, str3);
            if ((v2 == 1 || (v2 == 0 && c2.isEmpty())) && v <= 1 && v2 + v > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            z = z6;
            eo5 c4 = c("main", (z7 || v2 <= 0) ? 0 : 0, zn5VarArr, hs4VarArr, hs4Var, list3, map3, j);
            arrayList3.add(c4);
            if (z && z5) {
                ArrayList arrayList4 = new ArrayList();
                if (v > 0) {
                    hs4[] hs4VarArr2 = new hs4[i3];
                    int i13 = 0;
                    while (i13 < i3) {
                        hs4 hs4Var3 = hs4VarArr[i13];
                        hs4[] hs4VarArr3 = hs4VarArr;
                        String w = nmc.w(2, hs4Var3.l);
                        String d = tm7.d(w);
                        gs4 gs4Var = new gs4();
                        gs4Var.a = hs4Var3.a;
                        gs4Var.b = hs4Var3.b;
                        gs4Var.c = yu5.q(hs4Var3.c);
                        gs4Var.r = tm7.n(hs4Var3.s);
                        gs4Var.s = tm7.n(d);
                        gs4Var.k = w;
                        gs4Var.l = hs4Var3.m;
                        gs4Var.i = hs4Var3.i;
                        gs4Var.j = hs4Var3.j;
                        gs4Var.z = hs4Var3.A;
                        gs4Var.A = hs4Var3.B;
                        gs4Var.a(hs4Var3.F);
                        gs4Var.e = hs4Var3.e;
                        gs4Var.f = hs4Var3.f;
                        gs4Var.K = hs4Var3.L;
                        hs4VarArr2[i13] = new hs4(gs4Var);
                        i13++;
                        hs4VarArr = hs4VarArr3;
                        map3 = map3;
                    }
                    hs4[] hs4VarArr4 = hs4VarArr;
                    map = map3;
                    arrayList4.add(new zbc("main", hs4VarArr2));
                    if (v2 > 0 && (hs4Var != null || c2.isEmpty())) {
                        gs4 a = i(hs4VarArr4[0], hs4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new zbc("main:audio", new hs4(a)));
                    }
                    if (list3 != null) {
                        for (int i14 = 0; i14 < list3.size(); i14++) {
                            String j2 = ps9.j(i14, "main:cc:");
                            gs4 a2 = ee3Var2.e((hs4) list3.get(i14)).a();
                            a2.m = "main";
                            arrayList4.add(new zbc(j2, new hs4(a2)));
                        }
                    }
                    ee3Var = ee3Var2;
                } else {
                    map = map3;
                    ee3Var = ee3Var2;
                    hs4[] hs4VarArr5 = new hs4[i3];
                    for (int i15 = 0; i15 < i3; i15++) {
                        hs4VarArr5[i15] = i(hs4VarArr[i15], hs4Var, true);
                    }
                    arrayList4.add(new zbc("main", hs4VarArr5));
                }
                gs4 gs4Var2 = new gs4();
                str = "ID3";
                gs4Var2.a = str;
                gs4Var2.s = tm7.n("application/id3");
                gs4Var2.m = "main";
                zbc zbcVar = new zbc("main:id3", new hs4(gs4Var2));
                arrayList4.add(zbcVar);
                c4.G((zbc[]) arrayList4.toArray(new zbc[0]), arrayList4.indexOf(zbcVar));
            } else {
                map = map3;
                str = "ID3";
                ee3Var = ee3Var2;
            }
        }
        ArrayList arrayList5 = new ArrayList(c2.size());
        ArrayList arrayList6 = new ArrayList(c2.size());
        HashSet hashSet2 = new HashSet();
        int i16 = 0;
        while (i16 < c2.size()) {
            String str4 = ((zn5) c2.get(i16)).a.c;
            str4.getClass();
            if (!hashSet2.add(str4)) {
                arrayList = arrayList5;
                i2 = i16;
                yu5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            } else {
                arrayList5.clear();
                arrayList6.clear();
                boolean z8 = true;
                for (int i17 = 0; i17 < c2.size(); i17++) {
                    if (str4.equals(((zn5) c2.get(i17)).a.c)) {
                        zn5 zn5Var2 = (zn5) c2.get(i17);
                        hs4 hs4Var4 = zn5Var2.a.a;
                        arrayList5.add(zn5Var2);
                        arrayList6.add(hs4Var4);
                        if (nmc.v(1, hs4Var4.l) == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z8 &= z2;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = nmc.a;
                arrayList = arrayList5;
                i2 = i16;
                yu5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                eo5 c5 = c(concat, 1, (zn5[]) arrayList5.toArray(new zn5[0]), (hs4[]) arrayList6.toArray(new hs4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(c5);
                if (z && z8) {
                    String concat2 = concat.concat(":id3");
                    gs4 gs4Var3 = new gs4();
                    gs4Var3.a = str;
                    gs4Var3.s = tm7.n("application/id3");
                    gs4Var3.m = concat;
                    c5.G(new zbc[]{new zbc(concat, (hs4[]) arrayList2.toArray(new hs4[0])), new zbc(concat2, new hs4(gs4Var3))}, 1);
                }
            }
            i16 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = yu5Var;
            hashSet2 = hashSet;
            map = map2;
        }
        Map map4 = map;
        this.M = arrayList3.size();
        ArrayList arrayList7 = new ArrayList(c3.size());
        ArrayList arrayList8 = new ArrayList(c3.size());
        HashSet hashSet3 = new HashSet();
        int i18 = 0;
        while (i18 < c3.size()) {
            String str6 = ((zn5) c3.get(i18)).a.c;
            str6.getClass();
            if (!hashSet3.add(str6)) {
                i = i18;
            } else {
                arrayList7.clear();
                arrayList8.clear();
                for (int i19 = 0; i19 < c3.size(); i19++) {
                    if (str6.equals(((zn5) c3.get(i19)).a.c)) {
                        zn5 zn5Var3 = (zn5) c3.get(i19);
                        arrayList7.add(zn5Var3);
                        arrayList8.add(zn5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                hs4[] hs4VarArr6 = (hs4[]) arrayList8.toArray(new hs4[0]);
                String str7 = nmc.a;
                wu5 wu5Var = yu5.b;
                i = i18;
                eo5 c6 = c(concat3, 3, (zn5[]) arrayList7.toArray(new zn5[0]), hs4VarArr6, null, ii9.e, map4, j);
                arrayList3.add(c6);
                int length = hs4VarArr6.length;
                hs4[] hs4VarArr7 = new hs4[length];
                for (int i20 = 0; i20 < length; i20++) {
                    hs4VarArr7[i20] = ee3Var.e(hs4VarArr6[i20]);
                }
                c6.G(new zbc[]{new zbc(concat3, hs4VarArr7)}, new int[0]);
            }
            i18 = i + 1;
        }
        eo5[] eo5VarArr2 = (eo5[]) arrayList3.toArray(new eo5[0]);
        this.K = eo5VarArr2;
        this.I = eo5VarArr2.length;
        int i21 = 0;
        while (true) {
            int i22 = this.M;
            eo5VarArr = this.K;
            if (i21 >= i22) {
                break;
            }
            eo5VarArr[i21].d.m = true;
            i21++;
        }
        for (eo5 eo5Var : eo5VarArr) {
            if (!eo5Var.U) {
                oh6 oh6Var = new oh6();
                oh6Var.a = eo5Var.g0;
                eo5Var.u(new ph6(oh6Var));
            }
        }
        this.L = this.K;
    }

    @Override
    public final acc s() {
        acc accVar = this.J;
        accVar.getClass();
        return accVar;
    }

    @Override
    public final boolean u(ph6 ph6Var) {
        eo5[] eo5VarArr;
        if (this.J == null) {
            for (eo5 eo5Var : this.K) {
                if (!eo5Var.U) {
                    oh6 oh6Var = new oh6();
                    oh6Var.a = eo5Var.g0;
                    eo5Var.u(new ph6(oh6Var));
                }
            }
            return false;
        }
        return this.N.u(ph6Var);
    }

    @Override
    public final long v() {
        return this.N.v();
    }

    @Override
    public final void w(long j) {
        this.N.w(j);
    }

    @Override
    public final void f() {
    }
}
