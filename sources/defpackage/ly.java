package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
public final class ly implements Runnable {
    public static Handler f;
    public final pjd e;
    public volatile int b = 1;
    public final AtomicBoolean c = new AtomicBoolean();
    public final AtomicBoolean d = new AtomicBoolean();
    public final kn7 a = new kn7(this, new jn7(this, (byte) 0));

    public ly(pjd pjdVar) {
        this.e = pjdVar;
    }

    public final void a() {
        pjd pjdVar = this.e;
        int i = 0;
        for (i65 i65Var : pjdVar.j) {
            if (i65Var.b(pjdVar)) {
                i++;
            }
        }
        try {
            pjdVar.i.tryAcquire(i, 5L, TimeUnit.SECONDS);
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
        handler.post(new n1e((Object) this, obj, false, (byte) 7));
    }

    @Override
    public final void run() {
        this.e.a();
    }
}
