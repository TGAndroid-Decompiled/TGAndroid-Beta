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
    public static final mja B = new mja(1);
    public static final npb C = xaf.a(new u50((byte) 5));
    public final Bundle A;
    public final Object a = new Object();
    public final Uri b;
    public final b47 c;
    public final a47 d;
    public final suf e;
    public final Context f;
    public final w57 g;
    public final u47 h;
    public final String i;
    public final qja j;
    public final c37 k;
    public final Handler l;
    public final il0 m;
    public final w37 n;
    public final Handler o;
    public final boolean p;
    public final boolean q;
    public final ii9 r;
    public ep8 s;
    public ip8 t;
    public pu6 u;
    public boolean v;
    public final short w;
    public boolean x;
    public final ii9 y;
    public final ii9 z;

    public d47(c37 c37Var, Context context, String str, xo8 xo8Var, ii9 ii9Var, ii9 ii9Var2, ii9 ii9Var3, suf sufVar, Bundle bundle, Bundle bundle2, il0 il0Var) {
        jqd.e("MediaSessionImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + nmc.a + "]");
        this.k = c37Var;
        this.f = context;
        this.i = str;
        this.y = ii9Var;
        this.z = ii9Var2;
        this.r = ii9Var3;
        this.e = sufVar;
        this.A = bundle2;
        this.m = il0Var;
        this.p = true;
        this.q = true;
        w57 w57Var = new w57(this);
        this.g = w57Var;
        this.o = new Handler(Looper.getMainLooper());
        Looper B0 = xo8Var.B0();
        Handler handler = new Handler(B0);
        this.l = handler;
        this.s = ep8.H;
        this.c = new b47(this, B0);
        this.d = new a47(this, B0);
        Uri build = new Uri.Builder().scheme("androidx").authority("media3.session").appendPath(str).build();
        this.b = build;
        u47 u47Var = new u47(this, build, handler, bundle, ii9Var, ii9Var2, y27.f, y27.h, bundle2);
        this.h = u47Var;
        this.j = new qja(Process.myUid(), context.getPackageName(), w57Var, bundle, ((k37) u47Var.p.b).c.b);
        ip8 ip8Var = new ip8(xo8Var);
        this.t = ip8Var;
        nmc.X(handler, new no6(this, ip8Var, (byte) 16));
        this.w = (short) 3000;
        this.n = new w37(this, (byte) 1);
        nmc.X(handler, new w37(this, (byte) 2));
    }

    public static boolean j(a37 a37Var) {
        if (a37Var != null && Objects.equals(a37Var.a.a.a, "com.android.systemui")) {
            return true;
        }
        return false;
    }

    public final boolean a(android.view.KeyEvent r8, boolean r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d47.a(android.view.KeyEvent, boolean, boolean):boolean");
    }

    public final ne6 b(a37 a37Var, ts6 ts6Var) {
        int i;
        ne6 ne6Var;
        w57 w57Var = this.g;
        try {
            e01 Q = w57Var.b.Q(a37Var);
            if (Q != null) {
                jha a = Q.a(B);
                i = a.n;
                ne6Var = a;
            } else if (!g(a37Var)) {
                return nye.c(new mja(-100));
            } else {
                i = 0;
                ne6Var = nye.c(new mja(0));
            }
            z27 z27Var = a37Var.e;
            if (z27Var != null) {
                Bundle bundle = Bundle.EMPTY;
                z27Var.a(i, (mia) ts6Var.b);
            }
            return ne6Var;
        } catch (DeadObjectException unused) {
            w57Var.b.g0(a37Var);
            return nye.c(new mja(-100));
        } catch (RemoteException e) {
            jqd.g("MediaSessionImpl", "Exception in " + a37Var, e);
            return nye.c(new mja(-1));
        }
    }

    public final void c(a37 a37Var, c47 c47Var) {
        int i;
        w57 w57Var = this.g;
        try {
            e01 Q = w57Var.b.Q(a37Var);
            if (Q != null) {
                i = Q.d();
            } else if (g(a37Var)) {
                i = 0;
            } else {
                return;
            }
            z27 z27Var = a37Var.e;
            if (z27Var != null) {
                c47Var.d(z27Var, i);
            }
        } catch (DeadObjectException unused) {
            w57Var.b.g0(a37Var);
        } catch (RemoteException e) {
            jqd.g("MediaSessionImpl", "Exception in " + a37Var, e);
        }
    }

    public final void d(c47 c47Var) {
        yu5 L = this.g.b.L();
        for (int i = 0; i < L.size(); i++) {
            c((a37) L.get(i), c47Var);
        }
        try {
            c47Var.d(this.h.l, 0);
        } catch (RemoteException e) {
            jqd.d("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final a37 e() {
        t();
        yu5 L = this.g.b.L();
        for (int i = 0; i < L.size(); i++) {
            a37 a37Var = (a37) L.get(i);
            if (h(a37Var)) {
                return a37Var;
            }
        }
        return null;
    }

    public final void f(to8 to8Var) {
        this.c.a(false, false);
        d(new ts6(to8Var, (byte) 4));
        try {
            j80 j80Var = this.h.l;
            rh3 rh3Var = this.s.s;
            j80Var.n();
        } catch (RemoteException e) {
            jqd.d("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final boolean g(a37 a37Var) {
        if (!this.g.b.X(a37Var) && !this.h.g.X(a37Var)) {
            return false;
        }
        return true;
    }

    public final boolean h(a37 a37Var) {
        if (!Objects.equals(a37Var.a.a.a, this.f.getPackageName()) || a37Var.b == 0 || !new Bundle(a37Var.f).getBoolean("androidx.media3.session.MediaNotificationManager", false)) {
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

    public final ne6 k(a37 a37Var, ii9 ii9Var) {
        q(a37Var);
        this.e.getClass();
        return suf.I(ii9Var);
    }

    public final ne6 l(a37 a37Var) {
        nia niaVar;
        to8 to8Var;
        yu5 q;
        yu5 yu5Var;
        yu5 yu5Var2;
        yu5 q2;
        if (this.x && j(a37Var)) {
            u47 u47Var = this.h;
            u47Var.getClass();
            nia niaVar2 = nia.b;
            to8 to8Var2 = to8.b;
            nia niaVar3 = u47Var.z;
            niaVar3.getClass();
            to8 to8Var3 = u47Var.A;
            to8Var3.getClass();
            if (!u47Var.y.isEmpty()) {
                yu5 yu5Var3 = u47Var.y;
                if (yu5Var3 == null) {
                    q2 = null;
                } else {
                    q2 = yu5.q(yu5Var3);
                }
                yu5Var2 = q2;
                yu5Var = null;
            } else {
                yu5 yu5Var4 = u47Var.x;
                if (yu5Var4 == null) {
                    q = null;
                } else {
                    q = yu5.q(yu5Var4);
                }
                yu5Var = q;
                yu5Var2 = null;
            }
            return nye.c(new y27(niaVar3, to8Var3, yu5Var, yu5Var2, null));
        }
        this.e.getClass();
        Object obj = c37.c;
        c37 c37Var = this.k;
        y27 y27Var = c37Var.b;
        if (y27Var == null) {
            Bundle j = zu2.j("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", true);
            nia niaVar4 = nia.b;
            to8 to8Var4 = to8.b;
            nia niaVar5 = nia.b;
            niaVar5.getClass();
            to8 to8Var5 = to8.b;
            to8Var5.getClass();
            y27 y27Var2 = new y27(niaVar5, to8Var5, null, null, j);
            c37Var.b = y27Var2;
            y27Var = y27Var2;
        }
        Bundle bundle = y27Var.e;
        if (bundle != null && bundle.getBoolean("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", false)) {
            if (a37Var.d) {
                niaVar = y27.f;
                to8Var = y27.h;
            } else {
                niaVar = y27.g;
                to8Var = y27.i;
            }
            return nmc.h0(nye.c(new y27(niaVar, to8Var, null, null, null)), new gt6(this, a37Var, (byte) 2));
        }
        s(a37Var, y27Var);
        return nye.c(y27Var);
    }

    public final mu5 m(a37 a37Var) {
        q(a37Var);
        this.e.getClass();
        return nye.c(new mja(-6));
    }

    public final void n(a37 a37Var) {
        q(a37Var);
        this.e.getClass();
    }

    public final mka o(a37 a37Var, ii9 ii9Var, final int i, final long j) {
        q(a37Var);
        this.e.getClass();
        return nmc.h0(suf.I(ii9Var), new ky() {
            @Override
            public final ne6 apply(Object obj) {
                return nye.c(new b37((List) obj, i, j));
            }
        });
    }

    public final void p() {
        boolean z;
        jqd.e("MediaSessionImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + nmc.a + "] [" + lz6.b() + "]");
        synchronized (this.a) {
            if (this.v) {
                return;
            }
            this.v = true;
            a47 a47Var = this.d;
            tn6 tn6Var = a47Var.a;
            if (tn6Var != null) {
                a47Var.removeCallbacks(tn6Var);
                a47Var.a = null;
            }
            this.l.removeCallbacksAndMessages(null);
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            try {
            } catch (Exception e) {
                jqd.g("MediaSessionImpl", "Exception thrown while closing", e);
            }
            if (this.l.getLooper().getThread().isAlive()) {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                nmc.X(this.l, new tn6(this, atomicBoolean, countDownLatch, (byte) 11));
                z = countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                if (z && atomicBoolean.compareAndSet(false, true)) {
                    try {
                        this.h.n0();
                        this.g.T();
                        return;
                    } catch (RuntimeException e2) {
                        jqd.g("MediaSessionImpl", "Exception thrown during emergency main thread release fallback", e2);
                        return;
                    }
                }
            }
            z = false;
            if (z) {
            }
        }
    }

    public final a37 q(a37 a37Var) {
        a37 e;
        if (this.x && j(a37Var) && (e = e()) != null) {
            return e;
        }
        return a37Var;
    }

    public final void r() {
        long j = this.w;
        Handler handler = this.l;
        w37 w37Var = this.n;
        handler.removeCallbacks(w37Var);
        if (this.q && j > 0) {
            if (this.t.k() || this.t.d()) {
                handler.postDelayed(w37Var, j);
            }
        }
    }

    public final void s(a37 a37Var, y27 y27Var) {
        if (h(a37Var)) {
            y27Var.getClass();
            boolean z = true;
            this.x = true;
            yu5 yu5Var = y27Var.d;
            c37 c37Var = this.k;
            if (yu5Var == null) {
                d47 d47Var = c37Var.a;
                d47Var.t();
                yu5Var = d47Var.z;
            }
            boolean isEmpty = yu5Var.isEmpty();
            u47 u47Var = this.h;
            if (isEmpty) {
                yu5 yu5Var2 = y27Var.c;
                if (yu5Var2 == null) {
                    d47 d47Var2 = c37Var.a;
                    d47Var2.t();
                    yu5Var2 = d47Var2.y;
                }
                u47Var.x = yu5Var2;
            } else {
                u47Var.y = yu5Var;
                u47Var.p0();
            }
            nia niaVar = y27Var.a;
            to8 to8Var = y27Var.b;
            if (u47Var.A.a(17) == to8Var.a(17)) {
                z = false;
            }
            u47Var.z = niaVar;
            u47Var.A = to8Var;
            if (!u47Var.y.isEmpty()) {
                u47Var.p0();
            }
            d47 d47Var3 = u47Var.j;
            if (z) {
                d47Var3.t();
                u47Var.m0(new p47(u47Var, d47Var3.t, (byte) 0));
                return;
            }
            d47Var3.t();
            u47Var.q0(d47Var3.t);
        }
    }

    public final void t() {
        if (Looper.myLooper() == this.l.getLooper()) {
            return;
        }
        prb.b("Player callback method is called from a wrong thread. See javadoc of MediaSession for details.");
    }
}
