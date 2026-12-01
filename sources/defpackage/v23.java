package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
public final class v23 extends v33 {
    public final Context e;
    public l33 f;
    public Executor g;
    public CancellationSignal h;
    public final u23 i;

    public v23(Context context) {
        context.getClass();
        this.e = context;
        this.i = new u23(this, new Handler(Looper.getMainLooper()), (byte) 0);
    }
}
