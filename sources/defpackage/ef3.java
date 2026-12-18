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
public final class ef3 implements xw3 {
    public final List a;
    public final cc4 b;
    public final yk2 c;
    public final sud d;
    public final boolean e;
    public final boolean f;
    public final HashMap g;
    public final a13 h;
    public final ewe i;
    public final wv8 j;
    public final pp4 k;
    public final UUID l;
    public final Looper m;
    public final c1 n;
    public final Object o;
    public byte p;
    public int q;
    public HandlerThread r;
    public cf3 s;
    public qz4 t;
    public ww3 u;
    public byte[] v;
    public byte[] w;
    public ac4 x;
    public br4 y;
    public bc4 z;

    public ef3(UUID uuid, cc4 cc4Var, yk2 yk2Var, sud sudVar, List list, boolean z, boolean z2, byte[] bArr, HashMap hashMap, pp4 pp4Var, Looper looper, ewe eweVar, wv8 wv8Var) {
        this.l = uuid;
        this.c = yk2Var;
        this.d = sudVar;
        this.b = cc4Var;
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
        this.k = pp4Var;
        this.h = new a13();
        this.i = eweVar;
        this.j = wv8Var;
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
    public final void c(ax3 ax3Var) {
        p();
        int i = this.q;
        if (i <= 0) {
            v0e.d("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.q = i2;
        if (i2 == 0) {
            this.p = (byte) 0;
            c1 c1Var = this.n;
            String str = ovc.a;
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
                this.b.q(bArr);
                this.v = null;
            }
        }
        if (ax3Var != null) {
            this.h.g(ax3Var);
            if (this.h.f(ax3Var) == 0) {
                ax3Var.e();
            }
        }
        sud sudVar = this.d;
        int i3 = this.q;
        hf3 hf3Var = (hf3) sudVar.b;
        if (i3 == 1 && hf3Var.I > 0 && hf3Var.w != -9223372036854775807L) {
            hf3Var.H.add(this);
            Handler handler = hf3Var.N;
            handler.getClass();
            handler.postAtTime(new og2(this, (byte) 28), this, SystemClock.uptimeMillis() + hf3Var.w);
        } else if (i3 == 0) {
            hf3Var.x.remove(this);
            if (hf3Var.K == this) {
                hf3Var.K = null;
            }
            if (hf3Var.L == this) {
                hf3Var.L = null;
            }
            yk2 yk2Var = hf3Var.n;
            HashSet hashSet = (HashSet) yk2Var.b;
            hashSet.remove(this);
            if (((ef3) yk2Var.c) == this) {
                yk2Var.c = null;
                if (!hashSet.isEmpty()) {
                    ef3 ef3Var = (ef3) hashSet.iterator().next();
                    yk2Var.c = ef3Var;
                    bc4 c = ef3Var.b.c();
                    ef3Var.z = c;
                    cf3 cf3Var = ef3Var.s;
                    String str2 = ovc.a;
                    c.getClass();
                    cf3Var.getClass();
                    cf3Var.obtainMessage(1, new df3(im6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), c)).sendToTarget();
                }
            }
            if (hf3Var.w != -9223372036854775807L) {
                Handler handler2 = hf3Var.N;
                handler2.getClass();
                handler2.removeCallbacksAndMessages(this);
                hf3Var.H.remove(this);
            }
        }
        hf3Var.i();
    }

    @Override
    public final void d(ax3 ax3Var) {
        int i;
        p();
        boolean z = false;
        if (this.q < 0) {
            v0e.d("DefaultDrmSession", "Session reference count less than zero: " + this.q);
            this.q = 0;
        }
        if (ax3Var != null) {
            a13 a13Var = this.h;
            synchronized (a13Var.a) {
                ArrayList arrayList = new ArrayList(a13Var.d);
                arrayList.add(ax3Var);
                a13Var.d = DesugarCollections.unmodifiableList(arrayList);
                Integer num = (Integer) a13Var.b.get(ax3Var);
                if (num == null) {
                    HashSet hashSet = new HashSet(a13Var.c);
                    hashSet.add(ax3Var);
                    a13Var.c = DesugarCollections.unmodifiableSet(hashSet);
                }
                HashMap hashMap = a13Var.b;
                if (num != null) {
                    i = num.intValue() + 1;
                } else {
                    i = 1;
                }
                hashMap.put(ax3Var, Integer.valueOf(i));
            }
        }
        int i2 = this.q + 1;
        this.q = i2;
        if (i2 == 1) {
            if (this.p == 2) {
                z = true;
            }
            nif.q(z);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.r = handlerThread;
            handlerThread.start();
            this.s = new cf3(this, this.r.getLooper());
            if (n()) {
                j(true);
            }
        } else if (ax3Var != null && k() && this.h.f(ax3Var) == 1) {
            ax3Var.c(this.p);
        }
        hf3 hf3Var = (hf3) this.d.b;
        if (hf3Var.w != -9223372036854775807L) {
            hf3Var.H.remove(this);
            Handler handler = hf3Var.N;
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
        return this.b.G(str, bArr);
    }

    @Override
    public final ww3 g() {
        p();
        if (this.p == 1) {
            return this.u;
        }
        return null;
    }

    @Override
    public final qz4 h() {
        p();
        return this.t;
    }

    public final void i(kx2 kx2Var) {
        Set<ax3> set;
        a13 a13Var = this.h;
        synchronized (a13Var.a) {
            set = a13Var.c;
        }
        for (ax3 ax3Var : set) {
            kx2Var.accept(ax3Var);
        }
    }

    public final void j(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ef3.j(boolean):void");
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
        Set<ax3> set;
        if (th instanceof MediaDrm.MediaDrmStateException) {
            i2 = ovc.C(ovc.D(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        } else {
            if (!(th instanceof MediaDrmResetException)) {
                if (!(th instanceof NotProvisionedException) && !u5f.b(th)) {
                    if (th instanceof DeniedByServerException) {
                        i2 = 6007;
                    } else if (th instanceof itc) {
                        i2 = 6001;
                    } else if (th instanceof ff3) {
                        i2 = 6003;
                    } else if (th instanceof n96) {
                        i2 = 6008;
                    } else if (i != 1) {
                        if (i == 2) {
                            i2 = 6004;
                        } else if (i != 3) {
                            ce8.d();
                            return;
                        }
                    }
                }
                i2 = 6002;
            }
            i2 = 6006;
        }
        this.u = new ww3(i2, th);
        v0e.e("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            a13 a13Var = this.h;
            synchronized (a13Var.a) {
                set = a13Var.c;
            }
            for (ax3 ax3Var : set) {
                ax3Var.d((Exception) th);
            }
        } else if (th instanceof Error) {
            if (!u5f.c(th) && !u5f.b(th)) {
                throw ((Error) th);
            }
        } else {
            au3.f("Unexpected Throwable subclass", th);
            return;
        }
        if (this.p != 4) {
            this.p = (byte) 1;
        }
    }

    public final void m(Throwable th, boolean z) {
        int i;
        if (!(th instanceof NotProvisionedException) && !u5f.b(th)) {
            if (z) {
                i = 1;
            } else {
                i = 2;
            }
            l(i, th);
            return;
        }
        this.c.Z(this);
    }

    public final boolean n() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ef3.n():boolean");
    }

    public final void o(int i, boolean z, byte[] bArr) {
        try {
            synchronized (this.o) {
                this.y = new br4((byte) 10);
                List list = this.a;
                if (list != null) {
                    uz5.q(list);
                }
            }
            ac4 w = this.b.w(bArr, this.a, i, this.g);
            this.x = w;
            cf3 cf3Var = this.s;
            String str = ovc.a;
            w.getClass();
            cf3Var.getClass();
            cf3Var.obtainMessage(2, new df3(im6.h.getAndIncrement(), z, SystemClock.elapsedRealtime(), w)).sendToTarget();
        } catch (Exception | NoSuchMethodError e) {
            m(e, true);
        }
    }

    public final void p() {
        Thread currentThread = Thread.currentThread();
        Looper looper = this.m;
        if (currentThread != looper.getThread()) {
            v0e.h("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + looper.getThread().getName(), new IllegalStateException());
        }
    }
}
