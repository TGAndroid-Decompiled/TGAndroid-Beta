package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
public final class jd3 implements le6 {
    public final Uri a;
    public final HashSet b;
    public final o17 c;
    public final g93 d;
    public al5 e;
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
        this.c = new o17("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((e93) ld3Var.a.a).createDataSource();
    }

    @Override
    public final void R0(oe6 oe6Var, long j, long j2, int i) {
        i38 i38Var = (i38) oe6Var;
        ie6 ie6Var = new ie6(i38Var.a, i38Var.b, j);
        if (i != 0) {
            u7b u7bVar = i38Var.d;
            ie6Var.d = u7bVar.c;
            ie6Var.e = u7bVar.d;
            ie6Var.f = j2;
            ie6Var.g = u7bVar.b;
        }
        this.y.f.v(new je6(ie6Var), i38Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final Uri a() {
        String str;
        al5 al5Var = this.e;
        Uri uri = this.a;
        if (al5Var != null) {
            zk5 zk5Var = al5Var.v;
            if (zk5Var.a != -9223372036854775807L || zk5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                al5 al5Var2 = this.e;
                if (al5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(al5Var2.k + al5Var2.r.size()));
                    al5 al5Var3 = this.e;
                    if (al5Var3.n != -9223372036854775807L) {
                        js5 js5Var = al5Var3.s;
                        int size = js5Var.size();
                        if (!js5Var.isEmpty() && ((vk5) ywe.b(js5Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                zk5 zk5Var2 = this.e.v;
                if (zk5Var2.a != -9223372036854775807L) {
                    if (zk5Var2.b) {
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
        h38 e = ld3Var.b.e(ld3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        w2f.l(uri, "The uri must be set.");
        d5d d5dVar = new d5d(this.d, new m93(uri, 1, null, map, 0L, -1L, null, 1), e);
        pk5 pk5Var = ld3Var.y;
        String str = null;
        if (pk5Var != null && pk5Var.k) {
            kd3 kd3Var = (kd3) ld3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (kd3Var != null) {
                String str2 = kd3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) ywe.a(hashSet, null);
        }
        d5dVar.e = str;
        i38 i38Var = new i38(d5dVar);
        this.c.y0(i38Var, this, ld3Var.c.v3(i38Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (!this.s) {
            o17 o17Var = this.c;
            if (!o17Var.Z() && !o17Var.V()) {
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
    public final me6 c2(oe6 oe6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        int i2;
        me6 me6Var;
        i38 i38Var = (i38) oe6Var;
        me6 me6Var2 = o17.y;
        long j3 = i38Var.a;
        byte b = i38Var.c;
        ie6 ie6Var = new ie6(j3, i38Var.b, j);
        u7b u7bVar = i38Var.d;
        ie6Var.d = u7bVar.c;
        ie6Var.e = u7bVar.d;
        ie6Var.f = j2;
        ie6Var.g = u7bVar.b;
        je6 je6Var = new je6(ie6Var);
        if (u7bVar.c.getQueryParameter("_HLS_msn") != null) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = iOException instanceof gl5;
        Uri uri = this.a;
        ld3 ld3Var = this.y;
        if (z || z2) {
            if (iOException instanceof im5) {
                i2 = ((im5) iOException).c;
            } else {
                i2 = Integer.MAX_VALUE;
            }
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                wp wpVar = ld3Var.f;
                String str = hic.a;
                wpVar.s(je6Var, b, iOException, true);
                return me6Var2;
            }
        }
        ld ldVar = new ld(iOException, i, (byte) 8);
        Iterator it = ld3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((jl5) it.next()).b(uri, ldVar, false);
        }
        rdf rdfVar = ld3Var.c;
        if (z3) {
            rdfVar.getClass();
            long w3 = rdf.w3(ldVar);
            if (w3 != -9223372036854775807L) {
                me6Var = new me6(0, w3);
            } else {
                me6Var = o17.E;
            }
            me6Var2 = me6Var;
        }
        boolean a = me6Var2.a();
        ld3Var.f.s(je6Var, b, iOException, !a);
        if (!a) {
            rdfVar.getClass();
        }
        return me6Var2;
    }

    public final void d(defpackage.al5 r74, defpackage.je6 r75) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jd3.d(al5, je6):void");
    }

    @Override
    public final void f0(oe6 oe6Var, long j, long j2) {
        i38 i38Var = (i38) oe6Var;
        fl5 fl5Var = (fl5) i38Var.f;
        ie6 ie6Var = new ie6(i38Var.a, i38Var.b, j);
        u7b u7bVar = i38Var.d;
        ie6Var.d = u7bVar.c;
        ie6Var.e = u7bVar.d;
        ie6Var.f = j2;
        ie6Var.g = u7bVar.b;
        je6 je6Var = new je6(ie6Var);
        if (fl5Var instanceof al5) {
            d((al5) fl5Var, je6Var);
            this.y.f.p(je6Var, 4);
        } else {
            g38 b = g38.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.s(je6Var, 4, b, true);
        }
        this.y.c.getClass();
    }

    @Override
    public final void w(oe6 oe6Var, long j, long j2, boolean z) {
        i38 i38Var = (i38) oe6Var;
        ie6 ie6Var = new ie6(i38Var.a, i38Var.b, j);
        u7b u7bVar = i38Var.d;
        ie6Var.d = u7bVar.c;
        ie6Var.e = u7bVar.d;
        ie6Var.f = j2;
        ie6Var.g = u7bVar.b;
        je6 je6Var = new je6(ie6Var);
        ld3 ld3Var = this.y;
        ld3Var.c.getClass();
        ld3Var.f.o(je6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
