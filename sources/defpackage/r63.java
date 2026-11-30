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
public final class r63 extends rg0 {
    public final HashMap A;
    public op5 B;
    public ad6 C;
    public final Uri D;
    public q73 E;
    public vy6 F;
    public m5c G;
    public IOException H;
    public Handler I;
    public i63 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public ju6 R;
    public du6 S;
    public final boolean i;
    public final o73 j;
    public final uy6 k;
    public final zh7 l;
    public final zr3 m;
    public final w9f n;
    public final hba o;
    public final short p;
    public final int q;
    public final kp r;
    public final f08 s;
    public final wj6 t;
    public final Object u;
    public final SparseArray v;
    public final n63 w;
    public final n63 x;
    public final t05 y;
    public final vb6 z;

    static {
        ku6.a("media3.exoplayer.dash");
    }

    public r63(ju6 ju6Var, o73 o73Var, f08 f08Var, uy6 uy6Var, zh7 zh7Var, zr3 zr3Var, w9f w9fVar, long j, long j2) {
        this.R = ju6Var;
        this.S = ju6Var.c;
        Uri uri = ju6Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = o73Var;
        this.s = f08Var;
        this.k = uy6Var;
        this.m = zr3Var;
        this.n = w9fVar;
        this.p = (int) j;
        this.q = (int) j2;
        this.l = zh7Var;
        this.o = new hba((byte) 3);
        this.i = false;
        this.r = b(null);
        this.u = new Object();
        this.B = op5.u(new ad6(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new t05(this);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new wj6(this, (byte) 23);
        this.z = new wbd(this, (byte) 25);
        this.w = new Runnable(this) {
            public final r63 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                r63 r63Var = this.b;
                switch (b) {
                    case 0:
                        r63Var.D();
                        return;
                    default:
                        try {
                            r63Var.z(false);
                            return;
                        } catch (Exception e) {
                            r63Var.H = new IOException(e);
                            return;
                        }
                }
            }
        };
        this.x = new Runnable(this) {
            public final r63 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                r63 r63Var = this.b;
                switch (b) {
                    case 0:
                        r63Var.D();
                        return;
                    default:
                        try {
                            r63Var.z(false);
                            return;
                        } catch (Exception e) {
                            r63Var.H = new IOException(e);
                            return;
                        }
                }
            }
        };
    }

    public static boolean v(t88 t88Var) {
        List list = t88Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((ea) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(j5 j5Var, f08 f08Var) {
        q73 q73Var = this.E;
        Uri parse = Uri.parse(j5Var.c);
        Map map = Collections.EMPTY_MAP;
        yye.l(parse, "The uri must be set.");
        this.F.w0(new g08(q73Var, new w73(parse, 1, null, map, 0L, -1L, null, 1), 5, f08Var), new o63(this), 1);
    }

    public final ad6 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        ad6 ad6Var = this.C;
        if (ad6Var != null && !hashMap.containsKey(ad6Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                ad6 ad6Var2 = (ad6) this.B.get(i);
                if (ad6Var2.b.equals(this.C.b)) {
                    this.C = ad6Var2;
                    return ad6Var2;
                }
            }
        }
        ad6 ad6Var3 = (ad6) this.B.get(0);
        ad6Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            ad6 ad6Var4 = (ad6) this.B.get(i2);
            Long l = (Long) hashMap.get(ad6Var4.b);
            if (l == null) {
                this.C = ad6Var4;
                return ad6Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                ad6Var3 = ad6Var4;
            }
        }
        this.C = ad6Var3;
        return ad6Var3;
    }

    public final synchronized void C(du6 du6Var) {
        this.S = du6Var;
    }

