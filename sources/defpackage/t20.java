package defpackage;

import org.telegram.messenger.MediaController;
public final class t20 implements Runnable {
    public final byte a;
    public final u20 b;

    public t20(u20 u20Var, byte b) {
        this.a = b;
        this.b = u20Var;
    }

    @Override
    public final void run() {
        long U;
        long j;
        float f;
        byte b = this.a;
        u20 u20Var = this.b;
        switch (b) {
            case 0:
                int i = u20Var.w + 1;
                u20Var.w = i;
                if (i == 1) {
                    p30 p30Var = u20Var.I;
                    p30Var.w2 = -1;
                    p30Var.x2 = MediaController.y().v0.b0;
                    u20Var.x = System.currentTimeMillis();
                    bm.g3(this, 2000L);
                    bm.f3(u20Var.F);
                    return;
                } else if (i == 2) {
                    bm.g3(this, 2000L);
                    return;
                } else {
                    return;
                }
            default:
                p30 p30Var2 = u20Var.I;
                tpc tpcVar = MediaController.y().j0;
                if (tpcVar == null) {
                    U = 0;
                } else {
                    U = tpcVar.U();
                }
                if (U != 0 && U != -9223372036854775807L) {
                    float f2 = p30Var2.x2;
                    long currentTimeMillis = System.currentTimeMillis();
                    long j2 = currentTimeMillis - u20Var.x;
                    u20Var.x = currentTimeMillis;
                    long j3 = currentTimeMillis - u20Var.y;
                    int i2 = u20Var.w;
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
                    p30Var2.x2 = f3;
                    ab7 ab7Var = MediaController.y().v0;
                    if (ab7Var != null && ab7Var.K3()) {
                        p30Var2.R0(ab7Var, false);
                    }
                    if (p30Var2.w2 == -1 && u20Var.w > 0) {
                        if (j3 > 200 || p30Var2.x2 == 0.0f) {
                            u20Var.y = currentTimeMillis;
                            if (p30Var2.x2 == 0.0f) {
                                MediaController.y().f0(MediaController.y().v0, 0.0f);
                                tpc tpcVar2 = MediaController.y().j0;
                                if (tpcVar2 != null) {
                                    tpcVar2.f0();
                                }
                            } else {
                                MediaController.y().f0(MediaController.y().v0, f3);
                            }
                        }
                        if (u20Var.w > 0 && p30Var2.x2 > 0.0f) {
                            bm.g3(u20Var.F, 16L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                u20Var.x = System.currentTimeMillis();
                return;
        }
    }
}
