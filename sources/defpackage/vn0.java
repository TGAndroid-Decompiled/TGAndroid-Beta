package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLRPC;
public final class vn0 implements glc {
    public final byte a;
    public final AtomicBoolean b;
    public final u11 c;

    public vn0(AtomicBoolean atomicBoolean, u11 u11Var, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = u11Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        u11 u11Var = this.c;
        AtomicBoolean atomicBoolean = this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
        switch (b) {
            case 0:
                if (!atomicBoolean.get()) {
                    u11Var.b();
                    return;
                }
                return;
            default:
                if (!atomicBoolean.get() && u11Var != null) {
                    u11Var.b();
                    return;
                }
                return;
        }
    }
}
