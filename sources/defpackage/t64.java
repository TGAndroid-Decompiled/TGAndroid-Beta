package defpackage;

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
public final class t64 implements e96, kv4, xt2, NativeLifecycleLock.NativePointerCallable, ot4 {
    public final byte a;
    public final boolean b;

    public t64(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override
    public final w21 a(e31 e31Var) {
        return e31Var.k(this.b);
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        qi8 qi8Var = (qi8) obj;
        switch (b) {
            case 3:
                qi8Var.V(z);
                return;
            case 4:
                qi8Var.o0(z);
                return;
            default:
                qi8Var.v(z);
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
        di8 di8Var = (di8) obj;
        switch (b) {
            case 0:
                di8Var.v(z);
                return;
            default:
                di8Var.h(z);
                return;
        }
    }

    @Override
    public final Object j(Object obj) {
        Void r1 = (Void) obj;
        Bundle l = ks2.l("afterSignup", this.b);
        kk6 kk6Var = new kk6();
        kk6Var.r0(l);
        return kk6Var;
    }
}
