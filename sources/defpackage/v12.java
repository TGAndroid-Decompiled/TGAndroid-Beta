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
public final class v12 implements Runnable {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public v12(ksf ksfVar, t7b t7bVar, String str) {
        this.a = (byte) 9;
        this.b = ksfVar;
        this.c = t7bVar;
        this.d = str;
    }

    private final void a() {
        lq9 lq9Var;
        b6e b6eVar = (b6e) this.b;
        HashMap hashMap = b6eVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            lq9Var = (lq9) b6eVar.c.D.get(str);
        }
        if (lq9Var != null) {
            lq9Var.o((String) this.d);
        } else {
            i6e.H.b("Discarded message for unknown namespace '%s'", str);
        }
    }

    private final void b() {
        int i;
        Task u;
        ko2 ko2Var = (ko2) this.c;
        Intent intent = ko2Var.a;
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
            Intent intent2 = ko2Var.a;
            String stringExtra2 = intent2.getStringExtra("google.message_id");
            if (stringExtra2 == null) {
                stringExtra2 = intent2.getStringExtra("message_id");
            }
            bundle.putString("google.message_id", stringExtra2);
            Intent intent3 = ko2Var.a;
            if (intent3.hasExtra("google.product_id")) {
                num = Integer.valueOf(intent3.getIntExtra("google.product_id", 0));
            }
            if (num != null) {
                bundle.putInt("google.product_id", num.intValue());
            }
            bundle.putBoolean("supports_message_handled", true);
            l7g t = l7g.t((Context) this.b);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new h2g(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(hv3.e, new awd((CountDownLatch) this.d, (byte) 5));
    }

    private final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v12.c():void");
    }

    @Override
    public final void run() {
        xa0 xa0Var;
        lq9 lq9Var;
        Bundle bundle = null;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((x12) this.d).L((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                ks9 ks9Var = (ks9) this.d;
                ks9Var.b((xa0) this.b, (TaskCompletionSource) this.c);
                ((AtomicInteger) ks9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(ks9Var.b, ks9Var.a()) * (60000.0d / ks9Var.a));
                String str = "Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(min / 1000.0d)) + " s for report: " + xa0Var.b;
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
                    obj = ((tw4) this.b).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.d).post(new d25((uw4) this.c, obj, (byte) 10));
                return;
            case 3:
                e2b e2bVar = (e2b) this.d;
                e2bVar.d.c.remove((String) this.b);
                eu9 eu9Var = (eu9) this.c;
                if (!(eu9Var.a instanceof u3)) {
                    try {
                        eu9Var.get();
                        return;
                    } catch (Exception e) {
                        e2bVar.c.l(e);
                        return;
                    }
                }
                return;
            case 4:
                eg6 eg6Var = (eg6) this.b;
                ou8 ou8Var = (ou8) this.d;
                if (ou8Var.a > 0) {
                    Bundle bundle2 = (Bundle) ou8Var.c;
                    if (bundle2 != null) {
                        bundle = bundle2.getBundle((String) this.c);
                    }
                    eg6Var.onCreate(bundle);
                }
                if (ou8Var.a >= 2) {
                    eg6Var.onStart();
                }
                if (ou8Var.a >= 3) {
                    eg6Var.onResume();
                }
                if (ou8Var.a >= 4) {
                    eg6Var.onStop();
                }
                if (ou8Var.a >= 5) {
                    eg6Var.onDestroy();
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                t9e.H((t9e) this.b, (r29) this.c, (wg0) this.d);
                return;
            case 7:
                t9e.G((t9e) this.b, (jy2) this.c, (ky2) this.d);
                return;
            case 8:
                b();
                return;
            case 9:
                c();
                return;
            default:
                synchronized (((b8g) this.b).I) {
                    lq9Var = (lq9) ((b8g) this.b).I.get((String) this.c);
                }
                if (lq9Var != null) {
                    lq9Var.o((String) this.d);
                    return;
                } else {
                    b8g.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
                    return;
                }
        }
    }

    public v12(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public v12(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public v12() {
        this.a = (byte) 2;
    }
}
