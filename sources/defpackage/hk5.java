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
public final class hk5 implements px6, zk5 {
    public final boolean H;
    public final sl8 I;
    public final ej4 J = new ej4(this, (byte) 8);
    public ox6 K;
    public int L;
    public j8f M;
    public gl5[] N;
    public gl5[] O;
    public int P;
    public qr2 Q;
    public long R;
    public final kc3 a;
    public final oc3 b;
    public final tq9 c;
    public final l9f d;
    public final pt3 e;
    public final mt3 f;
    public final rfi h;
    public final yq n;
    public final oh2 r;
    public final IdentityHashMap s;
    public final m59 w;
    public final fk7 x;
    public final boolean y;

    public hk5(kc3 kc3Var, oc3 oc3Var, tq9 tq9Var, l9f l9fVar, pt3 pt3Var, mt3 mt3Var, rfi rfiVar, yq yqVar, oh2 oh2Var, fk7 fk7Var, boolean z, int i, sl8 sl8Var) {
        this.a = kc3Var;
        this.b = oc3Var;
        this.c = tq9Var;
        this.d = l9fVar;
        this.e = pt3Var;
        this.f = mt3Var;
        this.h = rfiVar;
        this.n = yqVar;
        this.r = oh2Var;
        this.x = fk7Var;
        this.y = z;
        this.H = i;
        this.I = sl8Var;
        fk7Var.getClass();
        mp4 mp4Var = vr5.b;
        wd9 wd9Var = wd9.e;
        this.Q = new qr2(wd9Var, wd9Var);
        this.s = new IdentityHashMap();
        this.w = new m59((byte) 21);
        this.N = new gl5[0];
        this.O = new gl5[0];
        this.R = Long.MIN_VALUE;
    }

