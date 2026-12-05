package defpackage;

import org.telegram.messenger.MediaController;
public final class k20 implements Runnable {
    public final byte a;
    public final l20 b;

    public k20(l20 l20Var, byte b) {
        this.a = b;
        this.b = l20Var;
    }

    @Override
    public final void run() {
        long U;
        long j;
        float f;
        byte b = this.a;
        l20 l20Var = this.b;
        switch (b) {
            case 0:
                int i = l20Var.w + 1;
                l20Var.w = i;
                if (i == 1) {
                    g30 g30Var = l20Var.I;
                    g30Var.w2 = -1;
                    g30Var.x2 = MediaController.z().v0.b0;
                    l20Var.x = System.currentTimeMillis();
                    pl.f3(this, 2000L);
                    pl.e3(l20Var.F);
                    return;
                } else if (i == 2) {
                    pl.f3(this, 2000L);
                    return;
                } else {
                    return;
                }
            default:
                g30 g30Var2 = l20Var.I;
                bnc bncVar = MediaController.z().j0;
                if (bncVar == null) {
                    U = 0;
                } else {
                    U = bncVar.U();
                }
                if (U != 0 && U != -9223372036854775807L) {
                    float f2 = g30Var2.x2;
                    long currentTimeMillis = System.currentTimeMillis();
                    long j2 = currentTimeMillis - l20Var.x;
                    l20Var.x = currentTimeMillis;
                    long j3 = currentTimeMillis - l20Var.y;
                    int i2 = l20Var.w;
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
                    g30Var2.x2 = f3;
                    e97 e97Var = MediaController.z().v0;
                    if (e97Var != null && e97Var.J3()) {
                        g30Var2.R0(e97Var, false);
                    }
                    if (g30Var2.w2 == -1 && l20Var.w > 0) {
                        if (j3 > 200 || g30Var2.x2 == 0.0f) {
                            l20Var.y = currentTimeMillis;
                            if (g30Var2.x2 == 0.0f) {
                                MediaController.z().k0(MediaController.z().v0, 0.0f);
                                bnc bncVar2 = MediaController.z().j0;
                                if (bncVar2 != null) {
                                    bncVar2.f0();
                                }
                            } else {
                                MediaController.z().k0(MediaController.z().v0, f3);
                            }
                        }
                        if (l20Var.w > 0 && g30Var2.x2 > 0.0f) {
                            pl.f3(l20Var.F, 16L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                l20Var.x = System.currentTimeMillis();
                return;
        }
    }
}
