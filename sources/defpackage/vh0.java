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
public class vh0 {
    public final Long A;
    public final cid B;
    public final String c;
    public final String d;
    public volatile fi0 f;
    public final Context g;
    public final qkc h;
    public volatile ufd i;
    public volatile kkd j;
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
    public final pde x;
    public final boolean y;
    public ExecutorService z;
    public final Object a = new Object();
    public volatile byte b = 0;
    public final Handler e = new Handler(Looper.getMainLooper());
    public int l = 0;

    public vh0(pde pdeVar, Context context, di0 di0Var, sj sjVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = qid.a;
        this.c = "8.0.0";
        String v = v();
        this.d = v;
        this.g = context.getApplicationContext();
        ose x = zse.x();
        x.b();
        zse.v((zse) x.b);
        if (v != null) {
            x.b();
            zse.w((zse) x.b, v);
        }
        String packageName = this.g.getPackageName();
        x.b();
        zse.t((zse) x.b, packageName);
        x.b();
        zse.q((zse) x.b, nextLong);
        x.b();
        zse.u((zse) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        zse.n((zse) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            zse.o((zse) x.b, i2);
        } catch (Throwable th) {
            lod.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new qkc(this.g, (zse) x.a());
        if (di0Var == null) {
            lod.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new fi0(this.g, di0Var, this.h);
        this.x = pdeVar;
        this.y = false;
        this.g.getPackageName();
    }

    public static Future f(Callable callable, long j, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future submit = executorService.submit(callable);
            handler.postDelayed(new ftd(submit, runnable, (byte) 14), (long) (j * 0.95d));
            return submit;
        } catch (Exception e) {
            lod.i("BillingClient", "Async task throws exception!", e);
            return null;
        }
    }

    public static void p(vh0 vh0Var, int i) {
        fi0 fi0Var;
        if (i == 0) {
            synchronized (vh0Var.a) {
                if (vh0Var.b == 3) {
                    return;
                }
                vh0Var.k(2);
                if (vh0Var.f != null) {
                    fi0Var = vh0Var.f;
                } else {
                    fi0Var = null;
                }
                if (fi0Var != null) {
                    boolean z = vh0Var.u;
                    IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
                    IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
                    intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
                    fi0Var.b = z;
                    Context context = (Context) fi0Var.a;
                    ((uif) fi0Var.f).a(context, intentFilter2);
                    boolean z2 = fi0Var.b;
                    uif uifVar = (uif) fi0Var.e;
                    if (z2) {
                        uifVar.b(context, intentFilter);
                        return;
                    } else {
                        uifVar.a(context, intentFilter);
                        return;
                    }
                }
                return;
            }
        }
        vh0Var.k(0);
    }

    public static boolean q(vh0 vh0Var) {
        boolean z;
        synchronized (vh0Var.a) {
            z = true;
            if (vh0Var.b != 1) {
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

    public final void A(int i, gi0 gi0Var, long j, boolean z) {
        try {
            int i2 = mqd.a;
            this.h.m(mqd.b(i, 2, gi0Var, null, rre.BROADCAST_ACTION_UNSPECIFIED), this.l, j, z);
        } catch (Throwable th) {
            lod.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void B(int i, gi0 gi0Var, String str, long j, boolean z) {
        try {
            int i2 = mqd.a;
            this.h.m(mqd.b(i, 2, gi0Var, str, rre.BROADCAST_ACTION_UNSPECIFIED), this.l, j, z);
        } catch (Throwable th) {
            lod.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void C(gi0 gi0Var) {
        if (Thread.interrupted()) {
            return;
        }
        this.e.post(new ut4(this, gi0Var, (byte) 16));
    }

    public void a(vt2 vt2Var, wt2 wt2Var) {
        if (f(new ecd(this, wt2Var, vt2Var, (byte) 1), 30000L, new ut4(this, wt2Var, vt2Var), r(), e()) == null) {
            gi0 u = u();
            x(25, 4, u);
            wt2Var.e(u);
        }
    }

    public defpackage.gi0 b(android.app.Activity r30, final defpackage.fi0 r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vh0.b(android.app.Activity, fi0):gi0");
    }

    public void c(t29 t29Var, tg0 tg0Var) {
        if (f(new ecd(this, tg0Var, t29Var, (byte) 2), 30000L, new ftd(this, tg0Var, (byte) 15), r(), e()) == null) {
            gi0 u = u();
            x(25, 7, u);
            gmd gmdVar = smd.b;
            ((ci0) tg0Var.b).b(u, bpd.e);
        }
    }

    public void d(di0 di0Var) {
        l(di0Var);
    }

    public final synchronized ExecutorService e() {
        ExecutorService executorService;
        executorService = this.z;
        if (executorService == null) {
            executorService = Executors.newFixedThreadPool(lod.a, new fs7(this));
            this.z = executorService;
        }
        return executorService;
    }

    public final void g(wt2 wt2Var, String str, gi0 gi0Var, int i, String str2, Exception exc) {
        lod.i("BillingClient", str2, exc);
        z(i, 4, gi0Var, mqd.a(exc));
        wt2Var.e(gi0Var);
    }

    public final void h(toe toeVar) {
        try {
            qkc qkcVar = this.h;
            int i = this.l;
            qkcVar.getClass();
            ose oseVar = (ose) ((zse) qkcVar.b).g();
            oseVar.b();
            zse.p((zse) oseVar.b, i);
            qkcVar.b = (zse) oseVar.a();
            qkcVar.h(toeVar);
        } catch (Throwable th) {
            lod.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void i(tpe tpeVar) {
        try {
            qkc qkcVar = this.h;
            int i = this.l;
            qkcVar.getClass();
            ose oseVar = (ose) ((zse) qkcVar.b).g();
            oseVar.b();
            zse.p((zse) oseVar.b, i);
            zse zseVar = (zse) oseVar.a();
            qkcVar.b = zseVar;
            qkcVar.r(tpeVar, zseVar);
        } catch (Throwable th) {
            lod.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void j(int i, gi0 gi0Var) {
        try {
            int i2 = mqd.a;
            hoe hoeVar = (hoe) mqd.b(i, 6, gi0Var, null, rre.BROADCAST_ACTION_UNSPECIFIED).g();
            jye r = rye.r();
            r.c(false);
            r.d();
            hoeVar.d(r);
            h((toe) hoeVar.a());
        } catch (Throwable th) {
            lod.i("BillingClient", "Unable to log.", th);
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
            lod.g("BillingClient", "Setting clientState from " + str + " to " + str2);
            this.b = i;
        }
    }

    public final void l(wh0 wh0Var) {
        int i;
        gi0 gi0Var;
        gi0 gi0Var2;
        synchronized (this.a) {
            if (o()) {
                gi0Var = t();
            } else {
                if (this.b == 1) {
                    lod.h("BillingClient", "Client is already in the process of connecting to billing service.");
                    gi0Var2 = erd.c;
                    j(37, gi0Var2);
                } else if (this.b == 3) {
                    lod.h("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                    gi0Var2 = erd.h;
                    j(38, gi0Var2);
                } else {
                    k(1);
                    m();
                    lod.g("BillingClient", "Starting in-app billing setup.");
                    this.j = new kkd(this, wh0Var);
                    wkd wkdVar = this.j.b;
                    wkdVar.c = 0L;
                    wkdVar.b = false;
                    wkdVar.a();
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
                                        gi0Var = t();
                                    } else if (this.b != 1) {
                                        lod.h("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                        gi0Var2 = erd.h;
                                        j(105, gi0Var2);
                                    } else {
                                        kkd kkdVar = this.j;
                                        if (this.g.bindService(intent2, kkdVar, 1)) {
                                            lod.g("BillingClient", "Service was bonded successfully.");
                                            gi0Var = null;
                                        } else {
                                            lod.h("BillingClient", "Connection to Billing service is blocked.");
                                            i = 39;
                                        }
                                    }
                                }
                            } else {
                                lod.h("BillingClient", "The device doesn't have valid Play Store.");
                            }
                        } else {
                            lod.h("BillingClient", "The device doesn't have valid Play Store.");
                        }
                    } else {
                        i = 41;
                    }
                    k(0);
                    lod.g("BillingClient", "Billing service unavailable on device.");
                    gi0 gi0Var3 = erd.a;
                    j(i, gi0Var3);
                    gi0Var = gi0Var3;
                }
                gi0Var = gi0Var2;
            }
        }
        if (gi0Var != null) {
            wh0Var.a(gi0Var);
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
        cid cidVar = this.B;
        if (cidVar != null) {
            long a = cidVar.a();
            long j = 30000;
            int i = 1;
            long j2 = 30000;
            while (i <= 3) {
                try {
                } catch (Exception e) {
                    if (e instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    lod.i("BillingClient", "Error during reconnection attempt: ", e);
                }
                if (Math.max(0L, j2) <= 0) {
                    lod.h("BillingClient", "No time remaining for reconnection attempt.");
                    return o();
                }
                lod.g("BillingClient", "Already connected or not opted into auto reconnection.");
                gi0 gi0Var = erd.g;
                timeUnit.getClass();
                int i2 = gi0Var.a;
                if (i2 == 0) {
                    lod.g("BillingClient", "Reconnection succeeded with result: " + i2);
                    return o();
                }
                lod.h("BillingClient", "Reconnection failed with result: " + i2);
                j2 = j - (((cidVar.a() - a) + 0) / 1000000);
                long j3 = j;
                long pow = ((long) Math.pow(2.0d, i - 1)) * 1000;
                if (j2 < pow) {
                    lod.h("BillingClient", "Reconnection failed due to timeout limit reached.");
                    return o();
                }
                if (i < 3 && pow > 0) {
                    try {
                        Thread.sleep(pow);
                        j2 = j3 - (((cidVar.a() - a) + 0) / 1000000);
                    } catch (InterruptedException e2) {
                        Thread.currentThread().interrupt();
                        lod.i("BillingClient", "Error sleeping during reconnection attempt: ", e2);
                    }
                }
                i++;
                j = j3;
            }
            lod.h("BillingClient", "Max retries reached.");
            return o();
        }
        m6d.h("ticker");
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

    public final kp s(gi0 gi0Var, int i, String str, Exception exc) {
        lod.i("BillingClient", str, exc);
        z(i, 7, gi0Var, mqd.a(exc));
        return new kp(gi0Var.a, gi0Var.c, new ArrayList(), new ArrayList());
    }

    public final gi0 t() {
        lod.g("BillingClient", "Service connection is valid. No need to re-initialize.");
        bpe s = tpe.s();
        s.b();
        tpe.r((tpe) s.b, 6);
        jye r = rye.r();
        r.b();
        rye.q((rye) r.b);
        r.c(false);
        r.d();
        s.b();
        tpe.q((tpe) s.b, (rye) r.a());
        i((tpe) s.a());
        return erd.g;
    }

    public final gi0 u() {
        int[] iArr = {0, 3};
        synchronized (this.a) {
            for (int i = 0; i < 2; i++) {
                if (this.b == iArr[i]) {
                    return erd.h;
                }
            }
            return erd.f;
        }
    }

    public final qkc w(gi0 gi0Var, int i, String str, Exception exc) {
        z(i, 9, gi0Var, mqd.a(exc));
        lod.i("BillingClient", str, exc);
        return new qkc(gi0Var, null, (byte) 14);
    }

    public final void x(int i, int i2, gi0 gi0Var) {
        try {
            int i3 = mqd.a;
            h(mqd.b(i, i2, gi0Var, null, rre.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            lod.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void y(int i, gi0 gi0Var, long j) {
        try {
            int i2 = mqd.a;
            this.h.i(mqd.b(i, 2, gi0Var, null, rre.BROADCAST_ACTION_UNSPECIFIED), this.l, j);
        } catch (Throwable th) {
            lod.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void z(int i, int i2, gi0 gi0Var, String str) {
        try {
            int i3 = mqd.a;
            h(mqd.b(i, i2, gi0Var, str, rre.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            lod.i("BillingClient", "Unable to log.", th);
        }
    }

    public vh0(pde pdeVar, Context context, sj sjVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = qid.a;
        this.c = "8.0.0";
        String v = v();
        this.d = v;
        this.g = context.getApplicationContext();
        ose x = zse.x();
        x.b();
        zse.v((zse) x.b);
        if (v != null) {
            x.b();
            zse.w((zse) x.b, v);
        }
        String packageName = this.g.getPackageName();
        x.b();
        zse.t((zse) x.b, packageName);
        x.b();
        zse.q((zse) x.b, nextLong);
        x.b();
        zse.u((zse) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        zse.n((zse) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            zse.o((zse) x.b, i2);
        } catch (Throwable th) {
            lod.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new qkc(this.g, (zse) x.a());
        lod.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f = new fi0(this.g, null, this.h);
        this.x = pdeVar;
        this.g.getPackageName();
    }
}
