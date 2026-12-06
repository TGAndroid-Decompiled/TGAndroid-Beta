package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
public final class aqd implements ServiceConnection {
    public final zi0 a;
    public final mqd b;
    public final mqd c;
    public final int d;
    public final yi0 e;

    public aqd(yi0 yi0Var, zi0 zi0Var, int i) {
        this.e = yi0Var;
        snd sndVar = yi0Var.B;
        this.b = new mqd(sndVar);
        this.c = new mqd(sndVar);
        this.a = zi0Var;
        this.d = i;
    }

    public final Long a(boolean z) {
        if (z) {
            mqd mqdVar = this.b;
            if (mqdVar.b) {
                long a = mqdVar.a.a();
                if (mqdVar.b) {
                    mqdVar.b = false;
                    long j = (a - mqdVar.d) + mqdVar.c;
                    mqdVar.c = j;
                    return Long.valueOf(j / 1000000);
                }
                fpb.c("This stopwatch is already stopped.");
                return null;
            }
        } else {
            mqd mqdVar2 = this.c;
            if (mqdVar2.b) {
                long a2 = mqdVar2.a.a();
                if (mqdVar2.b) {
                    mqdVar2.b = false;
                    long j2 = (a2 - mqdVar2.d) + mqdVar2.c;
                    mqdVar2.c = j2;
                    return Long.valueOf(j2 / 1000000);
                }
                fpb.c("This stopwatch is already stopped.");
            }
        }
        return null;
    }

    public final void b(kj0 kj0Var, int i, String str, boolean z) {
        boolean z2;
        try {
            ove s = hwe.s();
            int i2 = kj0Var.a;
            s.b();
            hwe.r((hwe) s.b, i2);
            String str2 = kj0Var.c;
            s.b();
            hwe.o((hwe) s.b, str2);
            s.b();
            hwe.q((hwe) s.b, i);
            if (str != null) {
                s.b();
                hwe.n((hwe) s.b, str);
            }
            Long a = a(z);
            yi0 yi0Var = this.e;
            if (z) {
                x3f r = f4f.r();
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
                    f4f.p((f4f) r.b, longValue);
                }
                vte u = hue.u();
                u.c(s);
                u.b();
                hue.t((hue) u.b, 6);
                u.d(r);
                yi0Var.h((hue) u.a());
                return;
            }
            q2f p = b3f.p();
            p.b();
            b3f.n((b3f) p.b, (hwe) s.a());
            if (a != null) {
                long longValue2 = a.longValue();
                p.b();
                b3f.o((b3f) p.b, longValue2);
            }
            yi0Var.h.E((b3f) p.a());
        } catch (Throwable th) {
            bud.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void c(kj0 kj0Var) {
        yi0 yi0Var = this.e;
        synchronized (yi0Var.a) {
            if (yi0Var.b == 3) {
                return;
            }
            try {
                this.a.a(kj0Var);
            } catch (Throwable th) {
                bud.i("BillingClient", "Exception while calling onBillingSetupFinished.", th);
            }
        }
    }

    @Override
    public final void onBindingDied(ComponentName componentName) {
        boolean z;
        bud.h("BillingClient", "Billing service died.");
        try {
            yi0 yi0Var = this.e;
            boolean q = yi0.q(yi0Var);
            bec becVar = yi0Var.h;
            if (q) {
                vte u = hue.u();
                u.b();
                hue.t((hue) u.b, 6);
                ove s = hwe.s();
                s.b();
                hwe.q((hwe) s.b, 110);
                u.c(s);
                x3f r = f4f.r();
                int i = this.d;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                r.c(z);
                r.d(i);
                u.d(r);
                becVar.z((hue) u.a());
            } else {
                becVar.D(xwe.n());
            }
        } catch (Throwable th) {
            bud.i("BillingClient", "Unable to log.", th);
        }
        yi0 yi0Var2 = this.e;
        synchronized (yi0Var2.a) {
            if (yi0Var2.b != 3 && yi0Var2.b != 0) {
                yi0Var2.k(0);
                yi0Var2.m();
                try {
                    this.a.b();
                } catch (Throwable th2) {
                    bud.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        jld hcdVar;
        bud.g("BillingClient", "Billing service connected.");
        yi0 yi0Var = this.e;
        synchronized (yi0Var.a) {
            if (yi0Var.b == 3) {
                return;
            }
            int i = ild.b;
            if (iBinder == null) {
                hcdVar = 0;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
                if (queryLocalInterface instanceof jld) {
                    hcdVar = (jld) queryLocalInterface;
                } else {
                    hcdVar = new hcd(iBinder, "com.android.vending.billing.IInAppBillingService", (byte) 10);
                }
            }
            yi0Var.i = hcdVar;
            if (yi0.f(new pl7(this, (byte) 3), 30000L, new jra(this, (byte) 29), yi0Var.r(), yi0Var.e()) == null) {
                int i2 = this.d;
                kj0 u = yi0Var.u();
                yi0Var.j(25, i2, u);
                c(u);
            }
        }
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        boolean z;
        bud.h("BillingClient", "Billing service disconnected.");
        try {
            yi0 yi0Var = this.e;
            boolean q = yi0.q(yi0Var);
            bec becVar = yi0Var.h;
            if (q) {
                vte u = hue.u();
                u.b();
                hue.t((hue) u.b, 6);
                ove s = hwe.s();
                s.b();
                hwe.q((hwe) s.b, 109);
                u.c(s);
                x3f r = f4f.r();
                int i = this.d;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                r.c(z);
                r.d(i);
                u.d(r);
                becVar.z((hue) u.a());
            } else {
                becVar.F(q3f.n());
            }
        } catch (Throwable th) {
            bud.i("BillingClient", "Unable to log.", th);
        }
        mqd mqdVar = this.c;
        mqdVar.c = 0L;
        mqdVar.b = false;
        mqdVar.a();
        yi0 yi0Var2 = this.e;
        synchronized (yi0Var2.a) {
            if (yi0Var2.b != 3) {
                yi0Var2.k(0);
                try {
                    this.a.b();
                } catch (Throwable th2) {
                    bud.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }
}
