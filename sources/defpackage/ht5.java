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
public final class ht5 implements j77, zt5 {
    public final boolean H;
    public final jx8 I;
    public final lo4 J = new lo4(this, (byte) 10);
    public i77 K;
    public int L;
    public smc M;
    public gu5[] N;
    public gu5[] O;
    public int P;
    public cw2 Q;
    public long R;
    public final dh3 a;
    public final hh3 b;
    public final qb5 c;
    public final snc d;
    public final ly3 e;
    public final iy3 f;
    public final sye h;
    public final lr n;
    public final b73 r;
    public final IdentityHashMap s;
    public final eg9 w;
    public final ho2 x;
    public final boolean y;

    public ht5(dh3 dh3Var, hh3 hh3Var, qb5 qb5Var, snc sncVar, ly3 ly3Var, iy3 iy3Var, sye syeVar, lr lrVar, b73 b73Var, ho2 ho2Var, boolean z, int i, jx8 jx8Var) {
        this.a = dh3Var;
        this.b = hh3Var;
        this.c = qb5Var;
        this.d = sncVar;
        this.e = ly3Var;
        this.f = iy3Var;
        this.h = syeVar;
        this.n = lrVar;
        this.r = b73Var;
        this.x = ho2Var;
        this.y = z;
        this.H = i;
        this.I = jx8Var;
        ho2Var.getClass();
        bw4 bw4Var = b16.b;
        zq9 zq9Var = zq9.e;
        this.Q = new cw2(zq9Var, zq9Var);
        this.s = new IdentityHashMap();
        this.w = new eg9((byte) 22);
        this.N = new gu5[0];
        this.O = new gu5[0];
        this.R = Long.MIN_VALUE;
    }

