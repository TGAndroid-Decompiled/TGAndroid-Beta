package defpackage;

import android.os.CancellationSignal;
public final class d63 implements xz4 {
    public final byte a;
    public final Object b;

    public d63(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        fsc fscVar = fsc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Throwable th = (Throwable) obj;
                ((CancellationSignal) obj2).cancel();
                return fscVar;
            default:
                Throwable th2 = (Throwable) obj;
                ((ad1) obj2).resumeWith(fscVar);
                return fscVar;
        }
    }
}
