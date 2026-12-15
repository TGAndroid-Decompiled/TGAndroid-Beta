package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
public final class ly implements Runnable {
    public static Handler f;
    public final ejd e;
    public volatile int b = 1;
    public final AtomicBoolean c = new AtomicBoolean();
    public final AtomicBoolean d = new AtomicBoolean();
    public final gn7 a = new gn7(this, new fn7(this, (byte) 0));

    public ly(ejd ejdVar) {
        this.e = ejdVar;
    }

    public final void a() {
        ejd ejdVar = this.e;
        int i = 0;
        for (f65 f65Var : ejdVar.j) {
            if (f65Var.b(ejdVar)) {
                i++;
            }
        }
        try {
            ejdVar.i.tryAcquire(i, 5L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Log.i("GACSignInLoader", "Unexpected InterruptedException", e);
            Thread.currentThread().interrupt();
        }
    }

    public final void b(Object obj) {
        Handler handler;
        synchronized (ly.class) {
            handler = f;
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
                f = handler;
            }
        }
        handler.post(new b1e((Object) this, obj, false, (byte) 7));
    }

    @Override
    public final void run() {
        this.e.a();
    }
}
