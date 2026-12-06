package defpackage;

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
public final class p84 implements pc6, ly4, ov2, NativeLifecycleLock.NativePointerCallable, xv4 {
    public final byte a;
    public final boolean b;

    public p84(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override
    public final z31 a(h41 h41Var) {
        return h41Var.k(this.b);
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        in8 in8Var = (in8) obj;
        switch (b) {
            case 3:
                in8Var.V(z);
                return;
            case 4:
                in8Var.o0(z);
                return;
            default:
                in8Var.v(z);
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
        vm8 vm8Var = (vm8) obj;
        switch (b) {
            case 0:
                vm8Var.v(z);
                return;
            default:
                vm8Var.h(z);
                return;
        }
    }

    @Override
    public final Object l(Object obj) {
        Void r1 = (Void) obj;
        Bundle k = gu2.k("afterSignup", this.b);
        wn6 wn6Var = new wn6();
        wn6Var.t0(k);
        return wn6Var;
    }
}
