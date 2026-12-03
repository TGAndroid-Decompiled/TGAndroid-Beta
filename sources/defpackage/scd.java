package defpackage;

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.concurrent.locks.ReentrantLock;
public final class scd extends ke9 {
    public final byte a;
    public final Object b;

    public scd(Object obj, Looper looper, byte b) {
        super(looper, (byte) 1);
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void handleMessage(Message message) {
        switch (this.a) {
            case 0:
                ucd ucdVar = (ucd) this.b;
                int i = message.what;
                if (i != 1) {
                    if (i != 2) {
                        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                        sb.append("Unknown message id: ");
                        sb.append(i);
                        Log.w("GoogleApiClientImpl", sb.toString());
                        return;
                    }
                    ucdVar.h();
                    return;
                }
                ReentrantLock reentrantLock = ucdVar.b;
                reentrantLock.lock();
                try {
                    if (ucdVar.e()) {
                        ucdVar.j();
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
                ycd ycdVar = (ycd) message.obj;
                zcd zcdVar = (zcd) this.b;
                ycdVar.getClass();
                zcdVar.a.lock();
                try {
                    if (zcdVar.m == ycdVar.a) {
                        ycdVar.a();
                    }
                    return;
                } finally {
                    zcdVar.a.unlock();
                }
        }
    }
}
