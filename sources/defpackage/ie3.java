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
public final class ie3 implements dh6 {
    public static final yc3 N = new yc3((byte) 14);
    public yu5 E;
    public yu5 F;
    public yu5 G;
    public yu5 H;
    public Uri I;
    public on5 J;
    public Uri K;
    public boolean L;
    public final xi9 a;
    public final wn5 b;
    public final yhf c;
    public kq f;
    public v37 h;
    public Handler n;
    public pn5 r;
    public gd3 s;
    public sn5 w;
    public v68 x;
    public dn5 y;
    public final CopyOnWriteArrayList e = new CopyOnWriteArrayList();
    public final HashMap d = new HashMap();
    public long M = -9223372036854775807L;

    public ie3(xi9 xi9Var, yhf yhfVar, wn5 wn5Var) {
        this.a = xi9Var;
        this.b = wn5Var;
        this.c = yhfVar;
    }

    public final void a(List list, boolean z) {
        for (int i = 0; i < list.size(); i++) {
            zn5 zn5Var = (zn5) list.get(i);
            he3 he3Var = new he3(this, zn5Var, z);
            bkc n = kv5.q(zn5Var.b.values()).n();
            while (n.hasNext()) {
                this.d.put((Uri) n.next(), he3Var);
            }
        }
    }

    public final on5 b(Uri uri, boolean z) {
        HashMap hashMap = this.d;
        he3 he3Var = (he3) hashMap.get(uri);
        if (he3Var == null) {
            return null;
        }
        on5 b = he3Var.b(uri);
        if (b != null && z) {
            h(uri, false);
            he3 he3Var2 = (he3) hashMap.get(uri);
            he3Var2.getClass();
            HashMap hashMap2 = he3Var2.b;
            k7f.p(hashMap2.containsKey(uri));
            ge3 ge3Var = (ge3) hashMap2.get(uri);
            ge3Var.getClass();
            if (!ge3Var.x) {
                k7f.p(hashMap2.containsKey(uri));
                ge3 ge3Var2 = (ge3) hashMap2.get(uri);
                ge3Var2.getClass();
                ge3Var2.x = true;
                on5 b2 = he3Var2.b(uri);
                if (b2 != null && !b2.o) {
                    he3Var2.e(uri, true);
                }
            }
        }
        return b;
    }

