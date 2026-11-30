package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
public final class kkd implements ServiceConnection {
    public final wh0 a;
    public final wkd b;
    public final wkd c;
    public final vh0 d;

    public kkd(vh0 vh0Var, wh0 wh0Var) {
        this.d = vh0Var;
        cid cidVar = vh0Var.B;
        this.b = new wkd(cidVar);
        this.c = new wkd(cidVar);
        this.a = wh0Var;
    }

    public final Long a(boolean z) {
        if (z) {
            wkd wkdVar = this.b;
            if (wkdVar.b) {
                long a = wkdVar.a.a();
                if (wkdVar.b) {
                    wkdVar.b = false;
                    long j = (a - wkdVar.d) + wkdVar.c;
                    wkdVar.c = j;
                    return Long.valueOf(j / 1000000);
                }
                wtb.i("This stopwatch is already stopped.");
                return null;
            }
        } else {
            wkd wkdVar2 = this.c;
            if (wkdVar2.b) {
                long a2 = wkdVar2.a.a();
                if (wkdVar2.b) {
                    wkdVar2.b = false;
                    long j2 = (a2 - wkdVar2.d) + wkdVar2.c;
                    wkdVar2.c = j2;
                    return Long.valueOf(j2 / 1000000);
                }
                wtb.i("This stopwatch is already stopped.");
            }
        }
        return null;
    }

    public final void b(gi0 gi0Var, int i, String str, boolean z) {
        try {
            aqe s = tqe.s();
            int i2 = gi0Var.a;
            s.b();
            tqe.r((tqe) s.b, i2);
            String str2 = gi0Var.c;
            s.b();
            tqe.o((tqe) s.b, str2);
            s.b();
            tqe.q((tqe) s.b, i);
            if (str != null) {
                s.b();
                tqe.n((tqe) s.b, str);
            }
            Long a = a(z);
            vh0 vh0Var = this.d;
            if (z) {
                jye r = rye.r();
                r.c(false);
                r.d();
                if (a != null) {
                    long longValue = a.longValue();
                    r.b();
                    rye.p((rye) r.b, longValue);
                }
                hoe u = toe.u();
                u.c(s);
                u.b();
                toe.t((toe) u.b, 6);
                u.d(r);
                vh0Var.h((toe) u.a());
                return;
            }
            cxe p = nxe.p();
            p.b();
            nxe.n((nxe) p.b, (tqe) s.a());
            if (a != null) {
                long longValue2 = a.longValue();
                p.b();
                nxe.o((nxe) p.b, longValue2);
            }
            vh0Var.h.o((nxe) p.a());
        } catch (Throwable th) {
            lod.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void c(gi0 gi0Var) {
        vh0 vh0Var = this.d;
        synchronized (vh0Var.a) {
            if (vh0Var.b == 3) {
                return;
            }
            try {
                this.a.a(gi0Var);
            } catch (Throwable th) {
                lod.i("BillingClient", "Exception while calling onBillingSetupFinished.", th);
            }
        }
    }

    @Override
    public final void onBindingDied(ComponentName componentName) {
        lod.h("BillingClient", "Billing service died.");
        try {
            vh0 vh0Var = this.d;
            boolean q = vh0.q(vh0Var);
            qkc qkcVar = vh0Var.h;
            if (q) {
                hoe u = toe.u();
                u.b();
                toe.t((toe) u.b, 6);
                aqe s = tqe.s();
                s.b();
                tqe.q((tqe) s.b, 110);
                u.c(s);
                jye r = rye.r();
                r.c(false);
                r.d();
                u.d(r);
                qkcVar.h((toe) u.a());
            } else {
                qkcVar.n(jre.n());
            }
        } catch (Throwable th) {
            lod.i("BillingClient", "Unable to log.", th);
        }
        vh0 vh0Var2 = this.d;
        synchronized (vh0Var2.a) {
            if (vh0Var2.b != 3 && vh0Var2.b != 0) {
                vh0Var2.k(0);
                vh0Var2.m();
                try {
                    this.a.b();
                } catch (Throwable th2) {
                    lod.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ufd s6dVar;
        lod.g("BillingClient", "Billing service connected.");
        vh0 vh0Var = this.d;
        synchronized (vh0Var.a) {
            if (vh0Var.b == 3) {
                return;
            }
            int i = tfd.b;
            if (iBinder == null) {
                s6dVar = 0;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
                if (queryLocalInterface instanceof ufd) {
                    s6dVar = (ufd) queryLocalInterface;
                } else {
                    s6dVar = new s6d(iBinder, "com.android.vending.billing.IInAppBillingService", (byte) 10);
                }
            }
            vh0Var.i = s6dVar;
            if (vh0.f(new bi7(this, (byte) 3), 30000L, new pxa(this, (byte) 27), vh0Var.r(), vh0Var.e()) == null) {
                gi0 u = vh0Var.u();
                vh0Var.j(25, u);
                c(u);
            }
        }
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        lod.h("BillingClient", "Billing service disconnected.");
        try {
            vh0 vh0Var = this.d;
            boolean q = vh0.q(vh0Var);
            qkc qkcVar = vh0Var.h;
            if (q) {
                hoe u = toe.u();
                u.b();
                toe.t((toe) u.b, 6);
                aqe s = tqe.s();
                s.b();
                tqe.q((tqe) s.b, 109);
                u.c(s);
                jye r = rye.r();
                r.c(false);
                r.d();
                u.d(r);
                qkcVar.h((toe) u.a());
            } else {
                qkcVar.p(cye.n());
            }
        } catch (Throwable th) {
            lod.i("BillingClient", "Unable to log.", th);
        }
        wkd wkdVar = this.c;
        wkdVar.c = 0L;
        wkdVar.b = false;
        wkdVar.a();
        vh0 vh0Var2 = this.d;
        synchronized (vh0Var2.a) {
            if (vh0Var2.b != 3) {
                vh0Var2.k(0);
                try {
                    this.a.b();
                } catch (Throwable th2) {
                    lod.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }
}
