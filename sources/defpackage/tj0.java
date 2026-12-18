package defpackage;

import java.util.Collections;
public final class tj0 implements Runnable {
    public final byte a;
    public final yj0 b;

    public tj0(yj0 yj0Var, byte b) {
        this.a = b;
        this.b = yj0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yj0 yj0Var = this.b;
        switch (b) {
            case 0:
                yj0Var.getClass();
                try {
                    yj0Var.o(Collections.singletonList(yj0.k), new uj0(yj0Var, (byte) 0));
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            default:
                yj0Var.q();
                return;
        }
    }
}
