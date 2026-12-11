package defpackage;

import android.graphics.Bitmap;
import java.util.concurrent.CountDownLatch;
public final class im1 implements Runnable {
    public final byte a;
    public final z99 b;

    public im1(z99 z99Var, byte b) {
        this.a = b;
        this.b = z99Var;
    }

    @Override
    public final void run() {
        int i;
        Bitmap.Config config;
        Bitmap createBitmap;
        boolean z;
        byte b = this.a;
        z99 z99Var = this.b;
        switch (b) {
            case 0:
                z99Var.D(false);
                return;
            case 1:
                z99Var.getClass();
                try {
                    ol0 ol0Var = z99Var.C0;
                    if (ol0Var != null) {
                        ol0Var.c();
                    }
                } catch (Throwable unused) {
                }
                am.f3(z99Var.A0);
                return;
            case 2:
                z99Var.Q = null;
                z99Var.l();
                return;
            case 3:
                z99Var.Y = true;
                if ((!z99Var.l0 && z99Var.X) || (z99Var.R == null && z99Var.S != null)) {
                    z99Var.t();
                }
                z99Var.l();
                return;
            case 4:
                if (!z99Var.m0 && !z99Var.W && z99Var.f() && z99Var.P == null) {
                    z99Var.y0 = true;
                    if (z99.U0 == null) {
                        z99.k();
                    }
                    ol0.A++;
                    dr3 dr3Var = z99.U0;
                    im1 im1Var = new im1(z99Var, (byte) 1);
                    z99Var.P = im1Var;
                    dr3Var.postRunnable(im1Var);
                    return;
                }
                return;
            case 5:
                if (z99Var.P != null) {
                    ol0.d();
                    z99Var.P = null;
                }
                z99Var.y0 = false;
                z99Var.l();
                Runnable runnable = z99Var.B0;
                if (runnable != null) {
                    runnable.run();
                    z99Var.B0 = null;
                    return;
                }
                return;
            case 6:
                try {
                    i = z99Var.e();
                    if (i == 1) {
                        if (z99Var.T != null) {
                            createBitmap = z99Var.T;
                            z = true;
                        } else {
                            if (z99Var.H) {
                                config = Bitmap.Config.ALPHA_8;
                            } else {
                                config = Bitmap.Config.ARGB_8888;
                            }
                            createBitmap = Bitmap.createBitmap(z99Var.b, z99Var.c, config);
                            z99Var.T = createBitmap;
                            z = false;
                        }
                        int x = z99Var.x(createBitmap, z);
                        if (x == 1) {
                            z99Var.S = createBitmap;
                            z99Var.d();
                        }
                        i = x;
                    }
                } catch (Exception e) {
                    lf4.g(e, true);
                    i = 2;
                }
                if (i == 1) {
                    z99Var.H0 = 0;
                    am.f3(z99Var.x0);
                } else if (i == 2) {
                    am.g3(z99Var.w0, z99Var.H0);
                    z99Var.H0 = Math.min((Math.max(z99Var.H0, 2) * 3) / 2, 2000);
                } else if (i == 3) {
                    am.f3(z99Var.w0);
                }
                CountDownLatch countDownLatch = z99Var.V;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                    return;
                }
                return;
            case 7:
                z99Var.h();
                return;
            default:
                z99Var.start();
                return;
        }
    }
}
