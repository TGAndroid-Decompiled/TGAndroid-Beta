package defpackage;

import android.graphics.Bitmap;
import java.util.concurrent.CountDownLatch;
public final class lm1 implements Runnable {
    public final byte a;
    public final ia9 b;

    public lm1(ia9 ia9Var, byte b) {
        this.a = b;
        this.b = ia9Var;
    }

    @Override
    public final void run() {
        int i;
        Bitmap.Config config;
        Bitmap createBitmap;
        boolean z;
        byte b = this.a;
        ia9 ia9Var = this.b;
        switch (b) {
            case 0:
                ia9Var.D(false);
                return;
            case 1:
                ia9Var.getClass();
                try {
                    nl0 nl0Var = ia9Var.C0;
                    if (nl0Var != null) {
                        nl0Var.c();
                    }
                } catch (Throwable unused) {
                }
                bm.f3(ia9Var.A0);
                return;
            case 2:
                ia9Var.Q = null;
                ia9Var.l();
                return;
            case 3:
                ia9Var.Y = true;
                if ((!ia9Var.l0 && ia9Var.X) || (ia9Var.R == null && ia9Var.S != null)) {
                    ia9Var.t();
                }
                ia9Var.l();
                return;
            case 4:
                if (!ia9Var.m0 && !ia9Var.W && ia9Var.f() && ia9Var.P == null) {
                    ia9Var.y0 = true;
                    if (ia9.U0 == null) {
                        ia9.k();
                    }
                    nl0.A++;
                    er3 er3Var = ia9.U0;
                    lm1 lm1Var = new lm1(ia9Var, (byte) 1);
                    ia9Var.P = lm1Var;
                    er3Var.postRunnable(lm1Var);
                    return;
                }
                return;
            case 5:
                if (ia9Var.P != null) {
                    nl0.d();
                    ia9Var.P = null;
                }
                ia9Var.y0 = false;
                ia9Var.l();
                Runnable runnable = ia9Var.B0;
                if (runnable != null) {
                    runnable.run();
                    ia9Var.B0 = null;
                    return;
                }
                return;
            case 6:
                try {
                    i = ia9Var.e();
                    if (i == 1) {
                        if (ia9Var.T != null) {
                            createBitmap = ia9Var.T;
                            z = true;
                        } else {
                            if (ia9Var.H) {
                                config = Bitmap.Config.ALPHA_8;
                            } else {
                                config = Bitmap.Config.ARGB_8888;
                            }
                            createBitmap = Bitmap.createBitmap(ia9Var.b, ia9Var.c, config);
                            ia9Var.T = createBitmap;
                            z = false;
                        }
                        int x = ia9Var.x(createBitmap, z);
                        if (x == 1) {
                            ia9Var.S = createBitmap;
                            ia9Var.d();
                        }
                        i = x;
                    }
                } catch (Exception e) {
                    mf4.g(e, true);
                    i = 2;
                }
                if (i == 1) {
                    ia9Var.H0 = 0;
                    bm.f3(ia9Var.x0);
                } else if (i == 2) {
                    bm.g3(ia9Var.w0, ia9Var.H0);
                    ia9Var.H0 = Math.min((Math.max(ia9Var.H0, 2) * 3) / 2, 2000);
                } else if (i == 3) {
                    bm.f3(ia9Var.w0);
                }
                CountDownLatch countDownLatch = ia9Var.V;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                    return;
                }
                return;
            case 7:
                ia9Var.h();
                return;
            default:
                ia9Var.start();
                return;
        }
    }
}
