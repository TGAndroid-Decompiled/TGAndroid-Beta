package defpackage;

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
public final class t84 implements ud6, py4, uv2, NativeLifecycleLock.NativePointerCallable, cw4 {
    public final byte a;
    public final boolean b;

    public t84(byte b, boolean z) {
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
        po8 po8Var = (po8) obj;
        switch (b) {
            case 3:
                po8Var.V(z);
                return;
            case 4:
                po8Var.o0(z);
                return;
            default:
                po8Var.v(z);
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
    public final Object h(Object obj) {
        Void r1 = (Void) obj;
        Bundle k = lu2.k("afterSignup", this.b);
        cp6 cp6Var = new cp6();
        cp6Var.t0(k);
        return cp6Var;
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        co8 co8Var = (co8) obj;
        switch (b) {
            case 0:
                co8Var.v(z);
                return;
            default:
                co8Var.h(z);
                return;
        }
    }
}
