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
public class ej0 {
    public final Long A;
    public final std B;
    public final String c;
    public final String d;
    public volatile oj0 f;
    public final Context g;
    public final zob h;
    public volatile jrd i;
    public volatile bwd j;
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
    public final gpe x;
    public final boolean y;
    public ExecutorService z;
    public final Object a = new Object();
    public volatile byte b = 0;
    public final Handler e = new Handler(Looper.getMainLooper());
    public int l = 0;

    public ej0(gpe gpeVar, Context context, mj0 mj0Var, nk nkVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = gud.a;
        this.c = "8.0.0";
        String v = v();
        this.d = v;
        this.g = context.getApplicationContext();
        c4f x = n4f.x();
        x.b();
        n4f.v((n4f) x.b);
        if (v != null) {
            x.b();
            n4f.w((n4f) x.b, v);
        }
        String packageName = this.g.getPackageName();
        x.b();
        n4f.t((n4f) x.b, packageName);
        x.b();
        n4f.q((n4f) x.b, nextLong);
        x.b();
        n4f.u((n4f) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        n4f.n((n4f) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            n4f.o((n4f) x.b, i2);
        } catch (Throwable th) {
            d0e.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new zob(this.g, (n4f) x.a());
        if (mj0Var == null) {
            d0e.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new oj0(this.g, mj0Var, this.h);
        this.x = gpeVar;
        this.y = false;
        this.g.getPackageName();
    }

    public static Future f(Callable callable, long j, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future submit = executorService.submit(callable);
            handler.postDelayed(new y4e(submit, runnable, (byte) 14), (long) (j * 0.95d));
            return submit;
        } catch (Exception e) {
            d0e.i("BillingClient", "Async task throws exception!", e);
            return null;
        }
    }

    public static void p(ej0 ej0Var, int i) {
        oj0 oj0Var;
        if (i == 0) {
            synchronized (ej0Var.a) {
                if (ej0Var.b == 3) {
                    return;
                }
                ej0Var.k(2);
                if (ej0Var.f != null) {
                    oj0Var = ej0Var.f;
                } else {
                    oj0Var = null;
                }
                if (oj0Var != null) {
                    boolean z = ej0Var.u;
                    IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
                    IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
                    intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
                    oj0Var.b = z;
                    Context context = (Context) oj0Var.a;
                    ((juf) oj0Var.f).a(context, intentFilter2);
                    boolean z2 = oj0Var.b;
                    juf jufVar = (juf) oj0Var.e;
                    if (z2) {
                        jufVar.b(context, intentFilter);
                        return;
                    } else {
                        jufVar.a(context, intentFilter);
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

    public static String v() {
        try {
            return (String) Class.forName("com.android.billingclient.ktx.BuildConfig").getField("VERSION_NAME").get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    public final void A(int i, pj0 pj0Var, long j, boolean z) {
        try {
            int i2 = e2e.a;
            this.h.G(e2e.b(i, 2, pj0Var, null, f3f.BROADCAST_ACTION_UNSPECIFIED), this.l, j, z);
        } catch (Throwable th) {
            d0e.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void B(int i, pj0 pj0Var, String str, long j, boolean z) {
        try {
            int i2 = e2e.a;
            this.h.G(e2e.b(i, 2, pj0Var, str, f3f.BROADCAST_ACTION_UNSPECIFIED), this.l, j, z);
        } catch (Throwable th) {
            d0e.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void C(pj0 pj0Var) {
        if (Thread.interrupted()) {
            return;
        }
        this.e.post(new dx4(this, pj0Var, (byte) 16));
    }

    public void a(aw2 aw2Var, bw2 bw2Var) {
        if (f(new tnd(this, bw2Var, aw2Var, (byte) 1), 30000L, new dx4(this, bw2Var, aw2Var), r(), e()) == null) {
            pj0 u = u();
            x(25, 4, u);
            bw2Var.d(u);
        }
    }

    public defpackage.pj0 b(android.app.Activity r30, final defpackage.oj0 r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ej0.b(android.app.Activity, oj0):pj0");
    }

    public void c(en4 en4Var, mh0 mh0Var) {
        if (f(new tnd(this, mh0Var, en4Var, (byte) 2), 30000L, new y4e(this, mh0Var, (byte) 15), r(), e()) == null) {
            pj0 u = u();
            x(25, 7, u);
            xxd xxdVar = jyd.b;
            ((lj0) mh0Var.b).b(u, t0e.e);
        }
    }

    public void d(mj0 mj0Var) {
        l(mj0Var);
    }

    public final synchronized ExecutorService e() {
        ExecutorService executorService;
        executorService = this.z;
        if (executorService == null) {
            executorService = Executors.newFixedThreadPool(d0e.a, new xz7(this));
            this.z = executorService;
        }
        return executorService;
    }

    public final void g(bw2 bw2Var, String str, pj0 pj0Var, int i, String str2, Exception exc) {
        d0e.i("BillingClient", str2, exc);
        z(i, 4, pj0Var, e2e.a(exc));
        bw2Var.d(pj0Var);
    }

    public final void h(h0f h0fVar) {
        try {
            zob zobVar = this.h;
            int i = this.l;
            zobVar.getClass();
            c4f c4fVar = (c4f) ((n4f) zobVar.b).g();
            c4fVar.b();
            n4f.p((n4f) c4fVar.b, i);
            zobVar.b = (n4f) c4fVar.a();
            zobVar.D(h0fVar);
        } catch (Throwable th) {
            d0e.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void i(h1f h1fVar) {
        try {
            zob zobVar = this.h;
            int i = this.l;
            zobVar.getClass();
            c4f c4fVar = (c4f) ((n4f) zobVar.b).g();
            c4fVar.b();
            n4f.p((n4f) c4fVar.b, i);
            n4f n4fVar = (n4f) c4fVar.a();
            zobVar.b = n4fVar;
            zobVar.L(h1fVar, n4fVar);
        } catch (Throwable th) {
            d0e.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void j(int i, pj0 pj0Var) {
        try {
            int i2 = e2e.a;
            vze vzeVar = (vze) e2e.b(i, 6, pj0Var, null, f3f.BROADCAST_ACTION_UNSPECIFIED).g();
            x9f r = faf.r();
            r.c(false);
            r.d();
            vzeVar.d(r);
            h((h0f) vzeVar.a());
        } catch (Throwable th) {
            d0e.i("BillingClient", "Unable to log.", th);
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
            d0e.g("BillingClient", "Setting clientState from " + str + " to " + str2);
            this.b = i;
        }
    }

    public final void l(fj0 fj0Var) {
        int i;
        pj0 pj0Var;
        pj0 pj0Var2;
        synchronized (this.a) {
            if (o()) {
                pj0Var = t();
            } else {
                if (this.b == 1) {
                    d0e.h("BillingClient", "Client is already in the process of connecting to billing service.");
                    pj0Var2 = w2e.c;
                    j(37, pj0Var2);
                } else if (this.b == 3) {
                    d0e.h("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                    pj0Var2 = w2e.h;
                    j(38, pj0Var2);
                } else {
                    k(1);
                    m();
                    d0e.g("BillingClient", "Starting in-app billing setup.");
                    this.j = new bwd(this, fj0Var);
                    nwd nwdVar = this.j.b;
                    nwdVar.c = 0L;
                    nwdVar.b = false;
                    nwdVar.a();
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
                                        pj0Var = t();
                                    } else if (this.b != 1) {
                                        d0e.h("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                        pj0Var2 = w2e.h;
                                        j(105, pj0Var2);
                                    } else {
                                        bwd bwdVar = this.j;
                                        if (this.g.bindService(intent2, bwdVar, 1)) {
                                            d0e.g("BillingClient", "Service was bonded successfully.");
                                            pj0Var = null;
                                        } else {
                                            d0e.h("BillingClient", "Connection to Billing service is blocked.");
                                            i = 39;
                                        }
                                    }
                                }
                            } else {
                                d0e.h("BillingClient", "The device doesn't have valid Play Store.");
                            }
                        } else {
                            d0e.h("BillingClient", "The device doesn't have valid Play Store.");
                        }
                    } else {
                        i = 41;
                    }
                    k(0);
                    d0e.g("BillingClient", "Billing service unavailable on device.");
                    pj0 pj0Var3 = w2e.a;
                    j(i, pj0Var3);
                    pj0Var = pj0Var3;
                }
                pj0Var = pj0Var2;
            }
        }
        if (pj0Var != null) {
            fj0Var.a(pj0Var);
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
        std stdVar = this.B;
        if (stdVar != null) {
            long a = stdVar.a();
            long j = 30000;
            int i = 1;
            long j2 = 30000;
            while (i <= 3) {
                try {
                } catch (Exception e) {
                    if (e instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    d0e.i("BillingClient", "Error during reconnection attempt: ", e);
                }
                if (Math.max(0L, j2) <= 0) {
                    d0e.h("BillingClient", "No time remaining for reconnection attempt.");
                    return o();
                }
                d0e.g("BillingClient", "Already connected or not opted into auto reconnection.");
                pj0 pj0Var = w2e.g;
                timeUnit.getClass();
                int i2 = pj0Var.a;
                if (i2 == 0) {
                    d0e.g("BillingClient", "Reconnection succeeded with result: " + i2);
                    return o();
                }
                d0e.h("BillingClient", "Reconnection failed with result: " + i2);
                j2 = j - (((stdVar.a() - a) + 0) / 1000000);
                long j3 = j;
                long pow = ((long) Math.pow(2.0d, i - 1)) * 1000;
                if (j2 < pow) {
                    d0e.h("BillingClient", "Reconnection failed due to timeout limit reached.");
                    return o();
                }
                if (i < 3 && pow > 0) {
                    try {
                        Thread.sleep(pow);
                        j2 = j3 - (((stdVar.a() - a) + 0) / 1000000);
                    } catch (InterruptedException e2) {
                        Thread.currentThread().interrupt();
                        d0e.i("BillingClient", "Error sleeping during reconnection attempt: ", e2);
                    }
                }
                i++;
                j = j3;
            }
            d0e.h("BillingClient", "Max retries reached.");
            return o();
        }
        hed.f("ticker");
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

    public final kq s(pj0 pj0Var, int i, String str, Exception exc) {
        d0e.i("BillingClient", str, exc);
        z(i, 7, pj0Var, e2e.a(exc));
        return new kq(pj0Var.a, pj0Var.c, new ArrayList(), new ArrayList());
    }

    public final pj0 t() {
        d0e.g("BillingClient", "Service connection is valid. No need to re-initialize.");
        p0f s = h1f.s();
        s.b();
        h1f.r((h1f) s.b, 6);
        x9f r = faf.r();
        r.b();
        faf.q((faf) r.b);
        r.c(false);
        r.d();
        s.b();
        h1f.q((h1f) s.b, (faf) r.a());
        i((h1f) s.a());
        return w2e.g;
    }

    public final pj0 u() {
        int[] iArr = {0, 3};
        synchronized (this.a) {
            for (int i = 0; i < 2; i++) {
                if (this.b == iArr[i]) {
                    return w2e.h;
                }
            }
            return w2e.f;
        }
    }

    public final zob w(pj0 pj0Var, int i, String str, Exception exc) {
        z(i, 9, pj0Var, e2e.a(exc));
        d0e.i("BillingClient", str, exc);
        return new zob(pj0Var, null, (byte) 18);
    }

    public final void x(int i, int i2, pj0 pj0Var) {
        try {
            int i3 = e2e.a;
            h(e2e.b(i, i2, pj0Var, null, f3f.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            d0e.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void y(int i, pj0 pj0Var, long j) {
        try {
            int i2 = e2e.a;
            this.h.E(e2e.b(i, 2, pj0Var, null, f3f.BROADCAST_ACTION_UNSPECIFIED), this.l, j);
        } catch (Throwable th) {
            d0e.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void z(int i, int i2, pj0 pj0Var, String str) {
        try {
            int i3 = e2e.a;
            h(e2e.b(i, i2, pj0Var, str, f3f.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            d0e.i("BillingClient", "Unable to log.", th);
        }
    }

    public ej0(gpe gpeVar, Context context, nk nkVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = gud.a;
        this.c = "8.0.0";
        String v = v();
        this.d = v;
        this.g = context.getApplicationContext();
        c4f x = n4f.x();
        x.b();
        n4f.v((n4f) x.b);
        if (v != null) {
            x.b();
            n4f.w((n4f) x.b, v);
        }
        String packageName = this.g.getPackageName();
        x.b();
        n4f.t((n4f) x.b, packageName);
        x.b();
        n4f.q((n4f) x.b, nextLong);
        x.b();
        n4f.u((n4f) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        n4f.n((n4f) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            n4f.o((n4f) x.b, i2);
        } catch (Throwable th) {
            d0e.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new zob(this.g, (n4f) x.a());
        d0e.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f = new oj0(this.g, null, this.h);
        this.x = gpeVar;
        this.g.getPackageName();
    }
}
