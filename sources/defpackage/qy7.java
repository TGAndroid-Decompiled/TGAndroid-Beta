package defpackage;

import android.view.ViewConfiguration;
public final class qy7 implements Runnable {
    public byte a;
    public byte b;
    public final ry7 c;

    public qy7(ry7 ry7Var) {
        this.c = ry7Var;
    }

    public final void a() {
        this.b = (byte) 0;
        this.a = (byte) 0;
        ry7 ry7Var = this.c;
        ry7Var.removeCallbacks(this);
        if (ry7Var.p0) {
            ry7Var.p0 = false;
            ry7Var.invalidate(0, ry7Var.o0, ry7Var.getRight(), ry7Var.getBottom());
        }
        ry7Var.q0 = false;
    }

    @Override
    public final void run() {
        byte b = this.b;
        ry7 ry7Var = this.c;
        if (b != 1) {
            if (b == 2) {
                byte b2 = this.a;
                if (b2 != 1) {
                    if (b2 == 2) {
                        if (!ry7Var.q0) {
                            ry7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                        }
                        ry7Var.q0 = !ry7Var.q0;
                        ry7Var.invalidate(0, 0, ry7Var.getRight(), ry7Var.n0);
                        return;
                    }
                    return;
                }
                if (!ry7Var.p0) {
                    ry7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                ry7Var.p0 = !ry7Var.p0;
                ry7Var.invalidate(0, ry7Var.o0, ry7Var.getRight(), ry7Var.getBottom());
                return;
            }
            return;
        }
        byte b3 = this.a;
        if (b3 != 1) {
            if (b3 != 2) {
                return;
            }
            ry7Var.q0 = true;
            ry7Var.invalidate(0, 0, ry7Var.getRight(), ry7Var.n0);
            return;
        }
        ry7Var.p0 = true;
        ry7Var.invalidate(0, ry7Var.o0, ry7Var.getRight(), ry7Var.getBottom());
    }
}
