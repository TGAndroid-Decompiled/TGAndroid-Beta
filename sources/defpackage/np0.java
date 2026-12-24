package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLRPC;
public final class np0 implements kyc {
    public final byte a;
    public final AtomicBoolean b;
    public final l31 c;

    public np0(AtomicBoolean atomicBoolean, l31 l31Var, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = l31Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        l31 l31Var = this.c;
        AtomicBoolean atomicBoolean = this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
        switch (b) {
            case 0:
                if (!atomicBoolean.get()) {
                    l31Var.b();
                    return;
                }
                return;
            default:
                if (!atomicBoolean.get() && l31Var != null) {
                    l31Var.b();
                    return;
                }
                return;
        }
    }
}
