package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
public final class j33 extends z23 {
    public final Context e;
    public q23 f;
    public Executor g;
    public CancellationSignal h;
    public final z13 i;

    public j33(Context context) {
        context.getClass();
        this.e = context;
        this.i = new z13(this, new Handler(Looper.getMainLooper()), (byte) 3);
    }
}
