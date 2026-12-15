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
public final class fn5 {
    public final ee3 a;
    public final ca3 b;
    public final ca3 c;
    public final nx8 d;
    public final co5[] e;
    public final is4[] f;
    public final ie3 g;
    public final gn5 h;
    public final dcc i;
    public final List j;
    public final fp8 l;
    public boolean m;
    public ti0 o;
    public Uri p;
    public Uri q;
    public boolean r;
    public da4 s;
    public final w64 k = new w64((byte) 4);
    public byte[] n = smc.b;
    public long t = -9223372036854775807L;

    public fn5(ee3 ee3Var, ie3 ie3Var, co5[] co5VarArr, is4[] is4VarArr, aj9 aj9Var, fdc fdcVar, nx8 nx8Var, List list, fp8 fp8Var) {
        this.a = ee3Var;
        this.g = ie3Var;
        this.h = ie3Var.y;
        this.e = co5VarArr;
        this.f = is4VarArr;
        this.d = nx8Var;
        this.j = list;
        this.l = fp8Var;
        aa3 aa3Var = (aa3) aj9Var.a;
        ca3 createDataSource = aa3Var.createDataSource();
        this.b = createDataSource;
        if (fdcVar != null) {
            createDataSource.addTransferListener(fdcVar);
        }
        this.c = aa3Var.createDataSource();
        this.i = new dcc("", is4VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < co5VarArr.length; i++) {
            if ((is4VarArr[i].f & 16384) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        dcc dccVar = this.i;
        int[] e = j1f.e(arrayList);
        ?? fi0Var = new fi0(0, dccVar, e);
        fi0Var.h = fi0Var.e(dccVar.d[e[0]]);
        this.s = fi0Var;
    }

    public static en5 f(rn5 rn5Var, long j, int i) {
        long j2 = rn5Var.k;
        bv5 bv5Var = rn5Var.s;
        int i2 = (int) (j - j2);
        bv5 bv5Var2 = rn5Var.r;
        if (i2 == bv5Var2.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < bv5Var.size()) {
                return new en5((pn5) bv5Var.get(i), j, i);
            }
            return null;
        }
        on5 on5Var = (on5) bv5Var2.get(i2);
        if (i == -1) {
            return new en5(on5Var, j, -1);
        }
        if (i < on5Var.y.size()) {
            return new en5((pn5) on5Var.y.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < bv5Var2.size()) {
            return new en5((pn5) bv5Var2.get(i3), j + 1, -1);
        }
        if (!bv5Var.isEmpty()) {
            return new en5((pn5) bv5Var.get(0), j + 1, 0);
        }
        return null;
    }

    public final bh6 a(Uri uri) {
        co5 co5Var;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ie3 ie3Var = this.g;
        he3 he3Var = (he3) ie3Var.d.get(uri);
        if (he3Var != null) {
            co5Var = he3Var.a;
        } else {
            co5Var = null;
        }
        co5Var.getClass();
        HashMap hashMap = co5Var.b;
        int size = hashMap.size();
        fkc n = nv5.q(hashMap.values()).n();
        boolean z = false;
        int i = 0;
        while (n.hasNext()) {
            if (ie3Var.e(elapsedRealtime, (Uri) n.next())) {
                i++;
            }
        }
        int length = this.s.length();
        gn5 gn5Var = this.h;
        if (gn5Var != null && gn5Var.k) {
            z = true;
        }
        boolean z2 = z;
        return new bh6(z2, size, i, length, d(elapsedRealtime, z2));
    }

    public final bt6[] b(hn5 hn5Var, long j) {
        int a;
        boolean z;
        List list;
        fn5 fn5Var = this;
        hn5 hn5Var2 = hn5Var;
        if (hn5Var2 == null) {
            a = -1;
        } else {
            a = fn5Var.i.a(hn5Var2.d);
        }
        int length = fn5Var.s.length();
        bt6[] bt6VarArr = new bt6[length];
        boolean z2 = false;
        int i = 0;
        while (i < length) {
            int j2 = fn5Var.s.j(i);
            Uri b = fn5Var.e[j2].b();
            ie3 ie3Var = fn5Var.g;
            if (!ie3Var.g(b)) {
                bt6VarArr[i] = bt6.z;
            } else {
                rn5 b2 = ie3Var.b(b, z2);
                b2.getClass();
                long j3 = b2.h - ie3Var.M;
                if (j2 != a) {
                    z = true;
                } else {
                    z = z2;
                }
                Pair e = fn5Var.e(hn5Var2, z, b2, j3, j);
                long longValue = ((Long) e.first).longValue();
                int intValue = ((Integer) e.second).intValue();
                long j4 = b2.k;
                bv5 bv5Var = b2.s;
                bv5 bv5Var2 = b2.r;
                int i2 = (int) (longValue - j4);
                if (i2 >= 0 && bv5Var2.size() >= i2) {
                    ArrayList arrayList = new ArrayList();
                    if (i2 < bv5Var2.size()) {
                        if (intValue != -1) {
                            on5 on5Var = (on5) bv5Var2.get(i2);
                            if (intValue == 0) {
                                arrayList.add(on5Var);
                            } else if (intValue < on5Var.y.size()) {
                                bv5 bv5Var3 = on5Var.y;
                                arrayList.addAll(bv5Var3.subList(intValue, bv5Var3.size()));
                            }
                            i2++;
                        }
                        arrayList.addAll(bv5Var2.subList(i2, bv5Var2.size()));
                        intValue = 0;
                    }
                    if (b2.n != -9223372036854775807L) {
                        if (intValue == -1) {
                            intValue = 0;
                        }
                        if (intValue < bv5Var.size()) {
                            arrayList.addAll(bv5Var.subList(intValue, bv5Var.size()));
                        }
                    }
                    list = DesugarCollections.unmodifiableList(arrayList);
                } else {
                    zu5 zu5Var = bv5.b;
                    list = li9.e;
                }
                bt6VarArr[i] = new cn5(j3, list);
            }
            i++;
            fn5Var = this;
            hn5Var2 = hn5Var;
            z2 = false;
        }
        return bt6VarArr;
    }

    public final int c(hn5 hn5Var) {
        bv5 bv5Var;
        int i = hn5Var.F;
        if (i != -1) {
            rn5 b = this.g.b(hn5Var.y, false);
            b.getClass();
            bv5 bv5Var2 = b.r;
            int i2 = (int) (hn5Var.s - b.k);
            if (i2 >= 0) {
                if (i2 < bv5Var2.size()) {
                    bv5Var = ((on5) bv5Var2.get(i2)).y;
                } else {
                    bv5Var = b.s;
                }
                if (i < bv5Var.size()) {
                    mn5 mn5Var = (mn5) bv5Var.get(i);
                    if (mn5Var.y) {
                        return 0;
                    }
                    if (Objects.equals(Uri.parse(sdf.c(b.a, mn5Var.a)), hn5Var.b.a)) {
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
            co5[] co5VarArr = this.e;
            ie3 ie3Var = this.g;
            if (z) {
                if (!da4Var.a(i2, j) && !ie3Var.e(j, co5VarArr[j2].b())) {
                }
                i++;
            } else {
                if (!da4Var.a(i2, j) && !ie3Var.f(co5VarArr[j2], j)) {
                }
                i++;
            }
        }
        return i;
    }

    public final android.util.Pair e(defpackage.hn5 r17, boolean r18, defpackage.rn5 r19, long r20, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fn5.e(hn5, boolean, rn5, long, long):android.util.Pair");
    }

    public final bn5 g(Uri uri, int i, boolean z) {
        sv4 sv4Var = (sv4) this.k.a;
        if (uri == null) {
            return null;
        }
        byte[] bArr = (byte[]) sv4Var.remove(uri);
        if (bArr != null) {
            byte[] bArr2 = (byte[]) sv4Var.put(uri, bArr);
            return null;
        }
        ia3 ia3Var = new ia3(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        is4 is4Var = this.f[i];
        int o = this.s.o();
        Object r = this.s.r();
        byte[] bArr3 = this.n;
        ?? bk2Var = new bk2(this.c, ia3Var, 3, is4Var, o, r, -9223372036854775807L, -9223372036854775807L, null);
        if (bArr3 == null) {
            bArr3 = smc.b;
        }
        bk2Var.s = bArr3;
        return bk2Var;
    }
}
