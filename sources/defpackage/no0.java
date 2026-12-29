package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLRPC;
public final class no0 implements ubf {
    public final byte a;
    public final AtomicBoolean b;
    public final e21 c;

    public no0(AtomicBoolean atomicBoolean, e21 e21Var, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = e21Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        e21 e21Var = this.c;
        AtomicBoolean atomicBoolean = this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
        switch (b) {
            case 0:
                if (!atomicBoolean.get()) {
                    e21Var.b();
                    return;
                }
                return;
            default:
                if (!atomicBoolean.get() && e21Var != null) {
                    e21Var.b();
                    return;
                }
                return;
        }
    }
}
