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
public final class c35 implements Handler.Callback {
    public static final Status F = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status G = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object H = new Object();
    public static c35 I;
    public volatile boolean E;
    public int a;
    public boolean b;
    public ipb c;
    public nc4 d;
    public final Context e;
    public final x25 f;
    public final mob h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final qs w;
    public final qs x;
    public final rd9 y;

    public c35(Context context, Looper looper) {
        x25 x25Var = x25.e;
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
        rd9 rd9Var = new rd9(looper, this);
        this.y = rd9Var;
        this.f = x25Var;
        this.h = new mob(x25Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = xne.d;
        if (bool == null) {
            bool = Boolean.valueOf((m1f.a() && packageManager.hasSystemFeature("android.hardware.type.automotive")) ? z : false);
            xne.d = bool;
        }
        if (bool.booleanValue()) {
            this.E = false;
        }
        rd9Var.sendMessage(rd9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (H) {
            c35 c35Var = I;
            if (c35Var != null) {
                c35Var.r.incrementAndGet();
                rd9 rd9Var = c35Var.y;
                rd9Var.sendMessageAtFrontOfQueue(rd9Var.obtainMessage(10));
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

    public static c35 e(Context context) {
        c35 c35Var;
        synchronized (H) {
            c35Var = I;
            if (c35Var == null) {
                Looper looper = ojf.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = x25.d;
                c35 c35Var2 = new c35(applicationContext, looper);
                I = c35Var2;
                c35Var = c35Var2;
            }
        }
        return c35Var;
    }

    public final acd b(w25 w25Var) {
        go goVar = w25Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        acd acdVar = (acd) concurrentHashMap.get(goVar);
        if (acdVar == null) {
            acdVar = new acd(this, w25Var);
            concurrentHashMap.put(goVar, acdVar);
        }
        if (acdVar.b.w()) {
            this.x.add(goVar);
        }
        acdVar.o();
        return acdVar;
    }

    public final void c(com.google.android.gms.tasks.TaskCompletionSource r9, int r10, defpackage.w25 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c35.c(com.google.android.gms.tasks.TaskCompletionSource, int, w25):void");
    }

    public final boolean f() {
        if (!this.b) {
            rr9 rr9Var = (rr9) qr9.z().b;
            if (rr9Var == null || rr9Var.b) {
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
        x25 x25Var = this.f;
        x25Var.getClass();
        Context context = this.e;
        if (!pt5.f(context)) {
            boolean b = zt2Var.b();
            int i2 = zt2Var.b;
            if (b) {
                pendingIntent = zt2Var.c;
            } else {
                pendingIntent = null;
                Intent a = x25Var.a(i2, context, null);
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
                x25Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, hdd.a | 134217728));
                Integer num = zt2Var.e;
                if (num == null) {
                    intValue = -1;
                } else {
                    intValue = num.intValue();
                }
                int i4 = intValue;
                tbd tbdVar = new tbd(i4, zt2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                nc4 nc4Var = x25Var.c;
                nc4 nc4Var2 = nc4Var;
                if (nc4Var == null) {
                    ?? w25Var = new w25(context, nc4.n, vn.g, v25.c);
                    x25Var.c = w25Var;
                    nc4Var2 = w25Var;
                }
                wob b2 = xob.b();
                b2.c = new ga4[]{hod.b};
                b2.b = false;
                b2.a = new tm8(tbdVar, (byte) 28);
                nc4Var2.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(zt2 zt2Var, int i) {
        if (!g(zt2Var, i)) {
            rd9 rd9Var = this.y;
            rd9Var.sendMessage(rd9Var.obtainMessage(5, i, 0, zt2Var));
        }
    }

    @Override
    public final boolean handleMessage(android.os.Message r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c35.handleMessage(android.os.Message):boolean");
    }
}
