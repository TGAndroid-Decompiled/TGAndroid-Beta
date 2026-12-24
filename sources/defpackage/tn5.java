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
public final class tn5 implements h17, lo5 {
    public final boolean E;
    public final vq8 F;
    public final pr4 G = new pr4(this, (byte) 7);
    public g17 H;
    public int I;
    public tec J;
    public so5[] K;
    public so5[] L;
    public int M;
    public st2 N;
    public final long O;
    public final yd3 a;
    public final de3 b;
    public final mnd c;
    public final ufc d;
    public final qu3 e;
    public final nu3 f;
    public final klf h;
    public final kq n;
    public final ue3 r;
    public final IdentityHashMap s;
    public final wh8 w;
    public final mo7 x;
    public final boolean y;

    public tn5(yd3 yd3Var, de3 de3Var, mnd mndVar, ufc ufcVar, qu3 qu3Var, nu3 nu3Var, klf klfVar, kq kqVar, ue3 ue3Var, mo7 mo7Var, boolean z, int i, vq8 vq8Var) {
        this.a = yd3Var;
        this.b = de3Var;
        this.c = mndVar;
        this.d = ufcVar;
        this.e = qu3Var;
        this.f = nu3Var;
        this.h = klfVar;
        this.n = kqVar;
        this.r = ue3Var;
        this.x = mo7Var;
        this.y = z;
        this.E = i;
        this.F = vq8Var;
        mo7Var.getClass();
        jv5 jv5Var = lv5.b;
        gk9 gk9Var = gk9.e;
        this.N = new st2(gk9Var, gk9Var);
        this.s = new IdentityHashMap();
        this.w = new wh8((byte) 26);
        this.K = new so5[0];
        this.L = new so5[0];
        this.O = Long.MIN_VALUE;
    }

