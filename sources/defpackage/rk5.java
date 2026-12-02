package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
public final class rk5 implements ux6, jl5 {
    public final boolean E;
    public final ol8 F;
    public final co4 G = new co4(this, (byte) 7);
    public tx6 H;
    public int I;
    public s7c J;
    public ql5[] K;
    public ql5[] L;
    public int M;
    public zs2 N;
    public final long O;
    public final hd3 a;
    public final ld3 b;
    public final uu2 c;
    public final t8c d;
    public final qt3 e;
    public final nt3 f;
    public final rdf h;
    public final wp n;
    public final o17 r;
    public final IdentityHashMap s;
    public final xw4 w;
    public final xk7 x;
    public final boolean y;

    public rk5(hd3 hd3Var, ld3 ld3Var, uu2 uu2Var, t8c t8cVar, qt3 qt3Var, nt3 nt3Var, rdf rdfVar, wp wpVar, o17 o17Var, xk7 xk7Var, boolean z, int i, ol8 ol8Var) {
        this.a = hd3Var;
        this.b = ld3Var;
        this.c = uu2Var;
        this.d = t8cVar;
        this.e = qt3Var;
        this.f = nt3Var;
        this.h = rdfVar;
        this.n = wpVar;
        this.r = o17Var;
        this.x = xk7Var;
        this.y = z;
        this.E = i;
        this.F = ol8Var;
        xk7Var.getClass();
        hs5 hs5Var = js5.b;
        te9 te9Var = te9.e;
        this.N = new zs2(te9Var, te9Var);
        this.s = new IdentityHashMap();
        this.w = new xw4((byte) 1);
        this.K = new ql5[0];
        this.L = new ql5[0];
        this.O = Long.MIN_VALUE;
    }

