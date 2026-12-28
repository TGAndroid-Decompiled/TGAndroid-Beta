package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
public final class hl {
    public static final Uri g = Uri.parse("content://androidx.car.app.connection");
    public final Context a;
    public final e47 b;
    public final Executor c;
    public final gl d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;

    public hl(Context context, e47 e47Var) {
        this.a = context.getApplicationContext();
        this.b = e47Var;
        Executor a = pf0.a();
        this.c = a;
        this.d = new gl(this, (byte) 0);
        this.e = new AtomicBoolean();
        this.f = new AtomicBoolean();
        a.execute(new fl(this, (byte) 1));
    }

    public final void a() {
        IntentFilter intentFilter = new IntentFilter("androidx.car.app.connection.action.CAR_CONNECTION_UPDATED");
        int i = Build.VERSION.SDK_INT;
        gl glVar = this.d;
        Context context = this.a;
        if (i >= 33) {
            context.registerReceiver(glVar, intentFilter, 2);
        } else {
            pe.w(context, glVar, intentFilter, 2);
        }
        b();
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hl.b():void");
    }
}
