package defpackage;

import android.os.CancellationSignal;
public final class h73 implements c15 {
    public final byte a;
    public final Object b;

    public h73(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        nuc nucVar = nuc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Throwable th = (Throwable) obj;
                ((CancellationSignal) obj2).cancel();
                return nucVar;
            default:
                Throwable th2 = (Throwable) obj;
                ((zd1) obj2).resumeWith(nucVar);
                return nucVar;
        }
    }
}
