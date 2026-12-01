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
public final class o73 extends ch0 {
    public final HashMap A;
    public or5 B;
    public cf6 C;
    public final Uri D;
    public n83 E;
    public u07 F;
    public a8c G;
    public IOException H;
    public Handler I;
    public f73 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public iw6 R;
    public cw6 S;
    public final boolean i;
    public final l83 j;
    public final ni2 k;
    public final dk7 l;
    public final ws3 m;
    public final rcf n;
    public final sda o;
    public final short p;
    public final int q;
    public final jp r;
    public final r28 s;
    public final vr9 t;
    public final Object u;
    public final SparseArray v;
    public final k73 w;
    public final k73 x;
    public final sed y;
    public final wd6 z;

    static {
        jw6.a("media3.exoplayer.dash");
    }

    public o73(iw6 iw6Var, l83 l83Var, r28 r28Var, ni2 ni2Var, dk7 dk7Var, ws3 ws3Var, rcf rcfVar, long j, long j2) {
        this.R = iw6Var;
        this.S = iw6Var.c;
        Uri uri = iw6Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = l83Var;
        this.s = r28Var;
        this.k = ni2Var;
        this.m = ws3Var;
        this.n = rcfVar;
        this.p = (int) j;
        this.q = (int) j2;
        this.l = dk7Var;
        this.o = new sda((byte) 3);
        this.i = false;
        this.r = b(null);
        this.u = new Object();
        this.B = or5.u(new cf6(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new sed(this);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new vr9(this, (byte) 26);
        this.z = new l25(this);
        this.w = new Runnable(this) {
            public final o73 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                o73 o73Var = this.b;
                switch (b) {
                    case 0:
                        o73Var.D();
                        return;
                    default:
                        try {
                            o73Var.z(false);
                            return;
                        } catch (Exception e) {
                            o73Var.H = new IOException(e);
                            return;
                        }
                }
            }
        };
        this.x = new Runnable(this) {
            public final o73 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                o73 o73Var = this.b;
                switch (b) {
                    case 0:
                        o73Var.D();
                        return;
                    default:
                        try {
                            o73Var.z(false);
                            return;
                        } catch (Exception e) {
                            o73Var.H = new IOException(e);
                            return;
                        }
                }
            }
        };
    }

    public static boolean v(fb8 fb8Var) {
        List list = fb8Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((ea) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(d23 d23Var, r28 r28Var) {
        n83 n83Var = this.E;
        Uri parse = Uri.parse(d23Var.c);
        Map map = Collections.EMPTY_MAP;
        y1f.l(parse, "The uri must be set.");
        this.F.x0(new s28(n83Var, new t83(parse, 1, null, map, 0L, -1L, null, 1), 5, r28Var), new l73(this), 1);
    }

    public final cf6 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        cf6 cf6Var = this.C;
        if (cf6Var != null && !hashMap.containsKey(cf6Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                cf6 cf6Var2 = (cf6) this.B.get(i);
                if (cf6Var2.b.equals(this.C.b)) {
                    this.C = cf6Var2;
                    return cf6Var2;
                }
            }
        }
        cf6 cf6Var3 = (cf6) this.B.get(0);
        cf6Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            cf6 cf6Var4 = (cf6) this.B.get(i2);
            Long l = (Long) hashMap.get(cf6Var4.b);
            if (l == null) {
                this.C = cf6Var4;
                return cf6Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                cf6Var3 = cf6Var4;
            }
        }
        this.C = cf6Var3;
        return cf6Var3;
    }

    public final synchronized void C(cw6 cw6Var) {
        this.S = cw6Var;
    }

    public final void D() {
        cf6 B;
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
        y1f.l(uri, "The uri must be set.");
        s28 s28Var = new s28(this.E, new t83(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        vr9 vr9Var = this.t;
        this.n.getClass();
        this.F.x0(s28Var, vr9Var, 3);
    }

    @Override
    public final boolean a(iw6 iw6Var) {
        dw6 dw6Var = i().b;
        dw6Var.getClass();
        dw6 dw6Var2 = iw6Var.b;
        if (dw6Var2 != null && dw6Var2.a.equals(dw6Var.a) && dw6Var2.e.equals(dw6Var.e) && Objects.equals(dw6Var2.c, dw6Var.c)) {
            return true;
        }
        return false;
    }

    @Override
    public final bx6 c(y27 y27Var, u07 u07Var, long j) {
        int intValue = ((Integer) y27Var.a).intValue() - this.Q;
        jp b = b(y27Var);
        ts3 ts3Var = new ts3(this.d.c, 0, y27Var);
        int i = this.Q + intValue;
        f73 f73Var = this.J;
        a8c a8cVar = this.G;
        long j2 = this.N;
        yk8 yk8Var = this.g;
        yk8Var.getClass();
        j73 j73Var = new j73(i, f73Var, this.o, intValue, this.k, a8cVar, this.m, ts3Var, this.n, b, j2, this.z, u07Var, this.l, this.y, yk8Var);
        this.v.put(i, j73Var);
        return j73Var;
    }

    @Override
    public final synchronized iw6 i() {
        return this.R;
    }

    @Override
    public final void k() {
        this.z.g();
    }

    @Override
    public final void m(a8c a8cVar) {
        this.G = a8cVar;
        Looper myLooper = Looper.myLooper();
        yk8 yk8Var = this.g;
        yk8Var.getClass();
        ws3 ws3Var = this.m;
        ws3Var.w(myLooper, yk8Var);
        ws3Var.a();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new u07("DashMediaSource");
        this.I = mhc.q(null);
        D();
    }

    @Override
    public final void o(bx6 bx6Var) {
        j73 j73Var = (j73) bx6Var;
        wk8 wk8Var = j73Var.y;
        wk8Var.r = true;
        wk8Var.d.removeCallbacksAndMessages(null);
        for (yi2 yi2Var : j73Var.I) {
            yi2Var.C(j73Var);
        }
        j73Var.H = null;
        this.v.remove(j73Var.a);
    }

    @Override
    public final void q() {
        this.K = false;
        this.E = null;
        u07 u07Var = this.F;
        if (u07Var != null) {
            u07Var.g0(null);
            this.F = null;
        }
        C(i().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = or5.u(new cf6(this.D));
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
        sda sdaVar = this.o;
        ((HashMap) sdaVar.a).clear();
        ((HashMap) sdaVar.b).clear();
        ((HashMap) sdaVar.c).clear();
        this.m.release();
    }

    @Override
    public final synchronized void t(iw6 iw6Var) {
        this.R = iw6Var;
        this.S = iw6Var.c;
    }

    public final synchronized cw6 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        u07 u07Var = this.F;
        l73 l73Var = new l73(this);
        synchronized (qnd.b) {
            z = qnd.c;
        }
        if (z) {
            l73Var.a();
            return;
        }
        if (u07Var == null) {
            u07Var = new u07("SntpClient");
        }
        u07Var.x0(new pi5((byte) 26), new ru8(l73Var, (byte) 14), 1);
    }

    public final void x(s28 s28Var, long j, long j2) {
        nd6 nd6Var = new nd6(s28Var.a, s28Var.b, j);
        b7b b7bVar = s28Var.d;
        nd6Var.d = b7bVar.c;
        nd6Var.e = b7bVar.d;
        nd6Var.f = j2;
        nd6Var.g = b7bVar.b;
        od6 od6Var = new od6(nd6Var);
        this.n.getClass();
        this.r.o(od6Var, s28Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        bld.d("DashMediaSource", "Failed to resolve time offset.", iOException);
        this.N = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        z(true);
    }

    public final void z(boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o73.z(boolean):void");
    }
}
