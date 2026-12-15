package defpackage;

import android.graphics.Point;
public final class lj4 implements Runnable {
    public final byte a;
    public final pj4 b;
    public final int c;
    public final int d;

    public lj4(pj4 pj4Var, int i, int i2, byte b) {
        this.a = b;
        this.b = pj4Var;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                pj4 pj4Var = this.b;
                int i2 = this.c;
                int i3 = this.d;
                if (pj4Var.X != i2 || pj4Var.Y != i3) {
                    pj4Var.X = i2;
                    pj4Var.Y = i3;
                    int o = doa.o();
                    int i4 = 1920;
                    if (o != 1) {
                        if (o != 2) {
                            i4 = 720;
                        } else {
                            Point point = bm.q;
                            i4 = Math.min(1920, Math.max(point.x, point.y));
                        }
                    }
                    if (doa.o() == 0 && ((i = pj4Var.X) > 1280 || pj4Var.Y > 1280)) {
                        pj4Var.X = i / 2;
                        pj4Var.Y /= 2;
                    }
                    int i5 = pj4Var.X;
                    if (i5 > i4 || pj4Var.Y > i4) {
                        int i6 = pj4Var.Y;
                        if (i5 > i6) {
                            pj4Var.Y = (int) (i6 / (i4 / i5));
                            pj4Var.X = i4;
                        } else {
                            pj4Var.X = (int) (i5 / (i4 / i6));
                            pj4Var.Y = i4;
                        }
                    }
                    pj4Var.a0 = false;
                    pj4Var.d();
                    pj4Var.e0.run();
                    return;
                }
                return;
            case 1:
                pj4 pj4Var2 = this.b;
                int i7 = this.c;
                int i8 = this.d;
                pj4Var2.n = i7;
                pj4Var2.r = i8;
                return;
            default:
                pj4 pj4Var3 = this.b;
                int i9 = this.c;
                int i10 = this.d;
                hn0 hn0Var = pj4Var3.J;
                hn0Var.l = i9;
                hn0Var.m = i10;
                return;
        }
    }
}
