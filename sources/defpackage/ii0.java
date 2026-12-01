package defpackage;

import java.util.Collections;
public final class ii0 implements Runnable {
    public final byte a;
    public final ni0 b;

    public ii0(ni0 ni0Var, byte b) {
        this.a = b;
        this.b = ni0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ni0 ni0Var = this.b;
        switch (b) {
            case 0:
                ni0Var.getClass();
                try {
                    ni0Var.o(Collections.singletonList(ni0.k), new ji0(ni0Var, (byte) 0));
                    return;
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
            default:
                ni0Var.q();
                return;
        }
    }
}
