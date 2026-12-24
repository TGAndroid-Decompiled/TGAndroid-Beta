package defpackage;

import android.view.ViewConfiguration;
public final class tz7 implements Runnable {
    public byte a;
    public byte b;
    public final uz7 c;

    public tz7(uz7 uz7Var) {
        this.c = uz7Var;
    }

    public final void a() {
        this.b = (byte) 0;
        this.a = (byte) 0;
        uz7 uz7Var = this.c;
        uz7Var.removeCallbacks(this);
        if (uz7Var.p0) {
            uz7Var.p0 = false;
            uz7Var.invalidate(0, uz7Var.o0, uz7Var.getRight(), uz7Var.getBottom());
        }
        uz7Var.q0 = false;
    }

    @Override
    public final void run() {
        byte b = this.b;
        uz7 uz7Var = this.c;
        if (b != 1) {
            if (b == 2) {
                byte b2 = this.a;
                if (b2 != 1) {
                    if (b2 == 2) {
                        if (!uz7Var.q0) {
                            uz7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                        }
                        uz7Var.q0 = !uz7Var.q0;
                        uz7Var.invalidate(0, 0, uz7Var.getRight(), uz7Var.n0);
                        return;
                    }
                    return;
                }
                if (!uz7Var.p0) {
                    uz7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                uz7Var.p0 = !uz7Var.p0;
                uz7Var.invalidate(0, uz7Var.o0, uz7Var.getRight(), uz7Var.getBottom());
                return;
            }
            return;
        }
        byte b3 = this.a;
        if (b3 != 1) {
            if (b3 != 2) {
                return;
            }
            uz7Var.q0 = true;
            uz7Var.invalidate(0, 0, uz7Var.getRight(), uz7Var.n0);
            return;
        }
        uz7Var.p0 = true;
        uz7Var.invalidate(0, uz7Var.o0, uz7Var.getRight(), uz7Var.getBottom());
    }
}
