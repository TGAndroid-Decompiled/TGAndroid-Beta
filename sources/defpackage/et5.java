package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import android.util.Pair;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
public final class et5 {
    public final dh3 a;
    public final mc3 b;
    public final mc3 c;
    public final eg9 d;
    public final bu5[] e;
    public final ix4[] f;
    public final hh3 g;
    public final ft5 h;
    public final rmc i;
    public final List j;
    public final jx8 l;
    public boolean m;
    public fk0 o;
    public Uri p;
    public Uri q;
    public boolean r;
    public ne4 s;
    public final ei3 k = new ei3((byte) 8);
    public byte[] n = ayc.b;
    public long t = -9223372036854775807L;

    public et5(dh3 dh3Var, hh3 hh3Var, bu5[] bu5VarArr, ix4[] ix4VarArr, qb5 qb5Var, snc sncVar, eg9 eg9Var, List list, jx8 jx8Var) {
        this.a = dh3Var;
        this.g = hh3Var;
        this.h = hh3Var.y;
        this.e = bu5VarArr;
        this.f = ix4VarArr;
        this.d = eg9Var;
        this.j = list;
        this.l = jx8Var;
        kc3 kc3Var = (kc3) qb5Var.a;
        mc3 createDataSource = kc3Var.createDataSource();
        this.b = createDataSource;
        if (sncVar != null) {
            createDataSource.addTransferListener(sncVar);
        }
        this.c = kc3Var.createDataSource();
        this.i = new rmc("", ix4VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < bu5VarArr.length; i++) {
            if ((ix4VarArr[i].f & 16384) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        rmc rmcVar = this.i;
        int[] f = oef.f(arrayList);
        ?? rj0Var = new rj0(0, rmcVar, f);
        rj0Var.h = rj0Var.e(rmcVar.d[f[0]]);
        this.s = rj0Var;
    }

    public static dt5 f(qt5 qt5Var, long j, int i) {
        long j2 = qt5Var.k;
        b16 b16Var = qt5Var.s;
        int i2 = (int) (j - j2);
        b16 b16Var2 = qt5Var.r;
        if (i2 == b16Var2.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < b16Var.size()) {
                return new dt5((ot5) b16Var.get(i), j, i);
            }
            return null;
        }
        nt5 nt5Var = (nt5) b16Var2.get(i2);
        if (i == -1) {
            return new dt5(nt5Var, j, -1);
        }
        if (i < nt5Var.y.size()) {
            return new dt5((ot5) nt5Var.y.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < b16Var2.size()) {
            return new dt5((ot5) b16Var2.get(i3), j + 1, -1);
        }
        if (!b16Var.isEmpty()) {
            return new dt5((ot5) b16Var.get(0), j + 1, 0);
        }
        return null;
    }

    public final on6 a(Uri uri) {
        bu5 bu5Var;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        hh3 hh3Var = this.g;
        gh3 gh3Var = (gh3) hh3Var.d.get(uri);
        if (gh3Var != null) {
            bu5Var = gh3Var.a;
        } else {
            bu5Var = null;
        }
        bu5Var.getClass();
        HashMap hashMap = bu5Var.b;
        int size = hashMap.size();
        fvc n = n16.q(hashMap.values()).n();
        boolean z = false;
        int i = 0;
        while (n.hasNext()) {
            if (hh3Var.e(elapsedRealtime, (Uri) n.next())) {
                i++;
            }
        }
        int length = this.s.length();
        ft5 ft5Var = this.h;
        if (ft5Var != null && ft5Var.k) {
            z = true;
        }
        boolean z2 = z;
        return new on6(z2, size, i, length, d(elapsedRealtime, z2));
    }

    public final h07[] b(gt5 gt5Var, long j) {
        int a;
        boolean z;
        List list;
        et5 et5Var = this;
        gt5 gt5Var2 = gt5Var;
        if (gt5Var2 == null) {
            a = -1;
        } else {
            a = et5Var.i.a(gt5Var2.d);
        }
        int length = et5Var.s.length();
        h07[] h07VarArr = new h07[length];
        boolean z2 = false;
        int i = 0;
        while (i < length) {
            int j2 = et5Var.s.j(i);
            Uri b = et5Var.e[j2].b();
            hh3 hh3Var = et5Var.g;
            if (!hh3Var.g(b)) {
                h07VarArr[i] = h07.z;
            } else {
                qt5 b2 = hh3Var.b(b, z2);
                b2.getClass();
                long j3 = b2.h - hh3Var.P;
                if (j2 != a) {
                    z = true;
                } else {
                    z = z2;
                }
                Pair e = et5Var.e(gt5Var2, z, b2, j3, j);
                long longValue = ((Long) e.first).longValue();
                int intValue = ((Integer) e.second).intValue();
                long j4 = b2.k;
                b16 b16Var = b2.s;
                b16 b16Var2 = b2.r;
                int i2 = (int) (longValue - j4);
                if (i2 >= 0 && b16Var2.size() >= i2) {
                    ArrayList arrayList = new ArrayList();
                    if (i2 < b16Var2.size()) {
                        if (intValue != -1) {
                            nt5 nt5Var = (nt5) b16Var2.get(i2);
                            if (intValue == 0) {
                                arrayList.add(nt5Var);
                            } else if (intValue < nt5Var.y.size()) {
                                b16 b16Var3 = nt5Var.y;
                                arrayList.addAll(b16Var3.subList(intValue, b16Var3.size()));
                            }
                            i2++;
                        }
                        arrayList.addAll(b16Var2.subList(i2, b16Var2.size()));
                        intValue = 0;
                    }
                    if (b2.n != -9223372036854775807L) {
                        if (intValue == -1) {
                            intValue = 0;
                        }
                        if (intValue < b16Var.size()) {
                            arrayList.addAll(b16Var.subList(intValue, b16Var.size()));
                        }
                    }
                    list = DesugarCollections.unmodifiableList(arrayList);
                } else {
                    bw4 bw4Var = b16.b;
                    list = zq9.e;
                }
                h07VarArr[i] = new bt5(j3, list);
            }
            i++;
            et5Var = this;
            gt5Var2 = gt5Var;
            z2 = false;
        }
        return h07VarArr;
    }

    public final int c(gt5 gt5Var) {
        b16 b16Var;
        int i = gt5Var.I;
        if (i != -1) {
            qt5 b = this.g.b(gt5Var.y, false);
            b.getClass();
            b16 b16Var2 = b.r;
            int i2 = (int) (gt5Var.s - b.k);
            if (i2 >= 0) {
                if (i2 < b16Var2.size()) {
                    b16Var = ((nt5) b16Var2.get(i2)).y;
                } else {
                    b16Var = b.s;
                }
                if (i < b16Var.size()) {
                    lt5 lt5Var = (lt5) b16Var.get(i);
                    if (lt5Var.y) {
                        return 0;
                    }
                    if (Objects.equals(Uri.parse(brf.c(b.a, lt5Var.a)), gt5Var.b.a)) {
                        return 1;
                    }
                    return 2;
                }
                return 2;
            }
            return 1;
        }
        return 1;
    }

    public final int d(long j, boolean z) {
        ne4 ne4Var = this.s;
        int length = ne4Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int j2 = ne4Var.j(i2);
            bu5[] bu5VarArr = this.e;
            hh3 hh3Var = this.g;
            if (z) {
                if (!ne4Var.a(i2, j) && !hh3Var.e(j, bu5VarArr[j2].b())) {
                }
                i++;
            } else {
                if (!ne4Var.a(i2, j) && !hh3Var.f(bu5VarArr[j2], j)) {
                }
                i++;
            }
        }
        return i;
    }

    public final android.util.Pair e(defpackage.gt5 r17, boolean r18, defpackage.qt5 r19, long r20, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.et5.e(gt5, boolean, qt5, long, long):android.util.Pair");
    }

    public final at5 g(Uri uri, int i, boolean z) {
        z05 z05Var = (z05) this.k.a;
        if (uri == null) {
            return null;
        }
        byte[] bArr = (byte[]) z05Var.remove(uri);
        if (bArr != null) {
            byte[] bArr2 = (byte[]) z05Var.put(uri, bArr);
            return null;
        }
        sc3 sc3Var = new sc3(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        ix4 ix4Var = this.f[i];
        int o = this.s.o();
        Object r = this.s.r();
        byte[] bArr3 = this.n;
        ?? hm2Var = new hm2(this.c, sc3Var, 3, ix4Var, o, r, -9223372036854775807L, -9223372036854775807L, null);
        if (bArr3 == null) {
            bArr3 = ayc.b;
        }
        hm2Var.s = bArr3;
        return hm2Var;
    }
}
