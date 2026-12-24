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
public final class t65 implements Handler.Callback {
    public static final Status F = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status G = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object H = new Object();
    public static t65 I;
    public volatile boolean E;
    public int a;
    public boolean b;
    public wwb c;
    public ne4 d;
    public final Context e;
    public final o65 f;
    public final zob h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final rt w;
    public final rt x;
    public final yj9 y;

    public t65(Context context, Looper looper) {
        o65 o65Var = o65.e;
        this.a = 10000;
        this.b = false;
        boolean z = true;
        this.n = new AtomicInteger(1);
        this.r = new AtomicInteger(0);
        this.s = new ConcurrentHashMap(5, 0.75f, 1);
        this.w = new rt(0);
        this.x = new rt(0);
        this.E = true;
        this.e = context;
        yj9 yj9Var = new yj9(looper, this);
        this.y = yj9Var;
        this.f = o65Var;
        this.h = new zob(o65Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = twe.d;
        if (bool == null) {
            bool = Boolean.valueOf((naf.a() && packageManager.hasSystemFeature("android.hardware.type.automotive")) ? z : false);
            twe.d = bool;
        }
        if (bool.booleanValue()) {
            this.E = false;
        }
        yj9Var.sendMessage(yj9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (H) {
            t65 t65Var = I;
            if (t65Var != null) {
                t65Var.r.incrementAndGet();
                yj9 yj9Var = t65Var.y;
                yj9Var.sendMessageAtFrontOfQueue(yj9Var.obtainMessage(10));
            }
        }
    }

    public static Status d(hp hpVar, kv2 kv2Var) {
        String str = hpVar.b.c;
        String valueOf = String.valueOf(kv2Var);
        StringBuilder sb = new StringBuilder(str.length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(17, sb.toString(), kv2Var.c, kv2Var);
    }

    public static t65 e(Context context) {
        t65 t65Var;
        synchronized (H) {
            t65Var = I;
            if (t65Var == null) {
                Looper looper = msf.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = o65.d;
                t65 t65Var2 = new t65(applicationContext, looper);
                I = t65Var2;
                t65Var = t65Var2;
            }
        }
        return t65Var;
    }

    public final ykd b(n65 n65Var) {
        hp hpVar = n65Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        ykd ykdVar = (ykd) concurrentHashMap.get(hpVar);
        if (ykdVar == null) {
            ykdVar = new ykd(this, n65Var);
            concurrentHashMap.put(hpVar, ykdVar);
        }
        if (ykdVar.b.w()) {
            this.x.add(hpVar);
        }
        ykdVar.o();
        return ykdVar;
    }

    public final void c(com.google.android.gms.tasks.TaskCompletionSource r9, int r10, defpackage.n65 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t65.c(com.google.android.gms.tasks.TaskCompletionSource, int, n65):void");
    }

    public final boolean f() {
        if (!this.b) {
            wx9 wx9Var = (wx9) vx9.a0().b;
            if (wx9Var == null || wx9Var.b) {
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

    public final boolean g(kv2 kv2Var, int i) {
        PendingIntent pendingIntent;
        int intValue;
        o65 o65Var = this.f;
        o65Var.getClass();
        Context context = this.e;
        if (!mx5.f(context)) {
            boolean b = kv2Var.b();
            int i2 = kv2Var.b;
            if (b) {
                pendingIntent = kv2Var.c;
            } else {
                pendingIntent = null;
                Intent a = o65Var.a(i2, context, null);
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
                o65Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, fmd.a | 134217728));
                Integer num = kv2Var.e;
                if (num == null) {
                    intValue = -1;
                } else {
                    intValue = num.intValue();
                }
                int i4 = intValue;
                rkd rkdVar = new rkd(i4, kv2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                ne4 ne4Var = o65Var.c;
                ne4 ne4Var2 = ne4Var;
                if (ne4Var == null) {
                    ?? n65Var = new n65(context, ne4.n, xo.g, m65.c);
                    o65Var.c = n65Var;
                    ne4Var2 = n65Var;
                }
                kwb b2 = lwb.b();
                b2.c = new vb4[]{bxd.b};
                b2.b = false;
                b2.a = new dgd(rkdVar, (byte) 2);
                ne4Var2.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(kv2 kv2Var, int i) {
        if (!g(kv2Var, i)) {
            yj9 yj9Var = this.y;
            yj9Var.sendMessage(yj9Var.obtainMessage(5, i, 0, kv2Var));
        }
    }

    @Override
    public final boolean handleMessage(android.os.Message r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t65.handleMessage(android.os.Message):boolean");
    }
}
