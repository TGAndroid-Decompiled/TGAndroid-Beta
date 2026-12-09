package defpackage;

import android.view.ViewConfiguration;
public final class ay7 implements Runnable {
    public byte a;
    public byte b;
    public final by7 c;

    public ay7(by7 by7Var) {
        this.c = by7Var;
    }

    public final void a() {
        this.b = (byte) 0;
        this.a = (byte) 0;
        by7 by7Var = this.c;
        by7Var.removeCallbacks(this);
        if (by7Var.p0) {
            by7Var.p0 = false;
            by7Var.invalidate(0, by7Var.o0, by7Var.getRight(), by7Var.getBottom());
        }
        by7Var.q0 = false;
    }

    @Override
    public final void run() {
        byte b = this.b;
        by7 by7Var = this.c;
        if (b != 1) {
            if (b == 2) {
                byte b2 = this.a;
                if (b2 != 1) {
                    if (b2 == 2) {
                        if (!by7Var.q0) {
                            by7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                        }
                        by7Var.q0 = !by7Var.q0;
                        by7Var.invalidate(0, 0, by7Var.getRight(), by7Var.n0);
                        return;
                    }
                    return;
                }
                if (!by7Var.p0) {
                    by7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                by7Var.p0 = !by7Var.p0;
                by7Var.invalidate(0, by7Var.o0, by7Var.getRight(), by7Var.getBottom());
                return;
            }
            return;
        }
        byte b3 = this.a;
        if (b3 != 1) {
            if (b3 != 2) {
                return;
            }
            by7Var.q0 = true;
            by7Var.invalidate(0, 0, by7Var.getRight(), by7Var.n0);
            return;
        }
        by7Var.p0 = true;
        by7Var.invalidate(0, by7Var.o0, by7Var.getRight(), by7Var.getBottom());
    }
}
