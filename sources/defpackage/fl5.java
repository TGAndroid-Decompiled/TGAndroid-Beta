package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
public final class fl5 implements ly6, xl5 {
    public final boolean E;
    public final cn8 F;
    public final kt4 G = new kt4(this, (byte) 5);
    public ky6 H;
    public int I;
    public m9c J;
    public em5[] K;
    public em5[] L;
    public int M;
    public et2 N;
    public final long O;
    public final nd3 a;
    public final rd3 b;
    public final bu9 c;
    public final nac d;
    public final wt3 e;
    public final tt3 f;
    public final lff h;
    public final cq n;
    public final f27 r;
    public final IdentityHashMap s;
    public final mx4 w;
    public final ol7 x;
    public final boolean y;

    public fl5(nd3 nd3Var, rd3 rd3Var, bu9 bu9Var, nac nacVar, wt3 wt3Var, tt3 tt3Var, lff lffVar, cq cqVar, f27 f27Var, ol7 ol7Var, boolean z, int i, cn8 cn8Var) {
        this.a = nd3Var;
        this.b = rd3Var;
        this.c = bu9Var;
        this.d = nacVar;
        this.e = wt3Var;
        this.f = tt3Var;
        this.h = lffVar;
        this.n = cqVar;
        this.r = f27Var;
        this.x = ol7Var;
        this.y = z;
        this.E = i;
        this.F = cn8Var;
        ol7Var.getClass();
        ws5 ws5Var = ys5.b;
        ig9 ig9Var = ig9.e;
        this.N = new et2(ig9Var, ig9Var);
        this.s = new IdentityHashMap();
        this.w = new mx4((byte) 1);
        this.K = new em5[0];
        this.L = new em5[0];
        this.O = Long.MIN_VALUE;
    }

