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
public final class awg extends oj0 {
    public final Context C;
    public volatile byte D;
    public volatile rng E;
    public volatile pca F;
    public volatile ScheduledExecutorService G;

    public awg(wii wiiVar, Context context, bl blVar) {
        super(wiiVar, context, blVar);
        this.D = (byte) 0;
        this.C = context;
    }

    public static void G(awg awgVar, xt2 xt2Var, yt2 yt2Var) {
        super.a(xt2Var, yt2Var);
    }

    public static void H(awg awgVar, m59 m59Var, uf0 uf0Var) {
        super.c(m59Var, uf0Var);
    }

    public final l0h D(int i) {
        if (!I()) {
            mug.h("BillingClientTesting", "Billing Override Service is not ready.");
            E(94, 28, exg.a(-1, "Billing Override Service connection is disconnected."));
            return new b0h(0);
        }
        ?? obj = new Object();
        obj.b = this;
        obj.a = i;
        ?? obj2 = new Object();
        obj2.c = new Object();
        nri nriVar = new nri(obj2);
        obj2.b = nriVar;
        obj2.a = ctg.class;
        try {
            obj.a(obj2);
            obj2.a = "billingOverrideService.getBillingOverride";
            return nriVar;
        } catch (Exception e) {
            ljh ljhVar = new ljh(e);
            cji cjiVar = gii.f;
            zpi zpiVar = nriVar.b;
            if (cjiVar.d(zpiVar, null, ljhVar)) {
                gii.d(zpiVar);
            }
            return nriVar;
        }
    }

    public final void E(int i, int i2, zj0 zj0Var) {
        int i3 = nwg.a;
        ouh b = nwg.b(i, i2, zj0Var, null, mxh.BROADCAST_ACTION_UNSPECIFIED);
        Objects.requireNonNull(b, "ApiFailure should not be null");
        this.h.b(b);
    }

    public final void F(int i, au2 au2Var, Runnable runnable) {
        ScheduledExecutorService scheduledExecutorService;
        l0h D = D(i);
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
            cgg cggVar = new cgg();
            cggVar.b = obj;
            obj.r = scheduledExecutorService.schedule(cggVar, 28500L, timeUnit);
            D.c(cggVar, oyg.a);
            D = obj;
        }
        x38 x38Var = new x38(this, i, au2Var, runnable);
        D.c(new hzg(D, x38Var, (byte) 0), e());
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
    public final void a(xt2 xt2Var, yt2 yt2Var) {
        F(4, new eq4(xt2Var, yt2Var), new ty1(this, xt2Var, yt2Var, false, (byte) 7));
    }

    @Override
    public final zj0 b(Activity activity, yj0 yj0Var) {
        int i = 0;
        try {
            i = ((Integer) D(2).get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e) {
            E(102, 28, exg.p);
            mug.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e);
        } catch (Exception e2) {
            if (e2 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            E(95, 28, exg.p);
            mug.i("BillingClientTesting", "An error occurred while retrieving billing override.", e2);
        }
        if (i > 0) {
            zj0 a = exg.a(i, "Billing override value was set by a license tester.");
            E(93, 2, a);
            C(a);
            return a;
        }
        try {
            return super.b(activity, yj0Var);
        } catch (Exception e3) {
            zj0 zj0Var = exg.f;
            E(103, 2, zj0Var);
            mug.i("BillingClientTesting", "An internal error occurred.", e3);
            return zj0Var;
        }
    }

    @Override
    public final void c(m59 m59Var, uf0 uf0Var) {
        F(7, new eq4(uf0Var, (byte) 2), new ty1(this, m59Var, uf0Var, false, (byte) 6));
    }

    @Override
    public final void d(wj0 wj0Var) {
        synchronized (this) {
            if (I()) {
                mug.g("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
                int i = nwg.a;
                ovh c = nwg.c(26, mxh.BROADCAST_ACTION_UNSPECIFIED);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                rpg rpgVar = this.h;
                rpgVar.getClass();
                rpgVar.j(c, (uyh) rpgVar.b);
            } else {
                int i2 = 1;
                if (this.D == 1) {
                    mug.h("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
                } else if (this.D == 3) {
                    mug.h("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
                    E(38, 26, exg.a(-1, "Billing Override Service connection is disconnected."));
                } else {
                    this.D = (byte) 1;
                    mug.g("BillingClientTesting", "Starting Billing Override Service setup.");
                    this.F = new pca(this, (byte) 2);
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
                                    mug.g("BillingClientTesting", "Billing Override Service was bonded successfully.");
                                } else {
                                    mug.h("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                                }
                            } else {
                                mug.h("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                            }
                            i2 = 39;
                        }
                    } else {
                        i2 = 41;
                    }
                    this.D = (byte) 0;
                    mug.g("BillingClientTesting", "Billing Override Service unavailable on device.");
                    E(i2, 26, exg.a(2, "Billing Override Service unavailable on device."));
                }
            }
        }
        l(wj0Var);
    }

    public awg(wii wiiVar, Context context, wj0 wj0Var, bl blVar) {
        super(wiiVar, context, wj0Var, blVar);
        this.D = (byte) 0;
        this.C = context;
    }
}
