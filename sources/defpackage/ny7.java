package defpackage;

import android.view.ViewConfiguration;
public final class ny7 implements Runnable {
    public byte a;
    public byte b;
    public final oy7 c;

    public ny7(oy7 oy7Var) {
        this.c = oy7Var;
    }

    public final void a() {
        this.b = (byte) 0;
        this.a = (byte) 0;
        oy7 oy7Var = this.c;
        oy7Var.removeCallbacks(this);
        if (oy7Var.p0) {
            oy7Var.p0 = false;
            oy7Var.invalidate(0, oy7Var.o0, oy7Var.getRight(), oy7Var.getBottom());
        }
        oy7Var.q0 = false;
    }

    @Override
    public final void run() {
        byte b = this.b;
        oy7 oy7Var = this.c;
        if (b != 1) {
            if (b == 2) {
                byte b2 = this.a;
                if (b2 != 1) {
                    if (b2 == 2) {
                        if (!oy7Var.q0) {
                            oy7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                        }
                        oy7Var.q0 = !oy7Var.q0;
                        oy7Var.invalidate(0, 0, oy7Var.getRight(), oy7Var.n0);
                        return;
                    }
                    return;
                }
                if (!oy7Var.p0) {
                    oy7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                oy7Var.p0 = !oy7Var.p0;
                oy7Var.invalidate(0, oy7Var.o0, oy7Var.getRight(), oy7Var.getBottom());
                return;
            }
            return;
        }
        byte b3 = this.a;
        if (b3 != 1) {
            if (b3 != 2) {
                return;
            }
            oy7Var.q0 = true;
            oy7Var.invalidate(0, 0, oy7Var.getRight(), oy7Var.n0);
            return;
        }
        oy7Var.p0 = true;
        oy7Var.invalidate(0, oy7Var.o0, oy7Var.getRight(), oy7Var.getBottom());
    }
}
