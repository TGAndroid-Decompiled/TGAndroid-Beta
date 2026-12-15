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
public final class ie3 implements gh6 {
    public static final yc3 N = new yc3((byte) 14);
    public bv5 E;
    public bv5 F;
    public bv5 G;
    public bv5 H;
    public Uri I;
    public rn5 J;
    public Uri K;
    public boolean L;
    public final aj9 a;
    public final zn5 b;
    public final cif c;
    public kq f;
    public y37 h;
    public Handler n;
    public sn5 r;
    public gd3 s;
    public vn5 w;
    public y68 x;
    public gn5 y;
    public final CopyOnWriteArrayList e = new CopyOnWriteArrayList();
    public final HashMap d = new HashMap();
    public long M = -9223372036854775807L;

    public ie3(aj9 aj9Var, cif cifVar, zn5 zn5Var) {
        this.a = aj9Var;
        this.b = zn5Var;
        this.c = cifVar;
    }

    public final void a(List list, boolean z) {
        for (int i = 0; i < list.size(); i++) {
            co5 co5Var = (co5) list.get(i);
            he3 he3Var = new he3(this, co5Var, z);
            fkc n = nv5.q(co5Var.b.values()).n();
            while (n.hasNext()) {
                this.d.put((Uri) n.next(), he3Var);
            }
        }
    }

    public final rn5 b(Uri uri, boolean z) {
        HashMap hashMap = this.d;
        he3 he3Var = (he3) hashMap.get(uri);
        if (he3Var == null) {
            return null;
        }
        rn5 b = he3Var.b(uri);
        if (b != null && z) {
            h(uri, false);
            he3 he3Var2 = (he3) hashMap.get(uri);
            he3Var2.getClass();
            HashMap hashMap2 = he3Var2.b;
            o7f.p(hashMap2.containsKey(uri));
            ge3 ge3Var = (ge3) hashMap2.get(uri);
            ge3Var.getClass();
            if (!ge3Var.x) {
                o7f.p(hashMap2.containsKey(uri));
                ge3 ge3Var2 = (ge3) hashMap2.get(uri);
                ge3Var2.getClass();
                ge3Var2.x = true;
                rn5 b2 = he3Var2.b(uri);
                if (b2 != null && !b2.o) {
                    he3Var2.e(uri, true);
                }
            }
        }
        return b;
    }

