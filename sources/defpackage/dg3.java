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
public final class dg3 implements km6 {
    public static final ie3 Q = new ie3((byte) 19);
    public uz5 H;
    public uz5 I;
    public uz5 J;
    public uz5 K;
    public Uri L;
    public js5 M;
    public Uri N;
    public boolean O;
    public final ha5 a;
    public final rs5 b;
    public final ewe c;
    public lq f;
    public p97 h;
    public Handler n;
    public ks5 r;
    public ve3 s;
    public ns5 w;
    public md8 x;
    public yr5 y;
    public final CopyOnWriteArrayList e = new CopyOnWriteArrayList();
    public final HashMap d = new HashMap();
    public long P = -9223372036854775807L;

    public dg3(ha5 ha5Var, ewe eweVar, rs5 rs5Var) {
        this.a = ha5Var;
        this.b = rs5Var;
        this.c = eweVar;
    }

    @Override
    public final void G(nm6 nm6Var, long j, long j2, int i) {
        od8 od8Var = (od8) nm6Var;
        hm6 hm6Var = new hm6(od8Var.a, od8Var.b, j);
        if (i != 0) {
            sjb sjbVar = od8Var.d;
            hm6Var.d = sjbVar.c;
            hm6Var.e = sjbVar.d;
            hm6Var.f = j2;
            hm6Var.g = sjbVar.b;
        }
        this.f.v(new im6(hm6Var), od8Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override
    public final lm6 V(nm6 nm6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        long min;
        od8 od8Var = (od8) nm6Var;
        hm6 hm6Var = new hm6(od8Var.a, od8Var.b, j);
        sjb sjbVar = od8Var.d;
        hm6Var.d = sjbVar.c;
        hm6Var.e = sjbVar.d;
        hm6Var.f = j2;
        hm6Var.g = sjbVar.b;
        im6 im6Var = new im6(hm6Var);
        byte b = od8Var.c;
        this.c.getClass();
        Throwable th = iOException;
        while (true) {
            z = true;
            if (th != null) {
                if ((th instanceof md8) || (th instanceof FileNotFoundException) || (th instanceof ot5) || (th instanceof pm6) || ((th instanceof lb3) && ((lb3) th).a == 2008)) {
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
        this.f.t(im6Var, b, iOException, z);
        if (z) {
            return p97.H;
        }
        return new lm6(0, min);
    }

    public final void a(List list, boolean z) {
        for (int i = 0; i < list.size(); i++) {
            us5 us5Var = (us5) list.get(i);
            cg3 cg3Var = new cg3(this, us5Var, z);
            xsc n = g06.q(us5Var.b.values()).n();
            while (n.hasNext()) {
                this.d.put((Uri) n.next(), cg3Var);
            }
        }
    }

    public final js5 b(Uri uri, boolean z) {
        HashMap hashMap = this.d;
        cg3 cg3Var = (cg3) hashMap.get(uri);
        if (cg3Var == null) {
            return null;
        }
        js5 b = cg3Var.b(uri);
        if (b != null && z) {
            h(uri, false);
            cg3 cg3Var2 = (cg3) hashMap.get(uri);
            cg3Var2.getClass();
            HashMap hashMap2 = cg3Var2.b;
            nif.q(hashMap2.containsKey(uri));
            bg3 bg3Var = (bg3) hashMap2.get(uri);
            bg3Var.getClass();
            if (!bg3Var.x) {
                nif.q(hashMap2.containsKey(uri));
                bg3 bg3Var2 = (bg3) hashMap2.get(uri);
                bg3Var2.getClass();
                bg3Var2.x = true;
                js5 b2 = cg3Var2.b(uri);
                if (b2 != null && !b2.o) {
                    cg3Var2.e(uri, true);
                }
            }
        }
        return b;
    }

    public final uz5 c(int i) {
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
        fs5 fs5Var;
        js5 js5Var = this.M;
        if (js5Var != null && js5Var.v.e && (fs5Var = (fs5) js5Var.t.get(uri)) != null) {
            Uri.Builder buildUpon = uri.buildUpon();
            buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(fs5Var.b));
            int i = fs5Var.c;
            if (i != -1) {
                buildUpon.appendQueryParameter("_HLS_part", String.valueOf(i));
            }
            return buildUpon.build();
        }
        return uri;
    }

    public final boolean e(long j, Uri uri) {
        cg3 cg3Var = (cg3) this.d.get(uri);
        if (cg3Var != null) {
            return cg3Var.c(j, uri);
        }
        return false;
    }

    public final boolean f(us5 us5Var, long j) {
        boolean z;
        cg3 cg3Var = (cg3) this.d.get(us5Var.b());
        if (cg3Var == null) {
            return false;
        }
        Iterator it = cg3Var.b.values().iterator();
        boolean z2 = true;
        while (it.hasNext()) {
            if (j <= ((bg3) it.next()).r) {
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
        cg3 cg3Var = (cg3) this.d.get(uri);
        if (cg3Var != null) {
            HashMap hashMap = cg3Var.b;
            nif.q(hashMap.containsKey(uri));
            bg3 bg3Var = (bg3) hashMap.get(uri);
            bg3Var.getClass();
            if (bg3Var.e != null) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long max = Math.max(30000L, ovc.n0(bg3Var.e.u));
                js5 js5Var = bg3Var.e;
                if (js5Var.o || (b = js5Var.d) == 2 || b == 1 || bg3Var.f + max > elapsedRealtime) {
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
            cg3 cg3Var = (cg3) hashMap.get(uri);
            boolean z3 = false;
            if (cg3Var != null) {
                z2 = cg3Var.c;
            } else {
                z2 = false;
            }
            if (z2) {
                js5 js5Var = this.M;
                if (js5Var == null || !js5Var.o) {
                    cg3 cg3Var2 = (cg3) hashMap.get(uri);
                    cg3Var2.getClass();
                    js5 b = cg3Var2.b(uri);
                    if (b != null && b.o) {
                        z3 = true;
                    }
                    if (!z3 && z) {
                        cg3Var2.d(uri, d(uri));
                        this.N = uri;
                        return;
                    }
                    this.L = uri;
                    if (z3) {
                        this.M = b;
                        this.r.v(b);
                        return;
                    }
                    cg3Var2.d(uri, d(uri));
                }
            }
        }
    }

    public final void i(Uri uri) {
        cg3 cg3Var = (cg3) this.d.get(uri);
        if (cg3Var != null) {
            HashMap hashMap = cg3Var.b;
            nif.q(hashMap.containsKey(uri));
            bg3 bg3Var = (bg3) hashMap.get(uri);
            bg3Var.getClass();
            bg3Var.c.g();
            IOException iOException = bg3Var.w;
            if (iOException != null) {
                throw iOException;
            }
        }
    }

    @Override
    public final void o(nm6 nm6Var, long j, long j2, boolean z) {
        od8 od8Var = (od8) nm6Var;
        hm6 hm6Var = new hm6(od8Var.a, od8Var.b, j);
        sjb sjbVar = od8Var.d;
        hm6Var.d = sjbVar.c;
        hm6Var.e = sjbVar.d;
        hm6Var.f = j2;
        hm6Var.g = sjbVar.b;
        im6 im6Var = new im6(hm6Var);
        this.c.getClass();
        this.f.p(im6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override
    public final void x(nm6 nm6Var, long j, long j2) {
        ns5 ns5Var;
        od8 od8Var = (od8) nm6Var;
        os5 os5Var = (os5) od8Var.f;
        boolean z = os5Var instanceof js5;
        if (z) {
            String str = os5Var.a;
            ns5 ns5Var2 = ns5.o;
            Uri parse = Uri.parse(str);
            dw4 dw4Var = new dw4();
            dw4Var.a = "0";
            dw4Var.r = ns7.n("application/x-mpegURL");
            List singletonList = Collections.singletonList(new ms5(parse, new ew4(dw4Var), null, null, null, null, null, null));
            List list = Collections.EMPTY_LIST;
            ns5Var = new ns5("", list, singletonList, list, list, list, list, null, null, false, Collections.EMPTY_MAP, list, null);
        } else {
            ns5Var = (ns5) os5Var;
        }
        this.w = ns5Var;
        om8 om8Var = new om8(ns5Var);
        try {
            om8Var.d();
            this.H = (uz5) om8Var.f;
            this.I = om8Var.c(1);
            this.J = om8Var.c(2);
            this.K = om8Var.c(3);
            bb4 bb4Var = this.w.n;
            if (bb4Var != null) {
                ha5 ha5Var = this.a;
                uu6 uu6Var = new uu6(this);
                ve3 ve3Var = this.s;
                ve3Var.getClass();
                yr5 yr5Var = new yr5(ha5Var, this, uu6Var, ve3Var);
                this.y = yr5Var;
                Uri uri = (Uri) bb4Var.b;
                String str2 = (String) bb4Var.c;
                lq lqVar = this.f;
                if (str2 != null) {
                    nif.q(yr5Var.h.contains(str2));
                    yr5Var.l = str2;
                }
                yr5Var.k = true;
                yr5Var.c(-9223372036854775807L);
                t16 t16Var = yr5Var.a;
                br4 br4Var = new br4(yr5Var, (byte) 7);
                t16Var.e = uri;
                t16Var.f = br4Var;
                t16Var.g = lqVar;
                t16Var.i = new fzb(new Handler(ovc.B(), null));
                t16Var.j = new p97("SteeringManifestTracker");
                t16Var.a = true;
                t16Var.b();
            }
            this.L = ((us5) this.H.get(0)).b();
            this.e.add(new ag3(this));
            a(this.H, true);
            a(this.I, false);
            a(this.J, false);
            a(this.K, false);
            hm6 hm6Var = new hm6(od8Var.a, od8Var.b, j);
            sjb sjbVar = od8Var.d;
            hm6Var.d = sjbVar.c;
            hm6Var.e = sjbVar.d;
            hm6Var.f = j2;
            hm6Var.g = sjbVar.b;
            im6 im6Var = new im6(hm6Var);
            cg3 cg3Var = (cg3) this.d.get(this.L);
            cg3Var.getClass();
            if (z) {
                Uri uri2 = od8Var.d.c;
                HashMap hashMap = cg3Var.b;
                nif.q(hashMap.containsKey(uri2));
                bg3 bg3Var = (bg3) hashMap.get(uri2);
                bg3Var.getClass();
                bg3Var.d((js5) os5Var, im6Var);
            } else {
                cg3Var.e(this.L, false);
            }
            this.c.getClass();
            this.f.q(im6Var, 4);
        } catch (md8 e) {
            this.x = e;
        }
    }
}
