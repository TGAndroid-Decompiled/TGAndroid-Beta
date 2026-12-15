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
public final class gn5 implements d07, yn5 {
    public final boolean E;
    public final dp8 F;
    public final xl4 G = new xl4(this, (byte) 9);
    public c07 H;
    public int I;
    public ccc J;
    public fo5[] K;
    public fo5[] L;
    public int M;
    public ut2 N;
    public final long O;
    public final ee3 a;
    public final ie3 b;
    public final yi9 c;
    public final ddc d;
    public final pu3 e;
    public final mu3 f;
    public final aif h;
    public final kq n;
    public final w37 r;
    public final IdentityHashMap s;
    public final lx8 w;
    public final in7 x;
    public final boolean y;

    public gn5(ee3 ee3Var, ie3 ie3Var, yi9 yi9Var, ddc ddcVar, pu3 pu3Var, mu3 mu3Var, aif aifVar, kq kqVar, w37 w37Var, in7 in7Var, boolean z, int i, dp8 dp8Var) {
        this.a = ee3Var;
        this.b = ie3Var;
        this.c = yi9Var;
        this.d = ddcVar;
        this.e = pu3Var;
        this.f = mu3Var;
        this.h = aifVar;
        this.n = kqVar;
        this.r = w37Var;
        this.x = in7Var;
        this.y = z;
        this.E = i;
        this.F = dp8Var;
        in7Var.getClass();
        xu5 xu5Var = zu5.b;
        ji9 ji9Var = ji9.e;
        this.N = new ut2(ji9Var, ji9Var);
        this.s = new IdentityHashMap();
        this.w = new lx8((byte) 24);
        this.K = new fo5[0];
        this.L = new fo5[0];
        this.O = Long.MIN_VALUE;
    }

