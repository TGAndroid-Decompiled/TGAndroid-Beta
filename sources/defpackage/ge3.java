package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
public final class ge3 implements eh6 {
    public final Uri a;
    public final HashSet b;
    public final w37 c;
    public final ca3 d;
    public pn5 e;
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
        this.c = new w37("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((aa3) ie3Var.a.a).createDataSource();
    }

    public final Uri a() {
        String str;
        pn5 pn5Var = this.e;
        Uri uri = this.a;
        if (pn5Var != null) {
            on5 on5Var = pn5Var.v;
            if (on5Var.a != -9223372036854775807L || on5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                pn5 pn5Var2 = this.e;
                if (pn5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(pn5Var2.k + pn5Var2.r.size()));
                    pn5 pn5Var3 = this.e;
                    if (pn5Var3.n != -9223372036854775807L) {
                        zu5 zu5Var = pn5Var3.s;
                        int size = zu5Var.size();
                        if (!zu5Var.isEmpty() && ((kn5) n1f.b(zu5Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                on5 on5Var2 = this.e.v;
                if (on5Var2.a != -9223372036854775807L) {
                    if (on5Var2.b) {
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
        x68 a = ie3Var.b.a(ie3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        m7f.l(uri, "The uri must be set.");
        aia aiaVar = new aia(this.d, new ia3(uri, 1, null, map, 0L, -1L, null, 1), a);
        en5 en5Var = ie3Var.y;
        String str = null;
        if (en5Var != null && en5Var.k) {
            he3 he3Var = (he3) ie3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (he3Var != null) {
                String str2 = he3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) n1f.a(hashSet, null);
        }
        aiaVar.b = str;
        y68 y68Var = new y68(aiaVar);
        this.c.s0(y68Var, this, ie3Var.c.v3(y68Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (!this.s) {
            w37 w37Var = this.c;
            if (!w37Var.Y() && !w37Var.T()) {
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

    public final void d(defpackage.pn5 r74, defpackage.ch6 r75) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ge3.d(pn5, ch6):void");
    }

    @Override
    public final void i(hh6 hh6Var, long j, long j2, boolean z) {
        y68 y68Var = (y68) hh6Var;
        bh6 bh6Var = new bh6(y68Var.a, y68Var.b, j);
        ybb ybbVar = y68Var.d;
        bh6Var.d = ybbVar.c;
        bh6Var.e = ybbVar.d;
        bh6Var.f = j2;
        bh6Var.g = ybbVar.b;
        ch6 ch6Var = new ch6(bh6Var);
        ie3 ie3Var = this.y;
        ie3Var.c.getClass();
        ie3Var.f.o(ch6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override
    public final void l(hh6 hh6Var, long j, long j2) {
        y68 y68Var = (y68) hh6Var;
        un5 un5Var = (un5) y68Var.f;
        bh6 bh6Var = new bh6(y68Var.a, y68Var.b, j);
        ybb ybbVar = y68Var.d;
        bh6Var.d = ybbVar.c;
        bh6Var.e = ybbVar.d;
        bh6Var.f = j2;
        bh6Var.g = ybbVar.b;
        ch6 ch6Var = new ch6(bh6Var);
        if (un5Var instanceof pn5) {
            d((pn5) un5Var, ch6Var);
            this.y.f.p(ch6Var, 4);
        } else {
            w68 b = w68.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.s(ch6Var, 4, b, true);
        }
        this.y.c.getClass();
    }

    @Override
    public final void r(hh6 hh6Var, long j, long j2, int i) {
        y68 y68Var = (y68) hh6Var;
        bh6 bh6Var = new bh6(y68Var.a, y68Var.b, j);
        if (i != 0) {
            ybb ybbVar = y68Var.d;
            bh6Var.d = ybbVar.c;
            bh6Var.e = ybbVar.d;
            bh6Var.f = j2;
            bh6Var.g = ybbVar.b;
        }
        this.y.f.u(new ch6(bh6Var), y68Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override
    public final fh6 z(hh6 hh6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        int i2;
        fh6 fh6Var;
        y68 y68Var = (y68) hh6Var;
        fh6 fh6Var2 = w37.y;
        long j3 = y68Var.a;
        byte b = y68Var.c;
        bh6 bh6Var = new bh6(j3, y68Var.b, j);
        ybb ybbVar = y68Var.d;
        bh6Var.d = ybbVar.c;
        bh6Var.e = ybbVar.d;
        bh6Var.f = j2;
        bh6Var.g = ybbVar.b;
        ch6 ch6Var = new ch6(bh6Var);
        if (ybbVar.c.getQueryParameter("_HLS_msn") != null) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = iOException instanceof vn5;
        Uri uri = this.a;
        ie3 ie3Var = this.y;
        if (z || z2) {
            if (iOException instanceof xo5) {
                i2 = ((xo5) iOException).c;
            } else {
                i2 = Integer.MAX_VALUE;
            }
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                kq kqVar = ie3Var.f;
                String str = pmc.a;
                kqVar.s(ch6Var, b, iOException, true);
                return fh6Var2;
            }
        }
        qd qdVar = new qd(iOException, i, (byte) 8);
        Iterator it = ie3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((yn5) it.next()).b(uri, qdVar, false);
        }
        aif aifVar = ie3Var.c;
        if (z3) {
            aifVar.getClass();
            long w3 = aif.w3(qdVar);
            if (w3 != -9223372036854775807L) {
                fh6Var = new fh6(0, w3);
            } else {
                fh6Var = w37.E;
            }
            fh6Var2 = fh6Var;
        }
        boolean a = fh6Var2.a();
        ie3Var.f.s(ch6Var, b, iOException, !a);
        if (!a) {
            aifVar.getClass();
        }
        return fh6Var2;
    }
}
