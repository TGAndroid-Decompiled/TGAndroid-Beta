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
public final class cz6 {
    public static final tca B = new tca(1);
    public static final cib C = n2f.a(new l40((byte) 5));
    public final Bundle A;
    public final Object a = new Object();
    public final Uri b;
    public final az6 c;
    public final zy6 d;
    public final pmf e;
    public final Context f;
    public final w07 g;
    public final uz6 h;
    public final String i;
    public final xca j;
    public final dy6 k;
    public final Handler l;
    public final xj0 m;
    public final wy6 n;
    public final Handler o;
    public final boolean p;
    public final boolean q;
    public final rb9 r;
    public mi8 s;
    public qi8 t;
    public op6 u;
    public boolean v;
    public final short w;
    public boolean x;
    public final rb9 y;
    public final rb9 z;

    public cz6(dy6 dy6Var, Context context, String str, fi8 fi8Var, rb9 rb9Var, rb9 rb9Var2, rb9 rb9Var3, pmf pmfVar, Bundle bundle, Bundle bundle2, xj0 xj0Var) {
        bid.e("MediaSessionImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + xec.a + "]");
        this.k = dy6Var;
        this.f = context;
        this.i = str;
        this.y = rb9Var;
        this.z = rb9Var2;
        this.r = rb9Var3;
        this.e = pmfVar;
        this.A = bundle2;
        this.m = xj0Var;
        this.p = true;
        this.q = true;
        w07 w07Var = new w07(this);
        this.g = w07Var;
        this.o = new Handler(Looper.getMainLooper());
        Looper B0 = fi8Var.B0();
        Handler handler = new Handler(B0);
        this.l = handler;
        this.s = mi8.H;
        this.c = new az6(this, B0);
        this.d = new zy6(this, B0);
        Uri build = new Uri.Builder().scheme("androidx").authority("media3.session").appendPath(str).build();
        this.b = build;
        uz6 uz6Var = new uz6(this, build, handler, bundle, rb9Var, rb9Var2, zx6.f, zx6.h, bundle2);
        this.h = uz6Var;
        this.j = new xca(Process.myUid(), context.getPackageName(), w07Var, bundle, ((ky6) uz6Var.p.b).c.b);
        qi8 qi8Var = new qi8(fi8Var);
        this.t = qi8Var;
        xec.X(handler, new ro6(this, qi8Var, (byte) 12));
        this.w = (short) 3000;
        this.n = new wy6(this, (byte) 1);
        xec.X(handler, new wy6(this, (byte) 2));
    }

    public static boolean j(by6 by6Var) {
        if (by6Var != null && Objects.equals(by6Var.a.a.a, "com.android.systemui")) {
            return true;
        }
        return false;
    }

    public final boolean a(android.view.KeyEvent r8, boolean r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cz6.a(android.view.KeyEvent, boolean, boolean):boolean");
    }

    public final a96 b(by6 by6Var, gn6 gn6Var) {
        int i;
        a96 a96Var;
        w07 w07Var = this.g;
        try {
            wy0 Q = w07Var.b.Q(by6Var);
            if (Q != null) {
                waa a = Q.a(B);
                i = a.n;
                a96Var = a;
            } else if (!g(by6Var)) {
                return cqe.c(new tca(-100));
            } else {
                i = 0;
                a96Var = cqe.c(new tca(0));
            }
            ay6 ay6Var = by6Var.e;
            if (ay6Var != null) {
                Bundle bundle = Bundle.EMPTY;
                ay6Var.a(i, (uba) gn6Var.b);
            }
            return a96Var;
        } catch (DeadObjectException unused) {
            w07Var.b.k0(by6Var);
            return cqe.c(new tca(-100));
        } catch (RemoteException e) {
            bid.g("MediaSessionImpl", "Exception in " + by6Var, e);
            return cqe.c(new tca(-1));
        }
    }

