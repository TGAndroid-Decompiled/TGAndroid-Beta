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
public final class jm5 implements qz6, bn5 {
    public final boolean E;
    public final jo8 F;
    public final wr3 G = new wr3(this, (byte) 10);
    public pz6 H;
    public int I;
    public gac J;
    public in5[] K;
    public in5[] L;
    public int M;
    public jt2 N;
    public final long O;
    public final sd3 a;
    public final wd3 b;
    public final xu9 c;
    public final hbc d;
    public final au3 e;
    public final xt3 f;
    public final egf h;
    public final jq n;
    public final j37 r;
    public final IdentityHashMap s;
    public final dk9 w;
    public final um7 x;
    public final boolean y;

    public jm5(sd3 sd3Var, wd3 wd3Var, xu9 xu9Var, hbc hbcVar, au3 au3Var, xt3 xt3Var, egf egfVar, jq jqVar, j37 j37Var, um7 um7Var, boolean z, int i, jo8 jo8Var) {
        this.a = sd3Var;
        this.b = wd3Var;
        this.c = xu9Var;
        this.d = hbcVar;
        this.e = au3Var;
        this.f = xt3Var;
        this.h = egfVar;
        this.n = jqVar;
        this.r = j37Var;
        this.x = um7Var;
        this.y = z;
        this.E = i;
        this.F = jo8Var;
        um7Var.getClass();
        au5 au5Var = cu5.b;
        mh9 mh9Var = mh9.e;
        this.N = new jt2(mh9Var, mh9Var);
        this.s = new IdentityHashMap();
        this.w = new dk9((byte) 15);
        this.K = new in5[0];
        this.L = new in5[0];
        this.O = Long.MIN_VALUE;
    }

