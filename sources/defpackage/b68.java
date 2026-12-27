package defpackage;

import android.view.ViewConfiguration;
public final class b68 implements Runnable {
    public byte a;
    public byte b;
    public final c68 c;

    public b68(c68 c68Var) {
        this.c = c68Var;
    }

    public final void a() {
        this.b = (byte) 0;
        this.a = (byte) 0;
        c68 c68Var = this.c;
        c68Var.removeCallbacks(this);
        if (c68Var.s0) {
            c68Var.s0 = false;
            c68Var.invalidate(0, c68Var.r0, c68Var.getRight(), c68Var.getBottom());
        }
        c68Var.t0 = false;
    }

    @Override
    public final void run() {
        byte b = this.b;
        c68 c68Var = this.c;
        if (b != 1) {
            if (b == 2) {
                byte b2 = this.a;
                if (b2 != 1) {
                    if (b2 == 2) {
                        if (!c68Var.t0) {
                            c68Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                        }
                        c68Var.t0 = !c68Var.t0;
                        c68Var.invalidate(0, 0, c68Var.getRight(), c68Var.q0);
                        return;
                    }
                    return;
                }
                if (!c68Var.s0) {
                    c68Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                c68Var.s0 = !c68Var.s0;
                c68Var.invalidate(0, c68Var.r0, c68Var.getRight(), c68Var.getBottom());
                return;
            }
            return;
        }
        byte b3 = this.a;
        if (b3 != 1) {
            if (b3 != 2) {
                return;
            }
            c68Var.t0 = true;
            c68Var.invalidate(0, 0, c68Var.getRight(), c68Var.q0);
            return;
        }
        c68Var.s0 = true;
        c68Var.invalidate(0, c68Var.r0, c68Var.getRight(), c68Var.getBottom());
    }
}
