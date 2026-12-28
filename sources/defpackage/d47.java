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
public final class d47 {
    public static final mia B = new mia(1);
    public static final qnb C = czh.a(new o60((byte) 5));
    public final Bundle A;
    public final Object a = new Object();
    public final Uri b;
    public final b47 c;
    public final a47 d;
    public final dm5 e;
    public final Context f;
    public final x57 g;
    public final v47 h;
    public final String i;
    public final qia j;
    public final e37 k;
    public final Handler l;
    public final ul0 m;
    public final x37 n;
    public final Handler o;
    public final boolean p;
    public final boolean q;
    public final oh9 r;
    public wo8 s;
    public ap8 t;
    public r94 u;
    public boolean v;
    public final short w;
    public boolean x;
    public final oh9 y;
    public final oh9 z;

    public d47(e37 e37Var, Context context, String str, po8 po8Var, oh9 oh9Var, oh9 oh9Var2, oh9 oh9Var3, dm5 dm5Var, Bundle bundle, Bundle bundle2, ul0 ul0Var) {
        cdg.f("MediaSessionImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + t7f.a + "]");
        this.k = e37Var;
        this.f = context;
        this.i = str;
        this.y = oh9Var;
        this.z = oh9Var2;
        this.r = oh9Var3;
        this.e = dm5Var;
        this.A = bundle2;
        this.m = ul0Var;
        this.p = true;
        this.q = true;
        x57 x57Var = new x57(this);
        this.g = x57Var;
        this.o = new Handler(Looper.getMainLooper());
        Looper B0 = po8Var.B0();
        Handler handler = new Handler(B0);
        this.l = handler;
        this.s = wo8.H;
        this.c = new b47(this, B0);
        this.d = new a47(this, B0);
        Uri build = new Uri.Builder().scheme("androidx").authority("media3.session").appendPath(str).build();
        this.b = build;
        v47 v47Var = new v47(this, build, handler, bundle, oh9Var, oh9Var2, a37.f, a37.h, bundle2);
        this.h = v47Var;
        this.j = new qia(Process.myUid(), context.getPackageName(), x57Var, bundle, ((l37) v47Var.p.b).c.b);
        ap8 ap8Var = new ap8(po8Var);
        this.t = ap8Var;
        t7f.c0(handler, new vm6(this, ap8Var, (byte) 26));
        this.w = (short) 3000;
        this.n = new x37(this, (byte) 1);
        t7f.c0(handler, new x37(this, (byte) 2));
    }

    public static boolean j(c37 c37Var) {
        if (c37Var != null && Objects.equals(c37Var.a.a.a, "com.android.systemui")) {
            return true;
        }
        return false;
    }

    public final boolean a(android.view.KeyEvent r8, boolean r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d47.a(android.view.KeyEvent, boolean, boolean):boolean");
    }

    public final se6 b(c37 c37Var, vl6 vl6Var) {
        int i;
        se6 se6Var;
        x57 x57Var = this.g;
        try {
            l01 x = x57Var.b.x(c37Var);
            if (x != null) {
                pga b = x.b(B);
                i = b.n;
                se6Var = b;
            } else if (!g(c37Var)) {
                return bmh.c(new mia(-100));
            } else {
                i = 0;
                se6Var = bmh.c(new mia(0));
            }
            b37 b37Var = c37Var.e;
            if (b37Var != null) {
                Bundle bundle = Bundle.EMPTY;
                b37Var.a(i, (nha) vl6Var.b);
            }
            return se6Var;
        } catch (DeadObjectException unused) {
            x57Var.b.H(c37Var);
            return bmh.c(new mia(-100));
        } catch (RemoteException e) {
            cdg.h("MediaSessionImpl", "Exception in " + c37Var, e);
            return bmh.c(new mia(-1));
        }
    }

