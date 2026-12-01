package defpackage;

import android.view.ViewConfiguration;
public final class ku7 implements Runnable {
    public byte a;
    public byte b;
    public final lu7 c;

    public ku7(lu7 lu7Var) {
        this.c = lu7Var;
    }

    public final void a() {
        this.b = (byte) 0;
        this.a = (byte) 0;
        lu7 lu7Var = this.c;
        lu7Var.removeCallbacks(this);
        if (lu7Var.p0) {
            lu7Var.p0 = false;
            lu7Var.invalidate(0, lu7Var.o0, lu7Var.getRight(), lu7Var.getBottom());
        }
        lu7Var.q0 = false;
    }

    @Override
    public final void run() {
        byte b = this.b;
        lu7 lu7Var = this.c;
        if (b != 1) {
            if (b == 2) {
                byte b2 = this.a;
                if (b2 != 1) {
                    if (b2 == 2) {
                        if (!lu7Var.q0) {
                            lu7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                        }
                        lu7Var.q0 = !lu7Var.q0;
                        lu7Var.invalidate(0, 0, lu7Var.getRight(), lu7Var.n0);
                        return;
                    }
                    return;
                }
                if (!lu7Var.p0) {
                    lu7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                lu7Var.p0 = !lu7Var.p0;
                lu7Var.invalidate(0, lu7Var.o0, lu7Var.getRight(), lu7Var.getBottom());
                return;
            }
            return;
        }
        byte b3 = this.a;
        if (b3 != 1) {
            if (b3 != 2) {
                return;
            }
            lu7Var.q0 = true;
            lu7Var.invalidate(0, 0, lu7Var.getRight(), lu7Var.n0);
            return;
        }
        lu7Var.p0 = true;
        lu7Var.invalidate(0, lu7Var.o0, lu7Var.getRight(), lu7Var.getBottom());
    }
}
