package defpackage;

import android.view.ViewConfiguration;
public final class ou7 implements Runnable {
    public byte a;
    public byte b;
    public final pu7 c;

    public ou7(pu7 pu7Var) {
        this.c = pu7Var;
    }

    public final void a() {
        this.b = (byte) 0;
        this.a = (byte) 0;
        pu7 pu7Var = this.c;
        pu7Var.removeCallbacks(this);
        if (pu7Var.p0) {
            pu7Var.p0 = false;
            pu7Var.invalidate(0, pu7Var.o0, pu7Var.getRight(), pu7Var.getBottom());
        }
        pu7Var.q0 = false;
    }

    @Override
    public final void run() {
        byte b = this.b;
        pu7 pu7Var = this.c;
        if (b != 1) {
            if (b == 2) {
                byte b2 = this.a;
                if (b2 != 1) {
                    if (b2 == 2) {
                        if (!pu7Var.q0) {
                            pu7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                        }
                        pu7Var.q0 = !pu7Var.q0;
                        pu7Var.invalidate(0, 0, pu7Var.getRight(), pu7Var.n0);
                        return;
                    }
                    return;
                }
                if (!pu7Var.p0) {
                    pu7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                pu7Var.p0 = !pu7Var.p0;
                pu7Var.invalidate(0, pu7Var.o0, pu7Var.getRight(), pu7Var.getBottom());
                return;
            }
            return;
        }
        byte b3 = this.a;
        if (b3 != 1) {
            if (b3 != 2) {
                return;
            }
            pu7Var.q0 = true;
            pu7Var.invalidate(0, 0, pu7Var.getRight(), pu7Var.n0);
            return;
        }
        pu7Var.p0 = true;
        pu7Var.invalidate(0, pu7Var.o0, pu7Var.getRight(), pu7Var.getBottom());
    }
}
