package defpackage;

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.concurrent.locks.ReentrantLock;
public final class rgd extends xh9 {
    public final byte a;
    public final Object b;

    public rgd(Object obj, Looper looper, byte b) {
        super(looper, (byte) 1);
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void handleMessage(Message message) {
        switch (this.a) {
            case 0:
                tgd tgdVar = (tgd) this.b;
                int i = message.what;
                if (i != 1) {
                    if (i != 2) {
                        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                        sb.append("Unknown message id: ");
                        sb.append(i);
                        Log.w("GoogleApiClientImpl", sb.toString());
                        return;
                    }
                    tgdVar.j();
                    return;
                }
                ReentrantLock reentrantLock = tgdVar.b;
                reentrantLock.lock();
                try {
                    if (tgdVar.h()) {
                        tgdVar.l();
                    }
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            default:
                int i2 = message.what;
                if (i2 != 1) {
                    if (i2 != 2) {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + 20);
                        sb2.append("Unknown message id: ");
                        sb2.append(i2);
                        Log.w("GACStateManager", sb2.toString());
                        return;
                    }
                    throw ((RuntimeException) message.obj);
                }
                xgd xgdVar = (xgd) message.obj;
                ygd ygdVar = (ygd) this.b;
                xgdVar.getClass();
                ygdVar.a.lock();
                try {
                    if (ygdVar.m == xgdVar.a) {
                        xgdVar.a();
                    }
                    return;
                } finally {
                    ygdVar.a.unlock();
                }
        }
    }
}
