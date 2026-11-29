package defpackage;

import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;
public final class mm0 implements nm0, z96, uz6, tu2, NativeLifecycleLock.NativePointerCallable {
    public final byte a;
    public final int b;
    public final int c;

    public mm0(int i, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void accept(Object obj) {
        switch (this.a) {
            case 4:
                ((zi8) obj).J(this.b, this.c);
                return;
            default:
                ((zi8) obj).s0(this.b, this.c);
                return;
        }
    }

    @Override
    public final void c(ty6 ty6Var, int i) {
        ty6Var.c(i, this.b, this.c);
    }

    @Override
    public final Object call(long j) {
        Boolean lambda$startAecDump$10;
        lambda$startAecDump$10 = PeerConnectionFactory.lambda$startAecDump$10(this.b, this.c, j);
        return lambda$startAecDump$10;
    }

    @Override
    public final int e(wqb wqbVar, boolean z) {
        if (z) {
            return this.b;
        }
        return this.c;
    }

    @Override
    public final void invoke(Object obj) {
        switch (this.a) {
            case 1:
                ((mi8) obj).M(this.b, this.c);
                return;
            default:
                ((mi8) obj).M(this.b, this.c);
                return;
        }
    }
}
