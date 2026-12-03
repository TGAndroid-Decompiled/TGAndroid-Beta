package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
public final class sk5 implements vx6, kl5 {
    public final boolean E;
    public final ol8 F;
    public final do4 G = new do4(this, (byte) 7);
    public ux6 H;
    public int I;
    public s7c J;
    public rl5[] K;
    public rl5[] L;
    public int M;
    public at2 N;
    public final long O;
    public final id3 a;
    public final md3 b;
    public final vu2 c;
    public final t8c d;
    public final rt3 e;
    public final ot3 f;
    public final qdf h;
    public final xp n;
    public final p17 r;
    public final IdentityHashMap s;
    public final yw4 w;
    public final xk7 x;
    public final boolean y;

    public sk5(id3 id3Var, md3 md3Var, vu2 vu2Var, t8c t8cVar, rt3 rt3Var, ot3 ot3Var, qdf qdfVar, xp xpVar, p17 p17Var, xk7 xk7Var, boolean z, int i, ol8 ol8Var) {
        this.a = id3Var;
        this.b = md3Var;
        this.c = vu2Var;
        this.d = t8cVar;
        this.e = rt3Var;
        this.f = ot3Var;
        this.h = qdfVar;
        this.n = xpVar;
        this.r = p17Var;
        this.x = xk7Var;
        this.y = z;
        this.E = i;
        this.F = ol8Var;
        xk7Var.getClass();
        is5 is5Var = ks5.b;
        te9 te9Var = te9.e;
        this.N = new at2(te9Var, te9Var);
        this.s = new IdentityHashMap();
        this.w = new yw4((byte) 1);
        this.K = new rl5[0];
        this.L = new rl5[0];
        this.O = Long.MIN_VALUE;
    }

