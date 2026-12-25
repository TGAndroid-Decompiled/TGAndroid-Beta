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
public final class fh3 implements qn6 {
    public static final kf3 Q = new kf3((byte) 19);
    public x06 H;
    public x06 I;
    public x06 J;
    public x06 K;
    public Uri L;
    public mt5 M;
    public Uri N;
    public boolean O;
    public final ob5 a;
    public final ut5 b;
    public final jxe c;
    public lr f;
    public ma7 h;
    public Handler n;
    public nt5 r;
    public wf3 s;
    public qt5 w;
    public be8 x;
    public bt5 y;
    public final CopyOnWriteArrayList e = new CopyOnWriteArrayList();
    public final HashMap d = new HashMap();
    public long P = -9223372036854775807L;

    public fh3(ob5 ob5Var, jxe jxeVar, ut5 ut5Var) {
        this.a = ob5Var;
        this.b = ut5Var;
        this.c = jxeVar;
    }

    @Override
    public final void F(tn6 tn6Var, long j, long j2, int i) {
        de8 de8Var = (de8) tn6Var;
        nn6 nn6Var = new nn6(de8Var.a, de8Var.b, j);
        if (i != 0) {
            rkb rkbVar = de8Var.d;
            nn6Var.d = rkbVar.c;
            nn6Var.e = rkbVar.d;
            nn6Var.f = j2;
            nn6Var.g = rkbVar.b;
        }
        this.f.v(new on6(nn6Var), de8Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override
    public final rn6 V(tn6 tn6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        long min;
        de8 de8Var = (de8) tn6Var;
        nn6 nn6Var = new nn6(de8Var.a, de8Var.b, j);
        rkb rkbVar = de8Var.d;
        nn6Var.d = rkbVar.c;
        nn6Var.e = rkbVar.d;
        nn6Var.f = j2;
        nn6Var.g = rkbVar.b;
        on6 on6Var = new on6(nn6Var);
        byte b = de8Var.c;
        this.c.getClass();
        Throwable th = iOException;
        while (true) {
            z = true;
            if (th != null) {
                if ((th instanceof be8) || (th instanceof FileNotFoundException) || (th instanceof ru5) || (th instanceof vn6) || ((th instanceof nc3) && ((nc3) th).a == 2008)) {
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
        this.f.t(on6Var, b, iOException, z);
        if (z) {
            return ma7.H;
        }
        return new rn6(0, min);
    }

    public final void a(List list, boolean z) {
        for (int i = 0; i < list.size(); i++) {
            xt5 xt5Var = (xt5) list.get(i);
            eh3 eh3Var = new eh3(this, xt5Var, z);
            wtc n = j16.q(xt5Var.b.values()).n();
            while (n.hasNext()) {
                this.d.put((Uri) n.next(), eh3Var);
            }
        }
    }

    public final mt5 b(Uri uri, boolean z) {
        HashMap hashMap = this.d;
        eh3 eh3Var = (eh3) hashMap.get(uri);
        if (eh3Var == null) {
            return null;
        }
        mt5 b = eh3Var.b(uri);
        if (b != null && z) {
            h(uri, false);
            eh3 eh3Var2 = (eh3) hashMap.get(uri);
            eh3Var2.getClass();
            HashMap hashMap2 = eh3Var2.b;
            tjf.q(hashMap2.containsKey(uri));
            dh3 dh3Var = (dh3) hashMap2.get(uri);
            dh3Var.getClass();
            if (!dh3Var.x) {
                tjf.q(hashMap2.containsKey(uri));
                dh3 dh3Var2 = (dh3) hashMap2.get(uri);
                dh3Var2.getClass();
                dh3Var2.x = true;
                mt5 b2 = eh3Var2.b(uri);
                if (b2 != null && !b2.o) {
                    eh3Var2.e(uri, true);
                }
            }
        }
        return b;
    }

    public final x06 c(int i) {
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
        it5 it5Var;
        mt5 mt5Var = this.M;
        if (mt5Var != null && mt5Var.v.e && (it5Var = (it5) mt5Var.t.get(uri)) != null) {
            Uri.Builder buildUpon = uri.buildUpon();
            buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(it5Var.b));
            int i = it5Var.c;
            if (i != -1) {
                buildUpon.appendQueryParameter("_HLS_part", String.valueOf(i));
            }
            return buildUpon.build();
        }
        return uri;
    }

    public final boolean e(long j, Uri uri) {
        eh3 eh3Var = (eh3) this.d.get(uri);
        if (eh3Var != null) {
            return eh3Var.c(j, uri);
        }
        return false;
    }

    public final boolean f(xt5 xt5Var, long j) {
        boolean z;
        eh3 eh3Var = (eh3) this.d.get(xt5Var.b());
        if (eh3Var == null) {
            return false;
        }
        Iterator it = eh3Var.b.values().iterator();
        boolean z2 = true;
        while (it.hasNext()) {
            if (j <= ((dh3) it.next()).r) {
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
        eh3 eh3Var = (eh3) this.d.get(uri);
        if (eh3Var != null) {
            HashMap hashMap = eh3Var.b;
            tjf.q(hashMap.containsKey(uri));
            dh3 dh3Var = (dh3) hashMap.get(uri);
            dh3Var.getClass();
            if (dh3Var.e != null) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long max = Math.max(30000L, swc.n0(dh3Var.e.u));
                mt5 mt5Var = dh3Var.e;
                if (mt5Var.o || (b = mt5Var.d) == 2 || b == 1 || dh3Var.f + max > elapsedRealtime) {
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
            eh3 eh3Var = (eh3) hashMap.get(uri);
            boolean z3 = false;
            if (eh3Var != null) {
                z2 = eh3Var.c;
            } else {
                z2 = false;
            }
            if (z2) {
                mt5 mt5Var = this.M;
                if (mt5Var == null || !mt5Var.o) {
                    eh3 eh3Var2 = (eh3) hashMap.get(uri);
                    eh3Var2.getClass();
                    mt5 b = eh3Var2.b(uri);
                    if (b != null && b.o) {
                        z3 = true;
                    }
                    if (!z3 && z) {
                        eh3Var2.d(uri, d(uri));
                        this.N = uri;
                        return;
                    }
                    this.L = uri;
                    if (z3) {
                        this.M = b;
                        this.r.v(b);
                        return;
                    }
                    eh3Var2.d(uri, d(uri));
                }
            }
        }
    }

    public final void i(Uri uri) {
        eh3 eh3Var = (eh3) this.d.get(uri);
        if (eh3Var != null) {
            HashMap hashMap = eh3Var.b;
            tjf.q(hashMap.containsKey(uri));
            dh3 dh3Var = (dh3) hashMap.get(uri);
            dh3Var.getClass();
            dh3Var.c.g();
            IOException iOException = dh3Var.w;
            if (iOException != null) {
                throw iOException;
            }
        }
    }

    @Override
    public final void l(tn6 tn6Var, long j, long j2, boolean z) {
        de8 de8Var = (de8) tn6Var;
        nn6 nn6Var = new nn6(de8Var.a, de8Var.b, j);
        rkb rkbVar = de8Var.d;
        nn6Var.d = rkbVar.c;
        nn6Var.e = rkbVar.d;
        nn6Var.f = j2;
        nn6Var.g = rkbVar.b;
        on6 on6Var = new on6(nn6Var);
        this.c.getClass();
        this.f.p(on6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override
    public final void u(tn6 tn6Var, long j, long j2) {
        qt5 qt5Var;
        de8 de8Var = (de8) tn6Var;
        rt5 rt5Var = (rt5) de8Var.f;
        boolean z = rt5Var instanceof mt5;
        if (z) {
            String str = rt5Var.a;
            qt5 qt5Var2 = qt5.o;
            Uri parse = Uri.parse(str);
            fx4 fx4Var = new fx4();
            fx4Var.a = "0";
            fx4Var.r = lt7.n("application/x-mpegURL");
            List singletonList = Collections.singletonList(new pt5(parse, new gx4(fx4Var), null, null, null, null, null, null));
            List list = Collections.EMPTY_LIST;
            qt5Var = new qt5("", list, singletonList, list, list, list, list, null, null, false, Collections.EMPTY_MAP, list, null);
        } else {
            qt5Var = (qt5) rt5Var;
        }
        this.w = qt5Var;
        an8 an8Var = new an8(qt5Var);
        try {
            an8Var.d();
            this.H = (x06) an8Var.f;
            this.I = an8Var.c(1);
            this.J = an8Var.c(2);
            this.K = an8Var.c(3);
            yi4 yi4Var = this.w.n;
            if (yi4Var != null) {
                ob5 ob5Var = this.a;
                bw6 bw6Var = new bw6(this);
                wf3 wf3Var = this.s;
                wf3Var.getClass();
                bt5 bt5Var = new bt5(ob5Var, this, bw6Var, wf3Var);
                this.y = bt5Var;
                Uri uri = (Uri) yi4Var.b;
                String str2 = (String) yi4Var.c;
                lr lrVar = this.f;
                if (str2 != null) {
                    tjf.q(bt5Var.h.contains(str2));
                    bt5Var.l = str2;
                }
                bt5Var.k = true;
                bt5Var.c(-9223372036854775807L);
                w26 w26Var = bt5Var.a;
                sp4 sp4Var = new sp4(bt5Var, (byte) 9);
                w26Var.e = uri;
                w26Var.f = sp4Var;
                w26Var.g = lrVar;
                w26Var.i = new a0c(new Handler(swc.B(), null));
                w26Var.j = new ma7("SteeringManifestTracker");
                w26Var.a = true;
                w26Var.b();
            }
            this.L = ((xt5) this.H.get(0)).b();
            this.e.add(new ch3(this));
            a(this.H, true);
            a(this.I, false);
            a(this.J, false);
            a(this.K, false);
            nn6 nn6Var = new nn6(de8Var.a, de8Var.b, j);
            rkb rkbVar = de8Var.d;
            nn6Var.d = rkbVar.c;
            nn6Var.e = rkbVar.d;
            nn6Var.f = j2;
            nn6Var.g = rkbVar.b;
            on6 on6Var = new on6(nn6Var);
            eh3 eh3Var = (eh3) this.d.get(this.L);
            eh3Var.getClass();
            if (z) {
                Uri uri2 = de8Var.d.c;
                HashMap hashMap = eh3Var.b;
                tjf.q(hashMap.containsKey(uri2));
                dh3 dh3Var = (dh3) hashMap.get(uri2);
                dh3Var.getClass();
                dh3Var.d((mt5) rt5Var, on6Var);
            } else {
                eh3Var.e(this.L, false);
            }
            this.c.getClass();
            this.f.q(on6Var, 4);
        } catch (be8 e) {
            this.x = e;
        }
    }
}
