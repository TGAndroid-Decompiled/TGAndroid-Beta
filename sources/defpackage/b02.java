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

    public b02(ief iefVar, bec becVar, String str) {
        this.a = (byte) 9;
        this.b = iefVar;
        this.c = becVar;
        this.d = str;
    }

    private final void a() {
        vg9 vg9Var;
        yrd yrdVar = (yrd) this.b;
        HashMap hashMap = yrdVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            vg9Var = (vg9) yrdVar.c.D.get(str);
        }
        if (vg9Var != null) {
            vg9Var.o((String) this.d);
        } else {
            fsd.H.b("Discarded message for unknown namespace '%s'", str);
        }
    }

    private final void b() {
        int i;
        Task u;
        ql2 ql2Var = (ql2) this.c;
        Intent intent = ql2Var.a;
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
            Intent intent2 = ql2Var.a;
            String stringExtra2 = intent2.getStringExtra("google.message_id");
            if (stringExtra2 == null) {
                stringExtra2 = intent2.getStringExtra("message_id");
            }
            bundle.putString("google.message_id", stringExtra2);
            Intent intent3 = ql2Var.a;
            if (intent3.hasExtra("google.product_id")) {
                num = Integer.valueOf(intent3.getIntExtra("google.product_id", 0));
            }
            if (num != null) {
                bundle.putInt("google.product_id", num.intValue());
            }
            bundle.putBoolean("supports_message_handled", true);
            ktf t = ktf.t((Context) this.b);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new gof(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(uq3.e, new he9((CountDownLatch) this.d, (byte) 29));
    }

    private final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b02.c():void");
    }

    @Override
    public final void run() {
        g90 g90Var;
        vg9 vg9Var;
        Bundle bundle = null;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((d02) this.d).L((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                ti9 ti9Var = (ti9) this.d;
                ti9Var.b((g90) this.b, (TaskCompletionSource) this.c);
                ((AtomicInteger) ti9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(ti9Var.b, ti9Var.a()) * (60000.0d / ti9Var.a));
                String str = "Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(min / 1000.0d)) + " s for report: " + g90Var.b;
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
                    obj = ((br4) this.b).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.d).post(new dw4((cr4) this.c, obj, (byte) 10));
                return;
            case 3:
                ura uraVar = (ura) this.d;
                uraVar.d.c.remove((String) this.b);
                uk9 uk9Var = (uk9) this.c;
                if (!(uk9Var.a instanceof u3)) {
                    try {
                        uk9Var.get();
                        return;
                    } catch (Exception e) {
                        uraVar.c.l(e);
                        return;
                    }
                }
                return;
            case 4:
                o76 o76Var = (o76) this.b;
                jl8 jl8Var = (jl8) this.d;
                if (jl8Var.a > 0) {
                    Bundle bundle2 = (Bundle) jl8Var.c;
                    if (bundle2 != null) {
                        bundle = bundle2.getBundle((String) this.c);
                    }
                    o76Var.onCreate(bundle);
                }
                if (jl8Var.a >= 2) {
                    o76Var.onStart();
                }
                if (jl8Var.a >= 3) {
                    o76Var.onResume();
                }
                if (jl8Var.a >= 4) {
                    o76Var.onStop();
                }
                if (jl8Var.a >= 5) {
                    o76Var.onDestroy();
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                pvd.I((pvd) this.b, (xu4) this.c, (wh0) this.d);
                return;
            case 7:
                pvd.H((pvd) this.b, (mv2) this.c, (nv2) this.d);
                return;
            case 8:
                b();
                return;
            case 9:
                c();
                return;
            default:
                synchronized (((auf) this.b).I) {
                    vg9Var = (vg9) ((auf) this.b).I.get((String) this.c);
                }
                if (vg9Var != null) {
                    vg9Var.o((String) this.d);
                    return;
                } else {
                    auf.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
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
