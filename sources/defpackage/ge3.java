package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
public final class ge3 implements dh6 {
    public final Uri a;
    public final HashSet b;
    public final v37 c;
    public final ca3 d;
    public on5 e;
    public long f;
    public long h;
    public long n;
    public long r;
    public boolean s;
    public IOException w;
    public boolean x;
    public final ie3 y;

    public ge3(ie3 ie3Var, Uri uri, String str) {
        this.y = ie3Var;
        this.a = uri;
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        hashSet.add(str);
        this.c = new v37("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((aa3) ie3Var.a.a).createDataSource();
    }

    public final Uri a() {
        String str;
        on5 on5Var = this.e;
        Uri uri = this.a;
        if (on5Var != null) {
            nn5 nn5Var = on5Var.v;
            if (nn5Var.a != -9223372036854775807L || nn5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                on5 on5Var2 = this.e;
                if (on5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(on5Var2.k + on5Var2.r.size()));
                    on5 on5Var3 = this.e;
                    if (on5Var3.n != -9223372036854775807L) {
                        yu5 yu5Var = on5Var3.s;
                        int size = yu5Var.size();
                        if (!yu5Var.isEmpty() && ((jn5) l1f.b(yu5Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                nn5 nn5Var2 = this.e.v;
                if (nn5Var2.a != -9223372036854775807L) {
                    if (nn5Var2.b) {
                        str = "v2";
                    } else {
                        str = "YES";
                    }
                    buildUpon.appendQueryParameter("_HLS_skip", str);
                }
                return buildUpon.build();
            }
        }
        return uri;
    }

    public final void b(Uri uri) {
        ie3 ie3Var = this.y;
        w68 a = ie3Var.b.a(ie3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        k7f.l(uri, "The uri must be set.");
        zha zhaVar = new zha(this.d, new ia3(uri, 1, null, map, 0L, -1L, null, 1), a);
        dn5 dn5Var = ie3Var.y;
        String str = null;
        if (dn5Var != null && dn5Var.k) {
            he3 he3Var = (he3) ie3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (he3Var != null) {
                String str2 = he3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) l1f.a(hashSet, null);
        }
        zhaVar.b = str;
        x68 x68Var = new x68(zhaVar);
        this.c.s0(x68Var, this, ie3Var.c.v3(x68Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (!this.s) {
            v37 v37Var = this.c;
            if (!v37Var.Y() && !v37Var.T()) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = this.n;
                if (elapsedRealtime < j) {
                    this.s = true;
                    this.y.n.postDelayed(new ty2(this, uri, (byte) 25), j - elapsedRealtime);
                    return;
                }
                b(uri);
            }
        }
    }

    public final void d(defpackage.on5 r74, defpackage.bh6 r75) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ge3.d(on5, bh6):void");
    }

    @Override
    public final void i(gh6 gh6Var, long j, long j2, boolean z) {
        x68 x68Var = (x68) gh6Var;
        ah6 ah6Var = new ah6(x68Var.a, x68Var.b, j);
        xbb xbbVar = x68Var.d;
        ah6Var.d = xbbVar.c;
        ah6Var.e = xbbVar.d;
        ah6Var.f = j2;
        ah6Var.g = xbbVar.b;
        bh6 bh6Var = new bh6(ah6Var);
        ie3 ie3Var = this.y;
        ie3Var.c.getClass();
        ie3Var.f.o(bh6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override
    public final void l(gh6 gh6Var, long j, long j2) {
        x68 x68Var = (x68) gh6Var;
        tn5 tn5Var = (tn5) x68Var.f;
        ah6 ah6Var = new ah6(x68Var.a, x68Var.b, j);
        xbb xbbVar = x68Var.d;
        ah6Var.d = xbbVar.c;
        ah6Var.e = xbbVar.d;
        ah6Var.f = j2;
        ah6Var.g = xbbVar.b;
        bh6 bh6Var = new bh6(ah6Var);
        if (tn5Var instanceof on5) {
            d((on5) tn5Var, bh6Var);
            this.y.f.p(bh6Var, 4);
        } else {
            v68 b = v68.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.s(bh6Var, 4, b, true);
        }
        this.y.c.getClass();
    }

    @Override
    public final void r(gh6 gh6Var, long j, long j2, int i) {
        x68 x68Var = (x68) gh6Var;
        ah6 ah6Var = new ah6(x68Var.a, x68Var.b, j);
        if (i != 0) {
            xbb xbbVar = x68Var.d;
            ah6Var.d = xbbVar.c;
            ah6Var.e = xbbVar.d;
            ah6Var.f = j2;
            ah6Var.g = xbbVar.b;
        }
        this.y.f.u(new bh6(ah6Var), x68Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override
    public final eh6 z(gh6 gh6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        int i2;
        eh6 eh6Var;
        x68 x68Var = (x68) gh6Var;
        eh6 eh6Var2 = v37.y;
        long j3 = x68Var.a;
        byte b = x68Var.c;
        ah6 ah6Var = new ah6(j3, x68Var.b, j);
        xbb xbbVar = x68Var.d;
        ah6Var.d = xbbVar.c;
        ah6Var.e = xbbVar.d;
        ah6Var.f = j2;
        ah6Var.g = xbbVar.b;
        bh6 bh6Var = new bh6(ah6Var);
        if (xbbVar.c.getQueryParameter("_HLS_msn") != null) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = iOException instanceof un5;
        Uri uri = this.a;
        ie3 ie3Var = this.y;
        if (z || z2) {
            if (iOException instanceof wo5) {
                i2 = ((wo5) iOException).c;
            } else {
                i2 = Integer.MAX_VALUE;
            }
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                kq kqVar = ie3Var.f;
                String str = nmc.a;
                kqVar.s(bh6Var, b, iOException, true);
                return eh6Var2;
            }
        }
        qd qdVar = new qd(iOException, i, (byte) 8);
        Iterator it = ie3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((xn5) it.next()).b(uri, qdVar, false);
        }
        yhf yhfVar = ie3Var.c;
        if (z3) {
            yhfVar.getClass();
            long w3 = yhf.w3(qdVar);
            if (w3 != -9223372036854775807L) {
                eh6Var = new eh6(0, w3);
            } else {
                eh6Var = v37.E;
            }
            eh6Var2 = eh6Var;
        }
        boolean a = eh6Var2.a();
        ie3Var.f.s(bh6Var, b, iOException, !a);
        if (!a) {
            yhfVar.getClass();
        }
        return eh6Var2;
    }
}
