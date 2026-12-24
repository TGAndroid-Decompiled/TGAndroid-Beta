package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
public final class g43 extends g53 {
    public final Context e;
    public w43 f;
    public Executor g;
    public CancellationSignal h;
    public final f43 i;

    public g43(Context context) {
        context.getClass();
        this.e = context;
        this.i = new f43(this, new Handler(Looper.getMainLooper()), (byte) 0);
    }
}
