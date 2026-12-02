package defpackage;

import android.graphics.Bitmap;
import java.util.concurrent.CountDownLatch;
public final class am1 implements Runnable {
    public final byte a;
    public final l79 b;

    public am1(l79 l79Var, byte b) {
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
                l79Var.C(false);
                return;
            case 1:
                l79Var.getClass();
                try {
                    bl0 bl0Var = l79Var.C0;
                    if (bl0Var != null) {
                        bl0Var.b();
                    }
                } catch (Throwable unused) {
                }
                ol.d3(l79Var.A0);
                return;
            case 2:
                l79Var.Q = null;
                l79Var.k();
                return;
            case 3:
                l79Var.Y = true;
                if ((!l79Var.l0 && l79Var.X) || (l79Var.R == null && l79Var.S != null)) {
                    l79Var.s();
                }
                l79Var.k();
                return;
            case 4:
                if (!l79Var.m0 && !l79Var.W && l79Var.f() && l79Var.P == null) {
                    l79Var.y0 = true;
                    if (l79.U0 == null) {
                        l79.U0 = new vq3("cache generator queue", true);
                    }
                    bl0.A++;
                    vq3 vq3Var = l79.U0;
                    am1 am1Var = new am1(l79Var, (byte) 1);
                    l79Var.P = am1Var;
                    vq3Var.postRunnable(am1Var);
                    return;
                }
                return;
            case 5:
                if (l79Var.P != null) {
                    bl0.c();
                    l79Var.P = null;
                }
                l79Var.y0 = false;
                l79Var.k();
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
                        int w = l79Var.w(createBitmap, z);
                        if (w == 1) {
                            l79Var.S = createBitmap;
                            l79Var.d();
                        }
                        i = w;
                    }
                } catch (Exception e) {
                    ve4.g(e, true);
                    i = 2;
                }
                if (i == 1) {
                    l79Var.H0 = 0;
                    ol.d3(l79Var.x0);
                } else if (i == 2) {
                    ol.e3(l79Var.w0, l79Var.H0);
                    l79Var.H0 = Math.min((Math.max(l79Var.H0, 2) * 3) / 2, 2000);
                } else if (i == 3) {
                    ol.d3(l79Var.w0);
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
