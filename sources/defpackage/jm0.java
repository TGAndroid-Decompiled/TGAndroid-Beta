package defpackage;

import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;
public final class jm0 implements km0, zb6, u17, kv2, NativeLifecycleLock.NativePointerCallable {
    public final byte a;
    public final int b;
    public final int c;

    public jm0(int i, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void accept(Object obj) {
        switch (this.a) {
            case 4:
                ((ul8) obj).J(this.b, this.c);
                return;
            default:
                ((ul8) obj).s0(this.b, this.c);
                return;
        }
    }

    @Override
    public final void b(t07 t07Var, int i) {
        t07Var.c(i, this.b, this.c);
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
                ((hl8) obj).M(this.b, this.c);
                return;
            default:
                ((hl8) obj).M(this.b, this.c);
                return;
        }
    }

    @Override
    public final int l(stb stbVar, boolean z) {
        if (z) {
            return this.b;
        }
        return this.c;
    }
}
