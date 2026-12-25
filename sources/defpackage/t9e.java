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
public final class t9e extends qk0 {
    public final Context C;
    public volatile byte D;
    public volatile k1e E;
    public volatile nqa F;
    public volatile ScheduledExecutorService G;

    public t9e(zt7 zt7Var, Context context, ol olVar) {
        super(zt7Var, context, olVar);
        this.D = (byte) 0;
        this.C = context;
    }

    public static void G(t9e t9eVar, jy2 jy2Var, ky2 ky2Var) {
        super.a(jy2Var, ky2Var);
    }

    public static void H(t9e t9eVar, r29 r29Var, wg0 wg0Var) {
        super.c(r29Var, wg0Var);
    }

    public final hee D(int i) {
        if (!I()) {
            f8e.h("BillingClientTesting", "Billing Override Service is not ready.");
            E(94, 28, zae.a(-1, "Billing Override Service connection is disconnected."));
            return new wde(0);
        }
        ?? obj = new Object();
        obj.b = this;
        obj.a = i;
        ?? obj2 = new Object();
        obj2.c = new Object();
        l5g l5gVar = new l5g(obj2);
        obj2.b = l5gVar;
        obj2.a = v6e.class;
        try {
            obj.a(obj2);
            obj2.a = "billingOverrideService.getBillingOverride";
            return l5gVar;
        } catch (Exception e) {
            gxe gxeVar = new gxe(e);
            dtf dtfVar = dwf.f;
            x3g x3gVar = l5gVar.b;
            if (dtfVar.d(x3gVar, null, gxeVar)) {
                dwf.d(x3gVar);
            }
            return l5gVar;
        }
    }

    public final void E(int i, int i2, bl0 bl0Var) {
        int i3 = hae.a;
        k8f b = hae.b(i, i2, bl0Var, null, ibf.BROADCAST_ACTION_UNSPECIFIED);
        Objects.requireNonNull(b, "ApiFailure should not be null");
        this.h.J(b);
    }

    public final void F(int i, my2 my2Var, Runnable runnable) {
        ScheduledExecutorService scheduledExecutorService;
        hee D = D(i);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        synchronized (this) {
            if (this.G == null) {
                this.G = Executors.newSingleThreadScheduledExecutor();
            }
            scheduledExecutorService = this.G;
        }
        if (!D.isDone()) {
            ?? obj = new Object();
            obj.n = D;
            w3e w3eVar = new w3e();
            w3eVar.b = obj;
            obj.r = scheduledExecutorService.schedule(w3eVar, 28500L, timeUnit);
            D.c(w3eVar, jce.a);
            D = obj;
        }
        od8 od8Var = new od8(this, i, my2Var, runnable);
        D.c(new dde(D, od8Var, (byte) 0), e());
    }

    public final synchronized boolean I() {
        if (this.D == 2 && this.E != null) {
            if (this.F != null) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void a(jy2 jy2Var, ky2 ky2Var) {
        F(4, new uw4(jy2Var, ky2Var), new v12(this, jy2Var, ky2Var, false, (byte) 7));
    }

    @Override
    public final bl0 b(Activity activity, al0 al0Var) {
        int i = 0;
        try {
            i = ((Integer) D(2).get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e) {
            E(102, 28, zae.p);
            f8e.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e);
        } catch (Exception e2) {
            if (e2 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            E(95, 28, zae.p);
            f8e.i("BillingClientTesting", "An error occurred while retrieving billing override.", e2);
        }
        if (i > 0) {
            bl0 a = zae.a(i, "Billing override value was set by a license tester.");
            E(93, 2, a);
            C(a);
            return a;
        }
        try {
            return super.b(activity, al0Var);
        } catch (Exception e3) {
            bl0 bl0Var = zae.f;
            E(103, 2, bl0Var);
            f8e.i("BillingClientTesting", "An internal error occurred.", e3);
            return bl0Var;
        }
    }

    @Override
    public final void c(r29 r29Var, wg0 wg0Var) {
        F(7, new uw4(wg0Var, (byte) 2), new v12(this, r29Var, wg0Var, false, (byte) 6));
    }

    @Override
    public final void d(yk0 yk0Var) {
        synchronized (this) {
            if (I()) {
                f8e.g("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
                int i = hae.a;
                k9f c = hae.c(26, ibf.BROADCAST_ACTION_UNSPECIFIED);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                t7b t7bVar = this.h;
                t7bVar.getClass();
                t7bVar.R(c, (qcf) t7bVar.b);
            } else {
                int i2 = 1;
                if (this.D == 1) {
                    f8e.h("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
                } else if (this.D == 3) {
                    f8e.h("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
                    E(38, 26, zae.a(-1, "Billing Override Service connection is disconnected."));
                } else {
                    this.D = (byte) 1;
                    f8e.g("BillingClientTesting", "Starting Billing Override Service setup.");
                    this.F = new nqa(this, (byte) 2);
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
                                    f8e.g("BillingClientTesting", "Billing Override Service was bonded successfully.");
                                } else {
                                    f8e.h("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                                }
                            } else {
                                f8e.h("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                            }
                            i2 = 39;
                        }
                    } else {
                        i2 = 41;
                    }
                    this.D = (byte) 0;
                    f8e.g("BillingClientTesting", "Billing Override Service unavailable on device.");
                    E(i2, 26, zae.a(2, "Billing Override Service unavailable on device."));
                }
            }
        }
        l(yk0Var);
    }

    public t9e(zt7 zt7Var, Context context, yk0 yk0Var, ol olVar) {
        super(zt7Var, context, yk0Var, olVar);
        this.D = (byte) 0;
        this.C = context;
    }
}
