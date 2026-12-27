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
public final class bc5 implements Handler.Callback {
    public static final Status I = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status J = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object K = new Object();
    public static bc5 L;
    public volatile boolean H;
    public int a;
    public boolean b;
    public vnd c;
    public aj4 d;
    public final Context e;
    public final wb5 f;
    public final l8b h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final ru w;
    public final ru x;
    public final lq9 y;

    public bc5(Context context, Looper looper) {
        wb5 wb5Var = wb5.e;
        this.a = 10000;
        this.b = false;
        boolean z = true;
        this.n = new AtomicInteger(1);
        this.r = new AtomicInteger(0);
        this.s = new ConcurrentHashMap(5, 0.75f, 1);
        this.w = new ru(0);
        this.x = new ru(0);
        this.H = true;
        this.e = context;
        lq9 lq9Var = new lq9(looper, this);
        this.y = lq9Var;
        this.f = wb5Var;
        this.h = new l8b(wb5Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = fqg.d;
        if (bool == null) {
            bool = Boolean.valueOf((c4h.a() && packageManager.hasSystemFeature("android.hardware.type.automotive")) ? z : false);
            fqg.d = bool;
        }
        if (bool.booleanValue()) {
            this.H = false;
        }
        lq9Var.sendMessage(lq9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (K) {
            bc5 bc5Var = L;
            if (bc5Var != null) {
                bc5Var.r.incrementAndGet();
                lq9 lq9Var = bc5Var.y;
                lq9Var.sendMessageAtFrontOfQueue(lq9Var.obtainMessage(10));
            }
        }
    }

    public static Status d(gq gqVar, nx2 nx2Var) {
        String str = gqVar.b.c;
        String valueOf = String.valueOf(nx2Var);
        StringBuilder sb = new StringBuilder(str.length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(17, sb.toString(), nx2Var.c, nx2Var);
    }

    public static bc5 e(Context context) {
        bc5 bc5Var;
        synchronized (K) {
            bc5Var = L;
            if (bc5Var == null) {
                Looper looper = clh.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = wb5.d;
                bc5 bc5Var2 = new bc5(applicationContext, looper);
                L = bc5Var2;
                bc5Var = bc5Var2;
            }
        }
        return bc5Var;
    }

    public final udf b(vb5 vb5Var) {
        gq gqVar = vb5Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        udf udfVar = (udf) concurrentHashMap.get(gqVar);
        if (udfVar == null) {
            udfVar = new udf(this, vb5Var);
            concurrentHashMap.put(gqVar, udfVar);
        }
        if (udfVar.b.w()) {
            this.x.add(gqVar);
        }
        udfVar.o();
        return udfVar;
    }

    public final void c(com.google.android.gms.tasks.TaskCompletionSource r9, int r10, defpackage.vb5 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bc5.c(com.google.android.gms.tasks.TaskCompletionSource, int, vb5):void");
    }

    public final boolean f() {
        if (!this.b) {
            h4a h4aVar = (h4a) g4a.C().b;
            if (h4aVar == null || h4aVar.b) {
                int G = this.h.G(203400000);
                if (G != -1 && G != 0) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean g(nx2 nx2Var, int i) {
        PendingIntent pendingIntent;
        int intValue;
        wb5 wb5Var = this.f;
        wb5Var.getClass();
        Context context = this.e;
        if (!w26.f(context)) {
            boolean b = nx2Var.b();
            int i2 = nx2Var.b;
            if (b) {
                pendingIntent = nx2Var.c;
            } else {
                pendingIntent = null;
                Intent a = wb5Var.a(i2, context, null);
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
                wb5Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, bff.a | 134217728));
                Integer num = nx2Var.e;
                if (num == null) {
                    intValue = -1;
                } else {
                    intValue = num.intValue();
                }
                int i4 = intValue;
                ndf ndfVar = new ndf(i4, nx2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                aj4 aj4Var = wb5Var.c;
                aj4 aj4Var2 = aj4Var;
                if (aj4Var == null) {
                    ?? vb5Var = new vb5(context, aj4.n, wp.g, ub5.c);
                    wb5Var.c = vb5Var;
                    aj4Var2 = vb5Var;
                }
                knd b2 = lnd.b();
                b2.c = new ig4[]{cqf.b};
                b2.b = false;
                b2.a = new qs8(ndfVar, (byte) 28);
                aj4Var2.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(nx2 nx2Var, int i) {
        if (!g(nx2Var, i)) {
            lq9 lq9Var = this.y;
            lq9Var.sendMessage(lq9Var.obtainMessage(5, i, 0, nx2Var));
        }
    }

    @Override
    public final boolean handleMessage(android.os.Message r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bc5.handleMessage(android.os.Message):boolean");
    }
}
