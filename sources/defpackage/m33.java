package defpackage;

import android.os.CancellationSignal;
public final class m33 implements ws4 {
    public final byte a;
    public final Object b;

    public m33(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        icc iccVar = icc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Throwable th = (Throwable) obj;
                ((CancellationSignal) obj2).cancel();
                return iccVar;
            default:
                Throwable th2 = (Throwable) obj;
                ((xb1) obj2).resumeWith(iccVar);
                return iccVar;
        }
    }
}
