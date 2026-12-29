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
public final class fe3 implements kh6 {
    public static final ic3 Q = new ic3((byte) 19);
    public fv5 H;
    public fv5 I;
    public fv5 J;
    public fv5 K;
    public Uri L;
    public un5 M;
    public Uri N;
    public boolean O;
    public final zd3 a;
    public final co5 b;
    public final d8i c;
    public wq f;
    public d57 h;
    public Handler n;
    public vn5 r;
    public uc3 s;
    public yn5 w;
    public u88 x;
    public jn5 y;
    public final CopyOnWriteArrayList e = new CopyOnWriteArrayList();
    public final HashMap d = new HashMap();
    public long P = -9223372036854775807L;

    public fe3(zd3 zd3Var, d8i d8iVar, co5 co5Var) {
        this.a = zd3Var;
        this.b = co5Var;
        this.c = d8iVar;
    }

    @Override
    public final void E(nh6 nh6Var, long j, long j2) {
        yn5 yn5Var;
        w88 w88Var = (w88) nh6Var;
        zn5 zn5Var = (zn5) w88Var.f;
        boolean z = zn5Var instanceof un5;
        if (z) {
            String str = zn5Var.a;
            yn5 yn5Var2 = yn5.o;
            Uri parse = Uri.parse(str);
            dt4 dt4Var = new dt4();
            dt4Var.a = "0";
            dt4Var.r = xn7.n("application/x-mpegURL");
            List singletonList = Collections.singletonList(new xn5(parse, new et4(dt4Var), null, null, null, null, null, null));
            List list = Collections.EMPTY_LIST;
            yn5Var = new yn5("", list, singletonList, list, list, list, list, null, null, false, Collections.EMPTY_MAP, list, null);
        } else {
            yn5Var = (yn5) zn5Var;
        }
        this.w = yn5Var;
        kh8 kh8Var = new kh8(yn5Var);
        try {
            kh8Var.d();
            this.H = (fv5) kh8Var.f;
            this.I = kh8Var.c(1);
            this.J = kh8Var.c(2);
            this.K = kh8Var.c(3);
            ey3 ey3Var = this.w.n;
            if (ey3Var != null) {
                zd3 zd3Var = this.a;
                be3 be3Var = new be3(this, (byte) 0);
                uc3 uc3Var = this.s;
                uc3Var.getClass();
                jn5 jn5Var = new jn5(zd3Var, this, be3Var, uc3Var);
                this.y = jn5Var;
                Uri uri = (Uri) ey3Var.b;
                String str2 = (String) ey3Var.c;
                wq wqVar = this.f;
                if (str2 != null) {
                    wyh.q(jn5Var.h.contains(str2));
                    jn5Var.l = str2;
                }
                jn5Var.k = true;
                jn5Var.c(-9223372036854775807L);
                xd1 xd1Var = jn5Var.a;
                zd3 zd3Var2 = new zd3(jn5Var, (byte) 17);
                xd1Var.e = uri;
                xd1Var.f = zd3Var2;
                xd1Var.g = wqVar;
                xd1Var.i = new krb(new Handler(lbf.B(), null));
                xd1Var.j = new d57("SteeringManifestTracker");
                xd1Var.b = true;
                xd1Var.c();
            }
            this.L = ((fo5) this.H.get(0)).b();
            this.e.add(new ce3(this));
            a(this.H, true);
            a(this.I, false);
            a(this.J, false);
            a(this.K, false);
            hh6 hh6Var = new hh6(w88Var.a, w88Var.b, j);
            vbb vbbVar = w88Var.d;
            hh6Var.d = vbbVar.c;
            hh6Var.e = vbbVar.d;
            hh6Var.f = j2;
            hh6Var.g = vbbVar.b;
            ih6 ih6Var = new ih6(hh6Var);
            ee3 ee3Var = (ee3) this.d.get(this.L);
            ee3Var.getClass();
            if (z) {
                Uri uri2 = w88Var.d.c;
                HashMap hashMap = ee3Var.b;
                wyh.q(hashMap.containsKey(uri2));
                de3 de3Var = (de3) hashMap.get(uri2);
                de3Var.getClass();
                de3Var.d((un5) zn5Var, ih6Var);
            } else {
                ee3Var.e(this.L, false);
            }
            this.c.getClass();
            this.f.q(ih6Var, 4);
        } catch (u88 e) {
            this.x = e;
        }
    }

