package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
public final class h53 extends w43 {
    public final Context e;
    public n43 f;
    public Executor g;
    public CancellationSignal h;
    public final w33 i;

    public h53(Context context) {
        context.getClass();
        this.e = context;
        this.i = new w33(this, new Handler(Looper.getMainLooper()), (byte) 3);
    }
}
