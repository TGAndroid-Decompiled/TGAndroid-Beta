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
public final class ee3 implements gh6 {
    public static final hc3 Q = new hc3((byte) 19);
    public dv5 H;
    public dv5 I;
    public dv5 J;
    public dv5 K;
    public Uri L;
    public sn5 M;
    public Uri N;
    public boolean O;
    public final yd3 a;
    public final ao5 b;
    public final k4i c;
    public wq f;
    public w37 h;
    public Handler n;
    public tn5 r;
    public tc3 s;
    public wn5 w;
    public c78 x;
    public hn5 y;
    public final CopyOnWriteArrayList e = new CopyOnWriteArrayList();
    public final HashMap d = new HashMap();
    public long P = -9223372036854775807L;

    public ee3(yd3 yd3Var, k4i k4iVar, ao5 ao5Var) {
        this.a = yd3Var;
        this.b = ao5Var;
        this.c = k4iVar;
    }

    @Override
    public final void E(jh6 jh6Var, long j, long j2) {
        wn5 wn5Var;
        e78 e78Var = (e78) jh6Var;
        xn5 xn5Var = (xn5) e78Var.f;
        boolean z = xn5Var instanceof sn5;
        if (z) {
            String str = xn5Var.a;
            wn5 wn5Var2 = wn5.o;
            Uri parse = Uri.parse(str);
            ct4 ct4Var = new ct4();
            ct4Var.a = "0";
            ct4Var.r = sm7.n("application/x-mpegURL");
            List singletonList = Collections.singletonList(new vn5(parse, new dt4(ct4Var), null, null, null, null, null, null));
            List list = Collections.EMPTY_LIST;
            wn5Var = new wn5("", list, singletonList, list, list, list, list, null, null, false, Collections.EMPTY_MAP, list, null);
        } else {
            wn5Var = (wn5) xn5Var;
        }
        this.w = wn5Var;
        sf8 sf8Var = new sf8(wn5Var);
        try {
            sf8Var.d();
            this.H = (dv5) sf8Var.f;
            this.I = sf8Var.c(1);
            this.J = sf8Var.c(2);
            this.K = sf8Var.c(3);
            dy3 dy3Var = this.w.n;
            if (dy3Var != null) {
                yd3 yd3Var = this.a;
                ae3 ae3Var = new ae3(this, (byte) 0);
                tc3 tc3Var = this.s;
                tc3Var.getClass();
                hn5 hn5Var = new hn5(yd3Var, this, ae3Var, tc3Var);
                this.y = hn5Var;
                Uri uri = (Uri) dy3Var.b;
                String str2 = (String) dy3Var.c;
                wq wqVar = this.f;
                if (str2 != null) {
                    evh.q(hn5Var.h.contains(str2));
                    hn5Var.l = str2;
                }
                hn5Var.k = true;
                hn5Var.c(-9223372036854775807L);
                cx5 cx5Var = hn5Var.a;
                yd3 yd3Var2 = new yd3(hn5Var, (byte) 17);
                cx5Var.e = uri;
                cx5Var.f = yd3Var2;
                cx5Var.g = wqVar;
                cx5Var.i = new cpb(new Handler(t7f.B(), null));
                cx5Var.j = new w37("SteeringManifestTracker");
                cx5Var.a = true;
                cx5Var.b();
            }
            this.L = ((do5) this.H.get(0)).b();
            this.e.add(new be3(this));
            a(this.H, true);
            a(this.I, false);
            a(this.J, false);
            a(this.K, false);
            dh6 dh6Var = new dh6(e78Var.a, e78Var.b, j);
            cab cabVar = e78Var.d;
            dh6Var.d = cabVar.c;
            dh6Var.e = cabVar.d;
            dh6Var.f = j2;
            dh6Var.g = cabVar.b;
            eh6 eh6Var = new eh6(dh6Var);
            de3 de3Var = (de3) this.d.get(this.L);
            de3Var.getClass();
            if (z) {
                Uri uri2 = e78Var.d.c;
                HashMap hashMap = de3Var.b;
                evh.q(hashMap.containsKey(uri2));
                ce3 ce3Var = (ce3) hashMap.get(uri2);
                ce3Var.getClass();
                ce3Var.d((sn5) xn5Var, eh6Var);
            } else {
                de3Var.e(this.L, false);
            }
            this.c.getClass();
            this.f.q(eh6Var, 4);
        } catch (c78 e) {
            this.x = e;
        }
    }

