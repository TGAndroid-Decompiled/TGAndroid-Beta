package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
public final class ow4 extends b33 {
    public final Context e;
    public s23 f;
    public Executor g;
    public CancellationSignal h;
    public final a23 i;

    public ow4(Context context) {
        context.getClass();
        this.e = context;
        this.i = new a23(this, new Handler(Looper.getMainLooper()), (byte) 4);
    }
}
