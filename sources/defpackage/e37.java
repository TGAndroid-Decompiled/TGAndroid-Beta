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
public final class e37 {
    public static final yha B = new yha(1);
    public static final vnb C = s8f.a(new t50((byte) 5));
    public final Bundle A;
    public final Object a = new Object();
    public final Uri b;
    public final c37 c;
    public final b37 d;
    public final psf e;
    public final Context f;
    public final y47 g;
    public final w37 h;
    public final String i;
    public final cia j;
    public final f27 k;
    public final Handler l;
    public final il0 m;
    public final y27 n;
    public final Handler o;
    public final boolean p;
    public final boolean q;
    public final dh9 r;
    public bo8 s;
    public fo8 t;
    public st6 u;
    public boolean v;
    public final short w;
    public boolean x;
    public final dh9 y;
    public final dh9 z;

    public e37(f27 f27Var, Context context, String str, un8 un8Var, dh9 dh9Var, dh9 dh9Var2, dh9 dh9Var3, psf psfVar, Bundle bundle, Bundle bundle2, il0 il0Var) {
        hod.e("MediaSessionImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + nkc.a + "]");
        this.k = f27Var;
        this.f = context;
        this.i = str;
        this.y = dh9Var;
        this.z = dh9Var2;
        this.r = dh9Var3;
        this.e = psfVar;
        this.A = bundle2;
        this.m = il0Var;
        this.p = true;
        this.q = true;
        y47 y47Var = new y47(this);
        this.g = y47Var;
        this.o = new Handler(Looper.getMainLooper());
        Looper B0 = un8Var.B0();
        Handler handler = new Handler(B0);
        this.l = handler;
        this.s = bo8.H;
        this.c = new c37(this, B0);
        this.d = new b37(this, B0);
        Uri build = new Uri.Builder().scheme("androidx").authority("media3.session").appendPath(str).build();
        this.b = build;
        w37 w37Var = new w37(this, build, handler, bundle, dh9Var, dh9Var2, b27.f, b27.h, bundle2);
        this.h = w37Var;
        this.j = new cia(Process.myUid(), context.getPackageName(), y47Var, bundle, ((m27) w37Var.p.b).c.b);
        fo8 fo8Var = new fo8(un8Var);
        this.t = fo8Var;
        nkc.X(handler, new jn6(this, fo8Var, (byte) 17));
        this.w = (short) 3000;
        this.n = new y27(this, (byte) 1);
        nkc.X(handler, new y27(this, (byte) 2));
    }

    public static boolean j(d27 d27Var) {
        if (d27Var != null && Objects.equals(d27Var.a.a.a, "com.android.systemui")) {
            return true;
        }
        return false;
    }

    public final boolean a(android.view.KeyEvent r8, boolean r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e37.a(android.view.KeyEvent, boolean, boolean):boolean");
    }

    public final pd6 b(d27 d27Var, cp6 cp6Var) {
        int i;
        pd6 pd6Var;
        y47 y47Var = this.g;
        try {
            e01 R = y47Var.b.R(d27Var);
            if (R != null) {
                bga a = R.a(B);
                i = a.n;
                pd6Var = a;
            } else if (!g(d27Var)) {
                return jwe.c(new yha(-100));
            } else {
                i = 0;
                pd6Var = jwe.c(new yha(0));
            }
            c27 c27Var = d27Var.e;
            if (c27Var != null) {
                Bundle bundle = Bundle.EMPTY;
                c27Var.a(i, (zga) cp6Var.b);
            }
            return pd6Var;
        } catch (DeadObjectException unused) {
            y47Var.b.i0(d27Var);
            return jwe.c(new yha(-100));
        } catch (RemoteException e) {
            hod.g("MediaSessionImpl", "Exception in " + d27Var, e);
            return jwe.c(new yha(-1));
        }
    }

