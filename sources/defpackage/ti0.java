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
public class ti0 extends ozd {
    public final Long A;
    public final xld B;
    public final String c;
    public final String d;
    public volatile ej0 f;
    public final Context g;
    public final qib h;
    public volatile ojd i;
    public volatile god j;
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
    public final khe x;
    public final boolean y;
    public ExecutorService z;
    public final Object a = new Object();
    public volatile byte b = 0;
    public final Handler e = new Handler(Looper.getMainLooper());
    public int l = 0;

    public ti0(khe kheVar, Context context, bj0 bj0Var, bk bkVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = lmd.a;
        this.c = "8.0.0";
        String w = w();
        this.d = w;
        this.g = context.getApplicationContext();
        hwe x = swe.x();
        x.b();
        swe.v((swe) x.b);
        if (w != null) {
            x.b();
            swe.w((swe) x.b, w);
        }
        String packageName = this.g.getPackageName();
        x.b();
        swe.t((swe) x.b, packageName);
        x.b();
        swe.q((swe) x.b, nextLong);
        x.b();
        swe.u((swe) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        swe.n((swe) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            swe.o((swe) x.b, i2);
        } catch (Throwable th) {
            gsd.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new qib(this.g, (swe) x.a());
        if (bj0Var == null) {
            gsd.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new ej0(this.g, bj0Var, this.h);
        this.x = kheVar;
        this.y = false;
        this.g.getPackageName();
    }

    public static Future f(Callable callable, long j, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future submit = executorService.submit(callable);
            handler.postDelayed(new cxd(submit, runnable, (byte) 14), (long) (j * 0.95d));
            return submit;
        } catch (Exception e) {
            gsd.i("BillingClient", "Async task throws exception!", e);
            return null;
        }
    }

    public static void p(ti0 ti0Var, int i) {
        ej0 ej0Var;
        if (i == 0) {
            synchronized (ti0Var.a) {
                if (ti0Var.b == 3) {
                    return;
                }
                ti0Var.k(2);
                if (ti0Var.f != null) {
                    ej0Var = ti0Var.f;
                } else {
                    ej0Var = null;
                }
                if (ej0Var != null) {
                    boolean z = ti0Var.u;
                    IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
                    IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
                    intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
                    ej0Var.b = z;
                    Context context = (Context) ej0Var.a;
                    ((omf) ej0Var.f).a(context, intentFilter2);
                    boolean z2 = ej0Var.b;
                    omf omfVar = (omf) ej0Var.e;
                    if (z2) {
                        omfVar.b(context, intentFilter);
                        return;
                    } else {
                        omfVar.a(context, intentFilter);
                        return;
                    }
                }
                return;
            }
        }
        ti0Var.k(0);
    }

    public static boolean q(ti0 ti0Var) {
        boolean z;
        synchronized (ti0Var.a) {
            z = true;
            if (ti0Var.b != 1) {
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

    public final void A(int i, int i2, fj0 fj0Var, String str) {
        try {
            int i3 = hud.a;
            h(hud.b(i, i2, fj0Var, str, kve.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            gsd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void B(int i, fj0 fj0Var, long j, boolean z) {
        try {
            int i2 = hud.a;
            this.h.B(hud.b(i, 2, fj0Var, null, kve.BROADCAST_ACTION_UNSPECIFIED), this.l, j, z);
        } catch (Throwable th) {
            gsd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void C(int i, fj0 fj0Var, String str, long j, boolean z) {
        try {
            int i2 = hud.a;
            this.h.B(hud.b(i, 2, fj0Var, str, kve.BROADCAST_ACTION_UNSPECIFIED), this.l, j, z);
        } catch (Throwable th) {
            gsd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void D(fj0 fj0Var) {
        if (Thread.interrupted()) {
            return;
        }
        this.e.post(new qv4(this, fj0Var, (byte) 16));
    }

    public void a(jv2 jv2Var, kv2 kv2Var) {
        if (f(new yfd(this, kv2Var, jv2Var, (byte) 1), 30000L, new qv4(this, kv2Var, jv2Var), r(), e()) == null) {
            fj0 u = u();
            y(25, 4, u);
            kv2Var.d(u);
        }
    }

    public defpackage.fj0 b(android.app.Activity r31, final defpackage.ej0 r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ti0.b(android.app.Activity, ej0):fj0");
    }

    public void c(v59 v59Var, bh0 bh0Var) {
        if (f(new yfd(this, bh0Var, v59Var, (byte) 2), 30000L, new cxd(this, bh0Var, (byte) 15), r(), e()) == null) {
            fj0 u = u();
            y(25, 7, u);
            cqd cqdVar = oqd.b;
            ((aj0) bh0Var.b).f(u, wsd.e);
        }
    }

    public void d(bj0 bj0Var) {
        l(bj0Var, 0);
    }

    public final synchronized ExecutorService e() {
        ExecutorService executorService;
        executorService = this.z;
        if (executorService == null) {
            executorService = Executors.newFixedThreadPool(gsd.a, new iv7(this));
            this.z = executorService;
        }
        return executorService;
    }

    public final void g(kv2 kv2Var, String str, fj0 fj0Var, int i, String str2, Exception exc) {
        gsd.i("BillingClient", str2, exc);
        A(i, 4, fj0Var, hud.a(exc));
        kv2Var.d(fj0Var);
    }

    public final void h(mse mseVar) {
        try {
            qib qibVar = this.h;
            int i = this.l;
            qibVar.getClass();
            hwe hweVar = (hwe) ((swe) qibVar.b).g();
            hweVar.b();
            swe.p((swe) hweVar.b, i);
            qibVar.b = (swe) hweVar.a();
            qibVar.y(mseVar);
        } catch (Throwable th) {
            gsd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void i(mte mteVar) {
        try {
            qib qibVar = this.h;
            int i = this.l;
            qibVar.getClass();
            hwe hweVar = (hwe) ((swe) qibVar.b).g();
            hweVar.b();
            swe.p((swe) hweVar.b, i);
            swe sweVar = (swe) hweVar.a();
            qibVar.b = sweVar;
            qibVar.J(mteVar, sweVar);
        } catch (Throwable th) {
            gsd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void j(int i, int i2, fj0 fj0Var) {
        boolean z;
        try {
            int i3 = hud.a;
            ase aseVar = (ase) hud.b(i, 6, fj0Var, null, kve.BROADCAST_ACTION_UNSPECIFIED).g();
            c2f r = k2f.r();
            if (i2 > 0) {
                z = true;
            } else {
                z = false;
            }
            r.c(z);
            r.d(i2);
            aseVar.d(r);
            h((mse) aseVar.a());
        } catch (Throwable th) {
            gsd.i("BillingClient", "Unable to log.", th);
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
            gsd.g("BillingClient", "Setting clientState from " + str + " to " + str2);
            this.b = i;
        }
    }

    public final void l(ui0 ui0Var, int i) {
        int i2;
        fj0 fj0Var;
        boolean bindService;
        fj0 fj0Var2;
        synchronized (this.a) {
            if (o()) {
                fj0Var = t(i);
            } else {
                if (this.b == 1) {
                    gsd.h("BillingClient", "Client is already in the process of connecting to billing service.");
                    fj0Var2 = zud.c;
                    j(37, i, fj0Var2);
                } else if (this.b == 3) {
                    gsd.h("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                    fj0Var2 = zud.h;
                    j(38, i, fj0Var2);
                } else {
                    k(1);
                    if (i == 0) {
                        i = 0;
                    }
                    m();
                    gsd.g("BillingClient", "Starting in-app billing setup.");
                    this.j = new god(this, ui0Var, i);
                    sod sodVar = this.j.b;
                    sodVar.c = 0L;
                    sodVar.b = false;
                    sodVar.a();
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
                                        fj0Var = t(i);
                                    } else if (this.b != 1) {
                                        gsd.h("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                        fj0Var2 = zud.h;
                                        j(105, i, fj0Var2);
                                    } else {
                                        god godVar = this.j;
                                        if (i > 0 && Build.VERSION.SDK_INT >= 29) {
                                            bindService = this.g.bindService(intent2, 1, e(), godVar);
                                        } else {
                                            bindService = this.g.bindService(intent2, godVar, 1);
                                        }
                                        if (bindService) {
                                            gsd.g("BillingClient", "Service was bonded successfully.");
                                            fj0Var = null;
                                        } else {
                                            gsd.h("BillingClient", "Connection to Billing service is blocked.");
                                            i2 = 39;
                                        }
                                    }
                                }
                            } else {
                                gsd.h("BillingClient", "The device doesn't have valid Play Store.");
                            }
                        } else {
                            gsd.h("BillingClient", "The device doesn't have valid Play Store.");
                        }
                    } else {
                        i2 = 41;
                    }
                    k(0);
                    gsd.g("BillingClient", "Billing service unavailable on device.");
                    fj0 fj0Var3 = zud.a;
                    j(i2, i, fj0Var3);
                    fj0Var = fj0Var3;
                }
                fj0Var = fj0Var2;
            }
        }
        if (fj0Var != null) {
            ui0Var.a(fj0Var);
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
        xld xldVar = this.B;
        if (xldVar != null) {
            long a = xldVar.a();
            long j = 30000;
            int i = 1;
            long j2 = 30000;
            while (i <= 3) {
                try {
                } catch (Exception e) {
                    if (e instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    gsd.i("BillingClient", "Error during reconnection attempt: ", e);
                }
                if (Math.max(0L, j2) <= 0) {
                    gsd.h("BillingClient", "No time remaining for reconnection attempt.");
                    return o();
                }
                timeUnit.getClass();
                int i2 = ((fj0) ((wxd) v(i)).a).a;
                if (i2 == 0) {
                    gsd.g("BillingClient", "Reconnection succeeded with result: " + i2);
                    return o();
                }
                gsd.h("BillingClient", "Reconnection failed with result: " + i2);
                j2 = j - (((xldVar.a() - a) + 0) / 1000000);
                long j3 = j;
                long pow = ((long) Math.pow(2.0d, i - 1)) * 1000;
                if (j2 < pow) {
                    gsd.h("BillingClient", "Reconnection failed due to timeout limit reached.");
                    return o();
                }
                if (i < 3 && pow > 0) {
                    try {
                        Thread.sleep(pow);
                        j2 = j3 - (((xldVar.a() - a) + 0) / 1000000);
                    } catch (InterruptedException e2) {
                        Thread.currentThread().interrupt();
                        gsd.i("BillingClient", "Error sleeping during reconnection attempt: ", e2);
                    }
                }
                i++;
                j = j3;
            }
            gsd.h("BillingClient", "Max retries reached.");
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

    public final xp s(fj0 fj0Var, int i, String str, Exception exc) {
        gsd.i("BillingClient", str, exc);
        A(i, 7, fj0Var, hud.a(exc));
        return new xp(fj0Var.a, fj0Var.c, new ArrayList(), new ArrayList());
    }

    public final fj0 t(int i) {
        boolean z;
        gsd.g("BillingClient", "Service connection is valid. No need to re-initialize.");
        use s = mte.s();
        s.b();
        mte.r((mte) s.b, 6);
        c2f r = k2f.r();
        r.b();
        k2f.q((k2f) r.b);
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        r.c(z);
        r.d(i);
        s.b();
        mte.q((mte) s.b, (k2f) r.a());
        i((mte) s.a());
        return zud.g;
    }

    public final fj0 u() {
        int[] iArr = {0, 3};
        synchronized (this.a) {
            for (int i = 0; i < 2; i++) {
                if (this.b == iArr[i]) {
                    return zud.h;
                }
            }
            return zud.f;
        }
    }

    public final hyd v(int i) {
        gsd.g("BillingClient", "Already connected or not opted into auto reconnection.");
        return new wxd(zud.g);
    }

    public final qib x(fj0 fj0Var, int i, String str, Exception exc) {
        A(i, 9, fj0Var, hud.a(exc));
        gsd.i("BillingClient", str, exc);
        return new qib(fj0Var, null, (byte) 18);
    }

    public final void y(int i, int i2, fj0 fj0Var) {
        try {
            int i3 = hud.a;
            h(hud.b(i, i2, fj0Var, null, kve.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            gsd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void z(int i, fj0 fj0Var, long j) {
        try {
            int i2 = hud.a;
            this.h.z(hud.b(i, 2, fj0Var, null, kve.BROADCAST_ACTION_UNSPECIFIED), this.l, j);
        } catch (Throwable th) {
            gsd.i("BillingClient", "Unable to log.", th);
        }
    }

    public ti0(khe kheVar, Context context, bk bkVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = lmd.a;
        this.c = "8.0.0";
        String w = w();
        this.d = w;
        this.g = context.getApplicationContext();
        hwe x = swe.x();
        x.b();
        swe.v((swe) x.b);
        if (w != null) {
            x.b();
            swe.w((swe) x.b, w);
        }
        String packageName = this.g.getPackageName();
        x.b();
        swe.t((swe) x.b, packageName);
        x.b();
        swe.q((swe) x.b, nextLong);
        x.b();
        swe.u((swe) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        swe.n((swe) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            swe.o((swe) x.b, i2);
        } catch (Throwable th) {
            gsd.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new qib(this.g, (swe) x.a());
        gsd.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f = new ej0(this.g, null, this.h);
        this.x = kheVar;
        this.g.getPackageName();
    }
}
