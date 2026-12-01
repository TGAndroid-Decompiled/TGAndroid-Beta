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
public class fi0 extends oyd {
    public final Long A;
    public final xkd B;
    public final String c;
    public final String d;
    public volatile qi0 f;
    public final Context g;
    public final pob h;
    public volatile pid i;
    public volatile gnd j;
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
    public final mge x;
    public final boolean y;
    public ExecutorService z;
    public final Object a = new Object();
    public volatile byte b = 0;
    public final Handler e = new Handler(Looper.getMainLooper());
    public int l = 0;

    public fi0(mge mgeVar, Context context, ni0 ni0Var, sj sjVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = lld.a;
        this.c = "8.0.0";
        String w = w();
        this.d = w;
        this.g = context.getApplicationContext();
        jve x = uve.x();
        x.b();
        uve.v((uve) x.b);
        if (w != null) {
            x.b();
            uve.w((uve) x.b, w);
        }
        String packageName = this.g.getPackageName();
        x.b();
        uve.t((uve) x.b, packageName);
        x.b();
        uve.q((uve) x.b, nextLong);
        x.b();
        uve.u((uve) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        uve.n((uve) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            uve.o((uve) x.b, i2);
        } catch (Throwable th) {
            grd.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new pob(this.g, (uve) x.a());
        if (ni0Var == null) {
            grd.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new qi0(this.g, ni0Var, this.h);
        this.x = mgeVar;
        this.y = false;
        this.g.getPackageName();
    }

    public static Future f(Callable callable, long j, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future submit = executorService.submit(callable);
            handler.postDelayed(new dwd(submit, runnable, (byte) 14), (long) (j * 0.95d));
            return submit;
        } catch (Exception e) {
            grd.i("BillingClient", "Async task throws exception!", e);
            return null;
        }
    }

    public static void p(fi0 fi0Var, int i) {
        qi0 qi0Var;
        if (i == 0) {
            synchronized (fi0Var.a) {
                if (fi0Var.b == 3) {
                    return;
                }
                fi0Var.k(2);
                if (fi0Var.f != null) {
                    qi0Var = fi0Var.f;
                } else {
                    qi0Var = null;
                }
                if (qi0Var != null) {
                    boolean z = fi0Var.u;
                    IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
                    IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
                    intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
                    qi0Var.b = z;
                    Context context = (Context) qi0Var.a;
                    ((olf) qi0Var.f).a(context, intentFilter2);
                    boolean z2 = qi0Var.b;
                    olf olfVar = (olf) qi0Var.e;
                    if (z2) {
                        olfVar.b(context, intentFilter);
                        return;
                    } else {
                        olfVar.a(context, intentFilter);
                        return;
                    }
                }
                return;
            }
        }
        fi0Var.k(0);
    }

    public static boolean q(fi0 fi0Var) {
        boolean z;
        synchronized (fi0Var.a) {
            z = true;
            if (fi0Var.b != 1) {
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

    public final void A(int i, int i2, ri0 ri0Var, String str) {
        try {
            int i3 = itd.a;
            h(itd.b(i, i2, ri0Var, str, mue.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            grd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void B(int i, ri0 ri0Var, long j, boolean z) {
        try {
            int i2 = itd.a;
            this.h.x(itd.b(i, 2, ri0Var, null, mue.BROADCAST_ACTION_UNSPECIFIED), this.l, j, z);
        } catch (Throwable th) {
            grd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void C(int i, ri0 ri0Var, String str, long j, boolean z) {
        try {
            int i2 = itd.a;
            this.h.x(itd.b(i, 2, ri0Var, str, mue.BROADCAST_ACTION_UNSPECIFIED), this.l, j, z);
        } catch (Throwable th) {
            grd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void D(ri0 ri0Var) {
        if (Thread.interrupted()) {
            return;
        }
        this.e.post(new wu4(this, ri0Var, (byte) 16));
    }

    public void a(pu2 pu2Var, qu2 qu2Var) {
        if (f(new zed(this, qu2Var, pu2Var, (byte) 1), 30000L, new wu4(this, qu2Var, pu2Var), r(), e()) == null) {
            ri0 u = u();
            y(25, 4, u);
            qu2Var.d(u);
        }
    }

    public defpackage.ri0 b(android.app.Activity r31, final defpackage.qi0 r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fi0.b(android.app.Activity, qi0):ri0");
    }

    public void c(qu8 qu8Var, ng0 ng0Var) {
        if (f(new zed(this, ng0Var, qu8Var, (byte) 2), 30000L, new dwd(this, ng0Var, (byte) 15), r(), e()) == null) {
            ri0 u = u();
            y(25, 7, u);
            cpd cpdVar = opd.b;
            ((mi0) ng0Var.b).b(u, wrd.e);
        }
    }

    public void d(ni0 ni0Var) {
        l(ni0Var, 0);
    }

    public final synchronized ExecutorService e() {
        ExecutorService executorService;
        executorService = this.z;
        if (executorService == null) {
            executorService = Executors.newFixedThreadPool(grd.a, new ru7(this));
            this.z = executorService;
        }
        return executorService;
    }

    public final void g(qu2 qu2Var, String str, ri0 ri0Var, int i, String str2, Exception exc) {
        grd.i("BillingClient", str2, exc);
        A(i, 4, ri0Var, itd.a(exc));
        qu2Var.d(ri0Var);
    }

    public final void h(nre nreVar) {
        try {
            pob pobVar = this.h;
            int i = this.l;
            pobVar.getClass();
            jve jveVar = (jve) ((uve) pobVar.b).g();
            jveVar.b();
            uve.p((uve) jveVar.b, i);
            pobVar.b = (uve) jveVar.a();
            pobVar.p(nreVar);
        } catch (Throwable th) {
            grd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void i(nse nseVar) {
        try {
            pob pobVar = this.h;
            int i = this.l;
            pobVar.getClass();
            jve jveVar = (jve) ((uve) pobVar.b).g();
            jveVar.b();
            uve.p((uve) jveVar.b, i);
            uve uveVar = (uve) jveVar.a();
            pobVar.b = uveVar;
            pobVar.V(nseVar, uveVar);
        } catch (Throwable th) {
            grd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void j(int i, int i2, ri0 ri0Var) {
        boolean z;
        try {
            int i3 = itd.a;
            bre breVar = (bre) itd.b(i, 6, ri0Var, null, mue.BROADCAST_ACTION_UNSPECIFIED).g();
            e1f r = m1f.r();
            if (i2 > 0) {
                z = true;
            } else {
                z = false;
            }
            r.c(z);
            r.d(i2);
            breVar.d(r);
            h((nre) breVar.a());
        } catch (Throwable th) {
            grd.i("BillingClient", "Unable to log.", th);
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
            grd.g("BillingClient", "Setting clientState from " + str + " to " + str2);
            this.b = i;
        }
    }

    public final void l(gi0 gi0Var, int i) {
        int i2;
        ri0 ri0Var;
        boolean bindService;
        ri0 ri0Var2;
        synchronized (this.a) {
            if (o()) {
                ri0Var = t(i);
            } else {
                if (this.b == 1) {
                    grd.h("BillingClient", "Client is already in the process of connecting to billing service.");
                    ri0Var2 = aud.c;
                    j(37, i, ri0Var2);
                } else if (this.b == 3) {
                    grd.h("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                    ri0Var2 = aud.h;
                    j(38, i, ri0Var2);
                } else {
                    k(1);
                    if (i == 0) {
                        i = 0;
                    }
                    m();
                    grd.g("BillingClient", "Starting in-app billing setup.");
                    this.j = new gnd(this, gi0Var, i);
                    snd sndVar = this.j.b;
                    sndVar.c = 0L;
                    sndVar.b = false;
                    sndVar.a();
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
                                        ri0Var = t(i);
                                    } else if (this.b != 1) {
                                        grd.h("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                        ri0Var2 = aud.h;
                                        j(105, i, ri0Var2);
                                    } else {
                                        gnd gndVar = this.j;
                                        if (i > 0 && Build.VERSION.SDK_INT >= 29) {
                                            bindService = this.g.bindService(intent2, 1, e(), gndVar);
                                        } else {
                                            bindService = this.g.bindService(intent2, gndVar, 1);
                                        }
                                        if (bindService) {
                                            grd.g("BillingClient", "Service was bonded successfully.");
                                            ri0Var = null;
                                        } else {
                                            grd.h("BillingClient", "Connection to Billing service is blocked.");
                                            i2 = 39;
                                        }
                                    }
                                }
                            } else {
                                grd.h("BillingClient", "The device doesn't have valid Play Store.");
                            }
                        } else {
                            grd.h("BillingClient", "The device doesn't have valid Play Store.");
                        }
                    } else {
                        i2 = 41;
                    }
                    k(0);
                    grd.g("BillingClient", "Billing service unavailable on device.");
                    ri0 ri0Var3 = aud.a;
                    j(i2, i, ri0Var3);
                    ri0Var = ri0Var3;
                }
                ri0Var = ri0Var2;
            }
        }
        if (ri0Var != null) {
            gi0Var.a(ri0Var);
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
        xkd xkdVar = this.B;
        if (xkdVar != null) {
            long a = xkdVar.a();
            long j = 30000;
            int i = 1;
            long j2 = 30000;
            while (i <= 3) {
                try {
                } catch (Exception e) {
                    if (e instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    grd.i("BillingClient", "Error during reconnection attempt: ", e);
                }
                if (Math.max(0L, j2) <= 0) {
                    grd.h("BillingClient", "No time remaining for reconnection attempt.");
                    return o();
                }
                timeUnit.getClass();
                int i2 = ((ri0) ((wwd) v(i)).a).a;
                if (i2 == 0) {
                    grd.g("BillingClient", "Reconnection succeeded with result: " + i2);
                    return o();
                }
                grd.h("BillingClient", "Reconnection failed with result: " + i2);
                j2 = j - (((xkdVar.a() - a) + 0) / 1000000);
                long j3 = j;
                long pow = ((long) Math.pow(2.0d, i - 1)) * 1000;
                if (j2 < pow) {
                    grd.h("BillingClient", "Reconnection failed due to timeout limit reached.");
                    return o();
                }
                if (i < 3 && pow > 0) {
                    try {
                        Thread.sleep(pow);
                        j2 = j3 - (((xkdVar.a() - a) + 0) / 1000000);
                    } catch (InterruptedException e2) {
                        Thread.currentThread().interrupt();
                        grd.i("BillingClient", "Error sleeping during reconnection attempt: ", e2);
                    }
                }
                i++;
                j = j3;
            }
            grd.h("BillingClient", "Max retries reached.");
            return o();
        }
        s5d.j("ticker");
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

    public final jp s(ri0 ri0Var, int i, String str, Exception exc) {
        grd.i("BillingClient", str, exc);
        A(i, 7, ri0Var, itd.a(exc));
        return new jp(ri0Var.a, ri0Var.c, new ArrayList(), new ArrayList());
    }

    public final ri0 t(int i) {
        boolean z;
        grd.g("BillingClient", "Service connection is valid. No need to re-initialize.");
        vre s = nse.s();
        s.b();
        nse.r((nse) s.b, 6);
        e1f r = m1f.r();
        r.b();
        m1f.q((m1f) r.b);
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        r.c(z);
        r.d(i);
        s.b();
        nse.q((nse) s.b, (m1f) r.a());
        i((nse) s.a());
        return aud.g;
    }

    public final ri0 u() {
        int[] iArr = {0, 3};
        synchronized (this.a) {
            for (int i = 0; i < 2; i++) {
                if (this.b == iArr[i]) {
                    return aud.h;
                }
            }
            return aud.f;
        }
    }

    public final hxd v(int i) {
        grd.g("BillingClient", "Already connected or not opted into auto reconnection.");
        return new wwd(aud.g);
    }

    public final pob x(ri0 ri0Var, int i, String str, Exception exc) {
        A(i, 9, ri0Var, itd.a(exc));
        grd.i("BillingClient", str, exc);
        return new pob(ri0Var, null, (byte) 16);
    }

    public final void y(int i, int i2, ri0 ri0Var) {
        try {
            int i3 = itd.a;
            h(itd.b(i, i2, ri0Var, null, mue.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            grd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void z(int i, ri0 ri0Var, long j) {
        try {
            int i2 = itd.a;
            this.h.r(itd.b(i, 2, ri0Var, null, mue.BROADCAST_ACTION_UNSPECIFIED), this.l, j);
        } catch (Throwable th) {
            grd.i("BillingClient", "Unable to log.", th);
        }
    }

    public fi0(mge mgeVar, Context context, sj sjVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = lld.a;
        this.c = "8.0.0";
        String w = w();
        this.d = w;
        this.g = context.getApplicationContext();
        jve x = uve.x();
        x.b();
        uve.v((uve) x.b);
        if (w != null) {
            x.b();
            uve.w((uve) x.b, w);
        }
        String packageName = this.g.getPackageName();
        x.b();
        uve.t((uve) x.b, packageName);
        x.b();
        uve.q((uve) x.b, nextLong);
        x.b();
        uve.u((uve) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        uve.n((uve) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            uve.o((uve) x.b, i2);
        } catch (Throwable th) {
            grd.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new pob(this.g, (uve) x.a());
        grd.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f = new qi0(this.g, null, this.h);
        this.x = mgeVar;
        this.g.getPackageName();
    }
}
