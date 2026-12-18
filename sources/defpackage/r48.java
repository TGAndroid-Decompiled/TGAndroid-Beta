package defpackage;

import android.view.ViewConfiguration;
public final class r48 implements Runnable {
    public byte a;
    public byte b;
    public final s48 c;

    public r48(s48 s48Var) {
        this.c = s48Var;
    }

    public final void a() {
        this.b = (byte) 0;
        this.a = (byte) 0;
        s48 s48Var = this.c;
        s48Var.removeCallbacks(this);
        if (s48Var.s0) {
            s48Var.s0 = false;
            s48Var.invalidate(0, s48Var.r0, s48Var.getRight(), s48Var.getBottom());
        }
        s48Var.t0 = false;
    }

    @Override
    public final void run() {
        byte b = this.b;
        s48 s48Var = this.c;
        if (b != 1) {
            if (b == 2) {
                byte b2 = this.a;
                if (b2 != 1) {
                    if (b2 == 2) {
                        if (!s48Var.t0) {
                            s48Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                        }
                        s48Var.t0 = !s48Var.t0;
                        s48Var.invalidate(0, 0, s48Var.getRight(), s48Var.q0);
                        return;
                    }
                    return;
                }
                if (!s48Var.s0) {
                    s48Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                s48Var.s0 = !s48Var.s0;
                s48Var.invalidate(0, s48Var.r0, s48Var.getRight(), s48Var.getBottom());
                return;
            }
            return;
        }
        byte b3 = this.a;
        if (b3 != 1) {
            if (b3 != 2) {
                return;
            }
            s48Var.t0 = true;
            s48Var.invalidate(0, 0, s48Var.getRight(), s48Var.q0);
            return;
        }
        s48Var.s0 = true;
        s48Var.invalidate(0, s48Var.r0, s48Var.getRight(), s48Var.getBottom());
    }
}
