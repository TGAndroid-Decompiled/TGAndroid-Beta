package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
public final class c83 extends s73 {
    public final Context e;
    public i73 f;
    public Executor g;
    public CancellationSignal h;
    public final q63 i;

    public c83(Context context) {
        context.getClass();
        this.e = context;
        this.i = new q63(this, new Handler(Looper.getMainLooper()), (byte) 3);
    }
}
