package defpackage;

import android.graphics.Point;
public final class oj4 implements Runnable {
    public final byte a;
    public final sj4 b;
    public final int c;
    public final int d;

    public oj4(sj4 sj4Var, int i, int i2, byte b) {
        this.a = b;
        this.b = sj4Var;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                sj4 sj4Var = this.b;
                int i2 = this.c;
                int i3 = this.d;
                if (sj4Var.X != i2 || sj4Var.Y != i3) {
                    sj4Var.X = i2;
                    sj4Var.Y = i3;
                    int o = hoa.o();
                    int i4 = 1920;
                    if (o != 1) {
                        if (o != 2) {
                            i4 = 720;
                        } else {
                            Point point = bm.q;
                            i4 = Math.min(1920, Math.max(point.x, point.y));
                        }
                    }
                    if (hoa.o() == 0 && ((i = sj4Var.X) > 1280 || sj4Var.Y > 1280)) {
                        sj4Var.X = i / 2;
                        sj4Var.Y /= 2;
                    }
                    int i5 = sj4Var.X;
                    if (i5 > i4 || sj4Var.Y > i4) {
                        int i6 = sj4Var.Y;
                        if (i5 > i6) {
                            sj4Var.Y = (int) (i6 / (i4 / i5));
                            sj4Var.X = i4;
                        } else {
                            sj4Var.X = (int) (i5 / (i4 / i6));
                            sj4Var.Y = i4;
                        }
                    }
                    sj4Var.a0 = false;
                    sj4Var.d();
                    sj4Var.e0.run();
                    return;
                }
                return;
            case 1:
                sj4 sj4Var2 = this.b;
                int i7 = this.c;
                int i8 = this.d;
                sj4Var2.n = i7;
                sj4Var2.r = i8;
                return;
            default:
                sj4 sj4Var3 = this.b;
                int i9 = this.c;
                int i10 = this.d;
                hn0 hn0Var = sj4Var3.J;
                hn0Var.l = i9;
                hn0Var.m = i10;
                return;
        }
    }
}
