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
public final class v17 {
    public static final tfa B = new tfa(1);
    public static final ilb C = j6f.a(new i50((byte) 5));
    public final Bundle A;
    public final Object a = new Object();
    public final Uri b;
    public final t17 c;
    public final s17 d;
    public final kqf e;
    public final Context f;
    public final p37 g;
    public final n27 h;
    public final String i;
    public final xfa j;
    public final w07 k;
    public final Handler l;
    public final vk0 m;
    public final p17 n;
    public final Handler o;
    public final boolean p;
    public final boolean q;
    public final te9 r;
    public ql8 s;
    public ul8 t;
    public is6 u;
    public boolean v;
    public final short w;
    public boolean x;
    public final te9 y;
    public final te9 z;

    public v17(w07 w07Var, Context context, String str, jl8 jl8Var, te9 te9Var, te9 te9Var2, te9 te9Var3, kqf kqfVar, Bundle bundle, Bundle bundle2, vk0 vk0Var) {
        bmd.e("MediaSessionImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + hic.a + "]");
        this.k = w07Var;
        this.f = context;
        this.i = str;
        this.y = te9Var;
        this.z = te9Var2;
        this.r = te9Var3;
        this.e = kqfVar;
        this.A = bundle2;
        this.m = vk0Var;
        this.p = true;
        this.q = true;
        p37 p37Var = new p37(this);
        this.g = p37Var;
        this.o = new Handler(Looper.getMainLooper());
        Looper B0 = jl8Var.B0();
        Handler handler = new Handler(B0);
        this.l = handler;
        this.s = ql8.H;
        this.c = new t17(this, B0);
        this.d = new s17(this, B0);
        Uri build = new Uri.Builder().scheme("androidx").authority("media3.session").appendPath(str).build();
        this.b = build;
        n27 n27Var = new n27(this, build, handler, bundle, te9Var, te9Var2, s07.f, s07.h, bundle2);
        this.h = n27Var;
        this.j = new xfa(Process.myUid(), context.getPackageName(), p37Var, bundle, ((d17) n27Var.p.b).c.b);
        ul8 ul8Var = new ul8(jl8Var);
        this.t = ul8Var;
        hic.X(handler, new mr6(this, ul8Var, (byte) 12));
        this.w = (short) 3000;
        this.n = new p17(this, (byte) 1);
        hic.X(handler, new p17(this, (byte) 2));
    }

    public static boolean j(u07 u07Var) {
        if (u07Var != null && Objects.equals(u07Var.a.a.a, "com.android.systemui")) {
            return true;
        }
        return false;
    }

    public final boolean a(android.view.KeyEvent r8, boolean r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v17.a(android.view.KeyEvent, boolean, boolean):boolean");
    }

    public final vb6 b(u07 u07Var, aq6 aq6Var) {
        int i;
        vb6 vb6Var;
        p37 p37Var = this.g;
        try {
            tz0 S = p37Var.b.S(u07Var);
            if (S != null) {
                wda a = S.a(B);
                i = a.n;
                vb6Var = a;
            } else if (!g(u07Var)) {
                return eue.c(new tfa(-100));
            } else {
                i = 0;
                vb6Var = eue.c(new tfa(0));
            }
            t07 t07Var = u07Var.e;
            if (t07Var != null) {
                Bundle bundle = Bundle.EMPTY;
                t07Var.a(i, (uea) aq6Var.b);
            }
            return vb6Var;
        } catch (DeadObjectException unused) {
            p37Var.b.k0(u07Var);
            return eue.c(new tfa(-100));
        } catch (RemoteException e) {
            bmd.g("MediaSessionImpl", "Exception in " + u07Var, e);
            return eue.c(new tfa(-1));
        }
    }

