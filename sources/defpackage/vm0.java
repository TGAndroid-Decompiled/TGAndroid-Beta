package defpackage;

import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;
public final class vm0 implements wm0, pe6, z37, ew2, NativeLifecycleLock.NativePointerCallable {
    public final byte a;
    public final int b;
    public final int c;

    public vm0(int i, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void accept(Object obj) {
        switch (this.a) {
            case 4:
                ((fp8) obj).J(this.b, this.c);
                return;
            default:
                ((fp8) obj).s0(this.b, this.c);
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
    public final void d(w27 w27Var, int i) {
        w27Var.c(i, this.b, this.c);
    }

    @Override
    public final void invoke(Object obj) {
        switch (this.a) {
            case 1:
                ((so8) obj).M(this.b, this.c);
                return;
            default:
                ((so8) obj).M(this.b, this.c);
                return;
        }
    }

    @Override
    public final int m(rxb rxbVar, boolean z) {
        if (z) {
            return this.b;
        }
        return this.c;
    }
}
