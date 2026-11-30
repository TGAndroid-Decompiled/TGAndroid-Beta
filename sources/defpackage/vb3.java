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
public final class vb3 implements pb6 {
    public static final ma3 N = new ma3((byte) 12);
    public op5 E;
    public op5 F;
    public op5 G;
    public op5 H;
    public Uri I;
    public ei5 J;
    public Uri K;
    public boolean L;
    public final wbd a;
    public final mi5 b;
    public final w9f c;
    public kp f;
    public vy6 h;
    public Handler n;
    public fi5 r;
    public ua3 s;
    public ii5 w;
    public e08 x;
    public th5 y;
    public final CopyOnWriteArrayList e = new CopyOnWriteArrayList();
    public final HashMap d = new HashMap();
    public long M = -9223372036854775807L;

    public vb3(wbd wbdVar, w9f w9fVar, mi5 mi5Var) {
        this.a = wbdVar;
        this.b = mi5Var;
        this.c = w9fVar;
    }

    @Override
    public final void R0(sb6 sb6Var, long j, long j2, int i) {
        g08 g08Var = (g08) sb6Var;
        mb6 mb6Var = new mb6(g08Var.a, g08Var.b, j);
        if (i != 0) {
            p4b p4bVar = g08Var.d;
            mb6Var.d = p4bVar.c;
            mb6Var.e = p4bVar.d;
            mb6Var.f = j2;
            mb6Var.g = p4bVar.b;
        }
        this.f.v(new nb6(mb6Var), g08Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final void a(List list, boolean z) {
        for (int i = 0; i < list.size(); i++) {
            pi5 pi5Var = (pi5) list.get(i);
            ub3 ub3Var = new ub3(this, pi5Var, z);
            mcc n = aq5.q(pi5Var.b.values()).n();
            while (n.hasNext()) {
                this.d.put((Uri) n.next(), ub3Var);
            }
        }
    }

    public final ei5 b(Uri uri, boolean z) {
        HashMap hashMap = this.d;
        ub3 ub3Var = (ub3) hashMap.get(uri);
        if (ub3Var == null) {
            return null;
        }
        ei5 b = ub3Var.b(uri);
        if (b != null && z) {
            i(uri, false);
            ub3 ub3Var2 = (ub3) hashMap.get(uri);
            ub3Var2.getClass();
            HashMap hashMap2 = ub3Var2.b;
            yye.p(hashMap2.containsKey(uri));
            tb3 tb3Var = (tb3) hashMap2.get(uri);
            tb3Var.getClass();
            if (!tb3Var.x) {
                yye.p(hashMap2.containsKey(uri));
                tb3 tb3Var2 = (tb3) hashMap2.get(uri);
                tb3Var2.getClass();
                tb3Var2.x = true;
                ei5 b2 = ub3Var2.b(uri);
                if (b2 != null && !b2.o) {
                    ub3Var2.e(uri, true);
                }
            }
        }
        return b;
    }

    public final op5 c(int i) {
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
    public final qb6 c2(sb6 sb6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        long min;
        g08 g08Var = (g08) sb6Var;
        mb6 mb6Var = new mb6(g08Var.a, g08Var.b, j);
        p4b p4bVar = g08Var.d;
        mb6Var.d = p4bVar.c;
        mb6Var.e = p4bVar.d;
        mb6Var.f = j2;
        mb6Var.g = p4bVar.b;
        nb6 nb6Var = new nb6(mb6Var);
        byte b = g08Var.c;
        this.c.getClass();
        Throwable th = iOException;
        while (true) {
            z = true;
            if (th != null) {
                if ((th instanceof e08) || (th instanceof FileNotFoundException) || (th instanceof jj5) || (th instanceof ub6) || ((th instanceof t73) && ((t73) th).a == 2008)) {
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
        this.f.s(nb6Var, b, iOException, z);
        if (z) {
            return vy6.E;
        }
        return new qb6(0, min);
    }

    public final Uri d(Uri uri) {
        ai5 ai5Var;
        ei5 ei5Var = this.J;
        if (ei5Var != null && ei5Var.v.e && (ai5Var = (ai5) ei5Var.t.get(uri)) != null) {
            Uri.Builder buildUpon = uri.buildUpon();
            buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(ai5Var.b));
            int i = ai5Var.c;
            if (i != -1) {
                buildUpon.appendQueryParameter("_HLS_part", String.valueOf(i));
            }
            return buildUpon.build();
        }
        return uri;
    }

    public final boolean e(long j, Uri uri) {
        ub3 ub3Var = (ub3) this.d.get(uri);
        if (ub3Var != null) {
            return ub3Var.c(j, uri);
        }
        return false;
    }

    @Override
    public final void f(sb6 sb6Var, long j, long j2, boolean z) {
        g08 g08Var = (g08) sb6Var;
        mb6 mb6Var = new mb6(g08Var.a, g08Var.b, j);
        p4b p4bVar = g08Var.d;
        mb6Var.d = p4bVar.c;
        mb6Var.e = p4bVar.d;
        mb6Var.f = j2;
        mb6Var.g = p4bVar.b;
        nb6 nb6Var = new nb6(mb6Var);
        this.c.getClass();
        this.f.o(nb6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override
    public final void f0(sb6 sb6Var, long j, long j2) {
        ii5 ii5Var;
        g08 g08Var = (g08) sb6Var;
        ji5 ji5Var = (ji5) g08Var.f;
        boolean z = ji5Var instanceof ei5;
        if (z) {
            String str = ji5Var.a;
            ii5 ii5Var2 = ii5.o;
            Uri parse = Uri.parse(str);
            hp4 hp4Var = new hp4();
            hp4Var.a = "0";
            hp4Var.r = lh7.n("application/x-mpegURL");
            List singletonList = Collections.singletonList(new hi5(parse, new ip4(hp4Var), null, null, null, null, null, null));
            List list = Collections.EMPTY_LIST;
            ii5Var = new ii5("", list, singletonList, list, list, list, list, null, null, false, Collections.EMPTY_MAP, list, null);
        } else {
            ii5Var = (ii5) ji5Var;
        }
        this.w = ii5Var;
        d98 d98Var = new d98(ii5Var);
        try {
            d98Var.d();
            this.E = (op5) d98Var.f;
            this.F = d98Var.c(1);
            this.G = d98Var.c(2);
            this.H = d98Var.c(3);
            vn4 vn4Var = this.w.n;
            if (vn4Var != null) {
                wbd wbdVar = this.a;
                kp9 kp9Var = new kp9(this, (byte) 26);
                ua3 ua3Var = this.s;
                ua3Var.getClass();
                th5 th5Var = new th5(wbdVar, this, kp9Var, ua3Var);
                this.y = th5Var;
                Uri uri = (Uri) vn4Var.b;
                String str2 = (String) vn4Var.c;
                kp kpVar = this.f;
                if (str2 != null) {
                    yye.p(th5Var.h.contains(str2));
                    th5Var.l = str2;
                }
                th5Var.k = true;
                th5Var.c(-9223372036854775807L);
                z4b z4bVar = th5Var.a;
                e44 e44Var = new e44(th5Var, (byte) 8);
                z4bVar.d = uri;
                z4bVar.e = e44Var;
                z4bVar.f = kpVar;
                z4bVar.h = new njb(new Handler(xec.z(), null));
                z4bVar.i = new vy6("SteeringManifestTracker");
                z4bVar.j = true;
                z4bVar.b();
            }
            this.I = ((pi5) this.E.get(0)).b();
            this.e.add(new sb3(this));
            a(this.E, true);
            a(this.F, false);
            a(this.G, false);
            a(this.H, false);
            mb6 mb6Var = new mb6(g08Var.a, g08Var.b, j);
            p4b p4bVar = g08Var.d;
            mb6Var.d = p4bVar.c;
            mb6Var.e = p4bVar.d;
            mb6Var.f = j2;
            mb6Var.g = p4bVar.b;
            nb6 nb6Var = new nb6(mb6Var);
            ub3 ub3Var = (ub3) this.d.get(this.I);
            ub3Var.getClass();
            if (z) {
                Uri uri2 = g08Var.d.c;
                HashMap hashMap = ub3Var.b;
                yye.p(hashMap.containsKey(uri2));
                tb3 tb3Var = (tb3) hashMap.get(uri2);
                tb3Var.getClass();
                tb3Var.d((ei5) ji5Var, nb6Var);
            } else {
                ub3Var.e(this.I, false);
            }
            this.c.getClass();
            this.f.p(nb6Var, 4);
        } catch (e08 e) {
            this.x = e;
        }
    }

    public final boolean g(pi5 pi5Var, long j) {
        boolean z;
        ub3 ub3Var = (ub3) this.d.get(pi5Var.b());
        if (ub3Var == null) {
            return false;
        }
        Iterator it = ub3Var.b.values().iterator();
        boolean z2 = true;
        while (it.hasNext()) {
            if (j <= ((tb3) it.next()).r) {
                z = true;
            } else {
                z = false;
            }
            z2 &= z;
        }
        return z2;
    }

    public final boolean h(Uri uri) {
        byte b;
        ub3 ub3Var = (ub3) this.d.get(uri);
        if (ub3Var != null) {
            HashMap hashMap = ub3Var.b;
            yye.p(hashMap.containsKey(uri));
            tb3 tb3Var = (tb3) hashMap.get(uri);
            tb3Var.getClass();
            if (tb3Var.e != null) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long max = Math.max(30000L, xec.i0(tb3Var.e.u));
                ei5 ei5Var = tb3Var.e;
                if (ei5Var.o || (b = ei5Var.d) == 2 || b == 1 || tb3Var.f + max > elapsedRealtime) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void i(Uri uri, boolean z) {
        boolean z2;
        if (!uri.equals(this.I)) {
            HashMap hashMap = this.d;
            ub3 ub3Var = (ub3) hashMap.get(uri);
            boolean z3 = false;
            if (ub3Var != null) {
                z2 = ub3Var.c;
            } else {
                z2 = false;
            }
            if (z2) {
                ei5 ei5Var = this.J;
                if (ei5Var == null || !ei5Var.o) {
                    ub3 ub3Var2 = (ub3) hashMap.get(uri);
                    ub3Var2.getClass();
                    ei5 b = ub3Var2.b(uri);
                    if (b != null && b.o) {
                        z3 = true;
                    }
                    if (!z3 && z) {
                        ub3Var2.d(uri, d(uri));
                        this.K = uri;
                        return;
                    }
                    this.I = uri;
                    if (z3) {
                        this.J = b;
                        this.r.v(b);
                        return;
                    }
                    ub3Var2.d(uri, d(uri));
                }
            }
        }
    }

    public final void j(Uri uri) {
        ub3 ub3Var = (ub3) this.d.get(uri);
        if (ub3Var != null) {
            HashMap hashMap = ub3Var.b;
            yye.p(hashMap.containsKey(uri));
            tb3 tb3Var = (tb3) hashMap.get(uri);
            tb3Var.getClass();
            tb3Var.c.g();
            IOException iOException = tb3Var.w;
            if (iOException != null) {
                throw iOException;
            }
        }
    }
}
