package defpackage;

import android.os.CancellationSignal;
public final class m43 implements dv4 {
    public final byte a;
    public final Object b;

    public m43(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        mhc mhcVar = mhc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Throwable th = (Throwable) obj;
                ((CancellationSignal) obj2).cancel();
                return mhcVar;
            default:
                Throwable th2 = (Throwable) obj;
                ((gc1) obj2).resumeWith(mhcVar);
                return mhcVar;
        }
    }
}
