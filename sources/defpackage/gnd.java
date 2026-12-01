package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
public final class gnd implements ServiceConnection {
    public final gi0 a;
    public final snd b;
    public final snd c;
    public final int d;
    public final fi0 e;

    public gnd(fi0 fi0Var, gi0 gi0Var, int i) {
        this.e = fi0Var;
        xkd xkdVar = fi0Var.B;
        this.b = new snd(xkdVar);
        this.c = new snd(xkdVar);
        this.a = gi0Var;
        this.d = i;
    }

    public final Long a(boolean z) {
        if (z) {
            snd sndVar = this.b;
            if (sndVar.b) {
                long a = sndVar.a.a();
                if (sndVar.b) {
                    sndVar.b = false;
                    long j = (a - sndVar.d) + sndVar.c;
                    sndVar.c = j;
                    return Long.valueOf(j / 1000000);
                }
                qmb.g("This stopwatch is already stopped.");
                return null;
            }
        } else {
            snd sndVar2 = this.c;
            if (sndVar2.b) {
                long a2 = sndVar2.a.a();
                if (sndVar2.b) {
                    sndVar2.b = false;
                    long j2 = (a2 - sndVar2.d) + sndVar2.c;
                    sndVar2.c = j2;
                    return Long.valueOf(j2 / 1000000);
                }
                qmb.g("This stopwatch is already stopped.");
            }
        }
        return null;
    }

    public final void b(ri0 ri0Var, int i, String str, boolean z) {
        boolean z2;
        try {
            use s = nte.s();
            int i2 = ri0Var.a;
            s.b();
            nte.r((nte) s.b, i2);
            String str2 = ri0Var.c;
            s.b();
            nte.o((nte) s.b, str2);
            s.b();
            nte.q((nte) s.b, i);
            if (str != null) {
                s.b();
                nte.n((nte) s.b, str);
            }
            Long a = a(z);
            fi0 fi0Var = this.e;
            if (z) {
                e1f r = m1f.r();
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
                    m1f.p((m1f) r.b, longValue);
                }
                bre u = nre.u();
                u.c(s);
                u.b();
                nre.t((nre) u.b, 6);
                u.d(r);
                fi0Var.h((nre) u.a());
                return;
            }
            xze p = i0f.p();
            p.b();
            i0f.n((i0f) p.b, (nte) s.a());
            if (a != null) {
                long longValue2 = a.longValue();
                p.b();
                i0f.o((i0f) p.b, longValue2);
            }
            fi0Var.h.C((i0f) p.a());
        } catch (Throwable th) {
            grd.i("BillingClient", "Unable to log.", th);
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
                grd.i("BillingClient", "Exception while calling onBillingSetupFinished.", th);
            }
        }
    }

    @Override
    public final void onBindingDied(ComponentName componentName) {
        boolean z;
        grd.h("BillingClient", "Billing service died.");
        try {
            fi0 fi0Var = this.e;
            boolean q = fi0.q(fi0Var);
            pob pobVar = fi0Var.h;
            if (q) {
                bre u = nre.u();
                u.b();
                nre.t((nre) u.b, 6);
                use s = nte.s();
                s.b();
                nte.q((nte) s.b, 110);
                u.c(s);
                e1f r = m1f.r();
                int i = this.d;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                r.c(z);
                r.d(i);
                u.d(r);
                pobVar.p((nre) u.a());
            } else {
                pobVar.y(eue.n());
            }
        } catch (Throwable th) {
            grd.i("BillingClient", "Unable to log.", th);
        }
        fi0 fi0Var2 = this.e;
        synchronized (fi0Var2.a) {
            if (fi0Var2.b != 3 && fi0Var2.b != 0) {
                fi0Var2.k(0);
                fi0Var2.m();
                try {
                    this.a.b();
                } catch (Throwable th2) {
                    grd.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        pid n9dVar;
        grd.g("BillingClient", "Billing service connected.");
        fi0 fi0Var = this.e;
        synchronized (fi0Var.a) {
            if (fi0Var.b == 3) {
                return;
            }
            int i = oid.b;
            if (iBinder == null) {
                n9dVar = 0;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
                if (queryLocalInterface instanceof pid) {
                    n9dVar = (pid) queryLocalInterface;
                } else {
                    n9dVar = new n9d(iBinder, "com.android.vending.billing.IInAppBillingService", (byte) 10);
                }
            }
            fi0Var.i = n9dVar;
            if (fi0.f(new fk7(this, (byte) 3), 30000L, new zmd(this, (byte) 0), fi0Var.r(), fi0Var.e()) == null) {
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
        grd.h("BillingClient", "Billing service disconnected.");
        try {
            fi0 fi0Var = this.e;
            boolean q = fi0.q(fi0Var);
            pob pobVar = fi0Var.h;
            if (q) {
                bre u = nre.u();
                u.b();
                nre.t((nre) u.b, 6);
                use s = nte.s();
                s.b();
                nte.q((nte) s.b, 109);
                u.c(s);
                e1f r = m1f.r();
                int i = this.d;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                r.c(z);
                r.d(i);
                u.d(r);
                pobVar.p((nre) u.a());
            } else {
                pobVar.I(x0f.n());
            }
        } catch (Throwable th) {
            grd.i("BillingClient", "Unable to log.", th);
        }
        snd sndVar = this.c;
        sndVar.c = 0L;
        sndVar.b = false;
        sndVar.a();
        fi0 fi0Var2 = this.e;
        synchronized (fi0Var2.a) {
            if (fi0Var2.b != 3) {
                fi0Var2.k(0);
                try {
                    this.a.b();
                } catch (Throwable th2) {
                    grd.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }
}
