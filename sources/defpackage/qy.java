package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
public final class qy implements Runnable {
    public static Handler f;
    public final fud e;
    public volatile int b = 1;
    public final AtomicBoolean c = new AtomicBoolean();
    public final AtomicBoolean d = new AtomicBoolean();
    public final dt7 a = new dt7(this, new ct7(this, (byte) 0));

    public qy(fud fudVar) {
        this.e = fudVar;
    }

    public final void a() {
        fud fudVar = this.e;
        int i = 0;
        for (ya5 ya5Var : fudVar.j) {
            if (ya5Var.a(fudVar)) {
                i++;
            }
        }
        try {
            fudVar.i.tryAcquire(i, 5L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Log.i("GACSignInLoader", "Unexpected InterruptedException", e);
            Thread.currentThread().interrupt();
        }
    }

    public final void b(Object obj) {
        Handler handler;
        synchronized (qy.class) {
            handler = f;
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
                f = handler;
            }
        }
        handler.post(new vbe(this, obj, false, (byte) 7));
    }

    @Override
    public final void run() {
        this.e.a();
    }
}
