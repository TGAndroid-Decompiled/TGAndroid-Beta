package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
public final class de3 implements kh6 {
    public final Uri a;
    public final HashSet b;
    public final d57 c;
    public final i93 d;
    public un5 e;
    public long f;
    public long h;
    public long n;
    public long r;
    public boolean s;
    public IOException w;
    public boolean x;
    public final fe3 y;

    public de3(fe3 fe3Var, Uri uri, String str) {
        this.y = fe3Var;
        this.a = uri;
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        hashSet.add(str);
        this.c = new d57("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((g93) fe3Var.a.b).createDataSource();
    }

    @Override
    public final void E(nh6 nh6Var, long j, long j2) {
        w88 w88Var = (w88) nh6Var;
        zn5 zn5Var = (zn5) w88Var.f;
        hh6 hh6Var = new hh6(w88Var.a, w88Var.b, j);
        vbb vbbVar = w88Var.d;
        hh6Var.d = vbbVar.c;
        hh6Var.e = vbbVar.d;
        hh6Var.f = j2;
        hh6Var.g = vbbVar.b;
        ih6 ih6Var = new ih6(hh6Var);
        if (zn5Var instanceof un5) {
            d((un5) zn5Var, ih6Var);
            this.y.f.q(ih6Var, 4);
        } else {
            u88 b = u88.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.t(ih6Var, 4, b, true);
        }
        this.y.c.getClass();
    }

    @Override
    public final void R(nh6 nh6Var, long j, long j2, int i) {
        w88 w88Var = (w88) nh6Var;
        hh6 hh6Var = new hh6(w88Var.a, w88Var.b, j);
        if (i != 0) {
            vbb vbbVar = w88Var.d;
            hh6Var.d = vbbVar.c;
            hh6Var.e = vbbVar.d;
            hh6Var.f = j2;
            hh6Var.g = vbbVar.b;
        }
        this.y.f.v(new ih6(hh6Var), w88Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final Uri a() {
        String str;
        un5 un5Var = this.e;
        Uri uri = this.a;
        if (un5Var != null) {
            tn5 tn5Var = un5Var.v;
            if (tn5Var.a != -9223372036854775807L || tn5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                un5 un5Var2 = this.e;
                if (un5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(un5Var2.k + un5Var2.r.size()));
                    un5 un5Var3 = this.e;
                    if (un5Var3.n != -9223372036854775807L) {
                        fv5 fv5Var = un5Var3.s;
                        int size = fv5Var.size();
                        if (!fv5Var.isEmpty() && ((pn5) gth.c(fv5Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                tn5 tn5Var2 = this.e.v;
                if (tn5Var2.a != -9223372036854775807L) {
                    if (tn5Var2.b) {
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
        fe3 fe3Var = this.y;
        v88 a = fe3Var.b.a(fe3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        wyh.l(uri, "The uri must be set.");
        zzf zzfVar = new zzf(this.d, new o93(uri, 1, null, map, 0L, -1L, null, 1), a);
        jn5 jn5Var = fe3Var.y;
        String str = null;
        if (jn5Var != null && jn5Var.k) {
            ee3 ee3Var = (ee3) fe3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (ee3Var != null) {
                String str2 = ee3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) gth.b(hashSet, null);
        }
        zzfVar.e = str;
        w88 w88Var = new w88(zzfVar);
        this.c.q0(w88Var, this, fe3Var.c.f(w88Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (!this.s) {
            d57 d57Var = this.c;
            if (!d57Var.T() && !d57Var.Q()) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = this.n;
                if (elapsedRealtime < j) {
                    this.s = true;
                    this.y.n.postDelayed(new zw2(this, uri, (byte) 27), j - elapsedRealtime);
                    return;
                }
                b(uri);
            }
        }
    }

    public final void d(defpackage.un5 r74, defpackage.ih6 r75) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.de3.d(un5, ih6):void");
    }

    @Override
    public final void i(nh6 nh6Var, long j, long j2, boolean z) {
        w88 w88Var = (w88) nh6Var;
        hh6 hh6Var = new hh6(w88Var.a, w88Var.b, j);
        vbb vbbVar = w88Var.d;
        hh6Var.d = vbbVar.c;
        hh6Var.e = vbbVar.d;
        hh6Var.f = j2;
        hh6Var.g = vbbVar.b;
        ih6 ih6Var = new ih6(hh6Var);
        fe3 fe3Var = this.y;
        fe3Var.c.getClass();
        fe3Var.f.o(ih6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override
    public final lh6 o0(nh6 nh6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        int i2;
        lh6 lh6Var;
        w88 w88Var = (w88) nh6Var;
        lh6 lh6Var2 = d57.y;
        long j3 = w88Var.a;
        byte b = w88Var.c;
        hh6 hh6Var = new hh6(j3, w88Var.b, j);
        vbb vbbVar = w88Var.d;
        hh6Var.d = vbbVar.c;
        hh6Var.e = vbbVar.d;
        hh6Var.f = j2;
        hh6Var.g = vbbVar.b;
        ih6 ih6Var = new ih6(hh6Var);
        if (vbbVar.c.getQueryParameter("_HLS_msn") != null) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = iOException instanceof ao5;
        Uri uri = this.a;
        fe3 fe3Var = this.y;
        if (z || z2) {
            if (iOException instanceof cp5) {
                i2 = ((cp5) iOException).c;
            } else {
                i2 = Integer.MAX_VALUE;
            }
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                wq wqVar = fe3Var.f;
                String str = lbf.a;
                wqVar.t(ih6Var, b, iOException, true);
                return lh6Var2;
            }
        }
        ne neVar = new ne(iOException, i, (byte) 7);
        Iterator it = fe3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((do5) it.next()).c(uri, neVar, false);
        }
        d8i d8iVar = fe3Var.c;
        if (z3) {
            d8iVar.getClass();
            long g = d8i.g(neVar);
            if (g != -9223372036854775807L) {
                lh6Var = new lh6(0, g);
            } else {
                lh6Var = d57.H;
            }
            lh6Var2 = lh6Var;
        }
        boolean a = lh6Var2.a();
        fe3Var.f.t(ih6Var, b, iOException, !a);
        if (!a) {
            d8iVar.getClass();
        }
        return lh6Var2;
    }
}
