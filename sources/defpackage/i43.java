package defpackage;

import android.os.CancellationSignal;
public final class i43 implements av4 {
    public final byte a;
    public final Object b;

    public i43(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        chc chcVar = chc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Throwable th = (Throwable) obj;
                ((CancellationSignal) obj2).cancel();
                return chcVar;
            default:
                Throwable th2 = (Throwable) obj;
                ((bc1) obj2).resumeWith(chcVar);
                return chcVar;
        }
    }
}
