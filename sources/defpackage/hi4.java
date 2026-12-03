package defpackage;

import android.graphics.Point;
public final class hi4 implements Runnable {
    public final byte a;
    public final li4 b;
    public final int c;
    public final int d;

    public hi4(li4 li4Var, int i, int i2, byte b) {
        this.a = b;
        this.b = li4Var;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                li4 li4Var = this.b;
                int i2 = this.c;
                int i3 = this.d;
                if (li4Var.X != i2 || li4Var.Y != i3) {
                    li4Var.X = i2;
                    li4Var.Y = i3;
                    int o = lka.o();
                    int i4 = 1920;
                    if (o != 1) {
                        if (o != 2) {
                            i4 = 720;
                        } else {
                            Point point = ol.q;
                            i4 = Math.min(1920, Math.max(point.x, point.y));
                        }
                    }
                    if (lka.o() == 0 && ((i = li4Var.X) > 1280 || li4Var.Y > 1280)) {
                        li4Var.X = i / 2;
                        li4Var.Y /= 2;
                    }
                    int i5 = li4Var.X;
                    if (i5 > i4 || li4Var.Y > i4) {
                        int i6 = li4Var.Y;
                        if (i5 > i6) {
                            li4Var.Y = (int) (i6 / (i4 / i5));
                            li4Var.X = i4;
                        } else {
                            li4Var.X = (int) (i5 / (i4 / i6));
                            li4Var.Y = i4;
                        }
                    }
                    li4Var.a0 = false;
                    li4Var.d();
                    li4Var.e0.run();
                    return;
                }
                return;
            case 1:
                li4 li4Var2 = this.b;
                int i7 = this.c;
                int i8 = this.d;
                li4Var2.n = i7;
                li4Var2.r = i8;
                return;
            default:
                li4 li4Var3 = this.b;
                int i9 = this.c;
                int i10 = this.d;
                vm0 vm0Var = li4Var3.J;
                vm0Var.l = i9;
                vm0Var.m = i10;
                return;
        }
    }
}
