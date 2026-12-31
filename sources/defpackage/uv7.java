package defpackage;

import android.view.ViewConfiguration;
public final class uv7 implements Runnable {
    public byte a;
    public byte b;
    public final vv7 c;

    public uv7(vv7 vv7Var) {
        this.c = vv7Var;
    }

    public final void a() {
        this.b = (byte) 0;
        this.a = (byte) 0;
        vv7 vv7Var = this.c;
        vv7Var.removeCallbacks(this);
        if (vv7Var.s0) {
            vv7Var.s0 = false;
            vv7Var.invalidate(0, vv7Var.r0, vv7Var.getRight(), vv7Var.getBottom());
        }
        vv7Var.t0 = false;
    }

    @Override
    public final void run() {
        byte b = this.b;
        vv7 vv7Var = this.c;
        if (b != 1) {
            if (b == 2) {
                byte b2 = this.a;
                if (b2 != 1) {
                    if (b2 == 2) {
                        if (!vv7Var.t0) {
                            vv7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                        }
                        vv7Var.t0 = !vv7Var.t0;
                        vv7Var.invalidate(0, 0, vv7Var.getRight(), vv7Var.q0);
                        return;
                    }
                    return;
                }
                if (!vv7Var.s0) {
                    vv7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                vv7Var.s0 = !vv7Var.s0;
                vv7Var.invalidate(0, vv7Var.r0, vv7Var.getRight(), vv7Var.getBottom());
                return;
            }
            return;
        }
        byte b3 = this.a;
        if (b3 != 1) {
            if (b3 != 2) {
                return;
            }
            vv7Var.t0 = true;
            vv7Var.invalidate(0, 0, vv7Var.getRight(), vv7Var.q0);
            return;
        }
        vv7Var.s0 = true;
        vv7Var.invalidate(0, vv7Var.r0, vv7Var.getRight(), vv7Var.getBottom());
    }
}
