package defpackage;

import android.graphics.Point;
public final class mh4 implements Runnable {
    public final byte a;
    public final qh4 b;
    public final int c;
    public final int d;

    public mh4(qh4 qh4Var, int i, int i2, byte b) {
        this.a = b;
        this.b = qh4Var;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                qh4 qh4Var = this.b;
                int i2 = this.c;
                int i3 = this.d;
                if (qh4Var.X != i2 || qh4Var.Y != i3) {
                    qh4Var.X = i2;
                    qh4Var.Y = i3;
                    int o = wja.o();
                    int i4 = 1920;
                    if (o != 1) {
                        if (o != 2) {
                            i4 = 720;
                        } else {
                            Point point = gl.q;
                            i4 = Math.min(1920, Math.max(point.x, point.y));
                        }
                    }
                    if (wja.o() == 0 && ((i = qh4Var.X) > 1280 || qh4Var.Y > 1280)) {
                        qh4Var.X = i / 2;
                        qh4Var.Y /= 2;
                    }
                    int i5 = qh4Var.X;
                    if (i5 > i4 || qh4Var.Y > i4) {
                        int i6 = qh4Var.Y;
                        if (i5 > i6) {
                            qh4Var.Y = (int) (i6 / (i4 / i5));
                            qh4Var.X = i4;
                        } else {
                            qh4Var.X = (int) (i5 / (i4 / i6));
                            qh4Var.Y = i4;
                        }
                    }
                    qh4Var.a0 = false;
                    qh4Var.d();
                    qh4Var.e0.run();
                    return;
                }
                return;
            case 1:
                qh4 qh4Var2 = this.b;
                int i7 = this.c;
                int i8 = this.d;
                qh4Var2.n = i7;
                qh4Var2.r = i8;
                return;
            default:
                qh4 qh4Var3 = this.b;
                int i9 = this.c;
                int i10 = this.d;
                jm0 jm0Var = qh4Var3.J;
                jm0Var.l = i9;
                jm0Var.m = i10;
                return;
        }
    }
}
