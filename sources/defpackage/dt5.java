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
public final class dt5 implements u67, vt5 {
    public final boolean H;
    public final jw8 I;
    public final jo4 J = new jo4(this, (byte) 10);
    public t67 K;
    public int L;
    public ilc M;
    public cu5[] N;
    public cu5[] O;
    public int P;
    public aw2 Q;
    public long R;
    public final bh3 a;
    public final fh3 b;
    public final ob5 c;
    public final kmc d;
    public final jy3 e;
    public final gy3 f;
    public final jxe h;
    public final lr n;
    public final z63 r;
    public final IdentityHashMap s;
    public final ef9 w;
    public final fo2 x;
    public final boolean y;

    public dt5(bh3 bh3Var, fh3 fh3Var, ob5 ob5Var, kmc kmcVar, jy3 jy3Var, gy3 gy3Var, jxe jxeVar, lr lrVar, z63 z63Var, fo2 fo2Var, boolean z, int i, jw8 jw8Var) {
        this.a = bh3Var;
        this.b = fh3Var;
        this.c = ob5Var;
        this.d = kmcVar;
        this.e = jy3Var;
        this.f = gy3Var;
        this.h = jxeVar;
        this.n = lrVar;
        this.r = z63Var;
        this.x = fo2Var;
        this.y = z;
        this.H = i;
        this.I = jw8Var;
        fo2Var.getClass();
        zv4 zv4Var = x06.b;
        zp9 zp9Var = zp9.e;
        this.Q = new aw2(zp9Var, zp9Var);
        this.s = new IdentityHashMap();
        this.w = new ef9((byte) 22);
        this.N = new cu5[0];
        this.O = new cu5[0];
        this.R = Long.MIN_VALUE;
    }

