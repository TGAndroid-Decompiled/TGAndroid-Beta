package defpackage;

import android.graphics.Point;
public final class ao4 implements Runnable {
    public final byte a;
    public final do4 b;
    public final int c;
    public final int d;

    public ao4(do4 do4Var, int i, int i2, byte b) {
        this.a = b;
        this.b = do4Var;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                do4 do4Var = this.b;
                int i2 = this.c;
                int i3 = this.d;
                if (do4Var.a0 != i2 || do4Var.b0 != i3) {
                    do4Var.a0 = i2;
                    do4Var.b0 = i3;
                    int o = pxa.o();
                    int i4 = 1920;
                    if (o != 1) {
                        if (o != 2) {
                            i4 = 720;
                        } else {
                            Point point = an.q;
                            i4 = Math.min(1920, Math.max(point.x, point.y));
                        }
                    }
                    if (pxa.o() == 0 && ((i = do4Var.a0) > 1280 || do4Var.b0 > 1280)) {
                        do4Var.a0 = i / 2;
                        do4Var.b0 /= 2;
                    }
                    int i5 = do4Var.a0;
                    if (i5 > i4 || do4Var.b0 > i4) {
                        int i6 = do4Var.b0;
                        if (i5 > i6) {
                            do4Var.b0 = (int) (i6 / (i4 / i5));
                            do4Var.a0 = i4;
                        } else {
                            do4Var.a0 = (int) (i5 / (i4 / i6));
                            do4Var.b0 = i4;
                        }
                    }
                    do4Var.d0 = false;
                    do4Var.d();
                    do4Var.h0.run();
                    return;
                }
                return;
            case 1:
                do4 do4Var2 = this.b;
                int i7 = this.c;
                int i8 = this.d;
                do4Var2.n = i7;
                do4Var2.r = i8;
                return;
            default:
                do4 do4Var3 = this.b;
                int i9 = this.c;
                int i10 = this.d;
                uo0 uo0Var = do4Var3.M;
                uo0Var.l = i9;
                uo0Var.m = i10;
                return;
        }
    }
}
