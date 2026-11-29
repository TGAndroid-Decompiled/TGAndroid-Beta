package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
public final class sc3 implements kc6 {
    public final Uri a;
    public final HashSet b;
    public final oz6 c;
    public final p83 d;
    public zi5 e;
    public long f;
    public long h;
    public long n;
    public long r;
    public boolean s;
    public IOException w;
    public boolean x;
    public final uc3 y;

    public sc3(uc3 uc3Var, Uri uri, String str) {
        this.y = uc3Var;
        this.a = uri;
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        hashSet.add(str);
        this.c = new oz6("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((n83) uc3Var.a.b).createDataSource();
    }

    @Override
    public final void R0(nc6 nc6Var, long j, long j2, int i) {
        s08 s08Var = (s08) nc6Var;
        hc6 hc6Var = new hc6(s08Var.a, s08Var.b, j);
        if (i != 0) {
            v4b v4bVar = s08Var.d;
            hc6Var.d = v4bVar.c;
            hc6Var.e = v4bVar.d;
            hc6Var.f = j2;
            hc6Var.g = v4bVar.b;
        }
        this.y.f.v(new ic6(hc6Var), s08Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final Uri a() {
        String str;
        zi5 zi5Var = this.e;
        Uri uri = this.a;
        if (zi5Var != null) {
            yi5 yi5Var = zi5Var.v;
            if (yi5Var.a != -9223372036854775807L || yi5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                zi5 zi5Var2 = this.e;
                if (zi5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(zi5Var2.k + zi5Var2.r.size()));
                    zi5 zi5Var3 = this.e;
                    if (zi5Var3.n != -9223372036854775807L) {
                        kq5 kq5Var = zi5Var3.s;
                        int size = kq5Var.size();
                        if (!kq5Var.isEmpty() && ((ui5) nte.b(kq5Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                yi5 yi5Var2 = this.e.v;
                if (yi5Var2.a != -9223372036854775807L) {
                    if (yi5Var2.b) {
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
        uc3 uc3Var = this.y;
        r08 c = uc3Var.b.c(uc3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        kze.l(uri, "The uri must be set.");
        t1d t1dVar = new t1d(this.d, new v83(uri, 1, null, map, 0L, -1L, null, 1), c);
        oi5 oi5Var = uc3Var.y;
        String str = null;
        if (oi5Var != null && oi5Var.k) {
            tc3 tc3Var = (tc3) uc3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (tc3Var != null) {
                String str2 = tc3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) nte.a(hashSet, null);
        }
        t1dVar.e = str;
        s08 s08Var = new s08(t1dVar);
        this.c.t0(s08Var, this, uc3Var.c.v3(s08Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (!this.s) {
            oz6 oz6Var = this.c;
            if (!oz6Var.X() && !oz6Var.T()) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = this.n;
                if (elapsedRealtime < j) {
                    this.s = true;
                    this.y.n.postDelayed(new hw2(this, uri, (byte) 28), j - elapsedRealtime);
                    return;
                }
                b(uri);
            }
        }
    }

    @Override
    public final lc6 c2(nc6 nc6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        int i2;
        lc6 lc6Var;
        s08 s08Var = (s08) nc6Var;
        lc6 lc6Var2 = oz6.y;
        long j3 = s08Var.a;
        byte b = s08Var.c;
        hc6 hc6Var = new hc6(j3, s08Var.b, j);
        v4b v4bVar = s08Var.d;
        hc6Var.d = v4bVar.c;
        hc6Var.e = v4bVar.d;
        hc6Var.f = j2;
        hc6Var.g = v4bVar.b;
        ic6 ic6Var = new ic6(hc6Var);
        if (v4bVar.c.getQueryParameter("_HLS_msn") != null) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = iOException instanceof fj5;
        Uri uri = this.a;
        uc3 uc3Var = this.y;
        if (z || z2) {
            if (iOException instanceof hk5) {
                i2 = ((hk5) iOException).c;
            } else {
                i2 = Integer.MAX_VALUE;
            }
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                kq kqVar = uc3Var.f;
                String str = ifc.a;
                kqVar.s(ic6Var, b, iOException, true);
                return lc6Var2;
            }
        }
        ee eeVar = new ee(iOException, i, (byte) 8);
        Iterator it = uc3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((ij5) it.next()).b(uri, eeVar, false);
        }
        iaf iafVar = uc3Var.c;
        if (z3) {
            iafVar.getClass();
            long w3 = iaf.w3(eeVar);
            if (w3 != -9223372036854775807L) {
                lc6Var = new lc6(0, w3);
            } else {
                lc6Var = oz6.E;
            }
            lc6Var2 = lc6Var;
        }
        boolean a = lc6Var2.a();
        uc3Var.f.s(ic6Var, b, iOException, !a);
        if (!a) {
            iafVar.getClass();
        }
        return lc6Var2;
    }

    public final void d(defpackage.zi5 r74, defpackage.ic6 r75) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sc3.d(zi5, ic6):void");
    }

    @Override
    public final void f0(nc6 nc6Var, long j, long j2) {
        s08 s08Var = (s08) nc6Var;
        ej5 ej5Var = (ej5) s08Var.f;
        hc6 hc6Var = new hc6(s08Var.a, s08Var.b, j);
        v4b v4bVar = s08Var.d;
        hc6Var.d = v4bVar.c;
        hc6Var.e = v4bVar.d;
        hc6Var.f = j2;
        hc6Var.g = v4bVar.b;
        ic6 ic6Var = new ic6(hc6Var);
        if (ej5Var instanceof zi5) {
            d((zi5) ej5Var, ic6Var);
            this.y.f.p(ic6Var, 4);
        } else {
            q08 b = q08.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.s(ic6Var, 4, b, true);
        }
        this.y.c.getClass();
    }

    @Override
    public final void w(nc6 nc6Var, long j, long j2, boolean z) {
        s08 s08Var = (s08) nc6Var;
        hc6 hc6Var = new hc6(s08Var.a, s08Var.b, j);
        v4b v4bVar = s08Var.d;
        hc6Var.d = v4bVar.c;
        hc6Var.e = v4bVar.d;
        hc6Var.f = j2;
        hc6Var.g = v4bVar.b;
        ic6 ic6Var = new ic6(hc6Var);
        uc3 uc3Var = this.y;
        uc3Var.c.getClass();
        uc3Var.f.o(ic6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
