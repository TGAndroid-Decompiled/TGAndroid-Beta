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
public final class p83 extends bi0 {
    public final HashMap A;
    public bu5 B;
    public rh6 C;
    public final Uri D;
    public o93 E;
    public x27 F;
    public bbc G;
    public IOException H;
    public Handler I;
    public g83 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public my6 R;
    public gy6 S;
    public final boolean i;
    public final m93 j;
    public final jj2 k;
    public final hm7 l;
    public final yt3 m;
    public final wff n;
    public final mga o;
    public final short p;
    public final int q;
    public final jq r;
    public final s58 s;
    public final ou9 t;
    public final Object u;
    public final SparseArray v;
    public final l83 w;
    public final l83 x;
    public final xhd y;
    public final lg6 z;

    static {
        ny6.a("media3.exoplayer.dash");
    }

    public p83(my6 my6Var, m93 m93Var, s58 s58Var, jj2 jj2Var, hm7 hm7Var, yt3 yt3Var, wff wffVar, long j, long j2) {
        this.R = my6Var;
        this.S = my6Var.c;
        Uri uri = my6Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = m93Var;
        this.s = s58Var;
        this.k = jj2Var;
        this.m = yt3Var;
        this.n = wffVar;
        this.p = (int) j;
        this.q = (int) j2;
        this.l = hm7Var;
        this.o = new mga((byte) 3);
        this.i = false;
        this.r = b(null);
        this.u = new Object();
        this.B = bu5.u(new rh6(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new xhd(this);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new ou9(this, (byte) 28);
        this.z = new a55(this);
        this.w = new Runnable(this) {
            public final p83 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                p83 p83Var = this.b;
                switch (b) {
                    case 0:
                        p83Var.D();
                        return;
                    default:
                        try {
                            p83Var.z(false);
                            return;
                        } catch (Exception e) {
                            p83Var.H = new IOException(e);
                            return;
                        }
                }
            }
        };
        this.x = new Runnable(this) {
            public final p83 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                p83 p83Var = this.b;
                switch (b) {
                    case 0:
                        p83Var.D();
                        return;
                    default:
                        try {
                            p83Var.z(false);
                            return;
                        } catch (Exception e) {
                            p83Var.H = new IOException(e);
                            return;
                        }
                }
            }
        };
    }

    public static boolean v(ge8 ge8Var) {
        List list = ge8Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((ha) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(j5 j5Var, s58 s58Var) {
        o93 o93Var = this.E;
        Uri parse = Uri.parse(j5Var.c);
        Map map = Collections.EMPTY_MAP;
        g5f.l(parse, "The uri must be set.");
        this.F.v0(new t58(o93Var, new u93(parse, 1, null, map, 0L, -1L, null, 1), 5, s58Var), new m83(this), 1);
    }

    public final rh6 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        rh6 rh6Var = this.C;
        if (rh6Var != null && !hashMap.containsKey(rh6Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                rh6 rh6Var2 = (rh6) this.B.get(i);
                if (rh6Var2.b.equals(this.C.b)) {
                    this.C = rh6Var2;
                    return rh6Var2;
                }
            }
        }
        rh6 rh6Var3 = (rh6) this.B.get(0);
        rh6Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            rh6 rh6Var4 = (rh6) this.B.get(i2);
            Long l = (Long) hashMap.get(rh6Var4.b);
            if (l == null) {
                this.C = rh6Var4;
                return rh6Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                rh6Var3 = rh6Var4;
            }
        }
        this.C = rh6Var3;
        return rh6Var3;
    }

    public final synchronized void C(gy6 gy6Var) {
        this.S = gy6Var;
    }

