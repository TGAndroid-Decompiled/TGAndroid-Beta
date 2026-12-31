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
public final class oc3 implements wd6 {
    public static final ta3 Q = new ta3((byte) 19);
    public vr5 H;
    public vr5 I;
    public vr5 J;
    public vr5 K;
    public Uri L;
    public qk5 M;
    public Uri N;
    public boolean O;
    public final tq9 a;
    public final yk5 b;
    public final rfi c;
    public yq f;
    public f17 h;
    public Handler n;
    public rk5 r;
    public fb3 s;
    public uk5 w;
    public k48 x;
    public fk5 y;
    public final CopyOnWriteArrayList e = new CopyOnWriteArrayList();
    public final HashMap d = new HashMap();
    public long P = -9223372036854775807L;

    public oc3(tq9 tq9Var, rfi rfiVar, yk5 yk5Var) {
        this.a = tq9Var;
        this.b = yk5Var;
        this.c = rfiVar;
    }

    @Override
    public final void A(zd6 zd6Var, long j, long j2) {
        uk5 uk5Var;
        m48 m48Var = (m48) zd6Var;
        vk5 vk5Var = (vk5) m48Var.f;
        boolean z = vk5Var instanceof qk5;
        if (z) {
            String str = vk5Var.a;
            uk5 uk5Var2 = uk5.o;
            Uri parse = Uri.parse(str);
            pq4 pq4Var = new pq4();
            pq4Var.a = "0";
            pq4Var.r = rj7.n("application/x-mpegURL");
            List singletonList = Collections.singletonList(new tk5(parse, new qq4(pq4Var), null, null, null, null, null, null));
            List list = Collections.EMPTY_LIST;
            uk5Var = new uk5("", list, singletonList, list, list, list, list, null, null, false, Collections.EMPTY_MAP, list, null);
        } else {
            uk5Var = (uk5) vk5Var;
        }
        this.w = uk5Var;
        oc8 oc8Var = new oc8(uk5Var);
        try {
            oc8Var.d();
            this.H = (vr5) oc8Var.f;
            this.I = oc8Var.c(1);
            this.J = oc8Var.c(2);
            this.K = oc8Var.c(3);
            oj3 oj3Var = this.w.n;
            if (oj3Var != null) {
                tq9 tq9Var = this.a;
                b93 b93Var = new b93(this);
                fb3 fb3Var = this.s;
                fb3Var.getClass();
                fk5 fk5Var = new fk5(tq9Var, this, b93Var, fb3Var);
                this.y = fk5Var;
                Uri uri = (Uri) oj3Var.b;
                String str2 = (String) oj3Var.c;
                yq yqVar = this.f;
                if (str2 != null) {
                    a7i.q(fk5Var.h.contains(str2));
                    fk5Var.l = str2;
                }
                fk5Var.k = true;
                fk5Var.c(-9223372036854775807L);
                id1 id1Var = fk5Var.a;
                b93 b93Var2 = new b93(fk5Var);
                id1Var.e = uri;
                id1Var.f = b93Var2;
                id1Var.g = yqVar;
                id1Var.i = new zjb(new Handler(pjf.B(), null));
                id1Var.j = new f17("SteeringManifestTracker");
                id1Var.b = true;
                id1Var.c();
            }
            this.L = ((bl5) this.H.get(0)).b();
            this.e.add(new lc3(this));
            a(this.H, true);
            a(this.I, false);
            a(this.J, false);
            a(this.K, false);
            td6 td6Var = new td6(m48Var.a, m48Var.b, j);
            w4b w4bVar = m48Var.d;
            td6Var.d = w4bVar.c;
            td6Var.e = w4bVar.d;
            td6Var.f = j2;
            td6Var.g = w4bVar.b;
            ud6 ud6Var = new ud6(td6Var);
            nc3 nc3Var = (nc3) this.d.get(this.L);
            nc3Var.getClass();
            if (z) {
                Uri uri2 = m48Var.d.c;
                HashMap hashMap = nc3Var.b;
                a7i.q(hashMap.containsKey(uri2));
                mc3 mc3Var = (mc3) hashMap.get(uri2);
                mc3Var.getClass();
                mc3Var.d((qk5) vk5Var, ud6Var);
            } else {
                nc3Var.e(this.L, false);
            }
            this.c.getClass();
            this.f.r(ud6Var, 4);
        } catch (k48 e) {
            this.x = e;
        }
    }

