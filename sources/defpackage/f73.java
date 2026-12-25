package defpackage;

import android.os.CancellationSignal;
public final class f73 implements a15 {
    public final byte a;
    public final Object b;

    public f73(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        etc etcVar = etc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Throwable th = (Throwable) obj;
                ((CancellationSignal) obj2).cancel();
                return etcVar;
            default:
                Throwable th2 = (Throwable) obj;
                ((xd1) obj2).resumeWith(etcVar);
                return etcVar;
        }
    }
}
