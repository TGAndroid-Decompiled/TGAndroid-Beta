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
public final class l65 implements Handler.Callback {
    public static final Status F = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status G = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object H = new Object();
    public static l65 I;
    public volatile boolean E;
    public int a;
    public boolean b;
    public qub c;
    public qe4 d;
    public final Context e;
    public final g65 f;
    public final ugc h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final rt w;
    public final rt x;
    public final di9 y;

    public l65(Context context, Looper looper) {
        g65 g65Var = g65.e;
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
        di9 di9Var = new di9(looper, this);
        this.y = di9Var;
        this.f = g65Var;
        this.h = new ugc(g65Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = ste.d;
        if (bool == null) {
            bool = Boolean.valueOf((i7f.a() && packageManager.hasSystemFeature("android.hardware.type.automotive")) ? z : false);
            ste.d = bool;
        }
        if (bool.booleanValue()) {
            this.E = false;
        }
        di9Var.sendMessage(di9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (H) {
            l65 l65Var = I;
            if (l65Var != null) {
                l65Var.r.incrementAndGet();
                di9 di9Var = l65Var.y;
                di9Var.sendMessageAtFrontOfQueue(di9Var.obtainMessage(10));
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

    public static l65 e(Context context) {
        l65 l65Var;
        synchronized (H) {
            l65Var = I;
            if (l65Var == null) {
                Looper looper = dpf.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = g65.d;
                l65 l65Var2 = new l65(applicationContext, looper);
                I = l65Var2;
                l65Var = l65Var2;
            }
        }
        return l65Var;
    }

    public final ohd b(f65 f65Var) {
        hp hpVar = f65Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        ohd ohdVar = (ohd) concurrentHashMap.get(hpVar);
        if (ohdVar == null) {
            ohdVar = new ohd(this, f65Var);
            concurrentHashMap.put(hpVar, ohdVar);
        }
        if (ohdVar.b.w()) {
            this.x.add(hpVar);
        }
        ohdVar.o();
        return ohdVar;
    }

    public final void c(com.google.android.gms.tasks.TaskCompletionSource r9, int r10, defpackage.f65 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l65.c(com.google.android.gms.tasks.TaskCompletionSource, int, f65):void");
    }

    public final boolean f() {
        if (!this.b) {
            cw9 cw9Var = (cw9) bw9.z().b;
            if (cw9Var == null || cw9Var.b) {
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
        g65 g65Var = this.f;
        g65Var.getClass();
        Context context = this.e;
        if (!bx5.f(context)) {
            boolean b = mv2Var.b();
            int i2 = mv2Var.b;
            if (b) {
                pendingIntent = mv2Var.c;
            } else {
                pendingIntent = null;
                Intent a = g65Var.a(i2, context, null);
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
                g65Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, vid.a | 134217728));
                Integer num = mv2Var.e;
                if (num == null) {
                    intValue = -1;
                } else {
                    intValue = num.intValue();
                }
                int i4 = intValue;
                hhd hhdVar = new hhd(i4, mv2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                qe4 qe4Var = g65Var.c;
                qe4 qe4Var2 = qe4Var;
                if (qe4Var == null) {
                    ?? f65Var = new f65(context, qe4.n, xo.g, e65.c);
                    g65Var.c = f65Var;
                    qe4Var2 = f65Var;
                }
                dub b2 = eub.b();
                b2.c = new yb4[]{wtd.b};
                b2.b = false;
                b2.a = new zid(hhdVar, (byte) 0);
                qe4Var2.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(mv2 mv2Var, int i) {
        if (!g(mv2Var, i)) {
            di9 di9Var = this.y;
            di9Var.sendMessage(di9Var.obtainMessage(5, i, 0, mv2Var));
        }
    }

    @Override
    public final boolean handleMessage(android.os.Message r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l65.handleMessage(android.os.Message):boolean");
    }
}
