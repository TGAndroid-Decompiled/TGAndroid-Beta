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
public final class nk5 {
    public final hd3 a;
    public final g93 b;
    public final g93 c;
    public final xw4 d;
    public final ll5[] e;
    public final dr4[] f;
    public final ld3 g;
    public final pk5 h;
    public final r7c i;
    public final List j;
    public final ol8 l;
    public boolean m;
    public hi0 o;
    public Uri p;
    public Uri q;
    public boolean r;
    public f94 s;
    public final gj4 k = new gj4((byte) 3);
    public byte[] n = hic.b;
    public long t = -9223372036854775807L;

    public nk5(hd3 hd3Var, ld3 ld3Var, ll5[] ll5VarArr, dr4[] dr4VarArr, uu2 uu2Var, t8c t8cVar, xw4 xw4Var, List list, ol8 ol8Var) {
        this.a = hd3Var;
        this.g = ld3Var;
        this.h = ld3Var.y;
        this.e = ll5VarArr;
        this.f = dr4VarArr;
        this.d = xw4Var;
        this.j = list;
        this.l = ol8Var;
        e93 e93Var = (e93) uu2Var.a;
        g93 createDataSource = e93Var.createDataSource();
        this.b = createDataSource;
        if (t8cVar != null) {
            createDataSource.addTransferListener(t8cVar);
        }
        this.c = e93Var.createDataSource();
        this.i = new r7c("", dr4VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < ll5VarArr.length; i++) {
            if ((dr4VarArr[i].f & 16384) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        r7c r7cVar = this.i;
        int[] e = uwe.e(arrayList);
        ?? th0Var = new th0(0, r7cVar, e);
        th0Var.h = th0Var.e(r7cVar.d[e[0]]);
        this.s = th0Var;
    }

    public static mk5 f(al5 al5Var, long j, int i) {
        long j2 = al5Var.k;
        js5 js5Var = al5Var.s;
        int i2 = (int) (j - j2);
        js5 js5Var2 = al5Var.r;
        if (i2 == js5Var2.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < js5Var.size()) {
                return new mk5((yk5) js5Var.get(i), j, i);
            }
            return null;
        }
        xk5 xk5Var = (xk5) js5Var2.get(i2);
        if (i == -1) {
            return new mk5(xk5Var, j, -1);
        }
        if (i < xk5Var.y.size()) {
            return new mk5((yk5) xk5Var.y.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < js5Var2.size()) {
            return new mk5((yk5) js5Var2.get(i3), j + 1, -1);
        }
        if (!js5Var.isEmpty()) {
            return new mk5((yk5) js5Var.get(0), j + 1, 0);
        }
        return null;
    }

    public final ge6 a(Uri uri) {
        ll5 ll5Var;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ld3 ld3Var = this.g;
        kd3 kd3Var = (kd3) ld3Var.d.get(uri);
        if (kd3Var != null) {
            ll5Var = kd3Var.a;
        } else {
            ll5Var = null;
        }
        ll5Var.getClass();
        HashMap hashMap = ll5Var.b;
        int size = hashMap.size();
        vfc n = vs5.q(hashMap.values()).n();
        boolean z = false;
        int i = 0;
        while (n.hasNext()) {
            if (ld3Var.e(elapsedRealtime, (Uri) n.next())) {
                i++;
            }
        }
        int length = this.s.length();
        pk5 pk5Var = this.h;
        if (pk5Var != null && pk5Var.k) {
            z = true;
        }
        boolean z2 = z;
        return new ge6(z2, size, i, length, d(elapsedRealtime, z2));
    }

    public final fq6[] b(qk5 qk5Var, long j) {
        int a;
        boolean z;
        List list;
        nk5 nk5Var = this;
        qk5 qk5Var2 = qk5Var;
        if (qk5Var2 == null) {
            a = -1;
        } else {
            a = nk5Var.i.a(qk5Var2.d);
        }
        int length = nk5Var.s.length();
        fq6[] fq6VarArr = new fq6[length];
        boolean z2 = false;
        int i = 0;
        while (i < length) {
            int j2 = nk5Var.s.j(i);
            Uri b = nk5Var.e[j2].b();
            ld3 ld3Var = nk5Var.g;
            if (!ld3Var.g(b)) {
                fq6VarArr[i] = fq6.z;
            } else {
                al5 b2 = ld3Var.b(b, z2);
                b2.getClass();
                long j3 = b2.h - ld3Var.M;
                if (j2 != a) {
                    z = true;
                } else {
                    z = z2;
                }
                Pair e = nk5Var.e(qk5Var2, z, b2, j3, j);
                long longValue = ((Long) e.first).longValue();
                int intValue = ((Integer) e.second).intValue();
                long j4 = b2.k;
                js5 js5Var = b2.s;
                js5 js5Var2 = b2.r;
                int i2 = (int) (longValue - j4);
                if (i2 >= 0 && js5Var2.size() >= i2) {
                    ArrayList arrayList = new ArrayList();
                    if (i2 < js5Var2.size()) {
                        if (intValue != -1) {
                            xk5 xk5Var = (xk5) js5Var2.get(i2);
                            if (intValue == 0) {
                                arrayList.add(xk5Var);
                            } else if (intValue < xk5Var.y.size()) {
                                js5 js5Var3 = xk5Var.y;
                                arrayList.addAll(js5Var3.subList(intValue, js5Var3.size()));
                            }
                            i2++;
                        }
                        arrayList.addAll(js5Var2.subList(i2, js5Var2.size()));
                        intValue = 0;
                    }
                    if (b2.n != -9223372036854775807L) {
                        if (intValue == -1) {
                            intValue = 0;
                        }
                        if (intValue < js5Var.size()) {
                            arrayList.addAll(js5Var.subList(intValue, js5Var.size()));
                        }
                    }
                    list = DesugarCollections.unmodifiableList(arrayList);
                } else {
                    hs5 hs5Var = js5.b;
                    list = te9.e;
                }
                fq6VarArr[i] = new kk5(j3, list);
            }
            i++;
            nk5Var = this;
            qk5Var2 = qk5Var;
            z2 = false;
        }
        return fq6VarArr;
    }

    public final int c(qk5 qk5Var) {
        js5 js5Var;
        int i = qk5Var.F;
        if (i != -1) {
            al5 b = this.g.b(qk5Var.y, false);
            b.getClass();
            js5 js5Var2 = b.r;
            int i2 = (int) (qk5Var.s - b.k);
            if (i2 >= 0) {
                if (i2 < js5Var2.size()) {
                    js5Var = ((xk5) js5Var2.get(i2)).y;
                } else {
                    js5Var = b.s;
                }
                if (i < js5Var.size()) {
                    vk5 vk5Var = (vk5) js5Var.get(i);
                    if (vk5Var.y) {
                        return 0;
                    }
                    if (Objects.equals(Uri.parse(a9f.c(b.a, vk5Var.a)), qk5Var.b.a)) {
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
            ll5[] ll5VarArr = this.e;
            ld3 ld3Var = this.g;
            if (z) {
                if (!f94Var.a(i2, j) && !ld3Var.e(j, ll5VarArr[j2].b())) {
                }
                i++;
            } else {
                if (!f94Var.a(i2, j) && !ld3Var.f(ll5VarArr[j2], j)) {
                }
                i++;
            }
        }
        return i;
    }

    public final android.util.Pair e(defpackage.qk5 r17, boolean r18, defpackage.al5 r19, long r20, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nk5.e(qk5, boolean, al5, long, long):android.util.Pair");
    }

    public final jk5 g(Uri uri, int i, boolean z) {
        ju4 ju4Var = (ju4) this.k.b;
        if (uri == null) {
            return null;
        }
        byte[] bArr = (byte[]) ju4Var.remove(uri);
        if (bArr != null) {
            byte[] bArr2 = (byte[]) ju4Var.put(uri, bArr);
            return null;
        }
        m93 m93Var = new m93(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        dr4 dr4Var = this.f[i];
        int o = this.s.o();
        Object r = this.s.r();
        byte[] bArr3 = this.n;
        ?? gj2Var = new gj2(this.c, m93Var, 3, dr4Var, o, r, -9223372036854775807L, -9223372036854775807L, null);
        if (bArr3 == null) {
            bArr3 = hic.b;
        }
        gj2Var.s = bArr3;
        return gj2Var;
    }
}
