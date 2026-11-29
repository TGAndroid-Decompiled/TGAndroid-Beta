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
public final class f25 implements Handler.Callback {
    public static final Status F = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status G = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object H = new Object();
    public static f25 I;
    public volatile boolean E;
    public int a;
    public boolean b;
    public jnb c;
    public tb4 d;
    public final Context e;
    public final a25 f;
    public final nmb h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final st w;
    public final st x;
    public final tb9 y;

    public f25(Context context, Looper looper) {
        a25 a25Var = a25.e;
        this.a = 10000;
        this.b = false;
        boolean z = true;
        this.n = new AtomicInteger(1);
        this.r = new AtomicInteger(0);
        this.s = new ConcurrentHashMap(5, 0.75f, 1);
        this.w = new st(0);
        this.x = new st(0);
        this.E = true;
        this.e = context;
        tb9 tb9Var = new tb9(looper, this);
        this.y = tb9Var;
        this.f = a25Var;
        this.h = new nmb(a25Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = nle.d;
        if (bool == null) {
            bool = Boolean.valueOf((bze.a() && packageManager.hasSystemFeature("android.hardware.type.automotive")) ? z : false);
            nle.d = bool;
        }
        if (bool.booleanValue()) {
            this.E = false;
        }
        tb9Var.sendMessage(tb9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (H) {
            f25 f25Var = I;
            if (f25Var != null) {
                f25Var.r.incrementAndGet();
                tb9 tb9Var = f25Var.y;
                tb9Var.sendMessageAtFrontOfQueue(tb9Var.obtainMessage(10));
            }
        }
    }

    public static Status d(hp hpVar, cu2 cu2Var) {
        String str = hpVar.b.c;
        String valueOf = String.valueOf(cu2Var);
        StringBuilder sb = new StringBuilder(str.length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(17, sb.toString(), cu2Var.c, cu2Var);
    }

    public static f25 e(Context context) {
        f25 f25Var;
        synchronized (H) {
            f25Var = I;
            if (f25Var == null) {
                Looper looper = jhf.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = a25.d;
                f25 f25Var2 = new f25(applicationContext, looper);
                I = f25Var2;
                f25Var = f25Var2;
            }
        }
        return f25Var;
    }

    public final u9d b(z15 z15Var) {
        hp hpVar = z15Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        u9d u9dVar = (u9d) concurrentHashMap.get(hpVar);
        if (u9dVar == null) {
            u9dVar = new u9d(this, z15Var);
            concurrentHashMap.put(hpVar, u9dVar);
        }
        if (u9dVar.b.w()) {
            this.x.add(hpVar);
        }
        u9dVar.o();
        return u9dVar;
    }

    public final void c(com.google.android.gms.tasks.TaskCompletionSource r9, int r10, defpackage.z15 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f25.c(com.google.android.gms.tasks.TaskCompletionSource, int, z15):void");
    }

    public final boolean f() {
        if (!this.b) {
            up9 up9Var = (up9) tp9.E0().b;
            if (up9Var == null || up9Var.b) {
                int o = this.h.o(203400000);
                if (o != -1 && o != 0) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean g(cu2 cu2Var, int i) {
        PendingIntent pendingIntent;
        int intValue;
        a25 a25Var = this.f;
        a25Var.getClass();
        Context context = this.e;
        if (!ks5.f(context)) {
            boolean b = cu2Var.b();
            int i2 = cu2Var.b;
            if (b) {
                pendingIntent = cu2Var.c;
            } else {
                pendingIntent = null;
                Intent a = a25Var.a(i2, context, null);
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
                a25Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, bbd.a | 134217728));
                Integer num = cu2Var.e;
                if (num == null) {
                    intValue = -1;
                } else {
                    intValue = num.intValue();
                }
                int i4 = intValue;
                n9d n9dVar = new n9d(i4, cu2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                tb4 tb4Var = a25Var.c;
                tb4 tb4Var2 = tb4Var;
                if (tb4Var == null) {
                    ?? z15Var = new z15(context, tb4.n, xo.g, y15.c);
                    a25Var.c = z15Var;
                    tb4Var2 = z15Var;
                }
                xmb b2 = ymb.b();
                b2.c = new da4[]{wld.b};
                b2.b = false;
                b2.a = new et8(n9dVar, (byte) 26);
                tb4Var2.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(cu2 cu2Var, int i) {
        if (!g(cu2Var, i)) {
            tb9 tb9Var = this.y;
            tb9Var.sendMessage(tb9Var.obtainMessage(5, i, 0, cu2Var));
        }
    }

    @Override
    public final boolean handleMessage(android.os.Message r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f25.handleMessage(android.os.Message):boolean");
    }
}
