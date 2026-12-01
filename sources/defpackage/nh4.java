package defpackage;

import android.graphics.Point;
public final class nh4 implements Runnable {
    public final byte a;
    public final rh4 b;
    public final int c;
    public final int d;

    public nh4(rh4 rh4Var, int i, int i2, byte b) {
        this.a = b;
        this.b = rh4Var;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                rh4 rh4Var = this.b;
                int i2 = this.c;
                int i3 = this.d;
                if (rh4Var.X != i2 || rh4Var.Y != i3) {
                    rh4Var.X = i2;
                    rh4Var.Y = i3;
                    int o = vja.o();
                    int i4 = 1920;
                    if (o != 1) {
                        if (o != 2) {
                            i4 = 720;
                        } else {
                            Point point = gl.q;
                            i4 = Math.min(1920, Math.max(point.x, point.y));
                        }
                    }
                    if (vja.o() == 0 && ((i = rh4Var.X) > 1280 || rh4Var.Y > 1280)) {
                        rh4Var.X = i / 2;
                        rh4Var.Y /= 2;
                    }
                    int i5 = rh4Var.X;
                    if (i5 > i4 || rh4Var.Y > i4) {
                        int i6 = rh4Var.Y;
                        if (i5 > i6) {
                            rh4Var.Y = (int) (i6 / (i4 / i5));
                            rh4Var.X = i4;
                        } else {
                            rh4Var.X = (int) (i5 / (i4 / i6));
                            rh4Var.Y = i4;
                        }
                    }
                    rh4Var.a0 = false;
                    rh4Var.d();
                    rh4Var.e0.run();
                    return;
                }
                return;
            case 1:
                rh4 rh4Var2 = this.b;
                int i7 = this.c;
                int i8 = this.d;
                rh4Var2.n = i7;
                rh4Var2.r = i8;
                return;
            default:
                rh4 rh4Var3 = this.b;
                int i9 = this.c;
                int i10 = this.d;
                jm0 jm0Var = rh4Var3.J;
                jm0Var.l = i9;
                jm0Var.m = i10;
                return;
        }
    }
}
