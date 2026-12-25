package defpackage;

import java.util.Collections;
public final class tk0 implements Runnable {
    public final byte a;
    public final yk0 b;

    public tk0(yk0 yk0Var, byte b) {
        this.a = b;
        this.b = yk0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yk0 yk0Var = this.b;
        switch (b) {
            case 0:
                yk0Var.getClass();
                try {
                    yk0Var.o(Collections.singletonList(yk0.k), new uk0(yk0Var, (byte) 0));
                    return;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            default:
                yk0Var.q();
                return;
        }
    }
}
