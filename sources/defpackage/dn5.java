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
public final class dn5 implements zz6, vn5 {
    public final boolean E;
    public final zo8 F;
    public final ul4 G = new ul4(this, (byte) 9);
    public yz6 H;
    public int I;
    public tbc J;
    public co5[] K;
    public co5[] L;
    public int M;
    public ut2 N;
    public final long O;
    public final ee3 a;
    public final ie3 b;
    public final ui9 c;
    public final ucc d;
    public final mu3 e;
    public final ju3 f;
    public final ohf h;
    public final kq n;
    public final s37 r;
    public final IdentityHashMap s;
    public final hx8 w;
    public final en7 x;
    public final boolean y;

    public dn5(ee3 ee3Var, ie3 ie3Var, ui9 ui9Var, ucc uccVar, mu3 mu3Var, ju3 ju3Var, ohf ohfVar, kq kqVar, s37 s37Var, en7 en7Var, boolean z, int i, zo8 zo8Var) {
        this.a = ee3Var;
        this.b = ie3Var;
        this.c = ui9Var;
        this.d = uccVar;
        this.e = mu3Var;
        this.f = ju3Var;
        this.h = ohfVar;
        this.n = kqVar;
        this.r = s37Var;
        this.x = en7Var;
        this.y = z;
        this.E = i;
        this.F = zo8Var;
        en7Var.getClass();
        uu5 uu5Var = wu5.b;
        fi9 fi9Var = fi9.e;
        this.N = new ut2(fi9Var, fi9Var);
        this.s = new IdentityHashMap();
        this.w = new hx8((byte) 24);
        this.K = new co5[0];
        this.L = new co5[0];
        this.O = Long.MIN_VALUE;
    }

