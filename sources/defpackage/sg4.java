package defpackage;

import android.graphics.Point;
public final class sg4 implements Runnable {
    public final byte a;
    public final vg4 b;
    public final int c;
    public final int d;

    public sg4(vg4 vg4Var, int i, int i2, byte b) {
        this.a = b;
        this.b = vg4Var;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                vg4 vg4Var = this.b;
                int i2 = this.c;
                int i3 = this.d;
                if (vg4Var.X != i2 || vg4Var.Y != i3) {
                    vg4Var.X = i2;
                    vg4Var.Y = i3;
                    int o = rha.o();
                    int i4 = 1920;
                    if (o != 1) {
                        if (o != 2) {
                            i4 = 720;
                        } else {
                            Point point = hm.q;
                            i4 = Math.min(1920, Math.max(point.x, point.y));
                        }
                    }
                    if (rha.o() == 0 && ((i = vg4Var.X) > 1280 || vg4Var.Y > 1280)) {
                        vg4Var.X = i / 2;
                        vg4Var.Y /= 2;
                    }
                    int i5 = vg4Var.X;
                    if (i5 > i4 || vg4Var.Y > i4) {
                        int i6 = vg4Var.Y;
                        if (i5 > i6) {
                            vg4Var.Y = (int) (i6 / (i4 / i5));
                            vg4Var.X = i4;
                        } else {
                            vg4Var.X = (int) (i5 / (i4 / i6));
                            vg4Var.Y = i4;
                        }
                    }
                    vg4Var.a0 = false;
                    vg4Var.d();
                    vg4Var.e0.run();
                    return;
                }
                return;
            case 1:
                vg4 vg4Var2 = this.b;
                int i7 = this.c;
                int i8 = this.d;
                vg4Var2.n = i7;
                vg4Var2.r = i8;
                return;
            default:
                vg4 vg4Var3 = this.b;
                int i9 = this.c;
                int i10 = this.d;
                ym0 ym0Var = vg4Var3.J;
                ym0Var.l = i9;
                ym0Var.m = i10;
                return;
        }
    }
}
