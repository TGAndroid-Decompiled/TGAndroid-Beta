package defpackage;

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
public final class g94 implements gf6, kz4, cw2, NativeLifecycleLock.NativePointerCallable, xw4 {
    public final byte a;
    public final boolean b;

    public g94(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override
    public final b41 a(j41 j41Var) {
        return j41Var.k(this.b);
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        br8 br8Var = (br8) obj;
        switch (b) {
            case 3:
                br8Var.V(z);
                return;
            case 4:
                br8Var.o0(z);
                return;
            default:
                br8Var.v(z);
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
        oq8 oq8Var = (oq8) obj;
        switch (b) {
            case 0:
                oq8Var.v(z);
                return;
            default:
                oq8Var.h(z);
                return;
        }
    }

    @Override
    public final Object k(Object obj) {
        Void r1 = (Void) obj;
        Bundle j = xu2.j("afterSignup", this.b);
        qq6 qq6Var = new qq6();
        qq6Var.u0(j);
        return qq6Var;
    }
}
