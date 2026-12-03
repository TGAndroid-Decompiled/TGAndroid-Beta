package defpackage;

import org.telegram.messenger.MediaController;
public final class j20 implements Runnable {
    public final byte a;
    public final k20 b;

    public j20(k20 k20Var, byte b) {
        this.a = b;
        this.b = k20Var;
    }

    @Override
    public final void run() {
        long U;
        long j;
        float f;
        byte b = this.a;
        k20 k20Var = this.b;
        switch (b) {
            case 0:
                int i = k20Var.w + 1;
                k20Var.w = i;
                if (i == 1) {
                    f30 f30Var = k20Var.I;
                    f30Var.w2 = -1;
                    f30Var.x2 = MediaController.y().v0.b0;
                    k20Var.x = System.currentTimeMillis();
                    ol.e3(this, 2000L);
                    ol.d3(k20Var.F);
                    return;
                } else if (i == 2) {
                    ol.e3(this, 2000L);
                    return;
                } else {
                    return;
                }
            default:
                f30 f30Var2 = k20Var.I;
                llc llcVar = MediaController.y().j0;
                if (llcVar == null) {
                    U = 0;
                } else {
                    U = llcVar.U();
                }
                if (U != 0 && U != -9223372036854775807L) {
                    float f2 = f30Var2.x2;
                    long currentTimeMillis = System.currentTimeMillis();
                    long j2 = currentTimeMillis - k20Var.x;
                    k20Var.x = currentTimeMillis;
                    long j3 = currentTimeMillis - k20Var.y;
                    int i2 = k20Var.w;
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
                    f30Var2.x2 = f3;
                    s87 s87Var = MediaController.y().v0;
                    if (s87Var != null && s87Var.I3()) {
                        f30Var2.R0(s87Var, false);
                    }
                    if (f30Var2.w2 == -1 && k20Var.w > 0) {
                        if (j3 > 200 || f30Var2.x2 == 0.0f) {
                            k20Var.y = currentTimeMillis;
                            if (f30Var2.x2 == 0.0f) {
                                MediaController.y().j0(MediaController.y().v0, 0.0f);
                                llc llcVar2 = MediaController.y().j0;
                                if (llcVar2 != null) {
                                    llcVar2.f0();
                                }
                            } else {
                                MediaController.y().j0(MediaController.y().v0, f3);
                            }
                        }
                        if (k20Var.w > 0 && f30Var2.x2 > 0.0f) {
                            ol.e3(k20Var.F, 16L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                k20Var.x = System.currentTimeMillis();
                return;
        }
    }
}
