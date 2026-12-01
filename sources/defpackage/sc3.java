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
public final class sc3 implements rd6 {
    public static final jb3 N = new jb3((byte) 14);
    public pr5 E;
    public pr5 F;
    public pr5 G;
    public pr5 H;
    public Uri I;
    public gk5 J;
    public Uri K;
    public boolean L;
    public final m25 a;
    public final ok5 b;
    public final qcf c;
    public jp f;
    public v07 h;
    public Handler n;
    public hk5 r;
    public rb3 s;
    public kk5 w;
    public p28 x;
    public vj5 y;
    public final CopyOnWriteArrayList e = new CopyOnWriteArrayList();
    public final HashMap d = new HashMap();
    public long M = -9223372036854775807L;

    public sc3(m25 m25Var, qcf qcfVar, ok5 ok5Var) {
        this.a = m25Var;
        this.b = ok5Var;
        this.c = qcfVar;
    }

    @Override
    public final void W0(ud6 ud6Var, long j, long j2, int i) {
        r28 r28Var = (r28) ud6Var;
        od6 od6Var = new od6(r28Var.a, r28Var.b, j);
        if (i != 0) {
            a7b a7bVar = r28Var.d;
            od6Var.d = a7bVar.c;
            od6Var.e = a7bVar.d;
            od6Var.f = j2;
            od6Var.g = a7bVar.b;
        }
        this.f.u(new pd6(od6Var), r28Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final void a(List list, boolean z) {
        for (int i = 0; i < list.size(); i++) {
            rk5 rk5Var = (rk5) list.get(i);
            rc3 rc3Var = new rc3(this, rk5Var, z);
            yec n = bs5.q(rk5Var.b.values()).n();
            while (n.hasNext()) {
                this.d.put((Uri) n.next(), rc3Var);
            }
        }
    }

    public final gk5 b(Uri uri, boolean z) {
        HashMap hashMap = this.d;
        rc3 rc3Var = (rc3) hashMap.get(uri);
        if (rc3Var == null) {
            return null;
        }
        gk5 b = rc3Var.b(uri);
        if (b != null && z) {
            h(uri, false);
            rc3 rc3Var2 = (rc3) hashMap.get(uri);
            rc3Var2.getClass();
            HashMap hashMap2 = rc3Var2.b;
            x1f.p(hashMap2.containsKey(uri));
            qc3 qc3Var = (qc3) hashMap2.get(uri);
            qc3Var.getClass();
            if (!qc3Var.x) {
                x1f.p(hashMap2.containsKey(uri));
                qc3 qc3Var2 = (qc3) hashMap2.get(uri);
                qc3Var2.getClass();
                qc3Var2.x = true;
                gk5 b2 = rc3Var2.b(uri);
                if (b2 != null && !b2.o) {
                    rc3Var2.e(uri, true);
                }
            }
        }
        return b;
    }

    public final pr5 c(int i) {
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
        ck5 ck5Var;
        gk5 gk5Var = this.J;
        if (gk5Var != null && gk5Var.v.e && (ck5Var = (ck5) gk5Var.t.get(uri)) != null) {
            Uri.Builder buildUpon = uri.buildUpon();
            buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(ck5Var.b));
            int i = ck5Var.c;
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

    public final boolean f(rk5 rk5Var, long j) {
        boolean z;
        rc3 rc3Var = (rc3) this.d.get(rk5Var.b());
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
    public final sd6 f2(ud6 ud6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        long min;
        r28 r28Var = (r28) ud6Var;
        od6 od6Var = new od6(r28Var.a, r28Var.b, j);
        a7b a7bVar = r28Var.d;
        od6Var.d = a7bVar.c;
        od6Var.e = a7bVar.d;
        od6Var.f = j2;
        od6Var.g = a7bVar.b;
        pd6 pd6Var = new pd6(od6Var);
        byte b = r28Var.c;
        this.c.getClass();
        Throwable th = iOException;
        while (true) {
            z = true;
            if (th != null) {
                if ((th instanceof p28) || (th instanceof FileNotFoundException) || (th instanceof ll5) || (th instanceof wd6) || ((th instanceof q83) && ((q83) th).a == 2008)) {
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
        this.f.s(pd6Var, b, iOException, z);
        if (z) {
            return v07.E;
        }
        return new sd6(0, min);
    }

    public final boolean g(Uri uri) {
        byte b;
        rc3 rc3Var = (rc3) this.d.get(uri);
        if (rc3Var != null) {
            HashMap hashMap = rc3Var.b;
            x1f.p(hashMap.containsKey(uri));
            qc3 qc3Var = (qc3) hashMap.get(uri);
            qc3Var.getClass();
            if (qc3Var.e != null) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long max = Math.max(30000L, jhc.i0(qc3Var.e.u));
                gk5 gk5Var = qc3Var.e;
                if (gk5Var.o || (b = gk5Var.d) == 2 || b == 1 || qc3Var.f + max > elapsedRealtime) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void g0(ud6 ud6Var, long j, long j2) {
        kk5 kk5Var;
        r28 r28Var = (r28) ud6Var;
        lk5 lk5Var = (lk5) r28Var.f;
        boolean z = lk5Var instanceof gk5;
        if (z) {
            String str = lk5Var.a;
            kk5 kk5Var2 = kk5.o;
            Uri parse = Uri.parse(str);
            jq4 jq4Var = new jq4();
            jq4Var.a = "0";
            jq4Var.r = pj7.n("application/x-mpegURL");
            List singletonList = Collections.singletonList(new jk5(parse, new kq4(jq4Var), null, null, null, null, null, null));
            List list = Collections.EMPTY_LIST;
            kk5Var = new kk5("", list, singletonList, list, list, list, list, null, null, false, Collections.EMPTY_MAP, list, null);
        } else {
            kk5Var = (kk5) lk5Var;
        }
        this.w = kk5Var;
        ob8 ob8Var = new ob8(kk5Var);
        try {
            ob8Var.d();
            this.E = (pr5) ob8Var.f;
            this.F = ob8Var.c(1);
            this.G = ob8Var.c(2);
            this.H = ob8Var.c(3);
            jl4 jl4Var = this.w.n;
            if (jl4Var != null) {
                m25 m25Var = this.a;
                yl6 yl6Var = new yl6(this, (byte) 25);
                rb3 rb3Var = this.s;
                rb3Var.getClass();
                vj5 vj5Var = new vj5(m25Var, this, yl6Var, rb3Var);
                this.y = vj5Var;
                Uri uri = (Uri) jl4Var.b;
                String str2 = (String) jl4Var.c;
                jp jpVar = this.f;
                if (str2 != null) {
                    x1f.p(vj5Var.h.contains(str2));
                    vj5Var.l = str2;
                }
                vj5Var.k = true;
                vj5Var.c(-9223372036854775807L);
                k7b k7bVar = vj5Var.a;
                tq3 tq3Var = new tq3(vj5Var);
                k7bVar.d = uri;
                k7bVar.e = tq3Var;
                k7bVar.f = jpVar;
                k7bVar.h = new zlb(new Handler(jhc.z(), null));
                k7bVar.i = new v07("SteeringManifestTracker");
                k7bVar.j = true;
                k7bVar.b();
            }
            this.I = ((rk5) this.E.get(0)).b();
            this.e.add(new pc3(this));
            a(this.E, true);
            a(this.F, false);
            a(this.G, false);
            a(this.H, false);
            od6 od6Var = new od6(r28Var.a, r28Var.b, j);
            a7b a7bVar = r28Var.d;
            od6Var.d = a7bVar.c;
            od6Var.e = a7bVar.d;
            od6Var.f = j2;
            od6Var.g = a7bVar.b;
            pd6 pd6Var = new pd6(od6Var);
            rc3 rc3Var = (rc3) this.d.get(this.I);
            rc3Var.getClass();
            if (z) {
                Uri uri2 = r28Var.d.c;
                HashMap hashMap = rc3Var.b;
                x1f.p(hashMap.containsKey(uri2));
                qc3 qc3Var = (qc3) hashMap.get(uri2);
                qc3Var.getClass();
                qc3Var.d((gk5) lk5Var, pd6Var);
            } else {
                rc3Var.e(this.I, false);
            }
            this.c.getClass();
            this.f.p(pd6Var, 4);
        } catch (p28 e) {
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
                gk5 gk5Var = this.J;
                if (gk5Var == null || !gk5Var.o) {
                    rc3 rc3Var2 = (rc3) hashMap.get(uri);
                    rc3Var2.getClass();
                    gk5 b = rc3Var2.b(uri);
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
            x1f.p(hashMap.containsKey(uri));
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
    public final void w(ud6 ud6Var, long j, long j2, boolean z) {
        r28 r28Var = (r28) ud6Var;
        od6 od6Var = new od6(r28Var.a, r28Var.b, j);
        a7b a7bVar = r28Var.d;
        od6Var.d = a7bVar.c;
        od6Var.e = a7bVar.d;
        od6Var.f = j2;
        od6Var.g = a7bVar.b;
        pd6 pd6Var = new pd6(od6Var);
        this.c.getClass();
        this.f.o(pd6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
