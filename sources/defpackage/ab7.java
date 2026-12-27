package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.RemoteException;
import j$.util.Objects;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
public final class ab7 {
    public static final usa B = new usa(1);
    public static final ozb C = q7h.a(new d70((byte) 5));
    public final Bundle A;
    public final Object a = new Object();
    public final Uri b;
    public final ya7 c;
    public final xa7 d;
    public final wph e;
    public final Context f;
    public final uc7 g;
    public final sb7 h;
    public final String i;
    public final ysa j;
    public final ba7 k;
    public final Handler l;
    public final qm0 m;
    public final ua7 n;
    public final Handler o;
    public final boolean p;
    public final boolean q;
    public final tq9 r;
    public gx8 s;
    public kx8 t;
    public gd4 u;
    public boolean v;
    public final short w;
    public boolean x;
    public final tq9 y;
    public final tq9 z;

    public ab7(ba7 ba7Var, Context context, String str, zw8 zw8Var, tq9 tq9Var, tq9 tq9Var2, tq9 tq9Var3, wph wphVar, Bundle bundle, Bundle bundle2, qm0 qm0Var) {
        rmf.f("MediaSessionImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + ghe.a + "]");
        this.k = ba7Var;
        this.f = context;
        this.i = str;
        this.y = tq9Var;
        this.z = tq9Var2;
        this.r = tq9Var3;
        this.e = wphVar;
        this.A = bundle2;
        this.m = qm0Var;
        this.p = true;
        this.q = true;
        uc7 uc7Var = new uc7(this);
        this.g = uc7Var;
        this.o = new Handler(Looper.getMainLooper());
        Looper B0 = zw8Var.B0();
        Handler handler = new Handler(B0);
        this.l = handler;
        this.s = gx8.H;
        this.c = new ya7(this, B0);
        this.d = new xa7(this, B0);
        Uri build = new Uri.Builder().scheme("androidx").authority("media3.session").appendPath(str).build();
        this.b = build;
        sb7 sb7Var = new sb7(this, build, handler, bundle, tq9Var, tq9Var2, x97.f, x97.h, bundle2);
        this.h = sb7Var;
        this.j = new ysa(Process.myUid(), context.getPackageName(), uc7Var, bundle, ((ia7) sb7Var.p.b).c.b);
        kx8 kx8Var = new kx8(zw8Var);
        this.t = kx8Var;
        ghe.c0(handler, new dt6(this, kx8Var, (byte) 27));
        this.w = (short) 3000;
        this.n = new ua7(this, (byte) 1);
        ghe.c0(handler, new ua7(this, (byte) 2));
    }

    public static boolean j(z97 z97Var) {
        if (z97Var != null && Objects.equals(z97Var.a.a.a, "com.android.systemui")) {
            return true;
        }
        return false;
    }

    public final boolean a(android.view.KeyEvent r8, boolean r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ab7.a(android.view.KeyEvent, boolean, boolean):boolean");
    }

    public final xk6 b(z97 z97Var, cs6 cs6Var) {
        int i;
        xk6 xk6Var;
        uc7 uc7Var = this.g;
        try {
            m11 T = uc7Var.b.T(z97Var);
            if (T != null) {
                sqa a = T.a(B);
                i = a.n;
                xk6Var = a;
            } else if (!g(z97Var)) {
                return kvg.c(new usa(-100));
            } else {
                i = 0;
                xk6Var = kvg.c(new usa(0));
            }
            y97 y97Var = z97Var.e;
            if (y97Var != null) {
                Bundle bundle = Bundle.EMPTY;
                y97Var.a(i, (vra) cs6Var.b);
            }
            return xk6Var;
        } catch (DeadObjectException unused) {
            uc7Var.b.k0(z97Var);
            return kvg.c(new usa(-100));
        } catch (RemoteException e) {
            rmf.h("MediaSessionImpl", "Exception in " + z97Var, e);
            return kvg.c(new usa(-1));
        }
    }

