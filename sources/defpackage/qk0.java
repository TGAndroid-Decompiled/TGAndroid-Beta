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
public class qk0 {
    public final Long A;
    public final g3e B;
    public final String c;
    public final String d;
    public volatile al0 f;
    public final Context g;
    public final s8b h;
    public volatile z0e i;
    public volatile n5e j;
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
    public final nu7 x;
    public final boolean y;
    public ExecutorService z;
    public final Object a = new Object();
    public volatile byte b = 0;
    public final Handler e = new Handler(Looper.getMainLooper());
    public int l = 0;

    public qk0(nu7 nu7Var, Context context, yk0 yk0Var, ol olVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = u3e.a;
        this.c = "8.0.0";
        String v = v();
        this.d = v;
        this.g = context.getApplicationContext();
        odf x = zdf.x();
        x.b();
        zdf.v((zdf) x.b);
        if (v != null) {
            x.b();
            zdf.w((zdf) x.b, v);
        }
        String packageName = this.g.getPackageName();
        x.b();
        zdf.t((zdf) x.b, packageName);
        x.b();
        zdf.q((zdf) x.b, nextLong);
        x.b();
        zdf.u((zdf) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        zdf.n((zdf) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            zdf.o((zdf) x.b, i2);
        } catch (Throwable th) {
            o9e.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new s8b(this.g, (zdf) x.a());
        if (yk0Var == null) {
            o9e.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new al0(this.g, yk0Var, this.h);
        this.x = nu7Var;
        this.y = false;
        this.g.getPackageName();
    }

    public static Future f(Callable callable, long j, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future submit = executorService.submit(callable);
            handler.postDelayed(new f25(submit, runnable, (byte) 17), (long) (j * 0.95d));
            return submit;
        } catch (Exception e) {
            o9e.i("BillingClient", "Async task throws exception!", e);
            return null;
        }
    }

    public static void p(qk0 qk0Var, int i) {
        al0 al0Var;
        if (i == 0) {
            synchronized (qk0Var.a) {
                if (qk0Var.b == 3) {
                    return;
                }
                qk0Var.k(2);
                if (qk0Var.f != null) {
                    al0Var = qk0Var.f;
                } else {
                    al0Var = null;
                }
                if (al0Var != null) {
                    boolean z = qk0Var.u;
                    IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
                    IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
                    intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
                    al0Var.b = z;
                    Context context = (Context) al0Var.a;
                    ((t3g) al0Var.f).a(context, intentFilter2);
                    boolean z2 = al0Var.b;
                    t3g t3gVar = (t3g) al0Var.e;
                    if (z2) {
                        t3gVar.b(context, intentFilter);
                        return;
                    } else {
                        t3gVar.a(context, intentFilter);
                        return;
                    }
                }
                return;
            }
        }
        qk0Var.k(0);
    }

    public static boolean q(qk0 qk0Var) {
        boolean z;
        synchronized (qk0Var.a) {
            z = true;
            if (qk0Var.b != 1) {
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

    public final void A(int i, bl0 bl0Var, long j, boolean z) {
        try {
            int i2 = pbe.a;
            this.h.M(pbe.b(i, 2, bl0Var, null, rcf.BROADCAST_ACTION_UNSPECIFIED), this.l, j, z);
        } catch (Throwable th) {
            o9e.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void B(int i, bl0 bl0Var, String str, long j, boolean z) {
        try {
            int i2 = pbe.a;
            this.h.M(pbe.b(i, 2, bl0Var, str, rcf.BROADCAST_ACTION_UNSPECIFIED), this.l, j, z);
        } catch (Throwable th) {
            o9e.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void C(bl0 bl0Var) {
        if (Thread.interrupted()) {
            return;
        }
        this.e.post(new mee(this, bl0Var, (byte) 14));
    }

    public void a(ly2 ly2Var, my2 my2Var) {
        if (f(new nxd(this, my2Var, ly2Var, (byte) 1), 30000L, new mee(this, my2Var, ly2Var), r(), e()) == null) {
            bl0 u = u();
            x(25, 4, u);
            my2Var.d(u);
        }
    }

    public defpackage.bl0 b(android.app.Activity r30, final defpackage.al0 r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qk0.b(android.app.Activity, al0):bl0");
    }

    public void c(r39 r39Var, wg0 wg0Var) {
        if (f(new nxd(this, wg0Var, r39Var, (byte) 2), 30000L, new f25(this, wg0Var, (byte) 18), r(), e()) == null) {
            bl0 u = u();
            x(25, 7, u);
            j7e j7eVar = v7e.b;
            ((xk0) wg0Var.b).b(u, eae.e);
        }
    }

    public void d(yk0 yk0Var) {
        l(yk0Var);
    }

    public final synchronized ExecutorService e() {
        ExecutorService executorService;
        executorService = this.z;
        if (executorService == null) {
            executorService = Executors.newFixedThreadPool(o9e.a, new k68(this));
            this.z = executorService;
        }
        return executorService;
    }

    public final void g(my2 my2Var, String str, bl0 bl0Var, int i, String str2, Exception exc) {
        o9e.i("BillingClient", str2, exc);
        z(i, 4, bl0Var, pbe.a(exc));
        my2Var.d(bl0Var);
    }

    public final void h(t9f t9fVar) {
        try {
            s8b s8bVar = this.h;
            int i = this.l;
            s8bVar.getClass();
            odf odfVar = (odf) ((zdf) s8bVar.b).g();
            odfVar.b();
            zdf.p((zdf) odfVar.b, i);
            s8bVar.b = (zdf) odfVar.a();
            s8bVar.J(t9fVar);
        } catch (Throwable th) {
            o9e.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void i(taf tafVar) {
        try {
            s8b s8bVar = this.h;
            int i = this.l;
            s8bVar.getClass();
            odf odfVar = (odf) ((zdf) s8bVar.b).g();
            odfVar.b();
            zdf.p((zdf) odfVar.b, i);
            zdf zdfVar = (zdf) odfVar.a();
            s8bVar.b = zdfVar;
            s8bVar.R(tafVar, zdfVar);
        } catch (Throwable th) {
            o9e.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void j(int i, bl0 bl0Var) {
        try {
            int i2 = pbe.a;
            h9f h9fVar = (h9f) pbe.b(i, 6, bl0Var, null, rcf.BROADCAST_ACTION_UNSPECIFIED).g();
            jjf r = rjf.r();
            r.c(false);
            r.d();
            h9fVar.d(r);
            h((t9f) h9fVar.a());
        } catch (Throwable th) {
            o9e.i("BillingClient", "Unable to log.", th);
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
            o9e.g("BillingClient", "Setting clientState from " + str + " to " + str2);
            this.b = i;
        }
    }

    public final void l(rk0 rk0Var) {
        int i;
        bl0 bl0Var;
        bl0 bl0Var2;
        synchronized (this.a) {
            if (o()) {
                bl0Var = t();
            } else {
                if (this.b == 1) {
                    o9e.h("BillingClient", "Client is already in the process of connecting to billing service.");
                    bl0Var2 = hce.c;
                    j(37, bl0Var2);
                } else if (this.b == 3) {
                    o9e.h("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                    bl0Var2 = hce.h;
                    j(38, bl0Var2);
                } else {
                    k(1);
                    m();
                    o9e.g("BillingClient", "Starting in-app billing setup.");
                    this.j = new n5e(this, rk0Var);
                    z5e z5eVar = this.j.b;
                    z5eVar.c = 0L;
                    z5eVar.b = false;
                    z5eVar.a();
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
                                        bl0Var = t();
                                    } else if (this.b != 1) {
                                        o9e.h("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                        bl0Var2 = hce.h;
                                        j(105, bl0Var2);
                                    } else {
                                        n5e n5eVar = this.j;
                                        if (this.g.bindService(intent2, n5eVar, 1)) {
                                            o9e.g("BillingClient", "Service was bonded successfully.");
                                            bl0Var = null;
                                        } else {
                                            o9e.h("BillingClient", "Connection to Billing service is blocked.");
                                            i = 39;
                                        }
                                    }
                                }
                            } else {
                                o9e.h("BillingClient", "The device doesn't have valid Play Store.");
                            }
                        } else {
                            o9e.h("BillingClient", "The device doesn't have valid Play Store.");
                        }
                    } else {
                        i = 41;
                    }
                    k(0);
                    o9e.g("BillingClient", "Billing service unavailable on device.");
                    bl0 bl0Var3 = hce.a;
                    j(i, bl0Var3);
                    bl0Var = bl0Var3;
                }
                bl0Var = bl0Var2;
            }
        }
        if (bl0Var != null) {
            rk0Var.a(bl0Var);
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
        g3e g3eVar = this.B;
        if (g3eVar != null) {
            long a = g3eVar.a();
            long j = 30000;
            int i = 1;
            long j2 = 30000;
            while (i <= 3) {
                try {
                } catch (Exception e) {
                    if (e instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    o9e.i("BillingClient", "Error during reconnection attempt: ", e);
                }
                if (Math.max(0L, j2) <= 0) {
                    o9e.h("BillingClient", "No time remaining for reconnection attempt.");
                    return o();
                }
                o9e.g("BillingClient", "Already connected or not opted into auto reconnection.");
                bl0 bl0Var = hce.g;
                timeUnit.getClass();
                int i2 = bl0Var.a;
                if (i2 == 0) {
                    o9e.g("BillingClient", "Reconnection succeeded with result: " + i2);
                    return o();
                }
                o9e.h("BillingClient", "Reconnection failed with result: " + i2);
                j2 = j - (((g3eVar.a() - a) + 0) / 1000000);
                long j3 = j;
                long pow = ((long) Math.pow(2.0d, i - 1)) * 1000;
                if (j2 < pow) {
                    o9e.h("BillingClient", "Reconnection failed due to timeout limit reached.");
                    return o();
                }
                if (i < 3 && pow > 0) {
                    try {
                        Thread.sleep(pow);
                        j2 = j3 - (((g3eVar.a() - a) + 0) / 1000000);
                    } catch (InterruptedException e2) {
                        Thread.currentThread().interrupt();
                        o9e.i("BillingClient", "Error sleeping during reconnection attempt: ", e2);
                    }
                }
                i++;
                j = j3;
            }
            o9e.h("BillingClient", "Max retries reached.");
            return o();
        }
        uod.j("ticker");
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

    public final lr s(bl0 bl0Var, int i, String str, Exception exc) {
        o9e.i("BillingClient", str, exc);
        z(i, 7, bl0Var, pbe.a(exc));
        return new lr(bl0Var.a, bl0Var.c, new ArrayList(), new ArrayList());
    }

    public final bl0 t() {
        o9e.g("BillingClient", "Service connection is valid. No need to re-initialize.");
        baf s = taf.s();
        s.b();
        taf.r((taf) s.b, 6);
        jjf r = rjf.r();
        r.b();
        rjf.q((rjf) r.b);
        r.c(false);
        r.d();
        s.b();
        taf.q((taf) s.b, (rjf) r.a());
        i((taf) s.a());
        return hce.g;
    }

    public final bl0 u() {
        int[] iArr = {0, 3};
        synchronized (this.a) {
            for (int i = 0; i < 2; i++) {
                if (this.b == iArr[i]) {
                    return hce.h;
                }
            }
            return hce.f;
        }
    }

    public final s8b w(bl0 bl0Var, int i, String str, Exception exc) {
        z(i, 9, bl0Var, pbe.a(exc));
        o9e.i("BillingClient", str, exc);
        return new s8b(bl0Var, null, false, (byte) 21);
    }

    public final void x(int i, int i2, bl0 bl0Var) {
        try {
            int i3 = pbe.a;
            h(pbe.b(i, i2, bl0Var, null, rcf.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            o9e.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void y(int i, bl0 bl0Var, long j) {
        try {
            int i2 = pbe.a;
            this.h.K(pbe.b(i, 2, bl0Var, null, rcf.BROADCAST_ACTION_UNSPECIFIED), this.l, j);
        } catch (Throwable th) {
            o9e.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void z(int i, int i2, bl0 bl0Var, String str) {
        try {
            int i3 = pbe.a;
            h(pbe.b(i, i2, bl0Var, str, rcf.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            o9e.i("BillingClient", "Unable to log.", th);
        }
    }

    public qk0(nu7 nu7Var, Context context, ol olVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = u3e.a;
        this.c = "8.0.0";
        String v = v();
        this.d = v;
        this.g = context.getApplicationContext();
        odf x = zdf.x();
        x.b();
        zdf.v((zdf) x.b);
        if (v != null) {
            x.b();
            zdf.w((zdf) x.b, v);
        }
        String packageName = this.g.getPackageName();
        x.b();
        zdf.t((zdf) x.b, packageName);
        x.b();
        zdf.q((zdf) x.b, nextLong);
        x.b();
        zdf.u((zdf) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        zdf.n((zdf) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            zdf.o((zdf) x.b, i2);
        } catch (Throwable th) {
            o9e.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new s8b(this.g, (zdf) x.a());
        o9e.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f = new al0(this.g, null, this.h);
        this.x = nu7Var;
        this.g.getPackageName();
    }
}
