package defpackage;

import android.view.ViewConfiguration;
public final class b08 implements Runnable {
    public byte a;
    public byte b;
    public final c08 c;

    public b08(c08 c08Var) {
        this.c = c08Var;
    }

    public final void a() {
        this.b = (byte) 0;
        this.a = (byte) 0;
        c08 c08Var = this.c;
        c08Var.removeCallbacks(this);
        if (c08Var.s0) {
            c08Var.s0 = false;
            c08Var.invalidate(0, c08Var.r0, c08Var.getRight(), c08Var.getBottom());
        }
        c08Var.t0 = false;
    }

    @Override
    public final void run() {
        byte b = this.b;
        c08 c08Var = this.c;
        if (b != 1) {
            if (b == 2) {
                byte b2 = this.a;
                if (b2 != 1) {
                    if (b2 == 2) {
                        if (!c08Var.t0) {
                            c08Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                        }
                        c08Var.t0 = !c08Var.t0;
                        c08Var.invalidate(0, 0, c08Var.getRight(), c08Var.q0);
                        return;
                    }
                    return;
                }
                if (!c08Var.s0) {
                    c08Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                c08Var.s0 = !c08Var.s0;
                c08Var.invalidate(0, c08Var.r0, c08Var.getRight(), c08Var.getBottom());
                return;
            }
            return;
        }
        byte b3 = this.a;
        if (b3 != 1) {
            if (b3 != 2) {
                return;
            }
            c08Var.t0 = true;
            c08Var.invalidate(0, 0, c08Var.getRight(), c08Var.q0);
            return;
        }
        c08Var.s0 = true;
        c08Var.invalidate(0, c08Var.r0, c08Var.getRight(), c08Var.getBottom());
    }
}
