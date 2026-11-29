package defpackage;

import android.media.AudioTrack;
import android.os.Handler;
import java.util.concurrent.ScheduledExecutorService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class bu6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public bu6(TLObject tLObject, ye7 ye7Var, j5a j5aVar) {
        this.a = (byte) 22;
        this.d = tLObject;
        this.c = ye7Var;
        this.b = j5aVar;
    }

    private final void a() {
        AudioTrack audioTrack = (AudioTrack) this.c;
        Handler handler = (Handler) this.b;
        ca6 ca6Var = (ca6) this.d;
        try {
            audioTrack.flush();
            audioTrack.release();
            if (handler.getLooper().getThread().isAlive()) {
                handler.post(new f00(ca6Var, (byte) 5));
            }
            synchronized (k50.s) {
                int i = k50.u - 1;
                k50.u = i;
                if (i == 0) {
                    ScheduledExecutorService scheduledExecutorService = k50.t;
                    scheduledExecutorService.getClass();
                    scheduledExecutorService.shutdown();
                    k50.t = null;
                }
            }
        } catch (Throwable th) {
            if (handler.getLooper().getThread().isAlive()) {
                handler.post(new f00(ca6Var, (byte) 5));
            }
            synchronized (k50.s) {
                int i2 = k50.u - 1;
                k50.u = i2;
                if (i2 == 0) {
                    ScheduledExecutorService scheduledExecutorService2 = k50.t;
                    scheduledExecutorService2.getClass();
                    scheduledExecutorService2.shutdown();
                    k50.t = null;
                }
                throw th;
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bu6.run():void");
    }

    public bu6(Object obj, TLObject tLObject, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }

    public bu6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public bu6(TLRPC.TL_error tL_error, rfc rfcVar, rfc rfcVar2) {
        this.a = (byte) 20;
        this.b = tL_error;
        this.c = rfcVar;
        this.d = rfcVar2;
    }
}
