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
public final class hg3 implements fy3 {
    public final List a;
    public final id4 b;
    public final ab7 c;
    public final fxd d;
    public final boolean e;
    public final boolean f;
    public final HashMap g;
    public final c23 h;
    public final sye i;
    public final jx8 j;
    public final vq4 k;
    public final UUID l;
    public final Looper m;
    public final c1 n;
    public final Object o;
    public byte p;
    public int q;
    public HandlerThread r;
    public fg3 s;
    public v05 t;
    public ey3 u;
    public byte[] v;
    public byte[] w;
    public gd4 x;
    public up4 y;
    public hd4 z;

    public hg3(UUID uuid, id4 id4Var, ab7 ab7Var, fxd fxdVar, List list, boolean z, boolean z2, byte[] bArr, HashMap hashMap, vq4 vq4Var, Looper looper, sye syeVar, jx8 jx8Var) {
        this.l = uuid;
        this.c = ab7Var;
        this.d = fxdVar;
        this.b = id4Var;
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
        this.k = vq4Var;
        this.h = new c23();
        this.i = syeVar;
        this.j = jx8Var;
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
    public final void c(iy3 iy3Var) {
        p();
        int i = this.q;
        if (i <= 0) {
            j3e.d("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.q = i2;
        if (i2 == 0) {
            this.p = (byte) 0;
            c1 c1Var = this.n;
            String str = ayc.a;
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
        if (iy3Var != null) {
            this.h.g(iy3Var);
            if (this.h.c(iy3Var) == 0) {
                iy3Var.e();
            }
        }
        fxd fxdVar = this.d;
        int i3 = this.q;
        lg3 lg3Var = (lg3) fxdVar.b;
        if (i3 == 1 && lg3Var.I > 0 && lg3Var.w != -9223372036854775807L) {
            lg3Var.H.add(this);
            Handler handler = lg3Var.N;
            handler.getClass();
            handler.postAtTime(new kg3(this, (byte) 0), this, SystemClock.uptimeMillis() + lg3Var.w);
        } else if (i3 == 0) {
            lg3Var.x.remove(this);
            if (lg3Var.K == this) {
                lg3Var.K = null;
            }
            if (lg3Var.L == this) {
                lg3Var.L = null;
            }
            ab7 ab7Var = lg3Var.n;
            HashSet hashSet = (HashSet) ab7Var.b;
            hashSet.remove(this);
            if (((hg3) ab7Var.c) == this) {
                ab7Var.c = null;
                if (!hashSet.isEmpty()) {
                    hg3 hg3Var = (hg3) hashSet.iterator().next();
                    ab7Var.c = hg3Var;
                    hd4 c = hg3Var.b.c();
                    hg3Var.z = c;
                    fg3 fg3Var = hg3Var.s;
                    String str2 = ayc.a;
                    c.getClass();
                    fg3Var.getClass();
                    fg3Var.obtainMessage(1, new gg3(rn6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), c)).sendToTarget();
                }
            }
            if (lg3Var.w != -9223372036854775807L) {
                Handler handler2 = lg3Var.N;
                handler2.getClass();
                handler2.removeCallbacksAndMessages(this);
                lg3Var.H.remove(this);
            }
        }
        lg3Var.i();
    }

    @Override
    public final void d(iy3 iy3Var) {
        int i;
        p();
        boolean z = false;
        if (this.q < 0) {
            j3e.d("DefaultDrmSession", "Session reference count less than zero: " + this.q);
            this.q = 0;
        }
        if (iy3Var != null) {
            c23 c23Var = this.h;
            synchronized (c23Var.a) {
                ArrayList arrayList = new ArrayList(c23Var.d);
                arrayList.add(iy3Var);
                c23Var.d = DesugarCollections.unmodifiableList(arrayList);
                Integer num = (Integer) c23Var.b.get(iy3Var);
                if (num == null) {
                    HashSet hashSet = new HashSet(c23Var.c);
                    hashSet.add(iy3Var);
                    c23Var.c = DesugarCollections.unmodifiableSet(hashSet);
                }
                HashMap hashMap = c23Var.b;
                if (num != null) {
                    i = num.intValue() + 1;
                } else {
                    i = 1;
                }
                hashMap.put(iy3Var, Integer.valueOf(i));
            }
        }
        int i2 = this.q + 1;
        this.q = i2;
        if (i2 == 1) {
            if (this.p == 2) {
                z = true;
            }
            alf.q(z);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.r = handlerThread;
            handlerThread.start();
            this.s = new fg3(this, this.r.getLooper());
            if (n()) {
                j(true);
            }
        } else if (iy3Var != null && k() && this.h.c(iy3Var) == 1) {
            iy3Var.c(this.p);
        }
        lg3 lg3Var = (lg3) this.d.b;
        if (lg3Var.w != -9223372036854775807L) {
            lg3Var.H.remove(this);
            Handler handler = lg3Var.N;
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
    public final ey3 g() {
        p();
        if (this.p == 1) {
            return this.u;
        }
        return null;
    }

    @Override
    public final v05 h() {
        p();
        return this.t;
    }

    public final void i(ny2 ny2Var) {
        Set<iy3> set;
        c23 c23Var = this.h;
        synchronized (c23Var.a) {
            set = c23Var.c;
        }
        for (iy3 iy3Var : set) {
            ny2Var.accept(iy3Var);
        }
    }

    public final void j(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hg3.j(boolean):void");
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
        Set<iy3> set;
        if (th instanceof MediaDrm.MediaDrmStateException) {
            i2 = ayc.C(ayc.D(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        } else {
            if (!(th instanceof MediaDrmResetException)) {
                if (!(th instanceof NotProvisionedException) && !h8f.b(th)) {
                    if (th instanceof DeniedByServerException) {
                        i2 = 6007;
                    } else if (th instanceof qvc) {
                        i2 = 6001;
                    } else if (th instanceof ig3) {
                        i2 = 6003;
                    } else if (th instanceof va6) {
                        i2 = 6008;
                    } else if (i != 1) {
                        if (i == 2) {
                            i2 = 6004;
                        } else if (i != 3) {
                            qf8.d();
                            return;
                        }
                    }
                }
                i2 = 6002;
            }
            i2 = 6006;
        }
        this.u = new ey3(i2, th);
        j3e.e("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            c23 c23Var = this.h;
            synchronized (c23Var.a) {
                set = c23Var.c;
            }
            for (iy3 iy3Var : set) {
                iy3Var.d((Exception) th);
            }
        } else if (th instanceof Error) {
            if (!h8f.c(th) && !h8f.b(th)) {
                throw ((Error) th);
            }
        } else {
            hv3.f("Unexpected Throwable subclass", th);
            return;
        }
        if (this.p != 4) {
            this.p = (byte) 1;
        }
    }

    public final void m(Throwable th, boolean z) {
        int i;
        if (!(th instanceof NotProvisionedException) && !h8f.b(th)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hg3.n():boolean");
    }

    public final void o(int i, boolean z, byte[] bArr) {
        try {
            synchronized (this.o) {
                this.y = new up4((byte) 13);
                List list = this.a;
                if (list != null) {
                    b16.q(list);
                }
            }
            gd4 x = this.b.x(bArr, this.a, i, this.g);
            this.x = x;
            fg3 fg3Var = this.s;
            String str = ayc.a;
            x.getClass();
            fg3Var.getClass();
            fg3Var.obtainMessage(2, new gg3(rn6.h.getAndIncrement(), z, SystemClock.elapsedRealtime(), x)).sendToTarget();
        } catch (Exception | NoSuchMethodError e) {
            m(e, true);
        }
    }

    public final void p() {
        Thread currentThread = Thread.currentThread();
        Looper looper = this.m;
        if (currentThread != looper.getThread()) {
            j3e.h("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + looper.getThread().getName(), new IllegalStateException());
        }
    }
}
