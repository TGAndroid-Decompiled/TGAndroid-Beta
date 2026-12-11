package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
public final class sd3 implements fg6 {
    public final Uri a;
    public final HashSet b;
    public final x27 c;
    public final o93 d;
    public rm5 e;
    public long f;
    public long h;
    public long n;
    public long r;
    public boolean s;
    public IOException w;
    public boolean x;
    public final ud3 y;

    public sd3(ud3 ud3Var, Uri uri, String str) {
        this.y = ud3Var;
        this.a = uri;
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        hashSet.add(str);
        this.c = new x27("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((m93) ud3Var.a.a).createDataSource();
    }

    @Override
    public final void J0(ig6 ig6Var, long j, long j2, int i) {
        t58 t58Var = (t58) ig6Var;
        cg6 cg6Var = new cg6(t58Var.a, t58Var.b, j);
        if (i != 0) {
            hab habVar = t58Var.d;
            cg6Var.d = habVar.c;
            cg6Var.e = habVar.d;
            cg6Var.f = j2;
            cg6Var.g = habVar.b;
        }
        this.y.f.u(new dg6(cg6Var), t58Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final Uri a() {
        String str;
        rm5 rm5Var = this.e;
        Uri uri = this.a;
        if (rm5Var != null) {
            qm5 qm5Var = rm5Var.v;
            if (qm5Var.a != -9223372036854775807L || qm5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                rm5 rm5Var2 = this.e;
                if (rm5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(rm5Var2.k + rm5Var2.r.size()));
                    rm5 rm5Var3 = this.e;
                    if (rm5Var3.n != -9223372036854775807L) {
                        bu5 bu5Var = rm5Var3.s;
                        int size = bu5Var.size();
                        if (!bu5Var.isEmpty() && ((mm5) eze.b(bu5Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                qm5 qm5Var2 = this.e.v;
                if (qm5Var2.a != -9223372036854775807L) {
                    if (qm5Var2.b) {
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
        ud3 ud3Var = this.y;
        s58 h = ud3Var.b.h(ud3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        g5f.l(uri, "The uri must be set.");
        mga mgaVar = new mga(this.d, new u93(uri, 1, null, map, 0L, -1L, null, 1), h);
        gm5 gm5Var = ud3Var.y;
        String str = null;
        if (gm5Var != null && gm5Var.k) {
            td3 td3Var = (td3) ud3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (td3Var != null) {
                String str2 = td3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) eze.a(hashSet, null);
        }
        mgaVar.b = str;
        t58 t58Var = new t58(mgaVar);
        this.c.v0(t58Var, this, ud3Var.c.v3(t58Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (!this.s) {
            x27 x27Var = this.c;
            if (!x27Var.Y() && !x27Var.U()) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = this.n;
                if (elapsedRealtime < j) {
                    this.s = true;
                    this.y.n.postDelayed(new gx2(this, uri, (byte) 27), j - elapsedRealtime);
                    return;
                }
                b(uri);
            }
        }
    }

    @Override
    public final gg6 c2(ig6 ig6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        int i2;
        gg6 gg6Var;
        t58 t58Var = (t58) ig6Var;
        gg6 gg6Var2 = x27.y;
        long j3 = t58Var.a;
        byte b = t58Var.c;
        cg6 cg6Var = new cg6(j3, t58Var.b, j);
        hab habVar = t58Var.d;
        cg6Var.d = habVar.c;
        cg6Var.e = habVar.d;
        cg6Var.f = j2;
        cg6Var.g = habVar.b;
        dg6 dg6Var = new dg6(cg6Var);
        if (habVar.c.getQueryParameter("_HLS_msn") != null) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = iOException instanceof xm5;
        Uri uri = this.a;
        ud3 ud3Var = this.y;
        if (z || z2) {
            if (iOException instanceof zn5) {
                i2 = ((zn5) iOException).c;
            } else {
                i2 = Integer.MAX_VALUE;
            }
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                jq jqVar = ud3Var.f;
                String str = nkc.a;
                jqVar.s(dg6Var, b, iOException, true);
                return gg6Var2;
            }
        }
        pd pdVar = new pd(iOException, i, (byte) 8);
        Iterator it = ud3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((an5) it.next()).b(uri, pdVar, false);
        }
        wff wffVar = ud3Var.c;
        if (z3) {
            wffVar.getClass();
            long w3 = wff.w3(pdVar);
            if (w3 != -9223372036854775807L) {
                gg6Var = new gg6(0, w3);
            } else {
                gg6Var = x27.E;
            }
            gg6Var2 = gg6Var;
        }
        boolean a = gg6Var2.a();
        ud3Var.f.s(dg6Var, b, iOException, !a);
        if (!a) {
            wffVar.getClass();
        }
        return gg6Var2;
    }

    public final void d(defpackage.rm5 r74, defpackage.dg6 r75) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sd3.d(rm5, dg6):void");
    }

    @Override
    public final void e0(ig6 ig6Var, long j, long j2) {
        t58 t58Var = (t58) ig6Var;
        wm5 wm5Var = (wm5) t58Var.f;
        cg6 cg6Var = new cg6(t58Var.a, t58Var.b, j);
        hab habVar = t58Var.d;
        cg6Var.d = habVar.c;
        cg6Var.e = habVar.d;
        cg6Var.f = j2;
        cg6Var.g = habVar.b;
        dg6 dg6Var = new dg6(cg6Var);
        if (wm5Var instanceof rm5) {
            d((rm5) wm5Var, dg6Var);
            this.y.f.p(dg6Var, 4);
        } else {
            r58 b = r58.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.s(dg6Var, 4, b, true);
        }
        this.y.c.getClass();
    }

    @Override
    public final void h(ig6 ig6Var, long j, long j2, boolean z) {
        t58 t58Var = (t58) ig6Var;
        cg6 cg6Var = new cg6(t58Var.a, t58Var.b, j);
        hab habVar = t58Var.d;
        cg6Var.d = habVar.c;
        cg6Var.e = habVar.d;
        cg6Var.f = j2;
        cg6Var.g = habVar.b;
        dg6 dg6Var = new dg6(cg6Var);
        ud3 ud3Var = this.y;
        ud3Var.c.getClass();
        ud3Var.f.o(dg6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
