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
public final class j83 extends ri0 {
    public final HashMap A;
    public fv5 B;
    public nj6 C;
    public final Uri D;
    public i93 E;
    public d57 F;
    public b1f G;
    public IOException H;
    public Handler I;
    public a83 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public u07 R;
    public o07 S;
    public final boolean i;
    public final g93 j;
    public final c57 k;
    public final lo7 l;
    public final fv3 m;
    public final d8i n;
    public final zia o;
    public final short p;
    public final int q;
    public final wq r;
    public final v88 s;
    public final kq6 t;
    public final Object u;
    public final SparseArray v;
    public final f83 w;
    public final f83 x;
    public final j75 y;
    public final qh6 z;

    static {
        v07.a("media3.exoplayer.dash");
    }

    public j83(u07 u07Var, g93 g93Var, v88 v88Var, c57 c57Var, lo7 lo7Var, fv3 fv3Var, d8i d8iVar, long j, long j2) {
        this.R = u07Var;
        this.S = u07Var.c;
        Uri uri = u07Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = g93Var;
        this.s = v88Var;
        this.k = c57Var;
        this.m = fv3Var;
        this.n = d8iVar;
        this.p = (int) j;
        this.q = (int) j2;
        this.l = lo7Var;
        this.o = new zia((byte) 3);
        this.i = false;
        this.r = b(null);
        this.u = new Object();
        this.B = fv5.u(new nj6(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new j75(this, (byte) 28);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new kq6(this, (byte) 27);
        this.z = new oag(this);
        this.w = new Runnable(this) {
            public final j83 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                j83 j83Var = this.b;
                switch (b) {
                    case 0:
                        j83Var.D();
                        return;
                    default:
                        try {
                            j83Var.z(false);
                            return;
                        } catch (Exception e) {
                            j83Var.H = new IOException(e);
                            return;
                        }
                }
            }
        };
        this.x = new Runnable(this) {
            public final j83 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                j83 j83Var = this.b;
                switch (b) {
                    case 0:
                        j83Var.D();
                        return;
                    default:
                        try {
                            j83Var.z(false);
                            return;
                        } catch (Exception e) {
                            j83Var.H = new IOException(e);
                            return;
                        }
                }
            }
        };
    }

    public static boolean v(ah8 ah8Var) {
        List list = ah8Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((ga) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(i5 i5Var, v88 v88Var) {
        i93 i93Var = this.E;
        Uri parse = Uri.parse(i5Var.c);
        Map map = Collections.EMPTY_MAP;
        wyh.l(parse, "The uri must be set.");
        this.F.q0(new w88(i93Var, new o93(parse, 1, null, map, 0L, -1L, null, 1), 5, v88Var), new g83(this), 1);
    }

    public final nj6 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        nj6 nj6Var = this.C;
        if (nj6Var != null && !hashMap.containsKey(nj6Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                nj6 nj6Var2 = (nj6) this.B.get(i);
                if (nj6Var2.b.equals(this.C.b)) {
                    this.C = nj6Var2;
                    return nj6Var2;
                }
            }
        }
        nj6 nj6Var3 = (nj6) this.B.get(0);
        nj6Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            nj6 nj6Var4 = (nj6) this.B.get(i2);
            Long l = (Long) hashMap.get(nj6Var4.b);
            if (l == null) {
                this.C = nj6Var4;
                return nj6Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                nj6Var3 = nj6Var4;
            }
        }
        this.C = nj6Var3;
        return nj6Var3;
    }

    public final synchronized void C(o07 o07Var) {
        this.S = o07Var;
    }

