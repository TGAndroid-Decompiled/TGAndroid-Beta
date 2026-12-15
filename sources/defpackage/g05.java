package defpackage;

import android.graphics.Bitmap;
import java.util.concurrent.CountDownLatch;
public final class g05 implements Runnable {
    public final byte a;
    public final eb9 b;

    public g05(eb9 eb9Var, byte b) {
        this.a = b;
        this.b = eb9Var;
    }

    @Override
    public final void run() {
        int i;
        Bitmap.Config config;
        Bitmap createBitmap;
        boolean z;
        byte b = this.a;
        eb9 eb9Var = this.b;
        switch (b) {
            case 0:
                eb9Var.D(false);
                return;
            case 1:
                eb9Var.getClass();
                try {
                    ol0 ol0Var = eb9Var.C0;
                    if (ol0Var != null) {
                        ol0Var.c();
                    }
                } catch (Throwable unused) {
                }
                bm.f3(eb9Var.A0);
                return;
            case 2:
                eb9Var.Q = null;
                eb9Var.l();
                return;
            case 3:
                eb9Var.Y = true;
                if ((!eb9Var.l0 && eb9Var.X) || (eb9Var.R == null && eb9Var.S != null)) {
                    eb9Var.t();
                }
                eb9Var.l();
                return;
            case 4:
                if (!eb9Var.m0 && !eb9Var.W && eb9Var.f() && eb9Var.P == null) {
                    eb9Var.y0 = true;
                    if (eb9.U0 == null) {
                        eb9.k();
                    }
                    ol0.A++;
                    ur3 ur3Var = eb9.U0;
                    g05 g05Var = new g05(eb9Var, (byte) 1);
                    eb9Var.P = g05Var;
                    ur3Var.postRunnable(g05Var);
                    return;
                }
                return;
            case 5:
                if (eb9Var.P != null) {
                    ol0.d();
                    eb9Var.P = null;
                }
                eb9Var.y0 = false;
                eb9Var.l();
                Runnable runnable = eb9Var.B0;
                if (runnable != null) {
                    runnable.run();
                    eb9Var.B0 = null;
                    return;
                }
                return;
            case 6:
                try {
                    i = eb9Var.e();
                    if (i == 1) {
                        if (eb9Var.T != null) {
                            createBitmap = eb9Var.T;
                            z = true;
                        } else {
                            if (eb9Var.H) {
                                config = Bitmap.Config.ALPHA_8;
                            } else {
                                config = Bitmap.Config.ARGB_8888;
                            }
                            createBitmap = Bitmap.createBitmap(eb9Var.b, eb9Var.c, config);
                            eb9Var.T = createBitmap;
                            z = false;
                        }
                        int x = eb9Var.x(createBitmap, z);
                        if (x == 1) {
                            eb9Var.S = createBitmap;
                            eb9Var.d();
                        }
                        i = x;
                    }
                } catch (Exception e) {
                    cg4.g(e, true);
                    i = 2;
                }
                if (i == 1) {
                    eb9Var.H0 = 0;
                    bm.f3(eb9Var.x0);
                } else if (i == 2) {
                    bm.g3(eb9Var.w0, eb9Var.H0);
                    eb9Var.H0 = Math.min((Math.max(eb9Var.H0, 2) * 3) / 2, 2000);
                } else if (i == 3) {
                    bm.f3(eb9Var.w0);
                }
                CountDownLatch countDownLatch = eb9Var.V;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                    return;
                }
                return;
            case 7:
                eb9Var.h();
                return;
            default:
                eb9Var.start();
                return;
        }
    }
}
