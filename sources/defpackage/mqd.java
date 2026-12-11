package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
public final class mqd implements ServiceConnection {
    public final fj0 a;
    public final yqd b;
    public final yqd c;
    public final int d;
    public final ej0 e;

    public mqd(ej0 ej0Var, fj0 fj0Var, int i) {
        this.e = ej0Var;
        eod eodVar = ej0Var.B;
        this.b = new yqd(eodVar);
        this.c = new yqd(eodVar);
        this.a = fj0Var;
        this.d = i;
    }

    public final Long a(boolean z) {
        if (z) {
            yqd yqdVar = this.b;
            if (yqdVar.b) {
                long a = yqdVar.a.a();
                if (yqdVar.b) {
                    yqdVar.b = false;
                    long j = (a - yqdVar.d) + yqdVar.c;
                    yqdVar.c = j;
                    return Long.valueOf(j / 1000000);
                }
                xpb.d("This stopwatch is already stopped.");
                return null;
            }
        } else {
            yqd yqdVar2 = this.c;
            if (yqdVar2.b) {
                long a2 = yqdVar2.a.a();
                if (yqdVar2.b) {
                    yqdVar2.b = false;
                    long j2 = (a2 - yqdVar2.d) + yqdVar2.c;
                    yqdVar2.c = j2;
                    return Long.valueOf(j2 / 1000000);
                }
                xpb.d("This stopwatch is already stopped.");
            }
        }
        return null;
    }

    public final void b(qj0 qj0Var, int i, String str, boolean z) {
        boolean z2;
        try {
            zve s = swe.s();
            int i2 = qj0Var.a;
            s.b();
            swe.r((swe) s.b, i2);
            String str2 = qj0Var.c;
            s.b();
            swe.o((swe) s.b, str2);
            s.b();
            swe.q((swe) s.b, i);
            if (str != null) {
                s.b();
                swe.n((swe) s.b, str);
            }
            Long a = a(z);
            ej0 ej0Var = this.e;
            if (z) {
                i4f r = q4f.r();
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
                    q4f.p((q4f) r.b, longValue);
                }
                gue u = sue.u();
                u.c(s);
                u.b();
                sue.t((sue) u.b, 6);
                u.d(r);
                ej0Var.h((sue) u.a());
                return;
            }
            b3f p = m3f.p();
            p.b();
            m3f.n((m3f) p.b, (swe) s.a());
            if (a != null) {
                long longValue2 = a.longValue();
                p.b();
                m3f.o((m3f) p.b, longValue2);
            }
            ej0Var.h.G((m3f) p.a());
        } catch (Throwable th) {
            nud.i("BillingClient", "Unable to log.", th);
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
                nud.i("BillingClient", "Exception while calling onBillingSetupFinished.", th);
            }
        }
    }

    @Override
    public final void onBindingDied(ComponentName componentName) {
        boolean z;
        nud.h("BillingClient", "Billing service died.");
        try {
            ej0 ej0Var = this.e;
            boolean q = ej0.q(ej0Var);
            qec qecVar = ej0Var.h;
            if (q) {
                gue u = sue.u();
                u.b();
                sue.t((sue) u.b, 6);
                zve s = swe.s();
                s.b();
                swe.q((swe) s.b, 110);
                u.c(s);
                i4f r = q4f.r();
                int i = this.d;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                r.c(z);
                r.d(i);
                u.d(r);
                qecVar.B((sue) u.a());
            } else {
                qecVar.F(ixe.n());
            }
        } catch (Throwable th) {
            nud.i("BillingClient", "Unable to log.", th);
        }
        ej0 ej0Var2 = this.e;
        synchronized (ej0Var2.a) {
            if (ej0Var2.b != 3 && ej0Var2.b != 0) {
                ej0Var2.k(0);
                ej0Var2.m();
                try {
                    this.a.b();
                } catch (Throwable th2) {
                    nud.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        vld tcdVar;
        nud.g("BillingClient", "Billing service connected.");
        ej0 ej0Var = this.e;
        synchronized (ej0Var.a) {
            if (ej0Var.b == 3) {
                return;
            }
            int i = uld.b;
            if (iBinder == null) {
                tcdVar = 0;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
                if (queryLocalInterface instanceof vld) {
                    tcdVar = (vld) queryLocalInterface;
                } else {
                    tcdVar = new tcd(iBinder, "com.android.vending.billing.IInAppBillingService", (byte) 10);
                }
            }
            ej0Var.i = tcdVar;
            if (ej0.f(new im7(this, (byte) 3), 30000L, new osa(this, (byte) 28), ej0Var.r(), ej0Var.e()) == null) {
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
        nud.h("BillingClient", "Billing service disconnected.");
        try {
            ej0 ej0Var = this.e;
            boolean q = ej0.q(ej0Var);
            qec qecVar = ej0Var.h;
            if (q) {
                gue u = sue.u();
                u.b();
                sue.t((sue) u.b, 6);
                zve s = swe.s();
                s.b();
                swe.q((swe) s.b, 109);
                u.c(s);
                i4f r = q4f.r();
                int i = this.d;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                r.c(z);
                r.d(i);
                u.d(r);
                qecVar.B((sue) u.a());
            } else {
                qecVar.H(b4f.n());
            }
        } catch (Throwable th) {
            nud.i("BillingClient", "Unable to log.", th);
        }
        yqd yqdVar = this.c;
        yqdVar.c = 0L;
        yqdVar.b = false;
        yqdVar.a();
        ej0 ej0Var2 = this.e;
        synchronized (ej0Var2.a) {
            if (ej0Var2.b != 3) {
                ej0Var2.k(0);
                try {
                    this.a.b();
                } catch (Throwable th2) {
                    nud.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }
}
