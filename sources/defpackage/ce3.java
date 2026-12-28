package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
public final class ce3 implements gh6 {
    public final Uri a;
    public final HashSet b;
    public final w37 c;
    public final h93 d;
    public sn5 e;
    public long f;
    public long h;
    public long n;
    public long r;
    public boolean s;
    public IOException w;
    public boolean x;
    public final ee3 y;

    public ce3(ee3 ee3Var, Uri uri, String str) {
        this.y = ee3Var;
        this.a = uri;
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        hashSet.add(str);
        this.c = new w37("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((f93) ee3Var.a.b).createDataSource();
    }

    @Override
    public final void E(jh6 jh6Var, long j, long j2) {
        e78 e78Var = (e78) jh6Var;
        xn5 xn5Var = (xn5) e78Var.f;
        dh6 dh6Var = new dh6(e78Var.a, e78Var.b, j);
        cab cabVar = e78Var.d;
        dh6Var.d = cabVar.c;
        dh6Var.e = cabVar.d;
        dh6Var.f = j2;
        dh6Var.g = cabVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        if (xn5Var instanceof sn5) {
            d((sn5) xn5Var, eh6Var);
            this.y.f.q(eh6Var, 4);
        } else {
            c78 b = c78.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.t(eh6Var, 4, b, true);
        }
        this.y.c.getClass();
    }

    @Override
    public final void R(jh6 jh6Var, long j, long j2, int i) {
        e78 e78Var = (e78) jh6Var;
        dh6 dh6Var = new dh6(e78Var.a, e78Var.b, j);
        if (i != 0) {
            cab cabVar = e78Var.d;
            dh6Var.d = cabVar.c;
            dh6Var.e = cabVar.d;
            dh6Var.f = j2;
            dh6Var.g = cabVar.b;
        }
        this.y.f.v(new eh6(dh6Var), e78Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final Uri a() {
        String str;
        sn5 sn5Var = this.e;
        Uri uri = this.a;
        if (sn5Var != null) {
            rn5 rn5Var = sn5Var.v;
            if (rn5Var.a != -9223372036854775807L || rn5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                sn5 sn5Var2 = this.e;
                if (sn5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(sn5Var2.k + sn5Var2.r.size()));
                    sn5 sn5Var3 = this.e;
                    if (sn5Var3.n != -9223372036854775807L) {
                        dv5 dv5Var = sn5Var3.s;
                        int size = dv5Var.size();
                        if (!dv5Var.isEmpty() && ((nn5) pph.c(dv5Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                rn5 rn5Var2 = this.e.v;
                if (rn5Var2.a != -9223372036854775807L) {
                    if (rn5Var2.b) {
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
        ee3 ee3Var = this.y;
        d78 a = ee3Var.b.a(ee3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        evh.l(uri, "The uri must be set.");
        ewf ewfVar = new ewf(this.d, new n93(uri, 1, null, map, 0L, -1L, null, 1), a);
        hn5 hn5Var = ee3Var.y;
        String str = null;
        if (hn5Var != null && hn5Var.k) {
            de3 de3Var = (de3) ee3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (de3Var != null) {
                String str2 = de3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) pph.b(hashSet, null);
        }
        ewfVar.e = str;
        e78 e78Var = new e78(ewfVar);
        this.c.q0(e78Var, this, ee3Var.c.f(e78Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (!this.s) {
            w37 w37Var = this.c;
            if (!w37Var.T() && !w37Var.Q()) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = this.n;
                if (elapsedRealtime < j) {
                    this.s = true;
                    this.y.n.postDelayed(new yw2(this, uri, (byte) 27), j - elapsedRealtime);
                    return;
                }
                b(uri);
            }
        }
    }

    public final void d(defpackage.sn5 r74, defpackage.eh6 r75) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ce3.d(sn5, eh6):void");
    }

    @Override
    public final void i(jh6 jh6Var, long j, long j2, boolean z) {
        e78 e78Var = (e78) jh6Var;
        dh6 dh6Var = new dh6(e78Var.a, e78Var.b, j);
        cab cabVar = e78Var.d;
        dh6Var.d = cabVar.c;
        dh6Var.e = cabVar.d;
        dh6Var.f = j2;
        dh6Var.g = cabVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        ee3 ee3Var = this.y;
        ee3Var.c.getClass();
        ee3Var.f.o(eh6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override
    public final hh6 p0(jh6 jh6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        int i2;
        hh6 hh6Var;
        e78 e78Var = (e78) jh6Var;
        hh6 hh6Var2 = w37.y;
        long j3 = e78Var.a;
        byte b = e78Var.c;
        dh6 dh6Var = new dh6(j3, e78Var.b, j);
        cab cabVar = e78Var.d;
        dh6Var.d = cabVar.c;
        dh6Var.e = cabVar.d;
        dh6Var.f = j2;
        dh6Var.g = cabVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        if (cabVar.c.getQueryParameter("_HLS_msn") != null) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = iOException instanceof yn5;
        Uri uri = this.a;
        ee3 ee3Var = this.y;
        if (z || z2) {
            if (iOException instanceof ap5) {
                i2 = ((ap5) iOException).c;
            } else {
                i2 = Integer.MAX_VALUE;
            }
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                wq wqVar = ee3Var.f;
                String str = t7f.a;
                wqVar.t(eh6Var, b, iOException, true);
                return hh6Var2;
            }
        }
        ne neVar = new ne(iOException, i, (byte) 7);
        Iterator it = ee3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((bo5) it.next()).c(uri, neVar, false);
        }
        k4i k4iVar = ee3Var.c;
        if (z3) {
            k4iVar.getClass();
            long g = k4i.g(neVar);
            if (g != -9223372036854775807L) {
                hh6Var = new hh6(0, g);
            } else {
                hh6Var = w37.H;
            }
            hh6Var2 = hh6Var;
        }
        boolean a = hh6Var2.a();
        ee3Var.f.t(eh6Var, b, iOException, !a);
        if (!a) {
            k4iVar.getClass();
        }
        return hh6Var2;
    }
}
