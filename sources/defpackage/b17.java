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
public final class b17 {
    public static final afa B = new afa(1);
    public static final lkb C = g5f.a(new v40((byte) 5));
    public final Bundle A;
    public final Object a = new Object();
    public final Uri b;
    public final z07 c;
    public final y07 d;
    public final gpf e;
    public final Context f;
    public final v27 g;
    public final t17 h;
    public final String i;
    public final efa j;
    public final c07 k;
    public final Handler l;
    public final ik0 m;
    public final v07 n;
    public final Handler o;
    public final boolean p;
    public final boolean q;
    public final zd9 r;
    public wk8 s;
    public al8 t;
    public or6 u;
    public boolean v;
    public final short w;
    public boolean x;
    public final zd9 y;
    public final zd9 z;

    public b17(c07 c07Var, Context context, String str, pk8 pk8Var, zd9 zd9Var, zd9 zd9Var2, zd9 zd9Var3, gpf gpfVar, Bundle bundle, Bundle bundle2, ik0 ik0Var) {
        xkd.e("MediaSessionImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + ghc.a + "]");
        this.k = c07Var;
        this.f = context;
        this.i = str;
        this.y = zd9Var;
        this.z = zd9Var2;
        this.r = zd9Var3;
        this.e = gpfVar;
        this.A = bundle2;
        this.m = ik0Var;
        this.p = true;
        this.q = true;
        v27 v27Var = new v27(this);
        this.g = v27Var;
        this.o = new Handler(Looper.getMainLooper());
        Looper B0 = pk8Var.B0();
        Handler handler = new Handler(B0);
        this.l = handler;
        this.s = wk8.H;
        this.c = new z07(this, B0);
        this.d = new y07(this, B0);
        Uri build = new Uri.Builder().scheme("androidx").authority("media3.session").appendPath(str).build();
        this.b = build;
        t17 t17Var = new t17(this, build, handler, bundle, zd9Var, zd9Var2, yz6.f, yz6.h, bundle2);
        this.h = t17Var;
        this.j = new efa(Process.myUid(), context.getPackageName(), v27Var, bundle, ((j07) t17Var.p.b).c.b);
        al8 al8Var = new al8(pk8Var);
        this.t = al8Var;
        ghc.X(handler, new sq6(this, al8Var, (byte) 12));
        this.w = (short) 3000;
        this.n = new v07(this, (byte) 1);
        ghc.X(handler, new v07(this, (byte) 2));
    }

    public static boolean j(a07 a07Var) {
        if (a07Var != null && Objects.equals(a07Var.a.a.a, "com.android.systemui")) {
            return true;
        }
        return false;
    }

    public final boolean a(android.view.KeyEvent r8, boolean r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b17.a(android.view.KeyEvent, boolean, boolean):boolean");
    }

    public final bb6 b(a07 a07Var, gp6 gp6Var) {
        int i;
        bb6 bb6Var;
        v27 v27Var = this.g;
        try {
            hz0 S = v27Var.b.S(a07Var);
            if (S != null) {
                dda a = S.a(B);
                i = a.n;
                bb6Var = a;
            } else if (!g(a07Var)) {
                return bte.c(new afa(-100));
            } else {
                i = 0;
                bb6Var = bte.c(new afa(0));
            }
            zz6 zz6Var = a07Var.e;
            if (zz6Var != null) {
                Bundle bundle = Bundle.EMPTY;
                zz6Var.a(i, (bea) gp6Var.b);
            }
            return bb6Var;
        } catch (DeadObjectException unused) {
            v27Var.b.j0(a07Var);
            return bte.c(new afa(-100));
        } catch (RemoteException e) {
            xkd.g("MediaSessionImpl", "Exception in " + a07Var, e);
            return bte.c(new afa(-1));
        }
    }

