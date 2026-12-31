package defpackage;

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
public final class v74 implements mb6, qx4, zt2, NativeLifecycleLock.NativePointerCallable, ev4 {
    public final byte a;
    public final boolean b;

    public v74(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override
    public final c41 a(j41 j41Var) {
        return j41Var.k(this.b);
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        yl8 yl8Var = (yl8) obj;
        switch (b) {
            case 3:
                yl8Var.V(z);
                return;
            case 4:
                yl8Var.o0(z);
                return;
            default:
                yl8Var.v(z);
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
        ll8 ll8Var = (ll8) obj;
        switch (b) {
            case 0:
                ll8Var.v(z);
                return;
            default:
                ll8Var.h(z);
                return;
        }
    }

    @Override
    public final Object k(Object obj) {
        Void r1 = (Void) obj;
        Bundle m = os2.m("afterSignup", this.b);
        hn6 hn6Var = new hn6();
        hn6Var.A0(m);
        return hn6Var;
    }
}
