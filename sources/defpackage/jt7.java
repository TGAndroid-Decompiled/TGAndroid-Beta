package defpackage;

import android.view.ViewConfiguration;
public final class jt7 implements Runnable {
    public byte a;
    public byte b;
    public final kt7 c;

    public jt7(kt7 kt7Var) {
        this.c = kt7Var;
    }

    public final void a() {
        this.b = (byte) 0;
        this.a = (byte) 0;
        kt7 kt7Var = this.c;
        kt7Var.removeCallbacks(this);
        if (kt7Var.p0) {
            kt7Var.p0 = false;
            kt7Var.invalidate(0, kt7Var.o0, kt7Var.getRight(), kt7Var.getBottom());
        }
        kt7Var.q0 = false;
    }

    @Override
    public final void run() {
        byte b = this.b;
        kt7 kt7Var = this.c;
        if (b != 1) {
            if (b == 2) {
                byte b2 = this.a;
                if (b2 != 1) {
                    if (b2 == 2) {
                        if (!kt7Var.q0) {
                            kt7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                        }
                        kt7Var.q0 = !kt7Var.q0;
                        kt7Var.invalidate(0, 0, kt7Var.getRight(), kt7Var.n0);
                        return;
                    }
                    return;
                }
                if (!kt7Var.p0) {
                    kt7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                kt7Var.p0 = !kt7Var.p0;
                kt7Var.invalidate(0, kt7Var.o0, kt7Var.getRight(), kt7Var.getBottom());
                return;
            }
            return;
        }
        byte b3 = this.a;
        if (b3 != 1) {
            if (b3 != 2) {
                return;
            }
            kt7Var.q0 = true;
            kt7Var.invalidate(0, 0, kt7Var.getRight(), kt7Var.n0);
            return;
        }
        kt7Var.p0 = true;
        kt7Var.invalidate(0, kt7Var.o0, kt7Var.getRight(), kt7Var.getBottom());
    }
}