    @Override
    public final void R(nh6 nh6Var, long j, long j2, int i) {
        w88 w88Var = (w88) nh6Var;
        hh6 hh6Var = new hh6(w88Var.a, w88Var.b, j);
        if (i != 0) {
            vbb vbbVar = w88Var.d;
            hh6Var.d = vbbVar.c;
            hh6Var.e = vbbVar.d;
            hh6Var.f = j2;
            hh6Var.g = vbbVar.b;
        }
        this.f.v(new ih6(hh6Var), w88Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final void a(List list, boolean z) {
        for (int i = 0; i < list.size(); i++) {
            fo5 fo5Var = (fo5) list.get(i);
            ee3 ee3Var = new ee3(this, fo5Var, z);
            s8f n = rv5.q(fo5Var.b.values()).n();
            while (n.hasNext()) {
                this.d.put((Uri) n.next(), ee3Var);
            }
        }
    }

    public final un5 b(Uri uri, boolean z) {
        HashMap hashMap = this.d;
        ee3 ee3Var = (ee3) hashMap.get(uri);
        if (ee3Var == null) {
            return null;
        }
        un5 b = ee3Var.b(uri);
        if (b != null && z) {
            h(uri, false);
            ee3 ee3Var2 = (ee3) hashMap.get(uri);
            ee3Var2.getClass();
            HashMap hashMap2 = ee3Var2.b;
            wyh.q(hashMap2.containsKey(uri));
            de3 de3Var = (de3) hashMap2.get(uri);
            de3Var.getClass();
            if (!de3Var.x) {
                wyh.q(hashMap2.containsKey(uri));
                de3 de3Var2 = (de3) hashMap2.get(uri);
                de3Var2.getClass();
                de3Var2.x = true;
                un5 b2 = ee3Var2.b(uri);
                if (b2 != null && !b2.o) {
                    ee3Var2.e(uri, true);
                }
            }
        }
        return b;
    }

    public final fv5 c(int i) {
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
        qn5 qn5Var;
        un5 un5Var = this.M;
        if (un5Var != null && un5Var.v.e && (qn5Var = (qn5) un5Var.t.get(uri)) != null) {
            Uri.Builder buildUpon = uri.buildUpon();
            buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(qn5Var.b));
            int i = qn5Var.c;
            if (i != -1) {
                buildUpon.appendQueryParameter("_HLS_part", String.valueOf(i));
            }
            return buildUpon.build();
        }
        return uri;
    }

    public final boolean e(long j, Uri uri) {
        ee3 ee3Var = (ee3) this.d.get(uri);
        if (ee3Var != null) {
            return ee3Var.c(j, uri);
        }
        return false;
    }

    public final boolean f(fo5 fo5Var, long j) {
        boolean z;
        ee3 ee3Var = (ee3) this.d.get(fo5Var.b());
        if (ee3Var == null) {
            return false;
        }
        Iterator it = ee3Var.b.values().iterator();
        boolean z2 = true;
        while (it.hasNext()) {
            if (j <= ((de3) it.next()).r) {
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
        ee3 ee3Var = (ee3) this.d.get(uri);
        if (ee3Var != null) {
            HashMap hashMap = ee3Var.b;
            wyh.q(hashMap.containsKey(uri));
            de3 de3Var = (de3) hashMap.get(uri);
            de3Var.getClass();
            if (de3Var.e != null) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long max = Math.max(30000L, lbf.n0(de3Var.e.u));
                un5 un5Var = de3Var.e;
                if (un5Var.o || (b = un5Var.d) == 2 || b == 1 || de3Var.f + max > elapsedRealtime) {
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
            ee3 ee3Var = (ee3) hashMap.get(uri);
            boolean z3 = false;
            if (ee3Var != null) {
                z2 = ee3Var.c;
            } else {
                z2 = false;
            }
            if (z2) {
                un5 un5Var = this.M;
                if (un5Var == null || !un5Var.o) {
                    ee3 ee3Var2 = (ee3) hashMap.get(uri);
                    ee3Var2.getClass();
                    un5 b = ee3Var2.b(uri);
                    if (b != null && b.o) {
                        z3 = true;
                    }
                    if (!z3 && z) {
                        ee3Var2.d(uri, d(uri));
                        this.N = uri;
                        return;
                    }
                    this.L = uri;
                    if (z3) {
                        this.M = b;
                        this.r.v(b);
                        return;
                    }
                    ee3Var2.d(uri, d(uri));
                }
            }
        }
    }

    @Override
    public final void i(nh6 nh6Var, long j, long j2, boolean z) {
        w88 w88Var = (w88) nh6Var;
        hh6 hh6Var = new hh6(w88Var.a, w88Var.b, j);
        vbb vbbVar = w88Var.d;
        hh6Var.d = vbbVar.c;
        hh6Var.e = vbbVar.d;
        hh6Var.f = j2;
        hh6Var.g = vbbVar.b;
        ih6 ih6Var = new ih6(hh6Var);
        this.c.getClass();
        this.f.o(ih6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void j(Uri uri) {
        ee3 ee3Var = (ee3) this.d.get(uri);
        if (ee3Var != null) {
            HashMap hashMap = ee3Var.b;
            wyh.q(hashMap.containsKey(uri));
            de3 de3Var = (de3) hashMap.get(uri);
            de3Var.getClass();
            de3Var.c.e();
            IOException iOException = de3Var.w;
            if (iOException != null) {
                throw iOException;
            }
        }
    }

    @Override
    public final lh6 o0(nh6 nh6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        long min;
        w88 w88Var = (w88) nh6Var;
        hh6 hh6Var = new hh6(w88Var.a, w88Var.b, j);
        vbb vbbVar = w88Var.d;
        hh6Var.d = vbbVar.c;
        hh6Var.e = vbbVar.d;
        hh6Var.f = j2;
        hh6Var.g = vbbVar.b;
        ih6 ih6Var = new ih6(hh6Var);
        byte b = w88Var.c;
        this.c.getClass();
        Throwable th = iOException;
        while (true) {
            z = true;
            if (th != null) {
                if ((th instanceof u88) || (th instanceof FileNotFoundException) || (th instanceof zo5) || (th instanceof ph6) || ((th instanceof l93) && ((l93) th).a == 2008)) {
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
        this.f.t(ih6Var, b, iOException, z);
        if (z) {
            return d57.H;
        }
        return new lh6(0, min);
    }
}
