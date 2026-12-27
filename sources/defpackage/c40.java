package defpackage;

import org.telegram.messenger.MediaController;
public final class c40 implements Runnable {
    public final byte a;
    public final d40 b;

    public c40(d40 d40Var, byte b) {
        this.a = b;
        this.b = d40Var;
    }

    @Override
    public final void run() {
        long U;
        long j;
        float f;
        byte b = this.a;
        d40 d40Var = this.b;
        switch (b) {
            case 0:
                int i = d40Var.w + 1;
                d40Var.w = i;
                if (i == 1) {
                    y40 y40Var = d40Var.L;
                    y40Var.z2 = -1;
                    y40Var.A2 = MediaController.x().y0.b0;
                    d40Var.x = System.currentTimeMillis();
                    an.i3(this, 2000L);
                    an.h3(d40Var.I);
                    return;
                } else if (i == 2) {
                    an.i3(this, 2000L);
                    return;
                } else {
                    return;
                }
            default:
                y40 y40Var2 = d40Var.L;
                rle rleVar = MediaController.x().m0;
                if (rleVar == null) {
                    U = 0;
                } else {
                    U = rleVar.U();
                }
                if (U != 0 && U != -9223372036854775807L) {
                    float f2 = y40Var2.A2;
                    long currentTimeMillis = System.currentTimeMillis();
                    long j2 = currentTimeMillis - d40Var.x;
                    d40Var.x = currentTimeMillis;
                    long j3 = currentTimeMillis - d40Var.y;
                    int i2 = d40Var.w;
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
                    y40Var2.A2 = f3;
                    vh7 vh7Var = MediaController.x().y0;
                    if (vh7Var != null && vh7Var.U3()) {
                        y40Var2.S0(vh7Var, false);
                    }
                    if (y40Var2.z2 == -1 && d40Var.w > 0) {
                        if (j3 > 200 || y40Var2.A2 == 0.0f) {
                            d40Var.y = currentTimeMillis;
                            if (y40Var2.A2 == 0.0f) {
                                MediaController.x().f0(MediaController.x().y0, 0.0f);
                                rle rleVar2 = MediaController.x().m0;
                                if (rleVar2 != null) {
                                    rleVar2.f0();
                                }
                            } else {
                                MediaController.x().f0(MediaController.x().y0, f3);
                            }
                        }
                        if (d40Var.w > 0 && y40Var2.A2 > 0.0f) {
                            an.i3(d40Var.I, 16L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                d40Var.x = System.currentTimeMillis();
                return;
        }
    }
}
