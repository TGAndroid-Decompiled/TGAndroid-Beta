package defpackage;

import android.graphics.Point;
public final class ii4 implements Runnable {
    public final byte a;
    public final mi4 b;
    public final int c;
    public final int d;

    public ii4(mi4 mi4Var, int i, int i2, byte b) {
        this.a = b;
        this.b = mi4Var;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                mi4 mi4Var = this.b;
                int i2 = this.c;
                int i3 = this.d;
                if (mi4Var.X != i2 || mi4Var.Y != i3) {
                    mi4Var.X = i2;
                    mi4Var.Y = i3;
                    int o = mka.o();
                    int i4 = 1920;
                    if (o != 1) {
                        if (o != 2) {
                            i4 = 720;
                        } else {
                            Point point = pl.q;
                            i4 = Math.min(1920, Math.max(point.x, point.y));
                        }
                    }
                    if (mka.o() == 0 && ((i = mi4Var.X) > 1280 || mi4Var.Y > 1280)) {
                        mi4Var.X = i / 2;
                        mi4Var.Y /= 2;
                    }
                    int i5 = mi4Var.X;
                    if (i5 > i4 || mi4Var.Y > i4) {
                        int i6 = mi4Var.Y;
                        if (i5 > i6) {
                            mi4Var.Y = (int) (i6 / (i4 / i5));
                            mi4Var.X = i4;
                        } else {
                            mi4Var.X = (int) (i5 / (i4 / i6));
                            mi4Var.Y = i4;
                        }
                    }
                    mi4Var.a0 = false;
                    mi4Var.d();
                    mi4Var.e0.run();
                    return;
                }
                return;
            case 1:
                mi4 mi4Var2 = this.b;
                int i7 = this.c;
                int i8 = this.d;
                mi4Var2.n = i7;
                mi4Var2.r = i8;
                return;
            default:
                mi4 mi4Var3 = this.b;
                int i9 = this.c;
                int i10 = this.d;
                wm0 wm0Var = mi4Var3.J;
                wm0Var.l = i9;
                wm0Var.m = i10;
                return;
        }
    }
}
