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
public final class n8e extends qj0 {
    public final Context C;
    public volatile byte D;
    public volatile f0e E;
    public volatile wpa F;
    public volatile ScheduledExecutorService G;

    public n8e(bt7 bt7Var, Context context, ok okVar) {
        super(bt7Var, context, okVar);
        this.D = (byte) 0;
        this.C = context;
    }

    public static void G(n8e n8eVar, ix2 ix2Var, jx2 jx2Var) {
        super.a(ix2Var, jx2Var);
    }

    public static void H(n8e n8eVar, d99 d99Var, xh0 xh0Var) {
        super.c(d99Var, xh0Var);
    }

    public final zce D(int i) {
        if (!I()) {
            z6e.h("BillingClientTesting", "Billing Override Service is not ready.");
            E(94, 28, s9e.a(-1, "Billing Override Service connection is disconnected."));
            return new oce(0);
        }
        ?? obj = new Object();
        obj.b = this;
        obj.a = i;
        ?? obj2 = new Object();
        obj2.c = new Object();
        i4g i4gVar = new i4g(obj2);
        obj2.b = i4gVar;
        obj2.a = p5e.class;
        try {
            obj.a(obj2);
            obj2.a = "billingOverrideService.getBillingOverride";
            return i4gVar;
        } catch (Exception e) {
            bwe bweVar = new bwe(e);
            yrf yrfVar = zuf.f;
            u2g u2gVar = i4gVar.b;
            if (yrfVar.d(u2gVar, null, bweVar)) {
                zuf.d(u2gVar);
            }
            return i4gVar;
        }
    }

    public final void E(int i, int i2, bk0 bk0Var) {
        int i3 = a9e.a;
        g7f b = a9e.b(i, i2, bk0Var, null, eaf.BROADCAST_ACTION_UNSPECIFIED);
        Objects.requireNonNull(b, "ApiFailure should not be null");
        this.h.Q(b);
    }

    public final void F(int i, lx2 lx2Var, Runnable runnable) {
        ScheduledExecutorService scheduledExecutorService;
        zce D = D(i);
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
            cee ceeVar = new cee();
            ceeVar.b = obj;
            obj.r = scheduledExecutorService.schedule(ceeVar, 28500L, timeUnit);
            D.c(ceeVar, cbe.a);
            D = obj;
        }
        zc8 zc8Var = new zc8(this, i, lx2Var, runnable);
        D.c(new vbe(D, zc8Var, (byte) 0), e());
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
    public final void a(ix2 ix2Var, jx2 jx2Var) {
        F(4, new sv4(ix2Var, jx2Var), new z02(this, ix2Var, jx2Var, false, (byte) 7));
    }

    @Override
    public final bk0 b(Activity activity, ak0 ak0Var) {
        int i = 0;
        try {
            i = ((Integer) D(2).get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e) {
            E(102, 28, s9e.p);
            z6e.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e);
        } catch (Exception e2) {
            if (e2 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            E(95, 28, s9e.p);
            z6e.i("BillingClientTesting", "An error occurred while retrieving billing override.", e2);
        }
        if (i > 0) {
            bk0 a = s9e.a(i, "Billing override value was set by a license tester.");
            E(93, 2, a);
            C(a);
            return a;
        }
        try {
            return super.b(activity, ak0Var);
        } catch (Exception e3) {
            bk0 bk0Var = s9e.f;
            E(103, 2, bk0Var);
            z6e.i("BillingClientTesting", "An internal error occurred.", e3);
            return bk0Var;
        }
    }

    @Override
    public final void c(d99 d99Var, xh0 xh0Var) {
        F(7, new sv4(xh0Var, (byte) 2), new z02(this, d99Var, xh0Var, false, (byte) 6));
    }

    @Override
    public final void d(yj0 yj0Var) {
        synchronized (this) {
            if (I()) {
                z6e.g("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
                int i = a9e.a;
                g8f c = a9e.c(26, eaf.BROADCAST_ACTION_UNSPECIFIED);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                iga igaVar = this.h;
                igaVar.getClass();
                igaVar.Y(c, (mbf) igaVar.b);
            } else {
                int i2 = 1;
                if (this.D == 1) {
                    z6e.h("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
                } else if (this.D == 3) {
                    z6e.h("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
                    E(38, 26, s9e.a(-1, "Billing Override Service connection is disconnected."));
                } else {
                    this.D = (byte) 1;
                    z6e.g("BillingClientTesting", "Starting Billing Override Service setup.");
                    this.F = new wpa(this, (byte) 2);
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
                                    z6e.g("BillingClientTesting", "Billing Override Service was bonded successfully.");
                                } else {
                                    z6e.h("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                                }
                            } else {
                                z6e.h("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                            }
                            i2 = 39;
                        }
                    } else {
                        i2 = 41;
                    }
                    this.D = (byte) 0;
                    z6e.g("BillingClientTesting", "Billing Override Service unavailable on device.");
                    E(i2, 26, s9e.a(2, "Billing Override Service unavailable on device."));
                }
            }
        }
        l(yj0Var);
    }

    public n8e(bt7 bt7Var, Context context, yj0 yj0Var, ok okVar) {
        super(bt7Var, context, yj0Var, okVar);
        this.D = (byte) 0;
        this.C = context;
    }
}
