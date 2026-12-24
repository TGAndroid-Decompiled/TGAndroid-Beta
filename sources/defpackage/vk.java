package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
public final class vk {
    public static final Uri g = Uri.parse("content://androidx.car.app.connection");
    public final Context a;
    public final j57 b;
    public final Executor c;
    public final uk d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;

    public vk(Context context, j57 j57Var) {
        this.a = context.getApplicationContext();
        this.b = j57Var;
        Executor a = af0.a();
        this.c = a;
        this.d = new uk(this, (byte) 0);
        this.e = new AtomicBoolean();
        this.f = new AtomicBoolean();
        a.execute(new tk(this, (byte) 1));
    }

    public final void a() {
        IntentFilter intentFilter = new IntentFilter("androidx.car.app.connection.action.CAR_CONNECTION_UPDATED");
        int i = Build.VERSION.SDK_INT;
        uk ukVar = this.d;
        Context context = this.a;
        if (i >= 33) {
            context.registerReceiver(ukVar, intentFilter, 2);
        } else {
            td.o(context, ukVar, intentFilter, 2);
        }
        b();
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vk.b():void");
    }
}
