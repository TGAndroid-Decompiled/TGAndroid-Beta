package defpackage;

import android.graphics.Bitmap;
import java.util.concurrent.CountDownLatch;
public final class j45 implements Runnable {
    public final byte a;
    public final bi9 b;

    public j45(bi9 bi9Var, byte b) {
        this.a = b;
        this.b = bi9Var;
    }

    @Override
    public final void run() {
        int i;
        Bitmap.Config config;
        Bitmap createBitmap;
        boolean z;
        byte b = this.a;
        bi9 bi9Var = this.b;
        switch (b) {
            case 0:
                bi9Var.D(false);
                return;
            case 1:
                bi9Var.getClass();
                try {
                    em0 em0Var = bi9Var.D0;
                    if (em0Var != null) {
                        em0Var.c();
                    }
                } catch (Throwable unused) {
                }
                cm.f3(bi9Var.B0);
                return;
            case 2:
                bi9Var.T = null;
                bi9Var.l();
                return;
            case 3:
                bi9Var.b0 = true;
                if ((!bi9Var.m0 && bi9Var.a0) || (bi9Var.U == null && bi9Var.V != null)) {
                    bi9Var.t();
                }
                bi9Var.l();
                return;
            case 4:
                if (!bi9Var.n0 && !bi9Var.Z && bi9Var.f() && bi9Var.S == null) {
                    bi9Var.z0 = true;
                    if (bi9.V0 == null) {
                        bi9.k();
                    }
                    em0.A++;
                    ju3 ju3Var = bi9.V0;
                    j45 j45Var = new j45(bi9Var, (byte) 1);
                    bi9Var.S = j45Var;
                    ju3Var.postRunnable(j45Var);
                    return;
                }
                return;
            case 5:
                if (bi9Var.S != null) {
                    em0.d();
                    bi9Var.S = null;
                }
                bi9Var.z0 = false;
                bi9Var.l();
                Runnable runnable = bi9Var.C0;
                if (runnable != null) {
                    runnable.run();
                    bi9Var.C0 = null;
                    return;
                }
                return;
            case 6:
                try {
                    i = bi9Var.e();
                    if (i == 1) {
                        if (bi9Var.W != null) {
                            createBitmap = bi9Var.W;
                            z = true;
                        } else {
                            if (bi9Var.K) {
                                config = Bitmap.Config.ALPHA_8;
                            } else {
                                config = Bitmap.Config.ARGB_8888;
                            }
                            createBitmap = Bitmap.createBitmap(bi9Var.b, bi9Var.c, config);
                            bi9Var.W = createBitmap;
                            z = false;
                        }
                        int x = bi9Var.x(createBitmap, z);
                        if (x == 1) {
                            bi9Var.V = createBitmap;
                            bi9Var.d();
                        }
                        i = x;
                    }
                } catch (Exception e) {
                    pj4.g(e, true);
                    i = 2;
                }
                if (i == 1) {
                    bi9Var.I0 = 0;
                    cm.f3(bi9Var.y0);
                } else if (i == 2) {
                    cm.g3(bi9Var.x0, bi9Var.I0);
                    bi9Var.I0 = Math.min((Math.max(bi9Var.I0, 2) * 3) / 2, 2000);
                } else if (i == 3) {
                    cm.f3(bi9Var.x0);
                }
                CountDownLatch countDownLatch = bi9Var.Y;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                    return;
                }
                return;
            case 7:
                bi9Var.h();
                return;
            default:
                bi9Var.start();
                return;
        }
    }
}
