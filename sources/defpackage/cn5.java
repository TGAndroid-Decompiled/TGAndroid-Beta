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
public final class cn5 {
    public final ee3 a;
    public final ca3 b;
    public final ca3 c;
    public final kx8 d;
    public final zn5[] e;
    public final hs4[] f;
    public final ie3 g;
    public final dn5 h;
    public final zbc i;
    public final List j;
    public final cp8 l;
    public boolean m;
    public ti0 o;
    public Uri p;
    public Uri q;
    public boolean r;
    public ca4 s;
    public final v64 k = new v64((byte) 4);
    public byte[] n = nmc.b;
    public long t = -9223372036854775807L;

    public cn5(ee3 ee3Var, ie3 ie3Var, zn5[] zn5VarArr, hs4[] hs4VarArr, xi9 xi9Var, bdc bdcVar, kx8 kx8Var, List list, cp8 cp8Var) {
        this.a = ee3Var;
        this.g = ie3Var;
        this.h = ie3Var.y;
        this.e = zn5VarArr;
        this.f = hs4VarArr;
        this.d = kx8Var;
        this.j = list;
        this.l = cp8Var;
        aa3 aa3Var = (aa3) xi9Var.a;
        ca3 createDataSource = aa3Var.createDataSource();
        this.b = createDataSource;
        if (bdcVar != null) {
            createDataSource.addTransferListener(bdcVar);
        }
        this.c = aa3Var.createDataSource();
        this.i = new zbc("", hs4VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < zn5VarArr.length; i++) {
            if ((hs4VarArr[i].f & 16384) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        zbc zbcVar = this.i;
        int[] e = f1f.e(arrayList);
        ?? fi0Var = new fi0(0, zbcVar, e);
        fi0Var.h = fi0Var.e(zbcVar.d[e[0]]);
        this.s = fi0Var;
    }

    public static bn5 f(on5 on5Var, long j, int i) {
        long j2 = on5Var.k;
        yu5 yu5Var = on5Var.s;
        int i2 = (int) (j - j2);
        yu5 yu5Var2 = on5Var.r;
        if (i2 == yu5Var2.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < yu5Var.size()) {
                return new bn5((mn5) yu5Var.get(i), j, i);
            }
            return null;
        }
        ln5 ln5Var = (ln5) yu5Var2.get(i2);
        if (i == -1) {
            return new bn5(ln5Var, j, -1);
        }
        if (i < ln5Var.y.size()) {
            return new bn5((mn5) ln5Var.y.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < yu5Var2.size()) {
            return new bn5((mn5) yu5Var2.get(i3), j + 1, -1);
        }
        if (!yu5Var.isEmpty()) {
            return new bn5((mn5) yu5Var.get(0), j + 1, 0);
        }
        return null;
    }

    public final yg6 a(Uri uri) {
        zn5 zn5Var;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ie3 ie3Var = this.g;
        he3 he3Var = (he3) ie3Var.d.get(uri);
        if (he3Var != null) {
            zn5Var = he3Var.a;
        } else {
            zn5Var = null;
        }
        zn5Var.getClass();
        HashMap hashMap = zn5Var.b;
        int size = hashMap.size();
        bkc n = kv5.q(hashMap.values()).n();
        boolean z = false;
        int i = 0;
        while (n.hasNext()) {
            if (ie3Var.e(elapsedRealtime, (Uri) n.next())) {
                i++;
            }
        }
        int length = this.s.length();
        dn5 dn5Var = this.h;
        if (dn5Var != null && dn5Var.k) {
            z = true;
        }
        boolean z2 = z;
        return new yg6(z2, size, i, length, d(elapsedRealtime, z2));
    }

    public final ys6[] b(en5 en5Var, long j) {
        int a;
        boolean z;
        List list;
        cn5 cn5Var = this;
        en5 en5Var2 = en5Var;
        if (en5Var2 == null) {
            a = -1;
        } else {
            a = cn5Var.i.a(en5Var2.d);
        }
        int length = cn5Var.s.length();
        ys6[] ys6VarArr = new ys6[length];
        boolean z2 = false;
        int i = 0;
        while (i < length) {
            int j2 = cn5Var.s.j(i);
            Uri b = cn5Var.e[j2].b();
            ie3 ie3Var = cn5Var.g;
            if (!ie3Var.g(b)) {
                ys6VarArr[i] = ys6.z;
            } else {
                on5 b2 = ie3Var.b(b, z2);
                b2.getClass();
                long j3 = b2.h - ie3Var.M;
                if (j2 != a) {
                    z = true;
                } else {
                    z = z2;
                }
                Pair e = cn5Var.e(en5Var2, z, b2, j3, j);
                long longValue = ((Long) e.first).longValue();
                int intValue = ((Integer) e.second).intValue();
                long j4 = b2.k;
                yu5 yu5Var = b2.s;
                yu5 yu5Var2 = b2.r;
                int i2 = (int) (longValue - j4);
                if (i2 >= 0 && yu5Var2.size() >= i2) {
                    ArrayList arrayList = new ArrayList();
                    if (i2 < yu5Var2.size()) {
                        if (intValue != -1) {
                            ln5 ln5Var = (ln5) yu5Var2.get(i2);
                            if (intValue == 0) {
                                arrayList.add(ln5Var);
                            } else if (intValue < ln5Var.y.size()) {
                                yu5 yu5Var3 = ln5Var.y;
                                arrayList.addAll(yu5Var3.subList(intValue, yu5Var3.size()));
                            }
                            i2++;
                        }
                        arrayList.addAll(yu5Var2.subList(i2, yu5Var2.size()));
                        intValue = 0;
                    }
                    if (b2.n != -9223372036854775807L) {
                        if (intValue == -1) {
                            intValue = 0;
                        }
                        if (intValue < yu5Var.size()) {
                            arrayList.addAll(yu5Var.subList(intValue, yu5Var.size()));
                        }
                    }
                    list = DesugarCollections.unmodifiableList(arrayList);
                } else {
                    wu5 wu5Var = yu5.b;
                    list = ii9.e;
                }
                ys6VarArr[i] = new zm5(j3, list);
            }
            i++;
            cn5Var = this;
            en5Var2 = en5Var;
            z2 = false;
        }
        return ys6VarArr;
    }

    public final int c(en5 en5Var) {
        yu5 yu5Var;
        int i = en5Var.F;
        if (i != -1) {
            on5 b = this.g.b(en5Var.y, false);
            b.getClass();
            yu5 yu5Var2 = b.r;
            int i2 = (int) (en5Var.s - b.k);
            if (i2 >= 0) {
                if (i2 < yu5Var2.size()) {
                    yu5Var = ((ln5) yu5Var2.get(i2)).y;
                } else {
                    yu5Var = b.s;
                }
                if (i < yu5Var.size()) {
                    jn5 jn5Var = (jn5) yu5Var.get(i);
                    if (jn5Var.y) {
                        return 0;
                    }
                    if (Objects.equals(Uri.parse(odf.c(b.a, jn5Var.a)), en5Var.b.a)) {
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
        ca4 ca4Var = this.s;
        int length = ca4Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int j2 = ca4Var.j(i2);
            zn5[] zn5VarArr = this.e;
            ie3 ie3Var = this.g;
            if (z) {
                if (!ca4Var.a(i2, j) && !ie3Var.e(j, zn5VarArr[j2].b())) {
                }
                i++;
            } else {
                if (!ca4Var.a(i2, j) && !ie3Var.f(zn5VarArr[j2], j)) {
                }
                i++;
            }
        }
        return i;
    }

    public final android.util.Pair e(defpackage.en5 r17, boolean r18, defpackage.on5 r19, long r20, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn5.e(en5, boolean, on5, long, long):android.util.Pair");
    }

    public final ym5 g(Uri uri, int i, boolean z) {
        pv4 pv4Var = (pv4) this.k.a;
        if (uri == null) {
            return null;
        }
        byte[] bArr = (byte[]) pv4Var.remove(uri);
        if (bArr != null) {
            byte[] bArr2 = (byte[]) pv4Var.put(uri, bArr);
            return null;
        }
        ia3 ia3Var = new ia3(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        hs4 hs4Var = this.f[i];
        int o = this.s.o();
        Object r = this.s.r();
        byte[] bArr3 = this.n;
        ?? bk2Var = new bk2(this.c, ia3Var, 3, hs4Var, o, r, -9223372036854775807L, -9223372036854775807L, null);
        if (bArr3 == null) {
            bArr3 = nmc.b;
        }
        bk2Var.s = bArr3;
        return bk2Var;
    }
}
