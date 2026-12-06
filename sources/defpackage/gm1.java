package defpackage;

import android.graphics.Bitmap;
import java.util.concurrent.CountDownLatch;
public final class gm1 implements Runnable {
    public final byte a;
    public final d99 b;

    public gm1(d99 d99Var, byte b) {
        this.a = b;
        this.b = d99Var;
    }

    @Override
    public final void run() {
        int i;
        Bitmap.Config config;
        Bitmap createBitmap;
        boolean z;
        byte b = this.a;
        d99 d99Var = this.b;
        switch (b) {
            case 0:
                d99Var.D(false);
                return;
            case 1:
                d99Var.getClass();
                try {
                    il0 il0Var = d99Var.C0;
                    if (il0Var != null) {
                        il0Var.c();
                    }
                } catch (Throwable unused) {
                }
                ul.e3(d99Var.A0);
                return;
            case 2:
                d99Var.Q = null;
                d99Var.l();
                return;
            case 3:
                d99Var.Y = true;
                if ((!d99Var.l0 && d99Var.X) || (d99Var.R == null && d99Var.S != null)) {
                    d99Var.t();
                }
                d99Var.l();
                return;
            case 4:
                if (!d99Var.m0 && !d99Var.W && d99Var.f() && d99Var.P == null) {
                    d99Var.y0 = true;
                    if (d99.U0 == null) {
                        d99.k();
                    }
                    il0.A++;
                    br3 br3Var = d99.U0;
                    gm1 gm1Var = new gm1(d99Var, (byte) 1);
                    d99Var.P = gm1Var;
                    br3Var.postRunnable(gm1Var);
                    return;
                }
                return;
            case 5:
                if (d99Var.P != null) {
                    il0.d();
                    d99Var.P = null;
                }
                d99Var.y0 = false;
                d99Var.l();
                Runnable runnable = d99Var.B0;
                if (runnable != null) {
                    runnable.run();
                    d99Var.B0 = null;
                    return;
                }
                return;
            case 6:
                try {
                    i = d99Var.e();
                    if (i == 1) {
                        if (d99Var.T != null) {
                            createBitmap = d99Var.T;
                            z = true;
                        } else {
                            if (d99Var.H) {
                                config = Bitmap.Config.ALPHA_8;
                            } else {
                                config = Bitmap.Config.ARGB_8888;
                            }
                            createBitmap = Bitmap.createBitmap(d99Var.b, d99Var.c, config);
                            d99Var.T = createBitmap;
                            z = false;
                        }
                        int x = d99Var.x(createBitmap, z);
                        if (x == 1) {
                            d99Var.S = createBitmap;
                            d99Var.d();
                        }
                        i = x;
                    }
                } catch (Exception e) {
                    if4.g(e, true);
                    i = 2;
                }
                if (i == 1) {
                    d99Var.H0 = 0;
                    ul.e3(d99Var.x0);
                } else if (i == 2) {
                    ul.f3(d99Var.w0, d99Var.H0);
                    d99Var.H0 = Math.min((Math.max(d99Var.H0, 2) * 3) / 2, 2000);
                } else if (i == 3) {
                    ul.e3(d99Var.w0);
                }
                CountDownLatch countDownLatch = d99Var.V;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                    return;
                }
                return;
            case 7:
                d99Var.h();
                return;
            default:
                d99Var.start();
                return;
        }
    }
}
