package defpackage;

import android.os.CancellationSignal;
public final class d43 implements lu4 {
    public final byte a;
    public final Object b;

    public d43(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        ffc ffcVar = ffc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Throwable th = (Throwable) obj;
                ((CancellationSignal) obj2).cancel();
                return ffcVar;
            default:
                Throwable th2 = (Throwable) obj;
                ((vb1) obj2).resumeWith(ffcVar);
                return ffcVar;
        }
    }
}
