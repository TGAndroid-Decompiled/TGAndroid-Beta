package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
public final class qz implements Runnable {
    public static Handler f;
    public final swd e;
    public volatile int b = 1;
    public final AtomicBoolean c = new AtomicBoolean();
    public final AtomicBoolean d = new AtomicBoolean();
    public final pu7 a = new pu7(this, new ou7(this, (byte) 0));

    public qz(swd swdVar) {
        this.e = swdVar;
    }

    public final void a() {
        swd swdVar = this.e;
        int i = 0;
        for (gc5 gc5Var : swdVar.j) {
            if (gc5Var.a(swdVar)) {
                i++;
            }
        }
        try {
            swdVar.i.tryAcquire(i, 5L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Log.i("GACSignInLoader", "Unexpected InterruptedException", e);
            Thread.currentThread().interrupt();
        }
    }

    public final void b(Object obj) {
        Handler handler;
        synchronized (qz.class) {
            handler = f;
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
                f = handler;
            }
        }
        handler.post(new mee(this, obj, false, (byte) 7));
    }

    @Override
    public final void run() {
        this.e.a();
    }
}
