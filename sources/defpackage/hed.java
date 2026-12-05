package defpackage;

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.concurrent.locks.ReentrantLock;
public final class hed extends qf9 {
    public final byte a;
    public final Object b;

    public hed(Object obj, Looper looper, byte b) {
        super(looper, (byte) 1);
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void handleMessage(Message message) {
        switch (this.a) {
            case 0:
                jed jedVar = (jed) this.b;
                int i = message.what;
                if (i != 1) {
                    if (i != 2) {
                        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                        sb.append("Unknown message id: ");
                        sb.append(i);
                        Log.w("GoogleApiClientImpl", sb.toString());
                        return;
                    }
                    jedVar.g();
                    return;
                }
                ReentrantLock reentrantLock = jedVar.b;
                reentrantLock.lock();
                try {
                    if (jedVar.e()) {
                        jedVar.i();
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
                ned nedVar = (ned) message.obj;
                oed oedVar = (oed) this.b;
                nedVar.getClass();
                oedVar.a.lock();
                try {
                    if (oedVar.m == nedVar.a) {
                        nedVar.a();
                    }
                    return;
                } finally {
                    oedVar.a.unlock();
                }
        }
    }
}
