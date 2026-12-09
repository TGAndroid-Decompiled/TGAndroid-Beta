package defpackage;

import android.graphics.Point;
public final class aj4 implements Runnable {
    public final byte a;
    public final dj4 b;
    public final int c;
    public final int d;

    public aj4(dj4 dj4Var, int i, int i2, byte b) {
        this.a = b;
        this.b = dj4Var;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                dj4 dj4Var = this.b;
                int i2 = this.c;
                int i3 = this.d;
                if (dj4Var.X != i2 || dj4Var.Y != i3) {
                    dj4Var.X = i2;
                    dj4Var.Y = i3;
                    int o = bna.o();
                    int i4 = 1920;
                    if (o != 1) {
                        if (o != 2) {
                            i4 = 720;
                        } else {
                            Point point = bm.q;
                            i4 = Math.min(1920, Math.max(point.x, point.y));
                        }
                    }
                    if (bna.o() == 0 && ((i = dj4Var.X) > 1280 || dj4Var.Y > 1280)) {
                        dj4Var.X = i / 2;
                        dj4Var.Y /= 2;
                    }
                    int i5 = dj4Var.X;
                    if (i5 > i4 || dj4Var.Y > i4) {
                        int i6 = dj4Var.Y;
                        if (i5 > i6) {
                            dj4Var.Y = (int) (i6 / (i4 / i5));
                            dj4Var.X = i4;
                        } else {
                            dj4Var.X = (int) (i5 / (i4 / i6));
                            dj4Var.Y = i4;
                        }
                    }
                    dj4Var.a0 = false;
                    dj4Var.d();
                    dj4Var.e0.run();
                    return;
                }
                return;
            case 1:
                dj4 dj4Var2 = this.b;
                int i7 = this.c;
                int i8 = this.d;
                dj4Var2.n = i7;
                dj4Var2.r = i8;
                return;
            default:
                dj4 dj4Var3 = this.b;
                int i9 = this.c;
                int i10 = this.d;
                gn0 gn0Var = dj4Var3.J;
                gn0Var.l = i9;
                gn0Var.m = i10;
                return;
        }
    }
}
