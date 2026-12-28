package defpackage;

import android.graphics.Point;
public final class ik4 implements Runnable {
    public final byte a;
    public final lk4 b;
    public final int c;
    public final int d;

    public ik4(lk4 lk4Var, int i, int i2, byte b) {
        this.a = b;
        this.b = lk4Var;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                lk4 lk4Var = this.b;
                int i2 = this.c;
                int i3 = this.d;
                if (lk4Var.a0 != i2 || lk4Var.b0 != i3) {
                    lk4Var.a0 = i2;
                    lk4Var.b0 = i3;
                    int o = fna.o();
                    int i4 = 1920;
                    if (o != 1) {
                        if (o != 2) {
                            i4 = 720;
                        } else {
                            Point point = nm.q;
                            i4 = Math.min(1920, Math.max(point.x, point.y));
                        }
                    }
                    if (fna.o() == 0 && ((i = lk4Var.a0) > 1280 || lk4Var.b0 > 1280)) {
                        lk4Var.a0 = i / 2;
                        lk4Var.b0 /= 2;
                    }
                    int i5 = lk4Var.a0;
                    if (i5 > i4 || lk4Var.b0 > i4) {
                        int i6 = lk4Var.b0;
                        if (i5 > i6) {
                            lk4Var.b0 = (int) (i6 / (i4 / i5));
                            lk4Var.a0 = i4;
                        } else {
                            lk4Var.a0 = (int) (i5 / (i4 / i6));
                            lk4Var.b0 = i4;
                        }
                    }
                    lk4Var.d0 = false;
                    lk4Var.d();
                    lk4Var.h0.run();
                    return;
                }
                return;
            case 1:
                lk4 lk4Var2 = this.b;
                int i7 = this.c;
                int i8 = this.d;
                lk4Var2.n = i7;
                lk4Var2.r = i8;
                return;
            default:
                lk4 lk4Var3 = this.b;
                int i9 = this.c;
                int i10 = this.d;
                yn0 yn0Var = lk4Var3.M;
                yn0Var.l = i9;
                yn0Var.m = i10;
                return;
        }
    }
}
