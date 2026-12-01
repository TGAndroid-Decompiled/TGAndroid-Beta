package defpackage;

import android.os.CancellationSignal;
public final class k33 implements st4 {
    public final byte a;
    public final Object b;

    public k33(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        gec gecVar = gec.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Throwable th = (Throwable) obj;
                ((CancellationSignal) obj2).cancel();
                return gecVar;
            default:
                Throwable th2 = (Throwable) obj;
                ((jb1) obj2).resumeWith(gecVar);
                return gecVar;
        }
    }
}
