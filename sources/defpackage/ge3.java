package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
public final class ge3 implements gh6 {
    public final Uri a;
    public final HashSet b;
    public final y37 c;
    public final ca3 d;
    public rn5 e;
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
        this.c = new y37("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((aa3) ie3Var.a.a).createDataSource();
    }

    public final Uri a() {
        String str;
        rn5 rn5Var = this.e;
        Uri uri = this.a;
        if (rn5Var != null) {
            qn5 qn5Var = rn5Var.v;
            if (qn5Var.a != -9223372036854775807L || qn5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                rn5 rn5Var2 = this.e;
                if (rn5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(rn5Var2.k + rn5Var2.r.size()));
                    rn5 rn5Var3 = this.e;
                    if (rn5Var3.n != -9223372036854775807L) {
                        bv5 bv5Var = rn5Var3.s;
                        int size = bv5Var.size();
                        if (!bv5Var.isEmpty() && ((mn5) p1f.b(bv5Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                qn5 qn5Var2 = this.e.v;
                if (qn5Var2.a != -9223372036854775807L) {
                    if (qn5Var2.b) {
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
        z68 a = ie3Var.b.a(ie3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        o7f.l(uri, "The uri must be set.");
        cia ciaVar = new cia(this.d, new ia3(uri, 1, null, map, 0L, -1L, null, 1), a);
        gn5 gn5Var = ie3Var.y;
        String str = null;
        if (gn5Var != null && gn5Var.k) {
            he3 he3Var = (he3) ie3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (he3Var != null) {
                String str2 = he3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) p1f.a(hashSet, null);
        }
        ciaVar.b = str;
        a78 a78Var = new a78(ciaVar);
        this.c.s0(a78Var, this, ie3Var.c.v3(a78Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (!this.s) {
            y37 y37Var = this.c;
            if (!y37Var.Y() && !y37Var.T()) {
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

    public final void d(defpackage.rn5 r74, defpackage.eh6 r75) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ge3.d(rn5, eh6):void");
    }

    @Override
    public final void i(jh6 jh6Var, long j, long j2, boolean z) {
        a78 a78Var = (a78) jh6Var;
        dh6 dh6Var = new dh6(a78Var.a, a78Var.b, j);
        acb acbVar = a78Var.d;
        dh6Var.d = acbVar.c;
        dh6Var.e = acbVar.d;
        dh6Var.f = j2;
        dh6Var.g = acbVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        ie3 ie3Var = this.y;
        ie3Var.c.getClass();
        ie3Var.f.o(eh6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override
    public final void l(jh6 jh6Var, long j, long j2) {
        a78 a78Var = (a78) jh6Var;
        wn5 wn5Var = (wn5) a78Var.f;
        dh6 dh6Var = new dh6(a78Var.a, a78Var.b, j);
        acb acbVar = a78Var.d;
        dh6Var.d = acbVar.c;
        dh6Var.e = acbVar.d;
        dh6Var.f = j2;
        dh6Var.g = acbVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        if (wn5Var instanceof rn5) {
            d((rn5) wn5Var, eh6Var);
            this.y.f.p(eh6Var, 4);
        } else {
            y68 b = y68.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.s(eh6Var, 4, b, true);
        }
        this.y.c.getClass();
    }

    @Override
    public final void r(jh6 jh6Var, long j, long j2, int i) {
        a78 a78Var = (a78) jh6Var;
        dh6 dh6Var = new dh6(a78Var.a, a78Var.b, j);
        if (i != 0) {
            acb acbVar = a78Var.d;
            dh6Var.d = acbVar.c;
            dh6Var.e = acbVar.d;
            dh6Var.f = j2;
            dh6Var.g = acbVar.b;
        }
        this.y.f.u(new eh6(dh6Var), a78Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override
    public final hh6 z(jh6 jh6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        int i2;
        hh6 hh6Var;
        a78 a78Var = (a78) jh6Var;
        hh6 hh6Var2 = y37.y;
        long j3 = a78Var.a;
        byte b = a78Var.c;
        dh6 dh6Var = new dh6(j3, a78Var.b, j);
        acb acbVar = a78Var.d;
        dh6Var.d = acbVar.c;
        dh6Var.e = acbVar.d;
        dh6Var.f = j2;
        dh6Var.g = acbVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        if (acbVar.c.getQueryParameter("_HLS_msn") != null) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = iOException instanceof xn5;
        Uri uri = this.a;
        ie3 ie3Var = this.y;
        if (z || z2) {
            if (iOException instanceof zo5) {
                i2 = ((zo5) iOException).c;
            } else {
                i2 = Integer.MAX_VALUE;
            }
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                kq kqVar = ie3Var.f;
                String str = smc.a;
                kqVar.s(eh6Var, b, iOException, true);
                return hh6Var2;
            }
        }
        qd qdVar = new qd(iOException, i, (byte) 8);
        Iterator it = ie3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((ao5) it.next()).b(uri, qdVar, false);
        }
        cif cifVar = ie3Var.c;
        if (z3) {
            cifVar.getClass();
            long w3 = cif.w3(qdVar);
            if (w3 != -9223372036854775807L) {
                hh6Var = new hh6(0, w3);
            } else {
                hh6Var = y37.E;
            }
            hh6Var2 = hh6Var;
        }
        boolean a = hh6Var2.a();
        ie3Var.f.s(eh6Var, b, iOException, !a);
        if (!a) {
            cifVar.getClass();
        }
        return hh6Var2;
    }
}
