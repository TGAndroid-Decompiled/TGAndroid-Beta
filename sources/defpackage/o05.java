package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
public final class o05 extends m43 {
    public final Context e;
    public c43 f;
    public Executor g;
    public CancellationSignal h;
    public final l33 i;

    public o05(Context context) {
        context.getClass();
        this.e = context;
        this.i = new l33(this, new Handler(Looper.getMainLooper()), (byte) 4);
    }
}
