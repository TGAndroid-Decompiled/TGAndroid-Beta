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
public final class cd3 implements yu3 {
    public final List a;
    public final m94 b;
    public final fj2 c;
    public final u6g d;
    public final boolean e;
    public final boolean f;
    public final HashMap g;
    public final zy2 h;
    public final k4i i;
    public final uo8 j;
    public final sm4 k;
    public final UUID l;
    public final Looper m;
    public final c1 n;
    public final Object o;
    public byte p;
    public int q;
    public HandlerThread r;
    public ad3 s;
    public pw4 t;
    public xu3 u;
    public byte[] v;
    public byte[] w;
    public k94 x;
    public ae3 y;
    public l94 z;

    public cd3(UUID uuid, m94 m94Var, fj2 fj2Var, u6g u6gVar, List list, boolean z, boolean z2, byte[] bArr, HashMap hashMap, sm4 sm4Var, Looper looper, k4i k4iVar, uo8 uo8Var) {
        this.l = uuid;
        this.c = fj2Var;
        this.d = u6gVar;
        this.b = m94Var;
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
        this.k = sm4Var;
        this.h = new zy2();
        this.i = k4iVar;
        this.j = uo8Var;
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
    public final void c(bv3 bv3Var) {
        p();
        int i = this.q;
        if (i <= 0) {
            cdg.d("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.q = i2;
        if (i2 == 0) {
            this.p = (byte) 0;
            c1 c1Var = this.n;
            String str = t7f.a;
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
                this.b.S(bArr);
                this.v = null;
            }
        }
        if (bv3Var != null) {
            this.h.g(bv3Var);
            if (this.h.c(bv3Var) == 0) {
                bv3Var.e();
            }
        }
        u6g u6gVar = this.d;
        int i3 = this.q;
        gd3 gd3Var = (gd3) u6gVar.a;
        if (i3 == 1 && gd3Var.I > 0 && gd3Var.w != -9223372036854775807L) {
            gd3Var.H.add(this);
            Handler handler = gd3Var.N;
            handler.getClass();
            handler.postAtTime(new ed3(this, (byte) 1), this, SystemClock.uptimeMillis() + gd3Var.w);
        } else if (i3 == 0) {
            gd3Var.x.remove(this);
            if (gd3Var.K == this) {
                gd3Var.K = null;
            }
            if (gd3Var.L == this) {
                gd3Var.L = null;
            }
            fj2 fj2Var = gd3Var.n;
            HashSet hashSet = (HashSet) fj2Var.b;
            hashSet.remove(this);
            if (((cd3) fj2Var.c) == this) {
                fj2Var.c = null;
                if (!hashSet.isEmpty()) {
                    cd3 cd3Var = (cd3) hashSet.iterator().next();
                    fj2Var.c = cd3Var;
                    l94 g = cd3Var.b.g();
                    cd3Var.z = g;
                    ad3 ad3Var = cd3Var.s;
                    String str2 = t7f.a;
                    g.getClass();
                    ad3Var.getClass();
                    ad3Var.obtainMessage(1, new bd3(eh6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), g)).sendToTarget();
                }
            }
            if (gd3Var.w != -9223372036854775807L) {
                Handler handler2 = gd3Var.N;
                handler2.getClass();
                handler2.removeCallbacksAndMessages(this);
                gd3Var.H.remove(this);
            }
        }
        gd3Var.i();
    }

    @Override
    public final void d(bv3 bv3Var) {
        int i;
        p();
        boolean z = false;
        if (this.q < 0) {
            cdg.d("DefaultDrmSession", "Session reference count less than zero: " + this.q);
            this.q = 0;
        }
        if (bv3Var != null) {
            zy2 zy2Var = this.h;
            synchronized (zy2Var.a) {
                ArrayList arrayList = new ArrayList(zy2Var.d);
                arrayList.add(bv3Var);
                zy2Var.d = DesugarCollections.unmodifiableList(arrayList);
                Integer num = (Integer) zy2Var.b.get(bv3Var);
                if (num == null) {
                    HashSet hashSet = new HashSet(zy2Var.c);
                    hashSet.add(bv3Var);
                    zy2Var.c = DesugarCollections.unmodifiableSet(hashSet);
                }
                HashMap hashMap = zy2Var.b;
                if (num != null) {
                    i = num.intValue() + 1;
                } else {
                    i = 1;
                }
                hashMap.put(bv3Var, Integer.valueOf(i));
            }
        }
        int i2 = this.q + 1;
        this.q = i2;
        if (i2 == 1) {
            if (this.p == 2) {
                z = true;
            }
            evh.q(z);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.r = handlerThread;
            handlerThread.start();
            this.s = new ad3(this, this.r.getLooper());
            if (n()) {
                j(true);
            }
        } else if (bv3Var != null && k() && this.h.c(bv3Var) == 1) {
            bv3Var.c(this.p);
        }
        gd3 gd3Var = (gd3) this.d.a;
        if (gd3Var.w != -9223372036854775807L) {
            gd3Var.H.remove(this);
            Handler handler = gd3Var.N;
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
        return this.b.N0(str, bArr);
    }

    @Override
    public final xu3 g() {
        p();
        if (this.p == 1) {
            return this.u;
        }
        return null;
    }

    @Override
    public final pw4 h() {
        p();
        return this.t;
    }

    public final void i(nv2 nv2Var) {
        Set<bv3> set;
        zy2 zy2Var = this.h;
        synchronized (zy2Var.a) {
            set = zy2Var.c;
        }
        for (bv3 bv3Var : set) {
            nv2Var.accept(bv3Var);
        }
    }

    public final void j(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cd3.j(boolean):void");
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
        Set<bv3> set;
        if (th instanceof MediaDrm.MediaDrmStateException) {
            i2 = t7f.C(t7f.D(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        } else {
            if (!(th instanceof MediaDrmResetException)) {
                if (!(th instanceof NotProvisionedException) && !oih.b(th)) {
                    if (th instanceof DeniedByServerException) {
                        i2 = 6007;
                    } else if (th instanceof m5f) {
                        i2 = 6001;
                    } else if (th instanceof dd3) {
                        i2 = 6003;
                    } else if (th instanceof q46) {
                        i2 = 6008;
                    } else if (i != 1) {
                        if (i == 2) {
                            i2 = 6004;
                        } else if (i != 3) {
                            q78.d();
                            return;
                        }
                    }
                }
                i2 = 6002;
            }
            i2 = 6006;
        }
        this.u = new xu3(i2, th);
        cdg.e("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            zy2 zy2Var = this.h;
            synchronized (zy2Var.a) {
                set = zy2Var.c;
            }
            for (bv3 bv3Var : set) {
                bv3Var.d((Exception) th);
            }
        } else if (th instanceof Error) {
            if (!oih.c(th) && !oih.b(th)) {
                throw ((Error) th);
            }
        } else {
            as3.e("Unexpected Throwable subclass", th);
            return;
        }
        if (this.p != 4) {
            this.p = (byte) 1;
        }
    }

    public final void m(Throwable th, boolean z) {
        int i;
        if (!(th instanceof NotProvisionedException) && !oih.b(th)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cd3.n():boolean");
    }

    public final void o(int i, boolean z, byte[] bArr) {
        try {
            synchronized (this.o) {
                this.y = new ae3((byte) 16);
                List list = this.a;
                if (list != null) {
                    dv5.q(list);
                }
            }
            k94 A0 = this.b.A0(bArr, this.a, i, this.g);
            this.x = A0;
            ad3 ad3Var = this.s;
            String str = t7f.a;
            A0.getClass();
            ad3Var.getClass();
            ad3Var.obtainMessage(2, new bd3(eh6.h.getAndIncrement(), z, SystemClock.elapsedRealtime(), A0)).sendToTarget();
        } catch (Exception | NoSuchMethodError e) {
            m(e, true);
        }
    }

    public final void p() {
        Thread currentThread = Thread.currentThread();
        Looper looper = this.m;
        if (currentThread != looper.getThread()) {
            cdg.h("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + looper.getThread().getName(), new IllegalStateException());
        }
    }
}
