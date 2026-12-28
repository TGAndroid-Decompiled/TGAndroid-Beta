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
public class uj0 {
    public final Long A;
    public final vcg B;
    public final String c;
    public final String d;
    public volatile ek0 f;
    public final Context g;
    public final cj9 h;
    public volatile nag i;
    public volatile afg j;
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
    public final k4i x;
    public final boolean y;
    public ExecutorService z;
    public final Object a = new Object();
    public volatile byte b = 0;
    public final Handler e = new Handler(Looper.getMainLooper());
    public int l = 0;

    public uj0(k4i k4iVar, Context context, ck0 ck0Var, zk zkVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = jdg.a;
        this.c = "8.0.0";
        String v = v();
        this.d = v;
        this.g = context.getApplicationContext();
        bnh x = mnh.x();
        x.b();
        mnh.v((mnh) x.b);
        if (v != null) {
            x.b();
            mnh.w((mnh) x.b, v);
        }
        String packageName = this.g.getPackageName();
        x.b();
        mnh.t((mnh) x.b, packageName);
        x.b();
        mnh.q((mnh) x.b, nextLong);
        x.b();
        mnh.u((mnh) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        mnh.n((mnh) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            mnh.o((mnh) x.b, i2);
        } catch (Throwable th) {
            djg.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new cj9(this.g, (mnh) x.a());
        if (ck0Var == null) {
            djg.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new ek0(this.g, ck0Var, this.h);
        this.x = k4iVar;
        this.y = false;
        this.g.getPackageName();
    }

    public static Future f(Callable callable, long j, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future submit = executorService.submit(callable);
            handler.postDelayed(new zx4(submit, runnable, (byte) 17), (long) (j * 0.95d));
            return submit;
        } catch (Exception e) {
            djg.i("BillingClient", "Async task throws exception!", e);
            return null;
        }
    }

    public static void p(uj0 uj0Var, int i) {
        ek0 ek0Var;
        if (i == 0) {
            synchronized (uj0Var.a) {
                if (uj0Var.b == 3) {
                    return;
                }
                uj0Var.k(2);
                if (uj0Var.f != null) {
                    ek0Var = uj0Var.f;
                } else {
                    ek0Var = null;
                }
                if (ek0Var != null) {
                    boolean z = uj0Var.u;
                    IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
                    IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
                    intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
                    ek0Var.b = z;
                    Context context = (Context) ek0Var.a;
                    ((hdi) ek0Var.f).a(context, intentFilter2);
                    boolean z2 = ek0Var.b;
                    hdi hdiVar = (hdi) ek0Var.e;
                    if (z2) {
                        hdiVar.b(context, intentFilter);
                        return;
                    } else {
                        hdiVar.a(context, intentFilter);
                        return;
                    }
                }
                return;
            }
        }
        uj0Var.k(0);
    }

    public static boolean q(uj0 uj0Var) {
        boolean z;
        synchronized (uj0Var.a) {
            z = true;
            if (uj0Var.b != 1) {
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

    public final void A(int i, fk0 fk0Var, long j, boolean z) {
        try {
            int i2 = elg.a;
            this.h.l1(elg.b(i, 2, fk0Var, null, emh.BROADCAST_ACTION_UNSPECIFIED), this.l, j, z);
        } catch (Throwable th) {
            djg.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void B(int i, fk0 fk0Var, String str, long j, boolean z) {
        try {
            int i2 = elg.a;
            this.h.l1(elg.b(i, 2, fk0Var, str, emh.BROADCAST_ACTION_UNSPECIFIED), this.l, j, z);
        } catch (Throwable th) {
            djg.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void C(fk0 fk0Var) {
        if (Thread.interrupted()) {
            return;
        }
        this.e.post(new zng(this, fk0Var, (byte) 14));
    }

    public void a(lv2 lv2Var, mv2 mv2Var) {
        if (f(new b7g(this, mv2Var, lv2Var, (byte) 1), 30000L, new zng(this, mv2Var, lv2Var), r(), e()) == null) {
            fk0 u = u();
            x(25, 4, u);
            mv2Var.b(u);
        }
    }

    public defpackage.fk0 b(android.app.Activity r30, final defpackage.ek0 r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uj0.b(android.app.Activity, ek0):fk0");
    }

    public void c(q19 q19Var, ag0 ag0Var) {
        if (f(new b7g(this, ag0Var, q19Var, (byte) 2), 30000L, new zx4(this, ag0Var, (byte) 18), r(), e()) == null) {
            fk0 u = u();
            x(25, 7, u);
            xgg xggVar = khg.b;
            ((bk0) ag0Var.b).e(u, tjg.e);
        }
    }

    public void d(ck0 ck0Var) {
        l(ck0Var);
    }

    public final synchronized ExecutorService e() {
        ExecutorService executorService;
        executorService = this.z;
        if (executorService == null) {
            executorService = Executors.newFixedThreadPool(djg.a, new zy7(this));
            this.z = executorService;
        }
        return executorService;
    }

    public final void g(mv2 mv2Var, String str, fk0 fk0Var, int i, String str2, Exception exc) {
        djg.i("BillingClient", str2, exc);
        z(i, 4, fk0Var, elg.a(exc));
        mv2Var.b(fk0Var);
    }

    public final void h(gjh gjhVar) {
        try {
            cj9 cj9Var = this.h;
            int i = this.l;
            cj9Var.getClass();
            bnh bnhVar = (bnh) ((mnh) cj9Var.b).g();
            bnhVar.b();
            mnh.p((mnh) bnhVar.b, i);
            cj9Var.b = (mnh) bnhVar.a();
            cj9Var.X0(gjhVar);
        } catch (Throwable th) {
            djg.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void i(gkh gkhVar) {
        try {
            cj9 cj9Var = this.h;
            int i = this.l;
            cj9Var.getClass();
            bnh bnhVar = (bnh) ((mnh) cj9Var.b).g();
            bnhVar.b();
            mnh.p((mnh) bnhVar.b, i);
            mnh mnhVar = (mnh) bnhVar.a();
            cj9Var.b = mnhVar;
            cj9Var.F1(gkhVar, mnhVar);
        } catch (Throwable th) {
            djg.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void j(int i, fk0 fk0Var) {
        try {
            int i2 = elg.a;
            uih uihVar = (uih) elg.b(i, 6, fk0Var, null, emh.BROADCAST_ACTION_UNSPECIFIED).g();
            wsh r = eth.r();
            r.c(false);
            r.d();
            uihVar.d(r);
            h((gjh) uihVar.a());
        } catch (Throwable th) {
            djg.i("BillingClient", "Unable to log.", th);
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
            djg.g("BillingClient", "Setting clientState from " + str + " to " + str2);
            this.b = i;
        }
    }

    public final void l(vj0 vj0Var) {
        int i;
        fk0 fk0Var;
        fk0 fk0Var2;
        synchronized (this.a) {
            if (o()) {
                fk0Var = t();
            } else {
                if (this.b == 1) {
                    djg.h("BillingClient", "Client is already in the process of connecting to billing service.");
                    fk0Var2 = wlg.c;
                    j(37, fk0Var2);
                } else if (this.b == 3) {
                    djg.h("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                    fk0Var2 = wlg.h;
                    j(38, fk0Var2);
                } else {
                    k(1);
                    m();
                    djg.g("BillingClient", "Starting in-app billing setup.");
                    this.j = new afg(this, vj0Var);
                    mfg mfgVar = this.j.b;
                    mfgVar.c = 0L;
                    mfgVar.b = false;
                    mfgVar.a();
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
                                        fk0Var = t();
                                    } else if (this.b != 1) {
                                        djg.h("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                        fk0Var2 = wlg.h;
                                        j(105, fk0Var2);
                                    } else {
                                        afg afgVar = this.j;
                                        if (this.g.bindService(intent2, afgVar, 1)) {
                                            djg.g("BillingClient", "Service was bonded successfully.");
                                            fk0Var = null;
                                        } else {
                                            djg.h("BillingClient", "Connection to Billing service is blocked.");
                                            i = 39;
                                        }
                                    }
                                }
                            } else {
                                djg.h("BillingClient", "The device doesn't have valid Play Store.");
                            }
                        } else {
                            djg.h("BillingClient", "The device doesn't have valid Play Store.");
                        }
                    } else {
                        i = 41;
                    }
                    k(0);
                    djg.g("BillingClient", "Billing service unavailable on device.");
                    fk0 fk0Var3 = wlg.a;
                    j(i, fk0Var3);
                    fk0Var = fk0Var3;
                }
                fk0Var = fk0Var2;
            }
        }
        if (fk0Var != null) {
            vj0Var.a(fk0Var);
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
        vcg vcgVar = this.B;
        if (vcgVar != null) {
            long a = vcgVar.a();
            long j = 30000;
            int i = 1;
            long j2 = 30000;
            while (i <= 3) {
                try {
                } catch (Exception e) {
                    if (e instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    djg.i("BillingClient", "Error during reconnection attempt: ", e);
                }
                if (Math.max(0L, j2) <= 0) {
                    djg.h("BillingClient", "No time remaining for reconnection attempt.");
                    return o();
                }
                djg.g("BillingClient", "Already connected or not opted into auto reconnection.");
                fk0 fk0Var = wlg.g;
                timeUnit.getClass();
                int i2 = fk0Var.a;
                if (i2 == 0) {
                    djg.g("BillingClient", "Reconnection succeeded with result: " + i2);
                    return o();
                }
                djg.h("BillingClient", "Reconnection failed with result: " + i2);
                j2 = j - (((vcgVar.a() - a) + 0) / 1000000);
                long j3 = j;
                long pow = ((long) Math.pow(2.0d, i - 1)) * 1000;
                if (j2 < pow) {
                    djg.h("BillingClient", "Reconnection failed due to timeout limit reached.");
                    return o();
                }
                if (i < 3 && pow > 0) {
                    try {
                        Thread.sleep(pow);
                        j2 = j3 - (((vcgVar.a() - a) + 0) / 1000000);
                    } catch (InterruptedException e2) {
                        Thread.currentThread().interrupt();
                        djg.i("BillingClient", "Error sleeping during reconnection attempt: ", e2);
                    }
                }
                i++;
                j = j3;
            }
            djg.h("BillingClient", "Max retries reached.");
            return o();
        }
        i1g.h("ticker");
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

    public final wq s(fk0 fk0Var, int i, String str, Exception exc) {
        djg.i("BillingClient", str, exc);
        z(i, 7, fk0Var, elg.a(exc));
        return new wq(fk0Var.a, fk0Var.c, new ArrayList(), new ArrayList());
    }

    public final fk0 t() {
        djg.g("BillingClient", "Service connection is valid. No need to re-initialize.");
        ojh s = gkh.s();
        s.b();
        gkh.r((gkh) s.b, 6);
        wsh r = eth.r();
        r.b();
        eth.q((eth) r.b);
        r.c(false);
        r.d();
        s.b();
        gkh.q((gkh) s.b, (eth) r.a());
        i((gkh) s.a());
        return wlg.g;
    }

    public final fk0 u() {
        int[] iArr = {0, 3};
        synchronized (this.a) {
            for (int i = 0; i < 2; i++) {
                if (this.b == iArr[i]) {
                    return wlg.h;
                }
            }
            return wlg.f;
        }
    }

    public final cj9 w(fk0 fk0Var, int i, String str, Exception exc) {
        z(i, 9, fk0Var, elg.a(exc));
        djg.i("BillingClient", str, exc);
        return new cj9(fk0Var, null, (byte) 27);
    }

    public final void x(int i, int i2, fk0 fk0Var) {
        try {
            int i3 = elg.a;
            h(elg.b(i, i2, fk0Var, null, emh.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            djg.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void y(int i, fk0 fk0Var, long j) {
        try {
            int i2 = elg.a;
            this.h.Z0(elg.b(i, 2, fk0Var, null, emh.BROADCAST_ACTION_UNSPECIFIED), this.l, j);
        } catch (Throwable th) {
            djg.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void z(int i, int i2, fk0 fk0Var, String str) {
        try {
            int i3 = elg.a;
            h(elg.b(i, i2, fk0Var, str, emh.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            djg.i("BillingClient", "Unable to log.", th);
        }
    }

    public uj0(k4i k4iVar, Context context, zk zkVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = jdg.a;
        this.c = "8.0.0";
        String v = v();
        this.d = v;
        this.g = context.getApplicationContext();
        bnh x = mnh.x();
        x.b();
        mnh.v((mnh) x.b);
        if (v != null) {
            x.b();
            mnh.w((mnh) x.b, v);
        }
        String packageName = this.g.getPackageName();
        x.b();
        mnh.t((mnh) x.b, packageName);
        x.b();
        mnh.q((mnh) x.b, nextLong);
        x.b();
        mnh.u((mnh) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        mnh.n((mnh) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            mnh.o((mnh) x.b, i2);
        } catch (Throwable th) {
            djg.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new cj9(this.g, (mnh) x.a());
        djg.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f = new ek0(this.g, null, this.h);
        this.x = k4iVar;
        this.g.getPackageName();
    }
}
