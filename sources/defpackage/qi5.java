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
public final class qi5 implements vv6, ij5 {
    public final boolean E;
    public final ti8 F;
    public final dj4 G = new dj4(this, (byte) 7);
    public uv6 H;
    public int I;
    public v4c J;
    public pj5[] K;
    public pj5[] L;
    public int M;
    public ks2 N;
    public final long O;
    public final qc3 a;
    public final uc3 b;
    public final jcd c;
    public final w5c d;
    public final xs3 e;
    public final us3 f;
    public final iaf h;
    public final kq n;
    public final oz6 r;
    public final IdentityHashMap s;
    public final et8 w;
    public final vi7 x;
    public final boolean y;

    public qi5(qc3 qc3Var, uc3 uc3Var, jcd jcdVar, w5c w5cVar, xs3 xs3Var, us3 us3Var, iaf iafVar, kq kqVar, oz6 oz6Var, vi7 vi7Var, boolean z, int i, ti8 ti8Var) {
        this.a = qc3Var;
        this.b = uc3Var;
        this.c = jcdVar;
        this.d = w5cVar;
        this.e = xs3Var;
        this.f = us3Var;
        this.h = iafVar;
        this.n = kqVar;
        this.r = oz6Var;
        this.x = vi7Var;
        this.y = z;
        this.E = i;
        this.F = ti8Var;
        vi7Var.getClass();
        iq5 iq5Var = kq5.b;
        bc9 bc9Var = bc9.e;
        this.N = new ks2(bc9Var, bc9Var);
        this.s = new IdentityHashMap();
        this.w = new et8();
        this.K = new pj5[0];
        this.L = new pj5[0];
        this.O = Long.MIN_VALUE;
    }

