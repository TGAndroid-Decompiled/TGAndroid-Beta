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
public final class as5 implements x57, ss5 {
    public final boolean H;
    public final wv8 I;
    public final hn4 J = new hn4(this, (byte) 9);
    public w57 K;
    public int L;
    public okc M;
    public zs5[] N;
    public zs5[] O;
    public int P;
    public zu2 Q;
    public long R;
    public final zf3 a;
    public final dg3 b;
    public final ha5 c;
    public final olc d;
    public final dx3 e;
    public final ax3 f;
    public final ewe h;
    public final lq n;
    public final re3 r;
    public final IdentityHashMap s;
    public final zzb w;
    public final en2 x;
    public final boolean y;

    public as5(zf3 zf3Var, dg3 dg3Var, ha5 ha5Var, olc olcVar, dx3 dx3Var, ax3 ax3Var, ewe eweVar, lq lqVar, re3 re3Var, en2 en2Var, boolean z, int i, wv8 wv8Var) {
        this.a = zf3Var;
        this.b = dg3Var;
        this.c = ha5Var;
        this.d = olcVar;
        this.e = dx3Var;
        this.f = ax3Var;
        this.h = eweVar;
        this.n = lqVar;
        this.r = re3Var;
        this.x = en2Var;
        this.y = z;
        this.H = i;
        this.I = wv8Var;
        en2Var.getClass();
        xu4 xu4Var = uz5.b;
        hp9 hp9Var = hp9.e;
        this.Q = new zu2(hp9Var, hp9Var);
        this.s = new IdentityHashMap();
        this.w = new zzb();
        this.N = new zs5[0];
        this.O = new zs5[0];
        this.R = Long.MIN_VALUE;
    }

