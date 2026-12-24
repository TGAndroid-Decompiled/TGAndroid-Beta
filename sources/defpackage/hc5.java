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
public final class hc5 implements Handler.Callback {
    public static final Status I = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status J = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object K = new Object();
    public static hc5 L;
    public volatile boolean H;
    public int a;
    public boolean b;
    public q4c c;
    public hj4 d;
    public final Context e;
    public final cc5 f;
    public final s8b h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final tu w;
    public final tu x;
    public final rq9 y;

    public hc5(Context context, Looper looper) {
        cc5 cc5Var = cc5.e;
        this.a = 10000;
        this.b = false;
        boolean z = true;
        this.n = new AtomicInteger(1);
        this.r = new AtomicInteger(0);
        this.s = new ConcurrentHashMap(5, 0.75f, 1);
        this.w = new tu(0);
        this.x = new tu(0);
        this.H = true;
        this.e = context;
        rq9 rq9Var = new rq9(looper, this);
        this.y = rq9Var;
        this.f = cc5Var;
        this.h = new s8b(cc5Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = y6f.d;
        if (bool == null) {
            bool = Boolean.valueOf((vkf.a() && packageManager.hasSystemFeature("android.hardware.type.automotive")) ? z : false);
            y6f.d = bool;
        }
        if (bool.booleanValue()) {
            this.H = false;
        }
        rq9Var.sendMessage(rq9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (K) {
            hc5 hc5Var = L;
            if (hc5Var != null) {
                hc5Var.r.incrementAndGet();
                rq9 rq9Var = hc5Var.y;
                rq9Var.sendMessageAtFrontOfQueue(rq9Var.obtainMessage(10));
            }
        }
    }

    public static Status d(iq iqVar, vx2 vx2Var) {
        String str = iqVar.b.c;
        String valueOf = String.valueOf(vx2Var);
        StringBuilder sb = new StringBuilder(str.length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(17, sb.toString(), vx2Var.c, vx2Var);
    }

    public static hc5 e(Context context) {
        hc5 hc5Var;
        synchronized (K) {
            hc5Var = L;
            if (hc5Var == null) {
                Looper looper = w1g.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = cc5.d;
                hc5 hc5Var2 = new hc5(applicationContext, looper);
                L = hc5Var2;
                hc5Var = hc5Var2;
            }
        }
        return hc5Var;
    }

    public final oud b(bc5 bc5Var) {
        iq iqVar = bc5Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        oud oudVar = (oud) concurrentHashMap.get(iqVar);
        if (oudVar == null) {
            oudVar = new oud(this, bc5Var);
            concurrentHashMap.put(iqVar, oudVar);
        }
        if (oudVar.b.w()) {
            this.x.add(iqVar);
        }
        oudVar.o();
        return oudVar;
    }

    public final void c(com.google.android.gms.tasks.TaskCompletionSource r9, int r10, defpackage.bc5 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc5.c(com.google.android.gms.tasks.TaskCompletionSource, int, bc5):void");
    }

    public final boolean f() {
        if (!this.b) {
            o4a o4aVar = (o4a) n4a.V().b;
            if (o4aVar == null || o4aVar.b) {
                int H = this.h.H(203400000);
                if (H != -1 && H != 0) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean g(vx2 vx2Var, int i) {
        PendingIntent pendingIntent;
        int intValue;
        cc5 cc5Var = this.f;
        cc5Var.getClass();
        Context context = this.e;
        if (!f36.f(context)) {
            boolean b = vx2Var.b();
            int i2 = vx2Var.b;
            if (b) {
                pendingIntent = vx2Var.c;
            } else {
                pendingIntent = null;
                Intent a = cc5Var.a(i2, context, null);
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
                cc5Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, vvd.a | 134217728));
                Integer num = vx2Var.e;
                if (num == null) {
                    intValue = -1;
                } else {
                    intValue = num.intValue();
                }
                int i4 = intValue;
                hud hudVar = new hud(i4, vx2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                hj4 hj4Var = cc5Var.c;
                hj4 hj4Var2 = hj4Var;
                if (hj4Var == null) {
                    ?? bc5Var = new bc5(context, hj4.n, yp.g, ac5.c);
                    cc5Var.c = bc5Var;
                    hj4Var2 = bc5Var;
                }
                f4c b2 = g4c.b();
                b2.c = new pg4[]{s6e.b};
                b2.b = false;
                b2.a = new r39(hudVar, (byte) 26);
                hj4Var2.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(vx2 vx2Var, int i) {
        if (!g(vx2Var, i)) {
            rq9 rq9Var = this.y;
            rq9Var.sendMessage(rq9Var.obtainMessage(5, i, 0, vx2Var));
        }
    }

    @Override
    public final boolean handleMessage(android.os.Message r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc5.handleMessage(android.os.Message):boolean");
    }
}
