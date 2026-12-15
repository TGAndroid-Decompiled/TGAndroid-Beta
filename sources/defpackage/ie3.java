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
public final class ie3 implements bh6 {
    public static final yc3 N = new yc3((byte) 14);
    public wu5 E;
    public wu5 F;
    public wu5 G;
    public wu5 H;
    public Uri I;
    public mn5 J;
    public Uri K;
    public boolean L;
    public final ui9 a;
    public final un5 b;
    public final ohf c;
    public kq f;
    public s37 h;
    public Handler n;
    public nn5 r;
    public gd3 s;
    public qn5 w;
    public s68 x;
    public bn5 y;
    public final CopyOnWriteArrayList e = new CopyOnWriteArrayList();
    public final HashMap d = new HashMap();
    public long M = -9223372036854775807L;

    public ie3(ui9 ui9Var, ohf ohfVar, un5 un5Var) {
        this.a = ui9Var;
        this.b = un5Var;
        this.c = ohfVar;
    }

    public final void a(List list, boolean z) {
        for (int i = 0; i < list.size(); i++) {
            xn5 xn5Var = (xn5) list.get(i);
            he3 he3Var = new he3(this, xn5Var, z);
            ujc n = iv5.q(xn5Var.b.values()).n();
            while (n.hasNext()) {
                this.d.put((Uri) n.next(), he3Var);
            }
        }
    }

    public final mn5 b(Uri uri, boolean z) {
        HashMap hashMap = this.d;
        he3 he3Var = (he3) hashMap.get(uri);
        if (he3Var == null) {
            return null;
        }
        mn5 b = he3Var.b(uri);
        if (b != null && z) {
            h(uri, false);
            he3 he3Var2 = (he3) hashMap.get(uri);
            he3Var2.getClass();
            HashMap hashMap2 = he3Var2.b;
            a7f.p(hashMap2.containsKey(uri));
            ge3 ge3Var = (ge3) hashMap2.get(uri);
            ge3Var.getClass();
            if (!ge3Var.x) {
                a7f.p(hashMap2.containsKey(uri));
                ge3 ge3Var2 = (ge3) hashMap2.get(uri);
                ge3Var2.getClass();
                ge3Var2.x = true;
                mn5 b2 = he3Var2.b(uri);
                if (b2 != null && !b2.o) {
                    he3Var2.e(uri, true);
                }
            }
        }
        return b;
    }

