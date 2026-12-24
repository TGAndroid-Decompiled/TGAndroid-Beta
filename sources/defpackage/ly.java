package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
public final class ly implements Runnable {
    public static Handler f;
    public final zmd e;
    public volatile int b = 1;
    public final AtomicBoolean c = new AtomicBoolean();
    public final AtomicBoolean d = new AtomicBoolean();
    public final oo7 a = new oo7(this, new no7(this, (byte) 0));

    public ly(zmd zmdVar) {
        this.e = zmdVar;
    }

    public final void a() {
        zmd zmdVar = this.e;
        int i = 0;
        for (s65 s65Var : zmdVar.j) {
            if (s65Var.a(zmdVar)) {
                i++;
            }
        }
        try {
            zmdVar.i.tryAcquire(i, 5L, TimeUnit.SECONDS);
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
        handler.post(new y4e((Object) this, obj, false, (byte) 7));
    }

    @Override
    public final void run() {
        this.e.a();
    }
}
