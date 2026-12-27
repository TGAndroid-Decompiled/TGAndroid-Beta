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
public final class vs5 {
    public final vg3 a;
    public final ec3 b;
    public final ec3 c;
    public final h35 d;
    public final st5[] e;
    public final cx4[] f;
    public final zg3 g;
    public final ws5 h;
    public final v5e i;
    public final List j;
    public final ex8 l;
    public boolean m;
    public ck0 o;
    public Uri p;
    public Uri q;
    public boolean r;
    public ge4 s;
    public final zo4 k = new zo4((byte) 3);
    public byte[] n = ghe.b;
    public long t = -9223372036854775807L;

    public vs5(vg3 vg3Var, zg3 zg3Var, st5[] st5VarArr, cx4[] cx4VarArr, xv6 xv6Var, w6e w6eVar, h35 h35Var, List list, ex8 ex8Var) {
        this.a = vg3Var;
        this.g = zg3Var;
        this.h = zg3Var.y;
        this.e = st5VarArr;
        this.f = cx4VarArr;
        this.d = h35Var;
        this.j = list;
        this.l = ex8Var;
        cc3 cc3Var = (cc3) xv6Var.a;
        ec3 createDataSource = cc3Var.createDataSource();
        this.b = createDataSource;
        if (w6eVar != null) {
            createDataSource.addTransferListener(w6eVar);
        }
        this.c = cc3Var.createDataSource();
        this.i = new v5e("", cx4VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < st5VarArr.length; i++) {
            if ((cx4VarArr[i].f & 16384) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        v5e v5eVar = this.i;
        int[] f = wxg.f(arrayList);
        ?? oj0Var = new oj0(0, v5eVar, f);
        oj0Var.h = oj0Var.e(v5eVar.d[f[0]]);
        this.s = oj0Var;
    }

    public static us5 f(ht5 ht5Var, long j, int i) {
        long j2 = ht5Var.k;
        t06 t06Var = ht5Var.s;
        int i2 = (int) (j - j2);
        t06 t06Var2 = ht5Var.r;
        if (i2 == t06Var2.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < t06Var.size()) {
                return new us5((ft5) t06Var.get(i), j, i);
            }
            return null;
        }
        et5 et5Var = (et5) t06Var2.get(i2);
        if (i == -1) {
            return new us5(et5Var, j, -1);
        }
        if (i < et5Var.y.size()) {
            return new us5((ft5) et5Var.y.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < t06Var2.size()) {
            return new us5((ft5) t06Var2.get(i3), j + 1, -1);
        }
        if (!t06Var.isEmpty()) {
            return new us5((ft5) t06Var.get(0), j + 1, 0);
        }
        return null;
    }

    public final hn6 a(Uri uri) {
        st5 st5Var;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        zg3 zg3Var = this.g;
        yg3 yg3Var = (yg3) zg3Var.d.get(uri);
        if (yg3Var != null) {
            st5Var = yg3Var.a;
        } else {
            st5Var = null;
        }
        st5Var.getClass();
        HashMap hashMap = st5Var.b;
        int size = hashMap.size();
        jee n = f16.q(hashMap.values()).n();
        boolean z = false;
        int i = 0;
        while (n.hasNext()) {
            if (zg3Var.e(elapsedRealtime, (Uri) n.next())) {
                i++;
            }
        }
        int length = this.s.length();
        ws5 ws5Var = this.h;
        if (ws5Var != null && ws5Var.k) {
            z = true;
        }
        boolean z2 = z;
        return new hn6(z2, size, i, length, d(elapsedRealtime, z2));
    }

    public final zz6[] b(xs5 xs5Var, long j) {
        int a;
        boolean z;
        List list;
        vs5 vs5Var = this;
        xs5 xs5Var2 = xs5Var;
        if (xs5Var2 == null) {
            a = -1;
        } else {
            a = vs5Var.i.a(xs5Var2.d);
        }
        int length = vs5Var.s.length();
        zz6[] zz6VarArr = new zz6[length];
        boolean z2 = false;
        int i = 0;
        while (i < length) {
            int j2 = vs5Var.s.j(i);
            Uri b = vs5Var.e[j2].b();
            zg3 zg3Var = vs5Var.g;
            if (!zg3Var.g(b)) {
                zz6VarArr[i] = zz6.z;
            } else {
                ht5 b2 = zg3Var.b(b, z2);
                b2.getClass();
                long j3 = b2.h - zg3Var.P;
                if (j2 != a) {
                    z = true;
                } else {
                    z = z2;
                }
                Pair e = vs5Var.e(xs5Var2, z, b2, j3, j);
                long longValue = ((Long) e.first).longValue();
                int intValue = ((Integer) e.second).intValue();
                long j4 = b2.k;
                t06 t06Var = b2.s;
                t06 t06Var2 = b2.r;
                int i2 = (int) (longValue - j4);
                if (i2 >= 0 && t06Var2.size() >= i2) {
                    ArrayList arrayList = new ArrayList();
                    if (i2 < t06Var2.size()) {
                        if (intValue != -1) {
                            et5 et5Var = (et5) t06Var2.get(i2);
                            if (intValue == 0) {
                                arrayList.add(et5Var);
                            } else if (intValue < et5Var.y.size()) {
                                t06 t06Var3 = et5Var.y;
                                arrayList.addAll(t06Var3.subList(intValue, t06Var3.size()));
                            }
                            i2++;
                        }
                        arrayList.addAll(t06Var2.subList(i2, t06Var2.size()));
                        intValue = 0;
                    }
                    if (b2.n != -9223372036854775807L) {
                        if (intValue == -1) {
                            intValue = 0;
                        }
                        if (intValue < t06Var.size()) {
                            arrayList.addAll(t06Var.subList(intValue, t06Var.size()));
                        }
                    }
                    list = DesugarCollections.unmodifiableList(arrayList);
                } else {
                    vv4 vv4Var = t06.b;
                    list = tq9.e;
                }
                zz6VarArr[i] = new ss5(j3, list);
            }
            i++;
            vs5Var = this;
            xs5Var2 = xs5Var;
            z2 = false;
        }
        return zz6VarArr;
    }

    public final int c(xs5 xs5Var) {
        t06 t06Var;
        int i = xs5Var.I;
        if (i != -1) {
            ht5 b = this.g.b(xs5Var.y, false);
            b.getClass();
            t06 t06Var2 = b.r;
            int i2 = (int) (xs5Var.s - b.k);
            if (i2 >= 0) {
                if (i2 < t06Var2.size()) {
                    t06Var = ((et5) t06Var2.get(i2)).y;
                } else {
                    t06Var = b.s;
                }
                if (i < t06Var.size()) {
                    ct5 ct5Var = (ct5) t06Var.get(i);
                    if (ct5Var.y) {
                        return 0;
                    }
                    if (Objects.equals(Uri.parse(oah.c(b.a, ct5Var.a)), xs5Var.b.a)) {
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
        ge4 ge4Var = this.s;
        int length = ge4Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int j2 = ge4Var.j(i2);
            st5[] st5VarArr = this.e;
            zg3 zg3Var = this.g;
            if (z) {
                if (!ge4Var.a(i2, j) && !zg3Var.e(j, st5VarArr[j2].b())) {
                }
                i++;
            } else {
                if (!ge4Var.a(i2, j) && !zg3Var.f(st5VarArr[j2], j)) {
                }
                i++;
            }
        }
        return i;
    }

    public final android.util.Pair e(defpackage.xs5 r17, boolean r18, defpackage.ht5 r19, long r20, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vs5.e(xs5, boolean, ht5, long, long):android.util.Pair");
    }

    public final rs5 g(Uri uri, int i, boolean z) {
        t05 t05Var = (t05) this.k.b;
        if (uri == null) {
            return null;
        }
        byte[] bArr = (byte[]) t05Var.remove(uri);
        if (bArr != null) {
            byte[] bArr2 = (byte[]) t05Var.put(uri, bArr);
            return null;
        }
        kc3 kc3Var = new kc3(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        cx4 cx4Var = this.f[i];
        int o = this.s.o();
        Object r = this.s.r();
        byte[] bArr3 = this.n;
        ?? yl2Var = new yl2(this.c, kc3Var, 3, cx4Var, o, r, -9223372036854775807L, -9223372036854775807L, null);
        if (bArr3 == null) {
            bArr3 = ghe.b;
        }
        yl2Var.s = bArr3;
        return yl2Var;
    }
}