    public static ew4 g(ew4 ew4Var, ew4 ew4Var2, boolean z) {
        es7 es7Var;
        int i;
        String str;
        String str2;
        uz5 uz5Var;
        int i2;
        int i3;
        String str3;
        int i4;
        xu4 xu4Var = uz5.b;
        hp9 hp9Var = hp9.e;
        int i5 = -1;
        if (ew4Var2 != null) {
            str2 = ew4Var2.l;
            es7Var = ew4Var2.m;
            i2 = ew4Var2.N;
            i = ew4Var2.e;
            i3 = ew4Var2.f;
            str = ew4Var2.d;
            str3 = ew4Var2.b;
            uz5Var = ew4Var2.c;
        } else {
            String y = ovc.y(1, ew4Var.l);
            es7Var = ew4Var.m;
            if (z) {
                i2 = ew4Var.N;
                i = ew4Var.e;
                i3 = ew4Var.f;
                str = ew4Var.d;
                str3 = ew4Var.b;
                str2 = y;
                uz5Var = ew4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = y;
                uz5Var = hp9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = ns7.d(str2);
        if (z) {
            int i6 = ew4Var.i;
            i5 = ew4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        dw4 dw4Var = new dw4();
        dw4Var.a = ew4Var.a;
        dw4Var.b = str3;
        dw4Var.c = uz5.q(uz5Var);
        dw4Var.r = ns7.n(ew4Var.s);
        dw4Var.s = ns7.n(d);
        dw4Var.k = str2;
        dw4Var.l = es7Var;
        dw4Var.i = i4;
        dw4Var.j = i5;
        dw4Var.M = i2;
        dw4Var.e = i;
        dw4Var.f = i3;
        dw4Var.d = str;
        return new ew4(dw4Var);
    }

    @Override
    public final void a() {
        zs5[] zs5VarArr;
        uz5 uz5Var;
        long j;
        for (zs5 zs5Var : this.N) {
            p97 p97Var = zs5Var.s;
            xr5 xr5Var = zs5Var.d;
            ArrayList arrayList = zs5Var.H;
            if (!arrayList.isEmpty()) {
                zr5 zr5Var = (zr5) kcf.c(arrayList);
                int c = xr5Var.c(zr5Var);
                int i = zr5Var.I;
                boolean z = true;
                if (c == 1) {
                    if (!zr5Var.h()) {
                        if (i == -1) {
                            z = false;
                        }
                        nif.q(z);
                        js5 b = xr5Var.g.b(zr5Var.y, false);
                        b.getClass();
                        uz5 uz5Var2 = b.r;
                        int i2 = (int) (zr5Var.s - b.k);
                        if (i2 < 0) {
                            j = 0;
                        } else {
                            if (i2 < uz5Var2.size()) {
                                uz5Var = ((gs5) uz5Var2.get(i2)).y;
                            } else {
                                uz5Var = b.s;
                            }
                            j = ((es5) uz5Var.get(i)).c;
                        }
                        zr5Var.e0 = j;
                    }
                } else if (c == 0) {
                    zs5Var.L.post(new dg5(zs5Var, zr5Var, (byte) 12));
                } else if (c == 2 && !zs5Var.n0 && p97Var.c0()) {
                    p97Var.o();
                }
            }
        }
        this.K.V(this);
    }

    @Override
    public final boolean b(Uri uri, rd rdVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        us5 us5Var;
        gm6 gm6Var;
        int u;
        boolean z4;
        us5 us5Var2;
        zs5[] zs5VarArr = this.N;
        int length = zs5VarArr.length;
        int i2 = 0;
        boolean z5 = false;
        while (i2 < length) {
            zs5 zs5Var = zs5VarArr[i2];
            xr5 xr5Var = zs5Var.d;
            us5[] us5VarArr = xr5Var.e;
            HashMap hashMap = xr5Var.g.d;
            int length2 = us5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                us5 us5Var3 = us5VarArr[i3];
                cg3 cg3Var = (cg3) hashMap.get(uri);
                if (cg3Var != null) {
                    us5Var = cg3Var.a;
                } else {
                    us5Var = null;
                }
                if (us5Var3.equals(us5Var)) {
                    if (!z) {
                        fm6 a = xr5Var.a(uri);
                        zs5Var.r.getClass();
                        gm6Var = ewe.e(a, rdVar);
                    } else {
                        gm6Var = null;
                    }
                    xr5Var.p = uri;
                    if (gm6Var != null) {
                        byte b = gm6Var.a;
                        yr5 yr5Var = xr5Var.h;
                        if (yr5Var == null || !yr5Var.k) {
                            yr5Var = null;
                        }
                        i = i2;
                        boolean z6 = false;
                        long j = gm6Var.b;
                        if (b != 1) {
                            if (b == 2) {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < us5VarArr.length) {
                                        us5 us5Var4 = us5VarArr[i4];
                                        z2 = z6;
                                        cg3 cg3Var2 = (cg3) hashMap.get(uri);
                                        if (cg3Var2 != null) {
                                            us5Var2 = cg3Var2.a;
                                        } else {
                                            us5Var2 = null;
                                        }
                                        if (us5Var4.equals(us5Var2)) {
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
                                if (i4 != -1 && (u = xr5Var.s.u(i4)) != -1 && xr5Var.s.p(u, j)) {
                                    cg3 cg3Var3 = (cg3) hashMap.get(uri);
                                    if (cg3Var3 != null) {
                                        z4 = cg3Var3.a(j, uri, null);
                                    } else {
                                        z4 = z2;
                                    }
                                    if (z4) {
                                        z3 = true;
                                    }
                                }
                            } else {
                                wzb.b(le9.l(b, "Invalid fallback selection type: "));
                                return false;
                            }
                        } else {
                            z2 = false;
                            if (yr5Var != null) {
                                xr5Var.s.f();
                                z3 = yr5Var.a(j);
                            } else {
                                cg3 cg3Var4 = (cg3) hashMap.get(uri);
                                if (cg3Var4 != null) {
                                    z3 = cg3Var4.a(j, uri, null);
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
        this.K.V(this);
        return z5;
    }

    @Override
    public final long c(long j) {
        this.R = j;
        for (zs5 zs5Var : this.N) {
            zs5Var.I(j);
        }
        return j;
    }

    public final zs5 d(String str, int i, us5[] us5VarArr, ew4[] ew4VarArr, ew4 ew4Var, List list, Map map, long j) {
        zs5 zs5Var = new zs5(str, i, this.J, new xr5(this.a, this.b, us5VarArr, ew4VarArr, this.c, this.d, this.w, list, this.I), map, this.r, j, ew4Var, this.e, this.f, this.h, this.n, this.H ? 1 : 0, null);
        zs5Var.I(this.R);
        return zs5Var;
    }

    @Override
    public final long e(defpackage.id4[] r41, boolean[] r42, defpackage.o9a[] r43, boolean[] r44, long r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.as5.e(id4[], boolean[], o9a[], boolean[], long):long");
    }

    @Override
    public final boolean f() {
        return this.Q.f();
    }

    @Override
    public final long i() {
        return this.Q.i();
    }

    @Override
    public final long j(long j, tfa tfaVar) {
        js5 js5Var;
        long j2;
        zs5[] zs5VarArr = this.O;
        int length = zs5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            zs5 zs5Var = zs5VarArr[i];
            if (zs5Var.U == 2) {
                xr5 xr5Var = zs5Var.d;
                dg3 dg3Var = xr5Var.g;
                int d = xr5Var.s.d();
                us5[] us5VarArr = xr5Var.e;
                if (d < us5VarArr.length && d != -1) {
                    js5Var = dg3Var.b(us5VarArr[xr5Var.s.m()].b(), true);
                } else {
                    js5Var = null;
                }
                if (js5Var != null) {
                    uz5 uz5Var = js5Var.r;
                    if (!uz5Var.isEmpty()) {
                        long j3 = js5Var.h - dg3Var.P;
                        long j4 = j - j3;
                        int d2 = ovc.d(uz5Var, Long.valueOf(j4), true);
                        long j5 = ((gs5) uz5Var.get(d2)).e;
                        if (js5Var.c && d2 != uz5Var.size() - 1) {
                            j2 = ((gs5) uz5Var.get(d2 + 1)).e;
                        } else {
                            j2 = j5;
                        }
                        return tfaVar.a(j4, j5, j2) + j3;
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
        zs5[] zs5VarArr;
        for (zs5 zs5Var : this.N) {
            zs5Var.D();
            if (zs5Var.n0 && !zs5Var.X) {
                throw md8.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override
    public final long m(long j) {
        zs5[] zs5VarArr = this.O;
        if (zs5VarArr.length > 0) {
            boolean H = zs5VarArr[0].H(j, false);
            int i = 1;
            while (true) {
                zs5[] zs5VarArr2 = this.O;
                if (i >= zs5VarArr2.length) {
                    break;
                }
                zs5VarArr2[i].H(j, H);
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
        zs5[] zs5VarArr;
        for (zs5 zs5Var : this.O) {
            if (zs5Var.W && !zs5Var.B()) {
                int length = zs5Var.P.length;
                for (int i = 0; i < length; i++) {
                    zs5Var.P[i].k(j, zs5Var.h0[i]);
                }
            }
        }
    }

    @Override
    public final long q() {
        return -9223372036854775807L;
    }

    @Override
    public final void s(w57 w57Var, long j) {
        String str;
        zf3 zf3Var;
        boolean z;
        Map map;
        zs5[] zs5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        uz5 uz5Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        boolean z5;
        List list;
        this.K = w57Var;
        dg3 dg3Var = this.b;
        dg3Var.e.add(this);
        ns5 ns5Var = dg3Var.w;
        ns5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        uz5 c = dg3Var.c(0);
        c.getClass();
        uz5 c2 = dg3Var.c(2);
        c2.getClass();
        uz5 c3 = dg3Var.c(3);
        c3.getClass();
        boolean isEmpty = c.isEmpty();
        this.L = 0;
        ArrayList arrayList3 = new ArrayList();
        zf3 zf3Var2 = this.a;
        boolean z6 = this.y;
        if (isEmpty) {
            str = "ID3";
            zf3Var = zf3Var2;
            z = z6;
            map = map3;
        } else {
            ew4 ew4Var = ns5Var.j;
            List list2 = ns5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                ew4 ew4Var2 = ((us5) c.get(i6)).a.a;
                int i7 = ew4Var2.B;
                String str2 = ew4Var2.l;
                if (i7 <= 0 && ovc.y(2, str2) == null) {
                    if (ovc.y(1, str2) != null) {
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
            us5[] us5VarArr = new us5[i3];
            ew4[] ew4VarArr = new ew4[i3];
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
                    us5 us5Var = (us5) c.get(i11);
                    us5VarArr[i10] = us5Var;
                    ew4VarArr[i10] = us5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = ew4VarArr[0].l;
            int x = ovc.x(2, str3);
            int i12 = 1;
            int x2 = ovc.x(1, str3);
            if ((x2 == 1 || (x2 == 0 && c2.isEmpty())) && x <= 1 && x2 + x > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            z = z6;
            zs5 d = d("main", (z7 || x2 <= 0) ? 0 : 0, us5VarArr, ew4VarArr, ew4Var, list3, map3, j);
            arrayList3.add(d);
            if (z && z5) {
                ArrayList arrayList4 = new ArrayList();
                if (x > 0) {
                    ew4[] ew4VarArr2 = new ew4[i3];
                    int i13 = 0;
                    while (i13 < i3) {
                        ew4 ew4Var3 = ew4VarArr[i13];
                        ew4[] ew4VarArr3 = ew4VarArr;
                        String y = ovc.y(2, ew4Var3.l);
                        String d2 = ns7.d(y);
                        dw4 dw4Var = new dw4();
                        dw4Var.a = ew4Var3.a;
                        dw4Var.b = ew4Var3.b;
                        dw4Var.c = uz5.q(ew4Var3.c);
                        dw4Var.r = ns7.n(ew4Var3.s);
                        dw4Var.s = ns7.n(d2);
                        dw4Var.k = y;
                        dw4Var.l = ew4Var3.m;
                        dw4Var.i = ew4Var3.i;
                        dw4Var.j = ew4Var3.j;
                        dw4Var.z = ew4Var3.A;
                        dw4Var.A = ew4Var3.B;
                        dw4Var.a(ew4Var3.F);
                        dw4Var.e = ew4Var3.e;
                        dw4Var.f = ew4Var3.f;
                        dw4Var.K = ew4Var3.L;
                        ew4VarArr2[i13] = new ew4(dw4Var);
                        i13++;
                        ew4VarArr = ew4VarArr3;
                        map3 = map3;
                    }
                    ew4[] ew4VarArr4 = ew4VarArr;
                    map = map3;
                    arrayList4.add(new nkc("main", ew4VarArr2));
                    if (x2 > 0 && (ew4Var != null || c2.isEmpty())) {
                        dw4 a = g(ew4VarArr4[0], ew4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new nkc("main:audio", new ew4(a)));
                    }
                    if (list3 != null) {
                        for (int i14 = 0; i14 < list3.size(); i14++) {
                            String l = le9.l(i14, "main:cc:");
                            dw4 a2 = zf3Var2.e((ew4) list3.get(i14)).a();
                            a2.m = "main";
                            arrayList4.add(new nkc(l, new ew4(a2)));
                        }
                    }
                    zf3Var = zf3Var2;
                } else {
                    map = map3;
                    zf3Var = zf3Var2;
                    ew4[] ew4VarArr5 = new ew4[i3];
                    for (int i15 = 0; i15 < i3; i15++) {
                        ew4VarArr5[i15] = g(ew4VarArr[i15], ew4Var, true);
                    }
                    arrayList4.add(new nkc("main", ew4VarArr5));
                }
                dw4 dw4Var2 = new dw4();
                str = "ID3";
                dw4Var2.a = str;
                dw4Var2.s = ns7.n("application/id3");
                dw4Var2.m = "main";
                nkc nkcVar = new nkc("main:id3", new ew4(dw4Var2));
                arrayList4.add(nkcVar);
                d.E((nkc[]) arrayList4.toArray(new nkc[0]), arrayList4.indexOf(nkcVar));
            } else {
                map = map3;
                str = "ID3";
                zf3Var = zf3Var2;
            }
        }
        ArrayList arrayList5 = new ArrayList(c2.size());
        ArrayList arrayList6 = new ArrayList(c2.size());
        HashSet hashSet2 = new HashSet();
        int i16 = 0;
        while (i16 < c2.size()) {
            String str4 = ((us5) c2.get(i16)).a.c;
            str4.getClass();
            if (!hashSet2.add(str4)) {
                arrayList = arrayList5;
                i2 = i16;
                uz5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            } else {
                arrayList5.clear();
                arrayList6.clear();
                boolean z8 = true;
                for (int i17 = 0; i17 < c2.size(); i17++) {
                    if (str4.equals(((us5) c2.get(i17)).a.c)) {
                        us5 us5Var2 = (us5) c2.get(i17);
                        ew4 ew4Var4 = us5Var2.a.a;
                        arrayList5.add(us5Var2);
                        arrayList6.add(ew4Var4);
                        if (ovc.x(1, ew4Var4.l) == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z8 &= z2;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = ovc.a;
                arrayList = arrayList5;
                i2 = i16;
                uz5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                zs5 d3 = d(concat, 1, (us5[]) arrayList5.toArray(new us5[0]), (ew4[]) arrayList6.toArray(new ew4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(d3);
                if (z && z8) {
                    String concat2 = concat.concat(":id3");
                    dw4 dw4Var3 = new dw4();
                    dw4Var3.a = str;
                    dw4Var3.s = ns7.n("application/id3");
                    dw4Var3.m = concat;
                    d3.E(new nkc[]{new nkc(concat, (ew4[]) arrayList2.toArray(new ew4[0])), new nkc(concat2, new ew4(dw4Var3))}, 1);
                }
            }
            i16 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = uz5Var;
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
            String str6 = ((us5) c3.get(i18)).a.c;
            str6.getClass();
            if (!hashSet3.add(str6)) {
                i = i18;
            } else {
                arrayList7.clear();
                arrayList8.clear();
                for (int i19 = 0; i19 < c3.size(); i19++) {
                    if (str6.equals(((us5) c3.get(i19)).a.c)) {
                        us5 us5Var3 = (us5) c3.get(i19);
                        arrayList7.add(us5Var3);
                        arrayList8.add(us5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                ew4[] ew4VarArr6 = (ew4[]) arrayList8.toArray(new ew4[0]);
                String str7 = ovc.a;
                xu4 xu4Var = uz5.b;
                i = i18;
                zs5 d4 = d(concat3, 3, (us5[]) arrayList7.toArray(new us5[0]), ew4VarArr6, null, hp9.e, map4, j);
                arrayList3.add(d4);
                int length = ew4VarArr6.length;
                ew4[] ew4VarArr7 = new ew4[length];
                for (int i20 = 0; i20 < length; i20++) {
                    ew4VarArr7[i20] = zf3Var.e(ew4VarArr6[i20]);
                }
                d4.E(new nkc[]{new nkc(concat3, ew4VarArr7)}, new int[0]);
            }
            i18 = i + 1;
        }
        zs5[] zs5VarArr2 = (zs5[]) arrayList3.toArray(new zs5[0]);
        this.N = zs5VarArr2;
        this.L = zs5VarArr2.length;
        int i21 = 0;
        while (true) {
            int i22 = this.P;
            zs5VarArr = this.N;
            if (i21 >= i22) {
                break;
            }
            zs5VarArr[i21].d.m = true;
            i21++;
        }
        for (zs5 zs5Var : zs5VarArr) {
            if (!zs5Var.X) {
                vm6 vm6Var = new vm6();
                vm6Var.a = zs5Var.j0;
                zs5Var.u(new wm6(vm6Var));
            }
        }
        this.O = this.N;
    }

    @Override
    public final okc t() {
        okc okcVar = this.M;
        okcVar.getClass();
        return okcVar;
    }

    @Override
    public final boolean u(wm6 wm6Var) {
        zs5[] zs5VarArr;
        if (this.M == null) {
            for (zs5 zs5Var : this.N) {
                if (!zs5Var.X) {
                    vm6 vm6Var = new vm6();
                    vm6Var.a = zs5Var.j0;
                    zs5Var.u(new wm6(vm6Var));
                }
            }
            return false;
        }
        return this.Q.u(wm6Var);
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
    public final void h() {
    }
}