    public static ix4 j(ix4 ix4Var, ix4 ix4Var2, boolean z) {
        qt7 qt7Var;
        int i;
        String str;
        String str2;
        b16 b16Var;
        int i2;
        int i3;
        String str3;
        int i4;
        bw4 bw4Var = b16.b;
        zq9 zq9Var = zq9.e;
        int i5 = -1;
        if (ix4Var2 != null) {
            str2 = ix4Var2.l;
            qt7Var = ix4Var2.m;
            i2 = ix4Var2.N;
            i = ix4Var2.e;
            i3 = ix4Var2.f;
            str = ix4Var2.d;
            str3 = ix4Var2.b;
            b16Var = ix4Var2.c;
        } else {
            String y = ayc.y(1, ix4Var.l);
            qt7Var = ix4Var.m;
            if (z) {
                i2 = ix4Var.N;
                i = ix4Var.e;
                i3 = ix4Var.f;
                str = ix4Var.d;
                str3 = ix4Var.b;
                str2 = y;
                b16Var = ix4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = y;
                b16Var = zq9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = zt7.d(str2);
        if (z) {
            int i6 = ix4Var.i;
            i5 = ix4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        hx4 hx4Var = new hx4();
        hx4Var.a = ix4Var.a;
        hx4Var.b = str3;
        hx4Var.c = b16.q(b16Var);
        hx4Var.r = zt7.n(ix4Var.s);
        hx4Var.s = zt7.n(d);
        hx4Var.k = str2;
        hx4Var.l = qt7Var;
        hx4Var.i = i4;
        hx4Var.j = i5;
        hx4Var.M = i2;
        hx4Var.e = i;
        hx4Var.f = i3;
        hx4Var.d = str;
        return new ix4(hx4Var);
    }

    @Override
    public final void a() {
        gu5[] gu5VarArr;
        b16 b16Var;
        long j;
        for (gu5 gu5Var : this.N) {
            bb7 bb7Var = gu5Var.s;
            et5 et5Var = gu5Var.d;
            ArrayList arrayList = gu5Var.H;
            if (!arrayList.isEmpty()) {
                gt5 gt5Var = (gt5) xef.c(arrayList);
                int c = et5Var.c(gt5Var);
                int i = gt5Var.I;
                boolean z = true;
                if (c == 1) {
                    if (!gt5Var.g()) {
                        if (i == -1) {
                            z = false;
                        }
                        alf.q(z);
                        qt5 b = et5Var.g.b(gt5Var.y, false);
                        b.getClass();
                        b16 b16Var2 = b.r;
                        int i2 = (int) (gt5Var.s - b.k);
                        if (i2 < 0) {
                            j = 0;
                        } else {
                            if (i2 < b16Var2.size()) {
                                b16Var = ((nt5) b16Var2.get(i2)).y;
                            } else {
                                b16Var = b.s;
                            }
                            j = ((lt5) b16Var.get(i)).c;
                        }
                        gt5Var.e0 = j;
                    }
                } else if (c == 0) {
                    gu5Var.L.post(new ef5(gu5Var, gt5Var, (byte) 14));
                } else if (c == 2 && !gu5Var.n0 && bb7Var.d0()) {
                    bb7Var.p();
                }
            }
        }
        this.K.R(this);
    }

    @Override
    public final long b(long j) {
        this.R = j;
        for (gu5 gu5Var : this.N) {
            gu5Var.I(j);
        }
        return j;
    }

    @Override
    public final boolean c(Uri uri, re reVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        bu5 bu5Var;
        pn6 pn6Var;
        int u;
        boolean z4;
        bu5 bu5Var2;
        gu5[] gu5VarArr = this.N;
        int length = gu5VarArr.length;
        int i2 = 0;
        boolean z5 = false;
        while (i2 < length) {
            gu5 gu5Var = gu5VarArr[i2];
            et5 et5Var = gu5Var.d;
            bu5[] bu5VarArr = et5Var.e;
            HashMap hashMap = et5Var.g.d;
            int length2 = bu5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                bu5 bu5Var3 = bu5VarArr[i3];
                gh3 gh3Var = (gh3) hashMap.get(uri);
                if (gh3Var != null) {
                    bu5Var = gh3Var.a;
                } else {
                    bu5Var = null;
                }
                if (bu5Var3.equals(bu5Var)) {
                    if (!z) {
                        on6 a = et5Var.a(uri);
                        gu5Var.r.getClass();
                        pn6Var = sye.d(a, reVar);
                    } else {
                        pn6Var = null;
                    }
                    et5Var.p = uri;
                    if (pn6Var != null) {
                        byte b = pn6Var.a;
                        ft5 ft5Var = et5Var.h;
                        if (ft5Var == null || !ft5Var.k) {
                            ft5Var = null;
                        }
                        i = i2;
                        boolean z6 = false;
                        long j = pn6Var.b;
                        if (b != 1) {
                            if (b == 2) {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < bu5VarArr.length) {
                                        bu5 bu5Var4 = bu5VarArr[i4];
                                        z2 = z6;
                                        gh3 gh3Var2 = (gh3) hashMap.get(uri);
                                        if (gh3Var2 != null) {
                                            bu5Var2 = gh3Var2.a;
                                        } else {
                                            bu5Var2 = null;
                                        }
                                        if (bu5Var4.equals(bu5Var2)) {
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
                                if (i4 != -1 && (u = et5Var.s.u(i4)) != -1 && et5Var.s.p(u, j)) {
                                    gh3 gh3Var3 = (gh3) hashMap.get(uri);
                                    if (gh3Var3 != null) {
                                        z4 = gh3Var3.a(j, uri, null);
                                    } else {
                                        z4 = z2;
                                    }
                                    if (z4) {
                                        z3 = true;
                                    }
                                }
                            } else {
                                w5c.h(dg9.m(b, "Invalid fallback selection type: "));
                                return false;
                            }
                        } else {
                            z2 = false;
                            if (ft5Var != null) {
                                et5Var.s.f();
                                z3 = ft5Var.a(j);
                            } else {
                                gh3 gh3Var4 = (gh3) hashMap.get(uri);
                                if (gh3Var4 != null) {
                                    z3 = gh3Var4.a(j, uri, null);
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
        this.K.R(this);
        return z5;
    }

    @Override
    public final long d(defpackage.ne4[] r41, boolean[] r42, defpackage.cba[] r43, boolean[] r44, long r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ht5.d(ne4[], boolean[], cba[], boolean[], long):long");
    }

    @Override
    public final boolean f() {
        return this.Q.f();
    }

    public final gu5 g(String str, int i, bu5[] bu5VarArr, ix4[] ix4VarArr, ix4 ix4Var, List list, Map map, long j) {
        gu5 gu5Var = new gu5(str, i, this.J, new et5(this.a, this.b, bu5VarArr, ix4VarArr, this.c, this.d, this.w, list, this.I), map, this.r, j, ix4Var, this.e, this.f, this.h, this.n, this.H ? 1 : 0, null);
        gu5Var.I(this.R);
        return gu5Var;
    }

    @Override
    public final long h() {
        return this.Q.h();
    }

    @Override
    public final long i(long j, jha jhaVar) {
        qt5 qt5Var;
        long j2;
        gu5[] gu5VarArr = this.O;
        int length = gu5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            gu5 gu5Var = gu5VarArr[i];
            if (gu5Var.U == 2) {
                et5 et5Var = gu5Var.d;
                hh3 hh3Var = et5Var.g;
                int d = et5Var.s.d();
                bu5[] bu5VarArr = et5Var.e;
                if (d < bu5VarArr.length && d != -1) {
                    qt5Var = hh3Var.b(bu5VarArr[et5Var.s.m()].b(), true);
                } else {
                    qt5Var = null;
                }
                if (qt5Var != null) {
                    b16 b16Var = qt5Var.r;
                    if (!b16Var.isEmpty()) {
                        long j3 = qt5Var.h - hh3Var.P;
                        long j4 = j - j3;
                        int d2 = ayc.d(b16Var, Long.valueOf(j4), true);
                        long j5 = ((nt5) b16Var.get(d2)).e;
                        if (qt5Var.c && d2 != b16Var.size() - 1) {
                            j2 = ((nt5) b16Var.get(d2 + 1)).e;
                        } else {
                            j2 = j5;
                        }
                        return jhaVar.a(j4, j5, j2) + j3;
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
        gu5[] gu5VarArr;
        for (gu5 gu5Var : this.N) {
            gu5Var.D();
            if (gu5Var.n0 && !gu5Var.X) {
                throw bf8.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override
    public final long m(long j) {
        gu5[] gu5VarArr = this.O;
        if (gu5VarArr.length > 0) {
            boolean H = gu5VarArr[0].H(j, false);
            int i = 1;
            while (true) {
                gu5[] gu5VarArr2 = this.O;
                if (i >= gu5VarArr2.length) {
                    break;
                }
                gu5VarArr2[i].H(j, H);
                i++;
            }
            if (H) {
                ((SparseArray) this.w.b).clear();
            }
        }
        return j;
    }

    @Override
    public final void n(long j) {
        gu5[] gu5VarArr;
        for (gu5 gu5Var : this.O) {
            if (gu5Var.W && !gu5Var.B()) {
                int length = gu5Var.P.length;
                for (int i = 0; i < length; i++) {
                    gu5Var.P[i].k(j, gu5Var.h0[i]);
                }
            }
        }
    }

    @Override
    public final long p() {
        return -9223372036854775807L;
    }

    @Override
    public final void q(i77 i77Var, long j) {
        String str;
        dh3 dh3Var;
        boolean z;
        Map map;
        gu5[] gu5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        b16 b16Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        boolean z5;
        List list;
        this.K = i77Var;
        hh3 hh3Var = this.b;
        hh3Var.e.add(this);
        ut5 ut5Var = hh3Var.w;
        ut5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        b16 c = hh3Var.c(0);
        c.getClass();
        b16 c2 = hh3Var.c(2);
        c2.getClass();
        b16 c3 = hh3Var.c(3);
        c3.getClass();
        boolean isEmpty = c.isEmpty();
        this.L = 0;
        ArrayList arrayList3 = new ArrayList();
        dh3 dh3Var2 = this.a;
        boolean z6 = this.y;
        if (isEmpty) {
            str = "ID3";
            dh3Var = dh3Var2;
            z = z6;
            map = map3;
        } else {
            ix4 ix4Var = ut5Var.j;
            List list2 = ut5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                ix4 ix4Var2 = ((bu5) c.get(i6)).a.a;
                int i7 = ix4Var2.B;
                String str2 = ix4Var2.l;
                if (i7 <= 0 && ayc.y(2, str2) == null) {
                    if (ayc.y(1, str2) != null) {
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
            bu5[] bu5VarArr = new bu5[i3];
            ix4[] ix4VarArr = new ix4[i3];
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
                    bu5 bu5Var = (bu5) c.get(i11);
                    bu5VarArr[i10] = bu5Var;
                    ix4VarArr[i10] = bu5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = ix4VarArr[0].l;
            int x = ayc.x(2, str3);
            int i12 = 1;
            int x2 = ayc.x(1, str3);
            if ((x2 == 1 || (x2 == 0 && c2.isEmpty())) && x <= 1 && x2 + x > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            z = z6;
            gu5 g = g("main", (z7 || x2 <= 0) ? 0 : 0, bu5VarArr, ix4VarArr, ix4Var, list3, map3, j);
            arrayList3.add(g);
            if (z && z5) {
                ArrayList arrayList4 = new ArrayList();
                if (x > 0) {
                    ix4[] ix4VarArr2 = new ix4[i3];
                    int i13 = 0;
                    while (i13 < i3) {
                        ix4 ix4Var3 = ix4VarArr[i13];
                        ix4[] ix4VarArr3 = ix4VarArr;
                        String y = ayc.y(2, ix4Var3.l);
                        String d = zt7.d(y);
                        hx4 hx4Var = new hx4();
                        hx4Var.a = ix4Var3.a;
                        hx4Var.b = ix4Var3.b;
                        hx4Var.c = b16.q(ix4Var3.c);
                        hx4Var.r = zt7.n(ix4Var3.s);
                        hx4Var.s = zt7.n(d);
                        hx4Var.k = y;
                        hx4Var.l = ix4Var3.m;
                        hx4Var.i = ix4Var3.i;
                        hx4Var.j = ix4Var3.j;
                        hx4Var.z = ix4Var3.A;
                        hx4Var.A = ix4Var3.B;
                        hx4Var.a(ix4Var3.F);
                        hx4Var.e = ix4Var3.e;
                        hx4Var.f = ix4Var3.f;
                        hx4Var.K = ix4Var3.L;
                        ix4VarArr2[i13] = new ix4(hx4Var);
                        i13++;
                        ix4VarArr = ix4VarArr3;
                        map3 = map3;
                    }
                    ix4[] ix4VarArr4 = ix4VarArr;
                    map = map3;
                    arrayList4.add(new rmc("main", ix4VarArr2));
                    if (x2 > 0 && (ix4Var != null || c2.isEmpty())) {
                        hx4 a = j(ix4VarArr4[0], ix4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new rmc("main:audio", new ix4(a)));
                    }
                    if (list3 != null) {
                        for (int i14 = 0; i14 < list3.size(); i14++) {
                            String m = dg9.m(i14, "main:cc:");
                            hx4 a2 = dh3Var2.e((ix4) list3.get(i14)).a();
                            a2.m = "main";
                            arrayList4.add(new rmc(m, new ix4(a2)));
                        }
                    }
                    dh3Var = dh3Var2;
                } else {
                    map = map3;
                    dh3Var = dh3Var2;
                    ix4[] ix4VarArr5 = new ix4[i3];
                    for (int i15 = 0; i15 < i3; i15++) {
                        ix4VarArr5[i15] = j(ix4VarArr[i15], ix4Var, true);
                    }
                    arrayList4.add(new rmc("main", ix4VarArr5));
                }
                hx4 hx4Var2 = new hx4();
                str = "ID3";
                hx4Var2.a = str;
                hx4Var2.s = zt7.n("application/id3");
                hx4Var2.m = "main";
                rmc rmcVar = new rmc("main:id3", new ix4(hx4Var2));
                arrayList4.add(rmcVar);
                g.E((rmc[]) arrayList4.toArray(new rmc[0]), arrayList4.indexOf(rmcVar));
            } else {
                map = map3;
                str = "ID3";
                dh3Var = dh3Var2;
            }
        }
        ArrayList arrayList5 = new ArrayList(c2.size());
        ArrayList arrayList6 = new ArrayList(c2.size());
        HashSet hashSet2 = new HashSet();
        int i16 = 0;
        while (i16 < c2.size()) {
            String str4 = ((bu5) c2.get(i16)).a.c;
            str4.getClass();
            if (!hashSet2.add(str4)) {
                arrayList = arrayList5;
                i2 = i16;
                b16Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            } else {
                arrayList5.clear();
                arrayList6.clear();
                boolean z8 = true;
                for (int i17 = 0; i17 < c2.size(); i17++) {
                    if (str4.equals(((bu5) c2.get(i17)).a.c)) {
                        bu5 bu5Var2 = (bu5) c2.get(i17);
                        ix4 ix4Var4 = bu5Var2.a.a;
                        arrayList5.add(bu5Var2);
                        arrayList6.add(ix4Var4);
                        if (ayc.x(1, ix4Var4.l) == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z8 &= z2;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = ayc.a;
                arrayList = arrayList5;
                i2 = i16;
                b16Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                gu5 g2 = g(concat, 1, (bu5[]) arrayList5.toArray(new bu5[0]), (ix4[]) arrayList6.toArray(new ix4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(g2);
                if (z && z8) {
                    String concat2 = concat.concat(":id3");
                    hx4 hx4Var3 = new hx4();
                    hx4Var3.a = str;
                    hx4Var3.s = zt7.n("application/id3");
                    hx4Var3.m = concat;
                    g2.E(new rmc[]{new rmc(concat, (ix4[]) arrayList2.toArray(new ix4[0])), new rmc(concat2, new ix4(hx4Var3))}, 1);
                }
            }
            i16 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = b16Var;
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
            String str6 = ((bu5) c3.get(i18)).a.c;
            str6.getClass();
            if (!hashSet3.add(str6)) {
                i = i18;
            } else {
                arrayList7.clear();
                arrayList8.clear();
                for (int i19 = 0; i19 < c3.size(); i19++) {
                    if (str6.equals(((bu5) c3.get(i19)).a.c)) {
                        bu5 bu5Var3 = (bu5) c3.get(i19);
                        arrayList7.add(bu5Var3);
                        arrayList8.add(bu5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                ix4[] ix4VarArr6 = (ix4[]) arrayList8.toArray(new ix4[0]);
                String str7 = ayc.a;
                bw4 bw4Var = b16.b;
                i = i18;
                gu5 g3 = g(concat3, 3, (bu5[]) arrayList7.toArray(new bu5[0]), ix4VarArr6, null, zq9.e, map4, j);
                arrayList3.add(g3);
                int length = ix4VarArr6.length;
                ix4[] ix4VarArr7 = new ix4[length];
                for (int i20 = 0; i20 < length; i20++) {
                    ix4VarArr7[i20] = dh3Var.e(ix4VarArr6[i20]);
                }
                g3.E(new rmc[]{new rmc(concat3, ix4VarArr7)}, new int[0]);
            }
            i18 = i + 1;
        }
        gu5[] gu5VarArr2 = (gu5[]) arrayList3.toArray(new gu5[0]);
        this.N = gu5VarArr2;
        this.L = gu5VarArr2.length;
        int i21 = 0;
        while (true) {
            int i22 = this.P;
            gu5VarArr = this.N;
            if (i21 >= i22) {
                break;
            }
            gu5VarArr[i21].d.m = true;
            i21++;
        }
        for (gu5 gu5Var : gu5VarArr) {
            if (!gu5Var.X) {
                eo6 eo6Var = new eo6();
                eo6Var.a = gu5Var.j0;
                gu5Var.t(new fo6(eo6Var));
            }
        }
        this.O = this.N;
    }

    @Override
    public final smc s() {
        smc smcVar = this.M;
        smcVar.getClass();
        return smcVar;
    }

    @Override
    public final boolean t(fo6 fo6Var) {
        gu5[] gu5VarArr;
        if (this.M == null) {
            for (gu5 gu5Var : this.N) {
                if (!gu5Var.X) {
                    eo6 eo6Var = new eo6();
                    eo6Var.a = gu5Var.j0;
                    gu5Var.t(new fo6(eo6Var));
                }
            }
            return false;
        }
        return this.Q.t(fo6Var);
    }

    @Override
    public final long v() {
        return this.Q.v();
    }

    @Override
    public final void w(long j) {
        this.Q.w(j);
    }

    @Override
    public final void e() {
    }
}
