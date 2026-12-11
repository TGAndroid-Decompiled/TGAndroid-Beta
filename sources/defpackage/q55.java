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
public final class q55 implements Handler.Callback {
    public static final Status F = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status G = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object H = new Object();
    public static q55 I;
    public volatile boolean E;
    public int a;
    public boolean b;
    public rsb c;
    public zd4 d;
    public final Context e;
    public final l55 f;
    public final qec h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final qt w;
    public final qt x;
    public final vg9 y;

    public q55(Context context, Looper looper) {
        l55 l55Var = l55.e;
        this.a = 10000;
        this.b = false;
        boolean z = true;
        this.n = new AtomicInteger(1);
        this.r = new AtomicInteger(0);
        this.s = new ConcurrentHashMap(5, 0.75f, 1);
        this.w = new qt(0);
        this.x = new qt(0);
        this.E = true;
        this.e = context;
        vg9 vg9Var = new vg9(looper, this);
        this.y = vg9Var;
        this.f = l55Var;
        this.h = new qec(l55Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = fre.d;
        if (bool == null) {
            bool = Boolean.valueOf((a5f.a() && packageManager.hasSystemFeature("android.hardware.type.automotive")) ? z : false);
            fre.d = bool;
        }
        if (bool.booleanValue()) {
            this.E = false;
        }
        vg9Var.sendMessage(vg9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (H) {
            q55 q55Var = I;
            if (q55Var != null) {
                q55Var.r.incrementAndGet();
                vg9 vg9Var = q55Var.y;
                vg9Var.sendMessageAtFrontOfQueue(vg9Var.obtainMessage(10));
            }
        }
    }

    public static Status d(gp gpVar, av2 av2Var) {
        String str = gpVar.b.c;
        String valueOf = String.valueOf(av2Var);
        StringBuilder sb = new StringBuilder(str.length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(17, sb.toString(), av2Var.c, av2Var);
    }

    public static q55 e(Context context) {
        q55 q55Var;
        synchronized (H) {
            q55Var = I;
            if (q55Var == null) {
                Looper looper = xmf.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = l55.d;
                q55 q55Var2 = new q55(applicationContext, looper);
                I = q55Var2;
                q55Var = q55Var2;
            }
        }
        return q55Var;
    }

    public final jfd b(k55 k55Var) {
        gp gpVar = k55Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        jfd jfdVar = (jfd) concurrentHashMap.get(gpVar);
        if (jfdVar == null) {
            jfdVar = new jfd(this, k55Var);
            concurrentHashMap.put(gpVar, jfdVar);
        }
        if (jfdVar.b.w()) {
            this.x.add(gpVar);
        }
        jfdVar.o();
        return jfdVar;
    }

    public final void c(com.google.android.gms.tasks.TaskCompletionSource r9, int r10, defpackage.k55 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q55.c(com.google.android.gms.tasks.TaskCompletionSource, int, k55):void");
    }

    public final boolean f() {
        if (!this.b) {
            pu9 pu9Var = (pu9) ou9.B().b;
            if (pu9Var == null || pu9Var.b) {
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

    public final boolean g(av2 av2Var, int i) {
        PendingIntent pendingIntent;
        int intValue;
        l55 l55Var = this.f;
        l55Var.getClass();
        Context context = this.e;
        if (!aw5.f(context)) {
            boolean b = av2Var.b();
            int i2 = av2Var.b;
            if (b) {
                pendingIntent = av2Var.c;
            } else {
                pendingIntent = null;
                Intent a = l55Var.a(i2, context, null);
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
                l55Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, qgd.a | 134217728));
                Integer num = av2Var.e;
                if (num == null) {
                    intValue = -1;
                } else {
                    intValue = num.intValue();
                }
                int i4 = intValue;
                cfd cfdVar = new cfd(i4, av2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                zd4 zd4Var = l55Var.c;
                zd4 zd4Var2 = zd4Var;
                if (zd4Var == null) {
                    ?? k55Var = new k55(context, zd4.n, wo.g, j55.c);
                    l55Var.c = k55Var;
                    zd4Var2 = k55Var;
                }
                esb b2 = fsb.b();
                b2.c = new hb4[]{rrd.b};
                b2.b = false;
                b2.a = new uj9(cfdVar, (byte) 21);
                zd4Var2.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(av2 av2Var, int i) {
        if (!g(av2Var, i)) {
            vg9 vg9Var = this.y;
            vg9Var.sendMessage(vg9Var.obtainMessage(5, i, 0, av2Var));
        }
    }

    @Override
    public final boolean handleMessage(android.os.Message r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q55.handleMessage(android.os.Message):boolean");
    }
}
