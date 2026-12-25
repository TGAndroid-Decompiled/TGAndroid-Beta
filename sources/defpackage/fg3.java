package defpackage;

import android.media.DeniedByServerException;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
public final class fg3 implements dy3 {
    public final List a;
    public final gd4 b;
    public final la7 c;
    public final wvd d;
    public final boolean e;
    public final boolean f;
    public final HashMap g;
    public final a23 h;
    public final jxe i;
    public final jw8 j;
    public final tq4 k;
    public final UUID l;
    public final Looper m;
    public final c1 n;
    public final Object o;
    public byte p;
    public int q;
    public HandlerThread r;
    public dg3 s;
    public t05 t;
    public cy3 u;
    public byte[] v;
    public byte[] w;
    public ed4 x;
    public sp4 y;
    public fd4 z;

    public fg3(UUID uuid, gd4 gd4Var, la7 la7Var, wvd wvdVar, List list, boolean z, boolean z2, byte[] bArr, HashMap hashMap, tq4 tq4Var, Looper looper, jxe jxeVar, jw8 jw8Var) {
        this.l = uuid;
        this.c = la7Var;
        this.d = wvdVar;
        this.b = gd4Var;
        this.e = z;
        this.f = z2;
        if (bArr != null) {
            this.w = bArr;
            this.a = null;
        } else {
            list.getClass();
            this.a = DesugarCollections.unmodifiableList(list);
        }
        this.g = hashMap;
        this.k = tq4Var;
        this.h = new a23();
        this.i = jxeVar;
        this.j = jw8Var;
        this.p = (byte) 2;
        this.m = looper;
        this.n = new c1(this, looper, (byte) 2);
        this.o = new Object();
    }

    @Override
    public final UUID a() {
        p();
        return this.l;
    }

    @Override
    public final boolean b() {
        p();
        return this.e;
    }