    public static fs4 i(fs4 fs4Var, fs4 fs4Var2, boolean z) {
        hm7 hm7Var;
        int i;
        String str;
        String str2;
        wu5 wu5Var;
        int i2;
        int i3;
        String str3;
        int i4;
        uu5 uu5Var = wu5.b;
        fi9 fi9Var = fi9.e;
        int i5 = -1;
        if (fs4Var2 != null) {
            str2 = fs4Var2.l;
            hm7Var = fs4Var2.m;
            i2 = fs4Var2.N;
            i = fs4Var2.e;
            i3 = fs4Var2.f;
            str = fs4Var2.d;
            str3 = fs4Var2.b;
            wu5Var = fs4Var2.c;
        } else {
            String w = gmc.w(1, fs4Var.l);
            hm7Var = fs4Var.m;
            if (z) {
                i2 = fs4Var.N;
                i = fs4Var.e;
                i3 = fs4Var.f;
                str = fs4Var.d;
                str3 = fs4Var.b;
                str2 = w;
                wu5Var = fs4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = w;
                wu5Var = fi9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = qm7.d(str2);
        if (z) {
            int i6 = fs4Var.i;
            i5 = fs4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        es4 es4Var = new es4();
        es4Var.a = fs4Var.a;
        es4Var.b = str3;
        es4Var.c = wu5.q(wu5Var);
        es4Var.r = qm7.n(fs4Var.s);
        es4Var.s = qm7.n(d);
        es4Var.k = str2;
        es4Var.l = hm7Var;
        es4Var.i = i4;
        es4Var.j = i5;
        es4Var.M = i2;
        es4Var.e = i;
        es4Var.f = i3;
        es4Var.d = str;
        return new fs4(es4Var);
    }

    @Override
    public final void a() {
        co5[] co5VarArr;
        wu5 wu5Var;
        long j;
        for (co5 co5Var : this.K) {
            s37 s37Var = co5Var.s;
            an5 an5Var = co5Var.d;
            ArrayList arrayList = co5Var.E;
            if (!arrayList.isEmpty()) {
                cn5 cn5Var = (cn5) b1f.b(arrayList);
                int c = an5Var.c(cn5Var);
                int i = cn5Var.F;
                boolean z = true;
                if (c == 1) {
                    if (!cn5Var.h()) {
                        if (i == -1) {
                            z = false;
                        }
                        a7f.p(z);
                        mn5 b = an5Var.g.b(cn5Var.y, false);
                        b.getClass();
                        wu5 wu5Var2 = b.r;
                        int i2 = (int) (cn5Var.s - b.k);
                        if (i2 < 0) {
                            j = 0;
                        } else {
                            if (i2 < wu5Var2.size()) {
                                wu5Var = ((jn5) wu5Var2.get(i2)).y;
                            } else {
                                wu5Var = b.s;
                            }
                            j = ((hn5) wu5Var.get(i)).c;
                        }
                        cn5Var.b0 = j;
                    }
                } else if (c == 0) {
                    co5Var.I.post(new pj5(co5Var, cn5Var, (byte) 5));
                } else if (c == 2 && !co5Var.k0 && s37Var.Y()) {
                    s37Var.s();
                }
            }
        }
        this.H.c(this);
    }

    @Override
    public final boolean b(Uri uri, qd qdVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        xn5 xn5Var;
        xg6 xg6Var;
        int u;
        boolean z4;
        xn5 xn5Var2;
        co5[] co5VarArr = this.K;
        int length = co5VarArr.length;
        int i2 = 0;
        boolean z5 = false;
        while (i2 < length) {
            co5 co5Var = co5VarArr[i2];
            an5 an5Var = co5Var.d;
            xn5[] xn5VarArr = an5Var.e;
            HashMap hashMap = an5Var.g.d;
            int length2 = xn5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                xn5 xn5Var3 = xn5VarArr[i3];
                he3 he3Var = (he3) hashMap.get(uri);
                if (he3Var != null) {
                    xn5Var = he3Var.a;
                } else {
                    xn5Var = null;
                }
                if (xn5Var3.equals(xn5Var)) {
                    if (!z) {
                        wg6 a = an5Var.a(uri);
                        co5Var.r.getClass();
                        xg6Var = ohf.u3(a, qdVar);
                    } else {
                        xg6Var = null;
                    }
                    an5Var.p = uri;
                    if (xg6Var != null) {
                        byte b = xg6Var.a;
                        bn5 bn5Var = an5Var.h;
                        if (bn5Var == null || !bn5Var.k) {
                            bn5Var = null;
                        }
                        i = i2;
                        boolean z6 = false;
                        long j = xg6Var.b;
                        if (b != 1) {
                            if (b == 2) {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < xn5VarArr.length) {
                                        xn5 xn5Var4 = xn5VarArr[i4];
                                        z2 = z6;
                                        he3 he3Var2 = (he3) hashMap.get(uri);
                                        if (he3Var2 != null) {
                                            xn5Var2 = he3Var2.a;
                                        } else {
                                            xn5Var2 = null;
                                        }
                                        if (xn5Var4.equals(xn5Var2)) {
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
                                if (i4 != -1 && (u = an5Var.s.u(i4)) != -1 && an5Var.s.p(u, j)) {
                                    he3 he3Var3 = (he3) hashMap.get(uri);
                                    if (he3Var3 != null) {
                                        z4 = he3Var3.a(j, uri, null);
                                    } else {
                                        z4 = z2;
                                    }
                                    if (z4) {
                                        z3 = true;
                                    }
                                }
                            } else {
                                irb.b(ms9.j(b, "Invalid fallback selection type: "));
                                return false;
                            }
                        } else {
                            z2 = false;
                            if (bn5Var != null) {
                                an5Var.s.f();
                                z3 = bn5Var.a(j);
                            } else {
                                he3 he3Var4 = (he3) hashMap.get(uri);
                                if (he3Var4 != null) {
                                    z3 = he3Var4.a(j, uri, null);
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
        this.H.c(this);
        return z5;
    }

    public final defpackage.co5 c(java.lang.String r18, int r19, defpackage.xn5[] r20, defpackage.fs4[] r21, defpackage.fs4 r22, java.util.List r23, java.util.Map r24, long r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dn5.c(java.lang.String, int, xn5[], fs4[], fs4, java.util.List, java.util.Map, long):co5");
    }

    @Override
    public final boolean d() {
        return this.N.d();
    }

    @Override
    public final long e(defpackage.aa4[] r41, boolean[] r42, defpackage.u1a[] r43, boolean[] r44, long r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dn5.e(aa4[], boolean[], u1a[], boolean[], long):long");
    }

    @Override
    public final long g() {
        return this.N.g();
    }

    @Override
    public final long h(long j, v7a v7aVar) {
        mn5 mn5Var;
        long j2;
        co5[] co5VarArr = this.L;
        int length = co5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            co5 co5Var = co5VarArr[i];
            if (co5Var.R == 2) {
                an5 an5Var = co5Var.d;
                ie3 ie3Var = an5Var.g;
                int d = an5Var.s.d();
                xn5[] xn5VarArr = an5Var.e;
                if (d < xn5VarArr.length && d != -1) {
                    mn5Var = ie3Var.b(xn5VarArr[an5Var.s.m()].b(), true);
                } else {
                    mn5Var = null;
                }
                if (mn5Var != null) {
                    wu5 wu5Var = mn5Var.r;
                    if (!wu5Var.isEmpty()) {
                        long j3 = mn5Var.h - ie3Var.M;
                        long j4 = j - j3;
                        int d2 = gmc.d(wu5Var, Long.valueOf(j4), true);
                        long j5 = ((jn5) wu5Var.get(d2)).e;
                        if (mn5Var.c && d2 != wu5Var.size() - 1) {
                            j2 = ((jn5) wu5Var.get(d2 + 1)).e;
                        } else {
                            j2 = j5;
                        }
                        return v7aVar.a(j4, j5, j2) + j3;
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
        co5[] co5VarArr;
        for (co5 co5Var : this.K) {
            co5Var.F();
            if (co5Var.k0 && !co5Var.U) {
                throw s68.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override
    public final long m(long j) {
        co5[] co5VarArr = this.L;
        if (co5VarArr.length > 0) {
            boolean I = co5VarArr[0].I(j, false);
            int i = 1;
            while (true) {
                co5[] co5VarArr2 = this.L;
                if (i >= co5VarArr2.length) {
                    break;
                }
                co5VarArr2[i].I(j, I);
                i++;
            }
            if (I) {
                ((SparseArray) this.w.b).clear();
            }
        }
        return j;
    }

    @Override
    public final void n(long j) {
        co5[] co5VarArr;
        for (co5 co5Var : this.L) {
            if (co5Var.T && !co5Var.D()) {
                int length = co5Var.M.length;
                for (int i = 0; i < length; i++) {
                    co5Var.M[i].k(j, co5Var.e0[i]);
                }
            }
        }
    }

    @Override
    public final long p() {
        return -9223372036854775807L;
    }

    @Override
    public final void q(yz6 yz6Var, long j) {
        String str;
        ee3 ee3Var;
        boolean z;
        Map map;
        co5[] co5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        wu5 wu5Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        boolean z5;
        List list;
        this.H = yz6Var;
        ie3 ie3Var = this.b;
        ie3Var.e.add(this);
        qn5 qn5Var = ie3Var.w;
        qn5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        wu5 c = ie3Var.c(0);
        c.getClass();
        wu5 c2 = ie3Var.c(2);
        c2.getClass();
        wu5 c3 = ie3Var.c(3);
        c3.getClass();
        boolean isEmpty = c.isEmpty();
        this.I = 0;
        ArrayList arrayList3 = new ArrayList();
        ee3 ee3Var2 = this.a;
        boolean z6 = this.y;
        if (isEmpty) {
            str = "ID3";
            ee3Var = ee3Var2;
            z = z6;
            map = map3;
        } else {
            fs4 fs4Var = qn5Var.j;
            List list2 = qn5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                fs4 fs4Var2 = ((xn5) c.get(i6)).a.a;
                int i7 = fs4Var2.B;
                String str2 = fs4Var2.l;
                if (i7 <= 0 && gmc.w(2, str2) == null) {
                    if (gmc.w(1, str2) != null) {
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
            xn5[] xn5VarArr = new xn5[i3];
            fs4[] fs4VarArr = new fs4[i3];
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
                    xn5 xn5Var = (xn5) c.get(i11);
                    xn5VarArr[i10] = xn5Var;
                    fs4VarArr[i10] = xn5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = fs4VarArr[0].l;
            int v = gmc.v(2, str3);
            int i12 = 1;
            int v2 = gmc.v(1, str3);
            if ((v2 == 1 || (v2 == 0 && c2.isEmpty())) && v <= 1 && v2 + v > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            z = z6;
            co5 c4 = c("main", (z7 || v2 <= 0) ? 0 : 0, xn5VarArr, fs4VarArr, fs4Var, list3, map3, j);
            arrayList3.add(c4);
            if (z && z5) {
                ArrayList arrayList4 = new ArrayList();
                if (v > 0) {
                    fs4[] fs4VarArr2 = new fs4[i3];
                    int i13 = 0;
                    while (i13 < i3) {
                        fs4 fs4Var3 = fs4VarArr[i13];
                        fs4[] fs4VarArr3 = fs4VarArr;
                        String w = gmc.w(2, fs4Var3.l);
                        String d = qm7.d(w);
                        es4 es4Var = new es4();
                        es4Var.a = fs4Var3.a;
                        es4Var.b = fs4Var3.b;
                        es4Var.c = wu5.q(fs4Var3.c);
                        es4Var.r = qm7.n(fs4Var3.s);
                        es4Var.s = qm7.n(d);
                        es4Var.k = w;
                        es4Var.l = fs4Var3.m;
                        es4Var.i = fs4Var3.i;
                        es4Var.j = fs4Var3.j;
                        es4Var.z = fs4Var3.A;
                        es4Var.A = fs4Var3.B;
                        es4Var.a(fs4Var3.F);
                        es4Var.e = fs4Var3.e;
                        es4Var.f = fs4Var3.f;
                        es4Var.K = fs4Var3.L;
                        fs4VarArr2[i13] = new fs4(es4Var);
                        i13++;
                        fs4VarArr = fs4VarArr3;
                        map3 = map3;
                    }
                    fs4[] fs4VarArr4 = fs4VarArr;
                    map = map3;
                    arrayList4.add(new sbc("main", fs4VarArr2));
                    if (v2 > 0 && (fs4Var != null || c2.isEmpty())) {
                        es4 a = i(fs4VarArr4[0], fs4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new sbc("main:audio", new fs4(a)));
                    }
                    if (list3 != null) {
                        for (int i14 = 0; i14 < list3.size(); i14++) {
                            String j2 = ms9.j(i14, "main:cc:");
                            es4 a2 = ee3Var2.e((fs4) list3.get(i14)).a();
                            a2.m = "main";
                            arrayList4.add(new sbc(j2, new fs4(a2)));
                        }
                    }
                    ee3Var = ee3Var2;
                } else {
                    map = map3;
                    ee3Var = ee3Var2;
                    fs4[] fs4VarArr5 = new fs4[i3];
                    for (int i15 = 0; i15 < i3; i15++) {
                        fs4VarArr5[i15] = i(fs4VarArr[i15], fs4Var, true);
                    }
                    arrayList4.add(new sbc("main", fs4VarArr5));
                }
                es4 es4Var2 = new es4();
                str = "ID3";
                es4Var2.a = str;
                es4Var2.s = qm7.n("application/id3");
                es4Var2.m = "main";
                sbc sbcVar = new sbc("main:id3", new fs4(es4Var2));
                arrayList4.add(sbcVar);
                c4.G((sbc[]) arrayList4.toArray(new sbc[0]), arrayList4.indexOf(sbcVar));
            } else {
                map = map3;
                str = "ID3";
                ee3Var = ee3Var2;
            }
        }
        ArrayList arrayList5 = new ArrayList(c2.size());
        ArrayList arrayList6 = new ArrayList(c2.size());
        HashSet hashSet2 = new HashSet();
        int i16 = 0;
        while (i16 < c2.size()) {
            String str4 = ((xn5) c2.get(i16)).a.c;
            str4.getClass();
            if (!hashSet2.add(str4)) {
                arrayList = arrayList5;
                i2 = i16;
                wu5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            } else {
                arrayList5.clear();
                arrayList6.clear();
                boolean z8 = true;
                for (int i17 = 0; i17 < c2.size(); i17++) {
                    if (str4.equals(((xn5) c2.get(i17)).a.c)) {
                        xn5 xn5Var2 = (xn5) c2.get(i17);
                        fs4 fs4Var4 = xn5Var2.a.a;
                        arrayList5.add(xn5Var2);
                        arrayList6.add(fs4Var4);
                        if (gmc.v(1, fs4Var4.l) == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z8 &= z2;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = gmc.a;
                arrayList = arrayList5;
                i2 = i16;
                wu5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                co5 c5 = c(concat, 1, (xn5[]) arrayList5.toArray(new xn5[0]), (fs4[]) arrayList6.toArray(new fs4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(c5);
                if (z && z8) {
                    String concat2 = concat.concat(":id3");
                    es4 es4Var3 = new es4();
                    es4Var3.a = str;
                    es4Var3.s = qm7.n("application/id3");
                    es4Var3.m = concat;
                    c5.G(new sbc[]{new sbc(concat, (fs4[]) arrayList2.toArray(new fs4[0])), new sbc(concat2, new fs4(es4Var3))}, 1);
                }
            }
            i16 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = wu5Var;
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
            String str6 = ((xn5) c3.get(i18)).a.c;
            str6.getClass();
            if (!hashSet3.add(str6)) {
                i = i18;
            } else {
                arrayList7.clear();
                arrayList8.clear();
                for (int i19 = 0; i19 < c3.size(); i19++) {
                    if (str6.equals(((xn5) c3.get(i19)).a.c)) {
                        xn5 xn5Var3 = (xn5) c3.get(i19);
                        arrayList7.add(xn5Var3);
                        arrayList8.add(xn5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                fs4[] fs4VarArr6 = (fs4[]) arrayList8.toArray(new fs4[0]);
                String str7 = gmc.a;
                uu5 uu5Var = wu5.b;
                i = i18;
                co5 c6 = c(concat3, 3, (xn5[]) arrayList7.toArray(new xn5[0]), fs4VarArr6, null, fi9.e, map4, j);
                arrayList3.add(c6);
                int length = fs4VarArr6.length;
                fs4[] fs4VarArr7 = new fs4[length];
                for (int i20 = 0; i20 < length; i20++) {
                    fs4VarArr7[i20] = ee3Var.e(fs4VarArr6[i20]);
                }
                c6.G(new sbc[]{new sbc(concat3, fs4VarArr7)}, new int[0]);
            }
            i18 = i + 1;
        }
        co5[] co5VarArr2 = (co5[]) arrayList3.toArray(new co5[0]);
        this.K = co5VarArr2;
        this.I = co5VarArr2.length;
        int i21 = 0;
        while (true) {
            int i22 = this.M;
            co5VarArr = this.K;
            if (i21 >= i22) {
                break;
            }
            co5VarArr[i21].d.m = true;
            i21++;
        }
        for (co5 co5Var : co5VarArr) {
            if (!co5Var.U) {
                mh6 mh6Var = new mh6();
                mh6Var.a = co5Var.g0;
                co5Var.u(new nh6(mh6Var));
            }
        }
        this.L = this.K;
    }

    @Override
    public final tbc s() {
        tbc tbcVar = this.J;
        tbcVar.getClass();
        return tbcVar;
    }

    @Override
    public final boolean u(nh6 nh6Var) {
        co5[] co5VarArr;
        if (this.J == null) {
            for (co5 co5Var : this.K) {
                if (!co5Var.U) {
                    mh6 mh6Var = new mh6();
                    mh6Var.a = co5Var.g0;
                    co5Var.u(new nh6(mh6Var));
                }
            }
            return false;
        }
        return this.N.u(nh6Var);
    }

    @Override
    public final long v() {
        return this.N.v();
    }

    @Override
    public final void w(long j) {
        this.N.w(j);
    }

    @Override
    public final void f() {
    }
}
