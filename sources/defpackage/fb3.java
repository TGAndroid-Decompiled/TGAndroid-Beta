package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import j$.util.Objects;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
public final class fb3 extends kj0 {
    public final HashMap A;
    public t06 B;
    public yo6 C;
    public final Uri D;
    public ec3 E;
    public ta7 F;
    public w6e G;
    public IOException H;
    public Handler I;
    public wa3 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public l67 R;
    public f67 S;
    public final boolean i;
    public final cc3 j;
    public final sl2 k;
    public final zn2 l;
    public final fy3 m;
    public final yhg n;
    public final ira o;
    public final short p;
    public final int q;
    public final jr r;
    public final xe8 s;
    public final mgf t;
    public final Object u;
    public final SparseArray v;
    public final bb3 w;
    public final bb3 x;
    public final xv6 y;
    public final sn6 z;

    static {
        m67.a("media3.exoplayer.dash");
    }

    public fb3(l67 l67Var, cc3 cc3Var, xe8 xe8Var, sl2 sl2Var, zn2 zn2Var, fy3 fy3Var, yhg yhgVar, long j, long j2) {
        this.R = l67Var;
        this.S = l67Var.c;
        Uri uri = l67Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = cc3Var;
        this.s = xe8Var;
        this.k = sl2Var;
        this.m = fy3Var;
        this.n = yhgVar;
        this.p = (int) j;
        this.q = (int) j2;
        this.l = zn2Var;
        this.o = new ira((byte) 3);
        this.i = false;
        this.r = b(null);
        this.u = new Object();
        this.B = t06.u(new yo6(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new xv6(this);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new mgf(this, (byte) 26);
        this.z = new g4a(this, (byte) 27);
        this.w = new Runnable(this) {
            public final fb3 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                fb3 fb3Var = this.b;
                switch (b) {
                    case 0:
                        fb3Var.D();
                        return;
                    default:
                        try {
                            fb3Var.z(false);
                            return;
                        } catch (Exception e) {
                            fb3Var.H = new IOException(e);
                            return;
                        }
                }
            }
        };
        this.x = new Runnable(this) {
            public final fb3 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                fb3 fb3Var = this.b;
                switch (b) {
                    case 0:
                        fb3Var.D();
                        return;
                    default:
                        try {
                            fb3Var.z(false);
                            return;
                        } catch (Exception e) {
                            fb3Var.H = new IOException(e);
                            return;
                        }
                }
            }
        };
    }

    public static boolean v(mn8 mn8Var) {
        List list = mn8Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((ia) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(r53 r53Var, xe8 xe8Var) {
        ec3 ec3Var = this.E;
        Uri parse = Uri.parse(r53Var.c);
        Map map = Collections.EMPTY_MAP;
        i4h.l(parse, "The uri must be set.");
        this.F.B0(new ye8(ec3Var, new kc3(parse, 1, null, map, 0L, -1L, null, 1), 5, xe8Var), new cb3(this), 1);
    }

    public final yo6 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        yo6 yo6Var = this.C;
        if (yo6Var != null && !hashMap.containsKey(yo6Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                yo6 yo6Var2 = (yo6) this.B.get(i);
                if (yo6Var2.b.equals(this.C.b)) {
                    this.C = yo6Var2;
                    return yo6Var2;
                }
            }
        }
        yo6 yo6Var3 = (yo6) this.B.get(0);
        yo6Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            yo6 yo6Var4 = (yo6) this.B.get(i2);
            Long l = (Long) hashMap.get(yo6Var4.b);
            if (l == null) {
                this.C = yo6Var4;
                return yo6Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                yo6Var3 = yo6Var4;
            }
        }
        this.C = yo6Var3;
        return yo6Var3;
    }

    public final synchronized void C(f67 f67Var) {
        this.S = f67Var;
    }