    public static is4 f(is4 is4Var, is4 is4Var2, boolean z) {
        pn7 pn7Var;
        int i;
        String str;
        String str2;
        lv5 lv5Var;
        int i2;
        int i3;
        String str3;
        int i4;
        jv5 jv5Var = lv5.b;
        gk9 gk9Var = gk9.e;
        int i5 = -1;
        if (is4Var2 != null) {
            str2 = is4Var2.l;
            pn7Var = is4Var2.m;
            i2 = is4Var2.N;
            i = is4Var2.e;
            i3 = is4Var2.f;
            str = is4Var2.d;
            str3 = is4Var2.b;
            lv5Var = is4Var2.c;
        } else {
            String w = spc.w(1, is4Var.l);
            pn7Var = is4Var.m;
            if (z) {
                i2 = is4Var.N;
                i = is4Var.e;
                i3 = is4Var.f;
                str = is4Var.d;
                str3 = is4Var.b;
                str2 = w;
                lv5Var = is4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = w;
                lv5Var = gk9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = yn7.d(str2);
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
        hs4Var.c = lv5.q(lv5Var);
        hs4Var.r = yn7.n(is4Var.s);
        hs4Var.s = yn7.n(d);
        hs4Var.k = str2;
        hs4Var.l = pn7Var;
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
        so5[] so5VarArr;
        lv5 lv5Var;
        long j;
        for (so5 so5Var : this.K) {
            b57 b57Var = so5Var.s;
            qn5 qn5Var = so5Var.d;
            ArrayList arrayList = so5Var.E;
            if (!arrayList.isEmpty()) {
                sn5 sn5Var = (sn5) s4f.b(arrayList);
                int c = qn5Var.c(sn5Var);
                int i = sn5Var.F;
                boolean z = true;
                if (c == 1) {
                    if (!sn5Var.h()) {
                        if (i == -1) {
                            z = false;
                        }
                        uaf.p(z);
                        co5 b = qn5Var.g.b(sn5Var.y, false);
                        b.getClass();
                        lv5 lv5Var2 = b.r;
                        int i2 = (int) (sn5Var.s - b.k);
                        if (i2 < 0) {
                            j = 0;
                        } else {
                            if (i2 < lv5Var2.size()) {
                                lv5Var = ((zn5) lv5Var2.get(i2)).y;
                            } else {
                                lv5Var = b.s;
                            }
                            j = ((xn5) lv5Var.get(i)).c;
                        }
                        sn5Var.b0 = j;
                    }
                } else if (c == 0) {
                    so5Var.I.post(new ek5(so5Var, sn5Var, (byte) 6));
                } else if (c == 2 && !so5Var.k0 && b57Var.a0()) {
                    b57Var.n();
                }
            }
        }
        this.H.f(this);
    }

    @Override
    public final boolean b(Uri uri, qd qdVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        no5 no5Var;
        oh6 oh6Var;
        int u;
        boolean z4;
        no5 no5Var2;
        so5[] so5VarArr = this.K;
        int length = so5VarArr.length;
        int i2 = 0;
        boolean z5 = false;
        while (i2 < length) {
            so5 so5Var = so5VarArr[i2];
            qn5 qn5Var = so5Var.d;
            no5[] no5VarArr = qn5Var.e;
            HashMap hashMap = qn5Var.g.d;
            int length2 = no5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                no5 no5Var3 = no5VarArr[i3];
                ce3 ce3Var = (ce3) hashMap.get(uri);
                if (ce3Var != null) {
                    no5Var = ce3Var.a;
                } else {
                    no5Var = null;
                }
                if (no5Var3.equals(no5Var)) {
                    if (!z) {
                        nh6 a = qn5Var.a(uri);
                        so5Var.r.getClass();
                        oh6Var = klf.u3(a, qdVar);
                    } else {
                        oh6Var = null;
                    }
                    qn5Var.p = uri;
                    if (oh6Var != null) {
                        byte b = oh6Var.a;
                        rn5 rn5Var = qn5Var.h;
                        if (rn5Var == null || !rn5Var.k) {
                            rn5Var = null;
                        }
                        i = i2;
                        boolean z6 = false;
                        long j = oh6Var.b;
                        if (b != 1) {
                            if (b == 2) {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < no5VarArr.length) {
                                        no5 no5Var4 = no5VarArr[i4];
                                        z2 = z6;
                                        ce3 ce3Var2 = (ce3) hashMap.get(uri);
                                        if (ce3Var2 != null) {
                                            no5Var2 = ce3Var2.a;
                                        } else {
                                            no5Var2 = null;
                                        }
                                        if (no5Var4.equals(no5Var2)) {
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
                                if (i4 != -1 && (u = qn5Var.s.u(i4)) != -1 && qn5Var.s.p(u, j)) {
                                    ce3 ce3Var3 = (ce3) hashMap.get(uri);
                                    if (ce3Var3 != null) {
                                        z4 = ce3Var3.a(j, uri, null);
                                    } else {
                                        z4 = z2;
                                    }
                                    if (z4) {
                                        z3 = true;
                                    }
                                }
                            } else {
                                cub.b(nu9.k(b, "Invalid fallback selection type: "));
                                return false;
                            }
                        } else {
                            z2 = false;
                            if (rn5Var != null) {
                                qn5Var.s.f();
                                z3 = rn5Var.a(j);
                            } else {
                                ce3 ce3Var4 = (ce3) hashMap.get(uri);
                                if (ce3Var4 != null) {
                                    z3 = ce3Var4.a(j, uri, null);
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
        this.H.f(this);
        return z5;
    }

    @Override
    public final long c(defpackage.aa4[] r41, boolean[] r42, defpackage.t3a[] r43, boolean[] r44, long r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tn5.c(aa4[], boolean[], t3a[], boolean[], long):long");
    }

    public final defpackage.so5 d(java.lang.String r18, int r19, defpackage.no5[] r20, defpackage.is4[] r21, defpackage.is4 r22, java.util.List r23, java.util.Map r24, long r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tn5.d(java.lang.String, int, no5[], is4[], is4, java.util.List, java.util.Map, long):so5");
    }

    @Override
    public final boolean g() {
        return this.N.g();
    }

    @Override
    public final long h() {
        return this.N.h();
    }

    @Override
    public final long i(long j, w9a w9aVar) {
        co5 co5Var;
        long j2;
        so5[] so5VarArr = this.L;
        int length = so5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            so5 so5Var = so5VarArr[i];
            if (so5Var.R == 2) {
                qn5 qn5Var = so5Var.d;
                de3 de3Var = qn5Var.g;
                int d = qn5Var.s.d();
                no5[] no5VarArr = qn5Var.e;
                if (d < no5VarArr.length && d != -1) {
                    co5Var = de3Var.b(no5VarArr[qn5Var.s.m()].b(), true);
                } else {
                    co5Var = null;
                }
                if (co5Var != null) {
                    lv5 lv5Var = co5Var.r;
                    if (!lv5Var.isEmpty()) {
                        long j3 = co5Var.h - de3Var.M;
                        long j4 = j - j3;
                        int d2 = spc.d(lv5Var, Long.valueOf(j4), true);
                        long j5 = ((zn5) lv5Var.get(d2)).e;
                        if (co5Var.c && d2 != lv5Var.size() - 1) {
                            j2 = ((zn5) lv5Var.get(d2 + 1)).e;
                        } else {
                            j2 = j5;
                        }
                        return w9aVar.a(j4, j5, j2) + j3;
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
        so5[] so5VarArr;
        for (so5 so5Var : this.K) {
            so5Var.D();
            if (so5Var.k0 && !so5Var.U) {
                throw p88.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override
    public final long l(long j) {
        so5[] so5VarArr = this.L;
        if (so5VarArr.length > 0) {
            boolean G = so5VarArr[0].G(j, false);
            int i = 1;
            while (true) {
                so5[] so5VarArr2 = this.L;
                if (i >= so5VarArr2.length) {
                    break;
                }
                so5VarArr2[i].G(j, G);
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
        so5[] so5VarArr;
        for (so5 so5Var : this.L) {
            if (so5Var.T && !so5Var.B()) {
                int length = so5Var.M.length;
                for (int i = 0; i < length; i++) {
                    so5Var.M[i].k(j, so5Var.e0[i]);
                }
            }
        }
    }

    @Override
    public final long p() {
        return -9223372036854775807L;
    }

    @Override
    public final void q(g17 g17Var, long j) {
        String str;
        yd3 yd3Var;
        boolean z;
        Map map;
        so5[] so5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        lv5 lv5Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        boolean z5;
        List list;
        this.H = g17Var;
        de3 de3Var = this.b;
        de3Var.e.add(this);
        go5 go5Var = de3Var.w;
        go5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        lv5 c = de3Var.c(0);
        c.getClass();
        lv5 c2 = de3Var.c(2);
        c2.getClass();
        lv5 c3 = de3Var.c(3);
        c3.getClass();
        boolean isEmpty = c.isEmpty();
        this.I = 0;
        ArrayList arrayList3 = new ArrayList();
        yd3 yd3Var2 = this.a;
        boolean z6 = this.y;
        if (isEmpty) {
            str = "ID3";
            yd3Var = yd3Var2;
            z = z6;
            map = map3;
        } else {
            is4 is4Var = go5Var.j;
            List list2 = go5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                is4 is4Var2 = ((no5) c.get(i6)).a.a;
                int i7 = is4Var2.B;
                String str2 = is4Var2.l;
                if (i7 <= 0 && spc.w(2, str2) == null) {
                    if (spc.w(1, str2) != null) {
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
            no5[] no5VarArr = new no5[i3];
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
                    no5 no5Var = (no5) c.get(i11);
                    no5VarArr[i10] = no5Var;
                    is4VarArr[i10] = no5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = is4VarArr[0].l;
            int v = spc.v(2, str3);
            int i12 = 1;
            int v2 = spc.v(1, str3);
            if ((v2 == 1 || (v2 == 0 && c2.isEmpty())) && v <= 1 && v2 + v > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            z = z6;
            so5 d = d("main", (z7 || v2 <= 0) ? 0 : 0, no5VarArr, is4VarArr, is4Var, list3, map3, j);
            arrayList3.add(d);
            if (z && z5) {
                ArrayList arrayList4 = new ArrayList();
                if (v > 0) {
                    is4[] is4VarArr2 = new is4[i3];
                    int i13 = 0;
                    while (i13 < i3) {
                        is4 is4Var3 = is4VarArr[i13];
                        is4[] is4VarArr3 = is4VarArr;
                        String w = spc.w(2, is4Var3.l);
                        String d2 = yn7.d(w);
                        hs4 hs4Var = new hs4();
                        hs4Var.a = is4Var3.a;
                        hs4Var.b = is4Var3.b;
                        hs4Var.c = lv5.q(is4Var3.c);
                        hs4Var.r = yn7.n(is4Var3.s);
                        hs4Var.s = yn7.n(d2);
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
                    arrayList4.add(new sec("main", is4VarArr2));
                    if (v2 > 0 && (is4Var != null || c2.isEmpty())) {
                        hs4 a = f(is4VarArr4[0], is4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new sec("main:audio", new is4(a)));
                    }
                    if (list3 != null) {
                        for (int i14 = 0; i14 < list3.size(); i14++) {
                            String k = nu9.k(i14, "main:cc:");
                            hs4 a2 = yd3Var2.e((is4) list3.get(i14)).a();
                            a2.m = "main";
                            arrayList4.add(new sec(k, new is4(a2)));
                        }
                    }
                    yd3Var = yd3Var2;
                } else {
                    map = map3;
                    yd3Var = yd3Var2;
                    is4[] is4VarArr5 = new is4[i3];
                    for (int i15 = 0; i15 < i3; i15++) {
                        is4VarArr5[i15] = f(is4VarArr[i15], is4Var, true);
                    }
                    arrayList4.add(new sec("main", is4VarArr5));
                }
                hs4 hs4Var2 = new hs4();
                str = "ID3";
                hs4Var2.a = str;
                hs4Var2.s = yn7.n("application/id3");
                hs4Var2.m = "main";
                sec secVar = new sec("main:id3", new is4(hs4Var2));
                arrayList4.add(secVar);
                d.E((sec[]) arrayList4.toArray(new sec[0]), arrayList4.indexOf(secVar));
            } else {
                map = map3;
                str = "ID3";
                yd3Var = yd3Var2;
            }
        }
        ArrayList arrayList5 = new ArrayList(c2.size());
        ArrayList arrayList6 = new ArrayList(c2.size());
        HashSet hashSet2 = new HashSet();
        int i16 = 0;
        while (i16 < c2.size()) {
            String str4 = ((no5) c2.get(i16)).a.c;
            str4.getClass();
            if (!hashSet2.add(str4)) {
                arrayList = arrayList5;
                i2 = i16;
                lv5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            } else {
                arrayList5.clear();
                arrayList6.clear();
                boolean z8 = true;
                for (int i17 = 0; i17 < c2.size(); i17++) {
                    if (str4.equals(((no5) c2.get(i17)).a.c)) {
                        no5 no5Var2 = (no5) c2.get(i17);
                        is4 is4Var4 = no5Var2.a.a;
                        arrayList5.add(no5Var2);
                        arrayList6.add(is4Var4);
                        if (spc.v(1, is4Var4.l) == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z8 &= z2;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = spc.a;
                arrayList = arrayList5;
                i2 = i16;
                lv5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                so5 d3 = d(concat, 1, (no5[]) arrayList5.toArray(new no5[0]), (is4[]) arrayList6.toArray(new is4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(d3);
                if (z && z8) {
                    String concat2 = concat.concat(":id3");
                    hs4 hs4Var3 = new hs4();
                    hs4Var3.a = str;
                    hs4Var3.s = yn7.n("application/id3");
                    hs4Var3.m = concat;
                    d3.E(new sec[]{new sec(concat, (is4[]) arrayList2.toArray(new is4[0])), new sec(concat2, new is4(hs4Var3))}, 1);
                }
            }
            i16 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = lv5Var;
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
            String str6 = ((no5) c3.get(i18)).a.c;
            str6.getClass();
            if (!hashSet3.add(str6)) {
                i = i18;
            } else {
                arrayList7.clear();
                arrayList8.clear();
                for (int i19 = 0; i19 < c3.size(); i19++) {
                    if (str6.equals(((no5) c3.get(i19)).a.c)) {
                        no5 no5Var3 = (no5) c3.get(i19);
                        arrayList7.add(no5Var3);
                        arrayList8.add(no5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                is4[] is4VarArr6 = (is4[]) arrayList8.toArray(new is4[0]);
                String str7 = spc.a;
                jv5 jv5Var = lv5.b;
                i = i18;
                so5 d4 = d(concat3, 3, (no5[]) arrayList7.toArray(new no5[0]), is4VarArr6, null, gk9.e, map4, j);
                arrayList3.add(d4);
                int length = is4VarArr6.length;
                is4[] is4VarArr7 = new is4[length];
                for (int i20 = 0; i20 < length; i20++) {
                    is4VarArr7[i20] = yd3Var.e(is4VarArr6[i20]);
                }
                d4.E(new sec[]{new sec(concat3, is4VarArr7)}, new int[0]);
            }
            i18 = i + 1;
        }
        so5[] so5VarArr2 = (so5[]) arrayList3.toArray(new so5[0]);
        this.K = so5VarArr2;
        this.I = so5VarArr2.length;
        int i21 = 0;
        while (true) {
            int i22 = this.M;
            so5VarArr = this.K;
            if (i21 >= i22) {
                break;
            }
            so5VarArr[i21].d.m = true;
            i21++;
        }
        for (so5 so5Var : so5VarArr) {
            if (!so5Var.U) {
                di6 di6Var = new di6();
                di6Var.a = so5Var.g0;
                so5Var.t(new ei6(di6Var));
            }
        }
        this.L = this.K;
    }

    @Override
    public final tec s() {
        tec tecVar = this.J;
        tecVar.getClass();
        return tecVar;
    }

    @Override
    public final boolean t(ei6 ei6Var) {
        so5[] so5VarArr;
        if (this.J == null) {
            for (so5 so5Var : this.K) {
                if (!so5Var.U) {
                    di6 di6Var = new di6();
                    di6Var.a = so5Var.g0;
                    so5Var.t(new ei6(di6Var));
                }
            }
            return false;
        }
        return this.N.t(ei6Var);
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
    public final void e() {
    }
}