    public final void D() {
        rh6 B;
        this.I.removeCallbacks(this.w);
        if (this.F.U()) {
            return;
        }
        if (this.F.Y()) {
            this.K = true;
            return;
        }
        synchronized (this.u) {
            B = B();
        }
        Uri uri = B.a;
        this.K = false;
        Map map = Collections.EMPTY_MAP;
        g5f.l(uri, "The uri must be set.");
        t58 t58Var = new t58(this.E, new u93(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        ou9 ou9Var = this.t;
        this.n.getClass();
        this.F.v0(t58Var, ou9Var, 3);
    }

    @Override
    public final boolean a(my6 my6Var) {
        hy6 hy6Var = i().b;
        hy6Var.getClass();
        hy6 hy6Var2 = my6Var.b;
        if (hy6Var2 != null && hy6Var2.a.equals(hy6Var.a) && hy6Var2.e.equals(hy6Var.e) && Objects.equals(hy6Var2.c, hy6Var.c)) {
            return true;
        }
        return false;
    }

    @Override
    public final ez6 c(b57 b57Var, x27 x27Var, long j) {
        int intValue = ((Integer) b57Var.a).intValue() - this.Q;
        jq b = b(b57Var);
        vt3 vt3Var = new vt3(this.d.c, 0, b57Var);
        int i = this.Q + intValue;
        g83 g83Var = this.J;
        bbc bbcVar = this.G;
        long j2 = this.N;
        zn8 zn8Var = this.g;
        zn8Var.getClass();
        k83 k83Var = new k83(i, g83Var, this.o, intValue, this.k, bbcVar, this.m, vt3Var, this.n, b, j2, this.z, x27Var, this.l, this.y, zn8Var);
        this.v.put(i, k83Var);
        return k83Var;
    }

    @Override
    public final synchronized my6 i() {
        return this.R;
    }

    @Override
    public final void k() {
        this.z.f();
    }

    @Override
    public final void m(bbc bbcVar) {
        this.G = bbcVar;
        Looper myLooper = Looper.myLooper();
        zn8 zn8Var = this.g;
        zn8Var.getClass();
        yt3 yt3Var = this.m;
        yt3Var.h(myLooper, zn8Var);
        yt3Var.a();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new x27("DashMediaSource");
        this.I = nkc.q(null);
        D();
    }

    @Override
    public final void o(ez6 ez6Var) {
        k83 k83Var = (k83) ez6Var;
        xn8 xn8Var = k83Var.y;
        xn8Var.r = true;
        xn8Var.d.removeCallbacksAndMessages(null);
        for (uj2 uj2Var : k83Var.I) {
            uj2Var.C(k83Var);
        }
        k83Var.H = null;
        this.v.remove(k83Var.a);
    }

    @Override
    public final void q() {
        this.K = false;
        this.E = null;
        x27 x27Var = this.F;
        if (x27Var != null) {
            x27Var.e0(null);
            this.F = null;
        }
        C(i().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = bu5.u(new rh6(this.D));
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
        mga mgaVar = this.o;
        ((HashMap) mgaVar.b).clear();
        ((HashMap) mgaVar.c).clear();
        ((HashMap) mgaVar.d).clear();
        this.m.release();
    }

    @Override
    public final synchronized void t(my6 my6Var) {
        this.R = my6Var;
        this.S = my6Var.c;
    }

    public final synchronized gy6 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        x27 x27Var = this.F;
        m83 m83Var = new m83(this);
        synchronized (vqd.b) {
            z = vqd.c;
        }
        if (z) {
            m83Var.a();
            return;
        }
        if (x27Var == null) {
            x27Var = new x27("SntpClient");
        }
        x27Var.v0(new cl5((byte) 26), new fu8(m83Var, (byte) 16), 1);
    }

    public final void x(t58 t58Var, long j, long j2) {
        cg6 cg6Var = new cg6(t58Var.a, t58Var.b, j);
        hab habVar = t58Var.d;
        cg6Var.d = habVar.c;
        cg6Var.e = habVar.d;
        cg6Var.f = j2;
        cg6Var.g = habVar.b;
        dg6 dg6Var = new dg6(cg6Var);
        this.n.getClass();
        this.r.o(dg6Var, t58Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        hod.d("DashMediaSource", "Failed to resolve time offset.", iOException);
        this.N = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        z(true);
    }

    public final void z(boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p83.z(boolean):void");
    }
}
