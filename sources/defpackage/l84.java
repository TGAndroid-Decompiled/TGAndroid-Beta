package defpackage;

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
public final class l84 implements yb6, vx4, kv2, NativeLifecycleLock.NativePointerCallable, iv4 {
    public final byte a;
    public final boolean b;

    public l84(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override
    public final t31 a(b41 b41Var) {
        return b41Var.k(this.b);
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        tl8 tl8Var = (tl8) obj;
        switch (b) {
            case 3:
                tl8Var.V(z);
                return;
            case 4:
                tl8Var.o0(z);
                return;
            default:
                tl8Var.v(z);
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
        gl8 gl8Var = (gl8) obj;
        switch (b) {
            case 0:
                gl8Var.v(z);
                return;
            default:
                gl8Var.i(z);
                return;
        }
    }

    @Override
    public final Object j(Object obj) {
        Void r1 = (Void) obj;
        Bundle l = wt2.l("afterSignup", this.b);
        en6 en6Var = new en6();
        en6Var.t0(l);
        return en6Var;
    }
}
