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
public final class r1e extends ej0 {
    public final Context C;
    public volatile byte D;
    public volatile ftd E;
    public volatile vja F;
    public volatile ScheduledExecutorService G;

    public r1e(gpe gpeVar, Context context, nk nkVar) {
        super(gpeVar, context, nkVar);
        this.D = (byte) 0;
        this.C = context;
    }

    public static void G(r1e r1eVar, aw2 aw2Var, bw2 bw2Var) {
        super.a(aw2Var, bw2Var);
    }

    public static void H(r1e r1eVar, en4 en4Var, mh0 mh0Var) {
        super.c(en4Var, mh0Var);
    }

    public final d6e D(int i) {
        if (!I()) {
            d0e.h("BillingClientTesting", "Billing Override Service is not ready.");
            E(94, 28, w2e.a(-1, "Billing Override Service connection is disconnected."));
            return new s5e(0);
        }
        ?? obj = new Object();
        obj.b = this;
        obj.a = i;
        ?? obj2 = new Object();
        obj2.c = new Object();
        kxf kxfVar = new kxf(obj2);
        obj2.b = kxfVar;
        obj2.a = syd.class;
        try {
            obj.a(obj2);
            obj2.a = "billingOverrideService.getBillingOverride";
            return kxfVar;
        } catch (Exception e) {
            dpe dpeVar = new dpe(e);
            okf okfVar = aof.f;
            wvf wvfVar = kxfVar.b;
            if (okfVar.d(wvfVar, null, dpeVar)) {
                aof.d(wvfVar);
            }
            return kxfVar;
        }
    }

    public final void E(int i, int i2, pj0 pj0Var) {
        int i3 = e2e.a;
        h0f b = e2e.b(i, i2, pj0Var, null, f3f.BROADCAST_ACTION_UNSPECIFIED);
        Objects.requireNonNull(b, "ApiFailure should not be null");
        this.h.D(b);
    }

    public final void F(int i, dw2 dw2Var, Runnable runnable) {
        ScheduledExecutorService scheduledExecutorService;
        d6e D = D(i);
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
            uvd uvdVar = new uvd();
            uvdVar.b = obj;
            obj.r = scheduledExecutorService.schedule(uvdVar, 28500L, timeUnit);
            D.c(uvdVar, g4e.a);
            D = obj;
        }
        c88 c88Var = new c88(this, i, dw2Var, runnable);
        D.c(new y4e(D, c88Var, (byte) 0), e());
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
    public final void a(aw2 aw2Var, bw2 bw2Var) {
        F(4, new wr4(aw2Var, bw2Var), new uz1(this, aw2Var, bw2Var, false, (byte) 7));
    }

    @Override
    public final pj0 b(Activity activity, oj0 oj0Var) {
        int i = 0;
        try {
            i = ((Integer) D(2).get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e) {
            E(102, 28, w2e.p);
            d0e.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e);
        } catch (Exception e2) {
            if (e2 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            E(95, 28, w2e.p);
            d0e.i("BillingClientTesting", "An error occurred while retrieving billing override.", e2);
        }
        if (i > 0) {
            pj0 a = w2e.a(i, "Billing override value was set by a license tester.");
            E(93, 2, a);
            C(a);
            return a;
        }
        try {
            return super.b(activity, oj0Var);
        } catch (Exception e3) {
            pj0 pj0Var = w2e.f;
            E(103, 2, pj0Var);
            d0e.i("BillingClientTesting", "An internal error occurred.", e3);
            return pj0Var;
        }
    }

    @Override
    public final void c(en4 en4Var, mh0 mh0Var) {
        F(7, new wr4(mh0Var, (byte) 2), new uz1(this, en4Var, mh0Var, false, (byte) 6));
    }

    @Override
    public final void d(mj0 mj0Var) {
        synchronized (this) {
            if (I()) {
                d0e.g("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
                int i = e2e.a;
                h1f c = e2e.c(26, f3f.BROADCAST_ACTION_UNSPECIFIED);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                zob zobVar = this.h;
                zobVar.getClass();
                zobVar.L(c, (n4f) zobVar.b);
            } else {
                int i2 = 1;
                if (this.D == 1) {
                    d0e.h("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
                } else if (this.D == 3) {
                    d0e.h("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
                    E(38, 26, w2e.a(-1, "Billing Override Service connection is disconnected."));
                } else {
                    this.D = (byte) 1;
                    d0e.g("BillingClientTesting", "Starting Billing Override Service setup.");
                    this.F = new vja(this, (byte) 2);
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
                                    d0e.g("BillingClientTesting", "Billing Override Service was bonded successfully.");
                                } else {
                                    d0e.h("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                                }
                            } else {
                                d0e.h("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                            }
                            i2 = 39;
                        }
                    } else {
                        i2 = 41;
                    }
                    this.D = (byte) 0;
                    d0e.g("BillingClientTesting", "Billing Override Service unavailable on device.");
                    E(i2, 26, w2e.a(2, "Billing Override Service unavailable on device."));
                }
            }
        }
        l(mj0Var);
    }

    public r1e(gpe gpeVar, Context context, mj0 mj0Var, nk nkVar) {
        super(gpeVar, context, mj0Var, nkVar);
        this.D = (byte) 0;
        this.C = context;
    }
}
