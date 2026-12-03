package defpackage;

import android.graphics.Bitmap;
import java.util.concurrent.CountDownLatch;
public final class bm1 implements Runnable {
    public final byte a;
    public final l79 b;

    public bm1(l79 l79Var, byte b) {
        this.a = b;
        this.b = l79Var;
    }

    @Override
    public final void run() {
        int i;
        Bitmap.Config config;
        Bitmap createBitmap;
        boolean z;
        byte b = this.a;
        l79 l79Var = this.b;
        switch (b) {
            case 0:
                l79Var.D(false);
                return;
            case 1:
                l79Var.getClass();
                try {
                    cl0 cl0Var = l79Var.C0;
                    if (cl0Var != null) {
                        cl0Var.c();
                    }
                } catch (Throwable unused) {
                }
                pl.e3(l79Var.A0);
                return;
            case 2:
                l79Var.Q = null;
                l79Var.l();
                return;
            case 3:
                l79Var.Y = true;
                if ((!l79Var.l0 && l79Var.X) || (l79Var.R == null && l79Var.S != null)) {
                    l79Var.t();
                }
                l79Var.l();
                return;
            case 4:
                if (!l79Var.m0 && !l79Var.W && l79Var.f() && l79Var.P == null) {
                    l79Var.y0 = true;
                    if (l79.U0 == null) {
                        l79.k();
                    }
                    cl0.A++;
                    wq3 wq3Var = l79.U0;
                    bm1 bm1Var = new bm1(l79Var, (byte) 1);
                    l79Var.P = bm1Var;
                    wq3Var.postRunnable(bm1Var);
                    return;
                }
                return;
            case 5:
                if (l79Var.P != null) {
                    cl0.d();
                    l79Var.P = null;
                }
                l79Var.y0 = false;
                l79Var.l();
                Runnable runnable = l79Var.B0;
                if (runnable != null) {
                    runnable.run();
                    l79Var.B0 = null;
                    return;
                }
                return;
            case 6:
                try {
                    i = l79Var.e();
                    if (i == 1) {
                        if (l79Var.T != null) {
                            createBitmap = l79Var.T;
                            z = true;
                        } else {
                            if (l79Var.H) {
                                config = Bitmap.Config.ALPHA_8;
                            } else {
                                config = Bitmap.Config.ARGB_8888;
                            }
                            createBitmap = Bitmap.createBitmap(l79Var.b, l79Var.c, config);
                            l79Var.T = createBitmap;
                            z = false;
                        }
                        int x = l79Var.x(createBitmap, z);
                        if (x == 1) {
                            l79Var.S = createBitmap;
                            l79Var.d();
                        }
                        i = x;
                    }
                } catch (Exception e) {
                    ve4.g(e, true);
                    i = 2;
                }
                if (i == 1) {
                    l79Var.H0 = 0;
                    pl.e3(l79Var.x0);
                } else if (i == 2) {
                    pl.f3(l79Var.w0, l79Var.H0);
                    l79Var.H0 = Math.min((Math.max(l79Var.H0, 2) * 3) / 2, 2000);
                } else if (i == 3) {
                    pl.e3(l79Var.w0);
                }
                CountDownLatch countDownLatch = l79Var.V;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                    return;
                }
                return;
            case 7:
                l79Var.h();
                return;
            default:
                l79Var.start();
                return;
        }
    }
}
