package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
public final class esd implements ServiceConnection {
    public final fj0 a;
    public final qsd b;
    public final qsd c;
    public final int d;
    public final ej0 e;

    public esd(ej0 ej0Var, fj0 fj0Var, int i) {
        this.e = ej0Var;
        wpd wpdVar = ej0Var.B;
        this.b = new qsd(wpdVar);
        this.c = new qsd(wpdVar);
        this.a = fj0Var;
        this.d = i;
    }

    public final Long a(boolean z) {
        if (z) {
            qsd qsdVar = this.b;
            if (qsdVar.b) {
                long a = qsdVar.a.a();
                if (qsdVar.b) {
                    qsdVar.b = false;
                    long j = (a - qsdVar.d) + qsdVar.c;
                    qsdVar.c = j;
                    return Long.valueOf(j / 1000000);
                }
                irb.b("This stopwatch is already stopped.");
                return null;
            }
        } else {
            qsd qsdVar2 = this.c;
            if (qsdVar2.b) {
                long a2 = qsdVar2.a.a();
                if (qsdVar2.b) {
                    qsdVar2.b = false;
                    long j2 = (a2 - qsdVar2.d) + qsdVar2.c;
                    qsdVar2.c = j2;
                    return Long.valueOf(j2 / 1000000);
                }
                irb.b("This stopwatch is already stopped.");
            }
        }
        return null;
    }

    public final void b(qj0 qj0Var, int i, String str, boolean z) {
        boolean z2;
        try {
            sxe s = lye.s();
            int i2 = qj0Var.a;
            s.b();
            lye.r((lye) s.b, i2);
            String str2 = qj0Var.c;
            s.b();
            lye.o((lye) s.b, str2);
            s.b();
            lye.q((lye) s.b, i);
            if (str != null) {
                s.b();
                lye.n((lye) s.b, str);
            }
            Long a = a(z);
            ej0 ej0Var = this.e;
            if (z) {
                b6f r = j6f.r();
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
                    j6f.p((j6f) r.b, longValue);
                }
                zve u = lwe.u();
                u.c(s);
                u.b();
                lwe.t((lwe) u.b, 6);
                u.d(r);
                ej0Var.h((lwe) u.a());
                return;
            }
            u4f p = f5f.p();
            p.b();
            f5f.n((f5f) p.b, (lye) s.a());
            if (a != null) {
                long longValue2 = a.longValue();
                p.b();
                f5f.o((f5f) p.b, longValue2);
            }
            ej0Var.h.L((f5f) p.a());
        } catch (Throwable th) {
            ewd.i("BillingClient", "Unable to log.", th);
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
                ewd.i("BillingClient", "Exception while calling onBillingSetupFinished.", th);
            }
        }
    }

    @Override
    public final void onBindingDied(ComponentName componentName) {
        boolean z;
        ewd.h("BillingClient", "Billing service died.");
        try {
            ej0 ej0Var = this.e;
            boolean q = ej0.q(ej0Var);
            bza bzaVar = ej0Var.h;
            if (q) {
                zve u = lwe.u();
                u.b();
                lwe.t((lwe) u.b, 6);
                sxe s = lye.s();
                s.b();
                lye.q((lye) s.b, 110);
                u.c(s);
                b6f r = j6f.r();
                int i = this.d;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                r.c(z);
                r.d(i);
                u.d(r);
                bzaVar.z((lwe) u.a());
            } else {
                bzaVar.I(bze.n());
            }
        } catch (Throwable th) {
            ewd.i("BillingClient", "Unable to log.", th);
        }
        ej0 ej0Var2 = this.e;
        synchronized (ej0Var2.a) {
            if (ej0Var2.b != 3 && ej0Var2.b != 0) {
                ej0Var2.k(0);
                ej0Var2.m();
                try {
                    this.a.b();
                } catch (Throwable th2) {
                    ewd.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ond ledVar;
        ewd.g("BillingClient", "Billing service connected.");
        ej0 ej0Var = this.e;
        synchronized (ej0Var.a) {
            if (ej0Var.b == 3) {
                return;
            }
            int i = nnd.b;
            if (iBinder == null) {
                ledVar = 0;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
                if (queryLocalInterface instanceof ond) {
                    ledVar = (ond) queryLocalInterface;
                } else {
                    ledVar = new led(iBinder, "com.android.vending.billing.IInAppBillingService", (byte) 10);
                }
            }
            ej0Var.i = ledVar;
            if (ej0.f(new fn7(this, (byte) 3), 30000L, new xta(this, (byte) 28), ej0Var.r(), ej0Var.e()) == null) {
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
        ewd.h("BillingClient", "Billing service disconnected.");
        try {
            ej0 ej0Var = this.e;
            boolean q = ej0.q(ej0Var);
            bza bzaVar = ej0Var.h;
            if (q) {
                zve u = lwe.u();
                u.b();
                lwe.t((lwe) u.b, 6);
                sxe s = lye.s();
                s.b();
                lye.q((lye) s.b, 109);
                u.c(s);
                b6f r = j6f.r();
                int i = this.d;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                r.c(z);
                r.d(i);
                u.d(r);
                bzaVar.z((lwe) u.a());
            } else {
                bzaVar.M(u5f.n());
            }
        } catch (Throwable th) {
            ewd.i("BillingClient", "Unable to log.", th);
        }
        qsd qsdVar = this.c;
        qsdVar.c = 0L;
        qsdVar.b = false;
        qsdVar.a();
        ej0 ej0Var2 = this.e;
        synchronized (ej0Var2.a) {
            if (ej0Var2.b != 3) {
                ej0Var2.k(0);
                try {
                    this.a.b();
                } catch (Throwable th2) {
                    ewd.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }
}
