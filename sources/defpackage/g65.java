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
public final class g65 implements Handler.Callback {
    public static final Status F = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status G = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object H = new Object();
    public static g65 I;
    public volatile boolean E;
    public int a;
    public boolean b;
    public fub c;
    public ne4 d;
    public final Context e;
    public final b65 f;
    public final bza h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final rt w;
    public final rt x;
    public final xh9 y;

    public g65(Context context, Looper looper) {
        b65 b65Var = b65.e;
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
        xh9 xh9Var = new xh9(looper, this);
        this.y = xh9Var;
        this.f = b65Var;
        this.h = new bza(b65Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = ete.d;
        if (bool == null) {
            bool = Boolean.valueOf((u6f.a() && packageManager.hasSystemFeature("android.hardware.type.automotive")) ? z : false);
            ete.d = bool;
        }
        if (bool.booleanValue()) {
            this.E = false;
        }
        xh9Var.sendMessage(xh9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (H) {
            g65 g65Var = I;
            if (g65Var != null) {
                g65Var.r.incrementAndGet();
                xh9 xh9Var = g65Var.y;
                xh9Var.sendMessageAtFrontOfQueue(xh9Var.obtainMessage(10));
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

    public static g65 e(Context context) {
        g65 g65Var;
        synchronized (H) {
            g65Var = I;
            if (g65Var == null) {
                Looper looper = pof.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = b65.d;
                g65 g65Var2 = new g65(applicationContext, looper);
                I = g65Var2;
                g65Var = g65Var2;
            }
        }
        return g65Var;
    }

    public final bhd b(a65 a65Var) {
        hp hpVar = a65Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        bhd bhdVar = (bhd) concurrentHashMap.get(hpVar);
        if (bhdVar == null) {
            bhdVar = new bhd(this, a65Var);
            concurrentHashMap.put(hpVar, bhdVar);
        }
        if (bhdVar.b.w()) {
            this.x.add(hpVar);
        }
        bhdVar.o();
        return bhdVar;
    }

    public final void c(com.google.android.gms.tasks.TaskCompletionSource r9, int r10, defpackage.a65 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g65.c(com.google.android.gms.tasks.TaskCompletionSource, int, a65):void");
    }

    public final boolean f() {
        if (!this.b) {
            wv9 wv9Var = (wv9) vv9.z().b;
            if (wv9Var == null || wv9Var.b) {
                int v = this.h.v(203400000);
                if (v != -1 && v != 0) {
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
        b65 b65Var = this.f;
        b65Var.getClass();
        Context context = this.e;
        if (!ww5.f(context)) {
            boolean b = mv2Var.b();
            int i2 = mv2Var.b;
            if (b) {
                pendingIntent = mv2Var.c;
            } else {
                pendingIntent = null;
                Intent a = b65Var.a(i2, context, null);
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
                b65Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, iid.a | 134217728));
                Integer num = mv2Var.e;
                if (num == null) {
                    intValue = -1;
                } else {
                    intValue = num.intValue();
                }
                int i4 = intValue;
                ugd ugdVar = new ugd(i4, mv2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                ne4 ne4Var = b65Var.c;
                ne4 ne4Var2 = ne4Var;
                if (ne4Var == null) {
                    ?? a65Var = new a65(context, ne4.n, xo.g, z55.c);
                    b65Var.c = a65Var;
                    ne4Var2 = a65Var;
                }
                qtb b2 = rtb.b();
                b2.c = new vb4[]{itd.b};
                b2.b = false;
                b2.a = new mid(ugdVar, (byte) 0);
                ne4Var2.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(mv2 mv2Var, int i) {
        if (!g(mv2Var, i)) {
            xh9 xh9Var = this.y;
            xh9Var.sendMessage(xh9Var.obtainMessage(5, i, 0, mv2Var));
        }
    }

    @Override
    public final boolean handleMessage(android.os.Message r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g65.handleMessage(android.os.Message):boolean");
    }
}
