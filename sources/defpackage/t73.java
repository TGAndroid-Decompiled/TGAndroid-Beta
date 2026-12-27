package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
public final class t73 extends j73 {
    public final Context e;
    public a73 f;
    public Executor g;
    public CancellationSignal h;
    public final i63 i;

    public t73(Context context) {
        context.getClass();
        this.e = context;
        this.i = new i63(this, new Handler(Looper.getMainLooper()), (byte) 3);
    }
}
