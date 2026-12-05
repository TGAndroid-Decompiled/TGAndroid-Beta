package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
public final class jd3 implements we6 {
    public final Uri a;
    public final HashSet b;
    public final z17 c;
    public final g93 d;
    public il5 e;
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
        this.c = new z17("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((e93) ld3Var.a.a).createDataSource();
    }

    @Override
    public final void S0(ze6 ze6Var, long j, long j2, int i) {
        q48 q48Var = (q48) ze6Var;
        te6 te6Var = new te6(q48Var.a, q48Var.b, j);
        if (i != 0) {
            h9b h9bVar = q48Var.d;
            te6Var.d = h9bVar.c;
            te6Var.e = h9bVar.d;
            te6Var.f = j2;
            te6Var.g = h9bVar.b;
        }
        this.y.f.v(new ue6(te6Var), q48Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final Uri a() {
        String str;
        il5 il5Var = this.e;
        Uri uri = this.a;
        if (il5Var != null) {
            hl5 hl5Var = il5Var.v;
            if (hl5Var.a != -9223372036854775807L || hl5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                il5 il5Var2 = this.e;
                if (il5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(il5Var2.k + il5Var2.r.size()));
                    il5 il5Var3 = this.e;
                    if (il5Var3.n != -9223372036854775807L) {
                        rs5 rs5Var = il5Var3.s;
                        int size = rs5Var.size();
                        if (!rs5Var.isEmpty() && ((dl5) oye.b(rs5Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                hl5 hl5Var2 = this.e.v;
                if (hl5Var2.a != -9223372036854775807L) {
                    if (hl5Var2.b) {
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
        p48 i = ld3Var.b.i(ld3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        q4f.l(uri, "The uri must be set.");
        s6d s6dVar = new s6d(this.d, new m93(uri, 1, null, map, 0L, -1L, null, 1), i);
        xk5 xk5Var = ld3Var.y;
        String str = null;
        if (xk5Var != null && xk5Var.k) {
            kd3 kd3Var = (kd3) ld3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (kd3Var != null) {
                String str2 = kd3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) oye.a(hashSet, null);
        }
        s6dVar.e = str;
        q48 q48Var = new q48(s6dVar);
        this.c.y0(q48Var, this, ld3Var.c.v3(q48Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (!this.s) {
            z17 z17Var = this.c;
            if (!z17Var.Z() && !z17Var.V()) {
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

    public final void d(defpackage.il5 r74, defpackage.ue6 r75) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jd3.d(il5, ue6):void");
    }

    @Override
    public final xe6 d2(ze6 ze6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        int i2;
        xe6 xe6Var;
        q48 q48Var = (q48) ze6Var;
        xe6 xe6Var2 = z17.y;
        long j3 = q48Var.a;
        byte b = q48Var.c;
        te6 te6Var = new te6(j3, q48Var.b, j);
        h9b h9bVar = q48Var.d;
        te6Var.d = h9bVar.c;
        te6Var.e = h9bVar.d;
        te6Var.f = j2;
        te6Var.g = h9bVar.b;
        ue6 ue6Var = new ue6(te6Var);
        if (h9bVar.c.getQueryParameter("_HLS_msn") != null) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = iOException instanceof ol5;
        Uri uri = this.a;
        ld3 ld3Var = this.y;
        if (z || z2) {
            if (iOException instanceof qm5) {
                i2 = ((qm5) iOException).c;
            } else {
                i2 = Integer.MAX_VALUE;
            }
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                xp xpVar = ld3Var.f;
                String str = wjc.a;
                xpVar.t(ue6Var, b, iOException, true);
                return xe6Var2;
            }
        }
        md mdVar = new md(iOException, i, (byte) 8);
        Iterator it = ld3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((rl5) it.next()).b(uri, mdVar, false);
        }
        fff fffVar = ld3Var.c;
        if (z3) {
            fffVar.getClass();
            long w3 = fff.w3(mdVar);
            if (w3 != -9223372036854775807L) {
                xe6Var = new xe6(0, w3);
            } else {
                xe6Var = z17.E;
            }
            xe6Var2 = xe6Var;
        }
        boolean a = xe6Var2.a();
        ld3Var.f.t(ue6Var, b, iOException, !a);
        if (!a) {
            fffVar.getClass();
        }
        return xe6Var2;
    }

    @Override
    public final void f0(ze6 ze6Var, long j, long j2) {
        q48 q48Var = (q48) ze6Var;
        nl5 nl5Var = (nl5) q48Var.f;
        te6 te6Var = new te6(q48Var.a, q48Var.b, j);
        h9b h9bVar = q48Var.d;
        te6Var.d = h9bVar.c;
        te6Var.e = h9bVar.d;
        te6Var.f = j2;
        te6Var.g = h9bVar.b;
        ue6 ue6Var = new ue6(te6Var);
        if (nl5Var instanceof il5) {
            d((il5) nl5Var, ue6Var);
            this.y.f.q(ue6Var, 4);
        } else {
            o48 b = o48.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.t(ue6Var, 4, b, true);
        }
        this.y.c.getClass();
    }

    @Override
    public final void v(ze6 ze6Var, long j, long j2, boolean z) {
        q48 q48Var = (q48) ze6Var;
        te6 te6Var = new te6(q48Var.a, q48Var.b, j);
        h9b h9bVar = q48Var.d;
        te6Var.d = h9bVar.c;
        te6Var.e = h9bVar.d;
        te6Var.f = j2;
        te6Var.g = h9bVar.b;
        ue6 ue6Var = new ue6(te6Var);
        ld3 ld3Var = this.y;
        ld3Var.c.getClass();
        ld3Var.f.p(ue6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
