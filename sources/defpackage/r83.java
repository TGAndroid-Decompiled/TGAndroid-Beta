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
public final class r83 extends ai0 {
    public final HashMap A;
    public cu5 B;
    public sh6 C;
    public final Uri D;
    public q93 E;
    public j37 F;
    public hbc G;
    public IOException H;
    public Handler I;
    public i83 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public yy6 R;
    public sy6 S;
    public final boolean i;
    public final o93 j;
    public final jj2 k;
    public final um7 l;
    public final au3 m;
    public final egf n;
    public final uga o;
    public final short p;
    public final int q;
    public final jq r;
    public final d68 s;
    public final fid t;
    public final Object u;
    public final SparseArray v;
    public final n83 w;
    public final n83 x;
    public final oo6 y;
    public final mg6 z;

    static {
        zy6.a("media3.exoplayer.dash");
    }

    public r83(yy6 yy6Var, o93 o93Var, d68 d68Var, jj2 jj2Var, um7 um7Var, au3 au3Var, egf egfVar, long j, long j2) {
        this.R = yy6Var;
        this.S = yy6Var.c;
        Uri uri = yy6Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = o93Var;
        this.s = d68Var;
        this.k = jj2Var;
        this.m = au3Var;
        this.n = egfVar;
        this.p = (int) j;
        this.q = (int) j2;
        this.l = um7Var;
        this.o = new uga((byte) 3);
        this.i = false;
        this.r = b(null);
        this.u = new Object();
        this.B = cu5.u(new sh6(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new oo6(this);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new fid(this, (byte) 26);
        this.z = new xu9(this, (byte) 21);
        this.w = new Runnable(this) {
            public final r83 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                r83 r83Var = this.b;
                switch (b) {
                    case 0:
                        r83Var.D();
                        return;
                    default:
                        try {
                            r83Var.z(false);
                            return;
                        } catch (Exception e) {
                            r83Var.H = new IOException(e);
                            return;
                        }
                }
            }
        };
        this.x = new Runnable(this) {
            public final r83 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                r83 r83Var = this.b;
                switch (b) {
                    case 0:
                        r83Var.D();
                        return;
                    default:
                        try {
                            r83Var.z(false);
                            return;
                        } catch (Exception e) {
                            r83Var.H = new IOException(e);
                            return;
                        }
                }
            }
        };
    }

    public static boolean v(pe8 pe8Var) {
        List list = pe8Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((ha) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(j5 j5Var, d68 d68Var) {
        q93 q93Var = this.E;
        Uri parse = Uri.parse(j5Var.c);
        Map map = Collections.EMPTY_MAP;
        p5f.l(parse, "The uri must be set.");
        this.F.y0(new e68(q93Var, new w93(parse, 1, null, map, 0L, -1L, null, 1), 5, d68Var), new o83(this), 1);
    }

    public final sh6 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        sh6 sh6Var = this.C;
        if (sh6Var != null && !hashMap.containsKey(sh6Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                sh6 sh6Var2 = (sh6) this.B.get(i);
                if (sh6Var2.b.equals(this.C.b)) {
                    this.C = sh6Var2;
                    return sh6Var2;
                }
            }
        }
        sh6 sh6Var3 = (sh6) this.B.get(0);
        sh6Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            sh6 sh6Var4 = (sh6) this.B.get(i2);
            Long l = (Long) hashMap.get(sh6Var4.b);
            if (l == null) {
                this.C = sh6Var4;
                return sh6Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                sh6Var3 = sh6Var4;
            }
        }
        this.C = sh6Var3;
        return sh6Var3;
    }

    public final synchronized void C(sy6 sy6Var) {
        this.S = sy6Var;
    }

