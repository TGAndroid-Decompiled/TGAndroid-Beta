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
public class si0 extends pzd {
    public final Long A;
    public final yld B;
    public final String c;
    public final String d;
    public volatile dj0 f;
    public final Context g;
    public final qib h;
    public volatile pjd i;
    public volatile hod j;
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
    public final lhe x;
    public final boolean y;
    public ExecutorService z;
    public final Object a = new Object();
    public volatile byte b = 0;
    public final Handler e = new Handler(Looper.getMainLooper());
    public int l = 0;

    public si0(lhe lheVar, Context context, aj0 aj0Var, ak akVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = mmd.a;
        this.c = "8.0.0";
        String w = w();
        this.d = w;
        this.g = context.getApplicationContext();
        iwe x = twe.x();
        x.b();
        twe.v((twe) x.b);
        if (w != null) {
            x.b();
            twe.w((twe) x.b, w);
        }
        String packageName = this.g.getPackageName();
        x.b();
        twe.t((twe) x.b, packageName);
        x.b();
        twe.q((twe) x.b, nextLong);
        x.b();
        twe.u((twe) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        twe.n((twe) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            twe.o((twe) x.b, i2);
        } catch (Throwable th) {
            hsd.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new qib(this.g, (twe) x.a());
        if (aj0Var == null) {
            hsd.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new dj0(this.g, aj0Var, this.h);
        this.x = lheVar;
        this.y = false;
        this.g.getPackageName();
    }

    public static Future f(Callable callable, long j, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future submit = executorService.submit(callable);
            handler.postDelayed(new dxd(submit, runnable, (byte) 14), (long) (j * 0.95d));
            return submit;
        } catch (Exception e) {
            hsd.i("BillingClient", "Async task throws exception!", e);
            return null;
        }
    }

    public static void p(si0 si0Var, int i) {
        dj0 dj0Var;
        if (i == 0) {
            synchronized (si0Var.a) {
                if (si0Var.b == 3) {
                    return;
                }
                si0Var.k(2);
                if (si0Var.f != null) {
                    dj0Var = si0Var.f;
                } else {
                    dj0Var = null;
                }
                if (dj0Var != null) {
                    boolean z = si0Var.u;
                    IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
                    IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
                    intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
                    dj0Var.b = z;
                    Context context = (Context) dj0Var.a;
                    ((pmf) dj0Var.f).a(context, intentFilter2);
                    boolean z2 = dj0Var.b;
                    pmf pmfVar = (pmf) dj0Var.e;
                    if (z2) {
                        pmfVar.b(context, intentFilter);
                        return;
                    } else {
                        pmfVar.a(context, intentFilter);
                        return;
                    }
                }
                return;
            }
        }
        si0Var.k(0);
    }

    public static boolean q(si0 si0Var) {
        boolean z;
        synchronized (si0Var.a) {
            z = true;
            if (si0Var.b != 1) {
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

    public final void A(int i, int i2, ej0 ej0Var, String str) {
        try {
            int i3 = iud.a;
            h(iud.b(i, i2, ej0Var, str, lve.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            hsd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void B(int i, ej0 ej0Var, long j, boolean z) {
        try {
            int i2 = iud.a;
            this.h.B(iud.b(i, 2, ej0Var, null, lve.BROADCAST_ACTION_UNSPECIFIED), this.l, j, z);
        } catch (Throwable th) {
            hsd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void C(int i, ej0 ej0Var, String str, long j, boolean z) {
        try {
            int i2 = iud.a;
            this.h.B(iud.b(i, 2, ej0Var, str, lve.BROADCAST_ACTION_UNSPECIFIED), this.l, j, z);
        } catch (Throwable th) {
            hsd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void D(ej0 ej0Var) {
        if (Thread.interrupted()) {
            return;
        }
        this.e.post(new pv4(this, ej0Var, (byte) 16));
    }

    public void a(iv2 iv2Var, jv2 jv2Var) {
        if (f(new zfd(this, jv2Var, iv2Var, (byte) 1), 30000L, new pv4(this, jv2Var, iv2Var), r(), e()) == null) {
            ej0 u = u();
            y(25, 4, u);
            jv2Var.d(u);
        }
    }

    public defpackage.ej0 b(android.app.Activity r31, final defpackage.dj0 r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.si0.b(android.app.Activity, dj0):ej0");
    }

    public void c(v59 v59Var, ah0 ah0Var) {
        if (f(new zfd(this, ah0Var, v59Var, (byte) 2), 30000L, new dxd(this, ah0Var, (byte) 15), r(), e()) == null) {
            ej0 u = u();
            y(25, 7, u);
            dqd dqdVar = pqd.b;
            ((zi0) ah0Var.b).f(u, xsd.e);
        }
    }

    public void d(aj0 aj0Var) {
        l(aj0Var, 0);
    }

    public final synchronized ExecutorService e() {
        ExecutorService executorService;
        executorService = this.z;
        if (executorService == null) {
            executorService = Executors.newFixedThreadPool(hsd.a, new iv7(this));
            this.z = executorService;
        }
        return executorService;
    }

    public final void g(jv2 jv2Var, String str, ej0 ej0Var, int i, String str2, Exception exc) {
        hsd.i("BillingClient", str2, exc);
        A(i, 4, ej0Var, iud.a(exc));
        jv2Var.d(ej0Var);
    }

    public final void h(nse nseVar) {
        try {
            qib qibVar = this.h;
            int i = this.l;
            qibVar.getClass();
            iwe iweVar = (iwe) ((twe) qibVar.b).g();
            iweVar.b();
            twe.p((twe) iweVar.b, i);
            qibVar.b = (twe) iweVar.a();
            qibVar.y(nseVar);
        } catch (Throwable th) {
            hsd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void i(nte nteVar) {
        try {
            qib qibVar = this.h;
            int i = this.l;
            qibVar.getClass();
            iwe iweVar = (iwe) ((twe) qibVar.b).g();
            iweVar.b();
            twe.p((twe) iweVar.b, i);
            twe tweVar = (twe) iweVar.a();
            qibVar.b = tweVar;
            qibVar.J(nteVar, tweVar);
        } catch (Throwable th) {
            hsd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void j(int i, int i2, ej0 ej0Var) {
        boolean z;
        try {
            int i3 = iud.a;
            bse bseVar = (bse) iud.b(i, 6, ej0Var, null, lve.BROADCAST_ACTION_UNSPECIFIED).g();
            d2f r = l2f.r();
            if (i2 > 0) {
                z = true;
            } else {
                z = false;
            }
            r.c(z);
            r.d(i2);
            bseVar.d(r);
            h((nse) bseVar.a());
        } catch (Throwable th) {
            hsd.i("BillingClient", "Unable to log.", th);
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
            hsd.g("BillingClient", "Setting clientState from " + str + " to " + str2);
            this.b = i;
        }
    }

    public final void l(ti0 ti0Var, int i) {
        int i2;
        ej0 ej0Var;
        boolean bindService;
        ej0 ej0Var2;
        synchronized (this.a) {
            if (o()) {
                ej0Var = t(i);
            } else {
                if (this.b == 1) {
                    hsd.h("BillingClient", "Client is already in the process of connecting to billing service.");
                    ej0Var2 = avd.c;
                    j(37, i, ej0Var2);
                } else if (this.b == 3) {
                    hsd.h("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                    ej0Var2 = avd.h;
                    j(38, i, ej0Var2);
                } else {
                    k(1);
                    if (i == 0) {
                        i = 0;
                    }
                    m();
                    hsd.g("BillingClient", "Starting in-app billing setup.");
                    this.j = new hod(this, ti0Var, i);
                    tod todVar = this.j.b;
                    todVar.c = 0L;
                    todVar.b = false;
                    todVar.a();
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
                                        ej0Var = t(i);
                                    } else if (this.b != 1) {
                                        hsd.h("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                        ej0Var2 = avd.h;
                                        j(105, i, ej0Var2);
                                    } else {
                                        hod hodVar = this.j;
                                        if (i > 0 && Build.VERSION.SDK_INT >= 29) {
                                            bindService = this.g.bindService(intent2, 1, e(), hodVar);
                                        } else {
                                            bindService = this.g.bindService(intent2, hodVar, 1);
                                        }
                                        if (bindService) {
                                            hsd.g("BillingClient", "Service was bonded successfully.");
                                            ej0Var = null;
                                        } else {
                                            hsd.h("BillingClient", "Connection to Billing service is blocked.");
                                            i2 = 39;
                                        }
                                    }
                                }
                            } else {
                                hsd.h("BillingClient", "The device doesn't have valid Play Store.");
                            }
                        } else {
                            hsd.h("BillingClient", "The device doesn't have valid Play Store.");
                        }
                    } else {
                        i2 = 41;
                    }
                    k(0);
                    hsd.g("BillingClient", "Billing service unavailable on device.");
                    ej0 ej0Var3 = avd.a;
                    j(i2, i, ej0Var3);
                    ej0Var = ej0Var3;
                }
                ej0Var = ej0Var2;
            }
        }
        if (ej0Var != null) {
            ti0Var.a(ej0Var);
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
        yld yldVar = this.B;
        if (yldVar != null) {
            long a = yldVar.a();
            long j = 30000;
            int i = 1;
            long j2 = 30000;
            while (i <= 3) {
                try {
                } catch (Exception e) {
                    if (e instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    hsd.i("BillingClient", "Error during reconnection attempt: ", e);
                }
                if (Math.max(0L, j2) <= 0) {
                    hsd.h("BillingClient", "No time remaining for reconnection attempt.");
                    return o();
                }
                timeUnit.getClass();
                int i2 = ((ej0) ((xxd) v(i)).a).a;
                if (i2 == 0) {
                    hsd.g("BillingClient", "Reconnection succeeded with result: " + i2);
                    return o();
                }
                hsd.h("BillingClient", "Reconnection failed with result: " + i2);
                j2 = j - (((yldVar.a() - a) + 0) / 1000000);
                long j3 = j;
                long pow = ((long) Math.pow(2.0d, i - 1)) * 1000;
                if (j2 < pow) {
                    hsd.h("BillingClient", "Reconnection failed due to timeout limit reached.");
                    return o();
                }
                if (i < 3 && pow > 0) {
                    try {
                        Thread.sleep(pow);
                        j2 = j3 - (((yldVar.a() - a) + 0) / 1000000);
                    } catch (InterruptedException e2) {
                        Thread.currentThread().interrupt();
                        hsd.i("BillingClient", "Error sleeping during reconnection attempt: ", e2);
                    }
                }
                i++;
                j = j3;
            }
            hsd.h("BillingClient", "Max retries reached.");
            return o();
        }
        h7d.j("ticker");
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

    public final wp s(ej0 ej0Var, int i, String str, Exception exc) {
        hsd.i("BillingClient", str, exc);
        A(i, 7, ej0Var, iud.a(exc));
        return new wp(ej0Var.a, ej0Var.c, new ArrayList(), new ArrayList());
    }

    public final ej0 t(int i) {
        boolean z;
        hsd.g("BillingClient", "Service connection is valid. No need to re-initialize.");
        vse s = nte.s();
        s.b();
        nte.r((nte) s.b, 6);
        d2f r = l2f.r();
        r.b();
        l2f.q((l2f) r.b);
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        r.c(z);
        r.d(i);
        s.b();
        nte.q((nte) s.b, (l2f) r.a());
        i((nte) s.a());
        return avd.g;
    }

    public final ej0 u() {
        int[] iArr = {0, 3};
        synchronized (this.a) {
            for (int i = 0; i < 2; i++) {
                if (this.b == iArr[i]) {
                    return avd.h;
                }
            }
            return avd.f;
        }
    }

    public final iyd v(int i) {
        hsd.g("BillingClient", "Already connected or not opted into auto reconnection.");
        return new xxd(avd.g);
    }

    public final qib x(ej0 ej0Var, int i, String str, Exception exc) {
        A(i, 9, ej0Var, iud.a(exc));
        hsd.i("BillingClient", str, exc);
        return new qib(ej0Var, null, (byte) 18);
    }

    public final void y(int i, int i2, ej0 ej0Var) {
        try {
            int i3 = iud.a;
            h(iud.b(i, i2, ej0Var, null, lve.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            hsd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void z(int i, ej0 ej0Var, long j) {
        try {
            int i2 = iud.a;
            this.h.z(iud.b(i, 2, ej0Var, null, lve.BROADCAST_ACTION_UNSPECIFIED), this.l, j);
        } catch (Throwable th) {
            hsd.i("BillingClient", "Unable to log.", th);
        }
    }

    public si0(lhe lheVar, Context context, ak akVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = mmd.a;
        this.c = "8.0.0";
        String w = w();
        this.d = w;
        this.g = context.getApplicationContext();
        iwe x = twe.x();
        x.b();
        twe.v((twe) x.b);
        if (w != null) {
            x.b();
            twe.w((twe) x.b, w);
        }
        String packageName = this.g.getPackageName();
        x.b();
        twe.t((twe) x.b, packageName);
        x.b();
        twe.q((twe) x.b, nextLong);
        x.b();
        twe.u((twe) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        twe.n((twe) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            twe.o((twe) x.b, i2);
        } catch (Throwable th) {
            hsd.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new qib(this.g, (twe) x.a());
        hsd.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f = new dj0(this.g, null, this.h);
        this.x = lheVar;
        this.g.getPackageName();
    }
}
