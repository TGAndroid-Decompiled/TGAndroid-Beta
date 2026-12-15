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
public final class hyd extends ej0 {
    public final Context C;
    public volatile byte D;
    public volatile xpd E;
    public volatile zha F;
    public volatile ScheduledExecutorService G;

    public hyd(yle yleVar, Context context, nk nkVar) {
        super(yleVar, context, nkVar);
        this.D = (byte) 0;
        this.C = context;
    }

    public static void H(hyd hydVar, cw2 cw2Var, dw2 dw2Var) {
        super.a(cw2Var, dw2Var);
    }

    public static void I(hyd hydVar, c09 c09Var, mh0 mh0Var) {
        super.c(c09Var, mh0Var);
    }

    public final u2e E(int i) {
        if (!J()) {
            swd.h("BillingClientTesting", "Billing Override Service is not ready.");
            F(94, 28, mzd.a(-1, "Billing Override Service connection is disconnected."));
            return new j2e(0);
        }
        ?? obj = new Object();
        obj.b = this;
        obj.a = i;
        ?? obj2 = new Object();
        obj2.c = new Object();
        cuf cufVar = new cuf(obj2);
        obj2.b = cufVar;
        obj2.a = obj.getClass();
        try {
            obj2.a = obj.a(obj2);
        } catch (Exception e) {
            ule uleVar = new ule(e);
            ihf ihfVar = skf.f;
            osf osfVar = cufVar.b;
            if (ihfVar.d(osfVar, null, uleVar)) {
                skf.d(osfVar);
            }
        }
        return cufVar;
    }

    public final void F(int i, int i2, qj0 qj0Var) {
        int i3 = uyd.a;
        zwe b = uyd.b(i, i2, qj0Var, null, xze.BROADCAST_ACTION_UNSPECIFIED);
        Objects.requireNonNull(b, "ApiFailure should not be null");
        this.h.B(b);
    }

    public final void G(int i, fw2 fw2Var, Runnable runnable) {
        ScheduledExecutorService scheduledExecutorService;
        u2e E = E(i);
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
            x3e x3eVar = new x3e();
            x3eVar.b = obj;
            obj.r = scheduledExecutorService.schedule(x3eVar, 28500L, timeUnit);
            E.c(x3eVar, w0e.a);
            E = obj;
        }
        l68 l68Var = new l68(this, i, fw2Var, runnable);
        E.c(new p1e(E, l68Var, (byte) 0), e());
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
        G(4, new wr4(cw2Var, dw2Var), new b02(this, cw2Var, dw2Var, false, (byte) 7));
    }

    @Override
    public final qj0 b(Activity activity, pj0 pj0Var) {
        int i = 0;
        try {
            i = ((Integer) E(2).get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e) {
            F(102, 28, mzd.p);
            swd.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e);
        } catch (Exception e2) {
            if (e2 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            F(95, 28, mzd.p);
            swd.i("BillingClientTesting", "An error occurred while retrieving billing override.", e2);
        }
        if (i > 0) {
            qj0 a = mzd.a(i, "Billing override value was set by a license tester.");
            F(93, 2, a);
            D(a);
            return a;
        }
        try {
            return super.b(activity, pj0Var);
        } catch (Exception e3) {
            qj0 qj0Var = mzd.f;
            F(103, 2, qj0Var);
            swd.i("BillingClientTesting", "An internal error occurred.", e3);
            return qj0Var;
        }
    }

    @Override
    public final void c(c09 c09Var, mh0 mh0Var) {
        G(7, new wr4(mh0Var, (byte) 2), new b02(this, c09Var, mh0Var, false, (byte) 6));
    }

    @Override
    public final void d(mj0 mj0Var) {
        synchronized (this) {
            if (J()) {
                swd.g("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
                int i = uyd.a;
                zxe c = uyd.c(26, xze.BROADCAST_ACTION_UNSPECIFIED);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                ugc ugcVar = this.h;
                ugcVar.getClass();
                ugcVar.K(c, (f1f) ugcVar.b);
            } else {
                int i2 = 1;
                if (this.D == 1) {
                    swd.h("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
                } else if (this.D == 3) {
                    swd.h("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
                    F(38, 26, mzd.a(-1, "Billing Override Service connection is disconnected."));
                } else {
                    this.D = (byte) 1;
                    swd.g("BillingClientTesting", "Starting Billing Override Service setup.");
                    this.F = new zha(this, (byte) 2);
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
                                    swd.g("BillingClientTesting", "Billing Override Service was bonded successfully.");
                                } else {
                                    swd.h("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                                }
                            } else {
                                swd.h("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                            }
                            i2 = 39;
                        }
                    } else {
                        i2 = 41;
                    }
                    this.D = (byte) 0;
                    swd.g("BillingClientTesting", "Billing Override Service unavailable on device.");
                    F(i2, 26, mzd.a(2, "Billing Override Service unavailable on device."));
                }
            }
        }
        l(mj0Var, 0);
    }

    public hyd(yle yleVar, Context context, mj0 mj0Var, nk nkVar) {
        super(yleVar, context, mj0Var, nkVar);
        this.D = (byte) 0;
        this.C = context;
    }
}
