package defpackage;

import android.view.ViewConfiguration;
public final class bs7 implements Runnable {
    public byte a;
    public byte b;
    public final cs7 c;

    public bs7(cs7 cs7Var) {
        this.c = cs7Var;
    }

    public final void a() {
        this.b = (byte) 0;
        this.a = (byte) 0;
        cs7 cs7Var = this.c;
        cs7Var.removeCallbacks(this);
        if (cs7Var.p0) {
            cs7Var.p0 = false;
            cs7Var.invalidate(0, cs7Var.o0, cs7Var.getRight(), cs7Var.getBottom());
        }
        cs7Var.q0 = false;
    }

    @Override
    public final void run() {
        byte b = this.b;
        cs7 cs7Var = this.c;
        if (b != 1) {
            if (b == 2) {
                byte b2 = this.a;
                if (b2 != 1) {
                    if (b2 == 2) {
                        if (!cs7Var.q0) {
                            cs7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                        }
                        cs7Var.q0 = !cs7Var.q0;
                        cs7Var.invalidate(0, 0, cs7Var.getRight(), cs7Var.n0);
                        return;
                    }
                    return;
                }
                if (!cs7Var.p0) {
                    cs7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                cs7Var.p0 = !cs7Var.p0;
                cs7Var.invalidate(0, cs7Var.o0, cs7Var.getRight(), cs7Var.getBottom());
                return;
            }
            return;
        }
        byte b3 = this.a;
        if (b3 != 1) {
            if (b3 != 2) {
                return;
            }
            cs7Var.q0 = true;
            cs7Var.invalidate(0, 0, cs7Var.getRight(), cs7Var.n0);
            return;
        }
        cs7Var.p0 = true;
        cs7Var.invalidate(0, cs7Var.o0, cs7Var.getRight(), cs7Var.getBottom());
    }
}
