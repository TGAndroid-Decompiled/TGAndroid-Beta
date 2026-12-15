package defpackage;

import android.graphics.Bitmap;
import java.util.concurrent.CountDownLatch;
public final class f05 implements Runnable {
    public final byte a;
    public final db9 b;

    public f05(db9 db9Var, byte b) {
        this.a = b;
        this.b = db9Var;
    }

    @Override
    public final void run() {
        int i;
        Bitmap.Config config;
        Bitmap createBitmap;
        boolean z;
        byte b = this.a;
        db9 db9Var = this.b;
        switch (b) {
            case 0:
                db9Var.D(false);
                return;
            case 1:
                db9Var.getClass();
                try {
                    ol0 ol0Var = db9Var.C0;
                    if (ol0Var != null) {
                        ol0Var.c();
                    }
                } catch (Throwable unused) {
                }
                bm.f3(db9Var.A0);
                return;
            case 2:
                db9Var.Q = null;
                db9Var.l();
                return;
            case 3:
                db9Var.Y = true;
                if ((!db9Var.l0 && db9Var.X) || (db9Var.R == null && db9Var.S != null)) {
                    db9Var.t();
                }
                db9Var.l();
                return;
            case 4:
                if (!db9Var.m0 && !db9Var.W && db9Var.f() && db9Var.P == null) {
                    db9Var.y0 = true;
                    if (db9.U0 == null) {
                        db9.k();
                    }
                    ol0.A++;
                    tr3 tr3Var = db9.U0;
                    f05 f05Var = new f05(db9Var, (byte) 1);
                    db9Var.P = f05Var;
                    tr3Var.postRunnable(f05Var);
                    return;
                }
                return;
            case 5:
                if (db9Var.P != null) {
                    ol0.d();
                    db9Var.P = null;
                }
                db9Var.y0 = false;
                db9Var.l();
                Runnable runnable = db9Var.B0;
                if (runnable != null) {
                    runnable.run();
                    db9Var.B0 = null;
                    return;
                }
                return;
            case 6:
                try {
                    i = db9Var.e();
                    if (i == 1) {
                        if (db9Var.T != null) {
                            createBitmap = db9Var.T;
                            z = true;
                        } else {
                            if (db9Var.H) {
                                config = Bitmap.Config.ALPHA_8;
                            } else {
                                config = Bitmap.Config.ARGB_8888;
                            }
                            createBitmap = Bitmap.createBitmap(db9Var.b, db9Var.c, config);
                            db9Var.T = createBitmap;
                            z = false;
                        }
                        int x = db9Var.x(createBitmap, z);
                        if (x == 1) {
                            db9Var.S = createBitmap;
                            db9Var.d();
                        }
                        i = x;
                    }
                } catch (Exception e) {
                    bg4.g(e, true);
                    i = 2;
                }
                if (i == 1) {
                    db9Var.H0 = 0;
                    bm.f3(db9Var.x0);
                } else if (i == 2) {
                    bm.g3(db9Var.w0, db9Var.H0);
                    db9Var.H0 = Math.min((Math.max(db9Var.H0, 2) * 3) / 2, 2000);
                } else if (i == 3) {
                    bm.f3(db9Var.w0);
                }
                CountDownLatch countDownLatch = db9Var.V;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                    return;
                }
                return;
            case 7:
                db9Var.h();
                return;
            default:
                db9Var.start();
                return;
        }
    }
}
