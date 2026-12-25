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
public final class ta7 {
    public static final csa B = new csa(1);
    public static final oyb C = wmf.a(new f70((byte) 5));
    public final Bundle A;
    public final Object a = new Object();
    public final Uri b;
    public final ra7 c;
    public final qa7 d;
    public final h5g e;
    public final Context f;
    public final nc7 g;
    public final lb7 h;
    public final String i;
    public final gsa j;
    public final u97 k;
    public final Handler l;
    public final tm0 m;
    public final na7 n;
    public final Handler o;
    public final boolean p;
    public final boolean q;
    public final zp9 r;
    public lw8 s;
    public pw8 t;
    public ld4 u;
    public boolean v;
    public final short w;
    public boolean x;
    public final zp9 y;
    public final zp9 z;

    public ta7(u97 u97Var, Context context, String str, ew8 ew8Var, zp9 zp9Var, zp9 zp9Var2, zp9 zp9Var3, h5g h5gVar, Bundle bundle, Bundle bundle2, tm0 tm0Var) {
        b2e.f("MediaSessionImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + swc.a + "]");
        this.k = u97Var;
        this.f = context;
        this.i = str;
        this.y = zp9Var;
        this.z = zp9Var2;
        this.r = zp9Var3;
        this.e = h5gVar;
        this.A = bundle2;
        this.m = tm0Var;
        this.p = true;
        this.q = true;
        nc7 nc7Var = new nc7(this);
        this.g = nc7Var;
        this.o = new Handler(Looper.getMainLooper());
        Looper B0 = ew8Var.B0();
        Handler handler = new Handler(B0);
        this.l = handler;
        this.s = lw8.H;
        this.c = new ra7(this, B0);
        this.d = new qa7(this, B0);
        Uri build = new Uri.Builder().scheme("androidx").authority("media3.session").appendPath(str).build();
        this.b = build;
        lb7 lb7Var = new lb7(this, build, handler, bundle, zp9Var, zp9Var2, q97.f, q97.h, bundle2);
        this.h = lb7Var;
        this.j = new gsa(Process.myUid(), context.getPackageName(), nc7Var, bundle, ((ba7) lb7Var.p.b).c.b);
        pw8 pw8Var = new pw8(ew8Var);
        this.t = pw8Var;
        swc.c0(handler, new ht6(this, pw8Var, (byte) 26));
        this.w = (short) 3000;
        this.n = new na7(this, (byte) 1);
        swc.c0(handler, new na7(this, (byte) 2));
    }

    public static boolean j(s97 s97Var) {
        if (s97Var != null && Objects.equals(s97Var.a.a.a, "com.android.systemui")) {
            return true;
        }
        return false;
    }

    public final boolean a(android.view.KeyEvent r8, boolean r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ta7.a(android.view.KeyEvent, boolean, boolean):boolean");
    }

    public final bl6 b(s97 s97Var, gs6 gs6Var) {
        int i;
        bl6 bl6Var;
        nc7 nc7Var = this.g;
        try {
            r11 V = nc7Var.b.V(s97Var);
            if (V != null) {
                aqa a = V.a(B);
                i = a.n;
                bl6Var = a;
            } else if (!g(s97Var)) {
                return vaf.c(new csa(-100));
            } else {
                i = 0;
                bl6Var = vaf.c(new csa(0));
            }
            r97 r97Var = s97Var.e;
            if (r97Var != null) {
                Bundle bundle = Bundle.EMPTY;
                r97Var.a(i, (dra) gs6Var.b);
            }
            return bl6Var;
        } catch (DeadObjectException unused) {
            nc7Var.b.n0(s97Var);
            return vaf.c(new csa(-100));
        } catch (RemoteException e) {
            b2e.h("MediaSessionImpl", "Exception in " + s97Var, e);
            return vaf.c(new csa(-1));
        }
    }

