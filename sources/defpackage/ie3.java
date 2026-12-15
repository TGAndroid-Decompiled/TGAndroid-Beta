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
public final class ie3 implements eh6 {
    public static final yc3 N = new yc3((byte) 14);
    public zu5 E;
    public zu5 F;
    public zu5 G;
    public zu5 H;
    public Uri I;
    public pn5 J;
    public Uri K;
    public boolean L;
    public final yi9 a;
    public final xn5 b;
    public final aif c;
    public kq f;
    public w37 h;
    public Handler n;
    public qn5 r;
    public gd3 s;
    public tn5 w;
    public w68 x;
    public en5 y;
    public final CopyOnWriteArrayList e = new CopyOnWriteArrayList();
    public final HashMap d = new HashMap();
    public long M = -9223372036854775807L;

    public ie3(yi9 yi9Var, aif aifVar, xn5 xn5Var) {
        this.a = yi9Var;
        this.b = xn5Var;
        this.c = aifVar;
    }

    public final void a(List list, boolean z) {
        for (int i = 0; i < list.size(); i++) {
            ao5 ao5Var = (ao5) list.get(i);
            he3 he3Var = new he3(this, ao5Var, z);
            dkc n = lv5.q(ao5Var.b.values()).n();
            while (n.hasNext()) {
                this.d.put((Uri) n.next(), he3Var);
            }
        }
    }

    public final pn5 b(Uri uri, boolean z) {
        HashMap hashMap = this.d;
        he3 he3Var = (he3) hashMap.get(uri);
        if (he3Var == null) {
            return null;
        }
        pn5 b = he3Var.b(uri);
        if (b != null && z) {
            h(uri, false);
            he3 he3Var2 = (he3) hashMap.get(uri);
            he3Var2.getClass();
            HashMap hashMap2 = he3Var2.b;
            m7f.p(hashMap2.containsKey(uri));
            ge3 ge3Var = (ge3) hashMap2.get(uri);
            ge3Var.getClass();
            if (!ge3Var.x) {
                m7f.p(hashMap2.containsKey(uri));
                ge3 ge3Var2 = (ge3) hashMap2.get(uri);
                ge3Var2.getClass();
                ge3Var2.x = true;
                pn5 b2 = he3Var2.b(uri);
                if (b2 != null && !b2.o) {
                    he3Var2.e(uri, true);
                }
            }
        }
        return b;
    }

