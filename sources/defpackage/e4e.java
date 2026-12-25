package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
public final class e4e implements ServiceConnection {
    public final rk0 a;
    public final q4e b;
    public final q4e c;
    public final qk0 d;

    public e4e(qk0 qk0Var, rk0 rk0Var) {
        this.d = qk0Var;
        x1e x1eVar = qk0Var.B;
        this.b = new q4e(x1eVar);
        this.c = new q4e(x1eVar);
        this.a = rk0Var;
    }

    public final Long a(boolean z) {
        if (z) {
            q4e q4eVar = this.b;
            if (q4eVar.b) {
                long a = q4eVar.a.a();
                if (q4eVar.b) {
                    q4eVar.b = false;
                    long j = (a - q4eVar.d) + q4eVar.c;
                    q4eVar.c = j;
                    return Long.valueOf(j / 1000000);
                }
                qac.g("This stopwatch is already stopped.");
                return null;
            }
        } else {
            q4e q4eVar2 = this.c;
            if (q4eVar2.b) {
                long a2 = q4eVar2.a.a();
                if (q4eVar2.b) {
                    q4eVar2.b = false;
                    long j2 = (a2 - q4eVar2.d) + q4eVar2.c;
                    q4eVar2.c = j2;
                    return Long.valueOf(j2 / 1000000);
                }
                qac.g("This stopwatch is already stopped.");
            }
        }
        return null;
    }

    public final void b(bl0 bl0Var, int i, String str, boolean z) {
        try {
            r9f s = kaf.s();
            int i2 = bl0Var.a;
            s.b();
            kaf.r((kaf) s.b, i2);
            String str2 = bl0Var.c;
            s.b();
            kaf.o((kaf) s.b, str2);
            s.b();
            kaf.q((kaf) s.b, i);
            if (str != null) {
                s.b();
                kaf.n((kaf) s.b, str);
            }
            Long a = a(z);
            qk0 qk0Var = this.d;
            if (z) {
                aif r = iif.r();
                r.c(false);
                r.d();
                if (a != null) {
                    long longValue = a.longValue();
                    r.b();
                    iif.p((iif) r.b, longValue);
                }
                y7f u = k8f.u();
                u.c(s);
                u.b();
                k8f.t((k8f) u.b, 6);
                u.d(r);
                qk0Var.h((k8f) u.a());
                return;
            }
            tgf p = ehf.p();
            p.b();
            ehf.n((ehf) p.b, (kaf) s.a());
            if (a != null) {
                long longValue2 = a.longValue();
                p.b();
                ehf.o((ehf) p.b, longValue2);
            }
            qk0Var.h.O((ehf) p.a());
        } catch (Throwable th) {
            f8e.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void c(bl0 bl0Var) {
        qk0 qk0Var = this.d;
        synchronized (qk0Var.a) {
            if (qk0Var.b == 3) {
                return;
            }
            try {
                this.a.a(bl0Var);
            } catch (Throwable th) {
                f8e.i("BillingClient", "Exception while calling onBillingSetupFinished.", th);
            }
        }
    }

    @Override
    public final void onBindingDied(ComponentName componentName) {
        f8e.h("BillingClient", "Billing service died.");
        try {
            qk0 qk0Var = this.d;
            boolean q = qk0.q(qk0Var);
            t7b t7bVar = qk0Var.h;
            if (q) {
                y7f u = k8f.u();
                u.b();
                k8f.t((k8f) u.b, 6);
                r9f s = kaf.s();
                s.b();
                kaf.q((kaf) s.b, 110);
                u.c(s);
                aif r = iif.r();
                r.c(false);
                r.d();
                u.d(r);
                t7bVar.J((k8f) u.a());
            } else {
                t7bVar.N(abf.n());
            }
        } catch (Throwable th) {
            f8e.i("BillingClient", "Unable to log.", th);
        }
        qk0 qk0Var2 = this.d;
        synchronized (qk0Var2.a) {
            if (qk0Var2.b != 3 && qk0Var2.b != 0) {
                qk0Var2.k(0);
                qk0Var2.m();
                try {
                    this.a.b();
                } catch (Throwable th2) {
                    f8e.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        qzd pqdVar;
        f8e.g("BillingClient", "Billing service connected.");
        qk0 qk0Var = this.d;
        synchronized (qk0Var.a) {
            if (qk0Var.b == 3) {
                return;
            }
            int i = pzd.b;
            if (iBinder == null) {
                pqdVar = 0;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
                if (queryLocalInterface instanceof qzd) {
                    pqdVar = (qzd) queryLocalInterface;
                } else {
                    pqdVar = new pqd(iBinder, "com.android.vending.billing.IInAppBillingService", (byte) 10);
                }
            }
            qk0Var.i = pqdVar;
            if (qk0.f(new au7(this, (byte) 3), 30000L, new w3e(this, (byte) 0), qk0Var.r(), qk0Var.e()) == null) {
                bl0 u = qk0Var.u();
                qk0Var.j(25, u);
                c(u);
            }
        }
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        f8e.h("BillingClient", "Billing service disconnected.");
        try {
            qk0 qk0Var = this.d;
            boolean q = qk0.q(qk0Var);
            t7b t7bVar = qk0Var.h;
            if (q) {
                y7f u = k8f.u();
                u.b();
                k8f.t((k8f) u.b, 6);
                r9f s = kaf.s();
                s.b();
                kaf.q((kaf) s.b, 109);
                u.c(s);
                aif r = iif.r();
                r.c(false);
                r.d();
                u.d(r);
                t7bVar.J((k8f) u.a());
            } else {
                t7bVar.P(thf.n());
            }
        } catch (Throwable th) {
            f8e.i("BillingClient", "Unable to log.", th);
        }
        q4e q4eVar = this.c;
        q4eVar.c = 0L;
        q4eVar.b = false;
        q4eVar.a();
        qk0 qk0Var2 = this.d;
        synchronized (qk0Var2.a) {
            if (qk0Var2.b != 3) {
                qk0Var2.k(0);
                try {
                    this.a.b();
                } catch (Throwable th2) {
                    f8e.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }
}
