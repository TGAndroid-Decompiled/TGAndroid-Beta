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
public final class sc3 implements kt3 {
    public final List a;
    public final e84 b;
    public final aj2 c;
    public final ls9 d;
    public final boolean e;
    public final boolean f;
    public final HashMap g;
    public final bz2 h;
    public final rdf i;
    public final ol8 j;
    public final qk4 k;
    public final UUID l;
    public final Looper m;
    public final d1 n;
    public final Object o;
    public byte p;
    public int q;
    public HandlerThread r;
    public qc3 s;
    public gu4 t;
    public jt3 u;
    public byte[] v;
    public byte[] w;
    public c84 x;
    public gj4 y;
    public d84 z;

    public sc3(UUID uuid, e84 e84Var, aj2 aj2Var, ls9 ls9Var, List list, boolean z, boolean z2, byte[] bArr, HashMap hashMap, qk4 qk4Var, Looper looper, rdf rdfVar, ol8 ol8Var) {
        this.l = uuid;
        this.c = aj2Var;
        this.d = ls9Var;
        this.b = e84Var;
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
        this.k = qk4Var;
        this.h = new bz2();
        this.i = rdfVar;
        this.j = ol8Var;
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
    public final void c(nt3 nt3Var) {
        p();
        int i = this.q;
        if (i <= 0) {
            bmd.c("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.q = i2;
        if (i2 == 0) {
            this.p = (byte) 0;
            d1 d1Var = this.n;
            String str = hic.a;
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
                this.b.j(bArr);
                this.v = null;
            }
        }
        if (nt3Var != null) {
            this.h.i(nt3Var);
            if (this.h.h(nt3Var) == 0) {
                nt3Var.e();
            }
        }
        ls9 ls9Var = this.d;
        int i3 = this.q;
        vc3 vc3Var = (vc3) ls9Var.b;
        if (i3 == 1 && vc3Var.F > 0 && vc3Var.w != -9223372036854775807L) {
            vc3Var.E.add(this);
            Handler handler = vc3Var.K;
            handler.getClass();
            handler.postAtTime(new be2(this, (byte) 29), this, SystemClock.uptimeMillis() + vc3Var.w);
        } else if (i3 == 0) {
            vc3Var.x.remove(this);
            if (vc3Var.H == this) {
                vc3Var.H = null;
            }
            if (vc3Var.I == this) {
                vc3Var.I = null;
            }
            aj2 aj2Var = vc3Var.n;
            HashSet hashSet = (HashSet) aj2Var.b;
            hashSet.remove(this);
            if (((sc3) aj2Var.c) == this) {
                aj2Var.c = null;
                if (!hashSet.isEmpty()) {
                    sc3 sc3Var = (sc3) hashSet.iterator().next();
                    aj2Var.c = sc3Var;
                    d84 d = sc3Var.b.d();
                    sc3Var.z = d;
                    qc3 qc3Var = sc3Var.s;
                    String str2 = hic.a;
                    d.getClass();
                    qc3Var.getClass();
                    qc3Var.obtainMessage(1, new rc3(je6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), d)).sendToTarget();
                }
            }
            if (vc3Var.w != -9223372036854775807L) {
                Handler handler2 = vc3Var.K;
                handler2.getClass();
                handler2.removeCallbacksAndMessages(this);
                vc3Var.E.remove(this);
            }
        }
        vc3Var.i();
    }

    @Override
    public final void d(nt3 nt3Var) {
        int i;
        p();
        boolean z = false;
        if (this.q < 0) {
            bmd.c("DefaultDrmSession", "Session reference count less than zero: " + this.q);
            this.q = 0;
        }
        if (nt3Var != null) {
            bz2 bz2Var = this.h;
            synchronized (bz2Var.a) {
                ArrayList arrayList = new ArrayList(bz2Var.d);
                arrayList.add(nt3Var);
                bz2Var.d = DesugarCollections.unmodifiableList(arrayList);
                Integer num = (Integer) bz2Var.b.get(nt3Var);
                if (num == null) {
                    HashSet hashSet = new HashSet(bz2Var.c);
                    hashSet.add(nt3Var);
                    bz2Var.c = DesugarCollections.unmodifiableSet(hashSet);
                }
                HashMap hashMap = bz2Var.b;
                if (num != null) {
                    i = num.intValue() + 1;
                } else {
                    i = 1;
                }
                hashMap.put(nt3Var, Integer.valueOf(i));
            }
        }
        int i2 = this.q + 1;
        this.q = i2;
        if (i2 == 1) {
            if (this.p == 2) {
                z = true;
            }
            w2f.p(z);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.r = handlerThread;
            handlerThread.start();
            this.s = new qc3(this, this.r.getLooper());
            if (n()) {
                j(true);
            }
        } else if (nt3Var != null && k() && this.h.h(nt3Var) == 1) {
            nt3Var.c(this.p);
        }
        vc3 vc3Var = (vc3) this.d.b;
        if (vc3Var.w != -9223372036854775807L) {
            vc3Var.E.remove(this);
            Handler handler = vc3Var.K;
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
    public final jt3 g() {
        p();
        if (this.p == 1) {
            return this.u;
        }
        return null;
    }

    @Override
    public final gu4 h() {
        p();
        return this.t;
    }

    public final void i(kv2 kv2Var) {
        Set<nt3> set;
        bz2 bz2Var = this.h;
        synchronized (bz2Var.a) {
            set = bz2Var.c;
        }
        for (nt3 nt3Var : set) {
            kv2Var.accept(nt3Var);
        }
    }

    public final void j(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sc3.j(boolean):void");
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
        Set<nt3> set;
        if (th instanceof MediaDrm.MediaDrmStateException) {
            i2 = hic.A(hic.B(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        } else {
            if (!(th instanceof MediaDrmResetException)) {
                if (!(th instanceof NotProvisionedException) && !iqe.b(th)) {
                    if (th instanceof DeniedByServerException) {
                        i2 = 6007;
                    } else if (th instanceof ggc) {
                        i2 = 6001;
                    } else if (th instanceof tc3) {
                        i2 = 6003;
                    } else if (th instanceof q16) {
                        i2 = 6008;
                    } else if (i != 1) {
                        if (i == 2) {
                            i2 = 6004;
                        } else if (i != 3) {
                            zf8.d();
                            return;
                        }
                    }
                }
                i2 = 6002;
            }
            i2 = 6006;
        }
        this.u = new jt3(i2, th);
        bmd.d("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            bz2 bz2Var = this.h;
            synchronized (bz2Var.a) {
                set = bz2Var.c;
            }
            for (nt3 nt3Var : set) {
                nt3Var.d((Exception) th);
            }
        } else if (th instanceof Error) {
            if (!iqe.c(th) && !iqe.b(th)) {
                throw ((Error) th);
            }
        } else {
            xt3.f("Unexpected Throwable subclass", th);
            return;
        }
        if (this.p != 4) {
            this.p = (byte) 1;
        }
    }

    public final void m(Throwable th, boolean z) {
        int i;
        if (!(th instanceof NotProvisionedException) && !iqe.b(th)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sc3.n():boolean");
    }

    public final void o(int i, boolean z, byte[] bArr) {
        try {
            synchronized (this.o) {
                this.y = new gj4((byte) 10);
                List list = this.a;
                if (list != null) {
                    js5.q(list);
                }
            }
            c84 t = this.b.t(bArr, this.a, i, this.g);
            this.x = t;
            qc3 qc3Var = this.s;
            String str = hic.a;
            t.getClass();
            qc3Var.getClass();
            qc3Var.obtainMessage(2, new rc3(je6.h.getAndIncrement(), z, SystemClock.elapsedRealtime(), t)).sendToTarget();
        } catch (Exception | NoSuchMethodError e) {
            m(e, true);
        }
    }

    public final void p() {
        Thread currentThread = Thread.currentThread();
        Looper looper = this.m;
        if (currentThread != looper.getThread()) {
            bmd.g("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + looper.getThread().getName(), new IllegalStateException());
        }
    }
}
