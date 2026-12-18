package defpackage;

import org.telegram.messenger.MediaController;
public final class d30 implements Runnable {
    public final byte a;
    public final e30 b;

    public d30(e30 e30Var, byte b) {
        this.a = b;
        this.b = e30Var;
    }

    @Override
    public final void run() {
        long U;
        long j;
        float f;
        byte b = this.a;
        e30 e30Var = this.b;
        switch (b) {
            case 0:
                int i = e30Var.w + 1;
                e30Var.w = i;
                if (i == 1) {
                    z30 z30Var = e30Var.L;
                    z30Var.z2 = -1;
                    z30Var.A2 = MediaController.x().y0.b0;
                    e30Var.x = System.currentTimeMillis();
                    cm.g3(this, 2000L);
                    cm.f3(e30Var.I);
                    return;
                } else if (i == 2) {
                    cm.g3(this, 2000L);
                    return;
                } else {
                    return;
                }
            default:
                z30 z30Var2 = e30Var.L;
                b0d b0dVar = MediaController.x().m0;
                if (b0dVar == null) {
                    U = 0;
                } else {
                    U = b0dVar.U();
                }
                if (U != 0 && U != -9223372036854775807L) {
                    float f2 = z30Var2.A2;
                    long currentTimeMillis = System.currentTimeMillis();
                    long j2 = currentTimeMillis - e30Var.x;
                    e30Var.x = currentTimeMillis;
                    long j3 = currentTimeMillis - e30Var.y;
                    int i2 = e30Var.w;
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
                    z30Var2.A2 = f3;
                    ug7 ug7Var = MediaController.x().y0;
                    if (ug7Var != null && ug7Var.N3()) {
                        z30Var2.R0(ug7Var, false);
                    }
                    if (z30Var2.z2 == -1 && e30Var.w > 0) {
                        if (j3 > 200 || z30Var2.A2 == 0.0f) {
                            e30Var.y = currentTimeMillis;
                            if (z30Var2.A2 == 0.0f) {
                                MediaController.x().f0(MediaController.x().y0, 0.0f);
                                b0d b0dVar2 = MediaController.x().m0;
                                if (b0dVar2 != null) {
                                    b0dVar2.f0();
                                }
                            } else {
                                MediaController.x().f0(MediaController.x().y0, f3);
                            }
                        }
                        if (e30Var.w > 0 && z30Var2.A2 > 0.0f) {
                            cm.g3(e30Var.I, 16L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                e30Var.x = System.currentTimeMillis();
                return;
        }
    }
}
