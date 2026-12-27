package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
public final class oz implements Runnable {
    public static Handler f;
    public final zff e;
    public volatile int b = 1;
    public final AtomicBoolean c = new AtomicBoolean();
    public final AtomicBoolean d = new AtomicBoolean();
    public final lu7 a = new lu7(this, new ku7(this, (byte) 0));

    public oz(zff zffVar) {
        this.e = zffVar;
    }

    public final void a() {
        zff zffVar = this.e;
        int i = 0;
        for (ac5 ac5Var : zffVar.j) {
            if (ac5Var.a(zffVar)) {
                i++;
            }
        }
        try {
            zffVar.i.tryAcquire(i, 5L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Log.i("GACSignInLoader", "Unexpected InterruptedException", e);
            Thread.currentThread().interrupt();
        }
    }

    public final void b(Object obj) {
        Handler handler;
        synchronized (oz.class) {
            handler = f;
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
                f = handler;
            }
        }
        handler.post(new sxf(this, obj, false, (byte) 7));
    }

    @Override
    public final void run() {
        this.e.a();
    }
}
