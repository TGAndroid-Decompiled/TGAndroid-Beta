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
public final class in5 implements f07, ao5 {
    public final boolean E;
    public final fp8 F;
    public final xl4 G = new xl4(this, (byte) 9);
    public e07 H;
    public int I;
    public ecc J;
    public ho5[] K;
    public ho5[] L;
    public int M;
    public ut2 N;
    public final long O;
    public final ee3 a;
    public final ie3 b;
    public final aj9 c;
    public final fdc d;
    public final pu3 e;
    public final mu3 f;
    public final cif h;
    public final kq n;
    public final y37 r;
    public final IdentityHashMap s;
    public final nx8 w;
    public final kn7 x;
    public final boolean y;

    public in5(ee3 ee3Var, ie3 ie3Var, aj9 aj9Var, fdc fdcVar, pu3 pu3Var, mu3 mu3Var, cif cifVar, kq kqVar, y37 y37Var, kn7 kn7Var, boolean z, int i, fp8 fp8Var) {
        this.a = ee3Var;
        this.b = ie3Var;
        this.c = aj9Var;
        this.d = fdcVar;
        this.e = pu3Var;
        this.f = mu3Var;
        this.h = cifVar;
        this.n = kqVar;
        this.r = y37Var;
        this.x = kn7Var;
        this.y = z;
        this.E = i;
        this.F = fp8Var;
        kn7Var.getClass();
        zu5 zu5Var = bv5.b;
        li9 li9Var = li9.e;
        this.N = new ut2(li9Var, li9Var);
        this.s = new IdentityHashMap();
        this.w = new nx8((byte) 24);
        this.K = new ho5[0];
        this.L = new ho5[0];
        this.O = Long.MIN_VALUE;
    }

