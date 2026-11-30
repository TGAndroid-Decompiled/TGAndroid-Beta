package defpackage;

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
public final class v64 implements ha6, fw4, xt2, NativeLifecycleLock.NativePointerCallable, tt4 {
    public final byte a;
    public final boolean b;

    public v64(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        yj8 yj8Var = (yj8) obj;
        switch (b) {
            case 3:
                yj8Var.V(z);
                return;
            case 4:
                yj8Var.o0(z);
                return;
            default:
                yj8Var.v(z);
                return;
        }
    }

    @Override
    public final w21 b(e31 e31Var) {
        return e31Var.k(this.b);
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
        lj8 lj8Var = (lj8) obj;
        switch (b) {
            case 0:
                lj8Var.v(z);
                return;
            default:
                lj8Var.h(z);
                return;
        }
    }

    @Override
    public final Object k(Object obj) {
        Void r1 = (Void) obj;
        Bundle l = ls2.l("afterSignup", this.b);
        ol6 ol6Var = new ol6();
        ol6Var.s0(l);
        return ol6Var;
    }
}
