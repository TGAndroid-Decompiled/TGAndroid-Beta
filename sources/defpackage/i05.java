package defpackage;

import android.graphics.Bitmap;
import java.util.concurrent.CountDownLatch;
public final class i05 implements Runnable {
    public final byte a;
    public final gb9 b;

    public i05(gb9 gb9Var, byte b) {
        this.a = b;
        this.b = gb9Var;
    }

    @Override
    public final void run() {
        int i;
        Bitmap.Config config;
        Bitmap createBitmap;
        boolean z;
        byte b = this.a;
        gb9 gb9Var = this.b;
        switch (b) {
            case 0:
                gb9Var.D(false);
                return;
            case 1:
                gb9Var.getClass();
                try {
                    ol0 ol0Var = gb9Var.C0;
                    if (ol0Var != null) {
                        ol0Var.c();
                    }
                } catch (Throwable unused) {
                }
                bm.f3(gb9Var.A0);
                return;
            case 2:
                gb9Var.Q = null;
                gb9Var.l();
                return;
            case 3:
                gb9Var.Y = true;
                if ((!gb9Var.l0 && gb9Var.X) || (gb9Var.R == null && gb9Var.S != null)) {
                    gb9Var.t();
                }
                gb9Var.l();
                return;
            case 4:
                if (!gb9Var.m0 && !gb9Var.W && gb9Var.f() && gb9Var.P == null) {
                    gb9Var.y0 = true;
                    if (gb9.U0 == null) {
                        gb9.k();
                    }
                    ol0.A++;
                    ur3 ur3Var = gb9.U0;
                    i05 i05Var = new i05(gb9Var, (byte) 1);
                    gb9Var.P = i05Var;
                    ur3Var.postRunnable(i05Var);
                    return;
                }
                return;
            case 5:
                if (gb9Var.P != null) {
                    ol0.d();
                    gb9Var.P = null;
                }
                gb9Var.y0 = false;
                gb9Var.l();
                Runnable runnable = gb9Var.B0;
                if (runnable != null) {
                    runnable.run();
                    gb9Var.B0 = null;
                    return;
                }
                return;
            case 6:
                try {
                    i = gb9Var.e();
                    if (i == 1) {
                        if (gb9Var.T != null) {
                            createBitmap = gb9Var.T;
                            z = true;
                        } else {
                            if (gb9Var.H) {
                                config = Bitmap.Config.ALPHA_8;
                            } else {
                                config = Bitmap.Config.ARGB_8888;
                            }
                            createBitmap = Bitmap.createBitmap(gb9Var.b, gb9Var.c, config);
                            gb9Var.T = createBitmap;
                            z = false;
                        }
                        int x = gb9Var.x(createBitmap, z);
                        if (x == 1) {
                            gb9Var.S = createBitmap;
                            gb9Var.d();
                        }
                        i = x;
                    }
                } catch (Exception e) {
                    cg4.g(e, true);
                    i = 2;
                }
                if (i == 1) {
                    gb9Var.H0 = 0;
                    bm.f3(gb9Var.x0);
                } else if (i == 2) {
                    bm.g3(gb9Var.w0, gb9Var.H0);
                    gb9Var.H0 = Math.min((Math.max(gb9Var.H0, 2) * 3) / 2, 2000);
                } else if (i == 3) {
                    bm.f3(gb9Var.w0);
                }
                CountDownLatch countDownLatch = gb9Var.V;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                    return;
                }
                return;
            case 7:
                gb9Var.h();
                return;
            default:
                gb9Var.start();
                return;
        }
    }
}
