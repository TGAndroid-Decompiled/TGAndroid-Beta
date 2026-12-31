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
public final class n17 {
    public static final yda B = new yda(1);
    public static final nib C = cbi.a(new j60((byte) 5));
    public final Bundle A;
    public final Object a = new Object();
    public final Uri b;
    public final l17 c;
    public final k17 d;
    public final fk7 e;
    public final Context f;
    public final i37 g;
    public final g27 h;
    public final String i;
    public final cea j;
    public final n07 k;
    public final Handler l;
    public final ol0 m;
    public final g17 n;
    public final Handler o;
    public final boolean p;
    public final boolean q;
    public final wd9 r;
    public ul8 s;
    public yl8 t;
    public r74 u;
    public boolean v;
    public final short w;
    public boolean x;
    public final wd9 y;
    public final wd9 z;

    public n17(n07 n07Var, Context context, String str, nl8 nl8Var, wd9 wd9Var, wd9 wd9Var2, wd9 wd9Var3, fk7 fk7Var, Bundle bundle, Bundle bundle2, ol0 ol0Var) {
        log.f("MediaSessionImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + pjf.a + "]");
        this.k = n07Var;
        this.f = context;
        this.i = str;
        this.y = wd9Var;
        this.z = wd9Var2;
        this.r = wd9Var3;
        this.e = fk7Var;
        this.A = bundle2;
        this.m = ol0Var;
        this.p = true;
        this.q = true;
        i37 i37Var = new i37(this);
        this.g = i37Var;
        this.o = new Handler(Looper.getMainLooper());
        Looper B0 = nl8Var.B0();
        Handler handler = new Handler(B0);
        this.l = handler;
        this.s = ul8.H;
        this.c = new l17(this, B0);
        this.d = new k17(this, B0);
        Uri build = new Uri.Builder().scheme("androidx").authority("media3.session").appendPath(str).build();
        this.b = build;
        g27 g27Var = new g27(this, build, handler, bundle, wd9Var, wd9Var2, j07.f, j07.h, bundle2);
        this.h = g27Var;
        this.j = new cea(Process.myUid(), context.getPackageName(), i37Var, bundle, ((u07) g27Var.p.b).c.b);
        yl8 yl8Var = new yl8(nl8Var);
        this.t = yl8Var;
        pjf.c0(handler, new mj6(this, yl8Var, (byte) 29));
        this.w = (short) 3000;
        this.n = new g17(this, (byte) 1);
        pjf.c0(handler, new g17(this, (byte) 2));
    }

    public static boolean j(l07 l07Var) {
        if (l07Var != null && Objects.equals(l07Var.a.a.a, "com.android.systemui")) {
            return true;
        }
        return false;
    }

    public final boolean a(android.view.KeyEvent r8, boolean r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n17.a(android.view.KeyEvent, boolean, boolean):boolean");
    }

    public final ib6 b(l07 l07Var, q56 q56Var) {
        int i;
        ib6 ib6Var;
        i37 i37Var = this.g;
        try {
            a01 x = i37Var.b.x(l07Var);
            if (x != null) {
                cca b = x.b(B);
                i = b.n;
                ib6Var = b;
            } else if (!g(l07Var)) {
                return hyh.c(new yda(-100));
            } else {
                i = 0;
                ib6Var = hyh.c(new yda(0));
            }
            k07 k07Var = l07Var.e;
            if (k07Var != null) {
                Bundle bundle = Bundle.EMPTY;
                k07Var.a(i, (zca) q56Var.b);
            }
            return ib6Var;
        } catch (DeadObjectException unused) {
            i37Var.b.I(l07Var);
            return hyh.c(new yda(-100));
        } catch (RemoteException e) {
            log.h("MediaSessionImpl", "Exception in " + l07Var, e);
            return hyh.c(new yda(-1));
        }
    }

