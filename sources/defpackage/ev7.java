package defpackage;

import android.view.ViewConfiguration;
public final class ev7 implements Runnable {
    public byte a;
    public byte b;
    public final fv7 c;

    public ev7(fv7 fv7Var) {
        this.c = fv7Var;
    }

    public final void a() {
        this.b = (byte) 0;
        this.a = (byte) 0;
        fv7 fv7Var = this.c;
        fv7Var.removeCallbacks(this);
        if (fv7Var.p0) {
            fv7Var.p0 = false;
            fv7Var.invalidate(0, fv7Var.o0, fv7Var.getRight(), fv7Var.getBottom());
        }
        fv7Var.q0 = false;
    }

    @Override
    public final void run() {
        byte b = this.b;
        fv7 fv7Var = this.c;
        if (b != 1) {
            if (b == 2) {
                byte b2 = this.a;
                if (b2 != 1) {
                    if (b2 == 2) {
                        if (!fv7Var.q0) {
                            fv7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                        }
                        fv7Var.q0 = !fv7Var.q0;
                        fv7Var.invalidate(0, 0, fv7Var.getRight(), fv7Var.n0);
                        return;
                    }
                    return;
                }
                if (!fv7Var.p0) {
                    fv7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                fv7Var.p0 = !fv7Var.p0;
                fv7Var.invalidate(0, fv7Var.o0, fv7Var.getRight(), fv7Var.getBottom());
                return;
            }
            return;
        }
        byte b3 = this.a;
        if (b3 != 1) {
            if (b3 != 2) {
                return;
            }
            fv7Var.q0 = true;
            fv7Var.invalidate(0, 0, fv7Var.getRight(), fv7Var.n0);
            return;
        }
        fv7Var.p0 = true;
        fv7Var.invalidate(0, fv7Var.o0, fv7Var.getRight(), fv7Var.getBottom());
    }
}
