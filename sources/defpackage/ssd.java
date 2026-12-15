package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
public final class ssd implements ServiceConnection {
    public final fj0 a;
    public final etd b;
    public final etd c;
    public final int d;
    public final ej0 e;

    public ssd(ej0 ej0Var, fj0 fj0Var, int i) {
        this.e = ej0Var;
        kqd kqdVar = ej0Var.B;
        this.b = new etd(kqdVar);
        this.c = new etd(kqdVar);
        this.a = fj0Var;
        this.d = i;
    }

    public final Long a(boolean z) {
        if (z) {
            etd etdVar = this.b;
            if (etdVar.b) {
                long a = etdVar.a.a();
                if (etdVar.b) {
                    etdVar.b = false;
                    long j = (a - etdVar.d) + etdVar.c;
                    etdVar.c = j;
                    return Long.valueOf(j / 1000000);
                }
                vrb.b("This stopwatch is already stopped.");
                return null;
            }
        } else {
            etd etdVar2 = this.c;
            if (etdVar2.b) {
                long a2 = etdVar2.a.a();
                if (etdVar2.b) {
                    etdVar2.b = false;
                    long j2 = (a2 - etdVar2.d) + etdVar2.c;
                    etdVar2.c = j2;
                    return Long.valueOf(j2 / 1000000);
                }
                vrb.b("This stopwatch is already stopped.");
            }
        }
        return null;
    }

    public final void b(qj0 qj0Var, int i, String str, boolean z) {
        boolean z2;
        try {
            gye s = zye.s();
            int i2 = qj0Var.a;
            s.b();
            zye.r((zye) s.b, i2);
            String str2 = qj0Var.c;
            s.b();
            zye.o((zye) s.b, str2);
            s.b();
            zye.q((zye) s.b, i);
            if (str != null) {
                s.b();
                zye.n((zye) s.b, str);
            }
            Long a = a(z);
            ej0 ej0Var = this.e;
            if (z) {
                p6f r = x6f.r();
                int i3 = this.d;
                if (i3 > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                r.c(z2);
                r.d(i3);
                if (a != null) {
                    long longValue = a.longValue();
                    r.b();
                    x6f.p((x6f) r.b, longValue);
                }
                nwe u = zwe.u();
                u.c(s);
                u.b();
                zwe.t((zwe) u.b, 6);
                u.d(r);
                ej0Var.h((zwe) u.a());
                return;
            }
            i5f p = t5f.p();
            p.b();
            t5f.n((t5f) p.b, (zye) s.a());
            if (a != null) {
                long longValue2 = a.longValue();
                p.b();
                t5f.o((t5f) p.b, longValue2);
            }
            ej0Var.h.H((t5f) p.a());
        } catch (Throwable th) {
            swd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void c(qj0 qj0Var) {
        ej0 ej0Var = this.e;
        synchronized (ej0Var.a) {
            if (ej0Var.b == 3) {
                return;
            }
            try {
                this.a.a(qj0Var);
            } catch (Throwable th) {
                swd.i("BillingClient", "Exception while calling onBillingSetupFinished.", th);
            }
        }
    }

    @Override
    public final void onBindingDied(ComponentName componentName) {
        boolean z;
        swd.h("BillingClient", "Billing service died.");
        try {
            ej0 ej0Var = this.e;
            boolean q = ej0.q(ej0Var);
            ugc ugcVar = ej0Var.h;
            if (q) {
                nwe u = zwe.u();
                u.b();
                zwe.t((zwe) u.b, 6);
                gye s = zye.s();
                s.b();
                zye.q((zye) s.b, 110);
                u.c(s);
                p6f r = x6f.r();
                int i = this.d;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                r.c(z);
                r.d(i);
                u.d(r);
                ugcVar.B((zwe) u.a());
            } else {
                ugcVar.G(pze.n());
            }
        } catch (Throwable th) {
            swd.i("BillingClient", "Unable to log.", th);
        }
        ej0 ej0Var2 = this.e;
        synchronized (ej0Var2.a) {
            if (ej0Var2.b != 3 && ej0Var2.b != 0) {
                ej0Var2.k(0);
                ej0Var2.m();
                try {
                    this.a.b();
                } catch (Throwable th2) {
                    swd.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        bod yedVar;
        swd.g("BillingClient", "Billing service connected.");
        ej0 ej0Var = this.e;
        synchronized (ej0Var.a) {
            if (ej0Var.b == 3) {
                return;
            }
            int i = aod.b;
            if (iBinder == null) {
                yedVar = 0;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
                if (queryLocalInterface instanceof bod) {
                    yedVar = (bod) queryLocalInterface;
                } else {
                    yedVar = new yed(iBinder, "com.android.vending.billing.IInAppBillingService", (byte) 10);
                }
            }
            ej0Var.i = yedVar;
            if (ej0.f(new ln7(this, (byte) 3), 30000L, new dua(this, (byte) 29), ej0Var.r(), ej0Var.e()) == null) {
                int i2 = this.d;
                qj0 u = ej0Var.u();
                ej0Var.j(25, i2, u);
                c(u);
            }
        }
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        boolean z;
        swd.h("BillingClient", "Billing service disconnected.");
        try {
            ej0 ej0Var = this.e;
            boolean q = ej0.q(ej0Var);
            ugc ugcVar = ej0Var.h;
            if (q) {
                nwe u = zwe.u();
                u.b();
                zwe.t((zwe) u.b, 6);
                gye s = zye.s();
                s.b();
                zye.q((zye) s.b, 109);
                u.c(s);
                p6f r = x6f.r();
                int i = this.d;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                r.c(z);
                r.d(i);
                u.d(r);
                ugcVar.B((zwe) u.a());
            } else {
                ugcVar.I(i6f.n());
            }
        } catch (Throwable th) {
            swd.i("BillingClient", "Unable to log.", th);
        }
        etd etdVar = this.c;
        etdVar.c = 0L;
        etdVar.b = false;
        etdVar.a();
        ej0 ej0Var2 = this.e;
        synchronized (ej0Var2.a) {
            if (ej0Var2.b != 3) {
                ej0Var2.k(0);
                try {
                    this.a.b();
                } catch (Throwable th2) {
                    swd.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }
}
