package defpackage;

import android.view.ViewConfiguration;
public final class dv7 implements Runnable {
    public byte a;
    public byte b;
    public final ev7 c;

    public dv7(ev7 ev7Var) {
        this.c = ev7Var;
    }

    public final void a() {
        this.b = (byte) 0;
        this.a = (byte) 0;
        ev7 ev7Var = this.c;
        ev7Var.removeCallbacks(this);
        if (ev7Var.p0) {
            ev7Var.p0 = false;
            ev7Var.invalidate(0, ev7Var.o0, ev7Var.getRight(), ev7Var.getBottom());
        }
        ev7Var.q0 = false;
    }

    @Override
    public final void run() {
        byte b = this.b;
        ev7 ev7Var = this.c;
        if (b != 1) {
            if (b == 2) {
                byte b2 = this.a;
                if (b2 != 1) {
                    if (b2 == 2) {
                        if (!ev7Var.q0) {
                            ev7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                        }
                        ev7Var.q0 = !ev7Var.q0;
                        ev7Var.invalidate(0, 0, ev7Var.getRight(), ev7Var.n0);
                        return;
                    }
                    return;
                }
                if (!ev7Var.p0) {
                    ev7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                ev7Var.p0 = !ev7Var.p0;
                ev7Var.invalidate(0, ev7Var.o0, ev7Var.getRight(), ev7Var.getBottom());
                return;
            }
            return;
        }
        byte b3 = this.a;
        if (b3 != 1) {
            if (b3 != 2) {
                return;
            }
            ev7Var.q0 = true;
            ev7Var.invalidate(0, 0, ev7Var.getRight(), ev7Var.n0);
            return;
        }
        ev7Var.p0 = true;
        ev7Var.invalidate(0, ev7Var.o0, ev7Var.getRight(), ev7Var.getBottom());
    }
}
