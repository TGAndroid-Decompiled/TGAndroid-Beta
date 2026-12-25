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
public final class ec5 implements Handler.Callback {
    public static final Status I = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status J = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object K = new Object();
    public static ec5 L;
    public volatile boolean H;
    public int a;
    public boolean b;
    public k3c c;
    public fj4 d;
    public final Context e;
    public final zb5 f;
    public final t7b h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final tu w;
    public final tu x;
    public final rp9 y;

    public ec5(Context context, Looper looper) {
        zb5 zb5Var = zb5.e;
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
        rp9 rp9Var = new rp9(looper, this);
        this.y = rp9Var;
        this.f = zb5Var;
        this.h = new t7b(zb5Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = q5f.d;
        if (bool == null) {
            bool = Boolean.valueOf((njf.a() && packageManager.hasSystemFeature("android.hardware.type.automotive")) ? z : false);
            q5f.d = bool;
        }
        if (bool.booleanValue()) {
            this.H = false;
        }
        rp9Var.sendMessage(rp9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (K) {
            ec5 ec5Var = L;
            if (ec5Var != null) {
                ec5Var.r.incrementAndGet();
                rp9 rp9Var = ec5Var.y;
                rp9Var.sendMessageAtFrontOfQueue(rp9Var.obtainMessage(10));
            }
        }
    }

    public static Status d(iq iqVar, tx2 tx2Var) {
        String str = iqVar.b.c;
        String valueOf = String.valueOf(tx2Var);
        StringBuilder sb = new StringBuilder(str.length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(17, sb.toString(), tx2Var.c, tx2Var);
    }

    public static ec5 e(Context context) {
        ec5 ec5Var;
        synchronized (K) {
            ec5Var = L;
            if (ec5Var == null) {
                Looper looper = n0g.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = zb5.d;
                ec5 ec5Var2 = new ec5(applicationContext, looper);
                L = ec5Var2;
                ec5Var = ec5Var2;
            }
        }
        return ec5Var;
    }

    public final ftd b(yb5 yb5Var) {
        iq iqVar = yb5Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        ftd ftdVar = (ftd) concurrentHashMap.get(iqVar);
        if (ftdVar == null) {
            ftdVar = new ftd(this, yb5Var);
            concurrentHashMap.put(iqVar, ftdVar);
        }
        if (ftdVar.b.w()) {
            this.x.add(iqVar);
        }
        ftdVar.o();
        return ftdVar;
    }

    public final void c(com.google.android.gms.tasks.TaskCompletionSource r9, int r10, defpackage.yb5 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec5.c(com.google.android.gms.tasks.TaskCompletionSource, int, yb5):void");
    }

    public final boolean f() {
        if (!this.b) {
            n3a n3aVar = (n3a) m3a.V().b;
            if (n3aVar == null || n3aVar.b) {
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

    public final boolean g(tx2 tx2Var, int i) {
        PendingIntent pendingIntent;
        int intValue;
        zb5 zb5Var = this.f;
        zb5Var.getClass();
        Context context = this.e;
        if (!b36.f(context)) {
            boolean b = tx2Var.b();
            int i2 = tx2Var.b;
            if (b) {
                pendingIntent = tx2Var.c;
            } else {
                pendingIntent = null;
                Intent a = zb5Var.a(i2, context, null);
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
                zb5Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, mud.a | 134217728));
                Integer num = tx2Var.e;
                if (num == null) {
                    intValue = -1;
                } else {
                    intValue = num.intValue();
                }
                int i4 = intValue;
                ysd ysdVar = new ysd(i4, tx2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                fj4 fj4Var = zb5Var.c;
                fj4 fj4Var2 = fj4Var;
                if (fj4Var == null) {
                    ?? yb5Var = new yb5(context, fj4.n, yp.g, xb5.c);
                    zb5Var.c = yb5Var;
                    fj4Var2 = yb5Var;
                }
                z2c b2 = a3c.b();
                b2.c = new ng4[]{m5e.b};
                b2.b = false;
                b2.a = new r29(ysdVar, (byte) 26);
                fj4Var2.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(tx2 tx2Var, int i) {
        if (!g(tx2Var, i)) {
            rp9 rp9Var = this.y;
            rp9Var.sendMessage(rp9Var.obtainMessage(5, i, 0, tx2Var));
        }
    }

    @Override
    public final boolean handleMessage(android.os.Message r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec5.handleMessage(android.os.Message):boolean");
    }
}
