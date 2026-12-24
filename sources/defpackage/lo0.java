package defpackage;

import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;
public final class lo0 implements mo0, hl6, hb7, ny2, NativeLifecycleLock.NativePointerCallable {
    public final byte a;
    public final int b;
    public final int c;

    public lo0(int i, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void accept(Object obj) {
        switch (this.a) {
            case 4:
                ((px8) obj).J(this.b, this.c);
                return;
            default:
                ((px8) obj).s0(this.b, this.c);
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
    public final void f(ga7 ga7Var, int i) {
        ga7Var.c(i, this.b, this.c);
    }

    @Override
    public final void invoke(Object obj) {
        switch (this.a) {
            case 1:
                ((cx8) obj).N(this.b, this.c);
                return;
            default:
                ((cx8) obj).N(this.b, this.c);
                return;
        }
    }

    @Override
    public final int n(h8c h8cVar, boolean z) {
        if (z) {
            return this.b;
        }
        return this.c;
    }
}
