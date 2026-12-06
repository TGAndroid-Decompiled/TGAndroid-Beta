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
public final class m27 {
    public static final lha B = new lha(1);
    public static final dnb C = g8f.a(new o50((byte) 5));
    public final Bundle A;
    public final Object a = new Object();
    public final Uri b;
    public final k27 c;
    public final j27 d;
    public final esf e;
    public final Context f;
    public final g47 g;
    public final e37 h;
    public final String i;
    public final pha j;
    public final n17 k;
    public final Handler l;
    public final cl0 m;
    public final g27 n;
    public final Handler o;
    public final boolean p;
    public final boolean q;
    public final ig9 r;
    public en8 s;
    public in8 t;
    public zs6 u;
    public boolean v;
    public final short w;
    public boolean x;
    public final ig9 y;
    public final ig9 z;

    public m27(n17 n17Var, Context context, String str, xm8 xm8Var, ig9 ig9Var, ig9 ig9Var2, ig9 ig9Var3, esf esfVar, Bundle bundle, Bundle bundle2, cl0 cl0Var) {
        vnd.e("MediaSessionImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + dkc.a + "]");
        this.k = n17Var;
        this.f = context;
        this.i = str;
        this.y = ig9Var;
        this.z = ig9Var2;
        this.r = ig9Var3;
        this.e = esfVar;
        this.A = bundle2;
        this.m = cl0Var;
        this.p = true;
        this.q = true;
        g47 g47Var = new g47(this);
        this.g = g47Var;
        this.o = new Handler(Looper.getMainLooper());
        Looper B0 = xm8Var.B0();
        Handler handler = new Handler(B0);
        this.l = handler;
        this.s = en8.H;
        this.c = new k27(this, B0);
        this.d = new j27(this, B0);
        Uri build = new Uri.Builder().scheme("androidx").authority("media3.session").appendPath(str).build();
        this.b = build;
        e37 e37Var = new e37(this, build, handler, bundle, ig9Var, ig9Var2, j17.f, j17.h, bundle2);
        this.h = e37Var;
        this.j = new pha(Process.myUid(), context.getPackageName(), g47Var, bundle, ((u17) e37Var.p.b).c.b);
        in8 in8Var = new in8(xm8Var);
        this.t = in8Var;
        dkc.X(handler, new qq6(this, in8Var, (byte) 14));
        this.w = (short) 3000;
        this.n = new g27(this, (byte) 1);
        dkc.X(handler, new g27(this, (byte) 2));
    }

    public static boolean j(l17 l17Var) {
        if (l17Var != null && Objects.equals(l17Var.a.a.a, "com.android.systemui")) {
            return true;
        }
        return false;
    }

    public final boolean a(android.view.KeyEvent r8, boolean r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m27.a(android.view.KeyEvent, boolean, boolean):boolean");
    }

    public final lc6 b(l17 l17Var, sq6 sq6Var) {
        int i;
        lc6 lc6Var;
        g47 g47Var = this.g;
        try {
            zz0 S = g47Var.b.S(l17Var);
            if (S != null) {
                ofa a = S.a(B);
                i = a.n;
                lc6Var = a;
            } else if (!g(l17Var)) {
                return yve.c(new lha(-100));
            } else {
                i = 0;
                lc6Var = yve.c(new lha(0));
            }
            k17 k17Var = l17Var.e;
            if (k17Var != null) {
                Bundle bundle = Bundle.EMPTY;
                k17Var.a(i, (mga) sq6Var.b);
            }
            return lc6Var;
        } catch (DeadObjectException unused) {
            g47Var.b.j0(l17Var);
            return yve.c(new lha(-100));
        } catch (RemoteException e) {
            vnd.g("MediaSessionImpl", "Exception in " + l17Var, e);
            return yve.c(new lha(-1));
        }
    }

