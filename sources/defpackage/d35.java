package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
public final class d35 implements Handler.Callback {
    public static final Status F = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status G = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object H = new Object();
    public static d35 I;
    public volatile boolean E;
    public int a;
    public boolean b;
    public lpb c;
    public oc4 d;
    public final Context e;
    public final y25 f;
    public final pob h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final qs w;
    public final qs x;
    public final ud9 y;

    public d35(Context context, Looper looper) {
        y25 y25Var = y25.e;
        this.a = 10000;
        this.b = false;
        boolean z = true;
        this.n = new AtomicInteger(1);
        this.r = new AtomicInteger(0);
        this.s = new ConcurrentHashMap(5, 0.75f, 1);
        this.w = new qs(0);
        this.x = new qs(0);
        this.E = true;
        this.e = context;
        ud9 ud9Var = new ud9(looper, this);
        this.y = ud9Var;
        this.f = y25Var;
        this.h = new pob(y25Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = aoe.d;
        if (bool == null) {
            bool = Boolean.valueOf((p1f.a() && packageManager.hasSystemFeature("android.hardware.type.automotive")) ? z : false);
            aoe.d = bool;
        }
        if (bool.booleanValue()) {
            this.E = false;
        }
        ud9Var.sendMessage(ud9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (H) {
            d35 d35Var = I;
            if (d35Var != null) {
                d35Var.r.incrementAndGet();
                ud9 ud9Var = d35Var.y;
                ud9Var.sendMessageAtFrontOfQueue(ud9Var.obtainMessage(10));
            }
        }
    }

    public static Status d(go goVar, zt2 zt2Var) {
        String str = goVar.b.c;
        String valueOf = String.valueOf(zt2Var);
        StringBuilder sb = new StringBuilder(str.length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(17, sb.toString(), zt2Var.c, zt2Var);
    }

    public static d35 e(Context context) {
        d35 d35Var;
        synchronized (H) {
            d35Var = I;
            if (d35Var == null) {
                Looper looper = rjf.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = y25.d;
                d35 d35Var2 = new d35(applicationContext, looper);
                I = d35Var2;
                d35Var = d35Var2;
            }
        }
        return d35Var;
    }

    public final dcd b(x25 x25Var) {
        go goVar = x25Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        dcd dcdVar = (dcd) concurrentHashMap.get(goVar);
        if (dcdVar == null) {
            dcdVar = new dcd(this, x25Var);
            concurrentHashMap.put(goVar, dcdVar);
        }
        if (dcdVar.b.w()) {
            this.x.add(goVar);
        }
        dcdVar.o();
        return dcdVar;
    }

    public final void c(com.google.android.gms.tasks.TaskCompletionSource r9, int r10, defpackage.x25 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d35.c(com.google.android.gms.tasks.TaskCompletionSource, int, x25):void");
    }

    public final boolean f() {
        if (!this.b) {
            ur9 ur9Var = (ur9) tr9.z().b;
            if (ur9Var == null || ur9Var.b) {
                int n = this.h.n(203400000);
                if (n != -1 && n != 0) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean g(zt2 zt2Var, int i) {
        PendingIntent pendingIntent;
        int intValue;
        y25 y25Var = this.f;
        y25Var.getClass();
        Context context = this.e;
        if (!qt5.f(context)) {
            boolean b = zt2Var.b();
            int i2 = zt2Var.b;
            if (b) {
                pendingIntent = zt2Var.c;
            } else {
                pendingIntent = null;
                Intent a = y25Var.a(i2, context, null);
                if (a != null) {
                    pendingIntent = PendingIntent.getActivity(context, 0, a, 201326592);
                }
            }
            if (pendingIntent != null) {
                int i3 = GoogleApiActivity.b;
                Intent intent = new Intent(context, GoogleApiActivity.class);
                intent.putExtra("pending_intent", pendingIntent);
                intent.putExtra("failing_client_id", i);
                intent.putExtra("notify_manager", true);
                y25Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, kdd.a | 134217728));
                Integer num = zt2Var.e;
                if (num == null) {
                    intValue = -1;
                } else {
                    intValue = num.intValue();
                }
                int i4 = intValue;
                wbd wbdVar = new wbd(i4, zt2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                oc4 oc4Var = y25Var.c;
                oc4 oc4Var2 = oc4Var;
                if (oc4Var == null) {
                    ?? x25Var = new x25(context, oc4.n, vn.g, w25.c);
                    y25Var.c = x25Var;
                    oc4Var2 = x25Var;
                }
                zob b2 = apb.b();
                b2.c = new ha4[]{kod.b};
                b2.b = false;
                b2.a = new wm8(wbdVar, (byte) 28);
                oc4Var2.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(zt2 zt2Var, int i) {
        if (!g(zt2Var, i)) {
            ud9 ud9Var = this.y;
            ud9Var.sendMessage(ud9Var.obtainMessage(5, i, 0, zt2Var));
        }
    }

    @Override
    public final boolean handleMessage(android.os.Message r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d35.handleMessage(android.os.Message):boolean");
    }
}
