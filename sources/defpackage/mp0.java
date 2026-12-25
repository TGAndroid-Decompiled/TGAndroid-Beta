package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLRPC;
public final class mp0 implements cxc {
    public final byte a;
    public final AtomicBoolean b;
    public final j31 c;

    public mp0(AtomicBoolean atomicBoolean, j31 j31Var, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = j31Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        j31 j31Var = this.c;
        AtomicBoolean atomicBoolean = this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
        switch (b) {
            case 0:
                if (!atomicBoolean.get()) {
                    j31Var.b();
                    return;
                }
                return;
            default:
                if (!atomicBoolean.get() && j31Var != null) {
                    j31Var.b();
                    return;
                }
                return;
        }
    }
}
