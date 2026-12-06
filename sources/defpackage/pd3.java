package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
public final class pd3 implements bf6 {
    public final Uri a;
    public final HashSet b;
    public final f27 c;
    public final l93 d;
    public ol5 e;
    public long f;
    public long h;
    public long n;
    public long r;
    public boolean s;
    public IOException w;
    public boolean x;
    public final rd3 y;

    public pd3(rd3 rd3Var, Uri uri, String str) {
        this.y = rd3Var;
        this.a = uri;
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        hashSet.add(str);
        this.c = new f27("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((j93) rd3Var.a.b).createDataSource();
    }

    @Override
    public final void K0(ef6 ef6Var, long j, long j2, int i) {
        w48 w48Var = (w48) ef6Var;
        ye6 ye6Var = new ye6(w48Var.a, w48Var.b, j);
        if (i != 0) {
            q9b q9bVar = w48Var.d;
            ye6Var.d = q9bVar.c;
            ye6Var.e = q9bVar.d;
            ye6Var.f = j2;
            ye6Var.g = q9bVar.b;
        }
        this.y.f.v(new ze6(ye6Var), w48Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final Uri a() {
        String str;
        ol5 ol5Var = this.e;
        Uri uri = this.a;
        if (ol5Var != null) {
            nl5 nl5Var = ol5Var.v;
            if (nl5Var.a != -9223372036854775807L || nl5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                ol5 ol5Var2 = this.e;
                if (ol5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(ol5Var2.k + ol5Var2.r.size()));
                    ol5 ol5Var3 = this.e;
                    if (ol5Var3.n != -9223372036854775807L) {
                        ys5 ys5Var = ol5Var3.s;
                        int size = ys5Var.size();
                        if (!ys5Var.isEmpty() && ((jl5) sye.b(ys5Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                nl5 nl5Var2 = this.e.v;
                if (nl5Var2.a != -9223372036854775807L) {
                    if (nl5Var2.b) {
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
        rd3 rd3Var = this.y;
        v48 h = rd3Var.b.h(rd3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        u4f.l(uri, "The uri must be set.");
        z6d z6dVar = new z6d(this.d, new r93(uri, 1, null, map, 0L, -1L, null, 1), h);
        dl5 dl5Var = rd3Var.y;
        String str = null;
        if (dl5Var != null && dl5Var.k) {
            qd3 qd3Var = (qd3) rd3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (qd3Var != null) {
                String str2 = qd3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) sye.a(hashSet, null);
        }
        z6dVar.e = str;
        w48 w48Var = new w48(z6dVar);
        this.c.w0(w48Var, this, rd3Var.c.u3(w48Var.c));
    }

    @Override
    public final cf6 b2(ef6 ef6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        int i2;
        cf6 cf6Var;
        w48 w48Var = (w48) ef6Var;
        cf6 cf6Var2 = f27.y;
        long j3 = w48Var.a;
        byte b = w48Var.c;
        ye6 ye6Var = new ye6(j3, w48Var.b, j);
        q9b q9bVar = w48Var.d;
        ye6Var.d = q9bVar.c;
        ye6Var.e = q9bVar.d;
        ye6Var.f = j2;
        ye6Var.g = q9bVar.b;
        ze6 ze6Var = new ze6(ye6Var);
        if (q9bVar.c.getQueryParameter("_HLS_msn") != null) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = iOException instanceof ul5;
        Uri uri = this.a;
        rd3 rd3Var = this.y;
        if (z || z2) {
            if (iOException instanceof wm5) {
                i2 = ((wm5) iOException).c;
            } else {
                i2 = Integer.MAX_VALUE;
            }
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                cq cqVar = rd3Var.f;
                String str = dkc.a;
                cqVar.t(ze6Var, b, iOException, true);
                return cf6Var2;
            }
        }
        rd rdVar = new rd(iOException, i, (byte) 8);
        Iterator it = rd3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((xl5) it.next()).b(uri, rdVar, false);
        }
        lff lffVar = rd3Var.c;
        if (z3) {
            lffVar.getClass();
            long v3 = lff.v3(rdVar);
            if (v3 != -9223372036854775807L) {
                cf6Var = new cf6(0, v3);
            } else {
                cf6Var = f27.E;
            }
            cf6Var2 = cf6Var;
        }
        boolean a = cf6Var2.a();
        rd3Var.f.t(ze6Var, b, iOException, !a);
        if (!a) {
            lffVar.getClass();
        }
        return cf6Var2;
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (!this.s) {
            f27 f27Var = this.c;
            if (!f27Var.Z() && !f27Var.V()) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = this.n;
                if (elapsedRealtime < j) {
                    this.s = true;
                    this.y.n.postDelayed(new dx2(this, uri, (byte) 26), j - elapsedRealtime);
                    return;
                }
                b(uri);
            }
        }
    }

    public final void d(defpackage.ol5 r74, defpackage.ze6 r75) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd3.d(ol5, ze6):void");
    }

    @Override
    public final void e0(ef6 ef6Var, long j, long j2) {
        w48 w48Var = (w48) ef6Var;
        tl5 tl5Var = (tl5) w48Var.f;
        ye6 ye6Var = new ye6(w48Var.a, w48Var.b, j);
        q9b q9bVar = w48Var.d;
        ye6Var.d = q9bVar.c;
        ye6Var.e = q9bVar.d;
        ye6Var.f = j2;
        ye6Var.g = q9bVar.b;
        ze6 ze6Var = new ze6(ye6Var);
        if (tl5Var instanceof ol5) {
            d((ol5) tl5Var, ze6Var);
            this.y.f.p(ze6Var, 4);
        } else {
            u48 b = u48.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.t(ze6Var, 4, b, true);
        }
        this.y.c.getClass();
    }

    @Override
    public final void w(ef6 ef6Var, long j, long j2, boolean z) {
        w48 w48Var = (w48) ef6Var;
        ye6 ye6Var = new ye6(w48Var.a, w48Var.b, j);
        q9b q9bVar = w48Var.d;
        ye6Var.d = q9bVar.c;
        ye6Var.e = q9bVar.d;
        ye6Var.f = j2;
        ye6Var.g = q9bVar.b;
        ze6 ze6Var = new ze6(ye6Var);
        rd3 rd3Var = this.y;
        rd3Var.c.getClass();
        rd3Var.f.o(ze6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
