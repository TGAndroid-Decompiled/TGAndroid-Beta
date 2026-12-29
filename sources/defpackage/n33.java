package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
public final class n33 extends n43 {
    public final Context e;
    public d43 f;
    public Executor g;
    public CancellationSignal h;
    public final m33 i;

    public n33(Context context) {
        context.getClass();
        this.e = context;
        this.i = new m33(this, new Handler(Looper.getMainLooper()), (byte) 0);
    }
}
