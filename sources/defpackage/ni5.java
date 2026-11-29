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
public final class ni5 {
    public final qc3 a;
    public final p83 b;
    public final p83 c;
    public final et8 d;
    public final kj5[] e;
    public final np4[] f;
    public final uc3 g;
    public final oi5 h;
    public final u4c i;
    public final List j;
    public final ti8 l;
    public boolean m;
    public ki0 o;
    public Uri p;
    public Uri q;
    public boolean r;
    public h84 s;
    public final a54 k = new a54((byte) 5);
    public byte[] n = ifc.b;
    public long t = -9223372036854775807L;

    public ni5(qc3 qc3Var, uc3 uc3Var, kj5[] kj5VarArr, np4[] np4VarArr, jcd jcdVar, w5c w5cVar, et8 et8Var, List list, ti8 ti8Var) {
        this.a = qc3Var;
        this.g = uc3Var;
        this.h = uc3Var.y;
        this.e = kj5VarArr;
        this.f = np4VarArr;
        this.d = et8Var;
        this.j = list;
        this.l = ti8Var;
        n83 n83Var = (n83) jcdVar.b;
        p83 createDataSource = n83Var.createDataSource();
        this.b = createDataSource;
        if (w5cVar != null) {
            createDataSource.addTransferListener(w5cVar);
        }
        this.c = n83Var.createDataSource();
        this.i = new u4c("", np4VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < kj5VarArr.length; i++) {
            if ((np4VarArr[i].f & 16384) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        u4c u4cVar = this.i;
        int[] e = ite.e(arrayList);
        ?? wh0Var = new wh0(0, u4cVar, e);
        wh0Var.h = wh0Var.e(u4cVar.d[e[0]]);
        this.s = wh0Var;
    }

    public static mi5 f(zi5 zi5Var, long j, int i) {
        long j2 = zi5Var.k;
        kq5 kq5Var = zi5Var.s;
        int i2 = (int) (j - j2);
        kq5 kq5Var2 = zi5Var.r;
        if (i2 == kq5Var2.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < kq5Var.size()) {
                return new mi5((xi5) kq5Var.get(i), j, i);
            }
            return null;
        }
        wi5 wi5Var = (wi5) kq5Var2.get(i2);
        if (i == -1) {
            return new mi5(wi5Var, j, -1);
        }
        if (i < wi5Var.y.size()) {
            return new mi5((xi5) wi5Var.y.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < kq5Var2.size()) {
            return new mi5((xi5) kq5Var2.get(i3), j + 1, -1);
        }
        if (!kq5Var.isEmpty()) {
            return new mi5((xi5) kq5Var.get(0), j + 1, 0);
        }
        return null;
    }

    public final fc6 a(Uri uri) {
        kj5 kj5Var;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        uc3 uc3Var = this.g;
        tc3 tc3Var = (tc3) uc3Var.d.get(uri);
        if (tc3Var != null) {
            kj5Var = tc3Var.a;
        } else {
            kj5Var = null;
        }
        kj5Var.getClass();
        HashMap hashMap = kj5Var.b;
        int size = hashMap.size();
        xcc n = wq5.q(hashMap.values()).n();
        boolean z = false;
        int i = 0;
        while (n.hasNext()) {
            if (uc3Var.e(elapsedRealtime, (Uri) n.next())) {
                i++;
            }
        }
        int length = this.s.length();
        oi5 oi5Var = this.h;
        if (oi5Var != null && oi5Var.k) {
            z = true;
        }
        boolean z2 = z;
        return new fc6(z2, size, i, length, d(elapsedRealtime, z2));
    }

    public final eo6[] b(pi5 pi5Var, long j) {
        int a;
        boolean z;
        List list;
        ni5 ni5Var = this;
        pi5 pi5Var2 = pi5Var;
        if (pi5Var2 == null) {
            a = -1;
        } else {
            a = ni5Var.i.a(pi5Var2.d);
        }
        int length = ni5Var.s.length();
        eo6[] eo6VarArr = new eo6[length];
        boolean z2 = false;
        int i = 0;
        while (i < length) {
            int j2 = ni5Var.s.j(i);
            Uri b = ni5Var.e[j2].b();
            uc3 uc3Var = ni5Var.g;
            if (!uc3Var.g(b)) {
                eo6VarArr[i] = eo6.z;
            } else {
                zi5 b2 = uc3Var.b(b, z2);
                b2.getClass();
                long j3 = b2.h - uc3Var.M;
                if (j2 != a) {
                    z = true;
                } else {
                    z = z2;
                }
                Pair e = ni5Var.e(pi5Var2, z, b2, j3, j);
                long longValue = ((Long) e.first).longValue();
                int intValue = ((Integer) e.second).intValue();
                long j4 = b2.k;
                kq5 kq5Var = b2.s;
                kq5 kq5Var2 = b2.r;
                int i2 = (int) (longValue - j4);
                if (i2 >= 0 && kq5Var2.size() >= i2) {
                    ArrayList arrayList = new ArrayList();
                    if (i2 < kq5Var2.size()) {
                        if (intValue != -1) {
                            wi5 wi5Var = (wi5) kq5Var2.get(i2);
                            if (intValue == 0) {
                                arrayList.add(wi5Var);
                            } else if (intValue < wi5Var.y.size()) {
                                kq5 kq5Var3 = wi5Var.y;
                                arrayList.addAll(kq5Var3.subList(intValue, kq5Var3.size()));
                            }
                            i2++;
                        }
                        arrayList.addAll(kq5Var2.subList(i2, kq5Var2.size()));
                        intValue = 0;
                    }
                    if (b2.n != -9223372036854775807L) {
                        if (intValue == -1) {
                            intValue = 0;
                        }
                        if (intValue < kq5Var.size()) {
                            arrayList.addAll(kq5Var.subList(intValue, kq5Var.size()));
                        }
                    }
                    list = DesugarCollections.unmodifiableList(arrayList);
                } else {
                    iq5 iq5Var = kq5.b;
                    list = bc9.e;
                }
                eo6VarArr[i] = new ki5(j3, list);
            }
            i++;
            ni5Var = this;
            pi5Var2 = pi5Var;
            z2 = false;
        }
        return eo6VarArr;
    }

    public final int c(pi5 pi5Var) {
        kq5 kq5Var;
        int i = pi5Var.F;
        if (i != -1) {
            zi5 b = this.g.b(pi5Var.y, false);
            b.getClass();
            kq5 kq5Var2 = b.r;
            int i2 = (int) (pi5Var.s - b.k);
            if (i2 >= 0) {
                if (i2 < kq5Var2.size()) {
                    kq5Var = ((wi5) kq5Var2.get(i2)).y;
                } else {
                    kq5Var = b.s;
                }
                if (i < kq5Var.size()) {
                    ui5 ui5Var = (ui5) kq5Var.get(i);
                    if (ui5Var.y) {
                        return 0;
                    }
                    if (Objects.equals(Uri.parse(n5f.c(b.a, ui5Var.a)), pi5Var.b.a)) {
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
        h84 h84Var = this.s;
        int length = h84Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int j2 = h84Var.j(i2);
            kj5[] kj5VarArr = this.e;
            uc3 uc3Var = this.g;
            if (z) {
                if (!h84Var.a(i2, j) && !uc3Var.e(j, kj5VarArr[j2].b())) {
                }
                i++;
            } else {
                if (!h84Var.a(i2, j) && !uc3Var.f(kj5VarArr[j2], j)) {
                }
                i++;
            }
        }
        return i;
    }

    public final android.util.Pair e(defpackage.pi5 r17, boolean r18, defpackage.zi5 r19, long r20, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ni5.e(pi5, boolean, zi5, long, long):android.util.Pair");
    }

    public final ji5 g(Uri uri, int i, boolean z) {
        ts4 ts4Var = (ts4) this.k.b;
        if (uri == null) {
            return null;
        }
        byte[] bArr = (byte[]) ts4Var.remove(uri);
        if (bArr != null) {
            byte[] bArr2 = (byte[]) ts4Var.put(uri, bArr);
            return null;
        }
        v83 v83Var = new v83(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        np4 np4Var = this.f[i];
        int o = this.s.o();
        Object r = this.s.r();
        byte[] bArr3 = this.n;
        ?? yi2Var = new yi2(this.c, v83Var, 3, np4Var, o, r, -9223372036854775807L, -9223372036854775807L, null);
        if (bArr3 == null) {
            bArr3 = ifc.b;
        }
        yi2Var.s = bArr3;
        return yi2Var;
    }
}
