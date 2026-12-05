package defpackage;

import android.view.ViewConfiguration;
public final class ow7 implements Runnable {
    public byte a;
    public byte b;
    public final pw7 c;

    public ow7(pw7 pw7Var) {
        this.c = pw7Var;
    }

    public final void a() {
        this.b = (byte) 0;
        this.a = (byte) 0;
        pw7 pw7Var = this.c;
        pw7Var.removeCallbacks(this);
        if (pw7Var.p0) {
            pw7Var.p0 = false;
            pw7Var.invalidate(0, pw7Var.o0, pw7Var.getRight(), pw7Var.getBottom());
        }
        pw7Var.q0 = false;
    }

    @Override
    public final void run() {
        byte b = this.b;
        pw7 pw7Var = this.c;
        if (b != 1) {
            if (b == 2) {
                byte b2 = this.a;
                if (b2 != 1) {
                    if (b2 == 2) {
                        if (!pw7Var.q0) {
                            pw7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                        }
                        pw7Var.q0 = !pw7Var.q0;
                        pw7Var.invalidate(0, 0, pw7Var.getRight(), pw7Var.n0);
                        return;
                    }
                    return;
                }
                if (!pw7Var.p0) {
                    pw7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                pw7Var.p0 = !pw7Var.p0;
                pw7Var.invalidate(0, pw7Var.o0, pw7Var.getRight(), pw7Var.getBottom());
                return;
            }
            return;
        }
        byte b3 = this.a;
        if (b3 != 1) {
            if (b3 != 2) {
                return;
            }
            pw7Var.q0 = true;
            pw7Var.invalidate(0, 0, pw7Var.getRight(), pw7Var.n0);
            return;
        }
        pw7Var.p0 = true;
        pw7Var.invalidate(0, pw7Var.o0, pw7Var.getRight(), pw7Var.getBottom());
    }
}
