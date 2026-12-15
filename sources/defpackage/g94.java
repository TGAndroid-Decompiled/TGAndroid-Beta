package defpackage;

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
public final class g94 implements pe6, bz4, ew2, NativeLifecycleLock.NativePointerCallable, nw4 {
    public final byte a;
    public final boolean b;

    public g94(byte b, boolean z) {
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
        fp8 fp8Var = (fp8) obj;
        switch (b) {
            case 3:
                fp8Var.V(z);
                return;
            case 4:
                fp8Var.o0(z);
                return;
            default:
                fp8Var.v(z);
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
        so8 so8Var = (so8) obj;
        switch (b) {
            case 0:
                so8Var.v(z);
                return;
            default:
                so8Var.j(z);
                return;
        }
    }

    @Override
    public final Object n(Object obj) {
        Void r1 = (Void) obj;
        Bundle j = zu2.j("afterSignup", this.b);
        wp6 wp6Var = new wp6();
        wp6Var.u0(j);
        return wp6Var;
    }
}
