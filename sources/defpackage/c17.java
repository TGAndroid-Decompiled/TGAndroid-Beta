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
public final class c17 {
    public static final dfa B = new dfa(1);
    public static final okb C = j5f.a(new v40((byte) 5));
    public final Bundle A;
    public final Object a = new Object();
    public final Uri b;
    public final a17 c;
    public final z07 d;
    public final jpf e;
    public final Context f;
    public final w27 g;
    public final u17 h;
    public final String i;
    public final hfa j;
    public final d07 k;
    public final Handler l;
    public final ik0 m;
    public final w07 n;
    public final Handler o;
    public final boolean p;
    public final boolean q;
    public final ce9 r;
    public yk8 s;
    public cl8 t;
    public pr6 u;
    public boolean v;
    public final short w;
    public boolean x;
    public final ce9 y;
    public final ce9 z;

    public c17(d07 d07Var, Context context, String str, rk8 rk8Var, ce9 ce9Var, ce9 ce9Var2, ce9 ce9Var3, jpf jpfVar, Bundle bundle, Bundle bundle2, ik0 ik0Var) {
        ald.e("MediaSessionImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + jhc.a + "]");
        this.k = d07Var;
        this.f = context;
        this.i = str;
        this.y = ce9Var;
        this.z = ce9Var2;
        this.r = ce9Var3;
        this.e = jpfVar;
        this.A = bundle2;
        this.m = ik0Var;
        this.p = true;
        this.q = true;
        w27 w27Var = new w27(this);
        this.g = w27Var;
        this.o = new Handler(Looper.getMainLooper());
        Looper B0 = rk8Var.B0();
        Handler handler = new Handler(B0);
        this.l = handler;
        this.s = yk8.H;
        this.c = new a17(this, B0);
        this.d = new z07(this, B0);
        Uri build = new Uri.Builder().scheme("androidx").authority("media3.session").appendPath(str).build();
        this.b = build;
        u17 u17Var = new u17(this, build, handler, bundle, ce9Var, ce9Var2, zz6.f, zz6.h, bundle2);
        this.h = u17Var;
        this.j = new hfa(Process.myUid(), context.getPackageName(), w27Var, bundle, ((k07) u17Var.p.b).c.b);
        cl8 cl8Var = new cl8(rk8Var);
        this.t = cl8Var;
        jhc.X(handler, new tq6(this, cl8Var, (byte) 12));
        this.w = (short) 3000;
        this.n = new w07(this, (byte) 1);
        jhc.X(handler, new w07(this, (byte) 2));
    }

    public static boolean j(b07 b07Var) {
        if (b07Var != null && Objects.equals(b07Var.a.a.a, "com.android.systemui")) {
            return true;
        }
        return false;
    }

    public final boolean a(android.view.KeyEvent r8, boolean r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c17.a(android.view.KeyEvent, boolean, boolean):boolean");
    }

    public final bb6 b(b07 b07Var, hp6 hp6Var) {
        int i;
        bb6 bb6Var;
        w27 w27Var = this.g;
        try {
            hz0 S = w27Var.b.S(b07Var);
            if (S != null) {
                gda a = S.a(B);
                i = a.n;
                bb6Var = a;
            } else if (!g(b07Var)) {
                return ete.c(new dfa(-100));
            } else {
                i = 0;
                bb6Var = ete.c(new dfa(0));
            }
            a07 a07Var = b07Var.e;
            if (a07Var != null) {
                Bundle bundle = Bundle.EMPTY;
                a07Var.a(i, (eea) hp6Var.b);
            }
            return bb6Var;
        } catch (DeadObjectException unused) {
            w27Var.b.j0(b07Var);
            return ete.c(new dfa(-100));
        } catch (RemoteException e) {
            ald.g("MediaSessionImpl", "Exception in " + b07Var, e);
            return ete.c(new dfa(-1));
        }
    }

