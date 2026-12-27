package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
public final class ul {
    public static final Uri g = Uri.parse("content://androidx.car.app.connection");
    public final Context a;
    public final bb7 b;
    public final Executor c;
    public final tl d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;

    public ul(Context context, bb7 bb7Var) {
        this.a = context.getApplicationContext();
        this.b = bb7Var;
        Executor a = ig0.a();
        this.c = a;
        this.d = new tl(this, (byte) 0);
        this.e = new AtomicBoolean();
        this.f = new AtomicBoolean();
        a.execute(new sl(this, (byte) 1));
    }

    public final void a() {
        IntentFilter intentFilter = new IntentFilter("androidx.car.app.connection.action.CAR_CONNECTION_UPDATED");
        int i = Build.VERSION.SDK_INT;
        tl tlVar = this.d;
        Context context = this.a;
        if (i >= 33) {
            context.registerReceiver(tlVar, intentFilter, 2);
        } else {
            te.w(context, tlVar, intentFilter, 2);
        }
        b();
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ul.b():void");
    }
}