    public final void c(a07 a07Var, a17 a17Var) {
        int i;
        v27 v27Var = this.g;
        try {
            hz0 S = v27Var.b.S(a07Var);
            if (S != null) {
                i = S.d();
            } else if (g(a07Var)) {
                i = 0;
            } else {
                return;
            }
            zz6 zz6Var = a07Var.e;
            if (zz6Var != null) {
                a17Var.e(zz6Var, i);
            }
        } catch (DeadObjectException unused) {
            v27Var.b.j0(a07Var);
        } catch (RemoteException e) {
            xkd.g("MediaSessionImpl", "Exception in " + a07Var, e);
        }
    }

    public final void d(a17 a17Var) {
        or5 N = this.g.b.N();
        for (int i = 0; i < N.size(); i++) {
            c((a07) N.get(i), a17Var);
        }
        try {
            a17Var.e(this.h.l, 0);
        } catch (RemoteException e) {
            xkd.d("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final a07 e() {
        t();
        or5 N = this.g.b.N();
        for (int i = 0; i < N.size(); i++) {
            a07 a07Var = (a07) N.get(i);
            if (h(a07Var)) {
                return a07Var;
            }
        }
        return null;
    }

    public final void f(lk8 lk8Var) {
        this.c.a(false, false);
        d(new gp6(lk8Var, (byte) 4));
        try {
            k70 k70Var = this.h.l;
            cg3 cg3Var = this.s.s;
            k70Var.n();
        } catch (RemoteException e) {
            xkd.d("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final boolean g(a07 a07Var) {
        if (!this.g.b.Y(a07Var) && !this.h.g.Y(a07Var)) {
            return false;
        }
        return true;
    }

    public final boolean h(a07 a07Var) {
        if (!Objects.equals(a07Var.a.a.a, this.f.getPackageName()) || a07Var.b == 0 || !new Bundle(a07Var.f).getBoolean("androidx.media3.session.MediaNotificationManager", false)) {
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

    public final bb6 k(a07 a07Var, zd9 zd9Var) {
        q(a07Var);
        this.e.getClass();
        return gpf.I(zd9Var);
    }

    public final bb6 l(a07 a07Var) {
        cea ceaVar;
        lk8 lk8Var;
        or5 q;
        or5 or5Var;
        or5 or5Var2;
        or5 q2;
        if (this.x && j(a07Var)) {
            t17 t17Var = this.h;
            t17Var.getClass();
            cea ceaVar2 = cea.b;
            lk8 lk8Var2 = lk8.b;
            cea ceaVar3 = t17Var.z;
            ceaVar3.getClass();
            lk8 lk8Var3 = t17Var.A;
            lk8Var3.getClass();
            if (!t17Var.y.isEmpty()) {
                or5 or5Var3 = t17Var.y;
                if (or5Var3 == null) {
                    q2 = null;
                } else {
                    q2 = or5.q(or5Var3);
                }
                or5Var2 = q2;
                or5Var = null;
            } else {
                or5 or5Var4 = t17Var.x;
                if (or5Var4 == null) {
                    q = null;
                } else {
                    q = or5.q(or5Var4);
                }
                or5Var = q;
                or5Var2 = null;
            }
            return bte.c(new yz6(ceaVar3, lk8Var3, or5Var, or5Var2, null));
        }
        this.e.getClass();
        Object obj = c07.c;
        c07 c07Var = this.k;
        yz6 yz6Var = c07Var.b;
        if (yz6Var == null) {
            Bundle l = et2.l("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", true);
            cea ceaVar4 = cea.b;
            lk8 lk8Var4 = lk8.b;
            cea ceaVar5 = cea.b;
            ceaVar5.getClass();
            lk8 lk8Var5 = lk8.b;
            lk8Var5.getClass();
            yz6 yz6Var2 = new yz6(ceaVar5, lk8Var5, null, null, l);
            c07Var.b = yz6Var2;
            yz6Var = yz6Var2;
        }
        Bundle bundle = yz6Var.e;
        if (bundle != null && bundle.getBoolean("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", false)) {
            if (a07Var.d) {
                ceaVar = yz6.f;
                lk8Var = yz6.h;
            } else {
                ceaVar = yz6.g;
                lk8Var = yz6.i;
            }
            return ghc.h0(bte.c(new yz6(ceaVar, lk8Var, null, null, null)), new wp6(this, a07Var, (byte) 1));
        }
        s(a07Var, yz6Var);
        return bte.c(yz6Var);
    }

    public final cr5 m(a07 a07Var) {
        q(a07Var);
        this.e.getClass();
        return bte.c(new afa(-6));
    }

    public final void n(a07 a07Var) {
        q(a07Var);
        this.e.getClass();
    }

    public final aga o(a07 a07Var, zd9 zd9Var, final int i, final long j) {
        q(a07Var);
        this.e.getClass();
        return ghc.h0(gpf.I(zd9Var), new lx() {
            @Override
            public final bb6 apply(Object obj) {
                return bte.c(new b07((List) obj, i, j));
            }
        });
    }

    public final void p() {
        boolean z;
        xkd.e("MediaSessionImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + ghc.a + "] [" + jw6.b() + "]");
        synchronized (this.a) {
            if (this.v) {
                return;
            }
            this.v = true;
            y07 y07Var = this.d;
            ok6 ok6Var = y07Var.a;
            if (ok6Var != null) {
                y07Var.removeCallbacks(ok6Var);
                y07Var.a = null;
            }
            this.l.removeCallbacksAndMessages(null);
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            try {
            } catch (Exception e) {
                xkd.g("MediaSessionImpl", "Exception thrown while closing", e);
            }
            if (this.l.getLooper().getThread().isAlive()) {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                ghc.X(this.l, new ok6(this, atomicBoolean, countDownLatch, (byte) 9));
                z = countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                if (z && atomicBoolean.compareAndSet(false, true)) {
                    try {
                        this.h.n0();
                        this.g.T();
                        return;
                    } catch (RuntimeException e2) {
                        xkd.g("MediaSessionImpl", "Exception thrown during emergency main thread release fallback", e2);
                        return;
                    }
                }
            }
            z = false;
            if (z) {
            }
        }
    }

    public final a07 q(a07 a07Var) {
        a07 e;
        if (this.x && j(a07Var) && (e = e()) != null) {
            return e;
        }
        return a07Var;
    }

    public final void r() {
        long j = this.w;
        Handler handler = this.l;
        v07 v07Var = this.n;
        handler.removeCallbacks(v07Var);
        if (this.q && j > 0) {
            if (this.t.g() || this.t.f()) {
                handler.postDelayed(v07Var, j);
            }
        }
    }

    public final void s(a07 a07Var, yz6 yz6Var) {
        if (h(a07Var)) {
            yz6Var.getClass();
            boolean z = true;
            this.x = true;
            or5 or5Var = yz6Var.d;
            c07 c07Var = this.k;
            if (or5Var == null) {
                b17 b17Var = c07Var.a;
                b17Var.t();
                or5Var = b17Var.z;
            }
            boolean isEmpty = or5Var.isEmpty();
            t17 t17Var = this.h;
            if (isEmpty) {
                or5 or5Var2 = yz6Var.c;
                if (or5Var2 == null) {
                    b17 b17Var2 = c07Var.a;
                    b17Var2.t();
                    or5Var2 = b17Var2.y;
                }
                t17Var.x = or5Var2;
            } else {
                t17Var.y = or5Var;
                t17Var.p0();
            }
            cea ceaVar = yz6Var.a;
            lk8 lk8Var = yz6Var.b;
            if (t17Var.A.a(17) == lk8Var.a(17)) {
                z = false;
            }
            t17Var.z = ceaVar;
            t17Var.A = lk8Var;
            if (!t17Var.y.isEmpty()) {
                t17Var.p0();
            }
            b17 b17Var3 = t17Var.j;
            if (z) {
                b17Var3.t();
                t17Var.m0(new n17(t17Var, b17Var3.t, (byte) 0));
                return;
            }
            b17Var3.t();
            t17Var.q0(b17Var3.t);
        }
    }

    public final void t() {
        if (Looper.myLooper() == this.l.getLooper()) {
            return;
        }
        nmb.g("Player callback method is called from a wrong thread. See javadoc of MediaSession for details.");
    }
}
