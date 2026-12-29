package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
public final class uig implements ServiceConnection {
    public final vj0 a;
    public final gjg b;
    public final gjg c;
    public final uj0 d;

    public uig(uj0 uj0Var, vj0 vj0Var) {
        this.d = uj0Var;
        pgg pggVar = uj0Var.B;
        this.b = new gjg(pggVar);
        this.c = new gjg(pggVar);
        this.a = vj0Var;
    }

    public final Long a(boolean z) {
        if (z) {
            gjg gjgVar = this.b;
            if (gjgVar.b) {
                long a = gjgVar.a.a();
                if (gjgVar.b) {
                    gjgVar.b = false;
                    long j = (a - gjgVar.d) + gjgVar.c;
                    gjgVar.c = j;
                    return Long.valueOf(j / 1000000);
                }
                rfe.b("This stopwatch is already stopped.");
                return null;
            }
        } else {
            gjg gjgVar2 = this.c;
            if (gjgVar2.b) {
                long a2 = gjgVar2.a.a();
                if (gjgVar2.b) {
                    gjgVar2.b = false;
                    long j2 = (a2 - gjgVar2.d) + gjgVar2.c;
                    gjgVar2.c = j2;
                    return Long.valueOf(j2 / 1000000);
                }
                rfe.b("This stopwatch is already stopped.");
            }
        }
        return null;
    }

    public final void b(fk0 fk0Var, int i, String str, boolean z) {
        try {
            hoh s = aph.s();
            int i2 = fk0Var.a;
            s.b();
            aph.r((aph) s.b, i2);
            String str2 = fk0Var.c;
            s.b();
            aph.o((aph) s.b, str2);
            s.b();
            aph.q((aph) s.b, i);
            if (str != null) {
                s.b();
                aph.n((aph) s.b, str);
            }
            Long a = a(z);
            uj0 uj0Var = this.d;
            if (z) {
                qwh r = ywh.r();
                r.c(false);
                r.d();
                if (a != null) {
                    long longValue = a.longValue();
                    r.b();
                    ywh.p((ywh) r.b, longValue);
                }
                omh u = anh.u();
                u.c(s);
                u.b();
                anh.t((anh) u.b, 6);
                u.d(r);
                uj0Var.h((anh) u.a());
                return;
            }
            jvh p = uvh.p();
            p.b();
            uvh.n((uvh) p.b, (aph) s.a());
            if (a != null) {
                long longValue2 = a.longValue();
                p.b();
                uvh.o((uvh) p.b, longValue2);
            }
            uj0Var.h.r1((uvh) p.a());
        } catch (Throwable th) {
            xmg.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void c(fk0 fk0Var) {
        uj0 uj0Var = this.d;
        synchronized (uj0Var.a) {
            if (uj0Var.b == 3) {
                return;
            }
            try {
                this.a.a(fk0Var);
            } catch (Throwable th) {
                xmg.i("BillingClient", "Exception while calling onBillingSetupFinished.", th);
            }
        }
    }

    @Override
    public final void onBindingDied(ComponentName componentName) {
        xmg.h("BillingClient", "Billing service died.");
        try {
            uj0 uj0Var = this.d;
            boolean q = uj0.q(uj0Var);
            uk9 uk9Var = uj0Var.h;
            if (q) {
                omh u = anh.u();
                u.b();
                anh.t((anh) u.b, 6);
                hoh s = aph.s();
                s.b();
                aph.q((aph) s.b, 110);
                u.c(s);
                qwh r = ywh.r();
                r.c(false);
                r.d();
                u.d(r);
                uk9Var.X0((anh) u.a());
            } else {
                uk9Var.q1(qph.n());
            }
        } catch (Throwable th) {
            xmg.i("BillingClient", "Unable to log.", th);
        }
        uj0 uj0Var2 = this.d;
        synchronized (uj0Var2.a) {
            if (uj0Var2.b != 3 && uj0Var2.b != 0) {
                uj0Var2.k(0);
                uj0Var2.m();
                try {
                    this.a.b();
                } catch (Throwable th2) {
                    xmg.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        heg i5gVar;
        xmg.g("BillingClient", "Billing service connected.");
        uj0 uj0Var = this.d;
        synchronized (uj0Var.a) {
            if (uj0Var.b == 3) {
                return;
            }
            int i = geg.b;
            if (iBinder == null) {
                i5gVar = 0;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
                if (queryLocalInterface instanceof heg) {
                    i5gVar = (heg) queryLocalInterface;
                } else {
                    i5gVar = new i5g(iBinder, "com.android.vending.billing.IInAppBillingService", (byte) 10);
                }
            }
            uj0Var.i = i5gVar;
            if (uj0.f(new mo7(this, (byte) 3), 30000L, new o9g(this, (byte) 4), uj0Var.r(), uj0Var.e()) == null) {
                fk0 u = uj0Var.u();
                uj0Var.j(25, u);
                c(u);
            }
        }
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        xmg.h("BillingClient", "Billing service disconnected.");
        try {
            uj0 uj0Var = this.d;
            boolean q = uj0.q(uj0Var);
            uk9 uk9Var = uj0Var.h;
            if (q) {
                omh u = anh.u();
                u.b();
                anh.t((anh) u.b, 6);
                hoh s = aph.s();
                s.b();
                aph.q((aph) s.b, 109);
                u.c(s);
                qwh r = ywh.r();
                r.c(false);
                r.d();
                u.d(r);
                uk9Var.X0((anh) u.a());
            } else {
                uk9Var.u1(jwh.n());
            }
        } catch (Throwable th) {
            xmg.i("BillingClient", "Unable to log.", th);
        }
        gjg gjgVar = this.c;
        gjgVar.c = 0L;
        gjgVar.b = false;
        gjgVar.a();
        uj0 uj0Var2 = this.d;
        synchronized (uj0Var2.a) {
            if (uj0Var2.b != 3) {
                uj0Var2.k(0);
                try {
                    this.a.b();
                } catch (Throwable th2) {
                    xmg.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }
}
