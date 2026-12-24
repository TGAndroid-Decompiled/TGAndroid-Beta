package defpackage;

import android.graphics.Point;
public final class ho4 implements Runnable {
    public final byte a;
    public final ko4 b;
    public final int c;
    public final int d;

    public ho4(ko4 ko4Var, int i, int i2, byte b) {
        this.a = b;
        this.b = ko4Var;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                ko4 ko4Var = this.b;
                int i2 = this.c;
                int i3 = this.d;
                if (ko4Var.a0 != i2 || ko4Var.b0 != i3) {
                    ko4Var.a0 = i2;
                    ko4Var.b0 = i3;
                    int o = yxa.o();
                    int i4 = 1920;
                    if (o != 1) {
                        if (o != 2) {
                            i4 = 720;
                        } else {
                            Point point = cn.q;
                            i4 = Math.min(1920, Math.max(point.x, point.y));
                        }
                    }
                    if (yxa.o() == 0 && ((i = ko4Var.a0) > 1280 || ko4Var.b0 > 1280)) {
                        ko4Var.a0 = i / 2;
                        ko4Var.b0 /= 2;
                    }
                    int i5 = ko4Var.a0;
                    if (i5 > i4 || ko4Var.b0 > i4) {
                        int i6 = ko4Var.b0;
                        if (i5 > i6) {
                            ko4Var.b0 = (int) (i6 / (i4 / i5));
                            ko4Var.a0 = i4;
                        } else {
                            ko4Var.a0 = (int) (i5 / (i4 / i6));
                            ko4Var.b0 = i4;
                        }
                    }
                    ko4Var.d0 = false;
                    ko4Var.d();
                    ko4Var.h0.run();
                    return;
                }
                return;
            case 1:
                ko4 ko4Var2 = this.b;
                int i7 = this.c;
                int i8 = this.d;
                ko4Var2.n = i7;
                ko4Var2.r = i8;
                return;
            default:
                ko4 ko4Var3 = this.b;
                int i9 = this.c;
                int i10 = this.d;
                yo0 yo0Var = ko4Var3.M;
                yo0Var.l = i9;
                yo0Var.m = i10;
                return;
        }
    }
}
