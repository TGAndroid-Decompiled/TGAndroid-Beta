package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
public final class sc3 implements qd6 {
    public static final jb3 N = new jb3((byte) 14);
    public or5 E;
    public or5 F;
    public or5 G;
    public or5 H;
    public Uri I;
    public fk5 J;
    public Uri K;
    public boolean L;
    public final l25 a;
    public final nk5 b;
    public final rcf c;
    public jp f;
    public u07 h;
    public Handler n;
    public gk5 r;
    public rb3 s;
    public jk5 w;
    public q28 x;
    public uj5 y;
    public final CopyOnWriteArrayList e = new CopyOnWriteArrayList();
    public final HashMap d = new HashMap();
    public long M = -9223372036854775807L;

    public sc3(l25 l25Var, rcf rcfVar, nk5 nk5Var) {
        this.a = l25Var;
        this.b = nk5Var;
        this.c = rcfVar;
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
        this.f.u(new od6(nd6Var), s28Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final void a(List list, boolean z) {
        for (int i = 0; i < list.size(); i++) {
            qk5 qk5Var = (qk5) list.get(i);
            rc3 rc3Var = new rc3(this, qk5Var, z);
            afc n = as5.q(qk5Var.b.values()).n();
            while (n.hasNext()) {
                this.d.put((Uri) n.next(), rc3Var);
            }
        }
    }

    public final fk5 b(Uri uri, boolean z) {
        HashMap hashMap = this.d;
        rc3 rc3Var = (rc3) hashMap.get(uri);
        if (rc3Var == null) {
            return null;
        }
        fk5 b = rc3Var.b(uri);
        if (b != null && z) {
            h(uri, false);
            rc3 rc3Var2 = (rc3) hashMap.get(uri);
            rc3Var2.getClass();
            HashMap hashMap2 = rc3Var2.b;
            y1f.p(hashMap2.containsKey(uri));
            qc3 qc3Var = (qc3) hashMap2.get(uri);
            qc3Var.getClass();
            if (!qc3Var.x) {
                y1f.p(hashMap2.containsKey(uri));
                qc3 qc3Var2 = (qc3) hashMap2.get(uri);
                qc3Var2.getClass();
                qc3Var2.x = true;
                fk5 b2 = rc3Var2.b(uri);
                if (b2 != null && !b2.o) {
                    rc3Var2.e(uri, true);
                }
            }
        }
        return b;
    }

    public final or5 c(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return null;
                    }
                    return this.H;
                }
                return this.G;
            }
            return this.F;
        }
        return this.E;
    }

    public final Uri d(Uri uri) {
        bk5 bk5Var;
        fk5 fk5Var = this.J;
        if (fk5Var != null && fk5Var.v.e && (bk5Var = (bk5) fk5Var.t.get(uri)) != null) {
            Uri.Builder buildUpon = uri.buildUpon();
            buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(bk5Var.b));
            int i = bk5Var.c;
            if (i != -1) {
                buildUpon.appendQueryParameter("_HLS_part", String.valueOf(i));
            }
            return buildUpon.build();
        }
        return uri;
    }

    public final boolean e(long j, Uri uri) {
        rc3 rc3Var = (rc3) this.d.get(uri);
        if (rc3Var != null) {
            return rc3Var.c(j, uri);
        }
        return false;
    }

    public final boolean f(qk5 qk5Var, long j) {
        boolean z;
        rc3 rc3Var = (rc3) this.d.get(qk5Var.b());
        if (rc3Var == null) {
            return false;
        }
        Iterator it = rc3Var.b.values().iterator();
        boolean z2 = true;
        while (it.hasNext()) {
            if (j <= ((qc3) it.next()).r) {
                z = true;
            } else {
                z = false;
            }
            z2 &= z;
        }
        return z2;
    }

    @Override
    public final rd6 f2(td6 td6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        long min;
        s28 s28Var = (s28) td6Var;
        nd6 nd6Var = new nd6(s28Var.a, s28Var.b, j);
        b7b b7bVar = s28Var.d;
        nd6Var.d = b7bVar.c;
        nd6Var.e = b7bVar.d;
        nd6Var.f = j2;
        nd6Var.g = b7bVar.b;
        od6 od6Var = new od6(nd6Var);
        byte b = s28Var.c;
        this.c.getClass();
        Throwable th = iOException;
        while (true) {
            z = true;
            if (th != null) {
                if ((th instanceof q28) || (th instanceof FileNotFoundException) || (th instanceof kl5) || (th instanceof vd6) || ((th instanceof q83) && ((q83) th).a == 2008)) {
                    break;
                }
                th = th.getCause();
            } else {
                min = Math.min((i - 1) * 1000, 5000);
                break;
            }
        }
        min = -9223372036854775807L;
        if (min != -9223372036854775807L) {
            z = false;
        }
        this.f.s(od6Var, b, iOException, z);
        if (z) {
            return u07.E;
        }
        return new rd6(0, min);
    }

    public final boolean g(Uri uri) {
        byte b;
        rc3 rc3Var = (rc3) this.d.get(uri);
        if (rc3Var != null) {
            HashMap hashMap = rc3Var.b;
            y1f.p(hashMap.containsKey(uri));
            qc3 qc3Var = (qc3) hashMap.get(uri);
            qc3Var.getClass();
            if (qc3Var.e != null) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long max = Math.max(30000L, mhc.i0(qc3Var.e.u));
                fk5 fk5Var = qc3Var.e;
                if (fk5Var.o || (b = fk5Var.d) == 2 || b == 1 || qc3Var.f + max > elapsedRealtime) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void g0(td6 td6Var, long j, long j2) {
        jk5 jk5Var;
        s28 s28Var = (s28) td6Var;
        kk5 kk5Var = (kk5) s28Var.f;
        boolean z = kk5Var instanceof fk5;
        if (z) {
            String str = kk5Var.a;
            jk5 jk5Var2 = jk5.o;
            Uri parse = Uri.parse(str);
            iq4 iq4Var = new iq4();
            iq4Var.a = "0";
            iq4Var.r = pj7.n("application/x-mpegURL");
            List singletonList = Collections.singletonList(new ik5(parse, new jq4(iq4Var), null, null, null, null, null, null));
            List list = Collections.EMPTY_LIST;
            jk5Var = new jk5("", list, singletonList, list, list, list, list, null, null, false, Collections.EMPTY_MAP, list, null);
        } else {
            jk5Var = (jk5) kk5Var;
        }
        this.w = jk5Var;
        pb8 pb8Var = new pb8(jk5Var);
        try {
            pb8Var.d();
            this.E = (or5) pb8Var.f;
            this.F = pb8Var.c(1);
            this.G = pb8Var.c(2);
            this.H = pb8Var.c(3);
            jl4 jl4Var = this.w.n;
            if (jl4Var != null) {
                l25 l25Var = this.a;
                xl6 xl6Var = new xl6(this, (byte) 25);
                rb3 rb3Var = this.s;
                rb3Var.getClass();
                uj5 uj5Var = new uj5(l25Var, this, xl6Var, rb3Var);
                this.y = uj5Var;
                Uri uri = (Uri) jl4Var.b;
                String str2 = (String) jl4Var.c;
                jp jpVar = this.f;
                if (str2 != null) {
                    y1f.p(uj5Var.h.contains(str2));
                    uj5Var.l = str2;
                }
                uj5Var.k = true;
                uj5Var.c(-9223372036854775807L);
                l7b l7bVar = uj5Var.a;
                sq3 sq3Var = new sq3(uj5Var);
                l7bVar.d = uri;
                l7bVar.e = sq3Var;
                l7bVar.f = jpVar;
                l7bVar.h = new amb(new Handler(mhc.z(), null));
                l7bVar.i = new u07("SteeringManifestTracker");
                l7bVar.j = true;
                l7bVar.b();
            }
            this.I = ((qk5) this.E.get(0)).b();
            this.e.add(new pc3(this));
            a(this.E, true);
            a(this.F, false);
            a(this.G, false);
            a(this.H, false);
            nd6 nd6Var = new nd6(s28Var.a, s28Var.b, j);
            b7b b7bVar = s28Var.d;
            nd6Var.d = b7bVar.c;
            nd6Var.e = b7bVar.d;
            nd6Var.f = j2;
            nd6Var.g = b7bVar.b;
            od6 od6Var = new od6(nd6Var);
            rc3 rc3Var = (rc3) this.d.get(this.I);
            rc3Var.getClass();
            if (z) {
                Uri uri2 = s28Var.d.c;
                HashMap hashMap = rc3Var.b;
                y1f.p(hashMap.containsKey(uri2));
                qc3 qc3Var = (qc3) hashMap.get(uri2);
                qc3Var.getClass();
                qc3Var.d((fk5) kk5Var, od6Var);
            } else {
                rc3Var.e(this.I, false);
            }
            this.c.getClass();
            this.f.p(od6Var, 4);
        } catch (q28 e) {
            this.x = e;
        }
    }

    public final void h(Uri uri, boolean z) {
        boolean z2;
        if (!uri.equals(this.I)) {
            HashMap hashMap = this.d;
            rc3 rc3Var = (rc3) hashMap.get(uri);
            boolean z3 = false;
            if (rc3Var != null) {
                z2 = rc3Var.c;
            } else {
                z2 = false;
            }
            if (z2) {
                fk5 fk5Var = this.J;
                if (fk5Var == null || !fk5Var.o) {
                    rc3 rc3Var2 = (rc3) hashMap.get(uri);
                    rc3Var2.getClass();
                    fk5 b = rc3Var2.b(uri);
                    if (b != null && b.o) {
                        z3 = true;
                    }
                    if (!z3 && z) {
                        rc3Var2.d(uri, d(uri));
                        this.K = uri;
                        return;
                    }
                    this.I = uri;
                    if (z3) {
                        this.J = b;
                        this.r.v(b);
                        return;
                    }
                    rc3Var2.d(uri, d(uri));
                }
            }
        }
    }

    public final void i(Uri uri) {
        rc3 rc3Var = (rc3) this.d.get(uri);
        if (rc3Var != null) {
            HashMap hashMap = rc3Var.b;
            y1f.p(hashMap.containsKey(uri));
            qc3 qc3Var = (qc3) hashMap.get(uri);
            qc3Var.getClass();
            qc3Var.c.g();
            IOException iOException = qc3Var.w;
            if (iOException != null) {
                throw iOException;
            }
        }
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
        this.c.getClass();
        this.f.o(od6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
