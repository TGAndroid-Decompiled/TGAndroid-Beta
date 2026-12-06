package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
public final class pk {
    public static final Uri g = Uri.parse("content://androidx.car.app.connection");
    public final Context a;
    public final n27 b;
    public final Executor c;
    public final ok d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;

    public pk(Context context, n27 n27Var) {
        this.a = context.getApplicationContext();
        this.b = n27Var;
        Executor a = ue0.a();
        this.c = a;
        this.d = new ok(this, (byte) 0);
        this.e = new AtomicBoolean();
        this.f = new AtomicBoolean();
        a.execute(new nk(this, (byte) 1));
    }

    public final void a() {
        IntentFilter intentFilter = new IntentFilter("androidx.car.app.connection.action.CAR_CONNECTION_UPDATED");
        int i = Build.VERSION.SDK_INT;
        ok okVar = this.d;
        Context context = this.a;
        if (i >= 33) {
            context.registerReceiver(okVar, intentFilter, 2);
        } else {
            js.n(context, okVar, intentFilter, 2);
        }
        b();
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk.b():void");
    }
}
