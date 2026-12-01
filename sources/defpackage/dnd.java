package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
public final class dnd implements ServiceConnection {
    public final gi0 a;
    public final pnd b;
    public final pnd c;
    public final int d;
    public final fi0 e;

    public dnd(fi0 fi0Var, gi0 gi0Var, int i) {
        this.e = fi0Var;
        ukd ukdVar = fi0Var.B;
        this.b = new pnd(ukdVar);
        this.c = new pnd(ukdVar);
        this.a = gi0Var;
        this.d = i;
    }

    public final Long a(boolean z) {
        if (z) {
            pnd pndVar = this.b;
            if (pndVar.b) {
                long a = pndVar.a.a();
                if (pndVar.b) {
                    pndVar.b = false;
                    long j = (a - pndVar.d) + pndVar.c;
                    pndVar.c = j;
                    return Long.valueOf(j / 1000000);
                }
                nmb.g("This stopwatch is already stopped.");
                return null;
            }
        } else {
            pnd pndVar2 = this.c;
            if (pndVar2.b) {
                long a2 = pndVar2.a.a();
                if (pndVar2.b) {
                    pndVar2.b = false;
                    long j2 = (a2 - pndVar2.d) + pndVar2.c;
                    pndVar2.c = j2;
                    return Long.valueOf(j2 / 1000000);
                }
                nmb.g("This stopwatch is already stopped.");
            }
        }
        return null;
    }

    public final void b(ri0 ri0Var, int i, String str, boolean z) {
        boolean z2;
        try {
            rse s = kte.s();
            int i2 = ri0Var.a;
            s.b();
            kte.r((kte) s.b, i2);
            String str2 = ri0Var.c;
            s.b();
            kte.o((kte) s.b, str2);
            s.b();
            kte.q((kte) s.b, i);
            if (str != null) {
                s.b();
                kte.n((kte) s.b, str);
            }
            Long a = a(z);
            fi0 fi0Var = this.e;
            if (z) {
                b1f r = j1f.r();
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
                    j1f.p((j1f) r.b, longValue);
                }
                yqe u = kre.u();
                u.c(s);
                u.b();
                kre.t((kre) u.b, 6);
                u.d(r);
                fi0Var.h((kre) u.a());
                return;
            }
            uze p = f0f.p();
            p.b();
            f0f.n((f0f) p.b, (kte) s.a());
            if (a != null) {
                long longValue2 = a.longValue();
                p.b();
                f0f.o((f0f) p.b, longValue2);
            }
            fi0Var.h.C((f0f) p.a());
        } catch (Throwable th) {
            drd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void c(ri0 ri0Var) {
        fi0 fi0Var = this.e;
        synchronized (fi0Var.a) {
            if (fi0Var.b == 3) {
                return;
            }
            try {
                this.a.a(ri0Var);
            } catch (Throwable th) {
                drd.i("BillingClient", "Exception while calling onBillingSetupFinished.", th);
            }
        }
    }

    @Override
    public final void onBindingDied(ComponentName componentName) {
        boolean z;
        drd.h("BillingClient", "Billing service died.");
        try {
            fi0 fi0Var = this.e;
            boolean q = fi0.q(fi0Var);
            mob mobVar = fi0Var.h;
            if (q) {
                yqe u = kre.u();
                u.b();
                kre.t((kre) u.b, 6);
                rse s = kte.s();
                s.b();
                kte.q((kte) s.b, 110);
                u.c(s);
                b1f r = j1f.r();
                int i = this.d;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                r.c(z);
                r.d(i);
                u.d(r);
                mobVar.p((kre) u.a());
            } else {
                mobVar.y(bue.n());
            }
        } catch (Throwable th) {
            drd.i("BillingClient", "Unable to log.", th);
        }
        fi0 fi0Var2 = this.e;
        synchronized (fi0Var2.a) {
            if (fi0Var2.b != 3 && fi0Var2.b != 0) {
                fi0Var2.k(0);
                fi0Var2.m();
                try {
                    this.a.b();
                } catch (Throwable th2) {
                    drd.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        mid k9dVar;
        drd.g("BillingClient", "Billing service connected.");
        fi0 fi0Var = this.e;
        synchronized (fi0Var.a) {
            if (fi0Var.b == 3) {
                return;
            }
            int i = lid.b;
            if (iBinder == null) {
                k9dVar = 0;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
                if (queryLocalInterface instanceof mid) {
                    k9dVar = (mid) queryLocalInterface;
                } else {
                    k9dVar = new k9d(iBinder, "com.android.vending.billing.IInAppBillingService", (byte) 10);
                }
            }
            fi0Var.i = k9dVar;
            if (fi0.f(new ek7(this, (byte) 3), 30000L, new wmd(this, (byte) 0), fi0Var.r(), fi0Var.e()) == null) {
                int i2 = this.d;
                ri0 u = fi0Var.u();
                fi0Var.j(25, i2, u);
                c(u);
            }
        }
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        boolean z;
        drd.h("BillingClient", "Billing service disconnected.");
        try {
            fi0 fi0Var = this.e;
            boolean q = fi0.q(fi0Var);
            mob mobVar = fi0Var.h;
            if (q) {
                yqe u = kre.u();
                u.b();
                kre.t((kre) u.b, 6);
                rse s = kte.s();
                s.b();
                kte.q((kte) s.b, 109);
                u.c(s);
                b1f r = j1f.r();
                int i = this.d;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                r.c(z);
                r.d(i);
                u.d(r);
                mobVar.p((kre) u.a());
            } else {
                mobVar.I(u0f.n());
            }
        } catch (Throwable th) {
            drd.i("BillingClient", "Unable to log.", th);
        }
        pnd pndVar = this.c;
        pndVar.c = 0L;
        pndVar.b = false;
        pndVar.a();
        fi0 fi0Var2 = this.e;
        synchronized (fi0Var2.a) {
            if (fi0Var2.b != 3) {
                fi0Var2.k(0);
                try {
                    this.a.b();
                } catch (Throwable th2) {
                    drd.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }
}
