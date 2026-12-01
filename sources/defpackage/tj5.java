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
public final class tj5 {
    public final oc3 a;
    public final n83 b;
    public final n83 c;
    public final wm8 d;
    public final rk5[] e;
    public final kq4[] f;
    public final sc3 g;
    public final vj5 h;
    public final w6c i;
    public final List j;
    public final wk8 l;
    public boolean m;
    public uh0 o;
    public Uri p;
    public Uri q;
    public boolean r;
    public l84 s;
    public final mi4 k = new mi4((byte) 3);
    public byte[] n = jhc.b;
    public long t = -9223372036854775807L;

    public tj5(oc3 oc3Var, sc3 sc3Var, rk5[] rk5VarArr, kq4[] kq4VarArr, m25 m25Var, y7c y7cVar, wm8 wm8Var, List list, wk8 wk8Var) {
        this.a = oc3Var;
        this.g = sc3Var;
        this.h = sc3Var.y;
        this.e = rk5VarArr;
        this.f = kq4VarArr;
        this.d = wm8Var;
        this.j = list;
        this.l = wk8Var;
        l83 l83Var = (l83) m25Var.a;
        n83 createDataSource = l83Var.createDataSource();
        this.b = createDataSource;
        if (y7cVar != null) {
            createDataSource.addTransferListener(y7cVar);
        }
        this.c = l83Var.createDataSource();
        this.i = new w6c("", kq4VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < rk5VarArr.length; i++) {
            if ((kq4VarArr[i].f & 16384) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        w6c w6cVar = this.i;
        int[] e = vve.e(arrayList);
        ?? gh0Var = new gh0(0, w6cVar, e);
        gh0Var.h = gh0Var.e(w6cVar.d[e[0]]);
        this.s = gh0Var;
    }

    public static sj5 f(gk5 gk5Var, long j, int i) {
        long j2 = gk5Var.k;
        pr5 pr5Var = gk5Var.s;
        int i2 = (int) (j - j2);
        pr5 pr5Var2 = gk5Var.r;
        if (i2 == pr5Var2.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < pr5Var.size()) {
                return new sj5((ek5) pr5Var.get(i), j, i);
            }
            return null;
        }
        dk5 dk5Var = (dk5) pr5Var2.get(i2);
        if (i == -1) {
            return new sj5(dk5Var, j, -1);
        }
        if (i < dk5Var.y.size()) {
            return new sj5((ek5) dk5Var.y.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < pr5Var2.size()) {
            return new sj5((ek5) pr5Var2.get(i3), j + 1, -1);
        }
        if (!pr5Var.isEmpty()) {
            return new sj5((ek5) pr5Var.get(0), j + 1, 0);
        }
        return null;
    }

    public final md6 a(Uri uri) {
        rk5 rk5Var;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        sc3 sc3Var = this.g;
        rc3 rc3Var = (rc3) sc3Var.d.get(uri);
        if (rc3Var != null) {
            rk5Var = rc3Var.a;
        } else {
            rk5Var = null;
        }
        rk5Var.getClass();
        HashMap hashMap = rk5Var.b;
        int size = hashMap.size();
        yec n = bs5.q(hashMap.values()).n();
        boolean z = false;
        int i = 0;
        while (n.hasNext()) {
            if (sc3Var.e(elapsedRealtime, (Uri) n.next())) {
                i++;
            }
        }
        int length = this.s.length();
        vj5 vj5Var = this.h;
        if (vj5Var != null && vj5Var.k) {
            z = true;
        }
        boolean z2 = z;
        return new md6(z2, size, i, length, d(elapsedRealtime, z2));
    }

    public final mp6[] b(wj5 wj5Var, long j) {
        int a;
        boolean z;
        List list;
        tj5 tj5Var = this;
        wj5 wj5Var2 = wj5Var;
        if (wj5Var2 == null) {
            a = -1;
        } else {
            a = tj5Var.i.a(wj5Var2.d);
        }
        int length = tj5Var.s.length();
        mp6[] mp6VarArr = new mp6[length];
        boolean z2 = false;
        int i = 0;
        while (i < length) {
            int j2 = tj5Var.s.j(i);
            Uri b = tj5Var.e[j2].b();
            sc3 sc3Var = tj5Var.g;
            if (!sc3Var.g(b)) {
                mp6VarArr[i] = mp6.z;
            } else {
                gk5 b2 = sc3Var.b(b, z2);
                b2.getClass();
                long j3 = b2.h - sc3Var.M;
                if (j2 != a) {
                    z = true;
                } else {
                    z = z2;
                }
                Pair e = tj5Var.e(wj5Var2, z, b2, j3, j);
                long longValue = ((Long) e.first).longValue();
                int intValue = ((Integer) e.second).intValue();
                long j4 = b2.k;
                pr5 pr5Var = b2.s;
                pr5 pr5Var2 = b2.r;
                int i2 = (int) (longValue - j4);
                if (i2 >= 0 && pr5Var2.size() >= i2) {
                    ArrayList arrayList = new ArrayList();
                    if (i2 < pr5Var2.size()) {
                        if (intValue != -1) {
                            dk5 dk5Var = (dk5) pr5Var2.get(i2);
                            if (intValue == 0) {
                                arrayList.add(dk5Var);
                            } else if (intValue < dk5Var.y.size()) {
                                pr5 pr5Var3 = dk5Var.y;
                                arrayList.addAll(pr5Var3.subList(intValue, pr5Var3.size()));
                            }
                            i2++;
                        }
                        arrayList.addAll(pr5Var2.subList(i2, pr5Var2.size()));
                        intValue = 0;
                    }
                    if (b2.n != -9223372036854775807L) {
                        if (intValue == -1) {
                            intValue = 0;
                        }
                        if (intValue < pr5Var.size()) {
                            arrayList.addAll(pr5Var.subList(intValue, pr5Var.size()));
                        }
                    }
                    list = DesugarCollections.unmodifiableList(arrayList);
                } else {
                    nr5 nr5Var = pr5.b;
                    list = ce9.e;
                }
                mp6VarArr[i] = new qj5(j3, list);
            }
            i++;
            tj5Var = this;
            wj5Var2 = wj5Var;
            z2 = false;
        }
        return mp6VarArr;
    }

    public final int c(wj5 wj5Var) {
        pr5 pr5Var;
        int i = wj5Var.F;
        if (i != -1) {
            gk5 b = this.g.b(wj5Var.y, false);
            b.getClass();
            pr5 pr5Var2 = b.r;
            int i2 = (int) (wj5Var.s - b.k);
            if (i2 >= 0) {
                if (i2 < pr5Var2.size()) {
                    pr5Var = ((dk5) pr5Var2.get(i2)).y;
                } else {
                    pr5Var = b.s;
                }
                if (i < pr5Var.size()) {
                    bk5 bk5Var = (bk5) pr5Var.get(i);
                    if (bk5Var.y) {
                        return 0;
                    }
                    if (Objects.equals(Uri.parse(z7f.c(b.a, bk5Var.a)), wj5Var.b.a)) {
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
        l84 l84Var = this.s;
        int length = l84Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int j2 = l84Var.j(i2);
            rk5[] rk5VarArr = this.e;
            sc3 sc3Var = this.g;
            if (z) {
                if (!l84Var.a(i2, j) && !sc3Var.e(j, rk5VarArr[j2].b())) {
                }
                i++;
            } else {
                if (!l84Var.a(i2, j) && !sc3Var.f(rk5VarArr[j2], j)) {
                }
                i++;
            }
        }
        return i;
    }

    public final android.util.Pair e(defpackage.wj5 r17, boolean r18, defpackage.gk5 r19, long r20, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tj5.e(wj5, boolean, gk5, long, long):android.util.Pair");
    }

    public final pj5 g(Uri uri, int i, boolean z) {
        qt4 qt4Var = (qt4) this.k.b;
        if (uri == null) {
            return null;
        }
        byte[] bArr = (byte[]) qt4Var.remove(uri);
        if (bArr != null) {
            byte[] bArr2 = (byte[]) qt4Var.put(uri, bArr);
            return null;
        }
        t83 t83Var = new t83(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        kq4 kq4Var = this.f[i];
        int o = this.s.o();
        Object r = this.s.r();
        byte[] bArr3 = this.n;
        ?? ti2Var = new ti2(this.c, t83Var, 3, kq4Var, o, r, -9223372036854775807L, -9223372036854775807L, null);
        if (bArr3 == null) {
            bArr3 = jhc.b;
        }
        ti2Var.s = bArr3;
        return ti2Var;
    }
}
