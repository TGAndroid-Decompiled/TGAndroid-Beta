package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
public final class ud3 implements gg6 {
    public final Uri a;
    public final HashSet b;
    public final j37 c;
    public final q93 d;
    public sm5 e;
    public long f;
    public long h;
    public long n;
    public long r;
    public boolean s;
    public IOException w;
    public boolean x;
    public final wd3 y;

    public ud3(wd3 wd3Var, Uri uri, String str) {
        this.y = wd3Var;
        this.a = uri;
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        hashSet.add(str);
        this.c = new j37("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((o93) wd3Var.a.b).createDataSource();
    }

    @Override
    public final void Q0(jg6 jg6Var, long j, long j2, int i) {
        e68 e68Var = (e68) jg6Var;
        dg6 dg6Var = new dg6(e68Var.a, e68Var.b, j);
        if (i != 0) {
            mab mabVar = e68Var.d;
            dg6Var.d = mabVar.c;
            dg6Var.e = mabVar.d;
            dg6Var.f = j2;
            dg6Var.g = mabVar.b;
        }
        this.y.f.v(new eg6(dg6Var), e68Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final Uri a() {
        String str;
        sm5 sm5Var = this.e;
        Uri uri = this.a;
        if (sm5Var != null) {
            rm5 rm5Var = sm5Var.v;
            if (rm5Var.a != -9223372036854775807L || rm5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                sm5 sm5Var2 = this.e;
                if (sm5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(sm5Var2.k + sm5Var2.r.size()));
                    sm5 sm5Var3 = this.e;
                    if (sm5Var3.n != -9223372036854775807L) {
                        cu5 cu5Var = sm5Var3.s;
                        int size = cu5Var.size();
                        if (!cu5Var.isEmpty() && ((nm5) nze.b(cu5Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                rm5 rm5Var2 = this.e.v;
                if (rm5Var2.a != -9223372036854775807L) {
                    if (rm5Var2.b) {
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
        wd3 wd3Var = this.y;
        d68 a = wd3Var.b.a(wd3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        p5f.l(uri, "The uri must be set.");
        uga ugaVar = new uga(this.d, new w93(uri, 1, null, map, 0L, -1L, null, 1), a);
        hm5 hm5Var = wd3Var.y;
        String str = null;
        if (hm5Var != null && hm5Var.k) {
            vd3 vd3Var = (vd3) wd3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (vd3Var != null) {
                String str2 = vd3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) nze.a(hashSet, null);
        }
        ugaVar.b = str;
        e68 e68Var = new e68(ugaVar);
        this.c.y0(e68Var, this, wd3Var.c.u3(e68Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (!this.s) {
            j37 j37Var = this.c;
            if (!j37Var.c0() && !j37Var.X()) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = this.n;
                if (elapsedRealtime < j) {
                    this.s = true;
                    this.y.n.postDelayed(new ix2(this, uri, (byte) 27), j - elapsedRealtime);
                    return;
                }
                b(uri);
            }
        }
    }

    public final void d(defpackage.sm5 r74, defpackage.eg6 r75) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ud3.d(sm5, eg6):void");
    }

    @Override
    public final hg6 d2(jg6 jg6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        int i2;
        hg6 hg6Var;
        e68 e68Var = (e68) jg6Var;
        hg6 hg6Var2 = j37.y;
        long j3 = e68Var.a;
        byte b = e68Var.c;
        dg6 dg6Var = new dg6(j3, e68Var.b, j);
        mab mabVar = e68Var.d;
        dg6Var.d = mabVar.c;
        dg6Var.e = mabVar.d;
        dg6Var.f = j2;
        dg6Var.g = mabVar.b;
        eg6 eg6Var = new eg6(dg6Var);
        if (mabVar.c.getQueryParameter("_HLS_msn") != null) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = iOException instanceof ym5;
        Uri uri = this.a;
        wd3 wd3Var = this.y;
        if (z || z2) {
            if (iOException instanceof ao5) {
                i2 = ((ao5) iOException).c;
            } else {
                i2 = Integer.MAX_VALUE;
            }
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                jq jqVar = wd3Var.f;
                String str = wkc.a;
                jqVar.t(eg6Var, b, iOException, true);
                return hg6Var2;
            }
        }
        qd qdVar = new qd(iOException, i, (byte) 8);
        Iterator it = wd3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((bn5) it.next()).b(uri, qdVar, false);
        }
        egf egfVar = wd3Var.c;
        if (z3) {
            egfVar.getClass();
            long v3 = egf.v3(qdVar);
            if (v3 != -9223372036854775807L) {
                hg6Var = new hg6(0, v3);
            } else {
                hg6Var = j37.E;
            }
            hg6Var2 = hg6Var;
        }
        boolean a = hg6Var2.a();
        wd3Var.f.t(eg6Var, b, iOException, !a);
        if (!a) {
            egfVar.getClass();
        }
        return hg6Var2;
    }

    @Override
    public final void f0(jg6 jg6Var, long j, long j2) {
        e68 e68Var = (e68) jg6Var;
        xm5 xm5Var = (xm5) e68Var.f;
        dg6 dg6Var = new dg6(e68Var.a, e68Var.b, j);
        mab mabVar = e68Var.d;
        dg6Var.d = mabVar.c;
        dg6Var.e = mabVar.d;
        dg6Var.f = j2;
        dg6Var.g = mabVar.b;
        eg6 eg6Var = new eg6(dg6Var);
        if (xm5Var instanceof sm5) {
            d((sm5) xm5Var, eg6Var);
            this.y.f.p(eg6Var, 4);
        } else {
            c68 b = c68.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.t(eg6Var, 4, b, true);
        }
        this.y.c.getClass();
    }

    @Override
    public final void h(jg6 jg6Var, long j, long j2, boolean z) {
        e68 e68Var = (e68) jg6Var;
        dg6 dg6Var = new dg6(e68Var.a, e68Var.b, j);
        mab mabVar = e68Var.d;
        dg6Var.d = mabVar.c;
        dg6Var.e = mabVar.d;
        dg6Var.f = j2;
        dg6Var.g = mabVar.b;
        eg6 eg6Var = new eg6(dg6Var);
        wd3 wd3Var = this.y;
        wd3Var.c.getClass();
        wd3Var.f.o(eg6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
