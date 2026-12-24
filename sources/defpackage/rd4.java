package defpackage;

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
public final class rd4 implements hl6, l45, ny2, NativeLifecycleLock.NativePointerCallable, z15 {
    public final byte a;
    public final boolean b;

    public rd4(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override
    public final w51 a(d61 d61Var) {
        return d61Var.k(this.b);
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        px8 px8Var = (px8) obj;
        switch (b) {
            case 3:
                px8Var.V(z);
                return;
            case 4:
                px8Var.o0(z);
                return;
            default:
                px8Var.v(z);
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
        cx8 cx8Var = (cx8) obj;
        switch (b) {
            case 0:
                cx8Var.w(z);
                return;
            default:
                cx8Var.j(z);
                return;
        }
    }

    @Override
    public final Object l(Object obj) {
        Void r1 = (Void) obj;
        Bundle m = ax2.m("afterSignup", this.b);
        sw6 sw6Var = new sw6();
        sw6Var.B0(m);
        return sw6Var;
    }
}
