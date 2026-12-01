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
public final class vsd extends fi0 {
    public final Context C;
    public volatile byte D;
    public volatile kkd E;
    public volatile qda F;
    public volatile ScheduledExecutorService G;

    public vsd(mge mgeVar, Context context, sj sjVar) {
        super(mgeVar, context, sjVar);
        this.D = (byte) 0;
        this.C = context;
    }

    public static void H(vsd vsdVar, pu2 pu2Var, qu2 qu2Var) {
        super.a(pu2Var, qu2Var);
    }

    public static void I(vsd vsdVar, qu8 qu8Var, ng0 ng0Var) {
        super.c(qu8Var, ng0Var);
    }

    public final hxd E(int i) {
        if (!J()) {
            grd.h("BillingClientTesting", "Billing Override Service is not ready.");
            F(94, 28, aud.a(-1, "Billing Override Service connection is disconnected."));
            return new wwd(0);
        }
        ?? obj = new Object();
        obj.b = this;
        obj.a = i;
        ?? obj2 = new Object();
        obj2.c = new Object();
        pof pofVar = new pof(obj2);
        obj2.b = pofVar;
        obj2.a = obj.getClass();
        try {
            obj2.a = obj.a(obj2);
        } catch (Exception e) {
            ige igeVar = new ige(e);
            rbf rbfVar = gff.f;
            bnf bnfVar = pofVar.b;
            if (rbfVar.d(bnfVar, null, igeVar)) {
                gff.d(bnfVar);
            }
        }
        return pofVar;
    }

    public final void F(int i, int i2, ri0 ri0Var) {
        int i3 = itd.a;
        nre b = itd.b(i, i2, ri0Var, null, mue.BROADCAST_ACTION_UNSPECIFIED);
        Objects.requireNonNull(b, "ApiFailure should not be null");
        this.h.p(b);
    }

    public final void G(int i, su2 su2Var, Runnable runnable) {
        ScheduledExecutorService scheduledExecutorService;
        hxd E = E(i);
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
            zmd zmdVar = new zmd();
            zmdVar.b = obj;
            obj.r = scheduledExecutorService.schedule(zmdVar, 28500L, timeUnit);
            E.c(zmdVar, kvd.a);
            E = obj;
        }
        c28 c28Var = new c28(this, i, su2Var, runnable);
        E.c(new dwd(E, c28Var, (byte) 0), e());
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
    public final void a(pu2 pu2Var, qu2 qu2Var) {
        G(4, new yp4(pu2Var, qu2Var), new jz1(this, pu2Var, qu2Var, false, (byte) 7));
    }

    @Override
    public final ri0 b(Activity activity, qi0 qi0Var) {
        int i = 0;
        try {
            i = ((Integer) E(2).get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e) {
            F(102, 28, aud.p);
            grd.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e);
        } catch (Exception e2) {
            if (e2 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            F(95, 28, aud.p);
            grd.i("BillingClientTesting", "An error occurred while retrieving billing override.", e2);
        }
        if (i > 0) {
            ri0 a = aud.a(i, "Billing override value was set by a license tester.");
            F(93, 2, a);
            D(a);
            return a;
        }
        try {
            return super.b(activity, qi0Var);
        } catch (Exception e3) {
            ri0 ri0Var = aud.f;
            F(103, 2, ri0Var);
            grd.i("BillingClientTesting", "An internal error occurred.", e3);
            return ri0Var;
        }
    }

    @Override
    public final void c(qu8 qu8Var, ng0 ng0Var) {
        G(7, new yp4(ng0Var, (byte) 2), new jz1(this, qu8Var, ng0Var, false, (byte) 6));
    }

    @Override
    public final void d(ni0 ni0Var) {
        synchronized (this) {
            if (J()) {
                grd.g("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
                int i = itd.a;
                nse c = itd.c(26, mue.BROADCAST_ACTION_UNSPECIFIED);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                pob pobVar = this.h;
                pobVar.getClass();
                pobVar.V(c, (uve) pobVar.b);
            } else {
                int i2 = 1;
                if (this.D == 1) {
                    grd.h("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
                } else if (this.D == 3) {
                    grd.h("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
                    F(38, 26, aud.a(-1, "Billing Override Service connection is disconnected."));
                } else {
                    this.D = (byte) 1;
                    grd.g("BillingClientTesting", "Starting Billing Override Service setup.");
                    this.F = new qda(this, (byte) 2);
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
                                    grd.g("BillingClientTesting", "Billing Override Service was bonded successfully.");
                                } else {
                                    grd.h("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                                }
                            } else {
                                grd.h("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                            }
                            i2 = 39;
                        }
                    } else {
                        i2 = 41;
                    }
                    this.D = (byte) 0;
                    grd.g("BillingClientTesting", "Billing Override Service unavailable on device.");
                    F(i2, 26, aud.a(2, "Billing Override Service unavailable on device."));
                }
            }
        }
        l(ni0Var, 0);
    }

    public vsd(mge mgeVar, Context context, ni0 ni0Var, sj sjVar) {
        super(mgeVar, context, ni0Var, sjVar);
        this.D = (byte) 0;
        this.C = context;
    }
}