    public static or4 i(or4 or4Var, or4 or4Var2, boolean z) {
        rk7 rk7Var;
        int i;
        String str;
        String str2;
        ys5 ys5Var;
        int i2;
        int i3;
        String str3;
        int i4;
        ws5 ws5Var = ys5.b;
        ig9 ig9Var = ig9.e;
        int i5 = -1;
        if (or4Var2 != null) {
            str2 = or4Var2.l;
            rk7Var = or4Var2.m;
            i2 = or4Var2.N;
            i = or4Var2.e;
            i3 = or4Var2.f;
            str = or4Var2.d;
            str3 = or4Var2.b;
            ys5Var = or4Var2.c;
        } else {
            String w = dkc.w(1, or4Var.l);
            rk7Var = or4Var.m;
            if (z) {
                i2 = or4Var.N;
                i = or4Var.e;
                i3 = or4Var.f;
                str = or4Var.d;
                str3 = or4Var.b;
                str2 = w;
                ys5Var = or4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = w;
                ys5Var = ig9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = al7.d(str2);
        if (z) {
            int i6 = or4Var.i;
            i5 = or4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        nr4 nr4Var = new nr4();
        nr4Var.a = or4Var.a;
        nr4Var.b = str3;
        nr4Var.c = ys5.q(ys5Var);
        nr4Var.r = al7.n(or4Var.s);
        nr4Var.s = al7.n(d);
        nr4Var.k = str2;
        nr4Var.l = rk7Var;
        nr4Var.i = i4;
        nr4Var.j = i5;
        nr4Var.M = i2;
        nr4Var.e = i;
        nr4Var.f = i3;
        nr4Var.d = str;
        return new or4(nr4Var);
    }

    @Override
    public final void a() {
        em5[] em5VarArr;
        ys5 ys5Var;
        long j;
        for (em5 em5Var : this.K) {
            f27 f27Var = em5Var.s;
            cl5 cl5Var = em5Var.d;
            ArrayList arrayList = em5Var.E;
            if (!arrayList.isEmpty()) {
                el5 el5Var = (el5) sye.b(arrayList);
                int c = cl5Var.c(el5Var);
                int i = el5Var.F;
                boolean z = true;
                if (c == 1) {
                    if (!el5Var.h()) {
                        if (i == -1) {
                            z = false;
                        }
                        u4f.p(z);
                        ol5 b = cl5Var.g.b(el5Var.y, false);
                        b.getClass();
                        ys5 ys5Var2 = b.r;
                        int i2 = (int) (el5Var.s - b.k);
                        if (i2 < 0) {
                            j = 0;
                        } else {
                            if (i2 < ys5Var2.size()) {
                                ys5Var = ((ll5) ys5Var2.get(i2)).y;
                            } else {
                                ys5Var = b.s;
                            }
                            j = ((jl5) ys5Var.get(i)).c;
                        }
                        el5Var.b0 = j;
                    }
                } else if (c == 0) {
                    em5Var.I.post(new uh5(em5Var, el5Var, (byte) 3));
                } else if (c == 2 && !em5Var.k0 && f27Var.Z()) {
                    f27Var.t();
                }
            }
        }
        this.H.q(this);
    }

    @Override
    public final boolean b(Uri uri, rd rdVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        zl5 zl5Var;
        xe6 xe6Var;
        int u;
        boolean z4;
        zl5 zl5Var2;
        em5[] em5VarArr = this.K;
        int length = em5VarArr.length;
        int i2 = 0;
        boolean z5 = false;
        while (i2 < length) {
            em5 em5Var = em5VarArr[i2];
            cl5 cl5Var = em5Var.d;
            zl5[] zl5VarArr = cl5Var.e;
            HashMap hashMap = cl5Var.g.d;
            int length2 = zl5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                zl5 zl5Var3 = zl5VarArr[i3];
                qd3 qd3Var = (qd3) hashMap.get(uri);
                if (qd3Var != null) {
                    zl5Var = qd3Var.a;
                } else {
                    zl5Var = null;
                }
                if (zl5Var3.equals(zl5Var)) {
                    if (!z) {
                        we6 a = cl5Var.a(uri);
                        em5Var.r.getClass();
                        xe6Var = lff.t3(a, rdVar);
                    } else {
                        xe6Var = null;
                    }
                    cl5Var.p = uri;
                    if (xe6Var != null) {
                        byte b = xe6Var.a;
                        dl5 dl5Var = cl5Var.h;
                        if (dl5Var == null || !dl5Var.k) {
                            dl5Var = null;
                        }
                        i = i2;
                        boolean z6 = false;
                        long j = xe6Var.b;
                        if (b != 1) {
                            if (b == 2) {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < zl5VarArr.length) {
                                        zl5 zl5Var4 = zl5VarArr[i4];
                                        z2 = z6;
                                        qd3 qd3Var2 = (qd3) hashMap.get(uri);
                                        if (qd3Var2 != null) {
                                            zl5Var2 = qd3Var2.a;
                                        } else {
                                            zl5Var2 = null;
                                        }
                                        if (zl5Var4.equals(zl5Var2)) {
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
                                if (i4 != -1 && (u = cl5Var.s.u(i4)) != -1 && cl5Var.s.p(u, j)) {
                                    qd3 qd3Var3 = (qd3) hashMap.get(uri);
                                    if (qd3Var3 != null) {
                                        z4 = qd3Var3.a(j, uri, null);
                                    } else {
                                        z4 = z2;
                                    }
                                    if (z4) {
                                        z3 = true;
                                    }
                                }
                            } else {
                                fpb.c(to9.k(b, "Invalid fallback selection type: "));
                                return false;
                            }
                        } else {
                            z2 = false;
                            if (dl5Var != null) {
                                cl5Var.s.f();
                                z3 = dl5Var.a(j);
                            } else {
                                qd3 qd3Var4 = (qd3) hashMap.get(uri);
                                if (qd3Var4 != null) {
                                    z3 = qd3Var4.a(j, uri, null);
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
        this.H.q(this);
        return z5;
    }

    @Override
    public final long c(defpackage.j94[] r41, boolean[] r42, defpackage.c0a[] r43, boolean[] r44, long r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fl5.c(j94[], boolean[], c0a[], boolean[], long):long");
    }

    @Override
    public final boolean e() {
        return this.N.e();
    }

    public final defpackage.em5 f(java.lang.String r18, int r19, defpackage.zl5[] r20, defpackage.or4[] r21, defpackage.or4 r22, java.util.List r23, java.util.Map r24, long r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fl5.f(java.lang.String, int, zl5[], or4[], or4, java.util.List, java.util.Map, long):em5");
    }

    @Override
    public final long g() {
        return this.N.g();
    }

    @Override
    public final long h(long j, d6a d6aVar) {
        ol5 ol5Var;
        long j2;
        em5[] em5VarArr = this.L;
        int length = em5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            em5 em5Var = em5VarArr[i];
            if (em5Var.R == 2) {
                cl5 cl5Var = em5Var.d;
                rd3 rd3Var = cl5Var.g;
                int d = cl5Var.s.d();
                zl5[] zl5VarArr = cl5Var.e;
                if (d < zl5VarArr.length && d != -1) {
                    ol5Var = rd3Var.b(zl5VarArr[cl5Var.s.m()].b(), true);
                } else {
                    ol5Var = null;
                }
                if (ol5Var != null) {
                    ys5 ys5Var = ol5Var.r;
                    if (!ys5Var.isEmpty()) {
                        long j3 = ol5Var.h - rd3Var.M;
                        long j4 = j - j3;
                        int d2 = dkc.d(ys5Var, Long.valueOf(j4), true);
                        long j5 = ((ll5) ys5Var.get(d2)).e;
                        if (ol5Var.c && d2 != ys5Var.size() - 1) {
                            j2 = ((ll5) ys5Var.get(d2 + 1)).e;
                        } else {
                            j2 = j5;
                        }
                        return d6aVar.a(j4, j5, j2) + j3;
                    }
                }
            } else {
                i++;
            }
        }
        return j;
    }

    @Override
    public final void j() {
        em5[] em5VarArr;
        for (em5 em5Var : this.K) {
            em5Var.C();
            if (em5Var.k0 && !em5Var.U) {
                throw u48.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override
    public final long k(long j) {
        em5[] em5VarArr = this.L;
        if (em5VarArr.length > 0) {
            boolean F = em5VarArr[0].F(j, false);
            int i = 1;
            while (true) {
                em5[] em5VarArr2 = this.L;
                if (i >= em5VarArr2.length) {
                    break;
                }
                em5VarArr2[i].F(j, F);
                i++;
            }
            if (F) {
                this.w.a.clear();
            }
        }
        return j;
    }

    @Override
    public final void l(long j) {
        em5[] em5VarArr;
        for (em5 em5Var : this.L) {
            if (em5Var.T && !em5Var.z()) {
                int length = em5Var.M.length;
                for (int i = 0; i < length; i++) {
                    em5Var.M[i].k(j, em5Var.e0[i]);
                }
            }
        }
    }

    @Override
    public final long n() {
        return -9223372036854775807L;
    }

    @Override
    public final void o(ky6 ky6Var, long j) {
        String str;
        nd3 nd3Var;
        boolean z;
        Map map;
        em5[] em5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        ys5 ys5Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        boolean z5;
        List list;
        this.H = ky6Var;
        rd3 rd3Var = this.b;
        rd3Var.e.add(this);
        sl5 sl5Var = rd3Var.w;
        sl5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        ys5 c = rd3Var.c(0);
        c.getClass();
        ys5 c2 = rd3Var.c(2);
        c2.getClass();
        ys5 c3 = rd3Var.c(3);
        c3.getClass();
        boolean isEmpty = c.isEmpty();
        this.I = 0;
        ArrayList arrayList3 = new ArrayList();
        nd3 nd3Var2 = this.a;
        boolean z6 = this.y;
        if (isEmpty) {
            str = "ID3";
            nd3Var = nd3Var2;
            z = z6;
            map = map3;
        } else {
            or4 or4Var = sl5Var.j;
            List list2 = sl5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                or4 or4Var2 = ((zl5) c.get(i6)).a.a;
                int i7 = or4Var2.B;
                String str2 = or4Var2.l;
                if (i7 <= 0 && dkc.w(2, str2) == null) {
                    if (dkc.w(1, str2) != null) {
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
            zl5[] zl5VarArr = new zl5[i3];
            or4[] or4VarArr = new or4[i3];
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
                    zl5 zl5Var = (zl5) c.get(i11);
                    zl5VarArr[i10] = zl5Var;
                    or4VarArr[i10] = zl5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = or4VarArr[0].l;
            int v = dkc.v(2, str3);
            int i12 = 1;
            int v2 = dkc.v(1, str3);
            if ((v2 == 1 || (v2 == 0 && c2.isEmpty())) && v <= 1 && v2 + v > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            z = z6;
            em5 f = f("main", (z7 || v2 <= 0) ? 0 : 0, zl5VarArr, or4VarArr, or4Var, list3, map3, j);
            arrayList3.add(f);
            if (z && z5) {
                ArrayList arrayList4 = new ArrayList();
                if (v > 0) {
                    or4[] or4VarArr2 = new or4[i3];
                    int i13 = 0;
                    while (i13 < i3) {
                        or4 or4Var3 = or4VarArr[i13];
                        or4[] or4VarArr3 = or4VarArr;
                        String w = dkc.w(2, or4Var3.l);
                        String d = al7.d(w);
                        nr4 nr4Var = new nr4();
                        nr4Var.a = or4Var3.a;
                        nr4Var.b = or4Var3.b;
                        nr4Var.c = ys5.q(or4Var3.c);
                        nr4Var.r = al7.n(or4Var3.s);
                        nr4Var.s = al7.n(d);
                        nr4Var.k = w;
                        nr4Var.l = or4Var3.m;
                        nr4Var.i = or4Var3.i;
                        nr4Var.j = or4Var3.j;
                        nr4Var.z = or4Var3.A;
                        nr4Var.A = or4Var3.B;
                        nr4Var.a(or4Var3.F);
                        nr4Var.e = or4Var3.e;
                        nr4Var.f = or4Var3.f;
                        nr4Var.K = or4Var3.L;
                        or4VarArr2[i13] = new or4(nr4Var);
                        i13++;
                        or4VarArr = or4VarArr3;
                        map3 = map3;
                    }
                    or4[] or4VarArr4 = or4VarArr;
                    map = map3;
                    arrayList4.add(new l9c("main", or4VarArr2));
                    if (v2 > 0 && (or4Var != null || c2.isEmpty())) {
                        nr4 a = i(or4VarArr4[0], or4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new l9c("main:audio", new or4(a)));
                    }
                    if (list3 != null) {
                        for (int i14 = 0; i14 < list3.size(); i14++) {
                            String k = to9.k(i14, "main:cc:");
                            nr4 a2 = nd3Var2.e((or4) list3.get(i14)).a();
                            a2.m = "main";
                            arrayList4.add(new l9c(k, new or4(a2)));
                        }
                    }
                    nd3Var = nd3Var2;
                } else {
                    map = map3;
                    nd3Var = nd3Var2;
                    or4[] or4VarArr5 = new or4[i3];
                    for (int i15 = 0; i15 < i3; i15++) {
                        or4VarArr5[i15] = i(or4VarArr[i15], or4Var, true);
                    }
                    arrayList4.add(new l9c("main", or4VarArr5));
                }
                nr4 nr4Var2 = new nr4();
                str = "ID3";
                nr4Var2.a = str;
                nr4Var2.s = al7.n("application/id3");
                nr4Var2.m = "main";
                l9c l9cVar = new l9c("main:id3", new or4(nr4Var2));
                arrayList4.add(l9cVar);
                f.D((l9c[]) arrayList4.toArray(new l9c[0]), arrayList4.indexOf(l9cVar));
            } else {
                map = map3;
                str = "ID3";
                nd3Var = nd3Var2;
            }
        }
        ArrayList arrayList5 = new ArrayList(c2.size());
        ArrayList arrayList6 = new ArrayList(c2.size());
        HashSet hashSet2 = new HashSet();
        int i16 = 0;
        while (i16 < c2.size()) {
            String str4 = ((zl5) c2.get(i16)).a.c;
            str4.getClass();
            if (!hashSet2.add(str4)) {
                arrayList = arrayList5;
                i2 = i16;
                ys5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            } else {
                arrayList5.clear();
                arrayList6.clear();
                boolean z8 = true;
                for (int i17 = 0; i17 < c2.size(); i17++) {
                    if (str4.equals(((zl5) c2.get(i17)).a.c)) {
                        zl5 zl5Var2 = (zl5) c2.get(i17);
                        or4 or4Var4 = zl5Var2.a.a;
                        arrayList5.add(zl5Var2);
                        arrayList6.add(or4Var4);
                        if (dkc.v(1, or4Var4.l) == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z8 &= z2;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = dkc.a;
                arrayList = arrayList5;
                i2 = i16;
                ys5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                em5 f2 = f(concat, 1, (zl5[]) arrayList5.toArray(new zl5[0]), (or4[]) arrayList6.toArray(new or4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(f2);
                if (z && z8) {
                    String concat2 = concat.concat(":id3");
                    nr4 nr4Var3 = new nr4();
                    nr4Var3.a = str;
                    nr4Var3.s = al7.n("application/id3");
                    nr4Var3.m = concat;
                    f2.D(new l9c[]{new l9c(concat, (or4[]) arrayList2.toArray(new or4[0])), new l9c(concat2, new or4(nr4Var3))}, 1);
                }
            }
            i16 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = ys5Var;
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
            String str6 = ((zl5) c3.get(i18)).a.c;
            str6.getClass();
            if (!hashSet3.add(str6)) {
                i = i18;
            } else {
                arrayList7.clear();
                arrayList8.clear();
                for (int i19 = 0; i19 < c3.size(); i19++) {
                    if (str6.equals(((zl5) c3.get(i19)).a.c)) {
                        zl5 zl5Var3 = (zl5) c3.get(i19);
                        arrayList7.add(zl5Var3);
                        arrayList8.add(zl5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                or4[] or4VarArr6 = (or4[]) arrayList8.toArray(new or4[0]);
                String str7 = dkc.a;
                ws5 ws5Var = ys5.b;
                i = i18;
                em5 f3 = f(concat3, 3, (zl5[]) arrayList7.toArray(new zl5[0]), or4VarArr6, null, ig9.e, map4, j);
                arrayList3.add(f3);
                int length = or4VarArr6.length;
                or4[] or4VarArr7 = new or4[length];
                for (int i20 = 0; i20 < length; i20++) {
                    or4VarArr7[i20] = nd3Var.e(or4VarArr6[i20]);
                }
                f3.D(new l9c[]{new l9c(concat3, or4VarArr7)}, new int[0]);
            }
            i18 = i + 1;
        }
        em5[] em5VarArr2 = (em5[]) arrayList3.toArray(new em5[0]);
        this.K = em5VarArr2;
        this.I = em5VarArr2.length;
        int i21 = 0;
        while (true) {
            int i22 = this.M;
            em5VarArr = this.K;
            if (i21 >= i22) {
                break;
            }
            em5VarArr[i21].d.m = true;
            i21++;
        }
        for (em5 em5Var : em5VarArr) {
            if (!em5Var.U) {
                mf6 mf6Var = new mf6();
                mf6Var.a = em5Var.g0;
                em5Var.r(new nf6(mf6Var));
            }
        }
        this.L = this.K;
    }

    @Override
    public final m9c p() {
        m9c m9cVar = this.J;
        m9cVar.getClass();
        return m9cVar;
    }

    @Override
    public final boolean r(nf6 nf6Var) {
        em5[] em5VarArr;
        if (this.J == null) {
            for (em5 em5Var : this.K) {
                if (!em5Var.U) {
                    mf6 mf6Var = new mf6();
                    mf6Var.a = em5Var.g0;
                    em5Var.r(new nf6(mf6Var));
                }
            }
            return false;
        }
        return this.N.r(nf6Var);
    }

    @Override
    public final long s() {
        return this.N.s();
    }

    @Override
    public final void t(long j) {
        this.N.t(j);
    }

    @Override
    public final void d() {
    }
}