    public static is4 i(is4 is4Var, is4 is4Var2, boolean z) {
        lm7 lm7Var;
        int i;
        String str;
        String str2;
        zu5 zu5Var;
        int i2;
        int i3;
        String str3;
        int i4;
        xu5 xu5Var = zu5.b;
        ji9 ji9Var = ji9.e;
        int i5 = -1;
        if (is4Var2 != null) {
            str2 = is4Var2.l;
            lm7Var = is4Var2.m;
            i2 = is4Var2.N;
            i = is4Var2.e;
            i3 = is4Var2.f;
            str = is4Var2.d;
            str3 = is4Var2.b;
            zu5Var = is4Var2.c;
        } else {
            String w = pmc.w(1, is4Var.l);
            lm7Var = is4Var.m;
            if (z) {
                i2 = is4Var.N;
                i = is4Var.e;
                i3 = is4Var.f;
                str = is4Var.d;
                str3 = is4Var.b;
                str2 = w;
                zu5Var = is4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = w;
                zu5Var = ji9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = um7.d(str2);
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
        hs4Var.c = zu5.q(zu5Var);
        hs4Var.r = um7.n(is4Var.s);
        hs4Var.s = um7.n(d);
        hs4Var.k = str2;
        hs4Var.l = lm7Var;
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
        fo5[] fo5VarArr;
        zu5 zu5Var;
        long j;
        for (fo5 fo5Var : this.K) {
            w37 w37Var = fo5Var.s;
            dn5 dn5Var = fo5Var.d;
            ArrayList arrayList = fo5Var.E;
            if (!arrayList.isEmpty()) {
                fn5 fn5Var = (fn5) n1f.b(arrayList);
                int c = dn5Var.c(fn5Var);
                int i = fn5Var.F;
                boolean z = true;
                if (c == 1) {
                    if (!fn5Var.h()) {
                        if (i == -1) {
                            z = false;
                        }
                        m7f.p(z);
                        pn5 b = dn5Var.g.b(fn5Var.y, false);
                        b.getClass();
                        zu5 zu5Var2 = b.r;
                        int i2 = (int) (fn5Var.s - b.k);
                        if (i2 < 0) {
                            j = 0;
                        } else {
                            if (i2 < zu5Var2.size()) {
                                zu5Var = ((mn5) zu5Var2.get(i2)).y;
                            } else {
                                zu5Var = b.s;
                            }
                            j = ((kn5) zu5Var.get(i)).c;
                        }
                        fn5Var.b0 = j;
                    }
                } else if (c == 0) {
                    fo5Var.I.post(new sj5(fo5Var, fn5Var, (byte) 5));
                } else if (c == 2 && !fo5Var.k0 && w37Var.Y()) {
                    w37Var.s();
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
        ao5 ao5Var;
        ah6 ah6Var;
        int u;
        boolean z4;
        ao5 ao5Var2;
        fo5[] fo5VarArr = this.K;
        int length = fo5VarArr.length;
        int i2 = 0;
        boolean z5 = false;
        while (i2 < length) {
            fo5 fo5Var = fo5VarArr[i2];
            dn5 dn5Var = fo5Var.d;
            ao5[] ao5VarArr = dn5Var.e;
            HashMap hashMap = dn5Var.g.d;
            int length2 = ao5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                ao5 ao5Var3 = ao5VarArr[i3];
                he3 he3Var = (he3) hashMap.get(uri);
                if (he3Var != null) {
                    ao5Var = he3Var.a;
                } else {
                    ao5Var = null;
                }
                if (ao5Var3.equals(ao5Var)) {
                    if (!z) {
                        zg6 a = dn5Var.a(uri);
                        fo5Var.r.getClass();
                        ah6Var = aif.u3(a, qdVar);
                    } else {
                        ah6Var = null;
                    }
                    dn5Var.p = uri;
                    if (ah6Var != null) {
                        byte b = ah6Var.a;
                        en5 en5Var = dn5Var.h;
                        if (en5Var == null || !en5Var.k) {
                            en5Var = null;
                        }
                        i = i2;
                        boolean z6 = false;
                        long j = ah6Var.b;
                        if (b != 1) {
                            if (b == 2) {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < ao5VarArr.length) {
                                        ao5 ao5Var4 = ao5VarArr[i4];
                                        z2 = z6;
                                        he3 he3Var2 = (he3) hashMap.get(uri);
                                        if (he3Var2 != null) {
                                            ao5Var2 = he3Var2.a;
                                        } else {
                                            ao5Var2 = null;
                                        }
                                        if (ao5Var4.equals(ao5Var2)) {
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
                                if (i4 != -1 && (u = dn5Var.s.u(i4)) != -1 && dn5Var.s.p(u, j)) {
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
                                trb.b(qs9.j(b, "Invalid fallback selection type: "));
                                return false;
                            }
                        } else {
                            z2 = false;
                            if (en5Var != null) {
                                dn5Var.s.f();
                                z3 = en5Var.a(j);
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

    public final defpackage.fo5 c(java.lang.String r18, int r19, defpackage.ao5[] r20, defpackage.is4[] r21, defpackage.is4 r22, java.util.List r23, java.util.Map r24, long r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gn5.c(java.lang.String, int, ao5[], is4[], is4, java.util.List, java.util.Map, long):fo5");
    }

    @Override
    public final boolean d() {
        return this.N.d();
    }

    @Override
    public final long e(defpackage.da4[] r41, boolean[] r42, defpackage.y1a[] r43, boolean[] r44, long r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gn5.e(da4[], boolean[], y1a[], boolean[], long):long");
    }

    @Override
    public final long g() {
        return this.N.g();
    }

    @Override
    public final long h(long j, z7a z7aVar) {
        pn5 pn5Var;
        long j2;
        fo5[] fo5VarArr = this.L;
        int length = fo5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            fo5 fo5Var = fo5VarArr[i];
            if (fo5Var.R == 2) {
                dn5 dn5Var = fo5Var.d;
                ie3 ie3Var = dn5Var.g;
                int d = dn5Var.s.d();
                ao5[] ao5VarArr = dn5Var.e;
                if (d < ao5VarArr.length && d != -1) {
                    pn5Var = ie3Var.b(ao5VarArr[dn5Var.s.m()].b(), true);
                } else {
                    pn5Var = null;
                }
                if (pn5Var != null) {
                    zu5 zu5Var = pn5Var.r;
                    if (!zu5Var.isEmpty()) {
                        long j3 = pn5Var.h - ie3Var.M;
                        long j4 = j - j3;
                        int d2 = pmc.d(zu5Var, Long.valueOf(j4), true);
                        long j5 = ((mn5) zu5Var.get(d2)).e;
                        if (pn5Var.c && d2 != zu5Var.size() - 1) {
                            j2 = ((mn5) zu5Var.get(d2 + 1)).e;
                        } else {
                            j2 = j5;
                        }
                        return z7aVar.a(j4, j5, j2) + j3;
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
        fo5[] fo5VarArr;
        for (fo5 fo5Var : this.K) {
            fo5Var.F();
            if (fo5Var.k0 && !fo5Var.U) {
                throw w68.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override
    public final long m(long j) {
        fo5[] fo5VarArr = this.L;
        if (fo5VarArr.length > 0) {
            boolean I = fo5VarArr[0].I(j, false);
            int i = 1;
            while (true) {
                fo5[] fo5VarArr2 = this.L;
                if (i >= fo5VarArr2.length) {
                    break;
                }
                fo5VarArr2[i].I(j, I);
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
        fo5[] fo5VarArr;
        for (fo5 fo5Var : this.L) {
            if (fo5Var.T && !fo5Var.D()) {
                int length = fo5Var.M.length;
                for (int i = 0; i < length; i++) {
                    fo5Var.M[i].k(j, fo5Var.e0[i]);
                }
            }
        }
    }

    @Override
    public final long p() {
        return -9223372036854775807L;
    }

    @Override
    public final void q(c07 c07Var, long j) {
        String str;
        ee3 ee3Var;
        boolean z;
        Map map;
        fo5[] fo5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        zu5 zu5Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        boolean z5;
        List list;
        this.H = c07Var;
        ie3 ie3Var = this.b;
        ie3Var.e.add(this);
        tn5 tn5Var = ie3Var.w;
        tn5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        zu5 c = ie3Var.c(0);
        c.getClass();
        zu5 c2 = ie3Var.c(2);
        c2.getClass();
        zu5 c3 = ie3Var.c(3);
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
            is4 is4Var = tn5Var.j;
            List list2 = tn5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                is4 is4Var2 = ((ao5) c.get(i6)).a.a;
                int i7 = is4Var2.B;
                String str2 = is4Var2.l;
                if (i7 <= 0 && pmc.w(2, str2) == null) {
                    if (pmc.w(1, str2) != null) {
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
            ao5[] ao5VarArr = new ao5[i3];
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
                    ao5 ao5Var = (ao5) c.get(i11);
                    ao5VarArr[i10] = ao5Var;
                    is4VarArr[i10] = ao5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = is4VarArr[0].l;
            int v = pmc.v(2, str3);
            int i12 = 1;
            int v2 = pmc.v(1, str3);
            if ((v2 == 1 || (v2 == 0 && c2.isEmpty())) && v <= 1 && v2 + v > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            z = z6;
            fo5 c4 = c("main", (z7 || v2 <= 0) ? 0 : 0, ao5VarArr, is4VarArr, is4Var, list3, map3, j);
            arrayList3.add(c4);
            if (z && z5) {
                ArrayList arrayList4 = new ArrayList();
                if (v > 0) {
                    is4[] is4VarArr2 = new is4[i3];
                    int i13 = 0;
                    while (i13 < i3) {
                        is4 is4Var3 = is4VarArr[i13];
                        is4[] is4VarArr3 = is4VarArr;
                        String w = pmc.w(2, is4Var3.l);
                        String d = um7.d(w);
                        hs4 hs4Var = new hs4();
                        hs4Var.a = is4Var3.a;
                        hs4Var.b = is4Var3.b;
                        hs4Var.c = zu5.q(is4Var3.c);
                        hs4Var.r = um7.n(is4Var3.s);
                        hs4Var.s = um7.n(d);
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
                    arrayList4.add(new bcc("main", is4VarArr2));
                    if (v2 > 0 && (is4Var != null || c2.isEmpty())) {
                        hs4 a = i(is4VarArr4[0], is4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new bcc("main:audio", new is4(a)));
                    }
                    if (list3 != null) {
                        for (int i14 = 0; i14 < list3.size(); i14++) {
                            String j2 = qs9.j(i14, "main:cc:");
                            hs4 a2 = ee3Var2.e((is4) list3.get(i14)).a();
                            a2.m = "main";
                            arrayList4.add(new bcc(j2, new is4(a2)));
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
                    arrayList4.add(new bcc("main", is4VarArr5));
                }
                hs4 hs4Var2 = new hs4();
                str = "ID3";
                hs4Var2.a = str;
                hs4Var2.s = um7.n("application/id3");
                hs4Var2.m = "main";
                bcc bccVar = new bcc("main:id3", new is4(hs4Var2));
                arrayList4.add(bccVar);
                c4.G((bcc[]) arrayList4.toArray(new bcc[0]), arrayList4.indexOf(bccVar));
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
            String str4 = ((ao5) c2.get(i16)).a.c;
            str4.getClass();
            if (!hashSet2.add(str4)) {
                arrayList = arrayList5;
                i2 = i16;
                zu5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            } else {
                arrayList5.clear();
                arrayList6.clear();
                boolean z8 = true;
                for (int i17 = 0; i17 < c2.size(); i17++) {
                    if (str4.equals(((ao5) c2.get(i17)).a.c)) {
                        ao5 ao5Var2 = (ao5) c2.get(i17);
                        is4 is4Var4 = ao5Var2.a.a;
                        arrayList5.add(ao5Var2);
                        arrayList6.add(is4Var4);
                        if (pmc.v(1, is4Var4.l) == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z8 &= z2;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = pmc.a;
                arrayList = arrayList5;
                i2 = i16;
                zu5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                fo5 c5 = c(concat, 1, (ao5[]) arrayList5.toArray(new ao5[0]), (is4[]) arrayList6.toArray(new is4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(c5);
                if (z && z8) {
                    String concat2 = concat.concat(":id3");
                    hs4 hs4Var3 = new hs4();
                    hs4Var3.a = str;
                    hs4Var3.s = um7.n("application/id3");
                    hs4Var3.m = concat;
                    c5.G(new bcc[]{new bcc(concat, (is4[]) arrayList2.toArray(new is4[0])), new bcc(concat2, new is4(hs4Var3))}, 1);
                }
            }
            i16 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = zu5Var;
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
            String str6 = ((ao5) c3.get(i18)).a.c;
            str6.getClass();
            if (!hashSet3.add(str6)) {
                i = i18;
            } else {
                arrayList7.clear();
                arrayList8.clear();
                for (int i19 = 0; i19 < c3.size(); i19++) {
                    if (str6.equals(((ao5) c3.get(i19)).a.c)) {
                        ao5 ao5Var3 = (ao5) c3.get(i19);
                        arrayList7.add(ao5Var3);
                        arrayList8.add(ao5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                is4[] is4VarArr6 = (is4[]) arrayList8.toArray(new is4[0]);
                String str7 = pmc.a;
                xu5 xu5Var = zu5.b;
                i = i18;
                fo5 c6 = c(concat3, 3, (ao5[]) arrayList7.toArray(new ao5[0]), is4VarArr6, null, ji9.e, map4, j);
                arrayList3.add(c6);
                int length = is4VarArr6.length;
                is4[] is4VarArr7 = new is4[length];
                for (int i20 = 0; i20 < length; i20++) {
                    is4VarArr7[i20] = ee3Var.e(is4VarArr6[i20]);
                }
                c6.G(new bcc[]{new bcc(concat3, is4VarArr7)}, new int[0]);
            }
            i18 = i + 1;
        }
        fo5[] fo5VarArr2 = (fo5[]) arrayList3.toArray(new fo5[0]);
        this.K = fo5VarArr2;
        this.I = fo5VarArr2.length;
        int i21 = 0;
        while (true) {
            int i22 = this.M;
            fo5VarArr = this.K;
            if (i21 >= i22) {
                break;
            }
            fo5VarArr[i21].d.m = true;
            i21++;
        }
        for (fo5 fo5Var : fo5VarArr) {
            if (!fo5Var.U) {
                ph6 ph6Var = new ph6();
                ph6Var.a = fo5Var.g0;
                fo5Var.u(new qh6(ph6Var));
            }
        }
        this.L = this.K;
    }

    @Override
    public final ccc s() {
        ccc cccVar = this.J;
        cccVar.getClass();
        return cccVar;
    }

    @Override
    public final boolean u(qh6 qh6Var) {
        fo5[] fo5VarArr;
        if (this.J == null) {
            for (fo5 fo5Var : this.K) {
                if (!fo5Var.U) {
                    ph6 ph6Var = new ph6();
                    ph6Var.a = fo5Var.g0;
                    fo5Var.u(new qh6(ph6Var));
                }
            }
            return false;
        }
        return this.N.u(qh6Var);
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
