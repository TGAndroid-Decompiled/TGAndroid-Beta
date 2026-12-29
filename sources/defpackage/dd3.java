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
public final class dd3 implements zu3 {
    public final List a;
    public final n94 b;
    public final gj2 c;
    public final oag d;
    public final boolean e;
    public final boolean f;
    public final HashMap g;
    public final bz2 h;
    public final d8i i;
    public final mq8 j;
    public final tm4 k;
    public final UUID l;
    public final Looper m;
    public final c1 n;
    public final Object o;
    public byte p;
    public int q;
    public HandlerThread r;
    public bd3 s;
    public qw4 t;
    public yu3 u;
    public byte[] v;
    public byte[] w;
    public l94 x;
    public be3 y;
    public m94 z;

    public dd3(UUID uuid, n94 n94Var, gj2 gj2Var, oag oagVar, List list, boolean z, boolean z2, byte[] bArr, HashMap hashMap, tm4 tm4Var, Looper looper, d8i d8iVar, mq8 mq8Var) {
        this.l = uuid;
        this.c = gj2Var;
        this.d = oagVar;
        this.b = n94Var;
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
        this.k = tm4Var;
        this.h = new bz2();
        this.i = d8iVar;
        this.j = mq8Var;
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
    public final void c(cv3 cv3Var) {
        p();
        int i = this.q;
        if (i <= 0) {
            tgg.d("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.q = i2;
        if (i2 == 0) {
            this.p = (byte) 0;
            c1 c1Var = this.n;
            String str = lbf.a;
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
                this.b.T(bArr);
                this.v = null;
            }
        }
        if (cv3Var != null) {
            this.h.g(cv3Var);
            if (this.h.c(cv3Var) == 0) {
                cv3Var.e();
            }
        }
        oag oagVar = this.d;
        int i3 = this.q;
        hd3 hd3Var = (hd3) oagVar.a;
        if (i3 == 1 && hd3Var.I > 0 && hd3Var.w != -9223372036854775807L) {
            hd3Var.H.add(this);
            Handler handler = hd3Var.N;
            handler.getClass();
            handler.postAtTime(new fd3(this, (byte) 1), this, SystemClock.uptimeMillis() + hd3Var.w);
        } else if (i3 == 0) {
            hd3Var.x.remove(this);
            if (hd3Var.K == this) {
                hd3Var.K = null;
            }
            if (hd3Var.L == this) {
                hd3Var.L = null;
            }
            gj2 gj2Var = hd3Var.n;
            HashSet hashSet = (HashSet) gj2Var.b;
            hashSet.remove(this);
            if (((dd3) gj2Var.c) == this) {
                gj2Var.c = null;
                if (!hashSet.isEmpty()) {
                    dd3 dd3Var = (dd3) hashSet.iterator().next();
                    gj2Var.c = dd3Var;
                    m94 g = dd3Var.b.g();
                    dd3Var.z = g;
                    bd3 bd3Var = dd3Var.s;
                    String str2 = lbf.a;
                    g.getClass();
                    bd3Var.getClass();
                    bd3Var.obtainMessage(1, new cd3(ih6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), g)).sendToTarget();
                }
            }
            if (hd3Var.w != -9223372036854775807L) {
                Handler handler2 = hd3Var.N;
                handler2.getClass();
                handler2.removeCallbacksAndMessages(this);
                hd3Var.H.remove(this);
            }
        }
        hd3Var.i();
    }

    @Override
    public final void d(cv3 cv3Var) {
        int i;
        p();
        boolean z = false;
        if (this.q < 0) {
            tgg.d("DefaultDrmSession", "Session reference count less than zero: " + this.q);
            this.q = 0;
        }
        if (cv3Var != null) {
            bz2 bz2Var = this.h;
            synchronized (bz2Var.a) {
                ArrayList arrayList = new ArrayList(bz2Var.d);
                arrayList.add(cv3Var);
                bz2Var.d = DesugarCollections.unmodifiableList(arrayList);
                Integer num = (Integer) bz2Var.b.get(cv3Var);
                if (num == null) {
                    HashSet hashSet = new HashSet(bz2Var.c);
                    hashSet.add(cv3Var);
                    bz2Var.c = DesugarCollections.unmodifiableSet(hashSet);
                }
                HashMap hashMap = bz2Var.b;
                if (num != null) {
                    i = num.intValue() + 1;
                } else {
                    i = 1;
                }
                hashMap.put(cv3Var, Integer.valueOf(i));
            }
        }
        int i2 = this.q + 1;
        this.q = i2;
        if (i2 == 1) {
            if (this.p == 2) {
                z = true;
            }
            wyh.q(z);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.r = handlerThread;
            handlerThread.start();
            this.s = new bd3(this, this.r.getLooper());
            if (n()) {
                j(true);
            }
        } else if (cv3Var != null && k() && this.h.c(cv3Var) == 1) {
            cv3Var.c(this.p);
        }
        hd3 hd3Var = (hd3) this.d.a;
        if (hd3Var.w != -9223372036854775807L) {
            hd3Var.H.remove(this);
            Handler handler = hd3Var.N;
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
        return this.b.X0(str, bArr);
    }

    @Override
    public final yu3 g() {
        p();
        if (this.p == 1) {
            return this.u;
        }
        return null;
    }

    @Override
    public final qw4 h() {
        p();
        return this.t;
    }

    public final void i(ov2 ov2Var) {
        Set<cv3> set;
        bz2 bz2Var = this.h;
        synchronized (bz2Var.a) {
            set = bz2Var.c;
        }
        for (cv3 cv3Var : set) {
            ov2Var.accept(cv3Var);
        }
    }

    public final void j(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dd3.j(boolean):void");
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
        Set<cv3> set;
        if (th instanceof MediaDrm.MediaDrmStateException) {
            i2 = lbf.C(lbf.D(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        } else {
            if (!(th instanceof MediaDrmResetException)) {
                if (!(th instanceof NotProvisionedException) && !dmh.b(th)) {
                    if (th instanceof DeniedByServerException) {
                        i2 = 6007;
                    } else if (th instanceof d9f) {
                        i2 = 6001;
                    } else if (th instanceof ed3) {
                        i2 = 6003;
                    } else if (th instanceof r46) {
                        i2 = 6008;
                    } else if (i != 1) {
                        if (i == 2) {
                            i2 = 6004;
                        } else if (i != 3) {
                            s98.d();
                            return;
                        }
                    }
                }
                i2 = 6002;
            }
            i2 = 6006;
        }
        this.u = new yu3(i2, th);
        tgg.e("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            bz2 bz2Var = this.h;
            synchronized (bz2Var.a) {
                set = bz2Var.c;
            }
            for (cv3 cv3Var : set) {
                cv3Var.d((Exception) th);
            }
        } else if (th instanceof Error) {
            if (!dmh.c(th) && !dmh.b(th)) {
                throw ((Error) th);
            }
        } else {
            bs3.e("Unexpected Throwable subclass", th);
            return;
        }
        if (this.p != 4) {
            this.p = (byte) 1;
        }
    }

    public final void m(Throwable th, boolean z) {
        int i;
        if (!(th instanceof NotProvisionedException) && !dmh.b(th)) {
            if (z) {
                i = 1;
            } else {
                i = 2;
            }
            l(i, th);
            return;
        }
        this.c.f0(this);
    }

    public final boolean n() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dd3.n():boolean");
    }

    public final void o(int i, boolean z, byte[] bArr) {
        try {
            synchronized (this.o) {
                this.y = new be3((byte) 16);
                List list = this.a;
                if (list != null) {
                    fv5.q(list);
                }
            }
            l94 B0 = this.b.B0(bArr, this.a, i, this.g);
            this.x = B0;
            bd3 bd3Var = this.s;
            String str = lbf.a;
            B0.getClass();
            bd3Var.getClass();
            bd3Var.obtainMessage(2, new cd3(ih6.h.getAndIncrement(), z, SystemClock.elapsedRealtime(), B0)).sendToTarget();
        } catch (Exception | NoSuchMethodError e) {
            m(e, true);
        }
    }

    public final void p() {
        Thread currentThread = Thread.currentThread();
        Looper looper = this.m;
        if (currentThread != looper.getThread()) {
            tgg.h("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + looper.getThread().getName(), new IllegalStateException());
        }
    }
}
