package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
public final class qz implements Runnable {
    public static Handler f;
    public final jvd e;
    public volatile int b = 1;
    public final AtomicBoolean c = new AtomicBoolean();
    public final AtomicBoolean d = new AtomicBoolean();
    public final bu7 a = new bu7(this, new au7(this, (byte) 0));

    public qz(jvd jvdVar) {
        this.e = jvdVar;
    }

    public final void a() {
        jvd jvdVar = this.e;
        int i = 0;
        for (dc5 dc5Var : jvdVar.j) {
            if (dc5Var.a(jvdVar)) {
                i++;
            }
        }
        try {
            jvdVar.i.tryAcquire(i, 5L, TimeUnit.SECONDS);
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
        handler.post(new dde(this, obj, false, (byte) 7));
    }

    @Override
    public final void run() {
        this.e.a();
    }
}
