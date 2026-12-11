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
public class ej0 extends v1e {
    public final Long A;
    public final eod B;
    public final String c;
    public final String d;
    public volatile pj0 f;
    public final Context g;
    public final qec h;
    public volatile vld i;
    public volatile mqd j;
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
    public final rje x;
    public final boolean y;
    public ExecutorService z;
    public final Object a = new Object();
    public volatile byte b = 0;
    public final Handler e = new Handler(Looper.getMainLooper());
    public int l = 0;

    public ej0(rje rjeVar, Context context, mj0 mj0Var, mk mkVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = sod.a;
        this.c = "8.0.0";
        String w = w();
        this.d = w;
        this.g = context.getApplicationContext();
        nye x = yye.x();
        x.b();
        yye.v((yye) x.b);
        if (w != null) {
            x.b();
            yye.w((yye) x.b, w);
        }
        String packageName = this.g.getPackageName();
        x.b();
        yye.t((yye) x.b, packageName);
        x.b();
        yye.q((yye) x.b, nextLong);
        x.b();
        yye.u((yye) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        yye.n((yye) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            yye.o((yye) x.b, i2);
        } catch (Throwable th) {
            nud.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new qec(this.g, (yye) x.a());
        if (mj0Var == null) {
            nud.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new pj0(this.g, mj0Var, this.h);
        this.x = rjeVar;
        this.y = false;
        this.g.getPackageName();
    }

    public static Future f(Callable callable, long j, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future submit = executorService.submit(callable);
            handler.postDelayed(new jzd(submit, runnable, (byte) 14), (long) (j * 0.95d));
            return submit;
        } catch (Exception e) {
            nud.i("BillingClient", "Async task throws exception!", e);
            return null;
        }
    }

    public static void p(ej0 ej0Var, int i) {
        pj0 pj0Var;
        if (i == 0) {
            synchronized (ej0Var.a) {
                if (ej0Var.b == 3) {
                    return;
                }
                ej0Var.k(2);
                if (ej0Var.f != null) {
                    pj0Var = ej0Var.f;
                } else {
                    pj0Var = null;
                }
                if (pj0Var != null) {
                    boolean z = ej0Var.u;
                    IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
                    IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
                    intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
                    pj0Var.b = z;
                    Context context = (Context) pj0Var.a;
                    ((uof) pj0Var.f).a(context, intentFilter2);
                    boolean z2 = pj0Var.b;
                    uof uofVar = (uof) pj0Var.e;
                    if (z2) {
                        uofVar.b(context, intentFilter);
                        return;
                    } else {
                        uofVar.a(context, intentFilter);
                        return;
                    }
                }
                return;
            }
        }
        ej0Var.k(0);
    }

    public static boolean q(ej0 ej0Var) {
        boolean z;
        synchronized (ej0Var.a) {
            z = true;
            if (ej0Var.b != 1) {
                z = false;
            }
        }
        return z;
    }

    public static String w() {
        try {
            return (String) Class.forName("com.android.billingclient.ktx.BuildConfig").getField("VERSION_NAME").get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    public final void A(int i, int i2, qj0 qj0Var, String str) {
        try {
            int i3 = owd.a;
            h(owd.b(i, i2, qj0Var, str, qxe.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            nud.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void B(int i, qj0 qj0Var, long j, boolean z) {
        try {
            int i2 = owd.a;
            this.h.E(owd.b(i, 2, qj0Var, null, qxe.BROADCAST_ACTION_UNSPECIFIED), this.l, j, z);
        } catch (Throwable th) {
            nud.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void C(int i, qj0 qj0Var, String str, long j, boolean z) {
        try {
            int i2 = owd.a;
            this.h.E(owd.b(i, 2, qj0Var, str, qxe.BROADCAST_ACTION_UNSPECIFIED), this.l, j, z);
        } catch (Throwable th) {
            nud.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void D(qj0 qj0Var) {
        if (Thread.interrupted()) {
            return;
        }
        this.e.post(new gw4(this, qj0Var, (byte) 16));
    }

    public void a(qv2 qv2Var, rv2 rv2Var) {
        if (f(new eid(this, rv2Var, qv2Var, (byte) 1), 30000L, new gw4(this, rv2Var, qv2Var), r(), e()) == null) {
            qj0 u = u();
            y(25, 4, u);
            rv2Var.e(u);
        }
    }

    public defpackage.qj0 b(android.app.Activity r31, final defpackage.pj0 r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ej0.b(android.app.Activity, pj0):qj0");
    }

    public void c(fu8 fu8Var, mh0 mh0Var) {
        if (f(new eid(this, mh0Var, fu8Var, (byte) 2), 30000L, new jzd(this, mh0Var, (byte) 15), r(), e()) == null) {
            qj0 u = u();
            y(25, 7, u);
            jsd jsdVar = vsd.b;
            ((lj0) mh0Var.b).b(u, dvd.e);
        }
    }

    public void d(mj0 mj0Var) {
        l(mj0Var, 0);
    }

    public final synchronized ExecutorService e() {
        ExecutorService executorService;
        executorService = this.z;
        if (executorService == null) {
            executorService = Executors.newFixedThreadPool(nud.a, new rx7(this));
            this.z = executorService;
        }
        return executorService;
    }

    public final void g(rv2 rv2Var, String str, qj0 qj0Var, int i, String str2, Exception exc) {
        nud.i("BillingClient", str2, exc);
        A(i, 4, qj0Var, owd.a(exc));
        rv2Var.e(qj0Var);
    }

    public final void h(sue sueVar) {
        try {
            qec qecVar = this.h;
            int i = this.l;
            qecVar.getClass();
            nye nyeVar = (nye) ((yye) qecVar.b).g();
            nyeVar.b();
            yye.p((yye) nyeVar.b, i);
            qecVar.b = (yye) nyeVar.a();
            qecVar.B(sueVar);
        } catch (Throwable th) {
            nud.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void i(sve sveVar) {
        try {
            qec qecVar = this.h;
            int i = this.l;
            qecVar.getClass();
            nye nyeVar = (nye) ((yye) qecVar.b).g();
            nyeVar.b();
            yye.p((yye) nyeVar.b, i);
            yye yyeVar = (yye) nyeVar.a();
            qecVar.b = yyeVar;
            qecVar.K(sveVar, yyeVar);
        } catch (Throwable th) {
            nud.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void j(int i, int i2, qj0 qj0Var) {
        boolean z;
        try {
            int i3 = owd.a;
            gue gueVar = (gue) owd.b(i, 6, qj0Var, null, qxe.BROADCAST_ACTION_UNSPECIFIED).g();
            i4f r = q4f.r();
            if (i2 > 0) {
                z = true;
            } else {
                z = false;
            }
            r.c(z);
            r.d(i2);
            gueVar.d(r);
            h((sue) gueVar.a());
        } catch (Throwable th) {
            nud.i("BillingClient", "Unable to log.", th);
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
            nud.g("BillingClient", "Setting clientState from " + str + " to " + str2);
            this.b = i;
        }
    }

    public final void l(fj0 fj0Var, int i) {
        int i2;
        qj0 qj0Var;
        boolean bindService;
        qj0 qj0Var2;
        synchronized (this.a) {
            if (o()) {
                qj0Var = t(i);
            } else {
                if (this.b == 1) {
                    nud.h("BillingClient", "Client is already in the process of connecting to billing service.");
                    qj0Var2 = gxd.c;
                    j(37, i, qj0Var2);
                } else if (this.b == 3) {
                    nud.h("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                    qj0Var2 = gxd.h;
                    j(38, i, qj0Var2);
                } else {
                    k(1);
                    if (i == 0) {
                        i = 0;
                    }
                    m();
                    nud.g("BillingClient", "Starting in-app billing setup.");
                    this.j = new mqd(this, fj0Var, i);
                    yqd yqdVar = this.j.b;
                    yqdVar.c = 0L;
                    yqdVar.b = false;
                    yqdVar.a();
                    Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
                    intent.setPackage("com.android.vending");
                    List<ResolveInfo> queryIntentServices = this.g.getPackageManager().queryIntentServices(intent, 0);
                    if (queryIntentServices != null && !queryIntentServices.isEmpty()) {
                        ServiceInfo serviceInfo = queryIntentServices.get(0).serviceInfo;
                        i2 = 40;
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
                                        qj0Var = t(i);
                                    } else if (this.b != 1) {
                                        nud.h("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                        qj0Var2 = gxd.h;
                                        j(105, i, qj0Var2);
                                    } else {
                                        mqd mqdVar = this.j;
                                        if (i > 0 && Build.VERSION.SDK_INT >= 29) {
                                            bindService = this.g.bindService(intent2, 1, e(), mqdVar);
                                        } else {
                                            bindService = this.g.bindService(intent2, mqdVar, 1);
                                        }
                                        if (bindService) {
                                            nud.g("BillingClient", "Service was bonded successfully.");
                                            qj0Var = null;
                                        } else {
                                            nud.h("BillingClient", "Connection to Billing service is blocked.");
                                            i2 = 39;
                                        }
                                    }
                                }
                            } else {
                                nud.h("BillingClient", "The device doesn't have valid Play Store.");
                            }
                        } else {
                            nud.h("BillingClient", "The device doesn't have valid Play Store.");
                        }
                    } else {
                        i2 = 41;
                    }
                    k(0);
                    nud.g("BillingClient", "Billing service unavailable on device.");
                    qj0 qj0Var3 = gxd.a;
                    j(i2, i, qj0Var3);
                    qj0Var = qj0Var3;
                }
                qj0Var = qj0Var2;
            }
        }
        if (qj0Var != null) {
            fj0Var.a(qj0Var);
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
        eod eodVar = this.B;
        if (eodVar != null) {
            long a = eodVar.a();
            long j = 30000;
            int i = 1;
            long j2 = 30000;
            while (i <= 3) {
                try {
                } catch (Exception e) {
                    if (e instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    nud.i("BillingClient", "Error during reconnection attempt: ", e);
                }
                if (Math.max(0L, j2) <= 0) {
                    nud.h("BillingClient", "No time remaining for reconnection attempt.");
                    return o();
                }
                timeUnit.getClass();
                int i2 = ((qj0) ((c0e) v(i)).a).a;
                if (i2 == 0) {
                    nud.g("BillingClient", "Reconnection succeeded with result: " + i2);
                    return o();
                }
                nud.h("BillingClient", "Reconnection failed with result: " + i2);
                j2 = j - (((eodVar.a() - a) + 0) / 1000000);
                long j3 = j;
                long pow = ((long) Math.pow(2.0d, i - 1)) * 1000;
                if (j2 < pow) {
                    nud.h("BillingClient", "Reconnection failed due to timeout limit reached.");
                    return o();
                }
                if (i < 3 && pow > 0) {
                    try {
                        Thread.sleep(pow);
                        j2 = j3 - (((eodVar.a() - a) + 0) / 1000000);
                    } catch (InterruptedException e2) {
                        Thread.currentThread().interrupt();
                        nud.i("BillingClient", "Error sleeping during reconnection attempt: ", e2);
                    }
                }
                i++;
                j = j3;
            }
            nud.h("BillingClient", "Max retries reached.");
            return o();
        }
        t8d.i("ticker");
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

    public final jq s(qj0 qj0Var, int i, String str, Exception exc) {
        nud.i("BillingClient", str, exc);
        A(i, 7, qj0Var, owd.a(exc));
        return new jq(qj0Var.a, qj0Var.c, new ArrayList(), new ArrayList());
    }

    public final qj0 t(int i) {
        boolean z;
        nud.g("BillingClient", "Service connection is valid. No need to re-initialize.");
        ave s = sve.s();
        s.b();
        sve.r((sve) s.b, 6);
        i4f r = q4f.r();
        r.b();
        q4f.q((q4f) r.b);
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        r.c(z);
        r.d(i);
        s.b();
        sve.q((sve) s.b, (q4f) r.a());
        i((sve) s.a());
        return gxd.g;
    }

    public final qj0 u() {
        int[] iArr = {0, 3};
        synchronized (this.a) {
            for (int i = 0; i < 2; i++) {
                if (this.b == iArr[i]) {
                    return gxd.h;
                }
            }
            return gxd.f;
        }
    }

    public final n0e v(int i) {
        nud.g("BillingClient", "Already connected or not opted into auto reconnection.");
        return new c0e(gxd.g);
    }

    public final qec x(qj0 qj0Var, int i, String str, Exception exc) {
        A(i, 9, qj0Var, owd.a(exc));
        nud.i("BillingClient", str, exc);
        return new qec(qj0Var, null, (byte) 16);
    }

    public final void y(int i, int i2, qj0 qj0Var) {
        try {
            int i3 = owd.a;
            h(owd.b(i, i2, qj0Var, null, qxe.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            nud.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void z(int i, qj0 qj0Var, long j) {
        try {
            int i2 = owd.a;
            this.h.C(owd.b(i, 2, qj0Var, null, qxe.BROADCAST_ACTION_UNSPECIFIED), this.l, j);
        } catch (Throwable th) {
            nud.i("BillingClient", "Unable to log.", th);
        }
    }

    public ej0(rje rjeVar, Context context, mk mkVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = sod.a;
        this.c = "8.0.0";
        String w = w();
        this.d = w;
        this.g = context.getApplicationContext();
        nye x = yye.x();
        x.b();
        yye.v((yye) x.b);
        if (w != null) {
            x.b();
            yye.w((yye) x.b, w);
        }
        String packageName = this.g.getPackageName();
        x.b();
        yye.t((yye) x.b, packageName);
        x.b();
        yye.q((yye) x.b, nextLong);
        x.b();
        yye.u((yye) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        yye.n((yye) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            yye.o((yye) x.b, i2);
        } catch (Throwable th) {
            nud.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new qec(this.g, (yye) x.a());
        nud.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f = new pj0(this.g, null, this.h);
        this.x = rjeVar;
        this.g.getPackageName();
    }
}
