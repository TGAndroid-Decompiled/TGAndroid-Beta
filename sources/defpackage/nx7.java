package defpackage;

import android.view.ViewConfiguration;
public final class nx7 implements Runnable {
    public byte a;
    public byte b;
    public final ox7 c;

    public nx7(ox7 ox7Var) {
        this.c = ox7Var;
    }

    public final void a() {
        this.b = (byte) 0;
        this.a = (byte) 0;
        ox7 ox7Var = this.c;
        ox7Var.removeCallbacks(this);
        if (ox7Var.p0) {
            ox7Var.p0 = false;
            ox7Var.invalidate(0, ox7Var.o0, ox7Var.getRight(), ox7Var.getBottom());
        }
        ox7Var.q0 = false;
    }

    @Override
    public final void run() {
        byte b = this.b;
        ox7 ox7Var = this.c;
        if (b != 1) {
            if (b == 2) {
                byte b2 = this.a;
                if (b2 != 1) {
                    if (b2 == 2) {
                        if (!ox7Var.q0) {
                            ox7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                        }
                        ox7Var.q0 = !ox7Var.q0;
                        ox7Var.invalidate(0, 0, ox7Var.getRight(), ox7Var.n0);
                        return;
                    }
                    return;
                }
                if (!ox7Var.p0) {
                    ox7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                ox7Var.p0 = !ox7Var.p0;
                ox7Var.invalidate(0, ox7Var.o0, ox7Var.getRight(), ox7Var.getBottom());
                return;
            }
            return;
        }
        byte b3 = this.a;
        if (b3 != 1) {
            if (b3 != 2) {
                return;
            }
            ox7Var.q0 = true;
            ox7Var.invalidate(0, 0, ox7Var.getRight(), ox7Var.n0);
            return;
        }
        ox7Var.p0 = true;
        ox7Var.invalidate(0, ox7Var.o0, ox7Var.getRight(), ox7Var.getBottom());
    }
}
