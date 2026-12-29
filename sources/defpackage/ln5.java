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
public final class ln5 implements m17, do5 {
    public final boolean H;
    public final mq8 I;
    public final be3 J = new be3(this, (byte) 13);
    public l17 K;
    public int L;
    public b0f M;
    public ko5[] N;
    public ko5[] O;
    public int P;
    public gt2 Q;
    public long R;
    public final ae3 a;
    public final fe3 b;
    public final zd3 c;
    public final b1f d;
    public final fv3 e;
    public final cv3 f;
    public final d8i h;
    public final wq n;
    public final cl2 r;
    public final IdentityHashMap s;
    public final whe w;
    public final lo7 x;
    public final boolean y;

    public ln5(ae3 ae3Var, fe3 fe3Var, zd3 zd3Var, b1f b1fVar, fv3 fv3Var, cv3 cv3Var, d8i d8iVar, wq wqVar, cl2 cl2Var, lo7 lo7Var, boolean z, int i, mq8 mq8Var) {
        this.a = ae3Var;
        this.b = fe3Var;
        this.c = zd3Var;
        this.d = b1fVar;
        this.e = fv3Var;
        this.f = cv3Var;
        this.h = d8iVar;
        this.n = wqVar;
        this.r = cl2Var;
        this.x = lo7Var;
        this.y = z;
        this.H = i;
        this.I = mq8Var;
        lo7Var.getClass();
        yr4 yr4Var = fv5.b;
        gj9 gj9Var = gj9.e;
        this.Q = new gt2(gj9Var, gj9Var);
        this.s = new IdentityHashMap();
        this.w = new whe((byte) 2);
        this.N = new ko5[0];
        this.O = new ko5[0];
        this.R = Long.MIN_VALUE;
    }

