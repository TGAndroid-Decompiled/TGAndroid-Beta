package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
public final class a83 extends q73 {
    public final Context e;
    public g73 f;
    public Executor g;
    public CancellationSignal h;
    public final o63 i;

    public a83(Context context) {
        context.getClass();
        this.e = context;
        this.i = new o63(this, new Handler(Looper.getMainLooper()), (byte) 3);
    }
}
