package defpackage;

import java.util.Collections;
public final class gj0 implements Runnable {
    public final byte a;
    public final lj0 b;

    public gj0(lj0 lj0Var, byte b) {
        this.a = b;
        this.b = lj0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lj0 lj0Var = this.b;
        switch (b) {
            case 0:
                lj0Var.getClass();
                try {
                    lj0Var.o(Collections.singletonList(lj0.k), new hj0(lj0Var, (byte) 0));
                    return;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            default:
                lj0Var.q();
                return;
        }
    }
}
