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
public final class lqd extends vi0 {
    public final Context C;
    public volatile byte D;
    public volatile bid E;
    public volatile mba F;
    public volatile ScheduledExecutorService G;

    public lqd(dee deeVar, Context context, tk tkVar) {
        super(deeVar, context, tkVar);
        this.D = (byte) 0;
        this.C = context;
    }

    public static void G(lqd lqdVar, ru2 ru2Var, su2 su2Var) {
        super.a(ru2Var, su2Var);
    }

    public static void H(lqd lqdVar, e29 e29Var, zg0 zg0Var) {
        super.c(e29Var, zg0Var);
    }

    public final yud D(int i) {
        if (!I()) {
            xod.h("BillingClientTesting", "Billing Override Service is not ready.");
            E(94, 28, qrd.a(-1, "Billing Override Service connection is disconnected."));
            return new nud(0);
        }
        ?? obj = new Object();
        obj.b = this;
        obj.a = i;
        ?? obj2 = new Object();
        obj2.c = new Object();
        hmf hmfVar = new hmf(obj2);
        obj2.b = hmfVar;
        obj2.a = nnd.class;
        try {
            obj.a(obj2);
            obj2.a = "billingOverrideService.getBillingOverride";
            return hmfVar;
        } catch (Exception e) {
            aee aeeVar = new aee(e);
            h9f h9fVar = ycf.f;
            tkf tkfVar = hmfVar.b;
            if (h9fVar.d(tkfVar, null, aeeVar)) {
                ycf.d(tkfVar);
            }
            return hmfVar;
        }
    }

    public final void E(int i, int i2, gj0 gj0Var) {
        int i3 = yqd.a;
        fpe b = yqd.b(i, i2, gj0Var, null, dse.BROADCAST_ACTION_UNSPECIFIED);
        Objects.requireNonNull(b, "ApiFailure should not be null");
        this.h.r(b);
    }

    public final void F(int i, uu2 uu2Var, Runnable runnable) {
        ScheduledExecutorService scheduledExecutorService;
        yud D = D(i);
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
            mpa mpaVar = new mpa();
            mpaVar.b = obj;
            obj.r = scheduledExecutorService.schedule(mpaVar, 28500L, timeUnit);
            D.c(mpaVar, atd.a);
            D = obj;
        }
        d08 d08Var = new d08(this, i, uu2Var, runnable);
        D.c(new ttd(D, d08Var, (byte) 0), e());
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
    public final void a(ru2 ru2Var, su2 su2Var) {
        F(4, new bp4(ru2Var, su2Var), new uz1(this, ru2Var, su2Var, false, (byte) 8));
    }

    @Override
    public final gj0 b(Activity activity, fj0 fj0Var) {
        int i = 0;
        try {
            i = ((Integer) D(2).get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e) {
            E(102, 28, qrd.p);
            xod.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e);
        } catch (Exception e2) {
            if (e2 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            E(95, 28, qrd.p);
            xod.i("BillingClientTesting", "An error occurred while retrieving billing override.", e2);
        }
        if (i > 0) {
            gj0 a = qrd.a(i, "Billing override value was set by a license tester.");
            E(93, 2, a);
            C(a);
            return a;
        }
        try {
            return super.b(activity, fj0Var);
        } catch (Exception e3) {
            gj0 gj0Var = qrd.f;
            E(103, 2, gj0Var);
            xod.i("BillingClientTesting", "An internal error occurred.", e3);
            return gj0Var;
        }
    }

    @Override
    public final void c(e29 e29Var, zg0 zg0Var) {
        F(7, new bp4(zg0Var, (byte) 2), new uz1(this, e29Var, zg0Var, false, (byte) 7));
    }

    @Override
    public final void d(dj0 dj0Var) {
        synchronized (this) {
            if (I()) {
                xod.g("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
                int i = yqd.a;
                fqe c = yqd.c(26, dse.BROADCAST_ACTION_UNSPECIFIED);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                nmb nmbVar = this.h;
                nmbVar.getClass();
                nmbVar.I(c, (lte) nmbVar.b);
            } else {
                int i2 = 1;
                if (this.D == 1) {
                    xod.h("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
                } else if (this.D == 3) {
                    xod.h("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
                    E(38, 26, qrd.a(-1, "Billing Override Service connection is disconnected."));
                } else {
                    this.D = (byte) 1;
                    xod.g("BillingClientTesting", "Starting Billing Override Service setup.");
                    this.F = new mba(this, (byte) 2);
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
                                    xod.g("BillingClientTesting", "Billing Override Service was bonded successfully.");
                                } else {
                                    xod.h("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                                }
                            } else {
                                xod.h("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                            }
                            i2 = 39;
                        }
                    } else {
                        i2 = 41;
                    }
                    this.D = (byte) 0;
                    xod.g("BillingClientTesting", "Billing Override Service unavailable on device.");
                    E(i2, 26, qrd.a(2, "Billing Override Service unavailable on device."));
                }
            }
        }
        l(dj0Var);
    }

    public lqd(dee deeVar, Context context, dj0 dj0Var, tk tkVar) {
        super(deeVar, context, dj0Var, tkVar);
        this.D = (byte) 0;
        this.C = context;
    }
}
