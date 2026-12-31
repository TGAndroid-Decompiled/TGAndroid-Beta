package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
public final class mc3 implements wd6 {
    public final Uri a;
    public final HashSet b;
    public final f17 c;
    public final t73 d;
    public qk5 e;
    public long f;
    public long h;
    public long n;
    public long r;
    public boolean s;
    public IOException w;
    public boolean x;
    public final oc3 y;

    public mc3(oc3 oc3Var, Uri uri, String str) {
        this.y = oc3Var;
        this.a = uri;
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        hashSet.add(str);
        this.c = new f17("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((r73) oc3Var.a.b).createDataSource();
    }

    @Override
    public final void A(zd6 zd6Var, long j, long j2) {
        m48 m48Var = (m48) zd6Var;
        vk5 vk5Var = (vk5) m48Var.f;
        td6 td6Var = new td6(m48Var.a, m48Var.b, j);
        w4b w4bVar = m48Var.d;
        td6Var.d = w4bVar.c;
        td6Var.e = w4bVar.d;
        td6Var.f = j2;
        td6Var.g = w4bVar.b;
        ud6 ud6Var = new ud6(td6Var);
        if (vk5Var instanceof qk5) {
            d((qk5) vk5Var, ud6Var);
            this.y.f.r(ud6Var, 4);
        } else {
            k48 b = k48.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.u(ud6Var, 4, b, true);
        }
        this.y.c.getClass();
    }

    @Override
    public final void Q(zd6 zd6Var, long j, long j2, int i) {
        m48 m48Var = (m48) zd6Var;
        td6 td6Var = new td6(m48Var.a, m48Var.b, j);
        if (i != 0) {
            w4b w4bVar = m48Var.d;
            td6Var.d = w4bVar.c;
            td6Var.e = w4bVar.d;
            td6Var.f = j2;
            td6Var.g = w4bVar.b;
        }
        this.y.f.w(new ud6(td6Var), m48Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final Uri a() {
        String str;
        qk5 qk5Var = this.e;
        Uri uri = this.a;
        if (qk5Var != null) {
            pk5 pk5Var = qk5Var.v;
            if (pk5Var.a != -9223372036854775807L || pk5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                qk5 qk5Var2 = this.e;
                if (qk5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(qk5Var2.k + qk5Var2.r.size()));
                    qk5 qk5Var3 = this.e;
                    if (qk5Var3.n != -9223372036854775807L) {
                        vr5 vr5Var = qk5Var3.s;
                        int size = vr5Var.size();
                        if (!vr5Var.isEmpty() && ((lk5) m1i.c(vr5Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                pk5 pk5Var2 = this.e.v;
                if (pk5Var2.a != -9223372036854775807L) {
                    if (pk5Var2.b) {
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
        oc3 oc3Var = this.y;
        l48 a = oc3Var.b.a(oc3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        a7i.l(uri, "The uri must be set.");
        sca scaVar = new sca(this.d, new z73(uri, 1, null, map, 0L, -1L, null, 1), a);
        fk5 fk5Var = oc3Var.y;
        String str = null;
        if (fk5Var != null && fk5Var.k) {
            nc3 nc3Var = (nc3) oc3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (nc3Var != null) {
                String str2 = nc3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) m1i.b(hashSet, null);
        }
        scaVar.b = str;
        m48 m48Var = new m48(scaVar);
        this.c.w0(m48Var, this, oc3Var.c.e(m48Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (!this.s) {
            f17 f17Var = this.c;
            if (!f17Var.R() && !f17Var.O()) {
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

    public final void d(defpackage.qk5 r74, defpackage.ud6 r75) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mc3.d(qk5, ud6):void");
    }

    @Override
    public final xd6 g0(zd6 zd6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        int i2;
        xd6 xd6Var;
        m48 m48Var = (m48) zd6Var;
        xd6 xd6Var2 = f17.y;
        long j3 = m48Var.a;
        byte b = m48Var.c;
        td6 td6Var = new td6(j3, m48Var.b, j);
        w4b w4bVar = m48Var.d;
        td6Var.d = w4bVar.c;
        td6Var.e = w4bVar.d;
        td6Var.f = j2;
        td6Var.g = w4bVar.b;
        ud6 ud6Var = new ud6(td6Var);
        if (w4bVar.c.getQueryParameter("_HLS_msn") != null) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = iOException instanceof wk5;
        Uri uri = this.a;
        oc3 oc3Var = this.y;
        if (z || z2) {
            if (iOException instanceof yl5) {
                i2 = ((yl5) iOException).c;
            } else {
                i2 = Integer.MAX_VALUE;
            }
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                yq yqVar = oc3Var.f;
                String str = pjf.a;
                yqVar.u(ud6Var, b, iOException, true);
                return xd6Var2;
            }
        }
        pe peVar = new pe(iOException, i, (byte) 8);
        Iterator it = oc3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((zk5) it.next()).c(uri, peVar, false);
        }
        rfi rfiVar = oc3Var.c;
        if (z3) {
            rfiVar.getClass();
            long f = rfi.f(peVar);
            if (f != -9223372036854775807L) {
                xd6Var = new xd6(0, f);
            } else {
                xd6Var = f17.H;
            }
            xd6Var2 = xd6Var;
        }
        boolean a = xd6Var2.a();
        oc3Var.f.u(ud6Var, b, iOException, !a);
        if (!a) {
            rfiVar.getClass();
        }
        return xd6Var2;
    }

    @Override
    public final void t(zd6 zd6Var, long j, long j2, boolean z) {
        m48 m48Var = (m48) zd6Var;
        td6 td6Var = new td6(m48Var.a, m48Var.b, j);
        w4b w4bVar = m48Var.d;
        td6Var.d = w4bVar.c;
        td6Var.e = w4bVar.d;
        td6Var.f = j2;
        td6Var.g = w4bVar.b;
        ud6 ud6Var = new ud6(td6Var);
        oc3 oc3Var = this.y;
        oc3Var.c.getClass();
        oc3Var.f.q(ud6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
