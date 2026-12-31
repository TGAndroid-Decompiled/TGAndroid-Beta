package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
public final class kqg implements ServiceConnection {
    public final pj0 a;
    public final xqg b;
    public final xqg c;
    public final oj0 d;

    public kqg(oj0 oj0Var, pj0 pj0Var) {
        this.d = oj0Var;
        eog eogVar = oj0Var.B;
        this.b = new xqg(eogVar);
        this.c = new xqg(eogVar);
        this.a = pj0Var;
    }

    public final Long a(boolean z) {
        if (z) {
            xqg xqgVar = this.b;
            if (xqgVar.b) {
                long a = xqgVar.a.a();
                if (xqgVar.b) {
                    xqgVar.b = false;
                    long j = (a - xqgVar.d) + xqgVar.c;
                    xqgVar.c = j;
                    return Long.valueOf(j / 1000000);
                }
                une.b("This stopwatch is already stopped.");
                return null;
            }
        } else {
            xqg xqgVar2 = this.c;
            if (xqgVar2.b) {
                long a2 = xqgVar2.a.a();
                if (xqgVar2.b) {
                    xqgVar2.b = false;
                    long j2 = (a2 - xqgVar2.d) + xqgVar2.c;
                    xqgVar2.c = j2;
                    return Long.valueOf(j2 / 1000000);
                }
                une.b("This stopwatch is already stopped.");
            }
        }
        return null;
    }

    public final void b(zj0 zj0Var, int i, String str, boolean z) {
        try {
            vvh s = owh.s();
            int i2 = zj0Var.a;
            s.b();
            owh.r((owh) s.b, i2);
            String str2 = zj0Var.c;
            s.b();
            owh.o((owh) s.b, str2);
            s.b();
            owh.q((owh) s.b, i);
            if (str != null) {
                s.b();
                owh.n((owh) s.b, str);
            }
            Long a = a(z);
            oj0 oj0Var = this.d;
            if (z) {
                e4i r = m4i.r();
                r.c(false);
                r.d();
                if (a != null) {
                    long longValue = a.longValue();
                    r.b();
                    m4i.p((m4i) r.b, longValue);
                }
                cuh u = ouh.u();
                u.c(s);
                u.b();
                ouh.t((ouh) u.b, 6);
                u.d(r);
                oj0Var.h((ouh) u.a());
                return;
            }
            y2i p = j3i.p();
            p.b();
            j3i.n((j3i) p.b, (owh) s.a());
            if (a != null) {
                long longValue2 = a.longValue();
                p.b();
                j3i.o((j3i) p.b, longValue2);
            }
            oj0Var.h.g((j3i) p.a());
        } catch (Throwable th) {
            mug.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void c(zj0 zj0Var) {
        oj0 oj0Var = this.d;
        synchronized (oj0Var.a) {
            if (oj0Var.b == 3) {
                return;
            }
            try {
                this.a.a(zj0Var);
            } catch (Throwable th) {
                mug.i("BillingClient", "Exception while calling onBillingSetupFinished.", th);
            }
        }
    }

    @Override
    public final void onBindingDied(ComponentName componentName) {
        mug.h("BillingClient", "Billing service died.");
        try {
            oj0 oj0Var = this.d;
            boolean q = oj0.q(oj0Var);
            rpg rpgVar = oj0Var.h;
            if (q) {
                cuh u = ouh.u();
                u.b();
                ouh.t((ouh) u.b, 6);
                vvh s = owh.s();
                s.b();
                owh.q((owh) s.b, 110);
                u.c(s);
                e4i r = m4i.r();
                r.c(false);
                r.d();
                u.d(r);
                rpgVar.b((ouh) u.a());
            } else {
                rpgVar.f(exh.n());
            }
        } catch (Throwable th) {
            mug.i("BillingClient", "Unable to log.", th);
        }
        oj0 oj0Var2 = this.d;
        synchronized (oj0Var2.a) {
            if (oj0Var2.b != 3 && oj0Var2.b != 0) {
                oj0Var2.k(0);
                oj0Var2.m();
                try {
                    this.a.b();
                } catch (Throwable th2) {
                    mug.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        wlg ycgVar;
        mug.g("BillingClient", "Billing service connected.");
        oj0 oj0Var = this.d;
        synchronized (oj0Var.a) {
            if (oj0Var.b == 3) {
                return;
            }
            int i = vlg.b;
            if (iBinder == null) {
                ycgVar = 0;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
                if (queryLocalInterface instanceof wlg) {
                    ycgVar = (wlg) queryLocalInterface;
                } else {
                    ycgVar = new ycg(iBinder, "com.android.vending.billing.IInAppBillingService", (byte) 10);
                }
            }
            oj0Var.i = ycgVar;
            if (oj0.f(new gk7(this, (byte) 3), 30000L, new cgg(this, (byte) 6), oj0Var.r(), oj0Var.e()) == null) {
                zj0 u = oj0Var.u();
                oj0Var.j(25, u);
                c(u);
            }
        }
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        mug.h("BillingClient", "Billing service disconnected.");
        try {
            oj0 oj0Var = this.d;
            boolean q = oj0.q(oj0Var);
            rpg rpgVar = oj0Var.h;
            if (q) {
                cuh u = ouh.u();
                u.b();
                ouh.t((ouh) u.b, 6);
                vvh s = owh.s();
                s.b();
                owh.q((owh) s.b, 109);
                u.c(s);
                e4i r = m4i.r();
                r.c(false);
                r.d();
                u.d(r);
                rpgVar.b((ouh) u.a());
            } else {
                rpgVar.h(x3i.n());
            }
        } catch (Throwable th) {
            mug.i("BillingClient", "Unable to log.", th);
        }
        xqg xqgVar = this.c;
        xqgVar.c = 0L;
        xqgVar.b = false;
        xqgVar.a();
        oj0 oj0Var2 = this.d;
        synchronized (oj0Var2.a) {
            if (oj0Var2.b != 3) {
                oj0Var2.k(0);
                try {
                    this.a.b();
                } catch (Throwable th2) {
                    mug.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }
}
