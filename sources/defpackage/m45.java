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
public final class m45 implements Handler.Callback {
    public static final Status F = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status G = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object H = new Object();
    public static m45 I;
    public volatile boolean E;
    public int a;
    public boolean b;
    public asb c;
    public wd4 d;
    public final Context e;
    public final h45 f;
    public final bec h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final kt w;
    public final kt x;
    public final ag9 y;

    public m45(Context context, Looper looper) {
        h45 h45Var = h45.e;
        this.a = 10000;
        this.b = false;
        boolean z = true;
        this.n = new AtomicInteger(1);
        this.r = new AtomicInteger(0);
        this.s = new ConcurrentHashMap(5, 0.75f, 1);
        this.w = new kt(0);
        this.x = new kt(0);
        this.E = true;
        this.e = context;
        ag9 ag9Var = new ag9(looper, this);
        this.y = ag9Var;
        this.f = h45Var;
        this.h = new bec(h45Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = uqe.d;
        if (bool == null) {
            bool = Boolean.valueOf((m4f.a() && packageManager.hasSystemFeature("android.hardware.type.automotive")) ? z : false);
            uqe.d = bool;
        }
        if (bool.booleanValue()) {
            this.E = false;
        }
        ag9Var.sendMessage(ag9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (H) {
            m45 m45Var = I;
            if (m45Var != null) {
                m45Var.r.incrementAndGet();
                ag9 ag9Var = m45Var.y;
                ag9Var.sendMessageAtFrontOfQueue(ag9Var.obtainMessage(10));
            }
        }
    }

    public static Status d(zo zoVar, wu2 wu2Var) {
        String str = zoVar.b.c;
        String valueOf = String.valueOf(wu2Var);
        StringBuilder sb = new StringBuilder(str.length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(17, sb.toString(), wu2Var.c, wu2Var);
    }

    public static m45 e(Context context) {
        m45 m45Var;
        synchronized (H) {
            m45Var = I;
            if (m45Var == null) {
                Looper looper = mmf.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = h45.d;
                m45 m45Var2 = new m45(applicationContext, looper);
                I = m45Var2;
                m45Var = m45Var2;
            }
        }
        return m45Var;
    }

    public final xed b(g45 g45Var) {
        zo zoVar = g45Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        xed xedVar = (xed) concurrentHashMap.get(zoVar);
        if (xedVar == null) {
            xedVar = new xed(this, g45Var);
            concurrentHashMap.put(zoVar, xedVar);
        }
        if (xedVar.b.w()) {
            this.x.add(zoVar);
        }
        xedVar.o();
        return xedVar;
    }

    public final void c(com.google.android.gms.tasks.TaskCompletionSource r9, int r10, defpackage.g45 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m45.c(com.google.android.gms.tasks.TaskCompletionSource, int, g45):void");
    }

    public final boolean f() {
        if (!this.b) {
            cu9 cu9Var = (cu9) bu9.m().b;
            if (cu9Var == null || cu9Var.b) {
                int x = this.h.x(203400000);
                if (x != -1 && x != 0) {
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
        h45 h45Var = this.f;
        h45Var.getClass();
        Context context = this.e;
        if (!yu5.f(context)) {
            boolean b = wu2Var.b();
            int i2 = wu2Var.b;
            if (b) {
                pendingIntent = wu2Var.c;
            } else {
                pendingIntent = null;
                Intent a = h45Var.a(i2, context, null);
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
                h45Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, egd.a | 134217728));
                Integer num = wu2Var.e;
                if (num == null) {
                    intValue = -1;
                } else {
                    intValue = num.intValue();
                }
                int i4 = intValue;
                qed qedVar = new qed(i4, wu2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                wd4 wd4Var = h45Var.c;
                wd4 wd4Var2 = wd4Var;
                if (wd4Var == null) {
                    ?? g45Var = new g45(context, wd4.n, po.g, f45.c);
                    h45Var.c = g45Var;
                    wd4Var2 = g45Var;
                }
                nrb b2 = orb.b();
                b2.c = new eb4[]{frd.b};
                b2.b = false;
                b2.a = new sg9(qedVar, (byte) 21);
                wd4Var2.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(wu2 wu2Var, int i) {
        if (!g(wu2Var, i)) {
            ag9 ag9Var = this.y;
            ag9Var.sendMessage(ag9Var.obtainMessage(5, i, 0, wu2Var));
        }
    }

    @Override
    public final boolean handleMessage(android.os.Message r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m45.handleMessage(android.os.Message):boolean");
    }
}
