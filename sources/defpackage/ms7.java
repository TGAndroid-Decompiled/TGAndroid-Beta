package defpackage;

import android.view.ViewConfiguration;
public final class ms7 implements Runnable {
    public byte a;
    public byte b;
    public final ns7 c;

    public ms7(ns7 ns7Var) {
        this.c = ns7Var;
    }

    public final void a() {
        this.b = (byte) 0;
        this.a = (byte) 0;
        ns7 ns7Var = this.c;
        ns7Var.removeCallbacks(this);
        if (ns7Var.p0) {
            ns7Var.p0 = false;
            ns7Var.invalidate(0, ns7Var.o0, ns7Var.getRight(), ns7Var.getBottom());
        }
        ns7Var.q0 = false;
    }

    @Override
    public final void run() {
        byte b = this.b;
        ns7 ns7Var = this.c;
        if (b != 1) {
            if (b == 2) {
                byte b2 = this.a;
                if (b2 != 1) {
                    if (b2 == 2) {
                        if (!ns7Var.q0) {
                            ns7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                        }
                        ns7Var.q0 = !ns7Var.q0;
                        ns7Var.invalidate(0, 0, ns7Var.getRight(), ns7Var.n0);
                        return;
                    }
                    return;
                }
                if (!ns7Var.p0) {
                    ns7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                ns7Var.p0 = !ns7Var.p0;
                ns7Var.invalidate(0, ns7Var.o0, ns7Var.getRight(), ns7Var.getBottom());
                return;
            }
            return;
        }
        byte b3 = this.a;
        if (b3 != 1) {
            if (b3 != 2) {
                return;
            }
            ns7Var.q0 = true;
            ns7Var.invalidate(0, 0, ns7Var.getRight(), ns7Var.n0);
            return;
        }
        ns7Var.p0 = true;
        ns7Var.invalidate(0, ns7Var.o0, ns7Var.getRight(), ns7Var.getBottom());
    }
}
