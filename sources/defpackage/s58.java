package defpackage;

import android.view.ViewConfiguration;
public final class s58 implements Runnable {
    public byte a;
    public byte b;
    public final t58 c;

    public s58(t58 t58Var) {
        this.c = t58Var;
    }

    public final void a() {
        this.b = (byte) 0;
        this.a = (byte) 0;
        t58 t58Var = this.c;
        t58Var.removeCallbacks(this);
        if (t58Var.s0) {
            t58Var.s0 = false;
            t58Var.invalidate(0, t58Var.r0, t58Var.getRight(), t58Var.getBottom());
        }
        t58Var.t0 = false;
    }

    @Override
    public final void run() {
        byte b = this.b;
        t58 t58Var = this.c;
        if (b != 1) {
            if (b == 2) {
                byte b2 = this.a;
                if (b2 != 1) {
                    if (b2 == 2) {
                        if (!t58Var.t0) {
                            t58Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                        }
                        t58Var.t0 = !t58Var.t0;
                        t58Var.invalidate(0, 0, t58Var.getRight(), t58Var.q0);
                        return;
                    }
                    return;
                }
                if (!t58Var.s0) {
                    t58Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                t58Var.s0 = !t58Var.s0;
                t58Var.invalidate(0, t58Var.r0, t58Var.getRight(), t58Var.getBottom());
                return;
            }
            return;
        }
        byte b3 = this.a;
        if (b3 != 1) {
            if (b3 != 2) {
                return;
            }
            t58Var.t0 = true;
            t58Var.invalidate(0, 0, t58Var.getRight(), t58Var.q0);
            return;
        }
        t58Var.s0 = true;
        t58Var.invalidate(0, t58Var.r0, t58Var.getRight(), t58Var.getBottom());
    }
}
