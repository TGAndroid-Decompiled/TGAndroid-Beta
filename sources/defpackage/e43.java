package defpackage;

import android.os.CancellationSignal;
public final class e43 implements nu4 {
    public final byte a;
    public final Object b;

    public e43(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Throwable th = (Throwable) obj;
                ((CancellationSignal) obj2).cancel();
                return gfcVar;
            default:
                Throwable th2 = (Throwable) obj;
                ((wb1) obj2).resumeWith(gfcVar);
                return gfcVar;
        }
    }
}
