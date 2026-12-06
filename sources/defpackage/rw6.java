package defpackage;

import android.media.AudioTrack;
import android.os.Handler;
import java.util.concurrent.ScheduledExecutorService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class rw6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public rw6(TLObject tLObject, qh7 qh7Var, u9a u9aVar) {
        this.a = (byte) 22;
        this.d = tLObject;
        this.c = qh7Var;
        this.b = u9aVar;
    }

    private final void a() {
        AudioTrack audioTrack = (AudioTrack) this.c;
        Handler handler = (Handler) this.b;
        sc6 sc6Var = (sc6) this.d;
        try {
            audioTrack.flush();
            audioTrack.release();
            if (handler.getLooper().getThread().isAlive()) {
                handler.post(new k00(sc6Var, (byte) 5));
            }
            synchronized (n50.s) {
                int i = n50.u - 1;
                n50.u = i;
                if (i == 0) {
                    ScheduledExecutorService scheduledExecutorService = n50.t;
                    scheduledExecutorService.getClass();
                    scheduledExecutorService.shutdown();
                    n50.t = null;
                }
            }
        } catch (Throwable th) {
            if (handler.getLooper().getThread().isAlive()) {
                handler.post(new k00(sc6Var, (byte) 5));
            }
            synchronized (n50.s) {
                int i2 = n50.u - 1;
                n50.u = i2;
                if (i2 == 0) {
                    ScheduledExecutorService scheduledExecutorService2 = n50.t;
                    scheduledExecutorService2.getClass();
                    scheduledExecutorService2.shutdown();
                    n50.t = null;
                }
                throw th;
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rw6.run():void");
    }

    public rw6(Object obj, TLObject tLObject, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }

    public rw6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public rw6(TLRPC.TL_error tL_error, mkc mkcVar, mkc mkcVar2) {
        this.a = (byte) 20;
        this.b = tL_error;
        this.c = mkcVar;
        this.d = mkcVar2;
    }
}
