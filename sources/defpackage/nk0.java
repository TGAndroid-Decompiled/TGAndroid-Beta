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
public class nk0 {
    public final Long A;
    public final nmf B;
    public final String c;
    public final String d;
    public volatile xk0 f;
    public final Context g;
    public final l8b h;
    public volatile gkf i;
    public volatile uof j;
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
    public final ju7 x;
    public final boolean y;
    public ExecutorService z;
    public final Object a = new Object();
    public volatile byte b = 0;
    public final Handler e = new Handler(Looper.getMainLooper());
    public int l = 0;

    public nk0(ju7 ju7Var, Context context, vk0 vk0Var, ml mlVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = bnf.a;
        this.c = "8.0.0";
        String v = v();
        this.d = v;
        this.g = context.getApplicationContext();
        uwg x = fxg.x();
        x.b();
        fxg.v((fxg) x.b);
        if (v != null) {
            x.b();
            fxg.w((fxg) x.b, v);
        }
        String packageName = this.g.getPackageName();
        x.b();
        fxg.t((fxg) x.b, packageName);
        x.b();
        fxg.q((fxg) x.b, nextLong);
        x.b();
        fxg.u((fxg) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        fxg.n((fxg) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            fxg.o((fxg) x.b, i2);
        } catch (Throwable th) {
            vsf.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new l8b(this.g, (fxg) x.a());
        if (vk0Var == null) {
            vsf.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new xk0(this.g, vk0Var, this.h);
        this.x = ju7Var;
        this.y = false;
        this.g.getPackageName();
    }

    public static Future f(Callable callable, long j, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future submit = executorService.submit(callable);
            handler.postDelayed(new z15(submit, runnable, (byte) 17), (long) (j * 0.95d));
            return submit;
        } catch (Exception e) {
            vsf.i("BillingClient", "Async task throws exception!", e);
            return null;
        }
    }

    public static void p(nk0 nk0Var, int i) {
        xk0 xk0Var;
        if (i == 0) {
            synchronized (nk0Var.a) {
                if (nk0Var.b == 3) {
                    return;
                }
                nk0Var.k(2);
                if (nk0Var.f != null) {
                    xk0Var = nk0Var.f;
                } else {
                    xk0Var = null;
                }
                if (xk0Var != null) {
                    boolean z = nk0Var.u;
                    IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
                    IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
                    intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
                    xk0Var.b = z;
                    Context context = (Context) xk0Var.a;
                    ((zmh) xk0Var.f).a(context, intentFilter2);
                    boolean z2 = xk0Var.b;
                    zmh zmhVar = (zmh) xk0Var.e;
                    if (z2) {
                        zmhVar.b(context, intentFilter);
                        return;
                    } else {
                        zmhVar.a(context, intentFilter);
                        return;
                    }
                }
                return;
            }
        }
        nk0Var.k(0);
    }

    public static boolean q(nk0 nk0Var) {
        boolean z;
        synchronized (nk0Var.a) {
            z = true;
            if (nk0Var.b != 1) {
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

    public final void A(int i, yk0 yk0Var, long j, boolean z) {
        try {
            int i2 = xuf.a;
            this.h.L(xuf.b(i, 2, yk0Var, null, xvg.BROADCAST_ACTION_UNSPECIFIED), this.l, j, z);
        } catch (Throwable th) {
            vsf.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void B(int i, yk0 yk0Var, String str, long j, boolean z) {
        try {
            int i2 = xuf.a;
            this.h.L(xuf.b(i, 2, yk0Var, str, xvg.BROADCAST_ACTION_UNSPECIFIED), this.l, j, z);
        } catch (Throwable th) {
            vsf.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void C(yk0 yk0Var) {
        if (Thread.interrupted()) {
            return;
        }
        this.e.post(new sxf(this, yk0Var, (byte) 14));
    }

    public void a(dy2 dy2Var, ey2 ey2Var) {
        if (f(new ugf(this, ey2Var, dy2Var, (byte) 1), 30000L, new sxf(this, ey2Var, dy2Var), r(), e()) == null) {
            yk0 u = u();
            x(25, 4, u);
            ey2Var.e(u);
        }
    }

    public defpackage.yk0 b(android.app.Activity r30, final defpackage.xk0 r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nk0.b(android.app.Activity, xk0):yk0");
    }

    public void c(zl8 zl8Var, tg0 tg0Var) {
        if (f(new ugf(this, tg0Var, zl8Var, (byte) 2), 30000L, new z15(this, tg0Var, (byte) 18), r(), e()) == null) {
            yk0 u = u();
            x(25, 7, u);
            qqf qqfVar = crf.b;
            ((uk0) tg0Var.b).b(u, ltf.e);
        }
    }

    public void d(vk0 vk0Var) {
        l(vk0Var);
    }

    public final synchronized ExecutorService e() {
        ExecutorService executorService;
        executorService = this.z;
        if (executorService == null) {
            executorService = Executors.newFixedThreadPool(vsf.a, new f68(this));
            this.z = executorService;
        }
        return executorService;
    }

    public final void g(ey2 ey2Var, String str, yk0 yk0Var, int i, String str2, Exception exc) {
        vsf.i("BillingClient", str2, exc);
        z(i, 4, yk0Var, xuf.a(exc));
        ey2Var.e(yk0Var);
    }

    public final void h(zsg zsgVar) {
        try {
            l8b l8bVar = this.h;
            int i = this.l;
            l8bVar.getClass();
            uwg uwgVar = (uwg) ((fxg) l8bVar.b).g();
            uwgVar.b();
            fxg.p((fxg) uwgVar.b, i);
            l8bVar.b = (fxg) uwgVar.a();
            l8bVar.I(zsgVar);
        } catch (Throwable th) {
            vsf.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void i(ztg ztgVar) {
        try {
            l8b l8bVar = this.h;
            int i = this.l;
            l8bVar.getClass();
            uwg uwgVar = (uwg) ((fxg) l8bVar.b).g();
            uwgVar.b();
            fxg.p((fxg) uwgVar.b, i);
            fxg fxgVar = (fxg) uwgVar.a();
            l8bVar.b = fxgVar;
            l8bVar.R(ztgVar, fxgVar);
        } catch (Throwable th) {
            vsf.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void j(int i, yk0 yk0Var) {
        try {
            int i2 = xuf.a;
            nsg nsgVar = (nsg) xuf.b(i, 6, yk0Var, null, xvg.BROADCAST_ACTION_UNSPECIFIED).g();
            p2h r = x2h.r();
            r.c(false);
            r.d();
            nsgVar.d(r);
            h((zsg) nsgVar.a());
        } catch (Throwable th) {
            vsf.i("BillingClient", "Unable to log.", th);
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
            vsf.g("BillingClient", "Setting clientState from " + str + " to " + str2);
            this.b = i;
        }
    }

    public final void l(ok0 ok0Var) {
        int i;
        yk0 yk0Var;
        yk0 yk0Var2;
        synchronized (this.a) {
            if (o()) {
                yk0Var = t();
            } else {
                if (this.b == 1) {
                    vsf.h("BillingClient", "Client is already in the process of connecting to billing service.");
                    yk0Var2 = pvf.c;
                    j(37, yk0Var2);
                } else if (this.b == 3) {
                    vsf.h("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                    yk0Var2 = pvf.h;
                    j(38, yk0Var2);
                } else {
                    k(1);
                    m();
                    vsf.g("BillingClient", "Starting in-app billing setup.");
                    this.j = new uof(this, ok0Var);
                    gpf gpfVar = this.j.b;
                    gpfVar.c = 0L;
                    gpfVar.b = false;
                    gpfVar.a();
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
                                        yk0Var = t();
                                    } else if (this.b != 1) {
                                        vsf.h("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                        yk0Var2 = pvf.h;
                                        j(105, yk0Var2);
                                    } else {
                                        uof uofVar = this.j;
                                        if (this.g.bindService(intent2, uofVar, 1)) {
                                            vsf.g("BillingClient", "Service was bonded successfully.");
                                            yk0Var = null;
                                        } else {
                                            vsf.h("BillingClient", "Connection to Billing service is blocked.");
                                            i = 39;
                                        }
                                    }
                                }
                            } else {
                                vsf.h("BillingClient", "The device doesn't have valid Play Store.");
                            }
                        } else {
                            vsf.h("BillingClient", "The device doesn't have valid Play Store.");
                        }
                    } else {
                        i = 41;
                    }
                    k(0);
                    vsf.g("BillingClient", "Billing service unavailable on device.");
                    yk0 yk0Var3 = pvf.a;
                    j(i, yk0Var3);
                    yk0Var = yk0Var3;
                }
                yk0Var = yk0Var2;
            }
        }
        if (yk0Var != null) {
            ok0Var.a(yk0Var);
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
        nmf nmfVar = this.B;
        if (nmfVar != null) {
            long a = nmfVar.a();
            long j = 30000;
            int i = 1;
            long j2 = 30000;
            while (i <= 3) {
                try {
                } catch (Exception e) {
                    if (e instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    vsf.i("BillingClient", "Error during reconnection attempt: ", e);
                }
                if (Math.max(0L, j2) <= 0) {
                    vsf.h("BillingClient", "No time remaining for reconnection attempt.");
                    return o();
                }
                vsf.g("BillingClient", "Already connected or not opted into auto reconnection.");
                yk0 yk0Var = pvf.g;
                timeUnit.getClass();
                int i2 = yk0Var.a;
                if (i2 == 0) {
                    vsf.g("BillingClient", "Reconnection succeeded with result: " + i2);
                    return o();
                }
                vsf.h("BillingClient", "Reconnection failed with result: " + i2);
                j2 = j - (((nmfVar.a() - a) + 0) / 1000000);
                long j3 = j;
                long pow = ((long) Math.pow(2.0d, i - 1)) * 1000;
                if (j2 < pow) {
                    vsf.h("BillingClient", "Reconnection failed due to timeout limit reached.");
                    return o();
                }
                if (i < 3 && pow > 0) {
                    try {
                        Thread.sleep(pow);
                        j2 = j3 - (((nmfVar.a() - a) + 0) / 1000000);
                    } catch (InterruptedException e2) {
                        Thread.currentThread().interrupt();
                        vsf.i("BillingClient", "Error sleeping during reconnection attempt: ", e2);
                    }
                }
                i++;
                j = j3;
            }
            vsf.h("BillingClient", "Max retries reached.");
            return o();
        }
        yaf.i("ticker");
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

    public final jr s(yk0 yk0Var, int i, String str, Exception exc) {
        vsf.i("BillingClient", str, exc);
        z(i, 7, yk0Var, xuf.a(exc));
        return new jr(yk0Var.a, yk0Var.c, new ArrayList(), new ArrayList());
    }

    public final yk0 t() {
        vsf.g("BillingClient", "Service connection is valid. No need to re-initialize.");
        htg s = ztg.s();
        s.b();
        ztg.r((ztg) s.b, 6);
        p2h r = x2h.r();
        r.b();
        x2h.q((x2h) r.b);
        r.c(false);
        r.d();
        s.b();
        ztg.q((ztg) s.b, (x2h) r.a());
        i((ztg) s.a());
        return pvf.g;
    }

    public final yk0 u() {
        int[] iArr = {0, 3};
        synchronized (this.a) {
            for (int i = 0; i < 2; i++) {
                if (this.b == iArr[i]) {
                    return pvf.h;
                }
            }
            return pvf.f;
        }
    }

    public final l8b w(yk0 yk0Var, int i, String str, Exception exc) {
        z(i, 9, yk0Var, xuf.a(exc));
        vsf.i("BillingClient", str, exc);
        return new l8b(yk0Var, null, false, (byte) 21);
    }

    public final void x(int i, int i2, yk0 yk0Var) {
        try {
            int i3 = xuf.a;
            h(xuf.b(i, i2, yk0Var, null, xvg.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            vsf.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void y(int i, yk0 yk0Var, long j) {
        try {
            int i2 = xuf.a;
            this.h.J(xuf.b(i, 2, yk0Var, null, xvg.BROADCAST_ACTION_UNSPECIFIED), this.l, j);
        } catch (Throwable th) {
            vsf.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void z(int i, int i2, yk0 yk0Var, String str) {
        try {
            int i3 = xuf.a;
            h(xuf.b(i, i2, yk0Var, str, xvg.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            vsf.i("BillingClient", "Unable to log.", th);
        }
    }

    public nk0(ju7 ju7Var, Context context, ml mlVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = bnf.a;
        this.c = "8.0.0";
        String v = v();
        this.d = v;
        this.g = context.getApplicationContext();
        uwg x = fxg.x();
        x.b();
        fxg.v((fxg) x.b);
        if (v != null) {
            x.b();
            fxg.w((fxg) x.b, v);
        }
        String packageName = this.g.getPackageName();
        x.b();
        fxg.t((fxg) x.b, packageName);
        x.b();
        fxg.q((fxg) x.b, nextLong);
        x.b();
        fxg.u((fxg) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        fxg.n((fxg) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            fxg.o((fxg) x.b, i2);
        } catch (Throwable th) {
            vsf.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new l8b(this.g, (fxg) x.a());
        vsf.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f = new xk0(this.g, null, this.h);
        this.x = ju7Var;
        this.g.getPackageName();
    }
}
