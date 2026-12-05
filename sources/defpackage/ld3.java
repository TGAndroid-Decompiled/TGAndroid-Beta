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
public final class ld3 implements we6 {
    public static final cc3 N = new cc3((byte) 14);
    public rs5 E;
    public rs5 F;
    public rs5 G;
    public rs5 H;
    public Uri I;
    public il5 J;
    public Uri K;
    public boolean L;
    public final p35 a;
    public final ql5 b;
    public final fff c;
    public xp f;
    public z17 h;
    public Handler n;
    public jl5 r;
    public kc3 s;
    public ml5 w;
    public o48 x;
    public xk5 y;
    public final CopyOnWriteArrayList e = new CopyOnWriteArrayList();
    public final HashMap d = new HashMap();
    public long M = -9223372036854775807L;

    public ld3(p35 p35Var, fff fffVar, ql5 ql5Var) {
        this.a = p35Var;
        this.b = ql5Var;
        this.c = fffVar;
    }

    @Override
    public final void S0(ze6 ze6Var, long j, long j2, int i) {
        q48 q48Var = (q48) ze6Var;
        te6 te6Var = new te6(q48Var.a, q48Var.b, j);
        if (i != 0) {
            h9b h9bVar = q48Var.d;
            te6Var.d = h9bVar.c;
            te6Var.e = h9bVar.d;
            te6Var.f = j2;
            te6Var.g = h9bVar.b;
        }
        this.f.v(new ue6(te6Var), q48Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final void a(List list, boolean z) {
        for (int i = 0; i < list.size(); i++) {
            tl5 tl5Var = (tl5) list.get(i);
            kd3 kd3Var = new kd3(this, tl5Var, z);
            khc n = dt5.q(tl5Var.b.values()).n();
            while (n.hasNext()) {
                this.d.put((Uri) n.next(), kd3Var);
            }
        }
    }

    public final il5 b(Uri uri, boolean z) {
        HashMap hashMap = this.d;
        kd3 kd3Var = (kd3) hashMap.get(uri);
        if (kd3Var == null) {
            return null;
        }
        il5 b = kd3Var.b(uri);
        if (b != null && z) {
            h(uri, false);
            kd3 kd3Var2 = (kd3) hashMap.get(uri);
            kd3Var2.getClass();
            HashMap hashMap2 = kd3Var2.b;
            q4f.p(hashMap2.containsKey(uri));
            jd3 jd3Var = (jd3) hashMap2.get(uri);
            jd3Var.getClass();
            if (!jd3Var.x) {
                q4f.p(hashMap2.containsKey(uri));
                jd3 jd3Var2 = (jd3) hashMap2.get(uri);
                jd3Var2.getClass();
                jd3Var2.x = true;
                il5 b2 = kd3Var2.b(uri);
                if (b2 != null && !b2.o) {
                    kd3Var2.e(uri, true);
                }
            }
        }
        return b;
    }

    public final rs5 c(int i) {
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
        el5 el5Var;
        il5 il5Var = this.J;
        if (il5Var != null && il5Var.v.e && (el5Var = (el5) il5Var.t.get(uri)) != null) {
            Uri.Builder buildUpon = uri.buildUpon();
            buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(el5Var.b));
            int i = el5Var.c;
            if (i != -1) {
                buildUpon.appendQueryParameter("_HLS_part", String.valueOf(i));
            }
            return buildUpon.build();
        }
        return uri;
    }

    @Override
    public final xe6 d2(ze6 ze6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        long min;
        q48 q48Var = (q48) ze6Var;
        te6 te6Var = new te6(q48Var.a, q48Var.b, j);
        h9b h9bVar = q48Var.d;
        te6Var.d = h9bVar.c;
        te6Var.e = h9bVar.d;
        te6Var.f = j2;
        te6Var.g = h9bVar.b;
        ue6 ue6Var = new ue6(te6Var);
        byte b = q48Var.c;
        this.c.getClass();
        Throwable th = iOException;
        while (true) {
            z = true;
            if (th != null) {
                if ((th instanceof o48) || (th instanceof FileNotFoundException) || (th instanceof nm5) || (th instanceof bf6) || ((th instanceof j93) && ((j93) th).a == 2008)) {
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
        this.f.t(ue6Var, b, iOException, z);
        if (z) {
            return z17.E;
        }
        return new xe6(0, min);
    }

    public final boolean e(long j, Uri uri) {
        kd3 kd3Var = (kd3) this.d.get(uri);
        if (kd3Var != null) {
            return kd3Var.c(j, uri);
        }
        return false;
    }

    public final boolean f(tl5 tl5Var, long j) {
        boolean z;
        kd3 kd3Var = (kd3) this.d.get(tl5Var.b());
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
    public final void f0(ze6 ze6Var, long j, long j2) {
        ml5 ml5Var;
        q48 q48Var = (q48) ze6Var;
        nl5 nl5Var = (nl5) q48Var.f;
        boolean z = nl5Var instanceof il5;
        if (z) {
            String str = nl5Var.a;
            ml5 ml5Var2 = ml5.o;
            Uri parse = Uri.parse(str);
            lr4 lr4Var = new lr4();
            lr4Var.a = "0";
            lr4Var.r = uk7.n("application/x-mpegURL");
            List singletonList = Collections.singletonList(new ll5(parse, new mr4(lr4Var), null, null, null, null, null, null));
            List list = Collections.EMPTY_LIST;
            ml5Var = new ml5("", list, singletonList, list, list, list, list, null, null, false, Collections.EMPTY_MAP, list, null);
        } else {
            ml5Var = (ml5) nl5Var;
        }
        this.w = ml5Var;
        nd8 nd8Var = new nd8(ml5Var);
        try {
            nd8Var.d();
            this.E = (rs5) nd8Var.f;
            this.F = nd8Var.c(1);
            this.G = nd8Var.c(2);
            this.H = nd8Var.c(3);
            nm4 nm4Var = this.w.n;
            if (nm4Var != null) {
                p35 p35Var = this.a;
                ng9 ng9Var = new ng9(this, (byte) 25);
                kc3 kc3Var = this.s;
                kc3Var.getClass();
                xk5 xk5Var = new xk5(p35Var, this, ng9Var, kc3Var);
                this.y = xk5Var;
                Uri uri = (Uri) nm4Var.b;
                String str2 = (String) nm4Var.c;
                xp xpVar = this.f;
                if (str2 != null) {
                    q4f.p(xk5Var.h.contains(str2));
                    xk5Var.l = str2;
                }
                xk5Var.k = true;
                xk5Var.c(-9223372036854775807L);
                r9b r9bVar = xk5Var.a;
                or3 or3Var = new or3(xk5Var);
                r9bVar.d = uri;
                r9bVar.e = or3Var;
                r9bVar.f = xpVar;
                r9bVar.h = new gob(new Handler(wjc.z(), null));
                r9bVar.i = new z17("SteeringManifestTracker");
                r9bVar.j = true;
                r9bVar.b();
            }
            this.I = ((tl5) this.E.get(0)).b();
            this.e.add(new id3(this));
            a(this.E, true);
            a(this.F, false);
            a(this.G, false);
            a(this.H, false);
            te6 te6Var = new te6(q48Var.a, q48Var.b, j);
            h9b h9bVar = q48Var.d;
            te6Var.d = h9bVar.c;
            te6Var.e = h9bVar.d;
            te6Var.f = j2;
            te6Var.g = h9bVar.b;
            ue6 ue6Var = new ue6(te6Var);
            kd3 kd3Var = (kd3) this.d.get(this.I);
            kd3Var.getClass();
            if (z) {
                Uri uri2 = q48Var.d.c;
                HashMap hashMap = kd3Var.b;
                q4f.p(hashMap.containsKey(uri2));
                jd3 jd3Var = (jd3) hashMap.get(uri2);
                jd3Var.getClass();
                jd3Var.d((il5) nl5Var, ue6Var);
            } else {
                kd3Var.e(this.I, false);
            }
            this.c.getClass();
            this.f.q(ue6Var, 4);
        } catch (o48 e) {
            this.x = e;
        }
    }

    public final boolean g(Uri uri) {
        byte b;
        kd3 kd3Var = (kd3) this.d.get(uri);
        if (kd3Var != null) {
            HashMap hashMap = kd3Var.b;
            q4f.p(hashMap.containsKey(uri));
            jd3 jd3Var = (jd3) hashMap.get(uri);
            jd3Var.getClass();
            if (jd3Var.e != null) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long max = Math.max(30000L, wjc.i0(jd3Var.e.u));
                il5 il5Var = jd3Var.e;
                if (il5Var.o || (b = il5Var.d) == 2 || b == 1 || jd3Var.f + max > elapsedRealtime) {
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
                il5 il5Var = this.J;
                if (il5Var == null || !il5Var.o) {
                    kd3 kd3Var2 = (kd3) hashMap.get(uri);
                    kd3Var2.getClass();
                    il5 b = kd3Var2.b(uri);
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
            q4f.p(hashMap.containsKey(uri));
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
    public final void v(ze6 ze6Var, long j, long j2, boolean z) {
        q48 q48Var = (q48) ze6Var;
        te6 te6Var = new te6(q48Var.a, q48Var.b, j);
        h9b h9bVar = q48Var.d;
        te6Var.d = h9bVar.c;
        te6Var.e = h9bVar.d;
        te6Var.f = j2;
        te6Var.g = h9bVar.b;
        ue6 ue6Var = new ue6(te6Var);
        this.c.getClass();
        this.f.p(ue6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