    public final zu5 c(int i) {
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
        ln5 ln5Var;
        pn5 pn5Var = this.J;
        if (pn5Var != null && pn5Var.v.e && (ln5Var = (ln5) pn5Var.t.get(uri)) != null) {
            Uri.Builder buildUpon = uri.buildUpon();
            buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(ln5Var.b));
            int i = ln5Var.c;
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

    public final boolean f(ao5 ao5Var, long j) {
        boolean z;
        he3 he3Var = (he3) this.d.get(ao5Var.b());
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
            m7f.p(hashMap.containsKey(uri));
            ge3 ge3Var = (ge3) hashMap.get(uri);
            ge3Var.getClass();
            if (ge3Var.e != null) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long max = Math.max(30000L, pmc.i0(ge3Var.e.u));
                pn5 pn5Var = ge3Var.e;
                if (pn5Var.o || (b = pn5Var.d) == 2 || b == 1 || ge3Var.f + max > elapsedRealtime) {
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
                pn5 pn5Var = this.J;
                if (pn5Var == null || !pn5Var.o) {
                    he3 he3Var2 = (he3) hashMap.get(uri);
                    he3Var2.getClass();
                    pn5 b = he3Var2.b(uri);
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
    public final void i(hh6 hh6Var, long j, long j2, boolean z) {
        y68 y68Var = (y68) hh6Var;
        bh6 bh6Var = new bh6(y68Var.a, y68Var.b, j);
        ybb ybbVar = y68Var.d;
        bh6Var.d = ybbVar.c;
        bh6Var.e = ybbVar.d;
        bh6Var.f = j2;
        bh6Var.g = ybbVar.b;
        ch6 ch6Var = new ch6(bh6Var);
        this.c.getClass();
        this.f.o(ch6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void j(Uri uri) {
        he3 he3Var = (he3) this.d.get(uri);
        if (he3Var != null) {
            HashMap hashMap = he3Var.b;
            m7f.p(hashMap.containsKey(uri));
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
    public final void l(hh6 hh6Var, long j, long j2) {
        tn5 tn5Var;
        y68 y68Var = (y68) hh6Var;
        un5 un5Var = (un5) y68Var.f;
        boolean z = un5Var instanceof pn5;
        if (z) {
            String str = un5Var.a;
            tn5 tn5Var2 = tn5.o;
            Uri parse = Uri.parse(str);
            hs4 hs4Var = new hs4();
            hs4Var.a = "0";
            hs4Var.r = um7.n("application/x-mpegURL");
            List singletonList = Collections.singletonList(new sn5(parse, new is4(hs4Var), null, null, null, null, null, null));
            List list = Collections.EMPTY_LIST;
            tn5Var = new tn5("", list, singletonList, list, list, list, list, null, null, false, Collections.EMPTY_MAP, list, null);
        } else {
            tn5Var = (tn5) un5Var;
        }
        this.w = tn5Var;
        wf8 wf8Var = new wf8(tn5Var);
        try {
            wf8Var.d();
            this.E = (zu5) wf8Var.f;
            this.F = wf8Var.c(1);
            this.G = wf8Var.c(2);
            this.H = wf8Var.c(3);
            rq4 rq4Var = this.w.n;
            if (rq4Var != null) {
                yi9 yi9Var = this.a;
                ckd ckdVar = new ckd(this);
                gd3 gd3Var = this.s;
                gd3Var.getClass();
                en5 en5Var = new en5(yi9Var, this, ckdVar, gd3Var);
                this.y = en5Var;
                Uri uri = (Uri) rq4Var.b;
                String str2 = (String) rq4Var.c;
                kq kqVar = this.f;
                if (str2 != null) {
                    m7f.p(en5Var.h.contains(str2));
                    en5Var.l = str2;
                }
                en5Var.k = true;
                en5Var.c(-9223372036854775807L);
                hcb hcbVar = en5Var.a;
                pd3 pd3Var = new pd3(en5Var, (byte) 14);
                hcbVar.d = uri;
                hcbVar.e = pd3Var;
                hcbVar.f = kqVar;
                hcbVar.h = new crb(new Handler(pmc.z(), null));
                hcbVar.i = new w37("SteeringManifestTracker");
                hcbVar.j = true;
                hcbVar.b();
            }
            this.I = ((ao5) this.E.get(0)).b();
            this.e.add(new fe3(this));
            a(this.E, true);
            a(this.F, false);
            a(this.G, false);
            a(this.H, false);
            bh6 bh6Var = new bh6(y68Var.a, y68Var.b, j);
            ybb ybbVar = y68Var.d;
            bh6Var.d = ybbVar.c;
            bh6Var.e = ybbVar.d;
            bh6Var.f = j2;
            bh6Var.g = ybbVar.b;
            ch6 ch6Var = new ch6(bh6Var);
            he3 he3Var = (he3) this.d.get(this.I);
            he3Var.getClass();
            if (z) {
                Uri uri2 = y68Var.d.c;
                HashMap hashMap = he3Var.b;
                m7f.p(hashMap.containsKey(uri2));
                ge3 ge3Var = (ge3) hashMap.get(uri2);
                ge3Var.getClass();
                ge3Var.d((pn5) un5Var, ch6Var);
            } else {
                he3Var.e(this.I, false);
            }
            this.c.getClass();
            this.f.p(ch6Var, 4);
        } catch (w68 e) {
            this.x = e;
        }
    }

    @Override
    public final void r(hh6 hh6Var, long j, long j2, int i) {
        y68 y68Var = (y68) hh6Var;
        bh6 bh6Var = new bh6(y68Var.a, y68Var.b, j);
        if (i != 0) {
            ybb ybbVar = y68Var.d;
            bh6Var.d = ybbVar.c;
            bh6Var.e = ybbVar.d;
            bh6Var.f = j2;
            bh6Var.g = ybbVar.b;
        }
        this.f.u(new ch6(bh6Var), y68Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override
    public final fh6 z(hh6 hh6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        long min;
        y68 y68Var = (y68) hh6Var;
        bh6 bh6Var = new bh6(y68Var.a, y68Var.b, j);
        ybb ybbVar = y68Var.d;
        bh6Var.d = ybbVar.c;
        bh6Var.e = ybbVar.d;
        bh6Var.f = j2;
        bh6Var.g = ybbVar.b;
        ch6 ch6Var = new ch6(bh6Var);
        byte b = y68Var.c;
        this.c.getClass();
        Throwable th = iOException;
        while (true) {
            z = true;
            if (th != null) {
                if ((th instanceof w68) || (th instanceof FileNotFoundException) || (th instanceof uo5) || (th instanceof jh6) || ((th instanceof fa3) && ((fa3) th).a == 2008)) {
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
        this.f.s(ch6Var, b, iOException, z);
        if (z) {
            return w37.E;
        }
        return new fh6(0, min);
    }
}
