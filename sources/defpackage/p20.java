package defpackage;

import org.telegram.messenger.MediaController;
public final class p20 implements Runnable {
    public final byte a;
    public final q20 b;

    public p20(q20 q20Var, byte b) {
        this.a = b;
        this.b = q20Var;
    }

    @Override
    public final void run() {
        long U;
        long j;
        float f;
        byte b = this.a;
        q20 q20Var = this.b;
        switch (b) {
            case 0:
                int i = q20Var.w + 1;
                q20Var.w = i;
                if (i == 1) {
                    l30 l30Var = q20Var.I;
                    l30Var.w2 = -1;
                    l30Var.x2 = MediaController.z().v0.b0;
                    q20Var.x = System.currentTimeMillis();
                    ul.f3(this, 2000L);
                    ul.e3(q20Var.F);
                    return;
                } else if (i == 2) {
                    ul.f3(this, 2000L);
                    return;
                } else {
                    return;
                }
            default:
                l30 l30Var2 = q20Var.I;
                inc incVar = MediaController.z().j0;
                if (incVar == null) {
                    U = 0;
                } else {
                    U = incVar.U();
                }
                if (U != 0 && U != -9223372036854775807L) {
                    float f2 = l30Var2.x2;
                    long currentTimeMillis = System.currentTimeMillis();
                    long j2 = currentTimeMillis - q20Var.x;
                    q20Var.x = currentTimeMillis;
                    long j3 = currentTimeMillis - q20Var.y;
                    int i2 = q20Var.w;
                    if (i2 == 1) {
                        j = 3;
                    } else if (i2 == 2) {
                        j = 6;
                    } else {
                        j = 12;
                    }
                    long j4 = j2 * j;
                    float f3 = ((f2 * f) - ((float) j4)) / ((float) U);
                    if (f3 < 0.0f) {
                        f3 = 0.0f;
                    }
                    l30Var2.x2 = f3;
                    k97 k97Var = MediaController.z().v0;
                    if (k97Var != null && k97Var.J3()) {
                        l30Var2.R0(k97Var, false);
                    }
                    if (l30Var2.w2 == -1 && q20Var.w > 0) {
                        if (j3 > 200 || l30Var2.x2 == 0.0f) {
                            q20Var.y = currentTimeMillis;
                            if (l30Var2.x2 == 0.0f) {
                                MediaController.z().k0(MediaController.z().v0, 0.0f);
                                inc incVar2 = MediaController.z().j0;
                                if (incVar2 != null) {
                                    incVar2.f0();
                                }
                            } else {
                                MediaController.z().k0(MediaController.z().v0, f3);
                            }
                        }
                        if (q20Var.w > 0 && l30Var2.x2 > 0.0f) {
                            ul.f3(q20Var.F, 16L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                q20Var.x = System.currentTimeMillis();
                return;
        }
    }
}
