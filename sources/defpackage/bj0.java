package defpackage;

import java.util.Collections;
public final class bj0 implements Runnable {
    public final byte a;
    public final gj0 b;

    public bj0(gj0 gj0Var, byte b) {
        this.a = b;
        this.b = gj0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gj0 gj0Var = this.b;
        switch (b) {
            case 0:
                gj0Var.getClass();
                try {
                    gj0Var.o(Collections.singletonList(gj0.k), new cj0(gj0Var, (byte) 0));
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            default:
                gj0Var.q();
                return;
        }
    }
}
