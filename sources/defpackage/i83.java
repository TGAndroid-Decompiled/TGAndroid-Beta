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
public final class i83 extends ri0 {
    public final HashMap A;
    public dv5 B;
    public si6 C;
    public final Uri D;
    public h93 E;
    public w37 F;
    public yxe G;
    public IOException H;
    public Handler I;
    public z73 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public nz6 R;
    public hz6 S;
    public final boolean i;
    public final f93 j;
    public final v37 k;
    public final gn7 l;
    public final ev3 m;
    public final k4i n;
    public final fha o;
    public final short p;
    public final int q;
    public final wq r;
    public final d78 s;
    public final pp6 t;
    public final Object u;
    public final SparseArray v;
    public final e83 w;
    public final e83 x;
    public final i75 y;
    public final mh6 z;

    static {
        oz6.a("media3.exoplayer.dash");
    }

    public i83(nz6 nz6Var, f93 f93Var, d78 d78Var, v37 v37Var, gn7 gn7Var, ev3 ev3Var, k4i k4iVar, long j, long j2) {
        this.R = nz6Var;
        this.S = nz6Var.c;
        Uri uri = nz6Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = f93Var;
        this.s = d78Var;
        this.k = v37Var;
        this.m = ev3Var;
        this.n = k4iVar;
        this.p = (int) j;
        this.q = (int) j2;
        this.l = gn7Var;
        this.o = new fha((byte) 3);
        this.i = false;
        this.r = b(null);
        this.u = new Object();
        this.B = dv5.u(new si6(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new i75(this, (byte) 28);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new pp6(this, (byte) 27);
        this.z = new u6g(this);
        this.w = new Runnable(this) {
            public final i83 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                i83 i83Var = this.b;
                switch (b) {
                    case 0:
                        i83Var.D();
                        return;
                    default:
                        try {
                            i83Var.z(false);
                            return;
                        } catch (Exception e) {
                            i83Var.H = new IOException(e);
                            return;
                        }
                }
            }
        };
        this.x = new Runnable(this) {
            public final i83 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                i83 i83Var = this.b;
                switch (b) {
                    case 0:
                        i83Var.D();
                        return;
                    default:
                        try {
                            i83Var.z(false);
                            return;
                        } catch (Exception e) {
                            i83Var.H = new IOException(e);
                            return;
                        }
                }
            }
        };
    }

    public static boolean v(if8 if8Var) {
        List list = if8Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((ga) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(i5 i5Var, d78 d78Var) {
        h93 h93Var = this.E;
        Uri parse = Uri.parse(i5Var.c);
        Map map = Collections.EMPTY_MAP;
        evh.l(parse, "The uri must be set.");
        this.F.q0(new e78(h93Var, new n93(parse, 1, null, map, 0L, -1L, null, 1), 5, d78Var), new f83(this), 1);
    }

    public final si6 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        si6 si6Var = this.C;
        if (si6Var != null && !hashMap.containsKey(si6Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                si6 si6Var2 = (si6) this.B.get(i);
                if (si6Var2.b.equals(this.C.b)) {
                    this.C = si6Var2;
                    return si6Var2;
                }
            }
        }
        si6 si6Var3 = (si6) this.B.get(0);
        si6Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            si6 si6Var4 = (si6) this.B.get(i2);
            Long l = (Long) hashMap.get(si6Var4.b);
            if (l == null) {
                this.C = si6Var4;
                return si6Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                si6Var3 = si6Var4;
            }
        }
        this.C = si6Var3;
        return si6Var3;
    }

    public final synchronized void C(hz6 hz6Var) {
        this.S = hz6Var;
    }

    public final void D() {
        si6 B;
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
        evh.l(uri, "The uri must be set.");
        e78 e78Var = new e78(this.E, new n93(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        pp6 pp6Var = this.t;
        this.n.getClass();
        this.F.q0(e78Var, pp6Var, 3);
    }

    @Override
    public final boolean a(nz6 nz6Var) {
        iz6 iz6Var = i().b;
        iz6Var.getClass();
        iz6 iz6Var2 = nz6Var.b;
        if (iz6Var2 != null && iz6Var2.a.equals(iz6Var.a) && iz6Var2.e.equals(iz6Var.e) && Objects.equals(iz6Var2.c, iz6Var.c)) {
            return true;
        }
        return false;
    }

    @Override
    public final f07 c(a67 a67Var, bl2 bl2Var, long j) {
        int intValue = ((Integer) a67Var.a).intValue() - this.Q;
        wq b = b(a67Var);
        bv3 bv3Var = new bv3(this.d.c, 0, a67Var);
        int i = this.Q + intValue;
        z73 z73Var = this.J;
        yxe yxeVar = this.G;
        long j2 = this.N;
        uo8 uo8Var = this.g;
        uo8Var.getClass();
        d83 d83Var = new d83(i, z73Var, this.o, intValue, this.k, yxeVar, this.m, bv3Var, this.n, b, j2, this.z, bl2Var, this.l, this.y, uo8Var);
        this.v.put(i, d83Var);
        return d83Var;
    }

    @Override
    public final synchronized nz6 i() {
        return this.R;
    }

    @Override
    public final void k() {
        this.z.e();
    }

    @Override
    public final void m(yxe yxeVar) {
        this.G = yxeVar;
        Looper myLooper = Looper.myLooper();
        uo8 uo8Var = this.g;
        uo8Var.getClass();
        ev3 ev3Var = this.m;
        ev3Var.o(myLooper, uo8Var);
        ev3Var.a();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new w37("DashMediaSource");
        this.I = t7f.r(null);
        D();
    }

    @Override
    public final void o(f07 f07Var) {
        d83 d83Var = (d83) f07Var;
        so8 so8Var = d83Var.y;
        so8Var.r = true;
        so8Var.d.removeCallbacksAndMessages(null);
        for (qj2 qj2Var : d83Var.L) {
            qj2Var.D(d83Var);
        }
        d83Var.K = null;
        this.v.remove(d83Var.a);
    }

    @Override
    public final void q() {
        this.K = false;
        this.E = null;
        w37 w37Var = this.F;
        if (w37Var != null) {
            w37Var.Y(null);
            this.F = null;
        }
        C(i().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = dv5.u(new si6(this.D));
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
        fha fhaVar = this.o;
        ((HashMap) fhaVar.b).clear();
        ((HashMap) fhaVar.c).clear();
        ((HashMap) fhaVar.d).clear();
        this.m.release();
    }

    @Override
    public final synchronized void t(nz6 nz6Var) {
        this.R = nz6Var;
        this.S = nz6Var.c;
    }

    public final synchronized hz6 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        w37 w37Var;
        w37 w37Var2 = this.F;
        f83 f83Var = new f83(this);
        synchronized (qfg.b) {
            z = qfg.c;
            w37Var = w37Var2;
        }
        if (z) {
            f83Var.a();
            return;
        }
        if (w37Var2 == null) {
            w37Var = new w37("SntpClient");
        }
        w37Var.q0(new Object(), new q19(f83Var, (byte) 15), 1);
    }

    public final void x(e78 e78Var, long j, long j2) {
        dh6 dh6Var = new dh6(e78Var.a, e78Var.b, j);
        cab cabVar = e78Var.d;
        dh6Var.d = cabVar.c;
        dh6Var.e = cabVar.d;
        dh6Var.f = j2;
        dh6Var.g = cabVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        this.n.getClass();
        this.r.o(eh6Var, e78Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        cdg.e("DashMediaSource", "Failed to resolve time offset.", iOException);
        this.N = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        z(true);
    }

    public final void z(boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i83.z(boolean):void");
    }
}
