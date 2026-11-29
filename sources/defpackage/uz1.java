package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
public final class uz1 implements Runnable {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public uz1(f9f f9fVar, nmb nmbVar, String str) {
        this.a = (byte) 10;
        this.b = f9fVar;
        this.c = nmbVar;
        this.d = str;
    }

    private final void a() {
        nc9 nc9Var;
        tmd tmdVar = (tmd) this.b;
        HashMap hashMap = tmdVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            nc9Var = (nc9) tmdVar.c.D.get(str);
        }
        if (nc9Var != null) {
            nc9Var.o((String) this.d);
        } else {
            and.H.b("Discarded message for unknown namespace '%s'", str);
        }
    }

    private final void b() {
        int i;
        Task u;
        dl2 dl2Var = (dl2) this.c;
        Intent intent = dl2Var.a;
        String stringExtra = intent.getStringExtra("google.message_id");
        if (stringExtra == null) {
            stringExtra = intent.getStringExtra("message_id");
        }
        Integer num = null;
        if (TextUtils.isEmpty(stringExtra)) {
            u = Tasks.forResult(null);
        } else {
            Bundle bundle = new Bundle();
            Intent intent2 = dl2Var.a;
            String stringExtra2 = intent2.getStringExtra("google.message_id");
            if (stringExtra2 == null) {
                stringExtra2 = intent2.getStringExtra("message_id");
            }
            bundle.putString("google.message_id", stringExtra2);
            Intent intent3 = dl2Var.a;
            if (intent3.hasExtra("google.product_id")) {
                num = Integer.valueOf(intent3.getIntExtra("google.product_id", 0));
            }
            if (num != null) {
                bundle.putInt("google.product_id", num.intValue());
            }
            bundle.putBoolean("supports_message_handled", true);
            hof t = hof.t((Context) this.b);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new djf(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(up3.e, new u6e((CountDownLatch) this.d, (byte) 0));
    }

    private final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uz1.c():void");
    }

    @Override
    public final void run() {
        d90 d90Var;
        nc9 nc9Var;
        Bundle bundle = null;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((wz1) this.d).K((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                le9 le9Var = (le9) this.d;
                le9Var.b((d90) this.b, (TaskCompletionSource) this.c);
                ((AtomicInteger) le9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(le9Var.b, le9Var.a()) * (60000.0d / le9Var.a));
                String str = "Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(min / 1000.0d)) + " s for report: " + d90Var.b;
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
                    obj = ((ap4) this.b).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.d).post(new zt4((bp4) this.c, obj, (byte) 10));
                return;
            case 3:
                fna fnaVar = (fna) this.d;
                fnaVar.d.c.remove((String) this.b);
                mg9 mg9Var = (mg9) this.c;
                if (!(mg9Var.a instanceof u3)) {
                    try {
                        mg9Var.get();
                        return;
                    } catch (Exception e) {
                        fnaVar.c.l(e);
                        return;
                    }
                }
                return;
            case 4:
                a5d.h((View) this.b, (ufb) this.c);
                ((ValueAnimator) this.d).start();
                return;
            case 5:
                z46 z46Var = (z46) this.b;
                ah8 ah8Var = (ah8) this.d;
                if (ah8Var.a > 0) {
                    Bundle bundle2 = (Bundle) ah8Var.c;
                    if (bundle2 != null) {
                        bundle = bundle2.getBundle((String) this.c);
                    }
                    z46Var.onCreate(bundle);
                }
                if (ah8Var.a >= 2) {
                    z46Var.onStart();
                }
                if (ah8Var.a >= 3) {
                    z46Var.onResume();
                }
                if (ah8Var.a >= 4) {
                    z46Var.onStop();
                }
                if (ah8Var.a >= 5) {
                    z46Var.onDestroy();
                    return;
                }
                return;
            case 6:
                a();
                return;
            case 7:
                lqd.H((lqd) this.b, (e29) this.c, (zg0) this.d);
                return;
            case 8:
                lqd.G((lqd) this.b, (ru2) this.c, (su2) this.d);
                return;
            case 9:
                b();
                return;
            case 10:
                c();
                return;
            default:
                synchronized (((xof) this.b).I) {
                    nc9Var = (nc9) ((xof) this.b).I.get((String) this.c);
                }
                if (nc9Var != null) {
                    nc9Var.o((String) this.d);
                    return;
                } else {
                    xof.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
                    return;
                }
        }
    }

    public uz1(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public uz1(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public uz1() {
        this.a = (byte) 2;
    }

    public uz1(View view, e5d e5dVar, ufb ufbVar, ValueAnimator valueAnimator) {
        this.a = (byte) 4;
        this.b = view;
        this.c = ufbVar;
        this.d = valueAnimator;
    }
}