    public static et4 e(et4 et4Var, et4 et4Var2, boolean z) {
        on7 on7Var;
        int i;
        String str;
        String str2;
        fv5 fv5Var;
        int i2;
        int i3;
        String str3;
        int i4;
        yr4 yr4Var = fv5.b;
        gj9 gj9Var = gj9.e;
        int i5 = -1;
        if (et4Var2 != null) {
            str2 = et4Var2.l;
            on7Var = et4Var2.m;
            i2 = et4Var2.N;
            i = et4Var2.e;
            i3 = et4Var2.f;
            str = et4Var2.d;
            str3 = et4Var2.b;
            fv5Var = et4Var2.c;
        } else {
            String y = lbf.y(1, et4Var.l);
            on7Var = et4Var.m;
            if (z) {
                i2 = et4Var.N;
                i = et4Var.e;
                i3 = et4Var.f;
                str = et4Var.d;
                str3 = et4Var.b;
                str2 = y;
                fv5Var = et4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = y;
                fv5Var = gj9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = xn7.d(str2);
        if (z) {
            int i6 = et4Var.i;
            i5 = et4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        dt4 dt4Var = new dt4();
        dt4Var.a = et4Var.a;
        dt4Var.b = str3;
        dt4Var.c = fv5.q(fv5Var);
        dt4Var.r = xn7.n(et4Var.s);
        dt4Var.s = xn7.n(d);
        dt4Var.k = str2;
        dt4Var.l = on7Var;
        dt4Var.i = i4;
        dt4Var.j = i5;
        dt4Var.M = i2;
        dt4Var.e = i;
        dt4Var.f = i3;
        dt4Var.d = str;
        return new et4(dt4Var);
    }

    @Override
    public final void a() {
        ko5[] ko5VarArr;
        fv5 fv5Var;
        long j;
        for (ko5 ko5Var : this.N) {
            d57 d57Var = ko5Var.s;
            in5 in5Var = ko5Var.d;
            ArrayList arrayList = ko5Var.H;
            if (!arrayList.isEmpty()) {
                kn5 kn5Var = (kn5) gth.c(arrayList);
                int c = in5Var.c(kn5Var);
                int i = kn5Var.I;
                boolean z = true;
                if (c == 1) {
                    if (!kn5Var.h()) {
                        if (i == -1) {
                            z = false;
                        }
                        wyh.q(z);
                        un5 b = in5Var.g.b(kn5Var.y, false);
                        b.getClass();
                        fv5 fv5Var2 = b.r;
                        int i2 = (int) (kn5Var.s - b.k);
                        if (i2 < 0) {
                            j = 0;
                        } else {
                            if (i2 < fv5Var2.size()) {
                                fv5Var = ((rn5) fv5Var2.get(i2)).y;
                            } else {
                                fv5Var = b.s;
                            }
                            j = ((pn5) fv5Var.get(i)).c;
                        }
                        kn5Var.e0 = j;
                    }
                } else if (c == 0) {
                    ko5Var.L.post(new va5(ko5Var, kn5Var, (byte) 14));
                } else if (c == 2 && !ko5Var.n0 && d57Var.T()) {
                    d57Var.v();
                }
            }
        }
        this.K.p(this);
    }

    @Override
    public final long b(long j) {
        this.R = j;
        for (ko5 ko5Var : this.N) {
            ko5Var.H(j);
        }
        return j;
    }

    @Override
    public final boolean c(Uri uri, ne neVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        fo5 fo5Var;
        gh6 gh6Var;
        int u;
        boolean z4;
        fo5 fo5Var2;
        ko5[] ko5VarArr = this.N;
        int length = ko5VarArr.length;
        int i2 = 0;
        boolean z5 = false;
        while (i2 < length) {
            ko5 ko5Var = ko5VarArr[i2];
            in5 in5Var = ko5Var.d;
            fo5[] fo5VarArr = in5Var.e;
            HashMap hashMap = in5Var.g.d;
            int length2 = fo5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                fo5 fo5Var3 = fo5VarArr[i3];
                ee3 ee3Var = (ee3) hashMap.get(uri);
                if (ee3Var != null) {
                    fo5Var = ee3Var.a;
                } else {
                    fo5Var = null;
                }
                if (fo5Var3.equals(fo5Var)) {
                    if (!z) {
                        fh6 a = in5Var.a(uri);
                        ko5Var.r.getClass();
                        gh6Var = d8i.e(a, neVar);
                    } else {
                        gh6Var = null;
                    }
                    in5Var.p = uri;
                    if (gh6Var != null) {
                        byte b = gh6Var.a;
                        jn5 jn5Var = in5Var.h;
                        if (jn5Var == null || !jn5Var.k) {
                            jn5Var = null;
                        }
                        i = i2;
                        boolean z6 = false;
                        long j = gh6Var.b;
                        if (b != 1) {
                            if (b == 2) {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < fo5VarArr.length) {
                                        fo5 fo5Var4 = fo5VarArr[i4];
                                        z2 = z6;
                                        ee3 ee3Var2 = (ee3) hashMap.get(uri);
                                        if (ee3Var2 != null) {
                                            fo5Var2 = ee3Var2.a;
                                        } else {
                                            fo5Var2 = null;
                                        }
                                        if (fo5Var4.equals(fo5Var2)) {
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
                                if (i4 != -1 && (u = in5Var.s.u(i4)) != -1 && in5Var.s.p(u, j)) {
                                    ee3 ee3Var3 = (ee3) hashMap.get(uri);
                                    if (ee3Var3 != null) {
                                        z4 = ee3Var3.a(j, uri, null);
                                    } else {
                                        z4 = z2;
                                    }
                                    if (z4) {
                                        z3 = true;
                                    }
                                }
                            } else {
                                rfe.b(mob.j(b, "Invalid fallback selection type: "));
                                return false;
                            }
                        } else {
                            z2 = false;
                            if (jn5Var != null) {
                                in5Var.s.f();
                                z3 = jn5Var.a(j);
                            } else {
                                ee3 ee3Var4 = (ee3) hashMap.get(uri);
                                if (ee3Var4 != null) {
                                    z3 = ee3Var4.a(j, uri, null);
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

    public final ko5 d(String str, int i, fo5[] fo5VarArr, et4[] et4VarArr, et4 et4Var, List list, Map map, long j) {
        ko5 ko5Var = new ko5(str, i, this.J, new in5(this.a, this.b, fo5VarArr, et4VarArr, this.c, this.d, this.w, list, this.I), map, this.r, j, et4Var, this.e, this.f, this.h, this.n, this.H ? 1 : 0, null);
        ko5Var.H(this.R);
        return ko5Var;
    }

    @Override
    public final boolean f() {
        return this.Q.f();
    }

    @Override
    public final long g(defpackage.sa4[] r41, boolean[] r42, defpackage.y2a[] r43, boolean[] r44, long r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ln5.g(sa4[], boolean[], y2a[], boolean[], long):long");
    }

    @Override
    public final long j() {
        return this.Q.j();
    }

    @Override
    public final long k(long j, c9a c9aVar) {
        un5 un5Var;
        long j2;
        ko5[] ko5VarArr = this.O;
        int length = ko5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            ko5 ko5Var = ko5VarArr[i];
            if (ko5Var.U == 2) {
                in5 in5Var = ko5Var.d;
                fe3 fe3Var = in5Var.g;
                int d = in5Var.s.d();
                fo5[] fo5VarArr = in5Var.e;
                if (d < fo5VarArr.length && d != -1) {
                    un5Var = fe3Var.b(fo5VarArr[in5Var.s.m()].b(), true);
                } else {
                    un5Var = null;
                }
                if (un5Var != null) {
                    fv5 fv5Var = un5Var.r;
                    if (!fv5Var.isEmpty()) {
                        long j3 = un5Var.h - fe3Var.P;
                        long j4 = j - j3;
                        int d2 = lbf.d(fv5Var, Long.valueOf(j4), true);
                        long j5 = ((rn5) fv5Var.get(d2)).e;
                        if (un5Var.c && d2 != fv5Var.size() - 1) {
                            j2 = ((rn5) fv5Var.get(d2 + 1)).e;
                        } else {
                            j2 = j5;
                        }
                        return c9aVar.a(j4, j5, j2) + j3;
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
        ko5[] ko5VarArr;
        for (ko5 ko5Var : this.N) {
            ko5Var.C();
            if (ko5Var.n0 && !ko5Var.X) {
                throw u88.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override
    public final long m(long j) {
        ko5[] ko5VarArr = this.O;
        if (ko5VarArr.length > 0) {
            boolean G = ko5VarArr[0].G(j, false);
            int i = 1;
            while (true) {
                ko5[] ko5VarArr2 = this.O;
                if (i >= ko5VarArr2.length) {
                    break;
                }
                ko5VarArr2[i].G(j, G);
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
        ko5[] ko5VarArr;
        for (ko5 ko5Var : this.O) {
            if (ko5Var.W && !ko5Var.A()) {
                int length = ko5Var.P.length;
                for (int i = 0; i < length; i++) {
                    ko5Var.P[i].k(j, ko5Var.h0[i]);
                }
            }
        }
    }

    @Override
    public final long q() {
        return -9223372036854775807L;
    }

    @Override
    public final void r(l17 l17Var, long j) {
        String str;
        ae3 ae3Var;
        boolean z;
        Map map;
        ko5[] ko5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        fv5 fv5Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        boolean z5;
        List list;
        this.K = l17Var;
        fe3 fe3Var = this.b;
        fe3Var.e.add(this);
        yn5 yn5Var = fe3Var.w;
        yn5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        fv5 c = fe3Var.c(0);
        c.getClass();
        fv5 c2 = fe3Var.c(2);
        c2.getClass();
        fv5 c3 = fe3Var.c(3);
        c3.getClass();
        boolean isEmpty = c.isEmpty();
        this.L = 0;
        ArrayList arrayList3 = new ArrayList();
        ae3 ae3Var2 = this.a;
        boolean z6 = this.y;
        if (isEmpty) {
            str = "ID3";
            ae3Var = ae3Var2;
            z = z6;
            map = map3;
        } else {
            et4 et4Var = yn5Var.j;
            List list2 = yn5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                et4 et4Var2 = ((fo5) c.get(i6)).a.a;
                int i7 = et4Var2.B;
                String str2 = et4Var2.l;
                if (i7 <= 0 && lbf.y(2, str2) == null) {
                    if (lbf.y(1, str2) != null) {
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
            fo5[] fo5VarArr = new fo5[i3];
            et4[] et4VarArr = new et4[i3];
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
                    fo5 fo5Var = (fo5) c.get(i11);
                    fo5VarArr[i10] = fo5Var;
                    et4VarArr[i10] = fo5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = et4VarArr[0].l;
            int x = lbf.x(2, str3);
            int i12 = 1;
            int x2 = lbf.x(1, str3);
            if ((x2 == 1 || (x2 == 0 && c2.isEmpty())) && x <= 1 && x2 + x > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            z = z6;
            ko5 d = d("main", (z7 || x2 <= 0) ? 0 : 0, fo5VarArr, et4VarArr, et4Var, list3, map3, j);
            arrayList3.add(d);
            if (z && z5) {
                ArrayList arrayList4 = new ArrayList();
                if (x > 0) {
                    et4[] et4VarArr2 = new et4[i3];
                    int i13 = 0;
                    while (i13 < i3) {
                        et4 et4Var3 = et4VarArr[i13];
                        et4[] et4VarArr3 = et4VarArr;
                        String y = lbf.y(2, et4Var3.l);
                        String d2 = xn7.d(y);
                        dt4 dt4Var = new dt4();
                        dt4Var.a = et4Var3.a;
                        dt4Var.b = et4Var3.b;
                        dt4Var.c = fv5.q(et4Var3.c);
                        dt4Var.r = xn7.n(et4Var3.s);
                        dt4Var.s = xn7.n(d2);
                        dt4Var.k = y;
                        dt4Var.l = et4Var3.m;
                        dt4Var.i = et4Var3.i;
                        dt4Var.j = et4Var3.j;
                        dt4Var.z = et4Var3.A;
                        dt4Var.A = et4Var3.B;
                        dt4Var.a(et4Var3.F);
                        dt4Var.e = et4Var3.e;
                        dt4Var.f = et4Var3.f;
                        dt4Var.K = et4Var3.L;
                        et4VarArr2[i13] = new et4(dt4Var);
                        i13++;
                        et4VarArr = et4VarArr3;
                        map3 = map3;
                    }
                    et4[] et4VarArr4 = et4VarArr;
                    map = map3;
                    arrayList4.add(new a0f("main", et4VarArr2));
                    if (x2 > 0 && (et4Var != null || c2.isEmpty())) {
                        dt4 a = e(et4VarArr4[0], et4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new a0f("main:audio", new et4(a)));
                    }
                    if (list3 != null) {
                        for (int i14 = 0; i14 < list3.size(); i14++) {
                            String j2 = mob.j(i14, "main:cc:");
                            dt4 a2 = ae3Var2.e((et4) list3.get(i14)).a();
                            a2.m = "main";
                            arrayList4.add(new a0f(j2, new et4(a2)));
                        }
                    }
                    ae3Var = ae3Var2;
                } else {
                    map = map3;
                    ae3Var = ae3Var2;
                    et4[] et4VarArr5 = new et4[i3];
                    for (int i15 = 0; i15 < i3; i15++) {
                        et4VarArr5[i15] = e(et4VarArr[i15], et4Var, true);
                    }
                    arrayList4.add(new a0f("main", et4VarArr5));
                }
                dt4 dt4Var2 = new dt4();
                str = "ID3";
                dt4Var2.a = str;
                dt4Var2.s = xn7.n("application/id3");
                dt4Var2.m = "main";
                a0f a0fVar = new a0f("main:id3", new et4(dt4Var2));
                arrayList4.add(a0fVar);
                d.D((a0f[]) arrayList4.toArray(new a0f[0]), arrayList4.indexOf(a0fVar));
            } else {
                map = map3;
                str = "ID3";
                ae3Var = ae3Var2;
            }
        }
        ArrayList arrayList5 = new ArrayList(c2.size());
        ArrayList arrayList6 = new ArrayList(c2.size());
        HashSet hashSet2 = new HashSet();
        int i16 = 0;
        while (i16 < c2.size()) {
            String str4 = ((fo5) c2.get(i16)).a.c;
            str4.getClass();
            if (!hashSet2.add(str4)) {
                arrayList = arrayList5;
                i2 = i16;
                fv5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            } else {
                arrayList5.clear();
                arrayList6.clear();
                boolean z8 = true;
                for (int i17 = 0; i17 < c2.size(); i17++) {
                    if (str4.equals(((fo5) c2.get(i17)).a.c)) {
                        fo5 fo5Var2 = (fo5) c2.get(i17);
                        et4 et4Var4 = fo5Var2.a.a;
                        arrayList5.add(fo5Var2);
                        arrayList6.add(et4Var4);
                        if (lbf.x(1, et4Var4.l) == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z8 &= z2;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = lbf.a;
                arrayList = arrayList5;
                i2 = i16;
                fv5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                ko5 d3 = d(concat, 1, (fo5[]) arrayList5.toArray(new fo5[0]), (et4[]) arrayList6.toArray(new et4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(d3);
                if (z && z8) {
                    String concat2 = concat.concat(":id3");
                    dt4 dt4Var3 = new dt4();
                    dt4Var3.a = str;
                    dt4Var3.s = xn7.n("application/id3");
                    dt4Var3.m = concat;
                    d3.D(new a0f[]{new a0f(concat, (et4[]) arrayList2.toArray(new et4[0])), new a0f(concat2, new et4(dt4Var3))}, 1);
                }
            }
            i16 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = fv5Var;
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
            String str6 = ((fo5) c3.get(i18)).a.c;
            str6.getClass();
            if (!hashSet3.add(str6)) {
                i = i18;
            } else {
                arrayList7.clear();
                arrayList8.clear();
                for (int i19 = 0; i19 < c3.size(); i19++) {
                    if (str6.equals(((fo5) c3.get(i19)).a.c)) {
                        fo5 fo5Var3 = (fo5) c3.get(i19);
                        arrayList7.add(fo5Var3);
                        arrayList8.add(fo5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                et4[] et4VarArr6 = (et4[]) arrayList8.toArray(new et4[0]);
                String str7 = lbf.a;
                yr4 yr4Var = fv5.b;
                i = i18;
                ko5 d4 = d(concat3, 3, (fo5[]) arrayList7.toArray(new fo5[0]), et4VarArr6, null, gj9.e, map4, j);
                arrayList3.add(d4);
                int length = et4VarArr6.length;
                et4[] et4VarArr7 = new et4[length];
                for (int i20 = 0; i20 < length; i20++) {
                    et4VarArr7[i20] = ae3Var.e(et4VarArr6[i20]);
                }
                d4.D(new a0f[]{new a0f(concat3, et4VarArr7)}, new int[0]);
            }
            i18 = i + 1;
        }
        ko5[] ko5VarArr2 = (ko5[]) arrayList3.toArray(new ko5[0]);
        this.N = ko5VarArr2;
        this.L = ko5VarArr2.length;
        int i21 = 0;
        while (true) {
            int i22 = this.P;
            ko5VarArr = this.N;
            if (i21 >= i22) {
                break;
            }
            ko5VarArr[i21].d.m = true;
            i21++;
        }
        for (ko5 ko5Var : ko5VarArr) {
            if (!ko5Var.X) {
                vh6 vh6Var = new vh6();
                vh6Var.a = ko5Var.j0;
                ko5Var.t(new wh6(vh6Var));
            }
        }
        this.O = this.N;
    }

    @Override
    public final b0f s() {
        b0f b0fVar = this.M;
        b0fVar.getClass();
        return b0fVar;
    }

    @Override
    public final boolean t(wh6 wh6Var) {
        ko5[] ko5VarArr;
        if (this.M == null) {
            for (ko5 ko5Var : this.N) {
                if (!ko5Var.X) {
                    vh6 vh6Var = new vh6();
                    vh6Var.a = ko5Var.j0;
                    ko5Var.t(new wh6(vh6Var));
                }
            }
            return false;
        }
        return this.Q.t(wh6Var);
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
