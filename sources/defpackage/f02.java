package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
public final class f02 implements Runnable {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public f02(bff bffVar, vec vecVar, String str) {
        this.a = (byte) 9;
        this.b = bffVar;
        this.c = vecVar;
        this.d = str;
    }

    private final void a() {
        yh9 yh9Var;
        qsd qsdVar = (qsd) this.b;
        HashMap hashMap = qsdVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            yh9Var = (yh9) qsdVar.c.D.get(str);
        }
        if (yh9Var != null) {
            yh9Var.o((String) this.d);
        } else {
            xsd.H.b("Discarded message for unknown namespace '%s'", str);
        }
    }

    private final void b() {
        int i;
        Task u;
        ul2 ul2Var = (ul2) this.c;
        Intent intent = ul2Var.a;
        String stringExtra = intent.getStringExtra("google.message_id");
        if (stringExtra == null) {
            stringExtra = intent.getStringExtra("message_id");
        }
        Integer num = null;
        if (TextUtils.isEmpty(stringExtra)) {
            u = Tasks.forResult(null);
        } else {
            Bundle bundle = new Bundle();
            Intent intent2 = ul2Var.a;
            String stringExtra2 = intent2.getStringExtra("google.message_id");
            if (stringExtra2 == null) {
                stringExtra2 = intent2.getStringExtra("message_id");
            }
            bundle.putString("google.message_id", stringExtra2);
            Intent intent3 = ul2Var.a;
            if (intent3.hasExtra("google.product_id")) {
                num = Integer.valueOf(intent3.getIntExtra("google.product_id", 0));
            }
            if (num != null) {
                bundle.putInt("google.product_id", num.intValue());
            }
            bundle.putBoolean("supports_message_handled", true);
            duf t = duf.t((Context) this.b);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new zof(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(xq3.e, new awd((CountDownLatch) this.d, (byte) 2));
    }

    private final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f02.c():void");
    }

    @Override
    public final void run() {
        l90 l90Var;
        yh9 yh9Var;
        Bundle bundle = null;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((h02) this.d).L((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                xj9 xj9Var = (xj9) this.d;
                xj9Var.b((l90) this.b, (TaskCompletionSource) this.c);
                ((AtomicInteger) xj9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(xj9Var.b, xj9Var.a()) * (60000.0d / xj9Var.a));
                String str = "Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(min / 1000.0d)) + " s for report: " + l90Var.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", str, null);
                }
                try {
                    Thread.sleep((long) min);
                    return;
                } catch (InterruptedException unused) {
                    return;
                }
            case 2:
                try {
                    obj = ((hr4) this.b).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.d).post(new iw4((ir4) this.c, obj, (byte) 10));
                return;
            case 3:
                qsa qsaVar = (qsa) this.d;
                qsaVar.d.c.remove((String) this.b);
                ol9 ol9Var = (ol9) this.c;
                if (!(ol9Var.a instanceof u3)) {
                    try {
                        ol9Var.get();
                        return;
                    } catch (Exception e) {
                        qsaVar.c.l(e);
                        return;
                    }
                }
                return;
            case 4:
                v86 v86Var = (v86) this.b;
                qm8 qm8Var = (qm8) this.d;
                if (qm8Var.a > 0) {
                    Bundle bundle2 = (Bundle) qm8Var.c;
                    if (bundle2 != null) {
                        bundle = bundle2.getBundle((String) this.c);
                    }
                    v86Var.onCreate(bundle);
                }
                if (qm8Var.a >= 2) {
                    v86Var.onStart();
                }
                if (qm8Var.a >= 3) {
                    v86Var.onResume();
                }
                if (qm8Var.a >= 4) {
                    v86Var.onStop();
                }
                if (qm8Var.a >= 5) {
                    v86Var.onDestroy();
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                iwd.I((iwd) this.b, (n19) this.c, (lh0) this.d);
                return;
            case 7:
                iwd.H((iwd) this.b, (sv2) this.c, (tv2) this.d);
                return;
            case 8:
                b();
                return;
            case 9:
                c();
                return;
            default:
                synchronized (((tuf) this.b).I) {
                    yh9Var = (yh9) ((tuf) this.b).I.get((String) this.c);
                }
                if (yh9Var != null) {
                    yh9Var.o((String) this.d);
                    return;
                } else {
                    tuf.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
                    return;
                }
        }
    }

    public f02(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public f02(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public f02() {
        this.a = (byte) 2;
    }
}
