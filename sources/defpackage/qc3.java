package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
public final class qc3 implements qd6 {
    public final Uri a;
    public final HashSet b;
    public final u07 c;
    public final n83 d;
    public fk5 e;
    public long f;
    public long h;
    public long n;
    public long r;
    public boolean s;
    public IOException w;
    public boolean x;
    public final sc3 y;

    public qc3(sc3 sc3Var, Uri uri, String str) {
        this.y = sc3Var;
        this.a = uri;
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        hashSet.add(str);
        this.c = new u07("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((l83) sc3Var.a.a).createDataSource();
    }

    @Override
    public final void W0(td6 td6Var, long j, long j2, int i) {
        s28 s28Var = (s28) td6Var;
        nd6 nd6Var = new nd6(s28Var.a, s28Var.b, j);
        if (i != 0) {
            b7b b7bVar = s28Var.d;
            nd6Var.d = b7bVar.c;
            nd6Var.e = b7bVar.d;
            nd6Var.f = j2;
            nd6Var.g = b7bVar.b;
        }
        this.y.f.u(new od6(nd6Var), s28Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final Uri a() {
        String str;
        fk5 fk5Var = this.e;
        Uri uri = this.a;
        if (fk5Var != null) {
            ek5 ek5Var = fk5Var.v;
            if (ek5Var.a != -9223372036854775807L || ek5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                fk5 fk5Var2 = this.e;
                if (fk5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(fk5Var2.k + fk5Var2.r.size()));
                    fk5 fk5Var3 = this.e;
                    if (fk5Var3.n != -9223372036854775807L) {
                        or5 or5Var = fk5Var3.s;
                        int size = or5Var.size();
                        if (!or5Var.isEmpty() && ((ak5) awe.b(or5Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                ek5 ek5Var2 = this.e.v;
                if (ek5Var2.a != -9223372036854775807L) {
                    if (ek5Var2.b) {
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
        sc3 sc3Var = this.y;
        r28 a = sc3Var.b.a(sc3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        y1f.l(uri, "The uri must be set.");
        e4d e4dVar = new e4d(this.d, new t83(uri, 1, null, map, 0L, -1L, null, 1), a);
        uj5 uj5Var = sc3Var.y;
        String str = null;
        if (uj5Var != null && uj5Var.k) {
            rc3 rc3Var = (rc3) sc3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (rc3Var != null) {
                String str2 = rc3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) awe.a(hashSet, null);
        }
        e4dVar.e = str;
        s28 s28Var = new s28(e4dVar);
        this.c.x0(s28Var, this, sc3Var.c.v3(s28Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (!this.s) {
            u07 u07Var = this.c;
            if (!u07Var.Z() && !u07Var.V()) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = this.n;
                if (elapsedRealtime < j) {
                    this.s = true;
                    this.y.n.postDelayed(new fw2(this, uri, (byte) 26), j - elapsedRealtime);
                    return;
                }
                b(uri);
            }
        }
    }

    public final void d(defpackage.fk5 r74, defpackage.od6 r75) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qc3.d(fk5, od6):void");
    }

    @Override
    public final rd6 f2(td6 td6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        int i2;
        rd6 rd6Var;
        s28 s28Var = (s28) td6Var;
        rd6 rd6Var2 = u07.y;
        long j3 = s28Var.a;
        byte b = s28Var.c;
        nd6 nd6Var = new nd6(j3, s28Var.b, j);
        b7b b7bVar = s28Var.d;
        nd6Var.d = b7bVar.c;
        nd6Var.e = b7bVar.d;
        nd6Var.f = j2;
        nd6Var.g = b7bVar.b;
        od6 od6Var = new od6(nd6Var);
        if (b7bVar.c.getQueryParameter("_HLS_msn") != null) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = iOException instanceof lk5;
        Uri uri = this.a;
        sc3 sc3Var = this.y;
        if (z || z2) {
            if (iOException instanceof nl5) {
                i2 = ((nl5) iOException).c;
            } else {
                i2 = Integer.MAX_VALUE;
            }
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                jp jpVar = sc3Var.f;
                String str = mhc.a;
                jpVar.s(od6Var, b, iOException, true);
                return rd6Var2;
            }
        }
        dd ddVar = new dd(iOException, i, (byte) 8);
        Iterator it = sc3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((ok5) it.next()).b(uri, ddVar, false);
        }
        rcf rcfVar = sc3Var.c;
        if (z3) {
            rcfVar.getClass();
            long w3 = rcf.w3(ddVar);
            if (w3 != -9223372036854775807L) {
                rd6Var = new rd6(0, w3);
            } else {
                rd6Var = u07.E;
            }
            rd6Var2 = rd6Var;
        }
        boolean a = rd6Var2.a();
        sc3Var.f.s(od6Var, b, iOException, !a);
        if (!a) {
            rcfVar.getClass();
        }
        return rd6Var2;
    }

    @Override
    public final void g0(td6 td6Var, long j, long j2) {
        s28 s28Var = (s28) td6Var;
        kk5 kk5Var = (kk5) s28Var.f;
        nd6 nd6Var = new nd6(s28Var.a, s28Var.b, j);
        b7b b7bVar = s28Var.d;
        nd6Var.d = b7bVar.c;
        nd6Var.e = b7bVar.d;
        nd6Var.f = j2;
        nd6Var.g = b7bVar.b;
        od6 od6Var = new od6(nd6Var);
        if (kk5Var instanceof fk5) {
            d((fk5) kk5Var, od6Var);
            this.y.f.p(od6Var, 4);
        } else {
            q28 b = q28.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.s(od6Var, 4, b, true);
        }
        this.y.c.getClass();
    }

    @Override
    public final void w(td6 td6Var, long j, long j2, boolean z) {
        s28 s28Var = (s28) td6Var;
        nd6 nd6Var = new nd6(s28Var.a, s28Var.b, j);
        b7b b7bVar = s28Var.d;
        nd6Var.d = b7bVar.c;
        nd6Var.e = b7bVar.d;
        nd6Var.f = j2;
        nd6Var.g = b7bVar.b;
        od6 od6Var = new od6(nd6Var);
        sc3 sc3Var = this.y;
        sc3Var.c.getClass();
        sc3Var.f.o(od6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