    public final void c(l07 l07Var, m17 m17Var) {
        int i;
        i37 i37Var = this.g;
        try {
            a01 x = i37Var.b.x(l07Var);
            if (x != null) {
                i = x.l();
            } else if (g(l07Var)) {
                i = 0;
            } else {
                return;
            }
            k07 k07Var = l07Var.e;
            if (k07Var != null) {
                m17Var.c(k07Var, i);
            }
        } catch (DeadObjectException unused) {
            i37Var.b.I(l07Var);
        } catch (RemoteException e) {
            log.h("MediaSessionImpl", "Exception in " + l07Var, e);
        }
    }

    public final void d(m17 m17Var) {
        vr5 t = this.g.b.t();
        for (int i = 0; i < t.size(); i++) {
            c((l07) t.get(i), m17Var);
        }
        try {
            m17Var.c(this.h.l, 0);
        } catch (RemoteException e) {
            log.e("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final l07 e() {
        t();
        vr5 t = this.g.b.t();
        for (int i = 0; i < t.size(); i++) {
            l07 l07Var = (l07) t.get(i);
            if (h(l07Var)) {
                return l07Var;
            }
        }
        return null;
    }

    public final void f(jl8 jl8Var) {
        this.c.a(false, false);
        d(new q56(jl8Var, (byte) 12));
        try {
            x80 x80Var = this.h.l;
            qg3 qg3Var = this.s.s;
            x80Var.y();
        } catch (RemoteException e) {
            log.e("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final boolean g(l07 l07Var) {
        if (!this.g.b.B(l07Var) && !this.h.g.B(l07Var)) {
            return false;
        }
        return true;
    }

    public final boolean h(l07 l07Var) {
        if (!Objects.equals(l07Var.a.a.a, this.f.getPackageName()) || l07Var.b == 0 || !new Bundle(l07Var.f).getBoolean("androidx.media3.session.MediaNotificationManager", false)) {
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

    public final ib6 k(l07 l07Var, wd9 wd9Var) {
        q(l07Var);
        this.e.getClass();
        return fk7.a0(wd9Var);
    }

    public final ib6 l(l07 l07Var) {
        ada adaVar;
        jl8 jl8Var;
        vr5 q;
        vr5 vr5Var;
        vr5 vr5Var2;
        vr5 q2;
        if (this.x && j(l07Var)) {
            g27 g27Var = this.h;
            g27Var.getClass();
            ada adaVar2 = ada.b;
            jl8 jl8Var2 = jl8.b;
            ada adaVar3 = g27Var.z;
            adaVar3.getClass();
            jl8 jl8Var3 = g27Var.A;
            jl8Var3.getClass();
            if (!g27Var.y.isEmpty()) {
                vr5 vr5Var3 = g27Var.y;
                if (vr5Var3 == null) {
                    q2 = null;
                } else {
                    q2 = vr5.q(vr5Var3);
                }
                vr5Var2 = q2;
                vr5Var = null;
            } else {
                vr5 vr5Var4 = g27Var.x;
                if (vr5Var4 == null) {
                    q = null;
                } else {
                    q = vr5.q(vr5Var4);
                }
                vr5Var = q;
                vr5Var2 = null;
            }
            return hyh.c(new j07(adaVar3, jl8Var3, vr5Var, vr5Var2, null));
        }
        this.e.getClass();
        Object obj = n07.c;
        n07 n07Var = this.k;
        j07 j07Var = n07Var.b;
        if (j07Var == null) {
            Bundle m = os2.m("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", true);
            ada adaVar4 = ada.b;
            jl8 jl8Var4 = jl8.b;
            ada adaVar5 = ada.b;
            adaVar5.getClass();
            jl8 jl8Var5 = jl8.b;
            jl8Var5.getClass();
            j07 j07Var2 = new j07(adaVar5, jl8Var5, null, null, m);
            n07Var.b = j07Var2;
            j07Var = j07Var2;
        }
        Bundle bundle = j07Var.e;
        if (bundle != null && bundle.getBoolean("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", false)) {
            if (l07Var.d) {
                adaVar = j07.f;
                jl8Var = j07.h;
            } else {
                adaVar = j07.g;
                jl8Var = j07.i;
            }
            return pjf.m0(hyh.c(new j07(adaVar, jl8Var, null, null, null)), new jk6(this, l07Var, (byte) 5));
        }
        s(l07Var, j07Var);
        return hyh.c(j07Var);
    }

    public final lr5 m(l07 l07Var) {
        q(l07Var);
        this.e.getClass();
        return hyh.c(new yda(-6));
    }

    public final void n(l07 l07Var) {
        q(l07Var);
        this.e.getClass();
    }

    public final wea o(l07 l07Var, wd9 wd9Var, final int i, final long j) {
        q(l07Var);
        this.e.getClass();
        return pjf.m0(fk7.a0(wd9Var), new uy() {
            @Override
            public final ib6 apply(Object obj) {
                return hyh.c(new m07((List) obj, i, j));
            }
        });
    }

    public final void p() {
        boolean z;
        log.f("MediaSessionImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + pjf.a + "] [" + xw6.b() + "]");
        synchronized (this.a) {
            if (this.v) {
                return;
            }
            this.v = true;
            k17 k17Var = this.d;
            dk6 dk6Var = k17Var.a;
            if (dk6Var != null) {
                k17Var.removeCallbacks(dk6Var);
                k17Var.a = null;
            }
            this.l.removeCallbacksAndMessages(null);
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            try {
            } catch (Exception e) {
                log.h("MediaSessionImpl", "Exception thrown while closing", e);
            }
            if (this.l.getLooper().getThread().isAlive()) {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                pjf.c0(this.l, new dk6(this, atomicBoolean, countDownLatch, (byte) 16));
                z = countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                if (z && atomicBoolean.compareAndSet(false, true)) {
                    try {
                        this.h.n0();
                        this.g.T();
                        return;
                    } catch (RuntimeException e2) {
                        log.h("MediaSessionImpl", "Exception thrown during emergency main thread release fallback", e2);
                        return;
                    }
                }
            }
            z = false;
            if (z) {
            }
        }
    }

    public final l07 q(l07 l07Var) {
        l07 e;
        if (this.x && j(l07Var) && (e = e()) != null) {
            return e;
        }
        return l07Var;
    }

    public final void r() {
        long j = this.w;
        Handler handler = this.l;
        g17 g17Var = this.n;
        handler.removeCallbacks(g17Var);
        if (this.q && j > 0) {
            if (this.t.g() || this.t.d()) {
                handler.postDelayed(g17Var, j);
            }
        }
    }

    public final void s(l07 l07Var, j07 j07Var) {
        if (h(l07Var)) {
            j07Var.getClass();
            boolean z = true;
            this.x = true;
            vr5 vr5Var = j07Var.d;
            n07 n07Var = this.k;
            if (vr5Var == null) {
                n17 n17Var = n07Var.a;
                n17Var.t();
                vr5Var = n17Var.z;
            }
            boolean isEmpty = vr5Var.isEmpty();
            g27 g27Var = this.h;
            if (isEmpty) {
                vr5 vr5Var2 = j07Var.c;
                if (vr5Var2 == null) {
                    n17 n17Var2 = n07Var.a;
                    n17Var2.t();
                    vr5Var2 = n17Var2.y;
                }
                g27Var.x = vr5Var2;
            } else {
                g27Var.y = vr5Var;
                g27Var.p0();
            }
            ada adaVar = j07Var.a;
            jl8 jl8Var = j07Var.b;
            if (g27Var.A.a(17) == jl8Var.a(17)) {
                z = false;
            }
            g27Var.z = adaVar;
            g27Var.A = jl8Var;
            if (!g27Var.y.isEmpty()) {
                g27Var.p0();
            }
            n17 n17Var3 = g27Var.j;
            if (z) {
                n17Var3.t();
                g27Var.m0(new z17(g27Var, n17Var3.t, (byte) 0));
                return;
            }
            n17Var3.t();
            g27Var.q0(n17Var3.t);
        }
    }

    public final void t() {
        if (Looper.myLooper() == this.l.getLooper()) {
            return;
        }
        une.b("Player callback method is called from a wrong thread. See javadoc of MediaSession for details.");
    }
}
