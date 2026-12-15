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
public final class a47 {
    public static final jja B = new jja(1);
    public static final gpb C = naf.a(new u50((byte) 5));
    public final Bundle A;
    public final Object a = new Object();
    public final Uri b;
    public final y37 c;
    public final x37 d;
    public final iuf e;
    public final Context f;
    public final t57 g;
    public final r47 h;
    public final String i;
    public final nja j;
    public final z27 k;
    public final Handler l;
    public final il0 m;
    public final t37 n;
    public final Handler o;
    public final boolean p;
    public final boolean q;
    public final fi9 r;
    public bp8 s;
    public fp8 t;
    public nu6 u;
    public boolean v;
    public final short w;
    public boolean x;
    public final fi9 y;
    public final fi9 z;

    public a47(z27 z27Var, Context context, String str, uo8 uo8Var, fi9 fi9Var, fi9 fi9Var2, fi9 fi9Var3, iuf iufVar, Bundle bundle, Bundle bundle2, il0 il0Var) {
        zpd.e("MediaSessionImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + gmc.a + "]");
        this.k = z27Var;
        this.f = context;
        this.i = str;
        this.y = fi9Var;
        this.z = fi9Var2;
        this.r = fi9Var3;
        this.e = iufVar;
        this.A = bundle2;
        this.m = il0Var;
        this.p = true;
        this.q = true;
        t57 t57Var = new t57(this);
        this.g = t57Var;
        this.o = new Handler(Looper.getMainLooper());
        Looper B0 = uo8Var.B0();
        Handler handler = new Handler(B0);
        this.l = handler;
        this.s = bp8.H;
        this.c = new y37(this, B0);
        this.d = new x37(this, B0);
        Uri build = new Uri.Builder().scheme("androidx").authority("media3.session").appendPath(str).build();
        this.b = build;
        r47 r47Var = new r47(this, build, handler, bundle, fi9Var, fi9Var2, v27.f, v27.h, bundle2);
        this.h = r47Var;
        this.j = new nja(Process.myUid(), context.getPackageName(), t57Var, bundle, ((h37) r47Var.p.b).c.b);
        fp8 fp8Var = new fp8(uo8Var);
        this.t = fp8Var;
        gmc.X(handler, new lo6(this, fp8Var, (byte) 16));
        this.w = (short) 3000;
        this.n = new t37(this, (byte) 1);
        gmc.X(handler, new t37(this, (byte) 2));
    }

    public static boolean j(x27 x27Var) {
        if (x27Var != null && Objects.equals(x27Var.a.a.a, "com.android.systemui")) {
            return true;
        }
        return false;
    }

    public final boolean a(android.view.KeyEvent r8, boolean r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a47.a(android.view.KeyEvent, boolean, boolean):boolean");
    }

    public final le6 b(x27 x27Var, rs6 rs6Var) {
        int i;
        le6 le6Var;
        t57 t57Var = this.g;
        try {
            e01 Q = t57Var.b.Q(x27Var);
            if (Q != null) {
                gha a = Q.a(B);
                i = a.n;
                le6Var = a;
            } else if (!g(x27Var)) {
                return dye.c(new jja(-100));
            } else {
                i = 0;
                le6Var = dye.c(new jja(0));
            }
            w27 w27Var = x27Var.e;
            if (w27Var != null) {
                Bundle bundle = Bundle.EMPTY;
                w27Var.a(i, (jia) rs6Var.b);
            }
            return le6Var;
        } catch (DeadObjectException unused) {
            t57Var.b.g0(x27Var);
            return dye.c(new jja(-100));
        } catch (RemoteException e) {
            zpd.g("MediaSessionImpl", "Exception in " + x27Var, e);
            return dye.c(new jja(-1));
        }
    }

