package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
public final class ik {
    public static final Uri g = Uri.parse("content://androidx.car.app.connection");
    public final Context a;
    public final v17 b;
    public final Executor c;
    public final hk d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;

    public ik(Context context, v17 v17Var) {
        this.a = context.getApplicationContext();
        this.b = v17Var;
        Executor a = oe0.a();
        this.c = a;
        this.d = new hk(this, (byte) 0);
        this.e = new AtomicBoolean();
        this.f = new AtomicBoolean();
        a.execute(new gk(this, (byte) 1));
    }

    public final void a() {
        IntentFilter intentFilter = new IntentFilter("androidx.car.app.connection.action.CAR_CONNECTION_UPDATED");
        int i = Build.VERSION.SDK_INT;
        hk hkVar = this.d;
        Context context = this.a;
        if (i >= 33) {
            context.registerReceiver(hkVar, intentFilter, 2);
        } else {
            ds.n(context, hkVar, intentFilter);
        }
        b();
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ik.b():void");
    }
}
