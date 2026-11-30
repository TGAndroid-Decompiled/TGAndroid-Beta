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
public final class k15 implements Handler.Callback {
    public static final Status F = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status G = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object H = new Object();
    public static k15 I;
    public volatile boolean E;
    public int a;
    public boolean b;
    public xmb c;
    public mb4 d;
    public final Context e;
    public final f15 f;
    public final qkc h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final rs w;
    public final rs x;
    public final jb9 y;

    public k15(Context context, Looper looper) {
        f15 f15Var = f15.e;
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
        jb9 jb9Var = new jb9(looper, this);
        this.y = jb9Var;
        this.f = f15Var;
        this.h = new qkc(f15Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = ale.d;
        if (bool == null) {
            bool = Boolean.valueOf((pye.a() && packageManager.hasSystemFeature("android.hardware.type.automotive")) ? z : false);
            ale.d = bool;
        }
        if (bool.booleanValue()) {
            this.E = false;
        }
        jb9Var.sendMessage(jb9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (H) {
            k15 k15Var = I;
            if (k15Var != null) {
                k15Var.r.incrementAndGet();
                jb9 jb9Var = k15Var.y;
                jb9Var.sendMessageAtFrontOfQueue(jb9Var.obtainMessage(10));
            }
        }
    }

    public static Status d(go goVar, ft2 ft2Var) {
        String str = goVar.b.c;
        String valueOf = String.valueOf(ft2Var);
        StringBuilder sb = new StringBuilder(str.length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(17, sb.toString(), ft2Var.c, ft2Var);
    }

    public static k15 e(Context context) {
        k15 k15Var;
        synchronized (H) {
            k15Var = I;
            if (k15Var == null) {
                Looper looper = xgf.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = f15.d;
                k15 k15Var2 = new k15(applicationContext, looper);
                I = k15Var2;
                k15Var = k15Var2;
            }
        }
        return k15Var;
    }

    public final i9d b(e15 e15Var) {
        go goVar = e15Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        i9d i9dVar = (i9d) concurrentHashMap.get(goVar);
        if (i9dVar == null) {
            i9dVar = new i9d(this, e15Var);
            concurrentHashMap.put(goVar, i9dVar);
        }
        if (i9dVar.b.w()) {
            this.x.add(goVar);
        }
        i9dVar.o();
        return i9dVar;
    }

    public final void c(com.google.android.gms.tasks.TaskCompletionSource r9, int r10, defpackage.e15 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k15.c(com.google.android.gms.tasks.TaskCompletionSource, int, e15):void");
    }

    public final boolean f() {
        if (!this.b) {
            lp9 lp9Var = (lp9) kp9.I0().b;
            if (lp9Var == null || lp9Var.b) {
                int f = this.h.f(203400000);
                if (f != -1 && f != 0) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean g(ft2 ft2Var, int i) {
        PendingIntent pendingIntent;
        int intValue;
        f15 f15Var = this.f;
        f15Var.getClass();
        Context context = this.e;
        if (!pr5.f(context)) {
            boolean b = ft2Var.b();
            int i2 = ft2Var.b;
            if (b) {
                pendingIntent = ft2Var.c;
            } else {
                pendingIntent = null;
                Intent a = f15Var.a(i2, context, null);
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
                f15Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, pad.a | 134217728));
                Integer num = ft2Var.e;
                if (num == null) {
                    intValue = -1;
                } else {
                    intValue = num.intValue();
                }
                int i4 = intValue;
                b9d b9dVar = new b9d(i4, ft2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                mb4 mb4Var = f15Var.c;
                mb4 mb4Var2 = mb4Var;
                if (mb4Var == null) {
                    ?? e15Var = new e15(context, mb4.n, vn.g, d15.c);
                    f15Var.c = e15Var;
                    mb4Var2 = e15Var;
                }
                lmb b2 = mmb.b();
                b2.c = new j94[]{jld.b};
                b2.b = false;
                b2.a = new us8(b9dVar, (byte) 28);
                mb4Var2.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(ft2 ft2Var, int i) {
        if (!g(ft2Var, i)) {
            jb9 jb9Var = this.y;
            jb9Var.sendMessage(jb9Var.obtainMessage(5, i, 0, ft2Var));
        }
    }

    @Override
    public final boolean handleMessage(android.os.Message r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k15.handleMessage(android.os.Message):boolean");
    }
}