    @Override
    public final void c(gy3 gy3Var) {
        p();
        int i = this.q;
        if (i <= 0) {
            b2e.d("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.q = i2;
        if (i2 == 0) {
            this.p = (byte) 0;
            c1 c1Var = this.n;
            String str = swc.a;
            c1Var.removeCallbacksAndMessages(null);
            this.s.b();
            this.s = null;
            this.r.quit();
            this.r = null;
            this.t = null;
            this.u = null;
            this.x = null;
            synchronized (this.o) {
                this.y = null;
            }
            this.z = null;
            byte[] bArr = this.v;
            if (bArr != null) {
                this.b.p(bArr);
                this.v = null;
            }
        }
        if (gy3Var != null) {
            this.h.g(gy3Var);
            if (this.h.c(gy3Var) == 0) {
                gy3Var.e();
            }
        }
        wvd wvdVar = this.d;
        int i3 = this.q;
        jg3 jg3Var = (jg3) wvdVar.b;
        if (i3 == 1 && jg3Var.I > 0 && jg3Var.w != -9223372036854775807L) {
            jg3Var.H.add(this);
            Handler handler = jg3Var.N;
            handler.getClass();
            handler.postAtTime(new hg3(this, (byte) 1), this, SystemClock.uptimeMillis() + jg3Var.w);
        } else if (i3 == 0) {
            jg3Var.x.remove(this);
            if (jg3Var.K == this) {
                jg3Var.K = null;
            }
            if (jg3Var.L == this) {
                jg3Var.L = null;
            }
            la7 la7Var = jg3Var.n;
            HashSet hashSet = (HashSet) la7Var.b;
            hashSet.remove(this);
            if (((fg3) la7Var.c) == this) {
                la7Var.c = null;
                if (!hashSet.isEmpty()) {
                    fg3 fg3Var = (fg3) hashSet.iterator().next();
                    la7Var.c = fg3Var;
                    fd4 c = fg3Var.b.c();
                    fg3Var.z = c;
                    dg3 dg3Var = fg3Var.s;
                    String str2 = swc.a;
                    c.getClass();
                    dg3Var.getClass();
                    dg3Var.obtainMessage(1, new eg3(on6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), c)).sendToTarget();
                }
            }
            if (jg3Var.w != -9223372036854775807L) {
                Handler handler2 = jg3Var.N;
                handler2.getClass();
                handler2.removeCallbacksAndMessages(this);
                jg3Var.H.remove(this);
            }
        }
        jg3Var.i();
    }

    @Override
    public final void d(gy3 gy3Var) {
        int i;
        p();
        boolean z = false;
        if (this.q < 0) {
            b2e.d("DefaultDrmSession", "Session reference count less than zero: " + this.q);
            this.q = 0;
        }
        if (gy3Var != null) {
            a23 a23Var = this.h;
            synchronized (a23Var.a) {
                ArrayList arrayList = new ArrayList(a23Var.d);
                arrayList.add(gy3Var);
                a23Var.d = DesugarCollections.unmodifiableList(arrayList);
                Integer num = (Integer) a23Var.b.get(gy3Var);
                if (num == null) {
                    HashSet hashSet = new HashSet(a23Var.c);
                    hashSet.add(gy3Var);
                    a23Var.c = DesugarCollections.unmodifiableSet(hashSet);
                }
                HashMap hashMap = a23Var.b;
                if (num != null) {
                    i = num.intValue() + 1;
                } else {
                    i = 1;
                }
                hashMap.put(gy3Var, Integer.valueOf(i));
            }
        }
        int i2 = this.q + 1;
        this.q = i2;
        if (i2 == 1) {
            if (this.p == 2) {
                z = true;
            }
            tjf.q(z);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.r = handlerThread;
            handlerThread.start();
            this.s = new dg3(this, this.r.getLooper());
            if (n()) {
                j(true);
            }
        } else if (gy3Var != null && k() && this.h.c(gy3Var) == 1) {
            gy3Var.c(this.p);
        }
        jg3 jg3Var = (jg3) this.d.b;
        if (jg3Var.w != -9223372036854775807L) {
            jg3Var.H.remove(this);
            Handler handler = jg3Var.N;
            handler.getClass();
            handler.removeCallbacksAndMessages(this);
        }
    }

    @Override
    public final int e() {
        p();
        return this.p;
    }

    @Override
    public final boolean f(String str) {
        p();
        byte[] bArr = this.v;
        bArr.getClass();
        return this.b.J(str, bArr);
    }

    @Override
    public final cy3 g() {
        p();
        if (this.p == 1) {
            return this.u;
        }
        return null;
    }

    @Override
    public final t05 h() {
        p();
        return this.t;
    }

    public final void i(ly2 ly2Var) {
        Set<gy3> set;
        a23 a23Var = this.h;
        synchronized (a23Var.a) {
            set = a23Var.c;
        }
        for (gy3 gy3Var : set) {
            ly2Var.accept(gy3Var);
        }
    }

    public final void j(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fg3.j(boolean):void");
    }

    public final boolean k() {
        byte b = this.p;
        if (b != 3 && b != 4) {
            return false;
        }
        return true;
    }

    public final void l(int i, Throwable th) {
        int i2;
        Set<gy3> set;
        if (th instanceof MediaDrm.MediaDrmStateException) {
            i2 = swc.C(swc.D(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        } else {
            if (!(th instanceof MediaDrmResetException)) {
                if (!(th instanceof NotProvisionedException) && !z6f.b(th)) {
                    if (th instanceof DeniedByServerException) {
                        i2 = 6007;
                    } else if (th instanceof huc) {
                        i2 = 6001;
                    } else if (th instanceof gg3) {
                        i2 = 6003;
                    } else if (th instanceof sa6) {
                        i2 = 6008;
                    } else if (i != 1) {
                        if (i == 2) {
                            i2 = 6004;
                        } else if (i != 3) {
                            qe8.d();
                            return;
                        }
                    }
                }
                i2 = 6002;
            }
            i2 = 6006;
        }
        this.u = new cy3(i2, th);
        b2e.e("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            a23 a23Var = this.h;
            synchronized (a23Var.a) {
                set = a23Var.c;
            }
            for (gy3 gy3Var : set) {
                gy3Var.d((Exception) th);
            }
        } else if (th instanceof Error) {
            if (!z6f.c(th) && !z6f.b(th)) {
                throw ((Error) th);
            }
        } else {
            fv3.f("Unexpected Throwable subclass", th);
            return;
        }
        if (this.p != 4) {
            this.p = (byte) 1;
        }
    }

    public final void m(Throwable th, boolean z) {
        int i;
        if (!(th instanceof NotProvisionedException) && !z6f.b(th)) {
            if (z) {
                i = 1;
            } else {
                i = 2;
            }
            l(i, th);
            return;
        }
        this.c.L(this);
    }

    public final boolean n() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fg3.n():boolean");
    }

    public final void o(int i, boolean z, byte[] bArr) {
        try {
            synchronized (this.o) {
                this.y = new sp4((byte) 13);
                List list = this.a;
                if (list != null) {
                    x06.q(list);
                }
            }
            ed4 x = this.b.x(bArr, this.a, i, this.g);
            this.x = x;
            dg3 dg3Var = this.s;
            String str = swc.a;
            x.getClass();
            dg3Var.getClass();
            dg3Var.obtainMessage(2, new eg3(on6.h.getAndIncrement(), z, SystemClock.elapsedRealtime(), x)).sendToTarget();
        } catch (Exception | NoSuchMethodError e) {
            m(e, true);
        }
    }

    public final void p() {
        Thread currentThread = Thread.currentThread();
        Looper looper = this.m;
        if (currentThread != looper.getThread()) {
            b2e.h("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + looper.getThread().getName(), new IllegalStateException());
        }
    }
}
