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
public final class e47 {
    public static final nja B = new nja(1);
    public static final rpb C = zaf.a(new u50((byte) 5));
    public final Bundle A;
    public final Object a = new Object();
    public final Uri b;
    public final c47 c;
    public final b47 d;
    public final uuf e;
    public final Context f;
    public final x57 g;
    public final v47 h;
    public final String i;
    public final rja j;
    public final d37 k;
    public final Handler l;
    public final il0 m;
    public final x37 n;
    public final Handler o;
    public final boolean p;
    public final boolean q;
    public final ji9 r;
    public fp8 s;
    public jp8 t;
    public qu6 u;
    public boolean v;
    public final short w;
    public boolean x;
    public final ji9 y;
    public final ji9 z;

    public e47(d37 d37Var, Context context, String str, yo8 yo8Var, ji9 ji9Var, ji9 ji9Var2, ji9 ji9Var3, uuf uufVar, Bundle bundle, Bundle bundle2, il0 il0Var) {
        lqd.e("MediaSessionImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + pmc.a + "]");
        this.k = d37Var;
        this.f = context;
        this.i = str;
        this.y = ji9Var;
        this.z = ji9Var2;
        this.r = ji9Var3;
        this.e = uufVar;
        this.A = bundle2;
        this.m = il0Var;
        this.p = true;
        this.q = true;
        x57 x57Var = new x57(this);
        this.g = x57Var;
        this.o = new Handler(Looper.getMainLooper());
        Looper B0 = yo8Var.B0();
        Handler handler = new Handler(B0);
        this.l = handler;
        this.s = fp8.H;
        this.c = new c47(this, B0);
        this.d = new b47(this, B0);
        Uri build = new Uri.Builder().scheme("androidx").authority("media3.session").appendPath(str).build();
        this.b = build;
        v47 v47Var = new v47(this, build, handler, bundle, ji9Var, ji9Var2, z27.f, z27.h, bundle2);
        this.h = v47Var;
        this.j = new rja(Process.myUid(), context.getPackageName(), x57Var, bundle, ((l37) v47Var.p.b).c.b);
        jp8 jp8Var = new jp8(yo8Var);
        this.t = jp8Var;
        pmc.X(handler, new oo6(this, jp8Var, (byte) 16));
        this.w = (short) 3000;
        this.n = new x37(this, (byte) 1);
        pmc.X(handler, new x37(this, (byte) 2));
    }

    public static boolean j(b37 b37Var) {
        if (b37Var != null && Objects.equals(b37Var.a.a.a, "com.android.systemui")) {
            return true;
        }
        return false;
    }

    public final boolean a(android.view.KeyEvent r8, boolean r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e47.a(android.view.KeyEvent, boolean, boolean):boolean");
    }

    public final oe6 b(b37 b37Var, us6 us6Var) {
        int i;
        oe6 oe6Var;
        x57 x57Var = this.g;
        try {
            e01 Q = x57Var.b.Q(b37Var);
            if (Q != null) {
                kha a = Q.a(B);
                i = a.n;
                oe6Var = a;
            } else if (!g(b37Var)) {
                return pye.c(new nja(-100));
            } else {
                i = 0;
                oe6Var = pye.c(new nja(0));
            }
            a37 a37Var = b37Var.e;
            if (a37Var != null) {
                Bundle bundle = Bundle.EMPTY;
                a37Var.a(i, (nia) us6Var.b);
            }
            return oe6Var;
        } catch (DeadObjectException unused) {
            x57Var.b.g0(b37Var);
            return pye.c(new nja(-100));
        } catch (RemoteException e) {
            lqd.g("MediaSessionImpl", "Exception in " + b37Var, e);
            return pye.c(new nja(-1));
        }
    }

