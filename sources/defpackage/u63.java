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
public final class u63 extends li0 {
    public final HashMap A;
    public vr5 B;
    public zf6 C;
    public final Uri D;
    public t73 E;
    public f17 F;
    public l9f G;
    public IOException H;
    public Handler I;
    public l63 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public ww6 R;
    public rw6 S;
    public final boolean i;
    public final r73 j;
    public final uh2 k;
    public final fk7 l;
    public final pt3 m;
    public final rfi n;
    public final sca o;
    public final short p;
    public final int q;
    public final yq r;
    public final l48 s;
    public final jt2 t;
    public final Object u;
    public final SparseArray v;
    public final q63 w;
    public final q63 x;
    public final tq9 y;
    public final ce6 z;

    static {
        xw6.a("media3.exoplayer.dash");
    }

    public u63(ww6 ww6Var, r73 r73Var, l48 l48Var, uh2 uh2Var, fk7 fk7Var, pt3 pt3Var, rfi rfiVar, long j, long j2) {
        this.R = ww6Var;
        this.S = ww6Var.c;
        Uri uri = ww6Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = r73Var;
        this.s = l48Var;
        this.k = uh2Var;
        this.m = pt3Var;
        this.n = rfiVar;
        this.p = (int) j;
        this.q = (int) j2;
        this.l = fk7Var;
        this.o = new sca((byte) 3);
        this.i = false;
        this.r = b(null);
        this.u = new Object();
        this.B = vr5.u(new zf6(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new tq9(this, (byte) 27);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new jt2(this, (byte) 29);
        this.z = new tm6(this, (byte) 24);
        this.w = new Runnable(this) {
            public final u63 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                u63 u63Var = this.b;
                switch (b) {
                    case 0:
                        u63Var.D();
                        return;
                    default:
                        try {
                            u63Var.z(false);
                            return;
                        } catch (Exception e) {
                            u63Var.H = new IOException(e);
                            return;
                        }
                }
            }
        };
        this.x = new Runnable(this) {
            public final u63 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                u63 u63Var = this.b;
                switch (b) {
                    case 0:
                        u63Var.D();
                        return;
                    default:
                        try {
                            u63Var.z(false);
                            return;
                        } catch (Exception e) {
                            u63Var.H = new IOException(e);
                            return;
                        }
                }
            }
        };
    }

    public static boolean v(ec8 ec8Var) {
        List list = ec8Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((ia) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(i13 i13Var, l48 l48Var) {
        t73 t73Var = this.E;
        Uri parse = Uri.parse(i13Var.c);
        Map map = Collections.EMPTY_MAP;
        a7i.l(parse, "The uri must be set.");
        this.F.w0(new m48(t73Var, new z73(parse, 1, null, map, 0L, -1L, null, 1), 5, l48Var), new r63(this), 1);
    }

    public final zf6 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        zf6 zf6Var = this.C;
        if (zf6Var != null && !hashMap.containsKey(zf6Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                zf6 zf6Var2 = (zf6) this.B.get(i);
                if (zf6Var2.b.equals(this.C.b)) {
                    this.C = zf6Var2;
                    return zf6Var2;
                }
            }
        }
        zf6 zf6Var3 = (zf6) this.B.get(0);
        zf6Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            zf6 zf6Var4 = (zf6) this.B.get(i2);
            Long l = (Long) hashMap.get(zf6Var4.b);
            if (l == null) {
                this.C = zf6Var4;
                return zf6Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                zf6Var3 = zf6Var4;
            }
        }
        this.C = zf6Var3;
        return zf6Var3;
    }

    public final synchronized void C(rw6 rw6Var) {
        this.S = rw6Var;
    }

