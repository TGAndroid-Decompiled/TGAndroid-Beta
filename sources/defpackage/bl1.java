package defpackage;

import android.graphics.Bitmap;
import java.util.concurrent.CountDownLatch;
public final class bl1 implements Runnable {
    public final byte a;
    public final j49 b;

    public bl1(j49 j49Var, byte b) {
        this.a = b;
        this.b = j49Var;
    }

    @Override
    public final void run() {
        int i;
        Bitmap.Config config;
        Bitmap createBitmap;
        boolean z;
        byte b = this.a;
        j49 j49Var = this.b;
        switch (b) {
            case 0:
                j49Var.C(false);
                return;
            case 1:
                j49Var.getClass();
                try {
                    ek0 ek0Var = j49Var.C0;
                    if (ek0Var != null) {
                        ek0Var.b();
                    }
                } catch (Throwable unused) {
                }
                gl.d3(j49Var.A0);
                return;
            case 2:
                j49Var.Q = null;
                j49Var.k();
                return;
            case 3:
                j49Var.Y = true;
                if ((!j49Var.l0 && j49Var.X) || (j49Var.R == null && j49Var.S != null)) {
                    j49Var.s();
                }
                j49Var.k();
                return;
            case 4:
                if (!j49Var.m0 && !j49Var.W && j49Var.f() && j49Var.P == null) {
                    j49Var.y0 = true;
                    if (j49.U0 == null) {
                        j49.U0 = new ep3("cache generator queue", true);
                    }
                    ek0.A++;
                    ep3 ep3Var = j49.U0;
                    bl1 bl1Var = new bl1(j49Var, (byte) 1);
                    j49Var.P = bl1Var;
                    ep3Var.postRunnable(bl1Var);
                    return;
                }
                return;
            case 5:
                if (j49Var.P != null) {
                    ek0.c();
                    j49Var.P = null;
                }
                j49Var.y0 = false;
                j49Var.k();
                Runnable runnable = j49Var.B0;
                if (runnable != null) {
                    runnable.run();
                    j49Var.B0 = null;
                    return;
                }
                return;
            case 6:
                try {
                    i = j49Var.e();
                    if (i == 1) {
                        if (j49Var.T != null) {
                            createBitmap = j49Var.T;
                            z = true;
                        } else {
                            if (j49Var.H) {
                                config = Bitmap.Config.ALPHA_8;
                            } else {
                                config = Bitmap.Config.ARGB_8888;
                            }
                            createBitmap = Bitmap.createBitmap(j49Var.b, j49Var.c, config);
                            j49Var.T = createBitmap;
                            z = false;
                        }
                        int w = j49Var.w(createBitmap, z);
                        if (w == 1) {
                            j49Var.S = createBitmap;
                            j49Var.d();
                        }
                        i = w;
                    }
                } catch (Exception e) {
                    yc4.g(e, true);
                    i = 2;
                }
                if (i == 1) {
                    j49Var.H0 = 0;
                    gl.d3(j49Var.x0);
                } else if (i == 2) {
                    gl.e3(j49Var.w0, j49Var.H0);
                    j49Var.H0 = Math.min((Math.max(j49Var.H0, 2) * 3) / 2, 2000);
                } else if (i == 3) {
                    gl.d3(j49Var.w0);
                }
                CountDownLatch countDownLatch = j49Var.V;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                    return;
                }
                return;
            case 7:
                j49Var.h();
                return;
            default:
                j49Var.start();
                return;
        }
    }
}