    @Override
    public final void R(jh6 jh6Var, long j, long j2, int i) {
        e78 e78Var = (e78) jh6Var;
        dh6 dh6Var = new dh6(e78Var.a, e78Var.b, j);
        if (i != 0) {
            cab cabVar = e78Var.d;
            dh6Var.d = cabVar.c;
            dh6Var.e = cabVar.d;
            dh6Var.f = j2;
            dh6Var.g = cabVar.b;
        }
        this.f.v(new eh6(dh6Var), e78Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final void a(List list, boolean z) {
        for (int i = 0; i < list.size(); i++) {
            do5 do5Var = (do5) list.get(i);
            de3 de3Var = new de3(this, do5Var, z);
            b5f n = pv5.q(do5Var.b.values()).n();
            while (n.hasNext()) {
                this.d.put((Uri) n.next(), de3Var);
            }
        }
    }

    public final sn5 b(Uri uri, boolean z) {
        HashMap hashMap = this.d;
        de3 de3Var = (de3) hashMap.get(uri);
        if (de3Var == null) {
            return null;
        }
        sn5 b = de3Var.b(uri);
        if (b != null && z) {
            h(uri, false);
            de3 de3Var2 = (de3) hashMap.get(uri);
            de3Var2.getClass();
            HashMap hashMap2 = de3Var2.b;
            evh.q(hashMap2.containsKey(uri));
            ce3 ce3Var = (ce3) hashMap2.get(uri);
            ce3Var.getClass();
            if (!ce3Var.x) {
                evh.q(hashMap2.containsKey(uri));
                ce3 ce3Var2 = (ce3) hashMap2.get(uri);
                ce3Var2.getClass();
                ce3Var2.x = true;
                sn5 b2 = de3Var2.b(uri);
                if (b2 != null && !b2.o) {
                    de3Var2.e(uri, true);
                }
            }
        }
        return b;
    }

    public final dv5 c(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return null;
                    }
                    return this.K;
                }
                return this.J;
            }
            return this.I;
        }
        return this.H;
    }

    public final Uri d(Uri uri) {
        on5 on5Var;
        sn5 sn5Var = this.M;
        if (sn5Var != null && sn5Var.v.e && (on5Var = (on5) sn5Var.t.get(uri)) != null) {
            Uri.Builder buildUpon = uri.buildUpon();
            buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(on5Var.b));
            int i = on5Var.c;
            if (i != -1) {
                buildUpon.appendQueryParameter("_HLS_part", String.valueOf(i));
            }
            return buildUpon.build();
        }
        return uri;
    }

    public final boolean e(long j, Uri uri) {
        de3 de3Var = (de3) this.d.get(uri);
        if (de3Var != null) {
            return de3Var.c(j, uri);
        }
        return false;
    }

    public final boolean f(do5 do5Var, long j) {
        boolean z;
        de3 de3Var = (de3) this.d.get(do5Var.b());
        if (de3Var == null) {
            return false;
        }
        Iterator it = de3Var.b.values().iterator();
        boolean z2 = true;
        while (it.hasNext()) {
            if (j <= ((ce3) it.next()).r) {
                z = true;
            } else {
                z = false;
            }
            z2 &= z;
        }
        return z2;
    }

    public final boolean g(Uri uri) {
        byte b;
        de3 de3Var = (de3) this.d.get(uri);
        if (de3Var != null) {
            HashMap hashMap = de3Var.b;
            evh.q(hashMap.containsKey(uri));
            ce3 ce3Var = (ce3) hashMap.get(uri);
            ce3Var.getClass();
            if (ce3Var.e != null) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long max = Math.max(30000L, t7f.n0(ce3Var.e.u));
                sn5 sn5Var = ce3Var.e;
                if (sn5Var.o || (b = sn5Var.d) == 2 || b == 1 || ce3Var.f + max > elapsedRealtime) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void h(Uri uri, boolean z) {
        boolean z2;
        if (!uri.equals(this.L)) {
            HashMap hashMap = this.d;
            de3 de3Var = (de3) hashMap.get(uri);
            boolean z3 = false;
            if (de3Var != null) {
                z2 = de3Var.c;
            } else {
                z2 = false;
            }
            if (z2) {
                sn5 sn5Var = this.M;
                if (sn5Var == null || !sn5Var.o) {
                    de3 de3Var2 = (de3) hashMap.get(uri);
                    de3Var2.getClass();
                    sn5 b = de3Var2.b(uri);
                    if (b != null && b.o) {
                        z3 = true;
                    }
                    if (!z3 && z) {
                        de3Var2.d(uri, d(uri));
                        this.N = uri;
                        return;
                    }
                    this.L = uri;
                    if (z3) {
                        this.M = b;
                        this.r.v(b);
                        return;
                    }
                    de3Var2.d(uri, d(uri));
                }
            }
        }
    }

    @Override
    public final void i(jh6 jh6Var, long j, long j2, boolean z) {
        e78 e78Var = (e78) jh6Var;
        dh6 dh6Var = new dh6(e78Var.a, e78Var.b, j);
        cab cabVar = e78Var.d;
        dh6Var.d = cabVar.c;
        dh6Var.e = cabVar.d;
        dh6Var.f = j2;
        dh6Var.g = cabVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        this.c.getClass();
        this.f.o(eh6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void j(Uri uri) {
        de3 de3Var = (de3) this.d.get(uri);
        if (de3Var != null) {
            HashMap hashMap = de3Var.b;
            evh.q(hashMap.containsKey(uri));
            ce3 ce3Var = (ce3) hashMap.get(uri);
            ce3Var.getClass();
            ce3Var.c.e();
            IOException iOException = ce3Var.w;
            if (iOException != null) {
                throw iOException;
            }
        }
    }

    @Override
    public final hh6 p0(jh6 jh6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        long min;
        e78 e78Var = (e78) jh6Var;
        dh6 dh6Var = new dh6(e78Var.a, e78Var.b, j);
        cab cabVar = e78Var.d;
        dh6Var.d = cabVar.c;
        dh6Var.e = cabVar.d;
        dh6Var.f = j2;
        dh6Var.g = cabVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        byte b = e78Var.c;
        this.c.getClass();
        Throwable th = iOException;
        while (true) {
            z = true;
            if (th != null) {
                if ((th instanceof c78) || (th instanceof FileNotFoundException) || (th instanceof xo5) || (th instanceof lh6) || ((th instanceof k93) && ((k93) th).a == 2008)) {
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
        this.f.t(eh6Var, b, iOException, z);
        if (z) {
            return w37.H;
        }
        return new hh6(0, min);
    }
}
