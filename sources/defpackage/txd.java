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
public final class txd extends ej0 {
    public final Context C;
    public volatile byte D;
    public volatile jpd E;
    public volatile tha F;
    public volatile ScheduledExecutorService G;

    public txd(kle kleVar, Context context, nk nkVar) {
        super(kleVar, context, nkVar);
        this.D = (byte) 0;
        this.C = context;
    }

    public static void H(txd txdVar, cw2 cw2Var, dw2 dw2Var) {
        super.a(cw2Var, dw2Var);
    }

    public static void I(txd txdVar, uz8 uz8Var, mh0 mh0Var) {
        super.c(uz8Var, mh0Var);
    }

    public final g2e E(int i) {
        if (!J()) {
            ewd.h("BillingClientTesting", "Billing Override Service is not ready.");
            F(94, 28, yyd.a(-1, "Billing Override Service connection is disconnected."));
            return new v1e(0);
        }
        ?? obj = new Object();
        obj.b = this;
        obj.a = i;
        ?? obj2 = new Object();
        obj2.c = new Object();
        otf otfVar = new otf(obj2);
        obj2.b = otfVar;
        obj2.a = obj.getClass();
        try {
            obj2.a = obj.a(obj2);
        } catch (Exception e) {
            gle gleVar = new gle(e);
            ugf ugfVar = ekf.f;
            asf asfVar = otfVar.b;
            if (ugfVar.d(asfVar, null, gleVar)) {
                ekf.d(asfVar);
            }
        }
        return otfVar;
    }

    public final void F(int i, int i2, qj0 qj0Var) {
        int i3 = gyd.a;
        lwe b = gyd.b(i, i2, qj0Var, null, jze.BROADCAST_ACTION_UNSPECIFIED);
        Objects.requireNonNull(b, "ApiFailure should not be null");
        this.h.z(b);
    }

    public final void G(int i, fw2 fw2Var, Runnable runnable) {
        ScheduledExecutorService scheduledExecutorService;
        g2e E = E(i);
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
            xta xtaVar = new xta();
            xtaVar.b = obj;
            obj.r = scheduledExecutorService.schedule(xtaVar, 28500L, timeUnit);
            E.c(xtaVar, i0e.a);
            E = obj;
        }
        f68 f68Var = new f68(this, i, fw2Var, runnable);
        E.c(new b1e(E, f68Var, (byte) 0), e());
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
        G(4, new tr4(cw2Var, dw2Var), new b02(this, cw2Var, dw2Var, false, (byte) 7));
    }

    @Override
    public final qj0 b(Activity activity, pj0 pj0Var) {
        int i = 0;
        try {
            i = ((Integer) E(2).get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e) {
            F(102, 28, yyd.p);
            ewd.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e);
        } catch (Exception e2) {
            if (e2 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            F(95, 28, yyd.p);
            ewd.i("BillingClientTesting", "An error occurred while retrieving billing override.", e2);
        }
        if (i > 0) {
            qj0 a = yyd.a(i, "Billing override value was set by a license tester.");
            F(93, 2, a);
            D(a);
            return a;
        }
        try {
            return super.b(activity, pj0Var);
        } catch (Exception e3) {
            qj0 qj0Var = yyd.f;
            F(103, 2, qj0Var);
            ewd.i("BillingClientTesting", "An internal error occurred.", e3);
            return qj0Var;
        }
    }

    @Override
    public final void c(uz8 uz8Var, mh0 mh0Var) {
        G(7, new tr4(mh0Var, (byte) 2), new b02(this, uz8Var, mh0Var, false, (byte) 6));
    }

    @Override
    public final void d(mj0 mj0Var) {
        synchronized (this) {
            if (J()) {
                ewd.g("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
                int i = gyd.a;
                lxe c = gyd.c(26, jze.BROADCAST_ACTION_UNSPECIFIED);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                bza bzaVar = this.h;
                bzaVar.getClass();
                bzaVar.S(c, (r0f) bzaVar.b);
            } else {
                int i2 = 1;
                if (this.D == 1) {
                    ewd.h("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
                } else if (this.D == 3) {
                    ewd.h("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
                    F(38, 26, yyd.a(-1, "Billing Override Service connection is disconnected."));
                } else {
                    this.D = (byte) 1;
                    ewd.g("BillingClientTesting", "Starting Billing Override Service setup.");
                    this.F = new tha(this, (byte) 2);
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
                                    ewd.g("BillingClientTesting", "Billing Override Service was bonded successfully.");
                                } else {
                                    ewd.h("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                                }
                            } else {
                                ewd.h("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                            }
                            i2 = 39;
                        }
                    } else {
                        i2 = 41;
                    }
                    this.D = (byte) 0;
                    ewd.g("BillingClientTesting", "Billing Override Service unavailable on device.");
                    F(i2, 26, yyd.a(2, "Billing Override Service unavailable on device."));
                }
            }
        }
        l(mj0Var, 0);
    }

    public txd(kle kleVar, Context context, mj0 mj0Var, nk nkVar) {
        super(kleVar, context, mj0Var, nkVar);
        this.D = (byte) 0;
        this.C = context;
    }
}
