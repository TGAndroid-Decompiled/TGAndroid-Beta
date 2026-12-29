package defpackage;

import android.os.CancellationSignal;
public final class c43 implements xw4 {
    public final byte a;
    public final Object b;

    public c43(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        a8f a8fVar = a8f.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Throwable th = (Throwable) obj;
                ((CancellationSignal) obj2).cancel();
                return a8fVar;
            default:
                Throwable th2 = (Throwable) obj;
                ((mc1) obj2).resumeWith(a8fVar);
                return a8fVar;
        }
    }
}
