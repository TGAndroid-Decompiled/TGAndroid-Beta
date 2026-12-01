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
        el8 el8Var = (el8) obj;
        switch (b) {
            case 3:
                el8Var.V(z);
                return;
            case 4:
                el8Var.o0(z);
                return;
            default:
                el8Var.v(z);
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
        rk8 rk8Var = (rk8) obj;
        switch (b) {
            case 0:
                rk8Var.v(z);
                return;
            default:
                rk8Var.i(z);
                return;
        }
    }

    @Override
    public final Object j(Object obj) {
        Void r1 = (Void) obj;
        Bundle l = et2.l("afterSignup", this.b);
        lm6 lm6Var = new lm6();
        lm6Var.t0(l);
        return lm6Var;
    }
}
