package defpackage;

import org.telegram.messenger.MediaController;
public final class i30 implements Runnable {
    public final byte a;
    public final j30 b;

    public i30(j30 j30Var, byte b) {
        this.a = b;
        this.b = j30Var;
    }

    @Override
    public final void run() {
        long U;
        long j;
        float f;
        byte b = this.a;
        j30 j30Var = this.b;
        switch (b) {
            case 0:
                int i = j30Var.w + 1;
                j30Var.w = i;
                if (i == 1) {
                    e40 e40Var = j30Var.L;
                    e40Var.z2 = -1;
                    e40Var.A2 = MediaController.x().y0.b0;
                    j30Var.x = System.currentTimeMillis();
                    pm.i3(this, 2000L);
                    pm.h3(j30Var.I);
                    return;
                } else if (i == 2) {
                    pm.i3(this, 2000L);
                    return;
                } else {
                    return;
                }
            default:
                e40 e40Var2 = j30Var.L;
                bof bofVar = MediaController.x().m0;
                if (bofVar == null) {
                    U = 0;
                } else {
                    U = bofVar.U();
                }
                if (U != 0 && U != -9223372036854775807L) {
                    float f2 = e40Var2.A2;
                    long currentTimeMillis = System.currentTimeMillis();
                    long j2 = currentTimeMillis - j30Var.x;
                    j30Var.x = currentTimeMillis;
                    long j3 = currentTimeMillis - j30Var.y;
                    int i2 = j30Var.w;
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
                    e40Var2.A2 = f3;
                    z77 z77Var = MediaController.x().y0;
                    if (z77Var != null && z77Var.W3()) {
                        e40Var2.S0(z77Var, false);
                    }
                    if (e40Var2.z2 == -1 && j30Var.w > 0) {
                        if (j3 > 200 || e40Var2.A2 == 0.0f) {
                            j30Var.y = currentTimeMillis;
                            if (e40Var2.A2 == 0.0f) {
                                MediaController.x().f0(MediaController.x().y0, 0.0f);
                                bof bofVar2 = MediaController.x().m0;
                                if (bofVar2 != null) {
                                    bofVar2.f0();
                                }
                            } else {
                                MediaController.x().f0(MediaController.x().y0, f3);
                            }
                        }
                        if (j30Var.w > 0 && e40Var2.A2 > 0.0f) {
                            pm.i3(j30Var.I, 16L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                j30Var.x = System.currentTimeMillis();
                return;
        }
    }
}
