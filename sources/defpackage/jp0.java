package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLRPC;
public final class jp0 implements qhe {
    public final byte a;
    public final AtomicBoolean b;
    public final f31 c;

    public jp0(AtomicBoolean atomicBoolean, f31 f31Var, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = f31Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        f31 f31Var = this.c;
        AtomicBoolean atomicBoolean = this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
        switch (b) {
            case 0:
                if (!atomicBoolean.get()) {
                    f31Var.b();
                    return;
                }
                return;
            default:
                if (!atomicBoolean.get() && f31Var != null) {
                    f31Var.b();
                    return;
                }
                return;
        }
    }
}
