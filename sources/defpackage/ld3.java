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
public final class ld3 implements le6 {
    public static final cc3 N = new cc3((byte) 14);
    public js5 E;
    public js5 F;
    public js5 G;
    public js5 H;
    public Uri I;
    public al5 J;
    public Uri K;
    public boolean L;
    public final uu2 a;
    public final il5 b;
    public final rdf c;
    public wp f;
    public o17 h;
    public Handler n;
    public bl5 r;
    public kc3 s;
    public el5 w;
    public g38 x;
    public pk5 y;
    public final CopyOnWriteArrayList e = new CopyOnWriteArrayList();
    public final HashMap d = new HashMap();
    public long M = -9223372036854775807L;

    public ld3(uu2 uu2Var, rdf rdfVar, il5 il5Var) {
        this.a = uu2Var;
        this.b = il5Var;
        this.c = rdfVar;
    }

    @Override
    public final void R0(oe6 oe6Var, long j, long j2, int i) {
        i38 i38Var = (i38) oe6Var;
        ie6 ie6Var = new ie6(i38Var.a, i38Var.b, j);
        if (i != 0) {
            u7b u7bVar = i38Var.d;
            ie6Var.d = u7bVar.c;
            ie6Var.e = u7bVar.d;
            ie6Var.f = j2;
            ie6Var.g = u7bVar.b;
        }
        this.f.v(new je6(ie6Var), i38Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final void a(List list, boolean z) {
        for (int i = 0; i < list.size(); i++) {
            ll5 ll5Var = (ll5) list.get(i);
            kd3 kd3Var = new kd3(this, ll5Var, z);
            vfc n = vs5.q(ll5Var.b.values()).n();
            while (n.hasNext()) {
                this.d.put((Uri) n.next(), kd3Var);
            }
        }
    }

    public final al5 b(Uri uri, boolean z) {
        HashMap hashMap = this.d;
        kd3 kd3Var = (kd3) hashMap.get(uri);
        if (kd3Var == null) {
            return null;
        }
        al5 b = kd3Var.b(uri);
        if (b != null && z) {
            h(uri, false);
            kd3 kd3Var2 = (kd3) hashMap.get(uri);
            kd3Var2.getClass();
            HashMap hashMap2 = kd3Var2.b;
            w2f.p(hashMap2.containsKey(uri));
            jd3 jd3Var = (jd3) hashMap2.get(uri);
            jd3Var.getClass();
            if (!jd3Var.x) {
                w2f.p(hashMap2.containsKey(uri));
                jd3 jd3Var2 = (jd3) hashMap2.get(uri);
                jd3Var2.getClass();
                jd3Var2.x = true;
                al5 b2 = kd3Var2.b(uri);
                if (b2 != null && !b2.o) {
                    kd3Var2.e(uri, true);
                }
            }
        }
        return b;
    }

    public final js5 c(int i) {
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

    @Override
    public final me6 c2(oe6 oe6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        long min;
        i38 i38Var = (i38) oe6Var;
        ie6 ie6Var = new ie6(i38Var.a, i38Var.b, j);
        u7b u7bVar = i38Var.d;
        ie6Var.d = u7bVar.c;
        ie6Var.e = u7bVar.d;
        ie6Var.f = j2;
        ie6Var.g = u7bVar.b;
        je6 je6Var = new je6(ie6Var);
        byte b = i38Var.c;
        this.c.getClass();
        Throwable th = iOException;
        while (true) {
            z = true;
            if (th != null) {
                if ((th instanceof g38) || (th instanceof FileNotFoundException) || (th instanceof fm5) || (th instanceof qe6) || ((th instanceof j93) && ((j93) th).a == 2008)) {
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
        this.f.s(je6Var, b, iOException, z);
        if (z) {
            return o17.E;
        }
        return new me6(0, min);
    }

    public final Uri d(Uri uri) {
        wk5 wk5Var;
        al5 al5Var = this.J;
        if (al5Var != null && al5Var.v.e && (wk5Var = (wk5) al5Var.t.get(uri)) != null) {
            Uri.Builder buildUpon = uri.buildUpon();
            buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(wk5Var.b));
            int i = wk5Var.c;
            if (i != -1) {
                buildUpon.appendQueryParameter("_HLS_part", String.valueOf(i));
            }
            return buildUpon.build();
        }
        return uri;
    }

    public final boolean e(long j, Uri uri) {
        kd3 kd3Var = (kd3) this.d.get(uri);
        if (kd3Var != null) {
            return kd3Var.c(j, uri);
        }
        return false;
    }

    public final boolean f(ll5 ll5Var, long j) {
        boolean z;
        kd3 kd3Var = (kd3) this.d.get(ll5Var.b());
        if (kd3Var == null) {
            return false;
        }
        Iterator it = kd3Var.b.values().iterator();
        boolean z2 = true;
        while (it.hasNext()) {
            if (j <= ((jd3) it.next()).r) {
                z = true;
            } else {
                z = false;
            }
            z2 &= z;
        }
        return z2;
    }

    @Override
    public final void f0(oe6 oe6Var, long j, long j2) {
        el5 el5Var;
        i38 i38Var = (i38) oe6Var;
        fl5 fl5Var = (fl5) i38Var.f;
        boolean z = fl5Var instanceof al5;
        if (z) {
            String str = fl5Var.a;
            el5 el5Var2 = el5.o;
            Uri parse = Uri.parse(str);
            cr4 cr4Var = new cr4();
            cr4Var.a = "0";
            cr4Var.r = jk7.n("application/x-mpegURL");
            List singletonList = Collections.singletonList(new dl5(parse, new dr4(cr4Var), null, null, null, null, null, null));
            List list = Collections.EMPTY_LIST;
            el5Var = new el5("", list, singletonList, list, list, list, list, null, null, false, Collections.EMPTY_MAP, list, null);
        } else {
            el5Var = (el5) fl5Var;
        }
        this.w = el5Var;
        fc8 fc8Var = new fc8(el5Var);
        try {
            fc8Var.d();
            this.E = (js5) fc8Var.f;
            this.F = fc8Var.c(1);
            this.G = fc8Var.c(2);
            this.H = fc8Var.c(3);
            em4 em4Var = this.w.n;
            if (em4Var != null) {
                uu2 uu2Var = this.a;
                if9 if9Var = new if9(this, (byte) 25);
                kc3 kc3Var = this.s;
                kc3Var.getClass();
                pk5 pk5Var = new pk5(uu2Var, this, if9Var, kc3Var);
                this.y = pk5Var;
                Uri uri = (Uri) em4Var.b;
                String str2 = (String) em4Var.c;
                wp wpVar = this.f;
                if (str2 != null) {
                    w2f.p(pk5Var.h.contains(str2));
                    pk5Var.l = str2;
                }
                pk5Var.k = true;
                pk5Var.c(-9223372036854775807L);
                e8b e8bVar = pk5Var.a;
                nz3 nz3Var = new nz3(pk5Var, (byte) 11);
                e8bVar.d = uri;
                e8bVar.e = nz3Var;
                e8bVar.f = wpVar;
                e8bVar.h = new tmb(new Handler(hic.z(), null));
                e8bVar.i = new o17("SteeringManifestTracker");
                e8bVar.j = true;
                e8bVar.b();
            }
            this.I = ((ll5) this.E.get(0)).b();
            this.e.add(new id3(this));
            a(this.E, true);
            a(this.F, false);
            a(this.G, false);
            a(this.H, false);
            ie6 ie6Var = new ie6(i38Var.a, i38Var.b, j);
            u7b u7bVar = i38Var.d;
            ie6Var.d = u7bVar.c;
            ie6Var.e = u7bVar.d;
            ie6Var.f = j2;
            ie6Var.g = u7bVar.b;
            je6 je6Var = new je6(ie6Var);
            kd3 kd3Var = (kd3) this.d.get(this.I);
            kd3Var.getClass();
            if (z) {
                Uri uri2 = i38Var.d.c;
                HashMap hashMap = kd3Var.b;
                w2f.p(hashMap.containsKey(uri2));
                jd3 jd3Var = (jd3) hashMap.get(uri2);
                jd3Var.getClass();
                jd3Var.d((al5) fl5Var, je6Var);
            } else {
                kd3Var.e(this.I, false);
            }
            this.c.getClass();
            this.f.p(je6Var, 4);
        } catch (g38 e) {
            this.x = e;
        }
    }

    public final boolean g(Uri uri) {
        byte b;
        kd3 kd3Var = (kd3) this.d.get(uri);
        if (kd3Var != null) {
            HashMap hashMap = kd3Var.b;
            w2f.p(hashMap.containsKey(uri));
            jd3 jd3Var = (jd3) hashMap.get(uri);
            jd3Var.getClass();
            if (jd3Var.e != null) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long max = Math.max(30000L, hic.i0(jd3Var.e.u));
                al5 al5Var = jd3Var.e;
                if (al5Var.o || (b = al5Var.d) == 2 || b == 1 || jd3Var.f + max > elapsedRealtime) {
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
            kd3 kd3Var = (kd3) hashMap.get(uri);
            boolean z3 = false;
            if (kd3Var != null) {
                z2 = kd3Var.c;
            } else {
                z2 = false;
            }
            if (z2) {
                al5 al5Var = this.J;
                if (al5Var == null || !al5Var.o) {
                    kd3 kd3Var2 = (kd3) hashMap.get(uri);
                    kd3Var2.getClass();
                    al5 b = kd3Var2.b(uri);
                    if (b != null && b.o) {
                        z3 = true;
                    }
                    if (!z3 && z) {
                        kd3Var2.d(uri, d(uri));
                        this.K = uri;
                        return;
                    }
                    this.I = uri;
                    if (z3) {
                        this.J = b;
                        this.r.v(b);
                        return;
                    }
                    kd3Var2.d(uri, d(uri));
                }
            }
        }
    }

    public final void i(Uri uri) {
        kd3 kd3Var = (kd3) this.d.get(uri);
        if (kd3Var != null) {
            HashMap hashMap = kd3Var.b;
            w2f.p(hashMap.containsKey(uri));
            jd3 jd3Var = (jd3) hashMap.get(uri);
            jd3Var.getClass();
            jd3Var.c.g();
            IOException iOException = jd3Var.w;
            if (iOException != null) {
                throw iOException;
            }
        }
    }

    @Override
    public final void w(oe6 oe6Var, long j, long j2, boolean z) {
        i38 i38Var = (i38) oe6Var;
        ie6 ie6Var = new ie6(i38Var.a, i38Var.b, j);
        u7b u7bVar = i38Var.d;
        ie6Var.d = u7bVar.c;
        ie6Var.e = u7bVar.d;
        ie6Var.f = j2;
        ie6Var.g = u7bVar.b;
        je6 je6Var = new je6(ie6Var);
        this.c.getClass();
        this.f.o(je6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
