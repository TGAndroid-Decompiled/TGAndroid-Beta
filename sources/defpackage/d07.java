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
public final class d07 {
    public static final zda B = new zda(1);
    public static final jjb C = g4f.a(new l40((byte) 5));
    public final Bundle A;
    public final Object a = new Object();
    public final Uri b;
    public final b07 c;
    public final a07 d;
    public final hof e;
    public final Context f;
    public final x17 g;
    public final v07 h;
    public final String i;
    public final dea j;
    public final ez6 k;
    public final Handler l;
    public final xj0 m;
    public final xz6 n;
    public final Handler o;
    public final boolean p;
    public final boolean q;
    public final yc9 r;
    public uj8 s;
    public yj8 t;
    public rq6 u;
    public boolean v;
    public final short w;
    public boolean x;
    public final yc9 y;
    public final yc9 z;

    public d07(ez6 ez6Var, Context context, String str, nj8 nj8Var, yc9 yc9Var, yc9 yc9Var2, yc9 yc9Var3, hof hofVar, Bundle bundle, Bundle bundle2, xj0 xj0Var) {
        xjd.e("MediaSessionImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + egc.a + "]");
        this.k = ez6Var;
        this.f = context;
        this.i = str;
        this.y = yc9Var;
        this.z = yc9Var2;
        this.r = yc9Var3;
        this.e = hofVar;
        this.A = bundle2;
        this.m = xj0Var;
        this.p = true;
        this.q = true;
        x17 x17Var = new x17(this);
        this.g = x17Var;
        this.o = new Handler(Looper.getMainLooper());
        Looper B0 = nj8Var.B0();
        Handler handler = new Handler(B0);
        this.l = handler;
        this.s = uj8.H;
        this.c = new b07(this, B0);
        this.d = new a07(this, B0);
        Uri build = new Uri.Builder().scheme("androidx").authority("media3.session").appendPath(str).build();
        this.b = build;
        v07 v07Var = new v07(this, build, handler, bundle, yc9Var, yc9Var2, az6.f, az6.h, bundle2);
        this.h = v07Var;
        this.j = new dea(Process.myUid(), context.getPackageName(), x17Var, bundle, ((lz6) v07Var.p.b).c.b);
        yj8 yj8Var = new yj8(nj8Var);
        this.t = yj8Var;
        egc.X(handler, new vp6(this, yj8Var, (byte) 13));
        this.w = (short) 3000;
        this.n = new xz6(this, (byte) 1);
        egc.X(handler, new xz6(this, (byte) 2));
    }

    public static boolean j(cz6 cz6Var) {
        if (cz6Var != null && Objects.equals(cz6Var.a.a.a, "com.android.systemui")) {
            return true;
        }
        return false;
    }

    public final boolean a(android.view.KeyEvent r8, boolean r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d07.a(android.view.KeyEvent, boolean, boolean):boolean");
    }

    public final da6 b(cz6 cz6Var, fp6 fp6Var) {
        int i;
        da6 da6Var;
        x17 x17Var = this.g;
        try {
            wy0 Q = x17Var.b.Q(cz6Var);
            if (Q != null) {
                cca a = Q.a(B);
                i = a.n;
                da6Var = a;
            } else if (!g(cz6Var)) {
                return zre.c(new zda(-100));
            } else {
                i = 0;
                da6Var = zre.c(new zda(0));
            }
            bz6 bz6Var = cz6Var.e;
            if (bz6Var != null) {
                Bundle bundle = Bundle.EMPTY;
                bz6Var.a(i, (ada) fp6Var.b);
            }
            return da6Var;
        } catch (DeadObjectException unused) {
            x17Var.b.g0(cz6Var);
            return zre.c(new zda(-100));
        } catch (RemoteException e) {
            xjd.g("MediaSessionImpl", "Exception in " + cz6Var, e);
            return zre.c(new zda(-1));
        }
    }

