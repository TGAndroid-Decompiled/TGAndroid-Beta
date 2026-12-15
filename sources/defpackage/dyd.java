package defpackage;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import j$.util.Objects;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
public final class dyd extends ej0 {
    public final Context C;
    public volatile byte D;
    public volatile tpd E;
    public volatile wha F;
    public volatile ScheduledExecutorService G;

    public dyd(ule uleVar, Context context, nk nkVar) {
        super(uleVar, context, nkVar);
        this.D = (byte) 0;
        this.C = context;
    }

    public static void H(dyd dydVar, cw2 cw2Var, dw2 dw2Var) {
        super.a(cw2Var, dw2Var);
    }

    public static void I(dyd dydVar, zz8 zz8Var, mh0 mh0Var) {
        super.c(zz8Var, mh0Var);
    }

    public final q2e E(int i) {
        if (!J()) {
            owd.h("BillingClientTesting", "Billing Override Service is not ready.");
            F(94, 28, izd.a(-1, "Billing Override Service connection is disconnected."));
            return new f2e(0);
        }
        ?? obj = new Object();
        obj.b = this;
        obj.a = i;
        ?? obj2 = new Object();
        obj2.c = new Object();
        ytf ytfVar = new ytf(obj2);
        obj2.b = ytfVar;
        obj2.a = obj.getClass();
        try {
            obj2.a = obj.a(obj2);
        } catch (Exception e) {
            qle qleVar = new qle(e);
            ehf ehfVar = okf.f;
            ksf ksfVar = ytfVar.b;
            if (ehfVar.d(ksfVar, null, qleVar)) {
                okf.d(ksfVar);
            }
        }
        return ytfVar;
    }

    public final void F(int i, int i2, qj0 qj0Var) {
        int i3 = qyd.a;
        vwe b = qyd.b(i, i2, qj0Var, null, tze.BROADCAST_ACTION_UNSPECIFIED);
        Objects.requireNonNull(b, "ApiFailure should not be null");
        this.h.B(b);
    }

    public final void G(int i, fw2 fw2Var, Runnable runnable) {
        ScheduledExecutorService scheduledExecutorService;
        q2e E = E(i);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        synchronized (this) {
            if (this.G == null) {
                this.G = Executors.newSingleThreadScheduledExecutor();
            }
            scheduledExecutorService = this.G;
        }
        if (!E.isDone()) {
            ?? obj = new Object();
            obj.n = E;
            t3e t3eVar = new t3e();
            t3eVar.b = obj;
            obj.r = scheduledExecutorService.schedule(t3eVar, 28500L, timeUnit);
            E.c(t3eVar, s0e.a);
            E = obj;
        }
        i68 i68Var = new i68(this, i, fw2Var, runnable);
        E.c(new l1e(E, i68Var, (byte) 0), e());
    }

    public final synchronized boolean J() {
        if (this.D == 2 && this.E != null) {
            if (this.F != null) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void a(cw2 cw2Var, dw2 dw2Var) {
        G(4, new vr4(cw2Var, dw2Var), new b02(this, cw2Var, dw2Var, false, (byte) 7));
    }

    @Override
    public final qj0 b(Activity activity, pj0 pj0Var) {
        int i = 0;
        try {
            i = ((Integer) E(2).get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e) {
            F(102, 28, izd.p);
            owd.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e);
        } catch (Exception e2) {
            if (e2 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            F(95, 28, izd.p);
            owd.i("BillingClientTesting", "An error occurred while retrieving billing override.", e2);
        }
        if (i > 0) {
            qj0 a = izd.a(i, "Billing override value was set by a license tester.");
            F(93, 2, a);
            D(a);
            return a;
        }
        try {
            return super.b(activity, pj0Var);
        } catch (Exception e3) {
            qj0 qj0Var = izd.f;
            F(103, 2, qj0Var);
            owd.i("BillingClientTesting", "An internal error occurred.", e3);
            return qj0Var;
        }
    }

    @Override
    public final void c(zz8 zz8Var, mh0 mh0Var) {
        G(7, new vr4(mh0Var, (byte) 2), new b02(this, zz8Var, mh0Var, false, (byte) 6));
    }

    @Override
    public final void d(mj0 mj0Var) {
        synchronized (this) {
            if (J()) {
                owd.g("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
                int i = qyd.a;
                vxe c = qyd.c(26, tze.BROADCAST_ACTION_UNSPECIFIED);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                qgc qgcVar = this.h;
                qgcVar.getClass();
                qgcVar.K(c, (b1f) qgcVar.b);
            } else {
                int i2 = 1;
                if (this.D == 1) {
                    owd.h("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
                } else if (this.D == 3) {
                    owd.h("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
                    F(38, 26, izd.a(-1, "Billing Override Service connection is disconnected."));
                } else {
                    this.D = (byte) 1;
                    owd.g("BillingClientTesting", "Starting Billing Override Service setup.");
                    this.F = new wha(this, (byte) 2);
                    Intent intent = new Intent("com.google.android.apps.play.billingtestcompanion.BillingOverrideService.BIND");
                    intent.setPackage("com.google.android.apps.play.billingtestcompanion");
                    Context context = this.C;
                    List<ResolveInfo> queryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
                    if (queryIntentServices != null && !queryIntentServices.isEmpty()) {
                        ServiceInfo serviceInfo = queryIntentServices.get(0).serviceInfo;
                        if (serviceInfo != null) {
                            String str = serviceInfo.packageName;
                            String str2 = serviceInfo.name;
                            if (Objects.equals(str, "com.google.android.apps.play.billingtestcompanion") && str2 != null) {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                if (context.bindService(intent2, this.F, 1)) {
                                    owd.g("BillingClientTesting", "Billing Override Service was bonded successfully.");
                                } else {
                                    owd.h("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                                }
                            } else {
                                owd.h("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                            }
                            i2 = 39;
                        }
                    } else {
                        i2 = 41;
                    }
                    this.D = (byte) 0;
                    owd.g("BillingClientTesting", "Billing Override Service unavailable on device.");
                    F(i2, 26, izd.a(2, "Billing Override Service unavailable on device."));
                }
            }
        }
        l(mj0Var, 0);
    }

    public dyd(ule uleVar, Context context, mj0 mj0Var, nk nkVar) {
        super(uleVar, context, mj0Var, nkVar);
        this.D = (byte) 0;
        this.C = context;
    }
}
