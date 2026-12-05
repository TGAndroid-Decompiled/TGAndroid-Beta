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
public final class h83 extends qh0 {
    public final HashMap A;
    public rs5 B;
    public ig6 C;
    public final Uri D;
    public g93 E;
    public z17 F;
    public hac G;
    public IOException H;
    public Handler I;
    public y73 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public nx6 R;
    public hx6 S;
    public final boolean i;
    public final e93 j;
    public final aj2 k;
    public final il7 l;
    public final st3 m;
    public final fff n;
    public final ofa o;
    public final short p;
    public final int q;
    public final xp r;
    public final p48 s;
    public final qt9 t;
    public final Object u;
    public final SparseArray v;
    public final d83 w;
    public final d83 x;
    public final ghd y;
    public final cf6 z;

    static {
        ox6.a("media3.exoplayer.dash");
    }

    public h83(nx6 nx6Var, e93 e93Var, p48 p48Var, aj2 aj2Var, il7 il7Var, st3 st3Var, fff fffVar, long j, long j2) {
        this.R = nx6Var;
        this.S = nx6Var.c;
        Uri uri = nx6Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = e93Var;
        this.s = p48Var;
        this.k = aj2Var;
        this.m = st3Var;
        this.n = fffVar;
        this.p = (int) j;
        this.q = (int) j2;
        this.l = il7Var;
        this.o = new ofa((byte) 3);
        this.i = false;
        this.r = b(null);
        this.u = new Object();
        this.B = rs5.u(new ig6(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new ghd(this);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new qt9(this, (byte) 26);
        this.z = new p35(this);
        this.w = new Runnable(this) {
            public final h83 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                h83 h83Var = this.b;
                switch (b) {
                    case 0:
                        h83Var.D();
                        return;
                    default:
                        try {
                            h83Var.z(false);
                            return;
                        } catch (Exception e) {
                            h83Var.H = new IOException(e);
                            return;
                        }
                }
            }
        };
        this.x = new Runnable(this) {
            public final h83 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                h83 h83Var = this.b;
                switch (b) {
                    case 0:
                        h83Var.D();
                        return;
                    default:
                        try {
                            h83Var.z(false);
                            return;
                        } catch (Exception e) {
                            h83Var.H = new IOException(e);
                            return;
                        }
                }
            }
        };
    }

    public static boolean v(dd8 dd8Var) {
        List list = dd8Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((fa) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(w23 w23Var, p48 p48Var) {
        g93 g93Var = this.E;
        Uri parse = Uri.parse(w23Var.c);
        Map map = Collections.EMPTY_MAP;
        q4f.l(parse, "The uri must be set.");
        this.F.y0(new q48(g93Var, new m93(parse, 1, null, map, 0L, -1L, null, 1), 5, p48Var), new e83(this), 1);
    }

    public final ig6 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        ig6 ig6Var = this.C;
        if (ig6Var != null && !hashMap.containsKey(ig6Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                ig6 ig6Var2 = (ig6) this.B.get(i);
                if (ig6Var2.b.equals(this.C.b)) {
                    this.C = ig6Var2;
                    return ig6Var2;
                }
            }
        }
        ig6 ig6Var3 = (ig6) this.B.get(0);
        ig6Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            ig6 ig6Var4 = (ig6) this.B.get(i2);
            Long l = (Long) hashMap.get(ig6Var4.b);
            if (l == null) {
                this.C = ig6Var4;
                return ig6Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                ig6Var3 = ig6Var4;
            }
        }
        this.C = ig6Var3;
        return ig6Var3;
    }

    public final synchronized void C(hx6 hx6Var) {
        this.S = hx6Var;
    }

