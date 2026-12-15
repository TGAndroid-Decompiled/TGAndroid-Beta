package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
public final class ge3 implements bh6 {
    public final Uri a;
    public final HashSet b;
    public final s37 c;
    public final ca3 d;
    public mn5 e;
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
        this.c = new s37("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((aa3) ie3Var.a.a).createDataSource();
    }

    public final Uri a() {
        String str;
        mn5 mn5Var = this.e;
        Uri uri = this.a;
        if (mn5Var != null) {
            ln5 ln5Var = mn5Var.v;
            if (ln5Var.a != -9223372036854775807L || ln5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                mn5 mn5Var2 = this.e;
                if (mn5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(mn5Var2.k + mn5Var2.r.size()));
                    mn5 mn5Var3 = this.e;
                    if (mn5Var3.n != -9223372036854775807L) {
                        wu5 wu5Var = mn5Var3.s;
                        int size = wu5Var.size();
                        if (!wu5Var.isEmpty() && ((hn5) b1f.b(wu5Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                ln5 ln5Var2 = this.e.v;
                if (ln5Var2.a != -9223372036854775807L) {
                    if (ln5Var2.b) {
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
        t68 a = ie3Var.b.a(ie3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        a7f.l(uri, "The uri must be set.");
        wha whaVar = new wha(this.d, new ia3(uri, 1, null, map, 0L, -1L, null, 1), a);
        bn5 bn5Var = ie3Var.y;
        String str = null;
        if (bn5Var != null && bn5Var.k) {
            he3 he3Var = (he3) ie3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (he3Var != null) {
                String str2 = he3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) b1f.a(hashSet, null);
        }
        whaVar.b = str;
        u68 u68Var = new u68(whaVar);
        this.c.s0(u68Var, this, ie3Var.c.v3(u68Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (!this.s) {
            s37 s37Var = this.c;
            if (!s37Var.Y() && !s37Var.T()) {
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

    public final void d(defpackage.mn5 r74, defpackage.zg6 r75) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ge3.d(mn5, zg6):void");
    }

    @Override
    public final void i(eh6 eh6Var, long j, long j2, boolean z) {
        u68 u68Var = (u68) eh6Var;
        yg6 yg6Var = new yg6(u68Var.a, u68Var.b, j);
        ubb ubbVar = u68Var.d;
        yg6Var.d = ubbVar.c;
        yg6Var.e = ubbVar.d;
        yg6Var.f = j2;
        yg6Var.g = ubbVar.b;
        zg6 zg6Var = new zg6(yg6Var);
        ie3 ie3Var = this.y;
        ie3Var.c.getClass();
        ie3Var.f.o(zg6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override
    public final void l(eh6 eh6Var, long j, long j2) {
        u68 u68Var = (u68) eh6Var;
        rn5 rn5Var = (rn5) u68Var.f;
        yg6 yg6Var = new yg6(u68Var.a, u68Var.b, j);
        ubb ubbVar = u68Var.d;
        yg6Var.d = ubbVar.c;
        yg6Var.e = ubbVar.d;
        yg6Var.f = j2;
        yg6Var.g = ubbVar.b;
        zg6 zg6Var = new zg6(yg6Var);
        if (rn5Var instanceof mn5) {
            d((mn5) rn5Var, zg6Var);
            this.y.f.p(zg6Var, 4);
        } else {
            s68 b = s68.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.s(zg6Var, 4, b, true);
        }
        this.y.c.getClass();
    }

    @Override
    public final void r(eh6 eh6Var, long j, long j2, int i) {
        u68 u68Var = (u68) eh6Var;
        yg6 yg6Var = new yg6(u68Var.a, u68Var.b, j);
        if (i != 0) {
            ubb ubbVar = u68Var.d;
            yg6Var.d = ubbVar.c;
            yg6Var.e = ubbVar.d;
            yg6Var.f = j2;
            yg6Var.g = ubbVar.b;
        }
        this.y.f.u(new zg6(yg6Var), u68Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override
    public final ch6 z(eh6 eh6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        int i2;
        ch6 ch6Var;
        u68 u68Var = (u68) eh6Var;
        ch6 ch6Var2 = s37.y;
        long j3 = u68Var.a;
        byte b = u68Var.c;
        yg6 yg6Var = new yg6(j3, u68Var.b, j);
        ubb ubbVar = u68Var.d;
        yg6Var.d = ubbVar.c;
        yg6Var.e = ubbVar.d;
        yg6Var.f = j2;
        yg6Var.g = ubbVar.b;
        zg6 zg6Var = new zg6(yg6Var);
        if (ubbVar.c.getQueryParameter("_HLS_msn") != null) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = iOException instanceof sn5;
        Uri uri = this.a;
        ie3 ie3Var = this.y;
        if (z || z2) {
            if (iOException instanceof uo5) {
                i2 = ((uo5) iOException).c;
            } else {
                i2 = Integer.MAX_VALUE;
            }
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                kq kqVar = ie3Var.f;
                String str = gmc.a;
                kqVar.s(zg6Var, b, iOException, true);
                return ch6Var2;
            }
        }
        qd qdVar = new qd(iOException, i, (byte) 8);
        Iterator it = ie3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((vn5) it.next()).b(uri, qdVar, false);
        }
        ohf ohfVar = ie3Var.c;
        if (z3) {
            ohfVar.getClass();
            long w3 = ohf.w3(qdVar);
            if (w3 != -9223372036854775807L) {
                ch6Var = new ch6(0, w3);
            } else {
                ch6Var = s37.E;
            }
            ch6Var2 = ch6Var;
        }
        boolean a = ch6Var2.a();
        ie3Var.f.s(zg6Var, b, iOException, !a);
        if (!a) {
            ohfVar.getClass();
        }
        return ch6Var2;
    }
}
