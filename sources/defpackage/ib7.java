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
public final class ib7 {
    public static final cta B = new cta(1);
    public static final vzb C = eof.a(new f70((byte) 5));
    public final Bundle A;
    public final Object a = new Object();
    public final Uri b;
    public final gb7 c;
    public final fb7 d;
    public final q6g e;
    public final Context f;
    public final cd7 g;
    public final ac7 h;
    public final String i;
    public final gta j;
    public final ja7 k;
    public final Handler l;
    public final tm0 m;
    public final cb7 n;
    public final Handler o;
    public final boolean p;
    public final boolean q;
    public final zq9 r;
    public lx8 s;
    public px8 t;
    public nd4 u;
    public boolean v;
    public final short w;
    public boolean x;
    public final zq9 y;
    public final zq9 z;

    public ib7(ja7 ja7Var, Context context, String str, ex8 ex8Var, zq9 zq9Var, zq9 zq9Var2, zq9 zq9Var3, q6g q6gVar, Bundle bundle, Bundle bundle2, tm0 tm0Var) {
        j3e.f("MediaSessionImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + ayc.a + "]");
        this.k = ja7Var;
        this.f = context;
        this.i = str;
        this.y = zq9Var;
        this.z = zq9Var2;
        this.r = zq9Var3;
        this.e = q6gVar;
        this.A = bundle2;
        this.m = tm0Var;
        this.p = true;
        this.q = true;
        cd7 cd7Var = new cd7(this);
        this.g = cd7Var;
        this.o = new Handler(Looper.getMainLooper());
        Looper B0 = ex8Var.B0();
        Handler handler = new Handler(B0);
        this.l = handler;
        this.s = lx8.H;
        this.c = new gb7(this, B0);
        this.d = new fb7(this, B0);
        Uri build = new Uri.Builder().scheme("androidx").authority("media3.session").appendPath(str).build();
        this.b = build;
        ac7 ac7Var = new ac7(this, build, handler, bundle, zq9Var, zq9Var2, fa7.f, fa7.h, bundle2);
        this.h = ac7Var;
        this.j = new gta(Process.myUid(), context.getPackageName(), cd7Var, bundle, ((qa7) ac7Var.p.b).c.b);
        px8 px8Var = new px8(ex8Var);
        this.t = px8Var;
        ayc.c0(handler, new kt6(this, px8Var, (byte) 27));
        this.w = (short) 3000;
        this.n = new cb7(this, (byte) 1);
        ayc.c0(handler, new cb7(this, (byte) 2));
    }

    public static boolean j(ha7 ha7Var) {
        if (ha7Var != null && Objects.equals(ha7Var.a.a.a, "com.android.systemui")) {
            return true;
        }
        return false;
    }

    public final boolean a(android.view.KeyEvent r8, boolean r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ib7.a(android.view.KeyEvent, boolean, boolean):boolean");
    }

    public final dl6 b(ha7 ha7Var, xs6 xs6Var) {
        int i;
        dl6 dl6Var;
        cd7 cd7Var = this.g;
        try {
            s11 V = cd7Var.b.V(ha7Var);
            if (V != null) {
                ara a = V.a(B);
                i = a.n;
                dl6Var = a;
            } else if (!g(ha7Var)) {
                return ybf.c(new cta(-100));
            } else {
                i = 0;
                dl6Var = ybf.c(new cta(0));
            }
            ga7 ga7Var = ha7Var.e;
            if (ga7Var != null) {
                Bundle bundle = Bundle.EMPTY;
                ga7Var.a(i, (dsa) xs6Var.b);
            }
            return dl6Var;
        } catch (DeadObjectException unused) {
            cd7Var.b.n0(ha7Var);
            return ybf.c(new cta(-100));
        } catch (RemoteException e) {
            j3e.h("MediaSessionImpl", "Exception in " + ha7Var, e);
            return ybf.c(new cta(-1));
        }
    }

