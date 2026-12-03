package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
public final class jd3 implements ke6 {
    public final Uri a;
    public final HashSet b;
    public final n17 c;
    public final g93 d;
    public zk5 e;
    public long f;
    public long h;
    public long n;
    public long r;
    public boolean s;
    public IOException w;
    public boolean x;
    public final ld3 y;

    public jd3(ld3 ld3Var, Uri uri, String str) {
        this.y = ld3Var;
        this.a = uri;
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        hashSet.add(str);
        this.c = new n17("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((e93) ld3Var.a.a).createDataSource();
    }

    @Override
    public final void R0(ne6 ne6Var, long j, long j2, int i) {
        h38 h38Var = (h38) ne6Var;
        he6 he6Var = new he6(h38Var.a, h38Var.b, j);
        if (i != 0) {
            t7b t7bVar = h38Var.d;
            he6Var.d = t7bVar.c;
            he6Var.e = t7bVar.d;
            he6Var.f = j2;
            he6Var.g = t7bVar.b;
        }
        this.y.f.v(new ie6(he6Var), h38Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final Uri a() {
        String str;
        zk5 zk5Var = this.e;
        Uri uri = this.a;
        if (zk5Var != null) {
            yk5 yk5Var = zk5Var.v;
            if (yk5Var.a != -9223372036854775807L || yk5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                zk5 zk5Var2 = this.e;
                if (zk5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(zk5Var2.k + zk5Var2.r.size()));
                    zk5 zk5Var3 = this.e;
                    if (zk5Var3.n != -9223372036854775807L) {
                        is5 is5Var = zk5Var3.s;
                        int size = is5Var.size();
                        if (!is5Var.isEmpty() && ((uk5) xwe.b(is5Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                yk5 yk5Var2 = this.e.v;
                if (yk5Var2.a != -9223372036854775807L) {
                    if (yk5Var2.b) {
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
        ld3 ld3Var = this.y;
        g38 e = ld3Var.b.e(ld3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        v2f.l(uri, "The uri must be set.");
        c5d c5dVar = new c5d(this.d, new m93(uri, 1, null, map, 0L, -1L, null, 1), e);
        ok5 ok5Var = ld3Var.y;
        String str = null;
        if (ok5Var != null && ok5Var.k) {
            kd3 kd3Var = (kd3) ld3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (kd3Var != null) {
                String str2 = kd3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) xwe.a(hashSet, null);
        }
        c5dVar.e = str;
        h38 h38Var = new h38(c5dVar);
        this.c.y0(h38Var, this, ld3Var.c.v3(h38Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (!this.s) {
            n17 n17Var = this.c;
            if (!n17Var.Z() && !n17Var.V()) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = this.n;
                if (elapsedRealtime < j) {
                    this.s = true;
                    this.y.n.postDelayed(new yw2(this, uri, (byte) 26), j - elapsedRealtime);
                    return;
                }
                b(uri);
            }
        }
    }

    @Override
    public final le6 c2(ne6 ne6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        int i2;
        le6 le6Var;
        h38 h38Var = (h38) ne6Var;
        le6 le6Var2 = n17.y;
        long j3 = h38Var.a;
        byte b = h38Var.c;
        he6 he6Var = new he6(j3, h38Var.b, j);
        t7b t7bVar = h38Var.d;
        he6Var.d = t7bVar.c;
        he6Var.e = t7bVar.d;
        he6Var.f = j2;
        he6Var.g = t7bVar.b;
        ie6 ie6Var = new ie6(he6Var);
        if (t7bVar.c.getQueryParameter("_HLS_msn") != null) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = iOException instanceof fl5;
        Uri uri = this.a;
        ld3 ld3Var = this.y;
        if (z || z2) {
            if (iOException instanceof hm5) {
                i2 = ((hm5) iOException).c;
            } else {
                i2 = Integer.MAX_VALUE;
            }
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                wp wpVar = ld3Var.f;
                String str = gic.a;
                wpVar.s(ie6Var, b, iOException, true);
                return le6Var2;
            }
        }
        ld ldVar = new ld(iOException, i, (byte) 8);
        Iterator it = ld3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((il5) it.next()).b(uri, ldVar, false);
        }
        qdf qdfVar = ld3Var.c;
        if (z3) {
            qdfVar.getClass();
            long w3 = qdf.w3(ldVar);
            if (w3 != -9223372036854775807L) {
                le6Var = new le6(0, w3);
            } else {
                le6Var = n17.E;
            }
            le6Var2 = le6Var;
        }
        boolean a = le6Var2.a();
        ld3Var.f.s(ie6Var, b, iOException, !a);
        if (!a) {
            qdfVar.getClass();
        }
        return le6Var2;
    }

    public final void d(defpackage.zk5 r74, defpackage.ie6 r75) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jd3.d(zk5, ie6):void");
    }

    @Override
    public final void f0(ne6 ne6Var, long j, long j2) {
        h38 h38Var = (h38) ne6Var;
        el5 el5Var = (el5) h38Var.f;
        he6 he6Var = new he6(h38Var.a, h38Var.b, j);
        t7b t7bVar = h38Var.d;
        he6Var.d = t7bVar.c;
        he6Var.e = t7bVar.d;
        he6Var.f = j2;
        he6Var.g = t7bVar.b;
        ie6 ie6Var = new ie6(he6Var);
        if (el5Var instanceof zk5) {
            d((zk5) el5Var, ie6Var);
            this.y.f.p(ie6Var, 4);
        } else {
            f38 b = f38.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.s(ie6Var, 4, b, true);
        }
        this.y.c.getClass();
    }

    @Override
    public final void w(ne6 ne6Var, long j, long j2, boolean z) {
        h38 h38Var = (h38) ne6Var;
        he6 he6Var = new he6(h38Var.a, h38Var.b, j);
        t7b t7bVar = h38Var.d;
        he6Var.d = t7bVar.c;
        he6Var.e = t7bVar.d;
        he6Var.f = j2;
        he6Var.g = t7bVar.b;
        ie6 ie6Var = new ie6(he6Var);
        ld3 ld3Var = this.y;
        ld3Var.c.getClass();
        ld3Var.f.o(ie6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
