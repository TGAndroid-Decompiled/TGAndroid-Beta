package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
public final class oy implements Runnable {
    public static Handler f;
    public final wbd e;
    public volatile int b = 1;
    public final AtomicBoolean c = new AtomicBoolean();
    public final AtomicBoolean d = new AtomicBoolean();
    public final yi7 a = new yi7(this, new xi7(this, (byte) 0));

    public oy(wbd wbdVar) {
        this.e = wbdVar;
    }

    public final void a() {
        wbd wbdVar = this.e;
        int i = 0;
        for (e25 e25Var : wbdVar.j) {
            if (e25Var.a(wbdVar)) {
                i++;
            }
        }
        try {
            wbdVar.i.tryAcquire(i, 5L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Log.i("GACSignInLoader", "Unexpected InterruptedException", e);
            Thread.currentThread().interrupt();
        }
    }

    public final void b(Object obj) {
        Handler handler;
        synchronized (oy.class) {
            handler = f;
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
                f = handler;
            }
        }
        handler.post(new ttd((Object) this, obj, false, (byte) 7));
    }

    @Override
    public final void run() {
        this.e.a();
    }
}
