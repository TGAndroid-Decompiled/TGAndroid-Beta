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
public final class sj5 {
    public final oc3 a;
    public final n83 b;
    public final n83 c;
    public final tm8 d;
    public final qk5[] e;
    public final jq4[] f;
    public final sc3 g;
    public final uj5 h;
    public final t6c i;
    public final List j;
    public final uk8 l;
    public boolean m;
    public uh0 o;
    public Uri p;
    public Uri q;
    public boolean r;
    public k84 s;
    public final li4 k = new li4((byte) 3);
    public byte[] n = ghc.b;
    public long t = -9223372036854775807L;

    public sj5(oc3 oc3Var, sc3 sc3Var, qk5[] qk5VarArr, jq4[] jq4VarArr, l25 l25Var, v7c v7cVar, tm8 tm8Var, List list, uk8 uk8Var) {
        this.a = oc3Var;
        this.g = sc3Var;
        this.h = sc3Var.y;
        this.e = qk5VarArr;
        this.f = jq4VarArr;
        this.d = tm8Var;
        this.j = list;
        this.l = uk8Var;
        l83 l83Var = (l83) l25Var.a;
        n83 createDataSource = l83Var.createDataSource();
        this.b = createDataSource;
        if (v7cVar != null) {
            createDataSource.addTransferListener(v7cVar);
        }
        this.c = l83Var.createDataSource();
        this.i = new t6c("", jq4VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < qk5VarArr.length; i++) {
            if ((jq4VarArr[i].f & 16384) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        t6c t6cVar = this.i;
        int[] e = sve.e(arrayList);
        ?? gh0Var = new gh0(0, t6cVar, e);
        gh0Var.h = gh0Var.e(t6cVar.d[e[0]]);
        this.s = gh0Var;
    }

    public static rj5 f(fk5 fk5Var, long j, int i) {
        long j2 = fk5Var.k;
        or5 or5Var = fk5Var.s;
        int i2 = (int) (j - j2);
        or5 or5Var2 = fk5Var.r;
        if (i2 == or5Var2.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < or5Var.size()) {
                return new rj5((dk5) or5Var.get(i), j, i);
            }
            return null;
        }
        ck5 ck5Var = (ck5) or5Var2.get(i2);
        if (i == -1) {
            return new rj5(ck5Var, j, -1);
        }
        if (i < ck5Var.y.size()) {
            return new rj5((dk5) ck5Var.y.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < or5Var2.size()) {
            return new rj5((dk5) or5Var2.get(i3), j + 1, -1);
        }
        if (!or5Var.isEmpty()) {
            return new rj5((dk5) or5Var.get(0), j + 1, 0);
        }
        return null;
    }

    public final ld6 a(Uri uri) {
        qk5 qk5Var;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        sc3 sc3Var = this.g;
        rc3 rc3Var = (rc3) sc3Var.d.get(uri);
        if (rc3Var != null) {
            qk5Var = rc3Var.a;
        } else {
            qk5Var = null;
        }
        qk5Var.getClass();
        HashMap hashMap = qk5Var.b;
        int size = hashMap.size();
        vec n = as5.q(hashMap.values()).n();
        boolean z = false;
        int i = 0;
        while (n.hasNext()) {
            if (sc3Var.e(elapsedRealtime, (Uri) n.next())) {
                i++;
            }
        }
        int length = this.s.length();
        uj5 uj5Var = this.h;
        if (uj5Var != null && uj5Var.k) {
            z = true;
        }
        boolean z2 = z;
        return new ld6(z2, size, i, length, d(elapsedRealtime, z2));
    }

    public final lp6[] b(vj5 vj5Var, long j) {
        int a;
        boolean z;
        List list;
        sj5 sj5Var = this;
        vj5 vj5Var2 = vj5Var;
        if (vj5Var2 == null) {
            a = -1;
        } else {
            a = sj5Var.i.a(vj5Var2.d);
        }
        int length = sj5Var.s.length();
        lp6[] lp6VarArr = new lp6[length];
        boolean z2 = false;
        int i = 0;
        while (i < length) {
            int j2 = sj5Var.s.j(i);
            Uri b = sj5Var.e[j2].b();
            sc3 sc3Var = sj5Var.g;
            if (!sc3Var.g(b)) {
                lp6VarArr[i] = lp6.z;
            } else {
                fk5 b2 = sc3Var.b(b, z2);
                b2.getClass();
                long j3 = b2.h - sc3Var.M;
                if (j2 != a) {
                    z = true;
                } else {
                    z = z2;
                }
                Pair e = sj5Var.e(vj5Var2, z, b2, j3, j);
                long longValue = ((Long) e.first).longValue();
                int intValue = ((Integer) e.second).intValue();
                long j4 = b2.k;
                or5 or5Var = b2.s;
                or5 or5Var2 = b2.r;
                int i2 = (int) (longValue - j4);
                if (i2 >= 0 && or5Var2.size() >= i2) {
                    ArrayList arrayList = new ArrayList();
                    if (i2 < or5Var2.size()) {
                        if (intValue != -1) {
                            ck5 ck5Var = (ck5) or5Var2.get(i2);
                            if (intValue == 0) {
                                arrayList.add(ck5Var);
                            } else if (intValue < ck5Var.y.size()) {
                                or5 or5Var3 = ck5Var.y;
                                arrayList.addAll(or5Var3.subList(intValue, or5Var3.size()));
                            }
                            i2++;
                        }
                        arrayList.addAll(or5Var2.subList(i2, or5Var2.size()));
                        intValue = 0;
                    }
                    if (b2.n != -9223372036854775807L) {
                        if (intValue == -1) {
                            intValue = 0;
                        }
                        if (intValue < or5Var.size()) {
                            arrayList.addAll(or5Var.subList(intValue, or5Var.size()));
                        }
                    }
                    list = DesugarCollections.unmodifiableList(arrayList);
                } else {
                    mr5 mr5Var = or5.b;
                    list = zd9.e;
                }
                lp6VarArr[i] = new pj5(j3, list);
            }
            i++;
            sj5Var = this;
            vj5Var2 = vj5Var;
            z2 = false;
        }
        return lp6VarArr;
    }

    public final int c(vj5 vj5Var) {
        or5 or5Var;
        int i = vj5Var.F;
        if (i != -1) {
            fk5 b = this.g.b(vj5Var.y, false);
            b.getClass();
            or5 or5Var2 = b.r;
            int i2 = (int) (vj5Var.s - b.k);
            if (i2 >= 0) {
                if (i2 < or5Var2.size()) {
                    or5Var = ((ck5) or5Var2.get(i2)).y;
                } else {
                    or5Var = b.s;
                }
                if (i < or5Var.size()) {
                    ak5 ak5Var = (ak5) or5Var.get(i);
                    if (ak5Var.y) {
                        return 0;
                    }
                    if (Objects.equals(Uri.parse(w7f.c(b.a, ak5Var.a)), vj5Var.b.a)) {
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
        k84 k84Var = this.s;
        int length = k84Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int j2 = k84Var.j(i2);
            qk5[] qk5VarArr = this.e;
            sc3 sc3Var = this.g;
            if (z) {
                if (!k84Var.a(i2, j) && !sc3Var.e(j, qk5VarArr[j2].b())) {
                }
                i++;
            } else {
                if (!k84Var.a(i2, j) && !sc3Var.f(qk5VarArr[j2], j)) {
                }
                i++;
            }
        }
        return i;
    }

    public final android.util.Pair e(defpackage.vj5 r17, boolean r18, defpackage.fk5 r19, long r20, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sj5.e(vj5, boolean, fk5, long, long):android.util.Pair");
    }

    public final oj5 g(Uri uri, int i, boolean z) {
        pt4 pt4Var = (pt4) this.k.b;
        if (uri == null) {
            return null;
        }
        byte[] bArr = (byte[]) pt4Var.remove(uri);
        if (bArr != null) {
            byte[] bArr2 = (byte[]) pt4Var.put(uri, bArr);
            return null;
        }
        t83 t83Var = new t83(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        jq4 jq4Var = this.f[i];
        int o = this.s.o();
        Object r = this.s.r();
        byte[] bArr3 = this.n;
        ?? ti2Var = new ti2(this.c, t83Var, 3, jq4Var, o, r, -9223372036854775807L, -9223372036854775807L, null);
        if (bArr3 == null) {
            bArr3 = ghc.b;
        }
        ti2Var.s = bArr3;
        return ti2Var;
    }
}
