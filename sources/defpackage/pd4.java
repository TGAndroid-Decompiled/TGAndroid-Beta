package defpackage;

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
public final class pd4 implements fl6, j45, ly2, NativeLifecycleLock.NativePointerCallable, x15 {
    public final byte a;
    public final boolean b;

    public pd4(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override
    public final u51 a(b61 b61Var) {
        return b61Var.k(this.b);
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        pw8 pw8Var = (pw8) obj;
        switch (b) {
            case 3:
                pw8Var.V(z);
                return;
            case 4:
                pw8Var.o0(z);
                return;
            default:
                pw8Var.v(z);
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
        cw8 cw8Var = (cw8) obj;
        switch (b) {
            case 0:
                cw8Var.w(z);
                return;
            default:
                cw8Var.j(z);
                return;
        }
    }

    @Override
    public final Object l(Object obj) {
        Void r1 = (Void) obj;
        Bundle m = yw2.m("afterSignup", this.b);
        pw6 pw6Var = new pw6();
        pw6Var.B0(m);
        return pw6Var;
    }
}
