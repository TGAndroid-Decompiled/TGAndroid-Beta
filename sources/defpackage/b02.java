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

    public b02(lgf lgfVar, bza bzaVar, String str) {
        this.a = (byte) 9;
        this.b = lgfVar;
        this.c = bzaVar;
        this.d = str;
    }

    private final void a() {
        ri9 ri9Var;
        bud budVar = (bud) this.b;
        HashMap hashMap = budVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            ri9Var = (ri9) budVar.c.D.get(str);
        }
        if (ri9Var != null) {
            ri9Var.o((String) this.d);
        } else {
            iud.H.b("Discarded message for unknown namespace '%s'", str);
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
            ovf t = ovf.t((Context) this.b);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new kqf(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(kr3.e, new rid((CountDownLatch) this.d, (byte) 6));
    }

    private final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b02.c():void");
    }

    @Override
    public final void run() {
        m90 m90Var;
        ri9 ri9Var;
        Bundle bundle = null;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((d02) this.d).L((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                pk9 pk9Var = (pk9) this.d;
                pk9Var.b((m90) this.b, (TaskCompletionSource) this.c);
                ((AtomicInteger) pk9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(pk9Var.b, pk9Var.a()) * (60000.0d / pk9Var.a));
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
                    obj = ((sr4) this.b).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.d).post(new tw4((tr4) this.c, obj, (byte) 10));
                return;
            case 3:
                rta rtaVar = (rta) this.d;
                rtaVar.d.c.remove((String) this.b);
                jm9 jm9Var = (jm9) this.c;
                if (!(jm9Var.a instanceof u3)) {
                    try {
                        jm9Var.get();
                        return;
                    } catch (Exception e) {
                        rtaVar.c.l(e);
                        return;
                    }
                }
                return;
            case 4:
                p96 p96Var = (p96) this.b;
                gn8 gn8Var = (gn8) this.d;
                if (gn8Var.a > 0) {
                    Bundle bundle2 = (Bundle) gn8Var.c;
                    if (bundle2 != null) {
                        bundle = bundle2.getBundle((String) this.c);
                    }
                    p96Var.onCreate(bundle);
                }
                if (gn8Var.a >= 2) {
                    p96Var.onStart();
                }
                if (gn8Var.a >= 3) {
                    p96Var.onResume();
                }
                if (gn8Var.a >= 4) {
                    p96Var.onStop();
                }
                if (gn8Var.a >= 5) {
                    p96Var.onDestroy();
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                txd.I((txd) this.b, (uz8) this.c, (mh0) this.d);
                return;
            case 7:
                txd.H((txd) this.b, (cw2) this.c, (dw2) this.d);
                return;
            case 8:
                b();
                return;
            case 9:
                c();
                return;
            default:
                synchronized (((ewf) this.b).I) {
                    ri9Var = (ri9) ((ewf) this.b).I.get((String) this.c);
                }
                if (ri9Var != null) {
                    ri9Var.o((String) this.d);
                    return;
                } else {
                    ewf.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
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
