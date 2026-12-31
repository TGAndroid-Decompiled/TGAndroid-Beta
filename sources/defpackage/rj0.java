package defpackage;

import java.util.Collections;
public final class rj0 implements Runnable {
    public final byte a;
    public final wj0 b;

    public rj0(wj0 wj0Var, byte b) {
        this.a = b;
        this.b = wj0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wj0 wj0Var = this.b;
        switch (b) {
            case 0:
                wj0Var.getClass();
                try {
                    wj0Var.o(Collections.singletonList(wj0.k), new sj0(wj0Var, (byte) 0));
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            default:
                wj0Var.q();
                return;
        }
    }
}
