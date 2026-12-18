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
public class qj0 {
    public final Long A;
    public final s0e B;
    public final String c;
    public final String d;
    public volatile ak0 f;
    public final Context g;
    public final iga h;
    public volatile lyd i;
    public volatile y2e j;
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
    public final bt7 x;
    public final boolean y;
    public ExecutorService z;
    public final Object a = new Object();
    public volatile byte b = 0;
    public final Handler e = new Handler(Looper.getMainLooper());
    public int l = 0;

    public qj0(bt7 bt7Var, Context context, yj0 yj0Var, ok okVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = g1e.a;
        this.c = "8.0.0";
        String v = v();
        this.d = v;
        this.g = context.getApplicationContext();
        bbf x = mbf.x();
        x.b();
        mbf.v((mbf) x.b);
        if (v != null) {
            x.b();
            mbf.w((mbf) x.b, v);
        }
        String packageName = this.g.getPackageName();
        x.b();
        mbf.t((mbf) x.b, packageName);
        x.b();
        mbf.q((mbf) x.b, nextLong);
        x.b();
        mbf.u((mbf) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        mbf.n((mbf) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            mbf.o((mbf) x.b, i2);
        } catch (Throwable th) {
            z6e.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new iga(this.g, (mbf) x.a());
        if (yj0Var == null) {
            z6e.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new ak0(this.g, yj0Var, this.h);
        this.x = bt7Var;
        this.y = false;
        this.g.getPackageName();
    }

    public static Future f(Callable callable, long j, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future submit = executorService.submit(callable);
            handler.postDelayed(new a15(submit, runnable, (byte) 17), (long) (j * 0.95d));
            return submit;
        } catch (Exception e) {
            z6e.i("BillingClient", "Async task throws exception!", e);
            return null;
        }
    }

    public static void p(qj0 qj0Var, int i) {
        ak0 ak0Var;
        if (i == 0) {
            synchronized (qj0Var.a) {
                if (qj0Var.b == 3) {
                    return;
                }
                qj0Var.k(2);
                if (qj0Var.f != null) {
                    ak0Var = qj0Var.f;
                } else {
                    ak0Var = null;
                }
                if (ak0Var != null) {
                    boolean z = qj0Var.u;
                    IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
                    IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
                    intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
                    ak0Var.b = z;
                    Context context = (Context) ak0Var.a;
                    ((h1g) ak0Var.f).a(context, intentFilter2);
                    boolean z2 = ak0Var.b;
                    h1g h1gVar = (h1g) ak0Var.e;
                    if (z2) {
                        h1gVar.b(context, intentFilter);
                        return;
                    } else {
                        h1gVar.a(context, intentFilter);
                        return;
                    }
                }
                return;
            }
        }
        qj0Var.k(0);
    }

    public static boolean q(qj0 qj0Var) {
        boolean z;
        synchronized (qj0Var.a) {
            z = true;
            if (qj0Var.b != 1) {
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

    public final void A(int i, bk0 bk0Var, long j, boolean z) {
        try {
            int i2 = a9e.a;
            this.h.T(a9e.b(i, 2, bk0Var, null, eaf.BROADCAST_ACTION_UNSPECIFIED), this.l, j, z);
        } catch (Throwable th) {
            z6e.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void B(int i, bk0 bk0Var, String str, long j, boolean z) {
        try {
            int i2 = a9e.a;
            this.h.T(a9e.b(i, 2, bk0Var, str, eaf.BROADCAST_ACTION_UNSPECIFIED), this.l, j, z);
        } catch (Throwable th) {
            z6e.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void C(bk0 bk0Var) {
        if (Thread.interrupted()) {
            return;
        }
        this.e.post(new vbe(this, bk0Var, (byte) 14));
    }

    public void a(ix2 ix2Var, jx2 jx2Var) {
        if (f(new zud(this, jx2Var, ix2Var, (byte) 1), 30000L, new vbe(this, jx2Var, ix2Var), r(), e()) == null) {
            bk0 u = u();
            x(25, 4, u);
            jx2Var.d(u);
        }
    }

    public defpackage.bk0 b(android.app.Activity r30, final defpackage.ak0 r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qj0.b(android.app.Activity, ak0):bk0");
    }

    public void c(d99 d99Var, xh0 xh0Var) {
        if (f(new zud(this, xh0Var, d99Var, (byte) 2), 30000L, new a15(this, xh0Var, (byte) 18), r(), e()) == null) {
            bk0 u = u();
            x(25, 7, u);
            u4e u4eVar = g5e.b;
            ((xj0) xh0Var.b).b(u, p7e.e);
        }
    }

    public void d(yj0 yj0Var) {
        l(yj0Var);
    }

    public final synchronized ExecutorService e() {
        ExecutorService executorService;
        executorService = this.z;
        if (executorService == null) {
            executorService = Executors.newFixedThreadPool(z6e.a, new v48(this));
            this.z = executorService;
        }
        return executorService;
    }

    public final void g(jx2 jx2Var, String str, bk0 bk0Var, int i, String str2, Exception exc) {
        z6e.i("BillingClient", str2, exc);
        z(i, 4, bk0Var, a9e.a(exc));
        jx2Var.d(bk0Var);
    }

    public final void h(g7f g7fVar) {
        try {
            iga igaVar = this.h;
            int i = this.l;
            igaVar.getClass();
            bbf bbfVar = (bbf) ((mbf) igaVar.b).g();
            bbfVar.b();
            mbf.p((mbf) bbfVar.b, i);
            igaVar.b = (mbf) bbfVar.a();
            igaVar.Q(g7fVar);
        } catch (Throwable th) {
            z6e.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void i(g8f g8fVar) {
        try {
            iga igaVar = this.h;
            int i = this.l;
            igaVar.getClass();
            bbf bbfVar = (bbf) ((mbf) igaVar.b).g();
            bbfVar.b();
            mbf.p((mbf) bbfVar.b, i);
            mbf mbfVar = (mbf) bbfVar.a();
            igaVar.b = mbfVar;
            igaVar.Y(g8fVar, mbfVar);
        } catch (Throwable th) {
            z6e.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void j(int i, bk0 bk0Var) {
        try {
            int i2 = a9e.a;
            u6f u6fVar = (u6f) a9e.b(i, 6, bk0Var, null, eaf.BROADCAST_ACTION_UNSPECIFIED).g();
            wgf r = ehf.r();
            r.c(false);
            r.d();
            u6fVar.d(r);
            h((g7f) u6fVar.a());
        } catch (Throwable th) {
            z6e.i("BillingClient", "Unable to log.", th);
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
            z6e.g("BillingClient", "Setting clientState from " + str + " to " + str2);
            this.b = i;
        }
    }

    public final void l(rj0 rj0Var) {
        int i;
        bk0 bk0Var;
        bk0 bk0Var2;
        synchronized (this.a) {
            if (o()) {
                bk0Var = t();
            } else {
                if (this.b == 1) {
                    z6e.h("BillingClient", "Client is already in the process of connecting to billing service.");
                    bk0Var2 = s9e.c;
                    j(37, bk0Var2);
                } else if (this.b == 3) {
                    z6e.h("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                    bk0Var2 = s9e.h;
                    j(38, bk0Var2);
                } else {
                    k(1);
                    m();
                    z6e.g("BillingClient", "Starting in-app billing setup.");
                    this.j = new y2e(this, rj0Var);
                    k3e k3eVar = this.j.b;
                    k3eVar.c = 0L;
                    k3eVar.b = false;
                    k3eVar.a();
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
                                        bk0Var = t();
                                    } else if (this.b != 1) {
                                        z6e.h("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                        bk0Var2 = s9e.h;
                                        j(105, bk0Var2);
                                    } else {
                                        y2e y2eVar = this.j;
                                        if (this.g.bindService(intent2, y2eVar, 1)) {
                                            z6e.g("BillingClient", "Service was bonded successfully.");
                                            bk0Var = null;
                                        } else {
                                            z6e.h("BillingClient", "Connection to Billing service is blocked.");
                                            i = 39;
                                        }
                                    }
                                }
                            } else {
                                z6e.h("BillingClient", "The device doesn't have valid Play Store.");
                            }
                        } else {
                            z6e.h("BillingClient", "The device doesn't have valid Play Store.");
                        }
                    } else {
                        i = 41;
                    }
                    k(0);
                    z6e.g("BillingClient", "Billing service unavailable on device.");
                    bk0 bk0Var3 = s9e.a;
                    j(i, bk0Var3);
                    bk0Var = bk0Var3;
                }
                bk0Var = bk0Var2;
            }
        }
        if (bk0Var != null) {
            rj0Var.a(bk0Var);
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
        s0e s0eVar = this.B;
        if (s0eVar != null) {
            long a = s0eVar.a();
            long j = 30000;
            int i = 1;
            long j2 = 30000;
            while (i <= 3) {
                try {
                } catch (Exception e) {
                    if (e instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    z6e.i("BillingClient", "Error during reconnection attempt: ", e);
                }
                if (Math.max(0L, j2) <= 0) {
                    z6e.h("BillingClient", "No time remaining for reconnection attempt.");
                    return o();
                }
                z6e.g("BillingClient", "Already connected or not opted into auto reconnection.");
                bk0 bk0Var = s9e.g;
                timeUnit.getClass();
                int i2 = bk0Var.a;
                if (i2 == 0) {
                    z6e.g("BillingClient", "Reconnection succeeded with result: " + i2);
                    return o();
                }
                z6e.h("BillingClient", "Reconnection failed with result: " + i2);
                j2 = j - (((s0eVar.a() - a) + 0) / 1000000);
                long j3 = j;
                long pow = ((long) Math.pow(2.0d, i - 1)) * 1000;
                if (j2 < pow) {
                    z6e.h("BillingClient", "Reconnection failed due to timeout limit reached.");
                    return o();
                }
                if (i < 3 && pow > 0) {
                    try {
                        Thread.sleep(pow);
                        j2 = j3 - (((s0eVar.a() - a) + 0) / 1000000);
                    } catch (InterruptedException e2) {
                        Thread.currentThread().interrupt();
                        z6e.i("BillingClient", "Error sleeping during reconnection attempt: ", e2);
                    }
                }
                i++;
                j = j3;
            }
            z6e.h("BillingClient", "Max retries reached.");
            return o();
        }
        ild.c("ticker");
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

    public final lq s(bk0 bk0Var, int i, String str, Exception exc) {
        z6e.i("BillingClient", str, exc);
        z(i, 7, bk0Var, a9e.a(exc));
        return new lq(bk0Var.a, bk0Var.c, new ArrayList(), new ArrayList());
    }

    public final bk0 t() {
        z6e.g("BillingClient", "Service connection is valid. No need to re-initialize.");
        o7f s = g8f.s();
        s.b();
        g8f.r((g8f) s.b, 6);
        wgf r = ehf.r();
        r.b();
        ehf.q((ehf) r.b);
        r.c(false);
        r.d();
        s.b();
        g8f.q((g8f) s.b, (ehf) r.a());
        i((g8f) s.a());
        return s9e.g;
    }

    public final bk0 u() {
        int[] iArr = {0, 3};
        synchronized (this.a) {
            for (int i = 0; i < 2; i++) {
                if (this.b == iArr[i]) {
                    return s9e.h;
                }
            }
            return s9e.f;
        }
    }

    public final iga w(bk0 bk0Var, int i, String str, Exception exc) {
        z(i, 9, bk0Var, a9e.a(exc));
        z6e.i("BillingClient", str, exc);
        return new iga(bk0Var, null, false, (byte) 24);
    }

    public final void x(int i, int i2, bk0 bk0Var) {
        try {
            int i3 = a9e.a;
            h(a9e.b(i, i2, bk0Var, null, eaf.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            z6e.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void y(int i, bk0 bk0Var, long j) {
        try {
            int i2 = a9e.a;
            this.h.R(a9e.b(i, 2, bk0Var, null, eaf.BROADCAST_ACTION_UNSPECIFIED), this.l, j);
        } catch (Throwable th) {
            z6e.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void z(int i, int i2, bk0 bk0Var, String str) {
        try {
            int i3 = a9e.a;
            h(a9e.b(i, i2, bk0Var, str, eaf.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            z6e.i("BillingClient", "Unable to log.", th);
        }
    }

    public qj0(bt7 bt7Var, Context context, ok okVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = g1e.a;
        this.c = "8.0.0";
        String v = v();
        this.d = v;
        this.g = context.getApplicationContext();
        bbf x = mbf.x();
        x.b();
        mbf.v((mbf) x.b);
        if (v != null) {
            x.b();
            mbf.w((mbf) x.b, v);
        }
        String packageName = this.g.getPackageName();
        x.b();
        mbf.t((mbf) x.b, packageName);
        x.b();
        mbf.q((mbf) x.b, nextLong);
        x.b();
        mbf.u((mbf) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        mbf.n((mbf) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            mbf.o((mbf) x.b, i2);
        } catch (Throwable th) {
            z6e.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new iga(this.g, (mbf) x.a());
        z6e.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f = new ak0(this.g, null, this.h);
        this.x = bt7Var;
        this.g.getPackageName();
    }
}
