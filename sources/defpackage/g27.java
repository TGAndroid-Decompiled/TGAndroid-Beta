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
public final class g27 {
    public static final aha B = new aha(1);
    public static final vmb C = b8f.a(new j50((byte) 5));
    public final Bundle A;
    public final Object a = new Object();
    public final Uri b;
    public final e27 c;
    public final d27 d;
    public final yrf e;
    public final Context f;
    public final a47 g;
    public final y27 h;
    public final String i;
    public final eha j;
    public final h17 k;
    public final Handler l;
    public final wk0 m;
    public final a27 n;
    public final Handler o;
    public final boolean p;
    public final boolean q;
    public final yf9 r;
    public xm8 s;
    public bn8 t;
    public ts6 u;
    public boolean v;
    public final short w;
    public boolean x;
    public final yf9 y;
    public final yf9 z;

    public g27(h17 h17Var, Context context, String str, qm8 qm8Var, yf9 yf9Var, yf9 yf9Var2, yf9 yf9Var3, yrf yrfVar, Bundle bundle, Bundle bundle2, wk0 wk0Var) {
        qnd.e("MediaSessionImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + wjc.a + "]");
        this.k = h17Var;
        this.f = context;
        this.i = str;
        this.y = yf9Var;
        this.z = yf9Var2;
        this.r = yf9Var3;
        this.e = yrfVar;
        this.A = bundle2;
        this.m = wk0Var;
        this.p = true;
        this.q = true;
        a47 a47Var = new a47(this);
        this.g = a47Var;
        this.o = new Handler(Looper.getMainLooper());
        Looper B0 = qm8Var.B0();
        Handler handler = new Handler(B0);
        this.l = handler;
        this.s = xm8.H;
        this.c = new e27(this, B0);
        this.d = new d27(this, B0);
        Uri build = new Uri.Builder().scheme("androidx").authority("media3.session").appendPath(str).build();
        this.b = build;
        y27 y27Var = new y27(this, build, handler, bundle, yf9Var, yf9Var2, d17.f, d17.h, bundle2);
        this.h = y27Var;
        this.j = new eha(Process.myUid(), context.getPackageName(), a47Var, bundle, ((o17) y27Var.p.b).c.b);
        bn8 bn8Var = new bn8(qm8Var);
        this.t = bn8Var;
        wjc.X(handler, new kq6(this, bn8Var, (byte) 14));
        this.w = (short) 3000;
        this.n = new a27(this, (byte) 1);
        wjc.X(handler, new a27(this, (byte) 2));
    }

    public static boolean j(f17 f17Var) {
        if (f17Var != null && Objects.equals(f17Var.a.a.a, "com.android.systemui")) {
            return true;
        }
        return false;
    }

    public final boolean a(android.view.KeyEvent r8, boolean r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g27.a(android.view.KeyEvent, boolean, boolean):boolean");
    }

    public final gc6 b(f17 f17Var, mq6 mq6Var) {
        int i;
        gc6 gc6Var;
        a47 a47Var = this.g;
        try {
            uz0 S = a47Var.b.S(f17Var);
            if (S != null) {
                dfa a = S.a(B);
                i = a.n;
                gc6Var = a;
            } else if (!g(f17Var)) {
                return tve.c(new aha(-100));
            } else {
                i = 0;
                gc6Var = tve.c(new aha(0));
            }
            e17 e17Var = f17Var.e;
            if (e17Var != null) {
                Bundle bundle = Bundle.EMPTY;
                e17Var.a(i, (bga) mq6Var.b);
            }
            return gc6Var;
        } catch (DeadObjectException unused) {
            a47Var.b.k0(f17Var);
            return tve.c(new aha(-100));
        } catch (RemoteException e) {
            qnd.g("MediaSessionImpl", "Exception in " + f17Var, e);
            return tve.c(new aha(-1));
        }
    }

