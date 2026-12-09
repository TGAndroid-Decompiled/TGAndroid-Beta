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
public final class iwd extends dj0 {
    public final Context C;
    public volatile byte D;
    public volatile ynd E;
    public volatile tga F;
    public volatile ScheduledExecutorService G;

    public iwd(yje yjeVar, Context context, nk nkVar) {
        super(yjeVar, context, nkVar);
        this.D = (byte) 0;
        this.C = context;
    }

    public static void H(iwd iwdVar, sv2 sv2Var, tv2 tv2Var) {
        super.a(sv2Var, tv2Var);
    }

    public static void I(iwd iwdVar, n19 n19Var, lh0 lh0Var) {
        super.c(n19Var, lh0Var);
    }

    public final u0e E(int i) {
        if (!J()) {
            tud.h("BillingClientTesting", "Billing Override Service is not ready.");
            F(94, 28, nxd.a(-1, "Billing Override Service connection is disconnected."));
            return new j0e(0);
        }
        ?? obj = new Object();
        obj.b = this;
        obj.a = i;
        ?? obj2 = new Object();
        obj2.c = new Object();
        dsf dsfVar = new dsf(obj2);
        obj2.b = dsfVar;
        obj2.a = obj.getClass();
        try {
            obj2.a = obj.a(obj2);
        } catch (Exception e) {
            vje vjeVar = new vje(e);
            jff jffVar = uif.f;
            pqf pqfVar = dsfVar.b;
            if (jffVar.d(pqfVar, null, vjeVar)) {
                uif.d(pqfVar);
            }
        }
        return dsfVar;
    }

    public final void F(int i, int i2, pj0 pj0Var) {
        int i3 = vwd.a;
        ave b = vwd.b(i, i2, pj0Var, null, yxe.BROADCAST_ACTION_UNSPECIFIED);
        Objects.requireNonNull(b, "ApiFailure should not be null");
        this.h.z(b);
    }

    public final void G(int i, vv2 vv2Var, Runnable runnable) {
        ScheduledExecutorService scheduledExecutorService;
        u0e E = E(i);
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
            y1e y1eVar = new y1e();
            y1eVar.b = obj;
            obj.r = scheduledExecutorService.schedule(y1eVar, 28500L, timeUnit);
            E.c(y1eVar, xyd.a);
            E = obj;
        }
        p58 p58Var = new p58(this, i, vv2Var, runnable);
        E.c(new qzd(E, p58Var, (byte) 0), e());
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
    public final void a(sv2 sv2Var, tv2 tv2Var) {
        G(4, new ir4(sv2Var, tv2Var), new f02(this, sv2Var, tv2Var, false, (byte) 7));
    }

    @Override
    public final pj0 b(Activity activity, oj0 oj0Var) {
        int i = 0;
        try {
            i = ((Integer) E(2).get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e) {
            F(102, 28, nxd.p);
            tud.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e);
        } catch (Exception e2) {
            if (e2 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            F(95, 28, nxd.p);
            tud.i("BillingClientTesting", "An error occurred while retrieving billing override.", e2);
        }
        if (i > 0) {
            pj0 a = nxd.a(i, "Billing override value was set by a license tester.");
            F(93, 2, a);
            D(a);
            return a;
        }
        try {
            return super.b(activity, oj0Var);
        } catch (Exception e3) {
            pj0 pj0Var = nxd.f;
            F(103, 2, pj0Var);
            tud.i("BillingClientTesting", "An internal error occurred.", e3);
            return pj0Var;
        }
    }

    @Override
    public final void c(n19 n19Var, lh0 lh0Var) {
        G(7, new ir4(lh0Var, (byte) 2), new f02(this, n19Var, lh0Var, false, (byte) 6));
    }

    @Override
    public final void d(lj0 lj0Var) {
        synchronized (this) {
            if (J()) {
                tud.g("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
                int i = vwd.a;
                awe c = vwd.c(26, yxe.BROADCAST_ACTION_UNSPECIFIED);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                vec vecVar = this.h;
                vecVar.getClass();
                vecVar.I(c, (hze) vecVar.b);
            } else {
                int i2 = 1;
                if (this.D == 1) {
                    tud.h("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
                } else if (this.D == 3) {
                    tud.h("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
                    F(38, 26, nxd.a(-1, "Billing Override Service connection is disconnected."));
                } else {
                    this.D = (byte) 1;
                    tud.g("BillingClientTesting", "Starting Billing Override Service setup.");
                    this.F = new tga(this, (byte) 2);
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
                                    tud.g("BillingClientTesting", "Billing Override Service was bonded successfully.");
                                } else {
                                    tud.h("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                                }
                            } else {
                                tud.h("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                            }
                            i2 = 39;
                        }
                    } else {
                        i2 = 41;
                    }
                    this.D = (byte) 0;
                    tud.g("BillingClientTesting", "Billing Override Service unavailable on device.");
                    F(i2, 26, nxd.a(2, "Billing Override Service unavailable on device."));
                }
            }
        }
        l(lj0Var, 0);
    }

    public iwd(yje yjeVar, Context context, lj0 lj0Var, nk nkVar) {
        super(yjeVar, context, lj0Var, nkVar);
        this.D = (byte) 0;
        this.C = context;
    }
}
