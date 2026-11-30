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
public final class vh5 implements bv6, ni5 {
    public final boolean E;
    public final ki8 F;
    public final hk4 G = new hk4(this, (byte) 7);
    public av6 H;
    public int I;
    public l4c J;
    public ui5[] K;
    public ui5[] L;
    public int M;
    public nr2 N;
    public final long O;
    public final rb3 a;
    public final vb3 b;
    public final wbd c;
    public final m5c d;
    public final zr3 e;
    public final wr3 f;
    public final w9f h;
    public final kp n;
    public final vy6 r;
    public final IdentityHashMap s;
    public final us8 w;
    public final zh7 x;
    public final boolean y;

    public vh5(rb3 rb3Var, vb3 vb3Var, wbd wbdVar, m5c m5cVar, zr3 zr3Var, wr3 wr3Var, w9f w9fVar, kp kpVar, vy6 vy6Var, zh7 zh7Var, boolean z, int i, ki8 ki8Var) {
        this.a = rb3Var;
        this.b = vb3Var;
        this.c = wbdVar;
        this.d = m5cVar;
        this.e = zr3Var;
        this.f = wr3Var;
        this.h = w9fVar;
        this.n = kpVar;
        this.r = vy6Var;
        this.x = zh7Var;
        this.y = z;
        this.E = i;
        this.F = ki8Var;
        zh7Var.getClass();
        mp5 mp5Var = op5.b;
        rb9 rb9Var = rb9.e;
        this.N = new nr2(rb9Var, rb9Var);
        this.s = new IdentityHashMap();
        this.w = new us8((byte) 22);
        this.K = new ui5[0];
        this.L = new ui5[0];
        this.O = Long.MIN_VALUE;
    }

