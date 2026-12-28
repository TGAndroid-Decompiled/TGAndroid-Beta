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
public final class jn5 implements f07, bo5 {
    public final boolean H;
    public final uo8 I;
    public final ae3 J = new ae3(this, (byte) 13);
    public e07 K;
    public int L;
    public xwe M;
    public io5[] N;
    public io5[] O;
    public int P;
    public ft2 Q;
    public long R;
    public final zd3 a;
    public final ee3 b;
    public final yd3 c;
    public final yxe d;
    public final ev3 e;
    public final bv3 f;
    public final k4i h;
    public final wq n;
    public final bl2 r;
    public final IdentityHashMap s;
    public final afe w;
    public final gn7 x;
    public final boolean y;

    public jn5(zd3 zd3Var, ee3 ee3Var, yd3 yd3Var, yxe yxeVar, ev3 ev3Var, bv3 bv3Var, k4i k4iVar, wq wqVar, bl2 bl2Var, gn7 gn7Var, boolean z, int i, uo8 uo8Var) {
        this.a = zd3Var;
        this.b = ee3Var;
        this.c = yd3Var;
        this.d = yxeVar;
        this.e = ev3Var;
        this.f = bv3Var;
        this.h = k4iVar;
        this.n = wqVar;
        this.r = bl2Var;
        this.x = gn7Var;
        this.y = z;
        this.H = i;
        this.I = uo8Var;
        gn7Var.getClass();
        xr4 xr4Var = dv5.b;
        oh9 oh9Var = oh9.e;
        this.Q = new ft2(oh9Var, oh9Var);
        this.s = new IdentityHashMap();
        this.w = new afe((byte) 2);
        this.N = new io5[0];
        this.O = new io5[0];
        this.R = Long.MIN_VALUE;
    }

