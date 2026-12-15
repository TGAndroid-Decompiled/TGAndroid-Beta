package defpackage;

import android.view.ViewConfiguration;
public final class ky7 implements Runnable {
    public byte a;
    public byte b;
    public final ly7 c;

    public ky7(ly7 ly7Var) {
        this.c = ly7Var;
    }

    public final void a() {
        this.b = (byte) 0;
        this.a = (byte) 0;
        ly7 ly7Var = this.c;
        ly7Var.removeCallbacks(this);
        if (ly7Var.p0) {
            ly7Var.p0 = false;
            ly7Var.invalidate(0, ly7Var.o0, ly7Var.getRight(), ly7Var.getBottom());
        }
        ly7Var.q0 = false;
    }

    @Override
    public final void run() {
        byte b = this.b;
        ly7 ly7Var = this.c;
        if (b != 1) {
            if (b == 2) {
                byte b2 = this.a;
                if (b2 != 1) {
                    if (b2 == 2) {
                        if (!ly7Var.q0) {
                            ly7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                        }
                        ly7Var.q0 = !ly7Var.q0;
                        ly7Var.invalidate(0, 0, ly7Var.getRight(), ly7Var.n0);
                        return;
                    }
                    return;
                }
                if (!ly7Var.p0) {
                    ly7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                ly7Var.p0 = !ly7Var.p0;
                ly7Var.invalidate(0, ly7Var.o0, ly7Var.getRight(), ly7Var.getBottom());
                return;
            }
            return;
        }
        byte b3 = this.a;
        if (b3 != 1) {
            if (b3 != 2) {
                return;
            }
            ly7Var.q0 = true;
            ly7Var.invalidate(0, 0, ly7Var.getRight(), ly7Var.n0);
            return;
        }
        ly7Var.p0 = true;
        ly7Var.invalidate(0, ly7Var.o0, ly7Var.getRight(), ly7Var.getBottom());
    }
}
