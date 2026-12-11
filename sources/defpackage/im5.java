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
public final class im5 implements ez6, an5 {
    public final boolean E;
    public final zn8 F;
    public final dd3 G = new dd3(this, (byte) 13);
    public dz6 H;
    public int I;
    public aac J;
    public hn5[] K;
    public hn5[] L;
    public int M;
    public it2 N;
    public final long O;
    public final qd3 a;
    public final ud3 b;
    public final a55 c;
    public final bbc d;
    public final yt3 e;
    public final vt3 f;
    public final wff h;
    public final jq n;
    public final x27 r;
    public final IdentityHashMap s;
    public final uj9 w;
    public final hm7 x;
    public final boolean y;

    public im5(qd3 qd3Var, ud3 ud3Var, a55 a55Var, bbc bbcVar, yt3 yt3Var, vt3 vt3Var, wff wffVar, jq jqVar, x27 x27Var, hm7 hm7Var, boolean z, int i, zn8 zn8Var) {
        this.a = qd3Var;
        this.b = ud3Var;
        this.c = a55Var;
        this.d = bbcVar;
        this.e = yt3Var;
        this.f = vt3Var;
        this.h = wffVar;
        this.n = jqVar;
        this.r = x27Var;
        this.x = hm7Var;
        this.y = z;
        this.E = i;
        this.F = zn8Var;
        hm7Var.getClass();
        zt5 zt5Var = bu5.b;
        dh9 dh9Var = dh9.e;
        this.N = new it2(dh9Var, dh9Var);
        this.s = new IdentityHashMap();
        this.w = new uj9();
        this.K = new hn5[0];
        this.L = new hn5[0];
        this.O = Long.MIN_VALUE;
    }

