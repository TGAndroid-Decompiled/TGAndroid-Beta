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
public final class u17 {
    public static final sfa B = new sfa(1);
    public static final hlb C = i6f.a(new i50((byte) 5));
    public final Bundle A;
    public final Object a = new Object();
    public final Uri b;
    public final s17 c;
    public final r17 d;
    public final jqf e;
    public final Context f;
    public final o37 g;
    public final m27 h;
    public final String i;
    public final wfa j;
    public final v07 k;
    public final Handler l;
    public final vk0 m;
    public final o17 n;
    public final Handler o;
    public final boolean p;
    public final boolean q;
    public final se9 r;
    public pl8 s;
    public tl8 t;
    public hs6 u;
    public boolean v;
    public final short w;
    public boolean x;
    public final se9 y;
    public final se9 z;

    public u17(v07 v07Var, Context context, String str, il8 il8Var, se9 se9Var, se9 se9Var2, se9 se9Var3, jqf jqfVar, Bundle bundle, Bundle bundle2, vk0 vk0Var) {
        amd.e("MediaSessionImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + gic.a + "]");
        this.k = v07Var;
        this.f = context;
        this.i = str;
        this.y = se9Var;
        this.z = se9Var2;
        this.r = se9Var3;
        this.e = jqfVar;
        this.A = bundle2;
        this.m = vk0Var;
        this.p = true;
        this.q = true;
        o37 o37Var = new o37(this);
        this.g = o37Var;
        this.o = new Handler(Looper.getMainLooper());
        Looper B0 = il8Var.B0();
        Handler handler = new Handler(B0);
        this.l = handler;
        this.s = pl8.H;
        this.c = new s17(this, B0);
        this.d = new r17(this, B0);
        Uri build = new Uri.Builder().scheme("androidx").authority("media3.session").appendPath(str).build();
        this.b = build;
        m27 m27Var = new m27(this, build, handler, bundle, se9Var, se9Var2, r07.f, r07.h, bundle2);
        this.h = m27Var;
        this.j = new wfa(Process.myUid(), context.getPackageName(), o37Var, bundle, ((c17) m27Var.p.b).c.b);
        tl8 tl8Var = new tl8(il8Var);
        this.t = tl8Var;
        gic.X(handler, new lr6(this, tl8Var, (byte) 12));
        this.w = (short) 3000;
        this.n = new o17(this, (byte) 1);
        gic.X(handler, new o17(this, (byte) 2));
    }

    public static boolean j(t07 t07Var) {
        if (t07Var != null && Objects.equals(t07Var.a.a.a, "com.android.systemui")) {
            return true;
        }
        return false;
    }

    public final boolean a(android.view.KeyEvent r8, boolean r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u17.a(android.view.KeyEvent, boolean, boolean):boolean");
    }

    public final ub6 b(t07 t07Var, zp6 zp6Var) {
        int i;
        ub6 ub6Var;
        o37 o37Var = this.g;
        try {
            tz0 S = o37Var.b.S(t07Var);
            if (S != null) {
                vda a = S.a(B);
                i = a.n;
                ub6Var = a;
            } else if (!g(t07Var)) {
                return due.c(new sfa(-100));
            } else {
                i = 0;
                ub6Var = due.c(new sfa(0));
            }
            s07 s07Var = t07Var.e;
            if (s07Var != null) {
                Bundle bundle = Bundle.EMPTY;
                s07Var.a(i, (tea) zp6Var.b);
            }
            return ub6Var;
        } catch (DeadObjectException unused) {
            o37Var.b.k0(t07Var);
            return due.c(new sfa(-100));
        } catch (RemoteException e) {
            amd.g("MediaSessionImpl", "Exception in " + t07Var, e);
            return due.c(new sfa(-1));
        }
    }

