package defpackage;

import android.graphics.Bitmap;
import java.util.concurrent.CountDownLatch;
public final class d05 implements Runnable {
    public final byte a;
    public final ab9 b;

    public d05(ab9 ab9Var, byte b) {
        this.a = b;
        this.b = ab9Var;
    }

    @Override
    public final void run() {
        int i;
        Bitmap.Config config;
        Bitmap createBitmap;
        boolean z;
        byte b = this.a;
        ab9 ab9Var = this.b;
        switch (b) {
            case 0:
                ab9Var.D(false);
                return;
            case 1:
                ab9Var.getClass();
                try {
                    ol0 ol0Var = ab9Var.C0;
                    if (ol0Var != null) {
                        ol0Var.c();
                    }
                } catch (Throwable unused) {
                }
                bm.f3(ab9Var.A0);
                return;
            case 2:
                ab9Var.Q = null;
                ab9Var.l();
                return;
            case 3:
                ab9Var.Y = true;
                if ((!ab9Var.l0 && ab9Var.X) || (ab9Var.R == null && ab9Var.S != null)) {
                    ab9Var.t();
                }
                ab9Var.l();
                return;
            case 4:
                if (!ab9Var.m0 && !ab9Var.W && ab9Var.f() && ab9Var.P == null) {
                    ab9Var.y0 = true;
                    if (ab9.U0 == null) {
                        ab9.k();
                    }
                    ol0.A++;
                    rr3 rr3Var = ab9.U0;
                    d05 d05Var = new d05(ab9Var, (byte) 1);
                    ab9Var.P = d05Var;
                    rr3Var.postRunnable(d05Var);
                    return;
                }
                return;
            case 5:
                if (ab9Var.P != null) {
                    ol0.d();
                    ab9Var.P = null;
                }
                ab9Var.y0 = false;
                ab9Var.l();
                Runnable runnable = ab9Var.B0;
                if (runnable != null) {
                    runnable.run();
                    ab9Var.B0 = null;
                    return;
                }
                return;
            case 6:
                try {
                    i = ab9Var.e();
                    if (i == 1) {
                        if (ab9Var.T != null) {
                            createBitmap = ab9Var.T;
                            z = true;
                        } else {
                            if (ab9Var.H) {
                                config = Bitmap.Config.ALPHA_8;
                            } else {
                                config = Bitmap.Config.ARGB_8888;
                            }
                            createBitmap = Bitmap.createBitmap(ab9Var.b, ab9Var.c, config);
                            ab9Var.T = createBitmap;
                            z = false;
                        }
                        int x = ab9Var.x(createBitmap, z);
                        if (x == 1) {
                            ab9Var.S = createBitmap;
                            ab9Var.d();
                        }
                        i = x;
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
                    i = 2;
                }
                if (i == 1) {
                    ab9Var.H0 = 0;
                    bm.f3(ab9Var.x0);
                } else if (i == 2) {
                    bm.g3(ab9Var.w0, ab9Var.H0);
                    ab9Var.H0 = Math.min((Math.max(ab9Var.H0, 2) * 3) / 2, 2000);
                } else if (i == 3) {
                    bm.f3(ab9Var.w0);
                }
                CountDownLatch countDownLatch = ab9Var.V;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                    return;
                }
                return;
            case 7:
                ab9Var.h();
                return;
            default:
                ab9Var.start();
                return;
        }
    }
}