    public final void c(u07 u07Var, u17 u17Var) {
        int i;
        p37 p37Var = this.g;
        try {
            tz0 S = p37Var.b.S(u07Var);
            if (S != null) {
                i = S.d();
            } else if (g(u07Var)) {
                i = 0;
            } else {
                return;
            }
            t07 t07Var = u07Var.e;
            if (t07Var != null) {
                u17Var.b(t07Var, i);
            }
        } catch (DeadObjectException unused) {
            p37Var.b.k0(u07Var);
        } catch (RemoteException e) {
            bmd.g("MediaSessionImpl", "Exception in " + u07Var, e);
        }
    }

    public final void d(u17 u17Var) {
        js5 M = this.g.b.M();
        for (int i = 0; i < M.size(); i++) {
            c((u07) M.get(i), u17Var);
        }
        try {
            u17Var.b(this.h.l, 0);
        } catch (RemoteException e) {
            bmd.d("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final u07 e() {
        t();
        js5 M = this.g.b.M();
        for (int i = 0; i < M.size(); i++) {
            u07 u07Var = (u07) M.get(i);
            if (h(u07Var)) {
                return u07Var;
            }
        }
        return null;
    }

    public final void f(fl8 fl8Var) {
        this.c.a(false, false);
        d(new aq6(fl8Var, (byte) 4));
        try {
            x70 x70Var = this.h.l;
            vg3 vg3Var = this.s.s;
            x70Var.n();
        } catch (RemoteException e) {
            bmd.d("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final boolean g(u07 u07Var) {
        if (!this.g.b.Y(u07Var) && !this.h.g.Y(u07Var)) {
            return false;
        }
        return true;
    }

    public final boolean h(u07 u07Var) {
        if (!Objects.equals(u07Var.a.a.a, this.f.getPackageName()) || u07Var.b == 0 || !new Bundle(u07Var.f).getBoolean("androidx.media3.session.MediaNotificationManager", false)) {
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

    public final vb6 k(u07 u07Var, te9 te9Var) {
        q(u07Var);
        this.e.getClass();
        return kqf.I(te9Var);
    }

    public final vb6 l(u07 u07Var) {
        vea veaVar;
        fl8 fl8Var;
        js5 q;
        js5 js5Var;
        js5 js5Var2;
        js5 q2;
        if (this.x && j(u07Var)) {
            n27 n27Var = this.h;
            n27Var.getClass();
            vea veaVar2 = vea.b;
            fl8 fl8Var2 = fl8.b;
            vea veaVar3 = n27Var.z;
            veaVar3.getClass();
            fl8 fl8Var3 = n27Var.A;
            fl8Var3.getClass();
            if (!n27Var.y.isEmpty()) {
                js5 js5Var3 = n27Var.y;
                if (js5Var3 == null) {
                    q2 = null;
                } else {
                    q2 = js5.q(js5Var3);
                }
                js5Var2 = q2;
                js5Var = null;
            } else {
                js5 js5Var4 = n27Var.x;
                if (js5Var4 == null) {
                    q = null;
                } else {
                    q = js5.q(js5Var4);
                }
                js5Var = q;
                js5Var2 = null;
            }
            return eue.c(new s07(veaVar3, fl8Var3, js5Var, js5Var2, null));
        }
        this.e.getClass();
        Object obj = w07.c;
        w07 w07Var = this.k;
        s07 s07Var = w07Var.b;
        if (s07Var == null) {
            Bundle l = wt2.l("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", true);
            vea veaVar4 = vea.b;
            fl8 fl8Var4 = fl8.b;
            vea veaVar5 = vea.b;
            veaVar5.getClass();
            fl8 fl8Var5 = fl8.b;
            fl8Var5.getClass();
            s07 s07Var2 = new s07(veaVar5, fl8Var5, null, null, l);
            w07Var.b = s07Var2;
            s07Var = s07Var2;
        }
        Bundle bundle = s07Var.e;
        if (bundle != null && bundle.getBoolean("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", false)) {
            if (u07Var.d) {
                veaVar = s07.f;
                fl8Var = s07.h;
            } else {
                veaVar = s07.g;
                fl8Var = s07.i;
            }
            return hic.h0(eue.c(new s07(veaVar, fl8Var, null, null, null)), new qq6(this, u07Var, (byte) 1));
        }
        s(u07Var, s07Var);
        return eue.c(s07Var);
    }

    public final xr5 m(u07 u07Var) {
        q(u07Var);
        this.e.getClass();
        return eue.c(new tfa(-6));
    }

    public final void n(u07 u07Var) {
        q(u07Var);
        this.e.getClass();
    }

    public final tga o(u07 u07Var, te9 te9Var, final int i, final long j) {
        q(u07Var);
        this.e.getClass();
        return hic.h0(kqf.I(te9Var), new yx() {
            @Override
            public final vb6 apply(Object obj) {
                return eue.c(new v07((List) obj, i, j));
            }
        });
    }

    public final void p() {
        boolean z;
        bmd.e("MediaSessionImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + hic.a + "] [" + dx6.b() + "]");
        synchronized (this.a) {
            if (this.v) {
                return;
            }
            this.v = true;
            s17 s17Var = this.d;
            jl6 jl6Var = s17Var.a;
            if (jl6Var != null) {
                s17Var.removeCallbacks(jl6Var);
                s17Var.a = null;
            }
            this.l.removeCallbacksAndMessages(null);
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            try {
            } catch (Exception e) {
                bmd.g("MediaSessionImpl", "Exception thrown while closing", e);
            }
            if (this.l.getLooper().getThread().isAlive()) {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                hic.X(this.l, new jl6(this, atomicBoolean, countDownLatch, (byte) 9));
                z = countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                if (z && atomicBoolean.compareAndSet(false, true)) {
                    try {
                        this.h.n0();
                        this.g.T();
                        return;
                    } catch (RuntimeException e2) {
                        bmd.g("MediaSessionImpl", "Exception thrown during emergency main thread release fallback", e2);
                        return;
                    }
                }
            }
            z = false;
            if (z) {
            }
        }
    }

    public final u07 q(u07 u07Var) {
        u07 e;
        if (this.x && j(u07Var) && (e = e()) != null) {
            return e;
        }
        return u07Var;
    }

    public final void r() {
        long j = this.w;
        Handler handler = this.l;
        p17 p17Var = this.n;
        handler.removeCallbacks(p17Var);
        if (this.q && j > 0) {
            if (this.t.g() || this.t.f()) {
                handler.postDelayed(p17Var, j);
            }
        }
    }

    public final void s(u07 u07Var, s07 s07Var) {
        if (h(u07Var)) {
            s07Var.getClass();
            boolean z = true;
            this.x = true;
            js5 js5Var = s07Var.d;
            w07 w07Var = this.k;
            if (js5Var == null) {
                v17 v17Var = w07Var.a;
                v17Var.t();
                js5Var = v17Var.z;
            }
            boolean isEmpty = js5Var.isEmpty();
            n27 n27Var = this.h;
            if (isEmpty) {
                js5 js5Var2 = s07Var.c;
                if (js5Var2 == null) {
                    v17 v17Var2 = w07Var.a;
                    v17Var2.t();
                    js5Var2 = v17Var2.y;
                }
                n27Var.x = js5Var2;
            } else {
                n27Var.y = js5Var;
                n27Var.p0();
            }
            vea veaVar = s07Var.a;
            fl8 fl8Var = s07Var.b;
            if (n27Var.A.a(17) == fl8Var.a(17)) {
                z = false;
            }
            n27Var.z = veaVar;
            n27Var.A = fl8Var;
            if (!n27Var.y.isEmpty()) {
                n27Var.p0();
            }
            v17 v17Var3 = n27Var.j;
            if (z) {
                v17Var3.t();
                n27Var.m0(new h27(n27Var, v17Var3.t, (byte) 0));
                return;
            }
            v17Var3.t();
            n27Var.q0(v17Var3.t);
        }
    }

    public final void t() {
        if (Looper.myLooper() == this.l.getLooper()) {
            return;
        }
        knb.g("Player callback method is called from a wrong thread. See javadoc of MediaSession for details.");
    }
}
