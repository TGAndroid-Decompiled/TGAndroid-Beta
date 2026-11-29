package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
public class vi0 {
    public final Long A;
    public final oid B;
    public final String c;
    public final String d;
    public volatile fj0 f;
    public final Context g;
    public final nmb h;
    public volatile ggd i;
    public volatile wkd j;
    public boolean k;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public final dee x;
    public final boolean y;
    public ExecutorService z;
    public final Object a = new Object();
    public volatile byte b = 0;
    public final Handler e = new Handler(Looper.getMainLooper());
    public int l = 0;

    public vi0(dee deeVar, Context context, dj0 dj0Var, tk tkVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = cjd.a;
        this.c = "8.0.0";
        String v = v();
        this.d = v;
        this.g = context.getApplicationContext();
        ate x = lte.x();
        x.b();
        lte.v((lte) x.b);
        if (v != null) {
            x.b();
            lte.w((lte) x.b, v);
        }
        String packageName = this.g.getPackageName();
        x.b();
        lte.t((lte) x.b, packageName);
        x.b();
        lte.q((lte) x.b, nextLong);
        x.b();
        lte.u((lte) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        lte.n((lte) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            lte.o((lte) x.b, i2);
        } catch (Throwable th) {
            xod.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new nmb(this.g, (lte) x.a());
        if (dj0Var == null) {
            xod.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new fj0(this.g, dj0Var, this.h);
        this.x = deeVar;
        this.y = false;
        this.g.getPackageName();
    }

    public static Future f(Callable callable, long j, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future submit = executorService.submit(callable);
            handler.postDelayed(new ttd(submit, runnable, (byte) 14), (long) (j * 0.95d));
            return submit;
        } catch (Exception e) {
            xod.i("BillingClient", "Async task throws exception!", e);
            return null;
        }
    }

    public static void p(vi0 vi0Var, int i) {
        fj0 fj0Var;
        if (i == 0) {
            synchronized (vi0Var.a) {
                if (vi0Var.b == 3) {
                    return;
                }
                vi0Var.k(2);
                if (vi0Var.f != null) {
                    fj0Var = vi0Var.f;
                } else {
                    fj0Var = null;
                }
                if (fj0Var != null) {
                    boolean z = vi0Var.u;
                    IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
                    IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
                    intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
                    fj0Var.b = z;
                    Context context = (Context) fj0Var.a;
                    ((gjf) fj0Var.f).a(context, intentFilter2);
                    boolean z2 = fj0Var.b;
                    gjf gjfVar = (gjf) fj0Var.e;
                    if (z2) {
                        gjfVar.b(context, intentFilter);
                        return;
                    } else {
                        gjfVar.a(context, intentFilter);
                        return;
                    }
                }
                return;
            }
        }
        vi0Var.k(0);
    }

    public static boolean q(vi0 vi0Var) {
        boolean z;
        synchronized (vi0Var.a) {
            z = true;
            if (vi0Var.b != 1) {
                z = false;
            }
        }
        return z;
    }

    public static String v() {
        try {
            return (String) Class.forName("com.android.billingclient.ktx.BuildConfig").getField("VERSION_NAME").get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    public final void A(int i, gj0 gj0Var, long j, boolean z) {
        try {
            int i2 = yqd.a;
            this.h.w(yqd.b(i, 2, gj0Var, null, dse.BROADCAST_ACTION_UNSPECIFIED), this.l, j, z);
        } catch (Throwable th) {
            xod.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void B(int i, gj0 gj0Var, String str, long j, boolean z) {
        try {
            int i2 = yqd.a;
            this.h.w(yqd.b(i, 2, gj0Var, str, dse.BROADCAST_ACTION_UNSPECIFIED), this.l, j, z);
        } catch (Throwable th) {
            xod.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void C(gj0 gj0Var) {
        if (Thread.interrupted()) {
            return;
        }
        this.e.post(new zt4(this, gj0Var, (byte) 16));
    }

    public void a(ru2 ru2Var, su2 su2Var) {
        if (f(new qcd(this, su2Var, ru2Var, (byte) 1), 30000L, new zt4(this, su2Var, ru2Var), r(), e()) == null) {
            gj0 u = u();
            x(25, 4, u);
            su2Var.d(u);
        }
    }

    public defpackage.gj0 b(android.app.Activity r30, final defpackage.fj0 r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vi0.b(android.app.Activity, fj0):gj0");
    }

    public void c(e29 e29Var, zg0 zg0Var) {
        if (f(new qcd(this, zg0Var, e29Var, (byte) 2), 30000L, new ttd(this, zg0Var, (byte) 15), r(), e()) == null) {
            gj0 u = u();
            x(25, 7, u);
            smd smdVar = end.b;
            ((cj0) zg0Var.b).b(u, npd.e);
        }
    }

    public void d(dj0 dj0Var) {
        l(dj0Var);
    }

    public final synchronized ExecutorService e() {
        ExecutorService executorService;
        executorService = this.z;
        if (executorService == null) {
            executorService = Executors.newFixedThreadPool(xod.a, new qs7(this));
            this.z = executorService;
        }
        return executorService;
    }

    public final void g(su2 su2Var, String str, gj0 gj0Var, int i, String str2, Exception exc) {
        xod.i("BillingClient", str2, exc);
        z(i, 4, gj0Var, yqd.a(exc));
        su2Var.d(gj0Var);
    }

    public final void h(fpe fpeVar) {
        try {
            nmb nmbVar = this.h;
            int i = this.l;
            nmbVar.getClass();
            ate ateVar = (ate) ((lte) nmbVar.b).g();
            ateVar.b();
            lte.p((lte) ateVar.b, i);
            nmbVar.b = (lte) ateVar.a();
            nmbVar.r(fpeVar);
        } catch (Throwable th) {
            xod.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void i(fqe fqeVar) {
        try {
            nmb nmbVar = this.h;
            int i = this.l;
            nmbVar.getClass();
            ate ateVar = (ate) ((lte) nmbVar.b).g();
            ateVar.b();
            lte.p((lte) ateVar.b, i);
            lte lteVar = (lte) ateVar.a();
            nmbVar.b = lteVar;
            nmbVar.I(fqeVar, lteVar);
        } catch (Throwable th) {
            xod.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void j(int i, gj0 gj0Var) {
        try {
            int i2 = yqd.a;
            toe toeVar = (toe) yqd.b(i, 6, gj0Var, null, dse.BROADCAST_ACTION_UNSPECIFIED).g();
            vye r = dze.r();
            r.c(false);
            r.d();
            toeVar.d(r);
            h((fpe) toeVar.a());
        } catch (Throwable th) {
            xod.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void k(int i) {
        String str;
        String str2;
        synchronized (this.a) {
            if (this.b == 3) {
                return;
            }
            byte b = this.b;
            if (b != 0) {
                if (b != 1) {
                    if (b != 2) {
                        str = "CLOSED";
                    } else {
                        str = "CONNECTED";
                    }
                } else {
                    str = "CONNECTING";
                }
            } else {
                str = "DISCONNECTED";
            }
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        str2 = "CLOSED";
                    } else {
                        str2 = "CONNECTED";
                    }
                } else {
                    str2 = "CONNECTING";
                }
            } else {
                str2 = "DISCONNECTED";
            }
            xod.g("BillingClient", "Setting clientState from " + str + " to " + str2);
            this.b = i;
        }
    }

    public final void l(wi0 wi0Var) {
        int i;
        gj0 gj0Var;
        gj0 gj0Var2;
        synchronized (this.a) {
            if (o()) {
                gj0Var = t();
            } else {
                if (this.b == 1) {
                    xod.h("BillingClient", "Client is already in the process of connecting to billing service.");
                    gj0Var2 = qrd.c;
                    j(37, gj0Var2);
                } else if (this.b == 3) {
                    xod.h("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                    gj0Var2 = qrd.h;
                    j(38, gj0Var2);
                } else {
                    k(1);
                    m();
                    xod.g("BillingClient", "Starting in-app billing setup.");
                    this.j = new wkd(this, wi0Var);
                    ild ildVar = this.j.b;
                    ildVar.c = 0L;
                    ildVar.b = false;
                    ildVar.a();
                    Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
                    intent.setPackage("com.android.vending");
                    List<ResolveInfo> queryIntentServices = this.g.getPackageManager().queryIntentServices(intent, 0);
                    if (queryIntentServices != null && !queryIntentServices.isEmpty()) {
                        ServiceInfo serviceInfo = queryIntentServices.get(0).serviceInfo;
                        i = 40;
                        if (serviceInfo != null) {
                            String str = serviceInfo.packageName;
                            String str2 = serviceInfo.name;
                            if (Objects.equals(str, "com.android.vending") && str2 != null) {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                intent2.putExtra("playBillingLibraryVersion", this.c);
                                synchronized (this.a) {
                                    if (this.b == 2) {
                                        gj0Var = t();
                                    } else if (this.b != 1) {
                                        xod.h("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                        gj0Var2 = qrd.h;
                                        j(105, gj0Var2);
                                    } else {
                                        wkd wkdVar = this.j;
                                        if (this.g.bindService(intent2, wkdVar, 1)) {
                                            xod.g("BillingClient", "Service was bonded successfully.");
                                            gj0Var = null;
                                        } else {
                                            xod.h("BillingClient", "Connection to Billing service is blocked.");
                                            i = 39;
                                        }
                                    }
                                }
                            } else {
                                xod.h("BillingClient", "The device doesn't have valid Play Store.");
                            }
                        } else {
                            xod.h("BillingClient", "The device doesn't have valid Play Store.");
                        }
                    } else {
                        i = 41;
                    }
                    k(0);
                    xod.g("BillingClient", "Billing service unavailable on device.");
                    gj0 gj0Var3 = qrd.a;
                    j(i, gj0Var3);
                    gj0Var = gj0Var3;
                }
                gj0Var = gj0Var2;
            }
        }
        if (gj0Var != null) {
            wi0Var.a(gj0Var);
        }
    }

    public final void m() {
        synchronized (this.a) {
            if (this.j != null) {
                this.g.unbindService(this.j);
                this.i = null;
                this.j = null;
            }
        }
    }

    public final boolean n() {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        oid oidVar = this.B;
        if (oidVar != null) {
            long a = oidVar.a();
            long j = 30000;
            int i = 1;
            long j2 = 30000;
            while (i <= 3) {
                try {
                } catch (Exception e) {
                    if (e instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    xod.i("BillingClient", "Error during reconnection attempt: ", e);
                }
                if (Math.max(0L, j2) <= 0) {
                    xod.h("BillingClient", "No time remaining for reconnection attempt.");
                    return o();
                }
                xod.g("BillingClient", "Already connected or not opted into auto reconnection.");
                gj0 gj0Var = qrd.g;
                timeUnit.getClass();
                int i2 = gj0Var.a;
                if (i2 == 0) {
                    xod.g("BillingClient", "Reconnection succeeded with result: " + i2);
                    return o();
                }
                xod.h("BillingClient", "Reconnection failed with result: " + i2);
                j2 = j - (((oidVar.a() - a) + 0) / 1000000);
                long j3 = j;
                long pow = ((long) Math.pow(2.0d, i - 1)) * 1000;
                if (j2 < pow) {
                    xod.h("BillingClient", "Reconnection failed due to timeout limit reached.");
                    return o();
                }
                if (i < 3 && pow > 0) {
                    try {
                        Thread.sleep(pow);
                        j2 = j3 - (((oidVar.a() - a) + 0) / 1000000);
                    } catch (InterruptedException e2) {
                        Thread.currentThread().interrupt();
                        xod.i("BillingClient", "Error sleeping during reconnection attempt: ", e2);
                    }
                }
                i++;
                j = j3;
            }
            xod.h("BillingClient", "Max retries reached.");
            return o();
        }
        w3d.j("ticker");
        return false;
    }

    public final boolean o() {
        boolean z;
        synchronized (this.a) {
            z = false;
            if (this.b == 2 && this.i != null && this.j != null) {
                z = true;
            }
        }
        return z;
    }

    public final Handler r() {
        if (Looper.myLooper() == null) {
            return this.e;
        }
        return new Handler(Looper.myLooper());
    }

    public final kq s(gj0 gj0Var, int i, String str, Exception exc) {
        xod.i("BillingClient", str, exc);
        z(i, 7, gj0Var, yqd.a(exc));
        return new kq(gj0Var.a, gj0Var.c, new ArrayList(), new ArrayList());
    }

    public final gj0 t() {
        xod.g("BillingClient", "Service connection is valid. No need to re-initialize.");
        npe s = fqe.s();
        s.b();
        fqe.r((fqe) s.b, 6);
        vye r = dze.r();
        r.b();
        dze.q((dze) r.b);
        r.c(false);
        r.d();
        s.b();
        fqe.q((fqe) s.b, (dze) r.a());
        i((fqe) s.a());
        return qrd.g;
    }

    public final gj0 u() {
        int[] iArr = {0, 3};
        synchronized (this.a) {
            for (int i = 0; i < 2; i++) {
                if (this.b == iArr[i]) {
                    return qrd.h;
                }
            }
            return qrd.f;
        }
    }

    public final nmb w(gj0 gj0Var, int i, String str, Exception exc) {
        z(i, 9, gj0Var, yqd.a(exc));
        xod.i("BillingClient", str, exc);
        return new nmb(gj0Var, null, (byte) 16);
    }

    public final void x(int i, int i2, gj0 gj0Var) {
        try {
            int i3 = yqd.a;
            h(yqd.b(i, i2, gj0Var, null, dse.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            xod.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void y(int i, gj0 gj0Var, long j) {
        try {
            int i2 = yqd.a;
            this.h.s(yqd.b(i, 2, gj0Var, null, dse.BROADCAST_ACTION_UNSPECIFIED), this.l, j);
        } catch (Throwable th) {
            xod.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void z(int i, int i2, gj0 gj0Var, String str) {
        try {
            int i3 = yqd.a;
            h(yqd.b(i, i2, gj0Var, str, dse.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            xod.i("BillingClient", "Unable to log.", th);
        }
    }

    public vi0(dee deeVar, Context context, tk tkVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = cjd.a;
        this.c = "8.0.0";
        String v = v();
        this.d = v;
        this.g = context.getApplicationContext();
        ate x = lte.x();
        x.b();
        lte.v((lte) x.b);
        if (v != null) {
            x.b();
            lte.w((lte) x.b, v);
        }
        String packageName = this.g.getPackageName();
        x.b();
        lte.t((lte) x.b, packageName);
        x.b();
        lte.q((lte) x.b, nextLong);
        x.b();
        lte.u((lte) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        lte.n((lte) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            lte.o((lte) x.b, i2);
        } catch (Throwable th) {
            xod.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new nmb(this.g, (lte) x.a());
        xod.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f = new fj0(this.g, null, this.h);
        this.x = deeVar;
        this.g.getPackageName();
    }
}
