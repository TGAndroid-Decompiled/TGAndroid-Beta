package defpackage;

import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;
public final class tm0 implements um0, gf6, h57, cw2, NativeLifecycleLock.NativePointerCallable {
    public final byte a;
    public final int b;
    public final int c;

    public tm0(int i, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void accept(Object obj) {
        switch (this.a) {
            case 4:
                ((br8) obj).J(this.b, this.c);
                return;
            default:
                ((br8) obj).s0(this.b, this.c);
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
    public final void d(f47 f47Var, int i) {
        f47Var.c(i, this.b, this.c);
    }

    @Override
    public final void invoke(Object obj) {
        switch (this.a) {
            case 1:
                ((oq8) obj).M(this.b, this.c);
                return;
            default:
                ((oq8) obj).M(this.b, this.c);
                return;
        }
    }

    @Override
    public final int m(k0c k0cVar, boolean z) {
        if (z) {
            return this.b;
        }
        return this.c;
    }
}
