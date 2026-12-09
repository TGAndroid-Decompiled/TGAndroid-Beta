package defpackage;

import org.telegram.messenger.MediaController;
public final class u20 implements Runnable {
    public final byte a;
    public final v20 b;

    public u20(v20 v20Var, byte b) {
        this.a = b;
        this.b = v20Var;
    }

    @Override
    public final void run() {
        long U;
        long j;
        float f;
        byte b = this.a;
        v20 v20Var = this.b;
        switch (b) {
            case 0:
                int i = v20Var.w + 1;
                v20Var.w = i;
                if (i == 1) {
                    q30 q30Var = v20Var.I;
                    q30Var.w2 = -1;
                    q30Var.x2 = MediaController.z().v0.b0;
                    v20Var.x = System.currentTimeMillis();
                    bm.g3(this, 2000L);
                    bm.f3(v20Var.F);
                    return;
                } else if (i == 2) {
                    bm.g3(this, 2000L);
                    return;
                } else {
                    return;
                }
            default:
                q30 q30Var2 = v20Var.I;
                doc docVar = MediaController.z().j0;
                if (docVar == null) {
                    U = 0;
                } else {
                    U = docVar.U();
                }
                if (U != 0 && U != -9223372036854775807L) {
                    float f2 = q30Var2.x2;
                    long currentTimeMillis = System.currentTimeMillis();
                    long j2 = currentTimeMillis - v20Var.x;
                    v20Var.x = currentTimeMillis;
                    long j3 = currentTimeMillis - v20Var.y;
                    int i2 = v20Var.w;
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
                    q30Var2.x2 = f3;
                    pa7 pa7Var = MediaController.z().v0;
                    if (pa7Var != null && pa7Var.J3()) {
                        q30Var2.R0(pa7Var, false);
                    }
                    if (q30Var2.w2 == -1 && v20Var.w > 0) {
                        if (j3 > 200 || q30Var2.x2 == 0.0f) {
                            v20Var.y = currentTimeMillis;
                            if (q30Var2.x2 == 0.0f) {
                                MediaController.z().k0(MediaController.z().v0, 0.0f);
                                doc docVar2 = MediaController.z().j0;
                                if (docVar2 != null) {
                                    docVar2.f0();
                                }
                            } else {
                                MediaController.z().k0(MediaController.z().v0, f3);
                            }
                        }
                        if (v20Var.w > 0 && q30Var2.x2 > 0.0f) {
                            bm.g3(v20Var.F, 16L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                v20Var.x = System.currentTimeMillis();
                return;
        }
    }
}
