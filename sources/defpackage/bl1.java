package defpackage;

import android.graphics.Bitmap;
import java.util.concurrent.CountDownLatch;
public final class bl1 implements Runnable {
    public final byte a;
    public final p59 b;

    public bl1(p59 p59Var, byte b) {
        this.a = b;
        this.b = p59Var;
    }

    @Override
    public final void run() {
        int i;
        Bitmap.Config config;
        Bitmap createBitmap;
        boolean z;
        byte b = this.a;
        p59 p59Var = this.b;
        switch (b) {
            case 0:
                p59Var.C(false);
                return;
            case 1:
                p59Var.getClass();
                try {
                    ek0 ek0Var = p59Var.C0;
                    if (ek0Var != null) {
                        ek0Var.b();
                    }
                } catch (Throwable unused) {
                }
                hl.d3(p59Var.A0);
                return;
            case 2:
                p59Var.Q = null;
                p59Var.k();
                return;
            case 3:
                p59Var.Y = true;
                if ((!p59Var.l0 && p59Var.X) || (p59Var.R == null && p59Var.S != null)) {
                    p59Var.s();
                }
                p59Var.k();
                return;
            case 4:
                if (!p59Var.m0 && !p59Var.W && p59Var.f() && p59Var.P == null) {
                    p59Var.y0 = true;
                    if (p59.U0 == null) {
                        p59.U0 = new hp3("cache generator queue", true);
                    }
                    ek0.A++;
                    hp3 hp3Var = p59.U0;
                    bl1 bl1Var = new bl1(p59Var, (byte) 1);
                    p59Var.P = bl1Var;
                    hp3Var.postRunnable(bl1Var);
                    return;
                }
                return;
            case 5:
                if (p59Var.P != null) {
                    ek0.c();
                    p59Var.P = null;
                }
                p59Var.y0 = false;
                p59Var.k();
                Runnable runnable = p59Var.B0;
                if (runnable != null) {
                    runnable.run();
                    p59Var.B0 = null;
                    return;
                }
                return;
            case 6:
                try {
                    i = p59Var.e();
                    if (i == 1) {
                        if (p59Var.T != null) {
                            createBitmap = p59Var.T;
                            z = true;
                        } else {
                            if (p59Var.H) {
                                config = Bitmap.Config.ALPHA_8;
                            } else {
                                config = Bitmap.Config.ARGB_8888;
                            }
                            createBitmap = Bitmap.createBitmap(p59Var.b, p59Var.c, config);
                            p59Var.T = createBitmap;
                            z = false;
                        }
                        int w = p59Var.w(createBitmap, z);
                        if (w == 1) {
                            p59Var.S = createBitmap;
                            p59Var.d();
                        }
                        i = w;
                    }
                } catch (Exception e) {
                    ed4.g(e, true);
                    i = 2;
                }
                if (i == 1) {
                    p59Var.H0 = 0;
                    hl.d3(p59Var.x0);
                } else if (i == 2) {
                    hl.e3(p59Var.w0, p59Var.H0);
                    p59Var.H0 = Math.min((Math.max(p59Var.H0, 2) * 3) / 2, 2000);
                } else if (i == 3) {
                    hl.d3(p59Var.w0);
                }
                CountDownLatch countDownLatch = p59Var.V;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                    return;
                }
                return;
            case 7:
                p59Var.h();
                return;
            default:
                p59Var.start();
                return;
        }
    }
}
