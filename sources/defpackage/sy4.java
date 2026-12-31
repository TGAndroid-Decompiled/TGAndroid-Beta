package defpackage;

import android.graphics.Bitmap;
import java.util.concurrent.CountDownLatch;
public final class sy4 implements Runnable {
    public final byte a;
    public final a79 b;

    public sy4(a79 a79Var, byte b) {
        this.a = b;
        this.b = a79Var;
    }

    @Override
    public final void run() {
        int i;
        Bitmap.Config config;
        Bitmap createBitmap;
        boolean z;
        byte b = this.a;
        a79 a79Var = this.b;
        switch (b) {
            case 0:
                a79Var.D(false);
                return;
            case 1:
                a79Var.getClass();
                try {
                    zl0 zl0Var = a79Var.D0;
                    if (zl0Var != null) {
                        zl0Var.c();
                    }
                } catch (Throwable unused) {
                }
                pm.h3(a79Var.B0);
                return;
            case 2:
                a79Var.T = null;
                a79Var.l();
                return;
            case 3:
                a79Var.b0 = true;
                if ((!a79Var.m0 && a79Var.a0) || (a79Var.U == null && a79Var.V != null)) {
                    a79Var.t();
                }
                a79Var.l();
                return;
            case 4:
                if (!a79Var.n0 && !a79Var.Z && a79Var.f() && a79Var.S == null) {
                    a79Var.z0 = true;
                    if (a79.V0 == null) {
                        a79.k();
                    }
                    zl0.A++;
                    uq3 uq3Var = a79.V0;
                    sy4 sy4Var = new sy4(a79Var, (byte) 1);
                    a79Var.S = sy4Var;
                    uq3Var.postRunnable(sy4Var);
                    return;
                }
                return;
            case 5:
                if (a79Var.S != null) {
                    zl0.d();
                    a79Var.S = null;
                }
                a79Var.z0 = false;
                a79Var.l();
                Runnable runnable = a79Var.C0;
                if (runnable != null) {
                    runnable.run();
                    a79Var.C0 = null;
                    return;
                }
                return;
            case 6:
                try {
                    i = a79Var.e();
                    if (i == 1) {
                        if (a79Var.W != null) {
                            createBitmap = a79Var.W;
                            z = true;
                        } else {
                            if (a79Var.K) {
                                config = Bitmap.Config.ALPHA_8;
                            } else {
                                config = Bitmap.Config.ARGB_8888;
                            }
                            createBitmap = Bitmap.createBitmap(a79Var.b, a79Var.c, config);
                            a79Var.W = createBitmap;
                            z = false;
                        }
                        int x = a79Var.x(createBitmap, z);
                        if (x == 1) {
                            a79Var.V = createBitmap;
                            a79Var.d();
                        }
                        i = x;
                    }
                } catch (Exception e) {
                    qe4.g(e, true);
                    i = 2;
                }
                if (i == 1) {
                    a79Var.I0 = 0;
                    pm.h3(a79Var.y0);
                } else if (i == 2) {
                    pm.i3(a79Var.x0, a79Var.I0);
                    a79Var.I0 = Math.min((Math.max(a79Var.I0, 2) * 3) / 2, 2000);
                } else if (i == 3) {
                    pm.h3(a79Var.x0);
                }
                CountDownLatch countDownLatch = a79Var.Y;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                    return;
                }
                return;
            case 7:
                a79Var.h();
                return;
            default:
                a79Var.start();
                return;
        }
    }
}
