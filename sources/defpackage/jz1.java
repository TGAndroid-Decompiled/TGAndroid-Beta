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

    public jz1(obf obfVar, qob qobVar, String str) {
        this.a = (byte) 9;
        this.b = obfVar;
        this.c = qobVar;
        this.d = str;
    }

    private final void a() {
        pe9 pe9Var;
        epd epdVar = (epd) this.b;
        HashMap hashMap = epdVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            pe9Var = (pe9) epdVar.c.D.get(str);
        }
        if (pe9Var != null) {
            pe9Var.o((String) this.d);
        } else {
            lpd.H.b("Discarded message for unknown namespace '%s'", str);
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
            qqf t = qqf.t((Context) this.b);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new mlf(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(tp3.e, new osd((CountDownLatch) this.d, (byte) 2));
    }

    private final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jz1.c():void");
    }

    @Override
    public final void run() {
        n80 n80Var;
        pe9 pe9Var;
        Bundle bundle = null;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((lz1) this.d).K((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                mg9 mg9Var = (mg9) this.d;
                mg9Var.b((n80) this.b, (TaskCompletionSource) this.c);
                ((AtomicInteger) mg9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(mg9Var.b, mg9Var.a()) * (60000.0d / mg9Var.a));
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
                lpa lpaVar = (lpa) this.d;
                lpaVar.d.c.remove((String) this.b);
                ni9 ni9Var = (ni9) this.c;
                if (!(ni9Var.a instanceof u3)) {
                    try {
                        ni9Var.get();
                        return;
                    } catch (Exception e) {
                        lpaVar.c.l(e);
                        return;
                    }
                }
                return;
            case 4:
                e66 e66Var = (e66) this.b;
                fj8 fj8Var = (fj8) this.d;
                if (fj8Var.a > 0) {
                    Bundle bundle2 = (Bundle) fj8Var.c;
                    if (bundle2 != null) {
                        bundle = bundle2.getBundle((String) this.c);
                    }
                    e66Var.onCreate(bundle);
                }
                if (fj8Var.a >= 2) {
                    e66Var.onStart();
                }
                if (fj8Var.a >= 3) {
                    e66Var.onResume();
                }
                if (fj8Var.a >= 4) {
                    e66Var.onStop();
                }
                if (fj8Var.a >= 5) {
                    e66Var.onDestroy();
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                wsd.I((wsd) this.b, (ru8) this.c, (ng0) this.d);
                return;
            case 7:
                wsd.H((wsd) this.b, (pu2) this.c, (qu2) this.d);
                return;
            case 8:
                b();
                return;
            case 9:
                c();
                return;
            default:
                synchronized (((grf) this.b).I) {
                    pe9Var = (pe9) ((grf) this.b).I.get((String) this.c);
                }
                if (pe9Var != null) {
                    pe9Var.o((String) this.d);
                    return;
                } else {
                    grf.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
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
