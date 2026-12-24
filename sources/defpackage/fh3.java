package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
public final class fh3 implements tn6 {
    public final Uri a;
    public final HashSet b;
    public final bb7 c;
    public final mc3 d;
    public qt5 e;
    public long f;
    public long h;
    public long n;
    public long r;
    public boolean s;
    public IOException w;
    public boolean x;
    public final hh3 y;

    public fh3(hh3 hh3Var, Uri uri, String str) {
        this.y = hh3Var;
        this.a = uri;
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        hashSet.add(str);
        this.c = new bb7("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((kc3) hh3Var.a.a).createDataSource();
    }

    @Override
    public final void F(wn6 wn6Var, long j, long j2, int i) {
        df8 df8Var = (df8) wn6Var;
        qn6 qn6Var = new qn6(df8Var.a, df8Var.b, j);
        if (i != 0) {
            qlb qlbVar = df8Var.d;
            qn6Var.d = qlbVar.c;
            qn6Var.e = qlbVar.d;
            qn6Var.f = j2;
            qn6Var.g = qlbVar.b;
        }
        this.y.f.v(new rn6(qn6Var), df8Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override
    public final un6 V(wn6 wn6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        int i2;
        un6 un6Var;
        df8 df8Var = (df8) wn6Var;
        un6 un6Var2 = bb7.y;
        long j3 = df8Var.a;
        byte b = df8Var.c;
        qn6 qn6Var = new qn6(j3, df8Var.b, j);
        qlb qlbVar = df8Var.d;
        qn6Var.d = qlbVar.c;
        qn6Var.e = qlbVar.d;
        qn6Var.f = j2;
        qn6Var.g = qlbVar.b;
        rn6 rn6Var = new rn6(qn6Var);
        if (qlbVar.c.getQueryParameter("_HLS_msn") != null) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = iOException instanceof wt5;
        Uri uri = this.a;
        hh3 hh3Var = this.y;
        if (z || z2) {
            if (iOException instanceof yu5) {
                i2 = ((yu5) iOException).c;
            } else {
                i2 = Integer.MAX_VALUE;
            }
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                lr lrVar = hh3Var.f;
                String str = ayc.a;
                lrVar.t(rn6Var, b, iOException, true);
                return un6Var2;
            }
        }
        re reVar = new re(iOException, i, (byte) 6);
        Iterator it = hh3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((zt5) it.next()).c(uri, reVar, false);
        }
        sye syeVar = hh3Var.c;
        if (z3) {
            syeVar.getClass();
            long i3 = sye.i(reVar);
            if (i3 != -9223372036854775807L) {
                un6Var = new un6(0, i3);
            } else {
                un6Var = bb7.H;
            }
            un6Var2 = un6Var;
        }
        boolean a = un6Var2.a();
        hh3Var.f.t(rn6Var, b, iOException, !a);
        if (!a) {
            syeVar.getClass();
        }
        return un6Var2;
    }

    public final Uri a() {
        String str;
        qt5 qt5Var = this.e;
        Uri uri = this.a;
        if (qt5Var != null) {
            pt5 pt5Var = qt5Var.v;
            if (pt5Var.a != -9223372036854775807L || pt5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                qt5 qt5Var2 = this.e;
                if (qt5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(qt5Var2.k + qt5Var2.r.size()));
                    qt5 qt5Var3 = this.e;
                    if (qt5Var3.n != -9223372036854775807L) {
                        b16 b16Var = qt5Var3.s;
                        int size = b16Var.size();
                        if (!b16Var.isEmpty() && ((lt5) xef.c(b16Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                pt5 pt5Var2 = this.e.v;
                if (pt5Var2.a != -9223372036854775807L) {
                    if (pt5Var2.b) {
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
        hh3 hh3Var = this.y;
        cf8 d = hh3Var.b.d(hh3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        alf.l(uri, "The uri must be set.");
        omd omdVar = new omd(this.d, new sc3(uri, 1, null, map, 0L, -1L, null, 1), d);
        ft5 ft5Var = hh3Var.y;
        String str = null;
        if (ft5Var != null && ft5Var.k) {
            gh3 gh3Var = (gh3) hh3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (gh3Var != null) {
                String str2 = gh3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) xef.b(hashSet, null);
        }
        omdVar.e = str;
        df8 df8Var = new df8(omdVar);
        this.c.C0(df8Var, this, hh3Var.c.e(df8Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (!this.s) {
            bb7 bb7Var = this.c;
            if (!bb7Var.d0() && !bb7Var.Y()) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = this.n;
                if (elapsedRealtime < j) {
                    this.s = true;
                    this.y.n.postDelayed(new a03(this, uri, (byte) 27), j - elapsedRealtime);
                    return;
                }
                b(uri);
            }
        }
    }

    public final void d(defpackage.qt5 r74, defpackage.rn6 r75) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fh3.d(qt5, rn6):void");
    }

    @Override
    public final void l(wn6 wn6Var, long j, long j2, boolean z) {
        df8 df8Var = (df8) wn6Var;
        qn6 qn6Var = new qn6(df8Var.a, df8Var.b, j);
        qlb qlbVar = df8Var.d;
        qn6Var.d = qlbVar.c;
        qn6Var.e = qlbVar.d;
        qn6Var.f = j2;
        qn6Var.g = qlbVar.b;
        rn6 rn6Var = new rn6(qn6Var);
        hh3 hh3Var = this.y;
        hh3Var.c.getClass();
        hh3Var.f.p(rn6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override
    public final void u(wn6 wn6Var, long j, long j2) {
        df8 df8Var = (df8) wn6Var;
        vt5 vt5Var = (vt5) df8Var.f;
        qn6 qn6Var = new qn6(df8Var.a, df8Var.b, j);
        qlb qlbVar = df8Var.d;
        qn6Var.d = qlbVar.c;
        qn6Var.e = qlbVar.d;
        qn6Var.f = j2;
        qn6Var.g = qlbVar.b;
        rn6 rn6Var = new rn6(qn6Var);
        if (vt5Var instanceof qt5) {
            d((qt5) vt5Var, rn6Var);
            this.y.f.q(rn6Var, 4);
        } else {
            bf8 b = bf8.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.t(rn6Var, 4, b, true);
        }
        this.y.c.getClass();
    }
}