    public static ip4 g(ip4 ip4Var, ip4 ip4Var2, boolean z) {
        ch7 ch7Var;
        int i;
        String str;
        String str2;
        op5 op5Var;
        int i2;
        int i3;
        String str3;
        int i4;
        mp5 mp5Var = op5.b;
        rb9 rb9Var = rb9.e;
        int i5 = -1;
        if (ip4Var2 != null) {
            str2 = ip4Var2.l;
            ch7Var = ip4Var2.m;
            i2 = ip4Var2.N;
            i = ip4Var2.e;
            i3 = ip4Var2.f;
            str = ip4Var2.d;
            str3 = ip4Var2.b;
            op5Var = ip4Var2.c;
        } else {
            String w = xec.w(1, ip4Var.l);
            ch7Var = ip4Var.m;
            if (z) {
                i2 = ip4Var.N;
                i = ip4Var.e;
                i3 = ip4Var.f;
                str = ip4Var.d;
                str3 = ip4Var.b;
                str2 = w;
                op5Var = ip4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = w;
                op5Var = rb9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = lh7.d(str2);
        if (z) {
            int i6 = ip4Var.i;
            i5 = ip4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        hp4 hp4Var = new hp4();
        hp4Var.a = ip4Var.a;
        hp4Var.b = str3;
        hp4Var.c = op5.q(op5Var);
        hp4Var.r = lh7.n(ip4Var.s);
        hp4Var.s = lh7.n(d);
        hp4Var.k = str2;
        hp4Var.l = ch7Var;
        hp4Var.i = i4;
        hp4Var.j = i5;
        hp4Var.M = i2;
        hp4Var.e = i;
        hp4Var.f = i3;
        hp4Var.d = str;
        return new ip4(hp4Var);
    }

    @Override
    public final void a() {
        ui5[] ui5VarArr;
        op5 op5Var;
        long j;
        for (ui5 ui5Var : this.K) {
            vy6 vy6Var = ui5Var.s;
            rh5 rh5Var = ui5Var.d;
            ArrayList arrayList = ui5Var.E;
            if (!arrayList.isEmpty()) {
                uh5 uh5Var = (uh5) ate.b(arrayList);
                int c = rh5Var.c(uh5Var);
                int i = uh5Var.F;
                boolean z = true;
                if (c == 1) {
                    if (!uh5Var.h()) {
                        if (i == -1) {
                            z = false;
                        }
                        yye.p(z);
                        ei5 b = rh5Var.g.b(uh5Var.y, false);
                        b.getClass();
                        op5 op5Var2 = b.r;
                        int i2 = (int) (uh5Var.s - b.k);
                        if (i2 < 0) {
                            j = 0;
                        } else {
                            if (i2 < op5Var2.size()) {
                                op5Var = ((bi5) op5Var2.get(i2)).y;
                            } else {
                                op5Var = b.s;
                            }
                            j = ((zh5) op5Var.get(i)).c;
                        }
                        uh5Var.b0 = j;
                    }
                } else if (c == 0) {
                    ui5Var.I.post(new sh5(ui5Var, uh5Var, (byte) 1));
                } else if (c == 2 && !ui5Var.k0 && vy6Var.Z()) {
                    vy6Var.u();
                }
            }
        }
        this.H.f(this);
    }

    @Override
    public final boolean b(Uri uri, dd ddVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        pi5 pi5Var;
        lb6 lb6Var;
        int u;
        boolean z4;
        pi5 pi5Var2;
        ui5[] ui5VarArr = this.K;
        int length = ui5VarArr.length;
        int i2 = 0;
        boolean z5 = false;
        while (i2 < length) {
            ui5 ui5Var = ui5VarArr[i2];
            rh5 rh5Var = ui5Var.d;
            pi5[] pi5VarArr = rh5Var.e;
            HashMap hashMap = rh5Var.g.d;
            int length2 = pi5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                pi5 pi5Var3 = pi5VarArr[i3];
                ub3 ub3Var = (ub3) hashMap.get(uri);
                if (ub3Var != null) {
                    pi5Var = ub3Var.a;
                } else {
                    pi5Var = null;
                }
                if (pi5Var3.equals(pi5Var)) {
                    if (!z) {
                        kb6 a = rh5Var.a(uri);
                        ui5Var.r.getClass();
                        lb6Var = w9f.u3(a, ddVar);
                    } else {
                        lb6Var = null;
                    }
                    rh5Var.p = uri;
                    if (lb6Var != null) {
                        byte b = lb6Var.a;
                        th5 th5Var = rh5Var.h;
                        if (th5Var == null || !th5Var.k) {
                            th5Var = null;
                        }
                        i = i2;
                        boolean z6 = false;
                        long j = lb6Var.b;
                        if (b != 1) {
                            if (b == 2) {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < pi5VarArr.length) {
                                        pi5 pi5Var4 = pi5VarArr[i4];
                                        z2 = z6;
                                        ub3 ub3Var2 = (ub3) hashMap.get(uri);
                                        if (ub3Var2 != null) {
                                            pi5Var2 = ub3Var2.a;
                                        } else {
                                            pi5Var2 = null;
                                        }
                                        if (pi5Var4.equals(pi5Var2)) {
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
                                if (i4 != -1 && (u = rh5Var.s.u(i4)) != -1 && rh5Var.s.p(u, j)) {
                                    ub3 ub3Var3 = (ub3) hashMap.get(uri);
                                    if (ub3Var3 != null) {
                                        z4 = ub3Var3.a(j, uri, null);
                                    } else {
                                        z4 = z2;
                                    }
                                    if (z4) {
                                        z3 = true;
                                    }
                                }
                            } else {
                                wtb.i(ck9.k(b, "Invalid fallback selection type: "));
                                return false;
                            }
                        } else {
                            z2 = false;
                            if (th5Var != null) {
                                rh5Var.s.f();
                                z3 = th5Var.a(j);
                            } else {
                                ub3 ub3Var4 = (ub3) hashMap.get(uri);
                                if (ub3Var4 != null) {
                                    z3 = ub3Var4.a(j, uri, null);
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
    public final long c(defpackage.n74[] r41, boolean[] r42, defpackage.jv9[] r43, boolean[] r44, long r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vh5.c(n74[], boolean[], jv9[], boolean[], long):long");
    }

    @Override
    public final boolean e() {
        return this.N.e();
    }

    public final defpackage.ui5 f(java.lang.String r18, int r19, defpackage.pi5[] r20, defpackage.ip4[] r21, defpackage.ip4 r22, java.util.List r23, java.util.Map r24, long r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vh5.f(java.lang.String, int, pi5[], ip4[], ip4, java.util.List, java.util.Map, long):ui5");
    }

    @Override
    public final long h() {
        return this.N.h();
    }

    @Override
    public final long j(long j, l1a l1aVar) {
        ei5 ei5Var;
        long j2;
        ui5[] ui5VarArr = this.L;
        int length = ui5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            ui5 ui5Var = ui5VarArr[i];
            if (ui5Var.R == 2) {
                rh5 rh5Var = ui5Var.d;
                vb3 vb3Var = rh5Var.g;
                int d = rh5Var.s.d();
                pi5[] pi5VarArr = rh5Var.e;
                if (d < pi5VarArr.length && d != -1) {
                    ei5Var = vb3Var.b(pi5VarArr[rh5Var.s.m()].b(), true);
                } else {
                    ei5Var = null;
                }
                if (ei5Var != null) {
                    op5 op5Var = ei5Var.r;
                    if (!op5Var.isEmpty()) {
                        long j3 = ei5Var.h - vb3Var.M;
                        long j4 = j - j3;
                        int d2 = xec.d(op5Var, Long.valueOf(j4), true);
                        long j5 = ((bi5) op5Var.get(d2)).e;
                        if (ei5Var.c && d2 != op5Var.size() - 1) {
                            j2 = ((bi5) op5Var.get(d2 + 1)).e;
                        } else {
                            j2 = j5;
                        }
                        return l1aVar.a(j4, j5, j2) + j3;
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
        ui5[] ui5VarArr;
        for (ui5 ui5Var : this.K) {
            ui5Var.B();
            if (ui5Var.k0 && !ui5Var.U) {
                throw e08.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override
    public final long m(long j) {
        ui5[] ui5VarArr = this.L;
        if (ui5VarArr.length > 0) {
            boolean F = ui5VarArr[0].F(j, false);
            int i = 1;
            while (true) {
                ui5[] ui5VarArr2 = this.L;
                if (i >= ui5VarArr2.length) {
                    break;
                }
                ui5VarArr2[i].F(j, F);
                i++;
            }
            if (F) {
                ((SparseArray) this.w.b).clear();
            }
        }
        return j;
    }

    @Override
    public final void n(long j) {
        ui5[] ui5VarArr;
        for (ui5 ui5Var : this.L) {
            if (ui5Var.T && !ui5Var.z()) {
                int length = ui5Var.M.length;
                for (int i = 0; i < length; i++) {
                    ui5Var.M[i].k(j, ui5Var.e0[i]);
                }
            }
        }
    }

    @Override
    public final long p() {
        return -9223372036854775807L;
    }

    @Override
    public final void q(av6 av6Var, long j) {
        String str;
        rb3 rb3Var;
        boolean z;
        Map map;
        ui5[] ui5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        op5 op5Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        boolean z5;
        List list;
        this.H = av6Var;
        vb3 vb3Var = this.b;
        vb3Var.e.add(this);
        ii5 ii5Var = vb3Var.w;
        ii5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        op5 c = vb3Var.c(0);
        c.getClass();
        op5 c2 = vb3Var.c(2);
        c2.getClass();
        op5 c3 = vb3Var.c(3);
        c3.getClass();
        boolean isEmpty = c.isEmpty();
        this.I = 0;
        ArrayList arrayList3 = new ArrayList();
        rb3 rb3Var2 = this.a;
        boolean z6 = this.y;
        if (isEmpty) {
            str = "ID3";
            rb3Var = rb3Var2;
            z = z6;
            map = map3;
        } else {
            ip4 ip4Var = ii5Var.j;
            List list2 = ii5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                ip4 ip4Var2 = ((pi5) c.get(i6)).a.a;
                int i7 = ip4Var2.B;
                String str2 = ip4Var2.l;
                if (i7 <= 0 && xec.w(2, str2) == null) {
                    if (xec.w(1, str2) != null) {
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
            pi5[] pi5VarArr = new pi5[i3];
            ip4[] ip4VarArr = new ip4[i3];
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
                    pi5 pi5Var = (pi5) c.get(i11);
                    pi5VarArr[i10] = pi5Var;
                    ip4VarArr[i10] = pi5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = ip4VarArr[0].l;
            int v = xec.v(2, str3);
            int i12 = 1;
            int v2 = xec.v(1, str3);
            if ((v2 == 1 || (v2 == 0 && c2.isEmpty())) && v <= 1 && v2 + v > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            z = z6;
            ui5 f = f("main", (z7 || v2 <= 0) ? 0 : 0, pi5VarArr, ip4VarArr, ip4Var, list3, map3, j);
            arrayList3.add(f);
            if (z && z5) {
                ArrayList arrayList4 = new ArrayList();
                if (v > 0) {
                    ip4[] ip4VarArr2 = new ip4[i3];
                    int i13 = 0;
                    while (i13 < i3) {
                        ip4 ip4Var3 = ip4VarArr[i13];
                        ip4[] ip4VarArr3 = ip4VarArr;
                        String w = xec.w(2, ip4Var3.l);
                        String d = lh7.d(w);
                        hp4 hp4Var = new hp4();
                        hp4Var.a = ip4Var3.a;
                        hp4Var.b = ip4Var3.b;
                        hp4Var.c = op5.q(ip4Var3.c);
                        hp4Var.r = lh7.n(ip4Var3.s);
                        hp4Var.s = lh7.n(d);
                        hp4Var.k = w;
                        hp4Var.l = ip4Var3.m;
                        hp4Var.i = ip4Var3.i;
                        hp4Var.j = ip4Var3.j;
                        hp4Var.z = ip4Var3.A;
                        hp4Var.A = ip4Var3.B;
                        hp4Var.a(ip4Var3.F);
                        hp4Var.e = ip4Var3.e;
                        hp4Var.f = ip4Var3.f;
                        hp4Var.K = ip4Var3.L;
                        ip4VarArr2[i13] = new ip4(hp4Var);
                        i13++;
                        ip4VarArr = ip4VarArr3;
                        map3 = map3;
                    }
                    ip4[] ip4VarArr4 = ip4VarArr;
                    map = map3;
                    arrayList4.add(new k4c("main", ip4VarArr2));
                    if (v2 > 0 && (ip4Var != null || c2.isEmpty())) {
                        hp4 a = g(ip4VarArr4[0], ip4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new k4c("main:audio", new ip4(a)));
                    }
                    if (list3 != null) {
                        for (int i14 = 0; i14 < list3.size(); i14++) {
                            String k = ck9.k(i14, "main:cc:");
                            hp4 a2 = rb3Var2.e((ip4) list3.get(i14)).a();
                            a2.m = "main";
                            arrayList4.add(new k4c(k, new ip4(a2)));
                        }
                    }
                    rb3Var = rb3Var2;
                } else {
                    map = map3;
                    rb3Var = rb3Var2;
                    ip4[] ip4VarArr5 = new ip4[i3];
                    for (int i15 = 0; i15 < i3; i15++) {
                        ip4VarArr5[i15] = g(ip4VarArr[i15], ip4Var, true);
                    }
                    arrayList4.add(new k4c("main", ip4VarArr5));
                }
                hp4 hp4Var2 = new hp4();
                str = "ID3";
                hp4Var2.a = str;
                hp4Var2.s = lh7.n("application/id3");
                hp4Var2.m = "main";
                k4c k4cVar = new k4c("main:id3", new ip4(hp4Var2));
                arrayList4.add(k4cVar);
                f.C((k4c[]) arrayList4.toArray(new k4c[0]), arrayList4.indexOf(k4cVar));
            } else {
                map = map3;
                str = "ID3";
                rb3Var = rb3Var2;
            }
        }
        ArrayList arrayList5 = new ArrayList(c2.size());
        ArrayList arrayList6 = new ArrayList(c2.size());
        HashSet hashSet2 = new HashSet();
        int i16 = 0;
        while (i16 < c2.size()) {
            String str4 = ((pi5) c2.get(i16)).a.c;
            str4.getClass();
            if (!hashSet2.add(str4)) {
                arrayList = arrayList5;
                i2 = i16;
                op5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            } else {
                arrayList5.clear();
                arrayList6.clear();
                boolean z8 = true;
                for (int i17 = 0; i17 < c2.size(); i17++) {
                    if (str4.equals(((pi5) c2.get(i17)).a.c)) {
                        pi5 pi5Var2 = (pi5) c2.get(i17);
                        ip4 ip4Var4 = pi5Var2.a.a;
                        arrayList5.add(pi5Var2);
                        arrayList6.add(ip4Var4);
                        if (xec.v(1, ip4Var4.l) == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z8 &= z2;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = xec.a;
                arrayList = arrayList5;
                i2 = i16;
                op5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                ui5 f2 = f(concat, 1, (pi5[]) arrayList5.toArray(new pi5[0]), (ip4[]) arrayList6.toArray(new ip4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(f2);
                if (z && z8) {
                    String concat2 = concat.concat(":id3");
                    hp4 hp4Var3 = new hp4();
                    hp4Var3.a = str;
                    hp4Var3.s = lh7.n("application/id3");
                    hp4Var3.m = concat;
                    f2.C(new k4c[]{new k4c(concat, (ip4[]) arrayList2.toArray(new ip4[0])), new k4c(concat2, new ip4(hp4Var3))}, 1);
                }
            }
            i16 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = op5Var;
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
            String str6 = ((pi5) c3.get(i18)).a.c;
            str6.getClass();
            if (!hashSet3.add(str6)) {
                i = i18;
            } else {
                arrayList7.clear();
                arrayList8.clear();
                for (int i19 = 0; i19 < c3.size(); i19++) {
                    if (str6.equals(((pi5) c3.get(i19)).a.c)) {
                        pi5 pi5Var3 = (pi5) c3.get(i19);
                        arrayList7.add(pi5Var3);
                        arrayList8.add(pi5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                ip4[] ip4VarArr6 = (ip4[]) arrayList8.toArray(new ip4[0]);
                String str7 = xec.a;
                mp5 mp5Var = op5.b;
                i = i18;
                ui5 f3 = f(concat3, 3, (pi5[]) arrayList7.toArray(new pi5[0]), ip4VarArr6, null, rb9.e, map4, j);
                arrayList3.add(f3);
                int length = ip4VarArr6.length;
                ip4[] ip4VarArr7 = new ip4[length];
                for (int i20 = 0; i20 < length; i20++) {
                    ip4VarArr7[i20] = rb3Var.e(ip4VarArr6[i20]);
                }
                f3.C(new k4c[]{new k4c(concat3, ip4VarArr7)}, new int[0]);
            }
            i18 = i + 1;
        }
        ui5[] ui5VarArr2 = (ui5[]) arrayList3.toArray(new ui5[0]);
        this.K = ui5VarArr2;
        this.I = ui5VarArr2.length;
        int i21 = 0;
        while (true) {
            int i22 = this.M;
            ui5VarArr = this.K;
            if (i21 >= i22) {
                break;
            }
            ui5VarArr[i21].d.m = true;
            i21++;
        }
        for (ui5 ui5Var : ui5VarArr) {
            if (!ui5Var.U) {
                ac6 ac6Var = new ac6();
                ac6Var.a = ui5Var.g0;
                ui5Var.s(new bc6(ac6Var));
            }
        }
        this.L = this.K;
    }

    @Override
    public final l4c r() {
        l4c l4cVar = this.J;
        l4cVar.getClass();
        return l4cVar;
    }

    @Override
    public final boolean s(bc6 bc6Var) {
        ui5[] ui5VarArr;
        if (this.J == null) {
            for (ui5 ui5Var : this.K) {
                if (!ui5Var.U) {
                    ac6 ac6Var = new ac6();
                    ac6Var.a = ui5Var.g0;
                    ui5Var.s(new bc6(ac6Var));
                }
            }
            return false;
        }
        return this.N.s(bc6Var);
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