    public final void c(l17 l17Var, l27 l27Var) {
        int i;
        g47 g47Var = this.g;
        try {
            zz0 S = g47Var.b.S(l17Var);
            if (S != null) {
                i = S.d();
            } else if (g(l17Var)) {
                i = 0;
            } else {
                return;
            }
            k17 k17Var = l17Var.e;
            if (k17Var != null) {
                l27Var.b(k17Var, i);
            }
        } catch (DeadObjectException unused) {
            g47Var.b.j0(l17Var);
        } catch (RemoteException e) {
            vnd.g("MediaSessionImpl", "Exception in " + l17Var, e);
        }
    }

    public final void d(l27 l27Var) {
        ys5 M = this.g.b.M();
        for (int i = 0; i < M.size(); i++) {
            c((l17) M.get(i), l27Var);
        }
        try {
            l27Var.b(this.h.l, 0);
        } catch (RemoteException e) {
            vnd.d("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final l17 e() {
        t();
        ys5 M = this.g.b.M();
        for (int i = 0; i < M.size(); i++) {
            l17 l17Var = (l17) M.get(i);
            if (h(l17Var)) {
                return l17Var;
            }
        }
        return null;
    }

    public final void f(tm8 tm8Var) {
        this.c.a(false, false);
        d(new sq6(tm8Var, (byte) 4));
        try {
            d80 d80Var = this.h.l;
            bh3 bh3Var = this.s.s;
            d80Var.n();
        } catch (RemoteException e) {
            vnd.d("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final boolean g(l17 l17Var) {
        if (!this.g.b.Y(l17Var) && !this.h.g.Y(l17Var)) {
            return false;
        }
        return true;
    }

    public final boolean h(l17 l17Var) {
        if (!Objects.equals(l17Var.a.a.a, this.f.getPackageName()) || l17Var.b == 0 || !new Bundle(l17Var.f).getBoolean("androidx.media3.session.MediaNotificationManager", false)) {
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

    public final lc6 k(l17 l17Var, ig9 ig9Var) {
        q(l17Var);
        this.e.getClass();
        return esf.H(ig9Var);
    }

    public final lc6 l(l17 l17Var) {
        nga ngaVar;
        tm8 tm8Var;
        ys5 q;
        ys5 ys5Var;
        ys5 ys5Var2;
        ys5 q2;
        if (this.x && j(l17Var)) {
            e37 e37Var = this.h;
            e37Var.getClass();
            nga ngaVar2 = nga.b;
            tm8 tm8Var2 = tm8.b;
            nga ngaVar3 = e37Var.z;
            ngaVar3.getClass();
            tm8 tm8Var3 = e37Var.A;
            tm8Var3.getClass();
            if (!e37Var.y.isEmpty()) {
                ys5 ys5Var3 = e37Var.y;
                if (ys5Var3 == null) {
                    q2 = null;
                } else {
                    q2 = ys5.q(ys5Var3);
                }
                ys5Var2 = q2;
                ys5Var = null;
            } else {
                ys5 ys5Var4 = e37Var.x;
                if (ys5Var4 == null) {
                    q = null;
                } else {
                    q = ys5.q(ys5Var4);
                }
                ys5Var = q;
                ys5Var2 = null;
            }
            return yve.c(new j17(ngaVar3, tm8Var3, ys5Var, ys5Var2, null));
        }
        this.e.getClass();
        Object obj = n17.c;
        n17 n17Var = this.k;
        j17 j17Var = n17Var.b;
        if (j17Var == null) {
            Bundle k = gu2.k("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", true);
            nga ngaVar4 = nga.b;
            tm8 tm8Var4 = tm8.b;
            nga ngaVar5 = nga.b;
            ngaVar5.getClass();
            tm8 tm8Var5 = tm8.b;
            tm8Var5.getClass();
            j17 j17Var2 = new j17(ngaVar5, tm8Var5, null, null, k);
            n17Var.b = j17Var2;
            j17Var = j17Var2;
        }
        Bundle bundle = j17Var.e;
        if (bundle != null && bundle.getBoolean("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", false)) {
            if (l17Var.d) {
                ngaVar = j17.f;
                tm8Var = j17.h;
            } else {
                ngaVar = j17.g;
                tm8Var = j17.i;
            }
            return dkc.h0(yve.c(new j17(ngaVar, tm8Var, null, null, null)), new ir6(this, l17Var, (byte) 1));
        }
        s(l17Var, j17Var);
        return yve.c(j17Var);
    }

    public final ms5 m(l17 l17Var) {
        q(l17Var);
        this.e.getClass();
        return yve.c(new lha(-6));
    }

    public final void n(l17 l17Var) {
        q(l17Var);
        this.e.getClass();
    }

    public final lia o(l17 l17Var, ig9 ig9Var, final int i, final long j) {
        q(l17Var);
        this.e.getClass();
        return dkc.h0(esf.H(ig9Var), new fy() {
            @Override
            public final lc6 apply(Object obj) {
                return yve.c(new m17((List) obj, i, j));
            }
        });
    }

    public final void p() {
        boolean z;
        vnd.e("MediaSessionImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + dkc.a + "] [" + ux6.b() + "]");
        synchronized (this.a) {
            if (this.v) {
                return;
            }
            this.v = true;
            j27 j27Var = this.d;
            ql6 ql6Var = j27Var.a;
            if (ql6Var != null) {
                j27Var.removeCallbacks(ql6Var);
                j27Var.a = null;
            }
            this.l.removeCallbacksAndMessages(null);
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            try {
            } catch (Exception e) {
                vnd.g("MediaSessionImpl", "Exception thrown while closing", e);
            }
            if (this.l.getLooper().getThread().isAlive()) {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                dkc.X(this.l, new ql6(this, atomicBoolean, countDownLatch, (byte) 10));
                z = countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                if (z && atomicBoolean.compareAndSet(false, true)) {
                    try {
                        this.h.n0();
                        this.g.T();
                        return;
                    } catch (RuntimeException e2) {
                        vnd.g("MediaSessionImpl", "Exception thrown during emergency main thread release fallback", e2);
                        return;
                    }
                }
            }
            z = false;
            if (z) {
            }
        }
    }

    public final l17 q(l17 l17Var) {
        l17 e;
        if (this.x && j(l17Var) && (e = e()) != null) {
            return e;
        }
        return l17Var;
    }

    public final void r() {
        long j = this.w;
        Handler handler = this.l;
        g27 g27Var = this.n;
        handler.removeCallbacks(g27Var);
        if (this.q && j > 0) {
            if (this.t.g() || this.t.e()) {
                handler.postDelayed(g27Var, j);
            }
        }
    }

    public final void s(l17 l17Var, j17 j17Var) {
        if (h(l17Var)) {
            j17Var.getClass();
            boolean z = true;
            this.x = true;
            ys5 ys5Var = j17Var.d;
            n17 n17Var = this.k;
            if (ys5Var == null) {
                m27 m27Var = n17Var.a;
                m27Var.t();
                ys5Var = m27Var.z;
            }
            boolean isEmpty = ys5Var.isEmpty();
            e37 e37Var = this.h;
            if (isEmpty) {
                ys5 ys5Var2 = j17Var.c;
                if (ys5Var2 == null) {
                    m27 m27Var2 = n17Var.a;
                    m27Var2.t();
                    ys5Var2 = m27Var2.y;
                }
                e37Var.x = ys5Var2;
            } else {
                e37Var.y = ys5Var;
                e37Var.p0();
            }
            nga ngaVar = j17Var.a;
            tm8 tm8Var = j17Var.b;
            if (e37Var.A.a(17) == tm8Var.a(17)) {
                z = false;
            }
            e37Var.z = ngaVar;
            e37Var.A = tm8Var;
            if (!e37Var.y.isEmpty()) {
                e37Var.p0();
            }
            m27 m27Var3 = e37Var.j;
            if (z) {
                m27Var3.t();
                e37Var.m0(new y27(e37Var, m27Var3.t, (byte) 0));
                return;
            }
            m27Var3.t();
            e37Var.q0(m27Var3.t);
        }
    }

    public final void t() {
        if (Looper.myLooper() == this.l.getLooper()) {
            return;
        }
        fpb.c("Player callback method is called from a wrong thread. See javadoc of MediaSession for details.");
    }
}
