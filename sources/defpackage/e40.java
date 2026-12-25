package defpackage;

import org.telegram.messenger.MediaController;
public final class e40 implements Runnable {
    public final byte a;
    public final f40 b;

    public e40(f40 f40Var, byte b) {
        this.a = b;
        this.b = f40Var;
    }

    @Override
    public final void run() {
        long U;
        long j;
        float f;
        byte b = this.a;
        f40 f40Var = this.b;
        switch (b) {
            case 0:
                int i = f40Var.w + 1;
                f40Var.w = i;
                if (i == 1) {
                    a50 a50Var = f40Var.L;
                    a50Var.z2 = -1;
                    a50Var.A2 = MediaController.x().y0.b0;
                    f40Var.x = System.currentTimeMillis();
                    cn.h3(this, 2000L);
                    cn.g3(f40Var.I);
                    return;
                } else if (i == 2) {
                    cn.h3(this, 2000L);
                    return;
                } else {
                    return;
                }
            default:
                a50 a50Var2 = f40Var.L;
                a1d a1dVar = MediaController.x().m0;
                if (a1dVar == null) {
                    U = 0;
                } else {
                    U = a1dVar.U();
                }
                if (U != 0 && U != -9223372036854775807L) {
                    float f2 = a50Var2.A2;
                    long currentTimeMillis = System.currentTimeMillis();
                    long j2 = currentTimeMillis - f40Var.x;
                    f40Var.x = currentTimeMillis;
                    long j3 = currentTimeMillis - f40Var.y;
                    int i2 = f40Var.w;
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
                    a50Var2.A2 = f3;
                    qh7 qh7Var = MediaController.x().y0;
                    if (qh7Var != null && qh7Var.U3()) {
                        a50Var2.S0(qh7Var, false);
                    }
                    if (a50Var2.z2 == -1 && f40Var.w > 0) {
                        if (j3 > 200 || a50Var2.A2 == 0.0f) {
                            f40Var.y = currentTimeMillis;
                            if (a50Var2.A2 == 0.0f) {
                                MediaController.x().f0(MediaController.x().y0, 0.0f);
                                a1d a1dVar2 = MediaController.x().m0;
                                if (a1dVar2 != null) {
                                    a1dVar2.f0();
                                }
                            } else {
                                MediaController.x().f0(MediaController.x().y0, f3);
                            }
                        }
                        if (f40Var.w > 0 && a50Var2.A2 > 0.0f) {
                            cn.h3(f40Var.I, 16L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                f40Var.x = System.currentTimeMillis();
                return;
        }
    }
}
