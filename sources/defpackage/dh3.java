package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
public final class dh3 implements qn6 {
    public final Uri a;
    public final HashSet b;
    public final ma7 c;
    public final kc3 d;
    public mt5 e;
    public long f;
    public long h;
    public long n;
    public long r;
    public boolean s;
    public IOException w;
    public boolean x;
    public final fh3 y;

    public dh3(fh3 fh3Var, Uri uri, String str) {
        this.y = fh3Var;
        this.a = uri;
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        hashSet.add(str);
        this.c = new ma7("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((ic3) fh3Var.a.a).createDataSource();
    }

    @Override
    public final void F(tn6 tn6Var, long j, long j2, int i) {
        de8 de8Var = (de8) tn6Var;
        nn6 nn6Var = new nn6(de8Var.a, de8Var.b, j);
        if (i != 0) {
            rkb rkbVar = de8Var.d;
            nn6Var.d = rkbVar.c;
            nn6Var.e = rkbVar.d;
            nn6Var.f = j2;
            nn6Var.g = rkbVar.b;
        }
        this.y.f.v(new on6(nn6Var), de8Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override
    public final rn6 V(tn6 tn6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        int i2;
        rn6 rn6Var;
        de8 de8Var = (de8) tn6Var;
        rn6 rn6Var2 = ma7.y;
        long j3 = de8Var.a;
        byte b = de8Var.c;
        nn6 nn6Var = new nn6(j3, de8Var.b, j);
        rkb rkbVar = de8Var.d;
        nn6Var.d = rkbVar.c;
        nn6Var.e = rkbVar.d;
        nn6Var.f = j2;
        nn6Var.g = rkbVar.b;
        on6 on6Var = new on6(nn6Var);
        if (rkbVar.c.getQueryParameter("_HLS_msn") != null) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = iOException instanceof st5;
        Uri uri = this.a;
        fh3 fh3Var = this.y;
        if (z || z2) {
            if (iOException instanceof uu5) {
                i2 = ((uu5) iOException).c;
            } else {
                i2 = Integer.MAX_VALUE;
            }
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                lr lrVar = fh3Var.f;
                String str = swc.a;
                lrVar.t(on6Var, b, iOException, true);
                return rn6Var2;
            }
        }
        re reVar = new re(iOException, i, (byte) 6);
        Iterator it = fh3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((vt5) it.next()).c(uri, reVar, false);
        }
        jxe jxeVar = fh3Var.c;
        if (z3) {
            jxeVar.getClass();
            long i3 = jxe.i(reVar);
            if (i3 != -9223372036854775807L) {
                rn6Var = new rn6(0, i3);
            } else {
                rn6Var = ma7.H;
            }
            rn6Var2 = rn6Var;
        }
        boolean a = rn6Var2.a();
        fh3Var.f.t(on6Var, b, iOException, !a);
        if (!a) {
            jxeVar.getClass();
        }
        return rn6Var2;
    }

    public final Uri a() {
        String str;
        mt5 mt5Var = this.e;
        Uri uri = this.a;
        if (mt5Var != null) {
            lt5 lt5Var = mt5Var.v;
            if (lt5Var.a != -9223372036854775807L || lt5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                mt5 mt5Var2 = this.e;
                if (mt5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(mt5Var2.k + mt5Var2.r.size()));
                    mt5 mt5Var3 = this.e;
                    if (mt5Var3.n != -9223372036854775807L) {
                        x06 x06Var = mt5Var3.s;
                        int size = x06Var.size();
                        if (!x06Var.isEmpty() && ((ht5) sdf.c(x06Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                lt5 lt5Var2 = this.e.v;
                if (lt5Var2.a != -9223372036854775807L) {
                    if (lt5Var2.b) {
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
        fh3 fh3Var = this.y;
        ce8 d = fh3Var.b.d(fh3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        tjf.l(uri, "The uri must be set.");
        fld fldVar = new fld(this.d, new qc3(uri, 1, null, map, 0L, -1L, null, 1), d);
        bt5 bt5Var = fh3Var.y;
        String str = null;
        if (bt5Var != null && bt5Var.k) {
            eh3 eh3Var = (eh3) fh3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (eh3Var != null) {
                String str2 = eh3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) sdf.b(hashSet, null);
        }
        fldVar.e = str;
        de8 de8Var = new de8(fldVar);
        this.c.C0(de8Var, this, fh3Var.c.g(de8Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (!this.s) {
            ma7 ma7Var = this.c;
            if (!ma7Var.d0() && !ma7Var.Z()) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = this.n;
                if (elapsedRealtime < j) {
                    this.s = true;
                    this.y.n.postDelayed(new yz2(this, uri, (byte) 27), j - elapsedRealtime);
                    return;
                }
                b(uri);
            }
        }
    }

    public final void d(defpackage.mt5 r74, defpackage.on6 r75) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dh3.d(mt5, on6):void");
    }

    @Override
    public final void l(tn6 tn6Var, long j, long j2, boolean z) {
        de8 de8Var = (de8) tn6Var;
        nn6 nn6Var = new nn6(de8Var.a, de8Var.b, j);
        rkb rkbVar = de8Var.d;
        nn6Var.d = rkbVar.c;
        nn6Var.e = rkbVar.d;
        nn6Var.f = j2;
        nn6Var.g = rkbVar.b;
        on6 on6Var = new on6(nn6Var);
        fh3 fh3Var = this.y;
        fh3Var.c.getClass();
        fh3Var.f.p(on6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override
    public final void u(tn6 tn6Var, long j, long j2) {
        de8 de8Var = (de8) tn6Var;
        rt5 rt5Var = (rt5) de8Var.f;
        nn6 nn6Var = new nn6(de8Var.a, de8Var.b, j);
        rkb rkbVar = de8Var.d;
        nn6Var.d = rkbVar.c;
        nn6Var.e = rkbVar.d;
        nn6Var.f = j2;
        nn6Var.g = rkbVar.b;
        on6 on6Var = new on6(nn6Var);
        if (rt5Var instanceof mt5) {
            d((mt5) rt5Var, on6Var);
            this.y.f.q(on6Var, 4);
        } else {
            be8 b = be8.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.t(on6Var, 4, b, true);
        }
        this.y.c.getClass();
    }
}
