package defpackage;

import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;
public final class fn0 implements gn0, mb6, m17, zt2, NativeLifecycleLock.NativePointerCallable {
    public final byte a;
    public final int b;
    public final int c;

    public fn0(int i, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void accept(Object obj) {
        switch (this.a) {
            case 4:
                ((yl8) obj).J(this.b, this.c);
                return;
            default:
                ((yl8) obj).s0(this.b, this.c);
                return;
        }
    }

    @Override
    public final void c(k07 k07Var, int i) {
        k07Var.d(i, this.b, this.c);
    }

    @Override
    public final Object call(long j) {
        Boolean lambda$startAecDump$10;
        lambda$startAecDump$10 = PeerConnectionFactory.lambda$startAecDump$10(this.b, this.c, j);
        return lambda$startAecDump$10;
    }

    @Override
    public final int e(wue wueVar, boolean z) {
        if (z) {
            return this.b;
        }
        return this.c;
    }

    @Override
    public final void invoke(Object obj) {
        switch (this.a) {
            case 1:
                ((ll8) obj).N(this.b, this.c);
                return;
            default:
                ((ll8) obj).N(this.b, this.c);
                return;
        }
    }
}
