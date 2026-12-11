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
public final class bwd extends ej0 {
    public final Context C;
    public volatile byte D;
    public volatile rnd E;
    public volatile lga F;
    public volatile ScheduledExecutorService G;

    public bwd(rje rjeVar, Context context, mk mkVar) {
        super(rjeVar, context, mkVar);
        this.D = (byte) 0;
        this.C = context;
    }

    public static void H(bwd bwdVar, qv2 qv2Var, rv2 rv2Var) {
        super.a(qv2Var, rv2Var);
    }

    public static void I(bwd bwdVar, fu8 fu8Var, mh0 mh0Var) {
        super.c(fu8Var, mh0Var);
    }

    public final n0e E(int i) {
        if (!J()) {
            nud.h("BillingClientTesting", "Billing Override Service is not ready.");
            F(94, 28, gxd.a(-1, "Billing Override Service connection is disconnected."));
            return new c0e(0);
        }
        ?? obj = new Object();
        obj.b = this;
        obj.a = i;
        ?? obj2 = new Object();
        obj2.c = new Object();
        vrf vrfVar = new vrf(obj2);
        obj2.b = vrfVar;
        obj2.a = obj.getClass();
        try {
            obj2.a = obj.a(obj2);
        } catch (Exception e) {
            oje ojeVar = new oje(e);
            bff bffVar = mif.f;
            hqf hqfVar = vrfVar.b;
            if (bffVar.d(hqfVar, null, ojeVar)) {
                mif.d(hqfVar);
            }
        }
        return vrfVar;
    }

    public final void F(int i, int i2, qj0 qj0Var) {
        int i3 = owd.a;
        sue b = owd.b(i, i2, qj0Var, null, qxe.BROADCAST_ACTION_UNSPECIFIED);
        Objects.requireNonNull(b, "ApiFailure should not be null");
        this.h.B(b);
    }

    public final void G(int i, tv2 tv2Var, Runnable runnable) {
        ScheduledExecutorService scheduledExecutorService;
        n0e E = E(i);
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
            osa osaVar = new osa();
            osaVar.b = obj;
            obj.r = scheduledExecutorService.schedule(osaVar, 28500L, timeUnit);
            E.c(osaVar, qyd.a);
            E = obj;
        }
        e58 e58Var = new e58(this, i, tv2Var, runnable);
        E.c(new jzd(E, e58Var, (byte) 0), e());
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
    public final void a(qv2 qv2Var, rv2 rv2Var) {
        G(4, new gr4(qv2Var, rv2Var), new b02(this, qv2Var, rv2Var, false, (byte) 7));
    }

    @Override
    public final qj0 b(Activity activity, pj0 pj0Var) {
        int i = 0;
        try {
            i = ((Integer) E(2).get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e) {
            F(102, 28, gxd.p);
            nud.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e);
        } catch (Exception e2) {
            if (e2 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            F(95, 28, gxd.p);
            nud.i("BillingClientTesting", "An error occurred while retrieving billing override.", e2);
        }
        if (i > 0) {
            qj0 a = gxd.a(i, "Billing override value was set by a license tester.");
            F(93, 2, a);
            D(a);
            return a;
        }
        try {
            return super.b(activity, pj0Var);
        } catch (Exception e3) {
            qj0 qj0Var = gxd.f;
            F(103, 2, qj0Var);
            nud.i("BillingClientTesting", "An internal error occurred.", e3);
            return qj0Var;
        }
    }

    @Override
    public final void c(fu8 fu8Var, mh0 mh0Var) {
        G(7, new gr4(mh0Var, (byte) 2), new b02(this, fu8Var, mh0Var, false, (byte) 6));
    }

    @Override
    public final void d(mj0 mj0Var) {
        synchronized (this) {
            if (J()) {
                nud.g("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
                int i = owd.a;
                sve c = owd.c(26, qxe.BROADCAST_ACTION_UNSPECIFIED);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                qec qecVar = this.h;
                qecVar.getClass();
                qecVar.K(c, (yye) qecVar.b);
            } else {
                int i2 = 1;
                if (this.D == 1) {
                    nud.h("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
                } else if (this.D == 3) {
                    nud.h("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
                    F(38, 26, gxd.a(-1, "Billing Override Service connection is disconnected."));
                } else {
                    this.D = (byte) 1;
                    nud.g("BillingClientTesting", "Starting Billing Override Service setup.");
                    this.F = new lga(this, (byte) 2);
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
                                    nud.g("BillingClientTesting", "Billing Override Service was bonded successfully.");
                                } else {
                                    nud.h("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                                }
                            } else {
                                nud.h("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                            }
                            i2 = 39;
                        }
                    } else {
                        i2 = 41;
                    }
                    this.D = (byte) 0;
                    nud.g("BillingClientTesting", "Billing Override Service unavailable on device.");
                    F(i2, 26, gxd.a(2, "Billing Override Service unavailable on device."));
                }
            }
        }
        l(mj0Var, 0);
    }

    public bwd(rje rjeVar, Context context, mj0 mj0Var, mk mkVar) {
        super(rjeVar, context, mj0Var, mkVar);
        this.D = (byte) 0;
        this.C = context;
    }
}