    public static sr4 h(sr4 sr4Var, sr4 sr4Var2, boolean z) {
        kl7 kl7Var;
        int i;
        String str;
        String str2;
        bu5 bu5Var;
        int i2;
        int i3;
        String str3;
        int i4;
        zt5 zt5Var = bu5.b;
        dh9 dh9Var = dh9.e;
        int i5 = -1;
        if (sr4Var2 != null) {
            str2 = sr4Var2.l;
            kl7Var = sr4Var2.m;
            i2 = sr4Var2.N;
            i = sr4Var2.e;
            i3 = sr4Var2.f;
            str = sr4Var2.d;
            str3 = sr4Var2.b;
            bu5Var = sr4Var2.c;
        } else {
            String w = nkc.w(1, sr4Var.l);
            kl7Var = sr4Var.m;
            if (z) {
                i2 = sr4Var.N;
                i = sr4Var.e;
                i3 = sr4Var.f;
                str = sr4Var.d;
                str3 = sr4Var.b;
                str2 = w;
                bu5Var = sr4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = w;
                bu5Var = dh9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = tl7.d(str2);
        if (z) {
            int i6 = sr4Var.i;
            i5 = sr4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        rr4 rr4Var = new rr4();
        rr4Var.a = sr4Var.a;
        rr4Var.b = str3;
        rr4Var.c = bu5.q(bu5Var);
        rr4Var.r = tl7.n(sr4Var.s);
        rr4Var.s = tl7.n(d);
        rr4Var.k = str2;
        rr4Var.l = kl7Var;
        rr4Var.i = i4;
        rr4Var.j = i5;
        rr4Var.M = i2;
        rr4Var.e = i;
        rr4Var.f = i3;
        rr4Var.d = str;
        return new sr4(rr4Var);
    }

    @Override
    public final void a() {
        hn5[] hn5VarArr;
        bu5 bu5Var;
        long j;
        for (hn5 hn5Var : this.K) {
            x27 x27Var = hn5Var.s;
            fm5 fm5Var = hn5Var.d;
            ArrayList arrayList = hn5Var.E;
            if (!arrayList.isEmpty()) {
                hm5 hm5Var = (hm5) eze.b(arrayList);
                int c = fm5Var.c(hm5Var);
                int i = hm5Var.F;
                boolean z = true;
                if (c == 1) {
                    if (!hm5Var.h()) {
                        if (i == -1) {
                            z = false;
                        }
                        g5f.p(z);
                        rm5 b = fm5Var.g.b(hm5Var.y, false);
                        b.getClass();
                        bu5 bu5Var2 = b.r;
                        int i2 = (int) (hm5Var.s - b.k);
                        if (i2 < 0) {
                            j = 0;
                        } else {
                            if (i2 < bu5Var2.size()) {
                                bu5Var = ((om5) bu5Var2.get(i2)).y;
                            } else {
                                bu5Var = b.s;
                            }
                            j = ((mm5) bu5Var.get(i)).c;
                        }
                        hm5Var.b0 = j;
                    }
                } else if (c == 0) {
                    hn5Var.I.post(new ti5(hn5Var, hm5Var, (byte) 6));
                } else if (c == 2 && !hn5Var.k0 && x27Var.Y()) {
                    x27Var.v();
                }
            }
        }
        this.H.f(this);
    }

    @Override
    public final boolean b(Uri uri, pd pdVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        cn5 cn5Var;
        bg6 bg6Var;
        int u;
        boolean z4;
        cn5 cn5Var2;
        hn5[] hn5VarArr = this.K;
        int length = hn5VarArr.length;
        int i2 = 0;
        boolean z5 = false;
        while (i2 < length) {
            hn5 hn5Var = hn5VarArr[i2];
            fm5 fm5Var = hn5Var.d;
            cn5[] cn5VarArr = fm5Var.e;
            HashMap hashMap = fm5Var.g.d;
            int length2 = cn5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                cn5 cn5Var3 = cn5VarArr[i3];
                td3 td3Var = (td3) hashMap.get(uri);
                if (td3Var != null) {
                    cn5Var = td3Var.a;
                } else {
                    cn5Var = null;
                }
                if (cn5Var3.equals(cn5Var)) {
                    if (!z) {
                        ag6 a = fm5Var.a(uri);
                        hn5Var.r.getClass();
                        bg6Var = wff.u3(a, pdVar);
                    } else {
                        bg6Var = null;
                    }
                    fm5Var.p = uri;
                    if (bg6Var != null) {
                        byte b = bg6Var.a;
                        gm5 gm5Var = fm5Var.h;
                        if (gm5Var == null || !gm5Var.k) {
                            gm5Var = null;
                        }
                        i = i2;
                        boolean z6 = false;
                        long j = bg6Var.b;
                        if (b != 1) {
                            if (b == 2) {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < cn5VarArr.length) {
                                        cn5 cn5Var4 = cn5VarArr[i4];
                                        z2 = z6;
                                        td3 td3Var2 = (td3) hashMap.get(uri);
                                        if (td3Var2 != null) {
                                            cn5Var2 = td3Var2.a;
                                        } else {
                                            cn5Var2 = null;
                                        }
                                        if (cn5Var4.equals(cn5Var2)) {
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
                                if (i4 != -1 && (u = fm5Var.s.u(i4)) != -1 && fm5Var.s.p(u, j)) {
                                    td3 td3Var3 = (td3) hashMap.get(uri);
                                    if (td3Var3 != null) {
                                        z4 = td3Var3.a(j, uri, null);
                                    } else {
                                        z4 = z2;
                                    }
                                    if (z4) {
                                        z3 = true;
                                    }
                                }
                            } else {
                                xpb.d(gp9.k(b, "Invalid fallback selection type: "));
                                return false;
                            }
                        } else {
                            z2 = false;
                            if (gm5Var != null) {
                                fm5Var.s.f();
                                z3 = gm5Var.a(j);
                            } else {
                                td3 td3Var4 = (td3) hashMap.get(uri);
                                if (td3Var4 != null) {
                                    z3 = td3Var4.a(j, uri, null);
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
        this.H.f(this);
        return z5;
    }

    @Override
    public final long c(defpackage.m94[] r41, boolean[] r42, defpackage.o0a[] r43, boolean[] r44, long r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.im5.c(m94[], boolean[], o0a[], boolean[], long):long");
    }

    @Override
    public final long e() {
        return this.N.e();
    }

    public final defpackage.hn5 f(java.lang.String r18, int r19, defpackage.cn5[] r20, defpackage.sr4[] r21, defpackage.sr4 r22, java.util.List r23, java.util.Map r24, long r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.im5.f(java.lang.String, int, cn5[], sr4[], sr4, java.util.List, java.util.Map, long):hn5");
    }

    @Override
    public final boolean g() {
        return this.N.g();
    }

    @Override
    public final long i(long j, r6a r6aVar) {
        rm5 rm5Var;
        long j2;
        hn5[] hn5VarArr = this.L;
        int length = hn5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            hn5 hn5Var = hn5VarArr[i];
            if (hn5Var.R == 2) {
                fm5 fm5Var = hn5Var.d;
                ud3 ud3Var = fm5Var.g;
                int d = fm5Var.s.d();
                cn5[] cn5VarArr = fm5Var.e;
                if (d < cn5VarArr.length && d != -1) {
                    rm5Var = ud3Var.b(cn5VarArr[fm5Var.s.m()].b(), true);
                } else {
                    rm5Var = null;
                }
                if (rm5Var != null) {
                    bu5 bu5Var = rm5Var.r;
                    if (!bu5Var.isEmpty()) {
                        long j3 = rm5Var.h - ud3Var.M;
                        long j4 = j - j3;
                        int d2 = nkc.d(bu5Var, Long.valueOf(j4), true);
                        long j5 = ((om5) bu5Var.get(d2)).e;
                        if (rm5Var.c && d2 != bu5Var.size() - 1) {
                            j2 = ((om5) bu5Var.get(d2 + 1)).e;
                        } else {
                            j2 = j5;
                        }
                        return r6aVar.a(j4, j5, j2) + j3;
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
        hn5[] hn5VarArr;
        for (hn5 hn5Var : this.K) {
            hn5Var.C();
            if (hn5Var.k0 && !hn5Var.U) {
                throw r58.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override
    public final long l(long j) {
        hn5[] hn5VarArr = this.L;
        if (hn5VarArr.length > 0) {
            boolean F = hn5VarArr[0].F(j, false);
            int i = 1;
            while (true) {
                hn5[] hn5VarArr2 = this.L;
                if (i >= hn5VarArr2.length) {
                    break;
                }
                hn5VarArr2[i].F(j, F);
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
        hn5[] hn5VarArr;
        for (hn5 hn5Var : this.L) {
            if (hn5Var.T && !hn5Var.z()) {
                int length = hn5Var.M.length;
                for (int i = 0; i < length; i++) {
                    hn5Var.M[i].k(j, hn5Var.e0[i]);
                }
            }
        }
    }

    @Override
    public final long o() {
        return -9223372036854775807L;
    }

    @Override
    public final void p(dz6 dz6Var, long j) {
        String str;
        qd3 qd3Var;
        boolean z;
        Map map;
        hn5[] hn5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        bu5 bu5Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        boolean z5;
        List list;
        this.H = dz6Var;
        ud3 ud3Var = this.b;
        ud3Var.e.add(this);
        vm5 vm5Var = ud3Var.w;
        vm5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        bu5 c = ud3Var.c(0);
        c.getClass();
        bu5 c2 = ud3Var.c(2);
        c2.getClass();
        bu5 c3 = ud3Var.c(3);
        c3.getClass();
        boolean isEmpty = c.isEmpty();
        this.I = 0;
        ArrayList arrayList3 = new ArrayList();
        qd3 qd3Var2 = this.a;
        boolean z6 = this.y;
        if (isEmpty) {
            str = "ID3";
            qd3Var = qd3Var2;
            z = z6;
            map = map3;
        } else {
            sr4 sr4Var = vm5Var.j;
            List list2 = vm5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                sr4 sr4Var2 = ((cn5) c.get(i6)).a.a;
                int i7 = sr4Var2.B;
                String str2 = sr4Var2.l;
                if (i7 <= 0 && nkc.w(2, str2) == null) {
                    if (nkc.w(1, str2) != null) {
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
            cn5[] cn5VarArr = new cn5[i3];
            sr4[] sr4VarArr = new sr4[i3];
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
                    cn5 cn5Var = (cn5) c.get(i11);
                    cn5VarArr[i10] = cn5Var;
                    sr4VarArr[i10] = cn5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = sr4VarArr[0].l;
            int v = nkc.v(2, str3);
            int i12 = 1;
            int v2 = nkc.v(1, str3);
            if ((v2 == 1 || (v2 == 0 && c2.isEmpty())) && v <= 1 && v2 + v > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            z = z6;
            hn5 f = f("main", (z7 || v2 <= 0) ? 0 : 0, cn5VarArr, sr4VarArr, sr4Var, list3, map3, j);
            arrayList3.add(f);
            if (z && z5) {
                ArrayList arrayList4 = new ArrayList();
                if (v > 0) {
                    sr4[] sr4VarArr2 = new sr4[i3];
                    int i13 = 0;
                    while (i13 < i3) {
                        sr4 sr4Var3 = sr4VarArr[i13];
                        sr4[] sr4VarArr3 = sr4VarArr;
                        String w = nkc.w(2, sr4Var3.l);
                        String d = tl7.d(w);
                        rr4 rr4Var = new rr4();
                        rr4Var.a = sr4Var3.a;
                        rr4Var.b = sr4Var3.b;
                        rr4Var.c = bu5.q(sr4Var3.c);
                        rr4Var.r = tl7.n(sr4Var3.s);
                        rr4Var.s = tl7.n(d);
                        rr4Var.k = w;
                        rr4Var.l = sr4Var3.m;
                        rr4Var.i = sr4Var3.i;
                        rr4Var.j = sr4Var3.j;
                        rr4Var.z = sr4Var3.A;
                        rr4Var.A = sr4Var3.B;
                        rr4Var.a(sr4Var3.F);
                        rr4Var.e = sr4Var3.e;
                        rr4Var.f = sr4Var3.f;
                        rr4Var.K = sr4Var3.L;
                        sr4VarArr2[i13] = new sr4(rr4Var);
                        i13++;
                        sr4VarArr = sr4VarArr3;
                        map3 = map3;
                    }
                    sr4[] sr4VarArr4 = sr4VarArr;
                    map = map3;
                    arrayList4.add(new z9c("main", sr4VarArr2));
                    if (v2 > 0 && (sr4Var != null || c2.isEmpty())) {
                        rr4 a = h(sr4VarArr4[0], sr4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new z9c("main:audio", new sr4(a)));
                    }
                    if (list3 != null) {
                        for (int i14 = 0; i14 < list3.size(); i14++) {
                            String k = gp9.k(i14, "main:cc:");
                            rr4 a2 = qd3Var2.e((sr4) list3.get(i14)).a();
                            a2.m = "main";
                            arrayList4.add(new z9c(k, new sr4(a2)));
                        }
                    }
                    qd3Var = qd3Var2;
                } else {
                    map = map3;
                    qd3Var = qd3Var2;
                    sr4[] sr4VarArr5 = new sr4[i3];
                    for (int i15 = 0; i15 < i3; i15++) {
                        sr4VarArr5[i15] = h(sr4VarArr[i15], sr4Var, true);
                    }
                    arrayList4.add(new z9c("main", sr4VarArr5));
                }
                rr4 rr4Var2 = new rr4();
                str = "ID3";
                rr4Var2.a = str;
                rr4Var2.s = tl7.n("application/id3");
                rr4Var2.m = "main";
                z9c z9cVar = new z9c("main:id3", new sr4(rr4Var2));
                arrayList4.add(z9cVar);
                f.D((z9c[]) arrayList4.toArray(new z9c[0]), arrayList4.indexOf(z9cVar));
            } else {
                map = map3;
                str = "ID3";
                qd3Var = qd3Var2;
            }
        }
        ArrayList arrayList5 = new ArrayList(c2.size());
        ArrayList arrayList6 = new ArrayList(c2.size());
        HashSet hashSet2 = new HashSet();
        int i16 = 0;
        while (i16 < c2.size()) {
            String str4 = ((cn5) c2.get(i16)).a.c;
            str4.getClass();
            if (!hashSet2.add(str4)) {
                arrayList = arrayList5;
                i2 = i16;
                bu5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            } else {
                arrayList5.clear();
                arrayList6.clear();
                boolean z8 = true;
                for (int i17 = 0; i17 < c2.size(); i17++) {
                    if (str4.equals(((cn5) c2.get(i17)).a.c)) {
                        cn5 cn5Var2 = (cn5) c2.get(i17);
                        sr4 sr4Var4 = cn5Var2.a.a;
                        arrayList5.add(cn5Var2);
                        arrayList6.add(sr4Var4);
                        if (nkc.v(1, sr4Var4.l) == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z8 &= z2;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = nkc.a;
                arrayList = arrayList5;
                i2 = i16;
                bu5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                hn5 f2 = f(concat, 1, (cn5[]) arrayList5.toArray(new cn5[0]), (sr4[]) arrayList6.toArray(new sr4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(f2);
                if (z && z8) {
                    String concat2 = concat.concat(":id3");
                    rr4 rr4Var3 = new rr4();
                    rr4Var3.a = str;
                    rr4Var3.s = tl7.n("application/id3");
                    rr4Var3.m = concat;
                    f2.D(new z9c[]{new z9c(concat, (sr4[]) arrayList2.toArray(new sr4[0])), new z9c(concat2, new sr4(rr4Var3))}, 1);
                }
            }
            i16 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = bu5Var;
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
            String str6 = ((cn5) c3.get(i18)).a.c;
            str6.getClass();
            if (!hashSet3.add(str6)) {
                i = i18;
            } else {
                arrayList7.clear();
                arrayList8.clear();
                for (int i19 = 0; i19 < c3.size(); i19++) {
                    if (str6.equals(((cn5) c3.get(i19)).a.c)) {
                        cn5 cn5Var3 = (cn5) c3.get(i19);
                        arrayList7.add(cn5Var3);
                        arrayList8.add(cn5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                sr4[] sr4VarArr6 = (sr4[]) arrayList8.toArray(new sr4[0]);
                String str7 = nkc.a;
                zt5 zt5Var = bu5.b;
                i = i18;
                hn5 f3 = f(concat3, 3, (cn5[]) arrayList7.toArray(new cn5[0]), sr4VarArr6, null, dh9.e, map4, j);
                arrayList3.add(f3);
                int length = sr4VarArr6.length;
                sr4[] sr4VarArr7 = new sr4[length];
                for (int i20 = 0; i20 < length; i20++) {
                    sr4VarArr7[i20] = qd3Var.e(sr4VarArr6[i20]);
                }
                f3.D(new z9c[]{new z9c(concat3, sr4VarArr7)}, new int[0]);
            }
            i18 = i + 1;
        }
        hn5[] hn5VarArr2 = (hn5[]) arrayList3.toArray(new hn5[0]);
        this.K = hn5VarArr2;
        this.I = hn5VarArr2.length;
        int i21 = 0;
        while (true) {
            int i22 = this.M;
            hn5VarArr = this.K;
            if (i21 >= i22) {
                break;
            }
            hn5VarArr[i21].d.m = true;
            i21++;
        }
        for (hn5 hn5Var : hn5VarArr) {
            if (!hn5Var.U) {
                qg6 qg6Var = new qg6();
                qg6Var.a = hn5Var.g0;
                hn5Var.s(new rg6(qg6Var));
            }
        }
        this.L = this.K;
    }

    @Override
    public final aac q() {
        aac aacVar = this.J;
        aacVar.getClass();
        return aacVar;
    }

    @Override
    public final boolean s(rg6 rg6Var) {
        hn5[] hn5VarArr;
        if (this.J == null) {
            for (hn5 hn5Var : this.K) {
                if (!hn5Var.U) {
                    qg6 qg6Var = new qg6();
                    qg6Var.a = hn5Var.g0;
                    hn5Var.s(new rg6(qg6Var));
                }
            }
            return false;
        }
        return this.N.s(rg6Var);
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
