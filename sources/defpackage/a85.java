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
public final class a85 implements Handler.Callback {
    public static final Status I = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status J = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object K = new Object();
    public static a85 L;
    public volatile boolean H;
    public int a;
    public boolean b;
    public die c;
    public if4 d;
    public final Context e;
    public final v75 f;
    public final uk9 h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final du w;
    public final du x;
    public final yi9 y;

    public a85(Context context, Looper looper) {
        v75 v75Var = v75.e;
        this.a = 10000;
        this.b = false;
        boolean z = true;
        this.n = new AtomicInteger(1);
        this.r = new AtomicInteger(0);
        this.s = new ConcurrentHashMap(5, 0.75f, 1);
        this.w = new du(0);
        this.x = new du(0);
        this.H = true;
        this.e = context;
        yi9 yi9Var = new yi9(looper, this);
        this.y = yi9Var;
        this.f = v75Var;
        this.h = new uk9(v75Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = rkh.d;
        if (bool == null) {
            bool = Boolean.valueOf((kyh.a() && packageManager.hasSystemFeature("android.hardware.type.automotive")) ? z : false);
            rkh.d = bool;
        }
        if (bool.booleanValue()) {
            this.H = false;
        }
        yi9Var.sendMessage(yi9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (K) {
            a85 a85Var = L;
            if (a85Var != null) {
                a85Var.r.incrementAndGet();
                yi9 yi9Var = a85Var.y;
                yi9Var.sendMessageAtFrontOfQueue(yi9Var.obtainMessage(10));
            }
        }
    }

    public static Status d(tp tpVar, wu2 wu2Var) {
        String str = tpVar.b.c;
        String valueOf = String.valueOf(wu2Var);
        StringBuilder sb = new StringBuilder(str.length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(17, sb.toString(), wu2Var.c, wu2Var);
    }

    public static a85 e(Context context) {
        a85 a85Var;
        synchronized (K) {
            a85Var = L;
            if (a85Var == null) {
                Looper looper = efi.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = v75.d;
                a85 a85Var2 = new a85(applicationContext, looper);
                L = a85Var2;
                a85Var = a85Var2;
            }
        }
        return a85Var;
    }

    public final y7g b(u75 u75Var) {
        tp tpVar = u75Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        y7g y7gVar = (y7g) concurrentHashMap.get(tpVar);
        if (y7gVar == null) {
            y7gVar = new y7g(this, u75Var);
            concurrentHashMap.put(tpVar, y7gVar);
        }
        if (y7gVar.b.w()) {
            this.x.add(tpVar);
        }
        y7gVar.o();
        return y7gVar;
    }

    public final void c(com.google.android.gms.tasks.TaskCompletionSource r9, int r10, defpackage.u75 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a85.c(com.google.android.gms.tasks.TaskCompletionSource, int, u75):void");
    }

    public final boolean f() {
        if (!this.b) {
            tw9 tw9Var = (tw9) sw9.I0().b;
            if (tw9Var == null || tw9Var.b) {
                int Q0 = this.h.Q0(203400000);
                if (Q0 != -1 && Q0 != 0) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean g(wu2 wu2Var, int i) {
        PendingIntent pendingIntent;
        int intValue;
        v75 v75Var = this.f;
        v75Var.getClass();
        Context context = this.e;
        if (!ix5.f(context)) {
            boolean b = wu2Var.b();
            int i2 = wu2Var.b;
            if (b) {
                pendingIntent = wu2Var.c;
            } else {
                pendingIntent = null;
                Intent a = v75Var.a(i2, context, null);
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
                v75Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, f9g.a | 134217728));
                Integer num = wu2Var.e;
                if (num == null) {
                    intValue = -1;
                } else {
                    intValue = num.intValue();
                }
                int i4 = intValue;
                r7g r7gVar = new r7g(i4, wu2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                if4 if4Var = v75Var.c;
                if4 if4Var2 = if4Var;
                if (if4Var == null) {
                    ?? u75Var = new u75(context, if4.n, jp.g, t75.c);
                    v75Var.c = u75Var;
                    if4Var2 = u75Var;
                }
                the b2 = uhe.b();
                b2.c = new tc4[]{dkg.b};
                b2.b = false;
                b2.a = new whe(r7gVar, (byte) 9);
                if4Var2.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(wu2 wu2Var, int i) {
        if (!g(wu2Var, i)) {
            yi9 yi9Var = this.y;
            yi9Var.sendMessage(yi9Var.obtainMessage(5, i, 0, wu2Var));
        }
    }

    @Override
    public final boolean handleMessage(android.os.Message r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a85.handleMessage(android.os.Message):boolean");
    }
}