    public static is4 i(is4 is4Var, is4 is4Var2, boolean z) {
        nm7 nm7Var;
        int i;
        String str;
        String str2;
        bv5 bv5Var;
        int i2;
        int i3;
        String str3;
        int i4;
        zu5 zu5Var = bv5.b;
        li9 li9Var = li9.e;
        int i5 = -1;
        if (is4Var2 != null) {
            str2 = is4Var2.l;
            nm7Var = is4Var2.m;
            i2 = is4Var2.N;
            i = is4Var2.e;
            i3 = is4Var2.f;
            str = is4Var2.d;
            str3 = is4Var2.b;
            bv5Var = is4Var2.c;
        } else {
            String w = smc.w(1, is4Var.l);
            nm7Var = is4Var.m;
            if (z) {
                i2 = is4Var.N;
                i = is4Var.e;
                i3 = is4Var.f;
                str = is4Var.d;
                str3 = is4Var.b;
                str2 = w;
                bv5Var = is4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = w;
                bv5Var = li9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = wm7.d(str2);
        if (z) {
            int i6 = is4Var.i;
            i5 = is4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        hs4 hs4Var = new hs4();
        hs4Var.a = is4Var.a;
        hs4Var.b = str3;
        hs4Var.c = bv5.q(bv5Var);
        hs4Var.r = wm7.n(is4Var.s);
        hs4Var.s = wm7.n(d);
        hs4Var.k = str2;
        hs4Var.l = nm7Var;
        hs4Var.i = i4;
        hs4Var.j = i5;
        hs4Var.M = i2;
        hs4Var.e = i;
        hs4Var.f = i3;
        hs4Var.d = str;
        return new is4(hs4Var);
    }

    @Override
    public final void a() {
        ho5[] ho5VarArr;
        bv5 bv5Var;
        long j;
        for (ho5 ho5Var : this.K) {
            y37 y37Var = ho5Var.s;
            fn5 fn5Var = ho5Var.d;
            ArrayList arrayList = ho5Var.E;
            if (!arrayList.isEmpty()) {
                hn5 hn5Var = (hn5) p1f.b(arrayList);
                int c = fn5Var.c(hn5Var);
                int i = hn5Var.F;
                boolean z = true;
                if (c == 1) {
                    if (!hn5Var.h()) {
                        if (i == -1) {
                            z = false;
                        }
                        o7f.p(z);
                        rn5 b = fn5Var.g.b(hn5Var.y, false);
                        b.getClass();
                        bv5 bv5Var2 = b.r;
                        int i2 = (int) (hn5Var.s - b.k);
                        if (i2 < 0) {
                            j = 0;
                        } else {
                            if (i2 < bv5Var2.size()) {
                                bv5Var = ((on5) bv5Var2.get(i2)).y;
                            } else {
                                bv5Var = b.s;
                            }
                            j = ((mn5) bv5Var.get(i)).c;
                        }
                        hn5Var.b0 = j;
                    }
                } else if (c == 0) {
                    ho5Var.I.post(new uj5(ho5Var, hn5Var, (byte) 5));
                } else if (c == 2 && !ho5Var.k0 && y37Var.Y()) {
                    y37Var.s();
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
        co5 co5Var;
        ch6 ch6Var;
        int u;
        boolean z4;
        co5 co5Var2;
        ho5[] ho5VarArr = this.K;
        int length = ho5VarArr.length;
        int i2 = 0;
        boolean z5 = false;
        while (i2 < length) {
            ho5 ho5Var = ho5VarArr[i2];
            fn5 fn5Var = ho5Var.d;
            co5[] co5VarArr = fn5Var.e;
            HashMap hashMap = fn5Var.g.d;
            int length2 = co5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                co5 co5Var3 = co5VarArr[i3];
                he3 he3Var = (he3) hashMap.get(uri);
                if (he3Var != null) {
                    co5Var = he3Var.a;
                } else {
                    co5Var = null;
                }
                if (co5Var3.equals(co5Var)) {
                    if (!z) {
                        bh6 a = fn5Var.a(uri);
                        ho5Var.r.getClass();
                        ch6Var = cif.u3(a, qdVar);
                    } else {
                        ch6Var = null;
                    }
                    fn5Var.p = uri;
                    if (ch6Var != null) {
                        byte b = ch6Var.a;
                        gn5 gn5Var = fn5Var.h;
                        if (gn5Var == null || !gn5Var.k) {
                            gn5Var = null;
                        }
                        i = i2;
                        boolean z6 = false;
                        long j = ch6Var.b;
                        if (b != 1) {
                            if (b == 2) {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < co5VarArr.length) {
                                        co5 co5Var4 = co5VarArr[i4];
                                        z2 = z6;
                                        he3 he3Var2 = (he3) hashMap.get(uri);
                                        if (he3Var2 != null) {
                                            co5Var2 = he3Var2.a;
                                        } else {
                                            co5Var2 = null;
                                        }
                                        if (co5Var4.equals(co5Var2)) {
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
                                if (i4 != -1 && (u = fn5Var.s.u(i4)) != -1 && fn5Var.s.p(u, j)) {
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
                                vrb.b(ss9.j(b, "Invalid fallback selection type: "));
                                return false;
                            }
                        } else {
                            z2 = false;
                            if (gn5Var != null) {
                                fn5Var.s.f();
                                z3 = gn5Var.a(j);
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

    public final defpackage.ho5 c(java.lang.String r18, int r19, defpackage.co5[] r20, defpackage.is4[] r21, defpackage.is4 r22, java.util.List r23, java.util.Map r24, long r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.in5.c(java.lang.String, int, co5[], is4[], is4, java.util.List, java.util.Map, long):ho5");
    }

    @Override
    public final boolean d() {
        return this.N.d();
    }

    @Override
    public final long e(defpackage.da4[] r41, boolean[] r42, defpackage.a2a[] r43, boolean[] r44, long r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.in5.e(da4[], boolean[], a2a[], boolean[], long):long");
    }

    @Override
    public final long g() {
        return this.N.g();
    }

    @Override
    public final long h(long j, b8a b8aVar) {
        rn5 rn5Var;
        long j2;
        ho5[] ho5VarArr = this.L;
        int length = ho5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            ho5 ho5Var = ho5VarArr[i];
            if (ho5Var.R == 2) {
                fn5 fn5Var = ho5Var.d;
                ie3 ie3Var = fn5Var.g;
                int d = fn5Var.s.d();
                co5[] co5VarArr = fn5Var.e;
                if (d < co5VarArr.length && d != -1) {
                    rn5Var = ie3Var.b(co5VarArr[fn5Var.s.m()].b(), true);
                } else {
                    rn5Var = null;
                }
                if (rn5Var != null) {
                    bv5 bv5Var = rn5Var.r;
                    if (!bv5Var.isEmpty()) {
                        long j3 = rn5Var.h - ie3Var.M;
                        long j4 = j - j3;
                        int d2 = smc.d(bv5Var, Long.valueOf(j4), true);
                        long j5 = ((on5) bv5Var.get(d2)).e;
                        if (rn5Var.c && d2 != bv5Var.size() - 1) {
                            j2 = ((on5) bv5Var.get(d2 + 1)).e;
                        } else {
                            j2 = j5;
                        }
                        return b8aVar.a(j4, j5, j2) + j3;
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
        ho5[] ho5VarArr;
        for (ho5 ho5Var : this.K) {
            ho5Var.F();
            if (ho5Var.k0 && !ho5Var.U) {
                throw y68.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override
    public final long m(long j) {
        ho5[] ho5VarArr = this.L;
        if (ho5VarArr.length > 0) {
            boolean I = ho5VarArr[0].I(j, false);
            int i = 1;
            while (true) {
                ho5[] ho5VarArr2 = this.L;
                if (i >= ho5VarArr2.length) {
                    break;
                }
                ho5VarArr2[i].I(j, I);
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
        ho5[] ho5VarArr;
        for (ho5 ho5Var : this.L) {
            if (ho5Var.T && !ho5Var.D()) {
                int length = ho5Var.M.length;
                for (int i = 0; i < length; i++) {
                    ho5Var.M[i].k(j, ho5Var.e0[i]);
                }
            }
        }
    }

    @Override
    public final long p() {
        return -9223372036854775807L;
    }

    @Override
    public final void q(e07 e07Var, long j) {
        String str;
        ee3 ee3Var;
        boolean z;
        Map map;
        ho5[] ho5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        bv5 bv5Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        boolean z5;
        List list;
        this.H = e07Var;
        ie3 ie3Var = this.b;
        ie3Var.e.add(this);
        vn5 vn5Var = ie3Var.w;
        vn5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        bv5 c = ie3Var.c(0);
        c.getClass();
        bv5 c2 = ie3Var.c(2);
        c2.getClass();
        bv5 c3 = ie3Var.c(3);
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
            is4 is4Var = vn5Var.j;
            List list2 = vn5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                is4 is4Var2 = ((co5) c.get(i6)).a.a;
                int i7 = is4Var2.B;
                String str2 = is4Var2.l;
                if (i7 <= 0 && smc.w(2, str2) == null) {
                    if (smc.w(1, str2) != null) {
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
            co5[] co5VarArr = new co5[i3];
            is4[] is4VarArr = new is4[i3];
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
                    co5 co5Var = (co5) c.get(i11);
                    co5VarArr[i10] = co5Var;
                    is4VarArr[i10] = co5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = is4VarArr[0].l;
            int v = smc.v(2, str3);
            int i12 = 1;
            int v2 = smc.v(1, str3);
            if ((v2 == 1 || (v2 == 0 && c2.isEmpty())) && v <= 1 && v2 + v > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            z = z6;
            ho5 c4 = c("main", (z7 || v2 <= 0) ? 0 : 0, co5VarArr, is4VarArr, is4Var, list3, map3, j);
            arrayList3.add(c4);
            if (z && z5) {
                ArrayList arrayList4 = new ArrayList();
                if (v > 0) {
                    is4[] is4VarArr2 = new is4[i3];
                    int i13 = 0;
                    while (i13 < i3) {
                        is4 is4Var3 = is4VarArr[i13];
                        is4[] is4VarArr3 = is4VarArr;
                        String w = smc.w(2, is4Var3.l);
                        String d = wm7.d(w);
                        hs4 hs4Var = new hs4();
                        hs4Var.a = is4Var3.a;
                        hs4Var.b = is4Var3.b;
                        hs4Var.c = bv5.q(is4Var3.c);
                        hs4Var.r = wm7.n(is4Var3.s);
                        hs4Var.s = wm7.n(d);
                        hs4Var.k = w;
                        hs4Var.l = is4Var3.m;
                        hs4Var.i = is4Var3.i;
                        hs4Var.j = is4Var3.j;
                        hs4Var.z = is4Var3.A;
                        hs4Var.A = is4Var3.B;
                        hs4Var.a(is4Var3.F);
                        hs4Var.e = is4Var3.e;
                        hs4Var.f = is4Var3.f;
                        hs4Var.K = is4Var3.L;
                        is4VarArr2[i13] = new is4(hs4Var);
                        i13++;
                        is4VarArr = is4VarArr3;
                        map3 = map3;
                    }
                    is4[] is4VarArr4 = is4VarArr;
                    map = map3;
                    arrayList4.add(new dcc("main", is4VarArr2));
                    if (v2 > 0 && (is4Var != null || c2.isEmpty())) {
                        hs4 a = i(is4VarArr4[0], is4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new dcc("main:audio", new is4(a)));
                    }
                    if (list3 != null) {
                        for (int i14 = 0; i14 < list3.size(); i14++) {
                            String j2 = ss9.j(i14, "main:cc:");
                            hs4 a2 = ee3Var2.e((is4) list3.get(i14)).a();
                            a2.m = "main";
                            arrayList4.add(new dcc(j2, new is4(a2)));
                        }
                    }
                    ee3Var = ee3Var2;
                } else {
                    map = map3;
                    ee3Var = ee3Var2;
                    is4[] is4VarArr5 = new is4[i3];
                    for (int i15 = 0; i15 < i3; i15++) {
                        is4VarArr5[i15] = i(is4VarArr[i15], is4Var, true);
                    }
                    arrayList4.add(new dcc("main", is4VarArr5));
                }
                hs4 hs4Var2 = new hs4();
                str = "ID3";
                hs4Var2.a = str;
                hs4Var2.s = wm7.n("application/id3");
                hs4Var2.m = "main";
                dcc dccVar = new dcc("main:id3", new is4(hs4Var2));
                arrayList4.add(dccVar);
                c4.G((dcc[]) arrayList4.toArray(new dcc[0]), arrayList4.indexOf(dccVar));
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
            String str4 = ((co5) c2.get(i16)).a.c;
            str4.getClass();
            if (!hashSet2.add(str4)) {
                arrayList = arrayList5;
                i2 = i16;
                bv5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            } else {
                arrayList5.clear();
                arrayList6.clear();
                boolean z8 = true;
                for (int i17 = 0; i17 < c2.size(); i17++) {
                    if (str4.equals(((co5) c2.get(i17)).a.c)) {
                        co5 co5Var2 = (co5) c2.get(i17);
                        is4 is4Var4 = co5Var2.a.a;
                        arrayList5.add(co5Var2);
                        arrayList6.add(is4Var4);
                        if (smc.v(1, is4Var4.l) == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z8 &= z2;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = smc.a;
                arrayList = arrayList5;
                i2 = i16;
                bv5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                ho5 c5 = c(concat, 1, (co5[]) arrayList5.toArray(new co5[0]), (is4[]) arrayList6.toArray(new is4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(c5);
                if (z && z8) {
                    String concat2 = concat.concat(":id3");
                    hs4 hs4Var3 = new hs4();
                    hs4Var3.a = str;
                    hs4Var3.s = wm7.n("application/id3");
                    hs4Var3.m = concat;
                    c5.G(new dcc[]{new dcc(concat, (is4[]) arrayList2.toArray(new is4[0])), new dcc(concat2, new is4(hs4Var3))}, 1);
                }
            }
            i16 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = bv5Var;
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
            String str6 = ((co5) c3.get(i18)).a.c;
            str6.getClass();
            if (!hashSet3.add(str6)) {
                i = i18;
            } else {
                arrayList7.clear();
                arrayList8.clear();
                for (int i19 = 0; i19 < c3.size(); i19++) {
                    if (str6.equals(((co5) c3.get(i19)).a.c)) {
                        co5 co5Var3 = (co5) c3.get(i19);
                        arrayList7.add(co5Var3);
                        arrayList8.add(co5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                is4[] is4VarArr6 = (is4[]) arrayList8.toArray(new is4[0]);
                String str7 = smc.a;
                zu5 zu5Var = bv5.b;
                i = i18;
                ho5 c6 = c(concat3, 3, (co5[]) arrayList7.toArray(new co5[0]), is4VarArr6, null, li9.e, map4, j);
                arrayList3.add(c6);
                int length = is4VarArr6.length;
                is4[] is4VarArr7 = new is4[length];
                for (int i20 = 0; i20 < length; i20++) {
                    is4VarArr7[i20] = ee3Var.e(is4VarArr6[i20]);
                }
                c6.G(new dcc[]{new dcc(concat3, is4VarArr7)}, new int[0]);
            }
            i18 = i + 1;
        }
        ho5[] ho5VarArr2 = (ho5[]) arrayList3.toArray(new ho5[0]);
        this.K = ho5VarArr2;
        this.I = ho5VarArr2.length;
        int i21 = 0;
        while (true) {
            int i22 = this.M;
            ho5VarArr = this.K;
            if (i21 >= i22) {
                break;
            }
            ho5VarArr[i21].d.m = true;
            i21++;
        }
        for (ho5 ho5Var : ho5VarArr) {
            if (!ho5Var.U) {
                rh6 rh6Var = new rh6();
                rh6Var.a = ho5Var.g0;
                ho5Var.u(new sh6(rh6Var));
            }
        }
        this.L = this.K;
    }

    @Override
    public final ecc s() {
        ecc eccVar = this.J;
        eccVar.getClass();
        return eccVar;
    }

    @Override
    public final boolean u(sh6 sh6Var) {
        ho5[] ho5VarArr;
        if (this.J == null) {
            for (ho5 ho5Var : this.K) {
                if (!ho5Var.U) {
                    rh6 rh6Var = new rh6();
                    rh6Var.a = ho5Var.g0;
                    ho5Var.u(new sh6(rh6Var));
                }
            }
            return false;
        }
        return this.N.u(sh6Var);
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
