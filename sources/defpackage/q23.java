package defpackage;

import android.os.CancellationSignal;
public final class q23 implements ws4 {
    public final byte a;
    public final Object b;

    public q23(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        edc edcVar = edc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Throwable th = (Throwable) obj;
                ((CancellationSignal) obj2).cancel();
                return edcVar;
            default:
                Throwable th2 = (Throwable) obj;
                ((xa1) obj2).resumeWith(edcVar);
                return edcVar;
        }
    }
}