    public final bv5 c(int i) {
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
        nn5 nn5Var;
        rn5 rn5Var = this.J;
        if (rn5Var != null && rn5Var.v.e && (nn5Var = (nn5) rn5Var.t.get(uri)) != null) {
            Uri.Builder buildUpon = uri.buildUpon();
            buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(nn5Var.b));
            int i = nn5Var.c;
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

    public final boolean f(co5 co5Var, long j) {
        boolean z;
        he3 he3Var = (he3) this.d.get(co5Var.b());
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
            o7f.p(hashMap.containsKey(uri));
            ge3 ge3Var = (ge3) hashMap.get(uri);
            ge3Var.getClass();
            if (ge3Var.e != null) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long max = Math.max(30000L, smc.i0(ge3Var.e.u));
                rn5 rn5Var = ge3Var.e;
                if (rn5Var.o || (b = rn5Var.d) == 2 || b == 1 || ge3Var.f + max > elapsedRealtime) {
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
                rn5 rn5Var = this.J;
                if (rn5Var == null || !rn5Var.o) {
                    he3 he3Var2 = (he3) hashMap.get(uri);
                    he3Var2.getClass();
                    rn5 b = he3Var2.b(uri);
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
    public final void i(jh6 jh6Var, long j, long j2, boolean z) {
        a78 a78Var = (a78) jh6Var;
        dh6 dh6Var = new dh6(a78Var.a, a78Var.b, j);
        acb acbVar = a78Var.d;
        dh6Var.d = acbVar.c;
        dh6Var.e = acbVar.d;
        dh6Var.f = j2;
        dh6Var.g = acbVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        this.c.getClass();
        this.f.o(eh6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void j(Uri uri) {
        he3 he3Var = (he3) this.d.get(uri);
        if (he3Var != null) {
            HashMap hashMap = he3Var.b;
            o7f.p(hashMap.containsKey(uri));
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
    public final void l(jh6 jh6Var, long j, long j2) {
        vn5 vn5Var;
        a78 a78Var = (a78) jh6Var;
        wn5 wn5Var = (wn5) a78Var.f;
        boolean z = wn5Var instanceof rn5;
        if (z) {
            String str = wn5Var.a;
            vn5 vn5Var2 = vn5.o;
            Uri parse = Uri.parse(str);
            hs4 hs4Var = new hs4();
            hs4Var.a = "0";
            hs4Var.r = wm7.n("application/x-mpegURL");
            List singletonList = Collections.singletonList(new un5(parse, new is4(hs4Var), null, null, null, null, null, null));
            List list = Collections.EMPTY_LIST;
            vn5Var = new vn5("", list, singletonList, list, list, list, list, null, null, false, Collections.EMPTY_MAP, list, null);
        } else {
            vn5Var = (vn5) wn5Var;
        }
        this.w = vn5Var;
        yf8 yf8Var = new yf8(vn5Var);
        try {
            yf8Var.d();
            this.E = (bv5) yf8Var.f;
            this.F = yf8Var.c(1);
            this.G = yf8Var.c(2);
            this.H = yf8Var.c(3);
            rq4 rq4Var = this.w.n;
            if (rq4Var != null) {
                aj9 aj9Var = this.a;
                ekd ekdVar = new ekd(this);
                gd3 gd3Var = this.s;
                gd3Var.getClass();
                gn5 gn5Var = new gn5(aj9Var, this, ekdVar, gd3Var);
                this.y = gn5Var;
                Uri uri = (Uri) rq4Var.b;
                String str2 = (String) rq4Var.c;
                kq kqVar = this.f;
                if (str2 != null) {
                    o7f.p(gn5Var.h.contains(str2));
                    gn5Var.l = str2;
                }
                gn5Var.k = true;
                gn5Var.c(-9223372036854775807L);
                jcb jcbVar = gn5Var.a;
                pd3 pd3Var = new pd3(gn5Var, (byte) 14);
                jcbVar.d = uri;
                jcbVar.e = pd3Var;
                jcbVar.f = kqVar;
                jcbVar.h = new erb(new Handler(smc.z(), null));
                jcbVar.i = new y37("SteeringManifestTracker");
                jcbVar.j = true;
                jcbVar.b();
            }
            this.I = ((co5) this.E.get(0)).b();
            this.e.add(new fe3(this));
            a(this.E, true);
            a(this.F, false);
            a(this.G, false);
            a(this.H, false);
            dh6 dh6Var = new dh6(a78Var.a, a78Var.b, j);
            acb acbVar = a78Var.d;
            dh6Var.d = acbVar.c;
            dh6Var.e = acbVar.d;
            dh6Var.f = j2;
            dh6Var.g = acbVar.b;
            eh6 eh6Var = new eh6(dh6Var);
            he3 he3Var = (he3) this.d.get(this.I);
            he3Var.getClass();
            if (z) {
                Uri uri2 = a78Var.d.c;
                HashMap hashMap = he3Var.b;
                o7f.p(hashMap.containsKey(uri2));
                ge3 ge3Var = (ge3) hashMap.get(uri2);
                ge3Var.getClass();
                ge3Var.d((rn5) wn5Var, eh6Var);
            } else {
                he3Var.e(this.I, false);
            }
            this.c.getClass();
            this.f.p(eh6Var, 4);
        } catch (y68 e) {
            this.x = e;
        }
    }

    @Override
    public final void r(jh6 jh6Var, long j, long j2, int i) {
        a78 a78Var = (a78) jh6Var;
        dh6 dh6Var = new dh6(a78Var.a, a78Var.b, j);
        if (i != 0) {
            acb acbVar = a78Var.d;
            dh6Var.d = acbVar.c;
            dh6Var.e = acbVar.d;
            dh6Var.f = j2;
            dh6Var.g = acbVar.b;
        }
        this.f.u(new eh6(dh6Var), a78Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override
    public final hh6 z(jh6 jh6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        long min;
        a78 a78Var = (a78) jh6Var;
        dh6 dh6Var = new dh6(a78Var.a, a78Var.b, j);
        acb acbVar = a78Var.d;
        dh6Var.d = acbVar.c;
        dh6Var.e = acbVar.d;
        dh6Var.f = j2;
        dh6Var.g = acbVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        byte b = a78Var.c;
        this.c.getClass();
        Throwable th = iOException;
        while (true) {
            z = true;
            if (th != null) {
                if ((th instanceof y68) || (th instanceof FileNotFoundException) || (th instanceof wo5) || (th instanceof lh6) || ((th instanceof fa3) && ((fa3) th).a == 2008)) {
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
        this.f.s(eh6Var, b, iOException, z);
        if (z) {
            return y37.E;
        }
        return new hh6(0, min);
    }
}
