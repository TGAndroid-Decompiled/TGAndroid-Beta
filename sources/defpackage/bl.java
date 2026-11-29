package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
public final class bl {
    public static final Uri g = Uri.parse("content://androidx.car.app.connection");
    public final Context a;
    public final wz6 b;
    public final Executor c;
    public final al d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;

    public bl(Context context, wz6 wz6Var) {
        this.a = context.getApplicationContext();
        this.b = wz6Var;
        Executor a = re0.a();
        this.c = a;
        this.d = new al(this, (byte) 0);
        this.e = new AtomicBoolean();
        this.f = new AtomicBoolean();
        a.execute(new zk(this, (byte) 1));
    }

    public final void a() {
        IntentFilter intentFilter = new IntentFilter("androidx.car.app.connection.action.CAR_CONNECTION_UPDATED");
        int i = Build.VERSION.SDK_INT;
        al alVar = this.d;
        Context context = this.a;
        if (i >= 33) {
            context.registerReceiver(alVar, intentFilter, 2);
        } else {
            rs.n(context, alVar, intentFilter);
        }
        b();
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl.b():void");
    }
}
