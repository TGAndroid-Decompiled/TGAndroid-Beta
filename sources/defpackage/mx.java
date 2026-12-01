package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
public final class mx implements Runnable {
    public static Handler f;
    public final eed e;
    public volatile int b = 1;
    public final AtomicBoolean c = new AtomicBoolean();
    public final AtomicBoolean d = new AtomicBoolean();
    public final gk7 a = new gk7(this, new fk7(this, (byte) 0));

    public mx(eed eedVar) {
        this.e = eedVar;
    }

    public final void a() {
        eed eedVar = this.e;
        int i = 0;
        for (c35 c35Var : eedVar.j) {
            if (c35Var.a(eedVar)) {
                i++;
            }
        }
        try {
            eedVar.i.tryAcquire(i, 5L, TimeUnit.SECONDS);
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
        handler.post(new dwd((Object) this, obj, false, (byte) 7));
    }

    @Override
    public final void run() {
        this.e.a();
    }
}
