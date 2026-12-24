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
public final class qn5 {
    public final yd3 a;
    public final x93 b;
    public final x93 c;
    public final wh8 d;
    public final no5[] e;
    public final is4[] f;
    public final de3 g;
    public final rn5 h;
    public final sec i;
    public final List j;
    public final vq8 l;
    public boolean m;
    public ti0 o;
    public Uri p;
    public Uri q;
    public boolean r;
    public aa4 s;
    public final zd3 k = new zd3((byte) 9);
    public byte[] n = spc.b;
    public long t = -9223372036854775807L;

    public qn5(yd3 yd3Var, de3 de3Var, no5[] no5VarArr, is4[] is4VarArr, mnd mndVar, ufc ufcVar, wh8 wh8Var, List list, vq8 vq8Var) {
        this.a = yd3Var;
        this.g = de3Var;
        this.h = de3Var.y;
        this.e = no5VarArr;
        this.f = is4VarArr;
        this.d = wh8Var;
        this.j = list;
        this.l = vq8Var;
        v93 v93Var = (v93) mndVar.b;
        x93 createDataSource = v93Var.createDataSource();
        this.b = createDataSource;
        if (ufcVar != null) {
            createDataSource.addTransferListener(ufcVar);
        }
        this.c = v93Var.createDataSource();
        this.i = new sec("", is4VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < no5VarArr.length; i++) {
            if ((is4VarArr[i].f & 16384) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        sec secVar = this.i;
        int[] e = p4f.e(arrayList);
        ?? fi0Var = new fi0(0, secVar, e);
        fi0Var.h = fi0Var.e(secVar.d[e[0]]);
        this.s = fi0Var;
    }

    public static pn5 f(co5 co5Var, long j, int i) {
        long j2 = co5Var.k;
        lv5 lv5Var = co5Var.s;
        int i2 = (int) (j - j2);
        lv5 lv5Var2 = co5Var.r;
        if (i2 == lv5Var2.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < lv5Var.size()) {
                return new pn5((ao5) lv5Var.get(i), j, i);
            }
            return null;
        }
        zn5 zn5Var = (zn5) lv5Var2.get(i2);
        if (i == -1) {
            return new pn5(zn5Var, j, -1);
        }
        if (i < zn5Var.y.size()) {
            return new pn5((ao5) zn5Var.y.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < lv5Var2.size()) {
            return new pn5((ao5) lv5Var2.get(i3), j + 1, -1);
        }
        if (!lv5Var.isEmpty()) {
            return new pn5((ao5) lv5Var.get(0), j + 1, 0);
        }
        return null;
    }

    public final nh6 a(Uri uri) {
        no5 no5Var;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        de3 de3Var = this.g;
        ce3 ce3Var = (ce3) de3Var.d.get(uri);
        if (ce3Var != null) {
            no5Var = ce3Var.a;
        } else {
            no5Var = null;
        }
        no5Var.getClass();
        HashMap hashMap = no5Var.b;
        int size = hashMap.size();
        xmc n = xv5.q(hashMap.values()).n();
        boolean z = false;
        int i = 0;
        while (n.hasNext()) {
            if (de3Var.f(elapsedRealtime, (Uri) n.next())) {
                i++;
            }
        }
        int length = this.s.length();
        rn5 rn5Var = this.h;
        if (rn5Var != null && rn5Var.k) {
            z = true;
        }
        boolean z2 = z;
        return new nh6(z2, size, i, length, d(elapsedRealtime, z2));
    }

    public final du6[] b(sn5 sn5Var, long j) {
        int a;
        boolean z;
        List list;
        qn5 qn5Var = this;
        sn5 sn5Var2 = sn5Var;
        if (sn5Var2 == null) {
            a = -1;
        } else {
            a = qn5Var.i.a(sn5Var2.d);
        }
        int length = qn5Var.s.length();
        du6[] du6VarArr = new du6[length];
        boolean z2 = false;
        int i = 0;
        while (i < length) {
            int j2 = qn5Var.s.j(i);
            Uri b = qn5Var.e[j2].b();
            de3 de3Var = qn5Var.g;
            if (!de3Var.h(b)) {
                du6VarArr[i] = du6.z;
            } else {
                co5 b2 = de3Var.b(b, z2);
                b2.getClass();
                long j3 = b2.h - de3Var.M;
                if (j2 != a) {
                    z = true;
                } else {
                    z = z2;
                }
                Pair e = qn5Var.e(sn5Var2, z, b2, j3, j);
                long longValue = ((Long) e.first).longValue();
                int intValue = ((Integer) e.second).intValue();
                long j4 = b2.k;
                lv5 lv5Var = b2.s;
                lv5 lv5Var2 = b2.r;
                int i2 = (int) (longValue - j4);
                if (i2 >= 0 && lv5Var2.size() >= i2) {
                    ArrayList arrayList = new ArrayList();
                    if (i2 < lv5Var2.size()) {
                        if (intValue != -1) {
                            zn5 zn5Var = (zn5) lv5Var2.get(i2);
                            if (intValue == 0) {
                                arrayList.add(zn5Var);
                            } else if (intValue < zn5Var.y.size()) {
                                lv5 lv5Var3 = zn5Var.y;
                                arrayList.addAll(lv5Var3.subList(intValue, lv5Var3.size()));
                            }
                            i2++;
                        }
                        arrayList.addAll(lv5Var2.subList(i2, lv5Var2.size()));
                        intValue = 0;
                    }
                    if (b2.n != -9223372036854775807L) {
                        if (intValue == -1) {
                            intValue = 0;
                        }
                        if (intValue < lv5Var.size()) {
                            arrayList.addAll(lv5Var.subList(intValue, lv5Var.size()));
                        }
                    }
                    list = DesugarCollections.unmodifiableList(arrayList);
                } else {
                    jv5 jv5Var = lv5.b;
                    list = gk9.e;
                }
                du6VarArr[i] = new nn5(j3, list);
            }
            i++;
            qn5Var = this;
            sn5Var2 = sn5Var;
            z2 = false;
        }
        return du6VarArr;
    }

    public final int c(sn5 sn5Var) {
        lv5 lv5Var;
        int i = sn5Var.F;
        if (i != -1) {
            co5 b = this.g.b(sn5Var.y, false);
            b.getClass();
            lv5 lv5Var2 = b.r;
            int i2 = (int) (sn5Var.s - b.k);
            if (i2 >= 0) {
                if (i2 < lv5Var2.size()) {
                    lv5Var = ((zn5) lv5Var2.get(i2)).y;
                } else {
                    lv5Var = b.s;
                }
                if (i < lv5Var.size()) {
                    xn5 xn5Var = (xn5) lv5Var.get(i);
                    if (xn5Var.y) {
                        return 0;
                    }
                    if (Objects.equals(Uri.parse(ygf.c(b.a, xn5Var.a)), sn5Var.b.a)) {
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
        aa4 aa4Var = this.s;
        int length = aa4Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int j2 = aa4Var.j(i2);
            no5[] no5VarArr = this.e;
            de3 de3Var = this.g;
            if (z) {
                if (!aa4Var.a(i2, j) && !de3Var.f(j, no5VarArr[j2].b())) {
                }
                i++;
            } else {
                if (!aa4Var.a(i2, j) && !de3Var.g(no5VarArr[j2], j)) {
                }
                i++;
            }
        }
        return i;
    }

    public final android.util.Pair e(defpackage.sn5 r17, boolean r18, defpackage.co5 r19, long r20, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qn5.e(sn5, boolean, co5, long, long):android.util.Pair");
    }

    public final mn5 g(Uri uri, int i, boolean z) {
        xv4 xv4Var = (xv4) this.k.a;
        if (uri == null) {
            return null;
        }
        byte[] bArr = (byte[]) xv4Var.remove(uri);
        if (bArr != null) {
            byte[] bArr2 = (byte[]) xv4Var.put(uri, bArr);
            return null;
        }
        da3 da3Var = new da3(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        is4 is4Var = this.f[i];
        int o = this.s.o();
        Object r = this.s.r();
        byte[] bArr3 = this.n;
        ?? bk2Var = new bk2(this.c, da3Var, 3, is4Var, o, r, -9223372036854775807L, -9223372036854775807L, null);
        if (bArr3 == null) {
            bArr3 = spc.b;
        }
        bk2Var.s = bArr3;
        return bk2Var;
    }
}