    public final void D() {
        nj6 B;
        this.I.removeCallbacks(this.w);
        if (this.F.Q()) {
            return;
        }
        if (this.F.T()) {
            this.K = true;
            return;
        }
        synchronized (this.u) {
            B = B();
        }
        Uri uri = B.a;
        this.K = false;
        Map map = Collections.EMPTY_MAP;
        wyh.l(uri, "The uri must be set.");
        w88 w88Var = new w88(this.E, new o93(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        kq6 kq6Var = this.t;
        this.n.getClass();
        this.F.q0(w88Var, kq6Var, 3);
    }

    @Override
    public final boolean a(u07 u07Var) {
        p07 p07Var = i().b;
        p07Var.getClass();
        p07 p07Var2 = u07Var.b;
        if (p07Var2 != null && p07Var2.a.equals(p07Var.a) && p07Var2.e.equals(p07Var.e) && Objects.equals(p07Var2.c, p07Var.c)) {
            return true;
        }
        return false;
    }

    @Override
    public final m17 c(h77 h77Var, cl2 cl2Var, long j) {
        int intValue = ((Integer) h77Var.a).intValue() - this.Q;
        wq b = b(h77Var);
        cv3 cv3Var = new cv3(this.d.c, 0, h77Var);
        int i = this.Q + intValue;
        a83 a83Var = this.J;
        b1f b1fVar = this.G;
        long j2 = this.N;
        mq8 mq8Var = this.g;
        mq8Var.getClass();
        e83 e83Var = new e83(i, a83Var, this.o, intValue, this.k, b1fVar, this.m, cv3Var, this.n, b, j2, this.z, cl2Var, this.l, this.y, mq8Var);
        this.v.put(i, e83Var);
        return e83Var;
    }

    @Override
    public final synchronized u07 i() {
        return this.R;
    }

    @Override
    public final void k() {
        this.z.e();
    }

    @Override
    public final void m(b1f b1fVar) {
        this.G = b1fVar;
        Looper myLooper = Looper.myLooper();
        mq8 mq8Var = this.g;
        mq8Var.getClass();
        fv3 fv3Var = this.m;
        fv3Var.o(myLooper, mq8Var);
        fv3Var.a();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new d57("DashMediaSource");
        this.I = lbf.r(null);
        D();
    }

    @Override
    public final void o(m17 m17Var) {
        e83 e83Var = (e83) m17Var;
        kq8 kq8Var = e83Var.y;
        kq8Var.r = true;
        kq8Var.d.removeCallbacksAndMessages(null);
        for (rj2 rj2Var : e83Var.L) {
            rj2Var.D(e83Var);
        }
        e83Var.K = null;
        this.v.remove(e83Var.a);
    }

    @Override
    public final void q() {
        this.K = false;
        this.E = null;
        d57 d57Var = this.F;
        if (d57Var != null) {
            d57Var.Y(null);
            this.F = null;
        }
        C(i().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = fv5.u(new nj6(this.D));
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
        zia ziaVar = this.o;
        ((HashMap) ziaVar.b).clear();
        ((HashMap) ziaVar.c).clear();
        ((HashMap) ziaVar.d).clear();
        this.m.release();
    }

    @Override
    public final synchronized void t(u07 u07Var) {
        this.R = u07Var;
        this.S = u07Var.c;
    }

    public final synchronized o07 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        d57 d57Var;
        d57 d57Var2 = this.F;
        g83 g83Var = new g83(this);
        synchronized (jjg.b) {
            z = jjg.c;
            d57Var = d57Var2;
        }
        if (z) {
            g83Var.a();
            return;
        }
        if (d57Var2 == null) {
            d57Var = new d57("SntpClient");
        }
        d57Var.q0(new Object(), new h39(g83Var, (byte) 15), 1);
    }

    public final void x(w88 w88Var, long j, long j2) {
        hh6 hh6Var = new hh6(w88Var.a, w88Var.b, j);
        vbb vbbVar = w88Var.d;
        hh6Var.d = vbbVar.c;
        hh6Var.e = vbbVar.d;
        hh6Var.f = j2;
        hh6Var.g = vbbVar.b;
        ih6 ih6Var = new ih6(hh6Var);
        this.n.getClass();
        this.r.o(ih6Var, w88Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        tgg.e("DashMediaSource", "Failed to resolve time offset.", iOException);
        this.N = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        z(true);
    }

    public final void z(boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j83.z(boolean):void");
    }
}
