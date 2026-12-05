package defpackage;

import android.os.CancellationSignal;
public final class d43 implements vu4 {
    public final byte a;
    public final Object b;

    public d43(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        vgc vgcVar = vgc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Throwable th = (Throwable) obj;
                ((CancellationSignal) obj2).cancel();
                return vgcVar;
            default:
                Throwable th2 = (Throwable) obj;
                ((wb1) obj2).resumeWith(vgcVar);
                return vgcVar;
        }
    }
}
