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
public final class q12 implements Runnable {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public q12(zch zchVar, l8b l8bVar, String str) {
        this.a = (byte) 9;
        this.b = zchVar;
        this.c = l8bVar;
        this.d = str;
    }

    private final void a() {
        fr9 fr9Var;
        rqf rqfVar = (rqf) this.b;
        HashMap hashMap = rqfVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            fr9Var = (fr9) rqfVar.c.D.get(str);
        }
        if (fr9Var != null) {
            fr9Var.o((String) this.d);
        } else {
            yqf.H.b("Discarded message for unknown namespace '%s'", str);
        }
    }

    private final void b() {
        int i;
        Task u;
        eo2 eo2Var = (eo2) this.c;
        Intent intent = eo2Var.a;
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
            Intent intent2 = eo2Var.a;
            String stringExtra2 = intent2.getStringExtra("google.message_id");
            if (stringExtra2 == null) {
                stringExtra2 = intent2.getStringExtra("message_id");
            }
            bundle.putString("google.message_id", stringExtra2);
            Intent intent3 = eo2Var.a;
            if (intent3.hasExtra("google.product_id")) {
                num = Integer.valueOf(intent3.getIntExtra("google.product_id", 0));
            }
            if (num != null) {
                bundle.putInt("google.product_id", num.intValue());
            }
            bundle.putBoolean("supports_message_handled", true);
            bsh t = bsh.t((Context) this.b);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new wmh(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(dv3.e, new tee((CountDownLatch) this.d, (byte) 11));
    }

    private final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q12.c():void");
    }

    @Override
    public final void run() {
        va0 va0Var;
        fr9 fr9Var;
        Bundle bundle = null;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((s12) this.d).L((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                dt9 dt9Var = (dt9) this.d;
                dt9Var.b((va0) this.b, (TaskCompletionSource) this.c);
                ((AtomicInteger) dt9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(dt9Var.b, dt9Var.a()) * (60000.0d / dt9Var.a));
                String str = "Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(min / 1000.0d)) + " s for report: " + va0Var.b;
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
                    obj = ((pw4) this.b).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.d).post(new z15((qw4) this.c, obj, (byte) 10));
                return;
            case 3:
                w2b w2bVar = (w2b) this.d;
                w2bVar.d.c.remove((String) this.b);
                zu9 zu9Var = (zu9) this.c;
                if (!(zu9Var.a instanceof u3)) {
                    try {
                        zu9Var.get();
                        return;
                    } catch (Exception e) {
                        w2bVar.c.l(e);
                        return;
                    }
                }
                return;
            case 4:
                zf6 zf6Var = (zf6) this.b;
                kv8 kv8Var = (kv8) this.d;
                if (kv8Var.a > 0) {
                    Bundle bundle2 = (Bundle) kv8Var.c;
                    if (bundle2 != null) {
                        bundle = bundle2.getBundle((String) this.c);
                    }
                    zf6Var.onCreate(bundle);
                }
                if (kv8Var.a >= 2) {
                    zf6Var.onStart();
                }
                if (kv8Var.a >= 3) {
                    zf6Var.onResume();
                }
                if (kv8Var.a >= 4) {
                    zf6Var.onStop();
                }
                if (kv8Var.a >= 5) {
                    zf6Var.onDestroy();
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                juf.H((juf) this.b, (zl8) this.c, (tg0) this.d);
                return;
            case 7:
                juf.G((juf) this.b, (dy2) this.c, (ey2) this.d);
                return;
            case 8:
                b();
                return;
            case 9:
                c();
                return;
            default:
                synchronized (((rsh) this.b).I) {
                    fr9Var = (fr9) ((rsh) this.b).I.get((String) this.c);
                }
                if (fr9Var != null) {
                    fr9Var.o((String) this.d);
                    return;
                } else {
                    rsh.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
                    return;
                }
        }
    }

    public q12(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public q12(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public q12() {
        this.a = (byte) 2;
    }
}
