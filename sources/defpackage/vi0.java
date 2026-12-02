package defpackage;

import java.util.Collections;
public final class vi0 implements Runnable {
    public final byte a;
    public final aj0 b;

    public vi0(aj0 aj0Var, byte b) {
        this.a = b;
        this.b = aj0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        aj0 aj0Var = this.b;
        switch (b) {
            case 0:
                aj0Var.getClass();
                try {
                    aj0Var.o(Collections.singletonList(aj0.k), new wi0(aj0Var, (byte) 0));
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            default:
                aj0Var.q();
                return;
        }
    }
}
