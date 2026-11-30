package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
public final class nx implements Runnable {
    public static Handler f;
    public final cdd e;
    public volatile int b = 1;
    public final AtomicBoolean c = new AtomicBoolean();
    public final AtomicBoolean d = new AtomicBoolean();
    public final fj7 a = new fj7(this, new ej7(this, (byte) 0));

    public nx(cdd cddVar) {
        this.e = cddVar;
    }

    public final void a() {
        cdd cddVar = this.e;
        int i = 0;
        for (d25 d25Var : cddVar.j) {
            if (d25Var.a(cddVar)) {
                i++;
            }
        }
        try {
            cddVar.i.tryAcquire(i, 5L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Log.i("GACSignInLoader", "Unexpected InterruptedException", e);
            Thread.currentThread().interrupt();
        }
    }

    public final void b(Object obj) {
        Handler handler;
        synchronized (nx.class) {
            handler = f;
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
                f = handler;
            }
        }
        handler.post(new avd((Object) this, obj, false, (byte) 7));
    }

    @Override
    public final void run() {
        this.e.a();
    }
}
