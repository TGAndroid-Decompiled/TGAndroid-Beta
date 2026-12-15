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
public final class od3 implements iu3 {
    public final List a;
    public final b94 b;
    public final vj2 c;
    public final pv2 d;
    public final boolean e;
    public final boolean f;
    public final HashMap g;
    public final vz2 h;
    public final yhf i;
    public final cp8 j;
    public final vl4 k;
    public final UUID l;
    public final Looper m;
    public final d1 n;
    public final Object o;
    public byte p;
    public int q;
    public HandlerThread r;
    public md3 s;
    public mv4 t;
    public hu3 u;
    public byte[] v;
    public byte[] w;
    public z84 x;
    public xl4 y;
    public a94 z;

    public od3(UUID uuid, b94 b94Var, vj2 vj2Var, pv2 pv2Var, List list, boolean z, boolean z2, byte[] bArr, HashMap hashMap, vl4 vl4Var, Looper looper, yhf yhfVar, cp8 cp8Var) {
        this.l = uuid;
        this.c = vj2Var;
        this.d = pv2Var;
        this.b = b94Var;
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
        this.k = vl4Var;
        this.h = new vz2();
        this.i = yhfVar;
        this.j = cp8Var;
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
    public final void c(lu3 lu3Var) {
        p();
        int i = this.q;
        if (i <= 0) {
            jqd.c("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.q = i2;
        if (i2 == 0) {
            this.p = (byte) 0;
            d1 d1Var = this.n;
            String str = nmc.a;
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
                this.b.o(bArr);
                this.v = null;
            }
        }
        if (lu3Var != null) {
            this.h.i(lu3Var);
            if (this.h.h(lu3Var) == 0) {
                lu3Var.e();
            }
        }
        pv2 pv2Var = this.d;
        int i3 = this.q;
        sd3 sd3Var = (sd3) pv2Var.a;
        if (i3 == 1 && sd3Var.F > 0 && sd3Var.w != -9223372036854775807L) {
            sd3Var.E.add(this);
            Handler handler = sd3Var.K;
            handler.getClass();
            handler.postAtTime(new pe2(this, (byte) 29), this, SystemClock.uptimeMillis() + sd3Var.w);
        } else if (i3 == 0) {
            sd3Var.x.remove(this);
            if (sd3Var.H == this) {
                sd3Var.H = null;
            }
            if (sd3Var.I == this) {
                sd3Var.I = null;
            }
            vj2 vj2Var = sd3Var.n;
            HashSet hashSet = (HashSet) vj2Var.b;
            hashSet.remove(this);
            if (((od3) vj2Var.c) == this) {
                vj2Var.c = null;
                if (!hashSet.isEmpty()) {
                    od3 od3Var = (od3) hashSet.iterator().next();
                    vj2Var.c = od3Var;
                    a94 e = od3Var.b.e();
                    od3Var.z = e;
                    md3 md3Var = od3Var.s;
                    String str2 = nmc.a;
                    e.getClass();
                    md3Var.getClass();
                    md3Var.obtainMessage(1, new nd3(bh6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), e)).sendToTarget();
                }
            }
            if (sd3Var.w != -9223372036854775807L) {
                Handler handler2 = sd3Var.K;
                handler2.getClass();
                handler2.removeCallbacksAndMessages(this);
                sd3Var.E.remove(this);
            }
        }
        sd3Var.i();
    }

    @Override
    public final void d(lu3 lu3Var) {
        int i;
        p();
        boolean z = false;
        if (this.q < 0) {
            jqd.c("DefaultDrmSession", "Session reference count less than zero: " + this.q);
            this.q = 0;
        }
        if (lu3Var != null) {
            vz2 vz2Var = this.h;
            synchronized (vz2Var.a) {
                ArrayList arrayList = new ArrayList(vz2Var.d);
                arrayList.add(lu3Var);
                vz2Var.d = DesugarCollections.unmodifiableList(arrayList);
                Integer num = (Integer) vz2Var.b.get(lu3Var);
                if (num == null) {
                    HashSet hashSet = new HashSet(vz2Var.c);
                    hashSet.add(lu3Var);
                    vz2Var.c = DesugarCollections.unmodifiableSet(hashSet);
                }
                HashMap hashMap = vz2Var.b;
                if (num != null) {
                    i = num.intValue() + 1;
                } else {
                    i = 1;
                }
                hashMap.put(lu3Var, Integer.valueOf(i));
            }
        }
        int i2 = this.q + 1;
        this.q = i2;
        if (i2 == 1) {
            if (this.p == 2) {
                z = true;
            }
            k7f.p(z);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.r = handlerThread;
            handlerThread.start();
            this.s = new md3(this, this.r.getLooper());
            if (n()) {
                j(true);
            }
        } else if (lu3Var != null && k() && this.h.h(lu3Var) == 1) {
            lu3Var.c(this.p);
        }
        sd3 sd3Var = (sd3) this.d.a;
        if (sd3Var.w != -9223372036854775807L) {
            sd3Var.E.remove(this);
            Handler handler = sd3Var.K;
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
    public final hu3 g() {
        p();
        if (this.p == 1) {
            return this.u;
        }
        return null;
    }

    @Override
    public final mv4 h() {
        p();
        return this.t;
    }

    public final void i(ew2 ew2Var) {
        Set<lu3> set;
        vz2 vz2Var = this.h;
        synchronized (vz2Var.a) {
            set = vz2Var.c;
        }
        for (lu3 lu3Var : set) {
            ew2Var.accept(lu3Var);
        }
    }

    public final void j(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od3.j(boolean):void");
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
        Set<lu3> set;
        if (th instanceof MediaDrm.MediaDrmStateException) {
            i2 = nmc.A(nmc.B(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        } else {
            if (!(th instanceof MediaDrmResetException)) {
                if (!(th instanceof NotProvisionedException) && !uue.b(th)) {
                    if (th instanceof DeniedByServerException) {
                        i2 = 6007;
                    } else if (th instanceof mkc) {
                        i2 = 6001;
                    } else if (th instanceof qd3) {
                        i2 = 6003;
                    } else if (th instanceof g46) {
                        i2 = 6008;
                    } else if (i != 1) {
                        if (i == 2) {
                            i2 = 6004;
                        } else if (i != 3) {
                            id8.h();
                            return;
                        }
                    }
                }
                i2 = 6002;
            }
            i2 = 6006;
        }
        this.u = new hu3(i2, th);
        jqd.d("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            vz2 vz2Var = this.h;
            synchronized (vz2Var.a) {
                set = vz2Var.c;
            }
            for (lu3 lu3Var : set) {
                lu3Var.d((Exception) th);
            }
        } else if (th instanceof Error) {
            if (!uue.c(th) && !uue.b(th)) {
                throw ((Error) th);
            }
        } else {
            vu3.f("Unexpected Throwable subclass", th);
            return;
        }
        if (this.p != 4) {
            this.p = (byte) 1;
        }
    }

    public final void m(Throwable th, boolean z) {
        int i;
        if (!(th instanceof NotProvisionedException) && !uue.b(th)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od3.n():boolean");
    }

    public final void o(int i, boolean z, byte[] bArr) {
        try {
            synchronized (this.o) {
                this.y = new xl4((byte) 11);
                List list = this.a;
                if (list != null) {
                    yu5.q(list);
                }
            }
            z84 u = this.b.u(bArr, this.a, i, this.g);
            this.x = u;
            md3 md3Var = this.s;
            String str = nmc.a;
            u.getClass();
            md3Var.getClass();
            md3Var.obtainMessage(2, new nd3(bh6.h.getAndIncrement(), z, SystemClock.elapsedRealtime(), u)).sendToTarget();
        } catch (Exception | NoSuchMethodError e) {
            m(e, true);
        }
    }

    public final void p() {
        Thread currentThread = Thread.currentThread();
        Looper looper = this.m;
        if (currentThread != looper.getThread()) {
            jqd.g("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + looper.getThread().getName(), new IllegalStateException());
        }
    }
}
