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
public class oj0 {
    public final Long A;
    public final eog B;
    public final String c;
    public final String d;
    public volatile yj0 f;
    public final Context g;
    public final rpg h;
    public volatile wlg i;
    public volatile kqg j;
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
    public final wii x;
    public final boolean y;
    public ExecutorService z;
    public final Object a = new Object();
    public volatile byte b = 0;
    public final Handler e = new Handler(Looper.getMainLooper());
    public int l = 0;

    public oj0(wii wiiVar, Context context, wj0 wj0Var, bl blVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = sog.a;
        this.c = "8.0.0";
        String v = v();
        this.d = v;
        this.g = context.getApplicationContext();
        jyh x = uyh.x();
        x.b();
        uyh.v((uyh) x.b);
        if (v != null) {
            x.b();
            uyh.w((uyh) x.b, v);
        }
        String packageName = this.g.getPackageName();
        x.b();
        uyh.t((uyh) x.b, packageName);
        x.b();
        uyh.q((uyh) x.b, nextLong);
        x.b();
        uyh.u((uyh) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        uyh.n((uyh) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            uyh.o((uyh) x.b, i2);
        } catch (Throwable th) {
            mug.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new rpg(this.g, (uyh) x.a());
        if (wj0Var == null) {
            mug.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new yj0(this.g, wj0Var, this.h);
        this.x = wiiVar;
        this.y = false;
        this.g.getPackageName();
    }

    public static Future f(Callable callable, long j, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future submit = executorService.submit(callable);
            handler.postDelayed(new kv4(submit, runnable, (byte) 17), (long) (j * 0.95d));
            return submit;
        } catch (Exception e) {
            mug.i("BillingClient", "Async task throws exception!", e);
            return null;
        }
    }

    public static void p(oj0 oj0Var, int i) {
        yj0 yj0Var;
        if (i == 0) {
            synchronized (oj0Var.a) {
                if (oj0Var.b == 3) {
                    return;
                }
                oj0Var.k(2);
                if (oj0Var.f != null) {
                    yj0Var = oj0Var.f;
                } else {
                    yj0Var = null;
                }
                if (yj0Var != null) {
                    boolean z = oj0Var.u;
                    IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
                    IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
                    intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
                    yj0Var.b = z;
                    Context context = (Context) yj0Var.a;
                    ((moi) yj0Var.f).a(context, intentFilter2);
                    boolean z2 = yj0Var.b;
                    moi moiVar = (moi) yj0Var.e;
                    if (z2) {
                        moiVar.b(context, intentFilter);
                        return;
                    } else {
                        moiVar.a(context, intentFilter);
                        return;
                    }
                }
                return;
            }
        }
        oj0Var.k(0);
    }

    public static boolean q(oj0 oj0Var) {
        boolean z;
        synchronized (oj0Var.a) {
            z = true;
            if (oj0Var.b != 1) {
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

    public final void A(int i, zj0 zj0Var, long j, boolean z) {
        try {
            int i2 = nwg.a;
            this.h.e(nwg.b(i, 2, zj0Var, null, mxh.BROADCAST_ACTION_UNSPECIFIED), this.l, j, z);
        } catch (Throwable th) {
            mug.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void B(int i, zj0 zj0Var, String str, long j, boolean z) {
        try {
            int i2 = nwg.a;
            this.h.e(nwg.b(i, 2, zj0Var, str, mxh.BROADCAST_ACTION_UNSPECIFIED), this.l, j, z);
        } catch (Throwable th) {
            mug.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void C(zj0 zj0Var) {
        if (Thread.interrupted()) {
            return;
        }
        this.e.post(new hzg(this, zj0Var, (byte) 14));
    }

    public void a(xt2 xt2Var, yt2 yt2Var) {
        if (f(new lig(this, yt2Var, xt2Var, (byte) 1), 30000L, new hzg(this, yt2Var, xt2Var), r(), e()) == null) {
            zj0 u = u();
            x(25, 4, u);
            yt2Var.b(u);
        }
    }

    public defpackage.zj0 b(android.app.Activity r30, final defpackage.yj0 r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oj0.b(android.app.Activity, yj0):zj0");
    }

    public void c(m59 m59Var, uf0 uf0Var) {
        if (f(new lig(this, uf0Var, m59Var, (byte) 2), 30000L, new kv4(this, uf0Var, (byte) 18), r(), e()) == null) {
            zj0 u = u();
            x(25, 7, u);
            hsg hsgVar = tsg.b;
            ((vj0) uf0Var.b).d(u, cvg.e);
        }
    }

    public void d(wj0 wj0Var) {
        l(wj0Var);
    }

    public final synchronized ExecutorService e() {
        ExecutorService executorService;
        executorService = this.z;
        if (executorService == null) {
            executorService = Executors.newFixedThreadPool(mug.a, new yv7(this));
            this.z = executorService;
        }
        return executorService;
    }

    public final void g(yt2 yt2Var, String str, zj0 zj0Var, int i, String str2, Exception exc) {
        mug.i("BillingClient", str2, exc);
        z(i, 4, zj0Var, nwg.a(exc));
        yt2Var.b(zj0Var);
    }

    public final void h(ouh ouhVar) {
        try {
            rpg rpgVar = this.h;
            int i = this.l;
            rpgVar.getClass();
            jyh jyhVar = (jyh) ((uyh) rpgVar.b).g();
            jyhVar.b();
            uyh.p((uyh) jyhVar.b, i);
            rpgVar.b = (uyh) jyhVar.a();
            rpgVar.b(ouhVar);
        } catch (Throwable th) {
            mug.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void i(ovh ovhVar) {
        try {
            rpg rpgVar = this.h;
            int i = this.l;
            rpgVar.getClass();
            jyh jyhVar = (jyh) ((uyh) rpgVar.b).g();
            jyhVar.b();
            uyh.p((uyh) jyhVar.b, i);
            uyh uyhVar = (uyh) jyhVar.a();
            rpgVar.b = uyhVar;
            rpgVar.j(ovhVar, uyhVar);
        } catch (Throwable th) {
            mug.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void j(int i, zj0 zj0Var) {
        try {
            int i2 = nwg.a;
            cuh cuhVar = (cuh) nwg.b(i, 6, zj0Var, null, mxh.BROADCAST_ACTION_UNSPECIFIED).g();
            e4i r = m4i.r();
            r.c(false);
            r.d();
            cuhVar.d(r);
            h((ouh) cuhVar.a());
        } catch (Throwable th) {
            mug.i("BillingClient", "Unable to log.", th);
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
            mug.g("BillingClient", "Setting clientState from " + str + " to " + str2);
            this.b = i;
        }
    }

    public final void l(pj0 pj0Var) {
        int i;
        zj0 zj0Var;
        zj0 zj0Var2;
        synchronized (this.a) {
            if (o()) {
                zj0Var = t();
            } else {
                if (this.b == 1) {
                    mug.h("BillingClient", "Client is already in the process of connecting to billing service.");
                    zj0Var2 = exg.c;
                    j(37, zj0Var2);
                } else if (this.b == 3) {
                    mug.h("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                    zj0Var2 = exg.h;
                    j(38, zj0Var2);
                } else {
                    k(1);
                    m();
                    mug.g("BillingClient", "Starting in-app billing setup.");
                    this.j = new kqg(this, pj0Var);
                    xqg xqgVar = this.j.b;
                    xqgVar.c = 0L;
                    xqgVar.b = false;
                    xqgVar.a();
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
                                        zj0Var = t();
                                    } else if (this.b != 1) {
                                        mug.h("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                        zj0Var2 = exg.h;
                                        j(105, zj0Var2);
                                    } else {
                                        kqg kqgVar = this.j;
                                        if (this.g.bindService(intent2, kqgVar, 1)) {
                                            mug.g("BillingClient", "Service was bonded successfully.");
                                            zj0Var = null;
                                        } else {
                                            mug.h("BillingClient", "Connection to Billing service is blocked.");
                                            i = 39;
                                        }
                                    }
                                }
                            } else {
                                mug.h("BillingClient", "The device doesn't have valid Play Store.");
                            }
                        } else {
                            mug.h("BillingClient", "The device doesn't have valid Play Store.");
                        }
                    } else {
                        i = 41;
                    }
                    k(0);
                    mug.g("BillingClient", "Billing service unavailable on device.");
                    zj0 zj0Var3 = exg.a;
                    j(i, zj0Var3);
                    zj0Var = zj0Var3;
                }
                zj0Var = zj0Var2;
            }
        }
        if (zj0Var != null) {
            pj0Var.a(zj0Var);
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
        eog eogVar = this.B;
        if (eogVar != null) {
            long a = eogVar.a();
            long j = 30000;
            int i = 1;
            long j2 = 30000;
            while (i <= 3) {
                try {
                } catch (Exception e) {
                    if (e instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    mug.i("BillingClient", "Error during reconnection attempt: ", e);
                }
                if (Math.max(0L, j2) <= 0) {
                    mug.h("BillingClient", "No time remaining for reconnection attempt.");
                    return o();
                }
                mug.g("BillingClient", "Already connected or not opted into auto reconnection.");
                zj0 zj0Var = exg.g;
                timeUnit.getClass();
                int i2 = zj0Var.a;
                if (i2 == 0) {
                    mug.g("BillingClient", "Reconnection succeeded with result: " + i2);
                    return o();
                }
                mug.h("BillingClient", "Reconnection failed with result: " + i2);
                j2 = j - (((eogVar.a() - a) + 0) / 1000000);
                long j3 = j;
                long pow = ((long) Math.pow(2.0d, i - 1)) * 1000;
                if (j2 < pow) {
                    mug.h("BillingClient", "Reconnection failed due to timeout limit reached.");
                    return o();
                }
                if (i < 3 && pow > 0) {
                    try {
                        Thread.sleep(pow);
                        j2 = j3 - (((eogVar.a() - a) + 0) / 1000000);
                    } catch (InterruptedException e2) {
                        Thread.currentThread().interrupt();
                        mug.i("BillingClient", "Error sleeping during reconnection attempt: ", e2);
                    }
                }
                i++;
                j = j3;
            }
            mug.h("BillingClient", "Max retries reached.");
            return o();
        }
        scg.i("ticker");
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

    public final yq s(zj0 zj0Var, int i, String str, Exception exc) {
        mug.i("BillingClient", str, exc);
        z(i, 7, zj0Var, nwg.a(exc));
        return new yq(zj0Var.a, zj0Var.c, new ArrayList(), new ArrayList());
    }

    public final zj0 t() {
        mug.g("BillingClient", "Service connection is valid. No need to re-initialize.");
        wuh s = ovh.s();
        s.b();
        ovh.r((ovh) s.b, 6);
        e4i r = m4i.r();
        r.b();
        m4i.q((m4i) r.b);
        r.c(false);
        r.d();
        s.b();
        ovh.q((ovh) s.b, (m4i) r.a());
        i((ovh) s.a());
        return exg.g;
    }

    public final zj0 u() {
        int[] iArr = {0, 3};
        synchronized (this.a) {
            for (int i = 0; i < 2; i++) {
                if (this.b == iArr[i]) {
                    return exg.h;
                }
            }
            return exg.f;
        }
    }

    public final rpg w(zj0 zj0Var, int i, String str, Exception exc) {
        z(i, 9, zj0Var, nwg.a(exc));
        mug.i("BillingClient", str, exc);
        return new rpg(zj0Var, (ArrayList) null);
    }

    public final void x(int i, int i2, zj0 zj0Var) {
        try {
            int i3 = nwg.a;
            h(nwg.b(i, i2, zj0Var, null, mxh.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            mug.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void y(int i, zj0 zj0Var, long j) {
        try {
            int i2 = nwg.a;
            this.h.c(nwg.b(i, 2, zj0Var, null, mxh.BROADCAST_ACTION_UNSPECIFIED), this.l, j);
        } catch (Throwable th) {
            mug.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void z(int i, int i2, zj0 zj0Var, String str) {
        try {
            int i3 = nwg.a;
            h(nwg.b(i, i2, zj0Var, str, mxh.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            mug.i("BillingClient", "Unable to log.", th);
        }
    }

    public oj0(wii wiiVar, Context context, bl blVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = sog.a;
        this.c = "8.0.0";
        String v = v();
        this.d = v;
        this.g = context.getApplicationContext();
        jyh x = uyh.x();
        x.b();
        uyh.v((uyh) x.b);
        if (v != null) {
            x.b();
            uyh.w((uyh) x.b, v);
        }
        String packageName = this.g.getPackageName();
        x.b();
        uyh.t((uyh) x.b, packageName);
        x.b();
        uyh.q((uyh) x.b, nextLong);
        x.b();
        uyh.u((uyh) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        uyh.n((uyh) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            uyh.o((uyh) x.b, i2);
        } catch (Throwable th) {
            mug.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new rpg(this.g, (uyh) x.a());
        mug.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f = new yj0(this.g, null, this.h);
        this.x = wiiVar;
        this.g.getPackageName();
    }
}
