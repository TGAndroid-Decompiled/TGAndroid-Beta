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
public class ti0 extends e1e {
    public final Long A;
    public final nnd B;
    public final String c;
    public final String d;
    public volatile ej0 f;
    public final Context g;
    public final dkb h;
    public volatile eld i;
    public volatile wpd j;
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
    public final aje x;
    public final boolean y;
    public ExecutorService z;
    public final Object a = new Object();
    public volatile byte b = 0;
    public final Handler e = new Handler(Looper.getMainLooper());
    public int l = 0;

    public ti0(aje ajeVar, Context context, bj0 bj0Var, bk bkVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = bod.a;
        this.c = "8.0.0";
        String w = w();
        this.d = w;
        this.g = context.getApplicationContext();
        yxe x = jye.x();
        x.b();
        jye.v((jye) x.b);
        if (w != null) {
            x.b();
            jye.w((jye) x.b, w);
        }
        String packageName = this.g.getPackageName();
        x.b();
        jye.t((jye) x.b, packageName);
        x.b();
        jye.q((jye) x.b, nextLong);
        x.b();
        jye.u((jye) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        jye.n((jye) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            jye.o((jye) x.b, i2);
        } catch (Throwable th) {
            wtd.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new dkb(this.g, (jye) x.a());
        if (bj0Var == null) {
            wtd.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new ej0(this.g, bj0Var, this.h);
        this.x = ajeVar;
        this.y = false;
        this.g.getPackageName();
    }

    public static Future f(Callable callable, long j, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future submit = executorService.submit(callable);
            handler.postDelayed(new syd(submit, runnable, (byte) 14), (long) (j * 0.95d));
            return submit;
        } catch (Exception e) {
            wtd.i("BillingClient", "Async task throws exception!", e);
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
                    ((dof) ej0Var.f).a(context, intentFilter2);
                    boolean z2 = ej0Var.b;
                    dof dofVar = (dof) ej0Var.e;
                    if (z2) {
                        dofVar.b(context, intentFilter);
                        return;
                    } else {
                        dofVar.a(context, intentFilter);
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
            int i3 = xvd.a;
            h(xvd.b(i, i2, fj0Var, str, bxe.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            wtd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void B(int i, fj0 fj0Var, long j, boolean z) {
        try {
            int i2 = xvd.a;
            this.h.G(xvd.b(i, 2, fj0Var, null, bxe.BROADCAST_ACTION_UNSPECIFIED), this.l, j, z);
        } catch (Throwable th) {
            wtd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void C(int i, fj0 fj0Var, String str, long j, boolean z) {
        try {
            int i2 = xvd.a;
            this.h.G(xvd.b(i, 2, fj0Var, str, bxe.BROADCAST_ACTION_UNSPECIFIED), this.l, j, z);
        } catch (Throwable th) {
            wtd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void D(fj0 fj0Var) {
        if (Thread.interrupted()) {
            return;
        }
        this.e.post(new yv4(this, fj0Var, (byte) 16));
    }

    public void a(iv2 iv2Var, jv2 jv2Var) {
        if (f(new nhd(this, jv2Var, iv2Var, (byte) 1), 30000L, new yv4(this, jv2Var, iv2Var), r(), e()) == null) {
            fj0 u = u();
            y(25, 4, u);
            jv2Var.d(u);
        }
    }

    public defpackage.fj0 b(android.app.Activity r31, final defpackage.ej0 r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ti0.b(android.app.Activity, ej0):fj0");
    }

    public void c(ct8 ct8Var, bh0 bh0Var) {
        if (f(new nhd(this, bh0Var, ct8Var, (byte) 2), 30000L, new syd(this, bh0Var, (byte) 15), r(), e()) == null) {
            fj0 u = u();
            y(25, 7, u);
            srd srdVar = esd.b;
            ((aj0) bh0Var.b).b(u, mud.e);
        }
    }

    public void d(bj0 bj0Var) {
        l(bj0Var, 0);
    }

    public final synchronized ExecutorService e() {
        ExecutorService executorService;
        executorService = this.z;
        if (executorService == null) {
            executorService = Executors.newFixedThreadPool(wtd.a, new sw7(this));
            this.z = executorService;
        }
        return executorService;
    }

    public final void g(jv2 jv2Var, String str, fj0 fj0Var, int i, String str2, Exception exc) {
        wtd.i("BillingClient", str2, exc);
        A(i, 4, fj0Var, xvd.a(exc));
        jv2Var.d(fj0Var);
    }

    public final void h(cue cueVar) {
        try {
            dkb dkbVar = this.h;
            int i = this.l;
            dkbVar.getClass();
            yxe yxeVar = (yxe) ((jye) dkbVar.b).g();
            yxeVar.b();
            jye.p((jye) yxeVar.b, i);
            dkbVar.b = (jye) yxeVar.a();
            dkbVar.D(cueVar);
        } catch (Throwable th) {
            wtd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void i(cve cveVar) {
        try {
            dkb dkbVar = this.h;
            int i = this.l;
            dkbVar.getClass();
            yxe yxeVar = (yxe) ((jye) dkbVar.b).g();
            yxeVar.b();
            jye.p((jye) yxeVar.b, i);
            jye jyeVar = (jye) yxeVar.a();
            dkbVar.b = jyeVar;
            dkbVar.M(cveVar, jyeVar);
        } catch (Throwable th) {
            wtd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void j(int i, int i2, fj0 fj0Var) {
        boolean z;
        try {
            int i3 = xvd.a;
            qte qteVar = (qte) xvd.b(i, 6, fj0Var, null, bxe.BROADCAST_ACTION_UNSPECIFIED).g();
            t3f r = b4f.r();
            if (i2 > 0) {
                z = true;
            } else {
                z = false;
            }
            r.c(z);
            r.d(i2);
            qteVar.d(r);
            h((cue) qteVar.a());
        } catch (Throwable th) {
            wtd.i("BillingClient", "Unable to log.", th);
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
            wtd.g("BillingClient", "Setting clientState from " + str + " to " + str2);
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
                    wtd.h("BillingClient", "Client is already in the process of connecting to billing service.");
                    fj0Var2 = pwd.c;
                    j(37, i, fj0Var2);
                } else if (this.b == 3) {
                    wtd.h("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                    fj0Var2 = pwd.h;
                    j(38, i, fj0Var2);
                } else {
                    k(1);
                    if (i == 0) {
                        i = 0;
                    }
                    m();
                    wtd.g("BillingClient", "Starting in-app billing setup.");
                    this.j = new wpd(this, ui0Var, i);
                    iqd iqdVar = this.j.b;
                    iqdVar.c = 0L;
                    iqdVar.b = false;
                    iqdVar.a();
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
                                        wtd.h("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                        fj0Var2 = pwd.h;
                                        j(105, i, fj0Var2);
                                    } else {
                                        wpd wpdVar = this.j;
                                        if (i > 0 && Build.VERSION.SDK_INT >= 29) {
                                            bindService = this.g.bindService(intent2, 1, e(), wpdVar);
                                        } else {
                                            bindService = this.g.bindService(intent2, wpdVar, 1);
                                        }
                                        if (bindService) {
                                            wtd.g("BillingClient", "Service was bonded successfully.");
                                            fj0Var = null;
                                        } else {
                                            wtd.h("BillingClient", "Connection to Billing service is blocked.");
                                            i2 = 39;
                                        }
                                    }
                                }
                            } else {
                                wtd.h("BillingClient", "The device doesn't have valid Play Store.");
                            }
                        } else {
                            wtd.h("BillingClient", "The device doesn't have valid Play Store.");
                        }
                    } else {
                        i2 = 41;
                    }
                    k(0);
                    wtd.g("BillingClient", "Billing service unavailable on device.");
                    fj0 fj0Var3 = pwd.a;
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
        nnd nndVar = this.B;
        if (nndVar != null) {
            long a = nndVar.a();
            long j = 30000;
            int i = 1;
            long j2 = 30000;
            while (i <= 3) {
                try {
                } catch (Exception e) {
                    if (e instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    wtd.i("BillingClient", "Error during reconnection attempt: ", e);
                }
                if (Math.max(0L, j2) <= 0) {
                    wtd.h("BillingClient", "No time remaining for reconnection attempt.");
                    return o();
                }
                timeUnit.getClass();
                int i2 = ((fj0) ((mzd) v(i)).a).a;
                if (i2 == 0) {
                    wtd.g("BillingClient", "Reconnection succeeded with result: " + i2);
                    return o();
                }
                wtd.h("BillingClient", "Reconnection failed with result: " + i2);
                j2 = j - (((nndVar.a() - a) + 0) / 1000000);
                long j3 = j;
                long pow = ((long) Math.pow(2.0d, i - 1)) * 1000;
                if (j2 < pow) {
                    wtd.h("BillingClient", "Reconnection failed due to timeout limit reached.");
                    return o();
                }
                if (i < 3 && pow > 0) {
                    try {
                        Thread.sleep(pow);
                        j2 = j3 - (((nndVar.a() - a) + 0) / 1000000);
                    } catch (InterruptedException e2) {
                        Thread.currentThread().interrupt();
                        wtd.i("BillingClient", "Error sleeping during reconnection attempt: ", e2);
                    }
                }
                i++;
                j = j3;
            }
            wtd.h("BillingClient", "Max retries reached.");
            return o();
        }
        b8d.i("ticker");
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
        wtd.i("BillingClient", str, exc);
        A(i, 7, fj0Var, xvd.a(exc));
        return new xp(fj0Var.a, fj0Var.c, new ArrayList(), new ArrayList());
    }

    public final fj0 t(int i) {
        boolean z;
        wtd.g("BillingClient", "Service connection is valid. No need to re-initialize.");
        kue s = cve.s();
        s.b();
        cve.r((cve) s.b, 6);
        t3f r = b4f.r();
        r.b();
        b4f.q((b4f) r.b);
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        r.c(z);
        r.d(i);
        s.b();
        cve.q((cve) s.b, (b4f) r.a());
        i((cve) s.a());
        return pwd.g;
    }

    public final fj0 u() {
        int[] iArr = {0, 3};
        synchronized (this.a) {
            for (int i = 0; i < 2; i++) {
                if (this.b == iArr[i]) {
                    return pwd.h;
                }
            }
            return pwd.f;
        }
    }

    public final xzd v(int i) {
        wtd.g("BillingClient", "Already connected or not opted into auto reconnection.");
        return new mzd(pwd.g);
    }

    public final dkb x(fj0 fj0Var, int i, String str, Exception exc) {
        A(i, 9, fj0Var, xvd.a(exc));
        wtd.i("BillingClient", str, exc);
        return new dkb(fj0Var, null, (byte) 18);
    }

    public final void y(int i, int i2, fj0 fj0Var) {
        try {
            int i3 = xvd.a;
            h(xvd.b(i, i2, fj0Var, null, bxe.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            wtd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void z(int i, fj0 fj0Var, long j) {
        try {
            int i2 = xvd.a;
            this.h.E(xvd.b(i, 2, fj0Var, null, bxe.BROADCAST_ACTION_UNSPECIFIED), this.l, j);
        } catch (Throwable th) {
            wtd.i("BillingClient", "Unable to log.", th);
        }
    }

    public ti0(aje ajeVar, Context context, bk bkVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = bod.a;
        this.c = "8.0.0";
        String w = w();
        this.d = w;
        this.g = context.getApplicationContext();
        yxe x = jye.x();
        x.b();
        jye.v((jye) x.b);
        if (w != null) {
            x.b();
            jye.w((jye) x.b, w);
        }
        String packageName = this.g.getPackageName();
        x.b();
        jye.t((jye) x.b, packageName);
        x.b();
        jye.q((jye) x.b, nextLong);
        x.b();
        jye.u((jye) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        jye.n((jye) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            jye.o((jye) x.b, i2);
        } catch (Throwable th) {
            wtd.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new dkb(this.g, (jye) x.a());
        wtd.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f = new ej0(this.g, null, this.h);
        this.x = ajeVar;
        this.g.getPackageName();
    }
}