    public static qq4 j(qq4 qq4Var, qq4 qq4Var2, boolean z) {
        ij7 ij7Var;
        int i;
        String str;
        String str2;
        vr5 vr5Var;
        int i2;
        int i3;
        String str3;
        int i4;
        mp4 mp4Var = vr5.b;
        wd9 wd9Var = wd9.e;
        int i5 = -1;
        if (qq4Var2 != null) {
            str2 = qq4Var2.l;
            ij7Var = qq4Var2.m;
            i2 = qq4Var2.N;
            i = qq4Var2.e;
            i3 = qq4Var2.f;
            str = qq4Var2.d;
            str3 = qq4Var2.b;
            vr5Var = qq4Var2.c;
        } else {
            String y = pjf.y(1, qq4Var.l);
            ij7Var = qq4Var.m;
            if (z) {
                i2 = qq4Var.N;
                i = qq4Var.e;
                i3 = qq4Var.f;
                str = qq4Var.d;
                str3 = qq4Var.b;
                str2 = y;
                vr5Var = qq4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = y;
                vr5Var = wd9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = rj7.d(str2);
        if (z) {
            int i6 = qq4Var.i;
            i5 = qq4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        pq4 pq4Var = new pq4();
        pq4Var.a = qq4Var.a;
        pq4Var.b = str3;
        pq4Var.c = vr5.q(vr5Var);
        pq4Var.r = rj7.n(qq4Var.s);
        pq4Var.s = rj7.n(d);
        pq4Var.k = str2;
        pq4Var.l = ij7Var;
        pq4Var.i = i4;
        pq4Var.j = i5;
        pq4Var.M = i2;
        pq4Var.e = i;
        pq4Var.f = i3;
        pq4Var.d = str;
        return new qq4(pq4Var);
    }

    @Override
    public final void a() {
        gl5[] gl5VarArr;
        vr5 vr5Var;
        long j;
        for (gl5 gl5Var : this.N) {
            f17 f17Var = gl5Var.s;
            ek5 ek5Var = gl5Var.d;
            ArrayList arrayList = gl5Var.H;
            if (!arrayList.isEmpty()) {
                gk5 gk5Var = (gk5) m1i.c(arrayList);
                int c = ek5Var.c(gk5Var);
                int i = gk5Var.I;
                boolean z = true;
                if (c == 1) {
                    if (!gk5Var.h()) {
                        if (i == -1) {
                            z = false;
                        }
                        a7i.q(z);
                        qk5 b = ek5Var.g.b(gk5Var.y, false);
                        b.getClass();
                        vr5 vr5Var2 = b.r;
                        int i2 = (int) (gk5Var.s - b.k);
                        if (i2 < 0) {
                            j = 0;
                        } else {
                            if (i2 < vr5Var2.size()) {
                                vr5Var = ((nk5) vr5Var2.get(i2)).y;
                            } else {
                                vr5Var = b.s;
                            }
                            j = ((lk5) vr5Var.get(i)).c;
                        }
                        gk5Var.e0 = j;
                    }
                } else if (c == 0) {
                    gl5Var.L.post(new b85(gl5Var, gk5Var, (byte) 14));
                } else if (c == 2 && !gl5Var.n0 && f17Var.R()) {
                    f17Var.o();
                }
            }
        }
        this.K.r(this);
    }

    @Override
    public final long b(long j) {
        this.R = j;
        for (gl5 gl5Var : this.N) {
            gl5Var.H(j);
        }
        return j;
    }

    @Override
    public final boolean c(Uri uri, pe peVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        bl5 bl5Var;
        sd6 sd6Var;
        int u;
        boolean z4;
        bl5 bl5Var2;
        gl5[] gl5VarArr = this.N;
        int length = gl5VarArr.length;
        int i2 = 0;
        boolean z5 = false;
        while (i2 < length) {
            gl5 gl5Var = gl5VarArr[i2];
            ek5 ek5Var = gl5Var.d;
            bl5[] bl5VarArr = ek5Var.e;
            HashMap hashMap = ek5Var.g.d;
            int length2 = bl5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                bl5 bl5Var3 = bl5VarArr[i3];
                nc3 nc3Var = (nc3) hashMap.get(uri);
                if (nc3Var != null) {
                    bl5Var = nc3Var.a;
                } else {
                    bl5Var = null;
                }
                if (bl5Var3.equals(bl5Var)) {
                    if (!z) {
                        rd6 a = ek5Var.a(uri);
                        gl5Var.r.getClass();
                        sd6Var = rfi.d(a, peVar);
                    } else {
                        sd6Var = null;
                    }
                    ek5Var.p = uri;
                    if (sd6Var != null) {
                        byte b = sd6Var.a;
                        fk5 fk5Var = ek5Var.h;
                        if (fk5Var == null || !fk5Var.k) {
                            fk5Var = null;
                        }
                        i = i2;
                        boolean z6 = false;
                        long j = sd6Var.b;
                        if (b != 1) {
                            if (b == 2) {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < bl5VarArr.length) {
                                        bl5 bl5Var4 = bl5VarArr[i4];
                                        z2 = z6;
                                        nc3 nc3Var2 = (nc3) hashMap.get(uri);
                                        if (nc3Var2 != null) {
                                            bl5Var2 = nc3Var2.a;
                                        } else {
                                            bl5Var2 = null;
                                        }
                                        if (bl5Var4.equals(bl5Var2)) {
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
                                if (i4 != -1 && (u = ek5Var.s.u(i4)) != -1 && ek5Var.s.p(u, j)) {
                                    nc3 nc3Var3 = (nc3) hashMap.get(uri);
                                    if (nc3Var3 != null) {
                                        z4 = nc3Var3.a(j, uri, null);
                                    } else {
                                        z4 = z2;
                                    }
                                    if (z4) {
                                        z3 = true;
                                    }
                                }
                            } else {
                                une.b(loa.k(b, "Invalid fallback selection type: "));
                                return false;
                            }
                        } else {
                            z2 = false;
                            if (fk5Var != null) {
                                ek5Var.s.f();
                                z3 = fk5Var.a(j);
                            } else {
                                nc3 nc3Var4 = (nc3) hashMap.get(uri);
                                if (nc3Var4 != null) {
                                    z3 = nc3Var4.a(j, uri, null);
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
        this.K.r(this);
        return z5;
    }

    @Override
    public final boolean d() {
        return this.Q.d();
    }

    public final gl5 e(String str, int i, bl5[] bl5VarArr, qq4[] qq4VarArr, qq4 qq4Var, List list, Map map, long j) {
        gl5 gl5Var = new gl5(str, i, this.J, new ek5(this.a, this.b, bl5VarArr, qq4VarArr, this.c, this.d, this.w, list, this.I), map, this.r, j, qq4Var, this.e, this.f, this.h, this.n, this.H ? 1 : 0, null);
        gl5Var.H(this.R);
        return gl5Var;
    }

    @Override
    public final long f(defpackage.r84[] r41, boolean[] r42, defpackage.ax9[] r43, boolean[] r44, long r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hk5.f(r84[], boolean[], ax9[], boolean[], long):long");
    }

    @Override
    public final long h() {
        return this.Q.h();
    }

    @Override
    public final long i(long j, b3a b3aVar) {
        qk5 qk5Var;
        long j2;
        gl5[] gl5VarArr = this.O;
        int length = gl5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            gl5 gl5Var = gl5VarArr[i];
            if (gl5Var.U == 2) {
                ek5 ek5Var = gl5Var.d;
                oc3 oc3Var = ek5Var.g;
                int d = ek5Var.s.d();
                bl5[] bl5VarArr = ek5Var.e;
                if (d < bl5VarArr.length && d != -1) {
                    qk5Var = oc3Var.b(bl5VarArr[ek5Var.s.m()].b(), true);
                } else {
                    qk5Var = null;
                }
                if (qk5Var != null) {
                    vr5 vr5Var = qk5Var.r;
                    if (!vr5Var.isEmpty()) {
                        long j3 = qk5Var.h - oc3Var.P;
                        long j4 = j - j3;
                        int d2 = pjf.d(vr5Var, Long.valueOf(j4), true);
                        long j5 = ((nk5) vr5Var.get(d2)).e;
                        if (qk5Var.c && d2 != vr5Var.size() - 1) {
                            j2 = ((nk5) vr5Var.get(d2 + 1)).e;
                        } else {
                            j2 = j5;
                        }
                        return b3aVar.a(j4, j5, j2) + j3;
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
        gl5[] gl5VarArr;
        for (gl5 gl5Var : this.N) {
            gl5Var.D();
            if (gl5Var.n0 && !gl5Var.X) {
                throw k48.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override
    public final long l(long j) {
        gl5[] gl5VarArr = this.O;
        if (gl5VarArr.length > 0) {
            boolean G = gl5VarArr[0].G(j, false);
            int i = 1;
            while (true) {
                gl5[] gl5VarArr2 = this.O;
                if (i >= gl5VarArr2.length) {
                    break;
                }
                gl5VarArr2[i].G(j, G);
                i++;
            }
            if (G) {
                ((SparseArray) this.w.b).clear();
            }
        }
        return j;
    }

    @Override
    public final void m(long j) {
        gl5[] gl5VarArr;
        for (gl5 gl5Var : this.O) {
            if (gl5Var.W && !gl5Var.B()) {
                int length = gl5Var.P.length;
                for (int i = 0; i < length; i++) {
                    gl5Var.P[i].k(j, gl5Var.h0[i]);
                }
            }
        }
    }

    @Override
    public final long o() {
        return -9223372036854775807L;
    }

    @Override
    public final void q(ox6 ox6Var, long j) {
        String str;
        kc3 kc3Var;
        boolean z;
        Map map;
        gl5[] gl5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        vr5 vr5Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        boolean z5;
        List list;
        this.K = ox6Var;
        oc3 oc3Var = this.b;
        oc3Var.e.add(this);
        uk5 uk5Var = oc3Var.w;
        uk5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        vr5 c = oc3Var.c(0);
        c.getClass();
        vr5 c2 = oc3Var.c(2);
        c2.getClass();
        vr5 c3 = oc3Var.c(3);
        c3.getClass();
        boolean isEmpty = c.isEmpty();
        this.L = 0;
        ArrayList arrayList3 = new ArrayList();
        kc3 kc3Var2 = this.a;
        boolean z6 = this.y;
        if (isEmpty) {
            str = "ID3";
            kc3Var = kc3Var2;
            z = z6;
            map = map3;
        } else {
            qq4 qq4Var = uk5Var.j;
            List list2 = uk5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                qq4 qq4Var2 = ((bl5) c.get(i6)).a.a;
                int i7 = qq4Var2.B;
                String str2 = qq4Var2.l;
                if (i7 <= 0 && pjf.y(2, str2) == null) {
                    if (pjf.y(1, str2) != null) {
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
            bl5[] bl5VarArr = new bl5[i3];
            qq4[] qq4VarArr = new qq4[i3];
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
                    bl5 bl5Var = (bl5) c.get(i11);
                    bl5VarArr[i10] = bl5Var;
                    qq4VarArr[i10] = bl5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = qq4VarArr[0].l;
            int x = pjf.x(2, str3);
            int i12 = 1;
            int x2 = pjf.x(1, str3);
            if ((x2 == 1 || (x2 == 0 && c2.isEmpty())) && x <= 1 && x2 + x > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            z = z6;
            gl5 e = e("main", (z7 || x2 <= 0) ? 0 : 0, bl5VarArr, qq4VarArr, qq4Var, list3, map3, j);
            arrayList3.add(e);
            if (z && z5) {
                ArrayList arrayList4 = new ArrayList();
                if (x > 0) {
                    qq4[] qq4VarArr2 = new qq4[i3];
                    int i13 = 0;
                    while (i13 < i3) {
                        qq4 qq4Var3 = qq4VarArr[i13];
                        qq4[] qq4VarArr3 = qq4VarArr;
                        String y = pjf.y(2, qq4Var3.l);
                        String d = rj7.d(y);
                        pq4 pq4Var = new pq4();
                        pq4Var.a = qq4Var3.a;
                        pq4Var.b = qq4Var3.b;
                        pq4Var.c = vr5.q(qq4Var3.c);
                        pq4Var.r = rj7.n(qq4Var3.s);
                        pq4Var.s = rj7.n(d);
                        pq4Var.k = y;
                        pq4Var.l = qq4Var3.m;
                        pq4Var.i = qq4Var3.i;
                        pq4Var.j = qq4Var3.j;
                        pq4Var.z = qq4Var3.A;
                        pq4Var.A = qq4Var3.B;
                        pq4Var.a(qq4Var3.F);
                        pq4Var.e = qq4Var3.e;
                        pq4Var.f = qq4Var3.f;
                        pq4Var.K = qq4Var3.L;
                        qq4VarArr2[i13] = new qq4(pq4Var);
                        i13++;
                        qq4VarArr = qq4VarArr3;
                        map3 = map3;
                    }
                    qq4[] qq4VarArr4 = qq4VarArr;
                    map = map3;
                    arrayList4.add(new i8f("main", qq4VarArr2));
                    if (x2 > 0 && (qq4Var != null || c2.isEmpty())) {
                        pq4 a = j(qq4VarArr4[0], qq4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new i8f("main:audio", new qq4(a)));
                    }
                    if (list3 != null) {
                        for (int i14 = 0; i14 < list3.size(); i14++) {
                            String k = loa.k(i14, "main:cc:");
                            pq4 a2 = kc3Var2.e((qq4) list3.get(i14)).a();
                            a2.m = "main";
                            arrayList4.add(new i8f(k, new qq4(a2)));
                        }
                    }
                    kc3Var = kc3Var2;
                } else {
                    map = map3;
                    kc3Var = kc3Var2;
                    qq4[] qq4VarArr5 = new qq4[i3];
                    for (int i15 = 0; i15 < i3; i15++) {
                        qq4VarArr5[i15] = j(qq4VarArr[i15], qq4Var, true);
                    }
                    arrayList4.add(new i8f("main", qq4VarArr5));
                }
                pq4 pq4Var2 = new pq4();
                str = "ID3";
                pq4Var2.a = str;
                pq4Var2.s = rj7.n("application/id3");
                pq4Var2.m = "main";
                i8f i8fVar = new i8f("main:id3", new qq4(pq4Var2));
                arrayList4.add(i8fVar);
                e.E((i8f[]) arrayList4.toArray(new i8f[0]), arrayList4.indexOf(i8fVar));
            } else {
                map = map3;
                str = "ID3";
                kc3Var = kc3Var2;
            }
        }
        ArrayList arrayList5 = new ArrayList(c2.size());
        ArrayList arrayList6 = new ArrayList(c2.size());
        HashSet hashSet2 = new HashSet();
        int i16 = 0;
        while (i16 < c2.size()) {
            String str4 = ((bl5) c2.get(i16)).a.c;
            str4.getClass();
            if (!hashSet2.add(str4)) {
                arrayList = arrayList5;
                i2 = i16;
                vr5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            } else {
                arrayList5.clear();
                arrayList6.clear();
                boolean z8 = true;
                for (int i17 = 0; i17 < c2.size(); i17++) {
                    if (str4.equals(((bl5) c2.get(i17)).a.c)) {
                        bl5 bl5Var2 = (bl5) c2.get(i17);
                        qq4 qq4Var4 = bl5Var2.a.a;
                        arrayList5.add(bl5Var2);
                        arrayList6.add(qq4Var4);
                        if (pjf.x(1, qq4Var4.l) == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z8 &= z2;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = pjf.a;
                arrayList = arrayList5;
                i2 = i16;
                vr5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                gl5 e2 = e(concat, 1, (bl5[]) arrayList5.toArray(new bl5[0]), (qq4[]) arrayList6.toArray(new qq4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(e2);
                if (z && z8) {
                    String concat2 = concat.concat(":id3");
                    pq4 pq4Var3 = new pq4();
                    pq4Var3.a = str;
                    pq4Var3.s = rj7.n("application/id3");
                    pq4Var3.m = concat;
                    e2.E(new i8f[]{new i8f(concat, (qq4[]) arrayList2.toArray(new qq4[0])), new i8f(concat2, new qq4(pq4Var3))}, 1);
                }
            }
            i16 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = vr5Var;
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
            String str6 = ((bl5) c3.get(i18)).a.c;
            str6.getClass();
            if (!hashSet3.add(str6)) {
                i = i18;
            } else {
                arrayList7.clear();
                arrayList8.clear();
                for (int i19 = 0; i19 < c3.size(); i19++) {
                    if (str6.equals(((bl5) c3.get(i19)).a.c)) {
                        bl5 bl5Var3 = (bl5) c3.get(i19);
                        arrayList7.add(bl5Var3);
                        arrayList8.add(bl5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                qq4[] qq4VarArr6 = (qq4[]) arrayList8.toArray(new qq4[0]);
                String str7 = pjf.a;
                mp4 mp4Var = vr5.b;
                i = i18;
                gl5 e3 = e(concat3, 3, (bl5[]) arrayList7.toArray(new bl5[0]), qq4VarArr6, null, wd9.e, map4, j);
                arrayList3.add(e3);
                int length = qq4VarArr6.length;
                qq4[] qq4VarArr7 = new qq4[length];
                for (int i20 = 0; i20 < length; i20++) {
                    qq4VarArr7[i20] = kc3Var.e(qq4VarArr6[i20]);
                }
                e3.E(new i8f[]{new i8f(concat3, qq4VarArr7)}, new int[0]);
            }
            i18 = i + 1;
        }
        gl5[] gl5VarArr2 = (gl5[]) arrayList3.toArray(new gl5[0]);
        this.N = gl5VarArr2;
        this.L = gl5VarArr2.length;
        int i21 = 0;
        while (true) {
            int i22 = this.P;
            gl5VarArr = this.N;
            if (i21 >= i22) {
                break;
            }
            gl5VarArr[i21].d.m = true;
            i21++;
        }
        for (gl5 gl5Var : gl5VarArr) {
            if (!gl5Var.X) {
                he6 he6Var = new he6();
                he6Var.a = gl5Var.j0;
                gl5Var.u(new ie6(he6Var));
            }
        }
        this.O = this.N;
    }

    @Override
    public final j8f s() {
        j8f j8fVar = this.M;
        j8fVar.getClass();
        return j8fVar;
    }

    @Override
    public final boolean u(ie6 ie6Var) {
        gl5[] gl5VarArr;
        if (this.M == null) {
            for (gl5 gl5Var : this.N) {
                if (!gl5Var.X) {
                    he6 he6Var = new he6();
                    he6Var.a = gl5Var.j0;
                    gl5Var.u(new ie6(he6Var));
                }
            }
            return false;
        }
        return this.Q.u(ie6Var);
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
    public final void g() {
    }
}