    public final void c(d27 d27Var, d37 d37Var) {
        int i;
        y47 y47Var = this.g;
        try {
            e01 R = y47Var.b.R(d27Var);
            if (R != null) {
                i = R.d();
            } else if (g(d27Var)) {
                i = 0;
            } else {
                return;
            }
            c27 c27Var = d27Var.e;
            if (c27Var != null) {
                d37Var.e(c27Var, i);
            }
        } catch (DeadObjectException unused) {
            y47Var.b.i0(d27Var);
        } catch (RemoteException e) {
            hod.g("MediaSessionImpl", "Exception in " + d27Var, e);
        }
    }

    public final void d(d37 d37Var) {
        bu5 M = this.g.b.M();
        for (int i = 0; i < M.size(); i++) {
            c((d27) M.get(i), d37Var);
        }
        try {
            d37Var.e(this.h.l, 0);
        } catch (RemoteException e) {
            hod.d("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final d27 e() {
        t();
        bu5 M = this.g.b.M();
        for (int i = 0; i < M.size(); i++) {
            d27 d27Var = (d27) M.get(i);
            if (h(d27Var)) {
                return d27Var;
            }
        }
        return null;
    }

    public final void f(qn8 qn8Var) {
        this.c.a(false, false);
        d(new cp6(qn8Var, (byte) 5));
        try {
            i80 i80Var = this.h.l;
            fh3 fh3Var = this.s.s;
            i80Var.n();
        } catch (RemoteException e) {
            hod.d("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final boolean g(d27 d27Var) {
        if (!this.g.b.X(d27Var) && !this.h.g.X(d27Var)) {
            return false;
        }
        return true;
    }

    public final boolean h(d27 d27Var) {
        if (!Objects.equals(d27Var.a.a.a, this.f.getPackageName()) || d27Var.b == 0 || !new Bundle(d27Var.f).getBoolean("androidx.media3.session.MediaNotificationManager", false)) {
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

    public final pd6 k(d27 d27Var, dh9 dh9Var) {
        q(d27Var);
        this.e.getClass();
        return psf.I(dh9Var);
    }

    public final pd6 l(d27 d27Var) {
        aha ahaVar;
        qn8 qn8Var;
        bu5 q;
        bu5 bu5Var;
        bu5 bu5Var2;
        bu5 q2;
        if (this.x && j(d27Var)) {
            w37 w37Var = this.h;
            w37Var.getClass();
            aha ahaVar2 = aha.b;
            qn8 qn8Var2 = qn8.b;
            aha ahaVar3 = w37Var.z;
            ahaVar3.getClass();
            qn8 qn8Var3 = w37Var.A;
            qn8Var3.getClass();
            if (!w37Var.y.isEmpty()) {
                bu5 bu5Var3 = w37Var.y;
                if (bu5Var3 == null) {
                    q2 = null;
                } else {
                    q2 = bu5.q(bu5Var3);
                }
                bu5Var2 = q2;
                bu5Var = null;
            } else {
                bu5 bu5Var4 = w37Var.x;
                if (bu5Var4 == null) {
                    q = null;
                } else {
                    q = bu5.q(bu5Var4);
                }
                bu5Var = q;
                bu5Var2 = null;
            }
            return jwe.c(new b27(ahaVar3, qn8Var3, bu5Var, bu5Var2, null));
        }
        this.e.getClass();
        Object obj = f27.c;
        f27 f27Var = this.k;
        b27 b27Var = f27Var.b;
        if (b27Var == null) {
            Bundle k = ku2.k("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", true);
            aha ahaVar4 = aha.b;
            qn8 qn8Var4 = qn8.b;
            aha ahaVar5 = aha.b;
            ahaVar5.getClass();
            qn8 qn8Var5 = qn8.b;
            qn8Var5.getClass();
            b27 b27Var2 = new b27(ahaVar5, qn8Var5, null, null, k);
            f27Var.b = b27Var2;
            b27Var = b27Var2;
        }
        Bundle bundle = b27Var.e;
        if (bundle != null && bundle.getBoolean("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", false)) {
            if (d27Var.d) {
                ahaVar = b27.f;
                qn8Var = b27.h;
            } else {
                ahaVar = b27.g;
                qn8Var = b27.i;
            }
            return nkc.h0(jwe.c(new b27(ahaVar, qn8Var, null, null, null)), new ms6(this, d27Var, (byte) 1));
        }
        s(d27Var, b27Var);
        return jwe.c(b27Var);
    }

    public final pt5 m(d27 d27Var) {
        q(d27Var);
        this.e.getClass();
        return jwe.c(new yha(-6));
    }

    public final void n(d27 d27Var) {
        q(d27Var);
        this.e.getClass();
    }

    public final zia o(d27 d27Var, dh9 dh9Var, final int i, final long j) {
        q(d27Var);
        this.e.getClass();
        return nkc.h0(psf.I(dh9Var), new jy() {
            @Override
            public final pd6 apply(Object obj) {
                return jwe.c(new e27((List) obj, i, j));
            }
        });
    }

    public final void p() {
        boolean z;
        hod.e("MediaSessionImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + nkc.a + "] [" + ny6.b() + "]");
        synchronized (this.a) {
            if (this.v) {
                return;
            }
            this.v = true;
            b37 b37Var = this.d;
            vm6 vm6Var = b37Var.a;
            if (vm6Var != null) {
                b37Var.removeCallbacks(vm6Var);
                b37Var.a = null;
            }
            this.l.removeCallbacksAndMessages(null);
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            try {
            } catch (Exception e) {
                hod.g("MediaSessionImpl", "Exception thrown while closing", e);
            }
            if (this.l.getLooper().getThread().isAlive()) {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                nkc.X(this.l, new vm6(this, atomicBoolean, countDownLatch, (byte) 11));
                z = countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                if (z && atomicBoolean.compareAndSet(false, true)) {
                    try {
                        this.h.n0();
                        this.g.T();
                        return;
                    } catch (RuntimeException e2) {
                        hod.g("MediaSessionImpl", "Exception thrown during emergency main thread release fallback", e2);
                        return;
                    }
                }
            }
            z = false;
            if (z) {
            }
        }
    }

    public final d27 q(d27 d27Var) {
        d27 e;
        if (this.x && j(d27Var) && (e = e()) != null) {
            return e;
        }
        return d27Var;
    }

    public final void r() {
        long j = this.w;
        Handler handler = this.l;
        y27 y27Var = this.n;
        handler.removeCallbacks(y27Var);
        if (this.q && j > 0) {
            if (this.t.f() || this.t.g()) {
                handler.postDelayed(y27Var, j);
            }
        }
    }

    public final void s(d27 d27Var, b27 b27Var) {
        if (h(d27Var)) {
            b27Var.getClass();
            boolean z = true;
            this.x = true;
            bu5 bu5Var = b27Var.d;
            f27 f27Var = this.k;
            if (bu5Var == null) {
                e37 e37Var = f27Var.a;
                e37Var.t();
                bu5Var = e37Var.z;
            }
            boolean isEmpty = bu5Var.isEmpty();
            w37 w37Var = this.h;
            if (isEmpty) {
                bu5 bu5Var2 = b27Var.c;
                if (bu5Var2 == null) {
                    e37 e37Var2 = f27Var.a;
                    e37Var2.t();
                    bu5Var2 = e37Var2.y;
                }
                w37Var.x = bu5Var2;
            } else {
                w37Var.y = bu5Var;
                w37Var.p0();
            }
            aha ahaVar = b27Var.a;
            qn8 qn8Var = b27Var.b;
            if (w37Var.A.a(17) == qn8Var.a(17)) {
                z = false;
            }
            w37Var.z = ahaVar;
            w37Var.A = qn8Var;
            if (!w37Var.y.isEmpty()) {
                w37Var.p0();
            }
            e37 e37Var3 = w37Var.j;
            if (z) {
                e37Var3.t();
                w37Var.m0(new q37(w37Var, e37Var3.t, (byte) 0));
                return;
            }
            e37Var3.t();
            w37Var.q0(e37Var3.t);
        }
    }

    public final void t() {
        if (Looper.myLooper() == this.l.getLooper()) {
            return;
        }
        xpb.d("Player callback method is called from a wrong thread. See javadoc of MediaSession for details.");
    }
}
