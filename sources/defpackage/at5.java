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
public final class at5 {
    public final bh3 a;
    public final kc3 b;
    public final kc3 c;
    public final ef9 d;
    public final xt5[] e;
    public final gx4[] f;
    public final fh3 g;
    public final bt5 h;
    public final hlc i;
    public final List j;
    public final jw8 l;
    public boolean m;
    public fk0 o;
    public Uri p;
    public Uri q;
    public boolean r;
    public le4 s;
    public final ci3 k = new ci3((byte) 8);
    public byte[] n = swc.b;
    public long t = -9223372036854775807L;

    public at5(bh3 bh3Var, fh3 fh3Var, xt5[] xt5VarArr, gx4[] gx4VarArr, ob5 ob5Var, kmc kmcVar, ef9 ef9Var, List list, jw8 jw8Var) {
        this.a = bh3Var;
        this.g = fh3Var;
        this.h = fh3Var.y;
        this.e = xt5VarArr;
        this.f = gx4VarArr;
        this.d = ef9Var;
        this.j = list;
        this.l = jw8Var;
        ic3 ic3Var = (ic3) ob5Var.a;
        kc3 createDataSource = ic3Var.createDataSource();
        this.b = createDataSource;
        if (kmcVar != null) {
            createDataSource.addTransferListener(kmcVar);
        }
        this.c = ic3Var.createDataSource();
        this.i = new hlc("", gx4VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < xt5VarArr.length; i++) {
            if ((gx4VarArr[i].f & 16384) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        hlc hlcVar = this.i;
        int[] f = hdf.f(arrayList);
        ?? rj0Var = new rj0(0, hlcVar, f);
        rj0Var.h = rj0Var.e(hlcVar.d[f[0]]);
        this.s = rj0Var;
    }

    public static zs5 f(mt5 mt5Var, long j, int i) {
        long j2 = mt5Var.k;
        x06 x06Var = mt5Var.s;
        int i2 = (int) (j - j2);
        x06 x06Var2 = mt5Var.r;
        if (i2 == x06Var2.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < x06Var.size()) {
                return new zs5((kt5) x06Var.get(i), j, i);
            }
            return null;
        }
        jt5 jt5Var = (jt5) x06Var2.get(i2);
        if (i == -1) {
            return new zs5(jt5Var, j, -1);
        }
        if (i < jt5Var.y.size()) {
            return new zs5((kt5) jt5Var.y.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < x06Var2.size()) {
            return new zs5((kt5) x06Var2.get(i3), j + 1, -1);
        }
        if (!x06Var.isEmpty()) {
            return new zs5((kt5) x06Var.get(0), j + 1, 0);
        }
        return null;
    }

    public final ln6 a(Uri uri) {
        xt5 xt5Var;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        fh3 fh3Var = this.g;
        eh3 eh3Var = (eh3) fh3Var.d.get(uri);
        if (eh3Var != null) {
            xt5Var = eh3Var.a;
        } else {
            xt5Var = null;
        }
        xt5Var.getClass();
        HashMap hashMap = xt5Var.b;
        int size = hashMap.size();
        wtc n = j16.q(hashMap.values()).n();
        boolean z = false;
        int i = 0;
        while (n.hasNext()) {
            if (fh3Var.e(elapsedRealtime, (Uri) n.next())) {
                i++;
            }
        }
        int length = this.s.length();
        bt5 bt5Var = this.h;
        if (bt5Var != null && bt5Var.k) {
            z = true;
        }
        boolean z2 = z;
        return new ln6(z2, size, i, length, d(elapsedRealtime, z2));
    }

    public final sz6[] b(ct5 ct5Var, long j) {
        int a;
        boolean z;
        List list;
        at5 at5Var = this;
        ct5 ct5Var2 = ct5Var;
        if (ct5Var2 == null) {
            a = -1;
        } else {
            a = at5Var.i.a(ct5Var2.d);
        }
        int length = at5Var.s.length();
        sz6[] sz6VarArr = new sz6[length];
        boolean z2 = false;
        int i = 0;
        while (i < length) {
            int j2 = at5Var.s.j(i);
            Uri b = at5Var.e[j2].b();
            fh3 fh3Var = at5Var.g;
            if (!fh3Var.g(b)) {
                sz6VarArr[i] = sz6.z;
            } else {
                mt5 b2 = fh3Var.b(b, z2);
                b2.getClass();
                long j3 = b2.h - fh3Var.P;
                if (j2 != a) {
                    z = true;
                } else {
                    z = z2;
                }
                Pair e = at5Var.e(ct5Var2, z, b2, j3, j);
                long longValue = ((Long) e.first).longValue();
                int intValue = ((Integer) e.second).intValue();
                long j4 = b2.k;
                x06 x06Var = b2.s;
                x06 x06Var2 = b2.r;
                int i2 = (int) (longValue - j4);
                if (i2 >= 0 && x06Var2.size() >= i2) {
                    ArrayList arrayList = new ArrayList();
                    if (i2 < x06Var2.size()) {
                        if (intValue != -1) {
                            jt5 jt5Var = (jt5) x06Var2.get(i2);
                            if (intValue == 0) {
                                arrayList.add(jt5Var);
                            } else if (intValue < jt5Var.y.size()) {
                                x06 x06Var3 = jt5Var.y;
                                arrayList.addAll(x06Var3.subList(intValue, x06Var3.size()));
                            }
                            i2++;
                        }
                        arrayList.addAll(x06Var2.subList(i2, x06Var2.size()));
                        intValue = 0;
                    }
                    if (b2.n != -9223372036854775807L) {
                        if (intValue == -1) {
                            intValue = 0;
                        }
                        if (intValue < x06Var.size()) {
                            arrayList.addAll(x06Var.subList(intValue, x06Var.size()));
                        }
                    }
                    list = DesugarCollections.unmodifiableList(arrayList);
                } else {
                    zv4 zv4Var = x06.b;
                    list = zp9.e;
                }
                sz6VarArr[i] = new xs5(j3, list);
            }
            i++;
            at5Var = this;
            ct5Var2 = ct5Var;
            z2 = false;
        }
        return sz6VarArr;
    }

    public final int c(ct5 ct5Var) {
        x06 x06Var;
        int i = ct5Var.I;
        if (i != -1) {
            mt5 b = this.g.b(ct5Var.y, false);
            b.getClass();
            x06 x06Var2 = b.r;
            int i2 = (int) (ct5Var.s - b.k);
            if (i2 >= 0) {
                if (i2 < x06Var2.size()) {
                    x06Var = ((jt5) x06Var2.get(i2)).y;
                } else {
                    x06Var = b.s;
                }
                if (i < x06Var.size()) {
                    ht5 ht5Var = (ht5) x06Var.get(i);
                    if (ht5Var.y) {
                        return 0;
                    }
                    if (Objects.equals(Uri.parse(tpf.c(b.a, ht5Var.a)), ct5Var.b.a)) {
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
        le4 le4Var = this.s;
        int length = le4Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int j2 = le4Var.j(i2);
            xt5[] xt5VarArr = this.e;
            fh3 fh3Var = this.g;
            if (z) {
                if (!le4Var.a(i2, j) && !fh3Var.e(j, xt5VarArr[j2].b())) {
                }
                i++;
            } else {
                if (!le4Var.a(i2, j) && !fh3Var.f(xt5VarArr[j2], j)) {
                }
                i++;
            }
        }
        return i;
    }

    public final android.util.Pair e(defpackage.ct5 r17, boolean r18, defpackage.mt5 r19, long r20, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.at5.e(ct5, boolean, mt5, long, long):android.util.Pair");
    }

    public final ws5 g(Uri uri, int i, boolean z) {
        x05 x05Var = (x05) this.k.a;
        if (uri == null) {
            return null;
        }
        byte[] bArr = (byte[]) x05Var.remove(uri);
        if (bArr != null) {
            byte[] bArr2 = (byte[]) x05Var.put(uri, bArr);
            return null;
        }
        qc3 qc3Var = new qc3(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        gx4 gx4Var = this.f[i];
        int o = this.s.o();
        Object r = this.s.r();
        byte[] bArr3 = this.n;
        ?? fm2Var = new fm2(this.c, qc3Var, 3, gx4Var, o, r, -9223372036854775807L, -9223372036854775807L, null);
        if (bArr3 == null) {
            bArr3 = swc.b;
        }
        fm2Var.s = bArr3;
        return fm2Var;
    }
}
