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
public final class e25 implements Handler.Callback {
    public static final Status F = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status G = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object H = new Object();
    public static e25 I;
    public volatile boolean E;
    public int a;
    public boolean b;
    public fob c;
    public sb4 d;
    public final Context e;
    public final z15 f;
    public final ylc h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final rs w;
    public final rs x;
    public final qc9 y;

    public e25(Context context, Looper looper) {
        z15 z15Var = z15.e;
        this.a = 10000;
        this.b = false;
        boolean z = true;
        this.n = new AtomicInteger(1);
        this.r = new AtomicInteger(0);
        this.s = new ConcurrentHashMap(5, 0.75f, 1);
        this.w = new rs(0);
        this.x = new rs(0);
        this.E = true;
        this.e = context;
        qc9 qc9Var = new qc9(looper, this);
        this.y = qc9Var;
        this.f = z15Var;
        this.h = new ylc(z15Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = xme.d;
        if (bool == null) {
            bool = Boolean.valueOf((m0f.a() && packageManager.hasSystemFeature("android.hardware.type.automotive")) ? z : false);
            xme.d = bool;
        }
        if (bool.booleanValue()) {
            this.E = false;
        }
        qc9Var.sendMessage(qc9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (H) {
            e25 e25Var = I;
            if (e25Var != null) {
                e25Var.r.incrementAndGet();
                qc9 qc9Var = e25Var.y;
                qc9Var.sendMessageAtFrontOfQueue(qc9Var.obtainMessage(10));
            }
        }
    }

    public static Status d(ho hoVar, gt2 gt2Var) {
        String str = hoVar.b.c;
        String valueOf = String.valueOf(gt2Var);
        StringBuilder sb = new StringBuilder(str.length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(17, sb.toString(), gt2Var.c, gt2Var);
    }

    public static e25 e(Context context) {
        e25 e25Var;
        synchronized (H) {
            e25Var = I;
            if (e25Var == null) {
                Looper looper = pif.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = z15.d;
                e25 e25Var2 = new e25(applicationContext, looper);
                I = e25Var2;
                e25Var = e25Var2;
            }
        }
        return e25Var;
    }

    public final abd b(y15 y15Var) {
        ho hoVar = y15Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        abd abdVar = (abd) concurrentHashMap.get(hoVar);
        if (abdVar == null) {
            abdVar = new abd(this, y15Var);
            concurrentHashMap.put(hoVar, abdVar);
        }
        if (abdVar.b.w()) {
            this.x.add(hoVar);
        }
        abdVar.o();
        return abdVar;
    }

    public final void c(com.google.android.gms.tasks.TaskCompletionSource r9, int r10, defpackage.y15 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e25.c(com.google.android.gms.tasks.TaskCompletionSource, int, y15):void");
    }

    public final boolean f() {
        if (!this.b) {
            sq9 sq9Var = (sq9) rq9.E0().b;
            if (sq9Var == null || sq9Var.b) {
                int g = this.h.g(203400000);
                if (g != -1 && g != 0) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean g(gt2 gt2Var, int i) {
        PendingIntent pendingIntent;
        int intValue;
        z15 z15Var = this.f;
        z15Var.getClass();
        Context context = this.e;
        if (!ss5.f(context)) {
            boolean b = gt2Var.b();
            int i2 = gt2Var.b;
            if (b) {
                pendingIntent = gt2Var.c;
            } else {
                pendingIntent = null;
                Intent a = z15Var.a(i2, context, null);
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
                z15Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, hcd.a | 134217728));
                Integer num = gt2Var.e;
                if (num == null) {
                    intValue = -1;
                } else {
                    intValue = num.intValue();
                }
                int i4 = intValue;
                tad tadVar = new tad(i4, gt2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                sb4 sb4Var = z15Var.c;
                sb4 sb4Var2 = sb4Var;
                if (sb4Var == null) {
                    ?? y15Var = new y15(context, sb4.n, wn.g, x15.c);
                    z15Var.c = y15Var;
                    sb4Var2 = y15Var;
                }
                tnb b2 = unb.b();
                b2.c = new l94[]{gnd.b};
                b2.b = false;
                b2.a = new du8(tadVar, (byte) 26);
                sb4Var2.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(gt2 gt2Var, int i) {
        if (!g(gt2Var, i)) {
            qc9 qc9Var = this.y;
            qc9Var.sendMessage(qc9Var.obtainMessage(5, i, 0, gt2Var));
        }
    }

    @Override
    public final boolean handleMessage(android.os.Message r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e25.handleMessage(android.os.Message):boolean");
    }
}
