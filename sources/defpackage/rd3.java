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
public final class rd3 implements bf6 {
    public static final hc3 N = new hc3((byte) 14);
    public ys5 E;
    public ys5 F;
    public ys5 G;
    public ys5 H;
    public Uri I;
    public ol5 J;
    public Uri K;
    public boolean L;
    public final bu9 a;
    public final wl5 b;
    public final lff c;
    public cq f;
    public f27 h;
    public Handler n;
    public pl5 r;
    public pc3 s;
    public sl5 w;
    public u48 x;
    public dl5 y;
    public final CopyOnWriteArrayList e = new CopyOnWriteArrayList();
    public final HashMap d = new HashMap();
    public long M = -9223372036854775807L;

    public rd3(bu9 bu9Var, lff lffVar, wl5 wl5Var) {
        this.a = bu9Var;
        this.b = wl5Var;
        this.c = lffVar;
    }

    @Override
    public final void K0(ef6 ef6Var, long j, long j2, int i) {
        w48 w48Var = (w48) ef6Var;
        ye6 ye6Var = new ye6(w48Var.a, w48Var.b, j);
        if (i != 0) {
            q9b q9bVar = w48Var.d;
            ye6Var.d = q9bVar.c;
            ye6Var.e = q9bVar.d;
            ye6Var.f = j2;
            ye6Var.g = q9bVar.b;
        }
        this.f.v(new ze6(ye6Var), w48Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final void a(List list, boolean z) {
        for (int i = 0; i < list.size(); i++) {
            zl5 zl5Var = (zl5) list.get(i);
            qd3 qd3Var = new qd3(this, zl5Var, z);
            rhc n = kt5.q(zl5Var.b.values()).n();
            while (n.hasNext()) {
                this.d.put((Uri) n.next(), qd3Var);
            }
        }
    }

    public final ol5 b(Uri uri, boolean z) {
        HashMap hashMap = this.d;
        qd3 qd3Var = (qd3) hashMap.get(uri);
        if (qd3Var == null) {
            return null;
        }
        ol5 b = qd3Var.b(uri);
        if (b != null && z) {
            h(uri, false);
            qd3 qd3Var2 = (qd3) hashMap.get(uri);
            qd3Var2.getClass();
            HashMap hashMap2 = qd3Var2.b;
            u4f.p(hashMap2.containsKey(uri));
            pd3 pd3Var = (pd3) hashMap2.get(uri);
            pd3Var.getClass();
            if (!pd3Var.x) {
                u4f.p(hashMap2.containsKey(uri));
                pd3 pd3Var2 = (pd3) hashMap2.get(uri);
                pd3Var2.getClass();
                pd3Var2.x = true;
                ol5 b2 = qd3Var2.b(uri);
                if (b2 != null && !b2.o) {
                    qd3Var2.e(uri, true);
                }
            }
        }
        return b;
    }

    @Override
    public final cf6 b2(ef6 ef6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        long min;
        w48 w48Var = (w48) ef6Var;
        ye6 ye6Var = new ye6(w48Var.a, w48Var.b, j);
        q9b q9bVar = w48Var.d;
        ye6Var.d = q9bVar.c;
        ye6Var.e = q9bVar.d;
        ye6Var.f = j2;
        ye6Var.g = q9bVar.b;
        ze6 ze6Var = new ze6(ye6Var);
        byte b = w48Var.c;
        this.c.getClass();
        Throwable th = iOException;
        while (true) {
            z = true;
            if (th != null) {
                if ((th instanceof u48) || (th instanceof FileNotFoundException) || (th instanceof tm5) || (th instanceof gf6) || ((th instanceof o93) && ((o93) th).a == 2008)) {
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
        this.f.t(ze6Var, b, iOException, z);
        if (z) {
            return f27.E;
        }
        return new cf6(0, min);
    }

    public final ys5 c(int i) {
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
        kl5 kl5Var;
        ol5 ol5Var = this.J;
        if (ol5Var != null && ol5Var.v.e && (kl5Var = (kl5) ol5Var.t.get(uri)) != null) {
            Uri.Builder buildUpon = uri.buildUpon();
            buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(kl5Var.b));
            int i = kl5Var.c;
            if (i != -1) {
                buildUpon.appendQueryParameter("_HLS_part", String.valueOf(i));
            }
            return buildUpon.build();
        }
        return uri;
    }

    public final boolean e(long j, Uri uri) {
        qd3 qd3Var = (qd3) this.d.get(uri);
        if (qd3Var != null) {
            return qd3Var.c(j, uri);
        }
        return false;
    }

    @Override
    public final void e0(ef6 ef6Var, long j, long j2) {
        sl5 sl5Var;
        w48 w48Var = (w48) ef6Var;
        tl5 tl5Var = (tl5) w48Var.f;
        boolean z = tl5Var instanceof ol5;
        if (z) {
            String str = tl5Var.a;
            sl5 sl5Var2 = sl5.o;
            Uri parse = Uri.parse(str);
            nr4 nr4Var = new nr4();
            nr4Var.a = "0";
            nr4Var.r = al7.n("application/x-mpegURL");
            List singletonList = Collections.singletonList(new rl5(parse, new or4(nr4Var), null, null, null, null, null, null));
            List list = Collections.EMPTY_LIST;
            sl5Var = new sl5("", list, singletonList, list, list, list, list, null, null, false, Collections.EMPTY_MAP, list, null);
        } else {
            sl5Var = (sl5) tl5Var;
        }
        this.w = sl5Var;
        ud8 ud8Var = new ud8(sl5Var);
        try {
            ud8Var.d();
            this.E = (ys5) ud8Var.f;
            this.F = ud8Var.c(1);
            this.G = ud8Var.c(2);
            this.H = ud8Var.c(3);
            xp4 xp4Var = this.w.n;
            if (xp4Var != null) {
                bu9 bu9Var = this.a;
                v35 v35Var = new v35(this, (byte) 23);
                pc3 pc3Var = this.s;
                pc3Var.getClass();
                dl5 dl5Var = new dl5(bu9Var, this, v35Var, pc3Var);
                this.y = dl5Var;
                Uri uri = (Uri) xp4Var.b;
                String str2 = (String) xp4Var.c;
                cq cqVar = this.f;
                if (str2 != null) {
                    u4f.p(dl5Var.h.contains(str2));
                    dl5Var.l = str2;
                }
                dl5Var.k = true;
                dl5Var.c(-9223372036854775807L);
                aab aabVar = dl5Var.a;
                ad3 ad3Var = new ad3(dl5Var, (byte) 14);
                aabVar.d = uri;
                aabVar.e = ad3Var;
                aabVar.f = cqVar;
                aabVar.h = new oob(new Handler(dkc.z(), null));
                aabVar.i = new f27("SteeringManifestTracker");
                aabVar.j = true;
                aabVar.b();
            }
            this.I = ((zl5) this.E.get(0)).b();
            this.e.add(new od3(this));
            a(this.E, true);
            a(this.F, false);
            a(this.G, false);
            a(this.H, false);
            ye6 ye6Var = new ye6(w48Var.a, w48Var.b, j);
            q9b q9bVar = w48Var.d;
            ye6Var.d = q9bVar.c;
            ye6Var.e = q9bVar.d;
            ye6Var.f = j2;
            ye6Var.g = q9bVar.b;
            ze6 ze6Var = new ze6(ye6Var);
            qd3 qd3Var = (qd3) this.d.get(this.I);
            qd3Var.getClass();
            if (z) {
                Uri uri2 = w48Var.d.c;
                HashMap hashMap = qd3Var.b;
                u4f.p(hashMap.containsKey(uri2));
                pd3 pd3Var = (pd3) hashMap.get(uri2);
                pd3Var.getClass();
                pd3Var.d((ol5) tl5Var, ze6Var);
            } else {
                qd3Var.e(this.I, false);
            }
            this.c.getClass();
            this.f.p(ze6Var, 4);
        } catch (u48 e) {
            this.x = e;
        }
    }

    public final boolean f(zl5 zl5Var, long j) {
        boolean z;
        qd3 qd3Var = (qd3) this.d.get(zl5Var.b());
        if (qd3Var == null) {
            return false;
        }
        Iterator it = qd3Var.b.values().iterator();
        boolean z2 = true;
        while (it.hasNext()) {
            if (j <= ((pd3) it.next()).r) {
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
        qd3 qd3Var = (qd3) this.d.get(uri);
        if (qd3Var != null) {
            HashMap hashMap = qd3Var.b;
            u4f.p(hashMap.containsKey(uri));
            pd3 pd3Var = (pd3) hashMap.get(uri);
            pd3Var.getClass();
            if (pd3Var.e != null) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long max = Math.max(30000L, dkc.i0(pd3Var.e.u));
                ol5 ol5Var = pd3Var.e;
                if (ol5Var.o || (b = ol5Var.d) == 2 || b == 1 || pd3Var.f + max > elapsedRealtime) {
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
            qd3 qd3Var = (qd3) hashMap.get(uri);
            boolean z3 = false;
            if (qd3Var != null) {
                z2 = qd3Var.c;
            } else {
                z2 = false;
            }
            if (z2) {
                ol5 ol5Var = this.J;
                if (ol5Var == null || !ol5Var.o) {
                    qd3 qd3Var2 = (qd3) hashMap.get(uri);
                    qd3Var2.getClass();
                    ol5 b = qd3Var2.b(uri);
                    if (b != null && b.o) {
                        z3 = true;
                    }
                    if (!z3 && z) {
                        qd3Var2.d(uri, d(uri));
                        this.K = uri;
                        return;
                    }
                    this.I = uri;
                    if (z3) {
                        this.J = b;
                        this.r.v(b);
                        return;
                    }
                    qd3Var2.d(uri, d(uri));
                }
            }
        }
    }

    public final void i(Uri uri) {
        qd3 qd3Var = (qd3) this.d.get(uri);
        if (qd3Var != null) {
            HashMap hashMap = qd3Var.b;
            u4f.p(hashMap.containsKey(uri));
            pd3 pd3Var = (pd3) hashMap.get(uri);
            pd3Var.getClass();
            pd3Var.c.f();
            IOException iOException = pd3Var.w;
            if (iOException != null) {
                throw iOException;
            }
        }
    }

    @Override
    public final void w(ef6 ef6Var, long j, long j2, boolean z) {
        w48 w48Var = (w48) ef6Var;
        ye6 ye6Var = new ye6(w48Var.a, w48Var.b, j);
        q9b q9bVar = w48Var.d;
        ye6Var.d = q9bVar.c;
        ye6Var.e = q9bVar.d;
        ye6Var.f = j2;
        ye6Var.g = q9bVar.b;
        ze6 ze6Var = new ze6(ye6Var);
        this.c.getClass();
        this.f.o(ze6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
