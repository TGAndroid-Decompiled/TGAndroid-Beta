package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLRPC;
public final class nn0 implements rfc {
    public final byte a;
    public final AtomicBoolean b;
    public final l11 c;

    public nn0(AtomicBoolean atomicBoolean, l11 l11Var, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = l11Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        l11 l11Var = this.c;
        AtomicBoolean atomicBoolean = this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
        switch (b) {
            case 0:
                if (!atomicBoolean.get()) {
                    l11Var.b();
                    return;
                }
                return;
            default:
                if (!atomicBoolean.get() && l11Var != null) {
                    l11Var.b();
                    return;
                }
                return;
        }
    }
}
