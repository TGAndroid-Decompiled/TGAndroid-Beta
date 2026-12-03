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
public final class md3 implements me6 {
    public static final dc3 N = new dc3((byte) 14);
    public ks5 E;
    public ks5 F;
    public ks5 G;
    public ks5 H;
    public Uri I;
    public bl5 J;
    public Uri K;
    public boolean L;
    public final vu2 a;
    public final jl5 b;
    public final qdf c;
    public xp f;
    public p17 h;
    public Handler n;
    public cl5 r;
    public lc3 s;
    public fl5 w;
    public g38 x;
    public qk5 y;
    public final CopyOnWriteArrayList e = new CopyOnWriteArrayList();
    public final HashMap d = new HashMap();
    public long M = -9223372036854775807L;

    public md3(vu2 vu2Var, qdf qdfVar, jl5 jl5Var) {
        this.a = vu2Var;
        this.b = jl5Var;
        this.c = qdfVar;
    }

    @Override
    public final void R0(pe6 pe6Var, long j, long j2, int i) {
        i38 i38Var = (i38) pe6Var;
        je6 je6Var = new je6(i38Var.a, i38Var.b, j);
        if (i != 0) {
            u7b u7bVar = i38Var.d;
            je6Var.d = u7bVar.c;
            je6Var.e = u7bVar.d;
            je6Var.f = j2;
            je6Var.g = u7bVar.b;
        }
        this.f.v(new ke6(je6Var), i38Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final void a(List list, boolean z) {
        for (int i = 0; i < list.size(); i++) {
            ml5 ml5Var = (ml5) list.get(i);
            ld3 ld3Var = new ld3(this, ml5Var, z);
            vfc n = ws5.q(ml5Var.b.values()).n();
            while (n.hasNext()) {
                this.d.put((Uri) n.next(), ld3Var);
            }
        }
    }

    public final bl5 b(Uri uri, boolean z) {
        HashMap hashMap = this.d;
        ld3 ld3Var = (ld3) hashMap.get(uri);
        if (ld3Var == null) {
            return null;
        }
        bl5 b = ld3Var.b(uri);
        if (b != null && z) {
            h(uri, false);
            ld3 ld3Var2 = (ld3) hashMap.get(uri);
            ld3Var2.getClass();
            HashMap hashMap2 = ld3Var2.b;
            v2f.p(hashMap2.containsKey(uri));
            kd3 kd3Var = (kd3) hashMap2.get(uri);
            kd3Var.getClass();
            if (!kd3Var.x) {
                v2f.p(hashMap2.containsKey(uri));
                kd3 kd3Var2 = (kd3) hashMap2.get(uri);
                kd3Var2.getClass();
                kd3Var2.x = true;
                bl5 b2 = ld3Var2.b(uri);
                if (b2 != null && !b2.o) {
                    ld3Var2.e(uri, true);
                }
            }
        }
        return b;
    }

    public final ks5 c(int i) {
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
    public final ne6 c2(pe6 pe6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        long min;
        i38 i38Var = (i38) pe6Var;
        je6 je6Var = new je6(i38Var.a, i38Var.b, j);
        u7b u7bVar = i38Var.d;
        je6Var.d = u7bVar.c;
        je6Var.e = u7bVar.d;
        je6Var.f = j2;
        je6Var.g = u7bVar.b;
        ke6 ke6Var = new ke6(je6Var);
        byte b = i38Var.c;
        this.c.getClass();
        Throwable th = iOException;
        while (true) {
            z = true;
            if (th != null) {
                if ((th instanceof g38) || (th instanceof FileNotFoundException) || (th instanceof gm5) || (th instanceof re6) || ((th instanceof k93) && ((k93) th).a == 2008)) {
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
        this.f.s(ke6Var, b, iOException, z);
        if (z) {
            return p17.E;
        }
        return new ne6(0, min);
    }

    public final Uri d(Uri uri) {
        xk5 xk5Var;
        bl5 bl5Var = this.J;
        if (bl5Var != null && bl5Var.v.e && (xk5Var = (xk5) bl5Var.t.get(uri)) != null) {
            Uri.Builder buildUpon = uri.buildUpon();
            buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(xk5Var.b));
            int i = xk5Var.c;
            if (i != -1) {
                buildUpon.appendQueryParameter("_HLS_part", String.valueOf(i));
            }
            return buildUpon.build();
        }
        return uri;
    }

    public final boolean e(long j, Uri uri) {
        ld3 ld3Var = (ld3) this.d.get(uri);
        if (ld3Var != null) {
            return ld3Var.c(j, uri);
        }
        return false;
    }

    public final boolean f(ml5 ml5Var, long j) {
        boolean z;
        ld3 ld3Var = (ld3) this.d.get(ml5Var.b());
        if (ld3Var == null) {
            return false;
        }
        Iterator it = ld3Var.b.values().iterator();
        boolean z2 = true;
        while (it.hasNext()) {
            if (j <= ((kd3) it.next()).r) {
                z = true;
            } else {
                z = false;
            }
            z2 &= z;
        }
        return z2;
    }

    @Override
    public final void f0(pe6 pe6Var, long j, long j2) {
        fl5 fl5Var;
        i38 i38Var = (i38) pe6Var;
        gl5 gl5Var = (gl5) i38Var.f;
        boolean z = gl5Var instanceof bl5;
        if (z) {
            String str = gl5Var.a;
            fl5 fl5Var2 = fl5.o;
            Uri parse = Uri.parse(str);
            dr4 dr4Var = new dr4();
            dr4Var.a = "0";
            dr4Var.r = jk7.n("application/x-mpegURL");
            List singletonList = Collections.singletonList(new el5(parse, new er4(dr4Var), null, null, null, null, null, null));
            List list = Collections.EMPTY_LIST;
            fl5Var = new fl5("", list, singletonList, list, list, list, list, null, null, false, Collections.EMPTY_MAP, list, null);
        } else {
            fl5Var = (fl5) gl5Var;
        }
        this.w = fl5Var;
        fc8 fc8Var = new fc8(fl5Var);
        try {
            fc8Var.d();
            this.E = (ks5) fc8Var.f;
            this.F = fc8Var.c(1);
            this.G = fc8Var.c(2);
            this.H = fc8Var.c(3);
            em4 em4Var = this.w.n;
            if (em4Var != null) {
                vu2 vu2Var = this.a;
                if9 if9Var = new if9(this, (byte) 25);
                lc3 lc3Var = this.s;
                lc3Var.getClass();
                qk5 qk5Var = new qk5(vu2Var, this, if9Var, lc3Var);
                this.y = qk5Var;
                Uri uri = (Uri) em4Var.b;
                String str2 = (String) em4Var.c;
                xp xpVar = this.f;
                if (str2 != null) {
                    v2f.p(qk5Var.h.contains(str2));
                    qk5Var.l = str2;
                }
                qk5Var.k = true;
                qk5Var.c(-9223372036854775807L);
                e8b e8bVar = qk5Var.a;
                oz3 oz3Var = new oz3(qk5Var, (byte) 11);
                e8bVar.d = uri;
                e8bVar.e = oz3Var;
                e8bVar.f = xpVar;
                e8bVar.h = new tmb(new Handler(hic.z(), null));
                e8bVar.i = new p17("SteeringManifestTracker");
                e8bVar.j = true;
                e8bVar.b();
            }
            this.I = ((ml5) this.E.get(0)).b();
            this.e.add(new jd3(this));
            a(this.E, true);
            a(this.F, false);
            a(this.G, false);
            a(this.H, false);
            je6 je6Var = new je6(i38Var.a, i38Var.b, j);
            u7b u7bVar = i38Var.d;
            je6Var.d = u7bVar.c;
            je6Var.e = u7bVar.d;
            je6Var.f = j2;
            je6Var.g = u7bVar.b;
            ke6 ke6Var = new ke6(je6Var);
            ld3 ld3Var = (ld3) this.d.get(this.I);
            ld3Var.getClass();
            if (z) {
                Uri uri2 = i38Var.d.c;
                HashMap hashMap = ld3Var.b;
                v2f.p(hashMap.containsKey(uri2));
                kd3 kd3Var = (kd3) hashMap.get(uri2);
                kd3Var.getClass();
                kd3Var.d((bl5) gl5Var, ke6Var);
            } else {
                ld3Var.e(this.I, false);
            }
            this.c.getClass();
            this.f.p(ke6Var, 4);
        } catch (g38 e) {
            this.x = e;
        }
    }

    public final boolean g(Uri uri) {
        byte b;
        ld3 ld3Var = (ld3) this.d.get(uri);
        if (ld3Var != null) {
            HashMap hashMap = ld3Var.b;
            v2f.p(hashMap.containsKey(uri));
            kd3 kd3Var = (kd3) hashMap.get(uri);
            kd3Var.getClass();
            if (kd3Var.e != null) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long max = Math.max(30000L, hic.i0(kd3Var.e.u));
                bl5 bl5Var = kd3Var.e;
                if (bl5Var.o || (b = bl5Var.d) == 2 || b == 1 || kd3Var.f + max > elapsedRealtime) {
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
            ld3 ld3Var = (ld3) hashMap.get(uri);
            boolean z3 = false;
            if (ld3Var != null) {
                z2 = ld3Var.c;
            } else {
                z2 = false;
            }
            if (z2) {
                bl5 bl5Var = this.J;
                if (bl5Var == null || !bl5Var.o) {
                    ld3 ld3Var2 = (ld3) hashMap.get(uri);
                    ld3Var2.getClass();
                    bl5 b = ld3Var2.b(uri);
                    if (b != null && b.o) {
                        z3 = true;
                    }
                    if (!z3 && z) {
                        ld3Var2.d(uri, d(uri));
                        this.K = uri;
                        return;
                    }
                    this.I = uri;
                    if (z3) {
                        this.J = b;
                        this.r.v(b);
                        return;
                    }
                    ld3Var2.d(uri, d(uri));
                }
            }
        }
    }

    public final void i(Uri uri) {
        ld3 ld3Var = (ld3) this.d.get(uri);
        if (ld3Var != null) {
            HashMap hashMap = ld3Var.b;
            v2f.p(hashMap.containsKey(uri));
            kd3 kd3Var = (kd3) hashMap.get(uri);
            kd3Var.getClass();
            kd3Var.c.g();
            IOException iOException = kd3Var.w;
            if (iOException != null) {
                throw iOException;
            }
        }
    }

    @Override
    public final void w(pe6 pe6Var, long j, long j2, boolean z) {
        i38 i38Var = (i38) pe6Var;
        je6 je6Var = new je6(i38Var.a, i38Var.b, j);
        u7b u7bVar = i38Var.d;
        je6Var.d = u7bVar.c;
        je6Var.e = u7bVar.d;
        je6Var.f = j2;
        je6Var.g = u7bVar.b;
        ke6 ke6Var = new ke6(je6Var);
        this.c.getClass();
        this.f.o(ke6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
