package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
public final class o53 extends o63 {
    public final Context e;
    public e63 f;
    public Executor g;
    public CancellationSignal h;
    public final n53 i;

    public o53(Context context) {
        context.getClass();
        this.e = context;
        this.i = new n53(this, new Handler(Looper.getMainLooper()), (byte) 0);
    }
}
