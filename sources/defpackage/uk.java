package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
public final class uk {
    public static final Uri g = Uri.parse("content://androidx.car.app.connection");
    public final Context a;
    public final f37 b;
    public final Executor c;
    public final tk d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;

    public uk(Context context, f37 f37Var) {
        this.a = context.getApplicationContext();
        this.b = f37Var;
        Executor a = ze0.a();
        this.c = a;
        this.d = new tk(this, (byte) 0);
        this.e = new AtomicBoolean();
        this.f = new AtomicBoolean();
        a.execute(new sk(this, (byte) 1));
    }

    public final void a() {
        IntentFilter intentFilter = new IntentFilter("androidx.car.app.connection.action.CAR_CONNECTION_UPDATED");
        int i = Build.VERSION.SDK_INT;
        tk tkVar = this.d;
        Context context = this.a;
        if (i >= 33) {
            context.registerReceiver(tkVar, intentFilter, 2);
        } else {
            sd.o(context, tkVar, intentFilter, 2);
        }
        b();
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uk.b():void");
    }
}
