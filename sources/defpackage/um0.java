package defpackage;

import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;
public final class um0 implements vm0, ud6, p37, uv2, NativeLifecycleLock.NativePointerCallable {
    public final byte a;
    public final int b;
    public final int c;

    public um0(int i, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void accept(Object obj) {
        switch (this.a) {
            case 4:
                ((po8) obj).J(this.b, this.c);
                return;
            default:
                ((po8) obj).s0(this.b, this.c);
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
    public final void e(o27 o27Var, int i) {
        o27Var.c(i, this.b, this.c);
    }

    @Override
    public final void invoke(Object obj) {
        switch (this.a) {
            case 1:
                ((co8) obj).M(this.b, this.c);
                return;
            default:
                ((co8) obj).M(this.b, this.c);
                return;
        }
    }

    @Override
    public final int l(iwb iwbVar, boolean z) {
        if (z) {
            return this.b;
        }
        return this.c;
    }
}
