package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
public final class bg3 implements km6 {
    public final Uri a;
    public final HashSet b;
    public final p97 c;
    public final ib3 d;
    public js5 e;
    public long f;
    public long h;
    public long n;
    public long r;
    public boolean s;
    public IOException w;
    public boolean x;
    public final dg3 y;

    public bg3(dg3 dg3Var, Uri uri, String str) {
        this.y = dg3Var;
        this.a = uri;
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        hashSet.add(str);
        this.c = new p97("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((gb3) dg3Var.a.a).createDataSource();
    }

    @Override
    public final void G(nm6 nm6Var, long j, long j2, int i) {
        od8 od8Var = (od8) nm6Var;
        hm6 hm6Var = new hm6(od8Var.a, od8Var.b, j);
        if (i != 0) {
            sjb sjbVar = od8Var.d;
            hm6Var.d = sjbVar.c;
            hm6Var.e = sjbVar.d;
            hm6Var.f = j2;
            hm6Var.g = sjbVar.b;
        }
        this.y.f.v(new im6(hm6Var), od8Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override
    public final lm6 V(nm6 nm6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        int i2;
        lm6 lm6Var;
        od8 od8Var = (od8) nm6Var;
        lm6 lm6Var2 = p97.y;
        long j3 = od8Var.a;
        byte b = od8Var.c;
        hm6 hm6Var = new hm6(j3, od8Var.b, j);
        sjb sjbVar = od8Var.d;
        hm6Var.d = sjbVar.c;
        hm6Var.e = sjbVar.d;
        hm6Var.f = j2;
        hm6Var.g = sjbVar.b;
        im6 im6Var = new im6(hm6Var);
        if (sjbVar.c.getQueryParameter("_HLS_msn") != null) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = iOException instanceof ps5;
        Uri uri = this.a;
        dg3 dg3Var = this.y;
        if (z || z2) {
            if (iOException instanceof rt5) {
                i2 = ((rt5) iOException).c;
            } else {
                i2 = Integer.MAX_VALUE;
            }
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                lq lqVar = dg3Var.f;
                String str = ovc.a;
                lqVar.t(im6Var, b, iOException, true);
                return lm6Var2;
            }
        }
        rd rdVar = new rd(iOException, i, (byte) 6);
        Iterator it = dg3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((ss5) it.next()).b(uri, rdVar, false);
        }
        ewe eweVar = dg3Var.c;
        if (z3) {
            eweVar.getClass();
            long g = ewe.g(rdVar);
            if (g != -9223372036854775807L) {
                lm6Var = new lm6(0, g);
            } else {
                lm6Var = p97.H;
            }
            lm6Var2 = lm6Var;
        }
        boolean a = lm6Var2.a();
        dg3Var.f.t(im6Var, b, iOException, !a);
        if (!a) {
            eweVar.getClass();
        }
        return lm6Var2;
    }

    public final Uri a() {
        String str;
        js5 js5Var = this.e;
        Uri uri = this.a;
        if (js5Var != null) {
            is5 is5Var = js5Var.v;
            if (is5Var.a != -9223372036854775807L || is5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                js5 js5Var2 = this.e;
                if (js5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(js5Var2.k + js5Var2.r.size()));
                    js5 js5Var3 = this.e;
                    if (js5Var3.n != -9223372036854775807L) {
                        uz5 uz5Var = js5Var3.s;
                        int size = uz5Var.size();
                        if (!uz5Var.isEmpty() && ((es5) kcf.c(uz5Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                is5 is5Var2 = this.e.v;
                if (is5Var2.a != -9223372036854775807L) {
                    if (is5Var2.b) {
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
        dg3 dg3Var = this.y;
        nd8 g = dg3Var.b.g(dg3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        nif.l(uri, "The uri must be set.");
        zjd zjdVar = new zjd(this.d, new ob3(uri, 1, null, map, 0L, -1L, null, 1), g);
        yr5 yr5Var = dg3Var.y;
        String str = null;
        if (yr5Var != null && yr5Var.k) {
            cg3 cg3Var = (cg3) dg3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (cg3Var != null) {
                String str2 = cg3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) kcf.b(hashSet, null);
        }
        zjdVar.e = str;
        od8 od8Var = new od8(zjdVar);
        this.c.A0(od8Var, this, dg3Var.c.f(od8Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (!this.s) {
            p97 p97Var = this.c;
            if (!p97Var.c0() && !p97Var.Y()) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = this.n;
                if (elapsedRealtime < j) {
                    this.s = true;
                    this.y.n.postDelayed(new xy2(this, uri, (byte) 26), j - elapsedRealtime);
                    return;
                }
                b(uri);
            }
        }
    }

    public final void d(defpackage.js5 r74, defpackage.im6 r75) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bg3.d(js5, im6):void");
    }

    @Override
    public final void o(nm6 nm6Var, long j, long j2, boolean z) {
        od8 od8Var = (od8) nm6Var;
        hm6 hm6Var = new hm6(od8Var.a, od8Var.b, j);
        sjb sjbVar = od8Var.d;
        hm6Var.d = sjbVar.c;
        hm6Var.e = sjbVar.d;
        hm6Var.f = j2;
        hm6Var.g = sjbVar.b;
        im6 im6Var = new im6(hm6Var);
        dg3 dg3Var = this.y;
        dg3Var.c.getClass();
        dg3Var.f.p(im6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override
    public final void x(nm6 nm6Var, long j, long j2) {
        od8 od8Var = (od8) nm6Var;
        os5 os5Var = (os5) od8Var.f;
        hm6 hm6Var = new hm6(od8Var.a, od8Var.b, j);
        sjb sjbVar = od8Var.d;
        hm6Var.d = sjbVar.c;
        hm6Var.e = sjbVar.d;
        hm6Var.f = j2;
        hm6Var.g = sjbVar.b;
        im6 im6Var = new im6(hm6Var);
        if (os5Var instanceof js5) {
            d((js5) os5Var, im6Var);
            this.y.f.q(im6Var, 4);
        } else {
            md8 b = md8.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.t(im6Var, 4, b, true);
        }
        this.y.c.getClass();
    }
}
