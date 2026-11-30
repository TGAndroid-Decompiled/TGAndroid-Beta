package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
public final class cmd implements ServiceConnection {
    public final wh0 a;
    public final omd b;
    public final omd c;
    public final vh0 d;

    public cmd(vh0 vh0Var, wh0 wh0Var) {
        this.d = vh0Var;
        ujd ujdVar = vh0Var.B;
        this.b = new omd(ujdVar);
        this.c = new omd(ujdVar);
        this.a = wh0Var;
    }

    public final Long a(boolean z) {
        if (z) {
            omd omdVar = this.b;
            if (omdVar.b) {
                long a = omdVar.a.a();
                if (omdVar.b) {
                    omdVar.b = false;
                    long j = (a - omdVar.d) + omdVar.c;
                    omdVar.c = j;
                    return Long.valueOf(j / 1000000);
                }
                llb.g("This stopwatch is already stopped.");
                return null;
            }
        } else {
            omd omdVar2 = this.c;
            if (omdVar2.b) {
                long a2 = omdVar2.a.a();
                if (omdVar2.b) {
                    omdVar2.b = false;
                    long j2 = (a2 - omdVar2.d) + omdVar2.c;
                    omdVar2.c = j2;
                    return Long.valueOf(j2 / 1000000);
                }
                llb.g("This stopwatch is already stopped.");
            }
        }
        return null;
    }

    public final void b(gi0 gi0Var, int i, String str, boolean z) {
        try {
            sre s = lse.s();
            int i2 = gi0Var.a;
            s.b();
            lse.r((lse) s.b, i2);
            String str2 = gi0Var.c;
            s.b();
            lse.o((lse) s.b, str2);
            s.b();
            lse.q((lse) s.b, i);
            if (str != null) {
                s.b();
                lse.n((lse) s.b, str);
            }
            Long a = a(z);
            vh0 vh0Var = this.d;
            if (z) {
                c0f r = k0f.r();
                r.c(false);
                r.d();
                if (a != null) {
                    long longValue = a.longValue();
                    r.b();
                    k0f.p((k0f) r.b, longValue);
                }
                zpe u = lqe.u();
                u.c(s);
                u.b();
                lqe.t((lqe) u.b, 6);
                u.d(r);
                vh0Var.h((lqe) u.a());
                return;
            }
            vye p = gze.p();
            p.b();
            gze.n((gze) p.b, (lse) s.a());
            if (a != null) {
                long longValue2 = a.longValue();
                p.b();
                gze.o((gze) p.b, longValue2);
            }
            vh0Var.h.o((gze) p.a());
        } catch (Throwable th) {
            dqd.i("BillingClient", "Unable to log.", th);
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
                dqd.i("BillingClient", "Exception while calling onBillingSetupFinished.", th);
            }
        }
    }

    @Override
    public final void onBindingDied(ComponentName componentName) {
        dqd.h("BillingClient", "Billing service died.");
        try {
            vh0 vh0Var = this.d;
            boolean q = vh0.q(vh0Var);
            ylc ylcVar = vh0Var.h;
            if (q) {
                zpe u = lqe.u();
                u.b();
                lqe.t((lqe) u.b, 6);
                sre s = lse.s();
                s.b();
                lse.q((lse) s.b, 110);
                u.c(s);
                c0f r = k0f.r();
                r.c(false);
                r.d();
                u.d(r);
                ylcVar.i((lqe) u.a());
            } else {
                ylcVar.n(cte.n());
            }
        } catch (Throwable th) {
            dqd.i("BillingClient", "Unable to log.", th);
        }
        vh0 vh0Var2 = this.d;
        synchronized (vh0Var2.a) {
            if (vh0Var2.b != 3 && vh0Var2.b != 0) {
                vh0Var2.k(0);
                vh0Var2.m();
                try {
                    this.a.b();
                } catch (Throwable th2) {
                    dqd.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        mhd k8dVar;
        dqd.g("BillingClient", "Billing service connected.");
        vh0 vh0Var = this.d;
        synchronized (vh0Var.a) {
            if (vh0Var.b == 3) {
                return;
            }
            int i = lhd.b;
            if (iBinder == null) {
                k8dVar = 0;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
                if (queryLocalInterface instanceof mhd) {
                    k8dVar = (mhd) queryLocalInterface;
                } else {
                    k8dVar = new k8d(iBinder, "com.android.vending.billing.IInAppBillingService", (byte) 10);
                }
            }
            vh0Var.i = k8dVar;
            if (vh0.f(new ej7(this, (byte) 3), 30000L, new mqa(this, (byte) 28), vh0Var.r(), vh0Var.e()) == null) {
                gi0 u = vh0Var.u();
                vh0Var.j(25, u);
                c(u);
            }
        }
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        dqd.h("BillingClient", "Billing service disconnected.");
        try {
            vh0 vh0Var = this.d;
            boolean q = vh0.q(vh0Var);
            ylc ylcVar = vh0Var.h;
            if (q) {
                zpe u = lqe.u();
                u.b();
                lqe.t((lqe) u.b, 6);
                sre s = lse.s();
                s.b();
                lse.q((lse) s.b, 109);
                u.c(s);
                c0f r = k0f.r();
                r.c(false);
                r.d();
                u.d(r);
                ylcVar.i((lqe) u.a());
            } else {
                ylcVar.p(vze.n());
            }
        } catch (Throwable th) {
            dqd.i("BillingClient", "Unable to log.", th);
        }
        omd omdVar = this.c;
        omdVar.c = 0L;
        omdVar.b = false;
        omdVar.a();
        vh0 vh0Var2 = this.d;
        synchronized (vh0Var2.a) {
            if (vh0Var2.b != 3) {
                vh0Var2.k(0);
                try {
                    this.a.b();
                } catch (Throwable th2) {
                    dqd.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }
}
