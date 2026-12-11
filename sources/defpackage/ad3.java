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
public final class ad3 implements st3 {
    public final List a;
    public final l84 b;
    public final jj2 c;
    public final dd3 d;
    public final boolean e;
    public final boolean f;
    public final HashMap g;
    public final iz2 h;
    public final wff i;
    public final zn8 j;
    public final hl4 k;
    public final UUID l;
    public final Looper m;
    public final d1 n;
    public final Object o;
    public byte p;
    public int q;
    public HandlerThread r;
    public yc3 s;
    public wu4 t;
    public rt3 u;
    public byte[] v;
    public byte[] w;
    public j84 x;
    public fj4 y;
    public k84 z;

    public ad3(UUID uuid, l84 l84Var, jj2 jj2Var, dd3 dd3Var, List list, boolean z, boolean z2, byte[] bArr, HashMap hashMap, hl4 hl4Var, Looper looper, wff wffVar, zn8 zn8Var) {
        this.l = uuid;
        this.c = jj2Var;
        this.d = dd3Var;
        this.b = l84Var;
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
        this.k = hl4Var;
        this.h = new iz2();
        this.i = wffVar;
        this.j = zn8Var;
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
    public final void c(vt3 vt3Var) {
        p();
        int i = this.q;
        if (i <= 0) {
            hod.c("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.q = i2;
        if (i2 == 0) {
            this.p = (byte) 0;
            d1 d1Var = this.n;
            String str = nkc.a;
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
        if (vt3Var != null) {
            this.h.i(vt3Var);
            if (this.h.h(vt3Var) == 0) {
                vt3Var.e();
            }
        }
        dd3 dd3Var = this.d;
        int i3 = this.q;
        ed3 ed3Var = (ed3) dd3Var.b;
        if (i3 == 1 && ed3Var.F > 0 && ed3Var.w != -9223372036854775807L) {
            ed3Var.E.add(this);
            Handler handler = ed3Var.K;
            handler.getClass();
            handler.postAtTime(new je2(this, (byte) 29), this, SystemClock.uptimeMillis() + ed3Var.w);
        } else if (i3 == 0) {
            ed3Var.x.remove(this);
            if (ed3Var.H == this) {
                ed3Var.H = null;
            }
            if (ed3Var.I == this) {
                ed3Var.I = null;
            }
            jj2 jj2Var = ed3Var.n;
            HashSet hashSet = (HashSet) jj2Var.b;
            hashSet.remove(this);
            if (((ad3) jj2Var.c) == this) {
                jj2Var.c = null;
                if (!hashSet.isEmpty()) {
                    ad3 ad3Var = (ad3) hashSet.iterator().next();
                    jj2Var.c = ad3Var;
                    k84 e = ad3Var.b.e();
                    ad3Var.z = e;
                    yc3 yc3Var = ad3Var.s;
                    String str2 = nkc.a;
                    e.getClass();
                    yc3Var.getClass();
                    yc3Var.obtainMessage(1, new zc3(dg6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), e)).sendToTarget();
                }
            }
            if (ed3Var.w != -9223372036854775807L) {
                Handler handler2 = ed3Var.K;
                handler2.getClass();
                handler2.removeCallbacksAndMessages(this);
                ed3Var.E.remove(this);
            }
        }
        ed3Var.j();
    }

    @Override
    public final void d(vt3 vt3Var) {
        int i;
        p();
        boolean z = false;
        if (this.q < 0) {
            hod.c("DefaultDrmSession", "Session reference count less than zero: " + this.q);
            this.q = 0;
        }
        if (vt3Var != null) {
            iz2 iz2Var = this.h;
            synchronized (iz2Var.a) {
                ArrayList arrayList = new ArrayList(iz2Var.d);
                arrayList.add(vt3Var);
                iz2Var.d = DesugarCollections.unmodifiableList(arrayList);
                Integer num = (Integer) iz2Var.b.get(vt3Var);
                if (num == null) {
                    HashSet hashSet = new HashSet(iz2Var.c);
                    hashSet.add(vt3Var);
                    iz2Var.c = DesugarCollections.unmodifiableSet(hashSet);
                }
                HashMap hashMap = iz2Var.b;
                if (num != null) {
                    i = num.intValue() + 1;
                } else {
                    i = 1;
                }
                hashMap.put(vt3Var, Integer.valueOf(i));
            }
        }
        int i2 = this.q + 1;
        this.q = i2;
        if (i2 == 1) {
            if (this.p == 2) {
                z = true;
            }
            g5f.p(z);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.r = handlerThread;
            handlerThread.start();
            this.s = new yc3(this, this.r.getLooper());
            if (n()) {
                j(true);
            }
        } else if (vt3Var != null && k() && this.h.h(vt3Var) == 1) {
            vt3Var.c(this.p);
        }
        ed3 ed3Var = (ed3) this.d.b;
        if (ed3Var.w != -9223372036854775807L) {
            ed3Var.E.remove(this);
            Handler handler = ed3Var.K;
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
    public final rt3 g() {
        p();
        if (this.p == 1) {
            return this.u;
        }
        return null;
    }

    @Override
    public final wu4 h() {
        p();
        return this.t;
    }

    public final void i(sv2 sv2Var) {
        Set<vt3> set;
        iz2 iz2Var = this.h;
        synchronized (iz2Var.a) {
            set = iz2Var.c;
        }
        for (vt3 vt3Var : set) {
            sv2Var.accept(vt3Var);
        }
    }

    public final void j(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ad3.j(boolean):void");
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
        Set<vt3> set;
        if (th instanceof MediaDrm.MediaDrmStateException) {
            i2 = nkc.A(nkc.B(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        } else {
            if (!(th instanceof MediaDrmResetException)) {
                if (!(th instanceof NotProvisionedException) && !nse.b(th)) {
                    if (th instanceof DeniedByServerException) {
                        i2 = 6007;
                    } else if (th instanceof mic) {
                        i2 = 6001;
                    } else if (th instanceof bd3) {
                        i2 = 6003;
                    } else if (th instanceof i36) {
                        i2 = 6008;
                    } else if (i != 1) {
                        if (i == 2) {
                            i2 = 6004;
                        } else if (i != 3) {
                            dc8.i();
                            return;
                        }
                    }
                }
                i2 = 6002;
            }
            i2 = 6006;
        }
        this.u = new rt3(i2, th);
        hod.d("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            iz2 iz2Var = this.h;
            synchronized (iz2Var.a) {
                set = iz2Var.c;
            }
            for (vt3 vt3Var : set) {
                vt3Var.d((Exception) th);
            }
        } else if (th instanceof Error) {
            if (!nse.c(th) && !nse.b(th)) {
                throw ((Error) th);
            }
        } else {
            fu3.e("Unexpected Throwable subclass", th);
            return;
        }
        if (this.p != 4) {
            this.p = (byte) 1;
        }
    }

    public final void m(Throwable th, boolean z) {
        int i;
        if (!(th instanceof NotProvisionedException) && !nse.b(th)) {
            if (z) {
                i = 1;
            } else {
                i = 2;
            }
            l(i, th);
            return;
        }
        this.c.M(this);
    }

    public final boolean n() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ad3.n():boolean");
    }

    public final void o(int i, boolean z, byte[] bArr) {
        try {
            synchronized (this.o) {
                this.y = new fj4((byte) 12);
                List list = this.a;
                if (list != null) {
                    bu5.q(list);
                }
            }
            j84 q = this.b.q(bArr, this.a, i, this.g);
            this.x = q;
            yc3 yc3Var = this.s;
            String str = nkc.a;
            q.getClass();
            yc3Var.getClass();
            yc3Var.obtainMessage(2, new zc3(dg6.h.getAndIncrement(), z, SystemClock.elapsedRealtime(), q)).sendToTarget();
        } catch (Exception | NoSuchMethodError e) {
            m(e, true);
        }
    }

    public final void p() {
        Thread currentThread = Thread.currentThread();
        Looper looper = this.m;
        if (currentThread != looper.getThread()) {
            hod.g("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + looper.getThread().getName(), new IllegalStateException());
        }
    }
}
