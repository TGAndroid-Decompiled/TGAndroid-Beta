package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
public final class be3 implements sh6 {
    public final Uri a;
    public final HashSet b;
    public final b57 c;
    public final x93 d;
    public co5 e;
    public long f;
    public long h;
    public long n;
    public long r;
    public boolean s;
    public IOException w;
    public boolean x;
    public final de3 y;

    public be3(de3 de3Var, Uri uri, String str) {
        this.y = de3Var;
        this.a = uri;
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        hashSet.add(str);
        this.c = new b57("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((v93) de3Var.a.b).createDataSource();
    }

    @Override
    public final th6 K(vh6 vh6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        int i2;
        th6 th6Var;
        r88 r88Var = (r88) vh6Var;
        th6 th6Var2 = b57.y;
        long j3 = r88Var.a;
        byte b = r88Var.c;
        ph6 ph6Var = new ph6(j3, r88Var.b, j);
        udb udbVar = r88Var.d;
        ph6Var.d = udbVar.c;
        ph6Var.e = udbVar.d;
        ph6Var.f = j2;
        ph6Var.g = udbVar.b;
        qh6 qh6Var = new qh6(ph6Var);
        if (udbVar.c.getQueryParameter("_HLS_msn") != null) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = iOException instanceof io5;
        Uri uri = this.a;
        de3 de3Var = this.y;
        if (z || z2) {
            if (iOException instanceof kp5) {
                i2 = ((kp5) iOException).c;
            } else {
                i2 = Integer.MAX_VALUE;
            }
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                kq kqVar = de3Var.f;
                String str = spc.a;
                kqVar.t(qh6Var, b, iOException, true);
                return th6Var2;
            }
        }
        qd qdVar = new qd(iOException, i, (byte) 7);
        Iterator it = de3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((lo5) it.next()).b(uri, qdVar, false);
        }
        llf llfVar = de3Var.c;
        if (z3) {
            llfVar.getClass();
            long w3 = llf.w3(qdVar);
            if (w3 != -9223372036854775807L) {
                th6Var = new th6(0, w3);
            } else {
                th6Var = b57.E;
            }
            th6Var2 = th6Var;
        }
        boolean a = th6Var2.a();
        de3Var.f.t(qh6Var, b, iOException, !a);
        if (!a) {
            llfVar.getClass();
        }
        return th6Var2;
    }

    public final Uri a() {
        String str;
        co5 co5Var = this.e;
        Uri uri = this.a;
        if (co5Var != null) {
            bo5 bo5Var = co5Var.v;
            if (bo5Var.a != -9223372036854775807L || bo5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                co5 co5Var2 = this.e;
                if (co5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(co5Var2.k + co5Var2.r.size()));
                    co5 co5Var3 = this.e;
                    if (co5Var3.n != -9223372036854775807L) {
                        lv5 lv5Var = co5Var3.s;
                        int size = lv5Var.size();
                        if (!lv5Var.isEmpty() && ((xn5) t4f.b(lv5Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                bo5 bo5Var2 = this.e.v;
                if (bo5Var2.a != -9223372036854775807L) {
                    if (bo5Var2.b) {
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
        de3 de3Var = this.y;
        q88 e = de3Var.b.e(de3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        vaf.l(uri, "The uri must be set.");
        yja yjaVar = new yja(this.d, new da3(uri, 1, null, map, 0L, -1L, null, 1), e);
        rn5 rn5Var = de3Var.y;
        String str = null;
        if (rn5Var != null && rn5Var.k) {
            ce3 ce3Var = (ce3) de3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (ce3Var != null) {
                String str2 = ce3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) t4f.a(hashSet, null);
        }
        yjaVar.b = str;
        r88 r88Var = new r88(yjaVar);
        this.c.x0(r88Var, this, de3Var.c.v3(r88Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (!this.s) {
            b57 b57Var = this.c;
            if (!b57Var.a0() && !b57Var.W()) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = this.n;
                if (elapsedRealtime < j) {
                    this.s = true;
                    this.y.n.postDelayed(new qy2(this, uri, (byte) 25), j - elapsedRealtime);
                    return;
                }
                b(uri);
            }
        }
    }

    @Override
    public final void d(vh6 vh6Var, long j, long j2, boolean z) {
        r88 r88Var = (r88) vh6Var;
        ph6 ph6Var = new ph6(r88Var.a, r88Var.b, j);
        udb udbVar = r88Var.d;
        ph6Var.d = udbVar.c;
        ph6Var.e = udbVar.d;
        ph6Var.f = j2;
        ph6Var.g = udbVar.b;
        qh6 qh6Var = new qh6(ph6Var);
        de3 de3Var = this.y;
        de3Var.c.getClass();
        de3Var.f.p(qh6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void e(defpackage.co5 r74, defpackage.qh6 r75) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.be3.e(co5, qh6):void");
    }

    @Override
    public final void m(vh6 vh6Var, long j, long j2) {
        r88 r88Var = (r88) vh6Var;
        ho5 ho5Var = (ho5) r88Var.f;
        ph6 ph6Var = new ph6(r88Var.a, r88Var.b, j);
        udb udbVar = r88Var.d;
        ph6Var.d = udbVar.c;
        ph6Var.e = udbVar.d;
        ph6Var.f = j2;
        ph6Var.g = udbVar.b;
        qh6 qh6Var = new qh6(ph6Var);
        if (ho5Var instanceof co5) {
            e((co5) ho5Var, qh6Var);
            this.y.f.q(qh6Var, 4);
        } else {
            p88 b = p88.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.t(qh6Var, 4, b, true);
        }
        this.y.c.getClass();
    }

    @Override
    public final void u(vh6 vh6Var, long j, long j2, int i) {
        r88 r88Var = (r88) vh6Var;
        ph6 ph6Var = new ph6(r88Var.a, r88Var.b, j);
        if (i != 0) {
            udb udbVar = r88Var.d;
            ph6Var.d = udbVar.c;
            ph6Var.e = udbVar.d;
            ph6Var.f = j2;
            ph6Var.g = udbVar.b;
        }
        this.y.f.v(new qh6(ph6Var), r88Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }
}
