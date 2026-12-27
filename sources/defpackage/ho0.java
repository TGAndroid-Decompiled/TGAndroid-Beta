package defpackage;

import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;
public final class ho0 implements io0, bl6, za7, fy2, NativeLifecycleLock.NativePointerCallable {
    public final byte a;
    public final int b;
    public final int c;

    public ho0(int i, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void accept(Object obj) {
        switch (this.a) {
            case 4:
                ((kx8) obj).J(this.b, this.c);
                return;
            default:
                ((kx8) obj).s0(this.b, this.c);
                return;
        }
    }

    @Override
    public final Object call(long j) {
        Boolean lambda$startAecDump$10;
        lambda$startAecDump$10 = PeerConnectionFactory.lambda$startAecDump$10(this.b, this.c, j);
        return lambda$startAecDump$10;
    }

    @Override
    public final void d(y97 y97Var, int i) {
        y97Var.c(i, this.b, this.c);
    }

    @Override
    public final int f(krd krdVar, boolean z) {
        if (z) {
            return this.b;
        }
        return this.c;
    }

    @Override
    public final void invoke(Object obj) {
        switch (this.a) {
            case 1:
                ((xw8) obj).N(this.b, this.c);
                return;
            default:
                ((xw8) obj).N(this.b, this.c);
                return;
        }
    }
}
