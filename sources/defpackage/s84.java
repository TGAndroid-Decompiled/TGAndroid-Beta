package defpackage;

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
public final class s84 implements td6, ny4, sv2, NativeLifecycleLock.NativePointerCallable, aw4 {
    public final byte a;
    public final boolean b;

    public s84(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override
    public final e41 a(m41 m41Var) {
        return m41Var.k(this.b);
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        fo8 fo8Var = (fo8) obj;
        switch (b) {
            case 3:
                fo8Var.V(z);
                return;
            case 4:
                fo8Var.o0(z);
                return;
            default:
                fo8Var.v(z);
                return;
        }
    }

    @Override
    public final Object call(long j) {
        Boolean lambda$setEnabled$3;
        lambda$setEnabled$3 = MediaStreamTrack.lambda$setEnabled$3(this.b, j);
        return lambda$setEnabled$3;
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        sn8 sn8Var = (sn8) obj;
        switch (b) {
            case 0:
                sn8Var.v(z);
                return;
            default:
                sn8Var.h(z);
                return;
        }
    }

    @Override
    public final Object j(Object obj) {
        Void r1 = (Void) obj;
        Bundle k = ku2.k("afterSignup", this.b);
        bp6 bp6Var = new bp6();
        bp6Var.u0(k);
        return bp6Var;
    }
}