    public final void c(z97 z97Var, za7 za7Var) {
        int i;
        uc7 uc7Var = this.g;
        try {
            m11 T = uc7Var.b.T(z97Var);
            if (T != null) {
                i = T.d();
            } else if (g(z97Var)) {
                i = 0;
            } else {
                return;
            }
            y97 y97Var = z97Var.e;
            if (y97Var != null) {
                za7Var.d(y97Var, i);
            }
        } catch (DeadObjectException unused) {
            uc7Var.b.k0(z97Var);
        } catch (RemoteException e) {
            rmf.h("MediaSessionImpl", "Exception in " + z97Var, e);
        }
    }

    public final void d(za7 za7Var) {
        t06 K = this.g.b.K();
        for (int i = 0; i < K.size(); i++) {
            c((z97) K.get(i), za7Var);
        }
        try {
            za7Var.d(this.h.l, 0);
        } catch (RemoteException e) {
            rmf.e("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final z97 e() {
        t();
        t06 K = this.g.b.K();
        for (int i = 0; i < K.size(); i++) {
            z97 z97Var = (z97) K.get(i);
            if (h(z97Var)) {
                return z97Var;
            }
        }
        return null;
    }

    public final void f(vw8 vw8Var) {
        this.c.a(false, false);
        d(new cs6(vw8Var, (byte) 9));
        try {
            s90 s90Var = this.h.l;
            el3 el3Var = this.s.s;
            s90Var.n();
        } catch (RemoteException e) {
            rmf.e("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final boolean g(z97 z97Var) {
        if (!this.g.b.a0(z97Var) && !this.h.g.a0(z97Var)) {
            return false;
        }
        return true;
    }

    public final boolean h(z97 z97Var) {
        if (!Objects.equals(z97Var.a.a.a, this.f.getPackageName()) || z97Var.b == 0 || !new Bundle(z97Var.f).getBoolean("androidx.media3.session.MediaNotificationManager", false)) {
            return false;
        }
        return true;
    }

    public final boolean i() {
        boolean z;
        synchronized (this.a) {
            z = this.v;
        }
        return z;
    }

    public final xk6 k(z97 z97Var, tq9 tq9Var) {
        q(z97Var);
        this.e.getClass();
        return wph.p(tq9Var);
    }

    public final xk6 l(z97 z97Var) {
        wra wraVar;
        vw8 vw8Var;
        t06 q;
        t06 t06Var;
        t06 t06Var2;
        t06 q2;
        if (this.x && j(z97Var)) {
            sb7 sb7Var = this.h;
            sb7Var.getClass();
            wra wraVar2 = wra.b;
            vw8 vw8Var2 = vw8.b;
            wra wraVar3 = sb7Var.z;
            wraVar3.getClass();
            vw8 vw8Var3 = sb7Var.A;
            vw8Var3.getClass();
            if (!sb7Var.y.isEmpty()) {
                t06 t06Var3 = sb7Var.y;
                if (t06Var3 == null) {
                    q2 = null;
                } else {
                    q2 = t06.q(t06Var3);
                }
                t06Var2 = q2;
                t06Var = null;
            } else {
                t06 t06Var4 = sb7Var.x;
                if (t06Var4 == null) {
                    q = null;
                } else {
                    q = t06.q(t06Var4);
                }
                t06Var = q;
                t06Var2 = null;
            }
            return kvg.c(new x97(wraVar3, vw8Var3, t06Var, t06Var2, null));
        }
        this.e.getClass();
        Object obj = ba7.c;
        ba7 ba7Var = this.k;
        x97 x97Var = ba7Var.b;
        if (x97Var == null) {
            Bundle m = sw2.m("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", true);
            wra wraVar4 = wra.b;
            vw8 vw8Var4 = vw8.b;
            wra wraVar5 = wra.b;
            wraVar5.getClass();
            vw8 vw8Var5 = vw8.b;
            vw8Var5.getClass();
            x97 x97Var2 = new x97(wraVar5, vw8Var5, null, null, m);
            ba7Var.b = x97Var2;
            x97Var = x97Var2;
        }
        Bundle bundle = x97Var.e;
        if (bundle != null && bundle.getBoolean("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", false)) {
            if (z97Var.d) {
                wraVar = x97.f;
                vw8Var = x97.h;
            } else {
                wraVar = x97.g;
                vw8Var = x97.i;
            }
            return ghe.m0(kvg.c(new x97(wraVar, vw8Var, null, null, null)), new tt6(this, z97Var, (byte) 5));
        }
        s(z97Var, x97Var);
        return kvg.c(x97Var);
    }

    public final i06 m(z97 z97Var) {
        q(z97Var);
        this.e.getClass();
        return kvg.c(new usa(-6));
    }

    public final void n(z97 z97Var) {
        q(z97Var);
        this.e.getClass();
    }

    public final wta o(z97 z97Var, tq9 tq9Var, final int i, final long j) {
        q(z97Var);
        this.e.getClass();
        return ghe.m0(wph.p(tq9Var), new nz() {
            @Override
            public final xk6 apply(Object obj) {
                return kvg.c(new aa7((List) obj, i, j));
            }
        });
    }

    public final void p() {
        boolean z;
        rmf.f("MediaSessionImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + ghe.a + "] [" + m67.b() + "]");
        synchronized (this.a) {
            if (this.v) {
                return;
            }
            this.v = true;
            xa7 xa7Var = this.d;
            rt6 rt6Var = xa7Var.a;
            if (rt6Var != null) {
                xa7Var.removeCallbacks(rt6Var);
                xa7Var.a = null;
            }
            this.l.removeCallbacksAndMessages(null);
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            try {
            } catch (Exception e) {
                rmf.h("MediaSessionImpl", "Exception thrown while closing", e);
            }
            if (this.l.getLooper().getThread().isAlive()) {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                ghe.c0(this.l, new rt6(this, atomicBoolean, countDownLatch, (byte) 15));
                z = countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                if (z && atomicBoolean.compareAndSet(false, true)) {
                    try {
                        this.h.n0();
                        this.g.T();
                        return;
                    } catch (RuntimeException e2) {
                        rmf.h("MediaSessionImpl", "Exception thrown during emergency main thread release fallback", e2);
                        return;
                    }
                }
            }
            z = false;
            if (z) {
            }
        }
    }

    public final z97 q(z97 z97Var) {
        z97 e;
        if (this.x && j(z97Var) && (e = e()) != null) {
            return e;
        }
        return z97Var;
    }

    public final void r() {
        long j = this.w;
        Handler handler = this.l;
        ua7 ua7Var = this.n;
        handler.removeCallbacks(ua7Var);
        if (this.q && j > 0) {
            if (this.t.g() || this.t.f()) {
                handler.postDelayed(ua7Var, j);
            }
        }
    }

    public final void s(z97 z97Var, x97 x97Var) {
        if (h(z97Var)) {
            x97Var.getClass();
            boolean z = true;
            this.x = true;
            t06 t06Var = x97Var.d;
            ba7 ba7Var = this.k;
            if (t06Var == null) {
                ab7 ab7Var = ba7Var.a;
                ab7Var.t();
                t06Var = ab7Var.z;
            }
            boolean isEmpty = t06Var.isEmpty();
            sb7 sb7Var = this.h;
            if (isEmpty) {
                t06 t06Var2 = x97Var.c;
                if (t06Var2 == null) {
                    ab7 ab7Var2 = ba7Var.a;
                    ab7Var2.t();
                    t06Var2 = ab7Var2.y;
                }
                sb7Var.x = t06Var2;
            } else {
                sb7Var.y = t06Var;
                sb7Var.p0();
            }
            wra wraVar = x97Var.a;
            vw8 vw8Var = x97Var.b;
            if (sb7Var.A.a(17) == vw8Var.a(17)) {
                z = false;
            }
            sb7Var.z = wraVar;
            sb7Var.A = vw8Var;
            if (!sb7Var.y.isEmpty()) {
                sb7Var.p0();
            }
            ab7 ab7Var3 = sb7Var.j;
            if (z) {
                ab7Var3.t();
                sb7Var.m0(new mb7(sb7Var, ab7Var3.t, (byte) 0));
                return;
            }
            ab7Var3.t();
            sb7Var.q0(ab7Var3.t);
        }
    }

    public final void t() {
        if (Looper.myLooper() == this.l.getLooper()) {
            return;
        }
        dld.b("Player callback method is called from a wrong thread. See javadoc of MediaSession for details.");
    }
}