    public final void c(f17 f17Var, f27 f27Var) {
        int i;
        a47 a47Var = this.g;
        try {
            uz0 S = a47Var.b.S(f17Var);
            if (S != null) {
                i = S.d();
            } else if (g(f17Var)) {
                i = 0;
            } else {
                return;
            }
            e17 e17Var = f17Var.e;
            if (e17Var != null) {
                f27Var.b(e17Var, i);
            }
        } catch (DeadObjectException unused) {
            a47Var.b.k0(f17Var);
        } catch (RemoteException e) {
            qnd.g("MediaSessionImpl", "Exception in " + f17Var, e);
        }
    }

    public final void d(f27 f27Var) {
        rs5 N = this.g.b.N();
        for (int i = 0; i < N.size(); i++) {
            c((f17) N.get(i), f27Var);
        }
        try {
            f27Var.b(this.h.l, 0);
        } catch (RemoteException e) {
            qnd.d("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final f17 e() {
        t();
        rs5 N = this.g.b.N();
        for (int i = 0; i < N.size(); i++) {
            f17 f17Var = (f17) N.get(i);
            if (h(f17Var)) {
                return f17Var;
            }
        }
        return null;
    }

    public final void f(mm8 mm8Var) {
        this.c.a(false, false);
        d(new mq6(mm8Var, (byte) 4));
        try {
            y70 y70Var = this.h.l;
            vg3 vg3Var = this.s.s;
            y70Var.n();
        } catch (RemoteException e) {
            qnd.d("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final boolean g(f17 f17Var) {
        if (!this.g.b.Y(f17Var) && !this.h.g.Y(f17Var)) {
            return false;
        }
        return true;
    }

    public final boolean h(f17 f17Var) {
        if (!Objects.equals(f17Var.a.a.a, this.f.getPackageName()) || f17Var.b == 0 || !new Bundle(f17Var.f).getBoolean("androidx.media3.session.MediaNotificationManager", false)) {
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

    public final gc6 k(f17 f17Var, yf9 yf9Var) {
        q(f17Var);
        this.e.getClass();
        return yrf.H(yf9Var);
    }

    public final gc6 l(f17 f17Var) {
        cga cgaVar;
        mm8 mm8Var;
        rs5 q;
        rs5 rs5Var;
        rs5 rs5Var2;
        rs5 q2;
        if (this.x && j(f17Var)) {
            y27 y27Var = this.h;
            y27Var.getClass();
            cga cgaVar2 = cga.b;
            mm8 mm8Var2 = mm8.b;
            cga cgaVar3 = y27Var.z;
            cgaVar3.getClass();
            mm8 mm8Var3 = y27Var.A;
            mm8Var3.getClass();
            if (!y27Var.y.isEmpty()) {
                rs5 rs5Var3 = y27Var.y;
                if (rs5Var3 == null) {
                    q2 = null;
                } else {
                    q2 = rs5.q(rs5Var3);
                }
                rs5Var2 = q2;
                rs5Var = null;
            } else {
                rs5 rs5Var4 = y27Var.x;
                if (rs5Var4 == null) {
                    q = null;
                } else {
                    q = rs5.q(rs5Var4);
                }
                rs5Var = q;
                rs5Var2 = null;
            }
            return tve.c(new d17(cgaVar3, mm8Var3, rs5Var, rs5Var2, null));
        }
        this.e.getClass();
        Object obj = h17.c;
        h17 h17Var = this.k;
        d17 d17Var = h17Var.b;
        if (d17Var == null) {
            Bundle l = zt2.l("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", true);
            cga cgaVar4 = cga.b;
            mm8 mm8Var4 = mm8.b;
            cga cgaVar5 = cga.b;
            cgaVar5.getClass();
            mm8 mm8Var5 = mm8.b;
            mm8Var5.getClass();
            d17 d17Var2 = new d17(cgaVar5, mm8Var5, null, null, l);
            h17Var.b = d17Var2;
            d17Var = d17Var2;
        }
        Bundle bundle = d17Var.e;
        if (bundle != null && bundle.getBoolean("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", false)) {
            if (f17Var.d) {
                cgaVar = d17.f;
                mm8Var = d17.h;
            } else {
                cgaVar = d17.g;
                mm8Var = d17.i;
            }
            return wjc.h0(tve.c(new d17(cgaVar, mm8Var, null, null, null)), new cr6(this, f17Var, (byte) 1));
        }
        s(f17Var, d17Var);
        return tve.c(d17Var);
    }

    public final fs5 m(f17 f17Var) {
        q(f17Var);
        this.e.getClass();
        return tve.c(new aha(-6));
    }

    public final void n(f17 f17Var) {
        q(f17Var);
        this.e.getClass();
    }

    public final aia o(f17 f17Var, yf9 yf9Var, final int i, final long j) {
        q(f17Var);
        this.e.getClass();
        return wjc.h0(yrf.H(yf9Var), new zx() {
            @Override
            public final gc6 apply(Object obj) {
                return tve.c(new g17((List) obj, i, j));
            }
        });
    }

    public final void p() {
        boolean z;
        qnd.e("MediaSessionImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + wjc.a + "] [" + ox6.b() + "]");
        synchronized (this.a) {
            if (this.v) {
                return;
            }
            this.v = true;
            d27 d27Var = this.d;
            ll6 ll6Var = d27Var.a;
            if (ll6Var != null) {
                d27Var.removeCallbacks(ll6Var);
                d27Var.a = null;
            }
            this.l.removeCallbacksAndMessages(null);
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            try {
            } catch (Exception e) {
                qnd.g("MediaSessionImpl", "Exception thrown while closing", e);
            }
            if (this.l.getLooper().getThread().isAlive()) {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                wjc.X(this.l, new ll6(this, atomicBoolean, countDownLatch, (byte) 10));
                z = countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                if (z && atomicBoolean.compareAndSet(false, true)) {
                    try {
                        this.h.n0();
                        this.g.T();
                        return;
                    } catch (RuntimeException e2) {
                        qnd.g("MediaSessionImpl", "Exception thrown during emergency main thread release fallback", e2);
                        return;
                    }
                }
            }
            z = false;
            if (z) {
            }
        }
    }

    public final f17 q(f17 f17Var) {
        f17 e;
        if (this.x && j(f17Var) && (e = e()) != null) {
            return e;
        }
        return f17Var;
    }

    public final void r() {
        long j = this.w;
        Handler handler = this.l;
        a27 a27Var = this.n;
        handler.removeCallbacks(a27Var);
        if (this.q && j > 0) {
            if (this.t.g() || this.t.f()) {
                handler.postDelayed(a27Var, j);
            }
        }
    }

    public final void s(f17 f17Var, d17 d17Var) {
        if (h(f17Var)) {
            d17Var.getClass();
            boolean z = true;
            this.x = true;
            rs5 rs5Var = d17Var.d;
            h17 h17Var = this.k;
            if (rs5Var == null) {
                g27 g27Var = h17Var.a;
                g27Var.t();
                rs5Var = g27Var.z;
            }
            boolean isEmpty = rs5Var.isEmpty();
            y27 y27Var = this.h;
            if (isEmpty) {
                rs5 rs5Var2 = d17Var.c;
                if (rs5Var2 == null) {
                    g27 g27Var2 = h17Var.a;
                    g27Var2.t();
                    rs5Var2 = g27Var2.y;
                }
                y27Var.x = rs5Var2;
            } else {
                y27Var.y = rs5Var;
                y27Var.p0();
            }
            cga cgaVar = d17Var.a;
            mm8 mm8Var = d17Var.b;
            if (y27Var.A.a(17) == mm8Var.a(17)) {
                z = false;
            }
            y27Var.z = cgaVar;
            y27Var.A = mm8Var;
            if (!y27Var.y.isEmpty()) {
                y27Var.p0();
            }
            g27 g27Var3 = y27Var.j;
            if (z) {
                g27Var3.t();
                y27Var.m0(new s27(y27Var, g27Var3.t, (byte) 0));
                return;
            }
            g27Var3.t();
            y27Var.q0(g27Var3.t);
        }
    }

    public final void t() {
        if (Looper.myLooper() == this.l.getLooper()) {
            return;
        }
        xob.c("Player callback method is called from a wrong thread. See javadoc of MediaSession for details.");
    }
}