    public final void c(b37 b37Var, d47 d47Var) {
        int i;
        x57 x57Var = this.g;
        try {
            e01 Q = x57Var.b.Q(b37Var);
            if (Q != null) {
                i = Q.d();
            } else if (g(b37Var)) {
                i = 0;
            } else {
                return;
            }
            a37 a37Var = b37Var.e;
            if (a37Var != null) {
                d47Var.d(a37Var, i);
            }
        } catch (DeadObjectException unused) {
            x57Var.b.g0(b37Var);
        } catch (RemoteException e) {
            lqd.g("MediaSessionImpl", "Exception in " + b37Var, e);
        }
    }

    public final void d(d47 d47Var) {
        zu5 L = this.g.b.L();
        for (int i = 0; i < L.size(); i++) {
            c((b37) L.get(i), d47Var);
        }
        try {
            d47Var.d(this.h.l, 0);
        } catch (RemoteException e) {
            lqd.d("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final b37 e() {
        t();
        zu5 L = this.g.b.L();
        for (int i = 0; i < L.size(); i++) {
            b37 b37Var = (b37) L.get(i);
            if (h(b37Var)) {
                return b37Var;
            }
        }
        return null;
    }

    public final void f(uo8 uo8Var) {
        this.c.a(false, false);
        d(new us6(uo8Var, (byte) 4));
        try {
            j80 j80Var = this.h.l;
            rh3 rh3Var = this.s.s;
            j80Var.n();
        } catch (RemoteException e) {
            lqd.d("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final boolean g(b37 b37Var) {
        if (!this.g.b.X(b37Var) && !this.h.g.X(b37Var)) {
            return false;
        }
        return true;
    }

    public final boolean h(b37 b37Var) {
        if (!Objects.equals(b37Var.a.a.a, this.f.getPackageName()) || b37Var.b == 0 || !new Bundle(b37Var.f).getBoolean("androidx.media3.session.MediaNotificationManager", false)) {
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

    public final oe6 k(b37 b37Var, ji9 ji9Var) {
        q(b37Var);
        this.e.getClass();
        return uuf.I(ji9Var);
    }

    public final oe6 l(b37 b37Var) {
        oia oiaVar;
        uo8 uo8Var;
        zu5 q;
        zu5 zu5Var;
        zu5 zu5Var2;
        zu5 q2;
        if (this.x && j(b37Var)) {
            v47 v47Var = this.h;
            v47Var.getClass();
            oia oiaVar2 = oia.b;
            uo8 uo8Var2 = uo8.b;
            oia oiaVar3 = v47Var.z;
            oiaVar3.getClass();
            uo8 uo8Var3 = v47Var.A;
            uo8Var3.getClass();
            if (!v47Var.y.isEmpty()) {
                zu5 zu5Var3 = v47Var.y;
                if (zu5Var3 == null) {
                    q2 = null;
                } else {
                    q2 = zu5.q(zu5Var3);
                }
                zu5Var2 = q2;
                zu5Var = null;
            } else {
                zu5 zu5Var4 = v47Var.x;
                if (zu5Var4 == null) {
                    q = null;
                } else {
                    q = zu5.q(zu5Var4);
                }
                zu5Var = q;
                zu5Var2 = null;
            }
            return pye.c(new z27(oiaVar3, uo8Var3, zu5Var, zu5Var2, null));
        }
        this.e.getClass();
        Object obj = d37.c;
        d37 d37Var = this.k;
        z27 z27Var = d37Var.b;
        if (z27Var == null) {
            Bundle j = zu2.j("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", true);
            oia oiaVar4 = oia.b;
            uo8 uo8Var4 = uo8.b;
            oia oiaVar5 = oia.b;
            oiaVar5.getClass();
            uo8 uo8Var5 = uo8.b;
            uo8Var5.getClass();
            z27 z27Var2 = new z27(oiaVar5, uo8Var5, null, null, j);
            d37Var.b = z27Var2;
            z27Var = z27Var2;
        }
        Bundle bundle = z27Var.e;
        if (bundle != null && bundle.getBoolean("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", false)) {
            if (b37Var.d) {
                oiaVar = z27.f;
                uo8Var = z27.h;
            } else {
                oiaVar = z27.g;
                uo8Var = z27.i;
            }
            return pmc.h0(pye.c(new z27(oiaVar, uo8Var, null, null, null)), new ht6(this, b37Var, (byte) 2));
        }
        s(b37Var, z27Var);
        return pye.c(z27Var);
    }

    public final nu5 m(b37 b37Var) {
        q(b37Var);
        this.e.getClass();
        return pye.c(new nja(-6));
    }

    public final void n(b37 b37Var) {
        q(b37Var);
        this.e.getClass();
    }

    public final nka o(b37 b37Var, ji9 ji9Var, final int i, final long j) {
        q(b37Var);
        this.e.getClass();
        return pmc.h0(uuf.I(ji9Var), new ky() {
            @Override
            public final oe6 apply(Object obj) {
                return pye.c(new c37((List) obj, i, j));
            }
        });
    }

    public final void p() {
        boolean z;
        lqd.e("MediaSessionImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + pmc.a + "] [" + mz6.b() + "]");
        synchronized (this.a) {
            if (this.v) {
                return;
            }
            this.v = true;
            b47 b47Var = this.d;
            un6 un6Var = b47Var.a;
            if (un6Var != null) {
                b47Var.removeCallbacks(un6Var);
                b47Var.a = null;
            }
            this.l.removeCallbacksAndMessages(null);
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            try {
            } catch (Exception e) {
                lqd.g("MediaSessionImpl", "Exception thrown while closing", e);
            }
            if (this.l.getLooper().getThread().isAlive()) {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                pmc.X(this.l, new un6(this, atomicBoolean, countDownLatch, (byte) 11));
                z = countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                if (z && atomicBoolean.compareAndSet(false, true)) {
                    try {
                        this.h.n0();
                        this.g.T();
                        return;
                    } catch (RuntimeException e2) {
                        lqd.g("MediaSessionImpl", "Exception thrown during emergency main thread release fallback", e2);
                        return;
                    }
                }
            }
            z = false;
            if (z) {
            }
        }
    }

    public final b37 q(b37 b37Var) {
        b37 e;
        if (this.x && j(b37Var) && (e = e()) != null) {
            return e;
        }
        return b37Var;
    }

    public final void r() {
        long j = this.w;
        Handler handler = this.l;
        x37 x37Var = this.n;
        handler.removeCallbacks(x37Var);
        if (this.q && j > 0) {
            if (this.t.k() || this.t.d()) {
                handler.postDelayed(x37Var, j);
            }
        }
    }

    public final void s(b37 b37Var, z27 z27Var) {
        if (h(b37Var)) {
            z27Var.getClass();
            boolean z = true;
            this.x = true;
            zu5 zu5Var = z27Var.d;
            d37 d37Var = this.k;
            if (zu5Var == null) {
                e47 e47Var = d37Var.a;
                e47Var.t();
                zu5Var = e47Var.z;
            }
            boolean isEmpty = zu5Var.isEmpty();
            v47 v47Var = this.h;
            if (isEmpty) {
                zu5 zu5Var2 = z27Var.c;
                if (zu5Var2 == null) {
                    e47 e47Var2 = d37Var.a;
                    e47Var2.t();
                    zu5Var2 = e47Var2.y;
                }
                v47Var.x = zu5Var2;
            } else {
                v47Var.y = zu5Var;
                v47Var.p0();
            }
            oia oiaVar = z27Var.a;
            uo8 uo8Var = z27Var.b;
            if (v47Var.A.a(17) == uo8Var.a(17)) {
                z = false;
            }
            v47Var.z = oiaVar;
            v47Var.A = uo8Var;
            if (!v47Var.y.isEmpty()) {
                v47Var.p0();
            }
            e47 e47Var3 = v47Var.j;
            if (z) {
                e47Var3.t();
                v47Var.m0(new q47(v47Var, e47Var3.t, (byte) 0));
                return;
            }
            e47Var3.t();
            v47Var.q0(e47Var3.t);
        }
    }

    public final void t() {
        if (Looper.myLooper() == this.l.getLooper()) {
            return;
        }
        trb.b("Player callback method is called from a wrong thread. See javadoc of MediaSession for details.");
    }
}
