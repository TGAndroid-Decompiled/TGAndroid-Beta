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
public final class i65 implements Handler.Callback {
    public static final Status F = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status G = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object H = new Object();
    public static i65 I;
    public volatile boolean E;
    public int a;
    public boolean b;
    public mub c;
    public pe4 d;
    public final Context e;
    public final d65 f;
    public final qgc h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final rt w;
    public final rt x;
    public final ai9 y;

    public i65(Context context, Looper looper) {
        d65 d65Var = d65.e;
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
        ai9 ai9Var = new ai9(looper, this);
        this.y = ai9Var;
        this.f = d65Var;
        this.h = new qgc(d65Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = ote.d;
        if (bool == null) {
            bool = Boolean.valueOf((e7f.a() && packageManager.hasSystemFeature("android.hardware.type.automotive")) ? z : false);
            ote.d = bool;
        }
        if (bool.booleanValue()) {
            this.E = false;
        }
        ai9Var.sendMessage(ai9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (H) {
            i65 i65Var = I;
            if (i65Var != null) {
                i65Var.r.incrementAndGet();
                ai9 ai9Var = i65Var.y;
                ai9Var.sendMessageAtFrontOfQueue(ai9Var.obtainMessage(10));
            }
        }
    }

    public static Status d(hp hpVar, mv2 mv2Var) {
        String str = hpVar.b.c;
        String valueOf = String.valueOf(mv2Var);
        StringBuilder sb = new StringBuilder(str.length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(17, sb.toString(), mv2Var.c, mv2Var);
    }

    public static i65 e(Context context) {
        i65 i65Var;
        synchronized (H) {
            i65Var = I;
            if (i65Var == null) {
                Looper looper = zof.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = d65.d;
                i65 i65Var2 = new i65(applicationContext, looper);
                I = i65Var2;
                i65Var = i65Var2;
            }
        }
        return i65Var;
    }

    public final khd b(c65 c65Var) {
        hp hpVar = c65Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        khd khdVar = (khd) concurrentHashMap.get(hpVar);
        if (khdVar == null) {
            khdVar = new khd(this, c65Var);
            concurrentHashMap.put(hpVar, khdVar);
        }
        if (khdVar.b.w()) {
            this.x.add(hpVar);
        }
        khdVar.o();
        return khdVar;
    }

    public final void c(com.google.android.gms.tasks.TaskCompletionSource r9, int r10, defpackage.c65 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i65.c(com.google.android.gms.tasks.TaskCompletionSource, int, c65):void");
    }

    public final boolean f() {
        if (!this.b) {
            zv9 zv9Var = (zv9) yv9.z().b;
            if (zv9Var == null || zv9Var.b) {
                int z = this.h.z(203400000);
                if (z != -1 && z != 0) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean g(mv2 mv2Var, int i) {
        PendingIntent pendingIntent;
        int intValue;
        d65 d65Var = this.f;
        d65Var.getClass();
        Context context = this.e;
        if (!yw5.f(context)) {
            boolean b = mv2Var.b();
            int i2 = mv2Var.b;
            if (b) {
                pendingIntent = mv2Var.c;
            } else {
                pendingIntent = null;
                Intent a = d65Var.a(i2, context, null);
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
                d65Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, rid.a | 134217728));
                Integer num = mv2Var.e;
                if (num == null) {
                    intValue = -1;
                } else {
                    intValue = num.intValue();
                }
                int i4 = intValue;
                dhd dhdVar = new dhd(i4, mv2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                pe4 pe4Var = d65Var.c;
                pe4 pe4Var2 = pe4Var;
                if (pe4Var == null) {
                    ?? c65Var = new c65(context, pe4.n, xo.g, b65.c);
                    d65Var.c = c65Var;
                    pe4Var2 = c65Var;
                }
                xtb b2 = ytb.b();
                b2.c = new xb4[]{std.b};
                b2.b = false;
                b2.a = new vid(dhdVar, (byte) 0);
                pe4Var2.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(mv2 mv2Var, int i) {
        if (!g(mv2Var, i)) {
            ai9 ai9Var = this.y;
            ai9Var.sendMessage(ai9Var.obtainMessage(5, i, 0, mv2Var));
        }
    }

    @Override
    public final boolean handleMessage(android.os.Message r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i65.handleMessage(android.os.Message):boolean");
    }
}
