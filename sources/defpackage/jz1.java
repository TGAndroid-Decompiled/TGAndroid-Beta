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
public final class jz1 implements Runnable {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public jz1(kbf kbfVar, mob mobVar, String str) {
        this.a = (byte) 9;
        this.b = kbfVar;
        this.c = mobVar;
        this.d = str;
    }

    private final void a() {
        le9 le9Var;
        apd apdVar = (apd) this.b;
        HashMap hashMap = apdVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            le9Var = (le9) apdVar.c.D.get(str);
        }
        if (le9Var != null) {
            le9Var.o((String) this.d);
        } else {
            hpd.H.b("Discarded message for unknown namespace '%s'", str);
        }
    }

    private final void b() {
        int i;
        Task u;
        yk2 yk2Var = (yk2) this.c;
        Intent intent = yk2Var.a;
        String stringExtra = intent.getStringExtra("google.message_id");
        if (stringExtra == null) {
            stringExtra = intent.getStringExtra("message_id");
        }
        Integer num = null;
        if (TextUtils.isEmpty(stringExtra)) {
            u = Tasks.forResult(null);
        } else {
            Bundle bundle = new Bundle();
            Intent intent2 = yk2Var.a;
            String stringExtra2 = intent2.getStringExtra("google.message_id");
            if (stringExtra2 == null) {
                stringExtra2 = intent2.getStringExtra("message_id");
            }
            bundle.putString("google.message_id", stringExtra2);
            Intent intent3 = yk2Var.a;
            if (intent3.hasExtra("google.product_id")) {
                num = Integer.valueOf(intent3.getIntExtra("google.product_id", 0));
            }
            if (num != null) {
                bundle.putInt("google.product_id", num.intValue());
            }
            bundle.putBoolean("supports_message_handled", true);
            mqf t = mqf.t((Context) this.b);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new ilf(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(tp3.e, new ksd((CountDownLatch) this.d, (byte) 2));
    }

    private final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jz1.c():void");
    }

    @Override
    public final void run() {
        n80 n80Var;
        le9 le9Var;
        Bundle bundle = null;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((lz1) this.d).K((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                jg9 jg9Var = (jg9) this.d;
                jg9Var.b((n80) this.b, (TaskCompletionSource) this.c);
                ((AtomicInteger) jg9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(jg9Var.b, jg9Var.a()) * (60000.0d / jg9Var.a));
                String str = "Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(min / 1000.0d)) + " s for report: " + n80Var.b;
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
                    obj = ((wp4) this.b).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.d).post(new vu4((xp4) this.c, obj, (byte) 10));
                return;
            case 3:
                hpa hpaVar = (hpa) this.d;
                hpaVar.d.c.remove((String) this.b);
                ki9 ki9Var = (ki9) this.c;
                if (!(ki9Var.a instanceof u3)) {
                    try {
                        ki9Var.get();
                        return;
                    } catch (Exception e) {
                        hpaVar.c.l(e);
                        return;
                    }
                }
                return;
            case 4:
                e66 e66Var = (e66) this.b;
                bj8 bj8Var = (bj8) this.d;
                if (bj8Var.a > 0) {
                    Bundle bundle2 = (Bundle) bj8Var.c;
                    if (bundle2 != null) {
                        bundle = bundle2.getBundle((String) this.c);
                    }
                    e66Var.onCreate(bundle);
                }
                if (bj8Var.a >= 2) {
                    e66Var.onStart();
                }
                if (bj8Var.a >= 3) {
                    e66Var.onResume();
                }
                if (bj8Var.a >= 4) {
                    e66Var.onStop();
                }
                if (bj8Var.a >= 5) {
                    e66Var.onDestroy();
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                ssd.I((ssd) this.b, (nu8) this.c, (ng0) this.d);
                return;
            case 7:
                ssd.H((ssd) this.b, (pu2) this.c, (qu2) this.d);
                return;
            case 8:
                b();
                return;
            case 9:
                c();
                return;
            default:
                synchronized (((crf) this.b).I) {
                    le9Var = (le9) ((crf) this.b).I.get((String) this.c);
                }
                if (le9Var != null) {
                    le9Var.o((String) this.d);
                    return;
                } else {
                    crf.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
                    return;
                }
        }
    }

    public jz1(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public jz1(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public jz1() {
        this.a = (byte) 2;
    }
}
