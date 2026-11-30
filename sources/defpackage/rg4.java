package defpackage;

import android.graphics.Point;
public final class rg4 implements Runnable {
    public final byte a;
    public final ug4 b;
    public final int c;
    public final int d;

    public rg4(ug4 ug4Var, int i, int i2, byte b) {
        this.a = b;
        this.b = ug4Var;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                ug4 ug4Var = this.b;
                int i2 = this.c;
                int i3 = this.d;
                if (ug4Var.X != i2 || ug4Var.Y != i3) {
                    ug4Var.X = i2;
                    ug4Var.Y = i3;
                    int o = qia.o();
                    int i4 = 1920;
                    if (o != 1) {
                        if (o != 2) {
                            i4 = 720;
                        } else {
                            Point point = hl.q;
                            i4 = Math.min(1920, Math.max(point.x, point.y));
                        }
                    }
                    if (qia.o() == 0 && ((i = ug4Var.X) > 1280 || ug4Var.Y > 1280)) {
                        ug4Var.X = i / 2;
                        ug4Var.Y /= 2;
                    }
                    int i5 = ug4Var.X;
                    if (i5 > i4 || ug4Var.Y > i4) {
                        int i6 = ug4Var.Y;
                        if (i5 > i6) {
                            ug4Var.Y = (int) (i6 / (i4 / i5));
                            ug4Var.X = i4;
                        } else {
                            ug4Var.X = (int) (i5 / (i4 / i6));
                            ug4Var.Y = i4;
                        }
                    }
                    ug4Var.a0 = false;
                    ug4Var.d();
                    ug4Var.e0.run();
                    return;
                }
                return;
            case 1:
                ug4 ug4Var2 = this.b;
                int i7 = this.c;
                int i8 = this.d;
                ug4Var2.n = i7;
                ug4Var2.r = i8;
                return;
            default:
                ug4 ug4Var3 = this.b;
                int i9 = this.c;
                int i10 = this.d;
                yl0 yl0Var = ug4Var3.J;
                yl0Var.l = i9;
                yl0Var.m = i10;
                return;
        }
    }
}
