package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
public final class d53 extends s43 {
    public final Context e;
    public j43 f;
    public Executor g;
    public CancellationSignal h;
    public final s33 i;

    public d53(Context context) {
        context.getClass();
        this.e = context;
        this.i = new s33(this, new Handler(Looper.getMainLooper()), (byte) 3);
    }
}
