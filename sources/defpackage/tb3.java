package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
public final class tb3 implements pb6 {
    public final Uri a;
    public final HashSet b;
    public final vy6 c;
    public final q73 d;
    public ei5 e;
    public long f;
    public long h;
    public long n;
    public long r;
    public boolean s;
    public IOException w;
    public boolean x;
    public final vb3 y;

    public tb3(vb3 vb3Var, Uri uri, String str) {
        this.y = vb3Var;
        this.a = uri;
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        hashSet.add(str);
        this.c = new vy6("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((o73) vb3Var.a.b).createDataSource();
    }

    @Override
    public final void R0(sb6 sb6Var, long j, long j2, int i) {
        g08 g08Var = (g08) sb6Var;
        mb6 mb6Var = new mb6(g08Var.a, g08Var.b, j);
        if (i != 0) {
            p4b p4bVar = g08Var.d;
            mb6Var.d = p4bVar.c;
            mb6Var.e = p4bVar.d;
            mb6Var.f = j2;
            mb6Var.g = p4bVar.b;
        }
        this.y.f.v(new nb6(mb6Var), g08Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final Uri a() {
        String str;
        ei5 ei5Var = this.e;
        Uri uri = this.a;
        if (ei5Var != null) {
            di5 di5Var = ei5Var.v;
            if (di5Var.a != -9223372036854775807L || di5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                ei5 ei5Var2 = this.e;
                if (ei5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(ei5Var2.k + ei5Var2.r.size()));
                    ei5 ei5Var3 = this.e;
                    if (ei5Var3.n != -9223372036854775807L) {
                        op5 op5Var = ei5Var3.s;
                        int size = op5Var.size();
                        if (!op5Var.isEmpty() && ((zh5) ate.b(op5Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                di5 di5Var2 = this.e.v;
                if (di5Var2.a != -9223372036854775807L) {
                    if (di5Var2.b) {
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
        vb3 vb3Var = this.y;
        f08 a = vb3Var.b.a(vb3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        yye.l(uri, "The uri must be set.");
        i1d i1dVar = new i1d(this.d, new w73(uri, 1, null, map, 0L, -1L, null, 1), a);
        th5 th5Var = vb3Var.y;
        String str = null;
        if (th5Var != null && th5Var.k) {
            ub3 ub3Var = (ub3) vb3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (ub3Var != null) {
                String str2 = ub3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) ate.a(hashSet, null);
        }
        i1dVar.e = str;
        g08 g08Var = new g08(i1dVar);
        this.c.w0(g08Var, this, vb3Var.c.v3(g08Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (!this.s) {
            vy6 vy6Var = this.c;
            if (!vy6Var.Z() && !vy6Var.U()) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = this.n;
                if (elapsedRealtime < j) {
                    this.s = true;
                    this.y.n.postDelayed(new kv2(this, uri, (byte) 27), j - elapsedRealtime);
                    return;
                }
                b(uri);
            }
        }
    }

    @Override
    public final qb6 c2(sb6 sb6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        int i2;
        qb6 qb6Var;
        g08 g08Var = (g08) sb6Var;
        qb6 qb6Var2 = vy6.y;
        long j3 = g08Var.a;
        byte b = g08Var.c;
        mb6 mb6Var = new mb6(j3, g08Var.b, j);
        p4b p4bVar = g08Var.d;
        mb6Var.d = p4bVar.c;
        mb6Var.e = p4bVar.d;
        mb6Var.f = j2;
        mb6Var.g = p4bVar.b;
        nb6 nb6Var = new nb6(mb6Var);
        if (p4bVar.c.getQueryParameter("_HLS_msn") != null) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = iOException instanceof ki5;
        Uri uri = this.a;
        vb3 vb3Var = this.y;
        if (z || z2) {
            if (iOException instanceof mj5) {
                i2 = ((mj5) iOException).c;
            } else {
                i2 = Integer.MAX_VALUE;
            }
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                kp kpVar = vb3Var.f;
                String str = xec.a;
                kpVar.s(nb6Var, b, iOException, true);
                return qb6Var2;
            }
        }
        dd ddVar = new dd(iOException, i, (byte) 8);
        Iterator it = vb3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((ni5) it.next()).b(uri, ddVar, false);
        }
        w9f w9fVar = vb3Var.c;
        if (z3) {
            w9fVar.getClass();
            long w3 = w9f.w3(ddVar);
            if (w3 != -9223372036854775807L) {
                qb6Var = new qb6(0, w3);
            } else {
                qb6Var = vy6.E;
            }
            qb6Var2 = qb6Var;
        }
        boolean a = qb6Var2.a();
        vb3Var.f.s(nb6Var, b, iOException, !a);
        if (!a) {
            w9fVar.getClass();
        }
        return qb6Var2;
    }

    public final void d(defpackage.ei5 r74, defpackage.nb6 r75) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tb3.d(ei5, nb6):void");
    }

    @Override
    public final void f(sb6 sb6Var, long j, long j2, boolean z) {
        g08 g08Var = (g08) sb6Var;
        mb6 mb6Var = new mb6(g08Var.a, g08Var.b, j);
        p4b p4bVar = g08Var.d;
        mb6Var.d = p4bVar.c;
        mb6Var.e = p4bVar.d;
        mb6Var.f = j2;
        mb6Var.g = p4bVar.b;
        nb6 nb6Var = new nb6(mb6Var);
        vb3 vb3Var = this.y;
        vb3Var.c.getClass();
        vb3Var.f.o(nb6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override
    public final void f0(sb6 sb6Var, long j, long j2) {
        g08 g08Var = (g08) sb6Var;
        ji5 ji5Var = (ji5) g08Var.f;
        mb6 mb6Var = new mb6(g08Var.a, g08Var.b, j);
        p4b p4bVar = g08Var.d;
        mb6Var.d = p4bVar.c;
        mb6Var.e = p4bVar.d;
        mb6Var.f = j2;
        mb6Var.g = p4bVar.b;
        nb6 nb6Var = new nb6(mb6Var);
        if (ji5Var instanceof ei5) {
            d((ei5) ji5Var, nb6Var);
            this.y.f.p(nb6Var, 4);
        } else {
            e08 b = e08.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.s(nb6Var, 4, b, true);
        }
        this.y.c.getClass();
    }
}