    public final void D() {
        zf6 B;
        this.I.removeCallbacks(this.w);
        if (this.F.O()) {
            return;
        }
        if (this.F.R()) {
            this.K = true;
            return;
        }
        synchronized (this.u) {
            B = B();
        }
        Uri uri = B.a;
        this.K = false;
        Map map = Collections.EMPTY_MAP;
        a7i.l(uri, "The uri must be set.");
        m48 m48Var = new m48(this.E, new z73(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        jt2 jt2Var = this.t;
        this.n.getClass();
        this.F.w0(m48Var, jt2Var, 3);
    }

    @Override
    public final boolean a(ww6 ww6Var) {
        sw6 sw6Var = i().b;
        sw6Var.getClass();
        sw6 sw6Var2 = ww6Var.b;
        if (sw6Var2 != null && sw6Var2.a.equals(sw6Var.a) && sw6Var2.e.equals(sw6Var.e) && Objects.equals(sw6Var2.c, sw6Var.c)) {
            return true;
        }
        return false;
    }

    @Override
    public final px6 c(k37 k37Var, oh2 oh2Var, long j) {
        int intValue = ((Integer) k37Var.a).intValue() - this.Q;
        yq b = b(k37Var);
        mt3 mt3Var = new mt3(this.d.c, 0, k37Var);
        int i = this.Q + intValue;
        l63 l63Var = this.J;
        l9f l9fVar = this.G;
        long j2 = this.N;
        sl8 sl8Var = this.g;
        sl8Var.getClass();
        p63 p63Var = new p63(i, l63Var, this.o, intValue, this.k, l9fVar, this.m, mt3Var, this.n, b, j2, this.z, oh2Var, this.l, this.y, sl8Var);
        this.v.put(i, p63Var);
        return p63Var;
    }

    @Override
    public final synchronized ww6 i() {
        return this.R;
    }

    @Override
    public final void k() {
        this.z.c();
    }

    @Override
    public final void m(l9f l9fVar) {
        this.G = l9fVar;
        Looper myLooper = Looper.myLooper();
        sl8 sl8Var = this.g;
        sl8Var.getClass();
        pt3 pt3Var = this.m;
        pt3Var.r(myLooper, sl8Var);
        pt3Var.a();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new f17("DashMediaSource");
        this.I = pjf.r(null);
        D();
    }

    @Override
    public final void o(px6 px6Var) {
        p63 p63Var = (p63) px6Var;
        ql8 ql8Var = p63Var.y;
        ql8Var.r = true;
        ql8Var.d.removeCallbacksAndMessages(null);
        for (fi2 fi2Var : p63Var.L) {
            fi2Var.E(p63Var);
        }
        p63Var.K = null;
        this.v.remove(p63Var.a);
    }

    @Override
    public final void q() {
        this.K = false;
        this.E = null;
        f17 f17Var = this.F;
        if (f17Var != null) {
            f17Var.f0(null);
            this.F = null;
        }
        C(i().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = vr5.u(new zf6(this.D));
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
        sca scaVar = this.o;
        ((HashMap) scaVar.b).clear();
        ((HashMap) scaVar.c).clear();
        ((HashMap) scaVar.d).clear();
        this.m.release();
    }

    @Override
    public final synchronized void t(ww6 ww6Var) {
        this.R = ww6Var;
        this.S = ww6Var.c;
    }

    public final synchronized rw6 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        f17 f17Var;
        f17 f17Var2 = this.F;
        r63 r63Var = new r63(this);
        synchronized (brg.b) {
            z = brg.c;
            f17Var = f17Var2;
        }
        if (z) {
            r63Var.a();
            return;
        }
        if (f17Var2 == null) {
            f17Var = new f17("SntpClient");
        }
        f17Var.w0(new Object(), new je8(r63Var, (byte) 20), 1);
    }

    public final void x(m48 m48Var, long j, long j2) {
        td6 td6Var = new td6(m48Var.a, m48Var.b, j);
        w4b w4bVar = m48Var.d;
        td6Var.d = w4bVar.c;
        td6Var.e = w4bVar.d;
        td6Var.f = j2;
        td6Var.g = w4bVar.b;
        ud6 ud6Var = new ud6(td6Var);
        this.n.getClass();
        this.r.q(ud6Var, m48Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        log.e("DashMediaSource", "Failed to resolve time offset.", iOException);
        this.N = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        z(true);
    }

    public final void z(boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u63.z(boolean):void");
    }
}