    public final void c(s97 s97Var, sa7 sa7Var) {
        int i;
        nc7 nc7Var = this.g;
        try {
            r11 V = nc7Var.b.V(s97Var);
            if (V != null) {
                i = V.d();
            } else if (g(s97Var)) {
                i = 0;
            } else {
                return;
            }
            r97 r97Var = s97Var.e;
            if (r97Var != null) {
                sa7Var.e(r97Var, i);
            }
        } catch (DeadObjectException unused) {
            nc7Var.b.n0(s97Var);
        } catch (RemoteException e) {
            b2e.h("MediaSessionImpl", "Exception in " + s97Var, e);
        }
    }

    public final void d(sa7 sa7Var) {
        x06 P = this.g.b.P();
        for (int i = 0; i < P.size(); i++) {
            c((s97) P.get(i), sa7Var);
        }
        try {
            sa7Var.e(this.h.l, 0);
        } catch (RemoteException e) {
            b2e.e("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final s97 e() {
        t();
        x06 P = this.g.b.P();
        for (int i = 0; i < P.size(); i++) {
            s97 s97Var = (s97) P.get(i);
            if (h(s97Var)) {
                return s97Var;
            }
        }
        return null;
    }

    public final void f(aw8 aw8Var) {
        this.c.a(false, false);
        d(new gs6(aw8Var, (byte) 8));
        try {
            u90 u90Var = this.h.l;
            jl3 jl3Var = this.s.s;
            u90Var.n();
        } catch (RemoteException e) {
            b2e.e("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final boolean g(s97 s97Var) {
        if (!this.g.b.c0(s97Var) && !this.h.g.c0(s97Var)) {
            return false;
        }
        return true;
    }

    public final boolean h(s97 s97Var) {
        if (!Objects.equals(s97Var.a.a.a, this.f.getPackageName()) || s97Var.b == 0 || !new Bundle(s97Var.f).getBoolean("androidx.media3.session.MediaNotificationManager", false)) {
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

    public final bl6 k(s97 s97Var, zp9 zp9Var) {
        q(s97Var);
        this.e.getClass();
        return h5g.p(zp9Var);
    }

    public final bl6 l(s97 s97Var) {
        era eraVar;
        aw8 aw8Var;
        x06 q;
        x06 x06Var;
        x06 x06Var2;
        x06 q2;
        if (this.x && j(s97Var)) {
            lb7 lb7Var = this.h;
            lb7Var.getClass();
            era eraVar2 = era.b;
            aw8 aw8Var2 = aw8.b;
            era eraVar3 = lb7Var.z;
            eraVar3.getClass();
            aw8 aw8Var3 = lb7Var.A;
            aw8Var3.getClass();
            if (!lb7Var.y.isEmpty()) {
                x06 x06Var3 = lb7Var.y;
                if (x06Var3 == null) {
                    q2 = null;
                } else {
                    q2 = x06.q(x06Var3);
                }
                x06Var2 = q2;
                x06Var = null;
            } else {
                x06 x06Var4 = lb7Var.x;
                if (x06Var4 == null) {
                    q = null;
                } else {
                    q = x06.q(x06Var4);
                }
                x06Var = q;
                x06Var2 = null;
            }
            return vaf.c(new q97(eraVar3, aw8Var3, x06Var, x06Var2, null));
        }
        this.e.getClass();
        Object obj = u97.c;
        u97 u97Var = this.k;
        q97 q97Var = u97Var.b;
        if (q97Var == null) {
            Bundle m = yw2.m("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", true);
            era eraVar4 = era.b;
            aw8 aw8Var4 = aw8.b;
            era eraVar5 = era.b;
            eraVar5.getClass();
            aw8 aw8Var5 = aw8.b;
            aw8Var5.getClass();
            q97 q97Var2 = new q97(eraVar5, aw8Var5, null, null, m);
            u97Var.b = q97Var2;
            q97Var = q97Var2;
        }
        Bundle bundle = q97Var.e;
        if (bundle != null && bundle.getBoolean("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", false)) {
            if (s97Var.d) {
                eraVar = q97.f;
                aw8Var = q97.h;
            } else {
                eraVar = q97.g;
                aw8Var = q97.i;
            }
            return swc.m0(vaf.c(new q97(eraVar, aw8Var, null, null, null)), new tu6(this, s97Var, (byte) 4));
        }
        s(s97Var, q97Var);
        return vaf.c(q97Var);
    }

    public final m06 m(s97 s97Var) {
        q(s97Var);
        this.e.getClass();
        return vaf.c(new csa(-6));
    }

    public final void n(s97 s97Var) {
        q(s97Var);
        this.e.getClass();
    }

    public final dta o(s97 s97Var, zp9 zp9Var, final int i, final long j) {
        q(s97Var);
        this.e.getClass();
        return swc.m0(h5g.p(zp9Var), new pz() {
            @Override
            public final bl6 apply(Object obj) {
                return vaf.c(new t97((List) obj, i, j));
            }
        });
    }

    public final void p() {
        boolean z;
        b2e.f("MediaSessionImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + swc.a + "] [" + e67.b() + "]");
        synchronized (this.a) {
            if (this.v) {
                return;
            }
            this.v = true;
            qa7 qa7Var = this.d;
            vt6 vt6Var = qa7Var.a;
            if (vt6Var != null) {
                qa7Var.removeCallbacks(vt6Var);
                qa7Var.a = null;
            }
            this.l.removeCallbacksAndMessages(null);
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            try {
            } catch (Exception e) {
                b2e.h("MediaSessionImpl", "Exception thrown while closing", e);
            }
            if (this.l.getLooper().getThread().isAlive()) {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                swc.c0(this.l, new vt6(this, atomicBoolean, countDownLatch, (byte) 15));
                z = countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                if (z && atomicBoolean.compareAndSet(false, true)) {
                    try {
                        this.h.n0();
                        this.g.T();
                        return;
                    } catch (RuntimeException e2) {
                        b2e.h("MediaSessionImpl", "Exception thrown during emergency main thread release fallback", e2);
                        return;
                    }
                }
            }
            z = false;
            if (z) {
            }
        }
    }

    public final s97 q(s97 s97Var) {
        s97 e;
        if (this.x && j(s97Var) && (e = e()) != null) {
            return e;
        }
        return s97Var;
    }

    public final void r() {
        long j = this.w;
        Handler handler = this.l;
        na7 na7Var = this.n;
        handler.removeCallbacks(na7Var);
        if (this.q && j > 0) {
            if (this.t.g() || this.t.f()) {
                handler.postDelayed(na7Var, j);
            }
        }
    }

    public final void s(s97 s97Var, q97 q97Var) {
        if (h(s97Var)) {
            q97Var.getClass();
            boolean z = true;
            this.x = true;
            x06 x06Var = q97Var.d;
            u97 u97Var = this.k;
            if (x06Var == null) {
                ta7 ta7Var = u97Var.a;
                ta7Var.t();
                x06Var = ta7Var.z;
            }
            boolean isEmpty = x06Var.isEmpty();
            lb7 lb7Var = this.h;
            if (isEmpty) {
                x06 x06Var2 = q97Var.c;
                if (x06Var2 == null) {
                    ta7 ta7Var2 = u97Var.a;
                    ta7Var2.t();
                    x06Var2 = ta7Var2.y;
                }
                lb7Var.x = x06Var2;
            } else {
                lb7Var.y = x06Var;
                lb7Var.p0();
            }
            era eraVar = q97Var.a;
            aw8 aw8Var = q97Var.b;
            if (lb7Var.A.a(17) == aw8Var.a(17)) {
                z = false;
            }
            lb7Var.z = eraVar;
            lb7Var.A = aw8Var;
            if (!lb7Var.y.isEmpty()) {
                lb7Var.p0();
            }
            ta7 ta7Var3 = lb7Var.j;
            if (z) {
                ta7Var3.t();
                lb7Var.m0(new fb7(lb7Var, ta7Var3.t, (byte) 0));
                return;
            }
            ta7Var3.t();
            lb7Var.q0(ta7Var3.t);
        }
    }

    public final void t() {
        if (Looper.myLooper() == this.l.getLooper()) {
            return;
        }
        qac.g("Player callback method is called from a wrong thread. See javadoc of MediaSession for details.");
    }
}