    public final void c(x27 x27Var, z37 z37Var) {
        int i;
        t57 t57Var = this.g;
        try {
            e01 Q = t57Var.b.Q(x27Var);
            if (Q != null) {
                i = Q.d();
            } else if (g(x27Var)) {
                i = 0;
            } else {
                return;
            }
            w27 w27Var = x27Var.e;
            if (w27Var != null) {
                z37Var.d(w27Var, i);
            }
        } catch (DeadObjectException unused) {
            t57Var.b.g0(x27Var);
        } catch (RemoteException e) {
            zpd.g("MediaSessionImpl", "Exception in " + x27Var, e);
        }
    }

    public final void d(z37 z37Var) {
        wu5 L = this.g.b.L();
        for (int i = 0; i < L.size(); i++) {
            c((x27) L.get(i), z37Var);
        }
        try {
            z37Var.d(this.h.l, 0);
        } catch (RemoteException e) {
            zpd.d("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final x27 e() {
        t();
        wu5 L = this.g.b.L();
        for (int i = 0; i < L.size(); i++) {
            x27 x27Var = (x27) L.get(i);
            if (h(x27Var)) {
                return x27Var;
            }
        }
        return null;
    }

    public final void f(qo8 qo8Var) {
        this.c.a(false, false);
        d(new rs6(qo8Var, (byte) 4));
        try {
            j80 j80Var = this.h.l;
            rh3 rh3Var = this.s.s;
            j80Var.n();
        } catch (RemoteException e) {
            zpd.d("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final boolean g(x27 x27Var) {
        if (!this.g.b.X(x27Var) && !this.h.g.X(x27Var)) {
            return false;
        }
        return true;
    }

    public final boolean h(x27 x27Var) {
        if (!Objects.equals(x27Var.a.a.a, this.f.getPackageName()) || x27Var.b == 0 || !new Bundle(x27Var.f).getBoolean("androidx.media3.session.MediaNotificationManager", false)) {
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

    public final le6 k(x27 x27Var, fi9 fi9Var) {
        q(x27Var);
        this.e.getClass();
        return iuf.I(fi9Var);
    }

    public final le6 l(x27 x27Var) {
        kia kiaVar;
        qo8 qo8Var;
        wu5 q;
        wu5 wu5Var;
        wu5 wu5Var2;
        wu5 q2;
        if (this.x && j(x27Var)) {
            r47 r47Var = this.h;
            r47Var.getClass();
            kia kiaVar2 = kia.b;
            qo8 qo8Var2 = qo8.b;
            kia kiaVar3 = r47Var.z;
            kiaVar3.getClass();
            qo8 qo8Var3 = r47Var.A;
            qo8Var3.getClass();
            if (!r47Var.y.isEmpty()) {
                wu5 wu5Var3 = r47Var.y;
                if (wu5Var3 == null) {
                    q2 = null;
                } else {
                    q2 = wu5.q(wu5Var3);
                }
                wu5Var2 = q2;
                wu5Var = null;
            } else {
                wu5 wu5Var4 = r47Var.x;
                if (wu5Var4 == null) {
                    q = null;
                } else {
                    q = wu5.q(wu5Var4);
                }
                wu5Var = q;
                wu5Var2 = null;
            }
            return dye.c(new v27(kiaVar3, qo8Var3, wu5Var, wu5Var2, null));
        }
        this.e.getClass();
        Object obj = z27.c;
        z27 z27Var = this.k;
        v27 v27Var = z27Var.b;
        if (v27Var == null) {
            Bundle j = zu2.j("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", true);
            kia kiaVar4 = kia.b;
            qo8 qo8Var4 = qo8.b;
            kia kiaVar5 = kia.b;
            kiaVar5.getClass();
            qo8 qo8Var5 = qo8.b;
            qo8Var5.getClass();
            v27 v27Var2 = new v27(kiaVar5, qo8Var5, null, null, j);
            z27Var.b = v27Var2;
            v27Var = v27Var2;
        }
        Bundle bundle = v27Var.e;
        if (bundle != null && bundle.getBoolean("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", false)) {
            if (x27Var.d) {
                kiaVar = v27.f;
                qo8Var = v27.h;
            } else {
                kiaVar = v27.g;
                qo8Var = v27.i;
            }
            return gmc.h0(dye.c(new v27(kiaVar, qo8Var, null, null, null)), new et6(this, x27Var, (byte) 2));
        }
        s(x27Var, v27Var);
        return dye.c(v27Var);
    }

    public final ku5 m(x27 x27Var) {
        q(x27Var);
        this.e.getClass();
        return dye.c(new jja(-6));
    }

    public final void n(x27 x27Var) {
        q(x27Var);
        this.e.getClass();
    }

    public final jka o(x27 x27Var, fi9 fi9Var, final int i, final long j) {
        q(x27Var);
        this.e.getClass();
        return gmc.h0(iuf.I(fi9Var), new ky() {
            @Override
            public final le6 apply(Object obj) {
                return dye.c(new y27((List) obj, i, j));
            }
        });
    }

    public final void p() {
        boolean z;
        zpd.e("MediaSessionImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + gmc.a + "] [" + iz6.b() + "]");
        synchronized (this.a) {
            if (this.v) {
                return;
            }
            this.v = true;
            x37 x37Var = this.d;
            rn6 rn6Var = x37Var.a;
            if (rn6Var != null) {
                x37Var.removeCallbacks(rn6Var);
                x37Var.a = null;
            }
            this.l.removeCallbacksAndMessages(null);
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            try {
            } catch (Exception e) {
                zpd.g("MediaSessionImpl", "Exception thrown while closing", e);
            }
            if (this.l.getLooper().getThread().isAlive()) {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                gmc.X(this.l, new rn6(this, atomicBoolean, countDownLatch, (byte) 11));
                z = countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                if (z && atomicBoolean.compareAndSet(false, true)) {
                    try {
                        this.h.n0();
                        this.g.T();
                        return;
                    } catch (RuntimeException e2) {
                        zpd.g("MediaSessionImpl", "Exception thrown during emergency main thread release fallback", e2);
                        return;
                    }
                }
            }
            z = false;
            if (z) {
            }
        }
    }

    public final x27 q(x27 x27Var) {
        x27 e;
        if (this.x && j(x27Var) && (e = e()) != null) {
            return e;
        }
        return x27Var;
    }

    public final void r() {
        long j = this.w;
        Handler handler = this.l;
        t37 t37Var = this.n;
        handler.removeCallbacks(t37Var);
        if (this.q && j > 0) {
            if (this.t.k() || this.t.d()) {
                handler.postDelayed(t37Var, j);
            }
        }
    }

    public final void s(x27 x27Var, v27 v27Var) {
        if (h(x27Var)) {
            v27Var.getClass();
            boolean z = true;
            this.x = true;
            wu5 wu5Var = v27Var.d;
            z27 z27Var = this.k;
            if (wu5Var == null) {
                a47 a47Var = z27Var.a;
                a47Var.t();
                wu5Var = a47Var.z;
            }
            boolean isEmpty = wu5Var.isEmpty();
            r47 r47Var = this.h;
            if (isEmpty) {
                wu5 wu5Var2 = v27Var.c;
                if (wu5Var2 == null) {
                    a47 a47Var2 = z27Var.a;
                    a47Var2.t();
                    wu5Var2 = a47Var2.y;
                }
                r47Var.x = wu5Var2;
            } else {
                r47Var.y = wu5Var;
                r47Var.p0();
            }
            kia kiaVar = v27Var.a;
            qo8 qo8Var = v27Var.b;
            if (r47Var.A.a(17) == qo8Var.a(17)) {
                z = false;
            }
            r47Var.z = kiaVar;
            r47Var.A = qo8Var;
            if (!r47Var.y.isEmpty()) {
                r47Var.p0();
            }
            a47 a47Var3 = r47Var.j;
            if (z) {
                a47Var3.t();
                r47Var.m0(new m47(r47Var, a47Var3.t, (byte) 0));
                return;
            }
            a47Var3.t();
            r47Var.q0(a47Var3.t);
        }
    }

    public final void t() {
        if (Looper.myLooper() == this.l.getLooper()) {
            return;
        }
        irb.b("Player callback method is called from a wrong thread. See javadoc of MediaSession for details.");
    }
}