    public final void c(by6 by6Var, bz6 bz6Var) {
        int i;
        w07 w07Var = this.g;
        try {
            wy0 Q = w07Var.b.Q(by6Var);
            if (Q != null) {
                i = Q.d();
            } else if (g(by6Var)) {
                i = 0;
            } else {
                return;
            }
            ay6 ay6Var = by6Var.e;
            if (ay6Var != null) {
                bz6Var.a(ay6Var, i);
            }
        } catch (DeadObjectException unused) {
            w07Var.b.k0(by6Var);
        } catch (RemoteException e) {
            bid.g("MediaSessionImpl", "Exception in " + by6Var, e);
        }
    }

    public final void d(bz6 bz6Var) {
        op5 L = this.g.b.L();
        for (int i = 0; i < L.size(); i++) {
            c((by6) L.get(i), bz6Var);
        }
        try {
            bz6Var.a(this.h.l, 0);
        } catch (RemoteException e) {
            bid.d("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final by6 e() {
        t();
        op5 L = this.g.b.L();
        for (int i = 0; i < L.size(); i++) {
            by6 by6Var = (by6) L.get(i);
            if (h(by6Var)) {
                return by6Var;
            }
        }
        return null;
    }

    public final void f(bi8 bi8Var) {
        this.c.a(false, false);
        d(new gn6(bi8Var, (byte) 4));
        try {
            a70 a70Var = this.h.l;
            gf3 gf3Var = this.s.s;
            a70Var.n();
        } catch (RemoteException e) {
            bid.d("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final boolean g(by6 by6Var) {
        if (!this.g.b.Y(by6Var) && !this.h.g.Y(by6Var)) {
            return false;
        }
        return true;
    }

    public final boolean h(by6 by6Var) {
        if (!Objects.equals(by6Var.a.a.a, this.f.getPackageName()) || by6Var.b == 0 || !new Bundle(by6Var.f).getBoolean("androidx.media3.session.MediaNotificationManager", false)) {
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

    public final a96 k(by6 by6Var, rb9 rb9Var) {
        q(by6Var);
        this.e.getClass();
        return pmf.G(rb9Var);
    }

    public final a96 l(by6 by6Var) {
        vba vbaVar;
        bi8 bi8Var;
        op5 q;
        op5 op5Var;
        op5 op5Var2;
        op5 q2;
        if (this.x && j(by6Var)) {
            uz6 uz6Var = this.h;
            uz6Var.getClass();
            vba vbaVar2 = vba.b;
            bi8 bi8Var2 = bi8.b;
            vba vbaVar3 = uz6Var.z;
            vbaVar3.getClass();
            bi8 bi8Var3 = uz6Var.A;
            bi8Var3.getClass();
            if (!uz6Var.y.isEmpty()) {
                op5 op5Var3 = uz6Var.y;
                if (op5Var3 == null) {
                    q2 = null;
                } else {
                    q2 = op5.q(op5Var3);
                }
                op5Var2 = q2;
                op5Var = null;
            } else {
                op5 op5Var4 = uz6Var.x;
                if (op5Var4 == null) {
                    q = null;
                } else {
                    q = op5.q(op5Var4);
                }
                op5Var = q;
                op5Var2 = null;
            }
            return cqe.c(new zx6(vbaVar3, bi8Var3, op5Var, op5Var2, null));
        }
        this.e.getClass();
        Object obj = dy6.c;
        dy6 dy6Var = this.k;
        zx6 zx6Var = dy6Var.b;
        if (zx6Var == null) {
            Bundle l = ks2.l("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", true);
            vba vbaVar4 = vba.b;
            bi8 bi8Var4 = bi8.b;
            vba vbaVar5 = vba.b;
            vbaVar5.getClass();
            bi8 bi8Var5 = bi8.b;
            bi8Var5.getClass();
            zx6 zx6Var2 = new zx6(vbaVar5, bi8Var5, null, null, l);
            dy6Var.b = zx6Var2;
            zx6Var = zx6Var2;
        }
        Bundle bundle = zx6Var.e;
        if (bundle != null && bundle.getBoolean("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", false)) {
            if (by6Var.d) {
                vbaVar = zx6.f;
                bi8Var = zx6.h;
            } else {
                vbaVar = zx6.g;
                bi8Var = zx6.i;
            }
            return xec.h0(cqe.c(new zx6(vbaVar, bi8Var, null, null, null)), new wn6(this, by6Var, (byte) 1));
        }
        s(by6Var, zx6Var);
        return cqe.c(zx6Var);
    }

    public final cp5 m(by6 by6Var) {
        q(by6Var);
        this.e.getClass();
        return cqe.c(new tca(-6));
    }

    public final void n(by6 by6Var) {
        q(by6Var);
        this.e.getClass();
    }

    public final tda o(by6 by6Var, rb9 rb9Var, final int i, final long j) {
        q(by6Var);
        this.e.getClass();
        return xec.h0(pmf.G(rb9Var), new mx() {
            @Override
            public final a96 apply(Object obj) {
                return cqe.c(new cy6((List) obj, i, j));
            }
        });
    }

    public final void p() {
        boolean z;
        bid.e("MediaSessionImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + xec.a + "] [" + ku6.b() + "]");
        synchronized (this.a) {
            if (this.v) {
                return;
            }
            this.v = true;
            zy6 zy6Var = this.d;
            di6 di6Var = zy6Var.a;
            if (di6Var != null) {
                zy6Var.removeCallbacks(di6Var);
                zy6Var.a = null;
            }
            this.l.removeCallbacksAndMessages(null);
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            try {
            } catch (Exception e) {
                bid.g("MediaSessionImpl", "Exception thrown while closing", e);
            }
            if (this.l.getLooper().getThread().isAlive()) {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                xec.X(this.l, new di6(this, atomicBoolean, countDownLatch, (byte) 10));
                z = countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                if (z && atomicBoolean.compareAndSet(false, true)) {
                    try {
                        this.h.n0();
                        this.g.T();
                        return;
                    } catch (RuntimeException e2) {
                        bid.g("MediaSessionImpl", "Exception thrown during emergency main thread release fallback", e2);
                        return;
                    }
                }
            }
            z = false;
            if (z) {
            }
        }
    }

    public final by6 q(by6 by6Var) {
        by6 e;
        if (this.x && j(by6Var) && (e = e()) != null) {
            return e;
        }
        return by6Var;
    }

    public final void r() {
        long j = this.w;
        Handler handler = this.l;
        wy6 wy6Var = this.n;
        handler.removeCallbacks(wy6Var);
        if (this.q && j > 0) {
            if (this.t.i() || this.t.e()) {
                handler.postDelayed(wy6Var, j);
            }
        }
    }

    public final void s(by6 by6Var, zx6 zx6Var) {
        if (h(by6Var)) {
            zx6Var.getClass();
            boolean z = true;
            this.x = true;
            op5 op5Var = zx6Var.d;
            dy6 dy6Var = this.k;
            if (op5Var == null) {
                cz6 cz6Var = dy6Var.a;
                cz6Var.t();
                op5Var = cz6Var.z;
            }
            boolean isEmpty = op5Var.isEmpty();
            uz6 uz6Var = this.h;
            if (isEmpty) {
                op5 op5Var2 = zx6Var.c;
                if (op5Var2 == null) {
                    cz6 cz6Var2 = dy6Var.a;
                    cz6Var2.t();
                    op5Var2 = cz6Var2.y;
                }
                uz6Var.x = op5Var2;
            } else {
                uz6Var.y = op5Var;
                uz6Var.p0();
            }
            vba vbaVar = zx6Var.a;
            bi8 bi8Var = zx6Var.b;
            if (uz6Var.A.a(17) == bi8Var.a(17)) {
                z = false;
            }
            uz6Var.z = vbaVar;
            uz6Var.A = bi8Var;
            if (!uz6Var.y.isEmpty()) {
                uz6Var.p0();
            }
            cz6 cz6Var3 = uz6Var.j;
            if (z) {
                cz6Var3.t();
                uz6Var.m0(new oz6(uz6Var, cz6Var3.t, (byte) 0));
                return;
            }
            cz6Var3.t();
            uz6Var.q0(cz6Var3.t);
        }
    }

    public final void t() {
        if (Looper.myLooper() == this.l.getLooper()) {
            return;
        }
        wtb.i("Player callback method is called from a wrong thread. See javadoc of MediaSession for details.");
    }
}
