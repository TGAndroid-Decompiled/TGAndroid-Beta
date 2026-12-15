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
public final class dn5 {
    public final ee3 a;
    public final ca3 b;
    public final ca3 c;
    public final lx8 d;
    public final ao5[] e;
    public final is4[] f;
    public final ie3 g;
    public final en5 h;
    public final bcc i;
    public final List j;
    public final dp8 l;
    public boolean m;
    public ti0 o;
    public Uri p;
    public Uri q;
    public boolean r;
    public da4 s;
    public final w64 k = new w64((byte) 4);
    public byte[] n = pmc.b;
    public long t = -9223372036854775807L;

    public dn5(ee3 ee3Var, ie3 ie3Var, ao5[] ao5VarArr, is4[] is4VarArr, yi9 yi9Var, ddc ddcVar, lx8 lx8Var, List list, dp8 dp8Var) {
        this.a = ee3Var;
        this.g = ie3Var;
        this.h = ie3Var.y;
        this.e = ao5VarArr;
        this.f = is4VarArr;
        this.d = lx8Var;
        this.j = list;
        this.l = dp8Var;
        aa3 aa3Var = (aa3) yi9Var.a;
        ca3 createDataSource = aa3Var.createDataSource();
        this.b = createDataSource;
        if (ddcVar != null) {
            createDataSource.addTransferListener(ddcVar);
        }
        this.c = aa3Var.createDataSource();
        this.i = new bcc("", is4VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < ao5VarArr.length; i++) {
            if ((is4VarArr[i].f & 16384) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        bcc bccVar = this.i;
        int[] e = h1f.e(arrayList);
        ?? fi0Var = new fi0(0, bccVar, e);
        fi0Var.h = fi0Var.e(bccVar.d[e[0]]);
        this.s = fi0Var;
    }

    public static cn5 f(pn5 pn5Var, long j, int i) {
        long j2 = pn5Var.k;
        zu5 zu5Var = pn5Var.s;
        int i2 = (int) (j - j2);
        zu5 zu5Var2 = pn5Var.r;
        if (i2 == zu5Var2.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < zu5Var.size()) {
                return new cn5((nn5) zu5Var.get(i), j, i);
            }
            return null;
        }
        mn5 mn5Var = (mn5) zu5Var2.get(i2);
        if (i == -1) {
            return new cn5(mn5Var, j, -1);
        }
        if (i < mn5Var.y.size()) {
            return new cn5((nn5) mn5Var.y.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < zu5Var2.size()) {
            return new cn5((nn5) zu5Var2.get(i3), j + 1, -1);
        }
        if (!zu5Var.isEmpty()) {
            return new cn5((nn5) zu5Var.get(0), j + 1, 0);
        }
        return null;
    }

    public final zg6 a(Uri uri) {
        ao5 ao5Var;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ie3 ie3Var = this.g;
        he3 he3Var = (he3) ie3Var.d.get(uri);
        if (he3Var != null) {
            ao5Var = he3Var.a;
        } else {
            ao5Var = null;
        }
        ao5Var.getClass();
        HashMap hashMap = ao5Var.b;
        int size = hashMap.size();
        dkc n = lv5.q(hashMap.values()).n();
        boolean z = false;
        int i = 0;
        while (n.hasNext()) {
            if (ie3Var.e(elapsedRealtime, (Uri) n.next())) {
                i++;
            }
        }
        int length = this.s.length();
        en5 en5Var = this.h;
        if (en5Var != null && en5Var.k) {
            z = true;
        }
        boolean z2 = z;
        return new zg6(z2, size, i, length, d(elapsedRealtime, z2));
    }

    public final zs6[] b(fn5 fn5Var, long j) {
        int a;
        boolean z;
        List list;
        dn5 dn5Var = this;
        fn5 fn5Var2 = fn5Var;
        if (fn5Var2 == null) {
            a = -1;
        } else {
            a = dn5Var.i.a(fn5Var2.d);
        }
        int length = dn5Var.s.length();
        zs6[] zs6VarArr = new zs6[length];
        boolean z2 = false;
        int i = 0;
        while (i < length) {
            int j2 = dn5Var.s.j(i);
            Uri b = dn5Var.e[j2].b();
            ie3 ie3Var = dn5Var.g;
            if (!ie3Var.g(b)) {
                zs6VarArr[i] = zs6.z;
            } else {
                pn5 b2 = ie3Var.b(b, z2);
                b2.getClass();
                long j3 = b2.h - ie3Var.M;
                if (j2 != a) {
                    z = true;
                } else {
                    z = z2;
                }
                Pair e = dn5Var.e(fn5Var2, z, b2, j3, j);
                long longValue = ((Long) e.first).longValue();
                int intValue = ((Integer) e.second).intValue();
                long j4 = b2.k;
                zu5 zu5Var = b2.s;
                zu5 zu5Var2 = b2.r;
                int i2 = (int) (longValue - j4);
                if (i2 >= 0 && zu5Var2.size() >= i2) {
                    ArrayList arrayList = new ArrayList();
                    if (i2 < zu5Var2.size()) {
                        if (intValue != -1) {
                            mn5 mn5Var = (mn5) zu5Var2.get(i2);
                            if (intValue == 0) {
                                arrayList.add(mn5Var);
                            } else if (intValue < mn5Var.y.size()) {
                                zu5 zu5Var3 = mn5Var.y;
                                arrayList.addAll(zu5Var3.subList(intValue, zu5Var3.size()));
                            }
                            i2++;
                        }
                        arrayList.addAll(zu5Var2.subList(i2, zu5Var2.size()));
                        intValue = 0;
                    }
                    if (b2.n != -9223372036854775807L) {
                        if (intValue == -1) {
                            intValue = 0;
                        }
                        if (intValue < zu5Var.size()) {
                            arrayList.addAll(zu5Var.subList(intValue, zu5Var.size()));
                        }
                    }
                    list = DesugarCollections.unmodifiableList(arrayList);
                } else {
                    xu5 xu5Var = zu5.b;
                    list = ji9.e;
                }
                zs6VarArr[i] = new an5(j3, list);
            }
            i++;
            dn5Var = this;
            fn5Var2 = fn5Var;
            z2 = false;
        }
        return zs6VarArr;
    }

    public final int c(fn5 fn5Var) {
        zu5 zu5Var;
        int i = fn5Var.F;
        if (i != -1) {
            pn5 b = this.g.b(fn5Var.y, false);
            b.getClass();
            zu5 zu5Var2 = b.r;
            int i2 = (int) (fn5Var.s - b.k);
            if (i2 >= 0) {
                if (i2 < zu5Var2.size()) {
                    zu5Var = ((mn5) zu5Var2.get(i2)).y;
                } else {
                    zu5Var = b.s;
                }
                if (i < zu5Var.size()) {
                    kn5 kn5Var = (kn5) zu5Var.get(i);
                    if (kn5Var.y) {
                        return 0;
                    }
                    if (Objects.equals(Uri.parse(qdf.c(b.a, kn5Var.a)), fn5Var.b.a)) {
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
        da4 da4Var = this.s;
        int length = da4Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int j2 = da4Var.j(i2);
            ao5[] ao5VarArr = this.e;
            ie3 ie3Var = this.g;
            if (z) {
                if (!da4Var.a(i2, j) && !ie3Var.e(j, ao5VarArr[j2].b())) {
                }
                i++;
            } else {
                if (!da4Var.a(i2, j) && !ie3Var.f(ao5VarArr[j2], j)) {
                }
                i++;
            }
        }
        return i;
    }

    public final android.util.Pair e(defpackage.fn5 r17, boolean r18, defpackage.pn5 r19, long r20, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dn5.e(fn5, boolean, pn5, long, long):android.util.Pair");
    }

    public final zm5 g(Uri uri, int i, boolean z) {
        qv4 qv4Var = (qv4) this.k.a;
        if (uri == null) {
            return null;
        }
        byte[] bArr = (byte[]) qv4Var.remove(uri);
        if (bArr != null) {
            byte[] bArr2 = (byte[]) qv4Var.put(uri, bArr);
            return null;
        }
        ia3 ia3Var = new ia3(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        is4 is4Var = this.f[i];
        int o = this.s.o();
        Object r = this.s.r();
        byte[] bArr3 = this.n;
        ?? bk2Var = new bk2(this.c, ia3Var, 3, is4Var, o, r, -9223372036854775807L, -9223372036854775807L, null);
        if (bArr3 == null) {
            bArr3 = pmc.b;
        }
        bk2Var.s = bArr3;
        return bk2Var;
    }
}
