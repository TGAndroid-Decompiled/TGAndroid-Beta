package defpackage;

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.concurrent.locks.ReentrantLock;
public final class u3g extends gh9 {
    public final byte a;
    public final Object b;

    public u3g(Object obj, Looper looper, byte b) {
        super(looper, (byte) 1);
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void handleMessage(Message message) {
        switch (this.a) {
            case 0:
                w3g w3gVar = (w3g) this.b;
                int i = message.what;
                if (i != 1) {
                    if (i != 2) {
                        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                        sb.append("Unknown message id: ");
                        sb.append(i);
                        Log.w("GoogleApiClientImpl", sb.toString());
                        return;
                    }
                    w3gVar.g();
                    return;
                }
                ReentrantLock reentrantLock = w3gVar.b;
                reentrantLock.lock();
                try {
                    if (w3gVar.e()) {
                        w3gVar.j();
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
                a4g a4gVar = (a4g) message.obj;
                b4g b4gVar = (b4g) this.b;
                a4gVar.getClass();
                b4gVar.a.lock();
                try {
                    if (b4gVar.m == a4gVar.a) {
                        a4gVar.a();
                    }
                    return;
                } finally {
                    b4gVar.a.unlock();
                }
        }
    }
}
