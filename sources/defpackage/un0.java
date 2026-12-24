package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLRPC;
public final class un0 implements cqc {
    public final byte a;
    public final AtomicBoolean b;
    public final r11 c;

    public un0(AtomicBoolean atomicBoolean, r11 r11Var, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = r11Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        r11 r11Var = this.c;
        AtomicBoolean atomicBoolean = this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
        switch (b) {
            case 0:
                if (!atomicBoolean.get()) {
                    r11Var.b();
                    return;
                }
                return;
            default:
                if (!atomicBoolean.get() && r11Var != null) {
                    r11Var.b();
                    return;
                }
                return;
        }
    }
}
