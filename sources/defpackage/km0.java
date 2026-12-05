package defpackage;

import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;
public final class km0 implements lm0, kc6, f27, kv2, NativeLifecycleLock.NativePointerCallable {
    public final byte a;
    public final int b;
    public final int c;

    public km0(int i, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void accept(Object obj) {
        switch (this.a) {
            case 4:
                ((bn8) obj).J(this.b, this.c);
                return;
            default:
                ((bn8) obj).s0(this.b, this.c);
                return;
        }
    }

    @Override
    public final void b(e17 e17Var, int i) {
        e17Var.c(i, this.b, this.c);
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
                ((om8) obj).M(this.b, this.c);
                return;
            default:
                ((om8) obj).M(this.b, this.c);
                return;
        }
    }

    @Override
    public final int k(hvb hvbVar, boolean z) {
        if (z) {
            return this.b;
        }
        return this.c;
    }
}
