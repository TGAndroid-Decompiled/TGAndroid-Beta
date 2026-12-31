package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
public final class ho0 implements yjf {
    public final byte a;
    public final AtomicBoolean b;
    public final t11 c;

    public ho0(AtomicBoolean atomicBoolean, t11 t11Var, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = t11Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        t11 t11Var = this.c;
        AtomicBoolean atomicBoolean = this.b;
        jxb jxbVar = (jxb) obj;
        switch (b) {
            case 0:
                if (!atomicBoolean.get()) {
                    t11Var.b();
                    return;
                }
                return;
            default:
                if (!atomicBoolean.get() && t11Var != null) {
                    t11Var.b();
                    return;
                }
                return;
        }
    }
}
