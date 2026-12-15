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

    public b02(xgf xgfVar, sgc sgcVar, String str) {
        this.a = (byte) 9;
        this.b = xgfVar;
        this.c = sgcVar;
        this.d = str;
    }

    private final void a() {
        vi9 vi9Var;
        nud nudVar = (nud) this.b;
        HashMap hashMap = nudVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            vi9Var = (vi9) nudVar.c.D.get(str);
        }
        if (vi9Var != null) {
            vi9Var.o((String) this.d);
        } else {
            uud.H.b("Discarded message for unknown namespace '%s'", str);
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
            awf t = awf.t((Context) this.b);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new wqf(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(nr3.e, new cjd((CountDownLatch) this.d, (byte) 6));
    }

    private final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b02.c():void");
    }

    @Override
    public final void run() {
        m90 m90Var;
        vi9 vi9Var;
        Bundle bundle = null;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((d02) this.d).L((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                tk9 tk9Var = (tk9) this.d;
                tk9Var.b((m90) this.b, (TaskCompletionSource) this.c);
                ((AtomicInteger) tk9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(tk9Var.b, tk9Var.a()) * (60000.0d / tk9Var.a));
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
                    obj = ((vr4) this.b).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.d).post(new ww4((wr4) this.c, obj, (byte) 10));
                return;
            case 3:
                vta vtaVar = (vta) this.d;
                vtaVar.d.c.remove((String) this.b);
                nm9 nm9Var = (nm9) this.c;
                if (!(nm9Var.a instanceof u3)) {
                    try {
                        nm9Var.get();
                        return;
                    } catch (Exception e) {
                        vtaVar.c.l(e);
                        return;
                    }
                }
                return;
            case 4:
                s96 s96Var = (s96) this.b;
                kn8 kn8Var = (kn8) this.d;
                if (kn8Var.a > 0) {
                    Bundle bundle2 = (Bundle) kn8Var.c;
                    if (bundle2 != null) {
                        bundle = bundle2.getBundle((String) this.c);
                    }
                    s96Var.onCreate(bundle);
                }
                if (kn8Var.a >= 2) {
                    s96Var.onStart();
                }
                if (kn8Var.a >= 3) {
                    s96Var.onResume();
                }
                if (kn8Var.a >= 4) {
                    s96Var.onStop();
                }
                if (kn8Var.a >= 5) {
                    s96Var.onDestroy();
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                fyd.I((fyd) this.b, (a09) this.c, (mh0) this.d);
                return;
            case 7:
                fyd.H((fyd) this.b, (cw2) this.c, (dw2) this.d);
                return;
            case 8:
                b();
                return;
            case 9:
                c();
                return;
            default:
                synchronized (((qwf) this.b).I) {
                    vi9Var = (vi9) ((qwf) this.b).I.get((String) this.c);
                }
                if (vi9Var != null) {
                    vi9Var.o((String) this.d);
                    return;
                } else {
                    qwf.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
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
