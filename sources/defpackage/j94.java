package defpackage;

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
public final class j94 implements ue6, gz4, ew2, NativeLifecycleLock.NativePointerCallable, sw4 {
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
        lp8 lp8Var = (lp8) obj;
        switch (b) {
            case 3:
                lp8Var.V(z);
                return;
            case 4:
                lp8Var.o0(z);
                return;
            default:
                lp8Var.v(z);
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
        yo8 yo8Var = (yo8) obj;
        switch (b) {
            case 0:
                yo8Var.v(z);
                return;
            default:
                yo8Var.j(z);
                return;
        }
    }

    @Override
    public final Object n(Object obj) {
        Void r1 = (Void) obj;
        Bundle j = zu2.j("afterSignup", this.b);
        bq6 bq6Var = new bq6();
        bq6Var.u0(j);
        return bq6Var;
    }
}
