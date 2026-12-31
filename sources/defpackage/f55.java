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
public final class f55 implements Handler.Callback {
    public static final Status I = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status J = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object K = new Object();
    public static f55 L;
    public volatile boolean H;
    public int a;
    public boolean b;
    public fre c;
    public fd4 d;
    public final Context e;
    public final a55 f;
    public final k49 h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final eu w;
    public final eu x;
    public final od9 y;

    public f55(Context context, Looper looper) {
        a55 a55Var = a55.e;
        this.a = 10000;
        this.b = false;
        boolean z = true;
        this.n = new AtomicInteger(1);
        this.r = new AtomicInteger(0);
        this.s = new ConcurrentHashMap(5, 0.75f, 1);
        this.w = new eu(0);
        this.x = new eu(0);
        this.H = true;
        this.e = context;
        od9 od9Var = new od9(looper, this);
        this.y = od9Var;
        this.f = a55Var;
        this.h = new k49(a55Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = dth.d;
        if (bool == null) {
            bool = Boolean.valueOf((s6i.a() && packageManager.hasSystemFeature("android.hardware.type.automotive")) ? z : false);
            dth.d = bool;
        }
        if (bool.booleanValue()) {
            this.H = false;
        }
        od9Var.sendMessage(od9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (K) {
            f55 f55Var = L;
            if (f55Var != null) {
                f55Var.r.incrementAndGet();
                od9 od9Var = f55Var.y;
                od9Var.sendMessageAtFrontOfQueue(od9Var.obtainMessage(10));
            }
        }
    }

    public static Status d(vp vpVar, gt2 gt2Var) {
        String str = vpVar.b.c;
        String valueOf = String.valueOf(gt2Var);
        StringBuilder sb = new StringBuilder(str.length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(17, sb.toString(), gt2Var.c, gt2Var);
    }

    public static f55 e(Context context) {
        f55 f55Var;
        synchronized (K) {
            f55Var = L;
            if (f55Var == null) {
                Looper looper = pmi.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = a55.d;
                f55 f55Var2 = new f55(applicationContext, looper);
                L = f55Var2;
                f55Var = f55Var2;
            }
        }
        return f55Var;
    }

    public final ofg b(z45 z45Var) {
        vp vpVar = z45Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        ofg ofgVar = (ofg) concurrentHashMap.get(vpVar);
        if (ofgVar == null) {
            ofgVar = new ofg(this, z45Var);
            concurrentHashMap.put(vpVar, ofgVar);
        }
        if (ofgVar.b.w()) {
            this.x.add(vpVar);
        }
        ofgVar.o();
        return ofgVar;
    }

    public final void c(com.google.android.gms.tasks.TaskCompletionSource r9, int r10, defpackage.z45 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f55.c(com.google.android.gms.tasks.TaskCompletionSource, int, z45):void");
    }

    public final boolean f() {
        if (!this.b) {
            uq9 uq9Var = (uq9) tq9.g0().b;
            if (uq9Var == null || uq9Var.b) {
                int D0 = this.h.D0(203400000);
                if (D0 != -1 && D0 != 0) {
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
        a55 a55Var = this.f;
        a55Var.getClass();
        Context context = this.e;
        if (!yt5.f(context)) {
            boolean b = gt2Var.b();
            int i2 = gt2Var.b;
            if (b) {
                pendingIntent = gt2Var.c;
            } else {
                pendingIntent = null;
                Intent a = a55Var.a(i2, context, null);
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
                a55Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, wgg.a | 134217728));
                Integer num = gt2Var.e;
                if (num == null) {
                    intValue = -1;
                } else {
                    intValue = num.intValue();
                }
                int i4 = intValue;
                hfg hfgVar = new hfg(i4, gt2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                fd4 fd4Var = a55Var.c;
                fd4 fd4Var2 = fd4Var;
                if (fd4Var == null) {
                    ?? z45Var = new z45(context, fd4.n, lp.g, y45.c);
                    a55Var.c = z45Var;
                    fd4Var2 = z45Var;
                }
                wqe b2 = xqe.b();
                b2.c = new sa4[]{urg.b};
                b2.b = false;
                b2.a = new m59(hfgVar, (byte) 28);
                fd4Var2.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(gt2 gt2Var, int i) {
        if (!g(gt2Var, i)) {
            od9 od9Var = this.y;
            od9Var.sendMessage(od9Var.obtainMessage(5, i, 0, gt2Var));
        }
    }

    @Override
    public final boolean handleMessage(android.os.Message r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f55.handleMessage(android.os.Message):boolean");
    }
}
