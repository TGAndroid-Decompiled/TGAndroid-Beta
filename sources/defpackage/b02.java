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

    public b02(zgf zgfVar, ugc ugcVar, String str) {
        this.a = (byte) 9;
        this.b = zgfVar;
        this.c = ugcVar;
        this.d = str;
    }

    private final void a() {
        xi9 xi9Var;
        pud pudVar = (pud) this.b;
        HashMap hashMap = pudVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            xi9Var = (xi9) pudVar.c.D.get(str);
        }
        if (xi9Var != null) {
            xi9Var.o((String) this.d);
        } else {
            wud.H.b("Discarded message for unknown namespace '%s'", str);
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
            cwf t = cwf.t((Context) this.b);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new yqf(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(nr3.e, new ejd((CountDownLatch) this.d, (byte) 6));
    }

    private final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b02.c():void");
    }

    @Override
    public final void run() {
        m90 m90Var;
        xi9 xi9Var;
        Bundle bundle = null;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((d02) this.d).L((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                vk9 vk9Var = (vk9) this.d;
                vk9Var.b((m90) this.b, (TaskCompletionSource) this.c);
                ((AtomicInteger) vk9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(vk9Var.b, vk9Var.a()) * (60000.0d / vk9Var.a));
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
                ((Handler) this.d).post(new yw4((wr4) this.c, obj, (byte) 10));
                return;
            case 3:
                xta xtaVar = (xta) this.d;
                xtaVar.d.c.remove((String) this.b);
                pm9 pm9Var = (pm9) this.c;
                if (!(pm9Var.a instanceof u3)) {
                    try {
                        pm9Var.get();
                        return;
                    } catch (Exception e) {
                        xtaVar.c.l(e);
                        return;
                    }
                }
                return;
            case 4:
                u96 u96Var = (u96) this.b;
                mn8 mn8Var = (mn8) this.d;
                if (mn8Var.a > 0) {
                    Bundle bundle2 = (Bundle) mn8Var.c;
                    if (bundle2 != null) {
                        bundle = bundle2.getBundle((String) this.c);
                    }
                    u96Var.onCreate(bundle);
                }
                if (mn8Var.a >= 2) {
                    u96Var.onStart();
                }
                if (mn8Var.a >= 3) {
                    u96Var.onResume();
                }
                if (mn8Var.a >= 4) {
                    u96Var.onStop();
                }
                if (mn8Var.a >= 5) {
                    u96Var.onDestroy();
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                hyd.I((hyd) this.b, (c09) this.c, (mh0) this.d);
                return;
            case 7:
                hyd.H((hyd) this.b, (cw2) this.c, (dw2) this.d);
                return;
            case 8:
                b();
                return;
            case 9:
                c();
                return;
            default:
                synchronized (((swf) this.b).I) {
                    xi9Var = (xi9) ((swf) this.b).I.get((String) this.c);
                }
                if (xi9Var != null) {
                    xi9Var.o((String) this.d);
                    return;
                } else {
                    swf.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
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
