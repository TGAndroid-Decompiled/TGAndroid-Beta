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
public final class j65 implements Handler.Callback {
    public static final Status F = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status G = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object H = new Object();
    public static j65 I;
    public volatile boolean E;
    public int a;
    public boolean b;
    public oub c;
    public qe4 d;
    public final Context e;
    public final e65 f;
    public final sgc h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final rt w;
    public final rt x;
    public final bi9 y;

    public j65(Context context, Looper looper) {
        e65 e65Var = e65.e;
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
        bi9 bi9Var = new bi9(looper, this);
        this.y = bi9Var;
        this.f = e65Var;
        this.h = new sgc(e65Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = qte.d;
        if (bool == null) {
            bool = Boolean.valueOf((g7f.a() && packageManager.hasSystemFeature("android.hardware.type.automotive")) ? z : false);
            qte.d = bool;
        }
        if (bool.booleanValue()) {
            this.E = false;
        }
        bi9Var.sendMessage(bi9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (H) {
            j65 j65Var = I;
            if (j65Var != null) {
                j65Var.r.incrementAndGet();
                bi9 bi9Var = j65Var.y;
                bi9Var.sendMessageAtFrontOfQueue(bi9Var.obtainMessage(10));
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

    public static j65 e(Context context) {
        j65 j65Var;
        synchronized (H) {
            j65Var = I;
            if (j65Var == null) {
                Looper looper = bpf.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = e65.d;
                j65 j65Var2 = new j65(applicationContext, looper);
                I = j65Var2;
                j65Var = j65Var2;
            }
        }
        return j65Var;
    }

    public final mhd b(d65 d65Var) {
        hp hpVar = d65Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        mhd mhdVar = (mhd) concurrentHashMap.get(hpVar);
        if (mhdVar == null) {
            mhdVar = new mhd(this, d65Var);
            concurrentHashMap.put(hpVar, mhdVar);
        }
        if (mhdVar.b.w()) {
            this.x.add(hpVar);
        }
        mhdVar.o();
        return mhdVar;
    }

    public final void c(com.google.android.gms.tasks.TaskCompletionSource r9, int r10, defpackage.d65 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j65.c(com.google.android.gms.tasks.TaskCompletionSource, int, d65):void");
    }

    public final boolean f() {
        if (!this.b) {
            aw9 aw9Var = (aw9) zv9.z().b;
            if (aw9Var == null || aw9Var.b) {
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
        e65 e65Var = this.f;
        e65Var.getClass();
        Context context = this.e;
        if (!zw5.f(context)) {
            boolean b = mv2Var.b();
            int i2 = mv2Var.b;
            if (b) {
                pendingIntent = mv2Var.c;
            } else {
                pendingIntent = null;
                Intent a = e65Var.a(i2, context, null);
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
                e65Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, tid.a | 134217728));
                Integer num = mv2Var.e;
                if (num == null) {
                    intValue = -1;
                } else {
                    intValue = num.intValue();
                }
                int i4 = intValue;
                fhd fhdVar = new fhd(i4, mv2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                qe4 qe4Var = e65Var.c;
                qe4 qe4Var2 = qe4Var;
                if (qe4Var == null) {
                    ?? d65Var = new d65(context, qe4.n, xo.g, c65.c);
                    e65Var.c = d65Var;
                    qe4Var2 = d65Var;
                }
                aub b2 = bub.b();
                b2.c = new yb4[]{utd.b};
                b2.b = false;
                b2.a = new xid(fhdVar, (byte) 0);
                qe4Var2.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(mv2 mv2Var, int i) {
        if (!g(mv2Var, i)) {
            bi9 bi9Var = this.y;
            bi9Var.sendMessage(bi9Var.obtainMessage(5, i, 0, mv2Var));
        }
    }

    @Override
    public final boolean handleMessage(android.os.Message r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j65.handleMessage(android.os.Message):boolean");
    }
}