    public static np4 i(np4 np4Var, np4 np4Var2, boolean z) {
        yh7 yh7Var;
        int i;
        String str;
        String str2;
        kq5 kq5Var;
        int i2;
        int i3;
        String str3;
        int i4;
        iq5 iq5Var = kq5.b;
        bc9 bc9Var = bc9.e;
        int i5 = -1;
        if (np4Var2 != null) {
            str2 = np4Var2.l;
            yh7Var = np4Var2.m;
            i2 = np4Var2.N;
            i = np4Var2.e;
            i3 = np4Var2.f;
            str = np4Var2.d;
            str3 = np4Var2.b;
            kq5Var = np4Var2.c;
        } else {
            String w = ifc.w(1, np4Var.l);
            yh7Var = np4Var.m;
            if (z) {
                i2 = np4Var.N;
                i = np4Var.e;
                i3 = np4Var.f;
                str = np4Var.d;
                str3 = np4Var.b;
                str2 = w;
                kq5Var = np4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = w;
                kq5Var = bc9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = hi7.d(str2);
        if (z) {
            int i6 = np4Var.i;
            i5 = np4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        mp4 mp4Var = new mp4();
        mp4Var.a = np4Var.a;
        mp4Var.b = str3;
        mp4Var.c = kq5.q(kq5Var);
        mp4Var.r = hi7.n(np4Var.s);
        mp4Var.s = hi7.n(d);
        mp4Var.k = str2;
        mp4Var.l = yh7Var;
        mp4Var.i = i4;
        mp4Var.j = i5;
        mp4Var.M = i2;
        mp4Var.e = i;
        mp4Var.f = i3;
        mp4Var.d = str;
        return new np4(mp4Var);
    }

    @Override
    public final void a() {
        pj5[] pj5VarArr;
        kq5 kq5Var;
        long j;
        for (pj5 pj5Var : this.K) {
            oz6 oz6Var = pj5Var.s;
            ni5 ni5Var = pj5Var.d;
            ArrayList arrayList = pj5Var.E;
            if (!arrayList.isEmpty()) {
                pi5 pi5Var = (pi5) nte.b(arrayList);
                int c = ni5Var.c(pi5Var);
                int i = pi5Var.F;
                boolean z = true;
                if (c == 1) {
                    if (!pi5Var.h()) {
                        if (i == -1) {
                            z = false;
                        }
                        kze.p(z);
                        zi5 b = ni5Var.g.b(pi5Var.y, false);
                        b.getClass();
                        kq5 kq5Var2 = b.r;
                        int i2 = (int) (pi5Var.s - b.k);
                        if (i2 < 0) {
                            j = 0;
                        } else {
                            if (i2 < kq5Var2.size()) {
                                kq5Var = ((wi5) kq5Var2.get(i2)).y;
                            } else {
                                kq5Var = b.s;
                            }
                            j = ((ui5) kq5Var.get(i)).c;
                        }
                        pi5Var.b0 = j;
                    }
                } else if (c == 0) {
                    pj5Var.I.post(new hi5(pj5Var, pi5Var, (byte) 2));
                } else if (c == 2 && !pj5Var.k0 && oz6Var.X()) {
                    oz6Var.v();
                }
            }
        }
        this.H.r(this);
    }

    @Override
    public final boolean b(Uri uri, ee eeVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        kj5 kj5Var;
        gc6 gc6Var;
        int u;
        boolean z4;
        kj5 kj5Var2;
        pj5[] pj5VarArr = this.K;
        int length = pj5VarArr.length;
        int i2 = 0;
        boolean z5 = false;
        while (i2 < length) {
            pj5 pj5Var = pj5VarArr[i2];
            ni5 ni5Var = pj5Var.d;
            kj5[] kj5VarArr = ni5Var.e;
            HashMap hashMap = ni5Var.g.d;
            int length2 = kj5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                kj5 kj5Var3 = kj5VarArr[i3];
                tc3 tc3Var = (tc3) hashMap.get(uri);
                if (tc3Var != null) {
                    kj5Var = tc3Var.a;
                } else {
                    kj5Var = null;
                }
                if (kj5Var3.equals(kj5Var)) {
                    if (!z) {
                        fc6 a = ni5Var.a(uri);
                        pj5Var.r.getClass();
                        gc6Var = iaf.u3(a, eeVar);
                    } else {
                        gc6Var = null;
                    }
                    ni5Var.p = uri;
                    if (gc6Var != null) {
                        byte b = gc6Var.a;
                        oi5 oi5Var = ni5Var.h;
                        if (oi5Var == null || !oi5Var.k) {
                            oi5Var = null;
                        }
                        i = i2;
                        boolean z6 = false;
                        long j = gc6Var.b;
                        if (b != 1) {
                            if (b == 2) {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < kj5VarArr.length) {
                                        kj5 kj5Var4 = kj5VarArr[i4];
                                        z2 = z6;
                                        tc3 tc3Var2 = (tc3) hashMap.get(uri);
                                        if (tc3Var2 != null) {
                                            kj5Var2 = tc3Var2.a;
                                        } else {
                                            kj5Var2 = null;
                                        }
                                        if (kj5Var4.equals(kj5Var2)) {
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
                                if (i4 != -1 && (u = ni5Var.s.u(i4)) != -1 && ni5Var.s.p(u, j)) {
                                    tc3 tc3Var3 = (tc3) hashMap.get(uri);
                                    if (tc3Var3 != null) {
                                        z4 = tc3Var3.a(j, uri, null);
                                    } else {
                                        z4 = z2;
                                    }
                                    if (z4) {
                                        z3 = true;
                                    }
                                }
                            } else {
                                okb.g(mk9.k(b, "Invalid fallback selection type: "));
                                return false;
                            }
                        } else {
                            z2 = false;
                            if (oi5Var != null) {
                                ni5Var.s.f();
                                z3 = oi5Var.a(j);
                            } else {
                                tc3 tc3Var4 = (tc3) hashMap.get(uri);
                                if (tc3Var4 != null) {
                                    z3 = tc3Var4.a(j, uri, null);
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
        this.H.r(this);
        return z5;
    }

    @Override
    public final long c(defpackage.h84[] r41, boolean[] r42, defpackage.tv9[] r43, boolean[] r44, long r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qi5.c(h84[], boolean[], tv9[], boolean[], long):long");
    }

    @Override
    public final boolean e() {
        return this.N.e();
    }

    @Override
    public final long f() {
        return this.N.f();
    }

    public final defpackage.pj5 g(java.lang.String r18, int r19, defpackage.kj5[] r20, defpackage.np4[] r21, defpackage.np4 r22, java.util.List r23, java.util.Map r24, long r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qi5.g(java.lang.String, int, kj5[], np4[], np4, java.util.List, java.util.Map, long):pj5");
    }

    @Override
    public final long h(long j, t1a t1aVar) {
        zi5 zi5Var;
        long j2;
        pj5[] pj5VarArr = this.L;
        int length = pj5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            pj5 pj5Var = pj5VarArr[i];
            if (pj5Var.R == 2) {
                ni5 ni5Var = pj5Var.d;
                uc3 uc3Var = ni5Var.g;
                int d = ni5Var.s.d();
                kj5[] kj5VarArr = ni5Var.e;
                if (d < kj5VarArr.length && d != -1) {
                    zi5Var = uc3Var.b(kj5VarArr[ni5Var.s.m()].b(), true);
                } else {
                    zi5Var = null;
                }
                if (zi5Var != null) {
                    kq5 kq5Var = zi5Var.r;
                    if (!kq5Var.isEmpty()) {
                        long j3 = zi5Var.h - uc3Var.M;
                        long j4 = j - j3;
                        int d2 = ifc.d(kq5Var, Long.valueOf(j4), true);
                        long j5 = ((wi5) kq5Var.get(d2)).e;
                        if (zi5Var.c && d2 != kq5Var.size() - 1) {
                            j2 = ((wi5) kq5Var.get(d2 + 1)).e;
                        } else {
                            j2 = j5;
                        }
                        return t1aVar.a(j4, j5, j2) + j3;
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
        pj5[] pj5VarArr;
        for (pj5 pj5Var : this.K) {
            pj5Var.C();
            if (pj5Var.k0 && !pj5Var.U) {
                throw q08.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override
    public final long k(long j) {
        pj5[] pj5VarArr = this.L;
        if (pj5VarArr.length > 0) {
            boolean F = pj5VarArr[0].F(j, false);
            int i = 1;
            while (true) {
                pj5[] pj5VarArr2 = this.L;
                if (i >= pj5VarArr2.length) {
                    break;
                }
                pj5VarArr2[i].F(j, F);
                i++;
            }
            if (F) {
                ((SparseArray) this.w.b).clear();
            }
        }
        return j;
    }

    @Override
    public final void l(long j) {
        pj5[] pj5VarArr;
        for (pj5 pj5Var : this.L) {
            if (pj5Var.T && !pj5Var.z()) {
                int length = pj5Var.M.length;
                for (int i = 0; i < length; i++) {
                    pj5Var.M[i].k(j, pj5Var.e0[i]);
                }
            }
        }
    }

    @Override
    public final long n() {
        return -9223372036854775807L;
    }

    @Override
    public final void o(uv6 uv6Var, long j) {
        String str;
        qc3 qc3Var;
        boolean z;
        Map map;
        pj5[] pj5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        kq5 kq5Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        boolean z5;
        List list;
        this.H = uv6Var;
        uc3 uc3Var = this.b;
        uc3Var.e.add(this);
        dj5 dj5Var = uc3Var.w;
        dj5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        kq5 c = uc3Var.c(0);
        c.getClass();
        kq5 c2 = uc3Var.c(2);
        c2.getClass();
        kq5 c3 = uc3Var.c(3);
        c3.getClass();
        boolean isEmpty = c.isEmpty();
        this.I = 0;
        ArrayList arrayList3 = new ArrayList();
        qc3 qc3Var2 = this.a;
        boolean z6 = this.y;
        if (isEmpty) {
            str = "ID3";
            qc3Var = qc3Var2;
            z = z6;
            map = map3;
        } else {
            np4 np4Var = dj5Var.j;
            List list2 = dj5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                np4 np4Var2 = ((kj5) c.get(i6)).a.a;
                int i7 = np4Var2.B;
                String str2 = np4Var2.l;
                if (i7 <= 0 && ifc.w(2, str2) == null) {
                    if (ifc.w(1, str2) != null) {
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
            kj5[] kj5VarArr = new kj5[i3];
            np4[] np4VarArr = new np4[i3];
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
                    kj5 kj5Var = (kj5) c.get(i11);
                    kj5VarArr[i10] = kj5Var;
                    np4VarArr[i10] = kj5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = np4VarArr[0].l;
            int v = ifc.v(2, str3);
            int i12 = 1;
            int v2 = ifc.v(1, str3);
            if ((v2 == 1 || (v2 == 0 && c2.isEmpty())) && v <= 1 && v2 + v > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            z = z6;
            pj5 g = g("main", (z7 || v2 <= 0) ? 0 : 0, kj5VarArr, np4VarArr, np4Var, list3, map3, j);
            arrayList3.add(g);
            if (z && z5) {
                ArrayList arrayList4 = new ArrayList();
                if (v > 0) {
                    np4[] np4VarArr2 = new np4[i3];
                    int i13 = 0;
                    while (i13 < i3) {
                        np4 np4Var3 = np4VarArr[i13];
                        np4[] np4VarArr3 = np4VarArr;
                        String w = ifc.w(2, np4Var3.l);
                        String d = hi7.d(w);
                        mp4 mp4Var = new mp4();
                        mp4Var.a = np4Var3.a;
                        mp4Var.b = np4Var3.b;
                        mp4Var.c = kq5.q(np4Var3.c);
                        mp4Var.r = hi7.n(np4Var3.s);
                        mp4Var.s = hi7.n(d);
                        mp4Var.k = w;
                        mp4Var.l = np4Var3.m;
                        mp4Var.i = np4Var3.i;
                        mp4Var.j = np4Var3.j;
                        mp4Var.z = np4Var3.A;
                        mp4Var.A = np4Var3.B;
                        mp4Var.a(np4Var3.F);
                        mp4Var.e = np4Var3.e;
                        mp4Var.f = np4Var3.f;
                        mp4Var.K = np4Var3.L;
                        np4VarArr2[i13] = new np4(mp4Var);
                        i13++;
                        np4VarArr = np4VarArr3;
                        map3 = map3;
                    }
                    np4[] np4VarArr4 = np4VarArr;
                    map = map3;
                    arrayList4.add(new u4c("main", np4VarArr2));
                    if (v2 > 0 && (np4Var != null || c2.isEmpty())) {
                        mp4 a = i(np4VarArr4[0], np4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new u4c("main:audio", new np4(a)));
                    }
                    if (list3 != null) {
                        for (int i14 = 0; i14 < list3.size(); i14++) {
                            String k = mk9.k(i14, "main:cc:");
                            mp4 a2 = qc3Var2.e((np4) list3.get(i14)).a();
                            a2.m = "main";
                            arrayList4.add(new u4c(k, new np4(a2)));
                        }
                    }
                    qc3Var = qc3Var2;
                } else {
                    map = map3;
                    qc3Var = qc3Var2;
                    np4[] np4VarArr5 = new np4[i3];
                    for (int i15 = 0; i15 < i3; i15++) {
                        np4VarArr5[i15] = i(np4VarArr[i15], np4Var, true);
                    }
                    arrayList4.add(new u4c("main", np4VarArr5));
                }
                mp4 mp4Var2 = new mp4();
                str = "ID3";
                mp4Var2.a = str;
                mp4Var2.s = hi7.n("application/id3");
                mp4Var2.m = "main";
                u4c u4cVar = new u4c("main:id3", new np4(mp4Var2));
                arrayList4.add(u4cVar);
                g.D((u4c[]) arrayList4.toArray(new u4c[0]), arrayList4.indexOf(u4cVar));
            } else {
                map = map3;
                str = "ID3";
                qc3Var = qc3Var2;
            }
        }
        ArrayList arrayList5 = new ArrayList(c2.size());
        ArrayList arrayList6 = new ArrayList(c2.size());
        HashSet hashSet2 = new HashSet();
        int i16 = 0;
        while (i16 < c2.size()) {
            String str4 = ((kj5) c2.get(i16)).a.c;
            str4.getClass();
            if (!hashSet2.add(str4)) {
                arrayList = arrayList5;
                i2 = i16;
                kq5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            } else {
                arrayList5.clear();
                arrayList6.clear();
                boolean z8 = true;
                for (int i17 = 0; i17 < c2.size(); i17++) {
                    if (str4.equals(((kj5) c2.get(i17)).a.c)) {
                        kj5 kj5Var2 = (kj5) c2.get(i17);
                        np4 np4Var4 = kj5Var2.a.a;
                        arrayList5.add(kj5Var2);
                        arrayList6.add(np4Var4);
                        if (ifc.v(1, np4Var4.l) == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z8 &= z2;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = ifc.a;
                arrayList = arrayList5;
                i2 = i16;
                kq5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                pj5 g2 = g(concat, 1, (kj5[]) arrayList5.toArray(new kj5[0]), (np4[]) arrayList6.toArray(new np4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(g2);
                if (z && z8) {
                    String concat2 = concat.concat(":id3");
                    mp4 mp4Var3 = new mp4();
                    mp4Var3.a = str;
                    mp4Var3.s = hi7.n("application/id3");
                    mp4Var3.m = concat;
                    g2.D(new u4c[]{new u4c(concat, (np4[]) arrayList2.toArray(new np4[0])), new u4c(concat2, new np4(mp4Var3))}, 1);
                }
            }
            i16 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = kq5Var;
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
            String str6 = ((kj5) c3.get(i18)).a.c;
            str6.getClass();
            if (!hashSet3.add(str6)) {
                i = i18;
            } else {
                arrayList7.clear();
                arrayList8.clear();
                for (int i19 = 0; i19 < c3.size(); i19++) {
                    if (str6.equals(((kj5) c3.get(i19)).a.c)) {
                        kj5 kj5Var3 = (kj5) c3.get(i19);
                        arrayList7.add(kj5Var3);
                        arrayList8.add(kj5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                np4[] np4VarArr6 = (np4[]) arrayList8.toArray(new np4[0]);
                String str7 = ifc.a;
                iq5 iq5Var = kq5.b;
                i = i18;
                pj5 g3 = g(concat3, 3, (kj5[]) arrayList7.toArray(new kj5[0]), np4VarArr6, null, bc9.e, map4, j);
                arrayList3.add(g3);
                int length = np4VarArr6.length;
                np4[] np4VarArr7 = new np4[length];
                for (int i20 = 0; i20 < length; i20++) {
                    np4VarArr7[i20] = qc3Var.e(np4VarArr6[i20]);
                }
                g3.D(new u4c[]{new u4c(concat3, np4VarArr7)}, new int[0]);
            }
            i18 = i + 1;
        }
        pj5[] pj5VarArr2 = (pj5[]) arrayList3.toArray(new pj5[0]);
        this.K = pj5VarArr2;
        this.I = pj5VarArr2.length;
        int i21 = 0;
        while (true) {
            int i22 = this.M;
            pj5VarArr = this.K;
            if (i21 >= i22) {
                break;
            }
            pj5VarArr[i21].d.m = true;
            i21++;
        }
        for (pj5 pj5Var : pj5VarArr) {
            if (!pj5Var.U) {
                vc6 vc6Var = new vc6();
                vc6Var.a = pj5Var.g0;
                pj5Var.s(new wc6(vc6Var));
            }
        }
        this.L = this.K;
    }

    @Override
    public final v4c q() {
        v4c v4cVar = this.J;
        v4cVar.getClass();
        return v4cVar;
    }

    @Override
    public final boolean s(wc6 wc6Var) {
        pj5[] pj5VarArr;
        if (this.J == null) {
            for (pj5 pj5Var : this.K) {
                if (!pj5Var.U) {
                    vc6 vc6Var = new vc6();
                    vc6Var.a = pj5Var.g0;
                    pj5Var.s(new wc6(vc6Var));
                }
            }
            return false;
        }
        return this.N.s(wc6Var);
    }

    @Override
    public final long t() {
        return this.N.t();
    }

    @Override
    public final void u(long j) {
        this.N.u(j);
    }

    @Override
    public final void d() {
    }
}
