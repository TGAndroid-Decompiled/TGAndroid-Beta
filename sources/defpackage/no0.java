package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLRPC;
public final class no0 implements d8f {
    public final byte a;
    public final AtomicBoolean b;
    public final d21 c;

    public no0(AtomicBoolean atomicBoolean, d21 d21Var, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = d21Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        d21 d21Var = this.c;
        AtomicBoolean atomicBoolean = this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
        switch (b) {
            case 0:
                if (!atomicBoolean.get()) {
                    d21Var.b();
                    return;
                }
                return;
            default:
                if (!atomicBoolean.get() && d21Var != null) {
                    d21Var.b();
                    return;
                }
                return;
        }
    }
}
