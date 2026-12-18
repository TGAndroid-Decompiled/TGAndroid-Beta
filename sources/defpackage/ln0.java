package defpackage;

import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;
public final class ln0 implements mn0, yj6, v97, kx2, NativeLifecycleLock.NativePointerCallable {
    public final byte a;
    public final int b;
    public final int c;

    public ln0(int i, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void accept(Object obj) {
        switch (this.a) {
            case 4:
                ((cw8) obj).J(this.b, this.c);
                return;
            default:
                ((cw8) obj).s0(this.b, this.c);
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
    public final void f(u87 u87Var, int i) {
        u87Var.c(i, this.b, this.c);
    }

    @Override
    public final void invoke(Object obj) {
        switch (this.a) {
            case 1:
                ((pv8) obj).N(this.b, this.c);
                return;
            default:
                ((pv8) obj).N(this.b, this.c);
                return;
        }
    }

    @Override
    public final int o(f6c f6cVar, boolean z) {
        if (z) {
            return this.b;
        }
        return this.c;
    }
}