    public final void D() {
        ad6 B;
        this.I.removeCallbacks(this.w);
        if (this.F.U()) {
            return;
        }
        if (this.F.Z()) {
            this.K = true;
            return;
        }
        synchronized (this.u) {
            B = B();
        }
        Uri uri = B.a;
        this.K = false;
        Map map = Collections.EMPTY_MAP;
        yye.l(uri, "The uri must be set.");
        g08 g08Var = new g08(this.E, new w73(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        wj6 wj6Var = this.t;
        this.n.getClass();
        this.F.w0(g08Var, wj6Var, 3);
    }

    @Override
    public final boolean a(ju6 ju6Var) {
        eu6 eu6Var = i().b;
        eu6Var.getClass();
        eu6 eu6Var2 = ju6Var.b;
        if (eu6Var2 != null && eu6Var2.a.equals(eu6Var.a) && eu6Var2.e.equals(eu6Var.e) && Objects.equals(eu6Var2.c, eu6Var.c)) {
            return true;
        }
        return false;
    }

    @Override
    public final bv6 c(z07 z07Var, vy6 vy6Var, long j) {
        int intValue = ((Integer) z07Var.a).intValue() - this.Q;
        kp b = b(z07Var);
        wr3 wr3Var = new wr3(this.d.c, 0, z07Var);
        int i = this.Q + intValue;
        i63 i63Var = this.J;
        m5c m5cVar = this.G;
        long j2 = this.N;
        ki8 ki8Var = this.g;
        ki8Var.getClass();
        m63 m63Var = new m63(i, i63Var, this.o, intValue, this.k, m5cVar, this.m, wr3Var, this.n, b, j2, this.z, vy6Var, this.l, this.y, ki8Var);
        this.v.put(i, m63Var);
        return m63Var;
    }

    @Override
    public final synchronized ju6 i() {
        return this.R;
    }

    @Override
    public final void k() {
        this.z.g();
    }

    @Override
    public final void m(m5c m5cVar) {
        this.G = m5cVar;
        Looper myLooper = Looper.myLooper();
        ki8 ki8Var = this.g;
        ki8Var.getClass();
        zr3 zr3Var = this.m;
        zr3Var.w(myLooper, ki8Var);
        zr3Var.a();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new vy6("DashMediaSource");
        this.I = xec.q(null);
        D();
    }

    @Override
    public final void o(bv6 bv6Var) {
        m63 m63Var = (m63) bv6Var;
        ii8 ii8Var = m63Var.y;
        ii8Var.r = true;
        ii8Var.d.removeCallbacksAndMessages(null);
        for (ei2 ei2Var : m63Var.I) {
            ei2Var.C(m63Var);
        }
        m63Var.H = null;
        this.v.remove(m63Var.a);
    }

    @Override
    public final void q() {
        this.K = false;
        this.E = null;
        vy6 vy6Var = this.F;
        if (vy6Var != null) {
            vy6Var.g0(null);
            this.F = null;
        }
        C(i().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = op5.u(new ad6(this.D));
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
        hba hbaVar = this.o;
        ((HashMap) hbaVar.a).clear();
        ((HashMap) hbaVar.b).clear();
        ((HashMap) hbaVar.c).clear();
        this.m.release();
    }

    @Override
    public final synchronized void t(ju6 ju6Var) {
        this.R = ju6Var;
        this.S = ju6Var.c;
    }

    public final synchronized du6 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        vy6 vy6Var = this.F;
        o63 o63Var = new o63(this);
        synchronized (okd.b) {
            z = okd.c;
        }
        if (z) {
            o63Var.a();
            return;
        }
        if (vy6Var == null) {
            vy6Var = new vy6("SntpClient");
        }
        vy6Var.w0(new og5((byte) 26), new t29(o63Var, (byte) 11), 1);
    }

    public final void x(g08 g08Var, long j, long j2) {
        mb6 mb6Var = new mb6(g08Var.a, g08Var.b, j);
        p4b p4bVar = g08Var.d;
        mb6Var.d = p4bVar.c;
        mb6Var.e = p4bVar.d;
        mb6Var.f = j2;
        mb6Var.g = p4bVar.b;
        nb6 nb6Var = new nb6(mb6Var);
        this.n.getClass();
        this.r.o(nb6Var, g08Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        bid.d("DashMediaSource", "Failed to resolve time offset.", iOException);
        this.N = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        z(true);
    }

    public final void z(boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r63.z(boolean):void");
    }
}
