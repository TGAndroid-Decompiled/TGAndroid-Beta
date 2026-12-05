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
public final class g45 implements Handler.Callback {
    public static final Status F = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status G = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object H = new Object();
    public static g45 I;
    public volatile boolean E;
    public int a;
    public boolean b;
    public trb c;
    public sd4 d;
    public final Context e;
    public final b45 f;
    public final dkb h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final et w;
    public final et x;
    public final qf9 y;

    public g45(Context context, Looper looper) {
        b45 b45Var = b45.e;
        this.a = 10000;
        this.b = false;
        boolean z = true;
        this.n = new AtomicInteger(1);
        this.r = new AtomicInteger(0);
        this.s = new ConcurrentHashMap(5, 0.75f, 1);
        this.w = new et(0);
        this.x = new et(0);
        this.E = true;
        this.e = context;
        qf9 qf9Var = new qf9(looper, this);
        this.y = qf9Var;
        this.f = b45Var;
        this.h = new dkb(b45Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = pqe.d;
        if (bool == null) {
            bool = Boolean.valueOf((i4f.a() && packageManager.hasSystemFeature("android.hardware.type.automotive")) ? z : false);
            pqe.d = bool;
        }
        if (bool.booleanValue()) {
            this.E = false;
        }
        qf9Var.sendMessage(qf9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (H) {
            g45 g45Var = I;
            if (g45Var != null) {
                g45Var.r.incrementAndGet();
                qf9 qf9Var = g45Var.y;
                qf9Var.sendMessageAtFrontOfQueue(qf9Var.obtainMessage(10));
            }
        }
    }

    public static Status d(uo uoVar, su2 su2Var) {
        String str = uoVar.b.c;
        String valueOf = String.valueOf(su2Var);
        StringBuilder sb = new StringBuilder(str.length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(17, sb.toString(), su2Var.c, su2Var);
    }

    public static g45 e(Context context) {
        g45 g45Var;
        synchronized (H) {
            g45Var = I;
            if (g45Var == null) {
                Looper looper = gmf.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = b45.d;
                g45 g45Var2 = new g45(applicationContext, looper);
                I = g45Var2;
                g45Var = g45Var2;
            }
        }
        return g45Var;
    }

    public final red b(a45 a45Var) {
        uo uoVar = a45Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        red redVar = (red) concurrentHashMap.get(uoVar);
        if (redVar == null) {
            redVar = new red(this, a45Var);
            concurrentHashMap.put(uoVar, redVar);
        }
        if (redVar.b.w()) {
            this.x.add(uoVar);
        }
        redVar.o();
        return redVar;
    }

    public final void c(com.google.android.gms.tasks.TaskCompletionSource r9, int r10, defpackage.a45 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g45.c(com.google.android.gms.tasks.TaskCompletionSource, int, a45):void");
    }

    public final boolean f() {
        if (!this.b) {
            rt9 rt9Var = (rt9) qt9.z().b;
            if (rt9Var == null || rt9Var.b) {
                int B = this.h.B(203400000);
                if (B != -1 && B != 0) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean g(su2 su2Var, int i) {
        PendingIntent pendingIntent;
        int intValue;
        b45 b45Var = this.f;
        b45Var.getClass();
        Context context = this.e;
        if (!tu5.f(context)) {
            boolean b = su2Var.b();
            int i2 = su2Var.b;
            if (b) {
                pendingIntent = su2Var.c;
            } else {
                pendingIntent = null;
                Intent a = b45Var.a(i2, context, null);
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
                b45Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, yfd.a | 134217728));
                Integer num = su2Var.e;
                if (num == null) {
                    intValue = -1;
                } else {
                    intValue = num.intValue();
                }
                int i4 = intValue;
                ked kedVar = new ked(i4, su2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                sd4 sd4Var = b45Var.c;
                sd4 sd4Var2 = sd4Var;
                if (sd4Var == null) {
                    ?? a45Var = new a45(context, sd4.n, ko.g, z35.c);
                    b45Var.c = a45Var;
                    sd4Var2 = a45Var;
                }
                grb b2 = hrb.b();
                b2.c = new ab4[]{ard.b};
                b2.b = false;
                b2.a = new mc9(kedVar, (byte) 23);
                sd4Var2.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(su2 su2Var, int i) {
        if (!g(su2Var, i)) {
            qf9 qf9Var = this.y;
            qf9Var.sendMessage(qf9Var.obtainMessage(5, i, 0, su2Var));
        }
    }

    @Override
    public final boolean handleMessage(android.os.Message r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g45.handleMessage(android.os.Message):boolean");
    }
}