    public final void c(t07 t07Var, t17 t17Var) {
        int i;
        o37 o37Var = this.g;
        try {
            tz0 S = o37Var.b.S(t07Var);
            if (S != null) {
                i = S.d();
            } else if (g(t07Var)) {
                i = 0;
            } else {
                return;
            }
            s07 s07Var = t07Var.e;
            if (s07Var != null) {
                t17Var.b(s07Var, i);
            }
        } catch (DeadObjectException unused) {
            o37Var.b.k0(t07Var);
        } catch (RemoteException e) {
            amd.g("MediaSessionImpl", "Exception in " + t07Var, e);
        }
    }

    public final void d(t17 t17Var) {
        is5 M = this.g.b.M();
        for (int i = 0; i < M.size(); i++) {
            c((t07) M.get(i), t17Var);
        }
        try {
            t17Var.b(this.h.l, 0);
        } catch (RemoteException e) {
            amd.d("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final t07 e() {
        t();
        is5 M = this.g.b.M();
        for (int i = 0; i < M.size(); i++) {
            t07 t07Var = (t07) M.get(i);
            if (h(t07Var)) {
                return t07Var;
            }
        }
        return null;
    }

    public final void f(el8 el8Var) {
        this.c.a(false, false);
        d(new zp6(el8Var, (byte) 4));
        try {
            x70 x70Var = this.h.l;
            vg3 vg3Var = this.s.s;
            x70Var.n();
        } catch (RemoteException e) {
            amd.d("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final boolean g(t07 t07Var) {
        if (!this.g.b.Y(t07Var) && !this.h.g.Y(t07Var)) {
            return false;
        }
        return true;
    }

    public final boolean h(t07 t07Var) {
        if (!Objects.equals(t07Var.a.a.a, this.f.getPackageName()) || t07Var.b == 0 || !new Bundle(t07Var.f).getBoolean("androidx.media3.session.MediaNotificationManager", false)) {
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

    public final ub6 k(t07 t07Var, se9 se9Var) {
        q(t07Var);
        this.e.getClass();
        return jqf.I(se9Var);
    }

    public final ub6 l(t07 t07Var) {
        uea ueaVar;
        el8 el8Var;
        is5 q;
        is5 is5Var;
        is5 is5Var2;
        is5 q2;
        if (this.x && j(t07Var)) {
            m27 m27Var = this.h;
            m27Var.getClass();
            uea ueaVar2 = uea.b;
            el8 el8Var2 = el8.b;
            uea ueaVar3 = m27Var.z;
            ueaVar3.getClass();
            el8 el8Var3 = m27Var.A;
            el8Var3.getClass();
            if (!m27Var.y.isEmpty()) {
                is5 is5Var3 = m27Var.y;
                if (is5Var3 == null) {
                    q2 = null;
                } else {
                    q2 = is5.q(is5Var3);
                }
                is5Var2 = q2;
                is5Var = null;
            } else {
                is5 is5Var4 = m27Var.x;
                if (is5Var4 == null) {
                    q = null;
                } else {
                    q = is5.q(is5Var4);
                }
                is5Var = q;
                is5Var2 = null;
            }
            return due.c(new r07(ueaVar3, el8Var3, is5Var, is5Var2, null));
        }
        this.e.getClass();
        Object obj = v07.c;
        v07 v07Var = this.k;
        r07 r07Var = v07Var.b;
        if (r07Var == null) {
            Bundle l = wt2.l("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", true);
            uea ueaVar4 = uea.b;
            el8 el8Var4 = el8.b;
            uea ueaVar5 = uea.b;
            ueaVar5.getClass();
            el8 el8Var5 = el8.b;
            el8Var5.getClass();
            r07 r07Var2 = new r07(ueaVar5, el8Var5, null, null, l);
            v07Var.b = r07Var2;
            r07Var = r07Var2;
        }
        Bundle bundle = r07Var.e;
        if (bundle != null && bundle.getBoolean("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", false)) {
            if (t07Var.d) {
                ueaVar = r07.f;
                el8Var = r07.h;
            } else {
                ueaVar = r07.g;
                el8Var = r07.i;
            }
            return gic.h0(due.c(new r07(ueaVar, el8Var, null, null, null)), new pq6(this, t07Var, (byte) 1));
        }
        s(t07Var, r07Var);
        return due.c(r07Var);
    }

    public final wr5 m(t07 t07Var) {
        q(t07Var);
        this.e.getClass();
        return due.c(new sfa(-6));
    }

    public final void n(t07 t07Var) {
        q(t07Var);
        this.e.getClass();
    }

    public final sga o(t07 t07Var, se9 se9Var, final int i, final long j) {
        q(t07Var);
        this.e.getClass();
        return gic.h0(jqf.I(se9Var), new yx() {
            @Override
            public final ub6 apply(Object obj) {
                return due.c(new u07((List) obj, i, j));
            }
        });
    }

    public final void p() {
        boolean z;
        amd.e("MediaSessionImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + gic.a + "] [" + cx6.b() + "]");
        synchronized (this.a) {
            if (this.v) {
                return;
            }
            this.v = true;
            r17 r17Var = this.d;
            il6 il6Var = r17Var.a;
            if (il6Var != null) {
                r17Var.removeCallbacks(il6Var);
                r17Var.a = null;
            }
            this.l.removeCallbacksAndMessages(null);
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            try {
            } catch (Exception e) {
                amd.g("MediaSessionImpl", "Exception thrown while closing", e);
            }
            if (this.l.getLooper().getThread().isAlive()) {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                gic.X(this.l, new il6(this, atomicBoolean, countDownLatch, (byte) 9));
                z = countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                if (z && atomicBoolean.compareAndSet(false, true)) {
                    try {
                        this.h.n0();
                        this.g.T();
                        return;
                    } catch (RuntimeException e2) {
                        amd.g("MediaSessionImpl", "Exception thrown during emergency main thread release fallback", e2);
                        return;
                    }
                }
            }
            z = false;
            if (z) {
            }
        }
    }

    public final t07 q(t07 t07Var) {
        t07 e;
        if (this.x && j(t07Var) && (e = e()) != null) {
            return e;
        }
        return t07Var;
    }

    public final void r() {
        long j = this.w;
        Handler handler = this.l;
        o17 o17Var = this.n;
        handler.removeCallbacks(o17Var);
        if (this.q && j > 0) {
            if (this.t.g() || this.t.f()) {
                handler.postDelayed(o17Var, j);
            }
        }
    }

    public final void s(t07 t07Var, r07 r07Var) {
        if (h(t07Var)) {
            r07Var.getClass();
            boolean z = true;
            this.x = true;
            is5 is5Var = r07Var.d;
            v07 v07Var = this.k;
            if (is5Var == null) {
                u17 u17Var = v07Var.a;
                u17Var.t();
                is5Var = u17Var.z;
            }
            boolean isEmpty = is5Var.isEmpty();
            m27 m27Var = this.h;
            if (isEmpty) {
                is5 is5Var2 = r07Var.c;
                if (is5Var2 == null) {
                    u17 u17Var2 = v07Var.a;
                    u17Var2.t();
                    is5Var2 = u17Var2.y;
                }
                m27Var.x = is5Var2;
            } else {
                m27Var.y = is5Var;
                m27Var.p0();
            }
            uea ueaVar = r07Var.a;
            el8 el8Var = r07Var.b;
            if (m27Var.A.a(17) == el8Var.a(17)) {
                z = false;
            }
            m27Var.z = ueaVar;
            m27Var.A = el8Var;
            if (!m27Var.y.isEmpty()) {
                m27Var.p0();
            }
            u17 u17Var3 = m27Var.j;
            if (z) {
                u17Var3.t();
                m27Var.m0(new g27(m27Var, u17Var3.t, (byte) 0));
                return;
            }
            u17Var3.t();
            m27Var.q0(u17Var3.t);
        }
    }

    public final void t() {
        if (Looper.myLooper() == this.l.getLooper()) {
            return;
        }
        jnb.g("Player callback method is called from a wrong thread. See javadoc of MediaSession for details.");
    }
}