    public static gx4 j(gx4 gx4Var, gx4 gx4Var2, boolean z) {
        ct7 ct7Var;
        int i;
        String str;
        String str2;
        x06 x06Var;
        int i2;
        int i3;
        String str3;
        int i4;
        zv4 zv4Var = x06.b;
        zp9 zp9Var = zp9.e;
        int i5 = -1;
        if (gx4Var2 != null) {
            str2 = gx4Var2.l;
            ct7Var = gx4Var2.m;
            i2 = gx4Var2.N;
            i = gx4Var2.e;
            i3 = gx4Var2.f;
            str = gx4Var2.d;
            str3 = gx4Var2.b;
            x06Var = gx4Var2.c;
        } else {
            String y = swc.y(1, gx4Var.l);
            ct7Var = gx4Var.m;
            if (z) {
                i2 = gx4Var.N;
                i = gx4Var.e;
                i3 = gx4Var.f;
                str = gx4Var.d;
                str3 = gx4Var.b;
                str2 = y;
                x06Var = gx4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = y;
                x06Var = zp9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = lt7.d(str2);
        if (z) {
            int i6 = gx4Var.i;
            i5 = gx4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        fx4 fx4Var = new fx4();
        fx4Var.a = gx4Var.a;
        fx4Var.b = str3;
        fx4Var.c = x06.q(x06Var);
        fx4Var.r = lt7.n(gx4Var.s);
        fx4Var.s = lt7.n(d);
        fx4Var.k = str2;
        fx4Var.l = ct7Var;
        fx4Var.i = i4;
        fx4Var.j = i5;
        fx4Var.M = i2;
        fx4Var.e = i;
        fx4Var.f = i3;
        fx4Var.d = str;
        return new gx4(fx4Var);
    }

    @Override
    public final void a() {
        cu5[] cu5VarArr;
        x06 x06Var;
        long j;
        for (cu5 cu5Var : this.N) {
            ma7 ma7Var = cu5Var.s;
            at5 at5Var = cu5Var.d;
            ArrayList arrayList = cu5Var.H;
            if (!arrayList.isEmpty()) {
                ct5 ct5Var = (ct5) sdf.c(arrayList);
                int c = at5Var.c(ct5Var);
                int i = ct5Var.I;
                boolean z = true;
                if (c == 1) {
                    if (!ct5Var.g()) {
                        if (i == -1) {
                            z = false;
                        }
                        tjf.q(z);
                        mt5 b = at5Var.g.b(ct5Var.y, false);
                        b.getClass();
                        x06 x06Var2 = b.r;
                        int i2 = (int) (ct5Var.s - b.k);
                        if (i2 < 0) {
                            j = 0;
                        } else {
                            if (i2 < x06Var2.size()) {
                                x06Var = ((jt5) x06Var2.get(i2)).y;
                            } else {
                                x06Var = b.s;
                            }
                            j = ((ht5) x06Var.get(i)).c;
                        }
                        ct5Var.e0 = j;
                    }
                } else if (c == 0) {
                    cu5Var.L.post(new af5(cu5Var, ct5Var, (byte) 14));
                } else if (c == 2 && !cu5Var.n0 && ma7Var.d0()) {
                    ma7Var.p();
                }
            }
        }
        this.K.R(this);
    }

    @Override
    public final long b(long j) {
        this.R = j;
        for (cu5 cu5Var : this.N) {
            cu5Var.I(j);
        }
        return j;
    }

    @Override
    public final boolean c(Uri uri, re reVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        xt5 xt5Var;
        mn6 mn6Var;
        int u;
        boolean z4;
        xt5 xt5Var2;
        cu5[] cu5VarArr = this.N;
        int length = cu5VarArr.length;
        int i2 = 0;
        boolean z5 = false;
        while (i2 < length) {
            cu5 cu5Var = cu5VarArr[i2];
            at5 at5Var = cu5Var.d;
            xt5[] xt5VarArr = at5Var.e;
            HashMap hashMap = at5Var.g.d;
            int length2 = xt5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                xt5 xt5Var3 = xt5VarArr[i3];
                eh3 eh3Var = (eh3) hashMap.get(uri);
                if (eh3Var != null) {
                    xt5Var = eh3Var.a;
                } else {
                    xt5Var = null;
                }
                if (xt5Var3.equals(xt5Var)) {
                    if (!z) {
                        ln6 a = at5Var.a(uri);
                        cu5Var.r.getClass();
                        mn6Var = jxe.e(a, reVar);
                    } else {
                        mn6Var = null;
                    }
                    at5Var.p = uri;
                    if (mn6Var != null) {
                        byte b = mn6Var.a;
                        bt5 bt5Var = at5Var.h;
                        if (bt5Var == null || !bt5Var.k) {
                            bt5Var = null;
                        }
                        i = i2;
                        boolean z6 = false;
                        long j = mn6Var.b;
                        if (b != 1) {
                            if (b == 2) {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < xt5VarArr.length) {
                                        xt5 xt5Var4 = xt5VarArr[i4];
                                        z2 = z6;
                                        eh3 eh3Var2 = (eh3) hashMap.get(uri);
                                        if (eh3Var2 != null) {
                                            xt5Var2 = eh3Var2.a;
                                        } else {
                                            xt5Var2 = null;
                                        }
                                        if (xt5Var4.equals(xt5Var2)) {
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
                                if (i4 != -1 && (u = at5Var.s.u(i4)) != -1 && at5Var.s.p(u, j)) {
                                    eh3 eh3Var3 = (eh3) hashMap.get(uri);
                                    if (eh3Var3 != null) {
                                        z4 = eh3Var3.a(j, uri, null);
                                    } else {
                                        z4 = z2;
                                    }
                                    if (z4) {
                                        z3 = true;
                                    }
                                }
                            } else {
                                qac.g(bxb.i(b, "Invalid fallback selection type: "));
                                return false;
                            }
                        } else {
                            z2 = false;
                            if (bt5Var != null) {
                                at5Var.s.f();
                                z3 = bt5Var.a(j);
                            } else {
                                eh3 eh3Var4 = (eh3) hashMap.get(uri);
                                if (eh3Var4 != null) {
                                    z3 = eh3Var4.a(j, uri, null);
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
    public final long d(defpackage.le4[] r41, boolean[] r42, defpackage.caa[] r43, boolean[] r44, long r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dt5.d(le4[], boolean[], caa[], boolean[], long):long");
    }

    @Override
    public final boolean f() {
        return this.Q.f();
    }

    public final cu5 g(String str, int i, xt5[] xt5VarArr, gx4[] gx4VarArr, gx4 gx4Var, List list, Map map, long j) {
        cu5 cu5Var = new cu5(str, i, this.J, new at5(this.a, this.b, xt5VarArr, gx4VarArr, this.c, this.d, this.w, list, this.I), map, this.r, j, gx4Var, this.e, this.f, this.h, this.n, this.H ? 1 : 0, null);
        cu5Var.I(this.R);
        return cu5Var;
    }

    @Override
    public final long h() {
        return this.Q.h();
    }

    @Override
    public final long i(long j, jga jgaVar) {
        mt5 mt5Var;
        long j2;
        cu5[] cu5VarArr = this.O;
        int length = cu5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            cu5 cu5Var = cu5VarArr[i];
            if (cu5Var.U == 2) {
                at5 at5Var = cu5Var.d;
                fh3 fh3Var = at5Var.g;
                int d = at5Var.s.d();
                xt5[] xt5VarArr = at5Var.e;
                if (d < xt5VarArr.length && d != -1) {
                    mt5Var = fh3Var.b(xt5VarArr[at5Var.s.m()].b(), true);
                } else {
                    mt5Var = null;
                }
                if (mt5Var != null) {
                    x06 x06Var = mt5Var.r;
                    if (!x06Var.isEmpty()) {
                        long j3 = mt5Var.h - fh3Var.P;
                        long j4 = j - j3;
                        int d2 = swc.d(x06Var, Long.valueOf(j4), true);
                        long j5 = ((jt5) x06Var.get(d2)).e;
                        if (mt5Var.c && d2 != x06Var.size() - 1) {
                            j2 = ((jt5) x06Var.get(d2 + 1)).e;
                        } else {
                            j2 = j5;
                        }
                        return jgaVar.a(j4, j5, j2) + j3;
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
        cu5[] cu5VarArr;
        for (cu5 cu5Var : this.N) {
            cu5Var.D();
            if (cu5Var.n0 && !cu5Var.X) {
                throw be8.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override
    public final long m(long j) {
        cu5[] cu5VarArr = this.O;
        if (cu5VarArr.length > 0) {
            boolean H = cu5VarArr[0].H(j, false);
            int i = 1;
            while (true) {
                cu5[] cu5VarArr2 = this.O;
                if (i >= cu5VarArr2.length) {
                    break;
                }
                cu5VarArr2[i].H(j, H);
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
        cu5[] cu5VarArr;
        for (cu5 cu5Var : this.O) {
            if (cu5Var.W && !cu5Var.B()) {
                int length = cu5Var.P.length;
                for (int i = 0; i < length; i++) {
                    cu5Var.P[i].k(j, cu5Var.h0[i]);
                }
            }
        }
    }

    @Override
    public final long p() {
        return -9223372036854775807L;
    }

    @Override
    public final void q(t67 t67Var, long j) {
        String str;
        bh3 bh3Var;
        boolean z;
        Map map;
        cu5[] cu5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        x06 x06Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        boolean z5;
        List list;
        this.K = t67Var;
        fh3 fh3Var = this.b;
        fh3Var.e.add(this);
        qt5 qt5Var = fh3Var.w;
        qt5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        x06 c = fh3Var.c(0);
        c.getClass();
        x06 c2 = fh3Var.c(2);
        c2.getClass();
        x06 c3 = fh3Var.c(3);
        c3.getClass();
        boolean isEmpty = c.isEmpty();
        this.L = 0;
        ArrayList arrayList3 = new ArrayList();
        bh3 bh3Var2 = this.a;
        boolean z6 = this.y;
        if (isEmpty) {
            str = "ID3";
            bh3Var = bh3Var2;
            z = z6;
            map = map3;
        } else {
            gx4 gx4Var = qt5Var.j;
            List list2 = qt5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                gx4 gx4Var2 = ((xt5) c.get(i6)).a.a;
                int i7 = gx4Var2.B;
                String str2 = gx4Var2.l;
                if (i7 <= 0 && swc.y(2, str2) == null) {
                    if (swc.y(1, str2) != null) {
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
            xt5[] xt5VarArr = new xt5[i3];
            gx4[] gx4VarArr = new gx4[i3];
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
                    xt5 xt5Var = (xt5) c.get(i11);
                    xt5VarArr[i10] = xt5Var;
                    gx4VarArr[i10] = xt5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = gx4VarArr[0].l;
            int x = swc.x(2, str3);
            int i12 = 1;
            int x2 = swc.x(1, str3);
            if ((x2 == 1 || (x2 == 0 && c2.isEmpty())) && x <= 1 && x2 + x > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            z = z6;
            cu5 g = g("main", (z7 || x2 <= 0) ? 0 : 0, xt5VarArr, gx4VarArr, gx4Var, list3, map3, j);
            arrayList3.add(g);
            if (z && z5) {
                ArrayList arrayList4 = new ArrayList();
                if (x > 0) {
                    gx4[] gx4VarArr2 = new gx4[i3];
                    int i13 = 0;
                    while (i13 < i3) {
                        gx4 gx4Var3 = gx4VarArr[i13];
                        gx4[] gx4VarArr3 = gx4VarArr;
                        String y = swc.y(2, gx4Var3.l);
                        String d = lt7.d(y);
                        fx4 fx4Var = new fx4();
                        fx4Var.a = gx4Var3.a;
                        fx4Var.b = gx4Var3.b;
                        fx4Var.c = x06.q(gx4Var3.c);
                        fx4Var.r = lt7.n(gx4Var3.s);
                        fx4Var.s = lt7.n(d);
                        fx4Var.k = y;
                        fx4Var.l = gx4Var3.m;
                        fx4Var.i = gx4Var3.i;
                        fx4Var.j = gx4Var3.j;
                        fx4Var.z = gx4Var3.A;
                        fx4Var.A = gx4Var3.B;
                        fx4Var.a(gx4Var3.F);
                        fx4Var.e = gx4Var3.e;
                        fx4Var.f = gx4Var3.f;
                        fx4Var.K = gx4Var3.L;
                        gx4VarArr2[i13] = new gx4(fx4Var);
                        i13++;
                        gx4VarArr = gx4VarArr3;
                        map3 = map3;
                    }
                    gx4[] gx4VarArr4 = gx4VarArr;
                    map = map3;
                    arrayList4.add(new hlc("main", gx4VarArr2));
                    if (x2 > 0 && (gx4Var != null || c2.isEmpty())) {
                        fx4 a = j(gx4VarArr4[0], gx4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new hlc("main:audio", new gx4(a)));
                    }
                    if (list3 != null) {
                        for (int i14 = 0; i14 < list3.size(); i14++) {
                            String i15 = bxb.i(i14, "main:cc:");
                            fx4 a2 = bh3Var2.e((gx4) list3.get(i14)).a();
                            a2.m = "main";
                            arrayList4.add(new hlc(i15, new gx4(a2)));
                        }
                    }
                    bh3Var = bh3Var2;
                } else {
                    map = map3;
                    bh3Var = bh3Var2;
                    gx4[] gx4VarArr5 = new gx4[i3];
                    for (int i16 = 0; i16 < i3; i16++) {
                        gx4VarArr5[i16] = j(gx4VarArr[i16], gx4Var, true);
                    }
                    arrayList4.add(new hlc("main", gx4VarArr5));
                }
                fx4 fx4Var2 = new fx4();
                str = "ID3";
                fx4Var2.a = str;
                fx4Var2.s = lt7.n("application/id3");
                fx4Var2.m = "main";
                hlc hlcVar = new hlc("main:id3", new gx4(fx4Var2));
                arrayList4.add(hlcVar);
                g.E((hlc[]) arrayList4.toArray(new hlc[0]), arrayList4.indexOf(hlcVar));
            } else {
                map = map3;
                str = "ID3";
                bh3Var = bh3Var2;
            }
        }
        ArrayList arrayList5 = new ArrayList(c2.size());
        ArrayList arrayList6 = new ArrayList(c2.size());
        HashSet hashSet2 = new HashSet();
        int i17 = 0;
        while (i17 < c2.size()) {
            String str4 = ((xt5) c2.get(i17)).a.c;
            str4.getClass();
            if (!hashSet2.add(str4)) {
                arrayList = arrayList5;
                i2 = i17;
                x06Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            } else {
                arrayList5.clear();
                arrayList6.clear();
                boolean z8 = true;
                for (int i18 = 0; i18 < c2.size(); i18++) {
                    if (str4.equals(((xt5) c2.get(i18)).a.c)) {
                        xt5 xt5Var2 = (xt5) c2.get(i18);
                        gx4 gx4Var4 = xt5Var2.a.a;
                        arrayList5.add(xt5Var2);
                        arrayList6.add(gx4Var4);
                        if (swc.x(1, gx4Var4.l) == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z8 &= z2;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = swc.a;
                arrayList = arrayList5;
                i2 = i17;
                x06Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                cu5 g2 = g(concat, 1, (xt5[]) arrayList5.toArray(new xt5[0]), (gx4[]) arrayList6.toArray(new gx4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(g2);
                if (z && z8) {
                    String concat2 = concat.concat(":id3");
                    fx4 fx4Var3 = new fx4();
                    fx4Var3.a = str;
                    fx4Var3.s = lt7.n("application/id3");
                    fx4Var3.m = concat;
                    g2.E(new hlc[]{new hlc(concat, (gx4[]) arrayList2.toArray(new gx4[0])), new hlc(concat2, new gx4(fx4Var3))}, 1);
                }
            }
            i17 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = x06Var;
            hashSet2 = hashSet;
            map = map2;
        }
        Map map4 = map;
        this.P = arrayList3.size();
        ArrayList arrayList7 = new ArrayList(c3.size());
        ArrayList arrayList8 = new ArrayList(c3.size());
        HashSet hashSet3 = new HashSet();
        int i19 = 0;
        while (i19 < c3.size()) {
            String str6 = ((xt5) c3.get(i19)).a.c;
            str6.getClass();
            if (!hashSet3.add(str6)) {
                i = i19;
            } else {
                arrayList7.clear();
                arrayList8.clear();
                for (int i20 = 0; i20 < c3.size(); i20++) {
                    if (str6.equals(((xt5) c3.get(i20)).a.c)) {
                        xt5 xt5Var3 = (xt5) c3.get(i20);
                        arrayList7.add(xt5Var3);
                        arrayList8.add(xt5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                gx4[] gx4VarArr6 = (gx4[]) arrayList8.toArray(new gx4[0]);
                String str7 = swc.a;
                zv4 zv4Var = x06.b;
                i = i19;
                cu5 g3 = g(concat3, 3, (xt5[]) arrayList7.toArray(new xt5[0]), gx4VarArr6, null, zp9.e, map4, j);
                arrayList3.add(g3);
                int length = gx4VarArr6.length;
                gx4[] gx4VarArr7 = new gx4[length];
                for (int i21 = 0; i21 < length; i21++) {
                    gx4VarArr7[i21] = bh3Var.e(gx4VarArr6[i21]);
                }
                g3.E(new hlc[]{new hlc(concat3, gx4VarArr7)}, new int[0]);
            }
            i19 = i + 1;
        }
        cu5[] cu5VarArr2 = (cu5[]) arrayList3.toArray(new cu5[0]);
        this.N = cu5VarArr2;
        this.L = cu5VarArr2.length;
        int i22 = 0;
        while (true) {
            int i23 = this.P;
            cu5VarArr = this.N;
            if (i22 >= i23) {
                break;
            }
            cu5VarArr[i22].d.m = true;
            i22++;
        }
        for (cu5 cu5Var : cu5VarArr) {
            if (!cu5Var.X) {
                bo6 bo6Var = new bo6();
                bo6Var.a = cu5Var.j0;
                cu5Var.t(new co6(bo6Var));
            }
        }
        this.O = this.N;
    }

    @Override
    public final ilc s() {
        ilc ilcVar = this.M;
        ilcVar.getClass();
        return ilcVar;
    }

    @Override
    public final boolean t(co6 co6Var) {
        cu5[] cu5VarArr;
        if (this.M == null) {
            for (cu5 cu5Var : this.N) {
                if (!cu5Var.X) {
                    bo6 bo6Var = new bo6();
                    bo6Var.a = cu5Var.j0;
                    cu5Var.t(new co6(bo6Var));
                }
            }
            return false;
        }
        return this.Q.t(co6Var);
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
