package defpackage;

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
public final class mc4 implements yj6, h35, kx2, NativeLifecycleLock.NativePointerCallable, u05 {
    public final byte a;
    public final boolean b;

    public mc4(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override
    public final w41 a(d51 d51Var) {
        return d51Var.k(this.b);
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        cw8 cw8Var = (cw8) obj;
        switch (b) {
            case 3:
                cw8Var.V(z);
                return;
            case 4:
                cw8Var.o0(z);
                return;
            default:
                cw8Var.v(z);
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
        pv8 pv8Var = (pv8) obj;
        switch (b) {
            case 0:
                pv8Var.w(z);
                return;
            default:
                pv8Var.j(z);
                return;
        }
    }

    @Override
    public final Object m(Object obj) {
        Void r1 = (Void) obj;
        Bundle m = xv2.m("afterSignup", this.b);
        iv6 iv6Var = new iv6();
        iv6Var.B0(m);
        return iv6Var;
    }
}