    public final void c(cz6 cz6Var, c07 c07Var) {
        int i;
        x17 x17Var = this.g;
        try {
            wy0 Q = x17Var.b.Q(cz6Var);
            if (Q != null) {
                i = Q.d();
            } else if (g(cz6Var)) {
                i = 0;
            } else {
                return;
            }
            bz6 bz6Var = cz6Var.e;
            if (bz6Var != null) {
                c07Var.b(bz6Var, i);
            }
        } catch (DeadObjectException unused) {
            x17Var.b.g0(cz6Var);
        } catch (RemoteException e) {
            xjd.g("MediaSessionImpl", "Exception in " + cz6Var, e);
        }
    }

    public final void d(c07 c07Var) {
        sq5 L = this.g.b.L();
        for (int i = 0; i < L.size(); i++) {
            c((cz6) L.get(i), c07Var);
        }
        try {
            c07Var.b(this.h.l, 0);
        } catch (RemoteException e) {
            xjd.d("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final cz6 e() {
        t();
        sq5 L = this.g.b.L();
        for (int i = 0; i < L.size(); i++) {
            cz6 cz6Var = (cz6) L.get(i);
            if (h(cz6Var)) {
                return cz6Var;
            }
        }
        return null;
    }

    public final void f(jj8 jj8Var) {
        this.c.a(false, false);
        d(new fp6(jj8Var, (byte) 3));
        try {
            a70 a70Var = this.h.l;
            jf3 jf3Var = this.s.s;
            a70Var.n();
        } catch (RemoteException e) {
            xjd.d("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final boolean g(cz6 cz6Var) {
        if (!this.g.b.W(cz6Var) && !this.h.g.W(cz6Var)) {
            return false;
        }
        return true;
    }

    public final boolean h(cz6 cz6Var) {
        if (!Objects.equals(cz6Var.a.a.a, this.f.getPackageName()) || cz6Var.b == 0 || !new Bundle(cz6Var.f).getBoolean("androidx.media3.session.MediaNotificationManager", false)) {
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

    public final da6 k(cz6 cz6Var, yc9 yc9Var) {
        q(cz6Var);
        this.e.getClass();
        return hof.F(yc9Var);
    }

    public final da6 l(cz6 cz6Var) {
        bda bdaVar;
        jj8 jj8Var;
        sq5 q;
        sq5 sq5Var;
        sq5 sq5Var2;
        sq5 q2;
        if (this.x && j(cz6Var)) {
            v07 v07Var = this.h;
            v07Var.getClass();
            bda bdaVar2 = bda.b;
            jj8 jj8Var2 = jj8.b;
            bda bdaVar3 = v07Var.z;
            bdaVar3.getClass();
            jj8 jj8Var3 = v07Var.A;
            jj8Var3.getClass();
            if (!v07Var.y.isEmpty()) {
                sq5 sq5Var3 = v07Var.y;
                if (sq5Var3 == null) {
                    q2 = null;
                } else {
                    q2 = sq5.q(sq5Var3);
                }
                sq5Var2 = q2;
                sq5Var = null;
            } else {
                sq5 sq5Var4 = v07Var.x;
                if (sq5Var4 == null) {
                    q = null;
                } else {
                    q = sq5.q(sq5Var4);
                }
                sq5Var = q;
                sq5Var2 = null;
            }
            return zre.c(new az6(bdaVar3, jj8Var3, sq5Var, sq5Var2, null));
        }
        this.e.getClass();
        Object obj = ez6.c;
        ez6 ez6Var = this.k;
        az6 az6Var = ez6Var.b;
        if (az6Var == null) {
            Bundle l = ls2.l("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", true);
            bda bdaVar4 = bda.b;
            jj8 jj8Var4 = jj8.b;
            bda bdaVar5 = bda.b;
            bdaVar5.getClass();
            jj8 jj8Var5 = jj8.b;
            jj8Var5.getClass();
            az6 az6Var2 = new az6(bdaVar5, jj8Var5, null, null, l);
            ez6Var.b = az6Var2;
            az6Var = az6Var2;
        }
        Bundle bundle = az6Var.e;
        if (bundle != null && bundle.getBoolean("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", false)) {
            if (cz6Var.d) {
                bdaVar = az6.f;
                jj8Var = az6.h;
            } else {
                bdaVar = az6.g;
                jj8Var = az6.i;
            }
            return egc.h0(zre.c(new az6(bdaVar, jj8Var, null, null, null)), new yo6(this, cz6Var, (byte) 1));
        }
        s(cz6Var, az6Var);
        return zre.c(az6Var);
    }

    public final gq5 m(cz6 cz6Var) {
        q(cz6Var);
        this.e.getClass();
        return zre.c(new zda(-6));
    }

    public final void n(cz6 cz6Var) {
        q(cz6Var);
        this.e.getClass();
    }

    public final zea o(cz6 cz6Var, yc9 yc9Var, final int i, final long j) {
        q(cz6Var);
        this.e.getClass();
        return egc.h0(hof.F(yc9Var), new mx() {
            @Override
            public final da6 apply(Object obj) {
                return zre.c(new dz6((List) obj, i, j));
            }
        });
    }

    public final void p() {
        boolean z;
        xjd.e("MediaSessionImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + egc.a + "] [" + mv6.b() + "]");
        synchronized (this.a) {
            if (this.v) {
                return;
            }
            this.v = true;
            a07 a07Var = this.d;
            ij6 ij6Var = a07Var.a;
            if (ij6Var != null) {
                a07Var.removeCallbacks(ij6Var);
                a07Var.a = null;
            }
            this.l.removeCallbacksAndMessages(null);
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            try {
            } catch (Exception e) {
                xjd.g("MediaSessionImpl", "Exception thrown while closing", e);
            }
            if (this.l.getLooper().getThread().isAlive()) {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                egc.X(this.l, new ij6(this, atomicBoolean, countDownLatch, (byte) 10));
                z = countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                if (z && atomicBoolean.compareAndSet(false, true)) {
                    try {
                        this.h.n0();
                        this.g.T();
                        return;
                    } catch (RuntimeException e2) {
                        xjd.g("MediaSessionImpl", "Exception thrown during emergency main thread release fallback", e2);
                        return;
                    }
                }
            }
            z = false;
            if (z) {
            }
        }
    }

    public final cz6 q(cz6 cz6Var) {
        cz6 e;
        if (this.x && j(cz6Var) && (e = e()) != null) {
            return e;
        }
        return cz6Var;
    }

    public final void r() {
        long j = this.w;
        Handler handler = this.l;
        xz6 xz6Var = this.n;
        handler.removeCallbacks(xz6Var);
        if (this.q && j > 0) {
            if (this.t.i() || this.t.e()) {
                handler.postDelayed(xz6Var, j);
            }
        }
    }

    public final void s(cz6 cz6Var, az6 az6Var) {
        if (h(cz6Var)) {
            az6Var.getClass();
            boolean z = true;
            this.x = true;
            sq5 sq5Var = az6Var.d;
            ez6 ez6Var = this.k;
            if (sq5Var == null) {
                d07 d07Var = ez6Var.a;
                d07Var.t();
                sq5Var = d07Var.z;
            }
            boolean isEmpty = sq5Var.isEmpty();
            v07 v07Var = this.h;
            if (isEmpty) {
                sq5 sq5Var2 = az6Var.c;
                if (sq5Var2 == null) {
                    d07 d07Var2 = ez6Var.a;
                    d07Var2.t();
                    sq5Var2 = d07Var2.y;
                }
                v07Var.x = sq5Var2;
            } else {
                v07Var.y = sq5Var;
                v07Var.p0();
            }
            bda bdaVar = az6Var.a;
            jj8 jj8Var = az6Var.b;
            if (v07Var.A.a(17) == jj8Var.a(17)) {
                z = false;
            }
            v07Var.z = bdaVar;
            v07Var.A = jj8Var;
            if (!v07Var.y.isEmpty()) {
                v07Var.p0();
            }
            d07 d07Var3 = v07Var.j;
            if (z) {
                d07Var3.t();
                v07Var.m0(new p07(v07Var, d07Var3.t, (byte) 0));
                return;
            }
            d07Var3.t();
            v07Var.q0(d07Var3.t);
        }
    }

    public final void t() {
        if (Looper.myLooper() == this.l.getLooper()) {
            return;
        }
        llb.g("Player callback method is called from a wrong thread. See javadoc of MediaSession for details.");
    }
}
