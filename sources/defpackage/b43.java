package defpackage;

import android.os.CancellationSignal;
public final class b43 implements ww4 {
    public final byte a;
    public final Object b;

    public b43(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        j4f j4fVar = j4f.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Throwable th = (Throwable) obj;
                ((CancellationSignal) obj2).cancel();
                return j4fVar;
            default:
                Throwable th2 = (Throwable) obj;
                ((lc1) obj2).resumeWith(j4fVar);
                return j4fVar;
        }
    }
}
