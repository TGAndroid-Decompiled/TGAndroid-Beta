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
public final class uz1 implements Runnable {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public uz1(ikf ikfVar, zob zobVar, String str) {
        this.a = (byte) 9;
        this.b = ikfVar;
        this.c = zobVar;
        this.d = str;
    }

    private final void a() {
        sk9 sk9Var;
        yxd yxdVar = (yxd) this.b;
        HashMap hashMap = yxdVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            sk9Var = (sk9) yxdVar.c.D.get(str);
        }
        if (sk9Var != null) {
            sk9Var.o((String) this.d);
        } else {
            fyd.H.b("Discarded message for unknown namespace '%s'", str);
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
            kzf t = kzf.t((Context) this.b);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new guf(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(qr3.e, new rdd((CountDownLatch) this.d, (byte) 9));
    }

    private final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uz1.c():void");
    }

    @Override
    public final void run() {
        m90 m90Var;
        sk9 sk9Var;
        Bundle bundle = null;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((wz1) this.d).L((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                qm9 qm9Var = (qm9) this.d;
                qm9Var.b((m90) this.b, (TaskCompletionSource) this.c);
                ((AtomicInteger) qm9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(qm9Var.b, qm9Var.a()) * (60000.0d / qm9Var.a));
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
                ((Handler) this.d).post(new dx4((wr4) this.c, obj, (byte) 10));
                return;
            case 3:
                ova ovaVar = (ova) this.d;
                ovaVar.d.c.remove((String) this.b);
                mo9 mo9Var = (mo9) this.c;
                if (!(mo9Var.a instanceof u3)) {
                    try {
                        mo9Var.get();
                        return;
                    } catch (Exception e) {
                        ovaVar.c.l(e);
                        return;
                    }
                }
                return;
            case 4:
                ga6 ga6Var = (ga6) this.b;
                cp8 cp8Var = (cp8) this.d;
                if (cp8Var.a > 0) {
                    Bundle bundle2 = (Bundle) cp8Var.c;
                    if (bundle2 != null) {
                        bundle = bundle2.getBundle((String) this.c);
                    }
                    ga6Var.onCreate(bundle);
                }
                if (cp8Var.a >= 2) {
                    ga6Var.onStart();
                }
                if (cp8Var.a >= 3) {
                    ga6Var.onResume();
                }
                if (cp8Var.a >= 4) {
                    ga6Var.onStop();
                }
                if (cp8Var.a >= 5) {
                    ga6Var.onDestroy();
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                r1e.H((r1e) this.b, (en4) this.c, (mh0) this.d);
                return;
            case 7:
                r1e.G((r1e) this.b, (aw2) this.c, (bw2) this.d);
                return;
            case 8:
                b();
                return;
            case 9:
                c();
                return;
            default:
                synchronized (((a0g) this.b).I) {
                    sk9Var = (sk9) ((a0g) this.b).I.get((String) this.c);
                }
                if (sk9Var != null) {
                    sk9Var.o((String) this.d);
                    return;
                } else {
                    a0g.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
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
}
