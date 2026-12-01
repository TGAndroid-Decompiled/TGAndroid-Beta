package defpackage;

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
public final class q74 implements fb6, bx4, ru2, NativeLifecycleLock.NativePointerCallable, pu4 {
    public final byte a;
    public final boolean b;

    public q74(byte b, boolean z) {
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
        al8 al8Var = (al8) obj;
        switch (b) {
            case 3:
                al8Var.V(z);
                return;
            case 4:
                al8Var.o0(z);
                return;
            default:
                al8Var.v(z);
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
        lm6 lm6Var = new lm6();
        lm6Var.s0(l);
        return lm6Var;
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        nk8 nk8Var = (nk8) obj;
        switch (b) {
            case 0:
                nk8Var.v(z);
                return;
            default:
                nk8Var.i(z);
                return;
        }
    }
}