    public final void c(c37 c37Var, c47 c47Var) {
        int i;
        x57 x57Var = this.g;
        try {
            l01 x = x57Var.b.x(c37Var);
            if (x != null) {
                i = x.l();
            } else if (g(c37Var)) {
                i = 0;
            } else {
                return;
            }
            b37 b37Var = c37Var.e;
            if (b37Var != null) {
                c47Var.c(b37Var, i);
            }
        } catch (DeadObjectException unused) {
            x57Var.b.H(c37Var);
        } catch (RemoteException e) {
            cdg.h("MediaSessionImpl", "Exception in " + c37Var, e);
        }
    }

    public final void d(c47 c47Var) {
        dv5 t = this.g.b.t();
        for (int i = 0; i < t.size(); i++) {
            c((c37) t.get(i), c47Var);
        }
        try {
            c47Var.c(this.h.l, 0);
        } catch (RemoteException e) {
            cdg.e("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final c37 e() {
        t();
        dv5 t = this.g.b.t();
        for (int i = 0; i < t.size(); i++) {
            c37 c37Var = (c37) t.get(i);
            if (h(c37Var)) {
                return c37Var;
            }
        }
        return null;
    }

    public final void f(lo8 lo8Var) {
        this.c.a(false, false);
        d(new vl6(lo8Var, (byte) 8));
        try {
            c90 c90Var = this.h.l;
            hi3 hi3Var = this.s.s;
            c90Var.w();
        } catch (RemoteException e) {
            cdg.e("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final boolean g(c37 c37Var) {
        if (!this.g.b.B(c37Var) && !this.h.g.B(c37Var)) {
            return false;
        }
        return true;
    }

    public final boolean h(c37 c37Var) {
        if (!Objects.equals(c37Var.a.a.a, this.f.getPackageName()) || c37Var.b == 0 || !new Bundle(c37Var.f).getBoolean("androidx.media3.session.MediaNotificationManager", false)) {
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

    public final se6 k(c37 c37Var, oh9 oh9Var) {
        q(c37Var);
        this.e.getClass();
        return dm5.n(oh9Var);
    }

    public final se6 l(c37 c37Var) {
        oha ohaVar;
        lo8 lo8Var;
        dv5 q;
        dv5 dv5Var;
        dv5 dv5Var2;
        dv5 q2;
        if (this.x && j(c37Var)) {
            v47 v47Var = this.h;
            v47Var.getClass();
            oha ohaVar2 = oha.b;
            lo8 lo8Var2 = lo8.b;
            oha ohaVar3 = v47Var.z;
            ohaVar3.getClass();
            lo8 lo8Var3 = v47Var.A;
            lo8Var3.getClass();
            if (!v47Var.y.isEmpty()) {
                dv5 dv5Var3 = v47Var.y;
                if (dv5Var3 == null) {
                    q2 = null;
                } else {
                    q2 = dv5.q(dv5Var3);
                }
                dv5Var2 = q2;
                dv5Var = null;
            } else {
                dv5 dv5Var4 = v47Var.x;
                if (dv5Var4 == null) {
                    q = null;
                } else {
                    q = dv5.q(dv5Var4);
                }
                dv5Var = q;
                dv5Var2 = null;
            }
            return bmh.c(new a37(ohaVar3, lo8Var3, dv5Var, dv5Var2, null));
        }
        this.e.getClass();
        Object obj = e37.c;
        e37 e37Var = this.k;
        a37 a37Var = e37Var.b;
        if (a37Var == null) {
            Bundle m = du2.m("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", true);
            oha ohaVar4 = oha.b;
            lo8 lo8Var4 = lo8.b;
            oha ohaVar5 = oha.b;
            ohaVar5.getClass();
            lo8 lo8Var5 = lo8.b;
            lo8Var5.getClass();
            a37 a37Var2 = new a37(ohaVar5, lo8Var5, null, null, m);
            e37Var.b = a37Var2;
            a37Var = a37Var2;
        }
        Bundle bundle = a37Var.e;
        if (bundle != null && bundle.getBoolean("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", false)) {
            if (c37Var.d) {
                ohaVar = a37.f;
                lo8Var = a37.h;
            } else {
                ohaVar = a37.g;
                lo8Var = a37.i;
            }
            return t7f.m0(bmh.c(new a37(ohaVar, lo8Var, null, null, null)), new ln6(this, c37Var, (byte) 5));
        }
        s(c37Var, a37Var);
        return bmh.c(a37Var);
    }

    public final su5 m(c37 c37Var) {
        q(c37Var);
        this.e.getClass();
        return bmh.c(new mia(-6));
    }

    public final void n(c37 c37Var) {
        q(c37Var);
        this.e.getClass();
    }

    public final mja o(c37 c37Var, oh9 oh9Var, final int i, final long j) {
        q(c37Var);
        this.e.getClass();
        return t7f.m0(dm5.n(oh9Var), new yy() {
            @Override
            public final se6 apply(Object obj) {
                return bmh.c(new d37((List) obj, i, j));
            }
        });
    }

    public final void p() {
        boolean z;
        cdg.f("MediaSessionImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + t7f.a + "] [" + oz6.b() + "]");
        synchronized (this.a) {
            if (this.v) {
                return;
            }
            this.v = true;
            a47 a47Var = this.d;
            in6 in6Var = a47Var.a;
            if (in6Var != null) {
                a47Var.removeCallbacks(in6Var);
                a47Var.a = null;
            }
            this.l.removeCallbacksAndMessages(null);
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            try {
            } catch (Exception e) {
                cdg.h("MediaSessionImpl", "Exception thrown while closing", e);
            }
            if (this.l.getLooper().getThread().isAlive()) {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                t7f.c0(this.l, new in6(this, atomicBoolean, countDownLatch, (byte) 15));
                z = countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                if (z && atomicBoolean.compareAndSet(false, true)) {
                    try {
                        this.h.n0();
                        this.g.T();
                        return;
                    } catch (RuntimeException e2) {
                        cdg.h("MediaSessionImpl", "Exception thrown during emergency main thread release fallback", e2);
                        return;
                    }
                }
            }
            z = false;
            if (z) {
            }
        }
    }

    public final c37 q(c37 c37Var) {
        c37 e;
        if (this.x && j(c37Var) && (e = e()) != null) {
            return e;
        }
        return c37Var;
    }

    public final void r() {
        long j = this.w;
        Handler handler = this.l;
        x37 x37Var = this.n;
        handler.removeCallbacks(x37Var);
        if (this.q && j > 0) {
            if (this.t.g() || this.t.f()) {
                handler.postDelayed(x37Var, j);
            }
        }
    }

    public final void s(c37 c37Var, a37 a37Var) {
        if (h(c37Var)) {
            a37Var.getClass();
            boolean z = true;
            this.x = true;
            dv5 dv5Var = a37Var.d;
            e37 e37Var = this.k;
            if (dv5Var == null) {
                d47 d47Var = e37Var.a;
                d47Var.t();
                dv5Var = d47Var.z;
            }
            boolean isEmpty = dv5Var.isEmpty();
            v47 v47Var = this.h;
            if (isEmpty) {
                dv5 dv5Var2 = a37Var.c;
                if (dv5Var2 == null) {
                    d47 d47Var2 = e37Var.a;
                    d47Var2.t();
                    dv5Var2 = d47Var2.y;
                }
                v47Var.x = dv5Var2;
            } else {
                v47Var.y = dv5Var;
                v47Var.p0();
            }
            oha ohaVar = a37Var.a;
            lo8 lo8Var = a37Var.b;
            if (v47Var.A.a(17) == lo8Var.a(17)) {
                z = false;
            }
            v47Var.z = ohaVar;
            v47Var.A = lo8Var;
            if (!v47Var.y.isEmpty()) {
                v47Var.p0();
            }
            d47 d47Var3 = v47Var.j;
            if (z) {
                d47Var3.t();
                v47Var.m0(new p47(v47Var, d47Var3.t, (byte) 0));
                return;
            }
            d47Var3.t();
            v47Var.q0(d47Var3.t);
        }
    }

    public final void t() {
        if (Looper.myLooper() == this.l.getLooper()) {
            return;
        }
        vce.b("Player callback method is called from a wrong thread. See javadoc of MediaSession for details.");
    }
}
