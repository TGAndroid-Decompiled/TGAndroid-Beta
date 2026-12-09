package defpackage;

import android.os.CancellationSignal;
public final class o43 implements fv4 {
    public final byte a;
    public final Object b;

    public o43(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        whc whcVar = whc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Throwable th = (Throwable) obj;
                ((CancellationSignal) obj2).cancel();
                return whcVar;
            default:
                Throwable th2 = (Throwable) obj;
                ((gc1) obj2).resumeWith(whcVar);
                return whcVar;
        }
    }
}
