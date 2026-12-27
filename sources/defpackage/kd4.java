package defpackage;

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
public final class kd4 implements bl6, g45, fy2, NativeLifecycleLock.NativePointerCallable, t15 {
    public final byte a;
    public final boolean b;

    public kd4(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override
    public final q51 a(x51 x51Var) {
        return x51Var.k(this.b);
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        kx8 kx8Var = (kx8) obj;
        switch (b) {
            case 3:
                kx8Var.V(z);
                return;
            case 4:
                kx8Var.o0(z);
                return;
            default:
                kx8Var.v(z);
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
        xw8 xw8Var = (xw8) obj;
        switch (b) {
            case 0:
                xw8Var.w(z);
                return;
            default:
                xw8Var.k(z);
                return;
        }
    }

    @Override
    public final Object k(Object obj) {
        Void r1 = (Void) obj;
        Bundle m = sw2.m("afterSignup", this.b);
        lw6 lw6Var = new lw6();
        lw6Var.B0(m);
        return lw6Var;
    }
}
