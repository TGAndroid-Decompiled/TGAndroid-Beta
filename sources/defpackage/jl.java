package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
public final class jl {
    public static final Uri g = Uri.parse("content://androidx.car.app.connection");
    public final Context a;
    public final o17 b;
    public final Executor c;
    public final il d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;

    public jl(Context context, o17 o17Var) {
        this.a = context.getApplicationContext();
        this.b = o17Var;
        Executor a = jf0.a();
        this.c = a;
        this.d = new il(this, (byte) 0);
        this.e = new AtomicBoolean();
        this.f = new AtomicBoolean();
        a.execute(new hl(this, (byte) 1));
    }

    public final void a() {
        IntentFilter intentFilter = new IntentFilter("androidx.car.app.connection.action.CAR_CONNECTION_UPDATED");
        int i = Build.VERSION.SDK_INT;
        il ilVar = this.d;
        Context context = this.a;
        if (i >= 33) {
            context.registerReceiver(ilVar, intentFilter, 2);
        } else {
            re.w(context, ilVar, intentFilter, 2);
        }
        b();
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl.b():void");
    }
}
