package defpackage;

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
public final class m84 implements ac6, xx4, lv2, NativeLifecycleLock.NativePointerCallable, kv4 {
    public final byte a;
    public final boolean b;

    public m84(byte b, boolean z) {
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
        ul8 ul8Var = (ul8) obj;
        switch (b) {
            case 3:
                ul8Var.V(z);
                return;
            case 4:
                ul8Var.o0(z);
                return;
            default:
                ul8Var.v(z);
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
        hl8 hl8Var = (hl8) obj;
        switch (b) {
            case 0:
                hl8Var.v(z);
                return;
            default:
                hl8Var.i(z);
                return;
        }
    }

    @Override
    public final Object j(Object obj) {
        Void r1 = (Void) obj;
        Bundle k = zt2.k("afterSignup", this.b);
        gn6 gn6Var = new gn6();
        gn6Var.t0(k);
        return gn6Var;
    }
}
