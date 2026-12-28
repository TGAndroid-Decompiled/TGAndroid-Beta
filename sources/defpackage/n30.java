package defpackage;

import org.telegram.messenger.MediaController;
public final class n30 implements Runnable {
    public final byte a;
    public final o30 b;

    public n30(o30 o30Var, byte b) {
        this.a = b;
        this.b = o30Var;
    }

    @Override
    public final void run() {
        long U;
        long j;
        float f;
        byte b = this.a;
        o30 o30Var = this.b;
        switch (b) {
            case 0:
                int i = o30Var.w + 1;
                o30Var.w = i;
                if (i == 1) {
                    j40 j40Var = o30Var.L;
                    j40Var.z2 = -1;
                    j40Var.A2 = MediaController.x().y0.b0;
                    o30Var.x = System.currentTimeMillis();
                    nm.i3(this, 2000L);
                    nm.h3(o30Var.I);
                    return;
                } else if (i == 2) {
                    nm.i3(this, 2000L);
                    return;
                } else {
                    return;
                }
            default:
                j40 j40Var2 = o30Var.L;
                ccf ccfVar = MediaController.x().m0;
                if (ccfVar == null) {
                    U = 0;
                } else {
                    U = ccfVar.U();
                }
                if (U != 0 && U != -9223372036854775807L) {
                    float f2 = j40Var2.A2;
                    long currentTimeMillis = System.currentTimeMillis();
                    long j2 = currentTimeMillis - o30Var.x;
                    o30Var.x = currentTimeMillis;
                    long j3 = currentTimeMillis - o30Var.y;
                    int i2 = o30Var.w;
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
                    j40Var2.A2 = f3;
                    xa7 xa7Var = MediaController.x().y0;
                    if (xa7Var != null && xa7Var.V3()) {
                        j40Var2.S0(xa7Var, false);
                    }
                    if (j40Var2.z2 == -1 && o30Var.w > 0) {
                        if (j3 > 200 || j40Var2.A2 == 0.0f) {
                            o30Var.y = currentTimeMillis;
                            if (j40Var2.A2 == 0.0f) {
                                MediaController.x().f0(MediaController.x().y0, 0.0f);
                                ccf ccfVar2 = MediaController.x().m0;
                                if (ccfVar2 != null) {
                                    ccfVar2.f0();
                                }
                            } else {
                                MediaController.x().f0(MediaController.x().y0, f3);
                            }
                        }
                        if (o30Var.w > 0 && j40Var2.A2 > 0.0f) {
                            nm.i3(o30Var.I, 16L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                o30Var.x = System.currentTimeMillis();
                return;
        }
    }
}
