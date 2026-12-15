package defpackage;

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
public final class i94 implements re6, dz4, ew2, NativeLifecycleLock.NativePointerCallable, pw4 {
    public final byte a;
    public final boolean b;

    public i94(byte b, boolean z) {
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
        ip8 ip8Var = (ip8) obj;
        switch (b) {
            case 3:
                ip8Var.V(z);
                return;
            case 4:
                ip8Var.o0(z);
                return;
            default:
                ip8Var.v(z);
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
        vo8 vo8Var = (vo8) obj;
        switch (b) {
            case 0:
                vo8Var.v(z);
                return;
            default:
                vo8Var.j(z);
                return;
        }
    }

    @Override
    public final Object n(Object obj) {
        Void r1 = (Void) obj;
        Bundle j = zu2.j("afterSignup", this.b);
        yp6 yp6Var = new yp6();
        yp6Var.u0(j);
        return yp6Var;
    }
}
