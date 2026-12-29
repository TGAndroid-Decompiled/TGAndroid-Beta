package defpackage;

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.concurrent.locks.ReentrantLock;
public final class o7g extends yi9 {
    public final byte a;
    public final Object b;

    public o7g(Object obj, Looper looper, byte b) {
        super(looper, (byte) 1);
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void handleMessage(Message message) {
        switch (this.a) {
            case 0:
                q7g q7gVar = (q7g) this.b;
                int i = message.what;
                if (i != 1) {
                    if (i != 2) {
                        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                        sb.append("Unknown message id: ");
                        sb.append(i);
                        Log.w("GoogleApiClientImpl", sb.toString());
                        return;
                    }
                    q7gVar.g();
                    return;
                }
                ReentrantLock reentrantLock = q7gVar.b;
                reentrantLock.lock();
                try {
                    if (q7gVar.e()) {
                        q7gVar.j();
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
                u7g u7gVar = (u7g) message.obj;
                v7g v7gVar = (v7g) this.b;
                u7gVar.getClass();
                v7gVar.a.lock();
                try {
                    if (v7gVar.m == u7gVar.a) {
                        u7gVar.a();
                    }
                    return;
                } finally {
                    v7gVar.a.unlock();
                }
        }
    }
}
