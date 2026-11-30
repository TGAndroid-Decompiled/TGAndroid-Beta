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
public final class rrd extends vh0 {
    public final Context C;
    public volatile byte D;
    public volatile hjd E;
    public volatile mca F;
    public volatile ScheduledExecutorService G;

    public rrd(jfe jfeVar, Context context, tj tjVar) {
        super(jfeVar, context, tjVar);
        this.D = (byte) 0;
        this.C = context;
    }

    public static void G(rrd rrdVar, vt2 vt2Var, wt2 wt2Var) {
        super.a(vt2Var, wt2Var);
    }

    public static void H(rrd rrdVar, d39 d39Var, tg0 tg0Var) {
        super.c(d39Var, tg0Var);
    }

    public final ewd D(int i) {
        if (!I()) {
            dqd.h("BillingClientTesting", "Billing Override Service is not ready.");
            E(94, 28, wsd.a(-1, "Billing Override Service connection is disconnected."));
            return new tvd(0);
        }
        ?? obj = new Object();
        obj.b = this;
        obj.a = i;
        ?? obj2 = new Object();
        obj2.c = new Object();
        nnf nnfVar = new nnf(obj2);
        obj2.b = nnfVar;
        obj2.a = tod.class;
        try {
            obj.a(obj2);
            obj2.a = "billingOverrideService.getBillingOverride";
            return nnfVar;
        } catch (Exception e) {
            gfe gfeVar = new gfe(e);
            oaf oafVar = eef.f;
            zlf zlfVar = nnfVar.b;
            if (oafVar.d(zlfVar, null, gfeVar)) {
                eef.d(zlfVar);
            }
            return nnfVar;
        }
    }

    public final void E(int i, int i2, gi0 gi0Var) {
        int i3 = esd.a;
        lqe b = esd.b(i, i2, gi0Var, null, kte.BROADCAST_ACTION_UNSPECIFIED);
        Objects.requireNonNull(b, "ApiFailure should not be null");
        this.h.i(b);
    }

    public final void F(int i, yt2 yt2Var, Runnable runnable) {
        ScheduledExecutorService scheduledExecutorService;
        ewd D = D(i);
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
            mqa mqaVar = new mqa();
            mqaVar.b = obj;
            obj.r = scheduledExecutorService.schedule(mqaVar, 28500L, timeUnit);
            D.c(mqaVar, gud.a);
            D = obj;
        }
        y08 y08Var = new y08(this, i, yt2Var, runnable);
        D.c(new avd(D, y08Var, (byte) 0), e());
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
    public final void a(vt2 vt2Var, wt2 wt2Var) {
        F(4, new bp4(vt2Var, wt2Var), new xy1(this, vt2Var, wt2Var, false, (byte) 8));
    }

    @Override
    public final gi0 b(Activity activity, fi0 fi0Var) {
        int i = 0;
        try {
            i = ((Integer) D(2).get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e) {
            E(102, 28, wsd.p);
            dqd.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e);
        } catch (Exception e2) {
            if (e2 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            E(95, 28, wsd.p);
            dqd.i("BillingClientTesting", "An error occurred while retrieving billing override.", e2);
        }
        if (i > 0) {
            gi0 a = wsd.a(i, "Billing override value was set by a license tester.");
            E(93, 2, a);
            C(a);
            return a;
        }
        try {
            return super.b(activity, fi0Var);
        } catch (Exception e3) {
            gi0 gi0Var = wsd.f;
            E(103, 2, gi0Var);
            dqd.i("BillingClientTesting", "An internal error occurred.", e3);
            return gi0Var;
        }
    }

    @Override
    public final void c(d39 d39Var, tg0 tg0Var) {
        F(7, new bp4(tg0Var, (byte) 2), new xy1(this, d39Var, tg0Var, false, (byte) 7));
    }

    @Override
    public final void d(di0 di0Var) {
        synchronized (this) {
            if (I()) {
                dqd.g("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
                int i = esd.a;
                lre c = esd.c(26, kte.BROADCAST_ACTION_UNSPECIFIED);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                ylc ylcVar = this.h;
                ylcVar.getClass();
                ylcVar.s(c, (sue) ylcVar.b);
            } else {
                int i2 = 1;
                if (this.D == 1) {
                    dqd.h("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
                } else if (this.D == 3) {
                    dqd.h("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
                    E(38, 26, wsd.a(-1, "Billing Override Service connection is disconnected."));
                } else {
                    this.D = (byte) 1;
                    dqd.g("BillingClientTesting", "Starting Billing Override Service setup.");
                    this.F = new mca(this, (byte) 2);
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
                                    dqd.g("BillingClientTesting", "Billing Override Service was bonded successfully.");
                                } else {
                                    dqd.h("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                                }
                            } else {
                                dqd.h("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                            }
                            i2 = 39;
                        }
                    } else {
                        i2 = 41;
                    }
                    this.D = (byte) 0;
                    dqd.g("BillingClientTesting", "Billing Override Service unavailable on device.");
                    E(i2, 26, wsd.a(2, "Billing Override Service unavailable on device."));
                }
            }
        }
        l(di0Var);
    }

    public rrd(jfe jfeVar, Context context, di0 di0Var, tj tjVar) {
        super(jfeVar, context, di0Var, tjVar);
        this.D = (byte) 0;
        this.C = context;
    }
}
