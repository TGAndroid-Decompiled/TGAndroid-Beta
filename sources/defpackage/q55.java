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
public final class q55 implements Handler.Callback {
    public static final Status F = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status G = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object H = new Object();
    public static q55 I;
    public volatile boolean E;
    public int a;
    public boolean b;
    public wsb c;
    public ae4 d;
    public final Context e;
    public final l55 f;
    public final vec h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final qt w;
    public final qt x;
    public final eh9 y;

    public q55(Context context, Looper looper) {
        l55 l55Var = l55.e;
        this.a = 10000;
        this.b = false;
        boolean z = true;
        this.n = new AtomicInteger(1);
        this.r = new AtomicInteger(0);
        this.s = new ConcurrentHashMap(5, 0.75f, 1);
        this.w = new qt(0);
        this.x = new qt(0);
        this.E = true;
        this.e = context;
        eh9 eh9Var = new eh9(looper, this);
        this.y = eh9Var;
        this.f = l55Var;
        this.h = new vec(l55Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = nre.d;
        if (bool == null) {
            bool = Boolean.valueOf((j5f.a() && packageManager.hasSystemFeature("android.hardware.type.automotive")) ? z : false);
            nre.d = bool;
        }
        if (bool.booleanValue()) {
            this.E = false;
        }
        eh9Var.sendMessage(eh9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (H) {
            q55 q55Var = I;
            if (q55Var != null) {
                q55Var.r.incrementAndGet();
                eh9 eh9Var = q55Var.y;
                eh9Var.sendMessageAtFrontOfQueue(eh9Var.obtainMessage(10));
            }
        }
    }

    public static Status d(gp gpVar, bv2 bv2Var) {
        String str = gpVar.b.c;
        String valueOf = String.valueOf(bv2Var);
        StringBuilder sb = new StringBuilder(str.length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(17, sb.toString(), bv2Var.c, bv2Var);
    }

    public static q55 e(Context context) {
        q55 q55Var;
        synchronized (H) {
            q55Var = I;
            if (q55Var == null) {
                Looper looper = fnf.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = l55.d;
                q55 q55Var2 = new q55(applicationContext, looper);
                I = q55Var2;
                q55Var = q55Var2;
            }
        }
        return q55Var;
    }

    public final qfd b(k55 k55Var) {
        gp gpVar = k55Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        qfd qfdVar = (qfd) concurrentHashMap.get(gpVar);
        if (qfdVar == null) {
            qfdVar = new qfd(this, k55Var);
            concurrentHashMap.put(gpVar, qfdVar);
        }
        if (qfdVar.b.w()) {
            this.x.add(gpVar);
        }
        qfdVar.o();
        return qfdVar;
    }

    public final void c(com.google.android.gms.tasks.TaskCompletionSource r9, int r10, defpackage.k55 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q55.c(com.google.android.gms.tasks.TaskCompletionSource, int, k55):void");
    }

    public final boolean f() {
        if (!this.b) {
            yu9 yu9Var = (yu9) xu9.I().b;
            if (yu9Var == null || yu9Var.b) {
                int x = this.h.x(203400000);
                if (x != -1 && x != 0) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean g(bv2 bv2Var, int i) {
        PendingIntent pendingIntent;
        int intValue;
        l55 l55Var = this.f;
        l55Var.getClass();
        Context context = this.e;
        if (!cw5.f(context)) {
            boolean b = bv2Var.b();
            int i2 = bv2Var.b;
            if (b) {
                pendingIntent = bv2Var.c;
            } else {
                pendingIntent = null;
                Intent a = l55Var.a(i2, context, null);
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
                l55Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, xgd.a | 134217728));
                Integer num = bv2Var.e;
                if (num == null) {
                    intValue = -1;
                } else {
                    intValue = num.intValue();
                }
                int i4 = intValue;
                jfd jfdVar = new jfd(i4, bv2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                ae4 ae4Var = l55Var.c;
                ae4 ae4Var2 = ae4Var;
                if (ae4Var == null) {
                    ?? k55Var = new k55(context, ae4.n, wo.g, j55.c);
                    l55Var.c = k55Var;
                    ae4Var2 = k55Var;
                }
                isb b2 = jsb.b();
                b2.c = new ib4[]{xrd.b};
                b2.b = false;
                b2.a = new dk9(jfdVar, (byte) 21);
                ae4Var2.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(bv2 bv2Var, int i) {
        if (!g(bv2Var, i)) {
            eh9 eh9Var = this.y;
            eh9Var.sendMessage(eh9Var.obtainMessage(5, i, 0, bv2Var));
        }
    }

    @Override
    public final boolean handleMessage(android.os.Message r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q55.handleMessage(android.os.Message):boolean");
    }
}
