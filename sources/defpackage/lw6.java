package defpackage;

import android.media.AudioTrack;
import android.os.Handler;
import java.util.concurrent.ScheduledExecutorService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class lw6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public lw6(TLObject tLObject, kh7 kh7Var, j9a j9aVar) {
        this.a = (byte) 22;
        this.d = tLObject;
        this.c = kh7Var;
        this.b = j9aVar;
    }

    private final void a() {
        AudioTrack audioTrack = (AudioTrack) this.c;
        Handler handler = (Handler) this.b;
        nc6 nc6Var = (nc6) this.d;
        try {
            audioTrack.flush();
            audioTrack.release();
            if (handler.getLooper().getThread().isAlive()) {
                handler.post(new f00(nc6Var, (byte) 5));
            }
            synchronized (i50.s) {
                int i = i50.u - 1;
                i50.u = i;
                if (i == 0) {
                    ScheduledExecutorService scheduledExecutorService = i50.t;
                    scheduledExecutorService.getClass();
                    scheduledExecutorService.shutdown();
                    i50.t = null;
                }
            }
        } catch (Throwable th) {
            if (handler.getLooper().getThread().isAlive()) {
                handler.post(new f00(nc6Var, (byte) 5));
            }
            synchronized (i50.s) {
                int i2 = i50.u - 1;
                i50.u = i2;
                if (i2 == 0) {
                    ScheduledExecutorService scheduledExecutorService2 = i50.t;
                    scheduledExecutorService2.getClass();
                    scheduledExecutorService2.shutdown();
                    i50.t = null;
                }
                throw th;
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lw6.run():void");
    }

    public lw6(Object obj, TLObject tLObject, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }

    public lw6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public lw6(TLRPC.TL_error tL_error, fkc fkcVar, fkc fkcVar2) {
        this.a = (byte) 20;
        this.b = tL_error;
        this.c = fkcVar;
        this.d = fkcVar2;
    }
}
