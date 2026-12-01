package defpackage;

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
public final class r74 implements fb6, cx4, ru2, NativeLifecycleLock.NativePointerCallable, qu4 {
    public final byte a;
    public final boolean b;

    public r74(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override
    public final h31 a(p31 p31Var) {
        return p31Var.k(this.b);
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        cl8 cl8Var = (cl8) obj;
        switch (b) {
            case 3:
                cl8Var.V(z);
                return;
            case 4:
                cl8Var.o0(z);
                return;
            default:
                cl8Var.v(z);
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
    public final Object i(Object obj) {
        Void r1 = (Void) obj;
        Bundle l = et2.l("afterSignup", this.b);
        mm6 mm6Var = new mm6();
        mm6Var.s0(l);
        return mm6Var;
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        pk8 pk8Var = (pk8) obj;
        switch (b) {
            case 0:
                pk8Var.v(z);
                return;
            default:
                pk8Var.i(z);
                return;
        }
    }
}