    public static dr4 i(dr4 dr4Var, dr4 dr4Var2, boolean z) {
        ak7 ak7Var;
        int i;
        String str;
        String str2;
        js5 js5Var;
        int i2;
        int i3;
        String str3;
        int i4;
        hs5 hs5Var = js5.b;
        te9 te9Var = te9.e;
        int i5 = -1;
        if (dr4Var2 != null) {
            str2 = dr4Var2.l;
            ak7Var = dr4Var2.m;
            i2 = dr4Var2.N;
            i = dr4Var2.e;
            i3 = dr4Var2.f;
            str = dr4Var2.d;
            str3 = dr4Var2.b;
            js5Var = dr4Var2.c;
        } else {
            String w = hic.w(1, dr4Var.l);
            ak7Var = dr4Var.m;
            if (z) {
                i2 = dr4Var.N;
                i = dr4Var.e;
                i3 = dr4Var.f;
                str = dr4Var.d;
                str3 = dr4Var.b;
                str2 = w;
                js5Var = dr4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = w;
                js5Var = te9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = jk7.d(str2);
        if (z) {
            int i6 = dr4Var.i;
            i5 = dr4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        cr4 cr4Var = new cr4();
        cr4Var.a = dr4Var.a;
        cr4Var.b = str3;
        cr4Var.c = js5.q(js5Var);
        cr4Var.r = jk7.n(dr4Var.s);
        cr4Var.s = jk7.n(d);
        cr4Var.k = str2;
        cr4Var.l = ak7Var;
        cr4Var.i = i4;
        cr4Var.j = i5;
        cr4Var.M = i2;
        cr4Var.e = i;
        cr4Var.f = i3;
        cr4Var.d = str;
        return new dr4(cr4Var);
    }

    @Override
    public final void a() {
        ql5[] ql5VarArr;
        js5 js5Var;
        long j;
        for (ql5 ql5Var : this.K) {
            o17 o17Var = ql5Var.s;
            nk5 nk5Var = ql5Var.d;
            ArrayList arrayList = ql5Var.E;
            if (!arrayList.isEmpty()) {
                qk5 qk5Var = (qk5) ywe.b(arrayList);
                int c = nk5Var.c(qk5Var);
                int i = qk5Var.F;
                boolean z = true;
                if (c == 1) {
                    if (!qk5Var.h()) {
                        if (i == -1) {
                            z = false;
                        }
                        w2f.p(z);
                        al5 b = nk5Var.g.b(qk5Var.y, false);
                        b.getClass();
                        js5 js5Var2 = b.r;
                        int i2 = (int) (qk5Var.s - b.k);
                        if (i2 < 0) {
                            j = 0;
                        } else {
                            if (i2 < js5Var2.size()) {
                                js5Var = ((xk5) js5Var2.get(i2)).y;
                            } else {
                                js5Var = b.s;
                            }
                            j = ((vk5) js5Var.get(i)).c;
                        }
                        qk5Var.b0 = j;
                    }
                } else if (c == 0) {
                    ql5Var.I.post(new ok5(ql5Var, qk5Var, (byte) 1));
                } else if (c == 2 && !ql5Var.k0 && o17Var.Z()) {
                    o17Var.w();
                }
            }
        }
        this.H.t(this);
    }

    @Override
    public final boolean b(Uri uri, ld ldVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        ll5 ll5Var;
        he6 he6Var;
        int u;
        boolean z4;
        ll5 ll5Var2;
        ql5[] ql5VarArr = this.K;
        int length = ql5VarArr.length;
        int i2 = 0;
        boolean z5 = false;
        while (i2 < length) {
            ql5 ql5Var = ql5VarArr[i2];
            nk5 nk5Var = ql5Var.d;
            ll5[] ll5VarArr = nk5Var.e;
            HashMap hashMap = nk5Var.g.d;
            int length2 = ll5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                ll5 ll5Var3 = ll5VarArr[i3];
                kd3 kd3Var = (kd3) hashMap.get(uri);
                if (kd3Var != null) {
                    ll5Var = kd3Var.a;
                } else {
                    ll5Var = null;
                }
                if (ll5Var3.equals(ll5Var)) {
                    if (!z) {
                        ge6 a = nk5Var.a(uri);
                        ql5Var.r.getClass();
                        he6Var = rdf.u3(a, ldVar);
                    } else {
                        he6Var = null;
                    }
                    nk5Var.p = uri;
                    if (he6Var != null) {
                        byte b = he6Var.a;
                        pk5 pk5Var = nk5Var.h;
                        if (pk5Var == null || !pk5Var.k) {
                            pk5Var = null;
                        }
                        i = i2;
                        boolean z6 = false;
                        long j = he6Var.b;
                        if (b != 1) {
                            if (b == 2) {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < ll5VarArr.length) {
                                        ll5 ll5Var4 = ll5VarArr[i4];
                                        z2 = z6;
                                        kd3 kd3Var2 = (kd3) hashMap.get(uri);
                                        if (kd3Var2 != null) {
                                            ll5Var2 = kd3Var2.a;
                                        } else {
                                            ll5Var2 = null;
                                        }
                                        if (ll5Var4.equals(ll5Var2)) {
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
                                if (i4 != -1 && (u = nk5Var.s.u(i4)) != -1 && nk5Var.s.p(u, j)) {
                                    kd3 kd3Var3 = (kd3) hashMap.get(uri);
                                    if (kd3Var3 != null) {
                                        z4 = kd3Var3.a(j, uri, null);
                                    } else {
                                        z4 = z2;
                                    }
                                    if (z4) {
                                        z3 = true;
                                    }
                                }
                            } else {
                                knb.g(dn9.k(b, "Invalid fallback selection type: "));
                                return false;
                            }
                        } else {
                            z2 = false;
                            if (pk5Var != null) {
                                nk5Var.s.f();
                                z3 = pk5Var.a(j);
                            } else {
                                kd3 kd3Var4 = (kd3) hashMap.get(uri);
                                if (kd3Var4 != null) {
                                    z3 = kd3Var4.a(j, uri, null);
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
        this.H.t(this);
        return z5;
    }

    @Override
    public final long c(defpackage.f94[] r41, boolean[] r42, defpackage.ky9[] r43, boolean[] r44, long r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rk5.c(f94[], boolean[], ky9[], boolean[], long):long");
    }

    @Override
    public final long e() {
        return this.N.e();
    }

    @Override
    public final boolean f() {
        return this.N.f();
    }

    public final defpackage.ql5 g(java.lang.String r18, int r19, defpackage.ll5[] r20, defpackage.dr4[] r21, defpackage.dr4 r22, java.util.List r23, java.util.Map r24, long r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rk5.g(java.lang.String, int, ll5[], dr4[], dr4, java.util.List, java.util.Map, long):ql5");
    }

    @Override
    public final long h(long j, l4a l4aVar) {
        al5 al5Var;
        long j2;
        ql5[] ql5VarArr = this.L;
        int length = ql5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            ql5 ql5Var = ql5VarArr[i];
            if (ql5Var.R == 2) {
                nk5 nk5Var = ql5Var.d;
                ld3 ld3Var = nk5Var.g;
                int d = nk5Var.s.d();
                ll5[] ll5VarArr = nk5Var.e;
                if (d < ll5VarArr.length && d != -1) {
                    al5Var = ld3Var.b(ll5VarArr[nk5Var.s.m()].b(), true);
                } else {
                    al5Var = null;
                }
                if (al5Var != null) {
                    js5 js5Var = al5Var.r;
                    if (!js5Var.isEmpty()) {
                        long j3 = al5Var.h - ld3Var.M;
                        long j4 = j - j3;
                        int d2 = hic.d(js5Var, Long.valueOf(j4), true);
                        long j5 = ((xk5) js5Var.get(d2)).e;
                        if (al5Var.c && d2 != js5Var.size() - 1) {
                            j2 = ((xk5) js5Var.get(d2 + 1)).e;
                        } else {
                            j2 = j5;
                        }
                        return l4aVar.a(j4, j5, j2) + j3;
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
        ql5[] ql5VarArr;
        for (ql5 ql5Var : this.K) {
            ql5Var.C();
            if (ql5Var.k0 && !ql5Var.U) {
                throw g38.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override
    public final long k(long j) {
        ql5[] ql5VarArr = this.L;
        if (ql5VarArr.length > 0) {
            boolean F = ql5VarArr[0].F(j, false);
            int i = 1;
            while (true) {
                ql5[] ql5VarArr2 = this.L;
                if (i >= ql5VarArr2.length) {
                    break;
                }
                ql5VarArr2[i].F(j, F);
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
        ql5[] ql5VarArr;
        for (ql5 ql5Var : this.L) {
            if (ql5Var.T && !ql5Var.z()) {
                int length = ql5Var.M.length;
                for (int i = 0; i < length; i++) {
                    ql5Var.M[i].k(j, ql5Var.e0[i]);
                }
            }
        }
    }

    @Override
    public final long n() {
        return -9223372036854775807L;
    }

    @Override
    public final void o(tx6 tx6Var, long j) {
        String str;
        hd3 hd3Var;
        boolean z;
        Map map;
        ql5[] ql5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        js5 js5Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        boolean z5;
        List list;
        this.H = tx6Var;
        ld3 ld3Var = this.b;
        ld3Var.e.add(this);
        el5 el5Var = ld3Var.w;
        el5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        js5 c = ld3Var.c(0);
        c.getClass();
        js5 c2 = ld3Var.c(2);
        c2.getClass();
        js5 c3 = ld3Var.c(3);
        c3.getClass();
        boolean isEmpty = c.isEmpty();
        this.I = 0;
        ArrayList arrayList3 = new ArrayList();
        hd3 hd3Var2 = this.a;
        boolean z6 = this.y;
        if (isEmpty) {
            str = "ID3";
            hd3Var = hd3Var2;
            z = z6;
            map = map3;
        } else {
            dr4 dr4Var = el5Var.j;
            List list2 = el5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                dr4 dr4Var2 = ((ll5) c.get(i6)).a.a;
                int i7 = dr4Var2.B;
                String str2 = dr4Var2.l;
                if (i7 <= 0 && hic.w(2, str2) == null) {
                    if (hic.w(1, str2) != null) {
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
            ll5[] ll5VarArr = new ll5[i3];
            dr4[] dr4VarArr = new dr4[i3];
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
                    ll5 ll5Var = (ll5) c.get(i11);
                    ll5VarArr[i10] = ll5Var;
                    dr4VarArr[i10] = ll5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = dr4VarArr[0].l;
            int v = hic.v(2, str3);
            int i12 = 1;
            int v2 = hic.v(1, str3);
            if ((v2 == 1 || (v2 == 0 && c2.isEmpty())) && v <= 1 && v2 + v > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            z = z6;
            ql5 g = g("main", (z7 || v2 <= 0) ? 0 : 0, ll5VarArr, dr4VarArr, dr4Var, list3, map3, j);
            arrayList3.add(g);
            if (z && z5) {
                ArrayList arrayList4 = new ArrayList();
                if (v > 0) {
                    dr4[] dr4VarArr2 = new dr4[i3];
                    int i13 = 0;
                    while (i13 < i3) {
                        dr4 dr4Var3 = dr4VarArr[i13];
                        dr4[] dr4VarArr3 = dr4VarArr;
                        String w = hic.w(2, dr4Var3.l);
                        String d = jk7.d(w);
                        cr4 cr4Var = new cr4();
                        cr4Var.a = dr4Var3.a;
                        cr4Var.b = dr4Var3.b;
                        cr4Var.c = js5.q(dr4Var3.c);
                        cr4Var.r = jk7.n(dr4Var3.s);
                        cr4Var.s = jk7.n(d);
                        cr4Var.k = w;
                        cr4Var.l = dr4Var3.m;
                        cr4Var.i = dr4Var3.i;
                        cr4Var.j = dr4Var3.j;
                        cr4Var.z = dr4Var3.A;
                        cr4Var.A = dr4Var3.B;
                        cr4Var.a(dr4Var3.F);
                        cr4Var.e = dr4Var3.e;
                        cr4Var.f = dr4Var3.f;
                        cr4Var.K = dr4Var3.L;
                        dr4VarArr2[i13] = new dr4(cr4Var);
                        i13++;
                        dr4VarArr = dr4VarArr3;
                        map3 = map3;
                    }
                    dr4[] dr4VarArr4 = dr4VarArr;
                    map = map3;
                    arrayList4.add(new r7c("main", dr4VarArr2));
                    if (v2 > 0 && (dr4Var != null || c2.isEmpty())) {
                        cr4 a = i(dr4VarArr4[0], dr4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new r7c("main:audio", new dr4(a)));
                    }
                    if (list3 != null) {
                        for (int i14 = 0; i14 < list3.size(); i14++) {
                            String k = dn9.k(i14, "main:cc:");
                            cr4 a2 = hd3Var2.e((dr4) list3.get(i14)).a();
                            a2.m = "main";
                            arrayList4.add(new r7c(k, new dr4(a2)));
                        }
                    }
                    hd3Var = hd3Var2;
                } else {
                    map = map3;
                    hd3Var = hd3Var2;
                    dr4[] dr4VarArr5 = new dr4[i3];
                    for (int i15 = 0; i15 < i3; i15++) {
                        dr4VarArr5[i15] = i(dr4VarArr[i15], dr4Var, true);
                    }
                    arrayList4.add(new r7c("main", dr4VarArr5));
                }
                cr4 cr4Var2 = new cr4();
                str = "ID3";
                cr4Var2.a = str;
                cr4Var2.s = jk7.n("application/id3");
                cr4Var2.m = "main";
                r7c r7cVar = new r7c("main:id3", new dr4(cr4Var2));
                arrayList4.add(r7cVar);
                g.D((r7c[]) arrayList4.toArray(new r7c[0]), arrayList4.indexOf(r7cVar));
            } else {
                map = map3;
                str = "ID3";
                hd3Var = hd3Var2;
            }
        }
        ArrayList arrayList5 = new ArrayList(c2.size());
        ArrayList arrayList6 = new ArrayList(c2.size());
        HashSet hashSet2 = new HashSet();
        int i16 = 0;
        while (i16 < c2.size()) {
            String str4 = ((ll5) c2.get(i16)).a.c;
            str4.getClass();
            if (!hashSet2.add(str4)) {
                arrayList = arrayList5;
                i2 = i16;
                js5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            } else {
                arrayList5.clear();
                arrayList6.clear();
                boolean z8 = true;
                for (int i17 = 0; i17 < c2.size(); i17++) {
                    if (str4.equals(((ll5) c2.get(i17)).a.c)) {
                        ll5 ll5Var2 = (ll5) c2.get(i17);
                        dr4 dr4Var4 = ll5Var2.a.a;
                        arrayList5.add(ll5Var2);
                        arrayList6.add(dr4Var4);
                        if (hic.v(1, dr4Var4.l) == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z8 &= z2;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = hic.a;
                arrayList = arrayList5;
                i2 = i16;
                js5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                ql5 g2 = g(concat, 1, (ll5[]) arrayList5.toArray(new ll5[0]), (dr4[]) arrayList6.toArray(new dr4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(g2);
                if (z && z8) {
                    String concat2 = concat.concat(":id3");
                    cr4 cr4Var3 = new cr4();
                    cr4Var3.a = str;
                    cr4Var3.s = jk7.n("application/id3");
                    cr4Var3.m = concat;
                    g2.D(new r7c[]{new r7c(concat, (dr4[]) arrayList2.toArray(new dr4[0])), new r7c(concat2, new dr4(cr4Var3))}, 1);
                }
            }
            i16 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = js5Var;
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
            String str6 = ((ll5) c3.get(i18)).a.c;
            str6.getClass();
            if (!hashSet3.add(str6)) {
                i = i18;
            } else {
                arrayList7.clear();
                arrayList8.clear();
                for (int i19 = 0; i19 < c3.size(); i19++) {
                    if (str6.equals(((ll5) c3.get(i19)).a.c)) {
                        ll5 ll5Var3 = (ll5) c3.get(i19);
                        arrayList7.add(ll5Var3);
                        arrayList8.add(ll5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                dr4[] dr4VarArr6 = (dr4[]) arrayList8.toArray(new dr4[0]);
                String str7 = hic.a;
                hs5 hs5Var = js5.b;
                i = i18;
                ql5 g3 = g(concat3, 3, (ll5[]) arrayList7.toArray(new ll5[0]), dr4VarArr6, null, te9.e, map4, j);
                arrayList3.add(g3);
                int length = dr4VarArr6.length;
                dr4[] dr4VarArr7 = new dr4[length];
                for (int i20 = 0; i20 < length; i20++) {
                    dr4VarArr7[i20] = hd3Var.e(dr4VarArr6[i20]);
                }
                g3.D(new r7c[]{new r7c(concat3, dr4VarArr7)}, new int[0]);
            }
            i18 = i + 1;
        }
        ql5[] ql5VarArr2 = (ql5[]) arrayList3.toArray(new ql5[0]);
        this.K = ql5VarArr2;
        this.I = ql5VarArr2.length;
        int i21 = 0;
        while (true) {
            int i22 = this.M;
            ql5VarArr = this.K;
            if (i21 >= i22) {
                break;
            }
            ql5VarArr[i21].d.m = true;
            i21++;
        }
        for (ql5 ql5Var : ql5VarArr) {
            if (!ql5Var.U) {
                we6 we6Var = new we6();
                we6Var.a = ql5Var.g0;
                ql5Var.r(new xe6(we6Var));
            }
        }
        this.L = this.K;
    }

    @Override
    public final s7c q() {
        s7c s7cVar = this.J;
        s7cVar.getClass();
        return s7cVar;
    }

    @Override
    public final boolean r(xe6 xe6Var) {
        ql5[] ql5VarArr;
        if (this.J == null) {
            for (ql5 ql5Var : this.K) {
                if (!ql5Var.U) {
                    we6 we6Var = new we6();
                    we6Var.a = ql5Var.g0;
                    ql5Var.r(new xe6(we6Var));
                }
            }
            return false;
        }
        return this.N.r(xe6Var);
    }

    @Override
    public final long s() {
        return this.N.s();
    }

    @Override
    public final void u(long j) {
        this.N.u(j);
    }

    @Override
    public final void d() {
    }
}
