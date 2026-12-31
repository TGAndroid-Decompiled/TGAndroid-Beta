package defpackage;

import android.os.CancellationSignal;
public final class o23 implements hu4 {
    public final byte a;
    public final Object b;

    public o23(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        fgf fgfVar = fgf.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Throwable th = (Throwable) obj;
                ((CancellationSignal) obj2).cancel();
                return fgfVar;
            default:
                Throwable th2 = (Throwable) obj;
                ((xb1) obj2).resumeWith(fgfVar);
                return fgfVar;
        }
    }
}
