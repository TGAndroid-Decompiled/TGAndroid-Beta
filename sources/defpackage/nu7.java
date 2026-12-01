package defpackage;

import android.view.ViewConfiguration;
public final class nu7 implements Runnable {
    public byte a;
    public byte b;
    public final ou7 c;

    public nu7(ou7 ou7Var) {
        this.c = ou7Var;
    }

    public final void a() {
        this.b = (byte) 0;
        this.a = (byte) 0;
        ou7 ou7Var = this.c;
        ou7Var.removeCallbacks(this);
        if (ou7Var.p0) {
            ou7Var.p0 = false;
            ou7Var.invalidate(0, ou7Var.o0, ou7Var.getRight(), ou7Var.getBottom());
        }
        ou7Var.q0 = false;
    }

    @Override
    public final void run() {
        byte b = this.b;
        ou7 ou7Var = this.c;
        if (b != 1) {
            if (b == 2) {
                byte b2 = this.a;
                if (b2 != 1) {
                    if (b2 == 2) {
                        if (!ou7Var.q0) {
                            ou7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                        }
                        ou7Var.q0 = !ou7Var.q0;
                        ou7Var.invalidate(0, 0, ou7Var.getRight(), ou7Var.n0);
                        return;
                    }
                    return;
                }
                if (!ou7Var.p0) {
                    ou7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                ou7Var.p0 = !ou7Var.p0;
                ou7Var.invalidate(0, ou7Var.o0, ou7Var.getRight(), ou7Var.getBottom());
                return;
            }
            return;
        }
        byte b3 = this.a;
        if (b3 != 1) {
            if (b3 != 2) {
                return;
            }
            ou7Var.q0 = true;
            ou7Var.invalidate(0, 0, ou7Var.getRight(), ou7Var.n0);
            return;
        }
        ou7Var.p0 = true;
        ou7Var.invalidate(0, ou7Var.o0, ou7Var.getRight(), ou7Var.getBottom());
    }
}
