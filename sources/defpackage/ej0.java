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
public class ej0 extends n3e {
    public final Long A;
    public final wpd B;
    public final String c;
    public final String d;
    public volatile pj0 f;
    public final Context g;
    public final bza h;
    public volatile ond i;
    public volatile esd j;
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
    public final kle x;
    public final boolean y;
    public ExecutorService z;
    public final Object a = new Object();
    public volatile byte b = 0;
    public final Handler e = new Handler(Looper.getMainLooper());
    public int l = 0;

    public ej0(kle kleVar, Context context, mj0 mj0Var, nk nkVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = kqd.a;
        this.c = "8.0.0";
        String w = w();
        this.d = w;
        this.g = context.getApplicationContext();
        g0f x = r0f.x();
        x.b();
        r0f.v((r0f) x.b);
        if (w != null) {
            x.b();
            r0f.w((r0f) x.b, w);
        }
        String packageName = this.g.getPackageName();
        x.b();
        r0f.t((r0f) x.b, packageName);
        x.b();
        r0f.q((r0f) x.b, nextLong);
        x.b();
        r0f.u((r0f) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        r0f.n((r0f) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            r0f.o((r0f) x.b, i2);
        } catch (Throwable th) {
            ewd.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new bza(this.g, (r0f) x.a());
        if (mj0Var == null) {
            ewd.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new pj0(this.g, mj0Var, this.h);
        this.x = kleVar;
        this.y = false;
        this.g.getPackageName();
    }

    public static Future f(Callable callable, long j, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future submit = executorService.submit(callable);
            handler.postDelayed(new b1e(submit, runnable, (byte) 14), (long) (j * 0.95d));
            return submit;
        } catch (Exception e) {
            ewd.i("BillingClient", "Async task throws exception!", e);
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
                    ((nqf) pj0Var.f).a(context, intentFilter2);
                    boolean z2 = pj0Var.b;
                    nqf nqfVar = (nqf) pj0Var.e;
                    if (z2) {
                        nqfVar.b(context, intentFilter);
                        return;
                    } else {
                        nqfVar.a(context, intentFilter);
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
            int i3 = gyd.a;
            h(gyd.b(i, i2, qj0Var, str, jze.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            ewd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void B(int i, qj0 qj0Var, long j, boolean z) {
        try {
            int i2 = gyd.a;
            this.h.H(gyd.b(i, 2, qj0Var, null, jze.BROADCAST_ACTION_UNSPECIFIED), this.l, j, z);
        } catch (Throwable th) {
            ewd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void C(int i, qj0 qj0Var, String str, long j, boolean z) {
        try {
            int i2 = gyd.a;
            this.h.H(gyd.b(i, 2, qj0Var, str, jze.BROADCAST_ACTION_UNSPECIFIED), this.l, j, z);
        } catch (Throwable th) {
            ewd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void D(qj0 qj0Var) {
        if (Thread.interrupted()) {
            return;
        }
        this.e.post(new tw4(this, qj0Var, (byte) 16));
    }

    public void a(cw2 cw2Var, dw2 dw2Var) {
        if (f(new yjd(this, dw2Var, cw2Var, (byte) 1), 30000L, new tw4(this, dw2Var, cw2Var), r(), e()) == null) {
            qj0 u = u();
            y(25, 4, u);
            dw2Var.d(u);
        }
    }

    public defpackage.qj0 b(android.app.Activity r31, final defpackage.pj0 r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ej0.b(android.app.Activity, pj0):qj0");
    }

    public void c(uz8 uz8Var, mh0 mh0Var) {
        if (f(new yjd(this, mh0Var, uz8Var, (byte) 2), 30000L, new b1e(this, mh0Var, (byte) 15), r(), e()) == null) {
            qj0 u = u();
            y(25, 7, u);
            aud audVar = mud.b;
            ((lj0) mh0Var.b).b(u, uwd.e);
        }
    }

    public void d(mj0 mj0Var) {
        l(mj0Var, 0);
    }

    public final synchronized ExecutorService e() {
        ExecutorService executorService;
        executorService = this.z;
        if (executorService == null) {
            executorService = Executors.newFixedThreadPool(ewd.a, new oy7(this));
            this.z = executorService;
        }
        return executorService;
    }

    public final void g(dw2 dw2Var, String str, qj0 qj0Var, int i, String str2, Exception exc) {
        ewd.i("BillingClient", str2, exc);
        A(i, 4, qj0Var, gyd.a(exc));
        dw2Var.d(qj0Var);
    }

    public final void h(lwe lweVar) {
        try {
            bza bzaVar = this.h;
            int i = this.l;
            bzaVar.getClass();
            g0f g0fVar = (g0f) ((r0f) bzaVar.b).g();
            g0fVar.b();
            r0f.p((r0f) g0fVar.b, i);
            bzaVar.b = (r0f) g0fVar.a();
            bzaVar.z(lweVar);
        } catch (Throwable th) {
            ewd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void i(lxe lxeVar) {
        try {
            bza bzaVar = this.h;
            int i = this.l;
            bzaVar.getClass();
            g0f g0fVar = (g0f) ((r0f) bzaVar.b).g();
            g0fVar.b();
            r0f.p((r0f) g0fVar.b, i);
            r0f r0fVar = (r0f) g0fVar.a();
            bzaVar.b = r0fVar;
            bzaVar.S(lxeVar, r0fVar);
        } catch (Throwable th) {
            ewd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void j(int i, int i2, qj0 qj0Var) {
        boolean z;
        try {
            int i3 = gyd.a;
            zve zveVar = (zve) gyd.b(i, 6, qj0Var, null, jze.BROADCAST_ACTION_UNSPECIFIED).g();
            b6f r = j6f.r();
            if (i2 > 0) {
                z = true;
            } else {
                z = false;
            }
            r.c(z);
            r.d(i2);
            zveVar.d(r);
            h((lwe) zveVar.a());
        } catch (Throwable th) {
            ewd.i("BillingClient", "Unable to log.", th);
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
            ewd.g("BillingClient", "Setting clientState from " + str + " to " + str2);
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
                    ewd.h("BillingClient", "Client is already in the process of connecting to billing service.");
                    qj0Var2 = yyd.c;
                    j(37, i, qj0Var2);
                } else if (this.b == 3) {
                    ewd.h("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                    qj0Var2 = yyd.h;
                    j(38, i, qj0Var2);
                } else {
                    k(1);
                    if (i == 0) {
                        i = 0;
                    }
                    m();
                    ewd.g("BillingClient", "Starting in-app billing setup.");
                    this.j = new esd(this, fj0Var, i);
                    qsd qsdVar = this.j.b;
                    qsdVar.c = 0L;
                    qsdVar.b = false;
                    qsdVar.a();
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
                                        ewd.h("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                        qj0Var2 = yyd.h;
                                        j(105, i, qj0Var2);
                                    } else {
                                        esd esdVar = this.j;
                                        if (i > 0 && Build.VERSION.SDK_INT >= 29) {
                                            bindService = this.g.bindService(intent2, 1, e(), esdVar);
                                        } else {
                                            bindService = this.g.bindService(intent2, esdVar, 1);
                                        }
                                        if (bindService) {
                                            ewd.g("BillingClient", "Service was bonded successfully.");
                                            qj0Var = null;
                                        } else {
                                            ewd.h("BillingClient", "Connection to Billing service is blocked.");
                                            i2 = 39;
                                        }
                                    }
                                }
                            } else {
                                ewd.h("BillingClient", "The device doesn't have valid Play Store.");
                            }
                        } else {
                            ewd.h("BillingClient", "The device doesn't have valid Play Store.");
                        }
                    } else {
                        i2 = 41;
                    }
                    k(0);
                    ewd.g("BillingClient", "Billing service unavailable on device.");
                    qj0 qj0Var3 = yyd.a;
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
        wpd wpdVar = this.B;
        if (wpdVar != null) {
            long a = wpdVar.a();
            long j = 30000;
            int i = 1;
            long j2 = 30000;
            while (i <= 3) {
                try {
                } catch (Exception e) {
                    if (e instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    ewd.i("BillingClient", "Error during reconnection attempt: ", e);
                }
                if (Math.max(0L, j2) <= 0) {
                    ewd.h("BillingClient", "No time remaining for reconnection attempt.");
                    return o();
                }
                timeUnit.getClass();
                int i2 = ((qj0) ((v1e) v(i)).a).a;
                if (i2 == 0) {
                    ewd.g("BillingClient", "Reconnection succeeded with result: " + i2);
                    return o();
                }
                ewd.h("BillingClient", "Reconnection failed with result: " + i2);
                j2 = j - (((wpdVar.a() - a) + 0) / 1000000);
                long j3 = j;
                long pow = ((long) Math.pow(2.0d, i - 1)) * 1000;
                if (j2 < pow) {
                    ewd.h("BillingClient", "Reconnection failed due to timeout limit reached.");
                    return o();
                }
                if (i < 3 && pow > 0) {
                    try {
                        Thread.sleep(pow);
                        j2 = j3 - (((wpdVar.a() - a) + 0) / 1000000);
                    } catch (InterruptedException e2) {
                        Thread.currentThread().interrupt();
                        ewd.i("BillingClient", "Error sleeping during reconnection attempt: ", e2);
                    }
                }
                i++;
                j = j3;
            }
            ewd.h("BillingClient", "Max retries reached.");
            return o();
        }
        oad.f("ticker");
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

    public final kq s(qj0 qj0Var, int i, String str, Exception exc) {
        ewd.i("BillingClient", str, exc);
        A(i, 7, qj0Var, gyd.a(exc));
        return new kq(qj0Var.a, qj0Var.c, new ArrayList(), new ArrayList());
    }

    public final qj0 t(int i) {
        boolean z;
        ewd.g("BillingClient", "Service connection is valid. No need to re-initialize.");
        twe s = lxe.s();
        s.b();
        lxe.r((lxe) s.b, 6);
        b6f r = j6f.r();
        r.b();
        j6f.q((j6f) r.b);
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        r.c(z);
        r.d(i);
        s.b();
        lxe.q((lxe) s.b, (j6f) r.a());
        i((lxe) s.a());
        return yyd.g;
    }

    public final qj0 u() {
        int[] iArr = {0, 3};
        synchronized (this.a) {
            for (int i = 0; i < 2; i++) {
                if (this.b == iArr[i]) {
                    return yyd.h;
                }
            }
            return yyd.f;
        }
    }

    public final g2e v(int i) {
        ewd.g("BillingClient", "Already connected or not opted into auto reconnection.");
        return new v1e(yyd.g);
    }

    public final bza x(qj0 qj0Var, int i, String str, Exception exc) {
        A(i, 9, qj0Var, gyd.a(exc));
        ewd.i("BillingClient", str, exc);
        return new bza(qj0Var, null, false, (byte) 20);
    }

    public final void y(int i, int i2, qj0 qj0Var) {
        try {
            int i3 = gyd.a;
            h(gyd.b(i, i2, qj0Var, null, jze.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            ewd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void z(int i, qj0 qj0Var, long j) {
        try {
            int i2 = gyd.a;
            this.h.A(gyd.b(i, 2, qj0Var, null, jze.BROADCAST_ACTION_UNSPECIFIED), this.l, j);
        } catch (Throwable th) {
            ewd.i("BillingClient", "Unable to log.", th);
        }
    }

    public ej0(kle kleVar, Context context, nk nkVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = kqd.a;
        this.c = "8.0.0";
        String w = w();
        this.d = w;
        this.g = context.getApplicationContext();
        g0f x = r0f.x();
        x.b();
        r0f.v((r0f) x.b);
        if (w != null) {
            x.b();
            r0f.w((r0f) x.b, w);
        }
        String packageName = this.g.getPackageName();
        x.b();
        r0f.t((r0f) x.b, packageName);
        x.b();
        r0f.q((r0f) x.b, nextLong);
        x.b();
        r0f.u((r0f) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        r0f.n((r0f) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            r0f.o((r0f) x.b, i2);
        } catch (Throwable th) {
            ewd.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new bza(this.g, (r0f) x.a());
        ewd.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f = new pj0(this.g, null, this.h);
        this.x = kleVar;
        this.g.getPackageName();
    }
}