    public final void D() {
        yo6 B;
        this.I.removeCallbacks(this.w);
        if (this.F.X()) {
            return;
        }
        if (this.F.b0()) {
            this.K = true;
            return;
        }
        synchronized (this.u) {
            B = B();
        }
        Uri uri = B.a;
        this.K = false;
        Map map = Collections.EMPTY_MAP;
        i4h.l(uri, "The uri must be set.");
        ye8 ye8Var = new ye8(this.E, new kc3(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        mgf mgfVar = this.t;
        this.n.getClass();
        this.F.B0(ye8Var, mgfVar, 3);
    }

    @Override
    public final boolean a(l67 l67Var) {
        g67 g67Var = i().b;
        g67Var.getClass();
        g67 g67Var2 = l67Var.b;
        if (g67Var2 != null && g67Var2.a.equals(g67Var.a) && g67Var2.e.equals(g67Var.e) && Objects.equals(g67Var2.c, g67Var.c)) {
            return true;
        }
        return false;
    }

    @Override
    public final c77 c(xc7 xc7Var, t63 t63Var, long j) {
        int intValue = ((Integer) xc7Var.a).intValue() - this.Q;
        jr b = b(xc7Var);
        cy3 cy3Var = new cy3(this.d.c, 0, xc7Var);
        int i = this.Q + intValue;
        wa3 wa3Var = this.J;
        w6e w6eVar = this.G;
        long j2 = this.N;
        ex8 ex8Var = this.g;
        ex8Var.getClass();
        ab3 ab3Var = new ab3(i, wa3Var, this.o, intValue, this.k, w6eVar, this.m, cy3Var, this.n, b, j2, this.z, t63Var, this.l, this.y, ex8Var);
        this.v.put(i, ab3Var);
        return ab3Var;
    }

    @Override
    public final synchronized l67 i() {
        return this.R;
    }

    @Override
    public final void k() {
        this.z.b();
    }

    @Override
    public final void m(w6e w6eVar) {
        this.G = w6eVar;
        Looper myLooper = Looper.myLooper();
        ex8 ex8Var = this.g;
        ex8Var.getClass();
        fy3 fy3Var = this.m;
        fy3Var.N(myLooper, ex8Var);
        fy3Var.d();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new ta7("DashMediaSource");
        this.I = ghe.r(null);
        D();
    }

    @Override
    public final void o(c77 c77Var) {
        ab3 ab3Var = (ab3) c77Var;
        cx8 cx8Var = ab3Var.y;
        cx8Var.r = true;
        cx8Var.d.removeCallbacksAndMessages(null);
        for (em2 em2Var : ab3Var.L) {
            em2Var.D(ab3Var);
        }
        ab3Var.K = null;
        this.v.remove(ab3Var.a);
    }

    @Override
    public final void q() {
        this.K = false;
        this.E = null;
        ta7 ta7Var = this.F;
        if (ta7Var != null) {
            ta7Var.i0(null);
            this.F = null;
        }
        C(i().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = t06.u(new yo6(this.D));
            this.A.clear();
            this.C = null;
        }
        this.H = null;
        Handler handler = this.I;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.I = null;
        }
        this.N = -9223372036854775807L;
        this.O = 0;
        this.P = -9223372036854775807L;
        this.v.clear();
        ira iraVar = this.o;
        ((HashMap) iraVar.b).clear();
        ((HashMap) iraVar.c).clear();
        ((HashMap) iraVar.d).clear();
        this.m.release();
    }

    @Override
    public final synchronized void t(l67 l67Var) {
        this.R = l67Var;
        this.S = l67Var.c;
    }

    public final synchronized f67 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        ta7 ta7Var = this.F;
        cb3 cb3Var = new cb3(this);
        synchronized (jpf.b) {
            z = jpf.c;
        }
        if (z) {
            cb3Var.a();
            return;
        }
        if (ta7Var == null) {
            ta7Var = new ta7("SntpClient");
        }
        ta7Var.B0(new zn2((byte) 27), new qs8(cb3Var, (byte) 16), 1);
    }

    public final void x(ye8 ye8Var, long j, long j2) {
        jn6 jn6Var = new jn6(ye8Var.a, ye8Var.b, j);
        jlb jlbVar = ye8Var.d;
        jn6Var.d = jlbVar.c;
        jn6Var.e = jlbVar.d;
        jn6Var.f = j2;
        jn6Var.g = jlbVar.b;
        kn6 kn6Var = new kn6(jn6Var);
        this.n.getClass();
        this.r.p(kn6Var, ye8Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        rmf.e("DashMediaSource", "Failed to resolve time offset.", iOException);
        this.N = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        z(true);
    }

    public final void z(boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fb3.z(boolean):void");
    }
}
