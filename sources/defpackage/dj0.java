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
public class dj0 extends c2e {
    public final Long A;
    public final lod B;
    public final String c;
    public final String d;
    public volatile oj0 f;
    public final Context g;
    public final vec h;
    public volatile cmd i;
    public volatile tqd j;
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
    public final yje x;
    public final boolean y;
    public ExecutorService z;
    public final Object a = new Object();
    public volatile byte b = 0;
    public final Handler e = new Handler(Looper.getMainLooper());
    public int l = 0;

    public dj0(yje yjeVar, Context context, lj0 lj0Var, nk nkVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = zod.a;
        this.c = "8.0.0";
        String w = w();
        this.d = w;
        this.g = context.getApplicationContext();
        wye x = hze.x();
        x.b();
        hze.v((hze) x.b);
        if (w != null) {
            x.b();
            hze.w((hze) x.b, w);
        }
        String packageName = this.g.getPackageName();
        x.b();
        hze.t((hze) x.b, packageName);
        x.b();
        hze.q((hze) x.b, nextLong);
        x.b();
        hze.u((hze) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        hze.n((hze) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            hze.o((hze) x.b, i2);
        } catch (Throwable th) {
            tud.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new vec(this.g, (hze) x.a());
        if (lj0Var == null) {
            tud.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new oj0(this.g, lj0Var, this.h);
        this.x = yjeVar;
        this.y = false;
        this.g.getPackageName();
    }

    public static Future f(Callable callable, long j, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future submit = executorService.submit(callable);
            handler.postDelayed(new qzd(submit, runnable, (byte) 14), (long) (j * 0.95d));
            return submit;
        } catch (Exception e) {
            tud.i("BillingClient", "Async task throws exception!", e);
            return null;
        }
    }

    public static void p(dj0 dj0Var, int i) {
        oj0 oj0Var;
        if (i == 0) {
            synchronized (dj0Var.a) {
                if (dj0Var.b == 3) {
                    return;
                }
                dj0Var.k(2);
                if (dj0Var.f != null) {
                    oj0Var = dj0Var.f;
                } else {
                    oj0Var = null;
                }
                if (oj0Var != null) {
                    boolean z = dj0Var.u;
                    IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
                    IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
                    intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
                    oj0Var.b = z;
                    Context context = (Context) oj0Var.a;
                    ((cpf) oj0Var.f).a(context, intentFilter2);
                    boolean z2 = oj0Var.b;
                    cpf cpfVar = (cpf) oj0Var.e;
                    if (z2) {
                        cpfVar.b(context, intentFilter);
                        return;
                    } else {
                        cpfVar.a(context, intentFilter);
                        return;
                    }
                }
                return;
            }
        }
        dj0Var.k(0);
    }

    public static boolean q(dj0 dj0Var) {
        boolean z;
        synchronized (dj0Var.a) {
            z = true;
            if (dj0Var.b != 1) {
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

    public final void A(int i, int i2, pj0 pj0Var, String str) {
        try {
            int i3 = vwd.a;
            h(vwd.b(i, i2, pj0Var, str, yxe.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            tud.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void B(int i, pj0 pj0Var, long j, boolean z) {
        try {
            int i2 = vwd.a;
            this.h.C(vwd.b(i, 2, pj0Var, null, yxe.BROADCAST_ACTION_UNSPECIFIED), this.l, j, z);
        } catch (Throwable th) {
            tud.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void C(int i, pj0 pj0Var, String str, long j, boolean z) {
        try {
            int i2 = vwd.a;
            this.h.C(vwd.b(i, 2, pj0Var, str, yxe.BROADCAST_ACTION_UNSPECIFIED), this.l, j, z);
        } catch (Throwable th) {
            tud.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void D(pj0 pj0Var) {
        if (Thread.interrupted()) {
            return;
        }
        this.e.post(new iw4(this, pj0Var, (byte) 16));
    }

    public void a(sv2 sv2Var, tv2 tv2Var) {
        if (f(new mid(this, tv2Var, sv2Var, (byte) 1), 30000L, new iw4(this, tv2Var, sv2Var), r(), e()) == null) {
            pj0 u = u();
            y(25, 4, u);
            tv2Var.e(u);
        }
    }

    public defpackage.pj0 b(android.app.Activity r31, final defpackage.oj0 r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dj0.b(android.app.Activity, oj0):pj0");
    }

    public void c(n19 n19Var, lh0 lh0Var) {
        if (f(new mid(this, lh0Var, n19Var, (byte) 2), 30000L, new qzd(this, lh0Var, (byte) 15), r(), e()) == null) {
            pj0 u = u();
            y(25, 7, u);
            psd psdVar = btd.b;
            ((kj0) lh0Var.b).b(u, jvd.e);
        }
    }

    public void d(lj0 lj0Var) {
        l(lj0Var, 0);
    }

    public final synchronized ExecutorService e() {
        ExecutorService executorService;
        executorService = this.z;
        if (executorService == null) {
            executorService = Executors.newFixedThreadPool(tud.a, new ey7(this));
            this.z = executorService;
        }
        return executorService;
    }

    public final void g(tv2 tv2Var, String str, pj0 pj0Var, int i, String str2, Exception exc) {
        tud.i("BillingClient", str2, exc);
        A(i, 4, pj0Var, vwd.a(exc));
        tv2Var.e(pj0Var);
    }

    public final void h(ave aveVar) {
        try {
            vec vecVar = this.h;
            int i = this.l;
            vecVar.getClass();
            wye wyeVar = (wye) ((hze) vecVar.b).g();
            wyeVar.b();
            hze.p((hze) wyeVar.b, i);
            vecVar.b = (hze) wyeVar.a();
            vecVar.z(aveVar);
        } catch (Throwable th) {
            tud.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void i(awe aweVar) {
        try {
            vec vecVar = this.h;
            int i = this.l;
            vecVar.getClass();
            wye wyeVar = (wye) ((hze) vecVar.b).g();
            wyeVar.b();
            hze.p((hze) wyeVar.b, i);
            hze hzeVar = (hze) wyeVar.a();
            vecVar.b = hzeVar;
            vecVar.I(aweVar, hzeVar);
        } catch (Throwable th) {
            tud.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void j(int i, int i2, pj0 pj0Var) {
        boolean z;
        try {
            int i3 = vwd.a;
            oue oueVar = (oue) vwd.b(i, 6, pj0Var, null, yxe.BROADCAST_ACTION_UNSPECIFIED).g();
            r4f r = z4f.r();
            if (i2 > 0) {
                z = true;
            } else {
                z = false;
            }
            r.c(z);
            r.d(i2);
            oueVar.d(r);
            h((ave) oueVar.a());
        } catch (Throwable th) {
            tud.i("BillingClient", "Unable to log.", th);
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
            tud.g("BillingClient", "Setting clientState from " + str + " to " + str2);
            this.b = i;
        }
    }

    public final void l(ej0 ej0Var, int i) {
        int i2;
        pj0 pj0Var;
        boolean bindService;
        pj0 pj0Var2;
        synchronized (this.a) {
            if (o()) {
                pj0Var = t(i);
            } else {
                if (this.b == 1) {
                    tud.h("BillingClient", "Client is already in the process of connecting to billing service.");
                    pj0Var2 = nxd.c;
                    j(37, i, pj0Var2);
                } else if (this.b == 3) {
                    tud.h("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                    pj0Var2 = nxd.h;
                    j(38, i, pj0Var2);
                } else {
                    k(1);
                    if (i == 0) {
                        i = 0;
                    }
                    m();
                    tud.g("BillingClient", "Starting in-app billing setup.");
                    this.j = new tqd(this, ej0Var, i);
                    frd frdVar = this.j.b;
                    frdVar.c = 0L;
                    frdVar.b = false;
                    frdVar.a();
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
                                        pj0Var = t(i);
                                    } else if (this.b != 1) {
                                        tud.h("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                        pj0Var2 = nxd.h;
                                        j(105, i, pj0Var2);
                                    } else {
                                        tqd tqdVar = this.j;
                                        if (i > 0 && Build.VERSION.SDK_INT >= 29) {
                                            bindService = this.g.bindService(intent2, 1, e(), tqdVar);
                                        } else {
                                            bindService = this.g.bindService(intent2, tqdVar, 1);
                                        }
                                        if (bindService) {
                                            tud.g("BillingClient", "Service was bonded successfully.");
                                            pj0Var = null;
                                        } else {
                                            tud.h("BillingClient", "Connection to Billing service is blocked.");
                                            i2 = 39;
                                        }
                                    }
                                }
                            } else {
                                tud.h("BillingClient", "The device doesn't have valid Play Store.");
                            }
                        } else {
                            tud.h("BillingClient", "The device doesn't have valid Play Store.");
                        }
                    } else {
                        i2 = 41;
                    }
                    k(0);
                    tud.g("BillingClient", "Billing service unavailable on device.");
                    pj0 pj0Var3 = nxd.a;
                    j(i2, i, pj0Var3);
                    pj0Var = pj0Var3;
                }
                pj0Var = pj0Var2;
            }
        }
        if (pj0Var != null) {
            ej0Var.a(pj0Var);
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
        lod lodVar = this.B;
        if (lodVar != null) {
            long a = lodVar.a();
            long j = 30000;
            int i = 1;
            long j2 = 30000;
            while (i <= 3) {
                try {
                } catch (Exception e) {
                    if (e instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    tud.i("BillingClient", "Error during reconnection attempt: ", e);
                }
                if (Math.max(0L, j2) <= 0) {
                    tud.h("BillingClient", "No time remaining for reconnection attempt.");
                    return o();
                }
                timeUnit.getClass();
                int i2 = ((pj0) ((j0e) v(i)).a).a;
                if (i2 == 0) {
                    tud.g("BillingClient", "Reconnection succeeded with result: " + i2);
                    return o();
                }
                tud.h("BillingClient", "Reconnection failed with result: " + i2);
                j2 = j - (((lodVar.a() - a) + 0) / 1000000);
                long j3 = j;
                long pow = ((long) Math.pow(2.0d, i - 1)) * 1000;
                if (j2 < pow) {
                    tud.h("BillingClient", "Reconnection failed due to timeout limit reached.");
                    return o();
                }
                if (i < 3 && pow > 0) {
                    try {
                        Thread.sleep(pow);
                        j2 = j3 - (((lodVar.a() - a) + 0) / 1000000);
                    } catch (InterruptedException e2) {
                        Thread.currentThread().interrupt();
                        tud.i("BillingClient", "Error sleeping during reconnection attempt: ", e2);
                    }
                }
                i++;
                j = j3;
            }
            tud.h("BillingClient", "Max retries reached.");
            return o();
        }
        c9d.i("ticker");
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

    public final jq s(pj0 pj0Var, int i, String str, Exception exc) {
        tud.i("BillingClient", str, exc);
        A(i, 7, pj0Var, vwd.a(exc));
        return new jq(pj0Var.a, pj0Var.c, new ArrayList(), new ArrayList());
    }

    public final pj0 t(int i) {
        boolean z;
        tud.g("BillingClient", "Service connection is valid. No need to re-initialize.");
        ive s = awe.s();
        s.b();
        awe.r((awe) s.b, 6);
        r4f r = z4f.r();
        r.b();
        z4f.q((z4f) r.b);
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        r.c(z);
        r.d(i);
        s.b();
        awe.q((awe) s.b, (z4f) r.a());
        i((awe) s.a());
        return nxd.g;
    }

    public final pj0 u() {
        int[] iArr = {0, 3};
        synchronized (this.a) {
            for (int i = 0; i < 2; i++) {
                if (this.b == iArr[i]) {
                    return nxd.h;
                }
            }
            return nxd.f;
        }
    }

    public final u0e v(int i) {
        tud.g("BillingClient", "Already connected or not opted into auto reconnection.");
        return new j0e(nxd.g);
    }

    public final vec x(pj0 pj0Var, int i, String str, Exception exc) {
        A(i, 9, pj0Var, vwd.a(exc));
        tud.i("BillingClient", str, exc);
        return new vec(pj0Var, null, (byte) 16);
    }

    public final void y(int i, int i2, pj0 pj0Var) {
        try {
            int i3 = vwd.a;
            h(vwd.b(i, i2, pj0Var, null, yxe.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            tud.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void z(int i, pj0 pj0Var, long j) {
        try {
            int i2 = vwd.a;
            this.h.A(vwd.b(i, 2, pj0Var, null, yxe.BROADCAST_ACTION_UNSPECIFIED), this.l, j);
        } catch (Throwable th) {
            tud.i("BillingClient", "Unable to log.", th);
        }
    }

    public dj0(yje yjeVar, Context context, nk nkVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = zod.a;
        this.c = "8.0.0";
        String w = w();
        this.d = w;
        this.g = context.getApplicationContext();
        wye x = hze.x();
        x.b();
        hze.v((hze) x.b);
        if (w != null) {
            x.b();
            hze.w((hze) x.b, w);
        }
        String packageName = this.g.getPackageName();
        x.b();
        hze.t((hze) x.b, packageName);
        x.b();
        hze.q((hze) x.b, nextLong);
        x.b();
        hze.u((hze) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        hze.n((hze) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            hze.o((hze) x.b, i2);
        } catch (Throwable th) {
            tud.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new vec(this.g, (hze) x.a());
        tud.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f = new oj0(this.g, null, this.h);
        this.x = yjeVar;
        this.g.getPackageName();
    }
}
