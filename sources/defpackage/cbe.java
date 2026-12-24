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
public final class cbe extends qk0 {
    public final Context C;
    public volatile byte D;
    public volatile t2e E;
    public volatile nra F;
    public volatile ScheduledExecutorService G;

    public cbe(nu7 nu7Var, Context context, ol olVar) {
        super(nu7Var, context, olVar);
        this.D = (byte) 0;
        this.C = context;
    }

    public static void G(cbe cbeVar, ly2 ly2Var, my2 my2Var) {
        super.a(ly2Var, my2Var);
    }

    public static void H(cbe cbeVar, r39 r39Var, wg0 wg0Var) {
        super.c(r39Var, wg0Var);
    }

    public final qfe D(int i) {
        if (!I()) {
            o9e.h("BillingClientTesting", "Billing Override Service is not ready.");
            E(94, 28, hce.a(-1, "Billing Override Service connection is disconnected."));
            return new ffe(0);
        }
        ?? obj = new Object();
        obj.b = this;
        obj.a = i;
        ?? obj2 = new Object();
        obj2.c = new Object();
        u6g u6gVar = new u6g(obj2);
        obj2.b = u6gVar;
        obj2.a = e8e.class;
        try {
            obj.a(obj2);
            obj2.a = "billingOverrideService.getBillingOverride";
            return u6gVar;
        } catch (Exception e) {
            pye pyeVar = new pye(e);
            luf lufVar = mxf.f;
            g5g g5gVar = u6gVar.b;
            if (lufVar.d(g5gVar, null, pyeVar)) {
                mxf.d(g5gVar);
            }
            return u6gVar;
        }
    }

    public final void E(int i, int i2, bl0 bl0Var) {
        int i3 = pbe.a;
        t9f b = pbe.b(i, i2, bl0Var, null, rcf.BROADCAST_ACTION_UNSPECIFIED);
        Objects.requireNonNull(b, "ApiFailure should not be null");
        this.h.J(b);
    }

    public final void F(int i, oy2 oy2Var, Runnable runnable) {
        ScheduledExecutorService scheduledExecutorService;
        qfe D = D(i);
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
            f5e f5eVar = new f5e();
            f5eVar.b = obj;
            obj.r = scheduledExecutorService.schedule(f5eVar, 28500L, timeUnit);
            D.c(f5eVar, sde.a);
            D = obj;
        }
        oe8 oe8Var = new oe8(this, i, oy2Var, runnable);
        D.c(new mee(D, oe8Var, (byte) 0), e());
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
    public final void a(ly2 ly2Var, my2 my2Var) {
        F(4, new ww4(ly2Var, my2Var), new x12(this, ly2Var, my2Var, false, (byte) 7));
    }

    @Override
    public final bl0 b(Activity activity, al0 al0Var) {
        int i = 0;
        try {
            i = ((Integer) D(2).get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e) {
            E(102, 28, hce.p);
            o9e.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e);
        } catch (Exception e2) {
            if (e2 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            E(95, 28, hce.p);
            o9e.i("BillingClientTesting", "An error occurred while retrieving billing override.", e2);
        }
        if (i > 0) {
            bl0 a = hce.a(i, "Billing override value was set by a license tester.");
            E(93, 2, a);
            C(a);
            return a;
        }
        try {
            return super.b(activity, al0Var);
        } catch (Exception e3) {
            bl0 bl0Var = hce.f;
            E(103, 2, bl0Var);
            o9e.i("BillingClientTesting", "An internal error occurred.", e3);
            return bl0Var;
        }
    }

    @Override
    public final void c(r39 r39Var, wg0 wg0Var) {
        F(7, new ww4(wg0Var, (byte) 2), new x12(this, r39Var, wg0Var, false, (byte) 6));
    }

    @Override
    public final void d(yk0 yk0Var) {
        synchronized (this) {
            if (I()) {
                o9e.g("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
                int i = pbe.a;
                taf c = pbe.c(26, rcf.BROADCAST_ACTION_UNSPECIFIED);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                s8b s8bVar = this.h;
                s8bVar.getClass();
                s8bVar.R(c, (zdf) s8bVar.b);
            } else {
                int i2 = 1;
                if (this.D == 1) {
                    o9e.h("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
                } else if (this.D == 3) {
                    o9e.h("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
                    E(38, 26, hce.a(-1, "Billing Override Service connection is disconnected."));
                } else {
                    this.D = (byte) 1;
                    o9e.g("BillingClientTesting", "Starting Billing Override Service setup.");
                    this.F = new nra(this, (byte) 2);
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
                                    o9e.g("BillingClientTesting", "Billing Override Service was bonded successfully.");
                                } else {
                                    o9e.h("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                                }
                            } else {
                                o9e.h("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                            }
                            i2 = 39;
                        }
                    } else {
                        i2 = 41;
                    }
                    this.D = (byte) 0;
                    o9e.g("BillingClientTesting", "Billing Override Service unavailable on device.");
                    E(i2, 26, hce.a(2, "Billing Override Service unavailable on device."));
                }
            }
        }
        l(yk0Var);
    }

    public cbe(nu7 nu7Var, Context context, yk0 yk0Var, ol olVar) {
        super(nu7Var, context, yk0Var, olVar);
        this.D = (byte) 0;
        this.C = context;
    }
}
