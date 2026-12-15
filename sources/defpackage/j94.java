package defpackage;

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
public final class j94 implements se6, ez4, ew2, NativeLifecycleLock.NativePointerCallable, qw4 {
    public final byte a;
    public final boolean b;

    public j94(byte b, boolean z) {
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
        jp8 jp8Var = (jp8) obj;
        switch (b) {
            case 3:
                jp8Var.V(z);
                return;
            case 4:
                jp8Var.o0(z);
                return;
            default:
                jp8Var.v(z);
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
        wo8 wo8Var = (wo8) obj;
        switch (b) {
            case 0:
                wo8Var.v(z);
                return;
            default:
                wo8Var.j(z);
                return;
        }
    }

    @Override
    public final Object n(Object obj) {
        Void r1 = (Void) obj;
        Bundle j = zu2.j("afterSignup", this.b);
        zp6 zp6Var = new zp6();
        zp6Var.u0(j);
        return zp6Var;
    }
}