    public final void D() {
        ig6 B;
        this.I.removeCallbacks(this.w);
        if (this.F.V()) {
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
        q4f.l(uri, "The uri must be set.");
        q48 q48Var = new q48(this.E, new m93(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        qt9 qt9Var = this.t;
        this.n.getClass();
        this.F.y0(q48Var, qt9Var, 3);
    }

    @Override
    public final boolean a(nx6 nx6Var) {
        ix6 ix6Var = i().b;
        ix6Var.getClass();
        ix6 ix6Var2 = nx6Var.b;
        if (ix6Var2 != null && ix6Var2.a.equals(ix6Var.a) && ix6Var2.e.equals(ix6Var.e) && Objects.equals(ix6Var2.c, ix6Var.c)) {
            return true;
        }
        return false;
    }

    @Override
    public final gy6 c(d47 d47Var, z17 z17Var, long j) {
        int intValue = ((Integer) d47Var.a).intValue() - this.Q;
        xp b = b(d47Var);
        pt3 pt3Var = new pt3(this.d.c, 0, d47Var);
        int i = this.Q + intValue;
        y73 y73Var = this.J;
        hac hacVar = this.G;
        long j2 = this.N;
        vm8 vm8Var = this.g;
        vm8Var.getClass();
        c83 c83Var = new c83(i, y73Var, this.o, intValue, this.k, hacVar, this.m, pt3Var, this.n, b, j2, this.z, z17Var, this.l, this.y, vm8Var);
        this.v.put(i, c83Var);
        return c83Var;
    }

    @Override
    public final synchronized nx6 i() {
        return this.R;
    }

    @Override
    public final void k() {
        this.z.g();
    }

    @Override
    public final void m(hac hacVar) {
        this.G = hacVar;
        Looper myLooper = Looper.myLooper();
        vm8 vm8Var = this.g;
        vm8Var.getClass();
        st3 st3Var = this.m;
        st3Var.s(myLooper, vm8Var);
        st3Var.a();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new z17("DashMediaSource");
        this.I = wjc.q(null);
        D();
    }

    @Override
    public final void o(gy6 gy6Var) {
        c83 c83Var = (c83) gy6Var;
        tm8 tm8Var = c83Var.y;
        tm8Var.r = true;
        tm8Var.d.removeCallbacksAndMessages(null);
        for (lj2 lj2Var : c83Var.I) {
            lj2Var.C(c83Var);
        }
        c83Var.H = null;
        this.v.remove(c83Var.a);
    }

    @Override
    public final void q() {
        this.K = false;
        this.E = null;
        z17 z17Var = this.F;
        if (z17Var != null) {
            z17Var.h0(null);
            this.F = null;
        }
        C(i().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = rs5.u(new ig6(this.D));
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
        ofa ofaVar = this.o;
        ((HashMap) ofaVar.a).clear();
        ((HashMap) ofaVar.b).clear();
        ((HashMap) ofaVar.c).clear();
        this.m.release();
    }

    @Override
    public final synchronized void t(nx6 nx6Var) {
        this.R = nx6Var;
        this.S = nx6Var.c;
    }

    public final synchronized hx6 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        z17 z17Var = this.F;
        e83 e83Var = new e83(this);
        synchronized (fqd.b) {
            z = fqd.c;
        }
        if (z) {
            e83Var.a();
            return;
        }
        if (z17Var == null) {
            z17Var = new z17("SntpClient");
        }
        z17Var.y0(new tj5((byte) 26), new ct8(e83Var, (byte) 15), 1);
    }

    public final void x(q48 q48Var, long j, long j2) {
        te6 te6Var = new te6(q48Var.a, q48Var.b, j);
        h9b h9bVar = q48Var.d;
        te6Var.d = h9bVar.c;
        te6Var.e = h9bVar.d;
        te6Var.f = j2;
        te6Var.g = h9bVar.b;
        ue6 ue6Var = new ue6(te6Var);
        this.n.getClass();
        this.r.p(ue6Var, q48Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        qnd.d("DashMediaSource", "Failed to resolve time offset.", iOException);
        this.N = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        z(true);
    }

    public final void z(boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h83.z(boolean):void");
    }
}
