package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
public final class osd implements ServiceConnection {
    public final fj0 a;
    public final atd b;
    public final atd c;
    public final int d;
    public final ej0 e;

    public osd(ej0 ej0Var, fj0 fj0Var, int i) {
        this.e = ej0Var;
        gqd gqdVar = ej0Var.B;
        this.b = new atd(gqdVar);
        this.c = new atd(gqdVar);
        this.a = fj0Var;
        this.d = i;
    }

    public final Long a(boolean z) {
        if (z) {
            atd atdVar = this.b;
            if (atdVar.b) {
                long a = atdVar.a.a();
                if (atdVar.b) {
                    atdVar.b = false;
                    long j = (a - atdVar.d) + atdVar.c;
                    atdVar.c = j;
                    return Long.valueOf(j / 1000000);
                }
                prb.b("This stopwatch is already stopped.");
                return null;
            }
        } else {
            atd atdVar2 = this.c;
            if (atdVar2.b) {
                long a2 = atdVar2.a.a();
                if (atdVar2.b) {
                    atdVar2.b = false;
                    long j2 = (a2 - atdVar2.d) + atdVar2.c;
                    atdVar2.c = j2;
                    return Long.valueOf(j2 / 1000000);
                }
                prb.b("This stopwatch is already stopped.");
            }
        }
        return null;
    }

    public final void b(qj0 qj0Var, int i, String str, boolean z) {
        boolean z2;
        try {
            cye s = vye.s();
            int i2 = qj0Var.a;
            s.b();
            vye.r((vye) s.b, i2);
            String str2 = qj0Var.c;
            s.b();
            vye.o((vye) s.b, str2);
            s.b();
            vye.q((vye) s.b, i);
            if (str != null) {
                s.b();
                vye.n((vye) s.b, str);
            }
            Long a = a(z);
            ej0 ej0Var = this.e;
            if (z) {
                l6f r = t6f.r();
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
                    t6f.p((t6f) r.b, longValue);
                }
                jwe u = vwe.u();
                u.c(s);
                u.b();
                vwe.t((vwe) u.b, 6);
                u.d(r);
                ej0Var.h((vwe) u.a());
                return;
            }
            e5f p = p5f.p();
            p.b();
            p5f.n((p5f) p.b, (vye) s.a());
            if (a != null) {
                long longValue2 = a.longValue();
                p.b();
                p5f.o((p5f) p.b, longValue2);
            }
            ej0Var.h.H((p5f) p.a());
        } catch (Throwable th) {
            owd.i("BillingClient", "Unable to log.", th);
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
                owd.i("BillingClient", "Exception while calling onBillingSetupFinished.", th);
            }
        }
    }

    @Override
    public final void onBindingDied(ComponentName componentName) {
        boolean z;
        owd.h("BillingClient", "Billing service died.");
        try {
            ej0 ej0Var = this.e;
            boolean q = ej0.q(ej0Var);
            qgc qgcVar = ej0Var.h;
            if (q) {
                jwe u = vwe.u();
                u.b();
                vwe.t((vwe) u.b, 6);
                cye s = vye.s();
                s.b();
                vye.q((vye) s.b, 110);
                u.c(s);
                l6f r = t6f.r();
                int i = this.d;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                r.c(z);
                r.d(i);
                u.d(r);
                qgcVar.B((vwe) u.a());
            } else {
                qgcVar.G(lze.n());
            }
        } catch (Throwable th) {
            owd.i("BillingClient", "Unable to log.", th);
        }
        ej0 ej0Var2 = this.e;
        synchronized (ej0Var2.a) {
            if (ej0Var2.b != 3 && ej0Var2.b != 0) {
                ej0Var2.k(0);
                ej0Var2.m();
                try {
                    this.a.b();
                } catch (Throwable th2) {
                    owd.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        xnd uedVar;
        owd.g("BillingClient", "Billing service connected.");
        ej0 ej0Var = this.e;
        synchronized (ej0Var.a) {
            if (ej0Var.b == 3) {
                return;
            }
            int i = wnd.b;
            if (iBinder == null) {
                uedVar = 0;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
                if (queryLocalInterface instanceof xnd) {
                    uedVar = (xnd) queryLocalInterface;
                } else {
                    uedVar = new ued(iBinder, "com.android.vending.billing.IInAppBillingService", (byte) 10);
                }
            }
            ej0Var.i = uedVar;
            if (ej0.f(new in7(this, (byte) 3), 30000L, new aua(this, (byte) 29), ej0Var.r(), ej0Var.e()) == null) {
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
        owd.h("BillingClient", "Billing service disconnected.");
        try {
            ej0 ej0Var = this.e;
            boolean q = ej0.q(ej0Var);
            qgc qgcVar = ej0Var.h;
            if (q) {
                jwe u = vwe.u();
                u.b();
                vwe.t((vwe) u.b, 6);
                cye s = vye.s();
                s.b();
                vye.q((vye) s.b, 109);
                u.c(s);
                l6f r = t6f.r();
                int i = this.d;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                r.c(z);
                r.d(i);
                u.d(r);
                qgcVar.B((vwe) u.a());
            } else {
                qgcVar.I(e6f.n());
            }
        } catch (Throwable th) {
            owd.i("BillingClient", "Unable to log.", th);
        }
        atd atdVar = this.c;
        atdVar.c = 0L;
        atdVar.b = false;
        atdVar.a();
        ej0 ej0Var2 = this.e;
        synchronized (ej0Var2.a) {
            if (ej0Var2.b != 3) {
                ej0Var2.k(0);
                try {
                    this.a.b();
                } catch (Throwable th2) {
                    owd.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }
}
