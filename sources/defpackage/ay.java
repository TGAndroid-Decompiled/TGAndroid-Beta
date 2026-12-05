package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
public final class ay implements Runnable {
    public static Handler f;
    public final tgd e;
    public volatile int b = 1;
    public final AtomicBoolean c = new AtomicBoolean();
    public final AtomicBoolean d = new AtomicBoolean();
    public final kl7 a = new kl7(this, new jl7(this, (byte) 0));

    public ay(tgd tgdVar) {
        this.e = tgdVar;
    }

    public final void a() {
        tgd tgdVar = this.e;
        int i = 0;
        for (f45 f45Var : tgdVar.j) {
            if (f45Var.a(tgdVar)) {
                i++;
            }
        }
        try {
            tgdVar.i.tryAcquire(i, 5L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Log.i("GACSignInLoader", "Unexpected InterruptedException", e);
            Thread.currentThread().interrupt();
        }
    }

    public final void b(Object obj) {
        Handler handler;
        synchronized (ay.class) {
            handler = f;
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
                f = handler;
            }
        }
        handler.post(new syd((Object) this, obj, false, (byte) 7));
    }

    @Override
    public final void run() {
        this.e.a();
    }
}
