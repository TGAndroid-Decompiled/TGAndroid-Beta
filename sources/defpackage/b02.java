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
public final class b02 implements Runnable {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public b02(vgf vgfVar, qgc qgcVar, String str) {
        this.a = (byte) 9;
        this.b = vgfVar;
        this.c = qgcVar;
        this.d = str;
    }

    private final void a() {
        ui9 ui9Var;
        lud ludVar = (lud) this.b;
        HashMap hashMap = ludVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            ui9Var = (ui9) ludVar.c.D.get(str);
        }
        if (ui9Var != null) {
            ui9Var.o((String) this.d);
        } else {
            sud.H.b("Discarded message for unknown namespace '%s'", str);
        }
    }

    private final void b() {
        int i;
        Task u;
        gm2 gm2Var = (gm2) this.c;
        Intent intent = gm2Var.a;
        String stringExtra = intent.getStringExtra("google.message_id");
        if (stringExtra == null) {
            stringExtra = intent.getStringExtra("message_id");
        }
        boolean isEmpty = TextUtils.isEmpty(stringExtra);
        Integer num = null;
        if (isEmpty) {
            u = Tasks.forResult(null);
        } else {
            Bundle bundle = new Bundle();
            Intent intent2 = gm2Var.a;
            String stringExtra2 = intent2.getStringExtra("google.message_id");
            if (stringExtra2 == null) {
                stringExtra2 = intent2.getStringExtra("message_id");
            }
            bundle.putString("google.message_id", stringExtra2);
            Intent intent3 = gm2Var.a;
            if (intent3.hasExtra("google.product_id")) {
                num = Integer.valueOf(intent3.getIntExtra("google.product_id", 0));
            }
            if (num != null) {
                bundle.putInt("google.product_id", num.intValue());
            }
            bundle.putBoolean("supports_message_handled", true);
            yvf t = yvf.t((Context) this.b);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new uqf(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(mr3.e, new ajd((CountDownLatch) this.d, (byte) 6));
    }

    private final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b02.c():void");
    }

    @Override
    public final void run() {
        m90 m90Var;
        ui9 ui9Var;
        Bundle bundle = null;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((d02) this.d).L((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                sk9 sk9Var = (sk9) this.d;
                sk9Var.b((m90) this.b, (TaskCompletionSource) this.c);
                ((AtomicInteger) sk9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(sk9Var.b, sk9Var.a()) * (60000.0d / sk9Var.a));
                String str = "Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(min / 1000.0d)) + " s for report: " + m90Var.b;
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
                    obj = ((ur4) this.b).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.d).post(new vw4((vr4) this.c, obj, (byte) 10));
                return;
            case 3:
                uta utaVar = (uta) this.d;
                utaVar.d.c.remove((String) this.b);
                mm9 mm9Var = (mm9) this.c;
                if (!(mm9Var.a instanceof u3)) {
                    try {
                        mm9Var.get();
                        return;
                    } catch (Exception e) {
                        utaVar.c.l(e);
                        return;
                    }
                }
                return;
            case 4:
                r96 r96Var = (r96) this.b;
                jn8 jn8Var = (jn8) this.d;
                if (jn8Var.a > 0) {
                    Bundle bundle2 = (Bundle) jn8Var.c;
                    if (bundle2 != null) {
                        bundle = bundle2.getBundle((String) this.c);
                    }
                    r96Var.onCreate(bundle);
                }
                if (jn8Var.a >= 2) {
                    r96Var.onStart();
                }
                if (jn8Var.a >= 3) {
                    r96Var.onResume();
                }
                if (jn8Var.a >= 4) {
                    r96Var.onStop();
                }
                if (jn8Var.a >= 5) {
                    r96Var.onDestroy();
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                dyd.I((dyd) this.b, (zz8) this.c, (mh0) this.d);
                return;
            case 7:
                dyd.H((dyd) this.b, (cw2) this.c, (dw2) this.d);
                return;
            case 8:
                b();
                return;
            case 9:
                c();
                return;
            default:
                synchronized (((owf) this.b).I) {
                    ui9Var = (ui9) ((owf) this.b).I.get((String) this.c);
                }
                if (ui9Var != null) {
                    ui9Var.o((String) this.d);
                    return;
                } else {
                    owf.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
                    return;
                }
        }
    }

    public b02(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public b02(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public b02() {
        this.a = (byte) 2;
    }
}
