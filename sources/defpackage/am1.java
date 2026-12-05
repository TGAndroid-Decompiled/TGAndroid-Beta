package defpackage;

import android.graphics.Bitmap;
import java.util.concurrent.CountDownLatch;
public final class am1 implements Runnable {
    public final byte a;
    public final u89 b;

    public am1(u89 u89Var, byte b) {
        this.a = b;
        this.b = u89Var;
    }

    @Override
    public final void run() {
        int i;
        Bitmap.Config config;
        Bitmap createBitmap;
        boolean z;
        byte b = this.a;
        u89 u89Var = this.b;
        switch (b) {
            case 0:
                u89Var.D(false);
                return;
            case 1:
                u89Var.getClass();
                try {
                    cl0 cl0Var = u89Var.C0;
                    if (cl0Var != null) {
                        cl0Var.c();
                    }
                } catch (Throwable unused) {
                }
                pl.e3(u89Var.A0);
                return;
            case 2:
                u89Var.Q = null;
                u89Var.l();
                return;
            case 3:
                u89Var.Y = true;
                if ((!u89Var.l0 && u89Var.X) || (u89Var.R == null && u89Var.S != null)) {
                    u89Var.t();
                }
                u89Var.l();
                return;
            case 4:
                if (!u89Var.m0 && !u89Var.W && u89Var.f() && u89Var.P == null) {
                    u89Var.y0 = true;
                    if (u89.U0 == null) {
                        u89.k();
                    }
                    cl0.A++;
                    wq3 wq3Var = u89.U0;
                    am1 am1Var = new am1(u89Var, (byte) 1);
                    u89Var.P = am1Var;
                    wq3Var.postRunnable(am1Var);
                    return;
                }
                return;
            case 5:
                if (u89Var.P != null) {
                    cl0.d();
                    u89Var.P = null;
                }
                u89Var.y0 = false;
                u89Var.l();
                Runnable runnable = u89Var.B0;
                if (runnable != null) {
                    runnable.run();
                    u89Var.B0 = null;
                    return;
                }
                return;
            case 6:
                try {
                    i = u89Var.e();
                    if (i == 1) {
                        if (u89Var.T != null) {
                            createBitmap = u89Var.T;
                            z = true;
                        } else {
                            if (u89Var.H) {
                                config = Bitmap.Config.ALPHA_8;
                            } else {
                                config = Bitmap.Config.ARGB_8888;
                            }
                            createBitmap = Bitmap.createBitmap(u89Var.b, u89Var.c, config);
                            u89Var.T = createBitmap;
                            z = false;
                        }
                        int x = u89Var.x(createBitmap, z);
                        if (x == 1) {
                            u89Var.S = createBitmap;
                            u89Var.d();
                        }
                        i = x;
                    }
                } catch (Exception e) {
                    ef4.g(e, true);
                    i = 2;
                }
                if (i == 1) {
                    u89Var.H0 = 0;
                    pl.e3(u89Var.x0);
                } else if (i == 2) {
                    pl.f3(u89Var.w0, u89Var.H0);
                    u89Var.H0 = Math.min((Math.max(u89Var.H0, 2) * 3) / 2, 2000);
                } else if (i == 3) {
                    pl.e3(u89Var.w0);
                }
                CountDownLatch countDownLatch = u89Var.V;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                    return;
                }
                return;
            case 7:
                u89Var.h();
                return;
            default:
                u89Var.start();
                return;
        }
    }
}
