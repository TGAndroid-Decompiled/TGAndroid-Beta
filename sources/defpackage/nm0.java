package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLRPC;
public final class nm0 implements ngc {
    public final byte a;
    public final AtomicBoolean b;
    public final m01 c;

    public nm0(AtomicBoolean atomicBoolean, m01 m01Var, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = m01Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        m01 m01Var = this.c;
        AtomicBoolean atomicBoolean = this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
        switch (b) {
            case 0:
                if (!atomicBoolean.get()) {
                    m01Var.b();
                    return;
                }
                return;
            default:
                if (!atomicBoolean.get() && m01Var != null) {
                    m01Var.b();
                    return;
                }
                return;
        }
    }
}
