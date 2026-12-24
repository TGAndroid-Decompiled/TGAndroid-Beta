package defpackage;

import android.os.CancellationSignal;
public final class v43 implements aw4 {
    public final byte a;
    public final Object b;

    public v43(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        emc emcVar = emc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Throwable th = (Throwable) obj;
                ((CancellationSignal) obj2).cancel();
                return emcVar;
            default:
                Throwable th2 = (Throwable) obj;
                ((gc1) obj2).resumeWith(emcVar);
                return emcVar;
        }
    }
}