    public static er4 i(er4 er4Var, er4 er4Var2, boolean z) {
        ak7 ak7Var;
        int i;
        String str;
        String str2;
        ks5 ks5Var;
        int i2;
        int i3;
        String str3;
        int i4;
        is5 is5Var = ks5.b;
        te9 te9Var = te9.e;
        int i5 = -1;
        if (er4Var2 != null) {
            str2 = er4Var2.l;
            ak7Var = er4Var2.m;
            i2 = er4Var2.N;
            i = er4Var2.e;
            i3 = er4Var2.f;
            str = er4Var2.d;
            str3 = er4Var2.b;
            ks5Var = er4Var2.c;
        } else {
            String w = hic.w(1, er4Var.l);
            ak7Var = er4Var.m;
            if (z) {
                i2 = er4Var.N;
                i = er4Var.e;
                i3 = er4Var.f;
                str = er4Var.d;
                str3 = er4Var.b;
                str2 = w;
                ks5Var = er4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = w;
                ks5Var = te9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = jk7.d(str2);
        if (z) {
            int i6 = er4Var.i;
            i5 = er4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        dr4 dr4Var = new dr4();
        dr4Var.a = er4Var.a;
        dr4Var.b = str3;
        dr4Var.c = ks5.q(ks5Var);
        dr4Var.r = jk7.n(er4Var.s);
        dr4Var.s = jk7.n(d);
        dr4Var.k = str2;
        dr4Var.l = ak7Var;
        dr4Var.i = i4;
        dr4Var.j = i5;
        dr4Var.M = i2;
        dr4Var.e = i;
        dr4Var.f = i3;
        dr4Var.d = str;
        return new er4(dr4Var);
    }

    @Override
    public final void a() {
        rl5[] rl5VarArr;
        ks5 ks5Var;
        long j;
        for (rl5 rl5Var : this.K) {
            p17 p17Var = rl5Var.s;
            ok5 ok5Var = rl5Var.d;
            ArrayList arrayList = rl5Var.E;
            if (!arrayList.isEmpty()) {
                rk5 rk5Var = (rk5) xwe.b(arrayList);
                int c = ok5Var.c(rk5Var);
                int i = rk5Var.F;
                boolean z = true;
                if (c == 1) {
                    if (!rk5Var.h()) {
                        if (i == -1) {
                            z = false;
                        }
                        v2f.p(z);
                        bl5 b = ok5Var.g.b(rk5Var.y, false);
                        b.getClass();
                        ks5 ks5Var2 = b.r;
                        int i2 = (int) (rk5Var.s - b.k);
                        if (i2 < 0) {
                            j = 0;
                        } else {
                            if (i2 < ks5Var2.size()) {
                                ks5Var = ((yk5) ks5Var2.get(i2)).y;
                            } else {
                                ks5Var = b.s;
                            }
                            j = ((wk5) ks5Var.get(i)).c;
                        }
                        rk5Var.b0 = j;
                    }
                } else if (c == 0) {
                    rl5Var.I.post(new pk5(rl5Var, rk5Var, (byte) 1));
                } else if (c == 2 && !rl5Var.k0 && p17Var.Z()) {
                    p17Var.w();
                }
            }
        }
        this.H.t(this);
    }

    @Override
    public final boolean b(Uri uri, md mdVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        ml5 ml5Var;
        ie6 ie6Var;
        int u;
        boolean z4;
        ml5 ml5Var2;
        rl5[] rl5VarArr = this.K;
        int length = rl5VarArr.length;
        int i2 = 0;
        boolean z5 = false;
        while (i2 < length) {
            rl5 rl5Var = rl5VarArr[i2];
            ok5 ok5Var = rl5Var.d;
            ml5[] ml5VarArr = ok5Var.e;
            HashMap hashMap = ok5Var.g.d;
            int length2 = ml5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                ml5 ml5Var3 = ml5VarArr[i3];
                ld3 ld3Var = (ld3) hashMap.get(uri);
                if (ld3Var != null) {
                    ml5Var = ld3Var.a;
                } else {
                    ml5Var = null;
                }
                if (ml5Var3.equals(ml5Var)) {
                    if (!z) {
                        he6 a = ok5Var.a(uri);
                        rl5Var.r.getClass();
                        ie6Var = qdf.u3(a, mdVar);
                    } else {
                        ie6Var = null;
                    }
                    ok5Var.p = uri;
                    if (ie6Var != null) {
                        byte b = ie6Var.a;
                        qk5 qk5Var = ok5Var.h;
                        if (qk5Var == null || !qk5Var.k) {
                            qk5Var = null;
                        }
                        i = i2;
                        boolean z6 = false;
                        long j = ie6Var.b;
                        if (b != 1) {
                            if (b == 2) {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < ml5VarArr.length) {
                                        ml5 ml5Var4 = ml5VarArr[i4];
                                        z2 = z6;
                                        ld3 ld3Var2 = (ld3) hashMap.get(uri);
                                        if (ld3Var2 != null) {
                                            ml5Var2 = ld3Var2.a;
                                        } else {
                                            ml5Var2 = null;
                                        }
                                        if (ml5Var4.equals(ml5Var2)) {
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
                                if (i4 != -1 && (u = ok5Var.s.u(i4)) != -1 && ok5Var.s.p(u, j)) {
                                    ld3 ld3Var3 = (ld3) hashMap.get(uri);
                                    if (ld3Var3 != null) {
                                        z4 = ld3Var3.a(j, uri, null);
                                    } else {
                                        z4 = z2;
                                    }
                                    if (z4) {
                                        z3 = true;
                                    }
                                }
                            } else {
                                knb.g(ep9.j(b, "Invalid fallback selection type: "));
                                return false;
                            }
                        } else {
                            z2 = false;
                            if (qk5Var != null) {
                                ok5Var.s.f();
                                z3 = qk5Var.a(j);
                            } else {
                                ld3 ld3Var4 = (ld3) hashMap.get(uri);
                                if (ld3Var4 != null) {
                                    z3 = ld3Var4.a(j, uri, null);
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
    public final long c(defpackage.g94[] r41, boolean[] r42, defpackage.ky9[] r43, boolean[] r44, long r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sk5.c(g94[], boolean[], ky9[], boolean[], long):long");
    }

    @Override
    public final long e() {
        return this.N.e();
    }

    @Override
    public final boolean f() {
        return this.N.f();
    }

    public final defpackage.rl5 g(java.lang.String r18, int r19, defpackage.ml5[] r20, defpackage.er4[] r21, defpackage.er4 r22, java.util.List r23, java.util.Map r24, long r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sk5.g(java.lang.String, int, ml5[], er4[], er4, java.util.List, java.util.Map, long):rl5");
    }

    @Override
    public final long h(long j, l4a l4aVar) {
        bl5 bl5Var;
        long j2;
        rl5[] rl5VarArr = this.L;
        int length = rl5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            rl5 rl5Var = rl5VarArr[i];
            if (rl5Var.R == 2) {
                ok5 ok5Var = rl5Var.d;
                md3 md3Var = ok5Var.g;
                int d = ok5Var.s.d();
                ml5[] ml5VarArr = ok5Var.e;
                if (d < ml5VarArr.length && d != -1) {
                    bl5Var = md3Var.b(ml5VarArr[ok5Var.s.m()].b(), true);
                } else {
                    bl5Var = null;
                }
                if (bl5Var != null) {
                    ks5 ks5Var = bl5Var.r;
                    if (!ks5Var.isEmpty()) {
                        long j3 = bl5Var.h - md3Var.M;
                        long j4 = j - j3;
                        int d2 = hic.d(ks5Var, Long.valueOf(j4), true);
                        long j5 = ((yk5) ks5Var.get(d2)).e;
                        if (bl5Var.c && d2 != ks5Var.size() - 1) {
                            j2 = ((yk5) ks5Var.get(d2 + 1)).e;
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
        rl5[] rl5VarArr;
        for (rl5 rl5Var : this.K) {
            rl5Var.C();
            if (rl5Var.k0 && !rl5Var.U) {
                throw g38.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override
    public final long k(long j) {
        rl5[] rl5VarArr = this.L;
        if (rl5VarArr.length > 0) {
            boolean F = rl5VarArr[0].F(j, false);
            int i = 1;
            while (true) {
                rl5[] rl5VarArr2 = this.L;
                if (i >= rl5VarArr2.length) {
                    break;
                }
                rl5VarArr2[i].F(j, F);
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
        rl5[] rl5VarArr;
        for (rl5 rl5Var : this.L) {
            if (rl5Var.T && !rl5Var.z()) {
                int length = rl5Var.M.length;
                for (int i = 0; i < length; i++) {
                    rl5Var.M[i].k(j, rl5Var.e0[i]);
                }
            }
        }
    }

    @Override
    public final long n() {
        return -9223372036854775807L;
    }

    @Override
    public final void o(ux6 ux6Var, long j) {
        String str;
        id3 id3Var;
        boolean z;
        Map map;
        rl5[] rl5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        ks5 ks5Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        boolean z5;
        List list;
        this.H = ux6Var;
        md3 md3Var = this.b;
        md3Var.e.add(this);
        fl5 fl5Var = md3Var.w;
        fl5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        ks5 c = md3Var.c(0);
        c.getClass();
        ks5 c2 = md3Var.c(2);
        c2.getClass();
        ks5 c3 = md3Var.c(3);
        c3.getClass();
        boolean isEmpty = c.isEmpty();
        this.I = 0;
        ArrayList arrayList3 = new ArrayList();
        id3 id3Var2 = this.a;
        boolean z6 = this.y;
        if (isEmpty) {
            str = "ID3";
            id3Var = id3Var2;
            z = z6;
            map = map3;
        } else {
            er4 er4Var = fl5Var.j;
            List list2 = fl5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                er4 er4Var2 = ((ml5) c.get(i6)).a.a;
                int i7 = er4Var2.B;
                String str2 = er4Var2.l;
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
            ml5[] ml5VarArr = new ml5[i3];
            er4[] er4VarArr = new er4[i3];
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
                    ml5 ml5Var = (ml5) c.get(i11);
                    ml5VarArr[i10] = ml5Var;
                    er4VarArr[i10] = ml5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = er4VarArr[0].l;
            int v = hic.v(2, str3);
            int i12 = 1;
            int v2 = hic.v(1, str3);
            if ((v2 == 1 || (v2 == 0 && c2.isEmpty())) && v <= 1 && v2 + v > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            z = z6;
            rl5 g = g("main", (z7 || v2 <= 0) ? 0 : 0, ml5VarArr, er4VarArr, er4Var, list3, map3, j);
            arrayList3.add(g);
            if (z && z5) {
                ArrayList arrayList4 = new ArrayList();
                if (v > 0) {
                    er4[] er4VarArr2 = new er4[i3];
                    int i13 = 0;
                    while (i13 < i3) {
                        er4 er4Var3 = er4VarArr[i13];
                        er4[] er4VarArr3 = er4VarArr;
                        String w = hic.w(2, er4Var3.l);
                        String d = jk7.d(w);
                        dr4 dr4Var = new dr4();
                        dr4Var.a = er4Var3.a;
                        dr4Var.b = er4Var3.b;
                        dr4Var.c = ks5.q(er4Var3.c);
                        dr4Var.r = jk7.n(er4Var3.s);
                        dr4Var.s = jk7.n(d);
                        dr4Var.k = w;
                        dr4Var.l = er4Var3.m;
                        dr4Var.i = er4Var3.i;
                        dr4Var.j = er4Var3.j;
                        dr4Var.z = er4Var3.A;
                        dr4Var.A = er4Var3.B;
                        dr4Var.a(er4Var3.F);
                        dr4Var.e = er4Var3.e;
                        dr4Var.f = er4Var3.f;
                        dr4Var.K = er4Var3.L;
                        er4VarArr2[i13] = new er4(dr4Var);
                        i13++;
                        er4VarArr = er4VarArr3;
                        map3 = map3;
                    }
                    er4[] er4VarArr4 = er4VarArr;
                    map = map3;
                    arrayList4.add(new r7c("main", er4VarArr2));
                    if (v2 > 0 && (er4Var != null || c2.isEmpty())) {
                        dr4 a = i(er4VarArr4[0], er4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new r7c("main:audio", new er4(a)));
                    }
                    if (list3 != null) {
                        for (int i14 = 0; i14 < list3.size(); i14++) {
                            String j2 = ep9.j(i14, "main:cc:");
                            dr4 a2 = id3Var2.e((er4) list3.get(i14)).a();
                            a2.m = "main";
                            arrayList4.add(new r7c(j2, new er4(a2)));
                        }
                    }
                    id3Var = id3Var2;
                } else {
                    map = map3;
                    id3Var = id3Var2;
                    er4[] er4VarArr5 = new er4[i3];
                    for (int i15 = 0; i15 < i3; i15++) {
                        er4VarArr5[i15] = i(er4VarArr[i15], er4Var, true);
                    }
                    arrayList4.add(new r7c("main", er4VarArr5));
                }
                dr4 dr4Var2 = new dr4();
                str = "ID3";
                dr4Var2.a = str;
                dr4Var2.s = jk7.n("application/id3");
                dr4Var2.m = "main";
                r7c r7cVar = new r7c("main:id3", new er4(dr4Var2));
                arrayList4.add(r7cVar);
                g.D((r7c[]) arrayList4.toArray(new r7c[0]), arrayList4.indexOf(r7cVar));
            } else {
                map = map3;
                str = "ID3";
                id3Var = id3Var2;
            }
        }
        ArrayList arrayList5 = new ArrayList(c2.size());
        ArrayList arrayList6 = new ArrayList(c2.size());
        HashSet hashSet2 = new HashSet();
        int i16 = 0;
        while (i16 < c2.size()) {
            String str4 = ((ml5) c2.get(i16)).a.c;
            str4.getClass();
            if (!hashSet2.add(str4)) {
                arrayList = arrayList5;
                i2 = i16;
                ks5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            } else {
                arrayList5.clear();
                arrayList6.clear();
                boolean z8 = true;
                for (int i17 = 0; i17 < c2.size(); i17++) {
                    if (str4.equals(((ml5) c2.get(i17)).a.c)) {
                        ml5 ml5Var2 = (ml5) c2.get(i17);
                        er4 er4Var4 = ml5Var2.a.a;
                        arrayList5.add(ml5Var2);
                        arrayList6.add(er4Var4);
                        if (hic.v(1, er4Var4.l) == 1) {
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
                ks5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                rl5 g2 = g(concat, 1, (ml5[]) arrayList5.toArray(new ml5[0]), (er4[]) arrayList6.toArray(new er4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(g2);
                if (z && z8) {
                    String concat2 = concat.concat(":id3");
                    dr4 dr4Var3 = new dr4();
                    dr4Var3.a = str;
                    dr4Var3.s = jk7.n("application/id3");
                    dr4Var3.m = concat;
                    g2.D(new r7c[]{new r7c(concat, (er4[]) arrayList2.toArray(new er4[0])), new r7c(concat2, new er4(dr4Var3))}, 1);
                }
            }
            i16 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = ks5Var;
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
            String str6 = ((ml5) c3.get(i18)).a.c;
            str6.getClass();
            if (!hashSet3.add(str6)) {
                i = i18;
            } else {
                arrayList7.clear();
                arrayList8.clear();
                for (int i19 = 0; i19 < c3.size(); i19++) {
                    if (str6.equals(((ml5) c3.get(i19)).a.c)) {
                        ml5 ml5Var3 = (ml5) c3.get(i19);
                        arrayList7.add(ml5Var3);
                        arrayList8.add(ml5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                er4[] er4VarArr6 = (er4[]) arrayList8.toArray(new er4[0]);
                String str7 = hic.a;
                is5 is5Var = ks5.b;
                i = i18;
                rl5 g3 = g(concat3, 3, (ml5[]) arrayList7.toArray(new ml5[0]), er4VarArr6, null, te9.e, map4, j);
                arrayList3.add(g3);
                int length = er4VarArr6.length;
                er4[] er4VarArr7 = new er4[length];
                for (int i20 = 0; i20 < length; i20++) {
                    er4VarArr7[i20] = id3Var.e(er4VarArr6[i20]);
                }
                g3.D(new r7c[]{new r7c(concat3, er4VarArr7)}, new int[0]);
            }
            i18 = i + 1;
        }
        rl5[] rl5VarArr2 = (rl5[]) arrayList3.toArray(new rl5[0]);
        this.K = rl5VarArr2;
        this.I = rl5VarArr2.length;
        int i21 = 0;
        while (true) {
            int i22 = this.M;
            rl5VarArr = this.K;
            if (i21 >= i22) {
                break;
            }
            rl5VarArr[i21].d.m = true;
            i21++;
        }
        for (rl5 rl5Var : rl5VarArr) {
            if (!rl5Var.U) {
                xe6 xe6Var = new xe6();
                xe6Var.a = rl5Var.g0;
                rl5Var.r(new ye6(xe6Var));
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
    public final boolean r(ye6 ye6Var) {
        rl5[] rl5VarArr;
        if (this.J == null) {
            for (rl5 rl5Var : this.K) {
                if (!rl5Var.U) {
                    xe6 xe6Var = new xe6();
                    xe6Var.a = rl5Var.g0;
                    rl5Var.r(new ye6(xe6Var));
                }
            }
            return false;
        }
        return this.N.r(ye6Var);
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