    public static ur4 h(ur4 ur4Var, ur4 ur4Var2, boolean z) {
        xl7 xl7Var;
        int i;
        String str;
        String str2;
        cu5 cu5Var;
        int i2;
        int i3;
        String str3;
        int i4;
        au5 au5Var = cu5.b;
        mh9 mh9Var = mh9.e;
        int i5 = -1;
        if (ur4Var2 != null) {
            str2 = ur4Var2.l;
            xl7Var = ur4Var2.m;
            i2 = ur4Var2.N;
            i = ur4Var2.e;
            i3 = ur4Var2.f;
            str = ur4Var2.d;
            str3 = ur4Var2.b;
            cu5Var = ur4Var2.c;
        } else {
            String w = wkc.w(1, ur4Var.l);
            xl7Var = ur4Var.m;
            if (z) {
                i2 = ur4Var.N;
                i = ur4Var.e;
                i3 = ur4Var.f;
                str = ur4Var.d;
                str3 = ur4Var.b;
                str2 = w;
                cu5Var = ur4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = w;
                cu5Var = mh9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = gm7.d(str2);
        if (z) {
            int i6 = ur4Var.i;
            i5 = ur4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        tr4 tr4Var = new tr4();
        tr4Var.a = ur4Var.a;
        tr4Var.b = str3;
        tr4Var.c = cu5.q(cu5Var);
        tr4Var.r = gm7.n(ur4Var.s);
        tr4Var.s = gm7.n(d);
        tr4Var.k = str2;
        tr4Var.l = xl7Var;
        tr4Var.i = i4;
        tr4Var.j = i5;
        tr4Var.M = i2;
        tr4Var.e = i;
        tr4Var.f = i3;
        tr4Var.d = str;
        return new ur4(tr4Var);
    }

    @Override
    public final void a() {
        in5[] in5VarArr;
        cu5 cu5Var;
        long j;
        for (in5 in5Var : this.K) {
            j37 j37Var = in5Var.s;
            gm5 gm5Var = in5Var.d;
            ArrayList arrayList = in5Var.E;
            if (!arrayList.isEmpty()) {
                im5 im5Var = (im5) nze.b(arrayList);
                int c = gm5Var.c(im5Var);
                int i = im5Var.F;
                boolean z = true;
                if (c == 1) {
                    if (!im5Var.h()) {
                        if (i == -1) {
                            z = false;
                        }
                        p5f.p(z);
                        sm5 b = gm5Var.g.b(im5Var.y, false);
                        b.getClass();
                        cu5 cu5Var2 = b.r;
                        int i2 = (int) (im5Var.s - b.k);
                        if (i2 < 0) {
                            j = 0;
                        } else {
                            if (i2 < cu5Var2.size()) {
                                cu5Var = ((pm5) cu5Var2.get(i2)).y;
                            } else {
                                cu5Var = b.s;
                            }
                            j = ((nm5) cu5Var.get(i)).c;
                        }
                        im5Var.b0 = j;
                    }
                } else if (c == 0) {
                    in5Var.I.post(new ui5(in5Var, im5Var, (byte) 6));
                } else if (c == 2 && !in5Var.k0 && j37Var.c0()) {
                    j37Var.u();
                }
            }
        }
        this.H.o(this);
    }

    @Override
    public final boolean b(Uri uri, qd qdVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        dn5 dn5Var;
        cg6 cg6Var;
        int u;
        boolean z4;
        dn5 dn5Var2;
        in5[] in5VarArr = this.K;
        int length = in5VarArr.length;
        int i2 = 0;
        boolean z5 = false;
        while (i2 < length) {
            in5 in5Var = in5VarArr[i2];
            gm5 gm5Var = in5Var.d;
            dn5[] dn5VarArr = gm5Var.e;
            HashMap hashMap = gm5Var.g.d;
            int length2 = dn5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                dn5 dn5Var3 = dn5VarArr[i3];
                vd3 vd3Var = (vd3) hashMap.get(uri);
                if (vd3Var != null) {
                    dn5Var = vd3Var.a;
                } else {
                    dn5Var = null;
                }
                if (dn5Var3.equals(dn5Var)) {
                    if (!z) {
                        bg6 a = gm5Var.a(uri);
                        in5Var.r.getClass();
                        cg6Var = egf.t3(a, qdVar);
                    } else {
                        cg6Var = null;
                    }
                    gm5Var.p = uri;
                    if (cg6Var != null) {
                        byte b = cg6Var.a;
                        hm5 hm5Var = gm5Var.h;
                        if (hm5Var == null || !hm5Var.k) {
                            hm5Var = null;
                        }
                        i = i2;
                        boolean z6 = false;
                        long j = cg6Var.b;
                        if (b != 1) {
                            if (b == 2) {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < dn5VarArr.length) {
                                        dn5 dn5Var4 = dn5VarArr[i4];
                                        z2 = z6;
                                        vd3 vd3Var2 = (vd3) hashMap.get(uri);
                                        if (vd3Var2 != null) {
                                            dn5Var2 = vd3Var2.a;
                                        } else {
                                            dn5Var2 = null;
                                        }
                                        if (dn5Var4.equals(dn5Var2)) {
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
                                if (i4 != -1 && (u = gm5Var.s.u(i4)) != -1 && gm5Var.s.p(u, j)) {
                                    vd3 vd3Var3 = (vd3) hashMap.get(uri);
                                    if (vd3Var3 != null) {
                                        z4 = vd3Var3.a(j, uri, null);
                                    } else {
                                        z4 = z2;
                                    }
                                    if (z4) {
                                        z3 = true;
                                    }
                                }
                            } else {
                                bqb.d(op9.k(b, "Invalid fallback selection type: "));
                                return false;
                            }
                        } else {
                            z2 = false;
                            if (hm5Var != null) {
                                gm5Var.s.f();
                                z3 = hm5Var.a(j);
                            } else {
                                vd3 vd3Var4 = (vd3) hashMap.get(uri);
                                if (vd3Var4 != null) {
                                    z3 = vd3Var4.a(j, uri, null);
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
        this.H.o(this);
        return z5;
    }

    @Override
    public final long c(defpackage.n94[] r41, boolean[] r42, defpackage.x0a[] r43, boolean[] r44, long r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jm5.c(n94[], boolean[], x0a[], boolean[], long):long");
    }

    @Override
    public final boolean e() {
        return this.N.e();
    }

    public final defpackage.in5 f(java.lang.String r18, int r19, defpackage.dn5[] r20, defpackage.ur4[] r21, defpackage.ur4 r22, java.util.List r23, java.util.Map r24, long r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jm5.f(java.lang.String, int, dn5[], ur4[], ur4, java.util.List, java.util.Map, long):in5");
    }

    @Override
    public final long g() {
        return this.N.g();
    }

    @Override
    public final long i(long j, x6a x6aVar) {
        sm5 sm5Var;
        long j2;
        in5[] in5VarArr = this.L;
        int length = in5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            in5 in5Var = in5VarArr[i];
            if (in5Var.R == 2) {
                gm5 gm5Var = in5Var.d;
                wd3 wd3Var = gm5Var.g;
                int d = gm5Var.s.d();
                dn5[] dn5VarArr = gm5Var.e;
                if (d < dn5VarArr.length && d != -1) {
                    sm5Var = wd3Var.b(dn5VarArr[gm5Var.s.m()].b(), true);
                } else {
                    sm5Var = null;
                }
                if (sm5Var != null) {
                    cu5 cu5Var = sm5Var.r;
                    if (!cu5Var.isEmpty()) {
                        long j3 = sm5Var.h - wd3Var.M;
                        long j4 = j - j3;
                        int d2 = wkc.d(cu5Var, Long.valueOf(j4), true);
                        long j5 = ((pm5) cu5Var.get(d2)).e;
                        if (sm5Var.c && d2 != cu5Var.size() - 1) {
                            j2 = ((pm5) cu5Var.get(d2 + 1)).e;
                        } else {
                            j2 = j5;
                        }
                        return x6aVar.a(j4, j5, j2) + j3;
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
        in5[] in5VarArr;
        for (in5 in5Var : this.K) {
            in5Var.C();
            if (in5Var.k0 && !in5Var.U) {
                throw c68.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override
    public final long l(long j) {
        in5[] in5VarArr = this.L;
        if (in5VarArr.length > 0) {
            boolean F = in5VarArr[0].F(j, false);
            int i = 1;
            while (true) {
                in5[] in5VarArr2 = this.L;
                if (i >= in5VarArr2.length) {
                    break;
                }
                in5VarArr2[i].F(j, F);
                i++;
            }
            if (F) {
                ((SparseArray) this.w.b).clear();
            }
        }
        return j;
    }

    @Override
    public final void m(long j) {
        in5[] in5VarArr;
        for (in5 in5Var : this.L) {
            if (in5Var.T && !in5Var.z()) {
                int length = in5Var.M.length;
                for (int i = 0; i < length; i++) {
                    in5Var.M[i].k(j, in5Var.e0[i]);
                }
            }
        }
    }

    @Override
    public final long p() {
        return -9223372036854775807L;
    }

    @Override
    public final void q(pz6 pz6Var, long j) {
        String str;
        sd3 sd3Var;
        boolean z;
        Map map;
        in5[] in5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        cu5 cu5Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        boolean z5;
        List list;
        this.H = pz6Var;
        wd3 wd3Var = this.b;
        wd3Var.e.add(this);
        wm5 wm5Var = wd3Var.w;
        wm5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        cu5 c = wd3Var.c(0);
        c.getClass();
        cu5 c2 = wd3Var.c(2);
        c2.getClass();
        cu5 c3 = wd3Var.c(3);
        c3.getClass();
        boolean isEmpty = c.isEmpty();
        this.I = 0;
        ArrayList arrayList3 = new ArrayList();
        sd3 sd3Var2 = this.a;
        boolean z6 = this.y;
        if (isEmpty) {
            str = "ID3";
            sd3Var = sd3Var2;
            z = z6;
            map = map3;
        } else {
            ur4 ur4Var = wm5Var.j;
            List list2 = wm5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                ur4 ur4Var2 = ((dn5) c.get(i6)).a.a;
                int i7 = ur4Var2.B;
                String str2 = ur4Var2.l;
                if (i7 <= 0 && wkc.w(2, str2) == null) {
                    if (wkc.w(1, str2) != null) {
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
            dn5[] dn5VarArr = new dn5[i3];
            ur4[] ur4VarArr = new ur4[i3];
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
                    dn5 dn5Var = (dn5) c.get(i11);
                    dn5VarArr[i10] = dn5Var;
                    ur4VarArr[i10] = dn5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = ur4VarArr[0].l;
            int v = wkc.v(2, str3);
            int i12 = 1;
            int v2 = wkc.v(1, str3);
            if ((v2 == 1 || (v2 == 0 && c2.isEmpty())) && v <= 1 && v2 + v > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            z = z6;
            in5 f = f("main", (z7 || v2 <= 0) ? 0 : 0, dn5VarArr, ur4VarArr, ur4Var, list3, map3, j);
            arrayList3.add(f);
            if (z && z5) {
                ArrayList arrayList4 = new ArrayList();
                if (v > 0) {
                    ur4[] ur4VarArr2 = new ur4[i3];
                    int i13 = 0;
                    while (i13 < i3) {
                        ur4 ur4Var3 = ur4VarArr[i13];
                        ur4[] ur4VarArr3 = ur4VarArr;
                        String w = wkc.w(2, ur4Var3.l);
                        String d = gm7.d(w);
                        tr4 tr4Var = new tr4();
                        tr4Var.a = ur4Var3.a;
                        tr4Var.b = ur4Var3.b;
                        tr4Var.c = cu5.q(ur4Var3.c);
                        tr4Var.r = gm7.n(ur4Var3.s);
                        tr4Var.s = gm7.n(d);
                        tr4Var.k = w;
                        tr4Var.l = ur4Var3.m;
                        tr4Var.i = ur4Var3.i;
                        tr4Var.j = ur4Var3.j;
                        tr4Var.z = ur4Var3.A;
                        tr4Var.A = ur4Var3.B;
                        tr4Var.a(ur4Var3.F);
                        tr4Var.e = ur4Var3.e;
                        tr4Var.f = ur4Var3.f;
                        tr4Var.K = ur4Var3.L;
                        ur4VarArr2[i13] = new ur4(tr4Var);
                        i13++;
                        ur4VarArr = ur4VarArr3;
                        map3 = map3;
                    }
                    ur4[] ur4VarArr4 = ur4VarArr;
                    map = map3;
                    arrayList4.add(new fac("main", ur4VarArr2));
                    if (v2 > 0 && (ur4Var != null || c2.isEmpty())) {
                        tr4 a = h(ur4VarArr4[0], ur4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new fac("main:audio", new ur4(a)));
                    }
                    if (list3 != null) {
                        for (int i14 = 0; i14 < list3.size(); i14++) {
                            String k = op9.k(i14, "main:cc:");
                            tr4 a2 = sd3Var2.e((ur4) list3.get(i14)).a();
                            a2.m = "main";
                            arrayList4.add(new fac(k, new ur4(a2)));
                        }
                    }
                    sd3Var = sd3Var2;
                } else {
                    map = map3;
                    sd3Var = sd3Var2;
                    ur4[] ur4VarArr5 = new ur4[i3];
                    for (int i15 = 0; i15 < i3; i15++) {
                        ur4VarArr5[i15] = h(ur4VarArr[i15], ur4Var, true);
                    }
                    arrayList4.add(new fac("main", ur4VarArr5));
                }
                tr4 tr4Var2 = new tr4();
                str = "ID3";
                tr4Var2.a = str;
                tr4Var2.s = gm7.n("application/id3");
                tr4Var2.m = "main";
                fac facVar = new fac("main:id3", new ur4(tr4Var2));
                arrayList4.add(facVar);
                f.D((fac[]) arrayList4.toArray(new fac[0]), arrayList4.indexOf(facVar));
            } else {
                map = map3;
                str = "ID3";
                sd3Var = sd3Var2;
            }
        }
        ArrayList arrayList5 = new ArrayList(c2.size());
        ArrayList arrayList6 = new ArrayList(c2.size());
        HashSet hashSet2 = new HashSet();
        int i16 = 0;
        while (i16 < c2.size()) {
            String str4 = ((dn5) c2.get(i16)).a.c;
            str4.getClass();
            if (!hashSet2.add(str4)) {
                arrayList = arrayList5;
                i2 = i16;
                cu5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            } else {
                arrayList5.clear();
                arrayList6.clear();
                boolean z8 = true;
                for (int i17 = 0; i17 < c2.size(); i17++) {
                    if (str4.equals(((dn5) c2.get(i17)).a.c)) {
                        dn5 dn5Var2 = (dn5) c2.get(i17);
                        ur4 ur4Var4 = dn5Var2.a.a;
                        arrayList5.add(dn5Var2);
                        arrayList6.add(ur4Var4);
                        if (wkc.v(1, ur4Var4.l) == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z8 &= z2;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = wkc.a;
                arrayList = arrayList5;
                i2 = i16;
                cu5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                in5 f2 = f(concat, 1, (dn5[]) arrayList5.toArray(new dn5[0]), (ur4[]) arrayList6.toArray(new ur4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(f2);
                if (z && z8) {
                    String concat2 = concat.concat(":id3");
                    tr4 tr4Var3 = new tr4();
                    tr4Var3.a = str;
                    tr4Var3.s = gm7.n("application/id3");
                    tr4Var3.m = concat;
                    f2.D(new fac[]{new fac(concat, (ur4[]) arrayList2.toArray(new ur4[0])), new fac(concat2, new ur4(tr4Var3))}, 1);
                }
            }
            i16 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = cu5Var;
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
            String str6 = ((dn5) c3.get(i18)).a.c;
            str6.getClass();
            if (!hashSet3.add(str6)) {
                i = i18;
            } else {
                arrayList7.clear();
                arrayList8.clear();
                for (int i19 = 0; i19 < c3.size(); i19++) {
                    if (str6.equals(((dn5) c3.get(i19)).a.c)) {
                        dn5 dn5Var3 = (dn5) c3.get(i19);
                        arrayList7.add(dn5Var3);
                        arrayList8.add(dn5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                ur4[] ur4VarArr6 = (ur4[]) arrayList8.toArray(new ur4[0]);
                String str7 = wkc.a;
                au5 au5Var = cu5.b;
                i = i18;
                in5 f3 = f(concat3, 3, (dn5[]) arrayList7.toArray(new dn5[0]), ur4VarArr6, null, mh9.e, map4, j);
                arrayList3.add(f3);
                int length = ur4VarArr6.length;
                ur4[] ur4VarArr7 = new ur4[length];
                for (int i20 = 0; i20 < length; i20++) {
                    ur4VarArr7[i20] = sd3Var.e(ur4VarArr6[i20]);
                }
                f3.D(new fac[]{new fac(concat3, ur4VarArr7)}, new int[0]);
            }
            i18 = i + 1;
        }
        in5[] in5VarArr2 = (in5[]) arrayList3.toArray(new in5[0]);
        this.K = in5VarArr2;
        this.I = in5VarArr2.length;
        int i21 = 0;
        while (true) {
            int i22 = this.M;
            in5VarArr = this.K;
            if (i21 >= i22) {
                break;
            }
            in5VarArr[i21].d.m = true;
            i21++;
        }
        for (in5 in5Var : in5VarArr) {
            if (!in5Var.U) {
                rg6 rg6Var = new rg6();
                rg6Var.a = in5Var.g0;
                in5Var.s(new sg6(rg6Var));
            }
        }
        this.L = this.K;
    }

    @Override
    public final gac r() {
        gac gacVar = this.J;
        gacVar.getClass();
        return gacVar;
    }

    @Override
    public final boolean s(sg6 sg6Var) {
        in5[] in5VarArr;
        if (this.J == null) {
            for (in5 in5Var : this.K) {
                if (!in5Var.U) {
                    rg6 rg6Var = new rg6();
                    rg6Var.a = in5Var.g0;
                    in5Var.s(new sg6(rg6Var));
                }
            }
            return false;
        }
        return this.N.s(sg6Var);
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
