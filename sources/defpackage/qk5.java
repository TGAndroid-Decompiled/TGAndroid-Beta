package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
public final class qk5 implements tx6, il5 {
    public final boolean E;
    public final nl8 F;
    public final bo4 G = new bo4(this, (byte) 7);
    public sx6 H;
    public int I;
    public r7c J;
    public pl5[] K;
    public pl5[] L;
    public int M;
    public zs2 N;
    public final long O;
    public final hd3 a;
    public final ld3 b;
    public final uu2 c;
    public final s8c d;
    public final qt3 e;
    public final nt3 f;
    public final qdf h;
    public final wp n;
    public final n17 r;
    public final IdentityHashMap s;
    public final ww4 w;
    public final wk7 x;
    public final boolean y;

    public qk5(hd3 hd3Var, ld3 ld3Var, uu2 uu2Var, s8c s8cVar, qt3 qt3Var, nt3 nt3Var, qdf qdfVar, wp wpVar, n17 n17Var, wk7 wk7Var, boolean z, int i, nl8 nl8Var) {
        this.a = hd3Var;
        this.b = ld3Var;
        this.c = uu2Var;
        this.d = s8cVar;
        this.e = qt3Var;
        this.f = nt3Var;
        this.h = qdfVar;
        this.n = wpVar;
        this.r = n17Var;
        this.x = wk7Var;
        this.y = z;
        this.E = i;
        this.F = nl8Var;
        wk7Var.getClass();
        gs5 gs5Var = is5.b;
        se9 se9Var = se9.e;
        this.N = new zs2(se9Var, se9Var);
        this.s = new IdentityHashMap();
        this.w = new ww4((byte) 1);
        this.K = new pl5[0];
        this.L = new pl5[0];
        this.O = Long.MIN_VALUE;
    }

