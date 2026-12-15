package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
public final class ly implements Runnable {
    public static Handler f;
    public final njd e;
    public volatile int b = 1;
    public final AtomicBoolean c = new AtomicBoolean();
    public final AtomicBoolean d = new AtomicBoolean();
    public final jn7 a = new jn7(this, new in7(this, (byte) 0));

    public ly(njd njdVar) {
        this.e = njdVar;
    }

    public final void a() {
        njd njdVar = this.e;
        int i = 0;
        for (h65 h65Var : njdVar.j) {
            if (h65Var.b(njdVar)) {
                i++;
            }
        }
        try {
            njdVar.i.tryAcquire(i, 5L, TimeUnit.SECONDS);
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
        handler.post(new l1e((Object) this, obj, false, (byte) 7));
    }

    @Override
    public final void run() {
        this.e.a();
    }
}
