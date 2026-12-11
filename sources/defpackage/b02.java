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

    public b02(tef tefVar, qec qecVar, String str) {
        this.a = (byte) 9;
        this.b = tefVar;
        this.c = qecVar;
        this.d = str;
    }

    private final void a() {
        ph9 ph9Var;
        ksd ksdVar = (ksd) this.b;
        HashMap hashMap = ksdVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            ph9Var = (ph9) ksdVar.c.D.get(str);
        }
        if (ph9Var != null) {
            ph9Var.o((String) this.d);
        } else {
            rsd.H.b("Discarded message for unknown namespace '%s'", str);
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
        boolean isEmpty = TextUtils.isEmpty(stringExtra);
        Integer num = null;
        if (isEmpty) {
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
            vtf t = vtf.t((Context) this.b);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new rof(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(wq3.e, new ykd((CountDownLatch) this.d, (byte) 4));
    }

    private final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b02.c():void");
    }

    @Override
    public final void run() {
        l90 l90Var;
        ph9 ph9Var;
        Bundle bundle = null;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((d02) this.d).L((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                oj9 oj9Var = (oj9) this.d;
                oj9Var.b((l90) this.b, (TaskCompletionSource) this.c);
                ((AtomicInteger) oj9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(oj9Var.b, oj9Var.a()) * (60000.0d / oj9Var.a));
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
                    obj = ((fr4) this.b).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.d).post(new gw4((gr4) this.c, obj, (byte) 10));
                return;
            case 3:
                isa isaVar = (isa) this.d;
                isaVar.d.c.remove((String) this.b);
                gl9 gl9Var = (gl9) this.c;
                if (!(gl9Var.a instanceof u3)) {
                    try {
                        gl9Var.get();
                        return;
                    } catch (Exception e) {
                        isaVar.c.l(e);
                        return;
                    }
                }
                return;
            case 4:
                t86 t86Var = (t86) this.b;
                gm8 gm8Var = (gm8) this.d;
                if (gm8Var.a > 0) {
                    Bundle bundle2 = (Bundle) gm8Var.c;
                    if (bundle2 != null) {
                        bundle = bundle2.getBundle((String) this.c);
                    }
                    t86Var.onCreate(bundle);
                }
                if (gm8Var.a >= 2) {
                    t86Var.onStart();
                }
                if (gm8Var.a >= 3) {
                    t86Var.onResume();
                }
                if (gm8Var.a >= 4) {
                    t86Var.onStop();
                }
                if (gm8Var.a >= 5) {
                    t86Var.onDestroy();
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                bwd.I((bwd) this.b, (fu8) this.c, (mh0) this.d);
                return;
            case 7:
                bwd.H((bwd) this.b, (qv2) this.c, (rv2) this.d);
                return;
            case 8:
                b();
                return;
            case 9:
                c();
                return;
            default:
                synchronized (((luf) this.b).I) {
                    ph9Var = (ph9) ((luf) this.b).I.get((String) this.c);
                }
                if (ph9Var != null) {
                    ph9Var.o((String) this.d);
                    return;
                } else {
                    luf.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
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
