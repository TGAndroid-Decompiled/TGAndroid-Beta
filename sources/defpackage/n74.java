package defpackage;

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
public final class n74 implements z96, fw4, tu2, NativeLifecycleLock.NativePointerCallable, tt4 {
    public final byte a;
    public final boolean b;

    public n74(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override
    public final v31 a(d41 d41Var) {
        return d41Var.k(this.b);
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        zi8 zi8Var = (zi8) obj;
        switch (b) {
            case 3:
                zi8Var.V(z);
                return;
            case 4:
                zi8Var.o0(z);
                return;
            default:
                zi8Var.v(z);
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
        mi8 mi8Var = (mi8) obj;
        switch (b) {
            case 0:
                mi8Var.v(z);
                return;
            default:
                mi8Var.h(z);
                return;
        }
    }

    @Override
    public final Object j(Object obj) {
        Void r1 = (Void) obj;
        Bundle l = ht2.l("afterSignup", this.b);
        fl6 fl6Var = new fl6();
        fl6Var.t0(l);
        return fl6Var;
    }
}