    public final void D() {
        sh6 B;
        this.I.removeCallbacks(this.w);
        if (this.F.X()) {
            return;
        }
        if (this.F.c0()) {
            this.K = true;
            return;
        }
        synchronized (this.u) {
            B = B();
        }
        Uri uri = B.a;
        this.K = false;
        Map map = Collections.EMPTY_MAP;
        p5f.l(uri, "The uri must be set.");
        e68 e68Var = new e68(this.E, new w93(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        fid fidVar = this.t;
        this.n.getClass();
        this.F.y0(e68Var, fidVar, 3);
    }

    @Override
    public final boolean a(yy6 yy6Var) {
        ty6 ty6Var = i().b;
        ty6Var.getClass();
        ty6 ty6Var2 = yy6Var.b;
        if (ty6Var2 != null && ty6Var2.a.equals(ty6Var.a) && ty6Var2.e.equals(ty6Var.e) && Objects.equals(ty6Var2.c, ty6Var.c)) {
            return true;
        }
        return false;
    }

    @Override
    public final qz6 c(n57 n57Var, j37 j37Var, long j) {
        int intValue = ((Integer) n57Var.a).intValue() - this.Q;
        jq b = b(n57Var);
        xt3 xt3Var = new xt3(this.d.c, 0, n57Var);
        int i = this.Q + intValue;
        i83 i83Var = this.J;
        hbc hbcVar = this.G;
        long j2 = this.N;
        jo8 jo8Var = this.g;
        jo8Var.getClass();
        m83 m83Var = new m83(i, i83Var, this.o, intValue, this.k, hbcVar, this.m, xt3Var, this.n, b, j2, this.z, j37Var, this.l, this.y, jo8Var);
        this.v.put(i, m83Var);
        return m83Var;
    }

    @Override
    public final synchronized yy6 i() {
        return this.R;
    }

    @Override
    public final void k() {
        this.z.f();
    }

    @Override
    public final void m(hbc hbcVar) {
        this.G = hbcVar;
        Looper myLooper = Looper.myLooper();
        jo8 jo8Var = this.g;
        jo8Var.getClass();
        au3 au3Var = this.m;
        au3Var.h(myLooper, jo8Var);
        au3Var.a();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new j37("DashMediaSource");
        this.I = wkc.q(null);
        D();
    }

    @Override
    public final void o(qz6 qz6Var) {
        m83 m83Var = (m83) qz6Var;
        ho8 ho8Var = m83Var.y;
        ho8Var.r = true;
        ho8Var.d.removeCallbacksAndMessages(null);
        for (uj2 uj2Var : m83Var.I) {
            uj2Var.C(m83Var);
        }
        m83Var.H = null;
        this.v.remove(m83Var.a);
    }

    @Override
    public final void q() {
        this.K = false;
        this.E = null;
        j37 j37Var = this.F;
        if (j37Var != null) {
            j37Var.h0(null);
            this.F = null;
        }
        C(i().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = cu5.u(new sh6(this.D));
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
        uga ugaVar = this.o;
        ((HashMap) ugaVar.b).clear();
        ((HashMap) ugaVar.c).clear();
        ((HashMap) ugaVar.d).clear();
        this.m.release();
    }

    @Override
    public final synchronized void t(yy6 yy6Var) {
        this.R = yy6Var;
        this.S = yy6Var.c;
    }

    public final synchronized sy6 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        j37 j37Var = this.F;
        o83 o83Var = new o83(this);
        synchronized (crd.b) {
            z = crd.c;
        }
        if (z) {
            o83Var.a();
            return;
        }
        if (j37Var == null) {
            j37Var = new j37("SntpClient");
        }
        j37Var.y0(new dl5((byte) 26), new n19(o83Var, (byte) 14), 1);
    }

    public final void x(e68 e68Var, long j, long j2) {
        dg6 dg6Var = new dg6(e68Var.a, e68Var.b, j);
        mab mabVar = e68Var.d;
        dg6Var.d = mabVar.c;
        dg6Var.e = mabVar.d;
        dg6Var.f = j2;
        dg6Var.g = mabVar.b;
        eg6 eg6Var = new eg6(dg6Var);
        this.n.getClass();
        this.r.o(eg6Var, e68Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        ood.d("DashMediaSource", "Failed to resolve time offset.", iOException);
        this.N = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        z(true);
    }

    public final void z(boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r83.z(boolean):void");
    }
}
