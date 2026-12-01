package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
public final class mx implements Runnable {
    public static Handler f;
    public final bed e;
    public volatile int b = 1;
    public final AtomicBoolean c = new AtomicBoolean();
    public final AtomicBoolean d = new AtomicBoolean();
    public final fk7 a = new fk7(this, new ek7(this, (byte) 0));

    public mx(bed bedVar) {
        this.e = bedVar;
    }

    public final void a() {
        bed bedVar = this.e;
        int i = 0;
        for (b35 b35Var : bedVar.j) {
            if (b35Var.a(bedVar)) {
                i++;
            }
        }
        try {
            bedVar.i.tryAcquire(i, 5L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Log.i("GACSignInLoader", "Unexpected InterruptedException", e);
            Thread.currentThread().interrupt();
        }
    }

    public final void b(Object obj) {
        Handler handler;
        synchronized (mx.class) {
            handler = f;
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
                f = handler;
            }
        }
        handler.post(new awd((Object) this, obj, false, (byte) 7));
    }

    @Override
    public final void run() {
        this.e.a();
    }
}
