package defpackage;

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
public final class l84 implements kc6, fy4, kv2, NativeLifecycleLock.NativePointerCallable, sv4 {
    public final byte a;
    public final boolean b;

    public l84(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override
    public final u31 a(c41 c41Var) {
        return c41Var.k(this.b);
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        bn8 bn8Var = (bn8) obj;
        switch (b) {
            case 3:
                bn8Var.V(z);
                return;
            case 4:
                bn8Var.o0(z);
                return;
            default:
                bn8Var.v(z);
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
        om8 om8Var = (om8) obj;
        switch (b) {
            case 0:
                om8Var.v(z);
                return;
            default:
                om8Var.i(z);
                return;
        }
    }

    @Override
    public final Object m(Object obj) {
        Void r1 = (Void) obj;
        Bundle l = zt2.l("afterSignup", this.b);
        qn6 qn6Var = new qn6();
        qn6Var.t0(l);
        return qn6Var;
    }
}
