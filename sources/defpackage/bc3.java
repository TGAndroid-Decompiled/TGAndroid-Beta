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
public final class bc3 implements rs3 {
    public final List a;
    public final h74 b;
    public final si2 c;
    public final rk6 d;
    public final boolean e;
    public final boolean f;
    public final HashMap g;
    public final ky2 h;
    public final iaf i;
    public final ti8 j;
    public final bj4 k;
    public final UUID l;
    public final Looper m;
    public final d1 n;
    public final Object o;
    public byte p;
    public int q;
    public HandlerThread r;
    public zb3 s;
    public qs4 t;
    public qs3 u;
    public byte[] v;
    public byte[] w;
    public f74 x;
    public tk3 y;
    public g74 z;

    public bc3(UUID uuid, h74 h74Var, si2 si2Var, rk6 rk6Var, List list, boolean z, boolean z2, byte[] bArr, HashMap hashMap, bj4 bj4Var, Looper looper, iaf iafVar, ti8 ti8Var) {
        this.l = uuid;
        this.c = si2Var;
        this.d = rk6Var;
        this.b = h74Var;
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
        this.k = bj4Var;
        this.h = new ky2();
        this.i = iafVar;
        this.j = ti8Var;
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
    public final void c(us3 us3Var) {
        p();
        int i = this.q;
        if (i <= 0) {
            rid.c("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.q = i2;
        if (i2 == 0) {
            this.p = (byte) 0;
            d1 d1Var = this.n;
            String str = ifc.a;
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
        if (us3Var != null) {
            this.h.i(us3Var);
            if (this.h.h(us3Var) == 0) {
                us3Var.e();
            }
        }
        rk6 rk6Var = this.d;
        int i3 = this.q;
        ec3 ec3Var = (ec3) rk6Var.b;
        if (i3 == 1 && ec3Var.F > 0 && ec3Var.w != -9223372036854775807L) {
            ec3Var.E.add(this);
            Handler handler = ec3Var.K;
            handler.getClass();
            handler.postAtTime(new rd2(this, (byte) 29), this, SystemClock.uptimeMillis() + ec3Var.w);
        } else if (i3 == 0) {
            ec3Var.x.remove(this);
            if (ec3Var.H == this) {
                ec3Var.H = null;
            }
            if (ec3Var.I == this) {
                ec3Var.I = null;
            }
            si2 si2Var = ec3Var.n;
            HashSet hashSet = (HashSet) si2Var.b;
            hashSet.remove(this);
            if (((bc3) si2Var.c) == this) {
                si2Var.c = null;
                if (!hashSet.isEmpty()) {
                    bc3 bc3Var = (bc3) hashSet.iterator().next();
                    si2Var.c = bc3Var;
                    g74 d = bc3Var.b.d();
                    bc3Var.z = d;
                    zb3 zb3Var = bc3Var.s;
                    String str2 = ifc.a;
                    d.getClass();
                    zb3Var.getClass();
                    zb3Var.obtainMessage(1, new ac3(ic6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), d)).sendToTarget();
                }
            }
            if (ec3Var.w != -9223372036854775807L) {
                Handler handler2 = ec3Var.K;
                handler2.getClass();
                handler2.removeCallbacksAndMessages(this);
                ec3Var.E.remove(this);
            }
        }
        ec3Var.i();
    }

    @Override
    public final void d(us3 us3Var) {
        int i;
        p();
        boolean z = false;
        if (this.q < 0) {
            rid.c("DefaultDrmSession", "Session reference count less than zero: " + this.q);
            this.q = 0;
        }
        if (us3Var != null) {
            ky2 ky2Var = this.h;
            synchronized (ky2Var.a) {
                ArrayList arrayList = new ArrayList(ky2Var.d);
                arrayList.add(us3Var);
                ky2Var.d = DesugarCollections.unmodifiableList(arrayList);
                Integer num = (Integer) ky2Var.b.get(us3Var);
                if (num == null) {
                    HashSet hashSet = new HashSet(ky2Var.c);
                    hashSet.add(us3Var);
                    ky2Var.c = DesugarCollections.unmodifiableSet(hashSet);
                }
                HashMap hashMap = ky2Var.b;
                if (num != null) {
                    i = num.intValue() + 1;
                } else {
                    i = 1;
                }
                hashMap.put(us3Var, Integer.valueOf(i));
            }
        }
        int i2 = this.q + 1;
        this.q = i2;
        if (i2 == 1) {
            if (this.p == 2) {
                z = true;
            }
            kze.p(z);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.r = handlerThread;
            handlerThread.start();
            this.s = new zb3(this, this.r.getLooper());
            if (n()) {
                j(true);
            }
        } else if (us3Var != null && k() && this.h.h(us3Var) == 1) {
            us3Var.c(this.p);
        }
        ec3 ec3Var = (ec3) this.d.b;
        if (ec3Var.w != -9223372036854775807L) {
            ec3Var.E.remove(this);
            Handler handler = ec3Var.K;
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
        return this.b.x(str, bArr);
    }

    @Override
    public final qs3 g() {
        p();
        if (this.p == 1) {
            return this.u;
        }
        return null;
    }

    @Override
    public final qs4 h() {
        p();
        return this.t;
    }

    public final void i(tu2 tu2Var) {
        Set<us3> set;
        ky2 ky2Var = this.h;
        synchronized (ky2Var.a) {
            set = ky2Var.c;
        }
        for (us3 us3Var : set) {
            tu2Var.accept(us3Var);
        }
    }

    public final void j(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bc3.j(boolean):void");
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
        Set<us3> set;
        if (th instanceof MediaDrm.MediaDrmStateException) {
            i2 = ifc.A(ifc.B(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        } else {
            if (!(th instanceof MediaDrmResetException)) {
                if (!(th instanceof NotProvisionedException) && !vme.b(th)) {
                    if (th instanceof DeniedByServerException) {
                        i2 = 6007;
                    } else if (th instanceof idc) {
                        i2 = 6001;
                    } else if (th instanceof cc3) {
                        i2 = 6003;
                    } else if (th instanceof qz5) {
                        i2 = 6008;
                    } else if (i != 1) {
                        if (i == 2) {
                            i2 = 6004;
                        } else if (i != 3) {
                            vr8.c();
                            return;
                        }
                    }
                }
                i2 = 6002;
            }
            i2 = 6006;
        }
        this.u = new qs3(i2, th);
        rid.d("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            ky2 ky2Var = this.h;
            synchronized (ky2Var.a) {
                set = ky2Var.c;
            }
            for (us3 us3Var : set) {
                us3Var.d((Exception) th);
            }
        } else if (th instanceof Error) {
            if (!vme.c(th) && !vme.b(th)) {
                throw ((Error) th);
            }
        } else {
            et3.f("Unexpected Throwable subclass", th);
            return;
        }
        if (this.p != 4) {
            this.p = (byte) 1;
        }
    }

    public final void m(Throwable th, boolean z) {
        int i;
        if (!(th instanceof NotProvisionedException) && !vme.b(th)) {
            if (z) {
                i = 1;
            } else {
                i = 2;
            }
            l(i, th);
            return;
        }
        this.c.Q(this);
    }

    public final boolean n() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bc3.n():boolean");
    }

    public final void o(int i, boolean z, byte[] bArr) {
        try {
            synchronized (this.o) {
                this.y = new tk3((byte) 13);
                List list = this.a;
                if (list != null) {
                    kq5.q(list);
                }
            }
            f74 t = this.b.t(bArr, this.a, i, this.g);
            this.x = t;
            zb3 zb3Var = this.s;
            String str = ifc.a;
            t.getClass();
            zb3Var.getClass();
            zb3Var.obtainMessage(2, new ac3(ic6.h.getAndIncrement(), z, SystemClock.elapsedRealtime(), t)).sendToTarget();
        } catch (Exception | NoSuchMethodError e) {
            m(e, true);
        }
    }

    public final void p() {
        Thread currentThread = Thread.currentThread();
        Looper looper = this.m;
        if (currentThread != looper.getThread()) {
            rid.g("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + looper.getThread().getName(), new IllegalStateException());
        }
    }
}
