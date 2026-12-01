package defpackage;

import android.media.AudioTrack;
import android.os.Handler;
import java.util.concurrent.ScheduledExecutorService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gv6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public gv6(TLObject tLObject, fg7 fg7Var, n7a n7aVar) {
        this.a = (byte) 22;
        this.d = tLObject;
        this.c = fg7Var;
        this.b = n7aVar;
    }

    private final void a() {
        AudioTrack audioTrack = (AudioTrack) this.c;
        Handler handler = (Handler) this.b;
        ib6 ib6Var = (ib6) this.d;
        try {
            audioTrack.flush();
            audioTrack.release();
            if (handler.getLooper().getThread().isAlive()) {
                handler.post(new rz(ib6Var, (byte) 5));
            }
            synchronized (u40.s) {
                int i = u40.u - 1;
                u40.u = i;
                if (i == 0) {
                    ScheduledExecutorService scheduledExecutorService = u40.t;
                    scheduledExecutorService.getClass();
                    scheduledExecutorService.shutdown();
                    u40.t = null;
                }
            }
        } catch (Throwable th) {
            if (handler.getLooper().getThread().isAlive()) {
                handler.post(new rz(ib6Var, (byte) 5));
            }
            synchronized (u40.s) {
                int i2 = u40.u - 1;
                u40.u = i2;
                if (i2 == 0) {
                    ScheduledExecutorService scheduledExecutorService2 = u40.t;
                    scheduledExecutorService2.getClass();
                    scheduledExecutorService2.shutdown();
                    u40.t = null;
                }
                throw th;
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gv6.run():void");
    }

    public gv6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public gv6(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }

    public gv6(TLRPC.TL_error tL_error, vhc vhcVar, vhc vhcVar2) {
        this.a = (byte) 20;
        this.b = tL_error;
        this.c = vhcVar;
        this.d = vhcVar2;
    }
}
