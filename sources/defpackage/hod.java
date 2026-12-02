package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
public final class hod implements ServiceConnection {
    public final ti0 a;
    public final tod b;
    public final tod c;
    public final int d;
    public final si0 e;

    public hod(si0 si0Var, ti0 ti0Var, int i) {
        this.e = si0Var;
        yld yldVar = si0Var.B;
        this.b = new tod(yldVar);
        this.c = new tod(yldVar);
        this.a = ti0Var;
        this.d = i;
    }

    public final Long a(boolean z) {
        if (z) {
            tod todVar = this.b;
            if (todVar.b) {
                long a = todVar.a.a();
                if (todVar.b) {
                    todVar.b = false;
                    long j = (a - todVar.d) + todVar.c;
                    todVar.c = j;
                    return Long.valueOf(j / 1000000);
                }
                knb.g("This stopwatch is already stopped.");
                return null;
            }
        } else {
            tod todVar2 = this.c;
            if (todVar2.b) {
                long a2 = todVar2.a.a();
                if (todVar2.b) {
                    todVar2.b = false;
                    long j2 = (a2 - todVar2.d) + todVar2.c;
                    todVar2.c = j2;
                    return Long.valueOf(j2 / 1000000);
                }
                knb.g("This stopwatch is already stopped.");
            }
        }
        return null;
    }

    public final void b(ej0 ej0Var, int i, String str, boolean z) {
        boolean z2;
        try {
            ute s = nue.s();
            int i2 = ej0Var.a;
            s.b();
            nue.r((nue) s.b, i2);
            String str2 = ej0Var.c;
            s.b();
            nue.o((nue) s.b, str2);
            s.b();
            nue.q((nue) s.b, i);
            if (str != null) {
                s.b();
                nue.n((nue) s.b, str);
            }
            Long a = a(z);
            si0 si0Var = this.e;
            if (z) {
                d2f r = l2f.r();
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
                    l2f.p((l2f) r.b, longValue);
                }
                bse u = nse.u();
                u.c(s);
                u.b();
                nse.t((nse) u.b, 6);
                u.d(r);
                si0Var.h((nse) u.a());
                return;
            }
            w0f p = h1f.p();
            p.b();
            h1f.n((h1f) p.b, (nue) s.a());
            if (a != null) {
                long longValue2 = a.longValue();
                p.b();
                h1f.o((h1f) p.b, longValue2);
            }
            si0Var.h.F((h1f) p.a());
        } catch (Throwable th) {
            hsd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void c(ej0 ej0Var) {
        si0 si0Var = this.e;
        synchronized (si0Var.a) {
            if (si0Var.b == 3) {
                return;
            }
            try {
                this.a.a(ej0Var);
            } catch (Throwable th) {
                hsd.i("BillingClient", "Exception while calling onBillingSetupFinished.", th);
            }
        }
    }

    @Override
    public final void onBindingDied(ComponentName componentName) {
        boolean z;
        hsd.h("BillingClient", "Billing service died.");
        try {
            si0 si0Var = this.e;
            boolean q = si0.q(si0Var);
            qib qibVar = si0Var.h;
            if (q) {
                bse u = nse.u();
                u.b();
                nse.t((nse) u.b, 6);
                ute s = nue.s();
                s.b();
                nue.q((nue) s.b, 110);
                u.c(s);
                d2f r = l2f.r();
                int i = this.d;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                r.c(z);
                r.d(i);
                u.d(r);
                qibVar.y((nse) u.a());
            } else {
                qibVar.C(dve.n());
            }
        } catch (Throwable th) {
            hsd.i("BillingClient", "Unable to log.", th);
        }
        si0 si0Var2 = this.e;
        synchronized (si0Var2.a) {
            if (si0Var2.b != 3 && si0Var2.b != 0) {
                si0Var2.k(0);
                si0Var2.m();
                try {
                    this.a.b();
                } catch (Throwable th2) {
                    hsd.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        pjd nadVar;
        hsd.g("BillingClient", "Billing service connected.");
        si0 si0Var = this.e;
        synchronized (si0Var.a) {
            if (si0Var.b == 3) {
                return;
            }
            int i = ojd.b;
            if (iBinder == null) {
                nadVar = 0;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
                if (queryLocalInterface instanceof pjd) {
                    nadVar = (pjd) queryLocalInterface;
                } else {
                    nadVar = new nad(iBinder, "com.android.vending.billing.IInAppBillingService", (byte) 10);
                }
            }
            si0Var.i = nadVar;
            if (si0.f(new yk7(this, (byte) 3), 30000L, new aod(this, (byte) 0), si0Var.r(), si0Var.e()) == null) {
                int i2 = this.d;
                ej0 u = si0Var.u();
                si0Var.j(25, i2, u);
                c(u);
            }
        }
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        boolean z;
        hsd.h("BillingClient", "Billing service disconnected.");
        try {
            si0 si0Var = this.e;
            boolean q = si0.q(si0Var);
            qib qibVar = si0Var.h;
            if (q) {
                bse u = nse.u();
                u.b();
                nse.t((nse) u.b, 6);
                ute s = nue.s();
                s.b();
                nue.q((nue) s.b, 109);
                u.c(s);
                d2f r = l2f.r();
                int i = this.d;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                r.c(z);
                r.d(i);
                u.d(r);
                qibVar.y((nse) u.a());
            } else {
                qibVar.H(w1f.n());
            }
        } catch (Throwable th) {
            hsd.i("BillingClient", "Unable to log.", th);
        }
        tod todVar = this.c;
        todVar.c = 0L;
        todVar.b = false;
        todVar.a();
        si0 si0Var2 = this.e;
        synchronized (si0Var2.a) {
            if (si0Var2.b != 3) {
                si0Var2.k(0);
                try {
                    this.a.b();
                } catch (Throwable th2) {
                    hsd.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }
}
