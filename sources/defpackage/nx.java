package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
public final class nx implements Runnable {
    public static Handler f;
    public final jbd e;
    public volatile int b = 1;
    public final AtomicBoolean c = new AtomicBoolean();
    public final AtomicBoolean d = new AtomicBoolean();
    public final ci7 a = new ci7(this, new bi7(this, (byte) 0));

    public nx(jbd jbdVar) {
        this.e = jbdVar;
    }

    public final void a() {
        jbd jbdVar = this.e;
        int i = 0;
        for (j15 j15Var : jbdVar.j) {
            if (j15Var.a(jbdVar)) {
                i++;
            }
        }
        try {
            jbdVar.i.tryAcquire(i, 5L, TimeUnit.SECONDS);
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
        handler.post(new ftd((Object) this, obj, false, (byte) 7));
    }

    @Override
    public final void run() {
        this.e.a();
    }
}