    @Override
    public final void Q(zd6 zd6Var, long j, long j2, int i) {
        m48 m48Var = (m48) zd6Var;
        td6 td6Var = new td6(m48Var.a, m48Var.b, j);
        if (i != 0) {
            w4b w4bVar = m48Var.d;
            td6Var.d = w4bVar.c;
            td6Var.e = w4bVar.d;
            td6Var.f = j2;
            td6Var.g = w4bVar.b;
        }
        this.f.w(new ud6(td6Var), m48Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final void a(List list, boolean z) {
        for (int i = 0; i < list.size(); i++) {
            bl5 bl5Var = (bl5) list.get(i);
            nc3 nc3Var = new nc3(this, bl5Var, z);
            vgf n = hs5.q(bl5Var.b.values()).n();
            while (n.hasNext()) {
                this.d.put((Uri) n.next(), nc3Var);
            }
        }
    }

    public final qk5 b(Uri uri, boolean z) {
        HashMap hashMap = this.d;
        nc3 nc3Var = (nc3) hashMap.get(uri);
        if (nc3Var == null) {
            return null;
        }
        qk5 b = nc3Var.b(uri);
        if (b != null && z) {
            h(uri, false);
            nc3 nc3Var2 = (nc3) hashMap.get(uri);
            nc3Var2.getClass();
            HashMap hashMap2 = nc3Var2.b;
            a7i.q(hashMap2.containsKey(uri));
            mc3 mc3Var = (mc3) hashMap2.get(uri);
            mc3Var.getClass();
            if (!mc3Var.x) {
                a7i.q(hashMap2.containsKey(uri));
                mc3 mc3Var2 = (mc3) hashMap2.get(uri);
                mc3Var2.getClass();
                mc3Var2.x = true;
                qk5 b2 = nc3Var2.b(uri);
                if (b2 != null && !b2.o) {
                    nc3Var2.e(uri, true);
                }
            }
        }
        return b;
    }

    public final vr5 c(int i) {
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
        mk5 mk5Var;
        qk5 qk5Var = this.M;
        if (qk5Var != null && qk5Var.v.e && (mk5Var = (mk5) qk5Var.t.get(uri)) != null) {
            Uri.Builder buildUpon = uri.buildUpon();
            buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(mk5Var.b));
            int i = mk5Var.c;
            if (i != -1) {
                buildUpon.appendQueryParameter("_HLS_part", String.valueOf(i));
            }
            return buildUpon.build();
        }
        return uri;
    }

    public final boolean e(long j, Uri uri) {
        nc3 nc3Var = (nc3) this.d.get(uri);
        if (nc3Var != null) {
            return nc3Var.c(j, uri);
        }
        return false;
    }

    public final boolean f(bl5 bl5Var, long j) {
        boolean z;
        nc3 nc3Var = (nc3) this.d.get(bl5Var.b());
        if (nc3Var == null) {
            return false;
        }
        Iterator it = nc3Var.b.values().iterator();
        boolean z2 = true;
        while (it.hasNext()) {
            if (j <= ((mc3) it.next()).r) {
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
        nc3 nc3Var = (nc3) this.d.get(uri);
        if (nc3Var != null) {
            HashMap hashMap = nc3Var.b;
            a7i.q(hashMap.containsKey(uri));
            mc3 mc3Var = (mc3) hashMap.get(uri);
            mc3Var.getClass();
            if (mc3Var.e != null) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long max = Math.max(30000L, pjf.n0(mc3Var.e.u));
                qk5 qk5Var = mc3Var.e;
                if (qk5Var.o || (b = qk5Var.d) == 2 || b == 1 || mc3Var.f + max > elapsedRealtime) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override
    public final xd6 g0(zd6 zd6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        long min;
        m48 m48Var = (m48) zd6Var;
        td6 td6Var = new td6(m48Var.a, m48Var.b, j);
        w4b w4bVar = m48Var.d;
        td6Var.d = w4bVar.c;
        td6Var.e = w4bVar.d;
        td6Var.f = j2;
        td6Var.g = w4bVar.b;
        ud6 ud6Var = new ud6(td6Var);
        byte b = m48Var.c;
        this.c.getClass();
        Throwable th = iOException;
        while (true) {
            z = true;
            if (th != null) {
                if ((th instanceof k48) || (th instanceof FileNotFoundException) || (th instanceof vl5) || (th instanceof be6) || ((th instanceof w73) && ((w73) th).a == 2008)) {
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
        this.f.u(ud6Var, b, iOException, z);
        if (z) {
            return f17.H;
        }
        return new xd6(0, min);
    }

    public final void h(Uri uri, boolean z) {
        boolean z2;
        if (!uri.equals(this.L)) {
            HashMap hashMap = this.d;
            nc3 nc3Var = (nc3) hashMap.get(uri);
            boolean z3 = false;
            if (nc3Var != null) {
                z2 = nc3Var.c;
            } else {
                z2 = false;
            }
            if (z2) {
                qk5 qk5Var = this.M;
                if (qk5Var == null || !qk5Var.o) {
                    nc3 nc3Var2 = (nc3) hashMap.get(uri);
                    nc3Var2.getClass();
                    qk5 b = nc3Var2.b(uri);
                    if (b != null && b.o) {
                        z3 = true;
                    }
                    if (!z3 && z) {
                        nc3Var2.d(uri, d(uri));
                        this.N = uri;
                        return;
                    }
                    this.L = uri;
                    if (z3) {
                        this.M = b;
                        this.r.v(b);
                        return;
                    }
                    nc3Var2.d(uri, d(uri));
                }
            }
        }
    }

    public final void i(Uri uri) {
        nc3 nc3Var = (nc3) this.d.get(uri);
        if (nc3Var != null) {
            HashMap hashMap = nc3Var.b;
            a7i.q(hashMap.containsKey(uri));
            mc3 mc3Var = (mc3) hashMap.get(uri);
            mc3Var.getClass();
            mc3Var.c.c();
            IOException iOException = mc3Var.w;
            if (iOException != null) {
                throw iOException;
            }
        }
    }

    @Override
    public final void t(zd6 zd6Var, long j, long j2, boolean z) {
        m48 m48Var = (m48) zd6Var;
        td6 td6Var = new td6(m48Var.a, m48Var.b, j);
        w4b w4bVar = m48Var.d;
        td6Var.d = w4bVar.c;
        td6Var.e = w4bVar.d;
        td6Var.f = j2;
        td6Var.g = w4bVar.b;
        ud6 ud6Var = new ud6(td6Var);
        this.c.getClass();
        this.f.q(ud6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
