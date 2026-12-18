package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLRPC;
public final class no0 implements yvc {
    public final byte a;
    public final AtomicBoolean b;
    public final k21 c;

    public no0(AtomicBoolean atomicBoolean, k21 k21Var, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = k21Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        k21 k21Var = this.c;
        AtomicBoolean atomicBoolean = this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
        switch (b) {
            case 0:
                if (!atomicBoolean.get()) {
                    k21Var.b();
                    return;
                }
                return;
            default:
                if (!atomicBoolean.get() && k21Var != null) {
                    k21Var.b();
                    return;
                }
                return;
        }
    }
}