    public final void c(b07 b07Var, b17 b17Var) {
        int i;
        w27 w27Var = this.g;
        try {
            hz0 S = w27Var.b.S(b07Var);
            if (S != null) {
                i = S.d();
            } else if (g(b07Var)) {
                i = 0;
            } else {
                return;
            }
            a07 a07Var = b07Var.e;
            if (a07Var != null) {
                b17Var.e(a07Var, i);
            }
        } catch (DeadObjectException unused) {
            w27Var.b.j0(b07Var);
        } catch (RemoteException e) {
            ald.g("MediaSessionImpl", "Exception in " + b07Var, e);
        }
    }

    public final void d(b17 b17Var) {
        pr5 N = this.g.b.N();
        for (int i = 0; i < N.size(); i++) {
            c((b07) N.get(i), b17Var);
        }
        try {
            b17Var.e(this.h.l, 0);
        } catch (RemoteException e) {
            ald.d("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final b07 e() {
        t();
        pr5 N = this.g.b.N();
        for (int i = 0; i < N.size(); i++) {
            b07 b07Var = (b07) N.get(i);
            if (h(b07Var)) {
                return b07Var;
            }
        }
        return null;
    }

    public final void f(nk8 nk8Var) {
        this.c.a(false, false);
        d(new hp6(nk8Var, (byte) 4));
        try {
            k70 k70Var = this.h.l;
            cg3 cg3Var = this.s.s;
            k70Var.n();
        } catch (RemoteException e) {
            ald.d("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final boolean g(b07 b07Var) {
        if (!this.g.b.Y(b07Var) && !this.h.g.Y(b07Var)) {
            return false;
        }
        return true;
    }

    public final boolean h(b07 b07Var) {
        if (!Objects.equals(b07Var.a.a.a, this.f.getPackageName()) || b07Var.b == 0 || !new Bundle(b07Var.f).getBoolean("androidx.media3.session.MediaNotificationManager", false)) {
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

    public final bb6 k(b07 b07Var, ce9 ce9Var) {
        q(b07Var);
        this.e.getClass();
        return jpf.I(ce9Var);
    }

    public final bb6 l(b07 b07Var) {
        fea feaVar;
        nk8 nk8Var;
        pr5 q;
        pr5 pr5Var;
        pr5 pr5Var2;
        pr5 q2;
        if (this.x && j(b07Var)) {
            u17 u17Var = this.h;
            u17Var.getClass();
            fea feaVar2 = fea.b;
            nk8 nk8Var2 = nk8.b;
            fea feaVar3 = u17Var.z;
            feaVar3.getClass();
            nk8 nk8Var3 = u17Var.A;
            nk8Var3.getClass();
            if (!u17Var.y.isEmpty()) {
                pr5 pr5Var3 = u17Var.y;
                if (pr5Var3 == null) {
                    q2 = null;
                } else {
                    q2 = pr5.q(pr5Var3);
                }
                pr5Var2 = q2;
                pr5Var = null;
            } else {
                pr5 pr5Var4 = u17Var.x;
                if (pr5Var4 == null) {
                    q = null;
                } else {
                    q = pr5.q(pr5Var4);
                }
                pr5Var = q;
                pr5Var2 = null;
            }
            return ete.c(new zz6(feaVar3, nk8Var3, pr5Var, pr5Var2, null));
        }
        this.e.getClass();
        Object obj = d07.c;
        d07 d07Var = this.k;
        zz6 zz6Var = d07Var.b;
        if (zz6Var == null) {
            Bundle l = et2.l("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", true);
            fea feaVar4 = fea.b;
            nk8 nk8Var4 = nk8.b;
            fea feaVar5 = fea.b;
            feaVar5.getClass();
            nk8 nk8Var5 = nk8.b;
            nk8Var5.getClass();
            zz6 zz6Var2 = new zz6(feaVar5, nk8Var5, null, null, l);
            d07Var.b = zz6Var2;
            zz6Var = zz6Var2;
        }
        Bundle bundle = zz6Var.e;
        if (bundle != null && bundle.getBoolean("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", false)) {
            if (b07Var.d) {
                feaVar = zz6.f;
                nk8Var = zz6.h;
            } else {
                feaVar = zz6.g;
                nk8Var = zz6.i;
            }
            return jhc.h0(ete.c(new zz6(feaVar, nk8Var, null, null, null)), new xp6(this, b07Var, (byte) 1));
        }
        s(b07Var, zz6Var);
        return ete.c(zz6Var);
    }

    public final dr5 m(b07 b07Var) {
        q(b07Var);
        this.e.getClass();
        return ete.c(new dfa(-6));
    }

    public final void n(b07 b07Var) {
        q(b07Var);
        this.e.getClass();
    }

    public final dga o(b07 b07Var, ce9 ce9Var, final int i, final long j) {
        q(b07Var);
        this.e.getClass();
        return jhc.h0(jpf.I(ce9Var), new lx() {
            @Override
            public final bb6 apply(Object obj) {
                return ete.c(new c07((List) obj, i, j));
            }
        });
    }

    public final void p() {
        boolean z;
        ald.e("MediaSessionImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + jhc.a + "] [" + kw6.b() + "]");
        synchronized (this.a) {
            if (this.v) {
                return;
            }
            this.v = true;
            z07 z07Var = this.d;
            pk6 pk6Var = z07Var.a;
            if (pk6Var != null) {
                z07Var.removeCallbacks(pk6Var);
                z07Var.a = null;
            }
            this.l.removeCallbacksAndMessages(null);
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            try {
            } catch (Exception e) {
                ald.g("MediaSessionImpl", "Exception thrown while closing", e);
            }
            if (this.l.getLooper().getThread().isAlive()) {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                jhc.X(this.l, new pk6(this, atomicBoolean, countDownLatch, (byte) 9));
                z = countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                if (z && atomicBoolean.compareAndSet(false, true)) {
                    try {
                        this.h.n0();
                        this.g.T();
                        return;
                    } catch (RuntimeException e2) {
                        ald.g("MediaSessionImpl", "Exception thrown during emergency main thread release fallback", e2);
                        return;
                    }
                }
            }
            z = false;
            if (z) {
            }
        }
    }

    public final b07 q(b07 b07Var) {
        b07 e;
        if (this.x && j(b07Var) && (e = e()) != null) {
            return e;
        }
        return b07Var;
    }

    public final void r() {
        long j = this.w;
        Handler handler = this.l;
        w07 w07Var = this.n;
        handler.removeCallbacks(w07Var);
        if (this.q && j > 0) {
            if (this.t.g() || this.t.f()) {
                handler.postDelayed(w07Var, j);
            }
        }
    }

    public final void s(b07 b07Var, zz6 zz6Var) {
        if (h(b07Var)) {
            zz6Var.getClass();
            boolean z = true;
            this.x = true;
            pr5 pr5Var = zz6Var.d;
            d07 d07Var = this.k;
            if (pr5Var == null) {
                c17 c17Var = d07Var.a;
                c17Var.t();
                pr5Var = c17Var.z;
            }
            boolean isEmpty = pr5Var.isEmpty();
            u17 u17Var = this.h;
            if (isEmpty) {
                pr5 pr5Var2 = zz6Var.c;
                if (pr5Var2 == null) {
                    c17 c17Var2 = d07Var.a;
                    c17Var2.t();
                    pr5Var2 = c17Var2.y;
                }
                u17Var.x = pr5Var2;
            } else {
                u17Var.y = pr5Var;
                u17Var.p0();
            }
            fea feaVar = zz6Var.a;
            nk8 nk8Var = zz6Var.b;
            if (u17Var.A.a(17) == nk8Var.a(17)) {
                z = false;
            }
            u17Var.z = feaVar;
            u17Var.A = nk8Var;
            if (!u17Var.y.isEmpty()) {
                u17Var.p0();
            }
            c17 c17Var3 = u17Var.j;
            if (z) {
                c17Var3.t();
                u17Var.m0(new o17(u17Var, c17Var3.t, (byte) 0));
                return;
            }
            c17Var3.t();
            u17Var.q0(c17Var3.t);
        }
    }

    public final void t() {
        if (Looper.myLooper() == this.l.getLooper()) {
            return;
        }
        qmb.g("Player callback method is called from a wrong thread. See javadoc of MediaSession for details.");
    }
}
