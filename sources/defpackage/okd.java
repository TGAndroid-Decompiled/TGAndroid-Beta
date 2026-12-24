package defpackage;

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.concurrent.locks.ReentrantLock;
public final class okd extends yj9 {
    public final byte a;
    public final Object b;

    public okd(Object obj, Looper looper, byte b) {
        super(looper, (byte) 1);
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void handleMessage(Message message) {
        switch (this.a) {
            case 0:
                qkd qkdVar = (qkd) this.b;
                int i = message.what;
                if (i != 1) {
                    if (i != 2) {
                        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                        sb.append("Unknown message id: ");
                        sb.append(i);
                        Log.w("GoogleApiClientImpl", sb.toString());
                        return;
                    }
                    qkdVar.h();
                    return;
                }
                ReentrantLock reentrantLock = qkdVar.b;
                reentrantLock.lock();
                try {
                    if (qkdVar.f()) {
                        qkdVar.j();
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
                ukd ukdVar = (ukd) message.obj;
                vkd vkdVar = (vkd) this.b;
                ukdVar.getClass();
                vkdVar.a.lock();
                try {
                    if (vkdVar.m == ukdVar.a) {
                        ukdVar.a();
                    }
                    return;
                } finally {
                    vkdVar.a.unlock();
                }
        }
    }
}
