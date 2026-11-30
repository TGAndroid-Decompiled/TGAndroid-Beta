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
public final class cb3 implements tr3 {
    public final List a;
    public final m64 b;
    public final uy6 c;
    public final wj6 d;
    public final boolean e;
    public final boolean f;
    public final HashMap g;
    public final nx2 h;
    public final w9f i;
    public final ki8 j;
    public final si4 k;
    public final UUID l;
    public final Looper m;
    public final d1 n;
    public final Object o;
    public byte p;
    public int q;
    public HandlerThread r;
    public ab3 s;
    public ls4 t;
    public sr3 u;
    public byte[] v;
    public byte[] w;
    public k64 x;
    public ui4 y;
    public l64 z;

    public cb3(UUID uuid, m64 m64Var, uy6 uy6Var, wj6 wj6Var, List list, boolean z, boolean z2, byte[] bArr, HashMap hashMap, si4 si4Var, Looper looper, w9f w9fVar, ki8 ki8Var) {
        this.l = uuid;
        this.c = uy6Var;
        this.d = wj6Var;
        this.b = m64Var;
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
        this.k = si4Var;
        this.h = new nx2();
        this.i = w9fVar;
        this.j = ki8Var;
        this.p = (byte) 2;
        this.m = looper;
        this.n = new d1(this, looper, (byte) 2);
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
    public final void c(wr3 wr3Var) {
        p();
        int i = this.q;
        if (i <= 0) {
            bid.c("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.q = i2;
        if (i2 == 0) {
            this.p = (byte) 0;
            d1 d1Var = this.n;
            String str = xec.a;
            d1Var.removeCallbacksAndMessages(null);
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
                this.b.k(bArr);
                this.v = null;
            }
        }
        if (wr3Var != null) {
            this.h.i(wr3Var);
            if (this.h.h(wr3Var) == 0) {
                wr3Var.e();
            }
        }
        wj6 wj6Var = this.d;
        int i3 = this.q;
        fb3 fb3Var = (fb3) wj6Var.b;
        if (i3 == 1 && fb3Var.F > 0 && fb3Var.w != -9223372036854775807L) {
            fb3Var.E.add(this);
            Handler handler = fb3Var.K;
            handler.getClass();
            handler.postAtTime(new ee2(this, (byte) 27), this, SystemClock.uptimeMillis() + fb3Var.w);
        } else if (i3 == 0) {
            fb3Var.x.remove(this);
            if (fb3Var.H == this) {
                fb3Var.H = null;
            }
            if (fb3Var.I == this) {
                fb3Var.I = null;
            }
            uy6 uy6Var = fb3Var.n;
            HashSet hashSet = (HashSet) uy6Var.b;
            hashSet.remove(this);
            if (((cb3) uy6Var.c) == this) {
                uy6Var.c = null;
                if (!hashSet.isEmpty()) {
                    cb3 cb3Var = (cb3) hashSet.iterator().next();
                    uy6Var.c = cb3Var;
                    l64 d = cb3Var.b.d();
                    cb3Var.z = d;
                    ab3 ab3Var = cb3Var.s;
                    String str2 = xec.a;
                    d.getClass();
                    ab3Var.getClass();
                    ab3Var.obtainMessage(1, new bb3(nb6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), d)).sendToTarget();
                }
            }
            if (fb3Var.w != -9223372036854775807L) {
                Handler handler2 = fb3Var.K;
                handler2.getClass();
                handler2.removeCallbacksAndMessages(this);
                fb3Var.E.remove(this);
            }
        }
        fb3Var.i();
    }

    @Override
    public final void d(wr3 wr3Var) {
        int i;
        p();
        boolean z = false;
        if (this.q < 0) {
            bid.c("DefaultDrmSession", "Session reference count less than zero: " + this.q);
            this.q = 0;
        }
        if (wr3Var != null) {
            nx2 nx2Var = this.h;
            synchronized (nx2Var.a) {
                ArrayList arrayList = new ArrayList(nx2Var.d);
                arrayList.add(wr3Var);
                nx2Var.d = DesugarCollections.unmodifiableList(arrayList);
                Integer num = (Integer) nx2Var.b.get(wr3Var);
                if (num == null) {
                    HashSet hashSet = new HashSet(nx2Var.c);
                    hashSet.add(wr3Var);
                    nx2Var.c = DesugarCollections.unmodifiableSet(hashSet);
                }
                HashMap hashMap = nx2Var.b;
                if (num != null) {
                    i = num.intValue() + 1;
                } else {
                    i = 1;
                }
                hashMap.put(wr3Var, Integer.valueOf(i));
            }
        }
        int i2 = this.q + 1;
        this.q = i2;
        if (i2 == 1) {
            if (this.p == 2) {
                z = true;
            }
            yye.p(z);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.r = handlerThread;
            handlerThread.start();
            this.s = new ab3(this, this.r.getLooper());
            if (n()) {
                j(true);
            }
        } else if (wr3Var != null && k() && this.h.h(wr3Var) == 1) {
            wr3Var.c(this.p);
        }
        fb3 fb3Var = (fb3) this.d.b;
        if (fb3Var.w != -9223372036854775807L) {
            fb3Var.E.remove(this);
            Handler handler = fb3Var.K;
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
        return this.b.z(str, bArr);
    }

    @Override
    public final sr3 g() {
        p();
        if (this.p == 1) {
            return this.u;
        }
        return null;
    }

    @Override
    public final ls4 h() {
        p();
        return this.t;
    }

    public final void i(xt2 xt2Var) {
        Set<wr3> set;
        nx2 nx2Var = this.h;
        synchronized (nx2Var.a) {
            set = nx2Var.c;
        }
        for (wr3 wr3Var : set) {
            xt2Var.accept(wr3Var);
        }
    }

    public final void j(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cb3.j(boolean):void");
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
        Set<wr3> set;
        if (th instanceof MediaDrm.MediaDrmStateException) {
            i2 = xec.A(xec.B(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        } else {
            if (!(th instanceof MediaDrmResetException)) {
                if (!(th instanceof NotProvisionedException) && !fme.b(th)) {
                    if (th instanceof DeniedByServerException) {
                        i2 = 6007;
                    } else if (th instanceof xcc) {
                        i2 = 6001;
                    } else if (th instanceof db3) {
                        i2 = 6003;
                    } else if (th instanceof vy5) {
                        i2 = 6008;
                    } else if (i != 1) {
                        if (i == 2) {
                            i2 = 6004;
                        } else if (i != 3) {
                            q09.c();
                            return;
                        }
                    }
                }
                i2 = 6002;
            }
            i2 = 6006;
        }
        this.u = new sr3(i2, th);
        bid.d("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            nx2 nx2Var = this.h;
            synchronized (nx2Var.a) {
                set = nx2Var.c;
            }
            for (wr3 wr3Var : set) {
                wr3Var.d((Exception) th);
            }
        } else if (th instanceof Error) {
            if (!fme.c(th) && !fme.b(th)) {
                throw ((Error) th);
            }
        } else {
            bv3.f("Unexpected Throwable subclass", th);
            return;
        }
        if (this.p != 4) {
            this.p = (byte) 1;
        }
    }

    public final void m(Throwable th, boolean z) {
        int i;
        if (!(th instanceof NotProvisionedException) && !fme.b(th)) {
            if (z) {
                i = 1;
            } else {
                i = 2;
            }
            l(i, th);
            return;
        }
        this.c.J(this);
    }

    public final boolean n() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cb3.n():boolean");
    }

    public final void o(int i, boolean z, byte[] bArr) {
        try {
            synchronized (this.o) {
                this.y = new ui4((byte) 9);
                List list = this.a;
                if (list != null) {
                    op5.q(list);
                }
            }
            k64 u = this.b.u(bArr, this.a, i, this.g);
            this.x = u;
            ab3 ab3Var = this.s;
            String str = xec.a;
            u.getClass();
            ab3Var.getClass();
            ab3Var.obtainMessage(2, new bb3(nb6.h.getAndIncrement(), z, SystemClock.elapsedRealtime(), u)).sendToTarget();
        } catch (Exception | NoSuchMethodError e) {
            m(e, true);
        }
    }

    public final void p() {
        Thread currentThread = Thread.currentThread();
        Looper looper = this.m;
        if (currentThread != looper.getThread()) {
            bid.g("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + looper.getThread().getName(), new IllegalStateException());
        }
    }
}
