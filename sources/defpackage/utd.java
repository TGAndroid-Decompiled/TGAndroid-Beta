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
public final class utd extends si0 {
    public final Context C;
    public volatile byte D;
    public volatile kld E;
    public volatile fea F;
    public volatile ScheduledExecutorService G;

    public utd(khe kheVar, Context context, ak akVar) {
        super(kheVar, context, akVar);
        this.D = (byte) 0;
        this.C = context;
    }

    public static void H(utd utdVar, iv2 iv2Var, jv2 jv2Var) {
        super.a(iv2Var, jv2Var);
    }

    public static void I(utd utdVar, u59 u59Var, ah0 ah0Var) {
        super.c(u59Var, ah0Var);
    }

    public final hyd E(int i) {
        if (!J()) {
            gsd.h("BillingClientTesting", "Billing Override Service is not ready.");
            F(94, 28, zud.a(-1, "Billing Override Service connection is disconnected."));
            return new wxd(0);
        }
        ?? obj = new Object();
        obj.b = this;
        obj.a = i;
        ?? obj2 = new Object();
        obj2.c = new Object();
        ppf ppfVar = new ppf(obj2);
        obj2.b = ppfVar;
        obj2.a = obj.getClass();
        try {
            obj2.a = obj.a(obj2);
        } catch (Exception e) {
            hhe hheVar = new hhe(e);
            rcf rcfVar = ggf.f;
            bof bofVar = ppfVar.b;
            if (rcfVar.d(bofVar, null, hheVar)) {
                ggf.d(bofVar);
            }
        }
        return ppfVar;
    }

    public final void F(int i, int i2, ej0 ej0Var) {
        int i3 = hud.a;
        mse b = hud.b(i, i2, ej0Var, null, kve.BROADCAST_ACTION_UNSPECIFIED);
        Objects.requireNonNull(b, "ApiFailure should not be null");
        this.h.y(b);
    }

    public final void G(int i, lv2 lv2Var, Runnable runnable) {
        ScheduledExecutorService scheduledExecutorService;
        hyd E = E(i);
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
            znd zndVar = new znd();
            zndVar.b = obj;
            obj.r = scheduledExecutorService.schedule(zndVar, 28500L, timeUnit);
            E.c(zndVar, jwd.a);
            E = obj;
        }
        s28 s28Var = new s28(this, i, lv2Var, runnable);
        E.c(new cxd(E, s28Var, (byte) 0), e());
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
    public final void a(iv2 iv2Var, jv2 jv2Var) {
        G(4, new qq4(iv2Var, jv2Var), new wz1(this, iv2Var, jv2Var, false, (byte) 7));
    }

    @Override
    public final ej0 b(Activity activity, dj0 dj0Var) {
        int i = 0;
        try {
            i = ((Integer) E(2).get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e) {
            F(102, 28, zud.p);
            gsd.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e);
        } catch (Exception e2) {
            if (e2 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            F(95, 28, zud.p);
            gsd.i("BillingClientTesting", "An error occurred while retrieving billing override.", e2);
        }
        if (i > 0) {
            ej0 a = zud.a(i, "Billing override value was set by a license tester.");
            F(93, 2, a);
            D(a);
            return a;
        }
        try {
            return super.b(activity, dj0Var);
        } catch (Exception e3) {
            ej0 ej0Var = zud.f;
            F(103, 2, ej0Var);
            gsd.i("BillingClientTesting", "An internal error occurred.", e3);
            return ej0Var;
        }
    }

    @Override
    public final void c(u59 u59Var, ah0 ah0Var) {
        G(7, new qq4(ah0Var, (byte) 2), new wz1(this, u59Var, ah0Var, false, (byte) 6));
    }

    @Override
    public final void d(aj0 aj0Var) {
        synchronized (this) {
            if (J()) {
                gsd.g("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
                int i = hud.a;
                mte c = hud.c(26, kve.BROADCAST_ACTION_UNSPECIFIED);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                pib pibVar = this.h;
                pibVar.getClass();
                pibVar.J(c, (swe) pibVar.b);
            } else {
                int i2 = 1;
                if (this.D == 1) {
                    gsd.h("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
                } else if (this.D == 3) {
                    gsd.h("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
                    F(38, 26, zud.a(-1, "Billing Override Service connection is disconnected."));
                } else {
                    this.D = (byte) 1;
                    gsd.g("BillingClientTesting", "Starting Billing Override Service setup.");
                    this.F = new fea(this, (byte) 2);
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
                                    gsd.g("BillingClientTesting", "Billing Override Service was bonded successfully.");
                                } else {
                                    gsd.h("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                                }
                            } else {
                                gsd.h("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                            }
                            i2 = 39;
                        }
                    } else {
                        i2 = 41;
                    }
                    this.D = (byte) 0;
                    gsd.g("BillingClientTesting", "Billing Override Service unavailable on device.");
                    F(i2, 26, zud.a(2, "Billing Override Service unavailable on device."));
                }
            }
        }
        l(aj0Var, 0);
    }

    public utd(khe kheVar, Context context, aj0 aj0Var, ak akVar) {
        super(kheVar, context, aj0Var, akVar);
        this.D = (byte) 0;
        this.C = context;
    }
}
