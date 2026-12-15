package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
public final class qsd implements ServiceConnection {
    public final fj0 a;
    public final ctd b;
    public final ctd c;
    public final int d;
    public final ej0 e;

    public qsd(ej0 ej0Var, fj0 fj0Var, int i) {
        this.e = ej0Var;
        iqd iqdVar = ej0Var.B;
        this.b = new ctd(iqdVar);
        this.c = new ctd(iqdVar);
        this.a = fj0Var;
        this.d = i;
    }

    public final Long a(boolean z) {
        if (z) {
            ctd ctdVar = this.b;
            if (ctdVar.b) {
                long a = ctdVar.a.a();
                if (ctdVar.b) {
                    ctdVar.b = false;
                    long j = (a - ctdVar.d) + ctdVar.c;
                    ctdVar.c = j;
                    return Long.valueOf(j / 1000000);
                }
                trb.b("This stopwatch is already stopped.");
                return null;
            }
        } else {
            ctd ctdVar2 = this.c;
            if (ctdVar2.b) {
                long a2 = ctdVar2.a.a();
                if (ctdVar2.b) {
                    ctdVar2.b = false;
                    long j2 = (a2 - ctdVar2.d) + ctdVar2.c;
                    ctdVar2.c = j2;
                    return Long.valueOf(j2 / 1000000);
                }
                trb.b("This stopwatch is already stopped.");
            }
        }
        return null;
    }

    public final void b(qj0 qj0Var, int i, String str, boolean z) {
        boolean z2;
        try {
            eye s = xye.s();
            int i2 = qj0Var.a;
            s.b();
            xye.r((xye) s.b, i2);
            String str2 = qj0Var.c;
            s.b();
            xye.o((xye) s.b, str2);
            s.b();
            xye.q((xye) s.b, i);
            if (str != null) {
                s.b();
                xye.n((xye) s.b, str);
            }
            Long a = a(z);
            ej0 ej0Var = this.e;
            if (z) {
                n6f r = v6f.r();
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
                    v6f.p((v6f) r.b, longValue);
                }
                lwe u = xwe.u();
                u.c(s);
                u.b();
                xwe.t((xwe) u.b, 6);
                u.d(r);
                ej0Var.h((xwe) u.a());
                return;
            }
            g5f p = r5f.p();
            p.b();
            r5f.n((r5f) p.b, (xye) s.a());
            if (a != null) {
                long longValue2 = a.longValue();
                p.b();
                r5f.o((r5f) p.b, longValue2);
            }
            ej0Var.h.H((r5f) p.a());
        } catch (Throwable th) {
            qwd.i("BillingClient", "Unable to log.", th);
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
                qwd.i("BillingClient", "Exception while calling onBillingSetupFinished.", th);
            }
        }
    }

    @Override
    public final void onBindingDied(ComponentName componentName) {
        boolean z;
        qwd.h("BillingClient", "Billing service died.");
        try {
            ej0 ej0Var = this.e;
            boolean q = ej0.q(ej0Var);
            sgc sgcVar = ej0Var.h;
            if (q) {
                lwe u = xwe.u();
                u.b();
                xwe.t((xwe) u.b, 6);
                eye s = xye.s();
                s.b();
                xye.q((xye) s.b, 110);
                u.c(s);
                n6f r = v6f.r();
                int i = this.d;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                r.c(z);
                r.d(i);
                u.d(r);
                sgcVar.B((xwe) u.a());
            } else {
                sgcVar.G(nze.n());
            }
        } catch (Throwable th) {
            qwd.i("BillingClient", "Unable to log.", th);
        }
        ej0 ej0Var2 = this.e;
        synchronized (ej0Var2.a) {
            if (ej0Var2.b != 3 && ej0Var2.b != 0) {
                ej0Var2.k(0);
                ej0Var2.m();
                try {
                    this.a.b();
                } catch (Throwable th2) {
                    qwd.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        znd wedVar;
        qwd.g("BillingClient", "Billing service connected.");
        ej0 ej0Var = this.e;
        synchronized (ej0Var.a) {
            if (ej0Var.b == 3) {
                return;
            }
            int i = ynd.b;
            if (iBinder == null) {
                wedVar = 0;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
                if (queryLocalInterface instanceof znd) {
                    wedVar = (znd) queryLocalInterface;
                } else {
                    wedVar = new wed(iBinder, "com.android.vending.billing.IInAppBillingService", (byte) 10);
                }
            }
            ej0Var.i = wedVar;
            if (ej0.f(new jn7(this, (byte) 3), 30000L, new bua(this, (byte) 29), ej0Var.r(), ej0Var.e()) == null) {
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
        qwd.h("BillingClient", "Billing service disconnected.");
        try {
            ej0 ej0Var = this.e;
            boolean q = ej0.q(ej0Var);
            sgc sgcVar = ej0Var.h;
            if (q) {
                lwe u = xwe.u();
                u.b();
                xwe.t((xwe) u.b, 6);
                eye s = xye.s();
                s.b();
                xye.q((xye) s.b, 109);
                u.c(s);
                n6f r = v6f.r();
                int i = this.d;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                r.c(z);
                r.d(i);
                u.d(r);
                sgcVar.B((xwe) u.a());
            } else {
                sgcVar.I(g6f.n());
            }
        } catch (Throwable th) {
            qwd.i("BillingClient", "Unable to log.", th);
        }
        ctd ctdVar = this.c;
        ctdVar.c = 0L;
        ctdVar.b = false;
        ctdVar.a();
        ej0 ej0Var2 = this.e;
        synchronized (ej0Var2.a) {
            if (ej0Var2.b != 3) {
                ej0Var2.k(0);
                try {
                    this.a.b();
                } catch (Throwable th2) {
                    qwd.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }
}
