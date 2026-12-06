package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
public final class gy implements Runnable {
    public static Handler f;
    public final zgd e;
    public volatile int b = 1;
    public final AtomicBoolean c = new AtomicBoolean();
    public final AtomicBoolean d = new AtomicBoolean();
    public final ql7 a = new ql7(this, new pl7(this, (byte) 0));

    public gy(zgd zgdVar) {
        this.e = zgdVar;
    }

    public final void a() {
        zgd zgdVar = this.e;
        int i = 0;
        for (l45 l45Var : zgdVar.j) {
            if (l45Var.a(zgdVar)) {
                i++;
            }
        }
        try {
            zgdVar.i.tryAcquire(i, 5L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Log.i("GACSignInLoader", "Unexpected InterruptedException", e);
            Thread.currentThread().interrupt();
        }
    }

    public final void b(Object obj) {
        Handler handler;
        synchronized (gy.class) {
            handler = f;
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
                f = handler;
            }
        }
        handler.post(new xyd((Object) this, obj, false, (byte) 7));
    }

    @Override
    public final void run() {
        this.e.a();
    }
}