    public final yu5 c(int i) {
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
        kn5 kn5Var;
        on5 on5Var = this.J;
        if (on5Var != null && on5Var.v.e && (kn5Var = (kn5) on5Var.t.get(uri)) != null) {
            Uri.Builder buildUpon = uri.buildUpon();
            buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(kn5Var.b));
            int i = kn5Var.c;
            if (i != -1) {
                buildUpon.appendQueryParameter("_HLS_part", String.valueOf(i));
            }
            return buildUpon.build();
        }
        return uri;
    }

    public final boolean e(long j, Uri uri) {
        he3 he3Var = (he3) this.d.get(uri);
        if (he3Var != null) {
            return he3Var.c(j, uri);
        }
        return false;
    }

    public final boolean f(zn5 zn5Var, long j) {
        boolean z;
        he3 he3Var = (he3) this.d.get(zn5Var.b());
        if (he3Var == null) {
            return false;
        }
        Iterator it = he3Var.b.values().iterator();
        boolean z2 = true;
        while (it.hasNext()) {
            if (j <= ((ge3) it.next()).r) {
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
        he3 he3Var = (he3) this.d.get(uri);
        if (he3Var != null) {
            HashMap hashMap = he3Var.b;
            k7f.p(hashMap.containsKey(uri));
            ge3 ge3Var = (ge3) hashMap.get(uri);
            ge3Var.getClass();
            if (ge3Var.e != null) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long max = Math.max(30000L, nmc.i0(ge3Var.e.u));
                on5 on5Var = ge3Var.e;
                if (on5Var.o || (b = on5Var.d) == 2 || b == 1 || ge3Var.f + max > elapsedRealtime) {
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
        if (!uri.equals(this.I)) {
            HashMap hashMap = this.d;
            he3 he3Var = (he3) hashMap.get(uri);
            boolean z3 = false;
            if (he3Var != null) {
                z2 = he3Var.c;
            } else {
                z2 = false;
            }
            if (z2) {
                on5 on5Var = this.J;
                if (on5Var == null || !on5Var.o) {
                    he3 he3Var2 = (he3) hashMap.get(uri);
                    he3Var2.getClass();
                    on5 b = he3Var2.b(uri);
                    if (b != null && b.o) {
                        z3 = true;
                    }
                    if (!z3 && z) {
                        he3Var2.d(uri, d(uri));
                        this.K = uri;
                        return;
                    }
                    this.I = uri;
                    if (z3) {
                        this.J = b;
                        this.r.v(b);
                        return;
                    }
                    he3Var2.d(uri, d(uri));
                }
            }
        }
    }

    @Override
    public final void i(gh6 gh6Var, long j, long j2, boolean z) {
        x68 x68Var = (x68) gh6Var;
        ah6 ah6Var = new ah6(x68Var.a, x68Var.b, j);
        xbb xbbVar = x68Var.d;
        ah6Var.d = xbbVar.c;
        ah6Var.e = xbbVar.d;
        ah6Var.f = j2;
        ah6Var.g = xbbVar.b;
        bh6 bh6Var = new bh6(ah6Var);
        this.c.getClass();
        this.f.o(bh6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void j(Uri uri) {
        he3 he3Var = (he3) this.d.get(uri);
        if (he3Var != null) {
            HashMap hashMap = he3Var.b;
            k7f.p(hashMap.containsKey(uri));
            ge3 ge3Var = (ge3) hashMap.get(uri);
            ge3Var.getClass();
            ge3Var.c.b();
            IOException iOException = ge3Var.w;
            if (iOException != null) {
                throw iOException;
            }
        }
    }

    @Override
    public final void l(gh6 gh6Var, long j, long j2) {
        sn5 sn5Var;
        x68 x68Var = (x68) gh6Var;
        tn5 tn5Var = (tn5) x68Var.f;
        boolean z = tn5Var instanceof on5;
        if (z) {
            String str = tn5Var.a;
            sn5 sn5Var2 = sn5.o;
            Uri parse = Uri.parse(str);
            gs4 gs4Var = new gs4();
            gs4Var.a = "0";
            gs4Var.r = tm7.n("application/x-mpegURL");
            List singletonList = Collections.singletonList(new rn5(parse, new hs4(gs4Var), null, null, null, null, null, null));
            List list = Collections.EMPTY_LIST;
            sn5Var = new sn5("", list, singletonList, list, list, list, list, null, null, false, Collections.EMPTY_MAP, list, null);
        } else {
            sn5Var = (sn5) tn5Var;
        }
        this.w = sn5Var;
        vf8 vf8Var = new vf8(sn5Var);
        try {
            vf8Var.d();
            this.E = (yu5) vf8Var.f;
            this.F = vf8Var.c(1);
            this.G = vf8Var.c(2);
            this.H = vf8Var.c(3);
            qq4 qq4Var = this.w.n;
            if (qq4Var != null) {
                xi9 xi9Var = this.a;
                akd akdVar = new akd(this);
                gd3 gd3Var = this.s;
                gd3Var.getClass();
                dn5 dn5Var = new dn5(xi9Var, this, akdVar, gd3Var);
                this.y = dn5Var;
                Uri uri = (Uri) qq4Var.b;
                String str2 = (String) qq4Var.c;
                kq kqVar = this.f;
                if (str2 != null) {
                    k7f.p(dn5Var.h.contains(str2));
                    dn5Var.l = str2;
                }
                dn5Var.k = true;
                dn5Var.c(-9223372036854775807L);
                gcb gcbVar = dn5Var.a;
                pd3 pd3Var = new pd3(dn5Var, (byte) 14);
                gcbVar.d = uri;
                gcbVar.e = pd3Var;
                gcbVar.f = kqVar;
                gcbVar.h = new yqb(new Handler(nmc.z(), null));
                gcbVar.i = new v37("SteeringManifestTracker");
                gcbVar.j = true;
                gcbVar.b();
            }
            this.I = ((zn5) this.E.get(0)).b();
            this.e.add(new fe3(this));
            a(this.E, true);
            a(this.F, false);
            a(this.G, false);
            a(this.H, false);
            ah6 ah6Var = new ah6(x68Var.a, x68Var.b, j);
            xbb xbbVar = x68Var.d;
            ah6Var.d = xbbVar.c;
            ah6Var.e = xbbVar.d;
            ah6Var.f = j2;
            ah6Var.g = xbbVar.b;
            bh6 bh6Var = new bh6(ah6Var);
            he3 he3Var = (he3) this.d.get(this.I);
            he3Var.getClass();
            if (z) {
                Uri uri2 = x68Var.d.c;
                HashMap hashMap = he3Var.b;
                k7f.p(hashMap.containsKey(uri2));
                ge3 ge3Var = (ge3) hashMap.get(uri2);
                ge3Var.getClass();
                ge3Var.d((on5) tn5Var, bh6Var);
            } else {
                he3Var.e(this.I, false);
            }
            this.c.getClass();
            this.f.p(bh6Var, 4);
        } catch (v68 e) {
            this.x = e;
        }
    }

    @Override
    public final void r(gh6 gh6Var, long j, long j2, int i) {
        x68 x68Var = (x68) gh6Var;
        ah6 ah6Var = new ah6(x68Var.a, x68Var.b, j);
        if (i != 0) {
            xbb xbbVar = x68Var.d;
            ah6Var.d = xbbVar.c;
            ah6Var.e = xbbVar.d;
            ah6Var.f = j2;
            ah6Var.g = xbbVar.b;
        }
        this.f.u(new bh6(ah6Var), x68Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override
    public final eh6 z(gh6 gh6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        long min;
        x68 x68Var = (x68) gh6Var;
        ah6 ah6Var = new ah6(x68Var.a, x68Var.b, j);
        xbb xbbVar = x68Var.d;
        ah6Var.d = xbbVar.c;
        ah6Var.e = xbbVar.d;
        ah6Var.f = j2;
        ah6Var.g = xbbVar.b;
        bh6 bh6Var = new bh6(ah6Var);
        byte b = x68Var.c;
        this.c.getClass();
        Throwable th = iOException;
        while (true) {
            z = true;
            if (th != null) {
                if ((th instanceof v68) || (th instanceof FileNotFoundException) || (th instanceof to5) || (th instanceof ih6) || ((th instanceof fa3) && ((fa3) th).a == 2008)) {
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
        this.f.s(bh6Var, b, iOException, z);
        if (z) {
            return v37.E;
        }
        return new eh6(0, min);
    }
}
