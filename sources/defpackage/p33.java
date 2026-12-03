package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
public final class p33 extends p43 {
    public final Context e;
    public f43 f;
    public Executor g;
    public CancellationSignal h;
    public final o33 i;

    public p33(Context context) {
        context.getClass();
        this.e = context;
        this.i = new o33(this, new Handler(Looper.getMainLooper()), (byte) 0);
    }
}
