package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLRPC;
public final class qn0 implements mkc {
    public final byte a;
    public final AtomicBoolean b;
    public final p11 c;

    public qn0(AtomicBoolean atomicBoolean, p11 p11Var, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = p11Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        p11 p11Var = this.c;
        AtomicBoolean atomicBoolean = this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
        switch (b) {
            case 0:
                if (!atomicBoolean.get()) {
                    p11Var.b();
                    return;
                }
                return;
            default:
                if (!atomicBoolean.get() && p11Var != null) {
                    p11Var.b();
                    return;
                }
                return;
        }
    }
}
