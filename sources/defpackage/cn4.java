package defpackage;

import android.graphics.Point;
public final class cn4 implements Runnable {
    public final byte a;
    public final gn4 b;
    public final int c;
    public final int d;

    public cn4(gn4 gn4Var, int i, int i2, byte b) {
        this.a = b;
        this.b = gn4Var;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                gn4 gn4Var = this.b;
                int i2 = this.c;
                int i3 = this.d;
                if (gn4Var.a0 != i2 || gn4Var.b0 != i3) {
                    gn4Var.a0 = i2;
                    gn4Var.b0 = i3;
                    int o = hwa.o();
                    int i4 = 1920;
                    if (o != 1) {
                        if (o != 2) {
                            i4 = 720;
                        } else {
                            Point point = cm.q;
                            i4 = Math.min(1920, Math.max(point.x, point.y));
                        }
                    }
                    if (hwa.o() == 0 && ((i = gn4Var.a0) > 1280 || gn4Var.b0 > 1280)) {
                        gn4Var.a0 = i / 2;
                        gn4Var.b0 /= 2;
                    }
                    int i5 = gn4Var.a0;
                    if (i5 > i4 || gn4Var.b0 > i4) {
                        int i6 = gn4Var.b0;
                        if (i5 > i6) {
                            gn4Var.b0 = (int) (i6 / (i4 / i5));
                            gn4Var.a0 = i4;
                        } else {
                            gn4Var.a0 = (int) (i5 / (i4 / i6));
                            gn4Var.b0 = i4;
                        }
                    }
                    gn4Var.d0 = false;
                    gn4Var.d();
                    gn4Var.h0.run();
                    return;
                }
                return;
            case 1:
                gn4 gn4Var2 = this.b;
                int i7 = this.c;
                int i8 = this.d;
                gn4Var2.n = i7;
                gn4Var2.r = i8;
                return;
            default:
                gn4 gn4Var3 = this.b;
                int i9 = this.c;
                int i10 = this.d;
                yn0 yn0Var = gn4Var3.M;
                yn0Var.l = i9;
                yn0Var.m = i10;
                return;
        }
    }
}