    public static cr4 i(cr4 cr4Var, cr4 cr4Var2, boolean z) {
        zj7 zj7Var;
        int i;
        String str;
        String str2;
        is5 is5Var;
        int i2;
        int i3;
        String str3;
        int i4;
        gs5 gs5Var = is5.b;
        se9 se9Var = se9.e;
        int i5 = -1;
        if (cr4Var2 != null) {
            str2 = cr4Var2.l;
            zj7Var = cr4Var2.m;
            i2 = cr4Var2.N;
            i = cr4Var2.e;
            i3 = cr4Var2.f;
            str = cr4Var2.d;
            str3 = cr4Var2.b;
            is5Var = cr4Var2.c;
        } else {
            String w = gic.w(1, cr4Var.l);
            zj7Var = cr4Var.m;
            if (z) {
                i2 = cr4Var.N;
                i = cr4Var.e;
                i3 = cr4Var.f;
                str = cr4Var.d;
                str3 = cr4Var.b;
                str2 = w;
                is5Var = cr4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = w;
                is5Var = se9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = ik7.d(str2);
        if (z) {
            int i6 = cr4Var.i;
            i5 = cr4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        br4 br4Var = new br4();
        br4Var.a = cr4Var.a;
        br4Var.b = str3;
        br4Var.c = is5.q(is5Var);
        br4Var.r = ik7.n(cr4Var.s);
        br4Var.s = ik7.n(d);
        br4Var.k = str2;
        br4Var.l = zj7Var;
        br4Var.i = i4;
        br4Var.j = i5;
        br4Var.M = i2;
        br4Var.e = i;
        br4Var.f = i3;
        br4Var.d = str;
        return new cr4(br4Var);
    }

    @Override
    public final void a() {
        pl5[] pl5VarArr;
        is5 is5Var;
        long j;
        for (pl5 pl5Var : this.K) {
            n17 n17Var = pl5Var.s;
            mk5 mk5Var = pl5Var.d;
            ArrayList arrayList = pl5Var.E;
            if (!arrayList.isEmpty()) {
                pk5 pk5Var = (pk5) xwe.b(arrayList);
                int c = mk5Var.c(pk5Var);
                int i = pk5Var.F;
                boolean z = true;
                if (c == 1) {
                    if (!pk5Var.h()) {
                        if (i == -1) {
                            z = false;
                        }
                        v2f.p(z);
                        zk5 b = mk5Var.g.b(pk5Var.y, false);
                        b.getClass();
                        is5 is5Var2 = b.r;
                        int i2 = (int) (pk5Var.s - b.k);
                        if (i2 < 0) {
                            j = 0;
                        } else {
                            if (i2 < is5Var2.size()) {
                                is5Var = ((wk5) is5Var2.get(i2)).y;
                            } else {
                                is5Var = b.s;
                            }
                            j = ((uk5) is5Var.get(i)).c;
                        }
                        pk5Var.b0 = j;
                    }
                } else if (c == 0) {
                    pl5Var.I.post(new nk5(pl5Var, pk5Var, (byte) 1));
                } else if (c == 2 && !pl5Var.k0 && n17Var.Z()) {
                    n17Var.w();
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
        kl5 kl5Var;
        ge6 ge6Var;
        int u;
        boolean z4;
        kl5 kl5Var2;
        pl5[] pl5VarArr = this.K;
        int length = pl5VarArr.length;
        int i2 = 0;
        boolean z5 = false;
        while (i2 < length) {
            pl5 pl5Var = pl5VarArr[i2];
            mk5 mk5Var = pl5Var.d;
            kl5[] kl5VarArr = mk5Var.e;
            HashMap hashMap = mk5Var.g.d;
            int length2 = kl5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                kl5 kl5Var3 = kl5VarArr[i3];
                kd3 kd3Var = (kd3) hashMap.get(uri);
                if (kd3Var != null) {
                    kl5Var = kd3Var.a;
                } else {
                    kl5Var = null;
                }
                if (kl5Var3.equals(kl5Var)) {
                    if (!z) {
                        fe6 a = mk5Var.a(uri);
                        pl5Var.r.getClass();
                        ge6Var = qdf.u3(a, ldVar);
                    } else {
                        ge6Var = null;
                    }
                    mk5Var.p = uri;
                    if (ge6Var != null) {
                        byte b = ge6Var.a;
                        ok5 ok5Var = mk5Var.h;
                        if (ok5Var == null || !ok5Var.k) {
                            ok5Var = null;
                        }
                        i = i2;
                        boolean z6 = false;
                        long j = ge6Var.b;
                        if (b != 1) {
                            if (b == 2) {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < kl5VarArr.length) {
                                        kl5 kl5Var4 = kl5VarArr[i4];
                                        z2 = z6;
                                        kd3 kd3Var2 = (kd3) hashMap.get(uri);
                                        if (kd3Var2 != null) {
                                            kl5Var2 = kd3Var2.a;
                                        } else {
                                            kl5Var2 = null;
                                        }
                                        if (kl5Var4.equals(kl5Var2)) {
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
                                if (i4 != -1 && (u = mk5Var.s.u(i4)) != -1 && mk5Var.s.p(u, j)) {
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
                                jnb.g(cn9.k(b, "Invalid fallback selection type: "));
                                return false;
                            }
                        } else {
                            z2 = false;
                            if (ok5Var != null) {
                                mk5Var.s.f();
                                z3 = ok5Var.a(j);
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
    public final long c(defpackage.f94[] r41, boolean[] r42, defpackage.jy9[] r43, boolean[] r44, long r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qk5.c(f94[], boolean[], jy9[], boolean[], long):long");
    }

    @Override
    public final long e() {
        return this.N.e();
    }

    @Override
    public final boolean f() {
        return this.N.f();
    }

    public final defpackage.pl5 g(java.lang.String r18, int r19, defpackage.kl5[] r20, defpackage.cr4[] r21, defpackage.cr4 r22, java.util.List r23, java.util.Map r24, long r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qk5.g(java.lang.String, int, kl5[], cr4[], cr4, java.util.List, java.util.Map, long):pl5");
    }

    @Override
    public final long h(long j, k4a k4aVar) {
        zk5 zk5Var;
        long j2;
        pl5[] pl5VarArr = this.L;
        int length = pl5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            pl5 pl5Var = pl5VarArr[i];
            if (pl5Var.R == 2) {
                mk5 mk5Var = pl5Var.d;
                ld3 ld3Var = mk5Var.g;
                int d = mk5Var.s.d();
                kl5[] kl5VarArr = mk5Var.e;
                if (d < kl5VarArr.length && d != -1) {
                    zk5Var = ld3Var.b(kl5VarArr[mk5Var.s.m()].b(), true);
                } else {
                    zk5Var = null;
                }
                if (zk5Var != null) {
                    is5 is5Var = zk5Var.r;
                    if (!is5Var.isEmpty()) {
                        long j3 = zk5Var.h - ld3Var.M;
                        long j4 = j - j3;
                        int d2 = gic.d(is5Var, Long.valueOf(j4), true);
                        long j5 = ((wk5) is5Var.get(d2)).e;
                        if (zk5Var.c && d2 != is5Var.size() - 1) {
                            j2 = ((wk5) is5Var.get(d2 + 1)).e;
                        } else {
                            j2 = j5;
                        }
                        return k4aVar.a(j4, j5, j2) + j3;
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
        pl5[] pl5VarArr;
        for (pl5 pl5Var : this.K) {
            pl5Var.C();
            if (pl5Var.k0 && !pl5Var.U) {
                throw f38.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override
    public final long k(long j) {
        pl5[] pl5VarArr = this.L;
        if (pl5VarArr.length > 0) {
            boolean F = pl5VarArr[0].F(j, false);
            int i = 1;
            while (true) {
                pl5[] pl5VarArr2 = this.L;
                if (i >= pl5VarArr2.length) {
                    break;
                }
                pl5VarArr2[i].F(j, F);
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
        pl5[] pl5VarArr;
        for (pl5 pl5Var : this.L) {
            if (pl5Var.T && !pl5Var.z()) {
                int length = pl5Var.M.length;
                for (int i = 0; i < length; i++) {
                    pl5Var.M[i].k(j, pl5Var.e0[i]);
                }
            }
        }
    }

    @Override
    public final long n() {
        return -9223372036854775807L;
    }

    @Override
    public final void o(sx6 sx6Var, long j) {
        String str;
        hd3 hd3Var;
        boolean z;
        Map map;
        pl5[] pl5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        is5 is5Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        boolean z5;
        List list;
        this.H = sx6Var;
        ld3 ld3Var = this.b;
        ld3Var.e.add(this);
        dl5 dl5Var = ld3Var.w;
        dl5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        is5 c = ld3Var.c(0);
        c.getClass();
        is5 c2 = ld3Var.c(2);
        c2.getClass();
        is5 c3 = ld3Var.c(3);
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
            cr4 cr4Var = dl5Var.j;
            List list2 = dl5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                cr4 cr4Var2 = ((kl5) c.get(i6)).a.a;
                int i7 = cr4Var2.B;
                String str2 = cr4Var2.l;
                if (i7 <= 0 && gic.w(2, str2) == null) {
                    if (gic.w(1, str2) != null) {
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
            kl5[] kl5VarArr = new kl5[i3];
            cr4[] cr4VarArr = new cr4[i3];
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
                    kl5 kl5Var = (kl5) c.get(i11);
                    kl5VarArr[i10] = kl5Var;
                    cr4VarArr[i10] = kl5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = cr4VarArr[0].l;
            int v = gic.v(2, str3);
            int i12 = 1;
            int v2 = gic.v(1, str3);
            if ((v2 == 1 || (v2 == 0 && c2.isEmpty())) && v <= 1 && v2 + v > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            z = z6;
            pl5 g = g("main", (z7 || v2 <= 0) ? 0 : 0, kl5VarArr, cr4VarArr, cr4Var, list3, map3, j);
            arrayList3.add(g);
            if (z && z5) {
                ArrayList arrayList4 = new ArrayList();
                if (v > 0) {
                    cr4[] cr4VarArr2 = new cr4[i3];
                    int i13 = 0;
                    while (i13 < i3) {
                        cr4 cr4Var3 = cr4VarArr[i13];
                        cr4[] cr4VarArr3 = cr4VarArr;
                        String w = gic.w(2, cr4Var3.l);
                        String d = ik7.d(w);
                        br4 br4Var = new br4();
                        br4Var.a = cr4Var3.a;
                        br4Var.b = cr4Var3.b;
                        br4Var.c = is5.q(cr4Var3.c);
                        br4Var.r = ik7.n(cr4Var3.s);
                        br4Var.s = ik7.n(d);
                        br4Var.k = w;
                        br4Var.l = cr4Var3.m;
                        br4Var.i = cr4Var3.i;
                        br4Var.j = cr4Var3.j;
                        br4Var.z = cr4Var3.A;
                        br4Var.A = cr4Var3.B;
                        br4Var.a(cr4Var3.F);
                        br4Var.e = cr4Var3.e;
                        br4Var.f = cr4Var3.f;
                        br4Var.K = cr4Var3.L;
                        cr4VarArr2[i13] = new cr4(br4Var);
                        i13++;
                        cr4VarArr = cr4VarArr3;
                        map3 = map3;
                    }
                    cr4[] cr4VarArr4 = cr4VarArr;
                    map = map3;
                    arrayList4.add(new q7c("main", cr4VarArr2));
                    if (v2 > 0 && (cr4Var != null || c2.isEmpty())) {
                        br4 a = i(cr4VarArr4[0], cr4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new q7c("main:audio", new cr4(a)));
                    }
                    if (list3 != null) {
                        for (int i14 = 0; i14 < list3.size(); i14++) {
                            String k = cn9.k(i14, "main:cc:");
                            br4 a2 = hd3Var2.e((cr4) list3.get(i14)).a();
                            a2.m = "main";
                            arrayList4.add(new q7c(k, new cr4(a2)));
                        }
                    }
                    hd3Var = hd3Var2;
                } else {
                    map = map3;
                    hd3Var = hd3Var2;
                    cr4[] cr4VarArr5 = new cr4[i3];
                    for (int i15 = 0; i15 < i3; i15++) {
                        cr4VarArr5[i15] = i(cr4VarArr[i15], cr4Var, true);
                    }
                    arrayList4.add(new q7c("main", cr4VarArr5));
                }
                br4 br4Var2 = new br4();
                str = "ID3";
                br4Var2.a = str;
                br4Var2.s = ik7.n("application/id3");
                br4Var2.m = "main";
                q7c q7cVar = new q7c("main:id3", new cr4(br4Var2));
                arrayList4.add(q7cVar);
                g.D((q7c[]) arrayList4.toArray(new q7c[0]), arrayList4.indexOf(q7cVar));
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
            String str4 = ((kl5) c2.get(i16)).a.c;
            str4.getClass();
            if (!hashSet2.add(str4)) {
                arrayList = arrayList5;
                i2 = i16;
                is5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            } else {
                arrayList5.clear();
                arrayList6.clear();
                boolean z8 = true;
                for (int i17 = 0; i17 < c2.size(); i17++) {
                    if (str4.equals(((kl5) c2.get(i17)).a.c)) {
                        kl5 kl5Var2 = (kl5) c2.get(i17);
                        cr4 cr4Var4 = kl5Var2.a.a;
                        arrayList5.add(kl5Var2);
                        arrayList6.add(cr4Var4);
                        if (gic.v(1, cr4Var4.l) == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z8 &= z2;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = gic.a;
                arrayList = arrayList5;
                i2 = i16;
                is5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                pl5 g2 = g(concat, 1, (kl5[]) arrayList5.toArray(new kl5[0]), (cr4[]) arrayList6.toArray(new cr4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(g2);
                if (z && z8) {
                    String concat2 = concat.concat(":id3");
                    br4 br4Var3 = new br4();
                    br4Var3.a = str;
                    br4Var3.s = ik7.n("application/id3");
                    br4Var3.m = concat;
                    g2.D(new q7c[]{new q7c(concat, (cr4[]) arrayList2.toArray(new cr4[0])), new q7c(concat2, new cr4(br4Var3))}, 1);
                }
            }
            i16 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = is5Var;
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
            String str6 = ((kl5) c3.get(i18)).a.c;
            str6.getClass();
            if (!hashSet3.add(str6)) {
                i = i18;
            } else {
                arrayList7.clear();
                arrayList8.clear();
                for (int i19 = 0; i19 < c3.size(); i19++) {
                    if (str6.equals(((kl5) c3.get(i19)).a.c)) {
                        kl5 kl5Var3 = (kl5) c3.get(i19);
                        arrayList7.add(kl5Var3);
                        arrayList8.add(kl5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                cr4[] cr4VarArr6 = (cr4[]) arrayList8.toArray(new cr4[0]);
                String str7 = gic.a;
                gs5 gs5Var = is5.b;
                i = i18;
                pl5 g3 = g(concat3, 3, (kl5[]) arrayList7.toArray(new kl5[0]), cr4VarArr6, null, se9.e, map4, j);
                arrayList3.add(g3);
                int length = cr4VarArr6.length;
                cr4[] cr4VarArr7 = new cr4[length];
                for (int i20 = 0; i20 < length; i20++) {
                    cr4VarArr7[i20] = hd3Var.e(cr4VarArr6[i20]);
                }
                g3.D(new q7c[]{new q7c(concat3, cr4VarArr7)}, new int[0]);
            }
            i18 = i + 1;
        }
        pl5[] pl5VarArr2 = (pl5[]) arrayList3.toArray(new pl5[0]);
        this.K = pl5VarArr2;
        this.I = pl5VarArr2.length;
        int i21 = 0;
        while (true) {
            int i22 = this.M;
            pl5VarArr = this.K;
            if (i21 >= i22) {
                break;
            }
            pl5VarArr[i21].d.m = true;
            i21++;
        }
        for (pl5 pl5Var : pl5VarArr) {
            if (!pl5Var.U) {
                ve6 ve6Var = new ve6();
                ve6Var.a = pl5Var.g0;
                pl5Var.r(new we6(ve6Var));
            }
        }
        this.L = this.K;
    }

    @Override
    public final r7c q() {
        r7c r7cVar = this.J;
        r7cVar.getClass();
        return r7cVar;
    }

    @Override
    public final boolean r(we6 we6Var) {
        pl5[] pl5VarArr;
        if (this.J == null) {
            for (pl5 pl5Var : this.K) {
                if (!pl5Var.U) {
                    ve6 ve6Var = new ve6();
                    ve6Var.a = pl5Var.g0;
                    pl5Var.r(new we6(ve6Var));
                }
            }
            return false;
        }
        return this.N.r(we6Var);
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