    public static dt4 e(dt4 dt4Var, dt4 dt4Var2, boolean z) {
        jm7 jm7Var;
        int i;
        String str;
        String str2;
        dv5 dv5Var;
        int i2;
        int i3;
        String str3;
        int i4;
        xr4 xr4Var = dv5.b;
        oh9 oh9Var = oh9.e;
        int i5 = -1;
        if (dt4Var2 != null) {
            str2 = dt4Var2.l;
            jm7Var = dt4Var2.m;
            i2 = dt4Var2.N;
            i = dt4Var2.e;
            i3 = dt4Var2.f;
            str = dt4Var2.d;
            str3 = dt4Var2.b;
            dv5Var = dt4Var2.c;
        } else {
            String y = t7f.y(1, dt4Var.l);
            jm7Var = dt4Var.m;
            if (z) {
                i2 = dt4Var.N;
                i = dt4Var.e;
                i3 = dt4Var.f;
                str = dt4Var.d;
                str3 = dt4Var.b;
                str2 = y;
                dv5Var = dt4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = y;
                dv5Var = oh9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = sm7.d(str2);
        if (z) {
            int i6 = dt4Var.i;
            i5 = dt4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        ct4 ct4Var = new ct4();
        ct4Var.a = dt4Var.a;
        ct4Var.b = str3;
        ct4Var.c = dv5.q(dv5Var);
        ct4Var.r = sm7.n(dt4Var.s);
        ct4Var.s = sm7.n(d);
        ct4Var.k = str2;
        ct4Var.l = jm7Var;
        ct4Var.i = i4;
        ct4Var.j = i5;
        ct4Var.M = i2;
        ct4Var.e = i;
        ct4Var.f = i3;
        ct4Var.d = str;
        return new dt4(ct4Var);
    }

    @Override
    public final void a() {
        io5[] io5VarArr;
        dv5 dv5Var;
        long j;
        for (io5 io5Var : this.N) {
            w37 w37Var = io5Var.s;
            gn5 gn5Var = io5Var.d;
            ArrayList arrayList = io5Var.H;
            if (!arrayList.isEmpty()) {
                in5 in5Var = (in5) pph.c(arrayList);
                int c = gn5Var.c(in5Var);
                int i = in5Var.I;
                boolean z = true;
                if (c == 1) {
                    if (!in5Var.h()) {
                        if (i == -1) {
                            z = false;
                        }
                        evh.q(z);
                        sn5 b = gn5Var.g.b(in5Var.y, false);
                        b.getClass();
                        dv5 dv5Var2 = b.r;
                        int i2 = (int) (in5Var.s - b.k);
                        if (i2 < 0) {
                            j = 0;
                        } else {
                            if (i2 < dv5Var2.size()) {
                                dv5Var = ((pn5) dv5Var2.get(i2)).y;
                            } else {
                                dv5Var = b.s;
                            }
                            j = ((nn5) dv5Var.get(i)).c;
                        }
                        in5Var.e0 = j;
                    }
                } else if (c == 0) {
                    io5Var.L.post(new va5(io5Var, in5Var, (byte) 14));
                } else if (c == 2 && !io5Var.n0 && w37Var.T()) {
                    w37Var.v();
                }
            }
        }
        this.K.p(this);
    }

    @Override
    public final long b(long j) {
        this.R = j;
        for (io5 io5Var : this.N) {
            io5Var.H(j);
        }
        return j;
    }

    @Override
    public final boolean c(Uri uri, ne neVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        do5 do5Var;
        ch6 ch6Var;
        int u;
        boolean z4;
        do5 do5Var2;
        io5[] io5VarArr = this.N;
        int length = io5VarArr.length;
        int i2 = 0;
        boolean z5 = false;
        while (i2 < length) {
            io5 io5Var = io5VarArr[i2];
            gn5 gn5Var = io5Var.d;
            do5[] do5VarArr = gn5Var.e;
            HashMap hashMap = gn5Var.g.d;
            int length2 = do5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                do5 do5Var3 = do5VarArr[i3];
                de3 de3Var = (de3) hashMap.get(uri);
                if (de3Var != null) {
                    do5Var = de3Var.a;
                } else {
                    do5Var = null;
                }
                if (do5Var3.equals(do5Var)) {
                    if (!z) {
                        bh6 a = gn5Var.a(uri);
                        io5Var.r.getClass();
                        ch6Var = k4i.e(a, neVar);
                    } else {
                        ch6Var = null;
                    }
                    gn5Var.p = uri;
                    if (ch6Var != null) {
                        byte b = ch6Var.a;
                        hn5 hn5Var = gn5Var.h;
                        if (hn5Var == null || !hn5Var.k) {
                            hn5Var = null;
                        }
                        i = i2;
                        boolean z6 = false;
                        long j = ch6Var.b;
                        if (b != 1) {
                            if (b == 2) {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < do5VarArr.length) {
                                        do5 do5Var4 = do5VarArr[i4];
                                        z2 = z6;
                                        de3 de3Var2 = (de3) hashMap.get(uri);
                                        if (de3Var2 != null) {
                                            do5Var2 = de3Var2.a;
                                        } else {
                                            do5Var2 = null;
                                        }
                                        if (do5Var4.equals(do5Var2)) {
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
                                if (i4 != -1 && (u = gn5Var.s.u(i4)) != -1 && gn5Var.s.p(u, j)) {
                                    de3 de3Var3 = (de3) hashMap.get(uri);
                                    if (de3Var3 != null) {
                                        z4 = de3Var3.a(j, uri, null);
                                    } else {
                                        z4 = z2;
                                    }
                                    if (z4) {
                                        z3 = true;
                                    }
                                }
                            } else {
                                vce.b(emb.j(b, "Invalid fallback selection type: "));
                                return false;
                            }
                        } else {
                            z2 = false;
                            if (hn5Var != null) {
                                gn5Var.s.f();
                                z3 = hn5Var.a(j);
                            } else {
                                de3 de3Var4 = (de3) hashMap.get(uri);
                                if (de3Var4 != null) {
                                    z3 = de3Var4.a(j, uri, null);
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
        this.K.p(this);
        return z5;
    }

    public final io5 d(String str, int i, do5[] do5VarArr, dt4[] dt4VarArr, dt4 dt4Var, List list, Map map, long j) {
        io5 io5Var = new io5(str, i, this.J, new gn5(this.a, this.b, do5VarArr, dt4VarArr, this.c, this.d, this.w, list, this.I), map, this.r, j, dt4Var, this.e, this.f, this.h, this.n, this.H ? 1 : 0, null);
        io5Var.H(this.R);
        return io5Var;
    }

    @Override
    public final boolean f() {
        return this.Q.f();
    }

    @Override
    public final long g(defpackage.ra4[] r41, boolean[] r42, defpackage.f1a[] r43, boolean[] r44, long r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jn5.g(ra4[], boolean[], f1a[], boolean[], long):long");
    }

    @Override
    public final long j() {
        return this.Q.j();
    }

    @Override
    public final long k(long j, g7a g7aVar) {
        sn5 sn5Var;
        long j2;
        io5[] io5VarArr = this.O;
        int length = io5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            io5 io5Var = io5VarArr[i];
            if (io5Var.U == 2) {
                gn5 gn5Var = io5Var.d;
                ee3 ee3Var = gn5Var.g;
                int d = gn5Var.s.d();
                do5[] do5VarArr = gn5Var.e;
                if (d < do5VarArr.length && d != -1) {
                    sn5Var = ee3Var.b(do5VarArr[gn5Var.s.m()].b(), true);
                } else {
                    sn5Var = null;
                }
                if (sn5Var != null) {
                    dv5 dv5Var = sn5Var.r;
                    if (!dv5Var.isEmpty()) {
                        long j3 = sn5Var.h - ee3Var.P;
                        long j4 = j - j3;
                        int d2 = t7f.d(dv5Var, Long.valueOf(j4), true);
                        long j5 = ((pn5) dv5Var.get(d2)).e;
                        if (sn5Var.c && d2 != dv5Var.size() - 1) {
                            j2 = ((pn5) dv5Var.get(d2 + 1)).e;
                        } else {
                            j2 = j5;
                        }
                        return g7aVar.a(j4, j5, j2) + j3;
                    }
                }
            } else {
                i++;
            }
        }
        return j;
    }

    @Override
    public final void l() {
        io5[] io5VarArr;
        for (io5 io5Var : this.N) {
            io5Var.C();
            if (io5Var.n0 && !io5Var.X) {
                throw c78.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override
    public final long m(long j) {
        io5[] io5VarArr = this.O;
        if (io5VarArr.length > 0) {
            boolean G = io5VarArr[0].G(j, false);
            int i = 1;
            while (true) {
                io5[] io5VarArr2 = this.O;
                if (i >= io5VarArr2.length) {
                    break;
                }
                io5VarArr2[i].G(j, G);
                i++;
            }
            if (G) {
                ((SparseArray) this.w.b).clear();
            }
        }
        return j;
    }

    @Override
    public final void n(long j) {
        io5[] io5VarArr;
        for (io5 io5Var : this.O) {
            if (io5Var.W && !io5Var.A()) {
                int length = io5Var.P.length;
                for (int i = 0; i < length; i++) {
                    io5Var.P[i].k(j, io5Var.h0[i]);
                }
            }
        }
    }

    @Override
    public final long q() {
        return -9223372036854775807L;
    }

    @Override
    public final void r(e07 e07Var, long j) {
        String str;
        zd3 zd3Var;
        boolean z;
        Map map;
        io5[] io5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        dv5 dv5Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        boolean z5;
        List list;
        this.K = e07Var;
        ee3 ee3Var = this.b;
        ee3Var.e.add(this);
        wn5 wn5Var = ee3Var.w;
        wn5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        dv5 c = ee3Var.c(0);
        c.getClass();
        dv5 c2 = ee3Var.c(2);
        c2.getClass();
        dv5 c3 = ee3Var.c(3);
        c3.getClass();
        boolean isEmpty = c.isEmpty();
        this.L = 0;
        ArrayList arrayList3 = new ArrayList();
        zd3 zd3Var2 = this.a;
        boolean z6 = this.y;
        if (isEmpty) {
            str = "ID3";
            zd3Var = zd3Var2;
            z = z6;
            map = map3;
        } else {
            dt4 dt4Var = wn5Var.j;
            List list2 = wn5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                dt4 dt4Var2 = ((do5) c.get(i6)).a.a;
                int i7 = dt4Var2.B;
                String str2 = dt4Var2.l;
                if (i7 <= 0 && t7f.y(2, str2) == null) {
                    if (t7f.y(1, str2) != null) {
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
            do5[] do5VarArr = new do5[i3];
            dt4[] dt4VarArr = new dt4[i3];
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
                    do5 do5Var = (do5) c.get(i11);
                    do5VarArr[i10] = do5Var;
                    dt4VarArr[i10] = do5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = dt4VarArr[0].l;
            int x = t7f.x(2, str3);
            int i12 = 1;
            int x2 = t7f.x(1, str3);
            if ((x2 == 1 || (x2 == 0 && c2.isEmpty())) && x <= 1 && x2 + x > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            z = z6;
            io5 d = d("main", (z7 || x2 <= 0) ? 0 : 0, do5VarArr, dt4VarArr, dt4Var, list3, map3, j);
            arrayList3.add(d);
            if (z && z5) {
                ArrayList arrayList4 = new ArrayList();
                if (x > 0) {
                    dt4[] dt4VarArr2 = new dt4[i3];
                    int i13 = 0;
                    while (i13 < i3) {
                        dt4 dt4Var3 = dt4VarArr[i13];
                        dt4[] dt4VarArr3 = dt4VarArr;
                        String y = t7f.y(2, dt4Var3.l);
                        String d2 = sm7.d(y);
                        ct4 ct4Var = new ct4();
                        ct4Var.a = dt4Var3.a;
                        ct4Var.b = dt4Var3.b;
                        ct4Var.c = dv5.q(dt4Var3.c);
                        ct4Var.r = sm7.n(dt4Var3.s);
                        ct4Var.s = sm7.n(d2);
                        ct4Var.k = y;
                        ct4Var.l = dt4Var3.m;
                        ct4Var.i = dt4Var3.i;
                        ct4Var.j = dt4Var3.j;
                        ct4Var.z = dt4Var3.A;
                        ct4Var.A = dt4Var3.B;
                        ct4Var.a(dt4Var3.F);
                        ct4Var.e = dt4Var3.e;
                        ct4Var.f = dt4Var3.f;
                        ct4Var.K = dt4Var3.L;
                        dt4VarArr2[i13] = new dt4(ct4Var);
                        i13++;
                        dt4VarArr = dt4VarArr3;
                        map3 = map3;
                    }
                    dt4[] dt4VarArr4 = dt4VarArr;
                    map = map3;
                    arrayList4.add(new wwe("main", dt4VarArr2));
                    if (x2 > 0 && (dt4Var != null || c2.isEmpty())) {
                        ct4 a = e(dt4VarArr4[0], dt4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new wwe("main:audio", new dt4(a)));
                    }
                    if (list3 != null) {
                        for (int i14 = 0; i14 < list3.size(); i14++) {
                            String j2 = emb.j(i14, "main:cc:");
                            ct4 a2 = zd3Var2.e((dt4) list3.get(i14)).a();
                            a2.m = "main";
                            arrayList4.add(new wwe(j2, new dt4(a2)));
                        }
                    }
                    zd3Var = zd3Var2;
                } else {
                    map = map3;
                    zd3Var = zd3Var2;
                    dt4[] dt4VarArr5 = new dt4[i3];
                    for (int i15 = 0; i15 < i3; i15++) {
                        dt4VarArr5[i15] = e(dt4VarArr[i15], dt4Var, true);
                    }
                    arrayList4.add(new wwe("main", dt4VarArr5));
                }
                ct4 ct4Var2 = new ct4();
                str = "ID3";
                ct4Var2.a = str;
                ct4Var2.s = sm7.n("application/id3");
                ct4Var2.m = "main";
                wwe wweVar = new wwe("main:id3", new dt4(ct4Var2));
                arrayList4.add(wweVar);
                d.D((wwe[]) arrayList4.toArray(new wwe[0]), arrayList4.indexOf(wweVar));
            } else {
                map = map3;
                str = "ID3";
                zd3Var = zd3Var2;
            }
        }
        ArrayList arrayList5 = new ArrayList(c2.size());
        ArrayList arrayList6 = new ArrayList(c2.size());
        HashSet hashSet2 = new HashSet();
        int i16 = 0;
        while (i16 < c2.size()) {
            String str4 = ((do5) c2.get(i16)).a.c;
            str4.getClass();
            if (!hashSet2.add(str4)) {
                arrayList = arrayList5;
                i2 = i16;
                dv5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            } else {
                arrayList5.clear();
                arrayList6.clear();
                boolean z8 = true;
                for (int i17 = 0; i17 < c2.size(); i17++) {
                    if (str4.equals(((do5) c2.get(i17)).a.c)) {
                        do5 do5Var2 = (do5) c2.get(i17);
                        dt4 dt4Var4 = do5Var2.a.a;
                        arrayList5.add(do5Var2);
                        arrayList6.add(dt4Var4);
                        if (t7f.x(1, dt4Var4.l) == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z8 &= z2;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = t7f.a;
                arrayList = arrayList5;
                i2 = i16;
                dv5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                io5 d3 = d(concat, 1, (do5[]) arrayList5.toArray(new do5[0]), (dt4[]) arrayList6.toArray(new dt4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(d3);
                if (z && z8) {
                    String concat2 = concat.concat(":id3");
                    ct4 ct4Var3 = new ct4();
                    ct4Var3.a = str;
                    ct4Var3.s = sm7.n("application/id3");
                    ct4Var3.m = concat;
                    d3.D(new wwe[]{new wwe(concat, (dt4[]) arrayList2.toArray(new dt4[0])), new wwe(concat2, new dt4(ct4Var3))}, 1);
                }
            }
            i16 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = dv5Var;
            hashSet2 = hashSet;
            map = map2;
        }
        Map map4 = map;
        this.P = arrayList3.size();
        ArrayList arrayList7 = new ArrayList(c3.size());
        ArrayList arrayList8 = new ArrayList(c3.size());
        HashSet hashSet3 = new HashSet();
        int i18 = 0;
        while (i18 < c3.size()) {
            String str6 = ((do5) c3.get(i18)).a.c;
            str6.getClass();
            if (!hashSet3.add(str6)) {
                i = i18;
            } else {
                arrayList7.clear();
                arrayList8.clear();
                for (int i19 = 0; i19 < c3.size(); i19++) {
                    if (str6.equals(((do5) c3.get(i19)).a.c)) {
                        do5 do5Var3 = (do5) c3.get(i19);
                        arrayList7.add(do5Var3);
                        arrayList8.add(do5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                dt4[] dt4VarArr6 = (dt4[]) arrayList8.toArray(new dt4[0]);
                String str7 = t7f.a;
                xr4 xr4Var = dv5.b;
                i = i18;
                io5 d4 = d(concat3, 3, (do5[]) arrayList7.toArray(new do5[0]), dt4VarArr6, null, oh9.e, map4, j);
                arrayList3.add(d4);
                int length = dt4VarArr6.length;
                dt4[] dt4VarArr7 = new dt4[length];
                for (int i20 = 0; i20 < length; i20++) {
                    dt4VarArr7[i20] = zd3Var.e(dt4VarArr6[i20]);
                }
                d4.D(new wwe[]{new wwe(concat3, dt4VarArr7)}, new int[0]);
            }
            i18 = i + 1;
        }
        io5[] io5VarArr2 = (io5[]) arrayList3.toArray(new io5[0]);
        this.N = io5VarArr2;
        this.L = io5VarArr2.length;
        int i21 = 0;
        while (true) {
            int i22 = this.P;
            io5VarArr = this.N;
            if (i21 >= i22) {
                break;
            }
            io5VarArr[i21].d.m = true;
            i21++;
        }
        for (io5 io5Var : io5VarArr) {
            if (!io5Var.X) {
                rh6 rh6Var = new rh6();
                rh6Var.a = io5Var.j0;
                io5Var.t(new sh6(rh6Var));
            }
        }
        this.O = this.N;
    }

    @Override
    public final xwe s() {
        xwe xweVar = this.M;
        xweVar.getClass();
        return xweVar;
    }

    @Override
    public final boolean t(sh6 sh6Var) {
        io5[] io5VarArr;
        if (this.M == null) {
            for (io5 io5Var : this.N) {
                if (!io5Var.X) {
                    rh6 rh6Var = new rh6();
                    rh6Var.a = io5Var.j0;
                    io5Var.t(new sh6(rh6Var));
                }
            }
            return false;
        }
        return this.Q.t(sh6Var);
    }

    @Override
    public final long u() {
        return this.Q.u();
    }

    @Override
    public final void v(long j) {
        this.Q.v(j);
    }

    @Override
    public final void h() {
    }
}
