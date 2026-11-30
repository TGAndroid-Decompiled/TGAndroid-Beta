package defpackage;

import android.graphics.Point;
public final class lg4 implements Runnable {
    public final byte a;
    public final og4 b;
    public final int c;
    public final int d;

    public lg4(og4 og4Var, int i, int i2, byte b) {
        this.a = b;
        this.b = og4Var;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                og4 og4Var = this.b;
                int i2 = this.c;
                int i3 = this.d;
                if (og4Var.X != i2 || og4Var.Y != i3) {
                    og4Var.X = i2;
                    og4Var.Y = i3;
                    int o = kha.o();
                    int i4 = 1920;
                    if (o != 1) {
                        if (o != 2) {
                            i4 = 720;
                        } else {
                            Point point = gl.q;
                            i4 = Math.min(1920, Math.max(point.x, point.y));
                        }
                    }
                    if (kha.o() == 0 && ((i = og4Var.X) > 1280 || og4Var.Y > 1280)) {
                        og4Var.X = i / 2;
                        og4Var.Y /= 2;
                    }
                    int i5 = og4Var.X;
                    if (i5 > i4 || og4Var.Y > i4) {
                        int i6 = og4Var.Y;
                        if (i5 > i6) {
                            og4Var.Y = (int) (i6 / (i4 / i5));
                            og4Var.X = i4;
                        } else {
                            og4Var.X = (int) (i5 / (i4 / i6));
                            og4Var.Y = i4;
                        }
                    }
                    og4Var.a0 = false;
                    og4Var.d();
                    og4Var.e0.run();
                    return;
                }
                return;
            case 1:
                og4 og4Var2 = this.b;
                int i7 = this.c;
                int i8 = this.d;
                og4Var2.n = i7;
                og4Var2.r = i8;
                return;
            default:
                og4 og4Var3 = this.b;
                int i9 = this.c;
                int i10 = this.d;
                yl0 yl0Var = og4Var3.J;
                yl0Var.l = i9;
                yl0Var.m = i10;
                return;
        }
    }
}
