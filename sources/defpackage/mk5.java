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
public final class mk5 {
    public final hd3 a;
    public final g93 b;
    public final g93 c;
    public final ww4 d;
    public final kl5[] e;
    public final cr4[] f;
    public final ld3 g;
    public final ok5 h;
    public final q7c i;
    public final List j;
    public final nl8 l;
    public boolean m;
    public hi0 o;
    public Uri p;
    public Uri q;
    public boolean r;
    public f94 s;
    public final fj4 k = new fj4((byte) 3);
    public byte[] n = gic.b;
    public long t = -9223372036854775807L;

    public mk5(hd3 hd3Var, ld3 ld3Var, kl5[] kl5VarArr, cr4[] cr4VarArr, uu2 uu2Var, s8c s8cVar, ww4 ww4Var, List list, nl8 nl8Var) {
        this.a = hd3Var;
        this.g = ld3Var;
        this.h = ld3Var.y;
        this.e = kl5VarArr;
        this.f = cr4VarArr;
        this.d = ww4Var;
        this.j = list;
        this.l = nl8Var;
        e93 e93Var = (e93) uu2Var.a;
        g93 createDataSource = e93Var.createDataSource();
        this.b = createDataSource;
        if (s8cVar != null) {
            createDataSource.addTransferListener(s8cVar);
        }
        this.c = e93Var.createDataSource();
        this.i = new q7c("", cr4VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < kl5VarArr.length; i++) {
            if ((cr4VarArr[i].f & 16384) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        q7c q7cVar = this.i;
        int[] e = twe.e(arrayList);
        ?? th0Var = new th0(0, q7cVar, e);
        th0Var.h = th0Var.e(q7cVar.d[e[0]]);
        this.s = th0Var;
    }

    public static lk5 f(zk5 zk5Var, long j, int i) {
        long j2 = zk5Var.k;
        is5 is5Var = zk5Var.s;
        int i2 = (int) (j - j2);
        is5 is5Var2 = zk5Var.r;
        if (i2 == is5Var2.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < is5Var.size()) {
                return new lk5((xk5) is5Var.get(i), j, i);
            }
            return null;
        }
        wk5 wk5Var = (wk5) is5Var2.get(i2);
        if (i == -1) {
            return new lk5(wk5Var, j, -1);
        }
        if (i < wk5Var.y.size()) {
            return new lk5((xk5) wk5Var.y.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < is5Var2.size()) {
            return new lk5((xk5) is5Var2.get(i3), j + 1, -1);
        }
        if (!is5Var.isEmpty()) {
            return new lk5((xk5) is5Var.get(0), j + 1, 0);
        }
        return null;
    }

    public final fe6 a(Uri uri) {
        kl5 kl5Var;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ld3 ld3Var = this.g;
        kd3 kd3Var = (kd3) ld3Var.d.get(uri);
        if (kd3Var != null) {
            kl5Var = kd3Var.a;
        } else {
            kl5Var = null;
        }
        kl5Var.getClass();
        HashMap hashMap = kl5Var.b;
        int size = hashMap.size();
        ufc n = us5.q(hashMap.values()).n();
        boolean z = false;
        int i = 0;
        while (n.hasNext()) {
            if (ld3Var.e(elapsedRealtime, (Uri) n.next())) {
                i++;
            }
        }
        int length = this.s.length();
        ok5 ok5Var = this.h;
        if (ok5Var != null && ok5Var.k) {
            z = true;
        }
        boolean z2 = z;
        return new fe6(z2, size, i, length, d(elapsedRealtime, z2));
    }

    public final eq6[] b(pk5 pk5Var, long j) {
        int a;
        boolean z;
        List list;
        mk5 mk5Var = this;
        pk5 pk5Var2 = pk5Var;
        if (pk5Var2 == null) {
            a = -1;
        } else {
            a = mk5Var.i.a(pk5Var2.d);
        }
        int length = mk5Var.s.length();
        eq6[] eq6VarArr = new eq6[length];
        boolean z2 = false;
        int i = 0;
        while (i < length) {
            int j2 = mk5Var.s.j(i);
            Uri b = mk5Var.e[j2].b();
            ld3 ld3Var = mk5Var.g;
            if (!ld3Var.g(b)) {
                eq6VarArr[i] = eq6.z;
            } else {
                zk5 b2 = ld3Var.b(b, z2);
                b2.getClass();
                long j3 = b2.h - ld3Var.M;
                if (j2 != a) {
                    z = true;
                } else {
                    z = z2;
                }
                Pair e = mk5Var.e(pk5Var2, z, b2, j3, j);
                long longValue = ((Long) e.first).longValue();
                int intValue = ((Integer) e.second).intValue();
                long j4 = b2.k;
                is5 is5Var = b2.s;
                is5 is5Var2 = b2.r;
                int i2 = (int) (longValue - j4);
                if (i2 >= 0 && is5Var2.size() >= i2) {
                    ArrayList arrayList = new ArrayList();
                    if (i2 < is5Var2.size()) {
                        if (intValue != -1) {
                            wk5 wk5Var = (wk5) is5Var2.get(i2);
                            if (intValue == 0) {
                                arrayList.add(wk5Var);
                            } else if (intValue < wk5Var.y.size()) {
                                is5 is5Var3 = wk5Var.y;
                                arrayList.addAll(is5Var3.subList(intValue, is5Var3.size()));
                            }
                            i2++;
                        }
                        arrayList.addAll(is5Var2.subList(i2, is5Var2.size()));
                        intValue = 0;
                    }
                    if (b2.n != -9223372036854775807L) {
                        if (intValue == -1) {
                            intValue = 0;
                        }
                        if (intValue < is5Var.size()) {
                            arrayList.addAll(is5Var.subList(intValue, is5Var.size()));
                        }
                    }
                    list = DesugarCollections.unmodifiableList(arrayList);
                } else {
                    gs5 gs5Var = is5.b;
                    list = se9.e;
                }
                eq6VarArr[i] = new jk5(j3, list);
            }
            i++;
            mk5Var = this;
            pk5Var2 = pk5Var;
            z2 = false;
        }
        return eq6VarArr;
    }

    public final int c(pk5 pk5Var) {
        is5 is5Var;
        int i = pk5Var.F;
        if (i != -1) {
            zk5 b = this.g.b(pk5Var.y, false);
            b.getClass();
            is5 is5Var2 = b.r;
            int i2 = (int) (pk5Var.s - b.k);
            if (i2 >= 0) {
                if (i2 < is5Var2.size()) {
                    is5Var = ((wk5) is5Var2.get(i2)).y;
                } else {
                    is5Var = b.s;
                }
                if (i < is5Var.size()) {
                    uk5 uk5Var = (uk5) is5Var.get(i);
                    if (uk5Var.y) {
                        return 0;
                    }
                    if (Objects.equals(Uri.parse(z8f.c(b.a, uk5Var.a)), pk5Var.b.a)) {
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
        f94 f94Var = this.s;
        int length = f94Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int j2 = f94Var.j(i2);
            kl5[] kl5VarArr = this.e;
            ld3 ld3Var = this.g;
            if (z) {
                if (!f94Var.a(i2, j) && !ld3Var.e(j, kl5VarArr[j2].b())) {
                }
                i++;
            } else {
                if (!f94Var.a(i2, j) && !ld3Var.f(kl5VarArr[j2], j)) {
                }
                i++;
            }
        }
        return i;
    }

    public final android.util.Pair e(defpackage.pk5 r17, boolean r18, defpackage.zk5 r19, long r20, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mk5.e(pk5, boolean, zk5, long, long):android.util.Pair");
    }

    public final ik5 g(Uri uri, int i, boolean z) {
        iu4 iu4Var = (iu4) this.k.b;
        if (uri == null) {
            return null;
        }
        byte[] bArr = (byte[]) iu4Var.remove(uri);
        if (bArr != null) {
            byte[] bArr2 = (byte[]) iu4Var.put(uri, bArr);
            return null;
        }
        m93 m93Var = new m93(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        cr4 cr4Var = this.f[i];
        int o = this.s.o();
        Object r = this.s.r();
        byte[] bArr3 = this.n;
        ?? gj2Var = new gj2(this.c, m93Var, 3, cr4Var, o, r, -9223372036854775807L, -9223372036854775807L, null);
        if (bArr3 == null) {
            bArr3 = gic.b;
        }
        gj2Var.s = bArr3;
        return gj2Var;
    }
}
