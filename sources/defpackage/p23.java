package defpackage;

import android.os.CancellationSignal;
public final class p23 implements rs4 {
    public final byte a;
    public final Object b;

    public p23(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        xbc xbcVar = xbc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Throwable th = (Throwable) obj;
                ((CancellationSignal) obj2).cancel();
                return xbcVar;
            default:
                Throwable th2 = (Throwable) obj;
                ((xa1) obj2).resumeWith(xbcVar);
                return xbcVar;
        }
    }
}
