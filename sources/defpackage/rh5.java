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
public final class rh5 {
    public final rb3 a;
    public final q73 b;
    public final q73 c;
    public final us8 d;
    public final pi5[] e;
    public final ip4[] f;
    public final vb3 g;
    public final th5 h;
    public final k4c i;
    public final List j;
    public final ki8 l;
    public boolean m;
    public kh0 o;
    public Uri p;
    public Uri q;
    public boolean r;
    public n74 s;
    public final e44 k = new e44((byte) 4);
    public byte[] n = xec.b;
    public long t = -9223372036854775807L;

    public rh5(rb3 rb3Var, vb3 vb3Var, pi5[] pi5VarArr, ip4[] ip4VarArr, wbd wbdVar, m5c m5cVar, us8 us8Var, List list, ki8 ki8Var) {
        this.a = rb3Var;
        this.g = vb3Var;
        this.h = vb3Var.y;
        this.e = pi5VarArr;
        this.f = ip4VarArr;
        this.d = us8Var;
        this.j = list;
        this.l = ki8Var;
        o73 o73Var = (o73) wbdVar.b;
        q73 createDataSource = o73Var.createDataSource();
        this.b = createDataSource;
        if (m5cVar != null) {
            createDataSource.addTransferListener(m5cVar);
        }
        this.c = o73Var.createDataSource();
        this.i = new k4c("", ip4VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < pi5VarArr.length; i++) {
            if ((ip4VarArr[i].f & 16384) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        k4c k4cVar = this.i;
        int[] e = vse.e(arrayList);
        ?? wg0Var = new wg0(0, k4cVar, e);
        wg0Var.h = wg0Var.e(k4cVar.d[e[0]]);
        this.s = wg0Var;
    }

    public static qh5 f(ei5 ei5Var, long j, int i) {
        long j2 = ei5Var.k;
        op5 op5Var = ei5Var.s;
        int i2 = (int) (j - j2);
        op5 op5Var2 = ei5Var.r;
        if (i2 == op5Var2.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < op5Var.size()) {
                return new qh5((ci5) op5Var.get(i), j, i);
            }
            return null;
        }
        bi5 bi5Var = (bi5) op5Var2.get(i2);
        if (i == -1) {
            return new qh5(bi5Var, j, -1);
        }
        if (i < bi5Var.y.size()) {
            return new qh5((ci5) bi5Var.y.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < op5Var2.size()) {
            return new qh5((ci5) op5Var2.get(i3), j + 1, -1);
        }
        if (!op5Var.isEmpty()) {
            return new qh5((ci5) op5Var.get(0), j + 1, 0);
        }
        return null;
    }

    public final kb6 a(Uri uri) {
        pi5 pi5Var;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        vb3 vb3Var = this.g;
        ub3 ub3Var = (ub3) vb3Var.d.get(uri);
        if (ub3Var != null) {
            pi5Var = ub3Var.a;
        } else {
            pi5Var = null;
        }
        pi5Var.getClass();
        HashMap hashMap = pi5Var.b;
        int size = hashMap.size();
        mcc n = aq5.q(hashMap.values()).n();
        boolean z = false;
        int i = 0;
        while (n.hasNext()) {
            if (vb3Var.e(elapsedRealtime, (Uri) n.next())) {
                i++;
            }
        }
        int length = this.s.length();
        th5 th5Var = this.h;
        if (th5Var != null && th5Var.k) {
            z = true;
        }
        boolean z2 = z;
        return new kb6(z2, size, i, length, d(elapsedRealtime, z2));
    }

    public final ln6[] b(uh5 uh5Var, long j) {
        int a;
        boolean z;
        List list;
        rh5 rh5Var = this;
        uh5 uh5Var2 = uh5Var;
        if (uh5Var2 == null) {
            a = -1;
        } else {
            a = rh5Var.i.a(uh5Var2.d);
        }
        int length = rh5Var.s.length();
        ln6[] ln6VarArr = new ln6[length];
        boolean z2 = false;
        int i = 0;
        while (i < length) {
            int j2 = rh5Var.s.j(i);
            Uri b = rh5Var.e[j2].b();
            vb3 vb3Var = rh5Var.g;
            if (!vb3Var.h(b)) {
                ln6VarArr[i] = ln6.z;
            } else {
                ei5 b2 = vb3Var.b(b, z2);
                b2.getClass();
                long j3 = b2.h - vb3Var.M;
                if (j2 != a) {
                    z = true;
                } else {
                    z = z2;
                }
                Pair e = rh5Var.e(uh5Var2, z, b2, j3, j);
                long longValue = ((Long) e.first).longValue();
                int intValue = ((Integer) e.second).intValue();
                long j4 = b2.k;
                op5 op5Var = b2.s;
                op5 op5Var2 = b2.r;
                int i2 = (int) (longValue - j4);
                if (i2 >= 0 && op5Var2.size() >= i2) {
                    ArrayList arrayList = new ArrayList();
                    if (i2 < op5Var2.size()) {
                        if (intValue != -1) {
                            bi5 bi5Var = (bi5) op5Var2.get(i2);
                            if (intValue == 0) {
                                arrayList.add(bi5Var);
                            } else if (intValue < bi5Var.y.size()) {
                                op5 op5Var3 = bi5Var.y;
                                arrayList.addAll(op5Var3.subList(intValue, op5Var3.size()));
                            }
                            i2++;
                        }
                        arrayList.addAll(op5Var2.subList(i2, op5Var2.size()));
                        intValue = 0;
                    }
                    if (b2.n != -9223372036854775807L) {
                        if (intValue == -1) {
                            intValue = 0;
                        }
                        if (intValue < op5Var.size()) {
                            arrayList.addAll(op5Var.subList(intValue, op5Var.size()));
                        }
                    }
                    list = DesugarCollections.unmodifiableList(arrayList);
                } else {
                    mp5 mp5Var = op5.b;
                    list = rb9.e;
                }
                ln6VarArr[i] = new oh5(j3, list);
            }
            i++;
            rh5Var = this;
            uh5Var2 = uh5Var;
            z2 = false;
        }
        return ln6VarArr;
    }

    public final int c(uh5 uh5Var) {
        op5 op5Var;
        int i = uh5Var.F;
        if (i != -1) {
            ei5 b = this.g.b(uh5Var.y, false);
            b.getClass();
            op5 op5Var2 = b.r;
            int i2 = (int) (uh5Var.s - b.k);
            if (i2 >= 0) {
                if (i2 < op5Var2.size()) {
                    op5Var = ((bi5) op5Var2.get(i2)).y;
                } else {
                    op5Var = b.s;
                }
                if (i < op5Var.size()) {
                    zh5 zh5Var = (zh5) op5Var.get(i);
                    if (zh5Var.y) {
                        return 0;
                    }
                    if (Objects.equals(Uri.parse(b5f.c(b.a, zh5Var.a)), uh5Var.b.a)) {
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
        n74 n74Var = this.s;
        int length = n74Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int j2 = n74Var.j(i2);
            pi5[] pi5VarArr = this.e;
            vb3 vb3Var = this.g;
            if (z) {
                if (!n74Var.a(i2, j) && !vb3Var.e(j, pi5VarArr[j2].b())) {
                }
                i++;
            } else {
                if (!n74Var.a(i2, j) && !vb3Var.g(pi5VarArr[j2], j)) {
                }
                i++;
            }
        }
        return i;
    }

    public final android.util.Pair e(defpackage.uh5 r17, boolean r18, defpackage.ei5 r19, long r20, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rh5.e(uh5, boolean, ei5, long, long):android.util.Pair");
    }

    public final nh5 g(Uri uri, int i, boolean z) {
        os4 os4Var = (os4) this.k.b;
        if (uri == null) {
            return null;
        }
        byte[] bArr = (byte[]) os4Var.remove(uri);
        if (bArr != null) {
            byte[] bArr2 = (byte[]) os4Var.put(uri, bArr);
            return null;
        }
        w73 w73Var = new w73(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        ip4 ip4Var = this.f[i];
        int o = this.s.o();
        Object r = this.s.r();
        byte[] bArr3 = this.n;
        ?? zh2Var = new zh2(this.c, w73Var, 3, ip4Var, o, r, -9223372036854775807L, -9223372036854775807L, null);
        if (bArr3 == null) {
            bArr3 = xec.b;
        }
        zh2Var.s = bArr3;
        return zh2Var;
    }
}
