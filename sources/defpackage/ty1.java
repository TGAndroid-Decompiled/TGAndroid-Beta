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
public final class ty1 implements Runnable {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public ty1(nei neiVar, mqg mqgVar, String str) {
        this.a = (byte) 9;
        this.b = neiVar;
        this.c = mqgVar;
        this.d = str;
    }

    private final void a() {
        ie9 ie9Var;
        isg isgVar = (isg) this.b;
        HashMap hashMap = isgVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            ie9Var = (ie9) isgVar.c.D.get(str);
        }
        if (ie9Var != null) {
            ie9Var.o((String) this.d);
        } else {
            psg.H.b("Discarded message for unknown namespace '%s'", str);
        }
    }

    private final void b() {
        int i;
        Task u;
        dk2 dk2Var = (dk2) this.c;
        Intent intent = dk2Var.a;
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
            Intent intent2 = dk2Var.a;
            String stringExtra2 = intent2.getStringExtra("google.message_id");
            if (stringExtra2 == null) {
                stringExtra2 = intent2.getStringExtra("message_id");
            }
            bundle.putString("google.message_id", stringExtra2);
            Intent intent3 = dk2Var.a;
            if (intent3.hasExtra("google.product_id")) {
                num = Integer.valueOf(intent3.getIntExtra("google.product_id", 0));
            }
            if (num != null) {
                bundle.putInt("google.product_id", num.intValue());
            }
            bundle.putBoolean("supports_message_handled", true);
            nti t = nti.t((Context) this.b);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new joi(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(nq3.e, new ina((CountDownLatch) this.d, (byte) 21));
    }

    private final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ty1.c():void");
    }

    @Override
    public final void run() {
        aa0 aa0Var;
        ie9 ie9Var;
        Bundle bundle = null;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((ux1) this.d).O((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                fg9 fg9Var = (fg9) this.d;
                fg9Var.b((aa0) this.b, (TaskCompletionSource) this.c);
                ((AtomicInteger) fg9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(fg9Var.b, fg9Var.a()) * (60000.0d / fg9Var.a));
                String str = "Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(min / 1000.0d)) + " s for report: " + aa0Var.b;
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
                    obj = ((dq4) this.b).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.d).post(new kv4((eq4) this.c, obj, (byte) 10));
                return;
            case 3:
                zma zmaVar = (zma) this.d;
                zmaVar.d.c.remove((String) this.b);
                zh9 zh9Var = (zh9) this.c;
                if (!(zh9Var.a instanceof v3)) {
                    try {
                        zh9Var.get();
                        return;
                    } catch (Exception e) {
                        zmaVar.c.l(e);
                        return;
                    }
                }
                return;
            case 4:
                q66 q66Var = (q66) this.b;
                yj8 yj8Var = (yj8) this.d;
                if (yj8Var.a > 0) {
                    Bundle bundle2 = (Bundle) yj8Var.c;
                    if (bundle2 != null) {
                        bundle = bundle2.getBundle((String) this.c);
                    }
                    q66Var.onCreate(bundle);
                }
                if (yj8Var.a >= 2) {
                    q66Var.onStart();
                }
                if (yj8Var.a >= 3) {
                    q66Var.onResume();
                }
                if (yj8Var.a >= 4) {
                    q66Var.onStop();
                }
                if (yj8Var.a >= 5) {
                    q66Var.onDestroy();
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                awg.H((awg) this.b, (m59) this.c, (uf0) this.d);
                return;
            case 7:
                awg.G((awg) this.b, (xt2) this.c, (yt2) this.d);
                return;
            case 8:
                b();
                return;
            case 9:
                c();
                return;
            default:
                synchronized (((dui) this.b).I) {
                    ie9Var = (ie9) ((dui) this.b).I.get((String) this.c);
                }
                if (ie9Var != null) {
                    ie9Var.o((String) this.d);
                    return;
                } else {
                    dui.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
                    return;
                }
        }
    }

    public ty1(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public ty1(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public ty1() {
        this.a = (byte) 2;
    }
}
