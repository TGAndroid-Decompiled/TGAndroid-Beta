package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
public final class qc3 implements rd6 {
    public final Uri a;
    public final HashSet b;
    public final v07 c;
    public final n83 d;
    public gk5 e;
    public long f;
    public long h;
    public long n;
    public long r;
    public boolean s;
    public IOException w;
    public boolean x;
    public final sc3 y;

    public qc3(sc3 sc3Var, Uri uri, String str) {
        this.y = sc3Var;
        this.a = uri;
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        hashSet.add(str);
        this.c = new v07("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((l83) sc3Var.a.a).createDataSource();
    }

    @Override
    public final void W0(ud6 ud6Var, long j, long j2, int i) {
        r28 r28Var = (r28) ud6Var;
        od6 od6Var = new od6(r28Var.a, r28Var.b, j);
        if (i != 0) {
            a7b a7bVar = r28Var.d;
            od6Var.d = a7bVar.c;
            od6Var.e = a7bVar.d;
            od6Var.f = j2;
            od6Var.g = a7bVar.b;
        }
        this.y.f.u(new pd6(od6Var), r28Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final Uri a() {
        String str;
        gk5 gk5Var = this.e;
        Uri uri = this.a;
        if (gk5Var != null) {
            fk5 fk5Var = gk5Var.v;
            if (fk5Var.a != -9223372036854775807L || fk5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                gk5 gk5Var2 = this.e;
                if (gk5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(gk5Var2.k + gk5Var2.r.size()));
                    gk5 gk5Var3 = this.e;
                    if (gk5Var3.n != -9223372036854775807L) {
                        pr5 pr5Var = gk5Var3.s;
                        int size = pr5Var.size();
                        if (!pr5Var.isEmpty() && ((bk5) zve.b(pr5Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                fk5 fk5Var2 = this.e.v;
                if (fk5Var2.a != -9223372036854775807L) {
                    if (fk5Var2.b) {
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
        sc3 sc3Var = this.y;
        q28 a = sc3Var.b.a(sc3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        x1f.l(uri, "The uri must be set.");
        d4d d4dVar = new d4d(this.d, new t83(uri, 1, null, map, 0L, -1L, null, 1), a);
        vj5 vj5Var = sc3Var.y;
        String str = null;
        if (vj5Var != null && vj5Var.k) {
            rc3 rc3Var = (rc3) sc3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (rc3Var != null) {
                String str2 = rc3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) zve.a(hashSet, null);
        }
        d4dVar.e = str;
        r28 r28Var = new r28(d4dVar);
        this.c.x0(r28Var, this, sc3Var.c.v3(r28Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (!this.s) {
            v07 v07Var = this.c;
            if (!v07Var.Z() && !v07Var.V()) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = this.n;
                if (elapsedRealtime < j) {
                    this.s = true;
                    this.y.n.postDelayed(new fw2(this, uri, (byte) 26), j - elapsedRealtime);
                    return;
                }
                b(uri);
            }
        }
    }

    public final void d(defpackage.gk5 r74, defpackage.pd6 r75) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qc3.d(gk5, pd6):void");
    }

    @Override
    public final sd6 f2(ud6 ud6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        int i2;
        sd6 sd6Var;
        r28 r28Var = (r28) ud6Var;
        sd6 sd6Var2 = v07.y;
        long j3 = r28Var.a;
        byte b = r28Var.c;
        od6 od6Var = new od6(j3, r28Var.b, j);
        a7b a7bVar = r28Var.d;
        od6Var.d = a7bVar.c;
        od6Var.e = a7bVar.d;
        od6Var.f = j2;
        od6Var.g = a7bVar.b;
        pd6 pd6Var = new pd6(od6Var);
        if (a7bVar.c.getQueryParameter("_HLS_msn") != null) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = iOException instanceof mk5;
        Uri uri = this.a;
        sc3 sc3Var = this.y;
        if (z || z2) {
            if (iOException instanceof ol5) {
                i2 = ((ol5) iOException).c;
            } else {
                i2 = Integer.MAX_VALUE;
            }
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                jp jpVar = sc3Var.f;
                String str = jhc.a;
                jpVar.s(pd6Var, b, iOException, true);
                return sd6Var2;
            }
        }
        dd ddVar = new dd(iOException, i, (byte) 8);
        Iterator it = sc3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((pk5) it.next()).b(uri, ddVar, false);
        }
        qcf qcfVar = sc3Var.c;
        if (z3) {
            qcfVar.getClass();
            long w3 = qcf.w3(ddVar);
            if (w3 != -9223372036854775807L) {
                sd6Var = new sd6(0, w3);
            } else {
                sd6Var = v07.E;
            }
            sd6Var2 = sd6Var;
        }
        boolean a = sd6Var2.a();
        sc3Var.f.s(pd6Var, b, iOException, !a);
        if (!a) {
            qcfVar.getClass();
        }
        return sd6Var2;
    }

    @Override
    public final void g0(ud6 ud6Var, long j, long j2) {
        r28 r28Var = (r28) ud6Var;
        lk5 lk5Var = (lk5) r28Var.f;
        od6 od6Var = new od6(r28Var.a, r28Var.b, j);
        a7b a7bVar = r28Var.d;
        od6Var.d = a7bVar.c;
        od6Var.e = a7bVar.d;
        od6Var.f = j2;
        od6Var.g = a7bVar.b;
        pd6 pd6Var = new pd6(od6Var);
        if (lk5Var instanceof gk5) {
            d((gk5) lk5Var, pd6Var);
            this.y.f.p(pd6Var, 4);
        } else {
            p28 b = p28.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.s(pd6Var, 4, b, true);
        }
        this.y.c.getClass();
    }

    @Override
    public final void w(ud6 ud6Var, long j, long j2, boolean z) {
        r28 r28Var = (r28) ud6Var;
        od6 od6Var = new od6(r28Var.a, r28Var.b, j);
        a7b a7bVar = r28Var.d;
        od6Var.d = a7bVar.c;
        od6Var.e = a7bVar.d;
        od6Var.f = j2;
        od6Var.g = a7bVar.b;
        pd6 pd6Var = new pd6(od6Var);
        sc3 sc3Var = this.y;
        sc3Var.c.getClass();
        sc3Var.f.o(pd6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
