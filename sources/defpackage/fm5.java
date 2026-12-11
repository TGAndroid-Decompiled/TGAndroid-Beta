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
public final class fm5 {
    public final qd3 a;
    public final o93 b;
    public final o93 c;
    public final uj9 d;
    public final cn5[] e;
    public final sr4[] f;
    public final ud3 g;
    public final gm5 h;
    public final z9c i;
    public final List j;
    public final zn8 l;
    public boolean m;
    public ti0 o;
    public Uri p;
    public Uri q;
    public boolean r;
    public m94 s;
    public final av4 k = new av4((byte) 0);
    public byte[] n = nkc.b;
    public long t = -9223372036854775807L;

    public fm5(qd3 qd3Var, ud3 ud3Var, cn5[] cn5VarArr, sr4[] sr4VarArr, a55 a55Var, bbc bbcVar, uj9 uj9Var, List list, zn8 zn8Var) {
        this.a = qd3Var;
        this.g = ud3Var;
        this.h = ud3Var.y;
        this.e = cn5VarArr;
        this.f = sr4VarArr;
        this.d = uj9Var;
        this.j = list;
        this.l = zn8Var;
        m93 m93Var = (m93) a55Var.a;
        o93 createDataSource = m93Var.createDataSource();
        this.b = createDataSource;
        if (bbcVar != null) {
            createDataSource.addTransferListener(bbcVar);
        }
        this.c = m93Var.createDataSource();
        this.i = new z9c("", sr4VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < cn5VarArr.length; i++) {
            if ((sr4VarArr[i].f & 16384) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        z9c z9cVar = this.i;
        int[] e = aze.e(arrayList);
        ?? fi0Var = new fi0(0, z9cVar, e);
        fi0Var.h = fi0Var.e(z9cVar.d[e[0]]);
        this.s = fi0Var;
    }

    public static em5 f(rm5 rm5Var, long j, int i) {
        long j2 = rm5Var.k;
        bu5 bu5Var = rm5Var.s;
        int i2 = (int) (j - j2);
        bu5 bu5Var2 = rm5Var.r;
        if (i2 == bu5Var2.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < bu5Var.size()) {
                return new em5((pm5) bu5Var.get(i), j, i);
            }
            return null;
        }
        om5 om5Var = (om5) bu5Var2.get(i2);
        if (i == -1) {
            return new em5(om5Var, j, -1);
        }
        if (i < om5Var.y.size()) {
            return new em5((pm5) om5Var.y.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < bu5Var2.size()) {
            return new em5((pm5) bu5Var2.get(i3), j + 1, -1);
        }
        if (!bu5Var.isEmpty()) {
            return new em5((pm5) bu5Var.get(0), j + 1, 0);
        }
        return null;
    }

    public final ag6 a(Uri uri) {
        cn5 cn5Var;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ud3 ud3Var = this.g;
        td3 td3Var = (td3) ud3Var.d.get(uri);
        if (td3Var != null) {
            cn5Var = td3Var.a;
        } else {
            cn5Var = null;
        }
        cn5Var.getClass();
        HashMap hashMap = cn5Var.b;
        int size = hashMap.size();
        bic n = nu5.q(hashMap.values()).n();
        boolean z = false;
        int i = 0;
        while (n.hasNext()) {
            if (ud3Var.e(elapsedRealtime, (Uri) n.next())) {
                i++;
            }
        }
        int length = this.s.length();
        gm5 gm5Var = this.h;
        if (gm5Var != null && gm5Var.k) {
            z = true;
        }
        boolean z2 = z;
        return new ag6(z2, size, i, length, d(elapsedRealtime, z2));
    }

    public final bs6[] b(hm5 hm5Var, long j) {
        int a;
        boolean z;
        List list;
        fm5 fm5Var = this;
        hm5 hm5Var2 = hm5Var;
        if (hm5Var2 == null) {
            a = -1;
        } else {
            a = fm5Var.i.a(hm5Var2.d);
        }
        int length = fm5Var.s.length();
        bs6[] bs6VarArr = new bs6[length];
        boolean z2 = false;
        int i = 0;
        while (i < length) {
            int j2 = fm5Var.s.j(i);
            Uri b = fm5Var.e[j2].b();
            ud3 ud3Var = fm5Var.g;
            if (!ud3Var.g(b)) {
                bs6VarArr[i] = bs6.z;
            } else {
                rm5 b2 = ud3Var.b(b, z2);
                b2.getClass();
                long j3 = b2.h - ud3Var.M;
                if (j2 != a) {
                    z = true;
                } else {
                    z = z2;
                }
                Pair e = fm5Var.e(hm5Var2, z, b2, j3, j);
                long longValue = ((Long) e.first).longValue();
                int intValue = ((Integer) e.second).intValue();
                long j4 = b2.k;
                bu5 bu5Var = b2.s;
                bu5 bu5Var2 = b2.r;
                int i2 = (int) (longValue - j4);
                if (i2 >= 0 && bu5Var2.size() >= i2) {
                    ArrayList arrayList = new ArrayList();
                    if (i2 < bu5Var2.size()) {
                        if (intValue != -1) {
                            om5 om5Var = (om5) bu5Var2.get(i2);
                            if (intValue == 0) {
                                arrayList.add(om5Var);
                            } else if (intValue < om5Var.y.size()) {
                                bu5 bu5Var3 = om5Var.y;
                                arrayList.addAll(bu5Var3.subList(intValue, bu5Var3.size()));
                            }
                            i2++;
                        }
                        arrayList.addAll(bu5Var2.subList(i2, bu5Var2.size()));
                        intValue = 0;
                    }
                    if (b2.n != -9223372036854775807L) {
                        if (intValue == -1) {
                            intValue = 0;
                        }
                        if (intValue < bu5Var.size()) {
                            arrayList.addAll(bu5Var.subList(intValue, bu5Var.size()));
                        }
                    }
                    list = DesugarCollections.unmodifiableList(arrayList);
                } else {
                    zt5 zt5Var = bu5.b;
                    list = dh9.e;
                }
                bs6VarArr[i] = new cm5(j3, list);
            }
            i++;
            fm5Var = this;
            hm5Var2 = hm5Var;
            z2 = false;
        }
        return bs6VarArr;
    }

    public final int c(hm5 hm5Var) {
        bu5 bu5Var;
        int i = hm5Var.F;
        if (i != -1) {
            rm5 b = this.g.b(hm5Var.y, false);
            b.getClass();
            bu5 bu5Var2 = b.r;
            int i2 = (int) (hm5Var.s - b.k);
            if (i2 >= 0) {
                if (i2 < bu5Var2.size()) {
                    bu5Var = ((om5) bu5Var2.get(i2)).y;
                } else {
                    bu5Var = b.s;
                }
                if (i < bu5Var.size()) {
                    mm5 mm5Var = (mm5) bu5Var.get(i);
                    if (mm5Var.y) {
                        return 0;
                    }
                    if (Objects.equals(Uri.parse(lbf.c(b.a, mm5Var.a)), hm5Var.b.a)) {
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
        m94 m94Var = this.s;
        int length = m94Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int j2 = m94Var.j(i2);
            cn5[] cn5VarArr = this.e;
            ud3 ud3Var = this.g;
            if (z) {
                if (!m94Var.a(i2, j) && !ud3Var.e(j, cn5VarArr[j2].b())) {
                }
                i++;
            } else {
                if (!m94Var.a(i2, j) && !ud3Var.f(cn5VarArr[j2], j)) {
                }
                i++;
            }
        }
        return i;
    }

    public final android.util.Pair e(defpackage.hm5 r17, boolean r18, defpackage.rm5 r19, long r20, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fm5.e(hm5, boolean, rm5, long, long):android.util.Pair");
    }

    public final bm5 g(Uri uri, int i, boolean z) {
        zu4 zu4Var = (zu4) this.k.a;
        if (uri == null) {
            return null;
        }
        byte[] bArr = (byte[]) zu4Var.remove(uri);
        if (bArr != null) {
            byte[] bArr2 = (byte[]) zu4Var.put(uri, bArr);
            return null;
        }
        u93 u93Var = new u93(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        sr4 sr4Var = this.f[i];
        int o = this.s.o();
        Object r = this.s.r();
        byte[] bArr3 = this.n;
        ?? pj2Var = new pj2(this.c, u93Var, 3, sr4Var, o, r, -9223372036854775807L, -9223372036854775807L, null);
        if (bArr3 == null) {
            bArr3 = nkc.b;
        }
        pj2Var.s = bArr3;
        return pj2Var;
    }
}
