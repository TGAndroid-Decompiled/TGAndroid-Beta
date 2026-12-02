package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLRPC;
public final class kn0 implements qic {
    public final byte a;
    public final AtomicBoolean b;
    public final j11 c;

    public kn0(AtomicBoolean atomicBoolean, j11 j11Var, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = j11Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        j11 j11Var = this.c;
        AtomicBoolean atomicBoolean = this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
        switch (b) {
            case 0:
                if (!atomicBoolean.get()) {
                    j11Var.b();
                    return;
                }
                return;
            default:
                if (!atomicBoolean.get() && j11Var != null) {
                    j11Var.b();
                    return;
                }
                return;
        }
    }
}
