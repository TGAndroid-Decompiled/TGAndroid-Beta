package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
public final class uof implements ServiceConnection {
    public final ok0 a;
    public final gpf b;
    public final gpf c;
    public final nk0 d;

    public uof(nk0 nk0Var, ok0 ok0Var) {
        this.d = nk0Var;
        nmf nmfVar = nk0Var.B;
        this.b = new gpf(nmfVar);
        this.c = new gpf(nmfVar);
        this.a = ok0Var;
    }

    public final Long a(boolean z) {
        if (z) {
            gpf gpfVar = this.b;
            if (gpfVar.b) {
                long a = gpfVar.a.a();
                if (gpfVar.b) {
                    gpfVar.b = false;
                    long j = (a - gpfVar.d) + gpfVar.c;
                    gpfVar.c = j;
                    return Long.valueOf(j / 1000000);
                }
                dld.b("This stopwatch is already stopped.");
                return null;
            }
        } else {
            gpf gpfVar2 = this.c;
            if (gpfVar2.b) {
                long a2 = gpfVar2.a.a();
                if (gpfVar2.b) {
                    gpfVar2.b = false;
                    long j2 = (a2 - gpfVar2.d) + gpfVar2.c;
                    gpfVar2.c = j2;
                    return Long.valueOf(j2 / 1000000);
                }
                dld.b("This stopwatch is already stopped.");
            }
        }
        return null;
    }

    public final void b(yk0 yk0Var, int i, String str, boolean z) {
        try {
            gug s = zug.s();
            int i2 = yk0Var.a;
            s.b();
            zug.r((zug) s.b, i2);
            String str2 = yk0Var.c;
            s.b();
            zug.o((zug) s.b, str2);
            s.b();
            zug.q((zug) s.b, i);
            if (str != null) {
                s.b();
                zug.n((zug) s.b, str);
            }
            Long a = a(z);
            nk0 nk0Var = this.d;
            if (z) {
                p2h r = x2h.r();
                r.c(false);
                r.d();
                if (a != null) {
                    long longValue = a.longValue();
                    r.b();
                    x2h.p((x2h) r.b, longValue);
                }
                nsg u = zsg.u();
                u.c(s);
                u.b();
                zsg.t((zsg) u.b, 6);
                u.d(r);
                nk0Var.h((zsg) u.a());
                return;
            }
            i1h p = t1h.p();
            p.b();
            t1h.n((t1h) p.b, (zug) s.a());
            if (a != null) {
                long longValue2 = a.longValue();
                p.b();
                t1h.o((t1h) p.b, longValue2);
            }
            nk0Var.h.N((t1h) p.a());
        } catch (Throwable th) {
            vsf.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void c(yk0 yk0Var) {
        nk0 nk0Var = this.d;
        synchronized (nk0Var.a) {
            if (nk0Var.b == 3) {
                return;
            }
            try {
                this.a.a(yk0Var);
            } catch (Throwable th) {
                vsf.i("BillingClient", "Exception while calling onBillingSetupFinished.", th);
            }
        }
    }

    @Override
    public final void onBindingDied(ComponentName componentName) {
        vsf.h("BillingClient", "Billing service died.");
        try {
            nk0 nk0Var = this.d;
            boolean q = nk0.q(nk0Var);
            l8b l8bVar = nk0Var.h;
            if (q) {
                nsg u = zsg.u();
                u.b();
                zsg.t((zsg) u.b, 6);
                gug s = zug.s();
                s.b();
                zug.q((zug) s.b, 110);
                u.c(s);
                p2h r = x2h.r();
                r.c(false);
                r.d();
                u.d(r);
                l8bVar.I((zsg) u.a());
            } else {
                l8bVar.M(pvg.n());
            }
        } catch (Throwable th) {
            vsf.i("BillingClient", "Unable to log.", th);
        }
        nk0 nk0Var2 = this.d;
        synchronized (nk0Var2.a) {
            if (nk0Var2.b != 3 && nk0Var2.b != 0) {
                nk0Var2.k(0);
                nk0Var2.m();
                try {
                    this.a.b();
                } catch (Throwable th2) {
                    vsf.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        gkf ebfVar;
        vsf.g("BillingClient", "Billing service connected.");
        nk0 nk0Var = this.d;
        synchronized (nk0Var.a) {
            if (nk0Var.b == 3) {
                return;
            }
            int i = fkf.b;
            if (iBinder == null) {
                ebfVar = 0;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
                if (queryLocalInterface instanceof gkf) {
                    ebfVar = (gkf) queryLocalInterface;
                } else {
                    ebfVar = new ebf(iBinder, "com.android.vending.billing.IInAppBillingService", (byte) 10);
                }
            }
            nk0Var.i = ebfVar;
            if (nk0.f(new ku7(this, (byte) 3), 30000L, new mof(this, (byte) 0), nk0Var.r(), nk0Var.e()) == null) {
                yk0 u = nk0Var.u();
                nk0Var.j(25, u);
                c(u);
            }
        }
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        vsf.h("BillingClient", "Billing service disconnected.");
        try {
            nk0 nk0Var = this.d;
            boolean q = nk0.q(nk0Var);
            l8b l8bVar = nk0Var.h;
            if (q) {
                nsg u = zsg.u();
                u.b();
                zsg.t((zsg) u.b, 6);
                gug s = zug.s();
                s.b();
                zug.q((zug) s.b, 109);
                u.c(s);
                p2h r = x2h.r();
                r.c(false);
                r.d();
                u.d(r);
                l8bVar.I((zsg) u.a());
            } else {
                l8bVar.O(i2h.n());
            }
        } catch (Throwable th) {
            vsf.i("BillingClient", "Unable to log.", th);
        }
        gpf gpfVar = this.c;
        gpfVar.c = 0L;
        gpfVar.b = false;
        gpfVar.a();
        nk0 nk0Var2 = this.d;
        synchronized (nk0Var2.a) {
            if (nk0Var2.b != 3) {
                nk0Var2.k(0);
                try {
                    this.a.b();
                } catch (Throwable th2) {
                    vsf.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }
}