    public final void c(ha7 ha7Var, hb7 hb7Var) {
        int i;
        cd7 cd7Var = this.g;
        try {
            s11 V = cd7Var.b.V(ha7Var);
            if (V != null) {
                i = V.d();
            } else if (g(ha7Var)) {
                i = 0;
            } else {
                return;
            }
            ga7 ga7Var = ha7Var.e;
            if (ga7Var != null) {
                hb7Var.f(ga7Var, i);
            }
        } catch (DeadObjectException unused) {
            cd7Var.b.n0(ha7Var);
        } catch (RemoteException e) {
            j3e.h("MediaSessionImpl", "Exception in " + ha7Var, e);
        }
    }

    public final void d(hb7 hb7Var) {
        b16 P = this.g.b.P();
        for (int i = 0; i < P.size(); i++) {
            c((ha7) P.get(i), hb7Var);
        }
        try {
            hb7Var.f(this.h.l, 0);
        } catch (RemoteException e) {
            j3e.e("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final ha7 e() {
        t();
        b16 P = this.g.b.P();
        for (int i = 0; i < P.size(); i++) {
            ha7 ha7Var = (ha7) P.get(i);
            if (h(ha7Var)) {
                return ha7Var;
            }
        }
        return null;
    }

    public final void f(ax8 ax8Var) {
        this.c.a(false, false);
        d(new xs6(ax8Var, (byte) 8));
        try {
            u90 u90Var = this.h.l;
            ll3 ll3Var = this.s.s;
            u90Var.n();
        } catch (RemoteException e) {
            j3e.e("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final boolean g(ha7 ha7Var) {
        if (!this.g.b.c0(ha7Var) && !this.h.g.c0(ha7Var)) {
            return false;
        }
        return true;
    }

    public final boolean h(ha7 ha7Var) {
        if (!Objects.equals(ha7Var.a.a.a, this.f.getPackageName()) || ha7Var.b == 0 || !new Bundle(ha7Var.f).getBoolean("androidx.media3.session.MediaNotificationManager", false)) {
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

    public final dl6 k(ha7 ha7Var, zq9 zq9Var) {
        q(ha7Var);
        this.e.getClass();
        return q6g.p(zq9Var);
    }

    public final dl6 l(ha7 ha7Var) {
        esa esaVar;
        ax8 ax8Var;
        b16 q;
        b16 b16Var;
        b16 b16Var2;
        b16 q2;
        if (this.x && j(ha7Var)) {
            ac7 ac7Var = this.h;
            ac7Var.getClass();
            esa esaVar2 = esa.b;
            ax8 ax8Var2 = ax8.b;
            esa esaVar3 = ac7Var.z;
            esaVar3.getClass();
            ax8 ax8Var3 = ac7Var.A;
            ax8Var3.getClass();
            if (!ac7Var.y.isEmpty()) {
                b16 b16Var3 = ac7Var.y;
                if (b16Var3 == null) {
                    q2 = null;
                } else {
                    q2 = b16.q(b16Var3);
                }
                b16Var2 = q2;
                b16Var = null;
            } else {
                b16 b16Var4 = ac7Var.x;
                if (b16Var4 == null) {
                    q = null;
                } else {
                    q = b16.q(b16Var4);
                }
                b16Var = q;
                b16Var2 = null;
            }
            return ybf.c(new fa7(esaVar3, ax8Var3, b16Var, b16Var2, null));
        }
        this.e.getClass();
        Object obj = ja7.c;
        ja7 ja7Var = this.k;
        fa7 fa7Var = ja7Var.b;
        if (fa7Var == null) {
            Bundle m = ax2.m("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", true);
            esa esaVar4 = esa.b;
            ax8 ax8Var4 = ax8.b;
            esa esaVar5 = esa.b;
            esaVar5.getClass();
            ax8 ax8Var5 = ax8.b;
            ax8Var5.getClass();
            fa7 fa7Var2 = new fa7(esaVar5, ax8Var5, null, null, m);
            ja7Var.b = fa7Var2;
            fa7Var = fa7Var2;
        }
        Bundle bundle = fa7Var.e;
        if (bundle != null && bundle.getBoolean("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", false)) {
            if (ha7Var.d) {
                esaVar = fa7.f;
                ax8Var = fa7.h;
            } else {
                esaVar = fa7.g;
                ax8Var = fa7.i;
            }
            return ayc.m0(ybf.c(new fa7(esaVar, ax8Var, null, null, null)), new wu6(this, ha7Var, (byte) 4));
        }
        s(ha7Var, fa7Var);
        return ybf.c(fa7Var);
    }

    public final q06 m(ha7 ha7Var) {
        q(ha7Var);
        this.e.getClass();
        return ybf.c(new cta(-6));
    }

    public final void n(ha7 ha7Var) {
        q(ha7Var);
        this.e.getClass();
    }

    public final dua o(ha7 ha7Var, zq9 zq9Var, final int i, final long j) {
        q(ha7Var);
        this.e.getClass();
        return ayc.m0(q6g.p(zq9Var), new pz() {
            @Override
            public final dl6 apply(Object obj) {
                return ybf.c(new ia7((List) obj, i, j));
            }
        });
    }

    public final void p() {
        boolean z;
        j3e.f("MediaSessionImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + ayc.a + "] [" + t67.b() + "]");
        synchronized (this.a) {
            if (this.v) {
                return;
            }
            this.v = true;
            fb7 fb7Var = this.d;
            yt6 yt6Var = fb7Var.a;
            if (yt6Var != null) {
                fb7Var.removeCallbacks(yt6Var);
                fb7Var.a = null;
            }
            this.l.removeCallbacksAndMessages(null);
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            try {
            } catch (Exception e) {
                j3e.h("MediaSessionImpl", "Exception thrown while closing", e);
            }
            if (this.l.getLooper().getThread().isAlive()) {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                ayc.c0(this.l, new yt6(this, atomicBoolean, countDownLatch, (byte) 15));
                z = countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                if (z && atomicBoolean.compareAndSet(false, true)) {
                    try {
                        this.h.n0();
                        this.g.T();
                        return;
                    } catch (RuntimeException e2) {
                        j3e.h("MediaSessionImpl", "Exception thrown during emergency main thread release fallback", e2);
                        return;
                    }
                }
            }
            z = false;
            if (z) {
            }
        }
    }

    public final ha7 q(ha7 ha7Var) {
        ha7 e;
        if (this.x && j(ha7Var) && (e = e()) != null) {
            return e;
        }
        return ha7Var;
    }

    public final void r() {
        long j = this.w;
        Handler handler = this.l;
        cb7 cb7Var = this.n;
        handler.removeCallbacks(cb7Var);
        if (this.q && j > 0) {
            if (this.t.g() || this.t.f()) {
                handler.postDelayed(cb7Var, j);
            }
        }
    }

    public final void s(ha7 ha7Var, fa7 fa7Var) {
        if (h(ha7Var)) {
            fa7Var.getClass();
            boolean z = true;
            this.x = true;
            b16 b16Var = fa7Var.d;
            ja7 ja7Var = this.k;
            if (b16Var == null) {
                ib7 ib7Var = ja7Var.a;
                ib7Var.t();
                b16Var = ib7Var.z;
            }
            boolean isEmpty = b16Var.isEmpty();
            ac7 ac7Var = this.h;
            if (isEmpty) {
                b16 b16Var2 = fa7Var.c;
                if (b16Var2 == null) {
                    ib7 ib7Var2 = ja7Var.a;
                    ib7Var2.t();
                    b16Var2 = ib7Var2.y;
                }
                ac7Var.x = b16Var2;
            } else {
                ac7Var.y = b16Var;
                ac7Var.p0();
            }
            esa esaVar = fa7Var.a;
            ax8 ax8Var = fa7Var.b;
            if (ac7Var.A.a(17) == ax8Var.a(17)) {
                z = false;
            }
            ac7Var.z = esaVar;
            ac7Var.A = ax8Var;
            if (!ac7Var.y.isEmpty()) {
                ac7Var.p0();
            }
            ib7 ib7Var3 = ac7Var.j;
            if (z) {
                ib7Var3.t();
                ac7Var.m0(new ub7(ac7Var, ib7Var3.t, (byte) 0));
                return;
            }
            ib7Var3.t();
            ac7Var.q0(ib7Var3.t);
        }
    }

    public final void t() {
        if (Looper.myLooper() == this.l.getLooper()) {
            return;
        }
        w5c.h("Player callback method is called from a wrong thread. See javadoc of MediaSession for details.");
    }
}
