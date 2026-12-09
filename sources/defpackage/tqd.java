package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
public final class tqd implements ServiceConnection {
    public final ej0 a;
    public final frd b;
    public final frd c;
    public final int d;
    public final dj0 e;

    public tqd(dj0 dj0Var, ej0 ej0Var, int i) {
        this.e = dj0Var;
        lod lodVar = dj0Var.B;
        this.b = new frd(lodVar);
        this.c = new frd(lodVar);
        this.a = ej0Var;
        this.d = i;
    }

    public final Long a(boolean z) {
        if (z) {
            frd frdVar = this.b;
            if (frdVar.b) {
                long a = frdVar.a.a();
                if (frdVar.b) {
                    frdVar.b = false;
                    long j = (a - frdVar.d) + frdVar.c;
                    frdVar.c = j;
                    return Long.valueOf(j / 1000000);
                }
                bqb.d("This stopwatch is already stopped.");
                return null;
            }
        } else {
            frd frdVar2 = this.c;
            if (frdVar2.b) {
                long a2 = frdVar2.a.a();
                if (frdVar2.b) {
                    frdVar2.b = false;
                    long j2 = (a2 - frdVar2.d) + frdVar2.c;
                    frdVar2.c = j2;
                    return Long.valueOf(j2 / 1000000);
                }
                bqb.d("This stopwatch is already stopped.");
            }
        }
        return null;
    }

    public final void b(pj0 pj0Var, int i, String str, boolean z) {
        boolean z2;
        try {
            hwe s = axe.s();
            int i2 = pj0Var.a;
            s.b();
            axe.r((axe) s.b, i2);
            String str2 = pj0Var.c;
            s.b();
            axe.o((axe) s.b, str2);
            s.b();
            axe.q((axe) s.b, i);
            if (str != null) {
                s.b();
                axe.n((axe) s.b, str);
            }
            Long a = a(z);
            dj0 dj0Var = this.e;
            if (z) {
                r4f r = z4f.r();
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
                    z4f.p((z4f) r.b, longValue);
                }
                oue u = ave.u();
                u.c(s);
                u.b();
                ave.t((ave) u.b, 6);
                u.d(r);
                dj0Var.h((ave) u.a());
                return;
            }
            k3f p = v3f.p();
            p.b();
            v3f.n((v3f) p.b, (axe) s.a());
            if (a != null) {
                long longValue2 = a.longValue();
                p.b();
                v3f.o((v3f) p.b, longValue2);
            }
            dj0Var.h.F((v3f) p.a());
        } catch (Throwable th) {
            tud.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void c(pj0 pj0Var) {
        dj0 dj0Var = this.e;
        synchronized (dj0Var.a) {
            if (dj0Var.b == 3) {
                return;
            }
            try {
                this.a.a(pj0Var);
            } catch (Throwable th) {
                tud.i("BillingClient", "Exception while calling onBillingSetupFinished.", th);
            }
        }
    }

    @Override
    public final void onBindingDied(ComponentName componentName) {
        boolean z;
        tud.h("BillingClient", "Billing service died.");
        try {
            dj0 dj0Var = this.e;
            boolean q = dj0.q(dj0Var);
            vec vecVar = dj0Var.h;
            if (q) {
                oue u = ave.u();
                u.b();
                ave.t((ave) u.b, 6);
                hwe s = axe.s();
                s.b();
                axe.q((axe) s.b, 110);
                u.c(s);
                r4f r = z4f.r();
                int i = this.d;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                r.c(z);
                r.d(i);
                u.d(r);
                vecVar.z((ave) u.a());
            } else {
                vecVar.E(qxe.n());
            }
        } catch (Throwable th) {
            tud.i("BillingClient", "Unable to log.", th);
        }
        dj0 dj0Var2 = this.e;
        synchronized (dj0Var2.a) {
            if (dj0Var2.b != 3 && dj0Var2.b != 0) {
                dj0Var2.k(0);
                dj0Var2.m();
                try {
                    this.a.b();
                } catch (Throwable th2) {
                    tud.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        cmd addVar;
        tud.g("BillingClient", "Billing service connected.");
        dj0 dj0Var = this.e;
        synchronized (dj0Var.a) {
            if (dj0Var.b == 3) {
                return;
            }
            int i = bmd.b;
            if (iBinder == null) {
                addVar = 0;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
                if (queryLocalInterface instanceof cmd) {
                    addVar = (cmd) queryLocalInterface;
                } else {
                    addVar = new add(iBinder, "com.android.vending.billing.IInAppBillingService", (byte) 10);
                }
            }
            dj0Var.i = addVar;
            if (dj0.f(new vm7(this, (byte) 3), 30000L, new fsa(this, (byte) 29), dj0Var.r(), dj0Var.e()) == null) {
                int i2 = this.d;
                pj0 u = dj0Var.u();
                dj0Var.j(25, i2, u);
                c(u);
            }
        }
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        boolean z;
        tud.h("BillingClient", "Billing service disconnected.");
        try {
            dj0 dj0Var = this.e;
            boolean q = dj0.q(dj0Var);
            vec vecVar = dj0Var.h;
            if (q) {
                oue u = ave.u();
                u.b();
                ave.t((ave) u.b, 6);
                hwe s = axe.s();
                s.b();
                axe.q((axe) s.b, 109);
                u.c(s);
                r4f r = z4f.r();
                int i = this.d;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                r.c(z);
                r.d(i);
                u.d(r);
                vecVar.z((ave) u.a());
            } else {
                vecVar.G(k4f.n());
            }
        } catch (Throwable th) {
            tud.i("BillingClient", "Unable to log.", th);
        }
        frd frdVar = this.c;
        frdVar.c = 0L;
        frdVar.b = false;
        frdVar.a();
        dj0 dj0Var2 = this.e;
        synchronized (dj0Var2.a) {
            if (dj0Var2.b != 3) {
                dj0Var2.k(0);
                try {
                    this.a.b();
                } catch (Throwable th2) {
                    tud.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }
}
