package defpackage;

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.concurrent.locks.ReentrantLock;
public final class k9d extends tb9 {
    public final byte a;
    public final Object b;

    public k9d(Object obj, Looper looper, byte b) {
        super(looper, (byte) 1);
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void handleMessage(Message message) {
        switch (this.a) {
            case 0:
                m9d m9dVar = (m9d) this.b;
                int i = message.what;
                if (i != 1) {
                    if (i != 2) {
                        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                        sb.append("Unknown message id: ");
                        sb.append(i);
                        Log.w("GoogleApiClientImpl", sb.toString());
                        return;
                    }
                    m9dVar.g();
                    return;
                }
                ReentrantLock reentrantLock = m9dVar.b;
                reentrantLock.lock();
                try {
                    if (m9dVar.e()) {
                        m9dVar.i();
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
                q9d q9dVar = (q9d) message.obj;
                r9d r9dVar = (r9d) this.b;
                q9dVar.getClass();
                r9dVar.a.lock();
                try {
                    if (r9dVar.m == q9dVar.a) {
                        q9dVar.a();
                    }
                    return;
                } finally {
                    r9dVar.a.unlock();
                }
        }
    }
}
