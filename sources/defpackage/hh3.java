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
public final class hh3 implements tn6 {
    public static final mf3 Q = new mf3((byte) 19);
    public b16 H;
    public b16 I;
    public b16 J;
    public b16 K;
    public Uri L;
    public qt5 M;
    public Uri N;
    public boolean O;
    public final qb5 a;
    public final yt5 b;
    public final sye c;
    public lr f;
    public bb7 h;
    public Handler n;
    public rt5 r;
    public yf3 s;
    public ut5 w;
    public bf8 x;
    public ft5 y;
    public final CopyOnWriteArrayList e = new CopyOnWriteArrayList();
    public final HashMap d = new HashMap();
    public long P = -9223372036854775807L;

    public hh3(qb5 qb5Var, sye syeVar, yt5 yt5Var) {
        this.a = qb5Var;
        this.b = yt5Var;
        this.c = syeVar;
    }

    @Override
    public final void F(wn6 wn6Var, long j, long j2, int i) {
        df8 df8Var = (df8) wn6Var;
        qn6 qn6Var = new qn6(df8Var.a, df8Var.b, j);
        if (i != 0) {
            qlb qlbVar = df8Var.d;
            qn6Var.d = qlbVar.c;
            qn6Var.e = qlbVar.d;
            qn6Var.f = j2;
            qn6Var.g = qlbVar.b;
        }
        this.f.v(new rn6(qn6Var), df8Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override
    public final un6 V(wn6 wn6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        long min;
        df8 df8Var = (df8) wn6Var;
        qn6 qn6Var = new qn6(df8Var.a, df8Var.b, j);
        qlb qlbVar = df8Var.d;
        qn6Var.d = qlbVar.c;
        qn6Var.e = qlbVar.d;
        qn6Var.f = j2;
        qn6Var.g = qlbVar.b;
        rn6 rn6Var = new rn6(qn6Var);
        byte b = df8Var.c;
        this.c.getClass();
        Throwable th = iOException;
        while (true) {
            z = true;
            if (th != null) {
                if ((th instanceof bf8) || (th instanceof FileNotFoundException) || (th instanceof vu5) || (th instanceof yn6) || ((th instanceof pc3) && ((pc3) th).a == 2008)) {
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
        this.f.t(rn6Var, b, iOException, z);
        if (z) {
            return bb7.H;
        }
        return new un6(0, min);
    }

    public final void a(List list, boolean z) {
        for (int i = 0; i < list.size(); i++) {
            bu5 bu5Var = (bu5) list.get(i);
            gh3 gh3Var = new gh3(this, bu5Var, z);
            fvc n = n16.q(bu5Var.b.values()).n();
            while (n.hasNext()) {
                this.d.put((Uri) n.next(), gh3Var);
            }
        }
    }

    public final qt5 b(Uri uri, boolean z) {
        HashMap hashMap = this.d;
        gh3 gh3Var = (gh3) hashMap.get(uri);
        if (gh3Var == null) {
            return null;
        }
        qt5 b = gh3Var.b(uri);
        if (b != null && z) {
            h(uri, false);
            gh3 gh3Var2 = (gh3) hashMap.get(uri);
            gh3Var2.getClass();
            HashMap hashMap2 = gh3Var2.b;
            alf.q(hashMap2.containsKey(uri));
            fh3 fh3Var = (fh3) hashMap2.get(uri);
            fh3Var.getClass();
            if (!fh3Var.x) {
                alf.q(hashMap2.containsKey(uri));
                fh3 fh3Var2 = (fh3) hashMap2.get(uri);
                fh3Var2.getClass();
                fh3Var2.x = true;
                qt5 b2 = gh3Var2.b(uri);
                if (b2 != null && !b2.o) {
                    gh3Var2.e(uri, true);
                }
            }
        }
        return b;
    }

    public final b16 c(int i) {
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
        mt5 mt5Var;
        qt5 qt5Var = this.M;
        if (qt5Var != null && qt5Var.v.e && (mt5Var = (mt5) qt5Var.t.get(uri)) != null) {
            Uri.Builder buildUpon = uri.buildUpon();
            buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(mt5Var.b));
            int i = mt5Var.c;
            if (i != -1) {
                buildUpon.appendQueryParameter("_HLS_part", String.valueOf(i));
            }
            return buildUpon.build();
        }
        return uri;
    }

    public final boolean e(long j, Uri uri) {
        gh3 gh3Var = (gh3) this.d.get(uri);
        if (gh3Var != null) {
            return gh3Var.c(j, uri);
        }
        return false;
    }

    public final boolean f(bu5 bu5Var, long j) {
        boolean z;
        gh3 gh3Var = (gh3) this.d.get(bu5Var.b());
        if (gh3Var == null) {
            return false;
        }
        Iterator it = gh3Var.b.values().iterator();
        boolean z2 = true;
        while (it.hasNext()) {
            if (j <= ((fh3) it.next()).r) {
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
        gh3 gh3Var = (gh3) this.d.get(uri);
        if (gh3Var != null) {
            HashMap hashMap = gh3Var.b;
            alf.q(hashMap.containsKey(uri));
            fh3 fh3Var = (fh3) hashMap.get(uri);
            fh3Var.getClass();
            if (fh3Var.e != null) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long max = Math.max(30000L, ayc.n0(fh3Var.e.u));
                qt5 qt5Var = fh3Var.e;
                if (qt5Var.o || (b = qt5Var.d) == 2 || b == 1 || fh3Var.f + max > elapsedRealtime) {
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
            gh3 gh3Var = (gh3) hashMap.get(uri);
            boolean z3 = false;
            if (gh3Var != null) {
                z2 = gh3Var.c;
            } else {
                z2 = false;
            }
            if (z2) {
                qt5 qt5Var = this.M;
                if (qt5Var == null || !qt5Var.o) {
                    gh3 gh3Var2 = (gh3) hashMap.get(uri);
                    gh3Var2.getClass();
                    qt5 b = gh3Var2.b(uri);
                    if (b != null && b.o) {
                        z3 = true;
                    }
                    if (!z3 && z) {
                        gh3Var2.d(uri, d(uri));
                        this.N = uri;
                        return;
                    }
                    this.L = uri;
                    if (z3) {
                        this.M = b;
                        this.r.v(b);
                        return;
                    }
                    gh3Var2.d(uri, d(uri));
                }
            }
        }
    }

    public final void i(Uri uri) {
        gh3 gh3Var = (gh3) this.d.get(uri);
        if (gh3Var != null) {
            HashMap hashMap = gh3Var.b;
            alf.q(hashMap.containsKey(uri));
            fh3 fh3Var = (fh3) hashMap.get(uri);
            fh3Var.getClass();
            fh3Var.c.g();
            IOException iOException = fh3Var.w;
            if (iOException != null) {
                throw iOException;
            }
        }
    }

    @Override
    public final void l(wn6 wn6Var, long j, long j2, boolean z) {
        df8 df8Var = (df8) wn6Var;
        qn6 qn6Var = new qn6(df8Var.a, df8Var.b, j);
        qlb qlbVar = df8Var.d;
        qn6Var.d = qlbVar.c;
        qn6Var.e = qlbVar.d;
        qn6Var.f = j2;
        qn6Var.g = qlbVar.b;
        rn6 rn6Var = new rn6(qn6Var);
        this.c.getClass();
        this.f.p(rn6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override
    public final void u(wn6 wn6Var, long j, long j2) {
        ut5 ut5Var;
        df8 df8Var = (df8) wn6Var;
        vt5 vt5Var = (vt5) df8Var.f;
        boolean z = vt5Var instanceof qt5;
        if (z) {
            String str = vt5Var.a;
            ut5 ut5Var2 = ut5.o;
            Uri parse = Uri.parse(str);
            hx4 hx4Var = new hx4();
            hx4Var.a = "0";
            hx4Var.r = zt7.n("application/x-mpegURL");
            List singletonList = Collections.singletonList(new tt5(parse, new ix4(hx4Var), null, null, null, null, null, null));
            List list = Collections.EMPTY_LIST;
            ut5Var = new ut5("", list, singletonList, list, list, list, list, null, null, false, Collections.EMPTY_MAP, list, null);
        } else {
            ut5Var = (ut5) vt5Var;
        }
        this.w = ut5Var;
        ao8 ao8Var = new ao8(ut5Var);
        try {
            ao8Var.d();
            this.H = (b16) ao8Var.f;
            this.I = ao8Var.c(1);
            this.J = ao8Var.c(2);
            this.K = ao8Var.c(3);
            aj4 aj4Var = this.w.n;
            if (aj4Var != null) {
                qb5 qb5Var = this.a;
                ew6 ew6Var = new ew6(this);
                yf3 yf3Var = this.s;
                yf3Var.getClass();
                ft5 ft5Var = new ft5(qb5Var, this, ew6Var, yf3Var);
                this.y = ft5Var;
                Uri uri = (Uri) aj4Var.b;
                String str2 = (String) aj4Var.c;
                lr lrVar = this.f;
                if (str2 != null) {
                    alf.q(ft5Var.h.contains(str2));
                    ft5Var.l = str2;
                }
                ft5Var.k = true;
                ft5Var.c(-9223372036854775807L);
                a36 a36Var = ft5Var.a;
                up4 up4Var = new up4(ft5Var, (byte) 9);
                a36Var.e = uri;
                a36Var.f = up4Var;
                a36Var.g = lrVar;
                a36Var.i = new h1c(new Handler(ayc.B(), null));
                a36Var.j = new bb7("SteeringManifestTracker");
                a36Var.a = true;
                a36Var.b();
            }
            this.L = ((bu5) this.H.get(0)).b();
            this.e.add(new eh3(this));
            a(this.H, true);
            a(this.I, false);
            a(this.J, false);
            a(this.K, false);
            qn6 qn6Var = new qn6(df8Var.a, df8Var.b, j);
            qlb qlbVar = df8Var.d;
            qn6Var.d = qlbVar.c;
            qn6Var.e = qlbVar.d;
            qn6Var.f = j2;
            qn6Var.g = qlbVar.b;
            rn6 rn6Var = new rn6(qn6Var);
            gh3 gh3Var = (gh3) this.d.get(this.L);
            gh3Var.getClass();
            if (z) {
                Uri uri2 = df8Var.d.c;
                HashMap hashMap = gh3Var.b;
                alf.q(hashMap.containsKey(uri2));
                fh3 fh3Var = (fh3) hashMap.get(uri2);
                fh3Var.getClass();
                fh3Var.d((qt5) vt5Var, rn6Var);
            } else {
                gh3Var.e(this.L, false);
            }
            this.c.getClass();
            this.f.q(rn6Var, 4);
        } catch (bf8 e) {
            this.x = e;
        }
    }
}
