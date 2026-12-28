package defpackage;

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
public final class v94 implements we6, f05, nv2, NativeLifecycleLock.NativePointerCallable, tx4 {
    public final byte a;
    public final boolean b;

    public v94(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override
    public final n41 a(u41 u41Var) {
        return u41Var.k(this.b);
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        ap8 ap8Var = (ap8) obj;
        switch (b) {
            case 3:
                ap8Var.V(z);
                return;
            case 4:
                ap8Var.o0(z);
                return;
            default:
                ap8Var.v(z);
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
        no8 no8Var = (no8) obj;
        switch (b) {
            case 0:
                no8Var.v(z);
                return;
            default:
                no8Var.h(z);
                return;
        }
    }

    @Override
    public final Object k(Object obj) {
        Void r1 = (Void) obj;
        Bundle m = du2.m("afterSignup", this.b);
        dq6 dq6Var = new dq6();
        dq6Var.B0(m);
        return dq6Var;
    }
}
