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
public final class jd3 implements ku3 {
    public final List a;
    public final z84 b;
    public final a57 c;
    public final cq6 d;
    public final boolean e;
    public final boolean f;
    public final HashMap g;
    public final sz2 h;
    public final klf i;
    public final vq8 j;
    public final sl4 k;
    public final UUID l;
    public final Looper m;
    public final d1 n;
    public final Object o;
    public byte p;
    public int q;
    public HandlerThread r;
    public hd3 s;
    public uv4 t;
    public ju3 u;
    public byte[] v;
    public byte[] w;
    public x84 x;
    public gm3 y;
    public y84 z;

    public jd3(UUID uuid, z84 z84Var, a57 a57Var, cq6 cq6Var, List list, boolean z, boolean z2, byte[] bArr, HashMap hashMap, sl4 sl4Var, Looper looper, klf klfVar, vq8 vq8Var) {
        this.l = uuid;
        this.c = a57Var;
        this.d = cq6Var;
        this.b = z84Var;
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
        this.k = sl4Var;
        this.h = new sz2();
        this.i = klfVar;
        this.j = vq8Var;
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
    public final void c(nu3 nu3Var) {
        p();
        int i = this.q;
        if (i <= 0) {
            rtd.c("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.q = i2;
        if (i2 == 0) {
            this.p = (byte) 0;
            d1 d1Var = this.n;
            String str = spc.a;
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
                this.b.l(bArr);
                this.v = null;
            }
        }
        if (nu3Var != null) {
            this.h.i(nu3Var);
            if (this.h.c(nu3Var) == 0) {
                nu3Var.e();
            }
        }
        cq6 cq6Var = this.d;
        int i3 = this.q;
        md3 md3Var = (md3) cq6Var.b;
        if (i3 == 1 && md3Var.F > 0 && md3Var.w != -9223372036854775807L) {
            md3Var.E.add(this);
            Handler handler = md3Var.K;
            handler.getClass();
            handler.postAtTime(new pe2(this, (byte) 29), this, SystemClock.uptimeMillis() + md3Var.w);
        } else if (i3 == 0) {
            md3Var.x.remove(this);
            if (md3Var.H == this) {
                md3Var.H = null;
            }
            if (md3Var.I == this) {
                md3Var.I = null;
            }
            a57 a57Var = md3Var.n;
            HashSet hashSet = (HashSet) a57Var.b;
            hashSet.remove(this);
            if (((jd3) a57Var.c) == this) {
                a57Var.c = null;
                if (!hashSet.isEmpty()) {
                    jd3 jd3Var = (jd3) hashSet.iterator().next();
                    a57Var.c = jd3Var;
                    y84 f = jd3Var.b.f();
                    jd3Var.z = f;
                    hd3 hd3Var = jd3Var.s;
                    String str2 = spc.a;
                    f.getClass();
                    hd3Var.getClass();
                    hd3Var.obtainMessage(1, new id3(qh6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), f)).sendToTarget();
                }
            }
            if (md3Var.w != -9223372036854775807L) {
                Handler handler2 = md3Var.K;
                handler2.getClass();
                handler2.removeCallbacksAndMessages(this);
                md3Var.E.remove(this);
            }
        }
        md3Var.i();
    }

    @Override
    public final void d(nu3 nu3Var) {
        int i;
        p();
        boolean z = false;
        if (this.q < 0) {
            rtd.c("DefaultDrmSession", "Session reference count less than zero: " + this.q);
            this.q = 0;
        }
        if (nu3Var != null) {
            sz2 sz2Var = this.h;
            synchronized (sz2Var.a) {
                ArrayList arrayList = new ArrayList(sz2Var.d);
                arrayList.add(nu3Var);
                sz2Var.d = DesugarCollections.unmodifiableList(arrayList);
                Integer num = (Integer) sz2Var.b.get(nu3Var);
                if (num == null) {
                    HashSet hashSet = new HashSet(sz2Var.c);
                    hashSet.add(nu3Var);
                    sz2Var.c = DesugarCollections.unmodifiableSet(hashSet);
                }
                HashMap hashMap = sz2Var.b;
                if (num != null) {
                    i = num.intValue() + 1;
                } else {
                    i = 1;
                }
                hashMap.put(nu3Var, Integer.valueOf(i));
            }
        }
        int i2 = this.q + 1;
        this.q = i2;
        if (i2 == 1) {
            if (this.p == 2) {
                z = true;
            }
            uaf.p(z);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.r = handlerThread;
            handlerThread.start();
            this.s = new hd3(this, this.r.getLooper());
            if (n()) {
                j(true);
            }
        } else if (nu3Var != null && k() && this.h.c(nu3Var) == 1) {
            nu3Var.c(this.p);
        }
        md3 md3Var = (md3) this.d.b;
        if (md3Var.w != -9223372036854775807L) {
            md3Var.E.remove(this);
            Handler handler = md3Var.K;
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
    public final ju3 g() {
        p();
        if (this.p == 1) {
            return this.u;
        }
        return null;
    }

    @Override
    public final uv4 h() {
        p();
        return this.t;
    }

    public final void i(cw2 cw2Var) {
        Set<nu3> set;
        sz2 sz2Var = this.h;
        synchronized (sz2Var.a) {
            set = sz2Var.c;
        }
        for (nu3 nu3Var : set) {
            cw2Var.accept(nu3Var);
        }
    }

    public final void j(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jd3.j(boolean):void");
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
        Set<nu3> set;
        if (th instanceof MediaDrm.MediaDrmStateException) {
            i2 = spc.A(spc.B(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        } else {
            if (!(th instanceof MediaDrmResetException)) {
                if (!(th instanceof NotProvisionedException) && !yxe.b(th)) {
                    if (th instanceof DeniedByServerException) {
                        i2 = 6007;
                    } else if (th instanceof inc) {
                        i2 = 6001;
                    } else if (th instanceof kd3) {
                        i2 = 6003;
                    } else if (th instanceof u46) {
                        i2 = 6008;
                    } else if (i != 1) {
                        if (i == 2) {
                            i2 = 6004;
                        } else if (i != 3) {
                            ze8.h();
                            return;
                        }
                    }
                }
                i2 = 6002;
            }
            i2 = 6006;
        }
        this.u = new ju3(i2, th);
        rtd.d("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            sz2 sz2Var = this.h;
            synchronized (sz2Var.a) {
                set = sz2Var.c;
            }
            for (nu3 nu3Var : set) {
                nu3Var.d((Exception) th);
            }
        } else if (th instanceof Error) {
            if (!yxe.c(th) && !yxe.b(th)) {
                throw ((Error) th);
            }
        } else {
            xu3.f("Unexpected Throwable subclass", th);
            return;
        }
        if (this.p != 4) {
            this.p = (byte) 1;
        }
    }

    public final void m(Throwable th, boolean z) {
        int i;
        if (!(th instanceof NotProvisionedException) && !yxe.b(th)) {
            if (z) {
                i = 1;
            } else {
                i = 2;
            }
            l(i, th);
            return;
        }
        this.c.N(this);
    }

    public final boolean n() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jd3.n():boolean");
    }

    public final void o(int i, boolean z, byte[] bArr) {
        try {
            synchronized (this.o) {
                this.y = new gm3((byte) 14);
                List list = this.a;
                if (list != null) {
                    lv5.q(list);
                }
            }
            x84 u = this.b.u(bArr, this.a, i, this.g);
            this.x = u;
            hd3 hd3Var = this.s;
            String str = spc.a;
            u.getClass();
            hd3Var.getClass();
            hd3Var.obtainMessage(2, new id3(qh6.h.getAndIncrement(), z, SystemClock.elapsedRealtime(), u)).sendToTarget();
        } catch (Exception | NoSuchMethodError e) {
            m(e, true);
        }
    }

    public final void p() {
        Thread currentThread = Thread.currentThread();
        Looper looper = this.m;
        if (currentThread != looper.getThread()) {
            rtd.g("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + looper.getThread().getName(), new IllegalStateException());
        }
    }
}
