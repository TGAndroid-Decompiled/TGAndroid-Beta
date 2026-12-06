package defpackage;

import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;
public final class pm0 implements qm0, pc6, l27, ov2, NativeLifecycleLock.NativePointerCallable {
    public final byte a;
    public final int b;
    public final int c;

    public pm0(int i, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void accept(Object obj) {
        switch (this.a) {
            case 4:
                ((in8) obj).J(this.b, this.c);
                return;
            default:
                ((in8) obj).s0(this.b, this.c);
                return;
        }
    }

    @Override
    public final void b(k17 k17Var, int i) {
        k17Var.c(i, this.b, this.c);
    }

    @Override
    public final Object call(long j) {
        Boolean lambda$startAecDump$10;
        lambda$startAecDump$10 = PeerConnectionFactory.lambda$startAecDump$10(this.b, this.c, j);
        return lambda$startAecDump$10;
    }

    @Override
    public final void invoke(Object obj) {
        switch (this.a) {
            case 1:
                ((vm8) obj).M(this.b, this.c);
                return;
            default:
                ((vm8) obj).M(this.b, this.c);
                return;
        }
    }

    @Override
    public final int l(nvb nvbVar, boolean z) {
        if (z) {
            return this.b;
        }
        return this.c;
    }
}
