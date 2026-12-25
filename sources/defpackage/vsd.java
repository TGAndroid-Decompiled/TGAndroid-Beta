package defpackage;

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.concurrent.locks.ReentrantLock;
public final class vsd extends rp9 {
    public final byte a;
    public final Object b;

    public vsd(Object obj, Looper looper, byte b) {
        super(looper, (byte) 1);
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void handleMessage(Message message) {
        switch (this.a) {
            case 0:
                xsd xsdVar = (xsd) this.b;
                int i = message.what;
                if (i != 1) {
                    if (i != 2) {
                        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                        sb.append("Unknown message id: ");
                        sb.append(i);
                        Log.w("GoogleApiClientImpl", sb.toString());
                        return;
                    }
                    xsdVar.h();
                    return;
                }
                ReentrantLock reentrantLock = xsdVar.b;
                reentrantLock.lock();
                try {
                    if (xsdVar.e()) {
                        xsdVar.k();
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
                btd btdVar = (btd) message.obj;
                ctd ctdVar = (ctd) this.b;
                btdVar.getClass();
                ctdVar.a.lock();
                try {
                    if (ctdVar.m == btdVar.a) {
                        btdVar.a();
                    }
                    return;
                } finally {
                    ctdVar.a.unlock();
                }
        }
    }
}
