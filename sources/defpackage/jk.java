package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
public final class jk {
    public static final Uri g = Uri.parse("content://androidx.car.app.connection");
    public final Context a;
    public final x17 b;
    public final Executor c;
    public final ik d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;

    public jk(Context context, x17 x17Var) {
        this.a = context.getApplicationContext();
        this.b = x17Var;
        Executor a = pe0.a();
        this.c = a;
        this.d = new ik(this, (byte) 0);
        this.e = new AtomicBoolean();
        this.f = new AtomicBoolean();
        a.execute(new hk(this, (byte) 1));
    }

    public final void a() {
        IntentFilter intentFilter = new IntentFilter("androidx.car.app.connection.action.CAR_CONNECTION_UPDATED");
        int i = Build.VERSION.SDK_INT;
        ik ikVar = this.d;
        Context context = this.a;
        if (i >= 33) {
            context.registerReceiver(ikVar, intentFilter, 2);
        } else {
            es.n(context, ikVar, intentFilter);
        }
        b();
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jk.b():void");
    }
}
