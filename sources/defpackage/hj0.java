package defpackage;

import java.util.Collections;
public final class hj0 implements Runnable {
    public final byte a;
    public final mj0 b;

    public hj0(mj0 mj0Var, byte b) {
        this.a = b;
        this.b = mj0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mj0 mj0Var = this.b;
        switch (b) {
            case 0:
                mj0Var.getClass();
                try {
                    mj0Var.o(Collections.singletonList(mj0.k), new ij0(mj0Var, (byte) 0));
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            default:
                mj0Var.q();
                return;
        }
    }
}
