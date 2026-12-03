package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
public final class kd3 implements me6 {
    public final Uri a;
    public final HashSet b;
    public final p17 c;
    public final h93 d;
    public bl5 e;
    public long f;
    public long h;
    public long n;
    public long r;
    public boolean s;
    public IOException w;
    public boolean x;
    public final md3 y;

    public kd3(md3 md3Var, Uri uri, String str) {
        this.y = md3Var;
        this.a = uri;
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        hashSet.add(str);
        this.c = new p17("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((f93) md3Var.a.a).createDataSource();
    }

    @Override
    public final void R0(pe6 pe6Var, long j, long j2, int i) {
        i38 i38Var = (i38) pe6Var;
        je6 je6Var = new je6(i38Var.a, i38Var.b, j);
        if (i != 0) {
            u7b u7bVar = i38Var.d;
            je6Var.d = u7bVar.c;
            je6Var.e = u7bVar.d;
            je6Var.f = j2;
            je6Var.g = u7bVar.b;
        }
        this.y.f.v(new ke6(je6Var), i38Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final Uri a() {
        String str;
        bl5 bl5Var = this.e;
        Uri uri = this.a;
        if (bl5Var != null) {
            al5 al5Var = bl5Var.v;
            if (al5Var.a != -9223372036854775807L || al5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                bl5 bl5Var2 = this.e;
                if (bl5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(bl5Var2.k + bl5Var2.r.size()));
                    bl5 bl5Var3 = this.e;
                    if (bl5Var3.n != -9223372036854775807L) {
                        ks5 ks5Var = bl5Var3.s;
                        int size = ks5Var.size();
                        if (!ks5Var.isEmpty() && ((wk5) xwe.b(ks5Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                al5 al5Var2 = this.e.v;
                if (al5Var2.a != -9223372036854775807L) {
                    if (al5Var2.b) {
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
        md3 md3Var = this.y;
        h38 e = md3Var.b.e(md3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        v2f.l(uri, "The uri must be set.");
        d5d d5dVar = new d5d(this.d, new n93(uri, 1, null, map, 0L, -1L, null, 1), e);
        qk5 qk5Var = md3Var.y;
        String str = null;
        if (qk5Var != null && qk5Var.k) {
            ld3 ld3Var = (ld3) md3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (ld3Var != null) {
                String str2 = ld3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) xwe.a(hashSet, null);
        }
        d5dVar.e = str;
        i38 i38Var = new i38(d5dVar);
        this.c.y0(i38Var, this, md3Var.c.v3(i38Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (!this.s) {
            p17 p17Var = this.c;
            if (!p17Var.Z() && !p17Var.V()) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = this.n;
                if (elapsedRealtime < j) {
                    this.s = true;
                    this.y.n.postDelayed(new zw2(this, uri, (byte) 26), j - elapsedRealtime);
                    return;
                }
                b(uri);
            }
        }
    }

    @Override
    public final ne6 c2(pe6 pe6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        int i2;
        ne6 ne6Var;
        i38 i38Var = (i38) pe6Var;
        ne6 ne6Var2 = p17.y;
        long j3 = i38Var.a;
        byte b = i38Var.c;
        je6 je6Var = new je6(j3, i38Var.b, j);
        u7b u7bVar = i38Var.d;
        je6Var.d = u7bVar.c;
        je6Var.e = u7bVar.d;
        je6Var.f = j2;
        je6Var.g = u7bVar.b;
        ke6 ke6Var = new ke6(je6Var);
        if (u7bVar.c.getQueryParameter("_HLS_msn") != null) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = iOException instanceof hl5;
        Uri uri = this.a;
        md3 md3Var = this.y;
        if (z || z2) {
            if (iOException instanceof jm5) {
                i2 = ((jm5) iOException).c;
            } else {
                i2 = Integer.MAX_VALUE;
            }
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                xp xpVar = md3Var.f;
                String str = hic.a;
                xpVar.s(ke6Var, b, iOException, true);
                return ne6Var2;
            }
        }
        md mdVar = new md(iOException, i, (byte) 8);
        Iterator it = md3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((kl5) it.next()).b(uri, mdVar, false);
        }
        qdf qdfVar = md3Var.c;
        if (z3) {
            qdfVar.getClass();
            long w3 = qdf.w3(mdVar);
            if (w3 != -9223372036854775807L) {
                ne6Var = new ne6(0, w3);
            } else {
                ne6Var = p17.E;
            }
            ne6Var2 = ne6Var;
        }
        boolean a = ne6Var2.a();
        md3Var.f.s(ke6Var, b, iOException, !a);
        if (!a) {
            qdfVar.getClass();
        }
        return ne6Var2;
    }

    public final void d(defpackage.bl5 r74, defpackage.ke6 r75) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kd3.d(bl5, ke6):void");
    }

    @Override
    public final void f0(pe6 pe6Var, long j, long j2) {
        i38 i38Var = (i38) pe6Var;
        gl5 gl5Var = (gl5) i38Var.f;
        je6 je6Var = new je6(i38Var.a, i38Var.b, j);
        u7b u7bVar = i38Var.d;
        je6Var.d = u7bVar.c;
        je6Var.e = u7bVar.d;
        je6Var.f = j2;
        je6Var.g = u7bVar.b;
        ke6 ke6Var = new ke6(je6Var);
        if (gl5Var instanceof bl5) {
            d((bl5) gl5Var, ke6Var);
            this.y.f.p(ke6Var, 4);
        } else {
            g38 b = g38.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.s(ke6Var, 4, b, true);
        }
        this.y.c.getClass();
    }

    @Override
    public final void w(pe6 pe6Var, long j, long j2, boolean z) {
        i38 i38Var = (i38) pe6Var;
        je6 je6Var = new je6(i38Var.a, i38Var.b, j);
        u7b u7bVar = i38Var.d;
        je6Var.d = u7bVar.c;
        je6Var.e = u7bVar.d;
        je6Var.f = j2;
        je6Var.g = u7bVar.b;
        ke6 ke6Var = new ke6(je6Var);
        md3 md3Var = this.y;
        md3Var.c.getClass();
        md3Var.f.o(ke6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
