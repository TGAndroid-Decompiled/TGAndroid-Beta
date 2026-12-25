package defpackage;

import android.graphics.Point;
public final class fo4 implements Runnable {
    public final byte a;
    public final io4 b;
    public final int c;
    public final int d;

    public fo4(io4 io4Var, int i, int i2, byte b) {
        this.a = b;
        this.b = io4Var;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                io4 io4Var = this.b;
                int i2 = this.c;
                int i3 = this.d;
                if (io4Var.a0 != i2 || io4Var.b0 != i3) {
                    io4Var.a0 = i2;
                    io4Var.b0 = i3;
                    int o = xwa.o();
                    int i4 = 1920;
                    if (o != 1) {
                        if (o != 2) {
                            i4 = 720;
                        } else {
                            Point point = cn.q;
                            i4 = Math.min(1920, Math.max(point.x, point.y));
                        }
                    }
                    if (xwa.o() == 0 && ((i = io4Var.a0) > 1280 || io4Var.b0 > 1280)) {
                        io4Var.a0 = i / 2;
                        io4Var.b0 /= 2;
                    }
                    int i5 = io4Var.a0;
                    if (i5 > i4 || io4Var.b0 > i4) {
                        int i6 = io4Var.b0;
                        if (i5 > i6) {
                            io4Var.b0 = (int) (i6 / (i4 / i5));
                            io4Var.a0 = i4;
                        } else {
                            io4Var.a0 = (int) (i5 / (i4 / i6));
                            io4Var.b0 = i4;
                        }
                    }
                    io4Var.d0 = false;
                    io4Var.d();
                    io4Var.h0.run();
                    return;
                }
                return;
            case 1:
                io4 io4Var2 = this.b;
                int i7 = this.c;
                int i8 = this.d;
                io4Var2.n = i7;
                io4Var2.r = i8;
                return;
            default:
                io4 io4Var3 = this.b;
                int i9 = this.c;
                int i10 = this.d;
                xo0 xo0Var = io4Var3.M;
                xo0Var.l = i9;
                xo0Var.m = i10;
                return;
        }
    }
}
