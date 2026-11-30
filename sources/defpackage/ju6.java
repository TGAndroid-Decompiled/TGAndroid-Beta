package defpackage;

import android.media.AudioTrack;
import android.os.Handler;
import java.util.concurrent.ScheduledExecutorService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ju6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ju6(TLObject tLObject, ef7 ef7Var, j6a j6aVar) {
        this.a = (byte) 22;
        this.d = tLObject;
        this.c = ef7Var;
        this.b = j6aVar;
    }

    private final void a() {
        AudioTrack audioTrack = (AudioTrack) this.c;
        Handler handler = (Handler) this.b;
        ka6 ka6Var = (ka6) this.d;
        try {
            audioTrack.flush();
            audioTrack.release();
            if (handler.getLooper().getThread().isAlive()) {
                handler.post(new oz(ka6Var, (byte) 3));
            }
            synchronized (k40.s) {
                int i = k40.u - 1;
                k40.u = i;
                if (i == 0) {
                    ScheduledExecutorService scheduledExecutorService = k40.t;
                    scheduledExecutorService.getClass();
                    scheduledExecutorService.shutdown();
                    k40.t = null;
                }
            }
        } catch (Throwable th) {
            if (handler.getLooper().getThread().isAlive()) {
                handler.post(new oz(ka6Var, (byte) 3));
            }
            synchronized (k40.s) {
                int i2 = k40.u - 1;
                k40.u = i2;
                if (i2 == 0) {
                    ScheduledExecutorService scheduledExecutorService2 = k40.t;
                    scheduledExecutorService2.getClass();
                    scheduledExecutorService2.shutdown();
                    k40.t = null;
                }
                throw th;
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ju6.run():void");
    }

    public ju6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public ju6(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }

    public ju6(TLRPC.TL_error tL_error, ngc ngcVar, ngc ngcVar2) {
        this.a = (byte) 20;
        this.b = tL_error;
        this.c = ngcVar;
        this.d = ngcVar2;
    }
}
