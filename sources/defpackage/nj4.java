package defpackage;

import android.graphics.Point;
public final class nj4 implements Runnable {
    public final byte a;
    public final rj4 b;
    public final int c;
    public final int d;

    public nj4(rj4 rj4Var, int i, int i2, byte b) {
        this.a = b;
        this.b = rj4Var;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                rj4 rj4Var = this.b;
                int i2 = this.c;
                int i3 = this.d;
                if (rj4Var.X != i2 || rj4Var.Y != i3) {
                    rj4Var.X = i2;
                    rj4Var.Y = i3;
                    int o = goa.o();
                    int i4 = 1920;
                    if (o != 1) {
                        if (o != 2) {
                            i4 = 720;
                        } else {
                            Point point = bm.q;
                            i4 = Math.min(1920, Math.max(point.x, point.y));
                        }
                    }
                    if (goa.o() == 0 && ((i = rj4Var.X) > 1280 || rj4Var.Y > 1280)) {
                        rj4Var.X = i / 2;
                        rj4Var.Y /= 2;
                    }
                    int i5 = rj4Var.X;
                    if (i5 > i4 || rj4Var.Y > i4) {
                        int i6 = rj4Var.Y;
                        if (i5 > i6) {
                            rj4Var.Y = (int) (i6 / (i4 / i5));
                            rj4Var.X = i4;
                        } else {
                            rj4Var.X = (int) (i5 / (i4 / i6));
                            rj4Var.Y = i4;
                        }
                    }
                    rj4Var.a0 = false;
                    rj4Var.d();
                    rj4Var.e0.run();
                    return;
                }
                return;
            case 1:
                rj4 rj4Var2 = this.b;
                int i7 = this.c;
                int i8 = this.d;
                rj4Var2.n = i7;
                rj4Var2.r = i8;
                return;
            default:
                rj4 rj4Var3 = this.b;
                int i9 = this.c;
                int i10 = this.d;
                hn0 hn0Var = rj4Var3.J;
                hn0Var.l = i9;
                hn0Var.m = i10;
                return;
        }
    }
}