    public final wu5 c(int i) {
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
        in5 in5Var;
        mn5 mn5Var = this.J;
        if (mn5Var != null && mn5Var.v.e && (in5Var = (in5) mn5Var.t.get(uri)) != null) {
            Uri.Builder buildUpon = uri.buildUpon();
            buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(in5Var.b));
            int i = in5Var.c;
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

    public final boolean f(xn5 xn5Var, long j) {
        boolean z;
        he3 he3Var = (he3) this.d.get(xn5Var.b());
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
            a7f.p(hashMap.containsKey(uri));
            ge3 ge3Var = (ge3) hashMap.get(uri);
            ge3Var.getClass();
            if (ge3Var.e != null) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long max = Math.max(30000L, gmc.i0(ge3Var.e.u));
                mn5 mn5Var = ge3Var.e;
                if (mn5Var.o || (b = mn5Var.d) == 2 || b == 1 || ge3Var.f + max > elapsedRealtime) {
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
                mn5 mn5Var = this.J;
                if (mn5Var == null || !mn5Var.o) {
                    he3 he3Var2 = (he3) hashMap.get(uri);
                    he3Var2.getClass();
                    mn5 b = he3Var2.b(uri);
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
    public final void i(eh6 eh6Var, long j, long j2, boolean z) {
        u68 u68Var = (u68) eh6Var;
        yg6 yg6Var = new yg6(u68Var.a, u68Var.b, j);
        ubb ubbVar = u68Var.d;
        yg6Var.d = ubbVar.c;
        yg6Var.e = ubbVar.d;
        yg6Var.f = j2;
        yg6Var.g = ubbVar.b;
        zg6 zg6Var = new zg6(yg6Var);
        this.c.getClass();
        this.f.o(zg6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void j(Uri uri) {
        he3 he3Var = (he3) this.d.get(uri);
        if (he3Var != null) {
            HashMap hashMap = he3Var.b;
            a7f.p(hashMap.containsKey(uri));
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
    public final void l(eh6 eh6Var, long j, long j2) {
        qn5 qn5Var;
        u68 u68Var = (u68) eh6Var;
        rn5 rn5Var = (rn5) u68Var.f;
        boolean z = rn5Var instanceof mn5;
        if (z) {
            String str = rn5Var.a;
            qn5 qn5Var2 = qn5.o;
            Uri parse = Uri.parse(str);
            es4 es4Var = new es4();
            es4Var.a = "0";
            es4Var.r = qm7.n("application/x-mpegURL");
            List singletonList = Collections.singletonList(new pn5(parse, new fs4(es4Var), null, null, null, null, null, null));
            List list = Collections.EMPTY_LIST;
            qn5Var = new qn5("", list, singletonList, list, list, list, list, null, null, false, Collections.EMPTY_MAP, list, null);
        } else {
            qn5Var = (qn5) rn5Var;
        }
        this.w = qn5Var;
        sf8 sf8Var = new sf8(qn5Var);
        try {
            sf8Var.d();
            this.E = (wu5) sf8Var.f;
            this.F = sf8Var.c(1);
            this.G = sf8Var.c(2);
            this.H = sf8Var.c(3);
            oq4 oq4Var = this.w.n;
            if (oq4Var != null) {
                ui9 ui9Var = this.a;
                rjd rjdVar = new rjd(this);
                gd3 gd3Var = this.s;
                gd3Var.getClass();
                bn5 bn5Var = new bn5(ui9Var, this, rjdVar, gd3Var);
                this.y = bn5Var;
                Uri uri = (Uri) oq4Var.b;
                String str2 = (String) oq4Var.c;
                kq kqVar = this.f;
                if (str2 != null) {
                    a7f.p(bn5Var.h.contains(str2));
                    bn5Var.l = str2;
                }
                bn5Var.k = true;
                bn5Var.c(-9223372036854775807L);
                dcb dcbVar = bn5Var.a;
                pd3 pd3Var = new pd3(bn5Var, (byte) 14);
                dcbVar.d = uri;
                dcbVar.e = pd3Var;
                dcbVar.f = kqVar;
                dcbVar.h = new rqb(new Handler(gmc.z(), null));
                dcbVar.i = new s37("SteeringManifestTracker");
                dcbVar.j = true;
                dcbVar.b();
            }
            this.I = ((xn5) this.E.get(0)).b();
            this.e.add(new fe3(this));
            a(this.E, true);
            a(this.F, false);
            a(this.G, false);
            a(this.H, false);
            yg6 yg6Var = new yg6(u68Var.a, u68Var.b, j);
            ubb ubbVar = u68Var.d;
            yg6Var.d = ubbVar.c;
            yg6Var.e = ubbVar.d;
            yg6Var.f = j2;
            yg6Var.g = ubbVar.b;
            zg6 zg6Var = new zg6(yg6Var);
            he3 he3Var = (he3) this.d.get(this.I);
            he3Var.getClass();
            if (z) {
                Uri uri2 = u68Var.d.c;
                HashMap hashMap = he3Var.b;
                a7f.p(hashMap.containsKey(uri2));
                ge3 ge3Var = (ge3) hashMap.get(uri2);
                ge3Var.getClass();
                ge3Var.d((mn5) rn5Var, zg6Var);
            } else {
                he3Var.e(this.I, false);
            }
            this.c.getClass();
            this.f.p(zg6Var, 4);
        } catch (s68 e) {
            this.x = e;
        }
    }

    @Override
    public final void r(eh6 eh6Var, long j, long j2, int i) {
        u68 u68Var = (u68) eh6Var;
        yg6 yg6Var = new yg6(u68Var.a, u68Var.b, j);
        if (i != 0) {
            ubb ubbVar = u68Var.d;
            yg6Var.d = ubbVar.c;
            yg6Var.e = ubbVar.d;
            yg6Var.f = j2;
            yg6Var.g = ubbVar.b;
        }
        this.f.u(new zg6(yg6Var), u68Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override
    public final ch6 z(eh6 eh6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        long min;
        u68 u68Var = (u68) eh6Var;
        yg6 yg6Var = new yg6(u68Var.a, u68Var.b, j);
        ubb ubbVar = u68Var.d;
        yg6Var.d = ubbVar.c;
        yg6Var.e = ubbVar.d;
        yg6Var.f = j2;
        yg6Var.g = ubbVar.b;
        zg6 zg6Var = new zg6(yg6Var);
        byte b = u68Var.c;
        this.c.getClass();
        Throwable th = iOException;
        while (true) {
            z = true;
            if (th != null) {
                if ((th instanceof s68) || (th instanceof FileNotFoundException) || (th instanceof ro5) || (th instanceof gh6) || ((th instanceof fa3) && ((fa3) th).a == 2008)) {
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
        this.f.s(zg6Var, b, iOException, z);
        if (z) {
            return s37.E;
        }
        return new ch6(0, min);
    }
}
