package defpackage;

import android.graphics.Bitmap;
import java.util.concurrent.CountDownLatch;
public final class am1 implements Runnable {
    public final byte a;
    public final k79 b;

    public am1(k79 k79Var, byte b) {
        this.a = b;
        this.b = k79Var;
    }

    @Override
    public final void run() {
        int i;
        Bitmap.Config config;
        Bitmap createBitmap;
        boolean z;
        byte b = this.a;
        k79 k79Var = this.b;
        switch (b) {
            case 0:
                k79Var.D(false);
                return;
            case 1:
                k79Var.getClass();
                try {
                    bl0 bl0Var = k79Var.C0;
                    if (bl0Var != null) {
                        bl0Var.c();
                    }
                } catch (Throwable unused) {
                }
                ol.d3(k79Var.A0);
                return;
            case 2:
                k79Var.Q = null;
                k79Var.l();
                return;
            case 3:
                k79Var.Y = true;
                if ((!k79Var.l0 && k79Var.X) || (k79Var.R == null && k79Var.S != null)) {
                    k79Var.t();
                }
                k79Var.l();
                return;
            case 4:
                if (!k79Var.m0 && !k79Var.W && k79Var.f() && k79Var.P == null) {
                    k79Var.y0 = true;
                    if (k79.U0 == null) {
                        k79.k();
                    }
                    bl0.A++;
                    vq3 vq3Var = k79.U0;
                    am1 am1Var = new am1(k79Var, (byte) 1);
                    k79Var.P = am1Var;
                    vq3Var.postRunnable(am1Var);
                    return;
                }
                return;
            case 5:
                if (k79Var.P != null) {
                    bl0.d();
                    k79Var.P = null;
                }
                k79Var.y0 = false;
                k79Var.l();
                Runnable runnable = k79Var.B0;
                if (runnable != null) {
                    runnable.run();
                    k79Var.B0 = null;
                    return;
                }
                return;
            case 6:
                try {
                    i = k79Var.e();
                    if (i == 1) {
                        if (k79Var.T != null) {
                            createBitmap = k79Var.T;
                            z = true;
                        } else {
                            if (k79Var.H) {
                                config = Bitmap.Config.ALPHA_8;
                            } else {
                                config = Bitmap.Config.ARGB_8888;
                            }
                            createBitmap = Bitmap.createBitmap(k79Var.b, k79Var.c, config);
                            k79Var.T = createBitmap;
                            z = false;
                        }
                        int x = k79Var.x(createBitmap, z);
                        if (x == 1) {
                            k79Var.S = createBitmap;
                            k79Var.d();
                        }
                        i = x;
                    }
                } catch (Exception e) {
                    ue4.g(e, true);
                    i = 2;
                }
                if (i == 1) {
                    k79Var.H0 = 0;
                    ol.d3(k79Var.x0);
                } else if (i == 2) {
                    ol.e3(k79Var.w0, k79Var.H0);
                    k79Var.H0 = Math.min((Math.max(k79Var.H0, 2) * 3) / 2, 2000);
                } else if (i == 3) {
                    ol.d3(k79Var.w0);
                }
                CountDownLatch countDownLatch = k79Var.V;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                    return;
                }
                return;
            case 7:
                k79Var.h();
                return;
            default:
                k79Var.start();
                return;
        }
    }
}
